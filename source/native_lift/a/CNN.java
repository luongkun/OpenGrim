package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNN
public class CNN {

    private String F; // Ljava/lang/String;
    private String Z; // Ljava/lang/String;
    private String J; // Ljava/lang/String;
    private String U; // Ljava/lang/String;
    private String d; // Ljava/lang/String;
    private boolean i; // Z
    private String s; // Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    // native EA: 0x46ef378e1ec0  (()Z)
    // lift confidence: low
    public boolean M() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            long v23;
            long v25;
            long v26;
            byte v28;
            long v30;
            long v31;
            long v33;
            long v34;
            byte v36;
            long v38;
            long v39;
            long v41;
            long v42;
            long v45;
            long v47;
            long v54;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v85;
            long v87;
            long v107;
            long v145;
            long v158;
            long v201;
            long v207;
            long v208;
            long v213;
            long v215;
            long v222;
            long v227;
            long v230;
            long v238;
            long v240;
            long v246;
            long v248;
            long v252;
            long v253;
            long v259;
            long v260;
            long v264;
            long v266;
            long v267;
            long v269;
            long v270;
            byte v274;
            long v276;
            long v279;
            long v283;
            long v285;
            long v290;
            long v291;
            long v296;
            long v298;
            long v302;
            long v303;
            long v306;
            long v312;
            long v313;
            long v318;
            long v320;
            long v327;
            long v332;
            long v335;
            long v343;
            long v345;
            long v351;
            long v353;
            long v354;
            long v360;
            long v361;
            long v367;
            long v368;
            long v372;
            long v374;
            long v375;
            long v376;
            byte v380;
            long v382;
            long v386;
            long v389;
            long v393;
            long v395;
            long v400;
            long v401;
            long v406;
            long v408;
            long v412;
            long v413;
            long v415;
            long v417;
            long v423;
            long v424;
            long v428;
            long v429;
            long v433;
            long v435;
            long v442;
            long v447;
            long v450;
            long v458;
            long v460;
            long v466;
            long v468;
            long v470;
            long v484;
            long v485;
            long v491;
            long v492;
            long v496;
            long v498;
            long v499;
            long v500;
            long v505;
            long v507;
            long v510;
            long v514;
            long v516;
            long v521;
            long v522;
            long v527;
            long v529;
            long v533;
            long v534;
            long v537;
            long v543;
            long v544;
            long v549;
            long v551;
            long v558;
            long v563;
            long v566;
            long v574;
            long v576;
            long v582;
            long v584;
            long v590;
            long v593;
            long v597;
            long v598;
            long v604;
            long v605;
            long v609;
            long v611;
            long v612;
            long v613;
            long v618;
            long v620;
            long v622;
            long v629;
            long v631;
            long v636;
            long v637;
            long v638;
            long v642;
            long v644;
            long v647;
            long v649;
            long v650;
            long v656;
            long v659;
            long v665;
            long v666;
            long v671;
            long v673;
            long v680;
            long v685;
            long v694;
            long v696;
            long v702;
            long v704;
            long v706;
            long v712;
            long v715;
            long v721;
            long v723;
            long v726;
            long v728;
            long v735;
            long v739;
            long v743;
            long v747;
            long v752;
            long v753;
            long v754;

