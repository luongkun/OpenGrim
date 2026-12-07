package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hd  (readable: BowBoost)
// module: Bow Boost
public class hd extends xC {

    private AV k; // La/AV;
    private bN G; // La/bN;
    private boolean n; // Z
    private boolean v; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public hd() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39cad8d0  (()V)
    // lift confidence: low
    public void R() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v26;
            long v33;
            long v38;
            long v44;
            long v47;
            long v49;
            long v55;
            long v60;
            long v61;
            long v62;
            long v65;
            long v69;
            long v75;
            long v76;
            long v80;
            long v83;
            long v88;
            long v89;
            long v93;
            long v95;
            long v100;
            long v101;
            long v104;
            long v106;
            long v108;
            long v114;
            long v120;
            long v130;
            long v132;
            long v136;
            long v138;
            long v143;
            long v144;
            long v148;
            long v152;
            long v158;
            long v163;
            long v171;
            long v173;
            long v179;
            long v181;
            long v186;
            long v187;
            long v190;
            long v192;
            long v194;
            long v200;
            long v209;
            long v218;
            long v220;
            long v224;
            long v226;
            long v231;
            long v232;
            long v236;
            long v245;
            long v251;
            long v256;
            long v264;
            long v266;
            long v272;
            long v274;
            long v279;
            long v280;
            long v284;
            boolean v288;
            long v292;
            long v294;
            long v296;
            long v299;
            long v300;
            long v306;
            long v307;
            long v311;
            byte v312;
            long v314;
            long v315;
            long v317;
            long v324;
            long v326;
            long v332;
            long v333;
            long v338;
            long v340;
            long v343;
            long v344;
            long v346;
            long v348;
            long v353;
            long v354;
            long v358;
            long v359;
            long v366;
            long v368;
            long v375;
            long v380;
            long v389;
            long v391;
            long v397;
            long v401;
            long v403;
            long v404;
            long v410;
            long v412;
            long v418;
            long v420;
            long v421;
            long v426;
            long v430;
            long v432;
            long v438;
            long v440;
            long v442;
            long v448;
            long v452;
            long v454;
            long v461;
            long v467;
            long v473;
            long v476;
            long v478;
            long v484;
            long v486;
            long v488;
            long v491;
            long v496;
            long v502;
            long v510;
            long v512;
            long v516;
            long v520;
            long v521;
            long v523;
            long v524;
            long v528;
            long v530;
            long v537;
            long v542;
            long v551;
            long v553;
            long v562;
            long v564;
            long v571;
            long v576;
            long v585;
            long v587;
            long v593;
            long v607;
            long v619;
            long v620;
            Object[] v621 = new Object[4];
            long v622;
            long v623;

