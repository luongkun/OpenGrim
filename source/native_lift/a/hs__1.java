package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hs  (readable: SpearLunge)
// module: Spear Lunge
public class hs extends xC {

    private bE n; // La/bE;
    private R4 r; // La/R4;
    private AQ E; // La/AQ;
    private AC X; // La/AC;
    private aZ s; // La/aZ;
    private boolean g; // Z
    private zD l; // La/zD;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public hs() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3aa3a5e0  (()V)
    // lift confidence: low
    public void W() {
            long v15;

        super.W();
        v15 = Long.valueOf(hs.a ^ 0x2C3C5FAD3CDB);
        // [invalid target] hs.a ^ 0x2C3C5FAD3CDB[0] = /*value unresolved*/ null;
        self.I(hs.a ^ 0x2C3C5FAD3CDB);
        return;
        // goto LABEL_19;
    }

    // native EA: 0x46ef3aa3aac0  ((La/Yr;)V)
    // lift confidence: low
    public void U(Yr arg0) {
            long v12;

        v12 = Long.valueOf(hs.a ^ 0x2C3C5FAD3CDB);
        // [invalid target] hs.a ^ 0x2C3C5FAD3CDB[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.I(hs.a ^ 0x2C3C5FAD3CDB);
        }
    }

    // native EA: 0x46ef3aa3ad80  ((La/Yh;)V)
    // lift confidence: low
    public void y(Yh arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v31;
            long v32;
            long v34;
            long v36;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v55;
            long v57;
            long v58;
            long v64;
            long v65;
            long v69;
            long v71;
            long v73;
            long v74;
            long v80;
            long v82;
            long v86;
            long v91;
            long v93;
            long v96;
            long v98;
            long v104;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v121;
            long v127;
            long v132;
            long v138;
            long v141;
            long v143;
            long v149;
            long v151;
            long v157;
            long v158;
            long v162;
            long v164;
            long v166;
            long v169;
            long v172;
            long v177;
            long v182;
            long v185;
            long v187;
            long v193;
            long v195;
            long v201;
            long v202;
            long v206;
            long v208;
            long v211;
            long v213;
            long v216;
            long v218;
            long v225;
            long v233;
            long v239;
            long v242;
            long v244;
            long v250;
            long v252;
            long v253;
            long v255;
            long v256;
            long v258;
            long v260;
            long v265;
            long v266;
            long v270;
            long v271;
            long v274;
            long v276;
            long v283;
            long v288;
            long v297;
            long v299;
            long v305;
            long v307;
            long v308;
            long v315;
            long v317;
            long v323;
            long v325;
            long v331;
            long v335;
            long v337;
            long v343;
            long v345;
            long v346;
            long v348;
            long v350;
            long v352;
            long v357;
            long v358;
            long v362;
            long v365;
            long v367;
            long v374;
            long v379;
            long v388;
            long v390;
            long v396;
            long v400;
            long v401;
            long v408;
            long v410;
            long v414;
            long v419;
            long v420;
            long v424;
            long v426;
            long v432;
            long v434;
            long v435;
            long v437;
            long v440;
            long v442;
            long v449;
            long v454;
            long v463;
            long v465;
            long v472;
            long v479;
            long v484;
            long v489;
            long v492;
            long v494;
            long v500;
            long v504;
            long v505;
            long v510;
            long v511;
            long v515;
            long v518;
            long v520;
            long v521;
            long v524;
            long v528;
            long v530;
            long v536;
            long v537;
            long v542;
            long v544;
            long v547;
            long v549;
            long v555;
            long v556;
            long v558;
            long v560;
            long v562;
            long v568;
            long v573;
            long v581;
            long v583;
            long v589;
            long v591;
            long v596;
            long v597;
            long v600;
            long v605;
            long v607;
            long v618;
            long v622;
            long v624;
            long v627;
            long v635;
            long v640;
            long v645;
            long v649;
            long v651;
            long v653;
            long v655;
            long v657;
            long v663;
            long v668;
            long v678;
            long v680;
            long v684;
            long v686;
            long v691;
            long v692;
            long v696;
            long v699;
            long v701;
            long v702;
            long v708;
            long v710;
            long v716;
            long v718;
            long v723;
            long v726;
            long v728;
            long v734;
            long v736;
            long v742;
            long v743;
            long v747;
            long v749;
            byte v750;
            long v751;
            long v755;
            long v757;
            long v764;
            long v769;
            long v778;
            long v780;
            long v786;
            long v788;
            long v794;
            long v795;
            long v799;
            long v802;
            long v804;
            long v811;
            long v816;
            long v825;
            long v827;
            long v833;
            long v835;
            long v840;
            long v841;
            long v845;
            long v851;
            long v853;
            long v860;
            long v865;
            long v874;
            long v876;
            long v882;
            long v884;
            long v889;
            long v890;
            long v894;
            long v896;
            long v898;
            long v899;
            long v906;
            long v908;
            long v912;
            long v917;
            long v919;
            long v922;
            long v924;
            long v930;
            long v932;
            long v933;
            long v939;
            long v940;
            long v942;
            long v944;
            long v946;
            long v949;
            long v951;
            long v954;
            long v958;
            long v963;
            long v969;
            long v972;
            long v974;
            long v980;
            long v982;
            long v988;
            long v989;
            long v993;
            long v994;
            long v997;
            long v998;
            long v1000;
            long v1002;
            long v1003;
            long v1010;
            long v1012;
            long v1018;
            long v1021;
            long v1026;
            long v1028;
            long v1030;
            long v1036;
            long v1038;
            long v1042;
            long v1046;
            long v1050;
            long v1057;
            long v1059;
            long v1066;
            long v1074;
            long v1080;
            long v1083;
            long v1085;
            long v1091;
            long v1093;
            long v1099;
            long v1100;
            long v1105;
            long v1106;
            long v1112;
            long v1114;
            long v1121;
            long v1126;
            long v1135;
            long v1137;
            long v1143;
            long v1145;
            long v1150;
            long v1151;
            long v1155;
            long v1157;
            long v1159;
            long v1161;
            long v1166;
            long v1169;
            long v1170;
            long v1174;
            long v1176;
            long v1183;
            long v1184;
            long v1194;
            long v1195;
            Object[] v1196 = new Object[4];
            long v1197;
            long v1199;
            long v1200;
            long v1202;
            long v1204;
            long v1205;
            long v1206;

        v9 = hs.a ^ 0x4AAA42374C2E;
        if (((int)(NativeSupport.raw(36641, v1194))) == 0) {
            v216 = Object.lookup();
            return;
            v218 = new Class[3];
            v218[0] = MethodHandles.Lookup.class;
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v225 = MethodType.methodType();
            v216.findStatic();
            v233 = new Class[2];
            v239 = GetStaticObjectField(Long.class);
            v233[0] = v239;
            v233[1] = Long.TYPE;
            v242 = MethodType.methodType();
            v244 = new Object[3];
            v244[0] = v216;
            v244[1] = "\u00d2";
            v244[2] = v242;
            v1194 = InternalUtil.invokeMethodHandle();
            v1194 = InternalUtil.spreadOf();
            v250 = NewGlobalRef(v1194);
            v1194 = sub_46EF4360ED20(a1, 36641, v250);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v1195 = v21.intValue();
        v1200 = v1195;
        if (((int)(NativeSupport.raw(36643, v1194))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_226;
        }
        if (lookup == 0) {
            // goto LABEL_226;
        }
        v252 = Object.lookup();
        // goto LABEL_226;
        v307 = env;
        v308 = NativeSupport.raw(a1, 3, Class.class, 0);
        v307 = env;
        NativeSupport.raw(a1, v308, 0, MethodHandles.Lookup.class);
        v307 = env;
        NativeSupport.raw(a1, v308, 1, String.class);
        v307 = env;
        NativeSupport.raw(a1, v308, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_226;
        }
        v315 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        // goto LABEL_226;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_226;
        }
        v317 = env;
        if (self.findStatic == 0) {
            v253 = NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, aBxes);
        v252.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        if (Boolean.class == 0) {
            // goto LABEL_226;
        }
        v323 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_309;
        }
        v1197 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v307 = env;
        if (Class.class == 0) {
            // goto LABEL_300;
        }
        v325 = NativeSupport.raw(a1, 3, Class.class, 0);
        v307 = env;
        if (Object.class == 0) {
            // goto LABEL_300;
        }
        NativeSupport.raw(a1, v325, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_226;
        }
        v323 = env;
        if (Long.TYPE == 0) {
            // label LABEL_309:
            v253 = NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        v331 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v325[1] = v331;
        v325[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_226;
        }
        v335 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        v307 = env;
        v337 = NativeSupport.raw(a1, 3, Object.class, 0, v325, v315);
        v337[0] = v252;
        v337[1] = "q";
        v337[2] = v335;
        if (InternalUtil.class == 0) {
            // goto LABEL_226;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_226;
        }
        v1194 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_226;
        }
        v1194 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        v343 = NewGlobalRef(v1194);
        v1194 = sub_46EF4360ED20(a1, 36643, v343);
        // label LABEL_18:
        v24 = env;
        if (Object.class == 0) {
            v256 = NativeSupport.raw(a1);
            // goto LABEL_232;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = self;
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_230;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        // label LABEL_230:
        v256 = NativeSupport.exceptionOccurred();
        // label LABEL_232:
        v258 = env;
        if (Pl.class == 0) {
            // goto LABEL_1085;
        }
        if ((NativeSupport.raw(a1, v256, Pl.class)) == 0) {
            // goto LABEL_1086;
        }
        // label LABEL_234:
        if (((int)(NativeSupport.raw(36648, v1194))) == 0) {
            v274 = Object.lookup();
            return;
            v276 = new Class[3];
            v276[0] = MethodHandles.Lookup.class;
            v276[1] = String.class;
            v276[2] = MethodType.class;
            v283 = MethodType.methodType();
            return;
            v274.findStatic();
            return;
            v288 = new Class[3];
            v288[0] = Object.class;
            v288[1] = Long.TYPE;
            v288[2] = Long.TYPE;
            v297 = MethodType.methodType();
            v299 = new Object[3];
            v299[0] = v274;
            v299[1] = "\u00d2";
            v299[2] = v297;
            v1194 = InternalUtil.invokeMethodHandle();
            v1194 = InternalUtil.spreadOf();
            v305 = NewGlobalRef(v1194);
            v1194 = sub_46EF4360ED20(a1, 36648, v305);
        }
        v260 = new Object[3];
        v260[0] = v256;
        v265 = Long.valueOf();
        v260[1] = v265;
        v266 = Long.valueOf();
        v260[2] = v266;
        v270 = InternalUtil.invokeSpread();
        if (v270 == 0) {
            // label LABEL_326:
            // goto LABEL_327;
        }
        // label LABEL_245:
        v271 = env;
        // label LABEL_1087:
        NativeSupport.raw(a1);
        return;
        v36 = v34.method();
        v1195 = (int)(v36.booleanValue());
        if (((int)v1195) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(36650, v1194))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_305;
            }
            if (lookup == 0) {
                // goto LABEL_305;
            }
            v345 = Object.lookup();
            // goto LABEL_305;
            v400 = env;
            if (Class.class == 0) {
                // goto LABEL_381;
            }
            v401 = NativeSupport.raw(a1, 3, Class.class, 0);
            v400 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v401, 0, MethodHandles.Lookup.class);
            v400 = env;
            if (String.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v401, 1, String.class);
            v400 = env;
            if (MethodType.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v401, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_305;
            }
            v408 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            // goto LABEL_305;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_305;
            }
            v410 = env;
            if (self.findStatic == 0) {
                v346 = NativeSupport.raw(a1);
                // goto LABEL_306;
            }
            v1166 = NativeSupport.raw(a1, aBxes);
            v345.findStatic();
            // goto LABEL_305;
            v400 = env;
            if (Class.class == 0) {
                // goto LABEL_381;
            }
            v414 = NativeSupport.raw(a1, 3, Class.class, 0, v1166, v408);
            v400 = env;
            if (Object.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v414, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_305;
            }
            v419 = env;
            if (Long.TYPE == 0) {
                v346 = NativeSupport.raw(a1);
                // goto LABEL_306;
            }
            v420 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v414[1] = v420;
            v414[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_305;
            }
            v424 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            v400 = env;
            if (Object.class == 0) {
                // label LABEL_381:
                v346 = NativeSupport.raw(a1);
                // goto LABEL_306;
            }
            v426 = NativeSupport.raw(a1, 3, Object.class, 0, v414);
            v426[0] = v345;
            v426[1] = "q";
            v426[2] = v424;
            if (InternalUtil.class == 0) {
                // goto LABEL_305;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_305;
            }
            v1194 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_305;
            }
            v1194 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            v432 = NewGlobalRef(v1194);
            v1194 = sub_46EF4360ED20(a1, 36650, v432);
        }
        v39 = env;
        if (Object.class == 0) {
            v348 = NativeSupport.raw(a1);
            // goto LABEL_312;
        }
        v40 = NativeSupport.raw(a1, 3, Object.class, 0);
        v40[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_310;
        }
        if (Long.class == 0) {
            // goto LABEL_310;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_310;
        }
        v46 = Long.valueOf();
        v40[1] = v46;
        v47 = Long.valueOf();
        v40[2] = v47;
        if (InternalUtil.class == 0) {
            // goto LABEL_310;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_310;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_310;
        }
        v51 = InternalUtil.invokeSpread();
        v55 = env;
        if (v51 != NativeSupport.raw(a1, LD.class, LD.z)) {
            return;
        }
        if (((int)(NativeSupport.raw(36652, v1194))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_387;
            }
            if (lookup == 0) {
                // goto LABEL_387;
            }
            v434 = Object.lookup();
            // goto LABEL_387;
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_451;
            }
            v472 = NativeSupport.raw(a1, 3, Class.class, 0);
            v73 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v472, 0, MethodHandles.Lookup.class);
            v73 = env;
            if (String.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v472, 1, String.class);
            v73 = env;
            if (MethodType.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v472, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_387;
            }
            v479 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            // goto LABEL_387;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_387;
            }
            v82 = env;
            if (self.findStatic == 0) {
                // goto LABEL_452;
            }
            v1169 = NativeSupport.raw(a1, aBxes);
            v1197 = v434.findStatic();
            // goto LABEL_387;
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_451;
            }
            v484 = NativeSupport.raw(a1, 2, Class.class, 0, v1169, v479);
            if (Long.class == 0) {
                // goto LABEL_387;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_453;
            }
            v489 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v484[0] = v489;
            v484[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_387;
            }
            v492 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_451;
            }
            v494 = NativeSupport.raw(a1, 3, Object.class, 0, v484);
            v494[0] = v434;
            v494[1] = "\u00d2";
            v494[2] = v492;
            if (InternalUtil.class == 0) {
                // goto LABEL_387;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_387;
            }
            v1194 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_387;
            }
            v1194 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            v500 = NewGlobalRef(v1194);
            v1194 = sub_46EF4360ED20(a1, 36652, v500);
        }
        v57 = env;
        if (Object.class == 0) {
            // goto LABEL_393;
        }
        v58 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_392;
        }
        if (Long.class == 0) {
            // goto LABEL_392;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_392;
        }
        v64 = Long.valueOf();
        v58[0] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        v65 = Long.valueOf();
        v58[1] = v65;
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_392;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_392;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_392;
        }
        v69 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (((int)(NativeSupport.raw(36655, v1194))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_387;
            }
            if (lookup == 0) {
                // goto LABEL_387;
            }
            v71 = Object.lookup();
            // goto LABEL_387;
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_451;
            }
            v74 = NativeSupport.raw(a1, 3, Class.class, 0);
            v73 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
            v73 = env;
            if (String.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v74, 1, String.class);
            v73 = env;
            if (MethodType.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v74, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_387;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            // goto LABEL_387;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_387;
            }
            v82 = env;
            if (self.findStatic == 0) {
                // goto LABEL_452;
            }
            v1157 = NativeSupport.raw(a1, aBxes);
            v1197 = v71.findStatic();
            // goto LABEL_387;
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_451;
            }
            v86 = NativeSupport.raw(a1, 3, Class.class, 0, v1157, v80);
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v86, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_387;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_453;
            }
            v93 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v86[1] = v93;
            v86[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_387;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_451;
            }
            v98 = NativeSupport.raw(a1, 3, Object.class, 0, v86);
            v98[0] = v71;
            v98[1] = "q";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_387;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_387;
            }
            v1194 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_387;
            }
            v1194 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            v104 = NewGlobalRef(v1194);
            v1194 = sub_46EF4360ED20(a1, 36655, v104);
        }
        v57 = env;
        if (Object.class == 0) {
            // goto LABEL_393;
        }
        v106 = NativeSupport.raw(a1, 3, Object.class, 0, v58);
        v106[0] = v69;
        if (Long.class == 0) {
            // goto LABEL_392;
        }
        if (Long.class == 0) {
            // goto LABEL_392;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_392;
        }
        v112 = Long.valueOf();
        v106[1] = v112;
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        v113 = Long.valueOf();
        v106[2] = v113;
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_392;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_392;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_392;
        }
        v117 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (((int)(NativeSupport.raw(36658, v1194))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_387;
            }
            if (lookup == 0) {
                // goto LABEL_387;
            }
            v119 = Object.lookup();
            // goto LABEL_387;
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_451;
            }
            v121 = NativeSupport.raw(a1, 3, Class.class, 0);
            v73 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
            v73 = env;
            if (String.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v121, 1, String.class);
            v73 = env;
            if (MethodType.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v121, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_387;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            // goto LABEL_387;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_387;
            }
            v82 = env;
            if (self.findStatic == 0) {
                // goto LABEL_452;
            }
            v1159 = NativeSupport.raw(a1, aBxes);
            v1197 = v119.findStatic();
            // goto LABEL_387;
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_451;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0, v1159, v127);
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, v132, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_387;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_453;
            }
            v138 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v132[1] = v138;
            v132[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_387;
            }
            v141 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_451;
            }
            v143 = NativeSupport.raw(a1, 3, Object.class, 0, v132);
            v143[0] = v119;
            v143[1] = "q";
            v143[2] = v141;
            if (InternalUtil.class == 0) {
                // goto LABEL_387;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_387;
            }
            v1194 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_387;
            }
            v1194 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_387;
            }
            v149 = NewGlobalRef(v1194);
            v1194 = sub_46EF4360ED20(a1, 36658, v149);
        }
        v57 = env;
        if (Object.class == 0) {
            // goto LABEL_393;
        }
        v151 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
        v151[0] = v117;
        if (Long.class == 0) {
            // goto LABEL_392;
        }
        if (Long.class == 0) {
            // goto LABEL_392;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_392;
        }
        v157 = Long.valueOf();
        v151[1] = v157;
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        v158 = Long.valueOf();
        v151[2] = v158;
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_392;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_392;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_392;
        }
        v162 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (((int)(NativeSupport.raw(36661, v1194))) != 0) {
            // goto LABEL_169;
        }
        if (Object.class == 0) {
            // goto LABEL_387;
        }
        if (lookup == 0) {
            // goto LABEL_387;
        }
        v164 = Object.lookup();
        // goto LABEL_387;
        v73 = env;
        if (Class.class == 0) {
            // goto LABEL_451;
        }
        v166 = NativeSupport.raw(a1, 3, Class.class, 0);
        v73 = env;
        // label LABEL_451:
        v435 = NativeSupport.raw(a1);
        // goto LABEL_388;
        NativeSupport.raw(a1, v166, 2, v169);
        if (methodType == 0) {
            // goto LABEL_387;
        }
        v172 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        // goto LABEL_387;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_387;
        }
        v82 = env;
        v1161 = NativeSupport.raw(a1, aBxes);
        v1197 = v164.findStatic();
        // goto LABEL_387;
        v73 = env;
        if (Class.class == 0) {
            // goto LABEL_451;
        }
        v177 = NativeSupport.raw(a1, 2, Class.class, 0, v1161, v172);
        if (Long.class == 0) {
            // goto LABEL_387;
        }
        v91 = env;
        v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v177[0] = v182;
        v177[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_387;
        }
        v185 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        v73 = env;
        v187 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
        v187[0] = v164;
        v187[1] = "\u00d0";
        v187[2] = v185;
        if (InternalUtil.class == 0) {
            // goto LABEL_387;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_387;
        }
        v1194 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_387;
        }
        v1194 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        v193 = NewGlobalRef(v1194);
        v1194 = sub_46EF4360ED20(a1, 36661, v193);
        // label LABEL_169:
        v57 = env;
        v195 = NativeSupport.raw(a1, 2, Object.class, 0, v151);
        v201 = Long.valueOf();
        v195[0] = v201;
        v202 = Long.valueOf();
        v195[1] = v202;
        v206 = InternalUtil.invokeSpread();
        if (v162 != v206) {
            return;
        }
        if (((int)v1200) != 0) {
            // goto LABEL_463;
        }
        if (self == 0) {
            v208 = env;
            if (NullPointerException.class == 0) {
                v211 = NativeSupport.raw(a1);
                v213 = env;
                if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                    if ((v211 instanceof Pl) == 0) {
                        // goto LABEL_917;
                    }
                    // goto LABEL_1037;
                }
                // goto LABEL_482;
                // goto LABEL_478;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_192:
                v211 = NativeSupport.exceptionOccurred();
                v213 = env;
                if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                    if ((v211 instanceof Pl) == 0) {
                        // goto LABEL_917;
                    }
                    // goto LABEL_1037;
                }
                // goto LABEL_482;
                // label LABEL_478:
                NativeSupport.raw(a1);
                // goto LABEL_917;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (self.r != 0) {
            v1195 = (int)(self.r.a());
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            if (((int)v1195) == 0) {
                return;
            }
            // label LABEL_463:
            v510 = env;
            if (Long.valueOf == 0) {
                v556 = NativeSupport.raw(a1);
                // label LABEL_739:
                v255 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1038;
                }
                if ((NativeSupport.raw(a1, v556, Pl.class)) == 0) {
                    // goto LABEL_917;
                }
                // goto LABEL_741;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_474;
            }
            v511 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hs.a ^ 0x798BEB2E22FE[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_474;
            }
            v1195 = self.c(hs.a ^ 0x798BEB2E22FE);
            if (NativeSupport.hasException()) {
                // label LABEL_474:
                v211 = NativeSupport.exceptionOccurred();
                v255 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1038;
                }
                if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                    // goto LABEL_917;
                }
                // label LABEL_741:
                if (((int)(NativeSupport.raw(36677, v1194))) == 0) {
                    v802 = Object.lookup();
                    return;
                    v804 = new Class[3];
                    v804[0] = MethodHandles.Lookup.class;
                    v804[1] = String.class;
                    v804[2] = MethodType.class;
                    v811 = MethodType.methodType();
                    return;
                    v802.findStatic();
                    return;
                    v816 = new Class[3];
                    v816[0] = Object.class;
                    v816[1] = Long.TYPE;
                    v816[2] = Long.TYPE;
                    v825 = MethodType.methodType();
                    v827 = new Object[3];
                    v827[0] = v802;
                    v827[1] = "\u00d2";
                    v827[2] = v825;
                    v1194 = InternalUtil.invokeMethodHandle();
                    v1194 = InternalUtil.spreadOf();
                    v833 = NewGlobalRef(v1194);
                    v1194 = sub_46EF4360ED20(a1, 36677, v833);
                }
                v835 = new Object[3];
                v835[0] = v211;
                v840 = Long.valueOf();
                v835[1] = v840;
                v841 = Long.valueOf();
                v835[2] = v841;
                v845 = InternalUtil.invokeSpread();
                // label LABEL_823:
                if (v845 != 0) {
                    // goto LABEL_325;
                }
                // goto LABEL_825;
            }
            if (((int)v845) != 0) {
                return;
            }
            if (((int)(NativeSupport.raw(36678, v1194))) == 0) {
                v560 = Object.lookup();
                return;
                v562 = new Class[3];
                v562[0] = MethodHandles.Lookup.class;
                v562[1] = String.class;
                v562[2] = MethodType.class;
                v568 = MethodType.methodType();
                return;
                v1200 = v560.findStatic();
                return;
                v573 = new Class[2];
                v573[0] = Long.TYPE;
                v573[1] = Long.TYPE;
                v581 = MethodType.methodType();
                v583 = new Object[3];
                v583[0] = v560;
                v583[1] = "\u00d2";
                v583[2] = v581;
                v1194 = InternalUtil.invokeMethodHandle();
                v1194 = InternalUtil.spreadOf();
                v589 = NewGlobalRef(v1194);
                v1194 = sub_46EF4360ED20(a1, 36678, v589);
            }
            v591 = new Object[2];
            v596 = Long.valueOf();
            v591[0] = v596;
            v597 = Long.valueOf();
            v591[1] = v597;
            v600 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(36681, v1194))) == 0) {
                v1206 = Object.lookup();
                v605 = env;
                NativeSupport.raw(a1, Boolean.class);
                v607 = new Class[1];
                v607[0] = Object.class;
                v1205 = MethodType.methodType();
                v618 = new Class[1];
                v618[0] = Pg.class;
                v1174 = (int)(((int)(v618 >>> 32)) >>> 32);
                v622 = MethodType.methodType();
                return;
                v1174 = 6;
                v1202 = MethodHandleNatives.linkMethodHandleConstant();
                v624 = new Class[1];
                v624[0] = Pg.class;
                v1204 = MethodType.methodType();
                return;
                v627 = new Class[6];
                v627[0] = MethodHandles.Lookup.class;
                v627[1] = String.class;
                v627[2] = MethodType.class;
                v627[3] = MethodType.class;
                v627[4] = MethodHandle.class;
                v627[5] = MethodType.class;
                v635 = MethodType.methodType();
                return;
                v1199 = v1206.findStatic();
                return;
                v1176 = new Class[0];
                v640 = MethodType.methodType();
                v645 = new Object[6];
                v645[0] = v1206;
                v645[1] = "test";
                v645[2] = v640;
                v645[3] = v1205;
                v645[4] = v1202;
                v645[5] = v1204;
                v1194 = InternalUtil.invokeMethodHandle();
                v1194 = InternalUtil.spreadOf();
                v649 = NewGlobalRef(v1194);
                v1194 = sub_46EF4360ED20(a1, 36681, v649);
            }
            v651 = new Object[0];
            v653 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(36683, v1194))) == 0) {
                v655 = Object.lookup();
                return;
                v657 = new Class[3];
                v657[0] = MethodHandles.Lookup.class;
                v657[1] = String.class;
                v657[2] = MethodType.class;
                v663 = MethodType.methodType();
                return;
                v1197 = v655.findStatic();
                return;
                v668 = new Class[4];
                v668[0] = Object.class;
                v668[1] = Object.class;
                v668[2] = Long.TYPE;
                v668[3] = Long.TYPE;
                v678 = MethodType.methodType();
                v680 = new Object[3];
                v680[0] = v655;
                v680[1] = "q";
                v680[2] = v678;
                v1194 = InternalUtil.invokeMethodHandle();
                v1194 = InternalUtil.spreadOf();
                v684 = NewGlobalRef(v1194);
                v1194 = sub_46EF4360ED20(a1, 36683, v684);
            }
            v686 = new Object[4];
            v686[0] = v600;
            v686[1] = v653;
            v691 = Long.valueOf();
            v686[2] = v691;
            v692 = Long.valueOf();
            v686[3] = v692;
            v696 = InternalUtil.invokeSpread();
            if ((v696 instanceof C01) == 0) {
                // label LABEL_825:
                // label LABEL_327:
                return;
            }
            if (v696 == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(36687, v1194))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_684;
                }
                if (lookup == 0) {
                    // goto LABEL_684;
                }
                v699 = Object.lookup();
                // goto LABEL_684;
                v701 = env;
                if (Class.class == 0) {
                    // goto LABEL_685;
                }
                v702 = NativeSupport.raw(a1, 3, Class.class, 0);
                v701 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_685;
                }
                NativeSupport.raw(a1, v702, 0, MethodHandles.Lookup.class);
                v701 = env;
                if (String.class == 0) {
                    // goto LABEL_685;
                }
                NativeSupport.raw(a1, v702, 1, String.class);
                v701 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_685;
                }
                NativeSupport.raw(a1, v702, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_684;
                }
                v708 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_684;
                }
                // goto LABEL_684;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_684;
                }
                v710 = env;
                if (self.findStatic == 0) {
                    v749 = NativeSupport.raw(a1);
                    // goto LABEL_783;
                }
                NativeSupport.raw(a1, aBxes);
                v1200 = v699.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_684;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_684;
                }
                v716 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_782;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v701 = env;
                if (Class.class == 0) {
                    // goto LABEL_685;
                }
                v718 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // label LABEL_684:
                    v749 = NativeSupport.exceptionOccurred();
                    // label LABEL_783:
                    v255 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1038;
                    }
                    if ((NativeSupport.raw(a1, v749, Pl.class)) == 0) {
                        // goto LABEL_917;
                    }
                    if (((int)(NativeSupport.raw(36690, v1194))) == 0) {
                        v851 = Object.lookup();
                        return;
                        v853 = new Class[3];
                        v853[0] = MethodHandles.Lookup.class;
                        v853[1] = String.class;
                        v853[2] = MethodType.class;
                        v860 = MethodType.methodType();
                        return;
                        v851.findStatic();
                        return;
                        v865 = new Class[3];
                        v865[0] = Object.class;
                        v865[1] = Long.TYPE;
                        v865[2] = Long.TYPE;
                        v874 = MethodType.methodType();
                        v876 = new Object[3];
                        v876[0] = v851;
                        v876[1] = "\u00d2";
                        v876[2] = v874;
                        v1194 = InternalUtil.invokeMethodHandle();
                        v1194 = InternalUtil.spreadOf();
                        v882 = NewGlobalRef(v1194);
                        v1194 = sub_46EF4360ED20(a1, 36690, v882);
                    }
                    v884 = new Object[3];
                    v884[0] = v749;
                    v889 = Long.valueOf();
                    v884[1] = v889;
                    v890 = Long.valueOf();
                    v884[2] = v890;
                    v894 = InternalUtil.invokeSpread();
                    // goto LABEL_823;
                }
                v716 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_782:
                    v749 = NativeSupport.raw(a1);
                    // goto LABEL_783;
                }
                v723 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v718[0] = v723;
                v718[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_684;
                }
                v726 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_684;
                }
                v701 = env;
                if (Object.class == 0) {
                    // label LABEL_685:
                    v749 = NativeSupport.raw(a1);
                    // goto LABEL_783;
                }
                v728 = NativeSupport.raw(a1, 3, Object.class, 0, v718, v708);
                v728[0] = v699;
                v728[1] = "\u00d2";
                v728[2] = v726;
                if (InternalUtil.class == 0) {
                    // goto LABEL_684;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_684;
                }
                v1194 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_684;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_684;
                }
                v1194 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_684;
                }
                v734 = NewGlobalRef(v1194);
                v1194 = sub_46EF4360ED20(a1, 36687, v734);
            }
            v701 = env;
            v736 = NativeSupport.raw(a1, 2, Object.class, 0, v686);
            if (Long.class == 0) {
                // goto LABEL_684;
            }
            if (Long.class == 0) {
                // goto LABEL_684;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_684;
            }
            v742 = Long.valueOf();
            v736[0] = v742;
            if (NativeSupport.hasException()) {
                // goto LABEL_684;
            }
            v743 = Long.valueOf();
            v736[1] = v743;
            if (NativeSupport.hasException()) {
                // goto LABEL_684;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_684;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_684;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_684;
            }
            v747 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_684;
            }
            if (Boolean.class == 0) {
                // goto LABEL_684;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_684;
            }
            v1195 = (int)(v747.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_684;
            }
            if (((int)v1195) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(36691, v1194))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_913;
                }
                if (lookup == 0) {
                    // goto LABEL_913;
                }
                v896 = Object.lookup();
                // goto LABEL_913;
                v898 = env;
                if (Class.class == 0) {
                    // goto LABEL_914;
                }
                v899 = NativeSupport.raw(a1, 3, Class.class, 0);
                v898 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_914;
                }
                NativeSupport.raw(a1, v899, 0, MethodHandles.Lookup.class);
                v898 = env;
                if (String.class == 0) {
                    // goto LABEL_914;
                }
                NativeSupport.raw(a1, v899, 1, String.class);
                v898 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_914;
                }
                NativeSupport.raw(a1, v899, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_913;
                }
                v906 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_913;
                }
                // goto LABEL_913;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_913;
                }
                v908 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_918;
                }
                v1183 = NativeSupport.raw(a1, aBxes);
                v1200 = v896.findStatic();
                // goto LABEL_913;
                v898 = env;
                if (Class.class == 0) {
                    // goto LABEL_914;
                }
                v912 = NativeSupport.raw(a1, 3, Class.class, 0, v1183, v906);
                v898 = env;
                if (Object.class == 0) {
                    // goto LABEL_914;
                }
                NativeSupport.raw(a1, v912, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_913;
                }
                v917 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_919;
                }
                v919 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v912[1] = v919;
                v912[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_913;
                }
                v922 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_913;
                }
                v898 = env;
                if (Object.class == 0) {
                    // goto LABEL_914;
                }
                v924 = NativeSupport.raw(a1, 3, Object.class, 0, v912);
                v924[0] = v896;
                v924[1] = "q";
                v924[2] = v922;
                if (InternalUtil.class == 0) {
                    // goto LABEL_913;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_913;
                }
                v1194 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_913;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_913;
                }
                v1194 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_913;
                }
                v930 = NewGlobalRef(v1194);
                v1194 = sub_46EF4360ED20(a1, 36691, v930);
            }
            v932 = env;
            if (Object.class == 0) {
                // goto LABEL_1031;
            }
            v933 = NativeSupport.raw(a1, 3, Object.class, 0);
            v933[0] = arg0;
            if (Long.class == 0) {
                // goto LABEL_1025;
            }
            if (Long.class == 0) {
                // goto LABEL_1025;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1025;
            }
            v939 = Long.valueOf();
            v933[1] = v939;
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            v940 = Long.valueOf();
            v933[2] = v940;
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            // label LABEL_1025:
            v998 = NativeSupport.exceptionOccurred();
            // goto LABEL_1026;
            v944 = v942.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            if (self == 0) {
                v946 = env;
                if (NullPointerException.class == 0) {
                    v998 = NativeSupport.raw(a1);
                    // goto LABEL_1026;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_913;
                }
            }
            if (hs.class == 0) {
                // goto LABEL_1025;
            }
            if (self.n == 0) {
                // goto LABEL_1025;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            if (((int)(NativeSupport.raw(36694, v1194))) != 0) {
                // goto LABEL_903;
            }
            if (Object.class == 0) {
                // goto LABEL_913;
            }
            if (lookup == 0) {
                // goto LABEL_913;
            }
            v949 = Object.lookup();
            // goto LABEL_913;
            v898 = env;
            if (Class.class == 0) {
                // goto LABEL_914;
            }
            v951 = NativeSupport.raw(a1, 3, Class.class, 0);
            v898 = env;
            // label LABEL_914:
            v994 = NativeSupport.raw(a1);
            // goto LABEL_915;
            NativeSupport.raw(a1, v951, 2, v954);
            if (methodType == 0) {
                // goto LABEL_913;
            }
            v958 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            // goto LABEL_913;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_913;
            }
            v908 = env;
            v1184 = NativeSupport.raw(a1, aBxes);
            v1200 = v949.findStatic();
            // goto LABEL_913;
            v898 = env;
            if (Class.class == 0) {
                // goto LABEL_914;
            }
            v963 = NativeSupport.raw(a1, 3, Class.class, 0, v1184, v958);
            v898 = env;
            if (Object.class == 0) {
                // goto LABEL_914;
            }
            NativeSupport.raw(a1, v963, 0, Object.class);
            v917 = env;
            v969 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v963[1] = v969;
            v963[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_913;
            }
            v972 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            v898 = env;
            v974 = NativeSupport.raw(a1, 3, Object.class, 0, v963);
            v974[0] = v949;
            v974[1] = "q";
            v974[2] = v972;
            if (InternalUtil.class == 0) {
                // goto LABEL_913;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_913;
            }
            v1194 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_913;
            }
            v1194 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            v980 = NewGlobalRef(v1194);
            v1194 = sub_46EF4360ED20(a1, 36694, v980);
            // label LABEL_903:
            v932 = env;
            if (Object.class == 0) {
                // goto LABEL_1031;
            }
            v982 = NativeSupport.raw(a1, 3, Object.class, 0);
            v982[0] = self.n;
            v988 = Long.valueOf();
            v982[1] = v988;
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            v989 = Long.valueOf();
            v982[2] = v989;
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            v993 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_913;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_1040;
            }
            if (v944 != v993) {
                return;
            }
            if (((int)(NativeSupport.raw(36696, v1194))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_1040;
                }
                if (lookup == 0) {
                    // goto LABEL_1040;
                }
                v1000 = Object.lookup();
                // goto LABEL_1040;
                v1002 = env;
                if (Class.class == 0) {
                    // goto LABEL_1029;
                }
                v1003 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1002 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1029;
                }
                NativeSupport.raw(a1, v1003, 0, MethodHandles.Lookup.class);
                v1002 = env;
                if (String.class == 0) {
                    // goto LABEL_1029;
                }
                NativeSupport.raw(a1, v1003, 1, String.class);
                v1002 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_1029;
                }
                NativeSupport.raw(a1, v1003, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_1040;
                }
                v1010 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1040;
                }
                // goto LABEL_1040;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1040;
                }
                v1012 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_1032;
                }
                NativeSupport.raw(a1, "a");
                v1000.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1040;
                }
                if (Integer.class == 0) {
                    // goto LABEL_1040;
                }
                v1018 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_1030;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v1002 = env;
                if (Class.class == 0) {
                    // goto LABEL_1029;
                }
                v1021 = NativeSupport.raw(a1, 2, Class.class, 0);
                v1021[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_1040;
                }
                v1018 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_1030;
                }
                v1026 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1021[1] = v1026;
                if (MethodType.class == 0) {
                    // goto LABEL_1040;
                }
                v1028 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1040;
                }
                v1002 = env;
                if (Object.class == 0) {
                    // goto LABEL_1029;
                }
                v1030 = NativeSupport.raw(a1, 3, Object.class, 0, v1021, v1010);
                v1030[0] = v1000;
                v1030[1] = "v";
                v1030[2] = v1028;
                if (InternalUtil.class == 0) {
                    // goto LABEL_1040;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_1040;
                }
                v1194 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1040;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_1040;
                }
                v1194 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1040;
                }
                v1036 = NewGlobalRef(v1194);
                v1194 = sub_46EF4360ED20(a1, 36696, v1036);
            }
            v932 = env;
            v1038 = NativeSupport.raw(a1, 2, Object.class, 0, v982);
            v1042 = Integer.valueOf();
            v1038[0] = v1042;
            if (NativeSupport.hasException()) {
                // goto LABEL_1040;
            }
            if (Long.class == 0) {
                // goto LABEL_1040;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1040;
            }
            v1046 = Long.valueOf();
            v1038[1] = v1046;
            if (NativeSupport.hasException()) {
                // goto LABEL_1040;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1040;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1040;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1040;
            }
            v1050 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_1040;
            }
            if (Integer.class == 0) {
                // goto LABEL_1040;
            }
            if (self.intValue == 0) {
                // goto LABEL_1040;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_1040;
            }
            if (self == 0) {
                v1018 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_1030;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_1040;
                }
            }
            if (hs.class == 0) {
                // goto LABEL_1040;
            }
            if (self.g == 0) {
                // goto LABEL_1040;
            }
            self.g = LOBYTE(v1050.intValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_1040;
            }
            if (self == 0) {
                v1018 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_1030;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_1040;
                }
            }
            if (self.s == 0) {
                // goto LABEL_1040;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_1040;
            }
            if (((int)(NativeSupport.raw(36699, v1194))) != 0) {
                // goto LABEL_1014;
            }
            if (Object.class == 0) {
                // goto LABEL_1040;
            }
            if (lookup == 0) {
                // goto LABEL_1040;
            }
            v1057 = Object.lookup();
            // goto LABEL_1040;
            v1002 = env;
            if (Class.class == 0) {
                // goto LABEL_1029;
            }
            v1059 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1002 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1029;
            }
            NativeSupport.raw(a1, v1059, 0, MethodHandles.Lookup.class);
            v1002 = env;
            if (String.class == 0) {
                // goto LABEL_1029;
            }
            NativeSupport.raw(a1, v1059, 1, String.class);
            v1002 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1029;
            }
            NativeSupport.raw(a1, v1059, 2, MethodType.class);
            // label LABEL_1040:
            v1106 = NativeSupport.exceptionOccurred();
            // label LABEL_1041:
            v258 = env;
            if ((NativeSupport.raw(a1, v1106, Pl.class)) != 0) {
                // label LABEL_1043:
                // label LABEL_1044:
                if (((int)(NativeSupport.raw(36702, v1194))) == 0) {
                    v1112 = Object.lookup();
                    return;
                    v1114 = new Class[3];
                    v1114[0] = MethodHandles.Lookup.class;
                    v1114[1] = String.class;
                    v1114[2] = MethodType.class;
                    v1121 = MethodType.methodType();
                    return;
                    v1112.findStatic();
                    return;
                    v1126 = new Class[3];
                    v1126[0] = Object.class;
                    v1126[1] = Long.TYPE;
                    v1126[2] = Long.TYPE;
                    v1135 = MethodType.methodType();
                    v1137 = new Object[3];
                    v1137[0] = v1112;
                    v1137[1] = "\u00d2";
                    v1137[2] = v1135;
                    v1194 = InternalUtil.invokeMethodHandle();
                    v1194 = InternalUtil.spreadOf();
                    v1143 = NewGlobalRef(v1194);
                    v1194 = sub_46EF4360ED20(a1, 36702, v1143);
                }
                v1145 = new Object[3];
                v1145[0] = v1106;
                v1150 = Long.valueOf();
                v1145[1] = v1150;
                v1151 = Long.valueOf();
                v1145[2] = v1151;
                v1155 = InternalUtil.invokeSpread();
                if (v1155 == 0) {
                    // goto LABEL_327;
                }
                // goto LABEL_245;
            }
            // label LABEL_1086:
            v271 = env;
            // goto LABEL_1087;
            // goto LABEL_1085;
            v1012 = env;
            NativeSupport.raw(a1, aBxes);
            v1057.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_1040;
            }
            if (Void.class == 0) {
                // goto LABEL_1040;
            }
            v1018 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v1002 = env;
            if (Class.class == 0) {
                // goto LABEL_1029;
            }
            v1074 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1002 = env;
            if (Object.class == 0) {
                // goto LABEL_1029;
            }
            NativeSupport.raw(a1, v1074, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_1040;
            }
            v1018 = env;
            v1080 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1074[1] = v1080;
            v1074[2] = Long.TYPE;
            v1083 = MethodType.class.method();
            v1002 = env;
            if (Object.class == 0) {
                // goto LABEL_1029;
            }
            v1085 = NativeSupport.raw(a1, 3, Object.class, 0, v1074, v1066);
            v1085[0] = v1057;
            v1085[1] = "q";
            v1085[2] = v1083;
            v1194 = InternalUtil.invokeMethodHandle();
            v1194 = InternalUtil.spreadOf();
            v1091 = NewGlobalRef(v1194);
            v1194 = sub_46EF4360ED20(a1, 36699, v1091);
            // label LABEL_1014:
            v1002 = env;
            v1093 = NativeSupport.raw(a1, 3, Object.class, 0);
            v1093[0] = v1155;
            v1099 = Long.valueOf();
            v1093[1] = v1099;
            v1100 = Long.valueOf();
            v1093[2] = v1100;
            InternalUtil.invokeSpread();
            v1105 = env;
            if (NativeSupport.hasException()) {
                v1106 = NativeSupport.raw(a1);
                // goto LABEL_1041;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_1040;
            // label LABEL_1029:
            v1106 = NativeSupport.raw(a1);
            // goto LABEL_1041;
            // goto LABEL_1040;
            // label LABEL_1030:
            v1106 = NativeSupport.raw(a1);
            // goto LABEL_1041;
            // label LABEL_1032:
            v1106 = NativeSupport.raw(a1);
            // goto LABEL_1041;
            // goto LABEL_1025;
            // label LABEL_1031:
            v998 = NativeSupport.raw(a1);
            // label LABEL_1026:
            v258 = env;
            if ((NativeSupport.raw(a1, v998, Pl.class)) != 0) {
                // goto LABEL_1044;
            }
            // goto LABEL_1086;
            // label LABEL_1085:
            NativeSupport.raw(a1);
            // goto LABEL_1086;
            // goto LABEL_1025;
            // goto LABEL_914;
            // label LABEL_919:
            v994 = NativeSupport.raw(a1);
            // goto LABEL_915;
            // label LABEL_913:
            v994 = NativeSupport.exceptionOccurred();
            // label LABEL_915:
            v255 = env;
            if (Pl.class == 0) {
                // goto LABEL_1038;
            }
            if ((NativeSupport.raw(a1, v994, Pl.class)) == 0) {
                // goto LABEL_917;
            }
            // goto LABEL_1043;
            // label LABEL_918:
            v994 = NativeSupport.raw(a1);
            // goto LABEL_915;
            // goto LABEL_685;
            v558 = env;
            if (NullPointerException.class == 0) {
                v556 = NativeSupport.raw(a1);
                // goto LABEL_739;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v556 = NativeSupport.exceptionOccurred();
            // goto LABEL_739;
        }
        v504 = env;
        if (NullPointerException.class == 0) {
            v505 = NativeSupport.raw(a1);
            // goto LABEL_480;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v505 = NativeSupport.exceptionOccurred();
        // label LABEL_480:
        v515 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_690;
        }
        if ((NativeSupport.raw(a1, v505, Pl.class)) == 0) {
            v750 = v505 instanceof Pl;
            // goto LABEL_1036;
        }
        // label LABEL_482:
        if (((int)(NativeSupport.raw(36668, v1194))) != 0) {
            // goto LABEL_725;
        }
        if (Object.class == 0) {
            // goto LABEL_924;
        }
        if (lookup == 0) {
            // goto LABEL_924;
        }
        v518 = Object.lookup();
        // goto LABEL_924;
        v520 = env;
        if (Class.class == 0) {
            // goto LABEL_921;
        }
        v521 = NativeSupport.raw(a1, 3, Class.class, 0);
        v520 = env;
        // label LABEL_921:
        v751 = NativeSupport.raw(a1);
        // goto LABEL_1034;
        NativeSupport.raw(a1, v521, 2, v524);
        if (methodType == 0) {
            // goto LABEL_924;
        }
        v528 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_924;
        }
        // goto LABEL_924;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_924;
        }
        v530 = env;
        if (self.findStatic == 0) {
            v751 = NativeSupport.raw(a1);
            // goto LABEL_1034;
        }
        v1170 = NativeSupport.raw(a1, aBxes);
        v518.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_924;
        }
        v536 = env;
        v537 = NativeSupport.raw(a1, 3, Class.class, 0, v1170, v528);
        v536 = env;
        NativeSupport.raw(a1, v537, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_510;
        }
        v542 = env;
        if (Long.TYPE == 0) {
            v555 = NativeSupport.raw(a1);
            // goto LABEL_692;
        }
        v544 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v537[1] = v544;
        v537[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_510;
        }
        v547 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_510;
        }
        v536 = env;
        v549 = NativeSupport.raw(a1, 3, Object.class, 0, v537);
        v549[0] = v518;
        v549[1] = "\u00d2";
        v549[2] = v547;
        // label LABEL_510:
        v555 = NativeSupport.exceptionOccurred();
        // label LABEL_692:
        if ((v555 instanceof Pl) == 0) {
            Throw(v555);
            return;
        }
        // label LABEL_694:
        if (((int)(NativeSupport.raw(36672, v1194))) == 0) {
            v755 = Object.lookup();
            return;
            v757 = new Class[3];
            v757[0] = MethodHandles.Lookup.class;
            v757[1] = String.class;
            v757[2] = MethodType.class;
            v764 = MethodType.methodType();
            return;
            v755.findStatic();
            return;
            v769 = new Class[3];
            v769[0] = Object.class;
            v769[1] = Long.TYPE;
            v769[2] = Long.TYPE;
            v778 = MethodType.methodType();
            v780 = new Object[3];
            v780[0] = v755;
            v780[1] = "\u00d2";
            v780[2] = v778;
            v1194 = InternalUtil.invokeMethodHandle();
            v1194 = InternalUtil.spreadOf();
            v396 = NewGlobalRef(v1194);
            // label LABEL_723:
            v1194 = sub_46EF4360ED20(a1, 36672, v396);
            // goto LABEL_315;
        }
        // goto LABEL_315;
        v786 = NewGlobalRef(v1194);
        v1194 = sub_46EF4360ED20(a1, 36668, v786);
        // label LABEL_725:
        v520 = env;
        v788 = NativeSupport.raw(a1, 3, Object.class, 0, v195);
        v788[0] = v555;
        v794 = Long.valueOf();
        v788[1] = v794;
        v795 = Long.valueOf();
        v788[2] = v795;
        v799 = InternalUtil.invokeSpread();
        if (v799 != 0) {
            Throw();
        } else {
            v997 = env;
            if (NullPointerException.class == 0) {
                v751 = NativeSupport.raw(a1);
                // label LABEL_1034:
                v255 = env;
                v750 = NativeSupport.raw(a1, v751, Pl.class);
                // label LABEL_1036:
                if (v750 != 0) {
                    // label LABEL_1037:
                    // goto LABEL_694;
                }
                // label LABEL_917:
                Throw(v751);
                return;
                // label LABEL_1038:
                NativeSupport.raw(a1);
                // goto LABEL_917;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_924:
        v751 = NativeSupport.exceptionOccurred();
        // goto LABEL_1034;
        // goto LABEL_921;
        v555 = NativeSupport.raw(a1);
        // goto LABEL_692;
        v211 = NativeSupport.exceptionOccurred();
        // label LABEL_690:
        // goto LABEL_917;
        // goto LABEL_387;
        // goto LABEL_392;
        // label LABEL_387:
        v435 = NativeSupport.exceptionOccurred();
        // label LABEL_388:
        v255 = env;
        if (Pl.class == 0) {
            // goto LABEL_1038;
        }
        if ((NativeSupport.raw(a1, v435, Pl.class)) == 0) {
            // goto LABEL_917;
        }
        // label LABEL_396:
        if (((int)(NativeSupport.raw(36666, v1194))) == 0) {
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
            v465[1] = "\u00d2";
            v465[2] = v463;
            v1194 = InternalUtil.invokeMethodHandle();
            v1194 = InternalUtil.spreadOf();
            v396 = NewGlobalRef(v1194);
            // goto LABEL_723;
        }
        // label LABEL_315:
        v352 = new Object[3];
        v352[0] = v435;
        v357 = Long.valueOf();
        v352[1] = v357;
        v358 = Long.valueOf();
        v352[2] = v358;
        v362 = InternalUtil.invokeSpread();
        if (v362 != 0) {
            // label LABEL_325:
            Throw();
            return;
        }
        // goto LABEL_326;
        // label LABEL_392:
        v437 = NativeSupport.exceptionOccurred();
        // goto LABEL_394;
        // label LABEL_393:
        v437 = NativeSupport.raw(a1);
        // label LABEL_394:
        v350 = env;
        if ((NativeSupport.raw(a1, v437, Pl.class)) == 0) {
            // goto LABEL_917;
        }
        // goto LABEL_396;
        // label LABEL_425:
        NativeSupport.raw(a1);
        // goto LABEL_917;
        // goto LABEL_451;
        // label LABEL_453:
        v435 = NativeSupport.raw(a1);
        // goto LABEL_388;
        // label LABEL_452:
        v435 = NativeSupport.raw(a1);
        // goto LABEL_388;
        // goto LABEL_305;
        v348 = NativeSupport.raw(a1);
        // label LABEL_312:
        v350 = env;
        if (Pl.class == 0) {
            // goto LABEL_425;
        }
        if ((NativeSupport.raw(a1, v348, Pl.class)) == 0) {
            // goto LABEL_917;
        }
        // label LABEL_314:
        if (((int)(NativeSupport.raw(36651, v1194))) == 0) {
            v365 = Object.lookup();
            return;
            v367 = new Class[3];
            v367[0] = MethodHandles.Lookup.class;
            v367[1] = String.class;
            v367[2] = MethodType.class;
            v374 = MethodType.methodType();
            return;
            v365.findStatic();
            return;
            v379 = new Class[3];
            v379[0] = Object.class;
            v379[1] = Long.TYPE;
            v379[2] = Long.TYPE;
            v388 = MethodType.methodType();
            v390 = new Object[3];
            v390[0] = v365;
            v390[1] = "\u00d2";
            v390[2] = v388;
            v1194 = InternalUtil.invokeMethodHandle();
            v1194 = InternalUtil.spreadOf();
            v396 = NewGlobalRef(v1194);
            // goto LABEL_723;
        }
        // goto LABEL_315;
        // label LABEL_310:
        v348 = NativeSupport.exceptionOccurred();
        // goto LABEL_312;
        // label LABEL_305:
        v346 = NativeSupport.exceptionOccurred();
        // label LABEL_306:
        v255 = env;
        if (Pl.class == 0) {
            // goto LABEL_1038;
        }
        if ((NativeSupport.raw(a1, v346, Pl.class)) == 0) {
            // goto LABEL_917;
        }
        // goto LABEL_314;
        // goto LABEL_226;
        // goto LABEL_230;
        // label LABEL_226:
        v253 = NativeSupport.exceptionOccurred();
        // label LABEL_227:
        v255 = env;
        if (Pl.class == 0) {
            // goto LABEL_1038;
        }
        if ((NativeSupport.raw(a1, v253, Pl.class)) == 0) {
            // goto LABEL_917;
        }
        // goto LABEL_234;
        // label LABEL_300:
        v253 = NativeSupport.raw(a1);
        // goto LABEL_227;
    }

    // native EA: 0x46ef3aa488f0  ((La/Y5;)V)
    // lift confidence: low
    public void G(Y5 arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v25;
            long v27;
            long v32;
            long v33;
            long v38;
            long v40;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            byte v59;
            long v62;
            long v64;
            long v66;
            long v68;
            long v75;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v102;
            long v103;
            long v109;
            long v110;
            long v114;
            boolean v118;
            long v125;
            long v128;
            long v130;
            long v132;
            long v134;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            long v148;
            long v149;
            long v153;
            long v155;
            long v157;
            long v164;
            long v169;
            long v178;
            long v180;
            long v186;
            long v188;
            long v191;
            long v192;
            long v198;
            long v199;
            long v203;
            long v205;
            long v206;
            byte v207;
            long v209;
            long v210;
            long v216;
            long v218;
            long v224;
            long v226;
            long v227;
            long v232;
            long v236;
            long v238;
            long v244;
            long v246;
            long v248;
            long v255;
            long v261;
            long v267;
            long v270;
            long v272;
            long v278;
            long v280;
            long v283;
            long v287;
            long v289;
            long v295;
            long v296;
            long v301;
            long v303;
            long v306;
            long v307;
            long v310;
            long v315;
            long v316;
            long v320;
            long v322;
            long v324;
            long v331;
            long v336;
            long v345;
            long v347;
            long v353;
            long v358;
            long v363;
            long v365;
            long v374;
            long v377;
            long v379;
            long v383;
            long v388;
            long v391;
            long v398;
            long v402;
            long v404;
            long v408;
            long v410;
            long v416;
            long v418;
            long v421;
            long v426;
            long v432;
            long v435;
            long v444;
            long v446;
            long v450;
            long v452;
            long v453;
            long v457;
            long v458;
            long v464;
            long v465;
            long v469;
            long v471;
            long v472;
            byte v473;
            long v475;
            long v478;
            long v482;
            long v484;
            long v490;
            long v491;
            long v496;
            long v498;
            long v501;
            long v502;
            long v505;
            long v506;
            long v512;
            long v513;
            long v517;
            long v519;
            long v520;
            long v523;
            long v524;
            long v526;
            long v530;
            long v531;
            long v535;
            long v537;
            long v538;
            long v541;
            long v544;
            long v546;
            long v553;
            long v558;
            long v567;
            long v569;
            long v576;
            long v577;
            long v580;
            long v584;
            long v586;
            long v592;
            long v593;
            long v598;
            long v600;
            long v603;
            long v604;
            long v606;
            long v612;
            long v616;
            long v617;
            long v620;
            long v624;
            long v626;
            long v632;
            long v633;
            long v638;
            long v640;
            long v643;
            long v644;
            long v646;
            long v647;
            long v652;
            long v654;
            long v656;
            long v660;
            long v662;
            long v664;
            long v665;
            long v671;
            long v673;
            long v679;
            long v683;
            long v685;
            long v688;
            long v690;
            long v695;
            long v696;
            long v699;
            long v700;
            long v706;
            long v707;
            long v711;
            long v716;
            long v717;
            long v720;
            long v721;
            long v723;
            long v729;
            long v732;
            long v735;
            long v741;
            long v744;
            long v750;
            long v752;
            long v754;
            long v756;
            long v757;
            long v763;
            long v765;
            long v770;
            long v775;
            long v777;
            long v780;
            long v782;
            long v788;
            long v790;
            long v796;
            long v797;
            long v801;
            long v803;
            long v805;
            long v808;
            long v811;
            long v820;
            long v826;
            long v829;
            long v831;
            long v837;
            long v839;
            long v845;
            long v846;
            long v850;
            long v852;
            long v854;
            long v857;
            long v861;
            long v863;
            long v869;
            long v870;
            long v875;
            long v877;
            long v880;
            long v882;
            long v888;
            long v891;
            long v892;
            long v898;
            long v899;
            long v903;
            long v905;
            long v907;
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
            long v943;
            long v944;
            long v950;
            long v952;
            long v953;
            long v959;
            long v960;
            long v964;
            long v967;
            long v972;
            long v974;
            long v976;
            long v983;
            long v988;
            long v997;
            long v999;
            long v1005;
            long v1007;
            long v1009;
            long v1015;
            long v1017;
            long v1019;
            long v1026;
            long v1031;
            long v1040;
            long v1042;
            long v1048;
            long v1052;
            long v1054;
            long v1061;
            long v1062;
            long v1066;
            long v1068;
            long v1070;
            long v1077;
            long v1082;
            long v1091;
            long v1093;
            long v1099;
            long v1100;
            long v1107;
            long v1110;
            long v1112;
            long v1113;
            long v1120;
            long v1122;
            long v1129;
            long v1135;
            long v1138;
            long v1140;
            long v1146;
            long v1148;
            long v1154;
            long v1155;
            long v1160;
            long v1161;
            long v1163;
            long v1165;
            long v1171;
            long v1180;
            long v1187;
            long v1189;
            long v1195;
            long v1197;
            long v1201;
            long v1205;
            long v1209;
            int v1211;
            long v1216;
            long v1218;
            long v1219;
            long v1225;
            long v1227;
            long v1233;
            long v1236;
            long v1241;
            long v1243;
            long v1245;
            long v1251;
            long v1253;
            long v1254;
            long v1258;
            long v1262;
            long v1264;
            long v1266;
            long v1268;
            long v1270;
            long v1273;
            long v1275;
            long v1282;
            long v1287;
            long v1296;
            long v1298;
            long v1304;
            long v1306;
            long v1311;
            long v1312;
            long v1316;
            long v1317;
            long v1322;
            long v1324;
            long v1325;
            long v1332;
            long v1334;
            long v1337;
            long v1341;
            long v1347;
            long v1350;
            long v1352;
            long v1358;
            long v1360;
            long v1366;
            long v1367;
            long v1372;
            byte v1373;
            long v1375;
            long v1378;
            long v1380;
            long v1387;
            long v1392;
            long v1401;
            long v1403;
            long v1409;
            long v1411;
            long v1416;
            long v1417;
            long v1422;
            long v1425;
            long v1431;
            long v1433;
            long v1440;
            long v1448;
            long v1457;
            long v1459;
            long v1465;
            long v1467;
            long v1472;
            long v1473;
            long v1477;
            long v1483;
            long v1485;
            long v1492;
            long v1501;
            long v1508;
            long v1510;
            long v1516;
            long v1518;
            long v1522;
            long v1526;
            long v1530;
            int v1532;
            long v1534;
            long v1536;
            long v1537;
            long v1544;
            long v1546;
            long v1552;
            long v1555;
            long v1560;
            long v1562;
            long v1564;
            long v1570;
            long v1572;
            long v1576;
            long v1580;
            long v1584;
            long v1587;
            long v1589;
            long v1596;
            long v1605;
            long v1612;
            long v1614;
            long v1620;
            long v1622;
            long v1626;
            long v1630;
            long v1634;
            int v1636;
            int v1637;
            long v1645;
            long v1647;
            long v1648;
            long v1655;
            long v1657;
            long v1663;
            long v1666;
            long v1671;
            long v1673;
            long v1675;
            long v1681;
            long v1683;
            long v1687;
            long v1691;
            long v1700;
            long v1702;
            long v1709;
            long v1718;
            long v1725;
            long v1727;
            long v1733;
            long v1735;
            long v1739;
            long v1743;
            long v1747;
            int v1750;
            long v1751;
            long v1752;
            long v1754;
            long v1756;
            long v1758;
            long v1765;
            long v1770;
            long v1779;
            long v1781;
            long v1787;
            long v1789;
            long v1794;
            long v1795;
            long v1799;
            long v1804;
            long v1805;
            long v1809;
            long v1811;
            long v1818;
            long v1823;
            long v1832;
            long v1834;
            long v1840;
            long v1842;
            long v1847;
            long v1848;
            long v1852;
            long v1857;
            long v1858;
            long v1863;
            long v1865;
            long v1868;
            long v1870;
            long v1872;
            long v1875;
            long v1877;
            long v1878;
            long v1885;
            long v1887;
            long v1893;
            long v1895;
            long v1896;
            long v1901;
            long v1904;
            long v1906;
            long v1912;
            long v1914;
            long v1915;
            long v1921;
            long v1922;
            long v1926;
            long v1928;
            long v1931;
            long v1933;
            long v1940;
            long v1945;
            long v1954;
            long v1956;
            long v1962;
            long v1964;
            long v1969;
            long v1970;
            long v1974;
            long v1976;
            long v1977;
            long v1984;
            long v1986;
            long v1992;
            long v1993;
            long v1998;
            long v2000;
            long v2003;
            long v2005;
            long v2011;
            long v2016;
            long v2018;
            long v2021;
            long v2023;
            long v2025;
            long v2026;
            long v2029;
            long v2033;
            long v2035;
            long v2041;
            long v2042;
            long v2047;
            long v2049;
            long v2052;
            long v2054;
            long v2060;
            long v2062;
            long v2064;
            long v2071;
            long v2077;
            long v2085;
            long v2087;
            long v2093;
            long v2095;
            long v2100;
            long v2101;
            long v2104;
            long v2106;
            long v2108;
            long v2115;
            long v2120;
            long v2129;
            long v2131;
            long v2135;
            long v2137;
            long v2142;
            long v2143;
            long v2146;
            long v2148;
            long v2150;
            long v2157;
            long v2165;
            long v2174;
            long v2176;
            long v2180;
            long v2182;
            long v2187;
            long v2188;
            long v2192;
            long v2201;
            long v2202;
            byte v2203;
            long v2204;
            long v2207;
            long v2209;
            long v2216;
            long v2221;
            long v2230;
            long v2232;
            long v2238;
            long v2240;
            long v2245;
            long v2246;
            long v2247;
            long v2249;
            long v2255;
            long v2256;
            long v2260;
            long v2261;
            long v2264;
            long v2266;
            long v2273;
            long v2278;
            long v2287;
            long v2289;
            long v2295;
            long v2297;
            long v2302;
            long v2303;
            long v2307;
            long v2308;
            long v2310;
            long v2316;
            long v2317;
            long v2321;
            long v2326;
            long v2329;
            long v2334;
            long v2336;
            long v2343;
            long v2351;
            long v2361;
            long v2363;
            long v2369;
            long v2371;
            long v2376;
            long v2377;
            long v2381;
            long v2384;
            long v2386;
            long v2387;
            long v2394;
            long v2396;
            long v2401;
            long v2405;
            long v2407;
            long v2410;
            long v2412;
            long v2418;
            long v2420;
            long v2421;
            long v2427;
            long v2428;
            long v2432;
            long v2434;
            long v2440;
            long v2442;
            long v2443;
            long v2446;
            long v2450;
            long v2452;
            long v2458;
            long v2459;
            long v2464;
            long v2466;
            long v2469;
            long v2471;
            long v2477;
            long v2481;
            long v2486;
            long v2487;
            long v2490;
            long v2492;
            long v2494;
            long v2496;
            long v2498;
            long v2499;
            long v2506;
            long v2508;
            long v2514;
            long v2517;
            long v2522;
            long v2524;
            long v2526;
            long v2532;
            long v2534;
            long v2535;
            long v2539;
            long v2543;
            long v2547;
            long v2550;
            long v2555;
            byte v2556;
            long v2557;
            long v2560;
            long v2562;
            long v2569;
            long v2574;
            long v2583;
            long v2585;
            long v2591;
            long v2593;
            long v2598;
            long v2599;
            long v2603;
            long v2604;
            long v2606;
            long v2612;
            long v2613;
            long v2617;
            long v2618;
            long v2623;
            long v2625;
            long v2632;
            long v2637;
            long v2646;
            long v2648;
            long v2654;
            long v2656;
            long v2661;
            long v2662;
            long v2667;
            long v2673;
            long v2675;
            long v2678;
            long v2680;
            long v2687;
            long v2692;
            long v2701;
            long v2703;
            long v2709;
            long v2711;
            long v2716;
            long v2717;
            long v2721;
            long v2724;
            long v2726;
            long v2733;
            long v2738;
            long v2747;
            long v2749;
            long v2755;
            long v2757;
            long v2762;
            long v2763;
            long v2765;
            long v2773;
            long v2776;
            long v2778;
            long v2781;
            long v2784;
            long v2786;
            long v2788;
            long v2789;
            long v2791;
            long v2793;
            long v2803;
            long v2805;
            long v2813;
            long v2814;
            long v2833;
            long v2834;
            Object[] v2835 = new Object[4];
            long v2836;
            long v2838;
            long v2839;
            long v2840;
            long v2842;
            long v2843;
            long v2844;
            long v2845;
            long v2847;
            long v2848;

        if (hs.class == 0) {
            // goto LABEL_4;
        }
        if (hs.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = hs.a ^ 0x646F735492FF;
        if (((int)(NativeSupport.raw(36715, v2833))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v66 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v68[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v68[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v66.findStatic();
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
            v83 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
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
            v94[0] = v66;
            v94[1] = "\u00d2";
            v94[2] = v92;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v2833);
            v2833 = sub_46EF4360ED20(a1, 36715, v100);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v2834 = v21.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = hs.a ^ 0x602C68473D33;
        v2845 = v2834;
        if (v2834 != 0) {
            // goto LABEL_21;
        }
        if (((int)(NativeSupport.raw(36717, v2833))) != 0) {
            // goto LABEL_91;
        }
        if (Object.class == 0) {
            // goto LABEL_142;
        }
        if (lookup == 0) {
            // goto LABEL_142;
        }
        v134 = Object.lookup();
        // goto LABEL_142;
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_267;
        }
        v210 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_267;
        }
        NativeSupport.raw(a1, v210, 0, MethodHandles.Lookup.class);
        v209 = env;
        if (String.class == 0) {
            // goto LABEL_267;
        }
        NativeSupport.raw(a1, v210, 1, String.class);
        v209 = env;
        if (MethodType.class == 0) {
            // goto LABEL_267;
        }
        NativeSupport.raw(a1, v210, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_142;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        // goto LABEL_142;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_142;
        }
        v218 = env;
        if (self.findStatic == 0) {
            v135 = NativeSupport.raw(a1);
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, aBxes);
        v134.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (Boolean.class == 0) {
            // goto LABEL_142;
        }
        v224 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_384;
        }
        v2842 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v209 = env;
        // label LABEL_267:
        v135 = NativeSupport.raw(a1);
        // goto LABEL_143;
        NativeSupport.raw(a1, v226, 0, v227);
        if (Long.class == 0) {
            // goto LABEL_142;
        }
        v224 = env;
        if (Long.TYPE == 0) {
            // label LABEL_384:
            v135 = NativeSupport.raw(a1);
            // label LABEL_143:
            v137 = env;
            if (Pl.class == 0) {
                // goto LABEL_1912;
            }
            if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                if ((v135 instanceof Pl) == 0) {
                    // goto LABEL_2724;
                }
                // goto LABEL_291;
            }
            // goto LABEL_195;
        }
        v232 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v226[1] = v232;
        v226[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_142;
        }
        v236 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        v209 = env;
        if (Object.class == 0) {
            // goto LABEL_267;
        }
        v238 = NativeSupport.raw(a1, 3, Object.class, 0, v226, v216);
        v238[0] = v134;
        v238[1] = "q";
        v238[2] = v236;
        if (InternalUtil.class == 0) {
            // goto LABEL_142;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_142;
        }
        v2833 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_142;
        }
        v2833 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        v244 = NewGlobalRef(v2833);
        v2833 = sub_46EF4360ED20(a1, 36717, v244);
        // label LABEL_91:
        v102 = env;
        if (Object.class == 0) {
            v139 = NativeSupport.raw(a1);
            // label LABEL_193:
            v188 = env;
            if (Pl.class == 0) {
                // goto LABEL_449;
            }
            if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
                v207 = v139 instanceof Pl;
                // label LABEL_290:
                if (v207 == 0) {
                    // goto LABEL_2724;
                }
                // label LABEL_291:
                // label LABEL_292:
                if (((int)(NativeSupport.raw(36725, v2833))) != 0) {
                    // goto LABEL_293;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v322 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v324 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v324[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v324[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v324[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v331 = MethodType.methodType();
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
                v322.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v336 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v336[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v336[1] = Long.TYPE;
                v336[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v345 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v347 = new Object[3];
                v347[0] = v322;
                v347[1] = "\u00d2";
                v347[2] = v345;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v2833 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v2833 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v353 = NewGlobalRef(v2833);
                // goto LABEL_332;
            }
            // label LABEL_195:
            if (((int)(NativeSupport.raw(36721, v2833))) != 0) {
                // goto LABEL_196;
            }
            // label LABEL_212:
            v206 = NativeSupport.exceptionOccurred();
            // label LABEL_288:
            v132 = env;
            if (Pl.class == 0) {
                // goto LABEL_554;
            }
            v207 = NativeSupport.raw(a1, v206, Pl.class);
            // goto LABEL_290;
            v191 = env;
            if (Class.class == 0) {
                // goto LABEL_287;
            }
            v280 = NativeSupport.raw(a1, 3, Class.class, 0);
            v191 = env;
            // label LABEL_287:
            v206 = NativeSupport.raw(a1);
            // goto LABEL_288;
            NativeSupport.raw(a1, v280, 2, v283);
            if (methodType == 0) {
                // goto LABEL_212;
            }
            v287 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            // goto LABEL_212;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_212;
            }
            v289 = env;
            if (self.findStatic == 0) {
                v206 = NativeSupport.raw(a1);
                // goto LABEL_288;
            }
            v2773 = NativeSupport.raw(a1, aBxes);
            v205.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (Pl.class == 0) {
                // goto LABEL_2493;
            }
            v295 = env;
            v296 = NativeSupport.raw(a1, 3, Class.class, 0, v2773, v287);
            v295 = env;
            NativeSupport.raw(a1, v296, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_286;
            }
            v301 = env;
            if (Long.TYPE == 0) {
                v307 = NativeSupport.raw(a1);
                // goto LABEL_583;
            }
            v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v296[1] = v303;
            v296[2] = Long.TYPE;
            // label LABEL_286:
            // label LABEL_583:
            if ((v307 instanceof Pl) == 0) {
                // goto LABEL_2623;
            }
            // goto LABEL_292;
            v295 = env;
            v606 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
            v606[0] = v205;
            v606[1] = "\u00d2";
            v606[2] = v306;
            v2833 = InternalUtil.invokeMethodHandle();
            v2833 = InternalUtil.spreadOf();
            v612 = NewGlobalRef(v2833);
            v2833 = sub_46EF4360ED20(a1, 36721, v612);
            // label LABEL_196:
            v191 = env;
            v192 = NativeSupport.raw(a1, 3, Object.class, 0);
            v192[0] = v307;
            v198 = Long.valueOf();
            v192[1] = v198;
            v199 = Long.valueOf();
            v192[2] = v199;
            v203 = InternalUtil.invokeSpread();
            if (v203 != 0) {
                Throw();
            } else {
                v358 = env;
                if (NullPointerException.class == 0) {
                    v206 = NativeSupport.raw(a1);
                    // goto LABEL_288;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_212;
            // goto LABEL_287;
            // goto LABEL_286;
            v307 = NativeSupport.raw(a1);
            // goto LABEL_583;
        }
        v103 = NativeSupport.raw(a1, 3, Object.class, 0);
        v103[0] = v203;
        if (Long.class == 0) {
            // goto LABEL_147;
        }
        if (Long.class == 0) {
            // goto LABEL_147;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_147;
        }
        v109 = Long.valueOf();
        v103[1] = v109;
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        v110 = Long.valueOf();
        v103[2] = v110;
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_147;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_147;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_147;
        }
        v114 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_142:
            v135 = NativeSupport.exceptionOccurred();
            // goto LABEL_143;
        }
        // label LABEL_147:
        v139 = NativeSupport.exceptionOccurred();
        // goto LABEL_193;
        v2834 = (int)(v114.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (((int)v2834) == 0) {
            // goto LABEL_4;
        }
        if (self == 0) {
            v410 = env;
            if (NullPointerException.class == 0) {
                v62 = NativeSupport.raw(a1);
                v188 = env;
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    if ((v62 instanceof Pl) == 0) {
                        // goto LABEL_2724;
                    }
                    // goto LABEL_474;
                }
                // goto LABEL_431;
                // label LABEL_449:
                NativeSupport.raw(a1);
                // label LABEL_2494:
                // goto LABEL_2724;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_387:
                v62 = NativeSupport.exceptionOccurred();
                v137 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1912;
                }
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    if ((v62 instanceof Pl) == 0) {
                        // goto LABEL_2724;
                    }
                    // goto LABEL_474;
                }
                // goto LABEL_431;
            }
        }
        if (hs.class == 0) {
            // goto LABEL_428;
        }
        if (self.r == 0) {
            // goto LABEL_428;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        if (R4.class == 0) {
            // goto LABEL_428;
        }
        if (self.c == 0) {
            // goto LABEL_428;
        }
        if (self.r == 0) {
            v452 = env;
            if (NullPointerException.class == 0) {
                v453 = NativeSupport.raw(a1);
                // label LABEL_429:
                v188 = env;
                if ((NativeSupport.raw(a1, v453, Pl.class)) == 0) {
                    v473 = v453 instanceof Pl;
                    // label LABEL_473:
                    if (v473 == 0) {
                        // goto LABEL_2724;
                    }
                    // label LABEL_474:
                    // goto LABEL_475;
                }
                // label LABEL_431:
                if (((int)(NativeSupport.raw(36727, v2833))) != 0) {
                    // goto LABEL_432;
                }
                // label LABEL_448:
                v472 = NativeSupport.exceptionOccurred();
                // label LABEL_471:
                v141 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1276;
                }
                v473 = NativeSupport.raw(a1, v472, Pl.class);
                // goto LABEL_473;
                v457 = env;
                if (Class.class == 0) {
                    // goto LABEL_470;
                }
                v475 = NativeSupport.raw(a1, 3, Class.class, 0);
                v457 = env;
                // label LABEL_470:
                v472 = NativeSupport.raw(a1);
                // goto LABEL_471;
                NativeSupport.raw(a1, v475, 2, v478);
                if (methodType == 0) {
                    // goto LABEL_448;
                }
                v482 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                // goto LABEL_448;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_448;
                }
                v484 = env;
                if (self.findStatic == 0) {
                    v472 = NativeSupport.raw(a1);
                    // goto LABEL_471;
                }
                v2781 = NativeSupport.raw(a1, aBxes);
                v471.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (Pl.class == 0) {
                    // goto LABEL_2493;
                }
                v490 = env;
                v491 = NativeSupport.raw(a1, 3, Class.class, 0, v2781, v482);
                v490 = env;
                NativeSupport.raw(a1, v491, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_469;
                }
                v496 = env;
                if (Long.TYPE == 0) {
                    v502 = NativeSupport.raw(a1);
                    // goto LABEL_707;
                }
                v498 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v491[1] = v498;
                v491[2] = Long.TYPE;
                // label LABEL_469:
                // label LABEL_707:
                if ((v502 instanceof Pl) == 0) {
                    // goto LABEL_2623;
                }
                // label LABEL_475:
                if (((int)(NativeSupport.raw(36732, v2833))) != 0) {
                    // goto LABEL_476;
                }
                if (Object.class == 0) {
                    // goto LABEL_492;
                }
                if (lookup == 0) {
                    // goto LABEL_492;
                }
                v519 = Object.lookup();
                // goto LABEL_492;
                v576 = env;
                if (Class.class == 0) {
                    // goto LABEL_586;
                }
                v577 = NativeSupport.raw(a1, 3, Class.class, 0);
                v576 = env;
                // label LABEL_586:
                v520 = NativeSupport.raw(a1);
                // goto LABEL_493;
                NativeSupport.raw(a1, v577, 2, v580);
                if (methodType == 0) {
                    // goto LABEL_492;
                }
                v584 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_492;
                }
                // goto LABEL_492;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_492;
                }
                v586 = env;
                if (self.findStatic == 0) {
                    v520 = NativeSupport.raw(a1);
                    // goto LABEL_493;
                }
                v2784 = NativeSupport.raw(a1, aBxes);
                v519.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_492:
                    v520 = NativeSupport.exceptionOccurred();
                    // label LABEL_493:
                    v141 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1276;
                    }
                    if ((NativeSupport.raw(a1, v520, Pl.class)) == 0) {
                        // goto LABEL_2724;
                    }
                    // label LABEL_495:
                    // goto LABEL_496;
                }
                if (Pl.class == 0) {
                    // goto LABEL_2493;
                }
                v592 = env;
                v593 = NativeSupport.raw(a1, 3, Class.class, 0, v2784, v584);
                v592 = env;
                NativeSupport.raw(a1, v593, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_574;
                }
                v598 = env;
                if (Long.TYPE == 0) {
                    v604 = NativeSupport.raw(a1);
                    // goto LABEL_724;
                }
                v600 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v593[1] = v600;
                v593[2] = Long.TYPE;
                // label LABEL_574:
                // label LABEL_724:
                if ((v604 instanceof Pl) == 0) {
                    // goto LABEL_2623;
                }
                // label LABEL_496:
                if (((int)(NativeSupport.raw(36737, v2833))) != 0) {
                    // label LABEL_497:
                    v523 = env;
                    if (Object.class == 0) {
                        v541 = NativeSupport.raw(a1);
                        // goto LABEL_522;
                    }
                    v524 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v524[0] = v604;
                    // label LABEL_520:
                    v541 = NativeSupport.exceptionOccurred();
                    // label LABEL_522:
                    v132 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_554;
                    }
                    if ((NativeSupport.raw(a1, v541, Pl.class)) == 0) {
                        // goto LABEL_2724;
                    }
                    // goto LABEL_524;
                    v530 = v526.method();
                    v524[1] = v530;
                    v531 = Long.class.method();
                    v524[2] = v531;
                    v535 = InternalUtil.invokeSpread();
                    if (v535 != 0) {
                        Throw();
                    } else {
                        v656 = env;
                        if (NullPointerException.class == 0) {
                            v538 = NativeSupport.raw(a1);
                            // goto LABEL_514;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_513;
                    // goto LABEL_520;
                    // label LABEL_513:
                    v538 = NativeSupport.exceptionOccurred();
                    // label LABEL_514:
                    v141 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1276;
                    }
                    if ((NativeSupport.raw(a1, v538, Pl.class)) == 0) {
                        // goto LABEL_2724;
                    }
                    // goto LABEL_524;
                }
                if (Object.class == 0) {
                    // goto LABEL_513;
                }
                if (lookup == 0) {
                    // goto LABEL_513;
                }
                v537 = Object.lookup();
                // goto LABEL_513;
                v616 = env;
                if (Class.class == 0) {
                    // goto LABEL_607;
                }
                v617 = NativeSupport.raw(a1, 3, Class.class, 0);
                v616 = env;
                // label LABEL_607:
                v538 = NativeSupport.raw(a1);
                // goto LABEL_514;
                NativeSupport.raw(a1, v617, 2, v620);
                if (methodType == 0) {
                    // goto LABEL_513;
                }
                v624 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                // goto LABEL_513;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_513;
                }
                v626 = env;
                if (self.findStatic == 0) {
                    v538 = NativeSupport.raw(a1);
                    // goto LABEL_514;
                }
                v2786 = NativeSupport.raw(a1, aBxes);
                v537.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (Pl.class == 0) {
                    // goto LABEL_2493;
                }
                v632 = env;
                v633 = NativeSupport.raw(a1, 3, Class.class, 0, v2786, v624);
                v632 = env;
                NativeSupport.raw(a1, v633, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_605;
                }
                v638 = env;
                if (Long.TYPE == 0) {
                    v644 = NativeSupport.raw(a1);
                    // goto LABEL_736;
                }
                v640 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v633[1] = v640;
                v633[2] = Long.TYPE;
                // label LABEL_605:
                // label LABEL_736:
                if ((v644 instanceof Pl) == 0) {
                    // goto LABEL_2623;
                }
                // goto LABEL_525;
                v632 = env;
                v744 = NativeSupport.raw(a1, 3, Object.class, 0, v633);
                v744[0] = v537;
                v744[1] = "\u00d2";
                v744[2] = v643;
                v2833 = InternalUtil.invokeMethodHandle();
                v2833 = InternalUtil.spreadOf();
                v750 = NewGlobalRef(v2833);
                v2833 = sub_46EF4360ED20(a1, 36737, v750);
                // goto LABEL_497;
                // goto LABEL_605;
                v644 = NativeSupport.raw(a1);
                // goto LABEL_736;
                v592 = env;
                v735 = NativeSupport.raw(a1, 3, Object.class, 0, v593);
                v735[0] = v519;
                v735[1] = "\u00d2";
                v735[2] = v603;
                v2833 = InternalUtil.invokeMethodHandle();
                v2833 = InternalUtil.spreadOf();
                v741 = NewGlobalRef(v2833);
                v2833 = sub_46EF4360ED20(a1, 36732, v741);
                // label LABEL_476:
                v505 = env;
                if (Object.class == 0) {
                    v62 = NativeSupport.raw(a1);
                    v132 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_554;
                    }
                    if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                        // goto LABEL_2724;
                    }
                    // goto LABEL_495;
                }
                v506 = NativeSupport.raw(a1, 3, Object.class, 0);
                v506[0] = v644;
                v512 = Long.valueOf();
                v506[1] = v512;
                v513 = Long.valueOf();
                v506[2] = v513;
                v517 = InternalUtil.invokeSpread();
                if (v517 != 0) {
                    Throw();
                } else {
                    v654 = env;
                    if (NullPointerException.class == 0) {
                        v520 = NativeSupport.raw(a1);
                        // goto LABEL_493;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_492;
                // goto LABEL_574;
                v604 = NativeSupport.raw(a1);
                // goto LABEL_724;
                v490 = env;
                v723 = NativeSupport.raw(a1, 3, Object.class, 0, v491);
                v723[0] = v471;
                v723[1] = "\u00d2";
                v723[2] = v501;
                v2833 = InternalUtil.invokeMethodHandle();
                v2833 = InternalUtil.spreadOf();
                v729 = NewGlobalRef(v2833);
                v2833 = sub_46EF4360ED20(a1, 36727, v729);
                // label LABEL_432:
                v457 = env;
                v458 = NativeSupport.raw(a1, 3, Object.class, 0);
                v458[0] = v517;
                v464 = Long.valueOf();
                v458[1] = v464;
                v465 = Long.valueOf();
                v458[2] = v465;
                v469 = InternalUtil.invokeSpread();
                if (v469 != 0) {
                    Throw();
                } else {
                    v652 = env;
                    if (NullPointerException.class == 0) {
                        v472 = NativeSupport.raw(a1);
                        // goto LABEL_471;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_448;
                // goto LABEL_470;
                // goto LABEL_469;
                v502 = NativeSupport.raw(a1);
                // goto LABEL_707;
                // goto LABEL_449;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_428:
            v453 = NativeSupport.exceptionOccurred();
            // goto LABEL_429;
        }
        v2834 = (int)(v469.c());
        if (NativeSupport.hasException()) {
            // goto LABEL_387;
        }
        v118 = ((int)v2834) == 0;
        if (!v118) {
            if (self == 0) {
                v646 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_619;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_610:
                    v647 = NativeSupport.exceptionOccurred();
                    // goto LABEL_611;
                }
            }
            if (hs.class == 0) {
                // goto LABEL_610;
            }
            if (self.r == 0) {
                // goto LABEL_610;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_610;
            }
            if (R4.class == 0) {
                // goto LABEL_610;
            }
            if (self.e == 0) {
                // goto LABEL_610;
            }
            if (self.r != 0) {
                v2834 = (int)(self.r.e());
                if (((int)v2834) == 0) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v125 = Long.valueOf(v23);
                v23[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (hs.class == 0) {
                    // goto LABEL_4;
                }
                if (self.F == 0) {
                    // goto LABEL_4;
                }
                // label LABEL_132:
                self.F(v23);
                // goto LABEL_4;
                // goto LABEL_2726;
                // goto LABEL_4;
                // goto LABEL_610;
            }
            v646 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_610;
            // label LABEL_619:
            v647 = NativeSupport.raw(a1);
            // label LABEL_611:
            v137 = env;
            if (Pl.class == 0) {
                // goto LABEL_1912;
            }
            if ((NativeSupport.raw(a1, v647, Pl.class)) == 0) {
                if ((v647 instanceof Pl) == 0) {
                    // goto LABEL_2724;
                }
                // label LABEL_524:
                // label LABEL_525:
                if (((int)(NativeSupport.raw(36740, v2833))) != 0) {
                    // label LABEL_293:
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v310 = new Object[3];
                    v310[0] = v647;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v315 = Long.valueOf();
                    v310[1] = v315;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v316 = Long.valueOf();
                    v310[2] = v316;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v320 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v320 != 0) {
                        // goto LABEL_2713;
                    }
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_2726;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v544 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v546 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v546[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v546[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v546[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v553 = MethodType.methodType();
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
                v544.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v558 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v558[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v558[1] = Long.TYPE;
                v558[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v567 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v569 = new Object[3];
                v569[0] = v544;
                v569[1] = "\u00d2";
                v569[2] = v567;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v2833 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v2833 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v353 = NewGlobalRef(v2833);
                // label LABEL_332:
                v2833 = sub_46EF4360ED20(a1, 36740, v353);
                // goto LABEL_293;
            }
            // goto LABEL_495;
        }
        // label LABEL_21:
        if (self == 0) {
            v130 = env;
            if (NullPointerException.class == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_136:
                v62 = NativeSupport.exceptionOccurred();
                v132 = env;
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    // goto LABEL_2724;
                }
                // goto LABEL_151;
                // label LABEL_554:
                NativeSupport.raw(a1);
                // goto LABEL_2724;
            }
        }
        v128 = NativeSupport.exceptionOccurred();
        // label LABEL_149:
        v141 = env;
        if (Pl.class == 0) {
            // goto LABEL_1276;
        }
        if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
            // goto LABEL_2724;
        }
        // label LABEL_151:
        if (((int)(NativeSupport.raw(36745, v2833))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v155 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v157 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v157[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v157[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v157[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v164 = MethodType.methodType();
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
            v155.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v169 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v169[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v169[1] = Long.TYPE;
            v169[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v180 = new Object[3];
            v180[0] = v155;
            v180[1] = "\u00d2";
            v180[2] = v178;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v186 = NewGlobalRef(v2833);
            v2833 = sub_46EF4360ED20(a1, 36745, v186);
        }
        v143 = new Object[3];
        v143[0] = v128;
        v148 = Long.valueOf();
        v143[1] = v148;
        v149 = Long.valueOf();
        v143[2] = v149;
        v153 = InternalUtil.invokeSpread();
        if (v153 != 0) {
            // goto LABEL_2713;
        }
        if (NullPointerException.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_2726;
        // goto LABEL_4;
        v2834 = NativeSupport.getField(v153, v25);
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (((int)v2834) == 0) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(36746, v2833))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v246 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v248 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v248[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v248[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v248[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v255 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hs.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v2836 = v246.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v261 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v267 = GetStaticObjectField(Long.class);
            v261[0] = v267;
            v261[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v270 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v272 = new Object[3];
            v272[0] = v246;
            v272[1] = "\u00d2";
            v272[2] = v270;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v278 = NewGlobalRef(v2833);
            v2833 = sub_46EF4360ED20(a1, 36746, v278);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v27 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v32 = Long.valueOf();
        v27[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v33 = Long.valueOf();
        v27[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(36748, v2833))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v2836 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v363 = env;
            v2839 = NativeSupport.raw(a1, Boolean.class);
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v365 = new Class[1];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v365[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v2840 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CFi.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v374 = new Class[1];
            if (Pg.class == 0) {
                // goto LABEL_4;
            }
            v377 = env;
            NativeSupport.raw(a1, v374, 0);
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v2776 = (int)(((int)(v374 >>> 32)) >>> 32);
            v379 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hs.class == 0) {
                // goto LABEL_4;
            }
            v2776 = 6;
            v2844 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v383 = new Class[1];
            v383[0] = Pg.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v2842 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CallSite.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v388 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v391 = env;
            NativeSupport.raw(a1, v388, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v388[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v388[2] = MethodType.class;
            v388[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v388[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v388[5] = MethodType.class;
            v398 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v2836 = v2836.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v2778 = new Class[0];
            v402 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v404 = new Object[6];
            v404[0] = v2836;
            v404[1] = "test";
            v404[2] = v402;
            v404[3] = v2840;
            v404[4] = v2844;
            v404[5] = v2842;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v408 = NewGlobalRef(v2833);
            v2833 = sub_46EF4360ED20(a1, 36748, v408);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v40 = new Object[0];
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(36751, v2833))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v416 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v418 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v421 = env;
            NativeSupport.raw(a1, v418, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v418[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v418[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v426 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hs.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v2842 = v416.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v432 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v432[0] = Object.class;
            v435 = env;
            NativeSupport.raw(a1, v432, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v432[2] = Long.TYPE;
            v432[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v444 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v446 = new Object[3];
            v446[0] = v416;
            v446[1] = "q";
            v446[2] = v444;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v450 = NewGlobalRef(v2833);
            v2833 = sub_46EF4360ED20(a1, 36751, v450);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v46 = new Object[4];
        v46[0] = v38;
        v46[1] = v44;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v51 = Long.valueOf();
        v46[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v52 = Long.valueOf();
        v46[3] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v56 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C01.class == 0) {
            // goto LABEL_4;
        }
        if ((v56 instanceof C01) == 0) {
            // label LABEL_631:
            if (ClassCastException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_2726;
        }
        v2842 = hs.a ^ 0x4BE9D07FA83C;
        if (((int)v2845) != 0) {
            // label LABEL_54:
            v59 = v56 instanceof Boolean;
            if (v59 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_666;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_666;
                }
                if (v56 != 0) {
                    v2834 = (int)(v56.booleanValue());
                    if (NativeSupport.hasException()) {
                        v62 = NativeSupport.exceptionOccurred();
                        v64 = env;
                        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                            // goto LABEL_2724;
                        }
                        // goto LABEL_669;
                        // label LABEL_2723:
                        NativeSupport.raw(a1);
                        // goto LABEL_2724;
                    }
                    v2839 = hs.a ^ 0x6C436179CB1C;
                    if (((int)v2834) == 0) {
                        // goto LABEL_1071;
                    }
                    if (((int)(NativeSupport.raw(36763, v2833))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_823;
                        }
                        if (lookup == 0) {
                            // goto LABEL_823;
                        }
                        v754 = Object.lookup();
                        // goto LABEL_823;
                        v756 = env;
                        if (Class.class == 0) {
                            // goto LABEL_900;
                        }
                        v757 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v756 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_900;
                        }
                        NativeSupport.raw(a1, v757, 0, MethodHandles.Lookup.class);
                        v756 = env;
                        if (String.class == 0) {
                            // goto LABEL_900;
                        }
                        NativeSupport.raw(a1, v757, 1, String.class);
                        v756 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_900;
                        }
                        NativeSupport.raw(a1, v757, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_823;
                        }
                        v763 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_823;
                        }
                        // goto LABEL_823;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_823;
                        }
                        v765 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_1002;
                        }
                        v2789 = NativeSupport.raw(a1, aBxes);
                        v2838 = v754.findStatic();
                        // goto LABEL_823;
                        v756 = env;
                        if (Class.class == 0) {
                            // goto LABEL_900;
                        }
                        v770 = NativeSupport.raw(a1, 3, Class.class, 0, v2789, v763);
                        v756 = env;
                        if (Object.class == 0) {
                            // goto LABEL_900;
                        }
                        NativeSupport.raw(a1, v770, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_823;
                        }
                        v775 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_902:
                            v852 = NativeSupport.raw(a1);
                            // goto LABEL_1003;
                        }
                        v777 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v770[1] = v777;
                        v770[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_823;
                        }
                        v780 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_823;
                        }
                        v756 = env;
                        if (Object.class == 0) {
                            // goto LABEL_900;
                        }
                        v782 = NativeSupport.raw(a1, 3, Object.class, 0, v770);
                        v782[0] = v754;
                        v782[1] = "q";
                        v782[2] = v780;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_823;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_823;
                        }
                        v2833 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_823;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_823;
                        }
                        v2833 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_823;
                        }
                        v788 = NewGlobalRef(v2833);
                        v2833 = sub_46EF4360ED20(a1, 36763, v788);
                    }
                    v756 = env;
                    if (Object.class == 0) {
                        // goto LABEL_900;
                    }
                    v790 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v790[0] = v56;
                    if (Long.class == 0) {
                        // goto LABEL_823;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_823;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_823;
                    }
                    v796 = Long.valueOf();
                    v790[1] = v796;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    v797 = Long.valueOf();
                    v790[2] = v797;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_823;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_823;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_823;
                    }
                    v801 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    if (((int)(NativeSupport.raw(36767, v2833))) != 0) {
                        // goto LABEL_810;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_823;
                    }
                    if (lookup == 0) {
                        // goto LABEL_823;
                    }
                    v803 = Object.lookup();
                    // goto LABEL_823;
                    v756 = env;
                    if (Class.class == 0) {
                        // goto LABEL_900;
                    }
                    v805 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v756 = env;
                    // label LABEL_900:
                    v852 = NativeSupport.raw(a1);
                    // goto LABEL_1003;
                    NativeSupport.raw(a1, v805, 2, v808);
                    if (methodType == 0) {
                        // goto LABEL_823;
                    }
                    v811 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    // goto LABEL_823;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_823;
                    }
                    v765 = env;
                    NativeSupport.raw(a1, aBxes);
                    v2838 = v803.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_823;
                    }
                    v775 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v756 = env;
                    if (Class.class == 0) {
                        // goto LABEL_900;
                    }
                    v820 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v756 = env;
                    if (Object.class == 0) {
                        // goto LABEL_900;
                    }
                    NativeSupport.raw(a1, v820, 0, Object.class);
                    v775 = env;
                    v826 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v820[1] = v826;
                    v820[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_823;
                    }
                    v829 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    v756 = env;
                    v831 = NativeSupport.raw(a1, 3, Object.class, 0, v820, v811);
                    v831[0] = v803;
                    v831[1] = "\u00d2";
                    v831[2] = v829;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_823;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_823;
                    }
                    v2833 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_823;
                    }
                    v2833 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    v837 = NewGlobalRef(v2833);
                    v2833 = sub_46EF4360ED20(a1, 36767, v837);
                    // label LABEL_810:
                    v756 = env;
                    v839 = NativeSupport.raw(a1, 3, Object.class, 0, v790);
                    v839[0] = v801;
                    if (Long.class == 0) {
                        // goto LABEL_823;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_823;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_823;
                    }
                    v845 = Long.valueOf();
                    v839[1] = v845;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    v846 = Long.valueOf();
                    v839[2] = v846;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_823;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_823;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_823;
                    }
                    v850 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_823;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_823;
                    }
                    v2834 = (int)(v850.booleanValue());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_823;
                    }
                    if (((int)v2845) != 0) {
                        // goto LABEL_1082;
                    }
                    if (((int)v2834) != 0) {
                        // label LABEL_1071:
                        if (self == 0) {
                            if (NullPointerException.class == 0) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                        }
                        if (hs.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.r == 0) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (R4.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.X == 0) {
                            // goto LABEL_4;
                        }
                        if (self.r == 0) {
                            // label LABEL_1788:
                            if (NullPointerException.class == 0) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_2726;
                        }
                        v2834 = (int)(self.r.X());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)v2845) != 0) {
                            // label LABEL_1082:
                            // label LABEL_1280:
                            v2840 = 0;
                            if (self == 0) {
                                v1316 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_1329;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1327;
                                }
                            }
                            if (hs.class == 0) {
                                // goto LABEL_1327;
                            }
                            if (self.s == 0) {
                                // goto LABEL_1327;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1327;
                            }
                            if (((int)(NativeSupport.raw(36789, v2833))) != 0) {
                                // goto LABEL_1316;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_1327;
                            }
                            if (lookup == 0) {
                                // goto LABEL_1327;
                            }
                            v1322 = Object.lookup();
                            // goto LABEL_1327;
                            v1324 = env;
                            if (Class.class == 0) {
                                // goto LABEL_1330;
                            }
                            v1325 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v1324 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_1330;
                            }
                            NativeSupport.raw(a1, v1325, 0, MethodHandles.Lookup.class);
                            v1324 = env;
                            if (String.class == 0) {
                                // goto LABEL_1330;
                            }
                            NativeSupport.raw(a1, v1325, 1, String.class);
                            v1324 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_1330;
                            }
                            NativeSupport.raw(a1, v1325, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_1327;
                            }
                            v1332 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1327;
                            }
                            // goto LABEL_1327;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_1327;
                            }
                            v1334 = env;
                            if (self.findStatic == 0) {
                                v1375 = NativeSupport.raw(a1);
                                // goto LABEL_1332;
                            }
                            NativeSupport.raw(a1, aBxes);
                            v2843 = v1322.findStatic();
                            // label LABEL_1327:
                            v1375 = NativeSupport.exceptionOccurred();
                            // label LABEL_1332:
                            v64 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_2723;
                            }
                            if ((NativeSupport.raw(a1, v1375, Pl.class)) == 0) {
                                // goto LABEL_2724;
                            }
                            if (((int)(NativeSupport.raw(36791, v2833))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v1378 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1380 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1380[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1380[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1380[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v1387 = MethodType.methodType();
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
                                v1378.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1392 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1392[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v1392[1] = Long.TYPE;
                                v1392[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1401 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1403 = new Object[3];
                                v1403[0] = v1378;
                                v1403[1] = "\u00d2";
                                v1403[2] = v1401;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v2833 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v2833 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v1409 = NewGlobalRef(v2833);
                                v2833 = sub_46EF4360ED20(a1, 36791, v1409);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v1411 = new Object[3];
                            v1411[0] = v1375;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v1416 = Long.valueOf();
                            v1411[1] = v1416;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v1417 = Long.valueOf();
                            v1411[2] = v1417;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            // label LABEL_1377:
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v1425 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v1425 != 0) {
                                // goto LABEL_2713;
                            }
                            if (NullPointerException.class == 0) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_2726;
                            v1316 = env;
                            NativeSupport.raw(a1, v1337, TYPE);
                            v1324 = env;
                            if (Class.class == 0) {
                                // goto LABEL_1330;
                            }
                            v1341 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v1324 = env;
                            if (Object.class == 0) {
                                // goto LABEL_1330;
                            }
                            NativeSupport.raw(a1, v1341, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_1327;
                            }
                            v1316 = env;
                            v1347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v1341[1] = v1347;
                            v1341[2] = Long.TYPE;
                            v1350 = MethodType.methodType();
                            v1324 = env;
                            if (Object.class == 0) {
                                // goto LABEL_1330;
                            }
                            v1352 = NativeSupport.raw(a1, 3, Object.class, 0, v1341, v1332);
                            v1352[0] = v1322;
                            v1352[1] = "q";
                            v1352[2] = v1350;
                            v2833 = InternalUtil.invokeMethodHandle();
                            v2833 = InternalUtil.spreadOf();
                            v1358 = NewGlobalRef(v2833);
                            v2833 = sub_46EF4360ED20(a1, 36789, v1358);
                            // label LABEL_1316:
                            v1324 = env;
                            v1360 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v1360[0] = v1425;
                            if (Long.class == 0) {
                                // goto LABEL_1327;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_1327;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_1327;
                            }
                            v1366 = Long.valueOf();
                            v1360[1] = v1366;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1327;
                            }
                            v1367 = Long.valueOf();
                            v1360[2] = v1367;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1327;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_1327;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_1327;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_1327;
                            }
                            InternalUtil.invokeSpread();
                            v1372 = env;
                            if (NativeSupport.hasException()) {
                                v1375 = NativeSupport.raw(a1);
                                // goto LABEL_1332;
                            }
                            v1373 = NativeSupport.raw(a1);
                            v1317 = (int)v2840;
                            if (v1373 != 0) {
                                // goto LABEL_1327;
                            }
                            while (2) {
                                v2840 = v1317;
                                if (self == 0) {
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                }
                                if (hs.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.s == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (self == 0) {
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                }
                                if (self.X == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (((int)(NativeSupport.raw(36793, v2833))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1431 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1433 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1433[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1433[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1433[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1440 = MethodType.methodType();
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
                                    v2843 = v1431.findStatic();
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
                                    v1448 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1448[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1448[1] = Long.TYPE;
                                    v1448[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1457 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1459 = new Object[3];
                                    v1459[0] = v1431;
                                    v1459[1] = "q";
                                    v1459[2] = v1457;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2833 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2833 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v1465 = NewGlobalRef(v2833);
                                    v2833 = sub_46EF4360ED20(a1, 36793, v1465);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1467 = new Object[3];
                                v1467[0] = self.X;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v1472 = Long.valueOf();
                                v1467[1] = v1472;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v1473 = Long.valueOf();
                                v1467[2] = v1473;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                v1477 = InternalUtil.invokeSpread();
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
                                if (aD.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (aD.h == 0) {
                                    // goto LABEL_4;
                                }
                                v2834 = aD.h(self.s);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (((int)v2845) == 0) {
                                    v2843 = v2834;
                                    if (((int)v2834) != 0) {
                                        v2834 = v2843;
                                        if (((int)(NativeSupport.raw(36794, v2833))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1483 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1485 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1485[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1485[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1485[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1492 = MethodType.methodType();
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
                                            v1483.findStatic();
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
                                            v1501 = new Class[2];
                                            v1501[0] = Integer.TYPE;
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1501[1] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1508 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1510 = new Object[3];
                                            v1510[0] = v1483;
                                            v1510[1] = "v";
                                            v1510[2] = v1508;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v2833 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v2833 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v1516 = NewGlobalRef(v2833);
                                            v2833 = sub_46EF4360ED20(a1, 36794, v1516);
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1518 = new Object[2];
                                        if (Integer.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Integer.valueOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1522 = Integer.valueOf();
                                        v1518[0] = v1522;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1526 = Long.valueOf();
                                        v1518[1] = v1526;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1530 = InternalUtil.invokeSpread();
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
                                        v1532 = v2834 ^ ((int)(v1530.intValue()));
                                        v2834 = 0;
                                        // goto LABEL_1531;
                                    }
                                    v2834 = 0;
                                    if (((int)(NativeSupport.raw(36795, v2833))) != 0) {
                                        // label LABEL_1514:
                                        v1536 = env;
                                        v1572 = NativeSupport.raw(a1, 2, Object.class, 0);
                                        v1576 = Integer.valueOf();
                                        v1572[0] = v1576;
                                        v1580 = Long.valueOf();
                                        v1572[1] = v1580;
                                        v1584 = InternalUtil.invokeSpread();
                                        v1532 = v2834 ^ ((int)(v1584.intValue()));
                                        v2834 = 0;
                                        // label LABEL_1531:
                                        // label LABEL_1532:
                                        v2843 = hs.a ^ 0x4CFD99402708BA60;
                                        v2848 = hs.a ^ 0x7C5350BF26B05594;
                                        while (1) {
                                            v2844 = v2840;
                                            v2834 = v1532 ^ 0;
                                            if (((int)(NativeSupport.raw(36883, v2833))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1587 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1589 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1589[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1589[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1589[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1596 = MethodType.methodType();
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
                                                v1587.findStatic();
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
                                                v1605 = new Class[2];
                                                v1605[0] = Integer.TYPE;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1605[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1612 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1614 = new Object[3];
                                                v1614[0] = v1587;
                                                v1614[1] = "v";
                                                v1614[2] = v1612;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v2833 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v2833 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v1620 = NewGlobalRef(v2833);
                                                v2833 = sub_46EF4360ED20(a1, 36883, v1620);
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1622 = new Object[2];
                                            if (Integer.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Integer.valueOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1626 = Integer.valueOf();
                                            v1622[0] = v1626;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.valueOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1630 = Long.valueOf();
                                            v1622[1] = v1630;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeSpread == 0) {
                                                // goto LABEL_4;
                                            }
                                            v1634 = InternalUtil.invokeSpread();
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
                                            v1636 = v2834 ^ ((int)(v1634.intValue()));
                                            v2834 = v2834 ^ ((int)(v1634.intValue()));
                                            if (((int)v2844) >= 0xFF) {
                                            } else {
                                                v1637 = v2844 + 1;
                                            }
                                            v2844 = v1637;
                                            if (v2834 != 2) {
                                                break;
                                            }
                                            if (self == 0) {
                                                if (NullPointerException.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                            }
                                            if (hs.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.r == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (R4.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.r == 0) {
                                                // goto LABEL_1785;
                                            }
                                            v2834 = (int)(self.r.a());
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v2847 = v2834;
                                            if (((int)v2834) != 0) {
                                                v2834 = v2847;
                                                if (((int)(NativeSupport.raw(36802, v2833))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v1645 = Object.lookup();
                                                    // goto LABEL_1680;
                                                    v1647 = env;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_1679;
                                                    }
                                                    v1648 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                    v1647 = env;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_1679;
                                                    }
                                                    NativeSupport.raw(a1, v1648, 0, MethodHandles.Lookup.class);
                                                    v1647 = env;
                                                    if (String.class == 0) {
                                                        // goto LABEL_1679;
                                                    }
                                                    NativeSupport.raw(a1, v1648, 1, String.class);
                                                    v1647 = env;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_1679;
                                                    }
                                                    NativeSupport.raw(a1, v1648, 2, MethodType.class);
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v1655 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1680;
                                                    }
                                                    // goto LABEL_1680;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v1657 = env;
                                                    if (self.findStatic == 0) {
                                                        v1751 = NativeSupport.raw(a1);
                                                        // goto LABEL_1743;
                                                    }
                                                    NativeSupport.raw(a1, "a");
                                                    v1645.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1680;
                                                    }
                                                    if (Integer.class == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v1663 = env;
                                                    if (Integer.TYPE == 0) {
                                                        // goto LABEL_1742;
                                                    }
                                                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                                    v1647 = env;
                                                    if (Class.class == 0) {
                                                        // label LABEL_1679:
                                                        v1751 = NativeSupport.raw(a1);
                                                        // goto LABEL_1743;
                                                    }
                                                    v1666 = NativeSupport.raw(a1, 2, Class.class, 0);
                                                    v1666[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v1663 = env;
                                                    if (Long.TYPE == 0) {
                                                        // label LABEL_1742:
                                                        v1751 = NativeSupport.raw(a1);
                                                        // label LABEL_1743:
                                                        v1754 = env;
                                                        if ((NativeSupport.raw(a1, v1751, Pl.class)) != 0) {
                                                            if (((int)(NativeSupport.raw(36805, v2833))) == 0) {
                                                                v1809 = Object.lookup();
                                                                v1811 = new Class[3];
                                                                v1811[0] = MethodHandles.Lookup.class;
                                                                v1811[1] = String.class;
                                                                v1811[2] = MethodType.class;
                                                                v1818 = MethodType.methodType();
                                                                v1809.findStatic();
                                                                v1823 = new Class[3];
                                                                v1823[0] = Object.class;
                                                                v1823[1] = Long.TYPE;
                                                                v1823[2] = Long.TYPE;
                                                                v1832 = MethodType.methodType();
                                                                v1834 = new Object[3];
                                                                v1834[0] = v1809;
                                                                v1834[1] = "\u00d2";
                                                                v1834[2] = v1832;
                                                                v2833 = InternalUtil.invokeMethodHandle();
                                                                v2833 = InternalUtil.spreadOf();
                                                                v1840 = NewGlobalRef(v2833);
                                                                v2833 = sub_46EF4360ED20(a1, 36805, v1840);
                                                                // goto LABEL_1774;
                                                                // goto LABEL_4;
                                                            }
                                                            // label LABEL_1774:
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v1842 = new Object[3];
                                                            v1842[0] = v1751;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.valueOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v1847 = Long.valueOf();
                                                            v1842[1] = v1847;
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v1848 = Long.valueOf();
                                                            v1842[2] = v1848;
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.invokeSpread == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v1852 = InternalUtil.invokeSpread();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v1852 != 0) {
                                                                // label LABEL_2713:
                                                                Throw();
                                                                // goto LABEL_4;
                                                            }
                                                            // label LABEL_1785:
                                                            if (NullPointerException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // label LABEL_2726:
                                                            // goto LABEL_4;
                                                        }
                                                        // label LABEL_2724:
                                                        Throw(v1751);
                                                        // goto LABEL_4;
                                                        // label LABEL_1910:
                                                        NativeSupport.raw(a1);
                                                        // goto LABEL_2724;
                                                    }
                                                    v1671 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                    v1666[1] = v1671;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v1673 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v1647 = env;
                                                    if (Object.class == 0) {
                                                        // goto LABEL_1679;
                                                    }
                                                    v1675 = NativeSupport.raw(a1, 3, Object.class, 0, v1666, v1655);
                                                    v1675[0] = v1645;
                                                    v1675[1] = "v";
                                                    v1675[2] = v1673;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v2833 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1680;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v2833 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1680;
                                                    }
                                                    v1681 = NewGlobalRef(v2833);
                                                    v2833 = sub_46EF4360ED20(a1, 36802, v1681);
                                                }
                                                v1647 = env;
                                                if (Object.class == 0) {
                                                    // goto LABEL_1679;
                                                }
                                                v1683 = NativeSupport.raw(a1, 2, Object.class, 0);
                                                if (Integer.class == 0) {
                                                    // goto LABEL_1680;
                                                }
                                                if (Integer.class == 0) {
                                                    // goto LABEL_1680;
                                                }
                                                if (Integer.valueOf == 0) {
                                                    // goto LABEL_1680;
                                                }
                                                v1687 = Integer.valueOf();
                                                v1683[0] = v1687;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_1680;
                                                }
                                                if (Long.class == 0) {
                                                    // goto LABEL_1680;
                                                }
                                                if (Long.class == 0) {
                                                    // goto LABEL_1680;
                                                }
                                                if (Long.valueOf == 0) {
                                                    // goto LABEL_1680;
                                                }
                                                v1691 = Long.valueOf();
                                                v1683[1] = v1691;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_1680;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_1680;
                                                }
                                                // label LABEL_1680:
                                                v1751 = NativeSupport.exceptionOccurred();
                                                // goto LABEL_1743;
                                            } else {
                                                v2834 = 0;
                                                if (((int)(NativeSupport.raw(36799, v2833))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1700 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1702 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1702[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1702[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1702[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1709 = MethodType.methodType();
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
                                                    v1700.findStatic();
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
                                                    v1718 = new Class[2];
                                                    v1718[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1718[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1725 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1727 = new Object[3];
                                                    v1727[0] = v1700;
                                                    v1727[1] = "v";
                                                    v1727[2] = v1725;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v2833 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v2833 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v1733 = NewGlobalRef(v2833);
                                                    v2833 = sub_46EF4360ED20(a1, 36799, v1733);
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1735 = new Object[2];
                                                if (Integer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Integer.valueOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1739 = Integer.valueOf();
                                                v1735[0] = v1739;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.valueOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1743 = Long.valueOf();
                                                v1735[1] = v1743;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v1747 = InternalUtil.invokeSpread();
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
                                            }
                                            v1750 = v2834 ^ ((int)(v1747.intValue()));
                                            v2834 = 0;
                                        }
                                        switch (v2834) {
                                            case 0:
                                                // goto LABEL_4;
                                            case 1:
                                                // goto LABEL_1729;
                                            case 3:
                                                v1317 = v2844;
                                                continue;
                                            case 4:
                                                // goto LABEL_1280;
                                            case 5:
                                                if (Object.class == 0) {
                                                    v62 = NativeSupport.exceptionOccurred();
                                                    v137 = env;
                                                    if (Pl.class == 0) {
                                                        // goto LABEL_1912;
                                                    }
                                                    if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                                                        if ((v62 instanceof Pl) == 0) {
                                                            // goto LABEL_2724;
                                                        }
                                                        // goto LABEL_2561;
                                                    }
                                                    // goto LABEL_1916;
                                                }
                                                // goto LABEL_1820;
                                                if (Long.class == 0) {
                                                    // goto LABEL_1820;
                                                }
                                                if (Long.class == 0) {
                                                    // goto LABEL_1820;
                                                }
                                                v1857 = env;
                                                if (Long.valueOf == 0) {
                                                    v1868 = NativeSupport.raw(a1);
                                                    // goto LABEL_1914;
                                                }
                                                if ((NativeSupport.hasException()) || (, v1858 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , v2839[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
                                                    // label LABEL_1802:
                                                    v137 = env;
                                                    if (Pl.class == 0) {
                                                        // goto LABEL_1912;
                                                    }
                                                    if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                                                        if ((v62 instanceof Pl) == 0) {
                                                            // goto LABEL_2724;
                                                        }
                                                        // label LABEL_2561:
                                                        // goto LABEL_2136;
                                                    }
                                                    // label LABEL_1916:
                                                    if (((int)(NativeSupport.raw(36806, v2833))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_2418;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_2418;
                                                        }
                                                        v1974 = Object.lookup();
                                                        // goto LABEL_2418;
                                                        v1976 = env;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_2415;
                                                        }
                                                        v1977 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                        v1976 = env;
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_2415;
                                                        }
                                                        NativeSupport.raw(a1, v1977, 0, MethodHandles.Lookup.class);
                                                        v1976 = env;
                                                        if (String.class == 0) {
                                                            // goto LABEL_2415;
                                                        }
                                                        NativeSupport.raw(a1, v1977, 1, String.class);
                                                        v1976 = env;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_2415;
                                                        }
                                                        NativeSupport.raw(a1, v1977, 2, MethodType.class);
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_2418;
                                                        }
                                                        v1984 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2418;
                                                        }
                                                        // goto LABEL_2418;
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_2418;
                                                        }
                                                        v1986 = env;
                                                        if (self.findStatic == 0) {
                                                            v2204 = NativeSupport.raw(a1);
                                                            // goto LABEL_2558;
                                                        }
                                                        v2803 = NativeSupport.raw(a1, aBxes);
                                                        v1974.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2418;
                                                        }
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_2493;
                                                        }
                                                        v1992 = env;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_1945;
                                                        }
                                                        v1993 = NativeSupport.raw(a1, 3, Class.class, 0, v2803, v1984);
                                                        v1992 = env;
                                                        if (Object.class == 0) {
                                                            // goto LABEL_1945;
                                                        }
                                                        NativeSupport.raw(a1, v1993, 0, Object.class);
                                                        if (Long.class == 0) {
                                                            // goto LABEL_1944;
                                                        }
                                                        v1998 = env;
                                                        if (Long.TYPE == 0) {
                                                            v2011 = NativeSupport.raw(a1);
                                                            // goto LABEL_2134;
                                                        }
                                                        v2000 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                        v1993[1] = v2000;
                                                        v1993[2] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_1944;
                                                        }
                                                        v2003 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_1944;
                                                        }
                                                        v1992 = env;
                                                        if (Object.class == 0) {
                                                            // label LABEL_1945:
                                                            v2011 = NativeSupport.raw(a1);
                                                            // goto LABEL_2134;
                                                        }
                                                        v2005 = NativeSupport.raw(a1, 3, Object.class, 0, v1993);
                                                        v2005[0] = v1974;
                                                        v2005[1] = "\u00d2";
                                                        v2005[2] = v2003;
                                                        // label LABEL_1944:
                                                        v2011 = NativeSupport.exceptionOccurred();
                                                        // label LABEL_2134:
                                                        if ((v2011 instanceof Pl) == 0) {
                                                            // goto LABEL_2623;
                                                        }
                                                        // label LABEL_2136:
                                                        if (((int)(NativeSupport.raw(36808, v2833))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2207 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2209 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2209[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2209[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2209[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2216 = MethodType.methodType();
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
                                                            v2207.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2221 = new Class[3];
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2221[0] = Object.class;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2221[1] = Long.TYPE;
                                                            v2221[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2230 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2232 = new Object[3];
                                                            v2232[0] = v2207;
                                                            v2232[1] = "\u00d2";
                                                            v2232[2] = v2230;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2238 = NewGlobalRef(v2833);
                                                            v2833 = sub_46EF4360ED20(a1, 36808, v2238);
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2240 = new Object[3];
                                                        v2240[0] = v2011;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2245 = Long.valueOf();
                                                        v2240[1] = v2245;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2246 = Long.valueOf();
                                                        v2240[2] = v2246;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_1377;
                                                        v2247 = NewGlobalRef(v2833);
                                                        v2833 = sub_46EF4360ED20(a1, 36806, v2247);
                                                    }
                                                    v1976 = env;
                                                    v2249 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                    v2249[0] = v2011;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_2418;
                                                    }
                                                    if (Long.class == 0) {
                                                        // goto LABEL_2418;
                                                    }
                                                    if (Long.valueOf == 0) {
                                                        // goto LABEL_2418;
                                                    }
                                                    v2255 = Long.valueOf();
                                                    v2249[1] = v2255;
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_2418;
                                                    }
                                                    v2256 = Long.valueOf();
                                                    v2249[2] = v2256;
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_2418;
                                                    }
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_2418;
                                                    }
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_2418;
                                                    }
                                                    if (InternalUtil.invokeSpread == 0) {
                                                        // goto LABEL_2418;
                                                    }
                                                    v2260 = InternalUtil.invokeSpread();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_2418;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_2418;
                                                    }
                                                    if (v2260 != 0) {
                                                        Throw();
                                                        // goto LABEL_2418;
                                                    }
                                                    // label LABEL_2416:
                                                    v2490 = env;
                                                    if (NullPointerException.class == 0) {
                                                        v2204 = NativeSupport.raw(a1);
                                                        // label LABEL_2558:
                                                        v2021 = env;
                                                        v2203 = NativeSupport.raw(a1, v2204, Pl.class);
                                                        // label LABEL_2560:
                                                        if (v2203 == 0) {
                                                            // goto LABEL_2724;
                                                        }
                                                        // goto LABEL_2561;
                                                        // label LABEL_2716:
                                                        NativeSupport.raw(a1);
                                                        // goto LABEL_2724;
                                                    }
                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                    // label LABEL_2418:
                                                    v2204 = NativeSupport.exceptionOccurred();
                                                    // goto LABEL_2558;
                                                    // label LABEL_2415:
                                                    v2204 = NativeSupport.raw(a1);
                                                    // goto LABEL_2558;
                                                }
                                                if (hs.class == 0) {
                                                    // goto LABEL_1820;
                                                }
                                                if (self.j == 0) {
                                                    // goto LABEL_1820;
                                                }
                                                if (v2260 != 0) {
                                                    v2834 = v2260.j(0x67B5E0F514FAD617);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1802;
                                                    }
                                                    v118 = ((int)v2834) == 0;
                                                    if (v118) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_2418;
                                                        }
                                                        // goto LABEL_2418;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_2418;
                                                        }
                                                        if (Long.class == 0) {
                                                            // goto LABEL_2418;
                                                        }
                                                        v1976 = env;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2418;
                                                        }
                                                        v2016 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                                                        v2842[0] = /*value unresolved*/ null;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2418;
                                                        }
                                                        if (hs.class == 0) {
                                                            // goto LABEL_2418;
                                                        }
                                                        if (self.z == 0) {
                                                            // goto LABEL_2418;
                                                        }
                                                        self.z(v2842);
                                                        // goto LABEL_4;
                                                        // goto LABEL_2418;
                                                        // goto LABEL_2416;
                                                        // goto LABEL_2415;
                                                    }
                                                    if (self == 0) {
                                                        v1872 = env;
                                                        if (NullPointerException.class == 0) {
                                                            v2018 = NativeSupport.raw(a1);
                                                            // goto LABEL_1967;
                                                        }
                                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_1871;
                                                        }
                                                    }
                                                    if (hs.class == 0) {
                                                        // goto LABEL_1966;
                                                    }
                                                    if (self.X == 0) {
                                                        // goto LABEL_1966;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1871;
                                                    }
                                                    if (((int)(NativeSupport.raw(36809, v2833))) != 0) {
                                                        // label LABEL_1858:
                                                        v1914 = env;
                                                        v1915 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                        v1915[0] = self.X;
                                                        v1921 = Long.valueOf();
                                                        v1915[1] = v1921;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_1871;
                                                        }
                                                        v1922 = Long.valueOf();
                                                        v1915[2] = v1922;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_1871;
                                                        }
                                                        v1926 = InternalUtil.invokeSpread();
                                                        v2834 = (int)(v1926.booleanValue());
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_1871;
                                                        }
                                                        if (((int)v2834) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_2262;
                                                            }
                                                            // goto LABEL_2262;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_2262;
                                                            }
                                                            if (Long.class == 0) {
                                                                // goto LABEL_2262;
                                                            }
                                                            v2025 = env;
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_2262;
                                                            }
                                                            v2326 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                                                            v2842[0] = /*value unresolved*/ null;
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_2262;
                                                            }
                                                            if (hs.class == 0) {
                                                                // goto LABEL_2262;
                                                            }
                                                            if (self.z == 0) {
                                                                // goto LABEL_2262;
                                                            }
                                                            self.z(v2842);
                                                            // goto LABEL_4;
                                                            // goto LABEL_2262;
                                                            // goto LABEL_2260;
                                                            // goto LABEL_2259;
                                                        }
                                                        if (((int)(NativeSupport.raw(36839, v2833))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2062 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2064 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2064[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2064[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2064[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2071 = MethodType.methodType();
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
                                                            v2839 = v2062.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2077 = new Class[2];
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2077[0] = Long.TYPE;
                                                            v2077[1] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2085 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2087 = new Object[3];
                                                            v2087[0] = v2062;
                                                            v2087[1] = "\u00d0";
                                                            v2087[2] = v2085;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2093 = NewGlobalRef(v2833);
                                                            v2833 = sub_46EF4360ED20(a1, 36839, v2093);
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2095 = new Object[2];
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2100 = Long.valueOf();
                                                        v2095[0] = v2100;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2101 = Long.valueOf();
                                                        v2095[1] = v2101;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2104 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(36842, v2833))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2106 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2108 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2108[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2108[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2108[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2115 = MethodType.methodType();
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
                                                            v2840 = v2106.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2120 = new Class[3];
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2120[0] = Object.class;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2120[1] = Long.TYPE;
                                                            v2120[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2129 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2131 = new Object[3];
                                                            v2131[0] = v2106;
                                                            v2131[1] = "q";
                                                            v2131[2] = v2129;
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2135 = NewGlobalRef(v2833);
                                                            v2833 = sub_46EF4360ED20(a1, 36842, v2135);
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2137 = new Object[3];
                                                        v2137[0] = v2104;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2142 = Long.valueOf();
                                                        v2137[1] = v2142;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2143 = Long.valueOf();
                                                        v2137[2] = v2143;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2146 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(36845, v2833))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2148 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2150 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2150[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2150[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2150[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2157 = MethodType.methodType();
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
                                                            v2840 = v2148.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Boolean.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Boolean.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2165 = new Class[3];
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2165[0] = Object.class;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2165[1] = Long.TYPE;
                                                            v2165[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2174 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2176 = new Object[3];
                                                            v2176[0] = v2148;
                                                            v2176[1] = "q";
                                                            v2176[2] = v2174;
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2180 = NewGlobalRef(v2833);
                                                            v2833 = sub_46EF4360ED20(a1, 36845, v2180);
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2182 = new Object[3];
                                                        v2182[0] = v2146;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2187 = Long.valueOf();
                                                        v2182[1] = v2187;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2188 = Long.valueOf();
                                                        v2182[2] = v2188;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2192 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Boolean.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.booleanValue == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2834 = (int)(v2192.booleanValue());
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v118 = ((int)v2834) == 0;
                                                        if (!v118) {
                                                            if (self == 0) {
                                                                if (NullPointerException.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                            if (hs.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.r == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (R4.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.F == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.r == 0) {
                                                                // goto LABEL_2537;
                                                            }
                                                            v2834 = self.r.F();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (IR.class == 0) {
                                                                v62 = NativeSupport.exceptionOccurred();
                                                                v188 = env;
                                                                if (Pl.class == 0) {
                                                                    // goto LABEL_449;
                                                                }
                                                                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                                                                    if ((v62 instanceof Pl) == 0) {
                                                                        // goto LABEL_2724;
                                                                    }
                                                                    // label LABEL_2722:
                                                                    // label LABEL_2498:
                                                                    if (((int)(NativeSupport.raw(36854, v2833))) == 0) {
                                                                        if (Object.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (lookup == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2560 = Object.lookup();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        // goto LABEL_4;
                                                                        if (Class.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2562 = new Class[3];
                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2562[0] = MethodHandles.Lookup.class;
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2562[1] = String.class;
                                                                        if (MethodType.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2562[2] = MethodType.class;
                                                                        if (MethodType.methodType == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2569 = MethodType.methodType();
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
                                                                        v2560.findStatic();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        // goto LABEL_4;
                                                                        if (Class.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2574 = new Class[3];
                                                                        if (Object.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2574[0] = Object.class;
                                                                        if (Long.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Long.TYPE == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2574[1] = Long.TYPE;
                                                                        v2574[2] = Long.TYPE;
                                                                        if (MethodType.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2583 = MethodType.methodType();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Object.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2585 = new Object[3];
                                                                        v2585[0] = v2560;
                                                                        v2585[1] = "\u00d2";
                                                                        v2585[2] = v2583;
                                                                        if (InternalUtil.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2833 = InternalUtil.invokeMethodHandle();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (InternalUtil.spreadOf == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2833 = InternalUtil.spreadOf();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2591 = NewGlobalRef(v2833);
                                                                        v2833 = sub_46EF4360ED20(a1, 36854, v2591);
                                                                    }
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2593 = new Object[3];
                                                                    v2593[0] = v62;
                                                                    if (Long.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Long.valueOf == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2598 = Long.valueOf();
                                                                    v2593[1] = v2598;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2599 = Long.valueOf();
                                                                    v2593[2] = v2599;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2603 = InternalUtil.invokeSpread();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (v2603 != 0) {
                                                                        // goto LABEL_2713;
                                                                    }
                                                                    // label LABEL_2537:
                                                                    // goto LABEL_2726;
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_2366;
                                                            }
                                                            v2201 = env;
                                                            if (IR.h == 0) {
                                                                v2202 = NativeSupport.raw(a1);
                                                                // label LABEL_2364:
                                                                v188 = env;
                                                                if (Pl.class == 0) {
                                                                    // goto LABEL_449;
                                                                }
                                                                if ((NativeSupport.raw(a1, v2202, Pl.class)) == 0) {
                                                                    v2556 = v2202 instanceof Pl;
                                                                    // label LABEL_2721:
                                                                    if (v2556 == 0) {
                                                                        // goto LABEL_2724;
                                                                    }
                                                                    // goto LABEL_2722;
                                                                }
                                                                // label LABEL_2366:
                                                                if (((int)(NativeSupport.raw(36851, v2833))) == 0) {
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_2627;
                                                                    }
                                                                    if (lookup == 0) {
                                                                        // goto LABEL_2627;
                                                                    }
                                                                    v2440 = Object.lookup();
                                                                    // goto LABEL_2627;
                                                                    v2442 = env;
                                                                    if (Class.class == 0) {
                                                                        // goto LABEL_2624;
                                                                    }
                                                                    v2443 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                    v2442 = env;
                                                                    // label LABEL_2624:
                                                                    v2557 = NativeSupport.raw(a1);
                                                                    // goto LABEL_2719;
                                                                    NativeSupport.raw(a1, v2443, 2, v2446);
                                                                    if (methodType == 0) {
                                                                        // goto LABEL_2627;
                                                                    }
                                                                    v2450 = Object.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_2627;
                                                                    }
                                                                    // goto LABEL_2627;
                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                        // goto LABEL_2627;
                                                                    }
                                                                    v2452 = env;
                                                                    if (self.findStatic == 0) {
                                                                        v2557 = NativeSupport.raw(a1);
                                                                        // label LABEL_2719:
                                                                        v64 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_2723;
                                                                        }
                                                                        v2556 = NativeSupport.raw(a1, v2557, Pl.class);
                                                                        // goto LABEL_2721;
                                                                    }
                                                                    v2814 = NativeSupport.raw(a1, aBxes);
                                                                    v2440.findStatic();
                                                                    if (NativeSupport.hasException()) {
                                                                        // label LABEL_2627:
                                                                        v2557 = NativeSupport.exceptionOccurred();
                                                                        // goto LABEL_2719;
                                                                    }
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_2493;
                                                                    }
                                                                    v2458 = env;
                                                                    if (Class.class == 0) {
                                                                        // goto LABEL_2395;
                                                                    }
                                                                    v2459 = NativeSupport.raw(a1, 3, Class.class, 0, v2814, v2450);
                                                                    v2458 = env;
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_2395;
                                                                    }
                                                                    NativeSupport.raw(a1, v2459, 0, Object.class);
                                                                    if (Long.class == 0) {
                                                                        // goto LABEL_2394;
                                                                    }
                                                                    v2464 = env;
                                                                    if (Long.TYPE == 0) {
                                                                        v2477 = NativeSupport.raw(a1);
                                                                        // goto LABEL_2496;
                                                                    }
                                                                    v2466 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                    v2459[1] = v2466;
                                                                    v2459[2] = Long.TYPE;
                                                                    if (MethodType.class == 0) {
                                                                        // goto LABEL_2394;
                                                                    }
                                                                    v2469 = Object.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_2394;
                                                                    }
                                                                    v2458 = env;
                                                                    if (Object.class == 0) {
                                                                        // label LABEL_2395:
                                                                        v2477 = NativeSupport.raw(a1);
                                                                        // goto LABEL_2496;
                                                                    }
                                                                    v2471 = NativeSupport.raw(a1, 3, Object.class, 0, v2459);
                                                                    v2471[0] = v2440;
                                                                    v2471[1] = "\u00d2";
                                                                    v2471[2] = v2469;
                                                                    // label LABEL_2394:
                                                                    v2477 = NativeSupport.exceptionOccurred();
                                                                    // label LABEL_2496:
                                                                    if ((v2477 instanceof Pl) == 0) {
                                                                        // goto LABEL_2623;
                                                                    }
                                                                    // goto LABEL_2498;
                                                                    v2604 = NewGlobalRef(v2833);
                                                                    v2833 = sub_46EF4360ED20(a1, 36851, v2604);
                                                                }
                                                                v2442 = env;
                                                                v2606 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                                v2606[0] = v2477;
                                                                v2612 = Long.valueOf();
                                                                v2606[1] = v2612;
                                                                v2613 = Long.valueOf();
                                                                v2606[2] = v2613;
                                                                v2617 = InternalUtil.invokeSpread();
                                                                if (v2617 != 0) {
                                                                    Throw();
                                                                } else {
                                                                    v2675 = env;
                                                                    if (NullPointerException.class == 0) {
                                                                        v2557 = NativeSupport.raw(a1);
                                                                        // goto LABEL_2719;
                                                                    }
                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                }
                                                                // goto LABEL_2627;
                                                                // goto LABEL_2624;
                                                            }
                                                            if (v2617 != NativeSupport.raw(a1, IR.class, IR.h)) {
                                                                if (IR.class == 0) {
                                                                    // goto LABEL_2556;
                                                                }
                                                                if (IR.class == 0) {
                                                                    // goto LABEL_2556;
                                                                }
                                                                v2481 = env;
                                                                if (IR.U == 0) {
                                                                    // goto LABEL_2628;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // label LABEL_2556:
                                                                    v2618 = NativeSupport.exceptionOccurred();
                                                                    // goto LABEL_2629;
                                                                }
                                                                if (v2834 != NativeSupport.raw(a1, IR.class, IR.U)) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                            v2486 = env;
                                                            if (Long.valueOf == 0) {
                                                                v2618 = NativeSupport.raw(a1);
                                                                // label LABEL_2629:
                                                                v64 = env;
                                                                if (Pl.class == 0) {
                                                                    // goto LABEL_2723;
                                                                }
                                                                if ((NativeSupport.raw(a1, v2618, Pl.class)) == 0) {
                                                                    // goto LABEL_2724;
                                                                }
                                                                if (((int)(NativeSupport.raw(36859, v2833))) == 0) {
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (lookup == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2678 = Object.lookup();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    // goto LABEL_4;
                                                                    if (Class.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2680 = new Class[3];
                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2680[0] = MethodHandles.Lookup.class;
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2680[1] = String.class;
                                                                    if (MethodType.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2680[2] = MethodType.class;
                                                                    if (MethodType.methodType == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2687 = MethodType.methodType();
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
                                                                    v2678.findStatic();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    // goto LABEL_4;
                                                                    if (Class.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2692 = new Class[3];
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2692[0] = Object.class;
                                                                    if (Long.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Long.TYPE == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2692[1] = Long.TYPE;
                                                                    v2692[2] = Long.TYPE;
                                                                    if (MethodType.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2701 = MethodType.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2703 = new Object[3];
                                                                    v2703[0] = v2678;
                                                                    v2703[1] = "\u00d2";
                                                                    v2703[2] = v2701;
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2833 = InternalUtil.invokeMethodHandle();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (InternalUtil.spreadOf == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2833 = InternalUtil.spreadOf();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2709 = NewGlobalRef(v2833);
                                                                    v2833 = sub_46EF4360ED20(a1, 36859, v2709);
                                                                }
                                                                v2711 = new Object[3];
                                                                v2711[0] = v2618;
                                                                v2716 = Long.valueOf();
                                                                v2711[1] = v2716;
                                                                v2717 = Long.valueOf();
                                                                v2711[2] = v2717;
                                                                v2721 = InternalUtil.invokeSpread();
                                                                if (v2721 != 0) {
                                                                    // goto LABEL_2713;
                                                                }
                                                                // goto LABEL_2726;
                                                                // goto LABEL_4;
                                                            }
                                                            v2487 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                                                            v9[0] = /*value unresolved*/ null;
                                                            if (v2721 != 0) {
                                                                v2721.z(0x67B5E0F514FAD617);
                                                                // goto LABEL_4;
                                                                // goto LABEL_2556;
                                                            }
                                                            v2481 = env;
                                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                            // goto LABEL_2556;
                                                            // label LABEL_2628:
                                                            v2618 = NativeSupport.raw(a1);
                                                            // goto LABEL_2629;
                                                            // goto LABEL_2556;
                                                            v2202 = NativeSupport.exceptionOccurred();
                                                            // goto LABEL_2364;
                                                        }
                                                        if (self == 0) {
                                                            if (NullPointerException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                        if (hs.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.X == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(36861, v2833))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2334 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2336 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2336[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2336[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2336[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2343 = MethodType.methodType();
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
                                                            v2842 = v2334.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Boolean.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Boolean.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2351 = new Class[4];
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2351[0] = Object.class;
                                                            v2351[1] = Object.class;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2351[2] = Long.TYPE;
                                                            v2351[3] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2361 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2363 = new Object[3];
                                                            v2363[0] = v2334;
                                                            v2363[1] = "q";
                                                            v2363[2] = v2361;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2369 = NewGlobalRef(v2833);
                                                            v2833 = sub_46EF4360ED20(a1, 36861, v2369);
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2371 = new Object[4];
                                                        v2371[0] = v2721.X;
                                                        v2371[1] = v56;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2376 = Long.valueOf();
                                                        v2371[2] = v2376;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2377 = Long.valueOf();
                                                        v2371[3] = v2377;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2381 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Boolean.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.booleanValue == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2834 = (int)(v2381.booleanValue());
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)v2834) == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(36866, v2833))) != 0) {
                                                            // goto LABEL_2343;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_2358;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_2358;
                                                        }
                                                        v2384 = Object.lookup();
                                                        // goto LABEL_2358;
                                                        v2386 = env;
                                                        v2387 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                        v2386 = env;
                                                        NativeSupport.raw(a1, v2387, 0, MethodHandles.Lookup.class);
                                                        v2386 = env;
                                                        NativeSupport.raw(a1, v2387, 1, String.class);
                                                        v2386 = env;
                                                        NativeSupport.raw(a1, v2387, 2, MethodType.class);
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_2358;
                                                        }
                                                        v2394 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2358;
                                                        }
                                                        // goto LABEL_2358;
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_2358;
                                                        }
                                                        v2396 = env;
                                                        if (self.findStatic == 0) {
                                                            v2434 = NativeSupport.raw(a1);
                                                            // goto LABEL_2422;
                                                        }
                                                        v2813 = NativeSupport.raw(a1, aBxes);
                                                        v2842 = v2384.findStatic();
                                                        // goto LABEL_2358;
                                                        v2386 = env;
                                                        v2401 = NativeSupport.raw(a1, 2, Class.class, 0, v2813, v2394);
                                                        if (Long.class == 0) {
                                                            // label LABEL_2358:
                                                            v2434 = NativeSupport.exceptionOccurred();
                                                            // goto LABEL_2422;
                                                        }
                                                        v2405 = env;
                                                        if (Long.TYPE == 0) {
                                                            v2434 = NativeSupport.raw(a1);
                                                            // goto LABEL_2422;
                                                        }
                                                        v2407 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                        v2401[0] = v2407;
                                                        v2401[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_2358;
                                                        }
                                                        v2410 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2358;
                                                        }
                                                        v2386 = env;
                                                        v2412 = NativeSupport.raw(a1, 3, Object.class, 0, v2401);
                                                        v2412[0] = v2384;
                                                        v2412[1] = "\u00d2";
                                                        v2412[2] = v2410;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_2358;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_2358;
                                                        }
                                                        v2833 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2358;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_2358;
                                                        }
                                                        v2833 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2358;
                                                        }
                                                        v2418 = NewGlobalRef(v2833);
                                                        v2833 = sub_46EF4360ED20(a1, 36866, v2418);
                                                        // label LABEL_2343:
                                                        v2420 = env;
                                                        if (Object.class != 0) {
                                                            v2421 = NativeSupport.raw(a1, 2, Object.class, 0);
                                                            v2427 = Long.valueOf();
                                                            v2421[0] = v2427;
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_2358;
                                                            }
                                                            v2428 = Long.valueOf();
                                                            v2421[1] = v2428;
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_2358;
                                                            }
                                                            v2432 = InternalUtil.invokeSpread();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_2358;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_2358;
                                                            }
                                                            if (v2432 != 0) {
                                                                v2834 = (int)(v2432.U());
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2358;
                                                                }
                                                                if (((int)v2834) == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(36877, v2833))) != 0) {
                                                                    // goto LABEL_2459;
                                                                }
                                                                if (Object.class == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                if (lookup == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2496 = Object.lookup();
                                                                // goto LABEL_2490;
                                                                v2498 = env;
                                                                if (Class.class == 0) {
                                                                    // goto LABEL_2604;
                                                                }
                                                                v2499 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                v2498 = env;
                                                                if (MethodHandles.Lookup.class == 0) {
                                                                    // goto LABEL_2604;
                                                                }
                                                                NativeSupport.raw(a1, v2499, 0, MethodHandles.Lookup.class);
                                                                v2498 = env;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_2604;
                                                                }
                                                                NativeSupport.raw(a1, v2499, 1, String.class);
                                                                v2498 = env;
                                                                if (MethodType.class == 0) {
                                                                    // goto LABEL_2604;
                                                                }
                                                                NativeSupport.raw(a1, v2499, 2, MethodType.class);
                                                                if (MethodType.methodType == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2506 = MethodType.methodType();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                // goto LABEL_2490;
                                                                if (MethodHandles.Lookup.class == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2508 = env;
                                                                if (self.findStatic == 0) {
                                                                    v2555 = NativeSupport.raw(a1);
                                                                    // goto LABEL_2605;
                                                                }
                                                                NativeSupport.raw(a1, "a");
                                                                v2496.findStatic();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                if (Integer.class == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2514 = env;
                                                                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                                                v2498 = env;
                                                                if (Class.class == 0) {
                                                                    // label LABEL_2604:
                                                                    v2555 = NativeSupport.raw(a1);
                                                                    // label LABEL_2605:
                                                                    v64 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_2723;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v2555, Pl.class)) == 0) {
                                                                        // goto LABEL_2724;
                                                                    }
                                                                    // label LABEL_2674:
                                                                    if (((int)(NativeSupport.raw(36881, v2833))) == 0) {
                                                                        if (Object.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (lookup == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2724 = Object.lookup();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        // goto LABEL_4;
                                                                        if (Class.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2726 = new Class[3];
                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2726[0] = MethodHandles.Lookup.class;
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2726[1] = String.class;
                                                                        if (MethodType.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2726[2] = MethodType.class;
                                                                        if (MethodType.methodType == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2733 = MethodType.methodType();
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
                                                                        v2724.findStatic();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        // goto LABEL_4;
                                                                        if (Class.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2738 = new Class[3];
                                                                        if (Object.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2738[0] = Object.class;
                                                                        if (Long.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Long.TYPE == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2738[1] = Long.TYPE;
                                                                        v2738[2] = Long.TYPE;
                                                                        if (MethodType.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2747 = MethodType.methodType();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Object.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2749 = new Object[3];
                                                                        v2749[0] = v2724;
                                                                        v2749[1] = "\u00d2";
                                                                        v2749[2] = v2747;
                                                                        if (InternalUtil.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2833 = InternalUtil.invokeMethodHandle();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (InternalUtil.spreadOf == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2833 = InternalUtil.spreadOf();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v2755 = NewGlobalRef(v2833);
                                                                        v2833 = sub_46EF4360ED20(a1, 36881, v2755);
                                                                    }
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2757 = new Object[3];
                                                                    v2757[0] = v2555;
                                                                    if (Long.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Long.valueOf == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2762 = Long.valueOf();
                                                                    v2757[1] = v2762;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2763 = Long.valueOf();
                                                                    v2757[2] = v2763;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    // label LABEL_2710:
                                                                    v2765 = InternalUtil.invokeSpread();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (v2765 != 0) {
                                                                        // goto LABEL_2713;
                                                                    }
                                                                    // goto LABEL_2714;
                                                                }
                                                                v2517 = NativeSupport.raw(a1, 2, Class.class, 0);
                                                                v2517[0] = Integer.TYPE;
                                                                if (Long.class == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2514 = env;
                                                                v2522 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                v2517[1] = v2522;
                                                                if (MethodType.class == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2524 = MethodType.methodType();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2498 = env;
                                                                v2526 = NativeSupport.raw(a1, 3, Object.class, 0, v2517, v2506);
                                                                v2526[0] = v2496;
                                                                v2526[1] = "v";
                                                                v2526[2] = v2524;
                                                                if (InternalUtil.class == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2833 = InternalUtil.invokeMethodHandle();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                if (InternalUtil.spreadOf == 0) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2833 = InternalUtil.spreadOf();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2532 = NewGlobalRef(v2833);
                                                                v2833 = sub_46EF4360ED20(a1, 36877, v2532);
                                                                // label LABEL_2459:
                                                                v2534 = env;
                                                                if (Object.class == 0) {
                                                                    v2667 = NativeSupport.raw(a1);
                                                                    // label LABEL_2672:
                                                                    v2021 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_2716;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v2667, Pl.class)) == 0) {
                                                                        // goto LABEL_2724;
                                                                    }
                                                                    // goto LABEL_2674;
                                                                }
                                                                v2535 = NativeSupport.raw(a1, 2, Object.class, 0);
                                                                v2539 = Integer.valueOf();
                                                                v2535[0] = v2539;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                if (Long.class == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                if (Long.class == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                if (Long.valueOf == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                v2543 = Long.valueOf();
                                                                v2535[1] = v2543;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                if (InternalUtil.class == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                if (InternalUtil.class == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                if (InternalUtil.invokeSpread == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                v2547 = InternalUtil.invokeSpread();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                if (Integer.class == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                if (self.intValue == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                if (v2765 == 0) {
                                                                    v2550 = env;
                                                                    if (NullPointerException.class == 0) {
                                                                        // goto LABEL_2671;
                                                                    }
                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_2490;
                                                                    }
                                                                }
                                                                if (hs.class == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                if (self.g == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                v2765.g = LOBYTE(v2547.intValue());
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_2490;
                                                                }
                                                                if (self == 0) {
                                                                    v2550 = env;
                                                                    if (NullPointerException.class == 0) {
                                                                        // goto LABEL_2671;
                                                                    }
                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                    if (NativeSupport.hasException()) {
                                                                        // label LABEL_2490:
                                                                        v2555 = NativeSupport.exceptionOccurred();
                                                                        // goto LABEL_2605;
                                                                    }
                                                                }
                                                                if (R4.class == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                if (self.l == 0) {
                                                                    // goto LABEL_2611;
                                                                }
                                                                if (self.r != 0) {
                                                                    v2834 = (int)(self.r.l());
                                                                    if (((int)v2834) != 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    // goto LABEL_4;
                                                                    if (Long.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Long.valueOf == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2673 = Long.valueOf(v23);
                                                                    v23[0] = /*value unresolved*/ null;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (hs.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.F == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    // goto LABEL_132;
                                                                    // label LABEL_2714:
                                                                    if (NullPointerException.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    // goto LABEL_2726;
                                                                    // goto LABEL_2490;
                                                                }
                                                                v2550 = env;
                                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                // goto LABEL_2611;
                                                                // label LABEL_2671:
                                                                v2667 = NativeSupport.raw(a1);
                                                                // goto LABEL_2672;
                                                                // goto LABEL_2490;
                                                                // label LABEL_2611:
                                                                v2667 = NativeSupport.exceptionOccurred();
                                                                // goto LABEL_2672;
                                                                // goto LABEL_2604;
                                                                v2555 = NativeSupport.raw(a1);
                                                                // goto LABEL_2605;
                                                            }
                                                            v2494 = env;
                                                            if (NullPointerException.class == 0) {
                                                                v2492 = NativeSupport.raw(a1);
                                                                // goto LABEL_2563;
                                                            }
                                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                            v2492 = NativeSupport.exceptionOccurred();
                                                        } else {
                                                            v2492 = NativeSupport.raw(a1);
                                                        }
                                                        // label LABEL_2563:
                                                        v2021 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_2716;
                                                        }
                                                        if ((NativeSupport.raw(a1, v2492, Pl.class)) == 0) {
                                                            // goto LABEL_2724;
                                                        }
                                                        // goto LABEL_2565;
                                                        v2434 = NativeSupport.raw(a1);
                                                        // label LABEL_2422:
                                                        v64 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_2723;
                                                        }
                                                        if ((NativeSupport.raw(a1, v2434, Pl.class)) == 0) {
                                                            // goto LABEL_2724;
                                                        }
                                                        // label LABEL_2565:
                                                        if (((int)(NativeSupport.raw(36869, v2833))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2623 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2625 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2625[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2625[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2625[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2632 = MethodType.methodType();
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
                                                            v2623.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2637 = new Class[3];
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2637[0] = Object.class;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2637[1] = Long.TYPE;
                                                            v2637[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2646 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2648 = new Object[3];
                                                            v2648[0] = v2623;
                                                            v2648[1] = "\u00d2";
                                                            v2648[2] = v2646;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2833 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v2654 = NewGlobalRef(v2833);
                                                            v2833 = sub_46EF4360ED20(a1, 36869, v2654);
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2656 = new Object[3];
                                                        v2656[0] = v2434;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2661 = Long.valueOf();
                                                        v2656[1] = v2661;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v2662 = Long.valueOf();
                                                        v2656[2] = v2662;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_2710;
                                                        // goto LABEL_1966;
                                                        // label LABEL_1871:
                                                        v1928 = NativeSupport.exceptionOccurred();
                                                        // goto LABEL_1962;
                                                        // label LABEL_1966:
                                                        v2018 = NativeSupport.exceptionOccurred();
                                                        // goto LABEL_1967;
                                                        v2018 = NativeSupport.raw(a1);
                                                        // label LABEL_1967:
                                                        v2021 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_2716;
                                                        }
                                                        if ((NativeSupport.raw(a1, v2018, Pl.class)) == 0) {
                                                            // goto LABEL_2724;
                                                        }
                                                        // label LABEL_1969:
                                                        if (((int)(NativeSupport.raw(36826, v2833))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_2262;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_2262;
                                                            }
                                                            v2023 = Object.lookup();
                                                            // goto LABEL_2262;
                                                            v2025 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_2259;
                                                            }
                                                            v2026 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                            v2025 = env;
                                                            // label LABEL_2259:
                                                            v2261 = NativeSupport.raw(a1);
                                                            // goto LABEL_2264;
                                                            NativeSupport.raw(a1, v2026, 2, v2029);
                                                            if (methodType == 0) {
                                                                // goto LABEL_2262;
                                                            }
                                                            v2033 = Object.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_2262;
                                                            }
                                                            // goto LABEL_2262;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_2262;
                                                            }
                                                            v2035 = env;
                                                            if (self.findStatic == 0) {
                                                                v2261 = NativeSupport.raw(a1);
                                                                // label LABEL_2264:
                                                                v2021 = env;
                                                                if (Pl.class == 0) {
                                                                    // goto LABEL_2716;
                                                                }
                                                                if ((NativeSupport.raw(a1, v2261, Pl.class)) == 0) {
                                                                    // goto LABEL_2724;
                                                                }
                                                                // label LABEL_2191:
                                                                if (((int)(NativeSupport.raw(36836, v2833))) == 0) {
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (lookup == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2264 = Object.lookup();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    // goto LABEL_4;
                                                                    if (Class.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2266 = new Class[3];
                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2266[0] = MethodHandles.Lookup.class;
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2266[1] = String.class;
                                                                    if (MethodType.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2266[2] = MethodType.class;
                                                                    if (MethodType.methodType == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2273 = MethodType.methodType();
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
                                                                    v2264.findStatic();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    // goto LABEL_4;
                                                                    if (Class.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2278 = new Class[3];
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2278[0] = Object.class;
                                                                    if (Long.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Long.TYPE == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2278[1] = Long.TYPE;
                                                                    v2278[2] = Long.TYPE;
                                                                    if (MethodType.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2287 = MethodType.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2289 = new Object[3];
                                                                    v2289[0] = v2264;
                                                                    v2289[1] = "\u00d2";
                                                                    v2289[2] = v2287;
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2833 = InternalUtil.invokeMethodHandle();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (InternalUtil.spreadOf == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2833 = InternalUtil.spreadOf();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v2295 = NewGlobalRef(v2833);
                                                                    v2833 = sub_46EF4360ED20(a1, 36836, v2295);
                                                                }
                                                                v2297 = new Object[3];
                                                                v2297[0] = v2261;
                                                                v2302 = Long.valueOf();
                                                                v2297[1] = v2302;
                                                                v2303 = Long.valueOf();
                                                                v2297[2] = v2303;
                                                                v2307 = InternalUtil.invokeSpread();
                                                                if (v2307 != 0) {
                                                                    // goto LABEL_2713;
                                                                }
                                                                // goto LABEL_2726;
                                                                // goto LABEL_4;
                                                            }
                                                            v2805 = NativeSupport.raw(a1, aBxes);
                                                            v2023.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // label LABEL_2262:
                                                                v2261 = NativeSupport.exceptionOccurred();
                                                                // goto LABEL_2264;
                                                            }
                                                            if (Pl.class == 0) {
                                                                // goto LABEL_2493;
                                                            }
                                                            v2041 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_1998;
                                                            }
                                                            v2042 = NativeSupport.raw(a1, 3, Class.class, 0, v2805, v2033);
                                                            v2041 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_1998;
                                                            }
                                                            NativeSupport.raw(a1, v2042, 0, Object.class);
                                                            if (Long.class == 0) {
                                                                // goto LABEL_1997;
                                                            }
                                                            v2047 = env;
                                                            if (Long.TYPE == 0) {
                                                                v2060 = NativeSupport.raw(a1);
                                                                // goto LABEL_2189;
                                                            }
                                                            v2049 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                            v2042[1] = v2049;
                                                            v2042[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_1997;
                                                            }
                                                            v2052 = Object.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_1997;
                                                            }
                                                            v2041 = env;
                                                            if (Object.class == 0) {
                                                                // label LABEL_1998:
                                                                v2060 = NativeSupport.raw(a1);
                                                                // goto LABEL_2189;
                                                            }
                                                            v2054 = NativeSupport.raw(a1, 3, Object.class, 0, v2042);
                                                            v2054[0] = v2023;
                                                            v2054[1] = "\u00d2";
                                                            v2054[2] = v2052;
                                                            // label LABEL_1997:
                                                            v2060 = NativeSupport.exceptionOccurred();
                                                            // label LABEL_2189:
                                                            if ((v2060 instanceof Pl) == 0) {
                                                                // goto LABEL_2623;
                                                            }
                                                            // goto LABEL_2191;
                                                            v2308 = NewGlobalRef(v2833);
                                                            v2833 = sub_46EF4360ED20(a1, 36826, v2308);
                                                        }
                                                        v2025 = env;
                                                        v2310 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                        v2310[0] = v2060;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_2262;
                                                        }
                                                        if (Long.class == 0) {
                                                            // goto LABEL_2262;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_2262;
                                                        }
                                                        v2316 = Long.valueOf();
                                                        v2310[1] = v2316;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2262;
                                                        }
                                                        v2317 = Long.valueOf();
                                                        v2310[2] = v2317;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2262;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_2262;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_2262;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_2262;
                                                        }
                                                        v2321 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2262;
                                                        }
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_2262;
                                                        }
                                                        if (v2321 != 0) {
                                                            Throw();
                                                            // goto LABEL_2262;
                                                        }
                                                        // label LABEL_2260:
                                                        v2329 = env;
                                                        if (NullPointerException.class == 0) {
                                                            v2261 = NativeSupport.raw(a1);
                                                            // goto LABEL_2264;
                                                        }
                                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                        // goto LABEL_2262;
                                                        // goto LABEL_2259;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v1875 = Object.lookup();
                                                    // goto LABEL_1871;
                                                    v1877 = env;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_1961;
                                                    }
                                                    v1878 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                    v1877 = env;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_1961;
                                                    }
                                                    NativeSupport.raw(a1, v1878, 0, MethodHandles.Lookup.class);
                                                    v1877 = env;
                                                    if (String.class == 0) {
                                                        // goto LABEL_1961;
                                                    }
                                                    NativeSupport.raw(a1, v1878, 1, String.class);
                                                    v1877 = env;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_1961;
                                                    }
                                                    NativeSupport.raw(a1, v1878, 2, MethodType.class);
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v1885 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1871;
                                                    }
                                                    // goto LABEL_1871;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v1887 = env;
                                                    if (self.findStatic == 0) {
                                                        v1928 = NativeSupport.raw(a1);
                                                        // goto LABEL_1962;
                                                    }
                                                    NativeSupport.raw(a1, aBxes);
                                                    v2839 = v1875.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1871;
                                                    }
                                                    if (Boolean.class == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v1893 = env;
                                                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                                    v1877 = env;
                                                    // label LABEL_1961:
                                                    v1928 = NativeSupport.raw(a1);
                                                    // label LABEL_1962:
                                                    v64 = env;
                                                    if (Pl.class == 0) {
                                                        // goto LABEL_2723;
                                                    }
                                                    if ((NativeSupport.raw(a1, v1928, Pl.class)) == 0) {
                                                        // goto LABEL_2724;
                                                    }
                                                    // goto LABEL_1969;
                                                    NativeSupport.raw(a1, v1895, 0, v1896);
                                                    if (Long.class == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v1893 = env;
                                                    v1901 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                    v1895[1] = v1901;
                                                    v1895[2] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v1904 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v1877 = env;
                                                    v1906 = NativeSupport.raw(a1, 3, Object.class, 0, v1895, v1885);
                                                    v1906[0] = v1875;
                                                    v1906[1] = "q";
                                                    v1906[2] = v1904;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v2833 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1871;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v2833 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_1871;
                                                    }
                                                    v1912 = NewGlobalRef(v2833);
                                                    v2833 = sub_46EF4360ED20(a1, 36809, v1912);
                                                    // goto LABEL_1858;
                                                    // goto LABEL_1961;
                                                    v1928 = NativeSupport.raw(a1);
                                                    // goto LABEL_1962;
                                                }
                                                v1870 = env;
                                                if (NullPointerException.class != 0) {
                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                    // label LABEL_1820:
                                                    v1868 = NativeSupport.exceptionOccurred();
                                                } else {
                                                    v1868 = NativeSupport.raw(a1);
                                                }
                                                // label LABEL_1914:
                                                v188 = env;
                                                if (Pl.class == 0) {
                                                    // goto LABEL_449;
                                                }
                                                if ((NativeSupport.raw(a1, v1868, Pl.class)) == 0) {
                                                    v2203 = v1868 instanceof Pl;
                                                    // goto LABEL_2560;
                                                }
                                                // goto LABEL_1916;
                                            default:
                                                // goto LABEL_1788;
                                        }
                                        // goto LABEL_1684;
                                        // goto LABEL_1683;
                                    }
                                    // label LABEL_1684:
                                    v1752 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_1685;
                                    v1536 = env;
                                    v1537 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v1536 = env;
                                    NativeSupport.raw(a1, v1537, 0, MethodHandles.Lookup.class);
                                    v1536 = env;
                                    NativeSupport.raw(a1, v1537, 1, String.class);
                                    v1536 = env;
                                    NativeSupport.raw(a1, v1537, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_1684;
                                    }
                                    v1544 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1684;
                                    }
                                    // goto LABEL_1684;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1684;
                                    }
                                    v1546 = env;
                                    if (self.findStatic != 0) {
                                        NativeSupport.raw(a1, "a");
                                        v1534.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1684;
                                        }
                                        if (Integer.class == 0) {
                                            // goto LABEL_1684;
                                        }
                                        v1552 = env;
                                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                        v1536 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_1683;
                                        }
                                        v1555 = NativeSupport.raw(a1, 2, Class.class, 0);
                                        v1555[0] = Integer.TYPE;
                                        if (Long.class == 0) {
                                            // goto LABEL_1684;
                                        }
                                        v1552 = env;
                                        v1560 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v1555[1] = v1560;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_1684;
                                        }
                                        v1562 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_1684;
                                        }
                                        v1536 = env;
                                        v1564 = NativeSupport.raw(a1, 3, Object.class, 0, v1555, v1544);
                                        v1564[0] = v1534;
                                        v1564[1] = "v";
                                        v1564[2] = v1562;
                                        v2833 = InternalUtil.invokeMethodHandle();
                                        v2833 = InternalUtil.spreadOf();
                                        v1570 = NewGlobalRef(v2833);
                                        v2833 = sub_46EF4360ED20(a1, 36795, v1570);
                                        // goto LABEL_1514;
                                        // goto LABEL_1684;
                                        // goto LABEL_1683;
                                        v1752 = NativeSupport.raw(a1);
                                    } else {
                                        v1752 = NativeSupport.raw(a1);
                                    }
                                    // label LABEL_1685:
                                    v1754 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1910;
                                    }
                                    if ((NativeSupport.raw(a1, v1752, Pl.class)) == 0) {
                                        // goto LABEL_2724;
                                    }
                                    if (((int)(NativeSupport.raw(36796, v2833))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1756 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1758 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1758[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1758[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1758[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1765 = MethodType.methodType();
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
                                        v1756.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1770 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1770[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1770[1] = Long.TYPE;
                                        v1770[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1779 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v1781 = new Object[3];
                                        v1781[0] = v1756;
                                        v1781[1] = "\u00d2";
                                        v1781[2] = v1779;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2833 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2833 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v1787 = NewGlobalRef(v2833);
                                        v2833 = sub_46EF4360ED20(a1, 36796, v1787);
                                    }
                                    v1789 = new Object[3];
                                    v1789[0] = v1752;
                                    v1794 = Long.valueOf();
                                    v1789[1] = v1794;
                                    v1795 = Long.valueOf();
                                    v1789[2] = v1795;
                                    v1799 = InternalUtil.invokeSpread();
                                    if (v1799 != 0) {
                                        // goto LABEL_2713;
                                    }
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_2726;
                                    // goto LABEL_4;
                                    // label LABEL_1683:
                                    v1752 = NativeSupport.raw(a1);
                                    // goto LABEL_1685;
                                }
                                break;
                            }
                            // label LABEL_1729:
                            if (Object.class == 0) {
                                v62 = NativeSupport.exceptionOccurred();
                                v141 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1276;
                                }
                                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                                    // goto LABEL_2724;
                                }
                                // goto LABEL_1875;
                            }
                            v1804 = env;
                            if (Long.valueOf == 0) {
                                v1863 = NativeSupport.raw(a1);
                                // label LABEL_1873:
                                v1754 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1910;
                                }
                                if ((NativeSupport.raw(a1, v1863, Pl.class)) == 0) {
                                    // goto LABEL_2724;
                                }
                                // label LABEL_1875:
                                if (((int)(NativeSupport.raw(36797, v2833))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1931 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1933 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1933[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1933[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1933[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1940 = MethodType.methodType();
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
                                    v1931.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1945 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1945[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1945[1] = Long.TYPE;
                                    v1945[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1954 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v1956 = new Object[3];
                                    v1956[0] = v1931;
                                    v1956[1] = "\u00d2";
                                    v1956[2] = v1954;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2833 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2833 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v1962 = NewGlobalRef(v2833);
                                    v2833 = sub_46EF4360ED20(a1, 36797, v1962);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1964 = new Object[3];
                                v1964[0] = v1863;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v1969 = Long.valueOf();
                                v1964[1] = v1969;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v1970 = Long.valueOf();
                                v1964[2] = v1970;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_1371;
                            }
                            v1805 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                            v9[0] = /*value unresolved*/ null;
                            if (v1863 != 0) {
                                v1863.z(0x67B5E0F514FAD617);
                                // goto LABEL_4;
                            } else {
                                v1865 = env;
                                if (NullPointerException.class == 0) {
                                    v1863 = NativeSupport.raw(a1);
                                    // goto LABEL_1873;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            v1863 = NativeSupport.exceptionOccurred();
                            // goto LABEL_1873;
                            // label LABEL_1330:
                            v1375 = NativeSupport.raw(a1);
                            // goto LABEL_1332;
                            // goto LABEL_1327;
                            // label LABEL_1329:
                            v1375 = NativeSupport.raw(a1);
                            // goto LABEL_1332;
                        }
                        v2838 = v1863;
                        if (((int)v1863) != 0) {
                            v2834 = v2838;
                            if (((int)(NativeSupport.raw(36783, v2833))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v1163 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1165 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1165[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1165[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1165[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v1171 = MethodType.methodType();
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
                                v2840 = v1163.findStatic();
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
                                v1180 = new Class[2];
                                v1180[0] = Integer.TYPE;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v1180[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1187 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1189 = new Object[3];
                                v1189[0] = v1163;
                                v1189[1] = "v";
                                v1189[2] = v1187;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v2833 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v2833 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v1195 = NewGlobalRef(v2833);
                                v2833 = sub_46EF4360ED20(a1, 36783, v1195);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v1197 = new Object[2];
                            if (Integer.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Integer.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v1201 = Integer.valueOf();
                            v1197[0] = v1201;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v1205 = Long.valueOf();
                            v1197[1] = v1205;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v1209 = InternalUtil.invokeSpread();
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
                            v1211 = v2834 ^ ((int)(v1209.intValue()));
                            // goto LABEL_1275;
                        }
                        v2834 = 0;
                        if (((int)(NativeSupport.raw(36784, v2833))) != 0) {
                            // goto LABEL_1212;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_1228;
                        }
                        if (lookup == 0) {
                            // goto LABEL_1228;
                        }
                        v1216 = Object.lookup();
                        // goto LABEL_1228;
                        v1218 = env;
                        v1219 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v1218 = env;
                        NativeSupport.raw(a1, v1219, 0, MethodHandles.Lookup.class);
                        v1218 = env;
                        NativeSupport.raw(a1, v1219, 1, String.class);
                        v1218 = env;
                        NativeSupport.raw(a1, v1219, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_1228;
                        }
                        v1225 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1228;
                        }
                        // goto LABEL_1228;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1228;
                        }
                        v1227 = env;
                        if (self.findStatic == 0) {
                            v1268 = NativeSupport.raw(a1);
                            // goto LABEL_1232;
                        }
                        NativeSupport.raw(a1, "a");
                        v2838 = v1216.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1228;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_1228;
                        }
                        v1233 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_1231;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v1218 = env;
                        if (Class.class == 0) {
                            // goto LABEL_1229;
                        }
                        v1236 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v1236[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_1228;
                        }
                        v1233 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_1231:
                            v1268 = NativeSupport.raw(a1);
                            // goto LABEL_1232;
                        }
                        v1241 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v1236[1] = v1241;
                        if (MethodType.class == 0) {
                            // goto LABEL_1228;
                        }
                        v1243 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1228;
                        }
                        v1218 = env;
                        v1245 = NativeSupport.raw(a1, 3, Object.class, 0, v1236, v1225);
                        v1245[0] = v1216;
                        v1245[1] = "v";
                        v1245[2] = v1243;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_1228;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_1228;
                        }
                        v2833 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1228;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_1228;
                        }
                        v2833 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1228;
                        }
                        v1251 = NewGlobalRef(v2833);
                        v2833 = sub_46EF4360ED20(a1, 36784, v1251);
                        // label LABEL_1212:
                        v1253 = env;
                        if (Object.class == 0) {
                            v1270 = NativeSupport.raw(a1);
                            // label LABEL_1237:
                            v141 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1276;
                            }
                            if ((NativeSupport.raw(a1, v1270, Pl.class)) == 0) {
                                // goto LABEL_2724;
                            }
                            // label LABEL_1239:
                            if (((int)(NativeSupport.raw(36788, v2833))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v1273 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1275 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1275[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1275[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1275[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v1282 = MethodType.methodType();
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
                                v1273.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1287 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1287[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v1287[1] = Long.TYPE;
                                v1287[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1296 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1298 = new Object[3];
                                v1298[0] = v1273;
                                v1298[1] = "\u00d2";
                                v1298[2] = v1296;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v2833 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v2833 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v1304 = NewGlobalRef(v2833);
                                v2833 = sub_46EF4360ED20(a1, 36788, v1304);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v1306 = new Object[3];
                            v1306[0] = v1270;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v1311 = Long.valueOf();
                            v1306[1] = v1311;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v1312 = Long.valueOf();
                            v1306[2] = v1312;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // label LABEL_1371:
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v1422 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v1422 != 0) {
                                // goto LABEL_2713;
                            }
                            // goto LABEL_1788;
                        }
                        v1254 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_1236;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_1236;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_1236;
                        }
                        v1258 = Integer.valueOf();
                        v1254[0] = v1258;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1228;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_1236;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_1236;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_1236;
                        }
                        v1262 = Long.valueOf();
                        v1254[1] = v1262;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1228;
                        }
                        // label LABEL_1236:
                        v1270 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1237;
                        v1266 = v1264.method();
                        v1211 = v1422 ^ ((int)(v1266.intValue()));
                        // label LABEL_1275:
                        // goto LABEL_1532;
                        // goto LABEL_1228;
                        // goto LABEL_1236;
                        // label LABEL_1228:
                        v1268 = NativeSupport.exceptionOccurred();
                        // label LABEL_1232:
                        v64 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_2723;
                        }
                        if ((NativeSupport.raw(a1, v1268, Pl.class)) == 0) {
                            // goto LABEL_2724;
                        }
                        // goto LABEL_1239;
                        // label LABEL_1229:
                        v1268 = NativeSupport.raw(a1);
                        // goto LABEL_1232;
                    }
                    if (self == 0) {
                        v1107 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_1176;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1179;
                        }
                    }
                    if (hs.class == 0) {
                        // goto LABEL_1179;
                    }
                    if (self.s == 0) {
                        // goto LABEL_1179;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1179;
                    }
                    if (((int)(NativeSupport.raw(36776, v2833))) != 0) {
                        // goto LABEL_1120;
                    }
                    // label LABEL_1179:
                    v1161 = NativeSupport.exceptionOccurred();
                    // label LABEL_1180:
                    v64 = env;
                    if ((NativeSupport.raw(a1, v1161, Pl.class)) == 0) {
                        // goto LABEL_2724;
                    }
                    // goto LABEL_1020;
                    // goto LABEL_2723;
                    v1112 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1177;
                    }
                    v1113 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v1112 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1177;
                    }
                    NativeSupport.raw(a1, v1113, 0, MethodHandles.Lookup.class);
                    v1112 = env;
                    if (String.class == 0) {
                        // goto LABEL_1177;
                    }
                    NativeSupport.raw(a1, v1113, 1, String.class);
                    v1112 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_1177;
                    }
                    NativeSupport.raw(a1, v1113, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_1179;
                    }
                    v1120 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1179;
                    }
                    // goto LABEL_1179;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1179;
                    }
                    v1122 = env;
                    if (self.findStatic == 0) {
                        v1161 = NativeSupport.raw(a1);
                        // goto LABEL_1180;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v1110.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1179;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_1179;
                    }
                    v1107 = env;
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v1112 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1177;
                    }
                    v1129 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v1112 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1177;
                    }
                    NativeSupport.raw(a1, v1129, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_1179;
                    }
                    v1107 = env;
                    v1135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1129[1] = v1135;
                    v1129[2] = Long.TYPE;
                    v1138 = MethodType.methodType();
                    v1112 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1177;
                    }
                    v1140 = NativeSupport.raw(a1, 3, Object.class, 0, v1129, v1120);
                    v1140[0] = v1110;
                    v1140[1] = "q";
                    v1140[2] = v1138;
                    v2833 = InternalUtil.invokeMethodHandle();
                    v2833 = InternalUtil.spreadOf();
                    v1146 = NewGlobalRef(v2833);
                    v2833 = sub_46EF4360ED20(a1, 36776, v1146);
                    // label LABEL_1120:
                    v1112 = env;
                    v1148 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v1148[0] = self.s;
                    v1154 = Long.valueOf();
                    v1148[1] = v1154;
                    v1155 = Long.valueOf();
                    v1148[2] = v1155;
                    InternalUtil.invokeSpread();
                    v1160 = env;
                    if (NativeSupport.hasException()) {
                        v1161 = NativeSupport.raw(a1);
                        // goto LABEL_1180;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_1179;
                    // label LABEL_1177:
                    v1161 = NativeSupport.raw(a1);
                    // goto LABEL_1180;
                    // goto LABEL_1179;
                    // label LABEL_1176:
                    v1161 = NativeSupport.raw(a1);
                    // goto LABEL_1180;
                    // goto LABEL_900;
                    // goto LABEL_900;
                    // goto LABEL_902;
                    // label LABEL_823:
                    v852 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1003;
                    // goto LABEL_902;
                    // label LABEL_1002:
                    v852 = NativeSupport.raw(a1);
                    // label LABEL_1003:
                    v137 = env;
                    if ((NativeSupport.raw(a1, v852, Pl.class)) == 0) {
                        if ((v852 instanceof Pl) == 0) {
                            // goto LABEL_2724;
                        }
                        // label LABEL_852:
                        // goto LABEL_853;
                    }
                    // label LABEL_669:
                    if (((int)(NativeSupport.raw(36772, v2833))) != 0) {
                        // goto LABEL_670;
                    }
                    // label LABEL_698:
                    v721 = NativeSupport.exceptionOccurred();
                    // label LABEL_850:
                    v141 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1276;
                    }
                    if ((NativeSupport.raw(a1, v721, Pl.class)) == 0) {
                        // goto LABEL_2724;
                    }
                    // goto LABEL_852;
                    v699 = env;
                    if (Class.class == 0) {
                        // goto LABEL_849;
                    }
                    v854 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v699 = env;
                    // label LABEL_849:
                    v721 = NativeSupport.raw(a1);
                    // goto LABEL_850;
                    NativeSupport.raw(a1, v854, 2, v857);
                    if (methodType == 0) {
                        // goto LABEL_698;
                    }
                    v861 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_698;
                    }
                    // goto LABEL_698;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_698;
                    }
                    v863 = env;
                    if (self.findStatic == 0) {
                        v721 = NativeSupport.raw(a1);
                        // goto LABEL_850;
                    }
                    v2791 = NativeSupport.raw(a1, aBxes);
                    v720.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_698;
                    }
                    v869 = env;
                    v870 = NativeSupport.raw(a1, 3, Class.class, 0, v2791, v861);
                    v869 = env;
                    NativeSupport.raw(a1, v870, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_848;
                    }
                    v875 = env;
                    if (Long.TYPE == 0) {
                        v888 = NativeSupport.raw(a1);
                        // goto LABEL_1012;
                    }
                    v877 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v870[1] = v877;
                    v870[2] = Long.TYPE;
                    // label LABEL_848:
                    // label LABEL_1012:
                    if ((v888 instanceof Pl) == 0) {
                        // goto LABEL_2623;
                    }
                    // label LABEL_853:
                    if (((int)(NativeSupport.raw(36773, v2833))) != 0) {
                        // goto LABEL_854;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_1017;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1017;
                    }
                    v905 = Object.lookup();
                    // goto LABEL_1017;
                    v891 = env;
                    if (Class.class == 0) {
                        // goto LABEL_896;
                    }
                    v907 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v891 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_896;
                    }
                    NativeSupport.raw(a1, v907, 0, MethodHandles.Lookup.class);
                    v891 = env;
                    if (String.class == 0) {
                        // goto LABEL_896;
                    }
                    NativeSupport.raw(a1, v907, 1, String.class);
                    v891 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_896;
                    }
                    NativeSupport.raw(a1, v907, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_1017;
                    }
                    v914 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1017;
                    }
                    // goto LABEL_1017;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1017;
                    }
                    v916 = env;
                    if (self.findStatic == 0) {
                        v942 = NativeSupport.raw(a1);
                        // goto LABEL_1018;
                    }
                    v2793 = NativeSupport.raw(a1, aBxes);
                    v905.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1017;
                    }
                    v922 = env;
                    v923 = NativeSupport.raw(a1, 3, Class.class, 0, v2793, v914);
                    v922 = env;
                    NativeSupport.raw(a1, v923, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_894;
                    }
                    v928 = env;
                    if (Long.TYPE == 0) {
                        v941 = NativeSupport.raw(a1);
                        // label LABEL_1023:
                        if ((v941 instanceof Pl) != 0) {
                            // label LABEL_1025:
                            if (((int)(NativeSupport.raw(36778, v2833))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v1068 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1070 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1070[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1070[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1070[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v1077 = MethodType.methodType();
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
                                v1068.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1082 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1082[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v1082[1] = Long.TYPE;
                                v1082[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1091 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1093 = new Object[3];
                                v1093[0] = v1068;
                                v1093[1] = "\u00d2";
                                v1093[2] = v1091;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v2833 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v2833 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v1099 = NewGlobalRef(v2833);
                                v2833 = sub_46EF4360ED20(a1, 36778, v1099);
                            }
                            v967 = new Object[3];
                            v967[0] = v941;
                            v1061 = Long.valueOf();
                            v967[1] = v1061;
                            // goto LABEL_1030;
                            // goto LABEL_4;
                        }
                        // label LABEL_2623:
                        Throw(v941);
                        // goto LABEL_4;
                    }
                    v930 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v923[1] = v930;
                    v923[2] = Long.TYPE;
                    // label LABEL_894:
                    // goto LABEL_1023;
                    v922 = env;
                    v935 = NativeSupport.raw(a1, 3, Object.class, 0, v923);
                    v935[0] = v905;
                    v935[1] = "\u00d2";
                    v935[2] = v933;
                    v2833 = InternalUtil.invokeMethodHandle();
                    v2833 = InternalUtil.spreadOf();
                    v1100 = NewGlobalRef(v2833);
                    v2833 = sub_46EF4360ED20(a1, 36773, v1100);
                    // label LABEL_854:
                    v891 = env;
                    v892 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v892[0] = v941;
                    if (Long.class == 0) {
                        // goto LABEL_1017;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_1017;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_1017;
                    }
                    v898 = Long.valueOf();
                    v892[1] = v898;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1017;
                    }
                    v899 = Long.valueOf();
                    v892[2] = v899;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1017;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1017;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1017;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_1017;
                    }
                    v903 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1017;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1017;
                    }
                    if (v903 != 0) {
                        Throw();
                        // label LABEL_1017:
                        v942 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1018;
                    }
                    v1054 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_1017;
                    v942 = NativeSupport.raw(a1);
                    // label LABEL_1018:
                    v141 = env;
                    if ((NativeSupport.raw(a1, v942, Pl.class)) == 0) {
                        // goto LABEL_2724;
                    }
                    // label LABEL_1020:
                    // goto LABEL_1025;
                    // label LABEL_1276:
                    NativeSupport.raw(a1);
                    // goto LABEL_2724;
                    // label LABEL_896:
                    v942 = NativeSupport.raw(a1);
                    // goto LABEL_1018;
                    // goto LABEL_894;
                    v941 = NativeSupport.raw(a1);
                    // goto LABEL_1023;
                    // goto LABEL_2493;
                    v869 = env;
                    v882 = NativeSupport.raw(a1, 3, Object.class, 0, v870);
                    v882[0] = v720;
                    v882[1] = "\u00d2";
                    v882[2] = v880;
                    v2833 = InternalUtil.invokeMethodHandle();
                    v2833 = InternalUtil.spreadOf();
                    v1052 = NewGlobalRef(v2833);
                    v2833 = sub_46EF4360ED20(a1, 36772, v1052);
                    // label LABEL_670:
                    v699 = env;
                    v700 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v700[0] = v942;
                    v706 = Long.valueOf();
                    v700[1] = v706;
                    v707 = Long.valueOf();
                    v700[2] = v707;
                    v711 = InternalUtil.invokeSpread();
                    if (v711 != 0) {
                        Throw();
                    } else {
                        v1007 = env;
                        if (NullPointerException.class == 0) {
                            v721 = NativeSupport.raw(a1);
                            // goto LABEL_850;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_698;
                    // goto LABEL_849;
                    // goto LABEL_848;
                    v888 = NativeSupport.raw(a1);
                    // goto LABEL_1012;
                    // label LABEL_2493:
                    v62 = NativeSupport.exceptionOccurred();
                    // goto LABEL_2494;
                    // label LABEL_1912:
                    NativeSupport.raw(a1);
                    // goto LABEL_2724;
                }
        }
            v695 = env;
            if (ClassCastException.class == 0) {
                v696 = NativeSupport.raw(a1);
                // goto LABEL_667;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_666:
            v696 = NativeSupport.exceptionOccurred();
            // label LABEL_667:
            v141 = env;
            if (Pl.class == 0) {
                // goto LABEL_1276;
            }
            if ((NativeSupport.raw(a1, v696, Pl.class)) == 0) {
                // goto LABEL_2724;
            }
            // goto LABEL_669;
        }
        if (self == 0) {
            v716 = env;
            if (Long.valueOf == 0) {
                v943 = NativeSupport.raw(a1);
                // goto LABEL_966;
            }
            v717 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v2842[0] = /*value unresolved*/ null;
            if (self != 0) {
                self.z(v2842);
                // goto LABEL_4;
            } else {
                v1009 = env;
                if (NullPointerException.class == 0) {
                    v943 = NativeSupport.raw(a1);
                    // label LABEL_966:
                    v141 = env;
                    if ((NativeSupport.raw(a1, v943, Pl.class)) == 0) {
                        // goto LABEL_2724;
                    }
                    if (((int)(NativeSupport.raw(36756, v2833))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v1017 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v1019 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v1019[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v1019[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v1019[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v1026 = MethodType.methodType();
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
                        v1017.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v1031 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v1031[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v1031[1] = Long.TYPE;
                        v1031[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v1040 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v1042 = new Object[3];
                        v1042[0] = v1017;
                        v1042[1] = "\u00d2";
                        v1042[2] = v1040;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v2833 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v2833 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v1048 = NewGlobalRef(v2833);
                        v2833 = sub_46EF4360ED20(a1, 36756, v1048);
                    }
                    v967 = new Object[3];
                    v967[0] = v943;
                    v1015 = Long.valueOf();
                    v967[1] = v1015;
                    // goto LABEL_1030;
                    // goto LABEL_4;
                    // goto LABEL_1276;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v943 = NativeSupport.exceptionOccurred();
            // goto LABEL_966;
        }
        if (self == 0) {
            v732 = env;
            if (NullPointerException.class == 0) {
                v752 = NativeSupport.raw(a1);
                // label LABEL_925:
                v141 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1276;
                }
                if ((NativeSupport.raw(a1, v752, Pl.class)) == 0) {
                    // goto LABEL_2724;
                }
                // goto LABEL_927;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_712:
                v690 = NativeSupport.exceptionOccurred();
                // goto LABEL_713;
            }
        }
        // label LABEL_924:
        v752 = NativeSupport.exceptionOccurred();
        // goto LABEL_925;
        v2834 = NativeSupport.getField(v943, v660);
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        if (((int)(NativeSupport.raw(36757, v2833))) != 0) {
            // label LABEL_912:
            v952 = env;
            if (Object.class == 0) {
                v752 = NativeSupport.raw(a1);
                // goto LABEL_925;
            }
            v953 = NativeSupport.raw(a1, 3, Object.class, 0);
            v953[0] = v2834;
            v959 = Long.valueOf();
            v953[1] = v959;
            if (NativeSupport.hasException()) {
                // goto LABEL_712;
            }
            v960 = Long.valueOf();
            v953[2] = v960;
            if (NativeSupport.hasException()) {
                // goto LABEL_712;
            }
            v964 = InternalUtil.invokeSpread();
            // goto LABEL_54;
            // goto LABEL_712;
            // goto LABEL_924;
        }
        if (Object.class == 0) {
            // goto LABEL_712;
        }
        if (lookup == 0) {
            // goto LABEL_712;
        }
        v662 = Object.lookup();
        // goto LABEL_712;
        v664 = env;
        if (Class.class == 0) {
            // goto LABEL_660;
        }
        v665 = NativeSupport.raw(a1, 3, Class.class, 0);
        v664 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_660;
        }
        NativeSupport.raw(a1, v665, 0, MethodHandles.Lookup.class);
        v664 = env;
        if (String.class == 0) {
            // goto LABEL_660;
        }
        NativeSupport.raw(a1, v665, 1, String.class);
        v664 = env;
        if (MethodType.class == 0) {
            // goto LABEL_660;
        }
        NativeSupport.raw(a1, v665, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_712;
        }
        v671 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        // goto LABEL_712;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_712;
        }
        v673 = env;
        if (self.findStatic == 0) {
            v690 = NativeSupport.raw(a1);
            // goto LABEL_713;
        }
        v2788 = NativeSupport.raw(a1, aBxes);
        v2839 = v662.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        if (Object.class == 0) {
            // goto LABEL_712;
        }
        v664 = env;
        if (Class.class == 0) {
            // goto LABEL_660;
        }
        v679 = NativeSupport.raw(a1, 3, Class.class, 0, v2788, v671);
        v679[0] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_712;
        }
        v683 = env;
        if (Long.TYPE == 0) {
            v690 = NativeSupport.raw(a1);
            // goto LABEL_713;
        }
        v685 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v679[1] = v685;
        v679[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_712;
        }
        v688 = MethodType.methodType();
        v664 = env;
        v944 = NativeSupport.raw(a1, 3, Object.class, 0, v679);
        v944[0] = v662;
        v944[1] = "q";
        v944[2] = v688;
        if (InternalUtil.class == 0) {
            // goto LABEL_712;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_712;
        }
        v2833 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_712;
        }
        v2833 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        v950 = NewGlobalRef(v2833);
        v2833 = sub_46EF4360ED20(a1, 36757, v950);
        // goto LABEL_912;
        // label LABEL_660:
        v690 = NativeSupport.raw(a1);
        // label LABEL_713:
        v64 = env;
        if (Pl.class == 0) {
            // goto LABEL_2723;
        }
        if ((NativeSupport.raw(a1, v690, Pl.class)) == 0) {
            // goto LABEL_2724;
        }
        // label LABEL_927:
        if (((int)(NativeSupport.raw(36760, v2833))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v974 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v976 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v976[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v976[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v976[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v983 = MethodType.methodType();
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
            v974.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v988 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v988[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v988[1] = Long.TYPE;
            v988[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v997 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v999 = new Object[3];
            v999[0] = v974;
            v999[1] = "\u00d2";
            v999[2] = v997;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v2833 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v1005 = NewGlobalRef(v2833);
            v2833 = sub_46EF4360ED20(a1, 36760, v1005);
        }
        v967 = new Object[3];
        v967[0] = v690;
        v972 = Long.valueOf();
        v967[1] = v972;
        // label LABEL_1030:
        v1062 = Long.valueOf();
        v967[2] = v1062;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v1066 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v1066 != 0) {
            // goto LABEL_2713;
        }
        // goto LABEL_631;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3aa69860  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean c(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v29;
            byte v30;
            long v35;
            long v37;
            long v40;
            long v46;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v72;
            long v74;
            long v76;
            long v77;
            long v83;
            long v84;
            long v88;
            long v90;
            long v91;
            long v93;
            long v95;
            long v98;
            long v102;
            long v104;
            long v109;
            long v110;
            long v115;
            long v117;
            long v121;
            long v122;
            long v125;
            long v126;
            long v132;
            long v133;
            long v137;
            long v139;
            long v140;
            long v142;
            byte v144;
            long v146;
            long v147;
            long v153;
            long v154;
            long v158;
            long v160;
            long v161;
            long v163;
            long v167;
            long v168;
            byte v170;
            long v172;
            long v173;
            long v175;
            long v177;
            long v183;
            long v184;
            long v188;
            long v191;
            long v192;
            long v195;
            long v199;
            long v201;
            long v206;
            long v207;
            long v212;
            long v214;
            long v218;
            long v219;
            long v221;
            long v223;
            long v226;
            long v230;
            long v232;
            long v237;
            long v238;
            long v243;
            long v245;
            long v249;
            long v252;
            long v255;
            long v257;
            long v259;
            long v261;
            long v264;
            long v265;
            long v271;
            long v272;
            long v276;
            long v278;
            long v279;
            long v281;
            long v283;
            long v290;
            long v292;
            long v297;
            long v298;
            long v303;
            long v305;
            long v309;
            long v310;
            long v324;
            long v326;
            long v365;
            long v367;
            long v370;
            long v374;
            long v376;
            long v383;
            long v389;
            long v393;
            long v395;
            long v401;
            long v405;
            long v407;
            long v413;
            long v415;
            long v417;
            long v423;
            long v426;
            long v432;
            long v435;
            long v441;
            long v443;
            long v445;
            long v447;
            long v449;
            long v457;
            long v458;

        if (arg0 == 0) {
            // goto LABEL_297;
        }
        if (arg0.length <= 0) {
            // goto LABEL_298;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_298;
        }
        if (arg0[0] == 0) {
            // label LABEL_297:
            // label LABEL_298:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(36704, v458))) == 0) {
            v35 = Object.lookup();
            return false;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v46 = MethodType.methodType();
            v35.findStatic();
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v35;
            v63[1] = "\u00d2";
            v63[2] = v61;
            v458 = InternalUtil.invokeMethodHandle();
            v458 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 36704, v69);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        // goto LABEL_25;
        v29 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_63;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_25:
        v29 = env;
        v30 = NativeSupport.raw(a1, self, self.g);
        if ((v27 == 0) || (v30 != 0)) {
            return false;
        }
        // goto LABEL_146;
        v167 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_146:
        v167 = env;
        v168 = NativeSupport.raw(a1, self, self.r);
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        if (R4.class == 0) {
            // goto LABEL_194;
        }
        if (self.c == 0) {
            // goto LABEL_194;
        }
        if (v168 != 0) {
            v170 = v168.c();
            if (v170 != 0) {
                return false;
            }
            if (self == 0) {
                v172 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_368;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
            }
            if (hs.class == 0) {
                // goto LABEL_238;
            }
            v172 = env;
            v173 = NativeSupport.raw(a1, self, self.X);
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (((int)(NativeSupport.raw(36718, v458))) != 0) {
                // goto LABEL_159;
            }
            // label LABEL_238:
            v257 = NativeSupport.exceptionOccurred();
            // goto LABEL_369;
            v175 = env;
            if (Class.class == 0) {
                // goto LABEL_378;
            }
            v367 = NativeSupport.raw(a1, 3, Class.class, 0);
            v175 = env;
            // label LABEL_378:
            v257 = NativeSupport.raw(a1);
            // goto LABEL_369;
            NativeSupport.raw(a1, v367, 2, v370);
            if (methodType == 0) {
                // goto LABEL_238;
            }
            v374 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            // goto LABEL_238;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_238;
            }
            v376 = env;
            NativeSupport.raw(a1, aBxes);
            v365.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (Boolean.class == 0) {
                // goto LABEL_238;
            }
            v172 = env;
            v457 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v175 = env;
            if (Class.class == 0) {
                // goto LABEL_378;
            }
            v383 = NativeSupport.raw(a1, 3, Class.class, 0);
            v175 = env;
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            NativeSupport.raw(a1, v383, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            v172 = env;
            v389 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v383[1] = v389;
            v383[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_238;
            }
            v393 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v175 = env;
            v395 = NativeSupport.raw(a1, 3, Object.class, 0, v383, v374);
            v395[0] = v365;
            v395[1] = "q";
            v395[2] = v393;
            v458 = InternalUtil.invokeMethodHandle();
            v458 = InternalUtil.spreadOf();
            v401 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 36718, v401);
            // label LABEL_159:
            v175 = env;
            v177 = NativeSupport.raw(a1, 3, Object.class, 0);
            v177[0] = v173;
            v183 = Long.valueOf();
            v177[1] = v183;
            v184 = Long.valueOf();
            v177[2] = v184;
            v188 = InternalUtil.invokeSpread();
            v188.booleanValue();
            return false;
            // goto LABEL_238;
            // goto LABEL_378;
            // goto LABEL_238;
            // goto LABEL_378;
            // label LABEL_368:
            v257 = NativeSupport.raw(a1);
            // goto LABEL_369;
            // goto LABEL_194;
        }
        v167 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_194;
        // label LABEL_219:
        v221 = NativeSupport.raw(a1);
        // label LABEL_220:
        v252 = env;
        if (Pl.class == 0) {
            // goto LABEL_373;
        }
        if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
            v144 = v221 instanceof Pl;
            // goto LABEL_123;
        }
        // label LABEL_105:
        if (((int)(NativeSupport.raw(36709, v458))) != 0) {
            // goto LABEL_106;
        }
        if (Object.class == 0) {
            // goto LABEL_120;
        }
        if (lookup == 0) {
            // goto LABEL_120;
        }
        v142 = Object.lookup();
        // goto LABEL_120;
        v191 = env;
        if (Class.class == 0) {
            // goto LABEL_195;
        }
        v192 = NativeSupport.raw(a1, 3, Class.class, 0);
        v191 = env;
        // label LABEL_195:
        v140 = NativeSupport.raw(a1);
        // goto LABEL_121;
        NativeSupport.raw(a1, v192, 2, v195);
        if (methodType == 0) {
            // goto LABEL_120;
        }
        v199 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        // goto LABEL_120;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_120;
        }
        v201 = env;
        if (self.findStatic == 0) {
            v140 = NativeSupport.raw(a1);
            // goto LABEL_121;
        }
        v445 = NativeSupport.raw(a1, aBxes);
        v142.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (Pl.class == 0) {
            // goto LABEL_332;
        }
        v206 = env;
        v207 = NativeSupport.raw(a1, 3, Class.class, 0, v445, v199);
        v206 = env;
        NativeSupport.raw(a1, v207, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_191;
        }
        v212 = env;
        if (Long.TYPE == 0) {
            v219 = NativeSupport.raw(a1);
            // goto LABEL_401;
        }
        v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v207[1] = v214;
        v207[2] = Long.TYPE;
        // label LABEL_191:
        // label LABEL_401:
        v144 = v219 instanceof Pl;
        // label LABEL_123:
        if (v144 == 0) {
            // goto LABEL_302;
        }
        // goto LABEL_124;
        v206 = env;
        v417 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
        v417[0] = v142;
        v417[1] = "\u00d2";
        v417[2] = v218;
        v458 = InternalUtil.invokeMethodHandle();
        v458 = InternalUtil.spreadOf();
        v423 = NewGlobalRef(v458);
        v458 = sub_46EF4360ED20(a1, 36709, v423);
        // label LABEL_106:
        v125 = env;
        if (Object.class == 0) {
            v72 = NativeSupport.raw(a1);
            v74 = env;
            if (Pl.class == 0) {
                // goto LABEL_301;
            }
            if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
                // goto LABEL_302;
            }
            // label LABEL_124:
            if (((int)(NativeSupport.raw(36712, v458))) != 0) {
                // goto LABEL_125;
            }
            if (Object.class == 0) {
                // goto LABEL_245;
            }
            if (lookup == 0) {
                // goto LABEL_245;
            }
            v163 = Object.lookup();
            // goto LABEL_245;
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_216;
            }
            v223 = NativeSupport.raw(a1, 3, Class.class, 0);
            v146 = env;
            // label LABEL_216:
            v161 = NativeSupport.raw(a1);
            // goto LABEL_246;
            NativeSupport.raw(a1, v223, 2, v226);
            if (methodType == 0) {
                // goto LABEL_245;
            }
            v230 = Object.methodType();
            // goto LABEL_245;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_245;
            }
            v232 = env;
            if (self.findStatic == 0) {
                v161 = NativeSupport.raw(a1);
                // goto LABEL_246;
            }
            v447 = NativeSupport.raw(a1, aBxes);
            v163.findStatic();
            if (Pl.class == 0) {
                // goto LABEL_332;
            }
            v237 = env;
            v238 = NativeSupport.raw(a1, 3, Class.class, 0, v447, v230);
            v237 = env;
            NativeSupport.raw(a1, v238, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_391;
            }
            v243 = env;
            if (Long.TYPE == 0) {
                v415 = NativeSupport.raw(a1);
                // goto LABEL_411;
            }
            v245 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v238[1] = v245;
            v238[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // label LABEL_391:
                v415 = NativeSupport.exceptionOccurred();
                // goto LABEL_411;
            }
            v249 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            v237 = env;
            v426 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
            v426[0] = v163;
            v426[1] = "\u00d2";
            v426[2] = v249;
            v458 = InternalUtil.invokeMethodHandle();
            v458 = InternalUtil.spreadOf();
            v432 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 36712, v432);
            // label LABEL_125:
            v146 = env;
            v147 = NativeSupport.raw(a1, 3, Object.class, 0);
            v147[0] = v72;
            v153 = Long.valueOf();
            v147[1] = v153;
            v154 = Long.valueOf();
            v147[2] = v154;
            v158 = InternalUtil.invokeSpread();
            v160 = env;
            if (NativeSupport.hasException()) {
                v161 = NativeSupport.raw(a1);
                // label LABEL_246:
                v74 = env;
                if (Pl.class == 0) {
                    // goto LABEL_301;
                }
                if ((NativeSupport.raw(a1, v161, Pl.class)) == 0) {
                    // goto LABEL_302;
                }
                // goto LABEL_248;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v158 != 0) {
                    Throw(v158);
                } else {
                    v261 = env;
                    if (NullPointerException.class == 0) {
                        v161 = NativeSupport.raw(a1);
                        // goto LABEL_246;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_245:
            v161 = NativeSupport.exceptionOccurred();
            // goto LABEL_246;
            // goto LABEL_216;
            // label LABEL_214:
            v72 = NativeSupport.exceptionOccurred();
            if ((v72 instanceof Pl) == 0) {
                // goto LABEL_302;
            }
            // goto LABEL_248;
            v415 = NativeSupport.raw(a1);
            // label LABEL_411:
            if ((v415 instanceof Pl) == 0) {
                // goto LABEL_302;
            }
            // goto LABEL_248;
            v72 = NativeSupport.exceptionOccurred();
            v74 = env;
            if (Pl.class == 0) {
                // goto LABEL_301;
            }
            if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
                // goto LABEL_302;
            }
            // label LABEL_248:
            if (((int)(NativeSupport.raw(36722, v458))) != 0) {
                // goto LABEL_249;
            }
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            if (lookup == 0) {
                // goto LABEL_263;
            }
            v281 = Object.lookup();
            // goto LABEL_263;
            v264 = env;
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v283 = NativeSupport.raw(a1, 3, Class.class, 0);
            v264 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            NativeSupport.raw(a1, v283, 0, MethodHandles.Lookup.class);
            v264 = env;
            if (String.class == 0) {
                // goto LABEL_283;
            }
            NativeSupport.raw(a1, v283, 1, String.class);
            v264 = env;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            NativeSupport.raw(a1, v283, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_263;
            }
            v290 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_263;
            }
            // goto LABEL_263;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_263;
            }
            v292 = env;
            if (self.findStatic == 0) {
                v279 = NativeSupport.raw(a1);
                // goto LABEL_284;
            }
            v449 = NativeSupport.raw(a1, aBxes);
            v281.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_263:
                v279 = NativeSupport.exceptionOccurred();
                // goto LABEL_284;
            }
            v297 = env;
            v298 = NativeSupport.raw(a1, 3, Class.class, 0, v449, v290);
            v297 = env;
            NativeSupport.raw(a1, v298, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_282:
                v310 = NativeSupport.exceptionOccurred();
                // goto LABEL_421;
            }
            v303 = env;
            if (Long.TYPE == 0) {
                v310 = NativeSupport.raw(a1);
                // goto LABEL_421;
            }
            v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v298[1] = v305;
            v298[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_282;
            }
            v309 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            v297 = env;
            v435 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
            v435[0] = v281;
            v435[1] = "\u00d2";
            v435[2] = v309;
            v458 = InternalUtil.invokeMethodHandle();
            v458 = InternalUtil.spreadOf();
            v441 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 36722, v441);
            // label LABEL_249:
            v264 = env;
            v265 = NativeSupport.raw(a1, 3, Object.class, 0);
            v265[0] = v72;
            if (Long.class == 0) {
                // goto LABEL_263;
            }
            if (Long.class == 0) {
                // goto LABEL_263;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_263;
            }
            v271 = Long.valueOf();
            v265[1] = v271;
            if (NativeSupport.hasException()) {
                // goto LABEL_263;
            }
            v272 = Long.valueOf();
            v265[2] = v272;
            if (NativeSupport.hasException()) {
                // goto LABEL_263;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_263;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_263;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_263;
            }
            v276 = InternalUtil.invokeSpread();
            v278 = env;
            if (NativeSupport.hasException()) {
                v279 = NativeSupport.raw(a1);
                // goto LABEL_284;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_263;
            }
            if (v276 != 0) {
                Throw(v276);
                // goto LABEL_263;
            }
            v405 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_263;
            v279 = NativeSupport.raw(a1);
            // label LABEL_284:
            v74 = env;
            if ((NativeSupport.raw(a1, v279, Pl.class)) != 0) {
                // goto LABEL_286;
            }
            // label LABEL_302:
            v326 = env;
            // label LABEL_303:
            NativeSupport.raw(a1, v279);
            return false;
            // label LABEL_301:
            NativeSupport.raw(a1);
            // goto LABEL_302;
            // label LABEL_283:
            v279 = NativeSupport.raw(a1);
            // goto LABEL_284;
            // goto LABEL_282;
            v310 = NativeSupport.raw(a1);
            // label LABEL_421:
            if ((v310 instanceof Pl) == 0) {
                // goto LABEL_302;
            }
            // goto LABEL_286;
            // label LABEL_332:
            v324 = NativeSupport.exceptionOccurred();
            // goto LABEL_333;
        }
        v126 = NativeSupport.raw(a1, 3, Object.class, 0);
        v126[0] = v310;
        v132 = Long.valueOf();
        v126[1] = v132;
        v133 = Long.valueOf();
        v126[2] = v133;
        v137 = InternalUtil.invokeSpread();
        v139 = env;
        if (NativeSupport.hasException()) {
            v140 = NativeSupport.raw(a1);
            // label LABEL_121:
            v74 = env;
            if (Pl.class == 0) {
                // goto LABEL_301;
            }
            v144 = NativeSupport.raw(a1, v140, Pl.class);
            // goto LABEL_123;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v137 != 0) {
                Throw(v137);
            } else {
                v259 = env;
                if (NullPointerException.class == 0) {
                    v140 = NativeSupport.raw(a1);
                    // goto LABEL_121;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_120:
        v140 = NativeSupport.exceptionOccurred();
        // goto LABEL_121;
        // goto LABEL_191;
        v219 = NativeSupport.raw(a1);
        // goto LABEL_401;
        // label LABEL_194:
        v221 = NativeSupport.exceptionOccurred();
        // goto LABEL_220;
        // goto LABEL_62;
        // label LABEL_63:
        v71 = NativeSupport.raw(a1);
        // label LABEL_64:
        v74 = env;
        if (Pl.class == 0) {
            // goto LABEL_301;
        }
        if ((NativeSupport.raw(a1, v71, Pl.class)) == 0) {
            // goto LABEL_302;
        }
        if (((int)(NativeSupport.raw(36706, v458))) != 0) {
            // label LABEL_67:
            v76 = env;
            v77 = NativeSupport.raw(a1, 3, Object.class, 0);
            v77[0] = v71;
            v83 = Long.valueOf();
            v77[1] = v83;
            v84 = Long.valueOf();
            v77[2] = v84;
            v88 = InternalUtil.invokeSpread();
            v90 = env;
            if (NativeSupport.hasException()) {
                v91 = NativeSupport.raw(a1);
                // label LABEL_103:
                v74 = env;
                if (Pl.class == 0) {
                    // goto LABEL_301;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    // goto LABEL_302;
                }
                // goto LABEL_105;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v88 != 0) {
                    Throw(v88);
                } else {
                    v255 = env;
                    if (NullPointerException.class == 0) {
                        v91 = NativeSupport.raw(a1);
                        // goto LABEL_103;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_81:
            v91 = NativeSupport.exceptionOccurred();
            // goto LABEL_103;
            // goto LABEL_102;
        }
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        if (lookup == 0) {
            // goto LABEL_81;
        }
        v93 = Object.lookup();
        // goto LABEL_81;
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_102;
        }
        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        // label LABEL_102:
        v91 = NativeSupport.raw(a1);
        // goto LABEL_103;
        NativeSupport.raw(a1, v95, 2, v98);
        if (methodType == 0) {
            // goto LABEL_81;
        }
        v102 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        // goto LABEL_81;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_81;
        }
        v104 = env;
        if (self.findStatic == 0) {
            v91 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v443 = NativeSupport.raw(a1, aBxes);
        v93.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (Pl.class == 0) {
            // goto LABEL_332;
        }
        v109 = env;
        v110 = NativeSupport.raw(a1, 3, Class.class, 0, v443, v102);
        v109 = env;
        NativeSupport.raw(a1, v110, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_101:
            v122 = NativeSupport.exceptionOccurred();
            // goto LABEL_389;
        }
        v115 = env;
        if (Long.TYPE == 0) {
            v122 = NativeSupport.raw(a1);
            // goto LABEL_389;
        }
        v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v110[1] = v117;
        v110[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_101;
        }
        v121 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v109 = env;
        v407 = NativeSupport.raw(a1, 3, Object.class, 0, v110);
        v407[0] = v93;
        v407[1] = "\u00d2";
        v407[2] = v121;
        v458 = InternalUtil.invokeMethodHandle();
        v458 = InternalUtil.spreadOf();
        v413 = NewGlobalRef(v458);
        v458 = sub_46EF4360ED20(a1, 36706, v413);
        // goto LABEL_67;
        // goto LABEL_101;
        v122 = NativeSupport.raw(a1);
        // label LABEL_389:
        if ((v122 instanceof Pl) == 0) {
            // goto LABEL_302;
        }
        // goto LABEL_105;
        // label LABEL_62:
        v71 = NativeSupport.exceptionOccurred();
        // goto LABEL_64;
    }

    // native EA: 0x46ef3aa6e340  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean j(Object[] arg0) {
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
            long v166;
            long v173;
            long v180;
            long v182;
            long v187;
            long v188;
            long v193;
            long v195;
            long v198;
            long v199;
            long v201;
            long v203;
            long v210;
            long v215;
            long v221;
            long v224;
            long v226;
            long v232;
            long v235;
            long v237;
            long v244;
            long v252;
            long v256;
            long v258;
            long v264;
            long v267;
            long v272;
            long v273;
            long v277;
            long v278;
            long v282;
            long v284;
            long v291;
            long v296;
            long v305;
            long v307;
            long v314;
            long v320;
            long v326;
            long v328;
            long v329;
            long v333;
            long v334;
            long v335;
            long v336;
            long v338;
            long v339;
            long v342;
            long v343;

        v336 = 0;
        if (arg0 == 0) {
            // goto LABEL_263;
        }
        if (arg0.length <= 0) {
            // goto LABEL_264;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_264;
        }
        if (arg0[0] == 0) {
            // label LABEL_263:
            // label LABEL_264:
            return false;
        }
        v335 = arg0[0].longValue();
        v15 = hs.a ^ v335;
        if (((int)(NativeSupport.raw(36728, v333))) == 0) {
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
            v63[1] = "\u00d2";
            v63[2] = v61;
            v333 = InternalUtil.invokeMethodHandle();
            v333 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 36728, v69);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v334 = v27.intValue();
        v335 = v334;
        if (v334 != 0) {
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
        if (self.l != 0) {
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(36734, v333))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            if (lookup == 0) {
                // goto LABEL_126;
            }
            v201 = Object.lookup();
            // goto LABEL_126;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v203 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v203, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v203, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v203, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v210 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v182 = env;
            if (self.findStatic == 0) {
                // goto LABEL_299;
            }
            v328 = NativeSupport.raw(a1, aBxes);
            v343 = v201.findStatic();
            // goto LABEL_126;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v215 = NativeSupport.raw(a1, 2, Class.class, 0, v328, v210, MethodHandles.Lookup.class, v333);
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            v165 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_300;
            }
            v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v215[0] = v221;
            v215[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_247;
            }
            v226 = NativeSupport.raw(a1, 3, Object.class, 0, v215);
            v226[0] = v201;
            v226[1] = "\u00d2";
            v226[2] = v224;
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_126;
            }
            v333 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_126;
            }
            v333 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v232 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 36734, v232);
        }
        v120 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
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
        if (((int)(NativeSupport.raw(36736, v333))) != 0) {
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
            if (CEb.W == 0) {
                // goto LABEL_300;
            }
            v338 = NativeSupport.raw(a1, CEb.class, CEb.W);
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v339 = 1;
            v166 = new CEb[1];
            if (v166 == 0) {
                // goto LABEL_126;
            }
            v165 = env;
            if (CEb.y == 0) {
                // goto LABEL_300;
            }
            v342 = NativeSupport.raw(a1, CEb.class, CEb.y);
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v166[0] = v342;
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (dh.class == 0) {
                // goto LABEL_126;
            }
            if (self.M == 0) {
                // goto LABEL_126;
            }
            if (v148 != 0) {
                v335 = v148.M(self);
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                // label LABEL_167:
                self.l = v335;
                // label LABEL_64:
                // goto LABEL_26;
                // label LABEL_65:
                v72 = env;
                if (NullPointerException.class == 0) {
                    v73 = NativeSupport.raw(a1);
                    // label LABEL_68:
                    v76 = env;
                    if ((NativeSupport.raw(a1, v73, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(36744, v333))) == 0) {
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
                            v103[1] = "\u00d2";
                            v103[2] = v101;
                            v333 = InternalUtil.invokeMethodHandle();
                            v333 = InternalUtil.spreadOf();
                            v109 = NewGlobalRef(v333);
                            // goto LABEL_298;
                        }
                        // label LABEL_252:
                        v267 = new Object[3];
                        v267[0] = v73;
                        v272 = Long.valueOf();
                        v267[1] = v272;
                        v273 = Long.valueOf();
                        v267[2] = v273;
                        v277 = InternalUtil.invokeSpread();
                        if (v277 != 0) {
                            v278 = env;
                            // label LABEL_269:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // goto LABEL_263;
                    }
                    // label LABEL_268:
                    v278 = env;
                    // goto LABEL_269;
                    // label LABEL_267:
                    NativeSupport.raw(a1);
                    // goto LABEL_268;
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
                // goto LABEL_167;
                // label LABEL_126:
                v135 = NativeSupport.exceptionOccurred();
                // label LABEL_248:
                v76 = env;
                if (Pl.class == 0) {
                    // goto LABEL_267;
                }
                if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                    // goto LABEL_268;
                }
                // goto LABEL_250;
                // label LABEL_300:
                v135 = NativeSupport.raw(a1);
                // goto LABEL_248;
            }
            // label LABEL_217:
            v165 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_126;
            // goto LABEL_300;
            // goto LABEL_247;
        }
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        if (lookup == 0) {
            // goto LABEL_126;
        }
        v235 = Object.lookup();
        // goto LABEL_126;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v237 = NativeSupport.raw(a1, 3, Class.class, 0);
        v120 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
        v120 = env;
        if (String.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v237, 1, String.class);
        v120 = env;
        if (MethodType.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v237, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_126;
        }
        v244 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        // goto LABEL_126;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_126;
        }
        v182 = env;
        v329 = NativeSupport.raw(a1, aBxes);
        v235.findStatic();
        // goto LABEL_126;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v343 = NativeSupport.raw(a1, 2, Class.class, 0, v329, v244, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v165 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_300;
        }
        v252 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v343[0] = v252;
        v343[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_126;
        }
        v256 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v120 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        v258 = NativeSupport.raw(a1, 3, Object.class, 0, v343);
        v258[0] = v235;
        v258[1] = "\u00d0";
        v258[2] = v256;
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_126;
        }
        v333 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_126;
        }
        v333 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v264 = NewGlobalRef(v333);
        v333 = sub_46EF4360ED20(a1, 36736, v264);
        // goto LABEL_141;
        // label LABEL_299:
        v135 = NativeSupport.raw(a1);
        // goto LABEL_248;
        // goto LABEL_101;
        v114 = NativeSupport.raw(a1);
        // label LABEL_102:
        v117 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1, v114, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(36730, v333))) != 0) {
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
                // goto LABEL_247;
            }
            v173 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v173, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v173, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v173, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v180 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v182 = env;
            if (self.findStatic == 0) {
                // goto LABEL_299;
            }
            v326 = NativeSupport.raw(a1, aBxes);
            v134.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v187 = env;
            v188 = NativeSupport.raw(a1, 3, Class.class, 0, v326, v180, MethodHandles.Lookup.class, v333);
            v187 = env;
            NativeSupport.raw(a1, v188, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_189;
            }
            v193 = env;
            if (Long.TYPE == 0) {
                v199 = NativeSupport.raw(a1);
                // goto LABEL_310;
            }
            v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v188[1] = v195;
            v188[2] = Long.TYPE;
            // label LABEL_189:
            // label LABEL_310:
            if ((v199 instanceof Pl) == 0) {
                v278 = env;
                // goto LABEL_269;
            }
            // goto LABEL_251;
            v187 = env;
            v314 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
            v314[0] = v134;
            v314[1] = "\u00d2";
            v314[2] = v198;
            v333 = InternalUtil.invokeMethodHandle();
            v333 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 36730, v320);
            // label LABEL_105:
            v120 = env;
            v121 = NativeSupport.raw(a1, 3, Object.class, 0);
            v121[0] = v199;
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
            // goto LABEL_217;
            // label LABEL_247:
            v135 = NativeSupport.raw(a1);
            // goto LABEL_248;
            // goto LABEL_189;
            v199 = NativeSupport.raw(a1);
            // goto LABEL_310;
            NativeSupport.exceptionOccurred();
            // label LABEL_119:
            // goto LABEL_268;
        }
        if ((v114 instanceof Pl) == 0) {
            // goto LABEL_268;
        }
        // label LABEL_250:
        // label LABEL_251:
        if (((int)(NativeSupport.raw(36742, v333))) != 0) {
            // goto LABEL_252;
        }
        v282 = Object.lookup();
        v284 = new Class[3];
        v284[0] = MethodHandles.Lookup.class;
        v284[1] = String.class;
        v284[2] = MethodType.class;
        v291 = MethodType.methodType();
        v282.findStatic();
        v296 = new Class[3];
        v296[0] = Object.class;
        v296[1] = Long.TYPE;
        v296[2] = Long.TYPE;
        v305 = MethodType.methodType();
        v307 = new Object[3];
        v307[0] = v282;
        v307[1] = "\u00d2";
        v307[2] = v305;
        v333 = InternalUtil.invokeMethodHandle();
        v333 = InternalUtil.spreadOf();
        v109 = NewGlobalRef(v333);
        // label LABEL_298:
        v333 = sub_46EF4360ED20(a1, 36742, v109);
        // goto LABEL_252;
    }

    // native EA: 0x46ef3aa71e90  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Y(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v40;
            long v42;
            long v45;
            long v50;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v79;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v97;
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
            long v152;
            long v157;
            long v159;
            long v166;
            long v171;
            long v174;
            long v182;
            long v184;
            long v190;
            long v192;
            long v198;
            long v200;
            long v207;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // label LABEL_146:
                        return;
                    }
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(36749, v207))) == 0) {
                        v40 = Object.lookup();
                        return;
                        v42 = new Class[3];
                        v45 = env;
                        NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
                        v42[1] = String.class;
                        v42[2] = MethodType.class;
                        v50 = MethodType.methodType();
                        v40.findStatic();
                        v57 = new Class[2];
                        v63 = GetStaticObjectField(Long.class);
                        v57[0] = v63;
                        v57[1] = Long.TYPE;
                        v66 = MethodType.methodType();
                        v68 = new Object[3];
                        v68[0] = v40;
                        v68[1] = "\u00d2";
                        v68[2] = v66;
                        v207 = InternalUtil.invokeMethodHandle();
                        v207 = InternalUtil.spreadOf();
                        v74 = NewGlobalRef(v207);
                        v207 = sub_46EF4360ED20(a1, 36749, v74);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    v27 = v25.intValue();
                    if (v27 == 0) {
                        // goto LABEL_38;
                    }
                    // goto LABEL_26;
                    v29 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_77;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_26:
                    v29 = env;
                    v30 = NativeSupport.raw(a1, self, self.l);
                    if (v30 == 0) {
                        return;
                    }
                    // goto LABEL_194;
                    v32 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_130;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_194:
                    v32 = env;
                    if (self.l == 0) {
                        // goto LABEL_130;
                    }
                    v33 = NativeSupport.raw(a1, self, self.l);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_101;
                    }
                    if (zD.class == 0) {
                        // goto LABEL_101;
                    }
                    if (self.G == 0) {
                        // goto LABEL_101;
                    }
                    if (v33 != 0) {
                        v33.G();
                        // label LABEL_38:
                        self.l = 0;
                        return;
                        // goto LABEL_101;
                    }
                    // label LABEL_128:
                    v32 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_101;
                    // label LABEL_130:
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_131;
                    // goto LABEL_101;
                    // goto LABEL_76;
                    // label LABEL_77:
                    v76 = NativeSupport.raw(a1);
                    // label LABEL_78:
                    v79 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_150;
                    }
                    if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
                        v99 = env;
                        // label LABEL_97:
                        v103 = NativeSupport.raw(a1, v76, Pl.class);
                        // label LABEL_133:
                        if (v103 != 0) {
                            if (((int)(NativeSupport.raw(36762, v207))) == 0) {
                                v157 = Object.lookup();
                                return;
                                v159 = new Class[3];
                                v159[0] = MethodHandles.Lookup.class;
                                v159[1] = String.class;
                                v159[2] = MethodType.class;
                                v166 = MethodType.methodType();
                                return;
                                v157.findStatic();
                                return;
                                v171 = new Class[3];
                                v174 = env;
                                NativeSupport.raw(a1, v171, 0, Object.class);
                                v171[1] = Long.TYPE;
                                v171[2] = Long.TYPE;
                                v182 = MethodType.methodType();
                                v184 = new Object[3];
                                v184[0] = v157;
                                v184[1] = "\u00d2";
                                v184[2] = v182;
                                v207 = InternalUtil.invokeMethodHandle();
                                v207 = InternalUtil.spreadOf();
                                v190 = NewGlobalRef(v207);
                                v207 = sub_46EF4360ED20(a1, 36762, v190);
                            }
                            v140 = new Object[3];
                            v140[0] = v76;
                            v146 = Long.valueOf();
                            v140[1] = v146;
                            v147 = Long.valueOf();
                            v140[2] = v147;
                            v151 = InternalUtil.invokeSpread();
                            if (v151 != 0) {
                                // goto LABEL_145;
                            }
                            // goto LABEL_146;
                        }
                        // label LABEL_150:
                        v152 = env;
                        // goto LABEL_151;
                    }
                    if (((int)(NativeSupport.raw(36752, v207))) != 0) {
                        // goto LABEL_81;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_101;
                    }
                    if (lookup == 0) {
                        // goto LABEL_101;
                    }
                    v105 = Object.lookup();
                    // goto LABEL_101;
                    v82 = env;
                    if (Class.class == 0) {
                        // goto LABEL_121;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v82 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_121;
                    }
                    NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                    v82 = env;
                    if (String.class == 0) {
                        // goto LABEL_121;
                    }
                    NativeSupport.raw(a1, v107, 1, String.class);
                    v82 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_121;
                    }
                    NativeSupport.raw(a1, v107, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_101;
                    }
                    v114 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_101;
                    }
                    // goto LABEL_101;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_101;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        v97 = NativeSupport.raw(a1);
                        // goto LABEL_131;
                    }
                    v200 = NativeSupport.raw(a1, aBxes);
                    v105.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_101;
                    }
                    if (Pl.class == 0) {
                        v151 = NativeSupport.exceptionOccurred();
                        // label LABEL_145:
                        v152 = env;
                        // label LABEL_151:
                        NativeSupport.raw(a1, v151);
                        return;
                    }
                    v121 = env;
                    v122 = NativeSupport.raw(a1, 3, Class.class, 0, v200, v114);
                    v121 = env;
                    NativeSupport.raw(a1, v122, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_120;
                    }
                    v127 = env;
                    if (Long.TYPE == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_191;
                    }
                    v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v122[1] = v129;
                    v122[2] = Long.TYPE;
                    // label LABEL_120:
                    // label LABEL_191:
                    v99 = env;
                    // goto LABEL_97;
                    v121 = env;
                    v192 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                    v192[0] = v105;
                    v192[1] = "\u00d2";
                    v192[2] = v133;
                    v207 = InternalUtil.invokeMethodHandle();
                    v207 = InternalUtil.spreadOf();
                    v198 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(a1, 36752, v198);
                    // label LABEL_81:
                    v82 = env;
                    v83 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v83[0] = v134;
                    v89 = Long.valueOf();
                    v83[1] = v89;
                    v90 = Long.valueOf();
                    v83[2] = v90;
                    v94 = InternalUtil.invokeSpread();
                    v96 = env;
                    if (NativeSupport.hasException()) {
                        v97 = NativeSupport.raw(a1);
                        // label LABEL_131:
                        v138 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_150;
                        }
                        v103 = NativeSupport.raw(a1, v97, Pl.class);
                        // goto LABEL_133;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v94 == 0) {
                            // goto LABEL_128;
                        }
                        Throw(v94);
                    }
                    // label LABEL_101:
                    v97 = NativeSupport.exceptionOccurred();
                    // goto LABEL_131;
                    // label LABEL_121:
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_131;
                    // goto LABEL_120;
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                    // label LABEL_76:
                    v76 = NativeSupport.exceptionOccurred();
                    // goto LABEL_78;
                }
            }
        }
    }

    // native EA: 0x46ef3aa74030  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void F(Object[] arg0) {
            byte v8;
            long v11;
            long v18;
            long v21;
            long v26;
            long v27;
            long v31;
            long v37;
            long v45;
            long v47;
            long v53;
            long v61;
            long v64;
            long v73;
            long v75;
            long v81;
            long v85;

        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 0) {
            // goto LABEL_40;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_40:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_42:
            return;
        }
        v11 = arg0[0].longValue();
        v18 = v11 ^ hs.a;
        if (((int)(NativeSupport.raw(36765, v85))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v53 = MethodType.methodType();
            return;
            v45.findStatic();
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, Object.class);
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v45;
            v75[1] = "q";
            v75[2] = v73;
            v85 = InternalUtil.invokeMethodHandle();
            v85 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(a1, 36765, v81);
        }
        v21 = new Object[3];
        v21[0] = self.X;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        v31.booleanValue();
        v37 = Long.valueOf(v18 ^ 0x275256B43347);
        // [invalid target] v18 ^ 0x275256B43347[0] = /*value unresolved*/ null;
        self.Y(v18 ^ 0x275256B43347);
        return;
        // goto LABEL_42;
    }

    // native EA: 0x46ef3aa74eb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void z(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            boolean v29;
            long v31;
            long v32;
            long v36;
            long v40;
            long v44;
            long v53;
            long v59;
            long v61;
            long v68;
            long v75;
            long v83;
            long v85;
            long v91;
            long v93;
            long v94;
            long v96;
            long v102;
            long v104;
            long v110;
            long v113;
            long v118;
            long v120;
            long v122;
            long v128;
            long v129;
            long v131;
            long v134;
            long v135;
            long v141;
            long v142;
            long v146;
            long v148;
            long v149;
            long v151;
            long v158;
            long v160;
            long v165;
            long v166;
            long v171;
            long v173;
            long v176;
            long v177;
            long v179;
            long v181;
            long v186;
            long v187;
            long v191;
            long v194;
            long v196;
            long v203;
            long v208;
            long v217;
            long v219;
            long v225;
            long v227;
            long v231;
            long v237;
            long v242;
            long v247;
            long v249;
            long v251;

        if (arg0 == 0) {
            // goto LABEL_68;
        }
        if (arg0.length <= 0) {
            // goto LABEL_68;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_68:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_186:
            return;
        }
        v11 = arg0[0].longValue();
        v15 = hs.a ^ v11;
        if (((int)(NativeSupport.raw(36768, v249))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            v59.findStatic();
            v75 = new Class[2];
            v75[0] = Long.TYPE;
            v75[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v59;
            v85[1] = "\u00d2";
            v85[2] = v83;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 36768, v91);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v247 = v27.intValue();
        v29 = ((int)v247) == 0;
        if (v29) {
            // goto LABEL_55;
        }
        if (((int)(NativeSupport.raw(36770, v249))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_100;
            }
            if (lookup == 0) {
                // goto LABEL_100;
            }
            v93 = Object.lookup();
            // goto LABEL_100;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v96 = NativeSupport.raw(a1, 3, Class.class, 0);
            v31 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
            v31 = env;
            if (String.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v96, 1, String.class);
            v31 = env;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v96, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_100;
            }
            v102 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            // goto LABEL_100;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_100;
            }
            v104 = env;
            if (self.findStatic == 0) {
                v94 = NativeSupport.raw(a1);
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, "a");
            v251 = v93.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (Integer.class == 0) {
                // goto LABEL_100;
            }
            v110 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v113 = NativeSupport.raw(a1, 2, Class.class, 0);
            v113[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            v110 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_245;
            }
            v118 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v113[1] = v118;
            if (MethodType.class == 0) {
                // goto LABEL_100;
            }
            v120 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v31 = env;
            if (Object.class == 0) {
                // label LABEL_126:
                v94 = NativeSupport.raw(a1);
                // goto LABEL_127;
            }
            v122 = NativeSupport.raw(a1, 3, Object.class, 0, v113, v102);
            v122[0] = v93;
            v122[1] = "v";
            v122[2] = v120;
            if (InternalUtil.class == 0) {
                // goto LABEL_100;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_100;
            }
            v249 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_100;
            }
            v249 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v128 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 36770, v128);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        v32 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_100;
        }
        if (Integer.class == 0) {
            // goto LABEL_100;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_100;
        }
        v36 = Integer.valueOf();
        v32[0] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_100;
        }
        v40 = Long.valueOf();
        v32[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_100;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Integer.class == 0) {
            // goto LABEL_100;
        }
        if (self.intValue == 0) {
            // goto LABEL_100;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (self == 0) {
            v110 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
        }
        if (hs.class == 0) {
            // goto LABEL_100;
        }
        if (self.g == 0) {
            // goto LABEL_100;
        }
        self.g = LOBYTE(v44.intValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        // label LABEL_47:
        if (self.r == 0) {
            // goto LABEL_100;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (R4.class == 0) {
            // goto LABEL_100;
        }
        if (self.l == 0) {
            // goto LABEL_100;
        }
        if (self.r != 0) {
            v247 = (int)(self.r.l());
            if (((int)v247) != 0) {
                return;
            }
            // label LABEL_55:
            v53 = Long.valueOf(v15 ^ 0x7CB7A09761A5);
        // [invalid target] v15 ^ 0x7CB7A09761A5[0] = /*value unresolved*/ null;
            self.I(v15 ^ 0x7CB7A09761A5);
            return;
            // goto LABEL_186;
            return;
            // goto LABEL_100;
        }
        v110 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_100;
        // goto LABEL_245;
        v110 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_47;
        // label LABEL_100:
        v94 = NativeSupport.exceptionOccurred();
        // goto LABEL_127;
        // label LABEL_245:
        v94 = NativeSupport.raw(a1);
        // label LABEL_127:
        v131 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        if ((NativeSupport.raw(a1, v94, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(36781, v249))) != 0) {
                // goto LABEL_130;
            }
            if (Object.class == 0) {
                // goto LABEL_150;
            }
            if (lookup == 0) {
                // goto LABEL_150;
            }
            v148 = Object.lookup();
            // goto LABEL_150;
            v134 = env;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v151 = NativeSupport.raw(a1, 3, Class.class, 0);
            v134 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v151, 0, MethodHandles.Lookup.class);
            v134 = env;
            if (String.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v151, 1, String.class);
            v134 = env;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v151, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_150;
            }
            v158 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            // goto LABEL_150;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            v160 = env;
            if (self.findStatic == 0) {
                v149 = NativeSupport.raw(a1);
                // goto LABEL_171;
            }
            v242 = NativeSupport.raw(a1, aBxes);
            v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            v165 = env;
            v166 = NativeSupport.raw(a1, 3, Class.class, 0, v242, v158);
            v165 = env;
            NativeSupport.raw(a1, v166, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_169;
            }
            v171 = env;
            if (Long.TYPE == 0) {
                v177 = NativeSupport.raw(a1);
                // goto LABEL_240;
            }
            v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v166[1] = v173;
            v166[2] = Long.TYPE;
            // label LABEL_169:
            // label LABEL_240:
            if ((v177 instanceof Pl) == 0) {
                Throw(v177);
                return;
            }
            // goto LABEL_174;
            v165 = env;
            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
            v231[0] = v148;
            v231[1] = "\u00d2";
            v231[2] = v176;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v237 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 36781, v237);
            // label LABEL_130:
            v134 = env;
            v135 = NativeSupport.raw(a1, 3, Object.class, 0);
            v135[0] = v177;
            if (Long.class == 0) {
                // goto LABEL_150;
            }
            if (Long.class == 0) {
                // goto LABEL_150;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_150;
            }
            v141 = Long.valueOf();
            v135[1] = v141;
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            v142 = Long.valueOf();
            v135[2] = v142;
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_150;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_150;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_150;
            }
            v146 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (v146 != 0) {
                Throw();
                // label LABEL_150:
                v149 = NativeSupport.exceptionOccurred();
                // goto LABEL_171;
            }
            v227 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_150;
            v149 = NativeSupport.raw(a1);
            // label LABEL_171:
            v179 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v149, Pl.class)) != 0) {
                    // goto LABEL_173;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_218:
            Throw(v149);
            return;
            // label LABEL_170:
            v149 = NativeSupport.raw(a1);
            // goto LABEL_171;
            // goto LABEL_169;
            v177 = NativeSupport.raw(a1);
            // goto LABEL_240;
            v129 = NativeSupport.exceptionOccurred();
            // label LABEL_144:
            // goto LABEL_218;
        }
        if ((v129 instanceof Pl) == 0) {
            // goto LABEL_218;
        }
        // label LABEL_173:
        // label LABEL_174:
        if (((int)(NativeSupport.raw(36787, v249))) == 0) {
            v194 = Object.lookup();
            return;
            v196 = new Class[3];
            v196[0] = MethodHandles.Lookup.class;
            v196[1] = String.class;
            v196[2] = MethodType.class;
            v203 = MethodType.methodType();
            return;
            v194.findStatic();
            return;
            v208 = new Class[3];
            v208[0] = Object.class;
            v208[1] = Long.TYPE;
            v208[2] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v194;
            v219[1] = "\u00d2";
            v219[2] = v217;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v225 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 36787, v225);
        }
        v181 = new Object[3];
        v181[0] = v129;
        v186 = Long.valueOf();
        v181[1] = v186;
        v187 = Long.valueOf();
        v181[2] = v187;
        v191 = InternalUtil.invokeSpread();
        if (v191 != 0) {
            Throw();
            return;
        }
        // goto LABEL_186;
    }

    // native EA: 0x46ef3aa77bc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void I(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v39;
            long v43;
            long v47;
            long v51;
            long v60;
            long v62;
            long v68;
            long v76;
            long v79;
            long v88;
            long v90;
            long v96;
            long v99;
            long v101;
            long v108;
            long v117;
            long v124;
            long v126;
            long v132;
            long v138;
            long v139;

        if (arg0 == 0) {
            // goto LABEL_65;
        }
        if (arg0.length <= 0) {
            // goto LABEL_65;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_65:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_67;
        }
        v11 = arg0[0].longValue();
        v15 = hs.a ^ v11;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(36790, v138))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v68 = MethodType.methodType();
            return;
            v60.findStatic();
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, Object.class);
            v76[1] = Long.TYPE;
            v76[2] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v60;
            v90[1] = "q";
            v90[2] = v88;
            v138 = InternalUtil.invokeMethodHandle();
            v138 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(a1, 36790, v96);
        }
        v18 = new Object[3];
        v18[0] = self.X;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        v139 = (int)(v28.booleanValue());
        return;
        v34 = Long.valueOf(v15 ^ 0x6B42615E32AF);
        // [invalid target] v15 ^ 0x6B42615E32AF[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_67;
        }
        self.Y(v15 ^ 0x6B42615E32AF);
        if (self == 0) {
        }
        if (self.r != 0) {
            self.r.R();
            if (((int)(NativeSupport.raw(36792, v138))) == 0) {
                v99 = Object.lookup();
                return;
                v101 = new Class[3];
                v101[0] = MethodHandles.Lookup.class;
                v101[1] = String.class;
                v101[2] = MethodType.class;
                v108 = MethodType.methodType();
                return;
                v99.findStatic();
                v117 = new Class[2];
                v117[0] = Integer.TYPE;
                v117[1] = Long.TYPE;
                v124 = MethodType.methodType();
                v126 = new Object[3];
                v126[0] = v99;
                v126[1] = "v";
                v126[2] = v124;
                v138 = InternalUtil.invokeMethodHandle();
                v138 = InternalUtil.spreadOf();
                v132 = NewGlobalRef(v138);
                v138 = sub_46EF4360ED20(a1, 36792, v132);
            }
            v39 = new Object[2];
            v43 = Integer.valueOf();
            v39[0] = v43;
            v47 = Long.valueOf();
            v39[1] = v47;
            v51 = InternalUtil.invokeSpread();
            self.g = LOBYTE(v51.intValue());
        } else {
            // label LABEL_67:
        }
    }

    // native EA: 0x46ef3aa795e0  (()La/bE;)
    // lift confidence: high
    public bE g() {
            return self.n;
    }

    // native EA: 0x46ef3aa796e0  (()La/R4;)
    // lift confidence: high
    public R4 r() {
            return self.r;
    }

    // native EA: 0x46ef3aa797e0  (()La/AQ;)
    // lift confidence: high
    public AQ J() {
            return self.E;
    }

    // native EA: 0x46ef3aa798e0  (()La/AC;)
    // lift confidence: high
    public AC c() {
            return self.X;
    }

    // native EA: 0x46ef3aa799e0  (()La/aZ;)
    // lift confidence: high
    public aZ W() {
            return self.s;
    }

    // native EA: 0x46ef3aa79ae0  (()Z)
    // lift confidence: high
    public boolean m() {
            return (self.g != 0);
    }

    // native EA: 0x46ef3aa79be0  (()La/zD;)
    // lift confidence: high
    public zD e() {
            return self.l;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3aa79ce0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3aa79cf0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4DA2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hs.c == 0) {
            // goto LABEL_206;
        }
        v158 = hs.c.get(v9);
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
        if (hs.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hs.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hs.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hs.b, v40, 2);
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
        if (hs.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hs.d.get(v158);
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
            if (((int)(NativeSupport.raw(36798, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 36798, v119);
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
            if (((int)(NativeSupport.raw(36801, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 36801, v125);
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
                        if (((int)(NativeSupport.raw(36807, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x730068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 36807, v155);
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
            if (hs.class == 0) {
                // goto LABEL_185;
            }
            if (hs.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hs.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hs.class, hs.d);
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
        if (hs.c == 0) {
            // goto LABEL_206;
        }
        v158 = hs.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3aa7bfd0  ((IJIIJ)I)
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

    // native EA: 0x46ef3aa7c0a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hs.a(v73);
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

    // native EA: 0x46ef3aa7cca0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hs.class == 0) {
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
        if (((int)(NativeSupport.raw(36800, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 36800, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(36803, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 36803, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(36804, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 36804, v86);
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

    // native EA: 0x46ef3aa7df10  ((JJ)I)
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
        if (hs.class == 0) {
            // goto LABEL_138;
        }
        if (hs.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hs.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hs.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hs.h[0] != 0) {
            // goto LABEL_7;
        }
        if (hs.class == 0) {
            // goto LABEL_138;
        }
        if (hs.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hs.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hs.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hs.f[0] != 0) && ((hs.f[0] instanceof String) != 0)) {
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
                    v62 = ((-12) + ((v5 >> 35) & 0x7F)) + ((((-12) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hs.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hs.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hs.f[0].toCharArray();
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
                        if (hs.class == 0) {
                            break;
                        }
                        if (hs.h == 0) {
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
                        if (hs.h == 0) {
                            // goto LABEL_135;
                        }
                        hs.h[(int)v6] = v50;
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

    // native EA: 0x46ef3aa7edd0  (()V)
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
            Object[] v460 = new Object[2];
            Object[] v462 = new Object[3];
            Object[] v464 = new Object[4];
            Object[] v466 = new Object[4];
            Object[] v468 = new Object[5];
            Object[] v471 = new Object[5];
            Object[] v474 = new Object[5];
            Object[] v477 = new Object[8];
            Object[] v480 = new Object[8];
            Object[] v483 = new Object[8];
            Object[] v506 = new Object[4];
            Object[] v507 = new Object[6];
            Object[] v509 = new Object[6];
            Object[] v511 = new Object[8];
            Object[] v513 = new Object[6];
            Object[] v514 = new Object[6];
            Object[] v515 = new Object[6];
            Object[] v516 = new Object[6];
            Object[] v517 = new Object[6];
            Object[] v518 = new Object[6];
            Object[] v519 = new Object[6];
            Object[] v520 = new Object[6];
            Object[] v521 = new Object[6];
            Object[] v522 = new Object[6];
            Object[] v523 = new Object[6];
            Object[] v524 = new Object[6];
            Object[] v525 = new Object[6];
            Object[] v526 = new Object[6];
            Object[] v527 = new Object[6];
            Object[] v528 = new Object[6];
            Object[] v529 = new Object[6];
            Object[] v530 = new Object[6];
            Object[] v531 = new Object[6];
            Object[] v532 = new Object[6];
            Object[] v533 = new Object[6];
            Object[] v534 = new Object[6];
            Object[] v535 = new Object[6];
            Object[] v536 = new Object[11];

        if (((int)(NativeSupport.raw(36810, v362))) != 0) {
            if (hs.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x6C000C006C0033);
            v362 = v35.intern();
            v37 = NewGlobalRef(v362);
            v362 = sub_46EF4360ED20(env, 36810, v37);
            if (hs.f != 0) {
                // label LABEL_7:
                hs.f[0] = v362;
                if (((int)(NativeSupport.raw(36811, v361))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x7D002D005A000C);
                    v361 = v39.intern();
                    v41 = NewGlobalRef(v361);
                    v361 = sub_46EF4360ED20(env, 36811, v41);
                }
                hs.f[1] = v361;
                if (((int)(NativeSupport.raw(36812, v360))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v360 = v42.intern();
                    v44 = NewGlobalRef(v360);
                    v360 = sub_46EF4360ED20(env, 36812, v44);
                }
                hs.f[2] = v360;
                if (((int)(NativeSupport.raw(36813, v359))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x3007300790077);
                    v359 = v45.intern();
                    v47 = NewGlobalRef(v359);
                    v359 = sub_46EF4360ED20(env, 36813, v47);
                }
                hs.f[3] = v359;
                if (((int)(NativeSupport.raw(36814, v358))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x6E001900030059);
                    v358 = v48.intern();
                    v50 = NewGlobalRef(v358);
                    v358 = sub_46EF4360ED20(env, 36814, v50);
                }
                hs.f[4] = v358;
                if (((int)(NativeSupport.raw(36815, v357))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x3700720010001C);
                    v357 = v51.intern();
                    v53 = NewGlobalRef(v357);
                    v357 = sub_46EF4360ED20(env, 36815, v53);
                }
                hs.f[5] = v357;
                hs.f[6] = Integer.TYPE;
                if (((int)(NativeSupport.raw(36816, v356))) != 0) {
                    if (hs.h != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v356 = v54.intern();
                    v56 = NewGlobalRef(v356);
                    v356 = sub_46EF4360ED20(env, 36816, v56);
                    if (hs.h != 0) {
                        // label LABEL_32:
                        hs.h[6] = v356;
                        if (((int)(NativeSupport.raw(36817, v355))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x1B007700050059);
                            v355 = v57.intern();
                            v59 = NewGlobalRef(v355);
                            v355 = sub_46EF4360ED20(env, 36817, v59);
                        }
                        hs.f[7] = v355;
                        hs.f[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(36818, v354))) != 0) {
                            if (hs.h != 0) {
                                // label LABEL_45:
                                hs.h[8] = v354;
                                if (((int)(NativeSupport.raw(36819, v353))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x77003300770021);
                                    v353 = v63.intern();
                                    v65 = NewGlobalRef(v353);
                                    v353 = sub_46EF4360ED20(env, 36819, v65);
                                }
                                hs.f[9] = v353;
                                if (((int)(NativeSupport.raw(36820, v352))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x26005D00130047);
                                    v352 = v66.intern();
                                    v68 = NewGlobalRef(v352);
                                    v352 = sub_46EF4360ED20(env, 36820, v68);
                                }
                                hs.f[10] = v352;
                                if (((int)(NativeSupport.raw(36821, v351))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x3C0019000D0064);
                                    v351 = v69.intern();
                                    v71 = NewGlobalRef(v351);
                                    v351 = sub_46EF4360ED20(env, 36821, v71);
                                }
                                hs.f[11] = v351;
                                if (((int)(NativeSupport.raw(36822, v350))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&2621517);
                                    v350 = v72.intern();
                                    v74 = NewGlobalRef(v350);
                                    v350 = sub_46EF4360ED20(env, 36822, v74);
                                }
                                hs.f[12] = v350;
                                if (((int)(NativeSupport.raw(36823, v349))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x79001500040034);
                                    v349 = v75.intern();
                                    v77 = NewGlobalRef(v349);
                                    v349 = sub_46EF4360ED20(env, 36823, v77);
                                }
                                hs.f[13] = v349;
                                if (((int)(NativeSupport.raw(36824, v348))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x22006E0038004E);
                                    v348 = v78.intern();
                                    v80 = NewGlobalRef(v348);
                                    v348 = sub_46EF4360ED20(env, 36824, v80);
                                }
                                hs.f[14] = v348;
                                if (((int)(NativeSupport.raw(36825, v347))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x15006B00770015);
                                    v347 = v81.intern();
                                    v83 = NewGlobalRef(v347);
                                    v347 = sub_46EF4360ED20(env, 36825, v83);
                                }
                                hs.f[15] = v347;
                                if (((int)(NativeSupport.raw(36827, v346))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x16000E007A005C);
                                    v346 = v85.intern();
                                    v87 = NewGlobalRef(v346);
                                    v346 = sub_46EF4360ED20(env, 36827, v87);
                                }
                                hs.f[16] = v346;
                                if (((int)(NativeSupport.raw(36828, v345))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&7208974);
                                    v345 = v89.intern();
                                    v91 = NewGlobalRef(v345);
                                    v345 = sub_46EF4360ED20(env, 36828, v91);
                                }
                                hs.f[17] = v345;
                                if (((int)(NativeSupport.raw(36829, v344))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x58006200360052);
                                    v344 = v93.intern();
                                    v95 = NewGlobalRef(v344);
                                    v344 = sub_46EF4360ED20(env, 36829, v95);
                                }
                                hs.f[18] = v344;
                                if (((int)(NativeSupport.raw(36830, v343))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x7B002E00450065);
                                    v343 = v97.intern();
                                    v99 = NewGlobalRef(v343);
                                    v343 = sub_46EF4360ED20(env, 36830, v99);
                                }
                                hs.f[19] = v343;
                                if (((int)(NativeSupport.raw(36831, v342))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x790026003D0043);
                                    v342 = v101.intern();
                                    v103 = NewGlobalRef(v342);
                                    v342 = sub_46EF4360ED20(env, 36831, v103);
                                }
                                hs.f[20] = v342;
                                if (((int)(NativeSupport.raw(36832, v341))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x54007E0053);
                                    v341 = v105.intern();
                                    v107 = NewGlobalRef(v341);
                                    v341 = sub_46EF4360ED20(env, 36832, v107);
                                }
                                hs.f[21] = v341;
                                hs.f[22] = Void.TYPE;
                                if (((int)(NativeSupport.raw(36833, v340))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v116 = NativeSupport.newString(stack);
                                    v340 = v116.intern();
                                    v118 = NewGlobalRef(v340);
                                    v340 = sub_46EF4360ED20(env, 36833, v118);
                                }
                                if (hs.h != 0) {
                                    hs.h[22] = v340;
                                    if (((int)(NativeSupport.raw(36834, v339))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v339 = v120.intern();
                                        v122 = NewGlobalRef(v339);
                                        v339 = sub_46EF4360ED20(env, 36834, v122);
                                    }
                                    hs.f[23] = v339;
                                    if (((int)(NativeSupport.raw(36835, v338))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x1E000C0012006C);
                                        v338 = v124.intern();
                                        v126 = NewGlobalRef(v338);
                                        v338 = sub_46EF4360ED20(env, 36835, v126);
                                    }
                                    hs.f[24] = v338;
                                    if (((int)(NativeSupport.raw(36837, v337))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x3001100070050);
                                        v337 = v128.intern();
                                        v130 = NewGlobalRef(v337);
                                        v337 = sub_46EF4360ED20(env, 36837, v130);
                                    }
                                    hs.f[25] = v337;
                                    if (((int)(NativeSupport.raw(36838, v336))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0x3C0034007B0053);
                                        v336 = v132.intern();
                                        v134 = NewGlobalRef(v336);
                                        v336 = sub_46EF4360ED20(env, 36838, v134);
                                    }
                                    hs.f[26] = v336;
                                    if (((int)(NativeSupport.raw(36840, v335))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(&0x3001E00020052);
                                        v335 = v136.intern();
                                        v138 = NewGlobalRef(v335);
                                        v335 = sub_46EF4360ED20(env, 36840, v138);
                                    }
                                    hs.f[27] = v335;
                                    if (((int)(NativeSupport.raw(36841, v334))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v140 = NativeSupport.newString(&0x4400380071002E);
                                        v334 = v140.intern();
                                        v142 = NewGlobalRef(v334);
                                        v334 = sub_46EF4360ED20(env, 36841, v142);
                                    }
                                    hs.f[28] = v334;
                                    if (((int)(NativeSupport.raw(36843, v333))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v144 = NativeSupport.newString(&0x11001F004A005F);
                                        v333 = v144.intern();
                                        v146 = NewGlobalRef(v333);
                                        v333 = sub_46EF4360ED20(env, 36843, v146);
                                    }
                                    hs.f[29] = v333;
                                    if (((int)(NativeSupport.raw(36844, v332))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v332 = v148.intern();
                                        v150 = NewGlobalRef(v332);
                                        v332 = sub_46EF4360ED20(env, 36844, v150);
                                    }
                                    hs.f[30] = v332;
                                    if (((int)(NativeSupport.raw(36846, v331))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v152 = NativeSupport.newString(&0x32007700450008);
                                        v331 = v152.intern();
                                        v154 = NewGlobalRef(v331);
                                        v331 = sub_46EF4360ED20(env, 36846, v154);
                                    }
                                    hs.f[31] = v331;
                                    if (((int)(NativeSupport.raw(36847, v330))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v156 = NativeSupport.newString(&0x27004A00520064);
                                        v330 = v156.intern();
                                        v158 = NewGlobalRef(v330);
                                        v330 = sub_46EF4360ED20(env, 36847, v158);
                                    }
                                    hs.f[32] = v330;
                                    if (((int)(NativeSupport.raw(36849, v329))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v329 = v160.intern();
                                        v162 = NewGlobalRef(v329);
                                        v329 = sub_46EF4360ED20(env, 36849, v162);
                                    }
                                    hs.f[33] = v329;
                                    if (((int)(NativeSupport.raw(36850, v328))) != 0) {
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
                                        v328 = v164.intern();
                                        v166 = NewGlobalRef(v328);
                                        v328 = sub_46EF4360ED20(env, 36850, v166);
                                    }
                                    hs.f[34] = v328;
                                    if (((int)(NativeSupport.raw(36852, v327))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v327 = v168.intern();
                                        v170 = NewGlobalRef(v327);
                                        v327 = sub_46EF4360ED20(env, 36852, v170);
                                    }
                                    hs.f[35] = v327;
                                    if (((int)(NativeSupport.raw(36853, v326))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v326 = v172.intern();
                                        v174 = NewGlobalRef(v326);
                                        v326 = sub_46EF4360ED20(env, 36853, v174);
                                    }
                                    hs.f[36] = v326;
                                    if (((int)(NativeSupport.raw(36856, v325))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v325 = v176.intern();
                                        v178 = NewGlobalRef(v325);
                                        v325 = sub_46EF4360ED20(env, 36856, v178);
                                    }
                                    hs.f[37] = v325;
                                    if (((int)(NativeSupport.raw(36857, v324))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v324 = v180.intern();
                                        v182 = NewGlobalRef(v324);
                                        v324 = sub_46EF4360ED20(env, 36857, v182);
                                    }
                                    hs.f[38] = v324;
                                    if (((int)(NativeSupport.raw(36860, v323))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v184 = NativeSupport.newString(stack);
                                        v323 = v184.intern();
                                        v186 = NewGlobalRef(v323);
                                        v323 = sub_46EF4360ED20(env, 36860, v186);
                                    }
                                    hs.f[39] = v323;
                                    if (((int)(NativeSupport.raw(36862, v322))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v188 = NativeSupport.newString(stack);
                                        v322 = v188.intern();
                                        v190 = NewGlobalRef(v322);
                                        v322 = sub_46EF4360ED20(env, 36862, v190);
                                    }
                                    hs.f[40] = v322;
                                    if (((int)(NativeSupport.raw(36864, v321))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v192 = NativeSupport.newString(stack);
                                        v321 = v192.intern();
                                        v194 = NewGlobalRef(v321);
                                        v321 = sub_46EF4360ED20(env, 36864, v194);
                                    }
                                    hs.f[41] = v321;
                                    if (((int)(NativeSupport.raw(36865, v320))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v196 = NativeSupport.newString(stack);
                                        v320 = v196.intern();
                                        v198 = NewGlobalRef(v320);
                                        v320 = sub_46EF4360ED20(env, 36865, v198);
                                    }
                                    hs.f[42] = v320;
                                    if (((int)(NativeSupport.raw(36867, v319))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v319 = v200.intern();
                                        v202 = NewGlobalRef(v319);
                                        v319 = sub_46EF4360ED20(env, 36867, v202);
                                    }
                                    hs.f[43] = v319;
                                    if (((int)(NativeSupport.raw(36868, v318))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v204 = NativeSupport.newString(stack);
                                        v318 = v204.intern();
                                        v206 = NewGlobalRef(v318);
                                        v318 = sub_46EF4360ED20(env, 36868, v206);
                                    }
                                    hs.f[44] = v318;
                                    if (((int)(NativeSupport.raw(36870, v317))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v317 = v208.intern();
                                        v210 = NewGlobalRef(v317);
                                        v317 = sub_46EF4360ED20(env, 36870, v210);
                                    }
                                    hs.f[45] = v317;
                                    if (((int)(NativeSupport.raw(36872, v316))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v212 = NativeSupport.newString(stack);
                                        v316 = v212.intern();
                                        v214 = NewGlobalRef(v316);
                                        v316 = sub_46EF4360ED20(env, 36872, v214);
                                    }
                                    hs.f[46] = v316;
                                    if (((int)(NativeSupport.raw(36873, v315))) != 0) {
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
                                        v216 = NativeSupport.newString(&0x4600180009000F);
                                        v315 = v216.intern();
                                        v218 = NewGlobalRef(v315);
                                        v315 = sub_46EF4360ED20(env, 36873, v218);
                                    }
                                    hs.f[47] = v315;
                                    if (((int)(NativeSupport.raw(36875, v314))) != 0) {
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
                                        v220 = NativeSupport.newString(&0x3004200350073);
                                        v314 = v220.intern();
                                        v222 = NewGlobalRef(v314);
                                        v314 = sub_46EF4360ED20(env, 36875, v222);
                                    }
                                    hs.f[48] = v314;
                                    if (((int)(NativeSupport.raw(36876, v313))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        v313 = v224.intern();
                                        v226 = NewGlobalRef(v313);
                                        v313 = sub_46EF4360ED20(env, 36876, v226);
                                    }
                                    hs.f[49] = v313;
                                    if (((int)(NativeSupport.raw(36878, v312))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v228 = NativeSupport.newString(stack);
                                        v312 = v228.intern();
                                        v230 = NewGlobalRef(v312);
                                        v312 = sub_46EF4360ED20(env, 36878, v230);
                                    }
                                    hs.f[50] = v312;
                                    if (((int)(NativeSupport.raw(36879, v311))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v232 = NativeSupport.newString(stack);
                                        v311 = v232.intern();
                                        v234 = NewGlobalRef(v311);
                                        v311 = sub_46EF4360ED20(env, 36879, v234);
                                    }
                                    hs.f[51] = v311;
                                    if (((int)(NativeSupport.raw(36880, v310))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v236 = NativeSupport.newString(stack);
                                        v310 = v236.intern();
                                        v238 = NewGlobalRef(v310);
                                        v310 = sub_46EF4360ED20(env, 36880, v238);
                                    }
                                    hs.f[52] = v310;
                                    if (((int)(NativeSupport.raw(36882, v309))) != 0) {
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
                                        v309 = v240.intern();
                                        v242 = NewGlobalRef(v309);
                                        v309 = sub_46EF4360ED20(env, 36882, v242);
                                    }
                                    hs.f[53] = v309;
                                    if (((int)(NativeSupport.raw(36885, v308))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v244 = NativeSupport.newString(stack);
                                        v308 = v244.intern();
                                        v246 = NewGlobalRef(v308);
                                        v308 = sub_46EF4360ED20(env, 36885, v246);
                                    }
                                    hs.f[54] = v308;
                                    if (((int)(NativeSupport.raw(36887, v307))) != 0) {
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
                                        v307 = v248.intern();
                                        v250 = NewGlobalRef(v307);
                                        v307 = sub_46EF4360ED20(env, 36887, v250);
                                    }
                                    hs.f[55] = v307;
                                    if (((int)(NativeSupport.raw(36889, v306))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v252 = NativeSupport.newString(stack);
                                        v306 = v252.intern();
                                        v254 = NewGlobalRef(v306);
                                        v306 = sub_46EF4360ED20(env, 36889, v254);
                                    }
                                    hs.f[56] = v306;
                                    if (((int)(NativeSupport.raw(36890, v305))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v256 = NativeSupport.newString(stack);
                                        v305 = v256.intern();
                                        v258 = NewGlobalRef(v305);
                                        v305 = sub_46EF4360ED20(env, 36890, v258);
                                    }
                                    hs.f[57] = v305;
                                    if (((int)(NativeSupport.raw(36892, v304))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v260 = NativeSupport.newString(stack);
                                        v304 = v260.intern();
                                        v262 = NewGlobalRef(v304);
                                        v304 = sub_46EF4360ED20(env, 36892, v262);
                                    }
                                    hs.f[58] = v304;
                                    if (((int)(NativeSupport.raw(36893, v303))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v264 = NativeSupport.newString(stack);
                                        v303 = v264.intern();
                                        v266 = NewGlobalRef(v303);
                                        v303 = sub_46EF4360ED20(env, 36893, v266);
                                    }
                                    hs.f[59] = v303;
                                    if (((int)(NativeSupport.raw(36894, v302))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v268 = NativeSupport.newString(stack);
                                        v302 = v268.intern();
                                        v270 = NewGlobalRef(v302);
                                        v302 = sub_46EF4360ED20(env, 36894, v270);
                                    }
                                    hs.f[60] = v302;
                                    if (((int)(NativeSupport.raw(36895, v301))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v272 = NativeSupport.newString(stack);
                                        v301 = v272.intern();
                                        v274 = NewGlobalRef(v301);
                                        v301 = sub_46EF4360ED20(env, 36895, v274);
                                    }
                                    hs.f[61] = v301;
                                    if (((int)(NativeSupport.raw(36896, v300))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v276 = NativeSupport.newString(stack);
                                        v300 = v276.intern();
                                        v278 = NewGlobalRef(v300);
                                        v300 = sub_46EF4360ED20(env, 36896, v278);
                                    }
                                    hs.f[62] = v300;
                                    if (((int)(NativeSupport.raw(36898, v299))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v280 = NativeSupport.newString(stack);
                                        v299 = v280.intern();
                                        v282 = NewGlobalRef(v299);
                                        v299 = sub_46EF4360ED20(env, 36898, v282);
                                    }
                                    hs.f[63] = v299;
                                    if (((int)(NativeSupport.raw(36901, v298))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v284 = NativeSupport.newString(stack);
                                        v298 = v284.intern();
                                        v286 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(env, 36901, v286);
                                    }
                                    hs.f[64] = v298;
                                    if (((int)(NativeSupport.raw(36902, v297))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v288 = NativeSupport.newString(stack);
                                        v297 = v288.intern();
                                        v290 = NewGlobalRef(v297);
                                        v297 = sub_46EF4360ED20(env, 36902, v290);
                                    }
                                    hs.f[65] = v297;
                                    if (((int)(NativeSupport.raw(36904, v296))) != 0) {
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
                                        v292 = NativeSupport.newString(stack);
                                        v296 = v292.intern();
                                        v294 = NewGlobalRef(v296);
                                        v296 = sub_46EF4360ED20(env, 36904, v294);
                                    }
                                    hs.f[66] = v296;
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
                            v60 = NativeSupport.newString(stack);
                            v354 = v60.intern();
                            v62 = NewGlobalRef(v354);
                            v354 = sub_46EF4360ED20(env, 36818, v62);
                            if (hs.h != 0) {
                                // goto LABEL_45;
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

    // native EA: 0x46ef3aa857b0  ((JJ)Ljava/lang/Class;)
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

        v53 = hs.a(arg0);
        v54 = v53;
        if (hs.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hs.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hs.f[0] == 0) || (v15 = hs.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hs.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hs.class == 0) {
            // goto LABEL_41;
        }
        if (hs.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hs.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hs.class, hs.h);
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
        if (hs.class == 0) {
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
        if (hs.class == 0) {
            // goto LABEL_41;
        }
        if (hs.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hs.class, hs.f);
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

    // native EA: 0x46ef3aa85f90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3aa86410  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hs.class == 0) {
            // goto LABEL_4;
        }
        if (hs.a == 0) {
            // goto LABEL_4;
        }
        v30 = hs.a(arg0);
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
                if (hs.class == 0) {
                    // goto LABEL_4;
                }
                if (hs.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hs.b(v30);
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

    // native EA: 0x46ef3aa867f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hs.class == 0) {
            // goto LABEL_4;
        }
        if (hs.a == 0) {
            // goto LABEL_4;
        }
        v150 = hs.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hs.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hs.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hs.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hs.f[0] != 0) {
            v16 = hs.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hs.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hs.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hs.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hs.h[0] != 0) {
                        v150 = hs.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hs.h[0] != 0) {
                            v150 = hs.h[0].substring(v151);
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
                            if (hs.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hs.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hs.b(v150);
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
                            if (hs.h[0] != 0) {
                                v150 = hs.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hs.h[0] != 0) {
                                    v150 = hs.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hs.h[0] != 0) {
                                        v150 = hs.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hs.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hs.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hs.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hs.f == 0) {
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
                                                if (hs.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hs.f[(int)v151] = v124;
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
                                                        if (hs.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hs.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hs.b(v150);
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
                                            if (hs.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hs.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(36855, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 36855, v94);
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
                                                if (((int)(NativeSupport.raw(36858, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 36858, v148);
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
                                            if (hs.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hs.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hs.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hs.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hs.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hs.b(&0x7A1833D63F462);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hs.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hs.class == 0) {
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
        v108 = hs.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hs.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hs.f[0].getKey();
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

    // native EA: 0x46ef3aa887d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3aa88f50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hs.class == 0) {
            // goto LABEL_4;
        }
        if (hs.a == 0) {
            // goto LABEL_4;
        }
        v37 = hs.a(arg0);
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
                if (hs.class == 0) {
                    // goto LABEL_4;
                }
                if (hs.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hs.b(v37);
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

    // native EA: 0x46ef3aa893b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hs.class == 0) {
            // goto LABEL_4;
        }
        if (hs.a == 0) {
            // goto LABEL_4;
        }
        v315 = hs.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hs.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hs.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hs.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hs.f[0] == 0) || (v16 = hs.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hs.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hs.f[0] != 0) {
                v315 = hs.f[0].getKey();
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
        if (hs.class == 0) {
            // goto LABEL_4;
        }
        if (hs.b == 0) {
            // goto LABEL_4;
        }
        v315 = hs.b(v315);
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
                if (hs.class == 0) {
                    // goto LABEL_4;
                }
                if (hs.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hs.b(v315);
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
        if (hs.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hs.a == 0) {
                // goto LABEL_4;
            }
            v315 = hs.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(36884, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 36884, v105);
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
                v315 = hs.b(&0x7A1833D63F462);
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
                            if (hs.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hs.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hs.b(v315);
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
                        if (hs.f == 0) {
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
                        if (hs.f == 0) {
                            // goto LABEL_289;
                        }
                        hs.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(36886, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 36886, v172);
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
                        if (((int)(NativeSupport.raw(36888, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 36888, v197);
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
                        if (hs.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hs.f[0].getName();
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
                        if (hs.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hs.f[0].getName();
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
                                if (((int)(NativeSupport.raw(36891, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 36891, v223);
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
                        if (hs.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hs.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hs.b(&0x7A1833D63F462);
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
            if (hs.class == 0) {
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

    // native EA: 0x46ef3aa8c8d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 194)) > 0xE) || (, !(_bittest(&16387, (int)(v139 + 62))))) {
            if (((int)v139) != 83) {
                if (hs.class == 0) {
                    // goto LABEL_19;
                }
                if (hs.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hs.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hs.class, hs.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hs.f == 0) {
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
                v139 = NativeSupport.raw(a1, hs.class, hs.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hs.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hs.class, hs.a, arg4);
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
                                    if (v139 == 210) {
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
        if (hs.class == 0) {
            // goto LABEL_19;
        }
        if (hs.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hs.class, hs.c, arg4);
        v20 = env;
        if (hs.f == 0) {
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
        v139 = NativeSupport.raw(a1, hs.class, hs.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hs.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hs.class, hs.a, arg4);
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
                            case 208:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 194:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 83:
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
        if (((int)(NativeSupport.raw(36903, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 36903, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(36905, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 36905, v111);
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
        if (((int)(NativeSupport.raw(36906, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 36906, v114);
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

    // native EA: 0x46ef3aa8e6e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hs.a(arg0);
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

    // native EA: 0x46ef3aa8ed60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hs.class == 0) {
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
        if (hs.class == 0) {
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
        if (((int)(NativeSupport.raw(36897, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 36897, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(36899, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 36899, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(36900, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 36900, v79);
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
            super.<init>(v86, hs.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3aa8ff10  (()V)
    // lift confidence: low
    private static void _2eecf6f31f9031d32b9176e35b976297() {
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
            long v85;
            long v86;
            long v88;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            int v109;
            int v117;
            int v122;
            int v124;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            long v137;
            int v138;
            int v140;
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
            long v159;
            int v160;
            long v167;
            long v172;
            long v174;
            long v177;
            long v178;
            long v180;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            int v200;
            int v202;
            long v211;
            long v218;
            long v219;
            long v220;
            long v221;
            long v237;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v273;
            Object[] v274 = new Object[2];
            Object[] v276 = new Object[2];
            Object[] v278 = new Object[4];
            Object[] v280 = new Object[4];
            Object[] v281 = new Object[77];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v218 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v218 == 0) {
            // goto LABEL_235;
        }
        v218 = v218.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.iA == 0) {
            // goto LABEL_4;
        }
        v218 = odd.iA(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hs.class == 0) {
            // goto LABEL_4;
        }
        if (hs.a == 0) {
            // goto LABEL_4;
        }
        hs.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 67;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hs.f == 0) {
            // goto LABEL_4;
        }
        hs.f = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 67;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hs.h == 0) {
            // goto LABEL_4;
        }
        hs.h = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hs.a == 0) {
            // goto LABEL_4;
        }
        hs.a();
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
        v220.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v220);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hs.class == 0) {
            // goto LABEL_4;
        }
        if (hs.d == 0) {
            // goto LABEL_4;
        }
        hs.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hs.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hs.a ^ 0x37021CB796FE;
        if (((int)(NativeSupport.raw(36907, v244))) != 0) {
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
            v244 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v244);
            v31 = sub_46EF4360ED20(env, 36907, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(36909, v243))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v243);
            v36 = sub_46EF4360ED20(env, 36909, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(hs.a);
            v221 = (int)(((int)(v42 >>> 32)) >>> 32);
            v221 = (byte)v42;
            if ((v220.m256i_i32[6] >= v40.length) || (v220.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v220.m256i_u32[6], 1, v221);
            do {
                v220.m256i_i64[2] = v220.m256i_i64[1];
                v220.m256i_i32[6] = 1;
                v221 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v220.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v220.m256i_i64[1].length;
                if ((v220.m256i_i32[6] >= v59) || (v220.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                if (0 >= 0xFF) {
                    v273 = *v220.m256i_i8;
                    *v220.m256i_i8 = v273;
                } else {
                    v56 = 0 + 1;
                }
                v220.m256i_i32[4] = ++v46;
                v220.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = new DESKeySpec();
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v220.m256i_u64[2]) = *(v220.m256i_u64[1]);
            v220.m256i_i64[1] = v220.m256i_i64[3];
            v220.m256i_i64[2] = v220.m256i_i64[3];
            v220.m256i_i64[3] = v220.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v220.m256i_i64[0] = v220.m256i_i64[0].generateSecret(v220.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v220.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = v66;
            v220.m256i_i32[6] = 8;
            v220.m256i_i64[3] = new byte[8];
            if (v220.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v218 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v218.init(v219);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v218 = 36;
            v71 = new long[36];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(36911, v242))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v242 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v242);
                v73 = sub_46EF4360ED20(env, 36911, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(36916, v241))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v241 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v241);
                v85 = sub_46EF4360ED20(env, 36916, v88);
            }
            if (v218 != 0) {
                v218 = v218.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v219 = 0;
                v220.m256i_i64[0] = v218;
                v220.m256i_i32[2] = 0;
                if (v218 != 0) {
                    if ((v220.m256i_i32[2] < v218.length) && (v220.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v218, 0);
                        v220.m256i_i32[0] = *(v92 + v220.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v218, v92, 2);
                        v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                        v220.m256i_i64[1] = v218;
                        v220.m256i_i32[4] = 1;
                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v218, 0);
                            v220.m256i_i32[2] = *(v94 + v220.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v218, v94, 2);
                            v220.m256i_i64[2] = 2;
                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                            v220.m256i_i64[1] = v218;
                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v218, 0);
                                v220.m256i_i32[2] = *(v96 + v220.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v218, v96, 2);
                                v220.m256i_i64[2] = 3;
                                v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                v220.m256i_i64[1] = v218;
                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v218, 0);
                                    v220.m256i_i32[2] = *(v98 + v220.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v218, v98, 2);
                                    v220.m256i_i64[2] = 4;
                                    v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                    v220.m256i_i64[1] = v218;
                                    if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v218, 0);
                                        v220.m256i_i32[2] = *(v100 + v220.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v218, v100, 2);
                                        v220.m256i_i64[2] = 5;
                                        v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                        v220.m256i_i64[1] = v218;
                                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v218, 0);
                                            v220.m256i_i32[2] = *(v102 + v220.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v218, v102, 2);
                                            v220.m256i_i64[2] = 6;
                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                            v220.m256i_i64[1] = v218;
                                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v218, 0);
                                                v220.m256i_i32[2] = *(v104 + v220.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v218, v104, 2);
                                                v220.m256i_i64[2] = 7;
                                                v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                v220.m256i_i64[1] = v218;
                                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v218, 0);
                                                    v220.m256i_i32[2] = *(v106 + v220.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v218, v106, 2);
                                                    v220.m256i_i64[0] = v220.m256i_u8[8];
                                                    v220.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                    v220.m256i_i64[0] = v220.m256i_i64[2];
                                                    v220.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v220.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v237 = v218;
                                                            v220.m256i_i64[2] = v108;
                                                            v220.m256i_i32[6] = 0;
                                                            v221 = (int)(SHIBYTE(v220.m256i_i64[1]));
                                                            v122 = jni_558(env);
                                                            if (v220.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v220.m256i_u32[6], 1, v221, String.class);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v221 = (int)(SBYTE6(v220.m256i_i64[1]));
                                                            v124 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 2;
                                                            v221 = (int)(SBYTE5(v220.m256i_i64[1]));
                                                            v126 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 3;
                                                            v128 = (int)(v220.m256i_i64[1] >>> 32);
                                                            v128 = SBYTE4(v220.m256i_i64[1]);
                                                            v129 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v128);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 4;
                                                            v131 = v220.m256i_i64[1] >> 24;
                                                            v131 = SBYTE3(v220.m256i_i64[1]);
                                                            v132 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v131);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 5;
                                                            v134 = v220.m256i_i64[1] >> 16;
                                                            v134 = SBYTE2(v220.m256i_i64[1]);
                                                            v135 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v134);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 6;
                                                            v137 = v220.m256i_i64[1] >> 8;
                                                            v137 = SBYTE1(v220.m256i_i64[1]);
                                                            v138 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v138) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v137);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 7;
                                                            v221 = (int)(((int)(v220.m256i_i64[1] >>> 32)) >>> 32);
                                                            v221 = (byte)v220.m256i_i64[1];
                                                            v140 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v140) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v220.m256i_i64[1] = v220.m256i_i64[1].doFinal(v220.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v220.m256i_i32[4] = 0;
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v144 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[4] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[2] = *(v145 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v145, 2);
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u32[2]) << 56;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v146 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v147 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v147, 2);
                                                            v220.m256i_i64[3] = 2;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 48;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v148 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v149 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v149, 2);
                                                            v220.m256i_i64[3] = 3;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 40;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v150 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v151 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v151, 2);
                                                            v220.m256i_i64[3] = 4;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 32;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v152 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v153 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v153, 2);
                                                            v220.m256i_i64[3] = 5;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i32[4] << 24);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v154 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v155 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v155, 2);
                                                            v220.m256i_i64[3] = 6;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16] << 16;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v156 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v156) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v157 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v157, 2);
                                                            v220.m256i_i64[3] = 7;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i16[8] << 8);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v158 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v158) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v159 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v159 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v159, 2);
                                                            v220.m256i_i64[3] = 255;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16];
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v160 = v56 + 1;
                                                            }
                                                            if (v220.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v219) >= v71.length) || (((int)v219) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v219, 1, v220.m256i_i64[0], Cipher.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 < ((int)v237)) {
                                                                    if (v160 == 255) {
                                                                    } else {
                                                                        v200 = v160 + 1;
                                                                    }
                                                                    v219 = 8;
                                                                    v202 = 8 + 8;
                                                                    v220.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(36917, v240))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v172 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = v172.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v174 = NewGlobalRef(v240);
                                                                    v167 = sub_46EF4360ED20(env, 36917, v174);
                                                                }
                                                                v218 = sub_46EF4360F510(env, v167);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v218 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v167) >= v218.length) || (((int)v167) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v167, 1, v220.m256i_i64[0], String.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 >= ((int)v237)) {
                                                                    hs.b = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        hs.c = v211;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v160 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v160;
                                                            }
                                                            // label LABEL_187:
                                                            v219 = 8;
                                                            v117 = 8 + 8;
                                                            v220.m256i_i32[0] = v117;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v167 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v167.substring(v219);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(36919, v239))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v178 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v239 = v178.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v180 = NewGlobalRef(v239);
                                                                v177 = sub_46EF4360ED20(env, 36919, v180);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v218.getBytes(v177);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v219 = v109;
                                                            v220.m256i_i64[0] = v218;
                                                            v220.m256i_i32[2] = 0;
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v220.m256i_i32[2] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[0] = *(v183 + v220.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v218, v183, 2);
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i32[4] = 1;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v185 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v185, 2);
                                                            v220.m256i_i64[2] = 2;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v187 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v187, 2);
                                                            v220.m256i_i64[2] = 3;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v189 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v189, 2);
                                                            v220.m256i_i64[2] = 4;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v191 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v191, 2);
                                                            v220.m256i_i64[2] = 5;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v193 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v193, 2);
                                                            v220.m256i_i64[2] = 6;
                                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v195 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v195, 2);
                                                            v220.m256i_i64[2] = 7;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                            v220.m256i_i64[1] = v218;
                                                            if ((v220.m256i_i32[4] >= v218.length) || (v220.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v197 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v197, 2);
                                                            *v220.m256i_i8 = v220.m256i_u8[8] | ((int)v220.m256i_u64[0]);
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            v220.m256i_i32[2] = 8;
                                                            v220.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v220.m256i_i64[1] == 0) {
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
