package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hN  (readable: AutoTool)
// module: Auto Tool
public class hN extends xC {

    private AC w; // La/AC;
    private boolean S; // Z
    private zD r; // La/zD;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public hN() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a6250b0  (()V)
    // lift confidence: low
    public void W() {
            long v15;

        super.W();
        v15 = Long.valueOf(hN.a ^ 0x608A253A4266);
        // [invalid target] hN.a ^ 0x608A253A4266[0] = /*value unresolved*/ null;
        self.G(hN.a ^ 0x608A253A4266);
        return;
        // goto LABEL_19;
    }

    // native EA: 0x46ef3a625590  ((La/Y5;)V)
    // lift confidence: low
    public void x(Y5 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v23;
            long v29;
            long v30;
            long v34;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v54;
            long v55;
            long v59;
            long v62;
            long v67;
            long v68;
            long v71;
            long v73;
            long v75;
            long v81;
            long v87;
            long v96;
            long v98;
            long v102;
            long v104;
            long v109;
            long v110;
            long v114;
            long v116;
            long v118;
            long v119;
            long v125;
            long v127;
            long v132;
            long v137;
            long v139;
            long v142;
            long v144;
            long v150;
            long v152;
            long v153;
            long v159;
            long v160;
            long v162;
            long v164;
            long v167;
            long v173;
            long v178;
            long v183;
            long v186;
            long v188;
            long v194;
            long v196;
            long v202;
            long v203;
            long v207;
            long v208;
            long v210;
            long v212;
            long v219;
            long v227;
            long v235;
            long v237;
            long v243;
            long v245;
            long v246;
            long v247;
            long v249;
            long v250;
            long v252;
            long v254;
            long v259;
            long v260;
            long v264;
            long v266;
            long v268;
            long v275;
            long v280;
            long v289;
            long v291;
            long v297;
            long v299;
            long v300;
            long v307;
            long v309;
            long v315;
            long v317;
            long v323;
            long v326;
            long v328;
            long v334;
            long v336;
            long v338;
            long v345;
            long v351;
            long v357;
            long v360;
            long v362;
            long v368;
            long v370;
            long v372;
            long v375;
            long v380;
            long v389;
            long v392;
            long v400;
            long v402;
            long v406;
            long v408;
            long v411;
            long v413;
            long v414;
            long v420;
            long v422;
            long v429;
            long v431;
            long v437;
            long v440;
            long v442;
            long v448;
            long v450;
            long v456;
            long v457;
            long v461;
            long v463;
            long v465;
            long v470;
            long v473;
            long v477;
            long v481;
            long v485;
            long v490;
            long v492;
            long v499;
            long v508;
            long v513;
            long v515;
            long v521;
            long v523;
            long v525;
            long v531;
            long v536;
            long v544;
            long v546;
            long v552;
            long v555;
            long v556;
            long v559;
            long v561;
            long v568;
            long v573;
            long v582;
            long v584;
            long v590;
            long v592;
            long v597;
            long v598;
            long v603;
            long v604;
            long v606;
            long v610;
            long v612;
            long v619;
            long v624;
            long v633;
            long v635;
            long v641;
            long v644;
            long v648;
            long v653;
            long v655;
            long v656;
            long v659;
            long v663;
            long v665;
            long v671;
            long v672;
            long v677;
            long v679;
            long v682;
            long v684;
            long v690;
            long v695;
            long v696;
            byte v700;
            long v701;
            long v705;
            long v707;
            long v714;
            long v719;
            long v728;
            long v730;
            long v736;
            long v738;
            long v743;
            long v744;
            long v746;
            long v747;
            long v749;
            long v755;
            long v756;
            long v760;
            long v761;
            long v763;
            long v765;
            long v768;
            long v770;
            long v771;
            long v777;
            long v779;
            long v786;
            long v788;
            long v793;
            long v795;
            long v798;
            long v800;
            long v801;
            long v807;
            long v809;
            long v813;
            long v815;
            long v816;
            long v819;
            long v823;
            long v825;
            long v831;
            long v832;
            long v837;
            long v839;
            long v842;
            long v844;
            long v850;
            long v853;
            long v856;
            long v858;
            long v864;
            long v865;
            long v869;
            byte v872;
            long v873;
            long v877;
            long v879;
            long v886;
            long v891;
            long v900;
            long v902;
            long v908;
            long v910;
            long v915;
            long v916;
            long v920;
            long v921;
            long v923;
            long v929;
            long v930;
            long v934;
            long v938;
            long v940;
            long v941;
            long v944;
            long v948;
            long v950;
            long v956;
            long v957;
            long v962;
            long v964;
            long v967;
            long v969;
            long v975;
            long v977;
            long v979;
            long v985;
            long v994;
            long v1001;
            long v1003;
            long v1009;
            long v1011;
            long v1015;
            long v1019;
            long v1023;
            long v1029;
            long v1031;
            long v1037;
            long v1042;
            long v1050;
            long v1052;
            long v1058;
            long v1060;
            long v1065;
            long v1066;
            long v1069;
            long v1071;
            long v1073;
            long v1079;
            long v1084;
            long v1093;
            long v1095;
            long v1099;
            long v1101;
            long v1106;
            long v1107;
            long v1110;
            long v1112;
            long v1114;
            long v1120;
            long v1125;
            long v1134;
            long v1136;
            long v1140;
            long v1142;
            long v1147;
            long v1148;
            long v1151;
            long v1153;
            long v1155;
            long v1161;
            long v1166;
            long v1176;
            long v1178;
            long v1182;
            long v1184;
            long v1189;
            long v1190;
            long v1194;
            long v1197;
            long v1202;
            long v1205;
            long v1206;
            long v1212;
            byte v1213;
            long v1214;
            long v1217;
            long v1219;
            long v1226;
            long v1231;
            long v1240;
            long v1242;
            long v1248;
            long v1250;
            long v1255;
            long v1256;
            long v1260;
            long v1261;
            long v1263;
            long v1269;
            long v1270;
            long v1274;
            long v1277;
            long v1283;
            long v1285;
            long v1295;
            long v1298;
            long v1301;
            long v1320;
            long v1321;
            Object[] v1322 = new Object[5];
            long v1323;
            long v1324;
            long v1325;
            long v1326;
            long v1327;

        v7 = hN.a ^ 0x2BED4F7CDB40;
        if (((int)(NativeSupport.raw(43909, v1320))) == 0) {
            v210 = Object.lookup();
            return;
            v212 = new Class[3];
            v212[0] = MethodHandles.Lookup.class;
            v212[1] = String.class;
            v212[2] = MethodType.class;
            v219 = MethodType.methodType();
            v210.findStatic();
            v227 = new Class[2];
            v227[0] = Long.TYPE;
            v227[1] = Long.TYPE;
            v235 = MethodType.methodType();
            v237 = new Object[3];
            v237[0] = v210;
            v237[1] = "F";
            v237[2] = v235;
            v1320 = InternalUtil.invokeMethodHandle();
            v1320 = InternalUtil.spreadOf();
            v243 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43909, v243);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v1321 = v19.intValue();
        v1326 = v1321;
        if (((int)(NativeSupport.raw(43910, v1320))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        if (lookup == 0) {
            // goto LABEL_214;
        }
        v245 = Object.lookup();
        // goto LABEL_214;
        v299 = env;
        if (Class.class == 0) {
            // goto LABEL_289;
        }
        v300 = NativeSupport.raw(a1, 3, Class.class, 0);
        v299 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v300, 0, MethodHandles.Lookup.class);
        v299 = env;
        if (String.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v300, 1, String.class);
        v299 = env;
        if (MethodType.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v300, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_214;
        }
        v307 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        // goto LABEL_214;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_214;
        }
        v309 = env;
        if (self.findStatic == 0) {
            v246 = NativeSupport.raw(a1);
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, aBxes);
        v245.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (Boolean.class == 0) {
            // goto LABEL_214;
        }
        v315 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_291;
        }
        v1324 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v299 = env;
        if (Class.class == 0) {
            // goto LABEL_289;
        }
        v317 = NativeSupport.raw(a1, 3, Class.class, 0);
        v299 = env;
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v317, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        v315 = env;
        if (Long.TYPE == 0) {
            // label LABEL_291:
            v246 = NativeSupport.raw(a1);
            // goto LABEL_215;
        }
        v323 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v317[1] = v323;
        v317[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_214;
        }
        v326 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        v299 = env;
        if (Object.class == 0) {
            // label LABEL_289:
            v246 = NativeSupport.raw(a1);
            // goto LABEL_215;
        }
        v328 = NativeSupport.raw(a1, 3, Object.class, 0, v317, v307);
        v328[0] = v245;
        v328[1] = "\u00d5";
        v328[2] = v326;
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_214;
        }
        v1320 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_214;
        }
        v1320 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        v334 = NewGlobalRef(v1320);
        v1320 = sub_46EF4360ED20(a1, 43910, v334);
        // label LABEL_18:
        v22 = env;
        if (Object.class == 0) {
            v250 = NativeSupport.raw(a1);
            // goto LABEL_221;
        }
        v23 = NativeSupport.raw(a1, 3, Object.class, 0);
        v23[0] = self;
        if (Long.class == 0) {
            // goto LABEL_218;
        }
        if (Long.class == 0) {
            // goto LABEL_218;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_218;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        v30 = Long.valueOf();
        v23[2] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_218;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_218;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_218;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_214:
            v246 = NativeSupport.exceptionOccurred();
            // label LABEL_215:
            v249 = env;
            if (Pl.class == 0) {
                // goto LABEL_1204;
            }
            if ((NativeSupport.raw(a1, v246, Pl.class)) == 0) {
                // goto LABEL_1205;
            }
            // goto LABEL_223;
        }
        // label LABEL_218:
        v250 = NativeSupport.exceptionOccurred();
        // label LABEL_221:
        v252 = env;
        if (Pl.class == 0) {
            // goto LABEL_580;
        }
        if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
            // goto LABEL_581;
        }
        // label LABEL_223:
        if (((int)(NativeSupport.raw(43912, v1320))) == 0) {
            v266 = Object.lookup();
            return;
            v268 = new Class[3];
            v268[0] = MethodHandles.Lookup.class;
            v268[1] = String.class;
            v268[2] = MethodType.class;
            v275 = MethodType.methodType();
            return;
            v266.findStatic();
            return;
            v280 = new Class[3];
            v280[0] = Object.class;
            v280[1] = Long.TYPE;
            v280[2] = Long.TYPE;
            v289 = MethodType.methodType();
            v291 = new Object[3];
            v291[0] = v266;
            v291[1] = "F";
            v291[2] = v289;
            v1320 = InternalUtil.invokeMethodHandle();
            v1320 = InternalUtil.spreadOf();
            v297 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43912, v297);
        }
        v254 = new Object[3];
        v254[0] = v250;
        // label LABEL_227:
        v259 = Long.valueOf();
        v254[1] = v259;
        v260 = Long.valueOf();
        v254[2] = v260;
        v264 = InternalUtil.invokeSpread();
        if (v264 != 0) {
            // goto LABEL_234;
        }
        // goto LABEL_428;
        v1321 = (int)(v34.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (((int)v1326) == 0) {
            // goto LABEL_400;
        }
        if (((int)v1321) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(43914, v1320))) == 0) {
            v336 = Object.lookup();
            return;
            v338 = new Class[3];
            v338[0] = MethodHandles.Lookup.class;
            v338[1] = String.class;
            v338[2] = MethodType.class;
            v345 = MethodType.methodType();
            v1324 = v336.findStatic();
            return;
            v351 = new Class[2];
            v357 = GetStaticObjectField(Long.class);
            v351[0] = v357;
            v351[1] = Long.TYPE;
            v360 = MethodType.methodType();
            v362 = new Object[3];
            v362[0] = v336;
            v362[1] = "\u00ea";
            v362[2] = v360;
            v1320 = InternalUtil.invokeMethodHandle();
            v1320 = InternalUtil.spreadOf();
            v368 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43914, v368);
        }
        v37 = new Object[2];
        v42 = Long.valueOf();
        v37[0] = v42;
        v43 = Long.valueOf();
        v37[1] = v43;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43915, v1320))) == 0) {
            v370 = Object.lookup();
            return;
            v372 = new Class[3];
            v375 = env;
            NativeSupport.raw(a1, v372, 0, MethodHandles.Lookup.class);
            v372[1] = String.class;
            v372[2] = MethodType.class;
            v380 = MethodType.methodType();
            v370.findStatic();
            v389 = new Class[3];
            v392 = env;
            NativeSupport.raw(a1, v389, 0, Object.class);
            v389[1] = Long.TYPE;
            v389[2] = Long.TYPE;
            v400 = MethodType.methodType();
            v402 = new Object[3];
            v402[0] = v370;
            v402[1] = "F";
            v402[2] = v400;
            v1320 = InternalUtil.invokeMethodHandle();
            v1320 = InternalUtil.spreadOf();
            v406 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43915, v406);
        }
        v49 = new Object[3];
        v49[0] = v47;
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        v59 = InternalUtil.invokeSpread();
        v1321 = (int)(v59.booleanValue());
        if (((int)v1321) == 0) {
            // label LABEL_350:
            if (hN.class == 0) {
                // goto LABEL_396;
            }
            if (self.w == 0) {
                // goto LABEL_396;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            if (((int)(NativeSupport.raw(43917, v1320))) != 0) {
                // goto LABEL_383;
            }
            if (Object.class == 0) {
                // goto LABEL_396;
            }
            if (lookup == 0) {
                // goto LABEL_396;
            }
            v411 = Object.lookup();
            // goto LABEL_396;
            v413 = env;
            if (Class.class == 0) {
                // goto LABEL_585;
            }
            v414 = NativeSupport.raw(a1, 3, Class.class, 0);
            v413 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v414, 0, MethodHandles.Lookup.class);
            v413 = env;
            if (String.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v414, 1, String.class);
            v413 = env;
            if (MethodType.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v414, 2, MethodType.class);
            v420 = MethodType.methodType();
            v422 = env;
            if (self.findStatic == 0) {
                v463 = NativeSupport.raw(a1);
                // goto LABEL_397;
            }
            NativeSupport.raw(a1, aBxes);
            v1326 = v411.findStatic();
            v429 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_584;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v413 = env;
            if (Class.class == 0) {
                // goto LABEL_585;
            }
            v431 = NativeSupport.raw(a1, 3, Class.class, 0);
            v413 = env;
            if (Object.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v431, 0, Object.class);
            v429 = env;
            v437 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v431[1] = v437;
            v431[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_396;
            }
            v440 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            v413 = env;
            if (Object.class == 0) {
                // goto LABEL_585;
            }
            v442 = NativeSupport.raw(a1, 3, Object.class, 0, v431, v420);
            v442[0] = v411;
            v442[1] = "\u00d5";
            v442[2] = v440;
            if (InternalUtil.class == 0) {
                // goto LABEL_396;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_396;
            }
            v1320 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_396;
            }
            v1320 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            v448 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43917, v448);
            // label LABEL_383:
            v413 = env;
            v450 = NativeSupport.raw(a1, 3, Object.class, 0);
            v450[0] = self.w;
            if (Long.class == 0) {
                // goto LABEL_396;
            }
            if (Long.class == 0) {
                // goto LABEL_396;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_396;
            }
            v456 = Long.valueOf();
            v450[1] = v456;
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            v457 = Long.valueOf();
            v450[2] = v457;
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_396;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_396;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_396;
            }
            v461 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            if (Boolean.class == 0) {
                // goto LABEL_396;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_396;
            }
            v1321 = (int)(v461.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            // label LABEL_400:
            return;
            v470 = Long.valueOf(hN.a ^ 0x56424C2CB19F);
        // [invalid target] hN.a ^ 0x56424C2CB19F[0] = /*value unresolved*/ null;
            self.X(hN.a ^ 0x56424C2CB19F);
            if (((int)(NativeSupport.raw(43919, v1320))) == 0) {
                v490 = Object.lookup();
                return;
                v492 = new Class[3];
                v492[0] = MethodHandles.Lookup.class;
                v492[1] = String.class;
                v492[2] = MethodType.class;
                v499 = MethodType.methodType();
                return;
                v490.findStatic();
                v508 = new Class[2];
                v508[0] = Integer.TYPE;
                v508[1] = Long.TYPE;
                v513 = MethodType.methodType();
                v515 = new Object[3];
                v515[0] = v490;
                v515[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v515[2] = v513;
                v1320 = InternalUtil.invokeMethodHandle();
                v1320 = InternalUtil.spreadOf();
                v521 = NewGlobalRef(v1320);
                v1320 = sub_46EF4360ED20(a1, 43919, v521);
            }
            v473 = new Object[2];
            v477 = Integer.valueOf();
            v473[0] = v477;
            v481 = Long.valueOf();
            v473[1] = v481;
            v485 = InternalUtil.invokeSpread();
            self.S = LOBYTE(v485.intValue());
            return;
            // label LABEL_428:
            // goto LABEL_429;
            // label LABEL_585:
            v463 = NativeSupport.raw(a1);
            // goto LABEL_397;
            // label LABEL_584:
            v463 = NativeSupport.raw(a1);
            // goto LABEL_397;
            // label LABEL_396:
            v463 = NativeSupport.exceptionOccurred();
            // label LABEL_397:
            v465 = env;
            if (Pl.class == 0) {
                // goto LABEL_811;
            }
            if ((NativeSupport.raw(a1, v463, Pl.class)) == 0) {
                // goto LABEL_1205;
            }
            // goto LABEL_547;
            v408 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            // goto LABEL_350;
            v247 = NativeSupport.raw(a1);
            v252 = env;
            if ((NativeSupport.raw(a1, v247, Pl.class)) != 0) {
                // label LABEL_547:
                if (((int)(NativeSupport.raw(43918, v1320))) == 0) {
                    v610 = Object.lookup();
                    return;
                    v612 = new Class[3];
                    v612[0] = MethodHandles.Lookup.class;
                    v612[1] = String.class;
                    v612[2] = MethodType.class;
                    v619 = MethodType.methodType();
                    return;
                    v610.findStatic();
                    return;
                    v624 = new Class[3];
                    v624[0] = Object.class;
                    v624[1] = Long.TYPE;
                    v624[2] = Long.TYPE;
                    v633 = MethodType.methodType();
                    v635 = new Object[3];
                    v635[0] = v610;
                    v635[1] = "F";
                    v635[2] = v633;
                    v1320 = InternalUtil.invokeMethodHandle();
                    v1320 = InternalUtil.spreadOf();
                    v641 = NewGlobalRef(v1320);
                    v1320 = sub_46EF4360ED20(a1, 43918, v641);
                }
                v254 = new Object[3];
                v254[0] = v247;
                // goto LABEL_227;
            }
            // label LABEL_581:
            v644 = env;
            // goto LABEL_582;
            // label LABEL_580:
            NativeSupport.raw(a1);
            // goto LABEL_581;
        }
        if (((int)(NativeSupport.raw(43921, v1320))) == 0) {
            v523 = Object.lookup();
            return;
            v525 = new Class[3];
            v525[0] = MethodHandles.Lookup.class;
            v525[1] = String.class;
            v525[2] = MethodType.class;
            v531 = MethodType.methodType();
            return;
            v1324 = v523.findStatic();
            return;
            v536 = new Class[2];
            v536[0] = Long.TYPE;
            v536[1] = Long.TYPE;
            v544 = MethodType.methodType();
            v546 = new Object[3];
            v546[0] = v523;
            v546[1] = "\u00ea";
            v546[2] = v544;
            v1320 = InternalUtil.invokeMethodHandle();
            v1320 = InternalUtil.spreadOf();
            v552 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43921, v552);
        }
        v62 = new Object[2];
        v67 = Long.valueOf();
        v62[0] = v67;
        v68 = Long.valueOf();
        v62[1] = v68;
        v71 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43922, v1320))) == 0) {
            v73 = Object.lookup();
            return;
            v75 = new Class[3];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v81 = MethodType.methodType();
            return;
            v1325 = v73.findStatic();
            return;
            v87 = new Class[3];
            v87[0] = Object.class;
            v87[1] = Long.TYPE;
            v87[2] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v73;
            v98[1] = "\u00d5";
            v98[2] = v96;
            v1320 = InternalUtil.invokeMethodHandle();
            v1320 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43922, v102);
        }
        v104 = new Object[3];
        v104[0] = v71;
        v109 = Long.valueOf();
        v104[1] = v109;
        v110 = Long.valueOf();
        v104[2] = v110;
        v114 = InternalUtil.invokeSpread();
        if (v114 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(43926, v1320))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_183;
            }
            if (lookup == 0) {
                // goto LABEL_183;
            }
            v116 = Object.lookup();
            // goto LABEL_183;
            v118 = env;
            if (Class.class == 0) {
                // goto LABEL_489;
            }
            v119 = NativeSupport.raw(a1, 3, Class.class, 0);
            v118 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v119, 0, MethodHandles.Lookup.class);
            v118 = env;
            if (String.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v119, 1, String.class);
            v118 = env;
            if (MethodType.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v119, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_183;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            // goto LABEL_183;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            v127 = env;
            if (self.findStatic == 0) {
                // goto LABEL_487;
            }
            v1283 = NativeSupport.raw(a1, aBxes);
            v1325 = v116.findStatic();
            // goto LABEL_183;
            v118 = env;
            if (Class.class == 0) {
                // goto LABEL_489;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0, v1283, v125, MethodHandles.Lookup.class);
            v118 = env;
            if (Object.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v132, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_183;
            }
            v137 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_488;
            }
            v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v132[1] = v139;
            v132[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_183;
            }
            v142 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            v118 = env;
            if (Object.class == 0) {
                // label LABEL_489:
                v208 = NativeSupport.raw(a1);
                // label LABEL_490:
                v555 = env;
                if ((NativeSupport.raw(a1, v208, Pl.class)) == 0) {
                    // goto LABEL_1212;
                }
                // goto LABEL_497;
                // goto LABEL_1211;
            }
            v144 = NativeSupport.raw(a1, 3, Object.class, 0, v132);
            v144[0] = v116;
            v144[1] = "\u00d5";
            v144[2] = v142;
            if (InternalUtil.class == 0) {
                // goto LABEL_183;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_183;
            }
            v1320 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_183;
            }
            v1320 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            v150 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43926, v150);
        }
        v152 = env;
        if (Object.class == 0) {
            // label LABEL_493:
            v556 = NativeSupport.raw(a1);
            // goto LABEL_495;
        }
        v153 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
        v153[0] = v114;
        if (Long.class == 0) {
            // goto LABEL_494;
        }
        if (Long.class == 0) {
            // goto LABEL_494;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_494;
        }
        v159 = Long.valueOf();
        v153[1] = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v160 = Long.valueOf();
        v153[2] = v160;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        // label LABEL_494:
        v556 = NativeSupport.exceptionOccurred();
        // label LABEL_495:
        v465 = env;
        if ((NativeSupport.raw(a1, v556, Pl.class)) != 0) {
            // label LABEL_497:
            if (((int)(NativeSupport.raw(43929, v1320))) == 0) {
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
                v584[1] = "F";
                v584[2] = v582;
                v1320 = InternalUtil.invokeMethodHandle();
                v1320 = InternalUtil.spreadOf();
                v590 = NewGlobalRef(v1320);
                v1320 = sub_46EF4360ED20(a1, 43929, v590);
            }
            v592 = new Object[3];
            v592[0] = v556;
            v597 = Long.valueOf();
            v592[1] = v597;
            v598 = Long.valueOf();
            v592[2] = v598;
            // goto LABEL_681;
        }
        // goto LABEL_1205;
        // goto LABEL_811;
        v164 = v162.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (((int)(NativeSupport.raw(43927, v1320))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_183;
            }
            if (lookup == 0) {
                // goto LABEL_183;
            }
            v1325 = Object.lookup();
            // goto LABEL_183;
            v118 = env;
            if (Class.class == 0) {
                // goto LABEL_489;
            }
            v167 = NativeSupport.raw(a1, 3, Class.class, 0);
            v118 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
            v118 = env;
            if (String.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v167, 1, String.class);
            v118 = env;
            if (MethodType.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v167, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_183;
            }
            v173 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            // goto LABEL_183;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            v127 = env;
            v1285 = NativeSupport.raw(a1, aBxes);
            v1325 = v1325.findStatic();
            // goto LABEL_183;
            v118 = env;
            v178 = NativeSupport.raw(a1, 2, Class.class, 0, v1285, v173, MethodHandles.Lookup.class);
            v137 = env;
            v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v178[0] = v183;
            v178[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_183;
            }
            v186 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            v118 = env;
            v188 = NativeSupport.raw(a1, 3, Object.class, 0, v178);
            v188[0] = v1325;
            v188[1] = "\u00ea";
            v188[2] = v186;
            if (InternalUtil.class == 0) {
                // goto LABEL_183;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_183;
            }
            v1320 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_183;
            }
            v1320 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            v194 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43927, v194);
            // goto LABEL_172;
            // goto LABEL_489;
            // label LABEL_488:
            v208 = NativeSupport.raw(a1);
            // goto LABEL_490;
            // label LABEL_183:
            v208 = NativeSupport.exceptionOccurred();
            // goto LABEL_490;
            // goto LABEL_489;
            // label LABEL_487:
            v208 = NativeSupport.raw(a1);
            // goto LABEL_490;
        }
        // label LABEL_172:
        v152 = env;
        if (Object.class == 0) {
            // goto LABEL_493;
        }
        v196 = NativeSupport.raw(a1, 2, Object.class, 0, v153);
        if (Long.class == 0) {
            // goto LABEL_494;
        }
        if (Long.class == 0) {
            // goto LABEL_494;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_494;
        }
        v202 = Long.valueOf();
        v196[0] = v202;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v203 = Long.valueOf();
        v196[1] = v203;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_494;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_494;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_494;
        }
        v207 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (v164 != v207) {
            return;
        }
        if (self == 0) {
            v603 = env;
            if (NullPointerException.class == 0) {
                v247 = NativeSupport.raw(a1);
                v648 = env;
                if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
                    if ((v247 instanceof Pl) != 0) {
                        // label LABEL_810:
                        // label LABEL_645:
                        if (((int)(NativeSupport.raw(43943, v1320))) == 0) {
                            v705 = Object.lookup();
                            return;
                            v707 = new Class[3];
                            v707[0] = MethodHandles.Lookup.class;
                            v707[1] = String.class;
                            v707[2] = MethodType.class;
                            v714 = MethodType.methodType();
                            return;
                            v705.findStatic();
                            return;
                            v719 = new Class[3];
                            v719[0] = Object.class;
                            v719[1] = Long.TYPE;
                            v719[2] = Long.TYPE;
                            v728 = MethodType.methodType();
                            v730 = new Object[3];
                            v730[0] = v705;
                            v730[1] = "F";
                            v730[2] = v728;
                            v1320 = InternalUtil.invokeMethodHandle();
                            v1320 = InternalUtil.spreadOf();
                            v736 = NewGlobalRef(v1320);
                            v1320 = sub_46EF4360ED20(a1, 43943, v736);
                        }
                        v738 = new Object[3];
                        v738[0] = v247;
                        v743 = Long.valueOf();
                        v738[1] = v743;
                        v744 = Long.valueOf();
                        v738[2] = v744;
                        // label LABEL_681:
                        v746 = InternalUtil.invokeSpread();
                        if (v746 == 0) {
                            // goto LABEL_429;
                        }
                        // label LABEL_234:
                        Throw();
                        return;
                    }
                    // label LABEL_1205:
                    Throw(v247);
                    return;
                }
                // goto LABEL_592;
                // goto LABEL_872;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_541;
            }
        }
        v247 = NativeSupport.exceptionOccurred();
        v648 = env;
        if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
            v700 = v247 instanceof Pl;
            // goto LABEL_809;
        }
        // goto LABEL_592;
        // goto LABEL_872;
        v1321 = NativeSupport.getField(v746, v604);
        if (NativeSupport.hasException()) {
            // label LABEL_541:
            v247 = NativeSupport.exceptionOccurred();
            v606 = env;
            if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
                if ((v247 instanceof Pl) == 0) {
                    // goto LABEL_1212;
                }
                // goto LABEL_810;
            }
            // label LABEL_592:
            if (((int)(NativeSupport.raw(43930, v1320))) != 0) {
                // goto LABEL_687;
            }
            if (Object.class == 0) {
                // goto LABEL_745;
            }
            if (lookup == 0) {
                // goto LABEL_745;
            }
            v653 = Object.lookup();
            // goto LABEL_745;
            v655 = env;
            if (Class.class == 0) {
                // goto LABEL_742;
            }
            v656 = NativeSupport.raw(a1, 3, Class.class, 0);
            v655 = env;
            // label LABEL_742:
            v701 = NativeSupport.raw(a1);
            // goto LABEL_807;
            NativeSupport.raw(a1, v656, 2, v659);
            if (methodType == 0) {
                // goto LABEL_745;
            }
            v663 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_745;
            }
            // goto LABEL_745;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_745;
            }
            v665 = env;
            if (self.findStatic == 0) {
                v701 = NativeSupport.raw(a1);
                // goto LABEL_807;
            }
            v1295 = NativeSupport.raw(a1, aBxes);
            v653.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_745;
            }
            v671 = env;
            v672 = NativeSupport.raw(a1, 3, Class.class, 0, v1295, v663, MethodHandles.Lookup.class);
            v671 = env;
            NativeSupport.raw(a1, v672, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_620;
            }
            v677 = env;
            if (Long.TYPE == 0) {
                v690 = NativeSupport.raw(a1);
                // goto LABEL_643;
            }
            v679 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v672[1] = v679;
            v672[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_620;
            }
            v682 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_620;
            }
            v671 = env;
            v684 = NativeSupport.raw(a1, 3, Object.class, 0, v672);
            v684[0] = v653;
            v684[1] = "F";
            v684[2] = v682;
            // label LABEL_620:
            v690 = NativeSupport.exceptionOccurred();
            // label LABEL_643:
            if ((v690 instanceof Pl) == 0) {
                Throw(v690);
                return;
            }
            // goto LABEL_645;
            v747 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43930, v747);
            // label LABEL_687:
            v655 = env;
            v749 = NativeSupport.raw(a1, 3, Object.class, 0, v196);
            v749[0] = v690;
            v755 = Long.valueOf();
            v749[1] = v755;
            v756 = Long.valueOf();
            v749[2] = v756;
            v760 = InternalUtil.invokeSpread();
            if (v760 != 0) {
                Throw();
            } else {
                v809 = env;
                if (NullPointerException.class == 0) {
                    v701 = NativeSupport.raw(a1);
                    // label LABEL_807:
                    v465 = env;
                    v700 = NativeSupport.raw(a1, v701, Pl.class);
                    // label LABEL_809:
                    if (v700 != 0) {
                        // goto LABEL_810;
                    }
                    // goto LABEL_1205;
                    // label LABEL_811:
                    NativeSupport.raw(a1);
                    // goto LABEL_1205;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_745:
            v701 = NativeSupport.exceptionOccurred();
            // goto LABEL_807;
            // goto LABEL_742;
            v690 = NativeSupport.raw(a1);
            // goto LABEL_643;
            // goto LABEL_815;
            // goto LABEL_906;
        }
        if (((int)v760) == 0) {
            // goto LABEL_957;
        }
        if (Object.class == 0) {
            // goto LABEL_703;
        }
        // goto LABEL_703;
        if (Long.class == 0) {
            // goto LABEL_703;
        }
        if (Long.class == 0) {
            // goto LABEL_703;
        }
        v695 = env;
        if (Long.valueOf == 0) {
            v761 = NativeSupport.raw(a1);
            // goto LABEL_747;
        }
        if ((NativeSupport.hasException()) || (, v696 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , hN.a ^ 0x47DFD77AF10E[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_635:
            v606 = env;
            if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
                if ((v247 instanceof Pl) == 0) {
                    // goto LABEL_1212;
                }
                // label LABEL_1199:
                // goto LABEL_819;
            }
            // goto LABEL_749;
            // label LABEL_906:
            NativeSupport.raw(a1);
            // label LABEL_1131:
            // label LABEL_1212:
            v644 = env;
            // goto LABEL_582;
        }
        if (hN.class == 0) {
            // goto LABEL_703;
        }
        if (self.w == 0) {
            // goto LABEL_703;
        }
        if (v247 == 0) {
            v763 = env;
            if (NullPointerException.class == 0) {
                v761 = NativeSupport.raw(a1);
                // label LABEL_747:
                v648 = env;
                if ((NativeSupport.raw(a1, v761, Pl.class)) == 0) {
                    v872 = v761 instanceof Pl;
                    // goto LABEL_1198;
                }
                // label LABEL_749:
                if (((int)(NativeSupport.raw(43946, v1320))) != 0) {
                    // goto LABEL_859;
                }
                if (Object.class == 0) {
                    // goto LABEL_1127;
                }
                if (lookup == 0) {
                    // goto LABEL_1127;
                }
                v813 = Object.lookup();
                // goto LABEL_1127;
                v815 = env;
                if (Class.class == 0) {
                    // goto LABEL_1124;
                }
                v816 = NativeSupport.raw(a1, 3, Class.class, 0);
                v815 = env;
                // label LABEL_1124:
                v873 = NativeSupport.raw(a1);
                // goto LABEL_1196;
                NativeSupport.raw(a1, v816, 2, v819);
                if (methodType == 0) {
                    // goto LABEL_1127;
                }
                v823 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1127;
                }
                // goto LABEL_1127;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1127;
                }
                v825 = env;
                if (self.findStatic == 0) {
                    v873 = NativeSupport.raw(a1);
                    // goto LABEL_1196;
                }
                v1298 = NativeSupport.raw(a1, aBxes);
                v813.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1127;
                }
                if (Pl.class == 0) {
                    // label LABEL_815:
                    v247 = NativeSupport.exceptionOccurred();
                    // label LABEL_873:
                    // goto LABEL_1205;
                }
                v831 = env;
                v832 = NativeSupport.raw(a1, 3, Class.class, 0, v1298, v823, MethodHandles.Lookup.class);
                v831 = env;
                NativeSupport.raw(a1, v832, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_777:
                    v850 = NativeSupport.exceptionOccurred();
                    // goto LABEL_817;
                }
                v837 = env;
                if (Long.TYPE == 0) {
                    v850 = NativeSupport.raw(a1);
                    // label LABEL_817:
                    if ((v850 instanceof Pl) != 0) {
                        // label LABEL_819:
                        if (((int)(NativeSupport.raw(43949, v1320))) == 0) {
                            v877 = Object.lookup();
                            return;
                            v879 = new Class[3];
                            v879[0] = MethodHandles.Lookup.class;
                            v879[1] = String.class;
                            v879[2] = MethodType.class;
                            v886 = MethodType.methodType();
                            return;
                            v877.findStatic();
                            return;
                            v891 = new Class[3];
                            v891[0] = Object.class;
                            v891[1] = Long.TYPE;
                            v891[2] = Long.TYPE;
                            v900 = MethodType.methodType();
                            v902 = new Object[3];
                            v902[0] = v877;
                            v902[1] = "F";
                            v902[2] = v900;
                            v1320 = InternalUtil.invokeMethodHandle();
                            v1320 = InternalUtil.spreadOf();
                            v908 = NewGlobalRef(v1320);
                            v1320 = sub_46EF4360ED20(a1, 43949, v908);
                        }
                        v910 = new Object[3];
                        v910[0] = v850;
                        v915 = Long.valueOf();
                        v910[1] = v915;
                        v916 = Long.valueOf();
                        v910[2] = v916;
                        v920 = InternalUtil.invokeSpread();
                        // label LABEL_1173:
                        if (v920 == 0) {
                            // goto LABEL_429;
                        }
                        v644 = env;
                        // label LABEL_582:
                        NativeSupport.raw(a1, v920);
                        return;
                    }
                    // label LABEL_1175:
                    v644 = env;
                    // goto LABEL_582;
                }
                v839 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v832[1] = v839;
                v832[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_777;
                }
                v842 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_777;
                }
                v831 = env;
                v844 = NativeSupport.raw(a1, 3, Object.class, 0, v832);
                v844[0] = v813;
                v844[1] = "F";
                v844[2] = v842;
                if (InternalUtil.class == 0) {
                    // goto LABEL_777;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_777;
                }
                v1320 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_777;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_777;
                }
                v1320 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_777;
                }
                v921 = NewGlobalRef(v1320);
                v1320 = sub_46EF4360ED20(a1, 43946, v921);
                // label LABEL_859:
                v815 = env;
                v923 = NativeSupport.raw(a1, 3, Object.class, 0);
                v923[0] = v920;
                v929 = Long.valueOf();
                v923[1] = v929;
                v930 = Long.valueOf();
                v923[2] = v930;
                v934 = InternalUtil.invokeSpread();
                if (v934 != 0) {
                    Throw();
                } else {
                    v1212 = env;
                    if (NullPointerException.class == 0) {
                        v873 = NativeSupport.raw(a1);
                        // label LABEL_1196:
                        v249 = env;
                        v872 = NativeSupport.raw(a1, v873, Pl.class);
                        // label LABEL_1198:
                        if (v872 == 0) {
                            // goto LABEL_1205;
                        }
                        // goto LABEL_1199;
                        // label LABEL_1204:
                        NativeSupport.raw(a1);
                        // goto LABEL_1205;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_1127:
                v873 = NativeSupport.exceptionOccurred();
                // goto LABEL_1196;
                // goto LABEL_1124;
                v850 = NativeSupport.raw(a1);
                // goto LABEL_817;
                // goto LABEL_872;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_703:
            v761 = NativeSupport.exceptionOccurred();
            // goto LABEL_747;
        }
        v1321 = v934.w(0x8A18E508BB1431E7);
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        if (((int)v1321) == 0) {
            return;
        }
        if (self == 0) {
            v765 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_740;
            }
            // goto LABEL_708;
            v247 = NativeSupport.raw(a1);
            v648 = env;
            if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
                if ((v247 instanceof Pl) == 0) {
                    // goto LABEL_1205;
                }
                // goto LABEL_1210;
            }
            // goto LABEL_877;
            // label LABEL_872:
            NativeSupport.raw(a1);
            // goto LABEL_873;
        }
        // label LABEL_708:
        if (hN.class == 0) {
            // goto LABEL_805;
        }
        if (self.w == 0) {
            // goto LABEL_805;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_740;
        }
        if (((int)(NativeSupport.raw(43951, v1320))) != 0) {
            // goto LABEL_792;
        }
        if (Object.class == 0) {
            // goto LABEL_805;
        }
        if (lookup == 0) {
            // goto LABEL_805;
        }
        v768 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_740;
        }
        // goto LABEL_805;
        v770 = env;
        if (Class.class == 0) {
            // goto LABEL_874;
        }
        v771 = NativeSupport.raw(a1, 3, Class.class, 0);
        v770 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_874;
        }
        NativeSupport.raw(a1, v771, 0, MethodHandles.Lookup.class);
        v770 = env;
        if (String.class == 0) {
            // goto LABEL_874;
        }
        NativeSupport.raw(a1, v771, 1, String.class);
        v770 = env;
        if (MethodType.class == 0) {
            // goto LABEL_874;
        }
        NativeSupport.raw(a1, v771, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_805;
        }
        v777 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_740;
        }
        // goto LABEL_805;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_805;
        }
        v779 = env;
        if (self.findStatic == 0) {
            v853 = NativeSupport.raw(a1);
            // goto LABEL_875;
        }
        NativeSupport.raw(a1, aBxes);
        v1326 = v768.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_740;
        }
        if (Boolean.class == 0) {
            // label LABEL_805:
            v853 = NativeSupport.exceptionOccurred();
            // goto LABEL_875;
        }
        v786 = env;
        if (Boolean.TYPE == 0) {
            v853 = NativeSupport.raw(a1);
            // goto LABEL_875;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v770 = env;
        if (Class.class == 0) {
            // goto LABEL_874;
        }
        v788 = NativeSupport.raw(a1, 3, Class.class, 0);
        v770 = env;
        if (Object.class == 0) {
            // goto LABEL_874;
        }
        NativeSupport.raw(a1, v788, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_740:
            v807 = NativeSupport.exceptionOccurred();
            // goto LABEL_787;
        }
        v793 = env;
        if (Long.TYPE == 0) {
            v807 = NativeSupport.raw(a1);
            // goto LABEL_787;
        }
        v795 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v788[1] = v795;
        v788[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_740;
        }
        v798 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_740;
        }
        v800 = env;
        if (Object.class == 0) {
            v807 = NativeSupport.raw(a1);
            // label LABEL_787:
            v606 = env;
            if (Pl.class == 0) {
                // goto LABEL_906;
            }
            if ((NativeSupport.raw(a1, v807, Pl.class)) == 0) {
                if ((v807 instanceof Pl) == 0) {
                    // goto LABEL_1212;
                }
                // label LABEL_1210:
                // goto LABEL_1135;
            }
            // goto LABEL_877;
        }
        v801 = NativeSupport.raw(a1, 3, Object.class, 0, v788, v777);
        v801[0] = v768;
        v801[1] = "\u00d5";
        v801[2] = v798;
        if (InternalUtil.class == 0) {
            // goto LABEL_740;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_740;
        }
        v1320 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_740;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_740;
        }
        v1320 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_740;
        }
        v856 = NewGlobalRef(v1320);
        v1320 = sub_46EF4360ED20(a1, 43951, v856);
        // label LABEL_792:
        v770 = env;
        if (Object.class == 0) {
            // label LABEL_874:
            v853 = NativeSupport.raw(a1);
            // label LABEL_875:
            v606 = env;
            if (Pl.class == 0) {
                // goto LABEL_906;
            }
            if ((NativeSupport.raw(a1, v853, Pl.class)) == 0) {
                v1213 = v853 instanceof Pl;
                // goto LABEL_1209;
            }
            // label LABEL_877:
            if (((int)(NativeSupport.raw(43954, v1320))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_1203;
                }
                if (lookup == 0) {
                    // goto LABEL_1203;
                }
                v938 = Object.lookup();
                // goto LABEL_1203;
                v940 = env;
                if (Class.class == 0) {
                    // goto LABEL_1200;
                }
                v941 = NativeSupport.raw(a1, 3, Class.class, 0);
                v940 = env;
                // label LABEL_1200:
                v1214 = NativeSupport.raw(a1);
                // goto LABEL_1207;
                NativeSupport.raw(a1, v941, 2, v944);
                if (methodType == 0) {
                    // goto LABEL_1203;
                }
                v948 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1203;
                }
                // goto LABEL_1203;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1203;
                }
                v950 = env;
                if (self.findStatic == 0) {
                    v1214 = NativeSupport.raw(a1);
                    // label LABEL_1207:
                    v555 = env;
                    if (Pl.class == 0) {
                        // label LABEL_1211:
                        NativeSupport.raw(a1);
                        // goto LABEL_1212;
                    }
                    v1213 = NativeSupport.raw(a1, v1214, Pl.class);
                    // label LABEL_1209:
                    if (v1213 == 0) {
                        // goto LABEL_1212;
                    }
                    // goto LABEL_1210;
                }
                v1301 = NativeSupport.raw(a1, aBxes);
                v938.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_1203:
                    v1214 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1207;
                }
                if (Pl.class == 0) {
                    v247 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1131;
                }
                v956 = env;
                if (Class.class == 0) {
                    // goto LABEL_907;
                }
                v957 = NativeSupport.raw(a1, 3, Class.class, 0, v1301, v948, MethodHandles.Lookup.class);
                v956 = env;
                if (Object.class == 0) {
                    // goto LABEL_907;
                }
                NativeSupport.raw(a1, v957, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_905;
                }
                v962 = env;
                if (Long.TYPE == 0) {
                    v975 = NativeSupport.raw(a1);
                    // goto LABEL_1133;
                }
                v964 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v957[1] = v964;
                v957[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_905;
                }
                v967 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_905;
                }
                v956 = env;
                if (Object.class == 0) {
                    // label LABEL_907:
                    v975 = NativeSupport.raw(a1);
                    // goto LABEL_1133;
                }
                v969 = NativeSupport.raw(a1, 3, Object.class, 0, v957);
                v969[0] = v938;
                v969[1] = "F";
                v969[2] = v967;
                // label LABEL_905:
                v975 = NativeSupport.exceptionOccurred();
                // label LABEL_1133:
                if ((v975 instanceof Pl) == 0) {
                    // goto LABEL_1175;
                }
                // label LABEL_1135:
                if (((int)(NativeSupport.raw(43956, v1320))) == 0) {
                    v1217 = Object.lookup();
                    return;
                    v1219 = new Class[3];
                    v1219[0] = MethodHandles.Lookup.class;
                    v1219[1] = String.class;
                    v1219[2] = MethodType.class;
                    v1226 = MethodType.methodType();
                    return;
                    v1217.findStatic();
                    return;
                    v1231 = new Class[3];
                    v1231[0] = Object.class;
                    v1231[1] = Long.TYPE;
                    v1231[2] = Long.TYPE;
                    v1240 = MethodType.methodType();
                    v1242 = new Object[3];
                    v1242[0] = v1217;
                    v1242[1] = "F";
                    v1242[2] = v1240;
                    v1320 = InternalUtil.invokeMethodHandle();
                    v1320 = InternalUtil.spreadOf();
                    v1248 = NewGlobalRef(v1320);
                    v1320 = sub_46EF4360ED20(a1, 43956, v1248);
                }
                v1250 = new Object[3];
                v1250[0] = v975;
                v1255 = Long.valueOf();
                v1250[1] = v1255;
                v1256 = Long.valueOf();
                v1250[2] = v1256;
                v1260 = InternalUtil.invokeSpread();
                // goto LABEL_1173;
                v1261 = NewGlobalRef(v1320);
                v1320 = sub_46EF4360ED20(a1, 43954, v1261);
            }
            v940 = env;
            v1263 = NativeSupport.raw(a1, 3, Object.class, 0);
            v1263[0] = v1260;
            v1269 = Long.valueOf();
            v1263[1] = v1269;
            v1270 = Long.valueOf();
            v1263[2] = v1270;
            v1274 = InternalUtil.invokeSpread();
            if (v1274 != 0) {
                Throw();
            } else {
                v1277 = env;
                if (NullPointerException.class == 0) {
                    v1214 = NativeSupport.raw(a1);
                    // goto LABEL_1207;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_1203;
            // goto LABEL_1200;
        }
        v858 = NativeSupport.raw(a1, 3, Object.class, 0);
        v858[0] = v1274;
        if (Long.class == 0) {
            // goto LABEL_805;
        }
        if (Long.class == 0) {
            // goto LABEL_805;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_805;
        }
        v864 = Long.valueOf();
        v858[1] = v864;
        if (NativeSupport.hasException()) {
            // goto LABEL_805;
        }
        v865 = Long.valueOf();
        v858[2] = v865;
        if (NativeSupport.hasException()) {
            // goto LABEL_805;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_805;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_805;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_805;
        }
        v869 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_805;
        }
        if (Boolean.class == 0) {
            // goto LABEL_805;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_805;
        }
        v1321 = (int)(v869.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_805;
        }
        if (((int)v1321) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(43959, v1320))) == 0) {
            v977 = Object.lookup();
            return;
            v979 = new Class[3];
            v979[0] = MethodHandles.Lookup.class;
            v979[1] = String.class;
            v979[2] = MethodType.class;
            v985 = MethodType.methodType();
            return;
            v1326 = v977.findStatic();
            v994 = new Class[2];
            v994[0] = Integer.TYPE;
            v994[1] = Long.TYPE;
            v1001 = MethodType.methodType();
            v1003 = new Object[3];
            v1003[0] = v977;
            v1003[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v1003[2] = v1001;
            v1320 = InternalUtil.invokeMethodHandle();
            v1320 = InternalUtil.spreadOf();
            v1009 = NewGlobalRef(v1320);
            v1320 = sub_46EF4360ED20(a1, 43959, v1009);
        }
        v1011 = new Object[2];
        v1015 = Integer.valueOf();
        v1011[0] = v1015;
        v1019 = Long.valueOf();
        v1011[1] = v1019;
        v1023 = InternalUtil.invokeSpread();
        self.S = LOBYTE(v1023.intValue());
        // label LABEL_957:
        if ((v114 instanceof lz) != 0) {
            if (((int)(NativeSupport.raw(43960, v1320))) == 0) {
                v1029 = Object.lookup();
                return;
                v1031 = new Class[3];
                v1031[0] = MethodHandles.Lookup.class;
                v1031[1] = String.class;
                v1031[2] = MethodType.class;
                v1037 = MethodType.methodType();
                return;
                v1326 = v1029.findStatic();
                return;
                v1042 = new Class[2];
                v1042[0] = Long.TYPE;
                v1042[1] = Long.TYPE;
                v1050 = MethodType.methodType();
                v1052 = new Object[3];
                v1052[0] = v1029;
                v1052[1] = "\u00ea";
                v1052[2] = v1050;
                v1320 = InternalUtil.invokeMethodHandle();
                v1320 = InternalUtil.spreadOf();
                v1058 = NewGlobalRef(v1320);
                v1320 = sub_46EF4360ED20(a1, 43960, v1058);
            }
            v1060 = new Object[2];
            v1065 = Long.valueOf();
            v1060[0] = v1065;
            v1066 = Long.valueOf();
            v1060[1] = v1066;
            v1069 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43961, v1320))) == 0) {
                v1071 = Object.lookup();
                return;
                v1073 = new Class[3];
                v1073[0] = MethodHandles.Lookup.class;
                v1073[1] = String.class;
                v1073[2] = MethodType.class;
                v1079 = MethodType.methodType();
                return;
                v1325 = v1071.findStatic();
                return;
                v1084 = new Class[3];
                v1084[0] = Object.class;
                v1084[1] = Long.TYPE;
                v1084[2] = Long.TYPE;
                v1093 = MethodType.methodType();
                v1095 = new Object[3];
                v1095[0] = v1071;
                v1095[1] = "\u00d5";
                v1095[2] = v1093;
                v1320 = InternalUtil.invokeMethodHandle();
                v1320 = InternalUtil.spreadOf();
                v1099 = NewGlobalRef(v1320);
                v1320 = sub_46EF4360ED20(a1, 43961, v1099);
            }
            v1101 = new Object[3];
            v1101[0] = v1069;
            v1106 = Long.valueOf();
            v1101[1] = v1106;
            v1107 = Long.valueOf();
            v1101[2] = v1107;
            v1110 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43962, v1320))) == 0) {
                v1112 = Object.lookup();
                return;
                v1114 = new Class[3];
                v1114[0] = MethodHandles.Lookup.class;
                v1114[1] = String.class;
                v1114[2] = MethodType.class;
                v1120 = MethodType.methodType();
                return;
                v1324 = v1112.findStatic();
                return;
                v1125 = new Class[3];
                v1125[0] = Object.class;
                v1125[1] = Long.TYPE;
                v1125[2] = Long.TYPE;
                v1134 = MethodType.methodType();
                v1136 = new Object[3];
                v1136[0] = v1112;
                v1136[1] = "\u00d5";
                v1136[2] = v1134;
                v1320 = InternalUtil.invokeMethodHandle();
                v1320 = InternalUtil.spreadOf();
                v1140 = NewGlobalRef(v1320);
                v1320 = sub_46EF4360ED20(a1, 43962, v1140);
            }
            v1142 = new Object[3];
            v1142[0] = v114;
            v1147 = Long.valueOf();
            v1142[1] = v1147;
            v1148 = Long.valueOf();
            v1142[2] = v1148;
            v1151 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43966, v1320))) == 0) {
                v1153 = Object.lookup();
                return;
                v1155 = new Class[3];
                v1155[0] = MethodHandles.Lookup.class;
                v1155[1] = String.class;
                v1155[2] = MethodType.class;
                v1161 = MethodType.methodType();
                return;
                v1327 = v1153.findStatic();
                return;
                v1166 = new Class[4];
                v1166[0] = Object.class;
                v1166[1] = Object.class;
                v1166[2] = Long.TYPE;
                v1166[3] = Long.TYPE;
                v1176 = MethodType.methodType();
                v1178 = new Object[3];
                v1178[0] = v1153;
                v1178[1] = "\u00d5";
                v1178[2] = v1176;
                v1320 = InternalUtil.invokeMethodHandle();
                v1320 = InternalUtil.spreadOf();
                v1182 = NewGlobalRef(v1320);
                v1320 = sub_46EF4360ED20(a1, 43966, v1182);
            }
            v1184 = new Object[4];
            v1184[0] = v1110;
            v1184[1] = v1151;
            v1189 = Long.valueOf();
            v1184[2] = v1189;
            v1190 = Long.valueOf();
            v1184[3] = v1190;
            v1194 = InternalUtil.invokeSpread();
            return;
            v1197 = hN.a ^ 0x2BAA7C2C;
            v1323 = 2;
            v1202 = Integer.valueOf(v1197);
        // [invalid target] if ((hN.a ^ 0x2BAA7C2C) != 0) {
        // [invalid target] hN.a ^ 0x2BAA7C2C[0] = /*value unresolved*/ null;
                if (v1194 != 0) {
                    v1194[0] = /*value unresolved*/ null;
                    v1205 = (hN.a ^ 0x71702BAA7C2C) >> 32;
                    v1206 = Integer.valueOf(v1205);
                    if ((hN.a ^ 0x71702BAA7C2C) >> 32) {
        // [invalid target] (hN.a ^ 0x71702BAA7C2C) >> 32[0] = /*value unresolved*/ null;
                        self.K((hN.a ^ 0x71702BAA7C2C) >> 32);
                        return;
                    }
                }
            }
        }
        // label LABEL_429:
    }

    // native EA: 0x46ef3a634980  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void K(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetArrayLength, GetObjectArrayElement, IsInstanceOf, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck
        return self;
    }

    // native EA: 0x46ef3a644bd0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean w(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v35;
            long v37;
            long v44;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v72;
            long v73;
            long v76;
            long v78;
            long v80;
            long v87;
            long v92;
            long v101;
            long v103;
            long v109;
            long v113;
            long v114;
            long v117;
            long v120;
            long v121;
            long v127;
            long v128;
            long v132;
            long v134;
            long v135;
            long v137;
            long v143;
            long v144;
            long v148;
            long v150;
            long v156;
            long v157;
            long v161;
            long v165;
            long v170;
            long v177;
            long v179;
            long v184;
            long v185;
            long v190;
            long v192;
            long v195;
            long v196;
            long v198;
            long v200;
            long v207;
            long v212;
            long v218;
            long v221;
            long v223;
            long v229;
            long v232;
            long v234;
            long v241;
            long v249;
            long v253;
            long v255;
            long v261;
            long v264;
            long v269;
            long v270;
            long v274;
            long v275;
            long v279;
            long v281;
            long v288;
            long v293;
            long v302;
            long v304;
            long v311;
            long v317;
            long v323;
            long v325;
            long v326;
            long v330;
            long v331;
            long v332;
            long v333;
            long v335;
            long v336;
            long v337;

        v333 = 0;
        if (arg0 == 0) {
            // goto LABEL_260;
        }
        if (arg0.length <= 0) {
            // goto LABEL_261;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_261;
        }
        if (arg0[0] == 0) {
            // label LABEL_260:
            // label LABEL_261:
            return false;
        }
        v332 = arg0[0].longValue();
        v15 = hN.a ^ v332;
        if (((int)(NativeSupport.raw(43970, v330))) == 0) {
            v35 = Object.lookup();
            return false;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            v35.findStatic();
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v35;
            v63[1] = "F";
            v63[2] = v61;
            v330 = InternalUtil.invokeMethodHandle();
            v330 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v330);
            v330 = sub_46EF4360ED20(a1, 43970, v69);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v331 = v27.intValue();
        v332 = v331;
        if (v331 != 0) {
            // goto LABEL_26;
            // goto LABEL_65;
        }
        // goto LABEL_60;
        v113 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_101:
            v114 = NativeSupport.exceptionOccurred();
            // goto LABEL_102;
        }
        // label LABEL_60:
        if (self.r != 0) {
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(43981, v330))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            if (lookup == 0) {
                // goto LABEL_126;
            }
            v198 = Object.lookup();
            // goto LABEL_126;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v200 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v200, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v200, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v207 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v179 = env;
            if (self.findStatic == 0) {
                // goto LABEL_296;
            }
            v325 = NativeSupport.raw(a1, aBxes);
            v337 = v198.findStatic();
            // goto LABEL_126;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v212 = NativeSupport.raw(a1, 2, Class.class, 0, v325, v207, MethodHandles.Lookup.class, v330);
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            v165 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_297;
            }
            v218 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v212[0] = v218;
            v212[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_244;
            }
            v223 = NativeSupport.raw(a1, 3, Object.class, 0, v212);
            v223[0] = v198;
            v223[1] = "F";
            v223[2] = v221;
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_126;
            }
            v330 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_126;
            }
            v330 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v229 = NewGlobalRef(v330);
            v330 = sub_46EF4360ED20(a1, 43981, v229);
        }
        v120 = env;
        if (Object.class == 0) {
            // goto LABEL_244;
        }
        v137 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_126;
        }
        v143 = Long.valueOf();
        v137[0] = v143;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v144 = Long.valueOf();
        v137[1] = v144;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_126;
        }
        v148 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (((int)(NativeSupport.raw(43982, v330))) != 0) {
            // label LABEL_141:
            v120 = env;
            v150 = NativeSupport.raw(a1, 2, Object.class, 0, v137);
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_126;
            }
            v156 = Long.valueOf();
            v150[0] = v156;
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v157 = Long.valueOf();
            v150[1] = v157;
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_126;
            }
            v161 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (CEb.class == 0) {
                // goto LABEL_126;
            }
            if (CEb.class == 0) {
                // goto LABEL_126;
            }
            v165 = env;
            if (CEb.y == 0) {
                // goto LABEL_297;
            }
            v335 = NativeSupport.raw(a1, CEb.class, CEb.y);
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v336 = 0;
            v336 = new CEb[0];
            if (v336 == 0) {
                // goto LABEL_126;
            }
            if (dh.class == 0) {
                // goto LABEL_126;
            }
            if (self.M == 0) {
                // goto LABEL_126;
            }
            if (v148 != 0) {
                v332 = v148.M(self);
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                // label LABEL_164:
                self.r = v332;
                // label LABEL_64:
                // goto LABEL_26;
                // label LABEL_65:
                v72 = env;
                if (NullPointerException.class == 0) {
                    v73 = NativeSupport.raw(a1);
                    // label LABEL_68:
                    v76 = env;
                    if ((NativeSupport.raw(a1, v73, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(43990, v330))) == 0) {
                            v78 = Object.lookup();
                            return false;
                            v80 = new Class[3];
                            v80[0] = MethodHandles.Lookup.class;
                            v80[1] = String.class;
                            v80[2] = MethodType.class;
                            v87 = MethodType.methodType();
                            return false;
                            v78.findStatic();
                            return false;
                            v92 = new Class[3];
                            v92[0] = Object.class;
                            v92[1] = Long.TYPE;
                            v92[2] = Long.TYPE;
                            v101 = MethodType.methodType();
                            v103 = new Object[3];
                            v103[0] = v78;
                            v103[1] = "F";
                            v103[2] = v101;
                            v330 = InternalUtil.invokeMethodHandle();
                            v330 = InternalUtil.spreadOf();
                            v109 = NewGlobalRef(v330);
                            // goto LABEL_295;
                        }
                        // label LABEL_249:
                        v264 = new Object[3];
                        v264[0] = v73;
                        v269 = Long.valueOf();
                        v264[1] = v269;
                        v270 = Long.valueOf();
                        v264[2] = v270;
                        v274 = InternalUtil.invokeSpread();
                        if (v274 != 0) {
                            v275 = env;
                            // label LABEL_266:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // goto LABEL_260;
                    }
                    // label LABEL_265:
                    v275 = env;
                    // goto LABEL_266;
                    // label LABEL_264:
                    NativeSupport.raw(a1);
                    // goto LABEL_265;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_67:
                    v73 = NativeSupport.exceptionOccurred();
                    // goto LABEL_68;
                }
                // label LABEL_26:
                return false;
                // goto LABEL_67;
                // goto LABEL_126;
                v165 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_164;
                // label LABEL_126:
                v135 = NativeSupport.exceptionOccurred();
                // label LABEL_245:
                v76 = env;
                if (Pl.class == 0) {
                    // goto LABEL_264;
                }
                if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                    // goto LABEL_265;
                }
                // goto LABEL_247;
                // label LABEL_297:
                v135 = NativeSupport.raw(a1);
                // goto LABEL_245;
            }
            // label LABEL_214:
            v165 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_126;
            // goto LABEL_297;
            // goto LABEL_244;
        }
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        if (lookup == 0) {
            // goto LABEL_126;
        }
        v232 = Object.lookup();
        // goto LABEL_126;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_244;
        }
        v234 = NativeSupport.raw(a1, 3, Class.class, 0);
        v120 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v234, 0, MethodHandles.Lookup.class);
        v120 = env;
        if (String.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v234, 1, String.class);
        v120 = env;
        if (MethodType.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v234, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_126;
        }
        v241 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        // goto LABEL_126;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_126;
        }
        v179 = env;
        v326 = NativeSupport.raw(a1, aBxes);
        v232.findStatic();
        // goto LABEL_126;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_244;
        }
        v337 = NativeSupport.raw(a1, 2, Class.class, 0, v326, v241, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v165 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_297;
        }
        v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v337[0] = v249;
        v337[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_126;
        }
        v253 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v120 = env;
        if (Object.class == 0) {
            // goto LABEL_244;
        }
        v255 = NativeSupport.raw(a1, 3, Object.class, 0, v337);
        v255[0] = v232;
        v255[1] = "\u00ea";
        v255[2] = v253;
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_126;
        }
        v330 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_126;
        }
        v330 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v261 = NewGlobalRef(v330);
        v330 = sub_46EF4360ED20(a1, 43982, v261);
        // goto LABEL_141;
        // label LABEL_296:
        v135 = NativeSupport.raw(a1);
        // goto LABEL_245;
        // goto LABEL_101;
        v114 = NativeSupport.raw(a1);
        // label LABEL_102:
        v117 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1, v114, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(43974, v330))) != 0) {
                // goto LABEL_105;
            }
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            if (lookup == 0) {
                // goto LABEL_126;
            }
            v134 = Object.lookup();
            // goto LABEL_126;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v170 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v170, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v170, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v170, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v179 = env;
            if (self.findStatic == 0) {
                // goto LABEL_296;
            }
            v323 = NativeSupport.raw(a1, aBxes);
            v134.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v184 = env;
            v185 = NativeSupport.raw(a1, 3, Class.class, 0, v323, v177, MethodHandles.Lookup.class, v330);
            v184 = env;
            NativeSupport.raw(a1, v185, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_186;
            }
            v190 = env;
            if (Long.TYPE == 0) {
                v196 = NativeSupport.raw(a1);
                // goto LABEL_307;
            }
            v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v185[1] = v192;
            v185[2] = Long.TYPE;
            // label LABEL_186:
            // label LABEL_307:
            if ((v196 instanceof Pl) == 0) {
                v275 = env;
                // goto LABEL_266;
            }
            // goto LABEL_248;
            v184 = env;
            v311 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
            v311[0] = v134;
            v311[1] = "F";
            v311[2] = v195;
            v330 = InternalUtil.invokeMethodHandle();
            v330 = InternalUtil.spreadOf();
            v317 = NewGlobalRef(v330);
            v330 = sub_46EF4360ED20(a1, 43974, v317);
            // label LABEL_105:
            v120 = env;
            v121 = NativeSupport.raw(a1, 3, Object.class, 0);
            v121[0] = v196;
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_126;
            }
            v127 = Long.valueOf();
            v121[1] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v128 = Long.valueOf();
            v121[2] = v128;
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_126;
            }
            v132 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (v132 != 0) {
                Throw();
                // goto LABEL_126;
            }
            // goto LABEL_214;
            // label LABEL_244:
            v135 = NativeSupport.raw(a1);
            // goto LABEL_245;
            // goto LABEL_186;
            v196 = NativeSupport.raw(a1);
            // goto LABEL_307;
            NativeSupport.exceptionOccurred();
            // label LABEL_119:
            // goto LABEL_265;
        }
        if ((v114 instanceof Pl) == 0) {
            // goto LABEL_265;
        }
        // label LABEL_247:
        // label LABEL_248:
        if (((int)(NativeSupport.raw(43988, v330))) != 0) {
            // goto LABEL_249;
        }
        v279 = Object.lookup();
        v281 = new Class[3];
        v281[0] = MethodHandles.Lookup.class;
        v281[1] = String.class;
        v281[2] = MethodType.class;
        v288 = MethodType.methodType();
        v279.findStatic();
        v293 = new Class[3];
        v293[0] = Object.class;
        v293[1] = Long.TYPE;
        v293[2] = Long.TYPE;
        v302 = MethodType.methodType();
        v304 = new Object[3];
        v304[0] = v279;
        v304[1] = "F";
        v304[2] = v302;
        v330 = InternalUtil.invokeMethodHandle();
        v330 = InternalUtil.spreadOf();
        v109 = NewGlobalRef(v330);
        // label LABEL_295:
        v330 = sub_46EF4360ED20(a1, 43988, v109);
        // goto LABEL_249;
    }

    // native EA: 0x46ef3a648690  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void X(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v33;
            long v35;
            long v38;
            long v43;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v77;
            long v80;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v99;
            byte v103;
            long v105;
            long v107;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v133;
            long v134;
            long v138;
            long v140;
            long v146;
            long v147;
            long v151;
            long v154;
            long v156;
            long v163;
            long v168;
            long v171;
            long v179;
            long v181;
            long v187;
            long v189;
            long v195;
            long v197;
            long v204;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // label LABEL_147:
                        return;
                    }
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(43991, v204))) == 0) {
                        v33 = Object.lookup();
                        return;
                        v35 = new Class[3];
                        v38 = env;
                        NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
                        v35[1] = String.class;
                        v35[2] = MethodType.class;
                        v43 = MethodType.methodType();
                        v33.findStatic();
                        v50 = new Class[2];
                        v56 = GetStaticObjectField(Long.class);
                        v50[0] = v56;
                        v50[1] = Long.TYPE;
                        v59 = MethodType.methodType();
                        v61 = new Object[3];
                        v61[0] = v33;
                        v61[1] = "F";
                        v61[2] = v59;
                        v204 = InternalUtil.invokeMethodHandle();
                        v204 = InternalUtil.spreadOf();
                        v67 = NewGlobalRef(v204);
                        v204 = sub_46EF4360ED20(a1, 43991, v67);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    v27 = v25.intValue();
                    if (v27 != 0) {
                        // goto LABEL_25;
                    }
                    // goto LABEL_62;
                    v69 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_81;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_62:
                    v69 = env;
                    v70 = NativeSupport.raw(a1, self, self.r);
                    if (v70 == 0) {
                        return;
                    }
                    // goto LABEL_194;
                    v72 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_131;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_194:
                    v72 = env;
                    if (self.r == 0) {
                        // goto LABEL_131;
                    }
                    v73 = NativeSupport.raw(a1, self, self.r);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    if (zD.class == 0) {
                        // goto LABEL_102;
                    }
                    if (self.G == 0) {
                        // goto LABEL_102;
                    }
                    if (v73 != 0) {
                        v73.G();
                        // label LABEL_25:
                        self.r = 0;
                        return;
                        // goto LABEL_102;
                    }
                    // label LABEL_129:
                    v72 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_102;
                    // label LABEL_131:
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_132;
                    // goto LABEL_102;
                    // goto LABEL_80;
                    // label LABEL_81:
                    v77 = NativeSupport.raw(a1);
                    // label LABEL_82:
                    v80 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_151;
                    }
                    if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                        v99 = env;
                        // label LABEL_98:
                        v103 = NativeSupport.raw(a1, v77, Pl.class);
                        // label LABEL_134:
                        if (v103 != 0) {
                            if (((int)(NativeSupport.raw(44000, v204))) == 0) {
                                v154 = Object.lookup();
                                return;
                                v156 = new Class[3];
                                v156[0] = MethodHandles.Lookup.class;
                                v156[1] = String.class;
                                v156[2] = MethodType.class;
                                v163 = MethodType.methodType();
                                return;
                                v154.findStatic();
                                return;
                                v168 = new Class[3];
                                v171 = env;
                                NativeSupport.raw(a1, v168, 0, Object.class);
                                v168[1] = Long.TYPE;
                                v168[2] = Long.TYPE;
                                v179 = MethodType.methodType();
                                v181 = new Object[3];
                                v181[0] = v154;
                                v181[1] = "F";
                                v181[2] = v179;
                                v204 = InternalUtil.invokeMethodHandle();
                                v204 = InternalUtil.spreadOf();
                                v187 = NewGlobalRef(v204);
                                v204 = sub_46EF4360ED20(a1, 44000, v187);
                            }
                            v140 = new Object[3];
                            v140[0] = v77;
                            v146 = Long.valueOf();
                            v140[1] = v146;
                            v147 = Long.valueOf();
                            v140[2] = v147;
                            v151 = InternalUtil.invokeSpread();
                            if (v151 != 0) {
                                // label LABEL_146:
                                Throw(v151);
                                return;
                            }
                            // goto LABEL_147;
                        }
                        // label LABEL_151:
                        Throw(v77);
                        return;
                    }
                    if (((int)(NativeSupport.raw(43996, v204))) != 0) {
                        // goto LABEL_85;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_102;
                    }
                    if (lookup == 0) {
                        // goto LABEL_102;
                    }
                    v105 = Object.lookup();
                    // goto LABEL_102;
                    v83 = env;
                    if (Class.class == 0) {
                        // goto LABEL_122;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v83 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                    v83 = env;
                    if (String.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 1, String.class);
                    v83 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_102;
                    }
                    v114 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    // goto LABEL_102;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_102;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        v98 = NativeSupport.raw(a1);
                        // goto LABEL_132;
                    }
                    v197 = NativeSupport.raw(a1, aBxes);
                    v105.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    if (Pl.class == 0) {
                        v151 = NativeSupport.exceptionOccurred();
                        // goto LABEL_146;
                    }
                    v121 = env;
                    v122 = NativeSupport.raw(a1, 3, Class.class, 0, v197, v114);
                    v121 = env;
                    NativeSupport.raw(a1, v122, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_121;
                    }
                    v127 = env;
                    if (Long.TYPE == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_191;
                    }
                    v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v122[1] = v129;
                    v122[2] = Long.TYPE;
                    // label LABEL_121:
                    // label LABEL_191:
                    v99 = env;
                    // goto LABEL_98;
                    v121 = env;
                    v189 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                    v189[0] = v105;
                    v189[1] = "F";
                    v189[2] = v133;
                    v204 = InternalUtil.invokeMethodHandle();
                    v204 = InternalUtil.spreadOf();
                    v195 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(a1, 43996, v195);
                    // label LABEL_85:
                    v83 = env;
                    v84 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v84[0] = v134;
                    v90 = Long.valueOf();
                    v84[1] = v90;
                    v91 = Long.valueOf();
                    v84[2] = v91;
                    v95 = InternalUtil.invokeSpread();
                    v97 = env;
                    if (NativeSupport.hasException()) {
                        v98 = NativeSupport.raw(a1);
                        // label LABEL_132:
                        v138 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_151;
                        }
                        v103 = NativeSupport.raw(a1, v98, Pl.class);
                        // goto LABEL_134;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v95 == 0) {
                            // goto LABEL_129;
                        }
                        Throw(v95);
                    }
                    // label LABEL_102:
                    v98 = NativeSupport.exceptionOccurred();
                    // goto LABEL_132;
                    // label LABEL_122:
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_132;
                    // goto LABEL_121;
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                    // label LABEL_80:
                    v77 = NativeSupport.exceptionOccurred();
                    // goto LABEL_82;
                }
            }
        }
    }

    // native EA: 0x46ef3a64a830  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void G(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v37;
            long v41;
            long v45;
            long v49;
            long v58;
            long v60;
            long v66;
            long v74;
            long v77;
            long v86;
            long v88;
            long v94;
            long v96;
            long v98;
            long v105;
            long v114;
            long v119;
            long v121;
            long v127;
            long v133;
            long v134;

        if (arg0 == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 0) {
            // goto LABEL_58;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_58:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_60;
        }
        v11 = arg0[0].longValue();
        v15 = hN.a ^ v11;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(44004, v133))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v66 = MethodType.methodType();
            return;
            v58.findStatic();
            v74 = new Class[3];
            v77 = env;
            NativeSupport.raw(a1, v74, 0, Object.class);
            v74[1] = Long.TYPE;
            v74[2] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v58;
            v88[1] = "\u00d5";
            v88[2] = v86;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 44004, v94);
        }
        v18 = new Object[3];
        v18[0] = self.w;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        v134 = (int)(v28.booleanValue());
        return;
        v34 = Long.valueOf(v15 ^ 0x3941E7EFA2AA);
        // [invalid target] v15 ^ 0x3941E7EFA2AA[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.X(v15 ^ 0x3941E7EFA2AA);
            if (((int)(NativeSupport.raw(44006, v133))) == 0) {
                v96 = Object.lookup();
                return;
                v98 = new Class[3];
                v98[0] = MethodHandles.Lookup.class;
                v98[1] = String.class;
                v98[2] = MethodType.class;
                v105 = MethodType.methodType();
                return;
                v96.findStatic();
                v114 = new Class[2];
                v114[0] = Integer.TYPE;
                v114[1] = Long.TYPE;
                v119 = MethodType.methodType();
                v121 = new Object[3];
                v121[0] = v96;
                v121[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v121[2] = v119;
                v133 = InternalUtil.invokeMethodHandle();
                v133 = InternalUtil.spreadOf();
                v127 = NewGlobalRef(v133);
                v133 = sub_46EF4360ED20(a1, 44006, v127);
            }
            v37 = new Object[2];
            v41 = Integer.valueOf();
            v37[0] = v41;
            v45 = Long.valueOf();
            v37[1] = v45;
            v49 = InternalUtil.invokeSpread();
            self.S = LOBYTE(v49.intValue());
        } else {
            // label LABEL_60:
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a64c0d0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a64c0e0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x52B0;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hN.c == 0) {
            // goto LABEL_206;
        }
        v158 = hN.c.get(v9);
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
        if (hN.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hN.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hN.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hN.b, v40, 2);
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
        if (hN.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hN.d.get(v158);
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
            if (((int)(NativeSupport.raw(44009, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 44009, v119);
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
            if (((int)(NativeSupport.raw(44024, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 44024, v125);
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
                        if (((int)(NativeSupport.raw(44033, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4E0068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 44033, v155);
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
            if (hN.class == 0) {
                // goto LABEL_185;
            }
            if (hN.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hN.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hN.class, hN.d);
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
        if (hN.c == 0) {
            // goto LABEL_206;
        }
        v158 = hN.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3a64e3c0  ((IJIIJ)I)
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

    // native EA: 0x46ef3a64e490  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hN.a(v73);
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

    // native EA: 0x46ef3a64f090  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hN.class == 0) {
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
        if (((int)(NativeSupport.raw(44044, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 44044, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(44045, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 44045, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(44046, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 44046, v86);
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

    // native EA: 0x46ef3a650300  ((JJ)I)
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
        if (hN.class == 0) {
            // goto LABEL_138;
        }
        if (hN.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hN.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hN.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hN.g[0] != 0) {
            // goto LABEL_7;
        }
        if (hN.class == 0) {
            // goto LABEL_138;
        }
        if (hN.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hN.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hN.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hN.f[0] != 0) && ((hN.f[0] instanceof String) != 0)) {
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
                    v62 = ((-22) + ((v5 >> 35) & 0x7F)) + ((((-22) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hN.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hN.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hN.f[0].toCharArray();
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
                        if (hN.class == 0) {
                            break;
                        }
                        if (hN.g == 0) {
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
                        if (hN.g == 0) {
                            // goto LABEL_135;
                        }
                        hN.g[(int)v6] = v50;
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

    // native EA: 0x46ef3a6511c0  (()V)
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
            Object[] v377 = new Object[2];
            Object[] v379 = new Object[3];
            Object[] v382 = new Object[4];
            Object[] v384 = new Object[4];
            Object[] v386 = new Object[5];
            Object[] v389 = new Object[5];
            Object[] v391 = new Object[8];
            Object[] v394 = new Object[8];
            Object[] v397 = new Object[8];
            Object[] v400 = new Object[8];
            Object[] v403 = new Object[8];
            Object[] v406 = new Object[4];
            Object[] v407 = new Object[6];
            Object[] v408 = new Object[6];
            Object[] v409 = new Object[6];
            Object[] v410 = new Object[6];
            Object[] v411 = new Object[6];
            Object[] v412 = new Object[6];
            Object[] v413 = new Object[6];
            Object[] v414 = new Object[6];
            Object[] v415 = new Object[6];
            Object[] v416 = new Object[6];
            Object[] v417 = new Object[6];
            Object[] v418 = new Object[6];
            Object[] v419 = new Object[6];
            Object[] v420 = new Object[6];
            Object[] v421 = new Object[6];
            Object[] v422 = new Object[6];
            Object[] v423 = new Object[6];
            Object[] v424 = new Object[8];
            Object[] v425 = new Object[8];
            Object[] v426 = new Object[11];

        if (((int)(NativeSupport.raw(44047, v297))) != 0) {
            if (hN.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x1300040043000F);
            v297 = v35.intern();
            v37 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(env, 44047, v37);
            if (hN.f != 0) {
                // label LABEL_7:
                hN.f[0] = v297;
                if (((int)(NativeSupport.raw(44048, v296))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x1C003D00110018);
                    v296 = v39.intern();
                    v41 = NewGlobalRef(v296);
                    v296 = sub_46EF4360ED20(env, 44048, v41);
                }
                hN.f[1] = v296;
                if (((int)(NativeSupport.raw(44049, v295))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x1C000A006C0027);
                    v295 = v42.intern();
                    v44 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(env, 44049, v44);
                }
                hN.f[2] = v295;
                hN.f[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(44050, v294))) != 0) {
                    if (hN.g != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v294 = v45.intern();
                    v47 = NewGlobalRef(v294);
                    v294 = sub_46EF4360ED20(env, 44050, v47);
                    if (hN.g != 0) {
                        // label LABEL_23:
                        hN.g[3] = v294;
                        if (((int)(NativeSupport.raw(44051, v293))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x2200680030006C);
                            v293 = v48.intern();
                            v50 = NewGlobalRef(v293);
                            v293 = sub_46EF4360ED20(env, 44051, v50);
                        }
                        hN.f[4] = v293;
                        if (((int)(NativeSupport.raw(44052, v292))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x30000900490033);
                            v292 = v51.intern();
                            v53 = NewGlobalRef(v292);
                            v292 = sub_46EF4360ED20(env, 44052, v53);
                        }
                        hN.f[5] = v292;
                        if (((int)(NativeSupport.raw(44053, v291))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x440060002B007B);
                            v291 = v54.intern();
                            v56 = NewGlobalRef(v291);
                            v291 = sub_46EF4360ED20(env, 44053, v56);
                        }
                        hN.f[6] = v291;
                        if (((int)(NativeSupport.raw(44054, v290))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x3400750052002A);
                            v290 = v57.intern();
                            v59 = NewGlobalRef(v290);
                            v290 = sub_46EF4360ED20(env, 44054, v59);
                        }
                        hN.f[7] = v290;
                        if (((int)(NativeSupport.raw(44055, v289))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x14000600070010);
                            v289 = v60.intern();
                            v62 = NewGlobalRef(v289);
                            v289 = sub_46EF4360ED20(env, 44055, v62);
                        }
                        hN.f[8] = v289;
                        hN.f[9] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(44056, v288))) != 0) {
                            if (hN.g != 0) {
                                // label LABEL_48:
                                hN.g[9] = v288;
                                if (((int)(NativeSupport.raw(44058, v287))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x79003000030062);
                                    v287 = v66.intern();
                                    v68 = NewGlobalRef(v287);
                                    v287 = sub_46EF4360ED20(env, 44058, v68);
                                }
                                hN.f[10] = v287;
                                if (((int)(NativeSupport.raw(44059, v286))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x26000700730009);
                                    v286 = v69.intern();
                                    v71 = NewGlobalRef(v286);
                                    v286 = sub_46EF4360ED20(env, 44059, v71);
                                }
                                hN.f[11] = v286;
                                if (((int)(NativeSupport.raw(44060, v285))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x1100020071007C);
                                    v285 = v72.intern();
                                    v74 = NewGlobalRef(v285);
                                    v285 = sub_46EF4360ED20(env, 44060, v74);
                                }
                                hN.f[12] = v285;
                                if (((int)(NativeSupport.raw(44061, v284))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x2A005C00500014);
                                    v284 = v75.intern();
                                    v77 = NewGlobalRef(v284);
                                    v284 = sub_46EF4360ED20(env, 44061, v77);
                                }
                                hN.f[13] = v284;
                                if (((int)(NativeSupport.raw(44062, v283))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x58007800440050);
                                    v283 = v78.intern();
                                    v80 = NewGlobalRef(v283);
                                    v283 = sub_46EF4360ED20(env, 44062, v80);
                                }
                                hN.f[14] = v283;
                                if (((int)(NativeSupport.raw(44063, v282))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x550079002F0025);
                                    v282 = v81.intern();
                                    v83 = NewGlobalRef(v282);
                                    v282 = sub_46EF4360ED20(env, 44063, v83);
                                }
                                hN.f[15] = v282;
                                if (((int)(NativeSupport.raw(44064, v281))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x5B0020003C);
                                    v281 = v85.intern();
                                    v87 = NewGlobalRef(v281);
                                    v281 = sub_46EF4360ED20(env, 44064, v87);
                                }
                                hN.f[16] = v281;
                                if (((int)(NativeSupport.raw(44065, v280))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x2000D00360021);
                                    v280 = v89.intern();
                                    v91 = NewGlobalRef(v280);
                                    v280 = sub_46EF4360ED20(env, 44065, v91);
                                }
                                hN.f[17] = v280;
                                if (((int)(NativeSupport.raw(44066, v279))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x2005800660012);
                                    v279 = v93.intern();
                                    v95 = NewGlobalRef(v279);
                                    v279 = sub_46EF4360ED20(env, 44066, v95);
                                }
                                hN.f[18] = v279;
                                if (((int)(NativeSupport.raw(44067, v278))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x4D000F00670069);
                                    v278 = v97.intern();
                                    v99 = NewGlobalRef(v278);
                                    v278 = sub_46EF4360ED20(env, 44067, v99);
                                }
                                hN.f[19] = v278;
                                if (((int)(NativeSupport.raw(44070, v277))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x74004A006B0067);
                                    v277 = v101.intern();
                                    v103 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(env, 44070, v103);
                                }
                                hN.f[20] = v277;
                                if (((int)(NativeSupport.raw(44071, v276))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x68003A00140013);
                                    v276 = v105.intern();
                                    v107 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 44071, v107);
                                }
                                hN.f[21] = v276;
                                hN.f[22] = Float.TYPE;
                                if (((int)(NativeSupport.raw(44072, v275))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v116 = NativeSupport.newString(stack);
                                    v275 = v116.intern();
                                    v118 = NewGlobalRef(v275);
                                    v275 = sub_46EF4360ED20(env, 44072, v118);
                                }
                                if (hN.g != 0) {
                                    hN.g[22] = v275;
                                    if (((int)(NativeSupport.raw(44075, v274))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x4E003F005A0059);
                                        v274 = v120.intern();
                                        v122 = NewGlobalRef(v274);
                                        v274 = sub_46EF4360ED20(env, 44075, v122);
                                    }
                                    hN.f[23] = v274;
                                    if (((int)(NativeSupport.raw(44076, v273))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x41001D007C001F);
                                        v273 = v124.intern();
                                        v126 = NewGlobalRef(v273);
                                        v273 = sub_46EF4360ED20(env, 44076, v126);
                                    }
                                    hN.f[24] = v273;
                                    if (((int)(NativeSupport.raw(44078, v272))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v272 = v128.intern();
                                        v130 = NewGlobalRef(v272);
                                        v272 = sub_46EF4360ED20(env, 44078, v130);
                                    }
                                    hN.f[25] = v272;
                                    if (((int)(NativeSupport.raw(44079, v271))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v271 = v132.intern();
                                        v134 = NewGlobalRef(v271);
                                        v271 = sub_46EF4360ED20(env, 44079, v134);
                                    }
                                    hN.f[26] = v271;
                                    if (((int)(NativeSupport.raw(44081, v270))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v270 = v136.intern();
                                        v138 = NewGlobalRef(v270);
                                        v270 = sub_46EF4360ED20(env, 44081, v138);
                                    }
                                    hN.f[27] = v270;
                                    if (((int)(NativeSupport.raw(44084, v269))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v269 = v140.intern();
                                        v142 = NewGlobalRef(v269);
                                        v269 = sub_46EF4360ED20(env, 44084, v142);
                                    }
                                    hN.f[28] = v269;
                                    if (((int)(NativeSupport.raw(44085, v268))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v268 = v144.intern();
                                        v146 = NewGlobalRef(v268);
                                        v268 = sub_46EF4360ED20(env, 44085, v146);
                                    }
                                    hN.f[29] = v268;
                                    if (((int)(NativeSupport.raw(44087, v267))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v267 = v148.intern();
                                        v150 = NewGlobalRef(v267);
                                        v267 = sub_46EF4360ED20(env, 44087, v150);
                                    }
                                    hN.f[30] = v267;
                                    if (((int)(NativeSupport.raw(44088, v266))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v266 = v152.intern();
                                        v154 = NewGlobalRef(v266);
                                        v266 = sub_46EF4360ED20(env, 44088, v154);
                                    }
                                    hN.f[31] = v266;
                                    if (((int)(NativeSupport.raw(44090, v265))) != 0) {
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
                                        v156 = NativeSupport.newString(stack);
                                        v265 = v156.intern();
                                        v158 = NewGlobalRef(v265);
                                        v265 = sub_46EF4360ED20(env, 44090, v158);
                                    }
                                    hN.f[32] = v265;
                                    if (((int)(NativeSupport.raw(44091, v264))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v264 = v160.intern();
                                        v162 = NewGlobalRef(v264);
                                        v264 = sub_46EF4360ED20(env, 44091, v162);
                                    }
                                    hN.f[33] = v264;
                                    if (((int)(NativeSupport.raw(44093, v263))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v263 = v164.intern();
                                        v166 = NewGlobalRef(v263);
                                        v263 = sub_46EF4360ED20(env, 44093, v166);
                                    }
                                    hN.f[34] = v263;
                                    if (((int)(NativeSupport.raw(44100, v262))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v262 = v168.intern();
                                        v170 = NewGlobalRef(v262);
                                        v262 = sub_46EF4360ED20(env, 44100, v170);
                                    }
                                    hN.f[35] = v262;
                                    if (((int)(NativeSupport.raw(44104, v261))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v261 = v172.intern();
                                        v174 = NewGlobalRef(v261);
                                        v261 = sub_46EF4360ED20(env, 44104, v174);
                                    }
                                    hN.f[36] = v261;
                                    if (((int)(NativeSupport.raw(44106, v260))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v260 = v176.intern();
                                        v178 = NewGlobalRef(v260);
                                        v260 = sub_46EF4360ED20(env, 44106, v178);
                                    }
                                    hN.f[37] = v260;
                                    if (((int)(NativeSupport.raw(44107, v259))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v259 = v180.intern();
                                        v182 = NewGlobalRef(v259);
                                        v259 = sub_46EF4360ED20(env, 44107, v182);
                                    }
                                    hN.f[38] = v259;
                                    if (((int)(NativeSupport.raw(44108, v258))) != 0) {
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
                                        v258 = v184.intern();
                                        v186 = NewGlobalRef(v258);
                                        v258 = sub_46EF4360ED20(env, 44108, v186);
                                    }
                                    hN.f[39] = v258;
                                    if (((int)(NativeSupport.raw(44110, v257))) != 0) {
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
                                        v257 = v188.intern();
                                        v190 = NewGlobalRef(v257);
                                        v257 = sub_46EF4360ED20(env, 44110, v190);
                                    }
                                    hN.f[40] = v257;
                                    if (((int)(NativeSupport.raw(44111, v256))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v192 = NativeSupport.newString(stack);
                                        v256 = v192.intern();
                                        v194 = NewGlobalRef(v256);
                                        v256 = sub_46EF4360ED20(env, 44111, v194);
                                    }
                                    hN.f[41] = v256;
                                    if (((int)(NativeSupport.raw(44112, v255))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v196 = NativeSupport.newString(stack);
                                        v255 = v196.intern();
                                        v198 = NewGlobalRef(v255);
                                        v255 = sub_46EF4360ED20(env, 44112, v198);
                                    }
                                    hN.f[42] = v255;
                                    if (((int)(NativeSupport.raw(44113, v254))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v254 = v200.intern();
                                        v202 = NewGlobalRef(v254);
                                        v254 = sub_46EF4360ED20(env, 44113, v202);
                                    }
                                    hN.f[43] = v254;
                                    if (((int)(NativeSupport.raw(44114, v253))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v204 = NativeSupport.newString(stack);
                                        v253 = v204.intern();
                                        v206 = NewGlobalRef(v253);
                                        v253 = sub_46EF4360ED20(env, 44114, v206);
                                    }
                                    hN.f[44] = v253;
                                    if (((int)(NativeSupport.raw(44115, v252))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v252 = v208.intern();
                                        v210 = NewGlobalRef(v252);
                                        v252 = sub_46EF4360ED20(env, 44115, v210);
                                    }
                                    hN.f[45] = v252;
                                    if (((int)(NativeSupport.raw(44116, v251))) != 0) {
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
                                        v212 = NativeSupport.newString(stack);
                                        v251 = v212.intern();
                                        v214 = NewGlobalRef(v251);
                                        v251 = sub_46EF4360ED20(env, 44116, v214);
                                    }
                                    hN.f[46] = v251;
                                    if (((int)(NativeSupport.raw(44117, v250))) != 0) {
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
                                        v250 = v216.intern();
                                        v218 = NewGlobalRef(v250);
                                        v250 = sub_46EF4360ED20(env, 44117, v218);
                                    }
                                    hN.f[47] = v250;
                                    if (((int)(NativeSupport.raw(44118, v249))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v220 = NativeSupport.newString(stack);
                                        v249 = v220.intern();
                                        v222 = NewGlobalRef(v249);
                                        v249 = sub_46EF4360ED20(env, 44118, v222);
                                    }
                                    hN.f[48] = v249;
                                    if (((int)(NativeSupport.raw(44119, v248))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        v248 = v224.intern();
                                        v226 = NewGlobalRef(v248);
                                        v248 = sub_46EF4360ED20(env, 44119, v226);
                                    }
                                    hN.f[49] = v248;
                                    if (((int)(NativeSupport.raw(44120, v247))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v228 = NativeSupport.newString(stack);
                                        v247 = v228.intern();
                                        v230 = NewGlobalRef(v247);
                                        v247 = sub_46EF4360ED20(env, 44120, v230);
                                    }
                                    hN.f[50] = v247;
                                    if (((int)(NativeSupport.raw(44121, v246))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v232 = NativeSupport.newString(stack);
                                        v246 = v232.intern();
                                        v234 = NewGlobalRef(v246);
                                        v246 = sub_46EF4360ED20(env, 44121, v234);
                                    }
                                    hN.f[51] = v246;
                                    if (((int)(NativeSupport.raw(44122, v245))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v236 = NativeSupport.newString(stack);
                                        v245 = v236.intern();
                                        v238 = NewGlobalRef(v245);
                                        v245 = sub_46EF4360ED20(env, 44122, v238);
                                    }
                                    hN.f[52] = v245;
                                    if (((int)(NativeSupport.raw(44123, v244))) != 0) {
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
                                        v240 = NativeSupport.newString(stack);
                                        v244 = v240.intern();
                                        v242 = NewGlobalRef(v244);
                                        v244 = sub_46EF4360ED20(env, 44123, v242);
                                    }
                                    hN.f[53] = v244;
                                    return;
                                }
                                // label LABEL_196:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v288 = v63.intern();
                            v65 = NewGlobalRef(v288);
                            v288 = sub_46EF4360ED20(env, 44056, v65);
                            if (hN.g != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_196;
                    }
                }
                // goto LABEL_196;
            }
        }
        // goto LABEL_196;
    }

    // native EA: 0x46ef3a656890  ((JJ)Ljava/lang/Class;)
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

        v53 = hN.a(arg0);
        v54 = v53;
        if (hN.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hN.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hN.f[0] == 0) || (v15 = hN.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hN.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hN.class == 0) {
            // goto LABEL_41;
        }
        if (hN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hN.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hN.class, hN.g);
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
        if (hN.class == 0) {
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
        if (hN.class == 0) {
            // goto LABEL_41;
        }
        if (hN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hN.class, hN.f);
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

    // native EA: 0x46ef3a657070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a6574f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hN.class == 0) {
            // goto LABEL_4;
        }
        if (hN.a == 0) {
            // goto LABEL_4;
        }
        v30 = hN.a(arg0);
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
                if (hN.class == 0) {
                    // goto LABEL_4;
                }
                if (hN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hN.b(v30);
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

    // native EA: 0x46ef3a6578d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hN.class == 0) {
            // goto LABEL_4;
        }
        if (hN.a == 0) {
            // goto LABEL_4;
        }
        v150 = hN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hN.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hN.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hN.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hN.f[0] != 0) {
            v16 = hN.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hN.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hN.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hN.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hN.g[0] != 0) {
                        v150 = hN.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hN.g[0] != 0) {
                            v150 = hN.g[0].substring(v151);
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
                            if (hN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hN.b(v150);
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
                            if (hN.g[0] != 0) {
                                v150 = hN.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hN.g[0] != 0) {
                                    v150 = hN.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hN.g[0] != 0) {
                                        v150 = hN.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hN.f == 0) {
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
                                                if (hN.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hN.f[(int)v151] = v124;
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
                                                        if (hN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hN.b(v150);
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
                                            if (hN.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hN.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(44068, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 44068, v94);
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
                                                if (((int)(NativeSupport.raw(44073, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 44073, v148);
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
                                            if (hN.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hN.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hN.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hN.b(&0x6A7F6BCB5F062);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hN.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hN.class == 0) {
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
        v108 = hN.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hN.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hN.f[0].getKey();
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

    // native EA: 0x46ef3a6598b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a65a030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hN.class == 0) {
            // goto LABEL_4;
        }
        if (hN.a == 0) {
            // goto LABEL_4;
        }
        v37 = hN.a(arg0);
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
                if (hN.class == 0) {
                    // goto LABEL_4;
                }
                if (hN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hN.b(v37);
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

    // native EA: 0x46ef3a65a490  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hN.class == 0) {
            // goto LABEL_4;
        }
        if (hN.a == 0) {
            // goto LABEL_4;
        }
        v315 = hN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hN.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hN.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hN.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hN.f[0] == 0) || (v16 = hN.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hN.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hN.f[0] != 0) {
                v315 = hN.f[0].getKey();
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
        if (hN.class == 0) {
            // goto LABEL_4;
        }
        if (hN.b == 0) {
            // goto LABEL_4;
        }
        v315 = hN.b(v315);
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
                if (hN.class == 0) {
                    // goto LABEL_4;
                }
                if (hN.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hN.b(v315);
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
        if (hN.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hN.a == 0) {
                // goto LABEL_4;
            }
            v315 = hN.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(44094, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 44094, v105);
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
                v315 = hN.b(&0x6A7F6BCB5F062);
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
                            if (hN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hN.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hN.b(v315);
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
                        if (hN.f == 0) {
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
                        if (hN.f == 0) {
                            // goto LABEL_289;
                        }
                        hN.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(44095, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 44095, v172);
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
                        if (((int)(NativeSupport.raw(44096, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 44096, v197);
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
                        if (hN.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hN.f[0].getName();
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
                        if (hN.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hN.f[0].getName();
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
                                if (((int)(NativeSupport.raw(44097, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 44097, v223);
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
                        if (hN.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hN.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hN.b(&0x6A7F6BCB5F062);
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
            if (hN.class == 0) {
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

    // native EA: 0x46ef3a65d9b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 201)) > 0x21) || (, !(_bittest64(&0x200000011, (int)(v139 + 55))))) {
            if (((int)v139) != 121) {
                if (hN.class == 0) {
                    // goto LABEL_19;
                }
                if (hN.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hN.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hN.class, hN.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hN.f == 0) {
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
                v139 = NativeSupport.raw(a1, hN.class, hN.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hN.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hN.class, hN.a, arg4);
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
                                    if (v139 == 70) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 213) {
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
        if (hN.class == 0) {
            // goto LABEL_19;
        }
        if (hN.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hN.class, hN.c, arg4);
        v20 = env;
        if (hN.f == 0) {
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
        v139 = NativeSupport.raw(a1, hN.class, hN.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hN.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hN.class, hN.a, arg4);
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
                            case 201:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 205:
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
        if (((int)(NativeSupport.raw(44098, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 44098, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(44099, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 44099, v111);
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
        if (((int)(NativeSupport.raw(44105, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 44105, v114);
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

    // native EA: 0x46ef3a65f7d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hN.a(arg0);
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

    // native EA: 0x46ef3a65fe50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hN.class == 0) {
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
        if (hN.class == 0) {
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
        if (((int)(NativeSupport.raw(44101, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 44101, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(44102, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 44102, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(44103, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 44103, v79);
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
            super.<init>(v86, hN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a661000  (()V)
    // lift confidence: low
    private static void _ba63dac2a59160316bf7208b93ec8ac7() {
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
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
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
            int v114;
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
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v200;
            long v209;
            long v216;
            long v217;
            long v218;
            long v219;
            long v235;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            int v271;
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[2];
            Object[] v276 = new Object[4];
            Object[] v278 = new Object[4];
            Object[] v279 = new Object[21];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v216 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v216 == 0) {
            // goto LABEL_235;
        }
        v216 = v216.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Iy == 0) {
            // goto LABEL_4;
        }
        v216 = odd.Iy(v216);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hN.class == 0) {
            // goto LABEL_4;
        }
        if (hN.a == 0) {
            // goto LABEL_4;
        }
        hN.a = v216;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v216 = 54;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v216 = new Object[(int)v216];
        if (v216 == 0) {
            // goto LABEL_4;
        }
        if (hN.f == 0) {
            // goto LABEL_4;
        }
        hN.f = v216;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v216 = 54;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v216 = new String[(int)v216];
        if (v216 == 0) {
            // goto LABEL_4;
        }
        if (hN.g == 0) {
            // goto LABEL_4;
        }
        hN.g = v216;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hN.a == 0) {
            // goto LABEL_4;
        }
        hN.a();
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
        v218.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hN.class == 0) {
            // goto LABEL_4;
        }
        if (hN.d == 0) {
            // goto LABEL_4;
        }
        hN.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hN.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hN.a ^ 0x4ED0E2CC6D05;
        if (((int)(NativeSupport.raw(44109, v242))) != 0) {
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
            v242 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v242);
            v31 = sub_46EF4360ED20(env, 44109, v51);
        }
        v216 = Cipher.getInstance(v31);
        v217 = (int)(((int)(v216 >>> 32)) >>> 32);
        v217 = 2;
        if (((int)(NativeSupport.raw(44131, v241))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v241 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v241);
            v36 = sub_46EF4360ED20(env, 44131, v54);
        }
        v218.m256i_i64[0] = v36;
        v218.m256i_i64[0] = SecretKeyFactory.getInstance(v218);
        v218.m256i_i32[2] = 8;
        v40 = new byte[8];
        v218.m256i_i64[1] = v40;
        if (v40 != 0) {
            v218.m256i_i64[2] = v40;
            v218.m256i_i32[6] = 0;
            v42 = HIBYTE(hN.a);
            v219 = (int)(((int)(v42 >>> 32)) >>> 32);
            v219 = (byte)v42;
            if ((v218.m256i_i32[6] >= v40.length) || (v218.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v218.m256i_u32[6], 1, v219);
            do {
                v218.m256i_i64[2] = v218.m256i_i64[1];
                v218.m256i_i32[6] = 1;
                v219 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v218.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v218.m256i_i64[1].length;
                if ((v218.m256i_i32[6] >= v59) || (v218.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v219);
                if (0 >= 0xFF) {
                    v271 = *v218.m256i_i8;
                    *v218.m256i_i8 = v271;
                } else {
                    v56 = 0 + 1;
                }
                v218.m256i_i32[4] = ++v46;
                v218.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v218.m256i_i64[2] = new DESKeySpec();
            if (v218.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v218.m256i_u64[2]) = *(v218.m256i_u64[1]);
            v218.m256i_i64[1] = v218.m256i_i64[3];
            v218.m256i_i64[2] = v218.m256i_i64[3];
            v218.m256i_i64[3] = v218.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v218.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v218.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v218.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v218.m256i_i64[0] = v218.m256i_i64[0].generateSecret(v218.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v218.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v218.m256i_i64[2] = v66;
            v218.m256i_i32[6] = 8;
            v218.m256i_i64[3] = new byte[8];
            if (v218.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v218.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v218.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v216 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v216.init(v217);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v216 = 8;
            v71 = new long[8];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v216 = 0;
            if (((int)(NativeSupport.raw(44134, v240))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v240 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v240);
                v73 = sub_46EF4360ED20(env, 44134, v76);
            }
            v216 = sub_46EF4360F510(env, v73);
            v217 = 0;
            v218.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v216 = v73.substring(v217);
            if (((int)(NativeSupport.raw(44138, v239))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v239 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v239);
                v83 = sub_46EF4360ED20(env, 44138, v86);
            }
            if (v216 != 0) {
                v216 = v216.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v217 = 0;
                v218.m256i_i64[0] = v216;
                v218.m256i_i32[2] = 0;
                if (v216 != 0) {
                    if ((v218.m256i_i32[2] < v216.length) && (v218.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v216, 0);
                        v218.m256i_i32[0] = *(v90 + v218.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v216, v90, 2);
                        v218.m256i_i64[0] = ((long)v218.m256i_u32[0]) << 56;
                        v218.m256i_i64[1] = v216;
                        v218.m256i_i32[4] = 1;
                        if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v216, 0);
                            v218.m256i_i32[2] = *(v92 + v218.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v216, v92, 2);
                            v218.m256i_i64[2] = 2;
                            v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 48;
                            v218.m256i_i64[1] = v216;
                            if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v216, 0);
                                v218.m256i_i32[2] = *(v94 + v218.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v216, v94, 2);
                                v218.m256i_i64[2] = 3;
                                v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 40;
                                v218.m256i_i64[1] = v216;
                                if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v216, 0);
                                    v218.m256i_i32[2] = *(v96 + v218.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v216, v96, 2);
                                    v218.m256i_i64[2] = 4;
                                    v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 32;
                                    v218.m256i_i64[1] = v216;
                                    if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v216, 0);
                                        v218.m256i_i32[2] = *(v98 + v218.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v216, v98, 2);
                                        v218.m256i_i64[2] = 5;
                                        v218.m256i_i64[0] = (int)(v218.m256i_i32[2] << 24);
                                        v218.m256i_i64[1] = v216;
                                        if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v216, 0);
                                            v218.m256i_i32[2] = *(v100 + v218.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v216, v100, 2);
                                            v218.m256i_i64[2] = 6;
                                            v218.m256i_i64[0] = v218.m256i_u8[8] << 16;
                                            v218.m256i_i64[1] = v216;
                                            if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v216, 0);
                                                v218.m256i_i32[2] = *(v102 + v218.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v216, v102, 2);
                                                v218.m256i_i64[2] = 7;
                                                v218.m256i_i64[0] = (int)(v218.m256i_i16[4] << 8);
                                                v218.m256i_i64[1] = v216;
                                                if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v216, 0);
                                                    v218.m256i_i32[2] = *(v104 + v218.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v216, v104, 2);
                                                    v218.m256i_i64[0] = v218.m256i_u8[8];
                                                    v218.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v218.m256i_u64[1]) = *v218.m256i_i8;
                                                    v218.m256i_i64[0] = v218.m256i_i64[2];
                                                    v218.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v218.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v235 = v216;
                                                            v218.m256i_i64[2] = v106;
                                                            v218.m256i_i32[6] = 0;
                                                            v219 = (int)(SHIBYTE(v218.m256i_i64[1]));
                                                            v120 = jni_558(env);
                                                            if (v218.m256i_i32[6] >= v120) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v218.m256i_u32[6], 1, v219, String.class);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 1;
                                                            v219 = (int)(SBYTE6(v218.m256i_i64[1]));
                                                            v122 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v219);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 2;
                                                            v219 = (int)(SBYTE5(v218.m256i_i64[1]));
                                                            v124 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v219);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 3;
                                                            v126 = (int)(v218.m256i_i64[1] >>> 32);
                                                            v126 = SBYTE4(v218.m256i_i64[1]);
                                                            v127 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v127) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v126);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 4;
                                                            v129 = v218.m256i_i64[1] >> 24;
                                                            v129 = SBYTE3(v218.m256i_i64[1]);
                                                            v130 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v130) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v129);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 5;
                                                            v132 = v218.m256i_i64[1] >> 16;
                                                            v132 = SBYTE2(v218.m256i_i64[1]);
                                                            v133 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v133) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v132);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 6;
                                                            v135 = v218.m256i_i64[1] >> 8;
                                                            v135 = SBYTE1(v218.m256i_i64[1]);
                                                            v136 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v136) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v135);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 7;
                                                            v219 = (int)(((int)(v218.m256i_i64[1] >>> 32)) >>> 32);
                                                            v219 = (byte)v218.m256i_i64[1];
                                                            v138 = v218.m256i_i64[1].length;
                                                            if ((v218.m256i_i32[6] >= v138) || (v218.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v219);
                                                            v218.m256i_i64[1] = v216;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v218.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218.m256i_i64[1] = v218.m256i_i64[1].doFinal(v218.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v218.m256i_i32[4] = 0;
                                                            if (v218.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v142 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[4] >= v142) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[2] = *(v143 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v143, 2);
                                                            v218.m256i_i64[1] = ((long)v218.m256i_u32[2]) << 56;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 1;
                                                            v144 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v145 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v145, 2);
                                                            v218.m256i_i64[3] = 2;
                                                            v218.m256i_i64[1] = ((long)v218.m256i_u8[16]) << 48;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v146 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v147 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v147, 2);
                                                            v218.m256i_i64[3] = 3;
                                                            v218.m256i_i64[1] = ((long)v218.m256i_u8[16]) << 40;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v148 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v149 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v149, 2);
                                                            v218.m256i_i64[3] = 4;
                                                            v218.m256i_i64[1] = ((long)v218.m256i_u8[16]) << 32;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v150 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v151 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v151, 2);
                                                            v218.m256i_i64[3] = 5;
                                                            v218.m256i_i64[1] = (int)(v218.m256i_i32[4] << 24);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v152 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v153 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v153, 2);
                                                            v218.m256i_i64[3] = 6;
                                                            v218.m256i_i64[1] = v218.m256i_u8[16] << 16;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v154 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v155 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v155, 2);
                                                            v218.m256i_i64[3] = 7;
                                                            v218.m256i_i64[1] = (int)(v218.m256i_i16[8] << 8);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v156 = v218.m256i_i64[1].length;
                                                            if ((v218.m256i_i32[6] >= v156) || (v218.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v157 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v157, 2);
                                                            v218.m256i_i64[3] = 255;
                                                            v218.m256i_i64[1] = v218.m256i_u8[16];
                                                            *(v218.m256i_u64[1]) = *v218.m256i_i8;
                                                            v218.m256i_i64[0] = v218.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v158 = v56 + 1;
                                                            }
                                                            if (v218.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v217) >= v71.length) || (((int)v217) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v217, 1, v218.m256i_i64[0], Cipher.class);
                                                                v216 = 8;
                                                                v217 = v235;
                                                                if (8 < ((int)v235)) {
                                                                    if (v158 == 255) {
                                                                    } else {
                                                                        v56 = v158 + 1;
                                                                    }
                                                                    v217 = 8;
                                                                    v200 = 8 + 8;
                                                                    v218.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(44140, v238))) != 0) {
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
                                                                    v238 = v170.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v172 = NewGlobalRef(v238);
                                                                    v165 = sub_46EF4360ED20(env, 44140, v172);
                                                                }
                                                                v216 = sub_46EF4360F510(env, v165);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v216 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v165) >= v216.length) || (((int)v165) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v165, 1, v218.m256i_i64[0], String.class);
                                                                v216 = 8;
                                                                v217 = v235;
                                                                if (8 >= ((int)v235)) {
                                                                    hN.b = v71;
                                                                    v209 = new ConcurrentHashMap();
                                                                    if (v209 != 0) {
                                                                        if (v209 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        hN.c = v209;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v158 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v158;
                                                            }
                                                            // label LABEL_187:
                                                            v217 = 8;
                                                            v114 = 8 + 8;
                                                            v218.m256i_i32[0] = v114;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v165 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216 = v165.substring(v217);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(44141, v237))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v177 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v237 = v177.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v179 = NewGlobalRef(v237);
                                                                v176 = sub_46EF4360ED20(env, 44141, v179);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v216 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216 = v216.getBytes(v176);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v217 = v107;
                                                            v218.m256i_i64[0] = v216;
                                                            v218.m256i_i32[2] = 0;
                                                            if (v216 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v218.m256i_i32[2] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v182 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[0] = *(v182 + v218.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v216, v182, 2);
                                                            v218.m256i_i64[0] = ((long)v218.m256i_u32[0]) << 56;
                                                            v218.m256i_i64[1] = v216;
                                                            v218.m256i_i32[4] = 1;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v184 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v184 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v184, 2);
                                                            v218.m256i_i64[2] = 2;
                                                            v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 48;
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v186 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v186 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v186, 2);
                                                            v218.m256i_i64[2] = 3;
                                                            v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 40;
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v188 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v188 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v188, 2);
                                                            v218.m256i_i64[2] = 4;
                                                            v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 32;
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v190 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v190 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v190, 2);
                                                            v218.m256i_i64[2] = 5;
                                                            v218.m256i_i64[0] = (int)(v218.m256i_i32[2] << 24);
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v192 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v192 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v192, 2);
                                                            v218.m256i_i64[2] = 6;
                                                            v218.m256i_i64[0] = v218.m256i_u8[8] << 16;
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v194 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v194 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v194, 2);
                                                            v218.m256i_i64[2] = 7;
                                                            v218.m256i_i64[0] = (int)(v218.m256i_i16[4] << 8);
                                                            v218.m256i_i64[1] = v216;
                                                            if ((v218.m256i_i32[4] >= v216.length) || (v218.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v196 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v196 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v196, 2);
                                                            *v218.m256i_i8 = v218.m256i_u8[8] | ((int)v218.m256i_u64[0]);
                                                            *(v218.m256i_u64[1]) = *v218.m256i_i8;
                                                            v218.m256i_i64[0] = v218.m256i_i64[2];
                                                            v218.m256i_i32[2] = 8;
                                                            v218.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v218.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
