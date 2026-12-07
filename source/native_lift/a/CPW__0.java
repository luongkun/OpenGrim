package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CPW
public class CPW {

    private static int r; // I
    private static double M; // D
    private Re z; // La/Re;
    private List i; // Ljava/util/List;
    private int W; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public CPW(Re arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37b7e0f0  ((IIILa/i9;)V)
    // lift confidence: low
     void w(int arg0, int arg1, int arg2, i9 arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v32;
            long v33;
            long v35;
            long v37;
            long v40;
            long v45;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v70;
            long v72;
            byte v74;
            long v78;
            long v79;
            long v81;
            long v85;
            long v86;
            long v87;
            long v89;
            long v90;
            long v92;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v114;
            long v115;
            long v119;
            long v122;
            long v123;
            long v129;
            long v130;
            long v132;
            long v134;
            long v136;
            long v142;
            long v143;
            long v147;
            long v149;
            long v155;
            long v156;
            long v160;
            long v162;
            long v166;
            long v175;
            long v179;
            long v180;
            long v182;
            long v184;
            long v186;
            long v191;
            long v192;
            long v196;
            long v198;
            long v200;
            long v207;
            long v212;
            long v221;
            long v223;
            long v229;
            long v232;
            long v238;
            long v239;
            long v243;
            long v245;
            long v247;
            long v254;
            long v256;
            long v262;
            long v263;
            long v268;
            long v270;
            long v273;
            long v274;
            long v276;
            long v277;
            long v279;
            long v280;
            long v287;
            long v291;
            long v294;
            long v298;
            long v301;
            long v304;
            long v306;
            long v312;
            long v314;
            long v315;
            long v318;
            long v322;
            long v324;
            long v330;
            long v331;
            long v336;
            long v338;
            long v341;
            long v342;
            long v344;
            long v350;
            long v356;
            long v360;
            long v363;
            long v366;
            long v368;
            long v374;
            long v378;
            long v380;
            long v382;
            long v388;
            long v393;
            long v396;
            long v402;
            long v406;
            long v408;
            long v414;
            long v417;
            long v420;
            long v422;
            long v428;
            long v437;
            long v445;
            long v448;
            long v450;
            long v456;
            long v459;
            long v464;
            long v465;
            long v469;
            long v471;
            long v473;
            long v480;
            long v485;
            long v494;
            long v496;
            long v502;
            long v504;
            long v510;
            long v514;
            long v520;
            long v523;
            long v525;
            long v528;
            long v532;
            long v538;
            long v542;
            long v545;
            long v547;
            long v553;
            long v555;
            long v559;
            long v561;
            long v562;
            long v565;
            long v569;
            long v571;
            long v577;
            long v578;
            long v583;
            long v585;
            long v588;
            long v590;
            long v596;
            byte v597;
            long v598;
            long v601;
            long v603;
            long v610;
            long v615;
            long v624;
            long v626;
            long v632;
            long v634;
            long v639;
            long v640;
            long v644;
            long v645;
            long v647;
            long v653;
            long v654;
            long v658;
            long v660;
            long v667;
            long v669;
            long v670;
            long v672;
            long v673;
            long v677;
            long v678;
            long v683;
            long v684;
            long v685;
            long v686;
            long v687;
            long v690;
            long v691;
            long v694;

        v13 = CPW.a ^ 0x4D348032A67F;
        if (((int)(NativeSupport.raw(86941, v683))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v45 = MethodType.methodType();
            v35.findStatic();
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v35;
            v63[1] = "m";
            v63[2] = v61;
            v683 = InternalUtil.invokeMethodHandle();
            v683 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v683);
            v683 = sub_46EF4360ED20(a1, 86941, v69);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v684 = (int)(v25.booleanValue());
        v684 = arg1;
        v685 = v684;
        v694 = v684;
        if (v684 == 0) {
            // goto LABEL_101;
        }
        if (Re.class == 0) {
            v70 = NativeSupport.exceptionOccurred();
            v72 = env;
            if ((NativeSupport.raw(a1, v70, Pl.class)) == 0) {
                v74 = v70 instanceof Pl;
                // label LABEL_231:
                if (v74 == 0) {
                    // goto LABEL_625;
                }
                // goto LABEL_232;
            }
            // label LABEL_56:
            if (((int)(NativeSupport.raw(86946, v683))) != 0) {
                // label LABEL_57:
                v78 = env;
                if (Object.class == 0) {
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_229;
                }
                v79 = NativeSupport.raw(a1, 3, Object.class, 0);
                v79[0] = v70;
                // label LABEL_63:
                v87 = NativeSupport.exceptionOccurred();
                // label LABEL_229:
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_624;
                }
                v74 = NativeSupport.raw(a1, v87, Pl.class);
                // goto LABEL_231;
                v85 = v81.method();
                v79[1] = v85;
                v86 = Boolean.class.method();
                v79[2] = v86;
                v378 = InternalUtil.invokeSpread();
                if (v378 != 0) {
                    Throw();
                } else {
                    v417 = env;
                    if (NullPointerException.class == 0) {
                        v87 = NativeSupport.raw(a1);
                        // goto LABEL_229;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_63;
                // goto LABEL_67;
            }
            if (Object.class == 0) {
                // goto LABEL_67;
            }
            if (lookup == 0) {
                // goto LABEL_67;
            }
            v89 = Object.lookup();
            // goto LABEL_67;
            v314 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v315 = NativeSupport.raw(a1, 3, Class.class, 0);
            v314 = env;
            // label LABEL_318:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_68;
            NativeSupport.raw(a1, v315, 2, v318);
            if (methodType == 0) {
                // goto LABEL_67;
            }
            v322 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            // goto LABEL_67;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_67;
            }
            v324 = env;
            if (self.findStatic == 0) {
                v90 = NativeSupport.raw(a1);
                // goto LABEL_68;
            }
            v670 = NativeSupport.raw(a1, aBxes);
            v89.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_67:
                v90 = NativeSupport.exceptionOccurred();
                // label LABEL_68:
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_624;
                }
                if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                    // goto LABEL_625;
                }
                // goto LABEL_232;
            }
            v330 = env;
            v331 = NativeSupport.raw(a1, 3, Class.class, 0, v670, v322, MethodHandles.Lookup.class, v683);
            v330 = env;
            NativeSupport.raw(a1, v331, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_317;
            }
            v336 = env;
            if (Long.TYPE == 0) {
                v342 = NativeSupport.raw(a1);
                // goto LABEL_473;
            }
            v338 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v331[1] = v338;
            v331[2] = Long.TYPE;
            // label LABEL_317:
            // label LABEL_473:
            if ((v342 instanceof Pl) == 0) {
                // goto LABEL_600;
            }
            // label LABEL_233:
            if (((int)(NativeSupport.raw(86949, v683))) != 0) {
                // goto LABEL_234;
            }
            if (Object.class == 0) {
                // goto LABEL_274;
            }
            if (lookup == 0) {
                // goto LABEL_274;
            }
            v245 = Object.lookup();
            // goto LABEL_274;
            v94 = env;
            if (Class.class == 0) {
                // goto LABEL_415;
            }
            v247 = NativeSupport.raw(a1, 3, Class.class, 0);
            v94 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v247, 0, MethodHandles.Lookup.class);
            v94 = env;
            if (String.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v247, 1, String.class);
            v94 = env;
            if (MethodType.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v247, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_274;
            }
            v254 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            // goto LABEL_274;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_274;
            }
            v256 = env;
            v667 = NativeSupport.raw(a1, aBxes);
            v245.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            v262 = env;
            v263 = NativeSupport.raw(a1, 3, Class.class, 0, v667, v254, MethodHandles.Lookup.class);
            v262 = env;
            NativeSupport.raw(a1, v263, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_268:
                v274 = NativeSupport.exceptionOccurred();
                // goto LABEL_483;
            }
            v268 = env;
            if (Long.TYPE == 0) {
                v274 = NativeSupport.raw(a1);
                // goto LABEL_483;
            }
            v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v263[1] = v270;
            v263[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v262 = env;
            v514 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
            v514[0] = v245;
            v514[1] = "m";
            v514[2] = v273;
            v683 = InternalUtil.invokeMethodHandle();
            v683 = InternalUtil.spreadOf();
            v520 = NewGlobalRef(v683);
            v683 = sub_46EF4360ED20(a1, 86949, v520);
            // label LABEL_234:
            v94 = env;
            v232 = NativeSupport.raw(a1, 3, Object.class, 0);
            v232[0] = v342;
            if (Long.class == 0) {
                // goto LABEL_274;
            }
            if (Long.class == 0) {
                // goto LABEL_274;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_274;
            }
            v238 = Long.valueOf();
            v232[1] = v238;
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            v239 = Long.valueOf();
            v232[2] = v239;
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_274;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_274;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_274;
            }
            v243 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (v243 != 0) {
                Throw();
                // label LABEL_274:
                v277 = NativeSupport.exceptionOccurred();
                // goto LABEL_416;
            }
            v360 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_274;
            // goto LABEL_462;
            // label LABEL_415:
            v277 = NativeSupport.raw(a1);
            // goto LABEL_416;
            // goto LABEL_268;
            v274 = NativeSupport.raw(a1);
            // label LABEL_483:
            if ((v274 instanceof Pl) != 0) {
                // goto LABEL_419;
            }
            // label LABEL_600:
            Throw(v274);
            return;
            // goto LABEL_552;
            // label LABEL_459:
            v277 = NativeSupport.raw(a1);
            // goto LABEL_416;
            v330 = env;
            v504 = NativeSupport.raw(a1, 3, Object.class, 0, v331);
            v504[0] = v89;
            v504[1] = "m";
            v504[2] = v341;
            v683 = InternalUtil.invokeMethodHandle();
            v683 = InternalUtil.spreadOf();
            v510 = NewGlobalRef(v683);
            v683 = sub_46EF4360ED20(a1, 86946, v510);
            // goto LABEL_57;
            // goto LABEL_317;
            v342 = NativeSupport.raw(a1);
            // goto LABEL_473;
            // label LABEL_552:
            v70 = NativeSupport.exceptionOccurred();
            // goto LABEL_551;
            // label LABEL_550:
            NativeSupport.raw(a1);
            // label LABEL_551:
            // goto LABEL_625;
        }
        if (Re.class == 0) {
            // goto LABEL_22;
        }
        v32 = env;
        if (Re.q == 0) {
            v33 = NativeSupport.raw(a1);
            // label LABEL_54:
            v72 = env;
            if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                if ((v33 instanceof Pl) == 0) {
                    // goto LABEL_625;
                }
                // label LABEL_232:
                // goto LABEL_233;
            }
            // goto LABEL_56;
            // goto LABEL_550;
        }
        v684 = NativeSupport.raw(a1, Re.class, Re.q, v33);
        if (NativeSupport.hasException()) {
            // label LABEL_22:
            v33 = NativeSupport.exceptionOccurred();
            // goto LABEL_54;
        }
        if (((int)v684) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(86951, v683))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_274;
            }
            if (lookup == 0) {
                // goto LABEL_274;
            }
            v276 = Object.lookup();
            // goto LABEL_274;
            v94 = env;
            if (Class.class == 0) {
                // goto LABEL_415;
            }
            v344 = NativeSupport.raw(a1, 3, Class.class, 0);
            v94 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v344, 0, MethodHandles.Lookup.class);
            v94 = env;
            if (String.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v344, 1, String.class);
            v94 = env;
            if (MethodType.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v344, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_274;
            }
            v350 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (CPW.class == 0) {
                // goto LABEL_274;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_274;
            }
            v256 = env;
            if (self.findStatic == 0) {
                // goto LABEL_459;
            }
            v672 = NativeSupport.raw(a1, aBxes);
            v691 = v276.findStatic();
            // goto LABEL_274;
            v94 = env;
            if (Class.class == 0) {
                // goto LABEL_415;
            }
            v356 = NativeSupport.raw(a1, 2, Class.class, 0, v672, v350, MethodHandles.Lookup.class, v683);
            if (Long.class == 0) {
                // goto LABEL_274;
            }
            v360 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_462;
            }
            v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v356[0] = v363;
            v356[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_274;
            }
            v366 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            v94 = env;
            if (Object.class == 0) {
                // goto LABEL_415;
            }
            v368 = NativeSupport.raw(a1, 3, Object.class, 0, v356);
            v368[0] = v276;
            v368[1] = "\u00db";
            v368[2] = v366;
            if (InternalUtil.class == 0) {
                // goto LABEL_274;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_274;
            }
            v683 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_274;
            }
            v683 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            v374 = NewGlobalRef(v683);
            v683 = sub_46EF4360ED20(a1, 86951, v374);
        }
        v94 = env;
        if (Object.class == 0) {
            // goto LABEL_415;
        }
        v95 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_274;
        }
        if (Long.class == 0) {
            // goto LABEL_274;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_274;
        }
        v101 = Long.valueOf();
        v95[0] = v101;
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        v102 = Long.valueOf();
        v95[1] = v102;
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_274;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_274;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_274;
        }
        v106 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (((int)(NativeSupport.raw(86954, v683))) != 0) {
            // goto LABEL_87;
        }
        if (Object.class == 0) {
            // goto LABEL_274;
        }
        if (lookup == 0) {
            // goto LABEL_274;
        }
        v420 = Object.lookup();
        // goto LABEL_274;
        v94 = env;
        if (Class.class == 0) {
            // goto LABEL_415;
        }
        v422 = NativeSupport.raw(a1, 3, Class.class, 0);
        v94 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_415;
        }
        NativeSupport.raw(a1, v422, 0, MethodHandles.Lookup.class);
        v94 = env;
        if (String.class == 0) {
            // goto LABEL_415;
        }
        NativeSupport.raw(a1, v422, 1, String.class);
        v94 = env;
        if (MethodType.class == 0) {
            // goto LABEL_415;
        }
        NativeSupport.raw(a1, v422, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_274;
        }
        v428 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (CPW.class == 0) {
            // goto LABEL_274;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_274;
        }
        v256 = env;
        if (self.findStatic == 0) {
            // goto LABEL_459;
        }
        NativeSupport.raw(a1, aBxes);
        v420.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (Boolean.class == 0) {
            // goto LABEL_274;
        }
        v360 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_462;
        }
        v691 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v94 = env;
        if (Class.class == 0) {
            // goto LABEL_415;
        }
        v437 = NativeSupport.raw(a1, 4, Class.class, 0);
        v94 = env;
        if (Object.class == 0) {
            // goto LABEL_415;
        }
        NativeSupport.raw(a1, v437, 0, Object.class);
        v437[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_274;
        }
        v360 = env;
        if (Long.TYPE == 0) {
            // label LABEL_462:
            v277 = NativeSupport.raw(a1);
            // label LABEL_416:
            v92 = env;
            if ((NativeSupport.raw(a1, v277, Pl.class)) != 0) {
                // label LABEL_419:
                if (((int)(NativeSupport.raw(86956, v683))) == 0) {
                    v471 = Object.lookup();
                    return;
                    v473 = new Class[3];
                    v473[0] = MethodHandles.Lookup.class;
                    v473[1] = String.class;
                    v473[2] = MethodType.class;
                    v480 = MethodType.methodType();
                    return;
                    v471.findStatic();
                    return;
                    v485 = new Class[3];
                    v485[0] = Object.class;
                    v485[1] = Long.TYPE;
                    v485[2] = Long.TYPE;
                    v494 = MethodType.methodType();
                    v496 = new Object[3];
                    v496[0] = v471;
                    v496[1] = "m";
                    v496[2] = v494;
                    v683 = InternalUtil.invokeMethodHandle();
                    v683 = InternalUtil.spreadOf();
                    v502 = NewGlobalRef(v683);
                    v683 = sub_46EF4360ED20(a1, 86956, v502);
                }
                v459 = new Object[3];
                v459[0] = v277;
                v464 = Long.valueOf();
                v459[1] = v464;
                v465 = Long.valueOf();
                v459[2] = v465;
                v469 = InternalUtil.invokeSpread();
                if (v469 != 0) {
                    // goto LABEL_199;
                }
                // label LABEL_380:
                return;
            }
            // goto LABEL_625;
            // label LABEL_624:
            NativeSupport.raw(a1);
            // goto LABEL_625;
        }
        v445 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v437[2] = v445;
        v437[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_274;
        }
        v448 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        v94 = env;
        if (Object.class == 0) {
            // goto LABEL_415;
        }
        v450 = NativeSupport.raw(a1, 3, Object.class, 0, v437, v428);
        v450[0] = v420;
        v450[1] = "\u00d8";
        v450[2] = v448;
        if (InternalUtil.class == 0) {
            // goto LABEL_274;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_274;
        }
        v683 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_274;
        }
        v683 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        v456 = NewGlobalRef(v683);
        v683 = sub_46EF4360ED20(a1, 86954, v456);
        // label LABEL_87:
        v94 = env;
        if (Object.class == 0) {
            // goto LABEL_415;
        }
        v108 = NativeSupport.raw(a1, 4, Object.class, 0, v95);
        v108[0] = v469;
        v108[1] = 0x71ED44FBBE73214D;
        if (Long.class == 0) {
            // goto LABEL_274;
        }
        if (Long.class == 0) {
            // goto LABEL_274;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_274;
        }
        v114 = Long.valueOf();
        v108[2] = v114;
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        v115 = Long.valueOf();
        v108[3] = v115;
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_274;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_274;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_274;
        }
        v119 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (Boolean.class == 0) {
            // goto LABEL_274;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_274;
        }
        v684 = (int)(v119.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        // label LABEL_101:
        if (v684 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(86958, v683))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_180;
            }
            if (lookup == 0) {
                // goto LABEL_180;
            }
            v179 = Object.lookup();
            // goto LABEL_180;
            v279 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v280 = NativeSupport.raw(a1, 3, Class.class, 0);
            v279 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v280, 0, MethodHandles.Lookup.class);
            v279 = env;
            if (String.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v280, 1, String.class);
            v279 = env;
            if (MethodType.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v280, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_180;
            }
            v287 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (CPW.class == 0) {
                // goto LABEL_180;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_180;
            }
            v291 = env;
            if (self.findStatic == 0) {
                // goto LABEL_513;
            }
            v669 = NativeSupport.raw(a1, aBxes);
            v690 = v179.findStatic();
            // goto LABEL_180;
            v279 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v294 = NativeSupport.raw(a1, 2, Class.class, 0, v669, v287, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            v298 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_514;
            }
            v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v294[0] = v301;
            v294[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_180;
            }
            v304 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v279 = env;
            if (Object.class == 0) {
                // goto LABEL_512;
            }
            v306 = NativeSupport.raw(a1, 3, Object.class, 0, v294);
            v306[0] = v179;
            v306[1] = "\u00db";
            v306[2] = v304;
            if (InternalUtil.class == 0) {
                // goto LABEL_180;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_180;
            }
            v683 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_180;
            }
            v683 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v312 = NewGlobalRef(v683);
            v683 = sub_46EF4360ED20(a1, 86958, v312);
        }
        v122 = env;
        if (Object.class == 0) {
            // label LABEL_185:
            v182 = NativeSupport.raw(a1);
            // label LABEL_186:
            v184 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_625;
            }
            if ((NativeSupport.raw(a1, v182, Pl.class)) == 0) {
                // label LABEL_625:
                Throw(v182);
                return;
            }
            // label LABEL_188:
            if (((int)(NativeSupport.raw(86965, v683))) == 0) {
                v198 = Object.lookup();
                return;
                v200 = new Class[3];
                v200[0] = MethodHandles.Lookup.class;
                v200[1] = String.class;
                v200[2] = MethodType.class;
                v207 = MethodType.methodType();
                return;
                v198.findStatic();
                return;
                v212 = new Class[3];
                v212[0] = Object.class;
                v212[1] = Long.TYPE;
                v212[2] = Long.TYPE;
                v221 = MethodType.methodType();
                v223 = new Object[3];
                v223[0] = v198;
                v223[1] = "m";
                v223[2] = v221;
                v683 = InternalUtil.invokeMethodHandle();
                v683 = InternalUtil.spreadOf();
                v229 = NewGlobalRef(v683);
                v683 = sub_46EF4360ED20(a1, 86965, v229);
            }
            v186 = new Object[3];
            v186[0] = v182;
            v191 = Long.valueOf();
            v186[1] = v191;
            v192 = Long.valueOf();
            v186[2] = v192;
            v196 = InternalUtil.invokeSpread();
            if (v196 == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_199;
        }
        v123 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_184;
        }
        if (Long.class == 0) {
            // goto LABEL_184;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_184;
        }
        v129 = Long.valueOf();
        v123[0] = v129;
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        v130 = Long.valueOf();
        v123[1] = v130;
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        // label LABEL_184:
        v182 = NativeSupport.exceptionOccurred();
        // goto LABEL_186;
        v134 = v132.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (((int)(NativeSupport.raw(86960, v683))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_180;
            }
            if (lookup == 0) {
                // goto LABEL_180;
            }
            v380 = Object.lookup();
            // goto LABEL_180;
            v279 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v382 = NativeSupport.raw(a1, 3, Class.class, 0);
            v279 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v382, 0, MethodHandles.Lookup.class);
            v279 = env;
            if (String.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v382, 1, String.class);
            v279 = env;
            if (MethodType.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v382, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_180;
            }
            v388 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            // goto LABEL_180;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_180;
            }
            v291 = env;
            if (self.findStatic == 0) {
                // goto LABEL_513;
            }
            v673 = NativeSupport.raw(a1, aBxes);
            v691 = v380.findStatic();
            // goto LABEL_180;
            v279 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v393 = NativeSupport.raw(a1, 4, Class.class, 0, v673, v388, MethodHandles.Lookup.class);
            v279 = env;
            if (Object.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v393, 0, Object.class);
            v396 = env;
            NativeSupport.raw(a1, v393, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            v298 = env;
            v402 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v393[2] = v402;
            v393[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_180;
            }
            v406 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v279 = env;
            if (Object.class == 0) {
                // goto LABEL_512;
            }
            v408 = NativeSupport.raw(a1, 3, Object.class, 0, v393);
            v408[0] = v380;
            v408[1] = "\u00d8";
            v408[2] = v406;
            if (InternalUtil.class == 0) {
                // goto LABEL_180;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_180;
            }
            v683 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_180;
            }
            v683 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v414 = NewGlobalRef(v683);
            v683 = sub_46EF4360ED20(a1, 86960, v414);
            // goto LABEL_115;
            // label LABEL_514:
            v180 = NativeSupport.raw(a1);
            // goto LABEL_181;
        }
        // label LABEL_115:
        v122 = env;
        if (Object.class == 0) {
            // goto LABEL_185;
        }
        v136 = NativeSupport.raw(a1, 4, Object.class, 0, v123);
        v136[0] = v196;
        v136[1] = v134;
        if (Long.class == 0) {
            // goto LABEL_184;
        }
        if (Long.class == 0) {
            // goto LABEL_184;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_184;
        }
        v142 = Long.valueOf();
        v136[2] = v142;
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        v143 = Long.valueOf();
        v136[3] = v143;
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_184;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_184;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_184;
        }
        v147 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (((int)(NativeSupport.raw(86962, v683))) != 0) {
            // goto LABEL_127;
        }
        if (Object.class == 0) {
            // goto LABEL_180;
        }
        if (lookup == 0) {
            // goto LABEL_180;
        }
        v523 = Object.lookup();
        // goto LABEL_180;
        v279 = env;
        if (Class.class == 0) {
            // goto LABEL_512;
        }
        v525 = NativeSupport.raw(a1, 3, Class.class, 0);
        v279 = env;
        // label LABEL_512:
        v180 = NativeSupport.raw(a1);
        // goto LABEL_181;
        NativeSupport.raw(a1, v525, 2, v528);
        if (methodType == 0) {
            // goto LABEL_180;
        }
        v532 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (CPW.class == 0) {
            // goto LABEL_180;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_180;
        }
        v291 = env;
        if (self.findStatic == 0) {
            // label LABEL_513:
            v180 = NativeSupport.raw(a1);
            // goto LABEL_181;
        }
        v677 = NativeSupport.raw(a1, aBxes);
        v690 = v523.findStatic();
        // goto LABEL_180;
        v279 = env;
        if (Class.class == 0) {
            // goto LABEL_512;
        }
        v538 = NativeSupport.raw(a1, 2, Class.class, 0, v677, v532, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // label LABEL_180:
            v180 = NativeSupport.exceptionOccurred();
            // label LABEL_181:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_624;
            }
            if ((NativeSupport.raw(a1, v180, Pl.class)) == 0) {
                // goto LABEL_625;
            }
            // goto LABEL_188;
        }
        v298 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_514;
        }
        v542 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v538[0] = v542;
        v538[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_180;
        }
        v545 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        v279 = env;
        if (Object.class == 0) {
            // goto LABEL_512;
        }
        v547 = NativeSupport.raw(a1, 3, Object.class, 0, v538);
        v547[0] = v523;
        v547[1] = "\u00db";
        v547[2] = v545;
        if (InternalUtil.class == 0) {
            // goto LABEL_180;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_180;
        }
        v683 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_180;
        }
        v683 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        v553 = NewGlobalRef(v683);
        v683 = sub_46EF4360ED20(a1, 86962, v553);
        // label LABEL_127:
        v122 = env;
        if (Object.class == 0) {
            // goto LABEL_185;
        }
        v149 = NativeSupport.raw(a1, 2, Object.class, 0, v136);
        if (Long.class == 0) {
            // goto LABEL_184;
        }
        if (Long.class == 0) {
            // goto LABEL_184;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_184;
        }
        v155 = Long.valueOf();
        v149[0] = v155;
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        v156 = Long.valueOf();
        v149[1] = v156;
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_184;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_180;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_180;
        }
        v160 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (v147 != v160) {
            return;
        }
        v685 = v694;
        if (((int)v694) == 0) {
            // goto LABEL_162;
        }
        if (self == 0) {
            v162 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_518;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_517;
            }
        }
        if (CPW.class == 0) {
            // goto LABEL_517;
        }
        if (self.W == 0) {
            // goto LABEL_517;
        }
        v685 = self.W;
        if (NativeSupport.hasException()) {
            // goto LABEL_517;
        }
        v686 = 1;
        v685 = v685 + 1;
        v166 = (int)v685;
        if (self == 0) {
            v162 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_518;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_517:
                v555 = NativeSupport.exceptionOccurred();
                // goto LABEL_519;
            }
            v166 = (int)v685;
        }
        self.W = v166;
        if (NativeSupport.hasException()) {
            // goto LABEL_517;
        }
        if (self == 0) {
            v162 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_518;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_517;
            }
        }
        if (self.z == 0) {
            // goto LABEL_517;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_517;
        }
        v685 = arg0;
        v686 = arg1;
        v687 = arg2;
        if (Re.class == 0) {
            // goto LABEL_517;
        }
        if (self.N == 0) {
            // goto LABEL_517;
        }
        if (self.z == 0) {
            v162 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_517;
            // label LABEL_518:
            v555 = NativeSupport.raw(a1);
            // label LABEL_519:
            v72 = env;
            if (Pl.class == 0) {
                // goto LABEL_550;
            }
            if ((NativeSupport.raw(a1, v555, Pl.class)) == 0) {
                v597 = v555 instanceof Pl;
                // label LABEL_622:
                if (v597 == 0) {
                    // goto LABEL_625;
                }
                // goto LABEL_559;
            }
            if (((int)(NativeSupport.raw(86968, v683))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_618;
                }
                if (lookup == 0) {
                    // goto LABEL_618;
                }
                v559 = Object.lookup();
                // goto LABEL_618;
                v561 = env;
                if (Class.class == 0) {
                    // goto LABEL_615;
                }
                v562 = NativeSupport.raw(a1, 3, Class.class, 0);
                v561 = env;
                // label LABEL_615:
                v598 = NativeSupport.raw(a1);
                // goto LABEL_620;
                NativeSupport.raw(a1, v562, 2, v565);
                if (methodType == 0) {
                    // goto LABEL_618;
                }
                v569 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_618;
                }
                // goto LABEL_618;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_618;
                }
                v571 = env;
                if (self.findStatic == 0) {
                    v598 = NativeSupport.raw(a1);
                    // label LABEL_620:
                    v92 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_624;
                    }
                    v597 = NativeSupport.raw(a1, v598, Pl.class);
                    // goto LABEL_622;
                }
                v678 = NativeSupport.raw(a1, aBxes);
                v559.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_618:
                    v598 = NativeSupport.exceptionOccurred();
                    // goto LABEL_620;
                }
                if (Pl.class == 0) {
                    // goto LABEL_552;
                }
                v577 = env;
                if (Class.class == 0) {
                    // goto LABEL_553;
                }
                v578 = NativeSupport.raw(a1, 3, Class.class, 0, v678, v569, MethodHandles.Lookup.class);
                v577 = env;
                if (Object.class == 0) {
                    // goto LABEL_553;
                }
                NativeSupport.raw(a1, v578, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_549;
                }
                v583 = env;
                if (Long.TYPE == 0) {
                    v596 = NativeSupport.raw(a1);
                    // goto LABEL_557;
                }
                v585 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v578[1] = v585;
                v578[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_549;
                }
                v588 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_549;
                }
                v577 = env;
                if (Object.class == 0) {
                    // label LABEL_553:
                    v596 = NativeSupport.raw(a1);
                    // goto LABEL_557;
                }
                v590 = NativeSupport.raw(a1, 3, Object.class, 0, v578);
                v590[0] = v559;
                v590[1] = "m";
                v590[2] = v588;
                // label LABEL_549:
                v596 = NativeSupport.exceptionOccurred();
                // label LABEL_557:
                if ((v596 instanceof Pl) == 0) {
                    // goto LABEL_600;
                }
                // label LABEL_559:
                if (((int)(NativeSupport.raw(86970, v683))) == 0) {
                    v601 = Object.lookup();
                    return;
                    v603 = new Class[3];
                    v603[0] = MethodHandles.Lookup.class;
                    v603[1] = String.class;
                    v603[2] = MethodType.class;
                    v610 = MethodType.methodType();
                    return;
                    v601.findStatic();
                    return;
                    v615 = new Class[3];
                    v615[0] = Object.class;
                    v615[1] = Long.TYPE;
                    v615[2] = Long.TYPE;
                    v624 = MethodType.methodType();
                    v626 = new Object[3];
                    v626[0] = v601;
                    v626[1] = "m";
                    v626[2] = v624;
                    v683 = InternalUtil.invokeMethodHandle();
                    v683 = InternalUtil.spreadOf();
                    v632 = NewGlobalRef(v683);
                    v683 = sub_46EF4360ED20(a1, 86970, v632);
                }
                v634 = new Object[3];
                v634[0] = v596;
                v639 = Long.valueOf();
                v634[1] = v639;
                v640 = Long.valueOf();
                v634[2] = v640;
                v644 = InternalUtil.invokeSpread();
                if (v644 == 0) {
                    // goto LABEL_598;
                }
                // label LABEL_199:
                Throw();
                return;
                v645 = NewGlobalRef(v683);
                v683 = sub_46EF4360ED20(a1, 86968, v645);
            }
            v561 = env;
            v647 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
            v647[0] = v644;
            v653 = Long.valueOf();
            v647[1] = v653;
            v654 = Long.valueOf();
            v647[2] = v654;
            v658 = InternalUtil.invokeSpread();
            if (v658 != 0) {
                Throw();
            } else {
                v660 = env;
                if (NullPointerException.class == 0) {
                    v598 = NativeSupport.raw(a1);
                    // goto LABEL_620;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_618;
            // goto LABEL_615;
        }
        v684 = v658.N(&0x71ED44FBBE73214D);
        if (NativeSupport.hasException()) {
            // goto LABEL_517;
        }
        if (((int)v684) != 0) {
            return;
        }
        // label LABEL_162:
        v175 = new wX();
        if (v175 != 0) {
            v687 = arg0;
            if (v175 != 0) {
                super.<init>(v687);
                if (self.i != 0) {
                    v684 = self.i.add(v175);
                    return;
                }
            }
            // label LABEL_598:
            // goto LABEL_380;
        }
    }

    // native EA: 0x46ef37b85990  (()La/wV;)
    // lift confidence: low
     wV E() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            int v23;
            long v25;
            long v26;
            long v30;
            long v34;
            long v38;
            int v40;
            long v44;
            long v46;
            long v48;
            long v55;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            int v85;
            int v87;
            double v88;
            long v93;
            long v95;
            long v97;
            long v99;
            long v105;
            long v109;
            long v116;
            long v121;
            long v123;
            long v125;
            long v131;
            long v134;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v152;
            long v154;
            long v156;
            long v163;
            long v165;
            long v170;
            long v171;
            long v176;
            long v178;
            long v182;
            long v183;
            long v185;
            long v187;
            long v189;
            long v196;
            long v201;
            long v204;
            long v212;
            long v214;
            long v220;
            long v228;
            long v234;
            long v235;
            long v239;
            long v240;
            long v244;
            long v246;
            long v253;
            long v258;
            long v261;
            long v269;
            long v271;
            long v280;
            long v286;
            long v288;
            long v297;
            long v299;

        if (((int)(NativeSupport.raw(86986, v297))) == 0) {
            v46 = Object.lookup();
            return null;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v55 = MethodType.methodType();
            v46.findStatic();
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v46;
            v74[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v74[2] = v72;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 86986, v80);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 == 0) {
            // goto LABEL_72;
        }
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_122;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
        }
        if (CPW.class == 0) {
            // goto LABEL_90;
        }
        v22 = env;
        if (self.W == 0) {
            // goto LABEL_122;
        }
        v23 = NativeSupport.raw(a1, self, self.W);
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (((int)(NativeSupport.raw(86989, v297))) != 0) {
            // goto LABEL_23;
        }
        if (Object.class == 0) {
            // goto LABEL_90;
        }
        if (lookup == 0) {
            // goto LABEL_90;
        }
        v97 = Object.lookup();
        // goto LABEL_90;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_195;
        }
        v99 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
        v25 = env;
        if (String.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v99, 1, String.class);
        v25 = env;
        if (MethodType.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v99, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_90;
        }
        v105 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (CPW.class == 0) {
            // goto LABEL_90;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_90;
        }
        v109 = env;
        if (self.findStatic == 0) {
            v93 = NativeSupport.raw(a1);
            // label LABEL_123:
            v134 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_225;
            }
            if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                if ((v93 instanceof Pl) != 0) {
                    // label LABEL_166:
                    if (((int)(NativeSupport.raw(86992, v297))) != 0) {
                        // goto LABEL_213;
                    }
                    v187 = Object.lookup();
                    return null;
                    v189 = new Class[3];
                    v189[0] = MethodHandles.Lookup.class;
                    v189[1] = String.class;
                    v189[2] = MethodType.class;
                    v196 = MethodType.methodType();
                    return null;
                    v187.findStatic();
                    return null;
                    v201 = new Class[3];
                    v204 = env;
                    NativeSupport.raw(a1, v201, 0, Object.class);
                    v201[1] = Long.TYPE;
                    v201[2] = Long.TYPE;
                    v212 = MethodType.methodType();
                    v214 = new Object[3];
                    v214[0] = v187;
                    v214[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v214[2] = v212;
                    v297 = InternalUtil.invokeMethodHandle();
                    v297 = InternalUtil.spreadOf();
                    v220 = NewGlobalRef(v297);
                    // goto LABEL_255;
                }
                // label LABEL_225:
                v240 = env;
                // goto LABEL_226;
            }
            if (((int)(NativeSupport.raw(86991, v297))) != 0) {
                // label LABEL_126:
                v137 = env;
                v138 = NativeSupport.raw(a1, 3, Object.class, 0);
                v138[0] = v93;
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_143;
                }
                v144 = Long.valueOf();
                v138[1] = v144;
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                v145 = Long.valueOf();
                v138[2] = v145;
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
                v149 = InternalUtil.invokeSpread();
                v151 = env;
                if (NativeSupport.hasException()) {
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_164;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_143;
                }
                if (v149 != 0) {
                    Throw(v149);
                } else {
                    v44 = env;
                    if (NullPointerException.class == 0) {
                        // label LABEL_263:
                        v152 = NativeSupport.raw(a1);
                        // label LABEL_164:
                        v185 = env;
                        if ((NativeSupport.raw(a1, v152, Pl.class)) != 0) {
                            // goto LABEL_166;
                        }
                        // goto LABEL_225;
                        // label LABEL_224:
                        NativeSupport.raw(a1);
                        // goto LABEL_225;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_143:
                v152 = NativeSupport.exceptionOccurred();
                // goto LABEL_164;
                // label LABEL_163:
                v152 = NativeSupport.raw(a1);
                // goto LABEL_164;
            }
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            if (lookup == 0) {
                // goto LABEL_143;
            }
            v154 = Object.lookup();
            // goto LABEL_143;
            v137 = env;
            if (Class.class == 0) {
                // goto LABEL_163;
            }
            v156 = NativeSupport.raw(a1, 3, Class.class, 0);
            v137 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v156, 0, MethodHandles.Lookup.class);
            v137 = env;
            if (String.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v156, 1, String.class);
            v137 = env;
            if (MethodType.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v156, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_143;
            }
            v163 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            v165 = env;
            if (self.findStatic == 0) {
                v152 = NativeSupport.raw(a1);
                // goto LABEL_164;
            }
            v288 = NativeSupport.raw(a1, aBxes);
            v154.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Pl.class == 0) {
                v239 = NativeSupport.exceptionOccurred();
                // label LABEL_223:
                v240 = env;
                // label LABEL_226:
                NativeSupport.raw(a1, v239);
                return null;
            }
            v170 = env;
            v171 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v163);
            v170 = env;
            NativeSupport.raw(a1, v171, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_162:
                v183 = NativeSupport.exceptionOccurred();
                // goto LABEL_273;
            }
            v176 = env;
            if (Long.TYPE == 0) {
                v183 = NativeSupport.raw(a1);
                // goto LABEL_273;
            }
            v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v171[1] = v178;
            v171[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v182 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v170 = env;
            v280 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
            v280[0] = v154;
            v280[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v280[2] = v182;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v286 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 86991, v286);
            // goto LABEL_126;
            // goto LABEL_162;
            v183 = NativeSupport.raw(a1);
            // label LABEL_273:
            if ((v183 instanceof Pl) != 0) {
                // goto LABEL_166;
            }
            // goto LABEL_225;
        }
        NativeSupport.raw(a1, "a");
        v299 = v97.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (Integer.class == 0) {
            // goto LABEL_90;
        }
        v22 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_122:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_123;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_195;
        }
        v116 = NativeSupport.raw(a1, 2, Class.class, 0);
        v116[0] = Integer.TYPE;
        if (Long.class == 0) {
            // label LABEL_90:
            v93 = NativeSupport.exceptionOccurred();
            // goto LABEL_123;
        }
        v22 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_122;
        }
        v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v116[1] = v121;
        if (MethodType.class == 0) {
            // goto LABEL_90;
        }
        v123 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_195;
        }
        v125 = NativeSupport.raw(a1, 3, Object.class, 0, v116, v105);
        v125[0] = v97;
        v125[1] = "f";
        v125[2] = v123;
        if (InternalUtil.class == 0) {
            // goto LABEL_90;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_90;
        }
        v297 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_90;
        }
        v297 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        v131 = NewGlobalRef(v297);
        v297 = sub_46EF4360ED20(a1, 86989, v131);
        // label LABEL_23:
        v25 = env;
        if (Object.class == 0) {
            // label LABEL_195:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_123;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_90;
        }
        if (Integer.class == 0) {
            // goto LABEL_90;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_90;
        }
        v30 = Integer.valueOf();
        v26[0] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (Long.class == 0) {
            // goto LABEL_90;
        }
        if (Long.class == 0) {
            // goto LABEL_90;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_90;
        }
        v34 = Long.valueOf();
        v26[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_90;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_90;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_90;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (Integer.class == 0) {
            // goto LABEL_90;
        }
        if (self.intValue == 0) {
            // goto LABEL_90;
        }
        v40 = v38.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (v23 < v40) {
            v44 = env;
            NativeSupport.raw(a1, wV.class, wV.M);
            return null;
            // goto LABEL_143;
            // goto LABEL_263;
            // goto LABEL_143;
        }
        // label LABEL_72:
        if (self == 0) {
            v82 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
        }
        if (CPW.class == 0) {
            // goto LABEL_93;
        }
        v82 = env;
        if (self.i == 0) {
            // goto LABEL_209;
        }
        v83 = NativeSupport.raw(a1, self, self.i);
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (List.class == 0) {
            // goto LABEL_93;
        }
        if (self.size == 0) {
            // goto LABEL_93;
        }
        if (v83 == 0) {
            v82 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_93;
        }
        v85 = v83.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (self == 0) {
            v82 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
        }
        if (CPW.class == 0) {
            // goto LABEL_93;
        }
        v82 = env;
        if (self.W == 0) {
            // goto LABEL_209;
        }
        v87 = NativeSupport.raw(a1, self, self.W);
        if (NativeSupport.hasException()) {
            // label LABEL_93:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_210;
        }
        v88 = ((double)v87) * 0.15;
        if (v88 >= ((double)v85)) {
            v82 = env;
            NativeSupport.raw(a1, wV.class, wV.V);
            return null;
            // goto LABEL_93;
            // label LABEL_209:
            v95 = NativeSupport.raw(a1);
            // label LABEL_210:
            v185 = env;
            if ((NativeSupport.raw(a1, v95, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(86996, v297))) == 0) {
                    v244 = Object.lookup();
                    return null;
                    v246 = new Class[3];
                    v246[0] = MethodHandles.Lookup.class;
                    v246[1] = String.class;
                    v246[2] = MethodType.class;
                    v253 = MethodType.methodType();
                    return null;
                    v244.findStatic();
                    return null;
                    v258 = new Class[3];
                    v261 = env;
                    NativeSupport.raw(a1, v258, 0, Object.class);
                    v258[1] = Long.TYPE;
                    v258[2] = Long.TYPE;
                    v269 = MethodType.methodType();
                    v271 = new Object[3];
                    v271[0] = v244;
                    v271[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v271[2] = v269;
                    v297 = InternalUtil.invokeMethodHandle();
                    v297 = InternalUtil.spreadOf();
                    v220 = NewGlobalRef(v297);
                    // label LABEL_255:
                    v297 = sub_46EF4360ED20(a1, 86996, v220);
                }
                // label LABEL_213:
                v228 = new Object[3];
                v228[0] = v95;
                v234 = Long.valueOf();
                v228[1] = v234;
                v235 = Long.valueOf();
                v228[2] = v235;
                v239 = InternalUtil.invokeSpread();
                if (v239 == 0) {
                    return null;
                }
                // goto LABEL_223;
            }
            // goto LABEL_225;
            // goto LABEL_224;
            // goto LABEL_93;
        }
    }

    // native EA: 0x46ef37b88d10  (()Ljava/util/List;)
    // lift confidence: high
     List w() {
            return self.i;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37b88e10  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37b88e20  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x135B;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CPW.c == 0) {
            // goto LABEL_206;
        }
        v158 = CPW.c.get(v9);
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
        if (CPW.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CPW.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CPW.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CPW.b, v40, 2);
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
        if (CPW.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CPW.d.get(v158);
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
            if (((int)(NativeSupport.raw(86978, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 86978, v119);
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
            if (((int)(NativeSupport.raw(86981, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 86981, v125);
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
                        if (((int)(NativeSupport.raw(86983, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x500043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 86983, v155);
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
            if (CPW.class == 0) {
                // goto LABEL_185;
            }
            if (CPW.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CPW.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CPW.class, CPW.d);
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
        if (CPW.c == 0) {
            // goto LABEL_206;
        }
        v158 = CPW.c.putIfAbsent(v9);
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

    // native EA: 0x46ef37b8b2a0  ((IJIIJ)I)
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

    // native EA: 0x46ef37b8c610  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CPW.a(v73);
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

    // native EA: 0x46ef37b8b3a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CPW.class == 0) {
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
        if (((int)(NativeSupport.raw(86987, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x500043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 86987, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(86988, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 86988, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(86990, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 86990, v86);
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

    // native EA: 0x46ef37b8d210  ((JJ)I)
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
        if (CPW.class == 0) {
            // goto LABEL_138;
        }
        if (CPW.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CPW.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CPW.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CPW.f[0] != 0) {
            // goto LABEL_7;
        }
        if (CPW.class == 0) {
            // goto LABEL_138;
        }
        if (CPW.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CPW.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CPW.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CPW.e[0] != 0) && ((CPW.e[0] instanceof String) != 0)) {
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
                    v62 = ((-29) + ((v5 >> 35) & 0x7F)) + ((((-29) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CPW.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CPW.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CPW.e[0].toCharArray();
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
                        if (CPW.class == 0) {
                            break;
                        }
                        if (CPW.f == 0) {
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
                        if (CPW.f == 0) {
                            // goto LABEL_135;
                        }
                        CPW.f[(int)v6] = v50;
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

    // native EA: 0x46ef37b8e0d0  (()V)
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
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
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
            Object[] v146 = new Object[4];
            Object[] v148 = new Object[5];
            Object[] v157 = new Object[8];
            Object[] v160 = new Object[4];
            Object[] v161 = new Object[6];
            Object[] v162 = new Object[8];
            Object[] v164 = new Object[8];
            Object[] v166 = new Object[6];
            Object[] v167 = new Object[11];

        if (((int)(NativeSupport.raw(86993, v113))) != 0) {
            if (CPW.e == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x34000B00670069);
            v113 = v31.intern();
            v33 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(env, 86993, v33);
            if (CPW.e == 0) {
                // goto LABEL_72;
            }
        }
        CPW.e[0] = v113;
        if (((int)(NativeSupport.raw(86994, v112))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x8002E007F002F);
            v112 = v35.intern();
            v37 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 86994, v37);
        }
        CPW.e[1] = v112;
        if (((int)(NativeSupport.raw(86995, v111))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(&0x2A004000240010);
            v111 = v38.intern();
            v40 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 86995, v40);
        }
        CPW.e[2] = v111;
        CPW.e[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(86997, v110))) != 0) {
            if (CPW.f != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v110 = v41.intern();
            v43 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 86997, v43);
            if (CPW.f != 0) {
                // label LABEL_23:
                CPW.f[3] = v110;
                if (((int)(NativeSupport.raw(86998, v109))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x500006002F002E);
                    v109 = v44.intern();
                    v46 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 86998, v46);
                }
                CPW.e[4] = v109;
                if (((int)(NativeSupport.raw(86999, v108))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x4A00510018007C);
                    v108 = v47.intern();
                    v49 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 86999, v49);
                }
                CPW.e[5] = v108;
                if (((int)(NativeSupport.raw(87000, v107))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x2C00510020000A);
                    v107 = v50.intern();
                    v52 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 87000, v52);
                }
                CPW.e[6] = v107;
                if (((int)(NativeSupport.raw(87001, v106))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x39007600140031);
                    v106 = v53.intern();
                    v55 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 87001, v55);
                }
                CPW.e[7] = v106;
                if (((int)(NativeSupport.raw(87002, v105))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x5A002400100008);
                    v105 = v56.intern();
                    v58 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 87002, v58);
                }
                CPW.e[8] = v105;
                if (((int)(NativeSupport.raw(87003, v104))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v104 = v59.intern();
                    v61 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 87003, v61);
                }
                CPW.e[9] = v104;
                if (((int)(NativeSupport.raw(87004, v103))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x69005700750073);
                    v103 = v62.intern();
                    v64 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 87004, v64);
                }
                CPW.e[10] = v103;
                if (((int)(NativeSupport.raw(87005, v102))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x49004D00220004);
                    v102 = v65.intern();
                    v67 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 87005, v67);
                }
                CPW.e[11] = v102;
                if (((int)(NativeSupport.raw(87006, v101))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v101 = v68.intern();
                    v70 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 87006, v70);
                }
                CPW.e[12] = v101;
                if (((int)(NativeSupport.raw(87008, v100))) != 0) {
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
                    v71 = NativeSupport.newString(stack);
                    v100 = v71.intern();
                    v73 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 87008, v73);
                }
                CPW.e[13] = v100;
                if (((int)(NativeSupport.raw(87010, v99))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v74 = NativeSupport.newString(&0x3D000400660078);
                    v99 = v74.intern();
                    v76 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 87010, v76);
                }
                CPW.e[14] = v99;
                if (((int)(NativeSupport.raw(87011, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v98 = v77.intern();
                    v79 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 87011, v79);
                }
                CPW.e[15] = v98;
                if (((int)(NativeSupport.raw(87012, v97))) != 0) {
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
                    v80 = NativeSupport.newString(stack);
                    v97 = v80.intern();
                    v82 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 87012, v82);
                }
                CPW.e[16] = v97;
                if (((int)(NativeSupport.raw(87013, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v96 = v83.intern();
                    v85 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 87013, v85);
                }
                CPW.e[17] = v96;
                if (((int)(NativeSupport.raw(87014, v95))) != 0) {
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
                    v86 = NativeSupport.newString(stack);
                    v95 = v86.intern();
                    v88 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 87014, v88);
                }
                CPW.e[18] = v95;
                if (((int)(NativeSupport.raw(87015, v94))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v94 = v90.intern();
                    v92 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 87015, v92);
                }
                CPW.e[19] = v94;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef37b90030  ((JJ)Ljava/lang/Class;)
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

        v53 = CPW.a(arg0);
        v54 = v53;
        if (CPW.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CPW.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CPW.e[0] == 0) || (v15 = CPW.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CPW.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CPW.class == 0) {
            // goto LABEL_41;
        }
        if (CPW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CPW.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CPW.class, CPW.f);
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
        if (CPW.class == 0) {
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
        if (CPW.class == 0) {
            // goto LABEL_41;
        }
        if (CPW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CPW.class, CPW.e);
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

    // native EA: 0x46ef37b90810  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37b90c90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CPW.class == 0) {
            // goto LABEL_4;
        }
        if (CPW.a == 0) {
            // goto LABEL_4;
        }
        v30 = CPW.a(arg0);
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
                if (CPW.class == 0) {
                    // goto LABEL_4;
                }
                if (CPW.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CPW.b(v30);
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

    // native EA: 0x46ef37b91070  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CPW.class == 0) {
            // goto LABEL_4;
        }
        if (CPW.a == 0) {
            // goto LABEL_4;
        }
        v150 = CPW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPW.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CPW.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CPW.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CPW.e[0] != 0) {
            v16 = CPW.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CPW.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CPW.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CPW.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CPW.f[0] != 0) {
                        v150 = CPW.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CPW.f[0] != 0) {
                            v150 = CPW.f[0].substring(v151);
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
                            if (CPW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CPW.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CPW.b(v150);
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
                            if (CPW.f[0] != 0) {
                                v150 = CPW.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CPW.f[0] != 0) {
                                    v150 = CPW.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CPW.f[0] != 0) {
                                        v150 = CPW.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CPW.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CPW.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CPW.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CPW.e == 0) {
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
                                                if (CPW.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CPW.e[(int)v151] = v124;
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
                                                        if (CPW.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CPW.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CPW.b(v150);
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
                                            if (CPW.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CPW.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(87007, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 87007, v94);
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
                                                if (((int)(NativeSupport.raw(87009, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 87009, v148);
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
                                            if (CPW.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CPW.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CPW.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CPW.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CPW.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CPW.b(&0x3186A6F2C03C4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CPW.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CPW.class == 0) {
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
        v108 = CPW.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CPW.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CPW.e[0].getKey();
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

    // native EA: 0x46ef37b93050  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37b937d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CPW.class == 0) {
            // goto LABEL_4;
        }
        if (CPW.a == 0) {
            // goto LABEL_4;
        }
        v37 = CPW.a(arg0);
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
                if (CPW.class == 0) {
                    // goto LABEL_4;
                }
                if (CPW.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CPW.b(v37);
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

    // native EA: 0x46ef37b93c30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CPW.class == 0) {
            // goto LABEL_4;
        }
        if (CPW.a == 0) {
            // goto LABEL_4;
        }
        v315 = CPW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPW.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CPW.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CPW.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CPW.e[0] == 0) || (v16 = CPW.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CPW.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CPW.e[0] != 0) {
                v315 = CPW.e[0].getKey();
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
        if (CPW.class == 0) {
            // goto LABEL_4;
        }
        if (CPW.b == 0) {
            // goto LABEL_4;
        }
        v315 = CPW.b(v315);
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
                if (CPW.class == 0) {
                    // goto LABEL_4;
                }
                if (CPW.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CPW.b(v315);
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
        if (CPW.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CPW.a == 0) {
                // goto LABEL_4;
            }
            v315 = CPW.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(87016, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 87016, v105);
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
                v315 = CPW.b(&0x3186A6F2C03C4);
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
                            if (CPW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CPW.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CPW.b(v315);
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
                        if (CPW.e == 0) {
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
                        if (CPW.e == 0) {
                            // goto LABEL_289;
                        }
                        CPW.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(87017, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 87017, v172);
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
                        if (((int)(NativeSupport.raw(87018, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 87018, v197);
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
                        if (CPW.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CPW.e[0].getName();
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
                        if (CPW.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CPW.e[0].getName();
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
                                if (((int)(NativeSupport.raw(87019, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 87019, v223);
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
                        if (CPW.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CPW.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CPW.b(&0x3186A6F2C03C4);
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
            if (CPW.class == 0) {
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

    // native EA: 0x46ef37b97150  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 170)) > 0x31) || (, !(_bittest64(&0x2002000000001, (int)(v139 + 86))))) {
            if (((int)v139) != 100) {
                if (CPW.class == 0) {
                    // goto LABEL_19;
                }
                if (CPW.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CPW.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CPW.class, CPW.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CPW.e == 0) {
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
                v139 = NativeSupport.raw(a1, CPW.class, CPW.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CPW.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CPW.class, CPW.a, arg4);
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
                                    if (v139 == 109) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 216) {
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
        if (CPW.class == 0) {
            // goto LABEL_19;
        }
        if (CPW.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CPW.class, CPW.c, arg4);
        v20 = env;
        if (CPW.e == 0) {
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
        v139 = NativeSupport.raw(a1, CPW.class, CPW.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CPW.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CPW.class, CPW.a, arg4);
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
                            case 170:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 219:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 207:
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
        if (((int)(NativeSupport.raw(87023, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 87023, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(87024, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 87024, v111);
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
        if (((int)(NativeSupport.raw(87025, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 87025, v114);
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

    // native EA: 0x46ef37b98f70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CPW.a(arg0);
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

    // native EA: 0x46ef37b995f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CPW.class == 0) {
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
        if (CPW.class == 0) {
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
        if (((int)(NativeSupport.raw(87020, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x500043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 87020, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(87021, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 87021, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(87022, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 87022, v79);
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
            super.<init>(v86, CPW.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37b9a7b0  (()V)
    // lift confidence: low
    private static void _9828ec03ef23655a613d8aae98b912a0() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            int v76;
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v108;
            int v110;
            long v112;
            int v113;
            long v115;
            int v116;
            long v118;
            int v119;
            long v121;
            int v122;
            int v124;
            int v128;
            long v129;
            int v130;
            long v131;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            int v152;
            int v154;
            long v163;
            long v169;
            long v171;
            long v178;
            long v187;
            long v194;
            long v196;
            long v202;
            long v204;
            long v208;
            long v212;
            long v216;
            long v224;
            long v225;
            long v226;
            long v227;
            long v241;
            long v245;
            long v246;
            long v247;
            long v248;
            int v271;
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v224 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v224 == 0) {
            // goto LABEL_230;
        }
        v224 = v224.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Qg == 0) {
            // goto LABEL_4;
        }
        v224 = odd.Qg(v224);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPW.class == 0) {
            // goto LABEL_4;
        }
        if (CPW.a == 0) {
            // goto LABEL_4;
        }
        CPW.a = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224 = 20;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v224 = new Object[(int)v224];
        if (v224 == 0) {
            // goto LABEL_4;
        }
        if (CPW.e == 0) {
            // goto LABEL_4;
        }
        CPW.e = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224 = 20;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v224 = new String[(int)v224];
        if (v224 == 0) {
            // goto LABEL_4;
        }
        if (CPW.f == 0) {
            // goto LABEL_4;
        }
        CPW.f = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPW.a == 0) {
            // goto LABEL_4;
        }
        CPW.a();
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
        v226.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_230;
        }
        super.<init>(v226);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPW.class == 0) {
            // goto LABEL_4;
        }
        if (CPW.d == 0) {
            // goto LABEL_4;
        }
        CPW.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPW.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = CPW.a ^ 0x11CA50549CB3;
        if (((int)(NativeSupport.raw(87029, v248))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v248 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v248);
            v30 = sub_46EF4360ED20(env, 87029, v49);
        }
        v224 = Cipher.getInstance(v30);
        v225 = (int)(((int)(v224 >>> 32)) >>> 32);
        v225 = 2;
        if (((int)(NativeSupport.raw(87031, v247))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v247 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v247);
            v35 = sub_46EF4360ED20(env, 87031, v52);
        }
        v226.m256i_i64[0] = v35;
        v226.m256i_i64[0] = SecretKeyFactory.getInstance(v226);
        v226.m256i_i32[2] = 8;
        v39 = new byte[8];
        v226.m256i_i64[1] = v39;
        if (v39 != 0) {
            v226.m256i_i64[2] = v39;
            v226.m256i_i32[6] = 0;
            v227 = (int)(SHIBYTE(CPW.a));
            if ((v226.m256i_i32[6] >= v39.length) || (v226.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_231;
            }
            NativeSupport.setByteArrayRegion(v39, v226.m256i_u32[6], 1, v227);
            while (1) {
                v226.m256i_i64[2] = v226.m256i_i64[1];
                v226.m256i_i32[6] = 1;
                v227 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v226.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v226.m256i_i64[1].length;
                if ((v226.m256i_i32[6] >= v57) || (v226.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                if (0 >= 0xFF) {
                    v271 = *v226.m256i_i8;
                    *v226.m256i_i8 = v271;
                } else {
                    v54 = 0 + 1;
                }
                v226.m256i_i32[4] = ++v44;
                v226.m256i_i32[6] = 8;
                if (8 == 64) {
                    v226.m256i_i64[2] = new DESKeySpec();
                    if (v226.m256i_i64[2] != 0) {
                        *(v226.m256i_u64[2]) = *(v226.m256i_u64[1]);
                        v226.m256i_i64[1] = v226.m256i_i64[3];
                        v226.m256i_i64[2] = v226.m256i_i64[3];
                        v226.m256i_i64[3] = v226.m256i_i64[2];
                        if (v226.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v226.m256i_u64[3]);
                        if (v226.m256i_i64[0] == 0) {
                            break;
                        }
                        v226.m256i_i64[0] = v226.m256i_i64[0].generateSecret(v226.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v226.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v226.m256i_i64[2] = v64;
                            v226.m256i_i32[6] = 8;
                            v226.m256i_i64[3] = new byte[8];
                            if (v226.m256i_i64[3] != 0) {
                                if (v226.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v226.m256i_u64[3]);
                                if (v224 == 0) {
                                    break;
                                }
                                v224.init(v225);
                                v224 = 2;
                                v69 = new long[2];
                                if (v69 != 0) {
                                    v224 = 0;
                                    if (((int)(NativeSupport.raw(87032, v246))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v72 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v246 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v246);
                                        v71 = sub_46EF4360ED20(env, 87032, v74);
                                    }
                                    v224 = sub_46EF4360F510(env, v71);
                                    v225 = 0;
                                    v226.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_230;
                                        }
                                        v224 = v71.substring(v225);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(87034, v245))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v82 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v245 = v82.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v84 = NewGlobalRef(v245);
                                            v81 = sub_46EF4360ED20(env, 87034, v84);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v224 == 0) {
                                            // goto LABEL_230;
                                        }
                                        v224 = v224.getBytes(v81);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v225 = 0;
                                        v226.m256i_i64[0] = v224;
                                        v226.m256i_i32[2] = 0;
                                        if (v224 == 0) {
                                            // goto LABEL_230;
                                        }
                                        if (v226.m256i_i32[2] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v88 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[0] = *(v88 + v226.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v224, v88, 2);
                                        v226.m256i_i64[0] = ((long)v226.m256i_u32[0]) << 56;
                                        v226.m256i_i64[1] = v224;
                                        v226.m256i_i32[4] = 1;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v90 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v90, 2);
                                        v226.m256i_i64[2] = 2;
                                        v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 48;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v92 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v92, 2);
                                        v226.m256i_i64[2] = 3;
                                        v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 40;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v94 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v94, 2);
                                        v226.m256i_i64[2] = 4;
                                        v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 32;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v96 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v96, 2);
                                        v226.m256i_i64[2] = 5;
                                        v226.m256i_i64[0] = (int)(v226.m256i_i32[2] << 24);
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v98 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v98, 2);
                                        v226.m256i_i64[2] = 6;
                                        v226.m256i_i64[0] = v226.m256i_u8[8] << 16;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v100 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v100, 2);
                                        v226.m256i_i64[2] = 7;
                                        v226.m256i_i64[0] = (int)(v226.m256i_i16[4] << 8);
                                        v226.m256i_i64[1] = v224;
                                        if ((v226.m256i_i32[4] >= v224.length) || (v226.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v102 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v102, 2);
                                        v226.m256i_i64[0] = v226.m256i_u8[8];
                                        v226.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v226.m256i_u64[1]) = *v226.m256i_i8;
                                        v226.m256i_i64[0] = v226.m256i_i64[2];
                                        v226.m256i_i32[2] = 8;
                                        v104 = new byte[8];
                                        v226.m256i_i64[1] = v104;
                                        if (v104 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v226.m256i_i64[2] = v104;
                                        v226.m256i_i32[6] = 0;
                                        v227 = (int)(SHIBYTE(v226.m256i_u64[1]));
                                        if (v226.m256i_i32[6] >= v104.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v104, v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 1;
                                        v227 = (int)(SBYTE6(v226.m256i_u64[1]));
                                        v108 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v108) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 2;
                                        v227 = (int)(SBYTE5(v226.m256i_u64[1]));
                                        v110 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 3;
                                        v112 = (int)(v226.m256i_u64[1] >>> 32);
                                        v112 = SBYTE4(v226.m256i_u64[1]);
                                        v113 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v113) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v112);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 4;
                                        v115 = v226.m256i_u64[1] >> 24;
                                        v115 = SBYTE3(v226.m256i_u64[1]);
                                        v116 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v116) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v115);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 5;
                                        v118 = v226.m256i_u64[1] >> 16;
                                        v118 = SBYTE2(v226.m256i_u64[1]);
                                        v119 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v119) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v118);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 6;
                                        v121 = v226.m256i_u64[1] >> 8;
                                        v121 = SBYTE1(v226.m256i_u64[1]);
                                        v122 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v122) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v121);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 7;
                                        v227 = (int)(((int)(v226.m256i_u64[1] >>> 32)) >>> 32);
                                        v227 = (byte)v226.m256i_u64[1];
                                        v124 = v226.m256i_i64[1].length;
                                        if ((v226.m256i_i32[6] >= v124) || (v226.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[1] = v224;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v226.m256i_i64[1] == 0) {
                                            // goto LABEL_230;
                                        }
                                        v226.m256i_i64[1] = v226.m256i_i64[1].doFinal(v226.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v226.m256i_i32[4] = 0;
                                        if (v226.m256i_i64[1] == 0) {
                                            // goto LABEL_230;
                                        }
                                        v128 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[4] >= v128) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v129 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[2] = *(v129 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v129, 2);
                                        v226.m256i_i64[1] = ((long)v226.m256i_u32[2]) << 56;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 1;
                                        v130 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v131 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v131, 2);
                                        v226.m256i_i64[3] = 2;
                                        v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 48;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v132 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v133 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v133, 2);
                                        v226.m256i_i64[3] = 3;
                                        v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 40;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v134 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v135 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v135, 2);
                                        v226.m256i_i64[3] = 4;
                                        v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 32;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v136 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v137 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v137, 2);
                                        v226.m256i_i64[3] = 5;
                                        v226.m256i_i64[1] = (int)(v226.m256i_i32[4] << 24);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v138 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v139 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v139, 2);
                                        v226.m256i_i64[3] = 6;
                                        v226.m256i_i64[1] = v226.m256i_u8[16] << 16;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v140 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v141 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v141, 2);
                                        v226.m256i_i64[3] = 7;
                                        v226.m256i_i64[1] = (int)(v226.m256i_i16[8] << 8);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v142 = v226.m256i_i64[1].length;
                                        if ((v226.m256i_i32[6] >= v142) || (v226.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v143 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v143, 2);
                                        v226.m256i_i64[3] = 255;
                                        v226.m256i_i64[1] = v226.m256i_u8[16];
                                        *(v226.m256i_u64[1]) = *v226.m256i_i8;
                                        v226.m256i_i64[0] = v226.m256i_i64[2];
                                        v144 = v54 + 1;
                                        if ((v54 + 1) < 0x100) {
        }
                                        if (v69 == 0) {
                                            // goto LABEL_230;
                                        }
                                        if ((((int)v225) >= v69.length) || (((int)v225) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v69, (int)v225, 1, v226.m256i_i64[0]);
                                        v224 = 8;
                                        v225 = v224;
                                        if (8 >= v224) {
                                            CPW.b = v69;
                                            v163 = new ConcurrentHashMap();
                                            if (v163 != 0) {
                                                if (v163 == 0) {
                                                    // goto LABEL_230;
                                                }
                                                super.<init>();
                                                CPW.c = v163;
                                                v224 = 25084;
                                                v226.m256i_i64[0] = 0xDEDD55028FBB984;
                                                v225 = CPW.a ^ 0xDEDC49A78AF2537;
                                                if (((int)(NativeSupport.raw(87035, v241))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v178 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169.findStatic();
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
                                                    v187 = new Class[2];
                                                    v187[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v187[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v194 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v196 = new Object[3];
                                                    v196[0] = v169;
                                                    v196[1] = "f";
                                                    v196[2] = v194;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v241 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v241 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v202 = NewGlobalRef(v241);
                                                    v241 = sub_46EF4360ED20(env, 87035, v202);
                                                }
                                                v204 = new Object[2];
                                                v208 = Integer.valueOf();
                                                v204[0] = v208;
                                                v212 = Long.valueOf();
                                                v204[1] = v212;
                                                v216 = InternalUtil.invokeSpread();
                                                v224 = v216.intValue();
                                                CPW.r = (int)v224;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v152 = 0 + 1;
                                        }
                                        v225 = 8;
                                        v154 = 8 + 8;
                                        v226.m256i_i32[0] = 8 + 8;
                                        v76 = 0 + 1;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_230:
            // label LABEL_231:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
