package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Mi
public class Mi {

    private static Set s; // Ljava/util/Set;
    private static Set y; // Ljava/util/Set;
    private static Set L; // Ljava/util/Set;
    private static Set K; // Ljava/util/Set;
    private static Set v; // Ljava/util/Set;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public Mi() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3c1ddbe0  ((La/i9;Z)La/Cu0;)
    // lift confidence: low
    public static Cu0 k(i9 arg0, boolean arg1) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x4, ExceptionCheck x202, ExceptionClear x35, ExceptionOccurred x79, GetStaticLongField x1, GetStaticObjectField x48, IsInstanceOf x41, NewGlobalRef x20, NewObjectArray x79, NewStringUTF x40, SetObjectArrayElement x233, Throw x8, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3c1ea070  ((La/i9;La/i9;)La/d7;)
    // lift confidence: low
    public static d7 V(i9 arg0, i9 arg1) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x8, ExceptionCheck x263, ExceptionClear x37, ExceptionOccurred x94, GetStaticLongField x1, GetStaticObjectField x56, IsInstanceOf x44, IsSameObject x2, NewGlobalRef x26, NewObjectArray x104, NewStringUTF x52, SetObjectArrayElement x306, Throw x9, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3c1f9b40  ((La/i9;)Z)
    // lift confidence: low
    private static boolean S(i9 arg0) {
            long v9;
            long v14;
            long v15;
            long v20;
            long v21;
            long v27;
            long v28;
            long v32;
            long v34;
            long v35;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v72;
            long v78;
            long v80;
            long v84;
            long v89;
            long v90;
            long v94;
            long v96;
            long v102;
            long v105;
            long v111;
            long v112;
            long v116;
            long v119;
            long v121;
            long v124;
            long v127;
            long v135;
            long v141;
            long v145;
            long v147;
            long v153;
            long v212;
            long v219;
            long v220;
            long v221;

        if (((int)(NativeSupport.raw(74167, v219))) == 0) {
            v37 = Object.lookup();
            return false;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v220 = v37.findStatic();
            return false;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "\u00e7";
            v62[2] = v60;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 74167, v68);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(74168, v219))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v70 = Object.lookup();
            // goto LABEL_56;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_127;
            }
            v72 = NativeSupport.raw(a1, 3, Class.class, 0);
            v20 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
            v20 = env;
            if (String.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v72, 1, String.class);
            v20 = env;
            if (MethodType.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v72, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            // goto LABEL_56;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v80 = env;
            if (self.findStatic == 0) {
                // goto LABEL_173;
            }
            v212 = NativeSupport.raw(a1, aBxes);
            v70.findStatic();
            // goto LABEL_56;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_127;
            }
            v84 = NativeSupport.raw(a1, 3, Class.class, 0, v212, v78, MethodHandles.Lookup.class, v219);
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v84, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v89 = env;
            v90 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v84[1] = v90;
            v84[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_56;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            v96 = NativeSupport.raw(a1, 3, Object.class, 0, v84);
            v96[0] = v70;
            v96[1] = "\u00d8";
            v96[2] = v94;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v219 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v219 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v102 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 74168, v102);
        }
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_127;
        }
        v21 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
        v21[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v21[2] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v32 = InternalUtil.invokeSpread();
        v34 = env;
        if (NativeSupport.hasException()) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(74169, v219))) != 0) {
            // label LABEL_84:
            v20 = env;
            v105 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
            v105[0] = v32;
            v111 = Long.valueOf();
            v105[1] = v111;
            v112 = Long.valueOf();
            v105[2] = v112;
            v116 = InternalUtil.invokeSpread();
            v116.booleanValue();
            return false;
            // goto LABEL_56;
            // goto LABEL_127;
        }
        // label LABEL_56:
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_128;
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v121 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        // label LABEL_127:
        v35 = NativeSupport.raw(a1);
        // goto LABEL_128;
        NativeSupport.raw(a1, v121, 2, v124);
        if (methodType == 0) {
            // goto LABEL_56;
        }
        v127 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        // goto LABEL_56;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v80 = env;
        NativeSupport.raw(a1, aBxes);
        v119.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (Boolean.class == 0) {
            // goto LABEL_56;
        }
        v89 = env;
        v221 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v135 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_127;
        }
        NativeSupport.raw(a1, v135, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        v89 = env;
        v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v135[1] = v141;
        v135[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_56;
        }
        v145 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v20 = env;
        v147 = NativeSupport.raw(a1, 3, Object.class, 0, v135, v127);
        v147[0] = v119;
        v147[1] = "\u00d8";
        v147[2] = v145;
        v219 = InternalUtil.invokeMethodHandle();
        v219 = InternalUtil.spreadOf();
        v153 = NewGlobalRef(v219);
        v219 = sub_46EF4360ED20(a1, 74169, v153);
        // goto LABEL_84;
        // goto LABEL_56;
        // goto LABEL_127;
        // goto LABEL_176;
        // label LABEL_173:
        v35 = NativeSupport.raw(a1);
        // goto LABEL_128;
    }

    // native EA: 0x46ef3c1fbf80  ((La/CNM;)Z)
    // lift confidence: low
    private static boolean a(CNM arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x1134, ExceptionClear x2041, ExceptionOccurred x2225, GetStaticLongField x1, GetStaticObjectField x253, IsInstanceOf x1843, NewGlobalRef x114, NewObjectArray x456, NewStringUTF x228, PopLocalFrame x1, SetObjectArrayElement x1349, Throw x34, ThrowNew x30
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3c269fe0  ((La/CNM;)Z)
    // lift confidence: low
    private static boolean f(CNM arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v26;
            long v28;
            long v30;
            long v37;
            long v42;
            long v50;
            long v52;
            long v58;
            long v59;
            long v61;
            long v63;
            long v65;
            long v66;
            long v72;
            long v73;
            long v77;
            long v79;
            byte v81;
            long v89;
            long v91;
            long v92;
            long v99;
            long v101;
            long v104;
            long v108;
            long v110;
            long v113;
            long v115;
            long v121;
            long v123;
            long v129;
            long v130;
            long v134;
            long v136;
            long v138;
            long v145;
            long v149;
            long v155;
            long v158;
            long v160;
            long v166;
            long v168;
            long v174;
            long v175;
            long v179;
            long v181;
            long v183;
            long v190;
            long v197;
            long v198;
            long v204;
            long v207;
            long v209;
            long v215;
            long v217;
            long v223;
            long v224;
            long v228;
            int v230;
            long v238;
            long v241;
            long v244;
            long v248;
            long v250;
            long v256;
            long v257;
            long v262;
            long v264;
            long v267;
            long v268;
            long v269;
            long v271;
            long v272;
            long v275;
            long v281;
            long v286;
            long v287;
            long v291;
            long v293;
            long v295;
            long v302;
            long v307;
            long v316;
            long v318;
            long v324;
            long v336;
            long v338;
            long v339;
            long v346;
            long v348;
            long v351;
            long v355;
            long v357;
            long v360;
            long v362;
            long v368;
            long v370;
            long v376;
            long v377;
            long v381;
            long v383;
            long v385;
            long v392;
            long v396;
            long v402;
            long v405;
            long v407;
            long v413;
            long v415;
            long v421;
            long v422;
            long v426;
            long v428;
            long v430;
            long v437;
            long v444;
            long v445;
            long v451;
            long v454;
            long v456;
            long v462;
            long v464;
            long v470;
            long v471;
            long v475;
            int v477;
            long v489;
            long v492;
            long v497;
            long v498;
            long v502;
            long v504;
            long v506;
            long v513;
            long v518;
            long v527;
            long v529;
            long v535;
            long v537;
            long v540;
            long v541;
            long v547;
            long v548;
            long v552;
            long v554;
            long v555;
            long v557;
            long v564;
            long v566;
            long v571;
            long v572;
            long v577;
            long v579;
            long v582;
            long v583;
            long v586;
            long v591;
            long v592;
            long v596;
            long v598;
            long v600;
            long v607;
            long v612;
            long v621;
            long v623;
            long v629;
            long v631;
            long v637;
            long v641;
            long v643;
            long v649;
            long v653;
            long v656;
            long v660;
            long v663;
            long v666;
            long v671;
            long v675;
            long v676;
            long v681;

        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = Mi.a ^ 0x4CC86ADFB08A;
        if (((int)(NativeSupport.raw(74217, v675))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v28 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v30 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v30[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v30[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v30[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v37 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v681 = v28.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v42 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v42[0] = Long.TYPE;
            v42[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v50 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v52 = new Object[3];
            v52[0] = v28;
            v52[1] = "\u00e7";
            v52[2] = v50;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v675 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v675 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v58 = NewGlobalRef(v675);
            v675 = sub_46EF4360ED20(a1, 74217, v58);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v10 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v10[0] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v20 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mi.class == 0) {
            v59 = NativeSupport.exceptionOccurred();
            v61 = env;
            if (Pl.class == 0) {
                // goto LABEL_479;
            }
            if ((NativeSupport.raw(a1, v59, Pl.class)) == 0) {
                // goto LABEL_480;
            }
            // goto LABEL_54;
        }
        if (Mi.class == 0) {
            // goto LABEL_21;
        }
        v25 = env;
        if (Mi.L == 0) {
            v26 = NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        v676 = NativeSupport.raw(a1, Mi.class, Mi.L);
        if (NativeSupport.hasException()) {
            // label LABEL_21:
            v26 = NativeSupport.exceptionOccurred();
            // label LABEL_52:
            v63 = env;
            if (Pl.class == 0) {
                // goto LABEL_579;
            }
            if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
                // goto LABEL_480;
            }
            // label LABEL_54:
            if (((int)(NativeSupport.raw(74218, v675))) != 0) {
                // goto LABEL_55;
            }
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            if (lookup == 0) {
                // goto LABEL_463;
            }
            v79 = Object.lookup();
            // goto LABEL_463;
            v65 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v241 = NativeSupport.raw(a1, 3, Class.class, 0);
            v65 = env;
            // label LABEL_247:
            v269 = NativeSupport.raw(a1);
            // goto LABEL_464;
            NativeSupport.raw(a1, v241, 2, v244);
            if (methodType == 0) {
                // goto LABEL_463;
            }
            v248 = Object.methodType();
            // goto LABEL_463;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_463;
            }
            v250 = env;
            if (self.findStatic == 0) {
                v269 = NativeSupport.raw(a1);
                // goto LABEL_464;
            }
            v660 = NativeSupport.raw(a1, aBxes);
            v79.findStatic();
            if (Pl.class == 0) {
                v59 = NativeSupport.exceptionOccurred();
                // goto LABEL_480;
            }
            v256 = env;
            v257 = NativeSupport.raw(a1, 3, Class.class, 0, v660, v248, MethodHandles.Lookup.class, v675);
            v256 = env;
            NativeSupport.raw(a1, v257, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            v262 = env;
            if (Long.TYPE == 0) {
                v268 = NativeSupport.raw(a1);
                // goto LABEL_617;
            }
            v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v257[1] = v264;
            v257[2] = Long.TYPE;
            // label LABEL_246:
            // label LABEL_617:
            if ((v268 instanceof Pl) == 0) {
                // label LABEL_637:
                Throw(v268);
                // goto LABEL_4;
            }
            // goto LABEL_467;
            v256 = env;
            v631 = NativeSupport.raw(a1, 3, Object.class, 0, v257);
            v631[0] = v79;
            v631[1] = "\u00e7";
            v631[2] = v267;
            v675 = InternalUtil.invokeMethodHandle();
            v675 = InternalUtil.spreadOf();
            v637 = NewGlobalRef(v675);
            v675 = sub_46EF4360ED20(a1, 74218, v637);
            // label LABEL_55:
            v65 = env;
            v66 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
            v66[0] = v268;
            v72 = Long.valueOf();
            v66[1] = v72;
            v73 = Long.valueOf();
            v66[2] = v73;
            v77 = InternalUtil.invokeSpread();
            if (v77 != 0) {
                Throw();
            } else {
                v489 = env;
                if (NullPointerException.class == 0) {
                    v269 = NativeSupport.raw(a1);
                    // label LABEL_464:
                    v61 = env;
                    if ((NativeSupport.raw(a1, v269, Pl.class)) != 0) {
                        // goto LABEL_466;
                    }
                    // label LABEL_480:
                    Throw(v269);
                    // goto LABEL_4;
                    // label LABEL_479:
                    NativeSupport.raw(a1);
                    // goto LABEL_480;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_463:
            v269 = NativeSupport.exceptionOccurred();
            // goto LABEL_464;
            // goto LABEL_247;
            // goto LABEL_246;
            v268 = NativeSupport.raw(a1);
            // goto LABEL_617;
            v59 = NativeSupport.exceptionOccurred();
            v63 = env;
            v81 = NativeSupport.raw(a1, v59, Pl.class);
            // goto LABEL_73;
            // label LABEL_579:
            NativeSupport.raw(a1);
            // goto LABEL_480;
        }
        if (v20 != 0) {
            // goto LABEL_76;
        }
        if (Set.class == 0) {
            // goto LABEL_250;
        }
        if (self.contains == 0) {
            // goto LABEL_250;
        }
        if (v77 == 0) {
            v271 = env;
            if (NullPointerException.class == 0) {
                v272 = NativeSupport.raw(a1);
                // label LABEL_251:
                v238 = env;
                if ((NativeSupport.raw(a1, v272, Pl.class)) == 0) {
                    v81 = v272 instanceof Pl;
                    // label LABEL_73:
                    if (v81 == 0) {
                        // goto LABEL_480;
                    }
                    // label LABEL_466:
                    // label LABEL_467:
                    if (((int)(NativeSupport.raw(74220, v675))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v504 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v506 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v506[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v506[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v506[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v513 = MethodType.methodType();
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
                        v504.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v518 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v518[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v518[1] = Long.TYPE;
                        v518[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v527 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v529 = new Object[3];
                        v529[0] = v504;
                        v529[1] = "\u00e7";
                        v529[2] = v527;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v675 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v675 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v535 = NewGlobalRef(v675);
                        v675 = sub_46EF4360ED20(a1, 74220, v535);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v492 = new Object[3];
                    v492[0] = v272;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v497 = Long.valueOf();
                    v492[1] = v497;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v498 = Long.valueOf();
                    v492[2] = v498;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v502 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v502 != 0) {
                        // label LABEL_478:
                        Throw();
                        // goto LABEL_4;
                    }
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_510;
                }
                // goto LABEL_54;
                // goto LABEL_254;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_250:
            v272 = NativeSupport.exceptionOccurred();
            // goto LABEL_251;
        }
        v676 = v502.contains(&0x4E0B412DBF96AD7A);
        if (NativeSupport.hasException()) {
            v59 = NativeSupport.exceptionOccurred();
            v238 = env;
            if ((NativeSupport.raw(a1, v59, Pl.class)) == 0) {
                if ((v59 instanceof Pl) == 0) {
                    // goto LABEL_480;
                }
                // goto LABEL_466;
            }
            // goto LABEL_54;
            // label LABEL_254:
            NativeSupport.raw(a1);
            // label LABEL_255:
            // goto LABEL_480;
        }
        if (((int)v676) != 0) {
            // label LABEL_257:
            v676 = 1;
            if (0 != 0) {
                // label LABEL_258:
                PopLocalFrame(0);
            }
            return false;
        }
        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.K == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_76:
        if (Set.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (Mi.K == 0) {
            // label LABEL_576:
            // label LABEL_577:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_510:
            // goto LABEL_4;
        }
        v676 = Mi.K.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v676 == 0) {
                // goto LABEL_576;
            }
            v676 = (int)(v676.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v676) == 0) {
                if (Mi.class == 0) {
                    // goto LABEL_4;
                }
                if (Mi.y == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Set.class == 0) {
                    // goto LABEL_4;
                }
                if (self.iterator == 0) {
                    // goto LABEL_4;
                }
                if (Mi.y == 0) {
                    // goto LABEL_576;
                }
                v676 = Mi.y.iterator();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_318:
                while (1) {
                    if (self.hasNext == 0) {
                        // goto LABEL_4;
                    }
                    if (v676 == 0) {
                        // goto LABEL_576;
                    }
                    v676 = (int)(v676.hasNext());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v676) == 0) {
                        v676 = 0;
                        // label LABEL_539:
                        if (0 != 0) {
                            // goto LABEL_258;
                        }
                        return false;
                    }
                    if (self.next == 0) {
                        // goto LABEL_4;
                    }
                    if (v676 == 0) {
                        // goto LABEL_576;
                    }
                    v676 = v676.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (CNu.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((v676 instanceof CNu) == 0) {
                        // goto LABEL_577;
                    }
                    if (((int)(NativeSupport.raw(74229, v675))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_513;
                        }
                        if (lookup == 0) {
                            // goto LABEL_513;
                        }
                        v336 = Object.lookup();
                        // goto LABEL_513;
                        v338 = env;
                        if (Class.class == 0) {
                            // goto LABEL_516;
                        }
                        v339 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v338 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v339, 0, MethodHandles.Lookup.class);
                        v338 = env;
                        if (String.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v339, 1, String.class);
                        v338 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v339, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_513;
                        }
                        v346 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_513;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_513;
                        }
                        v348 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_619;
                        }
                        v663 = NativeSupport.raw(a1, aBxes);
                        v336.findStatic();
                        // goto LABEL_513;
                        v338 = env;
                        if (Class.class == 0) {
                            // goto LABEL_516;
                        }
                        v351 = NativeSupport.raw(a1, 2, Class.class, 0, v663, v346, MethodHandles.Lookup.class, v675);
                        if (Long.class == 0) {
                            // goto LABEL_513;
                        }
                        v355 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        v357 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v351[0] = v357;
                        v351[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_513;
                        }
                        v360 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        v338 = env;
                        if (Object.class == 0) {
                            // goto LABEL_516;
                        }
                        v362 = NativeSupport.raw(a1, 3, Object.class, 0, v351);
                        v362[0] = v336;
                        v362[1] = "\u00e7";
                        v362[2] = v360;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_513;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_513;
                        }
                        v675 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_513;
                        }
                        v675 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        v368 = NewGlobalRef(v675);
                        v675 = sub_46EF4360ED20(a1, 74229, v368);
                    }
                    v338 = env;
                    if (Object.class == 0) {
                        // goto LABEL_516;
                    }
                    v370 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_513;
                    }
                    v376 = Long.valueOf();
                    v370[0] = v376;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v377 = Long.valueOf();
                    v370[1] = v377;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_513;
                    }
                    v381 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (((int)(NativeSupport.raw(74231, v675))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_513;
                        }
                        if (lookup == 0) {
                            // goto LABEL_513;
                        }
                        v383 = Object.lookup();
                        // goto LABEL_513;
                        v338 = env;
                        if (Class.class == 0) {
                            // goto LABEL_516;
                        }
                        v385 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v338 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v385, 0, MethodHandles.Lookup.class);
                        v338 = env;
                        if (String.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v385, 1, String.class);
                        v338 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v385, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_513;
                        }
                        v392 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_513;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_513;
                        }
                        v348 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_619;
                        }
                        v666 = NativeSupport.raw(a1, aBxes);
                        v383.findStatic();
                        // goto LABEL_513;
                        v338 = env;
                        if (Class.class == 0) {
                            // goto LABEL_516;
                        }
                        v396 = NativeSupport.raw(a1, 3, Class.class, 0, v666, v392, MethodHandles.Lookup.class);
                        v338 = env;
                        if (Object.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v396, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_513;
                        }
                        v355 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_620:
                            v537 = NativeSupport.raw(a1);
                            // label LABEL_517:
                            v63 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_579;
                            }
                            if ((NativeSupport.raw(a1, v537, Pl.class)) == 0) {
                                // goto LABEL_480;
                            }
                            if (((int)(NativeSupport.raw(74235, v675))) != 0) {
                                // label LABEL_520:
                                v540 = env;
                                v541 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v541[0] = v537;
                                v547 = Long.valueOf();
                                v541[1] = v547;
                                v548 = Long.valueOf();
                                v541[2] = v548;
                                v552 = InternalUtil.invokeSpread();
                                if (v552 != 0) {
                                    Throw();
                                    // goto LABEL_536;
                                }
                                v641 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_536;
                                v555 = NativeSupport.raw(a1);
                                // label LABEL_562:
                                v63 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_579;
                                }
                                if ((NativeSupport.raw(a1, v555, Pl.class)) == 0) {
                                    // goto LABEL_480;
                                }
                                // label LABEL_565:
                                if (((int)(NativeSupport.raw(74237, v675))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v598 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v600 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v600[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v600[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v600[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v607 = MethodType.methodType();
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
                                    v598.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v612 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v612[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v612[1] = Long.TYPE;
                                    v612[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v621 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v623 = new Object[3];
                                    v623[0] = v598;
                                    v623[1] = "\u00e7";
                                    v623[2] = v621;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v675 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v675 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v629 = NewGlobalRef(v675);
                                    v675 = sub_46EF4360ED20(a1, 74237, v629);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v586 = new Object[3];
                                v586[0] = v555;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v591 = Long.valueOf();
                                v586[1] = v591;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v592 = Long.valueOf();
                                v586[2] = v592;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                v596 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (v596 != 0) {
                                    // goto LABEL_478;
                                }
                                // goto LABEL_576;
                                // label LABEL_536:
                                v555 = NativeSupport.exceptionOccurred();
                                // goto LABEL_562;
                                // label LABEL_561:
                                v555 = NativeSupport.raw(a1);
                                // goto LABEL_562;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_536;
                            }
                            if (lookup == 0) {
                                // goto LABEL_536;
                            }
                            v554 = Object.lookup();
                            // goto LABEL_536;
                            v540 = env;
                            if (Class.class == 0) {
                                // goto LABEL_561;
                            }
                            v557 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v540 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_561;
                            }
                            NativeSupport.raw(a1, v557, 0, MethodHandles.Lookup.class);
                            v540 = env;
                            if (String.class == 0) {
                                // goto LABEL_561;
                            }
                            NativeSupport.raw(a1, v557, 1, String.class);
                            v540 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_561;
                            }
                            NativeSupport.raw(a1, v557, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_536;
                            }
                            v564 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_536;
                            }
                            // goto LABEL_536;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_536;
                            }
                            v566 = env;
                            if (self.findStatic == 0) {
                                v555 = NativeSupport.raw(a1);
                                // goto LABEL_562;
                            }
                            v671 = NativeSupport.raw(a1, aBxes);
                            v554.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_536;
                            }
                            if (Pl.class == 0) {
                                v59 = NativeSupport.exceptionOccurred();
                                // goto LABEL_255;
                            }
                            v571 = env;
                            v572 = NativeSupport.raw(a1, 3, Class.class, 0, v671, v564, MethodHandles.Lookup.class);
                            v571 = env;
                            NativeSupport.raw(a1, v572, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_560;
                            }
                            v577 = env;
                            if (Long.TYPE == 0) {
                                v583 = NativeSupport.raw(a1);
                                // goto LABEL_635;
                            }
                            v579 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v572[1] = v579;
                            v572[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_560;
                            }
                            v582 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_560;
                            }
                            v571 = env;
                            v643 = NativeSupport.raw(a1, 3, Object.class, 0, v572);
                            v643[0] = v554;
                            v643[1] = "\u00e7";
                            v643[2] = v582;
                            v675 = InternalUtil.invokeMethodHandle();
                            v675 = InternalUtil.spreadOf();
                            v649 = NewGlobalRef(v675);
                            v675 = sub_46EF4360ED20(a1, 74235, v649);
                            // goto LABEL_520;
                            // label LABEL_560:
                            v583 = NativeSupport.exceptionOccurred();
                            // label LABEL_635:
                            if ((v583 instanceof Pl) == 0) {
                                // goto LABEL_637;
                            }
                            // goto LABEL_565;
                            v583 = NativeSupport.raw(a1);
                            // goto LABEL_635;
                        }
                        v402 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v396[1] = v402;
                        v396[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_513;
                        }
                        v405 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        v338 = env;
                        if (Object.class == 0) {
                            // goto LABEL_516;
                        }
                        v407 = NativeSupport.raw(a1, 3, Object.class, 0, v396);
                        v407[0] = v383;
                        v407[1] = "\u00d8";
                        v407[2] = v405;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_513;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_513;
                        }
                        v675 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_513;
                        }
                        v675 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        v413 = NewGlobalRef(v675);
                        v675 = sub_46EF4360ED20(a1, 74231, v413);
                    }
                    v338 = env;
                    if (Object.class == 0) {
                        // goto LABEL_516;
                    }
                    v415 = NativeSupport.raw(a1, 3, Object.class, 0, v370);
                    v415[0] = v583;
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_513;
                    }
                    v421 = Long.valueOf();
                    v415[1] = v421;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v422 = Long.valueOf();
                    v415[2] = v422;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_513;
                    }
                    v426 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (((int)(NativeSupport.raw(74233, v675))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_513;
                        }
                        if (lookup == 0) {
                            // goto LABEL_513;
                        }
                        v428 = Object.lookup();
                        // goto LABEL_513;
                        v338 = env;
                        if (Class.class == 0) {
                            // goto LABEL_516;
                        }
                        v430 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v338 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v430, 0, MethodHandles.Lookup.class);
                        v338 = env;
                        if (String.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v430, 1, String.class);
                        v338 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_516;
                        }
                        NativeSupport.raw(a1, v430, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_513;
                        }
                        v437 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_513;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_513;
                        }
                        v348 = env;
                        if (self.findStatic == 0) {
                            // label LABEL_619:
                            v537 = NativeSupport.raw(a1);
                            // goto LABEL_517;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v428.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_513;
                        }
                        v355 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v338 = env;
                        // label LABEL_516:
                        v537 = NativeSupport.raw(a1);
                        // goto LABEL_517;
                        NativeSupport.raw(a1, v444, 0, v445);
                        v444[1] = v445;
                        v444[2] = v445;
                        if (Long.class == 0) {
                            // goto LABEL_513;
                        }
                        v355 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        v451 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v444[3] = v451;
                        v444[4] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_513;
                        }
                        v454 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        v338 = env;
                        if (Object.class == 0) {
                            // goto LABEL_516;
                        }
                        v456 = NativeSupport.raw(a1, 3, Object.class, 0, v444, v437);
                        v456[0] = v428;
                        v456[1] = "\u00d8";
                        v456[2] = v454;
                        // label LABEL_513:
                        v537 = NativeSupport.exceptionOccurred();
                        // goto LABEL_517;
                        v462 = NewGlobalRef(v675);
                        v675 = sub_46EF4360ED20(a1, 74233, v462);
                    }
                    v338 = env;
                    if (Object.class == 0) {
                        // goto LABEL_516;
                    }
                    v464 = NativeSupport.raw(a1, 5, Object.class, 0, v415);
                    v464[0] = v426;
                    v464[1] = arg0;
                    v464[2] = v676;
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_513;
                    }
                    v470 = Long.valueOf();
                    v464[3] = v470;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v471 = Long.valueOf();
                    v464[4] = v471;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_513;
                    }
                    v475 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_513;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_513;
                    }
                    v676 = (int)(v475.booleanValue());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (v20 != 0) {
                        // goto LABEL_539;
                    }
                    if (((int)v676) != 0) {
                        // goto LABEL_257;
                    }
                    if (0 >= 0xFF) {
                    } else {
                        v477 = 0 + 1;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_4;
                    }
                }
                // goto LABEL_4;
            }
            if (0 != 0) {
                // goto LABEL_318;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (Pl.class == 0) {
                // goto LABEL_458;
            }
            v676 = Pl.class.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CPl.class == 0) {
                // goto LABEL_4;
            }
            if ((v676 instanceof CPl) == 0) {
                // goto LABEL_577;
            }
            if (((int)(NativeSupport.raw(74222, v675))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_260;
                }
                if (lookup == 0) {
                    // goto LABEL_260;
                }
                v89 = Object.lookup();
                // goto LABEL_260;
                v91 = env;
                if (Class.class == 0) {
                    // goto LABEL_266;
                }
                v92 = NativeSupport.raw(a1, 3, Class.class, 0);
                v91 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, v92, 0, MethodHandles.Lookup.class);
                v91 = env;
                if (String.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, v92, 1, String.class);
                v91 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, v92, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_260;
                }
                v99 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                // goto LABEL_260;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_260;
                }
                v101 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_511;
                }
                v653 = NativeSupport.raw(a1, aBxes);
                v89.findStatic();
                // goto LABEL_260;
                v91 = env;
                if (Class.class == 0) {
                    // goto LABEL_266;
                }
                v104 = NativeSupport.raw(a1, 2, Class.class, 0, v653, v99, MethodHandles.Lookup.class, v675);
                if (Long.class == 0) {
                    // goto LABEL_260;
                }
                v108 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_512;
                }
                v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v104[0] = v110;
                v104[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_260;
                }
                v113 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                v91 = env;
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                v115 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
                v115[0] = v89;
                v115[1] = "\u00e7";
                v115[2] = v113;
                if (InternalUtil.class == 0) {
                    // goto LABEL_260;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_260;
                }
                v675 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_260;
                }
                v675 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                v121 = NewGlobalRef(v675);
                v675 = sub_46EF4360ED20(a1, 74222, v121);
            }
            v91 = env;
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            v123 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_260;
            }
            if (Long.class == 0) {
                // goto LABEL_260;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_260;
            }
            v129 = Long.valueOf();
            v123[0] = v129;
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            v130 = Long.valueOf();
            v123[1] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_260;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_260;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_260;
            }
            v134 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (((int)(NativeSupport.raw(74224, v675))) == 0) {
                break;
            }
            // label LABEL_160:
            v91 = env;
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            v168 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
            v168[0] = v134;
            if (Long.class == 0) {
                // goto LABEL_260;
            }
            if (Long.class == 0) {
                // goto LABEL_260;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_260;
            }
            v174 = Long.valueOf();
            v168[1] = v174;
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            v175 = Long.valueOf();
            v168[2] = v175;
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_260;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_260;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_260;
            }
            v179 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (((int)(NativeSupport.raw(74226, v675))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_260;
                }
                if (lookup == 0) {
                    // goto LABEL_260;
                }
                v181 = Object.lookup();
                // goto LABEL_260;
                v91 = env;
                if (Class.class == 0) {
                    // goto LABEL_266;
                }
                v183 = NativeSupport.raw(a1, 3, Class.class, 0);
                v91 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, v183, 0, MethodHandles.Lookup.class);
                v91 = env;
                if (String.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, v183, 1, String.class);
                v91 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, v183, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_260;
                }
                v190 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                // goto LABEL_260;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_260;
                }
                v101 = env;
                if (self.findStatic == 0) {
                    // label LABEL_511:
                    v275 = NativeSupport.raw(a1);
                    // goto LABEL_267;
                }
                NativeSupport.raw(a1, aBxes);
                v181.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_260;
                }
                v108 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_512;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v91 = env;
                // label LABEL_266:
                v275 = NativeSupport.raw(a1);
                // goto LABEL_267;
                NativeSupport.raw(a1, v197, 0, v198);
                v197[1] = v198;
                v197[2] = v198;
                if (Long.class == 0) {
                    // goto LABEL_260;
                }
                v108 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_512;
                }
                v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v197[3] = v204;
                v197[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_260;
                }
                v207 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                v91 = env;
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                v209 = NativeSupport.raw(a1, 3, Object.class, 0, v197, v190);
                v209[0] = v181;
                v209[1] = "\u00d8";
                v209[2] = v207;
                // label LABEL_260:
                v275 = NativeSupport.exceptionOccurred();
                // goto LABEL_267;
                v215 = NewGlobalRef(v675);
                v675 = sub_46EF4360ED20(a1, 74226, v215);
            }
            v91 = env;
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            v217 = NativeSupport.raw(a1, 5, Object.class, 0, v168);
            v217[0] = v179;
            v217[1] = arg0;
            v217[2] = v676;
            if (Long.class == 0) {
                // goto LABEL_260;
            }
            if (Long.class == 0) {
                // goto LABEL_260;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_260;
            }
            v223 = Long.valueOf();
            v217[3] = v223;
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            v224 = Long.valueOf();
            v217[4] = v224;
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_260;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_260;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_260;
            }
            v228 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (Boolean.class == 0) {
                // goto LABEL_260;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_260;
            }
            v676 = (int)(v228.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (((int)v676) != 0) {
                // goto LABEL_257;
            }
            if (0 >= 0xFF) {
            } else {
                v230 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_260;
        }
        if (lookup == 0) {
            // goto LABEL_260;
        }
        v136 = Object.lookup();
        // goto LABEL_260;
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_266;
        }
        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
        v91 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_266;
        }
        NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
        v91 = env;
        if (String.class == 0) {
            // goto LABEL_266;
        }
        NativeSupport.raw(a1, v138, 1, String.class);
        v91 = env;
        if (MethodType.class == 0) {
            // goto LABEL_266;
        }
        NativeSupport.raw(a1, v138, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_260;
        }
        v145 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        // goto LABEL_260;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_260;
        }
        v101 = env;
        if (self.findStatic == 0) {
            // goto LABEL_511;
        }
        v656 = NativeSupport.raw(a1, aBxes);
        v136.findStatic();
        // goto LABEL_260;
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_266;
        }
        v149 = NativeSupport.raw(a1, 3, Class.class, 0, v656, v145, MethodHandles.Lookup.class);
        v91 = env;
        if (Object.class == 0) {
            // goto LABEL_266;
        }
        NativeSupport.raw(a1, v149, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_260;
        }
        v108 = env;
        v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v149[1] = v155;
        v149[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_260;
        }
        v158 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        v91 = env;
        if (Object.class == 0) {
            // goto LABEL_266;
        }
        v160 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
        v160[0] = v136;
        v160[1] = "\u00d8";
        v160[2] = v158;
        if (InternalUtil.class == 0) {
            // goto LABEL_260;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_260;
        }
        v675 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_260;
        }
        v675 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        v166 = NewGlobalRef(v675);
        v675 = sub_46EF4360ED20(a1, 74224, v166);
        // goto LABEL_160;
        // label LABEL_512:
        v275 = NativeSupport.raw(a1);
        // label LABEL_267:
        v63 = env;
        if (Pl.class == 0) {
            // goto LABEL_579;
        }
        if ((NativeSupport.raw(a1, v275, Pl.class)) == 0) {
            // goto LABEL_480;
        }
        if (((int)(NativeSupport.raw(74227, v675))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v293 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v295 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v295[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v295[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v295[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v302 = MethodType.methodType();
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
            v293.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v307 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v307[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v307[1] = Long.TYPE;
            v307[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v316 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v318 = new Object[3];
            v318[0] = v293;
            v318[1] = "\u00e7";
            v318[2] = v316;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v675 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v675 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v324 = NewGlobalRef(v675);
            v675 = sub_46EF4360ED20(a1, 74227, v324);
        }
        v281 = new Object[3];
        v281[0] = v275;
        v286 = Long.valueOf();
        v281[1] = v286;
        v287 = Long.valueOf();
        v281[2] = v287;
        v291 = InternalUtil.invokeSpread();
        if (v291 != 0) {
            // goto LABEL_478;
        }
        // label LABEL_458:
        // goto LABEL_577;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3c271c00  ((La/CNM;)Z)
    // lift confidence: low
    private static boolean g(CNM arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            byte v28;
            long v30;
            long v33;
            long v35;
            long v37;
            long v38;
            long v45;
            long v47;
            long v52;
            long v56;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v77;
            long v78;
            long v83;
            long v86;
            long v88;
            long v95;
            long v100;
            long v106;
            long v109;
            long v111;
            long v117;
            long v120;
            long v126;
            long v127;
            long v131;
            long v134;
            long v136;
            long v143;
            long v152;
            long v153;
            long v159;
            long v162;
            long v164;
            long v170;
            long v172;
            long v178;
            long v179;
            long v183;
            byte v185;
            int v186;
            long v193;
            long v195;
            long v202;
            long v207;
            long v213;
            long v216;
            long v218;
            long v224;
            long v225;
            long v228;
            long v230;
            long v231;
            long v237;
            long v238;
            long v242;
            long v244;
            long v245;
            long v247;
            long v252;
            long v259;
            long v261;
            long v266;
            long v267;
            long v272;
            long v274;
            long v278;
            long v279;
            long v282;
            long v288;
            long v289;
            long v293;
            long v296;
            long v298;
            long v305;
            long v310;
            long v313;
            long v321;
            long v323;
            long v329;
            long v331;
            long v333;
            long v339;
            long v341;
            long v343;
            long v347;
            long v352;
            long v353;
            long v356;
            long v358;

        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(74238, v352))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v193 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v195 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v195[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v195[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v195[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v353 = v193.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v207 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v213 = GetStaticObjectField(Long.class);
            v207[0] = v213;
            v207[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v216 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v218 = new Object[3];
            v218[0] = v193;
            v218[1] = "\u00e7";
            v218[2] = v216;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v352 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v352 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v224 = NewGlobalRef(v352);
            v352 = sub_46EF4360ED20(a1, 74238, v224);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Set.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (Mi.v == 0) {
            // label LABEL_247:
            // label LABEL_248:
            // label LABEL_4:
            if (0 == 0) {
                return false;
            }
            // goto LABEL_5;
        }
        v25 = Mi.v.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v25 == 0) {
                // goto LABEL_247;
            }
            v28 = v25.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v28 == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v30 = v25.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CNu.class == 0) {
                // goto LABEL_4;
            }
            v33 = env;
            if ((NativeSupport.raw(a1, v30, CNu.class)) == 0) {
                // goto LABEL_248;
            }
            if (((int)(NativeSupport.raw(74240, v352))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_189;
                }
                if (lookup == 0) {
                    // goto LABEL_189;
                }
                v35 = Object.lookup();
                // goto LABEL_189;
                v37 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v38 = NativeSupport.raw(a1, 3, Class.class, 0);
                v37 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
                v37 = env;
                if (String.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v38, 1, String.class);
                v37 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v38, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_189;
                }
                v45 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                // goto LABEL_189;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_189;
                }
                v47 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_280;
                }
                v341 = NativeSupport.raw(a1, aBxes);
                v356 = v35.findStatic();
                // goto LABEL_189;
                v37 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v52 = NativeSupport.raw(a1, 2, Class.class, 0, v341, v45, MethodHandles.Lookup.class, v352);
                if (Long.class == 0) {
                    // goto LABEL_189;
                }
                v56 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_281;
                }
                v58 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v52[0] = v58;
                v52[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_189;
                }
                v61 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                v37 = env;
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                v63 = NativeSupport.raw(a1, 3, Object.class, 0, v52);
                v63[0] = v35;
                v63[1] = "\u00e7";
                v63[2] = v61;
                if (InternalUtil.class == 0) {
                    // goto LABEL_189;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_189;
                }
                v352 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_189;
                }
                v352 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                v69 = NewGlobalRef(v352);
                v352 = sub_46EF4360ED20(a1, 74240, v69);
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            v71 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_189;
            }
            if (Long.class == 0) {
                // goto LABEL_189;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_189;
            }
            v77 = Long.valueOf();
            v71[0] = v77;
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            v78 = Long.valueOf();
            v71[1] = v78;
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_189;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_189;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_189;
            }
            v356 = InternalUtil.invokeSpread();
            v83 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_189;
            }
            if (((int)(NativeSupport.raw(74242, v352))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_189;
                }
                if (lookup == 0) {
                    // goto LABEL_189;
                }
                v86 = Object.lookup();
                // goto LABEL_189;
                v37 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v88 = NativeSupport.raw(a1, 3, Class.class, 0);
                v37 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
                v37 = env;
                if (String.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v88, 1, String.class);
                v37 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v88, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_189;
                }
                v95 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                // goto LABEL_189;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_189;
                }
                v47 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_280;
                }
                v343 = NativeSupport.raw(a1, aBxes);
                v358 = v86.findStatic();
                // goto LABEL_189;
                v37 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v100 = NativeSupport.raw(a1, 3, Class.class, 0, v343, v95, MethodHandles.Lookup.class);
                v37 = env;
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v100, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_189;
                }
                v56 = env;
                v106 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v100[1] = v106;
                v100[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_189;
                }
                v109 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                v37 = env;
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                v111 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
                v111[0] = v86;
                v111[1] = "\u00d8";
                v111[2] = v109;
                if (InternalUtil.class == 0) {
                    // goto LABEL_189;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_189;
                }
                v352 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_189;
                }
                v352 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                v117 = NewGlobalRef(v352);
                v352 = sub_46EF4360ED20(a1, 74242, v117);
                // goto LABEL_102;
                // label LABEL_281:
                v225 = NativeSupport.raw(a1);
                // label LABEL_191:
                v228 = env;
                if (Pl.class == 0) {
                    // goto LABEL_250;
                }
                if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
                    // goto LABEL_251;
                }
                if (((int)(NativeSupport.raw(74245, v352))) != 0) {
                    // label LABEL_194:
                    v230 = env;
                    v231 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v231[0] = v225;
                    if (Long.class == 0) {
                        // goto LABEL_208;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_208;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_208;
                    }
                    v237 = Long.valueOf();
                    v231[1] = v237;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_208;
                    }
                    v238 = Long.valueOf();
                    v231[2] = v238;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_208;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_208;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_208;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_208;
                    }
                    v242 = InternalUtil.invokeSpread();
                    v244 = env;
                    if (NativeSupport.hasException()) {
                        v245 = NativeSupport.raw(a1);
                        // goto LABEL_233;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_208;
                    }
                    if (v242 != 0) {
                        Throw(v242);
                        // goto LABEL_208;
                    }
                    v331 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_208;
                    v245 = NativeSupport.raw(a1);
                    // label LABEL_233:
                    v228 = env;
                    if ((NativeSupport.raw(a1, v245, Pl.class)) != 0) {
                        // label LABEL_235:
                        if (((int)(NativeSupport.raw(74247, v352))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v296 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v298 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v298[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v298[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v298[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v305 = MethodType.methodType();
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
                            v296.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v310 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v313 = env;
                            NativeSupport.raw(a1, v310, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v310[1] = Long.TYPE;
                            v310[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v321 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v323 = new Object[3];
                            v323[0] = v296;
                            v323[1] = "\u00e7";
                            v323[2] = v321;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v352 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v352 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v329 = NewGlobalRef(v352);
                            v352 = sub_46EF4360ED20(a1, 74247, v329);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v282 = new Object[3];
                        v282[0] = v245;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v288 = Long.valueOf();
                        v282[1] = v288;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v289 = Long.valueOf();
                        v282[2] = v289;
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
                        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                            // goto LABEL_4;
                        }
                        if (v293 == 0) {
                            // goto LABEL_247;
                        }
                        // label LABEL_246:
                        Throw(v293);
                        // goto LABEL_4;
                    }
                    // label LABEL_251:
                    Throw(v245);
                    // goto LABEL_4;
                    // label LABEL_250:
                    NativeSupport.raw(a1);
                    // goto LABEL_251;
                    // label LABEL_232:
                    v245 = NativeSupport.raw(a1);
                    // goto LABEL_233;
                }
                if (Object.class == 0) {
                    // goto LABEL_208;
                }
                if (lookup == 0) {
                    // goto LABEL_208;
                }
                v247 = Object.lookup();
                // goto LABEL_208;
                v230 = env;
                if (Class.class == 0) {
                    // goto LABEL_232;
                }
                v252 = NativeSupport.raw(a1, 3, Class.class, 0);
                v230 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_232;
                }
                NativeSupport.raw(a1, v252, 0, MethodHandles.Lookup.class);
                v230 = env;
                if (String.class == 0) {
                    // goto LABEL_232;
                }
                NativeSupport.raw(a1, v252, 1, String.class);
                v230 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_232;
                }
                NativeSupport.raw(a1, v252, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_208;
                }
                v259 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_208;
                }
                // goto LABEL_208;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_208;
                }
                v261 = env;
                if (self.findStatic == 0) {
                    v245 = NativeSupport.raw(a1);
                    // goto LABEL_233;
                }
                v347 = NativeSupport.raw(a1, aBxes);
                v247.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_208:
                    v245 = NativeSupport.exceptionOccurred();
                    // goto LABEL_233;
                }
                if (Pl.class == 0) {
                    v293 = NativeSupport.exceptionOccurred();
                    // goto LABEL_246;
                }
                v266 = env;
                v267 = NativeSupport.raw(a1, 3, Class.class, 0, v347, v259, MethodHandles.Lookup.class);
                v266 = env;
                NativeSupport.raw(a1, v267, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_231:
                    v279 = NativeSupport.exceptionOccurred();
                    // goto LABEL_302;
                }
                v272 = env;
                if (Long.TYPE == 0) {
                    v279 = NativeSupport.raw(a1);
                    // goto LABEL_302;
                }
                v274 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v267[1] = v274;
                v267[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_231;
                }
                v278 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                v266 = env;
                v333 = NativeSupport.raw(a1, 3, Object.class, 0, v267);
                v333[0] = v247;
                v333[1] = "\u00e7";
                v333[2] = v278;
                v352 = InternalUtil.invokeMethodHandle();
                v352 = InternalUtil.spreadOf();
                v339 = NewGlobalRef(v352);
                v352 = sub_46EF4360ED20(a1, 74245, v339);
                // goto LABEL_194;
                // goto LABEL_231;
                v279 = NativeSupport.raw(a1);
                // label LABEL_302:
                if ((v279 instanceof Pl) != 0) {
                    // goto LABEL_235;
                }
                // goto LABEL_251;
            }
            // label LABEL_102:
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            v120 = NativeSupport.raw(a1, 3, Object.class, 0, v71);
            v120[0] = v356;
            if (Long.class == 0) {
                // goto LABEL_189;
            }
            if (Long.class == 0) {
                // goto LABEL_189;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_189;
            }
            v126 = Long.valueOf();
            v120[1] = v126;
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            v127 = Long.valueOf();
            v120[2] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_189;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_189;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_189;
            }
            v131 = InternalUtil.invokeSpread();
            v83 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_212:
                v225 = NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_189;
            }
            if (((int)(NativeSupport.raw(74244, v352))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_189;
                }
                if (lookup == 0) {
                    // goto LABEL_189;
                }
                v134 = Object.lookup();
                // goto LABEL_189;
                v37 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v136 = NativeSupport.raw(a1, 3, Class.class, 0);
                v37 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
                v37 = env;
                if (String.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v136, 1, String.class);
                v37 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v136, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_189;
                }
                v143 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                // goto LABEL_189;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_189;
                }
                v47 = env;
                if (self.findStatic == 0) {
                    // label LABEL_280:
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                }
                NativeSupport.raw(a1, aBxes);
                v358 = v134.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_189;
                }
                v56 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_281;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v37 = env;
                // label LABEL_190:
                v225 = NativeSupport.raw(a1);
                // goto LABEL_191;
                NativeSupport.raw(a1, v152, 0, v153);
                v152[1] = v153;
                v152[2] = v153;
                if (Long.class == 0) {
                    // goto LABEL_189;
                }
                v56 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_281;
                }
                v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v152[3] = v159;
                v152[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_189;
                }
                v162 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                v37 = env;
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                v164 = NativeSupport.raw(a1, 3, Object.class, 0, v152, v143);
                v164[0] = v134;
                v164[1] = "\u00d8";
                v164[2] = v162;
                // label LABEL_189:
                v225 = NativeSupport.exceptionOccurred();
                // goto LABEL_191;
                v170 = NewGlobalRef(v352);
                v352 = sub_46EF4360ED20(a1, 74244, v170);
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            v172 = NativeSupport.raw(a1, 5, Object.class, 0, v120);
            v172[0] = v131;
            v172[1] = v267;
            v172[2] = v30;
            if (Long.class == 0) {
                // goto LABEL_189;
            }
            if (Long.class == 0) {
                // goto LABEL_189;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_189;
            }
            v178 = Long.valueOf();
            v172[3] = v178;
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            v179 = Long.valueOf();
            v172[4] = v179;
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_189;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_189;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_189;
            }
            v183 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            if (Boolean.class == 0) {
                // goto LABEL_189;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_189;
            }
            v185 = v183.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            if (v19 != 0) {
                break;
            }
            if (v185 != 0) {
                if (0 == 0) {
                    return false;
                }
                // label LABEL_5:
                PopLocalFrame(0);
                return false;
            }
            if (0 >= 0xFF) {
            } else {
                v186 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (0 != 0) {
            // goto LABEL_5;
        }
    }

    // native EA: 0x46ef3c275730  ((La/CNM;)Z)
    // lift confidence: low
    private static boolean c(CNM arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, ExceptionCheck x563, ExceptionClear x1682, ExceptionOccurred x1718, GetStaticLongField x1, GetStaticObjectField x122, IsInstanceOf x2563, NewGlobalRef x56, NewObjectArray x224, NewStringUTF x112, SetObjectArrayElement x670, Throw x19, ThrowNew x20
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3c2c04b0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3c2c04c0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x53F5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Mi.c == 0) {
            // goto LABEL_206;
        }
        v158 = Mi.c.get(v9);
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
        if (Mi.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Mi.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Mi.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Mi.b, v40, 2);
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
        if (Mi.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Mi.d.get(v158);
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
            if (((int)(NativeSupport.raw(74351, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 74351, v119);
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
            if (((int)(NativeSupport.raw(74353, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 74353, v125);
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
                        if (((int)(NativeSupport.raw(74356, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x69004D002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 74356, v155);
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
            if (Mi.class == 0) {
                // goto LABEL_185;
            }
            if (Mi.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Mi.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Mi.class, Mi.d);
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
        if (Mi.c == 0) {
            // goto LABEL_206;
        }
        v158 = Mi.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3c2c2930  ((IJIIJ)I)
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

    // native EA: 0x46ef3c2c2a30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Mi.a(v73);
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

    // native EA: 0x46ef3c2c3630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Mi.class == 0) {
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
        if (((int)(NativeSupport.raw(74361, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 74361, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(74363, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 74363, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(74364, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 74364, v86);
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

    // native EA: 0x46ef3c2c48a0  ((JJ)I)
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
        if (Mi.class == 0) {
            // goto LABEL_138;
        }
        if (Mi.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mi.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Mi.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Mi.f[0] != 0) {
            // goto LABEL_7;
        }
        if (Mi.class == 0) {
            // goto LABEL_138;
        }
        if (Mi.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mi.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Mi.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Mi.e[0] != 0) && ((Mi.e[0] instanceof String) != 0)) {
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
                    v62 = ((-34) + ((v5 >> 35) & 0x7F)) + ((((-34) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Mi.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Mi.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Mi.e[0].toCharArray();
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
                        if (Mi.class == 0) {
                            break;
                        }
                        if (Mi.f == 0) {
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
                        if (Mi.f == 0) {
                            // goto LABEL_135;
                        }
                        Mi.f[(int)v6] = v50;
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

    // native EA: 0x46ef3c2c5760  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x192, GetStaticObjectField x3, NewGlobalRef x94, NewString x94, SetObjectArrayElement x95, ThrowNew x2
        return;
    }

    // native EA: 0x46ef3c2cf060  ((JJ)Ljava/lang/Class;)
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

        v53 = Mi.a(arg0);
        v54 = v53;
        if (Mi.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Mi.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Mi.e[0] == 0) || (v15 = Mi.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Mi.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Mi.class == 0) {
            // goto LABEL_41;
        }
        if (Mi.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Mi.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Mi.class, Mi.f);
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
        if (Mi.class == 0) {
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
        if (Mi.class == 0) {
            // goto LABEL_41;
        }
        if (Mi.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Mi.class, Mi.e);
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

    // native EA: 0x46ef3c2cf840  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3c2cfcc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.a == 0) {
            // goto LABEL_4;
        }
        v30 = Mi.a(arg0);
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
                if (Mi.class == 0) {
                    // goto LABEL_4;
                }
                if (Mi.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Mi.b(v30);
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

    // native EA: 0x46ef3c2d00a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.a == 0) {
            // goto LABEL_4;
        }
        v150 = Mi.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mi.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Mi.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Mi.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.e[0] != 0) {
            v16 = Mi.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Mi.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Mi.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Mi.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Mi.f[0] != 0) {
                        v150 = Mi.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Mi.f[0] != 0) {
                            v150 = Mi.f[0].substring(v151);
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
                            if (Mi.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Mi.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Mi.b(v150);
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
                            if (Mi.f[0] != 0) {
                                v150 = Mi.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Mi.f[0] != 0) {
                                    v150 = Mi.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Mi.f[0] != 0) {
                                        v150 = Mi.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Mi.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Mi.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Mi.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Mi.e == 0) {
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
                                                if (Mi.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Mi.e[(int)v151] = v124;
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
                                                        if (Mi.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Mi.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Mi.b(v150);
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
                                            if (Mi.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Mi.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(74389, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 74389, v94);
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
                                                if (((int)(NativeSupport.raw(74390, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 74390, v148);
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
                                            if (Mi.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Mi.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Mi.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Mi.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Mi.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Mi.b(&0x44C1281146041);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Mi.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Mi.class == 0) {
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
        v108 = Mi.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Mi.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Mi.e[0].getKey();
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

    // native EA: 0x46ef3c2d2080  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3c2d2800  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.a == 0) {
            // goto LABEL_4;
        }
        v37 = Mi.a(arg0);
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
                if (Mi.class == 0) {
                    // goto LABEL_4;
                }
                if (Mi.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Mi.b(v37);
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

    // native EA: 0x46ef3c2d2c60  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.a == 0) {
            // goto LABEL_4;
        }
        v315 = Mi.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mi.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Mi.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Mi.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Mi.e[0] == 0) || (v16 = Mi.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Mi.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Mi.e[0] != 0) {
                v315 = Mi.e[0].getKey();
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
        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        if (Mi.b == 0) {
            // goto LABEL_4;
        }
        v315 = Mi.b(v315);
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
                if (Mi.class == 0) {
                    // goto LABEL_4;
                }
                if (Mi.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Mi.b(v315);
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
        if (Mi.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Mi.a == 0) {
                // goto LABEL_4;
            }
            v315 = Mi.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(74391, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 74391, v105);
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
                v315 = Mi.b(&0x44C1281146041);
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
                            if (Mi.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Mi.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Mi.b(v315);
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
                        if (Mi.e == 0) {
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
                        if (Mi.e == 0) {
                            // goto LABEL_289;
                        }
                        Mi.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(74392, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 74392, v172);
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
                        if (((int)(NativeSupport.raw(74393, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 74393, v197);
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
                        if (Mi.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Mi.e[0].getName();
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
                        if (Mi.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Mi.e[0].getName();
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
                                if (((int)(NativeSupport.raw(74394, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 74394, v223);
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
                        if (Mi.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Mi.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Mi.b(&0x44C1281146041);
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
            if (Mi.class == 0) {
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

    // native EA: 0x46ef3c2d6180  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 163)) > 0x2D) || (, !(_bittest64(&0x200100000001, (int)(v139 + 93))))) {
            if (((int)v139) != 88) {
                if (Mi.class == 0) {
                    // goto LABEL_19;
                }
                if (Mi.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Mi.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Mi.class, Mi.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Mi.e == 0) {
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
                v139 = NativeSupport.raw(a1, Mi.class, Mi.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Mi.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Mi.class, Mi.a, arg4);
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
                                    if (v139 == 231) {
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
        if (Mi.class == 0) {
            // goto LABEL_19;
        }
        if (Mi.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Mi.class, Mi.c, arg4);
        v20 = env;
        if (Mi.e == 0) {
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
        v139 = NativeSupport.raw(a1, Mi.class, Mi.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Mi.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Mi.class, Mi.a, arg4);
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
                            case 163:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 195:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 208:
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
        if (((int)(NativeSupport.raw(74395, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 74395, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(74396, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 74396, v111);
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
        if (((int)(NativeSupport.raw(74397, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 74397, v114);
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

    // native EA: 0x46ef3c2d7fa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Mi.a(arg0);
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

    // native EA: 0x46ef3c2d8620  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Mi.class == 0) {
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
        if (Mi.class == 0) {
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
        if (((int)(NativeSupport.raw(74398, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 74398, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(74400, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 74400, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(74401, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 74401, v79);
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
            super.<init>(v86, Mi.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3c2d97d0  (()V)
    // lift confidence: low
    private static void _ea3a640600ccbcf259c7b42b9785e5a8() {
        // assembly fallback; JNI calls observed: AllocObject x4, CallNonvirtualVoidMethodA x3, CallObjectMethodA x6, CallStaticLongMethodA x1, CallStaticObjectMethodA x7, CallVoidMethodA x1, ExceptionCheck x382, GetArrayLength x36, GetPrimitiveArrayCritical x24, GetStaticLongField x1, GetStaticObjectField x68, NewByteArray x4, NewGlobalRef x40, NewLongArray x1, NewObjectArray x138, NewString x6, NewStringUTF x68, PopLocalFrame x1, ReleasePrimiti
        return;
    }

}
