package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/m7
public class m7 {

    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public m7() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3be8f960  ((La/yV;ILjava/util/function/Consumer;)V)
    // lift confidence: low
    public static void r(yV arg0, int arg1, Consumer arg2) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallNonvirtualVoidMethodA x2, CallStaticBooleanMethodA x2, CallVoidMethodA x2, ExceptionCheck x220, ExceptionClear x29, ExceptionOccurred x67, GetStaticLongField x1, GetStaticObjectField x54, IsInstanceOf x26, NewGlobalRef x21, NewObjectArray x84, NewStringUTF x42, PopLocalFrame x1, SetObjectArrayElement x248, Throw x12, ThrowNew x9
        return;
    }

    // native EA: 0x46ef3be9d0b0  ((La/i9;)Z)
    // lift confidence: low
    private static boolean X(i9 arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            byte v21;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            byte v37;
            long v39;
            long v41;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v76;
            long v78;
            long v84;
            long v86;
            long v92;
            long v94;
            long v100;
            long v104;
            long v106;
            long v112;
            long v113;
            long v115;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v132;
            long v134;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v152;
            long v154;
            long v157;
            long v158;
            long v164;
            long v165;
            long v169;
            long v171;
            long v172;
            long v175;
            long v178;
            long v179;
            long v182;
            long v186;
            long v188;
            long v193;
            long v194;
            long v199;
            long v201;
            long v205;
            long v206;
            long v208;
            long v209;
            long v212;
            long v216;
            long v218;
            long v223;
            long v224;
            long v229;
            long v231;
            long v235;
            long v236;
            long v238;
            long v241;
            long v245;
            long v247;
            long v252;
            long v253;
            long v258;
            long v260;
            long v264;
            long v265;
            long v268;
            long v269;
            long v275;
            long v276;
            long v280;
            long v282;
            long v283;
            long v285;
            long v287;
            long v294;
            long v296;
            long v301;
            long v302;
            long v307;
            long v309;
            long v313;
            long v314;
            long v317;
            long v323;
            long v324;
            long v328;
            long v330;
            long v334;
            long v336;
            long v343;
            long v348;
            long v351;
            long v359;
            long v361;
            long v367;
            long v369;
            long v371;
            long v372;
            long v378;
            long v379;
            long v383;
            long v385;
            long v386;
            long v388;
            long v390;
            long v392;
            long v395;
            long v397;
            long v399;
            long v400;
            long v407;
            long v409;
            long v413;
            long v417;
            long v420;
            long v423;
            long v425;
            long v431;
            long v433;
            long v439;
            long v442;
            long v448;
            long v450;
            long v455;
            long v461;
            long v464;
            long v470;
            long v473;
            long v478;
            long v479;
            long v483;
            byte v485;
            long v488;
            long v489;
            long v495;
            long v497;
            long v501;
            long v505;
            long v507;
            long v510;
            long v512;
            long v518;
            long v520;
            long v526;
            long v527;
            long v532;
            long v533;
            long v534;
            long v538;
            long v540;
            long v546;
            long v554;
            long v561;
            long v564;
            long v566;
            long v572;
            long v574;
            long v576;
            long v579;
            long v582;
            long v591;
            long v598;
            long v601;
            long v603;
            long v609;
            long v612;
            long v618;
            long v619;
            long v623;
            long v628;
            long v630;
            long v632;
            long v634;
            long v639;
            long v640;
            long v650;
            long v651;
            long v652;
            long v653;

        if (((int)(NativeSupport.raw(30857, v650))) == 0) {
            v39 = Object.lookup();
            return false;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "\u00ca";
            v67[2] = v65;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 30857, v73);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.booleanValue();
        if (((int)(NativeSupport.raw(30859, v650))) != 0) {
            // label LABEL_18:
            v23 = env;
            v24 = NativeSupport.raw(a1, 3, Object.class, 0);
            v24[0] = arg0;
            v30 = Long.valueOf();
            v24[1] = v30;
            v31 = Long.valueOf();
            v24[2] = v31;
            v35 = InternalUtil.invokeSpread();
            v37 = v35.booleanValue();
            if ((v21 == 0) || (v37 != 0)) {
                return false;
            }
            if (((int)(NativeSupport.raw(30863, v650))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_335;
                }
                if (lookup == 0) {
                    // goto LABEL_335;
                }
                v390 = Object.lookup();
                // goto LABEL_335;
                v399 = env;
                if (Class.class == 0) {
                    // goto LABEL_507;
                }
                v400 = NativeSupport.raw(a1, 3, Class.class, 0);
                v399 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_507;
                }
                NativeSupport.raw(a1, v400, 0, MethodHandles.Lookup.class);
                v399 = env;
                if (String.class == 0) {
                    // goto LABEL_507;
                }
                NativeSupport.raw(a1, v400, 1, String.class);
                v399 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_507;
                }
                NativeSupport.raw(a1, v400, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_335;
                }
                v407 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                // goto LABEL_335;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_335;
                }
                v409 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_508;
                }
                v639 = NativeSupport.raw(a1, aBxes);
                v651 = v390.findStatic();
                // goto LABEL_335;
                v399 = env;
                if (Class.class == 0) {
                    // goto LABEL_507;
                }
                v413 = NativeSupport.raw(a1, 2, Class.class, 0, v639, v407);
                if (Long.class == 0) {
                    // goto LABEL_335;
                }
                v417 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_509;
                }
                v420 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v413[0] = v420;
                v413[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_335;
                }
                v423 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                v399 = env;
                if (Object.class == 0) {
                    // goto LABEL_507;
                }
                v425 = NativeSupport.raw(a1, 3, Object.class, 0, v413);
                v425[0] = v390;
                v425[1] = "\u00f1";
                v425[2] = v423;
                if (InternalUtil.class == 0) {
                    // goto LABEL_335;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_335;
                }
                v650 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_335;
                }
                v650 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                v431 = NewGlobalRef(v650);
                v650 = sub_46EF4360ED20(a1, 30863, v431);
            }
            v371 = env;
            if (Object.class == 0) {
                // goto LABEL_474;
            }
            v372 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_473;
            }
            if (Long.class == 0) {
                // goto LABEL_473;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_473;
            }
            v378 = Long.valueOf();
            v372[0] = v378;
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            v379 = Long.valueOf();
            v372[1] = v379;
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_473;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_473;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_473;
            }
            v383 = InternalUtil.invokeSpread();
            v385 = env;
            if (NativeSupport.hasException()) {
                v386 = NativeSupport.raw(a1);
                // goto LABEL_336;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_335;
            }
            if (((int)(NativeSupport.raw(30865, v650))) != 0) {
                // label LABEL_420:
                v371 = env;
                v473 = NativeSupport.raw(a1, 4, Object.class, 0, v372);
                v473[0] = arg0;
                v473[1] = v383;
                v478 = Long.valueOf();
                v473[2] = v478;
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                v479 = Long.valueOf();
                v473[3] = v479;
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                v483 = InternalUtil.invokeSpread();
                v485 = v483.booleanValue();
                if (v485 != 0) {
                    return false;
                }
                if (((int)(NativeSupport.raw(30872, v650))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_554;
                    }
                    if (lookup == 0) {
                        // goto LABEL_554;
                    }
                    v651 = Object.lookup();
                    // goto LABEL_554;
                    v488 = env;
                    if (Class.class == 0) {
                        // goto LABEL_555;
                    }
                    v489 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v488 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_555;
                    }
                    NativeSupport.raw(a1, v489, 0, MethodHandles.Lookup.class);
                    v488 = env;
                    if (String.class == 0) {
                        // goto LABEL_555;
                    }
                    NativeSupport.raw(a1, v489, 1, String.class);
                    v488 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_555;
                    }
                    NativeSupport.raw(a1, v489, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_554;
                    }
                    v495 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_554;
                    }
                    // goto LABEL_554;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_554;
                    }
                    v497 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_556;
                    }
                    v640 = NativeSupport.raw(a1, aBxes);
                    v651 = v651.findStatic();
                    // goto LABEL_554;
                    v488 = env;
                    if (Class.class == 0) {
                        // goto LABEL_555;
                    }
                    v501 = NativeSupport.raw(a1, 2, Class.class, 0, v640, v495);
                    if (Long.class == 0) {
                        // goto LABEL_554;
                    }
                    v505 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_557:
                        v533 = NativeSupport.raw(a1);
                        // label LABEL_558:
                        v392 = env;
                        if ((NativeSupport.raw(a1, v533, Pl.class)) == 0) {
                            if ((v533 instanceof Pl) == 0) {
                                // goto LABEL_266;
                            }
                            // goto LABEL_252;
                        }
                        // goto LABEL_214;
                        // goto LABEL_562;
                    }
                    v507 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v501[0] = v507;
                    v501[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_554;
                    }
                    v510 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_554;
                    }
                    v488 = env;
                    if (Object.class == 0) {
                        // goto LABEL_555;
                    }
                    v512 = NativeSupport.raw(a1, 3, Object.class, 0, v501);
                    v512[0] = v651;
                    v512[1] = "\u00f1";
                    v512[2] = v510;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_554;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_554;
                    }
                    v650 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_554;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_554;
                    }
                    v650 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_554;
                    }
                    v518 = NewGlobalRef(v650);
                    v650 = sub_46EF4360ED20(a1, 30872, v518);
                }
                v488 = env;
                if (Object.class == 0) {
                    // goto LABEL_555;
                }
                v520 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_554;
                }
                if (Long.class == 0) {
                    // goto LABEL_554;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_554;
                }
                v526 = Long.valueOf();
                v520[0] = v526;
                if (NativeSupport.hasException()) {
                    // goto LABEL_554;
                }
                v527 = Long.valueOf();
                v520[1] = v527;
                if (NativeSupport.hasException()) {
                    // goto LABEL_554;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_554;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_554;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_554;
                }
                v651 = InternalUtil.invokeSpread();
                v532 = env;
                if (NativeSupport.hasException()) {
                    v533 = NativeSupport.raw(a1);
                    // goto LABEL_558;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_554;
                }
                if (((int)(NativeSupport.raw(30874, v650))) != 0) {
                    // label LABEL_541:
                    v488 = env;
                    v612 = NativeSupport.raw(a1, 4, Object.class, 0, v520);
                    v612[0] = arg0;
                    v612[1] = v651;
                    v618 = Long.valueOf();
                    v612[2] = v618;
                    v619 = Long.valueOf();
                    v612[3] = v619;
                    v623 = InternalUtil.invokeSpread();
                    v623.booleanValue();
                    return false;
                    // goto LABEL_554;
                    // goto LABEL_555;
                }
                // label LABEL_554:
                v533 = NativeSupport.exceptionOccurred();
                // goto LABEL_558;
                v488 = env;
                if (Class.class == 0) {
                    // goto LABEL_555;
                }
                v576 = NativeSupport.raw(a1, 3, Class.class, 0);
                v488 = env;
                // label LABEL_555:
                v533 = NativeSupport.raw(a1);
                // goto LABEL_558;
                NativeSupport.raw(a1, v576, 2, v579);
                if (methodType == 0) {
                    // goto LABEL_554;
                }
                v582 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_554;
                }
                // goto LABEL_554;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_554;
                }
                v497 = env;
                NativeSupport.raw(a1, aBxes);
                v652 = v574.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_554;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_554;
                }
                v505 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v488 = env;
                if (Class.class == 0) {
                    // goto LABEL_555;
                }
                v591 = NativeSupport.raw(a1, 4, Class.class, 0);
                v488 = env;
                if (Object.class == 0) {
                    // goto LABEL_555;
                }
                NativeSupport.raw(a1, v591, 0, Object.class);
                v591[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_554;
                }
                v505 = env;
                v598 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v591[2] = v598;
                v591[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_554;
                }
                v601 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_554;
                }
                v488 = env;
                v603 = NativeSupport.raw(a1, 3, Object.class, 0, v591, v582);
                v603[0] = v574;
                v603[1] = "\u00d6";
                v603[2] = v601;
                v650 = InternalUtil.invokeMethodHandle();
                v650 = InternalUtil.spreadOf();
                v609 = NewGlobalRef(v650);
                v650 = sub_46EF4360ED20(a1, 30874, v609);
                // goto LABEL_541;
                // goto LABEL_554;
                // goto LABEL_555;
                // goto LABEL_557;
                // label LABEL_556:
                v533 = NativeSupport.raw(a1);
                // goto LABEL_558;
                // goto LABEL_335;
                // goto LABEL_473;
                // label LABEL_335:
                v386 = NativeSupport.exceptionOccurred();
                // goto LABEL_336;
                // label LABEL_473:
                v534 = NativeSupport.exceptionOccurred();
                // goto LABEL_475;
                // label LABEL_474:
                v534 = NativeSupport.raw(a1);
                // label LABEL_475:
                v392 = env;
                if ((NativeSupport.raw(a1, v534, Pl.class)) == 0) {
                    v450 = env;
                    // label LABEL_395:
                    if ((NativeSupport.raw(a1, v534, Pl.class)) == 0) {
                        // goto LABEL_266;
                    }
                    // goto LABEL_130;
                }
                // label LABEL_112:
                if (((int)(NativeSupport.raw(30867, v650))) != 0) {
                    // goto LABEL_113;
                }
                if (Object.class == 0) {
                    // goto LABEL_127;
                }
                if (lookup == 0) {
                    // goto LABEL_127;
                }
                v154 = Object.lookup();
                // goto LABEL_127;
                v208 = env;
                if (Class.class == 0) {
                    // goto LABEL_191;
                }
                v209 = NativeSupport.raw(a1, 3, Class.class, 0);
                v208 = env;
                // label LABEL_191:
                v152 = NativeSupport.raw(a1);
                // goto LABEL_128;
                NativeSupport.raw(a1, v209, 2, v212);
                if (methodType == 0) {
                    // goto LABEL_127;
                }
                v216 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                // goto LABEL_127;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_127;
                }
                v218 = env;
                if (self.findStatic == 0) {
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_128;
                }
                v630 = NativeSupport.raw(a1, aBxes);
                v154.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                if (Pl.class == 0) {
                    // goto LABEL_312;
                }
                v223 = env;
                v224 = NativeSupport.raw(a1, 3, Class.class, 0, v630, v216);
                v223 = env;
                NativeSupport.raw(a1, v224, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_190;
                }
                v229 = env;
                if (Long.TYPE == 0) {
                    v236 = NativeSupport.raw(a1);
                    // goto LABEL_394;
                }
                v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v224[1] = v231;
                v224[2] = Long.TYPE;
                // label LABEL_190:
                // label LABEL_394:
                v450 = env;
                // goto LABEL_395;
                v223 = env;
                v442 = NativeSupport.raw(a1, 3, Object.class, 0, v224);
                v442[0] = v154;
                v442[1] = "\u00ca";
                v442[2] = v235;
                v650 = InternalUtil.invokeMethodHandle();
                v650 = InternalUtil.spreadOf();
                v448 = NewGlobalRef(v650);
                v650 = sub_46EF4360ED20(a1, 30867, v448);
                // label LABEL_113:
                v137 = env;
                if (Object.class == 0) {
                    v113 = NativeSupport.raw(a1);
                    v115 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_265;
                    }
                    if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                        // goto LABEL_266;
                    }
                    // goto LABEL_130;
                }
                v138 = NativeSupport.raw(a1, 3, Object.class, 0);
                v138[0] = v113;
                v144 = Long.valueOf();
                v138[1] = v144;
                v145 = Long.valueOf();
                v138[2] = v145;
                v149 = InternalUtil.invokeSpread();
                v151 = env;
                if (NativeSupport.hasException()) {
                    v152 = NativeSupport.raw(a1);
                    // label LABEL_128:
                    v115 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_265;
                    }
                    if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                        // goto LABEL_266;
                    }
                    // label LABEL_130:
                    if (((int)(NativeSupport.raw(30870, v650))) != 0) {
                        // goto LABEL_131;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_148;
                    }
                    if (lookup == 0) {
                        // goto LABEL_148;
                    }
                    v175 = Object.lookup();
                    // goto LABEL_148;
                    v157 = env;
                    if (Class.class == 0) {
                        // goto LABEL_211;
                    }
                    v238 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v157 = env;
                    // label LABEL_211:
                    v172 = NativeSupport.raw(a1);
                    // goto LABEL_212;
                    NativeSupport.raw(a1, v238, 2, v241);
                    if (methodType == 0) {
                        // goto LABEL_148;
                    }
                    v245 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_148;
                    }
                    // goto LABEL_148;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_148;
                    }
                    v247 = env;
                    if (self.findStatic == 0) {
                        v172 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                    }
                    v632 = NativeSupport.raw(a1, aBxes);
                    v175.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_148;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_312;
                    }
                    v252 = env;
                    v253 = NativeSupport.raw(a1, 3, Class.class, 0, v632, v245);
                    v252 = env;
                    NativeSupport.raw(a1, v253, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_210:
                        v265 = NativeSupport.exceptionOccurred();
                        // goto LABEL_405;
                    }
                    v258 = env;
                    if (Long.TYPE == 0) {
                        v265 = NativeSupport.raw(a1);
                        // goto LABEL_405;
                    }
                    v260 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v253[1] = v260;
                    v253[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_210;
                    }
                    v264 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_210;
                    }
                    v252 = env;
                    v455 = NativeSupport.raw(a1, 3, Object.class, 0, v253);
                    v455[0] = v175;
                    v455[1] = "\u00ca";
                    v455[2] = v264;
                    v650 = InternalUtil.invokeMethodHandle();
                    v650 = InternalUtil.spreadOf();
                    v461 = NewGlobalRef(v650);
                    v650 = sub_46EF4360ED20(a1, 30870, v461);
                    // label LABEL_131:
                    v157 = env;
                    v158 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v158[0] = v152;
                    v164 = Long.valueOf();
                    v158[1] = v164;
                    v165 = Long.valueOf();
                    v158[2] = v165;
                    v169 = InternalUtil.invokeSpread();
                    v171 = env;
                    if (NativeSupport.hasException()) {
                        v172 = NativeSupport.raw(a1);
                        // label LABEL_212:
                        v115 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_265;
                        }
                        if ((NativeSupport.raw(a1, v172, Pl.class)) == 0) {
                            // goto LABEL_266;
                        }
                        // label LABEL_214:
                        if (((int)(NativeSupport.raw(30877, v650))) != 0) {
                            // goto LABEL_215;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_229;
                        }
                        if (lookup == 0) {
                            // goto LABEL_229;
                        }
                        v285 = Object.lookup();
                        // goto LABEL_229;
                        v268 = env;
                        if (Class.class == 0) {
                            // goto LABEL_249;
                        }
                        v287 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v268 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_249;
                        }
                        NativeSupport.raw(a1, v287, 0, MethodHandles.Lookup.class);
                        v268 = env;
                        if (String.class == 0) {
                            // goto LABEL_249;
                        }
                        NativeSupport.raw(a1, v287, 1, String.class);
                        v268 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_249;
                        }
                        NativeSupport.raw(a1, v287, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_229;
                        }
                        v294 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        // goto LABEL_229;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_229;
                        }
                        v296 = env;
                        if (self.findStatic == 0) {
                            v283 = NativeSupport.raw(a1);
                            // goto LABEL_250;
                        }
                        v634 = NativeSupport.raw(a1, aBxes);
                        v285.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_229:
                            v283 = NativeSupport.exceptionOccurred();
                            // goto LABEL_250;
                        }
                        v301 = env;
                        v302 = NativeSupport.raw(a1, 3, Class.class, 0, v634, v294);
                        v301 = env;
                        NativeSupport.raw(a1, v302, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_248:
                            v314 = NativeSupport.exceptionOccurred();
                            // goto LABEL_416;
                        }
                        v307 = env;
                        if (Long.TYPE == 0) {
                            v314 = NativeSupport.raw(a1);
                            // goto LABEL_416;
                        }
                        v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v302[1] = v309;
                        v302[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_248;
                        }
                        v313 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_248;
                        }
                        v301 = env;
                        v464 = NativeSupport.raw(a1, 3, Object.class, 0, v302);
                        v464[0] = v285;
                        v464[1] = "\u00ca";
                        v464[2] = v313;
                        v650 = InternalUtil.invokeMethodHandle();
                        v650 = InternalUtil.spreadOf();
                        v470 = NewGlobalRef(v650);
                        v650 = sub_46EF4360ED20(a1, 30877, v470);
                        // label LABEL_215:
                        v268 = env;
                        v269 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v269[0] = v172;
                        if (Long.class == 0) {
                            // goto LABEL_229;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_229;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_229;
                        }
                        v275 = Long.valueOf();
                        v269[1] = v275;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        v276 = Long.valueOf();
                        v269[2] = v276;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_229;
                        }
                        v280 = InternalUtil.invokeSpread();
                        v282 = env;
                        if (NativeSupport.hasException()) {
                            v283 = NativeSupport.raw(a1);
                            // goto LABEL_250;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_229;
                        }
                        if (v280 != 0) {
                            Throw(v280);
                            // goto LABEL_229;
                        }
                        v397 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_229;
                        v283 = NativeSupport.raw(a1);
                        // label LABEL_250:
                        v115 = env;
                        if ((NativeSupport.raw(a1, v283, Pl.class)) != 0) {
                            // label LABEL_252:
                            if (((int)(NativeSupport.raw(30879, v650))) == 0) {
                                v334 = Object.lookup();
                                return false;
                                v336 = new Class[3];
                                v336[0] = MethodHandles.Lookup.class;
                                v336[1] = String.class;
                                v336[2] = MethodType.class;
                                v343 = MethodType.methodType();
                                return false;
                                v334.findStatic();
                                return false;
                                v348 = new Class[3];
                                v351 = env;
                                NativeSupport.raw(a1, v348, 0, Object.class);
                                v348[1] = Long.TYPE;
                                v348[2] = Long.TYPE;
                                v359 = MethodType.methodType();
                                v361 = new Object[3];
                                v361[0] = v334;
                                v361[1] = "\u00ca";
                                v361[2] = v359;
                                v650 = InternalUtil.invokeMethodHandle();
                                v650 = InternalUtil.spreadOf();
                                v367 = NewGlobalRef(v650);
                                v650 = sub_46EF4360ED20(a1, 30879, v367);
                            }
                            v317 = new Object[3];
                            v317[0] = v283;
                            v323 = Long.valueOf();
                            v317[1] = v323;
                            v324 = Long.valueOf();
                            v317[2] = v324;
                            v328 = InternalUtil.invokeSpread();
                            if (v328 == 0) {
                                return false;
                            }
                            // goto LABEL_313;
                        }
                        // label LABEL_266:
                        v330 = env;
                        // label LABEL_267:
                        NativeSupport.raw(a1, v283);
                        return false;
                        // label LABEL_265:
                        NativeSupport.raw(a1);
                        // goto LABEL_266;
                        // label LABEL_249:
                        v283 = NativeSupport.raw(a1);
                        // goto LABEL_250;
                        // goto LABEL_248;
                        v314 = NativeSupport.raw(a1);
                        // label LABEL_416:
                        if ((v314 instanceof v348) == 0) {
                            // goto LABEL_266;
                        }
                        // goto LABEL_252;
                        // label LABEL_312:
                        v328 = NativeSupport.exceptionOccurred();
                        // label LABEL_313:
                        v330 = env;
                        // goto LABEL_267;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v169 != 0) {
                            Throw(v169);
                        } else {
                            v395 = env;
                            if (NullPointerException.class == 0) {
                                v172 = NativeSupport.raw(a1);
                                // goto LABEL_212;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_148:
                    v172 = NativeSupport.exceptionOccurred();
                    // goto LABEL_212;
                    // goto LABEL_211;
                    // goto LABEL_210;
                    v265 = NativeSupport.raw(a1);
                    // label LABEL_405:
                    if ((v265 instanceof v348) == 0) {
                        // goto LABEL_266;
                    }
                    // goto LABEL_214;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v149 != 0) {
                        Throw(v149);
                    } else {
                        v388 = env;
                        if (NullPointerException.class == 0) {
                            v152 = NativeSupport.raw(a1);
                            // goto LABEL_128;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_127:
                v152 = NativeSupport.exceptionOccurred();
                // goto LABEL_128;
                // goto LABEL_190;
                v236 = NativeSupport.raw(a1);
                // goto LABEL_394;
                // label LABEL_562:
                NativeSupport.raw(a1);
                // goto LABEL_266;
            }
            if (Object.class == 0) {
                // goto LABEL_335;
            }
            if (lookup == 0) {
                // goto LABEL_335;
            }
            v538 = Object.lookup();
            // goto LABEL_335;
            v399 = env;
            if (Class.class == 0) {
                // goto LABEL_507;
            }
            v540 = NativeSupport.raw(a1, 3, Class.class, 0);
            v399 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_507;
            }
            NativeSupport.raw(a1, v540, 0, MethodHandles.Lookup.class);
            v399 = env;
            if (String.class == 0) {
                // goto LABEL_507;
            }
            NativeSupport.raw(a1, v540, 1, String.class);
            v399 = env;
            if (MethodType.class == 0) {
                // goto LABEL_507;
            }
            NativeSupport.raw(a1, v540, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_335;
            }
            v546 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            // goto LABEL_335;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_335;
            }
            v409 = env;
            NativeSupport.raw(a1, aBxes);
            v652 = v538.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (Boolean.class == 0) {
                // goto LABEL_335;
            }
            v417 = env;
            v653 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v399 = env;
            v554 = NativeSupport.raw(a1, 4, Class.class, 0);
            v399 = env;
            NativeSupport.raw(a1, v554, 0, Object.class);
            v554[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_335;
            }
            v417 = env;
            v561 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v554[2] = v561;
            v554[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_335;
            }
            v564 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            v399 = env;
            v566 = NativeSupport.raw(a1, 3, Object.class, 0, v554, v546);
            v566[0] = v538;
            v566[1] = "\u00d6";
            v566[2] = v564;
            if (InternalUtil.class == 0) {
                // goto LABEL_335;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_335;
            }
            v650 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_335;
            }
            v650 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            v572 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 30865, v572);
            // goto LABEL_420;
            // goto LABEL_507;
            // goto LABEL_509;
            // label LABEL_507:
            v386 = NativeSupport.raw(a1);
            // goto LABEL_336;
            // label LABEL_509:
            v386 = NativeSupport.raw(a1);
            // label LABEL_336:
            v392 = env;
            if ((NativeSupport.raw(a1, v386, Pl.class)) == 0) {
                if ((v386 instanceof Pl) == 0) {
                    // goto LABEL_266;
                }
                // goto LABEL_130;
            }
            // goto LABEL_112;
            // goto LABEL_562;
            // label LABEL_508:
            v386 = NativeSupport.raw(a1);
            // goto LABEL_336;
            // goto LABEL_64;
            // goto LABEL_91;
        }
        // label LABEL_64:
        v76 = NativeSupport.exceptionOccurred();
        // goto LABEL_92;
        v23 = env;
        v78 = NativeSupport.raw(a1, 3, Class.class, 0);
        v23 = env;
        NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
        v23 = env;
        NativeSupport.raw(a1, v78, 1, String.class);
        v23 = env;
        NativeSupport.raw(a1, v78, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_64;
        }
        v84 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        // goto LABEL_64;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_64;
        }
        v86 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v75.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (Boolean.class == 0) {
                // goto LABEL_64;
            }
            v92 = env;
            v652 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_91;
            }
            v94 = NativeSupport.raw(a1, 3, Class.class, 0);
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_91;
            }
            NativeSupport.raw(a1, v94, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_64;
            }
            v92 = env;
            v100 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v94[1] = v100;
            v94[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_64;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            v23 = env;
            v106 = NativeSupport.raw(a1, 3, Object.class, 0, v94, v84);
            v106[0] = v75;
            v106[1] = "\u00d6";
            v106[2] = v104;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 30859, v112);
            // goto LABEL_18;
            // goto LABEL_64;
            // goto LABEL_91;
            v76 = NativeSupport.raw(a1);
        } else {
            v76 = NativeSupport.raw(a1);
        }
        // label LABEL_92:
        v115 = env;
        if (Pl.class == 0) {
            // goto LABEL_265;
        }
        if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
            // goto LABEL_266;
        }
        if (((int)(NativeSupport.raw(30860, v650))) != 0) {
            // label LABEL_95:
            v117 = env;
            if (Object.class == 0) {
                v113 = NativeSupport.raw(a1);
                v115 = env;
                if (Pl.class == 0) {
                    // goto LABEL_265;
                }
                if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                    // goto LABEL_266;
                }
                // goto LABEL_112;
            }
            v118 = NativeSupport.raw(a1, 3, Object.class, 0);
            v118[0] = v113;
            v124 = Long.valueOf();
            v118[1] = v124;
            v125 = Long.valueOf();
            v118[2] = v125;
            v129 = InternalUtil.invokeSpread();
            v131 = env;
            if (NativeSupport.hasException()) {
                v132 = NativeSupport.raw(a1);
                // label LABEL_110:
                v115 = env;
                if (Pl.class == 0) {
                    // goto LABEL_265;
                }
                if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                    // goto LABEL_266;
                }
                // goto LABEL_112;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v129 != 0) {
                    Throw(v129);
                } else {
                    v369 = env;
                    if (NullPointerException.class == 0) {
                        v132 = NativeSupport.raw(a1);
                        // goto LABEL_110;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_109:
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_110;
        }
        if (Object.class == 0) {
            // goto LABEL_109;
        }
        if (lookup == 0) {
            // goto LABEL_109;
        }
        v134 = Object.lookup();
        // goto LABEL_109;
        v178 = env;
        if (Class.class == 0) {
            // goto LABEL_171;
        }
        v179 = NativeSupport.raw(a1, 3, Class.class, 0);
        v178 = env;
        // label LABEL_171:
        v132 = NativeSupport.raw(a1);
        // goto LABEL_110;
        NativeSupport.raw(a1, v179, 2, v182);
        if (methodType == 0) {
            // goto LABEL_109;
        }
        v186 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        // goto LABEL_109;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_109;
        }
        v188 = env;
        if (self.findStatic == 0) {
            v132 = NativeSupport.raw(a1);
            // goto LABEL_110;
        }
        v628 = NativeSupport.raw(a1, aBxes);
        v134.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (Pl.class == 0) {
            // goto LABEL_312;
        }
        v193 = env;
        v194 = NativeSupport.raw(a1, 3, Class.class, 0, v628, v186);
        v193 = env;
        NativeSupport.raw(a1, v194, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_170:
            v206 = NativeSupport.exceptionOccurred();
            // goto LABEL_382;
        }
        v199 = env;
        if (Long.TYPE == 0) {
            v206 = NativeSupport.raw(a1);
            // goto LABEL_382;
        }
        v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v194[1] = v201;
        v194[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_170;
        }
        v205 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v193 = env;
        v433 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
        v433[0] = v134;
        v433[1] = "\u00ca";
        v433[2] = v205;
        v650 = InternalUtil.invokeMethodHandle();
        v650 = InternalUtil.spreadOf();
        v439 = NewGlobalRef(v650);
        v650 = sub_46EF4360ED20(a1, 30860, v439);
        // goto LABEL_95;
        // goto LABEL_170;
        v206 = NativeSupport.raw(a1);
        // label LABEL_382:
        if ((v206 instanceof Pl) == 0) {
            // goto LABEL_266;
        }
        // goto LABEL_112;
        // label LABEL_91:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_92;
    }

    // native EA: 0x46ef3bea3b20  ((La/yV;III)Z)
    // lift confidence: low
    private static boolean F(yV arg0, int arg1, int arg2, int arg3) {
        // assembly fallback; JNI calls observed: ExceptionCheck x173, ExceptionClear x21, ExceptionOccurred x53, GetStaticLongField x1, GetStaticObjectField x49, IsInstanceOf x18, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x214, Throw x5, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3beadb80  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3beadb90  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5403;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (m7.c == 0) {
            // goto LABEL_206;
        }
        v158 = m7.c.get(v9);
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
        if (m7.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= m7.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(m7.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(m7.b, v40, 2);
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
        if (m7.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = m7.d.get(v158);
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
            if (((int)(NativeSupport.raw(30884, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 30884, v119);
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
            if (((int)(NativeSupport.raw(30886, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 30886, v125);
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
                        if (((int)(NativeSupport.raw(30887, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x37006D002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 30887, v155);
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
            if (m7.class == 0) {
                // goto LABEL_185;
            }
            if (m7.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (m7.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, m7.class, m7.d);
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
        if (m7.c == 0) {
            // goto LABEL_206;
        }
        v158 = m7.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3beb0000  ((IJIIJ)I)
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

    // native EA: 0x46ef3beb0100  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = m7.a(v73);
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

    // native EA: 0x46ef3beb0d00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (m7.class == 0) {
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
        if (((int)(NativeSupport.raw(30888, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 30888, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(30889, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 30889, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(30890, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 30890, v86);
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

    // native EA: 0x46ef3beb1f70  ((JJ)I)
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
        if (m7.class == 0) {
            // goto LABEL_138;
        }
        if (m7.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (m7.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= m7.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (m7.f[0] != 0) {
            // goto LABEL_7;
        }
        if (m7.class == 0) {
            // goto LABEL_138;
        }
        if (m7.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (m7.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= m7.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((m7.e[0] != 0) && ((m7.e[0] instanceof String) != 0)) {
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
                    v62 = ((-15) + ((v5 >> 35) & 0x7F)) + ((((-15) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = m7.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (m7.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = m7.e[0].toCharArray();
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
                        if (m7.class == 0) {
                            break;
                        }
                        if (m7.f == 0) {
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
                        if (m7.f == 0) {
                            // goto LABEL_135;
                        }
                        m7.f[(int)v6] = v50;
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

    // native EA: 0x46ef3beb2e30  (()V)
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
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            Object[] v175 = new Object[4];
            Object[] v177 = new Object[4];
            Object[] v179 = new Object[5];
            Object[] v182 = new Object[5];
            Object[] v184 = new Object[8];
            Object[] v187 = new Object[8];
            Object[] v190 = new Object[4];
            Object[] v191 = new Object[6];
            Object[] v192 = new Object[6];
            Object[] v193 = new Object[6];
            Object[] v194 = new Object[6];
            Object[] v195 = new Object[6];
            Object[] v196 = new Object[6];
            Object[] v197 = new Object[6];
            Object[] v198 = new Object[6];
            Object[] v199 = new Object[13];

        if (((int)(NativeSupport.raw(30891, v140))) != 0) {
            if (m7.e == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x9007E007B0010);
            v140 = v35.intern();
            v37 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 30891, v37);
            if (m7.e == 0) {
                // goto LABEL_70;
            }
        }
        m7.e[0] = v140;
        m7.e[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(30892, v139))) != 0) {
            if (m7.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v139 = v39.intern();
            v41 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 30892, v41);
            if (m7.f == 0) {
                // goto LABEL_70;
            }
        }
        m7.f[1] = v139;
        if (((int)(NativeSupport.raw(30893, v138))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x200580054003A);
            v138 = v42.intern();
            v44 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 30893, v44);
        }
        m7.e[2] = v138;
        if (((int)(NativeSupport.raw(30894, v137))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x3F0072007B007C);
            v137 = v45.intern();
            v47 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 30894, v47);
        }
        m7.e[3] = v137;
        m7.e[4] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(30895, v136))) != 0) {
            if (m7.f != 0) {
                // goto LABEL_33;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v136 = v48.intern();
            v50 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 30895, v50);
            if (m7.f != 0) {
                // label LABEL_33:
                m7.f[4] = v136;
                if (((int)(NativeSupport.raw(30896, v135))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x78003E0024006C);
                    v135 = v51.intern();
                    v53 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 30896, v53);
                }
                m7.e[5] = v135;
                if (((int)(NativeSupport.raw(30897, v134))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x34002B0030002E);
                    v134 = v54.intern();
                    v56 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 30897, v56);
                }
                m7.e[6] = v134;
                if (((int)(NativeSupport.raw(30898, v133))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x6900360028000F);
                    v133 = v57.intern();
                    v59 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 30898, v59);
                }
                m7.e[7] = v133;
                if (((int)(NativeSupport.raw(30899, v132))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x1D004000120067);
                    v132 = v60.intern();
                    v62 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 30899, v62);
                }
                m7.e[8] = v132;
                if (((int)(NativeSupport.raw(30900, v131))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&2228277);
                    v131 = v63.intern();
                    v65 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 30900, v65);
                }
                m7.e[9] = v131;
                if (((int)(NativeSupport.raw(30901, v130))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v130 = v66.intern();
                    v68 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 30901, v68);
                }
                m7.e[10] = v130;
                if (((int)(NativeSupport.raw(30902, v129))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v129 = v69.intern();
                    v71 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 30902, v71);
                }
                m7.e[11] = v129;
                if (((int)(NativeSupport.raw(30903, v128))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v128 = v72.intern();
                    v74 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 30903, v74);
                }
                m7.e[12] = v128;
                if (((int)(NativeSupport.raw(30904, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v127 = v75.intern();
                    v77 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 30904, v77);
                }
                m7.e[13] = v127;
                if (((int)(NativeSupport.raw(30905, v126))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v126 = v78.intern();
                    v80 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 30905, v80);
                }
                m7.e[14] = v126;
                if (((int)(NativeSupport.raw(30906, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v125 = v81.intern();
                    v83 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 30906, v83);
                }
                m7.e[15] = v125;
                if (((int)(NativeSupport.raw(30907, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v124 = v85.intern();
                    v87 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 30907, v87);
                }
                m7.e[16] = v124;
                if (((int)(NativeSupport.raw(30908, v123))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v123 = v89.intern();
                    v91 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 30908, v91);
                }
                m7.e[17] = v123;
                if (((int)(NativeSupport.raw(30909, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v122 = v93.intern();
                    v95 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 30909, v95);
                }
                m7.e[18] = v122;
                if (((int)(NativeSupport.raw(30910, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v121 = v97.intern();
                    v99 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 30910, v99);
                }
                m7.e[19] = v121;
                if (((int)(NativeSupport.raw(30911, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v120 = v101.intern();
                    v103 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 30911, v103);
                }
                m7.e[20] = v120;
                if (((int)(NativeSupport.raw(30912, v119))) != 0) {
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
                    v105 = NativeSupport.newString(stack);
                    v119 = v105.intern();
                    v107 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 30912, v107);
                }
                m7.e[21] = v119;
                if (((int)(NativeSupport.raw(30913, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v118 = v109.intern();
                    v111 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 30913, v111);
                }
                m7.e[22] = v118;
                if (((int)(NativeSupport.raw(30914, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v117 = v113.intern();
                    v115 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 30914, v115);
                }
                m7.e[23] = v117;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3beb5ef0  ((JJ)Ljava/lang/Class;)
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

        v53 = m7.a(arg0);
        v54 = v53;
        if (m7.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= m7.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((m7.e[0] == 0) || (v15 = m7.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((m7.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (m7.class == 0) {
            // goto LABEL_41;
        }
        if (m7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (m7.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, m7.class, m7.f);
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
        if (m7.class == 0) {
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
        if (m7.class == 0) {
            // goto LABEL_41;
        }
        if (m7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, m7.class, m7.e);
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

    // native EA: 0x46ef3beb5690  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3beb5b10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (m7.class == 0) {
            // goto LABEL_4;
        }
        if (m7.a == 0) {
            // goto LABEL_4;
        }
        v30 = m7.a(arg0);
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
                if (m7.class == 0) {
                    // goto LABEL_4;
                }
                if (m7.b == 0) {
                    // goto LABEL_4;
                }
                v30 = m7.b(v30);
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

    // native EA: 0x46ef3beb66d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (m7.class == 0) {
            // goto LABEL_4;
        }
        if (m7.a == 0) {
            // goto LABEL_4;
        }
        v150 = m7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m7.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (m7.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= m7.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (m7.e[0] != 0) {
            v16 = m7.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (m7.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (m7.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < m7.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (m7.f[0] != 0) {
                        v150 = m7.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (m7.f[0] != 0) {
                            v150 = m7.f[0].substring(v151);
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
                            if (m7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (m7.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = m7.b(v150);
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
                            if (m7.f[0] != 0) {
                                v150 = m7.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (m7.f[0] != 0) {
                                    v150 = m7.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (m7.f[0] != 0) {
                                        v150 = m7.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = m7.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (m7.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = m7.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (m7.e == 0) {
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
                                                if (m7.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                m7.e[(int)v151] = v124;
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
                                                        if (m7.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (m7.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = m7.b(v150);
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
                                            if (m7.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = m7.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(30928, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 30928, v94);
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
                                                if (((int)(NativeSupport.raw(30929, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 30929, v148);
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
                                            if (m7.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = m7.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = m7.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (m7.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (m7.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = m7.b(&0x2B85B228EDBD9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = m7.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (m7.class == 0) {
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
        v108 = m7.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (m7.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = m7.e[0].getKey();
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

    // native EA: 0x46ef3beb86b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3beb8e30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (m7.class == 0) {
            // goto LABEL_4;
        }
        if (m7.a == 0) {
            // goto LABEL_4;
        }
        v37 = m7.a(arg0);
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
                if (m7.class == 0) {
                    // goto LABEL_4;
                }
                if (m7.b == 0) {
                    // goto LABEL_4;
                }
                v37 = m7.b(v37);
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

    // native EA: 0x46ef3beb9290  ((JJ)Ljava/lang/reflect/Method;)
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

        if (m7.class == 0) {
            // goto LABEL_4;
        }
        if (m7.a == 0) {
            // goto LABEL_4;
        }
        v315 = m7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m7.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (m7.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= m7.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((m7.e[0] == 0) || (v16 = m7.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = m7.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (m7.e[0] != 0) {
                v315 = m7.e[0].getKey();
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
        if (m7.class == 0) {
            // goto LABEL_4;
        }
        if (m7.b == 0) {
            // goto LABEL_4;
        }
        v315 = m7.b(v315);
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
                if (m7.class == 0) {
                    // goto LABEL_4;
                }
                if (m7.b == 0) {
                    // goto LABEL_4;
                }
                v315 = m7.b(v315);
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
        if (m7.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (m7.a == 0) {
                // goto LABEL_4;
            }
            v315 = m7.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(30931, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 30931, v105);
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
                v315 = m7.b(&0x2B85B228EDBD9);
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
                            if (m7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (m7.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = m7.b(v315);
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
                        if (m7.e == 0) {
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
                        if (m7.e == 0) {
                            // goto LABEL_289;
                        }
                        m7.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(30934, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 30934, v172);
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
                        if (((int)(NativeSupport.raw(30935, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 30935, v197);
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
                        if (m7.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = m7.e[0].getName();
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
                        if (m7.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = m7.e[0].getName();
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
                                if (((int)(NativeSupport.raw(30937, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 30937, v223);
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
                        if (m7.class == 0) {
                            // goto LABEL_4;
                        }
                        if (m7.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = m7.b(&0x2B85B228EDBD9);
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
            if (m7.class == 0) {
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

    // native EA: 0x46ef3bebc7b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 186)) > 0x37) || (, !(_bittest64(&0x82000000000001, (int)(v139 + 70))))) {
            if (((int)v139) != 88) {
                if (m7.class == 0) {
                    // goto LABEL_19;
                }
                if (m7.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (m7.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, m7.class, m7.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (m7.e == 0) {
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
                v139 = NativeSupport.raw(a1, m7.class, m7.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (m7.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, m7.class, m7.a, arg4);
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
                                    if (v139 == 202) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 214) {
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
        if (m7.class == 0) {
            // goto LABEL_19;
        }
        if (m7.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, m7.class, m7.c, arg4);
        v20 = env;
        if (m7.e == 0) {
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
        v139 = NativeSupport.raw(a1, m7.class, m7.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (m7.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, m7.class, m7.a, arg4);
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
                            case 241:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 235:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 186:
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
        if (((int)(NativeSupport.raw(30938, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 30938, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(30939, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 30939, v111);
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
        if (((int)(NativeSupport.raw(30940, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 30940, v114);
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

    // native EA: 0x46ef3bebe5d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = m7.a(arg0);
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

    // native EA: 0x46ef3bebec50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (m7.class == 0) {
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
        if (m7.class == 0) {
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
        if (((int)(NativeSupport.raw(30942, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 30942, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(30944, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 30944, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(30945, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 30945, v79);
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
            super.<init>(v86, m7.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bebfe00  (()V)
    // lift confidence: low
    private static void _18780616e6a712b2d30169e2a71a6ca2() {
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
            int v78;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v110;
            int v112;
            long v114;
            int v115;
            long v117;
            int v118;
            long v120;
            int v121;
            long v123;
            int v124;
            int v126;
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
            long v145;
            int v146;
            int v154;
            int v156;
            long v165;
            long v172;
            long v173;
            long v174;
            long v175;
            long v192;
            long v193;
            long v194;
            long v195;
            int v217;
            Object[] v218 = new Object[2];
            Object[] v220 = new Object[4];
            Object[] v222 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v172 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v172 == 0) {
            // goto LABEL_186;
        }
        v172 = v172.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Rg == 0) {
            // goto LABEL_4;
        }
        v172 = odd.Rg(v172);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m7.class == 0) {
            // goto LABEL_4;
        }
        if (m7.a == 0) {
            // goto LABEL_4;
        }
        m7.a = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 24;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v172 = new Object[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (m7.e == 0) {
            // goto LABEL_4;
        }
        m7.e = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 24;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v172 = new String[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (m7.f == 0) {
            // goto LABEL_4;
        }
        m7.f = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m7.a == 0) {
            // goto LABEL_4;
        }
        m7.a();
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
        v174.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_186;
        }
        super.<init>(v174);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m7.class == 0) {
            // goto LABEL_4;
        }
        if (m7.d == 0) {
            // goto LABEL_4;
        }
        m7.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m7.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = m7.a ^ 0x56B869D271A4;
        if (((int)(NativeSupport.raw(30948, v195))) != 0) {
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
            v195 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v195);
            v31 = sub_46EF4360ED20(env, 30948, v51);
        }
        v172 = Cipher.getInstance(v31);
        v173 = (int)(((int)(v172 >>> 32)) >>> 32);
        v173 = 2;
        if (((int)(NativeSupport.raw(30951, v194))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v194 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v194);
            v36 = sub_46EF4360ED20(env, 30951, v54);
        }
        v174.m256i_i64[0] = v36;
        v174.m256i_i64[0] = SecretKeyFactory.getInstance(v174);
        v174.m256i_i32[2] = 8;
        v40 = new byte[8];
        v174.m256i_i64[1] = v40;
        if (v40 != 0) {
            v174.m256i_i64[2] = v40;
            v174.m256i_i32[6] = 0;
            v42 = HIBYTE(m7.a);
            v175 = (int)(((int)(v42 >>> 32)) >>> 32);
            v175 = (byte)v42;
            if ((v174.m256i_i32[6] >= v40.length) || (v174.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_187;
            }
            NativeSupport.setByteArrayRegion(v40, v174.m256i_u32[6], 1, v175);
            while (1) {
                v174.m256i_i64[2] = v174.m256i_i64[1];
                v174.m256i_i32[6] = 1;
                v175 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v174.m256i_i64[1] == 0) {
                    break;
                }
                v59 = v174.m256i_i64[1].length;
                if ((v174.m256i_i32[6] >= v59) || (v174.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                if (0 >= 0xFF) {
                    v217 = *v174.m256i_i8;
                    *v174.m256i_i8 = v217;
                } else {
                    v56 = 0 + 1;
                }
                v174.m256i_i32[4] = ++v46;
                v174.m256i_i32[6] = 8;
                if (8 == 64) {
                    v174.m256i_i64[2] = new DESKeySpec();
                    if (v174.m256i_i64[2] != 0) {
                        *(v174.m256i_u64[2]) = *(v174.m256i_u64[1]);
                        v174.m256i_i64[1] = v174.m256i_i64[3];
                        v174.m256i_i64[2] = v174.m256i_i64[3];
                        v174.m256i_i64[3] = v174.m256i_i64[2];
                        if (v174.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v174.m256i_u64[3]);
                        if (v174.m256i_i64[0] == 0) {
                            break;
                        }
                        v174.m256i_i64[0] = v174.m256i_i64[0].generateSecret(v174.m256i_u64[1]);
                        v66 = new IvParameterSpec();
                        v174.m256i_i64[1] = v66;
                        if (v66 != 0) {
                            v174.m256i_i64[2] = v66;
                            v174.m256i_i32[6] = 8;
                            v174.m256i_i64[3] = new byte[8];
                            if (v174.m256i_i64[3] != 0) {
                                if (v174.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v174.m256i_u64[3]);
                                if (v172 == 0) {
                                    break;
                                }
                                v172.init(v173);
                                v172 = 2;
                                v71 = new long[2];
                                if (v71 != 0) {
                                    v172 = 0;
                                    if (((int)(NativeSupport.raw(30954, v193))) != 0) {
                                    } else {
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
                                        v193 = v74.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v76 = NewGlobalRef(v193);
                                        v73 = sub_46EF4360ED20(env, 30954, v76);
                                    }
                                    v172 = sub_46EF4360F510(env, v73);
                                    v173 = 0;
                                    v174.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v73 == 0) {
                                            // goto LABEL_186;
                                        }
                                        v172 = v73.substring(v173);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(30956, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v192 = v84.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v86 = NewGlobalRef(v192);
                                            v83 = sub_46EF4360ED20(env, 30956, v86);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v172 == 0) {
                                            // goto LABEL_186;
                                        }
                                        v172 = v172.getBytes(v83);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v173 = 0;
                                        v174.m256i_i64[0] = v172;
                                        v174.m256i_i32[2] = 0;
                                        if (v172 == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (v174.m256i_i32[2] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[0] = *(v90 + v174.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v172, v90, 2);
                                        v174.m256i_i64[0] = ((long)v174.m256i_u32[0]) << 56;
                                        v174.m256i_i64[1] = v172;
                                        v174.m256i_i32[4] = 1;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v92 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v92, 2);
                                        v174.m256i_i64[2] = 2;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 48;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v94 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v94, 2);
                                        v174.m256i_i64[2] = 3;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 40;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v96 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v96, 2);
                                        v174.m256i_i64[2] = 4;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 32;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v98 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v98, 2);
                                        v174.m256i_i64[2] = 5;
                                        v174.m256i_i64[0] = (int)(v174.m256i_i32[2] << 24);
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v100 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v100, 2);
                                        v174.m256i_i64[2] = 6;
                                        v174.m256i_i64[0] = v174.m256i_u8[8] << 16;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v102 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v102, 2);
                                        v174.m256i_i64[2] = 7;
                                        v174.m256i_i64[0] = (int)(v174.m256i_i16[4] << 8);
                                        v174.m256i_i64[1] = v172;
                                        if ((v174.m256i_i32[4] >= v172.length) || (v174.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v104 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v104 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v104, 2);
                                        v174.m256i_i64[0] = v174.m256i_u8[8];
                                        v174.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v174.m256i_u64[1]) = *v174.m256i_i8;
                                        v174.m256i_i64[0] = v174.m256i_i64[2];
                                        v174.m256i_i32[2] = 8;
                                        v106 = new byte[8];
                                        v174.m256i_i64[1] = v106;
                                        if (v106 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v174.m256i_i64[2] = v106;
                                        v174.m256i_i32[6] = 0;
                                        v175 = (int)(SHIBYTE(v174.m256i_u64[1]));
                                        if (v174.m256i_i32[6] >= v106.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v106, v174.m256i_u32[6], 1, v175, String.class);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 1;
                                        v175 = (int)(SBYTE6(v174.m256i_u64[1]));
                                        v110 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 2;
                                        v175 = (int)(SBYTE5(v174.m256i_u64[1]));
                                        v112 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v112) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 3;
                                        v114 = (int)(v174.m256i_u64[1] >>> 32);
                                        v114 = SBYTE4(v174.m256i_u64[1]);
                                        v115 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v115) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v114);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 4;
                                        v117 = v174.m256i_u64[1] >> 24;
                                        v117 = SBYTE3(v174.m256i_u64[1]);
                                        v118 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v118) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v117);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 5;
                                        v120 = v174.m256i_u64[1] >> 16;
                                        v120 = SBYTE2(v174.m256i_u64[1]);
                                        v121 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v121) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v120);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 6;
                                        v123 = v174.m256i_u64[1] >> 8;
                                        v123 = SBYTE1(v174.m256i_u64[1]);
                                        v124 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v124) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v123);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 7;
                                        v175 = (int)(((int)(v174.m256i_u64[1] >>> 32)) >>> 32);
                                        v175 = (byte)v174.m256i_u64[1];
                                        v126 = v174.m256i_i64[1].length;
                                        if ((v174.m256i_i32[6] >= v126) || (v174.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[1] = v172;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v174.m256i_i64[1] == 0) {
                                            // goto LABEL_186;
                                        }
                                        v174.m256i_i64[1] = v174.m256i_i64[1].doFinal(v174.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v174.m256i_i32[4] = 0;
                                        if (v174.m256i_i64[1] == 0) {
                                            // goto LABEL_186;
                                        }
                                        v130 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[4] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[2] = *(v131 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v131, 2);
                                        v174.m256i_i64[1] = ((long)v174.m256i_u32[2]) << 56;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 1;
                                        v132 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v133 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v133, 2);
                                        v174.m256i_i64[3] = 2;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 48;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v134 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v135 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v135, 2);
                                        v174.m256i_i64[3] = 3;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 40;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v136 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v137 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v137, 2);
                                        v174.m256i_i64[3] = 4;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 32;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v138 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v139 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v139, 2);
                                        v174.m256i_i64[3] = 5;
                                        v174.m256i_i64[1] = (int)(v174.m256i_i32[4] << 24);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v140 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v141 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v141, 2);
                                        v174.m256i_i64[3] = 6;
                                        v174.m256i_i64[1] = v174.m256i_u8[16] << 16;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v142 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v142) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v143 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v143, 2);
                                        v174.m256i_i64[3] = 7;
                                        v174.m256i_i64[1] = (int)(v174.m256i_i16[8] << 8);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v144 = v174.m256i_i64[1].length;
                                        if ((v174.m256i_i32[6] >= v144) || (v174.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v145 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v145, 2);
                                        v174.m256i_i64[3] = 255;
                                        v174.m256i_i64[1] = v174.m256i_u8[16];
                                        *(v174.m256i_u64[1]) = *v174.m256i_i8;
                                        v174.m256i_i64[0] = v174.m256i_i64[2];
                                        v146 = v56 + 1;
                                        if ((v56 + 1) < 0x100) {
        }
                                        if (v71 == 0) {
                                            // goto LABEL_186;
                                        }
                                        if ((((int)v173) >= v71.length) || (((int)v173) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v71, (int)v173, 1, v174.m256i_i64[0], Cipher.class);
                                        v172 = 8;
                                        v173 = v172;
                                        if (8 >= v172) {
                                            m7.b = v71;
                                            v165 = new ConcurrentHashMap();
                                            if (v165 != 0) {
                                                if (v165 == 0) {
                                                    // goto LABEL_186;
                                                }
                                                super.<init>();
                                                m7.c = v165;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v154 = 0 + 1;
                                        }
                                        v173 = 8;
                                        v156 = 8 + 8;
                                        v174.m256i_i32[0] = 8 + 8;
                                        v78 = 0 + 1;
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
            // label LABEL_186:
            // label LABEL_187:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
