package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uF  (readable: NoFall)
// module: No Fall
public class uF extends xC {

    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public uF() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40fd8540  ((La/YW;)V)
    // lift confidence: low
    public void B(YW arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v23;
            long v29;
            long v30;
            long v34;
            byte v36;
            long v38;
            long v43;
            long v44;
            long v48;
            long v53;
            long v58;
            long v59;
            long v63;
            long v66;
            long v72;
            long v73;
            long v79;
            long v81;
            long v82;
            long v88;
            long v90;
            long v96;
            long v98;
            long v104;
            long v107;
            long v109;
            long v115;
            long v117;
            long v118;
            long v124;
            long v125;
            long v127;
            long v129;
            byte v131;
            long v132;
            long v134;
            long v136;
            long v139;
            long v145;
            long v148;
            long v154;
            long v157;
            long v159;
            long v165;
            long v167;
            long v168;
            long v169;
            long v171;
            long v172;
            long v175;
            long v191;
            long v193;
            long v200;
            long v205;
            long v208;
            long v216;
            long v218;
            long v224;
            long v226;
            long v227;
            long v233;
            long v237;
            long v242;
            long v244;
            long v249;
            long v253;
            long v255;
            long v261;
            long v267;
            long v272;
            long v273;
            long v277;
            long v280;
            long v285;
            long v286;
            long v290;
            long v293;
            long v298;
            long v299;
            long v303;
            long v305;
            long v311;
            long v319;
            long v328;
            long v330;
            long v334;
            long v337;
            long v342;
            long v343;
            long v347;
            int v349;
            long v351;
            long v353;
            long v354;
            long v360;
            long v362;
            long v367;
            long v372;
            long v374;
            long v377;
            long v379;
            long v385;
            long v387;
            long v393;
            long v394;
            long v398;
            long v400;
            long v401;
            long v403;
            long v405;
            long v412;
            long v418;
            long v424;
            long v427;
            long v429;
            long v435;
            long v437;
            long v439;
            long v446;
            long v452;
            long v458;
            long v461;
            long v463;
            long v469;
            long v472;
            long v475;
            long v480;
            long v483;
            long v486;
            long v495;
            long v497;
            long v503;
            long v506;
            long v509;
            long v514;
            long v517;
            long v520;
            long v528;
            long v530;
            long v534;
            long v537;
            long v540;
            long v545;
            long v549;
            long v552;
            long v561;
            long v563;
            long v567;
            long v570;
            long v576;
            long v583;
            long v592;
            long v594;
            long v600;
            long v602;
            long v609;
            long v611;
            long v612;
            long v619;
            long v621;
            long v627;
            long v628;
            long v633;
            long v635;
            long v638;
            long v640;
            long v646;
            long v648;
            long v650;
            long v651;
            long v658;
            long v660;
            long v664;
            long v668;
            long v670;
            long v673;
            long v675;
            long v681;
            long v683;
            long v684;
            long v690;
            long v691;
            long v693;
            long v696;
            long v697;
            long v698;
            long v701;
            long v707;
            long v711;
            byte v713;
            long v714;
            long v716;
            long v722;
            long v723;
            long v727;
            long v729;
            long v733;
            long v735;
            long v736;
            long v743;
            long v745;
            long v751;
            long v752;
            long v757;
            long v759;
            long v762;
            long v764;
            long v770;
            long v817;
            long v819;
            long v820;
            long v827;
            long v829;
            long v833;
            long v838;
            long v840;
            long v843;
            long v845;
            long v851;
            long v853;
            long v855;
            long v861;
            long v862;
            long v867;
            long v868;
            long v869;
            long v871;
            long v873;
            long v879;
            long v880;
            long v884;
            long v886;
            long v888;
            long v890;
            long v892;
            long v899;
            long v907;
            long v913;
            long v916;
            long v918;
            long v924;
            long v927;
            long v933;
            long v934;
            long v938;
            byte v940;
            long v941;
            long v944;
            long v952;
            long v954;
            long v961;
            long v966;
            long v974;
            long v976;
            long v982;
            long v984;
            long v989;
            long v990;
            long v995;
            long v997;
            long v998;
            long v1005;
            long v1007;
            long v1011;
            long v1016;
            long v1018;
            long v1021;
            long v1023;
            long v1029;
            long v1031;
            long v1033;
            long v1039;
            long v1040;
            long v1045;
            long v1048;
            long v1050;
            long v1057;
            long v1062;
            long v1068;
            long v1071;
            long v1073;
            long v1079;
            long v1082;
            long v1088;
            long v1089;
            long v1094;
            long v1096;
            long v1117;
            long v1119;
            long v1126;
            long v1133;
            long v1139;
            long v1142;
            long v1144;
            long v1150;
            long v1153;
            long v1159;
            long v1160;
            long v1164;
            double v1166;
            long v1168;
            long v1170;
            long v1172;
            long v1179;
            long v1184;
            long v1193;
            long v1195;
            long v1201;
            long v1203;
            long v1208;
            long v1209;
            byte v1211;
            long v1237;
            long v1239;
            long v1246;
            long v1254;
            long v1267;
            long v1269;
            long v1275;
            long v1277;
            long v1281;
            long v1286;
            long v1287;
            long v1362;
            long v1373;
            long v1375;
            long v1377;
            long v1380;
            long v1384;
            long v1387;
            long v1399;
            long v1400;
            long v1401;
            long v1402;

        if (((int)(NativeSupport.raw(15543, v1399))) == 0) {
            v134 = Object.lookup();
            return;
            v136 = new Class[3];
            v139 = env;
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v145 = MethodType.methodType();
            v1401 = v134.findStatic();
            return;
            v148 = new Class[2];
            v154 = GetStaticObjectField(Long.class);
            v148[0] = v154;
            v148[1] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v134;
            v159[1] = "\u00c8";
            v159[2] = v157;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15543, v165);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(15545, v1399))) != 0) {
            // goto LABEL_16;
        }
        if (Object.class == 0) {
            // goto LABEL_138;
        }
        if (lookup == 0) {
            // goto LABEL_138;
        }
        v167 = Object.lookup();
        // goto LABEL_138;
        v226 = env;
        if (Class.class == 0) {
            // goto LABEL_214;
        }
        v227 = NativeSupport.raw(a1, 3, Class.class, 0);
        v226 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_214;
        }
        NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
        v226 = env;
        if (String.class == 0) {
            // goto LABEL_214;
        }
        NativeSupport.raw(a1, v227, 1, String.class);
        v226 = env;
        if (MethodType.class == 0) {
            // goto LABEL_214;
        }
        NativeSupport.raw(a1, v227, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_138;
        }
        v233 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uF.class == 0) {
            // goto LABEL_138;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_138;
        }
        v237 = env;
        if (self.findStatic == 0) {
            v168 = NativeSupport.raw(a1);
            // goto LABEL_139;
        }
        NativeSupport.raw(a1, "a");
        v167.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Boolean.class == 0) {
            // goto LABEL_138;
        }
        v242 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_330;
        }
        v1400 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v226 = env;
        if (Class.class == 0) {
            // goto LABEL_214;
        }
        v244 = NativeSupport.raw(a1, 3, Class.class, 0);
        v226 = env;
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        NativeSupport.raw(a1, v244, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_138;
        }
        v242 = env;
        if (Long.TYPE == 0) {
            // label LABEL_330:
            v168 = NativeSupport.raw(a1);
            // goto LABEL_139;
        }
        v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v244[1] = v249;
        v244[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_138;
        }
        v253 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        v226 = env;
        if (Object.class == 0) {
            // label LABEL_214:
            v168 = NativeSupport.raw(a1);
            // goto LABEL_139;
        }
        v255 = NativeSupport.raw(a1, 3, Object.class, 0, v244, v233);
        v255[0] = v167;
        v255[1] = "d";
        v255[2] = v253;
        if (InternalUtil.class == 0) {
            // goto LABEL_138;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_138;
        }
        v1399 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_138;
        }
        v1399 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        v261 = NewGlobalRef(v1399);
        v1399 = sub_46EF4360ED20(a1, 15545, v261);
        // label LABEL_16:
        v22 = env;
        if (Object.class == 0) {
            v172 = NativeSupport.raw(a1);
            // goto LABEL_145;
        }
        v23 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v23[0] = self;
        if (Long.class == 0) {
            // goto LABEL_142;
        }
        if (Long.class == 0) {
            // goto LABEL_142;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_142;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        v30 = Long.valueOf();
        v23[2] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_142;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_142;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_142;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_138:
            v168 = NativeSupport.exceptionOccurred();
            // label LABEL_139:
            v171 = env;
            if (Pl.class == 0) {
                // goto LABEL_1188;
            }
            if ((NativeSupport.raw(a1, v168, Pl.class)) == 0) {
                // goto LABEL_1189;
            }
            // goto LABEL_147;
        }
        // label LABEL_142:
        v172 = NativeSupport.exceptionOccurred();
        // label LABEL_145:
        v171 = env;
        if (Pl.class == 0) {
            // goto LABEL_1188;
        }
        if ((NativeSupport.raw(a1, v172, Pl.class)) == 0) {
            // goto LABEL_1189;
        }
        // label LABEL_147:
        if (((int)(NativeSupport.raw(15546, v1399))) == 0) {
            v191 = Object.lookup();
            return;
            v193 = new Class[3];
            v193[0] = MethodHandles.Lookup.class;
            v193[1] = String.class;
            v193[2] = MethodType.class;
            v200 = MethodType.methodType();
            return;
            v191.findStatic();
            return;
            v205 = new Class[3];
            v208 = env;
            NativeSupport.raw(a1, v205, 0, Object.class);
            v205[1] = Long.TYPE;
            v205[2] = Long.TYPE;
            v216 = MethodType.methodType();
            v218 = new Object[3];
            v218[0] = v191;
            v218[1] = "\u00c8";
            v218[2] = v216;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v224 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15546, v224);
        }
        v175 = new Object[3];
        v175[0] = v172;
        // goto LABEL_152;
        v36 = v34.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (v20 != 0) {
            if (v36 == 0) {
                return;
            }
            // goto LABEL_31;
        }
        if (v36 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(15547, v1399))) == 0) {
            v437 = Object.lookup();
            return;
            v439 = new Class[3];
            v439[0] = MethodHandles.Lookup.class;
            v439[1] = String.class;
            v439[2] = MethodType.class;
            v446 = MethodType.methodType();
            v1401 = v437.findStatic();
            return;
            v452 = new Class[2];
            v458 = GetStaticObjectField(Long.class);
            v452[0] = v458;
            v452[1] = Long.TYPE;
            v461 = MethodType.methodType();
            v463 = new Object[3];
            v463[0] = v437;
            v463[1] = "\u00ce";
            v463[2] = v461;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v469 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15547, v469);
        }
        v267 = new Object[2];
        v272 = Long.valueOf();
        v267[0] = v272;
        v273 = Long.valueOf();
        v267[1] = v273;
        v277 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(15548, v1399))) == 0) {
            v1401 = Object.lookup();
            return;
            v506 = new Class[3];
            v509 = env;
            NativeSupport.raw(a1, v506, 0, MethodHandles.Lookup.class);
            v506[1] = String.class;
            v506[2] = MethodType.class;
            v514 = MethodType.methodType();
            return;
            v1402 = v1401.findStatic();
            return;
            v517 = new Class[3];
            v520 = env;
            NativeSupport.raw(a1, v517, 0, Object.class);
            v517[1] = Long.TYPE;
            v517[2] = Long.TYPE;
            v528 = MethodType.methodType();
            v530 = new Object[3];
            v530[0] = v1401;
            v530[1] = "d";
            v530[2] = v528;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v534 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15548, v534);
        }
        v280 = new Object[3];
        v280[0] = v277;
        v285 = Long.valueOf();
        v280[1] = v285;
        v286 = Long.valueOf();
        v280[2] = v286;
        v290 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(15549, v1399))) == 0) {
            v1401 = Object.lookup();
            return;
            v537 = new Class[3];
            v540 = env;
            NativeSupport.raw(a1, v537, 0, MethodHandles.Lookup.class);
            v537[1] = String.class;
            v537[2] = MethodType.class;
            v545 = MethodType.methodType();
            v1400 = v1401.findStatic();
            v549 = new Class[3];
            v552 = env;
            NativeSupport.raw(a1, v549, 0, Object.class);
            v549[1] = Long.TYPE;
            v549[2] = Long.TYPE;
            v561 = MethodType.methodType();
            v563 = new Object[3];
            v563[0] = v1401;
            v563[1] = "d";
            v563[2] = v561;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v567 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15549, v567);
        }
        v293 = new Object[3];
        v293[0] = v290;
        v298 = Long.valueOf();
        v293[1] = v298;
        v299 = Long.valueOf();
        v293[2] = v299;
        v1400 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(15550, v1399))) == 0) {
            v303 = Object.lookup();
            return;
            v305 = new Class[3];
            v305[0] = MethodHandles.Lookup.class;
            v305[1] = String.class;
            v305[2] = MethodType.class;
            v311 = MethodType.methodType();
            return;
            v1402 = v303.findStatic();
            v319 = new Class[3];
            v319[0] = Object.class;
            v319[1] = Long.TYPE;
            v319[2] = Long.TYPE;
            v328 = MethodType.methodType();
            v330 = new Object[3];
            v330[0] = v303;
            v330[1] = "d";
            v330[2] = v328;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v334 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15550, v334);
        }
        v337 = new Object[3];
        v337[0] = v1400;
        v342 = Long.valueOf();
        v337[1] = v342;
        v343 = Long.valueOf();
        v337[2] = v343;
        v347 = InternalUtil.invokeSpread();
        v349 = v347.booleanValue();
        if (((int)(NativeSupport.raw(15552, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_647;
            }
            if (lookup == 0) {
                // goto LABEL_647;
            }
            v351 = Object.lookup();
            // goto LABEL_647;
            v353 = env;
            if (Class.class == 0) {
                // goto LABEL_585;
            }
            v354 = NativeSupport.raw(a1, 3, Class.class, 0);
            v353 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v354, 0, MethodHandles.Lookup.class);
            v353 = env;
            if (String.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v354, 1, String.class);
            v353 = env;
            if (MethodType.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v354, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_647;
            }
            v360 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_647;
            }
            // goto LABEL_647;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_647;
            }
            v362 = env;
            if (self.findStatic == 0) {
                v401 = NativeSupport.raw(a1);
                // goto LABEL_648;
            }
            v1362 = NativeSupport.raw(a1, "a");
            v1401 = v351.findStatic();
            // label LABEL_647:
            v401 = NativeSupport.exceptionOccurred();
            // goto LABEL_648;
            v353 = env;
            if (Class.class == 0) {
                // goto LABEL_585;
            }
            v367 = NativeSupport.raw(a1, 3, Class.class, 0, v1362, v360);
            v353 = env;
            if (Object.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v367, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_647;
            }
            v372 = env;
            if (Long.TYPE == 0) {
                v401 = NativeSupport.raw(a1);
                // goto LABEL_648;
            }
            v374 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v367[1] = v374;
            v367[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_647;
            }
            v377 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_647;
            }
            v353 = env;
            if (Object.class == 0) {
                // label LABEL_585:
                v401 = NativeSupport.raw(a1);
                // goto LABEL_648;
            }
            v379 = NativeSupport.raw(a1, 3, Object.class, 0, v367);
            v379[0] = v351;
            v379[1] = "d";
            v379[2] = v377;
            if (InternalUtil.class == 0) {
                // goto LABEL_647;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_647;
            }
            v1399 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_647;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_647;
            }
            v1399 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_647;
            }
            v385 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15552, v385);
        }
        v353 = env;
        if (Object.class == 0) {
            // goto LABEL_585;
        }
        v387 = NativeSupport.raw(a1, 3, Object.class, 0);
        v387[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_647;
        }
        if (Long.class == 0) {
            // goto LABEL_647;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_647;
        }
        v393 = Long.valueOf();
        v387[1] = v393;
        if (NativeSupport.hasException()) {
            // goto LABEL_647;
        }
        v394 = Long.valueOf();
        v387[2] = v394;
        if (NativeSupport.hasException()) {
            // goto LABEL_647;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_647;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_647;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_647;
        }
        v398 = InternalUtil.invokeSpread();
        v400 = env;
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_647;
        }
        if (DM.class == 0) {
            // goto LABEL_647;
        }
        if ((v398 == 0) || ((v398 instanceof DM) == 0)) {
            return;
        }
        // label LABEL_31:
        if (((int)(NativeSupport.raw(15558, v1399))) == 0) {
            v403 = Object.lookup();
            return;
            v405 = new Class[3];
            v405[0] = MethodHandles.Lookup.class;
            v405[1] = String.class;
            v405[2] = MethodType.class;
            v412 = MethodType.methodType();
            v1401 = v403.findStatic();
            return;
            v418 = new Class[2];
            v424 = GetStaticObjectField(Long.class);
            v418[0] = v424;
            v418[1] = Long.TYPE;
            v427 = MethodType.methodType();
            v429 = new Object[3];
            v429[0] = v403;
            v429[1] = "\u00c8";
            v429[2] = v427;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v435 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15558, v435);
        }
        v38 = new Object[2];
        v43 = Long.valueOf();
        v38[0] = v43;
        v44 = Long.valueOf();
        v38[1] = v44;
        v48 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(15560, v1399))) == 0) {
            v1401 = Object.lookup();
            return;
            v472 = new Class[3];
            v475 = env;
            NativeSupport.raw(a1, v472, 0, MethodHandles.Lookup.class);
            v472[1] = String.class;
            v472[2] = MethodType.class;
            v480 = MethodType.methodType();
            return;
            v1402 = v1401.findStatic();
            v483 = new Class[4];
            v483[0] = Object.class;
            v486 = env;
            NativeSupport.raw(a1, v483, 1, Object.class);
            v483[2] = Long.TYPE;
            v483[3] = Long.TYPE;
            v495 = MethodType.methodType();
            v497 = new Object[3];
            v497[0] = v1401;
            v497[1] = "d";
            v497[2] = v495;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v503 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15560, v503);
        }
        v53 = new Object[4];
        v53[0] = v48;
        v53[1] = uE.class;
        v58 = Long.valueOf();
        v53[2] = v58;
        v59 = Long.valueOf();
        v53[3] = v59;
        v63 = InternalUtil.invokeSpread();
        if ((v63 instanceof uE) == 0) {
            // label LABEL_217:
            // goto LABEL_1144;
        }
        if (((int)(NativeSupport.raw(15563, v1399))) == 0) {
            v1401 = Object.lookup();
            return;
            v570 = new Class[3];
            v570[0] = MethodHandles.Lookup.class;
            v570[1] = String.class;
            v570[2] = MethodType.class;
            v576 = MethodType.methodType();
            v1401 = v1401.findStatic();
            v583 = new Class[3];
            v583[0] = Object.class;
            v583[1] = Long.TYPE;
            v583[2] = Long.TYPE;
            v592 = MethodType.methodType();
            v594 = new Object[3];
            v594[0] = v1401;
            v594[1] = "d";
            v594[2] = v592;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v600 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15563, v600);
        }
        v66 = new Object[3];
        v66[0] = arg0;
        v72 = Long.valueOf();
        v66[1] = v72;
        v73 = Long.valueOf();
        v66[2] = v73;
        v1401 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(15566, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_108;
            }
            if (lookup == 0) {
                // goto LABEL_108;
            }
            v79 = Object.lookup();
            // goto LABEL_108;
            v81 = env;
            v82 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
            v81 = env;
            NativeSupport.raw(a1, v82, 1, String.class);
            v81 = env;
            NativeSupport.raw(a1, v82, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_108;
            }
            v88 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            // goto LABEL_108;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_108;
            }
            v90 = env;
            if (self.findStatic == 0) {
                v132 = NativeSupport.raw(a1);
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, "a");
            v1400 = v79.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (Boolean.class == 0) {
                // goto LABEL_108;
            }
            v96 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_497;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v81 = env;
            v98 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            NativeSupport.raw(a1, v98, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            v96 = env;
            v104 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v98[1] = v104;
            v98[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_108;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v81 = env;
            v109 = NativeSupport.raw(a1, 3, Object.class, 0, v98, v88);
            v109[0] = v79;
            v109[1] = "d";
            v109[2] = v107;
            if (InternalUtil.class == 0) {
                // goto LABEL_108;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_108;
            }
            v1399 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_108;
            }
            v1399 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v115 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15566, v115);
            // goto LABEL_95;
            // goto LABEL_498;
            // label LABEL_497:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_499;
            // label LABEL_498:
            v132 = NativeSupport.raw(a1);
            // label LABEL_499:
            v602 = env;
            if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                if ((v132 instanceof Pl) == 0) {
                    // goto LABEL_1189;
                }
                // goto LABEL_615;
            }
            // goto LABEL_509;
            // goto LABEL_819;
        }
        // label LABEL_95:
        v117 = env;
        if (Object.class == 0) {
            v169 = NativeSupport.raw(a1);
            v602 = env;
            if ((NativeSupport.raw(a1, v169, Pl.class)) == 0) {
                if ((v169 instanceof Pl) == 0) {
                    // goto LABEL_1189;
                }
                // goto LABEL_615;
            }
            // goto LABEL_509;
            // goto LABEL_819;
        }
        v118 = NativeSupport.raw(a1, 3, Object.class, 0, v66);
        v118[0] = v63;
        if (Long.class == 0) {
            // goto LABEL_507;
        }
        if (Long.class == 0) {
            // goto LABEL_507;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_507;
        }
        v124 = Long.valueOf();
        v118[1] = v124;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v125 = Long.valueOf();
        v118[2] = v125;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        // label LABEL_507:
        v169 = NativeSupport.exceptionOccurred();
        v602 = env;
        if ((NativeSupport.raw(a1, v169, Pl.class)) == 0) {
            v707 = env;
            // label LABEL_595:
            v713 = NativeSupport.raw(a1, v169, Pl.class);
            // label LABEL_826:
            if (v713 == 0) {
                // goto LABEL_1189;
            }
            // goto LABEL_615;
        }
        // label LABEL_509:
        if (((int)(NativeSupport.raw(15574, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_761;
            }
            if (lookup == 0) {
                // goto LABEL_761;
            }
            v609 = Object.lookup();
            // goto LABEL_761;
            v611 = env;
            if (Class.class == 0) {
                // goto LABEL_693;
            }
            v612 = NativeSupport.raw(a1, 3, Class.class, 0);
            v611 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_693;
            }
            NativeSupport.raw(a1, v612, 0, MethodHandles.Lookup.class);
            v611 = env;
            if (String.class == 0) {
                // goto LABEL_693;
            }
            NativeSupport.raw(a1, v612, 1, String.class);
            v611 = env;
            if (MethodType.class == 0) {
                // goto LABEL_693;
            }
            NativeSupport.raw(a1, v612, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_761;
            }
            v619 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_761;
            }
            // goto LABEL_761;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_761;
            }
            v621 = env;
            if (self.findStatic == 0) {
                v711 = NativeSupport.raw(a1);
                // label LABEL_824:
                v171 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1188;
                }
                v713 = NativeSupport.raw(a1, v711, Pl.class);
                // goto LABEL_826;
            }
            v1373 = NativeSupport.raw(a1, "a");
            v1400 = v609.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_761:
                v711 = NativeSupport.exceptionOccurred();
                // goto LABEL_824;
            }
            if (Pl.class == 0) {
                // goto LABEL_1124;
            }
            v627 = env;
            if (Class.class == 0) {
                // goto LABEL_593;
            }
            v628 = NativeSupport.raw(a1, 3, Class.class, 0, v1373, v619);
            v627 = env;
            if (Object.class == 0) {
                // goto LABEL_593;
            }
            NativeSupport.raw(a1, v628, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_537;
            }
            v633 = env;
            if (Long.TYPE == 0) {
                v646 = NativeSupport.raw(a1);
                // goto LABEL_594;
            }
            v635 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v628[1] = v635;
            v628[2] = Long.TYPE;
            // label LABEL_537:
            // label LABEL_594:
            v707 = env;
            // goto LABEL_595;
            v627 = env;
            if (Object.class == 0) {
                // label LABEL_593:
                v646 = NativeSupport.raw(a1);
                // goto LABEL_594;
            }
            v640 = NativeSupport.raw(a1, 3, Object.class, 0, v628);
            v640[0] = v609;
            v640[1] = "\u00c8";
            v640[2] = v638;
            if (InternalUtil.class == 0) {
                // goto LABEL_537;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_537;
            }
            v1399 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_537;
            }
            v1399 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            v714 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15574, v714);
        }
        v611 = env;
        v716 = NativeSupport.raw(a1, 3, Object.class, 0);
        v716[0] = v169;
        v722 = Long.valueOf();
        v716[1] = v722;
        v723 = Long.valueOf();
        v716[2] = v723;
        v727 = InternalUtil.invokeSpread();
        v729 = env;
        if (NativeSupport.hasException()) {
            v711 = NativeSupport.raw(a1);
            // goto LABEL_824;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v727 != 0) {
                Throw(v727);
            } else {
                v888 = env;
                if (NullPointerException.class == 0) {
                    v711 = NativeSupport.raw(a1);
                    // goto LABEL_824;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_761;
        // label LABEL_693:
        v711 = NativeSupport.raw(a1);
        // goto LABEL_824;
        // label LABEL_819:
        NativeSupport.raw(a1);
        // goto LABEL_1189;
        v129 = v127.method();
        if (NativeSupport.hasException()) {
            // label LABEL_108:
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_499;
        }
        if (Boolean.class == 0) {
            // goto LABEL_507;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_507;
        }
        v131 = v129.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (v131 != 0) {
            // goto LABEL_1078;
        }
        if (((int)(NativeSupport.raw(15580, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_612;
            }
            if (lookup == 0) {
                // goto LABEL_612;
            }
            v648 = Object.lookup();
            // goto LABEL_612;
            v650 = env;
            if (Class.class == 0) {
                // goto LABEL_578;
            }
            v651 = NativeSupport.raw(a1, 3, Class.class, 0);
            v650 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_578;
            }
            NativeSupport.raw(a1, v651, 0, MethodHandles.Lookup.class);
            v650 = env;
            if (String.class == 0) {
                // goto LABEL_578;
            }
            NativeSupport.raw(a1, v651, 1, String.class);
            v650 = env;
            if (MethodType.class == 0) {
                // goto LABEL_578;
            }
            NativeSupport.raw(a1, v651, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_612;
            }
            v658 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_612;
            }
            // goto LABEL_612;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_612;
            }
            v660 = env;
            if (self.findStatic == 0) {
                v697 = NativeSupport.raw(a1);
                // goto LABEL_613;
            }
            v1375 = NativeSupport.raw(a1, "a");
            v1400 = v648.findStatic();
            // goto LABEL_612;
            v650 = env;
            if (Class.class == 0) {
                // goto LABEL_578;
            }
            v664 = NativeSupport.raw(a1, 2, Class.class, 0, v1375, v658);
            if (Long.class == 0) {
                // goto LABEL_612;
            }
            v668 = env;
            if (Long.TYPE == 0) {
                v697 = NativeSupport.raw(a1);
                // goto LABEL_613;
            }
            v670 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v664[0] = v670;
            v664[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_612;
            }
            v673 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_612;
            }
            v650 = env;
            if (Object.class == 0) {
                // label LABEL_578:
                v697 = NativeSupport.raw(a1);
                // goto LABEL_613;
            }
            v675 = NativeSupport.raw(a1, 3, Object.class, 0, v664);
            v675[0] = v648;
            v675[1] = "\u00ce";
            v675[2] = v673;
            if (InternalUtil.class == 0) {
                // goto LABEL_612;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_612;
            }
            v1399 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_612;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_612;
            }
            v1399 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_612;
            }
            v681 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15580, v681);
        }
        v683 = env;
        if (Object.class == 0) {
            v698 = NativeSupport.raw(a1);
            // goto LABEL_580;
        }
        v684 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_579;
        }
        if (Long.class == 0) {
            // goto LABEL_579;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_579;
        }
        v690 = Long.valueOf();
        v684[0] = v690;
        if (NativeSupport.hasException()) {
            // goto LABEL_612;
        }
        v691 = Long.valueOf();
        v684[1] = v691;
        if (NativeSupport.hasException()) {
            // goto LABEL_612;
        }
        // label LABEL_579:
        v698 = NativeSupport.exceptionOccurred();
        // label LABEL_580:
        v602 = env;
        if (Pl.class == 0) {
            // goto LABEL_819;
        }
        if ((NativeSupport.raw(a1, v698, Pl.class)) == 0) {
            v701 = env;
            // goto LABEL_740;
        }
        // label LABEL_615:
        if (((int)(NativeSupport.raw(15583, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_948;
            }
            if (lookup == 0) {
                // goto LABEL_948;
            }
            v733 = Object.lookup();
            // goto LABEL_948;
            v735 = env;
            if (Class.class == 0) {
                // goto LABEL_754;
            }
            v736 = NativeSupport.raw(a1, 3, Class.class, 0);
            v735 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_754;
            }
            NativeSupport.raw(a1, v736, 0, MethodHandles.Lookup.class);
            v735 = env;
            if (String.class == 0) {
                // goto LABEL_754;
            }
            NativeSupport.raw(a1, v736, 1, String.class);
            v735 = env;
            if (MethodType.class == 0) {
                // goto LABEL_754;
            }
            NativeSupport.raw(a1, v736, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_948;
            }
            v743 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_948;
            }
            // goto LABEL_948;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_948;
            }
            v745 = env;
            v1377 = NativeSupport.raw(a1, "a");
            v1400 = v733.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_948:
                v869 = NativeSupport.exceptionOccurred();
                // goto LABEL_949;
            }
            if (Pl.class == 0) {
                // goto LABEL_1124;
            }
            v751 = env;
            if (Class.class == 0) {
                // goto LABEL_646;
            }
            v752 = NativeSupport.raw(a1, 3, Class.class, 0, v1377, v743);
            v751 = env;
            if (Object.class == 0) {
                // goto LABEL_646;
            }
            NativeSupport.raw(a1, v752, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_643;
            }
            v757 = env;
            if (Long.TYPE == 0) {
                v770 = NativeSupport.raw(a1);
                // goto LABEL_739;
            }
            v759 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v752[1] = v759;
            v752[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_643;
            }
            v762 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_643;
            }
            v751 = env;
            if (Object.class == 0) {
                // label LABEL_646:
                v770 = NativeSupport.raw(a1);
                // goto LABEL_739;
            }
            v764 = NativeSupport.raw(a1, 3, Object.class, 0, v752);
            v764[0] = v733;
            v764[1] = "\u00c8";
            v764[2] = v762;
            // label LABEL_643:
            v770 = NativeSupport.exceptionOccurred();
            // label LABEL_739:
            v701 = env;
            // label LABEL_740:
            if ((NativeSupport.raw(a1, v770, Pl.class)) == 0) {
                // goto LABEL_1189;
            }
            // goto LABEL_951;
            v871 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15583, v871);
        }
        v735 = env;
        v873 = NativeSupport.raw(a1, 3, Object.class, 0);
        v873[0] = v698;
        v879 = Long.valueOf();
        v873[1] = v879;
        v880 = Long.valueOf();
        v873[2] = v880;
        v884 = InternalUtil.invokeSpread();
        v886 = env;
        if (NativeSupport.hasException()) {
            v869 = NativeSupport.raw(a1);
            // goto LABEL_949;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v884 != 0) {
                Throw(v884);
            } else {
                v1096 = env;
                if (NullPointerException.class == 0) {
                    v869 = NativeSupport.raw(a1);
                    // goto LABEL_949;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_948;
        // label LABEL_754:
        v869 = NativeSupport.raw(a1);
        // goto LABEL_949;
        v1400 = v693.method();
        v696 = env;
        if (NativeSupport.hasException()) {
            v697 = NativeSupport.raw(a1);
            // label LABEL_613:
            v602 = env;
            if (Pl.class == 0) {
                // goto LABEL_819;
            }
            if ((NativeSupport.raw(a1, v697, Pl.class)) == 0) {
                if ((v697 instanceof Pl) == 0) {
                    // goto LABEL_1189;
                }
                // goto LABEL_951;
            }
            // goto LABEL_615;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_612:
            v697 = NativeSupport.exceptionOccurred();
            // goto LABEL_613;
        }
        if (((int)(NativeSupport.raw(15586, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_806;
            }
            if (lookup == 0) {
                // goto LABEL_806;
            }
            v817 = Object.lookup();
            // goto LABEL_806;
            v819 = env;
            if (Class.class == 0) {
                // goto LABEL_807;
            }
            v820 = NativeSupport.raw(a1, 3, Class.class, 0);
            v819 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_807;
            }
            NativeSupport.raw(a1, v820, 0, MethodHandles.Lookup.class);
            v819 = env;
            if (String.class == 0) {
                // goto LABEL_807;
            }
            NativeSupport.raw(a1, v820, 1, String.class);
            v819 = env;
            if (MethodType.class == 0) {
                // goto LABEL_807;
            }
            NativeSupport.raw(a1, v820, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_806;
            }
            v827 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_806;
            }
            // goto LABEL_806;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_806;
            }
            v829 = env;
            if (self.findStatic == 0) {
                // goto LABEL_813;
            }
            v1380 = NativeSupport.raw(a1, "a");
            v1402 = v817.findStatic();
            // goto LABEL_806;
            v819 = env;
            if (Class.class == 0) {
                // goto LABEL_807;
            }
            v833 = NativeSupport.raw(a1, 3, Class.class, 0, v1380, v827);
            v819 = env;
            if (Object.class == 0) {
                // goto LABEL_807;
            }
            NativeSupport.raw(a1, v833, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_806;
            }
            v838 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_812;
            }
            v840 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v833[1] = v840;
            v833[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_806;
            }
            v843 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_806;
            }
            v819 = env;
            if (Object.class == 0) {
                // goto LABEL_807;
            }
            v845 = NativeSupport.raw(a1, 3, Object.class, 0, v833);
            v845[0] = v817;
            v845[1] = "d";
            v845[2] = v843;
            if (InternalUtil.class == 0) {
                // goto LABEL_806;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_806;
            }
            v1399 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_806;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_806;
            }
            v1399 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_806;
            }
            v851 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15586, v851);
        }
        v853 = env;
        if (Object.class == 0) {
            // label LABEL_818:
            v941 = NativeSupport.raw(a1);
            // label LABEL_809:
            v602 = env;
            if ((NativeSupport.raw(a1, v941, Pl.class)) == 0) {
                v944 = env;
                // label LABEL_1128:
                v1211 = NativeSupport.raw(a1, v941, Pl.class);
                // label LABEL_1129:
                if (v1211 == 0) {
                    // goto LABEL_1189;
                }
                // goto LABEL_1155;
            }
            // goto LABEL_951;
            // goto LABEL_819;
        }
        v855 = NativeSupport.raw(a1, 3, Object.class, 0, v684);
        v855[0] = v1400;
        if (Long.class == 0) {
            // goto LABEL_808;
        }
        if (Long.class == 0) {
            // goto LABEL_808;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_808;
        }
        v861 = Long.valueOf();
        v855[1] = v861;
        if (NativeSupport.hasException()) {
            // goto LABEL_806;
        }
        v862 = Long.valueOf();
        v855[2] = v862;
        if (NativeSupport.hasException()) {
            // goto LABEL_806;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_808;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_808;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_808;
        }
        v1400 = InternalUtil.invokeSpread();
        v867 = env;
        if (NativeSupport.hasException()) {
            v868 = NativeSupport.raw(a1);
            // goto LABEL_814;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_806;
        }
        if (((int)(NativeSupport.raw(15654, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_806;
            }
            if (lookup == 0) {
                // goto LABEL_806;
            }
            v890 = Object.lookup();
            // goto LABEL_806;
            v819 = env;
            if (Class.class == 0) {
                // goto LABEL_807;
            }
            v892 = NativeSupport.raw(a1, 3, Class.class, 0);
            v819 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_807;
            }
            NativeSupport.raw(a1, v892, 0, MethodHandles.Lookup.class);
            v819 = env;
            if (String.class == 0) {
                // goto LABEL_807;
            }
            NativeSupport.raw(a1, v892, 1, String.class);
            v819 = env;
            if (MethodType.class == 0) {
                // goto LABEL_807;
            }
            NativeSupport.raw(a1, v892, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_806;
            }
            v899 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_806;
            }
            // goto LABEL_806;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_806;
            }
            v829 = env;
            NativeSupport.raw(a1, "a");
            v1402 = v890.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_806;
            }
            if (Boolean.class == 0) {
                // goto LABEL_806;
            }
            v838 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v819 = env;
            v907 = NativeSupport.raw(a1, 3, Class.class, 0);
            v819 = env;
            NativeSupport.raw(a1, v907, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_806;
            }
            v838 = env;
            v913 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v907[1] = v913;
            v907[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_806;
            }
            v916 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_806;
            }
            v819 = env;
            v918 = NativeSupport.raw(a1, 3, Object.class, 0, v907, v899);
            v918[0] = v890;
            v918[1] = "d";
            v918[2] = v916;
            if (InternalUtil.class == 0) {
                // goto LABEL_806;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_806;
            }
            v1399 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_806;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_806;
            }
            v1399 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_806;
            }
            v924 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15654, v924);
            // goto LABEL_793;
            // goto LABEL_807;
            // goto LABEL_812;
            // label LABEL_807:
            v868 = NativeSupport.raw(a1);
            // goto LABEL_814;
            // label LABEL_812:
            v868 = NativeSupport.raw(a1);
            // goto LABEL_814;
            // label LABEL_813:
            v868 = NativeSupport.raw(a1);
            // label LABEL_814:
            v602 = env;
            if ((NativeSupport.raw(a1, v868, Pl.class)) == 0) {
                if ((v868 instanceof Pl) == 0) {
                    // goto LABEL_1189;
                }
                // goto LABEL_1155;
            }
            // goto LABEL_951;
            // goto LABEL_819;
        }
        // label LABEL_793:
        v853 = env;
        if (Object.class == 0) {
            // goto LABEL_818;
        }
        v927 = NativeSupport.raw(a1, 3, Object.class, 0, v855);
        v927[0] = v1400;
        if (Long.class == 0) {
            // goto LABEL_808;
        }
        if (Long.class == 0) {
            // goto LABEL_808;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_808;
        }
        v933 = Long.valueOf();
        v927[1] = v933;
        if (NativeSupport.hasException()) {
            // goto LABEL_806;
        }
        v934 = Long.valueOf();
        v927[2] = v934;
        if (NativeSupport.hasException()) {
            // goto LABEL_806;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_808;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_808;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_808;
        }
        v938 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_806:
            v868 = NativeSupport.exceptionOccurred();
            // goto LABEL_814;
        }
        // label LABEL_808:
        v941 = NativeSupport.exceptionOccurred();
        // goto LABEL_809;
        v940 = v938.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_806;
        }
        if (v940 != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(15662, v1399))) == 0) {
            v952 = Object.lookup();
            return;
            v954 = new Class[3];
            v954[0] = MethodHandles.Lookup.class;
            v954[1] = String.class;
            v954[2] = MethodType.class;
            v961 = MethodType.methodType();
            return;
            v1400 = v952.findStatic();
            return;
            v966 = new Class[2];
            v966[0] = Long.TYPE;
            v966[1] = Long.TYPE;
            v974 = MethodType.methodType();
            v976 = new Object[3];
            v976[0] = v952;
            v976[1] = "\u00ce";
            v976[2] = v974;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v982 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15662, v982);
        }
        v984 = new Object[2];
        v989 = Long.valueOf();
        v984[0] = v989;
        v990 = Long.valueOf();
        v984[1] = v990;
        v1400 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(15664, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_1014;
            }
            if (lookup == 0) {
                // goto LABEL_1014;
            }
            v995 = Object.lookup();
            // goto LABEL_1014;
            v997 = env;
            if (Class.class == 0) {
                // goto LABEL_1015;
            }
            v998 = NativeSupport.raw(a1, 3, Class.class, 0);
            v997 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v998, 0, MethodHandles.Lookup.class);
            v997 = env;
            if (String.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v998, 1, String.class);
            v997 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v998, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1014;
            }
            v1005 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            // goto LABEL_1014;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1014;
            }
            v1007 = env;
            if (self.findStatic == 0) {
                // goto LABEL_1016;
            }
            v1384 = NativeSupport.raw(a1, "a");
            v1402 = v995.findStatic();
            // goto LABEL_1014;
            v997 = env;
            if (Class.class == 0) {
                // goto LABEL_1015;
            }
            v1011 = NativeSupport.raw(a1, 3, Class.class, 0, v1384, v1005);
            v997 = env;
            if (Object.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v1011, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_1014;
            }
            v1016 = env;
            if (Long.TYPE == 0) {
                // label LABEL_1017:
                v1094 = NativeSupport.raw(a1);
                // label LABEL_1018:
                v1168 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_1189;
                }
                if ((NativeSupport.raw(a1, v1094, Pl.class)) == 0) {
                    // goto LABEL_1189;
                }
                // goto LABEL_1020;
            }
            v1018 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1011[1] = v1018;
            v1011[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1014;
            }
            v1021 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            v997 = env;
            if (Object.class == 0) {
                // goto LABEL_1015;
            }
            v1023 = NativeSupport.raw(a1, 3, Object.class, 0, v1011);
            v1023[0] = v995;
            v1023[1] = "d";
            v1023[2] = v1021;
            if (InternalUtil.class == 0) {
                // goto LABEL_1014;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1014;
            }
            v1399 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1014;
            }
            v1399 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            v1029 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15664, v1029);
        }
        v1031 = env;
        if (Object.class == 0) {
            v169 = NativeSupport.raw(a1);
            v171 = env;
            if (Pl.class == 0) {
                // goto LABEL_1188;
            }
            if ((NativeSupport.raw(a1, v169, Pl.class)) == 0) {
                // goto LABEL_1189;
            }
            // label LABEL_1020:
            if (((int)(NativeSupport.raw(15676, v1399))) == 0) {
                v1170 = Object.lookup();
                return;
                v1172 = new Class[3];
                v1172[0] = MethodHandles.Lookup.class;
                v1172[1] = String.class;
                v1172[2] = MethodType.class;
                v1179 = MethodType.methodType();
                return;
                v1400 = v1170.findStatic();
                return;
                v1184 = new Class[3];
                v1184[0] = Object.class;
                v1184[1] = Long.TYPE;
                v1184[2] = Long.TYPE;
                v1193 = MethodType.methodType();
                v1195 = new Object[3];
                v1195[0] = v1170;
                v1195[1] = "\u00c8";
                v1195[2] = v1193;
                v1399 = InternalUtil.invokeMethodHandle();
                v1399 = InternalUtil.spreadOf();
                v1201 = NewGlobalRef(v1399);
                v1399 = sub_46EF4360ED20(a1, 15676, v1201);
            }
            v1203 = new Object[3];
            v1203[0] = v169;
            v1208 = Long.valueOf();
            v1203[1] = v1208;
            v1209 = Long.valueOf();
            v1203[2] = v1209;
            // goto LABEL_155;
        }
        v1033 = NativeSupport.raw(a1, 3, Object.class, 0, v984);
        v1033[0] = v1400;
        if (Long.class == 0) {
            // goto LABEL_1014;
        }
        if (Long.class == 0) {
            // goto LABEL_1014;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1014;
        }
        v1039 = Long.valueOf();
        v1033[1] = v1039;
        if (NativeSupport.hasException()) {
            // goto LABEL_1014;
        }
        v1040 = Long.valueOf();
        v1033[2] = v1040;
        if (NativeSupport.hasException()) {
            // goto LABEL_1014;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1014;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1014;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1014;
        }
        v1400 = InternalUtil.invokeSpread();
        v1045 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_945:
            v1094 = NativeSupport.raw(a1);
            // goto LABEL_1018;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_1014;
        }
        if (((int)(NativeSupport.raw(15667, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_1014;
            }
            if (lookup == 0) {
                // goto LABEL_1014;
            }
            v1048 = Object.lookup();
            // goto LABEL_1014;
            v997 = env;
            if (Class.class == 0) {
                // goto LABEL_1015;
            }
            v1050 = NativeSupport.raw(a1, 3, Class.class, 0);
            v997 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v1050, 0, MethodHandles.Lookup.class);
            v997 = env;
            if (String.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v1050, 1, String.class);
            v997 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v1050, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1014;
            }
            v1057 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            // goto LABEL_1014;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1014;
            }
            v1007 = env;
            if (self.findStatic == 0) {
                // goto LABEL_1016;
            }
            v1387 = NativeSupport.raw(a1, "a");
            v1402 = v1048.findStatic();
            // goto LABEL_1014;
            v997 = env;
            if (Class.class == 0) {
                // goto LABEL_1015;
            }
            v1062 = NativeSupport.raw(a1, 3, Class.class, 0, v1387, v1057);
            v997 = env;
            if (Object.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v1062, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_1014;
            }
            v1016 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_1017;
            }
            v1068 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1062[1] = v1068;
            v1062[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1014;
            }
            v1071 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            v997 = env;
            if (Object.class == 0) {
                // goto LABEL_1015;
            }
            v1073 = NativeSupport.raw(a1, 3, Object.class, 0, v1062);
            v1073[0] = v1048;
            v1073[1] = "d";
            v1073[2] = v1071;
            if (InternalUtil.class == 0) {
                // goto LABEL_1014;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1014;
            }
            v1399 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1014;
            }
            v1399 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            v1079 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15667, v1079);
        }
        v997 = env;
        if (Object.class == 0) {
            // label LABEL_1015:
            v1094 = NativeSupport.raw(a1);
            // goto LABEL_1018;
        }
        v1082 = NativeSupport.raw(a1, 3, Object.class, 0, v1033);
        v1082[0] = v1400;
        if (Long.class == 0) {
            // goto LABEL_1014;
        }
        if (Long.class == 0) {
            // goto LABEL_1014;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1014;
        }
        v1088 = Long.valueOf();
        v1082[1] = v1088;
        if (NativeSupport.hasException()) {
            // goto LABEL_1014;
        }
        v1089 = Long.valueOf();
        v1082[2] = v1089;
        if (NativeSupport.hasException()) {
            // goto LABEL_1014;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1014;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1014;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1014;
        }
        v1400 = InternalUtil.invokeSpread();
        v1045 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_945;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_1014;
        }
        if (((int)(NativeSupport.raw(15671, v1399))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_1014;
            }
            if (lookup == 0) {
                // goto LABEL_1014;
            }
            v1117 = Object.lookup();
            // goto LABEL_1014;
            v997 = env;
            if (Class.class == 0) {
                // goto LABEL_1015;
            }
            v1119 = NativeSupport.raw(a1, 3, Class.class, 0);
            v997 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v1119, 0, MethodHandles.Lookup.class);
            v997 = env;
            if (String.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v1119, 1, String.class);
            v997 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v1119, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1014;
            }
            v1126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            // goto LABEL_1014;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1014;
            }
            v1007 = env;
            NativeSupport.raw(a1, "a");
            v1402 = v1117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            if (Double.class == 0) {
                // goto LABEL_1014;
            }
            v1016 = env;
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v997 = env;
            if (Class.class == 0) {
                // goto LABEL_1015;
            }
            v1133 = NativeSupport.raw(a1, 3, Class.class, 0);
            v997 = env;
            if (Object.class == 0) {
                // goto LABEL_1015;
            }
            NativeSupport.raw(a1, v1133, 0, Object.class);
            v1016 = env;
            v1139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1133[1] = v1139;
            v1133[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1014;
            }
            v1142 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            v997 = env;
            if (Object.class == 0) {
                // goto LABEL_1015;
            }
            v1144 = NativeSupport.raw(a1, 3, Object.class, 0, v1133, v1126);
            v1144[0] = v1117;
            v1144[1] = "\u00d3";
            v1144[2] = v1142;
            if (InternalUtil.class == 0) {
                // goto LABEL_1014;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1014;
            }
            v1399 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1014;
            }
            v1399 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1014;
            }
            v1150 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15671, v1150);
            // goto LABEL_1001;
            // goto LABEL_1017;
            // label LABEL_1014:
            v1094 = NativeSupport.exceptionOccurred();
            // goto LABEL_1018;
            // goto LABEL_1017;
            // label LABEL_1016:
            v1094 = NativeSupport.raw(a1);
            // goto LABEL_1018;
        }
        // label LABEL_1001:
        v997 = env;
        if (Object.class == 0) {
            // goto LABEL_1015;
        }
        v1153 = NativeSupport.raw(a1, 3, Object.class, 0, v1082);
        v1153[0] = v1400;
        if (Long.class == 0) {
            // goto LABEL_1014;
        }
        if (Long.class == 0) {
            // goto LABEL_1014;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1014;
        }
        v1159 = Long.valueOf();
        v1153[1] = v1159;
        if (NativeSupport.hasException()) {
            // goto LABEL_1014;
        }
        v1160 = Long.valueOf();
        v1153[2] = v1160;
        if (NativeSupport.hasException()) {
            // goto LABEL_1014;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1014;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1014;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1014;
        }
        v1164 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_1014;
        }
        if (Double.class == 0) {
            // goto LABEL_1014;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_1014;
        }
        v1166 = v1164.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_1014;
        }
        if (v1166 > (-0.5)) {
            return;
        }
        // label LABEL_1078:
        if ((v169 instanceof DM) == 0) {
            // goto LABEL_1144;
        }
        if (((int)(NativeSupport.raw(15678, v1399))) == 0) {
            v1237 = Object.lookup();
            return;
            v1239 = new Class[3];
            v1239[0] = MethodHandles.Lookup.class;
            v1239[1] = String.class;
            v1239[2] = MethodType.class;
            v1246 = MethodType.methodType();
            return;
            v1400 = v1237.findStatic();
            v1254 = new Class[4];
            v1254[0] = Object.class;
            v1254[1] = Boolean.TYPE;
            v1254[2] = Long.TYPE;
            v1254[3] = Long.TYPE;
            v1267 = MethodType.methodType();
            v1269 = new Object[3];
            v1269[0] = v1237;
            v1269[1] = "d";
            v1269[2] = v1267;
            v1399 = InternalUtil.invokeMethodHandle();
            v1399 = InternalUtil.spreadOf();
            v1275 = NewGlobalRef(v1399);
            v1399 = sub_46EF4360ED20(a1, 15678, v1275);
        }
        v1277 = new Object[4];
        v1277[0] = v169;
        v1281 = Boolean.valueOf();
        v1277[1] = v1281;
        v1286 = Long.valueOf();
        v1277[2] = v1286;
        v1287 = Long.valueOf();
        v1277[3] = v1287;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40fe72c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40fe72d0  ((JJ)I)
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
        if (uF.class == 0) {
            // goto LABEL_138;
        }
        if (uF.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uF.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uF.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uF.d[0] != 0) {
            // goto LABEL_7;
        }
        if (uF.class == 0) {
            // goto LABEL_138;
        }
        if (uF.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uF.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uF.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uF.c[0] != 0) && ((uF.c[0] instanceof String) != 0)) {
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
                    v62 = ((-31) + ((v5 >> 35) & 0x7F)) + ((((-31) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uF.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uF.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uF.c[0].toCharArray();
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
                        if (uF.class == 0) {
                            break;
                        }
                        if (uF.d == 0) {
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
                        if (uF.d == 0) {
                            // goto LABEL_135;
                        }
                        uF.d[(int)v6] = v50;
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

    // native EA: 0x46ef40fe82f0  (()V)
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
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            Object[] v208 = new Object[37];
            Object[] v224 = new Object[3];
            Object[] v227 = new Object[3];
            Object[] v229 = new Object[4];
            Object[] v231 = new Object[5];
            Object[] v234 = new Object[5];
            Object[] v237 = new Object[5];
            Object[] v239 = new Object[8];
            Object[] v242 = new Object[8];
            Object[] v245 = new Object[8];
            Object[] v248 = new Object[4];
            Object[] v249 = new Object[4];
            Object[] v250 = new Object[6];
            Object[] v251 = new Object[6];
            Object[] v252 = new Object[6];
            Object[] v253 = new Object[6];
            Object[] v254 = new Object[6];
            Object[] v255 = new Object[6];
            Object[] v256 = new Object[6];
            Object[] v257 = new Object[6];
            Object[] v258 = new Object[11];

        if (((int)(NativeSupport.raw(15553, v207))) != 0) {
            if (uF.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x600001003B000D);
            v207 = v35.intern();
            v37 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(env, 15553, v37);
            if (uF.c != 0) {
                // label LABEL_7:
                uF.c[0] = v207;
                if (((int)(NativeSupport.raw(15554, v206))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x30003005F0044);
                    v206 = v39.intern();
                    v41 = NewGlobalRef(v206);
                    v206 = sub_46EF4360ED20(env, 15554, v41);
                }
                uF.c[1] = v206;
                if (((int)(NativeSupport.raw(15556, v205))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x470074001F005A);
                    v205 = v42.intern();
                    v44 = NewGlobalRef(v205);
                    v205 = sub_46EF4360ED20(env, 15556, v44);
                }
                uF.c[2] = v205;
                if (((int)(NativeSupport.raw(15557, v204))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x2900020035006C);
                    v204 = v45.intern();
                    v47 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(env, 15557, v47);
                }
                uF.c[3] = v204;
                uF.c[4] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(15559, v203))) != 0) {
                    if (uF.d != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v203 = v48.intern();
                    v50 = NewGlobalRef(v203);
                    v203 = sub_46EF4360ED20(env, 15559, v50);
                    if (uF.d != 0) {
                        // label LABEL_26:
                        uF.d[4] = v203;
                        if (((int)(NativeSupport.raw(15561, v202))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x80019007C0006);
                            v202 = v51.intern();
                            v53 = NewGlobalRef(v202);
                            v202 = sub_46EF4360ED20(env, 15561, v53);
                        }
                        uF.c[5] = v202;
                        if (((int)(NativeSupport.raw(15562, v201))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v201 = v54.intern();
                            v56 = NewGlobalRef(v201);
                            v201 = sub_46EF4360ED20(env, 15562, v56);
                        }
                        uF.c[6] = v201;
                        if (((int)(NativeSupport.raw(15564, v200))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x45006600490032);
                            v200 = v57.intern();
                            v59 = NewGlobalRef(v200);
                            v200 = sub_46EF4360ED20(env, 15564, v59);
                        }
                        uF.c[7] = v200;
                        uF.c[8] = Void.TYPE;
                        if (((int)(NativeSupport.raw(15565, v199))) != 0) {
                            if (uF.d != 0) {
                                // label LABEL_45:
                                uF.d[8] = v199;
                                if (((int)(NativeSupport.raw(15567, v198))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x68001D00320060);
                                    v198 = v63.intern();
                                    v65 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 15567, v65);
                                }
                                uF.c[9] = v198;
                                if (((int)(NativeSupport.raw(15568, v197))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x7A002600050008);
                                    v197 = v66.intern();
                                    v68 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 15568, v68);
                                }
                                uF.c[10] = v197;
                                if (((int)(NativeSupport.raw(15569, v196))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x5F00380060003C);
                                    v196 = v69.intern();
                                    v71 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 15569, v71);
                                }
                                uF.c[11] = v196;
                                if (((int)(NativeSupport.raw(15570, v195))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x5300290049004A);
                                    v195 = v72.intern();
                                    v74 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 15570, v74);
                                }
                                uF.c[12] = v195;
                                if (((int)(NativeSupport.raw(15571, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x200390002001C);
                                    v194 = v75.intern();
                                    v77 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 15571, v77);
                                }
                                uF.c[13] = v194;
                                if (((int)(NativeSupport.raw(15572, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x51007E0047002D);
                                    v193 = v78.intern();
                                    v80 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 15572, v80);
                                }
                                uF.c[14] = v193;
                                if (((int)(NativeSupport.raw(15573, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x42006300170048);
                                    v192 = v81.intern();
                                    v83 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 15573, v83);
                                }
                                uF.c[15] = v192;
                                uF.c[16] = Double.TYPE;
                                if (((int)(NativeSupport.raw(15575, v191))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v92 = NativeSupport.newString(stack);
                                    v191 = v92.intern();
                                    v94 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 15575, v94);
                                }
                                if (uF.d != 0) {
                                    uF.d[16] = v191;
                                    if (((int)(NativeSupport.raw(15576, v190))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x3E00160064005C);
                                        v190 = v96.intern();
                                        v98 = NewGlobalRef(v190);
                                        v190 = sub_46EF4360ED20(env, 15576, v98);
                                    }
                                    uF.c[17] = v190;
                                    if (((int)(NativeSupport.raw(15577, v189))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v189 = v100.intern();
                                        v102 = NewGlobalRef(v189);
                                        v189 = sub_46EF4360ED20(env, 15577, v102);
                                    }
                                    uF.c[18] = v189;
                                    if (((int)(NativeSupport.raw(15578, v188))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x66005F0051007A);
                                        v188 = v104.intern();
                                        v106 = NewGlobalRef(v188);
                                        v188 = sub_46EF4360ED20(env, 15578, v106);
                                    }
                                    uF.c[19] = v188;
                                    if (((int)(NativeSupport.raw(15579, v187))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v187 = v108.intern();
                                        v110 = NewGlobalRef(v187);
                                        v187 = sub_46EF4360ED20(env, 15579, v110);
                                    }
                                    uF.c[20] = v187;
                                    if (((int)(NativeSupport.raw(15581, v186))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v186 = v112.intern();
                                        v114 = NewGlobalRef(v186);
                                        v186 = sub_46EF4360ED20(env, 15581, v114);
                                    }
                                    uF.c[21] = v186;
                                    if (((int)(NativeSupport.raw(15582, v185))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v185 = v116.intern();
                                        v118 = NewGlobalRef(v185);
                                        v185 = sub_46EF4360ED20(env, 15582, v118);
                                    }
                                    uF.c[22] = v185;
                                    if (((int)(NativeSupport.raw(15584, v184))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v184 = v120.intern();
                                        v122 = NewGlobalRef(v184);
                                        v184 = sub_46EF4360ED20(env, 15584, v122);
                                    }
                                    uF.c[23] = v184;
                                    if (((int)(NativeSupport.raw(15585, v183))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v183 = v124.intern();
                                        v126 = NewGlobalRef(v183);
                                        v183 = sub_46EF4360ED20(env, 15585, v126);
                                    }
                                    uF.c[24] = v183;
                                    if (((int)(NativeSupport.raw(15587, v182))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v182 = v128.intern();
                                        v130 = NewGlobalRef(v182);
                                        v182 = sub_46EF4360ED20(env, 15587, v130);
                                    }
                                    uF.c[25] = v182;
                                    if (((int)(NativeSupport.raw(15588, v181))) != 0) {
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
                                        v181 = v132.intern();
                                        v134 = NewGlobalRef(v181);
                                        v181 = sub_46EF4360ED20(env, 15588, v134);
                                    }
                                    uF.c[26] = v181;
                                    if (((int)(NativeSupport.raw(15589, v180))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v180 = v136.intern();
                                        v138 = NewGlobalRef(v180);
                                        v180 = sub_46EF4360ED20(env, 15589, v138);
                                    }
                                    uF.c[27] = v180;
                                    if (((int)(NativeSupport.raw(15593, v179))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v179 = v140.intern();
                                        v142 = NewGlobalRef(v179);
                                        v179 = sub_46EF4360ED20(env, 15593, v142);
                                    }
                                    uF.c[28] = v179;
                                    if (((int)(NativeSupport.raw(15594, v178))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v178 = v144.intern();
                                        v146 = NewGlobalRef(v178);
                                        v178 = sub_46EF4360ED20(env, 15594, v146);
                                    }
                                    uF.c[29] = v178;
                                    if (((int)(NativeSupport.raw(15597, v177))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v177 = v148.intern();
                                        v150 = NewGlobalRef(v177);
                                        v177 = sub_46EF4360ED20(env, 15597, v150);
                                    }
                                    uF.c[30] = v177;
                                    if (((int)(NativeSupport.raw(15598, v176))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v176 = v152.intern();
                                        v154 = NewGlobalRef(v176);
                                        v176 = sub_46EF4360ED20(env, 15598, v154);
                                    }
                                    uF.c[31] = v176;
                                    if (((int)(NativeSupport.raw(15599, v175))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v175 = v156.intern();
                                        v158 = NewGlobalRef(v175);
                                        v175 = sub_46EF4360ED20(env, 15599, v158);
                                    }
                                    uF.c[32] = v175;
                                    if (((int)(NativeSupport.raw(15600, v174))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v174 = v160.intern();
                                        v162 = NewGlobalRef(v174);
                                        v174 = sub_46EF4360ED20(env, 15600, v162);
                                    }
                                    uF.c[33] = v174;
                                    if (((int)(NativeSupport.raw(15601, v173))) != 0) {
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
                                        v173 = v164.intern();
                                        v166 = NewGlobalRef(v173);
                                        v173 = sub_46EF4360ED20(env, 15601, v166);
                                    }
                                    uF.c[34] = v173;
                                    if (((int)(NativeSupport.raw(15602, v172))) != 0) {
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
                                        v172 = v168.intern();
                                        v170 = NewGlobalRef(v172);
                                        v172 = sub_46EF4360ED20(env, 15602, v170);
                                    }
                                    uF.c[35] = v172;
                                    return;
                                }
                                // label LABEL_154:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v199 = v60.intern();
                            v62 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(env, 15565, v62);
                            if (uF.d != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_154;
                    }
                }
                // goto LABEL_154;
            }
        }
        // goto LABEL_154;
    }

    // native EA: 0x46ef40febd20  ((JJ)Ljava/lang/Class;)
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

        v53 = uF.a(arg0);
        v54 = v53;
        if (uF.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uF.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uF.c[0] == 0) || (v15 = uF.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uF.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uF.class == 0) {
            // goto LABEL_41;
        }
        if (uF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uF.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uF.class, uF.d);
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
        if (uF.class == 0) {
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
        if (uF.class == 0) {
            // goto LABEL_41;
        }
        if (uF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uF.class, uF.c);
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

    // native EA: 0x46ef40fec500  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40fec980  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uF.class == 0) {
            // goto LABEL_4;
        }
        if (uF.a == 0) {
            // goto LABEL_4;
        }
        v30 = uF.a(arg0);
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
                if (uF.class == 0) {
                    // goto LABEL_4;
                }
                if (uF.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uF.b(v30);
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

    // native EA: 0x46ef40fecd60  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uF.class == 0) {
            // goto LABEL_4;
        }
        if (uF.a == 0) {
            // goto LABEL_4;
        }
        v150 = uF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uF.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uF.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uF.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uF.c[0] != 0) {
            v16 = uF.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uF.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uF.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uF.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uF.d[0] != 0) {
                        v150 = uF.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uF.d[0] != 0) {
                            v150 = uF.d[0].substring(v151);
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
                            if (uF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uF.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uF.b(v150);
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
                            if (uF.d[0] != 0) {
                                v150 = uF.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uF.d[0] != 0) {
                                    v150 = uF.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uF.d[0] != 0) {
                                        v150 = uF.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uF.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uF.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uF.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uF.c == 0) {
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
                                                if (uF.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uF.c[(int)v151] = v124;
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
                                                        if (uF.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uF.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uF.b(v150);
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
                                            if (uF.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uF.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(15595, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 15595, v94);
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
                                                if (((int)(NativeSupport.raw(15596, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 15596, v148);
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
                                            if (uF.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uF.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uF.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uF.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uF.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uF.b(&0x5120DC4A0FA49);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uF.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uF.class == 0) {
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
        v108 = uF.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uF.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uF.c[0].getKey();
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

    // native EA: 0x46ef40feed70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef40fef4f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uF.class == 0) {
            // goto LABEL_4;
        }
        if (uF.a == 0) {
            // goto LABEL_4;
        }
        v37 = uF.a(arg0);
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
                if (uF.class == 0) {
                    // goto LABEL_4;
                }
                if (uF.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uF.b(v37);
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

    // native EA: 0x46ef40fef950  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uF.class == 0) {
            // goto LABEL_4;
        }
        if (uF.a == 0) {
            // goto LABEL_4;
        }
        v315 = uF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uF.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uF.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uF.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uF.c[0] == 0) || (v16 = uF.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uF.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uF.c[0] != 0) {
                v315 = uF.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (uF.class == 0) {
            // goto LABEL_4;
        }
        if (uF.b == 0) {
            // goto LABEL_4;
        }
        v315 = uF.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (uF.class == 0) {
                    // goto LABEL_4;
                }
                if (uF.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uF.b(v315);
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
        if (uF.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uF.a == 0) {
                // goto LABEL_4;
            }
            v315 = uF.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(15603, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 15603, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = uF.b(&0x5120DC4A0FA49);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (uF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uF.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uF.b(v315);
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
                        if (uF.c == 0) {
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
                        if (uF.c == 0) {
                            // goto LABEL_289;
                        }
                        uF.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(15604, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 15604, v172);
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
                        if (((int)(NativeSupport.raw(15605, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 15605, v197);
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
                        if (uF.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uF.c[0].getName();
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
                        if (uF.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uF.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(15606, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 15606, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (uF.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uF.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uF.b(&0x5120DC4A0FA49);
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
            if (uF.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef40ff2e70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 206)) > 0x21) || (, !(_bittest64(&0x200000021, (int)(v139 + 50))))) {
            if (((int)v139) != 68) {
                if (uF.class == 0) {
                    // goto LABEL_19;
                }
                if (uF.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (uF.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, uF.class, uF.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (uF.c == 0) {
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
                v139 = NativeSupport.raw(a1, uF.class, uF.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (uF.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, uF.class, uF.a, arg4);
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
                                    if (v139 == 200) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 100) {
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
        if (uF.class == 0) {
            // goto LABEL_19;
        }
        if (uF.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, uF.class, uF.c, arg4);
        v20 = env;
        if (uF.c == 0) {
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
        v139 = NativeSupport.raw(a1, uF.class, uF.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (uF.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, uF.class, uF.a, arg4);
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
                            case 206:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 239:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 211:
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
        if (((int)(NativeSupport.raw(15607, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 15607, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(15608, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 15608, v111);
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
        if (((int)(NativeSupport.raw(15609, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 15609, v114);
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

    // native EA: 0x46ef40ff4cc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uF.a(arg0);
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

    // native EA: 0x46ef40ff5370  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uF.class == 0) {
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
        if (uF.class == 0) {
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
        if (((int)(NativeSupport.raw(15611, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 15611, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(15613, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 15613, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(15614, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 15614, v79);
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
            super.<init>(v86, uF.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40ff6520  (()V)
    // lift confidence: low
    private static void _763dfe05c7b975fe5694af04b6ae1587() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v64;
            long v72;
            long v75;
            long v78;
            long v81;
            long v87;
            int v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v113;
            byte v121;
            byte v122;
            byte v123;
            long v127;
            long v128;
            long v134;
            int v135;
            Object[] v137 = new Object[4];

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
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yA == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uF.class == 0) {
            // goto LABEL_4;
        }
        if (uF.a == 0) {
            // goto LABEL_4;
        }
        uF.a = odd.yA(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (uF.c == 0) {
            // goto LABEL_4;
        }
        uF.c = new Object[(int)36];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (uF.d == 0) {
            // goto LABEL_4;
        }
        uF.d = new String[(int)36];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uF.a == 0) {
            // goto LABEL_4;
        }
        uF.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uF.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = uF.a ^ 0x17295F221B07;
        if (((int)(NativeSupport.raw(15610, v128))) != 0) {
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
            v128 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v128);
            v24 = sub_46EF4360ED20(env, 15610, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(15612, v127))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v127 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v127);
            v29 = sub_46EF4360ED20(env, 15612, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(uF.a);
            v113 = (int)(((int)(v35 >>> 32)) >>> 32);
            v113 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_124:
                // label LABEL_122:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v113);
            while (1) {
                v113 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_124;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v113);
                if (0 >= 0xFF) {
                    v134 = Cipher.getInstance(v24);
                    v135 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v135;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v58 == 0) {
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
                    if (v134 == 0) {
                        break;
                    }
                    v134.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v64 = new byte[8];
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_124;
                    }
                    v123 = (int)(SHIBYTE(0xF9A6E285F234C2D2));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0xF9A6E285F234C2D2));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0xF9A6E285F234C2D2));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0xF9A6E285F234C2D2 >>> 32);
                    v72 = SBYTE4(0xF9A6E285F234C2D2);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0xF9A6E285F234C2D2 >> 24;
                    v75 = SBYTE3(0xF9A6E285F234C2D2);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0xF9A6E285F234C2D2 >> 16;
                    v78 = SBYTE2(0xF9A6E285F234C2D2);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0xF9A6E285F234C2D2 >> 8;
                    v81 = SBYTE1(0xF9A6E285F234C2D2);
                    if (((int)6) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                    if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0xF9A6E285F234C2D2);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v28 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v87 = v28.doFinal(v64);
                    if ((v28.doFinal(v64)) == 0) {
                        break;
                    }
                    v88 = v28.doFinal(v64).length;
                    if ((((int)0) < v88) && (((int)0) >= 0)) {
                        v89 = GetPrimitiveArrayCritical(v87, 0);
                        ReleasePrimitiveArrayCritical(v87, v89, 2);
                        if ((((int)1) < v87.length) && (((int)1) >= 0)) {
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if ((((int)2) < v87.length) && (((int)2) >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v87, 0);
                                ReleasePrimitiveArrayCritical(v87, v93, 2);
                                if ((((int)3) < v87.length) && (((int)3) >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v87, 0);
                                    ReleasePrimitiveArrayCritical(v87, v95, 2);
                                    if ((((int)4) < v87.length) && (((int)4) >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v87, 0);
                                        ReleasePrimitiveArrayCritical(v87, v97, 2);
                                        if ((((int)5) < v87.length) && (((int)5) >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v87, 0);
                                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                                            if ((((int)6) < v87.length) && (((int)6) >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v87, 0);
                                                ReleasePrimitiveArrayCritical(v87, v101, 2);
                                                if ((((int)7) < v87.length) && (((int)7) >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v87, 0);
                                                    ReleasePrimitiveArrayCritical(v87, v103, 2);
                                                    if ((v48 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    uF.b = 0xF9A6E285F234C2D2;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_124;
                }
            }
            // label LABEL_121:
            // goto LABEL_122;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
