package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/H5
public class H5 {

    private static int x; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public H5() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39731010  ((I)La/C01;)
    // lift confidence: low
    public static C01 Y(int arg0) {
            long v7;

        v7 = new C01();
        if (v7 != 0) {
            super.<init>(arg0);
        }
            return v7 = new C01();
    }

    // native EA: 0x46ef397310f0  ((Z)La/C01;)
    // lift confidence: low
    public static C01 V(boolean arg0) {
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
            long v39;
            long v40;
            long v46;
            long v47;
            long v53;
            long v55;
            long v57;
            long v59;
            long v65;
            long v66;
            long v70;
            long v73;
            long v74;
            long v76;
            long v78;
            long v85;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v112;
            long v113;
            long v116;
            long v117;
            long v119;
            long v121;
            long v122;
            long v128;
            long v129;
            long v133;
            long v135;
            long v136;
            long v138;
            long v139;
            long v146;
            long v148;
            long v154;
            long v156;
            long v162;
            long v165;
            long v167;
            long v173;
            long v175;
            long v178;
            long v182;
            long v184;
            long v190;
            long v191;
            long v196;
            long v198;
            long v201;
            long v202;
            long v205;
            long v210;
            long v211;
            long v215;
            long v216;
            long v219;
            long v221;
            long v228;
            long v233;
            long v242;
            long v244;
            long v250;
            long v255;
            long v256;
            long v262;
            long v263;
            long v265;
            long v267;
            long v269;
            long v275;
            long v276;
            long v280;
            long v282;
            long v284;
            long v285;
            long v292;
            long v294;
            long v298;
            long v303;
            long v305;
            long v308;
            long v310;
            long v311;
            long v316;
            long v318;
            long v324;
            long v325;
            long v329;
            long v331;
            long v333;
            long v340;
            long v348;
            long v354;
            long v357;
            long v359;
            long v360;
            long v365;
            long v367;
            long v373;
            long v374;
            long v378;
            long v384;
            long v386;
            long v387;
            long v389;
            long v392;
            long v393;
            long v397;
            long v399;
            long v406;
            long v411;
            long v420;
            long v422;
            long v428;
            long v431;
            long v432;
            long v439;
            long v441;
            long v445;
            long v449;
            long v451;
            long v454;
            long v456;
            long v462;
            long v464;
            long v471;
            long v476;
            long v481;
            long v484;
            long v486;
            long v492;
            long v494;
            long v500;
            long v504;
            long v510;
            long v527;
            long v529;
            long v536;
            long v541;
            long v547;
            long v550;
            long v552;
            long v553;
            long v558;
            long v560;
            long v562;
            long v569;
            long v574;
            long v581;
            long v584;
            long v586;
            long v587;
            long v592;
            long v594;
            long v597;
            long v603;
            long v605;
            long v610;
            long v615;
            long v621;
            long v626;
            long v631;
            long v634;
            long v635;
            long v636;
            long v637;
            long v638;
            long v639;
            long v640;
            long v644;
            long v646;
            long v647;
            long v652;
            long v653;
            long v655;
            long v656;

        v8 = H5.a ^ 0x3A1E6945DC4D;
        if (((int)(NativeSupport.raw(81575, v646))) == 0) {
            v76 = Object.lookup();
            return null;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v85 = MethodType.methodType();
            v76.findStatic();
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v76;
            v104[1] = "\u00eb";
            v104[2] = v102;
            v646 = InternalUtil.invokeMethodHandle();
            v646 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v646);
            v646 = sub_46EF4360ED20(a1, 81575, v110);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v647 = v20.intValue();
        if (((int)(NativeSupport.raw(81577, v646))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_97;
        }
        if (lookup == 0) {
            // goto LABEL_97;
        }
        v112 = Object.lookup();
        // goto LABEL_97;
        v138 = env;
        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
        v138 = env;
        NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
        v138 = env;
        NativeSupport.raw(a1, v139, 1, String.class);
        v138 = env;
        NativeSupport.raw(a1, v139, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_97;
        }
        v146 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        // goto LABEL_97;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_97;
        }
        v148 = env;
        if (self.findStatic == 0) {
            v113 = NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        NativeSupport.raw(a1, aBxes);
        v112.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Boolean.class == 0) {
            // goto LABEL_97;
        }
        v154 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_332;
        }
        v656 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v138 = env;
        if (Class.class == 0) {
            // goto LABEL_148;
        }
        v156 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        v154 = env;
        if (Long.TYPE == 0) {
            // label LABEL_332:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v156[0] = v162;
        v156[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_97;
        }
        v165 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v138 = env;
        v167 = NativeSupport.raw(a1, 3, Object.class, 0, v156, v146);
        v167[0] = v112;
        v167[1] = "\u00eb";
        v167[2] = v165;
        if (InternalUtil.class == 0) {
            // goto LABEL_97;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_97;
        }
        v646 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_97;
        }
        v646 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v173 = NewGlobalRef(v646);
        v646 = sub_46EF4360ED20(a1, 81577, v173);
        // label LABEL_18:
        v24 = env;
        if (Object.class == 0) {
            v117 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v25 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_101;
        }
        v31 = Long.valueOf();
        v25[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v32 = Long.valueOf();
        v25[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        // label LABEL_101:
        v117 = NativeSupport.exceptionOccurred();
        // label LABEL_103:
        v119 = env;
        if (MatchException.class == 0) {
            // goto LABEL_384;
        }
        if ((NativeSupport.raw(a1, v117, MatchException.class)) == 0) {
            // goto LABEL_385;
        }
        // goto LABEL_105;
        v36 = v34.method();
        v647 = (int)(v36.booleanValue());
        if (v647 != 0) {
            if (((int)v647) == 0) {
                return null;
            }
            // goto LABEL_33;
        }
        if (((int)v647) == 0) {
            // label LABEL_33:
            if (((int)(NativeSupport.raw(81597, v646))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_336;
                }
                if (lookup == 0) {
                    // goto LABEL_336;
                }
                v386 = Object.lookup();
                // goto LABEL_336;
                v431 = env;
                if (Class.class == 0) {
                    // goto LABEL_560;
                }
                v432 = NativeSupport.raw(a1, 3, Class.class, 0);
                v431 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_560;
                }
                NativeSupport.raw(a1, v432, 0, MethodHandles.Lookup.class);
                v431 = env;
                if (String.class == 0) {
                    // goto LABEL_560;
                }
                NativeSupport.raw(a1, v432, 1, String.class);
                v431 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_560;
                }
                NativeSupport.raw(a1, v432, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_336;
                }
                v439 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                // goto LABEL_336;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_336;
                }
                v441 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_561;
                }
                v634 = NativeSupport.raw(a1, aBxes);
                v386.findStatic();
                // goto LABEL_336;
                v431 = env;
                if (Class.class == 0) {
                    // goto LABEL_560;
                }
                v445 = NativeSupport.raw(a1, 2, Class.class, 0, v634, v439);
                if (Long.class == 0) {
                    // goto LABEL_336;
                }
                v449 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_473;
                }
                v451 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v445[0] = v451;
                v445[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_336;
                }
                v454 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                v431 = env;
                if (Object.class == 0) {
                    // goto LABEL_560;
                }
                v456 = NativeSupport.raw(a1, 3, Object.class, 0, v445);
                v456[0] = v386;
                v456[1] = "\u00eb";
                v456[2] = v454;
                if (InternalUtil.class == 0) {
                    // goto LABEL_336;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_336;
                }
                v646 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_336;
                }
                v646 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                v462 = NewGlobalRef(v646);
                v646 = sub_46EF4360ED20(a1, 81597, v462);
            }
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_352;
            }
            v40 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_66;
            }
            v46 = Long.valueOf();
            v40[0] = v46;
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            v47 = Long.valueOf();
            v40[1] = v47;
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_66;
            }
            v53 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            if (((int)(NativeSupport.raw(81600, v646))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_336;
                }
                if (lookup == 0) {
                    // goto LABEL_336;
                }
                v504 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_336;
                }
                v449 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_473;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v431 = env;
                if (Class.class == 0) {
                    // goto LABEL_560;
                }
                v510 = NativeSupport.raw(a1, 1, Class.class, 0);
                v431 = env;
                if (Object.class == 0) {
                    // goto LABEL_560;
                }
                NativeSupport.raw(a1, v510, 0, Object.class);
                if (MethodType.class == 0) {
                    // goto LABEL_336;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_336;
                }
                v656 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                if (CFi.class == 0) {
                    // goto LABEL_336;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_336;
                }
                v387 = env;
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // goto LABEL_337;
                }
                v653 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v431 = env;
                if (Class.class == 0) {
                    // goto LABEL_560;
                }
                v652 = NativeSupport.raw(a1, 1, Class.class, 0);
                v431 = env;
                if (Pg.class == 0) {
                    // goto LABEL_560;
                }
                NativeSupport.raw(a1, v652, 0, Pg.class);
                if (MethodType.class == 0) {
                    // goto LABEL_336;
                }
                v636 = (int)(((int)(v652 >>> 32)) >>> 32);
                v653 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                v441 = env;
                if (H5.class == 0) {
                    // goto LABEL_561;
                }
                v644 = NativeSupport.raw(a1, "N");
                v636 = 6;
                v655 = MethodHandleNatives.linkMethodHandleConstant();
                v449 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_473;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v431 = env;
                if (Class.class == 0) {
                    // goto LABEL_560;
                }
                v594 = NativeSupport.raw(a1, 1, Class.class, 0, v636, CFi.class, v644, v653);
                v594[0] = Pg.class;
                if (MethodType.class == 0) {
                    // goto LABEL_336;
                }
                v653 = MethodType.methodType();
                // goto LABEL_336;
                v431 = env;
                if (Class.class == 0) {
                    // goto LABEL_560;
                }
                v597 = NativeSupport.raw(a1, 6, Class.class, 0, v594);
                v431 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_560;
                }
                NativeSupport.raw(a1, v597, 0, MethodHandles.Lookup.class);
                v431 = env;
                if (String.class == 0) {
                    // goto LABEL_560;
                }
                NativeSupport.raw(a1, v597, 1, String.class);
                v431 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_560;
                }
                NativeSupport.raw(a1, v597, 2, MethodType.class);
                v597[3] = MethodType.class;
                v431 = env;
                // label LABEL_560:
                v389 = NativeSupport.raw(a1);
                // goto LABEL_338;
                NativeSupport.raw(a1, v597, 5, v603);
                v605 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                // goto LABEL_336;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_336;
                }
                v441 = env;
                if (self.findStatic == 0) {
                    // label LABEL_561:
                    v389 = NativeSupport.raw(a1);
                    // label LABEL_338:
                    v116 = env;
                    if ((NativeSupport.raw(a1, v389, MatchException.class)) != 0) {
                        // label LABEL_355:
                        if (((int)(NativeSupport.raw(81606, v646))) != 0) {
                            // label LABEL_173:
                            v205 = new Object[3];
                            v205[0] = v389;
                            v210 = Long.valueOf();
                            v205[1] = v210;
                            v211 = Long.valueOf();
                            v205[2] = v211;
                            v215 = InternalUtil.invokeSpread();
                            if (v215 == 0) {
                                return null;
                            }
                            v216 = env;
                            // label LABEL_386:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        v397 = Object.lookup();
                        return null;
                        v399 = new Class[3];
                        v399[0] = MethodHandles.Lookup.class;
                        v399[1] = String.class;
                        v399[2] = MethodType.class;
                        v406 = MethodType.methodType();
                        return null;
                        v397.findStatic();
                        return null;
                        v411 = new Class[3];
                        v411[0] = Object.class;
                        v411[1] = Long.TYPE;
                        v411[2] = Long.TYPE;
                        v420 = MethodType.methodType();
                        v422 = new Object[3];
                        v422[0] = v397;
                        v422[1] = "\u00eb";
                        v422[2] = v420;
                        v646 = InternalUtil.invokeMethodHandle();
                        v646 = InternalUtil.spreadOf();
                        v250 = NewGlobalRef(v646);
                        // label LABEL_212:
                        v646 = sub_46EF4360ED20(a1, 81606, v250);
                        // goto LABEL_173;
                    }
                    // label LABEL_393:
                    Throw(v389);
                    return null;
                    // label LABEL_392:
                    NativeSupport.raw(a1);
                    // goto LABEL_393;
                }
                v639 = NativeSupport.raw(a1, "metafactory");
                v652 = v504.findStatic();
                // goto LABEL_336;
                v431 = env;
                if (Class.class == 0) {
                    // goto LABEL_560;
                }
                v640 = NativeSupport.raw(a1, 0, Class.class, 0, v639, v605);
                v610 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                v431 = env;
                if (Object.class == 0) {
                    // goto LABEL_560;
                }
                v615 = NativeSupport.raw(a1, 6, Object.class, 0, v640);
                v615[0] = v504;
                v615[1] = "test";
                v615[2] = v610;
                v615[3] = v656;
                v615[4] = v655;
                v615[5] = v653;
                if (InternalUtil.class == 0) {
                    // goto LABEL_336;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_336;
                }
                v646 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_336;
                }
                v646 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                v621 = NewGlobalRef(v646);
                v646 = sub_46EF4360ED20(a1, 81600, v621);
            }
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_352;
            }
            v55 = NativeSupport.raw(a1, 0, Object.class, 0, v40);
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            v57 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            if (((int)(NativeSupport.raw(81601, v646))) != 0) {
                // goto LABEL_51;
            }
            // label LABEL_336:
            v387 = env;
            // label LABEL_337:
            v389 = NativeSupport.raw(a1);
            // goto LABEL_338;
            v431 = env;
            if (Class.class == 0) {
                // goto LABEL_560;
            }
            v562 = NativeSupport.raw(a1, 3, Class.class, 0);
            v431 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_560;
            }
            NativeSupport.raw(a1, v562, 0, MethodHandles.Lookup.class);
            v431 = env;
            if (String.class == 0) {
                // goto LABEL_560;
            }
            NativeSupport.raw(a1, v562, 1, String.class);
            v431 = env;
            if (MethodType.class == 0) {
                // goto LABEL_560;
            }
            NativeSupport.raw(a1, v562, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_336;
            }
            v569 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            // goto LABEL_336;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_336;
            }
            v441 = env;
            v638 = NativeSupport.raw(a1, aBxes);
            v560.findStatic();
            // goto LABEL_336;
            v431 = env;
            v574 = NativeSupport.raw(a1, 4, Class.class, 0, v638, v569);
            v431 = env;
            NativeSupport.raw(a1, v574, 0, Object.class);
            v574[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_336;
            }
            v449 = env;
            v581 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v574[2] = v581;
            v574[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_336;
            }
            v584 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            v431 = env;
            v586 = NativeSupport.raw(a1, 3, Object.class, 0, v574);
            v586[0] = v560;
            v587 = &aBxes[1];
            v586[1] = v587;
            v586[2] = v584;
            v646 = InternalUtil.invokeMethodHandle();
            v646 = InternalUtil.spreadOf();
            v592 = NewGlobalRef(v646);
            v646 = sub_46EF4360ED20(a1, 81601, v592);
            // label LABEL_51:
            v39 = env;
            v59 = NativeSupport.raw(a1, 4, Object.class, 0, v55);
            v59[0] = v215;
            v59[1] = v57;
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_66;
            }
            v65 = Long.valueOf();
            v59[2] = v65;
            v66 = Long.valueOf();
            v59[3] = v66;
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_66;
            }
            v70 = InternalUtil.invokeSpread();
            if ((v70 instanceof C01) != 0) {
                return null;
            }
            v73 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_66;
            v74 = NativeSupport.raw(a1);
            // label LABEL_353:
            v119 = env;
            if ((NativeSupport.raw(a1, v74, MatchException.class)) != 0) {
                // goto LABEL_355;
            }
            // label LABEL_385:
            v216 = env;
            // goto LABEL_386;
            // label LABEL_384:
            NativeSupport.raw(a1);
            // goto LABEL_385;
            // label LABEL_66:
            v74 = NativeSupport.exceptionOccurred();
            // goto LABEL_353;
            // goto LABEL_336;
            // label LABEL_352:
            v74 = NativeSupport.raw(a1);
            // goto LABEL_353;
            // goto LABEL_336;
            // goto LABEL_560;
            // label LABEL_473:
            v389 = NativeSupport.raw(a1);
            // goto LABEL_338;
            // goto LABEL_560;
            // goto LABEL_561;
        }
        if (((int)(NativeSupport.raw(81584, v646))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_348;
            }
            if (lookup == 0) {
                // goto LABEL_348;
            }
            v392 = Object.lookup();
            // goto LABEL_348;
            v284 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v464 = NativeSupport.raw(a1, 3, Class.class, 0);
            v284 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v464, 0, MethodHandles.Lookup.class);
            v284 = env;
            if (String.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v464, 1, String.class);
            v284 = env;
            if (MethodType.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v464, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_348;
            }
            v471 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            // goto LABEL_348;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_348;
            }
            v294 = env;
            if (self.findStatic == 0) {
                // goto LABEL_503;
            }
            v635 = NativeSupport.raw(a1, aBxes);
            v392.findStatic();
            // goto LABEL_348;
            v284 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v476 = NativeSupport.raw(a1, 2, Class.class, 0, v635, v471);
            if (Long.class == 0) {
                // goto LABEL_348;
            }
            v303 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_504;
            }
            v481 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v476[0] = v481;
            v476[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_348;
            }
            v484 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            v284 = env;
            if (Object.class == 0) {
                // goto LABEL_502;
            }
            v486 = NativeSupport.raw(a1, 3, Object.class, 0, v476);
            v486[0] = v392;
            v486[1] = "H";
            v486[2] = v484;
            if (InternalUtil.class == 0) {
                // goto LABEL_348;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_348;
            }
            v646 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_348;
            }
            v646 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            v492 = NewGlobalRef(v646);
            v646 = sub_46EF4360ED20(a1, 81584, v492);
        }
        v255 = env;
        v256 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_387;
        }
        if (Long.class == 0) {
            // goto LABEL_387;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_387;
        }
        v262 = Long.valueOf();
        v256[0] = v262;
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        v263 = Long.valueOf();
        v256[1] = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        // label LABEL_387:
        v428 = NativeSupport.exceptionOccurred();
        // label LABEL_389:
        v116 = env;
        if (MatchException.class == 0) {
            // goto LABEL_392;
        }
        if ((NativeSupport.raw(a1, v428, MatchException.class)) == 0) {
            // goto LABEL_393;
        }
        // goto LABEL_171;
        v267 = v265.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (((int)(NativeSupport.raw(81586, v646))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_348;
            }
            if (lookup == 0) {
                // goto LABEL_348;
            }
            v527 = Object.lookup();
            // goto LABEL_348;
            v284 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v529 = NativeSupport.raw(a1, 3, Class.class, 0);
            v284 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v529, 0, MethodHandles.Lookup.class);
            v284 = env;
            if (String.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v529, 1, String.class);
            v284 = env;
            if (MethodType.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v529, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_348;
            }
            v536 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            // goto LABEL_348;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_348;
            }
            v294 = env;
            if (self.findStatic == 0) {
                // goto LABEL_503;
            }
            v637 = NativeSupport.raw(a1, aBxes);
            v527.findStatic();
            // goto LABEL_348;
            v284 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v541 = NativeSupport.raw(a1, 3, Class.class, 0, v637, v536);
            v284 = env;
            if (Object.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v541, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_348;
            }
            v303 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_504;
            }
            v547 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v541[1] = v547;
            v541[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_348;
            }
            v550 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            v284 = env;
            if (Object.class == 0) {
                // goto LABEL_502;
            }
            v552 = NativeSupport.raw(a1, 3, Object.class, 0, v541);
            v552[0] = v527;
            v553 = &aBxes[1];
            v552[1] = v553;
            v552[2] = v550;
            if (InternalUtil.class == 0) {
                // goto LABEL_348;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_348;
            }
            v646 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_348;
            }
            v646 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            v558 = NewGlobalRef(v646);
            v646 = sub_46EF4360ED20(a1, 81586, v558);
        }
        v255 = env;
        v269 = NativeSupport.raw(a1, 3, Object.class, 0, v256);
        v269[0] = v267;
        if (Long.class == 0) {
            // goto LABEL_348;
        }
        if (Long.class == 0) {
            // goto LABEL_348;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_348;
        }
        v275 = Long.valueOf();
        v269[1] = v275;
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        v276 = Long.valueOf();
        v269[2] = v276;
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_348;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_348;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_348;
        }
        v280 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (((int)(NativeSupport.raw(81589, v646))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_348;
            }
            if (lookup == 0) {
                // goto LABEL_348;
            }
            v282 = Object.lookup();
            // goto LABEL_348;
            v284 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v285 = NativeSupport.raw(a1, 3, Class.class, 0);
            v284 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
            v284 = env;
            if (String.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v285, 1, String.class);
            v284 = env;
            if (MethodType.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v285, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_348;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            // goto LABEL_348;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_348;
            }
            v294 = env;
            if (self.findStatic == 0) {
                // goto LABEL_503;
            }
            v631 = NativeSupport.raw(a1, aBxes);
            v282.findStatic();
            // goto LABEL_348;
            v284 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v298 = NativeSupport.raw(a1, 3, Class.class, 0, v631, v292);
            v284 = env;
            if (Object.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v298, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_348;
            }
            v303 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_504;
            }
            v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v298[1] = v305;
            v298[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_348;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            v284 = env;
            if (Object.class == 0) {
                // goto LABEL_502;
            }
            v310 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
            v310[0] = v282;
            v311 = &aBxes[1];
            v310[1] = v311;
            v310[2] = v308;
            // label LABEL_348:
            v393 = NativeSupport.exceptionOccurred();
            // label LABEL_349:
            v116 = env;
            if (MatchException.class == 0) {
                // goto LABEL_392;
            }
            if ((NativeSupport.raw(a1, v393, MatchException.class)) == 0) {
                // goto LABEL_393;
            }
            // label LABEL_172:
            if (((int)(NativeSupport.raw(81595, v646))) != 0) {
                // goto LABEL_173;
            }
            v219 = Object.lookup();
            return null;
            v221 = new Class[3];
            v221[0] = MethodHandles.Lookup.class;
            v221[1] = String.class;
            v221[2] = MethodType.class;
            v228 = MethodType.methodType();
            return null;
            v219.findStatic();
            return null;
            v233 = new Class[3];
            v233[0] = Object.class;
            v233[1] = Long.TYPE;
            v233[2] = Long.TYPE;
            v242 = MethodType.methodType();
            v244 = new Object[3];
            v244[0] = v219;
            v244[1] = "\u00eb";
            v244[2] = v242;
            v646 = InternalUtil.invokeMethodHandle();
            v646 = InternalUtil.spreadOf();
            v250 = NewGlobalRef(v646);
            // goto LABEL_212;
            v316 = NewGlobalRef(v646);
            v646 = sub_46EF4360ED20(a1, 81589, v316);
        }
        v284 = env;
        if (Object.class == 0) {
            // goto LABEL_502;
        }
        v318 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
        v318[0] = v393;
        if (Long.class == 0) {
            // goto LABEL_348;
        }
        if (Long.class == 0) {
            // goto LABEL_348;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_348;
        }
        v324 = Long.valueOf();
        v318[1] = v324;
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        v325 = Long.valueOf();
        v318[2] = v325;
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_348;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_348;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_348;
        }
        v329 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (((int)(NativeSupport.raw(81591, v646))) != 0) {
            // goto LABEL_312;
        }
        if (Object.class == 0) {
            // goto LABEL_348;
        }
        if (lookup == 0) {
            // goto LABEL_348;
        }
        v331 = Object.lookup();
        // goto LABEL_348;
        v284 = env;
        if (Class.class == 0) {
            // goto LABEL_502;
        }
        v333 = NativeSupport.raw(a1, 3, Class.class, 0);
        v284 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v333, 0, MethodHandles.Lookup.class);
        v284 = env;
        if (String.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v333, 1, String.class);
        v284 = env;
        if (MethodType.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v333, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_348;
        }
        v340 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        // goto LABEL_348;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_348;
        }
        v294 = env;
        NativeSupport.raw(a1, aBxes);
        v331.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (Integer.class == 0) {
            // goto LABEL_348;
        }
        v303 = env;
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v284 = env;
        if (Class.class == 0) {
            // goto LABEL_502;
        }
        v348 = NativeSupport.raw(a1, 3, Class.class, 0);
        v284 = env;
        if (Object.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v348, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_348;
        }
        v303 = env;
        v354 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v348[1] = v354;
        v348[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_348;
        }
        v357 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        v284 = env;
        if (Object.class == 0) {
            // goto LABEL_502;
        }
        v359 = NativeSupport.raw(a1, 3, Object.class, 0, v348, v340);
        v359[0] = v331;
        v360 = &aBxes[1];
        v359[1] = v360;
        v359[2] = v357;
        if (InternalUtil.class == 0) {
            // goto LABEL_348;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_348;
        }
        v646 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_348;
        }
        v646 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        v365 = NewGlobalRef(v646);
        v646 = sub_46EF4360ED20(a1, 81591, v365);
        // label LABEL_312:
        v284 = env;
        if (Object.class == 0) {
            // goto LABEL_502;
        }
        v367 = NativeSupport.raw(a1, 3, Object.class, 0, v318);
        v367[0] = v329;
        v373 = Long.valueOf();
        v367[1] = v373;
        v374 = Long.valueOf();
        v367[2] = v374;
        v378 = InternalUtil.invokeSpread();
        v647 = v378.intValue();
        v284 = env;
        v647 = NativeSupport.raw(a1, H5.class, H5.Y, v647);
        return null;
        // goto LABEL_348;
        // label LABEL_502:
        v393 = NativeSupport.raw(a1);
        // goto LABEL_349;
        // goto LABEL_348;
        // label LABEL_504:
        v393 = NativeSupport.raw(a1);
        // goto LABEL_349;
        // label LABEL_503:
        v393 = NativeSupport.raw(a1);
        // goto LABEL_349;
        v428 = NativeSupport.raw(a1);
        // goto LABEL_389;
        // goto LABEL_97;
        // goto LABEL_101;
        // label LABEL_97:
        v113 = NativeSupport.exceptionOccurred();
        // label LABEL_98:
        v116 = env;
        if (MatchException.class == 0) {
            // goto LABEL_392;
        }
        if ((NativeSupport.raw(a1, v113, MatchException.class)) == 0) {
            // goto LABEL_393;
        }
        // label LABEL_105:
        if (((int)(NativeSupport.raw(81581, v646))) != 0) {
            // goto LABEL_106;
        }
        // label LABEL_122:
        v136 = NativeSupport.exceptionOccurred();
        // label LABEL_169:
        v119 = env;
        if (MatchException.class == 0) {
            // goto LABEL_384;
        }
        if ((NativeSupport.raw(a1, v136, MatchException.class)) == 0) {
            // goto LABEL_385;
        }
        // label LABEL_171:
        // goto LABEL_172;
        v121 = env;
        if (Class.class == 0) {
            // goto LABEL_168;
        }
        v175 = NativeSupport.raw(a1, 3, Class.class, 0);
        v121 = env;
        // label LABEL_168:
        v136 = NativeSupport.raw(a1);
        // goto LABEL_169;
        NativeSupport.raw(a1, v175, 2, v178);
        if (methodType == 0) {
            // goto LABEL_122;
        }
        v182 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        // goto LABEL_122;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_122;
        }
        v184 = env;
        if (self.findStatic == 0) {
            v136 = NativeSupport.raw(a1);
            // goto LABEL_169;
        }
        v626 = NativeSupport.raw(a1, aBxes);
        v135.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        if (MatchException.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_385;
        }
        v190 = env;
        v191 = NativeSupport.raw(a1, 3, Class.class, 0, v626, v182);
        v190 = env;
        NativeSupport.raw(a1, v191, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        v196 = env;
        if (Long.TYPE == 0) {
            v202 = NativeSupport.raw(a1);
            // goto LABEL_451;
        }
        v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v191[1] = v198;
        v191[2] = Long.TYPE;
        // label LABEL_167:
        // label LABEL_451:
        if ((v202 instanceof MatchException) == 0) {
            v216 = env;
            // goto LABEL_386;
        }
        // goto LABEL_172;
        v190 = env;
        v494 = NativeSupport.raw(a1, 3, Object.class, 0, v191);
        v494[0] = v135;
        v494[1] = "\u00eb";
        v494[2] = v201;
        v646 = InternalUtil.invokeMethodHandle();
        v646 = InternalUtil.spreadOf();
        v500 = NewGlobalRef(v646);
        v646 = sub_46EF4360ED20(a1, 81581, v500);
        // label LABEL_106:
        v121 = env;
        v122 = NativeSupport.raw(a1, 3, Object.class, 0);
        v122[0] = v202;
        v128 = Long.valueOf();
        v122[1] = v128;
        v129 = Long.valueOf();
        v122[2] = v129;
        v133 = InternalUtil.invokeSpread();
        if (v133 != 0) {
            Throw();
        } else {
            v384 = env;
            if (NullPointerException.class == 0) {
                v136 = NativeSupport.raw(a1);
                // goto LABEL_169;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_122;
        // goto LABEL_168;
        // goto LABEL_167;
        v202 = NativeSupport.raw(a1);
        // goto LABEL_451;
        // label LABEL_148:
        v113 = NativeSupport.raw(a1);
        // goto LABEL_98;
    }

    // native EA: 0x46ef397382a0  ((I)La/C0y;)
    // lift confidence: low
    public static C0y H(int arg0) {
            long v7;

        v7 = new C0y();
        if (v7 != 0) {
            super.<init>(arg0);
        }
            return v7 = new C0y();
    }

    // native EA: 0x46ef39738380  ((I)La/C0H;)
    // lift confidence: low
    public static C0H R(int arg0) {
            long v7;

        v7 = new C0H();
        if (v7 != 0) {
            super.<init>(arg0);
        }
            return v7 = new C0H();
    }

    // native EA: 0x46ef39738460  (()La/C0H;)
    // lift confidence: high
    public static C0H d() {
            long v5;

        v5 = 3;
            return v5 = H5.R(v5);
    }

    // native EA: 0x46ef39738510  (()La/C0H;)
    // lift confidence: high
    public static C0H M() {
            long v5;

        v5 = 2;
            return v5 = H5.R(v5);
    }

    // native EA: 0x46ef397385c0  (()La/C0H;)
    // lift confidence: high
    public static C0H Z() {
            long v5;

        v5 = 1;
            return v5 = H5.R(v5);
    }

    // native EA: 0x46ef39738670  (()La/C0H;)
    // lift confidence: high
    public static C0H R() {
            long v5;

        v5 = 0;
            return v5 = H5.R(v5);
    }

    // native EA: 0x46ef39738720  (()La/C08;)
    // lift confidence: low
    public static C08 w() {
            long v4;

        v4 = new C08();
        if (v4 != 0) {
            super.<init>();
        }
            return v4 = new C08();
    }

    // native EA: 0x46ef39738800  ((I)V)
    // lift confidence: low
    public static void f(int arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x185, ExceptionClear x18, ExceptionOccurred x38, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x12, NewGlobalRef x19, NewObjectArray x74, NewStringUTF x38, SetObjectArrayElement x212, Throw x5, ThrowNew x4
        return;
    }

    // native EA: 0x46ef39742f50  (()Z)
    // lift confidence: low
    public static boolean q() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v20;
            long v26;
            long v27;
            long v31;
            long v33;
            long v35;
            long v37;
            long v39;
            long v46;
            long v54;
            long v62;
            long v64;
            long v70;
            long v72;
            long v75;
            long v76;
            long v78;
            long v80;
            long v81;
            long v87;
            long v88;
            long v92;
            long v94;
            long v95;
            long v97;
            long v99;
            long v100;
            long v107;
            long v109;
            long v113;
            long v117;
            long v120;
            long v123;
            long v125;
            long v131;
            long v133;
            long v140;
            long v142;
            long v147;
            long v148;
            long v153;
            long v155;
            long v159;
            long v160;
            long v163;
            long v169;
            long v170;
            long v174;
            long v175;
            long v179;
            long v181;
            long v188;
            long v193;
            long v196;
            long v204;
            long v206;
            long v212;
            long v215;
            long v221;
            long v222;
            long v226;
            long v230;
            long v236;
            long v237;
            long v241;
            long v245;
            long v251;
            long v252;
            long v256;
            long v259;
            long v261;
            long v267;
            long v272;
            long v277;
            long v281;
            long v283;
            long v284;
            long v289;
            long v291;
            long v294;
            long v300;
            long v303;
            long v305;
            long v311;
            long v316;
            long v321;
            long v325;
            long v327;
            long v328;
            long v333;
            long v335;
            long v337;
            long v343;
            long v351;
            long v357;
            long v360;
            long v362;
            long v363;
            long v368;
            long v370;
            long v371;
            long v377;
            long v379;
            long v384;
            long v385;

        if (((int)(NativeSupport.raw(81603, v384))) == 0) {
            v37 = Object.lookup();
            return false;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v37.findStatic();
            v54 = new Class[2];
            v54[0] = Long.TYPE;
            v54[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v37;
            v64[1] = "\u00eb";
            v64[2] = v62;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 81603, v70);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        v16.intValue();
        if (((int)(NativeSupport.raw(81604, v384))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v72 = Object.lookup();
            // goto LABEL_59;
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_320;
            }
            v100 = NativeSupport.raw(a1, 3, Class.class, 0);
            v99 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v99 = env;
            if (String.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v100, 1, String.class);
            v99 = env;
            if (MethodType.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v100, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            // goto LABEL_59;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v109 = env;
            if (self.findStatic == 0) {
                // goto LABEL_321;
            }
            v370 = NativeSupport.raw(a1, aBxes);
            v385 = v72.findStatic();
            // goto LABEL_59;
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_320;
            }
            v113 = NativeSupport.raw(a1, 2, Class.class, 0, v370, v107, MethodHandles.Lookup.class, v384);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v117 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_322;
            }
            v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v113[0] = v120;
            v113[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v123 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v99 = env;
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            v125 = NativeSupport.raw(a1, 3, Object.class, 0, v113);
            v125[0] = v72;
            v125[1] = "H";
            v125[2] = v123;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v384 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v384 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v131 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 81604, v131);
        }
        v19 = env;
        if (Object.class != 0) {
            v20 = NativeSupport.raw(a1, 2, Object.class, 0);
            v26 = Long.valueOf();
            v20[0] = v26;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v27 = Long.valueOf();
            v20[1] = v27;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v31 = InternalUtil.invokeSpread();
            v33 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_28:
                v35 = NativeSupport.raw(a1);
                // label LABEL_60:
                v75 = env;
                if ((NativeSupport.raw(a1, v35, MatchException.class)) == 0) {
                    // goto LABEL_65;
                }
                // goto LABEL_69;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(81608, v384))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_59;
                }
                if (lookup == 0) {
                    // goto LABEL_59;
                }
                v259 = Object.lookup();
                // goto LABEL_59;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_320;
                }
                v261 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
                v99 = env;
                if (String.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v261, 1, String.class);
                v99 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v261, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_59;
                }
                v267 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                // goto LABEL_59;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_59;
                }
                v109 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_321;
                }
                v377 = NativeSupport.raw(a1, aBxes);
                v259.findStatic();
                // goto LABEL_59;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_320;
                }
                v272 = NativeSupport.raw(a1, 3, Class.class, 0, v377, v267, MethodHandles.Lookup.class);
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v272, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_59;
                }
                v117 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_322;
                }
                v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v272[1] = v277;
                v272[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_59;
                }
                v281 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_320;
                }
                v283 = NativeSupport.raw(a1, 3, Object.class, 0, v272);
                v283[0] = v259;
                v284 = &aBxes[1];
                v283[1] = v284;
                v283[2] = v281;
                if (InternalUtil.class == 0) {
                    // goto LABEL_59;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_59;
                }
                v384 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_59;
                }
                v384 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v289 = NewGlobalRef(v384);
                v384 = sub_46EF4360ED20(a1, 81608, v289);
            }
            v99 = env;
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            v215 = NativeSupport.raw(a1, 3, Object.class, 0, v20);
            v215[0] = v31;
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_59;
            }
            v221 = Long.valueOf();
            v215[1] = v221;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v222 = Long.valueOf();
            v215[2] = v222;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v226 = InternalUtil.invokeSpread();
            v33 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_28;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(81611, v384))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_59;
                }
                if (lookup == 0) {
                    // goto LABEL_59;
                }
                v303 = Object.lookup();
                // goto LABEL_59;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_320;
                }
                v305 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v305, 0, MethodHandles.Lookup.class);
                v99 = env;
                if (String.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v305, 1, String.class);
                v99 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v305, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_59;
                }
                v311 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                // goto LABEL_59;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_59;
                }
                v109 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_321;
                }
                v379 = NativeSupport.raw(a1, aBxes);
                v303.findStatic();
                // goto LABEL_59;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_320;
                }
                v316 = NativeSupport.raw(a1, 3, Class.class, 0, v379, v311, MethodHandles.Lookup.class);
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v316, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_59;
                }
                v117 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_322;
                }
                v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v316[1] = v321;
                v316[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_59;
                }
                v325 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_320;
                }
                v327 = NativeSupport.raw(a1, 3, Object.class, 0, v316);
                v327[0] = v303;
                v328 = &aBxes[1];
                v327[1] = v328;
                v327[2] = v325;
                if (InternalUtil.class == 0) {
                    // goto LABEL_59;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_59;
                }
                v384 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_59;
                }
                v384 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v333 = NewGlobalRef(v384);
                v384 = sub_46EF4360ED20(a1, 81611, v333);
            }
            v99 = env;
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            v230 = NativeSupport.raw(a1, 3, Object.class, 0, v215);
            v230[0] = v226;
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_59;
            }
            v236 = Long.valueOf();
            v230[1] = v236;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v237 = Long.valueOf();
            v230[2] = v237;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v241 = InternalUtil.invokeSpread();
            v33 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_28;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(81613, v384))) != 0) {
                // goto LABEL_200;
            }
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v335 = Object.lookup();
            // goto LABEL_59;
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_320;
            }
            v337 = NativeSupport.raw(a1, 3, Class.class, 0);
            v99 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v337, 0, MethodHandles.Lookup.class);
            v99 = env;
            if (String.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v337, 1, String.class);
            v99 = env;
            if (MethodType.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v337, 2, MethodType.class);
            // label LABEL_59:
            v35 = NativeSupport.exceptionOccurred();
            // goto LABEL_60;
            v109 = env;
            NativeSupport.raw(a1, aBxes);
            v385 = v335.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (Integer.class == 0) {
                // goto LABEL_59;
            }
            v117 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_320;
            }
            v351 = NativeSupport.raw(a1, 3, Class.class, 0);
            v99 = env;
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v351, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v117 = env;
            v357 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v351[1] = v357;
            v351[2] = Long.TYPE;
            v360 = MethodType.class.method();
            v99 = env;
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            v362 = NativeSupport.raw(a1, 3, Object.class, 0, v351, v343);
            v362[0] = v335;
            v363 = &aBxes[1];
            v362[1] = v363;
            v362[2] = v360;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v368 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 81613, v368);
            // label LABEL_200:
            v99 = env;
            v245 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
            v245[0] = v241;
            v251 = Long.valueOf();
            v245[1] = v251;
            v252 = Long.valueOf();
            v245[2] = v252;
            v256 = InternalUtil.invokeSpread();
            v256.intValue();
            return false;
            // goto LABEL_59;
            // label LABEL_320:
            v35 = NativeSupport.raw(a1);
            // goto LABEL_60;
            // goto LABEL_59;
            // label LABEL_322:
            v35 = NativeSupport.raw(a1);
            // goto LABEL_60;
            // label LABEL_321:
            v35 = NativeSupport.raw(a1);
            // goto LABEL_60;
            v76 = NativeSupport.exceptionOccurred();
        } else {
            v76 = NativeSupport.raw(a1);
        }
        v78 = env;
        if (MatchException.class == 0) {
            // goto LABEL_143;
        }
        if ((NativeSupport.raw(a1, v76, MatchException.class)) == 0) {
            // goto LABEL_144;
        }
        // label LABEL_69:
        if (((int)(NativeSupport.raw(81617, v384))) != 0) {
            // goto LABEL_70;
        }
        if (Object.class == 0) {
            // goto LABEL_84;
        }
        if (lookup == 0) {
            // goto LABEL_84;
        }
        v97 = Object.lookup();
        // goto LABEL_84;
        v80 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v133 = NativeSupport.raw(a1, 3, Class.class, 0);
        v80 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
        v80 = env;
        if (String.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v133, 1, String.class);
        v80 = env;
        if (MethodType.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v133, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_84;
        }
        v140 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        // goto LABEL_84;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        v142 = env;
        if (self.findStatic == 0) {
            v95 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        v371 = NativeSupport.raw(a1, aBxes);
        v97.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_84:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
        }
        if (MatchException.class == 0) {
            v174 = NativeSupport.exceptionOccurred();
            // label LABEL_142:
            v175 = env;
            // label LABEL_145:
            NativeSupport.raw(a1, v174);
            return false;
        }
        v147 = env;
        v148 = NativeSupport.raw(a1, 3, Class.class, 0, v371, v140, MethodHandles.Lookup.class);
        v147 = env;
        NativeSupport.raw(a1, v148, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_127:
            v160 = NativeSupport.exceptionOccurred();
            // goto LABEL_261;
        }
        v153 = env;
        if (Long.TYPE == 0) {
            v160 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v148[1] = v155;
        v148[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_127;
        }
        v159 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        v147 = env;
        v294 = NativeSupport.raw(a1, 3, Object.class, 0, v148);
        v294[0] = v97;
        v294[1] = "\u00eb";
        v294[2] = v159;
        v384 = InternalUtil.invokeMethodHandle();
        v384 = InternalUtil.spreadOf();
        v300 = NewGlobalRef(v384);
        v384 = sub_46EF4360ED20(a1, 81617, v300);
        // label LABEL_70:
        v80 = env;
        v81 = NativeSupport.raw(a1, 3, Object.class, 0);
        v81[0] = v76;
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_84;
        }
        v87 = Long.valueOf();
        v81[1] = v87;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v88 = Long.valueOf();
        v81[2] = v88;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_84;
        }
        v92 = InternalUtil.invokeSpread();
        v94 = env;
        if (NativeSupport.hasException()) {
            v95 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_84;
        }
        if (v92 != 0) {
            Throw(v92);
            // goto LABEL_84;
        }
        v291 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_84;
        v95 = NativeSupport.raw(a1);
        // label LABEL_129:
        v78 = env;
        if ((NativeSupport.raw(a1, v95, MatchException.class)) != 0) {
            // label LABEL_131:
            if (((int)(NativeSupport.raw(81620, v384))) == 0) {
                v179 = Object.lookup();
                return false;
                v181 = new Class[3];
                v181[0] = MethodHandles.Lookup.class;
                v181[1] = String.class;
                v181[2] = MethodType.class;
                v188 = MethodType.methodType();
                return false;
                v179.findStatic();
                return false;
                v193 = new Class[3];
                v196 = env;
                NativeSupport.raw(a1, v193, 0, Object.class);
                v193[1] = Long.TYPE;
                v193[2] = Long.TYPE;
                v204 = MethodType.methodType();
                v206 = new Object[3];
                v206[0] = v179;
                v206[1] = "\u00eb";
                v206[2] = v204;
                v384 = InternalUtil.invokeMethodHandle();
                v384 = InternalUtil.spreadOf();
                v212 = NewGlobalRef(v384);
                v384 = sub_46EF4360ED20(a1, 81620, v212);
            }
            v163 = new Object[3];
            v163[0] = v95;
            v169 = Long.valueOf();
            v163[1] = v169;
            v170 = Long.valueOf();
            v163[2] = v170;
            v174 = InternalUtil.invokeSpread();
            if (v174 == 0) {
                return false;
            }
            // goto LABEL_142;
        }
        // label LABEL_144:
        v175 = env;
        // goto LABEL_145;
        // label LABEL_143:
        NativeSupport.raw(a1);
        // goto LABEL_144;
        // label LABEL_128:
        v95 = NativeSupport.raw(a1);
        // goto LABEL_129;
        // goto LABEL_127;
        v160 = NativeSupport.raw(a1);
        // label LABEL_261:
        if ((v160 instanceof v193) != 0) {
            // goto LABEL_131;
        }
        // goto LABEL_144;
    }

    // native EA: 0x46ef39746fe0  ((I)I)
    // lift confidence: low
    public static int U(int arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v23;
            long v25;
            long v32;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v60;
            long v64;
            long v68;
            long v72;
            int v74;
            long v76;
            long v77;
            long v81;
            long v85;
            long v89;
            long v92;
            long v93;
            long v96;
            long v98;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v116;
            long v118;
            long v119;
            byte v123;
            long v125;
            long v126;
            long v132;
            long v134;
            long v140;
            long v143;
            long v149;
            long v151;
            long v153;
            long v159;
            long v161;
            long v168;
            long v170;
            long v175;
            long v176;
            long v181;
            long v183;
            long v187;
            long v188;
            long v190;
            long v192;
            long v193;
            long v197;
            long v201;
            long v205;
            int v207;
            long v209;
            long v210;
            long v214;
            long v218;
            long v222;
            long v225;
            long v227;
            long v230;
            long v234;
            long v243;
            long v248;
            long v250;
            long v252;
            long v258;
            long v260;
            long v262;
            long v268;
            long v269;
            long v273;
            long v275;
            long v277;
            long v284;
            long v289;
            long v292;
            long v300;
            long v302;
            long v308;
            long v311;
            long v312;
            long v314;
            long v320;
            long v323;
            long v329;
            long v331;
            long v337;
            long v340;
            long v346;
            long v348;
            long v350;
            long v356;
            long v360;
            long v366;
            long v367;
            long v371;
            long v373;
            long v374;
            long v375;
            byte v379;
            long v381;
            long v383;
            long v390;
            long v392;
            long v397;
            long v398;
            long v403;
            long v405;
            long v409;
            long v410;
            long v412;
            long v414;
            long v416;
            long v422;
            long v431;
            long v436;
            long v438;
            long v440;
            long v446;
            long v449;
            long v451;
            long v458;
            long v463;
            long v466;
            long v474;
            long v476;
            long v482;
            long v484;
            long v490;
            long v493;
            long v498;
            long v509;
            long v510;
            long v511;

        if (((int)(NativeSupport.raw(81609, v509))) == 0) {
            v23 = Object.lookup();
            return 0;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v23;
            v51[1] = "\u00eb";
            v51[2] = v49;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 81609, v57);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (((int)(NativeSupport.raw(81610, v509))) != 0) {
            // goto LABEL_47;
        }
        if (Object.class == 0) {
            // goto LABEL_85;
        }
        if (lookup == 0) {
            // goto LABEL_85;
        }
        v92 = Object.lookup();
        // goto LABEL_85;
        v125 = env;
        v126 = NativeSupport.raw(a1, 3, Class.class, 0);
        v125 = env;
        NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
        v125 = env;
        NativeSupport.raw(a1, v126, 1, String.class);
        v125 = env;
        NativeSupport.raw(a1, v126, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_85;
        }
        v132 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        // goto LABEL_85;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_85;
        }
        v134 = env;
        if (self.findStatic == 0) {
            v93 = NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        NativeSupport.raw(a1, "a");
        v92.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (Integer.class == 0) {
            // goto LABEL_85;
        }
        v140 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_163;
        }
        v511 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v125 = env;
        if (Class.class == 0) {
            // goto LABEL_137;
        }
        v143 = NativeSupport.raw(a1, 2, Class.class, 0);
        v143[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        v140 = env;
        if (Long.TYPE == 0) {
            // label LABEL_163:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        v149 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v143[1] = v149;
        if (MethodType.class == 0) {
            // goto LABEL_85;
        }
        v151 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v125 = env;
        v153 = NativeSupport.raw(a1, 3, Object.class, 0, v143, v132);
        v153[0] = v92;
        v153[1] = "t";
        v153[2] = v151;
        if (InternalUtil.class == 0) {
            // goto LABEL_85;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_85;
        }
        v509 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_85;
        }
        v509 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v159 = NewGlobalRef(v509);
        v509 = sub_46EF4360ED20(a1, 81610, v159);
        // label LABEL_47:
        v59 = env;
        if (Object.class == 0) {
            v98 = NativeSupport.raw(a1);
            // label LABEL_92:
            v96 = env;
            if (MatchException.class == 0) {
                // goto LABEL_330;
            }
            if ((NativeSupport.raw(a1, v98, MatchException.class)) == 0) {
                v119 = env;
                // label LABEL_111:
                v123 = NativeSupport.raw(a1, v98, MatchException.class);
                // goto LABEL_231;
            }
            // label LABEL_94:
            if (((int)(NativeSupport.raw(81615, v509))) != 0) {
                // label LABEL_95:
                v76 = env;
                if (Object.class == 0) {
                    // goto LABEL_228;
                }
                v102 = NativeSupport.raw(a1, 3, Object.class, 0);
                v102[0] = v98;
                if (Long.class == 0) {
                    // goto LABEL_109;
                }
                if (Long.class == 0) {
                    // goto LABEL_109;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_109;
                }
                v108 = Long.valueOf();
                v102[1] = v108;
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                v109 = Long.valueOf();
                v102[2] = v109;
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_109;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_109;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_109;
                }
                v113 = InternalUtil.invokeSpread();
                v115 = env;
                if (NativeSupport.hasException()) {
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_229;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_109;
                }
                if (v113 != 0) {
                    Throw(v113);
                    // goto LABEL_109;
                }
                v190 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_109;
                // label LABEL_275:
                v116 = NativeSupport.raw(a1);
                // label LABEL_229:
                v260 = env;
                v123 = NativeSupport.raw(a1, v116, MatchException.class);
                // label LABEL_231:
                if (v123 != 0) {
                    // goto LABEL_232;
                }
                // goto LABEL_400;
                // label LABEL_399:
                NativeSupport.raw(a1);
                // goto LABEL_400;
            }
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v118 = Object.lookup();
            // goto LABEL_109;
            v76 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v161 = NativeSupport.raw(a1, 3, Class.class, 0);
            v76 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
            v76 = env;
            if (String.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v161, 1, String.class);
            v76 = env;
            if (MethodType.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v161, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v168 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v170 = env;
            if (self.findStatic == 0) {
                // goto LABEL_274;
            }
            v493 = NativeSupport.raw(a1, aBxes);
            v118.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (MatchException.class == 0) {
                // goto LABEL_356;
            }
            v175 = env;
            v176 = NativeSupport.raw(a1, 3, Class.class, 0, v493, v168);
            v175 = env;
            NativeSupport.raw(a1, v176, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_156;
            }
            v181 = env;
            if (Long.TYPE == 0) {
                v188 = NativeSupport.raw(a1);
                // goto LABEL_289;
            }
            v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v176[1] = v183;
            v176[2] = Long.TYPE;
            // label LABEL_156:
            // label LABEL_289:
            v119 = env;
            // goto LABEL_111;
            v175 = env;
            v314 = NativeSupport.raw(a1, 3, Object.class, 0, v176);
            v314[0] = v118;
            v314[1] = "\u00eb";
            v314[2] = v187;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 81615, v320);
            // goto LABEL_95;
            // goto LABEL_156;
            v188 = NativeSupport.raw(a1);
            // goto LABEL_289;
        }
        v60 = NativeSupport.raw(a1, 2, Object.class, 0);
        v64 = Integer.valueOf();
        v60[0] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v68 = Long.valueOf();
        v60[1] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v72 = InternalUtil.invokeSpread();
        v74 = v72.intValue();
        if (v74 == arg0) {
            if (((int)(NativeSupport.raw(81618, v509))) != 0) {
                // goto LABEL_65;
            }
            // label LABEL_109:
            v116 = NativeSupport.exceptionOccurred();
            // goto LABEL_229;
            v76 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v227 = NativeSupport.raw(a1, 3, Class.class, 0);
            v76 = env;
            // label LABEL_228:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_229;
            NativeSupport.raw(a1, v227, 2, v230);
            if (methodType == 0) {
                // goto LABEL_109;
            }
            v234 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v170 = env;
            NativeSupport.raw(a1, "a");
            v225.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (Integer.class == 0) {
                // goto LABEL_109;
            }
            v190 = env;
            v510 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v76 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v243 = NativeSupport.raw(a1, 2, Class.class, 0);
            v243[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            v190 = env;
            v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v243[1] = v248;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v250 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v76 = env;
            v252 = NativeSupport.raw(a1, 3, Object.class, 0, v243, v234);
            v252[0] = v225;
            v252[1] = "t";
            v252[2] = v250;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 81618, v258);
            // label LABEL_65:
            v76 = env;
            v77 = NativeSupport.raw(a1, 2, Object.class, 0);
            v81 = Integer.valueOf();
            v77[0] = v81;
            v85 = Long.valueOf();
            v77[1] = v85;
            v89 = InternalUtil.invokeSpread();
            v89.intValue();
            return 0;
            // goto LABEL_109;
            // goto LABEL_228;
            // goto LABEL_109;
            // goto LABEL_228;
            // goto LABEL_275;
            // label LABEL_274:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_229;
        }
        if (((int)(NativeSupport.raw(81623, v509))) != 0) {
            // label LABEL_165:
            v192 = env;
            v193 = NativeSupport.raw(a1, 2, Object.class, 0);
            v197 = Integer.valueOf();
            v193[0] = v197;
            v201 = Long.valueOf();
            v193[1] = v201;
            v205 = InternalUtil.invokeSpread();
            v207 = v205.intValue();
            if (v207 <= arg0) {
                return 0;
            }
            if (((int)(NativeSupport.raw(81631, v509))) != 0) {
                // label LABEL_183:
                v209 = env;
                v210 = NativeSupport.raw(a1, 2, Object.class, 0);
                v214 = Integer.valueOf();
                v210[0] = v214;
                v218 = Long.valueOf();
                v210[1] = v218;
                v222 = InternalUtil.invokeSpread();
                v222.intValue();
                return 0;
                // goto LABEL_336;
                // label LABEL_392:
                v374 = NativeSupport.raw(a1);
                // goto LABEL_393;
            }
            if (Object.class == 0) {
                // goto LABEL_336;
            }
            if (lookup == 0) {
                // goto LABEL_336;
            }
            v414 = Object.lookup();
            // goto LABEL_336;
            v209 = env;
            if (Class.class == 0) {
                // goto LABEL_392;
            }
            v416 = NativeSupport.raw(a1, 3, Class.class, 0);
            v209 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, v416, 0, MethodHandles.Lookup.class);
            v209 = env;
            if (String.class == 0) {
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, v416, 1, String.class);
            v209 = env;
            if (MethodType.class == 0) {
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, v416, 2, MethodType.class);
            // label LABEL_336:
            v374 = NativeSupport.exceptionOccurred();
            // goto LABEL_393;
            v392 = env;
            NativeSupport.raw(a1, "a");
            v510 = v414.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            if (Integer.class == 0) {
                // goto LABEL_336;
            }
            v412 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v209 = env;
            if (Class.class == 0) {
                // goto LABEL_392;
            }
            v431 = NativeSupport.raw(a1, 2, Class.class, 0);
            v431[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_336;
            }
            v412 = env;
            v436 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v431[1] = v436;
            v438 = MethodType.class.method();
            v209 = env;
            if (Object.class == 0) {
                // goto LABEL_392;
            }
            v440 = NativeSupport.raw(a1, 3, Object.class, 0, v431, v422);
            v440[0] = v414;
            v440[1] = "t";
            v440[2] = v438;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v446 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 81631, v446);
            // goto LABEL_183;
            // goto LABEL_336;
            // label LABEL_430:
            v374 = NativeSupport.raw(a1);
            // goto LABEL_393;
            // label LABEL_429:
            v374 = NativeSupport.raw(a1);
            // goto LABEL_393;
            // goto LABEL_279;
            // goto LABEL_315;
        }
        // label LABEL_279:
        v312 = NativeSupport.exceptionOccurred();
        // goto LABEL_316;
        v192 = env;
        v323 = NativeSupport.raw(a1, 3, Class.class, 0);
        v192 = env;
        NativeSupport.raw(a1, v323, 0, MethodHandles.Lookup.class);
        v192 = env;
        NativeSupport.raw(a1, v323, 1, String.class);
        v192 = env;
        NativeSupport.raw(a1, v323, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_279;
        }
        v329 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        // goto LABEL_279;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_279;
        }
        v331 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v311.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            if (Integer.class == 0) {
                // goto LABEL_279;
            }
            v337 = env;
            v511 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v192 = env;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v340 = NativeSupport.raw(a1, 2, Class.class, 0);
            v340[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_279;
            }
            v337 = env;
            v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v340[1] = v346;
            if (MethodType.class == 0) {
                // goto LABEL_279;
            }
            v348 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            v192 = env;
            v350 = NativeSupport.raw(a1, 3, Object.class, 0, v340, v329);
            v350[0] = v311;
            v350[1] = "t";
            v350[2] = v348;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v356 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 81623, v356);
            // goto LABEL_165;
            // goto LABEL_279;
            // goto LABEL_315;
            v312 = NativeSupport.raw(a1);
        } else {
            v312 = NativeSupport.raw(a1);
        }
        // label LABEL_316:
        v96 = env;
        if ((NativeSupport.raw(a1, v312, MatchException.class)) == 0) {
            v375 = env;
            // label LABEL_332:
            v379 = NativeSupport.raw(a1, v312, MatchException.class);
            // goto LABEL_395;
        }
        if (((int)(NativeSupport.raw(81628, v509))) != 0) {
            // label LABEL_319:
            v209 = env;
            if (Object.class == 0) {
                // goto LABEL_392;
            }
            v360 = NativeSupport.raw(a1, 3, Object.class, 0);
            v360[0] = v312;
            if (Long.class == 0) {
                // goto LABEL_336;
            }
            if (Long.class == 0) {
                // goto LABEL_336;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_336;
            }
            v366 = Long.valueOf();
            v360[1] = v366;
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            v367 = Long.valueOf();
            v360[2] = v367;
            if (NativeSupport.hasException()) {
                // goto LABEL_336;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_336;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_336;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_336;
            }
            v371 = InternalUtil.invokeSpread();
            v373 = env;
            if (NativeSupport.hasException()) {
                v374 = NativeSupport.raw(a1);
                // label LABEL_393:
                v260 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_399;
                }
                v379 = NativeSupport.raw(a1, v374, MatchException.class);
                // label LABEL_395:
                if (v379 != 0) {
                    if (((int)(NativeSupport.raw(81634, v509))) == 0) {
                        v449 = Object.lookup();
                        return 0;
                        v451 = new Class[3];
                        v451[0] = MethodHandles.Lookup.class;
                        v451[1] = String.class;
                        v451[2] = MethodType.class;
                        v458 = MethodType.methodType();
                        return 0;
                        v449.findStatic();
                        return 0;
                        v463 = new Class[3];
                        v466 = env;
                        NativeSupport.raw(a1, v463, 0, Object.class);
                        v463[1] = Long.TYPE;
                        v463[2] = Long.TYPE;
                        v474 = MethodType.methodType();
                        v476 = new Object[3];
                        v476[0] = v449;
                        v476[1] = "\u00eb";
                        v476[2] = v474;
                        v509 = InternalUtil.invokeMethodHandle();
                        v509 = InternalUtil.spreadOf();
                        v482 = NewGlobalRef(v509);
                        v509 = sub_46EF4360ED20(a1, 81634, v482);
                    }
                    // goto LABEL_234;
                }
                // goto LABEL_400;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_336;
            }
            if (v371 != 0) {
                Throw(v371);
                // goto LABEL_336;
            }
            v412 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_336;
            // goto LABEL_430;
        }
        if (Object.class == 0) {
            // goto LABEL_336;
        }
        if (lookup == 0) {
            // goto LABEL_336;
        }
        v381 = Object.lookup();
        // goto LABEL_336;
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_392;
        }
        v383 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v383, 0, MethodHandles.Lookup.class);
        v209 = env;
        if (String.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v383, 1, String.class);
        v209 = env;
        if (MethodType.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v383, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_336;
        }
        v390 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_336;
        }
        // goto LABEL_336;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_336;
        }
        v392 = env;
        if (self.findStatic == 0) {
            // goto LABEL_429;
        }
        v498 = NativeSupport.raw(a1, aBxes);
        v381.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_336;
        }
        v397 = env;
        v398 = NativeSupport.raw(a1, 3, Class.class, 0, v498, v390);
        v397 = env;
        NativeSupport.raw(a1, v398, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_355;
        }
        v403 = env;
        if (Long.TYPE == 0) {
            v410 = NativeSupport.raw(a1);
            // goto LABEL_440;
        }
        v405 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v398[1] = v405;
        v398[2] = Long.TYPE;
        // label LABEL_355:
        // label LABEL_440:
        v375 = env;
        // goto LABEL_332;
        v397 = env;
        v484 = NativeSupport.raw(a1, 3, Object.class, 0, v398);
        v484[0] = v381;
        v484[1] = "\u00eb";
        v484[2] = v409;
        v509 = InternalUtil.invokeMethodHandle();
        v509 = InternalUtil.spreadOf();
        v490 = NewGlobalRef(v509);
        v509 = sub_46EF4360ED20(a1, 81628, v490);
        // goto LABEL_319;
        // goto LABEL_355;
        v410 = NativeSupport.raw(a1);
        // goto LABEL_440;
        // label LABEL_356:
        v273 = NativeSupport.exceptionOccurred();
        // goto LABEL_243;
        // label LABEL_330:
        NativeSupport.raw(a1);
        // goto LABEL_400;
        // label LABEL_315:
        v312 = NativeSupport.raw(a1);
        // goto LABEL_316;
        // goto LABEL_85;
        // goto LABEL_90;
        // label LABEL_85:
        v93 = NativeSupport.exceptionOccurred();
        // label LABEL_86:
        v96 = env;
        if (MatchException.class == 0) {
            // goto LABEL_330;
        }
        if ((NativeSupport.raw(a1, v93, MatchException.class)) == 0) {
            if ((v93 instanceof MatchException) != 0) {
                // label LABEL_232:
                if (((int)(NativeSupport.raw(81621, v509))) == 0) {
                    v275 = Object.lookup();
                    return 0;
                    v277 = new Class[3];
                    v277[0] = MethodHandles.Lookup.class;
                    v277[1] = String.class;
                    v277[2] = MethodType.class;
                    v284 = MethodType.methodType();
                    return 0;
                    v275.findStatic();
                    return 0;
                    v289 = new Class[3];
                    v292 = env;
                    NativeSupport.raw(a1, v289, 0, Object.class);
                    v289[1] = Long.TYPE;
                    v289[2] = Long.TYPE;
                    v300 = MethodType.methodType();
                    v302 = new Object[3];
                    v302[0] = v275;
                    v302[1] = "\u00eb";
                    v302[2] = v300;
                    v509 = InternalUtil.invokeMethodHandle();
                    v509 = InternalUtil.spreadOf();
                    v308 = NewGlobalRef(v509);
                    v509 = sub_46EF4360ED20(a1, 81621, v308);
                }
                // label LABEL_234:
                v262 = new Object[3];
                v262[0] = v93;
                v268 = Long.valueOf();
                v262[1] = v268;
                v269 = Long.valueOf();
                v262[2] = v269;
                v273 = InternalUtil.invokeSpread();
                if (v273 == 0) {
                    return 0;
                }
                // label LABEL_243:
                Throw(v273);
                return 0;
            }
            // label LABEL_400:
            Throw(v93);
            return 0;
        }
        // goto LABEL_94;
        // label LABEL_90:
        v98 = NativeSupport.exceptionOccurred();
        // goto LABEL_92;
        // label LABEL_137:
        v93 = NativeSupport.raw(a1);
        // goto LABEL_86;
    }

    // native EA: 0x46ef3974c560  ((La/zr;)Z)
    // lift confidence: low
    public static boolean R(zr arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v23;
            long v29;
            long v30;
            long v34;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            long v50;
            long v51;
            long v53;
            long v55;
            long v62;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v91;
            long v94;
            long v99;
            long v105;
            long v108;
            long v116;
            long v118;
            long v119;
            long v122;
            long v124;
            long v126;
            long v133;
            long v137;
            long v140;
            long v144;
            long v147;
            long v150;
            long v152;
            long v158;
            long v161;
            long v167;
            long v168;
            long v172;
            byte v174;
            long v176;
            long v178;
            long v181;
            long v184;
            long v194;
            long v197;
            long v202;
            long v206;
            long v208;
            long v209;
            long v214;
            long v215;
            long v217;
            long v219;
            long v220;
            long v226;
            long v227;
            long v231;
            long v233;
            long v234;
            long v236;
            long v239;
            long v240;
            long v246;
            long v247;
            long v251;
            long v253;
            long v254;
            long v256;
            long v259;
            long v260;
            long v266;
            long v267;
            long v271;
            long v273;
            long v274;
            long v277;
            long v280;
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
            long v310;
            long v311;
            long v314;
            long v318;
            long v320;
            long v325;
            long v326;
            long v331;
            long v333;
            long v337;
            long v338;
            long v340;
            long v343;
            long v347;
            long v349;
            long v354;
            long v355;
            long v360;
            long v362;
            long v366;
            long v367;
            long v370;
            long v371;
            long v377;
            long v378;
            long v382;
            long v384;
            long v385;
            long v387;
            long v389;
            long v396;
            long v398;
            long v403;
            long v404;
            long v409;
            long v411;
            long v415;
            long v416;
            long v419;
            long v425;
            long v426;
            long v430;
            long v432;
            long v436;
            long v438;
            long v445;
            long v450;
            long v453;
            long v461;
            long v463;
            long v469;
            long v471;
            long v473;
            long v475;
            long v477;
            long v479;
            long v485;
            long v488;
            long v494;
            long v496;
            long v501;
            long v507;
            long v510;
            long v516;
            long v519;
            long v520;
            long v526;
            long v527;
            long v529;
            long v531;
            byte v533;
            long v535;
            long v537;
            long v538;
            long v544;
            long v546;
            long v550;
            long v554;
            long v556;
            long v559;
            long v561;
            long v567;
            long v569;
            long v575;
            long v576;
            long v581;
            long v582;
            long v584;
            long v586;
            long v587;
            long v593;
            long v595;
            long v601;
            long v603;
            long v609;
            long v612;
            long v614;
            long v620;
            long v621;
            long v623;
            long v626;
            long v628;
            long v631;
            long v634;
            long v642;
            long v649;
            long v652;
            long v654;
            long v655;
            long v660;
            long v663;
            long v669;
            long v670;
            long v674;
            long v678;
            long v685;
            long v687;
            long v689;
            long v691;
            long v693;
            long v697;
            long v704;
            long v705;
            long v706;
            long v707;

        if (((int)(NativeSupport.raw(81624, v704))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "\u00eb";
            v81[2] = v79;
            v704 = InternalUtil.invokeMethodHandle();
            v704 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v704);
            v704 = sub_46EF4360ED20(a1, 81624, v87);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (((int)(NativeSupport.raw(81625, v704))) == 0) {
            v89 = Object.lookup();
            return false;
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v99 = MethodType.methodType();
            v89.findStatic();
            return false;
            v105 = new Class[3];
            v108 = env;
            NativeSupport.raw(a1, v105, 0, Object.class);
            v105[1] = Long.TYPE;
            v105[2] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v89;
            v119 = &aBxes[1];
            v118[1] = v119;
            v118[2] = v116;
            v704 = InternalUtil.invokeMethodHandle();
            v704 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v704);
            v704 = sub_46EF4360ED20(a1, 81625, v122);
        }
        v23 = new Object[3];
        v23[0] = arg0;
        v29 = Long.valueOf();
        v23[1] = v29;
        v30 = Long.valueOf();
        v23[2] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81627, v704))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_96;
            }
            if (lookup == 0) {
                // goto LABEL_96;
            }
            v124 = Object.lookup();
            // goto LABEL_96;
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v126 = NativeSupport.raw(a1, 3, Class.class, 0);
            v36 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
            v36 = env;
            if (String.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v126, 1, String.class);
            v36 = env;
            if (MethodType.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v126, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_96;
            }
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (H5.class == 0) {
                // goto LABEL_96;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_96;
            }
            v137 = env;
            if (self.findStatic == 0) {
                // goto LABEL_376;
            }
            v685 = NativeSupport.raw(a1, aBxes);
            v705 = v124.findStatic();
            // goto LABEL_96;
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v140 = NativeSupport.raw(a1, 2, Class.class, 0, v685, v133);
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                // label LABEL_396:
                v51 = NativeSupport.raw(a1);
                // label LABEL_169:
                v217 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_342;
                }
                if ((NativeSupport.raw(a1, v51, MatchException.class)) == 0) {
                    // goto LABEL_343;
                }
                if (((int)(NativeSupport.raw(81633, v704))) != 0) {
                    // label LABEL_172:
                    v219 = env;
                    if (Object.class == 0) {
                        v215 = NativeSupport.raw(a1);
                        v217 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_342;
                        }
                        if ((NativeSupport.raw(a1, v215, MatchException.class)) == 0) {
                            // goto LABEL_343;
                        }
                        // goto LABEL_189;
                    }
                    v220 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v220[0] = v215;
                    v226 = Long.valueOf();
                    v220[1] = v226;
                    v227 = Long.valueOf();
                    v220[2] = v227;
                    v231 = InternalUtil.invokeSpread();
                    v233 = env;
                    if (NativeSupport.hasException()) {
                        v234 = NativeSupport.raw(a1);
                        // label LABEL_187:
                        v217 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_342;
                        }
                        if ((NativeSupport.raw(a1, v234, MatchException.class)) == 0) {
                            // goto LABEL_343;
                        }
                        // goto LABEL_189;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v231 != 0) {
                            Throw(v231);
                        } else {
                            v471 = env;
                            if (NullPointerException.class == 0) {
                                v234 = NativeSupport.raw(a1);
                                // goto LABEL_187;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_186:
                    v234 = NativeSupport.exceptionOccurred();
                    // goto LABEL_187;
                }
                if (Object.class == 0) {
                    // goto LABEL_186;
                }
                if (lookup == 0) {
                    // goto LABEL_186;
                }
                v236 = Object.lookup();
                // goto LABEL_186;
                v280 = env;
                if (Class.class == 0) {
                    // goto LABEL_248;
                }
                v281 = NativeSupport.raw(a1, 3, Class.class, 0);
                v280 = env;
                // label LABEL_248:
                v234 = NativeSupport.raw(a1);
                // goto LABEL_187;
                NativeSupport.raw(a1, v281, 2, v284);
                if (methodType == 0) {
                    // goto LABEL_186;
                }
                v288 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                // goto LABEL_186;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_186;
                }
                v290 = env;
                if (self.findStatic == 0) {
                    v234 = NativeSupport.raw(a1);
                    // goto LABEL_187;
                }
                v687 = NativeSupport.raw(a1, aBxes);
                v236.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (MatchException.class == 0) {
                    // goto LABEL_387;
                }
                v295 = env;
                v296 = NativeSupport.raw(a1, 3, Class.class, 0, v687, v288);
                v295 = env;
                NativeSupport.raw(a1, v296, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_247:
                    v308 = NativeSupport.exceptionOccurred();
                    // goto LABEL_413;
                }
                v301 = env;
                if (Long.TYPE == 0) {
                    v308 = NativeSupport.raw(a1);
                    // goto LABEL_413;
                }
                v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v296[1] = v303;
                v296[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_247;
                }
                v307 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                v295 = env;
                v479 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
                v479[0] = v236;
                v479[1] = "\u00eb";
                v479[2] = v307;
                v704 = InternalUtil.invokeMethodHandle();
                v704 = InternalUtil.spreadOf();
                v485 = NewGlobalRef(v704);
                v704 = sub_46EF4360ED20(a1, 81633, v485);
                // goto LABEL_172;
                // goto LABEL_247;
                v308 = NativeSupport.raw(a1);
                // label LABEL_413:
                if ((v308 instanceof MatchException) == 0) {
                    // goto LABEL_343;
                }
                // goto LABEL_189;
            }
            v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v140[0] = v147;
            v140[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_96;
            }
            v150 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            v36 = env;
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            v152 = NativeSupport.raw(a1, 3, Object.class, 0, v140);
            v152[0] = v296;
            v152[1] = "H";
            v152[2] = v150;
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_96;
            }
            v704 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_96;
            }
            v704 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            v158 = NewGlobalRef(v704);
            v704 = sub_46EF4360ED20(a1, 81627, v158);
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_168;
        }
        v37 = NativeSupport.raw(a1, 2, Object.class, 0, v23);
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_96;
        }
        v43 = Long.valueOf();
        v37[0] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        v44 = Long.valueOf();
        v37[1] = v44;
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
        v48 = InternalUtil.invokeSpread();
        v50 = env;
        if (NativeSupport.hasException()) {
            v51 = NativeSupport.raw(a1);
            // goto LABEL_169;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_96;
        }
        if (((int)(NativeSupport.raw(81629, v704))) != 0) {
            // goto LABEL_123;
        }
        // label LABEL_96:
        v51 = NativeSupport.exceptionOccurred();
        // goto LABEL_169;
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_168;
        }
        v178 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        // label LABEL_168:
        v51 = NativeSupport.raw(a1);
        // goto LABEL_169;
        NativeSupport.raw(a1, MatchException.class, 2, v181);
        if (methodType == 0) {
            // goto LABEL_96;
        }
        v184 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (H5.class == 0) {
            // goto LABEL_96;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        v137 = env;
        NativeSupport.raw(a1, aBxes);
        v706 = v176.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (Boolean.class == 0) {
            // goto LABEL_96;
        }
        v144 = env;
        v707 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_168;
        }
        v194 = NativeSupport.raw(a1, 4, Class.class, 0);
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_168;
        }
        NativeSupport.raw(a1, v194, 0, Object.class);
        v197 = env;
        NativeSupport.raw(a1, v194, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        v144 = env;
        v202 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v194[2] = v202;
        v194[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_96;
        }
        v206 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        v36 = env;
        v208 = NativeSupport.raw(a1, 3, Object.class, 0, v194, v184);
        v208[0] = v176;
        v209 = &aBxes[1];
        v208[1] = v209;
        v208[2] = v206;
        v704 = InternalUtil.invokeMethodHandle();
        v704 = InternalUtil.spreadOf();
        v214 = NewGlobalRef(v704);
        v704 = sub_46EF4360ED20(a1, 81629, v214);
        // label LABEL_123:
        v36 = env;
        v161 = NativeSupport.raw(a1, 4, Object.class, 0, v37);
        v161[0] = v34;
        v161[1] = v48;
        v167 = Long.valueOf();
        v161[2] = v167;
        v168 = Long.valueOf();
        v161[3] = v168;
        v172 = InternalUtil.invokeSpread();
        v174 = v172.booleanValue();
        if ((v21 == 0) || (v174 != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(81635, v704))) != 0) {
            // goto LABEL_452;
        }
        if (Object.class == 0) {
            // goto LABEL_533;
        }
        if (lookup == 0) {
            // goto LABEL_533;
        }
        v584 = Object.lookup();
        // goto LABEL_533;
        v586 = env;
        v587 = NativeSupport.raw(a1, 3, Class.class, 0);
        v586 = env;
        NativeSupport.raw(a1, v587, 0, MethodHandles.Lookup.class);
        v586 = env;
        NativeSupport.raw(a1, v587, 1, String.class);
        v586 = env;
        NativeSupport.raw(a1, v587, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_533;
        }
        v593 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_533;
        }
        // goto LABEL_533;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_533;
        }
        v595 = env;
        if (self.findStatic == 0) {
            v620 = NativeSupport.raw(a1);
            // goto LABEL_588;
        }
        NativeSupport.raw(a1, aBxes);
        v705 = v584.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_533;
        }
        if (Boolean.class == 0) {
            // goto LABEL_533;
        }
        v601 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_587;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v586 = env;
        if (Class.class == 0) {
            // goto LABEL_539;
        }
        v603 = NativeSupport.raw(a1, 3, Class.class, 0);
        v586 = env;
        if (Object.class == 0) {
            // goto LABEL_539;
        }
        NativeSupport.raw(a1, v603, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_533;
        }
        v601 = env;
        if (Long.TYPE == 0) {
            // label LABEL_587:
            v620 = NativeSupport.raw(a1);
            // goto LABEL_588;
        }
        v609 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v603[1] = v609;
        v603[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_533;
        }
        v612 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_533;
        }
        v586 = env;
        v614 = NativeSupport.raw(a1, 3, Object.class, 0, v603, v593);
        v614[0] = v584;
        v614[1] = "\u00eb";
        v614[2] = v612;
        if (InternalUtil.class == 0) {
            // goto LABEL_533;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_533;
        }
        v704 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_533;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_533;
        }
        v704 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_533;
        }
        v678 = NewGlobalRef(v704);
        v704 = sub_46EF4360ED20(a1, 81635, v678);
        // label LABEL_452:
        v519 = env;
        if (Object.class == 0) {
            v621 = NativeSupport.raw(a1);
            // label LABEL_536:
            v623 = env;
            if (MatchException.class == 0) {
                // goto LABEL_599;
            }
            if ((NativeSupport.raw(a1, v621, MatchException.class)) == 0) {
                v496 = env;
                // label LABEL_426:
                if ((NativeSupport.raw(a1, v621, MatchException.class)) == 0) {
                    // goto LABEL_343;
                }
                // goto LABEL_207;
            }
            // label LABEL_189:
            if (((int)(NativeSupport.raw(81639, v704))) != 0) {
                // goto LABEL_190;
            }
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            if (lookup == 0) {
                // goto LABEL_204;
            }
            v256 = Object.lookup();
            // goto LABEL_204;
            v310 = env;
            if (Class.class == 0) {
                // goto LABEL_268;
            }
            v311 = NativeSupport.raw(a1, 3, Class.class, 0);
            v310 = env;
            // label LABEL_268:
            v254 = NativeSupport.raw(a1);
            // goto LABEL_205;
            NativeSupport.raw(a1, v311, 2, v314);
            if (methodType == 0) {
                // goto LABEL_204;
            }
            v318 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            // goto LABEL_204;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            v320 = env;
            if (self.findStatic == 0) {
                v254 = NativeSupport.raw(a1);
                // goto LABEL_205;
            }
            v689 = NativeSupport.raw(a1, aBxes);
            v256.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (MatchException.class == 0) {
                // goto LABEL_387;
            }
            v325 = env;
            v326 = NativeSupport.raw(a1, 3, Class.class, 0, v689, v318);
            v325 = env;
            NativeSupport.raw(a1, v326, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_267;
            }
            v331 = env;
            if (Long.TYPE == 0) {
                v338 = NativeSupport.raw(a1);
                // goto LABEL_425;
            }
            v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v326[1] = v333;
            v326[2] = Long.TYPE;
            // label LABEL_267:
            // label LABEL_425:
            v496 = env;
            // goto LABEL_426;
            v325 = env;
            v488 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
            v488[0] = v256;
            v488[1] = "\u00eb";
            v488[2] = v337;
            v704 = InternalUtil.invokeMethodHandle();
            v704 = InternalUtil.spreadOf();
            v494 = NewGlobalRef(v704);
            v704 = sub_46EF4360ED20(a1, 81639, v494);
            // label LABEL_190:
            v239 = env;
            if (Object.class == 0) {
                v215 = NativeSupport.raw(a1);
                v217 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_342;
                }
                if ((NativeSupport.raw(a1, v215, MatchException.class)) == 0) {
                    // goto LABEL_343;
                }
                // goto LABEL_207;
            }
            v240 = NativeSupport.raw(a1, 3, Object.class, 0);
            v240[0] = v215;
            v246 = Long.valueOf();
            v240[1] = v246;
            v247 = Long.valueOf();
            v240[2] = v247;
            v251 = InternalUtil.invokeSpread();
            v253 = env;
            if (NativeSupport.hasException()) {
                v254 = NativeSupport.raw(a1);
                // label LABEL_205:
                v217 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_342;
                }
                if ((NativeSupport.raw(a1, v254, MatchException.class)) == 0) {
                    // goto LABEL_343;
                }
                // label LABEL_207:
                if (((int)(NativeSupport.raw(81640, v704))) != 0) {
                    // goto LABEL_208;
                }
                if (Object.class == 0) {
                    // goto LABEL_225;
                }
                if (lookup == 0) {
                    // goto LABEL_225;
                }
                v277 = Object.lookup();
                // goto LABEL_225;
                v259 = env;
                if (Class.class == 0) {
                    // goto LABEL_288;
                }
                v340 = NativeSupport.raw(a1, 3, Class.class, 0);
                v259 = env;
                // label LABEL_288:
                v274 = NativeSupport.raw(a1);
                // goto LABEL_289;
                NativeSupport.raw(a1, v340, 2, v343);
                if (methodType == 0) {
                    // goto LABEL_225;
                }
                v347 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
                // goto LABEL_225;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_225;
                }
                v349 = env;
                if (self.findStatic == 0) {
                    v274 = NativeSupport.raw(a1);
                    // goto LABEL_289;
                }
                v691 = NativeSupport.raw(a1, aBxes);
                v277.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
                if (MatchException.class == 0) {
                    // goto LABEL_387;
                }
                v354 = env;
                v355 = NativeSupport.raw(a1, 3, Class.class, 0, v691, v347);
                v354 = env;
                NativeSupport.raw(a1, v355, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_287:
                    v367 = NativeSupport.exceptionOccurred();
                    // goto LABEL_437;
                }
                v360 = env;
                if (Long.TYPE == 0) {
                    v367 = NativeSupport.raw(a1);
                    // goto LABEL_437;
                }
                v362 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v355[1] = v362;
                v355[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_287;
                }
                v366 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_287;
                }
                v354 = env;
                v501 = NativeSupport.raw(a1, 3, Object.class, 0, v355);
                v501[0] = v277;
                v501[1] = "\u00eb";
                v501[2] = v366;
                v704 = InternalUtil.invokeMethodHandle();
                v704 = InternalUtil.spreadOf();
                v507 = NewGlobalRef(v704);
                v704 = sub_46EF4360ED20(a1, 81640, v507);
                // label LABEL_208:
                v259 = env;
                v260 = NativeSupport.raw(a1, 3, Object.class, 0);
                v260[0] = v254;
                v266 = Long.valueOf();
                v260[1] = v266;
                v267 = Long.valueOf();
                v260[2] = v267;
                v271 = InternalUtil.invokeSpread();
                v273 = env;
                if (NativeSupport.hasException()) {
                    v274 = NativeSupport.raw(a1);
                    // label LABEL_289:
                    v217 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_342;
                    }
                    if ((NativeSupport.raw(a1, v274, MatchException.class)) == 0) {
                        // goto LABEL_343;
                    }
                    // label LABEL_291:
                    if (((int)(NativeSupport.raw(81651, v704))) != 0) {
                        // goto LABEL_292;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_306;
                    }
                    if (lookup == 0) {
                        // goto LABEL_306;
                    }
                    v387 = Object.lookup();
                    // goto LABEL_306;
                    v370 = env;
                    if (Class.class == 0) {
                        // goto LABEL_326;
                    }
                    v389 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v370 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_326;
                    }
                    NativeSupport.raw(a1, v389, 0, MethodHandles.Lookup.class);
                    v370 = env;
                    if (String.class == 0) {
                        // goto LABEL_326;
                    }
                    NativeSupport.raw(a1, v389, 1, String.class);
                    v370 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_326;
                    }
                    NativeSupport.raw(a1, v389, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_306;
                    }
                    v396 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    // goto LABEL_306;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_306;
                    }
                    v398 = env;
                    if (self.findStatic == 0) {
                        v385 = NativeSupport.raw(a1);
                        // goto LABEL_327;
                    }
                    v693 = NativeSupport.raw(a1, aBxes);
                    v387.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_306:
                        v385 = NativeSupport.exceptionOccurred();
                        // goto LABEL_327;
                    }
                    v403 = env;
                    v404 = NativeSupport.raw(a1, 3, Class.class, 0, v693, v396);
                    v403 = env;
                    NativeSupport.raw(a1, v404, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_325:
                        v416 = NativeSupport.exceptionOccurred();
                        // goto LABEL_448;
                    }
                    v409 = env;
                    if (Long.TYPE == 0) {
                        v416 = NativeSupport.raw(a1);
                        // goto LABEL_448;
                    }
                    v411 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v404[1] = v411;
                    v404[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_325;
                    }
                    v415 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_325;
                    }
                    v403 = env;
                    v510 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
                    v510[0] = v387;
                    v510[1] = "\u00eb";
                    v510[2] = v415;
                    v704 = InternalUtil.invokeMethodHandle();
                    v704 = InternalUtil.spreadOf();
                    v516 = NewGlobalRef(v704);
                    v704 = sub_46EF4360ED20(a1, 81651, v516);
                    // label LABEL_292:
                    v370 = env;
                    v371 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v371[0] = v274;
                    if (Long.class == 0) {
                        // goto LABEL_306;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_306;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_306;
                    }
                    v377 = Long.valueOf();
                    v371[1] = v377;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    v378 = Long.valueOf();
                    v371[2] = v378;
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
                    v382 = InternalUtil.invokeSpread();
                    v384 = env;
                    if (NativeSupport.hasException()) {
                        v385 = NativeSupport.raw(a1);
                        // goto LABEL_327;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_306;
                    }
                    if (v382 != 0) {
                        Throw(v382);
                        // goto LABEL_306;
                    }
                    v477 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_306;
                    v385 = NativeSupport.raw(a1);
                    // label LABEL_327:
                    v217 = env;
                    if ((NativeSupport.raw(a1, v385, MatchException.class)) != 0) {
                        // label LABEL_329:
                        if (((int)(NativeSupport.raw(81656, v704))) == 0) {
                            v436 = Object.lookup();
                            return false;
                            v438 = new Class[3];
                            v438[0] = MethodHandles.Lookup.class;
                            v438[1] = String.class;
                            v438[2] = MethodType.class;
                            v445 = MethodType.methodType();
                            return false;
                            v436.findStatic();
                            return false;
                            v450 = new Class[3];
                            v453 = env;
                            NativeSupport.raw(a1, v450, 0, Object.class);
                            v450[1] = Long.TYPE;
                            v450[2] = Long.TYPE;
                            v461 = MethodType.methodType();
                            v463 = new Object[3];
                            v463[0] = v436;
                            v463[1] = "\u00eb";
                            v463[2] = v461;
                            v704 = InternalUtil.invokeMethodHandle();
                            v704 = InternalUtil.spreadOf();
                            v469 = NewGlobalRef(v704);
                            v704 = sub_46EF4360ED20(a1, 81656, v469);
                        }
                        v419 = new Object[3];
                        v419[0] = v385;
                        v425 = Long.valueOf();
                        v419[1] = v425;
                        v426 = Long.valueOf();
                        v419[2] = v426;
                        v430 = InternalUtil.invokeSpread();
                        if (v430 == 0) {
                            return false;
                        }
                        // goto LABEL_388;
                    }
                    // label LABEL_343:
                    v432 = env;
                    // label LABEL_344:
                    NativeSupport.raw(a1, v385);
                    return false;
                    // label LABEL_342:
                    NativeSupport.raw(a1);
                    // goto LABEL_343;
                    // label LABEL_326:
                    v385 = NativeSupport.raw(a1);
                    // goto LABEL_327;
                    // goto LABEL_325;
                    v416 = NativeSupport.raw(a1);
                    // label LABEL_448:
                    if ((v416 instanceof v450) != 0) {
                        // goto LABEL_329;
                    }
                    // goto LABEL_343;
                    // label LABEL_387:
                    v430 = NativeSupport.exceptionOccurred();
                    // label LABEL_388:
                    v432 = env;
                    // goto LABEL_344;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v271 != 0) {
                        Throw(v271);
                    } else {
                        v475 = env;
                        if (NullPointerException.class == 0) {
                            v274 = NativeSupport.raw(a1);
                            // goto LABEL_289;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_225:
                v274 = NativeSupport.exceptionOccurred();
                // goto LABEL_289;
                // goto LABEL_288;
                // goto LABEL_287;
                v367 = NativeSupport.raw(a1);
                // label LABEL_437:
                if ((v367 instanceof v450) == 0) {
                    // goto LABEL_343;
                }
                // goto LABEL_291;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v251 != 0) {
                    Throw(v251);
                } else {
                    v473 = env;
                    if (NullPointerException.class == 0) {
                        v254 = NativeSupport.raw(a1);
                        // goto LABEL_205;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_204:
            v254 = NativeSupport.exceptionOccurred();
            // goto LABEL_205;
            // goto LABEL_267;
            v338 = NativeSupport.raw(a1);
            // goto LABEL_425;
        }
        v520 = NativeSupport.raw(a1, 3, Object.class, 0);
        v520[0] = v34;
        if (Long.class == 0) {
            // goto LABEL_535;
        }
        if (Long.class == 0) {
            // goto LABEL_535;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_535;
        }
        v526 = Long.valueOf();
        v520[1] = v526;
        if (NativeSupport.hasException()) {
            // goto LABEL_533;
        }
        v527 = Long.valueOf();
        v520[2] = v527;
        if (NativeSupport.hasException()) {
            // goto LABEL_533;
        }
        // label LABEL_535:
        v621 = NativeSupport.exceptionOccurred();
        // goto LABEL_536;
        v531 = v529.method();
        v533 = v531.booleanValue();
        if (v533 != 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(81643, v704))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_584;
            }
            if (lookup == 0) {
                // goto LABEL_584;
            }
            v535 = Object.lookup();
            // goto LABEL_584;
            v537 = env;
            if (Class.class == 0) {
                // goto LABEL_585;
            }
            v538 = NativeSupport.raw(a1, 3, Class.class, 0);
            v537 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v538, 0, MethodHandles.Lookup.class);
            v537 = env;
            if (String.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v538, 1, String.class);
            v537 = env;
            if (MethodType.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, v538, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_584;
            }
            v544 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_584;
            }
            // goto LABEL_584;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_584;
            }
            v546 = env;
            if (self.findStatic == 0) {
                // goto LABEL_593;
            }
            v697 = NativeSupport.raw(a1, aBxes);
            v705 = v535.findStatic();
            // goto LABEL_584;
            v537 = env;
            if (Class.class == 0) {
                // goto LABEL_585;
            }
            v550 = NativeSupport.raw(a1, 2, Class.class, 0, v697, v544);
            if (Long.class == 0) {
                // goto LABEL_584;
            }
            v554 = env;
            if (Long.TYPE == 0) {
                // label LABEL_594:
                v582 = NativeSupport.raw(a1);
                // label LABEL_595:
                v623 = env;
                if ((NativeSupport.raw(a1, v582, MatchException.class)) == 0) {
                    if ((v582 instanceof MatchException) != 0) {
                        // goto LABEL_329;
                    }
                    // goto LABEL_343;
                }
                // goto LABEL_291;
                // label LABEL_599:
                NativeSupport.raw(a1);
                // goto LABEL_343;
            }
            v556 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v550[0] = v556;
            v550[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_584;
            }
            v559 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_584;
            }
            v537 = env;
            if (Object.class == 0) {
                // goto LABEL_585;
            }
            v561 = NativeSupport.raw(a1, 3, Object.class, 0, v550);
            v561[0] = v535;
            v561[1] = "H";
            v561[2] = v559;
            if (InternalUtil.class == 0) {
                // goto LABEL_584;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_584;
            }
            v704 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_584;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_584;
            }
            v704 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_584;
            }
            v567 = NewGlobalRef(v704);
            v704 = sub_46EF4360ED20(a1, 81643, v567);
        }
        v537 = env;
        if (Object.class == 0) {
            // goto LABEL_585;
        }
        v569 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_584;
        }
        if (Long.class == 0) {
            // goto LABEL_584;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_584;
        }
        v575 = Long.valueOf();
        v569[0] = v575;
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        v576 = Long.valueOf();
        v569[1] = v576;
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_584;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_584;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_584;
        }
        v705 = InternalUtil.invokeSpread();
        v581 = env;
        if (NativeSupport.hasException()) {
            v582 = NativeSupport.raw(a1);
            // goto LABEL_595;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_584;
        }
        if (((int)(NativeSupport.raw(81646, v704))) != 0) {
            // label LABEL_571:
            v537 = env;
            v663 = NativeSupport.raw(a1, 4, Object.class, 0, v569);
            v663[0] = v34;
            v663[1] = v705;
            v669 = Long.valueOf();
            v663[2] = v669;
            v670 = Long.valueOf();
            v663[3] = v670;
            v674 = InternalUtil.invokeSpread();
            v674.booleanValue();
            return false;
            // goto LABEL_584;
            // goto LABEL_585;
        }
        // label LABEL_584:
        v582 = NativeSupport.exceptionOccurred();
        // goto LABEL_595;
        v537 = env;
        if (Class.class == 0) {
            // goto LABEL_585;
        }
        v628 = NativeSupport.raw(a1, 3, Class.class, 0);
        v537 = env;
        // label LABEL_585:
        v582 = NativeSupport.raw(a1);
        // goto LABEL_595;
        NativeSupport.raw(a1, v628, 2, v631);
        if (methodType == 0) {
            // goto LABEL_584;
        }
        v634 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        // goto LABEL_584;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_584;
        }
        v546 = env;
        NativeSupport.raw(a1, aBxes);
        v706 = v626.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        if (Boolean.class == 0) {
            // goto LABEL_584;
        }
        v554 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v537 = env;
        if (Class.class == 0) {
            // goto LABEL_585;
        }
        v642 = NativeSupport.raw(a1, 4, Class.class, 0);
        v537 = env;
        if (Object.class == 0) {
            // goto LABEL_585;
        }
        NativeSupport.raw(a1, v642, 0, Object.class);
        v642[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_584;
        }
        v554 = env;
        v649 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v642[2] = v649;
        v642[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_584;
        }
        v652 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        v537 = env;
        v654 = NativeSupport.raw(a1, 3, Object.class, 0, v642, v634);
        v654[0] = v626;
        v655 = &aBxes[1];
        v654[1] = v655;
        v654[2] = v652;
        v704 = InternalUtil.invokeMethodHandle();
        v704 = InternalUtil.spreadOf();
        v660 = NewGlobalRef(v704);
        v704 = sub_46EF4360ED20(a1, 81646, v660);
        // goto LABEL_571;
        // goto LABEL_584;
        // goto LABEL_585;
        // goto LABEL_594;
        // label LABEL_593:
        v582 = NativeSupport.raw(a1);
        // goto LABEL_595;
        // goto LABEL_533;
        // goto LABEL_535;
        // label LABEL_533:
        v620 = NativeSupport.exceptionOccurred();
        // label LABEL_588:
        v623 = env;
        if (MatchException.class == 0) {
            // goto LABEL_599;
        }
        if ((NativeSupport.raw(a1, v620, MatchException.class)) == 0) {
            if ((v620 instanceof MatchException) == 0) {
                // goto LABEL_343;
            }
            // goto LABEL_207;
        }
        // goto LABEL_189;
        // label LABEL_539:
        v620 = NativeSupport.raw(a1);
        // goto LABEL_588;
        // goto LABEL_96;
        // goto LABEL_168;
        // goto LABEL_96;
        // goto LABEL_168;
        // goto LABEL_396;
        // label LABEL_376:
        v51 = NativeSupport.raw(a1);
        // goto LABEL_169;
    }

    // native EA: 0x46ef39753840  ((La/CNH;)Ljava/util/Optional;)
    // lift confidence: low
    public static Optional O(CNH arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, ExceptionCheck x110, ExceptionClear x162, ExceptionOccurred x168, GetArrayLength x2, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x27, IsInstanceOf x157, NewGlobalRef x11, NewObjectArray x44, NewStringUTF x22, PopLocalFrame x2, SetObjectArrayElement x126, Throw x4, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3975d970  ((La/M3;)Z)
    // lift confidence: medium
    public static boolean t(M3 arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v41;
            long v42;
            long v46;
            long v49;
            long v54;
            long v55;
            long v59;
            long v62;
            long v64;
            long v71;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v100;
            long v105;
            long v111;
            long v114;
            long v122;
            long v124;
            long v125;
            long v128;
            long v130;
            long v132;
            long v135;
            long v140;
            long v146;
            long v149;
            long v158;
            long v160;
            long v161;
            long v164;
            long v166;
            long v168;
            long v174;
            long v182;
            long v189;
            long v192;
            long v194;
            long v198;
            long v210;
            long v211;
            long v212;

        if (((int)(NativeSupport.raw(81703, v210))) == 0) {
            v62 = Object.lookup();
            return false;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v71 = MethodType.methodType();
            v211 = v62.findStatic();
            return false;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v62;
            v87[1] = "H";
            v87[2] = v85;
            v210 = InternalUtil.invokeMethodHandle();
            v210 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(a1, 81703, v93);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81710, v210))) == 0) {
            v95 = Object.lookup();
            return false;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v105 = MethodType.methodType();
            v95.findStatic();
            return false;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, Object.class);
            v111[1] = Long.TYPE;
            v111[2] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v95;
            v125 = &aBxes[1];
            v124[1] = v125;
            v124[2] = v122;
            v210 = InternalUtil.invokeMethodHandle();
            v210 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(a1, 81710, v128);
        }
        v22 = new Object[3];
        v22[0] = v19;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81717, v210))) == 0) {
            v130 = Object.lookup();
            return false;
            v132 = new Class[3];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v140 = MethodType.methodType();
            v212 = v130.findStatic();
            return false;
            v146 = new Class[4];
            v146[0] = Object.class;
            v149 = env;
            NativeSupport.raw(a1, v146, 1, Object.class);
            v146[2] = Long.TYPE;
            v146[3] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v130;
            v161 = &aBxes[1];
            v160[1] = v161;
            v160[2] = v158;
            v210 = InternalUtil.invokeMethodHandle();
            v210 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(a1, 81717, v164);
        }
        v35 = new Object[4];
        v35[0] = v32;
        v35[1] = arg0;
        v41 = Long.valueOf();
        v35[2] = v41;
        v42 = Long.valueOf();
        v35[3] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81720, v210))) == 0) {
            v166 = Object.lookup();
            return false;
            v168 = new Class[3];
            v168[0] = MethodHandles.Lookup.class;
            v168[1] = String.class;
            v168[2] = MethodType.class;
            v174 = MethodType.methodType();
            return false;
            v166.findStatic();
            v182 = new Class[3];
            v182[0] = Object.class;
            v189 = GetStaticObjectField(Long.class);
            v182[1] = v189;
            v182[2] = Long.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[3];
            v194[0] = v166;
            v194[1] = "\u00eb";
            v194[2] = v192;
            v210 = InternalUtil.invokeMethodHandle();
            v210 = InternalUtil.spreadOf();
            v198 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(a1, 81720, v198);
        }
        v49 = new Object[3];
        v49[0] = v46;
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        v59 = InternalUtil.invokeSpread();
        v59.booleanValue();
    }

    private static List y(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static C0c E(List arg0, Zu arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3975fbf0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int i(Object[] arg0) {
            byte v7;
            byte v16;
            long v21;
            long v26;
            long v27;
            long v31;
            int v33;
            byte v35;
            byte v37;
            long v40;
            long v44;
            long v48;
            long v52;
            long v56;
            long v59;
            long v64;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v92;
            long v98;
            long v99;
            long v103;
            long v105;
            long v107;
            long v113;
            long v114;
            long v118;
            long v119;
            long v137;
            long v139;
            long v146;
            long v151;
            long v154;
            long v162;
            long v164;
            long v170;
            long v207;
            long v209;
            long v216;
            long v224;
            long v227;
            long v236;
            long v238;
            long v239;
            long v244;
            long v246;
            long v248;
            long v255;
            long v264;
            long v271;
            long v273;
            long v279;
            long v290;
            long v291;

        if (arg0 == 0) {
            // goto LABEL_126;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_127;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_52;
        }
        if (arg0[0] == 0) {
            // goto LABEL_126;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v16 = arg0[1] instanceof C0c;
        if (v16 == 0) {
            // label LABEL_52:
            // label LABEL_53:
            // goto LABEL_127;
        }
        if (((int)(NativeSupport.raw(81658, v290))) == 0) {
            v291 = Object.lookup();
            return 0;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v64 = MethodType.methodType();
            v291.findStatic();
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v291;
            v82[1] = "\u00eb";
            v82[2] = v80;
            v290 = InternalUtil.invokeMethodHandle();
            v290 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v290);
            v290 = sub_46EF4360ED20(a1, 81658, v88);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v33 = v31.intValue();
        if (v33 != 0) {
            // goto LABEL_29;
        }
        if ((arg0[1] == 0) || ((arg0[1] instanceof C01) == 0)) {
            // label LABEL_29:
            if (arg0[1] == 0) {
                return 0;
            }
            v35 = arg0[1] instanceof C0y;
            if (v33 != 0) {
                return 0;
            }
            if (v35 == 0) {
                return 0;
            }
            v37 = arg0[1] instanceof C0y;
            if (v37 != 0) {
                arg0[1].S();
                if (((int)(NativeSupport.raw(81662, v290))) == 0) {
                    v246 = Object.lookup();
                    return 0;
                    v248 = new Class[3];
                    v248[0] = MethodHandles.Lookup.class;
                    v248[1] = String.class;
                    v248[2] = MethodType.class;
                    v255 = MethodType.methodType();
                    return 0;
                    v246.findStatic();
                    v264 = new Class[2];
                    v264[0] = Integer.TYPE;
                    v264[1] = Long.TYPE;
                    v271 = MethodType.methodType();
                    v273 = new Object[3];
                    v273[0] = v246;
                    v273[1] = "t";
                    v273[2] = v271;
                    v290 = InternalUtil.invokeMethodHandle();
                    v290 = InternalUtil.spreadOf();
                    v279 = NewGlobalRef(v290);
                    v290 = sub_46EF4360ED20(a1, 81662, v279);
                }
                v40 = new Object[2];
                v44 = Integer.valueOf();
                v40[0] = v44;
                v48 = Long.valueOf();
                v40[1] = v48;
                v52 = InternalUtil.invokeSpread();
                // label LABEL_97:
                v52.intValue();
                return 0;
                return 0;
            }
            // goto LABEL_52;
            v103 = NativeSupport.exceptionOccurred();
            v105 = env;
            if ((NativeSupport.raw(a1, v103, MatchException.class)) != 0) {
                if (((int)(NativeSupport.raw(81661, v290))) == 0) {
                    v137 = Object.lookup();
                    return 0;
                    v139 = new Class[3];
                    v139[0] = MethodHandles.Lookup.class;
                    v139[1] = String.class;
                    v139[2] = MethodType.class;
                    v146 = MethodType.methodType();
                    return 0;
                    v137.findStatic();
                    return 0;
                    v151 = new Class[3];
                    v154 = env;
                    NativeSupport.raw(a1, v151, 0, Object.class);
                    v151[1] = Long.TYPE;
                    v151[2] = Long.TYPE;
                    v162 = MethodType.methodType();
                    v164 = new Object[3];
                    v164[0] = v137;
                    v164[1] = "\u00eb";
                    v164[2] = v162;
                    v290 = InternalUtil.invokeMethodHandle();
                    v290 = InternalUtil.spreadOf();
                    v170 = NewGlobalRef(v290);
                    v290 = sub_46EF4360ED20(a1, 81661, v170);
                }
                v107 = new Object[3];
                v107[0] = v103;
                v113 = Long.valueOf();
                v107[1] = v113;
                v114 = Long.valueOf();
                v107[2] = v114;
                v118 = InternalUtil.invokeSpread();
                if (v118 != 0) {
                    // label LABEL_111:
                    v119 = env;
                    // label LABEL_132:
                    NativeSupport.raw(a1, v118);
                    return 0;
                }
                // label LABEL_126:
                // label LABEL_127:
                return 0;
            }
            // goto LABEL_131;
            // goto LABEL_130;
        }
        if ((arg0[1] instanceof C01) == 0) {
            // goto LABEL_53;
        }
        if (((int)(NativeSupport.raw(81660, v290))) == 0) {
            v207 = Object.lookup();
            return 0;
            v209 = new Class[3];
            v209[0] = MethodHandles.Lookup.class;
            v209[1] = String.class;
            v209[2] = MethodType.class;
            v216 = MethodType.methodType();
            return 0;
            v207.findStatic();
            v224 = new Class[3];
            v227 = env;
            NativeSupport.raw(a1, v224, 0, Object.class);
            v224[1] = Long.TYPE;
            v224[2] = Long.TYPE;
            v236 = MethodType.methodType();
            v238 = new Object[3];
            v238[0] = v207;
            v239 = &aBxes[1];
            v238[1] = v239;
            v238[2] = v236;
            v290 = InternalUtil.invokeMethodHandle();
            v290 = InternalUtil.spreadOf();
            v244 = NewGlobalRef(v290);
            v290 = sub_46EF4360ED20(a1, 81660, v244);
        }
        v92 = new Object[3];
        v92[0] = arg0[1];
        v98 = Long.valueOf();
        v92[1] = v98;
        v99 = Long.valueOf();
        v92[2] = v99;
        v52 = InternalUtil.invokeSpread();
        // goto LABEL_97;
    }

    // native EA: 0x46ef39762e10  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int L(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, ExceptionCheck x321, ExceptionClear x41, ExceptionOccurred x77, GetArrayLength x3, GetObjectArrayElement x2, GetPrimitiveArrayCritical x1, GetStaticLongField x1, GetStaticObjectField x67, IsInstanceOf x37, IsSameObject x5, NewGlobalRef x31, NewObjectArray x124, NewStringUTF x62, PopLocalFrame x2, ReleasePrimitiveArrayCritical x1, SetObjectArrayElement 
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    private static int lambda$findBestArmorSlots$0(CJT arg0, long arg1, Integer arg2, Integer arg3) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static void m(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int z() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int o() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39775ae0  ((Ljava/lang/MatchException;)Ljava/lang/MatchException;)
    // lift confidence: high
    private static MatchException a(MatchException arg0) {
        return arg0;
    }

    // native EA: 0x46ef39775af0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x64FD;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (H5.c == 0) {
            // goto LABEL_206;
        }
        v158 = H5.c.get(v9);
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
        if (H5.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= H5.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(H5.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(H5.b, v40, 2);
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
        if (H5.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = H5.d.get(v158);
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
            if (((int)(NativeSupport.raw(81675, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 81675, v119);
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
            if (((int)(NativeSupport.raw(81677, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 81677, v125);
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
                        if (((int)(NativeSupport.raw(81681, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x350048002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 81681, v155);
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
            if (H5.class == 0) {
                // goto LABEL_185;
            }
            if (H5.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (H5.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, H5.class, H5.d);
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
        if (H5.c == 0) {
            // goto LABEL_206;
        }
        v158 = H5.c.putIfAbsent(v9);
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

    // native EA: 0x46ef39777f30  ((IJIIJ)I)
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

    // native EA: 0x46ef39778000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = H5.a(v73);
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

    // native EA: 0x46ef39778c00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (H5.class == 0) {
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
        if (((int)(NativeSupport.raw(81688, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 81688, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(81689, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 81689, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(81690, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 81690, v86);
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

    // native EA: 0x46ef39779e70  ((JJ)I)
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
        if (H5.class == 0) {
            // goto LABEL_138;
        }
        if (H5.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (H5.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= H5.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (H5.f[0] != 0) {
            // goto LABEL_7;
        }
        if (H5.class == 0) {
            // goto LABEL_138;
        }
        if (H5.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (H5.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= H5.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((H5.e[0] != 0) && ((H5.e[0] instanceof String) != 0)) {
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
                    v62 = ((-4) + ((v5 >> 35) & 0x7F)) + ((((-4) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = H5.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (H5.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = H5.e[0].toCharArray();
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
                        if (H5.class == 0) {
                            break;
                        }
                        if (H5.f == 0) {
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
                        if (H5.f == 0) {
                            // goto LABEL_135;
                        }
                        H5.f[(int)v6] = v50;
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

    // native EA: 0x46ef3977ad30  (()V)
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
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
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
            Object[] v579 = new Object[4];
            Object[] v582 = new Object[3];
            Object[] v584 = new Object[3];
            Object[] v586 = new Object[4];
            Object[] v588 = new Object[4];
            Object[] v590 = new Object[5];
            Object[] v593 = new Object[5];
            Object[] v596 = new Object[5];
            Object[] v599 = new Object[5];
            Object[] v602 = new Object[5];
            Object[] v605 = new Object[5];
            Object[] v608 = new Object[5];
            Object[] v611 = new Object[5];
            Object[] v614 = new Object[5];
            Object[] v617 = new Object[5];
            Object[] v620 = new Object[5];
            Object[] v623 = new Object[5];
            Object[] v626 = new Object[6];
            Object[] v628 = new Object[5];
            Object[] v630 = new Object[8];
            Object[] v633 = new Object[8];
            Object[] v636 = new Object[8];
            Object[] v639 = new Object[8];
            Object[] v642 = new Object[8];
            Object[] v645 = new Object[8];
            Object[] v648 = new Object[8];
            Object[] v651 = new Object[8];
            Object[] v654 = new Object[8];
            Object[] v657 = new Object[4];
            Object[] v658 = new Object[4];
            Object[] v659 = new Object[7];
            Object[] v661 = new Object[8];
            Object[] v663 = new Object[8];
            Object[] v665 = new Object[8];
            Object[] v667 = new Object[6];
            Object[] v668 = new Object[6];
            Object[] v669 = new Object[6];
            Object[] v670 = new Object[6];
            Object[] v671 = new Object[6];
            Object[] v672 = new Object[6];
            Object[] v673 = new Object[6];
            Object[] v674 = new Object[6];
            Object[] v675 = new Object[6];
            Object[] v676 = new Object[6];
            Object[] v677 = new Object[6];
            Object[] v678 = new Object[6];
            Object[] v679 = new Object[6];
            Object[] v680 = new Object[6];
            Object[] v681 = new Object[6];
            Object[] v682 = new Object[6];
            Object[] v683 = new Object[6];
            Object[] v684 = new Object[6];
            Object[] v685 = new Object[6];
            Object[] v686 = new Object[11];

        if (((int)(NativeSupport.raw(81699, v454))) != 0) {
            if (H5.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(&0x6A00720060002E);
            v454 = v38.intern();
            v40 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(env, 81699, v40);
            if (H5.e != 0) {
                // label LABEL_7:
                H5.e[0] = v454;
                H5.e[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(81700, v453))) != 0) {
                    if (H5.f != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v453 = v42.intern();
                    v44 = NewGlobalRef(v453);
                    v453 = sub_46EF4360ED20(env, 81700, v44);
                    if (H5.f != 0) {
                        // label LABEL_17:
                        H5.f[1] = v453;
                        if (((int)(NativeSupport.raw(81701, v452))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x3A000600050027);
                            v452 = v45.intern();
                            v47 = NewGlobalRef(v452);
                            v452 = sub_46EF4360ED20(env, 81701, v47);
                        }
                        H5.e[2] = v452;
                        if (((int)(NativeSupport.raw(81702, v451))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v451 = v48.intern();
                            v50 = NewGlobalRef(v451);
                            v451 = sub_46EF4360ED20(env, 81702, v50);
                        }
                        H5.e[3] = v451;
                        if (((int)(NativeSupport.raw(81705, v450))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x4800250079000B);
                            v450 = v51.intern();
                            v53 = NewGlobalRef(v450);
                            v450 = sub_46EF4360ED20(env, 81705, v53);
                        }
                        H5.e[4] = v450;
                        if (((int)(NativeSupport.raw(81706, v449))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x7100130020003B);
                            v449 = v54.intern();
                            v56 = NewGlobalRef(v449);
                            v449 = sub_46EF4360ED20(env, 81706, v56);
                        }
                        H5.e[5] = v449;
                        if (((int)(NativeSupport.raw(81707, v448))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x17000D005E);
                            v448 = v57.intern();
                            v59 = NewGlobalRef(v448);
                            v448 = sub_46EF4360ED20(env, 81707, v59);
                        }
                        H5.e[6] = v448;
                        if (((int)(NativeSupport.raw(81708, v447))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x7B007600450059);
                            v447 = v60.intern();
                            v62 = NewGlobalRef(v447);
                            v447 = sub_46EF4360ED20(env, 81708, v62);
                        }
                        H5.e[7] = v447;
                        H5.e[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(81709, v446))) != 0) {
                            if (H5.f != 0) {
                                // goto LABEL_45;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v446 = v63.intern();
                            v65 = NewGlobalRef(v446);
                            v446 = sub_46EF4360ED20(env, 81709, v65);
                            if (H5.f != 0) {
                                // label LABEL_45:
                                H5.f[8] = v446;
                                H5.e[9] = Void.TYPE;
                                if (((int)(NativeSupport.raw(81711, v445))) != 0) {
                                    if (H5.f != 0) {
                                        // label LABEL_55:
                                        H5.f[9] = v445;
                                        if (((int)(NativeSupport.raw(81712, v444))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x70012003A0028);
                                            v444 = v69.intern();
                                            v71 = NewGlobalRef(v444);
                                            v444 = sub_46EF4360ED20(env, 81712, v71);
                                        }
                                        H5.e[10] = v444;
                                        if (((int)(NativeSupport.raw(81713, v443))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x1A007D0042003B);
                                            v443 = v72.intern();
                                            v74 = NewGlobalRef(v443);
                                            v443 = sub_46EF4360ED20(env, 81713, v74);
                                        }
                                        H5.e[11] = v443;
                                        if (((int)(NativeSupport.raw(81714, v442))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x31004D00290028);
                                            v442 = v76.intern();
                                            v78 = NewGlobalRef(v442);
                                            v442 = sub_46EF4360ED20(env, 81714, v78);
                                        }
                                        H5.e[12] = v442;
                                        if (((int)(NativeSupport.raw(81715, v441))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x65005E00680040);
                                            v441 = v80.intern();
                                            v82 = NewGlobalRef(v441);
                                            v441 = sub_46EF4360ED20(env, 81715, v82);
                                        }
                                        H5.e[13] = v441;
                                        if (((int)(NativeSupport.raw(81716, v440))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x3B00780000000C);
                                            v440 = v84.intern();
                                            v86 = NewGlobalRef(v440);
                                            v440 = sub_46EF4360ED20(env, 81716, v86);
                                        }
                                        H5.e[14] = v440;
                                        if (((int)(NativeSupport.raw(81719, v439))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x6A00400058002A);
                                            v439 = v88.intern();
                                            v90 = NewGlobalRef(v439);
                                            v439 = sub_46EF4360ED20(env, 81719, v90);
                                        }
                                        H5.e[15] = v439;
                                        if (((int)(NativeSupport.raw(81721, v438))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x2000390051004F);
                                            v438 = v92.intern();
                                            v94 = NewGlobalRef(v438);
                                            v438 = sub_46EF4360ED20(env, 81721, v94);
                                        }
                                        H5.e[16] = v438;
                                        if (((int)(NativeSupport.raw(81723, v437))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v96 = NativeSupport.newString(stack);
                                            v437 = v96.intern();
                                            v98 = NewGlobalRef(v437);
                                            v437 = sub_46EF4360ED20(env, 81723, v98);
                                        }
                                        H5.e[17] = v437;
                                        if (((int)(NativeSupport.raw(81725, v436))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x56004E006B0017);
                                            v436 = v100.intern();
                                            v102 = NewGlobalRef(v436);
                                            v436 = sub_46EF4360ED20(env, 81725, v102);
                                        }
                                        H5.e[18] = v436;
                                        if (((int)(NativeSupport.raw(81727, v435))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&0x78007F00670045);
                                            v435 = v104.intern();
                                            v106 = NewGlobalRef(v435);
                                            v435 = sub_46EF4360ED20(env, 81727, v106);
                                        }
                                        H5.e[19] = v435;
                                        if (((int)(NativeSupport.raw(81729, v434))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v108 = NativeSupport.newString(stack);
                                            v434 = v108.intern();
                                            v110 = NewGlobalRef(v434);
                                            v434 = sub_46EF4360ED20(env, 81729, v110);
                                        }
                                        H5.e[20] = v434;
                                        if (((int)(NativeSupport.raw(81730, v433))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v112 = NativeSupport.newString(stack);
                                            v433 = v112.intern();
                                            v114 = NewGlobalRef(v433);
                                            v433 = sub_46EF4360ED20(env, 81730, v114);
                                        }
                                        H5.e[21] = v433;
                                        if (((int)(NativeSupport.raw(81731, v432))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v116 = NativeSupport.newString(&0x6C0066006C0005);
                                            v432 = v116.intern();
                                            v118 = NewGlobalRef(v432);
                                            v432 = sub_46EF4360ED20(env, 81731, v118);
                                        }
                                        H5.e[22] = v432;
                                        if (((int)(NativeSupport.raw(81732, v431))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v120 = NativeSupport.newString(&0x6A0032006A003B);
                                            v431 = v120.intern();
                                            v122 = NewGlobalRef(v431);
                                            v431 = sub_46EF4360ED20(env, 81732, v122);
                                        }
                                        H5.e[23] = v431;
                                        if (((int)(NativeSupport.raw(81733, v430))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v124 = NativeSupport.newString(&0x16000E000B0016);
                                            v430 = v124.intern();
                                            v126 = NewGlobalRef(v430);
                                            v430 = sub_46EF4360ED20(env, 81733, v126);
                                        }
                                        H5.e[24] = v430;
                                        if (((int)(NativeSupport.raw(81734, v429))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v128 = NativeSupport.newString(&0xF0069001B0008);
                                            v429 = v128.intern();
                                            v130 = NewGlobalRef(v429);
                                            v429 = sub_46EF4360ED20(env, 81734, v130);
                                        }
                                        H5.e[25] = v429;
                                        if (((int)(NativeSupport.raw(81735, v428))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v132 = NativeSupport.newString(&0x46003500420060);
                                            v428 = v132.intern();
                                            v134 = NewGlobalRef(v428);
                                            v428 = sub_46EF4360ED20(env, 81735, v134);
                                        }
                                        H5.e[26] = v428;
                                        if (((int)(NativeSupport.raw(81736, v427))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v136 = NativeSupport.newString(&0x730021000D0063);
                                            v427 = v136.intern();
                                            v138 = NewGlobalRef(v427);
                                            v427 = sub_46EF4360ED20(env, 81736, v138);
                                        }
                                        H5.e[27] = v427;
                                        if (((int)(NativeSupport.raw(81737, v426))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v140 = NativeSupport.newString(&0x410028000B0009);
                                            v426 = v140.intern();
                                            v142 = NewGlobalRef(v426);
                                            v426 = sub_46EF4360ED20(env, 81737, v142);
                                        }
                                        H5.e[28] = v426;
                                        if (((int)(NativeSupport.raw(81738, v425))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v144 = NativeSupport.newString(&0x27002800610073);
                                            v425 = v144.intern();
                                            v146 = NewGlobalRef(v425);
                                            v425 = sub_46EF4360ED20(env, 81738, v146);
                                        }
                                        H5.e[29] = v425;
                                        if (((int)(NativeSupport.raw(81739, v424))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v148 = NativeSupport.newString(&0x11006D0029000A);
                                            v424 = v148.intern();
                                            v150 = NewGlobalRef(v424);
                                            v424 = sub_46EF4360ED20(env, 81739, v150);
                                        }
                                        H5.e[30] = v424;
                                        if (((int)(NativeSupport.raw(81740, v423))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v152 = NativeSupport.newString(&0x69006A00170043);
                                            v423 = v152.intern();
                                            v154 = NewGlobalRef(v423);
                                            v423 = sub_46EF4360ED20(env, 81740, v154);
                                        }
                                        H5.e[31] = v423;
                                        if (((int)(NativeSupport.raw(81741, v422))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v156 = NativeSupport.newString(&0x6003C0065006B);
                                            v422 = v156.intern();
                                            v158 = NewGlobalRef(v422);
                                            v422 = sub_46EF4360ED20(env, 81741, v158);
                                        }
                                        H5.e[32] = v422;
                                        if (((int)(NativeSupport.raw(81742, v421))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v160 = NativeSupport.newString(&0x440025003D003B);
                                            v421 = v160.intern();
                                            v162 = NewGlobalRef(v421);
                                            v421 = sub_46EF4360ED20(env, 81742, v162);
                                        }
                                        H5.e[33] = v421;
                                        H5.e[34] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(81743, v420))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v420 = v171.intern();
                                            v173 = NewGlobalRef(v420);
                                            v420 = sub_46EF4360ED20(env, 81743, v173);
                                        }
                                        if (H5.f != 0) {
                                            H5.f[34] = v420;
                                            if (((int)(NativeSupport.raw(81744, v419))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v175 = NativeSupport.newString(&0x28001A00770057);
                                                v419 = v175.intern();
                                                v177 = NewGlobalRef(v419);
                                                v419 = sub_46EF4360ED20(env, 81744, v177);
                                            }
                                            H5.e[35] = v419;
                                            if (((int)(NativeSupport.raw(81746, v418))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v179 = NativeSupport.newString(&0x2F0069005A004F);
                                                v418 = v179.intern();
                                                v181 = NewGlobalRef(v418);
                                                v418 = sub_46EF4360ED20(env, 81746, v181);
                                            }
                                            H5.e[36] = v418;
                                            if (((int)(NativeSupport.raw(81747, v417))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v183 = NativeSupport.newString(&0xF003A00250029);
                                                v417 = v183.intern();
                                                v185 = NewGlobalRef(v417);
                                                v417 = sub_46EF4360ED20(env, 81747, v185);
                                            }
                                            H5.e[37] = v417;
                                            if (((int)(NativeSupport.raw(81748, v416))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v416 = v187.intern();
                                                v189 = NewGlobalRef(v416);
                                                v416 = sub_46EF4360ED20(env, 81748, v189);
                                            }
                                            H5.e[38] = v416;
                                            if (((int)(NativeSupport.raw(81750, v415))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v191 = NativeSupport.newString(stack);
                                                v415 = v191.intern();
                                                v193 = NewGlobalRef(v415);
                                                v415 = sub_46EF4360ED20(env, 81750, v193);
                                            }
                                            H5.e[39] = v415;
                                            if (((int)(NativeSupport.raw(81751, v414))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v414 = v195.intern();
                                                v197 = NewGlobalRef(v414);
                                                v414 = sub_46EF4360ED20(env, 81751, v197);
                                            }
                                            H5.e[40] = v414;
                                            if (((int)(NativeSupport.raw(81752, v413))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v413 = v199.intern();
                                                v201 = NewGlobalRef(v413);
                                                v413 = sub_46EF4360ED20(env, 81752, v201);
                                            }
                                            H5.e[41] = v413;
                                            if (((int)(NativeSupport.raw(81753, v412))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v203 = NativeSupport.newString(stack);
                                                v412 = v203.intern();
                                                v205 = NewGlobalRef(v412);
                                                v412 = sub_46EF4360ED20(env, 81753, v205);
                                            }
                                            H5.e[42] = v412;
                                            if (((int)(NativeSupport.raw(81754, v411))) != 0) {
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
                                                v207 = NativeSupport.newString(stack);
                                                v411 = v207.intern();
                                                v209 = NewGlobalRef(v411);
                                                v411 = sub_46EF4360ED20(env, 81754, v209);
                                            }
                                            H5.e[43] = v411;
                                            if (((int)(NativeSupport.raw(81756, v410))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v211 = NativeSupport.newString(stack);
                                                v410 = v211.intern();
                                                v213 = NewGlobalRef(v410);
                                                v410 = sub_46EF4360ED20(env, 81756, v213);
                                            }
                                            H5.e[44] = v410;
                                            if (((int)(NativeSupport.raw(81757, v409))) != 0) {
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
                                                v215 = NativeSupport.newString(stack);
                                                v409 = v215.intern();
                                                v217 = NewGlobalRef(v409);
                                                v409 = sub_46EF4360ED20(env, 81757, v217);
                                            }
                                            H5.e[45] = v409;
                                            if (((int)(NativeSupport.raw(81759, v408))) != 0) {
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
                                                v408 = v219.intern();
                                                v221 = NewGlobalRef(v408);
                                                v408 = sub_46EF4360ED20(env, 81759, v221);
                                            }
                                            H5.e[46] = v408;
                                            if (((int)(NativeSupport.raw(81761, v407))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v223 = NativeSupport.newString(stack);
                                                v407 = v223.intern();
                                                v225 = NewGlobalRef(v407);
                                                v407 = sub_46EF4360ED20(env, 81761, v225);
                                            }
                                            H5.e[47] = v407;
                                            if (((int)(NativeSupport.raw(81762, v406))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v227 = NativeSupport.newString(stack);
                                                v406 = v227.intern();
                                                v229 = NewGlobalRef(v406);
                                                v406 = sub_46EF4360ED20(env, 81762, v229);
                                            }
                                            H5.e[48] = v406;
                                            if (((int)(NativeSupport.raw(81764, v405))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v231 = NativeSupport.newString(stack);
                                                v405 = v231.intern();
                                                v233 = NewGlobalRef(v405);
                                                v405 = sub_46EF4360ED20(env, 81764, v233);
                                            }
                                            H5.e[49] = v405;
                                            if (((int)(NativeSupport.raw(81765, v404))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v235 = NativeSupport.newString(stack);
                                                v404 = v235.intern();
                                                v237 = NewGlobalRef(v404);
                                                v404 = sub_46EF4360ED20(env, 81765, v237);
                                            }
                                            H5.e[50] = v404;
                                            if (((int)(NativeSupport.raw(81766, v403))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v403 = v239.intern();
                                                v241 = NewGlobalRef(v403);
                                                v403 = sub_46EF4360ED20(env, 81766, v241);
                                            }
                                            H5.e[51] = v403;
                                            if (((int)(NativeSupport.raw(81767, v402))) != 0) {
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
                                                v243 = NativeSupport.newString(stack);
                                                v402 = v243.intern();
                                                v245 = NewGlobalRef(v402);
                                                v402 = sub_46EF4360ED20(env, 81767, v245);
                                            }
                                            H5.e[52] = v402;
                                            if (((int)(NativeSupport.raw(81768, v401))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v247 = NativeSupport.newString(stack);
                                                v401 = v247.intern();
                                                v249 = NewGlobalRef(v401);
                                                v401 = sub_46EF4360ED20(env, 81768, v249);
                                            }
                                            H5.e[53] = v401;
                                            if (((int)(NativeSupport.raw(81769, v400))) != 0) {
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
                                                v251 = NativeSupport.newString(stack);
                                                v400 = v251.intern();
                                                v253 = NewGlobalRef(v400);
                                                v400 = sub_46EF4360ED20(env, 81769, v253);
                                            }
                                            H5.e[54] = v400;
                                            if (((int)(NativeSupport.raw(81770, v399))) != 0) {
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
                                                v399 = v255.intern();
                                                v257 = NewGlobalRef(v399);
                                                v399 = sub_46EF4360ED20(env, 81770, v257);
                                            }
                                            H5.e[55] = v399;
                                            if (((int)(NativeSupport.raw(81774, v398))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v259 = NativeSupport.newString(stack);
                                                v398 = v259.intern();
                                                v261 = NewGlobalRef(v398);
                                                v398 = sub_46EF4360ED20(env, 81774, v261);
                                            }
                                            H5.e[56] = v398;
                                            if (((int)(NativeSupport.raw(81778, v397))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v263 = NativeSupport.newString(stack);
                                                v397 = v263.intern();
                                                v265 = NewGlobalRef(v397);
                                                v397 = sub_46EF4360ED20(env, 81778, v265);
                                            }
                                            H5.e[57] = v397;
                                            if (((int)(NativeSupport.raw(81779, v396))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v267 = NativeSupport.newString(stack);
                                                v396 = v267.intern();
                                                v269 = NewGlobalRef(v396);
                                                v396 = sub_46EF4360ED20(env, 81779, v269);
                                            }
                                            H5.e[58] = v396;
                                            if (((int)(NativeSupport.raw(81780, v395))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v271 = NativeSupport.newString(stack);
                                                v395 = v271.intern();
                                                v273 = NewGlobalRef(v395);
                                                v395 = sub_46EF4360ED20(env, 81780, v273);
                                            }
                                            H5.e[59] = v395;
                                            if (((int)(NativeSupport.raw(81781, v394))) != 0) {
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
                                                v275 = NativeSupport.newString(stack);
                                                v394 = v275.intern();
                                                v277 = NewGlobalRef(v394);
                                                v394 = sub_46EF4360ED20(env, 81781, v277);
                                            }
                                            H5.e[60] = v394;
                                            if (((int)(NativeSupport.raw(81782, v393))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v279 = NativeSupport.newString(stack);
                                                v393 = v279.intern();
                                                v281 = NewGlobalRef(v393);
                                                v393 = sub_46EF4360ED20(env, 81782, v281);
                                            }
                                            H5.e[61] = v393;
                                            if (((int)(NativeSupport.raw(81783, v392))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v283 = NativeSupport.newString(stack);
                                                v392 = v283.intern();
                                                v285 = NewGlobalRef(v392);
                                                v392 = sub_46EF4360ED20(env, 81783, v285);
                                            }
                                            H5.e[62] = v392;
                                            if (((int)(NativeSupport.raw(81784, v391))) != 0) {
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
                                                v287 = NativeSupport.newString(stack);
                                                v391 = v287.intern();
                                                v289 = NewGlobalRef(v391);
                                                v391 = sub_46EF4360ED20(env, 81784, v289);
                                            }
                                            H5.e[63] = v391;
                                            if (((int)(NativeSupport.raw(81785, v390))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v291 = NativeSupport.newString(stack);
                                                v390 = v291.intern();
                                                v293 = NewGlobalRef(v390);
                                                v390 = sub_46EF4360ED20(env, 81785, v293);
                                            }
                                            H5.e[64] = v390;
                                            if (((int)(NativeSupport.raw(81786, v389))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v295 = NativeSupport.newString(stack);
                                                v389 = v295.intern();
                                                v297 = NewGlobalRef(v389);
                                                v389 = sub_46EF4360ED20(env, 81786, v297);
                                            }
                                            H5.e[65] = v389;
                                            if (((int)(NativeSupport.raw(81787, v388))) != 0) {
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
                                                v299 = NativeSupport.newString(stack);
                                                v388 = v299.intern();
                                                v301 = NewGlobalRef(v388);
                                                v388 = sub_46EF4360ED20(env, 81787, v301);
                                            }
                                            H5.e[66] = v388;
                                            if (((int)(NativeSupport.raw(81789, v387))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v303 = NativeSupport.newString(stack);
                                                v387 = v303.intern();
                                                v305 = NewGlobalRef(v387);
                                                v387 = sub_46EF4360ED20(env, 81789, v305);
                                            }
                                            H5.e[67] = v387;
                                            if (((int)(NativeSupport.raw(81791, v386))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v307 = NativeSupport.newString(stack);
                                                v386 = v307.intern();
                                                v309 = NewGlobalRef(v386);
                                                v386 = sub_46EF4360ED20(env, 81791, v309);
                                            }
                                            H5.e[68] = v386;
                                            if (((int)(NativeSupport.raw(81793, v385))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v311 = NativeSupport.newString(stack);
                                                v385 = v311.intern();
                                                v313 = NewGlobalRef(v385);
                                                v385 = sub_46EF4360ED20(env, 81793, v313);
                                            }
                                            H5.e[69] = v385;
                                            if (((int)(NativeSupport.raw(81795, v384))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v315 = NativeSupport.newString(stack);
                                                v384 = v315.intern();
                                                v317 = NewGlobalRef(v384);
                                                v384 = sub_46EF4360ED20(env, 81795, v317);
                                            }
                                            H5.e[70] = v384;
                                            if (((int)(NativeSupport.raw(81797, v383))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v319 = NativeSupport.newString(stack);
                                                v383 = v319.intern();
                                                v321 = NewGlobalRef(v383);
                                                v383 = sub_46EF4360ED20(env, 81797, v321);
                                            }
                                            H5.e[71] = v383;
                                            if (((int)(NativeSupport.raw(81798, v382))) != 0) {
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
                                                v323 = NativeSupport.newString(stack);
                                                v382 = v323.intern();
                                                v325 = NewGlobalRef(v382);
                                                v382 = sub_46EF4360ED20(env, 81798, v325);
                                            }
                                            H5.e[72] = v382;
                                            if (((int)(NativeSupport.raw(81801, v381))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v327 = NativeSupport.newString(stack);
                                                v381 = v327.intern();
                                                v329 = NewGlobalRef(v381);
                                                v381 = sub_46EF4360ED20(env, 81801, v329);
                                            }
                                            H5.e[73] = v381;
                                            if (((int)(NativeSupport.raw(81802, v380))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v331 = NativeSupport.newString(stack);
                                                v380 = v331.intern();
                                                v333 = NewGlobalRef(v380);
                                                v380 = sub_46EF4360ED20(env, 81802, v333);
                                            }
                                            H5.e[74] = v380;
                                            if (((int)(NativeSupport.raw(81803, v379))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v335 = NativeSupport.newString(stack);
                                                v379 = v335.intern();
                                                v337 = NewGlobalRef(v379);
                                                v379 = sub_46EF4360ED20(env, 81803, v337);
                                            }
                                            H5.e[75] = v379;
                                            if (((int)(NativeSupport.raw(81804, v378))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v339 = NativeSupport.newString(stack);
                                                v378 = v339.intern();
                                                v341 = NewGlobalRef(v378);
                                                v378 = sub_46EF4360ED20(env, 81804, v341);
                                            }
                                            H5.e[76] = v378;
                                            if (((int)(NativeSupport.raw(81805, v377))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v343 = NativeSupport.newString(stack);
                                                v377 = v343.intern();
                                                v345 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 81805, v345);
                                            }
                                            H5.e[77] = v377;
                                            if (((int)(NativeSupport.raw(81806, v376))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v347 = NativeSupport.newString(stack);
                                                v376 = v347.intern();
                                                v349 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 81806, v349);
                                            }
                                            H5.e[78] = v376;
                                            if (((int)(NativeSupport.raw(81807, v375))) != 0) {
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
                                                v375 = v351.intern();
                                                v353 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 81807, v353);
                                            }
                                            H5.e[79] = v375;
                                            if (((int)(NativeSupport.raw(81809, v374))) != 0) {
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
                                                v355 = NativeSupport.newString(stack);
                                                v374 = v355.intern();
                                                v357 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 81809, v357);
                                            }
                                            H5.e[80] = v374;
                                            if (((int)(NativeSupport.raw(81810, v373))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v359 = NativeSupport.newString(stack);
                                                v373 = v359.intern();
                                                v361 = NewGlobalRef(v373);
                                                v373 = sub_46EF4360ED20(env, 81810, v361);
                                            }
                                            H5.e[81] = v373;
                                            if (((int)(NativeSupport.raw(81811, v372))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v363 = NativeSupport.newString(stack);
                                                v372 = v363.intern();
                                                v365 = NewGlobalRef(v372);
                                                v372 = sub_46EF4360ED20(env, 81811, v365);
                                            }
                                            H5.e[82] = v372;
                                            if (((int)(NativeSupport.raw(81812, v371))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v367 = NativeSupport.newString(stack);
                                                v371 = v367.intern();
                                                v369 = NewGlobalRef(v371);
                                                v371 = sub_46EF4360ED20(env, 81812, v369);
                                            }
                                            H5.e[83] = v371;
                                            return;
                                        }
                                        // label LABEL_289:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v445 = v66.intern();
                                    v68 = NewGlobalRef(v445);
                                    v445 = sub_46EF4360ED20(env, 81711, v68);
                                    if (H5.f != 0) {
                                        // goto LABEL_55;
                                    }
                                }
                                // goto LABEL_289;
                            }
                        }
                        // goto LABEL_289;
                    }
                }
                // goto LABEL_289;
            }
        }
        // goto LABEL_289;
    }

    // native EA: 0x46ef39783560  ((JJ)Ljava/lang/Class;)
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

        v53 = H5.a(arg0);
        v54 = v53;
        if (H5.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= H5.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((H5.e[0] == 0) || (v15 = H5.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((H5.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (H5.class == 0) {
            // goto LABEL_41;
        }
        if (H5.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (H5.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, H5.class, H5.f);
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
        if (H5.class == 0) {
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
        if (H5.class == 0) {
            // goto LABEL_41;
        }
        if (H5.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, H5.class, H5.e);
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

    // native EA: 0x46ef39783d40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef397841c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (H5.class == 0) {
            // goto LABEL_4;
        }
        if (H5.a == 0) {
            // goto LABEL_4;
        }
        v30 = H5.a(arg0);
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
                if (H5.class == 0) {
                    // goto LABEL_4;
                }
                if (H5.b == 0) {
                    // goto LABEL_4;
                }
                v30 = H5.b(v30);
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

    // native EA: 0x46ef397845a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (H5.class == 0) {
            // goto LABEL_4;
        }
        if (H5.a == 0) {
            // goto LABEL_4;
        }
        v150 = H5.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H5.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (H5.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= H5.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (H5.e[0] != 0) {
            v16 = H5.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (H5.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (H5.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < H5.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (H5.f[0] != 0) {
                        v150 = H5.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (H5.f[0] != 0) {
                            v150 = H5.f[0].substring(v151);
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
                            if (H5.class == 0) {
                                // goto LABEL_4;
                            }
                            if (H5.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = H5.b(v150);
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
                            if (H5.f[0] != 0) {
                                v150 = H5.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (H5.f[0] != 0) {
                                    v150 = H5.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (H5.f[0] != 0) {
                                        v150 = H5.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = H5.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (H5.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = H5.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (H5.e == 0) {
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
                                                if (H5.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                H5.e[(int)v151] = v124;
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
                                                        if (H5.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (H5.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = H5.b(v150);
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
                                            if (H5.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = H5.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(81745, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 81745, v94);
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
                                                if (((int)(NativeSupport.raw(81749, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 81749, v148);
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
                                            if (H5.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = H5.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = H5.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (H5.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (H5.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = H5.b(&0x9951C5691D3B4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = H5.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (H5.class == 0) {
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
        v108 = H5.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (H5.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = H5.e[0].getKey();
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

    // native EA: 0x46ef39786580  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39786d00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (H5.class == 0) {
            // goto LABEL_4;
        }
        if (H5.a == 0) {
            // goto LABEL_4;
        }
        v37 = H5.a(arg0);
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
                if (H5.class == 0) {
                    // goto LABEL_4;
                }
                if (H5.b == 0) {
                    // goto LABEL_4;
                }
                v37 = H5.b(v37);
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

    // native EA: 0x46ef39787160  ((JJ)Ljava/lang/reflect/Method;)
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

        if (H5.class == 0) {
            // goto LABEL_4;
        }
        if (H5.a == 0) {
            // goto LABEL_4;
        }
        v315 = H5.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H5.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (H5.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= H5.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((H5.e[0] == 0) || (v16 = H5.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = H5.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (H5.e[0] != 0) {
                v315 = H5.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (H5.class == 0) {
            // goto LABEL_4;
        }
        if (H5.b == 0) {
            // goto LABEL_4;
        }
        v315 = H5.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (H5.class == 0) {
                    // goto LABEL_4;
                }
                if (H5.b == 0) {
                    // goto LABEL_4;
                }
                v315 = H5.b(v315);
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
        if (H5.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (H5.a == 0) {
                // goto LABEL_4;
            }
            v315 = H5.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(81755, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 81755, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = H5.b(&0x9951C5691D3B4);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (H5.class == 0) {
                                // goto LABEL_4;
                            }
                            if (H5.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = H5.b(v315);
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
                        if (H5.e == 0) {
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
                        if (H5.e == 0) {
                            // goto LABEL_289;
                        }
                        H5.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(81758, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 81758, v172);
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
                        if (((int)(NativeSupport.raw(81760, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 81760, v197);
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
                        if (H5.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = H5.e[0].getName();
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
                        if (H5.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = H5.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(81763, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 81763, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (H5.class == 0) {
                            // goto LABEL_4;
                        }
                        if (H5.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = H5.b(&0x9951C5691D3B4);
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
            if (H5.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3978a680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 215) {
            if ((((int)v138) != 72) && (((int)v138) != 101)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 224) || (((int)v138) == 216)) {
            // label LABEL_11:
            if (H5.class == 0) {
                // goto LABEL_22;
            }
            if (H5.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (H5.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, H5.class, H5.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (H5.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, H5.class, H5.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (H5.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, H5.class, H5.a, arg4);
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
                        case 72:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 216:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 101:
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
        if (H5.class == 0) {
            // goto LABEL_22;
        }
        if (H5.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, H5.class, H5.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (H5.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, H5.class, H5.e);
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
        if (H5.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, H5.class, H5.a, arg4);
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
                                if (v138 == 235) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 120) {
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
        if (((int)(NativeSupport.raw(81772, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 81772, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(81775, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 81775, v110);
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
        if (((int)(NativeSupport.raw(81777, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 81777, v113);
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

    // native EA: 0x46ef3978c4a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = H5.a(arg0);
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

    // native EA: 0x46ef3978cb20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (H5.class == 0) {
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
        if (H5.class == 0) {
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
        if (((int)(NativeSupport.raw(81771, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 81771, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(81773, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 81773, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(81776, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 81776, v79);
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
            super.<init>(v86, H5.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3978dcd0  (()V)
    // lift confidence: low
    private static void _45b41e8a54346317aade883cd3cecffc() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v108;
            int v111;
            long v118;
            long v123;
            long v125;
            long v126;
            long v128;
            long v136;
            long v137;
            long v139;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            int v160;
            int v168;
            int v174;
            int v176;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            long v186;
            int v187;
            long v189;
            int v190;
            int v192;
            int v196;
            long v197;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v205;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v219;
            long v224;
            long v226;
            long v229;
            long v230;
            long v232;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            int v252;
            int v253;
            long v262;
            long v270;
            long v271;
            long v272;
            long v273;
            long v276;
            long v287;
            long v289;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[2];
            Object[] v331 = new Object[4];
            Object[] v333 = new Object[4];
            Object[] v334 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v270 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v270 == 0) {
            // goto LABEL_276;
        }
        v270 = v270.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ei == 0) {
            // goto LABEL_4;
        }
        v270 = odd.ei(v270);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H5.class == 0) {
            // goto LABEL_4;
        }
        if (H5.a == 0) {
            // goto LABEL_4;
        }
        H5.a = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = H5.a ^ 0x787B4AEFFD66;
        v270 = (int)(((H5.a ^ 0x787B4AEFFD66) >> 32) >>> 32);
        v270 = 84;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v270 = new Object[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (H5.e == 0) {
            // goto LABEL_4;
        }
        H5.e = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 84;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v270 = new String[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (H5.f == 0) {
            // goto LABEL_4;
        }
        H5.f = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H5.a == 0) {
            // goto LABEL_4;
        }
        H5.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 45;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v272.m256i_i64[0] = v25;
        v272.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v272.m256i_i64[0] == 0) {
            // goto LABEL_276;
        }
        super.<init>(v272.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H5.class == 0) {
            // goto LABEL_4;
        }
        if (H5.d == 0) {
            // goto LABEL_4;
        }
        H5.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v272.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(81788, v291))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v80 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "\u00eb";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v291 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v291 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 81788, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81790, v297))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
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
            v297 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v297);
            v45 = sub_46EF4360ED20(a1, 81790, v104);
        }
        v270 = Cipher.getInstance(v45);
        v271 = (int)(((int)(v270 >>> 32)) >>> 32);
        v271 = 2;
        if (((int)(NativeSupport.raw(81792, v296))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v296 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v296);
            v50 = sub_46EF4360ED20(a1, 81792, v107);
        }
        v272.m256i_i64[0] = v50;
        v272.m256i_i64[0] = SecretKeyFactory.getInstance(v272);
        v272.m256i_i32[2] = 8;
        v54 = new byte[8];
        v272.m256i_i64[1] = v54;
        if (v54 != 0) {
            v272.m256i_i64[2] = v54;
            v272.m256i_i32[6] = 0;
            v56 = HIBYTE(H5.a);
            v273 = (int)(((int)(v56 >>> 32)) >>> 32);
            v273 = (byte)v56;
            if ((v272.m256i_i32[6] >= v54.length) || (v272.m256i_i32[6] < 0)) {
                // label LABEL_264:
                // goto LABEL_277;
            }
            NativeSupport.setByteArrayRegion(v54, v272.m256i_u32[6], 1, v273);
            do {
                v272.m256i_i64[2] = v272.m256i_i64[1];
                v272.m256i_i32[6] = 1;
                v273 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v272.m256i_i64[1] == 0) {
                    // goto LABEL_276;
                }
                v111 = v272.m256i_i64[1].length;
                if ((v272.m256i_i32[6] >= v111) || (v272.m256i_i32[6] < 0)) {
                    // goto LABEL_264;
                }
                NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v326 = *v272.m256i_i8;
                    *v272.m256i_i8 = v326;
                }
                v272.m256i_i32[4] = ++v59;
                v272.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v272.m256i_i64[2] = new DESKeySpec();
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v272.m256i_u64[2]) = *(v272.m256i_u64[1]);
            v272.m256i_i64[1] = v272.m256i_i64[3];
            v272.m256i_i64[2] = v272.m256i_i64[3];
            v272.m256i_i64[3] = v272.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v272.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[0] == 0) {
                // goto LABEL_276;
            }
            v272.m256i_i64[0] = v272.m256i_i64[0].generateSecret(v272.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v118 = new IvParameterSpec();
            v272.m256i_i64[1] = v118;
            if (v118 == 0) {
                // goto LABEL_4;
            }
            v272.m256i_i64[2] = v118;
            v272.m256i_i32[6] = 8;
            v272.m256i_i64[3] = new byte[8];
            if (v272.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v272.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v270 == 0) {
                // label LABEL_276:
                // label LABEL_277:
                // goto LABEL_4;
            }
            v270.init(v271);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v270 = 6;
            v123 = new long[6];
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v270 = 0;
            if (((int)(NativeSupport.raw(81794, v295))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v126 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v295 = v126.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v128 = NewGlobalRef(v295);
                v125 = sub_46EF4360ED20(a1, 81794, v128);
            }
            v270 = sub_46EF4360F510(a1, v125);
            v271 = 0;
            v272.m256i_i32[0] = 8;
            // label LABEL_137:
            v276 = v270;
            v289 = 8;
            if (v125 == 0) {
                // goto LABEL_276;
            }
            v270 = v125.substring(v271);
            if (((int)(NativeSupport.raw(81796, v294))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v137 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v294 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v294);
                v136 = sub_46EF4360ED20(a1, 81796, v139);
            }
            if (v270 != 0) {
                v270 = v270.getBytes(v136);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v271 = 0;
                v272.m256i_i64[0] = v270;
                v272.m256i_i32[2] = 0;
                if (v270 != 0) {
                    if ((v272.m256i_i32[2] < v270.length) && (v272.m256i_i32[2] >= 0)) {
                        v143 = GetPrimitiveArrayCritical(v270, 0);
                        v272.m256i_i32[0] = *(v143 + v272.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v270, v143, 2);
                        v272.m256i_i64[0] = ((long)v272.m256i_u32[0]) << 56;
                        v272.m256i_i64[1] = v270;
                        v272.m256i_i32[4] = 1;
                        if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                            v145 = GetPrimitiveArrayCritical(v270, 0);
                            v272.m256i_i32[2] = *(v145 + v272.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v270, v145, 2);
                            v272.m256i_i64[2] = 2;
                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 48;
                            v272.m256i_i64[1] = v270;
                            if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                v147 = GetPrimitiveArrayCritical(v270, 0);
                                v272.m256i_i32[2] = *(v147 + v272.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v270, v147, 2);
                                v272.m256i_i64[2] = 3;
                                v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 40;
                                v272.m256i_i64[1] = v270;
                                if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                    v149 = GetPrimitiveArrayCritical(v270, 0);
                                    v272.m256i_i32[2] = *(v149 + v272.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v270, v149, 2);
                                    v272.m256i_i64[2] = 4;
                                    v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 32;
                                    v272.m256i_i64[1] = v270;
                                    if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                        v151 = GetPrimitiveArrayCritical(v270, 0);
                                        v272.m256i_i32[2] = *(v151 + v272.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v270, v151, 2);
                                        v272.m256i_i64[2] = 5;
                                        v272.m256i_i64[0] = (int)(v272.m256i_i32[2] << 24);
                                        v272.m256i_i64[1] = v270;
                                        if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                            v153 = GetPrimitiveArrayCritical(v270, 0);
                                            v272.m256i_i32[2] = *(v153 + v272.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v270, v153, 2);
                                            v272.m256i_i64[2] = 6;
                                            v272.m256i_i64[0] = v272.m256i_u8[8] << 16;
                                            v272.m256i_i64[1] = v270;
                                            if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                                v155 = GetPrimitiveArrayCritical(v270, 0);
                                                v272.m256i_i32[2] = *(v155 + v272.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v270, v155, 2);
                                                v272.m256i_i64[2] = 7;
                                                v272.m256i_i64[0] = (int)(v272.m256i_i16[4] << 8);
                                                v272.m256i_i64[1] = v270;
                                                if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                                    v157 = GetPrimitiveArrayCritical(v270, 0);
                                                    v272.m256i_i32[2] = *(v157 + v272.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v270, v157, 2);
                                                    v272.m256i_i64[0] = v272.m256i_u8[8];
                                                    v272.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                    v272.m256i_i64[0] = v272.m256i_i64[2];
                                                    v272.m256i_i32[2] = 8;
                                                    v159 = new byte[8];
                                                    v272.m256i_i64[1] = v159;
                                                    if (v159 != 0) {
                                                        v160 = 0 + 1;
                                                        while (1) {
                                                            v287 = v289;
                                                            v276 = v276;
                                                            v272.m256i_i64[2] = v159;
                                                            v272.m256i_i32[6] = 0;
                                                            v273 = (int)(SHIBYTE(v272.m256i_i64[1]));
                                                            v174 = jni_558(a1);
                                                            if (v272.m256i_i32[6] >= v174) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v159, v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 1;
                                                            v273 = (int)(SBYTE6(v272.m256i_i64[1]));
                                                            v176 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v176) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 2;
                                                            v273 = (int)(SBYTE5(v272.m256i_i64[1]));
                                                            v178 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v178) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 3;
                                                            v180 = (int)(v272.m256i_i64[1] >>> 32);
                                                            v180 = SBYTE4(v272.m256i_i64[1]);
                                                            v181 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v181) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v180);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 4;
                                                            v183 = v272.m256i_i64[1] >> 24;
                                                            v183 = SBYTE3(v272.m256i_i64[1]);
                                                            v184 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v184) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v183);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 5;
                                                            v186 = v272.m256i_i64[1] >> 16;
                                                            v186 = SBYTE2(v272.m256i_i64[1]);
                                                            v187 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v187) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v186);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 6;
                                                            v189 = v272.m256i_i64[1] >> 8;
                                                            v189 = SBYTE1(v272.m256i_i64[1]);
                                                            v190 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v190) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v189);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 7;
                                                            v273 = (int)(((int)(v272.m256i_i64[1] >>> 32)) >>> 32);
                                                            v273 = (byte)v272.m256i_i64[1];
                                                            v192 = v272.m256i_i64[1].length;
                                                            if ((v272.m256i_i32[6] >= v192) || (v272.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[1] = v270;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v272.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v272.m256i_i64[1] = v272.m256i_i64[1].doFinal(v272.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v272.m256i_i32[4] = 0;
                                                            if (v272.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v196 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[4] >= v196) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[2] = *(v197 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v197, 2);
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u32[2]) << 56;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 1;
                                                            v198 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v198) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v199 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v199, 2);
                                                            v272.m256i_i64[3] = 2;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 48;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v200 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v200) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v201 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v201, 2);
                                                            v272.m256i_i64[3] = 3;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 40;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v202 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v202) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v203 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v203, 2);
                                                            v272.m256i_i64[3] = 4;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 32;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v204 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v204) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v205 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v205, 2);
                                                            v272.m256i_i64[3] = 5;
                                                            v272.m256i_i64[1] = (int)(v272.m256i_i32[4] << 24);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v206 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v206) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v207 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v207, 2);
                                                            v272.m256i_i64[3] = 6;
                                                            v272.m256i_i64[1] = v272.m256i_u8[16] << 16;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v208 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v208) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v209 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v209, 2);
                                                            v272.m256i_i64[3] = 7;
                                                            v272.m256i_i64[1] = (int)(v272.m256i_i16[8] << 8);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v210 = v272.m256i_i64[1].length;
                                                            if ((v272.m256i_i32[6] >= v210) || (v272.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v211 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v211, 2);
                                                            v272.m256i_i64[3] = 255;
                                                            v272.m256i_i64[1] = v272.m256i_u8[16];
                                                            *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                            v272.m256i_i64[0] = v272.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v212 = 0 + 1;
                                                            }
                                                            if (v272.m256i_i32[2] != 0) {
                                                                if (v123 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v271) >= v123.length) || ((v271 & 0x80000000) != 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v123, (int)v271, 1, v272.m256i_i64[0]);
                                                                v270 = v287;
                                                                v271 = v276;
                                                                if (((int)v287) < ((int)v276)) {
                                                                    if (v212 == 255) {
                                                                    } else {
                                                                        v252 = v212 + 1;
                                                                    }
                                                                    v271 = v287;
                                                                    v253 = v287 + 8;
                                                                    v272.m256i_i32[0] = v287 + 8;
                                                                    // goto LABEL_137;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(81799, v293))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v224 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v293 = v224.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v226 = NewGlobalRef(v293);
                                                                    v219 = sub_46EF4360ED20(a1, 81799, v226);
                                                                }
                                                                v270 = sub_46EF4360F510(a1, v219);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v270 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v219) >= v270.length) || ((v219 & 0x80000000) != 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v123, (int)v219, 1, v272.m256i_i64[0]);
                                                                v270 = v287;
                                                                v271 = v276;
                                                                if (((int)v287) >= ((int)v276)) {
                                                                    H5.b = v123;
                                                                    v262 = new ConcurrentHashMap();
                                                                    if (v262 != 0) {
                                                                        if (v262 == 0) {
                                                                            // goto LABEL_276;
                                                                        }
                                                                        super.<init>();
                                                                        H5.c = v262;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v212 == 255) {
                                                                    // goto LABEL_228;
                                                                }
                                                                ++v212;
                                                            }
                                                            // label LABEL_228:
                                                            v287 = 0;
                                                            v276 = v276;
                                                            v271 = v287;
                                                            v168 = v287 + 8;
                                                            v272.m256i_i32[0] = v287 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v125 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v270 = v125.substring(v271);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(81800, v292))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v230 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = v230.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v232 = NewGlobalRef(v292);
                                                                v229 = sub_46EF4360ED20(a1, 81800, v232);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v270 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v270 = v270.getBytes(v229);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v271 = v160;
                                                            v272.m256i_i64[0] = v270;
                                                            v272.m256i_i32[2] = 0;
                                                            if (v270 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            if (v272.m256i_i32[2] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[2] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v235 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[0] = *(v235 + v272.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v270, v235, 2);
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u32[0]) << 56;
                                                            v272.m256i_i64[1] = v270;
                                                            v272.m256i_i32[4] = 1;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v237 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v237 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v237, 2);
                                                            v272.m256i_i64[2] = 2;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 48;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v239 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v239, 2);
                                                            v272.m256i_i64[2] = 3;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 40;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v241 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v241, 2);
                                                            v272.m256i_i64[2] = 4;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 32;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v243 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v243, 2);
                                                            v272.m256i_i64[2] = 5;
                                                            v272.m256i_i64[0] = (int)(v272.m256i_i32[2] << 24);
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v245 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v245 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v245, 2);
                                                            v272.m256i_i64[2] = 6;
                                                            v272.m256i_i64[0] = v272.m256i_u8[8] << 16;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v247 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v247, 2);
                                                            v272.m256i_i64[2] = 7;
                                                            v272.m256i_i64[0] = (int)(v272.m256i_i16[4] << 8);
                                                            v272.m256i_i64[1] = v270;
                                                            if ((v272.m256i_i32[4] >= v270.length) || (v272.m256i_i32[4] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v249 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v249, 2);
                                                            *v272.m256i_i8 = v272.m256i_u8[8] | ((int)v272.m256i_u64[0]);
                                                            *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                            v272.m256i_i64[0] = v272.m256i_i64[2];
                                                            v272.m256i_i32[2] = 8;
                                                            v272.m256i_i64[1] = new byte[8];
                                                            v160 = v160 + 1;
                                                            if (v272.m256i_i64[1] == 0) {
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
                    // goto LABEL_264;
                }
            }
            // goto LABEL_276;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
