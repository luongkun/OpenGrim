package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJz
public class CJz implements v8 {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public CJz(S6 arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3777d630  ((Ljava/lang/String;)La/Oo;)
    // lift confidence: low
    public Oo Y(String arg0) {
            long v7;

        v7 = new R8();
        if (v7 != 0) {
            super.<init>(arg0);
        }
            return v7 = new R8();
    }

    // native EA: 0x46ef3777d710  ((Ljava/lang/String;)Ljava/util/List;)
    // lift confidence: low
    public List a(String arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v45;
            long v46;
            long v50;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v65;
            long v70;
            long v71;
            long v74;
            long v76;
            long v78;
            long v85;
            long v90;
            long v99;
            long v101;
            long v105;
            long v107;
            long v112;
            long v113;
            long v116;
            long v122;
            long v132;
            long v146;
            long v148;
            long v150;
            long v152;
            long v160;
            long v166;
            long v178;
            long v182;
            long v186;
            long v188;
            long v193;
            long v194;
            long v198;
            long v201;
            long v209;
            long v221;
            long v229;
            long v230;
            long v235;
            long v237;
            long v239;
            long v247;
            long v253;
            long v259;
            long v262;
            long v266;
            long v268;
            long v272;
            long v275;
            long v281;
            long v283;
            long v295;
            long v299;
            long v300;
            long v302;
            long v304;
            long v306;
            long v314;
            long v320;
            long v323;
            long v326;
            long v330;
            long v332;
            long v336;
            long v344;
            long v346;
            long v353;
            long v361;
            long v367;
            long v370;
            long v372;
            long v378;
            long v380;
            long v381;
            long v383;
            long v390;
            long v394;
            long v397;
            long v401;
            long v404;
            long v407;
            long v409;
            long v415;
            long v417;
            long v419;
            long v422;
            long v425;
            long v430;
            long v435;
            long v439;
            long v441;
            long v447;
            long v450;
            long v452;
            long v457;
            long v458;
            long v462;
            long v463;
            long v466;
            long v468;
            long v475;
            long v480;
            long v489;
            long v491;
            long v497;
            long v506;
            long v508;
            long v512;
            long v514;
            long v516;
            long v523;
            long v528;
            long v537;
            long v539;
            long v545;
            long v546;
            long v548;
            long v555;
            long v560;
            long v568;
            long v570;
            long v576;
            long v578;
            long v580;
            long v586;
            long v591;
            long v600;
            long v602;
            long v606;
            long v612;
            long v616;
            long v620;
            long v621;
            long v635;
            long v636;
            long v637;
            long v638;
            long v639;
            int v640;
            long v641;
            long v642;
            long v644;
            long v645;
            long v646;
            long v647;

        v9 = CJz.a ^ 0x18A2DC076EA0;
        if (((int)(NativeSupport.raw(88504, v635))) == 0) {
            v344 = Object.lookup();
            return null;
            v346 = new Class[3];
            v346[0] = MethodHandles.Lookup.class;
            v346[1] = String.class;
            v346[2] = MethodType.class;
            v353 = MethodType.methodType();
            v344.findStatic();
            v361 = new Class[2];
            v367 = GetStaticObjectField(Long.class);
            v361[0] = v367;
            v361[1] = Long.TYPE;
            v370 = MethodType.methodType();
            v372 = new Object[3];
            v372[0] = v344;
            v372[1] = "Y";
            v372[2] = v370;
            v635 = InternalUtil.invokeMethodHandle();
            v635 = InternalUtil.spreadOf();
            v378 = NewGlobalRef(v635);
            v635 = sub_46EF4360ED20(a1, 88504, v378);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v637 = (int)(v21.booleanValue());
        if (((int)(NativeSupport.raw(88505, v635))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_330;
            }
            if (lookup == 0) {
                // goto LABEL_330;
            }
            v380 = Object.lookup();
            // goto LABEL_330;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_383;
            }
            v383 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_383;
            }
            NativeSupport.raw(a1, v383, 0, MethodHandles.Lookup.class);
            v25 = env;
            if (String.class == 0) {
                // goto LABEL_383;
            }
            NativeSupport.raw(a1, v383, 1, String.class);
            v25 = env;
            if (MethodType.class == 0) {
                // goto LABEL_383;
            }
            NativeSupport.raw(a1, v383, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_330;
            }
            v390 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_330;
            }
            if (CJz.class == 0) {
                // goto LABEL_330;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_330;
            }
            v394 = env;
            if (self.findStatic == 0) {
                // goto LABEL_426;
            }
            v620 = NativeSupport.raw(a1, "a");
            v642 = v380.findStatic();
            // goto LABEL_330;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_383;
            }
            v397 = NativeSupport.raw(a1, 2, Class.class, 0, v620, v390);
            if (Long.class == 0) {
                // goto LABEL_330;
            }
            v401 = env;
            if (Long.TYPE == 0) {
                // label LABEL_429:
                v381 = NativeSupport.raw(a1);
                // label LABEL_384:
                v450 = env;
                if ((NativeSupport.raw(a1, v381, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(88509, v635))) == 0) {
                        v466 = Object.lookup();
                        return null;
                        v468 = new Class[3];
                        v468[0] = MethodHandles.Lookup.class;
                        v468[1] = String.class;
                        v468[2] = MethodType.class;
                        v475 = MethodType.methodType();
                        return null;
                        v466.findStatic();
                        return null;
                        v480 = new Class[3];
                        v480[0] = Object.class;
                        v480[1] = Long.TYPE;
                        v480[2] = Long.TYPE;
                        v489 = MethodType.methodType();
                        v491 = new Object[3];
                        v491[0] = v466;
                        v491[1] = "Y";
                        v491[2] = v489;
                        v635 = InternalUtil.invokeMethodHandle();
                        v635 = InternalUtil.spreadOf();
                        v497 = NewGlobalRef(v635);
                        v635 = sub_46EF4360ED20(a1, 88509, v497);
                    }
                    v452 = new Object[3];
                    v452[0] = v381;
                    // goto LABEL_389;
                }
                // label LABEL_453:
                v463 = env;
                // goto LABEL_454;
                // label LABEL_452:
                NativeSupport.raw(a1);
                // goto LABEL_453;
            }
            v404 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v397[0] = v404;
            v397[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_330;
            }
            v407 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_330;
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_383;
            }
            v409 = NativeSupport.raw(a1, 3, Object.class, 0, v397);
            v409[0] = v380;
            v409[1] = "r";
            v409[2] = v407;
            if (InternalUtil.class == 0) {
                // goto LABEL_330;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_330;
            }
            v635 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_330;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_330;
            }
            v635 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_330;
            }
            v415 = NewGlobalRef(v635);
            v635 = sub_46EF4360ED20(a1, 88505, v415);
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_383;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_330;
        }
        if (Long.class == 0) {
            // goto LABEL_330;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_330;
        }
        v32 = Long.valueOf();
        v26[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        v33 = Long.valueOf();
        v26[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_330;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_330;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_330;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        if (((int)(NativeSupport.raw(88507, v635))) != 0) {
            // goto LABEL_30;
        }
        // label LABEL_330:
        v381 = NativeSupport.exceptionOccurred();
        // goto LABEL_384;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_383;
        }
        v419 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        // label LABEL_383:
        v381 = NativeSupport.raw(a1);
        // goto LABEL_384;
        NativeSupport.raw(a1, v419, 2, v422);
        if (methodType == 0) {
            // goto LABEL_330;
        }
        v425 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        // goto LABEL_330;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_330;
        }
        v394 = env;
        v621 = NativeSupport.raw(a1, "a");
        v417.findStatic();
        // goto LABEL_330;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_383;
        }
        v430 = NativeSupport.raw(a1, 3, Class.class, 0, v621, v425);
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_383;
        }
        NativeSupport.raw(a1, v430, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_330;
        }
        v401 = env;
        v435 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v430[1] = v435;
        v430[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_330;
        }
        v439 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        v25 = env;
        v441 = NativeSupport.raw(a1, 3, Object.class, 0, v430);
        v441[0] = v417;
        v441[1] = "\u00de";
        v441[2] = v439;
        v635 = InternalUtil.invokeMethodHandle();
        v635 = InternalUtil.spreadOf();
        v447 = NewGlobalRef(v635);
        v635 = sub_46EF4360ED20(a1, 88507, v447);
        // label LABEL_30:
        v25 = env;
        v39 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
        v39[0] = v37;
        v45 = Long.valueOf();
        v39[1] = v45;
        v46 = Long.valueOf();
        v39[2] = v46;
        v50 = InternalUtil.invokeSpread();
        if (v50 != 0) {
            v638 = v637;
            if ((v637 == 0) || (arg0 != 0)) {
                if (arg0 == 0) {
                    // goto LABEL_512;
                }
                v637 = arg0.toLowerCase(&Locale.ROOT);
            } else {
                if (((int)(NativeSupport.raw(88513, v646))) != 0) {
                    // goto LABEL_46;
                }
                v506 = NativeSupport.newString(0);
                v508 = NativeSupport.exceptionOccurred();
                v450 = env;
                if ((NativeSupport.raw(a1, v508, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(88514, v635))) == 0) {
                        v514 = Object.lookup();
                        return null;
                        v516 = new Class[3];
                        v516[0] = MethodHandles.Lookup.class;
                        v516[1] = String.class;
                        v516[2] = MethodType.class;
                        v523 = MethodType.methodType();
                        return null;
                        v514.findStatic();
                        return null;
                        v528 = new Class[3];
                        v528[0] = Object.class;
                        v528[1] = Long.TYPE;
                        v528[2] = Long.TYPE;
                        v537 = MethodType.methodType();
                        v539 = new Object[3];
                        v539[0] = v514;
                        v539[1] = "Y";
                        v539[2] = v537;
                        v635 = InternalUtil.invokeMethodHandle();
                        v635 = InternalUtil.spreadOf();
                        v545 = NewGlobalRef(v635);
                        v635 = sub_46EF4360ED20(a1, 88514, v545);
                    }
                    v452 = new Object[3];
                    v452[0] = v508;
                    // label LABEL_389:
                    v457 = Long.valueOf();
                    v452[1] = v457;
                    v458 = Long.valueOf();
                    v452[2] = v458;
                    v462 = InternalUtil.invokeSpread();
                    if (v462 == 0) {
                        // goto LABEL_428;
                    }
                    v463 = env;
                    // label LABEL_454:
                    NativeSupport.raw(a1);
                    return null;
                }
                // goto LABEL_453;
                // goto LABEL_452;
                v546 = NewGlobalRef(v646);
                v51 = sub_46EF4360ED20(a1, 88513, v546);
            }
            // label LABEL_46:
            if (((int)(NativeSupport.raw(88515, v635))) == 0) {
                v512 = Object.lookup();
                return null;
                v548 = new Class[3];
                v548[0] = MethodHandles.Lookup.class;
                v548[1] = String.class;
                v548[2] = MethodType.class;
                v555 = MethodType.methodType();
                return null;
                v636 = v512.findStatic();
                v560 = new Class[2];
                v560[0] = Long.TYPE;
                v560[1] = Long.TYPE;
                v568 = MethodType.methodType();
                v570 = new Object[3];
                v570[0] = v512;
                v570[1] = "r";
                v570[2] = v568;
                v635 = InternalUtil.invokeMethodHandle();
                v635 = InternalUtil.spreadOf();
                v576 = NewGlobalRef(v635);
                v635 = sub_46EF4360ED20(a1, 88515, v576);
            }
            v53 = new Object[2];
            v58 = Long.valueOf();
            v53[0] = v58;
            v59 = Long.valueOf();
            v53[1] = v59;
            v63 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(88517, v635))) == 0) {
                v578 = Object.lookup();
                return null;
                v580 = new Class[3];
                v580[0] = MethodHandles.Lookup.class;
                v580[1] = String.class;
                v580[2] = MethodType.class;
                v586 = MethodType.methodType();
                return null;
                v636 = v578.findStatic();
                return null;
                v591 = new Class[3];
                v591[0] = Object.class;
                v591[1] = Long.TYPE;
                v591[2] = Long.TYPE;
                v600 = MethodType.methodType();
                v602 = new Object[3];
                v602[0] = v578;
                v602[1] = "\u00de";
                v602[2] = v600;
                v635 = InternalUtil.invokeMethodHandle();
                v635 = InternalUtil.spreadOf();
                v606 = NewGlobalRef(v635);
                v635 = sub_46EF4360ED20(a1, 88517, v606);
            }
            v65 = new Object[3];
            v65[0] = v63;
            v70 = Long.valueOf();
            v65[1] = v70;
            v71 = Long.valueOf();
            v65[2] = v71;
            v74 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(88519, v635))) == 0) {
                v76 = Object.lookup();
                return null;
                v78 = new Class[3];
                v78[0] = MethodHandles.Lookup.class;
                v78[1] = String.class;
                v78[2] = MethodType.class;
                v85 = MethodType.methodType();
                return null;
                v641 = v76.findStatic();
                return null;
                v90 = new Class[3];
                v90[0] = Object.class;
                v90[1] = Long.TYPE;
                v90[2] = Long.TYPE;
                v99 = MethodType.methodType();
                v101 = new Object[3];
                v101[0] = v76;
                v101[1] = "\u00de";
                v101[2] = v99;
                v635 = InternalUtil.invokeMethodHandle();
                v635 = InternalUtil.spreadOf();
                v105 = NewGlobalRef(v635);
                v635 = sub_46EF4360ED20(a1, 88519, v105);
            }
            v107 = new Object[3];
            v107[0] = v74;
            v112 = Long.valueOf();
            v107[1] = v112;
            v113 = Long.valueOf();
            v107[2] = v113;
            v116 = InternalUtil.invokeSpread();
            if (v116 != 0) {
                v637 = v116.stream();
                v638 = CJz.a >> 48;
                v639 = ((int)((CJz.a ^ 0x6E52BE776BAB) >> 16)) >> 16;
                v640 = CJz.a ^ 0xBE776BAB;
                if (((int)(NativeSupport.raw(88520, v635))) == 0) {
                    v645 = Object.lookup();
                    v122 = new Class[1];
                    v122[0] = Object.class;
                    v644 = MethodType.methodType();
                    return null;
                    v132 = new Class[4];
                    v132[0] = Short.TYPE;
                    v132[1] = Short.TYPE;
                    v132[2] = Integer.TYPE;
                    v132[3] = CEs.class;
                    v612 = (int)(((int)(v132 >>> 32)) >>> 32);
                    v146 = MethodType.methodType();
                    v612 = 6;
                    v647 = MethodHandleNatives.linkMethodHandleConstant();
                    v148 = new Class[1];
                    v148[0] = CEs.class;
                    v150 = MethodType.methodType();
                    return null;
                    v152 = new Class[6];
                    v152[0] = MethodHandles.Lookup.class;
                    v152[1] = String.class;
                    v152[2] = MethodType.class;
                    v152[3] = MethodType.class;
                    v152[4] = MethodHandle.class;
                    v152[5] = MethodType.class;
                    v160 = MethodType.methodType();
                    return null;
                    v645 = v645.findStatic();
                    return null;
                    v166 = new Class[3];
                    v166[0] = Short.TYPE;
                    v166[1] = Short.TYPE;
                    v166[2] = Integer.TYPE;
                    v178 = MethodType.methodType();
                    v182 = new Object[6];
                    v182[0] = v645;
                    v182[1] = "apply";
                    v182[2] = v178;
                    v182[3] = v644;
                    v182[4] = v647;
                    v182[5] = v150;
                    v635 = InternalUtil.invokeMethodHandle();
                    v635 = InternalUtil.spreadOf();
                    v186 = NewGlobalRef(v635);
                    v635 = sub_46EF4360ED20(a1, 88520, v186);
                }
                v188 = new Object[3];
                v193 = Short.valueOf();
                v188[0] = v193;
                v194 = Short.valueOf();
                v188[1] = v194;
                v198 = Integer.valueOf();
                v188[2] = v198;
                v201 = InternalUtil.invokeSpread();
                if (v637 != 0) {
                    v637 = v637.map(v201);
                    v638 = CJz.a ^ 0x2206ED05758F;
                    if (((int)(NativeSupport.raw(88524, v635))) == 0) {
                        v644 = Object.lookup();
                        v209 = new Class[1];
                        v209[0] = Object.class;
                        v641 = MethodType.methodType();
                        v221 = new Class[2];
                        v221[0] = Long.TYPE;
                        v221[1] = String.class;
                        v229 = MethodType.methodType();
                        v230 = MethodHandleNatives.linkMethodHandleConstant();
                        v235 = new Class[1];
                        v235[0] = String.class;
                        v237 = MethodType.methodType();
                        return null;
                        v239 = new Class[6];
                        v239[0] = MethodHandles.Lookup.class;
                        v239[1] = String.class;
                        v239[2] = MethodType.class;
                        v239[3] = MethodType.class;
                        v239[4] = MethodHandle.class;
                        v239[5] = MethodType.class;
                        v247 = MethodType.methodType();
                        return null;
                        v644 = v644.findStatic();
                        return null;
                        v253 = new Class[1];
                        v253[0] = Long.TYPE;
                        v259 = MethodType.methodType();
                        v262 = new Object[6];
                        v262[0] = v644;
                        v262[1] = "test";
                        v262[2] = v259;
                        v262[3] = v641;
                        v262[4] = v230;
                        v262[5] = v237;
                        v635 = InternalUtil.invokeMethodHandle();
                        v635 = InternalUtil.spreadOf();
                        v266 = NewGlobalRef(v635);
                        v635 = sub_46EF4360ED20(a1, 88524, v266);
                    }
                    v268 = new Object[1];
                    v272 = Long.valueOf();
                    v268[0] = v272;
                    v275 = InternalUtil.invokeSpread();
                    if (v637 != 0) {
                        v637 = v637.filter(v275);
                        if (((int)(NativeSupport.raw(88525, v635))) == 0) {
                            v644 = Object.lookup();
                            v281 = env;
                            NativeSupport.raw(a1, Boolean.class);
                            v283 = new Class[1];
                            v283[0] = Object.class;
                            v645 = MethodType.methodType();
                            v295 = new Class[2];
                            v295[0] = String.class;
                            v295[1] = String.class;
                            v616 = (int)(((int)(v295 >>> 32)) >>> 32);
                            v299 = MethodType.methodType();
                            v616 = 6;
                            v300 = MethodHandleNatives.linkMethodHandleConstant();
                            v302 = new Class[1];
                            v302[0] = String.class;
                            v304 = MethodType.methodType();
                            return null;
                            v306 = new Class[6];
                            v306[0] = MethodHandles.Lookup.class;
                            v306[1] = String.class;
                            v306[2] = MethodType.class;
                            v306[3] = MethodType.class;
                            v306[4] = MethodHandle.class;
                            v306[5] = MethodType.class;
                            v314 = MethodType.methodType();
                            return null;
                            v636 = v644.findStatic();
                            return null;
                            v320 = new Class[1];
                            v320[0] = String.class;
                            v323 = MethodType.methodType();
                            v326 = new Object[6];
                            v326[0] = v644;
                            v326[1] = "test";
                            v326[2] = v323;
                            v326[3] = v645;
                            v326[4] = v300;
                            v326[5] = v304;
                            v635 = InternalUtil.invokeMethodHandle();
                            v635 = InternalUtil.spreadOf();
                            v330 = NewGlobalRef(v635);
                            v635 = sub_46EF4360ED20(a1, 88525, v330);
                        }
                        v332 = new Object[1];
                        v332[0] = v51;
                        v336 = InternalUtil.invokeSpread();
                        if (v637 != 0) {
                            v637 = v637.filter(v336);
                            if (v637 != 0) {
                                v637 = v637.sorted(&String.CASE_INSENSITIVE_ORDER);
                                if (v637 != 0) {
                                    v637 = v637.toList();
                                    return null;
                                }
                            }
                        }
                    }
                }
                // label LABEL_428:
                return null;
            }
            // label LABEL_512:
            // goto LABEL_428;
        }
        v637 = List.of();
        return null;
        // goto LABEL_330;
        // goto LABEL_383;
        // goto LABEL_330;
        // goto LABEL_383;
        // goto LABEL_429;
        // label LABEL_426:
        v381 = NativeSupport.raw(a1);
        // goto LABEL_384;
    }

    // native EA: 0x46ef37784c90  ((Ljava/lang/String;Ljava/lang/String;)Z)
    // lift confidence: medium
    private static boolean lambda$suggestions$2(String arg0, String arg1) {
            long v14;

        v14 = arg1.toLowerCase(Locale.ROOT);
        if (v14 != 0) {
            v14 = v14.startsWith(arg0);
            return false;
        }
        // goto LABEL_12;
    }

    // native EA: 0x46ef37784e90  ((JLjava/lang/String;)Z)
    // lift confidence: low
    private static boolean lambda$suggestions$1(long arg0, String arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v26;
            long v32;
            long v33;
            long v35;
            long v37;
            long v39;
            long v46;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v78;
            long v79;
            long v81;
            long v83;
            long v85;
            long v89;
            long v91;
            long v96;
            long v98;
            long v107;
            long v114;
            long v120;
            long v122;
            long v125;
            long v128;
            long v129;
            long v133;
            long v136;
            long v139;
            long v146;
            long v147;
            long v149;
            long v151;
            long v153;
            long v156;
            long v160;
            long v166;
            long v167;
            long v177;
            long v180;
            long v182;
            long v183;
            long v189;
            long v190;
            long v194;
            long v196;
            long v197;
            long v199;
            long v206;
            long v208;
            long v213;
            long v214;
            long v219;
            long v221;
            long v224;
            long v225;
            long v228;
            long v233;
            long v234;
            long v238;
            long v239;
            long v242;
            long v244;
            long v251;
            long v256;
            long v265;
            long v267;
            long v273;
            long v276;
            long v281;
            long v287;
            long v294;
            long v305;
            long v306;
            long v312;
            long v314;
            long v316;
            long v319;
            long v320;
            long v322;
            long v326;
            long v327;
            long v331;
            long v334;
            long v338;
            long v346;
            long v347;
            long v349;
            long v351;
            long v353;
            long v357;
            long v362;
            long v371;
            long v372;
            long v383;
            long v387;
            long v399;
            long v414;
            long v415;
            long v421;
            long v424;
            long v428;
            long v432;
            long v433;
            long v437;
            long v440;
            long v443;
            long v453;
            long v454;
            long v456;
            long v458;
            long v460;
            long v464;
            long v469;
            long v479;
            long v480;
            long v500;
            long v508;
            long v527;
            long v528;
            long v530;
            long v534;
            long v536;
            long v539;
            long v546;
            long v560;
            long v561;
            long v569;
            long v586;
            long v587;
            long v589;
            long v591;
            long v593;
            long v597;
            long v602;
            long v616;
            long v628;
            long v629;
            long v631;
            long v635;
            long v637;
            long v640;
            long v656;
            long v657;
            long v673;
            long v675;
            long v681;
            long v684;
            long v688;
            long v690;
            long v692;
            long v699;
            long v701;
            long v705;
            long v706;
            long v710;
            long v712;
            long v715;
            long v717;
            long v723;
            long v725;
            long v731;
            long v732;
            long v736;
            long v738;
            long v743;
            long v745;
            long v748;
            long v751;
            long v752;
            long v754;
            long v756;
            long v759;
            long v763;
            long v764;
            long v765;

        v10 = CJz.a ^ arg0;
        if (((int)(NativeSupport.raw(88506, v763))) == 0) {
            v37 = Object.lookup();
            return false;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v37.findStatic();
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v37;
            v65[1] = "Y";
            v65[2] = v63;
            v763 = InternalUtil.invokeMethodHandle();
            v763 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v763);
            v763 = sub_46EF4360ED20(a1, 88506, v71);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v759 = (int)(v22.booleanValue());
        v764 = v759;
        if (((int)(NativeSupport.raw(88508, v763))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            v33 = NativeSupport.exceptionOccurred();
            v35 = env;
            if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                // goto LABEL_513;
            }
            // goto LABEL_64;
            // goto LABEL_512;
        }
        if (lookup != 0) {
            v73 = Object.lookup();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
                // goto LABEL_512;
            }
            v78 = env;
            v79 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            if (MethodHandles.Lookup.class == 0) {
                v33 = NativeSupport.raw(a1);
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v83 = env;
            if (String.class == 0) {
                v33 = NativeSupport.raw(a1);
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v79, 1, String.class);
            v85 = env;
            if (MethodType.class == 0) {
                v33 = NativeSupport.raw(a1);
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v79, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
                // goto LABEL_512;
            }
            if (CJz.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            if (MethodHandles.Lookup.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v107 = env;
            if (self.findStatic == 0) {
                v33 = NativeSupport.raw(a1);
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v743 = NativeSupport.raw(a1, "a");
            v765 = v73.findStatic();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v33 = NativeSupport.exceptionOccurred();
            v35 = env;
            if (Pl.class == 0) {
                // goto LABEL_512;
            }
            if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                // goto LABEL_513;
            }
            // goto LABEL_64;
            v128 = env;
            if (Class.class == 0) {
                v33 = NativeSupport.raw(a1);
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v129 = NativeSupport.raw(a1, 2, Class.class, 0, v743, v89);
            if (Long.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v133 = env;
            if (Long.TYPE == 0) {
                v33 = NativeSupport.raw(a1);
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v129[0] = v136;
            v129[1] = Long.TYPE;
            if (MethodType.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v166 = env;
            if (Object.class == 0) {
                v33 = NativeSupport.raw(a1);
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v167 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
            v167[0] = v73;
            v167[1] = "r";
            v167[2] = v139;
            if (InternalUtil.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v763 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v763 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v316 = NewGlobalRef(v763);
            v763 = sub_46EF4360ED20(a1, 88508, v316);
            // label LABEL_18:
            v25 = env;
            v26 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_207;
            }
            if (Long.class == 0) {
                // goto LABEL_207;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_207;
            }
            v32 = Long.valueOf();
            v26[0] = v32;
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
                // goto LABEL_512;
            }
            v91 = Long.valueOf();
            v26[1] = v91;
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
                // label LABEL_512:
                NativeSupport.raw(a1);
                // goto LABEL_513;
            }
            // label LABEL_207:
            v122 = NativeSupport.exceptionOccurred();
            // goto LABEL_208;
            v98 = v96.method();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            if (((int)(NativeSupport.raw(88511, v763))) == 0) {
                if (Object.class == 0) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                if (lookup == 0) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v125 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
                v146 = env;
                if (Class.class == 0) {
                    v33 = NativeSupport.raw(a1);
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v147 = NativeSupport.raw(a1, 3, Class.class, 0);
                v149 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v33 = NativeSupport.raw(a1);
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
                v151 = env;
                if (String.class == 0) {
                    v33 = NativeSupport.raw(a1);
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                NativeSupport.raw(a1, v147, 1, String.class);
                v153 = env;
                if (MethodType.class == 0) {
                    v33 = NativeSupport.raw(a1);
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                NativeSupport.raw(a1, v147, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v156 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
                if (MethodHandles.Lookup.class == 0) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v294 = env;
                if (self.findStatic == 0) {
                    v33 = NativeSupport.raw(a1);
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v748 = NativeSupport.raw(a1, "a");
                v125.findStatic();
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
                v319 = env;
                if (Class.class == 0) {
                    v33 = NativeSupport.raw(a1);
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v320 = NativeSupport.raw(a1, 3, Class.class, 0, v748, v156);
                v322 = env;
                if (Object.class == 0) {
                    v33 = NativeSupport.raw(a1);
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                NativeSupport.raw(a1, v320, 0, Object.class);
                if (Long.class == 0) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v326 = env;
                if (Long.TYPE == 0) {
                    v33 = NativeSupport.raw(a1);
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v320[1] = v327;
                v320[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v331 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v371 = env;
                if (Object.class == 0) {
                    v33 = NativeSupport.raw(a1);
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v372 = NativeSupport.raw(a1, 3, Object.class, 0, v320);
                v372[0] = v125;
                v372[1] = "\u00de";
                v372[2] = v331;
                if (InternalUtil.class == 0) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v763 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                if (InternalUtil.spreadOf == 0) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v763 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v35 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_64;
                }
                v424 = NewGlobalRef(v763);
                v763 = sub_46EF4360ED20(a1, 88511, v424);
            }
            v25 = env;
            v114 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
            v114[0] = v98;
            v120 = Long.valueOf();
            v114[1] = v120;
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v160 = Long.valueOf();
            v114[2] = v160;
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            v177 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_64;
            }
            if (v177 == 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(88512, v763))) != 0) {
                // goto LABEL_360;
            }
            if (Object.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v334 = Object.lookup();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // label LABEL_880:
                NativeSupport.raw(a1);
                // goto LABEL_513;
            }
            v33 = NativeSupport.exceptionOccurred();
            v314 = env;
            if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                // goto LABEL_64;
            }
            if ((v33 instanceof Pl) == 0) {
                // goto LABEL_513;
            }
            // goto LABEL_405;
            // goto LABEL_880;
            v346 = env;
            if (Class.class == 0) {
                v33 = NativeSupport.raw(a1);
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v347 = NativeSupport.raw(a1, 3, Class.class, 0);
            v349 = env;
            if (MethodHandles.Lookup.class == 0) {
                v33 = NativeSupport.raw(a1);
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            NativeSupport.raw(a1, v347, 0, MethodHandles.Lookup.class);
            v351 = env;
            if (String.class == 0) {
                v33 = NativeSupport.raw(a1);
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            NativeSupport.raw(a1, v347, 1, String.class);
            v353 = env;
            if (MethodType.class == 0) {
                v33 = NativeSupport.raw(a1);
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            NativeSupport.raw(a1, v347, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v357 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v33 = NativeSupport.exceptionOccurred();
            v314 = env;
            if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                // goto LABEL_64;
            }
            if ((v33 instanceof Pl) == 0) {
                // goto LABEL_513;
            }
            // goto LABEL_405;
            // goto LABEL_880;
            if (MethodHandles.Lookup.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v399 = env;
            if (self.findStatic == 0) {
                v33 = NativeSupport.raw(a1);
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v751 = NativeSupport.raw(a1, "a");
            v334.findStatic();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v33 = NativeSupport.exceptionOccurred();
            v314 = env;
            if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                // goto LABEL_64;
            }
            if ((v33 instanceof Pl) == 0) {
                // goto LABEL_513;
            }
            // goto LABEL_405;
            // goto LABEL_880;
            v432 = env;
            if (Class.class == 0) {
                v33 = NativeSupport.raw(a1);
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v433 = NativeSupport.raw(a1, 2, Class.class, 0, v751, v357);
            if (Long.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v437 = env;
            if (Long.TYPE == 0) {
                v33 = NativeSupport.raw(a1);
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v440 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v433[0] = v440;
            v433[1] = Long.TYPE;
            if (MethodType.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v443 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v479 = env;
            if (Object.class == 0) {
                v33 = NativeSupport.raw(a1);
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v480 = NativeSupport.raw(a1, 3, Object.class, 0, v433);
            v480[0] = v334;
            v480[1] = "r";
            v480[2] = v443;
            if (InternalUtil.class == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v763 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            if (InternalUtil.spreadOf == 0) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v763 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v33 = NativeSupport.exceptionOccurred();
                v314 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    // goto LABEL_64;
                }
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_405;
                // goto LABEL_880;
            }
            v546 = NewGlobalRef(v763);
            v763 = sub_46EF4360ED20(a1, 88512, v546);
            // label LABEL_360:
            v305 = env;
            if (Object.class != 0) {
                v306 = NativeSupport.raw(a1, 2, Object.class, 0, v114);
                v312 = Long.valueOf();
                v306[0] = v312;
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // label LABEL_405:
                    // goto LABEL_252;
                    // goto LABEL_880;
                }
                v362 = Long.valueOf();
                v306[1] = v362;
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                }
                v383 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                }
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                }
                if (((int)(NativeSupport.raw(88516, v763))) == 0) {
                    if (Object.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    if (lookup == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v428 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                    v453 = env;
                    if (Class.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v454 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v456 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    NativeSupport.raw(a1, v454, 0, MethodHandles.Lookup.class);
                    v458 = env;
                    if (String.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    NativeSupport.raw(a1, v454, 1, String.class);
                    v460 = env;
                    if (MethodType.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    NativeSupport.raw(a1, v454, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v464 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                    if (MethodHandles.Lookup.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v500 = env;
                    if (self.findStatic == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v752 = NativeSupport.raw(a1, "a");
                    v765 = v428.findStatic();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                    v527 = env;
                    if (Class.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v528 = NativeSupport.raw(a1, 3, Class.class, 0, v752, v464);
                    v530 = env;
                    if (Object.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    NativeSupport.raw(a1, v528, 0, Object.class);
                    if (Long.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v534 = env;
                    if (Long.TYPE == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v536 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v528[1] = v536;
                    v528[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v539 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v560 = env;
                    if (Object.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v561 = NativeSupport.raw(a1, 3, Object.class, 0, v528);
                    v561[0] = v428;
                    v561[1] = "\u00de";
                    v561[2] = v539;
                    if (InternalUtil.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v763 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v763 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v602 = NewGlobalRef(v763);
                    v763 = sub_46EF4360ED20(a1, 88516, v602);
                }
                v414 = env;
                if (Object.class == 0) {
                    // goto LABEL_941;
                }
                v415 = NativeSupport.raw(a1, 3, Object.class, 0, v306);
                v415[0] = v383;
                if (Long.class == 0) {
                    // goto LABEL_945;
                }
                if (Long.class == 0) {
                    // goto LABEL_945;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_945;
                }
                v421 = Long.valueOf();
                v415[1] = v421;
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                }
                v469 = Long.valueOf();
                v415[2] = v469;
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_945;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_945;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_945;
                }
                v508 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                }
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                }
                if (((int)(NativeSupport.raw(88518, v763))) == 0) {
                    if (Object.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    if (lookup == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v569 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                    v586 = env;
                    if (Class.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v587 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v589 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    NativeSupport.raw(a1, v587, 0, MethodHandles.Lookup.class);
                    v591 = env;
                    if (String.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    NativeSupport.raw(a1, v587, 1, String.class);
                    v593 = env;
                    if (MethodType.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    NativeSupport.raw(a1, v587, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v597 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                    if (MethodHandles.Lookup.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v616 = env;
                    if (self.findStatic == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v754 = NativeSupport.raw(a1, "a");
                    v765 = v569.findStatic();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                    v628 = env;
                    if (Class.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v629 = NativeSupport.raw(a1, 3, Class.class, 0, v754, v597);
                    v631 = env;
                    if (Object.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    NativeSupport.raw(a1, v629, 0, Object.class);
                    if (Long.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v635 = env;
                    if (Long.TYPE == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v637 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v629[1] = v637;
                    v629[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v640 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v656 = env;
                    if (Object.class == 0) {
                        v33 = NativeSupport.raw(a1);
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v657 = NativeSupport.raw(a1, 3, Object.class, 0, v629);
                    v657[0] = v569;
                    v657[1] = "\u00de";
                    v657[2] = v640;
                    if (InternalUtil.class == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v763 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        v33 = NativeSupport.exceptionOccurred();
                        v314 = env;
                        if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                            // goto LABEL_64;
                        }
                        if ((v33 instanceof Pl) == 0) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_405;
                        // goto LABEL_880;
                    }
                    v33 = NativeSupport.exceptionOccurred();
                    v314 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    if ((v33 instanceof Pl) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_405;
                    // goto LABEL_880;
                    v673 = NewGlobalRef(v763);
                    v763 = sub_46EF4360ED20(a1, 88518, v673);
                }
                v414 = env;
                if (Object.class == 0) {
                    // goto LABEL_941;
                }
                v675 = NativeSupport.raw(a1, 3, Object.class, 0, v415);
                v675[0] = v508;
                if (Long.class == 0) {
                    // goto LABEL_945;
                }
                if (Long.class == 0) {
                    // goto LABEL_945;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_945;
                }
                v681 = Long.valueOf();
                v675[1] = v681;
                if (NativeSupport.hasException()) {
                    v33 = NativeSupport.exceptionOccurred();
                    v387 = env;
                    if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                        // goto LABEL_64;
                    }
                    // goto LABEL_948;
                    // label LABEL_950:
                    NativeSupport.raw(a1);
                    // goto LABEL_301;
                }
                v684 = Long.valueOf();
                v675[2] = v684;
                if (NativeSupport.hasException()) {
                    // goto LABEL_945;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_945;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_945;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_945;
                }
                v688 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_945;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_945;
                }
                if (((int)(NativeSupport.raw(88521, v763))) != 0) {
                    // label LABEL_925:
                    v414 = env;
                    v725 = NativeSupport.raw(a1, 3, Object.class, 0, v675);
                    v725[0] = v688;
                    if (Long.class == 0) {
                        // goto LABEL_945;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_945;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_945;
                    }
                    v731 = Long.valueOf();
                    v725[1] = v731;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_945;
                    }
                    v732 = Long.valueOf();
                    v725[2] = v732;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_945;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_945;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_945;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_945;
                    }
                    v736 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_945;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_945;
                    }
                    if (String.class == 0) {
                        // goto LABEL_945;
                    }
                    if (self.equalsIgnoreCase == 0) {
                        // goto LABEL_945;
                    }
                    if (v33 != 0) {
                        v759 = v33.equalsIgnoreCase(v736);
                        return false;
                        // goto LABEL_945;
                    }
                    v710 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_945;
                    // label LABEL_951:
                    v738 = NativeSupport.raw(a1);
                    // goto LABEL_946;
                    // goto LABEL_941;
                }
                if (Object.class == 0) {
                    // goto LABEL_945;
                }
                if (lookup == 0) {
                    // goto LABEL_945;
                }
                v690 = Object.lookup();
                // goto LABEL_945;
                v414 = env;
                if (Class.class == 0) {
                    // goto LABEL_941;
                }
                v692 = NativeSupport.raw(a1, 3, Class.class, 0);
                v414 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_941;
                }
                NativeSupport.raw(a1, v692, 0, MethodHandles.Lookup.class);
                v414 = env;
                if (String.class == 0) {
                    // goto LABEL_941;
                }
                NativeSupport.raw(a1, v692, 1, String.class);
                v414 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_941;
                }
                NativeSupport.raw(a1, v692, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_945;
                }
                v699 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_945;
                }
                // goto LABEL_945;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_945;
                }
                v701 = env;
                if (self.findStatic == 0) {
                    v738 = NativeSupport.raw(a1);
                    // goto LABEL_946;
                }
                v756 = NativeSupport.raw(a1, "a");
                v765 = v690.findStatic();
                // goto LABEL_945;
                v414 = env;
                // label LABEL_941:
                v738 = NativeSupport.raw(a1);
                // label LABEL_946:
                v387 = env;
                if (Pl.class == 0) {
                    // goto LABEL_950;
                }
                if ((NativeSupport.raw(a1, v738, Pl.class)) == 0) {
                    // label LABEL_948:
                    if ((v738 instanceof Pl) == 0) {
                        // goto LABEL_265;
                    }
                    // goto LABEL_405;
                }
                // goto LABEL_210;
                NativeSupport.raw(a1, v705, 0, v706);
                v710 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_951;
                }
                v712 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v705[1] = v712;
                v705[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_945;
                }
                v715 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_945;
                }
                v414 = env;
                if (Object.class == 0) {
                    // goto LABEL_941;
                }
                v717 = NativeSupport.raw(a1, 3, Object.class, 0, v705);
                v717[0] = v690;
                v717[1] = "\u00de";
                v717[2] = v715;
                if (InternalUtil.class == 0) {
                    // goto LABEL_945;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_945;
                }
                v763 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_945;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_945;
                }
                v763 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_945;
                }
                v723 = NewGlobalRef(v763);
                v763 = sub_46EF4360ED20(a1, 88521, v723);
                // goto LABEL_925;
                // label LABEL_945:
                v738 = NativeSupport.exceptionOccurred();
                // goto LABEL_946;
                v338 = NativeSupport.exceptionOccurred();
            } else {
                v338 = NativeSupport.raw(a1);
            }
            v387 = env;
            if (Pl.class == 0) {
                // goto LABEL_950;
            }
            if ((NativeSupport.raw(a1, v338, Pl.class)) == 0) {
                if ((v338 instanceof Pl) != 0) {
                    // goto LABEL_251;
                }
                // goto LABEL_265;
            }
            // label LABEL_210:
            // goto LABEL_211;
            v33 = NativeSupport.exceptionOccurred();
            v314 = env;
            if (Pl.class == 0) {
                // goto LABEL_880;
            }
            if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                // goto LABEL_64;
            }
            if ((v33 instanceof Pl) != 0) {
                // goto LABEL_405;
            }
            // label LABEL_513:
            Throw(v33);
            return false;
            // goto LABEL_207;
            v122 = NativeSupport.raw(a1);
            // label LABEL_208:
            v180 = env;
            if (Pl.class == 0) {
                // goto LABEL_264;
            }
            if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
                // goto LABEL_265;
            }
            // goto LABEL_210;
            v33 = NativeSupport.raw(a1);
            v35 = env;
            if (Pl.class == 0) {
                // goto LABEL_512;
            }
            if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                // goto LABEL_513;
            }
        } else {
            v33 = NativeSupport.exceptionOccurred();
            v35 = env;
            if (Pl.class == 0) {
                // goto LABEL_512;
            }
            if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                // goto LABEL_513;
            }
        }
        // label LABEL_64:
        // label LABEL_211:
        if (((int)(NativeSupport.raw(88522, v763))) != 0) {
            // goto LABEL_212;
        }
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        if (lookup == 0) {
            // goto LABEL_228;
        }
        v196 = Object.lookup();
        // goto LABEL_228;
        v182 = env;
        if (Class.class == 0) {
            // goto LABEL_248;
        }
        v199 = NativeSupport.raw(a1, 3, Class.class, 0);
        v182 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, v199, 0, MethodHandles.Lookup.class);
        v182 = env;
        if (String.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, v199, 1, String.class);
        v182 = env;
        if (MethodType.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, v199, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_228;
        }
        v206 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        // goto LABEL_228;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_228;
        }
        v208 = env;
        if (self.findStatic == 0) {
            v197 = NativeSupport.raw(a1);
            // goto LABEL_249;
        }
        v745 = NativeSupport.raw(a1, "a");
        v196.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        v213 = env;
        v214 = NativeSupport.raw(a1, 3, Class.class, 0, v745, v206);
        v213 = env;
        NativeSupport.raw(a1, v214, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_247;
        }
        v219 = env;
        if (Long.TYPE == 0) {
            v225 = NativeSupport.raw(a1);
            // goto LABEL_321;
        }
        v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v214[1] = v221;
        v214[2] = Long.TYPE;
        // label LABEL_247:
        // label LABEL_321:
        if ((v225 instanceof Pl) == 0) {
            v239 = env;
            // goto LABEL_266;
        }
        // goto LABEL_252;
        v213 = env;
        v281 = NativeSupport.raw(a1, 3, Object.class, 0, v214);
        v281[0] = v196;
        v281[1] = "Y";
        v281[2] = v224;
        v763 = InternalUtil.invokeMethodHandle();
        v763 = InternalUtil.spreadOf();
        v287 = NewGlobalRef(v763);
        v763 = sub_46EF4360ED20(a1, 88522, v287);
        // label LABEL_212:
        v182 = env;
        v183 = NativeSupport.raw(a1, 3, Object.class, 0);
        v183[0] = v225;
        if (Long.class == 0) {
            // goto LABEL_228;
        }
        if (Long.class == 0) {
            // goto LABEL_228;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_228;
        }
        v189 = Long.valueOf();
        v183[1] = v189;
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        v190 = Long.valueOf();
        v183[2] = v190;
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_228;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_228;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_228;
        }
        v194 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (v194 != 0) {
            Throw();
            // label LABEL_228:
            v197 = NativeSupport.exceptionOccurred();
            // goto LABEL_249;
        }
        v276 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_228;
        v197 = NativeSupport.raw(a1);
        // label LABEL_249:
        v180 = env;
        if ((NativeSupport.raw(a1, v197, Pl.class)) != 0) {
            // label LABEL_251:
            // label LABEL_252:
            if (((int)(NativeSupport.raw(88523, v763))) == 0) {
                v242 = Object.lookup();
                return false;
                v244 = new Class[3];
                v244[0] = MethodHandles.Lookup.class;
                v244[1] = String.class;
                v244[2] = MethodType.class;
                v251 = MethodType.methodType();
                return false;
                v242.findStatic();
                return false;
                v256 = new Class[3];
                v256[0] = Object.class;
                v256[1] = Long.TYPE;
                v256[2] = Long.TYPE;
                v265 = MethodType.methodType();
                v267 = new Object[3];
                v267[0] = v242;
                v267[1] = "Y";
                v267[2] = v265;
                v763 = InternalUtil.invokeMethodHandle();
                v763 = InternalUtil.spreadOf();
                v273 = NewGlobalRef(v763);
                v763 = sub_46EF4360ED20(a1, 88523, v273);
            }
            v228 = new Object[3];
            v228[0] = v197;
            v233 = Long.valueOf();
            v228[1] = v233;
            v234 = Long.valueOf();
            v228[2] = v234;
            v238 = InternalUtil.invokeSpread();
            if (v238 == 0) {
                return false;
            }
            v239 = env;
            // label LABEL_266:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_265:
        v239 = env;
        // goto LABEL_266;
        // label LABEL_264:
        NativeSupport.raw(a1);
        // goto LABEL_265;
        // label LABEL_248:
        v197 = NativeSupport.raw(a1);
        // goto LABEL_249;
        // goto LABEL_247;
        v225 = NativeSupport.raw(a1);
        // goto LABEL_321;
        NativeSupport.exceptionOccurred();
        // label LABEL_301:
        // goto LABEL_265;
    }

    // native EA: 0x46ef3778e220  ((SSILa/CEs;)Ljava/lang/String;)
    // lift confidence: medium
    private static String lambda$suggestions$0(short arg0, short arg1, int arg2, CEs arg3) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v35;
            long v38;
            long v46;
            long v50;
            long v53;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v79;
            long v84;
            long v87;
            long v95;
            long v97;
            long v101;
            long v108;

        if (((int)(NativeSupport.raw(88526, v108))) == 0) {
            v35 = Object.lookup();
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v35.findStatic();
            return null;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, Object.class);
            v50[1] = Long.TYPE;
            v50[2] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v35;
            v63[1] = "\u00de";
            v63[2] = v61;
            v108 = InternalUtil.invokeMethodHandle();
            v108 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(a1, 88526, v69);
        }
        v11 = new Object[3];
        v11[0] = arg3;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(88527, v108))) == 0) {
            v71 = Object.lookup();
            return null;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v79 = MethodType.methodType();
            return null;
            v71.findStatic();
            return null;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, Object.class);
            v84[1] = Long.TYPE;
            v84[2] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v71;
            v97[1] = "\u00de";
            v97[2] = v95;
            v108 = InternalUtil.invokeMethodHandle();
            v108 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(a1, 88527, v101);
        }
        v24 = new Object[3];
        v24[0] = v21;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3778f3a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3778f3b0  ((JJ)I)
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
        if (CJz.class == 0) {
            // goto LABEL_138;
        }
        if (CJz.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJz.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CJz.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CJz.c[0] != 0) {
            // goto LABEL_7;
        }
        if (CJz.class == 0) {
            // goto LABEL_138;
        }
        if (CJz.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJz.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CJz.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CJz.b[0] != 0) && ((CJz.b[0] instanceof String) != 0)) {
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
                    v62 = ((-26) + ((v5 >> 35) & 0x7F)) + ((((-26) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CJz.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CJz.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CJz.b[0].toCharArray();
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
                        if (CJz.class == 0) {
                            break;
                        }
                        if (CJz.c == 0) {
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
                        if (CJz.c == 0) {
                            // goto LABEL_135;
                        }
                        CJz.c[(int)v6] = v50;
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

    // native EA: 0x46ef377903d0  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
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
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            Object[] v158 = new Object[3];
            Object[] v160 = new Object[4];
            Object[] v162 = new Object[5];
            Object[] v164 = new Object[8];
            Object[] v167 = new Object[4];
            Object[] v168 = new Object[4];
            Object[] v169 = new Object[6];
            Object[] v170 = new Object[6];
            Object[] v171 = new Object[6];
            Object[] v172 = new Object[6];
            Object[] v173 = new Object[6];
            Object[] v174 = new Object[6];
            Object[] v175 = new Object[11];

        if (((int)(NativeSupport.raw(88528, v123))) != 0) {
            if (CJz.b == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x13007000700060);
            v123 = v31.intern();
            v33 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(env, 88528, v33);
            if (CJz.b == 0) {
                // goto LABEL_72;
            }
        }
        CJz.b[0] = v123;
        if (((int)(NativeSupport.raw(88529, v122))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x7B0006002D007B);
            v122 = v35.intern();
            v37 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(env, 88529, v37);
        }
        CJz.b[1] = v122;
        if (((int)(NativeSupport.raw(88530, v121))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(&0x5C0055000E004D);
            v121 = v38.intern();
            v40 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(env, 88530, v40);
        }
        CJz.b[2] = v121;
        if (((int)(NativeSupport.raw(88531, v120))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x38000E00180070);
            v120 = v41.intern();
            v43 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(env, 88531, v43);
        }
        CJz.b[3] = v120;
        if (((int)(NativeSupport.raw(88532, v119))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v44 = NativeSupport.newString(&0x7800540032006F);
            v119 = v44.intern();
            v46 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(env, 88532, v46);
        }
        CJz.b[4] = v119;
        if (((int)(NativeSupport.raw(88533, v118))) != 0) {
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x2B007500420051);
            v118 = v47.intern();
            v49 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(env, 88533, v49);
        }
        CJz.b[5] = v118;
        CJz.b[6] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(88534, v117))) != 0) {
            if (CJz.c != 0) {
                // goto LABEL_32;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(stack);
            v117 = v50.intern();
            v52 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(env, 88534, v52);
            if (CJz.c != 0) {
                // label LABEL_32:
                CJz.c[6] = v117;
                if (((int)(NativeSupport.raw(88535, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v116 = v53.intern();
                    v55 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 88535, v55);
                }
                CJz.b[7] = v116;
                if (((int)(NativeSupport.raw(88536, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(&0xC0057000D0010);
                    v115 = v56.intern();
                    v58 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 88536, v58);
                }
                CJz.b[8] = v115;
                if (((int)(NativeSupport.raw(88537, v114))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x3D00030047001C);
                    v114 = v59.intern();
                    v61 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 88537, v61);
                }
                CJz.b[9] = v114;
                if (((int)(NativeSupport.raw(88538, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v113 = v62.intern();
                    v64 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 88538, v64);
                }
                CJz.b[10] = v113;
                if (((int)(NativeSupport.raw(88539, v112))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x6F0007003A0006);
                    v112 = v65.intern();
                    v67 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 88539, v67);
                }
                CJz.b[11] = v112;
                if (((int)(NativeSupport.raw(88540, v111))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v111 = v68.intern();
                    v70 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 88540, v70);
                }
                CJz.b[12] = v111;
                if (((int)(NativeSupport.raw(88541, v110))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v110 = v71.intern();
                    v73 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 88541, v73);
                }
                CJz.b[13] = v110;
                if (((int)(NativeSupport.raw(88542, v109))) != 0) {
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
                    v74 = NativeSupport.newString(stack);
                    v109 = v74.intern();
                    v76 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 88542, v76);
                }
                CJz.b[14] = v109;
                if (((int)(NativeSupport.raw(88543, v108))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v108 = v77.intern();
                    v79 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 88543, v79);
                }
                CJz.b[15] = v108;
                if (((int)(NativeSupport.raw(88544, v107))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v107 = v80.intern();
                    v82 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 88544, v82);
                }
                CJz.b[16] = v107;
                if (((int)(NativeSupport.raw(88545, v106))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v106 = v83.intern();
                    v85 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 88545, v85);
                }
                CJz.b[17] = v106;
                if (((int)(NativeSupport.raw(88546, v105))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v86 = NativeSupport.newString(stack);
                    v105 = v86.intern();
                    v88 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 88546, v88);
                }
                CJz.b[18] = v105;
                if (((int)(NativeSupport.raw(88547, v104))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v104 = v90.intern();
                    v92 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 88547, v92);
                }
                CJz.b[19] = v104;
                if (((int)(NativeSupport.raw(88548, v103))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v94 = NativeSupport.newString(stack);
                    v103 = v94.intern();
                    v96 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 88548, v96);
                }
                CJz.b[20] = v103;
                if (((int)(NativeSupport.raw(88549, v102))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v98 = NativeSupport.newString(stack);
                    v102 = v98.intern();
                    v100 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 88549, v100);
                }
                CJz.b[21] = v102;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef37792650  ((JJ)Ljava/lang/Class;)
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

        v53 = CJz.a(arg0);
        v54 = v53;
        if (CJz.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CJz.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CJz.b[0] == 0) || (v15 = CJz.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CJz.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CJz.class == 0) {
            // goto LABEL_41;
        }
        if (CJz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CJz.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CJz.class, CJz.c);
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
        if (CJz.class == 0) {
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
        if (CJz.class == 0) {
            // goto LABEL_41;
        }
        if (CJz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CJz.class, CJz.b);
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

    // native EA: 0x46ef37792e30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef377932b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CJz.class == 0) {
            // goto LABEL_4;
        }
        if (CJz.a == 0) {
            // goto LABEL_4;
        }
        v30 = CJz.a(arg0);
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
                if (CJz.class == 0) {
                    // goto LABEL_4;
                }
                if (CJz.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CJz.b(v30);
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

    // native EA: 0x46ef37793690  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CJz.class == 0) {
            // goto LABEL_4;
        }
        if (CJz.a == 0) {
            // goto LABEL_4;
        }
        v150 = CJz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJz.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CJz.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CJz.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CJz.b[0] != 0) {
            v16 = CJz.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CJz.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CJz.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CJz.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CJz.c[0] != 0) {
                        v150 = CJz.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CJz.c[0] != 0) {
                            v150 = CJz.c[0].substring(v151);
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
                            if (CJz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJz.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CJz.b(v150);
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
                            if (CJz.c[0] != 0) {
                                v150 = CJz.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CJz.c[0] != 0) {
                                    v150 = CJz.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CJz.c[0] != 0) {
                                        v150 = CJz.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CJz.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CJz.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CJz.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CJz.b == 0) {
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
                                                if (CJz.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CJz.b[(int)v151] = v124;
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
                                                        if (CJz.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CJz.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CJz.b(v150);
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
                                            if (CJz.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJz.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(88550, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 88550, v94);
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
                                                if (((int)(NativeSupport.raw(88551, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 88551, v148);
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
                                            if (CJz.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJz.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CJz.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CJz.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CJz.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CJz.b(&0x339C30DBA5060);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CJz.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CJz.class == 0) {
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
        v108 = CJz.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CJz.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CJz.b[0].getKey();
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

    // native EA: 0x46ef377956a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37795e20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CJz.class == 0) {
            // goto LABEL_4;
        }
        if (CJz.a == 0) {
            // goto LABEL_4;
        }
        v37 = CJz.a(arg0);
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
                if (CJz.class == 0) {
                    // goto LABEL_4;
                }
                if (CJz.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CJz.b(v37);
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

    // native EA: 0x46ef37796280  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CJz.class == 0) {
            // goto LABEL_4;
        }
        if (CJz.a == 0) {
            // goto LABEL_4;
        }
        v315 = CJz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJz.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CJz.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CJz.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CJz.b[0] == 0) || (v16 = CJz.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CJz.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CJz.b[0] != 0) {
                v315 = CJz.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (CJz.class == 0) {
            // goto LABEL_4;
        }
        if (CJz.b == 0) {
            // goto LABEL_4;
        }
        v315 = CJz.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (CJz.class == 0) {
                    // goto LABEL_4;
                }
                if (CJz.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CJz.b(v315);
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
        if (CJz.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CJz.a == 0) {
                // goto LABEL_4;
            }
            v315 = CJz.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(88552, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 88552, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CJz.b(&0x339C30DBA5060);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (CJz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJz.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CJz.b(v315);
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
                        if (CJz.b == 0) {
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
                        if (CJz.b == 0) {
                            // goto LABEL_289;
                        }
                        CJz.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(88553, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 88553, v172);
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
                        if (((int)(NativeSupport.raw(88556, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 88556, v197);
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
                        if (CJz.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJz.b[0].getName();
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
                        if (CJz.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJz.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(88558, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 88558, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (CJz.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CJz.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CJz.b(&0x339C30DBA5060);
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
            if (CJz.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef377997a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 74)) > 0x28) || (, !(_bittest64(&0x10800000001, (int)(v139 - 74))))) {
            if (((int)v139) != 207) {
                if (CJz.class == 0) {
                    // goto LABEL_19;
                }
                if (CJz.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CJz.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CJz.class, CJz.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CJz.b == 0) {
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
                v139 = NativeSupport.raw(a1, CJz.class, CJz.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CJz.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CJz.class, CJz.a, arg4);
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
                                    if (v139 == 89) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 222) {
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
        if (CJz.class == 0) {
            // goto LABEL_19;
        }
        if (CJz.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CJz.class, CJz.c, arg4);
        v20 = env;
        if (CJz.b == 0) {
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
        v139 = NativeSupport.raw(a1, CJz.class, CJz.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CJz.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CJz.class, CJz.a, arg4);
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
                            case 207:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 114:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 74:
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
        if (((int)(NativeSupport.raw(88554, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 88554, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(88555, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 88555, v111);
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
        if (((int)(NativeSupport.raw(88557, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 88557, v114);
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

    // native EA: 0x46ef3779b5e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CJz.a(arg0);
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

    // native EA: 0x46ef3779bc90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CJz.class == 0) {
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
        if (CJz.class == 0) {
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
        if (((int)(NativeSupport.raw(88559, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4A0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 88559, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(88561, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 88561, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(88562, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 88562, v79);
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
            super.<init>(v86, CJz.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3779ce50  (()V)
    // lift confidence: high
    private static void _2c5101b111f2f6e0adf94c10bcc5833f() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            CJz.a = odd.hx(v5.lookupClass());
            CJz.b = new Object[(int)22];
            CJz.c = new String[(int)22];
            CJz.a();
        }
    }

}
