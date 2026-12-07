package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Qc
public class Qc {

    public LM P; // La/LM;
    public P5 B; // La/P5;
    public LA k; // La/LA;
    public HO v; // La/HO;
    public HO a; // La/HO;
    public HO t; // La/HO;
    private Af h; // La/Af;
    private String R; // Ljava/lang/String;
    private String y; // Ljava/lang/String;
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Qc(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f66f0f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void h(Object[] arg0) {
            byte v11;
            long v14;
            long v18;
            long v26;
            long v32;
            long v38;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_54;
        }
        v14 = arg0[1].longValue();
        v18 = Qc.b ^ v14;
        if ((((int)0x2D4200000000) >= arg0.length) || (((int)0x2D4200000000) < 0)) {
            // goto LABEL_55;
        }
        if ((arg0[0x2D4200000000] instanceof Af) == 0) {
            // label LABEL_55:
            return;
        }
        self.h = arg0[0x2D4200000000];
        v26 = Long.valueOf(v18 ^ 0x36BDC3812311);
        // [invalid target] v18 ^ 0x36BDC3812311[0] = /*value unresolved*/ null;
        self.q(v18 ^ 0x36BDC3812311);
        return;
        v32 = Long.valueOf(v18 ^ 0x2D428C915246);
        // [invalid target] v18 ^ 0x2D428C915246[0] = /*value unresolved*/ null;
        self.s(v18 ^ 0x2D428C915246);
        return;
        v38 = Long.valueOf(v18 ^ 0xCBB23AD4488);
        // [invalid target] v18 ^ 0xCBB23AD4488[0] = /*value unresolved*/ null;
        self.p(v18 ^ 0xCBB23AD4488);
        return;
        // label LABEL_54:
        // goto LABEL_55;
    }

    // native EA: 0x46ef3f66fc80  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void p(Object[] arg0) {
            byte v7;
            long v14;
            long v15;
            long v18;
            long v22;
            long v27;
            long v28;
            long v33;
            long v35;
            long v37;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v61;
            long v63;
            long v70;
            long v78;
            long v91;
            long v93;
            long v99;
            long v101;
            long v105;
            long v110;
            long v111;
            long v118;
            long v120;
            long v121;
            long v123;
            long v125;
            long v127;
            long v132;
            long v133;
            long v137;
            long v138;
            long v142;
            long v144;
            long v151;
            long v156;
            long v165;
            long v167;
            long v173;
            long v176;
            long v178;
            long v185;
            long v190;
            long v199;
            long v201;
            long v207;
            long v209;
            long v214;
            long v216;
            long v228;
            long v233;
            long v235;
            long v240;
            long v248;
            long v253;
            long v256;
            long v261;
            long v265;
            long v268;
            long v272;
            long v285;
            long v287;
            long v289;
            long v291;
            long v299;
            long v304;
            long v308;
            long v314;
            long v316;
            long v318;
            long v325;
            long v333;
            long v343;
            long v345;
            long v349;
            long v354;
            long v357;
            long v359;
            long v365;
            long v366;
            long v367;
            long v368;
            long v371;
            long v372;
            long v373;
            long v376;

