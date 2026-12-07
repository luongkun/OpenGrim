package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/x7  (readable: AutoGApple)
// module: Auto GApple
public class x7 extends xC {

    private bN V; // La/bN;
    private bZ s; // La/bZ;
    private ri L; // La/ri;
    private ri d; // La/ri;
    private bN q; // La/bN;
    private ri F; // La/ri;
    private AQ J; // La/AQ;
    private AQ D; // La/AQ;
    private bN u; // La/bN;
    private boolean w; // Z
    private boolean g; // Z
    private int v; // I
    private CNH Z; // La/CNH;
    private boolean I; // Z
    private int X; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public x7() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef426763c0  (()V)
    // lift confidence: low
    public void W() {
            long v8;
            long v13;
            long v17;
            long v21;
            long v25;
            long v32;
            long v38;
            long v41;
            long v46;
            long v47;
            long v51;
            long v55;
            long v57;
            long v60;
            long v65;
            long v75;
            long v82;
            long v84;
            long v90;
            long v93;
            long v95;
            long v102;
            long v108;
            long v114;
            long v116;
            long v122;
            long v128;
            long v129;
            long v131;
            long v132;

        v8 = x7.a ^ 0x31D646655F62;
        if (self == 0) {
            // goto LABEL_61;
        }
        super.W();
        if (((int)(NativeSupport.raw(6555, v128))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v132 = v55.findStatic();
            v75 = new Class[2];
            v75[0] = Integer.TYPE;
            v75[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v55;
            v84[1] = "k";
            v84[2] = v82;
            v128 = InternalUtil.invokeMethodHandle();
            v128 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(a1, 6555, v90);
        }
        v13 = new Object[2];
        v17 = Integer.valueOf();
        v13[0] = v17;
        v21 = Long.valueOf();
        v13[1] = v21;
        v25 = InternalUtil.invokeSpread();
        self.g = LOBYTE(v25.intValue());
        v32 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        self.t(v8);
        return;
        v38 = Long.valueOf(x7.a ^ 0x80FE9D0801);
        // [invalid target] x7.a ^ 0x80FE9D0801[0] = /*value unresolved*/ null;
        self.F(x7.a ^ 0x80FE9D0801);
        if (((int)(NativeSupport.raw(6556, v128))) == 0) {
            v93 = Object.lookup();
            return;
            v95 = new Class[3];
            v95[0] = MethodHandles.Lookup.class;
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v102 = MethodType.methodType();
            v131 = v93.findStatic();
            return;
            v108 = new Class[2];
            v108[0] = Long.TYPE;
            v108[1] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v93;
            v116[1] = "\u00e7";
            v116[2] = v114;
            v128 = InternalUtil.invokeMethodHandle();
            v128 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(a1, 6556, v122);
        }
        v41 = new Object[2];
        v46 = Long.valueOf();
        v41[0] = v46;
        v47 = Long.valueOf();
        v41[1] = v47;
        v51 = InternalUtil.invokeSpread();
        if (v51 != 0) {
            v129 = v51.q(self);
            return;
        }
        // goto LABEL_61;
        return;
        // label LABEL_61:
    }

    // native EA: 0x46ef42677e60  ((La/Y5;)V)
    // lift confidence: low
    public void M(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, IsInstanceOf, ExceptionCheck, ExceptionOccurred, ExceptionClear, IsInstanceOf, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck
        return;
    }

    // native EA: 0x46ef4268b6a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void u(Object[] arg0) {
            byte v7;
            byte v14;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v37;
            long v43;
            long v44;
            long v46;
            long v48;
            long v52;
            long v60;
            long v62;
            long v69;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v97;
            long v98;
            long v100;
            long v101;
            long v103;
            long v105;
            long v110;
            long v111;
            long v115;
            long v118;
            long v120;
            long v127;
            long v132;
            long v141;
            long v143;
            long v149;
            long v153;
            long v154;
            long v161;
            long v163;
            long v167;
            long v173;
            long v176;
            long v178;
            long v184;
            long v187;
            long v188;
            long v194;
            long v195;
            long v199;
            long v202;
            long v203;
            long v207;
            long v208;
            long v215;
            long v217;
            long v221;
            long v225;
            long v227;
            long v230;
            long v232;
            long v238;
            long v240;
            long v241;
            long v243;
            long v245;
            long v246;
            long v252;
            long v253;
            long v257;
            long v259;
            long v260;
            long v261;
            long v263;
            long v264;
            long v267;
            long v271;
            long v273;
            long v279;
            long v280;
            long v285;
            long v287;
            long v290;
            long v292;
            long v298;
            long v301;
            long v303;
            long v304;
            long v311;
            long v313;
            long v319;
            long v322;
            long v327;
            long v329;
            long v331;
            long v337;
            long v339;
            long v343;
            long v347;
            long v351;
            long v355;
            long v357;
            long v360;
            long v362;
            long v369;
            long v374;
            long v383;
            long v385;
            long v393;
            long v396;
            long v399;
            long v401;
            long v402;
            long v408;
            long v410;
            long v417;
            long v423;
            long v426;
            long v428;
            long v434;
            long v436;
            long v442;
            long v443;
            long v447;
            long v449;
            long v452;
            long v454;
            long v461;
            long v466;
            long v475;
            long v477;
            long v483;
            long v485;
            long v490;
            long v491;
            long v495;
            long v498;
            long v501;
            byte v503;
            long v507;
            long v509;
            long v510;
            long v513;
            long v517;
            long v519;
            long v525;
            long v526;
            long v531;
            long v533;
            long v536;
            long v538;
            long v544;
            long v558;
            int v560;
            long v562;
            long v565;
            long v567;
            long v574;
            long v579;
            long v588;
            long v590;
            long v596;
            long v598;
            long v603;
            long v604;
            long v608;
            long v609;
            long v611;
            long v617;
            long v618;
            long v622;
            long v624;
            long v627;
            long v628;
            long v630;
            long v632;
            long v639;
            long v644;
            long v652;
            long v654;
            long v660;
            long v662;
            long v667;
            long v668;
            long v672;
            long v674;
            long v676;
            long v683;
            long v688;
            long v697;
            long v699;
            long v703;
            long v705;
            long v710;
            long v711;
            long v715;
            long v717;
            long v719;
            long v726;
            long v731;
            long v740;
            long v742;
            long v746;
            long v748;
            long v753;
            long v754;
            long v758;
            long v760;
            long v762;
            long v769;
            long v777;
            long v786;
            long v788;
            long v792;
            long v794;
            long v799;
            long v800;
            long v804;
            long v809;
            long v811;
            long v818;
            long v826;
            long v835;
            long v837;
            long v843;
            long v845;
            long v850;
            long v851;
            long v855;
            long v860;
            long v862;
            long v869;
            long v874;
            long v883;
            long v885;
            long v891;
            long v893;
            long v898;
            long v899;
            long v903;
            long v907;
            long v912;
            long v914;
            long v915;
            long v918;
            long v922;
            long v924;
            long v930;
            long v931;
            long v936;
            long v938;
            long v941;
            long v943;
            long v949;
            byte v950;
            long v951;
            long v954;
            long v956;
            long v957;
            long v960;
            long v964;
            long v966;
            long v972;
            long v973;
            long v978;
            long v980;
            long v983;
            long v985;
            long v991;
            long v992;
            long v994;
            long v1000;
            long v1001;
            long v1005;
            long v1006;
            long v1009;
            long v1011;
            long v1018;
            long v1023;
            long v1032;
            long v1034;
            long v1040;
            long v1042;
            long v1047;
            long v1048;
            long v1052;
            long v1053;
            long v1055;
            long v1056;
            long v1062;
            long v1063;
            long v1067;
            long v1069;
            long v1076;
            long v1077;
            long v1078;
            long v1082;
            long v1092;
            long v1094;
            long v1103;
            long v1104;
            long v1105;
            long v1106;
            long v1109;
            long v1110;

        v1105.m256i_i64[0] = arg0;
        v1105.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 0) {
            // goto LABEL_54;
        }
        v1105.m256i_i64[0] = arg0[0];
        v7 = arg0[0] instanceof Boolean;
        if (v7 == 0) {
            // label LABEL_54:
            return;
        }
        if (v1105.m256i_i64[0] == 0) {
            // goto LABEL_107;
        }
        v1105.m256i_i32[0] = (int)(v1105.m256i_i64[0].booleanValue());
        v1105.m256i_i64[0] = arg0;
        v1105.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_107;
        }
        if ((v1105.m256i_i32[2] >= arg0.length) || (v1105.m256i_i32[2] < 0)) {
            // goto LABEL_108;
        }
        v1105.m256i_i64[0] = arg0[length];
        v14 = v1105.m256i_i64[0] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_108;
        }
        if (v1105.m256i_i64[0] == 0) {
            // label LABEL_107:
            // label LABEL_108:
            return;
        }
        v1105.m256i_i64[0] = v1105.m256i_i64[0].longValue();
        v21 = x7.a ^ v1105.m256i_i64[0];
        v1105.m256i_i64[1] = 0x4CCE1E136690;
        v1105.m256i_i64[0] = v21;
        if (((int)(NativeSupport.raw(6557, v1103))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v69 = MethodType.methodType();
            v60.findStatic();
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v60;
            v88[1] = "\u00e7";
            v88[2] = v86;
            v1103 = InternalUtil.invokeMethodHandle();
            v1103 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v1103);
            v1103 = sub_46EF4360ED20(a1, 6557, v94);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v1104 = v33.intValue();
        v1110 = v1104;
        v1105.m256i_i64[0] = v21;
        if (((int)(NativeSupport.raw(6558, v1103))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_88;
            }
            if (lookup == 0) {
                // goto LABEL_88;
            }
            v96 = Object.lookup();
            // goto LABEL_88;
            v153 = env;
            if (Class.class == 0) {
                // goto LABEL_163;
            }
            v154 = NativeSupport.raw(a1, 3, Class.class, 0);
            v153 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
            v153 = env;
            if (String.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v154, 1, String.class);
            v153 = env;
            if (MethodType.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v154, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_88;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            // goto LABEL_88;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_88;
            }
            v163 = env;
            if (self.findStatic == 0) {
                v97 = NativeSupport.raw(a1);
                // goto LABEL_89;
            }
            v1076 = NativeSupport.raw(a1, aBxes);
            v1109 = v96.findStatic();
            // goto LABEL_88;
            v153 = env;
            if (Class.class == 0) {
                // goto LABEL_163;
            }
            v167 = NativeSupport.raw(a1, 2, Class.class, 0, v1076, v161, MethodHandles.Lookup.class, v1103);
            if (Long.class == 0) {
                // goto LABEL_88;
            }
            v52 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_187;
            }
            v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v167[0] = v173;
            v167[1] = Long.TYPE;
            // label LABEL_88:
            v97 = NativeSupport.exceptionOccurred();
            // label LABEL_89:
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_1059;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                // goto LABEL_1060;
            }
            // goto LABEL_96;
            v153 = env;
            if (Object.class == 0) {
                // label LABEL_163:
                v97 = NativeSupport.raw(a1);
                // goto LABEL_89;
            }
            v178 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
            v178[0] = v96;
            v178[1] = "\u00e7";
            v178[2] = v176;
            if (InternalUtil.class == 0) {
                // goto LABEL_88;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_88;
            }
            v1103 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_88;
            }
            v1103 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            v184 = NewGlobalRef(v1103);
            v1103 = sub_46EF4360ED20(a1, 6558, v184);
        }
        v36 = env;
        if (Object.class == 0) {
            v101 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v37 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_92;
        }
        if (Long.class == 0) {
            // goto LABEL_92;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_92;
        }
        v43 = Long.valueOf();
        v37[0] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v44 = Long.valueOf();
        v37[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        // label LABEL_92:
        v101 = NativeSupport.exceptionOccurred();
        // label LABEL_94:
        v103 = env;
        if (Pl.class == 0) {
            // goto LABEL_373;
        }
        if ((NativeSupport.raw(a1, v101, Pl.class)) == 0) {
            // goto LABEL_1060;
        }
        // label LABEL_96:
        v1105.m256i_i64[0] = 0x3D951E7742FEA75C;
        v1105.m256i_i64[1] = v21;
        if (((int)(NativeSupport.raw(6561, v1103))) == 0) {
            v118 = Object.lookup();
            return;
            v120 = new Class[3];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v127 = MethodType.methodType();
            return;
            v118.findStatic();
            return;
            v132 = new Class[3];
            v132[0] = Object.class;
            v132[1] = Long.TYPE;
            v132[2] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v118;
            v143[1] = "\u00e7";
            v143[2] = v141;
            v1103 = InternalUtil.invokeMethodHandle();
            v1103 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v1103);
            // goto LABEL_372;
        }
        // label LABEL_97:
        v105 = new Object[3];
        v105[0] = v101;
        v110 = Long.valueOf();
        v105[1] = v110;
        v111 = Long.valueOf();
        v105[2] = v111;
        v115 = InternalUtil.invokeSpread();
        if (v115 == 0) {
            // goto LABEL_107;
        }
        // label LABEL_1021:
        Throw();
        return;
        v48 = v46.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v1105.m256i_i64[0] = self;
        v1105.m256i_i32[2] = v1105.m256i_i32[0];
        if (v1105.m256i_i32[0] != 0) {
            v52 = env;
            v1105.m256i_i64[1] = NativeSupport.raw(a1, Lf.class, Lf.T);
            // goto LABEL_168;
            // goto LABEL_88;
            // label LABEL_187:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_89;
            // goto LABEL_88;
        }
        v1105.m256i_i64[1] = Lf.A;
        // label LABEL_168:
        v1105.m256i_i64[2] = 0x3D8E2EBC06EF743F;
        v1105.m256i_i64[3] = v21;
        if (((int)(NativeSupport.raw(6562, v1103))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_191;
            }
            if (lookup == 0) {
                // goto LABEL_191;
            }
            v202 = Object.lookup();
            // goto LABEL_191;
            v207 = env;
            if (Class.class == 0) {
                // goto LABEL_222;
            }
            v208 = NativeSupport.raw(a1, 3, Class.class, 0);
            v207 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
            v207 = env;
            if (String.class == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, v208, 1, String.class);
            v207 = env;
            if (MethodType.class == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, v208, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_191;
            }
            v215 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_191;
            }
            // goto LABEL_191;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_191;
            }
            v217 = env;
            if (self.findStatic == 0) {
                v203 = NativeSupport.raw(a1);
                // goto LABEL_192;
            }
            v1077 = NativeSupport.raw(a1, aBxes);
            v1109 = v202.findStatic();
            // goto LABEL_191;
            v207 = env;
            if (Class.class == 0) {
                // goto LABEL_222;
            }
            v221 = NativeSupport.raw(a1, 2, Class.class, 0, v1077, v215, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_191;
            }
            v225 = env;
            if (Long.TYPE == 0) {
                v203 = NativeSupport.raw(a1);
                // goto LABEL_192;
            }
            v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v221[0] = v227;
            v221[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_191;
            }
            v230 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_191;
            }
            v207 = env;
            if (Object.class == 0) {
                // label LABEL_222:
                v203 = NativeSupport.raw(a1);
                // goto LABEL_192;
            }
            v232 = NativeSupport.raw(a1, 3, Object.class, 0, v221);
            v232[0] = v202;
            v232[1] = aWd;
            v232[2] = v230;
            // label LABEL_191:
            v203 = NativeSupport.exceptionOccurred();
            // label LABEL_192:
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_1059;
            }
            if ((NativeSupport.raw(a1, v203, Pl.class)) == 0) {
                // goto LABEL_1060;
            }
            // goto LABEL_228;
            v238 = NewGlobalRef(v1103);
            v1103 = sub_46EF4360ED20(a1, 6562, v238);
        }
        v187 = env;
        if (Object.class == 0) {
            v98 = NativeSupport.raw(a1);
            v103 = env;
            if (Pl.class == 0) {
                // goto LABEL_373;
            }
            if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                // goto LABEL_1060;
            }
            // goto LABEL_228;
        }
        v188 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_225;
        }
        v194 = Long.valueOf();
        v188[0] = v194;
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
        }
        v195 = Long.valueOf();
        v188[1] = v195;
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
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
        v199 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
        }
        v1105.m256i_i64[2] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
        }
        if (t6.class == 0) {
            // goto LABEL_225;
        }
        if (self.C == 0) {
            // goto LABEL_225;
        }
        if (v48 == 0) {
            v240 = env;
            if (NullPointerException.class == 0) {
                v241 = NativeSupport.raw(a1);
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_225:
            v241 = NativeSupport.exceptionOccurred();
            // label LABEL_226:
            v243 = env;
            if (Pl.class == 0) {
                // goto LABEL_276;
            }
            if ((NativeSupport.raw(a1, v241, Pl.class)) == 0) {
                // goto LABEL_1060;
            }
            // label LABEL_228:
            v1105.m256i_i64[0] = 0x3D951E7742FEA75C;
            v1105.m256i_i64[1] = v21;
            if (((int)(NativeSupport.raw(6564, v1103))) != 0) {
                // goto LABEL_229;
            }
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            if (lookup == 0) {
                // goto LABEL_339;
            }
            v259 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            // goto LABEL_339;
            v263 = env;
            if (Class.class == 0) {
                // goto LABEL_272;
            }
            v264 = NativeSupport.raw(a1, 3, Class.class, 0);
            v263 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v264, 0, MethodHandles.Lookup.class);
            v263 = env;
            NativeSupport.raw(a1, v264, 2, v267);
            if (methodType == 0) {
                // goto LABEL_245;
            }
            v271 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            // goto LABEL_245;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_245;
            }
            v273 = env;
            v1078 = NativeSupport.raw(a1, aBxes);
            v259.findStatic();
            if (Pl.class == 0) {
                v98 = NativeSupport.exceptionOccurred();
                // goto LABEL_1060;
            }
            v279 = env;
            v280 = NativeSupport.raw(a1, 3, Class.class, 0, v1078, v271, MethodHandles.Lookup.class);
            v279 = env;
            NativeSupport.raw(a1, v280, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_271;
            }
            v285 = env;
            if (Long.TYPE == 0) {
                v298 = NativeSupport.raw(a1);
                // goto LABEL_378;
            }
            v287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v280[1] = v287;
            v280[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_271;
            }
            v290 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            v279 = env;
            v292 = NativeSupport.raw(a1, 3, Object.class, 0, v280);
            v292[0] = v259;
            v292[1] = "\u00e7";
            v292[2] = v290;
            v1103 = InternalUtil.invokeMethodHandle();
            v1103 = InternalUtil.spreadOf();
            v393 = NewGlobalRef(v1103);
            v1103 = sub_46EF4360ED20(a1, 6564, v393);
            // label LABEL_229:
            v245 = env;
            if (Object.class == 0) {
                v261 = NativeSupport.raw(a1);
                // goto LABEL_340;
            }
            v246 = NativeSupport.raw(a1, 3, Object.class, 0);
            v246[0] = v241;
            v252 = Long.valueOf();
            v246[1] = v252;
            v253 = Long.valueOf();
            v246[2] = v253;
            v257 = InternalUtil.invokeSpread();
            if (v257 != 0) {
                Throw();
            } else {
                v357 = env;
                if (NullPointerException.class == 0) {
                    v261 = NativeSupport.raw(a1);
                    // label LABEL_340:
                    v103 = env;
                    if ((NativeSupport.raw(a1, v261, Pl.class)) == 0) {
                        // goto LABEL_1060;
                    }
                    // label LABEL_342:
                    // goto LABEL_343;
                    // label LABEL_373:
                    NativeSupport.raw(a1);
                    // goto LABEL_1060;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_339:
            v261 = NativeSupport.exceptionOccurred();
            // goto LABEL_340;
            // label LABEL_271:
            v298 = NativeSupport.exceptionOccurred();
            // label LABEL_378:
            if ((v298 instanceof Pl) == 0) {
                // goto LABEL_437;
            }
            // label LABEL_343:
            v1105.m256i_i64[0] = 0x3D951E7742FEA75C;
            v1105.m256i_i64[1] = v21;
            if (((int)(NativeSupport.raw(6568, v1103))) == 0) {
                v360 = Object.lookup();
                return;
                v362 = new Class[3];
                v362[0] = MethodHandles.Lookup.class;
                v362[1] = String.class;
                v362[2] = MethodType.class;
                v369 = MethodType.methodType();
                return;
                v360.findStatic();
                return;
                v374 = new Class[3];
                v374[0] = Object.class;
                v374[1] = Long.TYPE;
                v374[2] = Long.TYPE;
                v383 = MethodType.methodType();
                v385 = new Object[3];
                v385[0] = v360;
                v385[1] = "\u00e7";
                v385[2] = v383;
                v1103 = InternalUtil.invokeMethodHandle();
                v1103 = InternalUtil.spreadOf();
                v149 = NewGlobalRef(v1103);
                // label LABEL_372:
                v1103 = sub_46EF4360ED20(a1, 6568, v149);
                // goto LABEL_97;
            }
            // goto LABEL_97;
            v298 = NativeSupport.raw(a1);
            // goto LABEL_378;
            // label LABEL_245:
            v260 = NativeSupport.exceptionOccurred();
            // goto LABEL_273;
            v260 = NativeSupport.raw(a1);
            // label LABEL_273:
            v243 = env;
            if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                // goto LABEL_1060;
            }
            // goto LABEL_342;
            // label LABEL_276:
            NativeSupport.raw(a1);
            // goto LABEL_1060;
        }
        v1104 = v298.C(v1105);
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
        }
        if (((int)v1110) == 0) {
            if (((int)v1104) == 0) {
                // label LABEL_385:
                v1105.m256i_i64[0] = 0;
                v1105.m256i_i64[1] = v21;
                if (v21 <= 0) {
                    // label LABEL_486:
                    v1105.m256i_i32[0] = 0;
                    // goto LABEL_489;
                    v498 = env;
                    if (NullPointerException.class == 0) {
                        v98 = NativeSupport.raw(a1);
                        v501 = env;
                        if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                            if ((v98 instanceof Pl) == 0) {
                                // goto LABEL_1060;
                            }
                            // label LABEL_894:
                            // label LABEL_569:
                            v1105.m256i_i64[0] = 0x3D951E7742FEA75C;
                            v1105.m256i_i64[1] = v21;
                            if (((int)(NativeSupport.raw(6575, v1103))) == 0) {
                                v565 = Object.lookup();
                                return;
                                v567 = new Class[3];
                                v567[0] = MethodHandles.Lookup.class;
                                v567[1] = String.class;
                                v567[2] = MethodType.class;
                                v574 = MethodType.methodType();
                                return;
                                v565.findStatic();
                                return;
                                v579 = new Class[3];
                                v579[0] = Object.class;
                                v579[1] = Long.TYPE;
                                v579[2] = Long.TYPE;
                                v588 = MethodType.methodType();
                                v590 = new Object[3];
                                v590[0] = v565;
                                v590[1] = "\u00e7";
                                v590[2] = v588;
                                v1103 = InternalUtil.invokeMethodHandle();
                                v1103 = InternalUtil.spreadOf();
                                v596 = NewGlobalRef(v1103);
                                v1103 = sub_46EF4360ED20(a1, 6575, v596);
                            }
                            v598 = new Object[3];
                            v598[0] = v98;
                            v603 = Long.valueOf();
                            v598[1] = v603;
                            v604 = Long.valueOf();
                            v598[2] = v604;
                            v608 = InternalUtil.invokeSpread();
                            if (v608 == 0) {
                                // goto LABEL_1042;
                            }
                            // goto LABEL_1021;
                        }
                        // goto LABEL_497;
                        // label LABEL_889:
                        NativeSupport.raw(a1);
                        // label LABEL_962:
                        // goto LABEL_1060;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_489:
                    v1104 = v608.v;
                    if (((int)v1104) != (-1)) {
                        return;
                    }
                    // goto LABEL_528;
                    v98 = NativeSupport.exceptionOccurred();
                    v501 = env;
                    if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                        v503 = v98 instanceof Pl;
                        // label LABEL_893:
                        if (v503 == 0) {
                            // goto LABEL_1060;
                        }
                        // goto LABEL_894;
                    }
                    // label LABEL_497:
                    v1105.m256i_i64[0] = 0x3D951E7742FEA75C;
                    v1105.m256i_i64[1] = v21;
                    if (((int)(NativeSupport.raw(6573, v1103))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_885;
                        }
                        if (lookup == 0) {
                            // goto LABEL_885;
                        }
                        v507 = Object.lookup();
                        // goto LABEL_885;
                        v509 = env;
                        if (Class.class == 0) {
                            // goto LABEL_623;
                        }
                        v510 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v509 = env;
                        // label LABEL_623:
                        v562 = NativeSupport.raw(a1);
                        // goto LABEL_891;
                        NativeSupport.raw(a1, v510, 2, v513);
                        if (methodType == 0) {
                            // goto LABEL_885;
                        }
                        v517 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_885;
                        }
                        // goto LABEL_885;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_885;
                        }
                        v519 = env;
                        if (self.findStatic == 0) {
                            v562 = NativeSupport.raw(a1);
                            // label LABEL_891:
                            v100 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1059;
                            }
                            v503 = NativeSupport.raw(a1, v562, Pl.class);
                            // goto LABEL_893;
                        }
                        v1082 = NativeSupport.raw(a1, aBxes);
                        v507.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_885:
                            v562 = NativeSupport.exceptionOccurred();
                            // goto LABEL_891;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_961;
                        }
                        v525 = env;
                        if (Class.class == 0) {
                            // goto LABEL_526;
                        }
                        v526 = NativeSupport.raw(a1, 3, Class.class, 0, v1082, v517, MethodHandles.Lookup.class);
                        v525 = env;
                        if (Object.class == 0) {
                            // goto LABEL_526;
                        }
                        NativeSupport.raw(a1, v526, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_525;
                        }
                        v531 = env;
                        if (Long.TYPE == 0) {
                            v544 = NativeSupport.raw(a1);
                            // goto LABEL_567;
                        }
                        v533 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v526[1] = v533;
                        v526[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_525;
                        }
                        v536 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_525;
                        }
                        v525 = env;
                        if (Object.class == 0) {
                            // label LABEL_526:
                            v544 = NativeSupport.raw(a1);
                            // goto LABEL_567;
                        }
                        v538 = NativeSupport.raw(a1, 3, Object.class, 0, v526);
                        v538[0] = v507;
                        v538[1] = "\u00e7";
                        v538[2] = v536;
                        // label LABEL_525:
                        v544 = NativeSupport.exceptionOccurred();
                        // label LABEL_567:
                        if ((v544 instanceof Pl) == 0) {
                            // goto LABEL_437;
                        }
                        // goto LABEL_569;
                        v609 = NewGlobalRef(v1103);
                        v1103 = sub_46EF4360ED20(a1, 6573, v609);
                    }
                    v509 = env;
                    v611 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v611[0] = v544;
                    v617 = Long.valueOf();
                    v611[1] = v617;
                    v618 = Long.valueOf();
                    v611[2] = v618;
                    v622 = InternalUtil.invokeSpread();
                    if (v622 != 0) {
                        Throw();
                    } else {
                        v907 = env;
                        if (NullPointerException.class == 0) {
                            v562 = NativeSupport.raw(a1);
                            // goto LABEL_891;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_885;
                    // goto LABEL_623;
                    // goto LABEL_889;
                }
                v1105.m256i_i32[0] = 0;
                // goto LABEL_389;
                v396 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_389:
                if (x7.class == 0) {
                    // goto LABEL_435;
                }
                if (self.L == 0) {
                    // goto LABEL_435;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                v1105.m256i_i64[0] = 0x3D969A7BAC8A4792;
                v1105.m256i_i64[1] = v21;
                if (((int)(NativeSupport.raw(6570, v1103))) != 0) {
                    // goto LABEL_422;
                }
                if (Object.class == 0) {
                    // goto LABEL_435;
                }
                if (lookup == 0) {
                    // goto LABEL_435;
                }
                v399 = Object.lookup();
                // goto LABEL_435;
                v401 = env;
                if (Class.class == 0) {
                    // goto LABEL_440;
                }
                v402 = NativeSupport.raw(a1, 3, Class.class, 0);
                v401 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
                v401 = env;
                if (String.class == 0) {
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, v402, 1, String.class);
                v401 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, v402, 2, MethodType.class);
                v408 = MethodType.methodType();
                v410 = env;
                if (self.findStatic == 0) {
                    v449 = NativeSupport.raw(a1);
                    // goto LABEL_441;
                }
                NativeSupport.raw(a1, aBxes);
                v1109 = v399.findStatic();
                v396 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v401 = env;
                if (Class.class == 0) {
                    // goto LABEL_440;
                }
                v417 = NativeSupport.raw(a1, 3, Class.class, 0);
                v401 = env;
                if (Object.class == 0) {
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, v417, 0, Object.class);
                v396 = env;
                v423 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v417[1] = v423;
                v417[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_435;
                }
                v426 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                v401 = env;
                if (Object.class == 0) {
                    // goto LABEL_440;
                }
                v428 = NativeSupport.raw(a1, 3, Object.class, 0, v417, v408);
                v428[0] = v399;
                v428[1] = "\u00cb";
                v428[2] = v426;
                if (InternalUtil.class == 0) {
                    // goto LABEL_435;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_435;
                }
                v1103 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_435;
                }
                v1103 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                v434 = NewGlobalRef(v1103);
                v1103 = sub_46EF4360ED20(a1, 6570, v434);
                // label LABEL_422:
                v401 = env;
                v436 = NativeSupport.raw(a1, 3, Object.class, 0);
                v436[0] = v622.L;
                if (Long.class == 0) {
                    // goto LABEL_435;
                }
                if (Long.class == 0) {
                    // goto LABEL_435;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_435;
                }
                v442 = Long.valueOf();
                v436[1] = v442;
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                v443 = Long.valueOf();
                v436[2] = v443;
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_435;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_435;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_435;
                }
                v447 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_435;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_435;
                }
                v1104 = (int)(v447.booleanValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                if (((int)v1104) == 0) {
                    return;
                }
                // goto LABEL_486;
                // label LABEL_440:
                v449 = NativeSupport.raw(a1);
                // goto LABEL_441;
                // label LABEL_439:
                v449 = NativeSupport.raw(a1);
                // goto LABEL_441;
                // label LABEL_435:
                v449 = NativeSupport.exceptionOccurred();
                // label LABEL_441:
                v100 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1059;
                }
                if ((NativeSupport.raw(a1, v449, Pl.class)) == 0) {
                    // goto LABEL_1060;
                }
                v1105.m256i_i64[0] = 0x3D951E7742FEA75C;
                v1105.m256i_i64[1] = v21;
                if (((int)(NativeSupport.raw(6572, v1103))) == 0) {
                    v452 = Object.lookup();
                    return;
                    v454 = new Class[3];
                    v454[0] = MethodHandles.Lookup.class;
                    v454[1] = String.class;
                    v454[2] = MethodType.class;
                    v461 = MethodType.methodType();
                    return;
                    v452.findStatic();
                    return;
                    v466 = new Class[3];
                    v466[0] = Object.class;
                    v466[1] = Long.TYPE;
                    v466[2] = Long.TYPE;
                    v475 = MethodType.methodType();
                    v477 = new Object[3];
                    v477[0] = v452;
                    v477[1] = "\u00e7";
                    v477[2] = v475;
                    v1103 = InternalUtil.invokeMethodHandle();
                    v1103 = InternalUtil.spreadOf();
                    v483 = NewGlobalRef(v1103);
                    v1103 = sub_46EF4360ED20(a1, 6572, v483);
                }
                v485 = new Object[3];
                v485[0] = v449;
                v490 = Long.valueOf();
                v485[1] = v490;
                v491 = Long.valueOf();
                v485[2] = v491;
                v495 = InternalUtil.invokeSpread();
                if (v495 == 0) {
                    // goto LABEL_1042;
                }
                // goto LABEL_1021;
            }
            v1105.m256i_i32[0] = 2174;
            v1105.m256i_i64[2] = v21;
            v1105.m256i_i64[1] = v21 ^ 0x41B529F43888F82F;
            if (((int)(NativeSupport.raw(6566, v1103))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                if (lookup == 0) {
                    // goto LABEL_331;
                }
                v301 = Object.lookup();
                // goto LABEL_331;
                v303 = env;
                if (Class.class == 0) {
                    // goto LABEL_332;
                }
                v304 = NativeSupport.raw(a1, 3, Class.class, 0);
                v303 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
                v303 = env;
                if (String.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v304, 1, String.class);
                v303 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v304, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_331;
                }
                v311 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                v313 = env;
                if (self.findStatic == 0) {
                    v355 = NativeSupport.raw(a1);
                    // goto LABEL_382;
                }
                NativeSupport.raw(a1, "a");
                v1109 = v301.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (Integer.class == 0) {
                    // goto LABEL_331;
                }
                v319 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v303 = env;
                if (Class.class == 0) {
                    // goto LABEL_332;
                }
                v322 = NativeSupport.raw(a1, 2, Class.class, 0);
                v322[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_331;
                }
                v319 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_333:
                    v355 = NativeSupport.raw(a1);
                    // goto LABEL_382;
                }
                v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v322[1] = v327;
                if (MethodType.class == 0) {
                    // goto LABEL_331;
                }
                v329 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v303 = env;
                if (Object.class == 0) {
                    // label LABEL_332:
                    v355 = NativeSupport.raw(a1);
                    // goto LABEL_382;
                }
                v331 = NativeSupport.raw(a1, 3, Object.class, 0, v322, v311);
                v331[0] = v301;
                v331[1] = "k";
                v331[2] = v329;
                if (InternalUtil.class == 0) {
                    // goto LABEL_331;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_331;
                }
                v1103 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_331;
                }
                v1103 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v337 = NewGlobalRef(v1103);
                v1103 = sub_46EF4360ED20(a1, 6566, v337);
            }
            v303 = env;
            v339 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_331;
            }
            if (Integer.class == 0) {
                // goto LABEL_331;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_331;
            }
            v343 = Integer.valueOf();
            v339[0] = v343;
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_331;
            }
            v347 = Long.valueOf();
            v339[1] = v347;
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_331;
            }
            v351 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (Integer.class == 0) {
                // goto LABEL_331;
            }
            if (self.intValue == 0) {
                // goto LABEL_331;
            }
            v1105.m256i_i32[0] = v351.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            // label LABEL_328:
            if (x7.class == 0) {
                // goto LABEL_331;
            }
            if (self.w == 0) {
                // goto LABEL_331;
            }
            self.w = v1105.m256i_u8[0];
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            // goto LABEL_385;
            v319 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_328;
            // label LABEL_331:
            v355 = NativeSupport.exceptionOccurred();
            // label LABEL_382:
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_1059;
            }
            if ((NativeSupport.raw(a1, v355, Pl.class)) == 0) {
                // goto LABEL_1060;
            }
            // goto LABEL_342;
            // goto LABEL_333;
            // goto LABEL_332;
        }
        if (((int)self) == 0) {
            return;
        }
        // label LABEL_528:
        v1105.m256i_i64[0] = v21 ^ 0x4CCE1E136690;
        v1105.m256i_i32[2] = v1105.m256i_i32[0];
        v1105.m256i_i32[4] = 2;
        v1105.m256i_i64[2] = new Object[v1105.m256i_u32[4]];
        if (v1105.m256i_i64[2] == 0) {
            return;
        }
        *(v1105.m256i_u64[2]) = *(v1105.m256i_u64[1]);
        v1105.m256i_i64[1] = v1105.m256i_i64[3];
        v1105.m256i_i64[2] = v1105.m256i_i64[3];
        v1105.m256i_i64[3] = v1105.m256i_i64[2];
        v1105.m256i_i64[3] = Boolean.valueOf(v1105.m256i_u64[3]);
        v1106 = 1;
        v1105.m256i_i64[3] = v1106;
        if (v1105.m256i_i64[2] == 0) {
            // goto LABEL_561;
        }
        v1105.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v1105.m256i_u64[1]) = *v1105.m256i_i8;
        v1105.m256i_i64[0] = v1105.m256i_i64[2];
        *(v1105.m256i_u64[2]) = *(v1105.m256i_u64[1]);
        v1105.m256i_i64[1] = v1105.m256i_i64[3];
        v1105.m256i_i64[2] = Long.valueOf(v1105.m256i_u64[2]);
        v1105.m256i_i32[6] = 0;
        v1105.m256i_i64[2] = v1105.m256i_i64[3];
        v1105.m256i_i64[3] = v1105.m256i_i64[2];
        v1105.m256i_i64[1][0] = /*value unresolved*/ null;
        v1104 = self.P(v1105);
        v1105.m256i_i64[0] = 0;
        if ((v21 <= 0) || (((int)v1110) != 0)) {
            // goto LABEL_556;
        }
        v1105.m256i_i64[0] = v21 ^ 0xFC99D0C923B;
        v1105.m256i_i64[1] = v1104;
        if (x7.class == 0) {
            v98 = NativeSupport.exceptionOccurred();
            v624 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_1060;
            }
            if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                if ((v98 instanceof Pl) == 0) {
                    // goto LABEL_1060;
                }
                // label LABEL_1053:
                // goto LABEL_931;
            }
            // goto LABEL_896;
        }
        if (self.J == 0) {
            // goto LABEL_630;
        }
        if (v98 == 0) {
            v627 = env;
            if (NullPointerException.class == 0) {
                v628 = NativeSupport.raw(a1);
                // label LABEL_888:
                v501 = env;
                if (Pl.class == 0) {
                    // goto LABEL_889;
                }
                if ((NativeSupport.raw(a1, v628, Pl.class)) == 0) {
                    v950 = v628 instanceof Pl;
                    // label LABEL_1052:
                    if (v950 == 0) {
                        // goto LABEL_1060;
                    }
                    // goto LABEL_1053;
                }
                // label LABEL_896:
                v1105.m256i_i64[0] = 0x3D951E7742FEA75C;
                v1105.m256i_i64[1] = v21;
                if (((int)(NativeSupport.raw(6577, v1103))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_1039;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1039;
                    }
                    v912 = Object.lookup();
                    // goto LABEL_1039;
                    v914 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1036;
                    }
                    v915 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v914 = env;
                    // label LABEL_1036:
                    v951 = NativeSupport.raw(a1);
                    // goto LABEL_1050;
                    NativeSupport.raw(a1, v915, 2, v918);
                    if (methodType == 0) {
                        // goto LABEL_1039;
                    }
                    v922 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1039;
                    }
                    // goto LABEL_1039;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1039;
                    }
                    v924 = env;
                    if (self.findStatic == 0) {
                        v951 = NativeSupport.raw(a1);
                        // label LABEL_1050:
                        v100 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1059;
                        }
                        v950 = NativeSupport.raw(a1, v951, Pl.class);
                        // goto LABEL_1052;
                    }
                    v1092 = NativeSupport.raw(a1, aBxes);
                    v912.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_1039:
                        v951 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1050;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_961;
                    }
                    v930 = env;
                    if (Class.class == 0) {
                        // goto LABEL_925;
                    }
                    v931 = NativeSupport.raw(a1, 3, Class.class, 0, v1092, v922, MethodHandles.Lookup.class);
                    v930 = env;
                    if (Object.class == 0) {
                        // goto LABEL_925;
                    }
                    NativeSupport.raw(a1, v931, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_924;
                    }
                    v936 = env;
                    if (Long.TYPE == 0) {
                        v949 = NativeSupport.raw(a1);
                        // goto LABEL_929;
                    }
                    v938 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v931[1] = v938;
                    v931[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_924;
                    }
                    v941 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_924;
                    }
                    v930 = env;
                    if (Object.class == 0) {
                        // label LABEL_925:
                        v949 = NativeSupport.raw(a1);
                        // goto LABEL_929;
                    }
                    v943 = NativeSupport.raw(a1, 3, Object.class, 0, v931);
                    v943[0] = v912;
                    v943[1] = "\u00e7";
                    v943[2] = v941;
                    // label LABEL_924:
                    v949 = NativeSupport.exceptionOccurred();
                    // label LABEL_929:
                    if ((v949 instanceof Pl) == 0) {
                        // goto LABEL_437;
                    }
                    // label LABEL_931:
                    v1105.m256i_i64[0] = 0x3D951E7742FEA75C;
                    v1105.m256i_i64[1] = v21;
                    if (((int)(NativeSupport.raw(6579, v1103))) != 0) {
                        // goto LABEL_1023;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_1048;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1048;
                    }
                    v954 = Object.lookup();
                    // goto LABEL_1048;
                    v956 = env;
                    if (Class.class == 0) {
                        // goto LABEL_977;
                    }
                    v957 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v956 = env;
                    // label LABEL_977:
                    v1006 = NativeSupport.raw(a1);
                    // goto LABEL_1056;
                    NativeSupport.raw(a1, v957, 2, v960);
                    if (methodType == 0) {
                        // goto LABEL_1048;
                    }
                    v964 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1048;
                    }
                    // goto LABEL_1048;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1048;
                    }
                    v966 = env;
                    if (self.findStatic == 0) {
                        v1006 = NativeSupport.raw(a1);
                        // goto LABEL_1056;
                    }
                    v1094 = NativeSupport.raw(a1, aBxes);
                    v954.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1048;
                    }
                    v972 = env;
                    v973 = NativeSupport.raw(a1, 3, Class.class, 0, v1094, v964, MethodHandles.Lookup.class);
                    v972 = env;
                    NativeSupport.raw(a1, v973, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_959:
                        v991 = NativeSupport.exceptionOccurred();
                        // goto LABEL_980;
                    }
                    v978 = env;
                    if (Long.TYPE == 0) {
                        v991 = NativeSupport.raw(a1);
                        // label LABEL_980:
                        if ((v991 instanceof Pl) != 0) {
                            // label LABEL_982:
                            v1105.m256i_i64[0] = 0x3D951E7742FEA75C;
                            v1105.m256i_i64[1] = v21;
                            if (((int)(NativeSupport.raw(6581, v1103))) == 0) {
                                v1009 = Object.lookup();
                                return;
                                v1011 = new Class[3];
                                v1011[0] = MethodHandles.Lookup.class;
                                v1011[1] = String.class;
                                v1011[2] = MethodType.class;
                                v1018 = MethodType.methodType();
                                return;
                                v1009.findStatic();
                                return;
                                v1023 = new Class[3];
                                v1023[0] = Object.class;
                                v1023[1] = Long.TYPE;
                                v1023[2] = Long.TYPE;
                                v1032 = MethodType.methodType();
                                v1034 = new Object[3];
                                v1034[0] = v1009;
                                v1034[1] = "\u00e7";
                                v1034[2] = v1032;
                                v1103 = InternalUtil.invokeMethodHandle();
                                v1103 = InternalUtil.spreadOf();
                                v1040 = NewGlobalRef(v1103);
                                v1103 = sub_46EF4360ED20(a1, 6581, v1040);
                            }
                            v1042 = new Object[3];
                            v1042[0] = v991;
                            v1047 = Long.valueOf();
                            v1042[1] = v1047;
                            v1048 = Long.valueOf();
                            v1042[2] = v1048;
                            v1052 = InternalUtil.invokeSpread();
                            if (v1052 != 0) {
                                // goto LABEL_1021;
                            }
                            // label LABEL_1042:
                            return;
                        }
                        // label LABEL_437:
                        Throw(v991);
                        return;
                    }
                    v980 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v973[1] = v980;
                    v973[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_959;
                    }
                    v983 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_959;
                    }
                    v972 = env;
                    v985 = NativeSupport.raw(a1, 3, Object.class, 0, v973);
                    v985[0] = v954;
                    v985[1] = "\u00e7";
                    v985[2] = v983;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_959;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_959;
                    }
                    v1103 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_959;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_959;
                    }
                    v1103 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_959;
                    }
                    v1053 = NewGlobalRef(v1103);
                    v1103 = sub_46EF4360ED20(a1, 6579, v1053);
                    // label LABEL_1023:
                    v1055 = env;
                    if (Object.class == 0) {
                        v98 = NativeSupport.raw(a1);
                        v100 = env;
                        if ((NativeSupport.raw(a1, v98, Pl.class)) != 0) {
                            // label LABEL_1058:
                            // goto LABEL_982;
                        }
                        // label LABEL_1060:
                        Throw(v98);
                        return;
                        // label LABEL_1059:
                        NativeSupport.raw(a1);
                        // goto LABEL_1060;
                    }
                    v1056 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v1056[0] = v98;
                    if (Long.class == 0) {
                        // goto LABEL_1048;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_1048;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_1048;
                    }
                    v1062 = Long.valueOf();
                    v1056[1] = v1062;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1048;
                    }
                    v1063 = Long.valueOf();
                    v1056[2] = v1063;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1048;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1048;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1048;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_1048;
                    }
                    v1067 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1048;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1048;
                    }
                    if (v1067 != 0) {
                        Throw();
                        // goto LABEL_1048;
                    }
                    v558 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_1048;
                    // label LABEL_1055:
                    v1006 = NativeSupport.raw(a1);
                    // label LABEL_1056:
                    v100 = env;
                    if ((NativeSupport.raw(a1, v1006, Pl.class)) != 0) {
                        // goto LABEL_1058;
                    }
                    // goto LABEL_1060;
                    // goto LABEL_1059;
                    v991 = NativeSupport.raw(a1);
                    // goto LABEL_980;
                    // label LABEL_961:
                    v98 = NativeSupport.exceptionOccurred();
                    // goto LABEL_962;
                    v992 = NewGlobalRef(v1103);
                    v1103 = sub_46EF4360ED20(a1, 6577, v992);
                }
                v914 = env;
                v994 = NativeSupport.raw(a1, 3, Object.class, 0);
                v994[0] = v1067;
                v1000 = Long.valueOf();
                v994[1] = v1000;
                v1001 = Long.valueOf();
                v994[2] = v1001;
                v1005 = InternalUtil.invokeSpread();
                if (v1005 != 0) {
                    Throw();
                } else {
                    v1069 = env;
                    if (NullPointerException.class == 0) {
                        v951 = NativeSupport.raw(a1);
                        // goto LABEL_1050;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_1039;
                // goto LABEL_1036;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_630:
            v628 = NativeSupport.exceptionOccurred();
            // goto LABEL_888;
        }
        v1104 = v1005.J(v1105);
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (((int)v1104) == 0) {
            return;
        }
        v1105.m256i_i32[0] = v1105.m256i_i32[0];
        v1105.m256i_i32[2] = 0;
        if (self == 0) {
            v558 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_553;
            // label LABEL_1048:
            v1006 = NativeSupport.exceptionOccurred();
            // goto LABEL_1056;
            // goto LABEL_1055;
        }
        // label LABEL_553:
        if (x7.class == 0) {
            // goto LABEL_1048;
        }
        if (self.I == 0) {
            // goto LABEL_1048;
        }
        self.I = v1105.m256i_u8[0];
        if (NativeSupport.hasException()) {
            // goto LABEL_1048;
        }
        // label LABEL_556:
        if (v21 > 0x3DFB0568AFA80C2B) {
            v560 = -(v21 != 0x3DFB0568AFA80C2C);
        }
        v1105.m256i_i32[0] = v1105.m256i_i32[0];
        v1105.m256i_i64[2] = v21;
        v1105.m256i_i64[1] = v560 | 0x3DFB056800000000;
        if (v21 <= 0x3DFB0568AFA80C2C) {
            if (v1105.m256i_i32[0] != 0) {
                v1105.m256i_i32[0] = -1;
            } else {
                v1105.m256i_i64[0] = 0x3D8F50E90F684609;
                v1105.m256i_i64[1] = v21;
                if (((int)(NativeSupport.raw(6584, v1103))) == 0) {
                    v630 = Object.lookup();
                    return;
                    v632 = new Class[3];
                    v632[0] = MethodHandles.Lookup.class;
                    v632[1] = String.class;
                    v632[2] = MethodType.class;
                    v639 = MethodType.methodType();
                    return;
                    v630.findStatic();
                    return;
                    v644 = new Class[2];
                    v644[0] = Long.TYPE;
                    v644[1] = Long.TYPE;
                    v652 = MethodType.methodType();
                    v654 = new Object[3];
                    v654[0] = v630;
                    v654[1] = aWd;
                    v654[2] = v652;
                    v1103 = InternalUtil.invokeMethodHandle();
                    v1103 = InternalUtil.spreadOf();
                    v660 = NewGlobalRef(v1103);
                    v1103 = sub_46EF4360ED20(a1, 6584, v660);
                }
                v662 = new Object[2];
                v667 = Long.valueOf();
                v662[0] = v667;
                v668 = Long.valueOf();
                v662[1] = v668;
                v672 = InternalUtil.invokeSpread();
                v1105.m256i_i64[0] = v672;
                v1105.m256i_i64[1] = 0x3D94EA27ADF32A6A;
                v1105.m256i_i64[2] = v21;
                if (((int)(NativeSupport.raw(6586, v1103))) == 0) {
                    v674 = Object.lookup();
                    return;
                    v676 = new Class[3];
                    v676[0] = MethodHandles.Lookup.class;
                    v676[1] = String.class;
                    v676[2] = MethodType.class;
                    v683 = MethodType.methodType();
                    return;
                    v1110 = v674.findStatic();
                    return;
                    v688 = new Class[3];
                    v688[0] = Object.class;
                    v688[1] = Long.TYPE;
                    v688[2] = Long.TYPE;
                    v697 = MethodType.methodType();
                    v699 = new Object[3];
                    v699[0] = v674;
                    v699[1] = "\u00cb";
                    v699[2] = v697;
                    v1103 = InternalUtil.invokeMethodHandle();
                    v1103 = InternalUtil.spreadOf();
                    v703 = NewGlobalRef(v1103);
                    v1103 = sub_46EF4360ED20(a1, 6586, v703);
                }
                v705 = new Object[3];
                v705[0] = v1105.m256i_i64[0];
                v710 = Long.valueOf();
                v705[1] = v710;
                v711 = Long.valueOf();
                v705[2] = v711;
                v715 = InternalUtil.invokeSpread();
                v1105.m256i_i64[0] = v715;
                v1105.m256i_i64[1] = 0x3D8FE8320A82CF94;
                v1105.m256i_i64[2] = v21;
                if (((int)(NativeSupport.raw(6588, v1103))) == 0) {
                    v717 = Object.lookup();
                    return;
                    v719 = new Class[3];
                    v719[0] = MethodHandles.Lookup.class;
                    v719[1] = String.class;
                    v719[2] = MethodType.class;
                    v726 = MethodType.methodType();
                    return;
                    v1110 = v717.findStatic();
                    return;
                    v731 = new Class[3];
                    v731[0] = Object.class;
                    v731[1] = Long.TYPE;
                    v731[2] = Long.TYPE;
                    v740 = MethodType.methodType();
                    v742 = new Object[3];
                    v742[0] = v717;
                    v742[1] = "\u00cb";
                    v742[2] = v740;
                    v1103 = InternalUtil.invokeMethodHandle();
                    v1103 = InternalUtil.spreadOf();
                    v746 = NewGlobalRef(v1103);
                    v1103 = sub_46EF4360ED20(a1, 6588, v746);
                }
                v748 = new Object[3];
                v748[0] = v1105.m256i_i64[0];
                v753 = Long.valueOf();
                v748[1] = v753;
                v754 = Long.valueOf();
                v748[2] = v754;
                v758 = InternalUtil.invokeSpread();
                v1105.m256i_i64[0] = v758;
                v1105.m256i_i64[1] = 0x3D91DB1DD3960DC6;
                v1105.m256i_i64[2] = v21;
                if (((int)(NativeSupport.raw(6589, v1103))) == 0) {
                    v760 = Object.lookup();
                    return;
                    v762 = new Class[3];
                    v762[0] = MethodHandles.Lookup.class;
                    v762[1] = String.class;
                    v762[2] = MethodType.class;
                    v769 = MethodType.methodType();
                    return;
                    v1110 = v760.findStatic();
                    v777 = new Class[3];
                    v777[0] = Object.class;
                    v777[1] = Long.TYPE;
                    v777[2] = Long.TYPE;
                    v786 = MethodType.methodType();
                    v788 = new Object[3];
                    v788[0] = v760;
                    v788[1] = "\u00cb";
                    v788[2] = v786;
                    v1103 = InternalUtil.invokeMethodHandle();
                    v1103 = InternalUtil.spreadOf();
                    v792 = NewGlobalRef(v1103);
                    v1103 = sub_46EF4360ED20(a1, 6589, v792);
                }
                v794 = new Object[3];
                v794[0] = v1105.m256i_i64[0];
                v799 = Long.valueOf();
                v794[1] = v799;
                v800 = Long.valueOf();
                v794[2] = v800;
                v804 = InternalUtil.invokeSpread();
                v1105.m256i_i32[0] = v804.intValue();
            }
        }
        self.X = v1105.m256i_u32[0];
        v1105.m256i_i64[0] = v1104;
        v1105.m256i_i64[1] = 0x3D8830F511E25334;
        v1105.m256i_i64[2] = v21;
        if (((int)(NativeSupport.raw(6590, v1103))) == 0) {
            v809 = Object.lookup();
            return;
            v811 = new Class[3];
            v811[0] = MethodHandles.Lookup.class;
            v811[1] = String.class;
            v811[2] = MethodType.class;
            v818 = MethodType.methodType();
            return;
            v809.findStatic();
            v826 = new Class[3];
            v826[0] = Object.class;
            v826[1] = Long.TYPE;
            v826[2] = Long.TYPE;
            v835 = MethodType.methodType();
            v837 = new Object[3];
            v837[0] = v809;
            v837[1] = "\u00cb";
            v837[2] = v835;
            v1103 = InternalUtil.invokeMethodHandle();
            v1103 = InternalUtil.spreadOf();
            v843 = NewGlobalRef(v1103);
            v1103 = sub_46EF4360ED20(a1, 6590, v843);
        }
        v845 = new Object[3];
        v845[0] = v1105.m256i_i64[0];
        v850 = Long.valueOf();
        v845[1] = v850;
        v851 = Long.valueOf();
        v845[2] = v851;
        v855 = InternalUtil.invokeSpread();
        v1105.m256i_i32[0] = v855.intValue();
        self.v = v1105.m256i_u32[0];
        v1105.m256i_i64[0] = v1104;
        v1105.m256i_i64[1] = 0x3D8885E5498379E3;
        v1105.m256i_i64[2] = v21;
        if (((int)(NativeSupport.raw(6591, v1103))) == 0) {
            v860 = Object.lookup();
            return;
            v862 = new Class[3];
            v862[0] = MethodHandles.Lookup.class;
            v862[1] = String.class;
            v862[2] = MethodType.class;
            v869 = MethodType.methodType();
            return;
            v860.findStatic();
            return;
            v874 = new Class[3];
            v874[0] = Object.class;
            v874[1] = Long.TYPE;
            v874[2] = Long.TYPE;
            v883 = MethodType.methodType();
            v885 = new Object[3];
            v885[0] = v860;
            v885[1] = "\u00cb";
            v885[2] = v883;
            v1103 = InternalUtil.invokeMethodHandle();
            v1103 = InternalUtil.spreadOf();
            v891 = NewGlobalRef(v1103);
            v1103 = sub_46EF4360ED20(a1, 6591, v891);
        }
        v893 = new Object[3];
        v893[0] = v1105.m256i_i64[0];
        v898 = Long.valueOf();
        v893[1] = v898;
        v899 = Long.valueOf();
        v893[2] = v899;
        v903 = InternalUtil.invokeSpread();
        v1105.m256i_i64[0] = v903;
        self.Z = v1105.m256i_i64[0];
    }

    // native EA: 0x46ef426980e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void F(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v43;
            long v47;
            long v51;
            long v55;
            long v63;
            long v65;
            long v72;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v98;
            long v101;
            long v106;
            long v120;
            long v122;
            long v126;
            long v128;
            long v130;
            long v137;
            long v146;
            long v153;
            long v155;
            long v159;
            long v166;
            long v167;
            long v168;
            long v170;
            long v171;
            long v173;

        v171 = 0;
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 0) {
            // goto LABEL_61;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_61:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_63;
        }
        v170 = arg0[0].longValue();
        v15 = x7.a ^ v170;
        if (((int)(NativeSupport.raw(6593, v166))) == 0) {
            v63 = Object.lookup();
            return;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            v167 = v63.findStatic();
            return;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v63;
            v88[1] = "\u00e7";
            v88[2] = v86;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 6593, v94);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 == 0) {
            // goto LABEL_63;
        }
        v27.l(self);
        if (((int)(NativeSupport.raw(6595, v166))) == 0) {
            v96 = Object.lookup();
            return;
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v106 = MethodType.methodType();
            v168 = v96.findStatic();
            return;
            v173 = new Class[2];
            v173[0] = Long.TYPE;
            v173[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v96;
            v122[1] = "\u00e7";
            v122[2] = v120;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 6595, v126);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        if (v40 != 0) {
            v40.j(self);
            v170 = 4836;
            v171 = v15 ^ 0x2AA464DE1B505711;
            if (((int)(NativeSupport.raw(6596, v166))) == 0) {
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
                v155[1] = "k";
                v155[2] = v153;
                v166 = InternalUtil.invokeMethodHandle();
                v166 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v166);
                v166 = sub_46EF4360ED20(a1, 6596, v159);
            }
            v43 = new Object[2];
            v47 = Integer.valueOf();
            v43[0] = v47;
            v51 = Long.valueOf();
            v43[1] = v51;
            v55 = InternalUtil.invokeSpread();
            v170 = v55.intValue();
            self.w = (int)v170;
        } else {
            // label LABEL_63:
        }
    }

    // native EA: 0x46ef42699ed0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void j(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            long v46;
            long v48;
            long v54;
            long v56;
            long v63;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v90;
            long v91;
            long v93;
            long v100;
            long v104;
            long v107;
            long v111;
            long v114;
            long v117;
            long v119;
            long v125;
            long v127;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v147;
            long v152;
            long v153;
            long v157;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v190;
            long v194;
            long v195;
            long v202;
            long v204;
            long v209;
            long v210;
            long v215;
            long v217;
            long v220;
            long v221;
            long v223;
            long v225;
            long v226;
            long v230;
            long v236;
            long v237;
            long v241;
            long v244;
            long v246;
            long v247;
            long v253;
            long v255;
            long v259;
            long v263;
            long v265;
            long v268;
            long v270;
            long v276;
            long v278;
            long v284;
            long v285;
            long v289;
            long v293;
            long v294;
            long v296;
            long v302;
            long v306;
            long v312;
            long v316;
            long v322;
            long v324;
            long v327;
            long v329;
            long v335;
            byte v339;
            long v341;
            long v342;
            long v346;
            long v347;
            long v353;
            long v354;
            long v358;
            long v360;
            long v362;
            long v369;
            long v370;
            long v372;
            long v374;
            long v376;
            long v383;
            long v384;
            long v389;
            long v391;
            long v394;
            long v396;
            long v402;
            long v405;
            long v407;
            long v414;
            long v419;
            long v428;
            long v430;
            long v436;
            long v438;
            long v440;
            long v443;
            long v444;
            long v445;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;

        v453 = 0;
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        if (arg0.length <= 0) {
            // goto LABEL_48;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_48:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_262:
            return;
        }
        v452 = arg0[0].longValue();
        v15 = x7.a ^ v452;
        if (((int)(NativeSupport.raw(6598, v454))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v54.findStatic();
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v54;
            v82[1] = "\u00e7";
            v82[2] = v80;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 6598, v88);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v451 = v28.intValue();
        if (((int)(NativeSupport.raw(6600, v454))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_80;
            }
            if (lookup == 0) {
                // goto LABEL_80;
            }
            v90 = Object.lookup();
            // goto LABEL_80;
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_105;
            }
            v93 = NativeSupport.raw(a1, 3, Class.class, 0);
            v32 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v32 = env;
            if (String.class == 0) {
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, v93, 1, String.class);
            v32 = env;
            if (MethodType.class == 0) {
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, v93, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_80;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (x7.class == 0) {
                // goto LABEL_80;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_80;
            }
            v104 = env;
            if (self.findStatic == 0) {
                v91 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v438 = NativeSupport.raw(a1, aBxes);
            v455 = v90.findStatic();
            // goto LABEL_80;
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_105;
            }
            v107 = NativeSupport.raw(a1, 2, Class.class, 0, v438, v100);
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            v111 = env;
            if (Long.TYPE == 0) {
                v91 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v114 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v107[0] = v114;
            v107[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_80;
            }
            v117 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            v119 = NativeSupport.raw(a1, 3, Object.class, 0, v107);
            v119[0] = v90;
            v119[1] = "\u00e7";
            v119[2] = v117;
            // label LABEL_80:
            v91 = NativeSupport.exceptionOccurred();
            // label LABEL_106:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_369;
            }
            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                // goto LABEL_370;
            }
            // goto LABEL_108;
            v125 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 6600, v125);
        }
        v32 = env;
        v33 = NativeSupport.raw(a1, 2, Object.class, 0);
        v39 = Long.valueOf();
        v33[0] = v39;
        v40 = Long.valueOf();
        v33[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (v451 == 0) {
            // label LABEL_258:
            if (v44 != 0) {
                v451 = v44.f(self);
                return;
            }
            // goto LABEL_262;
            return;
        }
        if (v451 != 0) {
            v451 = v451.Q(self);
            if (NativeSupport.hasException()) {
                v46 = NativeSupport.exceptionOccurred();
                v48 = env;
                if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                    if ((v46 instanceof Pl) == 0) {
                        // goto LABEL_370;
                    }
                    // goto LABEL_128;
                }
                // goto LABEL_108;
                // label LABEL_335:
                NativeSupport.raw(a1);
                // label LABEL_388:
                // goto LABEL_370;
            }
            if (((int)v451) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(6603, v454))) != 0) {
                // label LABEL_202:
                v194 = env;
                if (Object.class == 0) {
                    // goto LABEL_265;
                }
                v230 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_125;
                }
                if (Long.class == 0) {
                    // goto LABEL_125;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_125;
                }
                v236 = Long.valueOf();
                v230[0] = v236;
                v237 = Long.valueOf();
                v230[1] = v237;
                if (InternalUtil.class == 0) {
                    // goto LABEL_125;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_125;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_125;
                }
                v241 = InternalUtil.invokeSpread();
                v453 = v451;
                if (jE.class == 0) {
                    v46 = NativeSupport.exceptionOccurred();
                    v48 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_335;
                    }
                    if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                        v339 = v46 instanceof Pl;
                        // label LABEL_367:
                        if (v339 == 0) {
                            // goto LABEL_370;
                        }
                        // goto LABEL_368;
                    }
                    // label LABEL_321:
                    if (((int)(NativeSupport.raw(6606, v454))) != 0) {
                        // goto LABEL_322;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_364;
                    }
                    if (lookup == 0) {
                        // goto LABEL_364;
                    }
                    v360 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_346;
                    }
                    // goto LABEL_364;
                    v346 = env;
                    if (Class.class == 0) {
                        // goto LABEL_353;
                    }
                    v362 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v346 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_353;
                    }
                    NativeSupport.raw(a1, v362, 0, MethodHandles.Lookup.class);
                    v346 = env;
                    if (String.class == 0) {
                        // goto LABEL_353;
                    }
                    NativeSupport.raw(a1, v362, 1, String.class);
                    v346 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_353;
                    }
                    NativeSupport.raw(a1, v362, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_364;
                    }
                    v369 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_346;
                    }
                    // goto LABEL_364;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_364;
                    }
                    v376 = env;
                    if (self.findStatic == 0) {
                        v372 = NativeSupport.raw(a1);
                        // goto LABEL_365;
                    }
                    v445 = NativeSupport.raw(a1, aBxes);
                    v455 = v360.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_364:
                        v372 = NativeSupport.exceptionOccurred();
                        // goto LABEL_365;
                    }
                    if (Pl.class == 0) {
                        // label LABEL_387:
                        v46 = NativeSupport.exceptionOccurred();
                        // goto LABEL_388;
                    }
                    v383 = env;
                    v384 = NativeSupport.raw(a1, 3, Class.class, 0, v445, v369);
                    v383 = env;
                    NativeSupport.raw(a1, v384, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_386;
                    }
                    v389 = env;
                    if (Long.TYPE == 0) {
                        v402 = NativeSupport.raw(a1);
                        // goto LABEL_391;
                    }
                    v391 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v384[1] = v391;
                    v384[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_386;
                    }
                    v394 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_386;
                    }
                    v383 = env;
                    v396 = NativeSupport.raw(a1, 3, Object.class, 0, v384);
                    v396[0] = v360;
                    v396[1] = "\u00e7";
                    v396[2] = v394;
                    v454 = InternalUtil.invokeMethodHandle();
                    v454 = InternalUtil.spreadOf();
                    v436 = NewGlobalRef(v454);
                    v454 = sub_46EF4360ED20(a1, 6606, v436);
                    // label LABEL_322:
                    v346 = env;
                    v347 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
                    v347[0] = v46;
                    v353 = Long.valueOf();
                    v347[1] = v353;
                    v354 = Long.valueOf();
                    v347[2] = v354;
                    v358 = InternalUtil.invokeSpread();
                    if (v358 != 0) {
                        Throw();
                    } else {
                        v374 = env;
                        if (NullPointerException.class == 0) {
                            v372 = NativeSupport.raw(a1);
                            // goto LABEL_365;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_364;
                    // label LABEL_353:
                    v372 = NativeSupport.raw(a1);
                    // label LABEL_365:
                    v127 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_369;
                    }
                    v339 = NativeSupport.raw(a1, v372, Pl.class);
                    // goto LABEL_367;
                    // label LABEL_386:
                    v402 = NativeSupport.exceptionOccurred();
                    // label LABEL_391:
                    if ((v402 instanceof Pl) == 0) {
                        // goto LABEL_422;
                    }
                    // label LABEL_393:
                    if (((int)(NativeSupport.raw(6610, v454))) != 0) {
                        // goto LABEL_130;
                    }
                    v405 = Object.lookup();
                    return;
                    v407 = new Class[3];
                    v407[0] = MethodHandles.Lookup.class;
                    v407[1] = String.class;
                    v407[2] = MethodType.class;
                    v414 = MethodType.methodType();
                    return;
                    v405.findStatic();
                    return;
                    v419 = new Class[3];
                    v419[0] = Object.class;
                    v419[1] = Long.TYPE;
                    v419[2] = Long.TYPE;
                    v428 = MethodType.methodType();
                    v430 = new Object[3];
                    v430[0] = v405;
                    v430[1] = "\u00e7";
                    v430[2] = v428;
                    v454 = InternalUtil.invokeMethodHandle();
                    v454 = InternalUtil.spreadOf();
                    v190 = NewGlobalRef(v454);
                    // goto LABEL_169;
                    v402 = NativeSupport.raw(a1);
                    // goto LABEL_391;
                }
                if (v402 != 0) {
                    v451 = v402.N(&0x59F4754295DBC33D);
                    if (((int)v451) != 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(6608, v454))) != 0) {
                        // label LABEL_246:
                        v246 = env;
                        v278 = NativeSupport.raw(a1, 2, Object.class, 0);
                        v284 = Long.valueOf();
                        v278[0] = v284;
                        v285 = Long.valueOf();
                        v278[1] = v285;
                        v289 = InternalUtil.invokeSpread();
                        // goto LABEL_258;
                        // goto LABEL_346;
                        // label LABEL_349:
                        v370 = NativeSupport.raw(a1);
                        // goto LABEL_350;
                    }
                    v244 = Object.lookup();
                    v246 = env;
                    if (Class.class == 0) {
                        // goto LABEL_349;
                    }
                    v247 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v246 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_349;
                    }
                    NativeSupport.raw(a1, v247, 0, MethodHandles.Lookup.class);
                    v246 = env;
                    if (String.class == 0) {
                        // goto LABEL_349;
                    }
                    NativeSupport.raw(a1, v247, 1, String.class);
                    v246 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_349;
                    }
                    NativeSupport.raw(a1, v247, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_346;
                    }
                    v253 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_346;
                    }
                    // goto LABEL_346;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_346;
                    }
                    v255 = env;
                    if (self.findStatic == 0) {
                        v370 = NativeSupport.raw(a1);
                        // goto LABEL_350;
                    }
                    v443 = NativeSupport.raw(a1, aBxes);
                    v455 = v244.findStatic();
                    // goto LABEL_346;
                    v246 = env;
                    if (Class.class == 0) {
                        // goto LABEL_349;
                    }
                    v259 = NativeSupport.raw(a1, 2, Class.class, 0, v443, v253);
                    if (Long.class == 0) {
                        // goto LABEL_346;
                    }
                    v263 = env;
                    if (Long.TYPE == 0) {
                        v370 = NativeSupport.raw(a1);
                        // goto LABEL_350;
                    }
                    v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v259[0] = v265;
                    v259[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_346;
                    }
                    v268 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_346;
                    }
                    v246 = env;
                    if (Object.class == 0) {
                        // goto LABEL_349;
                    }
                    v270 = NativeSupport.raw(a1, 3, Object.class, 0, v259);
                    v270[0] = v244;
                    v270[1] = "\u00e7";
                    v270[2] = v268;
                    v454 = InternalUtil.invokeMethodHandle();
                    v454 = InternalUtil.spreadOf();
                    v276 = NewGlobalRef(v454);
                    v454 = sub_46EF4360ED20(a1, 6608, v276);
                    // goto LABEL_246;
                    // label LABEL_346:
                    v370 = NativeSupport.exceptionOccurred();
                    // label LABEL_350:
                    v127 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_369;
                    }
                    if ((NativeSupport.raw(a1, v370, Pl.class)) == 0) {
                        // goto LABEL_370;
                    }
                    // goto LABEL_368;
                } else {
                    v341 = env;
                    if (NullPointerException.class == 0) {
                        v342 = NativeSupport.raw(a1);
                        // label LABEL_319:
                        v48 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_335;
                        }
                        if ((NativeSupport.raw(a1, v342, Pl.class)) == 0) {
                            if ((v342 instanceof Pl) == 0) {
                                // goto LABEL_370;
                            }
                            // label LABEL_368:
                            // goto LABEL_393;
                        }
                        // goto LABEL_321;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v342 = NativeSupport.exceptionOccurred();
                // goto LABEL_319;
                // label LABEL_272:
                v294 = NativeSupport.exceptionOccurred();
                // goto LABEL_309;
            }
            if (Object.class == 0) {
                // goto LABEL_272;
            }
            if (lookup == 0) {
                // goto LABEL_272;
            }
            v293 = Object.lookup();
            // goto LABEL_272;
            v129 = env;
            v306 = NativeSupport.raw(a1, 3, Class.class, 0);
            v129 = env;
            NativeSupport.raw(a1, v306, 0, MethodHandles.Lookup.class);
            v129 = env;
            NativeSupport.raw(a1, v306, 1, String.class);
            v129 = env;
            NativeSupport.raw(a1, v306, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_272;
            }
            v312 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
            if (x7.class == 0) {
                // goto LABEL_272;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_272;
            }
            v316 = env;
            if (self.findStatic != 0) {
                v444 = NativeSupport.raw(a1, aBxes);
                v456 = v293.findStatic();
                // goto LABEL_272;
                v129 = env;
                if (Class.class == 0) {
                    // goto LABEL_308;
                }
                v457 = NativeSupport.raw(a1, 2, Class.class, 0, v444, v312);
                if (Long.class == 0) {
                    // goto LABEL_272;
                }
                v322 = env;
                v324 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v457[0] = v324;
                v457[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_272;
                }
                v327 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_272;
                }
                v129 = env;
                v329 = NativeSupport.raw(a1, 3, Object.class, 0, v457);
                v329[0] = v293;
                v329[1] = "\u00e7";
                v329[2] = v327;
                if (InternalUtil.class == 0) {
                    // goto LABEL_272;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_272;
                }
                v454 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_272;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_272;
                }
                v454 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_272;
                }
                v335 = NewGlobalRef(v454);
                v454 = sub_46EF4360ED20(a1, 6603, v335);
                // goto LABEL_202;
                // goto LABEL_308;
                v294 = NativeSupport.raw(a1);
            } else {
                v294 = NativeSupport.raw(a1);
            }
            // label LABEL_309:
            v127 = env;
            if ((NativeSupport.raw(a1, v294, Pl.class)) == 0) {
                // goto LABEL_370;
            }
            // goto LABEL_128;
            // goto LABEL_369;
            // label LABEL_308:
            v294 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        v225 = env;
        if (NullPointerException.class == 0) {
            v226 = NativeSupport.raw(a1);
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v226 = NativeSupport.exceptionOccurred();
        // label LABEL_196:
        v48 = env;
        if (Pl.class == 0) {
            // goto LABEL_335;
        }
        if ((NativeSupport.raw(a1, v226, Pl.class)) == 0) {
            if ((v226 instanceof Pl) == 0) {
                // goto LABEL_370;
            }
            // goto LABEL_128;
        }
        // label LABEL_108:
        if (((int)(NativeSupport.raw(6602, v454))) != 0) {
            // goto LABEL_109;
        }
        if (Object.class == 0) {
            // goto LABEL_125;
        }
        if (lookup == 0) {
            // goto LABEL_125;
        }
        v143 = Object.lookup();
        // goto LABEL_125;
        v194 = env;
        v195 = NativeSupport.raw(a1, 3, Class.class, 0);
        v194 = env;
        NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
        v194 = env;
        NativeSupport.raw(a1, v195, 1, String.class);
        v194 = env;
        NativeSupport.raw(a1, v195, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_125;
        }
        v202 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        // goto LABEL_125;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_125;
        }
        v204 = env;
        if (self.findStatic == 0) {
            v144 = NativeSupport.raw(a1);
            // goto LABEL_126;
        }
        v440 = NativeSupport.raw(a1, aBxes);
        v143.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        v209 = env;
        v210 = NativeSupport.raw(a1, 3, Class.class, 0, v440, v202);
        v209 = env;
        NativeSupport.raw(a1, v210, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_188:
            v221 = NativeSupport.exceptionOccurred();
            // goto LABEL_282;
        }
        v215 = env;
        if (Long.TYPE == 0) {
            v221 = NativeSupport.raw(a1);
            // goto LABEL_282;
        }
        v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v210[1] = v217;
        v210[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_188;
        }
        v220 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v209 = env;
        v296 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
        v296[0] = v143;
        v296[1] = "\u00e7";
        v296[2] = v220;
        v454 = InternalUtil.invokeMethodHandle();
        v454 = InternalUtil.spreadOf();
        v302 = NewGlobalRef(v454);
        v454 = sub_46EF4360ED20(a1, 6602, v302);
        // label LABEL_109:
        v129 = env;
        v130 = NativeSupport.raw(a1, 3, Object.class, 0);
        v130[0] = v226;
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_125;
        }
        v136 = Long.valueOf();
        v130[1] = v136;
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        v137 = Long.valueOf();
        v130[2] = v137;
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_125;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_125;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_125;
        }
        v141 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (v141 != 0) {
            Throw();
            // label LABEL_125:
            v144 = NativeSupport.exceptionOccurred();
            // goto LABEL_126;
        }
        v223 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_125;
        v144 = NativeSupport.raw(a1);
        // label LABEL_126:
        v127 = env;
        if ((NativeSupport.raw(a1, v144, Pl.class)) != 0) {
            // label LABEL_128:
            // label LABEL_129:
            if (((int)(NativeSupport.raw(6605, v454))) != 0) {
                // label LABEL_130:
                v147 = new Object[3];
                v147[0] = v144;
                v152 = Long.valueOf();
                v147[1] = v152;
                v153 = Long.valueOf();
                v147[2] = v153;
                v157 = InternalUtil.invokeSpread();
                if (v157 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_262;
                return;
            }
            v159 = Object.lookup();
            return;
            v161 = new Class[3];
            v161[0] = MethodHandles.Lookup.class;
            v161[1] = String.class;
            v161[2] = MethodType.class;
            v168 = MethodType.methodType();
            return;
            v159.findStatic();
            return;
            v173 = new Class[3];
            v173[0] = Object.class;
            v173[1] = Long.TYPE;
            v173[2] = Long.TYPE;
            v182 = MethodType.methodType();
            v184 = new Object[3];
            v184[0] = v159;
            v184[1] = "\u00e7";
            v184[2] = v182;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v454);
            // label LABEL_169:
            v454 = sub_46EF4360ED20(a1, 6605, v190);
            // goto LABEL_130;
        }
        // label LABEL_370:
        Throw(v144);
        return;
        // label LABEL_369:
        NativeSupport.raw(a1);
        // goto LABEL_370;
        // goto LABEL_308;
        // goto LABEL_188;
        v221 = NativeSupport.raw(a1);
        // label LABEL_282:
        if ((v221 instanceof Pl) != 0) {
            // goto LABEL_129;
        }
        // label LABEL_422:
        Throw(v221);
        return;
        // goto LABEL_387;
        // label LABEL_265:
        v144 = NativeSupport.raw(a1);
        // goto LABEL_126;
        // goto LABEL_80;
        // label LABEL_105:
        v91 = NativeSupport.raw(a1);
        // goto LABEL_106;
    }

    // native EA: 0x46ef4269ece0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean b(Object[] arg0) {
            byte v11;
            long v14;
            long v20;
            long v25;
            long v26;
            long v27;
            long v31;
            int v33;
            long v35;
            byte v36;
            long v38;
            byte v39;
            long v42;
            long v44;
            long v47;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v81;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v100;
            byte v102;
            long v103;
            long v106;
            long v107;
            long v113;
            long v114;
            long v118;
            long v120;
            long v121;
            long v123;
            long v125;
            long v126;
            long v129;
            long v133;
            long v135;
            long v140;
            long v141;
            long v146;
            long v148;
            long v152;
            long v153;
            long v155;
            long v158;
            long v162;
            long v164;
            long v169;
            long v170;
            long v175;
            long v177;
            long v181;
            long v182;
            long v185;
            long v186;
            long v192;
            long v193;
            long v197;
            long v199;
            long v200;
            long v202;
            long v204;
            long v205;
            byte v207;
            long v210;
            long v214;
            long v219;
            long v220;
            long v224;
            long v227;
            long v229;
            long v231;
            long v232;
            long v235;
            long v239;
            long v241;
            long v247;
            long v253;
            long v256;
            long v258;
            long v264;
            long v267;
            long v273;
            long v274;
            long v278;
            long v281;
            long v284;
            long v288;
            long v290;
            long v295;
            long v296;
            long v301;
            long v303;
            long v307;
            long v308;
            long v311;
            long v317;
            long v318;
            long v322;
            long v325;
            long v327;
            long v334;
            long v339;
            long v342;
            long v350;
            long v352;
            long v358;
            long v360;
            long v362;
            long v365;
            long v371;
            long v372;
            long v377;
            long v379;
            long v386;
            long v391;
            long v394;
            long v402;
            long v404;
            long v410;
            long v412;
            long v413;
            long v419;
            long v420;
            long v424;
            byte v426;
            long v428;
            long v430;
            long v433;
            long v436;
            long v440;
            long v446;
            long v451;
            long v455;
            long v457;
            long v463;
            long v465;
            long v468;
            long v469;
            long v473;
            long v475;
            long v477;
            long v484;
            long v493;
            long v500;
            long v503;
            long v505;
            long v511;
            long v513;
            long v515;
            long v521;
            long v524;
            long v530;
            long v533;
            long v539;
            long v542;
            long v545;
            long v547;
            long v554;
            long v559;
            long v568;
            long v570;
            long v576;
            long v578;
            long v583;
            long v584;
            long v586;
            long v588;
            long v590;
            long v602;
            long v603;
            long v604;

        if (arg0 == 0) {
            // goto LABEL_279;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_280;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_245;
        }
        if (arg0[1] == 0) {
            // goto LABEL_279;
        }
        v14 = arg0[1].longValue();
        if (((int)(NativeSupport.raw(6612, v602))) == 0) {
            v42 = Object.lookup();
            return false;
            v44 = new Class[3];
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v42.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v42;
            v70[1] = "\u00e7";
            v70[2] = v68;
            v602 = InternalUtil.invokeMethodHandle();
            v602 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v602);
            v602 = sub_46EF4360ED20(a1, 6612, v76);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = v14 ^ x7.a;
        v27 = Long.valueOf();
        v20[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v33 = v31.intValue();
        if (self == 0) {
            v35 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_69;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
        }
        if (x7.class == 0) {
            // label LABEL_68:
            v78 = NativeSupport.exceptionOccurred();
            // goto LABEL_70;
        }
        v35 = env;
        if (self.w == 0) {
            // label LABEL_69:
            v78 = NativeSupport.raw(a1);
            // label LABEL_70:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_539;
            }
            if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                // goto LABEL_540;
            }
            if (((int)(NativeSupport.raw(6614, v602))) != 0) {
                // label LABEL_73:
                v83 = env;
                if (Object.class != 0) {
                    v84 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v84[0] = v78;
                    v90 = Long.valueOf();
                    v84[1] = v90;
                    v91 = Long.valueOf();
                    v84[2] = v91;
                    v95 = InternalUtil.invokeSpread();
                    v97 = env;
                    if (NativeSupport.hasException()) {
                        v98 = NativeSupport.raw(a1);
                        // label LABEL_88:
                        v81 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_539;
                        }
                        v102 = NativeSupport.raw(a1, v98, Pl.class);
                        // goto LABEL_90;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v95 != 0) {
                            Throw(v95);
                        } else {
                            v468 = env;
                            if (NullPointerException.class == 0) {
                                v98 = NativeSupport.raw(a1);
                                // goto LABEL_88;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_87:
                    v98 = NativeSupport.exceptionOccurred();
                    // goto LABEL_88;
                    v103 = NativeSupport.exceptionOccurred();
                } else {
                    v103 = NativeSupport.raw(a1);
                }
                v81 = env;
                if (Pl.class == 0) {
                    // goto LABEL_539;
                }
                if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                    // goto LABEL_540;
                }
                // label LABEL_96:
                if (((int)(NativeSupport.raw(6616, v602))) != 0) {
                    // goto LABEL_97;
                }
                if (Object.class == 0) {
                    // goto LABEL_111;
                }
                if (lookup == 0) {
                    // goto LABEL_111;
                }
                v123 = Object.lookup();
                // goto LABEL_111;
                v106 = env;
                if (Class.class == 0) {
                    // goto LABEL_151;
                }
                v155 = NativeSupport.raw(a1, 3, Class.class, 0);
                v106 = env;
                // label LABEL_151:
                v121 = NativeSupport.raw(a1);
                // goto LABEL_152;
                NativeSupport.raw(a1, v155, 2, v158);
                if (methodType == 0) {
                    // goto LABEL_111;
                }
                v162 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                // goto LABEL_111;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_111;
                }
                v164 = env;
                if (self.findStatic == 0) {
                    v121 = NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                v588 = NativeSupport.raw(a1, aBxes);
                v123.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                v169 = env;
                v170 = NativeSupport.raw(a1, 3, Class.class, 0, v588, v162, MethodHandles.Lookup.class);
                v169 = env;
                NativeSupport.raw(a1, v170, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_150:
                    v182 = NativeSupport.exceptionOccurred();
                    // goto LABEL_482;
                }
                v175 = env;
                if (Long.TYPE == 0) {
                    v182 = NativeSupport.raw(a1);
                    // goto LABEL_482;
                }
                v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v170[1] = v177;
                v170[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_150;
                }
                v181 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_150;
                }
                v169 = env;
                v524 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
                v524[0] = v123;
                v524[1] = "\u00e7";
                v524[2] = v181;
                v602 = InternalUtil.invokeMethodHandle();
                v602 = InternalUtil.spreadOf();
                v530 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 6616, v530);
                // label LABEL_97:
                v106 = env;
                v107 = NativeSupport.raw(a1, 3, Object.class, 0);
                v107[0] = v103;
                v113 = Long.valueOf();
                v107[1] = v113;
                v114 = Long.valueOf();
                v107[2] = v114;
                v118 = InternalUtil.invokeSpread();
                v120 = env;
                if (NativeSupport.hasException()) {
                    v121 = NativeSupport.raw(a1);
                    // label LABEL_152:
                    v81 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_539;
                    }
                    if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
                        // goto LABEL_540;
                    }
                    // goto LABEL_154;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v118 != 0) {
                        Throw(v118);
                    } else {
                        v473 = env;
                        if (NullPointerException.class == 0) {
                            v121 = NativeSupport.raw(a1);
                            // goto LABEL_152;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_111:
                v121 = NativeSupport.exceptionOccurred();
                // goto LABEL_152;
                // goto LABEL_151;
                // goto LABEL_150;
                v182 = NativeSupport.raw(a1);
                // label LABEL_482:
                if ((v182 instanceof Pl) == 0) {
                    // goto LABEL_540;
                }
                // goto LABEL_154;
            }
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v100 = Object.lookup();
            // goto LABEL_87;
            v125 = env;
            if (Class.class == 0) {
                // goto LABEL_131;
            }
            v126 = NativeSupport.raw(a1, 3, Class.class, 0);
            v125 = env;
            // label LABEL_131:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_88;
            NativeSupport.raw(a1, v126, 2, v129);
            if (methodType == 0) {
                // goto LABEL_87;
            }
            v133 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v135 = env;
            if (self.findStatic == 0) {
                v98 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            v586 = NativeSupport.raw(a1, aBxes);
            v100.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            v140 = env;
            v141 = NativeSupport.raw(a1, 3, Class.class, 0, v586, v133, MethodHandles.Lookup.class, v602);
            v140 = env;
            NativeSupport.raw(a1, v141, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_130;
            }
            v146 = env;
            if (Long.TYPE == 0) {
                v153 = NativeSupport.raw(a1);
                // goto LABEL_471;
            }
            v148 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v141[1] = v148;
            v141[2] = Long.TYPE;
            // label LABEL_130:
            // label LABEL_471:
            v102 = v153 instanceof Pl;
            // label LABEL_90:
            if (v102 == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_96;
            v140 = env;
            v515 = NativeSupport.raw(a1, 3, Object.class, 0, v141);
            v515[0] = v100;
            v515[1] = "\u00e7";
            v515[2] = v152;
            v602 = InternalUtil.invokeMethodHandle();
            v602 = InternalUtil.spreadOf();
            v521 = NewGlobalRef(v602);
            v602 = sub_46EF4360ED20(a1, 6614, v521);
            // goto LABEL_73;
            // goto LABEL_130;
            v153 = NativeSupport.raw(a1);
            // goto LABEL_471;
        }
        v36 = NativeSupport.raw(a1, self, self.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if ((v33 != 0) || (v36 != 0)) {
            return false;
        }
        if (v26 < 0x94FAA77A11299271) {
            // label LABEL_32:
            // goto LABEL_33;
            v38 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_317;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_33:
            v38 = env;
            v39 = NativeSupport.raw(a1, self, self.g);
            if (v39 != 0) {
                return false;
            }
            // goto LABEL_37;
            // goto LABEL_313;
            // label LABEL_317:
            v360 = NativeSupport.raw(a1);
            // goto LABEL_318;
            // label LABEL_313:
            v360 = NativeSupport.exceptionOccurred();
            // label LABEL_318:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_539;
            }
            if ((NativeSupport.raw(a1, v360, Pl.class)) == 0) {
                // goto LABEL_540;
            }
            if (((int)(NativeSupport.raw(6624, v602))) == 0) {
                v377 = Object.lookup();
                return false;
                v379 = new Class[3];
                v379[0] = MethodHandles.Lookup.class;
                v379[1] = String.class;
                v379[2] = MethodType.class;
                v386 = MethodType.methodType();
                return false;
                v377.findStatic();
                return false;
                v391 = new Class[3];
                v394 = env;
                NativeSupport.raw(a1, v391, 0, Object.class);
                v391[1] = Long.TYPE;
                v391[2] = Long.TYPE;
                v402 = MethodType.methodType();
                v404 = new Object[3];
                v404[0] = v377;
                v404[1] = "\u00e7";
                v404[2] = v402;
                v602 = InternalUtil.invokeMethodHandle();
                v602 = InternalUtil.spreadOf();
                v410 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 6624, v410);
            }
            v365 = new Object[3];
            v365[0] = v360;
            v371 = Long.valueOf();
            v365[1] = v371;
            v372 = Long.valueOf();
            v365[2] = v372;
            // label LABEL_327:
            v322 = InternalUtil.invokeSpread();
            // label LABEL_278:
            if (v322 == 0) {
                // goto LABEL_279;
            }
            // goto LABEL_425;
            return false;
        }
        if (self == 0) {
            v204 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_407;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
        }
        if (x7.class == 0) {
            // goto LABEL_316;
        }
        v204 = env;
        if (self.L == 0) {
            // label LABEL_407:
            v362 = NativeSupport.raw(a1);
            // goto LABEL_408;
        }
        v205 = NativeSupport.raw(a1, self, self.L);
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (v26 < 2) {
            // goto LABEL_176;
        }
        if (((int)(NativeSupport.raw(6618, v602))) != 0) {
            // label LABEL_360:
            v412 = env;
            v413 = NativeSupport.raw(a1, 3, Object.class, 0);
            v413[0] = v205;
            v419 = Long.valueOf();
            v413[1] = v419;
            v420 = Long.valueOf();
            v413[2] = v420;
            v424 = InternalUtil.invokeSpread();
            v426 = v424.booleanValue();
            if (v426 == 0) {
                // label LABEL_37:
                if (arg0.length <= 0) {
                    // goto LABEL_3;
                }
                // label LABEL_176:
                v207 = arg0[0] instanceof Float;
                if (v207 != 0) {
                    if (arg0[0] != 0) {
                        arg0[0].floatValue();
                        if (((int)(NativeSupport.raw(6625, v602))) == 0) {
                            v475 = Object.lookup();
                            return false;
                            v477 = new Class[3];
                            v477[0] = MethodHandles.Lookup.class;
                            v477[1] = String.class;
                            v477[2] = MethodType.class;
                            v484 = MethodType.methodType();
                            return false;
                            v475.findStatic();
                            v493 = new Class[3];
                            v493[0] = Float.TYPE;
                            v500 = GetStaticObjectField(Long.class);
                            v493[1] = v500;
                            v493[2] = Long.TYPE;
                            v503 = MethodType.methodType();
                            v505 = new Object[3];
                            v505[0] = v475;
                            v505[1] = "\u00e7";
                            v505[2] = v503;
                            v602 = InternalUtil.invokeMethodHandle();
                            v602 = InternalUtil.spreadOf();
                            v511 = NewGlobalRef(v602);
                            v602 = sub_46EF4360ED20(a1, 6625, v511);
                        }
                        v210 = new Object[3];
                        v214 = Float.valueOf();
                        v210[0] = v214;
                        v219 = Long.valueOf();
                        v210[1] = v219;
                        v220 = Long.valueOf();
                        v210[2] = v220;
                        v224 = InternalUtil.invokeSpread();
                        v224.floatValue();
                        if (self == 0) {
                            v227 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_498;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_497;
                            }
                        }
                        if (x7.class == 0) {
                            // goto LABEL_497;
                        }
                        v227 = env;
                        v603 = NativeSupport.raw(a1, self, self.V);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_497;
                        }
                        if (((int)(NativeSupport.raw(6628, v602))) != 0) {
                            // goto LABEL_231;
                        }
                        // label LABEL_497:
                        v542 = NativeSupport.exceptionOccurred();
                        // goto LABEL_501;
                        v231 = env;
                        if (Class.class == 0) {
                            // goto LABEL_500;
                        }
                        v232 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v231 = env;
                        // label LABEL_500:
                        v542 = NativeSupport.raw(a1);
                        // label LABEL_501:
                        v81 = env;
                        if ((NativeSupport.raw(a1, v542, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(6629, v602))) == 0) {
                                v545 = Object.lookup();
                                return false;
                                v547 = new Class[3];
                                v547[0] = MethodHandles.Lookup.class;
                                v547[1] = String.class;
                                v547[2] = MethodType.class;
                                v554 = MethodType.methodType();
                                return false;
                                v604 = v545.findStatic();
                                return false;
                                v559 = new Class[3];
                                v559[0] = Object.class;
                                v559[1] = Long.TYPE;
                                v559[2] = Long.TYPE;
                                v568 = MethodType.methodType();
                                v570 = new Object[3];
                                v570[0] = v545;
                                v570[1] = "\u00e7";
                                v570[2] = v568;
                                v602 = InternalUtil.invokeMethodHandle();
                                v602 = InternalUtil.spreadOf();
                                v576 = NewGlobalRef(v602);
                                v602 = sub_46EF4360ED20(a1, 6629, v576);
                            }
                            v578 = new Object[3];
                            v578[0] = v542;
                            v583 = Long.valueOf();
                            v578[1] = v583;
                            v584 = Long.valueOf();
                            v578[2] = v584;
                            // goto LABEL_327;
                        }
                        // label LABEL_540:
                        v469 = env;
                        // goto LABEL_541;
                        // label LABEL_539:
                        NativeSupport.raw(a1);
                        // goto LABEL_540;
                        NativeSupport.raw(a1, v232, 2, v235);
                        if (methodType == 0) {
                            // goto LABEL_497;
                        }
                        v239 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_497;
                        }
                        // goto LABEL_497;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_497;
                        }
                        v241 = env;
                        if (self.findStatic == 0) {
                            v542 = NativeSupport.raw(a1);
                            // goto LABEL_501;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v604 = v229.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_497;
                        }
                        if (Float.class == 0) {
                            // goto LABEL_497;
                        }
                        v227 = env;
                        NativeSupport.raw(a1, Float.class, Float.TYPE);
                        v231 = env;
                        if (Class.class == 0) {
                            // goto LABEL_500;
                        }
                        v247 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v231 = env;
                        if (Object.class == 0) {
                            // goto LABEL_500;
                        }
                        NativeSupport.raw(a1, v247, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_497;
                        }
                        v227 = env;
                        v253 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v247[1] = v253;
                        v247[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_497;
                        }
                        v256 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_497;
                        }
                        v231 = env;
                        v258 = NativeSupport.raw(a1, 3, Object.class, 0, v247, v239);
                        v258[0] = v229;
                        v258[1] = "\u00cb";
                        v258[2] = v256;
                        v602 = InternalUtil.invokeMethodHandle();
                        v602 = InternalUtil.spreadOf();
                        v264 = NewGlobalRef(v602);
                        v602 = sub_46EF4360ED20(a1, 6628, v264);
                        // label LABEL_231:
                        v231 = env;
                        v267 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v267[0] = v542;
                        v273 = Long.valueOf();
                        v267[1] = v273;
                        v274 = Long.valueOf();
                        v267[2] = v274;
                        v278 = InternalUtil.invokeSpread();
                        v278.floatValue();
                        return false;
                        // goto LABEL_497;
                        // goto LABEL_500;
                        // goto LABEL_497;
                        // goto LABEL_500;
                        // label LABEL_498:
                        v542 = NativeSupport.raw(a1);
                        // goto LABEL_501;
                        return false;
                    }
                    // label LABEL_279:
                    // label LABEL_280:
                    return false;
                }
                // label LABEL_245:
                // goto LABEL_280;
            }
            // goto LABEL_32;
            // goto LABEL_316;
            // goto LABEL_416;
        }
        // label LABEL_316:
        v362 = NativeSupport.exceptionOccurred();
        // goto LABEL_408;
        v412 = env;
        if (Class.class == 0) {
            // goto LABEL_416;
        }
        v430 = NativeSupport.raw(a1, 3, Class.class, 0);
        v412 = env;
        // label LABEL_416:
        v362 = NativeSupport.raw(a1);
        // goto LABEL_408;
        NativeSupport.raw(a1, v542, 2, v433);
        if (methodType == 0) {
            // goto LABEL_316;
        }
        v436 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (x7.class == 0) {
            // goto LABEL_316;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_316;
        }
        v440 = env;
        NativeSupport.raw(a1, aBxes);
        v428.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (Boolean.class == 0) {
            // goto LABEL_316;
        }
        v204 = env;
        v604 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v412 = env;
        if (Class.class == 0) {
            // goto LABEL_416;
        }
        v446 = NativeSupport.raw(a1, 3, Class.class, 0);
        v412 = env;
        if (Object.class == 0) {
            // goto LABEL_416;
        }
        NativeSupport.raw(a1, v446, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_316;
        }
        v204 = env;
        v451 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v446[1] = v451;
        v446[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_316;
        }
        v455 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        v412 = env;
        v457 = NativeSupport.raw(a1, 3, Object.class, 0, v446, v436);
        v457[0] = v428;
        v457[1] = "\u00cb";
        v457[2] = v455;
        v602 = InternalUtil.invokeMethodHandle();
        v602 = InternalUtil.spreadOf();
        v463 = NewGlobalRef(v602);
        v602 = sub_46EF4360ED20(a1, 6618, v463);
        // goto LABEL_360;
        // goto LABEL_316;
        // goto LABEL_416;
        // goto LABEL_407;
        v362 = NativeSupport.raw(a1);
        // label LABEL_408:
        v465 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_540;
        }
        if ((NativeSupport.raw(a1, v362, Pl.class)) == 0) {
            if ((v362 instanceof Pl) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_268;
        }
        // label LABEL_154:
        if (((int)(NativeSupport.raw(6620, v602))) != 0) {
            // goto LABEL_155;
        }
        if (Object.class == 0) {
            // goto LABEL_169;
        }
        if (lookup == 0) {
            // goto LABEL_169;
        }
        v202 = Object.lookup();
        // goto LABEL_169;
        v185 = env;
        if (Class.class == 0) {
            // goto LABEL_265;
        }
        v281 = NativeSupport.raw(a1, 3, Class.class, 0);
        v185 = env;
        // label LABEL_265:
        v200 = NativeSupport.raw(a1);
        // goto LABEL_266;
        NativeSupport.raw(a1, v281, 2, v284);
        if (methodType == 0) {
            // goto LABEL_169;
        }
        v288 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_169;
        }
        // goto LABEL_169;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_169;
        }
        v290 = env;
        if (self.findStatic == 0) {
            v200 = NativeSupport.raw(a1);
            // goto LABEL_266;
        }
        v590 = NativeSupport.raw(a1, aBxes);
        v202.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_169;
        }
        if (Pl.class == 0) {
            // label LABEL_424:
            v322 = NativeSupport.exceptionOccurred();
            // label LABEL_425:
            v469 = env;
            // label LABEL_541:
            NativeSupport.raw(a1, v322);
            return false;
        }
        v295 = env;
        v296 = NativeSupport.raw(a1, 3, Class.class, 0, v590, v288, MethodHandles.Lookup.class);
        v295 = env;
        NativeSupport.raw(a1, v296, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_264:
            v308 = NativeSupport.exceptionOccurred();
            // goto LABEL_492;
        }
        v301 = env;
        if (Long.TYPE == 0) {
            v308 = NativeSupport.raw(a1);
            // goto LABEL_492;
        }
        v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v296[1] = v303;
        v296[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_264;
        }
        v307 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_264;
        }
        v295 = env;
        v533 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
        v533[0] = v202;
        v533[1] = "\u00e7";
        v533[2] = v307;
        v602 = InternalUtil.invokeMethodHandle();
        v602 = InternalUtil.spreadOf();
        v539 = NewGlobalRef(v602);
        v602 = sub_46EF4360ED20(a1, 6620, v539);
        // label LABEL_155:
        v185 = env;
        v186 = NativeSupport.raw(a1, 3, Object.class, 0);
        v186[0] = v362;
        v192 = Long.valueOf();
        v186[1] = v192;
        v193 = Long.valueOf();
        v186[2] = v193;
        v197 = InternalUtil.invokeSpread();
        v199 = env;
        if (NativeSupport.hasException()) {
            v200 = NativeSupport.raw(a1);
            // label LABEL_266:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_539;
            }
            if ((NativeSupport.raw(a1, v200, Pl.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_268;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v197 != 0) {
                Throw(v197);
            } else {
                v513 = env;
                if (NullPointerException.class == 0) {
                    v200 = NativeSupport.raw(a1);
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_169:
        v200 = NativeSupport.exceptionOccurred();
        // goto LABEL_266;
        // goto LABEL_265;
        // goto LABEL_264;
        v308 = NativeSupport.raw(a1);
        // label LABEL_492:
        if ((v308 instanceof Pl) == 0) {
            // goto LABEL_540;
        }
        // label LABEL_268:
        if (((int)(NativeSupport.raw(6622, v602))) == 0) {
            v325 = Object.lookup();
            return false;
            v327 = new Class[3];
            v327[0] = MethodHandles.Lookup.class;
            v327[1] = String.class;
            v327[2] = MethodType.class;
            v334 = MethodType.methodType();
            return false;
            v325.findStatic();
            return false;
            v339 = new Class[3];
            v342 = env;
            NativeSupport.raw(a1, v339, 0, Object.class);
            v339[1] = Long.TYPE;
            v339[2] = Long.TYPE;
            v350 = MethodType.methodType();
            v352 = new Object[3];
            v352[0] = v325;
            v352[1] = "\u00e7";
            v352[2] = v350;
            v602 = InternalUtil.invokeMethodHandle();
            v602 = InternalUtil.spreadOf();
            v358 = NewGlobalRef(v602);
            v602 = sub_46EF4360ED20(a1, 6622, v358);
        }
        v311 = new Object[3];
        v311[0] = v308;
        v317 = Long.valueOf();
        v311[1] = v317;
        v318 = Long.valueOf();
        v311[2] = v318;
        v322 = InternalUtil.invokeSpread();
        // goto LABEL_278;
    }

    // native EA: 0x46ef426a5260  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean W(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetBooleanField, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, SetObjectArrayElement
        return false;
    }

    // native EA: 0x46ef426b7220  (([Ljava/lang/Object;)La/C01;)
    // lift confidence: low
    private C01 J(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v32;
            long v36;
            long v39;
            long v44;
            long v45;
            long v49;
            long v56;
            long v58;
            long v61;
            long v67;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v93;
            long v95;
            long v104;
            long v111;
            long v113;
            long v119;
            long v122;
            long v125;
            long v133;
            long v140;
            long v146;
            long v149;
            long v153;
            long v155;
            long v157;
            long v160;
            long v165;
            long v171;
            long v174;
            long v183;
            long v185;
            long v189;
            long v200;
            long v201;
            long v202;
            long v205;
            long v206;
            long v207;

        if (arg0 == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 0) {
            // goto LABEL_48;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_47;
        }
        if (arg0[0] == 0) {
            // label LABEL_44:
            // goto LABEL_48;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(6632, v200))) == 0) {
            v56 = Object.lookup();
            return null;
            v58 = new Class[3];
            v61 = env;
            NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v67 = MethodType.methodType();
            v201 = v56.findStatic();
            return null;
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v56;
            v81[1] = "\u00e7";
            v81[2] = v79;
            v200 = InternalUtil.invokeMethodHandle();
            v200 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(a1, 6632, v87);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(6633, v200))) == 0) {
            v201 = Object.lookup();
            v93 = env;
            v202 = NativeSupport.raw(a1, Boolean.class);
            v95 = new Class[1];
            v95[0] = Object.class;
            v205 = MethodType.methodType();
            v104 = new Class[2];
            v104[0] = Long.TYPE;
            v111 = env;
            NativeSupport.raw(a1, v104, 1);
            v113 = MethodType.methodType();
            v207 = MethodHandleNatives.linkMethodHandleConstant();
            v119 = new Class[1];
            v119[0] = Pg.class;
            v206 = MethodType.methodType();
            return null;
            v122 = new Class[6];
            v125 = env;
            NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
            v122[1] = String.class;
            v122[2] = MethodType.class;
            v122[3] = MethodType.class;
            v122[4] = MethodHandle.class;
            v122[5] = MethodType.class;
            v133 = MethodType.methodType();
            v201 = v201.findStatic();
            return null;
            v140 = new Class[2];
            v140[0] = x7.class;
            v140[1] = Long.TYPE;
            v146 = MethodType.methodType();
            v149 = new Object[6];
            v149[0] = v201;
            v149[1] = "test";
            v149[2] = v146;
            v149[3] = v205;
            v149[4] = v207;
            v149[5] = v206;
            v200 = InternalUtil.invokeMethodHandle();
            v200 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(a1, 6633, v153);
        }
        v27 = new Object[2];
        v27[0] = self;
        v32 = Long.valueOf();
        v27[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(6635, v200))) == 0) {
            v155 = Object.lookup();
            return null;
            v157 = new Class[3];
            v160 = env;
            NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v165 = MethodType.methodType();
            v202 = v155.findStatic();
            return null;
            v171 = new Class[4];
            v171[0] = Object.class;
            v174 = env;
            NativeSupport.raw(a1, v171, 1, Object.class);
            v171[2] = Long.TYPE;
            v171[3] = Long.TYPE;
            v183 = MethodType.methodType();
            v185 = new Object[3];
            v185[0] = v155;
            v185[1] = "\u00cb";
            v185[2] = v183;
            v200 = InternalUtil.invokeMethodHandle();
            v200 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(a1, 6635, v189);
        }
        v39 = new Object[4];
        v39[0] = v25;
        v39[1] = v36;
        v44 = Long.valueOf();
        v39[2] = v44;
        v45 = Long.valueOf();
        v39[3] = v45;
        v49 = InternalUtil.invokeSpread();
        if ((C01.class != 0) && ((v49 instanceof C01) == 0)) {
            // label LABEL_47:
            // label LABEL_48:
        }
    }

    // native EA: 0x46ef426b9320  ((JLa/Pg;)Z)
    // lift confidence: low
    private boolean J(long arg0, Pg arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v25;
            long v31;
            long v32;
            long v36;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v54;
            long v56;
            long v59;
            long v65;
            long v67;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v93;
            long v96;
            long v101;
            long v104;
            long v107;
            long v115;
            long v117;
            long v121;
            long v123;
            long v125;
            long v132;
            long v136;
            long v139;
            long v143;
            long v146;
            long v149;
            long v151;
            long v157;
            long v158;
            long v160;
            long v163;
            long v177;
            long v179;
            long v192;
            byte v211;
            long v213;
            long v214;
            long v217;
            long v223;
            long v224;
            long v228;
            long v232;
            byte v233;
            byte v236;
            long v238;
            long v243;
            long v245;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            long v261;
            long v262;
            long v264;
            long v266;
            long v267;
            long v269;
            long v273;
            long v274;
            long v275;
            long v277;
            long v284;
            long v286;
            long v291;
            long v292;
            long v297;
            long v299;
            long v303;
            long v304;
            long v307;
            long v313;
            long v314;
            long v318;
            long v320;
            long v322;
            long v329;
            long v334;
            long v337;
            long v345;
            long v347;
            long v353;
            long v355;
            long v356;
            long v360;
            long v362;
            long v367;
            long v368;
            long v375;
            long v377;
            long v381;
            long v385;
            long v388;
            long v391;
            long v393;
            long v399;
            long v403;
            long v405;
            long v410;
            byte v412;
            long v413;
            long v415;
            long v417;
            long v424;
            long v432;
            long v433;
            long v438;
            long v441;
            long v444;
            long v450;
            long v512;
            long v518;
            long v524;
            long v527;
            long v531;
            long v532;
            long v539;
            long v540;
            long v542;

        if (((int)(NativeSupport.raw(6637, v539))) == 0) {
            v56 = Object.lookup();
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v65 = env;
            NativeSupport.raw(a1, v59, 2, MethodType.class);
            v67 = MethodType.methodType();
            v56.findStatic();
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v56;
            v84[1] = "\u00e7";
            v84[2] = v82;
            v539 = InternalUtil.invokeMethodHandle();
            v539 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 6637, v90);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.intValue();
        if (((int)(NativeSupport.raw(6638, v539))) == 0) {
            v540 = Object.lookup();
            return false;
            v93 = new Class[3];
            v96 = env;
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v101 = MethodType.methodType();
            return false;
            v542 = v540.findStatic();
            return false;
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, Object.class);
            v104[1] = Long.TYPE;
            v104[2] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v540;
            v117[1] = "\u00cb";
            v117[2] = v115;
            v539 = InternalUtil.invokeMethodHandle();
            v539 = InternalUtil.spreadOf();
            v121 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 6638, v121);
        }
        v25 = new Object[3];
        v25[0] = arg1;
        v31 = Long.valueOf();
        v25[1] = v31;
        v32 = Long.valueOf();
        v25[2] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v23 == 0) {
            // goto LABEL_185;
        }
        if (((int)(NativeSupport.raw(6639, v539))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_97;
            }
            if (lookup == 0) {
                // goto LABEL_97;
            }
            v123 = Object.lookup();
            // goto LABEL_97;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_122;
            }
            v125 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_122;
            }
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_122;
            }
            NativeSupport.raw(a1, v125, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_122;
            }
            NativeSupport.raw(a1, v125, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_97;
            }
            v132 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (x7.class == 0) {
                // goto LABEL_97;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_97;
            }
            v136 = env;
            v524 = NativeSupport.raw(a1, aBxes);
            v540 = v123.findStatic();
            // goto LABEL_97;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_122;
            }
            v139 = NativeSupport.raw(a1, 2, Class.class, 0, v524, v132, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            v143 = env;
            if (Long.TYPE == 0) {
                // label LABEL_163:
                v54 = NativeSupport.raw(a1);
                // goto LABEL_123;
            }
            v146 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v139[0] = v146;
            v139[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_97;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v39 = env;
            if (Object.class == 0) {
                // label LABEL_122:
                v54 = NativeSupport.raw(a1);
                // goto LABEL_123;
            }
            v151 = NativeSupport.raw(a1, 3, Object.class, 0, v139);
            v151[0] = v123;
            v151[1] = aWd;
            v151[2] = v149;
            if (InternalUtil.class == 0) {
                // goto LABEL_97;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_97;
            }
            v539 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_97;
            }
            v539 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v157 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 6639, v157);
        }
        v39 = env;
        v40 = NativeSupport.raw(a1, 2, Object.class, 0, v25);
        v46 = Long.valueOf();
        v40[0] = v46;
        v47 = Long.valueOf();
        v40[1] = v47;
        v51 = InternalUtil.invokeSpread();
        v53 = env;
        if (NativeSupport.hasException()) {
            v54 = NativeSupport.raw(a1);
            // goto LABEL_123;
        }
        v211 = NativeSupport.raw(a1);
        v143 = env;
        if (v211 != 0) {
            // goto LABEL_163;
        }
        if ((NativeSupport.raw(a1, v36, v51)) != 0) {
            return false;
        }
        if (self == 0) {
            v213 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_433;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
            }
        }
        if (x7.class == 0) {
            // goto LABEL_142;
        }
        v213 = env;
        v214 = NativeSupport.raw(a1, self, self.J);
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (((int)(NativeSupport.raw(6644, v539))) != 0) {
            // label LABEL_173:
            v163 = env;
            if (Object.class == 0) {
                // goto LABEL_383;
            }
            v217 = NativeSupport.raw(a1, 3, Object.class, 0);
            v217[0] = v214;
            if (Long.class == 0) {
                // goto LABEL_142;
            }
            if (Long.class == 0) {
                // goto LABEL_142;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_142;
            }
            v223 = Long.valueOf();
            v217[1] = v223;
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
            }
            v224 = Long.valueOf();
            v217[2] = v224;
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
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
            v228 = InternalUtil.invokeSpread();
            v177 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_142;
            }
            // label LABEL_185:
            v232 = env;
            v233 = NativeSupport.raw(a1, v228, Boolean.class);
            if (v233 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_197;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_197;
                }
                if (v228 != 0) {
                    v236 = v228.booleanValue();
                    if (NativeSupport.hasException()) {
                        v158 = NativeSupport.exceptionOccurred();
                        v238 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_399;
                        }
                        if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                            // goto LABEL_400;
                        }
                        // goto LABEL_201;
                    }
                    if (v236 == 0) {
                        return false;
                    }
                    if (((int)(NativeSupport.raw(6648, v539))) != 0) {
                        // goto LABEL_220;
                    }
                    // label LABEL_294:
                    v356 = NativeSupport.exceptionOccurred();
                    // goto LABEL_295;
                    v367 = env;
                    if (Class.class == 0) {
                        // goto LABEL_331;
                    }
                    v368 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v367 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_331;
                    }
                    NativeSupport.raw(a1, v368, 0, MethodHandles.Lookup.class);
                    v367 = env;
                    if (String.class == 0) {
                        // goto LABEL_331;
                    }
                    NativeSupport.raw(a1, v368, 1, String.class);
                    v367 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_331;
                    }
                    NativeSupport.raw(a1, v368, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_294;
                    }
                    v375 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_294;
                    }
                    // goto LABEL_294;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_294;
                    }
                    v377 = env;
                    if (self.findStatic != 0) {
                        v531 = NativeSupport.raw(a1, aBxes);
                        v540 = v355.findStatic();
                        // goto LABEL_294;
                        v367 = env;
                        if (Class.class == 0) {
                            // label LABEL_331:
                            v356 = NativeSupport.raw(a1);
                            // goto LABEL_295;
                        }
                        v381 = NativeSupport.raw(a1, 2, Class.class, 0, v531, v375, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // goto LABEL_294;
                        }
                        v385 = env;
                        v388 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v381[0] = v388;
                        v381[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_294;
                        }
                        v391 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_294;
                        }
                        v367 = env;
                        v393 = NativeSupport.raw(a1, 3, Object.class, 0, v381);
                        v393[0] = v355;
                        v393[1] = aWd;
                        v393[2] = v391;
                        v539 = InternalUtil.invokeMethodHandle();
                        v539 = InternalUtil.spreadOf();
                        v399 = NewGlobalRef(v539);
                        v539 = sub_46EF4360ED20(a1, 6648, v399);
                        // label LABEL_220:
                        v266 = env;
                        if (Object.class == 0) {
                            v275 = NativeSupport.raw(a1);
                            // goto LABEL_301;
                        }
                        v267 = NativeSupport.raw(a1, 2, Object.class, 0);
                        // label LABEL_226:
                        v275 = NativeSupport.exceptionOccurred();
                        // goto LABEL_301;
                        v273 = v269.method();
                        v267[0] = v273;
                        v274 = InternalUtil.class.method();
                        v267[1] = v274;
                        v403 = InternalUtil.invokeSpread();
                        v405 = env;
                        if (NativeSupport.hasException()) {
                            v275 = NativeSupport.raw(a1);
                        } else {
                            v412 = NativeSupport.raw(a1);
                            v413 = env;
                            if (v412 == 0) {
                                NativeSupport.raw(a1, v36, v403);
                                return false;
                            }
                            v275 = NativeSupport.raw(a1);
                        }
                        // label LABEL_301:
                        v360 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_262;
                        }
                        if ((NativeSupport.raw(a1, v275, Pl.class)) == 0) {
                            v362 = env;
                            // goto LABEL_304;
                        }
                        // label LABEL_201:
                        if (((int)(NativeSupport.raw(6650, v539))) != 0) {
                            // goto LABEL_202;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_216;
                        }
                        if (lookup == 0) {
                            // goto LABEL_216;
                        }
                        v264 = Object.lookup();
                        // goto LABEL_216;
                        v247 = env;
                        if (Class.class == 0) {
                            // goto LABEL_246;
                        }
                        v277 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v247 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_246;
                        }
                        NativeSupport.raw(a1, v277, 0, MethodHandles.Lookup.class);
                        v247 = env;
                        if (String.class == 0) {
                            // goto LABEL_246;
                        }
                        NativeSupport.raw(a1, v277, 1, String.class);
                        v247 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_246;
                        }
                        NativeSupport.raw(a1, v277, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_216;
                        }
                        v284 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_216;
                        }
                        // goto LABEL_216;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_216;
                        }
                        v286 = env;
                        if (self.findStatic == 0) {
                            v262 = NativeSupport.raw(a1);
                            // goto LABEL_247;
                        }
                        v527 = NativeSupport.raw(a1, aBxes);
                        v264.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_216:
                            v262 = NativeSupport.exceptionOccurred();
                            // goto LABEL_247;
                        }
                        if (Pl.class == 0) {
                            v318 = NativeSupport.exceptionOccurred();
                            // goto LABEL_260;
                        }
                        v291 = env;
                        v292 = NativeSupport.raw(a1, 3, Class.class, 0, v527, v284, MethodHandles.Lookup.class);
                        v291 = env;
                        NativeSupport.raw(a1, v292, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_245;
                        }
                        v297 = env;
                        if (Long.TYPE == 0) {
                            v304 = NativeSupport.raw(a1);
                            // goto LABEL_456;
                        }
                        v299 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v292[1] = v299;
                        v292[2] = Long.TYPE;
                        // label LABEL_245:
                        // label LABEL_456:
                        v362 = env;
                        // label LABEL_304:
                        if ((NativeSupport.raw(a1, v304, Pl.class)) != 0) {
                            // label LABEL_249:
                            if (((int)(NativeSupport.raw(6652, v539))) == 0) {
                                v320 = Object.lookup();
                                return false;
                                v322 = new Class[3];
                                v322[0] = MethodHandles.Lookup.class;
                                v322[1] = String.class;
                                v322[2] = MethodType.class;
                                v329 = MethodType.methodType();
                                return false;
                                v320.findStatic();
                                return false;
                                v334 = new Class[3];
                                v337 = env;
                                NativeSupport.raw(a1, v334, 0, Object.class);
                                v334[1] = Long.TYPE;
                                v334[2] = Long.TYPE;
                                v345 = MethodType.methodType();
                                v347 = new Object[3];
                                v347[0] = v320;
                                v347[1] = "\u00e7";
                                v347[2] = v345;
                                v539 = InternalUtil.invokeMethodHandle();
                                v539 = InternalUtil.spreadOf();
                                v353 = NewGlobalRef(v539);
                                v539 = sub_46EF4360ED20(a1, 6652, v353);
                            }
                            v307 = new Object[3];
                            v307[0] = v304;
                            v313 = Long.valueOf();
                            v307[1] = v313;
                            v314 = Long.valueOf();
                            v307[2] = v314;
                            v318 = InternalUtil.invokeSpread();
                            if (v318 == 0) {
                                // goto LABEL_431;
                            }
                            // label LABEL_260:
                            Throw(v318);
                            return false;
                        }
                        // label LABEL_262:
                        Throw(v304);
                        return false;
                        v291 = env;
                        v512 = NativeSupport.raw(a1, 3, Object.class, 0, v292);
                        v512[0] = v264;
                        v512[1] = "\u00e7";
                        v512[2] = v303;
                        v539 = InternalUtil.invokeMethodHandle();
                        v539 = InternalUtil.spreadOf();
                        v518 = NewGlobalRef(v539);
                        v539 = sub_46EF4360ED20(a1, 6650, v518);
                        // label LABEL_202:
                        v247 = env;
                        v248 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v248[0] = v304;
                        if (Long.class == 0) {
                            // goto LABEL_216;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_216;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_216;
                        }
                        v254 = Long.valueOf();
                        v248[1] = v254;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_216;
                        }
                        v255 = Long.valueOf();
                        v248[2] = v255;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_216;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_216;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_216;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_216;
                        }
                        v259 = InternalUtil.invokeSpread();
                        v261 = env;
                        if (NativeSupport.hasException()) {
                            v262 = NativeSupport.raw(a1);
                            // goto LABEL_247;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_216;
                        }
                        if (v259 != 0) {
                            Throw(v259);
                            // goto LABEL_216;
                        }
                        v410 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_216;
                        v262 = NativeSupport.raw(a1);
                        // label LABEL_247:
                        v245 = env;
                        if ((NativeSupport.raw(a1, v262, Pl.class)) != 0) {
                            // goto LABEL_249;
                        }
                        // goto LABEL_262;
                        // label LABEL_261:
                        NativeSupport.raw(a1);
                        // goto LABEL_262;
                        // label LABEL_246:
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_247;
                        // goto LABEL_245;
                        v304 = NativeSupport.raw(a1);
                        // goto LABEL_456;
                        // goto LABEL_226;
                        // goto LABEL_294;
                        // goto LABEL_294;
                        // goto LABEL_331;
                        v356 = NativeSupport.raw(a1);
                    } else {
                        v356 = NativeSupport.raw(a1);
                    }
                    // label LABEL_295:
                    v160 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_299;
                    }
                    if ((NativeSupport.raw(a1, v356, Pl.class)) == 0) {
                        if ((v356 instanceof Pl) == 0) {
                            // goto LABEL_400;
                        }
                        // goto LABEL_249;
                    }
                    // goto LABEL_201;
                }
        }
            v232 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_197:
            v243 = NativeSupport.exceptionOccurred();
            // label LABEL_199:
            v245 = env;
            if (Pl.class == 0) {
                // goto LABEL_261;
            }
            if ((NativeSupport.raw(a1, v243, Pl.class)) == 0) {
                // goto LABEL_262;
            }
            // goto LABEL_201;
            v243 = NativeSupport.raw(a1);
            // goto LABEL_199;
        }
        if (Object.class == 0) {
            // goto LABEL_142;
        }
        if (lookup == 0) {
            // goto LABEL_142;
        }
        v415 = Object.lookup();
        // goto LABEL_142;
        v163 = env;
        if (Class.class == 0) {
            // goto LABEL_383;
        }
        v417 = NativeSupport.raw(a1, 3, Class.class, 0);
        v163 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_383;
        }
        NativeSupport.raw(a1, v417, 0, MethodHandles.Lookup.class);
        v163 = env;
        if (String.class == 0) {
            // goto LABEL_383;
        }
        NativeSupport.raw(a1, v417, 1, String.class);
        v163 = env;
        if (MethodType.class == 0) {
            // goto LABEL_383;
        }
        NativeSupport.raw(a1, v417, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_142;
        }
        v424 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (x7.class == 0) {
            // goto LABEL_142;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_142;
        }
        v192 = env;
        if (self.findStatic == 0) {
            // goto LABEL_432;
        }
        v532 = NativeSupport.raw(a1, aBxes);
        v540 = v415.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (Object.class == 0) {
            // goto LABEL_142;
        }
        v163 = env;
        if (Class.class == 0) {
            // label LABEL_383:
            // label LABEL_384:
            v179 = NativeSupport.raw(a1);
            // goto LABEL_385;
        }
        v432 = NativeSupport.raw(a1, 3, Class.class, 0, v532, v424, MethodHandles.Lookup.class);
        v433 = env;
        NativeSupport.raw(a1, v432, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_142;
        }
        v213 = env;
        v438 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v432[1] = v438;
        v432[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_142;
        }
        v441 = MethodType.methodType();
        v163 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        v444 = NativeSupport.raw(a1, 3, Object.class, 0, v432);
        v444[0] = v415;
        v444[1] = "\u00cb";
        v444[2] = v441;
        if (InternalUtil.class == 0) {
            // goto LABEL_142;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_142;
        }
        v539 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_142;
        }
        v539 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        v450 = NewGlobalRef(v539);
        v539 = sub_46EF4360ED20(a1, 6644, v450);
        // goto LABEL_173;
        // label LABEL_433:
        v179 = NativeSupport.raw(a1);
        // label LABEL_385:
        v238 = env;
        if ((NativeSupport.raw(a1, v179, Pl.class)) != 0) {
            // goto LABEL_387;
        }
        // goto LABEL_400;
        // label LABEL_399:
        NativeSupport.raw(a1);
        // goto LABEL_400;
        // label LABEL_97:
        v54 = NativeSupport.exceptionOccurred();
        // goto LABEL_123;
        // goto LABEL_122;
    }

    // native EA: 0x46ef426be8d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void J(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck
        return;
    }

    // native EA: 0x46ef426cf3a0  ((J)Z)
    // lift confidence: low
    private boolean j(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v48;
            long v53;
            long v54;
            long v58;
            int v60;
            long v66;
            long v67;
            long v68;
            long v72;
            long v75;
            long v77;
            long v84;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v111;
            long v113;
            long v119;
            long v124;
            long v130;
            long v133;
            long v135;
            long v139;
            long v141;
            long v143;
            long v149;
            long v154;
            long v157;
            long v165;
            long v167;
            long v171;
            long v173;
            long v175;
            long v181;
            long v189;
            long v196;
            long v199;
            long v201;
            long v205;
            long v206;
            long v208;
            long v211;
            long v213;
            long v214;
            long v220;
            long v221;
            long v225;
            long v227;
            long v228;
            long v230;
            long v233;
            long v237;
            long v239;
            long v245;
            long v246;
            long v251;
            long v253;
            long v256;
            long v258;
            long v264;
            long v268;
            long v270;
            long v272;
            long v276;
            long v277;
            long v283;
            long v284;
            long v288;
            long v290;
            long v291;
            long v293;
            long v296;
            long v300;
            long v302;
            long v308;
            long v309;
            long v314;
            long v316;
            long v319;
            long v321;
            long v327;
            long v330;
            long v332;
            long v339;
            int v340;
            long v344;
            long v347;
            long v351;
            long v352;
            long v358;
            long v359;
            long v363;
            long v365;
            long v367;
            long v374;
            long v376;
            long v382;
            long v383;
            long v388;
            long v390;
            long v393;
            long v395;
            long v401;
            long v402;
            long v403;
            long v404;
            long v406;
            long v408;
            long v413;
            long v415;
            long v422;
            long v427;
            long v436;
            long v438;
            long v444;
            long v447;
            long v451;
            long v453;
            long v460;
            long v465;
            long v474;
            long v476;
            long v483;
            long v488;
            long v489;
            long v493;
            long v494;
            long v503;
            long v505;
            long v507;
            long v514;
            long v515;
            Object[] v516 = new Object[5];
            long v518;
            long v519;

        v9 = x7.a ^ arg0;
        if (((int)(NativeSupport.raw(6688, v514))) == 0) {
            v75 = Object.lookup();
            return false;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v84 = MethodType.methodType();
            v75.findStatic();
            v92 = new Class[2];
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v75;
            v103[1] = "\u00e7";
            v103[2] = v101;
            v514 = InternalUtil.invokeMethodHandle();
            v514 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v514);
            v514 = sub_46EF4360ED20(a1, 6688, v109);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v515 = v21.intValue();
        if (((int)(NativeSupport.raw(6689, v514))) == 0) {
            v111 = Object.lookup();
            return false;
            v113 = new Class[3];
            v113[0] = MethodHandles.Lookup.class;
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v119 = MethodType.methodType();
            return false;
            v519 = v111.findStatic();
            return false;
            v124 = new Class[2];
            v130 = GetStaticObjectField(Long.class);
            v124[0] = v130;
            v124[1] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v111;
            v135[1] = aWd;
            v135[2] = v133;
            v514 = InternalUtil.invokeMethodHandle();
            v514 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v514);
            v514 = sub_46EF4360ED20(a1, 6689, v139);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(6690, v514))) == 0) {
            v141 = Object.lookup();
            return false;
            v143 = new Class[3];
            v143[0] = MethodHandles.Lookup.class;
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v149 = MethodType.methodType();
            return false;
            v141.findStatic();
            return false;
            v154 = new Class[3];
            v157 = env;
            NativeSupport.raw(a1, v154, 0, Object.class);
            v154[1] = Long.TYPE;
            v154[2] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v141;
            v167[1] = "\u00cb";
            v167[2] = v165;
            v514 = InternalUtil.invokeMethodHandle();
            v514 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v514);
            v514 = sub_46EF4360ED20(a1, 6690, v171);
        }
        v36 = new Object[3];
        v36[0] = v34;
        v41 = Long.valueOf();
        v36[1] = v41;
        v42 = Long.valueOf();
        v36[2] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(6692, v514))) == 0) {
            v173 = Object.lookup();
            return false;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v181 = MethodType.methodType();
            return false;
            v173.findStatic();
            v189 = new Class[3];
            v189[0] = Object.class;
            v196 = GetStaticObjectField(Long.class);
            v189[1] = v196;
            v189[2] = Long.TYPE;
            v199 = MethodType.methodType();
            v201 = new Object[3];
            v201[0] = v173;
            v201[1] = "\u00e7";
            v201[2] = v199;
            v514 = InternalUtil.invokeMethodHandle();
            v514 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v514);
            v514 = sub_46EF4360ED20(a1, 6692, v205);
        }
        v48 = new Object[3];
        v48[0] = v46;
        v53 = Long.valueOf();
        v48[1] = v53;
        v54 = Long.valueOf();
        v48[2] = v54;
        v58 = InternalUtil.invokeSpread();
        v60 = v58.floatValue();
        if (Object.class == 0) {
            // goto LABEL_180;
        }
        // goto LABEL_180;
        if (Long.class == 0) {
            // goto LABEL_180;
        }
        if (Long.class == 0) {
            // goto LABEL_180;
        }
        v66 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        v67 = NativeSupport.raw(a1, Long.class, Long.valueOf);
        // [invalid target] v9 ^ 0xEF9C711EE86[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        v68 = v58.floatValue();
        if (Float.class == 0) {
            // goto LABEL_180;
        }
        if (Float.class == 0) {
            // goto LABEL_180;
        }
        v66 = env;
        v72 = NativeSupport.raw(a1, Float.class, Float.valueOf, stack+2);
        if ((v58.floatValue()) != 0) {
            v58.floatValue()[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (x7.class == 0) {
                // goto LABEL_180;
            }
            if (self.b == 0) {
                // goto LABEL_180;
            }
            v515 = self.b(v58.floatValue());
            if ((v515 != 0) || (((int)v515) != 0)) {
                return false;
            }
            if (v9 > 0) {
                if (self == 0) {
                    v268 = env;
                    if (NullPointerException.class == 0) {
                        v270 = NativeSupport.raw(a1);
                        // goto LABEL_296;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                }
                // label LABEL_239:
                v270 = NativeSupport.exceptionOccurred();
                // label LABEL_296:
                v332 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_386:
                    // goto LABEL_465;
                }
                if ((NativeSupport.raw(a1, v270, Pl.class)) == 0) {
                    if ((v270 instanceof Pl) == 0) {
                        // goto LABEL_465;
                    }
                    // goto LABEL_383;
                }
                // goto LABEL_292;
                if (((int)self) == 0) {
                    return false;
                }
            }
            if (Object.class == 0) {
                // goto LABEL_376;
            }
            // goto LABEL_376;
            if (Float.class == 0) {
                // goto LABEL_376;
            }
            if (Float.class == 0) {
                // goto LABEL_376;
            }
            v339 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            v340 = NativeSupport.raw(a1, Float.class, Float.valueOf, stack+3);
            if (v60 == 0) {
                // label LABEL_374:
                v406 = env;
                if (NullPointerException.class == 0) {
                    v404 = NativeSupport.raw(a1);
                    // label LABEL_421:
                    v211 = env;
                    if ((NativeSupport.raw(a1, v404, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(6698, v514))) == 0) {
                            v451 = Object.lookup();
                            return false;
                            v453 = new Class[3];
                            v453[0] = MethodHandles.Lookup.class;
                            v453[1] = String.class;
                            v453[2] = MethodType.class;
                            v460 = MethodType.methodType();
                            return false;
                            v451.findStatic();
                            return false;
                            v465 = new Class[3];
                            v465[0] = Object.class;
                            v465[1] = Long.TYPE;
                            v465[2] = Long.TYPE;
                            v474 = MethodType.methodType();
                            v476 = new Object[3];
                            v476[0] = v451;
                            v476[1] = "\u00e7";
                            v476[2] = v474;
                            v514 = InternalUtil.invokeMethodHandle();
                            v514 = InternalUtil.spreadOf();
                            v444 = NewGlobalRef(v514);
                            // label LABEL_452:
                            v514 = sub_46EF4360ED20(a1, 6698, v444);
                        }
                        // label LABEL_453:
                        v483 = new Object[3];
                        v483[0] = v404;
                        v488 = Long.valueOf();
                        v483[1] = v488;
                        v489 = Long.valueOf();
                        v483[2] = v489;
                        v493 = InternalUtil.invokeSpread();
                        if (v493 == 0) {
                            return false;
                        }
                        v494 = env;
                        // label LABEL_466:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // goto LABEL_465;
                    // label LABEL_464:
                    NativeSupport.raw(a1);
                    // goto LABEL_465;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_376:
                v404 = NativeSupport.exceptionOccurred();
                // goto LABEL_421;
            }
            v60[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            if (Long.class == 0) {
                // goto LABEL_376;
            }
            if (Long.class == 0) {
                // goto LABEL_376;
            }
            v339 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            v344 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            0x2EBD220FEF70B474[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            if (x7.class == 0) {
                // goto LABEL_376;
            }
            if (self.W == 0) {
                // goto LABEL_376;
            }
            if (v493 != 0) {
                v515 = v493.W(0x2EBD220FEF70B474);
                return false;
                // goto LABEL_376;
            }
            // goto LABEL_374;
            v404 = NativeSupport.raw(a1);
            // goto LABEL_421;
            // goto LABEL_180;
        }
        v208 = env;
        if (NullPointerException.class == 0) {
            v206 = NativeSupport.raw(a1);
            // label LABEL_181:
            v211 = env;
            if (Pl.class == 0) {
                // goto LABEL_464;
            }
            if ((NativeSupport.raw(a1, v206, Pl.class)) == 0) {
                // goto LABEL_465;
            }
            if (((int)(NativeSupport.raw(6693, v514))) != 0) {
                // label LABEL_184:
                v213 = env;
                v214 = NativeSupport.raw(a1, 3, Object.class, 0);
                v214[0] = v206;
                v220 = Long.valueOf();
                v214[1] = v220;
                v221 = Long.valueOf();
                v214[2] = v221;
                v225 = InternalUtil.invokeSpread();
                if (v225 != 0) {
                    Throw();
                } else {
                    v272 = env;
                    if (NullPointerException.class == 0) {
                        v228 = NativeSupport.raw(a1);
                        // goto LABEL_227;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_200;
                // goto LABEL_226;
            }
            // label LABEL_200:
            v228 = NativeSupport.exceptionOccurred();
            // label LABEL_227:
            v211 = env;
            if (Pl.class == 0) {
                // goto LABEL_464;
            }
            if ((NativeSupport.raw(a1, v228, Pl.class)) == 0) {
                // goto LABEL_465;
            }
            // goto LABEL_246;
            v213 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v230 = NativeSupport.raw(a1, 3, Class.class, 0);
            v213 = env;
            // label LABEL_226:
            v228 = NativeSupport.raw(a1);
            // goto LABEL_227;
            NativeSupport.raw(a1, v230, 2, v233);
            if (methodType == 0) {
                // goto LABEL_200;
            }
            v237 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            // goto LABEL_200;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            v239 = env;
            if (self.findStatic == 0) {
                v228 = NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            v503 = NativeSupport.raw(a1, aBxes);
            v518 = v227.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            if (Pl.class == 0) {
                // goto LABEL_385;
            }
            v245 = env;
            v246 = NativeSupport.raw(a1, 3, Class.class, 0, v503, v237, MethodHandles.Lookup.class);
            v245 = env;
            NativeSupport.raw(a1, v246, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            v251 = env;
            if (Long.TYPE == 0) {
                v264 = NativeSupport.raw(a1);
                // goto LABEL_244;
            }
            v253 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v246[1] = v253;
            v246[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_225;
            }
            v256 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            v245 = env;
            v258 = NativeSupport.raw(a1, 3, Object.class, 0, v246);
            v258[0] = v227;
            v258[1] = "\u00e7";
            v258[2] = v256;
            v514 = InternalUtil.invokeMethodHandle();
            v514 = InternalUtil.spreadOf();
            v330 = NewGlobalRef(v514);
            v514 = sub_46EF4360ED20(a1, 6693, v330);
            // goto LABEL_184;
            // label LABEL_225:
            v264 = NativeSupport.exceptionOccurred();
            // label LABEL_244:
            if ((v264 instanceof Pl) == 0) {
                // goto LABEL_471;
            }
            // label LABEL_246:
            if (((int)(NativeSupport.raw(6694, v514))) != 0) {
                // goto LABEL_247;
            }
            // label LABEL_263:
            v291 = NativeSupport.exceptionOccurred();
            // label LABEL_290:
            v211 = env;
            if (Pl.class == 0) {
                // goto LABEL_464;
            }
            if ((NativeSupport.raw(a1, v291, Pl.class)) == 0) {
                // goto LABEL_465;
            }
            // label LABEL_292:
            // goto LABEL_327;
            v276 = env;
            if (Class.class == 0) {
                // goto LABEL_289;
            }
            v293 = NativeSupport.raw(a1, 3, Class.class, 0);
            v276 = env;
            // label LABEL_289:
            v291 = NativeSupport.raw(a1);
            // goto LABEL_290;
            NativeSupport.raw(a1, v293, 2, v296);
            if (methodType == 0) {
                // goto LABEL_263;
            }
            v300 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_263;
            }
            // goto LABEL_263;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_263;
            }
            v302 = env;
            if (self.findStatic == 0) {
                v291 = NativeSupport.raw(a1);
                // goto LABEL_290;
            }
            v505 = NativeSupport.raw(a1, aBxes);
            v290.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_263;
            }
            v308 = env;
            v309 = NativeSupport.raw(a1, 3, Class.class, 0, v505, v300, MethodHandles.Lookup.class);
            v308 = env;
            NativeSupport.raw(a1, v309, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_288;
            }
            v314 = env;
            if (Long.TYPE == 0) {
                v327 = NativeSupport.raw(a1);
                // goto LABEL_325;
            }
            v316 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v309[1] = v316;
            v309[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_288;
            }
            v319 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_288;
            }
            v308 = env;
            v321 = NativeSupport.raw(a1, 3, Object.class, 0, v309);
            v321[0] = v290;
            v321[1] = "\u00e7";
            v321[2] = v319;
            v514 = InternalUtil.invokeMethodHandle();
            v514 = InternalUtil.spreadOf();
            v403 = NewGlobalRef(v514);
            v514 = sub_46EF4360ED20(a1, 6694, v403);
            // label LABEL_247:
            v276 = env;
            v277 = NativeSupport.raw(a1, 3, Object.class, 0);
            v277[0] = v291;
            v283 = Long.valueOf();
            v277[1] = v283;
            v284 = Long.valueOf();
            v277[2] = v284;
            v288 = InternalUtil.invokeSpread();
            if (v288 != 0) {
                Throw();
            } else {
                v347 = env;
                if (NullPointerException.class == 0) {
                    v291 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_263;
            // goto LABEL_289;
            // label LABEL_288:
            v327 = NativeSupport.exceptionOccurred();
            // label LABEL_325:
            if ((v327 instanceof Pl) == 0) {
                // goto LABEL_471;
            }
            // label LABEL_327:
            if (((int)(NativeSupport.raw(6695, v514))) != 0) {
                // goto LABEL_328;
            }
            if (Object.class == 0) {
                // goto LABEL_380;
            }
            if (lookup == 0) {
                // goto LABEL_380;
            }
            v365 = Object.lookup();
            // goto LABEL_380;
            v351 = env;
            if (Class.class == 0) {
                // goto LABEL_369;
            }
            v367 = NativeSupport.raw(a1, 3, Class.class, 0);
            v351 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, v367, 0, MethodHandles.Lookup.class);
            v351 = env;
            if (String.class == 0) {
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, v367, 1, String.class);
            v351 = env;
            if (MethodType.class == 0) {
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, v367, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_380;
            }
            v374 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_380;
            }
            // goto LABEL_380;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_380;
            }
            v376 = env;
            if (self.findStatic == 0) {
                v402 = NativeSupport.raw(a1);
                // goto LABEL_381;
            }
            v507 = NativeSupport.raw(a1, aBxes);
            v365.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_380;
            }
            v382 = env;
            v383 = NativeSupport.raw(a1, 3, Class.class, 0, v507, v374, MethodHandles.Lookup.class);
            v382 = env;
            NativeSupport.raw(a1, v383, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_368;
            }
            v388 = env;
            if (Long.TYPE == 0) {
                v401 = NativeSupport.raw(a1);
                // label LABEL_388:
                if ((v401 instanceof Pl) != 0) {
                    // goto LABEL_390;
                }
                // label LABEL_471:
                v494 = env;
                // goto LABEL_466;
            }
            v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v383[1] = v390;
            v383[2] = Long.TYPE;
            // label LABEL_368:
            // goto LABEL_388;
            v382 = env;
            v395 = NativeSupport.raw(a1, 3, Object.class, 0, v383);
            v395[0] = v365;
            v395[1] = "\u00e7";
            v395[2] = v393;
            v514 = InternalUtil.invokeMethodHandle();
            v514 = InternalUtil.spreadOf();
            v447 = NewGlobalRef(v514);
            v514 = sub_46EF4360ED20(a1, 6695, v447);
            // label LABEL_328:
            v351 = env;
            v352 = NativeSupport.raw(a1, 3, Object.class, 0);
            v352[0] = v401;
            if (Long.class == 0) {
                // goto LABEL_380;
            }
            if (Long.class == 0) {
                // goto LABEL_380;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_380;
            }
            v358 = Long.valueOf();
            v352[1] = v358;
            if (NativeSupport.hasException()) {
                // goto LABEL_380;
            }
            v359 = Long.valueOf();
            v352[2] = v359;
            if (NativeSupport.hasException()) {
                // goto LABEL_380;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_380;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_380;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_380;
            }
            v363 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_380;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_380;
            }
            if (v363 != 0) {
                Throw();
                // label LABEL_380:
                v402 = NativeSupport.exceptionOccurred();
                // goto LABEL_381;
            }
            v408 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_380;
            v402 = NativeSupport.raw(a1);
            // label LABEL_381:
            v211 = env;
            if ((NativeSupport.raw(a1, v402, Pl.class)) != 0) {
                // label LABEL_383:
                // label LABEL_390:
                if (((int)(NativeSupport.raw(6696, v514))) != 0) {
                    // goto LABEL_453;
                }
                v413 = Object.lookup();
                return false;
                v415 = new Class[3];
                v415[0] = MethodHandles.Lookup.class;
                v415[1] = String.class;
                v415[2] = MethodType.class;
                v422 = MethodType.methodType();
                return false;
                v413.findStatic();
                return false;
                v427 = new Class[3];
                v427[0] = Object.class;
                v427[1] = Long.TYPE;
                v427[2] = Long.TYPE;
                v436 = MethodType.methodType();
                v438 = new Object[3];
                v438[0] = v413;
                v438[1] = "\u00e7";
                v438[2] = v436;
                v514 = InternalUtil.invokeMethodHandle();
                v514 = InternalUtil.spreadOf();
                v444 = NewGlobalRef(v514);
                // goto LABEL_452;
            }
            // label LABEL_465:
            v494 = env;
            // goto LABEL_466;
            // goto LABEL_464;
            // label LABEL_369:
            v402 = NativeSupport.raw(a1);
            // goto LABEL_381;
            // goto LABEL_368;
            v401 = NativeSupport.raw(a1);
            // goto LABEL_388;
            // goto LABEL_385;
            v327 = NativeSupport.raw(a1);
            // goto LABEL_325;
            // label LABEL_385:
            NativeSupport.exceptionOccurred();
            // goto LABEL_386;
            v264 = NativeSupport.raw(a1);
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_180:
        v206 = NativeSupport.exceptionOccurred();
        // goto LABEL_181;
        v206 = NativeSupport.raw(a1);
        // goto LABEL_181;
    }

    // native EA: 0x46ef426d4e10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void y(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            long v48;
            int v49;
            boolean v51;
            long v53;
            long v54;
            long v58;
            long v62;
            long v66;
            long v69;
            long v78;
            long v80;
            long v87;
            long v95;
            long v101;
            long v104;
            long v106;
            long v112;
            long v113;
            long v115;
            long v116;
            long v117;
            long v119;
            long v121;
            long v123;
            long v124;
            long v130;
            long v131;
            long v135;
            long v137;
            long v138;
            long v140;
            long v142;
            long v143;
            long v149;
            long v151;
            long v157;
            long v159;
            long v165;
            long v169;
            long v171;
            long v177;
            long v179;
            long v186;
            long v188;
            long v194;
            long v195;
            long v200;
            long v202;
            long v205;
            long v206;
            byte v209;
            long v213;
            long v217;
            long v222;
            long v223;
            long v227;
            long v232;
            long v234;
            long v240;
            long v248;
            long v257;
            long v259;
            long v265;
            long v267;
            long v272;
            long v273;
            long v277;
            long v279;
            int v280;
            long v282;
            long v286;
            long v290;
            long v294;
            long v297;
            long v321;
            long v323;
            long v324;
            long v330;
            long v332;
            long v336;
            long v341;
            long v343;
            long v346;
            long v348;
            long v354;
            long v356;
            long v362;
            long v363;
            long v367;
            long v370;
            long v375;
            long v376;
            long v378;
            long v384;
            long v388;
            long v390;
            long v397;
            long v406;
            long v411;
            long v413;
            long v415;
            long v421;
            long v424;
            long v429;
            long v430;
            long v434;
            long v436;
            long v438;
            long v445;
            long v450;
            long v459;
            long v461;
            long v467;
            long v472;
            long v475;
            long v480;
            long v481;
            long v485;
            long v488;
            long v495;
            long v497;
            long v505;
            long v510;
            long v512;
            long v514;
            long v520;
            long v523;
            long v528;
            long v529;
            long v533;
            long v535;
            long v537;
            long v544;
            long v549;
            long v558;
            long v560;
            long v566;
            long v568;
            long v570;
            long v577;
            long v582;
            long v591;
            long v593;
            long v599;
            long v601;
            long v603;
            long v605;
            long v612;
            long v622;
            long v631;
            long v633;
            long v639;
            long v642;
            long v643;
            long v645;
            long v648;
            long v650;
            long v651;
            long v657;
            long v659;
            long v665;
            long v667;
            long v673;
            long v676;
            long v678;
            long v684;
            long v686;
            long v692;
            long v693;
            long v697;
            long v702;
            long v704;
            long v705;
            long v712;
            long v714;
            long v722;
            long v727;
            long v729;
            long v731;
            long v737;
            long v741;
            long v743;
            long v744;
            long v747;
            long v751;
            long v753;
            long v759;
            long v760;
            long v765;
            long v767;
            long v770;
            long v772;
            long v778;
            byte v779;
            long v781;
            long v782;
            long v784;
            long v788;
            long v792;
            long v796;
            long v799;
            long v801;
            long v804;
            long v806;
            long v807;
            long v810;
            long v814;
            long v816;
            long v822;
            long v823;
            long v828;
            long v830;
            long v833;
            long v835;
            long v841;
            long v842;
            long v844;
            long v850;
            long v851;
            long v855;
            long v858;
            long v860;
            long v867;
            long v872;
            long v881;
            long v883;
            long v896;
            long v899;
            long v901;
            long v902;
            long v905;
            long v909;
            long v911;
            long v917;
            long v918;
            long v923;
            long v925;
            long v928;
            long v930;
            long v936;
            long v937;
            long v939;
            long v945;
            long v946;
            long v950;
            long v952;
            long v953;
            long v956;
            long v958;
            long v965;
            long v970;
            long v979;
            long v981;
            long v987;
            long v989;
            long v994;
            long v995;
            long v999;
            long v1000;
            long v1002;
            long v1008;
            long v1009;
            long v1013;
            long v1015;
            long v1018;
            long v1023;
            long v1025;
            long v1029;
            long v1031;
            long v1034;
            long v1046;
            long v1047;
            long v1048;
            long v1049;
            int v1050;
            long v1052;

        v1048.m256i_i64[0] = arg0;
        v1048.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v1048.m256i_i64[0] = arg0[1];
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (v1048.m256i_i64[0] == 0) {
            // goto LABEL_892;
        }
        v1048.m256i_i64[0] = v1048.m256i_i64[0].longValue();
        v17 = x7.a ^ v1048.m256i_i64[0];
        v1048.m256i_i64[1] = 0x1E8CB751B2E6;
        v1050 = v17;
        v1048.m256i_i64[0] = v17;
        if (((int)(NativeSupport.raw(6700, v1046))) == 0) {
            v78 = Object.lookup();
            return;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v87 = MethodType.methodType();
            v78.findStatic();
            *((v1050) + 1) = Integer.TYPE;
            v95 = new Class[2];
            v101 = GetStaticObjectField(Long.class);
            v95[0] = v101;
            v95[1] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v78;
            v106[1] = "\u00e7";
            v106[2] = v104;
            v1046 = InternalUtil.invokeMethodHandle();
            v1046 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v1046);
            v1046 = sub_46EF4360ED20(a1, 6700, v112);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v1047 = v29.intValue();
        if (self == 0) {
            v115 = env;
            if (NullPointerException.class == 0) {
                v113 = NativeSupport.raw(a1);
                // goto LABEL_124;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
        }
        // label LABEL_116:
        v113 = NativeSupport.exceptionOccurred();
        // label LABEL_124:
        v121 = env;
        if (Pl.class == 0) {
            // goto LABEL_880;
        }
        if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
            // goto LABEL_1031;
        }
        // goto LABEL_126;
        v1047 = NativeSupport.getField(self, v32);
        if (NativeSupport.hasException()) {
            // label LABEL_119:
            v116 = NativeSupport.exceptionOccurred();
            // label LABEL_120:
            v119 = env;
            if (Pl.class == 0) {
                // goto LABEL_545;
            }
            if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                // goto LABEL_1031;
            }
            // label LABEL_126:
            v1048.m256i_i64[0] = 0x3639280A4945ACF0;
            v1048.m256i_i64[1] = v1050;
            if (((int)(NativeSupport.raw(6702, v1046))) != 0) {
                // label LABEL_127:
                v123 = env;
                if (Object.class == 0) {
                    // goto LABEL_437;
                }
                v124 = NativeSupport.raw(a1, 3, Object.class, 0);
                v124[0] = v116;
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_143;
                }
                v130 = Long.valueOf();
                v124[1] = v130;
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                v131 = Long.valueOf();
                v124[2] = v131;
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_143;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_143;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_143;
                }
                v135 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (v135 == 0) {
                    // goto LABEL_308;
                }
                Throw();
                // goto LABEL_143;
            }
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            if (lookup == 0) {
                // goto LABEL_143;
            }
            v137 = Object.lookup();
            // goto LABEL_143;
            v123 = env;
            if (Class.class == 0) {
                // goto LABEL_437;
            }
            v179 = NativeSupport.raw(a1, 3, Class.class, 0);
            v123 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v179, 0, MethodHandles.Lookup.class);
            v123 = env;
            if (String.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v179, 1, String.class);
            v123 = env;
            if (MethodType.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v179, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_143;
            }
            v186 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            v188 = env;
            if (self.findStatic == 0) {
                // goto LABEL_482;
            }
            v1023 = NativeSupport.raw(a1, aBxes);
            v137.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Pl.class == 0) {
                v117 = NativeSupport.exceptionOccurred();
                // goto LABEL_1031;
            }
            v194 = env;
            v195 = NativeSupport.raw(a1, 3, Class.class, 0, v1023, v186, MethodHandles.Lookup.class);
            v194 = env;
            NativeSupport.raw(a1, v195, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_191;
            }
            v200 = env;
            if (Long.TYPE == 0) {
                v206 = NativeSupport.raw(a1);
                // goto LABEL_406;
            }
            v202 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v195[1] = v202;
            v195[2] = Long.TYPE;
            // label LABEL_191:
            // label LABEL_406:
            if ((v206 instanceof Pl) == 0) {
                // goto LABEL_408;
            }
            // goto LABEL_441;
            v194 = env;
            v378 = NativeSupport.raw(a1, 3, Object.class, 0, v195);
            v378[0] = v137;
            v378[1] = "\u00e7";
            v378[2] = v205;
            v1046 = InternalUtil.invokeMethodHandle();
            v1046 = InternalUtil.spreadOf();
            v384 = NewGlobalRef(v1046);
            v1046 = sub_46EF4360ED20(a1, 6702, v384);
            // goto LABEL_127;
            // goto LABEL_191;
            v206 = NativeSupport.raw(a1);
            // goto LABEL_406;
        }
        v1048.m256i_i64[0] = 0x363AAC06A7314C3E;
        v1048.m256i_i64[1] = v1050;
        if (((int)(NativeSupport.raw(6701, v1046))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_119;
            }
            if (lookup == 0) {
                // goto LABEL_119;
            }
            v140 = Object.lookup();
            // goto LABEL_119;
            v142 = env;
            v143 = NativeSupport.raw(a1, 3, Class.class, 0);
            v142 = env;
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v142 = env;
            NativeSupport.raw(a1, v143, 1, String.class);
            v142 = env;
            NativeSupport.raw(a1, v143, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_119;
            }
            *((v1050) + 1) = MethodType.methodType;
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            // goto LABEL_119;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_119;
            }
            v151 = env;
            if (self.findStatic == 0) {
                v116 = NativeSupport.raw(a1);
                // goto LABEL_120;
            }
            NativeSupport.raw(a1, aBxes);
            v140.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (Boolean.class == 0) {
                // goto LABEL_119;
            }
            v157 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_271;
            }
            v1052 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v142 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v159 = NativeSupport.raw(a1, 3, Class.class, 0);
            v142 = env;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v159, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            v157 = env;
            if (Long.TYPE == 0) {
                // label LABEL_271:
                v116 = NativeSupport.raw(a1);
                // goto LABEL_120;
            }
            v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v159[1] = v165;
            v159[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_119;
            }
            v169 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v142 = env;
            v171 = NativeSupport.raw(a1, 3, Object.class, 0, v159, v149);
            v171[0] = v140;
            v171[1] = "\u00cb";
            v171[2] = v169;
            if (InternalUtil.class == 0) {
                // goto LABEL_119;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_119;
            }
            v1046 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_119;
            }
            v1046 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v177 = NewGlobalRef(v1046);
            v1046 = sub_46EF4360ED20(a1, 6701, v177);
            // goto LABEL_33;
            // label LABEL_193:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        // label LABEL_33:
        v34 = env;
        if (Object.class == 0) {
            v113 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        v35 = NativeSupport.raw(a1, 3, Object.class, 0);
        v35[0] = v206;
        if (Long.class == 0) {
            // goto LABEL_116;
        }
        if (Long.class == 0) {
            // goto LABEL_116;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_116;
        }
        v41 = Long.valueOf();
        v35[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        v42 = Long.valueOf();
        v35[2] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_116;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_116;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_116;
        }
        v46 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (Boolean.class == 0) {
            // goto LABEL_116;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_116;
        }
        v1047 = (int)(v46.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        v48 = v1050 ^ 0x1E8CB751B2E6;
        if (v1047 != 0) {
            // label LABEL_47:
            *(v1048.m256i_u64[1]) = (long)v1050;
            if (((long)v1050) <= 0) {
                v49 = -(((long)v1050) != 0);
            }
            v1048.m256i_i32[2] = v49;
            if (((long)v1050) <= 0) {
                // goto LABEL_316;
            }
            if (v1047 != 0) {
                // label LABEL_316:
                if (((int)v1047) == v1047) {
                    return;
                }
                v1048.m256i_i64[0] = self;
                if (self == 0) {
                }
                v1048.m256i_i32[0] = v1048.m256i_i64[0].I;
                // label LABEL_321:
                v1048.m256i_i64[1] = v1050 ^ 0x7AB315A86D3C;
                *(v1048.m256i_u64[1]) = *v1048.m256i_i8;
                v1048.m256i_i64[0] = v1048.m256i_i64[2];
                v1048.m256i_i32[4] = 2;
                v1048.m256i_i64[2] = new Object[v1048.m256i_u32[4]];
                if (v1048.m256i_i64[2] == 0) {
                    return;
                }
                *(v1048.m256i_u64[2]) = *(v1048.m256i_u64[1]);
                v1048.m256i_i64[1] = v1048.m256i_i64[3];
                v1048.m256i_i64[2] = v1048.m256i_i64[3];
                v1048.m256i_i64[3] = v1048.m256i_i64[2];
                v1048.m256i_i64[3] = Boolean.valueOf(v1048.m256i_u64[3]);
                v1049 = 1;
                v1048.m256i_i64[3] = v1049;
                if (v1048.m256i_i64[2] == 0) {
                    // goto LABEL_892;
                }
                v1048.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v1048.m256i_u64[1]) = *v1048.m256i_i8;
                v1048.m256i_i64[0] = v1048.m256i_i64[2];
                *(v1048.m256i_u64[2]) = *(v1048.m256i_u64[1]);
                v1048.m256i_i64[1] = v1048.m256i_i64[3];
                v1048.m256i_i64[2] = Long.valueOf(v1048.m256i_u64[2]);
                v1048.m256i_i32[6] = 0;
                v1048.m256i_i64[2] = v1048.m256i_i64[3];
                v1048.m256i_i64[3] = v1048.m256i_i64[2];
                v1048.m256i_i64[1][0] = /*value unresolved*/ null;
                if (self == 0) {
                    // goto LABEL_892;
                }
                v1047 = self.P(v1048);
                *((v1050) + 1) = v1047;
                if ((((long)v1050) >= 0xB0998B3A8F4BFB8D) && (v1047 != 0)) {
                    // goto LABEL_882;
                }
                v1048.m256i_i64[0] = 0xD3200EABB30707B4;
                if (((long)v1050) < 0xD3200EABB30707B4) {
                    // goto LABEL_702;
                }
                *v1048.m256i_i8 = v1050 ^ 0x39B496B79997;
                if (self != 0) {
                    v1047 = self.J(v1048);
                    if (((int)v1047) == 0) {
                        // goto LABEL_701;
                    }
                    v1047 = *((v1050) + 1);
                    if ((((long)v1050) <= 0) || (v1047 != 0)) {
                        // goto LABEL_651;
                    }
                    v1048.m256i_i64[0] = 0x3624B3984238724F;
                    v1048.m256i_i64[1] = v1050;
                    if (((int)(NativeSupport.raw(6714, v1046))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_392;
                        }
                        if (lookup == 0) {
                            // goto LABEL_392;
                        }
                        v321 = Object.lookup();
                        // goto LABEL_392;
                        v323 = env;
                        if (Class.class == 0) {
                            // goto LABEL_643;
                        }
                        v324 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v323 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v324, 0, MethodHandles.Lookup.class);
                        v323 = env;
                        if (String.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v324, 1, String.class);
                        v323 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v324, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_392;
                        }
                        v330 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_392;
                        }
                        // goto LABEL_392;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_392;
                        }
                        v332 = env;
                        if (self.findStatic == 0) {
                            v370 = NativeSupport.raw(a1);
                            // goto LABEL_645;
                        }
                        v1025 = NativeSupport.raw(a1, aBxes);
                        v1052 = v321.findStatic();
                        // goto LABEL_392;
                        v323 = env;
                        if (Class.class == 0) {
                            // goto LABEL_643;
                        }
                        v336 = NativeSupport.raw(a1, 3, Class.class, 0, v1025, v330, MethodHandles.Lookup.class, v1046);
                        v323 = env;
                        if (Object.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v336, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_392;
                        }
                        v341 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_644;
                        }
                        v343 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v336[1] = v343;
                        v336[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_392;
                        }
                        v346 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_392;
                        }
                        v323 = env;
                        if (Object.class == 0) {
                            // label LABEL_643:
                            v370 = NativeSupport.raw(a1);
                            // goto LABEL_645;
                        }
                        v348 = NativeSupport.raw(a1, 3, Object.class, 0, v336);
                        v348[0] = v321;
                        v348[1] = "\u00cb";
                        v348[2] = v346;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_392;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_392;
                        }
                        v1046 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_392;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_392;
                        }
                        v1046 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_392;
                        }
                        v354 = NewGlobalRef(v1046);
                        v1046 = sub_46EF4360ED20(a1, 6714, v354);
                    }
                    v323 = env;
                    v356 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v356[0] = v1047;
                    if (Long.class == 0) {
                        // goto LABEL_392;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_392;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_392;
                    }
                    v362 = Long.valueOf();
                    v356[1] = v362;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_392;
                    }
                    v363 = Long.valueOf();
                    v356[2] = v363;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_392;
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
                    v367 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_392;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_392;
                    }
                    v1048.m256i_i64[0] = self;
                    // label LABEL_389:
                    if (x7.class == 0) {
                        // goto LABEL_392;
                    }
                    if (self.Z == 0) {
                        // goto LABEL_392;
                    }
                    v1048.m256i_i64[0] = v1048.m256i_i64[0].Z;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_392;
                    }
                    if (v367 == v1048.m256i_i64[0]) {
                        v1047 = *((v1050) + 1);
                        // label LABEL_651:
                        v1048.m256i_i64[0] = 0x362406881A595898;
                        v1048.m256i_i64[1] = v1050;
                        if (((int)(NativeSupport.raw(6718, v1046))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_730;
                            }
                            if (lookup == 0) {
                                // goto LABEL_730;
                            }
                            v648 = Object.lookup();
                            // goto LABEL_730;
                            v650 = env;
                            if (Class.class == 0) {
                                // goto LABEL_731;
                            }
                            v651 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v650 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_731;
                            }
                            NativeSupport.raw(a1, v651, 0, MethodHandles.Lookup.class);
                            v650 = env;
                            if (String.class == 0) {
                                // goto LABEL_731;
                            }
                            NativeSupport.raw(a1, v651, 1, String.class);
                            v650 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_731;
                            }
                            NativeSupport.raw(a1, v651, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_730;
                            }
                            v657 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_730;
                            }
                            // goto LABEL_730;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_730;
                            }
                            v659 = env;
                            if (self.findStatic == 0) {
                                v737 = NativeSupport.raw(a1);
                                // goto LABEL_770;
                            }
                            NativeSupport.raw(a1, aBxes);
                            *((v1050) + 1) = v648.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_730;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_730;
                            }
                            v665 = env;
                            if (Integer.TYPE == 0) {
                                // goto LABEL_732;
                            }
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v650 = env;
                            if (Class.class == 0) {
                                // goto LABEL_731;
                            }
                            v667 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v650 = env;
                            if (Object.class == 0) {
                                // goto LABEL_731;
                            }
                            NativeSupport.raw(a1, v667, 0, Object.class);
                            if (Long.class == 0) {
                                // label LABEL_730:
                                v737 = NativeSupport.exceptionOccurred();
                                // label LABEL_770:
                                v601 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1030;
                                }
                                if ((NativeSupport.raw(a1, v737, Pl.class)) == 0) {
                                    // goto LABEL_1031;
                                }
                                // goto LABEL_851;
                            }
                            v665 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_732;
                            }
                            v673 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v667[1] = v673;
                            v667[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_730;
                            }
                            v676 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_730;
                            }
                            v650 = env;
                            if (Object.class == 0) {
                                // goto LABEL_731;
                            }
                            v678 = NativeSupport.raw(a1, 3, Object.class, 0, v667, v657);
                            v678[0] = v648;
                            v678[1] = "\u00cb";
                            v678[2] = v676;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_730;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_730;
                            }
                            v1046 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_730;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_730;
                            }
                            v1046 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_730;
                            }
                            v684 = NewGlobalRef(v1046);
                            v1046 = sub_46EF4360ED20(a1, 6718, v684);
                        }
                        v650 = env;
                        if (Object.class == 0) {
                            // goto LABEL_731;
                        }
                        v686 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v686[0] = v1047;
                        if (Long.class == 0) {
                            // goto LABEL_730;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_730;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_730;
                        }
                        v692 = Long.valueOf();
                        v686[1] = v692;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_730;
                        }
                        v693 = Long.valueOf();
                        v686[2] = v693;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_730;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_730;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_730;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_730;
                        }
                        v697 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_730;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_730;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_730;
                        }
                        v1047 = v697.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_730;
                        }
                        v1048.m256i_i64[0] = self;
                        if (self == 0) {
                            v665 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_732;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_730;
                            }
                        }
                        if (x7.class == 0) {
                            // goto LABEL_730;
                        }
                        if (self.v == 0) {
                            // goto LABEL_730;
                        }
                        v1048.m256i_i32[0] = v1048.m256i_i64[0].v;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_730;
                        }
                        if (((int)v1047) >= v1048.m256i_i32[0]) {
                            return;
                        }
                    }
                    // label LABEL_701:
                    // label LABEL_702:
                    v1048.m256i_i32[0] = 2174;
                    v1048.m256i_i64[2] = v1050;
                    v1048.m256i_i64[1] = v1050 ^ 0x41B51F893333F383;
                    if (((int)(NativeSupport.raw(6721, v1046))) != 0) {
                        // goto LABEL_775;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_797;
                    }
                    if (lookup == 0) {
                        // goto LABEL_797;
                    }
                    v702 = Object.lookup();
                    // goto LABEL_797;
                    v704 = env;
                    if (Class.class == 0) {
                        // goto LABEL_847;
                    }
                    v705 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v704 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_847;
                    }
                    NativeSupport.raw(a1, v705, 0, MethodHandles.Lookup.class);
                    v704 = env;
                    if (String.class == 0) {
                        // goto LABEL_847;
                    }
                    NativeSupport.raw(a1, v705, 1, String.class);
                    v704 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_847;
                    }
                    NativeSupport.raw(a1, v705, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_797;
                    }
                    v712 = MethodType.methodType();
                    // goto LABEL_797;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_797;
                    }
                    v714 = env;
                    if (self.findStatic == 0) {
                        v781 = NativeSupport.raw(a1);
                        // goto LABEL_849;
                    }
                    NativeSupport.raw(a1, "a");
                    *((v1050) + 1) = v702.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_730;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_730;
                    }
                    v665 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_732;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v650 = env;
                    if (Class.class == 0) {
                        // goto LABEL_731;
                    }
                    v722 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v722[0] = Integer.TYPE;
                    v665 = env;
                    v727 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v722[1] = v727;
                    if (MethodType.class == 0) {
                        // goto LABEL_730;
                    }
                    v729 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_730;
                    }
                    v650 = env;
                    v731 = NativeSupport.raw(a1, 3, Object.class, 0, v722, v712);
                    v731[0] = v702;
                    v731[1] = "k";
                    v731[2] = v729;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_730;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_730;
                    }
                    v1046 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_730;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_730;
                    }
                    v1046 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_730;
                    }
                    v782 = NewGlobalRef(v1046);
                    v1046 = sub_46EF4360ED20(a1, 6721, v782);
                    // label LABEL_775:
                    v704 = env;
                    v784 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_797;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_797;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_797;
                    }
                    v788 = Integer.valueOf();
                    v784[0] = v788;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_797;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_797;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_797;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_797;
                    }
                    v792 = Long.valueOf();
                    v784[1] = v792;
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
                    v796 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_797;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_797;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_797;
                    }
                    v1048.m256i_i32[0] = v796.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_797;
                    }
                    // label LABEL_794:
                    if (x7.class == 0) {
                        // goto LABEL_797;
                    }
                    if (self.g == 0) {
                        // goto LABEL_797;
                    }
                    self.g = v1048.m256i_u8[0];
                    if (NativeSupport.hasException()) {
                        // goto LABEL_797;
                    }
                    // label LABEL_882:
                    v1048.m256i_i64[0] = v48;
                    v1048.m256i_i32[2] = 1;
                    v1048.m256i_i64[1] = new Object[v1048.m256i_u32[2]];
                    if (v1048.m256i_i64[1] == 0) {
                        return;
                    }
                    *(v1048.m256i_u64[1]) = *v1048.m256i_i8;
                    v1048.m256i_i64[0] = v1048.m256i_i64[2];
                    *(v1048.m256i_u64[2]) = *(v1048.m256i_u64[1]);
                    v1048.m256i_i64[1] = v1048.m256i_i64[3];
                    v1048.m256i_i64[2] = Long.valueOf(v1048.m256i_u64[2]);
                    v1048.m256i_i32[6] = 0;
                    v1048.m256i_i64[2] = v1048.m256i_i64[3];
                    v1048.m256i_i64[3] = v1048.m256i_i64[2];
                    v1048.m256i_i64[1][0] = /*value unresolved*/ null;
                    self.t(v1048);
                    return;
                    // goto LABEL_892;
                    v799 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_794;
                    // label LABEL_797:
                    v781 = NativeSupport.exceptionOccurred();
                    // goto LABEL_849;
                    v781 = NativeSupport.raw(a1);
                    // label LABEL_849:
                    v121 = env;
                    if ((NativeSupport.raw(a1, v781, Pl.class)) == 0) {
                        // goto LABEL_1031;
                    }
                    // label LABEL_851:
                    v1048.m256i_i64[0] = 0x3639280A4945ACF0;
                    v1048.m256i_i64[1] = v1050;
                    if (((int)(NativeSupport.raw(6722, v1046))) != 0) {
                        // label LABEL_442:
                        v424 = new Object[3];
                        v424[0] = v781;
                        v429 = Long.valueOf();
                        v424[1] = v429;
                        v430 = Long.valueOf();
                        v424[2] = v430;
                        v434 = InternalUtil.invokeSpread();
                        if (v434 != 0) {
                            // goto LABEL_452;
                        }
                        // goto LABEL_892;
                    }
                    v858 = Object.lookup();
                    return;
                    v860 = new Class[3];
                    v860[0] = MethodHandles.Lookup.class;
                    v860[1] = String.class;
                    v860[2] = MethodType.class;
                    v867 = MethodType.methodType();
                    return;
                    v858.findStatic();
                    return;
                    v872 = new Class[3];
                    v872[0] = Object.class;
                    v872[1] = Long.TYPE;
                    v872[2] = Long.TYPE;
                    v881 = MethodType.methodType();
                    v883 = new Object[3];
                    v883[0] = v858;
                    v883[1] = "\u00e7";
                    v883[2] = v881;
                    v1046 = InternalUtil.invokeMethodHandle();
                    v1046 = InternalUtil.spreadOf();
                    v467 = NewGlobalRef(v1046);
                    // label LABEL_481:
                    v1046 = sub_46EF4360ED20(a1, 6722, v467);
                    // goto LABEL_442;
                    // label LABEL_880:
                    NativeSupport.raw(a1);
                    // goto LABEL_1031;
                    // label LABEL_847:
                    v781 = NativeSupport.raw(a1);
                    // goto LABEL_849;
                    // label LABEL_731:
                    v737 = NativeSupport.raw(a1);
                    // goto LABEL_770;
                    // label LABEL_732:
                    v737 = NativeSupport.raw(a1);
                    // goto LABEL_770;
                    // goto LABEL_730;
                    v341 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_389;
                    // label LABEL_392:
                    v370 = NativeSupport.exceptionOccurred();
                    // goto LABEL_645;
                    // label LABEL_644:
                    v370 = NativeSupport.raw(a1);
                    // label LABEL_645:
                    v645 = env;
                    if ((NativeSupport.raw(a1, v370, Pl.class)) == 0) {
                        if ((v370 instanceof Pl) == 0) {
                            // goto LABEL_1031;
                        }
                        // goto LABEL_1029;
                    }
                    // label LABEL_1025:
                    // goto LABEL_900;
                    // label LABEL_767:
                    NativeSupport.raw(a1);
                    // label LABEL_931:
                    // goto LABEL_1031;
                    // goto LABEL_643;
                } else {
                    v642 = env;
                    if (NullPointerException.class == 0) {
                        v643 = NativeSupport.raw(a1);
                        // label LABEL_735:
                        v645 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_767;
                        }
                        if ((NativeSupport.raw(a1, v643, Pl.class)) == 0) {
                            v779 = v643 instanceof Pl;
                            // label LABEL_1016:
                            if (v779 == 0) {
                                // goto LABEL_1031;
                            }
                            // goto LABEL_802;
                        }
                        v1048.m256i_i64[0] = 0x3639280A4945ACF0;
                        v1048.m256i_i64[1] = v1050;
                        if (((int)(NativeSupport.raw(6712, v1046))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_948;
                            }
                            if (lookup == 0) {
                                // goto LABEL_948;
                            }
                            v741 = Object.lookup();
                            // goto LABEL_948;
                            v743 = env;
                            if (Class.class == 0) {
                                // goto LABEL_846;
                            }
                            v744 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v743 = env;
                            // label LABEL_846:
                            v801 = NativeSupport.raw(a1);
                            // goto LABEL_1014;
                            NativeSupport.raw(a1, v744, 2, v747);
                            if (methodType == 0) {
                                // goto LABEL_948;
                            }
                            v751 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_948;
                            }
                            // goto LABEL_948;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_948;
                            }
                            v753 = env;
                            if (self.findStatic == 0) {
                                v801 = NativeSupport.raw(a1);
                                // label LABEL_1014:
                                v601 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1030;
                                }
                                v779 = NativeSupport.raw(a1, v801, Pl.class);
                                // goto LABEL_1016;
                            }
                            v1029 = NativeSupport.raw(a1, aBxes);
                            v741.findStatic();
                            if (NativeSupport.hasException()) {
                                // label LABEL_948:
                                v801 = NativeSupport.exceptionOccurred();
                                // goto LABEL_1014;
                            }
                            if (Pl.class == 0) {
                                // goto LABEL_930;
                            }
                            v759 = env;
                            if (Class.class == 0) {
                                // goto LABEL_766;
                            }
                            v760 = NativeSupport.raw(a1, 3, Class.class, 0, v1029, v751, MethodHandles.Lookup.class, v1046);
                            v759 = env;
                            if (Object.class == 0) {
                                // goto LABEL_766;
                            }
                            NativeSupport.raw(a1, v760, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_765;
                            }
                            v765 = env;
                            if (Long.TYPE == 0) {
                                v778 = NativeSupport.raw(a1);
                                // goto LABEL_800;
                            }
                            v767 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v760[1] = v767;
                            v760[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_765;
                            }
                            v770 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_765;
                            }
                            v759 = env;
                            if (Object.class == 0) {
                                // label LABEL_766:
                                v778 = NativeSupport.raw(a1);
                                // goto LABEL_800;
                            }
                            v772 = NativeSupport.raw(a1, 3, Object.class, 0, v760);
                            v772[0] = v741;
                            v772[1] = "\u00e7";
                            v772[2] = v770;
                            // label LABEL_765:
                            v778 = NativeSupport.exceptionOccurred();
                            // label LABEL_800:
                            if ((v778 instanceof Pl) == 0) {
                                // goto LABEL_408;
                            }
                            // label LABEL_802:
                            v1048.m256i_i64[0] = 0x3639280A4945ACF0;
                            v1048.m256i_i64[1] = v1050;
                            if (((int)(NativeSupport.raw(6713, v1046))) != 0) {
                                // goto LABEL_933;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_1012;
                            }
                            if (lookup == 0) {
                                // goto LABEL_1012;
                            }
                            v804 = Object.lookup();
                            // goto LABEL_1012;
                            v806 = env;
                            if (Class.class == 0) {
                                // goto LABEL_1009;
                            }
                            v807 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v806 = env;
                            // label LABEL_1009:
                            v896 = NativeSupport.raw(a1);
                            // goto LABEL_1023;
                            NativeSupport.raw(a1, v807, 2, v810);
                            if (methodType == 0) {
                                // goto LABEL_1012;
                            }
                            v814 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1012;
                            }
                            // goto LABEL_1012;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_1012;
                            }
                            v816 = env;
                            if (self.findStatic == 0) {
                                v896 = NativeSupport.raw(a1);
                                // label LABEL_1023:
                                v601 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1030;
                                }
                                if ((NativeSupport.raw(a1, v896, Pl.class)) == 0) {
                                    // goto LABEL_1031;
                                }
                                // goto LABEL_1025;
                            }
                            v1031 = NativeSupport.raw(a1, aBxes);
                            v804.findStatic();
                            if (NativeSupport.hasException()) {
                                // label LABEL_1012:
                                v896 = NativeSupport.exceptionOccurred();
                                // goto LABEL_1023;
                            }
                            v822 = env;
                            v823 = NativeSupport.raw(a1, 3, Class.class, 0, v1031, v814, MethodHandles.Lookup.class);
                            v822 = env;
                            NativeSupport.raw(a1, v823, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_830;
                            }
                            v828 = env;
                            if (Long.TYPE == 0) {
                                v841 = NativeSupport.raw(a1);
                                // goto LABEL_898;
                            }
                            v830 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v823[1] = v830;
                            v823[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_830;
                            }
                            v833 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_830;
                            }
                            v822 = env;
                            v835 = NativeSupport.raw(a1, 3, Object.class, 0, v823);
                            v835[0] = v804;
                            v835[1] = "\u00e7";
                            v835[2] = v833;
                            // label LABEL_830:
                            v841 = NativeSupport.exceptionOccurred();
                            // label LABEL_898:
                            if ((v841 instanceof Pl) == 0) {
                                // goto LABEL_408;
                            }
                            // label LABEL_900:
                            v1048.m256i_i64[0] = 0x3639280A4945ACF0;
                            v1048.m256i_i64[1] = v1050;
                            if (((int)(NativeSupport.raw(6715, v1046))) != 0) {
                                // goto LABEL_996;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_1021;
                            }
                            if (lookup == 0) {
                                // goto LABEL_1021;
                            }
                            v899 = Object.lookup();
                            // goto LABEL_1021;
                            v901 = env;
                            if (Class.class == 0) {
                                // goto LABEL_1018;
                            }
                            v902 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v901 = env;
                            // label LABEL_1018:
                            v953 = NativeSupport.raw(a1);
                            // goto LABEL_1027;
                            NativeSupport.raw(a1, v902, 2, v905);
                            if (methodType == 0) {
                                // goto LABEL_1021;
                            }
                            v909 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1021;
                            }
                            // goto LABEL_1021;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_1021;
                            }
                            v911 = env;
                            if (self.findStatic == 0) {
                                v953 = NativeSupport.raw(a1);
                                // goto LABEL_1027;
                            }
                            v1034 = NativeSupport.raw(a1, aBxes);
                            v899.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1021;
                            }
                            v917 = env;
                            v918 = NativeSupport.raw(a1, 3, Class.class, 0, v1034, v909, MethodHandles.Lookup.class);
                            v917 = env;
                            NativeSupport.raw(a1, v918, 0, Object.class);
                            if (Long.class == 0) {
                                // label LABEL_928:
                                v936 = NativeSupport.exceptionOccurred();
                                // goto LABEL_951;
                            }
                            v923 = env;
                            if (Long.TYPE == 0) {
                                v936 = NativeSupport.raw(a1);
                                // label LABEL_951:
                                if ((v936 instanceof Pl) != 0) {
                                    // label LABEL_953:
                                    v1048.m256i_i64[0] = 0x3639280A4945ACF0;
                                    v1048.m256i_i64[1] = v1050;
                                    if (((int)(NativeSupport.raw(6716, v1046))) == 0) {
                                        v956 = Object.lookup();
                                        return;
                                        v958 = new Class[3];
                                        v958[0] = MethodHandles.Lookup.class;
                                        v958[1] = String.class;
                                        v958[2] = MethodType.class;
                                        v965 = MethodType.methodType();
                                        return;
                                        v956.findStatic();
                                        return;
                                        v970 = new Class[3];
                                        v970[0] = Object.class;
                                        v970[1] = Long.TYPE;
                                        v970[2] = Long.TYPE;
                                        v979 = MethodType.methodType();
                                        v981 = new Object[3];
                                        v981[0] = v956;
                                        v981[1] = "\u00e7";
                                        v981[2] = v979;
                                        v1046 = InternalUtil.invokeMethodHandle();
                                        v1046 = InternalUtil.spreadOf();
                                        v987 = NewGlobalRef(v1046);
                                        v1046 = sub_46EF4360ED20(a1, 6716, v987);
                                    }
                                    v989 = new Object[3];
                                    v989[0] = v936;
                                    v994 = Long.valueOf();
                                    v989[1] = v994;
                                    v995 = Long.valueOf();
                                    v989[2] = v995;
                                    v999 = InternalUtil.invokeSpread();
                                    if (v999 == 0) {
                                        // label LABEL_993:
                                        return;
                                    }
                                    // goto LABEL_452;
                                    return;
                                }
                                // label LABEL_408:
                                Throw(v936);
                                return;
                            }
                            v925 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v918[1] = v925;
                            v918[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_928;
                            }
                            v928 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_928;
                            }
                            v917 = env;
                            v930 = NativeSupport.raw(a1, 3, Object.class, 0, v918);
                            v930[0] = v899;
                            v930[1] = "\u00e7";
                            v930[2] = v928;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_928;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_928;
                            }
                            v1046 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_928;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_928;
                            }
                            v1046 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_928;
                            }
                            v1000 = NewGlobalRef(v1046);
                            v1046 = sub_46EF4360ED20(a1, 6715, v1000);
                            // label LABEL_996:
                            v901 = env;
                            v1002 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v1002[0] = v999;
                            v1008 = Long.valueOf();
                            v1002[1] = v1008;
                            v1009 = Long.valueOf();
                            v1002[2] = v1009;
                            v1013 = InternalUtil.invokeSpread();
                            if (v1013 != 0) {
                                Throw();
                            } else {
                                v1018 = env;
                                if (NullPointerException.class == 0) {
                                    v953 = NativeSupport.raw(a1);
                                    // label LABEL_1027:
                                    v601 = env;
                                    if ((NativeSupport.raw(a1, v953, Pl.class)) != 0) {
                                        // label LABEL_1029:
                                        // goto LABEL_953;
                                    }
                                    // label LABEL_1031:
                                    Throw(v953);
                                    return;
                                    // label LABEL_1030:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_1031;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // label LABEL_1021:
                            v953 = NativeSupport.exceptionOccurred();
                            // goto LABEL_1027;
                            // goto LABEL_1018;
                            v936 = NativeSupport.raw(a1);
                            // goto LABEL_951;
                            // goto LABEL_930;
                            v937 = NewGlobalRef(v1046);
                            v1046 = sub_46EF4360ED20(a1, 6713, v937);
                            // label LABEL_933:
                            v806 = env;
                            v939 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v939[0] = v953;
                            v945 = Long.valueOf();
                            v939[1] = v945;
                            v946 = Long.valueOf();
                            v939[2] = v946;
                            v950 = InternalUtil.invokeSpread();
                            if (v950 != 0) {
                                Throw();
                            } else {
                                v1015 = env;
                                if (NullPointerException.class == 0) {
                                    v896 = NativeSupport.raw(a1);
                                    // goto LABEL_1023;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_1012;
                            // goto LABEL_1009;
                            v841 = NativeSupport.raw(a1);
                            // goto LABEL_898;
                            // label LABEL_930:
                            v117 = NativeSupport.exceptionOccurred();
                            // goto LABEL_931;
                            v842 = NewGlobalRef(v1046);
                            v1046 = sub_46EF4360ED20(a1, 6712, v842);
                        }
                        v743 = env;
                        v844 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v844[0] = v950;
                        v850 = Long.valueOf();
                        v844[1] = v850;
                        v851 = Long.valueOf();
                        v844[2] = v851;
                        v855 = InternalUtil.invokeSpread();
                        if (v855 != 0) {
                            Throw();
                        } else {
                            v952 = env;
                            if (NullPointerException.class == 0) {
                                v801 = NativeSupport.raw(a1);
                                // goto LABEL_1014;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_948;
                        // goto LABEL_846;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v643 = NativeSupport.exceptionOccurred();
                // goto LABEL_735;
            }
            v51 = ((int)v855) < 0;
            if (!v51) {
                v1048.m256i_i32[0] = 4836;
                v1048.m256i_i64[2] = v1050;
                v1048.m256i_i64[1] = v1050 ^ 0x2AA46D37F6C16939;
                if (((int)(NativeSupport.raw(6708, v1046))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_397;
                    }
                    if (lookup == 0) {
                        // goto LABEL_397;
                    }
                    v375 = Object.lookup();
                    // goto LABEL_397;
                    v53 = env;
                    if (Class.class == 0) {
                        // goto LABEL_530;
                    }
                    v488 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v53 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_530;
                    }
                    NativeSupport.raw(a1, v488, 0, MethodHandles.Lookup.class);
                    v53 = env;
                    if (String.class == 0) {
                        // goto LABEL_530;
                    }
                    NativeSupport.raw(a1, v488, 1, String.class);
                    v53 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_530;
                    }
                    NativeSupport.raw(a1, v488, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_397;
                    }
                    v495 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_397;
                    }
                    // goto LABEL_397;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_397;
                    }
                    v497 = env;
                    if (self.findStatic == 0) {
                        v376 = NativeSupport.raw(a1);
                        // goto LABEL_531;
                    }
                    NativeSupport.raw(a1, "a");
                    v375.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_397;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_397;
                    }
                    v69 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_733;
                    }
                    *((v1050) + 1) = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v53 = env;
                    if (Class.class == 0) {
                        // goto LABEL_530;
                    }
                    v505 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v505[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_397;
                    }
                    v69 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_733:
                        v376 = NativeSupport.raw(a1);
                        // label LABEL_531:
                        v119 = env;
                        if ((NativeSupport.raw(a1, v376, Pl.class)) == 0) {
                            // goto LABEL_1031;
                        }
                        v1048.m256i_i64[0] = 0x3639280A4945ACF0;
                        v1048.m256i_i64[1] = v1050;
                        if (((int)(NativeSupport.raw(6709, v1046))) == 0) {
                            v535 = Object.lookup();
                            return;
                            v537 = new Class[3];
                            v537[0] = MethodHandles.Lookup.class;
                            v537[1] = String.class;
                            v537[2] = MethodType.class;
                            v544 = MethodType.methodType();
                            return;
                            v535.findStatic();
                            return;
                            v549 = new Class[3];
                            v549[0] = Object.class;
                            v549[1] = Long.TYPE;
                            v549[2] = Long.TYPE;
                            v558 = MethodType.methodType();
                            v560 = new Object[3];
                            v560[0] = v535;
                            v560[1] = "\u00e7";
                            v560[2] = v558;
                            v1046 = InternalUtil.invokeMethodHandle();
                            v1046 = InternalUtil.spreadOf();
                            v566 = NewGlobalRef(v1046);
                            v1046 = sub_46EF4360ED20(a1, 6709, v566);
                        }
                        v523 = new Object[3];
                        v523[0] = v376;
                        v528 = Long.valueOf();
                        v523[1] = v528;
                        v529 = Long.valueOf();
                        v523[2] = v529;
                        v533 = InternalUtil.invokeSpread();
                        if (v533 == 0) {
                            // goto LABEL_993;
                        }
                        // label LABEL_452:
                        Throw();
                        return;
                        return;
                        // label LABEL_545:
                        NativeSupport.raw(a1);
                        // goto LABEL_1031;
                    }
                    v510 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v505[1] = v510;
                    if (MethodType.class == 0) {
                        // goto LABEL_397;
                    }
                    v512 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_397;
                    }
                    v53 = env;
                    if (Object.class == 0) {
                        // goto LABEL_530;
                    }
                    v514 = NativeSupport.raw(a1, 3, Object.class, 0, v505, v495);
                    v514[0] = v375;
                    v514[1] = "k";
                    v514[2] = v512;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_397;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_397;
                    }
                    v1046 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_397;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_397;
                    }
                    v1046 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_397;
                    }
                    v520 = NewGlobalRef(v1046);
                    v1046 = sub_46EF4360ED20(a1, 6708, v520);
                }
                v53 = env;
                if (Object.class == 0) {
                    // goto LABEL_530;
                }
                v54 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_397;
                }
                if (Integer.class == 0) {
                    // goto LABEL_397;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_397;
                }
                v58 = Integer.valueOf();
                v54[0] = v58;
                if (NativeSupport.hasException()) {
                    // goto LABEL_397;
                }
                if (Long.class == 0) {
                    // goto LABEL_397;
                }
                if (Long.class == 0) {
                    // goto LABEL_397;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_397;
                }
                v62 = Long.valueOf();
                v54[1] = v62;
                if (NativeSupport.hasException()) {
                    // goto LABEL_397;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_397;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_397;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_397;
                }
                v66 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_397;
                }
                if (Integer.class == 0) {
                    // goto LABEL_397;
                }
                if (self.intValue == 0) {
                    // goto LABEL_397;
                }
                v1048.m256i_i32[0] = v66.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_397;
                }
                if (v533 != 0) {
                    // label LABEL_73:
                    if (x7.class == 0) {
                        // goto LABEL_397;
                    }
                    if (self.g == 0) {
                        // goto LABEL_397;
                    }
                    v533.g = v1048.m256i_u8[0];
                    if (NativeSupport.hasException()) {
                        // goto LABEL_397;
                    }
                    v1048.m256i_i64[0] = v48;
                    v1048.m256i_i32[2] = 1;
                    if (Object.class == 0) {
                        // goto LABEL_397;
                    }
                    v1048.m256i_i64[1] = new Object[v1048.m256i_u32[2]];
                    if (v1048.m256i_i64[1] == 0) {
                        // goto LABEL_397;
                    }
                    *(v1048.m256i_u64[1]) = *v1048.m256i_i8;
                    v1048.m256i_i64[0] = v1048.m256i_i64[2];
                    *(v1048.m256i_u64[2]) = *(v1048.m256i_u64[1]);
                    v1048.m256i_i64[1] = v1048.m256i_i64[3];
                    if (Long.class == 0) {
                        // goto LABEL_397;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_397;
                    }
                    v53 = env;
                    v1048.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v1048.m256i_u64[2]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_397;
                    }
                    v1048.m256i_i32[6] = 0;
                    v1048.m256i_i64[2] = v1048.m256i_i64[3];
                    v1048.m256i_i64[3] = v1048.m256i_i64[2];
                    v1048.m256i_i64[1][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_397;
                    }
                    if (x7.class == 0) {
                        // goto LABEL_397;
                    }
                    if (self.t == 0) {
                        // goto LABEL_397;
                    }
                    self.t(v1048);
                    return;
                    // goto LABEL_397;
                    v69 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_397;
                    // goto LABEL_733;
                    // label LABEL_530:
                    v376 = NativeSupport.raw(a1);
                    // goto LABEL_531;
                }
                v69 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_73;
                // label LABEL_397:
                v376 = NativeSupport.exceptionOccurred();
                // goto LABEL_531;
                // goto LABEL_733;
            }
            v1048.m256i_i32[0] = 0;
            v1048.m256i_i64[2] = v1050;
            v1048.m256i_i64[1] = (int)(-(((long)v1050) != 1));
            if (((long)v1050) == 1) {
                // goto LABEL_321;
            }
            // goto LABEL_312;
            v472 = env;
            if (NullPointerException.class == 0) {
                v117 = NativeSupport.raw(a1);
                v601 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1030;
                }
                if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                    // goto LABEL_1031;
                }
                // goto LABEL_492;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_312:
            v1047 = self.v;
            // goto LABEL_316;
            v117 = NativeSupport.exceptionOccurred();
            v119 = env;
            if (Pl.class == 0) {
                // goto LABEL_545;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                // goto LABEL_1031;
            }
            // label LABEL_492:
            v1048.m256i_i64[0] = 0x3639280A4945ACF0;
            v1048.m256i_i64[1] = v1050;
            if (((int)(NativeSupport.raw(6710, v1046))) == 0) {
                v568 = Object.lookup();
                return;
                v570 = new Class[3];
                v570[0] = MethodHandles.Lookup.class;
                v570[1] = String.class;
                v570[2] = MethodType.class;
                v577 = MethodType.methodType();
                return;
                v568.findStatic();
                return;
                v582 = new Class[3];
                v582[0] = Object.class;
                v582[1] = Long.TYPE;
                v582[2] = Long.TYPE;
                v591 = MethodType.methodType();
                v593 = new Object[3];
                v593[0] = v568;
                v593[1] = "\u00e7";
                v593[2] = v591;
                v1046 = InternalUtil.invokeMethodHandle();
                v1046 = InternalUtil.spreadOf();
                v599 = NewGlobalRef(v1046);
                v1046 = sub_46EF4360ED20(a1, 6710, v599);
            }
            v475 = new Object[3];
            v475[0] = v117;
            v480 = Long.valueOf();
            v475[1] = v480;
            v481 = Long.valueOf();
            v475[2] = v481;
            v485 = InternalUtil.invokeSpread();
            if (v485 == 0) {
                // goto LABEL_993;
            }
            // goto LABEL_452;
            return;
        }
        if (((int)v485) == 0) {
            v1048.m256i_i32[0] = 4836;
            v1048.m256i_i64[2] = v1050;
            v1048.m256i_i64[1] = v1050 ^ 0x2AA46D37F6C16939;
            if (((int)(NativeSupport.raw(6703, v1046))) != 0) {
                // goto LABEL_274;
            }
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            if (lookup == 0) {
                // goto LABEL_143;
            }
            v388 = Object.lookup();
            // goto LABEL_143;
            v123 = env;
            if (Class.class == 0) {
                // goto LABEL_437;
            }
            v390 = NativeSupport.raw(a1, 3, Class.class, 0);
            v123 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v390, 0, MethodHandles.Lookup.class);
            v123 = env;
            if (String.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v390, 1, String.class);
            v123 = env;
            if (MethodType.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v390, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_143;
            }
            v397 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            v188 = env;
            NativeSupport.raw(a1, "a");
            v388.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Integer.class == 0) {
                // goto LABEL_143;
            }
            v297 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_483;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v123 = env;
            if (Class.class == 0) {
                // goto LABEL_437;
            }
            v406 = NativeSupport.raw(a1, 2, Class.class, 0);
            v406[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            v297 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_483;
            }
            v411 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v406[1] = v411;
            if (MethodType.class == 0) {
                // goto LABEL_143;
            }
            v413 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v123 = env;
            if (Object.class == 0) {
                // goto LABEL_437;
            }
            v415 = NativeSupport.raw(a1, 3, Object.class, 0, v406, v397);
            v415[0] = v388;
            v415[1] = "k";
            v415[2] = v413;
            if (InternalUtil.class == 0) {
                // goto LABEL_143;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_143;
            }
            v1046 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_143;
            }
            v1046 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v421 = NewGlobalRef(v1046);
            v1046 = sub_46EF4360ED20(a1, 6703, v421);
            // label LABEL_274:
            v123 = env;
            if (Object.class == 0) {
                // goto LABEL_437;
            }
            v282 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_143;
            }
            if (Integer.class == 0) {
                // goto LABEL_143;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_143;
            }
            v286 = Integer.valueOf();
            v282[0] = v286;
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_143;
            }
            v290 = Long.valueOf();
            v282[1] = v290;
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_143;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_143;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_143;
            }
            v294 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Integer.class == 0) {
                // goto LABEL_143;
            }
            if (self.intValue == 0) {
                // goto LABEL_143;
            }
            v1048.m256i_i32[0] = v294.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (self == 0) {
                v297 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_483;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_143:
                    v138 = NativeSupport.exceptionOccurred();
                    // label LABEL_438:
                    v121 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_880;
                    }
                    if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                        // goto LABEL_1031;
                    }
                    // label LABEL_441:
                    v1048.m256i_i64[0] = 0x3639280A4945ACF0;
                    v1048.m256i_i64[1] = v1050;
                    if (((int)(NativeSupport.raw(6704, v1046))) != 0) {
                        // goto LABEL_442;
                    }
                    v436 = Object.lookup();
                    return;
                    v438 = new Class[3];
                    v438[0] = MethodHandles.Lookup.class;
                    v438[1] = String.class;
                    v438[2] = MethodType.class;
                    v445 = MethodType.methodType();
                    return;
                    v436.findStatic();
                    return;
                    v450 = new Class[3];
                    v450[0] = Object.class;
                    v450[1] = Long.TYPE;
                    v450[2] = Long.TYPE;
                    v459 = MethodType.methodType();
                    v461 = new Object[3];
                    v461[0] = v436;
                    v461[1] = "\u00e7";
                    v461[2] = v459;
                    v1046 = InternalUtil.invokeMethodHandle();
                    v1046 = InternalUtil.spreadOf();
                    v467 = NewGlobalRef(v1046);
                    // goto LABEL_481;
                }
            }
            if (x7.class == 0) {
                // goto LABEL_143;
            }
            if (self.g == 0) {
                // goto LABEL_143;
            }
            v138.g = v1048.m256i_u8[0];
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v1048.m256i_i64[0] = v48;
            v1048.m256i_i32[2] = 1;
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            v1048.m256i_i64[1] = new Object[v1048.m256i_u32[2]];
            if (v1048.m256i_i64[1] == 0) {
                // goto LABEL_143;
            }
            *(v1048.m256i_u64[1]) = *v1048.m256i_i8;
            v1048.m256i_i64[0] = v1048.m256i_i64[2];
            *(v1048.m256i_u64[2]) = *(v1048.m256i_u64[1]);
            v1048.m256i_i64[1] = v1048.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            v123 = env;
            v1048.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v1048.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v1048.m256i_i32[6] = 0;
            v1048.m256i_i64[2] = v1048.m256i_i64[3];
            v1048.m256i_i64[3] = v1048.m256i_i64[2];
            v1048.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (x7.class == 0) {
                // goto LABEL_143;
            }
            if (self.t == 0) {
                // goto LABEL_143;
            }
            self.t(v1048);
            return;
            // goto LABEL_143;
            // label LABEL_308:
            v297 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_143;
            // label LABEL_483:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_438;
            // label LABEL_437:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_438;
            // label LABEL_482:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_438;
        }
        v1048.m256i_i32[0] = 0;
        if ((v1048.m256i_i32[0] >= arg0.length) || (v1048.m256i_i32[0] < 0)) {
            // goto LABEL_893;
        }
        v1047 = arg0[length];
        v209 = v1047 instanceof Float;
        if (v209 == 0) {
            // goto LABEL_893;
        }
        if (v1047 == 0) {
            // label LABEL_892:
            // label LABEL_893:
            return;
        }
        v1047 = v1047.floatValue();
        v1048.m256i_i64[0] = 0x363DA6423C419310;
        v1048.m256i_i64[1] = v1050;
        if (((int)(NativeSupport.raw(6705, v1046))) == 0) {
            v603 = Object.lookup();
            return;
            v605 = new Class[3];
            v605[0] = MethodHandles.Lookup.class;
            v605[1] = String.class;
            v605[2] = MethodType.class;
            v612 = MethodType.methodType();
            return;
            *((v1050) + 1) = v603.findStatic();
            v622 = new Class[3];
            v622[0] = Float.TYPE;
            v622[1] = Long.TYPE;
            v622[2] = Long.TYPE;
            v631 = MethodType.methodType();
            v633 = new Object[3];
            v633[0] = v603;
            v633[1] = "\u00e7";
            v633[2] = v631;
            v1046 = InternalUtil.invokeMethodHandle();
            v1046 = InternalUtil.spreadOf();
            v639 = NewGlobalRef(v1046);
            v1046 = sub_46EF4360ED20(a1, 6705, v639);
        }
        v213 = new Object[3];
        v217 = Float.valueOf();
        v213[0] = v217;
        v222 = Long.valueOf();
        v213[1] = v222;
        v223 = Long.valueOf();
        v213[2] = v223;
        v227 = InternalUtil.invokeSpread();
        v1047 = v227.floatValue();
        v1048.m256i_i64[0] = self;
        v1048.m256i_i64[0] = v1048.m256i_i64[0].V;
        v1048.m256i_i64[1] = 0x363B2AB99722A130;
        v1048.m256i_i64[2] = v1050;
        if (((int)(NativeSupport.raw(6706, v1046))) == 0) {
            v232 = Object.lookup();
            return;
            v234 = new Class[3];
            v234[0] = MethodHandles.Lookup.class;
            v234[1] = String.class;
            v234[2] = MethodType.class;
            v240 = MethodType.methodType();
            return;
            *((v1050) + 1) = v232.findStatic();
            v248 = new Class[3];
            v248[0] = Object.class;
            v248[1] = Long.TYPE;
            v248[2] = Long.TYPE;
            v257 = MethodType.methodType();
            v259 = new Object[3];
            v259[0] = v232;
            v259[1] = "\u00cb";
            v259[2] = v257;
            v1046 = InternalUtil.invokeMethodHandle();
            v1046 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v1046);
            v1046 = sub_46EF4360ED20(a1, 6706, v265);
        }
        v267 = new Object[3];
        v267[0] = v1048.m256i_i64[0];
        v272 = Long.valueOf();
        v267[1] = v272;
        v273 = Long.valueOf();
        v267[2] = v273;
        v277 = InternalUtil.invokeSpread();
        v1048.m256i_i32[0] = v277.floatValue();
        v279.m128_i32[0] = v1048.m256i_i32[0];
        if (v1047 <= (*v1048.m256i_i32)) {
            if ((*v1048.m256i_i32) <= v1047) {
                v280 = _mm_cvtsi128_si32((long)(_mm_cmpneq_ss((long)((int)v1047), v279)));
            }
        }
        v1047 = v280;
        // goto LABEL_47;
    }

    // native EA: 0x46ef426e1190  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void t(Object[] arg0) {
            byte v8;
            long v15;
            long v19;
            long v23;
            long v27;
            int v29;
            long v33;
            long v37;
            long v41;
            long v45;
            int v47;
            long v50;
            long v54;
            long v58;
            long v62;
            int v64;
            long v72;
            long v74;
            long v77;
            long v82;
            long v90;
            long v97;
            long v99;
            long v105;
            long v109;
            long v111;
            long v117;
            long v126;
            long v133;
            long v135;
            long v141;
            long v144;
            long v146;
            long v153;
            long v162;
            long v169;
            long v171;
            long v177;
            long v183;
            long v184;
            long v186;

        if (arg0 == 0) {
            // goto LABEL_74;
        }
        if (arg0.length <= 0) {
            // goto LABEL_74;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_74:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(6717, v183))) == 0) {
                v72 = Object.lookup();
                return;
                v74 = new Class[3];
                v77 = env;
                NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
                v74[1] = String.class;
                v74[2] = MethodType.class;
                v82 = MethodType.methodType();
                v186 = v72.findStatic();
                v90 = new Class[2];
                v90[0] = Integer.TYPE;
                v90[1] = Long.TYPE;
                v97 = MethodType.methodType();
                v99 = new Object[3];
                v99[0] = v72;
                v99[1] = "k";
                v99[2] = v97;
                v183 = InternalUtil.invokeMethodHandle();
                v183 = InternalUtil.spreadOf();
                v105 = NewGlobalRef(v183);
                v183 = sub_46EF4360ED20(a1, 6717, v105);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v29 = v27.intValue();
            self.v = v29;
            self.Z = 0;
            if (((int)(NativeSupport.raw(6719, v183))) == 0) {
                v109 = Object.lookup();
                return;
                v111 = new Class[3];
                v111[0] = MethodHandles.Lookup.class;
                v111[1] = String.class;
                v111[2] = MethodType.class;
                v117 = MethodType.methodType();
                return;
                v109.findStatic();
                v126 = new Class[2];
                v126[0] = Integer.TYPE;
                v126[1] = Long.TYPE;
                v133 = MethodType.methodType();
                v135 = new Object[3];
                v135[0] = v109;
                v135[1] = "k";
                v135[2] = v133;
                v183 = InternalUtil.invokeMethodHandle();
                v183 = InternalUtil.spreadOf();
                v141 = NewGlobalRef(v183);
                v183 = sub_46EF4360ED20(a1, 6719, v141);
            }
            v33 = new Object[2];
            v37 = Integer.valueOf();
            v33[0] = v37;
            v41 = Long.valueOf();
            v33[1] = v41;
            v45 = InternalUtil.invokeSpread();
            v47 = v45.intValue();
            self.I = v47;
            if (((int)(NativeSupport.raw(6720, v183))) == 0) {
                v144 = Object.lookup();
                return;
                v146 = new Class[3];
                v146[0] = MethodHandles.Lookup.class;
                v146[1] = String.class;
                v146[2] = MethodType.class;
                v153 = MethodType.methodType();
                return;
                v184 = v144.findStatic();
                v162 = new Class[2];
                v162[0] = Integer.TYPE;
                v162[1] = Long.TYPE;
                v169 = MethodType.methodType();
                v171 = new Object[3];
                v171[0] = v144;
                v171[1] = "k";
                v171[2] = v169;
                v183 = InternalUtil.invokeMethodHandle();
                v183 = InternalUtil.spreadOf();
                v177 = NewGlobalRef(v183);
                v183 = sub_46EF4360ED20(a1, 6720, v177);
            }
            v50 = new Object[2];
            v54 = Integer.valueOf();
            v50[0] = v54;
            v58 = Long.valueOf();
            v50[1] = v58;
            v62 = InternalUtil.invokeSpread();
            v64 = v62.intValue();
            self.X = v64;
        }
    }

    // native EA: 0x46ef426e32b0  (([Ljava/lang/Object;)La/Pg;)
    // lift confidence: low
    private Pg P(Object[] arg0) {
            byte v11;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v58;
            long v61;
            long v66;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v94;
            long v97;
            long v99;
            long v104;
            long v109;
            long v110;
            long v114;
            long v116;
            long v121;
            long v122;
            long v126;
            long v129;
            long v131;
            long v138;
            long v143;
            long v151;
            long v153;
            long v159;
            long v161;
            long v162;
            long v169;
            long v170;
            long v174;
            long v175;
            long v179;
            long v181;
            long v188;
            long v193;
            long v202;
            long v204;
            long v210;
            long v212;
            long v214;
            long v221;
            long v226;
            long v235;
            long v237;
            long v243;
            long v245;
            long v246;
            long v252;
            long v253;
            long v257;
            long v259;
            long v261;
            long v268;
            long v270;
            long v274;
            long v279;
            long v281;
            long v285;
            long v287;
            long v293;
            long v295;
            long v297;
            long v304;
            long v309;
            long v318;
            long v320;
            long v326;
            long v328;
            long v330;
            long v337;
            long v342;
            long v345;
            long v354;
            long v356;
            long v360;
            long v362;
            long v364;
            long v371;
            long v376;
            long v385;
            long v387;
            long v391;
            long v397;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;

        v408 = 1;
        if (arg0 == 0) {
            // goto LABEL_169;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_170;
        }
        v11 = arg0[1] instanceof Boolean;
        if (v11 == 0) {
            // goto LABEL_53;
        }
        if (arg0[1] == 0) {
            // goto LABEL_169;
        }
        v407 = (int)(arg0[1].booleanValue());
        v408 = 0;
        if (arg0 == 0) {
            // goto LABEL_169;
        }
        if ((((int)v408) >= arg0.length) || (((int)v408) < 0)) {
            // goto LABEL_3;
        }
        v407 = arg0[v408];
        v18 = v407 instanceof Long;
        if (v18 == 0) {
            // label LABEL_53:
            // goto LABEL_170;
        }
        if (v407 == 0) {
            // label LABEL_169:
            // label LABEL_170:
            return null;
        }
        v407 = v407.longValue();
        v24 = x7.a ^ v407;
        if (((int)(NativeSupport.raw(6723, v405))) == 0) {
            v56 = Object.lookup();
            return null;
            v58 = new Class[3];
            v61 = env;
            NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v66 = MethodType.methodType();
            v56.findStatic();
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v56;
            v84[1] = "\u00e7";
            v84[2] = v82;
            v405 = InternalUtil.invokeMethodHandle();
            v405 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v405);
            v405 = sub_46EF4360ED20(a1, 6723, v90);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v406 = v36.intValue();
        v406 = v407;
        v407 = v406;
        if (v406 != 0) {
            if (v407 >= 0) {
                // goto LABEL_36;
            }
            // label LABEL_101:
            if (((int)(NativeSupport.raw(6732, v405))) == 0) {
                v129 = Object.lookup();
                return null;
                v131 = new Class[3];
                v131[0] = MethodHandles.Lookup.class;
                v131[1] = String.class;
                v131[2] = MethodType.class;
                v138 = MethodType.methodType();
                return null;
                v409 = v129.findStatic();
                return null;
                v143 = new Class[2];
                v143[0] = Long.TYPE;
                v143[1] = Long.TYPE;
                v151 = MethodType.methodType();
                v153 = new Object[3];
                v153[0] = v129;
                v153[1] = aWd;
                v153[2] = v151;
                v405 = InternalUtil.invokeMethodHandle();
                v405 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v405);
                v405 = sub_46EF4360ED20(a1, 6732, v159);
            }
            v104 = new Object[2];
            v109 = Long.valueOf();
            v104[0] = v109;
            v110 = Long.valueOf();
            v104[1] = v110;
            v114 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(6733, v405))) == 0) {
                v328 = Object.lookup();
                return null;
                v330 = new Class[3];
                v330[0] = MethodHandles.Lookup.class;
                v330[1] = String.class;
                v330[2] = MethodType.class;
                v337 = MethodType.methodType();
                return null;
                v409 = v328.findStatic();
                return null;
                v342 = new Class[3];
                v345 = env;
                NativeSupport.raw(a1, v342, 0, Object.class);
                v342[1] = Long.TYPE;
                v342[2] = Long.TYPE;
                v354 = MethodType.methodType();
                v356 = new Object[3];
                v356[0] = v328;
                v356[1] = "\u00cb";
                v356[2] = v354;
                v405 = InternalUtil.invokeMethodHandle();
                v405 = InternalUtil.spreadOf();
                v360 = NewGlobalRef(v405);
                v405 = sub_46EF4360ED20(a1, 6733, v360);
            }
            v116 = new Object[3];
            v116[0] = v114;
            v121 = Long.valueOf();
            v116[1] = v121;
            v122 = Long.valueOf();
            v116[2] = v122;
            v126 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(6735, v405))) == 0) {
                v362 = Object.lookup();
                return null;
                v364 = new Class[3];
                v364[0] = MethodHandles.Lookup.class;
                v364[1] = String.class;
                v364[2] = MethodType.class;
                v371 = MethodType.methodType();
                return null;
                v409 = v362.findStatic();
                return null;
                v376 = new Class[3];
                v376[0] = Object.class;
                v376[1] = Long.TYPE;
                v376[2] = Long.TYPE;
                v385 = MethodType.methodType();
                v387 = new Object[3];
                v387[0] = v362;
                v387[1] = "\u00cb";
                v387[2] = v385;
                v405 = InternalUtil.invokeMethodHandle();
                v405 = InternalUtil.spreadOf();
                v391 = NewGlobalRef(v405);
                v405 = sub_46EF4360ED20(a1, 6735, v391);
            }
            v44 = new Object[3];
            v44[0] = v126;
            // goto LABEL_46;
        }
        if (v407 != 0) {
            if (H5.class == 0) {
                // goto LABEL_86;
            }
            if (H5.class == 0) {
                // goto LABEL_86;
            }
            if (H5.w == 0) {
                // goto LABEL_86;
            }
            v406 = H5.w();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (((int)(NativeSupport.raw(6726, v405))) != 0) {
                // goto LABEL_234;
            }
            // label LABEL_86:
            v94 = NativeSupport.exceptionOccurred();
            // goto LABEL_87;
            v245 = env;
            v261 = NativeSupport.raw(a1, 3, Class.class, 0);
            v245 = env;
            NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
            v245 = env;
            NativeSupport.raw(a1, v261, 1, String.class);
            v245 = env;
            NativeSupport.raw(a1, v261, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_86;
            }
            v268 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            // goto LABEL_86;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_86;
            }
            v270 = env;
            if (self.findStatic != 0) {
                v397 = NativeSupport.raw(a1, aBxes);
                v259.findStatic();
                // goto LABEL_86;
                v245 = env;
                if (Class.class == 0) {
                    // goto LABEL_275;
                }
                v274 = NativeSupport.raw(a1, 3, Class.class, 0, v397, v268, MethodHandles.Lookup.class, v405);
                v245 = env;
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                NativeSupport.raw(a1, v274, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_86;
                }
                v279 = env;
                v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v274[1] = v281;
                v274[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_86;
                }
                v285 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_86;
                }
                v245 = env;
                v287 = NativeSupport.raw(a1, 3, Object.class, 0, v274);
                v287[0] = v259;
                v287[1] = "\u00cb";
                v287[2] = v285;
                v405 = InternalUtil.invokeMethodHandle();
                v405 = InternalUtil.spreadOf();
                v293 = NewGlobalRef(v405);
                v405 = sub_46EF4360ED20(a1, 6726, v293);
                // label LABEL_234:
                v245 = env;
                v246 = NativeSupport.raw(a1, 3, Object.class, 0);
                v246[0] = v406;
                v252 = Long.valueOf();
                v246[1] = v252;
                v253 = Long.valueOf();
                v246[2] = v253;
                v257 = InternalUtil.invokeSpread();
                return null;
                // goto LABEL_86;
                // goto LABEL_275;
                // goto LABEL_86;
                // goto LABEL_275;
                v94 = NativeSupport.raw(a1);
            } else {
                v94 = NativeSupport.raw(a1);
            }
            // label LABEL_87:
            v97 = env;
            if ((NativeSupport.raw(a1, v94, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(6728, v405))) == 0) {
                    v179 = Object.lookup();
                    return null;
                    v181 = new Class[3];
                    v181[0] = MethodHandles.Lookup.class;
                    v181[1] = String.class;
                    v181[2] = MethodType.class;
                    v188 = MethodType.methodType();
                    return null;
                    v179.findStatic();
                    return null;
                    v193 = new Class[3];
                    v193[0] = Object.class;
                    v193[1] = Long.TYPE;
                    v193[2] = Long.TYPE;
                    v202 = MethodType.methodType();
                    v204 = new Object[3];
                    v204[0] = v179;
                    v204[1] = "\u00e7";
                    v204[2] = v202;
                    v405 = InternalUtil.invokeMethodHandle();
                    v405 = InternalUtil.spreadOf();
                    v210 = NewGlobalRef(v405);
                    v405 = sub_46EF4360ED20(a1, 6728, v210);
                }
                v99 = new Object[3];
                v99[0] = v94;
                // goto LABEL_160;
            }
            // goto LABEL_174;
            // goto LABEL_173;
            // label LABEL_275:
            v94 = NativeSupport.raw(a1);
            // goto LABEL_87;
        }
        v407 = 0;
        if (self == 0) {
            v161 = env;
            if (NullPointerException.class == 0) {
                v162 = NativeSupport.raw(a1);
                // label LABEL_155:
                v97 = env;
                if ((NativeSupport.raw(a1, v162, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(6729, v405))) == 0) {
                        v212 = Object.lookup();
                        return null;
                        v214 = new Class[3];
                        v214[0] = MethodHandles.Lookup.class;
                        v214[1] = String.class;
                        v214[2] = MethodType.class;
                        v221 = MethodType.methodType();
                        return null;
                        v212.findStatic();
                        return null;
                        v226 = new Class[3];
                        v226[0] = Object.class;
                        v226[1] = Long.TYPE;
                        v226[2] = Long.TYPE;
                        v235 = MethodType.methodType();
                        v237 = new Object[3];
                        v237[0] = v212;
                        v237[1] = "\u00e7";
                        v237[2] = v235;
                        v405 = InternalUtil.invokeMethodHandle();
                        v405 = InternalUtil.spreadOf();
                        v243 = NewGlobalRef(v405);
                        v405 = sub_46EF4360ED20(a1, 6729, v243);
                    }
                    v99 = new Object[3];
                    v99[0] = v162;
                    // label LABEL_160:
                    v169 = Long.valueOf();
                    v99[1] = v169;
                    v170 = Long.valueOf();
                    v99[2] = v170;
                    v174 = InternalUtil.invokeSpread();
                    if (v174 != 0) {
                        v175 = env;
                        // label LABEL_175:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_169;
                }
                // label LABEL_174:
                v175 = env;
                // goto LABEL_175;
                // label LABEL_173:
                NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
        }
        // label LABEL_154:
        v162 = NativeSupport.exceptionOccurred();
        // goto LABEL_155;
        if (((int)v174) < 0) {
            // goto LABEL_101;
        }
        // label LABEL_36:
        v406 = self.X;
        v406 = H5.Y(v406);
        if (((int)(NativeSupport.raw(6730, v405))) == 0) {
            v295 = Object.lookup();
            return null;
            v297 = new Class[3];
            v297[0] = MethodHandles.Lookup.class;
            v297[1] = String.class;
            v297[2] = MethodType.class;
            v304 = MethodType.methodType();
            return null;
            v295.findStatic();
            return null;
            v309 = new Class[3];
            v309[0] = Object.class;
            v309[1] = Long.TYPE;
            v309[2] = Long.TYPE;
            v318 = MethodType.methodType();
            v320 = new Object[3];
            v320[0] = v295;
            v320[1] = "\u00cb";
            v320[2] = v318;
            v405 = InternalUtil.invokeMethodHandle();
            v405 = InternalUtil.spreadOf();
            v326 = NewGlobalRef(v405);
            v405 = sub_46EF4360ED20(a1, 6730, v326);
        }
        v44 = new Object[3];
        v44[0] = v406;
        // label LABEL_46:
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v54 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef426e7bd0  ((SIILa/IR;)V)
    // lift confidence: low
    private void lambda$attemptEating$1(short arg0, int arg1, int arg2, IR arg3) {
            long v11;
            long v12;
            long v16;
            long v17;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v33;
            long v36;
            long v38;
            long v45;
            long v50;
            long v59;
            long v61;
            long v67;
            long v72;
            long v73;
            long v78;
            long v84;
            Object[] v85 = new Object[5];
            Object[] v86 = new Object[9];

        v84 = (arg2 | (((long)arg0) << 48)) | (((long)arg1) << 16);
        v11 = v84 ^ x7.a;
        v12 = (v84 ^ x7.a) ^ 0x31BEEB9C3C9E;
        if (IR.class == 0) {
            // goto LABEL_8;
        }
        if (IR.class == 0) {
            // goto LABEL_8;
        }
        v16 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        if (arg3 != NativeSupport.raw(a1, IR.class, IR.N)) {
            return;
        }
        if (Object.class == 0) {
            // goto LABEL_8;
        }
        // goto LABEL_8;
        if (Long.class == 0) {
            // goto LABEL_8;
        }
        if (Long.class == 0) {
            // goto LABEL_8;
        }
        v72 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_74;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        v73 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        v12[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        if (Boolean.class == 0) {
            // goto LABEL_8;
        }
        if (Boolean.class == 0) {
            // goto LABEL_8;
        }
        v72 = env;
        if (Boolean.valueOf == 0) {
            // label LABEL_74:
            v17 = NativeSupport.raw(a1);
            // goto LABEL_9;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_8:
            v17 = NativeSupport.exceptionOccurred();
            // goto LABEL_9;
        }
        v78 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+2);
        if (1 != 0) {
            1[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_8;
            }
            if (x7.class == 0) {
                // goto LABEL_8;
            }
            if (self.u == 0) {
                // goto LABEL_8;
            }
            self.u(1);
            return;
            // goto LABEL_8;
        }
        v16 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_8;
        v17 = NativeSupport.raw(a1);
        // label LABEL_9:
        v20 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_24;
        }
        if ((NativeSupport.raw(a1, v17, Pl.class)) == 0) {
            // label LABEL_24:
            v33 = env;
            // goto LABEL_25;
        }
        if (((int)(NativeSupport.raw(6725, stack))) == 0) {
            v36 = Object.lookup();
            return;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            return;
            v36.findStatic();
            return;
            v50 = new Class[3];
            v50[0] = Object.class;
            v50[1] = Long.TYPE;
            v50[2] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "\u00e7";
            v61[2] = v59;
            v67 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v22 = new Object[3];
        v22[0] = v17;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            v33 = env;
            // label LABEL_25:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef426e8aa0  ((IBI)La/CPu;)
    // lift confidence: low
    private CPu lambda$attemptEating$0(int arg0, byte arg1, int arg2) {
            long v10;
            long v11;
            long v16;
            long v22;
            long v25;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            byte v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v53;
            long v54;
            long v58;
            long v64;
            long v66;
            long v69;
            long v73;
            long v75;
            long v81;
            long v83;
            long v89;
            long v93;
            long v95;
            long v101;
            long v103;
            long v110;
            long v112;
            long v117;
            long v118;
            long v123;
            long v125;
            long v128;
            long v129;
            long v131;
            long v133;
            long v138;
            long v139;
            long v143;
            long v144;
            long v148;
            long v150;
            long v157;
            long v162;
            long v171;
            long v173;
            long v179;
            long v181;
            long v183;
            long v189;
            long v193;
            long v198;
            long v200;
            long v201;

        v198 = ((arg2 & 0xFFFFFF) | (((long)arg0) << 32)) | (arg1 << 24);
        v10 = v198 ^ x7.a;
        v11 = (v198 ^ x7.a) ^ 0x39D29B8A31B0;
        return null;
        v16 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        v198 = self.J(v11);
        if (v198 == 0) {
            return null;
        }
        if (H5.class == 0) {
            // goto LABEL_20;
        }
        if (H5.class == 0) {
            // goto LABEL_20;
        }
        if (H5.w == 0) {
            // goto LABEL_20;
        }
        v198 = H5.w();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (((int)(NativeSupport.raw(6727, v200))) != 0) {
            // label LABEL_45:
            v46 = env;
            v47 = NativeSupport.raw(a1, 3, Object.class, 0);
            v47[0] = v198;
            v53 = Long.valueOf();
            v47[1] = v53;
            v54 = Long.valueOf();
            v47[2] = v54;
            v58 = InternalUtil.invokeSpread();
            v198 = (int)(v58.booleanValue());
            if (((int)v198) != 0) {
                v198 = CPu.B(v198);
            }
            return null;
            // goto LABEL_20;
            // goto LABEL_160;
        }
        // label LABEL_20:
        v22 = NativeSupport.exceptionOccurred();
        // goto LABEL_21;
        v46 = env;
        if (Class.class == 0) {
            // goto LABEL_160;
        }
        v66 = NativeSupport.raw(a1, 3, Class.class, 0);
        v46 = env;
        // label LABEL_160:
        v22 = NativeSupport.raw(a1);
        // goto LABEL_21;
        NativeSupport.raw(a1, v66, 2, v69);
        if (methodType == 0) {
            // goto LABEL_20;
        }
        v73 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        // goto LABEL_20;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_20;
        }
        v75 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v64.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            if (Boolean.class == 0) {
                // goto LABEL_20;
            }
            v81 = env;
            v201 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v46 = env;
            if (Class.class == 0) {
                // goto LABEL_160;
            }
            v83 = NativeSupport.raw(a1, 3, Class.class, 0);
            v46 = env;
            if (Object.class == 0) {
                // goto LABEL_160;
            }
            NativeSupport.raw(a1, v83, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_20;
            }
            v81 = env;
            v89 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v83[1] = v89;
            v83[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_20;
            }
            v93 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            v46 = env;
            v95 = NativeSupport.raw(a1, 3, Object.class, 0, v83, v73);
            v95[0] = v64;
            v95[1] = "\u00cb";
            v95[2] = v93;
            v200 = InternalUtil.invokeMethodHandle();
            v200 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(a1, 6727, v101);
            // goto LABEL_45;
            // goto LABEL_20;
            // goto LABEL_160;
            v22 = NativeSupport.raw(a1);
        } else {
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_21:
        v25 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_38;
        }
        if ((NativeSupport.raw(a1, v22, Pl.class)) == 0) {
            v41 = v22 instanceof Pl;
            // goto LABEL_113;
        }
        if (((int)(NativeSupport.raw(6731, v200))) != 0) {
            // label LABEL_24:
            v28 = env;
            v29 = NativeSupport.raw(a1, 3, Object.class, 0);
            v29[0] = v22;
            v35 = Long.valueOf();
            v29[1] = v35;
            v36 = Long.valueOf();
            v29[2] = v36;
            v40 = InternalUtil.invokeSpread();
            if (v40 != 0) {
                Throw();
            } else {
                v181 = env;
                if (NullPointerException.class == 0) {
                    v44 = NativeSupport.raw(a1);
                    // goto LABEL_111;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_43;
            // label LABEL_110:
            v44 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        v43 = Object.lookup();
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_110;
        }
        v103 = NativeSupport.raw(a1, 3, Class.class, 0);
        v28 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
        v28 = env;
        if (String.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v103, 1, String.class);
        v28 = env;
        if (MethodType.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v103, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_43;
        }
        v110 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        // goto LABEL_43;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_43;
        }
        v112 = env;
        if (self.findStatic == 0) {
            v44 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        v193 = NativeSupport.raw(a1, aBxes);
        v43.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v117 = env;
        v118 = NativeSupport.raw(a1, 3, Class.class, 0, v193, v110);
        v117 = env;
        NativeSupport.raw(a1, v118, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_109;
        }
        v123 = env;
        if (Long.TYPE == 0) {
            v129 = NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        v125 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v118[1] = v125;
        v118[2] = Long.TYPE;
        // label LABEL_109:
        // label LABEL_177:
        if ((v129 instanceof Pl) == 0) {
            v144 = env;
            // goto LABEL_159;
        }
        // goto LABEL_115;
        v117 = env;
        v183 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
        v183[0] = v43;
        v183[1] = "\u00e7";
        v183[2] = v128;
        v200 = InternalUtil.invokeMethodHandle();
        v200 = InternalUtil.spreadOf();
        v189 = NewGlobalRef(v200);
        v200 = sub_46EF4360ED20(a1, 6731, v189);
        // goto LABEL_24;
        // goto LABEL_109;
        v129 = NativeSupport.raw(a1);
        // goto LABEL_177;
        NativeSupport.exceptionOccurred();
        // label LABEL_38:
        // label LABEL_158:
        v144 = env;
        // goto LABEL_159;
        // label LABEL_43:
        v44 = NativeSupport.exceptionOccurred();
        // label LABEL_111:
        v131 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        v41 = NativeSupport.raw(a1, v44, Pl.class);
        // label LABEL_113:
        if (v41 == 0) {
            // goto LABEL_158;
        }
        // label LABEL_115:
        if (((int)(NativeSupport.raw(6734, v200))) == 0) {
            v148 = Object.lookup();
            return null;
            v150 = new Class[3];
            v150[0] = MethodHandles.Lookup.class;
            v150[1] = String.class;
            v150[2] = MethodType.class;
            v157 = MethodType.methodType();
            return null;
            v148.findStatic();
            return null;
            v162 = new Class[3];
            v162[0] = Object.class;
            v162[1] = Long.TYPE;
            v162[2] = Long.TYPE;
            v171 = MethodType.methodType();
            v173 = new Object[3];
            v173[0] = v148;
            v173[1] = "\u00e7";
            v173[2] = v171;
            v200 = InternalUtil.invokeMethodHandle();
            v200 = InternalUtil.spreadOf();
            v179 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(a1, 6734, v179);
        }
        v133 = new Object[3];
        v133[0] = v44;
        v138 = Long.valueOf();
        v133[1] = v138;
        v139 = Long.valueOf();
        v133[2] = v139;
        v143 = InternalUtil.invokeSpread();
        if (v143 != 0) {
            v144 = env;
            // label LABEL_159:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_127;
    }

    // native EA: 0x46ef426eac70  ((JLa/Pg;)Z)
    // lift confidence: low
    private boolean lambda$findGappleSlot$0(long arg0, Pg arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v29;
            long v31;
            long v34;
            long v42;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            long v87;
            long v88;
            long v90;
            long v96;
            long v97;
            long v100;
            long v107;
            long v109;
            long v115;
            long v116;
            long v121;
            long v123;
            long v126;
            long v127;
            long v131;
            long v136;
            long v137;
            long v141;
            long v142;
            long v145;
            long v147;
            long v154;
            long v159;
            long v168;
            long v170;
            long v176;
            long v178;
            long v183;
            long v184;
            long v186;
            long v188;
            long v190;
            long v194;
            long v196;
            long v203;
            long v211;
            long v218;
            long v223;
            long v224;
            long v230;
            long v234;
            long v237;
            long v238;
            long v242;
            long v244;
            long v247;
            long v256;
            long v262;
            long v267;
            long v268;
            long v270;
            long v272;
            long v274;
            long v278;
            long v283;
            long v289;
            long v290;
            long v300;
            long v311;
            long v323;
            long v324;
            long v330;
            long v332;
            long v335;
            long v338;
            long v339;
            long v341;
            long v345;
            long v347;
            long v351;
            long v361;
            long v362;
            long v364;
            long v366;
            long v368;
            long v372;
            long v377;
            long v387;
            long v390;
            long v391;
            long v405;
            long v418;
            long v419;
            long v421;
            long v425;
            long v427;
            long v430;
            long v433;
            long v436;
            long v444;
            long v445;
            long v454;
            long v455;
            long v457;
            long v459;
            long v461;
            long v465;
            long v479;
            long v484;
            long v491;
            long v493;
            long v494;
            long v496;
            long v501;
            long v503;
            long v506;
            long v516;
            long v517;
            long v529;
            long v531;
            long v532;
            long v538;
            long v544;
            long v549;
            long v557;
            long v561;
            long v563;
            long v566;
            long v570;
            long v571;
            long v572;
            long v575;

        v11 = x7.a ^ arg0;
        if (((int)(NativeSupport.raw(6736, v570))) == 0) {
            v31 = Object.lookup();
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v42 = MethodType.methodType();
            v31.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v31;
            v61[1] = "\u00e7";
            v61[2] = v59;
            v570 = InternalUtil.invokeMethodHandle();
            v570 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v570);
            v570 = sub_46EF4360ED20(a1, 6736, v67);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v571 = v23.intValue();
        v572 = v11 ^ 0x71865E64256;
        v571 = self.J(v572);
        if (NativeSupport.hasException()) {
            v27 = NativeSupport.exceptionOccurred();
            v29 = env;
            if (Pl.class == 0) {
                // goto LABEL_198;
            }
            if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
                // goto LABEL_199;
            }
            // goto LABEL_56;
        }
        if ((v571 == 0) || (((int)v571) == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(6738, v570))) == 0) {
            if (Object.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (lookup == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v178 = Object.lookup();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v97 = NativeSupport.exceptionOccurred();
            v29 = env;
            if (Pl.class == 0) {
                // goto LABEL_198;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                // goto LABEL_199;
            }
            // goto LABEL_161;
            v183 = env;
            if (Class.class == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v184 = NativeSupport.raw(a1, 3, Class.class, 0);
            v186 = env;
            if (MethodHandles.Lookup.class == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
            v188 = env;
            if (String.class == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, v184, 1, String.class);
            v190 = env;
            if (MethodType.class == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, v184, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v97 = NativeSupport.exceptionOccurred();
            v29 = env;
            if (Pl.class == 0) {
                // goto LABEL_198;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                // goto LABEL_199;
            }
            // goto LABEL_161;
            if (MethodHandles.Lookup.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v211 = env;
            if (self.findStatic == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v561 = NativeSupport.raw(a1, aBxes);
            v575 = v178.findStatic();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v97 = NativeSupport.exceptionOccurred();
            v29 = env;
            if (Pl.class == 0) {
                // goto LABEL_198;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                // goto LABEL_199;
            }
            // goto LABEL_161;
            v237 = env;
            if (Class.class == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v238 = NativeSupport.raw(a1, 2, Class.class, 0, v561, v194, MethodHandles.Lookup.class, v570);
            if (Long.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v242 = env;
            if (Long.TYPE == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v238[0] = v244;
            v238[1] = Long.TYPE;
            if (MethodType.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v247 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v289 = env;
            if (Object.class == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v290 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
            v290[0] = v178;
            v290[1] = aWd;
            v290[2] = v247;
            if (InternalUtil.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v570 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.spreadOf == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v570 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v332 = NewGlobalRef(v570);
            v570 = sub_46EF4360ED20(a1, 6738, v332);
        }
        v73 = env;
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        v90 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_73;
        }
        v96 = Long.valueOf();
        v90[0] = v96;
        if (NativeSupport.hasException()) {
            v97 = NativeSupport.exceptionOccurred();
            v29 = env;
            if (Pl.class == 0) {
                // goto LABEL_198;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                // goto LABEL_199;
            }
        } else {
            v196 = Long.valueOf();
            v90[1] = v196;
            if (Long.invokeSpread == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v203 = Long.invokeSpread();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (((int)(NativeSupport.raw(6739, v570))) == 0) {
                if (Object.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (lookup == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v234 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
                v267 = env;
                if (Class.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v268 = NativeSupport.raw(a1, 3, Class.class, 0);
                v270 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v268, 0, MethodHandles.Lookup.class);
                v272 = env;
                if (String.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v268, 1, String.class);
                v274 = env;
                if (MethodType.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v268, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v278 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
                if (MethodHandles.Lookup.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v311 = env;
                if (self.findStatic == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v563 = NativeSupport.raw(a1, aBxes);
                v234.findStatic();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
                v338 = env;
                if (Class.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v339 = NativeSupport.raw(a1, 3, Class.class, 0, v563, v278, MethodHandles.Lookup.class);
                v341 = env;
                if (Object.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v339, 0, Object.class);
                if (Long.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v345 = env;
                if (Long.TYPE == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v339[1] = v347;
                v339[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v351 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v390 = env;
                if (Object.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v391 = NativeSupport.raw(a1, 3, Object.class, 0, v339);
                v391[0] = v234;
                v391[1] = "\u00cb";
                v391[2] = v351;
                if (InternalUtil.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v570 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (InternalUtil.spreadOf == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v570 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v436 = NewGlobalRef(v570);
                v570 = sub_46EF4360ED20(a1, 6739, v436);
            }
            v223 = env;
            if (Object.class == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v224 = NativeSupport.raw(a1, 3, Object.class, 0, v90);
            v224[0] = v203;
            if (Long.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (Long.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (Long.valueOf == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v230 = Long.valueOf();
            v224[1] = v230;
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v283 = Long.valueOf();
            v224[2] = v283;
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.invokeSpread == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v300 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (((int)(NativeSupport.raw(6740, v570))) == 0) {
                if (Object.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (lookup == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v335 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
                v361 = env;
                if (Class.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v362 = NativeSupport.raw(a1, 3, Class.class, 0);
                v364 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v362, 0, MethodHandles.Lookup.class);
                v366 = env;
                if (String.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v362, 1, String.class);
                v368 = env;
                if (MethodType.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v362, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v372 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
                if (MethodHandles.Lookup.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v405 = env;
                if (self.findStatic == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v566 = NativeSupport.raw(a1, aBxes);
                v575 = v335.findStatic();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
                v418 = env;
                if (Class.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v419 = NativeSupport.raw(a1, 3, Class.class, 0, v566, v372, MethodHandles.Lookup.class);
                v421 = env;
                if (Object.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v419, 0, Object.class);
                if (Long.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v425 = env;
                if (Long.TYPE == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v427 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v419[1] = v427;
                v419[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v430 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v444 = env;
                if (Object.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v445 = NativeSupport.raw(a1, 3, Object.class, 0, v419);
                v445[0] = v335;
                v445[1] = "\u00cb";
                v445[2] = v430;
                if (InternalUtil.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v570 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (InternalUtil.spreadOf == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v570 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v484 = NewGlobalRef(v570);
                v570 = sub_46EF4360ED20(a1, 6740, v484);
            }
            v323 = env;
            if (Object.class == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v324 = NativeSupport.raw(a1, 3, Object.class, 0, v224);
            v324[0] = v300;
            if (Long.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (Long.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (Long.valueOf == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v330 = Long.valueOf();
            v324[1] = v330;
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v377 = Long.valueOf();
            v324[2] = v377;
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.invokeSpread == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v387 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (((int)(NativeSupport.raw(6743, v570))) == 0) {
                if (Object.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (lookup == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v433 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
                v454 = env;
                if (Class.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v455 = NativeSupport.raw(a1, 3, Class.class, 0);
                v457 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v455, 0, MethodHandles.Lookup.class);
                v459 = env;
                if (String.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v455, 1, String.class);
                v461 = env;
                if (MethodType.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v455, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v465 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
                if (MethodHandles.Lookup.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v479 = env;
                if (self.findStatic == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, aBxes);
                v433.findStatic();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (Boolean.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v491 = env;
                if (Boolean.TYPE == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v493 = env;
                if (Class.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v494 = NativeSupport.raw(a1, 4, Class.class, 0);
                v496 = env;
                if (Object.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, v494, 0, Object.class);
                v494[1] = Object.class;
                if (Long.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v501 = env;
                if (Long.TYPE == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v503 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v494[2] = v503;
                v494[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v506 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v516 = env;
                if (Object.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v517 = NativeSupport.raw(a1, 3, Object.class, 0, v494, v465);
                v517[0] = v433;
                v517[1] = "\u00cb";
                v517[2] = v506;
                if (InternalUtil.class == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v570 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                if (InternalUtil.spreadOf == 0) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v570 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v97 = NativeSupport.exceptionOccurred();
                    v29 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_199;
                    }
                    // goto LABEL_161;
                }
                v529 = NewGlobalRef(v570);
                v570 = sub_46EF4360ED20(a1, 6743, v529);
            }
            v531 = env;
            if (Object.class == 0) {
                v97 = NativeSupport.raw(a1);
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v532 = NativeSupport.raw(a1, 4, Object.class, 0, v324);
            v532[0] = v387;
            v532[1] = arg1;
            if (Long.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (Long.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (Long.valueOf == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v538 = Long.valueOf();
            v532[2] = v538;
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v544 = Long.valueOf();
            v532[3] = v544;
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (InternalUtil.invokeSpread == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v549 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (Boolean.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            if (self.booleanValue == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v29 = env;
                if (Pl.class == 0) {
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_199;
                }
                // goto LABEL_161;
            }
            v571 = (int)(v549.booleanValue());
            return false;
            v97 = NativeSupport.exceptionOccurred();
            v29 = env;
            if (Pl.class == 0) {
                // goto LABEL_198;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                // goto LABEL_199;
            }
            // goto LABEL_161;
            v97 = NativeSupport.exceptionOccurred();
            v29 = env;
            if (Pl.class == 0) {
                // goto LABEL_198;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                // goto LABEL_199;
            }
        }
        // label LABEL_161:
        // goto LABEL_110;
        v69 = env;
        if (NullPointerException.class == 0) {
            v70 = NativeSupport.raw(a1);
            // goto LABEL_54;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v70 = NativeSupport.exceptionOccurred();
        // label LABEL_54:
        v29 = env;
        if (Pl.class == 0) {
            // goto LABEL_198;
        }
        if ((NativeSupport.raw(a1, v70, Pl.class)) == 0) {
            // goto LABEL_199;
        }
        // label LABEL_56:
        if (((int)(NativeSupport.raw(6737, v570))) != 0) {
            // goto LABEL_57;
        }
        if (Object.class == 0) {
            // goto LABEL_73;
        }
        if (lookup == 0) {
            // goto LABEL_73;
        }
        v87 = Object.lookup();
        // goto LABEL_73;
        v73 = env;
        if (Class.class == 0) {
            // goto LABEL_106;
        }
        v100 = NativeSupport.raw(a1, 3, Class.class, 0);
        v73 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
        v73 = env;
        if (String.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v100, 1, String.class);
        v73 = env;
        if (MethodType.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v100, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_73;
        }
        v107 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        // goto LABEL_73;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_73;
        }
        v109 = env;
        if (self.findStatic == 0) {
            v88 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v557 = NativeSupport.raw(a1, aBxes);
        v87.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_199;
        }
        v115 = env;
        v116 = NativeSupport.raw(a1, 3, Class.class, 0, v557, v107, MethodHandles.Lookup.class, v570);
        v115 = env;
        NativeSupport.raw(a1, v116, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        v121 = env;
        if (Long.TYPE == 0) {
            v127 = NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v116[1] = v123;
        v116[2] = Long.TYPE;
        // label LABEL_105:
        // label LABEL_288:
        if ((v127 instanceof Pl) == 0) {
            v142 = env;
            // goto LABEL_200;
        }
        // goto LABEL_110;
        v115 = env;
        v256 = NativeSupport.raw(a1, 3, Object.class, 0, v116);
        v256[0] = v87;
        v256[1] = "\u00e7";
        v256[2] = v126;
        v570 = InternalUtil.invokeMethodHandle();
        v570 = InternalUtil.spreadOf();
        v262 = NewGlobalRef(v570);
        v570 = sub_46EF4360ED20(a1, 6737, v262);
        // label LABEL_57:
        v73 = env;
        v74 = NativeSupport.raw(a1, 3, Object.class, 0);
        v74[0] = v127;
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_73;
        }
        v80 = Long.valueOf();
        v74[1] = v80;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v81 = Long.valueOf();
        v74[2] = v81;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_73;
        }
        v85 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (v85 != 0) {
            Throw();
            // label LABEL_73:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_107;
        }
        v218 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_73;
        v88 = NativeSupport.raw(a1);
        // label LABEL_107:
        v29 = env;
        if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
            // label LABEL_110:
            if (((int)(NativeSupport.raw(6744, v570))) == 0) {
                v145 = Object.lookup();
                return false;
                v147 = new Class[3];
                v147[0] = MethodHandles.Lookup.class;
                v147[1] = String.class;
                v147[2] = MethodType.class;
                v154 = MethodType.methodType();
                return false;
                v145.findStatic();
                return false;
                v159 = new Class[3];
                v159[0] = Object.class;
                v159[1] = Long.TYPE;
                v159[2] = Long.TYPE;
                v168 = MethodType.methodType();
                v170 = new Object[3];
                v170[0] = v145;
                v170[1] = "\u00e7";
                v170[2] = v168;
                v570 = InternalUtil.invokeMethodHandle();
                v570 = InternalUtil.spreadOf();
                v176 = NewGlobalRef(v570);
                v570 = sub_46EF4360ED20(a1, 6744, v176);
            }
            v131 = new Object[3];
            v131[0] = v88;
            v136 = Long.valueOf();
            v131[1] = v136;
            v137 = Long.valueOf();
            v131[2] = v137;
            v141 = InternalUtil.invokeSpread();
            if (v141 == 0) {
                return false;
            }
            v142 = env;
            // label LABEL_200:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_199:
        v142 = env;
        // goto LABEL_200;
        // label LABEL_198:
        NativeSupport.raw(a1);
        // goto LABEL_199;
        // label LABEL_106:
        v88 = NativeSupport.raw(a1);
        // goto LABEL_107;
        // goto LABEL_105;
        v127 = NativeSupport.raw(a1);
        // goto LABEL_288;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef426f2500  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef426f2510  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4DF2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (x7.c == 0) {
            // goto LABEL_206;
        }
        v158 = x7.c.get(v9);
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
        if (x7.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= x7.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(x7.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(x7.b, v40, 2);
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
        if (x7.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = x7.f.get(v158);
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
            if (((int)(NativeSupport.raw(6741, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 6741, v119);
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
            if (((int)(NativeSupport.raw(6742, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 6742, v125);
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
                        if (((int)(NativeSupport.raw(6746, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x370078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 6746, v155);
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
            if (x7.class == 0) {
                // goto LABEL_185;
            }
            if (x7.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (x7.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, x7.class, x7.f);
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
        if (x7.c == 0) {
            // goto LABEL_206;
        }
        v158 = x7.c.putIfAbsent(v9);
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

    // native EA: 0x46ef426f47f0  ((IJIIJ)I)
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

    // native EA: 0x46ef426f48c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = x7.a(v73);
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

    // native EA: 0x46ef426f54c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (x7.class == 0) {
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
        if (((int)(NativeSupport.raw(6747, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 6747, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(6748, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 6748, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(6749, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 6749, v86);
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

    // native EA: 0x46ef426f6730  ((JJ)I)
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
        if (x7.class == 0) {
            // goto LABEL_138;
        }
        if (x7.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (x7.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= x7.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (x7.j[0] != 0) {
            // goto LABEL_7;
        }
        if (x7.class == 0) {
            // goto LABEL_138;
        }
        if (x7.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (x7.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= x7.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((x7.h[0] != 0) && ((x7.h[0] instanceof String) != 0)) {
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
                    v62 = ((-3) + ((v5 >> 35) & 0x7F)) + ((((-3) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = x7.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (x7.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = x7.h[0].toCharArray();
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
                        if (x7.class == 0) {
                            break;
                        }
                        if (x7.j == 0) {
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
                        if (x7.j == 0) {
                            // goto LABEL_135;
                        }
                        x7.j[(int)v6] = v50;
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

    // native EA: 0x46ef426f75f0  (()V)
    // lift confidence: low
    private static void a() {
            long v45;
            long v47;
            long v49;
            long v51;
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
            long v113;
            long v115;
            long v117;
            long v119;
            long v121;
            long v123;
            long v125;
            long v127;
            long v129;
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
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v365;
            long v367;
            long v369;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v384;
            long v385;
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
            Object[] v596 = new Object[2];
            Object[] v598 = new Object[3];
            Object[] v601 = new Object[4];
            Object[] v603 = new Object[4];
            Object[] v605 = new Object[5];
            Object[] v608 = new Object[5];
            Object[] v611 = new Object[6];
            Object[] v614 = new Object[8];
            Object[] v617 = new Object[8];
            Object[] v620 = new Object[8];
            Object[] v623 = new Object[8];
            Object[] v636 = new Object[8];
            Object[] v649 = new Object[8];
            Object[] v652 = new Object[8];
            Object[] v655 = new Object[8];
            Object[] v658 = new Object[8];
            Object[] v661 = new Object[4];
            Object[] v662 = new Object[4];
            Object[] v663 = new Object[4];
            Object[] v664 = new Object[7];
            Object[] v666 = new Object[6];
            Object[] v668 = new Object[8];
            Object[] v670 = new Object[8];
            Object[] v672 = new Object[8];
            Object[] v674 = new Object[8];
            Object[] v676 = new Object[8];
            Object[] v678 = new Object[8];
            Object[] v680 = new Object[6];
            Object[] v681 = new Object[6];
            Object[] v682 = new Object[6];
            Object[] v683 = new Object[6];
            Object[] v684 = new Object[6];
            Object[] v685 = new Object[6];
            Object[] v686 = new Object[6];
            Object[] v687 = new Object[6];
            Object[] v688 = new Object[6];
            Object[] v689 = new Object[6];
            Object[] v690 = new Object[6];
            Object[] v691 = new Object[6];
            Object[] v692 = new Object[6];
            Object[] v693 = new Object[6];
            Object[] v694 = new Object[6];
            Object[] v695 = new Object[6];
            Object[] v696 = new Object[6];
            Object[] v697 = new Object[6];
            Object[] v698 = new Object[6];
            Object[] v699 = new Object[6];
            Object[] v700 = new Object[6];
            Object[] v701 = new Object[6];
            Object[] v702 = new Object[6];
            Object[] v703 = new Object[6];
            Object[] v704 = new Object[6];
            Object[] v705 = new Object[11];

        if (((int)(NativeSupport.raw(6750, v469))) != 0) {
            if (x7.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0xE003E006E004D);
            v469 = v49.intern();
            v51 = NewGlobalRef(v469);
            v469 = sub_46EF4360ED20(env, 6750, v51);
            if (x7.h != 0) {
                // label LABEL_7:
                x7.h[0] = v469;
                x7.h[1] = Float.TYPE;
                if (((int)(NativeSupport.raw(6751, v468))) != 0) {
                    if (x7.j != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v468 = v53.intern();
                    v55 = NewGlobalRef(v468);
                    v468 = sub_46EF4360ED20(env, 6751, v55);
                    if (x7.j != 0) {
                        // label LABEL_17:
                        x7.j[1] = v468;
                        if (((int)(NativeSupport.raw(6752, v467))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x5900210046003A);
                            v467 = v56.intern();
                            v58 = NewGlobalRef(v467);
                            v467 = sub_46EF4360ED20(env, 6752, v58);
                        }
                        x7.h[2] = v467;
                        x7.h[3] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(6753, v466))) != 0) {
                            if (x7.j != 0) {
                                // goto LABEL_30;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v59 = NativeSupport.newString(stack);
                            v466 = v59.intern();
                            v61 = NewGlobalRef(v466);
                            v466 = sub_46EF4360ED20(env, 6753, v61);
                            if (x7.j != 0) {
                                // label LABEL_30:
                                x7.j[3] = v466;
                                if (((int)(NativeSupport.raw(6754, v465))) != 0) {
                                } else {
                                    __rdtsc();
                                    v62 = NativeSupport.newString(&0x21000F00220051);
                                    v465 = v62.intern();
                                    v64 = NewGlobalRef(v465);
                                    v465 = sub_46EF4360ED20(env, 6754, v64);
                                }
                                x7.h[4] = v465;
                                x7.h[5] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(6755, v464))) != 0) {
                                    if (x7.j != 0) {
                                        // label LABEL_43:
                                        x7.j[5] = v464;
                                        if (((int)(NativeSupport.raw(6756, v463))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v68 = NativeSupport.newString(&0x7E0046002A0074);
                                            v463 = v68.intern();
                                            v70 = NewGlobalRef(v463);
                                            v463 = sub_46EF4360ED20(env, 6756, v70);
                                        }
                                        x7.h[6] = v463;
                                        if (((int)(NativeSupport.raw(6757, v462))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v71 = NativeSupport.newString(&0x6E001D003E001B);
                                            v462 = v71.intern();
                                            v73 = NewGlobalRef(v462);
                                            v462 = sub_46EF4360ED20(env, 6757, v73);
                                        }
                                        x7.h[7] = v462;
                                        if (((int)(NativeSupport.raw(6758, v461))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v74 = NativeSupport.newString(&7536735);
                                            v461 = v74.intern();
                                            v76 = NewGlobalRef(v461);
                                            v461 = sub_46EF4360ED20(env, 6758, v76);
                                        }
                                        x7.h[8] = v461;
                                        if (((int)(NativeSupport.raw(6759, v460))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v77 = NativeSupport.newString(&0x2F006B00690065);
                                            v460 = v77.intern();
                                            v79 = NewGlobalRef(v460);
                                            v460 = sub_46EF4360ED20(env, 6759, v79);
                                        }
                                        x7.h[9] = v460;
                                        if (((int)(NativeSupport.raw(6760, v459))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x42003300660033);
                                            v459 = v80.intern();
                                            v82 = NewGlobalRef(v459);
                                            v459 = sub_46EF4360ED20(env, 6760, v82);
                                        }
                                        x7.h[10] = v459;
                                        x7.h[11] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(6761, v458))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v45 = NativeSupport.newString(stack);
                                            v458 = v45.intern();
                                            v47 = NewGlobalRef(v458);
                                            v458 = sub_46EF4360ED20(env, 6761, v47);
                                        }
                                        if (x7.j != 0) {
                                            x7.j[11] = v458;
                                            if (((int)(NativeSupport.raw(6762, v457))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v83 = NativeSupport.newString(stack);
                                                v457 = v83.intern();
                                                v85 = NewGlobalRef(v457);
                                                v457 = sub_46EF4360ED20(env, 6762, v85);
                                            }
                                            x7.h[12] = v457;
                                            if (((int)(NativeSupport.raw(6763, v456))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x52002E007E005D);
                                                v456 = v87.intern();
                                                v89 = NewGlobalRef(v456);
                                                v456 = sub_46EF4360ED20(env, 6763, v89);
                                            }
                                            x7.h[13] = v456;
                                            if (((int)(NativeSupport.raw(6764, v455))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x6100050036003E);
                                                v455 = v91.intern();
                                                v93 = NewGlobalRef(v455);
                                                v455 = sub_46EF4360ED20(env, 6764, v93);
                                            }
                                            x7.h[14] = v455;
                                            if (((int)(NativeSupport.raw(6765, v454))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v95 = NativeSupport.newString(stack);
                                                v454 = v95.intern();
                                                v97 = NewGlobalRef(v454);
                                                v454 = sub_46EF4360ED20(env, 6765, v97);
                                            }
                                            x7.h[15] = v454;
                                            if (((int)(NativeSupport.raw(6766, v453))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x5A004200530025);
                                                v453 = v99.intern();
                                                v101 = NewGlobalRef(v453);
                                                v453 = sub_46EF4360ED20(env, 6766, v101);
                                            }
                                            x7.h[16] = v453;
                                            if (((int)(NativeSupport.raw(6767, v452))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v452 = v103.intern();
                                                v105 = NewGlobalRef(v452);
                                                v452 = sub_46EF4360ED20(env, 6767, v105);
                                            }
                                            x7.h[17] = v452;
                                            if (((int)(NativeSupport.raw(6768, v451))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x45000900380021);
                                                v451 = v107.intern();
                                                v109 = NewGlobalRef(v451);
                                                v451 = sub_46EF4360ED20(env, 6768, v109);
                                            }
                                            x7.h[18] = v451;
                                            if (((int)(NativeSupport.raw(6769, v450))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&6553642);
                                                v450 = v111.intern();
                                                v113 = NewGlobalRef(v450);
                                                v450 = sub_46EF4360ED20(env, 6769, v113);
                                            }
                                            x7.h[19] = v450;
                                            if (((int)(NativeSupport.raw(6770, v449))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v115 = NativeSupport.newString(&0x650003001A0028);
                                                v449 = v115.intern();
                                                v117 = NewGlobalRef(v449);
                                                v449 = sub_46EF4360ED20(env, 6770, v117);
                                            }
                                            x7.h[20] = v449;
                                            if (((int)(NativeSupport.raw(6771, v448))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v119 = NativeSupport.newString(&0x46004E001B0014);
                                                v448 = v119.intern();
                                                v121 = NewGlobalRef(v448);
                                                v448 = sub_46EF4360ED20(env, 6771, v121);
                                            }
                                            x7.h[21] = v448;
                                            if (((int)(NativeSupport.raw(6772, v447))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v123 = NativeSupport.newString(&0x62005E003D0038);
                                                v447 = v123.intern();
                                                v125 = NewGlobalRef(v447);
                                                v447 = sub_46EF4360ED20(env, 6772, v125);
                                            }
                                            x7.h[22] = v447;
                                            if (((int)(NativeSupport.raw(6773, v446))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v127 = NativeSupport.newString(&0x4B00200017005A);
                                                v446 = v127.intern();
                                                v129 = NewGlobalRef(v446);
                                                v446 = sub_46EF4360ED20(env, 6773, v129);
                                            }
                                            x7.h[23] = v446;
                                            if (((int)(NativeSupport.raw(6774, v445))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(&0x73004B00430056);
                                                v445 = v131.intern();
                                                v133 = NewGlobalRef(v445);
                                                v445 = sub_46EF4360ED20(env, 6774, v133);
                                            }
                                            x7.h[24] = v445;
                                            if (((int)(NativeSupport.raw(6775, v444))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v444 = v135.intern();
                                                v137 = NewGlobalRef(v444);
                                                v444 = sub_46EF4360ED20(env, 6775, v137);
                                            }
                                            x7.h[25] = v444;
                                            if (((int)(NativeSupport.raw(6776, v443))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v139 = NativeSupport.newString(&0xD0043003D0045);
                                                v443 = v139.intern();
                                                v141 = NewGlobalRef(v443);
                                                v443 = sub_46EF4360ED20(env, 6776, v141);
                                            }
                                            x7.h[26] = v443;
                                            if (((int)(NativeSupport.raw(6777, v442))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v143 = NativeSupport.newString(&0x6D00540029006B);
                                                v442 = v143.intern();
                                                v145 = NewGlobalRef(v442);
                                                v442 = sub_46EF4360ED20(env, 6777, v145);
                                            }
                                            x7.h[27] = v442;
                                            if (((int)(NativeSupport.raw(6778, v441))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v147 = NativeSupport.newString(&0x2500460026005C);
                                                v441 = v147.intern();
                                                v149 = NewGlobalRef(v441);
                                                v441 = sub_46EF4360ED20(env, 6778, v149);
                                            }
                                            x7.h[28] = v441;
                                            if (((int)(NativeSupport.raw(6779, v440))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v151 = NativeSupport.newString(&0x5300160029003C);
                                                v440 = v151.intern();
                                                v153 = NewGlobalRef(v440);
                                                v440 = sub_46EF4360ED20(env, 6779, v153);
                                            }
                                            x7.h[29] = v440;
                                            if (((int)(NativeSupport.raw(6780, v439))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(&0x14004200550060);
                                                v439 = v155.intern();
                                                v157 = NewGlobalRef(v439);
                                                v439 = sub_46EF4360ED20(env, 6780, v157);
                                            }
                                            x7.h[30] = v439;
                                            if (((int)(NativeSupport.raw(6781, v438))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v159 = NativeSupport.newString(&0x43002E001F002E);
                                                v438 = v159.intern();
                                                v161 = NewGlobalRef(v438);
                                                v438 = sub_46EF4360ED20(env, 6781, v161);
                                            }
                                            x7.h[31] = v438;
                                            if (((int)(NativeSupport.raw(6782, v437))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(&0x1E000C00760069);
                                                v437 = v163.intern();
                                                v165 = NewGlobalRef(v437);
                                                v437 = sub_46EF4360ED20(env, 6782, v165);
                                            }
                                            x7.h[32] = v437;
                                            if (((int)(NativeSupport.raw(6783, v436))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v167 = NativeSupport.newString(&0x6A006E007C0077);
                                                v436 = v167.intern();
                                                v169 = NewGlobalRef(v436);
                                                v436 = sub_46EF4360ED20(env, 6783, v169);
                                            }
                                            x7.h[33] = v436;
                                            if (((int)(NativeSupport.raw(6784, v435))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(&0x1A001600410021);
                                                v435 = v171.intern();
                                                v173 = NewGlobalRef(v435);
                                                v435 = sub_46EF4360ED20(env, 6784, v173);
                                            }
                                            x7.h[34] = v435;
                                            if (((int)(NativeSupport.raw(6785, v434))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v175 = NativeSupport.newString(&0x6D0055002D004F);
                                                v434 = v175.intern();
                                                v177 = NewGlobalRef(v434);
                                                v434 = sub_46EF4360ED20(env, 6785, v177);
                                            }
                                            x7.h[35] = v434;
                                            if (((int)(NativeSupport.raw(6786, v433))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v433 = v179.intern();
                                                v181 = NewGlobalRef(v433);
                                                v433 = sub_46EF4360ED20(env, 6786, v181);
                                            }
                                            x7.h[36] = v433;
                                            if (((int)(NativeSupport.raw(6787, v432))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v183 = NativeSupport.newString(&0x58005900000073);
                                                v432 = v183.intern();
                                                v185 = NewGlobalRef(v432);
                                                v432 = sub_46EF4360ED20(env, 6787, v185);
                                            }
                                            x7.h[37] = v432;
                                            if (((int)(NativeSupport.raw(6788, v431))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v187 = NativeSupport.newString(&0x6D00740024);
                                                v431 = v187.intern();
                                                v189 = NewGlobalRef(v431);
                                                v431 = sub_46EF4360ED20(env, 6788, v189);
                                            }
                                            x7.h[38] = v431;
                                            if (((int)(NativeSupport.raw(6789, v430))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v191 = NativeSupport.newString(&0x650060003E007B);
                                                v430 = v191.intern();
                                                v193 = NewGlobalRef(v430);
                                                v430 = sub_46EF4360ED20(env, 6789, v193);
                                            }
                                            x7.h[39] = v430;
                                            if (((int)(NativeSupport.raw(6790, v429))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v195 = NativeSupport.newString(&0xC007A0019004A);
                                                v429 = v195.intern();
                                                v197 = NewGlobalRef(v429);
                                                v429 = sub_46EF4360ED20(env, 6790, v197);
                                            }
                                            x7.h[40] = v429;
                                            if (((int)(NativeSupport.raw(6791, v428))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v428 = v199.intern();
                                                v201 = NewGlobalRef(v428);
                                                v428 = sub_46EF4360ED20(env, 6791, v201);
                                            }
                                            x7.h[41] = v428;
                                            if (((int)(NativeSupport.raw(6792, v427))) != 0) {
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
                                                v203 = NativeSupport.newString(stack);
                                                v427 = v203.intern();
                                                v205 = NewGlobalRef(v427);
                                                v427 = sub_46EF4360ED20(env, 6792, v205);
                                            }
                                            x7.h[42] = v427;
                                            if (((int)(NativeSupport.raw(6793, v426))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v426 = v207.intern();
                                                v209 = NewGlobalRef(v426);
                                                v426 = sub_46EF4360ED20(env, 6793, v209);
                                            }
                                            x7.h[43] = v426;
                                            if (((int)(NativeSupport.raw(6794, v425))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v211 = NativeSupport.newString(stack);
                                                v425 = v211.intern();
                                                v213 = NewGlobalRef(v425);
                                                v425 = sub_46EF4360ED20(env, 6794, v213);
                                            }
                                            x7.h[44] = v425;
                                            if (((int)(NativeSupport.raw(6795, v424))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v215 = NativeSupport.newString(stack);
                                                v424 = v215.intern();
                                                v217 = NewGlobalRef(v424);
                                                v424 = sub_46EF4360ED20(env, 6795, v217);
                                            }
                                            x7.h[45] = v424;
                                            if (((int)(NativeSupport.raw(6796, v423))) != 0) {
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
                                                v219 = NativeSupport.newString(stack);
                                                v423 = v219.intern();
                                                v221 = NewGlobalRef(v423);
                                                v423 = sub_46EF4360ED20(env, 6796, v221);
                                            }
                                            x7.h[46] = v423;
                                            if (((int)(NativeSupport.raw(6797, v422))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v223 = NativeSupport.newString(stack);
                                                v422 = v223.intern();
                                                v225 = NewGlobalRef(v422);
                                                v422 = sub_46EF4360ED20(env, 6797, v225);
                                            }
                                            x7.h[47] = v422;
                                            if (((int)(NativeSupport.raw(6798, v421))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v227 = NativeSupport.newString(stack);
                                                v421 = v227.intern();
                                                v229 = NewGlobalRef(v421);
                                                v421 = sub_46EF4360ED20(env, 6798, v229);
                                            }
                                            x7.h[48] = v421;
                                            if (((int)(NativeSupport.raw(6799, v420))) != 0) {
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
                                                v420 = v231.intern();
                                                v233 = NewGlobalRef(v420);
                                                v420 = sub_46EF4360ED20(env, 6799, v233);
                                            }
                                            x7.h[49] = v420;
                                            if (((int)(NativeSupport.raw(6800, v419))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v235 = NativeSupport.newString(stack);
                                                v419 = v235.intern();
                                                v237 = NewGlobalRef(v419);
                                                v419 = sub_46EF4360ED20(env, 6800, v237);
                                            }
                                            x7.h[50] = v419;
                                            if (((int)(NativeSupport.raw(6801, v418))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v418 = v239.intern();
                                                v241 = NewGlobalRef(v418);
                                                v418 = sub_46EF4360ED20(env, 6801, v241);
                                            }
                                            x7.h[51] = v418;
                                            if (((int)(NativeSupport.raw(6802, v417))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v243 = NativeSupport.newString(stack);
                                                v417 = v243.intern();
                                                v245 = NewGlobalRef(v417);
                                                v417 = sub_46EF4360ED20(env, 6802, v245);
                                            }
                                            x7.h[52] = v417;
                                            if (((int)(NativeSupport.raw(6803, v416))) != 0) {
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
                                                v247 = NativeSupport.newString(stack);
                                                v416 = v247.intern();
                                                v249 = NewGlobalRef(v416);
                                                v416 = sub_46EF4360ED20(env, 6803, v249);
                                            }
                                            x7.h[53] = v416;
                                            if (((int)(NativeSupport.raw(6804, v415))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v251 = NativeSupport.newString(stack);
                                                v415 = v251.intern();
                                                v253 = NewGlobalRef(v415);
                                                v415 = sub_46EF4360ED20(env, 6804, v253);
                                            }
                                            x7.h[54] = v415;
                                            if (((int)(NativeSupport.raw(6805, v414))) != 0) {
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
                                                v255 = NativeSupport.newString(stack);
                                                v414 = v255.intern();
                                                v257 = NewGlobalRef(v414);
                                                v414 = sub_46EF4360ED20(env, 6805, v257);
                                            }
                                            x7.h[55] = v414;
                                            if (((int)(NativeSupport.raw(6806, v413))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v259 = NativeSupport.newString(stack);
                                                v413 = v259.intern();
                                                v261 = NewGlobalRef(v413);
                                                v413 = sub_46EF4360ED20(env, 6806, v261);
                                            }
                                            x7.h[56] = v413;
                                            if (((int)(NativeSupport.raw(6807, v412))) != 0) {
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
                                                v263 = NativeSupport.newString(stack);
                                                v412 = v263.intern();
                                                v265 = NewGlobalRef(v412);
                                                v412 = sub_46EF4360ED20(env, 6807, v265);
                                            }
                                            x7.h[57] = v412;
                                            if (((int)(NativeSupport.raw(6808, v411))) != 0) {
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
                                                v267 = NativeSupport.newString(&0x8002500130039);
                                                v411 = v267.intern();
                                                v269 = NewGlobalRef(v411);
                                                v411 = sub_46EF4360ED20(env, 6808, v269);
                                            }
                                            x7.h[58] = v411;
                                            if (((int)(NativeSupport.raw(6809, v410))) != 0) {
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
                                                v271 = NativeSupport.newString(stack);
                                                v410 = v271.intern();
                                                v273 = NewGlobalRef(v410);
                                                v410 = sub_46EF4360ED20(env, 6809, v273);
                                            }
                                            x7.h[59] = v410;
                                            if (((int)(NativeSupport.raw(6810, v409))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v275 = NativeSupport.newString(stack);
                                                v409 = v275.intern();
                                                v277 = NewGlobalRef(v409);
                                                v409 = sub_46EF4360ED20(env, 6810, v277);
                                            }
                                            x7.h[60] = v409;
                                            if (((int)(NativeSupport.raw(6811, v408))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v279 = NativeSupport.newString(stack);
                                                v408 = v279.intern();
                                                v281 = NewGlobalRef(v408);
                                                v408 = sub_46EF4360ED20(env, 6811, v281);
                                            }
                                            x7.h[61] = v408;
                                            if (((int)(NativeSupport.raw(6812, v407))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v283 = NativeSupport.newString(stack);
                                                v407 = v283.intern();
                                                v285 = NewGlobalRef(v407);
                                                v407 = sub_46EF4360ED20(env, 6812, v285);
                                            }
                                            x7.h[62] = v407;
                                            if (((int)(NativeSupport.raw(6813, v406))) != 0) {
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
                                                v287 = NativeSupport.newString(&0x41003B0024002D);
                                                v406 = v287.intern();
                                                v289 = NewGlobalRef(v406);
                                                v406 = sub_46EF4360ED20(env, 6813, v289);
                                            }
                                            x7.h[63] = v406;
                                            if (((int)(NativeSupport.raw(6814, v405))) != 0) {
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
                                                v291 = NativeSupport.newString(stack);
                                                v405 = v291.intern();
                                                v293 = NewGlobalRef(v405);
                                                v405 = sub_46EF4360ED20(env, 6814, v293);
                                            }
                                            x7.h[64] = v405;
                                            if (((int)(NativeSupport.raw(6815, v404))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v295 = NativeSupport.newString(stack);
                                                v404 = v295.intern();
                                                v297 = NewGlobalRef(v404);
                                                v404 = sub_46EF4360ED20(env, 6815, v297);
                                            }
                                            x7.h[65] = v404;
                                            if (((int)(NativeSupport.raw(6816, v403))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v299 = NativeSupport.newString(stack);
                                                v403 = v299.intern();
                                                v301 = NewGlobalRef(v403);
                                                v403 = sub_46EF4360ED20(env, 6816, v301);
                                            }
                                            x7.h[66] = v403;
                                            if (((int)(NativeSupport.raw(6817, v402))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v303 = NativeSupport.newString(stack);
                                                v402 = v303.intern();
                                                v305 = NewGlobalRef(v402);
                                                v402 = sub_46EF4360ED20(env, 6817, v305);
                                            }
                                            x7.h[67] = v402;
                                            if (((int)(NativeSupport.raw(6818, v401))) != 0) {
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
                                                v307 = NativeSupport.newString(stack);
                                                v401 = v307.intern();
                                                v309 = NewGlobalRef(v401);
                                                v401 = sub_46EF4360ED20(env, 6818, v309);
                                            }
                                            x7.h[68] = v401;
                                            if (((int)(NativeSupport.raw(6819, v400))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v311 = NativeSupport.newString(stack);
                                                v400 = v311.intern();
                                                v313 = NewGlobalRef(v400);
                                                v400 = sub_46EF4360ED20(env, 6819, v313);
                                            }
                                            x7.h[69] = v400;
                                            if (((int)(NativeSupport.raw(6820, v399))) != 0) {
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
                                                v315 = NativeSupport.newString(stack);
                                                v399 = v315.intern();
                                                v317 = NewGlobalRef(v399);
                                                v399 = sub_46EF4360ED20(env, 6820, v317);
                                            }
                                            x7.h[70] = v399;
                                            if (((int)(NativeSupport.raw(6821, v398))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v319 = NativeSupport.newString(stack);
                                                v398 = v319.intern();
                                                v321 = NewGlobalRef(v398);
                                                v398 = sub_46EF4360ED20(env, 6821, v321);
                                            }
                                            x7.h[71] = v398;
                                            if (((int)(NativeSupport.raw(6822, v397))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v323 = NativeSupport.newString(stack);
                                                v397 = v323.intern();
                                                v325 = NewGlobalRef(v397);
                                                v397 = sub_46EF4360ED20(env, 6822, v325);
                                            }
                                            x7.h[72] = v397;
                                            if (((int)(NativeSupport.raw(6823, v396))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v327 = NativeSupport.newString(stack);
                                                v396 = v327.intern();
                                                v329 = NewGlobalRef(v396);
                                                v396 = sub_46EF4360ED20(env, 6823, v329);
                                            }
                                            x7.h[73] = v396;
                                            if (((int)(NativeSupport.raw(6824, v395))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v331 = NativeSupport.newString(stack);
                                                v395 = v331.intern();
                                                v333 = NewGlobalRef(v395);
                                                v395 = sub_46EF4360ED20(env, 6824, v333);
                                            }
                                            x7.h[74] = v395;
                                            if (((int)(NativeSupport.raw(6825, v394))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v335 = NativeSupport.newString(stack);
                                                v394 = v335.intern();
                                                v337 = NewGlobalRef(v394);
                                                v394 = sub_46EF4360ED20(env, 6825, v337);
                                            }
                                            x7.h[75] = v394;
                                            if (((int)(NativeSupport.raw(6826, v393))) != 0) {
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
                                                v339 = NativeSupport.newString(stack);
                                                v393 = v339.intern();
                                                v341 = NewGlobalRef(v393);
                                                v393 = sub_46EF4360ED20(env, 6826, v341);
                                            }
                                            x7.h[76] = v393;
                                            if (((int)(NativeSupport.raw(6827, v392))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v343 = NativeSupport.newString(stack);
                                                v392 = v343.intern();
                                                v345 = NewGlobalRef(v392);
                                                v392 = sub_46EF4360ED20(env, 6827, v345);
                                            }
                                            x7.h[77] = v392;
                                            if (((int)(NativeSupport.raw(6828, v391))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v347 = NativeSupport.newString(stack);
                                                v391 = v347.intern();
                                                v349 = NewGlobalRef(v391);
                                                v391 = sub_46EF4360ED20(env, 6828, v349);
                                            }
                                            x7.h[78] = v391;
                                            if (((int)(NativeSupport.raw(6829, v390))) != 0) {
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
                                                v351 = NativeSupport.newString(stack);
                                                v390 = v351.intern();
                                                v353 = NewGlobalRef(v390);
                                                v390 = sub_46EF4360ED20(env, 6829, v353);
                                            }
                                            x7.h[79] = v390;
                                            if (((int)(NativeSupport.raw(6830, v389))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v355 = NativeSupport.newString(stack);
                                                v389 = v355.intern();
                                                v357 = NewGlobalRef(v389);
                                                v389 = sub_46EF4360ED20(env, 6830, v357);
                                            }
                                            x7.h[80] = v389;
                                            if (((int)(NativeSupport.raw(6831, v388))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v359 = NativeSupport.newString(stack);
                                                v388 = v359.intern();
                                                v361 = NewGlobalRef(v388);
                                                v388 = sub_46EF4360ED20(env, 6831, v361);
                                            }
                                            x7.h[81] = v388;
                                            if (((int)(NativeSupport.raw(6842, v387))) != 0) {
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
                                                v363 = NativeSupport.newString(stack);
                                                v387 = v363.intern();
                                                v365 = NewGlobalRef(v387);
                                                v387 = sub_46EF4360ED20(env, 6842, v365);
                                            }
                                            x7.h[82] = v387;
                                            if (((int)(NativeSupport.raw(6843, v386))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v367 = NativeSupport.newString(stack);
                                                v386 = v367.intern();
                                                v369 = NewGlobalRef(v386);
                                                v386 = sub_46EF4360ED20(env, 6843, v369);
                                            }
                                            x7.h[83] = v386;
                                            if (((int)(NativeSupport.raw(6844, v385))) != 0) {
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
                                                v371 = NativeSupport.newString(stack);
                                                v385 = v371.intern();
                                                v373 = NewGlobalRef(v385);
                                                v385 = sub_46EF4360ED20(env, 6844, v373);
                                            }
                                            x7.h[84] = v385;
                                            if (((int)(NativeSupport.raw(6845, v384))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v375 = NativeSupport.newString(stack);
                                                v384 = v375.intern();
                                                v377 = NewGlobalRef(v384);
                                                v384 = sub_46EF4360ED20(env, 6845, v377);
                                            }
                                            x7.h[85] = v384;
                                            if (((int)(NativeSupport.raw(6846, v383))) != 0) {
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
                                                v379 = NativeSupport.newString(stack);
                                                v383 = v379.intern();
                                                v381 = NewGlobalRef(v383);
                                                v383 = sub_46EF4360ED20(env, 6846, v381);
                                            }
                                            x7.h[86] = v383;
                                            return;
                                        }
                                        // label LABEL_128:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v65 = NativeSupport.newString(stack);
                                    v464 = v65.intern();
                                    v67 = NewGlobalRef(v464);
                                    v464 = sub_46EF4360ED20(env, 6755, v67);
                                    if (x7.j != 0) {
                                        // goto LABEL_43;
                                    }
                                }
                                // goto LABEL_128;
                            }
                        }
                        // goto LABEL_128;
                    }
                }
                // goto LABEL_128;
            }
        }
        // goto LABEL_128;
    }

    // native EA: 0x46ef427002e0  ((JJ)Ljava/lang/Class;)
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

        v53 = x7.a(arg0);
        v54 = v53;
        if (x7.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= x7.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((x7.h[0] == 0) || (v15 = x7.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((x7.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (x7.class == 0) {
            // goto LABEL_41;
        }
        if (x7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (x7.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, x7.class, x7.j);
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
        if (x7.class == 0) {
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
        if (x7.class == 0) {
            // goto LABEL_41;
        }
        if (x7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, x7.class, x7.h);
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

    // native EA: 0x46ef42700ac0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42700f40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (x7.class == 0) {
            // goto LABEL_4;
        }
        if (x7.a == 0) {
            // goto LABEL_4;
        }
        v30 = x7.a(arg0);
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
                if (x7.class == 0) {
                    // goto LABEL_4;
                }
                if (x7.b == 0) {
                    // goto LABEL_4;
                }
                v30 = x7.b(v30);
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

    // native EA: 0x46ef42701320  ((JJ)Ljava/lang/reflect/Field;)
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

        if (x7.class == 0) {
            // goto LABEL_4;
        }
        if (x7.a == 0) {
            // goto LABEL_4;
        }
        v150 = x7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x7.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (x7.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= x7.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (x7.h[0] != 0) {
            v16 = x7.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (x7.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (x7.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < x7.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (x7.j[0] != 0) {
                        v150 = x7.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (x7.j[0] != 0) {
                            v150 = x7.j[0].substring(v151);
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
                            if (x7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (x7.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = x7.b(v150);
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
                            if (x7.j[0] != 0) {
                                v150 = x7.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (x7.j[0] != 0) {
                                    v150 = x7.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (x7.j[0] != 0) {
                                        v150 = x7.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = x7.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (x7.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = x7.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (x7.h == 0) {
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
                                                if (x7.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                x7.h[(int)v151] = v124;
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
                                                        if (x7.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (x7.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = x7.b(v150);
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
                                            if (x7.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = x7.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(6836, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 6836, v94);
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
                                                if (((int)(NativeSupport.raw(6837, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 6837, v148);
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
                                            if (x7.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = x7.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = x7.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (x7.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (x7.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = x7.b(&0x3CF3BE9F7B4A5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = x7.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (x7.class == 0) {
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
        v108 = x7.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (x7.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = x7.h[0].getKey();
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

    // native EA: 0x46ef42703300  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42703a80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (x7.class == 0) {
            // goto LABEL_4;
        }
        if (x7.a == 0) {
            // goto LABEL_4;
        }
        v37 = x7.a(arg0);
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
                if (x7.class == 0) {
                    // goto LABEL_4;
                }
                if (x7.b == 0) {
                    // goto LABEL_4;
                }
                v37 = x7.b(v37);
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

    // native EA: 0x46ef42703ee0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (x7.class == 0) {
            // goto LABEL_4;
        }
        if (x7.a == 0) {
            // goto LABEL_4;
        }
        v315 = x7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x7.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (x7.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= x7.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((x7.h[0] == 0) || (v16 = x7.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = x7.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (x7.h[0] != 0) {
                v315 = x7.h[0].getKey();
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
        if (x7.class == 0) {
            // goto LABEL_4;
        }
        if (x7.b == 0) {
            // goto LABEL_4;
        }
        v315 = x7.b(v315);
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
                if (x7.class == 0) {
                    // goto LABEL_4;
                }
                if (x7.b == 0) {
                    // goto LABEL_4;
                }
                v315 = x7.b(v315);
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
        if (x7.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (x7.a == 0) {
                // goto LABEL_4;
            }
            v315 = x7.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(6838, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 6838, v105);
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
                v315 = x7.b(&0x3CF3BE9F7B4A5);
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
                            if (x7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (x7.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = x7.b(v315);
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
                        if (x7.h == 0) {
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
                        if (x7.h == 0) {
                            // goto LABEL_289;
                        }
                        x7.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(6839, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 6839, v172);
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
                        if (((int)(NativeSupport.raw(6840, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 6840, v197);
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
                        if (x7.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = x7.h[0].getName();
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
                        if (x7.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = x7.h[0].getName();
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
                                if (((int)(NativeSupport.raw(6841, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 6841, v223);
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
                        if (x7.class == 0) {
                            // goto LABEL_4;
                        }
                        if (x7.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = x7.b(&0x3CF3BE9F7B4A5);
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
            if (x7.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42707400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 75)) > 0x2C) || (, !(_bittest64(&0x100004000001, (int)(v139 - 75))))) {
            if (((int)v139) != 193) {
                if (x7.class == 0) {
                    // goto LABEL_19;
                }
                if (x7.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (x7.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, x7.class, x7.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (x7.h == 0) {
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
                v139 = NativeSupport.raw(a1, x7.class, x7.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (x7.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, x7.class, x7.a, arg4);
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
                                    if (v139 == 231) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 203) {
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
        if (x7.class == 0) {
            // goto LABEL_19;
        }
        if (x7.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, x7.class, x7.c, arg4);
        v20 = env;
        if (x7.h == 0) {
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
        v139 = NativeSupport.raw(a1, x7.class, x7.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (x7.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, x7.class, x7.a, arg4);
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
                            case 193:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 119:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 75:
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
        if (((int)(NativeSupport.raw(6847, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 6847, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(6848, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 6848, v111);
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
        if (((int)(NativeSupport.raw(6849, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 6849, v114);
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

    // native EA: 0x46ef42709210  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = x7.a(arg0);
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

    // native EA: 0x46ef42709890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (x7.class == 0) {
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
        if (x7.class == 0) {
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
        if (((int)(NativeSupport.raw(6850, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 6850, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(6851, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 6851, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(6852, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 6852, v79);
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
            super.<init>(v86, x7.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4270aa40  (()V)
    // lift confidence: low
    private static void _bb0b5b8815f1c68b5b87cdb233dfd2fe() {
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
            int v116;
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
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v197;
            int v199;
            long v208;
            long v215;
            long v216;
            long v217;
            long v218;
            long v234;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            int v270;
            Object[] v271 = new Object[2];
            Object[] v273 = new Object[2];
            Object[] v275 = new Object[4];
            Object[] v277 = new Object[4];
            Object[] v278 = new Object[95];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v215 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v215 == 0) {
            // goto LABEL_235;
        }
        v215 = v215.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Cy == 0) {
            // goto LABEL_4;
        }
        v215 = odd.Cy(v215);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x7.class == 0) {
            // goto LABEL_4;
        }
        if (x7.a == 0) {
            // goto LABEL_4;
        }
        x7.a = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 87;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v215 = new Object[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (x7.h == 0) {
            // goto LABEL_4;
        }
        x7.h = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 87;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v215 = new String[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (x7.j == 0) {
            // goto LABEL_4;
        }
        x7.j = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x7.a == 0) {
            // goto LABEL_4;
        }
        x7.a();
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
        v217.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v217);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x7.class == 0) {
            // goto LABEL_4;
        }
        if (x7.f == 0) {
            // goto LABEL_4;
        }
        x7.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x7.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = x7.a ^ 0x3726800891C9;
        if (((int)(NativeSupport.raw(6855, v241))) != 0) {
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
            v241 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v241);
            v31 = sub_46EF4360ED20(env, 6855, v51);
        }
        v215 = Cipher.getInstance(v31);
        v216 = (int)(((int)(v215 >>> 32)) >>> 32);
        v216 = 2;
        if (((int)(NativeSupport.raw(6858, v240))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v240 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v240);
            v36 = sub_46EF4360ED20(env, 6858, v54);
        }
        v217.m256i_i64[0] = v36;
        v217.m256i_i64[0] = SecretKeyFactory.getInstance(v217);
        v217.m256i_i32[2] = 8;
        v40 = new byte[8];
        v217.m256i_i64[1] = v40;
        if (v40 != 0) {
            v217.m256i_i64[2] = v40;
            v217.m256i_i32[6] = 0;
            v42 = HIBYTE(x7.a);
            v218 = (int)(((int)(v42 >>> 32)) >>> 32);
            v218 = (byte)v42;
            if ((v217.m256i_i32[6] >= v40.length) || (v217.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v217.m256i_u32[6], 1, v218);
            do {
                v217.m256i_i64[2] = v217.m256i_i64[1];
                v217.m256i_i32[6] = 1;
                v218 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v217.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v217.m256i_i64[1].length;
                if ((v217.m256i_i32[6] >= v59) || (v217.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                if (0 >= 0xFF) {
                    v270 = *v217.m256i_i8;
                    *v217.m256i_i8 = v270;
                } else {
                    v56 = 0 + 1;
                }
                v217.m256i_i32[4] = ++v46;
                v217.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v217.m256i_i64[2] = new DESKeySpec();
            if (v217.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v217.m256i_u64[2]) = *(v217.m256i_u64[1]);
            v217.m256i_i64[1] = v217.m256i_i64[3];
            v217.m256i_i64[2] = v217.m256i_i64[3];
            v217.m256i_i64[3] = v217.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v217.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v217.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v217.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v217.m256i_i64[0] = v217.m256i_i64[0].generateSecret(v217.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v217.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v217.m256i_i64[2] = v66;
            v217.m256i_i32[6] = 8;
            v217.m256i_i64[3] = new byte[8];
            if (v217.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v217.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v217.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v215 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v215.init(v216);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v215 = 45;
            v71 = new long[45];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v215 = 0;
            if (((int)(NativeSupport.raw(6860, v239))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v239 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v239);
                v73 = sub_46EF4360ED20(env, 6860, v76);
            }
            v215 = sub_46EF4360F510(env, v73);
            v216 = 0;
            v217.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v215 = v73.substring(v216);
            if (((int)(NativeSupport.raw(6862, v238))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v238 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v238);
                v85 = sub_46EF4360ED20(env, 6862, v88);
            }
            if (v215 != 0) {
                v215 = v215.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v216 = 0;
                v217.m256i_i64[0] = v215;
                v217.m256i_i32[2] = 0;
                if (v215 != 0) {
                    if ((v217.m256i_i32[2] < v215.length) && (v217.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v215, 0);
                        v217.m256i_i32[0] = *(v92 + v217.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v215, v92, 2);
                        v217.m256i_i64[0] = ((long)v217.m256i_u32[0]) << 56;
                        v217.m256i_i64[1] = v215;
                        v217.m256i_i32[4] = 1;
                        if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v215, 0);
                            v217.m256i_i32[2] = *(v94 + v217.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v215, v94, 2);
                            v217.m256i_i64[2] = 2;
                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 48;
                            v217.m256i_i64[1] = v215;
                            if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v215, 0);
                                v217.m256i_i32[2] = *(v96 + v217.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v215, v96, 2);
                                v217.m256i_i64[2] = 3;
                                v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 40;
                                v217.m256i_i64[1] = v215;
                                if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v215, 0);
                                    v217.m256i_i32[2] = *(v98 + v217.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v215, v98, 2);
                                    v217.m256i_i64[2] = 4;
                                    v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 32;
                                    v217.m256i_i64[1] = v215;
                                    if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v215, 0);
                                        v217.m256i_i32[2] = *(v100 + v217.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v215, v100, 2);
                                        v217.m256i_i64[2] = 5;
                                        v217.m256i_i64[0] = (int)(v217.m256i_i32[2] << 24);
                                        v217.m256i_i64[1] = v215;
                                        if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v215, 0);
                                            v217.m256i_i32[2] = *(v102 + v217.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v215, v102, 2);
                                            v217.m256i_i64[2] = 6;
                                            v217.m256i_i64[0] = v217.m256i_u8[8] << 16;
                                            v217.m256i_i64[1] = v215;
                                            if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v215, 0);
                                                v217.m256i_i32[2] = *(v104 + v217.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v215, v104, 2);
                                                v217.m256i_i64[2] = 7;
                                                v217.m256i_i64[0] = (int)(v217.m256i_i16[4] << 8);
                                                v217.m256i_i64[1] = v215;
                                                if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v215, 0);
                                                    v217.m256i_i32[2] = *(v106 + v217.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v215, v106, 2);
                                                    v217.m256i_i64[0] = v217.m256i_u8[8];
                                                    v217.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v217.m256i_u64[1]) = *v217.m256i_i8;
                                                    v217.m256i_i64[0] = v217.m256i_i64[2];
                                                    v217.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v217.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v234 = v215;
                                                            v217.m256i_i64[2] = v108;
                                                            v217.m256i_i32[6] = 0;
                                                            v218 = (int)(SHIBYTE(v217.m256i_u64[1]));
                                                            v120 = jni_558(env);
                                                            if (v217.m256i_i32[6] >= v120) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v217.m256i_u32[6], 1, v218, String.class);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 1;
                                                            v218 = (int)(SBYTE6(v217.m256i_u64[1]));
                                                            v122 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 2;
                                                            v218 = (int)(SBYTE5(v217.m256i_u64[1]));
                                                            v124 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 3;
                                                            v126 = (int)(v217.m256i_u64[1] >>> 32);
                                                            v126 = SBYTE4(v217.m256i_u64[1]);
                                                            v127 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v127) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v126);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 4;
                                                            v129 = v217.m256i_u64[1] >> 24;
                                                            v129 = SBYTE3(v217.m256i_u64[1]);
                                                            v130 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v130) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v129);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 5;
                                                            v132 = v217.m256i_u64[1] >> 16;
                                                            v132 = SBYTE2(v217.m256i_u64[1]);
                                                            v133 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v133) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v132);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 6;
                                                            v135 = v217.m256i_u64[1] >> 8;
                                                            v135 = SBYTE1(v217.m256i_u64[1]);
                                                            v136 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v136) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v135);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 7;
                                                            v218 = (int)(((int)(v217.m256i_u64[1] >>> 32)) >>> 32);
                                                            v218 = (byte)v217.m256i_u64[1];
                                                            v138 = v217.m256i_i64[1].length;
                                                            if ((v217.m256i_i32[6] >= v138) || (v217.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                                                            v217.m256i_i64[1] = v215;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v217.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v217.m256i_i64[1] = v217.m256i_i64[1].doFinal(v217.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v217.m256i_i32[4] = 0;
                                                            if (v217.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v142 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[4] >= v142) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[2] = *(v143 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v143, 2);
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u32[2]) << 56;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 1;
                                                            v144 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v145 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v145, 2);
                                                            v217.m256i_i64[3] = 2;
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u8[16]) << 48;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v146 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v147 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v147, 2);
                                                            v217.m256i_i64[3] = 3;
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u8[16]) << 40;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v148 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v149 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v149, 2);
                                                            v217.m256i_i64[3] = 4;
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u8[16]) << 32;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v150 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v151 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v151, 2);
                                                            v217.m256i_i64[3] = 5;
                                                            v217.m256i_i64[1] = (int)(v217.m256i_i32[4] << 24);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v152 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v153 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v153, 2);
                                                            v217.m256i_i64[3] = 6;
                                                            v217.m256i_i64[1] = v217.m256i_u8[16] << 16;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v154 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v155 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v155, 2);
                                                            v217.m256i_i64[3] = 7;
                                                            v217.m256i_i64[1] = (int)(v217.m256i_i16[8] << 8);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v156 = v217.m256i_i64[1].length;
                                                            if ((v217.m256i_i32[6] >= v156) || (v217.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v157 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v157, 2);
                                                            v217.m256i_i64[3] = 255;
                                                            v217.m256i_i64[1] = v217.m256i_u8[16];
                                                            *(v217.m256i_u64[1]) = *v217.m256i_i8;
                                                            v217.m256i_i64[0] = v217.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v158 = v56 + 1;
                                                            }
                                                            if (v217.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v216) >= v71.length) || (((int)v216) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v216, 1, v217.m256i_i64[0], Cipher.class);
                                                                v215 = 8;
                                                                v216 = v234;
                                                                if (8 < ((int)v234)) {
                                                                    if (v158 == 255) {
                                                                    } else {
                                                                        v197 = v158 + 1;
                                                                    }
                                                                    v216 = 8;
                                                                    v199 = 8 + 8;
                                                                    v217.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(6863, v237))) != 0) {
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
                                                                    v237 = v170.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v172 = NewGlobalRef(v237);
                                                                    v165 = sub_46EF4360ED20(env, 6863, v172);
                                                                }
                                                                v215 = sub_46EF4360F510(env, v165);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v215 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v165) >= v215.length) || (((int)v165) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v165, 1, v217.m256i_i64[0], String.class);
                                                                v215 = 8;
                                                                v216 = v234;
                                                                if (8 >= ((int)v234)) {
                                                                    x7.b = v71;
                                                                    v208 = new ConcurrentHashMap();
                                                                    if (v208 != 0) {
                                                                        if (v208 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        x7.c = v208;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v158 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v158;
                                                            }
                                                            // label LABEL_187:
                                                            v216 = 8;
                                                            v116 = 8 + 8;
                                                            v217.m256i_i32[0] = v116;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v165 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v215 = v165.substring(v216);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(6864, v236))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v236 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v236);
                                                                v175 = sub_46EF4360ED20(env, 6864, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v215 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v215 = v215.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v216 = v109;
                                                            v217.m256i_i64[0] = v215;
                                                            v217.m256i_i32[2] = 0;
                                                            if (v215 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v217.m256i_i32[2] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[0] = *(v181 + v217.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v215, v181, 2);
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u32[0]) << 56;
                                                            v217.m256i_i64[1] = v215;
                                                            v217.m256i_i32[4] = 1;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v183 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v183, 2);
                                                            v217.m256i_i64[2] = 2;
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 48;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v185 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v185, 2);
                                                            v217.m256i_i64[2] = 3;
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 40;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v187 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v187, 2);
                                                            v217.m256i_i64[2] = 4;
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 32;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v189 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v189, 2);
                                                            v217.m256i_i64[2] = 5;
                                                            v217.m256i_i64[0] = (int)(v217.m256i_i32[2] << 24);
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v191 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v191, 2);
                                                            v217.m256i_i64[2] = 6;
                                                            v217.m256i_i64[0] = v217.m256i_u8[8] << 16;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v193 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v193, 2);
                                                            v217.m256i_i64[2] = 7;
                                                            v217.m256i_i64[0] = (int)(v217.m256i_i16[4] << 8);
                                                            v217.m256i_i64[1] = v215;
                                                            if ((v217.m256i_i32[4] >= v215.length) || (v217.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v195 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v195, 2);
                                                            *v217.m256i_i8 = v217.m256i_u8[8] | ((int)v217.m256i_u64[0]);
                                                            *(v217.m256i_u64[1]) = *v217.m256i_i8;
                                                            v217.m256i_i64[0] = v217.m256i_i64[2];
                                                            v217.m256i_i32[2] = 8;
                                                            v217.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v217.m256i_i64[1] == 0) {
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
