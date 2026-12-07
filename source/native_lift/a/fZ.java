package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/fZ
public class fZ {

    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public fZ() {
        // non-native constructor; body in original jar
    }

    public static i9 M(i9 arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static CNH S(i9 arg0, i9 arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef38f637f0  ((La/bf;La/wX;La/i9;)Ljava/util/List;)
    // lift confidence: low
    public static List r(bf arg0, wX arg1, i9 arg2) {
        // assembly fallback; JNI calls observed: AllocObject x4, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x4, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x2, ExceptionCheck x281, ExceptionClear x29, ExceptionOccurred x71, GetArrayLength x3, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x65, IsInstanceOf x27, NewGlobalRef x28, NewObjectArray x110, NewStringUTF x56, PopLocalFrame x2, SetObjectArrayElement x
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    public static boolean f(i9 arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef38f74980  (([Ljava/lang/Object;)La/CNH;)
    // lift confidence: low
    private static CNH p(Object[] arg0) {
            byte v7;
            long v10;
            byte v16;
            long v21;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v37;
            long v38;
            long v40;
            long v43;
            long v45;
            long v46;
            long v53;
            long v55;
            long v59;
            long v63;
            long v66;
            long v69;
            long v71;
            long v77;
            long v80;
            long v86;
            long v87;
            long v91;
            byte v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v108;
            long v113;
            long v114;
            long v118;
            long v120;
            long v126;
            long v131;
            long v140;
            long v142;
            long v146;
            long v148;
            long v154;
            long v155;
            long v159;
            long v161;
            long v167;
            long v173;
            long v183;
            long v185;
            long v189;
            long v193;
            long v198;
            long v199;
            long v203;
            long v205;
            long v211;
            long v217;
            long v225;
            long v227;
            long v231;
            long v233;
            long v238;
            long v239;
            long v243;
            long v245;
            long v251;
            long v256;
            long v265;
            long v267;
            long v271;
            long v274;
            long v279;
            long v280;
            long v284;
            long v286;
            long v292;
            long v298;
            long v308;
            long v310;
            long v315;
            long v317;
            long v323;
            long v331;
            long v339;
            long v342;
            long v344;
            long v350;
            long v352;
            long v358;
            long v359;
            long v364;
            long v365;
            long v367;
            long v369;
            long v376;
            long v381;
            long v387;
            long v390;
            long v392;
            long v398;
            long v400;
            long v402;
            long v409;
            long v411;
            long v415;
            long v419;
            long v422;
            long v425;
            long v427;
            long v433;
            long v435;
            long v437;
            long v443;
            long v444;
            long v448;
            long v449;
            long v453;
            long v455;
            long v462;
            long v467;
            long v470;
            long v478;
            long v480;
            long v486;
            long v489;
            long v492;
            long v498;
            long v502;
            long v505;
            long v514;
            long v516;
            long v520;
            long v521;
            long v525;
            long v526;
            long v531;
            long v532;
            long v539;
            long v541;
            long v542;
            long v548;
            long v550;
            long v555;
            long v559;
            long v561;
            long v564;
            long v566;
            long v572;
            long v574;
            long v575;
            long v581;
            long v582;
            long v587;
            long v590;
            long v592;
            long v595;
            long v599;
            long v603;
            long v609;
            long v612;
            long v614;
            long v620;
            long v623;
            long v629;
            long v630;
            long v631;
            long v638;
            long v640;
            long v647;
            long v649;
            long v652;
            long v658;
            long v660;
            long v663;
            long v665;
            long v671;
            long v675;
            long v681;
            long v682;
            long v686;
            long v688;
            long v689;
            byte v690;
            long v737;
            long v739;
            long v746;
            long v751;
            long v759;
            long v761;
            long v767;
            long v769;
            long v774;
            long v775;
            long v780;
            long v797;
            long v803;
            long v805;
            long v807;
            long v812;
            long v813;
            long v814;
            long v815;
            long v816;

        if (arg0 == 0) {
            // goto LABEL_632;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_633;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_28;
        }
        if (arg0[0] == 0) {
            // label LABEL_632:
            // label LABEL_633:
            return null;
        }
        v10 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v16 = arg0[1] instanceof i9;
        if (v16 == 0) {
            // label LABEL_28:
            // goto LABEL_633;
        }
        v21 = v10 ^ fZ.a;
        if (((int)(NativeSupport.raw(52570, v812))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_32;
            }
            if (lookup == 0) {
                // goto LABEL_32;
            }
            v40 = Object.lookup();
            // goto LABEL_32;
            v45 = env;
            if (Class.class == 0) {
                // goto LABEL_300;
            }
            v46 = NativeSupport.raw(a1, 3, Class.class, 0);
            v45 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v45 = env;
            if (String.class == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, v46, 1, String.class);
            v45 = env;
            if (MethodType.class == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, v46, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_32;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            // goto LABEL_32;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_32;
            }
            v55 = env;
            if (self.findStatic == 0) {
                // goto LABEL_301;
            }
            v780 = NativeSupport.raw(a1, aBxes);
            v813 = v40.findStatic();
            // goto LABEL_32;
            v45 = env;
            if (Class.class == 0) {
                // goto LABEL_300;
            }
            v59 = NativeSupport.raw(a1, 2, Class.class, 0, v780, v53, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_32;
            }
            v63 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_302;
            }
            v66 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v59[0] = v66;
            v59[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_32;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            v45 = env;
            if (Object.class == 0) {
                // goto LABEL_300;
            }
            v71 = NativeSupport.raw(a1, 3, Object.class, 0, v59);
            v71[0] = v40;
            v71[1] = "\u00dc";
            v71[2] = v69;
            if (InternalUtil.class == 0) {
                // goto LABEL_32;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_32;
            }
            v812 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_32;
            }
            v812 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            v77 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52570, v77);
        }
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_370;
        }
        v24 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_345;
        }
        if (Long.class == 0) {
            // goto LABEL_345;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_345;
        }
        v30 = Long.valueOf();
        v24[0] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_32;
        }
        v31 = Long.valueOf();
        v24[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_32;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_345;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_345;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_345;
        }
        v35 = InternalUtil.invokeSpread();
        v37 = env;
        if (NativeSupport.hasException()) {
            v38 = NativeSupport.raw(a1);
            // goto LABEL_33;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_32;
        }
        if (((int)(NativeSupport.raw(52573, v812))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_32;
            }
            if (lookup == 0) {
                // goto LABEL_32;
            }
            v315 = Object.lookup();
            // goto LABEL_32;
            v45 = env;
            if (Class.class == 0) {
                // goto LABEL_300;
            }
            v317 = NativeSupport.raw(a1, 3, Class.class, 0);
            v45 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, v317, 0, MethodHandles.Lookup.class);
            v45 = env;
            if (String.class == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, v317, 1, String.class);
            v45 = env;
            if (MethodType.class == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, v317, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_32;
            }
            v323 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            // goto LABEL_32;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_32;
            }
            v55 = env;
            NativeSupport.raw(a1, aBxes);
            v315.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            if (Boolean.class == 0) {
                // goto LABEL_32;
            }
            v63 = env;
            v814 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v45 = env;
            v331 = NativeSupport.raw(a1, 4, Class.class, 0);
            v45 = env;
            NativeSupport.raw(a1, v331, 0, Object.class);
            v331[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_32;
            }
            v63 = env;
            v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v331[2] = v339;
            v331[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_32;
            }
            v342 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            v45 = env;
            v344 = NativeSupport.raw(a1, 3, Object.class, 0, v331, v323);
            v344[0] = v315;
            v344[1] = "\u00cb";
            v344[2] = v342;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v350 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52573, v350);
            // goto LABEL_62;
            // label LABEL_32:
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_33;
            // goto LABEL_300;
            // goto LABEL_302;
            // label LABEL_300:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_33;
            // label LABEL_302:
            v38 = NativeSupport.raw(a1);
            // label LABEL_33:
            v43 = env;
            if ((NativeSupport.raw(a1, v38, Pl.class)) == 0) {
                // goto LABEL_543;
            }
            // goto LABEL_373;
            // label LABEL_542:
            NativeSupport.raw(a1);
            // label LABEL_543:
            Throw(v38);
            return null;
            // label LABEL_301:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_33;
        }
        // label LABEL_62:
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_370;
        }
        v80 = NativeSupport.raw(a1, 4, Object.class, 0, v24);
        v80[0] = arg0[1];
        v80[1] = v35;
        if (Long.class == 0) {
            // goto LABEL_345;
        }
        if (Long.class == 0) {
            // goto LABEL_345;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_345;
        }
        v86 = Long.valueOf();
        v80[2] = v86;
        if (NativeSupport.hasException()) {
            // goto LABEL_32;
        }
        v87 = Long.valueOf();
        v80[3] = v87;
        if (NativeSupport.hasException()) {
            // goto LABEL_32;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_345;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_345;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_345;
        }
        v91 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_32;
        }
        if (Boolean.class == 0) {
            // goto LABEL_345;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_345;
        }
        v93 = v91.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_32;
        }
        if (v93 == 0) {
            if (((int)(NativeSupport.raw(52575, v812))) != 0) {
                // goto LABEL_304;
            }
            // label LABEL_345:
            v365 = NativeSupport.exceptionOccurred();
            // goto LABEL_371;
            v23 = env;
            v402 = NativeSupport.raw(a1, 3, Class.class, 0);
            v23 = env;
            NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
            v23 = env;
            NativeSupport.raw(a1, v402, 1, String.class);
            v23 = env;
            NativeSupport.raw(a1, v402, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_345;
            }
            v409 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            // goto LABEL_345;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_345;
            }
            v411 = env;
            if (self.findStatic != 0) {
                v797 = NativeSupport.raw(a1, aBxes);
                v400.findStatic();
                // goto LABEL_345;
                v23 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v415 = NativeSupport.raw(a1, 2, Class.class, 0, v797, v409, MethodHandles.Lookup.class, v812);
                if (Long.class == 0) {
                    // goto LABEL_345;
                }
                v419 = env;
                v422 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v415[0] = v422;
                v415[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_345;
                }
                v425 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_345;
                }
                v23 = env;
                v427 = NativeSupport.raw(a1, 3, Object.class, 0, v415);
                v427[0] = v400;
                v427[1] = "\u00dc";
                v427[2] = v425;
                v812 = InternalUtil.invokeMethodHandle();
                v812 = InternalUtil.spreadOf();
                v433 = NewGlobalRef(v812);
                v812 = sub_46EF4360ED20(a1, 52575, v433);
                // label LABEL_304:
                v23 = env;
                v352 = NativeSupport.raw(a1, 2, Object.class, 0);
                v358 = Long.valueOf();
                v352[0] = v358;
                v359 = Long.valueOf();
                v352[1] = v359;
                InternalUtil.invokeSpread();
                v364 = env;
                if (NativeSupport.hasException()) {
                    v365 = NativeSupport.raw(a1);
                    // goto LABEL_371;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // goto LABEL_345;
                // goto LABEL_370;
                // goto LABEL_345;
                // goto LABEL_370;
                v365 = NativeSupport.raw(a1);
            } else {
                v365 = NativeSupport.raw(a1);
            }
            // label LABEL_371:
            v435 = env;
            if ((NativeSupport.raw(a1, v365, Pl.class)) != 0) {
                // label LABEL_373:
                if (((int)(NativeSupport.raw(52579, v812))) == 0) {
                    v453 = Object.lookup();
                    return null;
                    v455 = new Class[3];
                    v455[0] = MethodHandles.Lookup.class;
                    v455[1] = String.class;
                    v455[2] = MethodType.class;
                    v462 = MethodType.methodType();
                    return null;
                    v453.findStatic();
                    return null;
                    v467 = new Class[3];
                    v470 = env;
                    NativeSupport.raw(a1, v467, 0, Object.class);
                    v467[1] = Long.TYPE;
                    v467[2] = Long.TYPE;
                    v478 = MethodType.methodType();
                    v480 = new Object[3];
                    v480[0] = v453;
                    v480[1] = "\u00cf";
                    v480[2] = v478;
                    v812 = InternalUtil.invokeMethodHandle();
                    v812 = InternalUtil.spreadOf();
                    v486 = NewGlobalRef(v812);
                    v812 = sub_46EF4360ED20(a1, 52579, v486);
                }
                v437 = new Object[3];
                v437[0] = v365;
                v443 = Long.valueOf();
                v437[1] = v443;
                v444 = Long.valueOf();
                v437[2] = v444;
                v448 = InternalUtil.invokeSpread();
                if (v448 != 0) {
                    // label LABEL_384:
                    v449 = env;
                    // label LABEL_638:
                    NativeSupport.raw(a1, v448);
                    return null;
                }
                // goto LABEL_632;
                return null;
            }
            // goto LABEL_637;
            // label LABEL_636:
            NativeSupport.raw(a1);
            // goto LABEL_637;
            // label LABEL_370:
            v365 = NativeSupport.raw(a1);
            // goto LABEL_371;
        }
        if (((int)(NativeSupport.raw(52581, v812))) == 0) {
            v367 = Object.lookup();
            return null;
            v369 = new Class[3];
            v369[0] = MethodHandles.Lookup.class;
            v369[1] = String.class;
            v369[2] = MethodType.class;
            v376 = MethodType.methodType();
            return null;
            v813 = v367.findStatic();
            return null;
            v381 = new Class[2];
            v387 = GetStaticObjectField(Long.class);
            v381[0] = v387;
            v381[1] = Long.TYPE;
            v390 = MethodType.methodType();
            v392 = new Object[3];
            v392[0] = v367;
            v392[1] = "\u00cf";
            v392[2] = v390;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v398 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52581, v398);
        }
        v95 = new Object[2];
        v100 = Long.valueOf();
        v95[0] = v100;
        v101 = Long.valueOf();
        v95[1] = v101;
        v105 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52583, v812))) == 0) {
            v813 = Object.lookup();
            return null;
            v489 = new Class[3];
            v492 = env;
            NativeSupport.raw(a1, v489, 0, MethodHandles.Lookup.class);
            v489[1] = String.class;
            v489[2] = MethodType.class;
            v498 = MethodType.methodType();
            v814 = v813.findStatic();
            v502 = new Class[3];
            v505 = env;
            NativeSupport.raw(a1, v502, 0, Object.class);
            v502[1] = Long.TYPE;
            v502[2] = Long.TYPE;
            v514 = MethodType.methodType();
            v516 = new Object[3];
            v516[0] = v813;
            v516[1] = "\u00cb";
            v516[2] = v514;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v520 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52583, v520);
        }
        v108 = new Object[3];
        v108[0] = v105;
        v113 = Long.valueOf();
        v108[1] = v113;
        v114 = Long.valueOf();
        v108[2] = v114;
        v814 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52585, v812))) == 0) {
            v118 = Object.lookup();
            return null;
            v120 = new Class[3];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v126 = MethodType.methodType();
            return null;
            v815 = v118.findStatic();
            return null;
            v131 = new Class[3];
            v131[0] = Object.class;
            v131[1] = Long.TYPE;
            v131[2] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v118;
            v142[1] = "\u00cb";
            v142[2] = v140;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52585, v146);
        }
        v148 = new Object[3];
        v148[0] = arg0[1];
        v154 = Long.valueOf();
        v148[1] = v154;
        v155 = Long.valueOf();
        v148[2] = v155;
        v815 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52588, v812))) == 0) {
            v159 = Object.lookup();
            return null;
            v161 = new Class[3];
            v161[0] = MethodHandles.Lookup.class;
            v161[1] = String.class;
            v161[2] = MethodType.class;
            v167 = MethodType.methodType();
            return null;
            v816 = v159.findStatic();
            return null;
            v173 = new Class[4];
            v173[0] = Object.class;
            v173[1] = Object.class;
            v173[2] = Long.TYPE;
            v173[3] = Long.TYPE;
            v183 = MethodType.methodType();
            v185 = new Object[3];
            v185[0] = v159;
            v185[1] = "\u00cb";
            v185[2] = v183;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52588, v189);
        }
        v193 = new Object[4];
        v193[0] = v814;
        v193[1] = v815;
        v198 = Long.valueOf();
        v193[2] = v198;
        v199 = Long.valueOf();
        v193[3] = v199;
        v814 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52591, v812))) == 0) {
            v203 = Object.lookup();
            return null;
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v211 = MethodType.methodType();
            return null;
            v815 = v203.findStatic();
            return null;
            v217 = new Class[2];
            v217[0] = Long.TYPE;
            v217[1] = Long.TYPE;
            v225 = MethodType.methodType();
            v227 = new Object[3];
            v227[0] = v203;
            v227[1] = "\u00cf";
            v227[2] = v225;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v231 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52591, v231);
        }
        v233 = new Object[2];
        v238 = Long.valueOf();
        v233[0] = v238;
        v239 = Long.valueOf();
        v233[1] = v239;
        v815 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52593, v812))) == 0) {
            v243 = Object.lookup();
            return null;
            v245 = new Class[3];
            v245[0] = MethodHandles.Lookup.class;
            v245[1] = String.class;
            v245[2] = MethodType.class;
            v251 = MethodType.methodType();
            return null;
            v816 = v243.findStatic();
            return null;
            v256 = new Class[3];
            v256[0] = Object.class;
            v256[1] = Long.TYPE;
            v256[2] = Long.TYPE;
            v265 = MethodType.methodType();
            v267 = new Object[3];
            v267[0] = v243;
            v267[1] = "\u00cb";
            v267[2] = v265;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v271 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52593, v271);
        }
        v274 = new Object[3];
        v274[0] = v815;
        v279 = Long.valueOf();
        v274[1] = v279;
        v280 = Long.valueOf();
        v274[2] = v280;
        v815 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52594, v812))) == 0) {
            v284 = Object.lookup();
            return null;
            v286 = new Class[3];
            v286[0] = MethodHandles.Lookup.class;
            v286[1] = String.class;
            v286[2] = MethodType.class;
            v292 = MethodType.methodType();
            return null;
            v816 = v284.findStatic();
            return null;
            v298 = new Class[4];
            v298[0] = Object.class;
            v298[1] = Object.class;
            v298[2] = Long.TYPE;
            v298[3] = Long.TYPE;
            v308 = MethodType.methodType();
            v310 = new Object[3];
            v310[0] = v284;
            v310[1] = "\u00cb";
            v310[2] = v308;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v521 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52594, v521);
        }
        v525 = new Object[4];
        v525[0] = v815;
        v526 = env;
        NativeSupport.raw(a1, v525, 1, v814);
        v531 = Long.valueOf();
        v525[2] = v531;
        v532 = Long.valueOf();
        v525[3] = v532;
        v814 = InternalUtil.invokeSpread();
        if (v21 >= 2) {
            if (((int)(NativeSupport.raw(52597, v812))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_530;
                }
                if (lookup == 0) {
                    // goto LABEL_530;
                }
                v539 = Object.lookup();
                // goto LABEL_530;
                v541 = env;
                if (Class.class == 0) {
                    // goto LABEL_532;
                }
                v542 = NativeSupport.raw(a1, 3, Class.class, 0);
                v541 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_532;
                }
                NativeSupport.raw(a1, v542, 0, MethodHandles.Lookup.class);
                v541 = env;
                if (String.class == 0) {
                    // goto LABEL_532;
                }
                NativeSupport.raw(a1, v542, 1, String.class);
                v541 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_532;
                }
                NativeSupport.raw(a1, v542, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_530;
                }
                v548 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_530;
                }
                // goto LABEL_530;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_530;
                }
                v550 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_531;
                }
                v803 = NativeSupport.raw(a1, aBxes);
                v815 = v539.findStatic();
                // goto LABEL_530;
                v541 = env;
                if (Class.class == 0) {
                    // goto LABEL_532;
                }
                v555 = NativeSupport.raw(a1, 2, Class.class, 0, v803, v548, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_530;
                }
                v559 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_533;
                }
                v561 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v555[0] = v561;
                v555[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_530;
                }
                v564 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_530;
                }
                v541 = env;
                if (Object.class == 0) {
                    // goto LABEL_532;
                }
                v566 = NativeSupport.raw(a1, 3, Object.class, 0, v555);
                v566[0] = v539;
                v566[1] = "\u00cf";
                v566[2] = v564;
                if (InternalUtil.class == 0) {
                    // goto LABEL_530;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_530;
                }
                v812 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_530;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_530;
                }
                v812 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_530;
                }
                v572 = NewGlobalRef(v812);
                v812 = sub_46EF4360ED20(a1, 52597, v572);
            }
            v574 = env;
            if (Object.class == 0) {
                // goto LABEL_588;
            }
            v575 = NativeSupport.raw(a1, 2, Object.class, 0, v525);
            if (Long.class == 0) {
                // goto LABEL_585;
            }
            if (Long.class == 0) {
                // goto LABEL_585;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_585;
            }
            v581 = Long.valueOf();
            v575[0] = v581;
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            v582 = Long.valueOf();
            v575[1] = v582;
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_585;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_585;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_585;
            }
            v815 = InternalUtil.invokeSpread();
            v587 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_538:
                v631 = NativeSupport.raw(a1);
                // goto LABEL_539;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_530;
            }
            if (((int)(NativeSupport.raw(52600, v812))) != 0) {
                // goto LABEL_524;
            }
            if (Object.class == 0) {
                // goto LABEL_530;
            }
            if (lookup == 0) {
                // goto LABEL_530;
            }
            v590 = Object.lookup();
            // goto LABEL_530;
            v541 = env;
            if (Class.class == 0) {
                // goto LABEL_532;
            }
            v592 = NativeSupport.raw(a1, 3, Class.class, 0);
            v541 = env;
            // label LABEL_532:
            v631 = NativeSupport.raw(a1);
            // goto LABEL_539;
            NativeSupport.raw(a1, v592, 2, v595);
            if (methodType == 0) {
                // goto LABEL_530;
            }
            v599 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            // goto LABEL_530;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_530;
            }
            v550 = env;
            v805 = NativeSupport.raw(a1, aBxes);
            v816 = v590.findStatic();
            // goto LABEL_530;
            v541 = env;
            if (Class.class == 0) {
                // goto LABEL_532;
            }
            v603 = NativeSupport.raw(a1, 3, Class.class, 0, v805, v599, MethodHandles.Lookup.class);
            v541 = env;
            if (Object.class == 0) {
                // goto LABEL_532;
            }
            NativeSupport.raw(a1, v603, 0, Object.class);
            v559 = env;
            v609 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v603[1] = v609;
            v603[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_530;
            }
            v612 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            v541 = env;
            v614 = NativeSupport.raw(a1, 3, Object.class, 0, v603);
            v614[0] = v590;
            v614[1] = "\u00cb";
            v614[2] = v612;
            if (InternalUtil.class == 0) {
                // goto LABEL_530;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_530;
            }
            v812 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_530;
            }
            v812 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            v620 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52600, v620);
            // label LABEL_524:
            v574 = env;
            if (Object.class == 0) {
                // goto LABEL_588;
            }
            v623 = NativeSupport.raw(a1, 3, Object.class, 0, v575);
            v623[0] = v815;
            if (Long.class == 0) {
                // goto LABEL_585;
            }
            if (Long.class == 0) {
                // goto LABEL_585;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_585;
            }
            v629 = Long.valueOf();
            v623[1] = v629;
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            v630 = Long.valueOf();
            v623[2] = v630;
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_585;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_585;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_585;
            }
            v815 = InternalUtil.invokeSpread();
            v587 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_538;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_585;
            }
            if (((int)(NativeSupport.raw(52606, v812))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_585;
                }
                if (lookup == 0) {
                    // goto LABEL_585;
                }
                v638 = Object.lookup();
                // goto LABEL_585;
                v574 = env;
                if (Class.class == 0) {
                    // goto LABEL_588;
                }
                v640 = NativeSupport.raw(a1, 3, Class.class, 0);
                v574 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_588;
                }
                NativeSupport.raw(a1, v640, 0, MethodHandles.Lookup.class);
                v574 = env;
                if (String.class == 0) {
                    // goto LABEL_588;
                }
                NativeSupport.raw(a1, v640, 1, String.class);
                v574 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_588;
                }
                NativeSupport.raw(a1, v640, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_585;
                }
                v647 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_585;
                }
                // goto LABEL_585;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_585;
                }
                v649 = env;
                if (self.findStatic == 0) {
                    v689 = NativeSupport.raw(a1);
                    // goto LABEL_591;
                }
                v807 = NativeSupport.raw(a1, aBxes);
                v816 = v638.findStatic();
                // goto LABEL_585;
                v574 = env;
                if (Class.class == 0) {
                    // goto LABEL_588;
                }
                v652 = NativeSupport.raw(a1, 4, Class.class, 0, v807, v647, MethodHandles.Lookup.class);
                v574 = env;
                if (Object.class == 0) {
                    // goto LABEL_588;
                }
                NativeSupport.raw(a1, v652, 0, Object.class);
                v652[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_585;
                }
                v658 = env;
                v660 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v652[2] = v660;
                v652[3] = Long.TYPE;
                // label LABEL_585:
                v689 = NativeSupport.exceptionOccurred();
                // goto LABEL_591;
                v574 = env;
                if (Object.class == 0) {
                    // label LABEL_588:
                    v689 = NativeSupport.raw(a1);
                    // goto LABEL_591;
                }
                v665 = NativeSupport.raw(a1, 3, Object.class, 0, v652);
                v665[0] = v638;
                v665[1] = "\u00cb";
                v665[2] = v663;
                if (InternalUtil.class == 0) {
                    // goto LABEL_585;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_585;
                }
                v812 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_585;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_585;
                }
                v812 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_585;
                }
                v671 = NewGlobalRef(v812);
                v812 = sub_46EF4360ED20(a1, 52606, v671);
            }
            v574 = env;
            v675 = NativeSupport.raw(a1, 4, Object.class, 0, v623);
            v675[0] = v815;
            v675[1] = v814;
            v681 = Long.valueOf();
            v675[2] = v681;
            v682 = Long.valueOf();
            v675[3] = v682;
            v686 = InternalUtil.invokeSpread();
            v688 = env;
            if (NativeSupport.hasException()) {
                v689 = NativeSupport.raw(a1);
                // goto LABEL_591;
            }
            v690 = NativeSupport.raw(a1);
            v658 = env;
            if (v690 == 0) {
                if ((NativeSupport.raw(a1, v686, v814)) != 0) {
                    return null;
                }
                // goto LABEL_641;
            }
            // goto LABEL_590;
            // goto LABEL_585;
            // goto LABEL_588;
            // goto LABEL_532;
            // label LABEL_533:
            v631 = NativeSupport.raw(a1);
            // goto LABEL_539;
            // label LABEL_530:
            v631 = NativeSupport.exceptionOccurred();
            // label LABEL_539:
            v43 = env;
            if (Pl.class == 0) {
                // goto LABEL_542;
            }
            if ((NativeSupport.raw(a1, v631, Pl.class)) == 0) {
                // goto LABEL_543;
            }
            // goto LABEL_593;
            // label LABEL_531:
            v631 = NativeSupport.raw(a1);
            // goto LABEL_539;
        }
        // label LABEL_641:
        if (((int)(NativeSupport.raw(52609, v812))) == 0) {
            v737 = Object.lookup();
            return null;
            v739 = new Class[3];
            v739[0] = MethodHandles.Lookup.class;
            v739[1] = String.class;
            v739[2] = MethodType.class;
            v746 = MethodType.methodType();
            return null;
            v815 = v737.findStatic();
            return null;
            v751 = new Class[2];
            v751[0] = Long.TYPE;
            v751[1] = Long.TYPE;
            v759 = MethodType.methodType();
            v761 = new Object[3];
            v761[0] = v737;
            v761[1] = "\u00dc";
            v761[2] = v759;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v767 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 52609, v767);
        }
        v769 = new Object[2];
        v774 = Long.valueOf();
        v769[0] = v774;
        v775 = Long.valueOf();
        v769[1] = v775;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38f7d620  (([Ljava/lang/Object;)La/CNH;)
    // lift confidence: low
    private static CNH v(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x158, ExceptionClear x22, ExceptionOccurred x48, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x35, IsInstanceOf x19, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x180, Throw x4, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef38f868c0  ((La/CJT;La/Pg;)Z)
    // lift confidence: low
    public static boolean H(CJT arg0, Pg arg1) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            int v38;
            int v39;
            long v41;
            long v43;
            long v46;
            long v52;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v76;
            long v82;
            long v84;
            long v88;
            long v90;
            long v96;
            long v100;
            long v102;
            long v108;
            long v111;
            long v113;
            long v114;
            long v120;
            long v121;
            long v125;
            long v127;
            long v128;
            long v130;
            long v132;
            long v139;
            long v141;
            long v146;
            long v147;
            long v152;
            long v154;
            long v158;
            long v159;
            long v162;
            long v168;
            long v169;
            long v173;
            long v175;
            long v177;
            long v184;
            long v189;
            long v192;
            long v200;
            long v202;
            long v208;
            int v211;
            long v213;
            long v215;
            long v222;
            long v231;
            long v238;
            long v240;
            long v246;
            long v248;
            long v252;
            long v256;
            long v260;
            int v262;
            long v264;
            long v266;
            long v267;
            long v274;
            long v276;
            long v280;
            long v285;
            long v286;
            long v291;
            long v294;
            long v296;
            long v302;
            long v304;
            long v308;
            long v314;
            long v315;
            long v320;
            long v322;
            long v324;
            long v331;
            long v339;
            long v340;
            long v345;
            long v348;
            long v350;
            long v356;
            long v359;
            long v365;
            long v366;
            long v370;
            byte v372;
            long v375;
            long v376;
            long v379;
            long v380;
            long v386;
            long v387;
            long v391;
            long v393;
            long v394;
            long v396;
            long v398;
            long v405;
            long v407;
            long v412;
            long v413;
            long v418;
            long v420;
            long v424;
            long v425;
            long v428;
            long v430;
            long v437;
            long v442;
            long v445;
            long v453;
            long v455;
            long v462;
            long v468;
            long v471;
            long v473;
            long v479;
            long v484;
            long v488;
            long v491;
            long v499;
            long v500;
            long v503;
            long v505;
            long v506;
            long v508;

        if (fZ.class == 0) {
            // goto LABEL_4;
        }
        if (fZ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(52613, v499))) == 0) {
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
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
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
            v52 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v500 = v41.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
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
            v66[0] = v41;
            v66[1] = "\u00cf";
            v66[2] = v64;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v499 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v499 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v72 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 52613, v72);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(52616, v499))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_64;
        }
        if (lookup == 0) {
            // goto LABEL_64;
        }
        v500 = Object.lookup();
        // goto LABEL_64;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_91;
        }
        v76 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
        v24 = env;
        if (String.class == 0) {
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, v76, 1, String.class);
        v24 = env;
        if (MethodType.class == 0) {
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, v76, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_64;
        }
        v82 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        // goto LABEL_64;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_64;
        }
        v84 = env;
        if (self.findStatic == 0) {
            v74 = NativeSupport.raw(a1);
            // goto LABEL_92;
        }
        NativeSupport.raw(a1, aBxes);
        v503 = v500.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (Integer.class == 0) {
            // goto LABEL_64;
        }
        v88 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_321;
        }
        v505 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_91;
        }
        v90 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, v90, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_64:
            v74 = NativeSupport.exceptionOccurred();
            // goto LABEL_92;
        }
        v88 = env;
        if (Long.TYPE == 0) {
            // label LABEL_321:
            v74 = NativeSupport.raw(a1);
            // label LABEL_92:
            v111 = env;
            if (Pl.class == 0) {
                // goto LABEL_399;
            }
            if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
                // goto LABEL_400;
            }
            if (((int)(NativeSupport.raw(52619, v499))) != 0) {
                // label LABEL_95:
                v113 = env;
                v114 = NativeSupport.raw(a1, 3, Object.class, 0);
                v114[0] = v74;
                if (Long.class == 0) {
                    // goto LABEL_109;
                }
                if (Long.class == 0) {
                    // goto LABEL_109;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_109;
                }
                v120 = Long.valueOf();
                v114[1] = v120;
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                v121 = Long.valueOf();
                v114[2] = v121;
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
                v125 = InternalUtil.invokeSpread();
                v127 = env;
                if (NativeSupport.hasException()) {
                    v128 = NativeSupport.raw(a1);
                    // goto LABEL_130;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_109;
                }
                if (v125 != 0) {
                    Throw(v125);
                    // goto LABEL_109;
                }
                v375 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_109;
                v128 = NativeSupport.raw(a1);
                // label LABEL_130:
                v111 = env;
                if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
                    // goto LABEL_400;
                }
                // goto LABEL_132;
                // label LABEL_399:
                NativeSupport.raw(a1);
                // goto LABEL_400;
                // label LABEL_129:
                v128 = NativeSupport.raw(a1);
                // goto LABEL_130;
            }
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v130 = Object.lookup();
            // goto LABEL_109;
            v113 = env;
            if (Class.class == 0) {
                // goto LABEL_129;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0);
            v113 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_129;
            }
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v113 = env;
            if (String.class == 0) {
                // goto LABEL_129;
            }
            NativeSupport.raw(a1, v132, 1, String.class);
            v113 = env;
            if (MethodType.class == 0) {
                // goto LABEL_129;
            }
            NativeSupport.raw(a1, v132, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v141 = env;
            if (self.findStatic == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_130;
            }
            v484 = NativeSupport.raw(a1, aBxes);
            v130.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_109:
                v128 = NativeSupport.exceptionOccurred();
                // goto LABEL_130;
            }
            if (Pl.class == 0) {
                // label LABEL_366:
                v173 = NativeSupport.exceptionOccurred();
                // goto LABEL_143;
            }
            v146 = env;
            v147 = NativeSupport.raw(a1, 3, Class.class, 0, v484, v139);
            v146 = env;
            NativeSupport.raw(a1, v147, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_128:
                v159 = NativeSupport.exceptionOccurred();
                // goto LABEL_409;
            }
            v152 = env;
            if (Long.TYPE == 0) {
                v159 = NativeSupport.raw(a1);
                // goto LABEL_409;
            }
            v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v147[1] = v154;
            v147[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            v158 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v146 = env;
            v462 = NativeSupport.raw(a1, 3, Object.class, 0, v147);
            v462[0] = v130;
            v462[1] = "\u00cf";
            v462[2] = v158;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v468 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 52619, v468);
            // goto LABEL_95;
            // goto LABEL_128;
            v159 = NativeSupport.raw(a1);
            // label LABEL_409:
            if ((v159 instanceof Pl) == 0) {
                // goto LABEL_400;
            }
            // label LABEL_132:
            if (((int)(NativeSupport.raw(52622, v499))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v175 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v177 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v177[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v177[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v177[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v184 = MethodType.methodType();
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
                v175.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v189 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v192 = env;
                NativeSupport.raw(a1, v189, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v189[1] = Long.TYPE;
                v189[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v200 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v202 = new Object[3];
                v202[0] = v175;
                v202[1] = "\u00cf";
                v202[2] = v200;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v499 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v499 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v208 = NewGlobalRef(v499);
                // label LABEL_172:
                v499 = sub_46EF4360ED20(a1, 52622, v208);
            }
            // label LABEL_133:
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v162 = new Object[3];
            v162[0] = v159;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v168 = Long.valueOf();
            v162[1] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v169 = Long.valueOf();
            v162[2] = v169;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v173 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_4;
            }
            if (v173 == 0) {
                // goto LABEL_4;
            }
            // label LABEL_143:
            Throw(v173);
            // goto LABEL_4;
        }
        v96 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v90[1] = v96;
        v90[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_64;
        }
        v100 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_91;
        }
        v102 = NativeSupport.raw(a1, 3, Object.class, 0, v90, v82);
        v102[0] = v189;
        v102[1] = "\u00cb";
        v102[2] = v100;
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_64;
        }
        v499 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_64;
        }
        v499 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v108 = NewGlobalRef(v499);
        v499 = sub_46EF4360ED20(a1, 52616, v108);
        // label LABEL_18:
        v24 = env;
        if (Object.class == 0) {
            // label LABEL_91:
            v74 = NativeSupport.raw(a1);
            // goto LABEL_92;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
        v25[0] = arg1;
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_64;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_64;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (Integer.class == 0) {
            // goto LABEL_64;
        }
        if (self.intValue == 0) {
            // goto LABEL_64;
        }
        v38 = v36.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if ((v22 != 0) || (, v38 != 1)) {
            while (1) {
                v505 = 0;
                v500 = 0;
                if (((int)(NativeSupport.raw(52623, v499))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v213 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v215 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v215[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v215[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v215[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v222 = MethodType.methodType();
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
                    v213.findStatic();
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
                    v231 = new Class[2];
                    v231[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v231[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v238 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v240 = new Object[3];
                    v240[0] = v213;
                    v240[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v240[2] = v238;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v499 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v499 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v246 = NewGlobalRef(v499);
                    v499 = sub_46EF4360ED20(a1, 52623, v246);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v248 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_4;
                }
                v252 = Integer.valueOf();
                v248[0] = v252;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v256 = Long.valueOf();
                v248[1] = v256;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v260 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intValue == 0) {
                    // goto LABEL_4;
                }
                v262 = v260.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v500) >= v262) {
                    // label LABEL_344:
                    if (0 != 0) {
                        // goto LABEL_5;
                    }
                    return false;
                }
                if (((int)(NativeSupport.raw(52625, v499))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_322;
                    }
                    if (lookup == 0) {
                        // goto LABEL_322;
                    }
                    v264 = Object.lookup();
                    // goto LABEL_322;
                    v266 = env;
                    if (Class.class == 0) {
                        // goto LABEL_342;
                    }
                    v267 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v266 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_342;
                    }
                    NativeSupport.raw(a1, v267, 0, MethodHandles.Lookup.class);
                    v266 = env;
                    if (String.class == 0) {
                        // goto LABEL_342;
                    }
                    NativeSupport.raw(a1, v267, 1, String.class);
                    v266 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_342;
                    }
                    NativeSupport.raw(a1, v267, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_322;
                    }
                    v274 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_322;
                    }
                    // goto LABEL_322;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_322;
                    }
                    v276 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_411;
                    }
                    v488 = NativeSupport.raw(a1, aBxes);
                    v506 = v264.findStatic();
                    // goto LABEL_322;
                    v266 = env;
                    if (Class.class == 0) {
                        // goto LABEL_342;
                    }
                    v280 = NativeSupport.raw(a1, 4, Class.class, 0, v488, v274);
                    v266 = env;
                    if (Object.class == 0) {
                        // goto LABEL_342;
                    }
                    NativeSupport.raw(a1, v280, 0, Object.class);
                    if (Integer.class == 0) {
                        // goto LABEL_322;
                    }
                    v285 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_346;
                    }
                    v286 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v280[1] = v286;
                    if (Long.class == 0) {
                        // goto LABEL_322;
                    }
                    v285 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_346:
                        v376 = NativeSupport.raw(a1);
                        // goto LABEL_323;
                    }
                    v291 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v280[2] = v291;
                    v280[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_322;
                    }
                    v294 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_322;
                    }
                    v266 = env;
                    if (Object.class == 0) {
                        // goto LABEL_342;
                    }
                    v296 = NativeSupport.raw(a1, 3, Object.class, 0, v280);
                    v296[0] = v264;
                    v296[1] = "\u00cb";
                    v296[2] = v294;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_322;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_322;
                    }
                    v499 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_322;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_322;
                    }
                    v499 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_322;
                    }
                    v302 = NewGlobalRef(v499);
                    v499 = sub_46EF4360ED20(a1, 52625, v302);
                }
                v266 = env;
                if (Object.class == 0) {
                    // goto LABEL_342;
                }
                v304 = NativeSupport.raw(a1, 4, Object.class, 0);
                v304[0] = arg0;
                if (Integer.class == 0) {
                    // goto LABEL_322;
                }
                if (Integer.class == 0) {
                    // goto LABEL_322;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_322;
                }
                v308 = Integer.valueOf();
                v304[1] = v308;
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                if (Long.class == 0) {
                    // goto LABEL_322;
                }
                if (Long.class == 0) {
                    // goto LABEL_322;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_322;
                }
                v314 = Long.valueOf();
                v304[2] = v314;
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                v315 = Long.valueOf();
                v304[3] = v315;
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_322;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_322;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_322;
                }
                v506 = InternalUtil.invokeSpread();
                v320 = env;
                if (NativeSupport.hasException()) {
                    break;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_322;
                }
                if (((int)(NativeSupport.raw(52630, v499))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_322;
                    }
                    if (lookup == 0) {
                        // goto LABEL_322;
                    }
                    v322 = Object.lookup();
                    // goto LABEL_322;
                    v266 = env;
                    if (Class.class == 0) {
                        // goto LABEL_342;
                    }
                    v324 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v266 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_342;
                    }
                    NativeSupport.raw(a1, v324, 0, MethodHandles.Lookup.class);
                    v266 = env;
                    if (String.class == 0) {
                        // goto LABEL_342;
                    }
                    NativeSupport.raw(a1, v324, 1, String.class);
                    v266 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_342;
                    }
                    NativeSupport.raw(a1, v324, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_322;
                    }
                    v331 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_322;
                    }
                    // goto LABEL_322;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_322;
                    }
                    v276 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_411:
                        v376 = NativeSupport.raw(a1);
                        // goto LABEL_323;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v508 = v322.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_322;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_322;
                    }
                    v285 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_346;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v266 = env;
                    // label LABEL_342:
                    v376 = NativeSupport.raw(a1);
                    // goto LABEL_323;
                    NativeSupport.raw(a1, v339, 0, v340);
                    if (Long.class == 0) {
                        // goto LABEL_322;
                    }
                    v285 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_346;
                    }
                    v345 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v339[1] = v345;
                    v339[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_322;
                    }
                    v348 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_322;
                    }
                    v266 = env;
                    if (Object.class == 0) {
                        // goto LABEL_342;
                    }
                    v350 = NativeSupport.raw(a1, 3, Object.class, 0, v339, v331);
                    v350[0] = v322;
                    v350[1] = "\u00cb";
                    v350[2] = v348;
                    // label LABEL_322:
                    v376 = NativeSupport.exceptionOccurred();
                    // goto LABEL_323;
                    v356 = NewGlobalRef(v499);
                    v499 = sub_46EF4360ED20(a1, 52630, v356);
                }
                v266 = env;
                if (Object.class == 0) {
                    // goto LABEL_342;
                }
                v359 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
                v359[0] = v506;
                if (Long.class == 0) {
                    // goto LABEL_322;
                }
                if (Long.class == 0) {
                    // goto LABEL_322;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_322;
                }
                v365 = Long.valueOf();
                v359[1] = v365;
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                v366 = Long.valueOf();
                v359[2] = v366;
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_322;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_322;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_322;
                }
                v370 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_322;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_322;
                }
                v372 = v370.booleanValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                if (v22 != 0) {
                    // goto LABEL_344;
                }
                if (v372 != 0) {
                    // goto LABEL_33;
                }
                if (((int)v505) >= 0xFF) {
                } else {
                    v211 = v505 + 1;
                }
                v39 = v500 + 1;
            }
            v376 = NativeSupport.raw(a1);
            // label LABEL_323:
            v111 = env;
            if (Pl.class == 0) {
                // goto LABEL_399;
            }
            if ((NativeSupport.raw(a1, v376, Pl.class)) == 0) {
                // goto LABEL_400;
            }
            if (((int)(NativeSupport.raw(52632, v499))) != 0) {
                // label LABEL_326:
                v379 = env;
                v380 = NativeSupport.raw(a1, 3, Object.class, 0);
                v380[0] = v376;
                if (Long.class == 0) {
                    // goto LABEL_341;
                }
                if (Long.class == 0) {
                    // goto LABEL_341;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_341;
                }
                v386 = Long.valueOf();
                v380[1] = v386;
                if (NativeSupport.hasException()) {
                    // goto LABEL_341;
                }
                v387 = Long.valueOf();
                v380[2] = v387;
                if (NativeSupport.hasException()) {
                    // goto LABEL_341;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_341;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_341;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_341;
                }
                v391 = InternalUtil.invokeSpread();
                v393 = env;
                if (NativeSupport.hasException()) {
                    v394 = NativeSupport.raw(a1);
                    // goto LABEL_368;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_341;
                }
                if (v391 != 0) {
                    Throw(v391);
                    // goto LABEL_341;
                }
                v471 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_341;
                v394 = NativeSupport.raw(a1);
                // label LABEL_368:
                v111 = env;
                if (Pl.class == 0) {
                    // goto LABEL_399;
                }
                if ((NativeSupport.raw(a1, v394, Pl.class)) != 0) {
                    // label LABEL_370:
                    if (((int)(NativeSupport.raw(52635, v499))) != 0) {
                        // goto LABEL_133;
                    }
                    v428 = Object.lookup();
                    v430 = new Class[3];
                    v430[0] = MethodHandles.Lookup.class;
                    v430[1] = String.class;
                    v430[2] = MethodType.class;
                    v437 = MethodType.methodType();
                    v428.findStatic();
                    v442 = new Class[3];
                    v445 = env;
                    NativeSupport.raw(a1, v442, 0, Object.class);
                    v442[1] = Long.TYPE;
                    v442[2] = Long.TYPE;
                    v453 = MethodType.methodType();
                    v455 = new Object[3];
                    v455[0] = v428;
                    v455[1] = "\u00cf";
                    v455[2] = v453;
                    v499 = InternalUtil.invokeMethodHandle();
                    v499 = InternalUtil.spreadOf();
                    v208 = NewGlobalRef(v499);
                    // goto LABEL_172;
                    // label LABEL_4:
                    if (0 == 0) {
                        return false;
                    }
                    // goto LABEL_5;
                }
                // label LABEL_400:
                Throw(v394);
                // goto LABEL_4;
                // label LABEL_367:
                v394 = NativeSupport.raw(a1);
                // goto LABEL_368;
            }
            if (Object.class == 0) {
                // goto LABEL_341;
            }
            if (lookup == 0) {
                // goto LABEL_341;
            }
            v396 = Object.lookup();
            // goto LABEL_341;
            v379 = env;
            if (Class.class == 0) {
                // goto LABEL_367;
            }
            v398 = NativeSupport.raw(a1, 3, Class.class, 0);
            v379 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_367;
            }
            NativeSupport.raw(a1, v398, 0, MethodHandles.Lookup.class);
            v379 = env;
            if (String.class == 0) {
                // goto LABEL_367;
            }
            NativeSupport.raw(a1, v398, 1, String.class);
            v379 = env;
            if (MethodType.class == 0) {
                // goto LABEL_367;
            }
            NativeSupport.raw(a1, v398, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_341;
            }
            v405 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            // goto LABEL_341;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_341;
            }
            v407 = env;
            if (self.findStatic == 0) {
                v394 = NativeSupport.raw(a1);
                // goto LABEL_368;
            }
            v491 = NativeSupport.raw(a1, aBxes);
            v396.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_341:
                v394 = NativeSupport.exceptionOccurred();
                // goto LABEL_368;
            }
            if (Pl.class == 0) {
                // goto LABEL_366;
            }
            v412 = env;
            v413 = NativeSupport.raw(a1, 3, Class.class, 0, v491, v405);
            v412 = env;
            NativeSupport.raw(a1, v413, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_365:
                v425 = NativeSupport.exceptionOccurred();
                // goto LABEL_430;
            }
            v418 = env;
            if (Long.TYPE == 0) {
                v425 = NativeSupport.raw(a1);
                // goto LABEL_430;
            }
            v420 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v413[1] = v420;
            v413[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_365;
            }
            v424 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            v412 = env;
            v473 = NativeSupport.raw(a1, 3, Object.class, 0, v413);
            v473[0] = v396;
            v473[1] = "\u00cf";
            v473[2] = v424;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v479 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 52632, v479);
            // goto LABEL_326;
            // goto LABEL_365;
            v425 = NativeSupport.raw(a1);
            // label LABEL_430:
            if ((v425 instanceof Pl) == 0) {
                // goto LABEL_400;
            }
            // goto LABEL_370;
        }
        // label LABEL_33:
        if (0 != 0) {
            // label LABEL_5:
            PopLocalFrame(0);
        }
    }

    public static boolean S(i9 arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean h(i9 arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef38f8bda0  ((La/i9;)Z)
    // lift confidence: low
    public static boolean u(i9 arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            byte v35;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v71;
            long v73;
            long v79;
            long v81;
            long v87;
            long v89;
            long v95;
            long v99;
            long v101;
            long v107;
            long v108;
            long v110;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v129;
            long v131;
            long v134;
            long v138;
            long v140;
            long v145;
            long v146;
            long v151;
            long v153;
            long v157;
            long v158;
            long v161;
            long v162;
            long v168;
            long v169;
            long v170;
            long v172;
            long v173;
            byte v175;
            long v178;
            long v184;
            long v185;
            long v189;
            long v191;
            long v195;
            long v197;
            long v204;
            long v209;
            long v212;
            long v220;
            long v222;
            long v228;
            long v230;
            long v231;
            long v234;
            long v238;
            long v240;
            long v245;
            long v246;
            long v251;
            long v253;
            long v257;
            long v258;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v271;
            long v277;
            long v278;
            long v282;
            long v285;
            long v287;
            long v290;
            long v297;
            long v298;
            long v300;
            long v306;
            long v309;
            long v315;
            long v317;
            long v322;
            long v328;
            long v330;
            long v336;
            long v340;
            long v342;
            long v348;
            long v354;
            long v358;
            long v364;
            long v365;
            long v366;

        if (((int)(NativeSupport.raw(52615, v364))) == 0) {
            v37 = Object.lookup();
            return false;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v365 = v37.findStatic();
            return false;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "\u00cf";
            v62[2] = v60;
            v364 = InternalUtil.invokeMethodHandle();
            v364 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v364);
            v364 = sub_46EF4360ED20(a1, 52615, v68);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52617, v364))) != 0) {
            // label LABEL_16:
            v21 = env;
            v22 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
            v22[0] = arg0;
            v28 = Long.valueOf();
            v22[1] = v28;
            v29 = Long.valueOf();
            v22[2] = v29;
            v33 = InternalUtil.invokeSpread();
            v35 = v33.booleanValue();
            if ((v19 != 0) || (v35 != 0)) {
                return false;
            }
            if (((int)(NativeSupport.raw(52624, v364))) != 0) {
                // label LABEL_234:
                v270 = env;
                v271 = NativeSupport.raw(a1, 3, Object.class, 0);
                v271[0] = arg0;
                v277 = Long.valueOf();
                v271[1] = v277;
                v278 = Long.valueOf();
                v271[2] = v278;
                v282 = InternalUtil.invokeSpread();
                v282.booleanValue();
                return false;
                // goto LABEL_265;
                // goto LABEL_306;
            }
            v108 = NativeSupport.exceptionOccurred();
            v287 = env;
            if (Pl.class == 0) {
                // goto LABEL_310;
            }
            if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                if ((v108 instanceof Pl) == 0) {
                    // goto LABEL_162;
                }
                // goto LABEL_148;
            }
            // label LABEL_129:
            if (((int)(NativeSupport.raw(52629, v364))) != 0) {
                // goto LABEL_130;
            }
            v172 = Object.lookup();
            v230 = env;
            if (Class.class == 0) {
                // goto LABEL_211;
            }
            v231 = NativeSupport.raw(a1, 3, Class.class, 0);
            v230 = env;
            // label LABEL_211:
            v173 = NativeSupport.raw(a1);
            // goto LABEL_141;
            NativeSupport.raw(a1, v231, 2, v234);
            v238 = Object.methodType();
            v240 = env;
            v358 = NativeSupport.raw(a1, aBxes);
            v172.findStatic();
            v245 = env;
            v246 = NativeSupport.raw(a1, 3, Class.class, 0, v358, v238, MethodHandles.Lookup.class);
            v245 = env;
            NativeSupport.raw(a1, v246, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_210;
            }
            v251 = env;
            if (Long.TYPE == 0) {
                v258 = NativeSupport.raw(a1);
                // goto LABEL_285;
            }
            v253 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v246[1] = v253;
            v246[2] = Long.TYPE;
            // label LABEL_210:
            // label LABEL_285:
            v317 = env;
            // label LABEL_286:
            v175 = NativeSupport.raw(a1, v258, Pl.class);
            // label LABEL_143:
            if (v175 == 0) {
                // goto LABEL_162;
            }
            // goto LABEL_148;
            v245 = env;
            v309 = NativeSupport.raw(a1, 3, Object.class, 0, v246);
            v309[0] = v172;
            v309[1] = "\u00cf";
            v309[2] = v257;
            v364 = InternalUtil.invokeMethodHandle();
            v364 = InternalUtil.spreadOf();
            v315 = NewGlobalRef(v364);
            v364 = sub_46EF4360ED20(a1, 52629, v315);
            // label LABEL_130:
            v161 = env;
            if (Object.class == 0) {
                v170 = NativeSupport.raw(a1);
                // goto LABEL_146;
            }
            v162 = NativeSupport.raw(a1, 3, Object.class, 0);
            v162[0] = v258;
            v168 = Long.valueOf();
            v162[1] = v168;
            v169 = Long.valueOf();
            v162[2] = v169;
            v262 = InternalUtil.invokeSpread();
            v264 = env;
            if (NativeSupport.hasException()) {
                v170 = NativeSupport.raw(a1);
                // goto LABEL_146;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v262 != 0) {
                    Throw(v262);
                } else {
                    v268 = env;
                    if (NullPointerException.class == 0) {
                        v170 = NativeSupport.raw(a1);
                        // label LABEL_146:
                        v110 = env;
                        if ((NativeSupport.raw(a1, v170, Pl.class)) != 0) {
                            // label LABEL_148:
                            if (((int)(NativeSupport.raw(52631, v364))) == 0) {
                                v195 = Object.lookup();
                                return false;
                                v197 = new Class[3];
                                v197[0] = MethodHandles.Lookup.class;
                                v197[1] = String.class;
                                v197[2] = MethodType.class;
                                v204 = MethodType.methodType();
                                return false;
                                v195.findStatic();
                                return false;
                                v209 = new Class[3];
                                v212 = env;
                                NativeSupport.raw(a1, v209, 0, Object.class);
                                v209[1] = Long.TYPE;
                                v209[2] = Long.TYPE;
                                v220 = MethodType.methodType();
                                v222 = new Object[3];
                                v222[0] = v195;
                                v222[1] = "\u00cf";
                                v222[2] = v220;
                                v364 = InternalUtil.invokeMethodHandle();
                                v364 = InternalUtil.spreadOf();
                                v228 = NewGlobalRef(v364);
                                v364 = sub_46EF4360ED20(a1, 52631, v228);
                            }
                            v178 = new Object[3];
                            v178[0] = v170;
                            v184 = Long.valueOf();
                            v178[1] = v184;
                            v185 = Long.valueOf();
                            v178[2] = v185;
                            v189 = InternalUtil.invokeSpread();
                            if (v189 == 0) {
                                return false;
                            }
                            // goto LABEL_230;
                        }
                        // label LABEL_162:
                        v191 = env;
                        // label LABEL_163:
                        NativeSupport.raw(a1, v170);
                        return false;
                        // label LABEL_161:
                        NativeSupport.raw(a1);
                        // goto LABEL_162;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            v170 = NativeSupport.exceptionOccurred();
            // goto LABEL_146;
            // goto LABEL_210;
            v258 = NativeSupport.raw(a1);
            // goto LABEL_285;
            // label LABEL_229:
            v189 = NativeSupport.exceptionOccurred();
            // label LABEL_230:
            v191 = env;
            // goto LABEL_163;
            // goto LABEL_140;
            v173 = NativeSupport.raw(a1);
            // label LABEL_141:
            v110 = env;
            v175 = NativeSupport.raw(a1, v173, Pl.class);
            // goto LABEL_143;
            // goto LABEL_161;
            // label LABEL_140:
            v173 = NativeSupport.exceptionOccurred();
            // goto LABEL_141;
            // label LABEL_265:
            v298 = NativeSupport.exceptionOccurred();
            // goto LABEL_307;
            v270 = env;
            v290 = NativeSupport.raw(a1, 3, Class.class, 0);
            v270 = env;
            NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
            v270 = env;
            NativeSupport.raw(a1, v290, 1, String.class);
            v270 = env;
            NativeSupport.raw(a1, v290, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_265;
            }
            v297 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            // goto LABEL_265;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_265;
            }
            v322 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v285.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_265;
                }
                v328 = env;
                v365 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v270 = env;
                if (Class.class == 0) {
                    // goto LABEL_306;
                }
                v330 = NativeSupport.raw(a1, 3, Class.class, 0);
                v270 = env;
                if (Object.class == 0) {
                    // goto LABEL_306;
                }
                NativeSupport.raw(a1, v330, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_265;
                }
                v328 = env;
                v336 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v330[1] = v336;
                v330[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_265;
                }
                v340 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                v270 = env;
                v342 = NativeSupport.raw(a1, 3, Object.class, 0, v330, v297);
                v342[0] = v285;
                v342[1] = "\u00cf";
                v342[2] = v340;
                v364 = InternalUtil.invokeMethodHandle();
                v364 = InternalUtil.spreadOf();
                v348 = NewGlobalRef(v364);
                v364 = sub_46EF4360ED20(a1, 52624, v348);
                // goto LABEL_234;
                // goto LABEL_265;
                // goto LABEL_306;
                v298 = NativeSupport.raw(a1);
            } else {
                v298 = NativeSupport.raw(a1);
            }
            // label LABEL_307:
            v287 = env;
            if ((NativeSupport.raw(a1, v298, Pl.class)) == 0) {
                v317 = env;
                // goto LABEL_286;
            }
            // goto LABEL_129;
            // label LABEL_310:
            NativeSupport.raw(a1);
            // goto LABEL_162;
            // label LABEL_306:
            v298 = NativeSupport.raw(a1);
            // goto LABEL_307;
            // goto LABEL_61;
            // goto LABEL_88;
        }
        // label LABEL_61:
        v71 = NativeSupport.exceptionOccurred();
        // goto LABEL_89;
        v21 = env;
        v73 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
        v21 = env;
        NativeSupport.raw(a1, v73, 1, String.class);
        v21 = env;
        NativeSupport.raw(a1, v73, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_61;
        }
        v79 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_61;
        }
        // goto LABEL_61;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_61;
        }
        v81 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v70.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_61;
            }
            if (Boolean.class == 0) {
                // goto LABEL_61;
            }
            v87 = env;
            v366 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_88;
            }
            v89 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_88;
            }
            NativeSupport.raw(a1, v89, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_61;
            }
            v87 = env;
            v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v89[1] = v95;
            v89[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_61;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_61;
            }
            v21 = env;
            v101 = NativeSupport.raw(a1, 3, Object.class, 0, v89, v79);
            v101[0] = v70;
            v101[1] = "\u00cf";
            v101[2] = v99;
            v364 = InternalUtil.invokeMethodHandle();
            v364 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v364);
            v364 = sub_46EF4360ED20(a1, 52617, v107);
            // goto LABEL_16;
            // goto LABEL_61;
            // goto LABEL_88;
            v71 = NativeSupport.raw(a1);
        } else {
            v71 = NativeSupport.raw(a1);
        }
        // label LABEL_89:
        v110 = env;
        if (Pl.class == 0) {
            // goto LABEL_161;
        }
        if ((NativeSupport.raw(a1, v71, Pl.class)) == 0) {
            // goto LABEL_162;
        }
        if (((int)(NativeSupport.raw(52621, v364))) != 0) {
            // label LABEL_92:
            v112 = env;
            v113 = NativeSupport.raw(a1, 3, Object.class, 0);
            v113[0] = v71;
            v119 = Long.valueOf();
            v113[1] = v119;
            v120 = Long.valueOf();
            v113[2] = v120;
            v124 = InternalUtil.invokeSpread();
            v126 = env;
            if (NativeSupport.hasException()) {
                v127 = NativeSupport.raw(a1);
                // label LABEL_127:
                v110 = env;
                if (Pl.class == 0) {
                    // goto LABEL_161;
                }
                if ((NativeSupport.raw(a1, v127, Pl.class)) == 0) {
                    // goto LABEL_162;
                }
                // goto LABEL_129;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v124 != 0) {
                    Throw(v124);
                } else {
                    v266 = env;
                    if (NullPointerException.class == 0) {
                        v127 = NativeSupport.raw(a1);
                        // goto LABEL_127;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_106:
            v127 = NativeSupport.exceptionOccurred();
            // goto LABEL_127;
            // goto LABEL_126;
        }
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        if (lookup == 0) {
            // goto LABEL_106;
        }
        v129 = Object.lookup();
        // goto LABEL_106;
        v112 = env;
        if (Class.class == 0) {
            // goto LABEL_126;
        }
        v131 = NativeSupport.raw(a1, 3, Class.class, 0);
        v112 = env;
        // label LABEL_126:
        v127 = NativeSupport.raw(a1);
        // goto LABEL_127;
        NativeSupport.raw(a1, v131, 2, v134);
        if (methodType == 0) {
            // goto LABEL_106;
        }
        v138 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        // goto LABEL_106;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        v140 = env;
        if (self.findStatic == 0) {
            v127 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        v354 = NativeSupport.raw(a1, aBxes);
        v129.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (Pl.class == 0) {
            // goto LABEL_229;
        }
        v145 = env;
        v146 = NativeSupport.raw(a1, 3, Class.class, 0, v354, v138, MethodHandles.Lookup.class);
        v145 = env;
        NativeSupport.raw(a1, v146, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_125:
            v158 = NativeSupport.exceptionOccurred();
            // goto LABEL_275;
        }
        v151 = env;
        if (Long.TYPE == 0) {
            v158 = NativeSupport.raw(a1);
            // goto LABEL_275;
        }
        v153 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v146[1] = v153;
        v146[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_125;
        }
        v157 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        v145 = env;
        v300 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
        v300[0] = v129;
        v300[1] = "\u00cf";
        v300[2] = v157;
        v364 = InternalUtil.invokeMethodHandle();
        v364 = InternalUtil.spreadOf();
        v306 = NewGlobalRef(v364);
        v364 = sub_46EF4360ED20(a1, 52621, v306);
        // goto LABEL_92;
        // goto LABEL_125;
        v158 = NativeSupport.raw(a1);
        // label LABEL_275:
        if ((v158 instanceof Pl) == 0) {
            // goto LABEL_162;
        }
        // goto LABEL_129;
        // label LABEL_88:
        v71 = NativeSupport.raw(a1);
        // goto LABEL_89;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38f8f7f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef38f8f800  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6362;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (fZ.c == 0) {
            // goto LABEL_206;
        }
        v158 = fZ.c.get(v9);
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
        if (fZ.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= fZ.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(fZ.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(fZ.b, v40, 2);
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
        if (fZ.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = fZ.d.get(v158);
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
            if (((int)(NativeSupport.raw(52637, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 52637, v119);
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
            if (((int)(NativeSupport.raw(52639, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 52639, v125);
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
                        if (((int)(NativeSupport.raw(52645, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x5A0066002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 52645, v155);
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
            if (fZ.class == 0) {
                // goto LABEL_185;
            }
            if (fZ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (fZ.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, fZ.class, fZ.d);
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
        if (fZ.c == 0) {
            // goto LABEL_206;
        }
        v158 = fZ.c.putIfAbsent(v9);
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

    // native EA: 0x46ef38f91c40  ((IJIIJ)I)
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

    // native EA: 0x46ef38f91d40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = fZ.a(v73);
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

    // native EA: 0x46ef38f92940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fZ.class == 0) {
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
        if (((int)(NativeSupport.raw(52640, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 52640, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(52642, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 52642, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(52643, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 52643, v86);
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

    // native EA: 0x46ef38f93bb0  ((JJ)I)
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
        if (fZ.class == 0) {
            // goto LABEL_138;
        }
        if (fZ.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fZ.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= fZ.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (fZ.f[0] != 0) {
            // goto LABEL_7;
        }
        if (fZ.class == 0) {
            // goto LABEL_138;
        }
        if (fZ.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fZ.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= fZ.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((fZ.e[0] != 0) && ((fZ.e[0] instanceof String) != 0)) {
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
                    v62 = ((-45) + ((v5 >> 35) & 0x7F)) + ((((-45) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = fZ.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (fZ.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = fZ.e[0].toCharArray();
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
                        if (fZ.class == 0) {
                            break;
                        }
                        if (fZ.f == 0) {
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
                        if (fZ.f == 0) {
                            // goto LABEL_135;
                        }
                        fZ.f[(int)v6] = v50;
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

    // native EA: 0x46ef38f94a70  (()V)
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
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            Object[] v478 = new Object[4];
            Object[] v481 = new Object[4];
            Object[] v483 = new Object[4];
            Object[] v485 = new Object[5];
            Object[] v488 = new Object[5];
            Object[] v491 = new Object[5];
            Object[] v494 = new Object[5];
            Object[] v497 = new Object[5];
            Object[] v500 = new Object[5];
            Object[] v503 = new Object[5];
            Object[] v506 = new Object[5];
            Object[] v509 = new Object[5];
            Object[] v512 = new Object[5];
            Object[] v515 = new Object[8];
            Object[] v518 = new Object[8];
            Object[] v531 = new Object[8];
            Object[] v534 = new Object[8];
            Object[] v537 = new Object[8];
            Object[] v540 = new Object[8];
            Object[] v543 = new Object[8];
            Object[] v546 = new Object[8];
            Object[] v549 = new Object[8];
            Object[] v552 = new Object[4];
            Object[] v553 = new Object[7];
            Object[] v555 = new Object[8];
            Object[] v557 = new Object[8];
            Object[] v559 = new Object[6];
            Object[] v560 = new Object[6];
            Object[] v561 = new Object[6];
            Object[] v562 = new Object[6];
            Object[] v563 = new Object[6];
            Object[] v564 = new Object[6];
            Object[] v565 = new Object[6];
            Object[] v566 = new Object[6];
            Object[] v567 = new Object[6];
            Object[] v568 = new Object[6];
            Object[] v569 = new Object[6];
            Object[] v570 = new Object[6];
            Object[] v571 = new Object[6];
            Object[] v572 = new Object[6];
            Object[] v573 = new Object[6];
            Object[] v574 = new Object[6];
            Object[] v575 = new Object[6];
            Object[] v576 = new Object[6];
            Object[] v577 = new Object[6];
            Object[] v578 = new Object[11];
            Object[] v580 = new Object[13];

        if (((int)(NativeSupport.raw(52647, v375))) != 0) {
            if (fZ.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x7800540010002F);
            v375 = v35.intern();
            v37 = NewGlobalRef(v375);
            v375 = sub_46EF4360ED20(env, 52647, v37);
            if (fZ.e != 0) {
                // label LABEL_7:
                fZ.e[0] = v375;
                if (((int)(NativeSupport.raw(52648, v374))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x4F00310009002E);
                    v374 = v39.intern();
                    v41 = NewGlobalRef(v374);
                    v374 = sub_46EF4360ED20(env, 52648, v41);
                }
                fZ.e[1] = v374;
                if (((int)(NativeSupport.raw(52649, v373))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x3F001C00270064);
                    v373 = v42.intern();
                    v44 = NewGlobalRef(v373);
                    v373 = sub_46EF4360ED20(env, 52649, v44);
                }
                fZ.e[2] = v373;
                fZ.e[3] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(52651, v372))) != 0) {
                    if (fZ.f != 0) {
                        // label LABEL_23:
                        fZ.f[3] = v372;
                        fZ.e[4] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(52652, v371))) != 0) {
                            if (fZ.f != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v371 = v48.intern();
                            v50 = NewGlobalRef(v371);
                            v371 = sub_46EF4360ED20(env, 52652, v50);
                            if (fZ.f != 0) {
                                // label LABEL_33:
                                fZ.f[4] = v371;
                                if (((int)(NativeSupport.raw(52654, v370))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x56006F00530021);
                                    v370 = v51.intern();
                                    v53 = NewGlobalRef(v370);
                                    v370 = sub_46EF4360ED20(env, 52654, v53);
                                }
                                fZ.e[5] = v370;
                                if (((int)(NativeSupport.raw(52655, v369))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x1002700510000);
                                    v369 = v54.intern();
                                    v56 = NewGlobalRef(v369);
                                    v369 = sub_46EF4360ED20(env, 52655, v56);
                                }
                                fZ.e[6] = v369;
                                if (((int)(NativeSupport.raw(52656, v368))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v368 = v57.intern();
                                    v59 = NewGlobalRef(v368);
                                    v368 = sub_46EF4360ED20(env, 52656, v59);
                                }
                                fZ.e[7] = v368;
                                if (((int)(NativeSupport.raw(52657, v367))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x7A000800710062);
                                    v367 = v60.intern();
                                    v62 = NewGlobalRef(v367);
                                    v367 = sub_46EF4360ED20(env, 52657, v62);
                                }
                                fZ.e[8] = v367;
                                if (((int)(NativeSupport.raw(52658, v366))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x6E004E0014007A);
                                    v366 = v63.intern();
                                    v65 = NewGlobalRef(v366);
                                    v366 = sub_46EF4360ED20(env, 52658, v65);
                                }
                                fZ.e[9] = v366;
                                if (((int)(NativeSupport.raw(52660, v365))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x6B00750048000F);
                                    v365 = v66.intern();
                                    v68 = NewGlobalRef(v365);
                                    v365 = sub_46EF4360ED20(env, 52660, v68);
                                }
                                fZ.e[10] = v365;
                                if (((int)(NativeSupport.raw(52661, v364))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x53005E0039001A);
                                    v364 = v69.intern();
                                    v71 = NewGlobalRef(v364);
                                    v364 = sub_46EF4360ED20(env, 52661, v71);
                                }
                                fZ.e[11] = v364;
                                if (((int)(NativeSupport.raw(52662, v363))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x2E0061002A0060);
                                    v363 = v72.intern();
                                    v74 = NewGlobalRef(v363);
                                    v363 = sub_46EF4360ED20(env, 52662, v74);
                                }
                                fZ.e[12] = v363;
                                if (((int)(NativeSupport.raw(52663, v362))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x70002100120017);
                                    v362 = v75.intern();
                                    v77 = NewGlobalRef(v362);
                                    v362 = sub_46EF4360ED20(env, 52663, v77);
                                }
                                fZ.e[13] = v362;
                                if (((int)(NativeSupport.raw(52664, v361))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x560049001F0051);
                                    v361 = v78.intern();
                                    v80 = NewGlobalRef(v361);
                                    v361 = sub_46EF4360ED20(env, 52664, v80);
                                }
                                fZ.e[14] = v361;
                                if (((int)(NativeSupport.raw(52665, v360))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x6005D0060005D);
                                    v360 = v81.intern();
                                    v83 = NewGlobalRef(v360);
                                    v360 = sub_46EF4360ED20(env, 52665, v83);
                                }
                                fZ.e[15] = v360;
                                if (((int)(NativeSupport.raw(52666, v359))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x11000400720003);
                                    v359 = v85.intern();
                                    v87 = NewGlobalRef(v359);
                                    v359 = sub_46EF4360ED20(env, 52666, v87);
                                }
                                fZ.e[16] = v359;
                                if (((int)(NativeSupport.raw(52667, v358))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x33006B000B0007);
                                    v358 = v89.intern();
                                    v91 = NewGlobalRef(v358);
                                    v358 = sub_46EF4360ED20(env, 52667, v91);
                                }
                                fZ.e[17] = v358;
                                if (((int)(NativeSupport.raw(52668, v357))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x5C0029004F006B);
                                    v357 = v93.intern();
                                    v95 = NewGlobalRef(v357);
                                    v357 = sub_46EF4360ED20(env, 52668, v95);
                                }
                                fZ.e[18] = v357;
                                if (((int)(NativeSupport.raw(52669, v356))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x3E004400210057);
                                    v356 = v97.intern();
                                    v99 = NewGlobalRef(v356);
                                    v356 = sub_46EF4360ED20(env, 52669, v99);
                                }
                                fZ.e[19] = v356;
                                if (((int)(NativeSupport.raw(52670, v355))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x2600750021007F);
                                    v355 = v101.intern();
                                    v103 = NewGlobalRef(v355);
                                    v355 = sub_46EF4360ED20(env, 52670, v103);
                                }
                                fZ.e[20] = v355;
                                if (((int)(NativeSupport.raw(52671, v354))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x73003700530006);
                                    v354 = v105.intern();
                                    v107 = NewGlobalRef(v354);
                                    v354 = sub_46EF4360ED20(env, 52671, v107);
                                }
                                fZ.e[21] = v354;
                                if (((int)(NativeSupport.raw(52672, v353))) != 0) {
                                } else {
                                    __rdtsc();
                                    v109 = NativeSupport.newString(&0x10005900040055);
                                    v353 = v109.intern();
                                    v111 = NewGlobalRef(v353);
                                    v353 = sub_46EF4360ED20(env, 52672, v111);
                                }
                                fZ.e[22] = v353;
                                if (((int)(NativeSupport.raw(52673, v352))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(&0x440033005D0070);
                                    v352 = v113.intern();
                                    v115 = NewGlobalRef(v352);
                                    v352 = sub_46EF4360ED20(env, 52673, v115);
                                }
                                fZ.e[23] = v352;
                                if (((int)(NativeSupport.raw(52674, v351))) != 0) {
                                } else {
                                    __rdtsc();
                                    v117 = NativeSupport.newString(&0x19007800790063);
                                    v351 = v117.intern();
                                    v119 = NewGlobalRef(v351);
                                    v351 = sub_46EF4360ED20(env, 52674, v119);
                                }
                                fZ.e[24] = v351;
                                if (((int)(NativeSupport.raw(52675, v350))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(&0x5001500340032);
                                    v350 = v121.intern();
                                    v123 = NewGlobalRef(v350);
                                    v350 = sub_46EF4360ED20(env, 52675, v123);
                                }
                                fZ.e[25] = v350;
                                if (((int)(NativeSupport.raw(52676, v349))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v349 = v125.intern();
                                    v127 = NewGlobalRef(v349);
                                    v349 = sub_46EF4360ED20(env, 52676, v127);
                                }
                                fZ.e[26] = v349;
                                if (((int)(NativeSupport.raw(52677, v348))) != 0) {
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
                                    v129 = NativeSupport.newString(stack);
                                    v348 = v129.intern();
                                    v131 = NewGlobalRef(v348);
                                    v348 = sub_46EF4360ED20(env, 52677, v131);
                                }
                                fZ.e[27] = v348;
                                if (((int)(NativeSupport.raw(52678, v347))) != 0) {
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
                                    v133 = NativeSupport.newString(stack);
                                    v347 = v133.intern();
                                    v135 = NewGlobalRef(v347);
                                    v347 = sub_46EF4360ED20(env, 52678, v135);
                                }
                                fZ.e[28] = v347;
                                if (((int)(NativeSupport.raw(52679, v346))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v346 = v137.intern();
                                    v139 = NewGlobalRef(v346);
                                    v346 = sub_46EF4360ED20(env, 52679, v139);
                                }
                                fZ.e[29] = v346;
                                if (((int)(NativeSupport.raw(52681, v345))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v345 = v141.intern();
                                    v143 = NewGlobalRef(v345);
                                    v345 = sub_46EF4360ED20(env, 52681, v143);
                                }
                                fZ.e[30] = v345;
                                if (((int)(NativeSupport.raw(52684, v344))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v344 = v145.intern();
                                    v147 = NewGlobalRef(v344);
                                    v344 = sub_46EF4360ED20(env, 52684, v147);
                                }
                                fZ.e[31] = v344;
                                if (((int)(NativeSupport.raw(52686, v343))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v343 = v149.intern();
                                    v151 = NewGlobalRef(v343);
                                    v343 = sub_46EF4360ED20(env, 52686, v151);
                                }
                                fZ.e[32] = v343;
                                if (((int)(NativeSupport.raw(52687, v342))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v153 = NativeSupport.newString(stack);
                                    v342 = v153.intern();
                                    v155 = NewGlobalRef(v342);
                                    v342 = sub_46EF4360ED20(env, 52687, v155);
                                }
                                fZ.e[33] = v342;
                                if (((int)(NativeSupport.raw(52688, v341))) != 0) {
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
                                    v157 = NativeSupport.newString(stack);
                                    v341 = v157.intern();
                                    v159 = NewGlobalRef(v341);
                                    v341 = sub_46EF4360ED20(env, 52688, v159);
                                }
                                fZ.e[34] = v341;
                                if (((int)(NativeSupport.raw(52689, v340))) != 0) {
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
                                    v161 = NativeSupport.newString(stack);
                                    v340 = v161.intern();
                                    v163 = NewGlobalRef(v340);
                                    v340 = sub_46EF4360ED20(env, 52689, v163);
                                }
                                fZ.e[35] = v340;
                                if (((int)(NativeSupport.raw(52690, v339))) != 0) {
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
                                    v165 = NativeSupport.newString(stack);
                                    v339 = v165.intern();
                                    v167 = NewGlobalRef(v339);
                                    v339 = sub_46EF4360ED20(env, 52690, v167);
                                }
                                fZ.e[36] = v339;
                                if (((int)(NativeSupport.raw(52691, v338))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v169 = NativeSupport.newString(stack);
                                    v338 = v169.intern();
                                    v171 = NewGlobalRef(v338);
                                    v338 = sub_46EF4360ED20(env, 52691, v171);
                                }
                                fZ.e[37] = v338;
                                if (((int)(NativeSupport.raw(52692, v337))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v337 = v173.intern();
                                    v175 = NewGlobalRef(v337);
                                    v337 = sub_46EF4360ED20(env, 52692, v175);
                                }
                                fZ.e[38] = v337;
                                if (((int)(NativeSupport.raw(52693, v336))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v177 = NativeSupport.newString(stack);
                                    v336 = v177.intern();
                                    v179 = NewGlobalRef(v336);
                                    v336 = sub_46EF4360ED20(env, 52693, v179);
                                }
                                fZ.e[39] = v336;
                                if (((int)(NativeSupport.raw(52694, v335))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v181 = NativeSupport.newString(stack);
                                    v335 = v181.intern();
                                    v183 = NewGlobalRef(v335);
                                    v335 = sub_46EF4360ED20(env, 52694, v183);
                                }
                                fZ.e[40] = v335;
                                if (((int)(NativeSupport.raw(52695, v334))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v185 = NativeSupport.newString(stack);
                                    v334 = v185.intern();
                                    v187 = NewGlobalRef(v334);
                                    v334 = sub_46EF4360ED20(env, 52695, v187);
                                }
                                fZ.e[41] = v334;
                                if (((int)(NativeSupport.raw(52696, v333))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v189 = NativeSupport.newString(stack);
                                    v333 = v189.intern();
                                    v191 = NewGlobalRef(v333);
                                    v333 = sub_46EF4360ED20(env, 52696, v191);
                                }
                                fZ.e[42] = v333;
                                if (((int)(NativeSupport.raw(52698, v332))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v193 = NativeSupport.newString(stack);
                                    v332 = v193.intern();
                                    v195 = NewGlobalRef(v332);
                                    v332 = sub_46EF4360ED20(env, 52698, v195);
                                }
                                fZ.e[43] = v332;
                                if (((int)(NativeSupport.raw(52699, v331))) != 0) {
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
                                    v197 = NativeSupport.newString(stack);
                                    v331 = v197.intern();
                                    v199 = NewGlobalRef(v331);
                                    v331 = sub_46EF4360ED20(env, 52699, v199);
                                }
                                fZ.e[44] = v331;
                                if (((int)(NativeSupport.raw(52701, v330))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v201 = NativeSupport.newString(stack);
                                    v330 = v201.intern();
                                    v203 = NewGlobalRef(v330);
                                    v330 = sub_46EF4360ED20(env, 52701, v203);
                                }
                                fZ.e[45] = v330;
                                if (((int)(NativeSupport.raw(52703, v329))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v205 = NativeSupport.newString(stack);
                                    v329 = v205.intern();
                                    v207 = NewGlobalRef(v329);
                                    v329 = sub_46EF4360ED20(env, 52703, v207);
                                }
                                fZ.e[46] = v329;
                                if (((int)(NativeSupport.raw(52704, v328))) != 0) {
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
                                    v209 = NativeSupport.newString(stack);
                                    v328 = v209.intern();
                                    v211 = NewGlobalRef(v328);
                                    v328 = sub_46EF4360ED20(env, 52704, v211);
                                }
                                fZ.e[47] = v328;
                                if (((int)(NativeSupport.raw(52706, v327))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v213 = NativeSupport.newString(stack);
                                    v327 = v213.intern();
                                    v215 = NewGlobalRef(v327);
                                    v327 = sub_46EF4360ED20(env, 52706, v215);
                                }
                                fZ.e[48] = v327;
                                if (((int)(NativeSupport.raw(52708, v326))) != 0) {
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
                                    v217 = NativeSupport.newString(stack);
                                    v326 = v217.intern();
                                    v219 = NewGlobalRef(v326);
                                    v326 = sub_46EF4360ED20(env, 52708, v219);
                                }
                                fZ.e[49] = v326;
                                if (((int)(NativeSupport.raw(52711, v325))) != 0) {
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
                                    v221 = NativeSupport.newString(stack);
                                    v325 = v221.intern();
                                    v223 = NewGlobalRef(v325);
                                    v325 = sub_46EF4360ED20(env, 52711, v223);
                                }
                                fZ.e[50] = v325;
                                if (((int)(NativeSupport.raw(52712, v324))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v225 = NativeSupport.newString(stack);
                                    v324 = v225.intern();
                                    v227 = NewGlobalRef(v324);
                                    v324 = sub_46EF4360ED20(env, 52712, v227);
                                }
                                fZ.e[51] = v324;
                                if (((int)(NativeSupport.raw(52713, v323))) != 0) {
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
                                    v229 = NativeSupport.newString(stack);
                                    v323 = v229.intern();
                                    v231 = NewGlobalRef(v323);
                                    v323 = sub_46EF4360ED20(env, 52713, v231);
                                }
                                fZ.e[52] = v323;
                                if (((int)(NativeSupport.raw(52716, v322))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v233 = NativeSupport.newString(stack);
                                    v322 = v233.intern();
                                    v235 = NewGlobalRef(v322);
                                    v322 = sub_46EF4360ED20(env, 52716, v235);
                                }
                                fZ.e[53] = v322;
                                if (((int)(NativeSupport.raw(52718, v321))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v237 = NativeSupport.newString(stack);
                                    v321 = v237.intern();
                                    v239 = NewGlobalRef(v321);
                                    v321 = sub_46EF4360ED20(env, 52718, v239);
                                }
                                fZ.e[54] = v321;
                                if (((int)(NativeSupport.raw(52719, v320))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v241 = NativeSupport.newString(stack);
                                    v320 = v241.intern();
                                    v243 = NewGlobalRef(v320);
                                    v320 = sub_46EF4360ED20(env, 52719, v243);
                                }
                                fZ.e[55] = v320;
                                if (((int)(NativeSupport.raw(52720, v319))) != 0) {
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
                                    v245 = NativeSupport.newString(&0x4100230008006F);
                                    v319 = v245.intern();
                                    v247 = NewGlobalRef(v319);
                                    v319 = sub_46EF4360ED20(env, 52720, v247);
                                }
                                fZ.e[56] = v319;
                                if (((int)(NativeSupport.raw(52722, v318))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v249 = NativeSupport.newString(stack);
                                    v318 = v249.intern();
                                    v251 = NewGlobalRef(v318);
                                    v318 = sub_46EF4360ED20(env, 52722, v251);
                                }
                                fZ.e[57] = v318;
                                if (((int)(NativeSupport.raw(52725, v317))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v253 = NativeSupport.newString(stack);
                                    v317 = v253.intern();
                                    v255 = NewGlobalRef(v317);
                                    v317 = sub_46EF4360ED20(env, 52725, v255);
                                }
                                fZ.e[58] = v317;
                                if (((int)(NativeSupport.raw(52727, v316))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v257 = NativeSupport.newString(stack);
                                    v316 = v257.intern();
                                    v259 = NewGlobalRef(v316);
                                    v316 = sub_46EF4360ED20(env, 52727, v259);
                                }
                                fZ.e[59] = v316;
                                if (((int)(NativeSupport.raw(52729, v315))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v261 = NativeSupport.newString(stack);
                                    v315 = v261.intern();
                                    v263 = NewGlobalRef(v315);
                                    v315 = sub_46EF4360ED20(env, 52729, v263);
                                }
                                fZ.e[60] = v315;
                                if (((int)(NativeSupport.raw(52730, v314))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v265 = NativeSupport.newString(stack);
                                    v314 = v265.intern();
                                    v267 = NewGlobalRef(v314);
                                    v314 = sub_46EF4360ED20(env, 52730, v267);
                                }
                                fZ.e[61] = v314;
                                if (((int)(NativeSupport.raw(52732, v313))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v269 = NativeSupport.newString(stack);
                                    v313 = v269.intern();
                                    v271 = NewGlobalRef(v313);
                                    v313 = sub_46EF4360ED20(env, 52732, v271);
                                }
                                fZ.e[62] = v313;
                                if (((int)(NativeSupport.raw(52734, v312))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v273 = NativeSupport.newString(stack);
                                    v312 = v273.intern();
                                    v275 = NewGlobalRef(v312);
                                    v312 = sub_46EF4360ED20(env, 52734, v275);
                                }
                                fZ.e[63] = v312;
                                if (((int)(NativeSupport.raw(52736, v311))) != 0) {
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
                                    v277 = NativeSupport.newString(stack);
                                    v311 = v277.intern();
                                    v279 = NewGlobalRef(v311);
                                    v311 = sub_46EF4360ED20(env, 52736, v279);
                                }
                                fZ.e[64] = v311;
                                if (((int)(NativeSupport.raw(52737, v310))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v281 = NativeSupport.newString(stack);
                                    v310 = v281.intern();
                                    v283 = NewGlobalRef(v310);
                                    v310 = sub_46EF4360ED20(env, 52737, v283);
                                }
                                fZ.e[65] = v310;
                                if (((int)(NativeSupport.raw(52738, v309))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v285 = NativeSupport.newString(stack);
                                    v309 = v285.intern();
                                    v287 = NewGlobalRef(v309);
                                    v309 = sub_46EF4360ED20(env, 52738, v287);
                                }
                                fZ.e[66] = v309;
                                if (((int)(NativeSupport.raw(52740, v308))) != 0) {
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
                                    v289 = NativeSupport.newString(stack);
                                    v308 = v289.intern();
                                    v291 = NewGlobalRef(v308);
                                    v308 = sub_46EF4360ED20(env, 52740, v291);
                                }
                                fZ.e[67] = v308;
                                if (((int)(NativeSupport.raw(52743, v307))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v293 = NativeSupport.newString(stack);
                                    v307 = v293.intern();
                                    v295 = NewGlobalRef(v307);
                                    v307 = sub_46EF4360ED20(env, 52743, v295);
                                }
                                fZ.e[68] = v307;
                                if (((int)(NativeSupport.raw(52746, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v297 = NativeSupport.newString(stack);
                                    v306 = v297.intern();
                                    v299 = NewGlobalRef(v306);
                                    v306 = sub_46EF4360ED20(env, 52746, v299);
                                }
                                fZ.e[69] = v306;
                                if (((int)(NativeSupport.raw(52747, v305))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v301 = NativeSupport.newString(stack);
                                    v305 = v301.intern();
                                    v303 = NewGlobalRef(v305);
                                    v305 = sub_46EF4360ED20(env, 52747, v303);
                                }
                                fZ.e[70] = v305;
                                return;
                            }
                        }
                        // label LABEL_91:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v372 = v45.intern();
                    v47 = NewGlobalRef(v372);
                    v372 = sub_46EF4360ED20(env, 52651, v47);
                    if (fZ.f != 0) {
                        // goto LABEL_23;
                    }
                }
                // goto LABEL_91;
            }
        }
        // goto LABEL_91;
    }

    // native EA: 0x46ef38f9bdc0  ((JJ)Ljava/lang/Class;)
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

        v53 = fZ.a(arg0);
        v54 = v53;
        if (fZ.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= fZ.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((fZ.e[0] == 0) || (v15 = fZ.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((fZ.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (fZ.class == 0) {
            // goto LABEL_41;
        }
        if (fZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (fZ.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, fZ.class, fZ.f);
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
        if (fZ.class == 0) {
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
        if (fZ.class == 0) {
            // goto LABEL_41;
        }
        if (fZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, fZ.class, fZ.e);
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

    // native EA: 0x46ef38f9c5a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38f9ca20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (fZ.class == 0) {
            // goto LABEL_4;
        }
        if (fZ.a == 0) {
            // goto LABEL_4;
        }
        v30 = fZ.a(arg0);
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
                if (fZ.class == 0) {
                    // goto LABEL_4;
                }
                if (fZ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = fZ.b(v30);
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

    // native EA: 0x46ef38f9ce00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (fZ.class == 0) {
            // goto LABEL_4;
        }
        if (fZ.a == 0) {
            // goto LABEL_4;
        }
        v150 = fZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fZ.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (fZ.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= fZ.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (fZ.e[0] != 0) {
            v16 = fZ.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (fZ.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (fZ.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < fZ.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (fZ.f[0] != 0) {
                        v150 = fZ.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (fZ.f[0] != 0) {
                            v150 = fZ.f[0].substring(v151);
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
                            if (fZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = fZ.b(v150);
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
                            if (fZ.f[0] != 0) {
                                v150 = fZ.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (fZ.f[0] != 0) {
                                    v150 = fZ.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (fZ.f[0] != 0) {
                                        v150 = fZ.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = fZ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (fZ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = fZ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (fZ.e == 0) {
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
                                                if (fZ.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                fZ.e[(int)v151] = v124;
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
                                                        if (fZ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (fZ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = fZ.b(v150);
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
                                            if (fZ.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fZ.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(52680, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 52680, v94);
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
                                                if (((int)(NativeSupport.raw(52683, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 52683, v148);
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
                                            if (fZ.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fZ.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = fZ.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (fZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (fZ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = fZ.b(&0x6B93FBAA3A26E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = fZ.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (fZ.class == 0) {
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
        v108 = fZ.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (fZ.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = fZ.e[0].getKey();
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

    // native EA: 0x46ef38f9ede0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38f9f560  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (fZ.class == 0) {
            // goto LABEL_4;
        }
        if (fZ.a == 0) {
            // goto LABEL_4;
        }
        v37 = fZ.a(arg0);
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
                if (fZ.class == 0) {
                    // goto LABEL_4;
                }
                if (fZ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = fZ.b(v37);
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

    // native EA: 0x46ef38f9f9c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (fZ.class == 0) {
            // goto LABEL_4;
        }
        if (fZ.a == 0) {
            // goto LABEL_4;
        }
        v315 = fZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fZ.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (fZ.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= fZ.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((fZ.e[0] == 0) || (v16 = fZ.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = fZ.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (fZ.e[0] != 0) {
                v315 = fZ.e[0].getKey();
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
        if (fZ.class == 0) {
            // goto LABEL_4;
        }
        if (fZ.b == 0) {
            // goto LABEL_4;
        }
        v315 = fZ.b(v315);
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
                if (fZ.class == 0) {
                    // goto LABEL_4;
                }
                if (fZ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = fZ.b(v315);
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
        if (fZ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (fZ.a == 0) {
                // goto LABEL_4;
            }
            v315 = fZ.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(52697, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 52697, v105);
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
                v315 = fZ.b(&0x6B93FBAA3A26E);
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
                            if (fZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = fZ.b(v315);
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
                        if (fZ.e == 0) {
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
                        if (fZ.e == 0) {
                            // goto LABEL_289;
                        }
                        fZ.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(52700, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 52700, v172);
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
                        if (((int)(NativeSupport.raw(52702, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 52702, v197);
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
                        if (fZ.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fZ.e[0].getName();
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
                        if (fZ.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fZ.e[0].getName();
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
                                if (((int)(NativeSupport.raw(52705, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 52705, v223);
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
                        if (fZ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (fZ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = fZ.b(&0x6B93FBAA3A26E);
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
            if (fZ.class == 0) {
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

    // native EA: 0x46ef38fa2ee0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 74)) > 0x2E) || (, !(_bittest64(&0x500000000001, (int)(v139 - 74))))) {
            if (((int)v139) != 220) {
                if (fZ.class == 0) {
                    // goto LABEL_19;
                }
                if (fZ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (fZ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, fZ.class, fZ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (fZ.e == 0) {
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
                v139 = NativeSupport.raw(a1, fZ.class, fZ.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (fZ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, fZ.class, fZ.a, arg4);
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
                                    if (v139 == 207) {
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
        if (fZ.class == 0) {
            // goto LABEL_19;
        }
        if (fZ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, fZ.class, fZ.c, arg4);
        v20 = env;
        if (fZ.e == 0) {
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
        v139 = NativeSupport.raw(a1, fZ.class, fZ.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (fZ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, fZ.class, fZ.a, arg4);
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
                            case 220:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 118:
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
        if (((int)(NativeSupport.raw(52707, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 52707, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(52709, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 52709, v111);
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
        if (((int)(NativeSupport.raw(52710, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 52710, v114);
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

    // native EA: 0x46ef38fa4cf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = fZ.a(arg0);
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

    // native EA: 0x46ef38fa5370  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fZ.class == 0) {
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
        if (fZ.class == 0) {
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
        if (((int)(NativeSupport.raw(52714, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 52714, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(52715, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 52715, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(52717, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 52717, v79);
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
            super.<init>(v86, fZ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38fa6520  (()V)
    // lift confidence: low
    private static void _07ab6549e65cd2287e36d77f61e26bd3() {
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
            int v107;
            int v114;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v164;
            long v169;
            long v171;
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
            int v198;
            long v207;
            long v214;
            long v215;
            long v216;
            long v217;
            long v231;
            long v232;
            long v233;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            int v269;
            Object[] v270 = new Object[2];
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[4];
            Object[] v277 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v214 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v214 == 0) {
            // goto LABEL_235;
        }
        v214 = v214.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.kl == 0) {
            // goto LABEL_4;
        }
        v214 = odd.kl(v214);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fZ.class == 0) {
            // goto LABEL_4;
        }
        if (fZ.a == 0) {
            // goto LABEL_4;
        }
        fZ.a = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 71;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v214 = new Object[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (fZ.e == 0) {
            // goto LABEL_4;
        }
        fZ.e = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 71;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v214 = new String[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (fZ.f == 0) {
            // goto LABEL_4;
        }
        fZ.f = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fZ.a == 0) {
            // goto LABEL_4;
        }
        fZ.a();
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
        v216.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v216);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fZ.class == 0) {
            // goto LABEL_4;
        }
        if (fZ.d == 0) {
            // goto LABEL_4;
        }
        fZ.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fZ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = fZ.a ^ 0x4933C942BD57;
        if (((int)(NativeSupport.raw(52724, v240))) != 0) {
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
            v240 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v240);
            v31 = sub_46EF4360ED20(env, 52724, v51);
        }
        v214 = Cipher.getInstance(v31);
        v215 = (int)(((int)(v214 >>> 32)) >>> 32);
        v215 = 2;
        if (((int)(NativeSupport.raw(52726, v239))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v239 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v239);
            v36 = sub_46EF4360ED20(env, 52726, v54);
        }
        v216.m256i_i64[0] = v36;
        v216.m256i_i64[0] = SecretKeyFactory.getInstance(v216);
        v216.m256i_i32[2] = 8;
        v40 = new byte[8];
        v216.m256i_i64[1] = v40;
        if (v40 != 0) {
            v216.m256i_i64[2] = v40;
            v216.m256i_i32[6] = 0;
            v42 = HIBYTE(fZ.a);
            v217 = (int)(((int)(v42 >>> 32)) >>> 32);
            v217 = (byte)v42;
            if ((v216.m256i_i32[6] >= v40.length) || (v216.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v216.m256i_u32[6], 1, v217);
            do {
                v216.m256i_i64[2] = v216.m256i_i64[1];
                v216.m256i_i32[6] = 1;
                v217 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v216.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v216.m256i_i64[1].length;
                if ((v216.m256i_i32[6] >= v59) || (v216.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                if (0 >= 0xFF) {
                    v269 = *v216.m256i_i8;
                    *v216.m256i_i8 = v269;
                } else {
                    v56 = 0 + 1;
                }
                v216.m256i_i32[4] = ++v46;
                v216.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = new DESKeySpec();
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v216.m256i_u64[2]) = *(v216.m256i_u64[1]);
            v216.m256i_i64[1] = v216.m256i_i64[3];
            v216.m256i_i64[2] = v216.m256i_i64[3];
            v216.m256i_i64[3] = v216.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v216.m256i_i64[0] = v216.m256i_i64[0].generateSecret(v216.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v216.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = v66;
            v216.m256i_i32[6] = 8;
            v216.m256i_i64[3] = new byte[8];
            if (v216.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v214 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v214.init(v215);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v214 = 5;
            v71 = new long[5];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v214 = 0;
            if (((int)(NativeSupport.raw(52728, v238))) != 0) {
            } else {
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
                v238 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v238);
                v73 = sub_46EF4360ED20(env, 52728, v76);
            }
            v214 = sub_46EF4360F510(env, v73);
            v215 = 0;
            v216.m256i_i32[0] = 8;
            // label LABEL_96:
            v231 = v56;
            v233 = 8;
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v214 = v73.substring(v215);
            if (((int)(NativeSupport.raw(52731, v237))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v237 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v237);
                v83 = sub_46EF4360ED20(env, 52731, v86);
            }
            if (v214 != 0) {
                v214 = v214.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v215 = 0;
                v216.m256i_i64[0] = v214;
                v216.m256i_i32[2] = 0;
                if (v214 != 0) {
                    if ((v216.m256i_i32[2] < v214.length) && (v216.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v214, 0);
                        v216.m256i_i32[0] = *(v90 + v216.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v214, v90, 2);
                        v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                        v216.m256i_i64[1] = v214;
                        v216.m256i_i32[4] = 1;
                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v214, 0);
                            v216.m256i_i32[2] = *(v92 + v216.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v214, v92, 2);
                            v216.m256i_i64[2] = 2;
                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                            v216.m256i_i64[1] = v214;
                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v214, 0);
                                v216.m256i_i32[2] = *(v94 + v216.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v214, v94, 2);
                                v216.m256i_i64[2] = 3;
                                v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                v216.m256i_i64[1] = v214;
                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v214, 0);
                                    v216.m256i_i32[2] = *(v96 + v216.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v214, v96, 2);
                                    v216.m256i_i64[2] = 4;
                                    v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                    v216.m256i_i64[1] = v214;
                                    if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v214, 0);
                                        v216.m256i_i32[2] = *(v98 + v216.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v214, v98, 2);
                                        v216.m256i_i64[2] = 5;
                                        v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                        v216.m256i_i64[1] = v214;
                                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v214, 0);
                                            v216.m256i_i32[2] = *(v100 + v216.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v214, v100, 2);
                                            v216.m256i_i64[2] = 6;
                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                            v216.m256i_i64[1] = v214;
                                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v214, 0);
                                                v216.m256i_i32[2] = *(v102 + v216.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v214, v102, 2);
                                                v216.m256i_i64[2] = 7;
                                                v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                v216.m256i_i64[1] = v214;
                                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v214, 0);
                                                    v216.m256i_i32[2] = *(v104 + v216.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v214, v104, 2);
                                                    v216.m256i_i64[0] = v216.m256i_u8[8];
                                                    v216.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                    v216.m256i_i64[0] = v216.m256i_i64[2];
                                                    v216.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v216.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v232 = v233;
                                                            v233 = v214;
                                                            v216.m256i_i64[2] = v106;
                                                            v216.m256i_i32[6] = 0;
                                                            v217 = (int)(SHIBYTE(v216.m256i_u64[1]));
                                                            v119 = jni_558(env);
                                                            if (v216.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v216.m256i_u32[6], 1, v217, String.class);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v217 = (int)(SBYTE6(v216.m256i_u64[1]));
                                                            v121 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v121) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 2;
                                                            v217 = (int)(SBYTE5(v216.m256i_u64[1]));
                                                            v123 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v123) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 3;
                                                            v125 = (int)(v216.m256i_u64[1] >>> 32);
                                                            v125 = SBYTE4(v216.m256i_u64[1]);
                                                            v126 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v125);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 4;
                                                            v128 = v216.m256i_u64[1] >> 24;
                                                            v128 = SBYTE3(v216.m256i_u64[1]);
                                                            v129 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v128);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 5;
                                                            v131 = v216.m256i_u64[1] >> 16;
                                                            v131 = SBYTE2(v216.m256i_u64[1]);
                                                            v132 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v131);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 6;
                                                            v134 = v216.m256i_u64[1] >> 8;
                                                            v134 = SBYTE1(v216.m256i_u64[1]);
                                                            v135 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v134);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 7;
                                                            v217 = (int)(((int)(v216.m256i_u64[1] >>> 32)) >>> 32);
                                                            v217 = (byte)v216.m256i_u64[1];
                                                            v137 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v137) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216.m256i_i64[1] = v216.m256i_i64[1].doFinal(v216.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v216.m256i_i32[4] = 0;
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v141 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[4] >= v141) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[2] = *(v142 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v142, 2);
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u32[2]) << 56;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v143 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v143) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v144 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v144, 2);
                                                            v216.m256i_i64[3] = 2;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 48;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v145 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v145) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v146 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v146, 2);
                                                            v216.m256i_i64[3] = 3;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 40;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v147 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v147) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v148 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v148, 2);
                                                            v216.m256i_i64[3] = 4;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 32;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v149 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v149) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v150 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v150, 2);
                                                            v216.m256i_i64[3] = 5;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i32[4] << 24);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v151 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v151) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v152 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v152, 2);
                                                            v216.m256i_i64[3] = 6;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16] << 16;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v153 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v153) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v154 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v154, 2);
                                                            v216.m256i_i64[3] = 7;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i16[8] << 8);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v155 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v155) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v156 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v156, 2);
                                                            v216.m256i_i64[3] = 255;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16];
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            if (v231 >= 0xFF) {
                                                            } else {
                                                                v157 = v231 + 1;
                                                            }
                                                            if (v216.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v215) >= v71.length) || (((int)v215) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v215, 1, v216.m256i_i64[0], Cipher.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) < ((int)v233)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v56 = v157 + 1;
                                                                    }
                                                                    v215 = v232;
                                                                    v198 = v232 + 8;
                                                                    v216.m256i_i32[0] = v232 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(52733, v236))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v169 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v236 = v169.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v171 = NewGlobalRef(v236);
                                                                    v164 = sub_46EF4360ED20(env, 52733, v171);
                                                                }
                                                                v214 = sub_46EF4360F510(env, v164);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v214 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v164) >= v214.length) || (((int)v164) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v164, 1, v216.m256i_i64[0], String.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) >= ((int)v233)) {
                                                                    fZ.b = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        fZ.c = v207;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v232 = 0;
                                                            v215 = v232;
                                                            v114 = v232 + 8;
                                                            v216.m256i_i32[0] = v114;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v164 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v164.substring(v215);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(52735, v235))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v235 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v235);
                                                                v175 = sub_46EF4360ED20(env, 52735, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v214.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v215 = v107;
                                                            v216.m256i_i64[0] = v214;
                                                            v216.m256i_i32[2] = 0;
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v216.m256i_i32[2] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[0] = *(v181 + v216.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v214, v181, 2);
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i32[4] = 1;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v183 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v183, 2);
                                                            v216.m256i_i64[2] = 2;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v185 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v185, 2);
                                                            v216.m256i_i64[2] = 3;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v187 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v187, 2);
                                                            v216.m256i_i64[2] = 4;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v189 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v189, 2);
                                                            v216.m256i_i64[2] = 5;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v191 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v191, 2);
                                                            v216.m256i_i64[2] = 6;
                                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v193 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v193, 2);
                                                            v216.m256i_i64[2] = 7;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                            v216.m256i_i64[1] = v214;
                                                            if ((v216.m256i_i32[4] >= v214.length) || (v216.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v195 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v195, 2);
                                                            *v216.m256i_i8 = v216.m256i_u8[8] | ((int)v216.m256i_u64[0]);
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            v216.m256i_i32[2] = 8;
                                                            v216.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v216.m256i_i64[1] == 0) {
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