        v368 = 0;
        if (arg0 == 0) {
            // goto LABEL_122;
        }
        if (arg0.length <= 0) {
            // goto LABEL_122;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_122:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_145;
        }
        v367 = arg0[0].longValue();
        v14 = Qc.b ^ v367;
        if (self == 0) {
            v120 = env;
            if (NullPointerException.class == 0) {
                v118 = NativeSupport.raw(a1);
                // label LABEL_131:
                v125 = env;
                if (NumberFormatException.class != 0) {
                    if ((NativeSupport.raw(a1, v118, NumberFormatException.class)) != 0) {
                        // label LABEL_133:
                        if (((int)(NativeSupport.raw(66555, v365))) == 0) {
                            v142 = Object.lookup();
                            return;
                            v144 = new Class[3];
                            v144[0] = MethodHandles.Lookup.class;
                            v144[1] = String.class;
                            v144[2] = MethodType.class;
                            v151 = MethodType.methodType();
                            return;
                            v142.findStatic();
                            return;
                            v156 = new Class[3];
                            v156[0] = Object.class;
                            v156[1] = Long.TYPE;
                            v156[2] = Long.TYPE;
                            v165 = MethodType.methodType();
                            v167 = new Object[3];
                            v167[0] = v142;
                            v167[1] = "\u00d8";
                            v167[2] = v165;
                            v365 = InternalUtil.invokeMethodHandle();
                            v365 = InternalUtil.spreadOf();
                            v173 = NewGlobalRef(v365);
                            v365 = sub_46EF4360ED20(a1, 66555, v173);
                        }
                        v127 = new Object[3];
                        v127[0] = v118;
                        v132 = Long.valueOf();
                        v127[1] = v132;
                        v133 = Long.valueOf();
                        v127[2] = v133;
                        v137 = InternalUtil.invokeSpread();
                        if (v137 == 0) {
                            // goto LABEL_145;
                        }
                        v138 = env;
                        // label LABEL_150:
                        NativeSupport.raw(a1);
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v138 = env;
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
        }
        v118 = NativeSupport.exceptionOccurred();
        // goto LABEL_131;
        v366 = NativeSupport.getField(v137, v15);
        if (NativeSupport.hasException()) {
            // label LABEL_127:
            v121 = NativeSupport.exceptionOccurred();
            v123 = env;
            if ((NativeSupport.raw(a1, v121, NumberFormatException.class)) == 0) {
                // goto LABEL_180;
            }
            // goto LABEL_133;
        }
        if (v366 == 0) {
            return;
        }
        v18 = new ArrayList();
        if (v18 == 0) {
            return;
        }
        if (v18 == 0) {
            // goto LABEL_145;
        }
        super.<init>();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(66556, v365))) == 0) {
            v176 = Object.lookup();
            return;
            v178 = new Class[3];
            v178[0] = MethodHandles.Lookup.class;
            v178[1] = String.class;
            v178[2] = MethodType.class;
            v185 = MethodType.methodType();
            return;
            v176.findStatic();
            return;
            v190 = new Class[3];
            v190[0] = Object.class;
            v190[1] = Long.TYPE;
            v190[2] = Long.TYPE;
            v199 = MethodType.methodType();
            v201 = new Object[3];
            v201[0] = v176;
            v201[1] = "\u00ce";
            v201[2] = v199;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 66556, v207);
        }
        v22 = new Object[3];
        v22[0] = self.h;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66557, v365))) == 0) {
            v209 = Object.lookup();
            v214 = env;
            NativeSupport.raw(a1, Void.class);
            v216 = new Class[2];
            v216[0] = Object.class;
            v216[1] = Object.class;
            v372 = MethodType.methodType();
            v228 = new Class[3];
            v228[0] = List.class;
            v228[1] = String.class;
            v228[2] = Integer.class;
            v354 = (int)(((int)(v228 >>> 32)) >>> 32);
            v233 = MethodType.methodType();
            v354 = 6;
            v373 = MethodHandleNatives.linkMethodHandleConstant();
            v235 = new Class[2];
            v235[0] = String.class;
            v235[1] = Integer.class;
            v371 = MethodType.methodType();
            return;
            v240 = new Class[6];
            v240[0] = MethodHandles.Lookup.class;
            v240[1] = String.class;
            v240[2] = MethodType.class;
            v240[3] = MethodType.class;
            v240[4] = MethodHandle.class;
            v240[5] = MethodType.class;
            v248 = MethodType.methodType();
            return;
            v376 = v209.findStatic();
            return;
            v253 = new Class[1];
            v253[0] = List.class;
            v256 = MethodType.methodType();
            v261 = new Object[6];
            v261[0] = v209;
            v261[1] = "accept";
            v261[2] = v256;
            v261[3] = v372;
            v261[4] = v373;
            v261[5] = v371;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 66557, v265);
        }
        v35 = new Object[1];
        v35[0] = v18;
        v37 = InternalUtil.invokeSpread();
        if (v33 == 0) {
            // goto LABEL_145;
        }
        v33.forEach(v37);
        if (((int)(NativeSupport.raw(66560, v365))) == 0) {
            v268 = Object.lookup();
            v272 = new Class[1];
            v272[0] = Object.class;
            v371 = MethodType.methodType();
            return;
            v372 = new Class[0];
            v357 = (int)(((int)(v372 >>> 32)) >>> 32);
            v285 = MethodType.methodType();
            return;
            v357 = 5;
            v372 = MethodHandleNatives.linkMethodHandleConstant();
            v287 = new Class[1];
            v287[0] = C0O.class;
            v289 = MethodType.methodType();
            return;
            v291 = new Class[6];
            v291[0] = MethodHandles.Lookup.class;
            v291[1] = String.class;
            v291[2] = MethodType.class;
            v291[3] = MethodType.class;
            v291[4] = MethodHandle.class;
            v291[5] = MethodType.class;
            v299 = MethodType.methodType();
            return;
            v268.findStatic();
            return;
            v359 = new Class[0];
            v304 = MethodType.methodType();
            v308 = new Object[6];
            v308[0] = v268;
            v308[1] = "apply";
            v308[2] = v304;
            v308[3] = v371;
            v308[4] = v372;
            v308[5] = v289;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v314 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 66560, v314);
        }
        v41 = new Object[0];
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66561, v365))) == 0) {
            v316 = Object.lookup();
            return;
            v318 = new Class[3];
            v318[0] = MethodHandles.Lookup.class;
            v318[1] = String.class;
            v318[2] = MethodType.class;
            v325 = MethodType.methodType();
            return;
            v371 = v316.findStatic();
            v333 = new Class[5];
            v333[0] = Object.class;
            v333[1] = Object.class;
            v333[2] = Object.class;
            v333[3] = Long.TYPE;
            v333[4] = Long.TYPE;
            v343 = MethodType.methodType();
            v345 = new Object[3];
            v345[0] = v316;
            v345[1] = "\u00ce";
            v345[2] = v343;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 66561, v349);
        }
        v47 = new Object[5];
        v47[0] = self.P;
        v47[1] = v18;
        v47[2] = v45;
        v52 = Long.valueOf();
        v47[3] = v52;
        v53 = Long.valueOf();
        v47[4] = v53;
        InternalUtil.invokeSpread();
        if (v18 != 0) {
            v367 = (int)(v18.isEmpty());
            if (((int)(NativeSupport.raw(66563, v365))) == 0) {
                v61 = Object.lookup();
                return;
                v63 = new Class[3];
                v63[0] = MethodHandles.Lookup.class;
                v63[1] = String.class;
                v63[2] = MethodType.class;
                v70 = MethodType.methodType();
                return;
                v61.findStatic();
                v78 = new Class[4];
                v78[0] = Object.class;
                v78[1] = Boolean.TYPE;
                v78[2] = Long.TYPE;
                v78[3] = Long.TYPE;
                v91 = MethodType.methodType();
                v93 = new Object[3];
                v93[0] = v61;
                v93[1] = "\u00ce";
                v93[2] = v91;
                v365 = InternalUtil.invokeMethodHandle();
                v365 = InternalUtil.spreadOf();
                v99 = NewGlobalRef(v365);
                v365 = sub_46EF4360ED20(a1, 66563, v99);
            }
            v101 = new Object[4];
            v101[0] = self.t;
            v105 = Boolean.valueOf();
            v101[1] = v105;
            v110 = Long.valueOf();
            v101[2] = v110;
            v111 = Long.valueOf();
            v101[3] = v111;
            InternalUtil.invokeSpread();
            return;
        }
        // label LABEL_145:
    }

    // native EA: 0x46ef3f674160  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void z(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v28;
            long v30;
            long v32;
            long v34;
            long v35;

        if (arg0 == 0) {
            // goto LABEL_29;
        }
        if (arg0.length <= 0) {
            // goto LABEL_29;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_29:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_31;
        }
        v11 = arg0[0].longValue();
        v34.m256i_i64[1] = 0x4A2B3E7AE184;
        v34.m256i_i64[0] = (v11 ^ Qc.b) ^ 0x4A2B3E7AE184;
        if (((int)(NativeSupport.raw(66558, v32))) != 0) {
        } else {
            v28 = NativeSupport.newString(0);
            v32 = v28.intern();
            v30 = NewGlobalRef(v32);
            v16 = sub_46EF4360ED20(env, 66558, v30);
        }
        v34.m256i_i64[1] = v16;
        v34.m256i_i64[2] = new Object[2];
        if (v34.m256i_i64[2] == 0) {
            return;
        }
        *(v34.m256i_u64[2]) = *(v34.m256i_u64[1]);
        v34.m256i_i64[1] = v34.m256i_i64[3];
        v35 = 1;
        v34.m256i_i64[3] = v35;
        if (v34.m256i_i64[1] == 0) {
            // label LABEL_31:
            return;
        }
        v34.m256i_i64[3][0] = /*value unresolved*/ null;
        *(v34.m256i_u64[1]) = *v34.m256i_i8;
        v34.m256i_i64[0] = v34.m256i_i64[2];
        *(v34.m256i_u64[2]) = *(v34.m256i_u64[1]);
        v34.m256i_i64[1] = v34.m256i_i64[3];
        v34.m256i_i64[2] = Long.valueOf(v34.m256i_u64[2]);
        v34.m256i_i32[6] = 0;
        v34.m256i_i64[2] = v34.m256i_i64[3];
        v34.m256i_i64[3] = v34.m256i_i64[2];
        v34.m256i_i64[1][0] = /*value unresolved*/ null;
        self.Y(v34);
        return;
        // goto LABEL_31;
    }

    // native EA: 0x46ef3f674710  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Y(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            byte v30;
            long v38;
            long v39;
            long v45;
            long v46;
            long v50;
            long v58;
            long v61;
            long v63;
            long v68;
            long v70;
            long v77;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v104;
            long v105;
            long v106;
            long v108;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            long v125;
            long v126;
            long v128;
            byte v129;
            long v131;
            long v132;
            long v134;
            long v136;
            long v138;
            long v139;
            long v145;
            long v147;
            long v151;
            long v156;
            long v157;
            long v161;
            long v163;
            long v169;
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
            long v206;
            long v207;
            long v211;
            long v213;
            long v215;
            long v222;
            long v227;
            long v236;
            long v238;
            long v244;
            long v245;
            long v248;
            long v250;
            long v252;
            long v254;
            long v259;
            long v260;
            long v264;
            long v267;
            long v269;
            long v276;
            long v281;
            long v290;
            long v292;
            long v298;
            long v300;
            long v306;
            long v314;
            long v317;
            long v318;
            long v324;
            long v325;
            long v329;
            long v331;
            long v332;
            long v334;
            long v341;
            long v343;
            long v349;
            long v350;
            long v355;
            long v357;
            long v360;
            long v362;
            long v368;
            long v371;
            long v376;
            long v377;
            long v381;
            long v383;
            long v385;
            long v392;
            long v397;
            long v406;
            long v408;
            long v414;
            byte v417;
            long v421;
            long v423;
            long v429;
            long v433;
            long v442;
            long v444;
            long v450;
            long v452;
            long v457;
            long v458;
            long v462;
            byte v465;
            long v474;
            long v476;
            long v477;
            long v478;
            long v481;
            long v483;
            long v485;
            long v492;
            long v500;
            long v510;
            long v512;
            long v518;
            long v520;
            long v525;
            long v526;
            long v533;
            long v535;
            long v542;
            long v550;
            long v563;
            long v565;
            long v571;
            long v573;
            long v577;
            long v582;
            long v583;
            long v588;
            long v590;
            long v594;
            long v601;
            long v603;
            long v604;
            long v607;
            long v610;

        v604 = 0;
        if (arg0 == 0) {
            // goto LABEL_90;
        }
        if (arg0.length <= 0) {
            // goto LABEL_90;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_90:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_274;
        }
        v603 = arg0[0].longValue();
        v15 = Qc.b ^ v603;
        if (((int)(NativeSupport.raw(66559, v601))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v607 = v68.findStatic();
            return;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v68;
            v93[1] = "\u00d8";
            v93[2] = v91;
            v601 = InternalUtil.invokeMethodHandle();
            v601 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 66559, v99);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v604 = 1;
        if ((((int)v604) >= arg0.length) || (((int)v604) < 0)) {
            // goto LABEL_275;
        }
        v603 = arg0[v604];
        v30 = v603 instanceof CharSequence;
        if (v30 == 0) {
            // goto LABEL_275;
        }
        if (v603 == 0) {
            // label LABEL_274:
            // label LABEL_275:
            return;
        }
        v603 = v603.toString();
        if (v27 == 0) {
            // goto LABEL_37;
        }
        // goto LABEL_32;
        v104 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_122:
            v105 = NativeSupport.exceptionOccurred();
            // goto LABEL_123;
        }
        // label LABEL_32:
        if (self.h == 0) {
            return;
        }
        // label LABEL_37:
        if (self == 0) {
            v125 = env;
            if (NullPointerException.class == 0) {
                v106 = NativeSupport.raw(a1);
                v134 = env;
                if (NumberFormatException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                if ((NativeSupport.raw(a1, v106, NumberFormatException.class)) == 0) {
                    // goto LABEL_155;
                }
                // label LABEL_263:
                if (((int)(NativeSupport.raw(66569, v601))) == 0) {
                    v267 = Object.lookup();
                    return;
                    v269 = new Class[3];
                    v269[0] = MethodHandles.Lookup.class;
                    v269[1] = String.class;
                    v269[2] = MethodType.class;
                    v276 = MethodType.methodType();
                    return;
                    v267.findStatic();
                    return;
                    v281 = new Class[3];
                    v281[0] = Object.class;
                    v281[1] = Long.TYPE;
                    v281[2] = Long.TYPE;
                    v290 = MethodType.methodType();
                    v292 = new Object[3];
                    v292[0] = v267;
                    v292[1] = "\u00d8";
                    v292[2] = v290;
                    v601 = InternalUtil.invokeMethodHandle();
                    v601 = InternalUtil.spreadOf();
                    v298 = NewGlobalRef(v601);
                    v601 = sub_46EF4360ED20(a1, 66569, v298);
                }
                v254 = new Object[3];
                v254[0] = v106;
                v259 = Long.valueOf();
                v254[1] = v259;
                v260 = Long.valueOf();
                v254[2] = v260;
                v264 = InternalUtil.invokeSpread();
                if (v264 != 0) {
                    // goto LABEL_395;
                }
                // goto LABEL_274;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_141:
                v126 = NativeSupport.exceptionOccurred();
                // label LABEL_142:
                v128 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_516;
                }
                if ((NativeSupport.raw(a1, v126, NumberFormatException.class)) == 0) {
                    // goto LABEL_155;
                }
                // goto LABEL_263;
            }
        }
        v603 = 0x2C91D7B203576576.h;
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (((int)(NativeSupport.raw(66566, v601))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_141;
            }
            if (lookup == 0) {
                // goto LABEL_141;
            }
            v136 = Object.lookup();
            // goto LABEL_141;
            v138 = env;
            if (Class.class == 0) {
                // goto LABEL_249;
            }
            v139 = NativeSupport.raw(a1, 3, Class.class, 0);
            v138 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v138 = env;
            if (String.class == 0) {
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, v139, 1, String.class);
            v138 = env;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, v139, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_141;
            }
            v145 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            // goto LABEL_141;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            v147 = env;
            if (self.findStatic == 0) {
                v126 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v588 = NativeSupport.raw(a1, aBxes);
            v136.findStatic();
            // goto LABEL_141;
            v138 = env;
            if (Class.class == 0) {
                // goto LABEL_249;
            }
            v151 = NativeSupport.raw(a1, 3, Class.class, 0, v588, v145, MethodHandles.Lookup.class, v601);
            v138 = env;
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, v151, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            v156 = env;
            if (Long.TYPE == 0) {
                v126 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v151[1] = v157;
            v151[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            v138 = env;
            if (Object.class == 0) {
                // label LABEL_249:
                v126 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v163 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
            v163[0] = v136;
            v163[1] = "\u00ce";
            v163[2] = v161;
            if (InternalUtil.class == 0) {
                // goto LABEL_141;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_141;
            }
            v601 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_141;
            }
            v601 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            v169 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 66566, v169);
        }
        v38 = env;
        if (Object.class == 0) {
            v245 = NativeSupport.raw(a1);
            // label LABEL_261:
            v252 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_396;
            }
            if ((NativeSupport.raw(a1, v245, NumberFormatException.class)) == 0) {
                // goto LABEL_155;
            }
            // goto LABEL_263;
        }
        v39 = NativeSupport.raw(a1, 3, Object.class, 0);
        v39[0] = v603;
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        v46 = Long.valueOf();
        v39[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (v50 != 0) {
            v603 = v50.containsKey(v603);
            if (((int)v603) != 0) {
            }
            if (v264 == 0) {
                v58 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_334;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
            }
            v264.R = v603;
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (self == 0) {
                v58 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_334;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (self == 0) {
                v58 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_334;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (self.B != 0) {
                self.B.c(self.R);
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                // label LABEL_76:
                if (v27 == 0) {
                    // label LABEL_482:
                    v465 = self instanceof Integer;
                    if (v465 == 0) {
                        // label LABEL_505:
                        // label LABEL_506:
                        return;
                        return;
                    }
                    if (self == 0) {
                        // label LABEL_491:
                        // goto LABEL_505;
                    }
                    v603 = self.intValue();
                    v603 = Integer.toString(v603);
                    // goto LABEL_520;
                }
                // goto LABEL_611;
                v61 = env;
                if (NullPointerException.class == 0) {
                    v63 = NativeSupport.raw(a1);
                    // label LABEL_428:
                    v108 = env;
                    if ((NativeSupport.raw(a1, v63, NumberFormatException.class)) == 0) {
                        v417 = v63 instanceof NumberFormatException;
                        // goto LABEL_514;
                    }
                    // goto LABEL_337;
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_611:
                if (v603.R != 0) {
                    if (self == 0) {
                    }
                    if (((int)(NativeSupport.raw(66578, v601))) == 0) {
                        v421 = Object.lookup();
                        return;
                        v423 = new Class[3];
                        v423[0] = MethodHandles.Lookup.class;
                        v423[1] = String.class;
                        v423[2] = MethodType.class;
                        v429 = MethodType.methodType();
                        return;
                        v607 = v421.findStatic();
                        return;
                        v433 = new Class[3];
                        v433[0] = Object.class;
                        v433[1] = Long.TYPE;
                        v433[2] = Long.TYPE;
                        v442 = MethodType.methodType();
                        v444 = new Object[3];
                        v444[0] = v421;
                        v444[1] = "\u00ce";
                        v444[2] = v442;
                        v601 = InternalUtil.invokeMethodHandle();
                        v601 = InternalUtil.spreadOf();
                        v450 = NewGlobalRef(v601);
                        v601 = sub_46EF4360ED20(a1, 66578, v450);
                    }
                    v452 = new Object[3];
                    v452[0] = self.h;
                    v457 = Long.valueOf();
                    v452[1] = v457;
                    v458 = Long.valueOf();
                    v452[2] = v458;
                    v462 = InternalUtil.invokeSpread();
                    if (v462 == 0) {
                        // goto LABEL_506;
                        return;
                    }
                    v603 = v462.get(v603);
                    // goto LABEL_482;
                }
                if (((int)(NativeSupport.raw(66575, v610))) != 0) {
                    // label LABEL_519:
                    // label LABEL_520:
                    if (((int)(NativeSupport.raw(66579, v601))) == 0) {
                        v483 = Object.lookup();
                        return;
                        v485 = new Class[3];
                        v485[0] = MethodHandles.Lookup.class;
                        v485[1] = String.class;
                        v485[2] = MethodType.class;
                        v492 = MethodType.methodType();
                        return;
                        v607 = v483.findStatic();
                        v500 = new Class[4];
                        v500[0] = Object.class;
                        v500[1] = Object.class;
                        v500[2] = Long.TYPE;
                        v500[3] = Long.TYPE;
                        v510 = MethodType.methodType();
                        v512 = new Object[3];
                        v512[0] = v483;
                        v512[1] = "\u00ce";
                        v512[2] = v510;
                        v601 = InternalUtil.invokeMethodHandle();
                        v601 = InternalUtil.spreadOf();
                        v518 = NewGlobalRef(v601);
                        v601 = sub_46EF4360ED20(a1, 66579, v518);
                    }
                    v520 = new Object[4];
                    v520[0] = self.k;
                    v520[1] = v610;
                    v525 = Long.valueOf();
                    v520[2] = v525;
                    v526 = Long.valueOf();
                    v520[3] = v526;
                    InternalUtil.invokeSpread();
                    v603 = 1;
                    if (((int)(NativeSupport.raw(66581, v601))) == 0) {
                        v533 = Object.lookup();
                        return;
                        v535 = new Class[3];
                        v535[0] = MethodHandles.Lookup.class;
                        v535[1] = String.class;
                        v535[2] = MethodType.class;
                        v542 = MethodType.methodType();
                        return;
                        v533.findStatic();
                        v550 = new Class[4];
                        v550[0] = Object.class;
                        v550[1] = Boolean.TYPE;
                        v550[2] = Long.TYPE;
                        v550[3] = Long.TYPE;
                        v563 = MethodType.methodType();
                        v565 = new Object[3];
                        v565[0] = v533;
                        v565[1] = "\u00ce";
                        v565[2] = v563;
                        v601 = InternalUtil.invokeMethodHandle();
                        v601 = InternalUtil.spreadOf();
                        v571 = NewGlobalRef(v601);
                        v601 = sub_46EF4360ED20(a1, 66581, v571);
                    }
                    v573 = new Object[4];
                    v573[0] = self.v;
                    v577 = Boolean.valueOf();
                    v573[1] = v577;
                    v582 = Long.valueOf();
                    v573[2] = v582;
                    v583 = Long.valueOf();
                    v573[3] = v583;
                    InternalUtil.invokeSpread();
                    return;
                }
                __rdtsc();
                v478 = NativeSupport.newString(&49);
                v610 = v478.intern();
                v481 = NewGlobalRef(v610);
                v477 = sub_46EF4360ED20(a1, 66575, v481);
                // goto LABEL_519;
                v106 = NativeSupport.exceptionOccurred();
                v128 = env;
                v417 = NativeSupport.raw(a1, v106, NumberFormatException.class);
                // label LABEL_514:
                if (v417 == 0) {
                    // goto LABEL_155;
                }
                // goto LABEL_383;
                // label LABEL_516:
                NativeSupport.raw(a1);
                // goto LABEL_155;
                v63 = NativeSupport.exceptionOccurred();
                // goto LABEL_428;
                // goto LABEL_321;
                // goto LABEL_333;
                v58 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_76;
                // label LABEL_321:
                v106 = NativeSupport.exceptionOccurred();
                v128 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_516;
                }
                if ((NativeSupport.raw(a1, v106, NumberFormatException.class)) == 0) {
                    // goto LABEL_155;
                }
                // label LABEL_337:
                if (((int)(NativeSupport.raw(66573, v601))) != 0) {
                    // goto LABEL_338;
                }
                if (Object.class == 0) {
                    // goto LABEL_354;
                }
                if (lookup == 0) {
                    // goto LABEL_354;
                }
                v331 = Object.lookup();
                // goto LABEL_354;
                v317 = env;
                if (Class.class == 0) {
                    // goto LABEL_380;
                }
                v334 = NativeSupport.raw(a1, 3, Class.class, 0);
                v317 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, v334, 0, MethodHandles.Lookup.class);
                v317 = env;
                if (String.class == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, v334, 1, String.class);
                v317 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, v334, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_354;
                }
                v341 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                // goto LABEL_354;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_354;
                }
                v343 = env;
                if (self.findStatic == 0) {
                    v332 = NativeSupport.raw(a1);
                    // goto LABEL_381;
                }
                v594 = NativeSupport.raw(a1, aBxes);
                v331.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                if (NumberFormatException.class == 0) {
                    v106 = NativeSupport.exceptionOccurred();
                    // goto LABEL_155;
                }
                v349 = env;
                v350 = NativeSupport.raw(a1, 3, Class.class, 0, v594, v341, MethodHandles.Lookup.class);
                v349 = env;
                NativeSupport.raw(a1, v350, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_379;
                }
                v355 = env;
                if (Long.TYPE == 0) {
                    v368 = NativeSupport.raw(a1);
                    // label LABEL_497:
                    if ((v368 instanceof NumberFormatException) != 0) {
                        // goto LABEL_384;
                    }
                    // label LABEL_318:
                    Throw(v368);
                    return;
                }
                v357 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v350[1] = v357;
                v350[2] = Long.TYPE;
                // label LABEL_379:
                // goto LABEL_497;
                v349 = env;
                v362 = NativeSupport.raw(a1, 3, Object.class, 0, v350);
                v362[0] = v331;
                v362[1] = "\u00d8";
                v362[2] = v360;
                v601 = InternalUtil.invokeMethodHandle();
                v601 = InternalUtil.spreadOf();
                v476 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 66573, v476);
                // label LABEL_338:
                v317 = env;
                v318 = NativeSupport.raw(a1, 3, Object.class, 0);
                v318[0] = v368;
                if (Long.class == 0) {
                    // goto LABEL_354;
                }
                if (Long.class == 0) {
                    // goto LABEL_354;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_354;
                }
                v324 = Long.valueOf();
                v318[1] = v324;
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                v325 = Long.valueOf();
                v318[2] = v325;
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_354;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_354;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_354;
                }
                v329 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                if (v329 != 0) {
                    Throw();
                    // label LABEL_354:
                    v332 = NativeSupport.exceptionOccurred();
                    // goto LABEL_381;
                }
                v474 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_354;
                v332 = NativeSupport.raw(a1);
                // label LABEL_381:
                v252 = env;
                if ((NativeSupport.raw(a1, v332, NumberFormatException.class)) != 0) {
                    // label LABEL_383:
                    // label LABEL_384:
                    if (((int)(NativeSupport.raw(66577, v601))) == 0) {
                        v383 = Object.lookup();
                        return;
                        v385 = new Class[3];
                        v385[0] = MethodHandles.Lookup.class;
                        v385[1] = String.class;
                        v385[2] = MethodType.class;
                        v392 = MethodType.methodType();
                        return;
                        v383.findStatic();
                        return;
                        v397 = new Class[3];
                        v397[0] = Object.class;
                        v397[1] = Long.TYPE;
                        v397[2] = Long.TYPE;
                        v406 = MethodType.methodType();
                        v408 = new Object[3];
                        v408[0] = v383;
                        v408[1] = "\u00d8";
                        v408[2] = v406;
                        v601 = InternalUtil.invokeMethodHandle();
                        v601 = InternalUtil.spreadOf();
                        v414 = NewGlobalRef(v601);
                        v601 = sub_46EF4360ED20(a1, 66577, v414);
                    }
                    v371 = new Object[3];
                    v371[0] = v332;
                    v376 = Long.valueOf();
                    v371[1] = v376;
                    v377 = Long.valueOf();
                    v371[2] = v377;
                    v381 = InternalUtil.invokeSpread();
                    if (v381 != 0) {
                        // label LABEL_395:
                        Throw();
                        return;
                    }
                    // goto LABEL_491;
                }
                // label LABEL_155:
                Throw(v332);
                return;
                // label LABEL_396:
                NativeSupport.raw(a1);
                // goto LABEL_155;
                // label LABEL_380:
                v332 = NativeSupport.raw(a1);
                // goto LABEL_381;
                // goto LABEL_379;
                v368 = NativeSupport.raw(a1);
                // goto LABEL_497;
                // label LABEL_334:
                v314 = NativeSupport.raw(a1);
                // goto LABEL_335;
            }
            v58 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_333:
            v314 = NativeSupport.exceptionOccurred();
            // label LABEL_335:
            v252 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_396;
            }
            if ((NativeSupport.raw(a1, v314, NumberFormatException.class)) == 0) {
                // goto LABEL_155;
            }
            // goto LABEL_337;
            // goto LABEL_141;
        }
        v250 = env;
        if (NullPointerException.class == 0) {
            v245 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v245 = NativeSupport.exceptionOccurred();
        // goto LABEL_261;
        // goto LABEL_122;
        v105 = NativeSupport.raw(a1);
        // label LABEL_123:
        v108 = env;
        if (NumberFormatException.class == 0) {
            // label LABEL_431:
            NativeSupport.raw(a1);
            // goto LABEL_432;
        }
        if ((NativeSupport.raw(a1, v105, NumberFormatException.class)) != 0) {
            if (((int)(NativeSupport.raw(66562, v601))) != 0) {
                // goto LABEL_126;
            }
            // label LABEL_149:
            v132 = NativeSupport.exceptionOccurred();
            // label LABEL_204:
            v128 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_516;
            }
            v129 = NativeSupport.raw(a1, v132, NumberFormatException.class);
            // goto LABEL_206;
            v111 = env;
            if (Class.class == 0) {
                // goto LABEL_203;
            }
            v171 = NativeSupport.raw(a1, 3, Class.class, 0);
            v111 = env;
            // label LABEL_203:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_204;
            NativeSupport.raw(a1, v171, 2, v174);
            if (methodType == 0) {
                // goto LABEL_149;
            }
            v178 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
            // goto LABEL_149;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_149;
            }
            v180 = env;
            if (self.findStatic == 0) {
                v132 = NativeSupport.raw(a1);
                // goto LABEL_204;
            }
            v590 = NativeSupport.raw(a1, aBxes);
            v131.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
            if (NumberFormatException.class == 0) {
                v106 = NativeSupport.exceptionOccurred();
                // label LABEL_432:
                // goto LABEL_155;
            }
            v186 = env;
            v187 = NativeSupport.raw(a1, 3, Class.class, 0, v590, v178, MethodHandles.Lookup.class, v601);
            v186 = env;
            NativeSupport.raw(a1, v187, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_202;
            }
            v192 = env;
            if (Long.TYPE == 0) {
                v198 = NativeSupport.raw(a1);
                // goto LABEL_316;
            }
            v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v187[1] = v194;
            v187[2] = Long.TYPE;
            // label LABEL_202:
            // label LABEL_316:
            if ((v198 instanceof NumberFormatException) == 0) {
                // goto LABEL_318;
            }
            // goto LABEL_208;
            v186 = env;
            v300 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
            v300[0] = v131;
            v300[1] = "\u00d8";
            v300[2] = v197;
            v601 = InternalUtil.invokeMethodHandle();
            v601 = InternalUtil.spreadOf();
            v306 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 66562, v306);
            // label LABEL_126:
            v111 = env;
            v112 = NativeSupport.raw(a1, 3, Object.class, 0);
            v112[0] = v198;
            v118 = Long.valueOf();
            v112[1] = v118;
            v119 = Long.valueOf();
            v112[2] = v119;
            v123 = InternalUtil.invokeSpread();
            if (v123 != 0) {
                Throw();
            } else {
                v248 = env;
                if (NullPointerException.class == 0) {
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_204;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_149;
            // goto LABEL_203;
            // goto LABEL_202;
            v198 = NativeSupport.raw(a1);
            // goto LABEL_316;
        }
        v129 = v106 instanceof NumberFormatException;
        // label LABEL_206:
        if (v129 == 0) {
            // goto LABEL_155;
        }
        // label LABEL_208:
        if (((int)(NativeSupport.raw(66565, v601))) == 0) {
            v213 = Object.lookup();
            return;
            v215 = new Class[3];
            v215[0] = MethodHandles.Lookup.class;
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v222 = MethodType.methodType();
            return;
            v213.findStatic();
            return;
            v227 = new Class[3];
            v227[0] = Object.class;
            v227[1] = Long.TYPE;
            v227[2] = Long.TYPE;
            v236 = MethodType.methodType();
            v238 = new Object[3];
            v238[0] = v213;
            v238[1] = "\u00d8";
            v238[2] = v236;
            v601 = InternalUtil.invokeMethodHandle();
            v601 = InternalUtil.spreadOf();
            v244 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 66565, v244);
        }
        v201 = new Object[3];
        v201[0] = v106;
        v206 = Long.valueOf();
        v201[1] = v206;
        v207 = Long.valueOf();
        v201[2] = v207;
        v211 = InternalUtil.invokeSpread();
        if (v211 != 0) {
            // goto LABEL_395;
        }
        // goto LABEL_506;
    }

    // native EA: 0x46ef3f67b660  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void i(Object[] arg0) {
            byte v11;
            byte v19;
            long v22;
            long v28;
            long v32;
            long v37;
            long v38;
            long v49;
            long v51;
            long v57;
            long v65;
            long v76;
            long v79;
            long v81;
            long v87;
            Object[] v91 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_44;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_45;
        }
        v19 = arg0[0] instanceof CharSequence;
        if (v19 == 0) {
            // label LABEL_45:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_44:
            // goto LABEL_45;
        }
        v22 = arg0[0].toString();
        self.y = v22;
        if (((int)(NativeSupport.raw(66564, stack))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v57 = MethodType.methodType();
            return;
            v49.findStatic();
            v65 = new Class[4];
            v65[0] = Object.class;
            v65[1] = Boolean.TYPE;
            v76 = GetStaticObjectField(Long.class);
            v65[2] = v76;
            v65[3] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v49;
            v81[1] = "\u00ce";
            v81[2] = v79;
            v87 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v28 = new Object[4];
        v28[0] = self.a;
        v32 = Boolean.valueOf();
        v28[1] = v32;
        v37 = Long.valueOf();
        v28[2] = v37;
        v38 = Long.valueOf();
        v28[3] = v38;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3f67c570  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void o(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            boolean v30;
            long v35;
            long v37;
            long v38;
            long v40;
            long v43;
            long v44;
            long v50;
            long v51;
            long v55;
            long v60;
            long v62;
            long v65;
            long v71;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            byte v93;
            long v95;
            long v96;
            long v98;
            long v101;
            long v105;
            long v107;
            long v112;
            long v113;
            long v118;
            long v120;
            long v123;
            long v124;
            long v126;
            long v128;
            long v133;
            long v134;
            long v138;
            long v140;
            long v142;
            long v149;
            long v154;
            long v163;
            long v165;
            long v171;
            int v174;
            long v182;
            long v184;
            long v186;
            long v192;
            long v196;
            long v200;
            long v201;
            long v203;
            long v204;

        v203.m256i_i64[0] = arg0;
        v203.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 0) {
            // goto LABEL_54;
        }
        v203.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_54:
            return;
        }
        if (v203.m256i_i64[0] == 0) {
            // goto LABEL_177;
        }
        v203.m256i_i64[0] = v203.m256i_i64[0].longValue();
        v15 = Qc.b ^ v203.m256i_i64[0];
        v203.m256i_i64[1] = 0x1C802069F75E;
        v203.m256i_i64[0] = v15;
        if (((int)(NativeSupport.raw(66567, v201))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v71 = MethodType.methodType();
            v200 = v60.findStatic();
            return;
            v74 = new Class[2];
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v60;
            v85[1] = "\u00d8";
            v85[2] = v83;
            v201 = InternalUtil.invokeMethodHandle();
            v201 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v201);
            v201 = sub_46EF4360ED20(a1, 66567, v91);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v203.m256i_i64[0] = self;
        v203.m256i_i64[0] = v203.m256i_i64[0].y;
        v30 = v27 == 0;
        if (v30) {
            // goto LABEL_165;
        }
        v203.m256i_i64[0] = v15 ^ 0x1C802069F75E;
        v203.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_34;
        }
        v203.m256i_i64[1] = new Object[v203.m256i_u32[2]];
        if (v203.m256i_i64[1] == 0) {
            // goto LABEL_34;
        }
        *(v203.m256i_u64[1]) = *v203.m256i_i8;
        v203.m256i_i64[0] = v203.m256i_i64[2];
        *(v203.m256i_u64[2]) = *(v203.m256i_u64[1]);
        v203.m256i_i64[1] = v203.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_34;
        }
        if (Long.class == 0) {
            // goto LABEL_34;
        }
        v35 = env;
        if (Long.valueOf != 0) {
            v203.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v203.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            v203.m256i_i32[6] = 0;
            v203.m256i_i64[2] = v203.m256i_i64[3];
            v203.m256i_i64[3] = v203.m256i_i64[2];
            v203.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (Qc.class == 0) {
                // goto LABEL_34;
            }
            if (self.s == 0) {
                // goto LABEL_34;
            }
            self.s(v203);
            if (v203.m256i_i64[0] == 0) {
                return;
            }
            // label LABEL_165:
            v203.m256i_i64[0] = v15 ^ 0x1AD17B4F0005;
            v203.m256i_i64[1] = v203.m256i_i64[0];
            v203.m256i_i32[4] = 2;
            v203.m256i_i64[2] = new Object[v203.m256i_u32[4]];
            if (v203.m256i_i64[2] == 0) {
                return;
            }
            v174 = *(v203.m256i_u64[1]);
            v203.m256i_i64[1] = v203.m256i_i64[2];
            v203.m256i_i64[2] = *((v174) + 1);
            v204 = 1;
            v203.m256i_i64[3] = v204;
            if ((*((v174) + 1)) != 0) {
                *((v174) + 1)[0] = /*value unresolved*/ null;
                *(v203.m256i_u64[1]) = *v203.m256i_i8;
                v203.m256i_i64[0] = v203.m256i_i64[2];
                *(v203.m256i_u64[2]) = *(v203.m256i_u64[1]);
                v203.m256i_i64[1] = v203.m256i_i64[3];
                v203.m256i_i64[2] = Long.valueOf(v203.m256i_u64[2]);
                v203.m256i_i32[6] = 0;
                v203.m256i_i64[2] = v203.m256i_i64[3];
                v203.m256i_i64[3] = v203.m256i_i64[2];
                v203.m256i_i64[1][0] = /*value unresolved*/ null;
                self.Y(v203);
                return;
                // goto LABEL_177;
                return;
            }
            // label LABEL_177:
            return;
            // goto LABEL_34;
            v182 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_34:
            v37 = NativeSupport.exceptionOccurred();
            // goto LABEL_35;
            v37 = NativeSupport.raw(a1);
        } else {
            v37 = NativeSupport.raw(a1);
        }
        // label LABEL_35:
        v40 = env;
        if (NumberFormatException.class != 0) {
            if ((NativeSupport.raw(a1, v37, NumberFormatException.class)) == 0) {
                v93 = v37 instanceof NumberFormatException;
                // label LABEL_115:
                if (v93 != 0) {
                    // label LABEL_117:
                    v203.m256i_i64[0] = 0x2CA6EA247AD36541;
                    v203.m256i_i64[1] = v15;
                    if (((int)(NativeSupport.raw(66570, v201))) == 0) {
                        v140 = Object.lookup();
                        return;
                        v142 = new Class[3];
                        v142[0] = MethodHandles.Lookup.class;
                        v142[1] = String.class;
                        v142[2] = MethodType.class;
                        v149 = MethodType.methodType();
                        return;
                        v140.findStatic();
                        return;
                        v154 = new Class[3];
                        v154[0] = Object.class;
                        v154[1] = Long.TYPE;
                        v154[2] = Long.TYPE;
                        v163 = MethodType.methodType();
                        v165 = new Object[3];
                        v165[0] = v140;
                        v165[1] = "\u00d8";
                        v165[2] = v163;
                        v201 = InternalUtil.invokeMethodHandle();
                        v201 = InternalUtil.spreadOf();
                        v171 = NewGlobalRef(v201);
                        v201 = sub_46EF4360ED20(a1, 66570, v171);
                    }
                    v128 = new Object[3];
                    v128[0] = v37;
                    v133 = Long.valueOf();
                    v128[1] = v133;
                    v134 = Long.valueOf();
                    v128[2] = v134;
                    v138 = InternalUtil.invokeSpread();
                    if (v138 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_177;
                }
                // label LABEL_158:
                Throw(v37);
                return;
            }
            v203.m256i_i64[0] = 0x2CA6EA247AD36541;
            v203.m256i_i64[1] = v15;
            if (((int)(NativeSupport.raw(66568, v201))) != 0) {
                // label LABEL_38:
                v43 = env;
                v44 = NativeSupport.raw(a1, 3, Object.class, 0);
                v44[0] = v37;
                v50 = Long.valueOf();
                v44[1] = v50;
                v51 = Long.valueOf();
                v44[2] = v51;
                v55 = InternalUtil.invokeSpread();
                if (v55 != 0) {
                    Throw();
                } else {
                    v184 = env;
                    if (NullPointerException.class == 0) {
                        v96 = NativeSupport.raw(a1);
                        // goto LABEL_113;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_91;
                // goto LABEL_112;
            }
            // label LABEL_91:
            v96 = NativeSupport.exceptionOccurred();
            // label LABEL_113:
            v126 = env;
            if (NumberFormatException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_158;
            }
            v93 = NativeSupport.raw(a1, v96, NumberFormatException.class);
            // goto LABEL_115;
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_112;
            }
            v98 = NativeSupport.raw(a1, 3, Class.class, 0);
            v43 = env;
            // label LABEL_112:
            v96 = NativeSupport.raw(a1);
            // goto LABEL_113;
            NativeSupport.raw(a1, v98, 2, v101);
            if (methodType == 0) {
                // goto LABEL_91;
            }
            v105 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            // goto LABEL_91;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_91;
            }
            v107 = env;
            if (self.findStatic == 0) {
                v96 = NativeSupport.raw(a1);
                // goto LABEL_113;
            }
            v196 = NativeSupport.raw(a1, aBxes);
            v95.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            v112 = env;
            v113 = NativeSupport.raw(a1, 3, Class.class, 0, v196, v105);
            v112 = env;
            NativeSupport.raw(a1, v113, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_111;
            }
            v118 = env;
            if (Long.TYPE == 0) {
                v124 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v113[1] = v120;
            v113[2] = Long.TYPE;
            // label LABEL_111:
            // label LABEL_197:
            if ((v124 instanceof NumberFormatException) == 0) {
                Throw(v124);
                return;
            }
            // goto LABEL_117;
            v112 = env;
            v186 = NativeSupport.raw(a1, 3, Object.class, 0, v113);
            v186[0] = v95;
            v186[1] = "\u00d8";
            v186[2] = v123;
            v201 = InternalUtil.invokeMethodHandle();
            v201 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v201);
            v201 = sub_46EF4360ED20(a1, 66568, v192);
            // goto LABEL_38;
            // goto LABEL_111;
            v124 = NativeSupport.raw(a1);
            // goto LABEL_197;
            v38 = NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_158;
    }

    // native EA: 0x46ef3f67e940  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void k(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            int v30;
            long v35;
            long v36;
            long v42;
            long v43;
            long v48;
            long v49;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v88;
            long v89;
            long v91;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v109;
            long v111;
            long v114;
            long v118;
            long v120;
            long v126;
            long v127;
            long v132;
            long v134;
            long v137;
            long v138;
            long v140;
            long v142;
            long v143;
            long v149;
            long v150;
            long v154;
            long v156;
            long v157;
            long v159;
            long v162;
            long v166;
            long v168;
            long v174;
            long v175;
            long v180;
            long v182;
            long v185;
            long v186;
            long v189;
            long v195;
            long v196;
            long v200;
            long v202;
            long v204;
            long v205;
            long v209;
            long v216;
            long v218;
            long v224;
            long v225;
            long v230;
            long v232;
            long v235;
            long v236;
            long v238;
            long v241;
            long v243;
            long v245;
            long v247;
            long v253;
            long v261;
            long v269;
            long v272;
            long v274;
            long v280;
            long v282;
            long v288;
            long v292;
            long v298;
            long v301;
            long v307;
            long v313;
            long v319;
            long v323;
            long v328;
            long v329;
            long v333;
            long v336;
            long v338;
            long v345;
            long v350;
            long v359;
            long v361;
            long v367;
            long v371;
            long v373;
            long v375;
            Object[] v381 = new Object[4];
            long v382;
            long v384;
            long v385;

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
            // label LABEL_341:
            return;
        }
        v11 = arg0[0].longValue();
        v15 = Qc.b ^ v11;
        if (((int)(NativeSupport.raw(66571, v382))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v384 = v54.findStatic();
            return;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00d8";
            v79[2] = v77;
            v382 = InternalUtil.invokeMethodHandle();
            v382 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v382);
            v382 = sub_46EF4360ED20(a1, 66571, v85);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 == 0) {
            // goto LABEL_315;
        }
        // goto LABEL_24;
        v87 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_88:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_89;
        }
        // label LABEL_24:
        if (self.h == 0) {
            // goto LABEL_314;
        }
        if (v15 >= 0) {
            v30 = -(v15 != 0);
        }
        if (v15 < 0) {
            // label LABEL_321:
            self.s(v27);
            return;
            // goto LABEL_341;
        }
        // goto LABEL_32;
        v204 = env;
        if (NullPointerException.class == 0) {
            v205 = NativeSupport.raw(a1);
            // label LABEL_197:
            v91 = env;
            if ((NativeSupport.raw(a1, v205, NumberFormatException.class)) == 0) {
                if ((v205 instanceof NumberFormatException) != 0) {
                    // label LABEL_328:
                    // goto LABEL_329;
                }
                // label LABEL_345:
                Throw(v205);
                return;
            }
            // label LABEL_175:
            // goto LABEL_176;
            // label LABEL_201:
            NativeSupport.raw(a1);
            // label LABEL_202:
            // goto LABEL_345;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_32:
        if (v205.y != 0) {
            if (self == 0) {
                v238 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_376;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
            }
            if (Qc.class == 0) {
                // goto LABEL_193;
            }
            if (self.h == 0) {
                // goto LABEL_193;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (self == 0) {
                v238 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_376;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_193:
                    v49 = NativeSupport.exceptionOccurred();
                    // goto LABEL_326;
                }
            }
            if (self.y == 0) {
                // goto LABEL_193;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (((int)(NativeSupport.raw(66580, v382))) != 0) {
                // label LABEL_44:
                v35 = env;
                v36 = NativeSupport.raw(a1, 4, Object.class, 0);
                v36[0] = self.h;
                v36[1] = self.y;
                if (Long.class == 0) {
                    // goto LABEL_193;
                }
                if (Long.class == 0) {
                    // goto LABEL_193;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_193;
                }
                v42 = Long.valueOf();
                v36[2] = v42;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v43 = Long.valueOf();
                v36[3] = v43;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_193;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_193;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_193;
                }
                InternalUtil.invokeSpread();
                v48 = env;
                if (NativeSupport.hasException()) {
                    v49 = NativeSupport.raw(a1);
                    // goto LABEL_326;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_193;
                }
                if (Object.class == 0) {
                    // goto LABEL_193;
                }
                // goto LABEL_193;
                if (Long.class == 0) {
                    // goto LABEL_193;
                }
                if (Long.class == 0) {
                    // goto LABEL_193;
                }
                v35 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v313 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x3DF0F1FC2883[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                if (Qc.class == 0) {
                    // goto LABEL_193;
                }
                if (self.p == 0) {
                    // goto LABEL_193;
                }
                self.p(v15 ^ 0x3DF0F1FC2883);
                // goto LABEL_314;
                // goto LABEL_193;
                // label LABEL_374:
                v238 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_193;
                // goto LABEL_376;
                // label LABEL_325:
                v49 = NativeSupport.raw(a1);
                // goto LABEL_326;
            }
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            if (lookup == 0) {
                // goto LABEL_193;
            }
            v245 = Object.lookup();
            // goto LABEL_193;
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_325;
            }
            v247 = NativeSupport.raw(a1, 3, Class.class, 0);
            v35 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_325;
            }
            NativeSupport.raw(a1, v247, 0, MethodHandles.Lookup.class);
            v35 = env;
            if (String.class == 0) {
                // goto LABEL_325;
            }
            NativeSupport.raw(a1, v247, 1, String.class);
            v35 = env;
            if (MethodType.class == 0) {
                // goto LABEL_325;
            }
            NativeSupport.raw(a1, v247, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_193;
            }
            v253 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            v218 = env;
            NativeSupport.raw(a1, aBxes);
            v245.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Void.class == 0) {
                // goto LABEL_193;
            }
            v238 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_376;
            }
            v385 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_325;
            }
            v261 = NativeSupport.raw(a1, 4, Class.class, 0);
            v35 = env;
            if (Object.class == 0) {
                // goto LABEL_325;
            }
            NativeSupport.raw(a1, v261, 0, Object.class);
            v261[1] = Object.class;
            v238 = env;
            v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v261[2] = v269;
            v261[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_193;
            }
            v272 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v35 = env;
            if (Object.class == 0) {
                // goto LABEL_325;
            }
            v274 = NativeSupport.raw(a1, 3, Object.class, 0, v261, v253);
            v274[0] = v245;
            v274[1] = "\u00ce";
            v274[2] = v272;
            if (InternalUtil.class == 0) {
                // goto LABEL_193;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_193;
            }
            v382 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_193;
            }
            v382 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v280 = NewGlobalRef(v382);
            v382 = sub_46EF4360ED20(a1, 66580, v280);
            // goto LABEL_44;
            // label LABEL_376:
            v49 = NativeSupport.raw(a1);
            // label LABEL_326:
            v140 = env;
            if ((NativeSupport.raw(a1, v49, NumberFormatException.class)) != 0) {
                // goto LABEL_328;
            }
            // goto LABEL_345;
            // label LABEL_344:
            NativeSupport.raw(a1);
            // goto LABEL_345;
            // goto LABEL_193;
            // label LABEL_265:
            v49 = NativeSupport.raw(a1);
            // goto LABEL_326;
        }
        // label LABEL_314:
        // label LABEL_315:
        return;
        v319 = Long.valueOf(v15 ^ 0x1C095EC03E4D);
        // [invalid target] v15 ^ 0x1C095EC03E4D[0] = /*value unresolved*/ null;
        // goto LABEL_321;
        v205 = NativeSupport.exceptionOccurred();
        // goto LABEL_197;
        // goto LABEL_88;
        v88 = NativeSupport.raw(a1);
        // label LABEL_89:
        v91 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_201;
        }
        if ((NativeSupport.raw(a1, v88, NumberFormatException.class)) == 0) {
            if ((v88 instanceof NumberFormatException) == 0) {
                // goto LABEL_345;
            }
            // label LABEL_134:
            // goto LABEL_135;
        }
        if (((int)(NativeSupport.raw(66572, v382))) != 0) {
            // label LABEL_92:
            v94 = env;
            v95 = NativeSupport.raw(a1, 3, Object.class, 0, v17);
            v95[0] = v88;
            v101 = Long.valueOf();
            v95[1] = v101;
            v102 = Long.valueOf();
            v95[2] = v102;
            v106 = InternalUtil.invokeSpread();
            if (v106 != 0) {
                Throw();
            } else {
                v241 = env;
                if (NullPointerException.class == 0) {
                    v109 = NativeSupport.raw(a1);
                    // goto LABEL_132;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_110;
            // goto LABEL_131;
        }
        // label LABEL_110:
        v109 = NativeSupport.exceptionOccurred();
        // label LABEL_132:
        v140 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_344;
        }
        if ((NativeSupport.raw(a1, v109, NumberFormatException.class)) == 0) {
            // goto LABEL_345;
        }
        // goto LABEL_134;
        v94 = env;
        if (Class.class == 0) {
            // goto LABEL_131;
        }
        v111 = NativeSupport.raw(a1, 3, Class.class, 0);
        v94 = env;
        // label LABEL_131:
        v109 = NativeSupport.raw(a1);
        // goto LABEL_132;
        NativeSupport.raw(a1, v111, 2, v114);
        if (methodType == 0) {
            // goto LABEL_110;
        }
        v118 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        // goto LABEL_110;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        v120 = env;
        if (self.findStatic == 0) {
            v109 = NativeSupport.raw(a1);
            // goto LABEL_132;
        }
        v371 = NativeSupport.raw(a1, aBxes);
        v108.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (NumberFormatException.class == 0) {
            // goto LABEL_233;
        }
        v126 = env;
        if (Class.class == 0) {
            // goto LABEL_277;
        }
        v127 = NativeSupport.raw(a1, 3, Class.class, 0, v371, v118);
        v126 = env;
        if (Object.class == 0) {
            // goto LABEL_277;
        }
        NativeSupport.raw(a1, v127, 0, Object.class);
        v132 = env;
        if (Long.TYPE == 0) {
            v138 = NativeSupport.raw(a1);
            // goto LABEL_278;
        }
        v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v127[1] = v134;
        v127[2] = Long.TYPE;
        v137 = Object.methodType();
        v126 = env;
        v282 = NativeSupport.raw(a1, 3, Object.class, 0, v127);
        v282[0] = v108;
        v282[1] = "\u00d8";
        v282[2] = v137;
        v382 = InternalUtil.invokeMethodHandle();
        v382 = InternalUtil.spreadOf();
        v288 = NewGlobalRef(v382);
        v382 = sub_46EF4360ED20(a1, 66572, v288);
        // goto LABEL_92;
        // goto LABEL_130;
        // label LABEL_277:
        v138 = NativeSupport.raw(a1);
        // goto LABEL_278;
        // label LABEL_130:
        v138 = NativeSupport.exceptionOccurred();
        // label LABEL_278:
        if ((v138 instanceof NumberFormatException) == 0) {
            // label LABEL_301:
            Throw(v138);
            return;
        }
        // label LABEL_135:
        if (((int)(NativeSupport.raw(66574, v382))) != 0) {
            // goto LABEL_136;
        }
        // label LABEL_152:
        v157 = NativeSupport.exceptionOccurred();
        // label LABEL_173:
        v140 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_344;
        }
        if ((NativeSupport.raw(a1, v157, NumberFormatException.class)) == 0) {
            // goto LABEL_345;
        }
        // goto LABEL_175;
        v142 = env;
        if (Class.class == 0) {
            // goto LABEL_172;
        }
        v159 = NativeSupport.raw(a1, 3, Class.class, 0);
        v142 = env;
        // label LABEL_172:
        v157 = NativeSupport.raw(a1);
        // goto LABEL_173;
        NativeSupport.raw(a1, v159, 2, v162);
        if (methodType == 0) {
            // goto LABEL_152;
        }
        v166 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        // goto LABEL_152;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_152;
        }
        v168 = env;
        if (self.findStatic == 0) {
            v157 = NativeSupport.raw(a1);
            // goto LABEL_173;
        }
        v373 = NativeSupport.raw(a1, aBxes);
        v156.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        if (NumberFormatException.class == 0) {
            // label LABEL_233:
            v89 = NativeSupport.exceptionOccurred();
            // goto LABEL_202;
        }
        v174 = env;
        v175 = NativeSupport.raw(a1, 3, Class.class, 0, v373, v166);
        v174 = env;
        NativeSupport.raw(a1, v175, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_171:
            v186 = NativeSupport.exceptionOccurred();
            // goto LABEL_289;
        }
        v180 = env;
        if (Long.TYPE == 0) {
            v186 = NativeSupport.raw(a1);
            // goto LABEL_289;
        }
        v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v175[1] = v182;
        v175[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_171;
        }
        v185 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        v174 = env;
        v292 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
        v292[0] = v156;
        v292[1] = "\u00d8";
        v292[2] = v185;
        v382 = InternalUtil.invokeMethodHandle();
        v382 = InternalUtil.spreadOf();
        v298 = NewGlobalRef(v382);
        v382 = sub_46EF4360ED20(a1, 66574, v298);
        // label LABEL_136:
        v142 = env;
        v143 = NativeSupport.raw(a1, 3, Object.class, 0);
        v143[0] = v138;
        v149 = Long.valueOf();
        v143[1] = v149;
        v150 = Long.valueOf();
        v143[2] = v150;
        v154 = InternalUtil.invokeSpread();
        if (v154 != 0) {
            Throw();
        } else {
            v243 = env;
            if (NullPointerException.class == 0) {
                v157 = NativeSupport.raw(a1);
                // goto LABEL_173;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_152;
        // goto LABEL_172;
        // goto LABEL_171;
        v186 = NativeSupport.raw(a1);
        // label LABEL_289:
        if ((v186 instanceof NumberFormatException) == 0) {
            // goto LABEL_301;
        }
        // label LABEL_176:
        if (((int)(NativeSupport.raw(66576, v382))) != 0) {
            // label LABEL_177:
            v35 = env;
            if (Object.class == 0) {
                // goto LABEL_325;
            }
            v189 = NativeSupport.raw(a1, 3, Object.class, 0);
            v189[0] = v186;
            if (Long.class == 0) {
                // goto LABEL_193;
            }
            if (Long.class == 0) {
                // goto LABEL_193;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_193;
            }
            v195 = Long.valueOf();
            v189[1] = v195;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v196 = Long.valueOf();
            v189[2] = v196;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_193;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_193;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_193;
            }
            v200 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v200 == 0) {
                // goto LABEL_374;
            }
            Throw();
            // goto LABEL_193;
        }
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        if (lookup == 0) {
            // goto LABEL_193;
        }
        v202 = Object.lookup();
        // goto LABEL_193;
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_325;
        }
        v209 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_325;
        }
        NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
        v35 = env;
        if (String.class == 0) {
            // goto LABEL_325;
        }
        NativeSupport.raw(a1, v209, 1, String.class);
        v35 = env;
        if (MethodType.class == 0) {
            // goto LABEL_325;
        }
        NativeSupport.raw(a1, v209, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_193;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        // goto LABEL_193;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_193;
        }
        v218 = env;
        if (self.findStatic == 0) {
            // goto LABEL_265;
        }
        v375 = NativeSupport.raw(a1, aBxes);
        v202.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (NumberFormatException.class == 0) {
            // goto LABEL_233;
        }
        v224 = env;
        v225 = NativeSupport.raw(a1, 3, Class.class, 0, v375, v216);
        v224 = env;
        NativeSupport.raw(a1, v225, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_221:
            v236 = NativeSupport.exceptionOccurred();
            // goto LABEL_299;
        }
        v230 = env;
        if (Long.TYPE == 0) {
            v236 = NativeSupport.raw(a1);
            // goto LABEL_299;
        }
        v232 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v225[1] = v232;
        v225[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_221;
        }
        v235 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        v224 = env;
        v301 = NativeSupport.raw(a1, 3, Object.class, 0, v225);
        v301[0] = v202;
        v301[1] = "\u00d8";
        v301[2] = v235;
        v382 = InternalUtil.invokeMethodHandle();
        v382 = InternalUtil.spreadOf();
        v307 = NewGlobalRef(v382);
        v382 = sub_46EF4360ED20(a1, 66576, v307);
        // goto LABEL_177;
        // goto LABEL_221;
        v236 = NativeSupport.raw(a1);
        // label LABEL_299:
        if ((v236 instanceof NumberFormatException) == 0) {
            // goto LABEL_301;
        }
        // label LABEL_329:
        if (((int)(NativeSupport.raw(66583, v382))) == 0) {
            v336 = Object.lookup();
            return;
            v338 = new Class[3];
            v338[0] = MethodHandles.Lookup.class;
            v338[1] = String.class;
            v338[2] = MethodType.class;
            v345 = MethodType.methodType();
            return;
            v336.findStatic();
            return;
            v350 = new Class[3];
            v350[0] = Object.class;
            v350[1] = Long.TYPE;
            v350[2] = Long.TYPE;
            v359 = MethodType.methodType();
            v361 = new Object[3];
            v361[0] = v336;
            v361[1] = "\u00d8";
            v361[2] = v359;
            v382 = InternalUtil.invokeMethodHandle();
            v382 = InternalUtil.spreadOf();
            v367 = NewGlobalRef(v382);
            v382 = sub_46EF4360ED20(a1, 66583, v367);
        }
        v323 = new Object[3];
        v323[0] = v236;
        v328 = Long.valueOf();
        v323[1] = v328;
        v329 = Long.valueOf();
        v323[2] = v329;
        v333 = InternalUtil.invokeSpread();
        if (v333 != 0) {
            Throw();
            return;
        }
        // goto LABEL_341;
    }

    // native EA: 0x46ef3f682d00  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void s(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v39;
            long v41;
            long v44;
            long v49;
            long v58;
            long v61;
            long v73;
            long v75;
            long v81;
            long v86;

        if (arg0 == 0) {
            // goto LABEL_35;
        }
        if (arg0.length <= 0) {
            // goto LABEL_35;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_35:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(66582, v86))) == 0) {
                v39 = Object.lookup();
                return;
                v41 = new Class[3];
                v44 = env;
                NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
                v41[1] = String.class;
                v41[2] = MethodType.class;
                v49 = MethodType.methodType();
                v39.findStatic();
                v58 = new Class[4];
                v61 = env;
                NativeSupport.raw(a1, v58, 0, Object.class);
                v58[1] = Boolean.TYPE;
                v58[2] = Long.TYPE;
                v58[3] = Long.TYPE;
                v73 = MethodType.methodType();
                v75 = new Object[3];
                v75[0] = v39;
                v75[1] = "\u00ce";
                v75[2] = v73;
                v86 = InternalUtil.invokeMethodHandle();
                v86 = InternalUtil.spreadOf();
                v81 = NewGlobalRef(v86);
                v86 = sub_46EF4360ED20(a1, 66582, v81);
            }
            v18 = new Object[4];
            v18[0] = self.a;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
            self.y = 0;
        }
    }

    // native EA: 0x46ef3f684820  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void w(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticIntMethodA x1, CallStaticObjectMethodA x2, CallStaticVoidMethodA x4, CallVoidMethodA x2, ExceptionCheck x1930, ExceptionClear x5769, ExceptionOccurred x5787, GetArrayLength x96, GetObjectArrayElement x1, GetObjectField x10, GetStaticLongField x1, GetStaticObjectField x551, IsInstanceOf x5696, NewGlobalRef x189, NewIntArray x4, NewObjectArray x758, NewStringUTF x378
        return;
    }

    // native EA: 0x46ef3f683b20  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void q(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(66584, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Boolean.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00ce";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.v;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3f79afc0  ((Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V)
    // lift confidence: low
    private static void lambda$refresh$0(List arg0, String arg1, Integer arg2) {
            long v8;
            long v13;
            long v17;
            long v23;
            long v26;
            long v36;
            long v43;
            long v46;
            long v49;
            long v55;
            long v60;
            long v61;
            long v65;

        v8 = new C0O();
        if (v8 != 0) {
            v65 = r.m(arg1);
            if (((int)(NativeSupport.raw(66585, v60))) == 0) {
                v23 = Object.lookup();
                return;
                v26 = new Class[5];
                v26[0] = MethodHandles.Lookup.class;
                v26[1] = String.class;
                v26[2] = MethodType.class;
                v26[3] = String.class;
                v26[4] = Object[].class;
                v36 = MethodType.methodType();
                return;
                v23.findStatic();
                v43 = new Class[2];
                v43[0] = String.class;
                v43[1] = Integer.class;
                v46 = MethodType.methodType();
                v49 = new Object[4];
                v49[0] = v23;
                v49[1] = "makeConcatWithConstants";
                v49[2] = v46;
                v49[3] = "\u0001 \u0001";
                v60 = InternalUtil.invokeMethodHandle();
                v60 = InternalUtil.spreadOf();
                v55 = NewGlobalRef(v60);
                v60 = sub_46EF4360ED20(env, 66585, v55);
            }
            v13 = new Object[2];
            v13[0] = v65;
            v13[1] = arg2;
            v17 = InternalUtil.invokeSpread();
            if (v8 != 0) {
                super.<init>(arg1);
                v61 = arg0.add(v8);
                return;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f79ba00  ((Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;)
    // lift confidence: high
    private static NumberFormatException a(NumberFormatException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f79ba10  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x568A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Qc.d == 0) {
            // goto LABEL_206;
        }
        v158 = Qc.d.get(v9);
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
        if (Qc.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Qc.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Qc.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Qc.c, v40, 2);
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
        if (Qc.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Qc.e.get(v158);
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
            if (((int)(NativeSupport.raw(66587, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 66587, v119);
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
            if (((int)(NativeSupport.raw(66589, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 66589, v125);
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
                        if (((int)(NativeSupport.raw(66593, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x630051002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 66593, v155);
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
            if (Qc.class == 0) {
                // goto LABEL_185;
            }
            if (Qc.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Qc.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Qc.class, Qc.e);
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
        if (Qc.d == 0) {
            // goto LABEL_206;
        }
        v158 = Qc.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3f79dcf0  ((IJIIJ)I)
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

    // native EA: 0x46ef3f79ddc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Qc.a(v73);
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

    // native EA: 0x46ef3f79e9c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Qc.class == 0) {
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
        if (((int)(NativeSupport.raw(66597, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 66597, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(66599, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 66599, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(66600, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 66600, v86);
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

    // native EA: 0x46ef3f79fc30  ((JJ)I)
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
        if (Qc.class == 0) {
            // goto LABEL_138;
        }
        if (Qc.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Qc.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Qc.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Qc.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Qc.class == 0) {
            // goto LABEL_138;
        }
        if (Qc.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Qc.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Qc.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Qc.f[0] != 0) && ((Qc.f[0] instanceof String) != 0)) {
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
                    v62 = ((-53) + ((v5 >> 35) & 0x7F)) + ((((-53) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Qc.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Qc.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Qc.f[0].toCharArray();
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
                        if (Qc.class == 0) {
                            break;
                        }
                        if (Qc.g == 0) {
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
                        if (Qc.g == 0) {
                            // goto LABEL_135;
                        }
                        Qc.g[(int)v6] = v50;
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

    // native EA: 0x46ef3f7a0af0  (()V)
    // lift confidence: low
    private static void a() {
            long v41;
            long v43;
            long v45;
            long v47;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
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
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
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
            Object[] v238 = new Object[3];
            Object[] v240 = new Object[3];
            Object[] v242 = new Object[3];
            Object[] v244 = new Object[4];
            Object[] v246 = new Object[4];
            Object[] v248 = new Object[5];
            Object[] v251 = new Object[6];
            Object[] v254 = new Object[7];
            Object[] v257 = new Object[5];
            Object[] v269 = new Object[8];
            Object[] v272 = new Object[8];
            Object[] v275 = new Object[8];
            Object[] v278 = new Object[8];
            Object[] v281 = new Object[8];
            Object[] v284 = new Object[4];
            Object[] v285 = new Object[4];
            Object[] v286 = new Object[8];
            Object[] v288 = new Object[8];
            Object[] v290 = new Object[6];
            Object[] v291 = new Object[6];
            Object[] v292 = new Object[11];
            Object[] v294 = new Object[11];

        if (((int)(NativeSupport.raw(66605, v192))) != 0) {
            if (Qc.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x43005500150060);
            v192 = v45.intern();
            v47 = NewGlobalRef(v192);
            v192 = sub_46EF4360ED20(env, 66605, v47);
            if (Qc.f != 0) {
                // label LABEL_7:
                Qc.f[0] = v192;
                if (((int)(NativeSupport.raw(66606, v191))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v191 = v49.intern();
                    v51 = NewGlobalRef(v191);
                    v191 = sub_46EF4360ED20(env, 66606, v51);
                }
                Qc.f[1] = v191;
                if (((int)(NativeSupport.raw(66608, v190))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x3C00570047003C);
                    v190 = v52.intern();
                    v54 = NewGlobalRef(v190);
                    v190 = sub_46EF4360ED20(env, 66608, v54);
                }
                Qc.f[2] = v190;
                if (((int)(NativeSupport.raw(66609, v189))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v189 = v55.intern();
                    v57 = NewGlobalRef(v189);
                    v189 = sub_46EF4360ED20(env, 66609, v57);
                }
                Qc.f[3] = v189;
                Qc.f[4] = Void.TYPE;
                if (((int)(NativeSupport.raw(66610, v188))) != 0) {
                    if (Qc.g != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v188 = v58.intern();
                    v60 = NewGlobalRef(v188);
                    v188 = sub_46EF4360ED20(env, 66610, v60);
                    if (Qc.g != 0) {
                        // label LABEL_26:
                        Qc.g[4] = v188;
                        if (((int)(NativeSupport.raw(66611, v187))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0x49003E004A0046);
                            v187 = v61.intern();
                            v63 = NewGlobalRef(v187);
                            v187 = sub_46EF4360ED20(env, 66611, v63);
                        }
                        Qc.f[5] = v187;
                        if (((int)(NativeSupport.raw(66613, v186))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(stack);
                            v186 = v64.intern();
                            v66 = NewGlobalRef(v186);
                            v186 = sub_46EF4360ED20(env, 66613, v66);
                        }
                        Qc.f[6] = v186;
                        if (((int)(NativeSupport.raw(66614, v185))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x1B0068004F0008);
                            v185 = v67.intern();
                            v69 = NewGlobalRef(v185);
                            v185 = sub_46EF4360ED20(env, 66614, v69);
                        }
                        Qc.f[7] = v185;
                        if (((int)(NativeSupport.raw(66615, v184))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x2A00540039002D);
                            v184 = v70.intern();
                            v72 = NewGlobalRef(v184);
                            v184 = sub_46EF4360ED20(env, 66615, v72);
                        }
                        Qc.f[8] = v184;
                        if (((int)(NativeSupport.raw(66617, v183))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v73 = NativeSupport.newString(stack);
                            v183 = v73.intern();
                            v75 = NewGlobalRef(v183);
                            v183 = sub_46EF4360ED20(env, 66617, v75);
                        }
                        Qc.f[9] = v183;
                        if (((int)(NativeSupport.raw(66618, v182))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x73007F0074003D);
                            v182 = v76.intern();
                            v78 = NewGlobalRef(v182);
                            v182 = sub_46EF4360ED20(env, 66618, v78);
                        }
                        Qc.f[10] = v182;
                        if (((int)(NativeSupport.raw(66619, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&4259853);
                            v181 = v79.intern();
                            v81 = NewGlobalRef(v181);
                            v181 = sub_46EF4360ED20(env, 66619, v81);
                        }
                        Qc.f[11] = v181;
                        Qc.f[12] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(66620, v180))) != 0) {
                            if (Qc.g != 0) {
                                // label LABEL_57:
                                Qc.g[12] = v180;
                                if (((int)(NativeSupport.raw(66622, v179))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x1D003C00130034);
                                    v179 = v85.intern();
                                    v87 = NewGlobalRef(v179);
                                    v179 = sub_46EF4360ED20(env, 66622, v87);
                                }
                                Qc.f[13] = v179;
                                Qc.f[14] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(66623, v178))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v178 = v41.intern();
                                    v43 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 66623, v43);
                                }
                                if (Qc.g != 0) {
                                    Qc.g[14] = v178;
                                    if (((int)(NativeSupport.raw(66624, v177))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x1D00050031006E);
                                        v177 = v88.intern();
                                        v90 = NewGlobalRef(v177);
                                        v177 = sub_46EF4360ED20(env, 66624, v90);
                                    }
                                    Qc.f[15] = v177;
                                    if (((int)(NativeSupport.raw(66626, v176))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x2F0008004F0059);
                                        v176 = v92.intern();
                                        v94 = NewGlobalRef(v176);
                                        v176 = sub_46EF4360ED20(env, 66626, v94);
                                    }
                                    Qc.f[16] = v176;
                                    if (((int)(NativeSupport.raw(66627, v175))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(stack);
                                        v175 = v96.intern();
                                        v98 = NewGlobalRef(v175);
                                        v175 = sub_46EF4360ED20(env, 66627, v98);
                                    }
                                    Qc.f[17] = v175;
                                    if (((int)(NativeSupport.raw(66628, v174))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v174 = v100.intern();
                                        v102 = NewGlobalRef(v174);
                                        v174 = sub_46EF4360ED20(env, 66628, v102);
                                    }
                                    Qc.f[18] = v174;
                                    if (((int)(NativeSupport.raw(66630, v173))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v173 = v104.intern();
                                        v106 = NewGlobalRef(v173);
                                        v173 = sub_46EF4360ED20(env, 66630, v106);
                                    }
                                    Qc.f[19] = v173;
                                    if (((int)(NativeSupport.raw(66631, v172))) != 0) {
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
                                        v108 = NativeSupport.newString(stack);
                                        v172 = v108.intern();
                                        v110 = NewGlobalRef(v172);
                                        v172 = sub_46EF4360ED20(env, 66631, v110);
                                    }
                                    Qc.f[20] = v172;
                                    if (((int)(NativeSupport.raw(66633, v171))) != 0) {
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
                                        v112 = NativeSupport.newString(stack);
                                        v171 = v112.intern();
                                        v114 = NewGlobalRef(v171);
                                        v171 = sub_46EF4360ED20(env, 66633, v114);
                                    }
                                    Qc.f[21] = v171;
                                    if (((int)(NativeSupport.raw(66635, v170))) != 0) {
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
                                        v116 = NativeSupport.newString(stack);
                                        v170 = v116.intern();
                                        v118 = NewGlobalRef(v170);
                                        v170 = sub_46EF4360ED20(env, 66635, v118);
                                    }
                                    Qc.f[22] = v170;
                                    if (((int)(NativeSupport.raw(66637, v169))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v169 = v120.intern();
                                        v122 = NewGlobalRef(v169);
                                        v169 = sub_46EF4360ED20(env, 66637, v122);
                                    }
                                    Qc.f[23] = v169;
                                    if (((int)(NativeSupport.raw(66638, v168))) != 0) {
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
                                        v124 = NativeSupport.newString(stack);
                                        v168 = v124.intern();
                                        v126 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 66638, v126);
                                    }
                                    Qc.f[24] = v168;
                                    if (((int)(NativeSupport.raw(66640, v167))) != 0) {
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
                                        v128 = NativeSupport.newString(stack);
                                        v167 = v128.intern();
                                        v130 = NewGlobalRef(v167);
                                        v167 = sub_46EF4360ED20(env, 66640, v130);
                                    }
                                    Qc.f[25] = v167;
                                    if (((int)(NativeSupport.raw(66641, v166))) != 0) {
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
                                        v166 = v132.intern();
                                        v134 = NewGlobalRef(v166);
                                        v166 = sub_46EF4360ED20(env, 66641, v134);
                                    }
                                    Qc.f[26] = v166;
                                    if (((int)(NativeSupport.raw(66642, v165))) != 0) {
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
                                        v136 = NativeSupport.newString(stack);
                                        v165 = v136.intern();
                                        v138 = NewGlobalRef(v165);
                                        v165 = sub_46EF4360ED20(env, 66642, v138);
                                    }
                                    Qc.f[27] = v165;
                                    if (((int)(NativeSupport.raw(66643, v164))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v164 = v140.intern();
                                        v142 = NewGlobalRef(v164);
                                        v164 = sub_46EF4360ED20(env, 66643, v142);
                                    }
                                    Qc.f[28] = v164;
                                    if (((int)(NativeSupport.raw(66644, v163))) != 0) {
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
                                        v163 = v144.intern();
                                        v146 = NewGlobalRef(v163);
                                        v163 = sub_46EF4360ED20(env, 66644, v146);
                                    }
                                    Qc.f[29] = v163;
                                    if (((int)(NativeSupport.raw(66645, v162))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v162 = v148.intern();
                                        v150 = NewGlobalRef(v162);
                                        v162 = sub_46EF4360ED20(env, 66645, v150);
                                    }
                                    Qc.f[30] = v162;
                                    if (((int)(NativeSupport.raw(66646, v161))) != 0) {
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
                                        v152 = NativeSupport.newString(&0x36000E006D007C);
                                        v161 = v152.intern();
                                        v154 = NewGlobalRef(v161);
                                        v161 = sub_46EF4360ED20(env, 66646, v154);
                                    }
                                    Qc.f[31] = v161;
                                    if (((int)(NativeSupport.raw(66647, v160))) != 0) {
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
                                        v160 = v156.intern();
                                        v158 = NewGlobalRef(v160);
                                        v160 = sub_46EF4360ED20(env, 66647, v158);
                                    }
                                    Qc.f[32] = v160;
                                    return;
                                }
                                // label LABEL_140:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v82 = NativeSupport.newString(stack);
                            v180 = v82.intern();
                            v84 = NewGlobalRef(v180);
                            v180 = sub_46EF4360ED20(env, 66620, v84);
                            if (Qc.g != 0) {
                                // goto LABEL_57;
                            }
                        }
                        // goto LABEL_140;
                    }
                }
                // goto LABEL_140;
            }
        }
        // goto LABEL_140;
    }

    // native EA: 0x46ef3f7a4480  ((JJ)Ljava/lang/Class;)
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

        v53 = Qc.a(arg0);
        v54 = v53;
        if (Qc.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Qc.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Qc.f[0] == 0) || (v15 = Qc.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Qc.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Qc.class == 0) {
            // goto LABEL_41;
        }
        if (Qc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Qc.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Qc.class, Qc.g);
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
        if (Qc.class == 0) {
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
        if (Qc.class == 0) {
            // goto LABEL_41;
        }
        if (Qc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Qc.class, Qc.f);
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

    // native EA: 0x46ef3f7a4c60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f7a50e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Qc.class == 0) {
            // goto LABEL_4;
        }
        if (Qc.a == 0) {
            // goto LABEL_4;
        }
        v30 = Qc.a(arg0);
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
                if (Qc.class == 0) {
                    // goto LABEL_4;
                }
                if (Qc.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Qc.b(v30);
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

    // native EA: 0x46ef3f7a54c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Qc.class == 0) {
            // goto LABEL_4;
        }
        if (Qc.a == 0) {
            // goto LABEL_4;
        }
        v150 = Qc.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qc.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Qc.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Qc.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Qc.f[0] != 0) {
            v16 = Qc.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Qc.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Qc.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Qc.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Qc.g[0] != 0) {
                        v150 = Qc.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Qc.g[0] != 0) {
                            v150 = Qc.g[0].substring(v151);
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
                            if (Qc.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Qc.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Qc.b(v150);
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
                            if (Qc.g[0] != 0) {
                                v150 = Qc.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Qc.g[0] != 0) {
                                    v150 = Qc.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Qc.g[0] != 0) {
                                        v150 = Qc.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Qc.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Qc.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Qc.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Qc.f == 0) {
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
                                                if (Qc.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Qc.f[(int)v151] = v124;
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
                                                        if (Qc.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Qc.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Qc.b(v150);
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
                                            if (Qc.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Qc.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(66648, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 66648, v94);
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
                                                if (((int)(NativeSupport.raw(66649, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 66649, v148);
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
                                            if (Qc.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Qc.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Qc.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Qc.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Qc.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Qc.b(&0x4C2CBFDC8F0D0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Qc.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Qc.class == 0) {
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
        v108 = Qc.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Qc.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Qc.f[0].getKey();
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

    // native EA: 0x46ef3f7a74a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f7a7c20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Qc.class == 0) {
            // goto LABEL_4;
        }
        if (Qc.a == 0) {
            // goto LABEL_4;
        }
        v37 = Qc.a(arg0);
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
                if (Qc.class == 0) {
                    // goto LABEL_4;
                }
                if (Qc.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Qc.b(v37);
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

    // native EA: 0x46ef3f7a8080  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Qc.class == 0) {
            // goto LABEL_4;
        }
        if (Qc.a == 0) {
            // goto LABEL_4;
        }
        v315 = Qc.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qc.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Qc.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Qc.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Qc.f[0] == 0) || (v16 = Qc.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Qc.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Qc.f[0] != 0) {
                v315 = Qc.f[0].getKey();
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
        if (Qc.class == 0) {
            // goto LABEL_4;
        }
        if (Qc.b == 0) {
            // goto LABEL_4;
        }
        v315 = Qc.b(v315);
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
                if (Qc.class == 0) {
                    // goto LABEL_4;
                }
                if (Qc.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Qc.b(v315);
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
        if (Qc.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Qc.a == 0) {
                // goto LABEL_4;
            }
            v315 = Qc.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(66650, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 66650, v105);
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
                v315 = Qc.b(&0x4C2CBFDC8F0D0);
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
                            if (Qc.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Qc.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Qc.b(v315);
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
                        if (Qc.f == 0) {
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
                        if (Qc.f == 0) {
                            // goto LABEL_289;
                        }
                        Qc.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(66651, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 66651, v172);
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
                        if (((int)(NativeSupport.raw(66652, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 66652, v197);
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
                        if (Qc.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Qc.f[0].getName();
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
                        if (Qc.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Qc.f[0].getName();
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
                                if (((int)(NativeSupport.raw(66653, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 66653, v223);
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
                        if (Qc.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Qc.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Qc.b(&0x4C2CBFDC8F0D0);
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
            if (Qc.class == 0) {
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

    // native EA: 0x46ef3f7ab5a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 163) {
            if ((((int)v138) != 84) && (((int)v138) != 86)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 201) || (((int)v138) == 164)) {
            // label LABEL_11:
            if (Qc.class == 0) {
                // goto LABEL_22;
            }
            if (Qc.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Qc.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Qc.class, Qc.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Qc.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Qc.class, Qc.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Qc.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Qc.class, Qc.a, arg4);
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
                        case 84:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 164:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 201:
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
        if (Qc.class == 0) {
            // goto LABEL_22;
        }
        if (Qc.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Qc.class, Qc.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Qc.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Qc.class, Qc.f);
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
        if (Qc.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Qc.class, Qc.a, arg4);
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
                                if (v138 == 216) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 206) {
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
        if (((int)(NativeSupport.raw(66657, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 66657, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(66658, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 66658, v110);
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
        if (((int)(NativeSupport.raw(66659, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 66659, v113);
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

    // native EA: 0x46ef3f7ad3c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Qc.a(arg0);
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

    // native EA: 0x46ef3f7ada40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Qc.class == 0) {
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
        if (Qc.class == 0) {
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
        if (((int)(NativeSupport.raw(66654, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 66654, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(66655, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 66655, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(66656, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 66656, v79);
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
            super.<init>(v86, Qc.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f7aebf0  (()V)
    // lift confidence: low
    private static void _83db3803227a0faec422835df32d2f31() {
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
            Object[] v278 = new Object[109];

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
        if (odd.EK == 0) {
            // goto LABEL_4;
        }
        v215 = odd.EK(v215);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qc.class == 0) {
            // goto LABEL_4;
        }
        if (Qc.b == 0) {
            // goto LABEL_4;
        }
        Qc.b = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 33;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v215 = new Object[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (Qc.f == 0) {
            // goto LABEL_4;
        }
        Qc.f = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 33;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v215 = new String[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (Qc.g == 0) {
            // goto LABEL_4;
        }
        Qc.g = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qc.a == 0) {
            // goto LABEL_4;
        }
        Qc.a();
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
        if (Qc.class == 0) {
            // goto LABEL_4;
        }
        if (Qc.e == 0) {
            // goto LABEL_4;
        }
        Qc.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qc.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Qc.b ^ 0x15EDC5C2B1C;
        if (((int)(NativeSupport.raw(66660, v241))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 66660, v51);
        }
        v215 = Cipher.getInstance(v31);
        v216 = (int)(((int)(v215 >>> 32)) >>> 32);
        v216 = 2;
        if (((int)(NativeSupport.raw(66661, v240))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 66661, v54);
        }
        v217.m256i_i64[0] = v36;
        v217.m256i_i64[0] = SecretKeyFactory.getInstance(v217);
        v217.m256i_i32[2] = 8;
        v40 = new byte[8];
        v217.m256i_i64[1] = v40;
        if (v40 != 0) {
            v217.m256i_i64[2] = v40;
            v217.m256i_i32[6] = 0;
            v42 = HIBYTE(Qc.b);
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
            v215 = 52;
            v71 = new long[52];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v215 = 0;
            if (((int)(NativeSupport.raw(66663, v239))) != 0) {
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
                v73 = sub_46EF4360ED20(env, 66663, v76);
            }
            v215 = sub_46EF4360F510(env, v73);
            v216 = 0;
            v217.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v215 = v73.substring(v216);
            if (((int)(NativeSupport.raw(66670, v238))) != 0) {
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
                v85 = sub_46EF4360ED20(env, 66670, v88);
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
                                                                if (((int)(NativeSupport.raw(66672, v237))) != 0) {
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
                                                                    v165 = sub_46EF4360ED20(env, 66672, v172);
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
                                                                    Qc.c = v71;
                                                                    v208 = new ConcurrentHashMap();
                                                                    if (v208 != 0) {
                                                                        if (v208 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        Qc.d = v208;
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
                                                            if (((int)(NativeSupport.raw(66673, v236))) != 0) {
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
                                                                v175 = sub_46EF4360ED20(env, 66673, v178);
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
