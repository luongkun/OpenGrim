package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Tn
public class Tn {

    private static int v; // I
    private static int c; // I
    private static int V; // I
    private Map Q; // Ljava/util/Map;
    private int R; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Tn() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4090a9b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean Z(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, ExceptionCheck x244, ExceptionClear x24, ExceptionOccurred x52, GetArrayLength x2, GetIntField x4, GetObjectArrayElement x2, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x60, IsInstanceOf x25, IsSameObject x1, NewGlobalRef x22, NewObjectArray x89, NewStringUTF x45, PopLocalFrame x2, SetIntField x1, SetObjectArrayElement x266, Throw x9,
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef40919890  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void o(Object[] arg0) {
            byte v13;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v47;
            long v52;
            long v53;
            long v57;
            int v59;
            long v65;
            long v68;
            long v73;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v113;
            long v116;
            long v121;
            long v130;
            long v137;
            long v140;
            long v142;
            long v148;
            long v154;
            long v155;
            int v157;
            long v160;
            long v165;
            long v166;
            long v170;
            long v173;
            long v176;
            long v178;
            long v179;
            long v181;
            long v183;
            long v189;
            long v191;
            long v193;
            long v198;
            long v199;
            long v203;
            long v205;
            long v211;
            long v213;
            long v216;
            long v217;
            long v223;
            long v224;
            long v228;
            byte v229;
            long v231;
            long v232;
            long v234;
            long v236;
            long v237;
            long v243;
            long v244;
            long v248;
            long v250;
            long v251;
            long v253;
            long v256;
            long v260;
            long v262;
            long v268;
            long v269;
            long v274;
            long v276;
            long v279;
            long v281;
            long v287;
            long v290;
            long v295;
            long v296;
            long v300;
            long v302;
            long v304;
            long v311;
            long v316;
            long v325;
            long v327;
            long v333;
            long v336;
            long v343;
            long v345;
            long v351;
            long v352;
            long v357;
            long v359;
            long v362;
            long v364;
            long v370;
            long v373;
            long v378;
            long v379;
            long v383;
            long v386;
            long v388;
            long v395;
            long v400;
            long v409;
            long v411;
            long v417;
            long v419;
            long v420;
            long v424;
            long v428;
            long v432;
            long v435;
            long v436;
            long v438;
            long v440;
            long v443;
            long v448;
            long v454;
            long v463;
            long v465;
            long v471;
            long v473;
            long v480;
            long v484;
            long v489;
            long v492;
            long v497;
            long v499;
            long v501;
            long v507;
            long v511;
            long v513;
            long v516;
            long v518;
            long v522;
            long v524;
            long v527;
            long v533;
            long v534;
            long v535;
            long v536;
            long v544;
            long v545;
            long v547;
            long v548;

        v536 = 3;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[3] instanceof i9) == 0) {
            // label LABEL_64:
            // label LABEL_5:
            return;
        }
        v536 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_64;
        }
        if (arg0[1] == 0) {
            // goto LABEL_372;
        }
        v535 = arg0[1].longValue();
        v536 = 0;
        if (arg0 == 0) {
            // goto LABEL_372;
        }
        if ((((int)v536) >= arg0.length) || (((int)v536) < 0)) {
            // goto LABEL_66;
        }
        v535 = arg0[v536];
        if ((v535 instanceof wX) == 0) {
            // label LABEL_67:
            // goto LABEL_373;
        }
        v536 = 2;
        if (arg0 == 0) {
            // goto LABEL_372;
        }
        if ((((int)v536) >= arg0.length) || (((int)v536) < 0)) {
            // label LABEL_66:
            // goto LABEL_373;
        }
        v535 = arg0[v536];
        if ((v535 instanceof i9) == 0) {
            // goto LABEL_67;
        }
        v28 = Tn.a ^ v535;
        if (((int)(NativeSupport.raw(62537, v533))) == 0) {
            v545 = Object.lookup();
            return;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v545 = v545.findStatic();
            return;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v545;
            v88[1] = "I";
            v88[2] = v86;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 62537, v94);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (self.Q == 0) {
            // label LABEL_372:
            // label LABEL_373:
            return;
        }
        v535 = self.Q.get(v535);
        if ((v535 instanceof cZ) == 0) {
            // goto LABEL_67;
        }
        if (v40 == 0) {
            if (v535 == 0) {
                // goto LABEL_141;
            }
            if (((int)(NativeSupport.raw(62541, v533))) != 0) {
                // label LABEL_99:
                v97 = env;
                v98 = NativeSupport.raw(a1, 3, Object.class, 0);
                v98[0] = v535;
                v104 = Long.valueOf();
                v98[1] = v104;
                v105 = Long.valueOf();
                v98[2] = v105;
                v109 = InternalUtil.invokeSpread();
                if (v109 == v535) {
                    // goto LABEL_50;
                }
                // label LABEL_141:
                // goto LABEL_142;
                // goto LABEL_151;
                // goto LABEL_214;
            }
            // label LABEL_151:
            v154 = NativeSupport.exceptionOccurred();
            // goto LABEL_215;
            v97 = env;
            v183 = NativeSupport.raw(a1, 3, Class.class, 0);
            v97 = env;
            NativeSupport.raw(a1, v183, 0, MethodHandles.Lookup.class);
            v97 = env;
            NativeSupport.raw(a1, v183, 1, String.class);
            v97 = env;
            NativeSupport.raw(a1, v183, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_151;
            }
            v189 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            // goto LABEL_151;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_151;
            }
            v191 = env;
            if (self.findStatic != 0) {
                v522 = NativeSupport.raw(a1, aBxes);
                v548 = MethodType.methodType.findStatic();
                // goto LABEL_151;
                v97 = env;
                if (Class.class == 0) {
                    // goto LABEL_214;
                }
                v193 = NativeSupport.raw(a1, 3, Class.class, 0, v522, v189, MethodHandles.Lookup.class, v533);
                v97 = env;
                if (Object.class == 0) {
                    // goto LABEL_214;
                }
                NativeSupport.raw(a1, v193, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_151;
                }
                v198 = env;
                v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v193[1] = v199;
                v193[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_151;
                }
                v203 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_151;
                }
                v97 = env;
                v205 = NativeSupport.raw(a1, 3, Object.class, 0, v193);
                v205[0] = MethodType.methodType;
                v205[1] = "\u00da";
                v205[2] = v203;
                v533 = InternalUtil.invokeMethodHandle();
                v533 = InternalUtil.spreadOf();
                v211 = NewGlobalRef(v533);
                v533 = sub_46EF4360ED20(a1, 62541, v211);
                // goto LABEL_99;
                // goto LABEL_151;
                // goto LABEL_214;
                v154 = NativeSupport.raw(a1);
            } else {
                v154 = NativeSupport.raw(a1);
            }
            // label LABEL_215:
            v213 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v154, Pl.class)) == 0) {
                    v229 = v154 instanceof Pl;
                    // label LABEL_287:
                    if (v229 == 0) {
                        // goto LABEL_377;
                    }
                    // goto LABEL_289;
                }
                if (((int)(NativeSupport.raw(62543, v533))) != 0) {
                    // label LABEL_218:
                    v216 = env;
                    v217 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v217[0] = v154;
                    v223 = Long.valueOf();
                    v217[1] = v223;
                    v224 = Long.valueOf();
                    v217[2] = v224;
                    v228 = InternalUtil.invokeSpread();
                    if (v228 != 0) {
                        Throw();
                    } else {
                        v511 = env;
                        if (NullPointerException.class == 0) {
                            v232 = NativeSupport.raw(a1);
                            // goto LABEL_285;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_237;
                    // goto LABEL_284;
                }
                // label LABEL_237:
                v232 = NativeSupport.exceptionOccurred();
                // label LABEL_285:
                v181 = env;
                if (Pl.class == 0) {
                    // goto LABEL_485;
                }
                v229 = NativeSupport.raw(a1, v232, Pl.class);
                // goto LABEL_287;
                v216 = env;
                if (Class.class == 0) {
                    // goto LABEL_284;
                }
                v253 = NativeSupport.raw(a1, 3, Class.class, 0);
                v216 = env;
                // label LABEL_284:
                v232 = NativeSupport.raw(a1);
                // goto LABEL_285;
                NativeSupport.raw(a1, v253, 2, v256);
                if (methodType == 0) {
                    // goto LABEL_237;
                }
                v260 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_237;
                }
                // goto LABEL_237;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_237;
                }
                v262 = env;
                if (self.findStatic == 0) {
                    v232 = NativeSupport.raw(a1);
                    // goto LABEL_285;
                }
                v524 = NativeSupport.raw(a1, aBxes);
                v231.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_237;
                }
                v268 = env;
                v269 = NativeSupport.raw(a1, 3, Class.class, 0, v524, v260, MethodHandles.Lookup.class);
                v268 = env;
                NativeSupport.raw(a1, v269, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_283;
                }
                v274 = env;
                if (Long.TYPE == 0) {
                    v287 = NativeSupport.raw(a1);
                    // goto LABEL_500;
                }
                v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v269[1] = v276;
                v269[2] = Long.TYPE;
                // label LABEL_283:
                // label LABEL_500:
                if ((v287 instanceof Pl) == 0) {
                    // goto LABEL_513;
                }
                // label LABEL_289:
                if (((int)(NativeSupport.raw(62546, v533))) == 0) {
                    v302 = Object.lookup();
                    return;
                    v304 = new Class[3];
                    v304[0] = MethodHandles.Lookup.class;
                    v304[1] = String.class;
                    v304[2] = MethodType.class;
                    v311 = MethodType.methodType();
                    return;
                    v302.findStatic();
                    return;
                    v316 = new Class[3];
                    v316[0] = Object.class;
                    v316[1] = Long.TYPE;
                    v316[2] = Long.TYPE;
                    v325 = MethodType.methodType();
                    v327 = new Object[3];
                    v327[0] = v302;
                    v327[1] = "I";
                    v327[2] = v325;
                    v533 = InternalUtil.invokeMethodHandle();
                    v533 = InternalUtil.spreadOf();
                    v333 = NewGlobalRef(v533);
                    v533 = sub_46EF4360ED20(a1, 62546, v333);
                }
                v290 = new Object[3];
                v290[0] = v287;
                v295 = Long.valueOf();
                v290[1] = v295;
                v296 = Long.valueOf();
                v290[2] = v296;
                v300 = InternalUtil.invokeSpread();
                if (v300 == 0) {
                    return;
                }
                // label LABEL_300:
                Throw();
                return;
                v268 = env;
                v281 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
                v281[0] = v231;
                v281[1] = "I";
                v281[2] = v279;
                v533 = InternalUtil.invokeMethodHandle();
                v533 = InternalUtil.spreadOf();
                v516 = NewGlobalRef(v533);
                v533 = sub_46EF4360ED20(a1, 62543, v516);
                // goto LABEL_218;
                // goto LABEL_283;
                v287 = NativeSupport.raw(a1);
                // goto LABEL_500;
                v179 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_377;
            // label LABEL_214:
            v154 = NativeSupport.raw(a1);
            // goto LABEL_215;
        }
        // label LABEL_50:
        if (((int)(NativeSupport.raw(62547, v533))) == 0) {
            v111 = Object.lookup();
            return;
            v113 = new Class[3];
            v116 = env;
            NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v121 = MethodType.methodType();
            v111.findStatic();
            v130 = new Class[3];
            v130[0] = Object.class;
            v137 = GetStaticObjectField(Long.class);
            v130[1] = v137;
            v130[2] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v111;
            v142[1] = "\u00da";
            v142[2] = v140;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 62547, v148);
        }
        v47 = new Object[3];
        v47[0] = v300;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        v534 = v57.intValue();
        v535 = 1;
        v59 = v534 + 1;
        // label LABEL_142:
        if (arg0[3] != 0) {
            v534 = 4;
            v535 = lk.c(v535);
            v534 = NativeSupport.raw(a1, (int)v534, (int)v535);
        }
        v544 = 4;
        if (self == 0) {
            v178 = env;
            if (NullPointerException.class == 0) {
                v176 = NativeSupport.raw(a1);
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_186:
                v179 = NativeSupport.exceptionOccurred();
                v181 = env;
                if (Pl.class == 0) {
                    // goto LABEL_485;
                }
                if ((NativeSupport.raw(a1, v179, Pl.class)) == 0) {
                    // label LABEL_377:
                    Throw(v179);
                    return;
                }
                // goto LABEL_241;
            }
        }
        v176 = NativeSupport.exceptionOccurred();
        // label LABEL_239:
        v234 = env;
        if (Pl.class == 0) {
            // goto LABEL_376;
        }
        if ((NativeSupport.raw(a1, v176, Pl.class)) == 0) {
            // goto LABEL_377;
        }
        // label LABEL_241:
        if (((int)(NativeSupport.raw(62556, v533))) != 0) {
            // goto LABEL_242;
        }
        if (Object.class == 0) {
            // goto LABEL_258;
        }
        if (lookup == 0) {
            // goto LABEL_258;
        }
        v250 = Object.lookup();
        // goto LABEL_258;
        v236 = env;
        if (Class.class == 0) {
            // goto LABEL_357;
        }
        v336 = NativeSupport.raw(a1, 3, Class.class, 0);
        v236 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_357;
        }
        NativeSupport.raw(a1, v336, 0, MethodHandles.Lookup.class);
        v236 = env;
        if (String.class == 0) {
            // goto LABEL_357;
        }
        NativeSupport.raw(a1, v336, 1, String.class);
        v236 = env;
        if (MethodType.class == 0) {
            // goto LABEL_357;
        }
        NativeSupport.raw(a1, v336, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_258;
        }
        v343 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        // goto LABEL_258;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_258;
        }
        v345 = env;
        if (self.findStatic == 0) {
            v251 = NativeSupport.raw(a1);
            // goto LABEL_358;
        }
        v527 = NativeSupport.raw(a1, aBxes);
        v250.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if (Pl.class == 0) {
            v179 = NativeSupport.exceptionOccurred();
            // goto LABEL_377;
        }
        v351 = env;
        v352 = NativeSupport.raw(a1, 3, Class.class, 0, v527, v343, MethodHandles.Lookup.class);
        v351 = env;
        NativeSupport.raw(a1, v352, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_356;
        }
        v357 = env;
        if (Long.TYPE == 0) {
            v370 = NativeSupport.raw(a1);
            // label LABEL_506:
            if ((v370 instanceof Pl) != 0) {
                // label LABEL_361:
                if (((int)(NativeSupport.raw(62560, v533))) == 0) {
                    v386 = Object.lookup();
                    return;
                    v388 = new Class[3];
                    v388[0] = MethodHandles.Lookup.class;
                    v388[1] = String.class;
                    v388[2] = MethodType.class;
                    v395 = MethodType.methodType();
                    return;
                    v386.findStatic();
                    return;
                    v400 = new Class[3];
                    v400[0] = Object.class;
                    v400[1] = Long.TYPE;
                    v400[2] = Long.TYPE;
                    v409 = MethodType.methodType();
                    v411 = new Object[3];
                    v411[0] = v386;
                    v411[1] = "I";
                    v411[2] = v409;
                    v533 = InternalUtil.invokeMethodHandle();
                    v533 = InternalUtil.spreadOf();
                    v417 = NewGlobalRef(v533);
                    v533 = sub_46EF4360ED20(a1, 62560, v417);
                }
                v373 = new Object[3];
                v373[0] = v370;
                v378 = Long.valueOf();
                v373[1] = v378;
                v379 = Long.valueOf();
                v373[2] = v379;
                v383 = InternalUtil.invokeSpread();
                if (v383 == 0) {
                    // goto LABEL_372;
                }
                // goto LABEL_300;
            }
            // label LABEL_513:
            Throw(v370);
            return;
        }
        v359 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v352[1] = v359;
        v352[2] = Long.TYPE;
        // label LABEL_356:
        // goto LABEL_506;
        v351 = env;
        v364 = NativeSupport.raw(a1, 3, Object.class, 0, v352);
        v364[0] = v250;
        v364[1] = "I";
        v364[2] = v362;
        v533 = InternalUtil.invokeMethodHandle();
        v533 = InternalUtil.spreadOf();
        v518 = NewGlobalRef(v533);
        v533 = sub_46EF4360ED20(a1, 62556, v518);
        // label LABEL_242:
        v236 = env;
        v237 = NativeSupport.raw(a1, 3, Object.class, 0);
        v237[0] = v383;
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_258;
        }
        v243 = Long.valueOf();
        v237[1] = v243;
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        v244 = Long.valueOf();
        v237[2] = v244;
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_258;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_258;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_258;
        }
        v248 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if (v248 != 0) {
            Throw();
            // label LABEL_258:
            v251 = NativeSupport.exceptionOccurred();
            // goto LABEL_358;
        }
        v513 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_258;
        v251 = NativeSupport.raw(a1);
        // label LABEL_358:
        v234 = env;
        if ((NativeSupport.raw(a1, v251, Pl.class)) != 0) {
            // label LABEL_360:
            // goto LABEL_361;
        }
        // goto LABEL_377;
        // label LABEL_376:
        NativeSupport.raw(a1);
        // goto LABEL_377;
        // label LABEL_357:
        v251 = NativeSupport.raw(a1);
        // goto LABEL_358;
        // goto LABEL_356;
        v370 = NativeSupport.raw(a1);
        // goto LABEL_506;
        v534 = NativeSupport.getField(v251, v155);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v535 = v59;
        if (v40 != 0) {
            // goto LABEL_160;
        }
        v536 = v544;
        if (v59 < ((int)v544)) {
            v535 = 4;
            // goto LABEL_160;
        }
        v535 = 11184;
        v536 = v28 ^ 0x714BFBDF6C253CE8;
        if (((int)(NativeSupport.raw(62558, v533))) != 0) {
            // goto LABEL_407;
        }
        if (Object.class == 0) {
            // goto LABEL_427;
        }
        if (lookup == 0) {
            // goto LABEL_427;
        }
        v435 = Object.lookup();
        // goto LABEL_427;
        v419 = env;
        if (Class.class == 0) {
            // goto LABEL_481;
        }
        v473 = NativeSupport.raw(a1, 3, Class.class, 0);
        v419 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_481;
        }
        NativeSupport.raw(a1, v473, 0, MethodHandles.Lookup.class);
        v419 = env;
        if (String.class == 0) {
            // goto LABEL_481;
        }
        NativeSupport.raw(a1, v473, 1, String.class);
        v419 = env;
        if (MethodType.class == 0) {
            // goto LABEL_481;
        }
        NativeSupport.raw(a1, v473, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_427;
        }
        v480 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (Tn.class == 0) {
            // goto LABEL_427;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_427;
        }
        v484 = env;
        if (self.findStatic == 0) {
            v436 = NativeSupport.raw(a1);
            // goto LABEL_482;
        }
        NativeSupport.raw(a1, "a");
        v545 = v435.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (Integer.class == 0) {
            // goto LABEL_427;
        }
        v489 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_510;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v419 = env;
        if (Class.class == 0) {
            // goto LABEL_481;
        }
        v492 = NativeSupport.raw(a1, 2, Class.class, 0);
        v492[0] = Integer.TYPE;
        if (Long.class == 0) {
            // label LABEL_427:
            v436 = NativeSupport.exceptionOccurred();
            // goto LABEL_482;
        }
        v489 = env;
        if (Long.TYPE == 0) {
            // label LABEL_510:
            v436 = NativeSupport.raw(a1);
            // label LABEL_482:
            v181 = env;
            if ((NativeSupport.raw(a1, v436, Pl.class)) == 0) {
                // goto LABEL_377;
            }
            // goto LABEL_360;
            // label LABEL_485:
            NativeSupport.raw(a1);
            // goto LABEL_377;
        }
        v497 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v492[1] = v497;
        if (MethodType.class == 0) {
            // goto LABEL_427;
        }
        v499 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v419 = env;
        if (Object.class == 0) {
            // goto LABEL_481;
        }
        v501 = NativeSupport.raw(a1, 3, Object.class, 0, v492, v480);
        v501[0] = v435;
        v501[1] = "v";
        v501[2] = v499;
        if (InternalUtil.class == 0) {
            // goto LABEL_427;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_427;
        }
        v533 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_427;
        }
        v533 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v507 = NewGlobalRef(v533);
        v533 = sub_46EF4360ED20(a1, 62558, v507);
        // label LABEL_407:
        v419 = env;
        if (Object.class == 0) {
            // label LABEL_481:
            v436 = NativeSupport.raw(a1);
            // goto LABEL_482;
        }
        v420 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_427;
        }
        if (Integer.class == 0) {
            // goto LABEL_427;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_427;
        }
        v424 = Integer.valueOf();
        v420[0] = v424;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_427;
        }
        v428 = Long.valueOf();
        v420[1] = v428;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_427;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_427;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_427;
        }
        v432 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (Integer.class == 0) {
            // goto LABEL_427;
        }
        if (self.intValue == 0) {
            // goto LABEL_427;
        }
        v535 = v432.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        // label LABEL_160:
        v157 = v534 + v535;
        if (((int)(NativeSupport.raw(62561, v533))) == 0) {
            v438 = Object.lookup();
            return;
            v440 = new Class[3];
            v443 = env;
            NativeSupport.raw(a1, v440, 0, MethodHandles.Lookup.class);
            v440[1] = String.class;
            v440[2] = MethodType.class;
            v448 = MethodType.methodType();
            v547 = v438.findStatic();
            v454 = new Class[3];
            v454[0] = Object.class;
            v454[1] = Long.TYPE;
            v454[2] = Long.TYPE;
            v463 = MethodType.methodType();
            v465 = new Object[3];
            v465[0] = v438;
            v465[1] = "\u00da";
            v465[2] = v463;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v471 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 62561, v471);
        }
        v160 = new Object[3];
        v160[0] = v535;
        v165 = Long.valueOf();
        v160[1] = v165;
        v166 = Long.valueOf();
        v160[2] = v166;
        v170 = InternalUtil.invokeSpread();
        v173 = new cZ();
        if (v173 == 0) {
            return;
        }
        if (v173 != 0) {
            super.<init>(v535);
            if (self.Q != 0) {
                v534 = self.Q.put(v170);
                return;
            }
        }
        // goto LABEL_372;
    }

     boolean t(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef4091f980  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean u(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            long v32;
            long v34;
            byte v37;
            long v39;
            long v42;
            long v44;
            long v46;
            long v47;
            long v54;
            long v56;
            long v62;
            long v64;
            long v65;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v89;
            long v90;
            int v96;
            long v98;
            long v100;
            long v101;
            long v107;
            long v109;
            long v115;
            long v117;
            long v118;
            long v123;
            long v126;
            long v128;
            long v134;
            long v136;
            long v142;
            long v143;
            int v149;
            long v151;
            int v153;
            long v155;
            long v157;
            long v158;
            long v165;
            long v167;
            long v173;
            long v175;
            long v176;
            long v181;
            long v184;
            long v186;
            long v192;
            long v194;
            long v195;
            long v201;
            long v202;
            long v206;
            int v208;
            int v209;
            long v216;
            long v219;
            long v224;
            long v228;
            long v234;
            long v237;
            long v239;
            long v245;
            long v247;
            long v250;
            long v252;
            long v253;
            long v259;
            long v260;
            long v264;
            long v266;
            long v267;
            long v269;
            byte v271;
            long v272;
            long v273;
            long v275;
            long v277;
            byte v281;
            long v282;
            long v283;
            long v288;
            long v289;
            long v295;
            long v296;
            long v300;
            long v302;
            long v303;
            long v305;
            byte v306;
            long v310;
            long v311;
            long v317;
            long v318;
            long v322;
            long v324;
            long v325;
            long v327;
            long v329;
            long v330;
            long v333;
            long v337;
            long v339;
            long v344;
            long v345;
            long v350;
            long v352;
            long v356;
            long v357;
            long v359;
            long v366;
            long v368;
            long v373;
            long v374;
            long v379;
            long v381;
            long v385;
            long v386;
            long v389;
            long v391;
            long v398;
            long v403;
            long v406;
            long v414;
            long v416;
            long v422;
            long v426;
            long v429;
            long v433;
            long v435;
            long v440;
            long v441;
            long v446;
            long v448;
            long v452;
            long v453;
            long v456;
            long v462;
            long v463;
            long v467;
            long v470;
            long v472;
            long v479;
            long v484;
            long v487;
            long v495;
            long v497;
            long v503;
            long v506;
            long v508;
            long v510;
            long v512;
            long v518;
            long v521;
            long v527;
            long v530;
            long v536;
            long v539;
            long v541;
            long v545;
            long v553;
            long v554;
            long v558;
            long v561;

        if (arg0 == 0) {
            // goto LABEL_416;
        }
        if (arg0.length <= 0) {
            // goto LABEL_417;
        }
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_194:
            // goto LABEL_417;
        }
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (self.longValue == 0) {
            // goto LABEL_419;
        }
        if (arg0[0] == 0) {
            // goto LABEL_416;
        }
        v11 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (Tn.class == 0) {
            // goto LABEL_419;
        }
        if (Tn.a == 0) {
            // goto LABEL_419;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (((int)(NativeSupport.raw(62538, v553))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_419;
            }
            if (lookup == 0) {
                // goto LABEL_419;
            }
            v554 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            // goto LABEL_419;
            if (Class.class == 0) {
                // goto LABEL_419;
            }
            v216 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_419;
            }
            v219 = env;
            NativeSupport.raw(a1, v216, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_419;
            }
            v216[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_419;
            }
            v216[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_419;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_419;
            }
            if (self.findStatic == 0) {
                // goto LABEL_419;
            }
            v554 = v554.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            // goto LABEL_419;
            if (Class.class == 0) {
                // goto LABEL_419;
            }
            v228 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_419;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_419;
            }
            v234 = GetStaticObjectField(Long.class);
            v228[0] = v234;
            v228[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_419;
            }
            v237 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (Object.class == 0) {
                // goto LABEL_419;
            }
            v239 = new Object[3];
            v239[0] = v554;
            v239[1] = "I";
            v239[2] = v237;
            if (InternalUtil.class == 0) {
                // goto LABEL_419;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_419;
            }
            v553 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_419;
            }
            v553 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            v245 = NewGlobalRef(v553);
            v553 = sub_46EF4360ED20(a1, 62538, v245);
        }
        if (Object.class == 0) {
            // goto LABEL_419;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_419;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        v23 = v11 ^ Tn.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_419;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_419;
        }
        v28 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_419;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
        }
        if (Tn.class == 0) {
            // goto LABEL_419;
        }
        if (self.Q == 0) {
            // goto LABEL_419;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (Map.class == 0) {
            // goto LABEL_419;
        }
        if (self.values == 0) {
            // goto LABEL_419;
        }
        if (self.Q == 0) {
            // goto LABEL_416;
        }
        v32 = self.Q.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (Collection.class == 0) {
            // goto LABEL_419;
        }
        if (self.iterator == 0) {
            // goto LABEL_419;
        }
        if (v32 == 0) {
            // label LABEL_416:
            // label LABEL_417:
            // goto LABEL_419;
        }
        v34 = v32.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (Iterator.class == 0) {
            // goto LABEL_419;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_419;
            }
            if (v34 == 0) {
                // goto LABEL_416;
            }
            v37 = v34.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (v37 == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_419;
            }
            v39 = v34.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (cZ.class == 0) {
                // goto LABEL_419;
            }
            v42 = env;
            if ((NativeSupport.raw(a1, v39, cZ.class)) == 0) {
                // goto LABEL_194;
            }
            if (((int)(NativeSupport.raw(62539, v553))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_224;
                }
                if (lookup == 0) {
                    // goto LABEL_224;
                }
                v44 = Object.lookup();
                // goto LABEL_224;
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_225;
                }
                v47 = NativeSupport.raw(a1, 3, Class.class, 0);
                v46 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
                v46 = env;
                if (String.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v47, 1, String.class);
                v46 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v47, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_224;
                }
                v54 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                // goto LABEL_224;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_224;
                }
                v56 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, aBxes);
                    v558 = v44.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_224;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_224;
                    }
                    v62 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_304;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v46 = env;
                    NativeSupport.raw(a1, v64, 0, v65);
                    if (Long.class == 0) {
                        // goto LABEL_224;
                    }
                    v62 = env;
                    v70 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v64[1] = v70;
                    v64[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_224;
                    }
                    v73 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_224;
                    }
                    v46 = env;
                    if (Object.class == 0) {
                        // goto LABEL_225;
                    }
                    v75 = NativeSupport.raw(a1, 3, Object.class, 0, v64, v54);
                    v75[0] = v44;
                    v75[1] = "\u00da";
                    v75[2] = v73;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_224;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_224;
                    }
                    v553 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_224;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_224;
                    }
                    v553 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_224;
                    }
                    v81 = NewGlobalRef(v553);
                    v553 = sub_46EF4360ED20(a1, 62539, v81);
                    // goto LABEL_74;
                    // label LABEL_304:
                    v247 = NativeSupport.raw(a1);
                } else {
                    v247 = NativeSupport.raw(a1);
                }
                // label LABEL_226:
                v250 = env;
                if (Pl.class == 0) {
                    // goto LABEL_460;
                }
                if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
                    // goto LABEL_461;
                }
                if (((int)(NativeSupport.raw(62542, v553))) != 0) {
                    // label LABEL_229:
                    v252 = env;
                    if (Object.class != 0) {
                        v253 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v253[0] = v247;
                        v259 = Long.valueOf();
                        v253[1] = v259;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_243;
                        }
                        v260 = Long.valueOf();
                        v253[2] = v260;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_243;
                        }
                        v264 = InternalUtil.invokeSpread();
                        v266 = env;
                        if (NativeSupport.hasException()) {
                            v267 = NativeSupport.raw(a1);
                            // label LABEL_244:
                            v250 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_460;
                            }
                            v271 = NativeSupport.raw(a1, v267, Pl.class);
                            // goto LABEL_246;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v264 != 0) {
                                Throw(v264);
                            } else {
                                v506 = env;
                                if (NullPointerException.class == 0) {
                                    v267 = NativeSupport.raw(a1);
                                    // goto LABEL_244;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_243:
                        v267 = NativeSupport.exceptionOccurred();
                        // goto LABEL_244;
                        v282 = NativeSupport.exceptionOccurred();
                    } else {
                        v282 = NativeSupport.raw(a1);
                    }
                    v250 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_460;
                    }
                    if ((NativeSupport.raw(a1, v282, Pl.class)) == 0) {
                        // goto LABEL_461;
                    }
                    // goto LABEL_265;
                }
                if (Object.class == 0) {
                    // goto LABEL_243;
                }
                if (lookup == 0) {
                    // goto LABEL_243;
                }
                v269 = Object.lookup();
                // goto LABEL_243;
                v329 = env;
                if (Class.class == 0) {
                    // goto LABEL_378;
                }
                v330 = NativeSupport.raw(a1, 3, Class.class, 0);
                v329 = env;
                // label LABEL_378:
                v267 = NativeSupport.raw(a1);
                // goto LABEL_244;
                NativeSupport.raw(a1, v330, 2, v333);
                if (methodType == 0) {
                    // goto LABEL_243;
                }
                v337 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_243;
                }
                // goto LABEL_243;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_243;
                }
                v339 = env;
                if (self.findStatic == 0) {
                    v267 = NativeSupport.raw(a1);
                    // goto LABEL_244;
                }
                v539 = NativeSupport.raw(a1, aBxes);
                v269.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_243;
                }
                if (Pl.class == 0) {
                    // goto LABEL_475;
                }
                v344 = env;
                v345 = NativeSupport.raw(a1, 3, Class.class, 0, v539, v337);
                v344 = env;
                NativeSupport.raw(a1, v345, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_325;
                }
                v350 = env;
                if (Long.TYPE == 0) {
                    v357 = NativeSupport.raw(a1);
                    // goto LABEL_495;
                }
                v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v345[1] = v352;
                v345[2] = Long.TYPE;
                // label LABEL_325:
                // label LABEL_495:
                v271 = v357 instanceof Pl;
                // label LABEL_246:
                if (v271 == 0) {
                    // goto LABEL_461;
                }
                // goto LABEL_265;
                v344 = env;
                v512 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
                v512[0] = v269;
                v512[1] = "I";
                v512[2] = v356;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v518 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(a1, 62542, v518);
                // goto LABEL_229;
                // goto LABEL_325;
                v357 = NativeSupport.raw(a1);
                // goto LABEL_495;
            }
            // label LABEL_74:
            v46 = env;
            if (Object.class == 0) {
                // goto LABEL_225;
            }
            v83 = NativeSupport.raw(a1, 3, Object.class, 0);
            v83[0] = v39;
            if (Long.class == 0) {
                // goto LABEL_224;
            }
            if (Long.class == 0) {
                // goto LABEL_224;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_224;
            }
            v89 = Long.valueOf();
            v83[1] = v89;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            v90 = Long.valueOf();
            v83[2] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            // label LABEL_224:
            v247 = NativeSupport.exceptionOccurred();
            // goto LABEL_226;
            if ((v23 <= 0x691D5E7B5CFAEE10) && (v345 != 0)) {
                break;
            }
            if ((v23 <= 0) || (v345 != 0)) {
                if (v345 != 0) {
                    break;
                }
                // goto LABEL_143;
            }
            if (((int)(NativeSupport.raw(62544, v553))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_248;
                }
                if (lookup == 0) {
                    // goto LABEL_248;
                }
                v98 = Object.lookup();
                // goto LABEL_248;
                v100 = env;
                if (Class.class == 0) {
                    // goto LABEL_262;
                }
                v101 = NativeSupport.raw(a1, 3, Class.class, 0);
                v100 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_262;
                }
                NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
                v100 = env;
                if (String.class == 0) {
                    // goto LABEL_262;
                }
                NativeSupport.raw(a1, v101, 1, String.class);
                v100 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_262;
                }
                NativeSupport.raw(a1, v101, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_248;
                }
                v107 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_248;
                }
                // goto LABEL_248;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_248;
                }
                v109 = env;
                if (self.findStatic == 0) {
                    v272 = NativeSupport.raw(a1);
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, aBxes);
                v561 = v98.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_248;
                }
                if (Integer.class == 0) {
                    // goto LABEL_248;
                }
                v115 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_381;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v100 = env;
                // label LABEL_262:
                v272 = NativeSupport.raw(a1);
                // goto LABEL_263;
                NativeSupport.raw(a1, v117, 0, v118);
                if (Long.class == 0) {
                    // goto LABEL_248;
                }
                v115 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_381:
                    v272 = NativeSupport.raw(a1);
                    // goto LABEL_263;
                }
                v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v117[1] = v123;
                v117[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_248;
                }
                v126 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_248;
                }
                v100 = env;
                if (Object.class == 0) {
                    // goto LABEL_262;
                }
                v128 = NativeSupport.raw(a1, 3, Object.class, 0, v117, v107);
                v128[0] = v98;
                v128[1] = "\u00da";
                v128[2] = v126;
                if (InternalUtil.class == 0) {
                    // goto LABEL_248;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_248;
                }
                v553 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_248;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_248;
                }
                v553 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_248;
                }
                v134 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(a1, 62544, v134);
            }
            v100 = env;
            if (Object.class == 0) {
                // goto LABEL_262;
            }
            v136 = NativeSupport.raw(a1, 3, Object.class, 0);
            v136[0] = v39;
            if (Long.class == 0) {
                // goto LABEL_248;
            }
            if (Long.class == 0) {
                // goto LABEL_248;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_248;
            }
            v142 = Long.valueOf();
            v136[1] = v142;
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            v143 = Long.valueOf();
            v136[2] = v143;
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            // label LABEL_248:
            v272 = NativeSupport.exceptionOccurred();
            // label LABEL_263:
            v275 = env;
            if (Pl.class == 0) {
                // goto LABEL_299;
            }
            if ((NativeSupport.raw(a1, v272, Pl.class)) == 0) {
                v306 = v272 instanceof Pl;
                // goto LABEL_282;
            }
            // label LABEL_265:
            if (((int)(NativeSupport.raw(62545, v553))) != 0) {
                // goto LABEL_266;
            }
            if (Object.class == 0) {
                // goto LABEL_280;
            }
            if (lookup == 0) {
                // goto LABEL_280;
            }
            v305 = Object.lookup();
            // goto LABEL_280;
            v288 = env;
            if (Class.class == 0) {
                // goto LABEL_346;
            }
            v359 = NativeSupport.raw(a1, 3, Class.class, 0);
            v288 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v359, 0, MethodHandles.Lookup.class);
            v288 = env;
            if (String.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v359, 1, String.class);
            v288 = env;
            if (MethodType.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v359, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_280;
            }
            v366 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            // goto LABEL_280;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_280;
            }
            v368 = env;
            if (self.findStatic == 0) {
                v303 = NativeSupport.raw(a1);
                // goto LABEL_347;
            }
            v541 = NativeSupport.raw(a1, aBxes);
            v305.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_280:
                v303 = NativeSupport.exceptionOccurred();
                // goto LABEL_347;
            }
            if (Pl.class == 0) {
                // goto LABEL_475;
            }
            v373 = env;
            v374 = NativeSupport.raw(a1, 3, Class.class, 0, v541, v366);
            v373 = env;
            NativeSupport.raw(a1, v374, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_345:
                v386 = NativeSupport.exceptionOccurred();
                // goto LABEL_505;
            }
            v379 = env;
            if (Long.TYPE == 0) {
                v386 = NativeSupport.raw(a1);
                // goto LABEL_505;
            }
            v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v374[1] = v381;
            v374[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_345;
            }
            v385 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            v373 = env;
            v521 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
            v521[0] = v305;
            v521[1] = "I";
            v521[2] = v385;
            v553 = InternalUtil.invokeMethodHandle();
            v553 = InternalUtil.spreadOf();
            v527 = NewGlobalRef(v553);
            v553 = sub_46EF4360ED20(a1, 62545, v527);
            // label LABEL_266:
            v288 = env;
            v289 = NativeSupport.raw(a1, 3, Object.class, 0);
            v289[0] = v272;
            if (Long.class == 0) {
                // goto LABEL_280;
            }
            if (Long.class == 0) {
                // goto LABEL_280;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_280;
            }
            v295 = Long.valueOf();
            v289[1] = v295;
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            v296 = Long.valueOf();
            v289[2] = v296;
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_280;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_280;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_280;
            }
            v300 = InternalUtil.invokeSpread();
            v302 = env;
            if (NativeSupport.hasException()) {
                v303 = NativeSupport.raw(a1);
                // goto LABEL_347;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_280;
            }
            if (v300 != 0) {
                Throw(v300);
                // goto LABEL_280;
            }
            v508 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_280;
            v303 = NativeSupport.raw(a1);
            // label LABEL_347:
            v250 = env;
            if ((NativeSupport.raw(a1, v303, Pl.class)) == 0) {
                // goto LABEL_461;
            }
            // goto LABEL_349;
            // goto LABEL_460;
            // label LABEL_346:
            v303 = NativeSupport.raw(a1);
            // goto LABEL_347;
            // goto LABEL_345;
            v386 = NativeSupport.raw(a1);
            // label LABEL_505:
            if ((v386 instanceof Pl) == 0) {
                // goto LABEL_461;
            }
            // goto LABEL_349;
            if (v96 >= v149) {
                // goto LABEL_187;
            }
            if (self == 0) {
                v151 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_457;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_454;
                }
            }
            if (Tn.class == 0) {
                // label LABEL_454:
                v503 = NativeSupport.exceptionOccurred();
                // goto LABEL_458;
            }
            v151 = env;
            if (self.R == 0) {
                // label LABEL_457:
                v503 = NativeSupport.raw(a1);
                // label LABEL_458:
                v250 = env;
                v306 = NativeSupport.raw(a1, v503, Pl.class);
                // label LABEL_282:
                if (v306 == 0) {
                    // label LABEL_461:
                    Throw(v503);
                    // goto LABEL_419;
                }
                // label LABEL_349:
                if (((int)(NativeSupport.raw(62549, v553))) == 0) {
                    v389 = Object.lookup();
                    v391 = new Class[3];
                    v391[0] = MethodHandles.Lookup.class;
                    v391[1] = String.class;
                    v391[2] = MethodType.class;
                    v398 = MethodType.methodType();
                    v389.findStatic();
                    v403 = new Class[3];
                    v406 = env;
                    NativeSupport.raw(a1, v403, 0, Object.class);
                    v403[1] = Long.TYPE;
                    v403[2] = Long.TYPE;
                    v414 = MethodType.methodType();
                    v416 = new Object[3];
                    v416[0] = v389;
                    v416[1] = "I";
                    v416[2] = v414;
                    v553 = InternalUtil.invokeMethodHandle();
                    v553 = InternalUtil.spreadOf();
                    v422 = NewGlobalRef(v553);
                    // goto LABEL_450;
                    // label LABEL_419:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return false;
                }
                // label LABEL_406:
                if (Object.class == 0) {
                    // goto LABEL_419;
                }
                v456 = new Object[3];
                v456[0] = v503;
                if (Long.class == 0) {
                    // goto LABEL_419;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_419;
                }
                v462 = Long.valueOf();
                v456[1] = v462;
                if (NativeSupport.hasException()) {
                    // goto LABEL_419;
                }
                v463 = Long.valueOf();
                v456[2] = v463;
                if (NativeSupport.hasException()) {
                    // goto LABEL_419;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_419;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_419;
                }
                v467 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_419;
                }
                if (v467 == 0) {
                    // goto LABEL_416;
                }
                // label LABEL_476:
                Throw(v467);
                // goto LABEL_419;
                // label LABEL_460:
                NativeSupport.raw(a1);
                // goto LABEL_461;
            }
            v153 = NativeSupport.raw(a1, self, self.R);
            if (NativeSupport.hasException()) {
                // goto LABEL_454;
            }
            // label LABEL_143:
            v558 = v153;
            if (((int)(NativeSupport.raw(62550, v553))) == 0) {
                // label LABEL_249:
                v273 = NativeSupport.exceptionOccurred();
                // goto LABEL_250;
                v155 = Object.class.method();
                // goto LABEL_255;
                v157 = env;
                if (Class.class == 0) {
                    // goto LABEL_284;
                }
                v158 = NativeSupport.raw(a1, 3, Class.class, 0);
                v157 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
                v157 = env;
                if (String.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v158, 1, String.class);
                v157 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v158, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_255;
                }
                v165 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                // goto LABEL_255;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_255;
                }
                v167 = env;
                if (self.findStatic == 0) {
                    v283 = NativeSupport.raw(a1);
                    // label LABEL_285:
                    v275 = env;
                    if ((NativeSupport.raw(a1, v283, Pl.class)) == 0) {
                        if ((v283 instanceof Pl) == 0) {
                            // goto LABEL_461;
                        }
                        // goto LABEL_405;
                    }
                    // goto LABEL_287;
                    // label LABEL_299:
                    NativeSupport.raw(a1);
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, aBxes);
                v561 = v155.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                if (Integer.class == 0) {
                    // goto LABEL_255;
                }
                v173 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v157 = env;
                // label LABEL_284:
                v283 = NativeSupport.raw(a1);
                // goto LABEL_285;
                NativeSupport.raw(a1, v175, 0, v176);
                if (Long.class == 0) {
                    // goto LABEL_255;
                }
                v173 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_380:
                    v283 = NativeSupport.raw(a1);
                    // goto LABEL_285;
                }
                v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v175[1] = v181;
                v175[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_255;
                }
                v184 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                v157 = env;
                if (Object.class == 0) {
                    // goto LABEL_284;
                }
                v186 = NativeSupport.raw(a1, 3, Object.class, 0, v175, v165);
                v186[0] = v155;
                v186[1] = "\u00da";
                v186[2] = v184;
                // label LABEL_255:
                v283 = NativeSupport.exceptionOccurred();
                // goto LABEL_285;
                v192 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(a1, 62550, v192);
            }
            v194 = env;
            if (Object.class == 0) {
                v273 = NativeSupport.raw(a1);
                // label LABEL_250:
                v275 = env;
                if ((NativeSupport.raw(a1, v273, Pl.class)) == 0) {
                    v277 = env;
                    // label LABEL_253:
                    v281 = NativeSupport.raw(a1, v273, Pl.class);
                    // label LABEL_404:
                    if (v281 == 0) {
                        // goto LABEL_461;
                    }
                    // label LABEL_405:
                    if (((int)(NativeSupport.raw(62552, v553))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_419;
                        }
                        if (lookup == 0) {
                            // goto LABEL_419;
                        }
                        v470 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_419;
                        }
                        // goto LABEL_419;
                        if (Class.class == 0) {
                            // goto LABEL_419;
                        }
                        v472 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_419;
                        }
                        v472[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_419;
                        }
                        v472[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_419;
                        }
                        v472[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_419;
                        }
                        v479 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_419;
                        }
                        // goto LABEL_419;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_419;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_419;
                        }
                        v470.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_419;
                        }
                        // goto LABEL_419;
                        if (Class.class == 0) {
                            // goto LABEL_419;
                        }
                        v484 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_419;
                        }
                        v487 = env;
                        NativeSupport.raw(a1, v484, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_419;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_419;
                        }
                        v484[1] = Long.TYPE;
                        v484[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_419;
                        }
                        v495 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_419;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_419;
                        }
                        v497 = new Object[3];
                        v497[0] = v470;
                        v497[1] = "I";
                        v497[2] = v495;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_419;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_419;
                        }
                        v553 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_419;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_419;
                        }
                        v553 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_419;
                        }
                        v422 = NewGlobalRef(v553);
                        // label LABEL_450:
                        v553 = sub_46EF4360ED20(a1, 62552, v422);
                    }
                    // goto LABEL_406;
                }
                // label LABEL_287:
                if (((int)(NativeSupport.raw(62551, v553))) != 0) {
                    // goto LABEL_288;
                }
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                if (lookup == 0) {
                    // goto LABEL_303;
                }
                v327 = Object.lookup();
                // goto LABEL_303;
                v310 = env;
                if (Class.class == 0) {
                    // goto LABEL_401;
                }
                v426 = NativeSupport.raw(a1, 3, Class.class, 0);
                v310 = env;
                // label LABEL_401:
                v325 = NativeSupport.raw(a1);
                // goto LABEL_402;
                NativeSupport.raw(a1, v426, 2, v429);
                if (methodType == 0) {
                    // goto LABEL_303;
                }
                v433 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                // goto LABEL_303;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_303;
                }
                v435 = env;
                if (self.findStatic == 0) {
                    v325 = NativeSupport.raw(a1);
                    // goto LABEL_402;
                }
                v545 = NativeSupport.raw(a1, aBxes);
                v327.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v440 = env;
                v441 = NativeSupport.raw(a1, 3, Class.class, 0, v545, v433);
                v440 = env;
                NativeSupport.raw(a1, v441, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_400;
                }
                v446 = env;
                if (Long.TYPE == 0) {
                    v453 = NativeSupport.raw(a1);
                    // goto LABEL_515;
                }
                v448 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v441[1] = v448;
                v441[2] = Long.TYPE;
                // label LABEL_400:
                // label LABEL_515:
                v277 = env;
                // goto LABEL_253;
                v440 = env;
                v530 = NativeSupport.raw(a1, 3, Object.class, 0, v441);
                v530[0] = v327;
                v530[1] = "I";
                v530[2] = v452;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v536 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(a1, 62551, v536);
                // label LABEL_288:
                v310 = env;
                v311 = NativeSupport.raw(a1, 3, Object.class, 0);
                v311[0] = v453;
                v317 = Long.valueOf();
                v311[1] = v317;
                v318 = Long.valueOf();
                v311[2] = v318;
                v322 = InternalUtil.invokeSpread();
                v324 = env;
                if (NativeSupport.hasException()) {
                    v325 = NativeSupport.raw(a1);
                    // label LABEL_402:
                    v250 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_460;
                    }
                    v281 = NativeSupport.raw(a1, v325, Pl.class);
                    // goto LABEL_404;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v322 != 0) {
                        Throw(v322);
                    } else {
                        v510 = env;
                        if (NullPointerException.class == 0) {
                            v325 = NativeSupport.raw(a1);
                            // goto LABEL_402;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_303:
                v325 = NativeSupport.exceptionOccurred();
                // goto LABEL_402;
                // goto LABEL_401;
                // goto LABEL_400;
                v453 = NativeSupport.raw(a1);
                // goto LABEL_515;
                // label LABEL_475:
                v467 = NativeSupport.exceptionOccurred();
                // goto LABEL_476;
                // goto LABEL_299;
            }
            v195 = NativeSupport.raw(a1, 3, Object.class, 0);
            v195[0] = v39;
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_249;
            }
            v201 = Long.valueOf();
            v195[1] = v201;
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v202 = Long.valueOf();
            v195[2] = v202;
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_249;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_249;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_249;
            }
            v206 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (Integer.class == 0) {
                // goto LABEL_249;
            }
            if (self.intValue == 0) {
                // goto LABEL_249;
            }
            v208 = v206.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (((int)v558) < v208) {
                break;
            }
            // label LABEL_187:
            if (0 >= 0xFF) {
            } else {
                v209 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_419;
            }
        }
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef40925640  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void W(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v26;
            long v30;
            int v32;
            long v40;
            long v42;
            long v48;
            long v57;
            long v65;
            long v67;
            long v73;
            Object[] v78 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 0) {
            // goto LABEL_40;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_40:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_42;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (self.Q != 0) {
            self.Q.clear();
            if (((int)(NativeSupport.raw(62553, stack))) == 0) {
                v40 = Object.lookup();
                return;
                v42 = new Class[3];
                v42[0] = MethodHandles.Lookup.class;
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v48 = MethodType.methodType();
                return;
                v40.findStatic();
                v57 = new Class[2];
                v57[0] = Integer.TYPE;
                v57[1] = Long.TYPE;
                v65 = MethodType.methodType();
                v67 = new Object[3];
                v67[0] = v40;
                v67[1] = "v";
                v67[2] = v65;
                v73 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[2];
            v22 = Integer.valueOf();
            v18[0] = v22;
            v26 = Long.valueOf();
            v18[1] = v26;
            v30 = InternalUtil.invokeSpread();
            v32 = v30.intValue();
            self.R = v32;
        } else {
            // label LABEL_42:
        }
    }

    // native EA: 0x46ef40926430  ((CICLa/cZ;)Z)
    // lift confidence: low
    private boolean lambda$advance$0(char arg0, int arg1, char arg2, cZ arg3) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v26;
            long v29;
            long v35;
            long v37;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v62;
            long v64;
            long v65;
            long v71;
            long v72;
            long v76;
            long v78;
            long v79;
            long v81;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v98;
            long v102;
            long v106;
            long v110;
            long v113;
            long v120;
            long v122;
            long v127;
            long v128;
            long v133;
            long v135;
            long v139;
            long v140;
            long v143;
            long v149;
            long v150;
            long v154;
            long v156;
            long v158;
            long v165;
            long v170;
            long v173;
            long v181;
            long v183;
            long v189;
            long v191;
            long v192;
            long v194;
            long v201;
            long v203;
            long v209;
            long v211;
            long v217;
            long v221;
            long v223;
            long v229;
            long v232;
            long v234;
            long v236;
            long v242;
            long v251;
            long v257;
            long v259;
            long v261;
            long v267;
            long v269;
            long v271;
            long v276;
            long v282;
            long v285;
            long v294;
            long v295;
            long v296;

        if (((int)(NativeSupport.raw(62554, v294))) == 0) {
            v26 = Object.lookup();
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v35 = env;
            NativeSupport.raw(a1, v29, 2, MethodType.class);
            v37 = MethodType.methodType();
            v296 = v26.findStatic();
            return false;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "I";
            v51[2] = v49;
            v294 = InternalUtil.invokeMethodHandle();
            v294 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v294);
            v294 = sub_46EF4360ED20(a1, 62554, v57);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        // goto LABEL_16;
        v24 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_16:
        v24 = env;
        NativeSupport.raw(a1, self, self.R);
        if (v22 != 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(62555, v294))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            if (lookup == 0) {
                // goto LABEL_168;
            }
            v191 = Object.lookup();
            // goto LABEL_168;
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_234;
            }
            v194 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
            v83 = env;
            if (String.class == 0) {
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, v194, 1, String.class);
            v83 = env;
            if (MethodType.class == 0) {
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, v194, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_168;
            }
            v201 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            // goto LABEL_168;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            v203 = env;
            if (self.findStatic == 0) {
                // goto LABEL_241;
            }
            NativeSupport.raw(a1, aBxes);
            v191.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (Integer.class == 0) {
                // goto LABEL_168;
            }
            v209 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_242;
            }
            v295 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_234;
            }
            v211 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, v211, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_168;
            }
            v209 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_242;
            }
            v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v211[1] = v217;
            v211[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_168;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_234;
            }
            v223 = NativeSupport.raw(a1, 3, Object.class, 0, v211, v201);
            v223[0] = v191;
            v223[1] = "\u00da";
            v223[2] = v221;
            if (InternalUtil.class == 0) {
                // goto LABEL_168;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_168;
            }
            v294 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_168;
            }
            v294 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v229 = NewGlobalRef(v294);
            v294 = sub_46EF4360ED20(a1, 62555, v229);
        }
        v83 = env;
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        v84 = NativeSupport.raw(a1, 3, Object.class, 0);
        v84[0] = arg3;
        if (Long.class == 0) {
            // goto LABEL_168;
        }
        if (Long.class == 0) {
            // goto LABEL_168;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_168;
        }
        v90 = Long.valueOf();
        v84[1] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_168;
        }
        v91 = Long.valueOf();
        v84[2] = v91;
        if (NativeSupport.hasException()) {
            // goto LABEL_168;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_168;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_168;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_168;
        }
        v95 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_168;
        }
        if (Integer.class == 0) {
            // goto LABEL_168;
        }
        if (self.intValue == 0) {
            // goto LABEL_168;
        }
        v95.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_168;
        }
        if (((int)(NativeSupport.raw(62557, v294))) != 0) {
            // goto LABEL_84;
        }
        if (Object.class == 0) {
            // goto LABEL_168;
        }
        if (lookup == 0) {
            // goto LABEL_168;
        }
        v234 = Object.lookup();
        // goto LABEL_168;
        v83 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v236 = NativeSupport.raw(a1, 3, Class.class, 0);
        v83 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_234;
        }
        NativeSupport.raw(a1, v236, 0, MethodHandles.Lookup.class);
        v83 = env;
        if (String.class == 0) {
            // goto LABEL_234;
        }
        NativeSupport.raw(a1, v236, 1, String.class);
        v83 = env;
        if (MethodType.class == 0) {
            // goto LABEL_234;
        }
        NativeSupport.raw(a1, v236, 2, MethodType.class);
        // label LABEL_168:
        v192 = NativeSupport.exceptionOccurred();
        // label LABEL_235:
        v269 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        if ((NativeSupport.raw(a1, v192, Pl.class)) == 0) {
            v271 = env;
            // goto LABEL_238;
        }
        // goto LABEL_53;
        v203 = env;
        NativeSupport.raw(a1, "a");
        v234.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_168;
        }
        if (Integer.class == 0) {
            // goto LABEL_168;
        }
        v209 = env;
        v296 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v83 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v251 = NativeSupport.raw(a1, 2, Class.class, 0);
        v251[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_168;
        }
        v209 = env;
        v257 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v251[1] = v257;
        v259 = MethodType.class.method();
        v83 = env;
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        v261 = NativeSupport.raw(a1, 3, Object.class, 0, v251, v242);
        v261[0] = v234;
        v261[1] = "v";
        v261[2] = v259;
        v294 = InternalUtil.invokeMethodHandle();
        v294 = InternalUtil.spreadOf();
        v267 = NewGlobalRef(v294);
        v294 = sub_46EF4360ED20(a1, 62557, v267);
        // label LABEL_84:
        v83 = env;
        v98 = NativeSupport.raw(a1, 2, Object.class, 0);
        v102 = Integer.valueOf();
        v98[0] = v102;
        v106 = Long.valueOf();
        v98[1] = v106;
        v110 = InternalUtil.invokeSpread();
        v110.intValue();
        return false;
        // goto LABEL_168;
        // label LABEL_234:
        v192 = NativeSupport.raw(a1);
        // goto LABEL_235;
        // goto LABEL_168;
        // label LABEL_242:
        v192 = NativeSupport.raw(a1);
        // goto LABEL_235;
        // label LABEL_241:
        v192 = NativeSupport.raw(a1);
        // goto LABEL_235;
        // goto LABEL_49;
        // label LABEL_50:
        v59 = NativeSupport.raw(a1);
        // goto LABEL_51;
        // label LABEL_49:
        v59 = NativeSupport.exceptionOccurred();
        // label LABEL_51:
        v62 = env;
        if (Pl.class == 0) {
            // goto LABEL_135;
        }
        if ((NativeSupport.raw(a1, v59, Pl.class)) == 0) {
            // goto LABEL_136;
        }
        // label LABEL_53:
        if (((int)(NativeSupport.raw(62559, v294))) != 0) {
            // goto LABEL_54;
        }
        if (Object.class == 0) {
            // goto LABEL_68;
        }
        if (lookup == 0) {
            // goto LABEL_68;
        }
        v81 = Object.lookup();
        // goto LABEL_68;
        v64 = env;
        if (Class.class == 0) {
            // goto LABEL_120;
        }
        v113 = NativeSupport.raw(a1, 3, Class.class, 0);
        v64 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
        v64 = env;
        if (String.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v113, 1, String.class);
        v64 = env;
        if (MethodType.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v113, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_68;
        }
        v120 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        // goto LABEL_68;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_68;
        }
        v122 = env;
        if (self.findStatic == 0) {
            v79 = NativeSupport.raw(a1);
            // goto LABEL_121;
        }
        v285 = NativeSupport.raw(a1, aBxes);
        v81.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_68:
            v79 = NativeSupport.exceptionOccurred();
            // goto LABEL_121;
        }
        if (Pl.class == 0) {
            v154 = NativeSupport.exceptionOccurred();
            // goto LABEL_134;
        }
        v127 = env;
        v128 = NativeSupport.raw(a1, 3, Class.class, 0, v285, v120, MethodHandles.Lookup.class);
        v127 = env;
        NativeSupport.raw(a1, v128, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        v133 = env;
        if (Long.TYPE == 0) {
            v140 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v128[1] = v135;
        v128[2] = Long.TYPE;
        // label LABEL_119:
        // label LABEL_251:
        v271 = env;
        // label LABEL_238:
        if ((NativeSupport.raw(a1, v140, Pl.class)) == 0) {
            // goto LABEL_136;
        }
        // goto LABEL_123;
        v127 = env;
        v276 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
        v276[0] = v81;
        v276[1] = "I";
        v276[2] = v139;
        v294 = InternalUtil.invokeMethodHandle();
        v294 = InternalUtil.spreadOf();
        v282 = NewGlobalRef(v294);
        v294 = sub_46EF4360ED20(a1, 62559, v282);
        // label LABEL_54:
        v64 = env;
        v65 = NativeSupport.raw(a1, 3, Object.class, 0);
        v65[0] = v140;
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_68;
        }
        v71 = Long.valueOf();
        v65[1] = v71;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v72 = Long.valueOf();
        v65[2] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_68;
        }
        v76 = InternalUtil.invokeSpread();
        v78 = env;
        if (NativeSupport.hasException()) {
            v79 = NativeSupport.raw(a1);
            // goto LABEL_121;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_68;
        }
        if (v76 != 0) {
            Throw(v76);
            // goto LABEL_68;
        }
        v232 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_68;
        v79 = NativeSupport.raw(a1);
        // label LABEL_121:
        v62 = env;
        if ((NativeSupport.raw(a1, v79, Pl.class)) != 0) {
            // label LABEL_123:
            if (((int)(NativeSupport.raw(62562, v294))) == 0) {
                v156 = Object.lookup();
                return false;
                v158 = new Class[3];
                v158[0] = MethodHandles.Lookup.class;
                v158[1] = String.class;
                v158[2] = MethodType.class;
                v165 = MethodType.methodType();
                return false;
                v156.findStatic();
                return false;
                v170 = new Class[3];
                v173 = env;
                NativeSupport.raw(a1, v170, 0, Object.class);
                v170[1] = Long.TYPE;
                v170[2] = Long.TYPE;
                v181 = MethodType.methodType();
                v183 = new Object[3];
                v183[0] = v156;
                v183[1] = "I";
                v183[2] = v181;
                v294 = InternalUtil.invokeMethodHandle();
                v294 = InternalUtil.spreadOf();
                v189 = NewGlobalRef(v294);
                v294 = sub_46EF4360ED20(a1, 62562, v189);
            }
            v143 = new Object[3];
            v143[0] = v79;
            v149 = Long.valueOf();
            v143[1] = v149;
            v150 = Long.valueOf();
            v143[2] = v150;
            v154 = InternalUtil.invokeSpread();
            if (v154 == 0) {
                return false;
            }
            // label LABEL_134:
            Throw(v154);
            return false;
        }
        // label LABEL_136:
        Throw(v79);
        // label LABEL_135:
        NativeSupport.raw(a1);
        // goto LABEL_136;
        // label LABEL_120:
        v79 = NativeSupport.raw(a1);
        // goto LABEL_121;
        // goto LABEL_119;
        v140 = NativeSupport.raw(a1);
        // goto LABEL_251;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40929510  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40929520  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3DD9;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Tn.d == 0) {
            // goto LABEL_206;
        }
        v158 = Tn.d.get(v9);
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
        if (Tn.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Tn.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Tn.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Tn.b, v40, 2);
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
        if (Tn.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Tn.e.get(v158);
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
            if (((int)(NativeSupport.raw(62563, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 62563, v119);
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
            if (((int)(NativeSupport.raw(62564, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 62564, v125);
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
                        if (((int)(NativeSupport.raw(62567, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6E0054002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 62567, v155);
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
            if (Tn.class == 0) {
                // goto LABEL_185;
            }
            if (Tn.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Tn.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Tn.class, Tn.e);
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
        if (Tn.d == 0) {
            // goto LABEL_206;
        }
        v158 = Tn.d.putIfAbsent(v9);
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

    // native EA: 0x46ef4092b960  ((IJIIJ)I)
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

    // native EA: 0x46ef4092ba60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Tn.a(v73);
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

    // native EA: 0x46ef4092c660  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Tn.class == 0) {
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
        if (((int)(NativeSupport.raw(62565, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 62565, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(62566, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 62566, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(62568, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 62568, v86);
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

    // native EA: 0x46ef4092d8d0  ((JJ)I)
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
        if (Tn.class == 0) {
            // goto LABEL_138;
        }
        if (Tn.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Tn.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Tn.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Tn.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Tn.class == 0) {
            // goto LABEL_138;
        }
        if (Tn.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Tn.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Tn.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Tn.f[0] != 0) && ((Tn.f[0] instanceof String) != 0)) {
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
                    v62 = ((-59) + ((v5 >> 35) & 0x7F)) + ((((-59) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Tn.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Tn.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Tn.f[0].toCharArray();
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
                        if (Tn.class == 0) {
                            break;
                        }
                        if (Tn.g == 0) {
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
                        if (Tn.g == 0) {
                            // goto LABEL_135;
                        }
                        Tn.g[(int)v6] = v50;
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

    // native EA: 0x46ef4092e790  (()V)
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
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            Object[] v160 = new Object[4];
            Object[] v163 = new Object[4];
            Object[] v165 = new Object[4];
            Object[] v167 = new Object[5];
            Object[] v170 = new Object[5];
            Object[] v173 = new Object[5];
            Object[] v176 = new Object[5];
            Object[] v179 = new Object[5];
            Object[] v182 = new Object[7];
            Object[] v185 = new Object[7];
            Object[] v188 = new Object[8];
            Object[] v191 = new Object[8];
            Object[] v194 = new Object[4];
            Object[] v195 = new Object[6];
            Object[] v196 = new Object[11];

        if (((int)(NativeSupport.raw(62569, v130))) != 0) {
            if (Tn.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x79007A00350015);
            v130 = v35.intern();
            v37 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 62569, v37);
            if (Tn.f == 0) {
                // goto LABEL_70;
            }
        }
        Tn.f[0] = v130;
        Tn.f[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(62570, v129))) != 0) {
            if (Tn.g == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v129 = v39.intern();
            v41 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 62570, v41);
            if (Tn.g == 0) {
                // goto LABEL_70;
            }
        }
        Tn.g[1] = v129;
        if (((int)(NativeSupport.raw(62571, v128))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x11004D006D0002);
            v128 = v42.intern();
            v44 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 62571, v44);
        }
        Tn.f[2] = v128;
        if (((int)(NativeSupport.raw(62572, v127))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x3600470042005F);
            v127 = v45.intern();
            v47 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 62572, v47);
        }
        Tn.f[3] = v127;
        if (((int)(NativeSupport.raw(62573, v126))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0xE00220066002D);
            v126 = v48.intern();
            v50 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 62573, v50);
        }
        Tn.f[4] = v126;
        if (((int)(NativeSupport.raw(62574, v125))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v125 = v51.intern();
            v53 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(env, 62574, v53);
        }
        Tn.f[5] = v125;
        if (((int)(NativeSupport.raw(62575, v124))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0xF007300120047);
            v124 = v54.intern();
            v56 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(env, 62575, v56);
        }
        Tn.f[6] = v124;
        if (((int)(NativeSupport.raw(62576, v123))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x3F006A00170034);
            v123 = v57.intern();
            v59 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(env, 62576, v59);
        }
        Tn.f[7] = v123;
        Tn.f[8] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(62577, v122))) != 0) {
            if (Tn.g != 0) {
                // goto LABEL_45;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v122 = v60.intern();
            v62 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(env, 62577, v62);
            if (Tn.g != 0) {
                // label LABEL_45:
                Tn.g[8] = v122;
                if (((int)(NativeSupport.raw(62578, v121))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x6D00510072004D);
                    v121 = v63.intern();
                    v65 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 62578, v65);
                }
                Tn.f[9] = v121;
                if (((int)(NativeSupport.raw(62579, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v120 = v66.intern();
                    v68 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 62579, v68);
                }
                Tn.f[10] = v120;
                if (((int)(NativeSupport.raw(62580, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v119 = v69.intern();
                    v71 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 62580, v71);
                }
                Tn.f[11] = v119;
                if (((int)(NativeSupport.raw(62581, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v118 = v72.intern();
                    v74 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 62581, v74);
                }
                Tn.f[12] = v118;
                if (((int)(NativeSupport.raw(62582, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v117 = v75.intern();
                    v77 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 62582, v77);
                }
                Tn.f[13] = v117;
                if (((int)(NativeSupport.raw(62583, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v116 = v78.intern();
                    v80 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 62583, v80);
                }
                Tn.f[14] = v116;
                if (((int)(NativeSupport.raw(62584, v115))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v115 = v81.intern();
                    v83 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 62584, v83);
                }
                Tn.f[15] = v115;
                if (((int)(NativeSupport.raw(62585, v114))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v114 = v85.intern();
                    v87 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 62585, v87);
                }
                Tn.f[16] = v114;
                if (((int)(NativeSupport.raw(62586, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v113 = v89.intern();
                    v91 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 62586, v91);
                }
                Tn.f[17] = v113;
                if (((int)(NativeSupport.raw(62588, v112))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v112 = v93.intern();
                    v95 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 62588, v95);
                }
                Tn.f[18] = v112;
                if (((int)(NativeSupport.raw(62590, v111))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v111 = v97.intern();
                    v99 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 62590, v99);
                }
                Tn.f[19] = v111;
                if (((int)(NativeSupport.raw(62591, v110))) != 0) {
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
                    v110 = v101.intern();
                    v103 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 62591, v103);
                }
                Tn.f[20] = v110;
                if (((int)(NativeSupport.raw(62592, v109))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v109 = v105.intern();
                    v107 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 62592, v107);
                }
                Tn.f[21] = v109;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef40930cc0  ((JJ)Ljava/lang/Class;)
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

        v53 = Tn.a(arg0);
        v54 = v53;
        if (Tn.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Tn.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Tn.f[0] == 0) || (v15 = Tn.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Tn.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Tn.class == 0) {
            // goto LABEL_41;
        }
        if (Tn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Tn.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Tn.class, Tn.g);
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
        if (Tn.class == 0) {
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
        if (Tn.class == 0) {
            // goto LABEL_41;
        }
        if (Tn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Tn.class, Tn.f);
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

    // native EA: 0x46ef409314a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40931920  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Tn.class == 0) {
            // goto LABEL_4;
        }
        if (Tn.a == 0) {
            // goto LABEL_4;
        }
        v30 = Tn.a(arg0);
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
                if (Tn.class == 0) {
                    // goto LABEL_4;
                }
                if (Tn.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Tn.b(v30);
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

    // native EA: 0x46ef40931d00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Tn.class == 0) {
            // goto LABEL_4;
        }
        if (Tn.a == 0) {
            // goto LABEL_4;
        }
        v150 = Tn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tn.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Tn.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Tn.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Tn.f[0] != 0) {
            v16 = Tn.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Tn.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Tn.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Tn.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Tn.g[0] != 0) {
                        v150 = Tn.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Tn.g[0] != 0) {
                            v150 = Tn.g[0].substring(v151);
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
                            if (Tn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Tn.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Tn.b(v150);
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
                            if (Tn.g[0] != 0) {
                                v150 = Tn.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Tn.g[0] != 0) {
                                    v150 = Tn.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Tn.g[0] != 0) {
                                        v150 = Tn.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Tn.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Tn.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Tn.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Tn.f == 0) {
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
                                                if (Tn.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Tn.f[(int)v151] = v124;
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
                                                        if (Tn.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Tn.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Tn.b(v150);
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
                                            if (Tn.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Tn.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(62587, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 62587, v94);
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
                                                if (((int)(NativeSupport.raw(62589, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 62589, v148);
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
                                            if (Tn.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Tn.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Tn.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Tn.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Tn.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Tn.b(&0x290A50287E71B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Tn.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Tn.class == 0) {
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
        v108 = Tn.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Tn.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Tn.f[0].getKey();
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

    // native EA: 0x46ef40933ce0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef40934460  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Tn.class == 0) {
            // goto LABEL_4;
        }
        if (Tn.a == 0) {
            // goto LABEL_4;
        }
        v37 = Tn.a(arg0);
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
                if (Tn.class == 0) {
                    // goto LABEL_4;
                }
                if (Tn.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Tn.b(v37);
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

    // native EA: 0x46ef409348c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Tn.class == 0) {
            // goto LABEL_4;
        }
        if (Tn.a == 0) {
            // goto LABEL_4;
        }
        v315 = Tn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tn.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Tn.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Tn.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Tn.f[0] == 0) || (v16 = Tn.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Tn.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Tn.f[0] != 0) {
                v315 = Tn.f[0].getKey();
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
        if (Tn.class == 0) {
            // goto LABEL_4;
        }
        if (Tn.b == 0) {
            // goto LABEL_4;
        }
        v315 = Tn.b(v315);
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
                if (Tn.class == 0) {
                    // goto LABEL_4;
                }
                if (Tn.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Tn.b(v315);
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
        if (Tn.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Tn.a == 0) {
                // goto LABEL_4;
            }
            v315 = Tn.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(62593, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 62593, v105);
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
                v315 = Tn.b(&0x290A50287E71B);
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
                            if (Tn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Tn.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Tn.b(v315);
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
                        if (Tn.f == 0) {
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
                        if (Tn.f == 0) {
                            // goto LABEL_289;
                        }
                        Tn.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(62594, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 62594, v172);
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
                        if (((int)(NativeSupport.raw(62595, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 62595, v197);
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
                        if (Tn.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Tn.f[0].getName();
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
                        if (Tn.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Tn.f[0].getName();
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
                                if (((int)(NativeSupport.raw(62596, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 62596, v223);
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
                        if (Tn.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Tn.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Tn.b(&0x290A50287E71B);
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
            if (Tn.class == 0) {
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

    // native EA: 0x46ef40937de0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 205)) > 0x2F) || (, !(_bittest64(&0x800020000001, (int)(v139 + 51))))) {
            if (((int)v139) != 83) {
                if (Tn.class == 0) {
                    // goto LABEL_19;
                }
                if (Tn.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Tn.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Tn.class, Tn.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Tn.f == 0) {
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
                v139 = NativeSupport.raw(a1, Tn.class, Tn.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Tn.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Tn.class, Tn.a, arg4);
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
                                    if (v139 == 73) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 218) {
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
        if (Tn.class == 0) {
            // goto LABEL_19;
        }
        if (Tn.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Tn.class, Tn.c, arg4);
        v20 = env;
        if (Tn.f == 0) {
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
        v139 = NativeSupport.raw(a1, Tn.class, Tn.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Tn.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Tn.class, Tn.a, arg4);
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
                            case 83:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 252:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 234:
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
        if (((int)(NativeSupport.raw(62597, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 62597, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(62598, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 62598, v111);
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
        if (((int)(NativeSupport.raw(62599, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 62599, v114);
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

    // native EA: 0x46ef40939bf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Tn.a(arg0);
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

    // native EA: 0x46ef4093a270  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Tn.class == 0) {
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
        if (Tn.class == 0) {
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
        if (((int)(NativeSupport.raw(62600, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 62600, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(62601, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 62601, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(62602, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 62602, v79);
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
            super.<init>(v86, Tn.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4093b420  (()V)
    // lift confidence: low
    private static void _f6e1ea5583156aa63e6896a9732840fc() {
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
            int v105;
            int v112;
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
            long v165;
            int v170;
            long v171;
            long v173;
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
            int v201;
            long v210;
            long v216;
            long v218;
            long v225;
            long v234;
            long v241;
            long v243;
            long v249;
            long v251;
            long v255;
            long v259;
            long v263;
            long v269;
            long v271;
            long v278;
            long v287;
            long v294;
            long v296;
            long v302;
            long v304;
            long v308;
            long v312;
            long v316;
            long v322;
            long v324;
            long v331;
            long v340;
            long v347;
            long v349;
            long v355;
            long v357;
            long v361;
            long v365;
            long v369;
            long v379;
            long v380;
            long v381;
            long v382;
            long v385;
            long v398;
            long v399;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            int v436;
            Object[] v437 = new Object[2];
            Object[] v439 = new Object[2];
            Object[] v441 = new Object[4];
            Object[] v443 = new Object[4];
            Object[] v444 = new Object[21];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v379 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v379 == 0) {
            // goto LABEL_366;
        }
        v379 = v379.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Uk == 0) {
            // goto LABEL_4;
        }
        v379 = odd.Uk(v379);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tn.class == 0) {
            // goto LABEL_4;
        }
        if (Tn.a == 0) {
            // goto LABEL_4;
        }
        Tn.a = v379;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v379 = 22;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v379 = new Object[(int)v379];
        if (v379 == 0) {
            // goto LABEL_4;
        }
        if (Tn.f == 0) {
            // goto LABEL_4;
        }
        Tn.f = v379;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v379 = 22;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v379 = new String[(int)v379];
        if (v379 == 0) {
            // goto LABEL_4;
        }
        if (Tn.g == 0) {
            // goto LABEL_4;
        }
        Tn.g = v379;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tn.a == 0) {
            // goto LABEL_4;
        }
        Tn.a();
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
        v381.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_366;
        }
        super.<init>(v381);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tn.class == 0) {
            // goto LABEL_4;
        }
        if (Tn.e == 0) {
            // goto LABEL_4;
        }
        Tn.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tn.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Tn.a ^ 0x7461FAA9B5B5;
        if (((int)(NativeSupport.raw(62603, v406))) != 0) {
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
            v406 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v406);
            v30 = sub_46EF4360ED20(env, 62603, v49);
        }
        v379 = Cipher.getInstance(v30);
        v380 = (int)(((int)(v379 >>> 32)) >>> 32);
        v380 = 2;
        if (((int)(NativeSupport.raw(62605, v405))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v405 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v405);
            v35 = sub_46EF4360ED20(env, 62605, v52);
        }
        v381.m256i_i64[0] = v35;
        v381.m256i_i64[0] = SecretKeyFactory.getInstance(v381);
        v381.m256i_i32[2] = 8;
        v39 = new byte[8];
        v381.m256i_i64[1] = v39;
        if (v39 != 0) {
            v381.m256i_i64[2] = v39;
            v381.m256i_i32[6] = 0;
            v382 = (int)(SHIBYTE(Tn.a));
            if ((v381.m256i_i32[6] >= v39.length) || (v381.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_367;
            }
            NativeSupport.setByteArrayRegion(v39, v381.m256i_u32[6], 1, v382);
            while (1) {
                v381.m256i_i64[2] = v381.m256i_i64[1];
                v381.m256i_i32[6] = 1;
                v382 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v381.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v381.m256i_i64[1].length;
                if ((v381.m256i_i32[6] >= v57) || (v381.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v381.m256i_i64[1], v381.m256i_u32[6], 1, v382);
                if (0 >= 0xFF) {
                    v436 = *v381.m256i_i8;
                    *v381.m256i_i8 = v436;
                } else {
                    v54 = 0 + 1;
                }
                v381.m256i_i32[4] = ++v44;
                v381.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v381.m256i_i64[2] = new DESKeySpec();
                    if (v381.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v381.m256i_u64[2]) = *(v381.m256i_u64[1]);
                    v381.m256i_i64[1] = v381.m256i_i64[3];
                    v381.m256i_i64[2] = v381.m256i_i64[3];
                    v381.m256i_i64[3] = v381.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v381.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v381.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v381.m256i_i64[0] == 0) {
                        break;
                    }
                    v381.m256i_i64[0] = v381.m256i_i64[0].generateSecret(v381.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v381.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v381.m256i_i64[2] = v64;
                    v381.m256i_i32[6] = 8;
                    v381.m256i_i64[3] = new byte[8];
                    if (v381.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v381.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v381.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v379 == 0) {
                        break;
                    }
                    v379.init(v380);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v379 = 8;
                    v69 = new long[8];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v379 = 0;
                    if (((int)(NativeSupport.raw(62607, v404))) != 0) {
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
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v404 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v404);
                        v71 = sub_46EF4360ED20(env, 62607, v74);
                    }
                    v379 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v380 = 0;
                    v381.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v379 = v71.substring(v380);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(62609, v403))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v82 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v403 = v82.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v84 = NewGlobalRef(v403);
                        v81 = sub_46EF4360ED20(env, 62609, v84);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v379 != 0) {
                        v379 = v379.getBytes(v81);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v380 = 0;
                        v381.m256i_i64[0] = v379;
                        v381.m256i_i32[2] = 0;
                        if (v379 != 0) {
                            if ((v381.m256i_i32[2] < v379.length) && (v381.m256i_i32[2] >= 0)) {
                                v88 = GetPrimitiveArrayCritical(v379, 0);
                                v381.m256i_i32[0] = *(v88 + v381.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v379, v88, 2);
                                v381.m256i_i64[0] = ((long)v381.m256i_u32[0]) << 56;
                                v381.m256i_i64[1] = v379;
                                v381.m256i_i32[4] = 1;
                                if ((v381.m256i_i32[4] < v379.length) && (v381.m256i_i32[4] >= 0)) {
                                    v90 = GetPrimitiveArrayCritical(v379, 0);
                                    v381.m256i_i32[2] = *(v90 + v381.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v379, v90, 2);
                                    v381.m256i_i64[2] = 2;
                                    v381.m256i_i64[0] = ((long)v381.m256i_u8[8]) << 48;
                                    v381.m256i_i64[1] = v379;
                                    if ((v381.m256i_i32[4] < v379.length) && (v381.m256i_i32[4] >= 0)) {
                                        v92 = GetPrimitiveArrayCritical(v379, 0);
                                        v381.m256i_i32[2] = *(v92 + v381.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v379, v92, 2);
                                        v381.m256i_i64[2] = 3;
                                        v381.m256i_i64[0] = ((long)v381.m256i_u8[8]) << 40;
                                        v381.m256i_i64[1] = v379;
                                        if ((v381.m256i_i32[4] < v379.length) && (v381.m256i_i32[4] >= 0)) {
                                            v94 = GetPrimitiveArrayCritical(v379, 0);
                                            v381.m256i_i32[2] = *(v94 + v381.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v379, v94, 2);
                                            v381.m256i_i64[2] = 4;
                                            v381.m256i_i64[0] = ((long)v381.m256i_u8[8]) << 32;
                                            v381.m256i_i64[1] = v379;
                                            if ((v381.m256i_i32[4] < v379.length) && (v381.m256i_i32[4] >= 0)) {
                                                v96 = GetPrimitiveArrayCritical(v379, 0);
                                                v381.m256i_i32[2] = *(v96 + v381.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v379, v96, 2);
                                                v381.m256i_i64[2] = 5;
                                                v381.m256i_i64[0] = (int)(v381.m256i_i32[2] << 24);
                                                v381.m256i_i64[1] = v379;
                                                if ((v381.m256i_i32[4] < v379.length) && (v381.m256i_i32[4] >= 0)) {
                                                    v98 = GetPrimitiveArrayCritical(v379, 0);
                                                    v381.m256i_i32[2] = *(v98 + v381.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v379, v98, 2);
                                                    v381.m256i_i64[2] = 6;
                                                    v381.m256i_i64[0] = v381.m256i_u8[8] << 16;
                                                    v381.m256i_i64[1] = v379;
                                                    if ((v381.m256i_i32[4] < v379.length) && (v381.m256i_i32[4] >= 0)) {
                                                        v100 = GetPrimitiveArrayCritical(v379, 0);
                                                        v381.m256i_i32[2] = *(v100 + v381.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v379, v100, 2);
                                                        v381.m256i_i64[2] = 7;
                                                        v381.m256i_i64[0] = (int)(v381.m256i_i16[4] << 8);
                                                        v381.m256i_i64[1] = v379;
                                                        if ((v381.m256i_i32[4] < v379.length) && (v381.m256i_i32[4] >= 0)) {
                                                            v102 = GetPrimitiveArrayCritical(v379, 0);
                                                            v381.m256i_i32[2] = *(v102 + v381.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v379, v102, 2);
                                                            v381.m256i_i64[0] = v381.m256i_u8[8];
                                                            v381.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v381.m256i_u64[1]) = *v381.m256i_i8;
                                                            v381.m256i_i64[0] = v381.m256i_i64[2];
                                                            v381.m256i_i32[2] = 8;
                                                            v104 = new byte[8];
                                                            v381.m256i_i64[1] = v104;
                                                            if (v104 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v105 = 0 + 1;
                                                            while (1) {
                                                                v399 = v379;
                                                                v381.m256i_i64[2] = v104;
                                                                v381.m256i_i32[6] = 0;
                                                                v382 = (int)(SHIBYTE(v381.m256i_i64[1]));
                                                                v119 = jni_558(env);
                                                                if (v381.m256i_i32[6] >= v119) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v104, v381.m256i_u32[6], 1, v382);
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v381.m256i_i32[6] = 1;
                                                                v382 = (int)(SBYTE6(v381.m256i_i64[1]));
                                                                v121 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v381.m256i_i64[1], v381.m256i_u32[6], 1, v382);
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v381.m256i_i32[6] = 2;
                                                                v382 = (int)(SBYTE5(v381.m256i_i64[1]));
                                                                v123 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v123) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v381.m256i_i64[1], v381.m256i_u32[6], 1, v382);
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v381.m256i_i32[6] = 3;
                                                                v125 = (int)(v381.m256i_i64[1] >>> 32);
                                                                v125 = SBYTE4(v381.m256i_i64[1]);
                                                                v126 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v126) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v381.m256i_i64[1], v381.m256i_u32[6], 1, v125);
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v381.m256i_i32[6] = 4;
                                                                v128 = v381.m256i_i64[1] >> 24;
                                                                v128 = SBYTE3(v381.m256i_i64[1]);
                                                                v129 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v129) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v381.m256i_i64[1], v381.m256i_u32[6], 1, v128);
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v381.m256i_i32[6] = 5;
                                                                v131 = v381.m256i_i64[1] >> 16;
                                                                v131 = SBYTE2(v381.m256i_i64[1]);
                                                                v132 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v132) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v381.m256i_i64[1], v381.m256i_u32[6], 1, v131);
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v381.m256i_i32[6] = 6;
                                                                v134 = v381.m256i_i64[1] >> 8;
                                                                v134 = SBYTE1(v381.m256i_i64[1]);
                                                                v135 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v135) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v381.m256i_i64[1], v381.m256i_u32[6], 1, v134);
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v381.m256i_i32[6] = 7;
                                                                v382 = (int)(((int)(v381.m256i_i64[1] >>> 32)) >>> 32);
                                                                v382 = (byte)v381.m256i_i64[1];
                                                                v137 = v381.m256i_i64[1].length;
                                                                if ((v381.m256i_i32[6] >= v137) || (v381.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v381.m256i_i64[1], v381.m256i_u32[6], 1, v382);
                                                                v381.m256i_i64[1] = v379;
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v381.m256i_i64[1] == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v381.m256i_i64[1] = v381.m256i_i64[1].doFinal(v381.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v381.m256i_i32[4] = 0;
                                                                if (v381.m256i_i64[1] == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v141 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[4] >= v141) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v142 = GetPrimitiveArrayCritical(v381.m256i_i64[1], 0);
                                                                v381.m256i_i32[2] = *(v142 + v381.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v381.m256i_i64[1], v142, 2);
                                                                v381.m256i_i64[1] = ((long)v381.m256i_u32[2]) << 56;
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v381.m256i_i32[6] = 1;
                                                                v143 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v143) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v381.m256i_i64[1], 0);
                                                                v381.m256i_i32[4] = *(v144 + v381.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v381.m256i_i64[1], v144, 2);
                                                                v381.m256i_i64[3] = 2;
                                                                v381.m256i_i64[1] = ((long)v381.m256i_u8[16]) << 48;
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v145 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v381.m256i_i64[1], 0);
                                                                v381.m256i_i32[4] = *(v146 + v381.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v381.m256i_i64[1], v146, 2);
                                                                v381.m256i_i64[3] = 3;
                                                                v381.m256i_i64[1] = ((long)v381.m256i_u8[16]) << 40;
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v147 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v381.m256i_i64[1], 0);
                                                                v381.m256i_i32[4] = *(v148 + v381.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v381.m256i_i64[1], v148, 2);
                                                                v381.m256i_i64[3] = 4;
                                                                v381.m256i_i64[1] = ((long)v381.m256i_u8[16]) << 32;
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v149 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v381.m256i_i64[1], 0);
                                                                v381.m256i_i32[4] = *(v150 + v381.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v381.m256i_i64[1], v150, 2);
                                                                v381.m256i_i64[3] = 5;
                                                                v381.m256i_i64[1] = (int)(v381.m256i_i32[4] << 24);
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v151 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v381.m256i_i64[1], 0);
                                                                v381.m256i_i32[4] = *(v152 + v381.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v381.m256i_i64[1], v152, 2);
                                                                v381.m256i_i64[3] = 6;
                                                                v381.m256i_i64[1] = v381.m256i_u8[16] << 16;
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v153 = v381.m256i_i64[1].length;
                                                                if (v381.m256i_i32[6] >= v153) {
                                                                    break;
                                                                }
                                                                if (v381.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v381.m256i_i64[1], 0);
                                                                v381.m256i_i32[4] = *(v154 + v381.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v381.m256i_i64[1], v154, 2);
                                                                v381.m256i_i64[3] = 7;
                                                                v381.m256i_i64[1] = (int)(v381.m256i_i16[8] << 8);
                                                                v381.m256i_i64[2] = v381.m256i_i64[1];
                                                                v155 = v381.m256i_i64[1].length;
                                                                if ((v381.m256i_i32[6] >= v155) || (v381.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v381.m256i_i64[1], 0);
                                                                v381.m256i_i32[4] = *(v156 + v381.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v381.m256i_i64[1], v156, 2);
                                                                v381.m256i_i64[3] = 255;
                                                                v381.m256i_i64[1] = v381.m256i_u8[16];
                                                                *(v381.m256i_u64[1]) = *v381.m256i_i8;
                                                                v381.m256i_i64[0] = v381.m256i_i64[2];
                                                                if (v54 >= 0xFF) {
                                                                } else {
                                                                    v157 = v54 + 1;
                                                                }
                                                                v398 = v157;
                                                                if (v381.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_366;
                                                                    }
                                                                    if ((((int)v380) >= v69.length) || (((int)v380) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v380, 1, v381.m256i_i64[0]);
                                                                    v379 = 8;
                                                                    v380 = v399;
                                                                    if (8 < ((int)v399)) {
                                                                        if (((int)v398) == 255) {
                                                                        } else {
                                                                            v54 = v398 + 1;
                                                                        }
                                                                        v380 = 8;
                                                                        v201 = 8 + 8;
                                                                        v381.m256i_i32[0] = 8 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(62610, v402))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v171 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v402 = v171.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v173 = NewGlobalRef(v402);
                                                                        v165 = sub_46EF4360ED20(env, 62610, v173);
                                                                    }
                                                                    v379 = sub_46EF4360F510(env, v165);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v379 == 0) {
                                                                        // goto LABEL_366;
                                                                    }
                                                                    if ((((int)v165) >= v379.length) || (((int)v165) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v165, 1, v381.m256i_i64[0]);
                                                                    v379 = 8;
                                                                    v380 = v399;
                                                                    if (8 >= ((int)v399)) {
                                                                        Tn.b = v69;
                                                                        v210 = new ConcurrentHashMap();
                                                                        if (v210 != 0) {
                                                                            if (v210 == 0) {
                                                                                // goto LABEL_366;
                                                                            }
                                                                            super.<init>();
                                                                            Tn.d = v210;
                                                                            v379 = 14187;
                                                                            v381.m256i_i64[0] = 0x66C592016F703090;
                                                                            v399 = Tn.a ^ 0x66C5E66095D98525;
                                                                            v380 = Tn.a ^ 0x66C5E66095D98525;
                                                                            if (((int)(NativeSupport.raw(62613, v385))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v225 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216.findStatic();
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
                                                                                v234 = new Class[2];
                                                                                v234[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v234[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v241 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v243 = new Object[3];
                                                                                v243[0] = v216;
                                                                                v243[1] = "v";
                                                                                v243[2] = v241;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v385 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v385 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v249 = NewGlobalRef(v385);
                                                                                v385 = sub_46EF4360ED20(env, 62613, v249);
                                                                            }
                                                                            v251 = new Object[2];
                                                                            v255 = Integer.valueOf();
                                                                            v251[0] = v255;
                                                                            v259 = Long.valueOf();
                                                                            v251[1] = v259;
                                                                            v263 = InternalUtil.invokeSpread();
                                                                            v379 = v263.intValue();
                                                                            Tn.v = (int)v379;
                                                                            v379 = 2197;
                                                                            v381.m256i_i64[0] = 0x241956E1502F0F68;
                                                                            v380 = Tn.a ^ 0x24192280AA86BADD;
                                                                            if (((int)(NativeSupport.raw(62614, v385))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v269 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v278 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v269.findStatic();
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
                                                                                v287 = new Class[2];
                                                                                v287[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v287[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v294 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v296 = new Object[3];
                                                                                v296[0] = v269;
                                                                                v296[1] = "v";
                                                                                v296[2] = v294;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v385 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v385 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v302 = NewGlobalRef(v385);
                                                                                v385 = sub_46EF4360ED20(env, 62614, v302);
                                                                            }
                                                                            v304 = new Object[2];
                                                                            v308 = Integer.valueOf();
                                                                            v304[0] = v308;
                                                                            v312 = Long.valueOf();
                                                                            v304[1] = v312;
                                                                            v316 = InternalUtil.invokeSpread();
                                                                            v379 = v316.intValue();
                                                                            Tn.c = (int)v379;
                                                                            v379 = 14187;
                                                                            v381.m256i_i64[0] = 0x66C592016F703090;
                                                                            if (((int)(NativeSupport.raw(62615, v385))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v322 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v331 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v322.findStatic();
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
                                                                                v340 = new Class[2];
                                                                                v340[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v340[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v347 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v349 = new Object[3];
                                                                                v349[0] = v322;
                                                                                v349[1] = "v";
                                                                                v349[2] = v347;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v385 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v385 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v355 = NewGlobalRef(v385);
                                                                                v385 = sub_46EF4360ED20(env, 62615, v355);
                                                                            }
                                                                            v357 = new Object[2];
                                                                            v361 = Integer.valueOf();
                                                                            v357[0] = v361;
                                                                            v365 = Long.valueOf();
                                                                            v357[1] = v365;
                                                                            v369 = InternalUtil.invokeSpread();
                                                                            v379 = v369.intValue();
                                                                            Tn.V = (int)v379;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v398) == 255) {
                                                                    } else {
                                                                        v170 = v398 + 1;
                                                                    }
                                                                }
                                                                v380 = 8;
                                                                v112 = 8 + 8;
                                                                v381.m256i_i32[0] = 8 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v379 = v71.substring(v380);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(62612, v401))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v178 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v401 = v178.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v180 = NewGlobalRef(v401);
                                                                    v177 = sub_46EF4360ED20(env, 62612, v180);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v379 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v379 = v379.getBytes(v177);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v380 = v105;
                                                                v381.m256i_i64[0] = v379;
                                                                v381.m256i_i32[2] = 0;
                                                                if (v379 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                if (v381.m256i_i32[2] >= v379.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v381.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v183 = GetPrimitiveArrayCritical(v379, 0);
                                                                v381.m256i_i32[0] = *(v183 + v381.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v379, v183, 2);
                                                                v381.m256i_i64[0] = ((long)v381.m256i_u32[0]) << 56;
                                                                v381.m256i_i64[1] = v379;
                                                                v381.m256i_i32[4] = 1;
                                                                if (v381.m256i_i32[4] >= v379.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v381.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v379, 0);
                                                                v381.m256i_i32[2] = *(v185 + v381.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v379, v185, 2);
                                                                v381.m256i_i64[2] = 2;
                                                                v381.m256i_i64[0] = ((long)v381.m256i_u8[8]) << 48;
                                                                v381.m256i_i64[1] = v379;
                                                                if (v381.m256i_i32[4] >= v379.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v381.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v379, 0);
                                                                v381.m256i_i32[2] = *(v187 + v381.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v379, v187, 2);
                                                                v381.m256i_i64[2] = 3;
                                                                v381.m256i_i64[0] = ((long)v381.m256i_u8[8]) << 40;
                                                                v381.m256i_i64[1] = v379;
                                                                if (v381.m256i_i32[4] >= v379.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v381.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v379, 0);
                                                                v381.m256i_i32[2] = *(v189 + v381.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v379, v189, 2);
                                                                v381.m256i_i64[2] = 4;
                                                                v381.m256i_i64[0] = ((long)v381.m256i_u8[8]) << 32;
                                                                v381.m256i_i64[1] = v379;
                                                                if (v381.m256i_i32[4] >= v379.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v381.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v379, 0);
                                                                v381.m256i_i32[2] = *(v191 + v381.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v379, v191, 2);
                                                                v381.m256i_i64[2] = 5;
                                                                v381.m256i_i64[0] = (int)(v381.m256i_i32[2] << 24);
                                                                v381.m256i_i64[1] = v379;
                                                                if (v381.m256i_i32[4] >= v379.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v381.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v379, 0);
                                                                v381.m256i_i32[2] = *(v193 + v381.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v379, v193, 2);
                                                                v381.m256i_i64[2] = 6;
                                                                v381.m256i_i64[0] = v381.m256i_u8[8] << 16;
                                                                v381.m256i_i64[1] = v379;
                                                                if (v381.m256i_i32[4] >= v379.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v381.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v379, 0);
                                                                v381.m256i_i32[2] = *(v195 + v381.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v379, v195, 2);
                                                                v381.m256i_i64[2] = 7;
                                                                v381.m256i_i64[0] = (int)(v381.m256i_i16[4] << 8);
                                                                v381.m256i_i64[1] = v379;
                                                                if ((v381.m256i_i32[4] >= v379.length) || (v381.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v379, 0);
                                                                v381.m256i_i32[2] = *(v197 + v381.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v379, v197, 2);
                                                                *v381.m256i_i8 = v381.m256i_u8[8] | ((int)v381.m256i_u64[0]);
                                                                *(v381.m256i_u64[1]) = *v381.m256i_i8;
                                                                v381.m256i_i64[0] = v381.m256i_i64[2];
                                                                v381.m256i_i32[2] = 8;
                                                                v381.m256i_i64[1] = new byte[8];
                                                                v105 = v105 + 1;
                                                                if (v381.m256i_i64[1] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_366:
            // label LABEL_367:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