        if (((int)(NativeSupport.raw(88122, v753))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "Y";
            v73[2] = v71;
            v753 = InternalUtil.invokeMethodHandle();
            v753 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v753);
            v753 = sub_46EF4360ED20(a1, 88122, v79);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 == 0) {
            // goto LABEL_51;
        }
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_93;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.F);
        if (v23 == 0) {
            return false;
        }
        if (self == 0) {
            v25 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
        }
        if (CNN.class == 0) {
            // label LABEL_236:
            v248 = NativeSupport.exceptionOccurred();
            // goto LABEL_238;
        }
        v25 = env;
        v26 = NativeSupport.raw(a1, self, self.F);
        if (NativeSupport.hasException()) {
            // goto LABEL_184;
        }
        if (String.class == 0) {
            // goto LABEL_236;
        }
        if (self.isBlank == 0) {
            // goto LABEL_236;
        }
        if (v26 != 0) {
            v28 = v26.isBlank();
            if (v28 != 0) {
                return false;
            }
            // label LABEL_33:
            v30 = env;
            if (self.Z == 0) {
                v354 = NativeSupport.raw(a1);
                // label LABEL_333:
                v83 = env;
                if (Pl.class == 0) {
                    // goto LABEL_565;
                }
                if ((NativeSupport.raw(a1, v354, Pl.class)) == 0) {
                    v376 = env;
                    // label LABEL_348:
                    v380 = NativeSupport.raw(a1, v354, Pl.class);
                    // label LABEL_387:
                    if (v380 == 0) {
                        // goto LABEL_566;
                    }
                    // goto LABEL_388;
                }
                // label LABEL_335:
                if (((int)(NativeSupport.raw(88132, v753))) != 0) {
                    // goto LABEL_336;
                }
                if (Object.class == 0) {
                    // goto LABEL_352;
                }
                if (lookup == 0) {
                    // goto LABEL_352;
                }
                v382 = Object.lookup();
                // goto LABEL_352;
                v360 = env;
                if (Class.class == 0) {
                    // goto LABEL_384;
                }
                v386 = NativeSupport.raw(a1, 3, Class.class, 0);
                v360 = env;
                // label LABEL_384:
                v375 = NativeSupport.raw(a1);
                // goto LABEL_385;
                NativeSupport.raw(a1, v386, 2, v389);
                if (methodType == 0) {
                    // goto LABEL_352;
                }
                v393 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_352;
                }
                // goto LABEL_352;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_352;
                }
                v395 = env;
                if (self.findStatic == 0) {
                    v375 = NativeSupport.raw(a1);
                    // goto LABEL_385;
                }
                v739 = NativeSupport.raw(a1, "c");
                v382.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_352;
                }
                if (Pl.class == 0) {
                    // goto LABEL_607;
                }
                v400 = env;
                v401 = NativeSupport.raw(a1, 3, Class.class, 0, v739, v393);
                v400 = env;
                NativeSupport.raw(a1, v401, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_383;
                }
                v406 = env;
                if (Long.TYPE == 0) {
                    v413 = NativeSupport.raw(a1);
                    // goto LABEL_665;
                }
                v408 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v401[1] = v408;
                v401[2] = Long.TYPE;
                // label LABEL_383:
                // label LABEL_665:
                v376 = env;
                // goto LABEL_348;
                v400 = env;
                v706 = NativeSupport.raw(a1, 3, Object.class, 0, v401);
                v706[0] = v382;
                v706[1] = "Y";
                v706[2] = v412;
                v753 = InternalUtil.invokeMethodHandle();
                v753 = InternalUtil.spreadOf();
                v712 = NewGlobalRef(v753);
                v753 = sub_46EF4360ED20(a1, 88132, v712);
                // label LABEL_336:
                v360 = env;
                v361 = NativeSupport.raw(a1, 3, Object.class, 0);
                v361[0] = v413;
                v367 = Long.valueOf();
                v361[1] = v367;
                v368 = Long.valueOf();
                v361[2] = v368;
                v372 = InternalUtil.invokeSpread();
                v374 = env;
                if (NativeSupport.hasException()) {
                    v375 = NativeSupport.raw(a1);
                    // label LABEL_385:
                    v415 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_624;
                    }
                    v380 = NativeSupport.raw(a1, v375, Pl.class);
                    // goto LABEL_387;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v372 != 0) {
                        Throw(v372);
                    } else {
                        v618 = env;
                        if (NullPointerException.class == 0) {
                            v375 = NativeSupport.raw(a1);
                            // goto LABEL_385;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_352:
                v375 = NativeSupport.exceptionOccurred();
                // goto LABEL_385;
                // goto LABEL_384;
                // goto LABEL_383;
                v413 = NativeSupport.raw(a1);
                // goto LABEL_665;
            }
            v31 = NativeSupport.raw(a1, self, self.Z);
            if (v31 == 0) {
                return false;
            }
            // goto LABEL_38;
            v33 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_446;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_38:
            v33 = env;
            v34 = NativeSupport.raw(a1, self, self.Z);
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (String.class == 0) {
                // goto LABEL_430;
            }
            if (self.isBlank == 0) {
                // goto LABEL_430;
            }
            if (v34 != 0) {
                v36 = v34.isBlank();
                if (v36 != 0) {
                    return false;
                }
                // goto LABEL_47;
                v38 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_550;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_47:
                v38 = env;
                v39 = NativeSupport.raw(a1, self, self.J);
                if (v39 == 0) {
                    return false;
                }
                // label LABEL_51:
                // goto LABEL_52;
                v41 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_52:
                v41 = env;
                v42 = NativeSupport.raw(a1, self, self.J);
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (String.class == 0) {
                    // goto LABEL_111;
                }
                if (self.isBlank == 0) {
                    // goto LABEL_111;
                }
                if (v42 != 0) {
                    v42.isBlank();
                    return false;
                    // goto LABEL_111;
                }
                v41 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_111;
                // label LABEL_190:
                v107 = NativeSupport.raw(a1);
                // label LABEL_191:
                v145 = env;
                if ((NativeSupport.raw(a1, v107, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(88149, v753))) == 0) {
                        v213 = Object.lookup();
                        return false;
                        v215 = new Class[3];
                        v215[0] = MethodHandles.Lookup.class;
                        v215[1] = String.class;
                        v215[2] = MethodType.class;
                        v222 = MethodType.methodType();
                        return false;
                        v213.findStatic();
                        return false;
                        v227 = new Class[3];
                        v230 = env;
                        NativeSupport.raw(a1, v227, 0, Object.class);
                        v227[1] = Long.TYPE;
                        v227[2] = Long.TYPE;
                        v238 = MethodType.methodType();
                        v240 = new Object[3];
                        v240[0] = v213;
                        v240[1] = "Y";
                        v240[2] = v238;
                        v753 = InternalUtil.invokeMethodHandle();
                        v753 = InternalUtil.spreadOf();
                        v246 = NewGlobalRef(v753);
                        v753 = sub_46EF4360ED20(a1, 88149, v246);
                    }
                    v201 = new Object[3];
                    v201[0] = v107;
                    v207 = Long.valueOf();
                    v201[1] = v207;
                    v208 = Long.valueOf();
                    v201[2] = v208;
                    v158 = InternalUtil.invokeSpread();
                    if (v158 != 0) {
                        // label LABEL_204:
                        Throw(v158);
                        return false;
                    }
                    // label LABEL_502:
                    return false;
                }
                // label LABEL_358:
                Throw(v107);
                return false;
                // label LABEL_292:
                NativeSupport.raw(a1);
                // goto LABEL_358;
                // label LABEL_111:
                v107 = NativeSupport.exceptionOccurred();
                // goto LABEL_191;
                // goto LABEL_548;
                // label LABEL_550:
                v593 = NativeSupport.raw(a1);
                // label LABEL_551:
                v83 = env;
                if ((NativeSupport.raw(a1, v593, Pl.class)) == 0) {
                    v613 = env;
                    // goto LABEL_569;
                }
                if (((int)(NativeSupport.raw(88141, v753))) != 0) {
                    // goto LABEL_554;
                }
                if (Object.class == 0) {
                    // goto LABEL_576;
                }
                if (lookup == 0) {
                    // goto LABEL_576;
                }
                v620 = Object.lookup();
                // goto LABEL_576;
                v597 = env;
                if (Class.class == 0) {
                    // goto LABEL_608;
                }
                v622 = NativeSupport.raw(a1, 3, Class.class, 0);
                v597 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_608;
                }
                NativeSupport.raw(a1, v622, 0, MethodHandles.Lookup.class);
                v597 = env;
                if (String.class == 0) {
                    // goto LABEL_608;
                }
                NativeSupport.raw(a1, v622, 1, String.class);
                v597 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_608;
                }
                NativeSupport.raw(a1, v622, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_576;
                }
                v629 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_576;
                }
                // goto LABEL_576;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_576;
                }
                v631 = env;
                if (self.findStatic == 0) {
                    v612 = NativeSupport.raw(a1);
                    // goto LABEL_609;
                }
                v747 = NativeSupport.raw(a1, "c");
                v754 = v620.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_576:
                    v612 = NativeSupport.exceptionOccurred();
                    // goto LABEL_609;
                }
                v636 = env;
                NativeSupport.raw(a1, v637, 0, v638);
                if (Long.class != 0) {
                    v642 = env;
                    v644 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v637[1] = v644;
                    v637[2] = Long.TYPE;
                    v647 = MethodType.methodType();
                    v649 = env;
                    if (Object.class == 0) {
                        v656 = NativeSupport.raw(a1);
                        // goto LABEL_685;
                    }
                    v650 = NativeSupport.raw(a1, 3, Object.class, 0, v637);
                    v650[0] = v620;
                    v650[1] = "Y";
                    v650[2] = v647;
                    v753 = InternalUtil.invokeMethodHandle();
                    v753 = InternalUtil.spreadOf();
                    v726 = NewGlobalRef(v753);
                    v753 = sub_46EF4360ED20(a1, 88141, v726);
                    // label LABEL_554:
                    v597 = env;
                    v598 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v598[0] = v593;
                    if (Long.class == 0) {
                        // goto LABEL_576;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_576;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_576;
                    }
                    v604 = Long.valueOf();
                    v598[1] = v604;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_576;
                    }
                    v605 = Long.valueOf();
                    v598[2] = v605;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_576;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_576;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_576;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_576;
                    }
                    v609 = InternalUtil.invokeSpread();
                    v611 = env;
                    if (NativeSupport.hasException()) {
                        v612 = NativeSupport.raw(a1);
                        // goto LABEL_609;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_576;
                    }
                    if (v609 != 0) {
                        Throw(v609);
                        // goto LABEL_576;
                    }
                    v728 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_576;
                    v612 = NativeSupport.raw(a1);
                    // label LABEL_609:
                    v415 = env;
                    if ((NativeSupport.raw(a1, v612, Pl.class)) != 0) {
                        // label LABEL_611:
                        if (((int)(NativeSupport.raw(88143, v753))) == 0) {
                            v671 = Object.lookup();
                            return false;
                            v673 = new Class[3];
                            v673[0] = MethodHandles.Lookup.class;
                            v673[1] = String.class;
                            v673[2] = MethodType.class;
                            v680 = MethodType.methodType();
                            return false;
                            v752 = v671.findStatic();
                            v685 = new Class[3];
                            v685[0] = Object.class;
                            v685[1] = Long.TYPE;
                            v685[2] = Long.TYPE;
                            v694 = MethodType.methodType();
                            v696 = new Object[3];
                            v696[0] = v671;
                            v696[1] = "Y";
                            v696[2] = v694;
                            v753 = InternalUtil.invokeMethodHandle();
                            v753 = InternalUtil.spreadOf();
                            v702 = NewGlobalRef(v753);
                            v753 = sub_46EF4360ED20(a1, 88143, v702);
                        }
                        v659 = new Object[3];
                        v659[0] = v612;
                        v665 = Long.valueOf();
                        v659[1] = v665;
                        v666 = Long.valueOf();
                        v659[2] = v666;
                        v428 = InternalUtil.invokeSpread();
                        if (v428 == 0) {
                            // goto LABEL_502;
                        }
                        // goto LABEL_399;
                    }
                    // label LABEL_566:
                    v429 = env;
                    // goto LABEL_567;
                    // label LABEL_624:
                    NativeSupport.raw(a1);
                    // goto LABEL_566;
                    // label LABEL_608:
                    v612 = NativeSupport.raw(a1);
                    // goto LABEL_609;
                    v656 = NativeSupport.exceptionOccurred();
                    // label LABEL_685:
                    v613 = env;
                    // goto LABEL_686;
                    v723 = NativeSupport.raw(a1);
                } else {
                    v723 = NativeSupport.exceptionOccurred();
                }
                v613 = env;
                // label LABEL_686:
                // label LABEL_569:
                if ((NativeSupport.raw(a1, v723, v752)) != 0) {
                    // goto LABEL_611;
                }
                // goto LABEL_566;
                // goto LABEL_607;
                // label LABEL_565:
                NativeSupport.raw(a1);
                // goto LABEL_566;
                // label LABEL_548:
                v593 = NativeSupport.exceptionOccurred();
                // goto LABEL_551;
                // goto LABEL_430;
            }
            v33 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_430;
            // label LABEL_446:
            v468 = NativeSupport.raw(a1);
            // label LABEL_447:
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_565;
            }
            if ((NativeSupport.raw(a1, v468, Pl.class)) == 0) {
                v500 = env;
                // goto LABEL_462;
            }
            if (((int)(NativeSupport.raw(88136, v753))) != 0) {
                // goto LABEL_450;
            }
            if (Object.class == 0) {
                // goto LABEL_467;
            }
            if (lookup == 0) {
                // goto LABEL_467;
            }
            v505 = Object.lookup();
            // goto LABEL_467;
            v484 = env;
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v507 = NativeSupport.raw(a1, 3, Class.class, 0);
            v484 = env;
            // label LABEL_487:
            v499 = NativeSupport.raw(a1);
            // goto LABEL_488;
            NativeSupport.raw(a1, v507, 2, v510);
            if (methodType == 0) {
                // goto LABEL_467;
            }
            v514 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            // goto LABEL_467;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_467;
            }
            v516 = env;
            if (self.findStatic == 0) {
                v499 = NativeSupport.raw(a1);
                // goto LABEL_488;
            }
            v743 = NativeSupport.raw(a1, "c");
            v505.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            v521 = env;
            v522 = NativeSupport.raw(a1, 3, Class.class, 0, v743, v514);
            v521 = env;
            NativeSupport.raw(a1, v522, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_486;
            }
            v527 = env;
            if (Long.TYPE == 0) {
                v534 = NativeSupport.raw(a1);
                // goto LABEL_675;
            }
            v529 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v522[1] = v529;
            v522[2] = Long.TYPE;
            // label LABEL_486:
            // label LABEL_675:
            v500 = env;
            // label LABEL_462:
            if ((NativeSupport.raw(a1, v534, Pl.class)) == 0) {
                // goto LABEL_566;
            }
            // label LABEL_490:
            if (((int)(NativeSupport.raw(88139, v753))) == 0) {
                v549 = Object.lookup();
                return false;
                v551 = new Class[3];
                v551[0] = MethodHandles.Lookup.class;
                v551[1] = String.class;
                v551[2] = MethodType.class;
                v558 = MethodType.methodType();
                return false;
                v549.findStatic();
                return false;
                v563 = new Class[3];
                v566 = env;
                NativeSupport.raw(a1, v563, 0, Object.class);
                v563[1] = Long.TYPE;
                v563[2] = Long.TYPE;
                v574 = MethodType.methodType();
                v576 = new Object[3];
                v576[0] = v549;
                v576[1] = "Y";
                v576[2] = v574;
                v753 = InternalUtil.invokeMethodHandle();
                v753 = InternalUtil.spreadOf();
                v582 = NewGlobalRef(v753);
                v753 = sub_46EF4360ED20(a1, 88139, v582);
            }
            v537 = new Object[3];
            v537[0] = v534;
            v543 = Long.valueOf();
            v537[1] = v543;
            v544 = Long.valueOf();
            v537[2] = v544;
            v428 = InternalUtil.invokeSpread();
            if (v428 == 0) {
                // goto LABEL_502;
            }
            // goto LABEL_399;
            v521 = env;
            v715 = NativeSupport.raw(a1, 3, Object.class, 0, v522);
            v715[0] = v505;
            v715[1] = "Y";
            v715[2] = v533;
            v753 = InternalUtil.invokeMethodHandle();
            v753 = InternalUtil.spreadOf();
            v721 = NewGlobalRef(v753);
            v753 = sub_46EF4360ED20(a1, 88136, v721);
            // label LABEL_450:
            v484 = env;
            v485 = NativeSupport.raw(a1, 3, Object.class, 0);
            v485[0] = v534;
            v491 = Long.valueOf();
            v485[1] = v491;
            v492 = Long.valueOf();
            v485[2] = v492;
            v496 = InternalUtil.invokeSpread();
            v498 = env;
            if (NativeSupport.hasException()) {
                v499 = NativeSupport.raw(a1);
                // label LABEL_488:
                v415 = env;
                if (Pl.class == 0) {
                    // goto LABEL_624;
                }
                if ((NativeSupport.raw(a1, v499, Pl.class)) == 0) {
                    // goto LABEL_566;
                }
                // goto LABEL_490;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v496 != 0) {
                    Throw(v496);
                } else {
                    v704 = env;
                    if (NullPointerException.class == 0) {
                        v499 = NativeSupport.raw(a1);
                        // goto LABEL_488;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_467:
            v499 = NativeSupport.exceptionOccurred();
            // goto LABEL_488;
            // goto LABEL_487;
            // goto LABEL_486;
            v534 = NativeSupport.raw(a1);
            // goto LABEL_675;
            // label LABEL_607:
            v428 = NativeSupport.exceptionOccurred();
            // label LABEL_399:
            v429 = env;
            // label LABEL_567:
            NativeSupport.raw(a1, v428);
            return false;
            // label LABEL_430:
            v468 = NativeSupport.exceptionOccurred();
            // goto LABEL_447;
            // label LABEL_326:
            v354 = NativeSupport.exceptionOccurred();
            // goto LABEL_333;
            v353 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_326;
            }
            // goto LABEL_33;
            v81 = NativeSupport.raw(a1);
            v87 = env;
            if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                if ((v81 instanceof Pl) == 0) {
                    // goto LABEL_358;
                }
                // label LABEL_388:
                if (((int)(NativeSupport.raw(88135, v753))) == 0) {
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
                    v450 = env;
                    NativeSupport.raw(a1, v447, 0, Object.class);
                    v447[1] = Long.TYPE;
                    v447[2] = Long.TYPE;
                    v458 = MethodType.methodType();
                    v460 = new Object[3];
                    v460[0] = v433;
                    v460[1] = "Y";
                    v460[2] = v458;
                    v753 = InternalUtil.invokeMethodHandle();
                    v753 = InternalUtil.spreadOf();
                    v466 = NewGlobalRef(v753);
                    v753 = sub_46EF4360ED20(a1, 88135, v466);
                }
                v417 = new Object[3];
                v417[0] = v81;
                v423 = Long.valueOf();
                v417[1] = v423;
                v424 = Long.valueOf();
                v417[2] = v424;
                v428 = InternalUtil.invokeSpread();
                if (v428 == 0) {
                    // goto LABEL_502;
                }
                // goto LABEL_399;
            }
            // goto LABEL_335;
            // label LABEL_357:
            NativeSupport.raw(a1);
            // goto LABEL_358;
            // label LABEL_184:
            v81 = NativeSupport.exceptionOccurred();
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_565;
            }
            if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                if ((v81 instanceof Pl) == 0) {
                    // goto LABEL_566;
                }
                // goto LABEL_281;
            }
            // goto LABEL_240;
        }
        v25 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_236;
        // label LABEL_237:
        v248 = NativeSupport.raw(a1);
        // label LABEL_238:
        v87 = env;
        if (Pl.class == 0) {
            // goto LABEL_357;
        }
        if ((NativeSupport.raw(a1, v248, Pl.class)) == 0) {
            v270 = env;
            // label LABEL_257:
            v274 = NativeSupport.raw(a1, v248, Pl.class);
            // label LABEL_280:
            if (v274 == 0) {
                // goto LABEL_358;
            }
            // label LABEL_281:
            if (((int)(NativeSupport.raw(88131, v753))) == 0) {
                v318 = Object.lookup();
                return false;
                v320 = new Class[3];
                v320[0] = MethodHandles.Lookup.class;
                v320[1] = String.class;
                v320[2] = MethodType.class;
                v327 = MethodType.methodType();
                return false;
                v318.findStatic();
                return false;
                v332 = new Class[3];
                v335 = env;
                NativeSupport.raw(a1, v332, 0, Object.class);
                v332[1] = Long.TYPE;
                v332[2] = Long.TYPE;
                v343 = MethodType.methodType();
                v345 = new Object[3];
                v345[0] = v318;
                v345[1] = "Y";
                v345[2] = v343;
                v753 = InternalUtil.invokeMethodHandle();
                v753 = InternalUtil.spreadOf();
                v351 = NewGlobalRef(v753);
                v753 = sub_46EF4360ED20(a1, 88131, v351);
            }
            v306 = new Object[3];
            v306[0] = v248;
            v312 = Long.valueOf();
            v306[1] = v312;
            v313 = Long.valueOf();
            v306[2] = v313;
            v158 = InternalUtil.invokeSpread();
            // label LABEL_151:
            if (v158 != 0) {
                // goto LABEL_204;
            }
            // goto LABEL_502;
        }
        // label LABEL_240:
        if (((int)(NativeSupport.raw(88128, v753))) != 0) {
            // goto LABEL_241;
        }
        if (Object.class == 0) {
            // goto LABEL_255;
        }
        if (lookup == 0) {
            // goto LABEL_255;
        }
        v269 = Object.lookup();
        // goto LABEL_255;
        v252 = env;
        if (Class.class == 0) {
            // goto LABEL_277;
        }
        v276 = NativeSupport.raw(a1, 3, Class.class, 0);
        v252 = env;
        // label LABEL_277:
        v267 = NativeSupport.raw(a1);
        // goto LABEL_278;
        NativeSupport.raw(a1, v276, 2, v279);
        if (methodType == 0) {
            // goto LABEL_255;
        }
        v283 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_255;
        }
        // goto LABEL_255;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_255;
        }
        v285 = env;
        if (self.findStatic == 0) {
            v267 = NativeSupport.raw(a1);
            // goto LABEL_278;
        }
        v735 = NativeSupport.raw(a1, "c");
        v269.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_255;
        }
        v290 = env;
        v291 = NativeSupport.raw(a1, 3, Class.class, 0, v735, v283);
        v290 = env;
        NativeSupport.raw(a1, v291, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_276;
        }
        v296 = env;
        if (Long.TYPE == 0) {
            v303 = NativeSupport.raw(a1);
            // goto LABEL_540;
        }
        v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v291[1] = v298;
        v291[2] = Long.TYPE;
        // label LABEL_276:
        // label LABEL_540:
        v270 = env;
        // goto LABEL_257;
        v290 = env;
        v584 = NativeSupport.raw(a1, 3, Object.class, 0, v291);
        v584[0] = v269;
        v584[1] = "Y";
        v584[2] = v302;
        v753 = InternalUtil.invokeMethodHandle();
        v753 = InternalUtil.spreadOf();
        v590 = NewGlobalRef(v753);
        v753 = sub_46EF4360ED20(a1, 88128, v590);
        // label LABEL_241:
        v252 = env;
        v253 = NativeSupport.raw(a1, 3, Object.class, 0);
        v253[0] = v303;
        v259 = Long.valueOf();
        v253[1] = v259;
        v260 = Long.valueOf();
        v253[2] = v260;
        v264 = InternalUtil.invokeSpread();
        v266 = env;
        if (NativeSupport.hasException()) {
            v267 = NativeSupport.raw(a1);
            // label LABEL_278:
            v145 = env;
            if (Pl.class == 0) {
                // goto LABEL_292;
            }
            v274 = NativeSupport.raw(a1, v267, Pl.class);
            // goto LABEL_280;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v264 != 0) {
                Throw(v264);
            } else {
                v470 = env;
                if (NullPointerException.class == 0) {
                    v267 = NativeSupport.raw(a1);
                    // goto LABEL_278;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_255:
        v267 = NativeSupport.exceptionOccurred();
        // goto LABEL_278;
        // goto LABEL_277;
        // goto LABEL_276;
        v303 = NativeSupport.raw(a1);
        // goto LABEL_540;
        // label LABEL_362:
        v158 = NativeSupport.exceptionOccurred();
        // goto LABEL_204;
        // label LABEL_89:
        v81 = NativeSupport.exceptionOccurred();
        v83 = env;
        if (Pl.class == 0) {
            // goto LABEL_565;
        }
        if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
            if ((v81 instanceof Pl) == 0) {
                // goto LABEL_566;
            }
            // goto LABEL_141;
        }
        // goto LABEL_97;
        // label LABEL_93:
        v85 = NativeSupport.raw(a1);
        // goto LABEL_95;
    }

    // native EA: 0x46ef378e9a40  (()La/s;)
    // lift confidence: low
    public s g() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            int v29;
            int v30;
            long v33;
            long v37;
            long v41;
            long v43;
            long v50;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v76;
            long v78;
            long v79;
            long v80;
            long v82;
            long v83;
            long v84;
            long v86;
            long v88;
            long v91;
            long v93;
            long v95;
            long v102;
            long v107;
            long v116;
            long v118;
            long v124;
            long v130;
            long v131;
            long v137;
            long v138;
            long v142;
            long v144;
            long v145;
            byte v146;
            long v147;
            long v151;
            long v153;
            long v156;
            long v160;
            long v162;
            long v167;
            long v168;
            long v173;
            long v175;
            long v178;
            long v179;
            long v182;
            long v187;
            long v188;
            long v192;
            long v194;
            long v196;
            long v203;
            long v208;
            long v217;
            long v219;
            long v227;
            long v229;
            long v233;
            long v234;
            long v240;
            long v241;
            long v245;
            byte v246;
            long v248;
            long v249;
            long v254;
            long v257;
            long v261;
            long v263;
            long v268;
            long v269;
            long v274;
            long v276;
            long v279;
            long v280;
            long v283;
            long v288;
            long v289;
            long v293;
            long v295;
            long v297;
            long v304;
            long v309;
            long v318;
            long v320;
            long v326;
            long v328;
            long v334;
            long v338;
            long v340;
            long v346;
            long v350;
            long v353;
            long v358;
            long v359;
            long v360;
            long v362;

        if (CNN.class == 0) {
            // goto LABEL_4;
        }
        if (CNN.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = CNN.a ^ 0x5E9D8C882F3C;
        if (((int)(NativeSupport.raw(88129, v358))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v41 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v43 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v43[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v43[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v43[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v50 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v41.findStatic();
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
            v58 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v69 = new Object[3];
            v69[0] = v41;
            v69[1] = "Y";
            v69[2] = v67;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v358 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v358 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v75 = NewGlobalRef(v358);
            v358 = sub_46EF4360ED20(a1, 88129, v75);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v9 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v14 = Long.valueOf();
        v9[0] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v9[1] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v19 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v359 = (int)(v19.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v360 = v359;
        if (v359 != 0) {
            // goto LABEL_21;
            // goto LABEL_92;
        }
        if (self == 0) {
            v86 = env;
            if (NullPointerException.class == 0) {
                v84 = NativeSupport.raw(a1);
                // label LABEL_139:
                v88 = env;
                if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                    v146 = v84 instanceof Pl;
                    // label LABEL_189:
                    if (v146 == 0) {
                        // goto LABEL_204;
                    }
                    // goto LABEL_190;
                }
                // goto LABEL_141;
                // label LABEL_155:
                NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_102:
                v80 = NativeSupport.exceptionOccurred();
                v88 = env;
                if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                    if ((v80 instanceof Pl) == 0) {
                        // goto LABEL_204;
                    }
                    // label LABEL_190:
                    // goto LABEL_191;
                }
                // label LABEL_141:
                if (((int)(NativeSupport.raw(88130, v358))) != 0) {
                    // goto LABEL_142;
                }
                // label LABEL_160:
                v145 = NativeSupport.exceptionOccurred();
                // label LABEL_187:
                v91 = env;
                if (Pl.class == 0) {
                    // goto LABEL_203;
                }
                v146 = NativeSupport.raw(a1, v145, Pl.class);
                // goto LABEL_189;
                v130 = env;
                if (Class.class == 0) {
                    // goto LABEL_186;
                }
                v153 = NativeSupport.raw(a1, 3, Class.class, 0);
                v130 = env;
                // label LABEL_186:
                v145 = NativeSupport.raw(a1);
                // goto LABEL_187;
                NativeSupport.raw(a1, v153, 2, v156);
                if (methodType == 0) {
                    // goto LABEL_160;
                }
                v160 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
                // goto LABEL_160;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_160;
                }
                v162 = env;
                if (self.findStatic == 0) {
                    v145 = NativeSupport.raw(a1);
                    // goto LABEL_187;
                }
                v350 = NativeSupport.raw(a1, "c");
                v144.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
                v167 = env;
                v168 = NativeSupport.raw(a1, 3, Class.class, 0, v350, v160, MethodHandles.Lookup.class, v358);
                v167 = env;
                NativeSupport.raw(a1, v168, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_185;
                }
                v173 = env;
                if (Long.TYPE == 0) {
                    v179 = NativeSupport.raw(a1);
                    // goto LABEL_350;
                }
                v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v168[1] = v175;
                v168[2] = Long.TYPE;
                // label LABEL_185:
                // label LABEL_350:
                if ((v179 instanceof Pl) == 0) {
                    // label LABEL_368:
                    Throw(v179);
                    // goto LABEL_4;
                }
                // label LABEL_191:
                if (((int)(NativeSupport.raw(88133, v358))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v194 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v196 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v196[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v196[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v196[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v203 = MethodType.methodType();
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
                    v194.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v208 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v208[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v208[1] = Long.TYPE;
                    v208[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v217 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v219 = new Object[3];
                    v219[0] = v194;
                    v219[1] = "Y";
                    v219[2] = v217;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v358 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v358 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v124 = NewGlobalRef(v358);
                    // label LABEL_233:
                    v358 = sub_46EF4360ED20(a1, 88133, v124);
                }
                // label LABEL_192:
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v182 = new Object[3];
                v182[0] = v179;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v187 = Long.valueOf();
                v182[1] = v187;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v188 = Long.valueOf();
                v182[2] = v188;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                v192 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v192 != 0) {
                    // label LABEL_202:
                    Throw();
                    // goto LABEL_4;
                }
                // goto LABEL_236;
                // label LABEL_4:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return null;
                v167 = env;
                v328 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
                v328[0] = v144;
                v328[1] = "Y";
                v328[2] = v178;
                v358 = InternalUtil.invokeMethodHandle();
                v358 = InternalUtil.spreadOf();
                v334 = NewGlobalRef(v358);
                v358 = sub_46EF4360ED20(a1, 88130, v334);
                // label LABEL_142:
                v130 = env;
                v131 = NativeSupport.raw(a1, 3, Object.class, 0);
                v131[0] = v192;
                v137 = Long.valueOf();
                v131[1] = v137;
                v138 = Long.valueOf();
                v131[2] = v138;
                v142 = InternalUtil.invokeSpread();
                if (v142 != 0) {
                    Throw();
                } else {
                    v227 = env;
                    if (NullPointerException.class == 0) {
                        v145 = NativeSupport.raw(a1);
                        // goto LABEL_187;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_160;
                // goto LABEL_186;
                // goto LABEL_185;
                v179 = NativeSupport.raw(a1);
                // goto LABEL_350;
                // label LABEL_267:
                v80 = NativeSupport.exceptionOccurred();
                // label LABEL_156:
                // goto LABEL_204;
                // goto LABEL_155;
            }
        }
        v84 = NativeSupport.exceptionOccurred();
        // goto LABEL_139;
        v359 = NativeSupport.getField(v142, v76);
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (v359 == 0) {
            // goto LABEL_162;
        }
        // goto LABEL_21;
        // label LABEL_92:
        v78 = env;
        if (NullPointerException.class == 0) {
            v83 = NativeSupport.raw(a1);
            // label LABEL_107:
            v91 = env;
            if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
                // goto LABEL_204;
            }
            // goto LABEL_109;
            // label LABEL_203:
            NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_94;
        }
        // label LABEL_21:
        if (CNN.class == 0) {
            // goto LABEL_98;
        }
        if (self.Z == 0) {
            // goto LABEL_98;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_94;
        }
        // label LABEL_98:
        v83 = NativeSupport.exceptionOccurred();
        // goto LABEL_107;
        if (self.Z == 0) {
            v151 = env;
            if (NullPointerException.class == 0) {
                v79 = NativeSupport.raw(a1);
                // label LABEL_95:
                v82 = env;
                if (Pl.class == 0) {
                    // label LABEL_307:
                    NativeSupport.raw(a1);
                    // goto LABEL_204;
                }
                if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                    // label LABEL_204:
                    Throw(v79);
                    // goto LABEL_4;
                }
                // label LABEL_109:
                if (((int)(NativeSupport.raw(88134, v358))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v93 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v95 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v95[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v95[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v95[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v102 = MethodType.methodType();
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
                    v93.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v107 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v107[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v107[1] = Long.TYPE;
                    v107[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v116 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v118 = new Object[3];
                    v118[0] = v93;
                    v118[1] = "Y";
                    v118[2] = v116;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v358 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v358 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v124 = NewGlobalRef(v358);
                    // goto LABEL_233;
                }
                // goto LABEL_192;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_94:
            v79 = NativeSupport.exceptionOccurred();
            // goto LABEL_95;
        }
        v359 = (int)(v79.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_94;
        }
        if (((int)v359) != 0) {
            // goto LABEL_162;
        }
        if (s.class == 0) {
            // goto LABEL_4;
        }
        if (s.values == 0) {
            // goto LABEL_4;
        }
        v359 = s.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v359 == 0) {
            // label LABEL_309:
            // label LABEL_310:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_236:
            // goto LABEL_4;
        }
        v360 = v359.length;
        v362 = v360;
        if (((int)v360) > 0) {
            while (1) {
                v360 = 0;
                if (v359 == 0) {
                    // goto LABEL_309;
                }
                if ((((int)v360) >= v359.length) || (((int)v360) < 0)) {
                    // goto LABEL_310;
                }
                v33 = v359[v360];
                if (v359 != 0) {
                    // goto LABEL_162;
                }
                if (s.class == 0) {
                    // goto LABEL_242;
                }
                if (self.A == 0) {
                    // goto LABEL_242;
                }
                if (v33 == 0) {
                    break;
                }
                v359 = v33.A();
                if (NativeSupport.hasException()) {
                    // goto LABEL_242;
                }
                if (self == 0) {
                    v37 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_266;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_242;
                    }
                }
                if (CNN.class == 0) {
                    // goto LABEL_242;
                }
                if (self.Z == 0) {
                    // goto LABEL_242;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_242;
                }
                if (String.class == 0) {
                    // goto LABEL_242;
                }
                if (self.equalsIgnoreCase == 0) {
                    // goto LABEL_242;
                }
                if (v359 == 0) {
                    break;
                }
                v359 = v359.equalsIgnoreCase(self.Z);
                if (NativeSupport.hasException()) {
                    // goto LABEL_242;
                }
                if (((int)v359) != 0) {
                    if (0 == 0) {
                        return null;
                    }
                    v147 = env;
                    // goto LABEL_164;
                }
                v359 = 0;
                if (0 >= 0xFF) {
                } else {
                    ++v29;
                }
                v359 = ++v30;
                v360 = v362;
                if (((int)v362) == 0) {
                    // goto LABEL_162;
                }
            }
            v37 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_242:
                v229 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_266:
                v229 = NativeSupport.raw(a1);
            }
            v88 = env;
            if (Pl.class == 0) {
                // goto LABEL_155;
            }
            if ((NativeSupport.raw(a1, v229, Pl.class)) == 0) {
                v246 = v229 instanceof Pl;
                // label LABEL_293:
                if (v246 == 0) {
                    // goto LABEL_204;
                }
                // label LABEL_295:
                if (((int)(NativeSupport.raw(88147, v358))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v295 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v297 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v297[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v297[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v297[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v304 = MethodType.methodType();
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
                    v295.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v309 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v309[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v309[1] = Long.TYPE;
                    v309[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v318 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v320 = new Object[3];
                    v320[0] = v295;
                    v320[1] = "Y";
                    v320[2] = v318;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v358 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v358 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v326 = NewGlobalRef(v358);
                    v358 = sub_46EF4360ED20(a1, 88147, v326);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v283 = new Object[3];
                v283[0] = v229;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v288 = Long.valueOf();
                v283[1] = v288;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v289 = Long.valueOf();
                v283[2] = v289;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v293 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v293 == 0) {
                    // goto LABEL_309;
                }
                // goto LABEL_202;
            }
            if (((int)(NativeSupport.raw(88144, v358))) != 0) {
                // label LABEL_246:
                v233 = env;
                v234 = NativeSupport.raw(a1, 3, Object.class, 0);
                v234[0] = v229;
                v240 = Long.valueOf();
                v234[1] = v240;
                v241 = Long.valueOf();
                v234[2] = v241;
                v245 = InternalUtil.invokeSpread();
                if (v245 != 0) {
                    Throw();
                } else {
                    v338 = env;
                    if (NullPointerException.class == 0) {
                        v249 = NativeSupport.raw(a1);
                        // goto LABEL_291;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_264;
                // goto LABEL_290;
            }
            // label LABEL_264:
            v249 = NativeSupport.exceptionOccurred();
            // label LABEL_291:
            v82 = env;
            if (Pl.class == 0) {
                // goto LABEL_307;
            }
            v246 = NativeSupport.raw(a1, v249, Pl.class);
            // goto LABEL_293;
            v233 = env;
            if (Class.class == 0) {
                // goto LABEL_290;
            }
            v254 = NativeSupport.raw(a1, 3, Class.class, 0);
            v233 = env;
            // label LABEL_290:
            v249 = NativeSupport.raw(a1);
            // goto LABEL_291;
            NativeSupport.raw(a1, v254, 2, v257);
            if (methodType == 0) {
                // goto LABEL_264;
            }
            v261 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
            // goto LABEL_264;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_264;
            }
            v263 = env;
            if (self.findStatic == 0) {
                v249 = NativeSupport.raw(a1);
                // goto LABEL_291;
            }
            v353 = NativeSupport.raw(a1, "c");
            v248.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
            if (Pl.class == 0) {
                // goto LABEL_267;
            }
            v268 = env;
            v269 = NativeSupport.raw(a1, 3, Class.class, 0, v353, v261, MethodHandles.Lookup.class, v358);
            v268 = env;
            NativeSupport.raw(a1, v269, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_289;
            }
            v274 = env;
            if (Long.TYPE == 0) {
                v280 = NativeSupport.raw(a1);
                // goto LABEL_366;
            }
            v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v269[1] = v276;
            v269[2] = Long.TYPE;
            // label LABEL_289:
            // label LABEL_366:
            if ((v280 instanceof Pl) == 0) {
                // goto LABEL_368;
            }
            // goto LABEL_295;
            v268 = env;
            v340 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
            v340[0] = v248;
            v340[1] = "Y";
            v340[2] = v279;
            v358 = InternalUtil.invokeMethodHandle();
            v358 = InternalUtil.spreadOf();
            v346 = NewGlobalRef(v358);
            v358 = sub_46EF4360ED20(a1, 88144, v346);
            // goto LABEL_246;
            // goto LABEL_289;
            v280 = NativeSupport.raw(a1);
            // goto LABEL_366;
        }
        // label LABEL_162:
        if (0 != 0) {
            v147 = env;
            // label LABEL_164:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef378ed9e0  (()Ljava/lang/String;)
    // lift confidence: low
    public String M() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            long v23;
            long v24;
            long v32;
            long v37;
            long v39;
            long v46;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v74;
            long v76;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            long v92;
            long v93;
            long v95;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v112;
            long v113;
            long v115;
            long v118;
            long v119;
            byte v121;
            long v124;
            long v125;
            long v128;
            long v132;
            long v134;
            long v139;
            long v140;
            long v145;
            long v147;
            long v151;
            long v152;
            long v154;
            long v157;
            long v161;
            long v163;
            long v168;
            long v169;
            long v174;
            long v176;
            long v180;
            long v181;
            long v234;
            long v236;
            long v238;
            long v295;
            long v297;
            long v300;
            long v309;
            long v317;
            long v319;
            long v322;
            long v328;
            long v330;
            long v331;
            long v338;
            long v342;
            long v344;
            long v347;
            long v351;
            long v354;
            long v364;
            long v372;
            long v374;
            long v377;
            long v383;
            long v385;
            long v391;
            long v394;
            long v400;
            long v411;
            long v413;
            long v426;
            long v428;

        if (((int)(NativeSupport.raw(88150, v426))) == 0) {
            v37 = Object.lookup();
            return null;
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
            v426 = InternalUtil.invokeMethodHandle();
            v426 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v426);
            v426 = sub_46EF4360ED20(a1, 88150, v71);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_65;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
        }
        if (CNN.class == 0) {
            // label LABEL_64:
            v73 = NativeSupport.exceptionOccurred();
            // goto LABEL_66;
        }
        v22 = env;
        if (self.s == 0) {
            // label LABEL_65:
            v73 = NativeSupport.raw(a1);
            // label LABEL_66:
            v76 = env;
            if (Pl.class == 0) {
                // goto LABEL_227;
            }
            if ((NativeSupport.raw(a1, v73, Pl.class)) == 0) {
                // goto LABEL_228;
            }
            if (((int)(NativeSupport.raw(88151, v426))) != 0) {
                // label LABEL_69:
                v78 = env;
                if (Object.class == 0) {
                    v74 = NativeSupport.raw(a1);
                    v76 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_227;
                    }
                    if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
                        // goto LABEL_228;
                    }
                    // goto LABEL_86;
                }
                v79 = NativeSupport.raw(a1, 3, Object.class, 0);
                v79[0] = v74;
                v85 = Long.valueOf();
                v79[1] = v85;
                v86 = Long.valueOf();
                v79[2] = v86;
                v90 = InternalUtil.invokeSpread();
                v92 = env;
                if (NativeSupport.hasException()) {
                    v93 = NativeSupport.raw(a1);
                    // label LABEL_84:
                    v76 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_227;
                    }
                    if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                        // goto LABEL_228;
                    }
                    // label LABEL_86:
                    if (((int)(NativeSupport.raw(88152, v426))) != 0) {
                        // goto LABEL_87;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_101;
                    }
                    if (lookup == 0) {
                        // goto LABEL_101;
                    }
                    v115 = Object.lookup();
                    // goto LABEL_101;
                    v98 = env;
                    if (Class.class == 0) {
                        // goto LABEL_159;
                    }
                    v154 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v98 = env;
                    // label LABEL_159:
                    v113 = NativeSupport.raw(a1);
                    // goto LABEL_160;
                    NativeSupport.raw(a1, v154, 2, v157);
                    if (methodType == 0) {
                        // goto LABEL_101;
                    }
                    v161 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_101;
                    }
                    // goto LABEL_101;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_101;
                    }
                    v163 = env;
                    if (self.findStatic == 0) {
                        v113 = NativeSupport.raw(a1);
                        // goto LABEL_160;
                    }
                    v413 = NativeSupport.raw(a1, "c");
                    v115.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_101;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_327;
                    }
                    v168 = env;
                    v169 = NativeSupport.raw(a1, 3, Class.class, 0, v413, v161, MethodHandles.Lookup.class);
                    v168 = env;
                    NativeSupport.raw(a1, v169, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_158:
                        v181 = NativeSupport.exceptionOccurred();
                        // goto LABEL_386;
                    }
                    v174 = env;
                    if (Long.TYPE == 0) {
                        v181 = NativeSupport.raw(a1);
                        // goto LABEL_386;
                    }
                    v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v169[1] = v176;
                    v169[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_158;
                    }
                    v180 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_158;
                    }
                    v168 = env;
                    v394 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
                    v394[0] = v115;
                    v394[1] = "Y";
                    v394[2] = v180;
                    v426 = InternalUtil.invokeMethodHandle();
                    v426 = InternalUtil.spreadOf();
                    v400 = NewGlobalRef(v426);
                    v426 = sub_46EF4360ED20(a1, 88152, v400);
                    // label LABEL_87:
                    v98 = env;
                    v99 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v99[0] = v93;
                    v105 = Long.valueOf();
                    v99[1] = v105;
                    v106 = Long.valueOf();
                    v99[2] = v106;
                    v110 = InternalUtil.invokeSpread();
                    v112 = env;
                    if (NativeSupport.hasException()) {
                        v113 = NativeSupport.raw(a1);
                        // label LABEL_160:
                        v76 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_227;
                        }
                        if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                            // goto LABEL_228;
                        }
                        // goto LABEL_162;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v110 != 0) {
                            Throw(v110);
                        } else {
                            v347 = env;
                            if (NullPointerException.class == 0) {
                                v113 = NativeSupport.raw(a1);
                                // goto LABEL_160;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_101:
                    v113 = NativeSupport.exceptionOccurred();
                    // goto LABEL_160;
                    // goto LABEL_159;
                    // goto LABEL_158;
                    v181 = NativeSupport.raw(a1);
                    // label LABEL_386:
                    if ((v181 instanceof Pl) == 0) {
                        // goto LABEL_228;
                    }
                    // goto LABEL_162;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v90 != 0) {
                        Throw(v90);
                    } else {
                        v344 = env;
                        if (NullPointerException.class == 0) {
                            v93 = NativeSupport.raw(a1);
                            // goto LABEL_84;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_83:
                v93 = NativeSupport.exceptionOccurred();
                // goto LABEL_84;
            }
            if (Object.class == 0) {
                // goto LABEL_83;
            }
            if (lookup == 0) {
                // goto LABEL_83;
            }
            v95 = Object.lookup();
            // goto LABEL_83;
            v124 = env;
            if (Class.class == 0) {
                // goto LABEL_139;
            }
            v125 = NativeSupport.raw(a1, 3, Class.class, 0);
            v124 = env;
            // label LABEL_139:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_84;
            NativeSupport.raw(a1, v125, 2, v128);
            if (methodType == 0) {
                // goto LABEL_83;
            }
            v132 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            // goto LABEL_83;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_83;
            }
            v134 = env;
            if (self.findStatic == 0) {
                v93 = NativeSupport.raw(a1);
                // goto LABEL_84;
            }
            v411 = NativeSupport.raw(a1, "c");
            v95.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (Pl.class == 0) {
                // goto LABEL_327;
            }
            v139 = env;
            v140 = NativeSupport.raw(a1, 3, Class.class, 0, v411, v132, MethodHandles.Lookup.class);
            v139 = env;
            NativeSupport.raw(a1, v140, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_138:
                v152 = NativeSupport.exceptionOccurred();
                // goto LABEL_374;
            }
            v145 = env;
            if (Long.TYPE == 0) {
                v152 = NativeSupport.raw(a1);
                // goto LABEL_374;
            }
            v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v140[1] = v147;
            v140[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_138;
            }
            v151 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            v139 = env;
            v385 = NativeSupport.raw(a1, 3, Object.class, 0, v140);
            v385[0] = v95;
            v385[1] = "Y";
            v385[2] = v151;
            v426 = InternalUtil.invokeMethodHandle();
            v426 = InternalUtil.spreadOf();
            v391 = NewGlobalRef(v426);
            v426 = sub_46EF4360ED20(a1, 88151, v391);
            // goto LABEL_69;
            // goto LABEL_138;
            v152 = NativeSupport.raw(a1);
            // label LABEL_374:
            if ((v152 instanceof Pl) == 0) {
                // goto LABEL_228;
            }
            // goto LABEL_86;
        }
        v23 = NativeSupport.raw(a1, self, self.s);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (v20 != 0) {
            // goto LABEL_22;
        }
        if (v23 != 0) {
            // goto LABEL_107;
            v118 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_107:
            v118 = env;
            v119 = NativeSupport.raw(a1, self, self.s);
            if (v119 != 0) {
                v121 = v119.isBlank();
                if (v121 == 0) {
                    if (self == 0) {
                    }
                    if (((int)(NativeSupport.raw(88159, v426))) == 0) {
                        v351 = Object.lookup();
                        return null;
                        v354 = new Class[5];
                        v354[0] = MethodHandles.Lookup.class;
                        v354[1] = String.class;
                        v354[2] = MethodType.class;
                        v354[3] = String.class;
                        v354[4] = Object[].class;
                        v364 = MethodType.methodType();
                        v351.findStatic();
                        v372 = new Class[1];
                        v372[0] = String.class;
                        v374 = MethodType.methodType();
                        v377 = new Object[4];
                        v377[0] = v351;
                        v377[1] = "makeConcatWithConstants";
                        v377[2] = v374;
                        v377[3] = ":\u0001";
                        v426 = InternalUtil.invokeMethodHandle();
                        v426 = InternalUtil.spreadOf();
                        v383 = NewGlobalRef(v426);
                        v426 = sub_46EF4360ED20(a1, 88159, v383);
                    }
                    v338 = new Object[1];
                    v338[0] = self.s;
                    v342 = InternalUtil.invokeSpread();
                    // goto LABEL_22;
                }
                // goto LABEL_115;
            } else {
                v330 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v331 = NativeSupport.exceptionOccurred();
            // goto LABEL_294;
            // goto LABEL_201;
            // label LABEL_202:
            v234 = NativeSupport.raw(a1);
            // label LABEL_203:
            v236 = env;
            if ((NativeSupport.raw(a1, v234, Pl.class)) == 0) {
                if ((v234 instanceof Pl) != 0) {
                    // goto LABEL_214;
                }
                // goto LABEL_228;
            }
            // goto LABEL_162;
            // goto LABEL_297;
            // label LABEL_201:
            v234 = NativeSupport.exceptionOccurred();
            // goto LABEL_203;
        }
        // label LABEL_115:
        if (((int)(NativeSupport.raw(88157, v428))) != 0) {
            // goto LABEL_22;
        }
        v238 = NativeSupport.newString(0);
        if (String.class == 0) {
            // goto LABEL_210;
        }
        if (self.intern == 0) {
            // goto LABEL_210;
        }
        v428 = v238.intern();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v295 = NewGlobalRef(v428);
        v24 = sub_46EF4360ED20(a1, 88157, v295);
        // label LABEL_22:
        if (((int)(NativeSupport.raw(88160, v426))) == 0) {
            v297 = Object.lookup();
            return null;
            v300 = new Class[5];
            v300[0] = MethodHandles.Lookup.class;
            v300[1] = String.class;
            v300[2] = MethodType.class;
            v300[3] = String.class;
            v300[4] = Object[].class;
            v309 = MethodType.methodType();
            v297.findStatic();
            v317 = new Class[3];
            v317[0] = String.class;
            v317[1] = String.class;
            v317[2] = String.class;
            v319 = MethodType.methodType();
            v322 = new Object[4];
            v322[0] = v297;
            v322[1] = "makeConcatWithConstants";
            v322[2] = v319;
            v322[3] = "\u0001:\u0001\u0001";
            v426 = InternalUtil.invokeMethodHandle();
            v426 = InternalUtil.spreadOf();
            v328 = NewGlobalRef(v426);
            v426 = sub_46EF4360ED20(a1, 88160, v328);
        }
        v32 = new Object[3];
        v32[0] = self.Z;
        v32[1] = self.J;
        v32[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef378f2190  (()Ljava/lang/String;)
    // lift confidence: high
    public String e() {
            return self.F;
    }

    // native EA: 0x46ef378f2290  (()Ljava/lang/String;)
    // lift confidence: high
    public String X() {
            return self.Z;
    }

    // native EA: 0x46ef378f2390  (()Ljava/lang/String;)
    // lift confidence: high
    public String U() {
            return self.J;
    }

    // native EA: 0x46ef378f2490  (()Ljava/lang/String;)
    // lift confidence: high
    public String T() {
            return self.U;
    }

    // native EA: 0x46ef378f2590  (()Ljava/lang/String;)
    // lift confidence: high
    public String J() {
            return self.d;
    }

    // native EA: 0x46ef378f2690  (()Z)
    // lift confidence: high
    public boolean A() {
            return (self.i != 0);
    }

    // native EA: 0x46ef378f2790  (()Ljava/lang/String;)
    // lift confidence: high
    public String A() {
            return self.s;
    }

    // native EA: 0x46ef378f2890  ((Ljava/lang/String;)La/CNN;)
    // lift confidence: high
    public CNN V(String arg0) {
            return self.F = arg0;
    }

    // native EA: 0x46ef378f2990  ((Ljava/lang/String;)La/CNN;)
    // lift confidence: high
    public CNN L(String arg0) {
            return self.Z = arg0;
    }

    // native EA: 0x46ef378f2a90  ((Ljava/lang/String;)La/CNN;)
    // lift confidence: high
    public CNN c(String arg0) {
            return self.J = arg0;
    }

    // native EA: 0x46ef378f2b90  ((Ljava/lang/String;)La/CNN;)
    // lift confidence: high
    public CNN o(String arg0) {
            return self.U = arg0;
    }

    // native EA: 0x46ef378f2c90  ((Ljava/lang/String;)La/CNN;)
    // lift confidence: high
    public CNN m(String arg0) {
            return self.d = arg0;
    }

    // native EA: 0x46ef378f2d90  ((Z)La/CNN;)
    // lift confidence: high
    public CNN p(boolean arg0) {
            return self.i = arg0;
    }

    // native EA: 0x46ef378f2e90  ((Ljava/lang/String;)La/CNN;)
    // lift confidence: high
    public CNN K(String arg0) {
            return self.s = arg0;
    }

    // native EA: 0x46ef378f2f90  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x7, ExceptionCheck x241, ExceptionClear x39, ExceptionOccurred x77, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x35, IsSameObject x1, NewGlobalRef x22, NewObjectArray x88, NewStringUTF x44, PopLocalFrame x2, SetObjectArrayElement x252, Throw x18, ThrowNew x17
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef379015f0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean k(Object arg0) {
        if ((arg0 != 0) && (CNN.class != 0)) {
            arg0 instanceof CNN;
        }
            return arg0 instanceof CNN;
    }

    // native EA: 0x46ef37901650  (()I)
    // lift confidence: low
    public int hashCode() {
        // assembly fallback; JNI calls observed: ExceptionCheck x349, ExceptionClear x52, ExceptionOccurred x147, GetStaticLongField x1, GetStaticObjectField x90, IsInstanceOf x47, NewGlobalRef x35, NewObjectArray x136, NewStringUTF x70, SetObjectArrayElement x372, Throw x10, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef37916f00  (()Ljava/lang/String;)
    // lift confidence: low
    public String toString() {
            long v8;
            long v10;
            long v12;
            long v14;
            long v19;
            long v23;
            long v27;
            long v32;
            long v36;
            long v40;
            long v45;
            long v49;
            long v53;
            long v60;
            long v63;
            long v68;
            long v71;
            long v76;
            long v82;
            long v84;
            long v90;
            long v93;
            long v96;
            long v101;
            long v113;
            long v115;
            long v119;
            long v122;
            long v125;
            long v136;
            long v140;
            long v146;
            long v148;
            long v152;
            long v155;
            long v158;
            long v167;
            long v171;
            long v177;
            long v179;
            long v183;
            long v185;
            long v189;
            long v193;
            long v198;
            long v204;
            long v208;
            long v218;
            long v220;
            long v224;
            long v226;
            long v230;
            long v234;
            long v239;
            long v245;
            long v249;
            long v259;
            long v261;
            long v265;
            long v267;
            long v271;
            long v275;
            long v280;
            long v286;
            long v290;
            long v300;
            long v302;
            long v306;
            long v308;
            long v312;
            long v316;
            long v319;
            long v320;
            long v322;
            long v325;
            long v334;
            long v343;
            long v349;
            long v352;
            long v356;
            long v362;
            long v366;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            byte v400;
            long v403;
            long v404;
            long v406;
            long v407;
            long v408;
            long v411;

        if (self != 0) {
            v8 = self.e();
            v10 = self.X();
            v12 = self.U();
            v14 = self.T();
            v408 = self.J();
            v400 = self.A();
            v411 = self.A();
            if (((int)(NativeSupport.raw(88168, v394))) == 0) {
                v406 = Object.lookup();
                v60 = new Class[3];
                v63 = env;
                NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
                v60[1] = String.class;
                v60[2] = MethodType.class;
                v68 = MethodType.methodType();
                v398 = v406.findStatic();
                v71 = new Class[2];
                v76 = env;
                NativeSupport.raw(a1, v71, 0, Integer.TYPE);
                v71[1] = Long.TYPE;
                v82 = MethodType.methodType();
                v84 = new Object[3];
                v84[0] = v406;
                v84[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v84[2] = v82;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v90 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 88168, v90);
            }
            v19 = new Object[2];
            v23 = Integer.valueOf();
            v19[0] = v23;
            v27 = Long.valueOf();
            v19[1] = v27;
            v406 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(88169, v394))) == 0) {
                v403 = Object.lookup();
                v93 = new Class[3];
                v96 = env;
                NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
                v93[1] = String.class;
                v93[2] = MethodType.class;
                v101 = MethodType.methodType();
                v393 = v403.findStatic();
                v395 = new Class[2];
                v395[0] = Integer.TYPE;
                v395[1] = Long.TYPE;
                v113 = MethodType.methodType();
                v115 = new Object[3];
                v115[0] = v403;
                v115[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v115[2] = v113;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v119 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 88169, v119);
            }
            v32 = new Object[2];
            v36 = Integer.valueOf();
            v32[0] = v36;
            v40 = Long.valueOf();
            v32[1] = v40;
            v403 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(88170, v394))) == 0) {
                v398 = Object.lookup();
                v122 = new Class[3];
                v125 = env;
                NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
                v122[1] = String.class;
                v122[2] = MethodType.class;
                v393 = MethodType.methodType();
                v393 = v398.findStatic();
                v136 = new Class[2];
                v140 = env;
                NativeSupport.raw(a1, v136, 0, Integer.TYPE);
                v136[1] = Long.TYPE;
                v146 = MethodType.methodType();
                v148 = new Object[3];
                v148[0] = v398;
                v148[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v148[2] = v146;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v152 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 88170, v152);
            }
            v45 = new Object[2];
            v49 = Integer.valueOf();
            v45[0] = v49;
            v53 = Long.valueOf();
            v45[1] = v53;
            v398 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(88172, v394))) == 0) {
                v396 = Object.lookup();
                v155 = new Class[3];
                v158 = env;
                NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
                v155[1] = String.class;
                v155[2] = MethodType.class;
                v393 = MethodType.methodType();
                v396 = v396.findStatic();
                v167 = new Class[2];
                v171 = env;
                NativeSupport.raw(a1, v167, 0, Integer.TYPE);
                v167[1] = Long.TYPE;
                v177 = MethodType.methodType();
                v179 = new Object[3];
                v179[0] = v396;
                v179[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v179[2] = v177;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v183 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 88172, v183);
            }
            v185 = new Object[2];
            v189 = Integer.valueOf();
            v185[0] = v189;
            v193 = Long.valueOf();
            v185[1] = v193;
            v396 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(88173, v394))) == 0) {
                v395 = Object.lookup();
                v198 = new Class[3];
                v198[0] = MethodHandles.Lookup.class;
                v198[1] = String.class;
                v198[2] = MethodType.class;
                v204 = MethodType.methodType();
                v395 = v395.findStatic();
                v208 = new Class[2];
                v208[0] = Integer.TYPE;
                v208[1] = Long.TYPE;
                v218 = MethodType.methodType();
                v220 = new Object[3];
                v220[0] = v395;
                v220[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v220[2] = v218;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v224 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 88173, v224);
            }
            v226 = new Object[2];
            v230 = Integer.valueOf();
            v226[0] = v230;
            v234 = Long.valueOf();
            v226[1] = v234;
            v395 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(88174, v394))) == 0) {
                v399 = Object.lookup();
                v239 = new Class[3];
                v239[0] = MethodHandles.Lookup.class;
                v239[1] = String.class;
                v239[2] = MethodType.class;
                v245 = MethodType.methodType();
                v399 = v399.findStatic();
                v249 = new Class[2];
                v249[0] = Integer.TYPE;
                v249[1] = Long.TYPE;
                v259 = MethodType.methodType();
                v261 = new Object[3];
                v261[0] = v399;
                v261[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v261[2] = v259;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v265 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 88174, v265);
            }
            v267 = new Object[2];
            v271 = Integer.valueOf();
            v267[0] = v271;
            v275 = Long.valueOf();
            v267[1] = v275;
            v399 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(88177, v394))) == 0) {
                v397 = Object.lookup();
                v280 = new Class[3];
                v280[0] = MethodHandles.Lookup.class;
                v280[1] = String.class;
                v280[2] = MethodType.class;
                v286 = MethodType.methodType();
                v397 = v397.findStatic();
                v290 = new Class[2];
                v290[0] = Integer.TYPE;
                v290[1] = Long.TYPE;
                v300 = MethodType.methodType();
                v302 = new Object[3];
                v302[0] = v397;
                v302[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v302[2] = v300;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v306 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 88177, v306);
            }
            v308 = new Object[2];
            v312 = Integer.valueOf();
            v308[0] = v312;
            v316 = Long.valueOf();
            v308[1] = v316;
            v397 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(88179, v407))) != 0) {
            } else {
                __rdtsc();
                v320 = NativeSupport.newString(&41);
                v407 = v320.intern();
                v322 = NewGlobalRef(v407);
                v319 = sub_46EF4360ED20(a1, 88179, v322);
            }
            if (((int)(NativeSupport.raw(88182, v394))) == 0) {
                v404 = Object.lookup();
                return null;
                v325 = new Class[5];
                v325[0] = MethodHandles.Lookup.class;
                v325[1] = String.class;
                v325[2] = MethodType.class;
                v325[3] = String.class;
                v325[4] = Object[].class;
                v334 = MethodType.methodType();
                v404 = v404.findStatic();
                v343 = new Class[15];
                v343[0] = String.class;
                v343[1] = String.class;
                v343[2] = String.class;
                v343[3] = String.class;
                v343[4] = String.class;
                v343[5] = String.class;
                v343[6] = String.class;
                v343[7] = String.class;
                v343[8] = String.class;
                v343[9] = String.class;
                v343[10] = String.class;
                v343[11] = Boolean.TYPE;
                v343[12] = String.class;
                v343[13] = String.class;
                v343[14] = String.class;
                v349 = MethodType.methodType();
                v352 = new Object[4];
                v352[0] = v404;
                v352[1] = "makeConcatWithConstants";
                v352[2] = v349;
                v352[3] = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001";
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v356 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 88182, v356);
            }
            v362 = new Object[15];
            v362[0] = v406;
            v362[1] = v8;
            v362[2] = v403;
            v362[3] = v10;
            v362[4] = v398;
            v362[5] = v12;
            v362[6] = v396;
            v362[7] = v14;
            v362[8] = v395;
            v362[9] = v408;
            v362[10] = v399;
            v366 = Boolean.valueOf();
            v362[11] = v366;
            v362[12] = v397;
            v362[13] = v411;
            v362[14] = v319;
            InternalUtil.invokeSpread();
        }
    }

    public CNN() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3791bdd0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3791bde0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3791c6d0  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x10E;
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
        if (CNN.class == 0) {
            // goto LABEL_186;
        }
        if (CNN.c == 0) {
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
        if (CNN.c == 0) {
            // goto LABEL_183;
        }
        v129 = CNN.c.get(v9);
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
        if (CNN.class == 0) {
            // goto LABEL_23;
        }
        if (CNN.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CNN.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CNN.class, CNN.e);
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
        if (((int)(NativeSupport.raw(88194, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 88194, v84);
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
        if (((int)(NativeSupport.raw(88195, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 88195, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, CNN.class, CNN.e);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (CNN.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CNN.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(88204, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 88204, v112);
                                    }
                                    if (CNN.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CNN.b[0].getBytes(v106);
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
                                    v129 = CNN.a(v129);
                                    if (CNN.c == 0) {
                                        break;
                                    }
                                    v129 = CNN.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(88199, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x4E0043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 88199, v58);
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

    // native EA: 0x46ef3791e410  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3791e510  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CNN.a(v67);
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

    // native EA: 0x46ef3791f050  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (CNN.class == 0) {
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
        if (CNN.class == 0) {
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
        if (((int)(NativeSupport.raw(88214, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x4E0043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 88214, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(88216, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 88216, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(88217, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 88217, v82);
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
            super.<init>(v89, CNN.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef37920210  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x700E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CNN.g == 0) {
            // goto LABEL_206;
        }
        v158 = CNN.g.get(v9);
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
        if (CNN.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CNN.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CNN.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CNN.f, v40, 2);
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
        if (CNN.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CNN.h.get(v158);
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
            if (((int)(NativeSupport.raw(88227, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 88227, v119);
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
            if (((int)(NativeSupport.raw(88230, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 88230, v125);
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
                        if (((int)(NativeSupport.raw(88235, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4E0043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 88235, v155);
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
            if (CNN.class == 0) {
                // goto LABEL_185;
            }
            if (CNN.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CNN.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CNN.class, CNN.h);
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
        if (CNN.g == 0) {
            // goto LABEL_206;
        }
        v158 = CNN.g.putIfAbsent(v9);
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

    // native EA: 0x46ef37922500  ((IJIIJ)I)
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

    // native EA: 0x46ef379225d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CNN.b(v73);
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

    // native EA: 0x46ef379231d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CNN.class == 0) {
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
        if (((int)(NativeSupport.raw(88244, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x4E0043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 88244, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(88245, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 88245, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(88248, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 88248, v86);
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

    // native EA: 0x46ef37924440  ((JJ)I)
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
        if (CNN.class == 0) {
            // goto LABEL_138;
        }
        if (CNN.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNN.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CNN.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CNN.k[0] != 0) {
            // goto LABEL_7;
        }
        if (CNN.class == 0) {
            // goto LABEL_138;
        }
        if (CNN.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNN.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CNN.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CNN.j[0] != 0) && ((CNN.j[0] instanceof String) != 0)) {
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
                    v62 = ((-46) + ((v5 >> 35) & 0x7F)) + ((((-46) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CNN.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CNN.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CNN.j[0].toCharArray();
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
                        if (CNN.class == 0) {
                            break;
                        }
                        if (CNN.k == 0) {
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
                        if (CNN.k == 0) {
                            // goto LABEL_135;
                        }
                        CNN.k[(int)v6] = v50;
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

    // native EA: 0x46ef37925300  (()V)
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
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            Object[] v98 = new Object[3];
            Object[] v100 = new Object[4];
            Object[] v102 = new Object[8];
            Object[] v105 = new Object[4];
            Object[] v106 = new Object[8];
            Object[] v108 = new Object[6];
            Object[] v109 = new Object[6];
            Object[] v110 = new Object[11];

        if (((int)(NativeSupport.raw(88253, v80))) != 0) {
            if (CNN.j == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v31 = NativeSupport.newString(&0x5B0000007F0051);
            v80 = v31.intern();
            v33 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 88253, v33);
            if (CNN.j == 0) {
                // goto LABEL_59;
            }
        }
        CNN.j[0] = v80;
        if (((int)(NativeSupport.raw(88255, v79))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x6E00600006006B);
            v79 = v35.intern();
            v37 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 88255, v37);
        }
        CNN.j[1] = v79;
        if (((int)(NativeSupport.raw(88256, v78))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x2B00790050002C);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 88256, v40);
        }
        CNN.j[2] = v78;
        CNN.j[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(88258, v77))) != 0) {
            if (CNN.k == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v77 = v41.intern();
            v43 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 88258, v43);
            if (CNN.k == 0) {
                // goto LABEL_59;
            }
        }
        CNN.k[3] = v77;
        if (((int)(NativeSupport.raw(88260, v76))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x17001500100045);
            v76 = v44.intern();
            v46 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 88260, v46);
        }
        CNN.j[4] = v76;
        CNN.j[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(88261, v75))) != 0) {
            if (CNN.k != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            v75 = v47.intern();
            v49 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 88261, v49);
            if (CNN.k != 0) {
                // label LABEL_36:
                CNN.k[5] = v75;
                if (((int)(NativeSupport.raw(88263, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v74 = v50.intern();
                    v52 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 88263, v52);
                }
                CNN.j[6] = v74;
                if (((int)(NativeSupport.raw(88265, v73))) != 0) {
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
                    v53 = NativeSupport.newString(stack);
                    v73 = v53.intern();
                    v55 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 88265, v55);
                }
                CNN.j[7] = v73;
                if (((int)(NativeSupport.raw(88268, v72))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v72 = v56.intern();
                    v58 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 88268, v58);
                }
                CNN.j[8] = v72;
                if (((int)(NativeSupport.raw(88270, v71))) != 0) {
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
                    v59 = NativeSupport.newString(stack);
                    v71 = v59.intern();
                    v61 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 88270, v61);
                }
                CNN.j[9] = v71;
                if (((int)(NativeSupport.raw(88271, v70))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v70 = v62.intern();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 88271, v64);
                }
                CNN.j[10] = v70;
                if (((int)(NativeSupport.raw(88273, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v69 = v65.intern();
                    v67 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 88273, v67);
                }
                CNN.j[11] = v69;
                return;
            }
        }
        // label LABEL_59:
    }

    // native EA: 0x46ef37926870  ((JJ)Ljava/lang/Class;)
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

        v53 = CNN.a(arg0);
        v54 = v53;
        if (CNN.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CNN.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CNN.j[0] == 0) || (v15 = CNN.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CNN.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CNN.class == 0) {
            // goto LABEL_41;
        }
        if (CNN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CNN.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CNN.class, CNN.k);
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
        if (CNN.class == 0) {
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
        if (CNN.class == 0) {
            // goto LABEL_41;
        }
        if (CNN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CNN.class, CNN.j);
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

    // native EA: 0x46ef37927050  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef379274d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CNN.class == 0) {
            // goto LABEL_4;
        }
        if (CNN.a == 0) {
            // goto LABEL_4;
        }
        v30 = CNN.a(arg0);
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
                if (CNN.class == 0) {
                    // goto LABEL_4;
                }
                if (CNN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CNN.b(v30);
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

    // native EA: 0x46ef379278b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CNN.class == 0) {
            // goto LABEL_4;
        }
        if (CNN.a == 0) {
            // goto LABEL_4;
        }
        v150 = CNN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNN.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CNN.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CNN.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CNN.j[0] != 0) {
            v16 = CNN.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CNN.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CNN.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CNN.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CNN.k[0] != 0) {
                        v150 = CNN.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CNN.k[0] != 0) {
                            v150 = CNN.k[0].substring(v151);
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
                            if (CNN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CNN.b(v150);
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
                            if (CNN.k[0] != 0) {
                                v150 = CNN.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CNN.k[0] != 0) {
                                    v150 = CNN.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CNN.k[0] != 0) {
                                        v150 = CNN.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CNN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CNN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CNN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CNN.j == 0) {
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
                                                if (CNN.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CNN.j[(int)v151] = v124;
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
                                                        if (CNN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CNN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CNN.b(v150);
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
                                            if (CNN.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNN.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(88269, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 88269, v94);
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
                                                if (((int)(NativeSupport.raw(88272, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 88272, v148);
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
                                            if (CNN.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNN.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CNN.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CNN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CNN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CNN.b(&0x1A54C590EC5D4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CNN.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CNN.class == 0) {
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
        v108 = CNN.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CNN.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CNN.j[0].getKey();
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

    // native EA: 0x46ef37929890  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3792a010  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CNN.class == 0) {
            // goto LABEL_4;
        }
        if (CNN.a == 0) {
            // goto LABEL_4;
        }
        v37 = CNN.a(arg0);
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
                if (CNN.class == 0) {
                    // goto LABEL_4;
                }
                if (CNN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CNN.b(v37);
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

    // native EA: 0x46ef3792a470  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CNN.class == 0) {
            // goto LABEL_4;
        }
        if (CNN.a == 0) {
            // goto LABEL_4;
        }
        v315 = CNN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNN.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CNN.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CNN.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CNN.j[0] == 0) || (v16 = CNN.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CNN.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CNN.j[0] != 0) {
                v315 = CNN.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (CNN.class == 0) {
            // goto LABEL_4;
        }
        if (CNN.b == 0) {
            // goto LABEL_4;
        }
        v315 = CNN.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (CNN.class == 0) {
                    // goto LABEL_4;
                }
                if (CNN.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CNN.b(v315);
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
        if (CNN.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CNN.a == 0) {
                // goto LABEL_4;
            }
            v315 = CNN.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(88274, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 88274, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CNN.b(&0x1A54C590EC5D4);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (CNN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNN.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CNN.b(v315);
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
                        if (CNN.j == 0) {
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
                        if (CNN.j == 0) {
                            // goto LABEL_289;
                        }
                        CNN.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(88275, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 88275, v172);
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
                        if (((int)(NativeSupport.raw(88276, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 88276, v197);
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
                        if (CNN.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNN.j[0].getName();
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
                        if (CNN.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNN.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(88278, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 88278, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (CNN.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CNN.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CNN.b(&0x1A54C590EC5D4);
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
            if (CNN.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3792d990  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
            if ((((int)v138) != 112) && (((int)v138) != 119)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 228) || (((int)v138) == 204)) {
            // label LABEL_11:
            if (CNN.class == 0) {
                // goto LABEL_22;
            }
            if (CNN.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CNN.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CNN.class, CNN.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CNN.j == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CNN.class, CNN.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CNN.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CNN.class, CNN.a, arg4);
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
                        case 228:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 204:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 112:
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
        if (CNN.class == 0) {
            // goto LABEL_22;
        }
        if (CNN.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CNN.class, CNN.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CNN.j == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CNN.class, CNN.j);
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
        if (CNN.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CNN.class, CNN.a, arg4);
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
                                if (v138 == 89) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 88) {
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
        if (((int)(NativeSupport.raw(88279, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 88279, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(88280, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 88280, v110);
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
        if (((int)(NativeSupport.raw(88281, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 88281, v113);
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

    // native EA: 0x46ef3792f7b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CNN.a(arg0);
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

    // native EA: 0x46ef3792fe30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CNN.class == 0) {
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
        if (CNN.class == 0) {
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
        if (((int)(NativeSupport.raw(88282, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4E0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 88282, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(88283, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 88283, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(88284, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 88284, v79);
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
            super.<init>(v86, CNN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37930ff0  (()V)
    // lift confidence: low
    private static void _95cdc666452e9e203c04abd5fa7132dc() {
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
            long v102;
            long v103;
            long v105;
            long v114;
            int v116;
            long v119;
            int v120;
            int v127;
            long v128;
            long v130;
            int v132;
            long v133;
            int v138;
            long v145;
            long v152;
            long v157;
            long v158;
            long v160;
            long v165;
            long v166;
            long v168;
            long v172;
            long v176;
            int v177;
            long v185;
            int v188;
            int v189;
            long v199;
            long v204;
            long v206;
            long v207;
            long v209;
            long v223;
            long v224;
            long v226;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            int v262;
            int v264;
            long v266;
            int v267;
            long v269;
            int v270;
            long v272;
            int v273;
            long v275;
            int v276;
            int v278;
            int v282;
            long v283;
            int v284;
            long v285;
            int v286;
            long v287;
            int v288;
            long v289;
            int v290;
            long v291;
            int v292;
            long v293;
            int v294;
            long v295;
            int v296;
            long v297;
            int v298;
            long v310;
            long v317;
            long v319;
            long v321;
            long v322;
            long v324;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            int v348;
            int v352;
            long v361;
            long v368;
            long v369;
            long v370;
            long v371;
            long v374;
            long v375;
            long v376;
            long v378;
            long v379;
            long v380;
            long v381;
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
            int v472;
            int v475;
            Object[] v476 = new Object[2];
            Object[] v478 = new Object[2];
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[4];
            Object[] v484 = new Object[4];
            Object[] v485 = new Object[6];
            Object[] v486 = new Object[16];
            Object[] v488 = new Object[12];
            Object[] v489 = new Object[47];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v368 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v368 == 0) {
            // goto LABEL_374;
        }
        v368 = v368.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Vv == 0) {
            // goto LABEL_4;
        }
        v368 = odd.Vv(v368);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNN.class == 0) {
            // goto LABEL_4;
        }
        if (CNN.a == 0) {
            // goto LABEL_4;
        }
        CNN.a = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 12;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v368 = new Object[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (CNN.j == 0) {
            // goto LABEL_4;
        }
        CNN.j = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 12;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v368 = new String[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (CNN.k == 0) {
            // goto LABEL_4;
        }
        CNN.k = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNN.a == 0) {
            // goto LABEL_4;
        }
        CNN.a();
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
        v370.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_374;
        }
        super.<init>(v370);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNN.class == 0) {
            // goto LABEL_4;
        }
        if (CNN.e == 0) {
            // goto LABEL_4;
        }
        CNN.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNN.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CNN.a ^ 0x70AB078CECD6;
        if (((int)(NativeSupport.raw(88291, v406))) != 0) {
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
            v406 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v406);
            v31 = sub_46EF4360ED20(env, 88291, v51);
        }
        v368 = Cipher.getInstance(v31);
        v369 = (int)(((int)(v368 >>> 32)) >>> 32);
        v369 = 2;
        if (((int)(NativeSupport.raw(88292, v405))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v405 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v405);
            v36 = sub_46EF4360ED20(env, 88292, v54);
        }
        v370.m256i_i64[0] = v36;
        v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
        v370.m256i_i32[2] = 8;
        v40 = new byte[8];
        v370.m256i_i64[1] = v40;
        if (v40 != 0) {
            v370.m256i_i64[2] = v40;
            v370.m256i_i32[6] = 0;
            v42 = HIBYTE(CNN.a);
            v371 = (int)(((int)(v42 >>> 32)) >>> 32);
            v380 = (byte)v42;
            v371 = (byte)v42;
            if ((v370.m256i_i32[6] >= v40.length) || (v370.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v370.m256i_u32[6], 1, v371);
            do {
                v370.m256i_i64[2] = v370.m256i_i64[1];
                v370.m256i_i32[6] = 1;
                v371 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v370.m256i_i64[1] == 0) {
                    // goto LABEL_374;
                }
                v58 = v370.m256i_i64[1].length;
                if ((v370.m256i_i32[6] >= v58) || (v370.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                if (0 >= 0xFF) {
                    v475 = *v370.m256i_i8;
                    *v370.m256i_i8 = v475;
                } else {
                    v56 = 0 + 1;
                }
                v370.m256i_i32[4] = ++v46;
                v370.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = new DESKeySpec();
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
            v370.m256i_i64[1] = v370.m256i_i64[3];
            v370.m256i_i64[2] = v370.m256i_i64[3];
            v370.m256i_i64[3] = v370.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[0] == 0) {
                // goto LABEL_374;
            }
            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v370.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = v65;
            v370.m256i_i32[6] = 8;
            v370.m256i_i64[3] = new byte[8];
            if (v370.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v368 == 0) {
                // goto LABEL_374;
            }
            v368.init(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = 7;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v368];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v368 = 0;
            if (((int)(NativeSupport.raw(88293, v404))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v404 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v404);
                v74 = sub_46EF4360ED20(env, 88293, v77);
            }
            v368 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v374 = v56;
            v90 = (-1) + 1;
            v369 = (-1) + 1;
            v91 = (int)(((int)(v369 >>> 32)) >>> 32);
            v370.m256i_i32[2] = 16;
            v91 = (16 + (-1)) + 1;
            v370.m256i_i64[0] = v91;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_374;
            }
            v368 = v74.substring(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v376 = v374;
                v395 = 0;
                v378 = v368;
                v369 = -1;
                if (((int)(NativeSupport.raw(88297, v402))) != 0) {
                } else {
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
                    v402 = v103.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v105 = NewGlobalRef(v402);
                    v102 = sub_46EF4360ED20(env, 88297, v105);
                }
                v370.m256i_i64[0] = v102;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.getBytes(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = v369;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.doFinal(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CNN.class == 0) {
                    // goto LABEL_4;
                }
                if (CNN.a == 0) {
                    // goto LABEL_4;
                }
                v369 = CNN.a(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v369 == 0) {
                    // goto LABEL_374;
                }
                v369 = v369.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v376) >= 0xFF) {
                    v114 = v369;
                } else {
                    v116 = v376 + 1;
                }
                v379 = v116;
                v370.m256i_i32[0] = v395;
                v370.m256i_i64[0] = v369;
                if (((int)v114) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_374;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v368 = v90 + 16;
                v369 = __PAIR64__((int)(v368 >>> 32), v378);
                if ((v90 + 16) < ((int)v378)) {
                    v369 = v90 + 16;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_374;
                    }
                    v368 = v74.charAt(v369);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v138 = v395 + 1;
                    v82 = v379 + 1;
                    v85 = v395 + 1;
                    if (((int)v379) == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(88295, v403))) != 0) {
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
                    v128 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v403 = v128.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v130 = NewGlobalRef(v403);
                    v119 = sub_46EF4360ED20(env, 88295, v130);
                }
                v368 = sub_46EF4360F510(env, v119);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v374 = v379;
                v132 = (-1) + 1;
                v369 = v132;
                v133 = (int)(((int)(v369 >>> 32)) >>> 32);
                v370.m256i_i32[2] = 32;
                v133 = 32 + v132;
                v370.m256i_i64[0] = v133;
                if (v119 == 0) {
                    // goto LABEL_374;
                }
                v368 = v119.substring(v369);
                v95 = v395 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v374 == 0) {
                // goto LABEL_374;
            }
            v374[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = v90 + 16;
            v120 = v90 + 16;
            v369 = __PAIR64__((int)(v368 >>> 32), v378);
            if ((v90 + 16) < ((int)v378)) {
                v369 = v120;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v368 = v368.charAt(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v379) == 255) {
                } else {
                    v127 = v379 + 1;
                }
                // goto LABEL_146;
            }
            CNN.b = v374;
            v145 = new ConcurrentHashMap();
            if (v145 != 0) {
                if (v145 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CNN.class == 0) {
                    // goto LABEL_4;
                }
                if (CNN.c == 0) {
                    // goto LABEL_4;
                }
                CNN.c = v145;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v152 = new HashMap();
                if (v152 == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v152 == 0) {
                    // goto LABEL_374;
                }
                super.<init>(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CNN.class == 0) {
                    // goto LABEL_4;
                }
                if (CNN.h == 0) {
                    // goto LABEL_4;
                }
                CNN.h = v152;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(88298, v401))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v158 = NativeSupport.newString(stack);
                    v401 = v158.intern();
                    v160 = NewGlobalRef(v401);
                    v157 = sub_46EF4360ED20(env, 88298, v160);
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
                v368 = Cipher.getInstance(v157);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v369 = (int)(((int)(v368 >>> 32)) >>> 32);
                v369 = 2;
                if (((int)(NativeSupport.raw(88300, v400))) == 0) {
                    __rdtsc();
                    v166 = NativeSupport.newString(&4522052);
                    v400 = v166.intern();
                    v168 = NewGlobalRef(v400);
                    v165 = sub_46EF4360ED20(env, 88300, v168);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v370.m256i_i64[0] = v165;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i32[2] = 8;
                v172 = new byte[8];
                v370.m256i_i64[1] = v172;
                if (v172 == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[2] = v172;
                v370.m256i_i32[6] = 0;
                v371 = __PAIR64__((int)(v42 >>> 32), v380);
                if ((v370.m256i_i32[6] < v172.length) && (v370.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v172, v370.m256i_u32[6], 1, v371);
                    do {
                        v370.m256i_i64[2] = v370.m256i_i64[1];
                        v375 = 1;
                        v370.m256i_i32[6] = 1;
                        v185 = ((long)(v30 << 8)) >> 56;
                        v371 = (int)(((int)(v185 >>> 32)) >>> 32);
                        v371 = (byte)v185;
                        if (v370.m256i_i64[1] == 0) {
                            // goto LABEL_374;
                        }
                        v188 = v370.m256i_i64[1].length;
                        if ((v370.m256i_i32[6] >= v188) || (v370.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                        if (v379 >= 0xFF) {
                            v472 = *v370.m256i_i8;
                            *v370.m256i_i8 = v472;
                        } else {
                            v189 = v379 + 1;
                        }
                        v177 = v375 + 1;
                        v370.m256i_i32[4] = v375 + 1;
                        v370.m256i_i32[6] = 8;
                        v176 = 8 + 8;
                        v375 = v189;
                    } while (v176 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v370.m256i_i64[2] = new DESKeySpec();
                    if (v370.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
                    v370.m256i_i64[1] = v370.m256i_i64[3];
                    v370.m256i_i64[2] = v370.m256i_i64[3];
                    v370.m256i_i64[3] = v370.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v370.m256i_i64[2] != 0) {
                        super.<init>(v370.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v370.m256i_i64[0] != 0) {
                            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v199 = new IvParameterSpec();
                            v370.m256i_i64[1] = v199;
                            if (v199 == 0) {
                                // goto LABEL_4;
                            }
                            v370.m256i_i64[2] = v199;
                            v370.m256i_i32[6] = 8;
                            v370.m256i_i64[3] = new byte[8];
                            if (v370.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v370.m256i_i64[2] != 0) {
                                super.<init>(v370.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v368 != 0) {
                                    v368.init(v369);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 8;
                                    v204 = new long[8];
                                    if (v204 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 0;
                                    if (((int)(NativeSupport.raw(88301, v399))) != 0) {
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
                                    v207 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v399 = v207.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v209 = NewGlobalRef(v399);
                                    v206 = sub_46EF4360ED20(env, 88301, v209);
                                    // label LABEL_232:
                                    v368 = sub_46EF4360F510(env, v206);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v369 = 0;
                                    v370.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v381 = v368;
                                    v375 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v206 != 0) {
                                        v368 = v206.substring(v369);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(88302, v398))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v398 = v224.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v226 = NewGlobalRef(v398);
                                        v223 = sub_46EF4360ED20(env, 88302, v226);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v368 != 0) {
                                            v368 = v368.getBytes(v223);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v369 = 0;
                                            v370.m256i_i64[0] = v368;
                                            v370.m256i_i32[2] = 0;
                                            if (v368 != 0) {
                                                if ((v370.m256i_i32[2] < v368.length) && (v370.m256i_i32[2] >= 0)) {
                                                    v230 = GetPrimitiveArrayCritical(v368, 0);
                                                    v370.m256i_i32[0] = *(v230 + v370.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v368, v230, 2);
                                                    v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                    v370.m256i_i64[1] = v368;
                                                    v370.m256i_i32[4] = 1;
                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                        v232 = GetPrimitiveArrayCritical(v368, 0);
                                                        v370.m256i_i32[2] = *(v232 + v370.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v368, v232, 2);
                                                        v370.m256i_i64[2] = 2;
                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                        v370.m256i_i64[1] = v368;
                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                            v234 = GetPrimitiveArrayCritical(v368, 0);
                                                            v370.m256i_i32[2] = *(v234 + v370.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v368, v234, 2);
                                                            v370.m256i_i64[2] = 3;
                                                            v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                            v370.m256i_i64[1] = v368;
                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                v236 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v236 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v236, 2);
                                                                v370.m256i_i64[2] = 4;
                                                                v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                v370.m256i_i64[1] = v368;
                                                                if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                    v238 = GetPrimitiveArrayCritical(v368, 0);
                                                                    v370.m256i_i32[2] = *(v238 + v370.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v368, v238, 2);
                                                                    v370.m256i_i64[2] = 5;
                                                                    v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                    v370.m256i_i64[1] = v368;
                                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                        v240 = GetPrimitiveArrayCritical(v368, 0);
                                                                        v370.m256i_i32[2] = *(v240 + v370.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v368, v240, 2);
                                                                        v370.m256i_i64[2] = 6;
                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                        v370.m256i_i64[1] = v368;
                                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                            v242 = GetPrimitiveArrayCritical(v368, 0);
                                                                            v370.m256i_i32[2] = *(v242 + v370.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v368, v242, 2);
                                                                            v370.m256i_i64[2] = 7;
                                                                            v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                            v370.m256i_i64[1] = v368;
                                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                                v244 = GetPrimitiveArrayCritical(v368, 0);
                                                                                v370.m256i_i32[2] = *(v244 + v370.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v368, v244, 2);
                                                                                v370.m256i_i64[0] = v370.m256i_u8[8];
                                                                                v370.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                v370.m256i_i32[2] = 8;
                                                                                v246 = new byte[8];
                                                                                v370.m256i_i64[1] = v246;
                                                                                if (v246 != 0) {
                                                                                    v394 = 0 + 1;
                                                                                    while (1) {
                                                                                        v380 = v375;
                                                                                        v381 = v381;
                                                                                        v370.m256i_i64[2] = v246;
                                                                                        v370.m256i_i32[6] = 0;
                                                                                        v371 = (int)(SHIBYTE(v370.m256i_i64[1]));
                                                                                        if (v370.m256i_i32[6] >= v246.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v246, v370.m256i_u32[6], 1, v371, String.class);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v371 = (int)(SBYTE6(v370.m256i_i64[1]));
                                                                                        v262 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v262) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 2;
                                                                                        v371 = (int)(SBYTE5(v370.m256i_i64[1]));
                                                                                        v264 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v264) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 3;
                                                                                        v266 = (int)(v370.m256i_i64[1] >>> 32);
                                                                                        v266 = SBYTE4(v370.m256i_i64[1]);
                                                                                        v267 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v267) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v266);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 4;
                                                                                        v269 = v370.m256i_i64[1] >> 24;
                                                                                        v269 = SBYTE3(v370.m256i_i64[1]);
                                                                                        v270 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v270) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v269);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 5;
                                                                                        v272 = v370.m256i_i64[1] >> 16;
                                                                                        v272 = SBYTE2(v370.m256i_i64[1]);
                                                                                        v273 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v273) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v272);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 6;
                                                                                        v275 = v370.m256i_i64[1] >> 8;
                                                                                        v275 = SBYTE1(v370.m256i_i64[1]);
                                                                                        v276 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v276) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v275);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 7;
                                                                                        v371 = (int)(((int)(v370.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v371 = (byte)v370.m256i_i64[1];
                                                                                        v278 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v278) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v370.m256i_i64[1] = v370.m256i_i64[1].doFinal(v370.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v370.m256i_i32[4] = 0;
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v282 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[4] >= v282) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v283 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[2] = *(v283 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v283, 2);
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u32[2]) << 56;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v284 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v284) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v285 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v285 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v285, 2);
                                                                                        v370.m256i_i64[3] = 2;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 48;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v286 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v286) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v287 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v287 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v287, 2);
                                                                                        v370.m256i_i64[3] = 3;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 40;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v288 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v288) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v289 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v289 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v289, 2);
                                                                                        v370.m256i_i64[3] = 4;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 32;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v290 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v290) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v291 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v291 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v291, 2);
                                                                                        v370.m256i_i64[3] = 5;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i32[4] << 24);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v292 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v292) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v293 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v293 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v293, 2);
                                                                                        v370.m256i_i64[3] = 6;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16] << 16;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v294 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v294) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v295 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v295 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v295, 2);
                                                                                        v370.m256i_i64[3] = 7;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i16[8] << 8);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v296 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v296) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v297 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v297 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v297, 2);
                                                                                        v370.m256i_i64[3] = 255;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16];
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        if (v375 >= 0xFF) {
                                                                                        } else {
                                                                                            v298 = v375 + 1;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] != 0) {
                                                                                            if (v204 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v369) >= v204.length) || (((int)v369) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v369, 1, v370.m256i_i64[0], Cipher.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) < ((int)v381)) {
                                                                                                if (v298 == 255) {
                                                                                                } else {
                                                                                                    v348 = v298 + 1;
                                                                                                }
                                                                                                v369 = v380;
                                                                                                v352 = v380 + 8;
                                                                                                v370.m256i_i32[0] = v380 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(88304, v397))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v317 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v397 = v317.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v319 = NewGlobalRef(v397);
                                                                                                v310 = sub_46EF4360ED20(env, 88304, v319);
                                                                                            }
                                                                                            v368 = sub_46EF4360F510(env, v310);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v368 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v310) >= v368.length) || (((int)v310) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v310, 1, v370.m256i_i64[0], String.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) >= ((int)v381)) {
                                                                                                CNN.f = v204;
                                                                                                v361 = new ConcurrentHashMap();
                                                                                                if (v361 != 0) {
                                                                                                    if (v361 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    CNN.g = v361;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v298 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v298;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v376 = 0;
                                                                                        v381 = v381;
                                                                                        v369 = v380;
                                                                                        v378 = v380 + 8;
                                                                                        v370.m256i_i32[0] = v380 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v206 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v206.substring(v369);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(88305, v396))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v322 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v396 = v322.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v324 = NewGlobalRef(v396);
                                                                                            v321 = sub_46EF4360ED20(env, 88305, v324);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v368.getBytes(v321);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v369 = v394;
                                                                                        v370.m256i_i64[0] = v368;
                                                                                        v370.m256i_i32[2] = 0;
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v327 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[0] = *(v327 + v370.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v327, 2);
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i32[4] = 1;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v329 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v329 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v329, 2);
                                                                                        v370.m256i_i64[2] = 2;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v331 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v331 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v331, 2);
                                                                                        v370.m256i_i64[2] = 3;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v333 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v333, 2);
                                                                                        v370.m256i_i64[2] = 4;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v335 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v335, 2);
                                                                                        v370.m256i_i64[2] = 5;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v337 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v337, 2);
                                                                                        v370.m256i_i64[2] = 6;
                                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v339 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v339, 2);
                                                                                        v370.m256i_i64[2] = 7;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if ((v370.m256i_i32[4] >= v368.length) || (v370.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v341 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v341 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v341, 2);
                                                                                        *v370.m256i_i8 = v370.m256i_u8[8] | ((int)v370.m256i_u64[0]);
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        v370.m256i_i32[2] = 8;
                                                                                        v370.m256i_i64[1] = new byte[8];
                                                                                        v394 = v394 + 1;
                                                                                        if (v370.m256i_i64[1] == 0) {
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
