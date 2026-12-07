package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hb  (readable: MaceElytraTarget)
// module: Mace Elytra Target
public class hb extends xC {

    private bZ g; // La/bZ;
    private ri w; // La/ri;
    private ri r; // La/ri;
    private bN I; // La/bN;
    private bN h; // La/bN;
    private bZ G; // La/bZ;
    private ri S; // La/ri;
    private ri d; // La/ri;
    private ri a; // La/ri;
    private bN j; // La/bN;
    private bE N; // La/bE;
    private aZ M; // La/aZ;
    private HV k; // La/HV;
    private boolean L; // Z
    private boolean X; // Z
    private static long b; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map l; // Ljava/util/Map;
    private static long[] n; // [J
    private static ConcurrentMap o; // Ljava/util/concurrent/ConcurrentMap;
    private static Map p; // Ljava/util/Map;
    private static Object[] q; // [Ljava/lang/Object;
    private static String[] s; // [Ljava/lang/String;

    public hb() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39b0cab0  (()V)
    // lift confidence: low
    public void W() {
            long v8;
            long v13;
            long v17;
            long v21;
            long v25;
            int v27;
            long v34;
            long v38;
            long v40;
            long v46;
            long v55;
            long v57;
            long v64;
            long v66;
            long v72;
            long v75;

        v8 = hb.b ^ 0x7F5962BF0D46;
        super.W();
        if (((int)(NativeSupport.raw(40443, v75))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v46 = MethodType.methodType();
            return;
            v38.findStatic();
            v55 = new Class[2];
            v57 = env;
            NativeSupport.raw(a1, v55, 0, Integer.TYPE);
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "q";
            v66[2] = v64;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 40443, v72);
        }
        v13 = new Object[2];
        v17 = Integer.valueOf();
        v13[0] = v17;
        v21 = Long.valueOf();
        v13[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        self.L = v27;
        v34 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self.k != 0) {
            self.k.g(v8);
            return;
        }
        // goto LABEL_38;
    }