        v8 = hd.a ^ 0x433F3ECF8180;
        if (((int)(NativeSupport.raw(39941, v619))) == 0) {
            v24 = Object.lookup();
            return;
            v26 = new Class[3];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = MethodType.class;
            v33 = MethodType.methodType();
            v622 = v24.findStatic();
            return;
            v38 = new Class[2];
            v44 = GetStaticObjectField(Long.class);
            v38[0] = v44;
            v38[1] = Long.TYPE;
            v47 = MethodType.methodType();
            v49 = new Object[3];
            v49[0] = v24;
            v49[1] = "\u00e6";
            v49[2] = v47;
            v619 = InternalUtil.invokeMethodHandle();
            v619 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v619);
            v619 = sub_46EF4360ED20(a1, 39941, v55);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            // label LABEL_16:
            self.m(0);
            // label LABEL_20:
            return;
            // goto LABEL_343;
        }
        if (Object.class == 0) {
            // goto LABEL_283;
        }
        // goto LABEL_283;
        if (Long.class == 0) {
            // goto LABEL_283;
        }
        if (Long.class == 0) {
            // goto LABEL_283;
        }
        v60 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_280;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        v61 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hd.a ^ 0x79B9A5A23EA9[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        // label LABEL_283:
        v292 = NativeSupport.exceptionOccurred();
        // goto LABEL_284;
        if (self == 0) {
            v294 = env;
            if (NullPointerException.class == 0) {
                v292 = NativeSupport.raw(a1);
                // goto LABEL_284;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_283;
        }
        self.method(hd.a ^ 0x79B9A5A23EA9, hd.a ^ 0x79B9A5A23EA9, 0, v61);
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (((int)(NativeSupport.raw(39943, v619))) != 0) {
            // label LABEL_66:
            v60 = env;
            v69 = NativeSupport.raw(a1, 3, Object.class, 0);
            v69[0] = self;
            v75 = Long.valueOf();
            v69[1] = v75;
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            v76 = Long.valueOf();
            v69[2] = v76;
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            v80 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            v620 = (int)(v80.booleanValue());
            if (((int)v620) == 0) {
                // goto LABEL_16;
            }
            if (((int)(NativeSupport.raw(39950, v619))) == 0) {
                v452 = Object.lookup();
                return;
                v454 = new Class[3];
                v454[0] = MethodHandles.Lookup.class;
                v454[1] = String.class;
                v454[2] = MethodType.class;
                v461 = MethodType.methodType();
                v622 = v452.findStatic();
                return;
                v467 = new Class[2];
                v473 = GetStaticObjectField(Long.class);
                v467[0] = v473;
                v467[1] = Long.TYPE;
                v476 = MethodType.methodType();
                v478 = new Object[3];
                v478[0] = v452;
                v478[1] = "\u00e6";
                v478[2] = v476;
                v619 = InternalUtil.invokeMethodHandle();
                v619 = InternalUtil.spreadOf();
                v484 = NewGlobalRef(v619);
                v619 = sub_46EF4360ED20(a1, 39950, v484);
            }
            v83 = new Object[2];
            v88 = Long.valueOf();
            v83[0] = v88;
            v89 = Long.valueOf();
            v83[1] = v89;
            v93 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(39951, v619))) == 0) {
                v486 = Object.lookup();
                return;
                v488 = new Class[3];
                v491 = env;
                NativeSupport.raw(a1, v488, 0, MethodHandles.Lookup.class);
                v488[1] = String.class;
                v488[2] = MethodType.class;
                v496 = MethodType.methodType();
                v622 = v486.findStatic();
                v502 = new Class[2];
                v502[0] = Long.TYPE;
                v502[1] = Long.TYPE;
                v510 = MethodType.methodType();
                v512 = new Object[3];
                v512[0] = v486;
                v512[1] = "I";
                v512[2] = v510;
                v619 = InternalUtil.invokeMethodHandle();
                v619 = InternalUtil.spreadOf();
                v516 = NewGlobalRef(v619);
                v619 = sub_46EF4360ED20(a1, 39951, v516);
            }
            v95 = new Object[2];
            v100 = Long.valueOf();
            v95[0] = v100;
            v101 = Long.valueOf();
            v95[1] = v101;
            v104 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(39953, v619))) == 0) {
                v106 = Object.lookup();
                return;
                v108 = new Class[3];
                v108[0] = MethodHandles.Lookup.class;
                v108[1] = String.class;
                v108[2] = MethodType.class;
                v114 = MethodType.methodType();
                return;
                v623 = v106.findStatic();
                return;
                v120 = new Class[4];
                v120[0] = Object.class;
                v120[1] = Object.class;
                v120[2] = Long.TYPE;
                v120[3] = Long.TYPE;
                v130 = MethodType.methodType();
                v132 = new Object[3];
                v132[0] = v106;
                v132[1] = "\u00ce";
                v132[2] = v130;
                v619 = InternalUtil.invokeMethodHandle();
                v619 = InternalUtil.spreadOf();
                v136 = NewGlobalRef(v619);
                v619 = sub_46EF4360ED20(a1, 39953, v136);
            }
            v138 = new Object[4];
            v138[0] = v93;
            v138[1] = v104;
            v143 = Long.valueOf();
            v138[2] = v143;
            v144 = Long.valueOf();
            v138[3] = v144;
            v148 = InternalUtil.invokeSpread();
            if ((v148 instanceof C01) == 0) {
                // label LABEL_344:
                return;
            }
            if (v148 != 0) {
                if (((int)(NativeSupport.raw(39965, v619))) == 0) {
                    v622 = Object.lookup();
                    return;
                    v152 = new Class[3];
                    v152[0] = MethodHandles.Lookup.class;
                    v152[1] = String.class;
                    v152[2] = MethodType.class;
                    v158 = MethodType.methodType();
                    return;
                    v622 = v622.findStatic();
                    return;
                    v163 = new Class[2];
                    v163[0] = Long.TYPE;
                    v163[1] = Long.TYPE;
                    v171 = MethodType.methodType();
                    v173 = new Object[3];
                    v173[0] = v622;
                    v173[1] = "\u00e6";
                    v173[2] = v171;
                    v619 = InternalUtil.invokeMethodHandle();
                    v619 = InternalUtil.spreadOf();
                    v179 = NewGlobalRef(v619);
                    v619 = sub_46EF4360ED20(a1, 39965, v179);
                }
                v181 = new Object[2];
                v186 = Long.valueOf();
                v181[0] = v186;
                v187 = Long.valueOf();
                v181[1] = v187;
                v190 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(39966, v619))) == 0) {
                    v192 = Object.lookup();
                    return;
                    v194 = new Class[3];
                    v194[0] = MethodHandles.Lookup.class;
                    v194[1] = String.class;
                    v194[2] = MethodType.class;
                    v200 = MethodType.methodType();
                    return;
                    v623 = v192.findStatic();
                    v209 = new Class[3];
                    v209[0] = Object.class;
                    v209[1] = Long.TYPE;
                    v209[2] = Long.TYPE;
                    v218 = MethodType.methodType();
                    v220 = new Object[3];
                    v220[0] = v192;
                    v220[1] = "\u00ce";
                    v220[2] = v218;
                    v619 = InternalUtil.invokeMethodHandle();
                    v619 = InternalUtil.spreadOf();
                    v224 = NewGlobalRef(v619);
                    v619 = sub_46EF4360ED20(a1, 39966, v224);
                }
                v226 = new Object[3];
                v226[0] = v148;
                v231 = Long.valueOf();
                v226[1] = v231;
                v232 = Long.valueOf();
                v226[2] = v232;
                v236 = InternalUtil.invokeSpread();
                if ((CFG.Q(self, v236.intValue())) == 0) {
                    // goto LABEL_343;
                }
                if ((CFG.Q(self, v236.intValue()).w(1)) == 0) {
                    // goto LABEL_343;
                }
                if (((int)(NativeSupport.raw(39968, v619))) == 0) {
                    v622 = Object.lookup();
                    return;
                    v245 = new Class[3];
                    v245[0] = MethodHandles.Lookup.class;
                    v245[1] = String.class;
                    v245[2] = MethodType.class;
                    v251 = MethodType.methodType();
                    return;
                    v622 = v622.findStatic();
                    return;
                    v256 = new Class[2];
                    v256[0] = Long.TYPE;
                    v256[1] = Long.TYPE;
                    v264 = MethodType.methodType();
                    v266 = new Object[3];
                    v266[0] = v622;
                    v266[1] = "I";
                    v266[2] = v264;
                    v619 = InternalUtil.invokeMethodHandle();
                    v619 = InternalUtil.spreadOf();
                    v272 = NewGlobalRef(v619);
                    v619 = sub_46EF4360ED20(a1, 39968, v272);
                }
                v274 = new Object[2];
                v279 = Long.valueOf();
                v274[0] = v279;
                v280 = Long.valueOf();
                v274[1] = v280;
                v284 = InternalUtil.invokeSpread();
                if ((CFG.Q(self, v236.intValue()).w(1).M()) == 0) {
                    // goto LABEL_343;
                }
                if ((CFG.Q(self, v236.intValue()).w(1).M().O(v284)) == 0) {
                    // goto LABEL_343;
                }
                if (v190 == 0) {
                    // goto LABEL_343;
                }
                v620 = v190.W(CFG.Q(self, v236.intValue()).w(1).M().O(v284).d());
                v288 = ((int)v620) == 0;
                if (!v288) {
                    super.R();
                    // goto LABEL_20;
                    // goto LABEL_343;
                }
                if (self != 0) {
                    self.m(0);
                    return;
                } else {
                    v523 = env;
                    if (NullPointerException.class == 0) {
                        v524 = NativeSupport.raw(a1);
                        // label LABEL_529:
                        v346 = env;
                        if ((NativeSupport.raw(a1, v524, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(39975, v619))) == 0) {
                                v562 = Object.lookup();
                                return;
                                v564 = new Class[3];
                                v564[0] = MethodHandles.Lookup.class;
                                v564[1] = String.class;
                                v564[2] = MethodType.class;
                                v571 = MethodType.methodType();
                                return;
                                v562.findStatic();
                                return;
                                v576 = new Class[3];
                                v576[0] = Object.class;
                                v576[1] = Long.TYPE;
                                v576[2] = Long.TYPE;
                                v585 = MethodType.methodType();
                                v587 = new Object[3];
                                v587[0] = v562;
                                v587[1] = "\u00e6";
                                v587[2] = v585;
                                v619 = InternalUtil.invokeMethodHandle();
                                v619 = InternalUtil.spreadOf();
                                v593 = NewGlobalRef(v619);
                                v619 = sub_46EF4360ED20(a1, 39975, v593);
                            }
                            v348 = new Object[3];
                            v348[0] = v524;
                            // label LABEL_335:
                            v353 = Long.valueOf();
                            v348[1] = v353;
                            v354 = Long.valueOf();
                            v348[2] = v354;
                            v358 = InternalUtil.invokeSpread();
                            if (v358 != 0) {
                                v359 = env;
                                // label LABEL_566:
                                NativeSupport.raw(a1);
                                return;
                            }
                            // label LABEL_343:
                            // goto LABEL_344;
                        }
                        // goto LABEL_565;
                        // goto LABEL_564;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v524 = NativeSupport.exceptionOccurred();
                // goto LABEL_529;
            }
            if (self != 0) {
                self.m(0);
                return;
            } else {
                v520 = env;
                if (NullPointerException.class == 0) {
                    v521 = NativeSupport.raw(a1);
                    // label LABEL_497:
                    v346 = env;
                    if ((NativeSupport.raw(a1, v521, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(39963, v619))) != 0) {
                            // goto LABEL_332;
                        }
                        v528 = Object.lookup();
                        return;
                        v530 = new Class[3];
                        v530[0] = MethodHandles.Lookup.class;
                        v530[1] = String.class;
                        v530[2] = MethodType.class;
                        v537 = MethodType.methodType();
                        return;
                        v528.findStatic();
                        return;
                        v542 = new Class[3];
                        v542[0] = Object.class;
                        v542[1] = Long.TYPE;
                        v542[2] = Long.TYPE;
                        v551 = MethodType.methodType();
                        v553 = new Object[3];
                        v553[0] = v528;
                        v553[1] = "\u00e6";
                        v553[2] = v551;
                        v619 = InternalUtil.invokeMethodHandle();
                        v619 = InternalUtil.spreadOf();
                        v397 = NewGlobalRef(v619);
                        // goto LABEL_374;
                    }
                    // goto LABEL_565;
                    // goto LABEL_564;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v521 = NativeSupport.exceptionOccurred();
            // goto LABEL_497;
            // label LABEL_54:
            v62 = NativeSupport.exceptionOccurred();
            // goto LABEL_55;
            // goto LABEL_283;
            // label LABEL_280:
            v292 = NativeSupport.raw(a1);
            // label LABEL_284:
            v296 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_301;
            }
            if ((NativeSupport.raw(a1, v292, Pl.class)) == 0) {
                v312 = v292 instanceof Pl;
                // goto LABEL_329;
            }
            // label LABEL_286:
            if (((int)(NativeSupport.raw(39946, v619))) != 0) {
                // goto LABEL_287;
            }
            if (Object.class == 0) {
                // goto LABEL_306;
            }
            if (lookup == 0) {
                // goto LABEL_306;
            }
            v314 = Object.lookup();
            // goto LABEL_306;
            v299 = env;
            if (Class.class == 0) {
                // goto LABEL_326;
            }
            v317 = NativeSupport.raw(a1, 3, Class.class, 0);
            v299 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v317, 0, MethodHandles.Lookup.class);
            v299 = env;
            if (String.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v317, 1, String.class);
            v299 = env;
            if (MethodType.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v317, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_306;
            }
            v324 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            // goto LABEL_306;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_306;
            }
            v326 = env;
            if (self.findStatic == 0) {
                v315 = NativeSupport.raw(a1);
                // goto LABEL_327;
            }
            v607 = NativeSupport.raw(a1, aBxes);
            v314.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            v332 = env;
            v333 = NativeSupport.raw(a1, 3, Class.class, 0, v607, v324, MethodHandles.Lookup.class);
            v332 = env;
            NativeSupport.raw(a1, v333, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            v338 = env;
            if (Long.TYPE == 0) {
                v344 = NativeSupport.raw(a1);
                // goto LABEL_420;
            }
            v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v333[1] = v340;
            v333[2] = Long.TYPE;
            // label LABEL_325:
            // label LABEL_420:
            if ((v344 instanceof Pl) == 0) {
                v359 = env;
                // goto LABEL_566;
            }
            // goto LABEL_331;
            v332 = env;
            v442 = NativeSupport.raw(a1, 3, Object.class, 0, v333);
            v442[0] = v314;
            v442[1] = "\u00e6";
            v442[2] = v343;
            v619 = InternalUtil.invokeMethodHandle();
            v619 = InternalUtil.spreadOf();
            v448 = NewGlobalRef(v619);
            v619 = sub_46EF4360ED20(a1, 39946, v448);
            // label LABEL_287:
            v299 = env;
            v300 = NativeSupport.raw(a1, 3, Object.class, 0);
            v300[0] = v344;
            if (Long.class == 0) {
                // goto LABEL_306;
            }
            if (Long.class == 0) {
                // goto LABEL_306;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_306;
            }
            v306 = Long.valueOf();
            v300[1] = v306;
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            v307 = Long.valueOf();
            v300[2] = v307;
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_306;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_306;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_306;
            }
            v311 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            if (v311 != 0) {
                Throw();
                // label LABEL_306:
                v315 = NativeSupport.exceptionOccurred();
                // goto LABEL_327;
            }
            v440 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_306;
            v315 = NativeSupport.raw(a1);
            // label LABEL_327:
            v346 = env;
            v312 = NativeSupport.raw(a1, v315, Pl.class);
            // label LABEL_329:
            if (v312 != 0) {
                // label LABEL_330:
                // label LABEL_331:
                if (((int)(NativeSupport.raw(39947, v619))) != 0) {
                    // label LABEL_332:
                    v348 = new Object[3];
                    v348[0] = v315;
                    // goto LABEL_335;
                }
                v366 = Object.lookup();
                return;
                v368 = new Class[3];
                v368[0] = MethodHandles.Lookup.class;
                v368[1] = String.class;
                v368[2] = MethodType.class;
                v375 = MethodType.methodType();
                return;
                v366.findStatic();
                return;
                v380 = new Class[3];
                v380[0] = Object.class;
                v380[1] = Long.TYPE;
                v380[2] = Long.TYPE;
                v389 = MethodType.methodType();
                v391 = new Object[3];
                v391[0] = v366;
                v391[1] = "\u00e6";
                v391[2] = v389;
                v619 = InternalUtil.invokeMethodHandle();
                v619 = InternalUtil.spreadOf();
                v397 = NewGlobalRef(v619);
                // label LABEL_374:
                v619 = sub_46EF4360ED20(a1, 39947, v397);
                // goto LABEL_332;
            }
            // label LABEL_565:
            v359 = env;
            // goto LABEL_566;
            // label LABEL_564:
            NativeSupport.raw(a1);
            // goto LABEL_565;
            // label LABEL_326:
            v315 = NativeSupport.raw(a1);
            // goto LABEL_327;
            // goto LABEL_325;
            v344 = NativeSupport.raw(a1);
            // goto LABEL_420;
            NativeSupport.exceptionOccurred();
            // label LABEL_301:
            // goto LABEL_565;
        }
        if (Object.class == 0) {
            // goto LABEL_54;
        }
        if (lookup == 0) {
            // goto LABEL_54;
        }
        v401 = Object.lookup();
        // goto LABEL_54;
        v403 = env;
        if (Class.class == 0) {
            // goto LABEL_408;
        }
        v404 = NativeSupport.raw(a1, 3, Class.class, 0);
        v403 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v404, 0, MethodHandles.Lookup.class);
        v403 = env;
        if (String.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v404, 1, String.class);
        v403 = env;
        if (MethodType.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v404, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_54;
        }
        v410 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        // goto LABEL_54;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_54;
        }
        v412 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v401.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            if (Boolean.class == 0) {
                // goto LABEL_54;
            }
            v418 = env;
            v623 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v403 = env;
            // label LABEL_408:
            v62 = NativeSupport.raw(a1);
            // goto LABEL_55;
            NativeSupport.raw(a1, v420, 0, v421);
            if (Long.class == 0) {
                // goto LABEL_54;
            }
            v418 = env;
            v426 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v420[1] = v426;
            v420[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_54;
            }
            v430 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            v403 = env;
            v432 = NativeSupport.raw(a1, 3, Object.class, 0, v420, v410);
            v432[0] = v401;
            v432[1] = "\u00ce";
            v432[2] = v430;
            if (InternalUtil.class == 0) {
                // goto LABEL_54;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_54;
            }
            v619 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_54;
            }
            v619 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            v438 = NewGlobalRef(v619);
            v619 = sub_46EF4360ED20(a1, 39943, v438);
            // goto LABEL_66;
            // goto LABEL_408;
            v62 = NativeSupport.raw(a1);
        } else {
            v62 = NativeSupport.raw(a1);
        }
        // label LABEL_55:
        v65 = env;
        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
            if ((v62 instanceof Pl) == 0) {
                // goto LABEL_60;
            }
            // goto LABEL_330;
        }
        // goto LABEL_286;
    }

    // native EA: 0x46ef39cb4c70  (()V)
    // lift confidence: low
    public void W() {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v44;
            long v45;
            long v49;
            long v55;
            long v59;
            long v61;
            long v68;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v94;
            long v97;
            long v102;
            long v108;
            long v114;
            long v117;
            long v119;
            long v123;
            long v125;
            long v127;
            long v134;
            long v140;
            long v146;
            long v149;
            long v151;
            long v155;
            long v160;
            long v161;
            long v162;
            long v164;
            long v166;

        v166 = hd.a ^ 0x79B9A5A23EA9;
        if (self == 0) {
            // goto LABEL_61;
        }
        super.W();
        v11 = hd.a ^ 0x5EDF611C4989;
        if (((int)(NativeSupport.raw(39961, v160))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            return;
            v161 = v59.findStatic();
            return;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v59;
            v84[1] = "\u00e6";
            v84[2] = v82;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 39961, v90);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 == 0) {
            // goto LABEL_61;
        }
        v23.j(self);
        if (((int)(NativeSupport.raw(39969, v160))) == 0) {
            v92 = Object.lookup();
            return;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v102 = MethodType.methodType();
            v164 = v92.findStatic();
            return;
            v108 = new Class[2];
            v114 = GetStaticObjectField(Long.class);
            v108[0] = v114;
            v108[1] = Long.TYPE;
            v117 = MethodType.methodType();
            v119 = new Object[3];
            v119[0] = v92;
            v119[1] = "\u00e6";
            v119[2] = v117;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 39969, v123);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v36 == 0) {
            // goto LABEL_61;
        }
        v36.O(self);
        if (((int)(NativeSupport.raw(39970, v160))) == 0) {
            v125 = Object.lookup();
            return;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v134 = MethodType.methodType();
            v161 = v125.findStatic();
            return;
            v140 = new Class[2];
            v146 = GetStaticObjectField(Long.class);
            v140[0] = v146;
            v140[1] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v125;
            v151[1] = "\u00e6";
            v151[2] = v149;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 39970, v155);
        }
        v39 = new Object[2];
        v44 = Long.valueOf();
        v39[0] = v44;
        v45 = Long.valueOf();
        v39[1] = v45;
        v49 = InternalUtil.invokeSpread();
        if (v49 == 0) {
            // label LABEL_61:
            return;
        }
        v162 = v49.q(self);
        v55 = Long.valueOf(v166);
        v166[0] = /*value unresolved*/ null;
        self.I(v166);
        return;
        // goto LABEL_61;
    }

    // native EA: 0x46ef39cb6a30  ((La/YV;)V)
    // lift confidence: low
    public void L(YV arg0) {
            long v9;
            long v11;
            long v12;
            long v18;
            long v19;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v59;
            long v60;
            long v64;
            long v70;
            long v72;
            long v78;
            long v86;
            long v96;
            long v98;
            long v104;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v126;
            long v134;
            long v147;
            long v149;
            long v153;
            long v155;
            long v159;
            long v164;
            long v165;
            long v170;
            long v171;
            long v174;
            long v175;
            long v177;
            long v179;
            long v184;
            long v185;
            long v189;
            long v190;
            long v193;
            long v195;
            long v202;
            long v207;
            long v216;
            long v218;
            long v224;
            long v226;
            long v227;
            long v234;
            long v236;
            long v242;
            long v244;
            long v250;
            long v254;
            long v256;
            long v262;
            long v265;
            long v267;
            long v274;
            long v279;
            long v282;
            long v290;
            long v292;
            long v298;
            long v300;
            long v302;
            long v308;
            long v316;
            long v319;
            long v328;
            long v330;
            long v336;
            long v338;
            long v340;
            long v346;
            long v354;
            long v357;
            long v366;
            long v368;
            long v372;
            long v387;
            long v388;
            long v390;
            long v391;
            long v393;
            long v395;
            long v396;

        v9 = hd.a ^ 0x272DEE1D7322;
        if (((int)(NativeSupport.raw(39974, v387))) != 0) {
            // goto LABEL_6;
        }
        if (Object.class == 0) {
            // goto LABEL_145;
        }
        if (lookup == 0) {
            // goto LABEL_145;
        }
        v170 = Object.lookup();
        // goto LABEL_145;
        v226 = env;
        if (Class.class == 0) {
            // goto LABEL_224;
        }
        v227 = NativeSupport.raw(a1, 3, Class.class, 0);
        v226 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
        v226 = env;
        if (String.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v227, 1, String.class);
        v226 = env;
        if (MethodType.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v227, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_145;
        }
        v234 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        // goto LABEL_145;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_145;
        }
        v236 = env;
        if (self.findStatic == 0) {
            v171 = NativeSupport.raw(a1);
            // goto LABEL_146;
        }
        NativeSupport.raw(a1, aBxes);
        v170.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (Boolean.class == 0) {
            // goto LABEL_145;
        }
        v242 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_256;
        }
        v388 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v226 = env;
        if (Class.class == 0) {
            // goto LABEL_224;
        }
        v244 = NativeSupport.raw(a1, 3, Class.class, 0);
        v226 = env;
        if (Object.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v244, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_145;
        }
        v242 = env;
        if (Long.TYPE == 0) {
            // label LABEL_256:
            v171 = NativeSupport.raw(a1);
            // goto LABEL_146;
        }
        v250 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v244[1] = v250;
        v244[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_145;
        }
        v254 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v226 = env;
        if (Object.class == 0) {
            // label LABEL_224:
            v171 = NativeSupport.raw(a1);
            // goto LABEL_146;
        }
        v256 = NativeSupport.raw(a1, 3, Object.class, 0, v244, v234);
        v256[0] = v170;
        v256[1] = "\u00ce";
        v256[2] = v254;
        if (InternalUtil.class == 0) {
            // goto LABEL_145;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_145;
        }
        v387 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_145;
        }
        v387 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v262 = NewGlobalRef(v387);
        v387 = sub_46EF4360ED20(a1, 39974, v262);
        // label LABEL_6:
        v11 = env;
        if (Object.class == 0) {
            v175 = NativeSupport.raw(a1);
            // label LABEL_153:
            v177 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v175, Pl.class)) != 0) {
                    // label LABEL_155:
                    if (((int)(NativeSupport.raw(39978, v387))) == 0) {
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
                        v218[1] = "\u00e6";
                        v218[2] = v216;
                        v387 = InternalUtil.invokeMethodHandle();
                        v387 = InternalUtil.spreadOf();
                        v224 = NewGlobalRef(v387);
                        v387 = sub_46EF4360ED20(a1, 39978, v224);
                    }
                    v179 = new Object[3];
                    v179[0] = v175;
                    v184 = Long.valueOf();
                    v179[1] = v184;
                    v185 = Long.valueOf();
                    v179[2] = v185;
                    v189 = InternalUtil.invokeSpread();
                    if (v189 == 0) {
                        // goto LABEL_226;
                    }
                    v190 = env;
                    // label LABEL_197:
                    NativeSupport.raw(a1);
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v190 = env;
            // goto LABEL_197;
        }
        v12 = NativeSupport.raw(a1, 3, Object.class, 0);
        v12[0] = v189;
        if (Long.class == 0) {
            // goto LABEL_149;
        }
        if (Long.class == 0) {
            // goto LABEL_149;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_149;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v19 = Long.valueOf();
        v12[2] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_149;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_149;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_149;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_145:
            v171 = NativeSupport.exceptionOccurred();
            // label LABEL_146:
            v174 = env;
            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                // goto LABEL_151;
            }
            // goto LABEL_155;
        }
        // label LABEL_149:
        v175 = NativeSupport.exceptionOccurred();
        // goto LABEL_153;
        v390 = (int)(v23.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (((int)v390) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(39980, v387))) == 0) {
            v265 = Object.lookup();
            return;
            v267 = new Class[3];
            v267[0] = MethodHandles.Lookup.class;
            v267[1] = String.class;
            v267[2] = MethodType.class;
            v274 = MethodType.methodType();
            return;
            v265.findStatic();
            return;
            v279 = new Class[3];
            v282 = env;
            NativeSupport.raw(a1, v279, 0, Object.class);
            v279[1] = Long.TYPE;
            v279[2] = Long.TYPE;
            v290 = MethodType.methodType();
            v292 = new Object[3];
            v292[0] = v265;
            v292[1] = "\u00ce";
            v292[2] = v290;
            v387 = InternalUtil.invokeMethodHandle();
            v387 = InternalUtil.spreadOf();
            v298 = NewGlobalRef(v387);
            v387 = sub_46EF4360ED20(a1, 39980, v298);
        }
        v26 = new Object[3];
        v26[0] = arg0;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v39 = new tS();
        if (v39 == 0) {
            return;
        }
        v393 = 1;
        if (((int)(NativeSupport.raw(39981, v387))) == 0) {
            v300 = Object.lookup();
            return;
            v302 = new Class[3];
            v302[0] = MethodHandles.Lookup.class;
            v302[1] = String.class;
            v302[2] = MethodType.class;
            v308 = MethodType.methodType();
            return;
            v300.findStatic();
            v316 = new Class[3];
            v319 = env;
            NativeSupport.raw(a1, v316, 0, Object.class);
            v316[1] = Long.TYPE;
            v316[2] = Long.TYPE;
            v328 = MethodType.methodType();
            v330 = new Object[3];
            v330[0] = v300;
            v330[1] = "\u00ce";
            v330[2] = v328;
            v387 = InternalUtil.invokeMethodHandle();
            v387 = InternalUtil.spreadOf();
            v336 = NewGlobalRef(v387);
            v387 = sub_46EF4360ED20(a1, 39981, v336);
        }
        v41 = new Object[3];
        v41[0] = v36;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        v395 = (int)(v51.booleanValue());
        if (((int)(NativeSupport.raw(39983, v387))) == 0) {
            v338 = Object.lookup();
            return;
            v340 = new Class[3];
            v340[0] = MethodHandles.Lookup.class;
            v340[1] = String.class;
            v340[2] = MethodType.class;
            v346 = MethodType.methodType();
            return;
            v338.findStatic();
            v354 = new Class[3];
            v357 = env;
            NativeSupport.raw(a1, v354, 0, Object.class);
            v354[1] = Long.TYPE;
            v354[2] = Long.TYPE;
            v366 = MethodType.methodType();
            v368 = new Object[3];
            v368[0] = v338;
            v368[1] = "\u00ce";
            v368[2] = v366;
            v387 = InternalUtil.invokeMethodHandle();
            v387 = InternalUtil.spreadOf();
            v372 = NewGlobalRef(v387);
            v387 = sub_46EF4360ED20(a1, 39983, v372);
        }
        v54 = new Object[3];
        v54[0] = v36;
        v59 = Long.valueOf();
        v54[1] = v59;
        v60 = Long.valueOf();
        v54[2] = v60;
        v64 = InternalUtil.invokeSpread();
        v396 = (int)(v64.booleanValue());
        if (v39 == 0) {
            // label LABEL_226:
            return;
        }
        super.<init>(v393);
        if (((int)(NativeSupport.raw(39985, v387))) == 0) {
            v70 = Object.lookup();
            return;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v78 = MethodType.methodType();
            return;
            v388 = v70.findStatic();
            v86 = new Class[4];
            v86[0] = Object.class;
            v86[1] = Object.class;
            v86[2] = Long.TYPE;
            v86[3] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v70;
            v98[1] = "\u00ce";
            v98[2] = v96;
            v387 = InternalUtil.invokeMethodHandle();
            v387 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v387);
            v387 = sub_46EF4360ED20(a1, 39985, v104);
        }
        v106 = new Object[4];
        v106[0] = arg0;
        v106[1] = v39;
        v111 = Long.valueOf();
        v106[2] = v111;
        v112 = Long.valueOf();
        v106[3] = v112;
        InternalUtil.invokeSpread();
        v391 = 1;
        if (((int)(NativeSupport.raw(39986, v387))) == 0) {
            v117 = Object.lookup();
            return;
            v119 = new Class[3];
            v119[0] = MethodHandles.Lookup.class;
            v119[1] = String.class;
            v119[2] = MethodType.class;
            v126 = MethodType.methodType();
            return;
            v388 = v117.findStatic();
            v134 = new Class[4];
            v134[0] = Object.class;
            v134[1] = Boolean.TYPE;
            v134[2] = Long.TYPE;
            v134[3] = Long.TYPE;
            v147 = MethodType.methodType();
            v149 = new Object[3];
            v149[0] = v117;
            v149[1] = "\u00ce";
            v149[2] = v147;
            v387 = InternalUtil.invokeMethodHandle();
            v387 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v387);
            v387 = sub_46EF4360ED20(a1, 39986, v153);
        }
        v155 = new Object[4];
        v155[0] = arg0;
        v159 = Boolean.valueOf();
        v155[1] = v159;
        v164 = Long.valueOf();
        v155[2] = v164;
        v165 = Long.valueOf();
        v155[3] = v165;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef39cbad10  ((La/Y4;)V)
    // lift confidence: low
    public void b(Y4 arg0) {
            long v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            double v53;
            long v56;
            long v58;
            long v64;
            long v72;
            long v81;
            long v83;
            long v89;
            long v91;
            long v96;
            long v97;
            long v100;
            double v102;
            long v104;
            long v106;
            long v112;
            long v116;
            long v130;
            long v132;
            long v136;
            long v138;
            long v143;
            long v144;
            long v149;
            long v150;
            long v153;
            long v155;
            long v157;
            long v163;
            long v168;
            long v176;
            long v178;
            long v182;
            long v184;
            long v189;
            long v190;
            long v194;
            long v198;
            long v200;
            long v207;
            long v212;
            long v221;
            long v223;
            long v229;
            long v231;
            long v236;
            long v237;
            long v240;
            long v242;
            long v244;
            long v251;
            long v256;
            long v264;
            long v266;
            long v270;
            long v272;
            long v277;
            long v278;
            long v282;
            long v284;
            long v286;
            long v287;
            long v289;
            long v291;
            long v293;
            long v298;
            long v299;
            long v303;
            long v304;
            long v308;
            long v310;
            long v317;
            long v322;
            long v331;
            long v333;
            long v339;
            long v341;
            long v343;
            long v350;
            long v355;
            long v361;
            long v364;
            long v366;
            long v372;
            long v374;
            long v376;
            long v382;
            long v387;
            long v390;
            long v398;
            long v400;
            long v404;
            long v406;
            long v408;
            long v414;
            long v422;
            long v425;
            long v434;
            long v436;
            long v440;
            long v459;
            long v460;
            long v461;
            long v462;
            long v464;
            long v465;
            long v466;

        v462.m256i_i64[1] = 0x28FF00000001;
        v8 = hd.a ^ 0x71960CC022D2;
        v462.m256i_i64[0] = v8;
        v462.m256i_i64[1] = new Object[v462.m256i_u32[2]];
        if (v462.m256i_i64[1] == 0) {
            return;
        }
        *(v462.m256i_u64[1]) = *v462.m256i_i8;
        v462.m256i_i64[0] = v462.m256i_i64[2];
        *(v462.m256i_u64[2]) = *(v462.m256i_u64[1]);
        v462.m256i_i64[1] = v462.m256i_i64[3];
        v462.m256i_i64[2] = Long.valueOf(v462.m256i_u64[2]);
        v462.m256i_i32[6] = 0;
        v462.m256i_i64[2] = v462.m256i_i64[3];
        v462.m256i_i64[3] = v462.m256i_i64[2];
        v462.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_281;
        }
        v461 = self.y(v462);
        return;
        v464 = hd.a ^ 0x5969DCABEF10;
        if (self == 0) {
            v286 = env;
            if (NullPointerException.class == 0) {
                v284 = NativeSupport.raw(a1);
                // label LABEL_267:
                v291 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v284, Pl.class)) != 0) {
                        // goto LABEL_269;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v304 = env;
                // goto LABEL_285;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_263;
            }
        }
        v284 = NativeSupport.exceptionOccurred();
        // goto LABEL_267;
        v461 = NativeSupport.getField(self, v15);
        if (NativeSupport.hasException()) {
            // label LABEL_263:
            v287 = NativeSupport.exceptionOccurred();
            v289 = env;
            if ((NativeSupport.raw(a1, v287, Pl.class)) == 0) {
                // goto LABEL_315;
            }
            // label LABEL_269:
            v462.m256i_i64[0] = 0x4429845FEBCE58F8;
            v462.m256i_i64[1] = v464;
            if (((int)(NativeSupport.raw(39977, v459))) == 0) {
                v308 = Object.lookup();
                return;
                v310 = new Class[3];
                v310[0] = MethodHandles.Lookup.class;
                v310[1] = String.class;
                v310[2] = MethodType.class;
                v317 = MethodType.methodType();
                return;
                v308.findStatic();
                return;
                v322 = new Class[3];
                v322[0] = Object.class;
                v322[1] = Long.TYPE;
                v322[2] = Long.TYPE;
                v331 = MethodType.methodType();
                v333 = new Object[3];
                v333[0] = v308;
                v333[1] = "\u00e6";
                v333[2] = v331;
                v459 = InternalUtil.invokeMethodHandle();
                v459 = InternalUtil.spreadOf();
                v339 = NewGlobalRef(v459);
                v459 = sub_46EF4360ED20(a1, 39977, v339);
            }
            v293 = new Object[3];
            v293[0] = v287;
            v298 = Long.valueOf();
            v293[1] = v298;
            v299 = Long.valueOf();
            v293[2] = v299;
            v303 = InternalUtil.invokeSpread();
            if (v303 != 0) {
                v304 = env;
                // label LABEL_285:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_281:
            return;
        }
        if (((int)v303) != 0) {
            return;
        }
        v462.m256i_i64[0] = v464;
        if (((int)(NativeSupport.raw(39984, v459))) == 0) {
            v341 = Object.lookup();
            return;
            v343 = new Class[3];
            v343[0] = MethodHandles.Lookup.class;
            v343[1] = String.class;
            v343[2] = MethodType.class;
            v350 = MethodType.methodType();
            return;
            v460 = v341.findStatic();
            return;
            v355 = new Class[2];
            v361 = GetStaticObjectField(Long.class);
            v355[0] = v361;
            v355[1] = Long.TYPE;
            v364 = MethodType.methodType();
            v366 = new Object[3];
            v366[0] = v341;
            v366[1] = "I";
            v366[2] = v364;
            v459 = InternalUtil.invokeMethodHandle();
            v459 = InternalUtil.spreadOf();
            v372 = NewGlobalRef(v459);
            v459 = sub_46EF4360ED20(a1, 39984, v372);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v462.m256i_i64[0] = 0x44349D8BE960871A;
        v462.m256i_i64[1] = v464;
        if (((int)(NativeSupport.raw(39987, v459))) == 0) {
            v374 = Object.lookup();
            return;
            v376 = new Class[3];
            v376[0] = MethodHandles.Lookup.class;
            v376[1] = String.class;
            v376[2] = MethodType.class;
            v382 = MethodType.methodType();
            return;
            v374.findStatic();
            return;
            v387 = new Class[3];
            v390 = env;
            NativeSupport.raw(a1, v387, 0, Object.class);
            v387[1] = Long.TYPE;
            v387[2] = Long.TYPE;
            v398 = MethodType.methodType();
            v400 = new Object[3];
            v400[0] = v374;
            v400[1] = "\u00ce";
            v400[2] = v398;
            v459 = InternalUtil.invokeMethodHandle();
            v459 = InternalUtil.spreadOf();
            v404 = NewGlobalRef(v459);
            v459 = sub_46EF4360ED20(a1, 39987, v404);
        }
        v29 = new Object[3];
        v29[0] = v27;
        v34 = Long.valueOf();
        v29[1] = v34;
        v35 = Long.valueOf();
        v29[2] = v35;
        v39 = InternalUtil.invokeSpread();
        v462.m256i_i64[0] = 0x442B987CF2B01790;
        v462.m256i_i64[1] = v464;
        if (((int)(NativeSupport.raw(39990, v459))) == 0) {
            v406 = Object.lookup();
            return;
            v408 = new Class[3];
            v408[0] = MethodHandles.Lookup.class;
            v408[1] = String.class;
            v408[2] = MethodType.class;
            v414 = MethodType.methodType();
            return;
            v406.findStatic();
            v422 = new Class[3];
            v425 = env;
            NativeSupport.raw(a1, v422, 0, Object.class);
            v422[1] = Long.TYPE;
            v422[2] = Long.TYPE;
            v434 = MethodType.methodType();
            v436 = new Object[3];
            v436[0] = v406;
            v436[1] = "\u00ce";
            v436[2] = v434;
            v459 = InternalUtil.invokeMethodHandle();
            v459 = InternalUtil.spreadOf();
            v440 = NewGlobalRef(v459);
            v459 = sub_46EF4360ED20(a1, 39990, v440);
        }
        v41 = new Object[3];
        v41[0] = v39;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        v53 = v51.floatValue();
        v461 = (int)v53;
        v462.m256i_i64[0] = self;
        v462.m256i_i64[0] = v462.m256i_i64[0].G;
        v462.m256i_i64[1] = 0x4435A8E270D79838;
        v462.m256i_i64[2] = v464;
        if (((int)(NativeSupport.raw(39992, v459))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v64 = MethodType.methodType();
            return;
            v460 = v56.findStatic();
            v72 = new Class[3];
            v72[0] = Object.class;
            v72[1] = Long.TYPE;
            v72[2] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v56;
            v83[1] = "\u00ce";
            v83[2] = v81;
            v459 = InternalUtil.invokeMethodHandle();
            v459 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v459);
            v459 = sub_46EF4360ED20(a1, 39992, v89);
        }
        v91 = new Object[3];
        v91[0] = v462.m256i_i64[0];
        v96 = Long.valueOf();
        v91[1] = v96;
        v97 = Long.valueOf();
        v91[2] = v97;
        v100 = InternalUtil.invokeSpread();
        v102 = v100.floatValue();
        v462.m256i_i32[0] = (int)v102;
        *v462.m256i_i32 = -(*v462.m256i_i32);
        v462.m256i_i64[1] = 0x44291C499A87406D;
        v462.m256i_i64[2] = v464;
        if (((int)(NativeSupport.raw(39995, v459))) == 0) {
            v104 = Object.lookup();
            return;
            v106 = new Class[3];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v112 = MethodType.methodType();
            return;
            v465 = v104.findStatic();
            return;
            v116 = new Class[4];
            v116[0] = Float.TYPE;
            v116[1] = Float.TYPE;
            v116[2] = Long.TYPE;
            v116[3] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v104;
            v132[1] = "\u00e6";
            v132[2] = v130;
            v459 = InternalUtil.invokeMethodHandle();
            v459 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v459);
            v459 = sub_46EF4360ED20(a1, 39995, v136);
        }
        v138 = new Object[4];
        v143 = Float.valueOf();
        v138[0] = v143;
        v144 = Float.valueOf();
        v138[1] = v144;
        v149 = Long.valueOf();
        v138[2] = v149;
        v150 = Long.valueOf();
        v138[3] = v150;
        v153 = InternalUtil.invokeSpread();
        v462.m256i_i64[0] = v464;
        if (((int)(NativeSupport.raw(39996, v459))) == 0) {
            v155 = Object.lookup();
            return;
            v157 = new Class[3];
            v157[0] = MethodHandles.Lookup.class;
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v163 = MethodType.methodType();
            return;
            v466 = v155.findStatic();
            return;
            v168 = new Class[2];
            v168[0] = Long.TYPE;
            v168[1] = Long.TYPE;
            v176 = MethodType.methodType();
            v178 = new Object[3];
            v178[0] = v155;
            v178[1] = "\u00e6";
            v178[2] = v176;
            v459 = InternalUtil.invokeMethodHandle();
            v459 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v459);
            v459 = sub_46EF4360ED20(a1, 39996, v182);
        }
        v184 = new Object[2];
        v189 = Long.valueOf();
        v184[0] = v189;
        v190 = Long.valueOf();
        v184[1] = v190;
        v194 = InternalUtil.invokeSpread();
        v462.m256i_i64[0] = self;
        v462.m256i_i64[1] = v153;
        v462.m256i_i64[2] = self;
        v462.m256i_i64[2] = v462.m256i_i64[2].k;
        v462.m256i_i64[3] = 0x442864E80FCC0C24;
        if (((int)(NativeSupport.raw(39998, v459))) == 0) {
            v198 = Object.lookup();
            return;
            v200 = new Class[3];
            v200[0] = MethodHandles.Lookup.class;
            v200[1] = String.class;
            v200[2] = MethodType.class;
            v207 = MethodType.methodType();
            return;
            v460 = v198.findStatic();
            return;
            v212 = new Class[3];
            v212[0] = Object.class;
            v212[1] = Long.TYPE;
            v212[2] = Long.TYPE;
            v221 = MethodType.methodType();
            v223 = new Object[3];
            v223[0] = v198;
            v223[1] = "\u00ce";
            v223[2] = v221;
            v459 = InternalUtil.invokeMethodHandle();
            v459 = InternalUtil.spreadOf();
            v229 = NewGlobalRef(v459);
            v459 = sub_46EF4360ED20(a1, 39998, v229);
        }
        v231 = new Object[3];
        v231[0] = v462.m256i_i64[2];
        v236 = Long.valueOf();
        v231[1] = v236;
        v237 = Long.valueOf();
        v231[2] = v237;
        v240 = InternalUtil.invokeSpread();
        v462.m256i_i64[2] = v240;
        v462.m256i_i64[3] = 0x44309A79485B3CDF;
        if (((int)(NativeSupport.raw(40000, v459))) == 0) {
            v242 = Object.lookup();
            return;
            v244 = new Class[3];
            v244[0] = MethodHandles.Lookup.class;
            v244[1] = String.class;
            v244[2] = MethodType.class;
            v251 = MethodType.methodType();
            return;
            v464 = v242.findStatic();
            return;
            v256 = new Class[2];
            v256[0] = Long.TYPE;
            v256[1] = Long.TYPE;
            v264 = MethodType.methodType();
            v266 = new Object[3];
            v266[0] = v242;
            v266[1] = "I";
            v266[2] = v264;
            v459 = InternalUtil.invokeMethodHandle();
            v459 = InternalUtil.spreadOf();
            v270 = NewGlobalRef(v459);
            v459 = sub_46EF4360ED20(a1, 40000, v270);
        }
        v272 = new Object[2];
        v277 = Long.valueOf();
        v272[0] = v277;
        v278 = Long.valueOf();
        v272[1] = v278;
        v282 = InternalUtil.invokeSpread();
        v462.m256i_i64[3] = v282;
        if (v194 != 0) {
            v194.s(v462);
            return;
        }
        // goto LABEL_281;
    }

    // native EA: 0x46ef39cc0270  ((La/Y5;)V)
    // lift confidence: low
    public void U(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, CallStaticObjectMethodA, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, CallObjectMethodA, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement
        return 1;
    }

    // native EA: 0x46ef39cd4bc0  ((La/Yr;)V)
    // lift confidence: high
    public void y(Yr arg0) {
        if (self != 0) {
            self.m(0);
        }
    }

    // native EA: 0x46ef39cd4ca0  ((La/Yo;)V)
    // lift confidence: low
    public void E(Yo arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v30;
            long v31;
            long v35;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v54;
            long v60;
            long v61;
            long v65;
            long v67;
            long v69;
            long v70;
            long v77;
            long v79;
            long v83;
            long v88;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v109;
            long v110;
            long v114;
            long v116;
            long v118;
            long v125;
            long v133;
            long v139;
            long v142;
            long v144;
            long v150;
            long v152;
            long v158;
            long v159;
            long v163;
            long v166;
            long v168;
            long v175;
            long v180;
            long v185;
            long v188;
            long v190;
            long v196;
            long v198;
            long v200;
            long v202;
            long v209;
            long v214;
            long v220;
            long v223;
            long v225;
            long v231;
            long v233;
            long v234;
            long v240;
            long v241;
            long v243;
            long v245;
            long v249;
            long v250;
            long v252;
            long v255;
            byte v257;
            long v259;
            long v262;
            long v263;
            long v269;
            long v270;
            long v274;
            long v276;
            long v277;
            long v279;
            long v281;
            long v288;
            long v293;
            long v296;
            long v304;
            long v306;
            long v312;
            long v314;
            long v315;
            long v321;
            long v323;
            long v329;
            long v331;
            long v332;
            long v337;
            long v341;
            long v343;
            long v349;
            long v350;
            long v354;
            long v357;
            long v361;
            long v363;
            long v369;
            long v370;
            long v375;
            long v377;
            long v380;
            long v381;
            long v384;
            long v389;
            long v390;
            long v394;
            long v396;
            long v398;
            long v405;
            long v410;
            long v419;
            long v421;
            long v427;
            long v430;
            long v438;
            long v439;
            long v445;
            long v446;
            long v450;
            long v452;
            long v453;
            byte v455;
            long v457;
            long v459;
            long v461;
            long v468;
            long v476;
            long v482;
            long v485;
            long v487;
            long v493;
            long v495;
            long v501;
            long v505;
            long v508;
            long v512;
            long v514;
            long v519;
            long v520;
            long v521;
            long v525;
            long v527;
            long v530;
            long v531;
            long v533;
            long v535;
            long v537;
            long v544;
            long v549;
            long v554;
            long v557;
            long v559;
            long v565;
            long v567;
            long v570;
            long v575;
            long v576;
            long v580;
            long v582;
            long v584;
            long v591;
            long v596;
            long v605;
            long v607;
            long v613;
            long v614;
            long v617;
            long v618;
            long v624;
            long v625;
            long v627;
            long v633;
            long v634;
            long v638;
            long v640;
            long v642;
            long v643;
            long v650;
            long v652;
            long v656;
            long v661;
            long v663;
            long v666;
            long v668;
            long v674;
            long v676;
            long v682;
            long v683;
            long v684;
            long v689;
            long v694;
            long v705;
            int v708;
            long v710;
            long v712;
            long v714;
            long v716;
            long v718;
            long v720;
            long v728;
            long v734;
            long v736;
            long v740;
            long v746;
            long v748;
            long v750;
            long v754;
            long v759;
            long v760;
            long v764;
            long v766;
            long v768;
            long v775;
            long v780;
            long v789;
            long v791;
            long v797;
            long v802;
            long v804;
            long v809;
            long v812;
            long v814;
            long v817;
            long v819;
            long v820;
            long v826;
            long v828;
            long v829;
            long v830;
            long v833;
            long v835;
            long v836;
            long v837;
            long v838;

        v9 = hd.a ^ 0x7F5874759E3B;
        if (((int)(NativeSupport.raw(39988, v828))) == 0) {
            v200 = Object.lookup();
            return;
            v202 = new Class[3];
            v202[0] = MethodHandles.Lookup.class;
            v202[1] = String.class;
            v202[2] = MethodType.class;
            v209 = MethodType.methodType();
            v833 = v200.findStatic();
            return;
            v214 = new Class[2];
            v220 = GetStaticObjectField(Long.class);
            v214[0] = v220;
            v214[1] = Long.TYPE;
            v223 = MethodType.methodType();
            v225 = new Object[3];
            v225[0] = v200;
            v225[1] = "\u00e6";
            v225[2] = v223;
            v828 = InternalUtil.invokeMethodHandle();
            v828 = InternalUtil.spreadOf();
            v231 = NewGlobalRef(v828);
            v828 = sub_46EF4360ED20(a1, 39988, v231);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            if (self == 0) {
                // label LABEL_216:
            }
            // label LABEL_17:
            v829 = self.v;
            return;
            if (((int)(NativeSupport.raw(40003, v828))) == 0) {
                v279 = Object.lookup();
                return;
                v281 = new Class[3];
                v281[0] = MethodHandles.Lookup.class;
                v281[1] = String.class;
                v281[2] = MethodType.class;
                v288 = MethodType.methodType();
                return;
                v279.findStatic();
                return;
                v293 = new Class[3];
                v296 = env;
                NativeSupport.raw(a1, v293, 0, Object.class);
                v293[1] = Long.TYPE;
                v293[2] = Long.TYPE;
                v304 = MethodType.methodType();
                v306 = new Object[3];
                v306[0] = v279;
                v306[1] = "\u00ce";
                v306[2] = v304;
                v828 = InternalUtil.invokeMethodHandle();
                v828 = InternalUtil.spreadOf();
                v312 = NewGlobalRef(v828);
                v828 = sub_46EF4360ED20(a1, 40003, v312);
            }
            v25 = new Object[3];
            v25[0] = arg0;
            v30 = Long.valueOf();
            v25[1] = v30;
            v31 = Long.valueOf();
            v25[2] = v31;
            v35 = InternalUtil.invokeSpread();
            if (v21 != 0) {
                // label LABEL_32:
                if ((v35 instanceof H_) == 0) {
                    // goto LABEL_386;
                }
                if (((int)(NativeSupport.raw(40017, v828))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_409;
                    }
                    if (lookup == 0) {
                        // goto LABEL_409;
                    }
                    v452 = Object.lookup();
                    // goto LABEL_409;
                    v69 = env;
                    if (Class.class == 0) {
                        // goto LABEL_508;
                    }
                    v461 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v69 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v461, 0, MethodHandles.Lookup.class);
                    v69 = env;
                    if (String.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v461, 1, String.class);
                    v69 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v461, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_409;
                    }
                    v468 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    // goto LABEL_409;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_409;
                    }
                    v79 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_509;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v452.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_409;
                    }
                    v88 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_511;
                    }
                    v833 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v69 = env;
                    if (Class.class == 0) {
                        // goto LABEL_508;
                    }
                    v476 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v69 = env;
                    if (Object.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v476, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_409;
                    }
                    v88 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_511;
                    }
                    v482 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v476[1] = v482;
                    v476[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_409;
                    }
                    v485 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    v69 = env;
                    if (Object.class == 0) {
                        // goto LABEL_508;
                    }
                    v487 = NativeSupport.raw(a1, 3, Object.class, 0, v476, v468);
                    v487[0] = v452;
                    v487[1] = "\u00ce";
                    v487[2] = v485;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_409;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_409;
                    }
                    v828 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_409;
                    }
                    v828 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    v493 = NewGlobalRef(v828);
                    v828 = sub_46EF4360ED20(a1, 40017, v493);
                }
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_693;
                }
                v40 = NativeSupport.raw(a1, 3, Object.class, 0, v25);
                v40[0] = v35;
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_691;
                }
                v46 = Long.valueOf();
                v40[1] = v46;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v47 = Long.valueOf();
                v40[2] = v47;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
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
                v51 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (Integer.class == 0) {
                    // goto LABEL_691;
                }
                if (self.intValue == 0) {
                    // goto LABEL_691;
                }
                v829 = v51.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (((int)(NativeSupport.raw(40020, v828))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_409;
                    }
                    if (lookup == 0) {
                        // goto LABEL_409;
                    }
                    v535 = Object.lookup();
                    // goto LABEL_409;
                    v69 = env;
                    if (Class.class == 0) {
                        // goto LABEL_508;
                    }
                    v537 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v69 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v537, 0, MethodHandles.Lookup.class);
                    v69 = env;
                    if (String.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v537, 1, String.class);
                    v69 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v537, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_409;
                    }
                    v544 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    // goto LABEL_409;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_409;
                    }
                    v79 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_509;
                    }
                    v814 = NativeSupport.raw(a1, aBxes);
                    v833 = v535.findStatic();
                    // goto LABEL_409;
                    v69 = env;
                    if (Class.class == 0) {
                        // goto LABEL_508;
                    }
                    v549 = NativeSupport.raw(a1, 2, Class.class, 0, v814, v544);
                    if (Long.class == 0) {
                        // goto LABEL_409;
                    }
                    v88 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_511;
                    }
                    v554 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v549[0] = v554;
                    v549[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_409;
                    }
                    v557 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    v69 = env;
                    if (Object.class == 0) {
                        // goto LABEL_508;
                    }
                    v559 = NativeSupport.raw(a1, 3, Object.class, 0, v549);
                    v559[0] = v535;
                    v559[1] = "I";
                    v559[2] = v557;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_409;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_409;
                    }
                    v828 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_409;
                    }
                    v828 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    v565 = NewGlobalRef(v828);
                    v828 = sub_46EF4360ED20(a1, 40020, v565);
                }
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_693;
                }
                v54 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_691;
                }
                v60 = Long.valueOf();
                v54[0] = v60;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v61 = Long.valueOf();
                v54[1] = v61;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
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
                v65 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (((int)(NativeSupport.raw(40026, v828))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_409;
                    }
                    if (lookup == 0) {
                        // goto LABEL_409;
                    }
                    v67 = Object.lookup();
                    // goto LABEL_409;
                    v69 = env;
                    if (Class.class == 0) {
                        // goto LABEL_508;
                    }
                    v70 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v69 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
                    v69 = env;
                    if (String.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v70, 1, String.class);
                    v69 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v70, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_409;
                    }
                    v77 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    // goto LABEL_409;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_409;
                    }
                    v79 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_509;
                    }
                    v802 = NativeSupport.raw(a1, aBxes);
                    v833 = v67.findStatic();
                    // goto LABEL_409;
                    v69 = env;
                    if (Class.class == 0) {
                        // goto LABEL_508;
                    }
                    v83 = NativeSupport.raw(a1, 3, Class.class, 0, v802, v77);
                    v69 = env;
                    if (Object.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v83, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_409;
                    }
                    v88 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_511;
                    }
                    v90 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v83[1] = v90;
                    v83[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_409;
                    }
                    v93 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    v69 = env;
                    if (Object.class == 0) {
                        // goto LABEL_508;
                    }
                    v95 = NativeSupport.raw(a1, 3, Object.class, 0, v83);
                    v95[0] = v67;
                    v95[1] = "\u00ce";
                    v95[2] = v93;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_409;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_409;
                    }
                    v828 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_409;
                    }
                    v828 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    v101 = NewGlobalRef(v828);
                    v828 = sub_46EF4360ED20(a1, 40026, v101);
                }
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_693;
                }
                v103 = NativeSupport.raw(a1, 3, Object.class, 0, v54);
                v103[0] = v65;
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_691;
                }
                v109 = Long.valueOf();
                v103[1] = v109;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v110 = Long.valueOf();
                v103[2] = v110;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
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
                v114 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (((int)(NativeSupport.raw(40027, v828))) != 0) {
                    // goto LABEL_130;
                }
                if (Object.class == 0) {
                    // goto LABEL_409;
                }
                if (lookup == 0) {
                    // goto LABEL_409;
                }
                v116 = Object.lookup();
                // goto LABEL_409;
                v69 = env;
                if (Class.class == 0) {
                    // goto LABEL_508;
                }
                v118 = NativeSupport.raw(a1, 3, Class.class, 0);
                v69 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_508;
                }
                NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
                v69 = env;
                if (String.class == 0) {
                    // goto LABEL_508;
                }
                NativeSupport.raw(a1, v118, 1, String.class);
                v69 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_508;
                }
                NativeSupport.raw(a1, v118, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_409;
                }
                v125 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                // goto LABEL_409;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_409;
                }
                v79 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_509;
                }
                NativeSupport.raw(a1, aBxes);
                v833 = v116.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (Integer.class == 0) {
                    // goto LABEL_409;
                }
                v88 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v69 = env;
                if (Class.class == 0) {
                    // goto LABEL_508;
                }
                v133 = NativeSupport.raw(a1, 3, Class.class, 0);
                v69 = env;
                if (Object.class == 0) {
                    // goto LABEL_508;
                }
                NativeSupport.raw(a1, v133, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_409;
                }
                v88 = env;
                v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v133[1] = v139;
                v133[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_409;
                }
                v142 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v69 = env;
                if (Object.class == 0) {
                    // goto LABEL_508;
                }
                v144 = NativeSupport.raw(a1, 3, Object.class, 0, v133, v125);
                v144[0] = v116;
                v144[1] = "\u00ce";
                v144[2] = v142;
                if (InternalUtil.class == 0) {
                    // goto LABEL_409;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_409;
                }
                v828 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_409;
                }
                v828 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v150 = NewGlobalRef(v828);
                v828 = sub_46EF4360ED20(a1, 40027, v150);
                // label LABEL_130:
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_693;
                }
                v152 = NativeSupport.raw(a1, 3, Object.class, 0, v103);
                v152[0] = v114;
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_691;
                }
                v158 = Long.valueOf();
                v152[1] = v158;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v159 = Long.valueOf();
                v152[2] = v159;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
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
                v163 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (Integer.class == 0) {
                    // goto LABEL_691;
                }
                if (self.intValue == 0) {
                    // goto LABEL_691;
                }
                v830 = v163.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (((int)v829) != ((int)v830)) {
                    return;
                }
                if (((int)(NativeSupport.raw(40030, v828))) != 0) {
                    // goto LABEL_579;
                }
                if (Object.class == 0) {
                    // goto LABEL_625;
                }
                if (lookup == 0) {
                    // goto LABEL_409;
                }
                v166 = Object.lookup();
                // goto LABEL_409;
                v69 = env;
                if (Class.class == 0) {
                    // goto LABEL_508;
                }
                v168 = NativeSupport.raw(a1, 3, Class.class, 0);
                v69 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_508;
                }
                NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
                v69 = env;
                if (String.class == 0) {
                    // goto LABEL_508;
                }
                NativeSupport.raw(a1, v168, 1, String.class);
                v69 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_508;
                }
                NativeSupport.raw(a1, v168, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_409;
                }
                v175 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                // goto LABEL_409;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_409;
                }
                v79 = env;
                v804 = NativeSupport.raw(a1, aBxes);
                v833 = v166.findStatic();
                // goto LABEL_409;
                v69 = env;
                v180 = NativeSupport.raw(a1, 2, Class.class, 0, v804, v175);
                if (Long.class == 0) {
                    // goto LABEL_409;
                }
                v88 = env;
                v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v180[0] = v185;
                v180[1] = Long.TYPE;
                v188 = MethodType.methodType();
                v69 = env;
                v190 = NativeSupport.raw(a1, 3, Object.class, 0, v180);
                v190[0] = v166;
                v190[1] = "\u00e6";
                v190[2] = v188;
                v196 = NativeSupport.exceptionOccurred();
                v198 = env;
                if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
                    // goto LABEL_532;
                }
                // goto LABEL_412;
                // goto LABEL_531;
                v625 = NewGlobalRef(v828);
                v828 = sub_46EF4360ED20(a1, 40030, v625);
                // label LABEL_579:
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_693;
                }
                v627 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.class == 0) {
                    // goto LABEL_691;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_691;
                }
                v633 = Long.valueOf();
                v627[0] = v633;
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                v634 = Long.valueOf();
                v627[1] = v634;
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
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
                v638 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                if (((int)(NativeSupport.raw(40033, v828))) != 0) {
                    // goto LABEL_619;
                }
                if (Object.class == 0) {
                    // goto LABEL_625;
                }
                if (lookup == 0) {
                    // goto LABEL_625;
                }
                v640 = Object.lookup();
                // goto LABEL_625;
                v642 = env;
                if (Class.class == 0) {
                    // goto LABEL_628;
                }
                v643 = NativeSupport.raw(a1, 3, Class.class, 0);
                v642 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_628;
                }
                NativeSupport.raw(a1, v643, 0, MethodHandles.Lookup.class);
                v642 = env;
                if (String.class == 0) {
                    // goto LABEL_628;
                }
                NativeSupport.raw(a1, v643, 1, String.class);
                v642 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_628;
                }
                NativeSupport.raw(a1, v643, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_625;
                }
                v650 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                // goto LABEL_625;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_625;
                }
                v652 = env;
                if (self.findStatic == 0) {
                    v684 = NativeSupport.raw(a1);
                    // goto LABEL_629;
                }
                v817 = NativeSupport.raw(a1, aBxes);
                v833 = v640.findStatic();
                // goto LABEL_625;
                v642 = env;
                if (Class.class == 0) {
                    // goto LABEL_628;
                }
                v656 = NativeSupport.raw(a1, 3, Class.class, 0, v817, v650);
                v642 = env;
                if (Object.class == 0) {
                    // goto LABEL_628;
                }
                NativeSupport.raw(a1, v656, 0, Object.class);
                v661 = env;
                if (Long.TYPE == 0) {
                    v684 = NativeSupport.raw(a1);
                    // goto LABEL_629;
                }
                v663 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v656[1] = v663;
                v656[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_625;
                }
                v666 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                v642 = env;
                v668 = NativeSupport.raw(a1, 3, Object.class, 0, v656);
                v668[0] = v640;
                v668[1] = "\u00ce";
                v668[2] = v666;
                if (InternalUtil.class == 0) {
                    // goto LABEL_625;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_625;
                }
                v828 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_625;
                }
                v828 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                v674 = NewGlobalRef(v828);
                v828 = sub_46EF4360ED20(a1, 40033, v674);
                // label LABEL_619:
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_693;
                }
                v676 = NativeSupport.raw(a1, 3, Object.class, 0, v627);
                v676[0] = v638;
                v682 = Long.valueOf();
                v676[1] = v682;
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                v683 = Long.valueOf();
                v676[2] = v683;
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                v689 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(40036, v828))) != 0) {
                    // goto LABEL_682;
                }
                v838 = Object.lookup();
                v694 = env;
                if (Void.TYPE == 0) {
                    // goto LABEL_655;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_693;
                }
                NativeSupport.raw(a1, 0, Class.class, 0);
                v836 = MethodType.methodType();
                v705 = env;
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // label LABEL_692:
                    v714 = NativeSupport.raw(a1);
                    // goto LABEL_694;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_693;
                }
                v708 = ((long)(NativeSupport.raw(a1, 0, Class.class, 0))) >> 32;
                v819 = (int)(v708 >>> 32);
                v710 = MethodType.methodType();
                v712 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_738;
                }
                v826 = NativeSupport.raw(a1, "lambda$onPacket$0");
                v819 = 5;
                v837 = MethodHandleNatives.linkMethodHandleConstant();
                v694 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_655:
                    v714 = NativeSupport.raw(a1);
                    // goto LABEL_694;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_693;
                }
                v716 = NativeSupport.raw(a1, 0, Class.class, 0, v819, hd.class, v826, v710);
                v718 = MethodType.methodType();
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_693;
                }
                v720 = NativeSupport.raw(a1, 6, Class.class, 0, v716);
                v39 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_693;
                }
                NativeSupport.raw(a1, v720, 0, MethodHandles.Lookup.class);
                v39 = env;
                if (String.class == 0) {
                    // goto LABEL_693;
                }
                NativeSupport.raw(a1, v720, 1, String.class);
                v39 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_693;
                }
                NativeSupport.raw(a1, v720, 2, MethodType.class);
                v720[3] = MethodType.class;
                v39 = env;
                if (MethodHandle.class == 0) {
                    // goto LABEL_693;
                }
                NativeSupport.raw(a1, v720, 4, MethodHandle.class);
                v39 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_693;
                }
                NativeSupport.raw(a1, v720, 5, MethodType.class);
                v728 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_741;
                }
                // goto LABEL_741;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_741;
                }
                v712 = env;
                v820 = NativeSupport.raw(a1, "metafactory");
                v838.findStatic();
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_693;
                }
                v734 = NativeSupport.raw(a1, 1, Class.class, 0, v820, v728);
                v734[0] = hd.class;
                v736 = MethodType.methodType();
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_693;
                }
                v740 = NativeSupport.raw(a1, 6, Object.class, 0, v734);
                v740[0] = v838;
                v740[1] = "run";
                v740[2] = v736;
                v740[3] = v836;
                v740[4] = v837;
                v740[5] = v718;
                v828 = InternalUtil.invokeMethodHandle();
                v828 = InternalUtil.spreadOf();
                v746 = NewGlobalRef(v828);
                v828 = sub_46EF4360ED20(a1, 40036, v746);
                // label LABEL_682:
                v39 = env;
                v748 = NativeSupport.raw(a1, 1, Object.class, 0, v676);
                v748[0] = self;
                v750 = InternalUtil.invokeSpread();
                if (v689 != 0) {
                    v689.execute(v750);
                    return;
                } else {
                    v694 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_655;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_741;
                // label LABEL_693:
                v714 = NativeSupport.raw(a1);
                // goto LABEL_694;
                // label LABEL_741:
                v714 = NativeSupport.exceptionOccurred();
                // label LABEL_694:
                v459 = env;
                if ((NativeSupport.raw(a1, v714, Pl.class)) != 0) {
                    // label LABEL_696:
                    // label LABEL_697:
                    if (((int)(NativeSupport.raw(40038, v828))) == 0) {
                        v766 = Object.lookup();
                        return;
                        v768 = new Class[3];
                        v768[0] = MethodHandles.Lookup.class;
                        v768[1] = String.class;
                        v768[2] = MethodType.class;
                        v775 = MethodType.methodType();
                        return;
                        v766.findStatic();
                        return;
                        v780 = new Class[3];
                        v780[0] = Object.class;
                        v780[1] = Long.TYPE;
                        v780[2] = Long.TYPE;
                        v789 = MethodType.methodType();
                        v791 = new Object[3];
                        v791[0] = v766;
                        v791[1] = "\u00e6";
                        v791[2] = v789;
                        v828 = InternalUtil.invokeMethodHandle();
                        v828 = InternalUtil.spreadOf();
                        v797 = NewGlobalRef(v828);
                        v828 = sub_46EF4360ED20(a1, 40038, v797);
                    }
                    v754 = new Object[3];
                    v754[0] = v714;
                    v759 = Long.valueOf();
                    v754[1] = v759;
                    v760 = Long.valueOf();
                    v754[2] = v760;
                    v764 = InternalUtil.invokeSpread();
                    if (v764 == 0) {
                        // label LABEL_386:
                        // goto LABEL_387;
                    }
                    // goto LABEL_347;
                }
                // label LABEL_307:
                v350 = env;
                // label LABEL_308:
                NativeSupport.raw(a1, v714);
                return;
                // label LABEL_737:
                NativeSupport.raw(a1);
                // goto LABEL_307;
                // label LABEL_738:
                v714 = NativeSupport.raw(a1);
                // goto LABEL_694;
                // label LABEL_691:
                v705 = env;
                // goto LABEL_692;
                // label LABEL_628:
                v684 = NativeSupport.raw(a1);
                // label LABEL_629:
                v198 = env;
                if ((NativeSupport.raw(a1, v684, Pl.class)) == 0) {
                    // goto LABEL_532;
                }
                // goto LABEL_696;
                // label LABEL_531:
                NativeSupport.raw(a1);
                // goto LABEL_532;
                // label LABEL_625:
                v684 = NativeSupport.exceptionOccurred();
                // goto LABEL_629;
                // goto LABEL_508;
                // label LABEL_409:
                v453 = NativeSupport.exceptionOccurred();
                // goto LABEL_410;
                // goto LABEL_511;
                // label LABEL_508:
                v453 = NativeSupport.raw(a1);
                // goto LABEL_410;
                // label LABEL_509:
                v453 = NativeSupport.raw(a1);
                // goto LABEL_410;
                // label LABEL_511:
                v453 = NativeSupport.raw(a1);
                // label LABEL_410:
                v198 = env;
                if ((NativeSupport.raw(a1, v453, Pl.class)) == 0) {
                    // goto LABEL_532;
                }
                // label LABEL_412:
                // goto LABEL_697;
                // goto LABEL_531;
            }
            if ((v453 == 0) || ((v453 instanceof H_) == 0)) {
                return;
            }
            // goto LABEL_32;
            v196 = NativeSupport.exceptionOccurred();
            v255 = env;
            if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
                v455 = v196 instanceof Pl;
                // goto LABEL_517;
            }
            if (((int)(NativeSupport.raw(40004, v828))) != 0) {
                // label LABEL_391:
                v438 = env;
                v439 = NativeSupport.raw(a1, 3, Object.class, 0, v25);
                v439[0] = v196;
                v445 = Long.valueOf();
                v439[1] = v445;
                v446 = Long.valueOf();
                v439[2] = v446;
                v450 = InternalUtil.invokeSpread();
                if (v450 != 0) {
                    Throw();
                } else {
                    v567 = env;
                    if (NullPointerException.class == 0) {
                        v533 = NativeSupport.raw(a1);
                        // goto LABEL_515;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_514;
                // goto LABEL_480;
            }
            if (Object.class == 0) {
                // goto LABEL_514;
            }
            if (lookup == 0) {
                // goto LABEL_514;
            }
            v457 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            // goto LABEL_514;
            v438 = env;
            if (Class.class == 0) {
                // goto LABEL_480;
            }
            v505 = NativeSupport.raw(a1, 3, Class.class, 0);
            v438 = env;
            // label LABEL_480:
            v533 = NativeSupport.raw(a1);
            // label LABEL_515:
            v198 = env;
            if (Pl.class == 0) {
                // goto LABEL_531;
            }
            v455 = NativeSupport.raw(a1, v533, Pl.class);
            // label LABEL_517:
            if (v455 != 0) {
                // label LABEL_518:
                // label LABEL_519:
                if (((int)(NativeSupport.raw(40010, v828))) == 0) {
                    v582 = Object.lookup();
                    return;
                    v584 = new Class[3];
                    v584[0] = MethodHandles.Lookup.class;
                    v584[1] = String.class;
                    v584[2] = MethodType.class;
                    v591 = MethodType.methodType();
                    return;
                    v582.findStatic();
                    return;
                    v596 = new Class[3];
                    v596[0] = Object.class;
                    v596[1] = Long.TYPE;
                    v596[2] = Long.TYPE;
                    v605 = MethodType.methodType();
                    v607 = new Object[3];
                    v607[0] = v582;
                    v607[1] = "\u00e6";
                    v607[2] = v605;
                    v828 = InternalUtil.invokeMethodHandle();
                    v828 = InternalUtil.spreadOf();
                    v613 = NewGlobalRef(v828);
                    v828 = sub_46EF4360ED20(a1, 40010, v613);
                }
                v570 = new Object[3];
                v570[0] = v533;
                v575 = Long.valueOf();
                v570[1] = v575;
                v576 = Long.valueOf();
                v570[2] = v576;
                v580 = InternalUtil.invokeSpread();
                if (v580 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_533;
            }
            // label LABEL_532:
            Throw(v533);
            return;
            NativeSupport.raw(a1, v505, 2, v508);
            if (methodType == 0) {
                // goto LABEL_514;
            }
            v512 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            // label LABEL_514:
            v533 = NativeSupport.exceptionOccurred();
            // goto LABEL_515;
            v514 = env;
            if (self.findStatic == 0) {
                v533 = NativeSupport.raw(a1);
                // goto LABEL_515;
            }
            v812 = NativeSupport.raw(a1, aBxes);
            v457.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_418:
                v196 = NativeSupport.exceptionOccurred();
                v459 = env;
                if (Pl.class == 0) {
                    // goto LABEL_737;
                }
                if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
                    // goto LABEL_307;
                }
                // goto LABEL_518;
            }
            v519 = env;
            v614 = NativeSupport.raw(a1);
            // goto LABEL_567;
            NativeSupport.raw(a1, v520, 0, v521);
            v525 = env;
            if (Long.TYPE == 0) {
                v614 = NativeSupport.raw(a1);
                // label LABEL_567:
                if ((v614 instanceof Pl) != 0) {
                    // label LABEL_568:
                    // goto LABEL_519;
                }
                // label LABEL_569:
                Throw(v614);
                return;
            }
            v527 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v520[1] = v527;
            v520[2] = Long.TYPE;
            v530 = Object.methodType();
            v617 = env;
            if (Object.class == 0) {
                v531 = NativeSupport.raw(a1);
                // label LABEL_477:
                if ((v531 instanceof Pl) == 0) {
                    v350 = env;
                    // goto LABEL_308;
                }
                // goto LABEL_568;
            }
            v618 = NativeSupport.raw(a1, 3, Object.class, 0, v520);
            v618[0] = v457;
            v618[1] = "\u00e6";
            v618[2] = v530;
            v828 = InternalUtil.invokeMethodHandle();
            v828 = InternalUtil.spreadOf();
            v624 = NewGlobalRef(v828);
            v828 = sub_46EF4360ED20(a1, 40004, v624);
            // goto LABEL_391;
            v531 = NativeSupport.exceptionOccurred();
            // goto LABEL_477;
            v614 = NativeSupport.exceptionOccurred();
            // goto LABEL_567;
            // goto LABEL_479;
            // label LABEL_404:
            NativeSupport.raw(a1);
            // label LABEL_405:
            // goto LABEL_532;
        }
        if (((int)(NativeSupport.raw(39989, v828))) != 0) {
            // goto LABEL_201;
        }
        if (Object.class == 0) {
            // goto LABEL_222;
        }
        if (lookup == 0) {
            // goto LABEL_222;
        }
        v249 = Object.lookup();
        // goto LABEL_222;
        v314 = env;
        if (Class.class == 0) {
            // goto LABEL_311;
        }
        v315 = NativeSupport.raw(a1, 3, Class.class, 0);
        v314 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_311;
        }
        NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
        v314 = env;
        if (String.class == 0) {
            // goto LABEL_311;
        }
        NativeSupport.raw(a1, v315, 1, String.class);
        v314 = env;
        if (MethodType.class == 0) {
            // goto LABEL_311;
        }
        NativeSupport.raw(a1, v315, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_222;
        }
        v321 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        // goto LABEL_222;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_222;
        }
        v323 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v249.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            if (Boolean.class == 0) {
                // goto LABEL_222;
            }
            v329 = env;
            v835 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v314 = env;
            // label LABEL_311:
            v250 = NativeSupport.raw(a1);
            // goto LABEL_223;
            NativeSupport.raw(a1, v331, 0, v332);
            if (Long.class == 0) {
                // goto LABEL_222;
            }
            v329 = env;
            v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v331[1] = v337;
            v331[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_222;
            }
            v341 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v314 = env;
            v343 = NativeSupport.raw(a1, 3, Object.class, 0, v331, v321);
            v343[0] = v249;
            v343[1] = "\u00ce";
            v343[2] = v341;
            if (InternalUtil.class == 0) {
                // goto LABEL_222;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_222;
            }
            v828 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_222;
            }
            v828 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v349 = NewGlobalRef(v828);
            v828 = sub_46EF4360ED20(a1, 39989, v349);
            // label LABEL_201:
            v233 = env;
            if (Object.class == 0) {
                v196 = NativeSupport.raw(a1);
                v259 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_307;
                }
                if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
                    if ((v196 instanceof Pl) == 0) {
                        // goto LABEL_307;
                    }
                    // goto LABEL_335;
                }
                // goto LABEL_234;
            }
            v234 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
            v234[0] = v614;
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_227;
            }
            v240 = Long.valueOf();
            v234[1] = v240;
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v241 = Long.valueOf();
            v234[2] = v241;
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            // label LABEL_227:
            v196 = NativeSupport.exceptionOccurred();
            v255 = env;
            if (Pl.class == 0) {
                // goto LABEL_404;
            }
            if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
                v257 = v196 instanceof Pl;
                // goto LABEL_334;
            }
            // label LABEL_234:
            if (((int)(NativeSupport.raw(39999, v828))) != 0) {
                // goto LABEL_235;
            }
            // label LABEL_251:
            v277 = NativeSupport.exceptionOccurred();
            // label LABEL_332:
            v198 = env;
            if (Pl.class == 0) {
                // goto LABEL_531;
            }
            v257 = NativeSupport.raw(a1, v277, Pl.class);
            // label LABEL_334:
            if (v257 == 0) {
                // goto LABEL_532;
            }
            // goto LABEL_335;
            v262 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v354 = NativeSupport.raw(a1, 3, Class.class, 0);
            v262 = env;
            // label LABEL_331:
            v277 = NativeSupport.raw(a1);
            // goto LABEL_332;
            NativeSupport.raw(a1, v354, 2, v357);
            if (methodType == 0) {
                // goto LABEL_251;
            }
            v361 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            // goto LABEL_251;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_251;
            }
            v363 = env;
            if (self.findStatic == 0) {
                v277 = NativeSupport.raw(a1);
                // goto LABEL_332;
            }
            v809 = NativeSupport.raw(a1, aBxes);
            v276.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            if (Pl.class == 0) {
                // label LABEL_479:
                v196 = NativeSupport.exceptionOccurred();
                // goto LABEL_405;
            }
            v369 = env;
            v370 = NativeSupport.raw(a1, 3, Class.class, 0, v809, v361);
            v369 = env;
            NativeSupport.raw(a1, v370, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_330;
            }
            v375 = env;
            if (Long.TYPE == 0) {
                v381 = NativeSupport.raw(a1);
                // goto LABEL_456;
            }
            v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v370[1] = v377;
            v370[2] = Long.TYPE;
            // label LABEL_330:
            // label LABEL_456:
            if ((v381 instanceof Pl) == 0) {
                // goto LABEL_569;
            }
            // label LABEL_336:
            if (((int)(NativeSupport.raw(40002, v828))) == 0) {
                v396 = Object.lookup();
                return;
                v398 = new Class[3];
                v398[0] = MethodHandles.Lookup.class;
                v398[1] = String.class;
                v398[2] = MethodType.class;
                v405 = MethodType.methodType();
                return;
                v396.findStatic();
                return;
                v410 = new Class[3];
                v410[0] = Object.class;
                v410[1] = Long.TYPE;
                v410[2] = Long.TYPE;
                v419 = MethodType.methodType();
                v421 = new Object[3];
                v421[0] = v396;
                v421[1] = "\u00e6";
                v421[2] = v419;
                v828 = InternalUtil.invokeMethodHandle();
                v828 = InternalUtil.spreadOf();
                v427 = NewGlobalRef(v828);
                v828 = sub_46EF4360ED20(a1, 40002, v427);
            }
            v384 = new Object[3];
            v384[0] = v381;
            v389 = Long.valueOf();
            v384[1] = v389;
            v390 = Long.valueOf();
            v384[2] = v390;
            v394 = InternalUtil.invokeSpread();
            if (v394 != 0) {
                // label LABEL_347:
                v350 = env;
                // goto LABEL_308;
            }
            // label LABEL_533:
            // label LABEL_387:
            return;
            v369 = env;
            v495 = NativeSupport.raw(a1, 3, Object.class, 0, v370);
            v495[0] = v276;
            v495[1] = "\u00e6";
            v495[2] = v380;
            v828 = InternalUtil.invokeMethodHandle();
            v828 = InternalUtil.spreadOf();
            v501 = NewGlobalRef(v828);
            v828 = sub_46EF4360ED20(a1, 39999, v501);
            // label LABEL_235:
            v262 = env;
            v263 = NativeSupport.raw(a1, 3, Object.class, 0);
            v263[0] = v394;
            v269 = Long.valueOf();
            v263[1] = v269;
            v270 = Long.valueOf();
            v263[2] = v270;
            v274 = InternalUtil.invokeSpread();
            if (v274 != 0) {
                Throw();
            } else {
                v430 = env;
                if (NullPointerException.class == 0) {
                    v277 = NativeSupport.raw(a1);
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_251;
            // goto LABEL_331;
            // goto LABEL_330;
            v381 = NativeSupport.raw(a1);
            // goto LABEL_456;
            v245 = v243.method();
            v829 = (int)(v245.booleanValue());
            if (((int)v829) == 0) {
                return;
            }
            // goto LABEL_17;
            // goto LABEL_216;
            // goto LABEL_222;
            // goto LABEL_227;
            // label LABEL_222:
            v250 = NativeSupport.exceptionOccurred();
            // goto LABEL_223;
            // goto LABEL_311;
            v250 = NativeSupport.raw(a1);
        } else {
            v250 = NativeSupport.raw(a1);
        }
        // label LABEL_223:
        v252 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_532;
        }
        if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
            if ((v250 instanceof Pl) == 0) {
                // goto LABEL_532;
            }
            // label LABEL_335:
            // goto LABEL_336;
        }
        // goto LABEL_234;
    }

    // native EA: 0x46ef39cdde00  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean j(Object[] arg0) {
            byte v10;
            byte v15;
            byte v19;
            byte v23;
            long v29;
            long v34;
            long v35;
            long v42;
            long v45;
            long v50;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v74;
            long v76;

        if (arg0 == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_45;
        }
        v10 = arg0[1] instanceof Boolean;
        if (v10 == 0) {
            // goto LABEL_48;
        }
        if (arg0[1] == 0) {
            // goto LABEL_44;
        }
        arg0[1].booleanValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof Double;
        if (v15 == 0) {
            // goto LABEL_48;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        arg0[0].doubleValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v19 = arg0[2] instanceof Long;
        if (v19 == 0) {
            // goto LABEL_48;
        }
        if (arg0[2] == 0) {
            // goto LABEL_44;
        }
        arg0[2].longValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v23 = arg0[3] instanceof Integer;
        if (v23 == 0) {
            // label LABEL_48:
            // label LABEL_45:
            return false;
        }
        if (arg0[3] == 0) {
            // label LABEL_44:
            // goto LABEL_45;
        }
        arg0[3].intValue();
        if (((int)(NativeSupport.raw(40006, v74))) == 0) {
            v76 = Object.lookup();
            return false;
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v76 = v76.findStatic();
            return false;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v76;
            v65[1] = "\u00e6";
            v65[2] = v63;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(a1, 40006, v71);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef39cdebc0  (([Ljava/lang/Object;)La/M3;)
    // lift confidence: low
    private M3 y(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            byte v44;
            long v47;
            long v48;
            long v54;
            long v55;
            long v60;
            long v61;
            long v66;
            long v68;
            long v71;
            long v77;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v100;
            long v103;
            long v104;
            long v106;
            long v127;
            long v128;
            long v134;
            long v136;
            long v142;
            long v144;
            long v150;
            long v154;
            long v156;
            long v162;
            long v205;
            long v206;
            long v246;
            long v247;
            long v253;
            long v254;
            long v258;
            long v260;
            long v262;
            long v266;
            long v271;
            long v272;
            long v276;
            long v279;
            long v284;
            long v285;
            long v289;
            long v292;
            long v294;
            long v297;
            long v299;
            long v306;
            long v311;
            long v317;
            long v320;
            long v322;
            long v328;
            long v330;
            long v337;
            long v339;
            long v343;
            long v347;
            long v349;
            long v352;
            long v354;
            long v360;
            long v363;
            long v369;
            long v370;
            long v375;
            long v377;
            long v384;
            long v389;
            long v392;
            long v400;
            long v402;
            long v408;
            long v410;
            long v411;
            long v418;
            long v420;
            long v424;
            long v428;
            long v431;
            long v434;
            long v436;
            long v442;
            long v454;
            long v460;
            long v461;
            long v465;
            long v468;
            long v470;
            long v476;
            long v481;
            long v487;
            long v490;
            long v492;
            long v498;
            long v500;
            long v506;
            long v507;
            long v513;
            long v515;
            long v521;
            long v527;
            long v532;
            long v535;
            long v537;
            long v543;
            long v545;
            long v551;
            long v552;
            long v557;
            long v558;
            long v560;
            long v562;
            long v565;
            long v570;
            long v576;
            long v585;
            long v587;
            long v591;
            long v593;
            long v595;
            long v601;
            long v606;
            long v612;
            long v615;
            long v617;
            long v623;
            long v625;
            long v627;
            long v628;
            long v635;
            long v637;
            long v641;
            long v646;
            long v648;
            long v651;
            long v653;
            long v659;
            long v661;
            long v666;
            long v667;
            long v672;
            long v673;
            long v675;
            long v677;
            long v680;
            long v683;
            long v685;
            long v691;
            long v693;
            long v700;
            long v703;
            long v705;
            long v711;
            long v715;
            long v721;
            long v722;
            long v726;
            byte v728;
            long v778;
            long v780;
            long v781;
            long v788;
            long v790;
            long v794;
            long v799;
            long v801;
            long v804;
            long v806;
            long v812;
            long v815;
            long v821;
            long v822;
            long v827;
            long v830;
            long v832;
            long v835;
            long v839;
            long v845;
            long v850;
            long v853;
            long v855;
            long v861;
            long v863;
            long v869;
            long v870;
            long v871;
            long v875;
            long v878;
            long v880;
            byte v884;
            long v891;
            long v928;
            long v930;
            long v931;
            long v938;
            long v940;
            long v945;
            long v949;
            long v951;
            long v954;
            long v956;
            long v962;
            long v964;
            long v970;
            long v971;
            long v976;
            long v979;
            long v981;
            long v988;
            long v993;
            long v999;
            long v1002;
            long v1004;
            long v1010;
            long v1013;
            long v1019;
            long v1020;
            long v1024;
            long v1026;
            long v1046;
            long v1048;
            long v1049;
            long v1056;
            long v1058;
            long v1061;
            long v1066;
            long v1068;
            long v1071;
            long v1073;
            long v1079;
            long v1081;
            long v1082;
            long v1087;
            long v1088;
            long v1093;
            long v1094;
            long v1143;
            long v1145;
            long v1152;
            long v1155;
            long v1160;
            long v1164;
            long v1166;
            long v1169;
            long v1171;
            long v1177;
            long v1179;
            long v1185;
            long v1186;
            long v1191;
            long v1194;
            long v1196;
            long v1203;
            long v1211;
            long v1218;
            long v1221;
            long v1223;
            long v1229;
            long v1233;
            long v1239;
            long v1240;
            long v1244;
            byte v1246;
            long v1248;
            long v1250;
            long v1257;
            long v1262;
            long v1267;
            long v1270;
            long v1272;
            long v1278;
            long v1280;
            long v1286;
            long v1287;
            long v1292;
            long v1295;
            long v1297;
            long v1304;
            long v1308;
            long v1317;
            long v1319;
            long v1325;
            long v1327;
            long v1332;
            long v1333;
            long v1348;
            long v1351;
            long v1353;
            long v1355;
            long v1358;
            long v1359;
            long v1364;
            long v1366;
            long v1369;
            long v1371;
            long v1372;
            long v1375;
            long v1377;
            long v1383;
            long v1384;
            long v1385;
            long v1386;

        if (arg0 == 0) {
            // goto LABEL_166;
        }
        if (arg0.length <= 0) {
            // goto LABEL_167;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_167;
        }
        if (arg0[0] == 0) {
            // label LABEL_166:
            // label LABEL_167:
            // goto LABEL_168;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(40024, v1383))) == 0) {
            v66 = Object.lookup();
            return null;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v77 = MethodType.methodType();
            v1384 = v66.findStatic();
            return null;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "\u00e6";
            v91[2] = v89;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40024, v97);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ hd.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(40025, v1383))) != 0) {
            // goto LABEL_23;
        }
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        if (lookup == 0) {
            // goto LABEL_81;
        }
        v99 = Object.lookup();
        // goto LABEL_81;
        v127 = env;
        if (Class.class == 0) {
            // goto LABEL_131;
        }
        v128 = NativeSupport.raw(a1, 3, Class.class, 0);
        v127 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_131;
        }
        NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
        v127 = env;
        if (String.class == 0) {
            // goto LABEL_131;
        }
        NativeSupport.raw(a1, v128, 1, String.class);
        v127 = env;
        if (MethodType.class == 0) {
            // goto LABEL_131;
        }
        NativeSupport.raw(a1, v128, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_81;
        }
        v134 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        // goto LABEL_81;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_81;
        }
        v136 = env;
        if (self.findStatic == 0) {
            v100 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        NativeSupport.raw(a1, aBxes);
        v99.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (Boolean.class == 0) {
            // goto LABEL_81;
        }
        v142 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_218;
        }
        v1385 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v127 = env;
        if (Class.class == 0) {
            // goto LABEL_131;
        }
        v144 = NativeSupport.raw(a1, 3, Class.class, 0);
        v127 = env;
        if (Object.class == 0) {
            // goto LABEL_131;
        }
        NativeSupport.raw(a1, v144, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_81;
        }
        v142 = env;
        if (Long.TYPE == 0) {
            // label LABEL_218:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v150 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v150;
        v144[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_81;
        }
        v154 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v127 = env;
        if (Object.class == 0) {
            // label LABEL_131:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v156 = NativeSupport.raw(a1, 3, Object.class, 0, v144, v134);
        v156[0] = v99;
        v156[1] = "\u00ce";
        v156[2] = v154;
        if (InternalUtil.class == 0) {
            // goto LABEL_81;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_81;
        }
        v1383 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_81;
        }
        v1383 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v162 = NewGlobalRef(v1383);
        v1383 = sub_46EF4360ED20(a1, 40025, v162);
        // label LABEL_23:
        v30 = env;
        if (Object.class == 0) {
            v104 = NativeSupport.raw(a1);
            // goto LABEL_87;
        }
        v31 = NativeSupport.raw(a1, 3, Object.class, 0, v17);
        v31[0] = self;
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_85;
        }
        v37 = Long.valueOf();
        v31[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v38 = Long.valueOf();
        v31[2] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_85;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_85;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_85;
        }
        v42 = InternalUtil.invokeSpread();
        // label LABEL_85:
        v104 = NativeSupport.exceptionOccurred();
        // label LABEL_87:
        v106 = env;
        if (Pl.class == 0) {
            // goto LABEL_1171;
        }
        if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
            // goto LABEL_1172;
        }
        // goto LABEL_89;
        v44 = v42.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (v28 != 0) {
            // goto LABEL_37;
        }
        if (v44 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(40035, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            if (lookup == 0) {
                // goto LABEL_249;
            }
            v294 = Object.lookup();
            // goto LABEL_249;
            v410 = env;
            if (Class.class == 0) {
                // goto LABEL_532;
            }
            v411 = NativeSupport.raw(a1, 3, Class.class, 0);
            v410 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v411, 0, MethodHandles.Lookup.class);
            v410 = env;
            if (String.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v411, 1, String.class);
            v410 = env;
            if (MethodType.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v411, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_249;
            }
            v418 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            // goto LABEL_249;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_249;
            }
            v420 = env;
            if (self.findStatic == 0) {
                // goto LABEL_533;
            }
            v1351 = NativeSupport.raw(a1, aBxes);
            v1384 = v294.findStatic();
            // goto LABEL_249;
            v410 = env;
            if (Class.class == 0) {
                // goto LABEL_532;
            }
            v424 = NativeSupport.raw(a1, 2, Class.class, 0, v1351, v418);
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            v428 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_535;
            }
            v431 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v424[0] = v431;
            v424[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            v434 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v410 = env;
            if (Object.class == 0) {
                // goto LABEL_532;
            }
            v436 = NativeSupport.raw(a1, 3, Object.class, 0, v424);
            v436[0] = v294;
            v436[1] = "I";
            v436[2] = v434;
            if (InternalUtil.class == 0) {
                // goto LABEL_249;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_249;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_249;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v442 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40035, v442);
        }
        v246 = env;
        if (Object.class == 0) {
            // goto LABEL_622;
        }
        v247 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_621;
        }
        v253 = Long.valueOf();
        v247[0] = v253;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        v254 = Long.valueOf();
        v247[1] = v254;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_621;
        }
        v258 = InternalUtil.invokeSpread();
        v260 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_215:
            v262 = NativeSupport.raw(a1);
            // label LABEL_250:
            v103 = env;
            if (Pl.class == 0) {
                // goto LABEL_1009;
            }
            if ((NativeSupport.raw(a1, v262, Pl.class)) == 0) {
                // goto LABEL_1010;
            }
            // goto LABEL_625;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_249;
        }
        if (((int)(NativeSupport.raw(40039, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            if (lookup == 0) {
                // goto LABEL_249;
            }
            v593 = Object.lookup();
            // goto LABEL_249;
            v410 = env;
            if (Class.class == 0) {
                // goto LABEL_532;
            }
            v595 = NativeSupport.raw(a1, 3, Class.class, 0);
            v410 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v595, 0, MethodHandles.Lookup.class);
            v410 = env;
            if (String.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v595, 1, String.class);
            v410 = env;
            if (MethodType.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v595, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_249;
            }
            v601 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            // goto LABEL_249;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_249;
            }
            v420 = env;
            if (self.findStatic == 0) {
                // goto LABEL_533;
            }
            v1358 = NativeSupport.raw(a1, aBxes);
            v1384 = v593.findStatic();
            // goto LABEL_249;
            v410 = env;
            if (Class.class == 0) {
                // goto LABEL_532;
            }
            v606 = NativeSupport.raw(a1, 3, Class.class, 0, v1358, v601);
            v410 = env;
            if (Object.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v606, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            v428 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_535;
            }
            v612 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v606[1] = v612;
            v606[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            v615 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v410 = env;
            if (Object.class == 0) {
                // goto LABEL_532;
            }
            v617 = NativeSupport.raw(a1, 3, Object.class, 0, v606);
            v617[0] = v593;
            v617[1] = "\u00ce";
            v617[2] = v615;
            if (InternalUtil.class == 0) {
                // goto LABEL_249;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_249;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_249;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v623 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40039, v623);
        }
        v246 = env;
        if (Object.class == 0) {
            // goto LABEL_622;
        }
        v454 = NativeSupport.raw(a1, 3, Object.class, 0, v247);
        v454[0] = v258;
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_621;
        }
        v460 = Long.valueOf();
        v454[1] = v460;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        v461 = Long.valueOf();
        v454[2] = v461;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_621;
        }
        v465 = InternalUtil.invokeSpread();
        v260 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_249;
        }
        if (v23 < 0) {
            // goto LABEL_537;
        }
        if (((int)(NativeSupport.raw(40042, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            if (lookup == 0) {
                // goto LABEL_249;
            }
            v468 = Object.lookup();
            // goto LABEL_249;
            v410 = env;
            if (Class.class == 0) {
                // goto LABEL_532;
            }
            v470 = NativeSupport.raw(a1, 3, Class.class, 0);
            v410 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v470, 0, MethodHandles.Lookup.class);
            v410 = env;
            if (String.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v470, 1, String.class);
            v410 = env;
            if (MethodType.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v470, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_249;
            }
            v476 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            // goto LABEL_249;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_249;
            }
            v420 = env;
            if (self.findStatic == 0) {
                // goto LABEL_533;
            }
            v1353 = NativeSupport.raw(a1, aBxes);
            v1385 = v468.findStatic();
            // goto LABEL_249;
            v410 = env;
            if (Class.class == 0) {
                // goto LABEL_532;
            }
            v481 = NativeSupport.raw(a1, 3, Class.class, 0, v1353, v476);
            v410 = env;
            if (Object.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v481, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            v428 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_535;
            }
            v487 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v481[1] = v487;
            v481[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            v490 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v410 = env;
            if (Object.class == 0) {
                // goto LABEL_532;
            }
            v492 = NativeSupport.raw(a1, 3, Object.class, 0, v481);
            v492[0] = v468;
            v492[1] = "\u00ce";
            v492[2] = v490;
            if (InternalUtil.class == 0) {
                // goto LABEL_249;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_249;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_249;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v498 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40042, v498);
        }
        v246 = env;
        if (Object.class == 0) {
            // goto LABEL_622;
        }
        v500 = NativeSupport.raw(a1, 3, Object.class, 0, v454);
        v500[0] = v465;
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_621;
        }
        v506 = Long.valueOf();
        v500[1] = v506;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        v507 = Long.valueOf();
        v500[2] = v507;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_621;
        }
        v1384 = InternalUtil.invokeSpread();
        v260 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_249;
        }
        if (((int)(NativeSupport.raw(40046, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_621;
            }
            if (lookup == 0) {
                // goto LABEL_621;
            }
            v513 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            // goto LABEL_621;
            v246 = env;
            if (Class.class == 0) {
                // goto LABEL_622;
            }
            v515 = NativeSupport.raw(a1, 3, Class.class, 0);
            v410 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v515, 0, MethodHandles.Lookup.class);
            v410 = env;
            if (String.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v515, 1, String.class);
            v410 = env;
            if (MethodType.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v515, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_249;
            }
            v521 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            // goto LABEL_249;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_249;
            }
            v420 = env;
            v1355 = NativeSupport.raw(a1, aBxes);
            v1385 = v513.findStatic();
            // goto LABEL_249;
            v410 = env;
            if (Class.class == 0) {
                // goto LABEL_532;
            }
            v527 = NativeSupport.raw(a1, 2, Class.class, 0, v1355, v521);
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            v428 = env;
            v532 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v527[0] = v532;
            v527[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            v535 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v410 = env;
            v537 = NativeSupport.raw(a1, 3, Object.class, 0, v527);
            v537[0] = v513;
            v537[1] = "I";
            v537[2] = v535;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v543 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40046, v543);
            // goto LABEL_465;
            // label LABEL_249:
            v262 = NativeSupport.exceptionOccurred();
            // goto LABEL_250;
            // label LABEL_532:
            v262 = NativeSupport.raw(a1);
            // goto LABEL_250;
            // label LABEL_535:
            v262 = NativeSupport.raw(a1);
            // goto LABEL_250;
            // label LABEL_533:
            v262 = NativeSupport.raw(a1);
            // goto LABEL_250;
        }
        // label LABEL_465:
        v246 = env;
        if (Object.class == 0) {
            // goto LABEL_622;
        }
        v545 = NativeSupport.raw(a1, 2, Object.class, 0, v500);
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_621;
        }
        v551 = Long.valueOf();
        v545[0] = v551;
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        v552 = Long.valueOf();
        v545[1] = v552;
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_621;
        }
        v1385 = InternalUtil.invokeSpread();
        v557 = env;
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_621;
        }
        if (((int)(NativeSupport.raw(40050, v1383))) != 0) {
            // goto LABEL_608;
        }
        if (Object.class == 0) {
            // goto LABEL_621;
        }
        if (lookup == 0) {
            // goto LABEL_621;
        }
        v675 = Object.lookup();
        // goto LABEL_621;
        v246 = env;
        if (Class.class == 0) {
            // goto LABEL_622;
        }
        v677 = NativeSupport.raw(a1, 3, Class.class, 0);
        v246 = env;
        // label LABEL_622:
        v558 = NativeSupport.raw(a1);
        // goto LABEL_623;
        NativeSupport.raw(a1, v677, 2, v680);
        if (methodType == 0) {
            // goto LABEL_621;
        }
        v683 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        // goto LABEL_621;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_621;
        }
        v685 = env;
        if (self.findStatic == 0) {
            v558 = NativeSupport.raw(a1);
            // goto LABEL_623;
        }
        NativeSupport.raw(a1, aBxes);
        v1386 = v675.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        if (Boolean.class == 0) {
            // goto LABEL_621;
        }
        v691 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_746:
            v558 = NativeSupport.raw(a1);
            // goto LABEL_623;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v246 = env;
        if (Class.class == 0) {
            // goto LABEL_622;
        }
        v693 = NativeSupport.raw(a1, 4, Class.class, 0);
        v246 = env;
        if (Object.class == 0) {
            // goto LABEL_622;
        }
        NativeSupport.raw(a1, v693, 0, Object.class);
        v693[1] = Object.class;
        if (Long.class == 0) {
            // label LABEL_621:
            v558 = NativeSupport.exceptionOccurred();
            // goto LABEL_623;
        }
        v691 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_746;
        }
        v700 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v693[2] = v700;
        v693[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_621;
        }
        v703 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        v246 = env;
        if (Object.class == 0) {
            // goto LABEL_622;
        }
        v705 = NativeSupport.raw(a1, 3, Object.class, 0, v693, v683);
        v705[0] = v675;
        v705[1] = "\u00ce";
        v705[2] = v703;
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_621;
        }
        v1383 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_621;
        }
        v1383 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        v711 = NewGlobalRef(v1383);
        v1383 = sub_46EF4360ED20(a1, 40050, v711);
        // label LABEL_608:
        v246 = env;
        if (Object.class == 0) {
            // goto LABEL_622;
        }
        v715 = NativeSupport.raw(a1, 4, Object.class, 0, v545);
        v715[0] = v1384;
        v715[1] = v1385;
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.class == 0) {
            // goto LABEL_621;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_621;
        }
        v721 = Long.valueOf();
        v715[2] = v721;
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        v722 = Long.valueOf();
        v715[3] = v722;
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_621;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_621;
        }
        v726 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        if (Boolean.class == 0) {
            // goto LABEL_621;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_621;
        }
        v728 = v726.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_621;
        }
        // label LABEL_37:
        if (v728 != 0) {
            if (((int)(NativeSupport.raw(40055, v1383))) != 0) {
                // goto LABEL_39;
            }
            // label LABEL_244:
            v61 = NativeSupport.exceptionOccurred();
            // goto LABEL_305;
            v47 = env;
            v330 = NativeSupport.raw(a1, 3, Class.class, 0);
            v47 = env;
            NativeSupport.raw(a1, v330, 0, MethodHandles.Lookup.class);
            v47 = env;
            NativeSupport.raw(a1, v330, 1, String.class);
            v47 = env;
            NativeSupport.raw(a1, v330, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_244;
            }
            v337 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_244;
            }
            // goto LABEL_244;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_244;
            }
            v339 = env;
            if (self.findStatic != 0) {
                v1348 = NativeSupport.raw(a1, aBxes);
                v1384 = v292.findStatic();
                // goto LABEL_244;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_304;
                }
                v343 = NativeSupport.raw(a1, 2, Class.class, 0, v1348, v337);
                if (Long.class == 0) {
                    // goto LABEL_244;
                }
                v347 = env;
                v349 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v343[0] = v349;
                v343[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_244;
                }
                v352 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_244;
                }
                v47 = env;
                v354 = NativeSupport.raw(a1, 3, Object.class, 0, v343);
                v354[0] = v292;
                v354[1] = "I";
                v354[2] = v352;
                v1383 = InternalUtil.invokeMethodHandle();
                v1383 = InternalUtil.spreadOf();
                v360 = NewGlobalRef(v1383);
                v1383 = sub_46EF4360ED20(a1, 40055, v360);
                // label LABEL_39:
                v47 = env;
                v48 = NativeSupport.raw(a1, 2, Object.class, 0);
                v54 = Long.valueOf();
                v48[0] = v54;
                v55 = Long.valueOf();
                v48[1] = v55;
                InternalUtil.invokeSpread();
                v60 = env;
                if (NativeSupport.hasException()) {
                    v61 = NativeSupport.raw(a1);
                    // goto LABEL_305;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // goto LABEL_244;
                // goto LABEL_304;
                // goto LABEL_244;
                // goto LABEL_304;
                v61 = NativeSupport.raw(a1);
            } else {
                v61 = NativeSupport.raw(a1);
            }
            // label LABEL_305:
            v106 = env;
            if ((NativeSupport.raw(a1, v61, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(40062, v1383))) == 0) {
                    v375 = Object.lookup();
                    return null;
                    v377 = new Class[3];
                    v377[0] = MethodHandles.Lookup.class;
                    v377[1] = String.class;
                    v377[2] = MethodType.class;
                    v384 = MethodType.methodType();
                    return null;
                    v375.findStatic();
                    return null;
                    v389 = new Class[3];
                    v392 = env;
                    NativeSupport.raw(a1, v389, 0, Object.class);
                    v389[1] = Long.TYPE;
                    v389[2] = Long.TYPE;
                    v400 = MethodType.methodType();
                    v402 = new Object[3];
                    v402[0] = v375;
                    v402[1] = "\u00e6";
                    v402[2] = v400;
                    v1383 = InternalUtil.invokeMethodHandle();
                    v1383 = InternalUtil.spreadOf();
                    v408 = NewGlobalRef(v1383);
                    v1383 = sub_46EF4360ED20(a1, 40062, v408);
                }
                v363 = new Object[3];
                v363[0] = v61;
                v369 = Long.valueOf();
                v363[1] = v369;
                v370 = Long.valueOf();
                v363[2] = v370;
                v205 = InternalUtil.invokeSpread();
                // goto LABEL_164;
                return null;
            }
            // label LABEL_1172:
            v206 = env;
            // goto LABEL_1173;
            // label LABEL_1171:
            NativeSupport.raw(a1);
            // goto LABEL_1172;
            // label LABEL_304:
            v61 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        if (((int)(NativeSupport.raw(40063, v1383))) == 0) {
            v297 = Object.lookup();
            return null;
            v299 = new Class[3];
            v299[0] = MethodHandles.Lookup.class;
            v299[1] = String.class;
            v299[2] = MethodType.class;
            v306 = MethodType.methodType();
            return null;
            v1384 = v297.findStatic();
            return null;
            v311 = new Class[2];
            v317 = GetStaticObjectField(Long.class);
            v311[0] = v317;
            v311[1] = Long.TYPE;
            v320 = MethodType.methodType();
            v322 = new Object[3];
            v322[0] = v297;
            v322[1] = "I";
            v322[2] = v320;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v328 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40063, v328);
        }
        v266 = new Object[2];
        v271 = Long.valueOf();
        v266[0] = v271;
        v272 = Long.valueOf();
        v266[1] = v272;
        v276 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(40064, v1383))) == 0) {
            v560 = Object.lookup();
            return null;
            v562 = new Class[3];
            v565 = env;
            NativeSupport.raw(a1, v562, 0, MethodHandles.Lookup.class);
            v562[1] = String.class;
            v562[2] = MethodType.class;
            v570 = MethodType.methodType();
            v1385 = v560.findStatic();
            v576 = new Class[3];
            v576[0] = Object.class;
            v576[1] = Long.TYPE;
            v576[2] = Long.TYPE;
            v585 = MethodType.methodType();
            v587 = new Object[3];
            v587[0] = v560;
            v587[1] = "\u00ce";
            v587[2] = v585;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v591 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40064, v591);
        }
        v279 = new Object[3];
        v279[0] = v276;
        v284 = Long.valueOf();
        v279[1] = v284;
        v285 = Long.valueOf();
        v279[2] = v285;
        v289 = InternalUtil.invokeSpread();
        if (v28 != 0) {
            // goto LABEL_906;
        }
        // label LABEL_537:
        if (((int)(NativeSupport.raw(40066, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_753;
            }
            if (lookup == 0) {
                // goto LABEL_753;
            }
            v625 = Object.lookup();
            // goto LABEL_753;
            v627 = env;
            if (Class.class == 0) {
                // goto LABEL_743;
            }
            v628 = NativeSupport.raw(a1, 3, Class.class, 0);
            v627 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_743;
            }
            NativeSupport.raw(a1, v628, 0, MethodHandles.Lookup.class);
            v627 = env;
            if (String.class == 0) {
                // goto LABEL_743;
            }
            NativeSupport.raw(a1, v628, 1, String.class);
            v627 = env;
            if (MethodType.class == 0) {
                // goto LABEL_743;
            }
            NativeSupport.raw(a1, v628, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_753;
            }
            v635 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_753;
            }
            // goto LABEL_753;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_753;
            }
            v637 = env;
            if (self.findStatic == 0) {
                v673 = NativeSupport.raw(a1);
                // goto LABEL_754;
            }
            v1359 = NativeSupport.raw(a1, aBxes);
            v1385 = v625.findStatic();
            // goto LABEL_753;
            v627 = env;
            if (Class.class == 0) {
                // goto LABEL_743;
            }
            v641 = NativeSupport.raw(a1, 3, Class.class, 0, v1359, v635);
            v627 = env;
            if (Object.class == 0) {
                // goto LABEL_743;
            }
            NativeSupport.raw(a1, v641, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_753;
            }
            v646 = env;
            if (Long.TYPE == 0) {
                v673 = NativeSupport.raw(a1);
                // goto LABEL_754;
            }
            v648 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v641[1] = v648;
            v641[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_753;
            }
            v651 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_753;
            }
            v627 = env;
            if (Object.class == 0) {
                // label LABEL_743:
                v673 = NativeSupport.raw(a1);
                // goto LABEL_754;
            }
            v653 = NativeSupport.raw(a1, 3, Object.class, 0, v641);
            v653[0] = v625;
            v653[1] = "\u00ce";
            v653[2] = v651;
            if (InternalUtil.class == 0) {
                // goto LABEL_753;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_753;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_753;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_753;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_753;
            }
            v659 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40066, v659);
        }
        v627 = env;
        if (Object.class == 0) {
            // goto LABEL_743;
        }
        v661 = NativeSupport.raw(a1, 3, Object.class, 0);
        v661[0] = v289;
        if (Long.class == 0) {
            // goto LABEL_753;
        }
        if (Long.class == 0) {
            // goto LABEL_753;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_753;
        }
        v666 = Long.valueOf();
        v661[1] = v666;
        if (NativeSupport.hasException()) {
            // goto LABEL_753;
        }
        v667 = Long.valueOf();
        v661[2] = v667;
        if (NativeSupport.hasException()) {
            // goto LABEL_753;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_753;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_753;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_753;
        }
        v1384 = InternalUtil.invokeSpread();
        v672 = env;
        if (NativeSupport.hasException()) {
            v673 = NativeSupport.raw(a1);
            // goto LABEL_754;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_753;
        }
        if (((int)(NativeSupport.raw(40070, v1383))) != 0) {
            // goto LABEL_696;
        }
        if (Object.class == 0) {
            // goto LABEL_741;
        }
        if (lookup == 0) {
            // goto LABEL_741;
        }
        v778 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_753;
        }
        // goto LABEL_741;
        v780 = env;
        if (Class.class == 0) {
            // goto LABEL_742;
        }
        v781 = NativeSupport.raw(a1, 3, Class.class, 0);
        v780 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_742;
        }
        NativeSupport.raw(a1, v781, 0, MethodHandles.Lookup.class);
        v780 = env;
        if (String.class == 0) {
            // goto LABEL_742;
        }
        NativeSupport.raw(a1, v781, 1, String.class);
        v780 = env;
        if (MethodType.class == 0) {
            // goto LABEL_742;
        }
        NativeSupport.raw(a1, v781, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_741;
        }
        v788 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_753;
        }
        // goto LABEL_741;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_741;
        }
        v790 = env;
        if (self.findStatic == 0) {
            // goto LABEL_744;
        }
        v1364 = NativeSupport.raw(a1, aBxes);
        v1385 = v778.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_753;
        }
        // goto LABEL_741;
        v780 = env;
        if (Class.class == 0) {
            // goto LABEL_742;
        }
        v794 = NativeSupport.raw(a1, 3, Class.class, 0, v1364, v788);
        v780 = env;
        if (Object.class == 0) {
            // goto LABEL_742;
        }
        NativeSupport.raw(a1, v794, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_741;
        }
        v799 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_761;
        }
        v801 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v794[1] = v801;
        v794[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_741;
        }
        v804 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_753;
        }
        v780 = env;
        if (Object.class == 0) {
            // goto LABEL_742;
        }
        v806 = NativeSupport.raw(a1, 3, Object.class, 0, v794);
        v806[0] = v778;
        v806[1] = "\u00ce";
        v806[2] = v804;
        if (InternalUtil.class == 0) {
            // goto LABEL_741;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_741;
        }
        v1383 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // label LABEL_753:
            v673 = NativeSupport.exceptionOccurred();
            // label LABEL_754:
            v878 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_1172;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) == 0) {
                v880 = env;
                // goto LABEL_757;
            }
            // goto LABEL_764;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_741;
        }
        v1383 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_741;
        }
        v812 = NewGlobalRef(v1383);
        v1383 = sub_46EF4360ED20(a1, 40070, v812);
        // label LABEL_696:
        v627 = env;
        if (Object.class == 0) {
            // goto LABEL_743;
        }
        v815 = NativeSupport.raw(a1, 3, Object.class, 0, v661);
        v815[0] = v1384;
        if (Long.class == 0) {
            // goto LABEL_753;
        }
        if (Long.class == 0) {
            // goto LABEL_753;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_753;
        }
        v821 = Long.valueOf();
        v815[1] = v821;
        if (NativeSupport.hasException()) {
            // goto LABEL_741;
        }
        v822 = Long.valueOf();
        v815[2] = v822;
        if (NativeSupport.hasException()) {
            // goto LABEL_741;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_753;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_753;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_753;
        }
        v1384 = InternalUtil.invokeSpread();
        v827 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_752:
            v871 = NativeSupport.raw(a1);
            // goto LABEL_762;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_741;
        }
        if (((int)(NativeSupport.raw(40075, v1383))) != 0) {
            // goto LABEL_735;
        }
        if (Object.class == 0) {
            // goto LABEL_741;
        }
        if (lookup == 0) {
            // goto LABEL_741;
        }
        v830 = Object.lookup();
        // goto LABEL_741;
        v780 = env;
        if (Class.class == 0) {
            // goto LABEL_742;
        }
        v832 = NativeSupport.raw(a1, 3, Class.class, 0);
        v780 = env;
        // label LABEL_742:
        v871 = NativeSupport.raw(a1);
        // goto LABEL_762;
        NativeSupport.raw(a1, v832, 2, v835);
        if (methodType == 0) {
            // goto LABEL_741;
        }
        v839 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_741;
        }
        // goto LABEL_741;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_741;
        }
        v790 = env;
        if (self.findStatic == 0) {
            // label LABEL_744:
            v871 = NativeSupport.raw(a1);
            // goto LABEL_762;
        }
        v1366 = NativeSupport.raw(a1, aBxes);
        v1385 = v830.findStatic();
        // goto LABEL_741;
        v780 = env;
        if (Class.class == 0) {
            // goto LABEL_742;
        }
        v845 = NativeSupport.raw(a1, 2, Class.class, 0, v1366, v839);
        v799 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_761;
        }
        v850 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v845[0] = v850;
        v845[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_741;
        }
        v853 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_741;
        }
        v780 = env;
        if (Object.class == 0) {
            // goto LABEL_742;
        }
        v855 = NativeSupport.raw(a1, 3, Object.class, 0, v845);
        v855[0] = v830;
        v855[1] = "I";
        v855[2] = v853;
        if (InternalUtil.class == 0) {
            // goto LABEL_741;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_741;
        }
        v1383 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_741;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_741;
        }
        v1383 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_741;
        }
        v861 = NewGlobalRef(v1383);
        v1383 = sub_46EF4360ED20(a1, 40075, v861);
        // label LABEL_735:
        v627 = env;
        if (Object.class == 0) {
            // goto LABEL_743;
        }
        v863 = NativeSupport.raw(a1, 2, Object.class, 0, v815);
        if (Long.class == 0) {
            // goto LABEL_753;
        }
        if (Long.class == 0) {
            // goto LABEL_753;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_753;
        }
        v869 = Long.valueOf();
        v863[0] = v869;
        if (NativeSupport.hasException()) {
            // goto LABEL_741;
        }
        v870 = Long.valueOf();
        v863[1] = v870;
        if (NativeSupport.hasException()) {
            // goto LABEL_741;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_753;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_753;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_753;
        }
        v875 = InternalUtil.invokeSpread();
        v827 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_752;
        }
        v884 = NativeSupport.raw(a1);
        v799 = env;
        if (v884 != 0) {
            // label LABEL_761:
            v871 = NativeSupport.raw(a1);
            // goto LABEL_762;
        }
        if ((NativeSupport.raw(a1, v1384, v875)) == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(40086, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_898;
            }
            if (lookup == 0) {
                // goto LABEL_898;
            }
            v928 = Object.lookup();
            // goto LABEL_898;
            v930 = env;
            if (Class.class == 0) {
                // goto LABEL_896;
            }
            v931 = NativeSupport.raw(a1, 3, Class.class, 0);
            v930 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_896;
            }
            NativeSupport.raw(a1, v931, 0, MethodHandles.Lookup.class);
            v930 = env;
            if (String.class == 0) {
                // goto LABEL_896;
            }
            NativeSupport.raw(a1, v931, 1, String.class);
            v930 = env;
            if (MethodType.class == 0) {
                // goto LABEL_896;
            }
            NativeSupport.raw(a1, v931, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_898;
            }
            v938 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_898;
            }
            // goto LABEL_898;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_898;
            }
            v940 = env;
            if (self.findStatic == 0) {
                // goto LABEL_894;
            }
            v1369 = NativeSupport.raw(a1, aBxes);
            v1384 = v928.findStatic();
            // goto LABEL_898;
            v930 = env;
            if (Class.class == 0) {
                // goto LABEL_896;
            }
            v945 = NativeSupport.raw(a1, 2, Class.class, 0, v1369, v938);
            if (Long.class == 0) {
                // goto LABEL_898;
            }
            v949 = env;
            if (Long.TYPE == 0) {
                // label LABEL_895:
                v1026 = NativeSupport.raw(a1);
                // goto LABEL_899;
            }
            v951 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v945[0] = v951;
            v945[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_898;
            }
            v954 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_898;
            }
            v930 = env;
            if (Object.class == 0) {
                // goto LABEL_896;
            }
            v956 = NativeSupport.raw(a1, 3, Object.class, 0, v945);
            v956[0] = v928;
            v956[1] = "I";
            v956[2] = v954;
            if (InternalUtil.class == 0) {
                // goto LABEL_898;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_898;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_898;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_898;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_898;
            }
            v962 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40086, v962);
        }
        v891 = env;
        if (Object.class == 0) {
            // goto LABEL_893;
        }
        v964 = NativeSupport.raw(a1, 2, Object.class, 0, v863);
        if (Long.class == 0) {
            // goto LABEL_949;
        }
        if (Long.class == 0) {
            // goto LABEL_949;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_949;
        }
        v970 = Long.valueOf();
        v964[0] = v970;
        if (NativeSupport.hasException()) {
            // goto LABEL_898;
        }
        v971 = Long.valueOf();
        v964[1] = v971;
        if (NativeSupport.hasException()) {
            // goto LABEL_898;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_949;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_949;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_949;
        }
        v1384 = InternalUtil.invokeSpread();
        v976 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_876:
            v1026 = NativeSupport.raw(a1);
            // goto LABEL_899;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_898;
        }
        if (((int)(NativeSupport.raw(40091, v1383))) != 0) {
            // goto LABEL_866;
        }
        if (Object.class == 0) {
            // goto LABEL_898;
        }
        if (lookup == 0) {
            // goto LABEL_898;
        }
        v979 = Object.lookup();
        // goto LABEL_898;
        v930 = env;
        if (Class.class == 0) {
            // goto LABEL_896;
        }
        v981 = NativeSupport.raw(a1, 3, Class.class, 0);
        v930 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_896;
        }
        NativeSupport.raw(a1, v981, 0, MethodHandles.Lookup.class);
        v930 = env;
        if (String.class == 0) {
            // goto LABEL_896;
        }
        NativeSupport.raw(a1, v981, 1, String.class);
        v930 = env;
        if (MethodType.class == 0) {
            // goto LABEL_896;
        }
        NativeSupport.raw(a1, v981, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_898;
        }
        v988 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_898;
        }
        // goto LABEL_898;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_898;
        }
        v940 = env;
        if (self.findStatic == 0) {
            // label LABEL_894:
            v1026 = NativeSupport.raw(a1);
            // goto LABEL_899;
        }
        v1371 = NativeSupport.raw(a1, aBxes);
        v1385 = v979.findStatic();
        // goto LABEL_898;
        v930 = env;
        if (Class.class == 0) {
            // goto LABEL_896;
        }
        v993 = NativeSupport.raw(a1, 3, Class.class, 0, v1371, v988);
        v930 = env;
        if (Object.class == 0) {
            // goto LABEL_896;
        }
        NativeSupport.raw(a1, v993, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_898:
            v1026 = NativeSupport.exceptionOccurred();
            // label LABEL_899:
            v103 = env;
            if ((NativeSupport.raw(a1, v1026, Pl.class)) == 0) {
                // goto LABEL_1010;
            }
            // goto LABEL_952;
            // label LABEL_1009:
            NativeSupport.raw(a1);
            // goto LABEL_1010;
        }
        v949 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_895;
        }
        v999 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v993[1] = v999;
        v993[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_898;
        }
        v1002 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_898;
        }
        v930 = env;
        if (Object.class == 0) {
            // label LABEL_896:
            v1026 = NativeSupport.raw(a1);
            // goto LABEL_899;
        }
        v1004 = NativeSupport.raw(a1, 3, Object.class, 0, v993);
        v1004[0] = v979;
        v1004[1] = "\u00ce";
        v1004[2] = v1002;
        if (InternalUtil.class == 0) {
            // goto LABEL_898;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_898;
        }
        v1383 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_898;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_898;
        }
        v1383 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_898;
        }
        v1010 = NewGlobalRef(v1383);
        v1383 = sub_46EF4360ED20(a1, 40091, v1010);
        // label LABEL_866:
        v891 = env;
        if (Object.class == 0) {
            // goto LABEL_893;
        }
        v1013 = NativeSupport.raw(a1, 3, Object.class, 0, v964);
        v1013[0] = v1384;
        if (Long.class == 0) {
            // goto LABEL_949;
        }
        if (Long.class == 0) {
            // goto LABEL_949;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_949;
        }
        v1019 = Long.valueOf();
        v1013[1] = v1019;
        if (NativeSupport.hasException()) {
            // goto LABEL_898;
        }
        v1020 = Long.valueOf();
        v1013[2] = v1020;
        if (NativeSupport.hasException()) {
            // goto LABEL_898;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_949;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_949;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_949;
        }
        v1024 = InternalUtil.invokeSpread();
        v976 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_876;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_898;
        }
        // label LABEL_906:
        if (((int)(NativeSupport.raw(40098, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_1005;
            }
            if (lookup == 0) {
                // goto LABEL_1005;
            }
            v1046 = Object.lookup();
            // goto LABEL_1005;
            v1048 = env;
            if (Class.class == 0) {
                // goto LABEL_946;
            }
            v1049 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1048 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_946;
            }
            NativeSupport.raw(a1, v1049, 0, MethodHandles.Lookup.class);
            v1048 = env;
            if (String.class == 0) {
                // goto LABEL_946;
            }
            NativeSupport.raw(a1, v1049, 1, String.class);
            v1048 = env;
            if (MethodType.class == 0) {
                // goto LABEL_946;
            }
            NativeSupport.raw(a1, v1049, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1005;
            }
            v1056 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1005;
            }
            // goto LABEL_1005;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1005;
            }
            v1058 = env;
            if (self.findStatic == 0) {
                v1094 = NativeSupport.raw(a1);
                // goto LABEL_1006;
            }
            v1372 = NativeSupport.raw(a1, aBxes);
            v1385 = v1046.findStatic();
            // goto LABEL_1005;
            v1048 = env;
            if (Class.class == 0) {
                // goto LABEL_946;
            }
            v1061 = NativeSupport.raw(a1, 3, Class.class, 0, v1372, v1056);
            v1048 = env;
            if (Object.class == 0) {
                // goto LABEL_946;
            }
            NativeSupport.raw(a1, v1061, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_1005;
            }
            v1066 = env;
            if (Long.TYPE == 0) {
                v1094 = NativeSupport.raw(a1);
                // goto LABEL_1006;
            }
            v1068 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1061[1] = v1068;
            v1061[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1005;
            }
            v1071 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1005;
            }
            v1048 = env;
            if (Object.class == 0) {
                // label LABEL_946:
                v1094 = NativeSupport.raw(a1);
                // goto LABEL_1006;
            }
            v1073 = NativeSupport.raw(a1, 3, Object.class, 0, v1061);
            v1073[0] = v1046;
            v1073[1] = "\u00ce";
            v1073[2] = v1071;
            if (InternalUtil.class == 0) {
                // goto LABEL_1005;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1005;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1005;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1005;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1005;
            }
            v1079 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40098, v1079);
        }
        v1081 = env;
        if (Object.class == 0) {
            // goto LABEL_1123;
        }
        v1082 = NativeSupport.raw(a1, 3, Object.class, 0, v1013);
        v1082[0] = v1024;
        if (Long.class == 0) {
            // goto LABEL_1127;
        }
        if (Long.class == 0) {
            // goto LABEL_1127;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1127;
        }
        v1087 = Long.valueOf();
        v1082[1] = v1087;
        if (NativeSupport.hasException()) {
            // goto LABEL_1005;
        }
        v1088 = Long.valueOf();
        v1082[2] = v1088;
        if (NativeSupport.hasException()) {
            // goto LABEL_1005;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1127;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1127;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1127;
        }
        v1384 = InternalUtil.invokeSpread();
        v1093 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (((int)(NativeSupport.raw(40102, v1383))) != 0) {
                // goto LABEL_1029;
            }
            if (Object.class == 0) {
                // goto LABEL_1127;
            }
            if (lookup == 0) {
                // goto LABEL_1127;
            }
            v1143 = Object.lookup();
            // goto LABEL_1127;
            v1081 = env;
            if (Class.class == 0) {
                // goto LABEL_1123;
            }
            v1145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1081 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1123;
            }
            NativeSupport.raw(a1, v1145, 0, MethodHandles.Lookup.class);
            v1081 = env;
            if (String.class == 0) {
                // goto LABEL_1123;
            }
            NativeSupport.raw(a1, v1145, 1, String.class);
            v1081 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1123;
            }
            NativeSupport.raw(a1, v1145, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1127;
            }
            v1152 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1005;
            }
            // goto LABEL_1127;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1127;
            }
            v1155 = env;
            if (self.findStatic == 0) {
                // goto LABEL_1125;
            }
            v1375 = NativeSupport.raw(a1, aBxes);
            v1385 = v1143.findStatic();
            // goto LABEL_1127;
            v1081 = env;
            if (Class.class == 0) {
                // goto LABEL_1123;
            }
            v1160 = NativeSupport.raw(a1, 2, Class.class, 0, v1375, v1152);
            if (Long.class == 0) {
                // goto LABEL_1127;
            }
            v1164 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_1124;
            }
            v1166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1160[0] = v1166;
            v1160[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1127;
            }
            v1169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            v1081 = env;
            if (Object.class == 0) {
                // goto LABEL_1123;
            }
            v1171 = NativeSupport.raw(a1, 3, Object.class, 0, v1160);
            v1171[0] = v1143;
            v1171[1] = "I";
            v1171[2] = v1169;
            if (InternalUtil.class == 0) {
                // goto LABEL_1127;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1127;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1127;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            v1177 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40102, v1177);
            // label LABEL_1029:
            v1081 = env;
            if (Object.class == 0) {
                // goto LABEL_1123;
            }
            v1179 = NativeSupport.raw(a1, 2, Object.class, 0, v1082);
            if (Long.class == 0) {
                // goto LABEL_1127;
            }
            if (Long.class == 0) {
                // goto LABEL_1127;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1127;
            }
            v1185 = Long.valueOf();
            v1179[0] = v1185;
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            v1186 = Long.valueOf();
            v1179[1] = v1186;
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1127;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1127;
            }
            v1385 = InternalUtil.invokeSpread();
            v1191 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_1122:
                v1292 = NativeSupport.raw(a1);
                // label LABEL_1128:
                v106 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1171;
                }
                if ((NativeSupport.raw(a1, v1292, Pl.class)) == 0) {
                    // goto LABEL_1172;
                }
                // goto LABEL_1130;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // label LABEL_1127:
                v1292 = NativeSupport.exceptionOccurred();
                // goto LABEL_1128;
            }
            if (((int)(NativeSupport.raw(40105, v1383))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_1127;
                }
                if (lookup == 0) {
                    // goto LABEL_1127;
                }
                v1194 = Object.lookup();
                // goto LABEL_1127;
                v1081 = env;
                if (Class.class == 0) {
                    // goto LABEL_1123;
                }
                v1196 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1081 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1123;
                }
                NativeSupport.raw(a1, v1196, 0, MethodHandles.Lookup.class);
                v1081 = env;
                if (String.class == 0) {
                    // goto LABEL_1123;
                }
                NativeSupport.raw(a1, v1196, 1, String.class);
                v1081 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_1123;
                }
                NativeSupport.raw(a1, v1196, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_1127;
                }
                v1203 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1127;
                }
                // goto LABEL_1127;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1127;
                }
                v1155 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_1125;
                }
                NativeSupport.raw(a1, aBxes);
                v1386 = v1194.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1127;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_1127;
                }
                v1164 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_1124;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v1081 = env;
                if (Class.class == 0) {
                    // goto LABEL_1123;
                }
                v1211 = NativeSupport.raw(a1, 4, Class.class, 0);
                v1081 = env;
                if (Object.class == 0) {
                    // goto LABEL_1123;
                }
                NativeSupport.raw(a1, v1211, 0, Object.class);
                v1211[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_1127;
                }
                v1164 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_1124;
                }
                v1218 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1211[2] = v1218;
                v1211[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1127;
                }
                v1221 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1127;
                }
                v1081 = env;
                if (Object.class == 0) {
                    // goto LABEL_1123;
                }
                v1223 = NativeSupport.raw(a1, 3, Object.class, 0, v1211, v1203);
                v1223[0] = v1194;
                v1223[1] = "\u00ce";
                v1223[2] = v1221;
                if (InternalUtil.class == 0) {
                    // goto LABEL_1127;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_1127;
                }
                v1383 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1127;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_1127;
                }
                v1383 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1127;
                }
                v1229 = NewGlobalRef(v1383);
                v1383 = sub_46EF4360ED20(a1, 40105, v1229);
            }
            v1081 = env;
            if (Object.class == 0) {
                // goto LABEL_1123;
            }
            v1233 = NativeSupport.raw(a1, 4, Object.class, 0, v1179);
            v1233[0] = v1384;
            v1233[1] = v1385;
            if (Long.class == 0) {
                // goto LABEL_1127;
            }
            if (Long.class == 0) {
                // goto LABEL_1127;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1127;
            }
            v1239 = Long.valueOf();
            v1233[2] = v1239;
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            v1240 = Long.valueOf();
            v1233[3] = v1240;
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1127;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1127;
            }
            v1244 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            if (Boolean.class == 0) {
                // goto LABEL_1127;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_1127;
            }
            v1246 = v1244.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            if (v1246 == 0) {
                return null;
            }
            if (((int)(NativeSupport.raw(40108, v1383))) != 0) {
                // label LABEL_1112:
                v1081 = env;
                v1280 = NativeSupport.raw(a1, 2, Object.class, 0);
                v1286 = Long.valueOf();
                v1280[0] = v1286;
                v1287 = Long.valueOf();
                v1280[1] = v1287;
                InternalUtil.invokeSpread();
                v1191 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1122;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // goto LABEL_1127;
                // label LABEL_1123:
                v1292 = NativeSupport.raw(a1);
                // goto LABEL_1128;
            }
            if (Object.class == 0) {
                // goto LABEL_1127;
            }
            if (lookup == 0) {
                // goto LABEL_1127;
            }
            v1248 = Object.lookup();
            // goto LABEL_1127;
            v1081 = env;
            if (Class.class == 0) {
                // goto LABEL_1123;
            }
            v1250 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1081 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1123;
            }
            NativeSupport.raw(a1, v1250, 0, MethodHandles.Lookup.class);
            v1081 = env;
            if (String.class == 0) {
                // goto LABEL_1123;
            }
            NativeSupport.raw(a1, v1250, 1, String.class);
            v1081 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1123;
            }
            NativeSupport.raw(a1, v1250, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1127;
            }
            v1257 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            // goto LABEL_1127;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1127;
            }
            v1155 = env;
            v1377 = NativeSupport.raw(a1, aBxes);
            v1384 = v1248.findStatic();
            // goto LABEL_1127;
            v1081 = env;
            if (Class.class == 0) {
                // goto LABEL_1123;
            }
            v1262 = NativeSupport.raw(a1, 2, Class.class, 0, v1377, v1257);
            if (Long.class == 0) {
                // goto LABEL_1127;
            }
            v1164 = env;
            v1267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1262[0] = v1267;
            v1262[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1127;
            }
            v1270 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            v1081 = env;
            if (Object.class == 0) {
                // goto LABEL_1123;
            }
            v1272 = NativeSupport.raw(a1, 3, Object.class, 0, v1262);
            v1272[0] = v1248;
            v1272[1] = "I";
            v1272[2] = v1270;
            if (InternalUtil.class == 0) {
                // goto LABEL_1127;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1127;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1127;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1127;
            }
            v1278 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40108, v1278);
            // goto LABEL_1112;
            // label LABEL_1124:
            v1292 = NativeSupport.raw(a1);
            // goto LABEL_1128;
            // label LABEL_1125:
            v1292 = NativeSupport.raw(a1);
            // goto LABEL_1128;
        }
        // label LABEL_1005:
        v1094 = NativeSupport.exceptionOccurred();
        // goto LABEL_1006;
        v1094 = NativeSupport.raw(a1);
        // label LABEL_1006:
        v103 = env;
        if (Pl.class == 0) {
            // goto LABEL_1009;
        }
        if ((NativeSupport.raw(a1, v1094, Pl.class)) == 0) {
            // goto LABEL_1010;
        }
        // label LABEL_1130:
        if (((int)(NativeSupport.raw(40113, v1383))) == 0) {
            v1295 = Object.lookup();
            return null;
            v1297 = new Class[3];
            v1297[0] = MethodHandles.Lookup.class;
            v1297[1] = String.class;
            v1297[2] = MethodType.class;
            v1304 = MethodType.methodType();
            return null;
            v1385 = v1295.findStatic();
            return null;
            v1308 = new Class[3];
            v1308[0] = Object.class;
            v1308[1] = Long.TYPE;
            v1308[2] = Long.TYPE;
            v1317 = MethodType.methodType();
            v1319 = new Object[3];
            v1319[0] = v1295;
            v1319[1] = "\u00e6";
            v1319[2] = v1317;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v1325 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 40113, v1325);
        }
        v1327 = new Object[3];
        v1327[0] = v1094;
        v1332 = Long.valueOf();
        v1327[1] = v1332;
        v1333 = Long.valueOf();
        v1327[2] = v1333;
        v205 = InternalUtil.invokeSpread();
        if (v205 != 0) {
            // goto LABEL_165;
        }
        // label LABEL_168:
    }

    // native EA: 0x46ef39ced5e0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void I(Object[] arg0) {
            byte v8;
            long v15;
            long v19;
            long v23;
            long v27;
            int v29;
            long v32;
            long v36;
            long v40;
            long v44;
            int v46;
            long v53;
            long v55;
            long v58;
            long v63;
            long v71;
            long v78;
            long v80;
            long v86;
            long v89;
            long v91;
            long v98;
            long v107;
            long v114;
            long v116;
            long v122;
            long v127;
            long v130;

        if (arg0 == 0) {
            // goto LABEL_51;
        }
        if (arg0.length <= 0) {
            // goto LABEL_51;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_51:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(40040, v127))) == 0) {
                v53 = Object.lookup();
                return;
                v55 = new Class[3];
                v58 = env;
                NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
                v55[1] = String.class;
                v55[2] = MethodType.class;
                v63 = MethodType.methodType();
                v130 = v53.findStatic();
                v71 = new Class[2];
                v71[0] = Integer.TYPE;
                v71[1] = Long.TYPE;
                v78 = MethodType.methodType();
                v80 = new Object[3];
                v80[0] = v53;
                v80[1] = "u";
                v80[2] = v78;
                v127 = InternalUtil.invokeMethodHandle();
                v127 = InternalUtil.spreadOf();
                v86 = NewGlobalRef(v127);
                v127 = sub_46EF4360ED20(a1, 40040, v86);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v29 = v27.intValue();
            self.n = v29;
            if (((int)(NativeSupport.raw(40041, v127))) == 0) {
                v89 = Object.lookup();
                return;
                v91 = new Class[3];
                v91[0] = MethodHandles.Lookup.class;
                v91[1] = String.class;
                v91[2] = MethodType.class;
                v98 = MethodType.methodType();
                return;
                v89.findStatic();
                v107 = new Class[2];
                v107[0] = Integer.TYPE;
                v107[1] = Long.TYPE;
                v114 = MethodType.methodType();
                v116 = new Object[3];
                v116[0] = v89;
                v116[1] = "u";
                v116[2] = v114;
                v127 = InternalUtil.invokeMethodHandle();
                v127 = InternalUtil.spreadOf();
                v122 = NewGlobalRef(v127);
                v127 = sub_46EF4360ED20(a1, 40041, v122);
            }
            v32 = new Object[2];
            v36 = Integer.valueOf();
            v32[0] = v36;
            v40 = Long.valueOf();
            v32[1] = v40;
            v44 = InternalUtil.invokeSpread();
            v46 = v44.intValue();
            self.v = v46;
        }
    }

    // native EA: 0x46ef39ceec40  (()V)
    // lift confidence: high
    private void lambda$onPacket$0() {
        if (self != 0) {
            self.m(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39ceed20  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39ceed30  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x59E2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hd.c == 0) {
            // goto LABEL_206;
        }
        v158 = hd.c.get(v9);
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
        if (hd.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hd.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hd.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hd.b, v40, 2);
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
        if (hd.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hd.d.get(v158);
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
            if (((int)(NativeSupport.raw(40045, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 40045, v119);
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
            if (((int)(NativeSupport.raw(40049, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 40049, v125);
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
                        if (((int)(NativeSupport.raw(40056, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x640068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 40056, v155);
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
            if (hd.class == 0) {
                // goto LABEL_185;
            }
            if (hd.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hd.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hd.class, hd.d);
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
        if (hd.c == 0) {
            // goto LABEL_206;
        }
        v158 = hd.c.putIfAbsent(v9);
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

    // native EA: 0x46ef39cf1010  ((IJIIJ)I)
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

    // native EA: 0x46ef39cf10e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hd.a(v73);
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

    // native EA: 0x46ef39cf1ce0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hd.class == 0) {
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
        if (((int)(NativeSupport.raw(40067, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 40067, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(40068, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 40068, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(40069, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 40069, v86);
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

    // native EA: 0x46ef39cf2f50  ((JJ)I)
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
        if (hd.class == 0) {
            // goto LABEL_138;
        }
        if (hd.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hd.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hd.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hd.g[0] != 0) {
            // goto LABEL_7;
        }
        if (hd.class == 0) {
            // goto LABEL_138;
        }
        if (hd.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hd.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hd.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hd.f[0] != 0) && ((hd.f[0] instanceof String) != 0)) {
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
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hd.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hd.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hd.f[0].toCharArray();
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
                        if (hd.class == 0) {
                            break;
                        }
                        if (hd.g == 0) {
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
                        if (hd.g == 0) {
                            // goto LABEL_135;
                        }
                        hd.g[(int)v6] = v50;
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

    // native EA: 0x46ef39cf3e10  (()V)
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
            Object[] v609 = new Object[3];
            Object[] v612 = new Object[2];
            Object[] v614 = new Object[3];
            Object[] v616 = new Object[4];
            Object[] v618 = new Object[4];
            Object[] v620 = new Object[5];
            Object[] v623 = new Object[5];
            Object[] v626 = new Object[5];
            Object[] v629 = new Object[5];
            Object[] v632 = new Object[6];
            Object[] v634 = new Object[5];
            Object[] v666 = new Object[8];
            Object[] v679 = new Object[8];
            Object[] v692 = new Object[8];
            Object[] v695 = new Object[8];
            Object[] v698 = new Object[8];
            Object[] v701 = new Object[4];
            Object[] v702 = new Object[4];
            Object[] v703 = new Object[7];
            Object[] v705 = new Object[6];
            Object[] v706 = new Object[6];
            Object[] v707 = new Object[6];
            Object[] v708 = new Object[6];
            Object[] v709 = new Object[6];
            Object[] v710 = new Object[6];
            Object[] v711 = new Object[6];
            Object[] v712 = new Object[6];
            Object[] v713 = new Object[6];
            Object[] v714 = new Object[6];
            Object[] v715 = new Object[6];
            Object[] v716 = new Object[6];
            Object[] v717 = new Object[6];
            Object[] v718 = new Object[6];
            Object[] v719 = new Object[6];
            Object[] v720 = new Object[6];
            Object[] v721 = new Object[6];
            Object[] v722 = new Object[6];
            Object[] v723 = new Object[6];
            Object[] v724 = new Object[6];
            Object[] v725 = new Object[6];
            Object[] v726 = new Object[6];
            Object[] v727 = new Object[6];
            Object[] v728 = new Object[6];
            Object[] v729 = new Object[6];
            Object[] v730 = new Object[6];
            Object[] v731 = new Object[6];
            Object[] v732 = new Object[11];

        if (((int)(NativeSupport.raw(40071, v481))) != 0) {
            if (hd.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x3400610031);
            v481 = v35.intern();
            v37 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(env, 40071, v37);
            if (hd.f != 0) {
                // label LABEL_7:
                hd.f[0] = v481;
                if (((int)(NativeSupport.raw(40072, v480))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x200027001C006D);
                    v480 = v39.intern();
                    v41 = NewGlobalRef(v480);
                    v480 = sub_46EF4360ED20(env, 40072, v41);
                }
                hd.f[1] = v480;
                if (((int)(NativeSupport.raw(40073, v479))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x74001900570062);
                    v479 = v42.intern();
                    v44 = NewGlobalRef(v479);
                    v479 = sub_46EF4360ED20(env, 40073, v44);
                }
                hd.f[2] = v479;
                if (((int)(NativeSupport.raw(40074, v478))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x53003F00590074);
                    v478 = v45.intern();
                    v47 = NewGlobalRef(v478);
                    v478 = sub_46EF4360ED20(env, 40074, v47);
                }
                hd.f[3] = v478;
                if (((int)(NativeSupport.raw(40076, v477))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x4A0061005D0038);
                    v477 = v48.intern();
                    v50 = NewGlobalRef(v477);
                    v477 = sub_46EF4360ED20(env, 40076, v50);
                }
                hd.f[4] = v477;
                if (((int)(NativeSupport.raw(40077, v476))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x5B00100027007B);
                    v476 = v51.intern();
                    v53 = NewGlobalRef(v476);
                    v476 = sub_46EF4360ED20(env, 40077, v53);
                }
                hd.f[5] = v476;
                if (((int)(NativeSupport.raw(40078, v475))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x7B003700660029);
                    v475 = v54.intern();
                    v56 = NewGlobalRef(v475);
                    v475 = sub_46EF4360ED20(env, 40078, v56);
                }
                hd.f[6] = v475;
                if (((int)(NativeSupport.raw(40079, v474))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&4653156);
                    v474 = v57.intern();
                    v59 = NewGlobalRef(v474);
                    v474 = sub_46EF4360ED20(env, 40079, v59);
                }
                hd.f[7] = v474;
                if (((int)(NativeSupport.raw(40080, v473))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x60000E0012000A);
                    v473 = v60.intern();
                    v62 = NewGlobalRef(v473);
                    v473 = sub_46EF4360ED20(env, 40080, v62);
                }
                hd.f[8] = v473;
                hd.f[9] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(40081, v472))) != 0) {
                    if (hd.g != 0) {
                        // goto LABEL_41;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v472 = v63.intern();
                    v65 = NewGlobalRef(v472);
                    v472 = sub_46EF4360ED20(env, 40081, v65);
                    if (hd.g != 0) {
                        // label LABEL_41:
                        hd.g[9] = v472;
                        if (((int)(NativeSupport.raw(40084, v471))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x1E004600760012);
                            v471 = v66.intern();
                            v68 = NewGlobalRef(v471);
                            v471 = sub_46EF4360ED20(env, 40084, v68);
                        }
                        hd.f[10] = v471;
                        if (((int)(NativeSupport.raw(40085, v470))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x5900300070007F);
                            v470 = v69.intern();
                            v71 = NewGlobalRef(v470);
                            v470 = sub_46EF4360ED20(env, 40085, v71);
                        }
                        hd.f[11] = v470;
                        if (((int)(NativeSupport.raw(40088, v469))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x5B005E00270044);
                            v469 = v72.intern();
                            v74 = NewGlobalRef(v469);
                            v469 = sub_46EF4360ED20(env, 40088, v74);
                        }
                        hd.f[12] = v469;
                        hd.f[13] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(40089, v468))) != 0) {
                            if (hd.g != 0) {
                                // label LABEL_60:
                                hd.g[13] = v468;
                                if (((int)(NativeSupport.raw(40090, v467))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x2C001E000E0078);
                                    v467 = v78.intern();
                                    v80 = NewGlobalRef(v467);
                                    v467 = sub_46EF4360ED20(env, 40090, v80);
                                }
                                hd.f[14] = v467;
                                if (((int)(NativeSupport.raw(40092, v466))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x90006007C0069);
                                    v466 = v81.intern();
                                    v83 = NewGlobalRef(v466);
                                    v466 = sub_46EF4360ED20(env, 40092, v83);
                                }
                                hd.f[15] = v466;
                                if (((int)(NativeSupport.raw(40093, v465))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x44006800470052);
                                    v465 = v85.intern();
                                    v87 = NewGlobalRef(v465);
                                    v465 = sub_46EF4360ED20(env, 40093, v87);
                                }
                                hd.f[16] = v465;
                                if (((int)(NativeSupport.raw(40094, v464))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x5A00080046004A);
                                    v464 = v89.intern();
                                    v91 = NewGlobalRef(v464);
                                    v464 = sub_46EF4360ED20(env, 40094, v91);
                                }
                                hd.f[17] = v464;
                                if (((int)(NativeSupport.raw(40095, v463))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v463 = v93.intern();
                                    v95 = NewGlobalRef(v463);
                                    v463 = sub_46EF4360ED20(env, 40095, v95);
                                }
                                hd.f[18] = v463;
                                if (((int)(NativeSupport.raw(40096, v462))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x5A000600060021);
                                    v462 = v97.intern();
                                    v99 = NewGlobalRef(v462);
                                    v462 = sub_46EF4360ED20(env, 40096, v99);
                                }
                                hd.f[19] = v462;
                                hd.f[20] = Double.TYPE;
                                if (((int)(NativeSupport.raw(40099, v461))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v108 = NativeSupport.newString(stack);
                                    v461 = v108.intern();
                                    v110 = NewGlobalRef(v461);
                                    v461 = sub_46EF4360ED20(env, 40099, v110);
                                }
                                if (hd.g != 0) {
                                    hd.g[20] = v461;
                                    if (((int)(NativeSupport.raw(40100, v460))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x2A0001000F007D);
                                        v460 = v112.intern();
                                        v114 = NewGlobalRef(v460);
                                        v460 = sub_46EF4360ED20(env, 40100, v114);
                                    }
                                    hd.f[21] = v460;
                                    if (((int)(NativeSupport.raw(40101, v459))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x750066000D0050);
                                        v459 = v116.intern();
                                        v118 = NewGlobalRef(v459);
                                        v459 = sub_46EF4360ED20(env, 40101, v118);
                                    }
                                    hd.f[22] = v459;
                                    if (((int)(NativeSupport.raw(40103, v458))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x5B0058007D002A);
                                        v458 = v120.intern();
                                        v122 = NewGlobalRef(v458);
                                        v458 = sub_46EF4360ED20(env, 40103, v122);
                                    }
                                    hd.f[23] = v458;
                                    if (((int)(NativeSupport.raw(40104, v457))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x78007C00380044);
                                        v457 = v124.intern();
                                        v126 = NewGlobalRef(v457);
                                        v457 = sub_46EF4360ED20(env, 40104, v126);
                                    }
                                    hd.f[24] = v457;
                                    if (((int)(NativeSupport.raw(40107, v456))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x6700750054003E);
                                        v456 = v128.intern();
                                        v130 = NewGlobalRef(v456);
                                        v456 = sub_46EF4360ED20(env, 40107, v130);
                                    }
                                    hd.f[25] = v456;
                                    if (((int)(NativeSupport.raw(40109, v455))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0x5300060071006C);
                                        v455 = v132.intern();
                                        v134 = NewGlobalRef(v455);
                                        v455 = sub_46EF4360ED20(env, 40109, v134);
                                    }
                                    hd.f[26] = v455;
                                    hd.f[27] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(40110, v454))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v143 = NativeSupport.newString(stack);
                                        v454 = v143.intern();
                                        v145 = NewGlobalRef(v454);
                                        v454 = sub_46EF4360ED20(env, 40110, v145);
                                    }
                                    if (hd.g != 0) {
                                        hd.g[27] = v454;
                                        if (((int)(NativeSupport.raw(40112, v453))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x70005F002B0030);
                                            v453 = v147.intern();
                                            v149 = NewGlobalRef(v453);
                                            v453 = sub_46EF4360ED20(env, 40112, v149);
                                        }
                                        hd.f[28] = v453;
                                        if (((int)(NativeSupport.raw(40115, v452))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0x1C004E00700016);
                                            v452 = v151.intern();
                                            v153 = NewGlobalRef(v452);
                                            v452 = sub_46EF4360ED20(env, 40115, v153);
                                        }
                                        hd.f[29] = v452;
                                        if (((int)(NativeSupport.raw(40116, v451))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x4300100011001B);
                                            v451 = v155.intern();
                                            v157 = NewGlobalRef(v451);
                                            v451 = sub_46EF4360ED20(env, 40116, v157);
                                        }
                                        hd.f[30] = v451;
                                        if (((int)(NativeSupport.raw(40117, v450))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x63000C00780059);
                                            v450 = v159.intern();
                                            v161 = NewGlobalRef(v450);
                                            v450 = sub_46EF4360ED20(env, 40117, v161);
                                        }
                                        hd.f[31] = v450;
                                        if (((int)(NativeSupport.raw(40119, v449))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v163 = NativeSupport.newString(&0x6D0015004D0079);
                                            v449 = v163.intern();
                                            v165 = NewGlobalRef(v449);
                                            v449 = sub_46EF4360ED20(env, 40119, v165);
                                        }
                                        hd.f[32] = v449;
                                        if (((int)(NativeSupport.raw(40120, v448))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v167 = NativeSupport.newString(&0x7C00520068006A);
                                            v448 = v167.intern();
                                            v169 = NewGlobalRef(v448);
                                            v448 = sub_46EF4360ED20(env, 40120, v169);
                                        }
                                        hd.f[33] = v448;
                                        if (((int)(NativeSupport.raw(40121, v447))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v171 = NativeSupport.newString(&5898263);
                                            v447 = v171.intern();
                                            v173 = NewGlobalRef(v447);
                                            v447 = sub_46EF4360ED20(env, 40121, v173);
                                        }
                                        hd.f[34] = v447;
                                        if (((int)(NativeSupport.raw(40122, v446))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v175 = NativeSupport.newString(&0xB007A00080022);
                                            v446 = v175.intern();
                                            v177 = NewGlobalRef(v446);
                                            v446 = sub_46EF4360ED20(env, 40122, v177);
                                        }
                                        hd.f[35] = v446;
                                        hd.f[36] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(40123, v445))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v186 = NativeSupport.newString(stack);
                                            v445 = v186.intern();
                                            v188 = NewGlobalRef(v445);
                                            v445 = sub_46EF4360ED20(env, 40123, v188);
                                        }
                                        if (hd.g != 0) {
                                            hd.g[36] = v445;
                                            if (((int)(NativeSupport.raw(40124, v444))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v190 = NativeSupport.newString(&0xD0049007F0051);
                                                v444 = v190.intern();
                                                v192 = NewGlobalRef(v444);
                                                v444 = sub_46EF4360ED20(env, 40124, v192);
                                            }
                                            hd.f[37] = v444;
                                            if (((int)(NativeSupport.raw(40125, v443))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v194 = NativeSupport.newString(&0x22003E0068006B);
                                                v443 = v194.intern();
                                                v196 = NewGlobalRef(v443);
                                                v443 = sub_46EF4360ED20(env, 40125, v196);
                                            }
                                            hd.f[38] = v443;
                                            if (((int)(NativeSupport.raw(40126, v442))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v198 = NativeSupport.newString(&0x3A005100370066);
                                                v442 = v198.intern();
                                                v200 = NewGlobalRef(v442);
                                                v442 = sub_46EF4360ED20(env, 40126, v200);
                                            }
                                            hd.f[39] = v442;
                                            if (((int)(NativeSupport.raw(40127, v441))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(&0x6E000200530015);
                                                v441 = v202.intern();
                                                v204 = NewGlobalRef(v441);
                                                v441 = sub_46EF4360ED20(env, 40127, v204);
                                            }
                                            hd.f[40] = v441;
                                            if (((int)(NativeSupport.raw(40128, v440))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v206 = NativeSupport.newString(&0x33005F00760021);
                                                v440 = v206.intern();
                                                v208 = NewGlobalRef(v440);
                                                v440 = sub_46EF4360ED20(env, 40128, v208);
                                            }
                                            hd.f[41] = v440;
                                            if (((int)(NativeSupport.raw(40129, v439))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v210 = NativeSupport.newString(stack);
                                                v439 = v210.intern();
                                                v212 = NewGlobalRef(v439);
                                                v439 = sub_46EF4360ED20(env, 40129, v212);
                                            }
                                            hd.f[42] = v439;
                                            if (((int)(NativeSupport.raw(40132, v438))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v214 = NativeSupport.newString(stack);
                                                v438 = v214.intern();
                                                v216 = NewGlobalRef(v438);
                                                v438 = sub_46EF4360ED20(env, 40132, v216);
                                            }
                                            hd.f[43] = v438;
                                            if (((int)(NativeSupport.raw(40134, v437))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v218 = NativeSupport.newString(stack);
                                                v437 = v218.intern();
                                                v220 = NewGlobalRef(v437);
                                                v437 = sub_46EF4360ED20(env, 40134, v220);
                                            }
                                            hd.f[44] = v437;
                                            if (((int)(NativeSupport.raw(40135, v436))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v222 = NativeSupport.newString(stack);
                                                v436 = v222.intern();
                                                v224 = NewGlobalRef(v436);
                                                v436 = sub_46EF4360ED20(env, 40135, v224);
                                            }
                                            hd.f[45] = v436;
                                            if (((int)(NativeSupport.raw(40136, v435))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v226 = NativeSupport.newString(stack);
                                                v435 = v226.intern();
                                                v228 = NewGlobalRef(v435);
                                                v435 = sub_46EF4360ED20(env, 40136, v228);
                                            }
                                            hd.f[46] = v435;
                                            if (((int)(NativeSupport.raw(40137, v434))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(stack);
                                                v434 = v230.intern();
                                                v232 = NewGlobalRef(v434);
                                                v434 = sub_46EF4360ED20(env, 40137, v232);
                                            }
                                            hd.f[47] = v434;
                                            if (((int)(NativeSupport.raw(40138, v433))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v234 = NativeSupport.newString(stack);
                                                v433 = v234.intern();
                                                v236 = NewGlobalRef(v433);
                                                v433 = sub_46EF4360ED20(env, 40138, v236);
                                            }
                                            hd.f[48] = v433;
                                            if (((int)(NativeSupport.raw(40140, v432))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v238 = NativeSupport.newString(stack);
                                                v432 = v238.intern();
                                                v240 = NewGlobalRef(v432);
                                                v432 = sub_46EF4360ED20(env, 40140, v240);
                                            }
                                            hd.f[49] = v432;
                                            if (((int)(NativeSupport.raw(40143, v431))) != 0) {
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
                                                v242 = NativeSupport.newString(stack);
                                                v431 = v242.intern();
                                                v244 = NewGlobalRef(v431);
                                                v431 = sub_46EF4360ED20(env, 40143, v244);
                                            }
                                            hd.f[50] = v431;
                                            if (((int)(NativeSupport.raw(40147, v430))) != 0) {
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
                                                v430 = v246.intern();
                                                v248 = NewGlobalRef(v430);
                                                v430 = sub_46EF4360ED20(env, 40147, v248);
                                            }
                                            hd.f[51] = v430;
                                            if (((int)(NativeSupport.raw(40149, v429))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v250 = NativeSupport.newString(stack);
                                                v429 = v250.intern();
                                                v252 = NewGlobalRef(v429);
                                                v429 = sub_46EF4360ED20(env, 40149, v252);
                                            }
                                            hd.f[52] = v429;
                                            if (((int)(NativeSupport.raw(40150, v428))) != 0) {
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
                                                v254 = NativeSupport.newString(stack);
                                                v428 = v254.intern();
                                                v256 = NewGlobalRef(v428);
                                                v428 = sub_46EF4360ED20(env, 40150, v256);
                                            }
                                            hd.f[53] = v428;
                                            if (((int)(NativeSupport.raw(40151, v427))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v258 = NativeSupport.newString(stack);
                                                v427 = v258.intern();
                                                v260 = NewGlobalRef(v427);
                                                v427 = sub_46EF4360ED20(env, 40151, v260);
                                            }
                                            hd.f[54] = v427;
                                            if (((int)(NativeSupport.raw(40153, v426))) != 0) {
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
                                                v262 = NativeSupport.newString(stack);
                                                v426 = v262.intern();
                                                v264 = NewGlobalRef(v426);
                                                v426 = sub_46EF4360ED20(env, 40153, v264);
                                            }
                                            hd.f[55] = v426;
                                            if (((int)(NativeSupport.raw(40155, v425))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v266 = NativeSupport.newString(stack);
                                                v425 = v266.intern();
                                                v268 = NewGlobalRef(v425);
                                                v425 = sub_46EF4360ED20(env, 40155, v268);
                                            }
                                            hd.f[56] = v425;
                                            if (((int)(NativeSupport.raw(40156, v424))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v270 = NativeSupport.newString(stack);
                                                v424 = v270.intern();
                                                v272 = NewGlobalRef(v424);
                                                v424 = sub_46EF4360ED20(env, 40156, v272);
                                            }
                                            hd.f[57] = v424;
                                            if (((int)(NativeSupport.raw(40158, v423))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v274 = NativeSupport.newString(stack);
                                                v423 = v274.intern();
                                                v276 = NewGlobalRef(v423);
                                                v423 = sub_46EF4360ED20(env, 40158, v276);
                                            }
                                            hd.f[58] = v423;
                                            if (((int)(NativeSupport.raw(40159, v422))) != 0) {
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
                                                v278 = NativeSupport.newString(&0x150032004E004E);
                                                v422 = v278.intern();
                                                v280 = NewGlobalRef(v422);
                                                v422 = sub_46EF4360ED20(env, 40159, v280);
                                            }
                                            hd.f[59] = v422;
                                            if (((int)(NativeSupport.raw(40160, v421))) != 0) {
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
                                                v282 = NativeSupport.newString(stack);
                                                v421 = v282.intern();
                                                v284 = NewGlobalRef(v421);
                                                v421 = sub_46EF4360ED20(env, 40160, v284);
                                            }
                                            hd.f[60] = v421;
                                            if (((int)(NativeSupport.raw(40163, v420))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v286 = NativeSupport.newString(stack);
                                                v420 = v286.intern();
                                                v288 = NewGlobalRef(v420);
                                                v420 = sub_46EF4360ED20(env, 40163, v288);
                                            }
                                            hd.f[61] = v420;
                                            if (((int)(NativeSupport.raw(40164, v419))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v419 = v290.intern();
                                                v292 = NewGlobalRef(v419);
                                                v419 = sub_46EF4360ED20(env, 40164, v292);
                                            }
                                            hd.f[62] = v419;
                                            if (((int)(NativeSupport.raw(40165, v418))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v294 = NativeSupport.newString(stack);
                                                v418 = v294.intern();
                                                v296 = NewGlobalRef(v418);
                                                v418 = sub_46EF4360ED20(env, 40165, v296);
                                            }
                                            hd.f[63] = v418;
                                            if (((int)(NativeSupport.raw(40167, v417))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v298 = NativeSupport.newString(stack);
                                                v417 = v298.intern();
                                                v300 = NewGlobalRef(v417);
                                                v417 = sub_46EF4360ED20(env, 40167, v300);
                                            }
                                            hd.f[64] = v417;
                                            if (((int)(NativeSupport.raw(40168, v416))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v416 = v302.intern();
                                                v304 = NewGlobalRef(v416);
                                                v416 = sub_46EF4360ED20(env, 40168, v304);
                                            }
                                            hd.f[65] = v416;
                                            if (((int)(NativeSupport.raw(40172, v415))) != 0) {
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
                                                v306 = NativeSupport.newString(&0x64004C00570078);
                                                v415 = v306.intern();
                                                v308 = NewGlobalRef(v415);
                                                v415 = sub_46EF4360ED20(env, 40172, v308);
                                            }
                                            hd.f[66] = v415;
                                            if (((int)(NativeSupport.raw(40176, v414))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v310 = NativeSupport.newString(stack);
                                                v414 = v310.intern();
                                                v312 = NewGlobalRef(v414);
                                                v414 = sub_46EF4360ED20(env, 40176, v312);
                                            }
                                            hd.f[67] = v414;
                                            if (((int)(NativeSupport.raw(40178, v413))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v314 = NativeSupport.newString(stack);
                                                v413 = v314.intern();
                                                v316 = NewGlobalRef(v413);
                                                v413 = sub_46EF4360ED20(env, 40178, v316);
                                            }
                                            hd.f[68] = v413;
                                            if (((int)(NativeSupport.raw(40180, v412))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v318 = NativeSupport.newString(stack);
                                                v412 = v318.intern();
                                                v320 = NewGlobalRef(v412);
                                                v412 = sub_46EF4360ED20(env, 40180, v320);
                                            }
                                            hd.f[69] = v412;
                                            if (((int)(NativeSupport.raw(40182, v411))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v322 = NativeSupport.newString(stack);
                                                v411 = v322.intern();
                                                v324 = NewGlobalRef(v411);
                                                v411 = sub_46EF4360ED20(env, 40182, v324);
                                            }
                                            hd.f[70] = v411;
                                            if (((int)(NativeSupport.raw(40184, v410))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v326 = NativeSupport.newString(stack);
                                                v410 = v326.intern();
                                                v328 = NewGlobalRef(v410);
                                                v410 = sub_46EF4360ED20(env, 40184, v328);
                                            }
                                            hd.f[71] = v410;
                                            if (((int)(NativeSupport.raw(40186, v409))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v330 = NativeSupport.newString(stack);
                                                v409 = v330.intern();
                                                v332 = NewGlobalRef(v409);
                                                v409 = sub_46EF4360ED20(env, 40186, v332);
                                            }
                                            hd.f[72] = v409;
                                            if (((int)(NativeSupport.raw(40188, v408))) != 0) {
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
                                                v408 = v334.intern();
                                                v336 = NewGlobalRef(v408);
                                                v408 = sub_46EF4360ED20(env, 40188, v336);
                                            }
                                            hd.f[73] = v408;
                                            if (((int)(NativeSupport.raw(40192, v407))) != 0) {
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
                                                v338 = NativeSupport.newString(&0x13003D004F003A);
                                                v407 = v338.intern();
                                                v340 = NewGlobalRef(v407);
                                                v407 = sub_46EF4360ED20(env, 40192, v340);
                                            }
                                            hd.f[74] = v407;
                                            if (((int)(NativeSupport.raw(40197, v406))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v342 = NativeSupport.newString(stack);
                                                v406 = v342.intern();
                                                v344 = NewGlobalRef(v406);
                                                v406 = sub_46EF4360ED20(env, 40197, v344);
                                            }
                                            hd.f[75] = v406;
                                            if (((int)(NativeSupport.raw(40203, v405))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v346 = NativeSupport.newString(stack);
                                                v405 = v346.intern();
                                                v348 = NewGlobalRef(v405);
                                                v405 = sub_46EF4360ED20(env, 40203, v348);
                                            }
                                            hd.f[76] = v405;
                                            if (((int)(NativeSupport.raw(40206, v404))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v350 = NativeSupport.newString(stack);
                                                v404 = v350.intern();
                                                v352 = NewGlobalRef(v404);
                                                v404 = sub_46EF4360ED20(env, 40206, v352);
                                            }
                                            hd.f[77] = v404;
                                            if (((int)(NativeSupport.raw(40209, v403))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v354 = NativeSupport.newString(stack);
                                                v403 = v354.intern();
                                                v356 = NewGlobalRef(v403);
                                                v403 = sub_46EF4360ED20(env, 40209, v356);
                                            }
                                            hd.f[78] = v403;
                                            if (((int)(NativeSupport.raw(40212, v402))) != 0) {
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
                                                v358 = NativeSupport.newString(&0x43001A00760033);
                                                v402 = v358.intern();
                                                v360 = NewGlobalRef(v402);
                                                v402 = sub_46EF4360ED20(env, 40212, v360);
                                            }
                                            hd.f[79] = v402;
                                            if (((int)(NativeSupport.raw(40215, v401))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v362 = NativeSupport.newString(stack);
                                                v401 = v362.intern();
                                                v364 = NewGlobalRef(v401);
                                                v401 = sub_46EF4360ED20(env, 40215, v364);
                                            }
                                            hd.f[80] = v401;
                                            if (((int)(NativeSupport.raw(40218, v400))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v366 = NativeSupport.newString(stack);
                                                v400 = v366.intern();
                                                v368 = NewGlobalRef(v400);
                                                v400 = sub_46EF4360ED20(env, 40218, v368);
                                            }
                                            hd.f[81] = v400;
                                            if (((int)(NativeSupport.raw(40221, v399))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v370 = NativeSupport.newString(stack);
                                                v399 = v370.intern();
                                                v372 = NewGlobalRef(v399);
                                                v399 = sub_46EF4360ED20(env, 40221, v372);
                                            }
                                            hd.f[82] = v399;
                                            if (((int)(NativeSupport.raw(40223, v398))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v374 = NativeSupport.newString(stack);
                                                v398 = v374.intern();
                                                v376 = NewGlobalRef(v398);
                                                v398 = sub_46EF4360ED20(env, 40223, v376);
                                            }
                                            hd.f[83] = v398;
                                            if (((int)(NativeSupport.raw(40225, v397))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v378 = NativeSupport.newString(stack);
                                                v397 = v378.intern();
                                                v380 = NewGlobalRef(v397);
                                                v397 = sub_46EF4360ED20(env, 40225, v380);
                                            }
                                            hd.f[84] = v397;
                                            if (((int)(NativeSupport.raw(40228, v396))) != 0) {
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
                                                v382 = NativeSupport.newString(&0x31007400690015);
                                                v396 = v382.intern();
                                                v384 = NewGlobalRef(v396);
                                                v396 = sub_46EF4360ED20(env, 40228, v384);
                                            }
                                            hd.f[85] = v396;
                                            if (((int)(NativeSupport.raw(40229, v395))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v386 = NativeSupport.newString(stack);
                                                v395 = v386.intern();
                                                v388 = NewGlobalRef(v395);
                                                v395 = sub_46EF4360ED20(env, 40229, v388);
                                            }
                                            hd.f[86] = v395;
                                            if (((int)(NativeSupport.raw(40235, v394))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v390 = NativeSupport.newString(stack);
                                                v394 = v390.intern();
                                                v392 = NewGlobalRef(v394);
                                                v394 = sub_46EF4360ED20(env, 40235, v392);
                                            }
                                            hd.f[87] = v394;
                                            return;
                                        }
        }
        }
                                // label LABEL_312:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v75 = NativeSupport.newString(stack);
                            v468 = v75.intern();
                            v77 = NewGlobalRef(v468);
                            v468 = sub_46EF4360ED20(env, 40089, v77);
                            if (hd.g != 0) {
                                // goto LABEL_60;
                            }
                        }
                        // goto LABEL_312;
                    }
                }
                // goto LABEL_312;
            }
        }
        // goto LABEL_312;
    }

    // native EA: 0x46ef39cfcb00  ((JJ)Ljava/lang/Class;)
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

        v53 = hd.a(arg0);
        v54 = v53;
        if (hd.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hd.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hd.f[0] == 0) || (v15 = hd.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hd.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hd.class == 0) {
            // goto LABEL_41;
        }
        if (hd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hd.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hd.class, hd.g);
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
        if (hd.class == 0) {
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
        if (hd.class == 0) {
            // goto LABEL_41;
        }
        if (hd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hd.class, hd.f);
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

    // native EA: 0x46ef39cfd2e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39cfd760  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hd.class == 0) {
            // goto LABEL_4;
        }
        if (hd.a == 0) {
            // goto LABEL_4;
        }
        v30 = hd.a(arg0);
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
                if (hd.class == 0) {
                    // goto LABEL_4;
                }
                if (hd.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hd.b(v30);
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

    // native EA: 0x46ef39cfdb40  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hd.class == 0) {
            // goto LABEL_4;
        }
        if (hd.a == 0) {
            // goto LABEL_4;
        }
        v150 = hd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hd.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hd.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hd.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hd.f[0] != 0) {
            v16 = hd.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hd.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hd.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hd.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hd.g[0] != 0) {
                        v150 = hd.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hd.g[0] != 0) {
                            v150 = hd.g[0].substring(v151);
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
                            if (hd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hd.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hd.b(v150);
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
                            if (hd.g[0] != 0) {
                                v150 = hd.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hd.g[0] != 0) {
                                    v150 = hd.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hd.g[0] != 0) {
                                        v150 = hd.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hd.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hd.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hd.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hd.f == 0) {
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
                                                if (hd.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hd.f[(int)v151] = v124;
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
                                                        if (hd.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hd.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hd.b(v150);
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
                                            if (hd.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hd.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(40083, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 40083, v94);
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
                                                if (((int)(NativeSupport.raw(40087, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 40087, v148);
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
                                            if (hd.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hd.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hd.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hd.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hd.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hd.b(&0xA82AA7105910E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hd.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hd.class == 0) {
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
        v108 = hd.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hd.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hd.f[0].getKey();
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

    // native EA: 0x46ef39cffb20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39d002a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hd.class == 0) {
            // goto LABEL_4;
        }
        if (hd.a == 0) {
            // goto LABEL_4;
        }
        v37 = hd.a(arg0);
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
                if (hd.class == 0) {
                    // goto LABEL_4;
                }
                if (hd.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hd.b(v37);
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

    // native EA: 0x46ef39d00700  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hd.class == 0) {
            // goto LABEL_4;
        }
        if (hd.a == 0) {
            // goto LABEL_4;
        }
        v315 = hd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hd.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hd.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hd.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hd.f[0] == 0) || (v16 = hd.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hd.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hd.f[0] != 0) {
                v315 = hd.f[0].getKey();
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
        if (hd.class == 0) {
            // goto LABEL_4;
        }
        if (hd.b == 0) {
            // goto LABEL_4;
        }
        v315 = hd.b(v315);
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
                if (hd.class == 0) {
                    // goto LABEL_4;
                }
                if (hd.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hd.b(v315);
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
        if (hd.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hd.a == 0) {
                // goto LABEL_4;
            }
            v315 = hd.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(40106, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 40106, v105);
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
                v315 = hd.b(&0xA82AA7105910E);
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
                            if (hd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hd.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hd.b(v315);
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
                        if (hd.f == 0) {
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
                        if (hd.f == 0) {
                            // goto LABEL_289;
                        }
                        hd.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(40111, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 40111, v172);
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
                        if (((int)(NativeSupport.raw(40114, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 40114, v197);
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
                        if (hd.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hd.f[0].getName();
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
                        if (hd.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hd.f[0].getName();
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
                                if (((int)(NativeSupport.raw(40118, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 40118, v223);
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
                        if (hd.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hd.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hd.b(&0xA82AA7105910E);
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
            if (hd.class == 0) {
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

    // native EA: 0x46ef39d03c20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 203) {
            if ((((int)v138) != 73) && (((int)v138) != 120)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 235) || (((int)v138) == 204)) {
            // label LABEL_11:
            if (hd.class == 0) {
                // goto LABEL_22;
            }
            if (hd.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (hd.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, hd.class, hd.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (hd.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, hd.class, hd.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (hd.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, hd.class, hd.a, arg4);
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
                        case 73:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 120:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 204:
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
        if (hd.class == 0) {
            // goto LABEL_22;
        }
        if (hd.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hd.class, hd.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (hd.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, hd.class, hd.f);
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
        if (hd.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, hd.class, hd.a, arg4);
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
                                if (v138 == 230) {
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
        if (((int)(NativeSupport.raw(40139, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 40139, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(40142, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 40142, v110);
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
        if (((int)(NativeSupport.raw(40144, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 40144, v113);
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

    // native EA: 0x46ef39d05a40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hd.a(arg0);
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

    // native EA: 0x46ef39d060c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hd.class == 0) {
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
        if (hd.class == 0) {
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
        if (((int)(NativeSupport.raw(40130, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 40130, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(40131, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 40131, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(40133, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 40133, v79);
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
            super.<init>(v86, hd.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39d07270  (()V)
    // lift confidence: low
    private static void _fbcd4f210af31cea0a07322c978992bc() {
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
            Object[] v281 = new Object[47];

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
        if (odd.nA == 0) {
            // goto LABEL_4;
        }
        v218 = odd.nA(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hd.class == 0) {
            // goto LABEL_4;
        }
        if (hd.a == 0) {
            // goto LABEL_4;
        }
        hd.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 88;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hd.f == 0) {
            // goto LABEL_4;
        }
        hd.f = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 88;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hd.g == 0) {
            // goto LABEL_4;
        }
        hd.g = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hd.a == 0) {
            // goto LABEL_4;
        }
        hd.a();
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
        if (hd.class == 0) {
            // goto LABEL_4;
        }
        if (hd.d == 0) {
            // goto LABEL_4;
        }
        hd.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hd.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hd.a ^ 0x7616FBB9D19B;
        if (((int)(NativeSupport.raw(40141, v244))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 40141, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(40145, v243))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 40145, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(hd.a);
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
            v218 = 21;
            v71 = new long[21];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(40146, v242))) != 0) {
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
                v73 = sub_46EF4360ED20(env, 40146, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(40152, v241))) != 0) {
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
                v85 = sub_46EF4360ED20(env, 40152, v88);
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
                                                                if (((int)(NativeSupport.raw(40154, v240))) != 0) {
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
                                                                    v167 = sub_46EF4360ED20(env, 40154, v174);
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
                                                                    hd.b = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        hd.c = v211;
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
                                                            if (((int)(NativeSupport.raw(40157, v239))) != 0) {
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
                                                                v177 = sub_46EF4360ED20(env, 40157, v180);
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
