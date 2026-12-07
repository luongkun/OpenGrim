package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Ed
public class Ed {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public Ed() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef383df0e0  (()La/le;)
    // lift confidence: low
    public le E() {
            long v8;
            long v10;
            long v14;
            long v18;
            long v22;
            long v31;
            long v38;
            long v45;
            long v52;
            long v57;
            long v59;
            long v66;
            long v71;
            long v81;
            long v83;
            long v89;
            long v93;
            long v94;
            Object[] v96 = new Object[10];

        v8 = Ed.a ^ 0x34F7AEAC9B7F;
        v93 = (int)(((Ed.a ^ 0x34F7AEAC9B7F) >> 32) >>> 32);
        v93 = 23824;
        v94 = Ed.a ^ 0x6D82D46FD2B376DF;
        if (((int)(NativeSupport.raw(83635, stack))) == 0) {
            v57 = Object.lookup();
            return null;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            return null;
            v71 = new Class[2];
            v71[0] = Integer.TYPE;
            v71[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v57;
            v83[1] = "c";
            v83[2] = v81;
            v89 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v10 = new Object[2];
        v14 = Integer.valueOf();
        v10[0] = v14;
        v18 = Long.valueOf();
        v10[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v93 = QX.E(v22);
        if (v93 != 0) {
            v93 = v93.b();
            return null;
            v31 = Long.valueOf(Ed.a ^ 0x4A9EFA991DB2);
        // [invalid target] Ed.a ^ 0x4A9EFA991DB2[0] = /*value unresolved*/ null;
            v94 = self.s(Ed.a ^ 0x4A9EFA991DB2);
            if (v93 != 0) {
                v93 = v93.M(v94);
                return null;
                v38 = Long.valueOf(Ed.a ^ 0x1DD2CA2ACE8C);
        // [invalid target] Ed.a ^ 0x1DD2CA2ACE8C[0] = /*value unresolved*/ null;
                v94 = self.W(Ed.a ^ 0x1DD2CA2ACE8C);
                if (v93 != 0) {
                    v93 = v93.M(v94);
                    return null;
                    v45 = Long.valueOf(Ed.a ^ 0x12FE63ADC16D);
        // [invalid target] Ed.a ^ 0x12FE63ADC16D[0] = /*value unresolved*/ null;
                    v94 = self.B(Ed.a ^ 0x12FE63ADC16D);
                    if (v93 != 0) {
                        v93 = v93.M(v94);
                        return null;
                        v52 = Long.valueOf(Ed.a ^ 0x2F4EC2EE76A4);
        // [invalid target] Ed.a ^ 0x2F4EC2EE76A4[0] = /*value unresolved*/ null;
                        v94 = self.V(Ed.a ^ 0x2F4EC2EE76A4);
                        if (v93 != 0) {
                            v93 = v93.M(v94);
                            if (v93 != 0) {
                                v93 = v93.t();
                                return null;
                            }
                        }
                    }
                }
            }
        }
    }

    // native EA: 0x46ef383e0870  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le s(Object[] arg0) {
            byte v7;
            long v14;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v35;
            long v37;
            long v41;
            long v45;
            long v49;
            long v53;
            long v57;
            long v62;
            long v65;
            long v72;
            long v77;
            long v87;
            long v89;
            long v95;
            long v97;
            long v99;
            long v105;
            long v110;
            long v120;
            long v122;
            long v128;
            long v130;
            long v132;
            long v139;
            long v144;
            long v154;
            long v156;
            long v160;
            long v164;
            long v168;
            long v181;
            long v185;
            long v186;
            long v188;
            long v190;
            long v193;
            long v201;
            long v207;
            long v210;
            long v215;
            long v219;
            long v221;
            long v225;
            long v228;
            long v235;
            long v247;
            long v255;
            long v260;
            long v262;
            long v264;
            long v272;
            long v278;
            long v284;
            long v288;
            long v292;
            long v294;
            long v298;
            long v302;
            long v307;
            long v317;
            long v319;
            long v326;
            long v331;
            long v341;
            long v343;
            long v349;
            long v351;
            long v355;
            long v359;
            long v362;
            long v376;
            long v380;
            long v381;
            long v383;
            long v385;
            long v388;
            long v396;
            long v402;
            long v405;
            long v410;
            long v414;
            long v416;
            long v420;
            long v423;
            long v430;
            long v442;
            long v450;
            long v456;
            long v458;
            long v460;
            long v468;
            long v474;
            long v480;
            long v484;
            long v488;
            long v490;
            long v494;
            long v498;
            long v507;
            long v519;
            long v528;
            long v542;
            long v543;
            long v544;
            long v545;
            long v548;
            long v549;
            long v551;
            long v552;
            long v553;
            long v554;
            long v556;

        if (arg0 == 0) {
            // goto LABEL_451;
        }
        if (arg0.length <= 0) {
            // goto LABEL_452;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_452;
        }
        if (arg0[0] == 0) {
            // goto LABEL_451;
        }
        v545 = arg0[0].longValue();
        v14 = Ed.a ^ v545;
        v544 = (int)(((Ed.a ^ ((long)v545)) >> 32) >>> 32);
        v544 = 9411;
        v15 = v14 ^ 0x7DBA4E5EBC6D190C;
        v545 = v14 ^ 0x7DBA4E5EBC6D190C;
        if (((int)(NativeSupport.raw(83637, v542))) == 0) {
            v62 = Object.lookup();
            return null;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            v548 = v62.findStatic();
            return null;
            v77 = new Class[2];
            v77[0] = Integer.TYPE;
            v77[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v62;
            v89[1] = "c";
            v89[2] = v87;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 83637, v95);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v544 = QX.E(v29);
        v545 = 1;
        v35 = new String[(int)v545];
        if (v35 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(83639, v542))) == 0) {
            v97 = Object.lookup();
            return null;
            v99 = new Class[3];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v105 = MethodType.methodType();
            return null;
            v97.findStatic();
            v110 = new Class[2];
            v110[0] = Integer.TYPE;
            v110[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v97;
            v122[1] = "c";
            v122[2] = v120;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 83639, v128);
        }
        v37 = new Object[2];
        v41 = Integer.valueOf();
        v37[0] = v41;
        v45 = Long.valueOf();
        v37[1] = v45;
        v49 = InternalUtil.invokeSpread();
        v35[(int)0] = v49;
        if (v544 == 0) {
            // goto LABEL_451;
        }
        v544 = v544.o(v35);
        if (v544 == 0) {
            // goto LABEL_451;
        }
        v544 = v544.b();
        if (((int)(NativeSupport.raw(83642, v542))) == 0) {
            v130 = Object.lookup();
            return null;
            v132 = new Class[3];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v139 = MethodType.methodType();
            return null;
            v543 = v130.findStatic();
            return null;
            v144 = new Class[2];
            v144[0] = Integer.TYPE;
            v144[1] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v130;
            v156[1] = "c";
            v156[2] = v154;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 83642, v160);
        }
        v53 = new Object[2];
        v57 = Integer.valueOf();
        v53[0] = v57;
        v164 = Long.valueOf();
        v53[1] = v164;
        v168 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83643, v542))) == 0) {
            v551 = Object.lookup();
            return null;
            new Class[0];
            v552 = MethodType.methodType();
            return null;
            v181 = new Class[1];
            v185 = env;
            v186 = NativeSupport.raw(a1, Long.class);
            v181[0] = v186;
            v519 = (int)(((int)(v181 >>> 32)) >>> 32);
            v188 = MethodType.methodType();
            v519 = 5;
            v554 = MethodHandleNatives.linkMethodHandleConstant();
            v190 = new Class[0];
            v556 = MethodType.methodType();
            return null;
            v193 = new Class[6];
            v193[0] = MethodHandles.Lookup.class;
            v193[1] = String.class;
            v193[2] = MethodType.class;
            v193[3] = MethodType.class;
            v193[4] = MethodHandle.class;
            v193[5] = MethodType.class;
            v201 = MethodType.methodType();
            return null;
            v551 = v551.findStatic();
            return null;
            v207 = new Class[2];
            v207[0] = Ed.class;
            v207[1] = Long.TYPE;
            v210 = MethodType.methodType();
            v215 = new Object[6];
            v215[0] = v551;
            v215[1] = "get";
            v215[2] = v210;
            v215[3] = v552;
            v215[4] = v554;
            v215[5] = v556;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v219 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 83643, v219);
        }
        v221 = new Object[2];
        v221[0] = self;
        v225 = Long.valueOf();
        v221[1] = v225;
        v228 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83645, v542))) == 0) {
            v551 = Object.lookup();
            v235 = new Class[1];
            v235[0] = Object.class;
            v552 = MethodType.methodType();
            v247 = new Class[2];
            v247[0] = Long.TYPE;
            v247[1] = String.class;
            v255 = MethodType.methodType();
            v553 = MethodHandleNatives.linkMethodHandleConstant();
            v260 = new Class[1];
            v260[0] = String.class;
            v262 = MethodType.methodType();
            return null;
            v264 = new Class[6];
            v264[0] = MethodHandles.Lookup.class;
            v264[1] = String.class;
            v264[2] = MethodType.class;
            v264[3] = MethodType.class;
            v264[4] = MethodHandle.class;
            v264[5] = MethodType.class;
            v272 = MethodType.methodType();
            return null;
            v551 = v551.findStatic();
            return null;
            v278 = new Class[2];
            v278[0] = Ed.class;
            v278[1] = Long.TYPE;
            v284 = MethodType.methodType();
            v288 = new Object[6];
            v288[0] = v551;
            v288[1] = "test";
            v288[2] = v284;
            v288[3] = v552;
            v288[4] = v553;
            v288[5] = v262;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v292 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 83645, v292);
        }
        v294 = new Object[2];
        v294[0] = self;
        v298 = Long.valueOf();
        v294[1] = v298;
        v302 = InternalUtil.invokeSpread();
        v307 = Long.valueOf(v14 ^ 0x415BF4CEA3BE);
        // [invalid target] v14 ^ 0x415BF4CEA3BE[0] = /*value unresolved*/ null;
        if (v302 == 0) {
            // goto LABEL_455;
        }
        v302[0] = /*value unresolved*/ null;
        if (v228 == 0) {
            // goto LABEL_455;
        }
        v228[0] = /*value unresolved*/ null;
        if (v168 == 0) {
            // goto LABEL_455;
        }
        v168[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_455;
        }
        v545 = self.M(v168);
        if (v544 == 0) {
            // label LABEL_455:
            // label LABEL_453:
            return null;
        }
        v544 = v544.M(v545);
        if (((int)(NativeSupport.raw(83648, v542))) == 0) {
            v317 = Object.lookup();
            return null;
            v319 = new Class[3];
            v319[0] = MethodHandles.Lookup.class;
            v319[1] = String.class;
            v319[2] = MethodType.class;
            v326 = MethodType.methodType();
            return null;
            v317.findStatic();
            return null;
            v331 = new Class[2];
            v331[0] = Integer.TYPE;
            v331[1] = Long.TYPE;
            v341 = MethodType.methodType();
            v343 = new Object[3];
            v343[0] = v317;
            v343[1] = "c";
            v343[2] = v341;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 83648, v349);
        }
        v351 = new Object[2];
        v355 = Integer.valueOf();
        v351[0] = v355;
        v359 = Long.valueOf();
        v351[1] = v359;
        v362 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83651, v542))) == 0) {
            v552 = Object.lookup();
            return null;
            new Class[0];
            v549 = MethodType.methodType();
            return null;
            v376 = new Class[1];
            v380 = env;
            v381 = NativeSupport.raw(a1, Long.class);
            v376[0] = v381;
            v528 = (int)(((int)(v376 >>> 32)) >>> 32);
            v383 = MethodType.methodType();
            v528 = 5;
            v553 = MethodHandleNatives.linkMethodHandleConstant();
            v385 = new Class[0];
            v554 = MethodType.methodType();
            return null;
            v388 = new Class[6];
            v388[0] = MethodHandles.Lookup.class;
            v388[1] = String.class;
            v388[2] = MethodType.class;
            v388[3] = MethodType.class;
            v388[4] = MethodHandle.class;
            v388[5] = MethodType.class;
            v396 = MethodType.methodType();
            return null;
            v552 = v552.findStatic();
            return null;
            v402 = new Class[2];
            v402[0] = Ed.class;
            v402[1] = Long.TYPE;
            v405 = MethodType.methodType();
            v410 = new Object[6];
            v410[0] = v552;
            v410[1] = "get";
            v410[2] = v405;
            v410[3] = v549;
            v410[4] = v553;
            v410[5] = v554;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v414 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 83651, v414);
        }
        v416 = new Object[2];
        v416[0] = self;
        v420 = Long.valueOf();
        v416[1] = v420;
        v423 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83654, v542))) == 0) {
            v543 = Object.lookup();
            v430 = new Class[1];
            v430[0] = Object.class;
            v548 = MethodType.methodType();
            v442 = new Class[2];
            v442[0] = Long.TYPE;
            v442[1] = String.class;
            v450 = MethodType.methodType();
            v549 = MethodHandleNatives.linkMethodHandleConstant();
            v456 = new Class[1];
            v456[0] = String.class;
            v458 = MethodType.methodType();
            return null;
            v460 = new Class[6];
            v460[0] = MethodHandles.Lookup.class;
            v460[1] = String.class;
            v460[2] = MethodType.class;
            v460[3] = MethodType.class;
            v460[4] = MethodHandle.class;
            v460[5] = MethodType.class;
            v468 = MethodType.methodType();
            return null;
            v543 = v543.findStatic();
            return null;
            v474 = new Class[2];
            v474[0] = Ed.class;
            v474[1] = Long.TYPE;
            v480 = MethodType.methodType();
            v484 = new Object[6];
            v484[0] = v543;
            v484[1] = "test";
            v484[2] = v480;
            v484[3] = v548;
            v484[4] = v549;
            v484[5] = v458;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v488 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 83654, v488);
        }
        v490 = new Object[2];
        v490[0] = self;
        v494 = Long.valueOf();
        v490[1] = v494;
        v498 = InternalUtil.invokeSpread();
        if (v498 == 0) {
            // goto LABEL_451;
        }
        v498[0] = /*value unresolved*/ null;
        if (v423 == 0) {
            // goto LABEL_451;
        }
        v423[0] = /*value unresolved*/ null;
        v507 = Long.valueOf(v423);
        v423[0] = /*value unresolved*/ null;
        if (v362 != 0) {
            v362[0] = /*value unresolved*/ null;
            v545 = self.q(v362);
            if (v544 != 0) {
                v544 = v544.M(v545);
                if (v544 != 0) {
                    v544 = v544.t();
                    return null;
                }
                // goto LABEL_451;
                return null;
            }
        }
        // label LABEL_451:
        // label LABEL_452:
        // goto LABEL_453;
    }

    // native EA: 0x46ef383e6e10  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le W(Object[] arg0) {
            byte v7;
            long v14;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v35;
            long v37;
            long v41;
            long v45;
            long v49;
            long v53;
            long v57;
            long v62;
            long v65;
            long v72;
            long v77;
            long v87;
            long v89;
            long v95;
            long v97;
            long v99;
            long v105;
            long v110;
            long v120;
            long v122;
            long v128;
            long v130;
            long v132;
            long v139;
            long v144;
            long v154;
            long v156;
            long v160;
            long v164;
            long v167;
            int v181;
            long v183;
            long v185;
            long v188;
            long v196;
            long v202;
            long v207;
            long v211;
            long v213;
            long v215;
            long v222;
            long v234;
            long v242;
            long v247;
            long v249;
            long v251;
            long v259;
            long v265;
            long v271;
            long v275;
            long v279;
            long v281;
            long v285;
            long v289;
            long v294;
            long v304;
            long v306;
            long v313;
            long v318;
            long v328;
            long v330;
            long v336;
            long v338;
            long v342;
            long v346;
            long v349;
            long v363;
            long v367;
            long v368;
            long v370;
            long v372;
            long v375;
            long v383;
            long v389;
            long v392;
            long v397;
            long v401;
            long v403;
            long v407;
            long v410;
            long v417;
            long v429;
            long v437;
            long v443;
            long v445;
            long v447;
            long v455;
            long v461;
            long v467;
            long v471;
            long v475;
            long v477;
            long v481;
            long v485;
            long v494;
            long v506;
            long v508;
            long v515;
            long v529;
            long v530;
            long v531;
            long v532;
            long v535;
            long v537;
            long v538;
            long v539;
            long v540;
            long v541;

        if (arg0 == 0) {
            // goto LABEL_446;
        }
        if (arg0.length <= 0) {
            // goto LABEL_447;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_447;
        }
        if (arg0[0] == 0) {
            // goto LABEL_446;
        }
        v532 = arg0[0].longValue();
        v14 = Ed.a ^ v532;
        v531 = (int)(((Ed.a ^ ((long)v532)) >> 32) >>> 32);
        v531 = 20741;
        v15 = v14 ^ 0x408097983AC53FF2;
        v532 = v14 ^ 0x408097983AC53FF2;
        if (((int)(NativeSupport.raw(83636, v529))) == 0) {
            v62 = Object.lookup();
            return null;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            v535 = v62.findStatic();
            return null;
            v77 = new Class[2];
            v77[0] = Integer.TYPE;
            v77[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v62;
            v89[1] = "c";
            v89[2] = v87;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 83636, v95);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v531 = QX.E(v29);
        v532 = 1;
        v35 = new String[(int)v532];
        if (v35 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(83638, v529))) == 0) {
            v97 = Object.lookup();
            return null;
            v99 = new Class[3];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v105 = MethodType.methodType();
            return null;
            v97.findStatic();
            v110 = new Class[2];
            v110[0] = Integer.TYPE;
            v110[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v97;
            v122[1] = "c";
            v122[2] = v120;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 83638, v128);
        }
        v37 = new Object[2];
        v41 = Integer.valueOf();
        v37[0] = v41;
        v45 = Long.valueOf();
        v37[1] = v45;
        v49 = InternalUtil.invokeSpread();
        v35[(int)0] = v49;
        if (v531 == 0) {
            // goto LABEL_446;
        }
        v531 = v531.o(v35);
        if (v531 == 0) {
            // goto LABEL_446;
        }
        v531 = v531.b();
        if (((int)(NativeSupport.raw(83640, v529))) == 0) {
            v130 = Object.lookup();
            return null;
            v132 = new Class[3];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v139 = MethodType.methodType();
            return null;
            v530 = v130.findStatic();
            return null;
            v144 = new Class[2];
            v144[0] = Integer.TYPE;
            v144[1] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v130;
            v156[1] = "c";
            v156[2] = v154;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 83640, v160);
        }
        v53 = new Object[2];
        v57 = Integer.valueOf();
        v53[0] = v57;
        v164 = Long.valueOf();
        v53[1] = v164;
        v167 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83641, v529))) == 0) {
            v537 = Object.lookup();
            return null;
            new Class[0];
            v538 = MethodType.methodType();
            return null;
            v181 = ((long)(new Class[0])) >> 32;
            v506 = (int)(v181 >>> 32);
            v183 = MethodType.methodType();
            return null;
            v506 = 6;
            v540 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v185 = new Class[0];
            v541 = MethodType.methodType();
            return null;
            v188 = new Class[6];
            v188[0] = MethodHandles.Lookup.class;
            v188[1] = String.class;
            v188[2] = MethodType.class;
            v188[3] = MethodType.class;
            v188[4] = MethodHandle.class;
            v188[5] = MethodType.class;
            v196 = MethodType.methodType();
            return null;
            v537 = v537.findStatic();
            return null;
            v508 = new Class[0];
            v202 = MethodType.methodType();
            v207 = new Object[6];
            v207[0] = v537;
            v207[1] = "get";
            v207[2] = v202;
            v207[3] = v538;
            v207[4] = v540;
            v207[5] = v541;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v211 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 83641, v211);
        }
        v213 = new Object[0];
        v215 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83644, v529))) == 0) {
            v537 = Object.lookup();
            v222 = new Class[1];
            v222[0] = Object.class;
            v539 = MethodType.methodType();
            v234 = new Class[2];
            v234[0] = Long.TYPE;
            v234[1] = String.class;
            v242 = MethodType.methodType();
            v540 = MethodHandleNatives.linkMethodHandleConstant();
            v247 = new Class[1];
            v247[0] = String.class;
            v249 = MethodType.methodType();
            return null;
            v251 = new Class[6];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v251[3] = MethodType.class;
            v251[4] = MethodHandle.class;
            v251[5] = MethodType.class;
            v259 = MethodType.methodType();
            return null;
            v537 = v537.findStatic();
            return null;
            v265 = new Class[2];
            v265[0] = Ed.class;
            v265[1] = Long.TYPE;
            v271 = MethodType.methodType();
            v275 = new Object[6];
            v275[0] = v537;
            v275[1] = "test";
            v275[2] = v271;
            v275[3] = v539;
            v275[4] = v540;
            v275[5] = v249;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v279 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 83644, v279);
        }
        v281 = new Object[2];
        v281[0] = self;
        v285 = Long.valueOf();
        v281[1] = v285;
        v289 = InternalUtil.invokeSpread();
        v294 = Long.valueOf(v14 ^ 0x1617C47D7080);
        // [invalid target] v14 ^ 0x1617C47D7080[0] = /*value unresolved*/ null;
        if (v289 == 0) {
            // goto LABEL_450;
        }
        v289[0] = /*value unresolved*/ null;
        if (v215 == 0) {
            // goto LABEL_450;
        }
        v215[0] = /*value unresolved*/ null;
        if (v167 == 0) {
            // goto LABEL_450;
        }
        v167[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_450;
        }
        v532 = self.M(v167);
        if (v531 == 0) {
            // label LABEL_450:
            // label LABEL_448:
            return null;
        }
        v531 = v531.M(v532);
        if (((int)(NativeSupport.raw(83647, v529))) == 0) {
            v304 = Object.lookup();
            return null;
            v306 = new Class[3];
            v306[0] = MethodHandles.Lookup.class;
            v306[1] = String.class;
            v306[2] = MethodType.class;
            v313 = MethodType.methodType();
            return null;
            v304.findStatic();
            return null;
            v318 = new Class[2];
            v318[0] = Integer.TYPE;
            v318[1] = Long.TYPE;
            v328 = MethodType.methodType();
            v330 = new Object[3];
            v330[0] = v304;
            v330[1] = "c";
            v330[2] = v328;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v336 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 83647, v336);
        }
        v338 = new Object[2];
        v342 = Integer.valueOf();
        v338[0] = v342;
        v346 = Long.valueOf();
        v338[1] = v346;
        v349 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83650, v529))) == 0) {
            v539 = Object.lookup();
            return null;
            new Class[0];
            v538 = MethodType.methodType();
            return null;
            v363 = new Class[1];
            v367 = env;
            v368 = NativeSupport.raw(a1, Long.class);
            v363[0] = v368;
            v515 = (int)(((int)(v363 >>> 32)) >>> 32);
            v370 = MethodType.methodType();
            v515 = 5;
            v540 = MethodHandleNatives.linkMethodHandleConstant();
            v372 = new Class[0];
            v541 = MethodType.methodType();
            return null;
            v375 = new Class[6];
            v375[0] = MethodHandles.Lookup.class;
            v375[1] = String.class;
            v375[2] = MethodType.class;
            v375[3] = MethodType.class;
            v375[4] = MethodHandle.class;
            v375[5] = MethodType.class;
            v383 = MethodType.methodType();
            return null;
            v539 = v539.findStatic();
            return null;
            v389 = new Class[2];
            v389[0] = Ed.class;
            v389[1] = Long.TYPE;
            v392 = MethodType.methodType();
            v397 = new Object[6];
            v397[0] = v539;
            v397[1] = "get";
            v397[2] = v392;
            v397[3] = v538;
            v397[4] = v540;
            v397[5] = v541;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v401 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 83650, v401);
        }
        v403 = new Object[2];
        v403[0] = self;
        v407 = Long.valueOf();
        v403[1] = v407;
        v410 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83653, v529))) == 0) {
            v530 = Object.lookup();
            v417 = new Class[1];
            v417[0] = Object.class;
            v535 = MethodType.methodType();
            v429 = new Class[2];
            v429[0] = Long.TYPE;
            v429[1] = String.class;
            v437 = MethodType.methodType();
            v538 = MethodHandleNatives.linkMethodHandleConstant();
            v443 = new Class[1];
            v443[0] = String.class;
            v445 = MethodType.methodType();
            return null;
            v447 = new Class[6];
            v447[0] = MethodHandles.Lookup.class;
            v447[1] = String.class;
            v447[2] = MethodType.class;
            v447[3] = MethodType.class;
            v447[4] = MethodHandle.class;
            v447[5] = MethodType.class;
            v455 = MethodType.methodType();
            return null;
            v530 = v530.findStatic();
            return null;
            v461 = new Class[2];
            v461[0] = Ed.class;
            v461[1] = Long.TYPE;
            v467 = MethodType.methodType();
            v471 = new Object[6];
            v471[0] = v530;
            v471[1] = "test";
            v471[2] = v467;
            v471[3] = v535;
            v471[4] = v538;
            v471[5] = v445;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v475 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 83653, v475);
        }
        v477 = new Object[2];
        v477[0] = self;
        v481 = Long.valueOf();
        v477[1] = v481;
        v485 = InternalUtil.invokeSpread();
        if (v485 == 0) {
            // goto LABEL_446;
        }
        v485[0] = /*value unresolved*/ null;
        if (v410 == 0) {
            // goto LABEL_446;
        }
        v410[0] = /*value unresolved*/ null;
        v494 = Long.valueOf(v410);
        v410[0] = /*value unresolved*/ null;
        if (v349 != 0) {
            v349[0] = /*value unresolved*/ null;
            v532 = self.q(v349);
            if (v531 != 0) {
                v531 = v531.M(v532);
                if (v531 != 0) {
                    v531 = v531.t();
                    return null;
                }
                // goto LABEL_446;
                return null;
            }
        }
        // label LABEL_446:
        // label LABEL_447:
        // goto LABEL_448;
    }

    // native EA: 0x46ef383ed1a0  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le M(Object[] arg0) {
            byte v12;
            long v27;
            long v29;
            long v33;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
            long v54;
            long v59;
            long v60;
            long v64;
            long v67;
            long v72;
            long v76;
            long v86;
            long v88;
            long v94;
            long v100;
            long v102;
            long v112;
            long v116;
            long v118;
            long v120;
            long v123;
            long v131;
            long v138;
            long v141;
            long v145;
            long v151;
            long v158;
            long v168;
            long v184;
            long v190;
            long v193;
            long v201;
            long v207;
            long v221;
            long v226;
            long v227;
            long v230;
            long v234;
            long v238;
            long v242;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            int v258;
            int v259;
            long v262;

        v257 = 1;
        if (arg0 == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_59;
        }
        if ((arg0[1] instanceof Supplier) == 0) {
            // goto LABEL_62;
        }
        v257 = 3;
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v12 = arg0[3] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_63;
        }
        if (arg0[3] == 0) {
            // goto LABEL_58;
        }
        v256 = arg0[3].longValue();
        v257 = 2;
        if (arg0 == 0) {
            // goto LABEL_58;
        }
        if ((((int)v257) >= arg0.length) || (((int)v257) < 0)) {
            // goto LABEL_3;
        }
        v256 = arg0[v257];
        if ((v256 instanceof Predicate) == 0) {
            // label LABEL_62:
            // label LABEL_63:
            // label LABEL_59:
            // goto LABEL_60;
        }
        v257 = 0;
        if (arg0 == 0) {
            // label LABEL_58:
            // goto LABEL_59;
        }
        if ((((int)v257) >= arg0.length) || (((int)v257) < 0)) {
            // goto LABEL_3;
        }
        v256 = arg0[v257];
        if ((v256 instanceof String) == 0) {
            // goto LABEL_62;
        }
        v27 = Ed.a ^ v256;
        v255 = (int)(((int)(v27 >>> 32)) >>> 32);
        v255 = 12198;
        v256 = v27 ^ 0x387EC601EB6EBA6E;
        if (((int)(NativeSupport.raw(83646, v251))) == 0) {
            v252 = Object.lookup();
            return null;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v252 = v252.findStatic();
            return null;
            v76 = new Class[2];
            v76[0] = Integer.TYPE;
            v76[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v252;
            v88[1] = "c";
            v88[2] = v86;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 83646, v94);
        }
        v29 = new Object[2];
        v33 = Integer.valueOf();
        v29[0] = v33;
        v37 = Long.valueOf();
        v29[1] = v37;
        v41 = InternalUtil.invokeSpread();
        v255 = QX.E(v41);
        if (((int)(NativeSupport.raw(83649, v251))) == 0) {
            v252 = Object.lookup();
            v100 = env;
            NativeSupport.raw(a1, Void.class);
            v102 = new Class[1];
            v102[0] = Object.class;
            v254 = MethodType.methodType();
            v112 = new Class[2];
            v112[0] = Supplier.class;
            v116 = env;
            NativeSupport.raw(a1, v112, 1);
            v242 = (int)(((int)(v112 >>> 32)) >>> 32);
            v118 = MethodType.methodType();
            v242 = 6;
            v262 = MethodHandleNatives.linkMethodHandleConstant();
            v120 = new Class[1];
            v120[0] = CFz.class;
            v253 = MethodType.methodType();
            return null;
            v123 = new Class[6];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v123[3] = MethodType.class;
            v123[4] = MethodHandle.class;
            v123[5] = MethodType.class;
            v131 = MethodType.methodType();
            v252 = v252.findStatic();
            return null;
            v138 = new Class[1];
            v138[0] = Supplier.class;
            v141 = MethodType.methodType();
            v145 = new Object[6];
            v145[0] = v252;
            v145[1] = "accept";
            v145[2] = v141;
            v145[3] = v254;
            v145[4] = v262;
            v145[5] = v253;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 83649, v151);
        }
        v46 = new Object[1];
        v46[0] = arg0[1];
        v50 = InternalUtil.invokeSpread();
        if (v255 == 0) {
            // goto LABEL_58;
        }
        v255 = v255.u(v256);
        v52 = v27 ^ 0x4431CD360E2B;
        v257 = (int)(v52 >>> 32);
        v258 = ((int)v52) >> 8;
        v259 = (byte)v52;
        if (((int)(NativeSupport.raw(83652, v251))) == 0) {
            v252 = Object.lookup();
            v158 = new Class[1];
            v158[0] = sv.class;
            v253 = MethodType.methodType();
            v168 = new Class[6];
            v168[0] = Predicate.class;
            v168[1] = Integer.TYPE;
            v168[2] = Integer.TYPE;
            v168[3] = Byte.TYPE;
            v168[4] = String.class;
            v168[5] = sv.class;
            v184 = MethodType.methodType();
            v254 = MethodHandleNatives.linkMethodHandleConstant();
            v190 = new Class[1];
            v190[0] = sv.class;
            v262 = MethodType.methodType();
            return null;
            v193 = new Class[6];
            v193[0] = MethodHandles.Lookup.class;
            v193[1] = String.class;
            v193[2] = MethodType.class;
            v193[3] = MethodType.class;
            v193[4] = MethodHandle.class;
            v193[5] = MethodType.class;
            v201 = MethodType.methodType();
            return null;
            v252 = v252.findStatic();
            return null;
            v207 = new Class[5];
            v207[0] = Predicate.class;
            v207[1] = Integer.TYPE;
            v207[2] = Integer.TYPE;
            v207[3] = Byte.TYPE;
            v207[4] = String.class;
            v221 = MethodType.methodType();
            v226 = new Object[6];
            v226[0] = v252;
            v227 = &aBxes[2];
            v226[1] = v227;
            v226[2] = v221;
            v226[3] = v253;
            v226[4] = v254;
            v226[5] = v262;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v230 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 83652, v230);
        }
        v54 = new Object[5];
        v54[0] = v256;
        v59 = Integer.valueOf();
        v54[1] = v59;
        v60 = Integer.valueOf();
        v54[2] = v60;
        v234 = Byte.valueOf();
        v54[3] = v234;
        v54[4] = v256;
        v238 = InternalUtil.invokeSpread();
        if (v255 == 0) {
            // goto LABEL_210;
        }
        v255 = v255.Y(v238);
        if (v255 != 0) {
            v255 = v255.t();
            return null;
        }
        // label LABEL_210:
        // label LABEL_60:
    }

    // native EA: 0x46ef383f1950  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le q(Object[] arg0) {
            byte v16;
            long v23;
            long v25;
            long v29;
            long v33;
            long v37;
            long v43;
            long v45;
            long v49;
            long v53;
            long v57;
            long v59;
            long v63;
            long v67;
            long v70;
            long v72;
            long v75;
            long v80;
            long v84;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v108;
            long v112;
            long v118;
            long v129;
            long v131;
            long v137;
            long v139;
            long v141;
            long v144;
            long v149;
            long v155;
            long v165;
            long v167;
            long v171;
            long v174;
            long v180;
            long v182;
            long v193;
            long v198;
            long v200;
            long v202;
            long v204;
            long v212;
            long v218;
            long v221;
            long v226;
            long v230;
            long v232;
            long v235;
            long v243;
            long v256;
            long v266;
            long v271;
            long v273;
            long v275;
            long v283;
            long v289;
            long v297;
            long v301;
            long v302;
            long v305;
            long v307;
            long v311;
            long v315;
            long v323;
            long v332;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v343;
            long v345;
            long v346;
            long v347;

        v338 = 2;
        if (arg0 == 0) {
            // label LABEL_61:
            // goto LABEL_62;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_62;
        }
        if ((arg0[2] instanceof Supplier) == 0) {
            // goto LABEL_65;
        }
        v338 = 3;
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Predicate) == 0) {
            // goto LABEL_65;
        }
        v338 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_65:
            // label LABEL_66:
            // label LABEL_62:
            // goto LABEL_63;
        }
        v338 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v16 = arg0[1] instanceof Long;
        if (v16 == 0) {
            // goto LABEL_66;
        }
        if (arg0[1] == 0) {
            // goto LABEL_61;
        }
        v337 = arg0[1].longValue();
        v23 = Ed.a ^ v337;
        v336 = (int)(((int)(v23 >>> 32)) >>> 32);
        v336 = 28324;
        v337 = v23 ^ 0x5AB2E7D4173365E3;
        if (((int)(NativeSupport.raw(83658, v332))) == 0) {
            v70 = Object.lookup();
            return null;
            v72 = new Class[3];
            v75 = env;
            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v80 = MethodType.methodType();
            v335 = v70.findStatic();
            return null;
            v84 = new Class[2];
            v84[0] = Integer.TYPE;
            v84[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v70;
            v96[1] = "c";
            v96[2] = v94;
            v332 = InternalUtil.invokeMethodHandle();
            v332 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v332);
            v332 = sub_46EF4360ED20(a1, 83658, v102);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v336 = QX.E(v37);
        v337 = 2;
        v43 = new String[(int)v337];
        if (v43 != 0) {
            v339 = 0;
            v340 = 20733;
            v341 = v23 ^ 0x3959F0CFE4D55BBC;
            if (((int)(NativeSupport.raw(83660, v332))) == 0) {
                v104 = Object.lookup();
                return null;
                v106 = new Class[3];
                v106[0] = MethodHandles.Lookup.class;
                v108 = env;
                NativeSupport.raw(a1, v106, 1, String.class);
                v106[2] = MethodType.class;
                v112 = MethodType.methodType();
                v104.findStatic();
                v118 = new Class[2];
                v118[0] = Integer.TYPE;
                v118[1] = Long.TYPE;
                v129 = MethodType.methodType();
                v131 = new Object[3];
                v131[0] = v104;
                v131[1] = "c";
                v131[2] = v129;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v137 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 83660, v137);
            }
            v45 = new Object[2];
            v49 = Integer.valueOf();
            v45[0] = v49;
            v53 = Long.valueOf();
            v45[1] = v53;
            v57 = InternalUtil.invokeSpread();
            v43[(int)v339] = v57;
            v339 = 1;
            v340 = 21302;
            v341 = v23 ^ 0x1A1B56709D4FD875;
            if (((int)(NativeSupport.raw(83662, v332))) == 0) {
                v139 = Object.lookup();
                return null;
                v141 = new Class[3];
                v144 = env;
                NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
                v141[1] = String.class;
                v141[2] = MethodType.class;
                v149 = MethodType.methodType();
                v334 = v139.findStatic();
                return null;
                v155 = new Class[2];
                v155[0] = Integer.TYPE;
                v155[1] = Long.TYPE;
                v165 = MethodType.methodType();
                v167 = new Object[3];
                v167[0] = v139;
                v167[1] = "c";
                v167[2] = v165;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v171 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 83662, v171);
            }
            v59 = new Object[2];
            v63 = Integer.valueOf();
            v59[0] = v63;
            v67 = Long.valueOf();
            v59[1] = v67;
            v174 = InternalUtil.invokeSpread();
            v43[(int)v339] = v174;
            if (v336 == 0) {
                // goto LABEL_284;
            }
            v336 = v336.o(v43);
            if (((int)(NativeSupport.raw(83663, v332))) == 0) {
                v347 = Object.lookup();
                v180 = env;
                NativeSupport.raw(a1, Void.class);
                v182 = new Class[1];
                v182[0] = Object.class;
                v346 = MethodType.methodType();
                v193 = new Class[2];
                v193[0] = Supplier.class;
                v193[1] = CFz.class;
                v323 = (int)(((int)(v193 >>> 32)) >>> 32);
                v198 = MethodType.methodType();
                v323 = 6;
                v345 = MethodHandleNatives.linkMethodHandleConstant();
                v200 = new Class[1];
                v200[0] = CFz.class;
                v202 = MethodType.methodType();
                return null;
                v204 = new Class[6];
                v204[0] = MethodHandles.Lookup.class;
                v204[1] = String.class;
                v204[2] = MethodType.class;
                v204[3] = MethodType.class;
                v204[4] = MethodHandle.class;
                v204[5] = MethodType.class;
                v212 = MethodType.methodType();
                return null;
                v335 = v347.findStatic();
                return null;
                v218 = new Class[1];
                v218[0] = Supplier.class;
                v221 = MethodType.methodType();
                v226 = new Object[6];
                v226[0] = v347;
                v226[1] = "accept";
                v226[2] = v221;
                v226[3] = v346;
                v226[4] = v345;
                v226[5] = v202;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v230 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 83663, v230);
            }
            v232 = new Object[1];
            v232[0] = arg0[2];
            v235 = InternalUtil.invokeSpread();
            if (v336 == 0) {
                // goto LABEL_284;
            }
            v336 = v336.u(arg0[0]);
            v337 = v23 ^ 0x4C6ACC4BFB27;
            if (((int)(NativeSupport.raw(83665, v332))) == 0) {
                v334 = Object.lookup();
                v243 = new Class[1];
                v243[0] = sv.class;
                v343 = MethodType.methodType();
                v256 = new Class[4];
                v256[0] = Long.TYPE;
                v256[1] = Predicate.class;
                v256[2] = String.class;
                v256[3] = sv.class;
                v266 = MethodType.methodType();
                v335 = MethodHandleNatives.linkMethodHandleConstant();
                v271 = new Class[1];
                v271[0] = sv.class;
                v273 = MethodType.methodType();
                return null;
                v275 = new Class[6];
                v275[0] = MethodHandles.Lookup.class;
                v275[1] = String.class;
                v275[2] = MethodType.class;
                v275[3] = MethodType.class;
                v275[4] = MethodHandle.class;
                v275[5] = MethodType.class;
                v283 = MethodType.methodType();
                return null;
                v334.findStatic();
                return null;
                v289 = new Class[3];
                v289[0] = Long.TYPE;
                v289[1] = Predicate.class;
                v289[2] = String.class;
                v297 = MethodType.methodType();
                v301 = new Object[6];
                v301[0] = v334;
                v302 = &aBxes[2];
                v301[1] = v302;
                v301[2] = v297;
                v301[3] = v343;
                v301[4] = v335;
                v301[5] = v273;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v305 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 83665, v305);
            }
            v307 = new Object[3];
            v311 = Long.valueOf();
            v307[0] = v311;
            v307[1] = arg0[3];
            v307[2] = arg0[0];
            v315 = InternalUtil.invokeSpread();
            if (v336 == 0) {
                // goto LABEL_284;
            }
            v336 = v336.Y(v315);
            if (v336 != 0) {
                v336 = v336.t();
                return null;
            }
            // label LABEL_284:
            // label LABEL_63:
        }
    }

    // native EA: 0x46ef383efeb0  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le B(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v34;
            long v38;
            long v42;
            long v50;
            long v52;
            long v59;
            long v64;
            long v74;
            long v76;
            long v82;
            long v84;
            long v90;
            long v103;
            long v110;
            long v112;
            long v113;
            long v118;
            long v121;
            long v129;
            long v135;
            long v141;
            long v145;
            long v146;
            long v151;
            long v158;
            long v159;
            long v160;
            long v161;
            long v163;
            long v164;

        v161 = 0;
        if (arg0 == 0) {
            // goto LABEL_43;
        }
        if (arg0.length <= 0) {
            // goto LABEL_46;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_46:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_43;
        }
        v160 = arg0[0].longValue();
        v15 = Ed.a ^ v160;
        v159 = (int)(((int)(v15 >>> 32)) >>> 32);
        v159 = 23279;
        v160 = v15 ^ 0x2514347B9080BBF5;
        if (((int)(NativeSupport.raw(83655, v158))) == 0) {
            v50 = Object.lookup();
            return null;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v164 = v50.findStatic();
            return null;
            v64 = new Class[2];
            v64[0] = Integer.TYPE;
            v64[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v50;
            v76[1] = "c";
            v76[2] = v74;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 83655, v82);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v159 = QX.E(v29);
        v161 = v15 ^ 0x703260E0C8C5;
        if (((int)(NativeSupport.raw(83656, v158))) == 0) {
            v84 = Object.lookup();
            v90 = new Class[1];
            v90[0] = sv.class;
            v164 = MethodType.methodType();
            v103 = new Class[2];
            v103[0] = Long.TYPE;
            v110 = env;
            NativeSupport.raw(a1, v103, 1);
            v112 = MethodType.methodType();
            v113 = MethodHandleNatives.linkMethodHandleConstant();
            v118 = new Class[1];
            v118[0] = sv.class;
            v163 = MethodType.methodType();
            return null;
            v121 = new Class[6];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v121[3] = MethodType.class;
            v121[4] = MethodHandle.class;
            v121[5] = MethodType.class;
            v129 = MethodType.methodType();
            return null;
            v84.findStatic();
            return null;
            v135 = new Class[2];
            v135[0] = Ed.class;
            v135[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v145 = new Object[6];
            v145[0] = v84;
            v146 = &aBxes[2];
            v145[1] = v146;
            v145[2] = v141;
            v145[3] = v164;
            v145[4] = v113;
            v145[5] = v163;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 83656, v151);
        }
        v34 = new Object[2];
        v34[0] = self;
        v38 = Long.valueOf();
        v34[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (v159 == 0) {
            // label LABEL_43:
            // goto LABEL_46;
        }
        v159 = v159.Y(v42);
        if (v159 != 0) {
            v159 = v159.t();
            return null;
        }
        // goto LABEL_43;
    }

    // native EA: 0x46ef383f56b0  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le V(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v34;
            long v38;
            long v42;
            long v50;
            long v52;
            long v59;
            long v64;
            long v74;
            long v76;
            long v82;
            long v84;
            long v90;
            long v103;
            long v110;
            long v112;
            long v113;
            long v118;
            long v121;
            long v129;
            long v135;
            long v141;
            long v145;
            long v146;
            long v151;
            long v158;
            long v159;
            long v160;
            long v161;
            long v163;
            long v164;

        v161 = 0;
        if (arg0 == 0) {
            // goto LABEL_43;
        }
        if (arg0.length <= 0) {
            // goto LABEL_46;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_46:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_43;
        }
        v160 = arg0[0].longValue();
        v15 = Ed.a ^ v160;
        v159 = (int)(((int)(v15 >>> 32)) >>> 32);
        v159 = 13286;
        v160 = v15 ^ 0x2822E14FA6466537;
        if (((int)(NativeSupport.raw(83657, v158))) == 0) {
            v50 = Object.lookup();
            return null;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v164 = v50.findStatic();
            return null;
            v64 = new Class[2];
            v64[0] = Integer.TYPE;
            v64[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v50;
            v76[1] = "c";
            v76[2] = v74;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 83657, v82);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v159 = QX.E(v29);
        v161 = v15 ^ 0x7CB825997DFE;
        if (((int)(NativeSupport.raw(83659, v158))) == 0) {
            v84 = Object.lookup();
            v90 = new Class[1];
            v90[0] = sv.class;
            v164 = MethodType.methodType();
            v103 = new Class[2];
            v103[0] = Long.TYPE;
            v110 = env;
            NativeSupport.raw(a1, v103, 1);
            v112 = MethodType.methodType();
            v113 = MethodHandleNatives.linkMethodHandleConstant();
            v118 = new Class[1];
            v118[0] = sv.class;
            v163 = MethodType.methodType();
            return null;
            v121 = new Class[6];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v121[3] = MethodType.class;
            v121[4] = MethodHandle.class;
            v121[5] = MethodType.class;
            v129 = MethodType.methodType();
            return null;
            v84.findStatic();
            return null;
            v135 = new Class[2];
            v135[0] = Ed.class;
            v135[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v145 = new Object[6];
            v145[0] = v84;
            v146 = &aBxes[2];
            v145[1] = v146;
            v145[2] = v141;
            v145[3] = v164;
            v145[4] = v113;
            v145[5] = v163;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 83659, v151);
        }
        v34 = new Object[2];
        v34[0] = self;
        v38 = Long.valueOf();
        v34[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (v159 == 0) {
            // label LABEL_43:
            // goto LABEL_46;
        }
        v159 = v159.Y(v42);
        if (v159 != 0) {
            v159 = v159.t();
            return null;
        }
        // goto LABEL_43;
    }

    // native EA: 0x46ef383f7150  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String W(Object[] arg0) {
            byte v7;
            long v10;
            byte v17;
            long v22;
            byte v24;
            long v26;
            long v27;
            long v31;
            long v35;
            long v40;
            long v41;
            long v43;
            long v46;
            long v48;
            long v54;
            long v55;
            long v59;
            long v60;
            long v65;
            long v67;
            long v73;
            long v78;
            long v81;
            long v89;
            long v91;
            long v97;
            long v99;
            long v103;
            long v107;
            long v111;
            long v116;
            long v118;
            long v125;
            long v127;
            long v131;
            long v135;
            long v139;
            long v141;
            long v143;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v175;
            long v177;
            long v183;
            long v186;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;

        if (arg0 == 0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_55;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_36;
        }
        if (arg0[0] == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        v10 = arg0[0].longValue();
        v192 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v17 = arg0[1] instanceof Collection;
        if (v17 == 0) {
            // label LABEL_36:
            // goto LABEL_55;
        }
        v22 = v10 ^ Ed.a;
        if (Collection.class == 0) {
            // goto LABEL_39;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_39;
        }
        if (arg0[1] == 0) {
            v43 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_39;
            // goto LABEL_133;
        }
        v24 = arg0[1].isEmpty();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (v24 != 0) {
            v190 = 7040;
            v191 = v22 ^ 0x29325945FB0DF5CB;
            if (((int)(NativeSupport.raw(83661, v189))) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_39:
            v41 = NativeSupport.exceptionOccurred();
            // goto LABEL_40;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_163;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v118, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v118, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_39;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            // goto LABEL_39;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_39;
            }
            v127 = env;
            if (self.findStatic == 0) {
                v41 = NativeSupport.raw(a1);
                // label LABEL_40:
                v46 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v41, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(83664, v189))) == 0) {
                            v65 = Object.lookup();
                            return null;
                            v67 = new Class[3];
                            v67[0] = MethodHandles.Lookup.class;
                            v67[1] = String.class;
                            v67[2] = MethodType.class;
                            v73 = MethodType.methodType();
                            return null;
                            v65.findStatic();
                            return null;
                            v78 = new Class[3];
                            v81 = env;
                            NativeSupport.raw(a1, v78, 0, Object.class);
                            v78[1] = Long.TYPE;
                            v78[2] = Long.TYPE;
                            v89 = MethodType.methodType();
                            v91 = new Object[3];
                            v91[0] = v65;
                            v91[1] = "\u00dc";
                            v91[2] = v89;
                            v189 = InternalUtil.invokeMethodHandle();
                            v189 = InternalUtil.spreadOf();
                            v97 = NewGlobalRef(v189);
                            v189 = sub_46EF4360ED20(a1, 83664, v97);
                        }
                        v48 = new Object[3];
                        v48[0] = v41;
                        v54 = Long.valueOf();
                        v48[1] = v54;
                        v55 = Long.valueOf();
                        v48[2] = v55;
                        v59 = InternalUtil.invokeSpread();
                        if (v59 != 0) {
                            v60 = env;
                            // label LABEL_60:
                            NativeSupport.raw(a1, v59);
                            return null;
                        }
                        // goto LABEL_54;
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v60 = env;
                // goto LABEL_60;
            }
            v186 = NativeSupport.raw(a1, "a");
            v193 = v116.findStatic();
            // goto LABEL_39;
            v26 = env;
            if (Class.class == 0) {
                // label LABEL_163:
                v41 = NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            v131 = NativeSupport.raw(a1, 2, Class.class, 0, v186, v125, InternalUtil.class);
            if (Integer.class == 0) {
                // goto LABEL_39;
            }
            v43 = env;
            v135 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v131[0] = v135;
            if (Long.class == 0) {
                // goto LABEL_39;
            }
            v43 = env;
            v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v131[1] = v139;
            if (MethodType.class == 0) {
                // goto LABEL_39;
            }
            v141 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v26 = env;
            v143 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
            v143[0] = v116;
            v143[1] = "c";
            v143[2] = v141;
            v189 = InternalUtil.invokeMethodHandle();
            v189 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 83661, v149);
            // label LABEL_22:
            v26 = env;
            v27 = NativeSupport.raw(a1, 2, Object.class, 0);
            v31 = Integer.valueOf();
            v27[0] = v31;
            v35 = Long.valueOf();
            v27[1] = v35;
            InternalUtil.invokeSpread();
            v40 = env;
            if (NativeSupport.hasException()) {
                v41 = NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_39;
            // goto LABEL_163;
            // goto LABEL_39;
            // goto LABEL_163;
            // label LABEL_133:
            v41 = NativeSupport.raw(a1);
            // goto LABEL_40;
        }
        v190 = 17137;
        v191 = v22 ^ 0x3D82EEF62BD42CB4;
        if (((int)(NativeSupport.raw(83666, v189))) == 0) {
            v151 = Object.lookup();
            return null;
            v153 = new Class[3];
            v153[0] = MethodHandles.Lookup.class;
            v153[1] = String.class;
            v153[2] = MethodType.class;
            v160 = MethodType.methodType();
            return null;
            v193 = v151.findStatic();
            return null;
            v165 = new Class[2];
            v165[0] = Integer.TYPE;
            v165[1] = Long.TYPE;
            v175 = MethodType.methodType();
            v177 = new Object[3];
            v177[0] = v151;
            v177[1] = "c";
            v177[2] = v175;
            v189 = InternalUtil.invokeMethodHandle();
            v189 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 83666, v183);
        }
        v99 = new Object[2];
        v103 = Integer.valueOf();
        v99[0] = v103;
        v107 = Long.valueOf();
        v99[1] = v107;
        v111 = InternalUtil.invokeSpread();
        v190 = String.join(v111);
    }

    // native EA: 0x46ef383f9140  (([Ljava/lang/Object;)La/Ly;)
    // lift confidence: low
    private Ly S(Object[] arg0) {
            byte v10;
            byte v15;
            long v21;
            long v26;
            long v27;
            long v33;
            long v35;
            long v38;
            long v44;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v67;
            long v68;

        if (arg0 == 0) {
            // goto LABEL_30;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_31;
        }
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_34;
        }
        if (arg0[1] == 0) {
            // goto LABEL_30;
        }
        arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof Long;
        if (v15 == 0) {
            // label LABEL_34:
            // label LABEL_31:
            return null;
        }
        if (arg0[0] == 0) {
            // label LABEL_30:
            // goto LABEL_31;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(83667, v68))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v44 = MethodType.methodType();
            v67 = v33.findStatic();
            return null;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "\u00dc";
            v58[2] = v56;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 83667, v64);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef383f9cc0  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$resetCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, ExceptionCheck x597, GetArrayLength x31, GetStaticLongField x1, GetStaticObjectField x176, NewGlobalRef x59, NewIntArray x1, NewObjectArray x237, NewStringUTF x118, SetIntArrayRegion x31, SetObjectArrayElement x596, ThrowNew x34
        return;
    }

    // native EA: 0x46ef3841e0e0  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$listCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x4, CallStaticObjectMethodA x6, CallStaticVoidMethodA x2, ExceptionCheck x521, GetArrayLength x27, GetStaticLongField x1, GetStaticObjectField x144, NewGlobalRef x50, NewIntArray x2, NewObjectArray x204, NewStringUTF x100, SetIntArrayRegion x27, SetObjectArrayElement x520, ThrowNew x37
        return;
    }

    // native EA: 0x46ef3843d9f0  ((JLjava/util/function/Predicate;Ljava/lang/String;La/sv;)V)
    // lift confidence: low
    private static void lambda$removeCommand$1(long arg0, Predicate arg1, String arg2, sv arg3) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x1066, GetArrayLength x54, GetStaticLongField x1, GetStaticObjectField x305, IsInstanceOf x1, NewGlobalRef x106, NewIntArray x4, NewObjectArray x424, NewStringUTF x212, SetIntArrayRegion x54, SetObjectArrayElement x1096, ThrowNew x61
        return;
    }

    // native EA: 0x46ef3847e3c0  ((Ljava/util/function/Supplier;La/CFz;)V)
    // lift confidence: high
    private static void lambda$removeCommand$0(Supplier arg0, CFz arg1) {
        if (arg1 != 0) {
            arg1.m(arg0);
        }
    }

    // native EA: 0x46ef3847e4a0  ((Ljava/util/function/Predicate;IIBLjava/lang/String;La/sv;)V)
    // lift confidence: low
    private static void lambda$addCommand$1(Predicate arg0, int arg1, int arg2, byte arg3, String arg4, sv arg5) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x1066, GetArrayLength x54, GetStaticLongField x1, GetStaticObjectField x305, IsInstanceOf x1, NewGlobalRef x106, NewIntArray x4, NewObjectArray x424, NewStringUTF x212, SetIntArrayRegion x54, SetObjectArrayElement x1096, ThrowNew x61
        return;
    }

    // native EA: 0x46ef384bf9a0  ((Ljava/util/function/Supplier;La/CFz;)V)
    // lift confidence: high
    private static void lambda$addCommand$0(Supplier arg0, CFz arg1) {
        if (arg1 != 0) {
            arg1.m(arg0);
        }
    }

    // native EA: 0x46ef384bfa80  ((JLjava/lang/String;)Z)
    // lift confidence: low
    private boolean lambda$playerCommand$2(long arg0, String arg1) {
            long v11;
            long v12;
            int v13;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v42;
            long v49;
            long v57;
            long v65;
            long v67;
            long v73;
            long v76;
            long v77;
            long v78;
            long v79;

        v11 = Ed.a ^ arg0;
        v12 = (Ed.a ^ arg0) ^ 0xAF2B6546F8B;
        v13 = (Ed.a ^ arg0) ^ 0x6F8B;
        v78.m256i_i64[0] = v12 >> 16;
        v78.m256i_i64[1] = (int)v13;
        v78.m256i_i32[4] = 2;
        v78.m256i_i64[2] = new Object[v78.m256i_u32[4]];
        if (v78.m256i_i64[2] != 0) {
            *(v78.m256i_u64[2]) = *(v78.m256i_u64[1]);
            v78.m256i_i64[1] = v78.m256i_i64[3];
            v78.m256i_i64[2] = v78.m256i_i64[3];
            v78.m256i_i64[3] = v78.m256i_i64[2];
            v78.m256i_i64[3] = Integer.valueOf(v78.m256i_u64[3]);
            v79 = 1;
            v78.m256i_i64[3] = v79;
            if (v78.m256i_i64[2] == 0) {
                // goto LABEL_32;
            }
            v78.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v78.m256i_u64[1]) = *v78.m256i_i8;
            v78.m256i_i64[0] = v78.m256i_i64[2];
            *(v78.m256i_u64[2]) = *(v78.m256i_u64[1]);
            v78.m256i_i64[1] = v78.m256i_i64[3];
            v78.m256i_i64[2] = Long.valueOf(v78.m256i_u64[2]);
            v78.m256i_i32[6] = 0;
            v78.m256i_i64[2] = v78.m256i_i64[3];
            v78.m256i_i64[3] = v78.m256i_i64[2];
            v78.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self != 0) {
                v77 = self.S(v78);
                v78.m256i_i64[0] = arg1;
                v78.m256i_i64[1] = 0xD29D62C46BA9CEBD;
                v78.m256i_i64[2] = v11;
                if (((int)(NativeSupport.raw(83834, v76))) == 0) {
                    v40 = Object.lookup();
                    return false;
                    v42 = new Class[3];
                    v42[0] = MethodHandles.Lookup.class;
                    v42[1] = String.class;
                    v42[2] = MethodType.class;
                    v49 = MethodType.methodType();
                    return false;
                    v40.findStatic();
                    v57 = new Class[4];
                    v57[0] = Object.class;
                    v57[1] = Object.class;
                    v57[2] = Long.TYPE;
                    v57[3] = Long.TYPE;
                    v65 = MethodType.methodType();
                    v67 = new Object[3];
                    v67[0] = v40;
                    v67[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v67[2] = v65;
                    v76 = InternalUtil.invokeMethodHandle();
                    v76 = InternalUtil.spreadOf();
                    v73 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 83834, v73);
                }
                v26 = new Object[4];
                v26[0] = v77;
                v26[1] = v78.m256i_i64[0];
                v31 = Long.valueOf();
                v26[2] = v31;
                v32 = Long.valueOf();
                v26[3] = v32;
                v36 = InternalUtil.invokeSpread();
                v77 = (int)(v36.booleanValue());
            } else {
                // label LABEL_32:
            }
        }
    }

    // native EA: 0x46ef384c07e0  ((J)Ljava/util/Collection;)
    // lift confidence: low
    private Collection lambda$playerCommand$1(long arg0) {
            long v9;
            long v10;
            int v11;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v39;
            long v46;
            long v51;
            long v58;
            long v60;
            long v66;
            long v69;
            long v70;
            long v71;
            long v72;

        v9 = Ed.a ^ arg0;
        v10 = (Ed.a ^ arg0) ^ 0x258D4CF5FBB;
        v11 = (Ed.a ^ arg0) ^ 0x5FBB;
        v71.m256i_i64[0] = v10 >> 16;
        v71.m256i_i64[1] = (int)v11;
        v71.m256i_i32[4] = 2;
        v71.m256i_i64[2] = new Object[v71.m256i_u32[4]];
        if (v71.m256i_i64[2] != 0) {
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[3] = Integer.valueOf(v71.m256i_u64[3]);
            v72 = 1;
            v71.m256i_i64[3] = v72;
            if (v71.m256i_i64[2] == 0) {
                // goto LABEL_30;
            }
            v71.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v71.m256i_u64[1]) = *v71.m256i_i8;
            v71.m256i_i64[0] = v71.m256i_i64[2];
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = Long.valueOf(v71.m256i_u64[2]);
            v71.m256i_i32[6] = 0;
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self != 0) {
                v70 = self.S(v71);
                v71.m256i_i64[0] = 0xE2AF4424DEE3AF0F;
                v71.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(83839, v69))) == 0) {
                    v37 = Object.lookup();
                    return null;
                    v39 = new Class[3];
                    v39[0] = MethodHandles.Lookup.class;
                    v39[1] = String.class;
                    v39[2] = MethodType.class;
                    v46 = MethodType.methodType();
                    return null;
                    v37.findStatic();
                    return null;
                    v51 = new Class[3];
                    v51[0] = Object.class;
                    v51[1] = Long.TYPE;
                    v51[2] = Long.TYPE;
                    v58 = MethodType.methodType();
                    v60 = new Object[3];
                    v60[0] = v37;
                    v60[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v60[2] = v58;
                    v69 = InternalUtil.invokeMethodHandle();
                    v69 = InternalUtil.spreadOf();
                    v66 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 83839, v66);
                }
                v24 = new Object[3];
                v24[0] = v70;
                v29 = Long.valueOf();
                v24[1] = v29;
                v30 = Long.valueOf();
                v24[2] = v30;
                v34 = InternalUtil.invokeSpread();
            } else {
                // label LABEL_30:
            }
        }
    }

    // native EA: 0x46ef384c1460  ((JLjava/lang/String;)Z)
    // lift confidence: low
    private boolean lambda$playerCommand$0(long arg0, String arg1) {
            long v11;
            long v12;
            int v13;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v42;
            long v49;
            long v57;
            long v65;
            long v67;
            long v73;
            long v76;
            long v77;
            long v78;
            long v79;

        v11 = Ed.a ^ arg0;
        v12 = (Ed.a ^ arg0) ^ 0x2FBE2845213D;
        v13 = (Ed.a ^ arg0) ^ 0x213D;
        v78.m256i_i64[0] = v12 >> 16;
        v78.m256i_i64[1] = (int)v13;
        v78.m256i_i32[4] = 2;
        v78.m256i_i64[2] = new Object[v78.m256i_u32[4]];
        if (v78.m256i_i64[2] != 0) {
            *(v78.m256i_u64[2]) = *(v78.m256i_u64[1]);
            v78.m256i_i64[1] = v78.m256i_i64[3];
            v78.m256i_i64[2] = v78.m256i_i64[3];
            v78.m256i_i64[3] = v78.m256i_i64[2];
            v78.m256i_i64[3] = Integer.valueOf(v78.m256i_u64[3]);
            v79 = 1;
            v78.m256i_i64[3] = v79;
            if (v78.m256i_i64[2] == 0) {
                // goto LABEL_32;
            }
            v78.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v78.m256i_u64[1]) = *v78.m256i_i8;
            v78.m256i_i64[0] = v78.m256i_i64[2];
            *(v78.m256i_u64[2]) = *(v78.m256i_u64[1]);
            v78.m256i_i64[1] = v78.m256i_i64[3];
            v78.m256i_i64[2] = Long.valueOf(v78.m256i_u64[2]);
            v78.m256i_i32[6] = 0;
            v78.m256i_i64[2] = v78.m256i_i64[3];
            v78.m256i_i64[3] = v78.m256i_i64[2];
            v78.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self != 0) {
                v77 = self.S(v78);
                v78.m256i_i64[0] = arg1;
                v78.m256i_i64[1] = 0x9C2A678700F68BEC;
                v78.m256i_i64[2] = v11;
                if (((int)(NativeSupport.raw(83846, v76))) == 0) {
                    v40 = Object.lookup();
                    return false;
                    v42 = new Class[3];
                    v42[0] = MethodHandles.Lookup.class;
                    v42[1] = String.class;
                    v42[2] = MethodType.class;
                    v49 = MethodType.methodType();
                    return false;
                    v40.findStatic();
                    v57 = new Class[4];
                    v57[0] = Object.class;
                    v57[1] = Object.class;
                    v57[2] = Long.TYPE;
                    v57[3] = Long.TYPE;
                    v65 = MethodType.methodType();
                    v67 = new Object[3];
                    v67[0] = v40;
                    v67[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v67[2] = v65;
                    v76 = InternalUtil.invokeMethodHandle();
                    v76 = InternalUtil.spreadOf();
                    v73 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 83846, v73);
                }
                v26 = new Object[4];
                v26[0] = v77;
                v26[1] = v78.m256i_i64[0];
                v31 = Long.valueOf();
                v26[2] = v31;
                v32 = Long.valueOf();
                v26[3] = v32;
                v36 = InternalUtil.invokeSpread();
                v77 = (int)(v36.booleanValue());
            } else {
                // label LABEL_32:
            }
        }
    }

    // native EA: 0x46ef384c21c0  ((JLjava/lang/String;)Z)
    // lift confidence: low
    private boolean lambda$prefixCommand$3(long arg0, String arg1) {
            long v11;
            long v12;
            int v13;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v42;
            long v49;
            long v57;
            long v65;
            long v67;
            long v73;
            long v76;
            long v77;
            long v78;
            long v79;

        v11 = Ed.a ^ arg0;
        v12 = (Ed.a ^ arg0) ^ 0xF2A29FFA09D;
        v13 = (Ed.a ^ arg0) ^ 0xA09D;
        v78.m256i_i64[0] = v12 >> 16;
        v78.m256i_i64[1] = (int)v13;
        v78.m256i_i32[4] = 2;
        v78.m256i_i64[2] = new Object[v78.m256i_u32[4]];
        if (v78.m256i_i64[2] != 0) {
            *(v78.m256i_u64[2]) = *(v78.m256i_u64[1]);
            v78.m256i_i64[1] = v78.m256i_i64[3];
            v78.m256i_i64[2] = v78.m256i_i64[3];
            v78.m256i_i64[3] = v78.m256i_i64[2];
            v78.m256i_i64[3] = Integer.valueOf(v78.m256i_u64[3]);
            v79 = 1;
            v78.m256i_i64[3] = v79;
            if (v78.m256i_i64[2] == 0) {
                // goto LABEL_32;
            }
            v78.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v78.m256i_u64[1]) = *v78.m256i_i8;
            v78.m256i_i64[0] = v78.m256i_i64[2];
            *(v78.m256i_u64[2]) = *(v78.m256i_u64[1]);
            v78.m256i_i64[1] = v78.m256i_i64[3];
            v78.m256i_i64[2] = Long.valueOf(v78.m256i_u64[2]);
            v78.m256i_i32[6] = 0;
            v78.m256i_i64[2] = v78.m256i_i64[3];
            v78.m256i_i64[3] = v78.m256i_i64[2];
            v78.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self != 0) {
                v77 = self.S(v78);
                v78.m256i_i64[0] = arg1;
                v78.m256i_i64[1] = 0x1D88C6536676D3E0;
                v78.m256i_i64[2] = v11;
                if (((int)(NativeSupport.raw(83854, v76))) == 0) {
                    v40 = Object.lookup();
                    return false;
                    v42 = new Class[3];
                    v42[0] = MethodHandles.Lookup.class;
                    v42[1] = String.class;
                    v42[2] = MethodType.class;
                    v49 = MethodType.methodType();
                    return false;
                    v40.findStatic();
                    v57 = new Class[4];
                    v57[0] = Object.class;
                    v57[1] = Object.class;
                    v57[2] = Long.TYPE;
                    v57[3] = Long.TYPE;
                    v65 = MethodType.methodType();
                    v67 = new Object[3];
                    v67[0] = v40;
                    v67[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v67[2] = v65;
                    v76 = InternalUtil.invokeMethodHandle();
                    v76 = InternalUtil.spreadOf();
                    v73 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 83854, v73);
                }
                v26 = new Object[4];
                v26[0] = v77;
                v26[1] = v78.m256i_i64[0];
                v31 = Long.valueOf();
                v26[2] = v31;
                v32 = Long.valueOf();
                v26[3] = v32;
                v36 = InternalUtil.invokeSpread();
                v77 = (int)(v36.booleanValue());
            } else {
                // label LABEL_32:
            }
        }
    }

    // native EA: 0x46ef384c2f20  ((J)Ljava/util/Collection;)
    // lift confidence: low
    private Collection lambda$prefixCommand$2(long arg0) {
            long v9;
            long v10;
            int v11;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v39;
            long v46;
            long v51;
            long v58;
            long v60;
            long v66;
            long v69;
            long v70;
            long v71;
            long v72;

        v9 = Ed.a ^ arg0;
        v10 = (Ed.a ^ arg0) ^ 0x7F42AF441998;
        v11 = (Ed.a ^ arg0) ^ 0x1998;
        v71.m256i_i64[0] = v10 >> 16;
        v71.m256i_i64[1] = (int)v11;
        v71.m256i_i32[4] = 2;
        v71.m256i_i64[2] = new Object[v71.m256i_u32[4]];
        if (v71.m256i_i64[2] != 0) {
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[3] = Integer.valueOf(v71.m256i_u64[3]);
            v72 = 1;
            v71.m256i_i64[3] = v72;
            if (v71.m256i_i64[2] == 0) {
                // goto LABEL_30;
            }
            v71.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v71.m256i_u64[1]) = *v71.m256i_i8;
            v71.m256i_i64[0] = v71.m256i_i64[2];
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = Long.valueOf(v71.m256i_u64[2]);
            v71.m256i_i32[6] = 0;
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self != 0) {
                v70 = self.S(v71);
                v71.m256i_i64[0] = 0xA48FA7B706A1FCC7;
                v71.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(83857, v69))) == 0) {
                    v37 = Object.lookup();
                    return null;
                    v39 = new Class[3];
                    v39[0] = MethodHandles.Lookup.class;
                    v39[1] = String.class;
                    v39[2] = MethodType.class;
                    v46 = MethodType.methodType();
                    return null;
                    v37.findStatic();
                    return null;
                    v51 = new Class[3];
                    v51[0] = Object.class;
                    v51[1] = Long.TYPE;
                    v51[2] = Long.TYPE;
                    v58 = MethodType.methodType();
                    v60 = new Object[3];
                    v60[0] = v37;
                    v60[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v60[2] = v58;
                    v69 = InternalUtil.invokeMethodHandle();
                    v69 = InternalUtil.spreadOf();
                    v66 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 83857, v66);
                }
                v24 = new Object[3];
                v24[0] = v70;
                v29 = Long.valueOf();
                v24[1] = v29;
                v30 = Long.valueOf();
                v24[2] = v30;
                v34 = InternalUtil.invokeSpread();
            } else {
                // label LABEL_30:
            }
        }
    }

    // native EA: 0x46ef384c3ba0  ((JLjava/lang/String;)Z)
    // lift confidence: low
    private boolean lambda$prefixCommand$1(long arg0, String arg1) {
            long v11;
            long v12;
            int v13;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v42;
            long v49;
            long v57;
            long v65;
            long v67;
            long v73;
            long v76;
            long v77;
            long v78;
            long v79;

        v11 = Ed.a ^ arg0;
        v12 = (Ed.a ^ arg0) ^ 0x3477D71BE81F;
        v13 = (Ed.a ^ arg0) ^ 0xE81F;
        v78.m256i_i64[0] = v12 >> 16;
        v78.m256i_i64[1] = (int)v13;
        v78.m256i_i32[4] = 2;
        v78.m256i_i64[2] = new Object[v78.m256i_u32[4]];
        if (v78.m256i_i64[2] != 0) {
            *(v78.m256i_u64[2]) = *(v78.m256i_u64[1]);
            v78.m256i_i64[1] = v78.m256i_i64[3];
            v78.m256i_i64[2] = v78.m256i_i64[3];
            v78.m256i_i64[3] = v78.m256i_i64[2];
            v78.m256i_i64[3] = Integer.valueOf(v78.m256i_u64[3]);
            v79 = 1;
            v78.m256i_i64[3] = v79;
            if (v78.m256i_i64[2] == 0) {
                // goto LABEL_32;
            }
            v78.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v78.m256i_u64[1]) = *v78.m256i_i8;
            v78.m256i_i64[0] = v78.m256i_i64[2];
            *(v78.m256i_u64[2]) = *(v78.m256i_u64[1]);
            v78.m256i_i64[1] = v78.m256i_i64[3];
            v78.m256i_i64[2] = Long.valueOf(v78.m256i_u64[2]);
            v78.m256i_i32[6] = 0;
            v78.m256i_i64[2] = v78.m256i_i64[3];
            v78.m256i_i64[3] = v78.m256i_i64[2];
            v78.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self != 0) {
                v77 = self.S(v78);
                v78.m256i_i64[0] = arg1;
                v78.m256i_i64[1] = 0x550BAD5DC68E9CBF;
                v78.m256i_i64[2] = v11;
                if (((int)(NativeSupport.raw(83865, v76))) == 0) {
                    v40 = Object.lookup();
                    return false;
                    v42 = new Class[3];
                    v42[0] = MethodHandles.Lookup.class;
                    v42[1] = String.class;
                    v42[2] = MethodType.class;
                    v49 = MethodType.methodType();
                    return false;
                    v40.findStatic();
                    v57 = new Class[4];
                    v57[0] = Object.class;
                    v57[1] = Object.class;
                    v57[2] = Long.TYPE;
                    v57[3] = Long.TYPE;
                    v65 = MethodType.methodType();
                    v67 = new Object[3];
                    v67[0] = v40;
                    v67[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v67[2] = v65;
                    v76 = InternalUtil.invokeMethodHandle();
                    v76 = InternalUtil.spreadOf();
                    v73 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 83865, v73);
                }
                v26 = new Object[4];
                v26[0] = v77;
                v26[1] = v78.m256i_i64[0];
                v31 = Long.valueOf();
                v26[2] = v31;
                v32 = Long.valueOf();
                v26[3] = v32;
                v36 = InternalUtil.invokeSpread();
                v77 = (int)(v36.booleanValue());
            } else {
                // label LABEL_32:
            }
        }
    }

    // native EA: 0x46ef384c4900  ((J)Ljava/util/Collection;)
    // lift confidence: low
    private Collection lambda$prefixCommand$0(long arg0) {
            long v9;
            long v10;
            int v11;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v39;
            long v46;
            long v51;
            long v58;
            long v60;
            long v66;
            long v69;
            long v70;
            long v71;
            long v72;

        v9 = Ed.a ^ arg0;
        v10 = (Ed.a ^ arg0) ^ 0x38A6E8D59F7C;
        v11 = (Ed.a ^ arg0) ^ 0x9F7C;
        v71.m256i_i64[0] = v10 >> 16;
        v71.m256i_i64[1] = (int)v11;
        v71.m256i_i32[4] = 2;
        v71.m256i_i64[2] = new Object[v71.m256i_u32[4]];
        if (v71.m256i_i64[2] != 0) {
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[3] = Integer.valueOf(v71.m256i_u64[3]);
            v72 = 1;
            v71.m256i_i64[3] = v72;
            if (v71.m256i_i64[2] == 0) {
                // goto LABEL_30;
            }
            v71.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v71.m256i_u64[1]) = *v71.m256i_i8;
            v71.m256i_i64[0] = v71.m256i_i64[2];
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = Long.valueOf(v71.m256i_u64[2]);
            v71.m256i_i32[6] = 0;
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self != 0) {
                v70 = self.S(v71);
                v71.m256i_i64[0] = 0x226BE05341307A23;
                v71.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(83871, v69))) == 0) {
                    v37 = Object.lookup();
                    return null;
                    v39 = new Class[3];
                    v39[0] = MethodHandles.Lookup.class;
                    v39[1] = String.class;
                    v39[2] = MethodType.class;
                    v46 = MethodType.methodType();
                    return null;
                    v37.findStatic();
                    return null;
                    v51 = new Class[3];
                    v51[0] = Object.class;
                    v51[1] = Long.TYPE;
                    v51[2] = Long.TYPE;
                    v58 = MethodType.methodType();
                    v60 = new Object[3];
                    v60[0] = v37;
                    v60[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v60[2] = v58;
                    v69 = InternalUtil.invokeMethodHandle();
                    v69 = InternalUtil.spreadOf();
                    v66 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 83871, v66);
                }
                v24 = new Object[3];
                v24[0] = v70;
                v29 = Long.valueOf();
                v24[1] = v29;
                v30 = Long.valueOf();
                v24[2] = v30;
                v34 = InternalUtil.invokeSpread();
            } else {
                // label LABEL_30:
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef384c5580  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef384c5590  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef384c5d20  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2071;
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
        if (Ed.class == 0) {
            // goto LABEL_186;
        }
        if (Ed.c == 0) {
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
        if (Ed.c == 0) {
            // goto LABEL_183;
        }
        v129 = Ed.c.get(v9);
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
        if (Ed.class == 0) {
            // goto LABEL_23;
        }
        if (Ed.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Ed.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Ed.class, Ed.d);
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
        if (((int)(NativeSupport.raw(83900, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 83900, v84);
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
        if (((int)(NativeSupport.raw(83906, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 83906, v108);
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
                    v129 = NativeSupport.raw(a1, Ed.class, Ed.d);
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
                                    if (Ed.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Ed.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(83917, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 83917, v112);
                                    }
                                    if (Ed.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Ed.b[0].getBytes(v106);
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
                                    v129 = Ed.a(v129);
                                    if (Ed.c == 0) {
                                        break;
                                    }
                                    v129 = Ed.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(83910, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x640045002F0061);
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
                v30 = sub_46EF4360ED20(a1, 83910, v58);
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

    // native EA: 0x46ef384c7a20  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef384c7b20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Ed.a(v67);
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

    // native EA: 0x46ef384c8660  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Ed.class == 0) {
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
        if (Ed.class == 0) {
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
        if (((int)(NativeSupport.raw(83944, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 83944, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(83948, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 83948, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(83950, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 83950, v82);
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
            super.<init>(v89, Ed.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef384c9810  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4ADB;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Ed.f == 0) {
            // goto LABEL_206;
        }
        v158 = Ed.f.get(v9);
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
        if (Ed.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Ed.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Ed.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Ed.e, v40, 2);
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
        if (Ed.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Ed.g.get(v158);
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
            if (((int)(NativeSupport.raw(83958, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 83958, v119);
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
            if (((int)(NativeSupport.raw(83961, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 83961, v125);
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
                        if (((int)(NativeSupport.raw(83978, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x640045002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 83978, v155);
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
            if (Ed.class == 0) {
                // goto LABEL_185;
            }
            if (Ed.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Ed.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Ed.class, Ed.g);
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
        if (Ed.f == 0) {
            // goto LABEL_206;
        }
        v158 = Ed.f.putIfAbsent(v9);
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

    // native EA: 0x46ef384cbaf0  ((IJIIJ)I)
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

    // native EA: 0x46ef384cbbc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Ed.b(v73);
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

    // native EA: 0x46ef384cc7c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Ed.class == 0) {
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
        if (((int)(NativeSupport.raw(83962, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 83962, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(83964, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 83964, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(83966, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 83966, v86);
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

    // native EA: 0x46ef384cda30  ((JJ)I)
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
        if (Ed.class == 0) {
            // goto LABEL_138;
        }
        if (Ed.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Ed.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Ed.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Ed.i[0] != 0) {
            // goto LABEL_7;
        }
        if (Ed.class == 0) {
            // goto LABEL_138;
        }
        if (Ed.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Ed.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Ed.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Ed.h[0] != 0) && ((Ed.h[0] instanceof String) != 0)) {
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
                    v62 = ((-8) + ((v5 >> 35) & 0x7F)) + ((((-8) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Ed.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Ed.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Ed.h[0].toCharArray();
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
                        if (Ed.class == 0) {
                            break;
                        }
                        if (Ed.i == 0) {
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
                        if (Ed.i == 0) {
                            // goto LABEL_135;
                        }
                        Ed.i[(int)v6] = v50;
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

    // native EA: 0x46ef384cf0d0  (()V)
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
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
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
            Object[] v183 = new Object[33];
            Object[] v191 = new Object[3];
            Object[] v193 = new Object[3];
            Object[] v195 = new Object[4];
            Object[] v197 = new Object[5];
            Object[] v199 = new Object[8];
            Object[] v222 = new Object[8];
            Object[] v235 = new Object[8];
            Object[] v248 = new Object[8];
            Object[] v251 = new Object[4];
            Object[] v252 = new Object[4];
            Object[] v253 = new Object[8];
            Object[] v255 = new Object[6];
            Object[] v256 = new Object[6];
            Object[] v257 = new Object[6];
            Object[] v258 = new Object[6];
            Object[] v259 = new Object[6];
            Object[] v260 = new Object[6];
            Object[] v261 = new Object[11];

        if (((int)(NativeSupport.raw(83987, v180))) != 0) {
            if (Ed.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x520013004A006B);
            v180 = v35.intern();
            v37 = NewGlobalRef(v180);
            v180 = sub_46EF4360ED20(env, 83987, v37);
            if (Ed.h != 0) {
                // label LABEL_7:
                Ed.h[0] = v180;
                if (((int)(NativeSupport.raw(83988, v179))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x290014000D0021);
                    v179 = v39.intern();
                    v41 = NewGlobalRef(v179);
                    v179 = sub_46EF4360ED20(env, 83988, v41);
                }
                Ed.h[1] = v179;
                if (((int)(NativeSupport.raw(83990, v178))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x3C00760032005A);
                    v178 = v42.intern();
                    v44 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 83990, v44);
                }
                Ed.h[2] = v178;
                if (((int)(NativeSupport.raw(83991, v177))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v177 = v45.intern();
                    v47 = NewGlobalRef(v177);
                    v177 = sub_46EF4360ED20(env, 83991, v47);
                }
                Ed.h[3] = v177;
                if (((int)(NativeSupport.raw(83994, v176))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0xD000400250056);
                    v176 = v48.intern();
                    v50 = NewGlobalRef(v176);
                    v176 = sub_46EF4360ED20(env, 83994, v50);
                }
                Ed.h[4] = v176;
                Ed.h[5] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(83995, v175))) != 0) {
                    if (Ed.i != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v175 = v51.intern();
                    v53 = NewGlobalRef(v175);
                    v175 = sub_46EF4360ED20(env, 83995, v53);
                    if (Ed.i != 0) {
                        // label LABEL_29:
                        Ed.i[5] = v175;
                        if (((int)(NativeSupport.raw(83997, v174))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v174 = v54.intern();
                            v56 = NewGlobalRef(v174);
                            v174 = sub_46EF4360ED20(env, 83997, v56);
                        }
                        Ed.h[6] = v174;
                        if (((int)(NativeSupport.raw(83999, v173))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x1F00760034005C);
                            v173 = v57.intern();
                            v59 = NewGlobalRef(v173);
                            v173 = sub_46EF4360ED20(env, 83999, v59);
                        }
                        Ed.h[7] = v173;
                        if (((int)(NativeSupport.raw(84001, v172))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&6946825);
                            v172 = v60.intern();
                            v62 = NewGlobalRef(v172);
                            v172 = sub_46EF4360ED20(env, 84001, v62);
                        }
                        Ed.h[8] = v172;
                        if (((int)(NativeSupport.raw(84003, v171))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&6750258);
                            v171 = v63.intern();
                            v65 = NewGlobalRef(v171);
                            v171 = sub_46EF4360ED20(env, 84003, v65);
                        }
                        Ed.h[9] = v171;
                        if (((int)(NativeSupport.raw(84004, v170))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x23002700690078);
                            v170 = v66.intern();
                            v68 = NewGlobalRef(v170);
                            v170 = sub_46EF4360ED20(env, 84004, v68);
                        }
                        Ed.h[10] = v170;
                        if (((int)(NativeSupport.raw(84005, v169))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v69 = NativeSupport.newString(stack);
                            v169 = v69.intern();
                            v71 = NewGlobalRef(v169);
                            v169 = sub_46EF4360ED20(env, 84005, v71);
                        }
                        Ed.h[11] = v169;
                        Ed.h[12] = Void.TYPE;
                        if (((int)(NativeSupport.raw(84006, v168))) != 0) {
                            if (Ed.i != 0) {
                                // goto LABEL_57;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(stack);
                            v168 = v72.intern();
                            v74 = NewGlobalRef(v168);
                            v168 = sub_46EF4360ED20(env, 84006, v74);
                            if (Ed.i != 0) {
                                // label LABEL_57:
                                Ed.i[12] = v168;
                                if (((int)(NativeSupport.raw(84008, v167))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(stack);
                                    v167 = v75.intern();
                                    v77 = NewGlobalRef(v167);
                                    v167 = sub_46EF4360ED20(env, 84008, v77);
                                }
                                Ed.h[13] = v167;
                                if (((int)(NativeSupport.raw(84010, v166))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x7600510024002B);
                                    v166 = v78.intern();
                                    v80 = NewGlobalRef(v166);
                                    v166 = sub_46EF4360ED20(env, 84010, v80);
                                }
                                Ed.h[14] = v166;
                                if (((int)(NativeSupport.raw(84012, v165))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v165 = v81.intern();
                                    v83 = NewGlobalRef(v165);
                                    v165 = sub_46EF4360ED20(env, 84012, v83);
                                }
                                Ed.h[15] = v165;
                                if (((int)(NativeSupport.raw(84014, v164))) != 0) {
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
                                    v85 = NativeSupport.newString(stack);
                                    v164 = v85.intern();
                                    v87 = NewGlobalRef(v164);
                                    v164 = sub_46EF4360ED20(env, 84014, v87);
                                }
                                Ed.h[16] = v164;
                                if (((int)(NativeSupport.raw(84016, v163))) != 0) {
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
                                    v89 = NativeSupport.newString(stack);
                                    v163 = v89.intern();
                                    v91 = NewGlobalRef(v163);
                                    v163 = sub_46EF4360ED20(env, 84016, v91);
                                }
                                Ed.h[17] = v163;
                                if (((int)(NativeSupport.raw(84019, v162))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v162 = v93.intern();
                                    v95 = NewGlobalRef(v162);
                                    v162 = sub_46EF4360ED20(env, 84019, v95);
                                }
                                Ed.h[18] = v162;
                                if (((int)(NativeSupport.raw(84022, v161))) != 0) {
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
                                    v97 = NativeSupport.newString(&0x51005E0073005C);
                                    v161 = v97.intern();
                                    v99 = NewGlobalRef(v161);
                                    v161 = sub_46EF4360ED20(env, 84022, v99);
                                }
                                Ed.h[19] = v161;
                                if (((int)(NativeSupport.raw(84025, v160))) != 0) {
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
                                    v101 = NativeSupport.newString(stack);
                                    v160 = v101.intern();
                                    v103 = NewGlobalRef(v160);
                                    v160 = sub_46EF4360ED20(env, 84025, v103);
                                }
                                Ed.h[20] = v160;
                                if (((int)(NativeSupport.raw(84029, v159))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v105 = NativeSupport.newString(stack);
                                    v159 = v105.intern();
                                    v107 = NewGlobalRef(v159);
                                    v159 = sub_46EF4360ED20(env, 84029, v107);
                                }
                                Ed.h[21] = v159;
                                if (((int)(NativeSupport.raw(84031, v158))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v158 = v109.intern();
                                    v111 = NewGlobalRef(v158);
                                    v158 = sub_46EF4360ED20(env, 84031, v111);
                                }
                                Ed.h[22] = v158;
                                if (((int)(NativeSupport.raw(84034, v157))) != 0) {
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
                                    v113 = NativeSupport.newString(&0x6007E007B0065);
                                    v157 = v113.intern();
                                    v115 = NewGlobalRef(v157);
                                    v157 = sub_46EF4360ED20(env, 84034, v115);
                                }
                                Ed.h[23] = v157;
                                if (((int)(NativeSupport.raw(84035, v156))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v156 = v117.intern();
                                    v119 = NewGlobalRef(v156);
                                    v156 = sub_46EF4360ED20(env, 84035, v119);
                                }
                                Ed.h[24] = v156;
                                if (((int)(NativeSupport.raw(84036, v155))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v155 = v121.intern();
                                    v123 = NewGlobalRef(v155);
                                    v155 = sub_46EF4360ED20(env, 84036, v123);
                                }
                                Ed.h[25] = v155;
                                if (((int)(NativeSupport.raw(84037, v154))) != 0) {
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
                                    v125 = NativeSupport.newString(stack);
                                    v154 = v125.intern();
                                    v127 = NewGlobalRef(v154);
                                    v154 = sub_46EF4360ED20(env, 84037, v127);
                                }
                                Ed.h[26] = v154;
                                if (((int)(NativeSupport.raw(84038, v153))) != 0) {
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
                                    v129 = NativeSupport.newString(&0x6F006C00730079);
                                    v153 = v129.intern();
                                    v131 = NewGlobalRef(v153);
                                    v153 = sub_46EF4360ED20(env, 84038, v131);
                                }
                                Ed.h[27] = v153;
                                if (((int)(NativeSupport.raw(84039, v152))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v152 = v133.intern();
                                    v135 = NewGlobalRef(v152);
                                    v152 = sub_46EF4360ED20(env, 84039, v135);
                                }
                                Ed.h[28] = v152;
                                if (((int)(NativeSupport.raw(84040, v151))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v151 = v137.intern();
                                    v139 = NewGlobalRef(v151);
                                    v151 = sub_46EF4360ED20(env, 84040, v139);
                                }
                                Ed.h[29] = v151;
                                if (((int)(NativeSupport.raw(84043, v150))) != 0) {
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
                                    v141 = NativeSupport.newString(&0x56000100270050);
                                    v150 = v141.intern();
                                    v143 = NewGlobalRef(v150);
                                    v150 = sub_46EF4360ED20(env, 84043, v143);
                                }
                                Ed.h[30] = v150;
                                if (((int)(NativeSupport.raw(84045, v149))) != 0) {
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
                                    v145 = NativeSupport.newString(stack);
                                    v149 = v145.intern();
                                    v147 = NewGlobalRef(v149);
                                    v149 = sub_46EF4360ED20(env, 84045, v147);
                                }
                                Ed.h[31] = v149;
                                return;
                            }
                        }
                    }
                }
                // label LABEL_71:
                return;
            }
        }
        // goto LABEL_71;
    }

    // native EA: 0x46ef384ce8f0  ((JJ)Ljava/lang/Class;)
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

        v53 = Ed.a(arg0);
        v54 = v53;
        if (Ed.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Ed.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Ed.h[0] == 0) || (v15 = Ed.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Ed.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Ed.class == 0) {
            // goto LABEL_41;
        }
        if (Ed.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Ed.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Ed.class, Ed.i);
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
        if (Ed.class == 0) {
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
        if (Ed.class == 0) {
            // goto LABEL_41;
        }
        if (Ed.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Ed.class, Ed.h);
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

    // native EA: 0x46ef384d2600  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef384d2a80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Ed.class == 0) {
            // goto LABEL_4;
        }
        if (Ed.a == 0) {
            // goto LABEL_4;
        }
        v30 = Ed.a(arg0);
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
                if (Ed.class == 0) {
                    // goto LABEL_4;
                }
                if (Ed.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Ed.b(v30);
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

    // native EA: 0x46ef384d2e60  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Ed.class == 0) {
            // goto LABEL_4;
        }
        if (Ed.a == 0) {
            // goto LABEL_4;
        }
        v150 = Ed.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ed.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Ed.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Ed.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Ed.h[0] != 0) {
            v16 = Ed.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Ed.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Ed.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Ed.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Ed.i[0] != 0) {
                        v150 = Ed.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Ed.i[0] != 0) {
                            v150 = Ed.i[0].substring(v151);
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
                            if (Ed.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Ed.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Ed.b(v150);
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
                            if (Ed.i[0] != 0) {
                                v150 = Ed.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Ed.i[0] != 0) {
                                    v150 = Ed.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Ed.i[0] != 0) {
                                        v150 = Ed.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Ed.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Ed.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Ed.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Ed.h == 0) {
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
                                                if (Ed.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Ed.h[(int)v151] = v124;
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
                                                        if (Ed.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Ed.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Ed.b(v150);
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
                                            if (Ed.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Ed.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(84028, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 84028, v94);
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
                                                if (((int)(NativeSupport.raw(84032, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 84032, v148);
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
                                            if (Ed.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Ed.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Ed.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Ed.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Ed.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Ed.b(&0x3DE0546474CF1);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Ed.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Ed.class == 0) {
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
        v108 = Ed.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Ed.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Ed.h[0].getKey();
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

    // native EA: 0x46ef384d4e40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef384d55c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Ed.class == 0) {
            // goto LABEL_4;
        }
        if (Ed.a == 0) {
            // goto LABEL_4;
        }
        v37 = Ed.a(arg0);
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
                if (Ed.class == 0) {
                    // goto LABEL_4;
                }
                if (Ed.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Ed.b(v37);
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

    // native EA: 0x46ef384d5a20  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Ed.class == 0) {
            // goto LABEL_4;
        }
        if (Ed.a == 0) {
            // goto LABEL_4;
        }
        v315 = Ed.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ed.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Ed.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Ed.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Ed.h[0] == 0) || (v16 = Ed.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Ed.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Ed.h[0] != 0) {
                v315 = Ed.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (Ed.class == 0) {
            // goto LABEL_4;
        }
        if (Ed.b == 0) {
            // goto LABEL_4;
        }
        v315 = Ed.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (Ed.class == 0) {
                    // goto LABEL_4;
                }
                if (Ed.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Ed.b(v315);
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
        if (Ed.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Ed.a == 0) {
                // goto LABEL_4;
            }
            v315 = Ed.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(84041, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 84041, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Ed.b(&0x3DE0546474CF1);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (Ed.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Ed.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Ed.b(v315);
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
                        if (Ed.h == 0) {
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
                        if (Ed.h == 0) {
                            // goto LABEL_289;
                        }
                        Ed.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(84042, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 84042, v172);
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
                        if (((int)(NativeSupport.raw(84044, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 84044, v197);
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
                        if (Ed.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Ed.h[0].getName();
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
                        if (Ed.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Ed.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(84046, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 84046, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (Ed.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Ed.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Ed.b(&0x3DE0546474CF1);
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
            if (Ed.class == 0) {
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

    // native EA: 0x46ef384d8f40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 162) {
            if ((((int)v138) != 78) && (((int)v138) != 111)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 194) || (((int)v138) == 163)) {
            // label LABEL_11:
            if (Ed.class == 0) {
                // goto LABEL_22;
            }
            if (Ed.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Ed.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Ed.class, Ed.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Ed.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Ed.class, Ed.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Ed.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Ed.class, Ed.a, arg4);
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
                        case 111:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 194:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 163:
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
        if (Ed.class == 0) {
            // goto LABEL_22;
        }
        if (Ed.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Ed.class, Ed.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Ed.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Ed.class, Ed.h);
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
        if (Ed.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Ed.class, Ed.a, arg4);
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
                                if (v138 == 220) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 109) {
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
        if (((int)(NativeSupport.raw(84047, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 84047, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(84048, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 84048, v110);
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
        if (((int)(NativeSupport.raw(84049, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 84049, v113);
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

    // native EA: 0x46ef384dad60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Ed.a(arg0);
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

    // native EA: 0x46ef384db3e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Ed.class == 0) {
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
        if (Ed.class == 0) {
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
        if (((int)(NativeSupport.raw(84050, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 84050, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(84051, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 84051, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(84052, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 84052, v79);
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
            super.<init>(v86, Ed.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef384dc590  (()V)
    // lift confidence: low
    private static void _84afb91d396b9624e7547743a622e8cd() {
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
            int v82;
            int v85;
            int v90;
            long v91;
            int v95;
            long v101;
            long v102;
            long v104;
            long v113;
            int v115;
            long v119;
            int v127;
            long v128;
            long v130;
            int v132;
            long v133;
            int v138;
            long v146;
            long v153;
            long v158;
            long v159;
            long v161;
            long v166;
            long v167;
            long v169;
            long v173;
            long v177;
            int v178;
            int v179;
            long v186;
            int v187;
            long v196;
            long v201;
            long v203;
            long v204;
            long v206;
            long v220;
            long v221;
            long v223;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            int v259;
            int v261;
            long v263;
            int v264;
            long v266;
            int v267;
            long v269;
            int v270;
            long v272;
            int v273;
            int v275;
            int v279;
            long v280;
            int v281;
            long v282;
            int v283;
            long v284;
            int v285;
            long v286;
            int v287;
            long v288;
            int v289;
            long v290;
            int v291;
            long v292;
            int v293;
            long v294;
            int v295;
            long v307;
            long v314;
            long v316;
            long v318;
            long v319;
            long v321;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            int v345;
            int v348;
            long v357;
            long v364;
            long v365;
            long v366;
            long v367;
            long v370;
            long v371;
            long v372;
            long v373;
            int v375;
            long v376;
            long v377;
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
            int v468;
            int v471;
            Object[] v472 = new Object[2];
            Object[] v474 = new Object[2];
            Object[] v476 = new Object[2];
            Object[] v478 = new Object[4];
            Object[] v480 = new Object[4];
            Object[] v481 = new Object[8];
            Object[] v483 = new Object[6];
            Object[] v484 = new Object[46];
            Object[] v486 = new Object[101];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v364 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v364 == 0) {
            // goto LABEL_374;
        }
        v364 = v364.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.lx == 0) {
            // goto LABEL_4;
        }
        v364 = odd.lx(v364);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ed.class == 0) {
            // goto LABEL_4;
        }
        if (Ed.a == 0) {
            // goto LABEL_4;
        }
        Ed.a = v364;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v364 = 32;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v364 = new Object[(int)v364];
        if (v364 == 0) {
            // goto LABEL_4;
        }
        if (Ed.h == 0) {
            // goto LABEL_4;
        }
        Ed.h = v364;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v364 = 32;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v364 = new String[(int)v364];
        if (v364 == 0) {
            // goto LABEL_4;
        }
        if (Ed.i == 0) {
            // goto LABEL_4;
        }
        Ed.i = v364;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ed.a == 0) {
            // goto LABEL_4;
        }
        Ed.a();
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
        v366.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_374;
        }
        super.<init>(v366);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ed.class == 0) {
            // goto LABEL_4;
        }
        if (Ed.d == 0) {
            // goto LABEL_4;
        }
        Ed.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ed.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Ed.a ^ 0x6671A793AEB1;
        if (((int)(NativeSupport.raw(84068, v402))) != 0) {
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
            v402 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v402);
            v31 = sub_46EF4360ED20(env, 84068, v51);
        }
        v364 = Cipher.getInstance(v31);
        v365 = (int)(((int)(v364 >>> 32)) >>> 32);
        v365 = 2;
        if (((int)(NativeSupport.raw(84072, v401))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v401 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v401);
            v36 = sub_46EF4360ED20(env, 84072, v54);
        }
        v366.m256i_i64[0] = v36;
        v366.m256i_i64[0] = SecretKeyFactory.getInstance(v366);
        v366.m256i_i32[2] = 8;
        v40 = new byte[8];
        v366.m256i_i64[1] = v40;
        if (v40 != 0) {
            v366.m256i_i64[2] = v40;
            v366.m256i_i32[6] = 0;
            v42 = HIBYTE(Ed.a);
            v367 = (int)(((int)(v42 >>> 32)) >>> 32);
            v376 = (byte)v42;
            v367 = (byte)v42;
            if ((v366.m256i_i32[6] >= v40.length) || (v366.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v366.m256i_u32[6], 1, v367);
            do {
                v366.m256i_i64[2] = v366.m256i_i64[1];
                v366.m256i_i32[6] = 1;
                v367 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v366.m256i_i64[1] == 0) {
                    // goto LABEL_374;
                }
                v58 = v366.m256i_i64[1].length;
                if ((v366.m256i_i32[6] >= v58) || (v366.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                if (0 >= 0xFF) {
                    v471 = *v366.m256i_i8;
                    *v366.m256i_i8 = v471;
                } else {
                    v56 = 0 + 1;
                }
                v366.m256i_i32[4] = ++v46;
                v366.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v366.m256i_i64[2] = new DESKeySpec();
            if (v366.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v366.m256i_u64[2]) = *(v366.m256i_u64[1]);
            v366.m256i_i64[1] = v366.m256i_i64[3];
            v366.m256i_i64[2] = v366.m256i_i64[3];
            v366.m256i_i64[3] = v366.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v366.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v366.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v366.m256i_i64[0] == 0) {
                // goto LABEL_374;
            }
            v366.m256i_i64[0] = v366.m256i_i64[0].generateSecret(v366.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v366.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v366.m256i_i64[2] = v65;
            v366.m256i_i32[6] = 8;
            v366.m256i_i64[3] = new byte[8];
            if (v366.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v366.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v366.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v364 == 0) {
                // goto LABEL_374;
            }
            v364.init(v365);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v364 = 13;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v364];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v364 = 0;
            if (((int)(NativeSupport.raw(84075, v400))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v400 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v400);
                v74 = sub_46EF4360ED20(env, 84075, v77);
            }
            v364 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v370 = v56;
            v90 = (-1) + 1;
            v365 = (-1) + 1;
            v91 = (int)(((int)(v365 >>> 32)) >>> 32);
            v366.m256i_i32[2] = 16;
            v91 = (16 + (-1)) + 1;
            v366.m256i_i64[0] = v91;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_374;
            }
            v364 = v74.substring(v365);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v372 = v370;
                v373 = v364;
                v391 = 16;
                v365 = -1;
                if (((int)(NativeSupport.raw(84086, v398))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v102 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v398 = v102.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v104 = NewGlobalRef(v398);
                    v101 = sub_46EF4360ED20(env, 84086, v104);
                }
                v366.m256i_i64[0] = v101;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v364 == 0) {
                    // goto LABEL_374;
                }
                v365 = v364.getBytes(v366);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v366.m256i_i64[0] = v365;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v364 == 0) {
                    // goto LABEL_374;
                }
                v365 = v364.doFinal(v366);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Ed.class == 0) {
                    // goto LABEL_4;
                }
                if (Ed.a == 0) {
                    // goto LABEL_4;
                }
                v365 = Ed.a(v365);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v365 == 0) {
                    // goto LABEL_374;
                }
                v365 = v365.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v372) >= 0xFF) {
                    v113 = v365;
                } else {
                    v115 = v372 + 1;
                }
                v366.m256i_i32[0] = 0;
                v366.m256i_i64[0] = v365;
                if (((int)v113) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_374;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v364 = v90 + v391;
                v365 = __PAIR64__((int)(v364 >>> 32), v373);
                if ((v90 + ((int)v391)) < ((int)v373)) {
                    v365 = v90 + v391;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_374;
                    }
                    v364 = v74.charAt(v365);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v138 = 0 + 1;
                    v82 = v115 + 1;
                    v85 = 0 + 1;
                    if (v115 == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(84083, v399))) != 0) {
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
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v399 = v128.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v130 = NewGlobalRef(v399);
                    v119 = sub_46EF4360ED20(env, 84083, v130);
                }
                v364 = sub_46EF4360F510(env, v119);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v370 = v115;
                v132 = (-1) + 1;
                v365 = (-1) + 1;
                v133 = (int)(((int)(v365 >>> 32)) >>> 32);
                v366.m256i_i32[2] = 16;
                v133 = (16 + (-1)) + 1;
                v366.m256i_i64[0] = v133;
                if (v119 == 0) {
                    // goto LABEL_374;
                }
                v364 = v119.substring(v365);
                v95 = 0 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v370 == 0) {
                // goto LABEL_374;
            }
            v370[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v364 = v90 + v391;
            v365 = __PAIR64__((int)(v364 >>> 32), v373);
            if ((v90 + ((int)v391)) < ((int)v373)) {
                v365 = v90 + v391;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v364 == 0) {
                    // goto LABEL_374;
                }
                v364 = v364.charAt(v365);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v115 == 255) {
                } else {
                    v127 = v115 + 1;
                }
                // goto LABEL_146;
            }
            Ed.b = v370;
            v146 = new ConcurrentHashMap();
            if (v146 != 0) {
                if (v146 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Ed.class == 0) {
                    // goto LABEL_4;
                }
                if (Ed.c == 0) {
                    // goto LABEL_4;
                }
                Ed.c = v146;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v153 = new HashMap();
                if (v153 == 0) {
                    // goto LABEL_4;
                }
                v366.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v153 == 0) {
                    // goto LABEL_374;
                }
                super.<init>(v366);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Ed.class == 0) {
                    // goto LABEL_4;
                }
                if (Ed.g == 0) {
                    // goto LABEL_4;
                }
                Ed.g = v153;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(84089, v397))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v159 = NativeSupport.newString(stack);
                    v397 = v159.intern();
                    v161 = NewGlobalRef(v397);
                    v158 = sub_46EF4360ED20(env, 84089, v161);
                    // goto LABEL_182;
                    // goto LABEL_4;
                }
                // label LABEL_182:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v364 = Cipher.getInstance(v158);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v365 = (int)(((int)(v364 >>> 32)) >>> 32);
                v365 = 2;
                if (((int)(NativeSupport.raw(84090, v396))) == 0) {
                    __rdtsc();
                    v167 = NativeSupport.newString(&4522052);
                    v396 = v167.intern();
                    v169 = NewGlobalRef(v396);
                    v166 = sub_46EF4360ED20(env, 84090, v169);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v366.m256i_i64[0] = v166;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v366.m256i_i64[0] = SecretKeyFactory.getInstance(v366);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v366.m256i_i32[2] = 8;
                v173 = new byte[8];
                v366.m256i_i64[1] = v173;
                if (v173 == 0) {
                    // goto LABEL_4;
                }
                v366.m256i_i64[2] = v173;
                v366.m256i_i32[6] = 0;
                v367 = __PAIR64__((int)(v42 >>> 32), v376);
                if ((v366.m256i_i32[6] < v173.length) && (v366.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v173, v366.m256i_u32[6], 1, v367);
                    do {
                        v366.m256i_i64[2] = v366.m256i_i64[1];
                        v371 = 1;
                        v366.m256i_i32[6] = 1;
                        v186 = ((long)(v30 << 8)) >> 56;
                        v367 = (int)(((int)(v186 >>> 32)) >>> 32);
                        v367 = (byte)v186;
                        if (v366.m256i_i64[1] == 0) {
                            // goto LABEL_374;
                        }
                        v187 = v366.m256i_i64[1].length;
                        if ((v366.m256i_i32[6] >= v187) || (v366.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                        if (v115 >= 0xFF) {
                            v468 = *v366.m256i_i8;
                            *v366.m256i_i8 = v468;
                        } else {
                            ++v179;
                        }
                        v178 = v371 + 1;
                        v366.m256i_i32[4] = v371 + 1;
                        v366.m256i_i32[6] = 8;
                        v177 = 8 + 8;
                        v373 = 0;
                    } while (v177 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v366.m256i_i64[2] = new DESKeySpec();
                    if (v366.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v366.m256i_u64[2]) = *(v366.m256i_u64[1]);
                    v366.m256i_i64[1] = v366.m256i_i64[3];
                    v366.m256i_i64[2] = v366.m256i_i64[3];
                    v366.m256i_i64[3] = v366.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v366.m256i_i64[2] != 0) {
                        super.<init>(v366.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v366.m256i_i64[0] != 0) {
                            v366.m256i_i64[0] = v366.m256i_i64[0].generateSecret(v366.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v196 = new IvParameterSpec();
                            v366.m256i_i64[1] = v196;
                            if (v196 == 0) {
                                // goto LABEL_4;
                            }
                            v366.m256i_i64[2] = v196;
                            v366.m256i_i32[6] = 8;
                            v366.m256i_i64[3] = new byte[8];
                            if (v366.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v366.m256i_i64[2] != 0) {
                                super.<init>(v366.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v364 != 0) {
                                    v364.init(v365);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v364 = 48;
                                    v201 = new long[48];
                                    if (v201 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v364 = 0;
                                    if (((int)(NativeSupport.raw(84093, v395))) != 0) {
                                        // goto LABEL_232;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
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
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v395 = v204.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v206 = NewGlobalRef(v395);
                                    v203 = sub_46EF4360ED20(env, 84093, v206);
                                    // label LABEL_232:
                                    v364 = sub_46EF4360F510(env, v203);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v365 = 0;
                                    v366.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v377 = v364;
                                    v371 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v203 != 0) {
                                        v364 = v203.substring(v365);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(84103, v394))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v221 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v394 = v221.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v223 = NewGlobalRef(v394);
                                        v220 = sub_46EF4360ED20(env, 84103, v223);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v364 != 0) {
                                            v364 = v364.getBytes(v220);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v365 = 0;
                                            v366.m256i_i64[0] = v364;
                                            v366.m256i_i32[2] = 0;
                                            if (v364 != 0) {
                                                if ((v366.m256i_i32[2] < v364.length) && (v366.m256i_i32[2] >= 0)) {
                                                    v227 = GetPrimitiveArrayCritical(v364, 0);
                                                    v366.m256i_i32[0] = *(v227 + v366.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v364, v227, 2);
                                                    v366.m256i_i64[0] = ((long)v366.m256i_u32[0]) << 56;
                                                    v366.m256i_i64[1] = v364;
                                                    v366.m256i_i32[4] = 1;
                                                    if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                        v229 = GetPrimitiveArrayCritical(v364, 0);
                                                        v366.m256i_i32[2] = *(v229 + v366.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v364, v229, 2);
                                                        v366.m256i_i64[2] = 2;
                                                        v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 48;
                                                        v366.m256i_i64[1] = v364;
                                                        if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                            v231 = GetPrimitiveArrayCritical(v364, 0);
                                                            v366.m256i_i32[2] = *(v231 + v366.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v364, v231, 2);
                                                            v366.m256i_i64[2] = 3;
                                                            v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 40;
                                                            v366.m256i_i64[1] = v364;
                                                            if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                v233 = GetPrimitiveArrayCritical(v364, 0);
                                                                v366.m256i_i32[2] = *(v233 + v366.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v364, v233, 2);
                                                                v366.m256i_i64[2] = 4;
                                                                v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 32;
                                                                v366.m256i_i64[1] = v364;
                                                                if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                    v235 = GetPrimitiveArrayCritical(v364, 0);
                                                                    v366.m256i_i32[2] = *(v235 + v366.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v364, v235, 2);
                                                                    v366.m256i_i64[2] = 5;
                                                                    v366.m256i_i64[0] = (int)(v366.m256i_i32[2] << 24);
                                                                    v366.m256i_i64[1] = v364;
                                                                    if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                        v237 = GetPrimitiveArrayCritical(v364, 0);
                                                                        v366.m256i_i32[2] = *(v237 + v366.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v364, v237, 2);
                                                                        v366.m256i_i64[2] = 6;
                                                                        v366.m256i_i64[0] = v366.m256i_u8[8] << 16;
                                                                        v366.m256i_i64[1] = v364;
                                                                        if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                            v239 = GetPrimitiveArrayCritical(v364, 0);
                                                                            v366.m256i_i32[2] = *(v239 + v366.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v364, v239, 2);
                                                                            v366.m256i_i64[2] = 7;
                                                                            v366.m256i_i64[0] = (int)(v366.m256i_i16[4] << 8);
                                                                            v366.m256i_i64[1] = v364;
                                                                            if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                                v241 = GetPrimitiveArrayCritical(v364, 0);
                                                                                v366.m256i_i32[2] = *(v241 + v366.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v364, v241, 2);
                                                                                v366.m256i_i64[0] = v366.m256i_u8[8];
                                                                                v366.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v366.m256i_u64[1]) = *v366.m256i_i8;
                                                                                v366.m256i_i64[0] = v366.m256i_i64[2];
                                                                                v366.m256i_i32[2] = 8;
                                                                                v243 = new byte[8];
                                                                                v366.m256i_i64[1] = v243;
                                                                                if (v243 != 0) {
                                                                                    v375 = 0 + 1;
                                                                                    while (1) {
                                                                                        v376 = v371;
                                                                                        v377 = v377;
                                                                                        v366.m256i_i64[2] = v243;
                                                                                        v366.m256i_i32[6] = 0;
                                                                                        v367 = (int)(SHIBYTE(v366.m256i_i64[1]));
                                                                                        if (v366.m256i_i32[6] >= v243.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v243, v366.m256i_u32[6], 1, v367, String.class);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 1;
                                                                                        v367 = (int)(SBYTE6(v366.m256i_i64[1]));
                                                                                        v259 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v259) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 2;
                                                                                        v367 = (int)(SBYTE5(v366.m256i_i64[1]));
                                                                                        v261 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v261) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 3;
                                                                                        v263 = (int)(v366.m256i_i64[1] >>> 32);
                                                                                        v263 = SBYTE4(v366.m256i_i64[1]);
                                                                                        v264 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v264) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v263);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 4;
                                                                                        v266 = v366.m256i_i64[1] >> 24;
                                                                                        v266 = SBYTE3(v366.m256i_i64[1]);
                                                                                        v267 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v267) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v266);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 5;
                                                                                        v269 = v366.m256i_i64[1] >> 16;
                                                                                        v269 = SBYTE2(v366.m256i_i64[1]);
                                                                                        v270 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v270) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v269);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 6;
                                                                                        v272 = v366.m256i_i64[1] >> 8;
                                                                                        v272 = SBYTE1(v366.m256i_i64[1]);
                                                                                        v273 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v273) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v272);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 7;
                                                                                        v367 = (int)(((int)(v366.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v367 = (byte)v366.m256i_i64[1];
                                                                                        v275 = v366.m256i_i64[1].length;
                                                                                        if ((v366.m256i_i32[6] >= v275) || (v366.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v366.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v366.m256i_i64[1] = v366.m256i_i64[1].doFinal(v366.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v366.m256i_i32[4] = 0;
                                                                                        if (v366.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v279 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[4] >= v279) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v280 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[2] = *(v280 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v280, 2);
                                                                                        v366.m256i_i64[1] = ((long)v366.m256i_u32[2]) << 56;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 1;
                                                                                        v281 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v281) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v282 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v282 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v282, 2);
                                                                                        v366.m256i_i64[3] = 2;
                                                                                        v366.m256i_i64[1] = ((long)v366.m256i_u8[16]) << 48;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v283 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v283) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v284 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v284 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v284, 2);
                                                                                        v366.m256i_i64[3] = 3;
                                                                                        v366.m256i_i64[1] = ((long)v366.m256i_u8[16]) << 40;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v285 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v285) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v286 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v286 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v286, 2);
                                                                                        v366.m256i_i64[3] = 4;
                                                                                        v366.m256i_i64[1] = ((long)v366.m256i_u8[16]) << 32;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v287 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v287) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v288 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v288 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v288, 2);
                                                                                        v366.m256i_i64[3] = 5;
                                                                                        v366.m256i_i64[1] = (int)(v366.m256i_i32[4] << 24);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v289 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v289) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v290 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v290 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v290, 2);
                                                                                        v366.m256i_i64[3] = 6;
                                                                                        v366.m256i_i64[1] = v366.m256i_u8[16] << 16;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v291 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v291) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v292 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v292 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v292, 2);
                                                                                        v366.m256i_i64[3] = 7;
                                                                                        v366.m256i_i64[1] = (int)(v366.m256i_i16[8] << 8);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v293 = v366.m256i_i64[1].length;
                                                                                        if ((v366.m256i_i32[6] >= v293) || (v366.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v294 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v294 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v294, 2);
                                                                                        v366.m256i_i64[3] = 255;
                                                                                        v366.m256i_i64[1] = v366.m256i_u8[16];
                                                                                        *(v366.m256i_u64[1]) = *v366.m256i_i8;
                                                                                        v366.m256i_i64[0] = v366.m256i_i64[2];
                                                                                        if (v373 >= 0xFF) {
                                                                                        } else {
                                                                                            v295 = v373 + 1;
                                                                                        }
                                                                                        if (v366.m256i_i32[2] != 0) {
                                                                                            if (v201 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v365) >= v201.length) || (((int)v365) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v201, (int)v365, 1, v366.m256i_i64[0], Cipher.class);
                                                                                            v364 = v376;
                                                                                            v365 = v377;
                                                                                            if (((int)v376) < ((int)v377)) {
                                                                                                if (v295 == 255) {
                                                                                                } else {
                                                                                                    v345 = v295 + 1;
                                                                                                }
                                                                                                v365 = v376;
                                                                                                v348 = v376 + 8;
                                                                                                v366.m256i_i32[0] = v376 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(84107, v393))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v314 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v393 = v314.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v316 = NewGlobalRef(v393);
                                                                                                v307 = sub_46EF4360ED20(env, 84107, v316);
                                                                                            }
                                                                                            v364 = sub_46EF4360F510(env, v307);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v364 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v307) >= v364.length) || (((int)v307) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v201, (int)v307, 1, v366.m256i_i64[0], String.class);
                                                                                            v364 = v376;
                                                                                            v365 = v377;
                                                                                            if (((int)v376) >= ((int)v377)) {
                                                                                                Ed.e = v201;
                                                                                                v357 = new ConcurrentHashMap();
                                                                                                if (v357 != 0) {
                                                                                                    if (v357 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    Ed.f = v357;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v295 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v295;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v372 = 0;
                                                                                        v377 = v377;
                                                                                        v365 = v376;
                                                                                        v373 = v376 + 8;
                                                                                        v366.m256i_i32[0] = v376 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v203 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v364 = v203.substring(v365);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(84108, v392))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v319 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v392 = v319.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v321 = NewGlobalRef(v392);
                                                                                            v318 = sub_46EF4360ED20(env, 84108, v321);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v364 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v364 = v364.getBytes(v318);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v365 = v375;
                                                                                        v366.m256i_i64[0] = v364;
                                                                                        v366.m256i_i32[2] = 0;
                                                                                        if (v364 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        if (v366.m256i_i32[2] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v324 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[0] = *(v324 + v366.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v324, 2);
                                                                                        v366.m256i_i64[0] = ((long)v366.m256i_u32[0]) << 56;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        v366.m256i_i32[4] = 1;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v326 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v326 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v326, 2);
                                                                                        v366.m256i_i64[2] = 2;
                                                                                        v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 48;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v328 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v328 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v328, 2);
                                                                                        v366.m256i_i64[2] = 3;
                                                                                        v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 40;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v330 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v330 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v330, 2);
                                                                                        v366.m256i_i64[2] = 4;
                                                                                        v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 32;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v332 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v332 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v332, 2);
                                                                                        v366.m256i_i64[2] = 5;
                                                                                        v366.m256i_i64[0] = (int)(v366.m256i_i32[2] << 24);
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v334 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v334 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v334, 2);
                                                                                        v366.m256i_i64[2] = 6;
                                                                                        v366.m256i_i64[0] = v366.m256i_u8[8] << 16;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v336 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v336 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v336, 2);
                                                                                        v366.m256i_i64[2] = 7;
                                                                                        v366.m256i_i64[0] = (int)(v366.m256i_i16[4] << 8);
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if ((v366.m256i_i32[4] >= v364.length) || (v366.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v338 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v338 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v338, 2);
                                                                                        *v366.m256i_i8 = v366.m256i_u8[8] | ((int)v366.m256i_u64[0]);
                                                                                        *(v366.m256i_u64[1]) = *v366.m256i_i8;
                                                                                        v366.m256i_i64[0] = v366.m256i_i64[2];
                                                                                        v366.m256i_i32[2] = 8;
                                                                                        v366.m256i_i64[1] = new byte[8];
                                                                                        ++v375;
                                                                                        if (v366.m256i_i64[1] == 0) {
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
                                                // goto LABEL_362;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_374:
                    // label LABEL_375:
                    // goto LABEL_4;
                }
                // label LABEL_362:
                // goto LABEL_375;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