    // native EA: 0x46ef39b0da80  ((La/Yr;)V)
    // lift confidence: low
    public void m(Yr arg0) {
            long v8;
            long v10;
            long v14;
            long v18;
            long v22;
            int v24;
            long v31;
            long v34;
            long v36;
            long v43;
            long v53;
            long v60;
            long v62;
            long v68;
            long v74;
            long v79;

        v8 = hb.b ^ 0x7F5962BF0D46;
        if (((int)(NativeSupport.raw(40445, v74))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v79 = v34.findStatic();
            v53 = new Class[2];
            v53[0] = Integer.TYPE;
            v53[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v34;
            v62[1] = "q";
            v62[2] = v60;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 40445, v68);
        }
        v10 = new Object[2];
        v14 = Integer.valueOf();
        v10[0] = v14;
        v18 = Long.valueOf();
        v10[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = v22.intValue();
        self.L = v24;
        v31 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self.k != 0) {
            self.k.g(v8);
        }
    }

    // native EA: 0x46ef39b0e850  ((La/Y5;)V)
    // lift confidence: low
    public void m(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray
        return 1;
    }

    // native EA: 0x46ef39b20e80  ((La/JL;)V)
    // lift confidence: low
    public void u(JL arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v38;
            long v43;
            long v44;
            long v48;
            long v51;
            long v56;
            long v57;
            long v61;
            byte v63;
            long v66;
            long v68;
            long v70;
            long v72;
            long v79;
            long v87;
            long v95;
            long v97;
            long v103;
            long v105;
            long v106;
            long v108;
            long v110;
            long v112;
            long v115;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v130;
            byte v135;
            long v137;
            long v139;
            long v140;
            long v147;
            long v149;
            long v155;
            long v157;
            long v163;
            long v166;
            long v168;
            long v174;
            long v176;
            long v177;
            long v179;
            long v181;
            long v186;
            long v187;
            long v191;
            long v193;
            long v195;
            long v202;
            long v207;
            long v216;
            long v218;
            long v224;
            long v228;
            long v231;
            long v235;
            long v237;
            long v243;
            long v244;
            long v249;
            long v251;
            long v254;
            long v255;
            long v258;
            long v263;
            long v264;
            long v268;
            long v270;
            long v272;
            long v279;
            long v284;
            long v293;
            long v295;
            long v301;
            long v306;
            long v307;
            long v309;
            long v312;
            long v313;
            long v319;
            long v320;
            long v324;
            long v326;
            long v332;
            long v333;
            long v337;
            long v339;
            long v341;
            long v344;
            long v347;
            long v349;
            long v355;
            long v357;
            long v363;
            long v366;
            long v368;
            long v374;
            long v376;
            long v382;
            long v383;
            long v387;
            long v390;
            long v391;
            long v397;
            long v398;
            long v402;
            long v404;
            long v410;
            long v411;
            long v415;
            long v417;
            long v419;
            long v420;
            long v426;
            long v428;
            long v434;
            long v436;
            long v442;
            long v445;
            long v447;
            long v453;
            long v455;
            long v456;
            long v462;
            long v463;
            long v465;
            long v467;
            long v469;
            long v471;
            long v473;
            long v475;
            long v482;
            long v487;
            long v495;
            long v497;
            long v503;
            long v505;
            long v508;
            long v510;
            long v517;
            long v522;
            long v531;
            long v533;
            long v540;
            long v541;
            long v543;
            long v544;
            long v547;
            long v553;
            long v556;
            long v559;
            long v561;
            long v568;
            long v573;
            long v582;
            long v584;
            long v591;
            long v598;
            long v603;
            long v609;
            long v612;
            long v614;
            long v620;
            long v622;
            long v623;
            long v630;
            long v632;
            long v636;
            long v640;
            long v643;
            long v646;
            long v648;
            long v654;
            long v656;
            long v658;
            long v665;
            long v670;
            long v680;
            long v682;
            long v688;
            long v690;
            long v692;
            long v699;
            long v705;
            long v711;
            long v714;
            long v716;
            long v722;
            long v725;
            long v730;
            long v731;
            long v735;
            long v737;
            long v739;
            long v746;
            long v751;
            long v760;
            long v762;
            long v768;
            long v770;
            long v772;
            long v775;
            long v779;
            long v785;
            long v791;
            long v794;
            long v796;
            long v802;
            long v807;
            long v809;
            long v810;
            long v813;
            long v817;
            long v819;
            long v825;
            long v826;
            long v831;
            long v833;
            long v836;
            long v838;
            long v844;
            long v846;
            long v849;
            long v851;
            long v852;
            long v858;
            long v860;
            long v867;
            long v873;
            long v876;
            long v878;
            long v884;
            long v886;
            long v892;
            long v893;
            long v897;
            long v899;
            long v900;
            long v904;
            long v906;
            long v907;
            long v910;
            long v914;
            long v916;
            long v922;
            long v923;
            long v928;
            long v930;
            long v933;
            long v935;
            long v941;
            long v942;
            long v944;
            long v945;
            long v951;
            long v952;
            long v956;
            long v957;
            int v958;
            long v961;
            long v963;
            long v964;
            long v971;
            long v973;
            long v979;
            long v982;
            long v987;
            long v989;
            long v991;
            long v997;
            long v999;
            long v1000;
            long v1004;
            long v1008;
            long v1012;
            long v1015;
            long v1018;
            long v1020;
            long v1026;
            long v1031;
            long v1036;
            long v1039;
            long v1041;
            long v1047;
            long v1049;
            long v1050;
            long v1056;
            long v1057;
            long v1061;
            long v1064;
            long v1066;
            long v1073;
            long v1078;
            long v1083;
            long v1086;
            long v1088;
            long v1094;
            long v1096;
            long v1102;
            long v1103;
            long v1107;
            long v1109;
            long v1111;
            long v1118;
            long v1123;
            long v1129;
            long v1132;
            long v1134;
            long v1140;
            long v1142;
            long v1148;
            long v1149;
            long v1153;
            long v1155;
            long v1157;
            long v1164;
            long v1172;
            long v1178;
            long v1181;
            long v1183;
            long v1189;
            long v1192;
            long v1194;
            long v1201;
            long v1206;
            long v1215;
            long v1217;
            long v1223;
            long v1225;
            long v1230;
            long v1231;
            long v1235;
            long v1236;
            long v1238;
            long v1242;
            long v1244;
            long v1251;
            long v1256;
            long v1265;
            long v1267;
            long v1273;
            long v1275;
            long v1280;
            long v1281;
            long v1285;
            long v1286;
            long v1288;
            long v1289;
            long v1295;
            long v1296;
            long v1300;
            long v1303;
            long v1306;
            long v1308;
            long v1314;
            long v1315;
            long v1320;
            long v1321;
            long v1324;
            long v1330;
            long v1340;
            long v1341;
            long v1343;
            long v1345;
            long v1346;
            long v1348;
            long v1350;
            long v1351;
            long v1353;
            long v1365;
            double v1366;
            Object[] v1367 = new Object[4];
            long v1369;
            long v1371;
            long v1372;

        v1366 = COERCE_DOUBLE(hb.b);
        v7 = v1366 ^ 0x55B12D5915D0;
        v1366 = -7.084440045668143e-292;
        if (((int)(NativeSupport.raw(40477, v1365))) == 0) {
            v70 = Object.lookup();
            return;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v70.findStatic();
            v87 = new Class[2];
            v87[0] = Long.TYPE;
            v87[1] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v70;
            v97[1] = "R";
            v97[2] = v95;
            v1365 = InternalUtil.invokeMethodHandle();
            v1365 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v1365);
            v1365 = sub_46EF4360ED20(a1, 40477, v103);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v1366 = (int)(v19.booleanValue());
        v21 = (int)v1366;
        v1371 = v21;
        if (v21 == 0) {
            // label LABEL_54:
            v63 = COERCE_DOUBLE(self) instanceof hh;
            if (v63 == 0) {
                // label LABEL_125:
                // goto LABEL_126;
            }
            if (hh.class == 0) {
                v66 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v137 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1244;
                }
                if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                    // goto LABEL_1245;
                }
                // goto LABEL_163;
            }
            if (self != 0.0) {
                v1366 = COERCE_DOUBLE(self.N());
                if (NativeSupport.hasException()) {
                    v66 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                    v68 = env;
                    if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                        // goto LABEL_100;
                    }
                    // goto LABEL_163;
                    // label LABEL_1238:
                    NativeSupport.raw(a1);
                    // goto LABEL_100;
                }
                if (v1366 == 0.0) {
                    return;
                }
                v306 = env;
                if (Long.valueOf == 0) {
                    v309 = NativeSupport.raw(a1);
                    // goto LABEL_461;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                v307 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v1366 ^ 0x40B7311FF0CB[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                if (self != 0.0) {
                    v1366 = COERCE_DOUBLE(self).Z(v1366 ^ 0x40B7311FF0CB);
                    if (NativeSupport.hasException()) {
                        // label LABEL_276:
                        v66 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                        v68 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1238;
                        }
                        if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                            // goto LABEL_100;
                        }
                        // label LABEL_463:
                        if (((int)(NativeSupport.raw(40490, v1365))) != 0) {
                            // goto LABEL_164;
                        }
                        v508 = Object.lookup();
                        return;
                        v510 = new Class[3];
                        v510[0] = MethodHandles.Lookup.class;
                        v510[1] = String.class;
                        v510[2] = MethodType.class;
                        v517 = MethodType.methodType();
                        return;
                        v508.findStatic();
                        return;
                        v522 = new Class[3];
                        v522[0] = Object.class;
                        v522[1] = Long.TYPE;
                        v522[2] = Long.TYPE;
                        v531 = MethodType.methodType();
                        v533 = new Object[3];
                        v533[0] = v508;
                        v533[1] = "R";
                        v533[2] = v531;
                        v1365 = InternalUtil.invokeMethodHandle();
                        v1365 = InternalUtil.spreadOf();
                        v224 = NewGlobalRef(v1365);
                        // goto LABEL_203;
                    }
                    if (((int)v1371) == 0) {
                        // label LABEL_355:
                        if (((int)v66) == 0) {
                            return;
                        }
                        v1366 = -6.22800601472205e-292;
                        if (((int)(NativeSupport.raw(40497, v1365))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_503;
                            }
                            if (lookup == 0) {
                                // goto LABEL_503;
                            }
                            v543 = Object.lookup();
                            // goto LABEL_503;
                            v622 = env;
                            if (Class.class == 0) {
                                // goto LABEL_728;
                            }
                            v623 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v622 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_728;
                            }
                            NativeSupport.raw(a1, v623, 0, MethodHandles.Lookup.class);
                            v622 = env;
                            if (String.class == 0) {
                                // goto LABEL_728;
                            }
                            NativeSupport.raw(a1, v623, 1, String.class);
                            v622 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_728;
                            }
                            NativeSupport.raw(a1, v623, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_503;
                            }
                            v630 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_503;
                            }
                            // goto LABEL_503;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_503;
                            }
                            v632 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_729;
                            }
                            v1341 = NativeSupport.raw(a1, "c");
                            v1369 = v543.findStatic();
                            // goto LABEL_503;
                            v622 = env;
                            if (Class.class == 0) {
                                // goto LABEL_728;
                            }
                            v636 = NativeSupport.raw(a1, 2, Class.class, 0, v1341, v630, MethodHandles.Lookup.class);
                            if (Long.class == 0) {
                                // goto LABEL_503;
                            }
                            v640 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_731;
                            }
                            v643 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v636[0] = v643;
                            v636[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_503;
                            }
                            v646 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_503;
                            }
                            v622 = env;
                            if (Object.class == 0) {
                                // goto LABEL_728;
                            }
                            v648 = NativeSupport.raw(a1, 3, Object.class, 0, v636);
                            v648[0] = v543;
                            v648[1] = "N";
                            v648[2] = v646;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_503;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_503;
                            }
                            v1365 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_503;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_503;
                            }
                            v1365 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_503;
                            }
                            v654 = NewGlobalRef(v1365);
                            v1365 = sub_46EF4360ED20(a1, 40497, v654);
                        }
                        v390 = env;
                        if (Object.class == 0) {
                            // goto LABEL_519;
                        }
                        v391 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_518;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_518;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_518;
                        }
                        v397 = Long.valueOf();
                        v391[0] = v397;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_503;
                        }
                        v398 = Long.valueOf();
                        v391[1] = v398;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_503;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_518;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_518;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_518;
                        }
                        v402 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_503;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_503;
                        }
                        if (((int)(NativeSupport.raw(40498, v1365))) != 0) {
                            // label LABEL_369:
                            v390 = env;
                            v404 = NativeSupport.raw(a1, 3, Object.class, 0, v391);
                            v404[0] = COERCE_DOUBLE(v402);
                            v410 = Long.valueOf();
                            v404[1] = v410;
                            v411 = Long.valueOf();
                            v404[2] = v411;
                            v415 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                            if (((int)(NativeSupport.raw(40501, v1365))) != 0) {
                                // label LABEL_410:
                                v455 = env;
                                if (Object.class == 0) {
                                    v66 = COERCE_DOUBLE(NativeSupport.raw(a1));
                                    v179 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1223;
                                    }
                                    if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                                        // goto LABEL_100;
                                    }
                                    // label LABEL_743:
                                    if (((int)(NativeSupport.raw(40503, v1365))) != 0) {
                                        // goto LABEL_861;
                                    }
                                    v807 = Object.lookup();
                                    v809 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_825;
                                    }
                                    v810 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v809 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_825;
                                    }
                                    NativeSupport.raw(a1, v810, 0, MethodHandles.Lookup.class);
                                    v809 = env;
                                    NativeSupport.raw(a1, v810, 2, v813);
                                    if (methodType == 0) {
                                        // goto LABEL_1198;
                                    }
                                    v817 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1198;
                                    }
                                    // goto LABEL_1198;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1198;
                                    }
                                    v819 = env;
                                    v1346 = NativeSupport.raw(a1, "c");
                                    v807.findStatic();
                                    if (Pl.class == 0) {
                                        // goto LABEL_1136;
                                    }
                                    v825 = env;
                                    v826 = NativeSupport.raw(a1, 3, Class.class, 0, v1346, v817, MethodHandles.Lookup.class);
                                    v825 = env;
                                    NativeSupport.raw(a1, v826, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_771;
                                    }
                                    v831 = env;
                                    if (Long.TYPE == 0) {
                                        v844 = NativeSupport.raw(a1);
                                        // goto LABEL_828;
                                    }
                                    v833 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v826[1] = v833;
                                    v826[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_771;
                                    }
                                    v836 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_771;
                                    }
                                    v825 = env;
                                    v838 = NativeSupport.raw(a1, 3, Object.class, 0, v826);
                                    v838[0] = v807;
                                    v838[1] = "R";
                                    v838[2] = v836;
                                    // label LABEL_771:
                                    v844 = NativeSupport.exceptionOccurred();
                                    // label LABEL_828:
                                    if ((v844 instanceof Pl) == 0) {
                                        // label LABEL_1219:
                                        v1236 = env;
                                        // goto LABEL_1246;
                                    }
                                    // label LABEL_830:
                                    if (((int)(NativeSupport.raw(40505, v1365))) != 0) {
                                        // label LABEL_1180:
                                        v1288 = env;
                                        v1289 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v1289[0] = COERCE_DOUBLE(v844);
                                        v1295 = Long.valueOf();
                                        v1289[1] = v1295;
                                        v1296 = Long.valueOf();
                                        v1289[2] = v1296;
                                        v1300 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                                        if (v1300 == 0.0) {
                                            v1324 = env;
                                            if (NullPointerException.class == 0) {
                                                v1238 = NativeSupport.raw(a1);
                                                // label LABEL_1241:
                                                v137 = env;
                                                if ((NativeSupport.raw(a1, v1238, Pl.class)) != 0) {
                                                    // label LABEL_1243:
                                                    // goto LABEL_1140;
                                                }
                                                // label LABEL_1245:
                                                v1236 = env;
                                                // goto LABEL_1246;
                                                // label LABEL_1244:
                                                NativeSupport.raw(a1);
                                                // goto LABEL_1245;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        } else {
                                            Throw();
                                        }
                                        // label LABEL_1227:
                                        v1238 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_1241;
                                        v1238 = COERCE_DOUBLE(NativeSupport.raw(a1));
                                        v179 = env;
                                        if ((NativeSupport.raw(a1, v1238, Pl.class)) == 0) {
                                            // goto LABEL_100;
                                        }
                                        // goto LABEL_1243;
                                        // label LABEL_1223:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_100;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_1227;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_1227;
                                    }
                                    v904 = Object.lookup();
                                    // goto LABEL_1227;
                                    v906 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_1134;
                                    }
                                    v907 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v906 = env;
                                    // label LABEL_1134:
                                    v1238 = NativeSupport.raw(a1);
                                    // goto LABEL_1241;
                                    NativeSupport.raw(a1, v907, 2, v910);
                                    if (methodType == 0) {
                                        // goto LABEL_1227;
                                    }
                                    v914 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1227;
                                    }
                                    // goto LABEL_1227;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1227;
                                    }
                                    v916 = env;
                                    if (self.findStatic == 0) {
                                        v1238 = NativeSupport.raw(a1);
                                        // goto LABEL_1241;
                                    }
                                    v1348 = NativeSupport.raw(a1, "c");
                                    v904.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1227;
                                    }
                                    v922 = env;
                                    v923 = NativeSupport.raw(a1, 3, Class.class, 0, v1348, v914, MethodHandles.Lookup.class);
                                    v922 = env;
                                    NativeSupport.raw(a1, v923, 0, Object.class);
                                    if (Long.class == 0) {
                                        // label LABEL_858:
                                        v941 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_1138;
                                    }
                                    v928 = env;
                                    if (Long.TYPE == 0) {
                                        v941 = NativeSupport.raw(a1);
                                        // label LABEL_1138:
                                        if ((v941 instanceof Pl) != 0) {
                                            // label LABEL_1140:
                                            if (((int)(NativeSupport.raw(40509, v1365))) == 0) {
                                                v1242 = Object.lookup();
                                                return;
                                                v1244 = new Class[3];
                                                v1244[0] = MethodHandles.Lookup.class;
                                                v1244[1] = String.class;
                                                v1244[2] = MethodType.class;
                                                v1251 = MethodType.methodType();
                                                return;
                                                v1242.findStatic();
                                                return;
                                                v1256 = new Class[3];
                                                v1256[0] = Object.class;
                                                v1256[1] = Long.TYPE;
                                                v1256[2] = Long.TYPE;
                                                v1265 = MethodType.methodType();
                                                v1267 = new Object[3];
                                                v1267[0] = v1242;
                                                v1267[1] = "R";
                                                v1267[2] = v1265;
                                                v1365 = InternalUtil.invokeMethodHandle();
                                                v1365 = InternalUtil.spreadOf();
                                                v1273 = NewGlobalRef(v1365);
                                                v1365 = sub_46EF4360ED20(a1, 40509, v1273);
                                            }
                                            v1275 = new Object[3];
                                            v1275[0] = COERCE_DOUBLE(v941);
                                            v1280 = Long.valueOf();
                                            v1275[1] = v1280;
                                            v1281 = Long.valueOf();
                                            v1275[2] = v1281;
                                            v1285 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                                            // goto LABEL_173;
                                        }
                                        // goto LABEL_1219;
                                    }
                                    v930 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v923[1] = v930;
                                    v923[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_858;
                                    }
                                    v933 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_858;
                                    }
                                    v922 = env;
                                    v935 = NativeSupport.raw(a1, 3, Object.class, 0, v923);
                                    v935[0] = v904;
                                    v935[1] = "R";
                                    v935[2] = v933;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_858;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_858;
                                    }
                                    v1365 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_858;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_858;
                                    }
                                    v1365 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_858;
                                    }
                                    v1286 = NewGlobalRef(v1365);
                                    v1365 = sub_46EF4360ED20(a1, 40505, v1286);
                                    // goto LABEL_1180;
                                    v941 = NativeSupport.raw(a1);
                                    // goto LABEL_1138;
                                    // label LABEL_1136:
                                    NativeSupport.exceptionOccurred();
                                    // goto LABEL_1245;
                                    v942 = NewGlobalRef(v1365);
                                    v1365 = sub_46EF4360ED20(a1, 40503, v942);
                                    // label LABEL_861:
                                    v944 = env;
                                    if (Object.class == 0) {
                                        v1238 = COERCE_DOUBLE(NativeSupport.raw(a1));
                                        v179 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_1223;
                                        }
                                        if ((NativeSupport.raw(a1, v1238, Pl.class)) == 0) {
                                            // goto LABEL_100;
                                        }
                                        // goto LABEL_1231;
                                    }
                                    v945 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v945[0] = COERCE_DOUBLE(v1285);
                                    v951 = Long.valueOf();
                                    v945[1] = v951;
                                    v952 = Long.valueOf();
                                    v945[2] = v952;
                                    v956 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                                    if (v956 == 0.0) {
                                        v1303 = env;
                                        if (NullPointerException.class == 0) {
                                            v900 = NativeSupport.raw(a1);
                                            // goto LABEL_1229;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    } else {
                                        Throw();
                                    }
                                    // goto LABEL_1198;
                                    v844 = NativeSupport.raw(a1);
                                    // goto LABEL_828;
                                    // goto LABEL_1198;
                                    v900 = NativeSupport.raw(a1);
                                    // label LABEL_1229:
                                    v137 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1244;
                                    }
                                    if ((NativeSupport.raw(a1, v900, Pl.class)) == 0) {
                                        // goto LABEL_1245;
                                    }
                                    // label LABEL_1231:
                                    // goto LABEL_830;
                                    // label LABEL_1198:
                                    v900 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_1229;
                                }
                                v456 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
                                v456[0] = COERCE_DOUBLE(v900);
                                if (Long.class == 0) {
                                    // goto LABEL_741;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_741;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_741;
                                }
                                v462 = Long.valueOf();
                                v456[1] = v462;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_423;
                                }
                                v463 = Long.valueOf();
                                v456[2] = v463;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_423;
                                }
                                // label LABEL_741:
                                v900 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                                v137 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1244;
                                }
                                if ((NativeSupport.raw(a1, v900, Pl.class)) == 0) {
                                    // goto LABEL_1245;
                                }
                                // goto LABEL_743;
                                v467 = v465.method();
                                v1366 = v467.doubleValue();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_423;
                                }
                                if (v1366 <= 1.5) {
                                    if (((int)v1371) != 0) {
                                        return;
                                    }
                                    v957.m128d_f64[0] = 1.5;
                                    v958 = (int)((_mm_cmpneq_sd(
                                                                                                                     (__m128d)*(unsigned __int64 *)v1366,
                                                                                                                     v957).m128d_f64)[0]);
                                    // goto LABEL_883;
                                }
                                if (((int)v1371) == 0) {
                                    // goto LABEL_884;
                                }
                                if (self != 0.0) {
                                    // goto LABEL_778;
                                }
                                v846 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_877;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_778:
                                if (hb.class == 0) {
                                    // goto LABEL_824;
                                }
                                if (self.r == 0) {
                                    // goto LABEL_824;
                                }
                                v1366 = COERCE_DOUBLE(COERCE_DOUBLE(self).r);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_824;
                                }
                                if (((int)(NativeSupport.raw(40507, v1365))) != 0) {
                                    // goto LABEL_811;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_824;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_824;
                                }
                                v849 = Object.lookup();
                                // goto LABEL_824;
                                v851 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_878;
                                }
                                v852 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v851 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_878;
                                }
                                NativeSupport.raw(a1, v852, 0, MethodHandles.Lookup.class);
                                v851 = env;
                                if (String.class == 0) {
                                    // goto LABEL_878;
                                }
                                NativeSupport.raw(a1, v852, 1, String.class);
                                v851 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_878;
                                }
                                NativeSupport.raw(a1, v852, 2, MethodType.class);
                                v858 = MethodType.methodType();
                                v860 = env;
                                if (self.findStatic == 0) {
                                    v899 = NativeSupport.raw(a1);
                                    // goto LABEL_879;
                                }
                                NativeSupport.raw(a1, "c");
                                v1369 = v849.findStatic();
                                v846 = env;
                                if (Boolean.TYPE == 0) {
                                    // goto LABEL_877;
                                }
                                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                v851 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_878;
                                }
                                v867 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v851 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_878;
                                }
                                NativeSupport.raw(a1, v867, 0, Object.class);
                                v846 = env;
                                v873 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v867[1] = v873;
                                v867[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_824;
                                }
                                v876 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_824;
                                }
                                v851 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_878;
                                }
                                v878 = NativeSupport.raw(a1, 3, Object.class, 0, v867, v858);
                                v878[0] = v849;
                                v878[1] = "\u00ce";
                                v878[2] = v876;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_824;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_824;
                                }
                                v1365 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_824;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_824;
                                }
                                v1365 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_824;
                                }
                                v884 = NewGlobalRef(v1365);
                                v1365 = sub_46EF4360ED20(a1, 40507, v884);
                                // label LABEL_811:
                                v851 = env;
                                v886 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v886[0] = COERCE_DOUBLE(v1366);
                                if (Long.class == 0) {
                                    // goto LABEL_824;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_824;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_824;
                                }
                                v892 = Long.valueOf();
                                v886[1] = v892;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_824;
                                }
                                v893 = Long.valueOf();
                                v886[2] = v893;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_824;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_824;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_824;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_824;
                                }
                                v897 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_824;
                                }
                                if (Boolean.class == 0) {
                                    // goto LABEL_824;
                                }
                                if (self.booleanValue == 0) {
                                    // goto LABEL_824;
                                }
                                v1366 = (int)(v897.booleanValue());
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_824;
                                }
                                v958 = (int)v1366;
                                // label LABEL_883:
                                if (v958 == 0) {
                                    // goto LABEL_979;
                                }
                                // label LABEL_884:
                                if (((int)(NativeSupport.raw(40510, v1365))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v961 = Object.lookup();
                                    // goto LABEL_1087;
                                    v963 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    v964 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v963 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v964, 0, MethodHandles.Lookup.class);
                                    v963 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v964, 1, String.class);
                                    v963 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v964, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v971 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    // goto LABEL_1087;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v973 = env;
                                    if (self.findStatic == 0) {
                                        // goto LABEL_1133;
                                    }
                                    NativeSupport.raw(a1, aBxes);
                                    v1372 = v961.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v979 = env;
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_1132;
                                    }
                                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                    v963 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    v982 = NativeSupport.raw(a1, 2, Class.class, 0);
                                    v982[0] = Integer.TYPE;
                                    if (Long.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v979 = env;
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_1132;
                                    }
                                    v987 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v982[1] = v987;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v989 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    v963 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    v991 = NativeSupport.raw(a1, 3, Object.class, 0, v982, v971);
                                    v991[0] = v961;
                                    v991[1] = "q";
                                    v991[2] = v989;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1365 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1365 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    v997 = NewGlobalRef(v1365);
                                    v1365 = sub_46EF4360ED20(a1, 40510, v997);
                                }
                                v999 = env;
                                if (Object.class == 0) {
                                    v900 = COERCE_DOUBLE(NativeSupport.raw(a1));
                                    v137 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1244;
                                    }
                                    if ((NativeSupport.raw(a1, v900, Pl.class)) == 0) {
                                        // goto LABEL_1245;
                                    }
                                    // goto LABEL_1237;
                                }
                                v1000 = NativeSupport.raw(a1, 2, Object.class, 0);
                                if (Integer.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (Integer.valueOf == 0) {
                                    // goto LABEL_1234;
                                }
                                v1004 = Integer.valueOf();
                                v1000[0] = v1004;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1087;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_1234;
                                }
                                v1008 = Long.valueOf();
                                v1000[1] = v1008;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1087;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_1234;
                                }
                                v1012 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1087;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_1234;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1087;
                                }
                                if (self == 0.0) {
                                    v1015 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_1232;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                }
                                if (hb.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (self.X == 0) {
                                    // goto LABEL_1234;
                                }
                                COERCE_DOUBLE(self).X = LOBYTE(v1012.intValue());
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1087;
                                }
                                v1366 = v1371;
                                if (((int)(NativeSupport.raw(40512, v1365))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1018 = Object.lookup();
                                    // goto LABEL_1087;
                                    v963 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    v1020 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v963 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v1020, 0, MethodHandles.Lookup.class);
                                    v963 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v1020, 1, String.class);
                                    v963 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v1020, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1026 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    // goto LABEL_1087;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v973 = env;
                                    if (self.findStatic == 0) {
                                        // goto LABEL_1133;
                                    }
                                    v1350 = NativeSupport.raw(a1, "c");
                                    v1372 = v1018.findStatic();
                                    // goto LABEL_1087;
                                    v963 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    v1031 = NativeSupport.raw(a1, 2, Class.class, 0, v1350, v1026, MethodHandles.Lookup.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v979 = env;
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_1132;
                                    }
                                    v1036 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v1031[0] = v1036;
                                    v1031[1] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1039 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    v963 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    v1041 = NativeSupport.raw(a1, 3, Object.class, 0, v1031);
                                    v1041[0] = v1018;
                                    v1041[1] = "R";
                                    v1041[2] = v1039;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1365 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1365 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    v1047 = NewGlobalRef(v1365);
                                    v1365 = sub_46EF4360ED20(a1, 40512, v1047);
                                }
                                v1049 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_1216;
                                }
                                v1050 = NativeSupport.raw(a1, 2, Object.class, 0);
                                if (Long.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_1234;
                                }
                                v1056 = Long.valueOf();
                                v1050[0] = v1056;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1087;
                                }
                                v1057 = Long.valueOf();
                                v1050[1] = v1057;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1087;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_1234;
                                }
                                v1061 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1087;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1087;
                                }
                                if (wJ.class == 0) {
                                    // goto LABEL_1234;
                                }
                                if (self.m == 0) {
                                    // goto LABEL_1234;
                                }
                                if (v1061 != 0) {
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (((int)v1366) != 0) {
                                        return;
                                    }
                                    // label LABEL_979:
                                    v1366 = -6.22800601472205e-292;
                                    if (((int)(NativeSupport.raw(40515, v1365))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1064 = Object.lookup();
                                        // goto LABEL_1087;
                                        v963 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        v1066 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v963 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        NativeSupport.raw(a1, v1066, 0, MethodHandles.Lookup.class);
                                        v963 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        NativeSupport.raw(a1, v1066, 1, String.class);
                                        v963 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        NativeSupport.raw(a1, v1066, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1073 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1087;
                                        }
                                        // goto LABEL_1087;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v973 = env;
                                        if (self.findStatic == 0) {
                                            // goto LABEL_1133;
                                        }
                                        v1351 = NativeSupport.raw(a1, "c");
                                        v1064.findStatic();
                                        // goto LABEL_1087;
                                        v963 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        v1078 = NativeSupport.raw(a1, 2, Class.class, 0, v1351, v1073, MethodHandles.Lookup.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v979 = env;
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_1132;
                                        }
                                        v1083 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v1078[0] = v1083;
                                        v1078[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1086 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1087;
                                        }
                                        v963 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        v1088 = NativeSupport.raw(a1, 3, Object.class, 0, v1078);
                                        v1088[0] = v1064;
                                        v1088[1] = "N";
                                        v1088[2] = v1086;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1365 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1087;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1365 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1087;
                                        }
                                        v1094 = NewGlobalRef(v1365);
                                        v1365 = sub_46EF4360ED20(a1, 40515, v1094);
                                    }
                                    v1049 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_1216;
                                    }
                                    v1096 = NativeSupport.raw(a1, 2, Object.class, 0);
                                    if (Long.class == 0) {
                                        // goto LABEL_1234;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_1234;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_1234;
                                    }
                                    v1102 = Long.valueOf();
                                    v1096[0] = v1102;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    v1103 = Long.valueOf();
                                    v1096[1] = v1103;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1234;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1234;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_1234;
                                    }
                                    v1107 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (((int)(NativeSupport.raw(40517, v1365))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1109 = Object.lookup();
                                        // goto LABEL_1087;
                                        v963 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        v1111 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v963 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        NativeSupport.raw(a1, v1111, 0, MethodHandles.Lookup.class);
                                        v963 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        NativeSupport.raw(a1, v1111, 1, String.class);
                                        v963 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        NativeSupport.raw(a1, v1111, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1118 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1087;
                                        }
                                        // goto LABEL_1087;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v973 = env;
                                        if (self.findStatic == 0) {
                                            // goto LABEL_1133;
                                        }
                                        v1353 = NativeSupport.raw(a1, "c");
                                        v1109.findStatic();
                                        // goto LABEL_1087;
                                        v963 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        v1123 = NativeSupport.raw(a1, 3, Class.class, 0, v1353, v1118, MethodHandles.Lookup.class);
                                        v963 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        NativeSupport.raw(a1, v1123, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v979 = env;
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_1132;
                                        }
                                        v1129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v1123[1] = v1129;
                                        v1123[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1132 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1087;
                                        }
                                        v963 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_1088;
                                        }
                                        v1134 = NativeSupport.raw(a1, 3, Object.class, 0, v1123);
                                        v1134[0] = v1109;
                                        v1134[1] = "\u00ce";
                                        v1134[2] = v1132;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_1087;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1365 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1087;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_1087;
                                        }
                                        v1365 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1087;
                                        }
                                        v1140 = NewGlobalRef(v1365);
                                        v1365 = sub_46EF4360ED20(a1, 40517, v1140);
                                    }
                                    v1049 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_1216;
                                    }
                                    v1142 = NativeSupport.raw(a1, 3, Object.class, 0, v1096);
                                    v1142[0] = COERCE_DOUBLE(v1107);
                                    if (Long.class == 0) {
                                        // goto LABEL_1234;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_1234;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_1234;
                                    }
                                    v1148 = Long.valueOf();
                                    v1142[1] = v1148;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    v1149 = Long.valueOf();
                                    v1142[2] = v1149;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1234;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1234;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_1234;
                                    }
                                    v1153 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (((int)(NativeSupport.raw(40519, v1365))) != 0) {
                                        // goto LABEL_1205;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_1234;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_1234;
                                    }
                                    v1155 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    // goto LABEL_1234;
                                    v963 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    v1157 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v963 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v1157, 0, MethodHandles.Lookup.class);
                                    v963 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v1157, 1, String.class);
                                    v963 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v1157, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1164 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    // goto LABEL_1087;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v973 = env;
                                    NativeSupport.raw(a1, "c");
                                    v1155.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (Void.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v979 = env;
                                    if (Void.TYPE == 0) {
                                        // goto LABEL_1132;
                                    }
                                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                                    v963 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    v1172 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v963 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_1088;
                                    }
                                    NativeSupport.raw(a1, v1172, 0, Object.class);
                                    v979 = env;
                                    v1178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v1172[1] = v1178;
                                    v1172[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1181 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    v963 = env;
                                    v1183 = NativeSupport.raw(a1, 3, Object.class, 0, v1172, v1164);
                                    v1183[0] = v1155;
                                    v1183[1] = "\u00ce";
                                    v1183[2] = v1181;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1087;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1365 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_1087;
                                    }
                                    v1365 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1087;
                                    }
                                    v1306 = NewGlobalRef(v1365);
                                    v1365 = sub_46EF4360ED20(a1, 40519, v1306);
                                    // label LABEL_1205:
                                    v1049 = env;
                                    v1308 = NativeSupport.raw(a1, 3, Object.class, 0, v1142);
                                    v1308[0] = COERCE_DOUBLE(v1153);
                                    v1314 = Long.valueOf();
                                    v1308[1] = v1314;
                                    v1315 = Long.valueOf();
                                    v1308[2] = v1315;
                                    InternalUtil.invokeSpread();
                                    v1320 = env;
                                    if (NativeSupport.hasException()) {
                                        v1321 = NativeSupport.raw(a1);
                                        // label LABEL_1235:
                                        v68 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_1238;
                                        }
                                        if ((NativeSupport.raw(a1, v1321, Pl.class)) == 0) {
                                            // goto LABEL_100;
                                        }
                                        // label LABEL_1237:
                                        // label LABEL_1092:
                                        if (((int)(NativeSupport.raw(40521, v1365))) == 0) {
                                            v1192 = Object.lookup();
                                            return;
                                            v1194 = new Class[3];
                                            v1194[0] = MethodHandles.Lookup.class;
                                            v1194[1] = String.class;
                                            v1194[2] = MethodType.class;
                                            v1201 = MethodType.methodType();
                                            return;
                                            v1192.findStatic();
                                            return;
                                            v1206 = new Class[3];
                                            v1206[0] = Object.class;
                                            v1206[1] = Long.TYPE;
                                            v1206[2] = Long.TYPE;
                                            v1215 = MethodType.methodType();
                                            v1217 = new Object[3];
                                            v1217[0] = v1192;
                                            v1217[1] = "R";
                                            v1217[2] = v1215;
                                            v1365 = InternalUtil.invokeMethodHandle();
                                            v1365 = InternalUtil.spreadOf();
                                            v1223 = NewGlobalRef(v1365);
                                            v1365 = sub_46EF4360ED20(a1, 40521, v1223);
                                        }
                                        v1225 = new Object[3];
                                        v1225[0] = COERCE_DOUBLE(v1321);
                                        v1230 = Long.valueOf();
                                        v1225[1] = v1230;
                                        v1231 = Long.valueOf();
                                        v1225[2] = v1231;
                                        v1235 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                                        if (v1235 != 0.0) {
                                            v1236 = env;
                                            // label LABEL_1246:
                                            NativeSupport.raw(a1);
                                            return;
                                        }
                                        // label LABEL_126:
                                        return;
                                    }
                                    if ((NativeSupport.raw(a1)) == 0) {
                                        return;
                                    }
                                    // label LABEL_1234:
                                    v1321 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_1235;
                                    // label LABEL_1216:
                                    v1321 = NativeSupport.raw(a1);
                                    // goto LABEL_1235;
                                    // label LABEL_1088:
                                    v1189 = NativeSupport.raw(a1);
                                    // goto LABEL_1089;
                                    // label LABEL_1132:
                                    v1189 = NativeSupport.raw(a1);
                                    // goto LABEL_1089;
                                    // label LABEL_1087:
                                    v1189 = NativeSupport.exceptionOccurred();
                                    // label LABEL_1089:
                                    v68 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1238;
                                    }
                                    if ((NativeSupport.raw(a1, v1189, Pl.class)) == 0) {
                                        // goto LABEL_100;
                                    }
                                    // goto LABEL_1092;
                                    // label LABEL_1133:
                                    v1189 = NativeSupport.raw(a1);
                                    // goto LABEL_1089;
                                }
                                v1015 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_1234;
                                // label LABEL_1232:
                                v1321 = NativeSupport.raw(a1);
                                // goto LABEL_1235;
                                // label LABEL_878:
                                v899 = NativeSupport.raw(a1);
                                // goto LABEL_879;
                                // label LABEL_877:
                                v899 = NativeSupport.raw(a1);
                                // goto LABEL_879;
                                // label LABEL_824:
                                v899 = NativeSupport.exceptionOccurred();
                                // label LABEL_879:
                                v68 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1238;
                                }
                                if ((NativeSupport.raw(a1, v899, Pl.class)) == 0) {
                                    // goto LABEL_100;
                                }
                                // goto LABEL_1243;
                                // goto LABEL_741;
                                // label LABEL_423:
                                v469 = NativeSupport.exceptionOccurred();
                                // label LABEL_735:
                                v68 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1238;
                                }
                                if ((NativeSupport.raw(a1, v469, Pl.class)) == 0) {
                                    // goto LABEL_100;
                                }
                                // goto LABEL_743;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_423;
                            }
                            if (lookup == 0) {
                                // goto LABEL_423;
                            }
                            v417 = Object.lookup();
                            // goto LABEL_423;
                            v419 = env;
                            v420 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v419 = env;
                            NativeSupport.raw(a1, v420, 0, MethodHandles.Lookup.class);
                            v419 = env;
                            NativeSupport.raw(a1, v420, 1, String.class);
                            v419 = env;
                            NativeSupport.raw(a1, v420, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_423;
                            }
                            v426 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_423;
                            }
                            // goto LABEL_423;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_423;
                            }
                            v428 = env;
                            if (self.findStatic == 0) {
                                v469 = NativeSupport.raw(a1);
                                // goto LABEL_735;
                            }
                            NativeSupport.raw(a1, "c");
                            v1369 = v417.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_423;
                            }
                            if (Double.class == 0) {
                                // goto LABEL_423;
                            }
                            v434 = env;
                            if (Double.TYPE == 0) {
                                // goto LABEL_733;
                            }
                            NativeSupport.raw(a1, Double.class, Double.TYPE);
                            v419 = env;
                            if (Class.class == 0) {
                                // goto LABEL_734;
                            }
                            v436 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v419 = env;
                            if (Object.class == 0) {
                                // goto LABEL_734;
                            }
                            NativeSupport.raw(a1, v436, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_423;
                            }
                            v434 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_733:
                                v469 = NativeSupport.raw(a1);
                                // goto LABEL_735;
                            }
                            v442 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v436[1] = v442;
                            v436[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_423;
                            }
                            v445 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_423;
                            }
                            v419 = env;
                            v447 = NativeSupport.raw(a1, 3, Object.class, 0, v436, v426);
                            v447[0] = v417;
                            v447[1] = "\u00ce";
                            v447[2] = v445;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_423;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_423;
                            }
                            v1365 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_423;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_423;
                            }
                            v1365 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_423;
                            }
                            v453 = NewGlobalRef(v1365);
                            v1365 = sub_46EF4360ED20(a1, 40501, v453);
                            // goto LABEL_410;
                            // label LABEL_734:
                            v469 = NativeSupport.raw(a1);
                            // goto LABEL_735;
                            // goto LABEL_503;
                            // goto LABEL_518;
                            // label LABEL_503:
                            v544 = NativeSupport.exceptionOccurred();
                            // label LABEL_504:
                            v68 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1238;
                            }
                            if ((NativeSupport.raw(a1, v544, Pl.class)) == 0) {
                                // goto LABEL_100;
                            }
                            // goto LABEL_522;
                            // label LABEL_518:
                            v556 = NativeSupport.exceptionOccurred();
                            // label LABEL_520:
                            v179 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1223;
                            }
                            if ((NativeSupport.raw(a1, v556, Pl.class)) == 0) {
                                // goto LABEL_100;
                            }
                            // label LABEL_522:
                            if (((int)(NativeSupport.raw(40499, v1365))) != 0) {
                                // goto LABEL_164;
                            }
                            v559 = Object.lookup();
                            return;
                            v561 = new Class[3];
                            v561[0] = MethodHandles.Lookup.class;
                            v561[1] = String.class;
                            v561[2] = MethodType.class;
                            v568 = MethodType.methodType();
                            return;
                            v559.findStatic();
                            return;
                            v573 = new Class[3];
                            v573[0] = Object.class;
                            v573[1] = Long.TYPE;
                            v573[2] = Long.TYPE;
                            v582 = MethodType.methodType();
                            v584 = new Object[3];
                            v584[0] = v559;
                            v584[1] = "R";
                            v584[2] = v582;
                            v1365 = InternalUtil.invokeMethodHandle();
                            v1365 = InternalUtil.spreadOf();
                            v224 = NewGlobalRef(v1365);
                            // goto LABEL_203;
                            // label LABEL_519:
                            v556 = NativeSupport.raw(a1);
                            // goto LABEL_520;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_503;
                        }
                        if (lookup == 0) {
                            // goto LABEL_503;
                        }
                        v770 = Object.lookup();
                        // goto LABEL_503;
                        v622 = env;
                        if (Class.class == 0) {
                            // goto LABEL_728;
                        }
                        v772 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v622 = env;
                        // label LABEL_728:
                        v544 = NativeSupport.raw(a1);
                        // goto LABEL_504;
                        NativeSupport.raw(a1, v772, 2, v775);
                        if (methodType == 0) {
                            // goto LABEL_503;
                        }
                        v779 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_503;
                        }
                        // goto LABEL_503;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_503;
                        }
                        v632 = env;
                        v1345 = NativeSupport.raw(a1, "c");
                        v1369 = v770.findStatic();
                        // goto LABEL_503;
                        v622 = env;
                        if (Class.class == 0) {
                            // goto LABEL_728;
                        }
                        v785 = NativeSupport.raw(a1, 3, Class.class, 0, v1345, v779, MethodHandles.Lookup.class);
                        v622 = env;
                        if (Object.class == 0) {
                            // goto LABEL_728;
                        }
                        NativeSupport.raw(a1, v785, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_503;
                        }
                        v640 = env;
                        v791 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v785[1] = v791;
                        v785[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_503;
                        }
                        v794 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_503;
                        }
                        v622 = env;
                        v796 = NativeSupport.raw(a1, 3, Object.class, 0, v785);
                        v796[0] = v770;
                        v796[1] = "\u00ce";
                        v796[2] = v794;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_503;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_503;
                        }
                        v1365 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_503;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_503;
                        }
                        v1365 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_503;
                        }
                        v802 = NewGlobalRef(v1365);
                        v1365 = sub_46EF4360ED20(a1, 40498, v802);
                        // goto LABEL_369;
                        // goto LABEL_728;
                        // label LABEL_731:
                        v544 = NativeSupport.raw(a1);
                        // goto LABEL_504;
                        // label LABEL_729:
                        v544 = NativeSupport.raw(a1);
                        // goto LABEL_504;
                    }
                    if (((int)v556) == 0) {
                        return;
                    }
                    v1366 = -6.22800601472205e-292;
                    if (((int)(NativeSupport.raw(40491, v1365))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_499;
                        }
                        if (lookup == 0) {
                            // goto LABEL_499;
                        }
                        v540 = Object.lookup();
                        // goto LABEL_499;
                        v312 = env;
                        if (Class.class == 0) {
                            // goto LABEL_655;
                        }
                        v591 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v312 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_655;
                        }
                        NativeSupport.raw(a1, v591, 0, MethodHandles.Lookup.class);
                        v312 = env;
                        if (String.class == 0) {
                            // goto LABEL_655;
                        }
                        NativeSupport.raw(a1, v591, 1, String.class);
                        v312 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_655;
                        }
                        NativeSupport.raw(a1, v591, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_499;
                        }
                        v598 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        // goto LABEL_499;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_499;
                        }
                        v349 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_699;
                        }
                        v1340 = NativeSupport.raw(a1, "c");
                        v1369 = v540.findStatic();
                        // goto LABEL_499;
                        v312 = env;
                        if (Class.class == 0) {
                            // goto LABEL_655;
                        }
                        v603 = NativeSupport.raw(a1, 2, Class.class, 0, v1340, v598, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // goto LABEL_499;
                        }
                        v355 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_730;
                        }
                        v609 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v603[0] = v609;
                        v603[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_499;
                        }
                        v612 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        v312 = env;
                        if (Object.class == 0) {
                            // goto LABEL_655;
                        }
                        v614 = NativeSupport.raw(a1, 3, Object.class, 0, v603);
                        v614[0] = v540;
                        v614[1] = "N";
                        v614[2] = v612;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_499;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_499;
                        }
                        v1365 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_499;
                        }
                        v1365 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        v620 = NewGlobalRef(v1365);
                        v1365 = sub_46EF4360ED20(a1, 40491, v620);
                    }
                    v312 = env;
                    if (Object.class == 0) {
                        // goto LABEL_655;
                    }
                    v313 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_499;
                    }
                    v319 = Long.valueOf();
                    v313[0] = v319;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    v320 = Long.valueOf();
                    v313[1] = v320;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_499;
                    }
                    v324 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (((int)(NativeSupport.raw(40492, v1365))) != 0) {
                        // goto LABEL_301;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_499;
                    }
                    if (lookup == 0) {
                        // goto LABEL_499;
                    }
                    v690 = Object.lookup();
                    // goto LABEL_499;
                    v312 = env;
                    if (Class.class == 0) {
                        // goto LABEL_655;
                    }
                    v692 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v312 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_655;
                    }
                    NativeSupport.raw(a1, v692, 0, MethodHandles.Lookup.class);
                    v312 = env;
                    if (String.class == 0) {
                        // goto LABEL_655;
                    }
                    NativeSupport.raw(a1, v692, 1, String.class);
                    v312 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_655;
                    }
                    NativeSupport.raw(a1, v692, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_499;
                    }
                    v699 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    // goto LABEL_499;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_499;
                    }
                    v349 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_699;
                    }
                    v1343 = NativeSupport.raw(a1, "c");
                    v1369 = v690.findStatic();
                    // goto LABEL_499;
                    v312 = env;
                    if (Class.class == 0) {
                        // goto LABEL_655;
                    }
                    v705 = NativeSupport.raw(a1, 3, Class.class, 0, v1343, v699, MethodHandles.Lookup.class);
                    v312 = env;
                    if (Object.class == 0) {
                        // goto LABEL_655;
                    }
                    NativeSupport.raw(a1, v705, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    v355 = env;
                    v711 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v705[1] = v711;
                    v705[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_499;
                    }
                    v714 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    v312 = env;
                    if (Object.class == 0) {
                        // goto LABEL_655;
                    }
                    v716 = NativeSupport.raw(a1, 3, Object.class, 0, v705);
                    v716[0] = v690;
                    v716[1] = "\u00ce";
                    v716[2] = v714;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_499;
                    }
                    v1365 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_499;
                    }
                    v1365 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    v722 = NewGlobalRef(v1365);
                    v1365 = sub_46EF4360ED20(a1, 40492, v722);
                    // label LABEL_301:
                    v312 = env;
                    if (Object.class == 0) {
                        // goto LABEL_655;
                    }
                    v326 = NativeSupport.raw(a1, 3, Object.class, 0, v313);
                    v326[0] = COERCE_DOUBLE(v324);
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_499;
                    }
                    v332 = Long.valueOf();
                    v326[1] = v332;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    v333 = Long.valueOf();
                    v326[2] = v333;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_499;
                    }
                    v337 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (((int)(NativeSupport.raw(40494, v1365))) != 0) {
                        // goto LABEL_342;
                    }
                    // label LABEL_499:
                    v541 = NativeSupport.exceptionOccurred();
                    // goto LABEL_656;
                    v312 = env;
                    if (Class.class == 0) {
                        // goto LABEL_655;
                    }
                    v341 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v312 = env;
                    // label LABEL_655:
                    v541 = NativeSupport.raw(a1);
                    // goto LABEL_656;
                    NativeSupport.raw(a1, v341, 2, v344);
                    if (methodType == 0) {
                        // goto LABEL_499;
                    }
                    v347 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    // goto LABEL_499;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_499;
                    }
                    v349 = env;
                    NativeSupport.raw(a1, "c");
                    v1369 = v339.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_499;
                    }
                    v355 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v312 = env;
                    if (Class.class == 0) {
                        // goto LABEL_655;
                    }
                    v357 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v312 = env;
                    if (Object.class == 0) {
                        // goto LABEL_655;
                    }
                    NativeSupport.raw(a1, v357, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    v355 = env;
                    v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v357[1] = v363;
                    v357[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_499;
                    }
                    v366 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    v312 = env;
                    v368 = NativeSupport.raw(a1, 3, Object.class, 0, v357, v347);
                    v368[0] = v339;
                    v368[1] = "\u00ce";
                    v368[2] = v366;
                    v1365 = InternalUtil.invokeMethodHandle();
                    v1365 = InternalUtil.spreadOf();
                    v374 = NewGlobalRef(v1365);
                    v1365 = sub_46EF4360ED20(a1, 40494, v374);
                    // label LABEL_342:
                    v312 = env;
                    v376 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
                    v376[0] = COERCE_DOUBLE(v337);
                    v382 = Long.valueOf();
                    v376[1] = v382;
                    v383 = Long.valueOf();
                    v376[2] = v383;
                    v387 = InternalUtil.invokeSpread();
                    v1366 = (int)(v387.booleanValue());
                    // goto LABEL_355;
                    // goto LABEL_499;
                    // goto LABEL_655;
                    // goto LABEL_499;
                    // goto LABEL_655;
                    // goto LABEL_730;
                    // label LABEL_699:
                    v541 = NativeSupport.raw(a1);
                    // goto LABEL_656;
                    // label LABEL_730:
                    v541 = NativeSupport.raw(a1);
                    // label LABEL_656:
                    v68 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1238;
                    }
                    if ((NativeSupport.raw(a1, v541, Pl.class)) == 0) {
                        // goto LABEL_100;
                    }
                    if (((int)(NativeSupport.raw(40496, v1365))) == 0) {
                        v737 = Object.lookup();
                        return;
                        v739 = new Class[3];
                        v739[0] = MethodHandles.Lookup.class;
                        v739[1] = String.class;
                        v739[2] = MethodType.class;
                        v746 = MethodType.methodType();
                        return;
                        v737.findStatic();
                        return;
                        v751 = new Class[3];
                        v751[0] = Object.class;
                        v751[1] = Long.TYPE;
                        v751[2] = Long.TYPE;
                        v760 = MethodType.methodType();
                        v762 = new Object[3];
                        v762[0] = v737;
                        v762[1] = "R";
                        v762[2] = v760;
                        v1365 = InternalUtil.invokeMethodHandle();
                        v1365 = InternalUtil.spreadOf();
                        v768 = NewGlobalRef(v1365);
                        v1365 = sub_46EF4360ED20(a1, 40496, v768);
                    }
                    v725 = new Object[3];
                    v725[0] = COERCE_DOUBLE(v541);
                    v730 = Long.valueOf();
                    v725[1] = v730;
                    v731 = Long.valueOf();
                    v725[2] = v731;
                    v735 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v735 == 0.0) {
                        // goto LABEL_126;
                    }
                    // label LABEL_174:
                    Throw();
                    return;
                }
                v505 = env;
                if (NullPointerException.class == 0) {
                    v309 = NativeSupport.raw(a1);
                    // label LABEL_461:
                    v179 = env;
                    if ((NativeSupport.raw(a1, v309, Pl.class)) == 0) {
                        // goto LABEL_100;
                    }
                    // goto LABEL_463;
                    // goto LABEL_1223;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v309 = NativeSupport.exceptionOccurred();
                // goto LABEL_461;
            }
            v176 = env;
            if (NullPointerException.class == 0) {
                v177 = NativeSupport.raw(a1);
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v177 = NativeSupport.exceptionOccurred();
            // label LABEL_161:
            v179 = env;
            if (Pl.class == 0) {
                // goto LABEL_1223;
            }
            if ((NativeSupport.raw(a1, v177, Pl.class)) == 0) {
                // goto LABEL_100;
            }
            // label LABEL_163:
            if (((int)(NativeSupport.raw(40488, v1365))) != 0) {
                // label LABEL_164:
                v181 = new Object[3];
                v181[0] = COERCE_DOUBLE(v177);
                v186 = Long.valueOf();
                v181[1] = v186;
                v187 = Long.valueOf();
                v181[2] = v187;
                v191 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                // label LABEL_173:
                if (v191 != 0.0) {
                    // goto LABEL_174;
                }
                // goto LABEL_125;
            }
            v193 = Object.lookup();
            return;
            v195 = new Class[3];
            v195[0] = MethodHandles.Lookup.class;
            v195[1] = String.class;
            v195[2] = MethodType.class;
            v202 = MethodType.methodType();
            return;
            v193.findStatic();
            return;
            v207 = new Class[3];
            v207[0] = Object.class;
            v207[1] = Long.TYPE;
            v207[2] = Long.TYPE;
            v216 = MethodType.methodType();
            v218 = new Object[3];
            v218[0] = v193;
            v218[1] = "R";
            v218[2] = v216;
            v1365 = InternalUtil.invokeMethodHandle();
            v1365 = InternalUtil.spreadOf();
            v224 = NewGlobalRef(v1365);
            // label LABEL_203:
            v1365 = sub_46EF4360ED20(a1, 40488, v224);
            // goto LABEL_164;
        }
        if (((int)(NativeSupport.raw(40478, v1365))) != 0) {
            // label LABEL_19:
            v23 = env;
            if (Object.class != 0) {
                v24 = NativeSupport.raw(a1, 3, Object.class, 0);
                v24[0] = COERCE_DOUBLE(v191);
                v30 = Long.valueOf();
                v24[1] = v30;
                v31 = Long.valueOf();
                v24[2] = v31;
                v35 = InternalUtil.invokeSpread();
                v1366 = (int)(v35.booleanValue());
                if (((int)v1366) == 0) {
                    return;
                }
                v1366 = -2.3502693612273707e-292;
                if (((int)(NativeSupport.raw(40485, v1365))) == 0) {
                    v473 = Object.lookup();
                    return;
                    v475 = new Class[3];
                    v475[0] = MethodHandles.Lookup.class;
                    v475[1] = String.class;
                    v475[2] = MethodType.class;
                    v482 = MethodType.methodType();
                    return;
                    v1369 = v473.findStatic();
                    return;
                    v487 = new Class[2];
                    v487[0] = Long.TYPE;
                    v487[1] = Long.TYPE;
                    v495 = MethodType.methodType();
                    v497 = new Object[3];
                    v497[0] = v473;
                    v497[1] = "R";
                    v497[2] = v495;
                    v1365 = InternalUtil.invokeMethodHandle();
                    v1365 = InternalUtil.spreadOf();
                    v503 = NewGlobalRef(v1365);
                    v1365 = sub_46EF4360ED20(a1, 40485, v503);
                }
                v38 = new Object[2];
                v43 = Long.valueOf();
                v38[0] = v43;
                v44 = Long.valueOf();
                v38[1] = v44;
                v48 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (((int)(NativeSupport.raw(40486, v1365))) == 0) {
                    v656 = Object.lookup();
                    return;
                    v658 = new Class[3];
                    v658[0] = MethodHandles.Lookup.class;
                    v658[1] = String.class;
                    v658[2] = MethodType.class;
                    v665 = MethodType.methodType();
                    return;
                    v1369 = v656.findStatic();
                    return;
                    v670 = new Class[4];
                    v670[0] = Object.class;
                    v670[1] = Object.class;
                    v670[2] = Long.TYPE;
                    v670[3] = Long.TYPE;
                    v680 = MethodType.methodType();
                    v682 = new Object[3];
                    v682[0] = v656;
                    v682[1] = "\u00ce";
                    v682[2] = v680;
                    v1365 = InternalUtil.invokeMethodHandle();
                    v1365 = InternalUtil.spreadOf();
                    v688 = NewGlobalRef(v1365);
                    v1365 = sub_46EF4360ED20(a1, 40486, v688);
                }
                v51 = new Object[4];
                v51[0] = COERCE_DOUBLE(v48);
                v51[1] = hh.class;
                v56 = Long.valueOf();
                v51[2] = v56;
                v57 = Long.valueOf();
                v51[3] = v57;
                v61 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                // goto LABEL_54;
                // goto LABEL_93;
                v110 = NativeSupport.exceptionOccurred();
            } else {
                v110 = NativeSupport.raw(a1);
            }
            v112 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_123:
                // goto LABEL_100;
            }
            if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                v135 = v110 instanceof Pl;
                // label LABEL_226:
                if (v135 == 0) {
                    // goto LABEL_100;
                }
                // label LABEL_227:
                // goto LABEL_228;
            }
            // label LABEL_104:
            if (((int)(NativeSupport.raw(40481, v1365))) != 0) {
                // goto LABEL_105;
            }
            // label LABEL_121:
            v130 = NativeSupport.exceptionOccurred();
            // label LABEL_224:
            v68 = env;
            if (Pl.class == 0) {
                // goto LABEL_1238;
            }
            v135 = NativeSupport.raw(a1, v130, Pl.class);
            // goto LABEL_226;
            v115 = env;
            if (Class.class == 0) {
                // goto LABEL_223;
            }
            v228 = NativeSupport.raw(a1, 3, Class.class, 0);
            v115 = env;
            // label LABEL_223:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_224;
            NativeSupport.raw(a1, v228, 2, v231);
            if (methodType == 0) {
                // goto LABEL_121;
            }
            v235 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            // goto LABEL_121;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_121;
            }
            v237 = env;
            if (self.findStatic == 0) {
                v130 = NativeSupport.raw(a1);
                // goto LABEL_224;
            }
            v1330 = NativeSupport.raw(a1, "c");
            v129.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v243 = env;
            v244 = NativeSupport.raw(a1, 3, Class.class, 0, v1330, v235, MethodHandles.Lookup.class);
            v243 = env;
            NativeSupport.raw(a1, v244, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_222;
            }
            v249 = env;
            if (Long.TYPE == 0) {
                v255 = NativeSupport.raw(a1);
                // goto LABEL_515;
            }
            v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v244[1] = v251;
            v244[2] = Long.TYPE;
            // label LABEL_222:
            // label LABEL_515:
            if ((v255 instanceof Pl) == 0) {
                Throw(COERCE_DOUBLE(v255));
                return;
            }
            // label LABEL_228:
            if (((int)(NativeSupport.raw(40484, v1365))) == 0) {
                v270 = Object.lookup();
                return;
                v272 = new Class[3];
                v272[0] = MethodHandles.Lookup.class;
                v272[1] = String.class;
                v272[2] = MethodType.class;
                v279 = MethodType.methodType();
                return;
                v270.findStatic();
                return;
                v284 = new Class[3];
                v284[0] = Object.class;
                v284[1] = Long.TYPE;
                v284[2] = Long.TYPE;
                v293 = MethodType.methodType();
                v295 = new Object[3];
                v295[0] = v270;
                v295[1] = "R";
                v295[2] = v293;
                v1365 = InternalUtil.invokeMethodHandle();
                v1365 = InternalUtil.spreadOf();
                v301 = NewGlobalRef(v1365);
                v1365 = sub_46EF4360ED20(a1, 40484, v301);
            }
            v258 = new Object[3];
            v258[0] = COERCE_DOUBLE(v255);
            v263 = Long.valueOf();
            v258[1] = v263;
            v264 = Long.valueOf();
            v258[2] = v264;
            v268 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v268 == 0.0) {
                // goto LABEL_126;
            }
            // goto LABEL_174;
            v243 = env;
            v547 = NativeSupport.raw(a1, 3, Object.class, 0, v244);
            v547[0] = v129;
            v547[1] = "R";
            v547[2] = v254;
            v1365 = InternalUtil.invokeMethodHandle();
            v1365 = InternalUtil.spreadOf();
            v553 = NewGlobalRef(v1365);
            v1365 = sub_46EF4360ED20(a1, 40481, v553);
            // label LABEL_105:
            v115 = env;
            v116 = NativeSupport.raw(a1, 3, Object.class, 0);
            v116[0] = COERCE_DOUBLE(v268);
            v122 = Long.valueOf();
            v116[1] = v122;
            v123 = Long.valueOf();
            v116[2] = v123;
            v127 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v127 == 0.0) {
                v471 = env;
                if (NullPointerException.class == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_224;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // goto LABEL_121;
            // goto LABEL_223;
            // goto LABEL_222;
            v255 = NativeSupport.raw(a1);
            // goto LABEL_515;
            v130 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_123;
        }
        // label LABEL_93:
        v106 = NativeSupport.exceptionOccurred();
        // label LABEL_94:
        v108 = env;
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            if ((v106 instanceof Pl) == 0) {
                // goto LABEL_100;
            }
            // goto LABEL_227;
        }
        // goto LABEL_104;
        v139 = env;
        v140 = NativeSupport.raw(a1, 3, Class.class, 0);
        v139 = env;
        NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
        v139 = env;
        NativeSupport.raw(a1, v140, 1, String.class);
        v139 = env;
        NativeSupport.raw(a1, v140, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_93;
        }
        v147 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        // goto LABEL_93;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_93;
        }
        v149 = env;
        if (self.findStatic == 0) {
            v106 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        NativeSupport.raw(a1, "c");
        v105.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (Boolean.class == 0) {
            // goto LABEL_93;
        }
        v155 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_456;
        }
        v1369 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v139 = env;
        if (Class.class == 0) {
            // goto LABEL_157;
        }
        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
        v139 = env;
        if (Object.class == 0) {
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, v157, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        v155 = env;
        if (Long.TYPE == 0) {
            // label LABEL_456:
            v106 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v157[1] = v163;
        v157[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_93;
        }
        v166 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        v139 = env;
        v168 = NativeSupport.raw(a1, 3, Object.class, 0, v157, v147);
        v168[0] = v105;
        v168[1] = "\u00ce";
        v168[2] = v166;
        v1365 = InternalUtil.invokeMethodHandle();
        v1365 = InternalUtil.spreadOf();
        v174 = NewGlobalRef(v1365);
        v1365 = sub_46EF4360ED20(a1, 40478, v174);
        // goto LABEL_19;
        // goto LABEL_93;
        // label LABEL_157:
        v106 = NativeSupport.raw(a1);
        // goto LABEL_94;
    }

    // native EA: 0x46ef39b30440  ((La/Jb;)V)
    // lift confidence: low
    public void F(Jb arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v34;
            long v36;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v56;
            long v60;
            long v64;
            long v68;
            long v72;
            long v77;
            long v78;
            long v82;
            long v85;
            long v87;
            long v94;
            long v102;
            long v108;
            long v111;
            long v113;
            long v119;
            long v121;
            long v122;
            long v123;
            long v125;
            long v128;
            long v130;
            long v137;
            long v146;
            long v153;
            long v155;
            long v161;
            long v162;
            long v166;
            long v167;
            long v173;
            long v174;
            long v178;
            long v180;
            long v181;
            byte v182;
            long v184;
            long v185;
            long v191;
            long v193;
            long v199;
            long v201;
            long v202;
            long v207;
            long v211;
            long v213;
            long v219;
            long v221;
            long v224;
            long v228;
            long v230;
            long v236;
            long v237;
            long v242;
            long v244;
            long v247;
            long v248;
            long v250;
            long v252;
            long v257;
            long v258;
            long v262;
            long v264;
            long v266;
            long v273;
            long v278;
            long v287;
            long v289;
            long v295;
            long v298;
            long v299;
            long v301;
            long v302;
            long v309;
            long v310;
            long v316;
            long v317;
            long v321;
            long v323;
            long v324;
            byte v325;
            long v327;
            long v329;
            long v330;
            long v336;
            long v338;
            long v344;
            long v346;
            long v347;
            long v352;
            long v356;
            long v358;
            long v364;
            long v366;
            long v368;
            long v375;
            long v380;
            long v388;
            long v390;
            long v396;
            long v398;
            long v401;
            long v405;
            long v407;
            long v413;
            long v414;
            long v419;
            long v421;
            long v424;
            long v425;
            long v428;
            long v433;
            long v434;
            long v438;
            long v440;
            long v442;
            long v449;
            long v454;
            long v463;
            long v465;
            long v471;
            long v473;
            long v479;
            long v483;
            long v485;
            long v489;
            long v490;
            long v496;
            long v497;
            long v501;
            long v503;
            long v504;
            byte v508;
            long v510;
            long v516;
            long v518;
            long v521;
            long v526;
            long v527;
            long v531;
            long v533;
            long v535;
            long v542;
            long v547;
            long v556;
            long v558;
            long v564;
            long v566;
            long v567;
            long v574;
            long v576;
            long v582;
            long v583;
            long v588;
            long v590;
            long v593;
            long v595;
            long v601;
            long v603;
            long v605;
            long v609;
            long v614;
            long v618;
            long v625;
            long v626;
            long v627;
            long v628;
            long v630;
            long v633;

        v8 = hb.b ^ 0x425BDDA27023;
        if (((int)(NativeSupport.raw(40514, v625))) == 0) {
            v85 = Object.lookup();
            return;
            v87 = new Class[3];
            v87[0] = MethodHandles.Lookup.class;
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v94 = MethodType.methodType();
            v85.findStatic();
            v102 = new Class[2];
            v108 = GetStaticObjectField(Long.class);
            v102[0] = v108;
            v102[1] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v85;
            v113[1] = "R";
            v113[2] = v111;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 40514, v119);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v626 = (int)(v20.booleanValue());
        if (v626 != 0) {
            if (((int)(NativeSupport.raw(40516, v625))) != 0) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_120;
            }
            if (lookup == 0) {
                // goto LABEL_120;
            }
            v121 = Object.lookup();
            // goto LABEL_120;
            v184 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v185 = NativeSupport.raw(a1, 3, Class.class, 0);
            v184 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v185, 0, MethodHandles.Lookup.class);
            v184 = env;
            if (String.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v185, 1, String.class);
            v184 = env;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v185, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_120;
            }
            v191 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            // goto LABEL_120;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_120;
            }
            v193 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v121.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_120;
                }
                v199 = env;
                v633 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v184 = env;
                // label LABEL_202:
                v122 = NativeSupport.raw(a1);
                // goto LABEL_121;
                NativeSupport.raw(a1, v201, 0, v202);
                if (Long.class == 0) {
                    // goto LABEL_120;
                }
                v199 = env;
                v207 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v201[1] = v207;
                v201[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_120;
                }
                v211 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                v184 = env;
                v213 = NativeSupport.raw(a1, 3, Object.class, 0, v201, v191);
                v213[0] = v121;
                v213[1] = "\u00ce";
                v213[2] = v211;
                if (InternalUtil.class == 0) {
                    // goto LABEL_120;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_120;
                }
                v625 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_120;
                }
                v625 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                v219 = NewGlobalRef(v625);
                v625 = sub_46EF4360ED20(a1, 40516, v219);
                // label LABEL_19:
                v24 = env;
                if (Object.class == 0) {
                    v162 = NativeSupport.raw(a1);
                    // label LABEL_155:
                    v125 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_480;
                    }
                    if ((NativeSupport.raw(a1, v162, Pl.class)) == 0) {
                        v182 = v162 instanceof Pl;
                        // label LABEL_225:
                        if (v182 == 0) {
                            // goto LABEL_510;
                        }
                        // goto LABEL_226;
                    }
                    // label LABEL_157:
                    if (((int)(NativeSupport.raw(40518, v625))) != 0) {
                        // goto LABEL_158;
                    }
                    // label LABEL_174:
                    v181 = NativeSupport.exceptionOccurred();
                    // label LABEL_223:
                    v250 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_509;
                    }
                    v182 = NativeSupport.raw(a1, v181, Pl.class);
                    // goto LABEL_225;
                    v166 = env;
                    if (Class.class == 0) {
                        // goto LABEL_222;
                    }
                    v221 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v166 = env;
                    // label LABEL_222:
                    v181 = NativeSupport.raw(a1);
                    // goto LABEL_223;
                    NativeSupport.raw(a1, v221, 2, v224);
                    if (methodType == 0) {
                        // goto LABEL_174;
                    }
                    v228 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_174;
                    }
                    // goto LABEL_174;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_174;
                    }
                    v230 = env;
                    if (self.findStatic == 0) {
                        v181 = NativeSupport.raw(a1);
                        // goto LABEL_223;
                    }
                    v609 = NativeSupport.raw(a1, "c");
                    v180.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_174;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_564;
                    }
                    v236 = env;
                    v237 = NativeSupport.raw(a1, 3, Class.class, 0, v609, v228, MethodHandles.Lookup.class);
                    v236 = env;
                    NativeSupport.raw(a1, v237, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_221;
                    }
                    v242 = env;
                    if (Long.TYPE == 0) {
                        v248 = NativeSupport.raw(a1);
                        // goto LABEL_438;
                    }
                    v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v237[1] = v244;
                    v237[2] = Long.TYPE;
                    // label LABEL_221:
                    // label LABEL_438:
                    if ((v248 instanceof Pl) == 0) {
                        // goto LABEL_573;
                    }
                    // label LABEL_227:
                    if (((int)(NativeSupport.raw(40520, v625))) == 0) {
                        v264 = Object.lookup();
                        return;
                        v266 = new Class[3];
                        v266[0] = MethodHandles.Lookup.class;
                        v266[1] = String.class;
                        v266[2] = MethodType.class;
                        v273 = MethodType.methodType();
                        return;
                        v264.findStatic();
                        return;
                        v278 = new Class[3];
                        v278[0] = Object.class;
                        v278[1] = Long.TYPE;
                        v278[2] = Long.TYPE;
                        v287 = MethodType.methodType();
                        v289 = new Object[3];
                        v289[0] = v264;
                        v289[1] = "R";
                        v289[2] = v287;
                        v625 = InternalUtil.invokeMethodHandle();
                        v625 = InternalUtil.spreadOf();
                        v295 = NewGlobalRef(v625);
                        v625 = sub_46EF4360ED20(a1, 40520, v295);
                    }
                    v252 = new Object[3];
                    v252[0] = v248;
                    v257 = Long.valueOf();
                    v252[1] = v257;
                    v258 = Long.valueOf();
                    v252[2] = v258;
                    v262 = InternalUtil.invokeSpread();
                    if (v262 == 0) {
                        // goto LABEL_268;
                    }
                    // label LABEL_238:
                    Throw();
                    return;
                    v236 = env;
                    v473 = NativeSupport.raw(a1, 3, Object.class, 0, v237);
                    v473[0] = v180;
                    v473[1] = "R";
                    v473[2] = v247;
                    v625 = InternalUtil.invokeMethodHandle();
                    v625 = InternalUtil.spreadOf();
                    v479 = NewGlobalRef(v625);
                    v625 = sub_46EF4360ED20(a1, 40518, v479);
                    // label LABEL_158:
                    v166 = env;
                    v167 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v167[0] = v262;
                    v173 = Long.valueOf();
                    v167[1] = v173;
                    v174 = Long.valueOf();
                    v167[2] = v174;
                    v178 = InternalUtil.invokeSpread();
                    if (v178 != 0) {
                        Throw();
                    } else {
                        v298 = env;
                        if (NullPointerException.class == 0) {
                            v181 = NativeSupport.raw(a1);
                            // goto LABEL_223;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_174;
                    // goto LABEL_222;
                    // goto LABEL_221;
                    v248 = NativeSupport.raw(a1);
                    // goto LABEL_438;
                }
                v25 = NativeSupport.raw(a1, 3, Object.class, 0);
                v25[0] = v178;
                if (Long.class == 0) {
                    // goto LABEL_153;
                }
                if (Long.class == 0) {
                    // goto LABEL_153;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_153;
                }
                v31 = Long.valueOf();
                v25[1] = v31;
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                v32 = Long.valueOf();
                v25[2] = v32;
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                // label LABEL_153:
                v162 = NativeSupport.exceptionOccurred();
                // goto LABEL_155;
                v36 = v34.method();
                v626 = (int)(v36.booleanValue());
                if (((int)v626) == 0) {
                    return;
                }
                v627 = v626;
                if (self == 0) {
                    v301 = env;
                    if (NullPointerException.class == 0) {
                        v299 = NativeSupport.raw(a1);
                        // goto LABEL_287;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_277;
                    }
                }
                if (hb.class == 0) {
                    // goto LABEL_273;
                }
                if (self.r == 0) {
                    // goto LABEL_273;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_277;
                }
                if (((int)(NativeSupport.raw(40522, v625))) != 0) {
                    // label LABEL_38:
                    v40 = env;
                    v41 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v41[0] = self.r;
                    v47 = Long.valueOf();
                    v41[1] = v47;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_277;
                    }
                    v48 = Long.valueOf();
                    v41[2] = v48;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_277;
                    }
                    v52 = InternalUtil.invokeSpread();
                    v626 = (int)(v52.booleanValue());
                    if (((int)v626) == 0) {
                        return;
                    }
                    v627 = v626;
                    // goto LABEL_53;
                    v485 = env;
                    if (NullPointerException.class == 0) {
                        v123 = NativeSupport.raw(a1);
                        v125 = env;
                        if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                            v508 = v123 instanceof Pl;
                            // goto LABEL_496;
                        }
                        // label LABEL_453:
                        if (((int)(NativeSupport.raw(40528, v625))) != 0) {
                            // goto LABEL_454;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_473;
                        }
                        if (lookup == 0) {
                            // goto LABEL_473;
                        }
                        v503 = Object.lookup();
                        // goto LABEL_473;
                        v566 = env;
                        v567 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v566 = env;
                        NativeSupport.raw(a1, v567, 0, MethodHandles.Lookup.class);
                        v566 = env;
                        NativeSupport.raw(a1, v567, 1, String.class);
                        v566 = env;
                        NativeSupport.raw(a1, v567, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_473;
                        }
                        v574 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_473;
                        }
                        // goto LABEL_473;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_473;
                        }
                        v576 = env;
                        if (self.findStatic == 0) {
                            v504 = NativeSupport.raw(a1);
                            // goto LABEL_474;
                        }
                        v618 = NativeSupport.raw(a1, "c");
                        v503.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_473;
                        }
                        v582 = env;
                        v583 = NativeSupport.raw(a1, 3, Class.class, 0, v618, v574, MethodHandles.Lookup.class, v625);
                        v582 = env;
                        NativeSupport.raw(a1, v583, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_563;
                        }
                        v588 = env;
                        if (Long.TYPE == 0) {
                            v601 = NativeSupport.raw(a1);
                            // label LABEL_571:
                            if ((v601 instanceof Pl) != 0) {
                                // goto LABEL_498;
                            }
                            // label LABEL_573:
                            Throw(v601);
                            return;
                        }
                        v590 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v583[1] = v590;
                        v583[2] = Long.TYPE;
                        // label LABEL_563:
                        // goto LABEL_571;
                        v582 = env;
                        v595 = NativeSupport.raw(a1, 3, Object.class, 0, v583);
                        v595[0] = v503;
                        v595[1] = "R";
                        v595[2] = v593;
                        v625 = InternalUtil.invokeMethodHandle();
                        v625 = InternalUtil.spreadOf();
                        v605 = NewGlobalRef(v625);
                        v625 = sub_46EF4360ED20(a1, 40528, v605);
                        // label LABEL_454:
                        v489 = env;
                        if (Object.class != 0) {
                            v490 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v490[0] = v601;
                            if (Long.valueOf == 0) {
                                // goto LABEL_473;
                            }
                            v496 = Long.valueOf();
                            v490[1] = v496;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            v497 = Long.valueOf();
                            v490[2] = v497;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_473;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_473;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_473;
                            }
                            v501 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            if (v501 != 0) {
                                Throw();
                                // label LABEL_473:
                                v504 = NativeSupport.exceptionOccurred();
                                // goto LABEL_474;
                            }
                            v603 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_473;
                            v504 = NativeSupport.raw(a1);
                            // label LABEL_474:
                            v250 = env;
                            if ((NativeSupport.raw(a1, v504, Pl.class)) == 0) {
                                // goto LABEL_510;
                            }
                            // goto LABEL_497;
                            // goto LABEL_509;
                            v518 = NativeSupport.exceptionOccurred();
                        } else {
                            v518 = NativeSupport.raw(a1);
                        }
                        v250 = env;
                        v508 = NativeSupport.raw(a1, v518, Pl.class);
                        // label LABEL_496:
                        if (v508 != 0) {
                            // goto LABEL_497;
                        }
                        // label LABEL_510:
                        Throw(v518);
                        return;
                        // label LABEL_509:
                        NativeSupport.raw(a1);
                        // goto LABEL_510;
                        // goto LABEL_563;
                        v601 = NativeSupport.raw(a1);
                        // goto LABEL_571;
                        // goto LABEL_564;
                        v504 = NativeSupport.raw(a1);
                        // goto LABEL_474;
                        // label LABEL_480:
                        NativeSupport.raw(a1);
                        // label LABEL_481:
                        // goto LABEL_510;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_53:
                    v626 = v501.X;
                    if (((int)v626) == 0) {
                        return;
                    }
                    // goto LABEL_58;
                    v123 = NativeSupport.exceptionOccurred();
                    v125 = env;
                    if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                        if ((v123 instanceof Pl) == 0) {
                            // goto LABEL_510;
                        }
                        // label LABEL_497:
                        // label LABEL_498:
                        if (((int)(NativeSupport.raw(40531, v625))) == 0) {
                            v533 = Object.lookup();
                            return;
                            v535 = new Class[3];
                            v535[0] = MethodHandles.Lookup.class;
                            v535[1] = String.class;
                            v535[2] = MethodType.class;
                            v542 = MethodType.methodType();
                            return;
                            v533.findStatic();
                            return;
                            v547 = new Class[3];
                            v547[0] = Object.class;
                            v547[1] = Long.TYPE;
                            v547[2] = Long.TYPE;
                            v556 = MethodType.methodType();
                            v558 = new Object[3];
                            v558[0] = v533;
                            v558[1] = "R";
                            v558[2] = v556;
                            v625 = InternalUtil.invokeMethodHandle();
                            v625 = InternalUtil.spreadOf();
                            v564 = NewGlobalRef(v625);
                            v625 = sub_46EF4360ED20(a1, 40531, v564);
                        }
                        v521 = new Object[3];
                        v521[0] = v123;
                        v526 = Long.valueOf();
                        v521[1] = v526;
                        v527 = Long.valueOf();
                        v521[2] = v527;
                        v531 = InternalUtil.invokeSpread();
                        // goto LABEL_399;
                    }
                    // goto LABEL_453;
                    // goto LABEL_480;
                    // goto LABEL_277;
                    // goto LABEL_273;
                    // label LABEL_277:
                    v302 = NativeSupport.exceptionOccurred();
                    // goto LABEL_278;
                    // label LABEL_273:
                    v299 = NativeSupport.exceptionOccurred();
                    // goto LABEL_287;
                    v299 = NativeSupport.raw(a1);
                    // label LABEL_287:
                    v125 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_480;
                    }
                    if ((NativeSupport.raw(a1, v299, Pl.class)) == 0) {
                        v325 = v299 instanceof Pl;
                        // label LABEL_387:
                        if (v325 == 0) {
                            // goto LABEL_510;
                        }
                        // goto LABEL_388;
                    }
                    // label LABEL_289:
                    if (((int)(NativeSupport.raw(40525, v625))) != 0) {
                        // goto LABEL_290;
                    }
                    // label LABEL_306:
                    v324 = NativeSupport.exceptionOccurred();
                    // label LABEL_385:
                    v250 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_509;
                    }
                    v325 = NativeSupport.raw(a1, v324, Pl.class);
                    // goto LABEL_387;
                    v309 = env;
                    if (Class.class == 0) {
                        // goto LABEL_384;
                    }
                    v398 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v309 = env;
                    // label LABEL_384:
                    v324 = NativeSupport.raw(a1);
                    // goto LABEL_385;
                    NativeSupport.raw(a1, v398, 2, v401);
                    if (methodType == 0) {
                        // goto LABEL_306;
                    }
                    v405 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    // goto LABEL_306;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_306;
                    }
                    v407 = env;
                    if (self.findStatic == 0) {
                        v324 = NativeSupport.raw(a1);
                        // goto LABEL_385;
                    }
                    v614 = NativeSupport.raw(a1, "c");
                    v323.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    v413 = env;
                    v414 = NativeSupport.raw(a1, 3, Class.class, 0, v614, v405, MethodHandles.Lookup.class);
                    v413 = env;
                    NativeSupport.raw(a1, v414, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_383;
                    }
                    v419 = env;
                    if (Long.TYPE == 0) {
                        v425 = NativeSupport.raw(a1);
                        // goto LABEL_490;
                    }
                    v421 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v414[1] = v421;
                    v414[2] = Long.TYPE;
                    // label LABEL_383:
                    // label LABEL_490:
                    if ((v425 instanceof Pl) == 0) {
                        // goto LABEL_573;
                    }
                    // label LABEL_389:
                    if (((int)(NativeSupport.raw(40526, v625))) == 0) {
                        v440 = Object.lookup();
                        return;
                        v442 = new Class[3];
                        v442[0] = MethodHandles.Lookup.class;
                        v442[1] = String.class;
                        v442[2] = MethodType.class;
                        v449 = MethodType.methodType();
                        return;
                        v440.findStatic();
                        return;
                        v454 = new Class[3];
                        v454[0] = Object.class;
                        v454[1] = Long.TYPE;
                        v454[2] = Long.TYPE;
                        v463 = MethodType.methodType();
                        v465 = new Object[3];
                        v465[0] = v440;
                        v465[1] = "R";
                        v465[2] = v463;
                        v625 = InternalUtil.invokeMethodHandle();
                        v625 = InternalUtil.spreadOf();
                        v471 = NewGlobalRef(v625);
                        v625 = sub_46EF4360ED20(a1, 40526, v471);
                    }
                    v428 = new Object[3];
                    v428[0] = v425;
                    v433 = Long.valueOf();
                    v428[1] = v433;
                    v434 = Long.valueOf();
                    v428[2] = v434;
                    v438 = InternalUtil.invokeSpread();
                    // label LABEL_399:
                    if (v438 == 0) {
                        // label LABEL_269:
                        return;
                    }
                    // goto LABEL_238;
                    v413 = env;
                    v510 = NativeSupport.raw(a1, 3, Object.class, 0, v414);
                    v510[0] = v323;
                    v510[1] = "R";
                    v510[2] = v424;
                    v625 = InternalUtil.invokeMethodHandle();
                    v625 = InternalUtil.spreadOf();
                    v516 = NewGlobalRef(v625);
                    v625 = sub_46EF4360ED20(a1, 40525, v516);
                    // label LABEL_290:
                    v309 = env;
                    v310 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v310[0] = v438;
                    v316 = Long.valueOf();
                    v310[1] = v316;
                    v317 = Long.valueOf();
                    v310[2] = v317;
                    v321 = InternalUtil.invokeSpread();
                    if (v321 != 0) {
                        Throw();
                    } else {
                        v483 = env;
                        if (NullPointerException.class == 0) {
                            v324 = NativeSupport.raw(a1);
                            // goto LABEL_385;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_306;
                    // goto LABEL_384;
                    // goto LABEL_383;
                    v425 = NativeSupport.raw(a1);
                    // goto LABEL_490;
                    // label LABEL_564:
                    v123 = NativeSupport.exceptionOccurred();
                    // goto LABEL_481;
                }
                if (Object.class == 0) {
                    // goto LABEL_277;
                }
                if (lookup == 0) {
                    // goto LABEL_277;
                }
                v327 = Object.lookup();
                // goto LABEL_277;
                v329 = env;
                if (Class.class == 0) {
                    // goto LABEL_440;
                }
                v330 = NativeSupport.raw(a1, 3, Class.class, 0);
                v329 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, v330, 0, MethodHandles.Lookup.class);
                v329 = env;
                if (String.class == 0) {
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, v330, 1, String.class);
                v329 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, v330, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_277;
                }
                v336 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_277;
                }
                // goto LABEL_277;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_277;
                }
                v338 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "c");
                    v327.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_277;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_277;
                    }
                    v344 = env;
                    v633 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v329 = env;
                    // label LABEL_440:
                    v302 = NativeSupport.raw(a1);
                    // goto LABEL_278;
                    NativeSupport.raw(a1, v346, 0, v347);
                    if (Long.class == 0) {
                        // goto LABEL_277;
                    }
                    v344 = env;
                    v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v346[1] = v352;
                    v346[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_277;
                    }
                    v356 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_277;
                    }
                    v329 = env;
                    v358 = NativeSupport.raw(a1, 3, Object.class, 0, v346, v336);
                    v358[0] = v327;
                    v358[1] = "\u00ce";
                    v358[2] = v356;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_277;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_277;
                    }
                    v625 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_277;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_277;
                    }
                    v625 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_277;
                    }
                    v364 = NewGlobalRef(v625);
                    v625 = sub_46EF4360ED20(a1, 40522, v364);
                    // goto LABEL_38;
                    // goto LABEL_440;
                    v302 = NativeSupport.raw(a1);
                } else {
                    v302 = NativeSupport.raw(a1);
                }
                // label LABEL_278:
                v125 = env;
                if (Pl.class == 0) {
                    // goto LABEL_480;
                }
                if ((NativeSupport.raw(a1, v302, Pl.class)) == 0) {
                    if ((v302 instanceof Pl) == 0) {
                        // goto LABEL_510;
                    }
                    // label LABEL_388:
                    // goto LABEL_389;
                }
                // goto LABEL_289;
                // goto LABEL_120;
                // goto LABEL_153;
                // label LABEL_120:
                v122 = NativeSupport.exceptionOccurred();
                // goto LABEL_121;
                // goto LABEL_202;
                v122 = NativeSupport.raw(a1);
            } else {
                v122 = NativeSupport.raw(a1);
            }
            // label LABEL_121:
            v125 = env;
            if (Pl.class == 0) {
                // goto LABEL_480;
            }
            if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
                if ((v122 instanceof Pl) == 0) {
                    // goto LABEL_510;
                }
                // label LABEL_226:
                // goto LABEL_227;
            }
            // goto LABEL_157;
        }
        // label LABEL_58:
        v627 = 19828;
        v628 = hb.b ^ 0x7988D44AE94D1DCE;
        if (((int)(NativeSupport.raw(40532, v625))) == 0) {
            v128 = Object.lookup();
            return;
            v130 = new Class[3];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v137 = MethodType.methodType();
            return;
            v128.findStatic();
            v146 = new Class[2];
            v146[0] = Integer.TYPE;
            v146[1] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v128;
            v155[1] = "q";
            v155[2] = v153;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 40532, v161);
        }
        v56 = new Object[2];
        v60 = Integer.valueOf();
        v56[0] = v60;
        v64 = Long.valueOf();
        v56[1] = v64;
        v68 = InternalUtil.invokeSpread();
        v627 = v68.intValue();
        v122.X = (int)v627;
        if (((int)(NativeSupport.raw(40533, v625))) == 0) {
            v366 = Object.lookup();
            return;
            v368 = new Class[3];
            v368[0] = MethodHandles.Lookup.class;
            v368[1] = String.class;
            v368[2] = MethodType.class;
            v375 = MethodType.methodType();
            return;
            v630 = v366.findStatic();
            return;
            v380 = new Class[2];
            v380[0] = Long.TYPE;
            v380[1] = Long.TYPE;
            v388 = MethodType.methodType();
            v390 = new Object[3];
            v390[0] = v366;
            v390[1] = "R";
            v390[2] = v388;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v396 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 40533, v396);
        }
        v72 = new Object[2];
        v77 = Long.valueOf();
        v72[0] = v77;
        v78 = Long.valueOf();
        v72[1] = v78;
        v82 = InternalUtil.invokeSpread();
        if (v82 != 0) {
            v626 = v82.m(self);
            return;
        }
        // label LABEL_268:
        // goto LABEL_269;
    }

    // native EA: 0x46ef39b371c0  ((La/Yh;)V)
    // lift confidence: low
    public void k(Yh arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v24;
            long v25;
            long v30;
            long v31;
            long v35;
            byte v37;
            long v39;
            long v40;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            byte v56;
            long v58;
            long v59;
            long v64;
            long v65;
            long v69;
            long v71;
            long v72;
            long v74;
            long v76;
            long v83;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v110;
            long v111;
            long v113;
            long v116;
            long v117;
            long v123;
            long v124;
            long v128;
            long v130;
            long v131;
            long v133;
            long v135;
            long v137;
            long v138;
            byte v142;
            long v145;
            long v147;
            long v149;
            long v155;
            long v156;
            long v160;
            long v161;
            long v165;
            long v167;
            long v174;
            long v179;
            long v182;
            long v190;
            long v192;
            long v198;
            long v202;
            long v203;
            long v209;
            long v213;
            long v219;
            long v221;
            long v222;
            long v227;
            long v231;
            long v233;
            long v239;
            long v242;
            long v243;
            long v249;
            long v251;
            long v256;
            long v258;
            long v263;
            long v267;
            long v269;
            long v274;
            long v276;
            long v279;
            long v283;
            long v285;
            long v290;
            long v291;
            long v296;
            long v298;
            long v302;
            long v303;
            long v306;
            long v312;
            long v313;
            long v317;
            long v319;
            long v321;
            long v328;
            long v333;
            long v336;
            long v344;
            long v346;
            long v352;
            long v355;
            long v357;
            long v359;
            long v365;
            long v368;
            long v374;
            long v376;
            long v379;
            long v384;
            long v386;
            long v390;
            long v392;
            long v398;
            long v508;
            long v510;
            long v516;
            long v517;
            long v522;
            long v523;
            long v527;
            long v529;
            long v531;
            long v533;
            long v536;
            long v538;
            long v545;
            long v550;
            long v553;
            long v561;
            long v563;
            long v571;
            long v572;
            long v578;
            long v580;
            long v583;
            long v588;
            long v590;
            long v594;
            long v596;
            long v602;
            long v604;
            long v607;
            long v612;
            long v613;
            long v617;
            byte v619;
            long v620;
            long v623;
            long v625;
            long v631;
            long v639;
            long v644;
            long v646;
            long v648;
            long v654;
            long v656;
            long v660;
            long v664;
            long v668;
            int v670;
            long v677;
            long v683;
            long v690;
            long v696;
            long v699;
            long v701;
            long v707;
            long v714;
            long v718;
            long v726;
            long v730;
            long v736;
            long v738;
            long v739;
            long v740;
            long v741;

        if (((int)(NativeSupport.raw(40523, v736))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            v74.findStatic();
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v74;
            v101[1] = "R";
            v101[2] = v99;
            v736 = InternalUtil.invokeMethodHandle();
            v736 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 40523, v107);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (v22 == 0) {
            // label LABEL_33:
            if (self == 0) {
                v39 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
            }
            if (hb.class == 0) {
                // goto LABEL_127;
            }
            v39 = env;
            v40 = NativeSupport.raw(a1, self, self.d);
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (((int)(NativeSupport.raw(40530, v736))) != 0) {
                // goto LABEL_38;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            if (lookup == 0) {
                // goto LABEL_112;
            }
            v738 = Object.lookup();
            // goto LABEL_112;
            v242 = env;
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v242 = env;
            NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
            v242 = env;
            NativeSupport.raw(a1, v243, 1, String.class);
            v242 = env;
            NativeSupport.raw(a1, v243, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_112;
            }
            v249 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v251 = env;
            if (self.findStatic == 0) {
                v133 = NativeSupport.raw(a1);
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, "c");
            v740 = v738.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Boolean.class == 0) {
                // goto LABEL_112;
            }
            v256 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_308;
            }
            v741 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v242 = env;
            if (Class.class == 0) {
                // goto LABEL_291;
            }
            v258 = NativeSupport.raw(a1, 3, Class.class, 0);
            v242 = env;
            if (Object.class == 0) {
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, v258, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_112;
            }
            v256 = env;
            if (Long.TYPE == 0) {
                // label LABEL_308:
                v133 = NativeSupport.raw(a1);
                // goto LABEL_113;
            }
            v263 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v258[1] = v263;
            v258[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_112;
            }
            v267 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v242 = env;
            v269 = NativeSupport.raw(a1, 3, Object.class, 0, v258, v249);
            v269[0] = v738;
            v269[1] = "\u00ce";
            v269[2] = v267;
            if (InternalUtil.class == 0) {
                // goto LABEL_112;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_112;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_112;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v274 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 40530, v274);
            // label LABEL_38:
            v42 = env;
            if (Object.class == 0) {
                v145 = NativeSupport.raw(a1);
                // goto LABEL_128;
            }
            v44 = NativeSupport.raw(a1, 3, Object.class, 0);
            v44[0] = v40;
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_127;
            }
            v49 = Long.valueOf();
            v44[1] = v49;
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v50 = Long.valueOf();
            v44[2] = v50;
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v54 = InternalUtil.invokeSpread();
            v56 = v54.booleanValue();
            if (v56 == 0) {
                return;
            }
            if (v22 == 0) {
                // goto LABEL_456;
            }
            if (((int)(NativeSupport.raw(40535, v736))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_312;
                }
                if (lookup == 0) {
                    // goto LABEL_312;
                }
                v357 = Object.lookup();
                // goto LABEL_312;
                v58 = env;
                if (Class.class == 0) {
                    // goto LABEL_347;
                }
                v368 = NativeSupport.raw(a1, 3, Class.class, 0);
                v58 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v368, 0, MethodHandles.Lookup.class);
                v58 = env;
                if (String.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v368, 1, String.class);
                v58 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v368, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_312;
                }
                v374 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                // goto LABEL_312;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_312;
                }
                v376 = env;
                if (self.findStatic == 0) {
                    v72 = NativeSupport.raw(a1);
                    // goto LABEL_348;
                }
                v718 = NativeSupport.raw(a1, "c");
                v739 = v357.findStatic();
                // goto LABEL_312;
                v58 = env;
                if (Class.class == 0) {
                    // goto LABEL_347;
                }
                v379 = NativeSupport.raw(a1, 3, Class.class, 0, v718, v374, MethodHandles.Lookup.class, v736);
                v58 = env;
                if (Object.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v379, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_312;
                }
                v384 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_452:
                    v72 = NativeSupport.raw(a1);
                    // label LABEL_348:
                    v113 = env;
                    if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
                        if ((v72 instanceof Pl) != 0) {
                            // goto LABEL_397;
                        }
                        // goto LABEL_504;
                    }
                    // goto LABEL_350;
                    // goto LABEL_446;
                }
                v386 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v379[1] = v386;
                v379[2] = Long.TYPE;
                // label LABEL_312:
                // goto LABEL_348;
                v58 = env;
                if (Object.class == 0) {
                    // label LABEL_347:
                    v72 = NativeSupport.raw(a1);
                    // goto LABEL_348;
                }
                v392 = NativeSupport.raw(a1, 3, Object.class, 0, v379);
                v392[0] = v357;
                v392[1] = "\u00ce";
                v392[2] = v390;
                if (InternalUtil.class == 0) {
                    // goto LABEL_312;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_312;
                }
                v736 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_312;
                }
                v736 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                v398 = NewGlobalRef(v736);
                v736 = sub_46EF4360ED20(a1, 40535, v398);
            }
            v58 = env;
            v59 = NativeSupport.raw(a1, 3, Object.class, 0);
            v59[0] = arg0;
            v64 = Long.valueOf();
            v59[1] = v64;
            v65 = Long.valueOf();
            v59[2] = v65;
            v69 = InternalUtil.invokeSpread();
            v71 = env;
            if (NativeSupport.hasException()) {
                v72 = NativeSupport.raw(a1);
                // goto LABEL_348;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                v384 = env;
                v508 = NativeSupport.raw(a1, LD.class, LD.z);
                v510 = env;
                if ((NativeSupport.raw(a1, v69, v508)) == 0) {
                    return;
                }
                // label LABEL_456:
                if (((int)(NativeSupport.raw(40544, v736))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_471;
                    }
                    if (lookup == 0) {
                        // goto LABEL_471;
                    }
                    v533 = Object.lookup();
                    // goto LABEL_471;
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_641;
                    }
                    v572 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v571 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v572, 0, MethodHandles.Lookup.class);
                    v571 = env;
                    if (String.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v572, 1, String.class);
                    v571 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v572, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_471;
                    }
                    v578 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    // goto LABEL_471;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_471;
                    }
                    v580 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_642;
                    }
                    v726 = NativeSupport.raw(a1, "c");
                    v739 = v533.findStatic();
                    // goto LABEL_471;
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_641;
                    }
                    v583 = NativeSupport.raw(a1, 3, Class.class, 0, v726, v578, MethodHandles.Lookup.class);
                    v571 = env;
                    if (Object.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v583, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    v588 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_643;
                    }
                    v590 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v583[1] = v590;
                    v583[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_471;
                    }
                    v594 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v571 = env;
                    if (Object.class == 0) {
                        // goto LABEL_641;
                    }
                    v596 = NativeSupport.raw(a1, 3, Object.class, 0, v583);
                    v596[0] = v533;
                    v596[1] = "\u00ce";
                    v596[2] = v594;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_471;
                    }
                    v736 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_471;
                    }
                    v736 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v602 = NewGlobalRef(v736);
                    v736 = sub_46EF4360ED20(a1, 40544, v602);
                }
                v516 = env;
                v517 = NativeSupport.raw(a1, 3, Object.class, 0);
                v517[0] = arg0;
                if (Long.class == 0) {
                    // goto LABEL_471;
                }
                if (Long.class == 0) {
                    // goto LABEL_471;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_471;
                }
                v522 = Long.valueOf();
                v517[1] = v522;
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                v523 = Long.valueOf();
                v517[2] = v523;
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_471;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_471;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_471;
                }
                v527 = InternalUtil.invokeSpread();
                v529 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_467:
                    v531 = NativeSupport.raw(a1);
                    // label LABEL_472:
                    v135 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_503;
                    }
                    if ((NativeSupport.raw(a1, v531, Pl.class)) == 0) {
                        // goto LABEL_504;
                    }
                    // goto LABEL_474;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_471;
                }
                if (self == 0) {
                    v588 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_643;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                }
                if (hb.class == 0) {
                    // goto LABEL_471;
                }
                v588 = env;
                v604 = NativeSupport.raw(a1, self, self.N);
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (((int)(NativeSupport.raw(40545, v736))) != 0) {
                    // label LABEL_542:
                    v571 = env;
                    if (Object.class == 0) {
                        // goto LABEL_641;
                    }
                    v607 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v607[0] = v604;
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_471;
                    }
                    v612 = Long.valueOf();
                    v607[1] = v612;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v613 = Long.valueOf();
                    v607[2] = v613;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_471;
                    }
                    v617 = InternalUtil.invokeSpread();
                    v529 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_467;
                    }
                    v619 = NativeSupport.raw(a1);
                    v620 = env;
                    if (v619 != 0) {
                        // label LABEL_647:
                        v531 = NativeSupport.raw(a1);
                        // goto LABEL_472;
                    }
                    if ((NativeSupport.raw(a1, v527, v617)) == 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(40549, v736))) != 0) {
                        // goto LABEL_583;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_471;
                    }
                    if (lookup == 0) {
                        // goto LABEL_471;
                    }
                    v623 = Object.lookup();
                    // goto LABEL_471;
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_641;
                    }
                    v625 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v571 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v625, 0, MethodHandles.Lookup.class);
                    v571 = env;
                    if (String.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v625, 1, String.class);
                    v571 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v625, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_471;
                    }
                    v631 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    // goto LABEL_471;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_471;
                    }
                    v580 = env;
                    NativeSupport.raw(a1, aBxes);
                    v738 = v623.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_471;
                    }
                    v620 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_646;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_641;
                    }
                    v639 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v639[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    v620 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_646:
                        // goto LABEL_647;
                    }
                    v644 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v639[1] = v644;
                    if (MethodType.class == 0) {
                        // goto LABEL_471;
                    }
                    v646 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v571 = env;
                    if (Object.class == 0) {
                        // label LABEL_641:
                        v531 = NativeSupport.raw(a1);
                        // goto LABEL_472;
                    }
                    v648 = NativeSupport.raw(a1, 3, Object.class, 0, v639, v631);
                    v648[0] = v623;
                    v648[1] = "q";
                    v648[2] = v646;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_471;
                    }
                    v736 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_471;
                    }
                    v736 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v654 = NewGlobalRef(v736);
                    v736 = sub_46EF4360ED20(a1, 40549, v654);
                    // label LABEL_583:
                    v571 = env;
                    v656 = NativeSupport.raw(a1, 2, Object.class, 0, v607);
                    if (Integer.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_471;
                    }
                    v660 = Integer.valueOf();
                    v656[0] = v660;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_471;
                    }
                    v664 = Long.valueOf();
                    v656[1] = v664;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_471;
                    }
                    v668 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_471;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_471;
                    }
                    v670 = v668.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    // label LABEL_602:
                    self.L = v670;
                    return;
                    // goto LABEL_471;
                    v620 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_602;
                    // label LABEL_471:
                    v531 = NativeSupport.exceptionOccurred();
                    // goto LABEL_472;
                    // goto LABEL_646;
                    // goto LABEL_641;
                    // label LABEL_642:
                    v531 = NativeSupport.raw(a1);
                    // goto LABEL_472;
                }
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                if (lookup == 0) {
                    // goto LABEL_471;
                }
                v738 = Object.lookup();
                // goto LABEL_471;
                v571 = env;
                if (Class.class == 0) {
                    // goto LABEL_641;
                }
                v677 = NativeSupport.raw(a1, 3, Class.class, 0);
                v571 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_641;
                }
                NativeSupport.raw(a1, v677, 0, MethodHandles.Lookup.class);
                v571 = env;
                if (String.class == 0) {
                    // goto LABEL_641;
                }
                NativeSupport.raw(a1, v677, 1, String.class);
                v571 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_641;
                }
                NativeSupport.raw(a1, v677, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_471;
                }
                v683 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (hb.class == 0) {
                    // goto LABEL_471;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                v580 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_642;
                }
                v730 = NativeSupport.raw(a1, "c");
                v738 = v738.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (fS.class == 0) {
                    // goto LABEL_471;
                }
                v571 = env;
                if (Class.class == 0) {
                    // goto LABEL_641;
                }
                v690 = NativeSupport.raw(a1, 3, Class.class, 0, v730, v683, MethodHandles.Lookup.class);
                v571 = env;
                if (Object.class == 0) {
                    // goto LABEL_641;
                }
                NativeSupport.raw(a1, v690, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_471;
                }
                v588 = env;
                v696 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v690[1] = v696;
                v690[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                v699 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                v571 = env;
                if (Object.class == 0) {
                    // goto LABEL_641;
                }
                v701 = NativeSupport.raw(a1, 3, Object.class, 0, v690);
                v701[0] = v738;
                v701[1] = "\u00ce";
                v701[2] = v699;
                if (InternalUtil.class == 0) {
                    // goto LABEL_471;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_471;
                }
                v736 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_471;
                }
                v736 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                v707 = NewGlobalRef(v736);
                v736 = sub_46EF4360ED20(a1, 40545, v707);
                // goto LABEL_542;
                // label LABEL_643:
                v531 = NativeSupport.raw(a1);
                // goto LABEL_472;
                v111 = NativeSupport.raw(a1);
                v147 = env;
                if ((NativeSupport.raw(a1, v111, Pl.class)) != 0) {
                    // label LABEL_474:
                    if (((int)(NativeSupport.raw(40553, v736))) != 0) {
                        // label LABEL_131:
                        v149 = new Object[3];
                        v149[0] = v111;
                        v155 = Long.valueOf();
                        v149[1] = v155;
                        v156 = Long.valueOf();
                        v149[2] = v156;
                        v160 = InternalUtil.invokeSpread();
                        if (v160 == 0) {
                            // goto LABEL_300;
                        }
                        v161 = env;
                        // label LABEL_510:
                        NativeSupport.raw(a1, v160);
                        return;
                    }
                    v536 = Object.lookup();
                    return;
                    v538 = new Class[3];
                    v538[0] = MethodHandles.Lookup.class;
                    v538[1] = String.class;
                    v538[2] = MethodType.class;
                    v545 = MethodType.methodType();
                    return;
                    v536.findStatic();
                    return;
                    v550 = new Class[3];
                    v553 = env;
                    NativeSupport.raw(a1, v550, 0, Object.class);
                    v550[1] = Long.TYPE;
                    v550[2] = Long.TYPE;
                    v561 = MethodType.methodType();
                    v563 = new Object[3];
                    v563[0] = v536;
                    v563[1] = "R";
                    v563[2] = v561;
                    v736 = InternalUtil.invokeMethodHandle();
                    v736 = InternalUtil.spreadOf();
                    v198 = NewGlobalRef(v736);
                    // label LABEL_170:
                    v736 = sub_46EF4360ED20(a1, 40553, v198);
                    // goto LABEL_131;
                }
                // label LABEL_509:
                v161 = env;
                // goto LABEL_510;
                // label LABEL_508:
                NativeSupport.raw(a1);
                // goto LABEL_509;
                // goto LABEL_452;
            }
            // goto LABEL_312;
            // goto LABEL_347;
            // goto LABEL_112;
            // goto LABEL_127;
            // label LABEL_112:
            v133 = NativeSupport.exceptionOccurred();
            // label LABEL_113:
            v135 = env;
            if (Pl.class == 0) {
                // goto LABEL_503;
            }
            if ((NativeSupport.raw(a1, v133, Pl.class)) == 0) {
                // goto LABEL_504;
            }
            // goto LABEL_130;
            // label LABEL_127:
            v145 = NativeSupport.exceptionOccurred();
            // goto LABEL_128;
            // label LABEL_291:
            v133 = NativeSupport.raw(a1);
            // goto LABEL_113;
            // label LABEL_126:
            v145 = NativeSupport.raw(a1);
            // label LABEL_128:
            v147 = env;
            if (Pl.class == 0) {
                // goto LABEL_508;
            }
            if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                // goto LABEL_509;
            }
            // label LABEL_130:
            if (((int)(NativeSupport.raw(40534, v736))) != 0) {
                // goto LABEL_131;
            }
            v165 = Object.lookup();
            return;
            v167 = new Class[3];
            v167[0] = MethodHandles.Lookup.class;
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v174 = MethodType.methodType();
            return;
            v165.findStatic();
            return;
            v179 = new Class[3];
            v182 = env;
            NativeSupport.raw(a1, v179, 0, Object.class);
            v179[1] = Long.TYPE;
            v179[2] = Long.TYPE;
            v190 = MethodType.methodType();
            v192 = new Object[3];
            v192[0] = v165;
            v192[1] = "R";
            v192[2] = v190;
            v736 = InternalUtil.invokeMethodHandle();
            v736 = InternalUtil.spreadOf();
            v198 = NewGlobalRef(v736);
            // goto LABEL_170;
        }
        if (((int)(NativeSupport.raw(40524, v736))) != 0) {
            // goto LABEL_19;
        }
        // label LABEL_95:
        v110 = NativeSupport.exceptionOccurred();
        // goto LABEL_96;
        v202 = env;
        if (Class.class == 0) {
            // goto LABEL_197;
        }
        v203 = NativeSupport.raw(a1, 3, Class.class, 0);
        v202 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v203, 0, MethodHandles.Lookup.class);
        v202 = env;
        if (String.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v203, 1, String.class);
        v202 = env;
        if (MethodType.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v203, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_95;
        }
        v209 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (hb.class == 0) {
            // goto LABEL_95;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        v213 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v739 = v109.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (Boolean.class == 0) {
                // goto LABEL_95;
            }
            v219 = env;
            v740 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v202 = env;
            // label LABEL_197:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_96;
            NativeSupport.raw(a1, v221, 0, v222);
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            v219 = env;
            v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v221[1] = v227;
            v221[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_95;
            }
            v231 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v202 = env;
            v233 = NativeSupport.raw(a1, 3, Object.class, 0, v221, v209);
            v233[0] = v109;
            v233[1] = "\u00ce";
            v233[2] = v231;
            v736 = InternalUtil.invokeMethodHandle();
            v736 = InternalUtil.spreadOf();
            v239 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 40524, v239);
            // label LABEL_19:
            v24 = env;
            if (Object.class == 0) {
                v111 = NativeSupport.raw(a1);
                v113 = env;
                if (Pl.class == 0) {
                    // goto LABEL_446;
                }
                if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                    if ((v111 instanceof Pl) == 0) {
                        // goto LABEL_504;
                    }
                    // goto LABEL_250;
                }
                // goto LABEL_98;
            }
            v25 = NativeSupport.raw(a1, 3, Object.class, 0);
            v25[0] = self;
            v30 = Long.valueOf();
            v25[1] = v30;
            v31 = Long.valueOf();
            v25[2] = v31;
            v35 = InternalUtil.invokeSpread();
            v37 = v35.booleanValue();
            if (v37 == 0) {
                return;
            }
            // goto LABEL_33;
            // goto LABEL_95;
            // goto LABEL_95;
            // goto LABEL_197;
            v110 = NativeSupport.raw(a1);
        } else {
            v110 = NativeSupport.raw(a1);
        }
        // label LABEL_96:
        v113 = env;
        if (Pl.class == 0) {
            // goto LABEL_446;
        }
        if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
            v138 = env;
            // label LABEL_121:
            v142 = NativeSupport.raw(a1, v110, Pl.class);
            // label LABEL_249:
            if (v142 == 0) {
                // goto LABEL_504;
            }
            // label LABEL_250:
            if (((int)(NativeSupport.raw(40529, v736))) == 0) {
                v319 = Object.lookup();
                return;
                v321 = new Class[3];
                v321[0] = MethodHandles.Lookup.class;
                v321[1] = String.class;
                v321[2] = MethodType.class;
                v328 = MethodType.methodType();
                return;
                v319.findStatic();
                return;
                v333 = new Class[3];
                v336 = env;
                NativeSupport.raw(a1, v333, 0, Object.class);
                v333[1] = Long.TYPE;
                v333[2] = Long.TYPE;
                v344 = MethodType.methodType();
                v346 = new Object[3];
                v346[0] = v319;
                v346[1] = "R";
                v346[2] = v344;
                v736 = InternalUtil.invokeMethodHandle();
                v736 = InternalUtil.spreadOf();
                v352 = NewGlobalRef(v736);
                v736 = sub_46EF4360ED20(a1, 40529, v352);
            }
            v306 = new Object[3];
            v306[0] = v110;
            v312 = Long.valueOf();
            v306[1] = v312;
            v313 = Long.valueOf();
            v306[2] = v313;
            v317 = InternalUtil.invokeSpread();
            if (v317 == 0) {
                // goto LABEL_300;
            }
            // goto LABEL_261;
        }
        // label LABEL_98:
        if (((int)(NativeSupport.raw(40527, v736))) != 0) {
            // goto LABEL_99;
        }
        if (Object.class == 0) {
            // goto LABEL_119;
        }
        if (lookup == 0) {
            // goto LABEL_119;
        }
        v137 = Object.lookup();
        // goto LABEL_119;
        v116 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v276 = NativeSupport.raw(a1, 3, Class.class, 0);
        v116 = env;
        // label LABEL_246:
        v131 = NativeSupport.raw(a1);
        // goto LABEL_247;
        NativeSupport.raw(a1, v276, 2, v279);
        if (methodType == 0) {
            // goto LABEL_119;
        }
        v283 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        // goto LABEL_119;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        v285 = env;
        if (self.findStatic == 0) {
            v131 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        v714 = NativeSupport.raw(a1, "c");
        v137.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (Pl.class == 0) {
            // goto LABEL_304;
        }
        v290 = env;
        v291 = NativeSupport.raw(a1, 3, Class.class, 0, v714, v283, MethodHandles.Lookup.class);
        v290 = env;
        NativeSupport.raw(a1, v291, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_245;
        }
        v296 = env;
        if (Long.TYPE == 0) {
            v303 = NativeSupport.raw(a1);
            // goto LABEL_321;
        }
        v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v291[1] = v298;
        v291[2] = Long.TYPE;
        // label LABEL_245:
        // label LABEL_321:
        v138 = env;
        // goto LABEL_121;
        v290 = env;
        v359 = NativeSupport.raw(a1, 3, Object.class, 0, v291);
        v359[0] = v137;
        v359[1] = "R";
        v359[2] = v302;
        v736 = InternalUtil.invokeMethodHandle();
        v736 = InternalUtil.spreadOf();
        v365 = NewGlobalRef(v736);
        v736 = sub_46EF4360ED20(a1, 40527, v365);
        // label LABEL_99:
        v116 = env;
        v117 = NativeSupport.raw(a1, 3, Object.class, 0);
        v117[0] = v303;
        v123 = Long.valueOf();
        v117[1] = v123;
        v124 = Long.valueOf();
        v117[2] = v124;
        v128 = InternalUtil.invokeSpread();
        v130 = env;
        if (NativeSupport.hasException()) {
            v131 = NativeSupport.raw(a1);
            // label LABEL_247:
            v135 = env;
            if (Pl.class == 0) {
                // goto LABEL_503;
            }
            v142 = NativeSupport.raw(a1, v131, Pl.class);
            // goto LABEL_249;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v128 != 0) {
                Throw(v128);
            } else {
                v355 = env;
                if (NullPointerException.class == 0) {
                    v131 = NativeSupport.raw(a1);
                    // goto LABEL_247;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_119:
        v131 = NativeSupport.exceptionOccurred();
        // goto LABEL_247;
        // goto LABEL_246;
        // goto LABEL_245;
        v303 = NativeSupport.raw(a1);
        // goto LABEL_321;
    }

    // native EA: 0x46ef39b3ee80  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void w(Object[] arg0) {
            byte v8;
            long v12;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v50;
            long v55;
            long v56;
            long v60;
            byte v62;
            long v68;
            int v72;
            long v73;
            long v74;
            long v87;
            long v88;
            long v92;
            long v93;
            long v96;
            long v98;
            long v103;
            long v104;
            long v108;
            long v111;
            long v113;
            long v120;
            long v125;
            long v134;
            long v136;
            long v142;
            long v144;
            long v146;
            long v153;
            long v167;
            long v169;
            long v175;
            long v178;
            long v180;
            long v183;
            long v188;
            long v194;
            long v201;
            long v203;
            long v207;
            long v210;
            long v212;
            long v219;
            long v226;
            long v234;
            long v235;
            long v241;
            long v257;
            Object[] v259 = new Object[6];
            long v260;
            long v261;
            long v262;

        if (arg0 == 0) {
            // goto LABEL_83;
        }
        if (arg0.length <= 0) {
            // goto LABEL_83;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_83:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_123;
        }
        v12 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_123;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_124;
        }
        if ((arg0[1] instanceof zr) == 0) {
            // goto LABEL_124;
        }
        v262 = hb.b ^ v12;
        v19 = (hb.b ^ v12) ^ 0x3B914B70C4D3;
        if (arg0[1] == 0) {
            if (self == 0) {
                v92 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_187;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_108:
                    v93 = NativeSupport.exceptionOccurred();
                    // goto LABEL_109;
                }
            }
            if (hb.class == 0) {
                // goto LABEL_108;
            }
            if (self.k == 0) {
                // goto LABEL_108;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (Object.class == 0) {
                // goto LABEL_108;
            }
            // goto LABEL_108;
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            v87 = env;
            if (Long.valueOf == 0) {
                v93 = NativeSupport.raw(a1);
                // goto LABEL_109;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v88 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v262 ^ 0xAEA32111B78[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (HV.class == 0) {
                // goto LABEL_108;
            }
            if (self.g == 0) {
                // goto LABEL_108;
            }
            if (self.k != 0) {
                self.k.g(v262 ^ 0xAEA32111B78);
                return;
                // goto LABEL_108;
            }
            v92 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_108;
            // label LABEL_187:
            v93 = NativeSupport.raw(a1);
            // label LABEL_109:
            v96 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v93, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(40536, v257))) == 0) {
                        v111 = Object.lookup();
                        return;
                        v113 = new Class[3];
                        v113[0] = MethodHandles.Lookup.class;
                        v113[1] = String.class;
                        v113[2] = MethodType.class;
                        v120 = MethodType.methodType();
                        return;
                        v111.findStatic();
                        return;
                        v125 = new Class[3];
                        v125[0] = Object.class;
                        v125[1] = Long.TYPE;
                        v125[2] = Long.TYPE;
                        v134 = MethodType.methodType();
                        v136 = new Object[3];
                        v136[0] = v111;
                        v136[1] = "R";
                        v136[2] = v134;
                        v257 = InternalUtil.invokeMethodHandle();
                        v257 = InternalUtil.spreadOf();
                        v142 = NewGlobalRef(v257);
                        v257 = sub_46EF4360ED20(a1, 40536, v142);
                    }
                    v98 = new Object[3];
                    v98[0] = v93;
                    v103 = Long.valueOf();
                    v98[1] = v103;
                    v104 = Long.valueOf();
                    v98[2] = v104;
                    v108 = InternalUtil.invokeSpread();
                    if (v108 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_123:
                    // label LABEL_124:
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v93);
            return;
        }
        if (((int)(NativeSupport.raw(40537, v257))) == 0) {
            v144 = Object.lookup();
            return;
            v146 = new Class[3];
            v146[0] = MethodHandles.Lookup.class;
            v146[1] = String.class;
            v146[2] = MethodType.class;
            v153 = MethodType.methodType();
            v261 = v144.findStatic();
            return;
            v260 = new Class[2];
            v260[0] = Long.TYPE;
            v260[1] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v144;
            v169[1] = "N";
            v169[2] = v167;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 40537, v175);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(40538, v257))) == 0) {
            v178 = Object.lookup();
            return;
            v180 = new Class[3];
            v183 = env;
            NativeSupport.raw(a1, v180, 0, MethodHandles.Lookup.class);
            v180[1] = String.class;
            v180[2] = MethodType.class;
            v188 = MethodType.methodType();
            v178.findStatic();
            return;
            v194 = new Class[3];
            v194[0] = Object.class;
            v194[1] = Long.TYPE;
            v194[2] = Long.TYPE;
            v201 = MethodType.methodType();
            v203 = new Object[3];
            v203[0] = v178;
            v203[1] = "\u00ce";
            v203[2] = v201;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 40538, v207);
        }
        v34 = new Object[3];
        v34[0] = v32;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(40539, v257))) == 0) {
            v210 = Object.lookup();
            return;
            v212 = new Class[3];
            v212[0] = MethodHandles.Lookup.class;
            v212[1] = String.class;
            v212[2] = MethodType.class;
            v219 = MethodType.methodType();
            return;
            v262 = v210.findStatic();
            v226 = new Class[3];
            v226[0] = Object.class;
            v226[1] = Long.TYPE;
            v226[2] = Long.TYPE;
            v234 = MethodType.methodType();
            v235 = new Object[3];
            v235[0] = v210;
            v235[1] = "\u00ce";
            v235[2] = v234;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v241 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 40539, v241);
        }
        v50 = new Object[3];
        v50[0] = self.I;
        v55 = Long.valueOf();
        v50[1] = v55;
        v56 = Long.valueOf();
        v50[2] = v56;
        v60 = InternalUtil.invokeSpread();
        v62 = v60 instanceof Double;
        if (v62 == 0) {
            // label LABEL_246:
            return;
        }
        if (v60 == 0) {
            // goto LABEL_244;
        }
        return;
        v68 = Double.valueOf(v60.doubleValue());
        v60.doubleValue()[0] = /*value unresolved*/ null;
        v72 = v60.doubleValue();
        v72[0] = /*value unresolved*/ null;
        v73 = fp.P(v44, arg0[1]);
        v74 = fp.P(v44, arg0[1]);
        if ((fp.P(v44, arg0[1])) == 0) {
            // label LABEL_244:
            // goto LABEL_246;
        }
        v74[0] = /*value unresolved*/ null;
        if (v108.k != 0) {
            v108.k.O(fp.P(v44, arg0[1]));
            return;
        }
        // goto LABEL_244;
    }

    // native EA: 0x46ef39b41ea0  (([Ljava/lang/Object;)F)
    // lift confidence: low
     float c(Object[] arg0) {
            byte v8;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v38;
            long v39;
            long v43;
            long v51;
            long v53;
            long v56;
            long v61;
            long v70;
            long v73;
            long v81;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v108;
            long v111;
            long v120;
            long v122;
            long v128;
            long v133;

        if (arg0 == 0) {
            // label LABEL_43:
            // goto LABEL_46;
        }
        if (arg0.length <= 0) {
            // goto LABEL_46;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_46:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_43;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(40540, v133))) == 0) {
            v51 = Object.lookup();
            return 0.0f;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v61 = MethodType.methodType();
            v51.findStatic();
            v70 = new Class[3];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, Object.class);
            v70[1] = Long.TYPE;
            v70[2] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v51;
            v83[1] = "\u00ce";
            v83[2] = v81;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 40540, v89);
        }
        v17 = new Object[3];
        v17[0] = self.h;
        v22 = Long.valueOf();
        v17[1] = v22;
        v23 = Long.valueOf();
        v17[2] = v23;
        v27 = InternalUtil.invokeSpread();
        v27.floatValue();
        if (((int)(NativeSupport.raw(40542, v133))) == 0) {
            v92 = Object.lookup();
            return 0.0f;
            v94 = new Class[3];
            v94[0] = MethodHandles.Lookup.class;
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v100 = MethodType.methodType();
            return 0.0f;
            v92.findStatic();
            v108 = new Class[3];
            v111 = env;
            NativeSupport.raw(a1, v108, 0, Object.class);
            v108[1] = Long.TYPE;
            v108[2] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v92;
            v122[1] = "\u00ce";
            v122[2] = v120;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 40542, v128);
        }
        v33 = new Object[3];
        v33[0] = self.I;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        v43.floatValue();
    }

    // native EA: 0x46ef39b43500  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void O(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v31;
            long v37;
            long v38;
            long v40;
            long v42;
            long v44;
            long v50;
            long v51;
            long v55;
            long v57;
            long v63;
            long v64;
            long v68;
            long v74;
            long v76;
            long v83;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v110;
            long v111;
            long v112;
            long v114;
            long v115;
            long v117;
            long v119;
            long v120;
            long v126;
            long v127;
            long v131;
            long v133;
            long v134;
            long v136;
            long v137;
            long v144;
            long v146;
            long v150;
            long v154;
            long v157;
            long v160;
            long v162;
            long v168;
            long v170;
            long v173;
            long v177;
            long v179;
            long v185;
            long v186;
            long v191;
            long v193;
            long v196;
            long v197;
            long v200;
            long v201;
            long v207;
            long v208;
            long v212;
            long v214;
            long v215;
            long v217;
            long v220;
            long v224;
            long v226;
            long v232;
            long v233;
            long v238;
            long v240;
            long v243;
            long v244;
            long v247;
            long v252;
            long v253;
            long v257;
            long v260;
            long v262;
            long v269;
            long v274;
            long v283;
            long v285;
            long v291;
            long v295;
            long v297;
            long v304;
            long v309;
            long v314;
            long v318;
            long v320;
            long v326;
            long v328;
            long v330;
            long v332;
            long v338;
            long v342;
            long v348;
            long v351;
            long v353;
            long v356;
            long v360;
            long v369;
            long v375;
            long v378;
            long v380;
            long v386;
            long v388;
            long v399;
            long v400;
            long v403;
            long v411;
            long v414;
            long v415;
            byte v418;
            long v420;
            long v421;
            long v423;
            long v425;
            long v431;
            long v432;
            long v435;
            long v437;
            long v438;
            long v445;
            long v447;
            long v451;
            long v455;
            long v457;
            long v460;
            long v462;
            long v468;
            long v470;
            long v471;
            long v477;
            long v478;
            long v482;
            long v484;
            long v486;
            long v493;
            long v497;
            long v503;
            long v506;
            long v508;
            long v514;
            long v516;
            long v517;
            long v523;
            long v524;
            long v528;
            long v530;
            long v532;
            long v539;
            long v546;
            long v552;
            long v555;
            long v557;
            long v563;
            long v565;
            long v571;
            long v572;
            long v576;
            long v578;
            long v584;
            long v586;
            long v587;
            long v590;
            long v594;
            long v596;
            long v602;
            long v603;
            long v608;
            long v610;
            long v613;
            long v615;
            long v621;
            long v625;
            long v627;
            long v628;
            long v631;
            long v635;
            long v637;
            long v643;
            long v644;
            long v649;
            long v651;
            long v654;
            long v656;
            long v662;
            long v663;
            long v667;
            long v669;
            long v676;
            long v681;
            long v690;
            long v692;
            long v698;
            long v700;
            long v705;
            long v706;
            long v710;
            long v714;
            long v716;
            long v718;
            long v720;
            long v727;
            long v732;
            long v741;
            long v743;
            long v750;
            long v752;
            long v759;
            long v764;
            long v772;
            long v774;
            long v780;
            long v782;
            long v787;
            long v788;
            long v792;
            long v794;
            long v796;
            long v803;
            long v808;
            long v817;
            long v819;
            long v825;
            long v827;
            long v832;
            long v833;
            long v837;
            long v839;
            long v841;
            long v848;
            long v856;
            long v865;
            long v867;
            long v871;
            long v873;
            long v878;
            long v879;
            long v883;
            long v885;
            long v887;
            long v893;
            long v894;
            long v898;
            byte v899;
            long v900;
            long v903;
            long v905;
            long v912;
            long v917;
            long v926;
            long v928;
            long v934;
            long v936;
            long v942;
            long v943;
            long v947;
            long v949;
            long v951;
            long v958;
            long v963;
            long v971;
            long v973;
            long v979;
            long v981;
            long v986;
            long v987;
            long v991;
            long v994;
            long v996;
            long v999;
            long v1001;
            long v1008;
            long v1013;
            long v1022;
            long v1024;
            long v1030;
            long v1032;
            long v1037;
            long v1038;
            long v1042;
            long v1047;
            long v1048;
            long v1050;
            long v1053;
            long v1055;
            long v1057;
            long v1059;
            long v1061;
            long v1077;
            long v1078;
            Object[] v1079 = new Object[4];
            long v1080;
            long v1081;
            long v1082;

        if (arg0 == 0) {
            // goto LABEL_69;
        }
        if (arg0.length <= 0) {
            // goto LABEL_69;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_69:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_227:
            return;
        }
        v11 = arg0[0].longValue();
        v15 = hb.b ^ v11;
        if (((int)(NativeSupport.raw(40546, v1077))) == 0) {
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
            v102[1] = "R";
            v102[2] = v100;
            v1077 = InternalUtil.invokeMethodHandle();
            v1077 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v1077);
            v1077 = sub_46EF4360ED20(a1, 40546, v108);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v1078 = (int)(v27.booleanValue());
        v1081 = v1078;
        if (((int)(NativeSupport.raw(40548, v1077))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_101;
            }
            if (lookup == 0) {
                // goto LABEL_101;
            }
            v110 = Object.lookup();
            // goto LABEL_101;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_346;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v136 = env;
            if (String.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v137, 1, String.class);
            v136 = env;
            if (MethodType.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v137, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_101;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            // goto LABEL_101;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_101;
            }
            v146 = env;
            if (self.findStatic == 0) {
                // goto LABEL_347;
            }
            v1047 = NativeSupport.raw(a1, "c");
            v1082 = v110.findStatic();
            // goto LABEL_101;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_346;
            }
            v150 = NativeSupport.raw(a1, 2, Class.class, 0, v1047, v144, MethodHandles.Lookup.class, v1077);
            if (Long.class == 0) {
                // goto LABEL_101;
            }
            v154 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_348;
            }
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v150[0] = v157;
            v150[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_101;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v136 = env;
            if (Object.class == 0) {
                // goto LABEL_346;
            }
            v162 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
            v162[0] = v110;
            v162[1] = "N";
            v162[2] = v160;
            if (InternalUtil.class == 0) {
                // goto LABEL_101;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_101;
            }
            v1077 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_101;
            }
            v1077 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v168 = NewGlobalRef(v1077);
            v1077 = sub_46EF4360ED20(a1, 40548, v168);
        }
        v30 = env;
        if (Object.class == 0) {
            // label LABEL_106:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v31 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v37 = Long.valueOf();
        v31[0] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v38 = Long.valueOf();
        v31[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        // label LABEL_105:
        v115 = NativeSupport.exceptionOccurred();
        // label LABEL_107:
        v117 = env;
        if (Pl.class == 0) {
            // goto LABEL_1016;
        }
        if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
            // goto LABEL_1017;
        }
        // goto LABEL_109;
        v42 = v40.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (((int)(NativeSupport.raw(40551, v1077))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_101;
            }
            if (lookup == 0) {
                // goto LABEL_101;
            }
            v295 = Object.lookup();
            // goto LABEL_101;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_346;
            }
            v297 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v297, 0, MethodHandles.Lookup.class);
            v136 = env;
            if (String.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v297, 1, String.class);
            v136 = env;
            if (MethodType.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v297, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_101;
            }
            v304 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            // goto LABEL_101;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_101;
            }
            v146 = env;
            if (self.findStatic == 0) {
                // goto LABEL_347;
            }
            v1053 = NativeSupport.raw(a1, "c");
            v295.findStatic();
            // goto LABEL_101;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_346;
            }
            v309 = NativeSupport.raw(a1, 3, Class.class, 0, v1053, v304, MethodHandles.Lookup.class);
            v136 = env;
            if (Object.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v309, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_101;
            }
            v154 = env;
            v314 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v309[1] = v314;
            v309[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_101;
            }
            v318 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v136 = env;
            if (Object.class == 0) {
                // goto LABEL_346;
            }
            v320 = NativeSupport.raw(a1, 3, Object.class, 0, v309);
            v320[0] = v295;
            v320[1] = "\u00ce";
            v320[2] = v318;
            if (InternalUtil.class == 0) {
                // goto LABEL_101;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_101;
            }
            v1077 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_101;
            }
            v1077 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v326 = NewGlobalRef(v1077);
            v1077 = sub_46EF4360ED20(a1, 40551, v326);
            // goto LABEL_37;
            // label LABEL_348:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_102;
        }
        // label LABEL_37:
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        v44 = NativeSupport.raw(a1, 3, Object.class, 0, v31);
        v44[0] = v42;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v50 = Long.valueOf();
        v44[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v51 = Long.valueOf();
        v44[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (((int)(NativeSupport.raw(40554, v1077))) != 0) {
            // goto LABEL_49;
        }
        if (Object.class == 0) {
            // goto LABEL_101;
        }
        if (lookup == 0) {
            // goto LABEL_101;
        }
        v351 = Object.lookup();
        // goto LABEL_101;
        v136 = env;
        if (Class.class == 0) {
            // goto LABEL_346;
        }
        v353 = NativeSupport.raw(a1, 3, Class.class, 0);
        v136 = env;
        // label LABEL_346:
        v111 = NativeSupport.raw(a1);
        // goto LABEL_102;
        NativeSupport.raw(a1, v353, 2, v356);
        if (methodType == 0) {
            // goto LABEL_101;
        }
        v360 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        // goto LABEL_101;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_101;
        }
        v146 = env;
        if (self.findStatic == 0) {
            // label LABEL_347:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_102;
        }
        NativeSupport.raw(a1, "c");
        v1082 = v351.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (Boolean.class == 0) {
            // goto LABEL_101;
        }
        v154 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_348;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v136 = env;
        if (Class.class == 0) {
            // goto LABEL_346;
        }
        v369 = NativeSupport.raw(a1, 3, Class.class, 0);
        v136 = env;
        if (Object.class == 0) {
            // goto LABEL_346;
        }
        NativeSupport.raw(a1, v369, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        v154 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_348;
        }
        v375 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v369[1] = v375;
        v369[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_101;
        }
        v378 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v136 = env;
        if (Object.class == 0) {
            // goto LABEL_346;
        }
        v380 = NativeSupport.raw(a1, 3, Object.class, 0, v369, v360);
        v380[0] = v351;
        v380[1] = "\u00ce";
        v380[2] = v378;
        if (InternalUtil.class == 0) {
            // goto LABEL_101;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_101;
        }
        v1077 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_101;
        }
        v1077 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v386 = NewGlobalRef(v1077);
        v1077 = sub_46EF4360ED20(a1, 40554, v386);
        // label LABEL_49:
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        v57 = NativeSupport.raw(a1, 3, Object.class, 0, v44);
        v57[0] = v55;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v63 = Long.valueOf();
        v57[1] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v64 = Long.valueOf();
        v57[2] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v68 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_101:
            v111 = NativeSupport.exceptionOccurred();
            // label LABEL_102:
            v114 = env;
            if (Pl.class == 0) {
                // goto LABEL_1009;
            }
            if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                // goto LABEL_1017;
            }
            // label LABEL_109:
            if (((int)(NativeSupport.raw(40557, v1077))) != 0) {
                // goto LABEL_110;
            }
            // label LABEL_126:
            v134 = NativeSupport.exceptionOccurred();
            // label LABEL_171:
            v117 = env;
            if (Pl.class == 0) {
                // goto LABEL_1016;
            }
            if ((NativeSupport.raw(a1, v134, Pl.class)) == 0) {
                // goto LABEL_1017;
            }
            // label LABEL_173:
            // goto LABEL_174;
            v119 = env;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v170 = NativeSupport.raw(a1, 3, Class.class, 0);
            v119 = env;
            // label LABEL_170:
            v134 = NativeSupport.raw(a1);
            // goto LABEL_171;
            NativeSupport.raw(a1, v170, 2, v173);
            if (methodType == 0) {
                // goto LABEL_126;
            }
            v177 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v179 = env;
            if (self.findStatic == 0) {
                v134 = NativeSupport.raw(a1);
                // goto LABEL_171;
            }
            v1048 = NativeSupport.raw(a1, "c");
            v133.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (Pl.class == 0) {
                // goto LABEL_632;
            }
            v185 = env;
            v186 = NativeSupport.raw(a1, 3, Class.class, 0, v1048, v177, MethodHandles.Lookup.class);
            v185 = env;
            NativeSupport.raw(a1, v186, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_169;
            }
            v191 = env;
            if (Long.TYPE == 0) {
                v197 = NativeSupport.raw(a1);
                // goto LABEL_304;
            }
            v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v186[1] = v193;
            v186[2] = Long.TYPE;
            // label LABEL_169:
            // label LABEL_304:
            if ((v197 instanceof Pl) == 0) {
                // goto LABEL_953;
            }
            // label LABEL_174:
            if (((int)(NativeSupport.raw(40566, v1077))) != 0) {
                // goto LABEL_175;
            }
            // label LABEL_191:
            v215 = NativeSupport.exceptionOccurred();
            // label LABEL_212:
            v117 = env;
            if (Pl.class == 0) {
                // goto LABEL_1016;
            }
            if ((NativeSupport.raw(a1, v215, Pl.class)) == 0) {
                // goto LABEL_1017;
            }
            // goto LABEL_214;
            v200 = env;
            if (Class.class == 0) {
                // goto LABEL_211;
            }
            v217 = NativeSupport.raw(a1, 3, Class.class, 0);
            v200 = env;
            // label LABEL_211:
            v215 = NativeSupport.raw(a1);
            // goto LABEL_212;
            NativeSupport.raw(a1, v217, 2, v220);
            if (methodType == 0) {
                // goto LABEL_191;
            }
            v224 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_191;
            }
            // goto LABEL_191;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_191;
            }
            v226 = env;
            if (self.findStatic == 0) {
                v215 = NativeSupport.raw(a1);
                // goto LABEL_212;
            }
            v1050 = NativeSupport.raw(a1, "c");
            v214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_191;
            }
            if (Pl.class == 0) {
                // goto LABEL_632;
            }
            v232 = env;
            v233 = NativeSupport.raw(a1, 3, Class.class, 0, v1050, v224, MethodHandles.Lookup.class);
            v232 = env;
            NativeSupport.raw(a1, v233, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_210;
            }
            v238 = env;
            if (Long.TYPE == 0) {
                v244 = NativeSupport.raw(a1);
                // goto LABEL_315;
            }
            v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v233[1] = v240;
            v233[2] = Long.TYPE;
            // label LABEL_210:
            // label LABEL_315:
            if ((v244 instanceof Pl) == 0) {
                // goto LABEL_953;
            }
            // label LABEL_215:
            if (((int)(NativeSupport.raw(40568, v1077))) != 0) {
                // label LABEL_216:
                v247 = new Object[3];
                v247[0] = v244;
                v252 = Long.valueOf();
                v247[1] = v252;
                v253 = Long.valueOf();
                v247[2] = v253;
                v257 = InternalUtil.invokeSpread();
                if (v257 != 0) {
                    // label LABEL_226:
                    Throw();
                    return;
                }
                // goto LABEL_227;
                return;
            }
            v260 = Object.lookup();
            return;
            v262 = new Class[3];
            v262[0] = MethodHandles.Lookup.class;
            v262[1] = String.class;
            v262[2] = MethodType.class;
            v269 = MethodType.methodType();
            return;
            v260.findStatic();
            return;
            v274 = new Class[3];
            v274[0] = Object.class;
            v274[1] = Long.TYPE;
            v274[2] = Long.TYPE;
            v283 = MethodType.methodType();
            v285 = new Object[3];
            v285[0] = v260;
            v285[1] = "R";
            v285[2] = v283;
            v1077 = InternalUtil.invokeMethodHandle();
            v1077 = InternalUtil.spreadOf();
            v291 = NewGlobalRef(v1077);
            // label LABEL_258:
            v1077 = sub_46EF4360ED20(a1, 40568, v291);
            // goto LABEL_216;
            v232 = env;
            v342 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
            v342[0] = v214;
            v342[1] = "R";
            v342[2] = v243;
            v1077 = InternalUtil.invokeMethodHandle();
            v1077 = InternalUtil.spreadOf();
            v348 = NewGlobalRef(v1077);
            v1077 = sub_46EF4360ED20(a1, 40566, v348);
            // label LABEL_175:
            v200 = env;
            v201 = NativeSupport.raw(a1, 3, Object.class, 0);
            v201[0] = v257;
            v207 = Long.valueOf();
            v201[1] = v207;
            v208 = Long.valueOf();
            v201[2] = v208;
            v212 = InternalUtil.invokeSpread();
            if (v212 != 0) {
                Throw();
            } else {
                v330 = env;
                if (NullPointerException.class == 0) {
                    v215 = NativeSupport.raw(a1);
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_191;
            // goto LABEL_211;
            // goto LABEL_210;
            v244 = NativeSupport.raw(a1);
            // goto LABEL_315;
            v185 = env;
            v332 = NativeSupport.raw(a1, 3, Object.class, 0, v186);
            v332[0] = v133;
            v332[1] = "R";
            v332[2] = v196;
            v1077 = InternalUtil.invokeMethodHandle();
            v1077 = InternalUtil.spreadOf();
            v338 = NewGlobalRef(v1077);
            v1077 = sub_46EF4360ED20(a1, 40557, v338);
            // label LABEL_110:
            v119 = env;
            v120 = NativeSupport.raw(a1, 3, Object.class, 0);
            v120[0] = v212;
            v126 = Long.valueOf();
            v120[1] = v126;
            v127 = Long.valueOf();
            v120[2] = v127;
            v131 = InternalUtil.invokeSpread();
            if (v131 != 0) {
                Throw();
            } else {
                v328 = env;
                if (NullPointerException.class == 0) {
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_171;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_126;
            // goto LABEL_170;
            // goto LABEL_169;
            v197 = NativeSupport.raw(a1);
            // goto LABEL_304;
        }
        if (Boolean.class == 0) {
            // goto LABEL_105;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_105;
        }
        v1078 = (int)(v68.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (((int)v1078) != 0) {
            return;
        }
        if (v15 < 0) {
            // goto LABEL_381;
        }
        if (((int)v1081) == 0) {
            // goto LABEL_353;
            v388 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_562;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_353:
            if (self.k != 0) {
                v1078 = self.k.Y(new Object[(int)0]);
                v388 = env;
                if (v1078 == NativeSupport.raw(a1, i5.class, i5.l)) {
                    return;
                }
                v399 = env;
                if (Long.valueOf == 0) {
                    v415 = NativeSupport.raw(a1);
                    // goto LABEL_407;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_412;
                }
                v400 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x173E17A03D0[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_412;
                }
                if (self != 0) {
                    v1078 = self.V(v15 ^ 0x173E17A03D0);
                    if (((int)v1078) == 0) {
                        return;
                    }
                    // goto LABEL_380;
                } else {
                    v420 = env;
                    if (NullPointerException.class == 0) {
                        v421 = NativeSupport.raw(a1);
                        // label LABEL_568:
                        v411 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_859;
                        }
                        if ((NativeSupport.raw(a1, v421, Pl.class)) == 0) {
                            if ((v421 instanceof Pl) == 0) {
                                // goto LABEL_1017;
                            }
                            // goto LABEL_968;
                        }
                        // label LABEL_570:
                        if (((int)(NativeSupport.raw(40569, v1077))) != 0) {
                            // goto LABEL_846;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_957;
                        }
                        if (lookup == 0) {
                            // goto LABEL_957;
                        }
                        v584 = Object.lookup();
                        // goto LABEL_957;
                        v586 = env;
                        if (Class.class == 0) {
                            // goto LABEL_954;
                        }
                        v587 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v586 = env;
                        // label LABEL_954:
                        v883 = NativeSupport.raw(a1);
                        // goto LABEL_965;
                        NativeSupport.raw(a1, v587, 2, v590);
                        if (methodType == 0) {
                            // goto LABEL_957;
                        }
                        v594 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_957;
                        }
                        // goto LABEL_957;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_957;
                        }
                        v596 = env;
                        if (self.findStatic == 0) {
                            v883 = NativeSupport.raw(a1);
                            // label LABEL_965:
                            v114 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1009;
                            }
                            v418 = NativeSupport.raw(a1, v883, Pl.class);
                            // goto LABEL_967;
                        }
                        v1059 = NativeSupport.raw(a1, "c");
                        v584.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_957:
                            v883 = NativeSupport.exceptionOccurred();
                            // goto LABEL_965;
                        }
                        v602 = env;
                        v603 = NativeSupport.raw(a1, 3, Class.class, 0, v1059, v594, MethodHandles.Lookup.class);
                        v602 = env;
                        NativeSupport.raw(a1, v603, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_598;
                        }
                        v608 = env;
                        if (Long.TYPE == 0) {
                            v621 = NativeSupport.raw(a1);
                            // goto LABEL_843;
                        }
                        v610 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v603[1] = v610;
                        v603[2] = Long.TYPE;
                        // label LABEL_598:
                        // label LABEL_843:
                        if ((v621 instanceof Pl) == 0) {
                            // goto LABEL_953;
                        }
                        // label LABEL_969:
                        if (((int)(NativeSupport.raw(40571, v1077))) == 0) {
                            v999 = Object.lookup();
                            return;
                            v1001 = new Class[3];
                            v1001[0] = MethodHandles.Lookup.class;
                            v1001[1] = String.class;
                            v1001[2] = MethodType.class;
                            v1008 = MethodType.methodType();
                            return;
                            v999.findStatic();
                            return;
                            v1013 = new Class[3];
                            v1013[0] = Object.class;
                            v1013[1] = Long.TYPE;
                            v1013[2] = Long.TYPE;
                            v1022 = MethodType.methodType();
                            v1024 = new Object[3];
                            v1024[0] = v999;
                            v1024[1] = "R";
                            v1024[2] = v1022;
                            v1077 = InternalUtil.invokeMethodHandle();
                            v1077 = InternalUtil.spreadOf();
                            v1030 = NewGlobalRef(v1077);
                            v1077 = sub_46EF4360ED20(a1, 40571, v1030);
                        }
                        v1032 = new Object[3];
                        v1032[0] = v621;
                        v1037 = Long.valueOf();
                        v1032[1] = v1037;
                        v1038 = Long.valueOf();
                        v1032[2] = v1038;
                        v1042 = InternalUtil.invokeSpread();
                        if (v1042 != 0) {
                            // goto LABEL_226;
                        }
                        // goto LABEL_1019;
                        return;
                        v602 = env;
                        v615 = NativeSupport.raw(a1, 3, Object.class, 0, v603);
                        v615[0] = v584;
                        v615[1] = "R";
                        v615[2] = v613;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_598;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_598;
                        }
                        v1077 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_598;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_598;
                        }
                        v1077 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_598;
                        }
                        v885 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 40569, v885);
                        // label LABEL_846:
                        v586 = env;
                        v887 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v887[0] = v1042;
                        v893 = Long.valueOf();
                        v887[1] = v893;
                        v894 = Long.valueOf();
                        v887[2] = v894;
                        v898 = InternalUtil.invokeSpread();
                        if (v898 != 0) {
                            Throw();
                        } else {
                            v994 = env;
                            if (NullPointerException.class == 0) {
                                v883 = NativeSupport.raw(a1);
                                // goto LABEL_965;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_957;
                        // goto LABEL_954;
                        v621 = NativeSupport.raw(a1);
                        // goto LABEL_843;
                        // label LABEL_632:
                        v112 = NativeSupport.exceptionOccurred();
                        // label LABEL_633:
                        // goto LABEL_1017;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_412:
                v421 = NativeSupport.exceptionOccurred();
                // goto LABEL_568;
                v415 = NativeSupport.exceptionOccurred();
                // label LABEL_407:
                v411 = env;
                if (Pl.class == 0) {
                    // goto LABEL_859;
                }
                if ((NativeSupport.raw(a1, v415, Pl.class)) == 0) {
                    v418 = v415 instanceof Pl;
                    // label LABEL_967:
                    if (v418 == 0) {
                        // goto LABEL_1017;
                    }
                    // label LABEL_968:
                    // goto LABEL_969;
                }
                // goto LABEL_570;
                // goto LABEL_404;
                // label LABEL_562:
                v414 = NativeSupport.raw(a1);
                // label LABEL_563:
                v411 = env;
                if (Pl.class == 0) {
                    // goto LABEL_859;
                }
                if ((NativeSupport.raw(a1, v414, Pl.class)) == 0) {
                    if ((v414 instanceof Pl) == 0) {
                        // goto LABEL_1017;
                    }
                    // label LABEL_214:
                    // goto LABEL_215;
                }
                // goto LABEL_173;
            } else {
                v388 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_562;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_404:
            v414 = NativeSupport.exceptionOccurred();
            // goto LABEL_563;
        }
        // label LABEL_380:
        // label LABEL_381:
        if (((int)v1081) != 0) {
            // goto LABEL_418;
        }
        if (self == 0) {
            v403 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_600:
                v423 = NativeSupport.raw(a1);
                // label LABEL_601:
                v411 = env;
                if ((NativeSupport.raw(a1, v423, Pl.class)) == 0) {
                    v899 = v423 instanceof Pl;
                    // goto LABEL_1014;
                }
                // label LABEL_603:
                if (((int)(NativeSupport.raw(40573, v1077))) != 0) {
                    // goto LABEL_896;
                }
                if (Object.class == 0) {
                    // goto LABEL_961;
                }
                if (lookup == 0) {
                    // goto LABEL_961;
                }
                v625 = Object.lookup();
                // goto LABEL_961;
                v627 = env;
                if (Class.class == 0) {
                    // goto LABEL_958;
                }
                v628 = NativeSupport.raw(a1, 3, Class.class, 0);
                v627 = env;
                // label LABEL_958:
                v900 = NativeSupport.raw(a1);
                // goto LABEL_1012;
                NativeSupport.raw(a1, v628, 2, v631);
                if (methodType == 0) {
                    // goto LABEL_961;
                }
                v635 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_961;
                }
                // goto LABEL_961;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_961;
                }
                v637 = env;
                if (self.findStatic == 0) {
                    v900 = NativeSupport.raw(a1);
                    // goto LABEL_1012;
                }
                v1061 = NativeSupport.raw(a1, "c");
                v625.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_961;
                }
                v643 = env;
                v644 = NativeSupport.raw(a1, 3, Class.class, 0, v1061, v635, MethodHandles.Lookup.class);
                v643 = env;
                NativeSupport.raw(a1, v644, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_631:
                    v662 = NativeSupport.exceptionOccurred();
                    // goto LABEL_863;
                }
                v649 = env;
                if (Long.TYPE == 0) {
                    v662 = NativeSupport.raw(a1);
                    // label LABEL_863:
                    if ((v662 instanceof Pl) != 0) {
                        // label LABEL_865:
                        if (((int)(NativeSupport.raw(40575, v1077))) != 0) {
                            // goto LABEL_216;
                        }
                        v903 = Object.lookup();
                        return;
                        v905 = new Class[3];
                        v905[0] = MethodHandles.Lookup.class;
                        v905[1] = String.class;
                        v905[2] = MethodType.class;
                        v912 = MethodType.methodType();
                        return;
                        v903.findStatic();
                        return;
                        v917 = new Class[3];
                        v917[0] = Object.class;
                        v917[1] = Long.TYPE;
                        v917[2] = Long.TYPE;
                        v926 = MethodType.methodType();
                        v928 = new Object[3];
                        v928[0] = v903;
                        v928[1] = "R";
                        v928[2] = v926;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v291 = NewGlobalRef(v1077);
                        // goto LABEL_258;
                    }
                    // label LABEL_953:
                    Throw(v662);
                    return;
                }
                v651 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v644[1] = v651;
                v644[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_631;
                }
                v654 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                v643 = env;
                v656 = NativeSupport.raw(a1, 3, Object.class, 0, v644);
                v656[0] = v625;
                v656[1] = "R";
                v656[2] = v654;
                if (InternalUtil.class == 0) {
                    // goto LABEL_631;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_631;
                }
                v1077 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_631;
                }
                v1077 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                v934 = NewGlobalRef(v1077);
                v1077 = sub_46EF4360ED20(a1, 40573, v934);
                // label LABEL_896:
                v627 = env;
                v936 = NativeSupport.raw(a1, 3, Object.class, 0);
                v936[0] = v662;
                v942 = Long.valueOf();
                v936[1] = v942;
                v943 = Long.valueOf();
                v936[2] = v943;
                v947 = InternalUtil.invokeSpread();
                if (v947 != 0) {
                    Throw();
                } else {
                    v996 = env;
                    if (NullPointerException.class == 0) {
                        v900 = NativeSupport.raw(a1);
                        // label LABEL_1012:
                        v117 = env;
                        v899 = NativeSupport.raw(a1, v900, Pl.class);
                        // label LABEL_1014:
                        if (v899 != 0) {
                            // label LABEL_1015:
                            // goto LABEL_865;
                        }
                        // label LABEL_1017:
                        Throw(v900);
                        return;
                        // label LABEL_1016:
                        NativeSupport.raw(a1);
                        // goto LABEL_1017;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_961:
                v900 = NativeSupport.exceptionOccurred();
                // goto LABEL_1012;
                // goto LABEL_958;
                v662 = NativeSupport.raw(a1);
                // goto LABEL_863;
                // goto LABEL_632;
                // label LABEL_859:
                NativeSupport.raw(a1);
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
        }
        if (hb.class == 0) {
            // goto LABEL_415;
        }
        if (self.k == 0) {
            // goto LABEL_415;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        // label LABEL_415:
        v423 = NativeSupport.exceptionOccurred();
        // goto LABEL_601;
        if (v900.k == 0) {
            v403 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_600;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_415;
        }
        v1078 = v900.k.method(0, v15, v15, v400);
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        if (i5.class == 0) {
            // goto LABEL_415;
        }
        if (i5.class == 0) {
            // goto LABEL_415;
        }
        v403 = env;
        if (i5.q == 0) {
            // goto LABEL_600;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_398:
            v112 = NativeSupport.exceptionOccurred();
            v411 = env;
            if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                if ((v112 instanceof Pl) == 0) {
                    // goto LABEL_1017;
                }
                // goto LABEL_1015;
            }
            // goto LABEL_603;
            // goto LABEL_859;
        }
        if (v1078 != NativeSupport.raw(a1, i5.class, i5.q)) {
            // goto LABEL_437;
        }
        // label LABEL_418:
        if (self == 0) {
            v425 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_639;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_638:
                v663 = NativeSupport.exceptionOccurred();
                // goto LABEL_640;
            }
        }
        if (hb.class == 0) {
            // goto LABEL_638;
        }
        if (self.k == 0) {
            // goto LABEL_638;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_638;
        }
        if (Object.class == 0) {
            // goto LABEL_638;
        }
        // goto LABEL_638;
        if (Long.class == 0) {
            // goto LABEL_638;
        }
        if (Long.class == 0) {
            // goto LABEL_638;
        }
        v431 = env;
        if (Long.valueOf == 0) {
            v663 = NativeSupport.raw(a1);
            // goto LABEL_640;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_638;
        }
        v432 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0xA3980F66BD8[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_638;
        }
        if (HV.class == 0) {
            // goto LABEL_638;
        }
        if (self.r == 0) {
            // goto LABEL_638;
        }
        if (self.k != 0) {
            v1078 = self.k.r(v15 ^ 0xA3980F66BD8);
            if (((int)v1081) != 0) {
                // label LABEL_723:
                if (((int)v1078) != 0) {
                    if (((int)(NativeSupport.raw(40585, v1077))) == 0) {
                        v750 = Object.lookup();
                        return;
                        v752 = new Class[3];
                        v752[0] = MethodHandles.Lookup.class;
                        v752[1] = String.class;
                        v752[2] = MethodType.class;
                        v759 = MethodType.methodType();
                        return;
                        v750.findStatic();
                        return;
                        v764 = new Class[2];
                        v764[0] = Long.TYPE;
                        v764[1] = Long.TYPE;
                        v772 = MethodType.methodType();
                        v774 = new Object[3];
                        v774[0] = v750;
                        v774[1] = "N";
                        v774[2] = v772;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v780 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 40585, v780);
                    }
                    v782 = new Object[2];
                    v787 = Long.valueOf();
                    v782[0] = v787;
                    v788 = Long.valueOf();
                    v782[1] = v788;
                    v792 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(40587, v1077))) == 0) {
                        v794 = Object.lookup();
                        return;
                        v796 = new Class[3];
                        v796[0] = MethodHandles.Lookup.class;
                        v796[1] = String.class;
                        v796[2] = MethodType.class;
                        v803 = MethodType.methodType();
                        return;
                        v794.findStatic();
                        return;
                        v808 = new Class[3];
                        v808[0] = Object.class;
                        v808[1] = Long.TYPE;
                        v808[2] = Long.TYPE;
                        v817 = MethodType.methodType();
                        v819 = new Object[3];
                        v819[0] = v794;
                        v819[1] = "\u00ce";
                        v819[2] = v817;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v825 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 40587, v825);
                    }
                    v827 = new Object[3];
                    v827[0] = v792;
                    v832 = Long.valueOf();
                    v827[1] = v832;
                    v833 = Long.valueOf();
                    v827[2] = v833;
                    v837 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(40591, v1077))) == 0) {
                        v839 = Object.lookup();
                        return;
                        v841 = new Class[3];
                        v841[0] = MethodHandles.Lookup.class;
                        v841[1] = String.class;
                        v841[2] = MethodType.class;
                        v848 = MethodType.methodType();
                        return;
                        v1080 = v839.findStatic();
                        v856 = new Class[3];
                        v856[0] = Object.class;
                        v856[1] = Long.TYPE;
                        v856[2] = Long.TYPE;
                        v865 = MethodType.methodType();
                        v867 = new Object[3];
                        v867[0] = v839;
                        v867[1] = "\u00ce";
                        v867[2] = v865;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v871 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 40591, v871);
                    }
                    v873 = new Object[3];
                    v873[0] = v837;
                    v878 = Long.valueOf();
                    v873[1] = v878;
                    v879 = Long.valueOf();
                    v873[2] = v879;
                    InternalUtil.invokeSpread();
                    // label LABEL_952:
                    return;
                }
                if (((int)(NativeSupport.raw(40593, v1077))) == 0) {
                    v949 = Object.lookup();
                    return;
                    v951 = new Class[3];
                    v951[0] = MethodHandles.Lookup.class;
                    v951[1] = String.class;
                    v951[2] = MethodType.class;
                    v958 = MethodType.methodType();
                    return;
                    v1080 = v949.findStatic();
                    return;
                    v963 = new Class[2];
                    v963[0] = Long.TYPE;
                    v963[1] = Long.TYPE;
                    v971 = MethodType.methodType();
                    v973 = new Object[3];
                    v973[0] = v949;
                    v973[1] = "R";
                    v973[2] = v971;
                    v1077 = InternalUtil.invokeMethodHandle();
                    v1077 = InternalUtil.spreadOf();
                    v979 = NewGlobalRef(v1077);
                    v1077 = sub_46EF4360ED20(a1, 40593, v979);
                }
                v981 = new Object[2];
                v986 = Long.valueOf();
                v981[0] = v986;
                v987 = Long.valueOf();
                v981[1] = v987;
                v991 = InternalUtil.invokeSpread();
                if (v991 != 0) {
                    v1078 = v991.K(self);
                    // goto LABEL_952;
                }
                // label LABEL_1019:
                return;
            }
            if (((int)v1078) == 0) {
                return;
            }
            // label LABEL_437:
            if (((int)(NativeSupport.raw(40579, v1077))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_559;
                }
                if (lookup == 0) {
                    // goto LABEL_559;
                }
                v435 = Object.lookup();
                // goto LABEL_559;
                v437 = env;
                if (Class.class == 0) {
                    // goto LABEL_561;
                }
                v438 = NativeSupport.raw(a1, 3, Class.class, 0);
                v437 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v438, 0, MethodHandles.Lookup.class);
                v437 = env;
                if (String.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v438, 1, String.class);
                v437 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v438, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_559;
                }
                v445 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                // goto LABEL_559;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_559;
                }
                v447 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_686;
                }
                v1055 = NativeSupport.raw(a1, "c");
                v1081 = v435.findStatic();
                // goto LABEL_559;
                v437 = env;
                if (Class.class == 0) {
                    // goto LABEL_561;
                }
                v451 = NativeSupport.raw(a1, 2, Class.class, 0, v1055, v445, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_559;
                }
                v455 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_560;
                }
                v457 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v451[0] = v457;
                v451[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_559;
                }
                v460 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                v437 = env;
                if (Object.class == 0) {
                    // goto LABEL_561;
                }
                v462 = NativeSupport.raw(a1, 3, Object.class, 0, v451);
                v462[0] = v435;
                v462[1] = "N";
                v462[2] = v460;
                if (InternalUtil.class == 0) {
                    // goto LABEL_559;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_559;
                }
                v1077 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_559;
                }
                v1077 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                v468 = NewGlobalRef(v1077);
                v1077 = sub_46EF4360ED20(a1, 40579, v468);
            }
            v470 = env;
            if (Object.class == 0) {
                v112 = NativeSupport.raw(a1);
                v117 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1016;
                }
                if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                    // goto LABEL_1017;
                }
                // label LABEL_694:
                if (((int)(NativeSupport.raw(40584, v1077))) != 0) {
                    // goto LABEL_216;
                }
                v718 = Object.lookup();
                return;
                v720 = new Class[3];
                v720[0] = MethodHandles.Lookup.class;
                v720[1] = String.class;
                v720[2] = MethodType.class;
                v727 = MethodType.methodType();
                return;
                v718.findStatic();
                return;
                v732 = new Class[3];
                v732[0] = Object.class;
                v732[1] = Long.TYPE;
                v732[2] = Long.TYPE;
                v741 = MethodType.methodType();
                v743 = new Object[3];
                v743[0] = v718;
                v743[1] = "R";
                v743[2] = v741;
                v1077 = InternalUtil.invokeMethodHandle();
                v1077 = InternalUtil.spreadOf();
                v291 = NewGlobalRef(v1077);
                // goto LABEL_258;
            }
            v471 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_691;
            }
            if (Long.class == 0) {
                // goto LABEL_691;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_691;
            }
            v477 = Long.valueOf();
            v471[0] = v477;
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            v478 = Long.valueOf();
            v471[1] = v478;
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_691;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_691;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_691;
            }
            v482 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            if (((int)(NativeSupport.raw(40581, v1077))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_559;
                }
                if (lookup == 0) {
                    // goto LABEL_559;
                }
                v484 = Object.lookup();
                // goto LABEL_559;
                v437 = env;
                if (Class.class == 0) {
                    // goto LABEL_561;
                }
                v486 = NativeSupport.raw(a1, 3, Class.class, 0);
                v437 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v486, 0, MethodHandles.Lookup.class);
                v437 = env;
                if (String.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v486, 1, String.class);
                v437 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v486, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_559;
                }
                v493 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                // goto LABEL_559;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_559;
                }
                v447 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_686;
                }
                v1057 = NativeSupport.raw(a1, "c");
                v1081 = v484.findStatic();
                // goto LABEL_559;
                v437 = env;
                if (Class.class == 0) {
                    // goto LABEL_561;
                }
                v497 = NativeSupport.raw(a1, 3, Class.class, 0, v1057, v493, MethodHandles.Lookup.class);
                v437 = env;
                if (Object.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v497, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_559;
                }
                v455 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_560;
                }
                v503 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v497[1] = v503;
                v497[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_559;
                }
                v506 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                v437 = env;
                if (Object.class == 0) {
                    // goto LABEL_561;
                }
                v508 = NativeSupport.raw(a1, 3, Object.class, 0, v497);
                v508[0] = v484;
                v508[1] = "\u00ce";
                v508[2] = v506;
                if (InternalUtil.class == 0) {
                    // goto LABEL_559;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_559;
                }
                v1077 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_559;
                }
                v1077 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                v514 = NewGlobalRef(v1077);
                v1077 = sub_46EF4360ED20(a1, 40581, v514);
            }
            v516 = env;
            if (Object.class == 0) {
                // goto LABEL_690;
            }
            v517 = NativeSupport.raw(a1, 3, Object.class, 0, v471);
            v517[0] = v482;
            if (Long.class == 0) {
                // goto LABEL_691;
            }
            if (Long.class == 0) {
                // goto LABEL_691;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_691;
            }
            v523 = Long.valueOf();
            v517[1] = v523;
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            v524 = Long.valueOf();
            v517[2] = v524;
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_691;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_691;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_691;
            }
            v528 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            if (((int)(NativeSupport.raw(40582, v1077))) != 0) {
                // label LABEL_546:
                v516 = env;
                v565 = NativeSupport.raw(a1, 3, Object.class, 0, v517);
                v565[0] = v528;
                v571 = Long.valueOf();
                v565[1] = v571;
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                v572 = Long.valueOf();
                v565[2] = v572;
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                v576 = InternalUtil.invokeSpread();
                v1078 = (int)(v576.booleanValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                // goto LABEL_723;
                // goto LABEL_691;
                // label LABEL_559:
                v578 = NativeSupport.exceptionOccurred();
                // goto LABEL_687;
                // label LABEL_691:
                v714 = NativeSupport.exceptionOccurred();
                // label LABEL_692:
                v716 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_1017;
                }
                if ((NativeSupport.raw(a1, v714, Pl.class)) == 0) {
                    // goto LABEL_1017;
                }
                // goto LABEL_694;
                // label LABEL_690:
                v714 = NativeSupport.raw(a1);
                // goto LABEL_692;
            }
            if (Object.class == 0) {
                // goto LABEL_559;
            }
            if (lookup == 0) {
                // goto LABEL_559;
            }
            v530 = Object.lookup();
            // goto LABEL_559;
            v437 = env;
            if (Class.class == 0) {
                // goto LABEL_561;
            }
            v532 = NativeSupport.raw(a1, 3, Class.class, 0);
            v437 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_561;
            }
            NativeSupport.raw(a1, v532, 0, MethodHandles.Lookup.class);
            v437 = env;
            if (String.class == 0) {
                // goto LABEL_561;
            }
            NativeSupport.raw(a1, v532, 1, String.class);
            v437 = env;
            if (MethodType.class == 0) {
                // goto LABEL_561;
            }
            NativeSupport.raw(a1, v532, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_559;
            }
            v539 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            // goto LABEL_559;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_559;
            }
            v447 = env;
            NativeSupport.raw(a1, "c");
            v1081 = v530.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            if (Boolean.class == 0) {
                // goto LABEL_559;
            }
            v455 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_560;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v437 = env;
            v546 = NativeSupport.raw(a1, 3, Class.class, 0);
            v437 = env;
            NativeSupport.raw(a1, v546, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_559;
            }
            v455 = env;
            v552 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v546[1] = v552;
            v546[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_559;
            }
            v555 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            v437 = env;
            v557 = NativeSupport.raw(a1, 3, Object.class, 0, v546, v539);
            v557[0] = v530;
            v557[1] = "\u00ce";
            v557[2] = v555;
            if (InternalUtil.class == 0) {
                // goto LABEL_559;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_559;
            }
            v1077 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_559;
            }
            v1077 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_559;
            }
            v563 = NewGlobalRef(v1077);
            v1077 = sub_46EF4360ED20(a1, 40582, v563);
            // goto LABEL_546;
            // goto LABEL_561;
            // label LABEL_560:
            v578 = NativeSupport.raw(a1);
            // goto LABEL_687;
            // label LABEL_561:
            v578 = NativeSupport.raw(a1);
            // goto LABEL_687;
            // label LABEL_686:
            v578 = NativeSupport.raw(a1);
            // label LABEL_687:
            v114 = env;
            if ((NativeSupport.raw(a1, v578, Pl.class)) == 0) {
                // goto LABEL_1017;
            }
            // goto LABEL_694;
            // label LABEL_1009:
            NativeSupport.raw(a1);
            // goto LABEL_1017;
            // goto LABEL_638;
        }
        v425 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_638;
        // label LABEL_639:
        v663 = NativeSupport.raw(a1);
        // label LABEL_640:
        v114 = env;
        if (Pl.class == 0) {
            // goto LABEL_1009;
        }
        if ((NativeSupport.raw(a1, v663, Pl.class)) == 0) {
            // goto LABEL_1017;
        }
        if (((int)(NativeSupport.raw(40576, v1077))) == 0) {
            v667 = Object.lookup();
            return;
            v669 = new Class[3];
            v669[0] = MethodHandles.Lookup.class;
            v669[1] = String.class;
            v669[2] = MethodType.class;
            v676 = MethodType.methodType();
            return;
            v667.findStatic();
            return;
            v681 = new Class[3];
            v681[0] = Object.class;
            v681[1] = Long.TYPE;
            v681[2] = Long.TYPE;
            v690 = MethodType.methodType();
            v692 = new Object[3];
            v692[0] = v667;
            v692[1] = "R";
            v692[2] = v690;
            v1077 = InternalUtil.invokeMethodHandle();
            v1077 = InternalUtil.spreadOf();
            v698 = NewGlobalRef(v1077);
            v1077 = sub_46EF4360ED20(a1, 40576, v698);
        }
        v700 = new Object[3];
        v700[0] = v663;
        v705 = Long.valueOf();
        v700[1] = v705;
        v706 = Long.valueOf();
        v700[2] = v706;
        v710 = InternalUtil.invokeSpread();
        if (v710 != 0) {
            // goto LABEL_226;
        }
        // goto LABEL_1019;
    }

    // native EA: 0x46ef39b4f880  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean V(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v32;
            long v35;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v54;
            long v56;
            long v63;
            long v71;
            long v79;
            long v81;
            long v87;
            long v89;
            long v90;
            long v92;
            long v93;
            long v99;
            long v100;
            long v104;
            long v106;
            long v112;
            long v113;
            long v117;
            long v120;
            long v122;
            long v129;
            long v131;
            long v135;
            long v139;
            long v142;
            long v145;
            long v147;
            long v153;
            long v155;
            long v162;
            long v164;
            long v169;
            long v170;
            long v175;
            long v177;
            long v181;
            long v182;
            long v186;
            long v191;
            long v192;
            long v196;
            long v197;
            long v201;
            long v203;
            long v210;
            long v215;
            long v224;
            long v226;
            long v232;
            long v234;
            long v236;
            long v238;
            long v241;
            long v245;
            long v253;
            long v261;
            long v264;
            long v266;
            long v272;
            long v274;
            long v280;
            long v284;
            long v286;
            long v293;
            long v298;
            long v306;
            long v308;
            long v314;
            long v316;
            long v321;
            long v322;
            long v325;
            long v327;
            long v329;
            long v336;
            long v341;
            long v350;
            long v352;
            long v356;
            long v358;
            long v363;
            long v364;
            long v367;
            long v369;
            long v371;
            long v378;
            long v383;
            long v392;
            long v394;
            long v398;
            long v400;
            long v405;
            long v406;
            long v409;
            long v411;
            long v413;
            long v420;
            long v425;
            long v433;
            long v435;
            long v439;
            long v441;
            long v446;
            long v447;
            long v450;
            long v452;
            long v454;
            long v461;
            long v469;
            long v479;
            long v481;
            long v485;
            long v487;
            long v492;
            long v493;
            long v497;
            long v500;
            long v502;
            long v503;
            long v510;
            long v512;
            long v516;
            long v520;
            long v522;
            long v525;
            long v527;
            long v533;
            long v535;
            long v541;
            long v542;
            long v546;
            long v551;
            long v556;
            long v558;
            long v565;
            long v570;
            long v579;
            long v581;
            long v587;
            long v589;
            long v594;
            long v595;
            long v597;
            long v598;
            long v609;
            long v615;
            long v616;
            long v617;
            long v618;
            long v619;
            long v621;

        v619 = 0;
        if (arg0 == 0) {
            // goto LABEL_168;
        }
        if (arg0.length <= 0) {
            // goto LABEL_169;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_169;
        }
        if (arg0[0] == 0) {
            // label LABEL_168:
            // label LABEL_169:
            return false;
        }
        v618 = arg0[0].longValue();
        v14 = hb.b ^ v618;
        if (((int)(NativeSupport.raw(40547, v615))) == 0) {
            v54 = Object.lookup();
            return false;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v54.findStatic();
            v71 = new Class[2];
            v71[0] = Long.TYPE;
            v71[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v54;
            v81[1] = "R";
            v81[2] = v79;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 40547, v87);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v617 = (int)(v26.booleanValue());
        if (H5.class == 0) {
            // goto LABEL_28;
        }
        if (H5.class == 0) {
            // goto LABEL_28;
        }
        if (H5.M == 0) {
            // goto LABEL_28;
        }
        v617 = H5.M();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (((int)(NativeSupport.raw(40550, v615))) != 0) {
            // goto LABEL_79;
        }
        if (Object.class == 0) {
            // goto LABEL_28;
        }
        if (lookup == 0) {
            // goto LABEL_28;
        }
        v120 = Object.lookup();
        // goto LABEL_28;
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v122 = NativeSupport.raw(a1, 3, Class.class, 0);
        v92 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_234;
        }
        NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
        v92 = env;
        if (String.class == 0) {
            // goto LABEL_234;
        }
        NativeSupport.raw(a1, v122, 1, String.class);
        v92 = env;
        if (MethodType.class == 0) {
            // goto LABEL_234;
        }
        NativeSupport.raw(a1, v122, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_28;
        }
        v129 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        // goto LABEL_28;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_28;
        }
        v131 = env;
        if (self.findStatic == 0) {
            // goto LABEL_235;
        }
        v597 = NativeSupport.raw(a1, "c");
        v616 = v120.findStatic();
        // goto LABEL_28;
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v135 = NativeSupport.raw(a1, 2, Class.class, 0, v597, v129);
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        v139 = env;
        v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v135[0] = v142;
        v135[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_28;
        }
        v145 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v92 = env;
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        v147 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
        v147[0] = v120;
        v147[1] = "N";
        v147[2] = v145;
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_28;
        }
        v615 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_28;
        }
        v615 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v153 = NewGlobalRef(v615);
        v615 = sub_46EF4360ED20(a1, 40550, v153);
        // label LABEL_79:
        v92 = env;
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        v93 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_28;
        }
        v99 = Long.valueOf();
        v93[0] = v99;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v100 = Long.valueOf();
        v93[1] = v100;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_28;
        }
        v104 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (((int)(NativeSupport.raw(40552, v615))) != 0) {
            // goto LABEL_91;
        }
        if (Object.class == 0) {
            // goto LABEL_28;
        }
        if (lookup == 0) {
            // goto LABEL_28;
        }
        v236 = Object.lookup();
        // goto LABEL_28;
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v238 = NativeSupport.raw(a1, 3, Class.class, 0);
        v92 = env;
        // label LABEL_234:
        v32 = NativeSupport.raw(a1);
        // goto LABEL_29;
        NativeSupport.raw(a1, v238, 2, v241);
        if (methodType == 0) {
            // goto LABEL_28;
        }
        v245 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        // goto LABEL_28;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_28;
        }
        v131 = env;
        NativeSupport.raw(a1, "c");
        v236.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Boolean.class == 0) {
            // goto LABEL_28;
        }
        v139 = env;
        v616 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v253 = NativeSupport.raw(a1, 4, Class.class, 0);
        v92 = env;
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        NativeSupport.raw(a1, v253, 0, Object.class);
        v253[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        v139 = env;
        v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v253[2] = v261;
        v253[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_28;
        }
        v264 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v92 = env;
        v266 = NativeSupport.raw(a1, 3, Object.class, 0, v253, v245);
        v266[0] = v236;
        v266[1] = "\u00ce";
        v266[2] = v264;
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_28;
        }
        v615 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_28;
        }
        v615 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v272 = NewGlobalRef(v615);
        v615 = sub_46EF4360ED20(a1, 40552, v272);
        // label LABEL_91:
        v92 = env;
        v106 = NativeSupport.raw(a1, 4, Object.class, 0, v93);
        v106[0] = v617;
        v106[1] = v104;
        v112 = Long.valueOf();
        v106[2] = v112;
        v113 = Long.valueOf();
        v106[3] = v113;
        v117 = InternalUtil.invokeSpread();
        v617 = (int)(v117.booleanValue());
        if ((v617 != 0) || (((int)v617) != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(40560, v615))) == 0) {
            v284 = Object.lookup();
            return false;
            v286 = new Class[3];
            v286[0] = MethodHandles.Lookup.class;
            v286[1] = String.class;
            v286[2] = MethodType.class;
            v293 = MethodType.methodType();
            return false;
            v616 = v284.findStatic();
            return false;
            v298 = new Class[2];
            v298[0] = Long.TYPE;
            v298[1] = Long.TYPE;
            v306 = MethodType.methodType();
            v308 = new Object[3];
            v308[0] = v284;
            v308[1] = "N";
            v308[2] = v306;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v314 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 40560, v314);
        }
        v316 = new Object[2];
        v321 = Long.valueOf();
        v316[0] = v321;
        v322 = Long.valueOf();
        v316[1] = v322;
        v325 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(40561, v615))) == 0) {
            v327 = Object.lookup();
            return false;
            v329 = new Class[3];
            v329[0] = MethodHandles.Lookup.class;
            v329[1] = String.class;
            v329[2] = MethodType.class;
            v336 = MethodType.methodType();
            return false;
            v621 = v327.findStatic();
            return false;
            v341 = new Class[3];
            v341[0] = Object.class;
            v341[1] = Long.TYPE;
            v341[2] = Long.TYPE;
            v350 = MethodType.methodType();
            v352 = new Object[3];
            v352[0] = v327;
            v352[1] = "\u00ce";
            v352[2] = v350;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v356 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 40561, v356);
        }
        v358 = new Object[3];
        v358[0] = v325;
        v363 = Long.valueOf();
        v358[1] = v363;
        v364 = Long.valueOf();
        v358[2] = v364;
        v367 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(40562, v615))) == 0) {
            v369 = Object.lookup();
            return false;
            v371 = new Class[3];
            v371[0] = MethodHandles.Lookup.class;
            v371[1] = String.class;
            v371[2] = MethodType.class;
            v378 = MethodType.methodType();
            return false;
            v621 = v369.findStatic();
            return false;
            v383 = new Class[3];
            v383[0] = Object.class;
            v383[1] = Long.TYPE;
            v383[2] = Long.TYPE;
            v392 = MethodType.methodType();
            v394 = new Object[3];
            v394[0] = v369;
            v394[1] = "\u00ce";
            v394[2] = v392;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v398 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 40562, v398);
        }
        v400 = new Object[3];
        v400[0] = v367;
        v405 = Long.valueOf();
        v400[1] = v405;
        v406 = Long.valueOf();
        v400[2] = v406;
        v409 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(40563, v615))) == 0) {
            v411 = Object.lookup();
            return false;
            v413 = new Class[3];
            v413[0] = MethodHandles.Lookup.class;
            v413[1] = String.class;
            v413[2] = MethodType.class;
            v420 = MethodType.methodType();
            return false;
            v621 = v411.findStatic();
            return false;
            v425 = new Class[2];
            v425[0] = Long.TYPE;
            v425[1] = Long.TYPE;
            v433 = MethodType.methodType();
            v435 = new Object[3];
            v435[0] = v411;
            v435[1] = "N";
            v435[2] = v433;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v439 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 40563, v439);
        }
        v441 = new Object[2];
        v446 = Long.valueOf();
        v441[0] = v446;
        v447 = Long.valueOf();
        v441[1] = v447;
        v450 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(40565, v615))) == 0) {
            v452 = Object.lookup();
            return false;
            v454 = new Class[3];
            v454[0] = MethodHandles.Lookup.class;
            v454[1] = String.class;
            v454[2] = MethodType.class;
            v461 = MethodType.methodType();
            return false;
            v621 = v452.findStatic();
            v469 = new Class[4];
            v469[0] = Object.class;
            v469[1] = Object.class;
            v469[2] = Long.TYPE;
            v469[3] = Long.TYPE;
            v479 = MethodType.methodType();
            v481 = new Object[3];
            v481[0] = v452;
            v481[1] = "\u00ce";
            v481[2] = v479;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v485 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 40565, v485);
        }
        v487 = new Object[4];
        v487[0] = v409;
        v487[1] = v450;
        v492 = Long.valueOf();
        v487[2] = v492;
        v493 = Long.valueOf();
        v487[3] = v493;
        v497 = InternalUtil.invokeSpread();
        v617 = (int)(v497.booleanValue());
        return false;
        if (((int)(NativeSupport.raw(40570, v615))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            if (lookup == 0) {
                // goto LABEL_491;
            }
            v500 = Object.lookup();
            // goto LABEL_491;
            v502 = env;
            if (Class.class == 0) {
                // goto LABEL_488;
            }
            v503 = NativeSupport.raw(a1, 3, Class.class, 0);
            v502 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_488;
            }
            NativeSupport.raw(a1, v503, 0, MethodHandles.Lookup.class);
            v502 = env;
            if (String.class == 0) {
                // goto LABEL_488;
            }
            NativeSupport.raw(a1, v503, 1, String.class);
            v502 = env;
            if (MethodType.class == 0) {
                // goto LABEL_488;
            }
            NativeSupport.raw(a1, v503, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_491;
            }
            v510 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            // goto LABEL_491;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_491;
            }
            v512 = env;
            if (self.findStatic == 0) {
                v551 = NativeSupport.raw(a1);
                // label LABEL_493:
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_531;
                }
                if ((NativeSupport.raw(a1, v551, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(40578, v615))) == 0) {
                        v556 = Object.lookup();
                        return false;
                        v558 = new Class[3];
                        v558[0] = MethodHandles.Lookup.class;
                        v558[1] = String.class;
                        v558[2] = MethodType.class;
                        v565 = MethodType.methodType();
                        return false;
                        v556.findStatic();
                        return false;
                        v570 = new Class[3];
                        v570[0] = Object.class;
                        v570[1] = Long.TYPE;
                        v570[2] = Long.TYPE;
                        v579 = MethodType.methodType();
                        v581 = new Object[3];
                        v581[0] = v556;
                        v581[1] = "R";
                        v581[2] = v579;
                        v615 = InternalUtil.invokeMethodHandle();
                        v615 = InternalUtil.spreadOf();
                        v587 = NewGlobalRef(v615);
                        v615 = sub_46EF4360ED20(a1, 40578, v587);
                    }
                    v589 = new Object[3];
                    v589[0] = v551;
                    v594 = Long.valueOf();
                    v589[1] = v594;
                    v595 = Long.valueOf();
                    v589[2] = v595;
                    // goto LABEL_163;
                }
                // goto LABEL_532;
            }
            v609 = NativeSupport.raw(a1, "c");
            v616 = v500.findStatic();
            // goto LABEL_491;
            v502 = env;
            if (Class.class == 0) {
                // goto LABEL_488;
            }
            v516 = NativeSupport.raw(a1, 2, Class.class, 0, v609, v510);
            if (Long.class == 0) {
                // label LABEL_491:
                v551 = NativeSupport.exceptionOccurred();
                // goto LABEL_493;
            }
            v520 = env;
            if (Long.TYPE == 0) {
                // label LABEL_492:
                v551 = NativeSupport.raw(a1);
                // goto LABEL_493;
            }
            v522 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v516[0] = v522;
            v516[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_491;
            }
            v525 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v502 = env;
            if (Object.class == 0) {
                // label LABEL_488:
                v551 = NativeSupport.raw(a1);
                // goto LABEL_493;
            }
            v527 = NativeSupport.raw(a1, 3, Object.class, 0, v516);
            v527[0] = v500;
            v527[1] = "R";
            v527[2] = v525;
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_491;
            }
            v615 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_491;
            }
            v615 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v533 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 40570, v533);
        }
        v502 = env;
        v535 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_491;
        }
        if (Long.class == 0) {
            // goto LABEL_491;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_491;
        }
        v541 = Long.valueOf();
        v535[0] = v541;
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        v542 = Long.valueOf();
        v535[1] = v542;
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_491;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_491;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_491;
        }
        v546 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (Lf.class == 0) {
            // goto LABEL_491;
        }
        if (Lf.class == 0) {
            // goto LABEL_491;
        }
        v520 = env;
        v618 = NativeSupport.raw(a1, Lf.class, Lf.T);
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (L1.class == 0) {
            // goto LABEL_491;
        }
        if (self.W == 0) {
            // goto LABEL_491;
        }
        if (v546 != 0) {
            v617 = v546.W(v618);
            return false;
            // goto LABEL_491;
        }
        v520 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_491;
        // goto LABEL_492;
        // goto LABEL_488;
        // label LABEL_28:
        v32 = NativeSupport.exceptionOccurred();
        // goto LABEL_29;
        // goto LABEL_234;
        // goto LABEL_234;
        // goto LABEL_248;
        // label LABEL_235:
        v32 = NativeSupport.raw(a1);
        // goto LABEL_29;
        // label LABEL_248:
        v32 = NativeSupport.raw(a1);
        // label LABEL_29:
        v35 = env;
        if (Pl.class == 0) {
            // label LABEL_531:
            NativeSupport.raw(a1);
            // goto LABEL_532;
        }
        if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
            // label LABEL_532:
            v197 = env;
            // goto LABEL_533;
        }
        if (((int)(NativeSupport.raw(40555, v615))) != 0) {
            // goto LABEL_32;
        }
        if (Object.class == 0) {
            // goto LABEL_77;
        }
        if (lookup == 0) {
            // goto LABEL_77;
        }
        v89 = Object.lookup();
        // goto LABEL_77;
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_152;
        }
        v155 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
        v37 = env;
        if (String.class == 0) {
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, v155, 1, String.class);
        v37 = env;
        if (MethodType.class == 0) {
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, v155, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_77;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        // goto LABEL_77;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_77;
        }
        v164 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_153;
        }
        v598 = NativeSupport.raw(a1, "c");
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_532;
        }
        v169 = env;
        if (Class.class == 0) {
            // goto LABEL_244;
        }
        v170 = NativeSupport.raw(a1, 3, Class.class, 0, v598, v162);
        v169 = env;
        if (Object.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v170, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_151;
        }
        v175 = env;
        if (Long.TYPE == 0) {
            v182 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v170[1] = v177;
        v170[2] = Long.TYPE;
        // label LABEL_151:
        // label LABEL_245:
        if ((v182 instanceof Pl) == 0) {
            v197 = env;
            // goto LABEL_533;
        }
        // goto LABEL_156;
        v169 = env;
        if (Object.class == 0) {
            // label LABEL_244:
            v182 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v274 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
        v274[0] = v89;
        v274[1] = "R";
        v274[2] = v181;
        if (InternalUtil.class == 0) {
            // goto LABEL_151;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_151;
        }
        v615 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_151;
        }
        v615 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        v280 = NewGlobalRef(v615);
        v615 = sub_46EF4360ED20(a1, 40555, v280);
        // label LABEL_32:
        v37 = env;
        if (Object.class == 0) {
            // label LABEL_152:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_153;
        }
        v38 = NativeSupport.raw(a1, 3, Object.class, 0);
        v38[0] = v182;
        if (Long.class == 0) {
            // goto LABEL_77;
        }
        if (Long.class == 0) {
            // goto LABEL_77;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_77;
        }
        v44 = Long.valueOf();
        v38[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v45 = Long.valueOf();
        v38[2] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_77;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_77;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_77;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (v49 != 0) {
            Throw();
            // label LABEL_77:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_153;
        }
        v234 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_77;
        v90 = NativeSupport.raw(a1);
        // label LABEL_153:
        v35 = env;
        if (Pl.class == 0) {
            // goto LABEL_531;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
            // goto LABEL_532;
        }
        // label LABEL_156:
        if (((int)(NativeSupport.raw(40559, v615))) == 0) {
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
            v215 = new Class[3];
            v215[0] = Object.class;
            v215[1] = Long.TYPE;
            v215[2] = Long.TYPE;
            v224 = MethodType.methodType();
            v226 = new Object[3];
            v226[0] = v201;
            v226[1] = "R";
            v226[2] = v224;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v232 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 40559, v232);
        }
        v186 = new Object[3];
        v186[0] = v90;
        v191 = Long.valueOf();
        v186[1] = v191;
        v192 = Long.valueOf();
        v186[2] = v192;
        // label LABEL_163:
        v196 = InternalUtil.invokeSpread();
        if (v196 != 0) {
            v197 = env;
            // label LABEL_533:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_168;
    }

    // native EA: 0x46ef39b565f0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Z(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            byte v29;
            long v31;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v46;
            long v51;
            long v53;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v88;
            long v90;
            long v92;
            long v93;
            long v100;
            long v102;
            long v106;
            long v110;
            long v113;
            long v116;
            long v118;
            long v124;
            long v126;
            long v131;
            long v132;
            long v134;
            long v136;
            long v140;
            long v141;
            long v147;
            long v148;
            long v153;
            long v156;
            long v158;
            long v159;
            long v165;
            long v167;
            long v172;
            long v176;
            long v178;
            long v181;
            long v183;
            long v189;
            long v191;
            long v197;
            long v198;
            long v203;
            long v204;
            long v206;
            long v208;
            long v209;
            long v215;
            long v216;
            long v217;
            long v219;
            long v220;
            byte v223;
            long v225;
            long v231;
            long v232;
            long v236;
            long v237;
            long v241;
            long v243;
            long v250;
            long v255;
            long v258;
            long v266;
            long v268;
            long v274;
            long v276;
            long v277;
            long v280;
            long v284;
            long v286;
            long v291;
            long v292;
            long v297;
            long v299;
            long v303;
            long v304;
            long v308;
            long v310;
            long v312;
            long v314;
            long v320;
            long v326;
            long v331;
            long v335;
            long v337;
            long v343;
            long v345;
            long v347;
            long v353;
            long v356;
            long v357;
            long v363;
            long v364;
            long v365;
            long v367;
            long v370;
            long v373;
            long v377;
            long v383;
            long v388;
            long v394;
            long v397;
            long v399;
            long v405;
            long v409;
            long v410;
            long v413;
            long v416;
            long v418;
            long v421;
            long v422;
            long v425;
            long v427;
            long v430;
            long v432;
            long v438;
            long v444;
            long v448;
            long v454;
            long v456;
            long v459;
            long v462;
            long v467;
            long v471;
            long v473;
            long v479;
            long v481;
            long v483;
            long v489;
            long v490;
            long v497;
            long v499;
            long v500;
            long v505;
            long v513;
            long v520;
            long v523;
            long v525;
            long v531;
            long v535;
            long v541;
            long v542;
            long v546;
            byte v548;
            long v549;
            long v665;
            long v671;
            long v678;
            long v683;
            long v686;
            long v688;
            long v694;
            long v696;
            long v697;
            long v703;
            long v704;
            long v710;
            long v712;
            long v719;
            long v724;
            long v732;
            long v734;
            long v740;
            long v742;
            long v747;
            long v748;
            long v752;
            long v754;
            long v761;
            long v769;
            long v779;
            long v781;
            long v785;
            long v789;
            long v794;
            long v795;
            long v799;
            long v811;
            long v824;
            long v825;
            long v827;
            long v829;
            long v831;
            long v834;
            long v845;
            long v855;
            long v857;
            long v858;
            long v860;
            long v865;
            long v867;
            long v870;
            long v880;
            long v881;
            long v887;
            long v889;
            long v892;
            long v898;
            long v899;
            byte v905;
            long v906;
            long v911;
            long v917;
            long v924;
            long v932;
            long v934;
            long v940;
            long v942;
            long v947;
            long v948;
            long v952;
            long v954;
            long v960;
            long v965;
            long v974;
            long v976;
            long v980;
            long v983;
            long v988;
            long v989;
            long v994;
            long v997;
            long v1001;
            long v1003;
            long v1005;
            long v1006;
            long v1009;
            long v1016;
            long v1031;
            long v1032;
            long v1033;
            long v1034;
            long v1035;
            long v1037;

        if (arg0 == 0) {
            // goto LABEL_511;
        }
        if (arg0.length <= 0) {
            // goto LABEL_512;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_512;
        }
        if (arg0[0] == 0) {
            // label LABEL_511:
            // label LABEL_512:
            return false;
        }
        v10 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(40556, v1031))) == 0) {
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
            v79[1] = "R";
            v79[2] = v77;
            v1031 = InternalUtil.invokeMethodHandle();
            v1031 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v1031);
            v1031 = sub_46EF4360ED20(a1, 40556, v85);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = v10 ^ hb.b;
        v23 = Long.valueOf();
        v16[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = v27.booleanValue();
        if (((int)(NativeSupport.raw(40558, v1031))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v87 = Object.lookup();
            // goto LABEL_68;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_280;
            }
            v93 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v92 = env;
            if (String.class == 0) {
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, v93, 1, String.class);
            v92 = env;
            if (MethodType.class == 0) {
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, v93, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            // goto LABEL_68;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v102 = env;
            if (self.findStatic == 0) {
                // goto LABEL_281;
            }
            v994 = NativeSupport.raw(a1, "c");
            v1032 = v87.findStatic();
            // goto LABEL_68;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_280;
            }
            v106 = NativeSupport.raw(a1, 2, Class.class, 0, v994, v100);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v110 = env;
            if (Long.TYPE == 0) {
                // label LABEL_286:
                v46 = NativeSupport.raw(a1);
                // label LABEL_69:
                v90 = env;
                if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                    // goto LABEL_316;
                }
                // goto LABEL_165;
                // goto LABEL_315;
            }
            v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v106[0] = v113;
            v106[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v92 = env;
            if (Object.class == 0) {
                // label LABEL_280:
                v46 = NativeSupport.raw(a1);
                // goto LABEL_69;
            }
            v118 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
            v118[0] = v87;
            v118[1] = "N";
            v118[2] = v116;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_68;
            }
            v1031 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_68;
            }
            v1031 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v124 = NewGlobalRef(v1031);
            v1031 = sub_46EF4360ED20(a1, 40558, v124);
        }
        v31 = env;
        if (Object.class == 0) {
            // label LABEL_162:
            v204 = NativeSupport.raw(a1);
            // goto LABEL_163;
        }
        v32 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_161;
        }
        if (Long.class == 0) {
            // goto LABEL_161;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_161;
        }
        v37 = Long.valueOf();
        v32[0] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v38 = Long.valueOf();
        v32[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_161;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_161;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_161;
        }
        v42 = InternalUtil.invokeSpread();
        v44 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_35:
            v46 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_68;
        }
        if (((int)(NativeSupport.raw(40564, v1031))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v312 = Object.lookup();
            // goto LABEL_68;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_280;
            }
            v314 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, v314, 0, MethodHandles.Lookup.class);
            v92 = env;
            if (String.class == 0) {
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, v314, 1, String.class);
            v92 = env;
            if (MethodType.class == 0) {
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, v314, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v320 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (hb.class == 0) {
                // goto LABEL_68;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v102 = env;
            v1003 = NativeSupport.raw(a1, "c");
            v312.findStatic();
            // goto LABEL_68;
            v92 = env;
            v326 = NativeSupport.raw(a1, 3, Class.class, 0, v1003, v320);
            v92 = env;
            NativeSupport.raw(a1, v326, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v110 = env;
            v331 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v326[1] = v331;
            v326[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v335 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v92 = env;
            v337 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
            v337[0] = v312;
            v337[1] = "\u00ce";
            v337[2] = v335;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_68;
            }
            v1031 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_68;
            }
            v1031 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v343 = NewGlobalRef(v1031);
            v1031 = sub_46EF4360ED20(a1, 40564, v343);
            // goto LABEL_98;
            // goto LABEL_280;
            // goto LABEL_286;
            // goto LABEL_280;
            // label LABEL_281:
            v46 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        // label LABEL_98:
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_162;
        }
        v126 = NativeSupport.raw(a1, 3, Object.class, 0, v32);
        v126[0] = v42;
        if (Long.class == 0) {
            // goto LABEL_161;
        }
        if (Long.class == 0) {
            // goto LABEL_161;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_161;
        }
        v131 = Long.valueOf();
        v126[1] = v131;
        if ((NativeSupport.hasException()) || (v132 = Long.valueOf(), v126[2] = v132, NativeSupport.hasException())) {
            // label LABEL_68:
            v46 = NativeSupport.exceptionOccurred();
            // goto LABEL_69;
        }
        // label LABEL_161:
        v204 = NativeSupport.exceptionOccurred();
        // label LABEL_163:
        v206 = env;
        if (Pl.class == 0) {
            // goto LABEL_515;
        }
        if ((NativeSupport.raw(a1, v204, Pl.class)) == 0) {
            // goto LABEL_516;
        }
        // label LABEL_165:
        if (((int)(NativeSupport.raw(40583, v1031))) != 0) {
            // label LABEL_166:
            v208 = env;
            if (Object.class == 0) {
                v217 = NativeSupport.raw(a1);
                // goto LABEL_181;
            }
            v209 = NativeSupport.raw(a1, 3, Object.class, 0);
            v209[0] = v204;
            v215 = Long.valueOf();
            v209[1] = v215;
            v216 = Long.valueOf();
            v209[2] = v216;
            v308 = InternalUtil.invokeSpread();
            v310 = env;
            if (NativeSupport.hasException()) {
                v217 = NativeSupport.raw(a1);
                // goto LABEL_181;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v308 != 0) {
                    Throw(v308);
                    // goto LABEL_172;
                }
                v345 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_172;
                v217 = NativeSupport.raw(a1);
                // label LABEL_181:
                v206 = env;
                v223 = NativeSupport.raw(a1, v217, Pl.class);
                // goto LABEL_183;
                // label LABEL_515:
                NativeSupport.raw(a1);
                // goto LABEL_516;
            }
            // goto LABEL_172;
        }
        v219 = Object.lookup();
        v276 = env;
        if (Class.class == 0) {
            // goto LABEL_243;
        }
        v277 = NativeSupport.raw(a1, 3, Class.class, 0);
        v276 = env;
        // label LABEL_243:
        v220 = NativeSupport.raw(a1);
        // label LABEL_177:
        v206 = env;
        if ((NativeSupport.raw(a1, v220, Pl.class)) != 0) {
            // label LABEL_184:
            if (((int)(NativeSupport.raw(40586, v1031))) == 0) {
                v241 = Object.lookup();
                return false;
                v243 = new Class[3];
                v243[0] = MethodHandles.Lookup.class;
                v243[1] = String.class;
                v243[2] = MethodType.class;
                v250 = MethodType.methodType();
                return false;
                v241.findStatic();
                return false;
                v255 = new Class[3];
                v258 = env;
                NativeSupport.raw(a1, v255, 0, Object.class);
                v255[1] = Long.TYPE;
                v255[2] = Long.TYPE;
                v266 = MethodType.methodType();
                v268 = new Object[3];
                v268[0] = v241;
                v268[1] = "R";
                v268[2] = v266;
                v1031 = InternalUtil.invokeMethodHandle();
                v1031 = InternalUtil.spreadOf();
                v274 = NewGlobalRef(v1031);
                v1031 = sub_46EF4360ED20(a1, 40586, v274);
            }
            v225 = new Object[3];
            v225[0] = v220;
            v231 = Long.valueOf();
            v225[1] = v231;
            v232 = Long.valueOf();
            v225[2] = v232;
            v236 = InternalUtil.invokeSpread();
            if (v236 != 0) {
                // label LABEL_195:
                v237 = env;
                // label LABEL_517:
                NativeSupport.raw(a1, v236);
                return false;
            }
            // goto LABEL_511;
            return false;
        }
        // label LABEL_516:
        v237 = env;
        // goto LABEL_517;
        // goto LABEL_515;
        NativeSupport.raw(a1, v277, 2, v280);
        v284 = Object.methodType();
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_172;
        }
        v286 = env;
        if (self.findStatic == 0) {
            v217 = NativeSupport.raw(a1);
            // goto LABEL_181;
        }
        v1001 = NativeSupport.raw(a1, "c");
        v219.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_172:
            v217 = NativeSupport.exceptionOccurred();
            // goto LABEL_181;
        }
        v291 = env;
        v292 = NativeSupport.raw(a1, 3, Class.class, 0, v1001, v284);
        v291 = env;
        NativeSupport.raw(a1, v292, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_242;
        }
        v297 = env;
        if (Long.TYPE == 0) {
            v304 = NativeSupport.raw(a1);
            // goto LABEL_296;
        }
        v299 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v292[1] = v299;
        v292[2] = Long.TYPE;
        // label LABEL_242:
        // label LABEL_296:
        v223 = v304 instanceof Pl;
        // label LABEL_183:
        if (v223 != 0) {
            // goto LABEL_184;
        }
        // goto LABEL_516;
        v291 = env;
        v347 = NativeSupport.raw(a1, 3, Object.class, 0, v292);
        v347[0] = v219;
        v347[1] = "R";
        v347[2] = v303;
        v1031 = InternalUtil.invokeMethodHandle();
        v1031 = InternalUtil.spreadOf();
        v353 = NewGlobalRef(v1031);
        v1031 = sub_46EF4360ED20(a1, 40583, v353);
        // goto LABEL_166;
        // goto LABEL_242;
        v304 = NativeSupport.raw(a1);
        // goto LABEL_296;
        // label LABEL_572:
        v236 = NativeSupport.exceptionOccurred();
        // goto LABEL_195;
        v220 = NativeSupport.exceptionOccurred();
        // goto LABEL_177;
        v136 = v134.method();
        v44 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_68;
        }
        if (v29 != 0) {
            // goto LABEL_110;
        }
        if (((int)(NativeSupport.raw(40572, v1031))) != 0) {
            // goto LABEL_298;
        }
        if (Object.class == 0) {
            // goto LABEL_320;
        }
        if (lookup == 0) {
            // goto LABEL_320;
        }
        v1032 = Object.lookup();
        // goto LABEL_320;
        v409 = env;
        if (Class.class == 0) {
            // goto LABEL_385;
        }
        v410 = NativeSupport.raw(a1, 3, Class.class, 0);
        v409 = env;
        // label LABEL_385:
        v373 = NativeSupport.raw(a1);
        // goto LABEL_321;
        NativeSupport.raw(a1, v292, 2, v413);
        if (methodType == 0) {
            // goto LABEL_320;
        }
        v416 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_320;
        }
        if (hb.class == 0) {
            // goto LABEL_320;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_320;
        }
        v418 = env;
        if (self.findStatic == 0) {
            v373 = NativeSupport.raw(a1);
            // goto LABEL_321;
        }
        v1006 = NativeSupport.raw(a1, "c");
        v1032 = v1032.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_320:
            v373 = NativeSupport.exceptionOccurred();
            // label LABEL_321:
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v373, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // label LABEL_890:
            if ((v373 instanceof Pl) == 0) {
                // goto LABEL_316;
            }
            // goto LABEL_184;
        }
        if (M3.class == 0) {
            // goto LABEL_304;
        }
        v421 = env;
        if (Class.class == 0) {
            // goto LABEL_647;
        }
        v422 = NativeSupport.raw(a1, 2, Class.class, 0, v1006, v416);
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        v425 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_648;
        }
        v427 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v422[0] = v427;
        v422[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_304;
        }
        v430 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v421 = env;
        if (Object.class == 0) {
            // goto LABEL_647;
        }
        v432 = NativeSupport.raw(a1, 3, Object.class, 0, v422);
        v432[0] = v1032;
        v432[1] = "N";
        v432[2] = v430;
        if (InternalUtil.class == 0) {
            // goto LABEL_304;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_304;
        }
        v1031 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_304;
        }
        v1031 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v438 = NewGlobalRef(v1031);
        v1031 = sub_46EF4360ED20(a1, 40572, v438);
        // label LABEL_298:
        v356 = env;
        if (Object.class == 0) {
            v88 = NativeSupport.raw(a1);
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        v357 = NativeSupport.raw(a1, 2, Object.class, 0, v126);
        if (Long.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (Long.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (Long.valueOf == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        v363 = Long.valueOf();
        v357[0] = v363;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v364 = Long.valueOf();
        v357[1] = v364;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (InternalUtil.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (InternalUtil.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (InternalUtil.invokeSpread == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        v1033 = InternalUtil.invokeSpread();
        v444 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_430:
            v365 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_304;
        }
        if (((int)(NativeSupport.raw(40574, v1031))) != 0) {
            // goto LABEL_420;
        }
        if (Object.class == 0) {
            // goto LABEL_304;
        }
        if (lookup == 0) {
            // goto LABEL_304;
        }
        v1032 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (CallSite.class == 0) {
            // goto LABEL_304;
        }
        v421 = env;
        if (Class.class == 0) {
            // goto LABEL_647;
        }
        v448 = NativeSupport.raw(a1, 3, Class.class, 0);
        v421 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_647;
        }
        NativeSupport.raw(a1, v448, 0, MethodHandles.Lookup.class);
        v421 = env;
        if (String.class == 0) {
            // goto LABEL_647;
        }
        NativeSupport.raw(a1, v448, 1, String.class);
        v421 = env;
        if (MethodType.class == 0) {
            // goto LABEL_647;
        }
        NativeSupport.raw(a1, v448, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_304;
        }
        v454 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (hb.class == 0) {
            // goto LABEL_304;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_304;
        }
        v456 = env;
        if (self.findStatic == 0) {
            // goto LABEL_649;
        }
        v1009 = NativeSupport.raw(a1, "c");
        v1034 = v1032.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (Pg.class == 0) {
            // goto LABEL_304;
        }
        v421 = env;
        if (Class.class == 0) {
            // goto LABEL_647;
        }
        v459 = NativeSupport.raw(a1, 4, Class.class, 0, v1009, v454);
        v421 = env;
        if (Object.class == 0) {
            // goto LABEL_647;
        }
        NativeSupport.raw(a1, v459, 0, Object.class);
        v462 = env;
        NativeSupport.raw(a1, v459, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        v425 = env;
        if (Long.TYPE == 0) {
            // label LABEL_648:
            v365 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v459[2] = v467;
        v459[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_304;
        }
        v471 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v421 = env;
        if (Object.class == 0) {
            // goto LABEL_647;
        }
        v473 = NativeSupport.raw(a1, 3, Object.class, 0, v459);
        v473[0] = v1032;
        v473[1] = "\u00ce";
        v473[2] = v471;
        if (InternalUtil.class == 0) {
            // goto LABEL_304;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_304;
        }
        v1031 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_304;
        }
        v1031 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v479 = NewGlobalRef(v1031);
        v1031 = sub_46EF4360ED20(a1, 40574, v479);
        // label LABEL_420:
        v481 = env;
        if (Object.class == 0) {
            v88 = NativeSupport.raw(a1);
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        v483 = NativeSupport.raw(a1, 4, Object.class, 0, v357);
        v483[0] = v136;
        v483[1] = v1033;
        if (Long.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (Long.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (Long.valueOf == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        v489 = Long.valueOf();
        v483[2] = v489;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v490 = Long.valueOf();
        v483[3] = v490;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (InternalUtil.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (InternalUtil.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (InternalUtil.invokeSpread == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        v1032 = InternalUtil.invokeSpread();
        v444 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_304;
        }
        if (((int)(NativeSupport.raw(40577, v1031))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_304;
            }
            if (lookup == 0) {
                // goto LABEL_304;
            }
            v1033 = Object.lookup();
            // goto LABEL_304;
            v421 = env;
            if (Class.class == 0) {
                // goto LABEL_647;
            }
            v665 = NativeSupport.raw(a1, 3, Class.class, 0);
            v421 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_647;
            }
            NativeSupport.raw(a1, v665, 0, MethodHandles.Lookup.class);
            v421 = env;
            if (String.class == 0) {
                // goto LABEL_647;
            }
            NativeSupport.raw(a1, v665, 1, String.class);
            v421 = env;
            if (MethodType.class == 0) {
                // goto LABEL_647;
            }
            NativeSupport.raw(a1, v665, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_304;
            }
            v671 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            if (hb.class == 0) {
                // goto LABEL_304;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_304;
            }
            v456 = env;
            v1016 = NativeSupport.raw(a1, "c");
            v1033 = v1033.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            if (CNH.class == 0) {
                // goto LABEL_304;
            }
            v421 = env;
            v678 = NativeSupport.raw(a1, 2, Class.class, 0, v1016, v671);
            if (Long.class == 0) {
                // goto LABEL_304;
            }
            v425 = env;
            v683 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v678[0] = v683;
            v678[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            v686 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            v421 = env;
            v688 = NativeSupport.raw(a1, 3, Object.class, 0, v678);
            v688[0] = v1033;
            v688[1] = "N";
            v688[2] = v686;
            if (InternalUtil.class == 0) {
                // goto LABEL_304;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_304;
            }
            v1031 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_304;
            }
            v1031 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            v694 = NewGlobalRef(v1031);
            v1031 = sub_46EF4360ED20(a1, 40577, v694);
            // goto LABEL_638;
            // goto LABEL_647;
            // goto LABEL_648;
            // label LABEL_647:
            v365 = NativeSupport.raw(a1);
            // goto LABEL_305;
            // label LABEL_649:
            v365 = NativeSupport.raw(a1);
            // label LABEL_305:
            v367 = env;
            if ((NativeSupport.raw(a1, v365, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
            // label LABEL_895:
            NativeSupport.raw(a1);
            // goto LABEL_316;
        }
        // label LABEL_638:
        v696 = env;
        if (Object.class == 0) {
            v88 = NativeSupport.raw(a1);
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        v697 = NativeSupport.raw(a1, 2, Object.class, 0, v483);
        if (Long.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (Long.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (Long.valueOf == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        v703 = Long.valueOf();
        v697[0] = v703;
        if (NativeSupport.hasException()) {
            // label LABEL_304:
            v365 = NativeSupport.exceptionOccurred();
            // goto LABEL_305;
        }
        v704 = Long.valueOf();
        v697[1] = v704;
        if (NativeSupport.hasException()) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (InternalUtil.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (InternalUtil.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (InternalUtil.invokeSpread == 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        v1033 = InternalUtil.invokeSpread();
        v811 = env;
        if (NativeSupport.hasException()) {
            v88 = NativeSupport.raw(a1);
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
        }
        if (((int)(NativeSupport.raw(40580, v1031))) == 0) {
            if (Object.class == 0) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            if (lookup == 0) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v1034 = Object.lookup();
            if (NativeSupport.hasException()) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v88 = NativeSupport.exceptionOccurred();
            v367 = env;
            if (Pl.class == 0) {
                // goto LABEL_895;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // goto LABEL_165;
            }
            // goto LABEL_890;
            v824 = env;
            if (Class.class == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v825 = NativeSupport.raw(a1, 3, Class.class, 0);
            v827 = env;
            if (MethodHandles.Lookup.class == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            NativeSupport.raw(a1, v825, 0, MethodHandles.Lookup.class);
            v829 = env;
            if (String.class == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            NativeSupport.raw(a1, v825, 1, String.class);
            v831 = env;
            if (MethodType.class == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            NativeSupport.raw(a1, v825, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v834 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            if (hb.class == 0) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            if (MethodHandles.Lookup.class == 0) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v845 = env;
            if (self.findStatic == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            NativeSupport.raw(a1, "c");
            v1034 = v1034.findStatic();
            if (NativeSupport.hasException()) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            if (Boolean.class == 0) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v855 = env;
            if (Boolean.TYPE == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v1037 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v857 = env;
            if (Class.class == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v858 = NativeSupport.raw(a1, 4, Class.class, 0);
            v860 = env;
            if (Object.class == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            NativeSupport.raw(a1, v858, 0, Object.class);
            v858[1] = Object.class;
            if (Long.class == 0) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v865 = env;
            if (Long.TYPE == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v867 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v858[2] = v867;
            v858[3] = Long.TYPE;
            if (MethodType.class == 0) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v870 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v88 = NativeSupport.exceptionOccurred();
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v880 = env;
            if (Object.class == 0) {
                v88 = NativeSupport.raw(a1);
                v367 = env;
                if (Pl.class == 0) {
                    // goto LABEL_895;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_890;
            }
            v881 = NativeSupport.raw(a1, 3, Object.class, 0, v858, v834);
            v881[0] = v1034;
            v881[1] = "\u00ce";
            v881[2] = v870;
            if (InternalUtil.class == 0) {
                // goto LABEL_887;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_887;
            }
            v1031 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_887;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_887;
            }
            v1031 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_887;
            }
            v887 = NewGlobalRef(v1031);
            v1031 = sub_46EF4360ED20(a1, 40580, v887);
        }
        v889 = env;
        if (Object.class == 0) {
            v906 = NativeSupport.raw(a1);
            // goto LABEL_888;
        }
        v892 = NativeSupport.raw(a1, 4, Object.class, 0, v697);
        v892[0] = v1032;
        v892[1] = v1033;
        if (Long.class == 0) {
            // goto LABEL_887;
        }
        if (Long.class == 0) {
            // goto LABEL_887;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_887;
        }
        v898 = Long.valueOf();
        v892[2] = v898;
        if (NativeSupport.hasException()) {
            // goto LABEL_887;
        }
        v899 = Long.valueOf();
        v892[3] = v899;
        if (NativeSupport.hasException()) {
            // goto LABEL_887;
        }
        // label LABEL_887:
        v906 = NativeSupport.exceptionOccurred();
        // label LABEL_888:
        v367 = env;
        if (Pl.class == 0) {
            // goto LABEL_895;
        }
        if ((NativeSupport.raw(a1, v906, Pl.class)) != 0) {
            // goto LABEL_165;
        }
        // goto LABEL_890;
        if (v905 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(40588, v1031))) == 0) {
            v1032 = Object.lookup();
            return false;
            v911 = new Class[3];
            v911[0] = MethodHandles.Lookup.class;
            v911[1] = String.class;
            v911[2] = MethodType.class;
            v917 = MethodType.methodType();
            v1032 = v1032.findStatic();
            v924 = new Class[2];
            v924[0] = Long.TYPE;
            v924[1] = Long.TYPE;
            v932 = MethodType.methodType();
            v934 = new Object[3];
            v934[0] = v1032;
            v934[1] = "N";
            v934[2] = v932;
            v1031 = InternalUtil.invokeMethodHandle();
            v1031 = InternalUtil.spreadOf();
            v940 = NewGlobalRef(v1031);
            v1031 = sub_46EF4360ED20(a1, 40588, v940);
        }
        v942 = new Object[2];
        v947 = Long.valueOf();
        v942[0] = v947;
        v948 = Long.valueOf();
        v942[1] = v948;
        v1033 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(40589, v1031))) == 0) {
            v952 = Object.lookup();
            return false;
            v954 = new Class[3];
            v954[0] = MethodHandles.Lookup.class;
            v954[1] = String.class;
            v954[2] = MethodType.class;
            v960 = MethodType.methodType();
            return false;
            v1034 = v952.findStatic();
            return false;
            v965 = new Class[3];
            v965[0] = Object.class;
            v965[1] = Long.TYPE;
            v965[2] = Long.TYPE;
            v974 = MethodType.methodType();
            v976 = new Object[3];
            v976[0] = v952;
            v976[1] = "\u00ce";
            v976[2] = v974;
            v1031 = InternalUtil.invokeMethodHandle();
            v1031 = InternalUtil.spreadOf();
            v980 = NewGlobalRef(v1031);
            v1031 = sub_46EF4360ED20(a1, 40589, v980);
        }
        v983 = new Object[3];
        v983[0] = v1033;
        v988 = Long.valueOf();
        v983[1] = v988;
        v989 = Long.valueOf();
        v983[2] = v989;
        v136 = InternalUtil.invokeSpread();
        // label LABEL_110:
        if (((int)(NativeSupport.raw(40590, v1031))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_311;
            }
            if (lookup == 0) {
                // goto LABEL_311;
            }
            v370 = Object.lookup();
            // goto LABEL_311;
            v158 = env;
            if (Class.class == 0) {
                // goto LABEL_546;
            }
            v377 = NativeSupport.raw(a1, 3, Class.class, 0);
            v158 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_546;
            }
            NativeSupport.raw(a1, v377, 0, MethodHandles.Lookup.class);
            v158 = env;
            if (String.class == 0) {
                // goto LABEL_546;
            }
            NativeSupport.raw(a1, v377, 1, String.class);
            v158 = env;
            if (MethodType.class == 0) {
                // goto LABEL_546;
            }
            NativeSupport.raw(a1, v377, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_311;
            }
            v383 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            // goto LABEL_311;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_311;
            }
            v167 = env;
            if (self.findStatic == 0) {
                // goto LABEL_579;
            }
            v1005 = NativeSupport.raw(a1, "c");
            v1033 = v370.findStatic();
            // goto LABEL_311;
            v158 = env;
            if (Class.class == 0) {
                // goto LABEL_546;
            }
            v388 = NativeSupport.raw(a1, 3, Class.class, 0, v1005, v383);
            v158 = env;
            if (Object.class == 0) {
                // goto LABEL_546;
            }
            NativeSupport.raw(a1, v388, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            v176 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_580;
            }
            v394 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v388[1] = v394;
            v388[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_311;
            }
            v397 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            v158 = env;
            if (Object.class == 0) {
                // goto LABEL_546;
            }
            v399 = NativeSupport.raw(a1, 3, Object.class, 0, v388);
            v399[0] = v370;
            v399[1] = "\u00ce";
            v399[2] = v397;
            if (InternalUtil.class == 0) {
                // goto LABEL_311;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_311;
            }
            v1031 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_311;
            }
            v1031 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            v405 = NewGlobalRef(v1031);
            v1031 = sub_46EF4360ED20(a1, 40590, v405);
        }
        v140 = env;
        if (Object.class == 0) {
            // goto LABEL_479;
        }
        v141 = NativeSupport.raw(a1, 3, Object.class, 0);
        v141[0] = v136;
        if (Long.class == 0) {
            // goto LABEL_478;
        }
        if (Long.class == 0) {
            // goto LABEL_478;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_478;
        }
        v147 = Long.valueOf();
        v141[1] = v147;
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        v148 = Long.valueOf();
        v141[2] = v148;
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_478;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_478;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_478;
        }
        v1032 = InternalUtil.invokeSpread();
        v153 = env;
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_311;
        }
        if (((int)(NativeSupport.raw(40595, v1031))) != 0) {
            // goto LABEL_150;
        }
        if (Object.class == 0) {
            // goto LABEL_311;
        }
        if (lookup == 0) {
            // goto LABEL_311;
        }
        v156 = Object.lookup();
        // goto LABEL_311;
        v158 = env;
        if (Class.class == 0) {
            // goto LABEL_546;
        }
        v159 = NativeSupport.raw(a1, 3, Class.class, 0);
        v158 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_546;
        }
        NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
        v158 = env;
        if (String.class == 0) {
            // goto LABEL_546;
        }
        NativeSupport.raw(a1, v159, 1, String.class);
        v158 = env;
        if (MethodType.class == 0) {
            // goto LABEL_546;
        }
        NativeSupport.raw(a1, v159, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_311;
        }
        v165 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        // goto LABEL_311;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_311;
        }
        v167 = env;
        if (self.findStatic == 0) {
            // label LABEL_579:
            v203 = NativeSupport.raw(a1);
            // goto LABEL_312;
        }
        v997 = NativeSupport.raw(a1, "c");
        v1033 = v156.findStatic();
        // goto LABEL_311;
        v158 = env;
        if (Class.class == 0) {
            // goto LABEL_546;
        }
        v172 = NativeSupport.raw(a1, 2, Class.class, 0, v997, v165);
        if (Long.class == 0) {
            // label LABEL_311:
            v203 = NativeSupport.exceptionOccurred();
            // goto LABEL_312;
        }
        v176 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_580;
        }
        v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v172[0] = v178;
        v172[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_311;
        }
        v181 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        v158 = env;
        if (Object.class == 0) {
            // goto LABEL_546;
        }
        v183 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
        v183[0] = v156;
        v183[1] = "N";
        v183[2] = v181;
        if (InternalUtil.class == 0) {
            // goto LABEL_311;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_311;
        }
        v1031 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_311;
        }
        v1031 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        v189 = NewGlobalRef(v1031);
        v1031 = sub_46EF4360ED20(a1, 40595, v189);
        // label LABEL_150:
        v140 = env;
        if (Object.class == 0) {
            // goto LABEL_479;
        }
        v191 = NativeSupport.raw(a1, 2, Object.class, 0, v141);
        if (Long.class == 0) {
            // goto LABEL_478;
        }
        if (Long.class == 0) {
            // goto LABEL_478;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_478;
        }
        v197 = Long.valueOf();
        v191[0] = v197;
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        v198 = Long.valueOf();
        v191[1] = v198;
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_478;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_478;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_478;
        }
        v1033 = InternalUtil.invokeSpread();
        v153 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_311;
        }
        if (((int)(NativeSupport.raw(40601, v1031))) != 0) {
            // goto LABEL_465;
        }
        if (Object.class == 0) {
            // goto LABEL_478;
        }
        if (lookup == 0) {
            // goto LABEL_478;
        }
        v497 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        // label LABEL_478:
        v549 = NativeSupport.exceptionOccurred();
        // label LABEL_480:
        v206 = env;
        if (Pl.class == 0) {
            // goto LABEL_515;
        }
        if ((NativeSupport.raw(a1, v549, Pl.class)) == 0) {
            // goto LABEL_516;
        }
        // goto LABEL_482;
        v140 = env;
        // label LABEL_479:
        v549 = NativeSupport.raw(a1);
        // goto LABEL_480;
        NativeSupport.raw(a1, v499, 0, v500);
        v158 = env;
        if (String.class == 0) {
            // goto LABEL_546;
        }
        NativeSupport.raw(a1, v499, 1, String.class);
        v158 = env;
        if (MethodType.class == 0) {
            // goto LABEL_546;
        }
        NativeSupport.raw(a1, v499, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_311;
        }
        v505 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        // goto LABEL_311;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_311;
        }
        v167 = env;
        if (self.findStatic == 0) {
            // goto LABEL_579;
        }
        NativeSupport.raw(a1, "c");
        v1034 = v497.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        if (Boolean.class == 0) {
            // goto LABEL_311;
        }
        v176 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_580:
            v203 = NativeSupport.raw(a1);
            // goto LABEL_312;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v158 = env;
        if (Class.class == 0) {
            // goto LABEL_546;
        }
        v513 = NativeSupport.raw(a1, 4, Class.class, 0);
        v158 = env;
        if (Object.class == 0) {
            // goto LABEL_546;
        }
        NativeSupport.raw(a1, v513, 0, Object.class);
        v513[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_311;
        }
        v176 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_580;
        }
        v520 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v513[2] = v520;
        v513[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_311;
        }
        v523 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        v158 = env;
        if (Object.class == 0) {
            // label LABEL_546:
            v203 = NativeSupport.raw(a1);
            // goto LABEL_312;
        }
        v525 = NativeSupport.raw(a1, 3, Object.class, 0, v513, v505);
        v525[0] = v497;
        v525[1] = "\u00ce";
        v525[2] = v523;
        if (InternalUtil.class == 0) {
            // goto LABEL_311;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_311;
        }
        v1031 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_311;
        }
        v1031 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        v531 = NewGlobalRef(v1031);
        v1031 = sub_46EF4360ED20(a1, 40601, v531);
        // label LABEL_465:
        v140 = env;
        if (Object.class == 0) {
            // goto LABEL_479;
        }
        v535 = NativeSupport.raw(a1, 4, Object.class, 0, v191);
        v535[0] = v1032;
        v535[1] = v1033;
        if (Long.class == 0) {
            // goto LABEL_478;
        }
        if (Long.class == 0) {
            // goto LABEL_478;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_478;
        }
        v541 = Long.valueOf();
        v535[2] = v541;
        if (NativeSupport.hasException()) {
            // goto LABEL_478;
        }
        v542 = Long.valueOf();
        v535[3] = v542;
        if (NativeSupport.hasException()) {
            // goto LABEL_478;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_478;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_478;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_478;
        }
        v546 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_478;
        }
        if (Boolean.class == 0) {
            // goto LABEL_478;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_478;
        }
        v548 = v546.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_478;
        }
        if (((v22 <= 0x10F3AB53B9FE5DC6) && (v29 == 0)) && (v548 != 0)) {
            v1033 = H5.M();
            if (((int)(NativeSupport.raw(40606, v1031))) == 0) {
                v710 = Object.lookup();
                return false;
                v712 = new Class[3];
                v712[0] = MethodHandles.Lookup.class;
                v712[1] = String.class;
                v712[2] = MethodType.class;
                v719 = MethodType.methodType();
                return false;
                v1032 = v710.findStatic();
                return false;
                v724 = new Class[2];
                v724[0] = Long.TYPE;
                v724[1] = Long.TYPE;
                v732 = MethodType.methodType();
                v734 = new Object[3];
                v734[0] = v710;
                v734[1] = "N";
                v734[2] = v732;
                v1031 = InternalUtil.invokeMethodHandle();
                v1031 = InternalUtil.spreadOf();
                v740 = NewGlobalRef(v1031);
                v1031 = sub_46EF4360ED20(a1, 40606, v740);
            }
            v742 = new Object[2];
            v747 = Long.valueOf();
            v742[0] = v747;
            v748 = Long.valueOf();
            v742[1] = v748;
            v1034 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(40607, v1031))) == 0) {
                v752 = Object.lookup();
                return false;
                v754 = new Class[3];
                v754[0] = MethodHandles.Lookup.class;
                v754[1] = String.class;
                v754[2] = MethodType.class;
                v761 = MethodType.methodType();
                return false;
                v1035 = v752.findStatic();
                v769 = new Class[4];
                v769[0] = Object.class;
                v769[1] = Object.class;
                v769[2] = Long.TYPE;
                v769[3] = Long.TYPE;
                v779 = MethodType.methodType();
                v781 = new Object[3];
                v781[0] = v752;
                v781[1] = "\u00ce";
                v781[2] = v779;
                v1031 = InternalUtil.invokeMethodHandle();
                v1031 = InternalUtil.spreadOf();
                v785 = NewGlobalRef(v1031);
                v1031 = sub_46EF4360ED20(a1, 40607, v785);
            }
            v789 = new Object[4];
            v789[0] = v1033;
            v789[1] = v1034;
            v794 = Long.valueOf();
            v789[2] = v794;
            v795 = Long.valueOf();
            v789[3] = v795;
            v799 = InternalUtil.invokeSpread();
            v799.booleanValue();
        }
    }

    // native EA: 0x46ef39b61d50  (()La/bZ;)
    // lift confidence: high
    public bZ X() {
            return self.g;
    }

    // native EA: 0x46ef39b61e50  (()La/ri;)
    // lift confidence: high
    public ri O() {
            return self.w;
    }

    // native EA: 0x46ef39b61f50  (()La/ri;)
    // lift confidence: high
    public ri j() {
            return self.r;
    }

    // native EA: 0x46ef39b62050  (()La/bN;)
    // lift confidence: high
    public bN U() {
            return self.I;
    }

    // native EA: 0x46ef39b62150  (()La/bN;)
    // lift confidence: high
    public bN J() {
            return self.h;
    }

    // native EA: 0x46ef39b62250  (()La/bZ;)
    // lift confidence: high
    public bZ V() {
            return self.G;
    }

    // native EA: 0x46ef39b62350  (()La/ri;)
    // lift confidence: high
    public ri J() {
            return self.S;
    }

    // native EA: 0x46ef39b62450  (()La/ri;)
    // lift confidence: high
    public ri S() {
            return self.d;
    }

    // native EA: 0x46ef39b62550  (()La/ri;)
    // lift confidence: high
    public ri n() {
            return self.a;
    }

    // native EA: 0x46ef39b62650  (()La/bN;)
    // lift confidence: high
    public bN p() {
            return self.j;
    }

    // native EA: 0x46ef39b62750  (()La/bE;)
    // lift confidence: high
    public bE O() {
            return self.N;
    }

    // native EA: 0x46ef39b62850  (()La/aZ;)
    // lift confidence: high
    public aZ y() {
            return self.M;
    }

    // native EA: 0x46ef39b62950  (()Z)
    // lift confidence: high
    public boolean p() {
            return (self.L != 0);
    }

    // native EA: 0x46ef39b62a50  (()Z)
    // lift confidence: high
    public boolean J() {
            return (self.X != 0);
    }

    // native EA: 0x46ef39b62b50  (([Ljava/lang/Object;)La/HV;)
    // lift confidence: high
     HV o(Object[] arg0) {
            return self.k;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39b62c50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39b62c60  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef39b633f0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7433;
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
        if (hb.class == 0) {
            // goto LABEL_186;
        }
        if (hb.f == 0) {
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
        if (hb.f == 0) {
            // goto LABEL_183;
        }
        v129 = hb.f.get(v9);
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
        if (hb.class == 0) {
            // goto LABEL_23;
        }
        if (hb.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (hb.l == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, hb.class, hb.l);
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
        if (((int)(NativeSupport.raw(40592, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 40592, v84);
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
        if (((int)(NativeSupport.raw(40594, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 40594, v108);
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
                    v129 = NativeSupport.raw(a1, hb.class, hb.l);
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
                                    if (hb.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= hb.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(40600, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 40600, v112);
                                    }
                                    if (hb.c[0] == 0) {
                                        break;
                                    }
                                    v129 = hb.c[0].getBytes(v106);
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
                                    v129 = hb.a(v129);
                                    if (hb.f == 0) {
                                        break;
                                    }
                                    v129 = hb.f.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(40599, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x620068002F0061);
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
                v30 = sub_46EF4360ED20(a1, 40599, v58);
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

    // native EA: 0x46ef39b650f0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef39b651c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = hb.a(v67);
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

    // native EA: 0x46ef39b65d00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hb.class == 0) {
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
        if (hb.class == 0) {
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
        if (((int)(NativeSupport.raw(40596, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 40596, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(40597, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 40597, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(40598, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 40598, v82);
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
            super.<init>(v89, hb.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef39b66eb0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4614;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hb.o == 0) {
            // goto LABEL_206;
        }
        v158 = hb.o.get(v9);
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
        if (hb.n == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hb.n.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hb.n, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hb.n, v40, 2);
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
        if (hb.p == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hb.p.get(v158);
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
            if (((int)(NativeSupport.raw(40602, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 40602, v119);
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
            if (((int)(NativeSupport.raw(40604, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 40604, v125);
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
                        if (((int)(NativeSupport.raw(40613, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x620068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 40613, v155);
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
            if (hb.class == 0) {
                // goto LABEL_185;
            }
            if (hb.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hb.p == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hb.class, hb.p);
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
        if (hb.o == 0) {
            // goto LABEL_206;
        }
        v158 = hb.o.putIfAbsent(v9);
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

    // native EA: 0x46ef39b69190  ((IJIIJ)I)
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

    // native EA: 0x46ef39b69260  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hb.b(v73);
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

    // native EA: 0x46ef39b69e60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hb.class == 0) {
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
        if (((int)(NativeSupport.raw(40608, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 40608, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(40610, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 40610, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(40611, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 40611, v86);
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

    // native EA: 0x46ef39b6b0d0  ((JJ)I)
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
        if (hb.class == 0) {
            // goto LABEL_138;
        }
        if (hb.s == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hb.s == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hb.s.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hb.s[0] != 0) {
            // goto LABEL_7;
        }
        if (hb.class == 0) {
            // goto LABEL_138;
        }
        if (hb.q == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hb.q == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hb.q.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hb.q[0] != 0) && ((hb.q[0] instanceof String) != 0)) {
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
                    v62 = ((-59) + ((v5 >> 35) & 0x7F)) + ((((-59) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hb.q[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hb.q[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hb.q[0].toCharArray();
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
                        if (hb.class == 0) {
                            break;
                        }
                        if (hb.s == 0) {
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
                        if (hb.s == 0) {
                            // goto LABEL_135;
                        }
                        hb.s[(int)v6] = v50;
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

    // native EA: 0x46ef39b6bf90  (()V)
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
            long v103;
            long v105;
            long v107;
            long v109;
            long v111;
            long v113;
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
            long v364;
            long v366;
            long v368;
            long v370;
            long v372;
            long v374;
            long v376;
            long v378;
            long v380;
            long v382;
            long v384;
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
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;
            long v458;
            long v459;
            long v460;
            long v461;
            long v462;
            long v463;
            long v464;
            long v465;
            long v466;
            long v467;
            long v468;
            long v469;
            long v470;
            long v471;
            Object[] v591 = new Object[3];
            Object[] v594 = new Object[3];
            Object[] v597 = new Object[3];
            Object[] v599 = new Object[4];
            Object[] v601 = new Object[4];
            Object[] v603 = new Object[5];
            Object[] v606 = new Object[5];
            Object[] v609 = new Object[5];
            Object[] v612 = new Object[5];
            Object[] v615 = new Object[5];
            Object[] v618 = new Object[5];
            Object[] v620 = new Object[6];
            Object[] v623 = new Object[8];
            Object[] v626 = new Object[8];
            Object[] v659 = new Object[8];
            Object[] v662 = new Object[8];
            Object[] v665 = new Object[8];
            Object[] v678 = new Object[8];
            Object[] v711 = new Object[8];
            Object[] v714 = new Object[8];
            Object[] v717 = new Object[8];
            Object[] v720 = new Object[4];
            Object[] v721 = new Object[4];
            Object[] v722 = new Object[4];
            Object[] v723 = new Object[6];
            Object[] v725 = new Object[6];
            Object[] v726 = new Object[6];
            Object[] v727 = new Object[6];
            Object[] v728 = new Object[6];
            Object[] v729 = new Object[6];
            Object[] v730 = new Object[6];
            Object[] v731 = new Object[6];
            Object[] v732 = new Object[6];
            Object[] v733 = new Object[6];
            Object[] v734 = new Object[6];
            Object[] v735 = new Object[6];
            Object[] v736 = new Object[6];
            Object[] v737 = new Object[6];
            Object[] v738 = new Object[6];
            Object[] v739 = new Object[6];
            Object[] v740 = new Object[6];
            Object[] v741 = new Object[6];
            Object[] v742 = new Object[6];
            Object[] v743 = new Object[6];
            Object[] v744 = new Object[6];
            Object[] v745 = new Object[6];
            Object[] v746 = new Object[6];
            Object[] v747 = new Object[6];
            Object[] v748 = new Object[11];

        if (((int)(NativeSupport.raw(40614, v471))) != 0) {
            if (hb.q != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x6100730075006F);
            v471 = v38.intern();
            v40 = NewGlobalRef(v471);
            v471 = sub_46EF4360ED20(env, 40614, v40);
            if (hb.q != 0) {
                // label LABEL_7:
                hb.q[0] = v471;
                if (((int)(NativeSupport.raw(40615, v470))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x2E004000070010);
                    v470 = v42.intern();
                    v44 = NewGlobalRef(v470);
                    v470 = sub_46EF4360ED20(env, 40615, v44);
                }
                hb.q[1] = v470;
                if (((int)(NativeSupport.raw(40616, v469))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x110039000D0040);
                    v469 = v45.intern();
                    v47 = NewGlobalRef(v469);
                    v469 = sub_46EF4360ED20(env, 40616, v47);
                }
                hb.q[2] = v469;
                hb.q[3] = Void.TYPE;
                if (((int)(NativeSupport.raw(40617, v468))) != 0) {
                    if (hb.s != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v468 = v48.intern();
                    v50 = NewGlobalRef(v468);
                    v468 = sub_46EF4360ED20(env, 40617, v50);
                    if (hb.s != 0) {
                        // label LABEL_23:
                        hb.s[3] = v468;
                        if (((int)(NativeSupport.raw(40618, v467))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x500053000F0009);
                            v467 = v51.intern();
                            v53 = NewGlobalRef(v467);
                            v467 = sub_46EF4360ED20(env, 40618, v53);
                        }
                        hb.q[4] = v467;
                        hb.q[5] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(40619, v466))) != 0) {
                            if (hb.s != 0) {
                                // goto LABEL_36;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v466 = v54.intern();
                            v56 = NewGlobalRef(v466);
                            v466 = sub_46EF4360ED20(env, 40619, v56);
                            if (hb.s != 0) {
                                // label LABEL_36:
                                hb.s[5] = v466;
                                if (((int)(NativeSupport.raw(40620, v465))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x62007800550057);
                                    v465 = v57.intern();
                                    v59 = NewGlobalRef(v465);
                                    v465 = sub_46EF4360ED20(env, 40620, v59);
                                }
                                hb.q[6] = v465;
                                hb.q[7] = Double.TYPE;
                                if (((int)(NativeSupport.raw(40621, v464))) != 0) {
                                    if (hb.s != 0) {
                                        // label LABEL_49:
                                        hb.s[7] = v464;
                                        if (((int)(NativeSupport.raw(40622, v463))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v63 = NativeSupport.newString(&0x12004A002B0004);
                                            v463 = v63.intern();
                                            v65 = NewGlobalRef(v463);
                                            v463 = sub_46EF4360ED20(env, 40622, v65);
                                        }
                                        hb.q[8] = v463;
                                        if (((int)(NativeSupport.raw(40623, v462))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x3000E00000060);
                                            v462 = v66.intern();
                                            v68 = NewGlobalRef(v462);
                                            v462 = sub_46EF4360ED20(env, 40623, v68);
                                        }
                                        hb.q[9] = v462;
                                        if (((int)(NativeSupport.raw(40624, v461))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x49003B00080064);
                                            v461 = v69.intern();
                                            v71 = NewGlobalRef(v461);
                                            v461 = sub_46EF4360ED20(env, 40624, v71);
                                        }
                                        hb.q[10] = v461;
                                        if (((int)(NativeSupport.raw(40625, v460))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x2C0014000F0045);
                                            v460 = v72.intern();
                                            v74 = NewGlobalRef(v460);
                                            v460 = sub_46EF4360ED20(env, 40625, v74);
                                        }
                                        hb.q[11] = v460;
                                        if (((int)(NativeSupport.raw(40626, v459))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v459 = v76.intern();
                                            v78 = NewGlobalRef(v459);
                                            v459 = sub_46EF4360ED20(env, 40626, v78);
                                        }
                                        hb.q[12] = v459;
                                        if (((int)(NativeSupport.raw(40627, v458))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x21002A001D002C);
                                            v458 = v80.intern();
                                            v82 = NewGlobalRef(v458);
                                            v458 = sub_46EF4360ED20(env, 40627, v82);
                                        }
                                        hb.q[13] = v458;
                                        if (((int)(NativeSupport.raw(40628, v457))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x280041006F003F);
                                            v457 = v84.intern();
                                            v86 = NewGlobalRef(v457);
                                            v457 = sub_46EF4360ED20(env, 40628, v86);
                                        }
                                        hb.q[14] = v457;
                                        if (((int)(NativeSupport.raw(40629, v456))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0xE004F00180006);
                                            v456 = v88.intern();
                                            v90 = NewGlobalRef(v456);
                                            v456 = sub_46EF4360ED20(env, 40629, v90);
                                        }
                                        hb.q[15] = v456;
                                        if (((int)(NativeSupport.raw(40630, v455))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x3A0011004A006C);
                                            v455 = v92.intern();
                                            v94 = NewGlobalRef(v455);
                                            v455 = sub_46EF4360ED20(env, 40630, v94);
                                        }
                                        hb.q[16] = v455;
                                        hb.q[17] = Integer.TYPE;
                                        if (((int)(NativeSupport.raw(40631, v454))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v454 = v103.intern();
                                            v105 = NewGlobalRef(v454);
                                            v454 = sub_46EF4360ED20(env, 40631, v105);
                                        }
                                        if (hb.s != 0) {
                                            hb.s[17] = v454;
                                            if (((int)(NativeSupport.raw(40633, v453))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x310017002D0046);
                                                v453 = v107.intern();
                                                v109 = NewGlobalRef(v453);
                                                v453 = sub_46EF4360ED20(env, 40633, v109);
                                            }
                                            hb.q[18] = v453;
                                            if (((int)(NativeSupport.raw(40634, v452))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x740011003D0057);
                                                v452 = v111.intern();
                                                v113 = NewGlobalRef(v452);
                                                v452 = sub_46EF4360ED20(env, 40634, v113);
                                            }
                                            hb.q[19] = v452;
                                            hb.q[20] = Float.TYPE;
                                            if (((int)(NativeSupport.raw(40636, v451))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v122 = NativeSupport.newString(stack);
                                                v451 = v122.intern();
                                                v124 = NewGlobalRef(v451);
                                                v451 = sub_46EF4360ED20(env, 40636, v124);
                                            }
                                            if (hb.s != 0) {
                                                hb.s[20] = v451;
                                                if (((int)(NativeSupport.raw(40638, v450))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(stack);
                                                    v450 = v126.intern();
                                                    v128 = NewGlobalRef(v450);
                                                    v450 = sub_46EF4360ED20(env, 40638, v128);
                                                }
                                                hb.q[21] = v450;
                                                if (((int)(NativeSupport.raw(40639, v449))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(&0x4D000A00330006);
                                                    v449 = v130.intern();
                                                    v132 = NewGlobalRef(v449);
                                                    v449 = sub_46EF4360ED20(env, 40639, v132);
                                                }
                                                hb.q[22] = v449;
                                                if (((int)(NativeSupport.raw(40640, v448))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v134 = NativeSupport.newString(&0x700660063001A);
                                                    v448 = v134.intern();
                                                    v136 = NewGlobalRef(v448);
                                                    v448 = sub_46EF4360ED20(env, 40640, v136);
                                                }
                                                hb.q[23] = v448;
                                                if (((int)(NativeSupport.raw(40641, v447))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(&0x1A000E0052003E);
                                                    v447 = v138.intern();
                                                    v140 = NewGlobalRef(v447);
                                                    v447 = sub_46EF4360ED20(env, 40641, v140);
                                                }
                                                hb.q[24] = v447;
                                                if (((int)(NativeSupport.raw(40642, v446))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v142 = NativeSupport.newString(&0x4F0064006A0017);
                                                    v446 = v142.intern();
                                                    v144 = NewGlobalRef(v446);
                                                    v446 = sub_46EF4360ED20(env, 40642, v144);
                                                }
                                                hb.q[25] = v446;
                                                if (((int)(NativeSupport.raw(40643, v445))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(&0x5600120062001E);
                                                    v445 = v146.intern();
                                                    v148 = NewGlobalRef(v445);
                                                    v445 = sub_46EF4360ED20(env, 40643, v148);
                                                }
                                                hb.q[26] = v445;
                                                if (((int)(NativeSupport.raw(40644, v444))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v150 = NativeSupport.newString(&0x42003E004A0068);
                                                    v444 = v150.intern();
                                                    v152 = NewGlobalRef(v444);
                                                    v444 = sub_46EF4360ED20(env, 40644, v152);
                                                }
                                                hb.q[27] = v444;
                                                if (((int)(NativeSupport.raw(40645, v443))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v154 = NativeSupport.newString(&0x3B0026004B0048);
                                                    v443 = v154.intern();
                                                    v156 = NewGlobalRef(v443);
                                                    v443 = sub_46EF4360ED20(env, 40645, v156);
                                                }
                                                hb.q[28] = v443;
                                                if (((int)(NativeSupport.raw(40646, v442))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(&0x400340056006E);
                                                    v442 = v158.intern();
                                                    v160 = NewGlobalRef(v442);
                                                    v442 = sub_46EF4360ED20(env, 40646, v160);
                                                }
                                                hb.q[29] = v442;
                                                if (((int)(NativeSupport.raw(40647, v441))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v162 = NativeSupport.newString(stack);
                                                    v441 = v162.intern();
                                                    v164 = NewGlobalRef(v441);
                                                    v441 = sub_46EF4360ED20(env, 40647, v164);
                                                }
                                                hb.q[30] = v441;
                                                if (((int)(NativeSupport.raw(40648, v440))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v166 = NativeSupport.newString(&0x450007001C007C);
                                                    v440 = v166.intern();
                                                    v168 = NewGlobalRef(v440);
                                                    v440 = sub_46EF4360ED20(env, 40648, v168);
                                                }
                                                hb.q[31] = v440;
                                                if (((int)(NativeSupport.raw(40649, v439))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v170 = NativeSupport.newString(&0x5B007B00410069);
                                                    v439 = v170.intern();
                                                    v172 = NewGlobalRef(v439);
                                                    v439 = sub_46EF4360ED20(env, 40649, v172);
                                                }
                                                hb.q[32] = v439;
                                                if (((int)(NativeSupport.raw(40650, v438))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v174 = NativeSupport.newString(stack);
                                                    v438 = v174.intern();
                                                    v176 = NewGlobalRef(v438);
                                                    v438 = sub_46EF4360ED20(env, 40650, v176);
                                                }
                                                hb.q[33] = v438;
                                                if (((int)(NativeSupport.raw(40651, v437))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v178 = NativeSupport.newString(&0xB004B006F0052);
                                                    v437 = v178.intern();
                                                    v180 = NewGlobalRef(v437);
                                                    v437 = sub_46EF4360ED20(env, 40651, v180);
                                                }
                                                hb.q[34] = v437;
                                                if (((int)(NativeSupport.raw(40653, v436))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v182 = NativeSupport.newString(&6750228);
                                                    v436 = v182.intern();
                                                    v184 = NewGlobalRef(v436);
                                                    v436 = sub_46EF4360ED20(env, 40653, v184);
                                                }
                                                hb.q[35] = v436;
                                                if (((int)(NativeSupport.raw(40655, v435))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v186 = NativeSupport.newString(&0x2A006A007F001D);
                                                    v435 = v186.intern();
                                                    v188 = NewGlobalRef(v435);
                                                    v435 = sub_46EF4360ED20(env, 40655, v188);
                                                }
                                                hb.q[36] = v435;
                                                if (((int)(NativeSupport.raw(40656, v434))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v190 = NativeSupport.newString(&0x41000600600001);
                                                    v434 = v190.intern();
                                                    v192 = NewGlobalRef(v434);
                                                    v434 = sub_46EF4360ED20(env, 40656, v192);
                                                }
                                                hb.q[37] = v434;
                                                if (((int)(NativeSupport.raw(40658, v433))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v194 = NativeSupport.newString(&0xA007C00550070);
                                                    v433 = v194.intern();
                                                    v196 = NewGlobalRef(v433);
                                                    v433 = sub_46EF4360ED20(env, 40658, v196);
                                                }
                                                hb.q[38] = v433;
                                                if (((int)(NativeSupport.raw(40659, v432))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v198 = NativeSupport.newString(stack);
                                                    v432 = v198.intern();
                                                    v200 = NewGlobalRef(v432);
                                                    v432 = sub_46EF4360ED20(env, 40659, v200);
                                                }
                                                hb.q[39] = v432;
                                                if (((int)(NativeSupport.raw(40662, v431))) != 0) {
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
                                                    v431 = v202.intern();
                                                    v204 = NewGlobalRef(v431);
                                                    v431 = sub_46EF4360ED20(env, 40662, v204);
                                                }
                                                hb.q[40] = v431;
                                                if (((int)(NativeSupport.raw(40664, v430))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v206 = NativeSupport.newString(stack);
                                                    v430 = v206.intern();
                                                    v208 = NewGlobalRef(v430);
                                                    v430 = sub_46EF4360ED20(env, 40664, v208);
                                                }
                                                hb.q[41] = v430;
                                                if (((int)(NativeSupport.raw(40665, v429))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v210 = NativeSupport.newString(stack);
                                                    v429 = v210.intern();
                                                    v212 = NewGlobalRef(v429);
                                                    v429 = sub_46EF4360ED20(env, 40665, v212);
                                                }
                                                hb.q[42] = v429;
                                                if (((int)(NativeSupport.raw(40666, v428))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v214 = NativeSupport.newString(stack);
                                                    v428 = v214.intern();
                                                    v216 = NewGlobalRef(v428);
                                                    v428 = sub_46EF4360ED20(env, 40666, v216);
                                                }
                                                hb.q[43] = v428;
                                                if (((int)(NativeSupport.raw(40670, v427))) != 0) {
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
                                                    v218 = NativeSupport.newString(stack);
                                                    v427 = v218.intern();
                                                    v220 = NewGlobalRef(v427);
                                                    v427 = sub_46EF4360ED20(env, 40670, v220);
                                                }
                                                hb.q[44] = v427;
                                                if (((int)(NativeSupport.raw(40671, v426))) != 0) {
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
                                                    v426 = v222.intern();
                                                    v224 = NewGlobalRef(v426);
                                                    v426 = sub_46EF4360ED20(env, 40671, v224);
                                                }
                                                hb.q[45] = v426;
                                                if (((int)(NativeSupport.raw(40673, v425))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v226 = NativeSupport.newString(stack);
                                                    v425 = v226.intern();
                                                    v228 = NewGlobalRef(v425);
                                                    v425 = sub_46EF4360ED20(env, 40673, v228);
                                                }
                                                hb.q[46] = v425;
                                                if (((int)(NativeSupport.raw(40674, v424))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v230 = NativeSupport.newString(stack);
                                                    v424 = v230.intern();
                                                    v232 = NewGlobalRef(v424);
                                                    v424 = sub_46EF4360ED20(env, 40674, v232);
                                                }
                                                hb.q[47] = v424;
                                                if (((int)(NativeSupport.raw(40675, v423))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v234 = NativeSupport.newString(stack);
                                                    v423 = v234.intern();
                                                    v236 = NewGlobalRef(v423);
                                                    v423 = sub_46EF4360ED20(env, 40675, v236);
                                                }
                                                hb.q[48] = v423;
                                                if (((int)(NativeSupport.raw(40677, v422))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v238 = NativeSupport.newString(stack);
                                                    v422 = v238.intern();
                                                    v240 = NewGlobalRef(v422);
                                                    v422 = sub_46EF4360ED20(env, 40677, v240);
                                                }
                                                hb.q[49] = v422;
                                                if (((int)(NativeSupport.raw(40679, v421))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v242 = NativeSupport.newString(stack);
                                                    v421 = v242.intern();
                                                    v244 = NewGlobalRef(v421);
                                                    v421 = sub_46EF4360ED20(env, 40679, v244);
                                                }
                                                hb.q[50] = v421;
                                                if (((int)(NativeSupport.raw(40680, v420))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v246 = NativeSupport.newString(stack);
                                                    v420 = v246.intern();
                                                    v248 = NewGlobalRef(v420);
                                                    v420 = sub_46EF4360ED20(env, 40680, v248);
                                                }
                                                hb.q[51] = v420;
                                                if (((int)(NativeSupport.raw(40681, v419))) != 0) {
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
                                                    v250 = NativeSupport.newString(&0x31006400330009);
                                                    v419 = v250.intern();
                                                    v252 = NewGlobalRef(v419);
                                                    v419 = sub_46EF4360ED20(env, 40681, v252);
                                                }
                                                hb.q[52] = v419;
                                                if (((int)(NativeSupport.raw(40687, v418))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v254 = NativeSupport.newString(stack);
                                                    v418 = v254.intern();
                                                    v256 = NewGlobalRef(v418);
                                                    v418 = sub_46EF4360ED20(env, 40687, v256);
                                                }
                                                hb.q[53] = v418;
                                                if (((int)(NativeSupport.raw(40688, v417))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v258 = NativeSupport.newString(stack);
                                                    v417 = v258.intern();
                                                    v260 = NewGlobalRef(v417);
                                                    v417 = sub_46EF4360ED20(env, 40688, v260);
                                                }
                                                hb.q[54] = v417;
                                                if (((int)(NativeSupport.raw(40690, v416))) != 0) {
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
                                                    v262 = NativeSupport.newString(&0x7E00010054007F);
                                                    v416 = v262.intern();
                                                    v264 = NewGlobalRef(v416);
                                                    v416 = sub_46EF4360ED20(env, 40690, v264);
                                                }
                                                hb.q[55] = v416;
                                                if (((int)(NativeSupport.raw(40692, v415))) != 0) {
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
                                                    v266 = NativeSupport.newString(&0x2D007F00600019);
                                                    v415 = v266.intern();
                                                    v268 = NewGlobalRef(v415);
                                                    v415 = sub_46EF4360ED20(env, 40692, v268);
                                                }
                                                hb.q[56] = v415;
                                                if (((int)(NativeSupport.raw(40695, v414))) != 0) {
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
                                                    v270 = NativeSupport.newString(stack);
                                                    v414 = v270.intern();
                                                    v272 = NewGlobalRef(v414);
                                                    v414 = sub_46EF4360ED20(env, 40695, v272);
                                                }
                                                hb.q[57] = v414;
                                                if (((int)(NativeSupport.raw(40697, v413))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v274 = NativeSupport.newString(stack);
                                                    v413 = v274.intern();
                                                    v276 = NewGlobalRef(v413);
                                                    v413 = sub_46EF4360ED20(env, 40697, v276);
                                                }
                                                hb.q[58] = v413;
                                                if (((int)(NativeSupport.raw(40698, v412))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v278 = NativeSupport.newString(stack);
                                                    v412 = v278.intern();
                                                    v280 = NewGlobalRef(v412);
                                                    v412 = sub_46EF4360ED20(env, 40698, v280);
                                                }
                                                hb.q[59] = v412;
                                                if (((int)(NativeSupport.raw(40699, v411))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v282 = NativeSupport.newString(stack);
                                                    v411 = v282.intern();
                                                    v284 = NewGlobalRef(v411);
                                                    v411 = sub_46EF4360ED20(env, 40699, v284);
                                                }
                                                hb.q[60] = v411;
                                                if (((int)(NativeSupport.raw(40702, v410))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v286 = NativeSupport.newString(stack);
                                                    v410 = v286.intern();
                                                    v288 = NewGlobalRef(v410);
                                                    v410 = sub_46EF4360ED20(env, 40702, v288);
                                                }
                                                hb.q[61] = v410;
                                                if (((int)(NativeSupport.raw(40703, v409))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v290 = NativeSupport.newString(stack);
                                                    v409 = v290.intern();
                                                    v292 = NewGlobalRef(v409);
                                                    v409 = sub_46EF4360ED20(env, 40703, v292);
                                                }
                                                hb.q[62] = v409;
                                                if (((int)(NativeSupport.raw(40704, v408))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v294 = NativeSupport.newString(stack);
                                                    v408 = v294.intern();
                                                    v296 = NewGlobalRef(v408);
                                                    v408 = sub_46EF4360ED20(env, 40704, v296);
                                                }
                                                hb.q[63] = v408;
                                                if (((int)(NativeSupport.raw(40706, v407))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v298 = NativeSupport.newString(stack);
                                                    v407 = v298.intern();
                                                    v300 = NewGlobalRef(v407);
                                                    v407 = sub_46EF4360ED20(env, 40706, v300);
                                                }
                                                hb.q[64] = v407;
                                                if (((int)(NativeSupport.raw(40707, v406))) != 0) {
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
                                                    v302 = NativeSupport.newString(&0x56002800740037);
                                                    v406 = v302.intern();
                                                    v304 = NewGlobalRef(v406);
                                                    v406 = sub_46EF4360ED20(env, 40707, v304);
                                                }
                                                hb.q[65] = v406;
                                                if (((int)(NativeSupport.raw(40711, v405))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v306 = NativeSupport.newString(stack);
                                                    v405 = v306.intern();
                                                    v308 = NewGlobalRef(v405);
                                                    v405 = sub_46EF4360ED20(env, 40711, v308);
                                                }
                                                hb.q[66] = v405;
                                                if (((int)(NativeSupport.raw(40713, v404))) != 0) {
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
                                                    v310 = NativeSupport.newString(stack);
                                                    v404 = v310.intern();
                                                    v312 = NewGlobalRef(v404);
                                                    v404 = sub_46EF4360ED20(env, 40713, v312);
                                                }
                                                hb.q[67] = v404;
                                                if (((int)(NativeSupport.raw(40735, v403))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v314 = NativeSupport.newString(stack);
                                                    v403 = v314.intern();
                                                    v316 = NewGlobalRef(v403);
                                                    v403 = sub_46EF4360ED20(env, 40735, v316);
                                                }
                                                hb.q[68] = v403;
                                                if (((int)(NativeSupport.raw(40738, v402))) != 0) {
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
                                                    v318 = NativeSupport.newString(stack);
                                                    v402 = v318.intern();
                                                    v320 = NewGlobalRef(v402);
                                                    v402 = sub_46EF4360ED20(env, 40738, v320);
                                                }
                                                hb.q[69] = v402;
                                                if (((int)(NativeSupport.raw(40739, v401))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v322 = NativeSupport.newString(stack);
                                                    v401 = v322.intern();
                                                    v324 = NewGlobalRef(v401);
                                                    v401 = sub_46EF4360ED20(env, 40739, v324);
                                                }
                                                hb.q[70] = v401;
                                                if (((int)(NativeSupport.raw(40740, v400))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v326 = NativeSupport.newString(stack);
                                                    v400 = v326.intern();
                                                    v328 = NewGlobalRef(v400);
                                                    v400 = sub_46EF4360ED20(env, 40740, v328);
                                                }
                                                hb.q[71] = v400;
                                                if (((int)(NativeSupport.raw(40743, v399))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v330 = NativeSupport.newString(stack);
                                                    v399 = v330.intern();
                                                    v332 = NewGlobalRef(v399);
                                                    v399 = sub_46EF4360ED20(env, 40743, v332);
                                                }
                                                hb.q[72] = v399;
                                                if (((int)(NativeSupport.raw(40745, v398))) != 0) {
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
                                                    v334 = NativeSupport.newString(stack);
                                                    v398 = v334.intern();
                                                    v336 = NewGlobalRef(v398);
                                                    v398 = sub_46EF4360ED20(env, 40745, v336);
                                                }
                                                hb.q[73] = v398;
                                                if (((int)(NativeSupport.raw(40746, v397))) != 0) {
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
                                                    v338 = NativeSupport.newString(&0x3D001D0064007B);
                                                    v397 = v338.intern();
                                                    v340 = NewGlobalRef(v397);
                                                    v397 = sub_46EF4360ED20(env, 40746, v340);
                                                }
                                                hb.q[74] = v397;
                                                if (((int)(NativeSupport.raw(40750, v396))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v342 = NativeSupport.newString(stack);
                                                    v396 = v342.intern();
                                                    v344 = NewGlobalRef(v396);
                                                    v396 = sub_46EF4360ED20(env, 40750, v344);
                                                }
                                                hb.q[75] = v396;
                                                if (((int)(NativeSupport.raw(40751, v395))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v346 = NativeSupport.newString(stack);
                                                    v395 = v346.intern();
                                                    v348 = NewGlobalRef(v395);
                                                    v395 = sub_46EF4360ED20(env, 40751, v348);
                                                }
                                                hb.q[76] = v395;
                                                if (((int)(NativeSupport.raw(40752, v394))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v350 = NativeSupport.newString(stack);
                                                    v394 = v350.intern();
                                                    v352 = NewGlobalRef(v394);
                                                    v394 = sub_46EF4360ED20(env, 40752, v352);
                                                }
                                                hb.q[77] = v394;
                                                if (((int)(NativeSupport.raw(40753, v393))) != 0) {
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
                                                    v354 = NativeSupport.newString(&0x1E006B00020046);
                                                    v393 = v354.intern();
                                                    v356 = NewGlobalRef(v393);
                                                    v393 = sub_46EF4360ED20(env, 40753, v356);
                                                }
                                                hb.q[78] = v393;
                                                if (((int)(NativeSupport.raw(40756, v392))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v358 = NativeSupport.newString(stack);
                                                    v392 = v358.intern();
                                                    v360 = NewGlobalRef(v392);
                                                    v392 = sub_46EF4360ED20(env, 40756, v360);
                                                }
                                                hb.q[79] = v392;
                                                if (((int)(NativeSupport.raw(40759, v391))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v362 = NativeSupport.newString(stack);
                                                    v391 = v362.intern();
                                                    v364 = NewGlobalRef(v391);
                                                    v391 = sub_46EF4360ED20(env, 40759, v364);
                                                }
                                                hb.q[80] = v391;
                                                if (((int)(NativeSupport.raw(40760, v390))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v366 = NativeSupport.newString(stack);
                                                    v390 = v366.intern();
                                                    v368 = NewGlobalRef(v390);
                                                    v390 = sub_46EF4360ED20(env, 40760, v368);
                                                }
                                                hb.q[81] = v390;
                                                if (((int)(NativeSupport.raw(40761, v389))) != 0) {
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
                                                    v370 = NativeSupport.newString(&0x49003E0035006E);
                                                    v389 = v370.intern();
                                                    v372 = NewGlobalRef(v389);
                                                    v389 = sub_46EF4360ED20(env, 40761, v372);
                                                }
                                                hb.q[82] = v389;
                                                if (((int)(NativeSupport.raw(40763, v388))) != 0) {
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
                                                    v374 = NativeSupport.newString(stack);
                                                    v388 = v374.intern();
                                                    v376 = NewGlobalRef(v388);
                                                    v388 = sub_46EF4360ED20(env, 40763, v376);
                                                }
                                                hb.q[83] = v388;
                                                if (((int)(NativeSupport.raw(40764, v387))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v378 = NativeSupport.newString(stack);
                                                    v387 = v378.intern();
                                                    v380 = NewGlobalRef(v387);
                                                    v387 = sub_46EF4360ED20(env, 40764, v380);
                                                }
                                                hb.q[84] = v387;
                                                if (((int)(NativeSupport.raw(40766, v386))) != 0) {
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
                                                    v382 = NativeSupport.newString(stack);
                                                    v386 = v382.intern();
                                                    v384 = NewGlobalRef(v386);
                                                    v386 = sub_46EF4360ED20(env, 40766, v384);
                                                }
                                                hb.q[85] = v386;
                                                return;
                                            }
        }
                                        // label LABEL_200:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(stack);
                                    v464 = v60.intern();
                                    v62 = NewGlobalRef(v464);
                                    v464 = sub_46EF4360ED20(env, 40621, v62);
                                    if (hb.s != 0) {
                                        // goto LABEL_49;
                                    }
                                }
                                // goto LABEL_200;
                            }
                        }
                        // goto LABEL_200;
                    }
                }
                // goto LABEL_200;
            }
        }
        // goto LABEL_200;
    }

    // native EA: 0x46ef39b74c60  ((JJ)Ljava/lang/Class;)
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

        v53 = hb.a(arg0);
        v54 = v53;
        if (hb.q == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hb.q.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hb.q[0] == 0) || (v15 = hb.q[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hb.q[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hb.class == 0) {
            // goto LABEL_41;
        }
        if (hb.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hb.s == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hb.class, hb.s);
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
        if (hb.class == 0) {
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
        if (hb.class == 0) {
            // goto LABEL_41;
        }
        if (hb.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hb.class, hb.q);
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

    // native EA: 0x46ef39b75440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39b758c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hb.class == 0) {
            // goto LABEL_4;
        }
        if (hb.a == 0) {
            // goto LABEL_4;
        }
        v30 = hb.a(arg0);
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
                if (hb.class == 0) {
                    // goto LABEL_4;
                }
                if (hb.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hb.b(v30);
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

    // native EA: 0x46ef39b75ca0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hb.class == 0) {
            // goto LABEL_4;
        }
        if (hb.a == 0) {
            // goto LABEL_4;
        }
        v150 = hb.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hb.q == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hb.q == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hb.q.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hb.q[0] != 0) {
            v16 = hb.q[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hb.s == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hb.s == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hb.s.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hb.s[0] != 0) {
                        v150 = hb.s[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hb.s[0] != 0) {
                            v150 = hb.s[0].substring(v151);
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
                            if (hb.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hb.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hb.b(v150);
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
                            if (hb.s[0] != 0) {
                                v150 = hb.s[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hb.s[0] != 0) {
                                    v150 = hb.s[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hb.s[0] != 0) {
                                        v150 = hb.s[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hb.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hb.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hb.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hb.q == 0) {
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
                                                if (hb.q == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hb.q[(int)v151] = v124;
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
                                                        if (hb.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hb.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hb.b(v150);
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
                                            if (hb.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hb.s[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(40632, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 40632, v94);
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
                                                if (((int)(NativeSupport.raw(40635, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 40635, v148);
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
                                            if (hb.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hb.s[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hb.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hb.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hb.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hb.b(&0x5686108A2D365);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hb.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hb.class == 0) {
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
        v108 = hb.q[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hb.q[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hb.q[0].getKey();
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

    // native EA: 0x46ef39b77c80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39b78400  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hb.class == 0) {
            // goto LABEL_4;
        }
        if (hb.a == 0) {
            // goto LABEL_4;
        }
        v37 = hb.a(arg0);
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
                if (hb.class == 0) {
                    // goto LABEL_4;
                }
                if (hb.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hb.b(v37);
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

    // native EA: 0x46ef39b78860  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hb.class == 0) {
            // goto LABEL_4;
        }
        if (hb.a == 0) {
            // goto LABEL_4;
        }
        v315 = hb.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hb.q == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hb.q == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hb.q.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hb.q[0] == 0) || (v16 = hb.q[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hb.q[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hb.q[0] != 0) {
                v315 = hb.q[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.s.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
        if (hb.class == 0) {
            // goto LABEL_4;
        }
        if (hb.b == 0) {
            // goto LABEL_4;
        }
        v315 = hb.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
                if (hb.class == 0) {
                    // goto LABEL_4;
                }
                if (hb.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hb.b(v315);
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
        if (hb.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hb.a == 0) {
                // goto LABEL_4;
            }
            v315 = hb.a(&AbstractMap.SimpleImmutableEntry.s[0]);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(40637, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 40637, v105);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hb.b(&0x5686108A2D365);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.s[0].getInterfaces();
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
                            if (hb.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hb.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hb.b(v315);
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
                        if (hb.q == 0) {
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
                        if (hb.q == 0) {
                            // goto LABEL_289;
                        }
                        hb.q[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(40657, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 40657, v172);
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
                        if (((int)(NativeSupport.raw(40660, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 40660, v197);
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
                        if (hb.q[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hb.q[0].getName();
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
                        if (hb.q[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hb.q[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.s[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.s[0][0];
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
                                if (((int)(NativeSupport.raw(40663, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 40663, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.s[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.s[0].toString();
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
                        if (hb.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hb.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hb.b(&0x5686108A2D365);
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
            if (hb.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.q == 0) {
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
        if (Class.q == 0) {
            // goto LABEL_289;
        }
        Class.q[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef39b7bd80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 78)) > 0x17) || (, !(_bittest(&8388613, (int)(v139 - 78))))) {
            if (((int)v139) != 234) {
                if (hb.class == 0) {
                    // goto LABEL_19;
                }
                if (hb.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hb.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hb.class, hb.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hb.q == 0) {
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
                v139 = NativeSupport.raw(a1, hb.class, hb.q);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hb.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hb.class, hb.a, arg4);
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
                                    if (v139 == 82) {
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
        if (hb.class == 0) {
            // goto LABEL_19;
        }
        if (hb.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hb.class, hb.c, arg4);
        v20 = env;
        if (hb.q == 0) {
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
        v139 = NativeSupport.raw(a1, hb.class, hb.q);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hb.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hb.class, hb.a, arg4);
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
                            case 78:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 101:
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
        if (((int)(NativeSupport.raw(40652, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 40652, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(40654, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 40654, v111);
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
        if (((int)(NativeSupport.raw(40661, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 40661, v114);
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

    // native EA: 0x46ef39b7db90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hb.a(arg0);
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

    // native EA: 0x46ef39b7e210  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hb.class == 0) {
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
        if (hb.class == 0) {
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
        if (((int)(NativeSupport.raw(40667, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 40667, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(40668, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 40668, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(40669, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 40669, v79);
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
            super.<init>(v86, hb.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39b7f3c0  (()V)
    // lift confidence: low
    private static void _8e2bbd29be14d8f9b42fa68d6b85819d() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v147;
            int v148;
            int v149;
            long v156;
            int v157;
            long v167;
            long v172;
            long v174;
            long v175;
            long v177;
            long v191;
            long v192;
            long v194;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            int v230;
            int v232;
            long v234;
            int v235;
            long v237;
            int v238;
            long v240;
            int v241;
            long v243;
            int v244;
            int v246;
            int v250;
            long v251;
            int v252;
            long v253;
            int v254;
            long v255;
            int v256;
            long v257;
            int v258;
            long v259;
            int v260;
            long v261;
            int v262;
            long v263;
            int v264;
            long v265;
            int v266;
            int v275;
            long v279;
            long v286;
            long v288;
            long v290;
            long v291;
            long v293;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            int v317;
            int v321;
            long v330;
            long v337;
            long v338;
            long v339;
            long v340;
            long v344;
            long v345;
            long v347;
            long v348;
            long v349;
            long v362;
            int v363;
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
            int v435;
            int v438;
            Object[] v439 = new Object[2];
            Object[] v441 = new Object[2];
            Object[] v443 = new Object[2];
            Object[] v445 = new Object[4];
            Object[] v447 = new Object[4];
            Object[] v448 = new Object[8];
            Object[] v450 = new Object[6];
            Object[] v451 = new Object[97];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v337 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v337 == 0) {
            // goto LABEL_351;
        }
        v337 = v337.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Kz == 0) {
            // goto LABEL_4;
        }
        v337 = odd.Kz(v337);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hb.class == 0) {
            // goto LABEL_4;
        }
        if (hb.b == 0) {
            // goto LABEL_4;
        }
        hb.b = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v337 = 86;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v337 = new Object[(int)v337];
        if (v337 == 0) {
            // goto LABEL_4;
        }
        if (hb.q == 0) {
            // goto LABEL_4;
        }
        hb.q = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v337 = 86;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v337 = new String[(int)v337];
        if (v337 == 0) {
            // goto LABEL_4;
        }
        if (hb.s == 0) {
            // goto LABEL_4;
        }
        hb.s = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hb.a == 0) {
            // goto LABEL_4;
        }
        hb.a();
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
        v339.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v339);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hb.class == 0) {
            // goto LABEL_4;
        }
        if (hb.l == 0) {
            // goto LABEL_4;
        }
        hb.l = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hb.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hb.b ^ 0x266AB71F8037;
        if (((int)(NativeSupport.raw(40672, v373))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v373 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v373);
            v31 = sub_46EF4360ED20(env, 40672, v51);
        }
        v337 = Cipher.getInstance(v31);
        v338 = (int)(((int)(v337 >>> 32)) >>> 32);
        v338 = 2;
        if (((int)(NativeSupport.raw(40676, v372))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v372 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v372);
            v36 = sub_46EF4360ED20(env, 40676, v54);
        }
        v339.m256i_i64[0] = v36;
        v339.m256i_i64[0] = SecretKeyFactory.getInstance(v339);
        v339.m256i_i32[2] = 8;
        v40 = new byte[8];
        v339.m256i_i64[1] = v40;
        if (v40 != 0) {
            v339.m256i_i64[2] = v40;
            v339.m256i_i32[6] = 0;
            v42 = HIBYTE(hb.b);
            v340 = (int)(((int)(v42 >>> 32)) >>> 32);
            v349 = (byte)v42;
            v340 = (byte)v42;
            if ((v339.m256i_i32[6] >= v40.length) || (v339.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v339.m256i_u32[6], 1, v340);
            do {
                v339.m256i_i64[2] = v339.m256i_i64[1];
                v339.m256i_i32[6] = 1;
                v340 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v339.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v339.m256i_i64[1].length;
                if ((v339.m256i_i32[6] >= v58) || (v339.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                if (0 >= 0xFF) {
                    v438 = *v339.m256i_i8;
                    *v339.m256i_i8 = v438;
                } else {
                    v56 = 0 + 1;
                }
                v339.m256i_i32[4] = ++v46;
                v339.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = new DESKeySpec();
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v339.m256i_u64[2]) = *(v339.m256i_u64[1]);
            v339.m256i_i64[1] = v339.m256i_i64[3];
            v339.m256i_i64[2] = v339.m256i_i64[3];
            v339.m256i_i64[3] = v339.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v339.m256i_i64[0] = v339.m256i_i64[0].generateSecret(v339.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v339.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = v65;
            v339.m256i_i32[6] = 8;
            v339.m256i_i64[3] = new byte[8];
            if (v339.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v337 == 0) {
                // goto LABEL_351;
            }
            v337.init(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v337];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v337 = 0;
            if (((int)(NativeSupport.raw(40678, v371))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v371 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v371);
                v74 = sub_46EF4360ED20(env, 40678, v77);
            }
            v337 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v362 = v337;
            while (1) {
                v345 = v56;
                v347 = 0;
                v83 = (-1) + 1;
                v338 = (-1) + 1;
                v84 = (int)(((int)(v338 >>> 32)) >>> 32);
                v339.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v339.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v337 = v74.substring(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338 = -1;
                if (((int)(NativeSupport.raw(40682, v370))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v370 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v370);
                    v87 = sub_46EF4360ED20(env, 40682, v90);
                }
                v339.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v338 = v337.getBytes(v339);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v339.m256i_i64[0] = v338;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v338 = v337.doFinal(v339);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (hb.class == 0) {
                    // goto LABEL_4;
                }
                if (hb.a == 0) {
                    // goto LABEL_4;
                }
                v338 = hb.a(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v338 == 0) {
                    // goto LABEL_351;
                }
                v338 = v338.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v345) < 0xFF) {
                    v104 = v345 + 1;
        }
                v344 = 0;
                v339.m256i_i32[0] = v347;
                v339.m256i_i64[0] = v338;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v347] = v338;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = 16 + v83;
                v338 = __PAIR64__((int)(v337 >>> 32), v362);
                if ((16 + v83) >= ((int)v362)) {
                    break;
                }
                v338 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v337 = v74.charAt(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v344) == 255) {
                } else {
                    v109 = v344 + 1;
                }
                v81 = v347 + 1;
            }
            if (hb.class == 0) {
                // goto LABEL_4;
            }
            if (hb.c == 0) {
                // goto LABEL_4;
            }
            hb.c = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hb.class == 0) {
                // goto LABEL_4;
            }
            if (hb.f == 0) {
                // goto LABEL_4;
            }
            hb.f = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hb.class == 0) {
                // goto LABEL_4;
            }
            if (hb.p == 0) {
                // goto LABEL_4;
            }
            hb.p = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(40683, v369))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v129 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v369 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v369);
                v128 = sub_46EF4360ED20(env, 40683, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v337 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v338 = (int)(((int)(v337 >>> 32)) >>> 32);
            v338 = 2;
            if (((int)(NativeSupport.raw(40685, v368))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v368 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v368);
                v136 = sub_46EF4360ED20(env, 40685, v139);
            }
            v339.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[0] = SecretKeyFactory.getInstance(v339);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v339.m256i_i32[2] = 8;
            v143 = new byte[8];
            v339.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = v143;
            v339.m256i_i32[6] = 0;
            v340 = __PAIR64__((int)(v42 >>> 32), v349);
            if ((v339.m256i_i32[6] >= v143.length) || (v339.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v339.m256i_u32[6], 1, v340);
            do {
                v339.m256i_i64[2] = v339.m256i_i64[1];
                v344 = 1;
                v339.m256i_i32[6] = 1;
                v156 = ((long)(v30 << 8)) >> 56;
                v340 = (int)(((int)(v156 >>> 32)) >>> 32);
                v340 = (byte)v156;
                if (v339.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v157 = v339.m256i_i64[1].length;
                if ((v339.m256i_i32[6] >= v157) || (v339.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                if (v344 >= 0xFF) {
                    v435 = *v339.m256i_i8;
                    *v339.m256i_i8 = v435;
                } else {
                    ++v149;
                }
                v148 = v344 + 1;
                v339.m256i_i32[4] = v344 + 1;
                v339.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = new DESKeySpec();
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v339.m256i_u64[2]) = *(v339.m256i_u64[1]);
            v339.m256i_i64[1] = v339.m256i_i64[3];
            v339.m256i_i64[2] = v339.m256i_i64[3];
            v339.m256i_i64[3] = v339.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v339.m256i_i64[0] = v339.m256i_i64[0].generateSecret(v339.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v167 = new IvParameterSpec();
            v339.m256i_i64[1] = v167;
            if (v167 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = v167;
            v339.m256i_i32[6] = 8;
            v339.m256i_i64[3] = new byte[8];
            if (v339.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v337 == 0) {
                // goto LABEL_351;
            }
            v337.init(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = 46;
            v172 = new long[46];
            if (v172 == 0) {
                // goto LABEL_4;
            }
            v337 = 0;
            if (((int)(NativeSupport.raw(40689, v367))) != 0) {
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
                v175 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v367 = v175.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v177 = NewGlobalRef(v367);
                v174 = sub_46EF4360ED20(env, 40689, v177);
            }
            v337 = sub_46EF4360F510(env, v174);
            v338 = 0;
            v339.m256i_i32[0] = 8;
            // label LABEL_212:
            v348 = v337;
            v344 = 8;
            if (v174 == 0) {
                // goto LABEL_351;
            }
            v337 = v174.substring(v338);
            if (((int)(NativeSupport.raw(40708, v366))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v192 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v366 = v192.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v194 = NewGlobalRef(v366);
                v191 = sub_46EF4360ED20(env, 40708, v194);
            }
            if (v337 != 0) {
                v337 = v337.getBytes(v191);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338 = 0;
                v339.m256i_i64[0] = v337;
                v339.m256i_i32[2] = 0;
                if (v337 != 0) {
                    if ((v339.m256i_i32[2] < v337.length) && (v339.m256i_i32[2] >= 0)) {
                        v198 = GetPrimitiveArrayCritical(v337, 0);
                        v339.m256i_i32[0] = *(v198 + v339.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v337, v198, 2);
                        v339.m256i_i64[0] = ((long)v339.m256i_u32[0]) << 56;
                        v339.m256i_i64[1] = v337;
                        v339.m256i_i32[4] = 1;
                        if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                            v200 = GetPrimitiveArrayCritical(v337, 0);
                            v339.m256i_i32[2] = *(v200 + v339.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v337, v200, 2);
                            v339.m256i_i64[2] = 2;
                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 48;
                            v339.m256i_i64[1] = v337;
                            if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                v202 = GetPrimitiveArrayCritical(v337, 0);
                                v339.m256i_i32[2] = *(v202 + v339.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v337, v202, 2);
                                v339.m256i_i64[2] = 3;
                                v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 40;
                                v339.m256i_i64[1] = v337;
                                if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                    v204 = GetPrimitiveArrayCritical(v337, 0);
                                    v339.m256i_i32[2] = *(v204 + v339.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v337, v204, 2);
                                    v339.m256i_i64[2] = 4;
                                    v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 32;
                                    v339.m256i_i64[1] = v337;
                                    if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                        v206 = GetPrimitiveArrayCritical(v337, 0);
                                        v339.m256i_i32[2] = *(v206 + v339.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v337, v206, 2);
                                        v339.m256i_i64[2] = 5;
                                        v339.m256i_i64[0] = (int)(v339.m256i_i32[2] << 24);
                                        v339.m256i_i64[1] = v337;
                                        if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                            v208 = GetPrimitiveArrayCritical(v337, 0);
                                            v339.m256i_i32[2] = *(v208 + v339.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v337, v208, 2);
                                            v339.m256i_i64[2] = 6;
                                            v339.m256i_i64[0] = v339.m256i_u8[8] << 16;
                                            v339.m256i_i64[1] = v337;
                                            if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                                v210 = GetPrimitiveArrayCritical(v337, 0);
                                                v339.m256i_i32[2] = *(v210 + v339.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v337, v210, 2);
                                                v339.m256i_i64[2] = 7;
                                                v339.m256i_i64[0] = (int)(v339.m256i_i16[4] << 8);
                                                v339.m256i_i64[1] = v337;
                                                if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                                    v212 = GetPrimitiveArrayCritical(v337, 0);
                                                    v339.m256i_i32[2] = *(v212 + v339.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v337, v212, 2);
                                                    v339.m256i_i64[0] = v339.m256i_u8[8];
                                                    v339.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                    v339.m256i_i64[0] = v339.m256i_i64[2];
                                                    v339.m256i_i32[2] = 8;
                                                    v214 = new byte[8];
                                                    v339.m256i_i64[1] = v214;
                                                    if (v214 != 0) {
                                                        v363 = 0 + 1;
                                                        while (1) {
                                                            v349 = v344;
                                                            v348 = v348;
                                                            v339.m256i_i64[2] = v214;
                                                            v339.m256i_i32[6] = 0;
                                                            v340 = (int)(SHIBYTE(v339.m256i_i64[1]));
                                                            if (v339.m256i_i32[6] >= v214.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, v339.m256i_u32[6], 1, v340, String.class);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 1;
                                                            v340 = (int)(SBYTE6(v339.m256i_i64[1]));
                                                            v230 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v230) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 2;
                                                            v340 = (int)(SBYTE5(v339.m256i_i64[1]));
                                                            v232 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v232) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 3;
                                                            v234 = (int)(v339.m256i_i64[1] >>> 32);
                                                            v234 = SBYTE4(v339.m256i_i64[1]);
                                                            v235 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v235) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v234);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 4;
                                                            v237 = v339.m256i_i64[1] >> 24;
                                                            v237 = SBYTE3(v339.m256i_i64[1]);
                                                            v238 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v238) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v237);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 5;
                                                            v240 = v339.m256i_i64[1] >> 16;
                                                            v240 = SBYTE2(v339.m256i_i64[1]);
                                                            v241 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v241) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v240);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 6;
                                                            v243 = v339.m256i_i64[1] >> 8;
                                                            v243 = SBYTE1(v339.m256i_i64[1]);
                                                            v244 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v244) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v243);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 7;
                                                            v340 = (int)(((int)(v339.m256i_i64[1] >>> 32)) >>> 32);
                                                            v340 = (byte)v339.m256i_i64[1];
                                                            v246 = v339.m256i_i64[1].length;
                                                            if ((v339.m256i_i32[6] >= v246) || (v339.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                            v339.m256i_i64[1] = v337;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v339.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v339.m256i_i64[1] = v339.m256i_i64[1].doFinal(v339.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v339.m256i_i32[4] = 0;
                                                            if (v339.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v250 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[4] >= v250) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v251 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[2] = *(v251 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v251, 2);
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u32[2]) << 56;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 1;
                                                            v252 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v252) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v253 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v253, 2);
                                                            v339.m256i_i64[3] = 2;
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 48;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v254 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v254) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v255 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v255, 2);
                                                            v339.m256i_i64[3] = 3;
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 40;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v256 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v256) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v257 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v257, 2);
                                                            v339.m256i_i64[3] = 4;
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 32;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v258 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v258) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v259 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v259, 2);
                                                            v339.m256i_i64[3] = 5;
                                                            v339.m256i_i64[1] = (int)(v339.m256i_i32[4] << 24);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v260 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v260) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v261 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v261, 2);
                                                            v339.m256i_i64[3] = 6;
                                                            v339.m256i_i64[1] = v339.m256i_u8[16] << 16;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v262 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v262) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v263 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v263, 2);
                                                            v339.m256i_i64[3] = 7;
                                                            v339.m256i_i64[1] = (int)(v339.m256i_i16[8] << 8);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v264 = v339.m256i_i64[1].length;
                                                            if ((v339.m256i_i32[6] >= v264) || (v339.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v265 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v265, 2);
                                                            v339.m256i_i64[3] = 255;
                                                            v339.m256i_i64[1] = v339.m256i_u8[16];
                                                            *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                            v339.m256i_i64[0] = v339.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v266 = 0 + 1;
                                                            }
                                                            if (v339.m256i_i32[2] != 0) {
                                                                if (v172 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v338) >= v172.length) || (((int)v338) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v172, (int)v338, 1, v339.m256i_i64[0], Cipher.class);
                                                                v337 = v349;
                                                                v338 = v348;
                                                                if (((int)v349) < ((int)v348)) {
                                                                    if (v266 == 255) {
                                                                    } else {
                                                                        v317 = v266 + 1;
                                                                    }
                                                                    v338 = v349;
                                                                    v321 = v349 + 8;
                                                                    v339.m256i_i32[0] = v349 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(40710, v365))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v286 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v365 = v286.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v288 = NewGlobalRef(v365);
                                                                    v279 = sub_46EF4360ED20(env, 40710, v288);
                                                                }
                                                                v337 = sub_46EF4360F510(env, v279);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v337 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v279) >= v337.length) || (((int)v279) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v172, (int)v279, 1, v339.m256i_i64[0], String.class);
                                                                v337 = v349;
                                                                v338 = v348;
                                                                if (((int)v349) >= ((int)v348)) {
                                                                    hb.n = v172;
                                                                    v330 = new ConcurrentHashMap();
                                                                    if (v330 != 0) {
                                                                        if (v330 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        hb.o = v330;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v266 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v275;
                                                            }
                                                            // label LABEL_303:
                                                            v345 = 0;
                                                            v349 = v348;
                                                            v338 = v349;
                                                            v347 = v349 + 8;
                                                            v339.m256i_i32[0] = v349 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v174 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v337 = v174.substring(v338);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(40712, v364))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v291 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v364 = v291.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v293 = NewGlobalRef(v364);
                                                                v290 = sub_46EF4360ED20(env, 40712, v293);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v337 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v337 = v337.getBytes(v290);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v338 = v363;
                                                            v339.m256i_i64[0] = v337;
                                                            v339.m256i_i32[2] = 0;
                                                            if (v337 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v339.m256i_i32[2] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v296 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[0] = *(v296 + v339.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v337, v296, 2);
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u32[0]) << 56;
                                                            v339.m256i_i64[1] = v337;
                                                            v339.m256i_i32[4] = 1;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v298 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v298 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v298, 2);
                                                            v339.m256i_i64[2] = 2;
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 48;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v300 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v300 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v300, 2);
                                                            v339.m256i_i64[2] = 3;
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 40;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v302 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v302 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v302, 2);
                                                            v339.m256i_i64[2] = 4;
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 32;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v304 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v304 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v304, 2);
                                                            v339.m256i_i64[2] = 5;
                                                            v339.m256i_i64[0] = (int)(v339.m256i_i32[2] << 24);
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v306 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v306 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v306, 2);
                                                            v339.m256i_i64[2] = 6;
                                                            v339.m256i_i64[0] = v339.m256i_u8[8] << 16;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v308 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v308 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v308, 2);
                                                            v339.m256i_i64[2] = 7;
                                                            v339.m256i_i64[0] = (int)(v339.m256i_i16[4] << 8);
                                                            v339.m256i_i64[1] = v337;
                                                            if ((v339.m256i_i32[4] >= v337.length) || (v339.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v310 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v310 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v310, 2);
                                                            *v339.m256i_i8 = v339.m256i_u8[8] | ((int)v339.m256i_u64[0]);
                                                            *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                            v339.m256i_i64[0] = v339.m256i_i64[2];
                                                            v339.m256i_i32[2] = 8;
                                                            v339.m256i_i64[1] = new byte[8];
                                                            ++v363;
                                                            if (v339.m256i_i64[1] == 0) {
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
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
