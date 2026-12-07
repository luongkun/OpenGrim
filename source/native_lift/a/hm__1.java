package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hm  (readable: StunWeb)
// module: Stun Web
public class hm extends hB {

    private AQ fd; // La/AQ;
    private AQ fw; // La/AQ;
    private List fx; // Ljava/util/List;
    private boolean fI; // Z
    private boolean s; // Z
    private int f1; // I
    private int ft; // I
    private long ff; // J
    private long fF; // J
    private xq f2; // La/xq;
    private wX fv; // La/wX;
    private wX f8; // La/wX;
    private static long db; // J
    private static long[] ib; // [J
    private static ConcurrentMap nb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map ob; // Ljava/util/Map;
    private static Object[] pb; // [Ljava/lang/Object;
    private static String[] yb; // [Ljava/lang/String;

    public hm() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a4c21a0  (()V)
    // lift confidence: high
    public void W() {
        if (self != 0) {
            super.W();
            self.f2 = 0;
        }
    }

    // native EA: 0x46ef3a4c2330  ((La/JL;)V)
    // lift confidence: low
    public void s(JL arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v26;
            long v32;
            long v33;
            long v35;
            long v37;
            long v39;
            long v45;
            long v46;
            long v50;
            long v52;
            long v53;
            long v57;
            long v63;
            long v64;
            long v68;
            double v70;
            long v72;
            long v74;
            long v81;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v109;
            long v115;
            long v116;
            long v118;
            long v120;
            long v123;
            long v124;
            long v125;
            long v127;
            long v129;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v139;
            long v141;
            long v145;
            long v146;
            long v150;
            long v152;
            long v153;
            long v156;
            byte v158;
            long v162;
            long v163;
            long v169;
            long v170;
            long v174;
            long v176;
            long v177;
            long v178;
            long v182;
            long v187;
            long v188;
            long v192;
            long v193;
            long v196;
            long v198;
            long v205;
            long v210;
            long v219;
            long v221;
            long v227;
            long v229;
            long v230;
            long v237;
            long v239;
            long v243;
            long v247;
            long v250;
            long v253;
            long v255;
            long v261;
            long v263;
            long v264;
            long v271;
            long v273;
            long v279;
            long v281;
            long v282;
            long v287;
            long v291;
            long v293;
            long v299;
            long v301;
            long v302;
            long v305;
            long v309;
            long v311;
            long v317;
            long v318;
            long v323;
            long v325;
            long v328;
            long v329;
            long v331;
            long v334;
            long v338;
            long v340;
            long v346;
            long v347;
            long v352;
            long v354;
            long v357;
            long v358;
            long v361;
            long v366;
            long v367;
            long v371;
            long v373;
            long v375;
            long v382;
            long v387;
            long v396;
            long v398;
            long v404;
            long v406;
            long v408;
            long v415;
            long v420;
            long v425;
            long v429;
            long v431;
            long v437;
            long v440;
            long v442;
            long v444;
            long v450;
            long v454;
            long v460;
            long v464;
            long v465;
            long v471;
            long v472;
            long v476;
            long v479;
            long v481;
            long v482;
            long v488;
            long v490;
            long v494;
            long v498;
            long v500;
            long v503;
            long v505;
            long v511;
            long v513;
            long v519;
            long v520;
            long v524;
            long v526;
            long v528;
            long v534;
            long v539;
            long v545;
            long v548;
            long v550;
            long v556;
            long v558;
            long v564;
            long v565;
            long v569;
            long v570;
            long v572;
            long v573;
            long v575;
            long v576;
            long v579;
            long v583;
            long v590;
            long v592;
            long v598;
            long v601;
            long v604;
            long v609;
            long v613;
            long v615;
            long v621;
            long v624;
            long v629;
            long v630;
            long v634;
            long v636;
            long v638;
            long v645;
            long v650;
            long v659;
            long v661;
            long v667;
            long v669;
            long v670;
            long v677;
            long v679;
            long v685;
            long v687;
            long v688;
            long v693;
            long v696;
            long v698;
            long v704;
            long v706;
            long v710;
            long v712;
            long v719;
            long v724;
            long v733;
            long v735;
            long v741;
            long v743;
            long v748;
            long v749;
            long v753;
            int v759;
            long v763;
            long v768;
            long v769;
            long v774;
            long v775;
            long v779;
            long v781;
            long v782;
            long v785;
            long v789;
            long v791;
            long v797;
            long v798;
            long v803;
            long v805;
            long v808;
            long v810;
            long v816;
            long v820;
            long v822;
            long v825;
            long v827;
            long v828;
            long v835;
            long v837;
            long v843;
            long v844;
            long v849;
            long v851;
            long v854;
            long v856;
            long v862;
            long v864;
            long v866;
            long v867;
            long v874;
            long v876;
            long v880;
            long v884;
            long v886;
            long v889;
            long v891;
            long v897;
            byte v899;
            long v900;
            long v903;
            long v905;
            long v911;
            long v912;
            long v916;
            long v919;
            long v921;
            long v928;
            long v933;
            long v942;
            long v944;
            long v950;
            long v952;
            long v957;
            long v958;
            long v962;
            long v963;
            long v966;
            long v968;
            long v974;
            long v975;
            long v979;
            long v980;
            long v982;
            long v988;
            long v989;
            long v993;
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
            long v1037;
            long v1038;
            long v1042;
            long v1044;
            long v1046;
            long v1053;
            long v1058;
            long v1064;
            long v1067;
            long v1069;
            long v1075;
            long v1077;
            long v1083;
            long v1084;
            long v1088;
            long v1090;
            long v1092;
            long v1099;
            long v1107;
            long v1113;
            long v1116;
            long v1118;
            long v1124;
            long v1126;
            long v1132;
            long v1133;
            long v1137;
            double v1139;
            long v1140;
            long v1143;
            long v1145;
            long v1152;
            long v1157;
            long v1166;
            long v1168;
            long v1174;
            long v1176;
            long v1181;
            long v1182;
            long v1186;
            long v1188;
            long v1190;
            long v1197;
            long v1199;
            long v1206;
            long v1211;
            long v1220;
            long v1222;
            long v1228;
            long v1230;
            long v1235;
            long v1236;
            long v1240;
            long v1244;
            long v1246;
            long v1248;
            long v1251;
            long v1253;
            long v1255;
            long v1260;
            long v1262;
            long v1264;
            long v1267;
            long v1269;
            long v1279;
            long v1280;
            long v1281;
            long v1282;
            long v1283;
            long v1285;
            long v1286;
            long v1287;

        v9 = hm.db ^ 0x33F54C29BCF3;
        v1282.m256i_i64[0] = 0x140FD7D3CB59;
        if (((int)(NativeSupport.raw(37758, v1279))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            v72.findStatic();
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "\u00ef";
            v100[2] = v98;
            v1279 = InternalUtil.invokeMethodHandle();
            v1279 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37758, v106);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v1280 = v21.intValue();
        v1287 = v1280;
        if (v1280 == 0) {
            v1282.m256i_i64[0] = v9;
            if (((int)(NativeSupport.raw(37761, v1279))) != 0) {
                // goto LABEL_91;
            }
            if (Object.class == 0) {
                // goto LABEL_116;
            }
            if (lookup == 0) {
                // goto LABEL_116;
            }
            v129 = Object.lookup();
            // goto LABEL_116;
            v263 = env;
            if (Class.class == 0) {
                // goto LABEL_287;
            }
            v264 = NativeSupport.raw(a1, 3, Class.class, 0);
            v263 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_287;
            }
            NativeSupport.raw(a1, v264, 0, MethodHandles.Lookup.class);
            v263 = env;
            if (String.class == 0) {
                // goto LABEL_287;
            }
            NativeSupport.raw(a1, v264, 1, String.class);
            v263 = env;
            if (MethodType.class == 0) {
                // goto LABEL_287;
            }
            NativeSupport.raw(a1, v264, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_116;
            }
            v271 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            // goto LABEL_116;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v273 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v129.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_116;
                }
                v279 = env;
                v1285 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v263 = env;
                // label LABEL_287:
                v130 = NativeSupport.raw(a1);
                // goto LABEL_117;
                NativeSupport.raw(a1, v281, 0, v282);
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                v279 = env;
                v287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v281[1] = v287;
                v281[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_116;
                }
                v291 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v263 = env;
                v293 = NativeSupport.raw(a1, 3, Object.class, 0, v281, v271);
                v293[0] = v129;
                v293[1] = "\u00ed";
                v293[2] = v291;
                if (InternalUtil.class == 0) {
                    // goto LABEL_116;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_116;
                }
                v1279 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_116;
                }
                v1279 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v299 = NewGlobalRef(v1279);
                v1279 = sub_46EF4360ED20(a1, 37761, v299);
                // label LABEL_91:
                v108 = env;
                if (Object.class == 0) {
                    v125 = NativeSupport.raw(a1);
                    v132 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_264;
                    }
                    if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                        if ((v125 instanceof Pl) == 0) {
                            // goto LABEL_265;
                        }
                        // goto LABEL_311;
                    }
                    // goto LABEL_151;
                }
                v109 = NativeSupport.raw(a1, 3, Object.class, 0);
                v109[0] = self;
                if (Long.class == 0) {
                    // goto LABEL_146;
                }
                if (Long.class == 0) {
                    // goto LABEL_146;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_146;
                }
                v115 = Long.valueOf();
                v109[1] = v115;
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v116 = Long.valueOf();
                v109[2] = v116;
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                // label LABEL_146:
                v125 = NativeSupport.exceptionOccurred();
                v156 = env;
                if (Pl.class == 0) {
                    // goto LABEL_758;
                }
                if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                    v158 = v125 instanceof Pl;
                    // label LABEL_310:
                    if (v158 == 0) {
                        // goto LABEL_1168;
                    }
                    // label LABEL_311:
                    // label LABEL_312:
                    v1282.m256i_i64[0] = v9;
                    if (((int)(NativeSupport.raw(37769, v1279))) == 0) {
                        v373 = Object.lookup();
                        return;
                        v375 = new Class[3];
                        v375[0] = MethodHandles.Lookup.class;
                        v375[1] = String.class;
                        v375[2] = MethodType.class;
                        v382 = MethodType.methodType();
                        return;
                        v373.findStatic();
                        return;
                        v387 = new Class[3];
                        v387[0] = Object.class;
                        v387[1] = Long.TYPE;
                        v387[2] = Long.TYPE;
                        v396 = MethodType.methodType();
                        v398 = new Object[3];
                        v398[0] = v373;
                        v398[1] = "\u00ef";
                        v398[2] = v396;
                        v1279 = InternalUtil.invokeMethodHandle();
                        v1279 = InternalUtil.spreadOf();
                        v404 = NewGlobalRef(v1279);
                        v1279 = sub_46EF4360ED20(a1, 37769, v404);
                    }
                    v361 = new Object[3];
                    v361[0] = v125;
                    v366 = Long.valueOf();
                    v361[1] = v366;
                    v367 = Long.valueOf();
                    v361[2] = v367;
                    v371 = InternalUtil.invokeSpread();
                    if (v371 == 0) {
                        // goto LABEL_386;
                    }
                    // goto LABEL_323;
                }
                // label LABEL_151:
                v1282.m256i_i64[0] = v9;
                if (((int)(NativeSupport.raw(37764, v1279))) != 0) {
                    // goto LABEL_152;
                }
                // label LABEL_168:
                v177 = NativeSupport.exceptionOccurred();
                // label LABEL_308:
                v136 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1167;
                }
                v158 = NativeSupport.raw(a1, v177, Pl.class);
                // goto LABEL_310;
                v162 = env;
                if (Class.class == 0) {
                    // goto LABEL_307;
                }
                v331 = NativeSupport.raw(a1, 3, Class.class, 0);
                v162 = env;
                // label LABEL_307:
                v177 = NativeSupport.raw(a1);
                // goto LABEL_308;
                NativeSupport.raw(a1, v331, 2, v334);
                if (methodType == 0) {
                    // goto LABEL_168;
                }
                v338 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                // goto LABEL_168;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_168;
                }
                v340 = env;
                if (self.findStatic == 0) {
                    v177 = NativeSupport.raw(a1);
                    // goto LABEL_308;
                }
                v1248 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v176.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (Pl.class == 0) {
                    // goto LABEL_797;
                }
                v346 = env;
                v347 = NativeSupport.raw(a1, 3, Class.class, 0, v1248, v338, MethodHandles.Lookup.class);
                v346 = env;
                NativeSupport.raw(a1, v347, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_306;
                }
                v352 = env;
                if (Long.TYPE == 0) {
                    v358 = NativeSupport.raw(a1);
                    // goto LABEL_418;
                }
                v354 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v347[1] = v354;
                v347[2] = Long.TYPE;
                // label LABEL_306:
                // label LABEL_418:
                if ((v358 instanceof Pl) == 0) {
                    // goto LABEL_904;
                }
                // goto LABEL_312;
                v346 = env;
                v454 = NativeSupport.raw(a1, 3, Object.class, 0, v347);
                v454[0] = v176;
                v454[1] = "\u00ef";
                v454[2] = v357;
                v1279 = InternalUtil.invokeMethodHandle();
                v1279 = InternalUtil.spreadOf();
                v460 = NewGlobalRef(v1279);
                v1279 = sub_46EF4360ED20(a1, 37764, v460);
                // label LABEL_152:
                v162 = env;
                v163 = NativeSupport.raw(a1, 3, Object.class, 0);
                v163[0] = v358;
                v169 = Long.valueOf();
                v163[1] = v169;
                v170 = Long.valueOf();
                v163[2] = v170;
                v174 = InternalUtil.invokeSpread();
                if (v174 != 0) {
                    Throw();
                } else {
                    v442 = env;
                    if (NullPointerException.class == 0) {
                        v177 = NativeSupport.raw(a1);
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_168;
                // goto LABEL_307;
                // goto LABEL_306;
                v358 = NativeSupport.raw(a1);
                // goto LABEL_418;
                v120 = v118.method();
                v1280 = (int)(v120.booleanValue());
                if (((int)v1280) == 0) {
                    return;
                }
                // goto LABEL_18;
                // goto LABEL_116;
                // goto LABEL_146;
                // label LABEL_116:
                v130 = NativeSupport.exceptionOccurred();
                // goto LABEL_117;
                // goto LABEL_287;
                v130 = NativeSupport.raw(a1);
            } else {
                v130 = NativeSupport.raw(a1);
            }
            // label LABEL_117:
            v132 = env;
            if (Pl.class == 0) {
                // goto LABEL_264;
            }
            if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                if ((v130 instanceof Pl) == 0) {
                    // goto LABEL_265;
                }
                // goto LABEL_311;
            }
            // goto LABEL_151;
        }
        // label LABEL_18:
        v1282.m256i_i64[0] = v9;
        if (((int)(NativeSupport.raw(37770, v1279))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v123 = Object.lookup();
            // goto LABEL_109;
            v229 = env;
            if (Class.class == 0) {
                // goto LABEL_381;
            }
            v230 = NativeSupport.raw(a1, 3, Class.class, 0);
            v229 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v230, 0, MethodHandles.Lookup.class);
            v229 = env;
            if (String.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v230, 1, String.class);
            v229 = env;
            if (MethodType.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v230, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v237 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v239 = env;
            if (self.findStatic == 0) {
                // goto LABEL_382;
            }
            v1244 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v1285 = v123.findStatic();
            // goto LABEL_109;
            v229 = env;
            if (Class.class == 0) {
                // goto LABEL_381;
            }
            v243 = NativeSupport.raw(a1, 2, Class.class, 0, v1244, v237, MethodHandles.Lookup.class, v1279);
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            v247 = env;
            if (Long.TYPE == 0) {
                // label LABEL_396:
                v124 = NativeSupport.raw(a1);
                // label LABEL_110:
                v127 = env;
                if (Pl.class == 0) {
                    // goto LABEL_898;
                }
                if ((NativeSupport.raw(a1, v124, Pl.class)) == 0) {
                    // label LABEL_265:
                    Throw(v124);
                    return;
                }
                // goto LABEL_125;
            }
            v250 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v243[0] = v250;
            v243[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v253 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v229 = env;
            if (Object.class == 0) {
                // label LABEL_381:
                v124 = NativeSupport.raw(a1);
                // goto LABEL_110;
            }
            v255 = NativeSupport.raw(a1, 3, Object.class, 0, v243);
            v255[0] = v123;
            v255[1] = "\u00c4";
            v255[2] = v253;
            if (InternalUtil.class == 0) {
                // goto LABEL_109;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_109;
            }
            v1279 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_109;
            }
            v1279 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v261 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37770, v261);
        }
        v25 = env;
        if (Object.class == 0) {
            // label LABEL_122:
            v134 = NativeSupport.raw(a1);
            // goto LABEL_123;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_121;
        }
        if (Long.class == 0) {
            // goto LABEL_121;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_121;
        }
        v32 = Long.valueOf();
        v26[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        v33 = Long.valueOf();
        v26[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        // label LABEL_121:
        v134 = NativeSupport.exceptionOccurred();
        // label LABEL_123:
        v136 = env;
        if (Pl.class == 0) {
            // goto LABEL_1167;
        }
        if ((NativeSupport.raw(a1, v134, Pl.class)) == 0) {
            // goto LABEL_1168;
        }
        // goto LABEL_125;
        v37 = v35.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        v1282.m256i_i64[0] = 0x648D99A26AEE2E2F;
        v1282.m256i_i64[1] = v9;
        if (((int)(NativeSupport.raw(37773, v1279))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v406 = Object.lookup();
            // goto LABEL_109;
            v229 = env;
            if (Class.class == 0) {
                // goto LABEL_381;
            }
            v408 = NativeSupport.raw(a1, 3, Class.class, 0);
            v229 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v408, 0, MethodHandles.Lookup.class);
            v229 = env;
            if (String.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v408, 1, String.class);
            v229 = env;
            if (MethodType.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v408, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v415 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v239 = env;
            v1251 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v406.findStatic();
            // goto LABEL_109;
            v229 = env;
            v420 = NativeSupport.raw(a1, 3, Class.class, 0, v1251, v415, MethodHandles.Lookup.class);
            v229 = env;
            NativeSupport.raw(a1, v420, 0, Object.class);
            v247 = env;
            v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v420[1] = v425;
            v420[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v429 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v229 = env;
            v431 = NativeSupport.raw(a1, 3, Object.class, 0, v420);
            v431[0] = v406;
            v431[1] = "\u00ed";
            v431[2] = v429;
            if (InternalUtil.class == 0) {
                // goto LABEL_109;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_109;
            }
            v1279 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_109;
            }
            v1279 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v437 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37773, v437);
            // goto LABEL_31;
            // goto LABEL_381;
            // goto LABEL_396;
            // label LABEL_109:
            v124 = NativeSupport.exceptionOccurred();
            // goto LABEL_110;
            // goto LABEL_381;
            // label LABEL_382:
            v124 = NativeSupport.raw(a1);
            // goto LABEL_110;
        }
        // label LABEL_31:
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_122;
        }
        v39 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
        v39[0] = v37;
        if (Long.class == 0) {
            // goto LABEL_121;
        }
        if (Long.class == 0) {
            // goto LABEL_121;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_121;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        v46 = Long.valueOf();
        v39[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_121;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_121;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_121;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (((int)v1287) != 0) {
            // goto LABEL_43;
        }
        v1282.m256i_i64[0] = 0x64973CB5564A9018;
        v1282.m256i_i64[1] = v9;
        if (((int)(NativeSupport.raw(37775, v1279))) != 0) {
            // goto LABEL_421;
        }
        if (Object.class == 0) {
            // goto LABEL_522;
        }
        if (lookup == 0) {
            // goto LABEL_522;
        }
        v575 = Object.lookup();
        // goto LABEL_522;
        v669 = env;
        if (Class.class == 0) {
            // goto LABEL_629;
        }
        v670 = NativeSupport.raw(a1, 3, Class.class, 0);
        v669 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_629;
        }
        NativeSupport.raw(a1, v670, 0, MethodHandles.Lookup.class);
        v669 = env;
        if (String.class == 0) {
            // goto LABEL_629;
        }
        NativeSupport.raw(a1, v670, 1, String.class);
        v669 = env;
        if (MethodType.class == 0) {
            // goto LABEL_629;
        }
        NativeSupport.raw(a1, v670, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_522;
        }
        v677 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_522;
        }
        // goto LABEL_522;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_522;
        }
        v679 = env;
        if (self.findStatic == 0) {
            v576 = NativeSupport.raw(a1);
            // goto LABEL_523;
        }
        NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
        v1285 = v575.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_522;
        }
        if (Boolean.class == 0) {
            // goto LABEL_522;
        }
        v685 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_641;
        }
        v1286 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v669 = env;
        // label LABEL_629:
        v576 = NativeSupport.raw(a1);
        // goto LABEL_523;
        NativeSupport.raw(a1, v687, 0, v688);
        if (Long.class == 0) {
            // goto LABEL_522;
        }
        v685 = env;
        if (Long.TYPE == 0) {
            // label LABEL_641:
            v576 = NativeSupport.raw(a1);
            // label LABEL_523:
            v132 = env;
            if ((NativeSupport.raw(a1, v576, Pl.class)) == 0) {
                if ((v576 instanceof Pl) == 0) {
                    // goto LABEL_265;
                }
                // goto LABEL_145;
            }
            // goto LABEL_125;
            // label LABEL_264:
            NativeSupport.raw(a1);
            // goto LABEL_265;
        }
        v693 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v687[1] = v693;
        v687[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_522;
        }
        v696 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_522;
        }
        v669 = env;
        if (Object.class == 0) {
            // goto LABEL_629;
        }
        v698 = NativeSupport.raw(a1, 3, Object.class, 0, v687, v677);
        v698[0] = v575;
        v698[1] = "\u00ed";
        v698[2] = v696;
        if (InternalUtil.class == 0) {
            // goto LABEL_522;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_522;
        }
        v1279 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_522;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_522;
        }
        v1279 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_522;
        }
        v704 = NewGlobalRef(v1279);
        v1279 = sub_46EF4360ED20(a1, 37775, v704);
        // label LABEL_421:
        v464 = env;
        if (Object.class == 0) {
            v579 = NativeSupport.raw(a1);
            // label LABEL_530:
            v156 = env;
            if (Pl.class == 0) {
                // goto LABEL_758;
            }
            if ((NativeSupport.raw(a1, v579, Pl.class)) == 0) {
                if ((v579 instanceof Pl) == 0) {
                    // goto LABEL_1168;
                }
                // label LABEL_145:
                // goto LABEL_174;
            }
            // label LABEL_125:
            v1282.m256i_i64[0] = v9;
            if (((int)(NativeSupport.raw(37777, v1279))) != 0) {
                // label LABEL_126:
                v138 = env;
                if (Object.class == 0) {
                    v178 = NativeSupport.raw(a1);
                    // goto LABEL_171;
                }
                v139 = NativeSupport.raw(a1, 3, Object.class, 0);
                v139[0] = v579;
                // label LABEL_169:
                v178 = NativeSupport.exceptionOccurred();
                // label LABEL_171:
                v136 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1167;
                }
                if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                    // goto LABEL_1168;
                }
                // label LABEL_174:
                v1282.m256i_i64[0] = v9;
                if (((int)(NativeSupport.raw(37784, v1279))) == 0) {
                    v196 = Object.lookup();
                    return;
                    v198 = new Class[3];
                    v198[0] = MethodHandles.Lookup.class;
                    v198[1] = String.class;
                    v198[2] = MethodType.class;
                    v205 = MethodType.methodType();
                    return;
                    v196.findStatic();
                    return;
                    v210 = new Class[3];
                    v210[0] = Object.class;
                    v210[1] = Long.TYPE;
                    v210[2] = Long.TYPE;
                    v219 = MethodType.methodType();
                    v221 = new Object[3];
                    v221[0] = v196;
                    v221[1] = "\u00ef";
                    v221[2] = v219;
                    v1279 = InternalUtil.invokeMethodHandle();
                    v1279 = InternalUtil.spreadOf();
                    v227 = NewGlobalRef(v1279);
                    v1279 = sub_46EF4360ED20(a1, 37784, v227);
                }
                v182 = new Object[3];
                v182[0] = v178;
                v187 = Long.valueOf();
                v182[1] = v187;
                v188 = Long.valueOf();
                v182[2] = v188;
                v192 = InternalUtil.invokeSpread();
                if (v192 == 0) {
                    // goto LABEL_386;
                }
                // label LABEL_185:
                v193 = env;
                // label LABEL_1169:
                NativeSupport.raw(a1);
                return;
                v145 = v141.method();
                v139[1] = v145;
                v146 = InternalUtil.class.method();
                v139[2] = v146;
                v150 = InternalUtil.invokeSpread();
                if (v150 != 0) {
                    Throw();
                } else {
                    v440 = env;
                    if (NullPointerException.class == 0) {
                        v153 = NativeSupport.raw(a1);
                        // goto LABEL_143;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_142;
                // goto LABEL_169;
                // label LABEL_142:
                v153 = NativeSupport.exceptionOccurred();
                // label LABEL_143:
                v136 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1167;
                }
                if ((NativeSupport.raw(a1, v153, Pl.class)) == 0) {
                    // goto LABEL_1168;
                }
                // goto LABEL_145;
            }
            if (Object.class == 0) {
                // goto LABEL_142;
            }
            if (lookup == 0) {
                // goto LABEL_142;
            }
            v152 = Object.lookup();
            // goto LABEL_142;
            v301 = env;
            if (Class.class == 0) {
                // goto LABEL_352;
            }
            v302 = NativeSupport.raw(a1, 3, Class.class, 0);
            v301 = env;
            // label LABEL_352:
            v153 = NativeSupport.raw(a1);
            // goto LABEL_143;
            NativeSupport.raw(a1, v302, 2, v305);
            if (methodType == 0) {
                // goto LABEL_142;
            }
            v309 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
            }
            // goto LABEL_142;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_142;
            }
            v311 = env;
            if (self.findStatic == 0) {
                v153 = NativeSupport.raw(a1);
                // goto LABEL_143;
            }
            v1246 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v152.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
            }
            if (Pl.class == 0) {
                // goto LABEL_797;
            }
            v317 = env;
            v318 = NativeSupport.raw(a1, 3, Class.class, 0, v1246, v309, MethodHandles.Lookup.class);
            v317 = env;
            NativeSupport.raw(a1, v318, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_284;
            }
            v323 = env;
            if (Long.TYPE == 0) {
                v329 = NativeSupport.raw(a1);
                // goto LABEL_408;
            }
            v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v318[1] = v325;
            v318[2] = Long.TYPE;
            // label LABEL_284:
            // label LABEL_408:
            if ((v329 instanceof Pl) == 0) {
                // goto LABEL_904;
            }
            // goto LABEL_174;
            v317 = env;
            v444 = NativeSupport.raw(a1, 3, Object.class, 0, v318);
            v444[0] = v152;
            v444[1] = "\u00ef";
            v444[2] = v328;
            v1279 = InternalUtil.invokeMethodHandle();
            v1279 = InternalUtil.spreadOf();
            v450 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37777, v450);
            // goto LABEL_126;
            // goto LABEL_284;
            v329 = NativeSupport.raw(a1);
            // goto LABEL_408;
        }
        v465 = NativeSupport.raw(a1, 3, Object.class, 0, v39);
        v465[0] = 0x6488ED536B8292AA;
        if (Long.class == 0) {
            // goto LABEL_528;
        }
        if (Long.class == 0) {
            // goto LABEL_528;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_528;
        }
        v471 = Long.valueOf();
        v465[1] = v471;
        if (NativeSupport.hasException()) {
            // goto LABEL_522;
        }
        v472 = Long.valueOf();
        v465[2] = v472;
        if (NativeSupport.hasException()) {
            // goto LABEL_522;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_528;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_528;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_528;
        }
        v476 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_522:
            v576 = NativeSupport.exceptionOccurred();
            // goto LABEL_523;
        }
        // label LABEL_528:
        v579 = NativeSupport.exceptionOccurred();
        // goto LABEL_530;
        v1281 = (int)(v476.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_522;
        }
        if (((int)v1281) == 0) {
            // label LABEL_643:
            v1281 = 0;
            // goto LABEL_644;
        }
        v1282.m256i_i64[0] = v9;
        if (((int)(NativeSupport.raw(37780, v1279))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_514;
            }
            if (lookup == 0) {
                // goto LABEL_514;
            }
            v479 = Object.lookup();
            // goto LABEL_514;
            v481 = env;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v482 = NativeSupport.raw(a1, 3, Class.class, 0);
            v481 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v482, 0, MethodHandles.Lookup.class);
            v481 = env;
            if (String.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v482, 1, String.class);
            v481 = env;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v482, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_514;
            }
            v488 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_514;
            }
            // goto LABEL_514;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_514;
            }
            v490 = env;
            if (self.findStatic == 0) {
                // goto LABEL_638;
            }
            v1253 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v1285 = v479.findStatic();
            // goto LABEL_514;
            v481 = env;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v494 = NativeSupport.raw(a1, 2, Class.class, 0, v1253, v488, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_514;
            }
            v498 = env;
            if (Long.TYPE == 0) {
                // label LABEL_639:
                v570 = NativeSupport.raw(a1);
                // label LABEL_631:
                v127 = env;
                if (Pl.class == 0) {
                    // goto LABEL_898;
                }
                if ((NativeSupport.raw(a1, v570, Pl.class)) == 0) {
                    // goto LABEL_265;
                }
                // goto LABEL_145;
            }
            v500 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v494[0] = v500;
            v494[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_514;
            }
            v503 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_514;
            }
            v481 = env;
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v505 = NativeSupport.raw(a1, 3, Object.class, 0, v494);
            v505[0] = v479;
            v505[1] = "\u00c4";
            v505[2] = v503;
            if (InternalUtil.class == 0) {
                // goto LABEL_514;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_514;
            }
            v1279 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_514;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_514;
            }
            v1279 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_514;
            }
            v511 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37780, v511);
        }
        v481 = env;
        if (Object.class == 0) {
            // label LABEL_630:
            v570 = NativeSupport.raw(a1);
            // goto LABEL_631;
        }
        v513 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_514;
        }
        if (Long.class == 0) {
            // goto LABEL_514;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_514;
        }
        v519 = Long.valueOf();
        v513[0] = v519;
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        v520 = Long.valueOf();
        v513[1] = v520;
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_514;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_514;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_514;
        }
        v524 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        v1282.m256i_i64[0] = 0x648D99A26AEE2E2F;
        v1282.m256i_i64[1] = v9;
        if (((int)(NativeSupport.raw(37782, v1279))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_514;
            }
            if (lookup == 0) {
                // goto LABEL_514;
            }
            v526 = Object.lookup();
            // goto LABEL_514;
            v481 = env;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v528 = NativeSupport.raw(a1, 3, Class.class, 0);
            v481 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v528, 0, MethodHandles.Lookup.class);
            v481 = env;
            if (String.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v528, 1, String.class);
            v481 = env;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v528, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_514;
            }
            v534 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_514;
            }
            // goto LABEL_514;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_514;
            }
            v490 = env;
            v1255 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v1285 = v526.findStatic();
            // goto LABEL_514;
            v481 = env;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v539 = NativeSupport.raw(a1, 3, Class.class, 0, v1255, v534, MethodHandles.Lookup.class);
            v481 = env;
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v539, 0, Object.class);
            v498 = env;
            v545 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v539[1] = v545;
            v539[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_514;
            }
            v548 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_514;
            }
            v481 = env;
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v550 = NativeSupport.raw(a1, 3, Object.class, 0, v539);
            v550[0] = v526;
            v550[1] = "\u00ed";
            v550[2] = v548;
            if (InternalUtil.class == 0) {
                // goto LABEL_514;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_514;
            }
            v1279 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_514;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_514;
            }
            v1279 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_514;
            }
            v556 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37782, v556);
            // goto LABEL_503;
            // goto LABEL_639;
            // label LABEL_514:
            v570 = NativeSupport.exceptionOccurred();
            // goto LABEL_631;
            // label LABEL_638:
            v570 = NativeSupport.raw(a1);
            // goto LABEL_631;
        }
        // label LABEL_503:
        v481 = env;
        if (Object.class == 0) {
            // goto LABEL_630;
        }
        v558 = NativeSupport.raw(a1, 3, Object.class, 0, v513);
        v558[0] = v524;
        if (Long.class == 0) {
            // goto LABEL_514;
        }
        if (Long.class == 0) {
            // goto LABEL_514;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_514;
        }
        v564 = Long.valueOf();
        v558[1] = v564;
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        v565 = Long.valueOf();
        v558[2] = v565;
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_514;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_514;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_514;
        }
        v569 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        // label LABEL_43:
        v1282.m256i_i32[0] = 1056964608;
        v1282.m256i_i64[1] = 0x648EFC853DE7CAE7;
        v1282.m256i_i64[2] = v9;
        if (((int)(NativeSupport.raw(37786, v1279))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_518;
            }
            if (lookup == 0) {
                // goto LABEL_518;
            }
            v572 = Object.lookup();
            // goto LABEL_518;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_560;
            }
            v583 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_560;
            }
            NativeSupport.raw(a1, v583, 0, MethodHandles.Lookup.class);
            v52 = env;
            if (String.class == 0) {
                // goto LABEL_560;
            }
            NativeSupport.raw(a1, v583, 1, String.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_560;
            }
            NativeSupport.raw(a1, v583, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_518;
            }
            v590 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_518;
            }
            // goto LABEL_518;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_518;
            }
            v592 = env;
            if (self.findStatic == 0) {
                v573 = NativeSupport.raw(a1);
                // goto LABEL_561;
            }
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v572.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_518;
            }
            if (Float.class == 0) {
                // goto LABEL_518;
            }
            v598 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_640;
            }
            v1285 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_560;
            }
            v601 = NativeSupport.raw(a1, 4, Class.class, 0);
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_560;
            }
            NativeSupport.raw(a1, v601, 0, Object.class);
            v604 = env;
            NativeSupport.raw(a1, v601, 1, Float.TYPE);
            if (Long.class == 0) {
                // label LABEL_518:
                v573 = NativeSupport.exceptionOccurred();
                // label LABEL_561:
                v127 = env;
                if (Pl.class == 0) {
                    // goto LABEL_898;
                }
                if ((NativeSupport.raw(a1, v573, Pl.class)) == 0) {
                    // goto LABEL_265;
                }
                v1282.m256i_i64[0] = v9;
                if (((int)(NativeSupport.raw(37789, v1279))) == 0) {
                    v636 = Object.lookup();
                    return;
                    v638 = new Class[3];
                    v638[0] = MethodHandles.Lookup.class;
                    v638[1] = String.class;
                    v638[2] = MethodType.class;
                    v645 = MethodType.methodType();
                    return;
                    v636.findStatic();
                    return;
                    v650 = new Class[3];
                    v650[0] = Object.class;
                    v650[1] = Long.TYPE;
                    v650[2] = Long.TYPE;
                    v659 = MethodType.methodType();
                    v661 = new Object[3];
                    v661[0] = v636;
                    v661[1] = "\u00ef";
                    v661[2] = v659;
                    v1279 = InternalUtil.invokeMethodHandle();
                    v1279 = InternalUtil.spreadOf();
                    v667 = NewGlobalRef(v1279);
                    v1279 = sub_46EF4360ED20(a1, 37789, v667);
                }
                v624 = new Object[3];
                v624[0] = v573;
                v629 = Long.valueOf();
                v624[1] = v629;
                v630 = Long.valueOf();
                v624[2] = v630;
                v634 = InternalUtil.invokeSpread();
                if (v634 == 0) {
                    // goto LABEL_386;
                }
                // goto LABEL_323;
            }
            v598 = env;
            if (Long.TYPE == 0) {
                // label LABEL_640:
                v573 = NativeSupport.raw(a1);
                // goto LABEL_561;
            }
            v609 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v601[2] = v609;
            v601[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_518;
            }
            v613 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_518;
            }
            v52 = env;
            if (Object.class == 0) {
                // label LABEL_560:
                v573 = NativeSupport.raw(a1);
                // goto LABEL_561;
            }
            v615 = NativeSupport.raw(a1, 3, Object.class, 0, v601, v590);
            v615[0] = v572;
            v615[1] = "\u00ed";
            v615[2] = v613;
            if (InternalUtil.class == 0) {
                // goto LABEL_518;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_518;
            }
            v1279 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_518;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_518;
            }
            v1279 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_518;
            }
            v621 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37786, v621);
        }
        v52 = env;
        if (Object.class == 0) {
            // goto LABEL_560;
        }
        v53 = NativeSupport.raw(a1, 4, Object.class, 0);
        v53[0] = 0x6488ED536B8292AA;
        if (Float.class == 0) {
            // goto LABEL_518;
        }
        if (Float.class == 0) {
            // goto LABEL_518;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_518;
        }
        v57 = Float.valueOf();
        v53[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_518;
        }
        if (Long.class == 0) {
            // goto LABEL_518;
        }
        if (Long.class == 0) {
            // goto LABEL_518;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_518;
        }
        v63 = Long.valueOf();
        v53[2] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_518;
        }
        v64 = Long.valueOf();
        v53[3] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_518;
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
        v68 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_518;
        }
        if (Float.class == 0) {
            // goto LABEL_518;
        }
        if (self.floatValue == 0) {
            // goto LABEL_518;
        }
        v70 = v68.floatValue();
        v1281 = (int)v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_518;
        }
        if (v1281 > 0.9) {
            v1281 = 1;
            v1282.m256i_i32[0] = v1287;
            // goto LABEL_644;
        }
        v706.m128_i32[0] = 1063675494;
        v1281 = (_mm_cmpneq_ss((__m128)(unsigned int)v1281, v706).m128_u32)[0];
        v1282.m256i_i32[0] = v1287;
        if (((int)v1287) == 0) {
            // goto LABEL_643;
        }
        // label LABEL_644:
        if (v634 == 0) {
        }
        v634.fI = (int)v1281;
        v1282.m256i_i64[0] = 0x648CCD8F98074EFF;
        v1282.m256i_i64[1] = v9;
        if (((int)(NativeSupport.raw(37791, v1279))) == 0) {
            v710 = Object.lookup();
            return;
            v712 = new Class[3];
            v712[0] = MethodHandles.Lookup.class;
            v712[1] = String.class;
            v712[2] = MethodType.class;
            v719 = MethodType.methodType();
            return;
            v1285 = v710.findStatic();
            return;
            v724 = new Class[3];
            v724[0] = Object.class;
            v724[1] = Long.TYPE;
            v724[2] = Long.TYPE;
            v733 = MethodType.methodType();
            v735 = new Object[3];
            v735[0] = v710;
            v735[1] = "\u00ed";
            v735[2] = v733;
            v1279 = InternalUtil.invokeMethodHandle();
            v1279 = InternalUtil.spreadOf();
            v741 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37791, v741);
        }
        v743 = new Object[3];
        v743[0] = arg0;
        v748 = Long.valueOf();
        v743[1] = v748;
        v749 = Long.valueOf();
        v743[2] = v749;
        v753 = InternalUtil.invokeSpread();
        v1282.m256i_i32[0] = v1287;
        if (((int)v1287) != 0) {
            // goto LABEL_693;
        }
        if (CEs.class == 0) {
            v775 = NativeSupport.exceptionOccurred();
            v156 = env;
            if ((NativeSupport.raw(a1, v775, Pl.class)) == 0) {
                v899 = v775 instanceof Pl;
                // label LABEL_1124:
                if (v899 == 0) {
                    // goto LABEL_1168;
                }
                // label LABEL_1126:
                v1282.m256i_i64[0] = v9;
                if (((int)(NativeSupport.raw(37795, v1279))) == 0) {
                    v1197 = Object.lookup();
                    return;
                    v1199 = new Class[3];
                    v1199[0] = MethodHandles.Lookup.class;
                    v1199[1] = String.class;
                    v1199[2] = MethodType.class;
                    v1206 = MethodType.methodType();
                    return;
                    v1197.findStatic();
                    return;
                    v1211 = new Class[3];
                    v1211[0] = Object.class;
                    v1211[1] = Long.TYPE;
                    v1211[2] = Long.TYPE;
                    v1220 = MethodType.methodType();
                    v1222 = new Object[3];
                    v1222[0] = v1197;
                    v1222[1] = "\u00ef";
                    v1222[2] = v1220;
                    v1279 = InternalUtil.invokeMethodHandle();
                    v1279 = InternalUtil.spreadOf();
                    v1228 = NewGlobalRef(v1279);
                    v1279 = sub_46EF4360ED20(a1, 37795, v1228);
                }
                v1230 = new Object[3];
                v1230[0] = v775;
                v1235 = Long.valueOf();
                v1230[1] = v1235;
                v1236 = Long.valueOf();
                v1230[2] = v1236;
                v1240 = InternalUtil.invokeSpread();
                // label LABEL_1164:
                if (v1240 == 0) {
                    // label LABEL_386:
                    return;
                }
                // goto LABEL_185;
            }
            v1282.m256i_i64[0] = v9;
            if (((int)(NativeSupport.raw(37793, v1279))) != 0) {
                // label LABEL_840:
                v781 = env;
                v905 = NativeSupport.raw(a1, 3, Object.class, 0, v743);
                v905[0] = v775;
                v911 = Long.valueOf();
                v905[1] = v911;
                v912 = Long.valueOf();
                v905[2] = v912;
                v916 = InternalUtil.invokeSpread();
                if (v916 != 0) {
                    Throw();
                } else {
                    v1188 = env;
                    if (NullPointerException.class == 0) {
                        v900 = NativeSupport.raw(a1);
                        // goto LABEL_1122;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_1108;
                // goto LABEL_1105;
            }
            if (Object.class == 0) {
                // goto LABEL_1108;
            }
            if (lookup == 0) {
                // goto LABEL_1108;
            }
            v779 = Object.lookup();
            // goto LABEL_1108;
            v781 = env;
            if (Class.class == 0) {
                // goto LABEL_1105;
            }
            v782 = NativeSupport.raw(a1, 3, Class.class, 0);
            v781 = env;
            // label LABEL_1105:
            v900 = NativeSupport.raw(a1);
            // goto LABEL_1122;
            NativeSupport.raw(a1, v782, 2, v785);
            if (methodType == 0) {
                // goto LABEL_1108;
            }
            v789 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1108;
            }
            // goto LABEL_1108;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1108;
            }
            v791 = env;
            if (self.findStatic == 0) {
                v900 = NativeSupport.raw(a1);
                // label LABEL_1122:
                v136 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1167;
                }
                v899 = NativeSupport.raw(a1, v900, Pl.class);
                // goto LABEL_1124;
            }
            v1260 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v779.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_1108:
                v900 = NativeSupport.exceptionOccurred();
                // goto LABEL_1122;
            }
            v797 = env;
            v798 = NativeSupport.raw(a1, 3, Class.class, 0, v1260, v789, MethodHandles.Lookup.class);
            v797 = env;
            NativeSupport.raw(a1, v798, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_757;
            }
            v803 = env;
            if (Long.TYPE == 0) {
                v816 = NativeSupport.raw(a1);
                // goto LABEL_837;
            }
            v805 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v798[1] = v805;
            v798[2] = Long.TYPE;
            // label LABEL_757:
            // label LABEL_837:
            if ((v816 instanceof Pl) == 0) {
                // goto LABEL_904;
            }
            // goto LABEL_1126;
            v797 = env;
            v810 = NativeSupport.raw(a1, 3, Object.class, 0, v798);
            v810[0] = v779;
            v810[1] = "\u00ef";
            v810[2] = v808;
            if (InternalUtil.class == 0) {
                // goto LABEL_757;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_757;
            }
            v1279 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_757;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_757;
            }
            v1279 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_757;
            }
            v903 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37793, v903);
            // goto LABEL_840;
            v816 = NativeSupport.raw(a1);
            // goto LABEL_837;
            // label LABEL_797:
            NativeSupport.exceptionOccurred();
            // goto LABEL_759;
            // label LABEL_758:
            NativeSupport.raw(a1);
            // label LABEL_759:
            // goto LABEL_1168;
        }
        if ((0x6488ED536B8292AA == 0) || ((0x6488ED536B8292AA instanceof CEs) == 0)) {
            // label LABEL_710:
            // goto LABEL_711;
        }
        // label LABEL_693:
        if ((v753 instanceof CEs) == 0) {
            // goto LABEL_896;
        }
        v1282.m256i_i64[0] = hm.db ^ 0x27FA9BFA77AA;
        v1282.m256i_i64[1] = v753;
        v1282.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_764;
        }
        v1282.m256i_i64[2] = new Object[v1282.m256i_u32[4]];
        if (v1282.m256i_i64[2] == 0) {
            // goto LABEL_764;
        }
        *(v1282.m256i_u64[2]) = *(v1282.m256i_u64[1]);
        v759 = *(v1282.m256i_u64[2]);
        v1282.m256i_i64[1] = v1282.m256i_i64[3];
        v1282.m256i_i64[2] = v1282.m256i_i64[3];
        v1283 = 1;
        v1282.m256i_i64[3] = v1283;
        if (v1282.m256i_i64[1] == 0) {
            // goto LABEL_762;
        }
        *((v759) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_764;
        }
        *(v1282.m256i_u64[1]) = *v1282.m256i_i8;
        v1282.m256i_i64[0] = v1282.m256i_i64[2];
        *(v1282.m256i_u64[2]) = *(v1282.m256i_u64[1]);
        v1282.m256i_i64[1] = v1282.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_764;
        }
        if (Long.class == 0) {
            // goto LABEL_764;
        }
        v763 = env;
        if (Long.valueOf == 0) {
            v820 = NativeSupport.raw(a1);
            // goto LABEL_854;
        }
        v1282.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v1282.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_764;
        }
        v1282.m256i_i32[6] = 0;
        v1282.m256i_i64[2] = v1282.m256i_i64[3];
        v1282.m256i_i64[3] = v1282.m256i_i64[2];
        v1282.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_764;
        }
        if (hm.class == 0) {
            // goto LABEL_764;
        }
        if (self.b == 0) {
            // goto LABEL_764;
        }
        if (self == 0) {
            // label LABEL_762:
            v822 = env;
            if (NullPointerException.class == 0) {
                v820 = NativeSupport.raw(a1);
                // label LABEL_854:
                v127 = env;
                if (Pl.class == 0) {
                    // goto LABEL_898;
                }
                if ((NativeSupport.raw(a1, v820, Pl.class)) == 0) {
                    // goto LABEL_265;
                }
                v1282.m256i_i64[0] = v9;
                if (((int)(NativeSupport.raw(37798, v1279))) == 0) {
                    v919 = Object.lookup();
                    return;
                    v921 = new Class[3];
                    v921[0] = MethodHandles.Lookup.class;
                    v921[1] = String.class;
                    v921[2] = MethodType.class;
                    v928 = MethodType.methodType();
                    return;
                    v919.findStatic();
                    return;
                    v933 = new Class[3];
                    v933[0] = Object.class;
                    v933[1] = Long.TYPE;
                    v933[2] = Long.TYPE;
                    v942 = MethodType.methodType();
                    v944 = new Object[3];
                    v944[0] = v919;
                    v944[1] = "\u00ef";
                    v944[2] = v942;
                    v1279 = InternalUtil.invokeMethodHandle();
                    v1279 = InternalUtil.spreadOf();
                    v950 = NewGlobalRef(v1279);
                    v1279 = sub_46EF4360ED20(a1, 37798, v950);
                }
                v952 = new Object[3];
                v952[0] = v820;
                v957 = Long.valueOf();
                v952[1] = v957;
                v958 = Long.valueOf();
                v952[2] = v958;
                v962 = InternalUtil.invokeSpread();
                if (v962 == 0) {
                    // label LABEL_896:
                    // goto LABEL_386;
                }
                // label LABEL_323:
                Throw();
                return;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_764:
            v820 = NativeSupport.exceptionOccurred();
            // goto LABEL_854;
        }
        v1281 = 0x6488ED536B8292AA.b(v1282);
        if (NativeSupport.hasException()) {
            // goto LABEL_764;
        }
        v1282.m256i_i32[0] = v1287;
        if (((int)v1287) == 0) {
            if (((int)v1281) == 0) {
                // goto LABEL_710;
            }
            // label LABEL_711:
            v1281 = 1;
        }
        if (v962 == 0) {
            v768 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_726;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_723;
            }
        }
        v774 = NativeSupport.exceptionOccurred();
        // goto LABEL_766;
        field(v769) = (int)v1281;
        if (NativeSupport.hasException()) {
            // goto LABEL_723;
        }
        // goto LABEL_722;
        v768 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_726:
            v774 = NativeSupport.raw(a1);
            // label LABEL_766:
            v136 = env;
            if (Pl.class == 0) {
                // goto LABEL_1167;
            }
            if ((NativeSupport.raw(a1, v774, Pl.class)) == 0) {
                // goto LABEL_1168;
            }
            // label LABEL_768:
            v1282.m256i_i64[0] = v9;
            if (((int)(NativeSupport.raw(37801, v1279))) != 0) {
                // goto LABEL_906;
            }
            if (Object.class == 0) {
                // goto LABEL_1111;
            }
            if (lookup == 0) {
                // goto LABEL_1111;
            }
            v825 = Object.lookup();
            // goto LABEL_1111;
            v827 = env;
            if (Class.class == 0) {
                // goto LABEL_1102;
            }
            v828 = NativeSupport.raw(a1, 3, Class.class, 0);
            v827 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1102;
            }
            NativeSupport.raw(a1, v828, 0, MethodHandles.Lookup.class);
            v827 = env;
            if (String.class == 0) {
                // goto LABEL_1102;
            }
            NativeSupport.raw(a1, v828, 1, String.class);
            v827 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1102;
            }
            NativeSupport.raw(a1, v828, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1111;
            }
            v835 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1111;
            }
            // goto LABEL_1111;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1111;
            }
            v837 = env;
            if (self.findStatic == 0) {
                v963 = NativeSupport.raw(a1);
                // goto LABEL_1112;
            }
            v1262 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v825.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_1111;
            }
            v843 = env;
            v844 = NativeSupport.raw(a1, 3, Class.class, 0, v1262, v835, MethodHandles.Lookup.class);
            v843 = env;
            NativeSupport.raw(a1, v844, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_796:
                v862 = NativeSupport.exceptionOccurred();
                // goto LABEL_902;
            }
            v849 = env;
            if (Long.TYPE == 0) {
                v862 = NativeSupport.raw(a1);
                // label LABEL_902:
                if ((v862 instanceof Pl) != 0) {
                    // label LABEL_1063:
                    v1282.m256i_i64[0] = v9;
                    if (((int)(NativeSupport.raw(37811, v1279))) == 0) {
                        v1143 = Object.lookup();
                        return;
                        v1145 = new Class[3];
                        v1145[0] = MethodHandles.Lookup.class;
                        v1145[1] = String.class;
                        v1145[2] = MethodType.class;
                        v1152 = MethodType.methodType();
                        return;
                        v1143.findStatic();
                        return;
                        v1157 = new Class[3];
                        v1157[0] = Object.class;
                        v1157[1] = Long.TYPE;
                        v1157[2] = Long.TYPE;
                        v1166 = MethodType.methodType();
                        v1168 = new Object[3];
                        v1168[0] = v1143;
                        v1168[1] = "\u00ef";
                        v1168[2] = v1166;
                        v1279 = InternalUtil.invokeMethodHandle();
                        v1279 = InternalUtil.spreadOf();
                        v1174 = NewGlobalRef(v1279);
                        v1279 = sub_46EF4360ED20(a1, 37811, v1174);
                    }
                    v1176 = new Object[3];
                    v1176[0] = v862;
                    v1181 = Long.valueOf();
                    v1176[1] = v1181;
                    v1182 = Long.valueOf();
                    v1176[2] = v1182;
                    v1186 = InternalUtil.invokeSpread();
                    // goto LABEL_1164;
                }
                // label LABEL_904:
                v193 = env;
                // goto LABEL_1169;
            }
            v851 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v844[1] = v851;
            v844[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_796;
            }
            v854 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_796;
            }
            v843 = env;
            v856 = NativeSupport.raw(a1, 3, Object.class, 0, v844);
            v856[0] = v825;
            v856[1] = "\u00ef";
            v856[2] = v854;
            if (InternalUtil.class == 0) {
                // goto LABEL_796;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_796;
            }
            v1279 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_796;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_796;
            }
            v1279 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_796;
            }
            v966 = NewGlobalRef(v1279);
            v1279 = sub_46EF4360ED20(a1, 37801, v966);
            // label LABEL_906:
            v827 = env;
            v968 = NativeSupport.raw(a1, 3, Object.class, 0);
            v968[0] = v1186;
            v974 = Long.valueOf();
            v968[1] = v974;
            v975 = Long.valueOf();
            v968[2] = v975;
            v979 = InternalUtil.invokeSpread();
            if (v979 != 0) {
                Throw();
            } else {
                v1190 = env;
                if (NullPointerException.class == 0) {
                    v963 = NativeSupport.raw(a1);
                    // label LABEL_1112:
                    v136 = env;
                    if ((NativeSupport.raw(a1, v963, Pl.class)) != 0) {
                        // goto LABEL_1063;
                    }
                    // label LABEL_1168:
                    v193 = env;
                    // goto LABEL_1169;
                    // label LABEL_1167:
                    NativeSupport.raw(a1);
                    // goto LABEL_1168;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_1111:
            v963 = NativeSupport.exceptionOccurred();
            // goto LABEL_1112;
            // label LABEL_1102:
            v963 = NativeSupport.raw(a1);
            // goto LABEL_1112;
            v862 = NativeSupport.raw(a1);
            // goto LABEL_902;
            // goto LABEL_797;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_723;
        }
        // label LABEL_722:
        v1281 = NativeSupport.getField(0x6488ED536B8292AA, v769);
        if (NativeSupport.hasException()) {
            // label LABEL_723:
            v125 = NativeSupport.exceptionOccurred();
            v127 = env;
            if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                // goto LABEL_265;
            }
            // goto LABEL_768;
            // label LABEL_898:
            NativeSupport.raw(a1);
            // goto LABEL_265;
        }
        v1282.m256i_i32[0] = v1287;
        if (((int)v1287) == 0) {
            if (((int)v1281) != 0) {
                v1282.m256i_i64[0] = v9;
                if (((int)(NativeSupport.raw(37803, v1279))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_1058;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1058;
                    }
                    v864 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_828;
                    }
                    // goto LABEL_1058;
                    v866 = env;
                    if (Class.class == 0) {
                        // goto LABEL_829;
                    }
                    v867 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v866 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_829;
                    }
                    NativeSupport.raw(a1, v867, 0, MethodHandles.Lookup.class);
                    v866 = env;
                    if (String.class == 0) {
                        // goto LABEL_829;
                    }
                    NativeSupport.raw(a1, v867, 1, String.class);
                    v866 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_829;
                    }
                    NativeSupport.raw(a1, v867, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_828;
                    }
                    v874 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_828;
                    }
                    // goto LABEL_828;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_828;
                    }
                    v876 = env;
                    if (self.findStatic == 0) {
                        v897 = NativeSupport.raw(a1);
                        // goto LABEL_830;
                    }
                    v1264 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                    v864.findStatic();
                    // goto LABEL_828;
                    v866 = env;
                    if (Class.class == 0) {
                        // goto LABEL_829;
                    }
                    v880 = NativeSupport.raw(a1, 2, Class.class, 0, v1264, v874, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_828;
                    }
                    v884 = env;
                    if (Long.TYPE == 0) {
                        v897 = NativeSupport.raw(a1);
                        // goto LABEL_830;
                    }
                    v886 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v880[0] = v886;
                    v880[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_828;
                    }
                    v889 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_828;
                    }
                    v866 = env;
                    if (Object.class == 0) {
                        // label LABEL_829:
                        v897 = NativeSupport.raw(a1);
                        // goto LABEL_830;
                    }
                    v891 = NativeSupport.raw(a1, 3, Object.class, 0, v880);
                    v891[0] = v864;
                    v891[1] = "\u00c4";
                    v891[2] = v889;
                    // label LABEL_828:
                    v897 = NativeSupport.exceptionOccurred();
                    // label LABEL_830:
                    v127 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_898;
                    }
                    if ((NativeSupport.raw(a1, v897, Pl.class)) == 0) {
                        // goto LABEL_265;
                    }
                    // label LABEL_1062:
                    // goto LABEL_1063;
                    v980 = NewGlobalRef(v1279);
                    v1279 = sub_46EF4360ED20(a1, 37803, v980);
                }
                v827 = env;
                if (Object.class == 0) {
                    // goto LABEL_1102;
                }
                v982 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_1111;
                }
                if (Long.class == 0) {
                    // goto LABEL_1111;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_1111;
                }
                v988 = Long.valueOf();
                v982[0] = v988;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v989 = Long.valueOf();
                v982[1] = v989;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1111;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_1058;
                }
                v993 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v1282.m256i_i64[0] = 0x648D99A26AEE2E2F;
                v1282.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(37806, v1279))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_1058;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1058;
                    }
                    v995 = Object.lookup();
                    // goto LABEL_1058;
                    v997 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1059;
                    }
                    v998 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v997 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1059;
                    }
                    NativeSupport.raw(a1, v998, 0, MethodHandles.Lookup.class);
                    v997 = env;
                    if (String.class == 0) {
                        // goto LABEL_1059;
                    }
                    NativeSupport.raw(a1, v998, 1, String.class);
                    v997 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_1059;
                    }
                    NativeSupport.raw(a1, v998, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_1058;
                    }
                    v1005 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1058;
                    }
                    // goto LABEL_1058;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1058;
                    }
                    v1007 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_1104;
                    }
                    v1267 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                    v995.findStatic();
                    // goto LABEL_1058;
                    v997 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1059;
                    }
                    v1011 = NativeSupport.raw(a1, 3, Class.class, 0, v1267, v1005, MethodHandles.Lookup.class);
                    v997 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1059;
                    }
                    NativeSupport.raw(a1, v1011, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_1058;
                    }
                    v1016 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_1103;
                    }
                    v1018 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1011[1] = v1018;
                    v1011[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_1058;
                    }
                    v1021 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1058;
                    }
                    v997 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1059;
                    }
                    v1023 = NativeSupport.raw(a1, 3, Object.class, 0, v1011);
                    v1023[0] = v995;
                    v1023[1] = "\u00ed";
                    v1023[2] = v1021;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1058;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_1058;
                    }
                    v1279 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1058;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_1058;
                    }
                    v1279 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1058;
                    }
                    v1029 = NewGlobalRef(v1279);
                    v1279 = sub_46EF4360ED20(a1, 37806, v1029);
                }
                v997 = env;
                if (Object.class == 0) {
                    // goto LABEL_1059;
                }
                v1031 = NativeSupport.raw(a1, 3, Object.class, 0, v982);
                v1031[0] = v993;
                if (Long.class == 0) {
                    // goto LABEL_1058;
                }
                if (Long.class == 0) {
                    // goto LABEL_1058;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_1058;
                }
                v1037 = Long.valueOf();
                v1031[1] = v1037;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v1038 = Long.valueOf();
                v1031[2] = v1038;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_1058;
                }
                v1042 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v1282.m256i_i64[0] = 0x6494939A6B3DD153;
                v1282.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(37808, v1279))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_1058;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1058;
                    }
                    v1044 = Object.lookup();
                    // goto LABEL_1058;
                    v997 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1059;
                    }
                    v1046 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v997 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1059;
                    }
                    NativeSupport.raw(a1, v1046, 0, MethodHandles.Lookup.class);
                    v997 = env;
                    if (String.class == 0) {
                        // goto LABEL_1059;
                    }
                    NativeSupport.raw(a1, v1046, 1, String.class);
                    v997 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_1059;
                    }
                    NativeSupport.raw(a1, v1046, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_1058;
                    }
                    v1053 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1058;
                    }
                    // goto LABEL_1058;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1058;
                    }
                    v1007 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_1104;
                    }
                    v1269 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                    v1044.findStatic();
                    // goto LABEL_1058;
                    v997 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1059;
                    }
                    v1058 = NativeSupport.raw(a1, 3, Class.class, 0, v1269, v1053, MethodHandles.Lookup.class);
                    v997 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1059;
                    }
                    NativeSupport.raw(a1, v1058, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_1058;
                    }
                    v1016 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_1103;
                    }
                    v1064 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1058[1] = v1064;
                    v1058[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_1058;
                    }
                    v1067 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1058;
                    }
                    v997 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1059;
                    }
                    v1069 = NativeSupport.raw(a1, 3, Object.class, 0, v1058);
                    v1069[0] = v1044;
                    v1069[1] = "\u00ed";
                    v1069[2] = v1067;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1058;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_1058;
                    }
                    v1279 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1058;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_1058;
                    }
                    v1279 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1058;
                    }
                    v1075 = NewGlobalRef(v1279);
                    v1279 = sub_46EF4360ED20(a1, 37808, v1075);
                }
                v997 = env;
                if (Object.class == 0) {
                    // goto LABEL_1059;
                }
                v1077 = NativeSupport.raw(a1, 3, Object.class, 0, v1031);
                v1077[0] = v1042;
                if (Long.class == 0) {
                    // goto LABEL_1058;
                }
                if (Long.class == 0) {
                    // goto LABEL_1058;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_1058;
                }
                v1083 = Long.valueOf();
                v1077[1] = v1083;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v1084 = Long.valueOf();
                v1077[2] = v1084;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_1058;
                }
                v1088 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v1282.m256i_i64[0] = 0x64979FE31AC72B13;
                v1282.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(37809, v1279))) != 0) {
                    // goto LABEL_1044;
                }
                if (Object.class == 0) {
                    // goto LABEL_1058;
                }
                if (lookup == 0) {
                    // goto LABEL_1058;
                }
                v1090 = Object.lookup();
                // goto LABEL_1058;
                v997 = env;
                if (Class.class == 0) {
                    // goto LABEL_1059;
                }
                v1092 = NativeSupport.raw(a1, 3, Class.class, 0);
                v997 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1059;
                }
                NativeSupport.raw(a1, v1092, 0, MethodHandles.Lookup.class);
                v997 = env;
                if (String.class == 0) {
                    // goto LABEL_1059;
                }
                NativeSupport.raw(a1, v1092, 1, String.class);
                v997 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_1059;
                }
                NativeSupport.raw(a1, v1092, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_1058;
                }
                v1099 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                // goto LABEL_1058;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1058;
                }
                v1007 = env;
                NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v1090.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (Float.class == 0) {
                    // goto LABEL_1058;
                }
                v1016 = env;
                if (Float.TYPE == 0) {
                    // goto LABEL_1103;
                }
                NativeSupport.raw(a1, Float.class, Float.TYPE);
                v997 = env;
                if (Class.class == 0) {
                    // goto LABEL_1059;
                }
                v1107 = NativeSupport.raw(a1, 3, Class.class, 0);
                v997 = env;
                if (Object.class == 0) {
                    // goto LABEL_1059;
                }
                NativeSupport.raw(a1, v1107, 0, Object.class);
                v1016 = env;
                v1113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1107[1] = v1113;
                v1107[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1058;
                }
                v1116 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v997 = env;
                if (Object.class == 0) {
                    // goto LABEL_1059;
                }
                v1118 = NativeSupport.raw(a1, 3, Object.class, 0, v1107, v1099);
                v1118[0] = v1090;
                v1118[1] = "\u00ed";
                v1118[2] = v1116;
                if (InternalUtil.class == 0) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_1058;
                }
                v1279 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_1058;
                }
                v1279 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v1124 = NewGlobalRef(v1279);
                v1279 = sub_46EF4360ED20(a1, 37809, v1124);
                // label LABEL_1044:
                v997 = env;
                v1126 = NativeSupport.raw(a1, 3, Object.class, 0, v1077);
                v1126[0] = v1088;
                if (Long.class == 0) {
                    // goto LABEL_1058;
                }
                if (Long.class == 0) {
                    // goto LABEL_1058;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_1058;
                }
                v1132 = Long.valueOf();
                v1126[1] = v1132;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v1133 = Long.valueOf();
                v1126[2] = v1133;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1058;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_1058;
                }
                v1137 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                if (Float.class == 0) {
                    // goto LABEL_1058;
                }
                if (self.floatValue == 0) {
                    // goto LABEL_1058;
                }
                v1139 = v1137.floatValue();
                v1281 = (int)v1139;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                v1282.m256i_i32[0] = 1101004800;
                v1281 = v1281 * 20.0;
                v1281 = NativeSupport.raw(a1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_1058;
                }
                // goto LABEL_1115;
                // label LABEL_1059:
                v1140 = NativeSupport.raw(a1);
                // goto LABEL_1060;
                // label LABEL_1103:
                v1140 = NativeSupport.raw(a1);
                // goto LABEL_1060;
                // label LABEL_1058:
                v1140 = NativeSupport.exceptionOccurred();
                // label LABEL_1060:
                v136 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1167;
                }
                if ((NativeSupport.raw(a1, v1140, Pl.class)) == 0) {
                    // goto LABEL_1168;
                }
                // goto LABEL_1062;
                // label LABEL_1104:
                v1140 = NativeSupport.raw(a1);
                // goto LABEL_1060;
            }
            v1281 = 0;
        }
        // label LABEL_1115:
        v897.f1 = (int)v1281;
    }

    // native EA: 0x46ef3a4d0790  ((La/Jb;)V)
    // lift confidence: low
    public void L(Jb arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, PopLocalFrame, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement
        return 0;
    }

    // native EA: 0x46ef3a4eda50  (()Z)
    // lift confidence: medium
    protected boolean v() {
        return false;
    }

    // native EA: 0x46ef3a4eda60  (()Z)
    // lift confidence: low
    protected boolean D() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v28;
            long v29;
            long v30;
            long v31;
            long v33;
            long v36;
            long v38;
            long v45;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v73;
            long v77;
            long v78;
            long v84;
            long v85;
            long v89;
            long v91;
            long v92;
            long v94;
            long v97;
            long v101;
            long v103;
            long v108;
            long v109;
            long v114;
            long v116;
            long v119;
            long v120;
            long v122;
            long v124;
            long v125;
            long v131;
            long v132;
            long v136;
            long v138;
            long v139;
            long v141;
            long v144;
            long v148;
            long v150;
            long v155;
            long v156;
            long v161;
            long v163;
            long v166;
            long v167;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            long v184;
            long v185;
            long v187;
            long v194;
            long v196;
            long v201;
            long v202;
            long v207;
            long v209;
            long v212;
            long v213;
            long v216;
            int v220;
            long v224;
            long v228;
            long v229;
            long v232;
            long v234;
            long v241;
            long v246;
            long v255;
            long v257;
            long v263;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v281;
            long v285;
            long v291;
            long v294;
            long v300;
            long v302;
            long v309;
            long v311;
            long v317;
            long v325;
            long v331;
            long v334;
            long v336;
            long v342;
            long v344;
            long v350;
            long v351;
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
            long v407;
            long v409;
            long v411;
            long v418;
            Object[] v419 = new Object[5];
            long v420;
            long v421;

        v8 = hm.db ^ 0xF603A3425F1;
        if (((int)(NativeSupport.raw(37810, v420))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v36.findStatic();
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v36;
            v64[1] = "\u00ef";
            v64[2] = v62;
            v420 = InternalUtil.invokeMethodHandle();
            v420 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v420);
            v420 = sub_46EF4360ED20(a1, 37810, v70);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v418 = v20.intValue();
        if (v418 == 0) {
            // goto LABEL_214;
        }
        // goto LABEL_19;
        v72 = env;
        if (NullPointerException.class == 0) {
            v73 = NativeSupport.raw(a1);
            // label LABEL_65:
            v33 = env;
            if (Pl.class == 0) {
                // goto LABEL_81;
            }
            if ((NativeSupport.raw(a1, v73, Pl.class)) == 0) {
                if ((v73 instanceof Pl) == 0) {
                    // goto LABEL_371;
                }
                // label LABEL_112:
                // goto LABEL_113;
            }
            if (((int)(NativeSupport.raw(37812, v420))) != 0) {
                // label LABEL_68:
                v77 = env;
                v78 = NativeSupport.raw(a1, 3, Object.class, 0);
                v78[0] = v73;
                v84 = Long.valueOf();
                v78[1] = v84;
                v85 = Long.valueOf();
                v78[2] = v85;
                v89 = InternalUtil.invokeSpread();
                if (v89 != 0) {
                    Throw();
                } else {
                    v269 = env;
                    if (NullPointerException.class == 0) {
                        v92 = NativeSupport.raw(a1);
                        // goto LABEL_110;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_88;
                // goto LABEL_109;
            }
            // label LABEL_88:
            v92 = NativeSupport.exceptionOccurred();
            // label LABEL_110:
            v122 = env;
            if (Pl.class == 0) {
                // goto LABEL_370;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                // goto LABEL_371;
            }
            // goto LABEL_112;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v94 = NativeSupport.raw(a1, 3, Class.class, 0);
            v77 = env;
            // label LABEL_109:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_110;
            NativeSupport.raw(a1, v94, 2, v97);
            if (methodType == 0) {
                // goto LABEL_88;
            }
            v101 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            // goto LABEL_88;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_88;
            }
            v103 = env;
            if (self.findStatic == 0) {
                v92 = NativeSupport.raw(a1);
                // goto LABEL_110;
            }
            v407 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v91.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            if (Pl.class == 0) {
                // goto LABEL_262;
            }
            v108 = env;
            v109 = NativeSupport.raw(a1, 3, Class.class, 0, v407, v101);
            v108 = env;
            NativeSupport.raw(a1, v109, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            v114 = env;
            if (Long.TYPE == 0) {
                v120 = NativeSupport.raw(a1);
                // goto LABEL_279;
            }
            v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v109[1] = v116;
            v109[2] = Long.TYPE;
            // label LABEL_108:
            // label LABEL_279:
            if ((v120 instanceof Pl) == 0) {
                // goto LABEL_302;
            }
            // label LABEL_113:
            if (((int)(NativeSupport.raw(37813, v420))) != 0) {
                // goto LABEL_114;
            }
            // label LABEL_130:
            v139 = NativeSupport.exceptionOccurred();
            // label LABEL_151:
            v122 = env;
            if (Pl.class == 0) {
                // goto LABEL_370;
            }
            if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
                // goto LABEL_371;
            }
            // label LABEL_153:
            // goto LABEL_154;
            v124 = env;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v141 = NativeSupport.raw(a1, 3, Class.class, 0);
            v124 = env;
            // label LABEL_150:
            v139 = NativeSupport.raw(a1);
            // goto LABEL_151;
            NativeSupport.raw(a1, v141, 2, v144);
            if (methodType == 0) {
                // goto LABEL_130;
            }
            v148 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            // goto LABEL_130;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_130;
            }
            v150 = env;
            if (self.findStatic == 0) {
                v139 = NativeSupport.raw(a1);
                // goto LABEL_151;
            }
            v409 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v138.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            v155 = env;
            v156 = NativeSupport.raw(a1, 3, Class.class, 0, v409, v148);
            v155 = env;
            NativeSupport.raw(a1, v156, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_149;
            }
            v161 = env;
            if (Long.TYPE == 0) {
                v167 = NativeSupport.raw(a1);
                // goto LABEL_290;
            }
            v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v156[1] = v163;
            v156[2] = Long.TYPE;
            // label LABEL_149:
            // label LABEL_290:
            if ((v167 instanceof Pl) == 0) {
                // goto LABEL_302;
            }
            // label LABEL_154:
            if (((int)(NativeSupport.raw(37818, v420))) != 0) {
                // label LABEL_155:
                v170 = env;
                if (Object.class == 0) {
                    // goto LABEL_354;
                }
                v171 = NativeSupport.raw(a1, 3, Object.class, 0);
                v171[0] = v167;
                if (Long.class == 0) {
                    // goto LABEL_171;
                }
                if (Long.class == 0) {
                    // goto LABEL_171;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_171;
                }
                v177 = Long.valueOf();
                v171[1] = v177;
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                v178 = Long.valueOf();
                v171[2] = v178;
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_171;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_171;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_171;
                }
                v182 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                if (v182 != 0) {
                    Throw();
                    // goto LABEL_171;
                }
                v273 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_171;
                // goto LABEL_414;
            }
            if (Object.class == 0) {
                // goto LABEL_171;
            }
            if (lookup == 0) {
                // goto LABEL_171;
            }
            v184 = Object.lookup();
            // goto LABEL_171;
            v170 = env;
            if (Class.class == 0) {
                // goto LABEL_354;
            }
            v187 = NativeSupport.raw(a1, 3, Class.class, 0);
            v170 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
            v170 = env;
            if (String.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v187, 1, String.class);
            v170 = env;
            if (MethodType.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v187, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_171;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            // goto LABEL_171;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_171;
            }
            v196 = env;
            if (self.findStatic == 0) {
                // goto LABEL_404;
            }
            v411 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v184.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            v201 = env;
            v202 = NativeSupport.raw(a1, 3, Class.class, 0, v411, v194);
            v201 = env;
            NativeSupport.raw(a1, v202, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_190:
                v213 = NativeSupport.exceptionOccurred();
                // goto LABEL_300;
            }
            v207 = env;
            if (Long.TYPE == 0) {
                v213 = NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v202[1] = v209;
            v202[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_190;
            }
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v201 = env;
            v294 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
            v294[0] = v184;
            v294[1] = "\u00ef";
            v294[2] = v212;
            v420 = InternalUtil.invokeMethodHandle();
            v420 = InternalUtil.spreadOf();
            v300 = NewGlobalRef(v420);
            v420 = sub_46EF4360ED20(a1, 37818, v300);
            // goto LABEL_155;
            // goto LABEL_190;
            v213 = NativeSupport.raw(a1);
            // label LABEL_300:
            if ((v213 instanceof Pl) != 0) {
                // label LABEL_358:
                if (((int)(NativeSupport.raw(37826, v420))) == 0) {
                    v371 = Object.lookup();
                    return false;
                    v373 = new Class[3];
                    v373[0] = MethodHandles.Lookup.class;
                    v373[1] = String.class;
                    v373[2] = MethodType.class;
                    v380 = MethodType.methodType();
                    return false;
                    v371.findStatic();
                    return false;
                    v385 = new Class[3];
                    v385[0] = Object.class;
                    v385[1] = Long.TYPE;
                    v385[2] = Long.TYPE;
                    v394 = MethodType.methodType();
                    v396 = new Object[3];
                    v396[0] = v371;
                    v396[1] = "\u00ef";
                    v396[2] = v394;
                    v420 = InternalUtil.invokeMethodHandle();
                    v420 = InternalUtil.spreadOf();
                    v263 = NewGlobalRef(v420);
                    // label LABEL_401:
                    v420 = sub_46EF4360ED20(a1, 37826, v263);
                }
                // label LABEL_359:
                v359 = new Object[3];
                v359[0] = v213;
                v364 = Long.valueOf();
                v359[1] = v364;
                v365 = Long.valueOf();
                v359[2] = v365;
                v369 = InternalUtil.invokeSpread();
                if (v369 == 0) {
                    return false;
                }
                v302 = env;
                // label LABEL_372:
                NativeSupport.raw(a1, v369);
                return false;
            }
            // label LABEL_302:
            v302 = env;
            // goto LABEL_372;
            // goto LABEL_262;
            v155 = env;
            v285 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
            v285[0] = v138;
            v285[1] = "\u00ef";
            v285[2] = v166;
            v420 = InternalUtil.invokeMethodHandle();
            v420 = InternalUtil.spreadOf();
            v291 = NewGlobalRef(v420);
            v420 = sub_46EF4360ED20(a1, 37813, v291);
            // label LABEL_114:
            v124 = env;
            v125 = NativeSupport.raw(a1, 3, Object.class, 0);
            v125[0] = v369;
            v131 = Long.valueOf();
            v125[1] = v131;
            v132 = Long.valueOf();
            v125[2] = v132;
            v136 = InternalUtil.invokeSpread();
            if (v136 != 0) {
                Throw();
            } else {
                v271 = env;
                if (NullPointerException.class == 0) {
                    v139 = NativeSupport.raw(a1);
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_130;
            // goto LABEL_150;
            // goto LABEL_149;
            v167 = NativeSupport.raw(a1);
            // goto LABEL_290;
            // label LABEL_262:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
            v108 = env;
            v275 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
            v275[0] = v91;
            v275[1] = "\u00ef";
            v275[2] = v119;
            v420 = InternalUtil.invokeMethodHandle();
            v420 = InternalUtil.spreadOf();
            v281 = NewGlobalRef(v420);
            v420 = sub_46EF4360ED20(a1, 37812, v281);
            // goto LABEL_68;
            // goto LABEL_108;
            v120 = NativeSupport.raw(a1);
            // goto LABEL_279;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        if (v136.p == 0) {
            // label LABEL_213:
            // label LABEL_214:
            // goto LABEL_215;
            v228 = env;
            if (NullPointerException.class == 0) {
                v229 = NativeSupport.raw(a1);
                // label LABEL_222:
                v122 = env;
                if ((NativeSupport.raw(a1, v229, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(37829, v420))) != 0) {
                        // goto LABEL_359;
                    }
                    v232 = Object.lookup();
                    return false;
                    v234 = new Class[3];
                    v234[0] = MethodHandles.Lookup.class;
                    v234[1] = String.class;
                    v234[2] = MethodType.class;
                    v241 = MethodType.methodType();
                    return false;
                    v232.findStatic();
                    return false;
                    v246 = new Class[3];
                    v246[0] = Object.class;
                    v246[1] = Long.TYPE;
                    v246[2] = Long.TYPE;
                    v255 = MethodType.methodType();
                    v257 = new Object[3];
                    v257[0] = v232;
                    v257[1] = "\u00ef";
                    v257[2] = v255;
                    v420 = InternalUtil.invokeMethodHandle();
                    v420 = InternalUtil.spreadOf();
                    v263 = NewGlobalRef(v420);
                    // goto LABEL_401;
                }
                // label LABEL_371:
                v302 = env;
                // goto LABEL_372;
                // label LABEL_370:
                NativeSupport.raw(a1);
                // goto LABEL_371;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_215:
            return false;
            v229 = NativeSupport.exceptionOccurred();
            // goto LABEL_222;
        }
        if (Object.class == 0) {
            // goto LABEL_30;
        }
        // goto LABEL_30;
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        v28 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_30;
        }
        v29 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] hm.db ^ 0x1C3D455F2438[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_30;
        }
        if (hm.class == 0) {
            // goto LABEL_30;
        }
        if (self.K == 0) {
            // goto LABEL_30;
        }
        if (self == 0) {
            // label LABEL_255:
            v267 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_30;
            v30 = NativeSupport.raw(a1);
            // label LABEL_31:
            v33 = env;
            if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
                if ((v30 instanceof Pl) == 0) {
                    // goto LABEL_371;
                }
                // label LABEL_357:
                // goto LABEL_358;
            }
            // goto LABEL_153;
            // label LABEL_81:
            NativeSupport.raw(a1);
            // label LABEL_82:
            // goto LABEL_371;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_30;
        }
        if (Object.class == 0) {
            // goto LABEL_30;
        }
        // goto LABEL_30;
        v216 = self.K(hm.db ^ 0x1C3D455F2438);
        if (Integer.class == 0) {
            // goto LABEL_30;
        }
        if (Integer.class == 0) {
            // goto LABEL_30;
        }
        v28 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_30:
            v30 = NativeSupport.exceptionOccurred();
            // goto LABEL_31;
        }
        v220 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
        // [invalid target] if ((self.K(hm.db ^ 0x1C3D455F2438)) == 0) {
            // goto LABEL_255;
        }
        // [invalid target] self.K(hm.db ^ 0x1C3D455F2438)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_30;
        }
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        v28 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_30;
        }
        v224 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] self.K(hm.db ^ 0x1C3D455F2438)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_30;
        }
        if (hm.class == 0) {
            // goto LABEL_30;
        }
        if (self.H == 0) {
            // goto LABEL_30;
        }
        if (v30 != 0) {
            v418 = v30.H(self.K(hm.db ^ 0x1C3D455F2438));
            if (((int)v418) != 0) {
                // goto LABEL_213;
            }
            if (self == 0) {
                v273 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
            }
            if (hm.class == 0) {
                // goto LABEL_171;
            }
            if (self.p == 0) {
                // goto LABEL_171;
            }
            self.p = 0;
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (self == 0) {
                v273 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
            }
            if (self.f2 == 0) {
                // goto LABEL_171;
            }
            self.f2 = 0;
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (self == 0) {
                v273 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
            }
            if (self.S == 0) {
                // goto LABEL_171;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (((int)(NativeSupport.raw(37823, v420))) != 0) {
                // label LABEL_343:
                v170 = env;
                v344 = NativeSupport.raw(a1, 3, Object.class, 0);
                v344[0] = self.S;
                v350 = Long.valueOf();
                v344[1] = v350;
                v351 = Long.valueOf();
                v344[2] = v351;
                InternalUtil.invokeSpread();
                v356 = env;
                if (NativeSupport.hasException()) {
                    v185 = NativeSupport.raw(a1);
                    // goto LABEL_355;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    // goto LABEL_213;
                }
                // label LABEL_171:
                v185 = NativeSupport.exceptionOccurred();
                // label LABEL_355:
                v122 = env;
                if (Pl.class == 0) {
                    // goto LABEL_370;
                }
                if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                    // goto LABEL_371;
                }
                // goto LABEL_357;
                // label LABEL_354:
                v185 = NativeSupport.raw(a1);
                // goto LABEL_355;
            }
            if (Object.class == 0) {
                // goto LABEL_171;
            }
            if (lookup == 0) {
                // goto LABEL_171;
            }
            v309 = Object.lookup();
            // goto LABEL_171;
            v170 = env;
            if (Class.class == 0) {
                // goto LABEL_354;
            }
            v311 = NativeSupport.raw(a1, 3, Class.class, 0);
            v170 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v311, 0, MethodHandles.Lookup.class);
            v170 = env;
            if (String.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v311, 1, String.class);
            v170 = env;
            if (MethodType.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v311, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_171;
            }
            v317 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            // goto LABEL_171;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_171;
            }
            v196 = env;
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v421 = v309.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (Void.class == 0) {
                // goto LABEL_171;
            }
            v273 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v170 = env;
            if (Class.class == 0) {
                // goto LABEL_354;
            }
            v325 = NativeSupport.raw(a1, 3, Class.class, 0);
            v170 = env;
            if (Object.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v325, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_171;
            }
            v273 = env;
            v331 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v325[1] = v331;
            v325[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_171;
            }
            v334 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            v170 = env;
            if (Object.class == 0) {
                // goto LABEL_354;
            }
            v336 = NativeSupport.raw(a1, 3, Object.class, 0, v325, v317);
            v336[0] = v309;
            v336[1] = "\u00ed";
            v336[2] = v334;
            if (InternalUtil.class == 0) {
                // goto LABEL_171;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_171;
            }
            v420 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_171;
            }
            v420 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            v342 = NewGlobalRef(v420);
            v420 = sub_46EF4360ED20(a1, 37823, v342);
            // goto LABEL_343;
            // label LABEL_414:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_355;
            // label LABEL_404:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_355;
            // goto LABEL_30;
        }
        // goto LABEL_255;
        v30 = NativeSupport.raw(a1);
        // goto LABEL_31;
        v73 = NativeSupport.exceptionOccurred();
        // goto LABEL_65;
    }

    // native EA: 0x46ef3a4f26d0  ((La/F_;)Z)
    // lift confidence: low
    protected boolean o(F_ arg0) {
            long v9;
            long v11;
            long v17;
            long v18;
            long v22;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v44;
            long v45;
            long v51;
            long v52;
            long v53;
            long v55;
            long v57;
            long v64;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v93;
            long v95;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v112;
            long v114;
            byte v117;
            long v119;
            long v121;
            long v127;
            long v131;
            long v136;
            long v138;
            long v144;
            long v148;
            long v150;
            long v156;
            long v158;
            long v161;
            long v165;
            long v167;
            long v172;
            long v173;
            long v178;
            long v180;
            long v183;
            long v184;
            long v185;
            long v187;
            long v190;
            long v195;
            long v196;
            long v200;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v235;
            long v239;
            long v240;
            long v244;
            long v245;
            long v251;
            long v252;
            long v256;
            long v258;
            long v259;
            long v261;
            long v267;
            long v272;
            long v275;
            long v279;
            long v281;
            long v286;
            long v287;
            long v292;
            long v294;
            long v297;
            long v298;
            long v301;
            long v303;
            long v310;
            long v315;
            long v324;
            long v326;
            long v333;
            long v335;
            long v336;
            long v339;
            long v342;
            long v346;
            long v349;
            long v353;
            long v355;
            long v358;
            long v360;
            long v366;
            long v372;
            long v378;
            long v379;
            long v382;
            long v387;
            long v388;
            long v392;
            long v393;
            long v396;
            long v398;
            long v405;
            long v410;
            long v419;
            long v421;
            long v427;
            long v429;
            long v431;
            long v437;
            long v441;
            long v444;
            long v447;
            long v451;
            long v452;
            long v455;
            long v457;

        v9 = hm.db ^ 0x16F2DD7A2D34;
        if (((int)(NativeSupport.raw(37814, v455))) == 0) {
            v55 = Object.lookup();
            return false;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "\u00ef";
            v83[2] = v81;
            v455 = InternalUtil.invokeMethodHandle();
            v455 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v455);
            v455 = sub_46EF4360ED20(a1, 37814, v89);
        }
        v11 = new Object[2];
        v17 = Long.valueOf();
        v11[0] = v17;
        v18 = Long.valueOf();
        v11[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v451 = v22.intValue();
        v452 = v451;
        if (v451 == 0) {
            // label LABEL_352:
            if (self != 0) {
                v451 = super.o(arg0);
                return false;
            } else {
                v378 = env;
                if (NullPointerException.class == 0) {
                    v379 = NativeSupport.raw(a1);
                    // label LABEL_361:
                    v114 = env;
                    if ((NativeSupport.raw(a1, v379, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(37837, v455))) == 0) {
                            v396 = Object.lookup();
                            return false;
                            v398 = new Class[3];
                            v398[0] = MethodHandles.Lookup.class;
                            v398[1] = String.class;
                            v398[2] = MethodType.class;
                            v405 = MethodType.methodType();
                            return false;
                            v396.findStatic();
                            return false;
                            v410 = new Class[3];
                            v410[0] = Object.class;
                            v410[1] = Long.TYPE;
                            v410[2] = Long.TYPE;
                            v419 = MethodType.methodType();
                            v421 = new Object[3];
                            v421[0] = v396;
                            v421[1] = "\u00ef";
                            v421[2] = v419;
                            v455 = InternalUtil.invokeMethodHandle();
                            v455 = InternalUtil.spreadOf();
                            v427 = NewGlobalRef(v455);
                            v455 = sub_46EF4360ED20(a1, 37837, v427);
                        }
                        v382 = new Object[3];
                        v382[0] = v379;
                        v387 = Long.valueOf();
                        v382[1] = v387;
                        v388 = Long.valueOf();
                        v382[2] = v388;
                        v392 = InternalUtil.invokeSpread();
                        if (v392 != 0) {
                            // goto LABEL_407;
                        }
                        // goto LABEL_409;
                    }
                    // label LABEL_375:
                    v393 = env;
                    // label LABEL_376:
                    NativeSupport.raw(a1, v379);
                    return false;
                    // label LABEL_374:
                    NativeSupport.raw(a1);
                    // goto LABEL_375;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v379 = NativeSupport.exceptionOccurred();
            // goto LABEL_361;
        }
        if (self == 0) {
            v91 = env;
            if (NullPointerException.class == 0) {
                v93 = NativeSupport.raw(a1);
                v95 = env;
                if (Pl.class == 0) {
                    // goto LABEL_338;
                }
                if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                    v117 = v93 instanceof Pl;
                    // label LABEL_165:
                    if (v117 == 0) {
                        // goto LABEL_375;
                    }
                    // goto LABEL_166;
                }
                // goto LABEL_84;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
        }
        if (hm.class == 0) {
            // goto LABEL_81;
        }
        if (self.S == 0) {
            // goto LABEL_81;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(37815, v455))) != 0) {
            // label LABEL_23:
            v27 = env;
            v28 = NativeSupport.raw(a1, 3, Object.class, 0);
            v28[0] = v392.S;
            v34 = Long.valueOf();
            v28[1] = v34;
            v35 = Long.valueOf();
            v28[2] = v35;
            v39 = InternalUtil.invokeSpread();
            v451 = (int)(v39.booleanValue());
            if (((int)v451) == 0) {
                return false;
            }
            v452 = v451;
            if (hm.class == 0) {
                // goto LABEL_215;
            }
            if (self.V == 0) {
                // goto LABEL_215;
            }
            if (self != 0) {
                v451 = self.V();
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                // label LABEL_42:
                if (self.S == 0) {
                    // goto LABEL_215;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                if (((int)(NativeSupport.raw(37824, v455))) != 0) {
                    // goto LABEL_45;
                }
                if (Object.class == 0) {
                    // goto LABEL_215;
                }
                if (lookup == 0) {
                    // goto LABEL_215;
                }
                v333 = Object.lookup();
                // goto LABEL_215;
                v335 = env;
                if (Class.class == 0) {
                    // goto LABEL_340;
                }
                v336 = NativeSupport.raw(a1, 3, Class.class, 0);
                v335 = env;
                // label LABEL_340:
                v240 = NativeSupport.raw(a1);
                // goto LABEL_216;
                NativeSupport.raw(a1, v9, 2, v339);
                v342 = Object.methodType();
                v346 = env;
                if (self.findStatic == 0) {
                    v240 = NativeSupport.raw(a1);
                    // label LABEL_216:
                    v95 = env;
                    if ((NativeSupport.raw(a1, v240, Pl.class)) == 0) {
                        if ((v240 instanceof Pl) == 0) {
                            // goto LABEL_375;
                        }
                        // goto LABEL_275;
                    }
                    // label LABEL_218:
                    if (((int)(NativeSupport.raw(37830, v455))) != 0) {
                        // goto LABEL_219;
                    }
                    // label LABEL_237:
                    v259 = NativeSupport.exceptionOccurred();
                    // label LABEL_273:
                    v114 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_374;
                    }
                    if ((NativeSupport.raw(a1, v259, Pl.class)) == 0) {
                        // goto LABEL_375;
                    }
                    // goto LABEL_275;
                    v244 = env;
                    if (Class.class == 0) {
                        // goto LABEL_272;
                    }
                    v272 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v244 = env;
                    // label LABEL_272:
                    v259 = NativeSupport.raw(a1);
                    // goto LABEL_273;
                    NativeSupport.raw(a1, v272, 2, v275);
                    if (methodType == 0) {
                        // goto LABEL_237;
                    }
                    v279 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_237;
                    }
                    // goto LABEL_237;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_237;
                    }
                    v281 = env;
                    if (self.findStatic == 0) {
                        v259 = NativeSupport.raw(a1);
                        // goto LABEL_273;
                    }
                    v444 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                    v258.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_237;
                    }
                    v286 = env;
                    v287 = NativeSupport.raw(a1, 3, Class.class, 0, v444, v279);
                    v286 = env;
                    NativeSupport.raw(a1, v287, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_270:
                        v298 = NativeSupport.exceptionOccurred();
                        // goto LABEL_424;
                    }
                    v292 = env;
                    if (Long.TYPE == 0) {
                        v298 = NativeSupport.raw(a1);
                        // goto LABEL_424;
                    }
                    v294 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v287[1] = v294;
                    v287[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_270;
                    }
                    v297 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_270;
                    }
                    v286 = env;
                    v431 = NativeSupport.raw(a1, 3, Object.class, 0, v287);
                    v431[0] = v258;
                    v431[1] = "\u00ef";
                    v431[2] = v297;
                    v455 = InternalUtil.invokeMethodHandle();
                    v455 = InternalUtil.spreadOf();
                    v437 = NewGlobalRef(v455);
                    v455 = sub_46EF4360ED20(a1, 37830, v437);
                    // label LABEL_219:
                    v244 = env;
                    v245 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v245[0] = v240;
                    v251 = Long.valueOf();
                    v245[1] = v251;
                    v252 = Long.valueOf();
                    v245[2] = v252;
                    v256 = InternalUtil.invokeSpread();
                    if (v256 != 0) {
                        Throw();
                    } else {
                        v429 = env;
                        if (NullPointerException.class == 0) {
                            v259 = NativeSupport.raw(a1);
                            // goto LABEL_273;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_237;
                    // goto LABEL_272;
                    // goto LABEL_270;
                    v298 = NativeSupport.raw(a1);
                    // label LABEL_424:
                    if ((v298 instanceof Pl) != 0) {
                        // goto LABEL_276;
                    }
                    // label LABEL_426:
                    v393 = env;
                    // goto LABEL_376;
                    // goto LABEL_271;
                    // label LABEL_338:
                    NativeSupport.raw(a1);
                    // goto LABEL_339;
                }
                v447 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v457 = v333.findStatic();
                v335 = env;
                v349 = NativeSupport.raw(a1, 3, Class.class, 0, v447, v342);
                v335 = env;
                NativeSupport.raw(a1, v349, 0, Object.class);
                v353 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_429:
                    v53 = NativeSupport.raw(a1);
                    // label LABEL_334:
                    v95 = env;
                    if ((NativeSupport.raw(a1, v53, Pl.class)) == 0) {
                        if ((v53 instanceof Pl) == 0) {
                            // goto LABEL_375;
                        }
                        // label LABEL_275:
                        // label LABEL_276:
                        if (((int)(NativeSupport.raw(37834, v455))) != 0) {
                            // label LABEL_168:
                            v190 = new Object[3];
                            v190[0] = v53;
                            v195 = Long.valueOf();
                            v190[1] = v195;
                            v196 = Long.valueOf();
                            v190[2] = v196;
                            v200 = InternalUtil.invokeSpread();
                            if (v200 != 0) {
                                // label LABEL_407:
                                v393 = env;
                                // goto LABEL_376;
                            }
                            // label LABEL_409:
                            return false;
                        }
                        v301 = Object.lookup();
                        return false;
                        v303 = new Class[3];
                        v303[0] = MethodHandles.Lookup.class;
                        v303[1] = String.class;
                        v303[2] = MethodType.class;
                        v310 = MethodType.methodType();
                        return false;
                        v301.findStatic();
                        return false;
                        v315 = new Class[3];
                        v315[0] = Object.class;
                        v315[1] = Long.TYPE;
                        v315[2] = Long.TYPE;
                        v324 = MethodType.methodType();
                        v326 = new Object[3];
                        v326[0] = v301;
                        v326[1] = "\u00ef";
                        v326[2] = v324;
                        v455 = InternalUtil.invokeMethodHandle();
                        v455 = InternalUtil.spreadOf();
                        v235 = NewGlobalRef(v455);
                        // label LABEL_208:
                        v455 = sub_46EF4360ED20(a1, 37834, v235);
                        // goto LABEL_168;
                    }
                    // goto LABEL_218;
                    // goto LABEL_338;
                }
                v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v349[1] = v355;
                v349[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_51;
                }
                v358 = MethodType.class.method();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                v44 = env;
                if (Object.class == 0) {
                    // label LABEL_333:
                    v53 = NativeSupport.raw(a1);
                    // goto LABEL_334;
                }
                v360 = NativeSupport.raw(a1, 3, Object.class, 0, v349);
                v360[0] = v333;
                v360[1] = "\u00ed";
                v360[2] = v358;
                if (InternalUtil.class == 0) {
                    // goto LABEL_51;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_51;
                }
                v455 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_51;
                }
                v455 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                v366 = NewGlobalRef(v455);
                v455 = sub_46EF4360ED20(a1, 37824, v366);
                // label LABEL_45:
                v44 = env;
                v45 = NativeSupport.raw(a1, 3, Object.class, 0);
                v45[0] = 0xF54FC854FAD1036D;
                if (Long.class == 0) {
                    // goto LABEL_51;
                }
                if (Long.class == 0) {
                    // goto LABEL_51;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_51;
                }
                v51 = Long.valueOf();
                v45[1] = v51;
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                v52 = Long.valueOf();
                v45[2] = v52;
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_51;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_51;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_51;
                }
                v372 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (List.class == 0) {
                    // goto LABEL_51;
                }
                if (self.contains == 0) {
                    // goto LABEL_51;
                }
                if (v200 != 0) {
                    v451 = v200.contains(v372);
                    if (((int)v451) == 0) {
                        return false;
                    }
                    // goto LABEL_352;
                    // goto LABEL_51;
                }
                v353 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_51:
                v53 = NativeSupport.exceptionOccurred();
                // goto LABEL_334;
                // goto LABEL_429;
                // goto LABEL_333;
                // goto LABEL_215;
                // goto LABEL_340;
                // label LABEL_215:
                v240 = NativeSupport.exceptionOccurred();
                // goto LABEL_216;
                v239 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                // goto LABEL_42;
            } else {
                v239 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_215;
            }
            v240 = NativeSupport.raw(a1);
            // goto LABEL_216;
            // goto LABEL_81;
            // goto LABEL_158;
        }
        // label LABEL_81:
        v92 = NativeSupport.exceptionOccurred();
        // goto LABEL_82;
        v27 = env;
        v121 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
        v27 = env;
        NativeSupport.raw(a1, v121, 1, String.class);
        v27 = env;
        NativeSupport.raw(a1, v121, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_81;
        }
        v127 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (hm.class == 0) {
            // goto LABEL_81;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_81;
        }
        v131 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v119.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (Boolean.class == 0) {
                // goto LABEL_81;
            }
            v136 = env;
            v457 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_158;
            }
            v138 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, v138, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            v136 = env;
            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v138[1] = v144;
            v138[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v148 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v27 = env;
            v150 = NativeSupport.raw(a1, 3, Object.class, 0, v138, v127);
            v150[0] = v119;
            v150[1] = "\u00ed";
            v150[2] = v148;
            v455 = InternalUtil.invokeMethodHandle();
            v455 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v455);
            v455 = sub_46EF4360ED20(a1, 37815, v156);
            // goto LABEL_23;
            // goto LABEL_81;
            // goto LABEL_158;
            v92 = NativeSupport.raw(a1);
        } else {
            v92 = NativeSupport.raw(a1);
        }
        // label LABEL_82:
        v95 = env;
        if (Pl.class == 0) {
            // goto LABEL_338;
        }
        if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
            if ((v92 instanceof Pl) == 0) {
                // goto LABEL_375;
            }
            // label LABEL_166:
            // goto LABEL_167;
        }
        // label LABEL_84:
        if (((int)(NativeSupport.raw(37817, v455))) != 0) {
            // goto LABEL_85;
        }
        if (Object.class == 0) {
            // goto LABEL_162;
        }
        if (lookup == 0) {
            // goto LABEL_162;
        }
        v112 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        // goto LABEL_162;
        v98 = env;
        if (Class.class == 0) {
            // goto LABEL_157;
        }
        v158 = NativeSupport.raw(a1, 3, Class.class, 0);
        v98 = env;
        // label LABEL_157:
        v185 = NativeSupport.raw(a1);
        // label LABEL_163:
        v114 = env;
        if (Pl.class == 0) {
            // goto LABEL_374;
        }
        v117 = NativeSupport.raw(a1, v185, Pl.class);
        // goto LABEL_165;
        NativeSupport.raw(a1, v158, 2, v161);
        if (methodType == 0) {
            // goto LABEL_162;
        }
        v165 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        // label LABEL_162:
        v185 = NativeSupport.exceptionOccurred();
        // goto LABEL_163;
        v167 = env;
        if (self.findStatic == 0) {
            v185 = NativeSupport.raw(a1);
            // goto LABEL_163;
        }
        v441 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
        v112.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_103:
            v93 = NativeSupport.exceptionOccurred();
            v114 = env;
            if (Pl.class == 0) {
                // goto LABEL_374;
            }
            if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                // goto LABEL_375;
            }
            // goto LABEL_166;
        }
        if (Pl.class == 0) {
            // label LABEL_271:
            v93 = NativeSupport.exceptionOccurred();
            // label LABEL_339:
            // goto LABEL_375;
        }
        v172 = env;
        v173 = NativeSupport.raw(a1, 3, Class.class, 0, v441, v165);
        v172 = env;
        NativeSupport.raw(a1, v173, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_156;
        }
        v178 = env;
        if (Long.TYPE == 0) {
            v184 = NativeSupport.raw(a1);
            // goto LABEL_246;
        }
        v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v173[1] = v180;
        v173[2] = Long.TYPE;
        // label LABEL_156:
        // label LABEL_246:
        if ((v184 instanceof Pl) == 0) {
            // goto LABEL_426;
        }
        // label LABEL_167:
        if (((int)(NativeSupport.raw(37821, v455))) != 0) {
            // goto LABEL_168;
        }
        v204 = Object.lookup();
        return false;
        v206 = new Class[3];
        v206[0] = MethodHandles.Lookup.class;
        v206[1] = String.class;
        v206[2] = MethodType.class;
        v213 = MethodType.methodType();
        v204.findStatic();
        v218 = new Class[3];
        v218[0] = Object.class;
        v218[1] = Long.TYPE;
        v218[2] = Long.TYPE;
        v227 = MethodType.methodType();
        v229 = new Object[3];
        v229[0] = v204;
        v229[1] = "\u00ef";
        v229[2] = v227;
        v455 = InternalUtil.invokeMethodHandle();
        v455 = InternalUtil.spreadOf();
        v235 = NewGlobalRef(v455);
        // goto LABEL_208;
        v172 = env;
        v261 = NativeSupport.raw(a1, 3, Object.class, 0, v173);
        v261[0] = v112;
        v261[1] = "\u00ef";
        v261[2] = v183;
        v455 = InternalUtil.invokeMethodHandle();
        v455 = InternalUtil.spreadOf();
        v267 = NewGlobalRef(v455);
        v455 = sub_46EF4360ED20(a1, 37817, v267);
        // label LABEL_85:
        v98 = env;
        v99 = NativeSupport.raw(a1, 3, Object.class, 0);
        v99[0] = v184;
        v105 = Long.valueOf();
        v99[1] = v105;
        v106 = Long.valueOf();
        v99[2] = v106;
        v110 = InternalUtil.invokeSpread();
        if (v110 != 0) {
            Throw();
        } else {
            v187 = env;
            if (NullPointerException.class == 0) {
                v185 = NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_162;
        // goto LABEL_157;
        // goto LABEL_156;
        v184 = NativeSupport.raw(a1);
        // goto LABEL_246;
        // label LABEL_158:
        v92 = NativeSupport.raw(a1);
        // goto LABEL_82;
    }

    // native EA: 0x46ef3a4f76f0  ((La/F_;)La/mK;)
    // lift confidence: low
    protected mK Z(F_ arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            int v28;
            long v38;
            long v40;
            long v47;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v77;
            long v82;
            long v83;

        if (hm.class == 0) {
            // goto LABEL_4;
        }
        if (hm.db == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = hm.db ^ 0x1A010E79F40D;
        if (((int)(NativeSupport.raw(37833, v82))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v38 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v40 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v40[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v40[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v40[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v47 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v38.findStatic();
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
            v55 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "\u00ef";
            v66[2] = v64;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v82 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v82 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v72 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(a1, 37833, v72);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v83 = v21.intValue();
        if (self == 0) {
            // goto LABEL_76;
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
        if ((self.V()) == 0) {
            // label LABEL_76:
            // label LABEL_77:
            // goto LABEL_4;
        }
        v25 = self.V().iterator();
        v83 = self.V().iterator();
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v83 == 0) {
                // goto LABEL_76;
            }
            v83 = (int)(v83.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v83) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v25 == 0) {
                // goto LABEL_76;
            }
            v83 = v25.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (wX.class == 0) {
                // goto LABEL_4;
            }
            if ((v83 instanceof wX) == 0) {
                // goto LABEL_77;
            }
            if (hm.class == 0) {
                // goto LABEL_4;
            }
            if (self.U == 0) {
                // goto LABEL_4;
            }
            if (self == 0) {
                // goto LABEL_76;
            }
            v83 = self.U(v83, arg0);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if ((v83 == 0) || (v83 != 0)) {
                if (0 == 0) {
                    return null;
                }
                v77 = env;
                // goto LABEL_84;
            }
            v83 = v83;
            if (0 >= 0xFF) {
            } else {
                ++v28;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (0 == 0) {
            return null;
        }
        v77 = env;
        // label LABEL_84:
        NativeSupport.raw(a1, 0);
        return null;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3a4f8530  (()Ljava/util/List;)
    // lift confidence: low
    protected List V() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v25;
            long v27;
            long v34;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v60;
            long v62;
            long v63;
            long v65;
            long v67;
            long v69;
            long v70;
            long v76;
            long v77;
            long v81;
            long v83;
            long v84;
            long v87;
            long v88;
            long v94;
            long v95;
            long v99;
            long v101;
            long v102;
            long v106;
            long v109;
            long v110;
            long v113;
            long v117;
            long v119;
            long v125;
            long v126;
            long v131;
            long v133;
            long v136;
            long v137;
            long v139;
            long v142;
            long v146;
            long v148;
            long v154;
            long v155;
            long v160;
            long v162;
            long v165;
            long v166;
            long v169;
            long v170;
            long v176;
            long v177;
            long v181;
            long v183;
            long v184;
            byte v186;
            long v188;
            long v190;
            long v193;
            long v197;
            long v199;
            long v205;
            long v206;
            long v211;
            long v213;
            long v216;
            long v217;
            long v218;
            long v222;
            long v223;
            long v229;
            long v230;
            long v234;
            long v237;
            long v239;
            long v242;
            long v244;
            long v245;
            long v249;
            long v251;
            long v255;
            long v257;
            long v259;
            long v260;
            long v267;
            long v269;
            long v275;
            long v277;
            long v283;
            long v287;
            long v289;
            long v295;
            long v297;
            long v300;
            long v305;
            long v306;
            long v310;
            long v311;
            long v314;
            long v316;
            long v323;
            long v328;
            long v337;
            long v339;
            long v345;
            long v347;
            long v353;
            long v357;
            long v363;
            long v367;
            long v373;
            long v380;
            long v383;
            long v390;
            long v391;
            int v395;
            long v396;
            long v397;
            long v402;
            long v404;
            long v405;
            long v408;
            long v412;
            long v414;
            long v420;
            long v421;
            long v426;
            long v428;
            long v431;
            long v433;
            long v439;
            long v443;
            long v445;
            long v447;
            long v448;
            long v451;
            long v455;
            long v457;
            long v458;
            long v461;
            long v465;
            long v467;
            long v473;
            long v474;
            long v479;
            long v481;
            long v484;
            long v486;
            long v492;
            long v493;
            long v495;
            long v501;
            long v502;
            long v506;
            byte v509;
            long v510;
            byte v513;
            long v519;
            long v520;
            long v525;
            long v526;
            long v530;
            long v534;
            long v536;
            long v537;
            long v540;
            long v544;
            long v546;
            byte v550;
            long v551;
            long v553;
            long v554;
            long v560;
            long v561;
            long v565;
            long v567;
            long v568;
            long v570;
            long v573;
            long v577;
            long v578;
            long v583;
            long v585;
            long v588;
            long v590;
            long v596;
            long v599;
            long v604;
            long v610;
            long v612;
            long v619;
            long v624;
            long v633;
            long v635;
            long v641;
            long v643;
            long v645;
            long v651;
            long v652;
            long v656;
            long v658;
            long v661;
            long v663;
            long v670;
            long v675;
            long v684;
            long v686;
            long v692;
            long v694;
            long v699;
            long v701;
            long v702;
            long v707;
            long v708;
            long v711;
            long v716;
            long v718;
            long v720;
            long v726;
            long v728;
            long v734;
            long v741;
            long v744;
            long v746;
            long v752;
            long v754;
            long v760;
            long v761;
            long v765;
            long v774;
            long v779;
            long v782;
            long v785;
            long v786;
            long v790;
            long v792;
            long v799;
            long v804;
            long v813;
            long v815;
            long v821;
            long v826;
            long v827;
            long v831;
            long v835;
            long v837;
            long v839;
            long v843;
            long v845;
            long v847;
            long v856;
            Object[] v857 = new Object[5];
            long v858;
            long v859;
            long v861;
            long v862;
            long v865;

        v8 = hm.db ^ 0x1FCDE0302673;
        if (((int)(NativeSupport.raw(37841, v859))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v25;
            v53[1] = "\u00ef";
            v53[2] = v51;
            v859 = InternalUtil.invokeMethodHandle();
            v859 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v859);
            v859 = sub_46EF4360ED20(a1, 37841, v59);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v856 = v20.intValue();
        if (self == 0) {
            v62 = env;
            if (NullPointerException.class == 0) {
                v60 = NativeSupport.raw(a1);
                // goto LABEL_57;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_53:
                v63 = NativeSupport.exceptionOccurred();
                v65 = env;
                if ((NativeSupport.raw(a1, v63, Pl.class)) != 0) {
                    // goto LABEL_59;
                }
                // goto LABEL_891;
                // goto LABEL_890;
            }
        }
        v60 = NativeSupport.exceptionOccurred();
        // label LABEL_57:
        v67 = env;
        if (Pl.class == 0) {
            // goto LABEL_901;
        }
        if ((NativeSupport.raw(a1, v60, Pl.class)) == 0) {
            // goto LABEL_902;
        }
        // goto LABEL_59;
        v856 = NativeSupport.getField(self, v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_53;
        }
        if (v856 != 0) {
            return null;
        }
        if (List.class == 0) {
            // goto LABEL_225;
        }
        if (self.clear == 0) {
            // goto LABEL_225;
        }
        if (v856 == 0) {
            v188 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_225:
            v237 = NativeSupport.exceptionOccurred();
            // goto LABEL_226;
            // goto LABEL_233;
        }
        v856.clear();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        // goto LABEL_197;
        v188 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_233:
            v237 = NativeSupport.raw(a1);
            // label LABEL_226:
            v239 = env;
            if ((NativeSupport.raw(a1, v237, Pl.class)) == 0) {
                if ((v237 instanceof Pl) == 0) {
                    // goto LABEL_902;
                }
                // goto LABEL_79;
            }
            // label LABEL_59:
            if (((int)(NativeSupport.raw(37843, v859))) != 0) {
                // goto LABEL_60;
            }
            if (Object.class == 0) {
                // goto LABEL_76;
            }
            if (lookup == 0) {
                // goto LABEL_76;
            }
            v83 = Object.lookup();
            // goto LABEL_76;
            v109 = env;
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v110 = NativeSupport.raw(a1, 3, Class.class, 0);
            v109 = env;
            // label LABEL_128:
            v84 = NativeSupport.raw(a1);
            // goto LABEL_77;
            NativeSupport.raw(a1, v110, 2, v113);
            if (methodType == 0) {
                // goto LABEL_76;
            }
            v117 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            // goto LABEL_76;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_76;
            }
            v119 = env;
            if (self.findStatic == 0) {
                v84 = NativeSupport.raw(a1);
                // goto LABEL_77;
            }
            v835 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v83.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_76:
                v84 = NativeSupport.exceptionOccurred();
                // label LABEL_77:
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_901;
                }
                if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                    // goto LABEL_902;
                }
                // goto LABEL_79;
            }
            if (Pl.class == 0) {
                // goto LABEL_609;
            }
            v125 = env;
            v126 = NativeSupport.raw(a1, 3, Class.class, 0, v835, v117);
            v125 = env;
            NativeSupport.raw(a1, v126, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            v131 = env;
            if (Long.TYPE == 0) {
                v137 = NativeSupport.raw(a1);
                // goto LABEL_346;
            }
            v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v126[1] = v133;
            v126[2] = Long.TYPE;
            // label LABEL_127:
            // label LABEL_346:
            if ((v137 instanceof Pl) == 0) {
                // goto LABEL_674;
            }
            // label LABEL_80:
            if (((int)(NativeSupport.raw(37847, v859))) != 0) {
                // goto LABEL_81;
            }
            // label LABEL_97:
            v102 = NativeSupport.exceptionOccurred();
            // label LABEL_149:
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_901;
            }
            if ((NativeSupport.raw(a1, v102, Pl.class)) == 0) {
                // goto LABEL_902;
            }
            // goto LABEL_151;
            v87 = env;
            if (Class.class == 0) {
                // goto LABEL_148;
            }
            v139 = NativeSupport.raw(a1, 3, Class.class, 0);
            v87 = env;
            // label LABEL_148:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_149;
            NativeSupport.raw(a1, v139, 2, v142);
            if (methodType == 0) {
                // goto LABEL_97;
            }
            v146 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            // goto LABEL_97;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_97;
            }
            v148 = env;
            if (self.findStatic == 0) {
                v102 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            v837 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v101.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v154 = env;
            v155 = NativeSupport.raw(a1, 3, Class.class, 0, v837, v146);
            v154 = env;
            NativeSupport.raw(a1, v155, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            v160 = env;
            if (Long.TYPE == 0) {
                v166 = NativeSupport.raw(a1);
                // goto LABEL_358;
            }
            v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v155[1] = v162;
            v155[2] = Long.TYPE;
            // label LABEL_147:
            // label LABEL_358:
            if ((v166 instanceof Pl) == 0) {
                // goto LABEL_674;
            }
            // label LABEL_152:
            if (((int)(NativeSupport.raw(37857, v859))) != 0) {
                // goto LABEL_153;
            }
            if (Object.class == 0) {
                // goto LABEL_289;
            }
            if (lookup == 0) {
                // goto LABEL_289;
            }
            v183 = Object.lookup();
            // goto LABEL_289;
            v169 = env;
            if (Class.class == 0) {
                // goto LABEL_195;
            }
            v190 = NativeSupport.raw(a1, 3, Class.class, 0);
            v169 = env;
            // label LABEL_195:
            v218 = NativeSupport.raw(a1);
            // goto LABEL_290;
            NativeSupport.raw(a1, v190, 2, v193);
            if (methodType == 0) {
                // goto LABEL_289;
            }
            v197 = Object.methodType();
            // goto LABEL_289;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_289;
            }
            v199 = env;
            if (self.findStatic == 0) {
                v218 = NativeSupport.raw(a1);
                // goto LABEL_290;
            }
            v839 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v183.findStatic();
            v205 = env;
            v206 = NativeSupport.raw(a1, 3, Class.class, 0, v839, v197);
            v205 = env;
            NativeSupport.raw(a1, v206, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_194:
                v217 = NativeSupport.exceptionOccurred();
                // goto LABEL_368;
            }
            v211 = env;
            if (Long.TYPE == 0) {
                v217 = NativeSupport.raw(a1);
                // goto LABEL_368;
            }
            v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v206[1] = v213;
            v206[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_194;
            }
            v216 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_194;
            }
            v205 = env;
            v367 = NativeSupport.raw(a1, 3, Object.class, 0, v206);
            v367[0] = v183;
            v367[1] = "\u00ef";
            v367[2] = v216;
            v859 = InternalUtil.invokeMethodHandle();
            v859 = InternalUtil.spreadOf();
            v373 = NewGlobalRef(v859);
            v859 = sub_46EF4360ED20(a1, 37857, v373);
            // label LABEL_153:
            v169 = env;
            v170 = NativeSupport.raw(a1, 3, Object.class, 0);
            v170[0] = v166;
            v176 = Long.valueOf();
            v170[1] = v176;
            v177 = Long.valueOf();
            v170[2] = v177;
            v181 = InternalUtil.invokeSpread();
            if (v181 != 0) {
                Throw();
            } else {
                v297 = env;
                if (NullPointerException.class == 0) {
                    v218 = NativeSupport.raw(a1);
                    // label LABEL_290:
                    v67 = env;
                    if ((NativeSupport.raw(a1, v218, Pl.class)) != 0) {
                        // goto LABEL_292;
                    }
                    // goto LABEL_902;
                    // label LABEL_901:
                    NativeSupport.raw(a1);
                    // goto LABEL_902;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_289:
            v218 = NativeSupport.exceptionOccurred();
            // goto LABEL_290;
            // goto LABEL_195;
            // goto LABEL_194;
            v217 = NativeSupport.raw(a1);
            // label LABEL_368:
            if ((v217 instanceof Pl) != 0) {
                // goto LABEL_293;
            }
            // label LABEL_674:
            v311 = env;
            // goto LABEL_903;
            // goto LABEL_609;
            // goto LABEL_169;
            v154 = env;
            v357 = NativeSupport.raw(a1, 3, Object.class, 0, v155);
            v357[0] = v101;
            v357[1] = "\u00ef";
            v357[2] = v165;
            v859 = InternalUtil.invokeMethodHandle();
            v859 = InternalUtil.spreadOf();
            v363 = NewGlobalRef(v859);
            v859 = sub_46EF4360ED20(a1, 37847, v363);
            // label LABEL_81:
            v87 = env;
            v88 = NativeSupport.raw(a1, 3, Object.class, 0);
            v88[0] = v217;
            v94 = Long.valueOf();
            v88[1] = v94;
            v95 = Long.valueOf();
            v88[2] = v95;
            v99 = InternalUtil.invokeSpread();
            if (v99 != 0) {
                Throw();
            } else {
                v255 = env;
                if (NullPointerException.class == 0) {
                    v102 = NativeSupport.raw(a1);
                    // goto LABEL_149;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_97;
            // goto LABEL_148;
            // goto LABEL_147;
            v166 = NativeSupport.raw(a1);
            // goto LABEL_358;
            // label LABEL_609:
            NativeSupport.exceptionOccurred();
            // label LABEL_629:
            // goto LABEL_902;
            v125 = env;
            v347 = NativeSupport.raw(a1, 3, Object.class, 0, v126);
            v347[0] = v83;
            v347[1] = "\u00ef";
            v347[2] = v136;
            v859 = InternalUtil.invokeMethodHandle();
            v859 = InternalUtil.spreadOf();
            v353 = NewGlobalRef(v859);
            v859 = sub_46EF4360ED20(a1, 37843, v353);
            // label LABEL_60:
            v69 = env;
            if (Object.class == 0) {
                v63 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_901;
                }
                if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
                    // goto LABEL_902;
                }
                // goto LABEL_79;
            }
            v70 = NativeSupport.raw(a1, 3, Object.class, 0);
            v70[0] = v99;
            v76 = Long.valueOf();
            v70[1] = v76;
            v77 = Long.valueOf();
            v70[2] = v77;
            v81 = InternalUtil.invokeSpread();
            if (v81 != 0) {
                Throw();
            } else {
                v251 = env;
                if (NullPointerException.class == 0) {
                    v84 = NativeSupport.raw(a1);
                    // goto LABEL_77;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_76;
            // goto LABEL_127;
            v137 = NativeSupport.raw(a1);
            // goto LABEL_346;
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_105:
            v63 = NativeSupport.exceptionOccurred();
            v106 = env;
            if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
                if ((v63 instanceof Pl) == 0) {
                    // goto LABEL_891;
                }
                // label LABEL_79:
                // goto LABEL_80;
            }
            // goto LABEL_59;
            // goto LABEL_542;
        }
        // label LABEL_197:
        if (hm.class == 0) {
            // goto LABEL_225;
        }
        if (self.p == 0) {
            // goto LABEL_225;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (v63.p == 0) {
            // label LABEL_220:
            // goto LABEL_221;
            v249 = env;
            if (NullPointerException.class == 0) {
                v184 = NativeSupport.raw(a1);
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_221:
            return null;
            // label LABEL_169:
            v184 = NativeSupport.exceptionOccurred();
            // label LABEL_170:
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_901;
            }
            v186 = NativeSupport.raw(a1, v184, Pl.class);
            // label LABEL_172:
            if (v186 != 0) {
                // label LABEL_292:
                // label LABEL_293:
                if (((int)(NativeSupport.raw(37861, v859))) == 0) {
                    v314 = Object.lookup();
                    return null;
                    v316 = new Class[3];
                    v316[0] = MethodHandles.Lookup.class;
                    v316[1] = String.class;
                    v316[2] = MethodType.class;
                    v323 = MethodType.methodType();
                    return null;
                    v314.findStatic();
                    return null;
                    v328 = new Class[3];
                    v328[0] = Object.class;
                    v328[1] = Long.TYPE;
                    v328[2] = Long.TYPE;
                    v337 = MethodType.methodType();
                    v339 = new Object[3];
                    v339[0] = v314;
                    v339[1] = "\u00ef";
                    v339[2] = v337;
                    v859 = InternalUtil.invokeMethodHandle();
                    v859 = InternalUtil.spreadOf();
                    v345 = NewGlobalRef(v859);
                    v859 = sub_46EF4360ED20(a1, 37861, v345);
                }
                v300 = new Object[3];
                v300[0] = v184;
                // goto LABEL_296;
            }
            // label LABEL_902:
            v311 = env;
            // goto LABEL_903;
        }
        if (self == 0) {
            v244 = env;
            if (NullPointerException.class == 0) {
                v242 = NativeSupport.raw(a1);
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_237;
            }
        }
        if (hm.class == 0) {
            // goto LABEL_234;
        }
        if (self.p == 0) {
            // goto LABEL_234;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_237:
            v245 = NativeSupport.exceptionOccurred();
            // goto LABEL_238;
        }
        if (((int)(NativeSupport.raw(37851, v859))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_237;
            }
            if (lookup == 0) {
                // goto LABEL_237;
            }
            v257 = Object.lookup();
            // goto LABEL_237;
            v259 = env;
            v260 = NativeSupport.raw(a1, 3, Class.class, 0);
            v259 = env;
            NativeSupport.raw(a1, v260, 0, MethodHandles.Lookup.class);
            v259 = env;
            NativeSupport.raw(a1, v260, 1, String.class);
            v259 = env;
            NativeSupport.raw(a1, v260, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_237;
            }
            v267 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_237;
            }
            // goto LABEL_237;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_237;
            }
            v269 = env;
            if (self.findStatic == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_238;
            }
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v257.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_237;
            }
            if (Boolean.class == 0) {
                // goto LABEL_237;
            }
            v275 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_439:
                v245 = NativeSupport.raw(a1);
                // label LABEL_238:
                v106 = env;
                if ((NativeSupport.raw(a1, v245, Pl.class)) == 0) {
                    if ((v245 instanceof Pl) == 0) {
                        // goto LABEL_891;
                    }
                    // goto LABEL_292;
                }
                // label LABEL_151:
                // goto LABEL_152;
                // goto LABEL_542;
            }
            v861 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v259 = env;
            v277 = NativeSupport.raw(a1, 3, Class.class, 0);
            v259 = env;
            NativeSupport.raw(a1, v277, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_237;
            }
            v275 = env;
            v283 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v277[1] = v283;
            v277[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_237;
            }
            v287 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_237;
            }
            v259 = env;
            v289 = NativeSupport.raw(a1, 3, Object.class, 0, v277, v267);
            v289[0] = v257;
            v289[1] = "\u00ef";
            v289[2] = v287;
            if (InternalUtil.class == 0) {
                // goto LABEL_237;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_237;
            }
            v859 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_237;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_237;
            }
            v859 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_237;
            }
            v295 = NewGlobalRef(v859);
            v859 = sub_46EF4360ED20(a1, 37851, v295);
            // goto LABEL_206;
            // goto LABEL_348;
            // goto LABEL_439;
            // label LABEL_348:
            v245 = NativeSupport.raw(a1);
            // goto LABEL_238;
        }
        // label LABEL_206:
        v222 = env;
        if (Object.class == 0) {
            v242 = NativeSupport.raw(a1);
            // label LABEL_250:
            v239 = env;
            if ((NativeSupport.raw(a1, v242, Pl.class)) == 0) {
                v186 = v242 instanceof Pl;
                // goto LABEL_172;
            }
            // goto LABEL_151;
            // goto LABEL_628;
        }
        v223 = NativeSupport.raw(a1, 3, Object.class, 0);
        v223[0] = v245;
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_234;
        }
        v229 = Long.valueOf();
        v223[1] = v229;
        if (NativeSupport.hasException()) {
            // goto LABEL_237;
        }
        v230 = Long.valueOf();
        v223[2] = v230;
        if (NativeSupport.hasException()) {
            // goto LABEL_237;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_234;
        }
        v234 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_237;
        }
        // label LABEL_234:
        v242 = NativeSupport.exceptionOccurred();
        // goto LABEL_250;
        v856 = (int)(v234.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_237;
        }
        if (((int)v856) != 0) {
            // goto LABEL_220;
        }
        return null;
        v380 = Long.valueOf(hm.db ^ 0x1C3D455F2438);
        // [invalid target] hm.db ^ 0x1C3D455F2438[0] = /*value unresolved*/ null;
        v856 = self.K(hm.db ^ 0x1C3D455F2438);
        v861 = v856;
        if (self == 0) {
            v383 = env;
            if (NullPointerException.class == 0) {
                v63 = NativeSupport.raw(a1);
                v239 = env;
                if (Pl.class == 0) {
                    // goto LABEL_628;
                }
                if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
                    if ((v63 instanceof Pl) == 0) {
                        // goto LABEL_902;
                    }
                    // goto LABEL_441;
                }
                // label LABEL_408:
                if (((int)(NativeSupport.raw(37868, v859))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_582;
                    }
                    if (lookup == 0) {
                        // goto LABEL_582;
                    }
                    v402 = Object.lookup();
                    // goto LABEL_582;
                    v404 = env;
                    if (Class.class == 0) {
                        // goto LABEL_579;
                    }
                    v405 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v404 = env;
                    // label LABEL_579:
                    v451 = NativeSupport.raw(a1);
                    // goto LABEL_618;
                    NativeSupport.raw(a1, v405, 2, v408);
                    if (methodType == 0) {
                        // goto LABEL_582;
                    }
                    v412 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_582;
                    }
                    // goto LABEL_582;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_582;
                    }
                    v414 = env;
                    if (self.findStatic == 0) {
                        v451 = NativeSupport.raw(a1);
                        // label LABEL_618:
                        v67 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_901;
                        }
                        v509 = NativeSupport.raw(a1, v451, Pl.class);
                        // goto LABEL_620;
                    }
                    v843 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                    v402.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_582:
                        v451 = NativeSupport.exceptionOccurred();
                        // goto LABEL_618;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_609;
                    }
                    v420 = env;
                    if (Class.class == 0) {
                        // goto LABEL_442;
                    }
                    v421 = NativeSupport.raw(a1, 3, Class.class, 0, v843, v412);
                    v420 = env;
                    if (Object.class == 0) {
                        // goto LABEL_442;
                    }
                    NativeSupport.raw(a1, v421, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_436;
                    }
                    v426 = env;
                    if (Long.TYPE == 0) {
                        v439 = NativeSupport.raw(a1);
                        // goto LABEL_464;
                    }
                    v428 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v421[1] = v428;
                    v421[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_436;
                    }
                    v431 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_436;
                    }
                    v420 = env;
                    if (Object.class == 0) {
                        // label LABEL_442:
                        v439 = NativeSupport.raw(a1);
                        // goto LABEL_464;
                    }
                    v433 = NativeSupport.raw(a1, 3, Object.class, 0, v421);
                    v433[0] = v402;
                    v433[1] = "\u00ef";
                    v433[2] = v431;
                    // label LABEL_436:
                    v439 = NativeSupport.exceptionOccurred();
                    // label LABEL_464:
                    if ((v439 instanceof Pl) == 0) {
                        // goto LABEL_674;
                    }
                    // label LABEL_466:
                    if (((int)(NativeSupport.raw(37873, v859))) != 0) {
                        // goto LABEL_566;
                    }
                    v455 = Object.lookup();
                    v457 = env;
                    if (Class.class == 0) {
                        // goto LABEL_543;
                    }
                    v458 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v457 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_543;
                    }
                    NativeSupport.raw(a1, v458, 0, MethodHandles.Lookup.class);
                    v457 = env;
                    NativeSupport.raw(a1, v458, 2, v461);
                    if (methodType == 0) {
                        // goto LABEL_616;
                    }
                    v465 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_616;
                    }
                    // goto LABEL_616;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_616;
                    }
                    v467 = env;
                    v845 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                    v455.findStatic();
                    if (Pl.class == 0) {
                        // goto LABEL_609;
                    }
                    v473 = env;
                    v474 = NativeSupport.raw(a1, 3, Class.class, 0, v845, v465);
                    v473 = env;
                    NativeSupport.raw(a1, v474, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_494;
                    }
                    v479 = env;
                    if (Long.TYPE == 0) {
                        v492 = NativeSupport.raw(a1);
                        // goto LABEL_546;
                    }
                    v481 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v474[1] = v481;
                    v474[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_494;
                    }
                    v484 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_494;
                    }
                    v473 = env;
                    v486 = NativeSupport.raw(a1, 3, Object.class, 0, v474);
                    v486[0] = v455;
                    v486[1] = "\u00ef";
                    v486[2] = v484;
                    // label LABEL_494:
                    v492 = NativeSupport.exceptionOccurred();
                    // label LABEL_546:
                    if ((v492 instanceof Pl) == 0) {
                        // goto LABEL_674;
                    }
                    // label LABEL_548:
                    if (((int)(NativeSupport.raw(37892, v859))) != 0) {
                        // label LABEL_676:
                        v536 = env;
                        v645 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v645[0] = v492;
                        v651 = Long.valueOf();
                        v645[1] = v651;
                        v652 = Long.valueOf();
                        v645[2] = v652;
                        v656 = InternalUtil.invokeSpread();
                        if (v656 != 0) {
                            Throw();
                        } else {
                            v785 = env;
                            if (NullPointerException.class == 0) {
                                v573 = NativeSupport.raw(a1);
                                // goto LABEL_894;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_839;
                        // goto LABEL_836;
                    }
                    v534 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_563;
                    }
                    // goto LABEL_839;
                    v536 = env;
                    if (Class.class == 0) {
                        // goto LABEL_836;
                    }
                    v537 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v536 = env;
                    // label LABEL_836:
                    v573 = NativeSupport.raw(a1);
                    // goto LABEL_894;
                    NativeSupport.raw(a1, v537, 2, v540);
                    if (methodType == 0) {
                        // goto LABEL_839;
                    }
                    v544 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // label LABEL_563:
                        v63 = NativeSupport.exceptionOccurred();
                        v67 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_901;
                        }
                        v550 = NativeSupport.raw(a1, v63, Pl.class);
                        // goto LABEL_626;
                    }
                    v546 = env;
                    if (self.findStatic == 0) {
                        v573 = NativeSupport.raw(a1);
                        // label LABEL_894:
                        v67 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_901;
                        }
                        if ((NativeSupport.raw(a1, v573, Pl.class)) == 0) {
                            // goto LABEL_902;
                        }
                        // goto LABEL_896;
                    }
                    v847 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                    v534.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_563;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_609;
                    }
                    v577 = env;
                    v578 = NativeSupport.raw(a1, 3, Class.class, 0, v847, v544);
                    v577 = env;
                    NativeSupport.raw(a1, v578, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_608;
                    }
                    v583 = env;
                    if (Long.TYPE == 0) {
                        v596 = NativeSupport.raw(a1);
                        // goto LABEL_640;
                    }
                    v585 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v578[1] = v585;
                    v578[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_608;
                    }
                    v588 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_608;
                    }
                    v577 = env;
                    v590 = NativeSupport.raw(a1, 3, Object.class, 0, v578);
                    v590[0] = v534;
                    v590[1] = "\u00ef";
                    v590[2] = v588;
                    // label LABEL_608:
                    v596 = NativeSupport.exceptionOccurred();
                    // label LABEL_640:
                    if ((v596 instanceof Pl) == 0) {
                        // goto LABEL_674;
                    }
                    // label LABEL_642:
                    if (((int)(NativeSupport.raw(37895, v859))) == 0) {
                        v610 = Object.lookup();
                        return null;
                        v612 = new Class[3];
                        v612[0] = MethodHandles.Lookup.class;
                        v612[1] = String.class;
                        v612[2] = MethodType.class;
                        v619 = MethodType.methodType();
                        return null;
                        v610.findStatic();
                        return null;
                        v624 = new Class[3];
                        v624[0] = Object.class;
                        v624[1] = Long.TYPE;
                        v624[2] = Long.TYPE;
                        v633 = MethodType.methodType();
                        v635 = new Object[3];
                        v635[0] = v610;
                        v635[1] = "\u00ef";
                        v635[2] = v633;
                        v859 = InternalUtil.invokeMethodHandle();
                        v859 = InternalUtil.spreadOf();
                        v641 = NewGlobalRef(v859);
                        v859 = sub_46EF4360ED20(a1, 37895, v641);
                    }
                    v300 = new Object[3];
                    v300[0] = v596;
                    // label LABEL_296:
                    v305 = Long.valueOf();
                    v300[1] = v305;
                    v306 = Long.valueOf();
                    v300[2] = v306;
                    v310 = InternalUtil.invokeSpread();
                    if (v310 != 0) {
                        // label LABEL_304:
                        v311 = env;
                        // label LABEL_903:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_437;
                    v643 = NewGlobalRef(v859);
                    v859 = sub_46EF4360ED20(a1, 37892, v643);
                    // goto LABEL_676;
                    v596 = NativeSupport.raw(a1);
                    // goto LABEL_640;
                    // label LABEL_839:
                    v573 = NativeSupport.exceptionOccurred();
                    // goto LABEL_894;
                    v551 = NewGlobalRef(v859);
                    v859 = sub_46EF4360ED20(a1, 37873, v551);
                    // label LABEL_566:
                    v553 = env;
                    if (Object.class == 0) {
                        v63 = NativeSupport.raw(a1);
                        v67 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_901;
                        }
                        if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
                            // goto LABEL_902;
                        }
                        // goto LABEL_693;
                    }
                    v554 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v554[0] = v310;
                    v560 = Long.valueOf();
                    v554[1] = v560;
                    v561 = Long.valueOf();
                    v554[2] = v561;
                    v565 = InternalUtil.invokeSpread();
                    if (v565 != 0) {
                        Throw();
                    } else {
                        v599 = env;
                        if (NullPointerException.class == 0) {
                            v530 = NativeSupport.raw(a1);
                            // goto LABEL_690;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_616;
                    v492 = NativeSupport.raw(a1);
                    // goto LABEL_546;
                    // goto LABEL_616;
                    v530 = NativeSupport.raw(a1);
                    // label LABEL_690:
                    v67 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_901;
                    }
                    v513 = NativeSupport.raw(a1, v530, Pl.class);
                    // goto LABEL_692;
                    // label LABEL_616:
                    v530 = NativeSupport.exceptionOccurred();
                    // goto LABEL_690;
                    v493 = NewGlobalRef(v859);
                    v859 = sub_46EF4360ED20(a1, 37868, v493);
                }
                v404 = env;
                v495 = NativeSupport.raw(a1, 3, Object.class, 0);
                v495[0] = v565;
                v501 = Long.valueOf();
                v495[1] = v501;
                v502 = Long.valueOf();
                v495[2] = v502;
                v506 = InternalUtil.invokeSpread();
                if (v506 != 0) {
                    Throw();
                } else {
                    v567 = env;
                    if (NullPointerException.class == 0) {
                        v451 = NativeSupport.raw(a1);
                        // goto LABEL_618;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_582;
                // goto LABEL_579;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
        }
        if (hm.class == 0) {
            // goto LABEL_450;
        }
        if (self.fv == 0) {
            // goto LABEL_450;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (Object.class == 0) {
            // goto LABEL_450;
        }
        // goto LABEL_450;
        if (Integer.class == 0) {
            // goto LABEL_450;
        }
        if (Integer.class == 0) {
            // goto LABEL_450;
        }
        v390 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_447;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        v858 = 2;
        v391 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
        if (v861 == 0) {
            // goto LABEL_448;
        }
        v861[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        // label LABEL_450:
        v443 = NativeSupport.exceptionOccurred();
        // goto LABEL_511;
        v390 = env;
        if (Integer.valueOf == 0) {
            // label LABEL_447:
            v443 = NativeSupport.raw(a1);
            // label LABEL_511:
            v239 = env;
            if (Pl.class == 0) {
                // goto LABEL_628;
            }
            if ((NativeSupport.raw(a1, v443, Pl.class)) == 0) {
                v509 = v443 instanceof Pl;
                // label LABEL_620:
                if (v509 == 0) {
                    // goto LABEL_902;
                }
                // goto LABEL_441;
            }
            // goto LABEL_408;
        }
        if ((NativeSupport.hasException()) || (, v395 = hm.db ^ 0x1D51647EA588, , , v395[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_406:
            v106 = env;
            if ((NativeSupport.raw(a1, v63, Pl.class)) != 0) {
                // goto LABEL_408;
            }
            if ((v63 instanceof Pl) != 0) {
                // label LABEL_441:
                // goto LABEL_466;
            }
            // label LABEL_891:
            Throw(v63);
            return null;
            // label LABEL_542:
            NativeSupport.raw(a1);
            // goto LABEL_891;
        }
        v396 = 0xFE08C16BC79B082A.fv;
        v397 = 0xFE08C16BC79B082A.fv;
        if (0xFE08C16BC79B082A.fv == 0) {
            // goto LABEL_448;
        }
        v397[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (hm.class == 0) {
            // goto LABEL_450;
        }
        if (self.i == 0) {
            // goto LABEL_450;
        }
        if (v63 == 0) {
            // label LABEL_448:
            v445 = env;
            if (NullPointerException.class == 0) {
                v443 = NativeSupport.raw(a1);
                // goto LABEL_511;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_450;
        }
        v856 = v63.i(0xFE08C16BC79B082A.fv);
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (((int)v856) != 0) {
            // goto LABEL_588;
        }
        if (self == 0) {
            v447 = env;
            if (NullPointerException.class == 0) {
                v510 = NativeSupport.raw(a1);
                // goto LABEL_516;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_458;
            }
        }
        v510 = NativeSupport.exceptionOccurred();
        // label LABEL_516:
        v239 = env;
        if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
            v513 = v510 instanceof Pl;
            // label LABEL_692:
            if (v513 == 0) {
                // goto LABEL_902;
            }
            // goto LABEL_693;
        }
        // goto LABEL_441;
        // label LABEL_628:
        NativeSupport.raw(a1);
        // goto LABEL_629;
        if (NativeSupport.hasException()) {
            // label LABEL_458:
            v63 = NativeSupport.exceptionOccurred();
            v106 = env;
            if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
                if ((v63 instanceof Pl) == 0) {
                    // goto LABEL_891;
                }
                // label LABEL_693:
                // goto LABEL_548;
            }
            // goto LABEL_441;
            // goto LABEL_542;
        }
        if (Object.class == 0) {
            // goto LABEL_586;
        }
        // goto LABEL_586;
        if (Integer.class == 0) {
            // goto LABEL_586;
        }
        if (Integer.class == 0) {
            // goto LABEL_586;
        }
        v519 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_583;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_538;
        }
        v858 = 2;
        v520 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
        if (v861 == 0) {
            // label LABEL_584:
            v570 = env;
            if (NullPointerException.class == 0) {
                v568 = NativeSupport.raw(a1);
                // label LABEL_623:
                v239 = env;
                if ((NativeSupport.raw(a1, v568, Pl.class)) == 0) {
                    v550 = v568 instanceof Pl;
                    // label LABEL_626:
                    if (v550 == 0) {
                        // goto LABEL_902;
                    }
                    // goto LABEL_896;
                }
                // goto LABEL_693;
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_586:
            v568 = NativeSupport.exceptionOccurred();
            // goto LABEL_623;
        }
        v861[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_538;
        }
        if (Long.class == 0) {
            // goto LABEL_586;
        }
        if (Long.class == 0) {
            // goto LABEL_586;
        }
        v519 = env;
        if (Long.valueOf == 0) {
            // label LABEL_583:
            v568 = NativeSupport.raw(a1);
            // goto LABEL_623;
        }
        if ((NativeSupport.hasException()) || (, , , , v861[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_538:
            v106 = env;
            if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
                if ((v63 instanceof Pl) == 0) {
                    // goto LABEL_891;
                }
                // label LABEL_896:
                // goto LABEL_642;
            }
            // goto LABEL_693;
            // goto LABEL_542;
        }
        v525 = NativeSupport.getField(self, v448);
        v526 = NativeSupport.getField(self, v448);
        if ((NativeSupport.getField(self, v448)) == 0) {
            // goto LABEL_584;
        }
        v526[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_538;
        }
        if (hm.class == 0) {
            // goto LABEL_586;
        }
        if (self.i == 0) {
            // goto LABEL_586;
        }
        if (v63 == 0) {
            // goto LABEL_584;
        }
        v856 = v63.i(NativeSupport.getField(self, v448));
        if (NativeSupport.hasException()) {
            // goto LABEL_538;
        }
        if (((int)v856) != 0) {
            // label LABEL_588:
            if (self == 0) {
            }
            // label LABEL_832:
            return null;
        }
        if (self == 0) {
            v604 = env;
            if (NullPointerException.class == 0) {
                v658 = NativeSupport.raw(a1);
                // label LABEL_696:
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_901;
                }
                if ((NativeSupport.raw(a1, v658, Pl.class)) == 0) {
                    // goto LABEL_902;
                }
                // goto LABEL_698;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_636;
            }
        }
        v658 = NativeSupport.exceptionOccurred();
        // goto LABEL_696;
        if (NativeSupport.hasException()) {
            // label LABEL_636:
            v63 = NativeSupport.exceptionOccurred();
            v65 = env;
            if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
                // goto LABEL_891;
            }
            // label LABEL_698:
            if (((int)(NativeSupport.raw(37898, v859))) == 0) {
                v661 = Object.lookup();
                return null;
                v663 = new Class[3];
                v663[0] = MethodHandles.Lookup.class;
                v663[1] = String.class;
                v663[2] = MethodType.class;
                v670 = MethodType.methodType();
                return null;
                v661.findStatic();
                return null;
                v675 = new Class[3];
                v675[0] = Object.class;
                v675[1] = Long.TYPE;
                v675[2] = Long.TYPE;
                v684 = MethodType.methodType();
                v686 = new Object[3];
                v686[0] = v661;
                v686[1] = "\u00ef";
                v686[2] = v684;
                v859 = InternalUtil.invokeMethodHandle();
                v859 = InternalUtil.spreadOf();
                v692 = NewGlobalRef(v859);
                v859 = sub_46EF4360ED20(a1, 37898, v692);
            }
            v694 = new Object[3];
            v694[0] = v63;
            // label LABEL_880:
            v826 = Long.valueOf();
            v694[1] = v826;
            v827 = Long.valueOf();
            v694[2] = v827;
            v831 = InternalUtil.invokeSpread();
            if (v831 != 0) {
                // goto LABEL_304;
            }
            // label LABEL_438:
            return null;
            // label LABEL_890:
            NativeSupport.raw(a1);
            // goto LABEL_891;
        }
        v862 = hm.db ^ 0x1206210326D7;
        if (Object.class == 0) {
            // goto LABEL_843;
        }
        // goto LABEL_843;
        // label LABEL_843:
        v786 = NativeSupport.exceptionOccurred();
        // goto LABEL_898;
        v701 = env;
        if (InternalUtil.valueOf == 0) {
            v786 = NativeSupport.raw(a1);
            // label LABEL_898:
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_901;
            }
            if ((NativeSupport.raw(a1, v786, Pl.class)) == 0) {
                // goto LABEL_902;
            }
            // goto LABEL_849;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        v858 = 2;
        v702 = NativeSupport.raw(a1, v699, InternalUtil.valueOf, stack+4);
        if (0xFE08C16BC79B082A == 0) {
            v711 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_897:
                v786 = NativeSupport.raw(a1);
                // goto LABEL_898;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_843;
        }
        0xFE08C16BC79B082A[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (0xFE08C16BC79B082A == 0) {
            v711 = env;
            // goto LABEL_845;
            // goto LABEL_897;
        }
        *((&0xFE08C16BC79B082A) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (Long.class == 0) {
            // goto LABEL_846;
        }
        if (Long.class == 0) {
            // goto LABEL_846;
        }
        v707 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_833;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        v708 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hm.db ^ 0x1206210326D7[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (hm.class == 0) {
            // goto LABEL_846;
        }
        if (self.T == 0) {
            // goto LABEL_846;
        }
        if (v831 == 0) {
            // goto LABEL_834;
        }
        v831.T(hm.db ^ 0x1206210326D7);
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (self == 0) {
            v711 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_835;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_846;
            }
        }
        if (self.fv == 0) {
            // goto LABEL_846;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (self == 0) {
            v711 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_835;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_846;
            }
        }
        if (self.f8 == 0) {
            // goto LABEL_846;
        }
        v716 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (((int)(NativeSupport.raw(37900, v859))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_846;
            }
            if (lookup == 0) {
                // goto LABEL_846;
            }
            v718 = Object.lookup();
            // goto LABEL_846;
            v707 = env;
            if (Class.class == 0) {
                // goto LABEL_833;
            }
            v720 = NativeSupport.raw(a1, 3, Class.class, 0);
            v707 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_833;
            }
            NativeSupport.raw(a1, v720, 0, MethodHandles.Lookup.class);
            v707 = env;
            if (String.class == 0) {
                // goto LABEL_833;
            }
            NativeSupport.raw(a1, v720, 1, String.class);
            v707 = env;
            if (MethodType.class == 0) {
                // goto LABEL_833;
            }
            NativeSupport.raw(a1, v720, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_846;
            }
            v726 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_846;
            }
            // goto LABEL_846;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_846;
            }
            v728 = env;
            if (self.findStatic == 0) {
                v782 = NativeSupport.raw(a1);
                // goto LABEL_847;
            }
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v865 = v718.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_846;
            }
            if (Boolean.class == 0) {
                // goto LABEL_846;
            }
            v711 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_835;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v707 = env;
            if (Class.class == 0) {
                // goto LABEL_833;
            }
            v734 = NativeSupport.raw(a1, 4, Class.class, 0);
            v707 = env;
            if (Object.class == 0) {
                // goto LABEL_833;
            }
            NativeSupport.raw(a1, v734, 0, Object.class);
            v734[1] = Object.class;
            v711 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_835;
            }
            v741 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v734[2] = v741;
            v734[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_846;
            }
            v744 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_846;
            }
            v707 = env;
            if (Object.class == 0) {
                // goto LABEL_833;
            }
            v746 = NativeSupport.raw(a1, 3, Object.class, 0, v734, v726);
            v746[0] = v718;
            v746[1] = "\u00ed";
            v746[2] = v744;
            if (InternalUtil.class == 0) {
                // goto LABEL_846;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_846;
            }
            v859 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_846;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_846;
            }
            v859 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_846;
            }
            v752 = NewGlobalRef(v859);
            v859 = sub_46EF4360ED20(a1, 37900, v752);
            // goto LABEL_789;
            // label LABEL_846:
            v782 = NativeSupport.exceptionOccurred();
            // goto LABEL_847;
        }
        // label LABEL_789:
        v707 = env;
        if (Object.class == 0) {
            // goto LABEL_833;
        }
        v754 = NativeSupport.raw(a1, 4, Object.class, 0);
        v754[0] = self.fv;
        v754[1] = NativeSupport.raw(a1, self);
        if (Long.class == 0) {
            // goto LABEL_846;
        }
        if (Long.class == 0) {
            // goto LABEL_846;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_846;
        }
        v760 = Long.valueOf();
        v754[2] = v760;
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        v761 = Long.valueOf();
        v754[3] = v761;
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_846;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_846;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_846;
        }
        v765 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (Boolean.class == 0) {
            // goto LABEL_846;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_846;
        }
        v856 = (int)(v765.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (((int)v856) != 0) {
            // goto LABEL_827;
        }
        if (self == 0) {
            v711 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_835:
                v782 = NativeSupport.raw(a1);
                // goto LABEL_847;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_846;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (Object.class == 0) {
            // goto LABEL_846;
        }
        // goto LABEL_846;
        if (Integer.class == 0) {
            // goto LABEL_846;
        }
        if (Integer.class == 0) {
            // goto LABEL_846;
        }
        v707 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_833;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        v858 = 2;
        v774 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
        if (v861 == 0) {
            // goto LABEL_834;
        }
        v861[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (self.f8 == 0) {
            // goto LABEL_834;
        }
        *((self.f8) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (Long.class == 0) {
            // goto LABEL_846;
        }
        if (Long.class == 0) {
            // goto LABEL_846;
        }
        v707 = env;
        if (Long.valueOf == 0) {
            // label LABEL_833:
            v782 = NativeSupport.raw(a1);
            // label LABEL_847:
            v65 = env;
            if (Pl.class == 0) {
                // goto LABEL_890;
            }
            if ((NativeSupport.raw(a1, v782, Pl.class)) == 0) {
                // goto LABEL_891;
            }
            // label LABEL_849:
            if (((int)(NativeSupport.raw(37905, v859))) == 0) {
                v790 = Object.lookup();
                return null;
                v792 = new Class[3];
                v792[0] = MethodHandles.Lookup.class;
                v792[1] = String.class;
                v792[2] = MethodType.class;
                v799 = MethodType.methodType();
                return null;
                v790.findStatic();
                return null;
                v804 = new Class[3];
                v804[0] = Object.class;
                v804[1] = Long.TYPE;
                v804[2] = Long.TYPE;
                v813 = MethodType.methodType();
                v815 = new Object[3];
                v815[0] = v790;
                v815[1] = "\u00ef";
                v815[2] = v813;
                v859 = InternalUtil.invokeMethodHandle();
                v859 = InternalUtil.spreadOf();
                v821 = NewGlobalRef(v859);
                v859 = sub_46EF4360ED20(a1, 37905, v821);
            }
            v694 = new Object[3];
            v694[0] = v782;
            // goto LABEL_880;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        v779 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v8[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        if (hm.class == 0) {
            // goto LABEL_846;
        }
        if (self.T == 0) {
            // goto LABEL_846;
        }
        if (v782 == 0) {
            // label LABEL_834:
            v711 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_835;
            }
            // label LABEL_845:
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_846;
        }
        v782.T(0xFE08C16BC79B082A);
        if (NativeSupport.hasException()) {
            // goto LABEL_846;
        }
        // label LABEL_827:
        // goto LABEL_832;
    }

    // native EA: 0x46ef3a5026a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean i(Object[] arg0) {
            byte v11;
            long v15;
            byte v22;
            int v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v47;
            long v48;
            long v49;
            long v52;
            long v54;
            long v55;
            long v61;
            long v62;
            long v66;
            long v68;
            long v70;
            long v73;
            long v79;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v105;
            long v107;
            long v114;
            long v116;
            long v122;
            long v123;
            long v128;
            long v130;
            long v133;
            long v134;
            long v139;
            long v144;
            long v150;
            long v151;
            long v155;
            long v157;
            long v159;
            long v160;
            long v167;
            long v169;
            long v173;
            long v178;
            long v180;
            long v183;
            long v185;
            long v191;
            long v193;
            long v199;
            long v200;
            long v204;
            long v206;
            long v208;
            long v215;
            long v220;
            long v227;
            long v230;
            long v232;
            long v238;
            long v240;
            long v246;
            long v247;
            long v251;
            long v253;
            long v255;
            long v262;
            long v267;
            long v272;
            long v275;
            long v277;
            long v283;
            long v285;
            long v291;
            long v292;
            long v296;
            long v298;
            long v300;
            long v307;
            long v315;
            long v322;
            long v325;
            long v327;
            long v333;
            long v335;
            long v341;
            long v342;
            long v346;
            long v351;
            long v356;
            long v357;
            long v361;
            long v362;
            long v366;
            long v368;
            long v375;
            long v380;
            long v389;
            long v391;
            long v397;
            long v399;
            long v401;
            long v403;
            long v409;
            long v413;
            long v415;
            long v422;
            long v427;
            long v432;
            long v435;
            long v437;
            long v443;
            long v446;
            long v447;
            long v450;
            long v452;
            long v454;
            long v457;
            long v461;
            long v462;
            Object[] v463 = new Object[6];
            long v464;

        if (arg0 == 0) {
            // goto LABEL_321;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_322;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_63;
        }
        if (arg0[1] == 0) {
            // goto LABEL_321;
        }
        v15 = arg0[1].longValue();
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // goto LABEL_64;
        }
        if (arg0 == 0) {
            // goto LABEL_321;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        v22 = arg0[2] instanceof Integer;
        if (v22 == 0) {
            // label LABEL_63:
            // label LABEL_64:
            // goto LABEL_322;
        }
        if (arg0[2] == 0) {
            // goto LABEL_321;
        }
        v24 = arg0[2].intValue();
        v28 = hm.db ^ v15;
        if (((int)(NativeSupport.raw(37840, v461))) == 0) {
            v68 = Object.lookup();
            return false;
            v70 = new Class[3];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v79 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v68;
            v96[1] = "\u00ef";
            v96[2] = v94;
            v461 = InternalUtil.invokeMethodHandle();
            v461 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v461);
            v461 = sub_46EF4360ED20(a1, 37840, v102);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        v462 = v40.intValue();
        if (Object.class == 0) {
            // goto LABEL_46;
        }
        // goto LABEL_46;
        if (Long.class == 0) {
            // goto LABEL_46;
        }
        if (Long.class == 0) {
            // goto LABEL_46;
        }
        v47 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_353;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        v48 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v28 ^ 0x2CB9525A6943[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        if (Integer.class == 0) {
            // goto LABEL_46;
        }
        if (Integer.class == 0) {
            // goto LABEL_46;
        }
        v47 = env;
        if (Integer.valueOf == 0) {
            // label LABEL_353:
            v49 = NativeSupport.raw(a1);
            // goto LABEL_47;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        v139 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
        if (v24 == 0) {
            // label LABEL_354:
            v399 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_46;
            v49 = NativeSupport.raw(a1);
            // label LABEL_47:
            v52 = env;
            if (Pl.class == 0) {
                // goto LABEL_406;
            }
            if ((NativeSupport.raw(a1, v49, Pl.class)) == 0) {
                // goto LABEL_407;
            }
            if (((int)(NativeSupport.raw(37842, v461))) != 0) {
                // goto LABEL_50;
            }
            if (Object.class == 0) {
                // goto LABEL_96;
            }
            if (lookup == 0) {
                // goto LABEL_96;
            }
            v104 = Object.lookup();
            // goto LABEL_96;
            v54 = env;
            if (Class.class == 0) {
                // goto LABEL_305;
            }
            v107 = NativeSupport.raw(a1, 3, Class.class, 0);
            v54 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
            v54 = env;
            if (String.class == 0) {
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, v107, 1, String.class);
            v54 = env;
            if (MethodType.class == 0) {
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, v107, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_96;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            // goto LABEL_96;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_96;
            }
            v116 = env;
            if (self.findStatic == 0) {
                v105 = NativeSupport.raw(a1);
                // goto LABEL_306;
            }
            v447 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v104.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_407;
            }
            v122 = env;
            v123 = NativeSupport.raw(a1, 3, Class.class, 0, v447, v114, MethodHandles.Lookup.class, v461);
            v122 = env;
            NativeSupport.raw(a1, v123, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            v128 = env;
            if (Long.TYPE == 0) {
                v134 = NativeSupport.raw(a1);
                // goto LABEL_372;
            }
            v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v123[1] = v130;
            v123[2] = Long.TYPE;
            // label LABEL_115:
            // label LABEL_372:
            if ((v134 instanceof Pl) == 0) {
                v362 = env;
                // goto LABEL_408;
            }
            // goto LABEL_309;
            v122 = env;
            v403 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
            v403[0] = v104;
            v403[1] = "\u00ef";
            v403[2] = v133;
            v461 = InternalUtil.invokeMethodHandle();
            v461 = InternalUtil.spreadOf();
            v409 = NewGlobalRef(v461);
            v461 = sub_46EF4360ED20(a1, 37842, v409);
            // label LABEL_50:
            v54 = env;
            if (Object.class == 0) {
                // goto LABEL_305;
            }
            v55 = NativeSupport.raw(a1, 3, Object.class, 0);
            v55[0] = v134;
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_96;
            }
            v61 = Long.valueOf();
            v55[1] = v61;
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            v62 = Long.valueOf();
            v55[2] = v62;
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_96;
            }
            v66 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (v66 != 0) {
                Throw();
                // goto LABEL_96;
            }
            v401 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_96;
            v105 = NativeSupport.raw(a1);
            // label LABEL_306:
            v52 = env;
            if ((NativeSupport.raw(a1, v105, Pl.class)) != 0) {
                // goto LABEL_309;
            }
            // goto LABEL_407;
            // goto LABEL_406;
            // goto LABEL_115;
            v134 = NativeSupport.raw(a1);
            // goto LABEL_372;
        }
        v24[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_46:
            v49 = NativeSupport.exceptionOccurred();
            // goto LABEL_47;
        }
        if (0xA582F214B76B53A0 == 0) {
            // goto LABEL_354;
        }
        0xA582F214B76B53A0[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        if (hm.class == 0) {
            // goto LABEL_46;
        }
        if (self.d == 0) {
            // goto LABEL_46;
        }
        if (v105 == 0) {
            // goto LABEL_354;
        }
        v462 = v105.d(0xA582F214B76B53A0);
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        if ((v462 != 0) && (((int)v462) != 0)) {
            if (((int)(NativeSupport.raw(37844, v461))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_401;
                }
                if (lookup == 0) {
                    // goto LABEL_401;
                }
                v413 = Object.lookup();
                // goto LABEL_401;
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v415 = NativeSupport.raw(a1, 3, Class.class, 0);
                v159 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v415, 0, MethodHandles.Lookup.class);
                v159 = env;
                if (String.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v415, 1, String.class);
                v159 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v415, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_401;
                }
                v422 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                // goto LABEL_401;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_401;
                }
                v169 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_410;
                }
                v457 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v464 = v413.findStatic();
                // goto LABEL_401;
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v427 = NativeSupport.raw(a1, 2, Class.class, 0, v457, v422, MethodHandles.Lookup.class, v461);
                if (Long.class == 0) {
                    // goto LABEL_401;
                }
                v178 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_409;
                }
                v432 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v427[0] = v432;
                v427[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_401;
                }
                v435 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                v159 = env;
                if (Object.class == 0) {
                    // goto LABEL_402;
                }
                v437 = NativeSupport.raw(a1, 3, Object.class, 0, v427);
                v437[0] = v413;
                v437[1] = "\u00c4";
                v437[2] = v435;
                if (InternalUtil.class == 0) {
                    // goto LABEL_401;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_401;
                }
                v461 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_401;
                }
                v461 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                v446 = NewGlobalRef(v461);
                v461 = sub_46EF4360ED20(a1, 37844, v446);
            }
            v54 = env;
            v144 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_96;
            }
            v150 = Long.valueOf();
            v144[0] = v150;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            v151 = Long.valueOf();
            v144[1] = v151;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_96;
            }
            v155 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (((int)(NativeSupport.raw(37848, v461))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_401;
                }
                if (lookup == 0) {
                    // goto LABEL_401;
                }
                v157 = Object.lookup();
                // goto LABEL_401;
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v160 = NativeSupport.raw(a1, 3, Class.class, 0);
                v159 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
                v159 = env;
                if (String.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v160, 1, String.class);
                v159 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v160, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_401;
                }
                v167 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                // goto LABEL_401;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_401;
                }
                v169 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_410;
                }
                v450 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v464 = v157.findStatic();
                // goto LABEL_401;
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v173 = NativeSupport.raw(a1, 3, Class.class, 0, v450, v167, MethodHandles.Lookup.class);
                v159 = env;
                if (Object.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v173, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_401;
                }
                v178 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_409;
                }
                v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v173[1] = v180;
                v173[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_401;
                }
                v183 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                v159 = env;
                if (Object.class == 0) {
                    // goto LABEL_402;
                }
                v185 = NativeSupport.raw(a1, 3, Object.class, 0, v173);
                v185[0] = v157;
                v185[1] = "\u00ed";
                v185[2] = v183;
                if (InternalUtil.class == 0) {
                    // goto LABEL_401;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_401;
                }
                v461 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_401;
                }
                v461 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                v191 = NewGlobalRef(v461);
                v461 = sub_46EF4360ED20(a1, 37848, v191);
            }
            v54 = env;
            v193 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
            v193[0] = v155;
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_96;
            }
            v199 = Long.valueOf();
            v193[1] = v199;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            v200 = Long.valueOf();
            v193[2] = v200;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_96;
            }
            v204 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (((int)(NativeSupport.raw(37849, v461))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_401;
                }
                if (lookup == 0) {
                    // goto LABEL_401;
                }
                v206 = Object.lookup();
                // goto LABEL_401;
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v208 = NativeSupport.raw(a1, 3, Class.class, 0);
                v159 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
                v159 = env;
                if (String.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v208, 1, String.class);
                v159 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v208, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_401;
                }
                v215 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                // goto LABEL_401;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_401;
                }
                v169 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_410;
                }
                v452 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v206.findStatic();
                // goto LABEL_401;
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v220 = NativeSupport.raw(a1, 4, Class.class, 0, v452, v215, MethodHandles.Lookup.class);
                v159 = env;
                if (Object.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v220, 0, Object.class);
                v220[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_401;
                }
                v178 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_409;
                }
                v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v220[2] = v227;
                v220[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_401;
                }
                v230 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                v159 = env;
                if (Object.class == 0) {
                    // goto LABEL_402;
                }
                v232 = NativeSupport.raw(a1, 3, Object.class, 0, v220);
                v232[0] = v206;
                v232[1] = "\u00ed";
                v232[2] = v230;
                if (InternalUtil.class == 0) {
                    // goto LABEL_401;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_401;
                }
                v461 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_401;
                }
                v461 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                v238 = NewGlobalRef(v461);
                v461 = sub_46EF4360ED20(a1, 37849, v238);
            }
            v54 = env;
            v240 = NativeSupport.raw(a1, 4, Object.class, 0, v193);
            v240[0] = v204;
            v240[1] = arg0[0];
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_96;
            }
            v246 = Long.valueOf();
            v240[2] = v246;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            v247 = Long.valueOf();
            v240[3] = v247;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_96;
            }
            v251 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (((int)(NativeSupport.raw(37852, v461))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_401;
                }
                if (lookup == 0) {
                    // goto LABEL_401;
                }
                v253 = Object.lookup();
                // goto LABEL_401;
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v255 = NativeSupport.raw(a1, 3, Class.class, 0);
                v159 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v255, 0, MethodHandles.Lookup.class);
                v159 = env;
                if (String.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v255, 1, String.class);
                v159 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v255, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_401;
                }
                v262 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                // goto LABEL_401;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_401;
                }
                v169 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_410;
                }
                v454 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v253.findStatic();
                // goto LABEL_401;
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v267 = NativeSupport.raw(a1, 2, Class.class, 0, v454, v262, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_401;
                }
                v178 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_409;
                }
                v272 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v267[0] = v272;
                v267[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_401;
                }
                v275 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                v159 = env;
                if (Object.class == 0) {
                    // goto LABEL_402;
                }
                v277 = NativeSupport.raw(a1, 3, Object.class, 0, v267);
                v277[0] = v253;
                v277[1] = "\u00c4";
                v277[2] = v275;
                if (InternalUtil.class == 0) {
                    // goto LABEL_401;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_401;
                }
                v461 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_401;
                }
                v461 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                v283 = NewGlobalRef(v461);
                v461 = sub_46EF4360ED20(a1, 37852, v283);
            }
            v54 = env;
            v285 = NativeSupport.raw(a1, 2, Object.class, 0, v240);
            v291 = Long.valueOf();
            v285[0] = v291;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            v292 = Long.valueOf();
            v285[1] = v292;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            v296 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (((int)(NativeSupport.raw(37854, v461))) != 0) {
                // goto LABEL_291;
            }
            if (Object.class == 0) {
                // goto LABEL_401;
            }
            if (lookup == 0) {
                // goto LABEL_401;
            }
            v298 = Object.lookup();
            // goto LABEL_401;
            v159 = env;
            if (Class.class == 0) {
                // goto LABEL_402;
            }
            v300 = NativeSupport.raw(a1, 3, Class.class, 0);
            v159 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_402;
            }
            NativeSupport.raw(a1, v300, 0, MethodHandles.Lookup.class);
            v159 = env;
            if (String.class == 0) {
                // goto LABEL_402;
            }
            NativeSupport.raw(a1, v300, 1, String.class);
            v159 = env;
            if (MethodType.class == 0) {
                // goto LABEL_402;
            }
            NativeSupport.raw(a1, v300, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_401;
            }
            v307 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            // goto LABEL_401;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_401;
            }
            v169 = env;
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v298.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (Boolean.class == 0) {
                // goto LABEL_401;
            }
            v178 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v159 = env;
            v315 = NativeSupport.raw(a1, 4, Class.class, 0);
            v159 = env;
            NativeSupport.raw(a1, v315, 0, Object.class);
            v315[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_401;
            }
            v178 = env;
            v322 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v315[2] = v322;
            v315[3] = Long.TYPE;
            v325 = MethodType.methodType();
            v159 = env;
            v327 = NativeSupport.raw(a1, 3, Object.class, 0, v315, v307);
            v327[0] = v298;
            v327[1] = "\u00ed";
            v327[2] = v325;
            v461 = InternalUtil.invokeMethodHandle();
            v461 = InternalUtil.spreadOf();
            v333 = NewGlobalRef(v461);
            v461 = sub_46EF4360ED20(a1, 37854, v333);
            // label LABEL_291:
            v54 = env;
            v335 = NativeSupport.raw(a1, 4, Object.class, 0, v285);
            v335[0] = v251;
            v335[1] = v296;
            v341 = Long.valueOf();
            v335[2] = v341;
            v342 = Long.valueOf();
            v335[3] = v342;
            v346 = InternalUtil.invokeSpread();
            v462 = (int)(v346.booleanValue());
            return false;
            // goto LABEL_96;
            // goto LABEL_305;
            // goto LABEL_401;
            // goto LABEL_402;
            // label LABEL_401:
            v443 = NativeSupport.exceptionOccurred();
            // goto LABEL_403;
            // goto LABEL_409;
            // label LABEL_402:
            v443 = NativeSupport.raw(a1);
            // goto LABEL_403;
            // label LABEL_409:
            v443 = NativeSupport.raw(a1);
            // goto LABEL_403;
            // label LABEL_410:
            v443 = NativeSupport.raw(a1);
            // label LABEL_403:
            v52 = env;
            if ((NativeSupport.raw(a1, v443, Pl.class)) != 0) {
                // label LABEL_309:
                if (((int)(NativeSupport.raw(37858, v461))) == 0) {
                    v366 = Object.lookup();
                    return false;
                    v368 = new Class[3];
                    v368[0] = MethodHandles.Lookup.class;
                    v368[1] = String.class;
                    v368[2] = MethodType.class;
                    v375 = MethodType.methodType();
                    return false;
                    v366.findStatic();
                    return false;
                    v380 = new Class[3];
                    v380[0] = Object.class;
                    v380[1] = Long.TYPE;
                    v380[2] = Long.TYPE;
                    v389 = MethodType.methodType();
                    v391 = new Object[3];
                    v391[0] = v366;
                    v391[1] = "\u00ef";
                    v391[2] = v389;
                    v461 = InternalUtil.invokeMethodHandle();
                    v461 = InternalUtil.spreadOf();
                    v397 = NewGlobalRef(v461);
                    v461 = sub_46EF4360ED20(a1, 37858, v397);
                }
                v351 = new Object[3];
                v351[0] = v443;
                v356 = Long.valueOf();
                v351[1] = v356;
                v357 = Long.valueOf();
                v351[2] = v357;
                v361 = InternalUtil.invokeSpread();
                if (v361 != 0) {
                    v362 = env;
                    // label LABEL_408:
                    NativeSupport.raw(a1);
                    return false;
                }
                // goto LABEL_321;
            }
            // label LABEL_407:
            v362 = env;
            // goto LABEL_408;
            // label LABEL_406:
            NativeSupport.raw(a1);
            // goto LABEL_407;
            // label LABEL_96:
            v105 = NativeSupport.exceptionOccurred();
            // goto LABEL_306;
            // label LABEL_305:
            v105 = NativeSupport.raw(a1);
            // goto LABEL_306;
        }
    }

    // native EA: 0x46ef3a507810  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void T(Object[] arg0) {
            byte v13;
            int v16;
            byte v20;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v49;
            long v51;
            long v54;
            long v59;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v88;
            long v89;
            long v90;
            long v93;
            long v96;
            long v97;
            long v103;
            long v104;
            long v108;
            long v110;
            long v111;
            long v114;
            long v116;
            long v121;
            long v122;
            long v126;
            long v127;
            long v131;
            long v133;
            long v140;
            long v145;
            long v154;
            long v156;
            long v162;
            byte v165;
            long v167;
            long v168;
            long v171;
            long v174;
            long v178;
            long v180;
            long v186;
            long v187;
            long v192;
            long v194;
            long v197;
            long v198;
            long v201;
            long v202;
            long v208;
            long v209;
            long v213;
            long v215;
            long v216;
            long v218;
            long v221;
            long v225;
            long v227;
            long v232;
            long v233;
            long v239;
            long v241;
            long v244;
            long v245;
            long v249;
            long v251;
            long v258;
            long v263;
            long v272;
            long v274;
            long v284;
            long v289;
            long v291;
            long v293;
            long v295;
            long v301;
            long v305;
            long v311;
            long v315;
            long v317;
            long v321;
            long v322;
            Object[] v323 = new Object[6];

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_55:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v13 = arg0[2] instanceof Integer;
        if (v13 == 0) {
            // goto LABEL_55;
        }
        if (arg0[2] == 0) {
            // goto LABEL_129;
        }
        v16 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_129;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_130;
        }
        v20 = arg0[0] instanceof Long;
        if (v20 == 0) {
            // goto LABEL_130;
        }
        if (arg0[0] == 0) {
            // label LABEL_129:
            // label LABEL_130:
            return;
        }
        v23 = arg0[0].longValue();
        v27 = hm.db ^ v23;
        if (((int)(NativeSupport.raw(37863, v321))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v49.findStatic();
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v49;
            v77[1] = "\u00ef";
            v77[2] = v75;
            v321 = InternalUtil.invokeMethodHandle();
            v321 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v321);
            v321 = sub_46EF4360ED20(a1, 37863, v83);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v322 = v39.intValue();
        if (v322 == 0) {
            if (Object.class == 0) {
                // goto LABEL_93;
            }
            // goto LABEL_93;
            if (Long.class == 0) {
                // goto LABEL_93;
            }
            if (Long.class == 0) {
                // goto LABEL_93;
            }
            v88 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v89 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v27 ^ 0x23EE1727EA1C[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (Integer.class == 0) {
                // goto LABEL_93;
            }
            if (Integer.class == 0) {
                // goto LABEL_93;
            }
            v88 = env;
            v284 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
            if (v16 == 0) {
                // label LABEL_283:
                v289 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_93;
                v90 = NativeSupport.raw(a1);
                // label LABEL_94:
                v93 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_111:
                    // goto LABEL_266;
                }
                if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                    v165 = v90 instanceof Pl;
                    // label LABEL_192:
                    if (v165 == 0) {
                        // goto LABEL_266;
                    }
                    // goto LABEL_194;
                }
                if (((int)(NativeSupport.raw(37866, v321))) != 0) {
                    // label LABEL_97:
                    v96 = env;
                    v97 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v97[0] = v90;
                    v103 = Long.valueOf();
                    v97[1] = v103;
                    v104 = Long.valueOf();
                    v97[2] = v104;
                    v108 = InternalUtil.invokeSpread();
                    if (v108 != 0) {
                        Throw();
                    } else {
                        v291 = env;
                        if (NullPointerException.class == 0) {
                            v168 = NativeSupport.raw(a1);
                            // goto LABEL_190;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_165;
                    // goto LABEL_189;
                }
                // label LABEL_165:
                v168 = NativeSupport.exceptionOccurred();
                // label LABEL_190:
                v114 = env;
                if (Pl.class == 0) {
                    // goto LABEL_265;
                }
                v165 = NativeSupport.raw(a1, v168, Pl.class);
                // goto LABEL_192;
                v96 = env;
                if (Class.class == 0) {
                    // goto LABEL_189;
                }
                v171 = NativeSupport.raw(a1, 3, Class.class, 0);
                v96 = env;
                // label LABEL_189:
                v168 = NativeSupport.raw(a1);
                // goto LABEL_190;
                NativeSupport.raw(a1, v171, 2, v174);
                if (methodType == 0) {
                    // goto LABEL_165;
                }
                v178 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                v180 = env;
                if (self.findStatic == 0) {
                    v168 = NativeSupport.raw(a1);
                    // goto LABEL_190;
                }
                v315 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v167.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Pl.class == 0) {
                    // label LABEL_292:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_111;
                }
                v186 = env;
                v187 = NativeSupport.raw(a1, 3, Class.class, 0, v315, v178, MethodHandles.Lookup.class, v321);
                v186 = env;
                NativeSupport.raw(a1, v187, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_188;
                }
                v192 = env;
                if (Long.TYPE == 0) {
                    v198 = NativeSupport.raw(a1);
                    // goto LABEL_305;
                }
                v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v187[1] = v194;
                v187[2] = Long.TYPE;
                // label LABEL_188:
                // label LABEL_305:
                if ((v198 instanceof Pl) == 0) {
                    // goto LABEL_317;
                }
                // label LABEL_194:
                if (((int)(NativeSupport.raw(37869, v321))) != 0) {
                    // goto LABEL_195;
                }
                // label LABEL_211:
                v216 = NativeSupport.exceptionOccurred();
                // label LABEL_232:
                v114 = env;
                if (Pl.class == 0) {
                    // goto LABEL_265;
                }
                if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
                    // goto LABEL_266;
                }
                // label LABEL_235:
                if (((int)(NativeSupport.raw(37872, v321))) == 0) {
                    v249 = Object.lookup();
                    return;
                    v251 = new Class[3];
                    v251[0] = MethodHandles.Lookup.class;
                    v251[1] = String.class;
                    v251[2] = MethodType.class;
                    v258 = MethodType.methodType();
                    return;
                    v249.findStatic();
                    return;
                    v263 = new Class[3];
                    v263[0] = Object.class;
                    v263[1] = Long.TYPE;
                    v263[2] = Long.TYPE;
                    v272 = MethodType.methodType();
                    v274 = new Object[3];
                    v274[0] = v249;
                    v274[1] = "\u00ef";
                    v274[2] = v272;
                    v321 = InternalUtil.invokeMethodHandle();
                    v321 = InternalUtil.spreadOf();
                    v162 = NewGlobalRef(v321);
                    // label LABEL_264:
                    v321 = sub_46EF4360ED20(a1, 37872, v162);
                }
                // label LABEL_118:
                v116 = new Object[3];
                v116[0] = v216;
                v121 = Long.valueOf();
                v116[1] = v121;
                v122 = Long.valueOf();
                v116[2] = v122;
                v126 = InternalUtil.invokeSpread();
                if (v126 == 0) {
                    // goto LABEL_129;
                }
                v127 = env;
                // label LABEL_267:
                NativeSupport.raw(a1);
                return;
                v201 = env;
                if (Class.class == 0) {
                    // goto LABEL_231;
                }
                v218 = NativeSupport.raw(a1, 3, Class.class, 0);
                v201 = env;
                // label LABEL_231:
                v216 = NativeSupport.raw(a1);
                // goto LABEL_232;
                NativeSupport.raw(a1, v218, 2, v221);
                if (methodType == 0) {
                    // goto LABEL_211;
                }
                v225 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_211;
                }
                // goto LABEL_211;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_211;
                }
                v227 = env;
                if (self.findStatic == 0) {
                    v216 = NativeSupport.raw(a1);
                    // goto LABEL_232;
                }
                v317 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v215.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_211;
                }
                v232 = env;
                v233 = NativeSupport.raw(a1, 3, Class.class, 0, v317, v225, MethodHandles.Lookup.class);
                v232 = env;
                NativeSupport.raw(a1, v233, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_230:
                    v245 = NativeSupport.exceptionOccurred();
                    // goto LABEL_315;
                }
                v239 = env;
                if (Long.TYPE == 0) {
                    v245 = NativeSupport.raw(a1);
                    // goto LABEL_315;
                }
                v241 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v233[1] = v241;
                v233[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_230;
                }
                v244 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                v232 = env;
                v305 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
                v305[0] = v215;
                v305[1] = "\u00ef";
                v305[2] = v244;
                v321 = InternalUtil.invokeMethodHandle();
                v321 = InternalUtil.spreadOf();
                v311 = NewGlobalRef(v321);
                v321 = sub_46EF4360ED20(a1, 37869, v311);
                // label LABEL_195:
                v201 = env;
                v202 = NativeSupport.raw(a1, 3, Object.class, 0);
                v202[0] = v126;
                v208 = Long.valueOf();
                v202[1] = v208;
                v209 = Long.valueOf();
                v202[2] = v209;
                v213 = InternalUtil.invokeSpread();
                if (v213 != 0) {
                    Throw();
                } else {
                    v293 = env;
                    if (NullPointerException.class == 0) {
                        v216 = NativeSupport.raw(a1);
                        // goto LABEL_232;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_211;
                // goto LABEL_231;
                // goto LABEL_230;
                v245 = NativeSupport.raw(a1);
                // label LABEL_315:
                if ((v245 instanceof Pl) != 0) {
                    // goto LABEL_235;
                }
                // label LABEL_317:
                v127 = env;
                // goto LABEL_267;
                // goto LABEL_292;
                v186 = env;
                v295 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
                v295[0] = v167;
                v295[1] = "\u00ef";
                v295[2] = v197;
                v321 = InternalUtil.invokeMethodHandle();
                v321 = InternalUtil.spreadOf();
                v301 = NewGlobalRef(v321);
                v321 = sub_46EF4360ED20(a1, 37866, v301);
                // goto LABEL_97;
                // goto LABEL_188;
                v198 = NativeSupport.raw(a1);
                // goto LABEL_305;
            }
            v16[0] = /*value unresolved*/ null;
            if (0x26DDFD43F216D0FF != 0) {
                0x26DDFD43F216D0FF[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                if (hm.class == 0) {
                    // goto LABEL_93;
                }
                if (self.d == 0) {
                    // goto LABEL_93;
                }
                if (v245 != 0) {
                    v322 = v245.d(0x26DDFD43F216D0FF);
                    if (((int)v322) == 0) {
                        return;
                    }
                    // goto LABEL_41;
                    // goto LABEL_93;
                }
            }
            // goto LABEL_283;
            // label LABEL_93:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
            v90 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        // label LABEL_41:
        if (hm.class == 0) {
            // goto LABEL_114;
        }
        if (self.F == 0) {
            // goto LABEL_114;
        }
        if (self == 0) {
            v110 = env;
            if (NullPointerException.class == 0) {
                v111 = NativeSupport.raw(a1);
                // label LABEL_115:
                v114 = env;
                if ((NativeSupport.raw(a1, v111, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(37874, v321))) != 0) {
                        // goto LABEL_118;
                    }
                    v131 = Object.lookup();
                    return;
                    v133 = new Class[3];
                    v133[0] = MethodHandles.Lookup.class;
                    v133[1] = String.class;
                    v133[2] = MethodType.class;
                    v140 = MethodType.methodType();
                    return;
                    v131.findStatic();
                    return;
                    v145 = new Class[3];
                    v145[0] = Object.class;
                    v145[1] = Long.TYPE;
                    v145[2] = Long.TYPE;
                    v154 = MethodType.methodType();
                    v156 = new Object[3];
                    v156[0] = v131;
                    v156[1] = "\u00ef";
                    v156[2] = v154;
                    v321 = InternalUtil.invokeMethodHandle();
                    v321 = InternalUtil.spreadOf();
                    v162 = NewGlobalRef(v321);
                    // goto LABEL_264;
                }
                // label LABEL_266:
                v127 = env;
                // goto LABEL_267;
                // label LABEL_265:
                NativeSupport.raw(a1);
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_114:
            v111 = NativeSupport.exceptionOccurred();
            // goto LABEL_115;
        }
        v322 = v111.F(0x26DDFD43F216D0FF);
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        if (((int)v322) != 0) {
            if (self.fx != 0) {
                v322 = self.fx.add(arg0[1]);
                return;
            }
            // goto LABEL_129;
        }
    }

    // native EA: 0x46ef3a50b050  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean H(Object[] arg0) {
            byte v8;
            long v12;
            int v13;
            byte v15;
            int v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            int v35;
            long v38;
            long v39;
            long v45;
            long v46;
            long v50;
            long v54;
            long v55;
            long v61;
            long v62;
            long v66;
            long v69;
            long v72;
            long v74;
            long v75;
            long v78;
            long v81;
            long v83;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v115;
            long v116;
            long v120;
            double v122;
            long v123;
            long v128;
            long v130;
            long v137;
            long v145;
            long v151;
            long v154;
            long v156;
            long v162;
            long v163;
            long v165;
            long v166;
            long v169;
            long v174;
            long v175;
            long v181;
            long v182;
            long v186;
            long v188;
            long v189;
            byte v190;
            long v192;
            long v194;
            long v195;
            long v201;
            long v203;
            long v209;
            long v211;
            long v217;
            long v221;
            long v223;
            long v229;
            long v231;
            long v234;
            long v238;
            long v240;
            long v246;
            long v247;
            long v252;
            long v254;
            long v257;
            long v258;
            long v260;
            long v262;
            long v267;
            long v268;
            long v272;
            long v273;
            long v277;
            long v279;
            long v286;
            long v291;
            long v300;
            long v302;
            long v308;
            long v310;
            long v312;
            long v317;
            long v318;
            long v324;
            long v325;
            long v329;
            long v331;
            long v332;
            byte v335;
            long v337;
            long v343;
            long v347;
            long v349;
            long v352;
            long v355;
            long v357;
            long v363;
            long v365;
            long v371;
            long v374;
            long v376;
            long v382;
            long v384;
            long v391;
            long v393;
            long v399;
            long v400;
            long v405;
            long v407;
            long v410;
            long v412;
            long v418;
            long v421;
            long v426;
            long v427;
            long v431;
            long v433;
            long v435;
            long v442;
            long v447;
            long v456;
            long v458;
            long v464;
            long v466;
            long v471;
            long v472;
            long v477;
            long v478;
            long v479;
            long v482;
            long v483;
            long v487;
            long v488;
            long v494;
            long v495;
            long v499;
            long v501;
            long v502;
            long v504;
            long v507;
            long v511;
            long v513;
            long v519;
            long v520;
            long v525;
            long v527;
            long v530;
            long v531;
            long v535;
            long v536;
            long v542;
            long v543;
            long v547;
            long v549;
            long v550;
            long v552;
            long v555;
            long v559;
            long v561;
            long v567;
            long v568;
            long v573;
            long v575;
            long v578;
            long v579;
            long v582;
            long v587;
            long v588;
            long v592;
            long v594;
            long v596;
            long v603;
            long v608;
            long v617;
            long v619;
            long v625;
            long v628;
            long v630;
            long v632;
            long v638;
            long v642;
            long v648;
            long v656;
            long v657;
            long v662;
            long v667;
            long v669;
            long v672;
            long v673;
            long v679;
            long v682;
            long v685;
            long v687;
            double v695;
            Object[] v696 = new Object[6];
            long v697;
            long v699;
            long v701;

        if (arg0 == 0.0) {
            // goto LABEL_245;
        }
        if (arg0.length <= 0) {
            // goto LABEL_121;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_122:
            // goto LABEL_246;
        }
        if (arg0[0] == 0) {
            // goto LABEL_245;
        }
        v12 = arg0[0].longValue();
        arg0[0].longValue() = arg0;
        if (arg0 == 0.0) {
            // goto LABEL_245;
        }
        v13 = COERCE_DOUBLE(arg0).length;
        if ((((int)1) >= v13) || (((int)1) < 0)) {
            // label LABEL_121:
            // goto LABEL_246;
        }
        v15 = COERCE_DOUBLE(arg0)[0] instanceof Integer;
        if (v15 == 0) {
            // goto LABEL_122;
        }
        if ((COERCE_DOUBLE(arg0)[0]) == 0) {
            // label LABEL_245:
            // label LABEL_246:
            return false;
        }
        v17 = COERCE_DOUBLE(arg0)[0].intValue();
        v695 = COERCE_DOUBLE(hm.db);
        v21 = v695 ^ v12;
        v695 = 2.5430931893794394e-259;
        if (((int)(NativeSupport.raw(37878, v697))) == 0) {
            v128 = Object.lookup();
            return false;
            v130 = new Class[3];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v137 = MethodType.methodType();
            v128.findStatic();
            v145 = new Class[2];
            v151 = GetStaticObjectField(Long.class);
            v145[0] = v151;
            v145[1] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v128;
            v156[1] = "\u00ef";
            v156[2] = v154;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 37878, v162);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v695 = v33.intValue();
        v35 = (int)v695;
        if (v35 == 0) {
            // goto LABEL_430;
        }
        if (self == 0.0) {
            v165 = env;
            if (NullPointerException.class == 0) {
                v163 = NativeSupport.raw(a1);
                // goto LABEL_159;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
        }
        if (hm.class == 0) {
            // goto LABEL_150;
        }
        if (self.p == 0) {
            // goto LABEL_150;
        }
        v695 = COERCE_DOUBLE(COERCE_DOUBLE(self).p);
        if (NativeSupport.hasException()) {
            // label LABEL_153:
            v166 = NativeSupport.exceptionOccurred();
            // goto LABEL_154;
        }
        if (((int)(NativeSupport.raw(37880, v697))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_153;
            }
            if (lookup == 0) {
                // goto LABEL_153;
            }
            v192 = Object.lookup();
            // goto LABEL_153;
            v194 = env;
            v195 = NativeSupport.raw(a1, 3, Class.class, 0);
            v194 = env;
            NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
            v194 = env;
            NativeSupport.raw(a1, v195, 1, String.class);
            v194 = env;
            NativeSupport.raw(a1, v195, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_153;
            }
            v201 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            // goto LABEL_153;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_153;
            }
            v203 = env;
            if (self.findStatic == 0) {
                v166 = NativeSupport.raw(a1);
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v192.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            if (Boolean.class == 0) {
                // goto LABEL_153;
            }
            v209 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_284:
                v166 = NativeSupport.raw(a1);
                // label LABEL_154:
                v169 = env;
                if (Pl.class == 0) {
                    // goto LABEL_662;
                }
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v166), Pl.class)) == 0) {
                    if ((COERCE_DOUBLE(v166) instanceof Pl) == 0) {
                        // goto LABEL_664;
                    }
                    // label LABEL_232:
                    // label LABEL_233:
                    if (((int)(NativeSupport.raw(37883, v697))) == 0) {
                        v277 = Object.lookup();
                        return false;
                        v279 = new Class[3];
                        v279[0] = MethodHandles.Lookup.class;
                        v279[1] = String.class;
                        v279[2] = MethodType.class;
                        v286 = MethodType.methodType();
                        return false;
                        v277.findStatic();
                        return false;
                        v291 = new Class[3];
                        v291[0] = Object.class;
                        v291[1] = Long.TYPE;
                        v291[2] = Long.TYPE;
                        v300 = MethodType.methodType();
                        v302 = new Object[3];
                        v302[0] = v277;
                        v302[1] = "\u00ef";
                        v302[2] = v300;
                        v697 = InternalUtil.invokeMethodHandle();
                        v697 = InternalUtil.spreadOf();
                        v308 = NewGlobalRef(v697);
                        v697 = sub_46EF4360ED20(a1, 37883, v308);
                    }
                    v262 = new Object[3];
                    v262[0] = COERCE_DOUBLE(v166);
                    v267 = Long.valueOf();
                    v262[1] = v267;
                    v268 = Long.valueOf();
                    v262[2] = v268;
                    v272 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    // label LABEL_243:
                    if (v272 != 0.0) {
                        v273 = env;
                        // label LABEL_665:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // goto LABEL_245;
                }
                // goto LABEL_161;
            }
            v701 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v194 = env;
            v211 = NativeSupport.raw(a1, 3, Class.class, 0);
            v194 = env;
            NativeSupport.raw(a1, v211, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_153;
            }
            v209 = env;
            v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v211[1] = v217;
            v211[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_153;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            v194 = env;
            v223 = NativeSupport.raw(a1, 3, Object.class, 0, v211, v201);
            v223[0] = v192;
            v223[1] = "\u00ed";
            v223[2] = v221;
            if (InternalUtil.class == 0) {
                // goto LABEL_153;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_153;
            }
            v697 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_153;
            }
            v697 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            v229 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 37880, v229);
            // goto LABEL_39;
            // goto LABEL_278;
            // goto LABEL_284;
            // label LABEL_278:
            v166 = NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        // label LABEL_39:
        v38 = env;
        if (Object.class == 0) {
            v163 = NativeSupport.raw(a1);
            // label LABEL_159:
            v169 = env;
            if (Pl.class == 0) {
                // goto LABEL_662;
            }
            if ((NativeSupport.raw(a1, COERCE_DOUBLE(v163), Pl.class)) == 0) {
                v190 = COERCE_DOUBLE(v163) instanceof Pl;
                // label LABEL_231:
                if (v190 == 0) {
                    // goto LABEL_664;
                }
                // goto LABEL_232;
            }
            // label LABEL_161:
            if (((int)(NativeSupport.raw(37882, v697))) != 0) {
                // goto LABEL_162;
            }
            // label LABEL_178:
            v189 = NativeSupport.exceptionOccurred();
            // label LABEL_229:
            v260 = env;
            if (Pl.class == 0) {
                // goto LABEL_554;
            }
            v190 = NativeSupport.raw(a1, COERCE_DOUBLE(v189), Pl.class);
            // goto LABEL_231;
            v174 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v231 = NativeSupport.raw(a1, 3, Class.class, 0);
            v174 = env;
            // label LABEL_228:
            v189 = NativeSupport.raw(a1);
            // goto LABEL_229;
            NativeSupport.raw(a1, v231, 2, v234);
            if (methodType == 0) {
                // goto LABEL_178;
            }
            v238 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            // goto LABEL_178;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_178;
            }
            v240 = env;
            if (self.findStatic == 0) {
                v189 = NativeSupport.raw(a1);
                // goto LABEL_229;
            }
            v679 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v188.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (Pl.class == 0) {
                // goto LABEL_585;
            }
            v246 = env;
            v247 = NativeSupport.raw(a1, 3, Class.class, 0, v679, v238);
            v246 = env;
            NativeSupport.raw(a1, v247, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            v252 = env;
            if (Long.TYPE == 0) {
                v258 = NativeSupport.raw(a1);
                // goto LABEL_323;
            }
            v254 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v247[1] = v254;
            v247[2] = Long.TYPE;
            // label LABEL_227:
            // label LABEL_323:
            if ((v258 instanceof Pl) == 0) {
                // goto LABEL_652;
            }
            // goto LABEL_233;
            v246 = env;
            v337 = NativeSupport.raw(a1, 3, Object.class, 0, v247);
            v337[0] = v188;
            v337[1] = "\u00ef";
            v337[2] = v257;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v343 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 37882, v343);
            // label LABEL_162:
            v174 = env;
            v175 = NativeSupport.raw(a1, 3, Object.class, 0);
            v175[0] = COERCE_DOUBLE(v258);
            v181 = Long.valueOf();
            v175[1] = v181;
            v182 = Long.valueOf();
            v175[2] = v182;
            v186 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v186 == 0.0) {
                v310 = env;
                if (NullPointerException.class == 0) {
                    v189 = NativeSupport.raw(a1);
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // goto LABEL_178;
            // goto LABEL_228;
            // goto LABEL_227;
            v258 = NativeSupport.raw(a1);
            // goto LABEL_323;
        }
        v39 = NativeSupport.raw(a1, 3, Object.class, 0);
        v39[0] = COERCE_DOUBLE(v186);
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_150;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        v46 = Long.valueOf();
        v39[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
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
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        // label LABEL_150:
        v163 = NativeSupport.exceptionOccurred();
        // goto LABEL_159;
        v695 = (int)(v50.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (((int)v695) == 0) {
            return false;
        }
        if (self == 0.0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_311;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
        }
        if (hm.class == 0) {
            // goto LABEL_287;
        }
        if (self.p == 0) {
            // goto LABEL_287;
        }
        v695 = COERCE_DOUBLE(COERCE_DOUBLE(self).p);
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (((int)(NativeSupport.raw(37884, v697))) != 0) {
            // goto LABEL_58;
        }
        // label LABEL_287:
        v312 = NativeSupport.exceptionOccurred();
        // goto LABEL_288;
        v54 = env;
        if (Class.class == 0) {
            // goto LABEL_423;
        }
        v349 = NativeSupport.raw(a1, 3, Class.class, 0);
        v54 = env;
        // label LABEL_423:
        v312 = NativeSupport.raw(a1);
        // goto LABEL_288;
        NativeSupport.raw(a1, v349, 2, v352);
        if (methodType == 0) {
            // goto LABEL_287;
        }
        v355 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        // goto LABEL_287;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_287;
        }
        v357 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v699 = v347.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
            if (Double.class == 0) {
                // goto LABEL_287;
            }
            v363 = env;
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v54 = env;
            if (Class.class == 0) {
                // goto LABEL_423;
            }
            v365 = NativeSupport.raw(a1, 3, Class.class, 0);
            v54 = env;
            if (Object.class == 0) {
                // goto LABEL_423;
            }
            NativeSupport.raw(a1, v365, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_287;
            }
            v363 = env;
            v371 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v365[1] = v371;
            v365[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_287;
            }
            v374 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
            v54 = env;
            v376 = NativeSupport.raw(a1, 3, Object.class, 0, v365, v355);
            v376[0] = v347;
            v376[1] = "\u00ef";
            v376[2] = v374;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v382 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 37884, v382);
            // label LABEL_58:
            v54 = env;
            v55 = NativeSupport.raw(a1, 3, Object.class, 0);
            v55[0] = COERCE_DOUBLE(v695);
            v61 = Long.valueOf();
            v55[1] = v61;
            v62 = Long.valueOf();
            v55[2] = v62;
            v66 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (Double.class == 0) {
                // goto LABEL_120;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_120;
            }
            v695 = v66.doubleValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (self != 0.0) {
                // goto LABEL_74;
            }
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_311;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_74:
            if (hm.class == 0) {
                // goto LABEL_120;
            }
            if (self.a == 0) {
                // goto LABEL_120;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (((int)(NativeSupport.raw(37885, v697))) != 0) {
                // goto LABEL_107;
            }
            if (Object.class == 0) {
                // goto LABEL_120;
            }
            if (lookup == 0) {
                // goto LABEL_120;
            }
            v72 = Object.lookup();
            // goto LABEL_120;
            v74 = env;
            if (Class.class == 0) {
                // goto LABEL_427;
            }
            v75 = NativeSupport.raw(a1, 3, Class.class, 0);
            v74 = env;
            // label LABEL_427:
            v123 = NativeSupport.raw(a1);
            // label LABEL_312:
            v169 = env;
            if ((NativeSupport.raw(a1, COERCE_DOUBLE(v123), Pl.class)) == 0) {
                v335 = COERCE_DOUBLE(v123) instanceof Pl;
                // goto LABEL_382;
            }
            // label LABEL_290:
            if (((int)(NativeSupport.raw(37886, v697))) != 0) {
                // goto LABEL_291;
            }
            if (Object.class == 0) {
                // goto LABEL_310;
            }
            if (lookup == 0) {
                // goto LABEL_310;
            }
            v331 = Object.lookup();
            // goto LABEL_310;
            v317 = env;
            if (Class.class == 0) {
                // goto LABEL_379;
            }
            v384 = NativeSupport.raw(a1, 3, Class.class, 0);
            v317 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v384, 0, MethodHandles.Lookup.class);
            v317 = env;
            if (String.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v384, 1, String.class);
            v317 = env;
            if (MethodType.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v384, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_310;
            }
            v391 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            // goto LABEL_310;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_310;
            }
            v393 = env;
            if (self.findStatic == 0) {
                v332 = NativeSupport.raw(a1);
                // goto LABEL_380;
            }
            v682 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v331.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v399 = env;
            v400 = NativeSupport.raw(a1, 3, Class.class, 0, v682, v391);
            v399 = env;
            NativeSupport.raw(a1, v400, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            v405 = env;
            if (Long.TYPE == 0) {
                v418 = NativeSupport.raw(a1);
                // label LABEL_650:
                if ((v418 instanceof Pl) != 0) {
                    // goto LABEL_384;
                }
                // label LABEL_652:
                v273 = env;
                // goto LABEL_665;
            }
            v407 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v400[1] = v407;
            v400[2] = Long.TYPE;
            // label LABEL_378:
            // goto LABEL_650;
            v399 = env;
            v412 = NativeSupport.raw(a1, 3, Object.class, 0, v400);
            v412[0] = v331;
            v412[1] = "\u00ef";
            v412[2] = v410;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v672 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 37886, v672);
            // label LABEL_291:
            v317 = env;
            v318 = NativeSupport.raw(a1, 3, Object.class, 0);
            v318[0] = COERCE_DOUBLE(v418);
            if (Long.class == 0) {
                // goto LABEL_310;
            }
            if (Long.class == 0) {
                // goto LABEL_310;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_310;
            }
            v324 = Long.valueOf();
            v318[1] = v324;
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v325 = Long.valueOf();
            v318[2] = v325;
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_310;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_310;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_310;
            }
            v329 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            if (v329 != 0.0) {
                Throw();
                // label LABEL_310:
                v332 = NativeSupport.exceptionOccurred();
                // goto LABEL_380;
            }
            v669 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_310;
            v332 = NativeSupport.raw(a1);
            // label LABEL_380:
            v260 = env;
            v335 = NativeSupport.raw(a1, COERCE_DOUBLE(v332), Pl.class);
            // label LABEL_382:
            if (v335 != 0) {
                // goto LABEL_383;
            }
            // label LABEL_664:
            v273 = env;
            // goto LABEL_665;
            // label LABEL_554:
            NativeSupport.raw(a1);
            // goto LABEL_664;
            // label LABEL_379:
            v332 = NativeSupport.raw(a1);
            // goto LABEL_380;
            // goto LABEL_378;
            v418 = NativeSupport.raw(a1);
            // goto LABEL_650;
            // goto LABEL_585;
            // label LABEL_662:
            NativeSupport.raw(a1);
            // goto LABEL_663;
            NativeSupport.raw(a1, v75, 2, v78);
            if (methodType == 0) {
                // goto LABEL_120;
            }
            v81 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            // goto LABEL_120;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_120;
            }
            v83 = env;
            if (self.findStatic == 0) {
                v123 = NativeSupport.raw(a1);
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v699 = v72.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (Float.class == 0) {
                // goto LABEL_120;
            }
            v69 = env;
            if (Float.TYPE == 0) {
                // label LABEL_311:
                v123 = NativeSupport.raw(a1);
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v74 = env;
            if (Class.class == 0) {
                // goto LABEL_427;
            }
            v90 = NativeSupport.raw(a1, 3, Class.class, 0);
            v74 = env;
            if (Object.class == 0) {
                // goto LABEL_427;
            }
            NativeSupport.raw(a1, v90, 0, Object.class);
            v69 = env;
            v96 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v90[1] = v96;
            v90[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_120;
            }
            v99 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v74 = env;
            v101 = NativeSupport.raw(a1, 3, Object.class, 0, v90, v81);
            v101[0] = v72;
            v101[1] = "\u00ed";
            v101[2] = v99;
            if (InternalUtil.class == 0) {
                // goto LABEL_120;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_120;
            }
            v697 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_120;
            }
            v697 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v107 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 37885, v107);
            // label LABEL_107:
            v74 = env;
            v109 = NativeSupport.raw(a1, 3, Object.class, 0);
            v109[0] = 0xA26CD0256F9FC04;
            if (Long.class == 0) {
                // goto LABEL_120;
            }
            if (Long.class == 0) {
                // goto LABEL_120;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_120;
            }
            v115 = Long.valueOf();
            v109[1] = v115;
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v116 = Long.valueOf();
            v109[2] = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_120;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_120;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_120;
            }
            v120 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (Float.class == 0) {
                // goto LABEL_120;
            }
            if (self.floatValue == 0) {
                // goto LABEL_120;
            }
            v122 = v120.floatValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (((int)v122) < v329) {
                return false;
            }
            // label LABEL_430:
            if (self != 0.0) {
                // goto LABEL_670;
            }
            v482 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_588:
                v483 = NativeSupport.raw(a1);
                // label LABEL_459:
                v260 = env;
                if (Pl.class == 0) {
                    // goto LABEL_554;
                }
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v483), Pl.class)) == 0) {
                    // goto LABEL_664;
                }
                if (((int)(NativeSupport.raw(37889, v697))) != 0) {
                    // label LABEL_462:
                    v487 = env;
                    v488 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v488[0] = COERCE_DOUBLE(v483);
                    v494 = Long.valueOf();
                    v488[1] = v494;
                    v495 = Long.valueOf();
                    v488[2] = v495;
                    v499 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v499 == 0.0) {
                        v628 = env;
                        if (NullPointerException.class == 0) {
                            v502 = NativeSupport.raw(a1);
                            // goto LABEL_499;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    } else {
                        Throw();
                    }
                    // goto LABEL_478;
                    // goto LABEL_498;
                }
                // label LABEL_478:
                v502 = NativeSupport.exceptionOccurred();
                // label LABEL_499:
                v260 = env;
                if (Pl.class == 0) {
                    // goto LABEL_554;
                }
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v502), Pl.class)) == 0) {
                    // goto LABEL_664;
                }
                // label LABEL_501:
                // goto LABEL_502;
                v487 = env;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v504 = NativeSupport.raw(a1, 3, Class.class, 0);
                v487 = env;
                // label LABEL_498:
                v502 = NativeSupport.raw(a1);
                // goto LABEL_499;
                NativeSupport.raw(a1, v504, 2, v507);
                if (methodType == 0) {
                    // goto LABEL_478;
                }
                v511 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_478;
                }
                // goto LABEL_478;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_478;
                }
                v513 = env;
                if (self.findStatic == 0) {
                    v502 = NativeSupport.raw(a1);
                    // goto LABEL_499;
                }
                v685 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v501.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_478;
                }
                if (Pl.class == 0) {
                    // goto LABEL_585;
                }
                v519 = env;
                v520 = NativeSupport.raw(a1, 3, Class.class, 0, v685, v511);
                v519 = env;
                NativeSupport.raw(a1, v520, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_497;
                }
                v525 = env;
                if (Long.TYPE == 0) {
                    v531 = NativeSupport.raw(a1);
                    // goto LABEL_605;
                }
                v527 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v520[1] = v527;
                v520[2] = Long.TYPE;
                // label LABEL_497:
                // label LABEL_605:
                if ((v531 instanceof Pl) == 0) {
                    // goto LABEL_652;
                }
                // label LABEL_502:
                if (((int)(NativeSupport.raw(37894, v697))) != 0) {
                    // goto LABEL_503;
                }
                // label LABEL_519:
                v550 = NativeSupport.exceptionOccurred();
                // label LABEL_540:
                v260 = env;
                if (Pl.class == 0) {
                    // goto LABEL_554;
                }
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v550), Pl.class)) == 0) {
                    // goto LABEL_664;
                }
                // goto LABEL_542;
                v535 = env;
                if (Class.class == 0) {
                    // goto LABEL_539;
                }
                v552 = NativeSupport.raw(a1, 3, Class.class, 0);
                v535 = env;
                // label LABEL_539:
                v550 = NativeSupport.raw(a1);
                // goto LABEL_540;
                NativeSupport.raw(a1, v552, 2, v555);
                if (methodType == 0) {
                    // goto LABEL_519;
                }
                v559 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_519;
                }
                // goto LABEL_519;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_519;
                }
                v561 = env;
                if (self.findStatic == 0) {
                    v550 = NativeSupport.raw(a1);
                    // goto LABEL_540;
                }
                v687 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v549.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_519;
                }
                v567 = env;
                v568 = NativeSupport.raw(a1, 3, Class.class, 0, v687, v559);
                v567 = env;
                NativeSupport.raw(a1, v568, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_538;
                }
                v573 = env;
                if (Long.TYPE == 0) {
                    v579 = NativeSupport.raw(a1);
                    // goto LABEL_616;
                }
                v575 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v568[1] = v575;
                v568[2] = Long.TYPE;
                // label LABEL_538:
                // label LABEL_616:
                if ((v579 instanceof Pl) == 0) {
                    // goto LABEL_652;
                }
                // goto LABEL_543;
                v567 = env;
                v642 = NativeSupport.raw(a1, 3, Object.class, 0, v568);
                v642[0] = v549;
                v642[1] = "\u00ef";
                v642[2] = v578;
                v697 = InternalUtil.invokeMethodHandle();
                v697 = InternalUtil.spreadOf();
                v648 = NewGlobalRef(v697);
                v697 = sub_46EF4360ED20(a1, 37894, v648);
                // label LABEL_503:
                v535 = env;
                v536 = NativeSupport.raw(a1, 3, Object.class, 0);
                v536[0] = COERCE_DOUBLE(v579);
                v542 = Long.valueOf();
                v536[1] = v542;
                v543 = Long.valueOf();
                v536[2] = v543;
                v547 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v547 == 0.0) {
                    v630 = env;
                    if (NullPointerException.class == 0) {
                        v550 = NativeSupport.raw(a1);
                        // goto LABEL_540;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_519;
                // goto LABEL_539;
                // goto LABEL_538;
                v579 = NativeSupport.raw(a1);
                // goto LABEL_616;
                // label LABEL_585:
                NativeSupport.exceptionOccurred();
                // label LABEL_663:
                // goto LABEL_664;
                v519 = env;
                v632 = NativeSupport.raw(a1, 3, Object.class, 0, v520);
                v632[0] = v501;
                v632[1] = "\u00ef";
                v632[2] = v530;
                v697 = InternalUtil.invokeMethodHandle();
                v697 = InternalUtil.spreadOf();
                v638 = NewGlobalRef(v697);
                v697 = sub_46EF4360ED20(a1, 37889, v638);
                // goto LABEL_462;
                // goto LABEL_497;
                v531 = NativeSupport.raw(a1);
                // goto LABEL_605;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_670:
            if (hm.class == 0) {
                // goto LABEL_458;
            }
            if (self.fv == 0) {
                // goto LABEL_458;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_458;
            }
            v466 = v21 ^ 0x13AFB3C8C6E7;
            if (Object.class == 0) {
                // goto LABEL_458;
            }
            // goto LABEL_458;
            if (Long.class == 0) {
                // goto LABEL_458;
            }
            if (Long.class == 0) {
                // goto LABEL_458;
            }
            v471 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_583;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_458;
            }
            v472 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v21 ^ 0x13AFB3C8C6E7[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_458;
            }
            if (Integer.class == 0) {
                // goto LABEL_458;
            }
            if (Integer.class == 0) {
                // goto LABEL_458;
            }
            v471 = env;
            if (Integer.valueOf == 0) {
                // label LABEL_583:
                v483 = NativeSupport.raw(a1);
                // goto LABEL_459;
            }
            v477 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
            if (v17 == 0) {
                // goto LABEL_586;
            }
            v17[0] = /*value unresolved*/ null;
            v478 = 0xA26CD0256F9FC04.fv;
            v479 = 0xA26CD0256F9FC04.fv;
            if (0xA26CD0256F9FC04.fv != 0) {
                v479[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_458;
                }
                if (hm.class == 0) {
                    // goto LABEL_458;
                }
                if (self.d == 0) {
                    // goto LABEL_458;
                }
                if (v547 != 0.0) {
                    v695 = COERCE_DOUBLE(v547).d(0xA26CD0256F9FC04.fv);
                    if ((v35 == 0) || (((int)v695) != 0)) {
                        return false;
                    }
                    if (self != 0.0) {
                        // goto LABEL_671;
                    }
                    v667 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_667;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_671:
                    if (hm.class == 0) {
                        // goto LABEL_657;
                    }
                    if (self.f8 == 0) {
                        // goto LABEL_657;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_657;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_657;
                    }
                    // goto LABEL_657;
                    if (Long.class == 0) {
                        // goto LABEL_657;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_657;
                    }
                    v656 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_654;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_657;
                    }
                    v657 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                    v466[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_657;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_657;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_657;
                    }
                    v656 = env;
                    if (Integer.valueOf == 0) {
                        // label LABEL_654:
                        v673 = NativeSupport.raw(a1);
                        // goto LABEL_658;
                    }
                    v662 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
                    if (v17 == 0) {
                        // goto LABEL_655;
                    }
                    v17[0] = /*value unresolved*/ null;
                    if (self.f8 != 0) {
                        self.f8[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_657;
                        }
                        if (hm.class == 0) {
                            // goto LABEL_657;
                        }
                        if (self.d == 0) {
                            // goto LABEL_657;
                        }
                        if (self != 0.0) {
                            v695 = COERCE_DOUBLE(self).d(self.f8);
                            return false;
                            // goto LABEL_657;
                        }
                    }
                    // label LABEL_655:
                    v667 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_657;
                    // label LABEL_667:
                    v673 = NativeSupport.raw(a1);
                    // label LABEL_658:
                    v169 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_662;
                    }
                    if ((NativeSupport.raw(a1, COERCE_DOUBLE(v673), Pl.class)) == 0) {
                        if ((COERCE_DOUBLE(v673) instanceof Pl) == 0) {
                            // goto LABEL_664;
                        }
                        // label LABEL_542:
                        // label LABEL_543:
                        if (((int)(NativeSupport.raw(37896, v697))) == 0) {
                            v594 = Object.lookup();
                            return false;
                            v596 = new Class[3];
                            v596[0] = MethodHandles.Lookup.class;
                            v596[1] = String.class;
                            v596[2] = MethodType.class;
                            v603 = MethodType.methodType();
                            return false;
                            v594.findStatic();
                            return false;
                            v608 = new Class[3];
                            v608[0] = Object.class;
                            v608[1] = Long.TYPE;
                            v608[2] = Long.TYPE;
                            v617 = MethodType.methodType();
                            v619 = new Object[3];
                            v619[0] = v594;
                            v619[1] = "\u00ef";
                            v619[2] = v617;
                            v697 = InternalUtil.invokeMethodHandle();
                            v697 = InternalUtil.spreadOf();
                            v625 = NewGlobalRef(v697);
                            v697 = sub_46EF4360ED20(a1, 37896, v625);
                        }
                        v582 = new Object[3];
                        v582[0] = COERCE_DOUBLE(v673);
                        v587 = Long.valueOf();
                        v582[1] = v587;
                        v588 = Long.valueOf();
                        v582[2] = v588;
                        v592 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        // goto LABEL_243;
                    }
                    // goto LABEL_501;
                    // label LABEL_657:
                    v673 = NativeSupport.exceptionOccurred();
                    // goto LABEL_658;
                    // goto LABEL_458;
                }
            }
            // label LABEL_586:
            v482 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_458;
            // goto LABEL_588;
            // label LABEL_458:
            v483 = NativeSupport.exceptionOccurred();
            // goto LABEL_459;
            // goto LABEL_427;
            // goto LABEL_427;
            // goto LABEL_311;
            // label LABEL_120:
            v123 = NativeSupport.exceptionOccurred();
            // goto LABEL_312;
            // goto LABEL_287;
            // goto LABEL_423;
            // goto LABEL_287;
            // goto LABEL_423;
            v312 = NativeSupport.raw(a1);
        } else {
            v312 = NativeSupport.raw(a1);
        }
        // label LABEL_288:
        v169 = env;
        if (Pl.class == 0) {
            // goto LABEL_662;
        }
        if ((NativeSupport.raw(a1, COERCE_DOUBLE(v312), Pl.class)) != 0) {
            // goto LABEL_290;
        }
        if ((COERCE_DOUBLE(v312) instanceof Pl) == 0) {
            // goto LABEL_664;
        }
        // label LABEL_383:
        // label LABEL_384:
        if (((int)(NativeSupport.raw(37887, v697))) == 0) {
            v433 = Object.lookup();
            return false;
            v435 = new Class[3];
            v435[0] = MethodHandles.Lookup.class;
            v435[1] = String.class;
            v435[2] = MethodType.class;
            v442 = MethodType.methodType();
            return false;
            v433.findStatic();
            return false;
            v447 = new Class[3];
            v447[0] = Object.class;
            v447[1] = Long.TYPE;
            v447[2] = Long.TYPE;
            v456 = MethodType.methodType();
            v458 = new Object[3];
            v458[0] = v433;
            v458[1] = "\u00ef";
            v458[2] = v456;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v464 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 37887, v464);
        }
        v421 = new Object[3];
        v421[0] = COERCE_DOUBLE(v312);
        v426 = Long.valueOf();
        v421[1] = v426;
        v427 = Long.valueOf();
        v421[2] = v427;
        v431 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        // goto LABEL_243;
    }

    // native EA: 0x46ef3a512c60  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean d(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v28;
            long v29;
            long v33;
            boolean v37;
            byte v41;
            long v45;
            long v47;
            long v50;
            long v56;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v82;
            long v84;
            long v87;
            long v88;
            long v94;
            long v95;
            long v99;
            long v102;
            long v103;
            long v105;
            byte v108;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            long v125;
            long v131;
            long v132;
            long v136;
            long v139;
            long v142;
            long v146;
            long v148;
            long v153;
            long v154;
            long v159;
            long v161;
            long v164;
            long v165;
            long v166;
            long v168;
            long v170;
            long v172;
            long v179;
            long v181;
            long v185;
            long v190;
            long v194;
            long v196;
            long v202;
            long v204;
            long v205;
            long v211;
            long v212;
            long v216;
            long v219;
            long v222;
            long v227;
            long v228;
            long v232;
            long v233;
            long v237;
            long v239;
            long v246;
            long v251;
            long v260;
            long v262;
            long v268;
            long v272;
            long v273;
            long v275;
            long v282;
            long v284;
            long v290;
            long v292;
            long v298;
            long v301;
            long v303;
            long v309;
            long v313;
            long v315;
            long v322;
            long v327;
            long v336;
            long v338;
            long v345;
            long v351;
            long v355;
            long v357;
            long v364;
            long v372;
            long v379;
            long v382;
            long v384;
            long v390;
            long v392;
            long v394;
            long v402;
            long v403;
            long v404;
            long v405;
            long v407;

        v405 = 0;
        if (arg0 == 0) {
            // goto LABEL_236;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_237;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // label LABEL_8:
            // goto LABEL_237;
        }
        v405 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // label LABEL_56:
            // goto LABEL_8;
        }
        if (arg0[2] == 0) {
            // goto LABEL_236;
        }
        v404 = arg0[2].longValue();
        v20 = hm.db ^ v404;
        if (((int)(NativeSupport.raw(37899, v402))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v56 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "\u00ef";
            v73[2] = v71;
            v402 = InternalUtil.invokeMethodHandle();
            v402 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v402);
            v402 = sub_46EF4360ED20(a1, 37899, v79);
        }
        v22 = new Object[2];
        v28 = Long.valueOf();
        v22[0] = v28;
        v29 = Long.valueOf();
        v22[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v403 = v33.intValue();
        v404 = v403;
        if (v403 == 0) {
            // label LABEL_36:
            if (self == 0) {
            }
            v405 = 1;
            if ((((int)v405) >= arg0.length) || (((int)v405) < 0)) {
                // goto LABEL_6;
            }
            v404 = arg0[v405];
            v41 = v404 instanceof Integer;
            if (v41 != 0) {
                if (v404 == 0) {
                    // goto LABEL_236;
                }
                v404 = v404.intValue();
                if (self.f2 != 0) {
                    v403 = self.f2.B(v404);
                    return false;
                    if (((int)(NativeSupport.raw(37926, v402))) != 0) {
                        // label LABEL_203:
                        v204 = env;
                        v205 = NativeSupport.raw(a1, 4, Object.class, 0);
                        v205[0] = v403;
                        v205[1] = arg0[0];
                        v211 = Long.valueOf();
                        v205[2] = v211;
                        v212 = Long.valueOf();
                        v205[3] = v212;
                        v216 = InternalUtil.invokeSpread();
                        v403 = (int)(v216.booleanValue());
                        return false;
                        // goto LABEL_272;
                        // goto LABEL_301;
                    }
                    // label LABEL_272:
                    v273 = NativeSupport.exceptionOccurred();
                    // goto LABEL_302;
                    v204 = env;
                    v275 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v204 = env;
                    NativeSupport.raw(a1, v275, 0, MethodHandles.Lookup.class);
                    v204 = env;
                    NativeSupport.raw(a1, v275, 1, String.class);
                    v204 = env;
                    NativeSupport.raw(a1, v275, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_272;
                    }
                    v282 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_272;
                    }
                    // goto LABEL_272;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_272;
                    }
                    v284 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                        v272.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_272;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_272;
                        }
                        v290 = env;
                        v407 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v204 = env;
                        if (Class.class == 0) {
                            // goto LABEL_301;
                        }
                        v292 = NativeSupport.raw(a1, 4, Class.class, 0);
                        v204 = env;
                        if (Object.class == 0) {
                            // goto LABEL_301;
                        }
                        NativeSupport.raw(a1, v292, 0, Object.class);
                        v292[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_272;
                        }
                        v290 = env;
                        v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v292[2] = v298;
                        v292[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_272;
                        }
                        v301 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_272;
                        }
                        v204 = env;
                        v303 = NativeSupport.raw(a1, 3, Object.class, 0, v292, v282);
                        v303[0] = v272;
                        v303[1] = "\u00ed";
                        v303[2] = v301;
                        v402 = InternalUtil.invokeMethodHandle();
                        v402 = InternalUtil.spreadOf();
                        v309 = NewGlobalRef(v402);
                        v402 = sub_46EF4360ED20(a1, 37926, v309);
                        // goto LABEL_203;
                        // goto LABEL_272;
                        // goto LABEL_301;
                        v273 = NativeSupport.raw(a1);
                    } else {
                        v273 = NativeSupport.raw(a1);
                    }
                    // label LABEL_302:
                    v105 = env;
                    if ((NativeSupport.raw(a1, v273, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(37929, v402))) != 0) {
                            // goto LABEL_225;
                        }
                        v313 = Object.lookup();
                        return false;
                        v315 = new Class[3];
                        v315[0] = MethodHandles.Lookup.class;
                        v315[1] = String.class;
                        v315[2] = MethodType.class;
                        v322 = MethodType.methodType();
                        return false;
                        v313.findStatic();
                        return false;
                        v327 = new Class[3];
                        v327[0] = Object.class;
                        v327[1] = Long.TYPE;
                        v327[2] = Long.TYPE;
                        v336 = MethodType.methodType();
                        v338 = new Object[3];
                        v338[0] = v313;
                        v338[1] = "\u00ef";
                        v338[2] = v336;
                        v402 = InternalUtil.invokeMethodHandle();
                        v402 = InternalUtil.spreadOf();
                        v268 = NewGlobalRef(v402);
                        // goto LABEL_268;
                    }
                    // label LABEL_334:
                    v233 = env;
                    // goto LABEL_335;
                    // label LABEL_333:
                    NativeSupport.raw(a1);
                    // goto LABEL_334;
                    // label LABEL_301:
                    v273 = NativeSupport.raw(a1);
                    // goto LABEL_302;
                }
                // label LABEL_236:
                // label LABEL_237:
                return false;
                return false;
            }
            // goto LABEL_56;
        }
        // goto LABEL_32;
        v81 = env;
        if (NullPointerException.class == 0) {
            v82 = NativeSupport.raw(a1);
            v84 = env;
            if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
                v108 = v82 instanceof Pl;
                // label LABEL_222:
                if (v108 == 0) {
                    // goto LABEL_334;
                }
                // goto LABEL_223;
            }
            // goto LABEL_88;
            // label LABEL_117:
            NativeSupport.raw(a1);
            // goto LABEL_118;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_32:
        v37 = v273.f2 == 0;
        if (!v37) {
            // goto LABEL_36;
        }
        if (self == 0) {
            v168 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_377;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
        }
        if (hm.class == 0) {
            // goto LABEL_110;
        }
        if (self.p == 0) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (((int)(NativeSupport.raw(37904, v402))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v170 = Object.lookup();
            // goto LABEL_110;
            v111 = env;
            if (Class.class == 0) {
                // goto LABEL_378;
            }
            v172 = NativeSupport.raw(a1, 3, Class.class, 0);
            v111 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_378;
            }
            NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
            v111 = env;
            if (String.class == 0) {
                // goto LABEL_378;
            }
            NativeSupport.raw(a1, v172, 1, String.class);
            v111 = env;
            if (MethodType.class == 0) {
                // goto LABEL_378;
            }
            NativeSupport.raw(a1, v172, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v179 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v181 = env;
            if (self.findStatic == 0) {
                // goto LABEL_379;
            }
            v394 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v170.findStatic();
            // goto LABEL_110;
            v111 = env;
            if (Class.class == 0) {
                // goto LABEL_378;
            }
            v185 = NativeSupport.raw(a1, 3, Class.class, 0, v394, v179, MethodHandles.Lookup.class, v402);
            v111 = env;
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            NativeSupport.raw(a1, v185, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_110;
            }
            v168 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_377;
            }
            v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v185[1] = v190;
            v185[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v111 = env;
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            v196 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
            v196[0] = v170;
            v196[1] = "\u00ed";
            v196[2] = v194;
            if (InternalUtil.class == 0) {
                // goto LABEL_110;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_110;
            }
            v402 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_110;
            }
            v402 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v202 = NewGlobalRef(v402);
            v402 = sub_46EF4360ED20(a1, 37904, v202);
        }
        v111 = env;
        if (Object.class == 0) {
            // goto LABEL_378;
        }
        v112 = NativeSupport.raw(a1, 3, Object.class, 0);
        v112[0] = self.p;
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v118 = Long.valueOf();
        v112[1] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v119 = Long.valueOf();
        v112[2] = v119;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_110;
        }
        v123 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (((int)(NativeSupport.raw(37906, v402))) != 0) {
            // goto LABEL_136;
        }
        if (Object.class == 0) {
            // goto LABEL_110;
        }
        if (lookup == 0) {
            // goto LABEL_110;
        }
        v355 = Object.lookup();
        // goto LABEL_110;
        v111 = env;
        if (Class.class == 0) {
            // goto LABEL_378;
        }
        v357 = NativeSupport.raw(a1, 3, Class.class, 0);
        v111 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v357, 0, MethodHandles.Lookup.class);
        v111 = env;
        if (String.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v357, 1, String.class);
        v111 = env;
        if (MethodType.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v357, 2, MethodType.class);
        // label LABEL_110:
        v103 = NativeSupport.exceptionOccurred();
        // label LABEL_111:
        v105 = env;
        if (Pl.class == 0) {
            // goto LABEL_333;
        }
        if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
            // goto LABEL_334;
        }
        // goto LABEL_223;
        v181 = env;
        NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
        v407 = v355.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (Boolean.class == 0) {
            // goto LABEL_110;
        }
        v168 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v111 = env;
        if (Class.class == 0) {
            // goto LABEL_378;
        }
        v372 = NativeSupport.raw(a1, 4, Class.class, 0);
        v111 = env;
        if (Object.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v372, 0, Object.class);
        v372[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        v168 = env;
        v379 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v372[2] = v379;
        v372[3] = Long.TYPE;
        v382 = MethodType.class.method();
        v111 = env;
        if (Object.class == 0) {
            // goto LABEL_378;
        }
        v384 = NativeSupport.raw(a1, 3, Object.class, 0, v372, v364);
        v384[0] = v355;
        v384[1] = "\u00ed";
        v384[2] = v382;
        v402 = InternalUtil.invokeMethodHandle();
        v402 = InternalUtil.spreadOf();
        v390 = NewGlobalRef(v402);
        v402 = sub_46EF4360ED20(a1, 37906, v390);
        // label LABEL_136:
        v111 = env;
        v125 = NativeSupport.raw(a1, 4, Object.class, 0, v112);
        v125[0] = v123;
        v125[1] = arg0[0];
        v131 = Long.valueOf();
        v125[2] = v131;
        v132 = Long.valueOf();
        v125[3] = v132;
        v136 = InternalUtil.invokeSpread();
        v403 = (int)(v136.booleanValue());
        return false;
        // goto LABEL_110;
        // label LABEL_378:
        v103 = NativeSupport.raw(a1);
        // goto LABEL_111;
        // goto LABEL_110;
        // label LABEL_377:
        v103 = NativeSupport.raw(a1);
        // goto LABEL_111;
        // label LABEL_379:
        v103 = NativeSupport.raw(a1);
        // goto LABEL_111;
        v82 = NativeSupport.exceptionOccurred();
        v84 = env;
        if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
            if ((v82 instanceof Pl) == 0) {
                // goto LABEL_334;
            }
            // label LABEL_223:
            // goto LABEL_224;
        }
        // label LABEL_88:
        if (((int)(NativeSupport.raw(37902, v402))) != 0) {
            // goto LABEL_89;
        }
        if (Object.class == 0) {
            // goto LABEL_219;
        }
        if (lookup == 0) {
            // goto LABEL_219;
        }
        v102 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        // goto LABEL_219;
        v87 = env;
        if (Class.class == 0) {
            // goto LABEL_169;
        }
        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
        v87 = env;
        // label LABEL_169:
        v166 = NativeSupport.raw(a1);
        // label LABEL_220:
        v105 = env;
        if (Pl.class == 0) {
            // goto LABEL_333;
        }
        v108 = NativeSupport.raw(a1, v166, Pl.class);
        // goto LABEL_222;
        NativeSupport.raw(a1, v139, 2, v142);
        if (methodType == 0) {
            // goto LABEL_219;
        }
        v146 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        // label LABEL_219:
        v166 = NativeSupport.exceptionOccurred();
        // goto LABEL_220;
        v148 = env;
        if (self.findStatic == 0) {
            v166 = NativeSupport.raw(a1);
            // goto LABEL_220;
        }
        v392 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
        v102.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v153 = env;
        v154 = NativeSupport.raw(a1, 3, Class.class, 0, v392, v146, v142, v402);
        v153 = env;
        NativeSupport.raw(a1, v154, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_168;
        }
        v159 = env;
        if (Long.TYPE == 0) {
            v165 = NativeSupport.raw(a1);
            // goto LABEL_345;
        }
        v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v154[1] = v161;
        v154[2] = Long.TYPE;
        // label LABEL_168:
        // label LABEL_345:
        if ((v165 instanceof Pl) == 0) {
            v233 = env;
            // goto LABEL_335;
        }
        // label LABEL_224:
        if (((int)(NativeSupport.raw(37908, v402))) != 0) {
            // label LABEL_225:
            v222 = new Object[3];
            v222[0] = v165;
            v227 = Long.valueOf();
            v222[1] = v227;
            v228 = Long.valueOf();
            v222[2] = v228;
            v232 = InternalUtil.invokeSpread();
            if (v232 != 0) {
                v233 = env;
                // label LABEL_335:
                NativeSupport.raw(a1);
                return false;
            }
            // goto LABEL_236;
        }
        v237 = Object.lookup();
        v239 = new Class[3];
        v239[0] = MethodHandles.Lookup.class;
        v239[1] = String.class;
        v239[2] = MethodType.class;
        v246 = MethodType.methodType();
        v237.findStatic();
        v251 = new Class[3];
        v251[0] = Object.class;
        v251[1] = Long.TYPE;
        v251[2] = Long.TYPE;
        v260 = MethodType.methodType();
        v262 = new Object[3];
        v262[0] = v237;
        v262[1] = "\u00ef";
        v262[2] = v260;
        v402 = InternalUtil.invokeMethodHandle();
        v402 = InternalUtil.spreadOf();
        v268 = NewGlobalRef(v402);
        // label LABEL_268:
        v402 = sub_46EF4360ED20(a1, 37908, v268);
        // goto LABEL_225;
        v153 = env;
        v345 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
        v345[0] = v102;
        v345[1] = "\u00ef";
        v345[2] = v164;
        v402 = InternalUtil.invokeMethodHandle();
        v402 = InternalUtil.spreadOf();
        v351 = NewGlobalRef(v402);
        v402 = sub_46EF4360ED20(a1, 37902, v351);
        // label LABEL_89:
        v87 = env;
        v88 = NativeSupport.raw(a1, 3, Object.class, 0);
        v88[0] = v232;
        v94 = Long.valueOf();
        v88[1] = v94;
        v95 = Long.valueOf();
        v88[2] = v95;
        v99 = InternalUtil.invokeSpread();
        if (v99 != 0) {
            Throw();
        } else {
            v219 = env;
            if (NullPointerException.class == 0) {
                v166 = NativeSupport.raw(a1);
                // goto LABEL_220;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_219;
        // goto LABEL_169;
        // goto LABEL_168;
        v165 = NativeSupport.raw(a1);
        // goto LABEL_345;
        NativeSupport.exceptionOccurred();
        // label LABEL_118:
        // goto LABEL_334;
        // goto LABEL_117;
    }

    // native EA: 0x46ef3a517480  (([Ljava/lang/Object;)I)
    // lift confidence: medium
    private int K(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v33;
            long v35;
            long v38;
            long v44;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v68;
            long v69;

        if (arg0 == 0) {
            // label LABEL_30:
            // goto LABEL_33;
        }
        if (arg0.length <= 0) {
        } else {
            v8 = arg0[0] instanceof Long;
            if (v8 != 0) {
                if (arg0[0] != 0) {
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(37907, v69))) == 0) {
                        v33 = Object.lookup();
                        return 0;
                        v35 = new Class[3];
                        v38 = env;
                        NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
                        v35[1] = String.class;
                        v35[2] = MethodType.class;
                        v44 = MethodType.methodType();
                        v68 = v33.findStatic();
                        return 0;
                        v47 = new Class[2];
                        v53 = GetStaticObjectField(Long.class);
                        v47[0] = v53;
                        v47[1] = Long.TYPE;
                        v56 = MethodType.methodType();
                        v58 = new Object[3];
                        v58[0] = v33;
                        v58[1] = "\u00ef";
                        v58[2] = v56;
                        v69 = InternalUtil.invokeMethodHandle();
                        v69 = InternalUtil.spreadOf();
                        v64 = NewGlobalRef(v69);
                        v69 = sub_46EF4360ED20(a1, 37907, v64);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    if (v25 != 0) {
                        v25.m();
                        return 0;
                    }
                }
                // goto LABEL_30;
            }
        }
        // label LABEL_33:
    }

    // native EA: 0x46ef3a518040  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean b(Object[] arg0) {
            byte v8;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            int v35;
            long v39;
            long v46;
            long v48;
            long v51;
            long v57;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v86;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v102;
            long v103;
            long v105;
            long v112;
            long v114;
            long v120;
            long v121;
            long v126;
            long v128;
            long v131;
            long v132;
            long v134;
            long v140;
            long v141;
            long v145;
            long v148;
            long v150;
            long v152;
            long v155;
            long v159;
            long v167;
            long v173;
            long v176;
            long v178;
            long v184;
            long v188;
            long v193;
            long v194;
            long v198;
            long v199;
            long v203;
            long v205;
            long v212;
            long v217;
            long v226;
            long v228;
            long v234;
            long v236;
            long v242;
            long v245;
            long v251;
            long v252;
            long v253;
            long v254;

        v253.m256i_i64[0] = arg0;
        v253.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_183;
        }
        if (arg0.length <= 0) {
            // label LABEL_44:
            // goto LABEL_184;
        }
        v253.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_46:
            // goto LABEL_184;
        }
        if (v253.m256i_i64[0] == 0) {
            // goto LABEL_183;
        }
        v253.m256i_i64[0] = v253.m256i_i64[0].longValue();
        v253.m256i_i64[0] = arg0;
        v253.m256i_i32[2] = 1;
        if ((v253.m256i_i32[2] >= arg0.length) || (v253.m256i_i32[2] < 0)) {
            // goto LABEL_44;
        }
        v253.m256i_i64[0] = arg0[length];
        if ((v253.m256i_i64[0] instanceof CEs) == 0) {
            // goto LABEL_46;
        }
        v19 = hm.db ^ v253.m256i_i64[0];
        v253.m256i_i64[1] = 0x63CC2D9DD04F;
        v253.m256i_i64[0] = v19;
        if (((int)(NativeSupport.raw(37909, v251))) == 0) {
            v46 = Object.lookup();
            return false;
            v48 = new Class[3];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v57 = MethodType.methodType();
            v46.findStatic();
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v46;
            v74[1] = "\u00ef";
            v74[2] = v72;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 37909, v80);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v252 = v31.intValue();
        v253.m256i_i64[0] = v19 ^ 0x63CC2D9DD04F;
        v253.m256i_i64[1] = v253.m256i_i64[0];
        v253.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_77;
        }
        v253.m256i_i64[2] = new Object[v253.m256i_u32[4]];
        if (v253.m256i_i64[2] == 0) {
            // goto LABEL_77;
        }
        *(v253.m256i_u64[2]) = *(v253.m256i_u64[1]);
        v35 = *(v253.m256i_u64[2]);
        v253.m256i_i64[1] = v253.m256i_i64[3];
        v253.m256i_i64[2] = v253.m256i_i64[3];
        v254 = 1;
        v253.m256i_i64[3] = v254;
        if (v253.m256i_i64[1] == 0) {
            // goto LABEL_75;
        }
        *((v35) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        *(v253.m256i_u64[1]) = *v253.m256i_i8;
        v253.m256i_i64[0] = v253.m256i_i64[2];
        *(v253.m256i_u64[2]) = *(v253.m256i_u64[1]);
        v253.m256i_i64[1] = v253.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_77;
        }
        if (Long.class == 0) {
            // goto LABEL_77;
        }
        v39 = env;
        if (Long.valueOf == 0) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_78;
        }
        v253.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v253.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v253.m256i_i32[6] = 0;
        v253.m256i_i64[2] = v253.m256i_i64[3];
        v253.m256i_i64[3] = v253.m256i_i64[2];
        v253.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (hm.class == 0) {
            // goto LABEL_77;
        }
        if (self.e == 0) {
            // goto LABEL_77;
        }
        if (self == 0) {
            // label LABEL_75:
            v82 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_77;
            v83 = NativeSupport.raw(a1);
            // label LABEL_78:
            v86 = env;
            if (Pl.class == 0) {
                // goto LABEL_187;
            }
            if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
                // goto LABEL_188;
            }
            v253.m256i_i64[0] = 0x77A0C8BF48EF8182;
            v253.m256i_i64[1] = v19;
            if (((int)(NativeSupport.raw(37910, v251))) != 0) {
                // goto LABEL_81;
            }
            if (Object.class == 0) {
                // goto LABEL_97;
            }
            if (lookup == 0) {
                // goto LABEL_97;
            }
            v102 = Object.lookup();
            // goto LABEL_97;
            v88 = env;
            if (Class.class == 0) {
                // goto LABEL_167;
            }
            v105 = NativeSupport.raw(a1, 3, Class.class, 0);
            v88 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
            v88 = env;
            if (String.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, v105, 1, String.class);
            v88 = env;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, v105, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_97;
            }
            v112 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            // goto LABEL_97;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_97;
            }
            v114 = env;
            if (self.findStatic == 0) {
                // goto LABEL_218;
            }
            v245 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v102.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_188;
            }
            v120 = env;
            v121 = NativeSupport.raw(a1, 3, Class.class, 0, v245, v112, MethodHandles.Lookup.class, v251);
            v120 = env;
            NativeSupport.raw(a1, v121, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            v126 = env;
            if (Long.TYPE == 0) {
                v132 = NativeSupport.raw(a1);
                // goto LABEL_229;
            }
            v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v121[1] = v128;
            v121[2] = Long.TYPE;
            // label LABEL_117:
            // label LABEL_229:
            if ((v132 instanceof Pl) == 0) {
                v199 = env;
                // goto LABEL_189;
            }
            // label LABEL_171:
            v253.m256i_i64[0] = 0x77A0C8BF48EF8182;
            v253.m256i_i64[1] = v19;
            if (((int)(NativeSupport.raw(37912, v251))) == 0) {
                v203 = Object.lookup();
                return false;
                v205 = new Class[3];
                v205[0] = MethodHandles.Lookup.class;
                v205[1] = String.class;
                v205[2] = MethodType.class;
                v212 = MethodType.methodType();
                return false;
                v203.findStatic();
                return false;
                v217 = new Class[3];
                v217[0] = Object.class;
                v217[1] = Long.TYPE;
                v217[2] = Long.TYPE;
                v226 = MethodType.methodType();
                v228 = new Object[3];
                v228[0] = v203;
                v228[1] = "\u00ef";
                v228[2] = v226;
                v251 = InternalUtil.invokeMethodHandle();
                v251 = InternalUtil.spreadOf();
                v234 = NewGlobalRef(v251);
                v251 = sub_46EF4360ED20(a1, 37912, v234);
            }
            v188 = new Object[3];
            v188[0] = v132;
            v193 = Long.valueOf();
            v188[1] = v193;
            v194 = Long.valueOf();
            v188[2] = v194;
            v198 = InternalUtil.invokeSpread();
            if (v198 != 0) {
                v199 = env;
                // label LABEL_189:
                NativeSupport.raw(a1);
                return false;
            }
            // goto LABEL_183;
            v120 = env;
            v236 = NativeSupport.raw(a1, 3, Object.class, 0, v121);
            v236[0] = v102;
            v236[1] = "\u00ef";
            v236[2] = v131;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v242 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 37910, v242);
            // label LABEL_81:
            v88 = env;
            if (Object.class == 0) {
                // goto LABEL_167;
            }
            v89 = NativeSupport.raw(a1, 3, Object.class, 0);
            v89[0] = v198;
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_97;
            }
            v95 = Long.valueOf();
            v89[1] = v95;
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v96 = Long.valueOf();
            v89[2] = v96;
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_97;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_97;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_97;
            }
            v100 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (v100 != 0) {
                Throw();
                // goto LABEL_97;
            }
            v148 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_97;
            // label LABEL_219:
            v103 = NativeSupport.raw(a1);
            // label LABEL_168:
            v86 = env;
            if ((NativeSupport.raw(a1, v103, Pl.class)) != 0) {
                // goto LABEL_171;
            }
            // label LABEL_188:
            v199 = env;
            // goto LABEL_189;
            // label LABEL_187:
            NativeSupport.raw(a1);
            // goto LABEL_188;
            // goto LABEL_117;
            v132 = NativeSupport.raw(a1);
            // goto LABEL_229;
        }
        v252 = v103.e(v253);
        if (NativeSupport.hasException()) {
            // label LABEL_77:
            v83 = NativeSupport.exceptionOccurred();
            // goto LABEL_78;
        }
        if ((v252 == 0) && (((int)v252) == 0)) {
            v253.m256i_i64[0] = 0x77A1D47F9F86DA1E;
            v253.m256i_i64[1] = v19;
            if (((int)(NativeSupport.raw(37911, v251))) != 0) {
                // goto LABEL_121;
            }
            // label LABEL_97:
            v103 = NativeSupport.exceptionOccurred();
            // goto LABEL_168;
            v88 = env;
            if (Class.class == 0) {
                // goto LABEL_167;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v88 = env;
            // label LABEL_167:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_168;
            NativeSupport.raw(a1, v152, 2, v155);
            if (methodType == 0) {
                // goto LABEL_97;
            }
            v159 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            // goto LABEL_97;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_97;
            }
            v114 = env;
            NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v150.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (Boolean.class == 0) {
                // goto LABEL_97;
            }
            v148 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v88 = env;
            if (Class.class == 0) {
                // goto LABEL_167;
            }
            v167 = NativeSupport.raw(a1, 3, Class.class, 0);
            v88 = env;
            if (Object.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, v167, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            v148 = env;
            v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v167[1] = v173;
            v167[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_97;
            }
            v176 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v88 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0, v167, v159);
            v178[0] = v150;
            v178[1] = "\u00ef";
            v178[2] = v176;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 37911, v184);
            // label LABEL_121:
            v88 = env;
            v134 = NativeSupport.raw(a1, 3, Object.class, 0);
            v134[0] = v253.m256i_i64[0];
            v140 = Long.valueOf();
            v134[1] = v140;
            v141 = Long.valueOf();
            v134[2] = v141;
            v145 = InternalUtil.invokeSpread();
            v252 = (int)(v145.booleanValue());
            return false;
            // goto LABEL_97;
            // goto LABEL_167;
            // goto LABEL_97;
            // goto LABEL_167;
            // goto LABEL_219;
            // label LABEL_218:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_168;
        }
    }

    // native EA: 0x46ef3a51ac10  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean e(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v32;
            long v33;
            long v38;
            long v40;
            long v43;
            long v48;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v76;
            long v77;
            long v83;
            long v84;
            long v88;
            int v90;
            long v92;
            long v94;
            long v100;
            long v104;
            long v110;
            long v115;
            long v119;
            long v121;
            long v127;
            long v130;
            long v132;
            long v133;
            long v139;
            long v140;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v159;
            long v161;
            long v166;
            long v167;
            long v172;
            long v174;
            long v178;
            long v179;
            long v180;
            long v182;
            int v183;
            long v185;
            long v191;
            long v192;
            long v196;
            long v200;
            long v204;
            long v206;
            byte v208;
            long v210;
            long v216;
            long v219;
            long v221;
            long v228;
            long v233;
            long v238;
            long v241;
            long v243;
            long v249;
            long v252;
            long v258;
            long v259;
            long v263;
            long v268;
            long v270;
            long v277;
            long v282;
            long v285;
            long v293;
            long v295;
            long v301;
            long v304;
            long v306;
            long v311;
            long v312;
            long v313;

        if (arg0 == 0) {
            // goto LABEL_241;
        }
        if (arg0.length <= 0) {
            // goto LABEL_242;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_242;
        }
        if (arg0[0] == 0) {
            // label LABEL_241:
            // label LABEL_242:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(37914, v311))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v48 = MethodType.methodType();
            v38.findStatic();
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "\u00ef";
            v66[2] = v64;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 37914, v72);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (arg0.length <= 1) {
            // goto LABEL_26;
        }
        v32 = env;
        if (CEs.class == 0) {
            // goto LABEL_106;
        }
        if ((NativeSupport.raw(a1, arg0[1], CEs.class)) == 0) {
            // label LABEL_26:
            v32 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_28:
            v33 = NativeSupport.exceptionOccurred();
            // goto LABEL_107;
            // goto LABEL_106;
        }
        if (((int)(NativeSupport.raw(37915, v311))) != 0) {
            // goto LABEL_61;
        }
        if (Object.class == 0) {
            // goto LABEL_28;
        }
        if (lookup == 0) {
            // goto LABEL_28;
        }
        v92 = Object.lookup();
        // goto LABEL_28;
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_125;
        }
        v94 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
        v76 = env;
        if (String.class == 0) {
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, v94, 1, String.class);
        v76 = env;
        if (MethodType.class == 0) {
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, v94, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_28;
        }
        v100 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (hm.class == 0) {
            // goto LABEL_28;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_28;
        }
        v104 = env;
        if (self.findStatic == 0) {
            v33 = NativeSupport.raw(a1);
            // label LABEL_107:
            v130 = env;
            if (Pl.class == 0) {
                // label LABEL_245:
                NativeSupport.raw(a1);
                // goto LABEL_246;
            }
            if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                // label LABEL_109:
                if (((int)(NativeSupport.raw(37916, v311))) != 0) {
                    // goto LABEL_110;
                }
                if (Object.class == 0) {
                    // goto LABEL_124;
                }
                if (lookup == 0) {
                    // goto LABEL_124;
                }
                v150 = Object.lookup();
                // goto LABEL_124;
                v132 = env;
                if (Class.class == 0) {
                    // goto LABEL_225;
                }
                v152 = NativeSupport.raw(a1, 3, Class.class, 0);
                v132 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
                v132 = env;
                if (String.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v152, 1, String.class);
                v132 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v152, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_124;
                }
                v159 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                // goto LABEL_124;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_124;
                }
                v161 = env;
                v304 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v150.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_124:
                    v148 = NativeSupport.exceptionOccurred();
                    // goto LABEL_226;
                }
                if (Pl.class == 0) {
                    v180 = NativeSupport.exceptionOccurred();
                    // label LABEL_240:
                    v263 = env;
                    // label LABEL_247:
                    NativeSupport.raw(a1, v180);
                    return false;
                }
                v166 = env;
                v167 = NativeSupport.raw(a1, 3, Class.class, 0, v304, v159);
                v166 = env;
                NativeSupport.raw(a1, v167, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_144;
                }
                v172 = env;
                if (Long.TYPE == 0) {
                    v179 = NativeSupport.raw(a1);
                    // goto LABEL_197;
                }
                v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v167[1] = v174;
                v167[2] = Long.TYPE;
                // label LABEL_144:
                // label LABEL_197:
                v208 = v179 instanceof Pl;
                // goto LABEL_228;
                v166 = env;
                v210 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
                v210[0] = v150;
                v210[1] = "\u00ef";
                v210[2] = v178;
                v311 = InternalUtil.invokeMethodHandle();
                v311 = InternalUtil.spreadOf();
                v216 = NewGlobalRef(v311);
                v311 = sub_46EF4360ED20(a1, 37916, v216);
                // label LABEL_110:
                v132 = env;
                v133 = NativeSupport.raw(a1, 3, Object.class, 0);
                v133[0] = v179;
                if (Long.class == 0) {
                    // goto LABEL_124;
                }
                if (Long.class == 0) {
                    // goto LABEL_124;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_124;
                }
                v139 = Long.valueOf();
                v133[1] = v139;
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                v140 = Long.valueOf();
                v133[2] = v140;
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_124;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_124;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_124;
                }
                v144 = InternalUtil.invokeSpread();
                v146 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_120:
                    v148 = NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_124;
                }
                if (v144 != 0) {
                    Throw(v144);
                    // goto LABEL_124;
                }
                // goto LABEL_178;
                // label LABEL_225:
                v148 = NativeSupport.raw(a1);
                // goto LABEL_226;
                // goto LABEL_144;
                v179 = NativeSupport.raw(a1);
                // goto LABEL_197;
                // label LABEL_276:
                v148 = NativeSupport.raw(a1);
                // goto LABEL_226;
            }
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
        v92.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Integer.class == 0) {
            // goto LABEL_28;
        }
        v32 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_106:
            v33 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v313 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_125;
        }
        v110 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        if (Object.class == 0) {
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, v110, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        v32 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_106;
        }
        v115 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v110[1] = v115;
        v110[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_28;
        }
        v119 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v76 = env;
        if (Object.class == 0) {
            // goto LABEL_125;
        }
        v121 = NativeSupport.raw(a1, 3, Object.class, 0, v110, v100);
        v121[0] = v92;
        v121[1] = "\u00ed";
        v121[2] = v119;
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_28;
        }
        v311 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_28;
        }
        v311 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v127 = NewGlobalRef(v311);
        v311 = sub_46EF4360ED20(a1, 37915, v127);
        // label LABEL_61:
        v76 = env;
        if (Object.class == 0) {
            // label LABEL_125:
            v33 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v77 = NativeSupport.raw(a1, 3, Object.class, 0);
        v77[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_28;
        }
        v83 = Long.valueOf();
        v77[1] = v83;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v84 = Long.valueOf();
        v77[2] = v84;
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
        v88 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Integer.class == 0) {
            // goto LABEL_28;
        }
        if (self.intValue == 0) {
            // goto LABEL_28;
        }
        v90 = v88.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (v27 != 0) {
            return false;
        }
        if (self == 0) {
            v182 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
        }
        if (hm.class == 0) {
            // label LABEL_182:
            v204 = NativeSupport.exceptionOccurred();
            // label LABEL_185:
            v206 = env;
            if ((NativeSupport.raw(a1, v204, Pl.class)) == 0) {
                v208 = v204 instanceof Pl;
                // goto LABEL_228;
            }
            // goto LABEL_109;
            NativeSupport.raw(a1);
            // label LABEL_246:
            v263 = env;
            // goto LABEL_247;
        }
        v182 = env;
        if (self.ft == 0) {
            // label LABEL_184:
            v204 = NativeSupport.raw(a1);
            // goto LABEL_185;
        }
        v183 = NativeSupport.raw(a1, self, self.ft);
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (v90 != v183) {
            return false;
        }
        if (((int)(NativeSupport.raw(37917, v311))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_124;
            }
            if (lookup == 0) {
                // goto LABEL_124;
            }
            v219 = Object.lookup();
            // goto LABEL_124;
            v132 = env;
            if (Class.class == 0) {
                // goto LABEL_225;
            }
            v221 = NativeSupport.raw(a1, 3, Class.class, 0);
            v132 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_225;
            }
            NativeSupport.raw(a1, v221, 0, MethodHandles.Lookup.class);
            v132 = env;
            if (String.class == 0) {
                // goto LABEL_225;
            }
            NativeSupport.raw(a1, v221, 1, String.class);
            v132 = env;
            if (MethodType.class == 0) {
                // goto LABEL_225;
            }
            NativeSupport.raw(a1, v221, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_124;
            }
            v228 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            // goto LABEL_124;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_124;
            }
            v161 = env;
            if (self.findStatic == 0) {
                // goto LABEL_276;
            }
            v306 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            v312 = v219.findStatic();
            // goto LABEL_124;
            v132 = env;
            if (Class.class == 0) {
                // goto LABEL_225;
            }
            v233 = NativeSupport.raw(a1, 2, Class.class, 0, v306, v228);
            if (Long.class == 0) {
                // goto LABEL_124;
            }
            v200 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_277;
            }
            v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v233[0] = v238;
            v233[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_124;
            }
            v241 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            v132 = env;
            if (Object.class == 0) {
                // goto LABEL_225;
            }
            v243 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
            v243[0] = v219;
            v243[1] = "\u00ef";
            v243[2] = v241;
            if (InternalUtil.class == 0) {
                // goto LABEL_124;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_124;
            }
            v311 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_124;
            }
            v311 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            v249 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 37917, v249);
        }
        v132 = env;
        if (Object.class == 0) {
            // goto LABEL_225;
        }
        v185 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_124;
        }
        if (Long.class == 0) {
            // goto LABEL_124;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_124;
        }
        v191 = Long.valueOf();
        v185[0] = v191;
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        v192 = Long.valueOf();
        v185[1] = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_124;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_124;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_124;
        }
        v196 = InternalUtil.invokeSpread();
        v146 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_124;
        }
        if (dh.class == 0) {
            // goto LABEL_124;
        }
        if (self.m == 0) {
            // goto LABEL_124;
        }
        if (v196 == 0) {
            // label LABEL_178:
            v200 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_124;
            // goto LABEL_277;
        }
        v196.m();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        // label LABEL_174:
        if (hm.class == 0) {
            // goto LABEL_124;
        }
        v200 = env;
        NativeSupport.raw(a1, self, self.ff);
        return false;
        // goto LABEL_124;
        // goto LABEL_277;
        v200 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        // goto LABEL_174;
        // label LABEL_277:
        v148 = NativeSupport.raw(a1);
        // label LABEL_226:
        v130 = env;
        if (Pl.class == 0) {
            // goto LABEL_245;
        }
        v208 = NativeSupport.raw(a1, v148, Pl.class);
        // label LABEL_228:
        if (v208 == 0) {
            // goto LABEL_246;
        }
        if (((int)(NativeSupport.raw(37918, v311))) == 0) {
            v268 = Object.lookup();
            return false;
            v270 = new Class[3];
            v270[0] = MethodHandles.Lookup.class;
            v270[1] = String.class;
            v270[2] = MethodType.class;
            v277 = MethodType.methodType();
            return false;
            v268.findStatic();
            return false;
            v282 = new Class[3];
            v285 = env;
            NativeSupport.raw(a1, v282, 0, Object.class);
            v282[1] = Long.TYPE;
            v282[2] = Long.TYPE;
            v293 = MethodType.methodType();
            v295 = new Object[3];
            v295[0] = v268;
            v295[1] = "\u00ef";
            v295[2] = v293;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v301 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 37918, v301);
        }
        v252 = new Object[3];
        v252[0] = v148;
        v258 = Long.valueOf();
        v252[1] = v258;
        v259 = Long.valueOf();
        v252[2] = v259;
        v180 = InternalUtil.invokeSpread();
        if (v180 != 0) {
            // goto LABEL_240;
        }
        // goto LABEL_241;
    }

    // native EA: 0x46ef3a51dfe0  (([Ljava/lang/Object;)La/xq;)
    // lift confidence: low
    private xq d(Object[] arg0) {
            long v9;
            long v11;
            byte v13;
            double v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v57;
            long v62;
            int v63;
            int v64;
            double v65;
            boolean v66;
            long v69;
            long v71;
            long v78;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v107;
            long v113;
            long v118;
            long v124;
            long v127;
            long v129;
            long v133;
            long v135;
            long v137;
            long v143;
            long v151;
            long v159;
            long v162;
            long v164;
            long v168;
            long v171;
            long v176;
            long v177;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v196;
            long v201;
            long v210;
            long v212;
            long v218;
            long v220;
            long v223;
            long v225;
            long v230;
            long v231;
            long v240;
            long v249;
            long v251;
            long v257;
            double v259;
            int v260;
            double v261;
            long v264;
            long v266;
            long v270;
            long v272;
            long v279;
            long v284;
            long v293;
            long v295;
            long v301;
            long v306;
            long v307;
            long v311;
            long v313;
            long v315;
            long v322;
            long v327;
            long v336;
            long v338;
            long v344;
            long v346;
            long v351;
            long v352;
            long v355;
            long v357;
            long v359;
            long v366;
            long v371;
            long v379;
            long v381;
            long v385;
            long v387;
            long v392;
            long v393;
            long v396;
            long v398;
            long v400;
            long v407;
            long v412;
            long v421;
            long v423;
            long v427;
            long v429;
            long v434;
            long v435;
            long v438;
            long v440;
            long v442;
            long v449;
            long v454;
            long v463;
            long v465;
            long v469;
            long v471;
            long v476;
            long v477;
            long v480;
            long v482;
            long v484;
            long v491;
            long v496;
            long v506;
            long v508;
            long v512;
            long v514;
            long v519;
            long v520;
            long v523;
            long v525;
            long v527;
            long v534;
            long v542;
            long v551;
            long v553;
            long v557;
            long v559;
            long v564;
            long v565;
            long v569;
            long v571;
            int v572;
            long v574;
            long v576;
            long v577;
            long v584;
            long v586;
            long v590;
            long v594;
            long v596;
            long v599;
            long v601;
            long v607;
            long v609;
            long v615;
            long v616;
            long v620;
            long v621;
            long v623;
            long v625;
            long v627;
            long v634;
            long v642;
            long v651;
            long v653;
            long v659;
            long v661;
            long v666;
            long v667;
            long v670;
            long v673;
            long v675;
            long v682;
            long v690;
            long v699;
            long v701;
            long v705;
            long v707;
            long v712;
            long v713;
            long v717;
            long v723;
            long v725;
            long v732;
            long v737;
            long v750;
            long v752;
            long v758;
            long v760;
            long v764;
            long v769;
            long v770;
            long v774;
            long v776;
            long v778;
            long v780;
            long v787;
            long v792;
            long v801;
            long v803;
            long v809;
            long v811;
            long v816;
            long v817;
            long v821;
            long v828;
            long v830;
            long v837;
            long v842;
            long v851;
            long v853;
            long v859;
            long v861;
            long v866;
            long v867;
            long v871;
            long v872;
            long v889;
            long v900;
            long v901;
            double v902;
            double v903;
            double v904;
            double v906;
            long v907;
            long v911;
            long v912;

        v904 = 1;
        if (arg0 == 0.0) {
            // label LABEL_57:
            // goto LABEL_58;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_58;
        }
        v9 = COERCE_DOUBLE(arg0[1]);
        if ((v9 instanceof CEs) == 0) {
            // label LABEL_62:
            // label LABEL_58:
            // goto LABEL_59;
        }
        v904 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v11 = COERCE_DOUBLE(arg0[0]);
        v13 = v11 instanceof Long;
        if (v13 == 0) {
            // goto LABEL_62;
        }
        if (v11 == 0.0) {
            // goto LABEL_57;
        }
        v903 = COERCE_DOUBLE(v11.longValue());
        v902 = COERCE_DOUBLE(hm.db);
        v20 = v902 ^ v903;
        v902 = 7.491887186234381e37;
        if (((int)(NativeSupport.raw(37920, v900))) == 0) {
            v69 = Object.lookup();
            return null;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v78 = MethodType.methodType();
            v69.findStatic();
            v86 = new Class[2];
            v92 = GetStaticObjectField(Long.class);
            v86[0] = v92;
            v86[1] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v69;
            v97[1] = "\u00ef";
            v97[2] = v95;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37920, v103);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v902 = v32.intValue();
        v904 = 9.29886723574857e37;
        if (((int)(NativeSupport.raw(37921, v900))) == 0) {
            v105 = Object.lookup();
            return null;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v113 = MethodType.methodType();
            return null;
            v911 = v105.findStatic();
            return null;
            v118 = new Class[2];
            v124 = GetStaticObjectField(Long.class);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v105;
            v129[1] = "\u00c4";
            v129[2] = v127;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37921, v133);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (((int)(NativeSupport.raw(37922, v900))) == 0) {
            v135 = Object.lookup();
            return null;
            v137 = new Class[3];
            v137[0] = MethodHandles.Lookup.class;
            v137[1] = String.class;
            v137[2] = MethodType.class;
            v143 = MethodType.methodType();
            return null;
            v135.findStatic();
            v151 = new Class[4];
            v151[0] = Object.class;
            v151[1] = Object.class;
            v159 = GetStaticObjectField(Long.class);
            v151[2] = v159;
            v151[3] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v135;
            v164[1] = "\u00ed";
            v164[2] = v162;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37922, v168);
        }
        v47 = new Object[4];
        v47[0] = COERCE_DOUBLE(v9);
        v47[1] = COERCE_DOUBLE(v45);
        v52 = Long.valueOf();
        v47[2] = v52;
        v53 = Long.valueOf();
        v47[3] = v53;
        v57 = InternalUtil.invokeSpread();
        v903 = v57.doubleValue();
        v904 = 0.0;
        v903 = Math.clamp(v903);
        v62.m128d_f64[0] = 1.0 - v903;
        v63 = (int)v902;
        v903 = 0.0;
        if (v62.m128d_f64[0] <= 0.0) {
            if (v62.m128d_f64[0] < 0.0) {
                if (((int)v902) != 0) {
                    return null;
                }
                v65 = 0.7;
                // goto LABEL_155;
            }
            v64 = (LOBYTE((_mm_cmpneq_sd((__m128d)0LL, v62).m128d_f64)[0])) & 1;
        }
        v903 = (int)v902;
        v66 = ((int)v902) == 0;
        if (((int)v902) != 0) {
            if (v64 == 0) {
                return null;
            }
            if (self == 0.0) {
            }
            v902 = COERCE_DOUBLE(self).fI;
            v64 = (int)v902;
        }
        v65 = dbl_46EF43BC4080[v64 == 0];
        // label LABEL_155:
        LOBYTE(MethodType.methodType) = v66;
        v903 = 8.14701105572908e37;
        if (((int)(NativeSupport.raw(37941, v900))) == 0) {
            v223 = Object.lookup();
            return null;
            v225 = new Class[3];
            v225[0] = MethodHandles.Lookup.class;
            v225[1] = String.class;
            v225[2] = MethodType.class;
            v230 = COERCE_DOUBLE(MethodType.methodType);
            if (v230 == 0.0) {
                return null;
            }
            v231 = MethodType.class.method();
            return null;
            v911 = v223.findStatic();
            v240 = new Class[3];
            v240[0] = Object.class;
            v240[1] = Long.TYPE;
            v240[2] = Long.TYPE;
            v249 = MethodType.class.method();
            v251 = new Object[3];
            v251[0] = v223;
            v251[1] = "\u00ed";
            v251[2] = v249;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v257 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37941, v257);
        }
        v171 = new Object[3];
        v171[0] = COERCE_DOUBLE(v9);
        v176 = Long.valueOf();
        v171[1] = v176;
        v177 = Long.valueOf();
        v171[2] = v177;
        v181 = InternalUtil.invokeSpread();
        v902 = (int)(v181.booleanValue());
        v911 = (int)v902;
        if (((int)v902) == 0) {
            v259 = 0.0;
            v261 = 0.0;
            if (MethodType.methodType == 0) {
                // goto LABEL_294;
            }
            // goto LABEL_291;
        }
        v902 = 0.4;
        v903 = v62.m128d_f64[0] * 0.4;
        v902 = sub_46EF4360F6C0(a1);
        if (NativeSupport.hasException()) {
            v183 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v185 = env;
            if ((NativeSupport.raw(a1, v183, Pl.class)) != 0) {
                v903 = 1.150725887655809e38;
                if (((int)(NativeSupport.raw(37944, v900))) != 0) {
                    // label LABEL_200:
                    v220 = new Object[3];
                    v220[0] = COERCE_DOUBLE(v183);
                    // label LABEL_280:
                    v306 = Long.valueOf();
                    v220[1] = v306;
                    v307 = Long.valueOf();
                    v220[2] = v307;
                    v311 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v311 == 0.0) {
                        // goto LABEL_59;
                    }
                    // goto LABEL_780;
                }
                v187 = Object.lookup();
                v189 = new Class[3];
                v189[0] = MethodHandles.Lookup.class;
                v189[1] = String.class;
                v189[2] = MethodType.class;
                v196 = MethodType.methodType();
                v187.findStatic();
                v201 = new Class[3];
                v201[0] = Object.class;
                v201[1] = Long.TYPE;
                v201[2] = Long.TYPE;
                v210 = MethodType.methodType();
                v212 = new Object[3];
                v212[0] = v187;
                v212[1] = "\u00ef";
                v212[2] = v210;
                v900 = InternalUtil.invokeMethodHandle();
                v900 = InternalUtil.spreadOf();
                v218 = NewGlobalRef(v900);
                v900 = sub_46EF4360ED20(a1, 37944, v218);
                // goto LABEL_200;
                return null;
            }
            // label LABEL_786:
            v872 = env;
            // goto LABEL_787;
            // label LABEL_785:
            NativeSupport.raw(a1);
            // goto LABEL_786;
        }
        v903 = v63;
        // label LABEL_292:
        v902 = 0.4;
        v904 = 0.5 * v62.m128d_f64[0];
        v903 = (0.5 * v62.m128d_f64[0]) + (v311 * 0.5);
        v902 = sub_46EF4360F6C0(a1);
        // label LABEL_294:
        v903 = 8.256952576387896e37;
        if (((int)(NativeSupport.raw(37949, v900))) == 0) {
            v313 = Object.lookup();
            return null;
            v315 = new Class[3];
            v315[0] = MethodHandles.Lookup.class;
            v315[1] = String.class;
            v315[2] = MethodType.class;
            v322 = MethodType.methodType();
            return null;
            v901 = v313.findStatic();
            return null;
            v327 = new Class[3];
            v327[0] = Object.class;
            v327[1] = Long.TYPE;
            v327[2] = Long.TYPE;
            v336 = MethodType.methodType();
            v338 = new Object[3];
            v338[0] = v313;
            v338[1] = "\u00ed";
            v338[2] = v336;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v344 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37949, v344);
        }
        v346 = new Object[3];
        v346[0] = COERCE_DOUBLE(v9);
        v351 = Long.valueOf();
        v346[1] = v351;
        v352 = Long.valueOf();
        v346[2] = v352;
        v355 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v903 = 7.7501223279489775e37;
        if (((int)(NativeSupport.raw(37951, v900))) == 0) {
            v357 = Object.lookup();
            return null;
            v359 = new Class[3];
            v359[0] = MethodHandles.Lookup.class;
            v359[1] = String.class;
            v359[2] = MethodType.class;
            v366 = MethodType.methodType();
            return null;
            v230 = COERCE_DOUBLE(v357.findStatic());
            return null;
            v371 = new Class[2];
            v371[0] = Long.TYPE;
            v371[1] = Long.TYPE;
            v379 = MethodType.methodType();
            v381 = new Object[3];
            v381[0] = v357;
            v381[1] = "\u00c4";
            v381[2] = v379;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v385 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37951, v385);
        }
        v387 = new Object[2];
        v392 = Long.valueOf();
        v387[0] = v392;
        v393 = Long.valueOf();
        v387[1] = v393;
        v396 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v904 = 8.940049424391107e37;
        if (((int)(NativeSupport.raw(37953, v900))) == 0) {
            v398 = Object.lookup();
            return null;
            v400 = new Class[3];
            v400[0] = MethodHandles.Lookup.class;
            v400[1] = String.class;
            v400[2] = MethodType.class;
            v407 = MethodType.methodType();
            return null;
            v230 = COERCE_DOUBLE(v398.findStatic());
            return null;
            v412 = new Class[3];
            v412[0] = Object.class;
            v412[1] = Long.TYPE;
            v412[2] = Long.TYPE;
            v421 = MethodType.methodType();
            v423 = new Object[3];
            v423[0] = v398;
            v423[1] = "\u00ed";
            v423[2] = v421;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v427 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37953, v427);
        }
        v429 = new Object[3];
        v429[0] = COERCE_DOUBLE(v396);
        v434 = Long.valueOf();
        v429[1] = v434;
        v435 = Long.valueOf();
        v429[2] = v435;
        v438 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v904 = 6.697707822690226e37;
        if (((int)(NativeSupport.raw(37955, v900))) == 0) {
            v440 = Object.lookup();
            return null;
            v442 = new Class[3];
            v442[0] = MethodHandles.Lookup.class;
            v442[1] = String.class;
            v442[2] = MethodType.class;
            v449 = MethodType.methodType();
            return null;
            v230 = COERCE_DOUBLE(v440.findStatic());
            return null;
            v454 = new Class[3];
            v454[0] = Object.class;
            v454[1] = Long.TYPE;
            v454[2] = Long.TYPE;
            v463 = MethodType.methodType();
            v465 = new Object[3];
            v465[0] = v440;
            v465[1] = "\u00ed";
            v465[2] = v463;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v469 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37955, v469);
        }
        v471 = new Object[3];
        v471[0] = COERCE_DOUBLE(v438);
        v476 = Long.valueOf();
        v471[1] = v476;
        v477 = Long.valueOf();
        v471[2] = v477;
        v480 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v904 = 1.0613505700977746e38;
        if (((int)(NativeSupport.raw(37956, v900))) == 0) {
            v482 = Object.lookup();
            return null;
            v484 = new Class[3];
            v484[0] = MethodHandles.Lookup.class;
            v484[1] = String.class;
            v484[2] = MethodType.class;
            v491 = MethodType.methodType();
            return null;
            v230 = COERCE_DOUBLE(v482.findStatic());
            return null;
            v496 = new Class[4];
            v496[0] = Object.class;
            v496[1] = Object.class;
            v496[2] = Long.TYPE;
            v496[3] = Long.TYPE;
            v506 = MethodType.methodType();
            v508 = new Object[3];
            v508[0] = v482;
            v508[1] = "\u00ed";
            v508[2] = v506;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v512 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37956, v512);
        }
        v514 = new Object[4];
        v514[0] = COERCE_DOUBLE(v355);
        v514[1] = COERCE_DOUBLE(v480);
        v519 = Long.valueOf();
        v514[2] = v519;
        v520 = Long.valueOf();
        v514[3] = v520;
        v523 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v230 = v523;
        v903 = 9.641817363623458e37;
        if (((int)(NativeSupport.raw(37959, v900))) == 0) {
            v525 = Object.lookup();
            return null;
            v527 = new Class[3];
            v527[0] = MethodHandles.Lookup.class;
            v527[1] = String.class;
            v527[2] = MethodType.class;
            v534 = MethodType.methodType();
            return null;
            v912 = v525.findStatic();
            v542 = new Class[3];
            v542[0] = Object.class;
            v542[1] = Long.TYPE;
            v542[2] = Long.TYPE;
            v551 = MethodType.methodType();
            v553 = new Object[3];
            v553[0] = v525;
            v553[1] = "\u00ed";
            v553[2] = v551;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v557 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37959, v557);
        }
        v559 = new Object[3];
        v559[0] = COERCE_DOUBLE(v523);
        v564 = Long.valueOf();
        v559[1] = v564;
        v565 = Long.valueOf();
        v559[2] = v565;
        v569 = InternalUtil.invokeSpread();
        v902 = v569.doubleValue();
        v571.m128d_f64[0] = v902;
        v903 = 0.0001;
        if (v902 <= 0.0001) {
            if (v902 < 0.0001) {
                v902 = 7.101998231426682e37;
                if (((int)(NativeSupport.raw(37960, v900))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_560;
                    }
                    if (lookup == 0) {
                        // goto LABEL_560;
                    }
                    v574 = Object.lookup();
                    // goto LABEL_560;
                    v576 = env;
                    if (Class.class == 0) {
                        // goto LABEL_738;
                    }
                    v577 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v576 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_738;
                    }
                    NativeSupport.raw(a1, v577, 0, MethodHandles.Lookup.class);
                    v576 = env;
                    if (String.class == 0) {
                        // goto LABEL_738;
                    }
                    NativeSupport.raw(a1, v577, 1, String.class);
                    v576 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_738;
                    }
                    NativeSupport.raw(a1, v577, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_560;
                    }
                    v584 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    // goto LABEL_560;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_560;
                    }
                    v586 = env;
                    if (self.findStatic == 0) {
                        v621 = COERCE_DOUBLE(NativeSupport.raw(a1));
                        // goto LABEL_739;
                    }
                    v889 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                    v901 = v574.findStatic();
                    // label LABEL_560:
                    v621 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                    // label LABEL_739:
                    v185 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_785;
                    }
                    if ((NativeSupport.raw(a1, COERCE_DOUBLE(v621), Pl.class)) == 0) {
                        // goto LABEL_786;
                    }
                    v903 = 1.150725887655809e38;
                    if (((int)(NativeSupport.raw(37961, v900))) == 0) {
                        v828 = Object.lookup();
                        return null;
                        v830 = new Class[3];
                        v830[0] = MethodHandles.Lookup.class;
                        v830[1] = String.class;
                        v830[2] = MethodType.class;
                        v837 = MethodType.methodType();
                        return null;
                        v828.findStatic();
                        return null;
                        v842 = new Class[3];
                        v842[0] = Object.class;
                        v842[1] = Long.TYPE;
                        v842[2] = Long.TYPE;
                        v851 = MethodType.methodType();
                        v853 = new Object[3];
                        v853[0] = v828;
                        v853[1] = "\u00ef";
                        v853[2] = v851;
                        v900 = InternalUtil.invokeMethodHandle();
                        v900 = InternalUtil.spreadOf();
                        v859 = NewGlobalRef(v900);
                        v900 = sub_46EF4360ED20(a1, 37961, v859);
                    }
                    v861 = new Object[3];
                    v861[0] = COERCE_DOUBLE(v621);
                    v866 = Long.valueOf();
                    v861[1] = v866;
                    v867 = Long.valueOf();
                    v861[2] = v867;
                    v871 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v871 != 0.0) {
                        // label LABEL_780:
                        v872 = env;
                        // label LABEL_787:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_781:
                    // label LABEL_59:
                    return null;
                    v576 = env;
                    if (Class.class == 0) {
                        // goto LABEL_738;
                    }
                    v590 = NativeSupport.raw(a1, 2, Class.class, 0, v889, v584);
                    if (Long.class == 0) {
                        // goto LABEL_560;
                    }
                    v594 = env;
                    if (Long.TYPE == 0) {
                        v621 = COERCE_DOUBLE(NativeSupport.raw(a1));
                        // goto LABEL_739;
                    }
                    v596 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v590[0] = v596;
                    v590[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_560;
                    }
                    v599 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    v576 = env;
                    if (Object.class == 0) {
                        // goto LABEL_738;
                    }
                    v601 = NativeSupport.raw(a1, 3, Object.class, 0, v590);
                    v601[0] = v574;
                    v601[1] = "\u00c4";
                    v601[2] = v599;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_560;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_560;
                    }
                    v900 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_560;
                    }
                    v900 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    v607 = NewGlobalRef(v900);
                    v900 = sub_46EF4360ED20(a1, 37960, v607);
                }
                v576 = env;
                v609 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_560;
                }
                if (Long.class == 0) {
                    // goto LABEL_560;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_560;
                }
                v615 = Long.valueOf();
                v609[0] = v615;
                if (NativeSupport.hasException()) {
                    // goto LABEL_560;
                }
                v616 = Long.valueOf();
                v609[1] = v616;
                if (NativeSupport.hasException()) {
                    // goto LABEL_560;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_560;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_560;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_560;
                }
                v620 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (NativeSupport.hasException()) {
                    // goto LABEL_560;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_560;
                }
                // goto LABEL_692;
                // label LABEL_738:
                v621 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_739;
            }
            v572 = (LOBYTE((_mm_cmpneq_sd((__m128d)0x3F1A36E2EB1C432DuLL, v571).m128d_f64)[0])) & 1;
        }
        v902 = v572;
        v623 = COERCE_DOUBLE(new mz());
        if (v623 == 0.0) {
            return null;
        }
        if (((int)(NativeSupport.raw(37963, v900))) == 0) {
            v625 = Object.lookup();
            return null;
            v627 = new Class[3];
            v627[0] = MethodHandles.Lookup.class;
            v627[1] = String.class;
            v627[2] = MethodType.class;
            v634 = MethodType.methodType();
            return null;
            v901 = v625.findStatic();
            v642 = new Class[3];
            v642[0] = Object.class;
            v642[1] = Long.TYPE;
            v642[2] = Long.TYPE;
            v651 = MethodType.methodType();
            v653 = new Object[3];
            v653[0] = v625;
            v653[1] = "k";
            v653[2] = v651;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v659 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37963, v659);
        }
        v661 = new Object[3];
        v661[0] = COERCE_DOUBLE(v230);
        v666 = Long.valueOf();
        v661[1] = v666;
        v667 = Long.valueOf();
        v661[2] = v667;
        v670 = InternalUtil.invokeSpread();
        v904 = v670.doubleValue();
        if (((int)(NativeSupport.raw(37964, v900))) == 0) {
            v673 = Object.lookup();
            return null;
            v675 = new Class[3];
            v675[0] = MethodHandles.Lookup.class;
            v675[1] = String.class;
            v675[2] = MethodType.class;
            v682 = MethodType.methodType();
            return null;
            v230 = COERCE_DOUBLE(v673.findStatic());
            v690 = new Class[3];
            v690[0] = Object.class;
            v690[1] = Long.TYPE;
            v690[2] = Long.TYPE;
            v699 = MethodType.methodType();
            v701 = new Object[3];
            v701[0] = v673;
            v701[1] = "k";
            v701[2] = v699;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v705 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37964, v705);
        }
        v707 = new Object[3];
        v707[0] = COERCE_DOUBLE(v230);
        v712 = Long.valueOf();
        v707[1] = v712;
        v713 = Long.valueOf();
        v707[2] = v713;
        v717 = InternalUtil.invokeSpread();
        v906 = v717.doubleValue();
        if (v623 == 0.0) {
            // goto LABEL_781;
        }
        super.<init>(v904);
        v903 = (v62.m128d_f64[0] * v65) / v571.m128d_f64[0];
        v904 = 7.311029714142689e37;
        if (((int)(NativeSupport.raw(37994, v900))) == 0) {
            v723 = Object.lookup();
            return null;
            v725 = new Class[3];
            v725[0] = MethodHandles.Lookup.class;
            v725[1] = String.class;
            v725[2] = MethodType.class;
            v732 = MethodType.methodType();
            return null;
            v901 = v723.findStatic();
            v737 = new Class[4];
            v737[0] = Object.class;
            v737[1] = Double.TYPE;
            v737[2] = Long.TYPE;
            v737[3] = Long.TYPE;
            v750 = MethodType.methodType();
            v752 = new Object[3];
            v752[0] = v723;
            v752[1] = "\u00ed";
            v752[2] = v750;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v758 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37994, v758);
        }
        v760 = new Object[4];
        v760[0] = COERCE_DOUBLE(v623);
        v764 = Double.valueOf();
        v760[1] = v764;
        v769 = Long.valueOf();
        v760[2] = v769;
        v770 = Long.valueOf();
        v760[3] = v770;
        v774 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        // label LABEL_692:
        v776 = COERCE_DOUBLE(new xq());
        if (v776 != 0.0) {
            if (((int)(NativeSupport.raw(37998, v900))) == 0) {
                v778 = Object.lookup();
                return null;
                v780 = new Class[3];
                v780[0] = MethodHandles.Lookup.class;
                v780[1] = String.class;
                v780[2] = MethodType.class;
                v787 = MethodType.methodType();
                return null;
                v778.findStatic();
                return null;
                v792 = new Class[3];
                v792[0] = Object.class;
                v792[1] = Long.TYPE;
                v792[2] = Long.TYPE;
                v801 = MethodType.methodType();
                v803 = new Object[3];
                v803[0] = v778;
                v803[1] = "\u00ed";
                v803[2] = v801;
                v900 = InternalUtil.invokeMethodHandle();
                v900 = InternalUtil.spreadOf();
                v809 = NewGlobalRef(v900);
                v900 = sub_46EF4360ED20(a1, 37998, v809);
            }
            v811 = new Object[3];
            v811[0] = COERCE_DOUBLE(v9);
            v816 = Long.valueOf();
            v811[1] = v816;
            v817 = Long.valueOf();
            v811[2] = v817;
            v821 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            v907 = v911;
            if (v776 != 0.0) {
                super.<init>(v821);
                return null;
            }
            // goto LABEL_59;
        }
        return null;
        if (self != 0.0) {
            // goto LABEL_790;
        }
        v264 = env;
        if (NullPointerException.class == 0) {
            v266 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_790:
        v902 = COERCE_DOUBLE(self).fI;
        v260 = (int)v902;
        // label LABEL_291:
        if (v260 == 0) {
            // goto LABEL_294;
        }
        // goto LABEL_292;
        v266 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        // label LABEL_247:
        v185 = env;
        if (Pl.class == 0) {
            // goto LABEL_785;
        }
        if ((NativeSupport.raw(a1, COERCE_DOUBLE(v266), Pl.class)) == 0) {
            // goto LABEL_786;
        }
        v903 = 1.150725887655809e38;
        if (((int)(NativeSupport.raw(37948, v900))) == 0) {
            v270 = Object.lookup();
            return null;
            v272 = new Class[3];
            v272[0] = MethodHandles.Lookup.class;
            v272[1] = String.class;
            v272[2] = MethodType.class;
            v279 = MethodType.methodType();
            return null;
            v270.findStatic();
            return null;
            v284 = new Class[3];
            v284[0] = Object.class;
            v284[1] = Long.TYPE;
            v284[2] = Long.TYPE;
            v293 = MethodType.methodType();
            v295 = new Object[3];
            v295[0] = v270;
            v295[1] = "\u00ef";
            v295[2] = v293;
            v900 = InternalUtil.invokeMethodHandle();
            v900 = InternalUtil.spreadOf();
            v301 = NewGlobalRef(v900);
            v900 = sub_46EF4360ED20(a1, 37948, v301);
        }
        v220 = new Object[3];
        v220[0] = COERCE_DOUBLE(v266);
        // goto LABEL_280;
    }

    // native EA: 0x46ef3a528790  ((JLa/CEs;La/CEs;)Z)
    // lift confidence: low
    private static boolean lambda$onAttack$0(long arg0, CEs arg1, CEs arg2) {
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v25;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v42;
            long v50;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v77;
            long v79;
            long v85;
            long v87;
            long v93;
            long v95;
            long v101;
            long v105;
            long v107;
            long v113;
            long v114;
            long v116;
            long v118;
            long v119;
            long v125;
            long v126;
            long v130;
            long v132;
            long v133;
            long v135;
            long v137;
            long v144;
            long v146;
            long v151;
            long v152;
            long v157;
            long v159;
            long v163;
            long v164;
            byte v166;
            long v168;
            long v174;
            long v175;
            long v179;
            long v181;
            long v183;
            long v190;
            long v195;
            long v198;
            long v206;
            long v208;
            long v214;
            long v216;
            long v217;
            long v223;
            long v224;
            long v228;
            long v230;
            long v234;
            long v236;
            long v237;
            long v239;
            long v245;
            long v249;
            long v254;
            long v256;
            long v261;
            long v265;
            long v267;
            long v273;
            long v277;
            long v283;
            long v288;
            long v296;
            long v298;

        if (((int)(NativeSupport.raw(37931, v296))) == 0) {
            v39 = Object.lookup();
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v39.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v39;
            v68[1] = "\u00ef";
            v68[2] = v66;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 37931, v74);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.intValue();
        if (((int)(NativeSupport.raw(37934, v296))) != 0) {
            // label LABEL_18:
            v25 = env;
            v26 = NativeSupport.raw(a1, 3, Object.class, 0);
            v26[0] = arg2;
            v31 = Long.valueOf();
            v26[1] = v31;
            v32 = Long.valueOf();
            v26[2] = v32;
            v36 = InternalUtil.invokeSpread();
            v36.intValue();
            if (v23 != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(37936, v296))) != 0) {
                // label LABEL_180:
                v216 = env;
                v217 = NativeSupport.raw(a1, 3, Object.class, 0);
                v217[0] = arg1;
                v223 = Long.valueOf();
                v217[1] = v223;
                v224 = Long.valueOf();
                v217[2] = v224;
                v228 = InternalUtil.invokeSpread();
                v228.intValue();
                return false;
                v114 = NativeSupport.exceptionOccurred();
                v230 = env;
                if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
                    v166 = v114 instanceof Pl;
                    // goto LABEL_131;
                }
                // goto LABEL_93;
                // label LABEL_235:
                NativeSupport.raw(a1);
                // goto LABEL_145;
                // goto LABEL_201;
                // goto LABEL_230;
            }
            // label LABEL_201:
            v237 = NativeSupport.exceptionOccurred();
            // goto LABEL_231;
            v216 = env;
            v239 = NativeSupport.raw(a1, 3, Class.class, 0);
            v216 = env;
            NativeSupport.raw(a1, v239, 0, MethodHandles.Lookup.class);
            v216 = env;
            NativeSupport.raw(a1, v239, 1, String.class);
            v216 = env;
            NativeSupport.raw(a1, v239, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_201;
            }
            v245 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_201;
            }
            if (hm.class == 0) {
                // goto LABEL_201;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_201;
            }
            v249 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
                v236.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_201;
                }
                if (Integer.class == 0) {
                    // goto LABEL_201;
                }
                v254 = env;
                v298 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v216 = env;
                if (Class.class == 0) {
                    // goto LABEL_230;
                }
                v256 = NativeSupport.raw(a1, 3, Class.class, 0);
                v216 = env;
                if (Object.class == 0) {
                    // goto LABEL_230;
                }
                NativeSupport.raw(a1, v256, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_201;
                }
                v254 = env;
                v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v256[1] = v261;
                v256[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_201;
                }
                v265 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_201;
                }
                v216 = env;
                v267 = NativeSupport.raw(a1, 3, Object.class, 0, v256, v245);
                v267[0] = v236;
                v267[1] = "\u00ed";
                v267[2] = v265;
                v296 = InternalUtil.invokeMethodHandle();
                v296 = InternalUtil.spreadOf();
                v273 = NewGlobalRef(v296);
                v296 = sub_46EF4360ED20(a1, 37936, v273);
                // goto LABEL_180;
                // goto LABEL_201;
                // goto LABEL_230;
                v237 = NativeSupport.raw(a1);
            } else {
                v237 = NativeSupport.raw(a1);
            }
            // label LABEL_231:
            v230 = env;
            if ((NativeSupport.raw(a1, v237, Pl.class)) == 0) {
                if ((v237 instanceof Pl) != 0) {
                    // goto LABEL_132;
                }
                // goto LABEL_145;
            }
            // goto LABEL_93;
            // goto LABEL_235;
            // label LABEL_230:
            v237 = NativeSupport.raw(a1);
            // goto LABEL_231;
            // goto LABEL_63;
            // label LABEL_90:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        v76 = Object.lookup();
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_90;
        }
        v79 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_90;
        }
        NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
        v25 = env;
        if (String.class == 0) {
            // goto LABEL_90;
        }
        NativeSupport.raw(a1, v79, 1, String.class);
        v25 = env;
        if (MethodType.class == 0) {
            // goto LABEL_90;
        }
        NativeSupport.raw(a1, v79, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_63;
        }
        v85 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        // goto LABEL_63;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_63;
        }
        v87 = env;
        if (self.findStatic == 0) {
            v77 = NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
        v76.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        if (Integer.class == 0) {
            // goto LABEL_63;
        }
        v93 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_197;
        }
        v298 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_90;
        }
        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_90;
        }
        NativeSupport.raw(a1, v95, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_63;
        }
        v93 = env;
        if (Long.TYPE == 0) {
            // label LABEL_197:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v95[1] = v101;
        v95[2] = Long.TYPE;
        v105 = MethodType.methodType();
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_90;
        }
        v107 = NativeSupport.raw(a1, 3, Object.class, 0, v95, v85);
        v107[0] = v76;
        v107[1] = "\u00ed";
        v107[2] = v105;
        v296 = InternalUtil.invokeMethodHandle();
        v296 = InternalUtil.spreadOf();
        v113 = NewGlobalRef(v296);
        v296 = sub_46EF4360ED20(a1, 37934, v113);
        // goto LABEL_18;
        // label LABEL_63:
        v77 = NativeSupport.exceptionOccurred();
        // label LABEL_91:
        v116 = env;
        if (Pl.class == 0) {
            // goto LABEL_144;
        }
        if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
            // goto LABEL_145;
        }
        // label LABEL_93:
        if (((int)(NativeSupport.raw(37940, v296))) != 0) {
            // goto LABEL_94;
        }
        if (Object.class == 0) {
            // goto LABEL_108;
        }
        if (lookup == 0) {
            // goto LABEL_108;
        }
        v135 = Object.lookup();
        // goto LABEL_108;
        v118 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v137 = NativeSupport.raw(a1, 3, Class.class, 0);
        v118 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
        v118 = env;
        if (String.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v137, 1, String.class);
        v118 = env;
        if (MethodType.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v137, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_108;
        }
        v144 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        // goto LABEL_108;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_108;
        }
        v146 = env;
        if (self.findStatic == 0) {
            v133 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        v288 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
        v135.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_108:
            v133 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
        }
        if (Pl.class == 0) {
            v179 = NativeSupport.exceptionOccurred();
            // goto LABEL_143;
        }
        v151 = env;
        v152 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v144);
        v151 = env;
        NativeSupport.raw(a1, v152, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_127;
        }
        v157 = env;
        if (Long.TYPE == 0) {
            v164 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v152[1] = v159;
        v152[2] = Long.TYPE;
        // label LABEL_127:
        // label LABEL_245:
        v166 = v164 instanceof Pl;
        // label LABEL_131:
        if (v166 != 0) {
            // label LABEL_132:
            if (((int)(NativeSupport.raw(37943, v296))) == 0) {
                v181 = Object.lookup();
                return false;
                v183 = new Class[3];
                v183[0] = MethodHandles.Lookup.class;
                v183[1] = String.class;
                v183[2] = MethodType.class;
                v190 = MethodType.methodType();
                return false;
                v181.findStatic();
                return false;
                v195 = new Class[3];
                v198 = env;
                NativeSupport.raw(a1, v195, 0, Object.class);
                v195[1] = Long.TYPE;
                v195[2] = Long.TYPE;
                v206 = MethodType.methodType();
                v208 = new Object[3];
                v208[0] = v181;
                v208[1] = "\u00ef";
                v208[2] = v206;
                v296 = InternalUtil.invokeMethodHandle();
                v296 = InternalUtil.spreadOf();
                v214 = NewGlobalRef(v296);
                v296 = sub_46EF4360ED20(a1, 37943, v214);
            }
            v168 = new Object[3];
            v168[0] = v164;
            v174 = Long.valueOf();
            v168[1] = v174;
            v175 = Long.valueOf();
            v168[2] = v175;
            v179 = InternalUtil.invokeSpread();
            if (v179 == 0) {
                return false;
            }
            // label LABEL_143:
            Throw(v179);
            return false;
        }
        // label LABEL_145:
        Throw(v164);
        return false;
        v151 = env;
        v277 = NativeSupport.raw(a1, 3, Object.class, 0, v152);
        v277[0] = v135;
        v277[1] = "\u00ef";
        v277[2] = v163;
        v296 = InternalUtil.invokeMethodHandle();
        v296 = InternalUtil.spreadOf();
        v283 = NewGlobalRef(v296);
        v296 = sub_46EF4360ED20(a1, 37940, v283);
        // label LABEL_94:
        v118 = env;
        v119 = NativeSupport.raw(a1, 3, Object.class, 0);
        v119[0] = v164;
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_108;
        }
        v125 = Long.valueOf();
        v119[1] = v125;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v126 = Long.valueOf();
        v119[2] = v126;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_108;
        }
        v130 = InternalUtil.invokeSpread();
        v132 = env;
        if (NativeSupport.hasException()) {
            v133 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_108;
        }
        if (v130 != 0) {
            Throw(v130);
            // goto LABEL_108;
        }
        v234 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_108;
        v133 = NativeSupport.raw(a1);
        // label LABEL_129:
        v116 = env;
        v166 = NativeSupport.raw(a1, v133, Pl.class);
        // goto LABEL_131;
        // label LABEL_144:
        NativeSupport.raw(a1);
        // goto LABEL_145;
        // label LABEL_128:
        v133 = NativeSupport.raw(a1);
        // goto LABEL_129;
        // goto LABEL_127;
        v164 = NativeSupport.raw(a1);
        // goto LABEL_245;
    }

    // native EA: 0x46ef3a52b880  (()Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$new$6() {
            long v5;

        v5 = 0;
            return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52b930  (()Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$new$5() {
            long v5;

        v5 = 0;
            return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52b9e0  (()Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$new$4() {
            long v5;

        v5 = 0;
            return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52ba90  (()Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$new$3() {
            long v5;

        v5 = 0;
            return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52bb40  (()Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$new$2() {
            long v5;

        v5 = 0;
            return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52bbf0  (()Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$new$1() {
            long v5;

        v5 = 0;
            return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52bca0  (()Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$new$0() {
            long v5;

        v5 = 0;
            return v5 = Boolean.valueOf(v5);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a52bd50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl e(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a52bd60  ((IJ)I)
    // lift confidence: low
    private static int c(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1618;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hm.nb == 0) {
            // goto LABEL_206;
        }
        v158 = hm.nb.get(v9);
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
        if (hm.ib == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hm.ib.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hm.ib, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hm.ib, v40, 2);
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
        if (hm.ob == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hm.ob.get(v158);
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
            if (((int)(NativeSupport.raw(37952, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 37952, v119);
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
            if (((int)(NativeSupport.raw(37957, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 37957, v125);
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
                        if (((int)(NativeSupport.raw(37962, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6D0068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 37962, v155);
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
            if (hm.class == 0) {
                // goto LABEL_185;
            }
            if (hm.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hm.ob == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hm.class, hm.ob);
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
        if (hm.nb == 0) {
            // goto LABEL_206;
        }
        v158 = hm.nb.putIfAbsent(v9);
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

    // native EA: 0x46ef3a52e040  ((IJIIJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1, int arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3a52e110  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = hm.c(v73);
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

    // native EA: 0x46ef3a52fbd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hm.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(37965, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 37965, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(37966, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 37966, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(37968, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 37968, v86);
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

    // native EA: 0x46ef3a52ed10  ((JJ)I)
    // lift confidence: low
    private static int q(long arg0, long arg1) {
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
        if (hm.class == 0) {
            // goto LABEL_138;
        }
        if (hm.yb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hm.yb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hm.yb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hm.yb[0] != 0) {
            // goto LABEL_7;
        }
        if (hm.class == 0) {
            // goto LABEL_138;
        }
        if (hm.pb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hm.pb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hm.pb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hm.pb[0] != 0) && ((hm.pb[0] instanceof String) != 0)) {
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
                        v26 = hm.pb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hm.pb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hm.pb[0].toCharArray();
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
                        if (hm.class == 0) {
                            break;
                        }
                        if (hm.yb == 0) {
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
                        if (hm.yb == 0) {
                            // goto LABEL_135;
                        }
                        hm.yb[(int)v6] = v50;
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

    // native EA: 0x46ef3a530e40  (()V)
    // lift confidence: low
    private static void y() {
            long v40;
            long v42;
            long v44;
            long v46;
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
            long v388;
            long v390;
            long v392;
            long v394;
            long v396;
            long v398;
            long v400;
            long v402;
            long v404;
            long v406;
            long v408;
            long v410;
            long v412;
            long v414;
            long v416;
            long v418;
            long v420;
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
            long v472;
            long v473;
            long v474;
            long v475;
            long v476;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;
            long v491;
            long v492;
            long v493;
            long v494;
            long v495;
            long v496;
            long v497;
            long v498;
            long v499;
            long v500;
            long v501;
            long v502;
            long v503;
            long v504;
            long v505;
            long v506;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;
            long v512;
            long v513;
            long v514;
            long v515;
            long v516;
            Object[] v653 = new Object[3];
            Object[] v656 = new Object[3];
            Object[] v658 = new Object[4];
            Object[] v660 = new Object[4];
            Object[] v662 = new Object[5];
            Object[] v665 = new Object[5];
            Object[] v668 = new Object[5];
            Object[] v671 = new Object[5];
            Object[] v674 = new Object[5];
            Object[] v677 = new Object[5];
            Object[] v680 = new Object[5];
            Object[] v683 = new Object[6];
            Object[] v686 = new Object[8];
            Object[] v689 = new Object[8];
            Object[] v702 = new Object[8];
            Object[] v705 = new Object[8];
            Object[] v708 = new Object[8];
            Object[] v711 = new Object[8];
            Object[] v714 = new Object[8];
            Object[] v717 = new Object[8];
            Object[] v720 = new Object[8];
            Object[] v723 = new Object[8];
            Object[] v756 = new Object[8];
            Object[] v769 = new Object[8];
            Object[] v772 = new Object[8];
            Object[] v775 = new Object[8];
            Object[] v778 = new Object[4];
            Object[] v779 = new Object[4];
            Object[] v780 = new Object[8];
            Object[] v782 = new Object[6];
            Object[] v783 = new Object[6];
            Object[] v784 = new Object[6];
            Object[] v785 = new Object[6];
            Object[] v786 = new Object[6];
            Object[] v787 = new Object[6];
            Object[] v788 = new Object[6];
            Object[] v789 = new Object[6];
            Object[] v790 = new Object[6];
            Object[] v791 = new Object[6];
            Object[] v792 = new Object[6];
            Object[] v793 = new Object[6];
            Object[] v794 = new Object[6];
            Object[] v795 = new Object[6];
            Object[] v796 = new Object[6];
            Object[] v797 = new Object[6];
            Object[] v798 = new Object[6];
            Object[] v799 = new Object[6];
            Object[] v800 = new Object[6];
            Object[] v801 = new Object[6];
            Object[] v802 = new Object[6];
            Object[] v803 = new Object[6];
            Object[] v804 = new Object[6];
            Object[] v805 = new Object[6];
            Object[] v806 = new Object[15];

        if (((int)(NativeSupport.raw(37967, v516))) != 0) {
            if (hm.pb != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x7F00030047002A);
            v516 = v44.intern();
            v46 = NewGlobalRef(v516);
            v516 = sub_46EF4360ED20(env, 37967, v46);
            if (hm.pb != 0) {
                // label LABEL_7:
                hm.pb[0] = v516;
                if (((int)(NativeSupport.raw(37969, v515))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x1E0005007D0047);
                    v515 = v48.intern();
                    v50 = NewGlobalRef(v515);
                    v515 = sub_46EF4360ED20(env, 37969, v50);
                }
                hm.pb[1] = v515;
                if (((int)(NativeSupport.raw(37970, v514))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x5E006F00540052);
                    v514 = v51.intern();
                    v53 = NewGlobalRef(v514);
                    v514 = sub_46EF4360ED20(env, 37970, v53);
                }
                hm.pb[2] = v514;
                hm.pb[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(37971, v513))) != 0) {
                    if (hm.yb != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v513 = v54.intern();
                    v56 = NewGlobalRef(v513);
                    v513 = sub_46EF4360ED20(env, 37971, v56);
                    if (hm.yb != 0) {
                        // label LABEL_23:
                        hm.yb[3] = v513;
                        if (((int)(NativeSupport.raw(37972, v512))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x580015006B0066);
                            v512 = v57.intern();
                            v59 = NewGlobalRef(v512);
                            v512 = sub_46EF4360ED20(env, 37972, v59);
                        }
                        hm.pb[4] = v512;
                        if (((int)(NativeSupport.raw(37973, v511))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x49002F004B007C);
                            v511 = v60.intern();
                            v62 = NewGlobalRef(v511);
                            v511 = sub_46EF4360ED20(env, 37973, v62);
                        }
                        hm.pb[5] = v511;
                        if (((int)(NativeSupport.raw(37974, v510))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x50007700470021);
                            v510 = v63.intern();
                            v65 = NewGlobalRef(v510);
                            v510 = sub_46EF4360ED20(env, 37974, v65);
                        }
                        hm.pb[6] = v510;
                        if (((int)(NativeSupport.raw(37975, v509))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x24007F000C0005);
                            v509 = v66.intern();
                            v68 = NewGlobalRef(v509);
                            v509 = sub_46EF4360ED20(env, 37975, v68);
                        }
                        hm.pb[7] = v509;
                        if (((int)(NativeSupport.raw(37976, v508))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x4F000D0053004C);
                            v508 = v69.intern();
                            v71 = NewGlobalRef(v508);
                            v508 = sub_46EF4360ED20(env, 37976, v71);
                        }
                        hm.pb[8] = v508;
                        if (((int)(NativeSupport.raw(37977, v507))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x5500300028001F);
                            v507 = v72.intern();
                            v74 = NewGlobalRef(v507);
                            v507 = sub_46EF4360ED20(env, 37977, v74);
                        }
                        hm.pb[9] = v507;
                        if (((int)(NativeSupport.raw(37978, v506))) != 0) {
                        } else {
                            __rdtsc();
                            v75 = NativeSupport.newString(&0x40005A007E0001);
                            v506 = v75.intern();
                            v77 = NewGlobalRef(v506);
                            v506 = sub_46EF4360ED20(env, 37978, v77);
                        }
                        hm.pb[10] = v506;
                        hm.pb[11] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(37979, v505))) != 0) {
                            if (hm.yb != 0) {
                                // label LABEL_54:
                                hm.yb[11] = v505;
                                if (((int)(NativeSupport.raw(37980, v504))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x7200520009001D);
                                    v504 = v81.intern();
                                    v83 = NewGlobalRef(v504);
                                    v504 = sub_46EF4360ED20(env, 37980, v83);
                                }
                                hm.pb[12] = v504;
                                hm.pb[13] = Float.TYPE;
                                if (((int)(NativeSupport.raw(37981, v503))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v40 = NativeSupport.newString(stack);
                                    v503 = v40.intern();
                                    v42 = NewGlobalRef(v503);
                                    v503 = sub_46EF4360ED20(env, 37981, v42);
                                }
                                if (hm.yb != 0) {
                                    hm.yb[13] = v503;
                                    if (((int)(NativeSupport.raw(37982, v502))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x800750073006D);
                                        v502 = v84.intern();
                                        v86 = NewGlobalRef(v502);
                                        v502 = sub_46EF4360ED20(env, 37982, v86);
                                    }
                                    hm.pb[14] = v502;
                                    if (((int)(NativeSupport.raw(37983, v501))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x30005D0070007E);
                                        v501 = v88.intern();
                                        v90 = NewGlobalRef(v501);
                                        v501 = sub_46EF4360ED20(env, 37983, v90);
                                    }
                                    hm.pb[15] = v501;
                                    if (((int)(NativeSupport.raw(37984, v500))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&5963859);
                                        v500 = v92.intern();
                                        v94 = NewGlobalRef(v500);
                                        v500 = sub_46EF4360ED20(env, 37984, v94);
                                    }
                                    hm.pb[16] = v500;
                                    hm.pb[17] = Double.TYPE;
                                    if (((int)(NativeSupport.raw(37985, v499))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v103 = NativeSupport.newString(stack);
                                        v499 = v103.intern();
                                        v105 = NewGlobalRef(v499);
                                        v499 = sub_46EF4360ED20(env, 37985, v105);
                                    }
                                    if (hm.yb != 0) {
                                        hm.yb[17] = v499;
                                        if (((int)(NativeSupport.raw(37986, v498))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v107 = NativeSupport.newString(&0x5A0020003F000C);
                                            v498 = v107.intern();
                                            v109 = NewGlobalRef(v498);
                                            v498 = sub_46EF4360ED20(env, 37986, v109);
                                        }
                                        hm.pb[18] = v498;
                                        if (((int)(NativeSupport.raw(37987, v497))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x1002D00510022);
                                            v497 = v111.intern();
                                            v113 = NewGlobalRef(v497);
                                            v497 = sub_46EF4360ED20(env, 37987, v113);
                                        }
                                        hm.pb[19] = v497;
                                        hm.pb[20] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(37988, v496))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v122 = NativeSupport.newString(stack);
                                            v496 = v122.intern();
                                            v124 = NewGlobalRef(v496);
                                            v496 = sub_46EF4360ED20(env, 37988, v124);
                                        }
                                        if (hm.yb != 0) {
                                            hm.yb[20] = v496;
                                            if (((int)(NativeSupport.raw(37989, v495))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v126 = NativeSupport.newString(&0x70038001B002E);
                                                v495 = v126.intern();
                                                v128 = NewGlobalRef(v495);
                                                v495 = sub_46EF4360ED20(env, 37989, v128);
                                            }
                                            hm.pb[21] = v495;
                                            if (((int)(NativeSupport.raw(37991, v494))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v130 = NativeSupport.newString(stack);
                                                v494 = v130.intern();
                                                v132 = NewGlobalRef(v494);
                                                v494 = sub_46EF4360ED20(env, 37991, v132);
                                            }
                                            hm.pb[22] = v494;
                                            if (((int)(NativeSupport.raw(37992, v493))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v134 = NativeSupport.newString(&0xD001F0057005F);
                                                v493 = v134.intern();
                                                v136 = NewGlobalRef(v493);
                                                v493 = sub_46EF4360ED20(env, 37992, v136);
                                            }
                                            hm.pb[23] = v493;
                                            if (((int)(NativeSupport.raw(37995, v492))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v138 = NativeSupport.newString(&0x5700330056001B);
                                                v492 = v138.intern();
                                                v140 = NewGlobalRef(v492);
                                                v492 = sub_46EF4360ED20(env, 37995, v140);
                                            }
                                            hm.pb[24] = v492;
                                            if (((int)(NativeSupport.raw(37996, v491))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v142 = NativeSupport.newString(&0x40006E0078001B);
                                                v491 = v142.intern();
                                                v144 = NewGlobalRef(v491);
                                                v491 = sub_46EF4360ED20(env, 37996, v144);
                                            }
                                            hm.pb[25] = v491;
                                            if (((int)(NativeSupport.raw(37997, v490))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v146 = NativeSupport.newString(&0x80075001D0060);
                                                v490 = v146.intern();
                                                v148 = NewGlobalRef(v490);
                                                v490 = sub_46EF4360ED20(env, 37997, v148);
                                            }
                                            hm.pb[26] = v490;
                                            if (((int)(NativeSupport.raw(37999, v489))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v150 = NativeSupport.newString(stack);
                                                v489 = v150.intern();
                                                v152 = NewGlobalRef(v489);
                                                v489 = sub_46EF4360ED20(env, 37999, v152);
                                            }
                                            hm.pb[27] = v489;
                                            if (((int)(NativeSupport.raw(38000, v488))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v154 = NativeSupport.newString(&0x8000E003B007D);
                                                v488 = v154.intern();
                                                v156 = NewGlobalRef(v488);
                                                v488 = sub_46EF4360ED20(env, 38000, v156);
                                            }
                                            hm.pb[28] = v488;
                                            if (((int)(NativeSupport.raw(38001, v487))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v158 = NativeSupport.newString(&0x7100710072003A);
                                                v487 = v158.intern();
                                                v160 = NewGlobalRef(v487);
                                                v487 = sub_46EF4360ED20(env, 38001, v160);
                                            }
                                            hm.pb[29] = v487;
                                            if (((int)(NativeSupport.raw(38002, v486))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v162 = NativeSupport.newString(&2359375);
                                                v486 = v162.intern();
                                                v164 = NewGlobalRef(v486);
                                                v486 = sub_46EF4360ED20(env, 38002, v164);
                                            }
                                            hm.pb[30] = v486;
                                            if (((int)(NativeSupport.raw(38003, v485))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v166 = NativeSupport.newString(&0x550010005D0071);
                                                v485 = v166.intern();
                                                v168 = NewGlobalRef(v485);
                                                v485 = sub_46EF4360ED20(env, 38003, v168);
                                            }
                                            hm.pb[31] = v485;
                                            if (((int)(NativeSupport.raw(38004, v484))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v170 = NativeSupport.newString(&0x50007D00370058);
                                                v484 = v170.intern();
                                                v172 = NewGlobalRef(v484);
                                                v484 = sub_46EF4360ED20(env, 38004, v172);
                                            }
                                            hm.pb[32] = v484;
                                            if (((int)(NativeSupport.raw(38005, v483))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v174 = NativeSupport.newString(&0x500013000B0060);
                                                v483 = v174.intern();
                                                v176 = NewGlobalRef(v483);
                                                v483 = sub_46EF4360ED20(env, 38005, v176);
                                            }
                                            hm.pb[33] = v483;
                                            if (((int)(NativeSupport.raw(38006, v482))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v178 = NativeSupport.newString(&0x1F0036007D004F);
                                                v482 = v178.intern();
                                                v180 = NewGlobalRef(v482);
                                                v482 = sub_46EF4360ED20(env, 38006, v180);
                                            }
                                            hm.pb[34] = v482;
                                            if (((int)(NativeSupport.raw(38007, v481))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v182 = NativeSupport.newString(&0x400340050000D);
                                                v481 = v182.intern();
                                                v184 = NewGlobalRef(v481);
                                                v481 = sub_46EF4360ED20(env, 38007, v184);
                                            }
                                            hm.pb[35] = v481;
                                            if (((int)(NativeSupport.raw(38008, v480))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v186 = NativeSupport.newString(&0x670077007F005A);
                                                v480 = v186.intern();
                                                v188 = NewGlobalRef(v480);
                                                v480 = sub_46EF4360ED20(env, 38008, v188);
                                            }
                                            hm.pb[36] = v480;
                                            if (((int)(NativeSupport.raw(38009, v479))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v190 = NativeSupport.newString(&0x5C004600240013);
                                                v479 = v190.intern();
                                                v192 = NewGlobalRef(v479);
                                                v479 = sub_46EF4360ED20(env, 38009, v192);
                                            }
                                            hm.pb[37] = v479;
                                            if (((int)(NativeSupport.raw(38010, v478))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v194 = NativeSupport.newString(&0x1D000E0012001F);
                                                v478 = v194.intern();
                                                v196 = NewGlobalRef(v478);
                                                v478 = sub_46EF4360ED20(env, 38010, v196);
                                            }
                                            hm.pb[38] = v478;
                                            if (((int)(NativeSupport.raw(38011, v477))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v198 = NativeSupport.newString(&0x480025000B004F);
                                                v477 = v198.intern();
                                                v200 = NewGlobalRef(v477);
                                                v477 = sub_46EF4360ED20(env, 38011, v200);
                                            }
                                            hm.pb[39] = v477;
                                            if (((int)(NativeSupport.raw(38012, v476))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(&0x2B007E0063001F);
                                                v476 = v202.intern();
                                                v204 = NewGlobalRef(v476);
                                                v476 = sub_46EF4360ED20(env, 38012, v204);
                                            }
                                            hm.pb[40] = v476;
                                            if (((int)(NativeSupport.raw(38013, v475))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v206 = NativeSupport.newString(&0x130005005B002F);
                                                v475 = v206.intern();
                                                v208 = NewGlobalRef(v475);
                                                v475 = sub_46EF4360ED20(env, 38013, v208);
                                            }
                                            hm.pb[41] = v475;
                                            if (((int)(NativeSupport.raw(38014, v474))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v210 = NativeSupport.newString(&0x3E0057002A0064);
                                                v474 = v210.intern();
                                                v212 = NewGlobalRef(v474);
                                                v474 = sub_46EF4360ED20(env, 38014, v212);
                                            }
                                            hm.pb[42] = v474;
                                            if (((int)(NativeSupport.raw(38015, v473))) != 0) {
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
                                                v214 = NativeSupport.newString(stack);
                                                v473 = v214.intern();
                                                v216 = NewGlobalRef(v473);
                                                v473 = sub_46EF4360ED20(env, 38015, v216);
                                            }
                                            hm.pb[43] = v473;
                                            if (((int)(NativeSupport.raw(38016, v472))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v218 = NativeSupport.newString(stack);
                                                v472 = v218.intern();
                                                v220 = NewGlobalRef(v472);
                                                v472 = sub_46EF4360ED20(env, 38016, v220);
                                            }
                                            hm.pb[44] = v472;
                                            if (((int)(NativeSupport.raw(38018, v471))) != 0) {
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
                                                v471 = v222.intern();
                                                v224 = NewGlobalRef(v471);
                                                v471 = sub_46EF4360ED20(env, 38018, v224);
                                            }
                                            hm.pb[45] = v471;
                                            if (((int)(NativeSupport.raw(38020, v470))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v226 = NativeSupport.newString(stack);
                                                v470 = v226.intern();
                                                v228 = NewGlobalRef(v470);
                                                v470 = sub_46EF4360ED20(env, 38020, v228);
                                            }
                                            hm.pb[46] = v470;
                                            if (((int)(NativeSupport.raw(38022, v469))) != 0) {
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
                                                v230 = NativeSupport.newString(stack);
                                                v469 = v230.intern();
                                                v232 = NewGlobalRef(v469);
                                                v469 = sub_46EF4360ED20(env, 38022, v232);
                                            }
                                            hm.pb[47] = v469;
                                            if (((int)(NativeSupport.raw(38023, v468))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v234 = NativeSupport.newString(stack);
                                                v468 = v234.intern();
                                                v236 = NewGlobalRef(v468);
                                                v468 = sub_46EF4360ED20(env, 38023, v236);
                                            }
                                            hm.pb[48] = v468;
                                            if (((int)(NativeSupport.raw(38025, v467))) != 0) {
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
                                                v238 = NativeSupport.newString(stack);
                                                v467 = v238.intern();
                                                v240 = NewGlobalRef(v467);
                                                v467 = sub_46EF4360ED20(env, 38025, v240);
                                            }
                                            hm.pb[49] = v467;
                                            if (((int)(NativeSupport.raw(38026, v466))) != 0) {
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
                                                v242 = NativeSupport.newString(&0x1D005D0069006C);
                                                v466 = v242.intern();
                                                v244 = NewGlobalRef(v466);
                                                v466 = sub_46EF4360ED20(env, 38026, v244);
                                            }
                                            hm.pb[50] = v466;
                                            if (((int)(NativeSupport.raw(38027, v465))) != 0) {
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
                                                v465 = v246.intern();
                                                v248 = NewGlobalRef(v465);
                                                v465 = sub_46EF4360ED20(env, 38027, v248);
                                            }
                                            hm.pb[51] = v465;
                                            if (((int)(NativeSupport.raw(38030, v464))) != 0) {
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
                                                v250 = NativeSupport.newString(&0x7B0048001A0025);
                                                v464 = v250.intern();
                                                v252 = NewGlobalRef(v464);
                                                v464 = sub_46EF4360ED20(env, 38030, v252);
                                            }
                                            hm.pb[52] = v464;
                                            if (((int)(NativeSupport.raw(38032, v463))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v254 = NativeSupport.newString(stack);
                                                v463 = v254.intern();
                                                v256 = NewGlobalRef(v463);
                                                v463 = sub_46EF4360ED20(env, 38032, v256);
                                            }
                                            hm.pb[53] = v463;
                                            if (((int)(NativeSupport.raw(38034, v462))) != 0) {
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
                                                v258 = NativeSupport.newString(&0x3D005200070017);
                                                v462 = v258.intern();
                                                v260 = NewGlobalRef(v462);
                                                v462 = sub_46EF4360ED20(env, 38034, v260);
                                            }
                                            hm.pb[54] = v462;
                                            if (((int)(NativeSupport.raw(38037, v461))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v262 = NativeSupport.newString(stack);
                                                v461 = v262.intern();
                                                v264 = NewGlobalRef(v461);
                                                v461 = sub_46EF4360ED20(env, 38037, v264);
                                            }
                                            hm.pb[55] = v461;
                                            if (((int)(NativeSupport.raw(38038, v460))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v266 = NativeSupport.newString(stack);
                                                v460 = v266.intern();
                                                v268 = NewGlobalRef(v460);
                                                v460 = sub_46EF4360ED20(env, 38038, v268);
                                            }
                                            hm.pb[56] = v460;
                                            if (((int)(NativeSupport.raw(38039, v459))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v270 = NativeSupport.newString(stack);
                                                v459 = v270.intern();
                                                v272 = NewGlobalRef(v459);
                                                v459 = sub_46EF4360ED20(env, 38039, v272);
                                            }
                                            hm.pb[57] = v459;
                                            if (((int)(NativeSupport.raw(38040, v458))) != 0) {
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
                                                v274 = NativeSupport.newString(&0x7600780017000B);
                                                v458 = v274.intern();
                                                v276 = NewGlobalRef(v458);
                                                v458 = sub_46EF4360ED20(env, 38040, v276);
                                            }
                                            hm.pb[58] = v458;
                                            if (((int)(NativeSupport.raw(38042, v457))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v278 = NativeSupport.newString(stack);
                                                v457 = v278.intern();
                                                v280 = NewGlobalRef(v457);
                                                v457 = sub_46EF4360ED20(env, 38042, v280);
                                            }
                                            hm.pb[59] = v457;
                                            if (((int)(NativeSupport.raw(38044, v456))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v282 = NativeSupport.newString(stack);
                                                v456 = v282.intern();
                                                v284 = NewGlobalRef(v456);
                                                v456 = sub_46EF4360ED20(env, 38044, v284);
                                            }
                                            hm.pb[60] = v456;
                                            if (((int)(NativeSupport.raw(38045, v455))) != 0) {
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
                                                v286 = NativeSupport.newString(stack);
                                                v455 = v286.intern();
                                                v288 = NewGlobalRef(v455);
                                                v455 = sub_46EF4360ED20(env, 38045, v288);
                                            }
                                            hm.pb[61] = v455;
                                            if (((int)(NativeSupport.raw(38047, v454))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v454 = v290.intern();
                                                v292 = NewGlobalRef(v454);
                                                v454 = sub_46EF4360ED20(env, 38047, v292);
                                            }
                                            hm.pb[62] = v454;
                                            if (((int)(NativeSupport.raw(38048, v453))) != 0) {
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
                                                v294 = NativeSupport.newString(stack);
                                                v453 = v294.intern();
                                                v296 = NewGlobalRef(v453);
                                                v453 = sub_46EF4360ED20(env, 38048, v296);
                                            }
                                            hm.pb[63] = v453;
                                            if (((int)(NativeSupport.raw(38049, v452))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v298 = NativeSupport.newString(stack);
                                                v452 = v298.intern();
                                                v300 = NewGlobalRef(v452);
                                                v452 = sub_46EF4360ED20(env, 38049, v300);
                                            }
                                            hm.pb[64] = v452;
                                            if (((int)(NativeSupport.raw(38050, v451))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v451 = v302.intern();
                                                v304 = NewGlobalRef(v451);
                                                v451 = sub_46EF4360ED20(env, 38050, v304);
                                            }
                                            hm.pb[65] = v451;
                                            if (((int)(NativeSupport.raw(38051, v450))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v450 = v306.intern();
                                                v308 = NewGlobalRef(v450);
                                                v450 = sub_46EF4360ED20(env, 38051, v308);
                                            }
                                            hm.pb[66] = v450;
                                            if (((int)(NativeSupport.raw(38052, v449))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v310 = NativeSupport.newString(stack);
                                                v449 = v310.intern();
                                                v312 = NewGlobalRef(v449);
                                                v449 = sub_46EF4360ED20(env, 38052, v312);
                                            }
                                            hm.pb[67] = v449;
                                            if (((int)(NativeSupport.raw(38053, v448))) != 0) {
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
                                                v314 = NativeSupport.newString(stack);
                                                v448 = v314.intern();
                                                v316 = NewGlobalRef(v448);
                                                v448 = sub_46EF4360ED20(env, 38053, v316);
                                            }
                                            hm.pb[68] = v448;
                                            if (((int)(NativeSupport.raw(38054, v447))) != 0) {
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
                                                v447 = v318.intern();
                                                v320 = NewGlobalRef(v447);
                                                v447 = sub_46EF4360ED20(env, 38054, v320);
                                            }
                                            hm.pb[69] = v447;
                                            if (((int)(NativeSupport.raw(38055, v446))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v322 = NativeSupport.newString(stack);
                                                v446 = v322.intern();
                                                v324 = NewGlobalRef(v446);
                                                v446 = sub_46EF4360ED20(env, 38055, v324);
                                            }
                                            hm.pb[70] = v446;
                                            if (((int)(NativeSupport.raw(38057, v445))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v326 = NativeSupport.newString(stack);
                                                v445 = v326.intern();
                                                v328 = NewGlobalRef(v445);
                                                v445 = sub_46EF4360ED20(env, 38057, v328);
                                            }
                                            hm.pb[71] = v445;
                                            if (((int)(NativeSupport.raw(38058, v444))) != 0) {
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
                                                v330 = NativeSupport.newString(stack);
                                                v444 = v330.intern();
                                                v332 = NewGlobalRef(v444);
                                                v444 = sub_46EF4360ED20(env, 38058, v332);
                                            }
                                            hm.pb[72] = v444;
                                            if (((int)(NativeSupport.raw(38060, v443))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v334 = NativeSupport.newString(stack);
                                                v443 = v334.intern();
                                                v336 = NewGlobalRef(v443);
                                                v443 = sub_46EF4360ED20(env, 38060, v336);
                                            }
                                            hm.pb[73] = v443;
                                            if (((int)(NativeSupport.raw(38062, v442))) != 0) {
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
                                                v338 = NativeSupport.newString(stack);
                                                v442 = v338.intern();
                                                v340 = NewGlobalRef(v442);
                                                v442 = sub_46EF4360ED20(env, 38062, v340);
                                            }
                                            hm.pb[74] = v442;
                                            if (((int)(NativeSupport.raw(38063, v441))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v342 = NativeSupport.newString(stack);
                                                v441 = v342.intern();
                                                v344 = NewGlobalRef(v441);
                                                v441 = sub_46EF4360ED20(env, 38063, v344);
                                            }
                                            hm.pb[75] = v441;
                                            if (((int)(NativeSupport.raw(38064, v440))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v346 = NativeSupport.newString(stack);
                                                v440 = v346.intern();
                                                v348 = NewGlobalRef(v440);
                                                v440 = sub_46EF4360ED20(env, 38064, v348);
                                            }
                                            hm.pb[76] = v440;
                                            if (((int)(NativeSupport.raw(38065, v439))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v350 = NativeSupport.newString(stack);
                                                v439 = v350.intern();
                                                v352 = NewGlobalRef(v439);
                                                v439 = sub_46EF4360ED20(env, 38065, v352);
                                            }
                                            hm.pb[77] = v439;
                                            if (((int)(NativeSupport.raw(38066, v438))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v354 = NativeSupport.newString(stack);
                                                v438 = v354.intern();
                                                v356 = NewGlobalRef(v438);
                                                v438 = sub_46EF4360ED20(env, 38066, v356);
                                            }
                                            hm.pb[78] = v438;
                                            if (((int)(NativeSupport.raw(38067, v437))) != 0) {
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
                                                v358 = NativeSupport.newString(stack);
                                                v437 = v358.intern();
                                                v360 = NewGlobalRef(v437);
                                                v437 = sub_46EF4360ED20(env, 38067, v360);
                                            }
                                            hm.pb[79] = v437;
                                            if (((int)(NativeSupport.raw(38068, v436))) != 0) {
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
                                                v362 = NativeSupport.newString(stack);
                                                v436 = v362.intern();
                                                v364 = NewGlobalRef(v436);
                                                v436 = sub_46EF4360ED20(env, 38068, v364);
                                            }
                                            hm.pb[80] = v436;
                                            if (((int)(NativeSupport.raw(38069, v435))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v366 = NativeSupport.newString(stack);
                                                v435 = v366.intern();
                                                v368 = NewGlobalRef(v435);
                                                v435 = sub_46EF4360ED20(env, 38069, v368);
                                            }
                                            hm.pb[81] = v435;
                                            if (((int)(NativeSupport.raw(38070, v434))) != 0) {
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
                                                v370 = NativeSupport.newString(stack);
                                                v434 = v370.intern();
                                                v372 = NewGlobalRef(v434);
                                                v434 = sub_46EF4360ED20(env, 38070, v372);
                                            }
                                            hm.pb[82] = v434;
                                            if (((int)(NativeSupport.raw(38072, v433))) != 0) {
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
                                                v374 = NativeSupport.newString(&0x2A00290020005B);
                                                v433 = v374.intern();
                                                v376 = NewGlobalRef(v433);
                                                v433 = sub_46EF4360ED20(env, 38072, v376);
                                            }
                                            hm.pb[83] = v433;
                                            if (((int)(NativeSupport.raw(38075, v432))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v378 = NativeSupport.newString(stack);
                                                v432 = v378.intern();
                                                v380 = NewGlobalRef(v432);
                                                v432 = sub_46EF4360ED20(env, 38075, v380);
                                            }
                                            hm.pb[84] = v432;
                                            if (((int)(NativeSupport.raw(38078, v431))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v382 = NativeSupport.newString(stack);
                                                v431 = v382.intern();
                                                v384 = NewGlobalRef(v431);
                                                v431 = sub_46EF4360ED20(env, 38078, v384);
                                            }
                                            hm.pb[85] = v431;
                                            if (((int)(NativeSupport.raw(38079, v430))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v386 = NativeSupport.newString(stack);
                                                v430 = v386.intern();
                                                v388 = NewGlobalRef(v430);
                                                v430 = sub_46EF4360ED20(env, 38079, v388);
                                            }
                                            hm.pb[86] = v430;
                                            if (((int)(NativeSupport.raw(38081, v429))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v390 = NativeSupport.newString(stack);
                                                v429 = v390.intern();
                                                v392 = NewGlobalRef(v429);
                                                v429 = sub_46EF4360ED20(env, 38081, v392);
                                            }
                                            hm.pb[87] = v429;
                                            if (((int)(NativeSupport.raw(38084, v428))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v394 = NativeSupport.newString(stack);
                                                v428 = v394.intern();
                                                v396 = NewGlobalRef(v428);
                                                v428 = sub_46EF4360ED20(env, 38084, v396);
                                            }
                                            hm.pb[88] = v428;
                                            if (((int)(NativeSupport.raw(38085, v427))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v398 = NativeSupport.newString(stack);
                                                v427 = v398.intern();
                                                v400 = NewGlobalRef(v427);
                                                v427 = sub_46EF4360ED20(env, 38085, v400);
                                            }
                                            hm.pb[89] = v427;
                                            if (((int)(NativeSupport.raw(38087, v426))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v402 = NativeSupport.newString(stack);
                                                v426 = v402.intern();
                                                v404 = NewGlobalRef(v426);
                                                v426 = sub_46EF4360ED20(env, 38087, v404);
                                            }
                                            hm.pb[90] = v426;
                                            if (((int)(NativeSupport.raw(38088, v425))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v406 = NativeSupport.newString(stack);
                                                v425 = v406.intern();
                                                v408 = NewGlobalRef(v425);
                                                v425 = sub_46EF4360ED20(env, 38088, v408);
                                            }
                                            hm.pb[91] = v425;
                                            if (((int)(NativeSupport.raw(38091, v424))) != 0) {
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
                                                v410 = NativeSupport.newString(stack);
                                                v424 = v410.intern();
                                                v412 = NewGlobalRef(v424);
                                                v424 = sub_46EF4360ED20(env, 38091, v412);
                                            }
                                            hm.pb[92] = v424;
                                            if (((int)(NativeSupport.raw(38094, v423))) != 0) {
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
                                                v414 = NativeSupport.newString(stack);
                                                v423 = v414.intern();
                                                v416 = NewGlobalRef(v423);
                                                v423 = sub_46EF4360ED20(env, 38094, v416);
                                            }
                                            hm.pb[93] = v423;
                                            if (((int)(NativeSupport.raw(38096, v422))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v418 = NativeSupport.newString(stack);
                                                v422 = v418.intern();
                                                v420 = NewGlobalRef(v422);
                                                v422 = sub_46EF4360ED20(env, 38096, v420);
                                            }
                                            hm.pb[94] = v422;
                                            return;
                                        }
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
                            __rdtsc();
                            v78 = NativeSupport.newString(stack);
                            v505 = v78.intern();
                            v80 = NewGlobalRef(v505);
                            v505 = sub_46EF4360ED20(env, 37979, v80);
                            if (hm.yb != 0) {
                                // goto LABEL_54;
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

    // native EA: 0x46ef3a53a960  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class r(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = hm.q(arg0);
        v54 = v53;
        if (hm.pb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hm.pb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hm.pb[0] == 0) || (v15 = hm.pb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hm.pb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hm.class == 0) {
            // goto LABEL_41;
        }
        if (hm.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hm.yb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hm.class, hm.yb);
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
        if (hm.class == 0) {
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
        if (hm.class == 0) {
            // goto LABEL_41;
        }
        if (hm.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hm.class, hm.pb);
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

    // native EA: 0x46ef3a53b140  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field i(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3a53b5c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field j(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hm.class == 0) {
            // goto LABEL_4;
        }
        if (hm.i == 0) {
            // goto LABEL_4;
        }
        v30 = hm.i(arg0);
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
                if (hm.class == 0) {
                    // goto LABEL_4;
                }
                if (hm.j == 0) {
                    // goto LABEL_4;
                }
                v30 = hm.j(v30);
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

    // native EA: 0x46ef3a53b9a0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field s(long arg0, long arg1) {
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

        if (hm.class == 0) {
            // goto LABEL_4;
        }
        if (hm.q == 0) {
            // goto LABEL_4;
        }
        v150 = hm.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hm.pb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hm.pb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hm.pb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hm.pb[0] != 0) {
            v16 = hm.pb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hm.yb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hm.yb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hm.yb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hm.yb[0] != 0) {
                        v150 = hm.yb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hm.yb[0] != 0) {
                            v150 = hm.yb[0].substring(v151);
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
                            if (hm.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hm.r == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hm.r(v150);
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
                            if (hm.yb[0] != 0) {
                                v150 = hm.yb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hm.yb[0] != 0) {
                                    v150 = hm.yb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hm.yb[0] != 0) {
                                        v150 = hm.yb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hm.r(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hm.i == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hm.i(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hm.pb == 0) {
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
                                                if (hm.pb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hm.pb[(int)v151] = v124;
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
                                                        if (hm.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hm.j == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hm.j(v150);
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
                                            if (hm.yb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hm.yb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(37990, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 37990, v94);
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
                                                if (((int)(NativeSupport.raw(37993, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 37993, v148);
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
                                            if (hm.yb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hm.yb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hm.yb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hm.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hm.r == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hm.r(&0x6DDE0C33B3B61);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hm.yb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hm.class == 0) {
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
        v108 = hm.pb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hm.pb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hm.pb[0].getKey();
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

    // native EA: 0x46ef3a53d980  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method i(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3a53e100  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method j(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hm.class == 0) {
            // goto LABEL_4;
        }
        if (hm.i == 0) {
            // goto LABEL_4;
        }
        v37 = hm.i(arg0);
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
                if (hm.class == 0) {
                    // goto LABEL_4;
                }
                if (hm.j == 0) {
                    // goto LABEL_4;
                }
                v37 = hm.j(v37);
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

    // native EA: 0x46ef3a53e560  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method t(long arg0, long arg1) {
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

        if (hm.class == 0) {
            // goto LABEL_4;
        }
        if (hm.q == 0) {
            // goto LABEL_4;
        }
        v315 = hm.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hm.pb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hm.pb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hm.pb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hm.pb[0] == 0) || (v16 = hm.pb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hm.pb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hm.pb[0] != 0) {
                v315 = hm.pb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.yb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.yb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.yb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.yb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.yb[0].substring(v316);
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
        if (hm.class == 0) {
            // goto LABEL_4;
        }
        if (hm.r == 0) {
            // goto LABEL_4;
        }
        v315 = hm.r(v315);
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
        if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.yb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.yb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.yb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.yb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.yb[0].substring(v316);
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
                if (hm.class == 0) {
                    // goto LABEL_4;
                }
                if (hm.r == 0) {
                    // goto LABEL_4;
                }
                v315 = hm.r(v315);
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
        if (hm.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hm.i == 0) {
                // goto LABEL_4;
            }
            v315 = hm.i(&AbstractMap.SimpleImmutableEntry.yb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.yb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(38017, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 38017, v105);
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
            if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.yb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hm.r(&0x6DDE0C33B3B61);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.yb[0].getInterfaces();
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
                            if (hm.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hm.j == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hm.j(v315);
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
                        if (hm.pb == 0) {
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
                        if (hm.pb == 0) {
                            // goto LABEL_289;
                        }
                        hm.pb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(38019, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 38019, v172);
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
                        if (((int)(NativeSupport.raw(38021, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 38021, v197);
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
                        if (hm.pb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hm.pb[0].getName();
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
                        if (hm.pb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hm.pb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.yb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.yb[0][0];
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
                                if (((int)(NativeSupport.raw(38024, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 38024, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.yb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.yb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.yb[0].toString();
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
                        if (hm.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hm.r == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hm.r(&0x6DDE0C33B3B61);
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
            if (hm.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.pb == 0) {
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
        if (Class.pb == 0) {
            // goto LABEL_289;
        }
        Class.pb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a541a80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v15;
            long v19;
            long v20;
            long v24;
            long v27;
            long v34;
            long v39;
            long v45;
            long v46;
            long v49;
            byte v53;
            long v66;
            byte v70;
            long v90;
            long v92;
            long v93;
            long v95;
            long v101;
            long v105;
            long v108;
            long v110;
            long v111;
            long v113;
            long v119;
            long v123;
            long v129;
            long v133;
            long v138;
            long v139;
            long v140;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;

        v139 = 0;
        v138 = arg2.charAt(v139);
        if (((int)v138) <= 195) {
            if ((((int)v138) != 102) && (((int)v138) != 107)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 238) || (((int)v138) == 196)) {
            // label LABEL_11:
            if (hm.class == 0) {
                // goto LABEL_22;
            }
            if (hm.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (hm.s == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, hm.class, hm.s, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (hm.pb == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, hm.class, hm.pb);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (hm.q == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, hm.class, hm.q, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            if (v138 == 0) {
                // label LABEL_197:
                // label LABEL_198:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_17;
                // label LABEL_200:
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_198;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_17;
            }
            v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v53 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_17;
                }
                if (self.getValue == 0) {
                    // goto LABEL_17;
                }
                if (v138 == 0) {
                    // goto LABEL_197;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_17;
                }
                if (Class.class == 0) {
                    // goto LABEL_17;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_17;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_17;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getType();
                    switch (v138) {
                        case 238:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 196:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 107:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        default:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                    }
                    v138 = arg0.findStaticSetter(v138);
                    // goto LABEL_179;
                    // goto LABEL_17;
                    // goto LABEL_197;
                    // label LABEL_17:
                    v20 = NativeSupport.exceptionOccurred();
                    // label LABEL_201:
                    v27 = env;
                    if (Exception.class == 0) {
                        // goto LABEL_226;
                    }
                    if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                        // goto LABEL_26;
                    }
                    // label LABEL_227:
                    v105 = env;
                    // label LABEL_228:
                    NativeSupport.raw(a1, v20);
                    return null;
                }
        }
            // goto LABEL_198;
        }
        // label LABEL_18:
        if (hm.class == 0) {
            // goto LABEL_22;
        }
        if (hm.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hm.class, hm.t, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (hm.pb == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, hm.class, hm.pb);
        if (NativeSupport.hasException()) {
            // label LABEL_51:
            v46 = NativeSupport.exceptionOccurred();
            // label LABEL_223:
            v27 = env;
            if (Exception.class == 0) {
                // goto LABEL_226;
            }
            if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                // goto LABEL_27;
            }
            // goto LABEL_227;
        }
        v66 = env;
        if (hm.q == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, hm.class, hm.q, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (v46 != 0) {
            if ((((int)v139) >= v46.length) || (((int)v139) < 0)) {
                // goto LABEL_220;
            }
            v138 = v46[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_51;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getValue == 0) {
                    // goto LABEL_51;
                }
                if (v138 == 0) {
                    // goto LABEL_219;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (Class.class == 0) {
                    // goto LABEL_51;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_51;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_51;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_51;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_51;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (v138 == 239) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 237) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_51;
                                }
                                v138 = arg0.findSpecial(v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                // label LABEL_179:
                                if (arg3 != 0) {
                                    v139 = arg3.parameterCount();
                                    v139 = v139 - 2;
                                    v140 = 2;
                                    v119 = new Class[(int)v140];
                                    if (v119 != 0) {
                                        v142 = 0;
                                        v123 = env;
                                        v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v119[(int)v142] = v143;
                                        v142 = 1;
                                        v119[(int)v142] = Long.TYPE;
                                        v129 = env;
                                        if (dropArguments == 0) {
                                            v133 = NativeSupport.raw(a1);
                                            // goto LABEL_207;
                                        }
                                        v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                                        return null;
                                        // goto LABEL_206;
                                        // label LABEL_210:
                                        v133 = NativeSupport.raw(a1);
                                        // goto LABEL_207;
                                    }
                                } else {
                                    v123 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_210;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // label LABEL_206:
                                v133 = NativeSupport.exceptionOccurred();
                                // label LABEL_207:
                                v27 = env;
                                if (Exception.class == 0) {
                                    // goto LABEL_226;
                                }
                                if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                    // goto LABEL_27;
                                }
                                // goto LABEL_227;
                                // goto LABEL_219;
                                // label LABEL_109:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_223;
                            }
                        }
                    }
                    // goto LABEL_219;
                }
        }
            // goto LABEL_220;
        }
        // label LABEL_219:
        // label LABEL_220:
        v45 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_51;
        // label LABEL_222:
        v46 = NativeSupport.raw(a1);
        // goto LABEL_223;
        // label LABEL_48:
        v24 = NativeSupport.raw(a1);
        // label LABEL_23:
        v27 = env;
        if (Exception.class == 0) {
            // label LABEL_226:
            NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_227;
        }
        // label LABEL_26:
        // label LABEL_27:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_159;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(38028, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 38028, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(38029, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 38029, v110);
                }
                // goto LABEL_132;
            }
        }
        if (v93 == 0) {
            // goto LABEL_159;
        }
        v139 = v93.toString();
        // label LABEL_132:
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(38031, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 38031, v113);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_159;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_228;
        }
        // goto LABEL_159;
    }

    // native EA: 0x46ef3a5438a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = hm.e(arg0);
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

    // native EA: 0x46ef3a543f20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite h(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hm.class == 0) {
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
        if (hm.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, &aBxes[2]);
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
        if (((int)(NativeSupport.raw(38033, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 38033, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(38035, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 38035, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(38036, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 38036, v79);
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
            super.<init>(v86, hm.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a5450d0  (()V)
    // lift confidence: low
    private static void _1bd5f99123131813dcc50ae991fcf71b() {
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
            Object[] v278 = new Object[85];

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
        if (odd.dA == 0) {
            // goto LABEL_4;
        }
        v215 = odd.dA(v215);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hm.class == 0) {
            // goto LABEL_4;
        }
        if (hm.db == 0) {
            // goto LABEL_4;
        }
        hm.db = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 95;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v215 = new Object[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (hm.pb == 0) {
            // goto LABEL_4;
        }
        hm.pb = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 95;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v215 = new String[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (hm.yb == 0) {
            // goto LABEL_4;
        }
        hm.yb = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hm.y == 0) {
            // goto LABEL_4;
        }
        hm.y();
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
        if (hm.class == 0) {
            // goto LABEL_4;
        }
        if (hm.ob == 0) {
            // goto LABEL_4;
        }
        hm.ob = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hm.db == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hm.db ^ 0x1D68842B0927;
        if (((int)(NativeSupport.raw(38041, v241))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 38041, v51);
        }
        v215 = Cipher.getInstance(v31);
        v216 = (int)(((int)(v215 >>> 32)) >>> 32);
        v216 = 2;
        if (((int)(NativeSupport.raw(38043, v240))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 38043, v54);
        }
        v217.m256i_i64[0] = v36;
        v217.m256i_i64[0] = SecretKeyFactory.getInstance(v217);
        v217.m256i_i32[2] = 8;
        v40 = new byte[8];
        v217.m256i_i64[1] = v40;
        if (v40 != 0) {
            v217.m256i_i64[2] = v40;
            v217.m256i_i32[6] = 0;
            v42 = HIBYTE(hm.db);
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
            v215 = 40;
            v71 = new long[40];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v215 = 0;
            if (((int)(NativeSupport.raw(38046, v239))) != 0) {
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
                v73 = sub_46EF4360ED20(env, 38046, v76);
            }
            v215 = sub_46EF4360F510(env, v73);
            v216 = 0;
            v217.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v215 = v73.substring(v216);
            if (((int)(NativeSupport.raw(38056, v238))) != 0) {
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
                v85 = sub_46EF4360ED20(env, 38056, v88);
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
                                                                if (((int)(NativeSupport.raw(38059, v237))) != 0) {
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
                                                                    v165 = sub_46EF4360ED20(env, 38059, v172);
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
                                                                    hm.ib = v71;
                                                                    v208 = new ConcurrentHashMap();
                                                                    if (v208 != 0) {
                                                                        if (v208 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        hm.nb = v208;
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
                                                            if (((int)(NativeSupport.raw(38061, v236))) != 0) {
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
                                                                v175 = sub_46EF4360ED20(env, 38061, v178);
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
