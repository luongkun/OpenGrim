package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ov
public class ov {

    private static iq[] K; // [La/iq;
    private static boolean[] G; // [Z
    private static boolean[] D; // [Z
    private static boolean[] C; // [Z
    private static boolean[] i; // [Z
    private static byte U; // B
    private static byte I; // B
    private static byte u; // B
    private static int z; // I
    private WV T; // La/WV;
    private byte[] F; // [B
    private lz[] X; // [La/lz;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public ov(WV arg0) {
        // non-native constructor; body in original jar
    }

    public C0K Y(CEs arg0, wX arg1, i9 arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public C0K O(CEs arg0, mz arg1, wX arg2, i9 arg3) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public boolean J(CEs arg0, mz arg1, wX arg2, i9 arg3) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3e5a9050  (([Ljava/lang/Object;)La/Cc;)
    // lift confidence: low
    private Cc x(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x3, CallStaticVoidMethodA x1, ExceptionCheck x171, ExceptionClear x8, ExceptionOccurred x14, GetArrayLength x6, GetObjectArrayElement x6, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x11, NewGlobalRef x15, NewObjectArray x72, NewStringUTF x33, SetObjectArrayElement
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    public static boolean C(CEs arg0, wX arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3e5b31b0  (([Ljava/lang/Object;)La/Pg;)
    // lift confidence: low
    private static Pg s(Object[] arg0) {
            byte v14;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v57;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v91;
            long v96;
            long v98;
            long v100;
            long v106;
            long v111;
            long v114;
            long v122;
            long v124;
            long v125;
            long v128;
            long v130;
            long v132;
            long v138;
            long v143;
            long v146;
            long v152;
            long v156;
            long v158;
            long v162;
            long v164;
            long v165;
            long v171;
            long v172;
            long v176;
            long v182;
            long v184;
            long v191;
            long v196;
            long v206;
            long v208;
            long v214;
            long v216;
            long v221;
            long v222;
            long v226;
            long v231;
            long v236;
            long v237;
            long v241;
            long v243;
            long v244;
            long v246;
            long v248;
            long v255;
            long v260;
            long v269;
            long v271;
            long v277;
            long v279;
            long v280;
            long v286;
            long v287;
            long v291;
            long v294;
            long v296;
            long v303;
            long v305;
            long v311;
            long v313;
            long v319;
            long v322;
            long v324;
            long v330;
            long v332;
            long v334;
            long v336;
            long v342;
            long v346;
            long v351;
            long v353;
            long v359;
            long v362;
            long v364;
            long v370;
            long v374;
            long v375;
            long v381;
            long v382;
            long v386;
            long v388;
            long v389;
            long v393;
            long v394;
            long v400;
            long v401;
            long v405;
            long v407;
            long v409;
            long v416;
            long v418;
            long v424;
            long v425;
            long v430;
            long v432;
            long v435;
            long v437;
            long v438;
            long v443;
            byte v444;
            long v446;
            long v453;
            long v455;
            long v461;
            long v462;
            long v467;
            long v469;
            long v472;
            long v474;
            long v475;
            long v480;
            long v481;
            long v483;
            long v485;
            long v492;
            long v497;
            long v502;
            long v504;
            long v507;
            long v509;
            long v515;
            long v517;
            long v523;
            long v524;
            long v528;
            long v530;
            long v531;
            long v534;
            long v537;
            long v539;
            long v543;
            long v545;
            long v552;
            long v557;
            long v566;
            long v568;
            long v569;
            long v574;
            long v577;
            long v583;
            long v584;
            long v588;
            long v590;
            long v592;
            long v599;
            long v604;
            long v613;
            long v615;
            long v616;
            long v621;
            long v622;
            long v634;
            long v636;
            long v638;
            long v644;
            long v645;
            long v646;
            long v647;
            long v650;
            long v653;
            long v654;

        v647 = 1;
        if (arg0 == 0) {
            // goto LABEL_57;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_60;
        }
        if ((arg0[1] instanceof CNH) == 0) {
            // goto LABEL_58;
        }
        v647 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof CEs) == 0) {
            // label LABEL_58:
            // label LABEL_59:
            // label LABEL_60:
            // goto LABEL_61;
        }
        v647 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v14 = arg0[2] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_59;
        }
        if (arg0[2] == 0) {
            // label LABEL_57:
            // goto LABEL_60;
        }
        v646 = arg0[2].longValue();
        v21 = ov.a ^ v646;
        if (((int)(NativeSupport.raw(24380, v644))) == 0) {
            v65 = Object.lookup();
            return null;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v650 = v65.findStatic();
            return null;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v91 = &aWd[1];
            v90[1] = v91;
            v90[2] = v88;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 24380, v96);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24381, v644))) == 0) {
            v98 = Object.lookup();
            return null;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v106 = MethodType.methodType();
            return null;
            v98.findStatic();
            return null;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, Object.class);
            v111[1] = Long.TYPE;
            v111[2] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v98;
            v125 = &aWd[1];
            v124[1] = v125;
            v124[2] = v122;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 24381, v128);
        }
        v35 = new Object[3];
        v35[0] = arg0[0];
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24382, v644))) == 0) {
            v130 = Object.lookup();
            return null;
            v132 = new Class[3];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v138 = MethodType.methodType();
            return null;
            v653 = v130.findStatic();
            return null;
            v143 = new Class[4];
            v143[0] = Object.class;
            v146 = env;
            NativeSupport.raw(a1, v143, 1, Object.class);
            v152 = GetStaticObjectField(Long.class);
            v143[2] = v152;
            v143[3] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v130;
            v158[1] = "\u00e0";
            v158[2] = v156;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 24382, v162);
        }
        v47 = new Object[4];
        v47[0] = v45;
        v47[1] = arg0[1];
        v52 = Long.valueOf();
        v47[2] = v52;
        v53 = Long.valueOf();
        v47[3] = v53;
        v57 = InternalUtil.invokeSpread();
        if ((v57 instanceof C01) == 0) {
            // goto LABEL_58;
        }
        if (v33 != 0) {
            // goto LABEL_52;
        }
        if (v57 != 0) {
            if (((int)(NativeSupport.raw(24385, v644))) != 0) {
                // goto LABEL_146;
            }
            // label LABEL_219:
            v244 = NativeSupport.exceptionOccurred();
            // goto LABEL_325;
            v164 = env;
            v336 = NativeSupport.raw(a1, 3, Class.class, 0);
            v164 = env;
            NativeSupport.raw(a1, v336, 0, MethodHandles.Lookup.class);
            v164 = env;
            NativeSupport.raw(a1, v336, 1, String.class);
            v164 = env;
            NativeSupport.raw(a1, v336, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_219;
            }
            v342 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (ov.class == 0) {
                // goto LABEL_219;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_219;
            }
            v346 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "a");
                v650 = v243.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_219;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_219;
                }
                v351 = env;
                v654 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v164 = env;
                if (Class.class == 0) {
                    // goto LABEL_324;
                }
                v353 = NativeSupport.raw(a1, 3, Class.class, 0);
                v164 = env;
                if (Object.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v353, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_219;
                }
                v351 = env;
                v359 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v353[1] = v359;
                v353[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_219;
                }
                v362 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_219;
                }
                v164 = env;
                v364 = NativeSupport.raw(a1, 3, Object.class, 0, v353, v342);
                v364[0] = v243;
                v364[1] = "\u00e0";
                v364[2] = v362;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v370 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 24385, v370);
                // label LABEL_146:
                v164 = env;
                v165 = NativeSupport.raw(a1, 3, Object.class, 0, v47);
                v165[0] = v57;
                v171 = Long.valueOf();
                v165[1] = v171;
                v172 = Long.valueOf();
                v165[2] = v172;
                v176 = InternalUtil.invokeSpread();
                v645 = (int)(v176.booleanValue());
                if (((int)v645) != 0) {
                    // goto LABEL_160;
                }
                if (((int)(NativeSupport.raw(24387, v644))) != 0) {
                    // label LABEL_453:
                    v374 = env;
                    v517 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v517[0] = v57;
                    v523 = Long.valueOf();
                    v517[1] = v523;
                    v524 = Long.valueOf();
                    v517[2] = v524;
                    v528 = InternalUtil.invokeSpread();
                    return null;
                    // goto LABEL_346;
                    // label LABEL_465:
                    v389 = NativeSupport.raw(a1);
                    // goto LABEL_466;
                }
                if (Object.class == 0) {
                    // goto LABEL_346;
                }
                if (lookup == 0) {
                    // goto LABEL_346;
                }
                v483 = Object.lookup();
                // goto LABEL_346;
                v374 = env;
                if (Class.class == 0) {
                    // goto LABEL_465;
                }
                v485 = NativeSupport.raw(a1, 3, Class.class, 0);
                v374 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_465;
                }
                NativeSupport.raw(a1, v485, 0, MethodHandles.Lookup.class);
                v374 = env;
                if (String.class == 0) {
                    // goto LABEL_465;
                }
                NativeSupport.raw(a1, v485, 1, String.class);
                v374 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_465;
                }
                NativeSupport.raw(a1, v485, 2, MethodType.class);
                // label LABEL_346:
                v389 = NativeSupport.exceptionOccurred();
                // label LABEL_466:
                v530 = env;
                if (Pl.class == 0) {
                    // goto LABEL_488;
                }
                if ((NativeSupport.raw(a1, v389, Pl.class)) == 0) {
                    // goto LABEL_489;
                }
                // goto LABEL_468;
                v455 = env;
                v638 = NativeSupport.raw(a1, "a");
                v483.findStatic();
                // goto LABEL_346;
                v374 = env;
                if (Class.class == 0) {
                    // goto LABEL_465;
                }
                v497 = NativeSupport.raw(a1, 3, Class.class, 0, v638, v492, MethodType.class);
                v374 = env;
                if (Object.class == 0) {
                    // goto LABEL_465;
                }
                NativeSupport.raw(a1, v497, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_346;
                }
                v502 = env;
                v504 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v497[1] = v504;
                v497[2] = Long.TYPE;
                v507 = MethodType.class.method();
                v374 = env;
                if (Object.class == 0) {
                    // goto LABEL_465;
                }
                v509 = NativeSupport.raw(a1, 3, Object.class, 0, v497);
                v509[0] = v483;
                v509[1] = "\u00e0";
                v509[2] = v507;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v515 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 24387, v515);
                // goto LABEL_453;
                // goto LABEL_346;
                // label LABEL_476:
                v389 = NativeSupport.raw(a1);
                // goto LABEL_466;
                // label LABEL_469:
                v389 = NativeSupport.raw(a1);
                // goto LABEL_466;
                // goto LABEL_219;
                // goto LABEL_324;
                // goto LABEL_219;
                // goto LABEL_324;
                v244 = NativeSupport.raw(a1);
            } else {
                v244 = NativeSupport.raw(a1);
            }
            // label LABEL_325:
            v332 = env;
            if (Pl.class == 0) {
                // goto LABEL_364;
            }
            if ((NativeSupport.raw(a1, v244, Pl.class)) == 0) {
                if ((v244 instanceof Pl) == 0) {
                    // goto LABEL_489;
                }
                // label LABEL_468:
                // goto LABEL_528;
            }
            if (((int)(NativeSupport.raw(24386, v644))) != 0) {
                // goto LABEL_328;
            }
            if (Object.class == 0) {
                // goto LABEL_346;
            }
            if (lookup == 0) {
                // goto LABEL_346;
            }
            v388 = Object.lookup();
            // goto LABEL_346;
            v374 = env;
            if (Class.class == 0) {
                // goto LABEL_465;
            }
            v446 = NativeSupport.raw(a1, 3, Class.class, 0);
            v374 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_465;
            }
            NativeSupport.raw(a1, v446, 0, MethodHandles.Lookup.class);
            v374 = env;
            if (String.class == 0) {
                // goto LABEL_465;
            }
            NativeSupport.raw(a1, v446, 1, String.class);
            v374 = env;
            if (MethodType.class == 0) {
                // goto LABEL_465;
            }
            NativeSupport.raw(a1, v446, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_346;
            }
            v453 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_346;
            }
            // goto LABEL_346;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_346;
            }
            v455 = env;
            if (self.findStatic == 0) {
                // goto LABEL_469;
            }
            v636 = NativeSupport.raw(a1, "a");
            v388.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_346;
            }
            if (Pl.class == 0) {
                // label LABEL_423:
                v330 = NativeSupport.exceptionOccurred();
                // goto LABEL_365;
            }
            v461 = env;
            v462 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v453, MethodHandles.Lookup.class);
            v461 = env;
            NativeSupport.raw(a1, v462, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_419;
            }
            v467 = env;
            if (Long.TYPE == 0) {
                v480 = NativeSupport.raw(a1);
                // goto LABEL_526;
            }
            v469 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v462[1] = v469;
            v462[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_419;
            }
            v472 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            v461 = env;
            v474 = NativeSupport.raw(a1, 3, Object.class, 0, v462);
            v474[0] = v388;
            v475 = &aWd[1];
            v474[1] = v475;
            v474[2] = v472;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v621 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 24386, v621);
            // label LABEL_328:
            v374 = env;
            if (Object.class == 0) {
                // goto LABEL_465;
            }
            v375 = NativeSupport.raw(a1, 3, Object.class, 0);
            v375[0] = v244;
            if (Long.class == 0) {
                // goto LABEL_346;
            }
            if (Long.class == 0) {
                // goto LABEL_346;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_346;
            }
            v381 = Long.valueOf();
            v375[1] = v381;
            if (NativeSupport.hasException()) {
                // goto LABEL_346;
            }
            v382 = Long.valueOf();
            v375[2] = v382;
            if (NativeSupport.hasException()) {
                // goto LABEL_346;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_346;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_346;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_346;
            }
            v386 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_346;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_346;
            }
            if (v386 != 0) {
                Throw();
                // goto LABEL_346;
            }
            v502 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_346;
            // goto LABEL_476;
            // label LABEL_419:
            v480 = NativeSupport.exceptionOccurred();
            // label LABEL_526:
            if ((v480 instanceof Pl) == 0) {
                // goto LABEL_568;
            }
            // label LABEL_528:
            if (((int)(NativeSupport.raw(24388, v644))) == 0) {
                v590 = Object.lookup();
                return null;
                v592 = new Class[3];
                v592[0] = MethodHandles.Lookup.class;
                v592[1] = String.class;
                v592[2] = MethodType.class;
                v599 = MethodType.methodType();
                return null;
                v590.findStatic();
                return null;
                v604 = new Class[3];
                v604[0] = Object.class;
                v604[1] = Long.TYPE;
                v604[2] = Long.TYPE;
                v613 = MethodType.methodType();
                v615 = new Object[3];
                v615[0] = v590;
                v616 = &aWd[1];
                v615[1] = v616;
                v615[2] = v613;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v622 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 24388, v622);
            }
            v537 = new Object[3];
            v537[0] = v480;
            // goto LABEL_531;
            v480 = NativeSupport.raw(a1);
            // goto LABEL_526;
            // label LABEL_324:
            v244 = NativeSupport.raw(a1);
            // goto LABEL_325;
        }
        // label LABEL_160:
        v645 = zP.j(arg0[0]);
        if (((int)(NativeSupport.raw(24389, v644))) == 0) {
            v182 = Object.lookup();
            return null;
            v184 = new Class[3];
            v184[0] = MethodHandles.Lookup.class;
            v184[1] = String.class;
            v184[2] = MethodType.class;
            v191 = MethodType.methodType();
            return null;
            v650 = v182.findStatic();
            return null;
            v196 = new Class[4];
            v196[0] = Object.class;
            v196[1] = Object.class;
            v196[2] = Long.TYPE;
            v196[3] = Long.TYPE;
            v206 = MethodType.methodType();
            v208 = new Object[3];
            v208[0] = v182;
            v208[1] = "\u00e0";
            v208[2] = v206;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v214 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 24389, v214);
        }
        v216 = new Object[4];
        v216[0] = v645;
        v216[1] = arg0[1];
        v221 = Long.valueOf();
        v216[2] = v221;
        v222 = Long.valueOf();
        v216[3] = v222;
        v226 = InternalUtil.invokeSpread();
        // label LABEL_52:
        if ((v226 instanceof C0y) == 0) {
            // goto LABEL_203;
        }
        if (v21 >= 2) {
            if (v33 == 0) {
                if (v226 == 0) {
                    return null;
                }
                // goto LABEL_249;
            }
        } else {
            if (v33 == 0) {
                // label LABEL_249:
                if (((int)(NativeSupport.raw(24392, v644))) != 0) {
                    // goto LABEL_250;
                }
                if (Object.class == 0) {
                    // goto LABEL_297;
                }
                if (lookup == 0) {
                    // goto LABEL_297;
                }
                v294 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                // goto LABEL_297;
                v279 = env;
                if (Class.class == 0) {
                    // goto LABEL_347;
                }
                v296 = NativeSupport.raw(a1, 3, Class.class, 0);
                v279 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v296, 0, MethodHandles.Lookup.class);
                v279 = env;
                if (String.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v296, 1, String.class);
                v279 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v296, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_297;
                }
                v303 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                // goto LABEL_297;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_297;
                }
                v305 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "a");
                    v294.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_297;
                    }
                    v311 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v279 = env;
                    if (Class.class == 0) {
                        // goto LABEL_347;
                    }
                    v313 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v279 = env;
                    if (Object.class == 0) {
                        // goto LABEL_347;
                    }
                    NativeSupport.raw(a1, v313, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_297;
                    }
                    v311 = env;
                    v319 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v313[1] = v319;
                    v313[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_297;
                    }
                    v322 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    v279 = env;
                    v324 = NativeSupport.raw(a1, 3, Object.class, 0, v313, v303);
                    v324[0] = v294;
                    v324[1] = "\u00e0";
                    v324[2] = v322;
                    v644 = InternalUtil.invokeMethodHandle();
                    v644 = InternalUtil.spreadOf();
                    v531 = NewGlobalRef(v644);
                    v644 = sub_46EF4360ED20(a1, 24392, v531);
                    // label LABEL_250:
                    v279 = env;
                    v280 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v280[0] = v226;
                    v286 = Long.valueOf();
                    v280[1] = v286;
                    v287 = Long.valueOf();
                    v280[2] = v287;
                    v291 = InternalUtil.invokeSpread();
                    v645 = (int)(v291.booleanValue());
                    if (((int)v645) != 0) {
                        return null;
                    }
                    // goto LABEL_206;
                    // goto LABEL_297;
                    // goto LABEL_347;
                    // label LABEL_293:
                    v330 = NativeSupport.exceptionOccurred();
                    v332 = env;
                    if ((NativeSupport.raw(a1, v330, Pl.class)) == 0) {
                        if ((v330 instanceof Pl) != 0) {
                            // label LABEL_483:
                            // label LABEL_484:
                            if (((int)(NativeSupport.raw(24397, v644))) == 0) {
                                v543 = Object.lookup();
                                return null;
                                v545 = new Class[3];
                                v545[0] = MethodHandles.Lookup.class;
                                v545[1] = String.class;
                                v545[2] = MethodType.class;
                                v552 = MethodType.methodType();
                                return null;
                                v543.findStatic();
                                return null;
                                v557 = new Class[3];
                                v557[0] = Object.class;
                                v557[1] = Long.TYPE;
                                v557[2] = Long.TYPE;
                                v566 = MethodType.methodType();
                                v568 = new Object[3];
                                v568[0] = v543;
                                v569 = &aWd[1];
                                v568[1] = v569;
                                v568[2] = v566;
                                v644 = InternalUtil.invokeMethodHandle();
                                v644 = InternalUtil.spreadOf();
                                v574 = NewGlobalRef(v644);
                                v644 = sub_46EF4360ED20(a1, 24397, v574);
                            }
                            v537 = new Object[3];
                            v537[0] = v330;
                            // label LABEL_531:
                            v583 = Long.valueOf();
                            v537[1] = v583;
                            v584 = Long.valueOf();
                            v537[2] = v584;
                            v588 = InternalUtil.invokeSpread();
                            if (v588 != 0) {
                                v539 = env;
                                // goto LABEL_490;
                            }
                            // label LABEL_203:
                            // label LABEL_61:
                            return null;
                            return null;
                        }
                        // label LABEL_489:
                        v539 = env;
                        // label LABEL_490:
                        NativeSupport.raw(a1, v330);
                        return null;
                    }
                    // goto LABEL_350;
                    // label LABEL_364:
                    NativeSupport.raw(a1);
                    // label LABEL_365:
                    // goto LABEL_489;
                    // label LABEL_297:
                    v334 = NativeSupport.exceptionOccurred();
                    // goto LABEL_348;
                    // label LABEL_347:
                    v334 = NativeSupport.raw(a1);
                    // goto LABEL_348;
                    v334 = NativeSupport.raw(a1);
                } else {
                    v334 = NativeSupport.raw(a1);
                }
                // label LABEL_348:
                v332 = env;
                if ((NativeSupport.raw(a1, v334, Pl.class)) == 0) {
                    v444 = v334 instanceof Pl;
                    // goto LABEL_482;
                }
                // label LABEL_350:
                if (((int)(NativeSupport.raw(24395, v644))) != 0) {
                    // goto LABEL_351;
                }
                if (Object.class == 0) {
                    // goto LABEL_479;
                }
                if (lookup == 0) {
                    // goto LABEL_479;
                }
                v407 = Object.lookup();
                // goto LABEL_479;
                v393 = env;
                if (Class.class == 0) {
                    // goto LABEL_420;
                }
                v409 = NativeSupport.raw(a1, 3, Class.class, 0);
                v393 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_420;
                }
                NativeSupport.raw(a1, v409, 0, MethodHandles.Lookup.class);
                v393 = env;
                if (String.class == 0) {
                    // goto LABEL_420;
                }
                NativeSupport.raw(a1, v409, 1, String.class);
                v393 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_420;
                }
                NativeSupport.raw(a1, v409, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_479;
                }
                v416 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                // goto LABEL_479;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_479;
                }
                v418 = env;
                if (self.findStatic == 0) {
                    v481 = NativeSupport.raw(a1);
                    // goto LABEL_480;
                }
                v634 = NativeSupport.raw(a1, "a");
                v407.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                v424 = env;
                v425 = NativeSupport.raw(a1, 3, Class.class, 0, v634, v416, MethodHandles.Lookup.class);
                v424 = env;
                NativeSupport.raw(a1, v425, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_393;
                }
                v430 = env;
                if (Long.TYPE == 0) {
                    v443 = NativeSupport.raw(a1);
                    // goto LABEL_522;
                }
                v432 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v425[1] = v432;
                v425[2] = Long.TYPE;
                // label LABEL_393:
                // goto LABEL_522;
                v424 = env;
                v437 = NativeSupport.raw(a1, 3, Object.class, 0, v425);
                v437[0] = v407;
                v438 = &aWd[1];
                v437[1] = v438;
                v437[2] = v435;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v577 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 24395, v577);
                // label LABEL_351:
                v393 = env;
                v394 = NativeSupport.raw(a1, 3, Object.class, 0);
                v394[0] = v334;
                if (Long.class == 0) {
                    // goto LABEL_479;
                }
                if (Long.class == 0) {
                    // goto LABEL_479;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_479;
                }
                v400 = Long.valueOf();
                v394[1] = v400;
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                v401 = Long.valueOf();
                v394[2] = v401;
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_479;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_479;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_479;
                }
                v405 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (v405 != 0) {
                    Throw();
                    // label LABEL_479:
                    v481 = NativeSupport.exceptionOccurred();
                    // goto LABEL_480;
                }
                v534 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_479;
                v481 = NativeSupport.raw(a1);
                // label LABEL_480:
                v530 = env;
                v444 = NativeSupport.raw(a1, v481, Pl.class);
                // label LABEL_482:
                if (v444 != 0) {
                    // goto LABEL_483;
                }
                // goto LABEL_489;
                // label LABEL_488:
                NativeSupport.raw(a1);
                // goto LABEL_489;
                // label LABEL_420:
                v481 = NativeSupport.raw(a1);
                // goto LABEL_480;
                // goto LABEL_393;
                v443 = NativeSupport.raw(a1);
                // label LABEL_522:
                if ((v443 instanceof Pl) != 0) {
                    // goto LABEL_484;
                }
                // label LABEL_568:
                v539 = env;
                // goto LABEL_490;
                // goto LABEL_423;
                // goto LABEL_364;
            }
        }
        // label LABEL_206:
        if (((int)(NativeSupport.raw(24398, v644))) == 0) {
            v246 = Object.lookup();
            return null;
            v248 = new Class[3];
            v248[0] = MethodHandles.Lookup.class;
            v248[1] = String.class;
            v248[2] = MethodType.class;
            v255 = MethodType.methodType();
            return null;
            v246.findStatic();
            return null;
            v260 = new Class[3];
            v260[0] = Object.class;
            v260[1] = Long.TYPE;
            v260[2] = Long.TYPE;
            v269 = MethodType.methodType();
            v271 = new Object[3];
            v271[0] = v246;
            v271[1] = "\u00e0";
            v271[2] = v269;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v277 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 24398, v277);
        }
        v231 = new Object[3];
        v231[0] = v443;
        v236 = Long.valueOf();
        v231[1] = v236;
        v237 = Long.valueOf();
        v231[2] = v237;
        v241 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3e5ba360  ((La/bf;La/wX;)Z)
    // lift confidence: low
    public static boolean L(bf arg0, wX arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v37;
            long v39;
            long v41;
            long v43;
            long v46;
            long v52;
            long v55;
            long v61;
            long v64;
            long v66;
            long v67;
            long v72;
            long v74;
            long v76;
            long v82;
            long v86;
            long v89;
            long v92;
            long v96;
            long v98;
            long v102;
            long v104;
            long v110;
            long v113;
            long v119;
            long v120;
            long v124;
            long v128;
            long v134;
            long v135;
            long v139;
            byte v141;
            long v144;
            long v150;
            long v153;
            long v156;
            long v161;
            long v165;
            long v167;
            long v173;
            long v176;
            long v182;
            long v188;
            long v194;
            long v198;
            long v200;
            long v206;
            long v207;
            long v209;
            long v211;
            long v215;
            long v220;
            long v221;
            long v225;
            long v227;
            long v229;
            long v236;
            long v241;
            long v244;
            long v252;
            long v254;
            long v255;
            long v260;
            int v267;
            long v271;
            long v273;
            long v274;
            long v281;
            long v283;
            long v287;
            long v289;
            long v294;
            long v296;
            long v299;
            long v301;
            long v307;
            long v310;
            long v311;
            long v317;
            long v318;
            long v323;
            long v325;
            long v327;
            long v334;
            long v341;
            long v343;
            long v344;
            long v350;
            long v353;
            long v355;
            long v356;
            long v361;
            long v364;
            long v370;
            long v371;
            byte v377;
            int v378;
            long v386;
            long v388;
            long v390;
            long v394;
            long v396;
            long v397;
            long v404;
            long v406;
            long v410;
            long v411;
            long v416;
            long v418;
            long v421;
            long v423;
            long v424;
            long v429;
            long v430;
            long v433;
            byte v435;
            long v436;
            long v438;
            long v443;
            long v444;
            long v448;
            long v450;
            long v452;
            long v455;
            long v457;
            long v458;
            long v461;
            long v465;
            long v467;
            long v472;
            long v473;
            long v478;
            long v480;
            long v483;
            long v485;
            long v486;
            long v491;
            long v492;
            byte v494;
            long v495;
            long v497;
            long v498;
            long v503;
            long v504;
            long v508;
            long v510;
            long v513;
            long v516;
            long v518;
            long v525;
            long v529;
            long v538;
            long v540;
            long v541;
            long v546;
            long v554;
            long v557;
            long v562;
            long v564;
            long v566;
            long v574;
            long v575;
            long v576;
            long v577;
            long v579;
            long v580;
            long v581;
            long v582;
            long v584;

        if (ov.class == 0) {
            // goto LABEL_4;
        }
        if (ov.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(24390, v574))) == 0) {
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
            v576 = v41.findStatic();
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
            v67 = &aWd[1];
            v66[1] = v67;
            v66[2] = v64;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v574 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v574 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v72 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 24390, v72);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(24393, v574))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_58;
            }
            if (lookup == 0) {
                // goto LABEL_58;
            }
            v74 = Object.lookup();
            // goto LABEL_58;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_171;
            }
            v76 = NativeSupport.raw(a1, 3, Class.class, 0);
            v23 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            v23 = env;
            if (String.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, v76, 1, String.class);
            v23 = env;
            if (MethodType.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, v76, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_58;
            }
            v82 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            if (ov.class == 0) {
                // goto LABEL_58;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_58;
            }
            v86 = env;
            if (self.findStatic == 0) {
                // goto LABEL_215;
            }
            v554 = NativeSupport.raw(a1, "a");
            v575 = v74.findStatic();
            // goto LABEL_58;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_171;
            }
            v89 = NativeSupport.raw(a1, 4, Class.class, 0, v554, v82, MethodHandles.Lookup.class, v574);
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, v89, 0, Object.class);
            v92 = env;
            NativeSupport.raw(a1, v89, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_58;
            }
            v96 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_216;
            }
            v98 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v89[2] = v98;
            v89[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_58;
            }
            v102 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_171;
            }
            v104 = NativeSupport.raw(a1, 3, Object.class, 0, v89);
            v104[0] = v74;
            v104[1] = "\u00e0";
            v104[2] = v102;
            if (InternalUtil.class == 0) {
                // goto LABEL_58;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_58;
            }
            v574 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_58;
            }
            v574 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            v110 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 24393, v110);
        }
        v23 = env;
        if (Object.class == 0) {
            // label LABEL_171:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        v24 = NativeSupport.raw(a1, 4, Object.class, 0, v11);
        v24[0] = arg0;
        v24[1] = arg1;
        if (Long.class == 0) {
            // goto LABEL_58;
        }
        if (Long.class == 0) {
            // goto LABEL_58;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_58;
        }
        v30 = Long.valueOf();
        v24[2] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v31 = Long.valueOf();
        v24[3] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_58;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_58;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_58;
        }
        v35 = InternalUtil.invokeSpread();
        v37 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_28:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_58;
        }
        if (((int)(NativeSupport.raw(24394, v574))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_58;
            }
            if (lookup == 0) {
                // goto LABEL_58;
            }
            v576 = Object.lookup();
            // goto LABEL_58;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_171;
            }
            v144 = NativeSupport.raw(a1, 3, Class.class, 0);
            v23 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
            v23 = env;
            if (String.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, v144, 1, String.class);
            v23 = env;
            if (MethodType.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, v144, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_58;
            }
            v150 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            // goto LABEL_58;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_58;
            }
            v86 = env;
            v557 = NativeSupport.raw(a1, "a");
            v577 = v576.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            if (Kr.class == 0) {
                // goto LABEL_58;
            }
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_171;
            }
            v153 = NativeSupport.raw(a1, 5, Class.class, 0, v557, v150, MethodHandles.Lookup.class);
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, v153, 0, Object.class);
            v153[1] = Object.class;
            v156 = env;
            NativeSupport.raw(a1, v153, 2, Object.class);
            if (Long.class == 0) {
                // goto LABEL_58;
            }
            v96 = env;
            v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v153[3] = v161;
            v153[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_58;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_171;
            }
            v167 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
            v167[0] = v576;
            v167[1] = "\u00e0";
            v167[2] = v165;
            if (InternalUtil.class == 0) {
                // goto LABEL_58;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_58;
            }
            v574 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_58;
            }
            v574 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            v173 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 24394, v173);
            // goto LABEL_86;
            // label LABEL_216:
            v39 = NativeSupport.raw(a1);
            // label LABEL_172:
            v209 = env;
            if ((NativeSupport.raw(a1, v39, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(24399, v574))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v227 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v229 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v229[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v229[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v229[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v236 = MethodType.methodType();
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
                    v227.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v241 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v244 = env;
                    NativeSupport.raw(a1, v241, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v241[1] = Long.TYPE;
                    v241[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v252 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v254 = new Object[3];
                    v254[0] = v227;
                    v255 = &aWd[1];
                    v254[1] = v255;
                    v254[2] = v252;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v574 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v574 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v260 = NewGlobalRef(v574);
                    v574 = sub_46EF4360ED20(a1, 24399, v260);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v211 = new Object[3];
                v211[0] = v39;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_179;
            }
            // label LABEL_490:
            Throw(v39);
            // goto LABEL_4;
            // label LABEL_489:
            NativeSupport.raw(a1);
            // goto LABEL_490;
            // label LABEL_215:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        // label LABEL_86:
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        v113 = NativeSupport.raw(a1, 5, Object.class, 0, v24);
        v113[0] = v35;
        v113[1] = arg0;
        v113[2] = arg1;
        if (Long.class == 0) {
            // goto LABEL_58;
        }
        if (Long.class == 0) {
            // goto LABEL_58;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_58;
        }
        v119 = Long.valueOf();
        v113[3] = v119;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v120 = Long.valueOf();
        v113[4] = v120;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_58;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_58;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_58;
        }
        v124 = InternalUtil.invokeSpread();
        v37 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_58;
        }
        if (((int)(NativeSupport.raw(24396, v574))) != 0) {
            // goto LABEL_98;
        }
        if (Object.class == 0) {
            // goto LABEL_58;
        }
        if (lookup == 0) {
            // goto LABEL_58;
        }
        v576 = Object.lookup();
        // goto LABEL_58;
        v23 = env;
        if (Class.class == 0) {
            // goto LABEL_171;
        }
        v176 = NativeSupport.raw(a1, 3, Class.class, 0);
        v23 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
        v23 = env;
        if (String.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v176, 1, String.class);
        v23 = env;
        if (MethodType.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v176, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_58;
        }
        v182 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        // goto LABEL_58;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_58;
        }
        v86 = env;
        if (self.findStatic == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, "a");
        v577 = v576.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        if (Boolean.class == 0) {
            // goto LABEL_58;
        }
        v96 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_216;
        }
        v579 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v23 = env;
        if (Class.class == 0) {
            // goto LABEL_171;
        }
        v188 = NativeSupport.raw(a1, 3, Class.class, 0);
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v188, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_58:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_172;
        }
        v96 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_216;
        }
        v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v188[1] = v194;
        v188[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_58;
        }
        v198 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        v200 = NativeSupport.raw(a1, 3, Object.class, 0, v188, v182);
        v200[0] = v576;
        v200[1] = "\u00e0";
        v200[2] = v198;
        if (InternalUtil.class == 0) {
            // goto LABEL_58;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_58;
        }
        v574 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_58;
        }
        v574 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v206 = NewGlobalRef(v574);
        v574 = sub_46EF4360ED20(a1, 24396, v206);
        // label LABEL_98:
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        v128 = NativeSupport.raw(a1, 3, Object.class, 0, v113);
        v128[0] = v124;
        if (Long.class == 0) {
            // goto LABEL_58;
        }
        if (Long.class == 0) {
            // goto LABEL_58;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_58;
        }
        v134 = Long.valueOf();
        v128[1] = v134;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v135 = Long.valueOf();
        v128[2] = v135;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_58;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_58;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_58;
        }
        v139 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        if (Boolean.class == 0) {
            // goto LABEL_58;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_58;
        }
        v141 = v139.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        if ((v21 != 0) || (v141 == 0)) {
            if (0 != 0) {
                // goto LABEL_5;
            }
            return false;
        }
        if (ov.class == 0) {
            // goto LABEL_4;
        }
        if (ov.K == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ov.K == 0) {
            // goto LABEL_316;
        }
        if (ov.K.length <= 0) {
            // goto LABEL_4;
        }
        while (1) {
            v575 = 0;
            v580 = 0;
            if (ov.K == 0) {
                // goto LABEL_316;
            }
            if (((int)v575) >= ov.K.length) {
                // goto LABEL_317;
            }
            v582 = ov.K[(int)v575];
            if (0 != 0) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(24400, v574))) != 0) {
                // goto LABEL_256;
            }
            if (Object.class == 0) {
                // goto LABEL_332;
            }
            if (lookup == 0) {
                // goto LABEL_332;
            }
            v271 = Object.lookup();
            if (NativeSupport.hasException()) {
                break;
            }
            // goto LABEL_332;
            v273 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v274 = NativeSupport.raw(a1, 3, Class.class, 0);
            v273 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v274, 0, MethodHandles.Lookup.class);
            v273 = env;
            if (String.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v274, 1, String.class);
            v273 = env;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v274, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_332;
            }
            v281 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                break;
            }
            // goto LABEL_332;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_332;
            }
            v283 = env;
            if (self.findStatic == 0) {
                // goto LABEL_329;
            }
            v562 = NativeSupport.raw(a1, "a");
            v581 = v271.findStatic();
            if (NativeSupport.hasException()) {
                break;
            }
            // goto LABEL_332;
            v273 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v287 = NativeSupport.raw(a1, 4, Class.class, 0, v562, v281, MethodHandles.Lookup.class);
            v289 = env;
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v287, 0, Object.class);
            v287[1] = Object.class;
            if (Long.class == 0) {
                break;
            }
            v294 = env;
            if (Long.TYPE == 0) {
                v386 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            v296 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v287[2] = v296;
            v287[3] = Long.TYPE;
            if (MethodType.class == 0) {
                break;
            }
            v299 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                break;
            }
            v289 = env;
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            v301 = NativeSupport.raw(a1, 3, Object.class, 0, v287);
            v301[0] = v271;
            v301[1] = "\u00e0";
            v301[2] = v299;
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                break;
            }
            v574 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.spreadOf == 0) {
                break;
            }
            v574 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                break;
            }
            v307 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 24400, v307);
            // label LABEL_256:
            v289 = env;
            if (Object.class == 0) {
                // label LABEL_320:
                v386 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            v310 = NativeSupport.raw(a1, 4, Object.class, 0);
            v310[0] = arg1;
            v311 = env;
            NativeSupport.raw(a1, v310, 1, v582);
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_332;
            }
            v317 = Long.valueOf();
            v310[2] = v317;
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v318 = Long.valueOf();
            v310[3] = v318;
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_332;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_332;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_332;
            }
            v581 = InternalUtil.invokeSpread();
            v323 = env;
            if (NativeSupport.hasException()) {
                v390 = NativeSupport.raw(a1);
                // goto LABEL_333;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_332;
            }
            if (((int)(NativeSupport.raw(24402, v574))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_332;
                }
                if (lookup == 0) {
                    // goto LABEL_332;
                }
                v325 = Object.lookup();
                // goto LABEL_332;
                v273 = env;
                if (Class.class == 0) {
                    // goto LABEL_331;
                }
                v327 = NativeSupport.raw(a1, 3, Class.class, 0);
                v273 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                NativeSupport.raw(a1, v327, 0, MethodHandles.Lookup.class);
                v273 = env;
                if (String.class == 0) {
                    // goto LABEL_331;
                }
                NativeSupport.raw(a1, v327, 1, String.class);
                v273 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_331;
                }
                NativeSupport.raw(a1, v327, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_332;
                }
                v334 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                // goto LABEL_332;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_332;
                }
                v283 = env;
                if (self.findStatic == 0) {
                    // label LABEL_329:
                    v390 = NativeSupport.raw(a1);
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, "a");
                v584 = v325.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_332;
                }
                v341 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_330;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v273 = env;
                // label LABEL_331:
                v390 = NativeSupport.raw(a1);
                // goto LABEL_333;
                NativeSupport.raw(a1, v343, 0, v344);
                v343[1] = v344;
                if (Long.class == 0) {
                    // goto LABEL_332;
                }
                v341 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_330:
                    v390 = NativeSupport.raw(a1);
                    // goto LABEL_333;
                }
                v350 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v343[2] = v350;
                v343[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_332;
                }
                v353 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                v273 = env;
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                v355 = NativeSupport.raw(a1, 3, Object.class, 0, v343, v334);
                v355[0] = v325;
                v356 = &aWd[1];
                v355[1] = v356;
                v355[2] = v353;
                if (InternalUtil.class == 0) {
                    // goto LABEL_332;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_332;
                }
                v574 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_332;
                }
                v574 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                v361 = NewGlobalRef(v574);
                v574 = sub_46EF4360ED20(a1, 24402, v361);
            }
            v273 = env;
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            v364 = NativeSupport.raw(a1, 4, Object.class, 0, v310);
            v364[0] = arg0;
            v364[1] = v581;
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_332;
            }
            v370 = Long.valueOf();
            v364[2] = v370;
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v371 = Long.valueOf();
            v364[3] = v371;
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            // label LABEL_332:
            v390 = NativeSupport.exceptionOccurred();
            // label LABEL_333:
            v388 = env;
            if ((NativeSupport.raw(a1, v390, Pl.class)) == 0) {
                v430 = env;
                // label LABEL_372:
                v435 = NativeSupport.raw(a1, v390, Pl.class);
                // goto LABEL_395;
            }
            // goto LABEL_335;
            // label LABEL_364:
            NativeSupport.raw(a1);
            // goto LABEL_490;
            if (v377 != 0) {
                if (0 != 0) {
                    // goto LABEL_5;
                }
                return false;
            }
            if (((int)v580) >= 0xFF) {
            } else {
                v378 = v580 + 1;
            }
            v267 = v575 + 1;
            if (ov.K.length == (((int)v575) + 1)) {
                // goto LABEL_4;
            }
        }
        v386 = NativeSupport.exceptionOccurred();
        // label LABEL_324:
        v388 = env;
        if (Pl.class == 0) {
            // goto LABEL_364;
        }
        if ((NativeSupport.raw(a1, v386, Pl.class)) != 0) {
            // label LABEL_335:
            if (((int)(NativeSupport.raw(24406, v574))) != 0) {
                // goto LABEL_374;
            }
            if (Object.class == 0) {
                // goto LABEL_391;
            }
            if (lookup == 0) {
                // goto LABEL_391;
            }
            v394 = Object.lookup();
            // goto LABEL_391;
            v396 = env;
            if (Class.class == 0) {
                // goto LABEL_385;
            }
            v397 = NativeSupport.raw(a1, 3, Class.class, 0);
            v396 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_385;
            }
            NativeSupport.raw(a1, v397, 0, MethodHandles.Lookup.class);
            v396 = env;
            if (String.class == 0) {
                // goto LABEL_385;
            }
            NativeSupport.raw(a1, v397, 1, String.class);
            v396 = env;
            if (MethodType.class == 0) {
                // goto LABEL_385;
            }
            NativeSupport.raw(a1, v397, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_391;
            }
            v404 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_391;
            }
            // goto LABEL_391;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_391;
            }
            v406 = env;
            if (self.findStatic == 0) {
                v433 = NativeSupport.raw(a1);
                // label LABEL_393:
                v209 = env;
                if (Pl.class == 0) {
                    // goto LABEL_489;
                }
                v435 = NativeSupport.raw(a1, v433, Pl.class);
                // label LABEL_395:
                if (v435 != 0) {
                    // goto LABEL_396;
                }
                // goto LABEL_490;
            }
            v564 = NativeSupport.raw(a1, "a");
            v575 = v394.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_391:
                v433 = NativeSupport.exceptionOccurred();
                // goto LABEL_393;
            }
            v410 = env;
            v411 = NativeSupport.raw(a1, 3, Class.class, 0, v564, v404, MethodHandles.Lookup.class);
            v410 = env;
            NativeSupport.raw(a1, v411, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_363;
            }
            v416 = env;
            if (Long.TYPE == 0) {
                v429 = NativeSupport.raw(a1);
                // goto LABEL_371;
            }
            v418 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v411[1] = v418;
            v411[2] = Long.TYPE;
            // label LABEL_363:
            // label LABEL_371:
            v430 = env;
            // goto LABEL_372;
            v410 = env;
            v423 = NativeSupport.raw(a1, 3, Object.class, 0, v411);
            v423[0] = v394;
            v424 = &aWd[1];
            v423[1] = v424;
            v423[2] = v421;
            if (InternalUtil.class == 0) {
                // goto LABEL_363;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_363;
            }
            v574 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_363;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_363;
            }
            v574 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_363;
            }
            v436 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 24406, v436);
            // label LABEL_374:
            v396 = env;
            v438 = NativeSupport.raw(a1, 3, Object.class, 0);
            v438[0] = v386;
            v443 = Long.valueOf();
            v438[1] = v443;
            v444 = Long.valueOf();
            v438[2] = v444;
            v448 = InternalUtil.invokeSpread();
            v450 = env;
            if (NativeSupport.hasException()) {
                v433 = NativeSupport.raw(a1);
                // goto LABEL_393;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v448 != 0) {
                    Throw(v448);
                } else {
                    v452 = env;
                    if (NullPointerException.class == 0) {
                        v433 = NativeSupport.raw(a1);
                        // goto LABEL_393;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // goto LABEL_391;
            // label LABEL_385:
            v433 = NativeSupport.raw(a1);
            // goto LABEL_393;
            v429 = NativeSupport.raw(a1);
            // goto LABEL_371;
            // label LABEL_427:
            v225 = NativeSupport.exceptionOccurred();
            // goto LABEL_186;
        }
        if ((v429 instanceof Pl) == 0) {
            // goto LABEL_490;
        }
        // label LABEL_396:
        if (((int)(NativeSupport.raw(24408, v574))) != 0) {
            // goto LABEL_432;
        }
        if (Object.class == 0) {
            // goto LABEL_451;
        }
        if (lookup == 0) {
            // goto LABEL_451;
        }
        v455 = Object.lookup();
        // goto LABEL_451;
        v457 = env;
        if (Class.class == 0) {
            // goto LABEL_425;
        }
        v458 = NativeSupport.raw(a1, 3, Class.class, 0);
        v457 = env;
        // label LABEL_425:
        v492 = NativeSupport.raw(a1);
        // goto LABEL_453;
        NativeSupport.raw(a1, v458, 2, v461);
        if (methodType == 0) {
            // goto LABEL_451;
        }
        v465 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_451;
        }
        // goto LABEL_451;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_451;
        }
        v467 = env;
        if (self.findStatic == 0) {
            v492 = NativeSupport.raw(a1);
            // goto LABEL_453;
        }
        v566 = NativeSupport.raw(a1, "a");
        v575 = v455.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_451:
            v492 = NativeSupport.exceptionOccurred();
            // goto LABEL_453;
        }
        if (Pl.class == 0) {
            // goto LABEL_427;
        }
        v472 = env;
        if (Class.class == 0) {
            // goto LABEL_429;
        }
        v473 = NativeSupport.raw(a1, 3, Class.class, 0, v566, v465, MethodHandles.Lookup.class);
        v472 = env;
        if (Object.class == 0) {
            // goto LABEL_429;
        }
        NativeSupport.raw(a1, v473, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_424;
        }
        v478 = env;
        if (Long.TYPE == 0) {
            v491 = NativeSupport.raw(a1);
            // goto LABEL_430;
        }
        v480 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v473[1] = v480;
        v473[2] = Long.TYPE;
        // label LABEL_424:
        // label LABEL_430:
        v494 = v491 instanceof Pl;
        // goto LABEL_455;
        v472 = env;
        if (Object.class == 0) {
            // label LABEL_429:
            v491 = NativeSupport.raw(a1);
            // goto LABEL_430;
        }
        v485 = NativeSupport.raw(a1, 3, Object.class, 0, v473);
        v485[0] = v455;
        v486 = &aWd[1];
        v485[1] = v486;
        v485[2] = v483;
        if (InternalUtil.class == 0) {
            // goto LABEL_424;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_424;
        }
        v574 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_424;
        }
        v574 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v495 = NewGlobalRef(v574);
        v574 = sub_46EF4360ED20(a1, 24408, v495);
        // label LABEL_432:
        v497 = env;
        if (Object.class == 0) {
            v207 = NativeSupport.raw(a1);
            v209 = env;
            if ((NativeSupport.raw(a1, v207, Pl.class)) != 0) {
                // goto LABEL_456;
            }
            // goto LABEL_490;
            // goto LABEL_489;
        }
        v498 = NativeSupport.raw(a1, 3, Object.class, 0);
        v498[0] = v429;
        if (Long.class == 0) {
            // goto LABEL_451;
        }
        if (Long.class == 0) {
            // goto LABEL_451;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_451;
        }
        v503 = Long.valueOf();
        v498[1] = v503;
        if (NativeSupport.hasException()) {
            // goto LABEL_451;
        }
        v504 = Long.valueOf();
        v498[2] = v504;
        if (NativeSupport.hasException()) {
            // goto LABEL_451;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_451;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_451;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_451;
        }
        v508 = InternalUtil.invokeSpread();
        v510 = env;
        if (NativeSupport.hasException()) {
            v492 = NativeSupport.raw(a1);
            // goto LABEL_453;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_451;
        }
        if (v508 != 0) {
            Throw(v508);
            // goto LABEL_451;
        }
        v513 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_451;
        v492 = NativeSupport.raw(a1);
        // label LABEL_453:
        v209 = env;
        if (Pl.class == 0) {
            // goto LABEL_489;
        }
        v494 = NativeSupport.raw(a1, v492, Pl.class);
        // label LABEL_455:
        if (v494 == 0) {
            // goto LABEL_490;
        }
        // label LABEL_456:
        if (((int)(NativeSupport.raw(24410, v574))) != 0) {
            // label LABEL_485:
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v215 = new Object[3];
            v215[0] = v492;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            // label LABEL_179:
            v220 = Long.valueOf();
            v215[1] = v220;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v221 = Long.valueOf();
            v215[2] = v221;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v225 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_4;
            }
            if (v225 != 0) {
                // label LABEL_186:
                Throw(v225);
                // goto LABEL_4;
            }
            // label LABEL_316:
            // label LABEL_317:
            // goto LABEL_4;
        }
        v516 = Object.lookup();
        v518 = new Class[3];
        v518[0] = MethodHandles.Lookup.class;
        v518[1] = String.class;
        v518[2] = MethodType.class;
        v525 = MethodType.methodType();
        v575 = v516.findStatic();
        v529 = new Class[3];
        v529[0] = Object.class;
        v529[1] = Long.TYPE;
        v529[2] = Long.TYPE;
        v538 = MethodType.methodType();
        v540 = new Object[3];
        v540[0] = v516;
        v541 = &aWd[1];
        v540[1] = v541;
        v540[2] = v538;
        v574 = InternalUtil.invokeMethodHandle();
        v574 = InternalUtil.spreadOf();
        v546 = NewGlobalRef(v574);
        v574 = sub_46EF4360ED20(a1, 24410, v546);
        // goto LABEL_485;
        // label LABEL_4:
        if (0 != 0) {
            // label LABEL_5:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3e5c0310  ((La/CEs;La/C0K;La/yX;)Z)
    // lift confidence: low
    public boolean I(CEs arg0, C0K arg1, yX arg2) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, CallStaticBooleanMethodA x2, CallStaticObjectMethodA x1, ExceptionCheck x230, ExceptionClear x194, ExceptionOccurred x243, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x46, IsInstanceOf x194, NewGlobalRef x21, NewObjectArray x85, NewStringUTF x42, SetObjectArrayElement x258, Throw x11, ThrowNew x16
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    private Cc e(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3e5d1710  (([Ljava/lang/Object;)La/Cc;)
    // lift confidence: low
    private Cc p(Object[] arg0) {
            byte v10;
            byte v28;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v53;
            long v54;
            long v56;
            long v58;
            long v60;
            long v67;
            long v72;
            long v78;
            long v81;
            long v83;
            long v84;
            long v89;
            long v91;
            long v92;
            long v94;
            long v96;
            long v101;
            long v102;
            long v106;
            long v108;
            long v110;
            long v117;
            long v122;
            long v131;
            long v133;
            long v134;
            long v139;
            long v141;
            long v142;
            long v148;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v158;
            long v164;
            long v166;
            long v172;
            long v174;
            long v179;
            long v185;
            long v188;
            long v190;
            long v191;
            long v196;
            long v198;
            long v202;
            long v208;
            long v209;
            long v213;
            long v216;
            long v218;
            long v220;
            long v226;
            long v231;
            long v240;
            long v242;
            long v248;
            long v250;
            long v255;
            long v256;
            long v260;
            int v266;
            int v268;
            int v275;
            long v276;
            int v278;
            long v282;
            int v289;
            int v290;
            int v291;
            long v300;
            long v302;
            long v308;
            long v313;
            long v319;
            long v322;
            long v324;
            long v330;
            long v336;
            long v338;
            long v340;
            int v351;
            int v355;
            long v360;
            long v367;
            long v369;
            long v370;
            long v373;
            long v377;
            long v379;
            long v385;
            long v386;
            long v391;
            long v393;
            long v396;
            long v398;
            long v399;
            long v404;
            int v406;
            long v410;
            int v417;
            int v418;
            int v419;
            long v422;
            long v423;
            byte v427;
            long v428;
            long v432;
            long v434;
            long v435;
            long v438;
            long v442;
            long v444;
            long v450;
            long v451;
            long v456;
            long v458;
            long v461;
            long v463;
            long v464;
            long v469;
            long v470;
            long v472;
            long v478;
            long v479;
            long v483;
            long v484;
            long v486;
            long v487;
            long v490;
            long v492;
            long v499;
            long v504;
            long v513;
            long v515;
            long v516;
            long v521;
            long v523;
            long v528;
            long v529;
            long v533;
            long v534;
            long v536;
            long v542;
            long v543;
            long v547;
            long v549;
            long v553;
            long v555;
            long v556;
            long v559;
            long v563;
            long v570;
            long v571;
            long v576;
            long v578;
            long v581;
            long v583;
            long v584;
            long v589;
            long v591;
            byte v593;
            long v594;
            long v597;
            long v599;
            long v606;
            long v611;
            long v620;
            long v622;
            long v623;
            long v628;
            long v630;
            long v635;
            long v636;
            long v640;
            long v641;
            long v643;
            long v649;
            long v650;
            long v654;
            long v657;
            long v663;
            long v664;
            long v666;
            long v669;
            long v674;
            long v675;
            long v676;
            long v677;
            long v680;
            long v681;
            long v682;
            long v684;
            int v689;
            int v690;
            long v696;
            long v710;

        v676.m512i_i64[0] = arg0;
        v676.m512i_i32[2] = 3;
        if (arg0 == 0) {
            // goto LABEL_350;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_351;
        }
        v676.m512i_i64[0] = arg0[3];
        if (Integer.class == 0) {
            // goto LABEL_353;
        }
        v10 = arg0[3] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_64;
        }
        if (Integer.class == 0) {
            // goto LABEL_353;
        }
        if (self.intValue == 0) {
            // goto LABEL_353;
        }
        if (v676.m512i_i64[0] == 0) {
            // goto LABEL_350;
        }
        v676.m512i_i32[0] = v676.m512i_i64[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        v676.m512i_i64[0] = arg0;
        v676.m512i_i32[2] = 2;
        if (arg0 == 0) {
            // goto LABEL_350;
        }
        if ((v676.m512i_i32[2] >= arg0.length) || (v676.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v676.m512i_i64[0] = arg0[length];
        if (lz.class == 0) {
            // goto LABEL_353;
        }
        if ((v676.m512i_i64[0] instanceof lz) == 0) {
            // goto LABEL_66;
        }
        v676.m512i_i64[0] = arg0;
        v676.m512i_i32[2] = 4;
        if (arg0 == 0) {
            // label LABEL_350:
            // label LABEL_351:
            if (NullPointerException.class == 0) {
                // goto LABEL_353;
            }
            // goto LABEL_352;
        }
        if ((v676.m512i_i32[2] >= arg0.length) || (v676.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v676.m512i_i64[0] = arg0[length];
        if (boolean[].class == 0) {
            // goto LABEL_353;
        }
        if ((v676.m512i_i64[0] instanceof boolean[]) == 0) {
            // label LABEL_66:
            // goto LABEL_65;
        }
        v676.m512i_i64[0] = arg0;
        v676.m512i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_350;
        }
        if ((v676.m512i_i32[2] >= arg0.length) || (v676.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v676.m512i_i64[0] = arg0[length];
        if (Rb.class == 0) {
            // goto LABEL_353;
        }
        if ((v676.m512i_i64[0] instanceof Rb) == 0) {
            // goto LABEL_66;
        }
        v676.m512i_i64[0] = arg0;
        v676.m512i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_350;
        }
        if ((v676.m512i_i32[2] >= arg0.length) || (v676.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v676.m512i_i64[0] = arg0[length];
        if (Long.class == 0) {
            // goto LABEL_353;
        }
        v28 = v676.m512i_i64[0] instanceof Long;
        if (v28 == 0) {
            // label LABEL_64:
            // label LABEL_65:
            // goto LABEL_351;
        }
        if (Long.class == 0) {
            // goto LABEL_353;
        }
        if (self.longValue == 0) {
            // goto LABEL_353;
        }
        if (v676.m512i_i64[0] == 0) {
            // goto LABEL_350;
        }
        v676.m512i_i64[0] = v676.m512i_i64[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        v676.m512i_i64[0] = arg0;
        v676.m512i_i32[2] = 5;
        if (arg0 == 0) {
            // goto LABEL_350;
        }
        if ((v676.m512i_i32[2] >= arg0.length) || (v676.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v676.m512i_i64[0] = arg0[length];
        if (BiPredicate.class == 0) {
            // goto LABEL_353;
        }
        if ((v676.m512i_i64[0] instanceof BiPredicate) == 0) {
            // goto LABEL_66;
        }
        if (ov.class == 0) {
            // goto LABEL_353;
        }
        if (ov.a == 0) {
            // goto LABEL_353;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        v37 = ov.a ^ v676.m512i_i64[0];
        v676.m512i_i64[1] = 0x61EBB7E2F960;
        v676.m512i_i64[0] = v37;
        if (((int)(NativeSupport.raw(24416, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_353;
            }
            if (lookup == 0) {
                // goto LABEL_353;
            }
            v58 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            // goto LABEL_353;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            v60 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_353;
            }
            v60[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_353;
            }
            v60[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_353;
            }
            v60[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_353;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_353;
            }
            if (self.findStatic == 0) {
                // goto LABEL_353;
            }
            v684 = v58.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            // goto LABEL_353;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            v72 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_353;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_353;
            }
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_353;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (Object.class == 0) {
                // goto LABEL_353;
            }
            v83 = new Object[3];
            v83[0] = v58;
            v84 = &aWd[1];
            v83[1] = v84;
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_353;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_353;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_353;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            v89 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 24416, v89);
        }
        if (Object.class == 0) {
            // goto LABEL_353;
        }
        v39 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_353;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_353;
        }
        v44 = Long.valueOf();
        v39[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_353;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_353;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        v676.m512i_i64[0] = v676.m512i_i64[0];
        if (Rb.class == 0) {
            // goto LABEL_353;
        }
        if (self.zt == 0) {
            // goto LABEL_353;
        }
        if (v676.m512i_i64[0] == 0) {
            // goto LABEL_350;
        }
        v676.m512i_i64[0] = v676.m512i_i64[0].zt();
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        v676.m512i_i64[0] = v676.m512i_i64[0];
        if (Rb.class == 0) {
            // goto LABEL_95;
        }
        if (self.Kg == 0) {
            // goto LABEL_95;
        }
        if (v676.m512i_i64[0] == 0) {
            v91 = env;
            if (NullPointerException.class == 0) {
                v92 = NativeSupport.raw(a1);
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_95;
        }
        v676.m512i_i64[0] = v676.m512i_i64[0].Kg();
        if (NativeSupport.hasException()) {
            // label LABEL_60:
            v53 = NativeSupport.exceptionOccurred();
            // goto LABEL_61;
        }
        v676.m512i_i64[1] = v676.m512i_i64[0];
        v676.m512i_i64[2] = 0x3EBB1E0BE4A0109F;
        v676.m512i_i64[3] = v37;
        if (((int)(NativeSupport.raw(24418, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_60;
            }
            if (lookup == 0) {
                // goto LABEL_60;
            }
            v300 = Object.lookup();
            // goto LABEL_60;
            v157 = env;
            if (Class.class == 0) {
                // goto LABEL_316;
            }
            v302 = NativeSupport.raw(a1, 3, Class.class, 0);
            v157 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v302, 0, MethodHandles.Lookup.class);
            v157 = env;
            if (String.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v302, 1, String.class);
            v157 = env;
            if (MethodType.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v302, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_60;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            // goto LABEL_60;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_60;
            }
            v166 = env;
            if (self.findStatic == 0) {
                // label LABEL_358:
                v53 = NativeSupport.raw(a1);
                // goto LABEL_61;
            }
            v663 = NativeSupport.raw(a1, "a");
            v681 = v300.findStatic();
            // goto LABEL_60;
            v157 = env;
            if (Class.class == 0) {
                // goto LABEL_316;
            }
            v313 = NativeSupport.raw(a1, 3, Class.class, 0, v663, v308, MethodHandles.Lookup.class, v674);
            v157 = env;
            if (Object.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v313, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_60;
            }
            v172 = env;
            if (Long.TYPE == 0) {
                // label LABEL_359:
                v53 = NativeSupport.raw(a1);
                // label LABEL_61:
                v56 = env;
                if ((NativeSupport.raw(a1, v53, Pl.class)) == 0) {
                    // goto LABEL_111;
                }
                // label LABEL_98:
                v676.m512i_i64[0] = 0x3EBB72BA9E73B4E1;
                v676.m512i_i64[1] = v37;
                if (((int)(NativeSupport.raw(24421, v674))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_353;
                    }
                    if (lookup == 0) {
                        // goto LABEL_353;
                    }
                    v108 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_353;
                    }
                    // goto LABEL_353;
                    if (Class.class == 0) {
                        // goto LABEL_353;
                    }
                    v110 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_353;
                    }
                    v110[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_353;
                    }
                    v110[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_353;
                    }
                    v110[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_353;
                    }
                    v117 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_353;
                    }
                    // goto LABEL_353;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_353;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_353;
                    }
                    v108.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_353;
                    }
                    // goto LABEL_353;
                    if (Class.class == 0) {
                        // goto LABEL_353;
                    }
                    v122 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_353;
                    }
                    v122[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_353;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_353;
                    }
                    v122[1] = Long.TYPE;
                    v122[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_353;
                    }
                    v131 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_353;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_353;
                    }
                    v133 = new Object[3];
                    v133[0] = v108;
                    v134 = &aWd[1];
                    v133[1] = v134;
                    v133[2] = v131;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_353;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_353;
                    }
                    v674 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_353;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_353;
                    }
                    v674 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_353;
                    }
                    v139 = NewGlobalRef(v674);
                    v674 = sub_46EF4360ED20(a1, 24421, v139);
                }
                if (Object.class == 0) {
                    // goto LABEL_353;
                }
                v96 = new Object[3];
                v96[0] = v53;
                if (Long.class == 0) {
                    // goto LABEL_353;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_353;
                }
                v101 = Long.valueOf();
                v96[1] = v101;
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                v102 = Long.valueOf();
                v96[2] = v102;
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_353;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_353;
                }
                v106 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                if (v106 == 0) {
                    // goto LABEL_350;
                }
                // label LABEL_639:
                Throw();
                // goto LABEL_353;
                // label LABEL_670:
                NativeSupport.raw(a1);
                // goto LABEL_111;
            }
            v319 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v313[1] = v319;
            v313[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_60;
            }
            v322 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v157 = env;
            if (Object.class == 0) {
                // goto LABEL_316;
            }
            v324 = NativeSupport.raw(a1, 3, Object.class, 0, v313);
            v324[0] = v300;
            v324[1] = "\u00e0";
            v324[2] = v322;
            if (InternalUtil.class == 0) {
                // goto LABEL_60;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_60;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_60;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v330 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 24418, v330);
        }
        v141 = env;
        if (Object.class == 0) {
            // label LABEL_315:
            v92 = NativeSupport.raw(a1);
            // label LABEL_96:
            v94 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v92, Pl.class)) != 0) {
                    // goto LABEL_98;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_111:
            Throw(v92);
            // goto LABEL_353;
        }
        v142 = NativeSupport.raw(a1, 3, Object.class, 0);
        v142[0] = v676.m512i_i64[1];
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v148 = Long.valueOf();
        v142[1] = v148;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v149 = Long.valueOf();
        v142[2] = v149;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        // label LABEL_95:
        v92 = NativeSupport.exceptionOccurred();
        // goto LABEL_96;
        v153 = v151.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v676.m512i_i64[1] = v153;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v676.m512i_i64[2] = 0x3EA1991600914EC8;
        v676.m512i_i64[3] = v37;
        if (((int)(NativeSupport.raw(24419, v674))) != 0) {
            // goto LABEL_185;
        }
        if (Object.class == 0) {
            // goto LABEL_60;
        }
        if (lookup == 0) {
            // goto LABEL_60;
        }
        v155 = Object.lookup();
        // goto LABEL_60;
        v157 = env;
        if (Class.class == 0) {
            // goto LABEL_316;
        }
        v158 = NativeSupport.raw(a1, 3, Class.class, 0);
        v157 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_316;
        }
        NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
        v157 = env;
        if (String.class == 0) {
            // goto LABEL_316;
        }
        NativeSupport.raw(a1, v158, 1, String.class);
        v157 = env;
        if (MethodType.class == 0) {
            // goto LABEL_316;
        }
        NativeSupport.raw(a1, v158, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_60;
        }
        v164 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        // goto LABEL_60;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_60;
        }
        v166 = env;
        if (self.findStatic == 0) {
            // goto LABEL_358;
        }
        NativeSupport.raw(a1, "a");
        v680 = v155.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (Boolean.class == 0) {
            // goto LABEL_60;
        }
        v172 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_359;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v157 = env;
        if (Class.class == 0) {
            // goto LABEL_316;
        }
        v174 = NativeSupport.raw(a1, 5, Class.class, 0);
        v157 = env;
        if (Object.class == 0) {
            // goto LABEL_316;
        }
        NativeSupport.raw(a1, v174, 0, Object.class);
        if (Double.class == 0) {
            // goto LABEL_60;
        }
        v172 = env;
        if (Double.TYPE == 0) {
            // goto LABEL_359;
        }
        v179 = NativeSupport.raw(a1, Double.class, Double.TYPE);
        v174[1] = v179;
        v157 = env;
        if (Object.class == 0) {
            // label LABEL_316:
            v53 = NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        NativeSupport.raw(a1, v174, 2, Object.class);
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        v172 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_359;
        }
        v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v174[3] = v185;
        v174[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_60;
        }
        v188 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v157 = env;
        if (Object.class == 0) {
            // goto LABEL_316;
        }
        v190 = NativeSupport.raw(a1, 3, Object.class, 0, v174, v164);
        v190[0] = v155;
        v191 = &aWd[1];
        v190[1] = v191;
        v190[2] = v188;
        if (InternalUtil.class == 0) {
            // goto LABEL_60;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_60;
        }
        v674 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_60;
        }
        v674 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v196 = NewGlobalRef(v674);
        v674 = sub_46EF4360ED20(a1, 24419, v196);
        // label LABEL_185:
        v141 = env;
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        v198 = NativeSupport.raw(a1, 5, Object.class, 0, v142);
        v198[0] = v106;
        if (Double.class == 0) {
            // goto LABEL_95;
        }
        if (Double.class == 0) {
            // goto LABEL_95;
        }
        if (Double.valueOf == 0) {
            // goto LABEL_95;
        }
        v202 = Double.valueOf();
        v198[1] = v202;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v198[2] = v676.m512i_i64[1];
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v208 = Long.valueOf();
        v198[3] = v208;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v209 = Long.valueOf();
        v198[4] = v209;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_95;
        }
        v213 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (Boolean.class == 0) {
            // goto LABEL_95;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_95;
        }
        v675 = (int)(v213.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (((int)v675) == 0) {
            // goto LABEL_348;
        }
        if (yX.class == 0) {
            // goto LABEL_353;
        }
        v216 = new yX();
        if (v216 == 0) {
            // goto LABEL_353;
        }
        v676.m512i_i64[0] = v216;
        v676.m512i_i64[1] = v676.m512i_i64[0];
        v676.m512i_i64[2] = v676.m512i_i64[0];
        v676.m512i_i64[3] = 0x3EBB1E0BE4A0109F;
        v676.m512i_i64[4] = v37;
        if (((int)(NativeSupport.raw(24423, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_353;
            }
            if (lookup == 0) {
                // goto LABEL_353;
            }
            v218 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            // goto LABEL_353;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            v220 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_353;
            }
            v220[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_353;
            }
            v220[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_353;
            }
            v220[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_353;
            }
            v226 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            // goto LABEL_353;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_353;
            }
            if (self.findStatic == 0) {
                // goto LABEL_353;
            }
            v680 = v218.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            // goto LABEL_353;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            v231 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_353;
            }
            v231[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_353;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_353;
            }
            v231[1] = Long.TYPE;
            v231[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_353;
            }
            v240 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (Object.class == 0) {
                // goto LABEL_353;
            }
            v242 = new Object[3];
            v242[0] = v218;
            v242[1] = "\u00e0";
            v242[2] = v240;
            if (InternalUtil.class == 0) {
                // goto LABEL_353;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_353;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_353;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            v248 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 24423, v248);
        }
        if (Object.class == 0) {
            // goto LABEL_353;
        }
        v250 = new Object[3];
        v250[0] = v676.m512i_i64[2];
        if (Long.class == 0) {
            // goto LABEL_353;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_353;
        }
        v255 = Long.valueOf();
        v250[1] = v255;
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        v256 = Long.valueOf();
        v250[2] = v256;
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_353;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_353;
        }
        v260 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        v676.m512i_i64[2] = v260;
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        if (yX.class == 0) {
            // goto LABEL_353;
        }
        if (self. >= init>) {
            // goto LABEL_353;
        }
        if (v676.m512i_i64[0] == 0) {
            // goto LABEL_350;
        }
        super.<init>(v676.m512i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_353;
        }
        if (v676.m512i_i64[0] == 0) {
            // goto LABEL_350;
        }
        v676.m512i_i32[0] = v676.m512i_i64[0].length;
        if (v676.m512i_i32[0] <= 0) {
            // goto LABEL_348;
        }
        v710 = v37 ^ 0x2F89414B7BD6;
        v696 = v37 ^ 0x61EBB7E2F960;
        v690 = v37 != 1;
        v689 = -v690;
        while (1) {
            v676.m512i_i32[0] = 0;
            if (v676.m512i_i64[0] == 0) {
                // goto LABEL_350;
            }
            v275 = v676.m512i_i64[0].length;
            if ((v676.m512i_i32[0] >= v275) || (v676.m512i_i32[0] < 0)) {
                // goto LABEL_3;
            }
            v276 = GetPrimitiveArrayCritical(v676.m512i_i64[0], 0);
            v675 = *(v276 + v676.m512i_i32[0]);
            ReleasePrimitiveArrayCritical(v676.m512i_i64[0], v276, 2);
            v682 = v675;
            v676.m512i_i64[0] = v676.m512i_i64[0];
            v676.m512i_i64[1] = v49;
            v676.m512i_i64[2] = v37;
            v676.m512i_i64[3] = 1;
            if (v37 <= 0) {
                // goto LABEL_340;
            }
            if (v49 != 0) {
                // goto LABEL_327;
            }
            v676.m512i_i64[1] = v676.m512i_i64[0];
            v676.m512i_i64[2] = v216;
            v676.m512i_i32[6] = v682;
            v676.m512i_i64[4] = v696;
            v676.m512i_i64[5] = v676.m512i_i64[0];
            v676.m512i_i32[12] = 6;
            if (Object.class == 0) {
                v54 = NativeSupport.exceptionOccurred();
                v336 = env;
                if ((NativeSupport.raw(a1, v54, Pl.class)) != 0) {
                    // goto LABEL_363;
                }
                if ((v54 instanceof Pl) == 0) {
                    // goto LABEL_111;
                }
                // goto LABEL_594;
                // goto LABEL_582;
            }
            v676.m512i_i64[6] = new Object[v676.m512i_u32[12]];
            if (v676.m512i_i64[6] == 0) {
                // goto LABEL_325;
            }
            *(v676.m512i_u64[6]) = *(v676.m512i_u64[5]);
            v278 = *(v676.m512i_u64[6]);
            v676.m512i_i64[5] = v676.m512i_i64[7];
            v676.m512i_i64[6] = v676.m512i_i64[7];
            v677 = 5;
            v676.m512i_i64[7] = v677;
            if (v676.m512i_i64[5] == 0) {
                break;
            }
            *((v278) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            *(v676.m512i_u64[5]) = *(v676.m512i_u64[4]);
            v676.m512i_i64[4] = v676.m512i_i64[6];
            *(v676.m512i_u64[6]) = *(v676.m512i_u64[5]);
            v676.m512i_i64[5] = v676.m512i_i64[7];
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            v282 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_322;
            }
            v676.m512i_i64[6] = NativeSupport.raw(a1, Long.class, Long.valueOf, v676.m512i_u64[6]);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            v676.m512i_i32[14] = 4;
            v676.m512i_i64[6] = v676.m512i_i64[7];
            v676.m512i_i64[7] = v676.m512i_i64[6];
            v676.m512i_i64[5][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            *(v676.m512i_u64[4]) = *(v676.m512i_u64[3]);
            v676.m512i_i64[3] = v676.m512i_i64[5];
            v676.m512i_i64[4] = v676.m512i_i64[5];
            v676.m512i_i64[5] = v676.m512i_i64[4];
            if (Boolean.class == 0) {
                // goto LABEL_325;
            }
            if (Boolean.class == 0) {
                // goto LABEL_325;
            }
            v282 = env;
            if (Boolean.valueOf == 0) {
                // label LABEL_322:
                v338 = NativeSupport.raw(a1);
                // goto LABEL_361;
            }
            v676.m512i_i64[5] = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v676.m512i_u64[5]);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            v676.m512i_i32[12] = 3;
            v676.m512i_i64[5] = v676.m512i_i64[6];
            v676.m512i_i64[6] = v676.m512i_i64[5];
            if (v676.m512i_i64[4] == 0) {
                break;
            }
            v676.m512i_i64[4][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            *(v676.m512i_u64[3]) = *(v676.m512i_u64[2]);
            v289 = *(v676.m512i_u64[3]);
            v676.m512i_i64[2] = v676.m512i_i64[4];
            v676.m512i_i64[3] = v676.m512i_i64[4];
            v676.m512i_i32[10] = 2;
            v676.m512i_i64[4] = v676.m512i_i64[5];
            v676.m512i_i64[5] = v289;
            if (v676.m512i_i64[2] == 0) {
                break;
            }
            *((v289) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            *(v676.m512i_u64[2]) = *(v676.m512i_u64[1]);
            v290 = *(v676.m512i_u64[2]);
            v676.m512i_i64[1] = v676.m512i_i64[3];
            v676.m512i_i64[2] = v676.m512i_i64[3];
            v676.m512i_i32[8] = 1;
            v676.m512i_i64[3] = v676.m512i_i64[4];
            v676.m512i_i64[4] = v290;
            if (v676.m512i_i64[1] == 0) {
                break;
            }
            *((v290) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            *(v676.m512i_u64[1]) = *v676.m512i_i8;
            v291 = *(v676.m512i_u64[1]);
            v676.m512i_i64[0] = v676.m512i_i64[2];
            v676.m512i_i64[1] = v676.m512i_i64[2];
            v676.m512i_i32[6] = 0;
            v676.m512i_i64[2] = v676.m512i_i64[3];
            v676.m512i_i64[3] = v291;
            if (v676.m512i_i64[0] == 0) {
                break;
            }
            *((v291) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (ov.class == 0) {
                // goto LABEL_325;
            }
            if (self.L == 0) {
                // goto LABEL_325;
            }
            if (self == 0) {
                break;
            }
            v675 = self.L(v676);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (((int)v675) != 0) {
                v676.m512i_i64[0] = v676.m512i_i64[0];
                // label LABEL_327:
                v676.m512i_i64[1] = v676.m512i_i64[0];
                v676.m512i_i32[4] = v676.m512i_i32[0];
                v676.m512i_i64[3] = v710;
                v676.m512i_i32[8] = 4;
                if (Object.class == 0) {
                    // goto LABEL_353;
                }
                v676.m512i_i64[4] = new Object[v676.m512i_u32[8]];
                if (v676.m512i_i64[4] == 0) {
                    // goto LABEL_353;
                }
                *(v676.m512i_u64[4]) = *(v676.m512i_u64[3]);
                v676.m512i_i64[3] = v676.m512i_i64[5];
                *(v676.m512i_u64[5]) = *(v676.m512i_u64[4]);
                v676.m512i_i64[4] = v676.m512i_i64[6];
                if (Long.class == 0) {
                    // goto LABEL_353;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_353;
                }
                v676.m512i_i64[5] = Long.valueOf(v676.m512i_u64[5]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                v676.m512i_i32[12] = 3;
                v676.m512i_i64[5] = v676.m512i_i64[6];
                v676.m512i_i64[6] = v676.m512i_i64[5];
                v676.m512i_i64[4][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                *(v676.m512i_u64[3]) = *(v676.m512i_u64[2]);
                v676.m512i_i64[2] = v676.m512i_i64[4];
                v676.m512i_i64[3] = v676.m512i_i64[4];
                v676.m512i_i64[4] = v676.m512i_i64[3];
                if (Integer.class == 0) {
                    // goto LABEL_353;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_353;
                }
                v676.m512i_i64[4] = Integer.valueOf(v676.m512i_u64[4]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                v676.m512i_i32[10] = 2;
                v676.m512i_i64[4] = v676.m512i_i64[5];
                v676.m512i_i64[5] = v676.m512i_i64[4];
                if (v676.m512i_i64[3] != 0) {
                    v676.m512i_i64[3][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_353;
                    }
                    *(v676.m512i_u64[2]) = *(v676.m512i_u64[1]);
                    v351 = *(v676.m512i_u64[2]);
                    v676.m512i_i64[1] = v676.m512i_i64[3];
                    v676.m512i_i64[2] = v676.m512i_i64[3];
                    v676.m512i_i32[8] = 1;
                    v676.m512i_i64[3] = v676.m512i_i64[4];
                    v676.m512i_i64[4] = v351;
                    if (v676.m512i_i64[1] != 0) {
                        *((v351) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_353;
                        }
                        // label LABEL_340:
                        *(v676.m512i_u64[1]) = *v676.m512i_i8;
                        v355 = *(v676.m512i_u64[1]);
                        v676.m512i_i64[0] = v676.m512i_i64[2];
                        v676.m512i_i64[1] = v676.m512i_i64[2];
                        v676.m512i_i32[6] = 0;
                        v676.m512i_i64[2] = v676.m512i_i64[3];
                        v676.m512i_i64[3] = v355;
                        if (v676.m512i_i64[0] == 0) {
                            // goto LABEL_350;
                        }
                        *((v355) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_353;
                        }
                        if (ov.class == 0) {
                            // goto LABEL_353;
                        }
                        if (self.k == 0) {
                            // goto LABEL_353;
                        }
                        if (self == 0) {
                            // goto LABEL_640;
                        }
                        v675 = self.k(v676);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_353;
                        }
                        v676.m512i_i64[1] = v37;
                        if (v37 >= 0) {
                            v676.m512i_i64[0] = v49;
                            if ((v675 | v49) == 0) {
                                // label LABEL_348:
                                if (0 == 0) {
                                    return null;
                                }
                                v360 = env;
                                // label LABEL_484:
                                NativeSupport.raw(a1, 0);
                                return null;
                            }
                        }
                        v676.m512i_i64[0] = v676.m512i_i64[0];
                        if (0 == v676.m512i_i64[0]) {
                            // label LABEL_420:
                            v422 = env;
                            v423 = NativeSupport.raw(a1, Cc.class);
                            if (v423 != 0) {
                                v676.m512i_i64[0] = v423;
                                v676.m512i_i64[1] = v675;
                                v676.m512i_i32[4] = v682;
                                if (v676.m512i_i64[0] != 0) {
                                    super.<init>(v676.m512i_u64[1]);
                                    // goto LABEL_482;
                                    // goto LABEL_664;
                                }
                                // label LABEL_662:
                                v657 = env;
                                if (NullPointerException.class == 0) {
                                    v594 = NativeSupport.raw(a1);
                                    // goto LABEL_666;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_664;
                            }
                            // goto LABEL_664;
                            // goto LABEL_596;
                        }
                        v676.m512i_i64[0] = v676.m512i_i64[0];
                        v676.m512i_i64[1] = v675;
                        v676.m512i_i64[2] = v216;
                        v676.m512i_i32[6] = v682;
                        v676.m512i_i64[4] = v696;
                        v676.m512i_i64[5] = v676.m512i_i64[0];
                        v676.m512i_i32[12] = 6;
                        if (Object.class == 0) {
                            // goto LABEL_480;
                        }
                        v676.m512i_i64[6] = new Object[v676.m512i_u32[12]];
                        if (v676.m512i_i64[6] == 0) {
                            // goto LABEL_480;
                        }
                        *(v676.m512i_u64[6]) = *(v676.m512i_u64[5]);
                        v406 = *(v676.m512i_u64[6]);
                        v676.m512i_i64[5] = v676.m512i_i64[7];
                        v676.m512i_i64[6] = v676.m512i_i64[7];
                        v677 = 5;
                        v676.m512i_i64[7] = v677;
                        if (v676.m512i_i64[5] != 0) {
                            *((v406) + 1)[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_480;
                            }
                            *(v676.m512i_u64[5]) = *(v676.m512i_u64[4]);
                            v676.m512i_i64[4] = v676.m512i_i64[6];
                            *(v676.m512i_u64[6]) = *(v676.m512i_u64[5]);
                            v676.m512i_i64[5] = v676.m512i_i64[7];
                            if (Long.class == 0) {
                                // goto LABEL_480;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_480;
                            }
                            v410 = env;
                            if (Long.valueOf == 0) {
                                // goto LABEL_477;
                            }
                            v676.m512i_i64[6] = NativeSupport.raw(a1, Long.class, Long.valueOf, v676.m512i_u64[6]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_480;
                            }
                            v676.m512i_i32[14] = 4;
                            v676.m512i_i64[6] = v676.m512i_i64[7];
                            v676.m512i_i64[7] = v676.m512i_i64[6];
                            v676.m512i_i64[5][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_480;
                            }
                            *(v676.m512i_u64[4]) = *(v676.m512i_u64[3]);
                            v676.m512i_i64[3] = v676.m512i_i64[5];
                            v676.m512i_i64[4] = v676.m512i_i64[5];
                            v676.m512i_i64[5] = v676.m512i_i64[4];
                            if (Boolean.class == 0) {
                                // goto LABEL_480;
                            }
                            if (Boolean.class == 0) {
                                // goto LABEL_480;
                            }
                            v410 = env;
                            if (Boolean.valueOf == 0) {
                                // label LABEL_477:
                                v484 = NativeSupport.raw(a1);
                                // goto LABEL_550;
                            }
                            v676.m512i_i64[5] = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v676.m512i_u64[5]);
                            if (NativeSupport.hasException()) {
                                // label LABEL_480:
                                v484 = NativeSupport.exceptionOccurred();
                                // goto LABEL_550;
                            }
                            v676.m512i_i32[12] = 3;
                            v676.m512i_i64[5] = v676.m512i_i64[6];
                            v676.m512i_i64[6] = v676.m512i_i64[5];
                            if (v676.m512i_i64[4] != 0) {
                                v676.m512i_i64[4][0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_480;
                                }
                                *(v676.m512i_u64[3]) = *(v676.m512i_u64[2]);
                                v417 = *(v676.m512i_u64[3]);
                                v676.m512i_i64[2] = v676.m512i_i64[4];
                                v676.m512i_i64[3] = v676.m512i_i64[4];
                                v676.m512i_i32[10] = 2;
                                v676.m512i_i64[4] = v676.m512i_i64[5];
                                v676.m512i_i64[5] = v417;
                                if (v676.m512i_i64[2] != 0) {
                                    *((v417) + 1)[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_480;
                                    }
                                    *(v676.m512i_u64[2]) = *(v676.m512i_u64[1]);
                                    v418 = *(v676.m512i_u64[2]);
                                    v676.m512i_i64[1] = v676.m512i_i64[3];
                                    v676.m512i_i64[2] = v676.m512i_i64[3];
                                    v676.m512i_i32[8] = 1;
                                    v676.m512i_i64[3] = v676.m512i_i64[4];
                                    v676.m512i_i64[4] = v418;
                                    if (v676.m512i_i64[1] != 0) {
                                        *((v418) + 1)[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_480;
                                        }
                                        *(v676.m512i_u64[1]) = *v676.m512i_i8;
                                        v419 = *(v676.m512i_u64[1]);
                                        v676.m512i_i64[0] = v676.m512i_i64[2];
                                        v676.m512i_i64[1] = v676.m512i_i64[2];
                                        v676.m512i_i32[6] = 0;
                                        v676.m512i_i64[2] = v676.m512i_i64[3];
                                        v676.m512i_i64[3] = v419;
                                        if (v676.m512i_i64[0] != 0) {
                                            *((v419) + 1)[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_480;
                                            }
                                            if (ov.class == 0) {
                                                // goto LABEL_480;
                                            }
                                            if (self.L == 0) {
                                                // goto LABEL_480;
                                            }
                                            v675 = self.L(v676);
                                            if (((int)v675) == 0) {
                                                // label LABEL_482:
                                                if (0 == 0) {
                                                    return null;
                                                }
                                                v360 = env;
                                                // goto LABEL_484;
                                            }
                                            // goto LABEL_420;
                                            // goto LABEL_480;
                                        }
                                    }
                                }
                            }
                        }
                        v486 = env;
                        if (NullPointerException.class == 0) {
                            v484 = NativeSupport.raw(a1);
                            // label LABEL_550:
                            v336 = env;
                            if ((NativeSupport.raw(a1, v484, Pl.class)) == 0) {
                                v593 = v484 instanceof Pl;
                                // label LABEL_668:
                                if (v593 == 0) {
                                    // goto LABEL_111;
                                }
                                // label LABEL_600:
                                v676.m512i_i64[0] = 0x3EBB72BA9E73B4E1;
                                v676.m512i_i64[1] = v37;
                                if (((int)(NativeSupport.raw(24438, v674))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_353;
                                    }
                                    v597 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_353;
                                    }
                                    // goto LABEL_353;
                                    if (Class.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v599 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v599[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v599[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v599[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_353;
                                    }
                                    v606 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_353;
                                    }
                                    // goto LABEL_353;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_353;
                                    }
                                    v597.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_353;
                                    }
                                    // goto LABEL_353;
                                    if (Class.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v611 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v611[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_353;
                                    }
                                    v611[1] = Long.TYPE;
                                    v611[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v620 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_353;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v622 = new Object[3];
                                    v622[0] = v597;
                                    v623 = &aWd[1];
                                    v622[1] = v623;
                                    v622[2] = v620;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_353;
                                    }
                                    v674 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_353;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_353;
                                    }
                                    v674 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_353;
                                    }
                                    v628 = NewGlobalRef(v674);
                                    v674 = sub_46EF4360ED20(a1, 24438, v628);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_353;
                                }
                                v630 = new Object[3];
                                v630[0] = v484;
                                if (Long.class == 0) {
                                    // goto LABEL_353;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_353;
                                }
                                v635 = Long.valueOf();
                                v630[1] = v635;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_353;
                                }
                                v636 = Long.valueOf();
                                v630[2] = v636;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_353;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_353;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_353;
                                }
                                v640 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_353;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_353;
                                }
                                if (v640 != 0) {
                                    // goto LABEL_639;
                                }
                                // label LABEL_640:
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_353;
                                }
                                // goto LABEL_352;
                            }
                            v676.m512i_i64[0] = 0x3EBB72BA9E73B4E1;
                            v676.m512i_i64[1] = v37;
                            if (((int)(NativeSupport.raw(24437, v674))) != 0) {
                                // label LABEL_643:
                                v555 = env;
                                v643 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v643[0] = v484;
                                v649 = Long.valueOf();
                                v643[1] = v649;
                                v650 = Long.valueOf();
                                v643[2] = v650;
                                v654 = InternalUtil.invokeSpread();
                                if (v654 == 0) {
                                    // goto LABEL_662;
                                }
                                Throw();
                                // label LABEL_664:
                                v594 = NativeSupport.exceptionOccurred();
                                // goto LABEL_666;
                                // goto LABEL_661;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_664;
                            }
                            if (lookup == 0) {
                                // goto LABEL_664;
                            }
                            v553 = Object.lookup();
                            // goto LABEL_664;
                            v555 = env;
                            if (Class.class == 0) {
                                // goto LABEL_661;
                            }
                            v556 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v555 = env;
                            // label LABEL_661:
                            v594 = NativeSupport.raw(a1);
                            // goto LABEL_666;
                            NativeSupport.raw(a1, v556, 2, v559);
                            if (methodType == 0) {
                                // goto LABEL_664;
                            }
                            v563 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_664;
                            }
                            // goto LABEL_664;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_664;
                            }
                            v422 = env;
                            if (self.findStatic == 0) {
                                // label LABEL_596:
                                v594 = NativeSupport.raw(a1);
                                // label LABEL_666:
                                v56 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_670;
                                }
                                v593 = NativeSupport.raw(a1, v594, Pl.class);
                                // goto LABEL_668;
                            }
                            v669 = NativeSupport.raw(a1, "a");
                            v553.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_664;
                            }
                            v570 = env;
                            v571 = NativeSupport.raw(a1, 3, Class.class, 0, v669, v563, MethodHandles.Lookup.class);
                            v570 = env;
                            NativeSupport.raw(a1, v571, 0, Object.class);
                            if (Long.class == 0) {
                                // label LABEL_580:
                                v589 = NativeSupport.exceptionOccurred();
                                // goto LABEL_598;
                            }
                            v576 = env;
                            if (Long.TYPE == 0) {
                                v589 = NativeSupport.raw(a1);
                                // label LABEL_598:
                                if ((v589 instanceof Pl) != 0) {
                                    // goto LABEL_600;
                                }
                                // label LABEL_660:
                                Throw(v589);
                                // goto LABEL_353;
                            }
                            v578 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v571[1] = v578;
                            v571[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_580;
                            }
                            v581 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_580;
                            }
                            v570 = env;
                            v583 = NativeSupport.raw(a1, 3, Object.class, 0, v571);
                            v583[0] = v553;
                            v584 = &aWd[1];
                            v583[1] = v584;
                            v583[2] = v581;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_580;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_580;
                            }
                            v674 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_580;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_580;
                            }
                            v674 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_580;
                            }
                            v641 = NewGlobalRef(v674);
                            v674 = sub_46EF4360ED20(a1, 24437, v641);
                            // goto LABEL_643;
                            v589 = NativeSupport.raw(a1);
                            // goto LABEL_598;
                            // goto LABEL_583;
                            // label LABEL_582:
                            NativeSupport.raw(a1);
                            // label LABEL_584:
                            // goto LABEL_111;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_480;
                    }
                }
                // goto LABEL_352;
                // goto LABEL_353;
            }
            v676.m512i_i64[1] = v37;
            v676.m512i_i64[0] = v689;
            if (0 > 0xFE) {
            } else {
                ++v268;
            }
            v675 = v690 + 0;
            v676.m512i_i32[0] = v676.m512i_i32[0];
            v266 = v690 + 0;
            if ((v690 + 0) >= v676.m512i_i32[0]) {
                // goto LABEL_348;
            }
        }
        v340 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_325:
            v338 = NativeSupport.exceptionOccurred();
        } else {
            v338 = NativeSupport.raw(a1);
        }
        // label LABEL_361:
        v336 = env;
        if (Pl.class == 0) {
            // goto LABEL_582;
        }
        if ((NativeSupport.raw(a1, v338, Pl.class)) == 0) {
            v427 = v338 instanceof Pl;
            // goto LABEL_593;
        }
        // label LABEL_363:
        v676.m512i_i64[0] = 0x3EBB72BA9E73B4E1;
        v676.m512i_i64[1] = v37;
        if (((int)(NativeSupport.raw(24425, v674))) != 0) {
            // goto LABEL_464;
        }
        // label LABEL_548:
        v428 = NativeSupport.exceptionOccurred();
        // goto LABEL_591;
        v369 = env;
        if (Class.class == 0) {
            // goto LABEL_545;
        }
        v370 = NativeSupport.raw(a1, 3, Class.class, 0);
        v369 = env;
        // label LABEL_545:
        v428 = NativeSupport.raw(a1);
        // goto LABEL_591;
        NativeSupport.raw(a1, v370, 2, v373);
        if (methodType == 0) {
            // goto LABEL_548;
        }
        v377 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_548;
        }
        // goto LABEL_548;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_548;
        }
        v379 = env;
        if (self.findStatic == 0) {
            v428 = NativeSupport.raw(a1);
            // goto LABEL_591;
        }
        v664 = NativeSupport.raw(a1, "a");
        v367.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_548;
        }
        if (Pl.class == 0) {
            // goto LABEL_583;
        }
        v385 = env;
        if (Class.class == 0) {
            // goto LABEL_392;
        }
        v386 = NativeSupport.raw(a1, 3, Class.class, 0, v664, v377, MethodHandles.Lookup.class);
        v385 = env;
        if (Object.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v386, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_391;
        }
        v391 = env;
        if (Long.TYPE == 0) {
            v404 = NativeSupport.raw(a1);
            // label LABEL_431:
            if ((v404 instanceof Pl) != 0) {
                // goto LABEL_433;
            }
            // goto LABEL_660;
        }
        v393 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v386[1] = v393;
        v386[2] = Long.TYPE;
        // label LABEL_391:
        // goto LABEL_431;
        v385 = env;
        if (Object.class == 0) {
            // label LABEL_392:
            v404 = NativeSupport.raw(a1);
            // goto LABEL_431;
        }
        v398 = NativeSupport.raw(a1, 3, Object.class, 0, v386);
        v398[0] = v367;
        v399 = &aWd[1];
        v398[1] = v399;
        v398[2] = v396;
        if (InternalUtil.class == 0) {
            // goto LABEL_391;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_391;
        }
        v674 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_391;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_391;
        }
        v674 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_391;
        }
        v470 = NewGlobalRef(v674);
        v674 = sub_46EF4360ED20(a1, 24425, v470);
        // label LABEL_464:
        v369 = env;
        if (Object.class == 0) {
            // goto LABEL_545;
        }
        v472 = NativeSupport.raw(a1, 3, Object.class, 0);
        v472[0] = v404;
        if (Long.class == 0) {
            // goto LABEL_548;
        }
        if (Long.class == 0) {
            // goto LABEL_548;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_548;
        }
        v478 = Long.valueOf();
        v472[1] = v478;
        if (NativeSupport.hasException()) {
            // goto LABEL_548;
        }
        v479 = Long.valueOf();
        v472[2] = v479;
        if (NativeSupport.hasException()) {
            // goto LABEL_548;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_548;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_548;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_548;
        }
        v483 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_548;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_548;
        }
        if (v483 != 0) {
            Throw();
            // goto LABEL_548;
        }
        v549 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_548;
        v428 = NativeSupport.raw(a1);
        // label LABEL_591:
        v56 = env;
        if (Pl.class == 0) {
            // goto LABEL_670;
        }
        v427 = NativeSupport.raw(a1, v428, Pl.class);
        // label LABEL_593:
        if (v427 == 0) {
            // goto LABEL_111;
        }
        // label LABEL_594:
        // label LABEL_433:
        v676.m512i_i64[0] = 0x3EBB72BA9E73B4E1;
        v676.m512i_i64[1] = v37;
        if (((int)(NativeSupport.raw(24429, v674))) != 0) {
            // goto LABEL_531;
        }
        // label LABEL_589:
        v487 = NativeSupport.exceptionOccurred();
        // goto LABEL_657;
        v434 = env;
        if (Class.class == 0) {
            // goto LABEL_544;
        }
        v435 = NativeSupport.raw(a1, 3, Class.class, 0);
        v434 = env;
        // label LABEL_544:
        v487 = NativeSupport.raw(a1);
        // goto LABEL_657;
        NativeSupport.raw(a1, v435, 2, v438);
        if (methodType == 0) {
            // goto LABEL_589;
        }
        v442 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        // goto LABEL_589;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_589;
        }
        v444 = env;
        if (self.findStatic == 0) {
            v487 = NativeSupport.raw(a1);
            // goto LABEL_657;
        }
        v666 = NativeSupport.raw(a1, "a");
        v432.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        if (Pl.class == 0) {
            // label LABEL_583:
            v54 = NativeSupport.exceptionOccurred();
            // goto LABEL_584;
        }
        v450 = env;
        if (Class.class == 0) {
            // goto LABEL_462;
        }
        v451 = NativeSupport.raw(a1, 3, Class.class, 0, v666, v442, MethodHandles.Lookup.class);
        v450 = env;
        if (Object.class == 0) {
            // goto LABEL_462;
        }
        NativeSupport.raw(a1, v451, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_461;
        }
        v456 = env;
        if (Long.TYPE == 0) {
            v469 = NativeSupport.raw(a1);
            // label LABEL_487:
            if ((v469 instanceof Pl) != 0) {
                // goto LABEL_489;
            }
            // goto LABEL_660;
        }
        v458 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v451[1] = v458;
        v451[2] = Long.TYPE;
        // label LABEL_461:
        // goto LABEL_487;
        v450 = env;
        if (Object.class == 0) {
            // label LABEL_462:
            v469 = NativeSupport.raw(a1);
            // goto LABEL_487;
        }
        v463 = NativeSupport.raw(a1, 3, Object.class, 0, v451);
        v463[0] = v432;
        v464 = &aWd[1];
        v463[1] = v464;
        v463[2] = v461;
        if (InternalUtil.class == 0) {
            // goto LABEL_461;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_461;
        }
        v674 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_461;
        }
        v674 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        v534 = NewGlobalRef(v674);
        v674 = sub_46EF4360ED20(a1, 24429, v534);
        // label LABEL_531:
        v434 = env;
        if (Object.class == 0) {
            // goto LABEL_544;
        }
        v536 = NativeSupport.raw(a1, 3, Object.class, 0);
        v536[0] = v469;
        if (Long.class == 0) {
            // goto LABEL_589;
        }
        if (Long.class == 0) {
            // goto LABEL_589;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_589;
        }
        v542 = Long.valueOf();
        v536[1] = v542;
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        v543 = Long.valueOf();
        v536[2] = v543;
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_589;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_589;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_589;
        }
        v547 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        if (v547 != 0) {
            Throw();
            // goto LABEL_589;
        }
        v591 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_589;
        v487 = NativeSupport.raw(a1);
        // label LABEL_657:
        v56 = env;
        if (Pl.class == 0) {
            // goto LABEL_670;
        }
        if ((NativeSupport.raw(a1, v487, Pl.class)) == 0) {
            // goto LABEL_111;
        }
        // label LABEL_489:
        v676.m512i_i64[0] = 0x3EBB72BA9E73B4E1;
        v676.m512i_i64[1] = v37;
        if (((int)(NativeSupport.raw(24431, v674))) != 0) {
            // label LABEL_518:
            if (Object.class == 0) {
                // goto LABEL_353;
            }
            v523 = new Object[3];
            v523[0] = v487;
            if (Long.class == 0) {
                // goto LABEL_353;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_353;
            }
            v528 = Long.valueOf();
            v523[1] = v528;
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            v529 = Long.valueOf();
            v523[2] = v529;
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_353;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_353;
            }
            v533 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (v533 != 0) {
                // goto LABEL_639;
            }
            if (NullPointerException.class == 0) {
                // goto LABEL_353;
            }
            // label LABEL_352:
            // goto LABEL_353;
        }
        v490 = Object.lookup();
        v492 = new Class[3];
        v492[0] = MethodHandles.Lookup.class;
        v492[1] = String.class;
        v492[2] = MethodType.class;
        v499 = MethodType.methodType();
        v490.findStatic();
        v504 = new Class[3];
        v504[0] = Object.class;
        v504[1] = Long.TYPE;
        v504[2] = Long.TYPE;
        v513 = MethodType.methodType();
        v515 = new Object[3];
        v515[0] = v490;
        v516 = &aWd[1];
        v515[1] = v516;
        v515[2] = v513;
        v674 = InternalUtil.invokeMethodHandle();
        v674 = InternalUtil.spreadOf();
        v521 = NewGlobalRef(v674);
        v674 = sub_46EF4360ED20(a1, 24431, v521);
        // goto LABEL_518;
        // label LABEL_353:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3e5d9480  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean L(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x2, CallStaticObjectMethodA x1, ExceptionCheck x175, ExceptionClear x29, ExceptionOccurred x73, GetArrayLength x6, GetObjectArrayElement x6, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x36, NewGlobalRef x16, NewObjectArray x65, NewStringUTF x32, SetObjectArrayElement x202, Throw x8, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3e5e3f80  (([Ljava/lang/Object;)La/lz;)
    // lift confidence: low
    private lz k(Object[] arg0) {
            byte v11;
            byte v22;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v45;
            long v51;
            long v54;
            long v59;
            long v63;
            long v69;
            long v72;
            long v74;
            long v75;
            long v80;
            long v82;
            long v83;
            long v86;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v102;
            long v103;
            long v106;
            long v109;
            long v112;
            long v116;
            long v118;
            long v124;
            long v125;
            long v130;
            long v132;
            long v135;
            long v136;
            long v139;
            long v140;
            long v142;
            long v146;
            long v147;
            long v151;
            long v153;
            long v154;
            byte v156;
            long v157;
            long v162;
            long v163;
            long v167;
            long v172;
            long v173;
            long v177;
            long v185;
            long v186;
            long v188;
            long v189;
            long v192;
            long v196;
            long v198;
            long v204;
            long v205;
            long v210;
            long v212;
            long v215;
            long v216;
            long v218;
            long v221;
            long v223;
            long v230;
            long v235;
            long v244;
            long v246;
            long v247;
            long v252;
            byte v259;
            long v264;
            long v266;
            long v277;
            long v278;
            long v282;
            long v285;
            long v289;
            long v291;
            long v298;
            long v303;
            long v312;
            long v314;
            long v315;
            long v320;
            long v327;
            long v329;
            long v335;
            long v336;
            long v340;
            long v341;
            long v344;
            long v346;
            long v353;
            long v358;
            long v367;
            long v369;
            long v370;
            long v375;
            long v377;
            long v378;
            long v383;
            long v387;
            long v388;
            long v393;
            long v397;
            long v398;
            long v403;
            long v405;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v418;
            long v421;

        v413 = 2;
        if (arg0 == 0) {
            // goto LABEL_358;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_359;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_54;
        }
        if (arg0[2] == 0) {
            // goto LABEL_358;
        }
        v412 = arg0[2].intValue();
        v413 = 0;
        if (arg0 == 0) {
            // goto LABEL_358;
        }
        if ((((int)v413) >= arg0.length) || (((int)v413) < 0)) {
            // goto LABEL_3;
        }
        v412 = arg0[v413];
        if ((v412 instanceof Rb) == 0) {
            // goto LABEL_55;
        }
        v413 = 3;
        if ((((int)v413) >= arg0.length) || (((int)v413) < 0)) {
            // goto LABEL_3;
        }
        v412 = arg0[v413];
        v22 = v412 instanceof Long;
        if (v22 == 0) {
            // label LABEL_54:
            // label LABEL_55:
            // goto LABEL_359;
        }
        if (v412 == 0) {
            // goto LABEL_358;
        }
        v412 = v412.longValue();
        v28 = ov.a ^ v412;
        if (((int)(NativeSupport.raw(24440, v418))) == 0) {
            v421 = Object.lookup();
            return null;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v421 = v421.findStatic();
            return null;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v421;
            v75 = &aWd[1];
            v74[1] = v75;
            v74[2] = v72;
            v418 = InternalUtil.invokeMethodHandle();
            v418 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v418);
            v418 = sub_46EF4360ED20(a1, 24440, v80);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        if (self == 0) {
            v82 = env;
            if (NullPointerException.class == 0) {
                v83 = NativeSupport.raw(a1);
                // goto LABEL_86;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
        }
        // label LABEL_85:
        v83 = NativeSupport.exceptionOccurred();
        // label LABEL_86:
        v86 = env;
        if (Pl.class == 0) {
            // goto LABEL_362;
        }
        if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
            // goto LABEL_363;
        }
        // goto LABEL_88;
        v412 = v412;
        if (v40 != 0) {
            // goto LABEL_42;
        }
        if (self == 0) {
            // goto LABEL_183;
        }
        if ((((int)v412) >= self.length) || (((int)v412) < 0)) {
            // label LABEL_183:
            v185 = env;
            if (ArrayIndexOutOfBoundsException.class != 0) {
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                v186 = NativeSupport.exceptionOccurred();
            } else {
                v186 = NativeSupport.raw(a1);
            }
            v218 = env;
            if (Pl.class == 0) {
                // goto LABEL_427;
            }
            if ((NativeSupport.raw(a1, v186, Pl.class)) == 0) {
                if ((v186 instanceof Pl) == 0) {
                    // goto LABEL_363;
                }
                // goto LABEL_138;
            }
            // label LABEL_88:
            if (((int)(NativeSupport.raw(24442, v418))) != 0) {
                // goto LABEL_89;
            }
            // label LABEL_105:
            v103 = NativeSupport.exceptionOccurred();
            // label LABEL_136:
            v86 = env;
            if (Pl.class == 0) {
                // goto LABEL_362;
            }
            if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                // goto LABEL_363;
            }
            // goto LABEL_138;
            v88 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v109 = NativeSupport.raw(a1, 3, Class.class, 0);
            v88 = env;
            // label LABEL_135:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_136;
            NativeSupport.raw(a1, v109, 2, v112);
            if (methodType == 0) {
                // goto LABEL_105;
            }
            v116 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v118 = env;
            if (self.findStatic == 0) {
                v103 = NativeSupport.raw(a1);
                // goto LABEL_136;
            }
            v403 = NativeSupport.raw(a1, "a");
            v102.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (Pl.class == 0) {
                // label LABEL_339:
                NativeSupport.exceptionOccurred();
                // label LABEL_428:
                // goto LABEL_363;
            }
            v124 = env;
            v125 = NativeSupport.raw(a1, 3, Class.class, 0, v403, v116);
            v124 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            v130 = env;
            if (Long.TYPE == 0) {
                v136 = NativeSupport.raw(a1);
                // goto LABEL_405;
            }
            v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v125[1] = v132;
            v125[2] = Long.TYPE;
            // label LABEL_134:
            // label LABEL_405:
            if ((v136 instanceof Pl) == 0) {
                // goto LABEL_417;
            }
            // label LABEL_139:
            if (((int)(NativeSupport.raw(24452, v418))) != 0) {
                // label LABEL_140:
                v139 = env;
                if (Object.class == 0) {
                    v157 = NativeSupport.raw(a1);
                    // label LABEL_343:
                    v86 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_362;
                    }
                    if ((NativeSupport.raw(a1, v157, Pl.class)) == 0) {
                        // goto LABEL_363;
                    }
                    // goto LABEL_345;
                }
                v140 = NativeSupport.raw(a1, 3, Object.class, 0);
                v140[0] = v136;
                // label LABEL_342:
                v157 = NativeSupport.exceptionOccurred();
                // goto LABEL_343;
                v146 = v142.method();
                v140[1] = v146;
                v147 = Long.class.method();
                v140[2] = v147;
                v151 = InternalUtil.invokeSpread();
                if (v151 != 0) {
                    Throw();
                } else {
                    v329 = env;
                    if (NullPointerException.class == 0) {
                        v157 = NativeSupport.raw(a1);
                        // goto LABEL_343;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_342;
                // goto LABEL_156;
            }
            if (Object.class == 0) {
                // goto LABEL_156;
            }
            if (lookup == 0) {
                // goto LABEL_156;
            }
            v153 = Object.lookup();
            // goto LABEL_156;
            v188 = env;
            if (Class.class == 0) {
                // goto LABEL_237;
            }
            v189 = NativeSupport.raw(a1, 3, Class.class, 0);
            v188 = env;
            // label LABEL_237:
            v154 = NativeSupport.raw(a1);
            // goto LABEL_157;
            NativeSupport.raw(a1, v189, 2, v192);
            if (methodType == 0) {
                // goto LABEL_156;
            }
            v196 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            // goto LABEL_156;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_156;
            }
            v198 = env;
            if (self.findStatic == 0) {
                v154 = NativeSupport.raw(a1);
                // goto LABEL_157;
            }
            v405 = NativeSupport.raw(a1, "a");
            v153.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_156:
                v154 = NativeSupport.exceptionOccurred();
                // label LABEL_157:
                v86 = env;
                if (Pl.class == 0) {
                    // goto LABEL_362;
                }
                v156 = NativeSupport.raw(a1, v154, Pl.class);
                // goto LABEL_159;
            }
            v204 = env;
            v205 = NativeSupport.raw(a1, 3, Class.class, 0, v405, v196);
            v204 = env;
            NativeSupport.raw(a1, v205, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_203:
                v216 = NativeSupport.exceptionOccurred();
                // goto LABEL_415;
            }
            v210 = env;
            if (Long.TYPE == 0) {
                v216 = NativeSupport.raw(a1);
                // goto LABEL_415;
            }
            v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v205[1] = v212;
            v205[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_203;
            }
            v215 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            v204 = env;
            v387 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
            v387[0] = v153;
            v388 = &aWd[1];
            v387[1] = v388;
            v387[2] = v215;
            v418 = InternalUtil.invokeMethodHandle();
            v418 = InternalUtil.spreadOf();
            v393 = NewGlobalRef(v418);
            v418 = sub_46EF4360ED20(a1, 24452, v393);
            // goto LABEL_140;
            // goto LABEL_203;
            v216 = NativeSupport.raw(a1);
            // label LABEL_415:
            if ((v216 instanceof Pl) != 0) {
                // goto LABEL_346;
            }
            // label LABEL_417:
            v341 = env;
            // goto LABEL_364;
            // goto LABEL_339;
            v124 = env;
            v377 = NativeSupport.raw(a1, 3, Object.class, 0, v125);
            v377[0] = v102;
            v378 = &aWd[1];
            v377[1] = v378;
            v377[2] = v135;
            v418 = InternalUtil.invokeMethodHandle();
            v418 = InternalUtil.spreadOf();
            v383 = NewGlobalRef(v418);
            v418 = sub_46EF4360ED20(a1, 24442, v383);
            // label LABEL_89:
            v88 = env;
            v89 = NativeSupport.raw(a1, 3, Object.class, 0, v30);
            v89[0] = v216;
            v95 = Long.valueOf();
            v89[1] = v95;
            v96 = Long.valueOf();
            v89[2] = v96;
            v100 = InternalUtil.invokeSpread();
            if (v100 != 0) {
                Throw();
            } else {
                v327 = env;
                if (NullPointerException.class == 0) {
                    v103 = NativeSupport.raw(a1);
                    // goto LABEL_136;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_105;
            // goto LABEL_135;
            // goto LABEL_134;
            v136 = NativeSupport.raw(a1);
            // goto LABEL_405;
        }
        v106 = GetPrimitiveArrayCritical(self, 0);
        v411 = *(v106 + 0x206946565130AA33);
        ReleasePrimitiveArrayCritical(self, v106, 2);
        if (((int)v411) != 0) {
            // goto LABEL_111;
        }
        if (self == 0) {
            v266 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_294:
                v285 = NativeSupport.exceptionOccurred();
                // label LABEL_295:
                v218 = env;
                if (Pl.class == 0) {
                    // goto LABEL_427;
                }
                if ((NativeSupport.raw(a1, v285, Pl.class)) == 0) {
                    if ((v285 instanceof Pl) == 0) {
                        // goto LABEL_363;
                    }
                    // label LABEL_345:
                    // label LABEL_346:
                    if (((int)(NativeSupport.raw(24456, v418))) == 0) {
                        v344 = Object.lookup();
                        return null;
                        v346 = new Class[3];
                        v346[0] = MethodHandles.Lookup.class;
                        v346[1] = String.class;
                        v346[2] = MethodType.class;
                        v353 = MethodType.methodType();
                        return null;
                        v344.findStatic();
                        return null;
                        v358 = new Class[3];
                        v358[0] = Object.class;
                        v358[1] = Long.TYPE;
                        v358[2] = Long.TYPE;
                        v367 = MethodType.methodType();
                        v369 = new Object[3];
                        v369[0] = v344;
                        v370 = &aWd[1];
                        v369[1] = v370;
                        v369[2] = v367;
                        v418 = InternalUtil.invokeMethodHandle();
                        v418 = InternalUtil.spreadOf();
                        v375 = NewGlobalRef(v418);
                        v418 = sub_46EF4360ED20(a1, 24456, v375);
                    }
                    v282 = new Object[3];
                    v282[0] = v285;
                    // label LABEL_349:
                    v335 = Long.valueOf();
                    v282[1] = v335;
                    v336 = Long.valueOf();
                    v282[2] = v336;
                    v340 = InternalUtil.invokeSpread();
                    if (v340 != 0) {
                        // goto LABEL_357;
                    }
                    // goto LABEL_358;
                }
                // label LABEL_138:
                // goto LABEL_139;
            }
        }
        if (ov.class == 0) {
            // goto LABEL_294;
        }
        if (self.X == 0) {
            // goto LABEL_294;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v412 = v412;
        if (Rb.class == 0) {
            // goto LABEL_294;
        }
        if (self.oH == 0) {
            // goto LABEL_294;
        }
        if (v412 == 0) {
            // goto LABEL_332;
        }
        v413 = v412.oH();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (self.ms == 0) {
            // goto LABEL_294;
        }
        if (v412 == 0) {
            // goto LABEL_332;
        }
        v414 = v412.ms();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (self.zt == 0) {
            // goto LABEL_294;
        }
        if (v412 == 0) {
            // label LABEL_332:
            // goto LABEL_333;
        }
        v415 = v412.zt();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_333;
        }
        if (lz.class == 0) {
            // goto LABEL_294;
        }
        v259 = arg0[1] instanceof lz;
        if (v259 == 0) {
            // label LABEL_333:
            v266 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_294;
            // label LABEL_335:
            v285 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        if (CNQ.class == 0) {
            // goto LABEL_294;
        }
        if (CNQ.class == 0) {
            // goto LABEL_294;
        }
        v264 = env;
        if (CNQ.B == 0) {
            v285 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        v413 = NativeSupport.raw(a1, CNQ.class, CNQ.B, v413);
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (v285.X == 0) {
            // goto LABEL_332;
        }
        v285.X[(int)v412] = v413;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (self == 0) {
            v266 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
        }
        if (ov.class == 0) {
            // goto LABEL_294;
        }
        if (self.F == 0) {
            // goto LABEL_294;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v412 = v412;
        if (self == 0) {
            v266 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
        }
        if (self.X == 0) {
            // goto LABEL_294;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v414 = v412;
        if (self.X == 0) {
            // goto LABEL_332;
        }
        if ((((int)v414) >= self.X.length) || (((int)v414) < 0)) {
            v397 = env;
            if (ArrayIndexOutOfBoundsException.class != 0) {
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                v398 = NativeSupport.exceptionOccurred();
            } else {
                v398 = NativeSupport.raw(a1);
            }
            v218 = env;
            if ((NativeSupport.raw(a1, v398, Pl.class)) == 0) {
                v156 = v398 instanceof Pl;
                // label LABEL_159:
                if (v156 == 0) {
                    // goto LABEL_363;
                }
                // goto LABEL_345;
            }
            // goto LABEL_138;
            // label LABEL_427:
            NativeSupport.raw(a1);
            // goto LABEL_428;
        }
        v413 = (int)(((int)(self.X[0] >>> 32)) >>> 32);
        v413 = (self.X[0] == 0) + 1;
        if (self.F == 0) {
            // goto LABEL_358;
        }
        if ((((int)v412) >= self.F.length) || (((int)v412) < 0)) {
            // goto LABEL_3;
        }
        NativeSupport.setByteArrayRegion(self.F, (int)v412, 1, v413);
        // label LABEL_111:
        if (self == 0) {
            v277 = env;
            if (NullPointerException.class == 0) {
                v278 = NativeSupport.raw(a1);
                // goto LABEL_286;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
        }
        // label LABEL_285:
        v278 = NativeSupport.exceptionOccurred();
        // label LABEL_286:
        v86 = env;
        if (Pl.class == 0) {
            // goto LABEL_362;
        }
        if ((NativeSupport.raw(a1, v278, Pl.class)) == 0) {
            // goto LABEL_363;
        }
        if (((int)(NativeSupport.raw(24458, v418))) == 0) {
            v289 = Object.lookup();
            return null;
            v291 = new Class[3];
            v291[0] = MethodHandles.Lookup.class;
            v291[1] = String.class;
            v291[2] = MethodType.class;
            v298 = MethodType.methodType();
            return null;
            v289.findStatic();
            return null;
            v303 = new Class[3];
            v303[0] = Object.class;
            v303[1] = Long.TYPE;
            v303[2] = Long.TYPE;
            v312 = MethodType.methodType();
            v314 = new Object[3];
            v314[0] = v289;
            v315 = &aWd[1];
            v314[1] = v315;
            v314[2] = v312;
            v418 = InternalUtil.invokeMethodHandle();
            v418 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v418);
            v418 = sub_46EF4360ED20(a1, 24458, v320);
        }
        v282 = new Object[3];
        v282[0] = v278;
        // goto LABEL_349;
        v412 = v412;
        // label LABEL_42:
        if (v278 == 0) {
            // goto LABEL_164;
        }
        if ((((int)v412) >= v278.length) || (((int)v412) < 0)) {
            // label LABEL_164:
            v162 = env;
            if (ArrayIndexOutOfBoundsException.class != 0) {
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                v163 = NativeSupport.exceptionOccurred();
            } else {
                v163 = NativeSupport.raw(a1);
            }
            v86 = env;
            if ((NativeSupport.raw(a1, v163, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(24459, v418))) == 0) {
                    v221 = Object.lookup();
                    return null;
                    v223 = new Class[3];
                    v223[0] = MethodHandles.Lookup.class;
                    v223[1] = String.class;
                    v223[2] = MethodType.class;
                    v230 = MethodType.methodType();
                    return null;
                    v221.findStatic();
                    return null;
                    v235 = new Class[3];
                    v235[0] = Object.class;
                    v235[1] = Long.TYPE;
                    v235[2] = Long.TYPE;
                    v244 = MethodType.methodType();
                    v246 = new Object[3];
                    v246[0] = v221;
                    v247 = &aWd[1];
                    v246[1] = v247;
                    v246[2] = v244;
                    v418 = InternalUtil.invokeMethodHandle();
                    v418 = InternalUtil.spreadOf();
                    v252 = NewGlobalRef(v418);
                    v418 = sub_46EF4360ED20(a1, 24459, v252);
                }
                v167 = new Object[3];
                v167[0] = v163;
                v172 = Long.valueOf();
                v167[1] = v172;
                v173 = Long.valueOf();
                v167[2] = v173;
                v177 = InternalUtil.invokeSpread();
                if (v177 == 0) {
                    // goto LABEL_180;
                }
                // label LABEL_357:
                v341 = env;
                // label LABEL_364:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_363:
            v341 = env;
            // goto LABEL_364;
            // label LABEL_362:
            NativeSupport.raw(a1);
            // goto LABEL_363;
        }
        v45 = GetPrimitiveArrayCritical(v278, 0);
        v411 = *(v45 + 0x206946565130AA33);
        ReleasePrimitiveArrayCritical(v278, v45, 2);
        v412 = 1;
        if (((int)v411) == 1) {
            v412 = v412;
            if (self.X != 0) {
                if ((((int)v412) < self.X.length) && (((int)v412) >= 0)) {
                    return null;
                }
                // label LABEL_329:
                // label LABEL_360:
                return null;
            }
            // label LABEL_180:
            // goto LABEL_329;
        }
    }

    // native EA: 0x46ef3e5e87c0  (([Ljava/lang/Object;)La/i9;)
    // lift confidence: low
    private i9 q(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x3, ExceptionCheck x247, ExceptionClear x31, ExceptionOccurred x79, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x54, IsInstanceOf x36, NewGlobalRef x24, NewObjectArray x96, NewStringUTF x48, SetObjectArrayElement x288, Throw x7, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3e5f7410  (([Ljava/lang/Object;)[Z)
    // lift confidence: low
    private static boolean[] Z(Object[] arg0) {
            byte v12;
            int v15;
            byte v19;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v42;
            long v48;
            long v49;
            long v53;
            int v55;
            long v60;
            long v61;
            long v64;
            long v66;
            long v71;
            long v72;
            long v76;
            long v79;
            long v81;
            long v84;
            long v90;
            long v93;
            long v99;
            long v102;
            long v104;
            long v105;
            long v110;
            long v112;
            long v114;
            long v115;
            long v117;
            long v123;
            long v127;
            long v134;
            long v137;
            long v143;
            long v147;
            long v149;
            long v155;
            long v159;
            long v160;
            long v166;
            long v167;
            long v171;
            long v173;
            long v174;
            long v176;
            long v183;
            long v185;
            long v191;
            long v192;
            long v197;
            long v199;
            long v202;
            long v203;
            long v207;
            long v212;
            long v213;
            long v217;
            long v218;
            long v221;
            long v223;
            long v230;
            long v235;
            long v244;
            long v246;
            long v247;
            long v252;
            long v254;
            long v262;
            long v267;
            long v268;
            long v272;
            long v277;
            long v286;
            long v287;
            long v289;
            long v291;
            long v298;
            long v303;
            long v312;
            long v314;
            long v315;
            long v320;
            long v322;
            long v323;
            long v328;
            long v332;
            long v334;
            long v341;
            long v346;
            long v356;
            long v358;
            long v364;
            long v368;
            long v370;
            long v377;
            long v382;
            long v391;
            long v393;
            long v394;
            long v399;
            long v404;
            long v413;
            long v415;
            long v416;
            long v419;

        if (arg0 == 0) {
            // label LABEL_264:
            // goto LABEL_265;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_265;
        }
        if ((arg0[2] instanceof wX) == 0) {
            // label LABEL_268:
            // goto LABEL_269;
        }
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v12 = arg0[4] instanceof Boolean;
        if (v12 == 0) {
            // goto LABEL_73;
        }
        if (arg0[4] == 0) {
            // goto LABEL_264;
        }
        v15 = (int)(arg0[4].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_264;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        v19 = arg0[0] instanceof Long;
        if (v19 == 0) {
            // label LABEL_73:
            // label LABEL_269:
            // label LABEL_265:
            // goto LABEL_266;
        }
        if (arg0[0] == 0) {
            // goto LABEL_264;
        }
        v21 = arg0[0].longValue();
        v25 = ov.a ^ v21;
        if (((int)(NativeSupport.raw(24462, v413))) == 0) {
            v79 = Object.lookup();
            return null;
            v81 = new Class[3];
            v84 = env;
            NativeSupport.raw(a1, v81, 0, MethodHandles.Lookup.class);
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v90 = MethodType.methodType();
            v415 = v79.findStatic();
            return null;
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v79;
            v105 = &aWd[1];
            v104[1] = v105;
            v104[2] = v102;
            v413 = InternalUtil.invokeMethodHandle();
            v413 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v413);
            v413 = sub_46EF4360ED20(a1, 24462, v110);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            v112 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_105;
            // label LABEL_132:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        if (((int)(NativeSupport.raw(24463, v413))) != 0) {
            // goto LABEL_38;
        }
        if (Object.class == 0) {
            // goto LABEL_105;
        }
        if (lookup == 0) {
            // goto LABEL_105;
        }
        v114 = Object.lookup();
        // goto LABEL_105;
        v41 = env;
        if (Class.class == 0) {
            // goto LABEL_133;
        }
        v117 = NativeSupport.raw(a1, 3, Class.class, 0);
        v41 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
        v41 = env;
        if (String.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v117, 1, String.class);
        v41 = env;
        if (MethodType.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v117, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_105;
        }
        v123 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (ov.class == 0) {
            // goto LABEL_105;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_105;
        }
        v127 = env;
        if (self.findStatic == 0) {
            v115 = NativeSupport.raw(a1);
            // label LABEL_134:
            v64 = env;
            if (Pl.class == 0) {
                // goto LABEL_375;
            }
            if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                // goto LABEL_376;
            }
            if (((int)(NativeSupport.raw(24464, v413))) != 0) {
                // label LABEL_137:
                v159 = env;
                v160 = NativeSupport.raw(a1, 3, Object.class, 0);
                v160[0] = v115;
                v166 = Long.valueOf();
                v160[1] = v166;
                v167 = Long.valueOf();
                v160[2] = v167;
                v171 = InternalUtil.invokeSpread();
                if (v171 != 0) {
                    Throw();
                } else {
                    v254 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_227;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_153:
                v174 = NativeSupport.exceptionOccurred();
                // label LABEL_174:
                v64 = env;
                if (Pl.class == 0) {
                    // goto LABEL_375;
                }
                if ((NativeSupport.raw(a1, v174, Pl.class)) == 0) {
                    // goto LABEL_376;
                }
                // goto LABEL_177;
                // label LABEL_173:
                v174 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            if (Object.class == 0) {
                // goto LABEL_153;
            }
            if (lookup == 0) {
                // goto LABEL_153;
            }
            v173 = Object.lookup();
            // goto LABEL_153;
            v159 = env;
            if (Class.class == 0) {
                // goto LABEL_173;
            }
            v176 = NativeSupport.raw(a1, 3, Class.class, 0);
            v159 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_173;
            }
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v159 = env;
            if (String.class == 0) {
                // goto LABEL_173;
            }
            NativeSupport.raw(a1, v176, 1, String.class);
            v159 = env;
            if (MethodType.class == 0) {
                // goto LABEL_173;
            }
            NativeSupport.raw(a1, v176, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_153;
            }
            v183 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            // goto LABEL_153;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_153;
            }
            v185 = env;
            if (self.findStatic == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            v404 = NativeSupport.raw(a1, "a");
            v173.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_376;
            }
            v191 = env;
            v192 = NativeSupport.raw(a1, 3, Class.class, 0, v404, v183, MethodHandles.Lookup.class);
            v191 = env;
            NativeSupport.raw(a1, v192, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_172;
            }
            v197 = env;
            if (Long.TYPE == 0) {
                v203 = NativeSupport.raw(a1);
                // goto LABEL_308;
            }
            v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v192[1] = v199;
            v192[2] = Long.TYPE;
            // label LABEL_172:
            // label LABEL_308:
            if ((v203 instanceof Pl) == 0) {
                v218 = env;
                // goto LABEL_377;
            }
            // label LABEL_177:
            if (((int)(NativeSupport.raw(24465, v413))) == 0) {
                v221 = Object.lookup();
                return null;
                v223 = new Class[3];
                v223[0] = MethodHandles.Lookup.class;
                v223[1] = String.class;
                v223[2] = MethodType.class;
                v230 = MethodType.methodType();
                return null;
                v221.findStatic();
                return null;
                v235 = new Class[3];
                v235[0] = Object.class;
                v235[1] = Long.TYPE;
                v235[2] = Long.TYPE;
                v244 = MethodType.methodType();
                v246 = new Object[3];
                v246[0] = v221;
                v247 = &aWd[1];
                v246[1] = v247;
                v246[2] = v244;
                v413 = InternalUtil.invokeMethodHandle();
                v413 = InternalUtil.spreadOf();
                v252 = NewGlobalRef(v413);
                v413 = sub_46EF4360ED20(a1, 24465, v252);
            }
            v207 = new Object[3];
            v207[0] = v203;
            v212 = Long.valueOf();
            v207[1] = v212;
            v213 = Long.valueOf();
            v207[2] = v213;
            v217 = InternalUtil.invokeSpread();
            if (v217 != 0) {
                // label LABEL_188:
                v218 = env;
                // label LABEL_377:
                NativeSupport.raw(a1);
                return null;
            }
            // goto LABEL_264;
            v191 = env;
            v322 = NativeSupport.raw(a1, 3, Object.class, 0, v192);
            v322[0] = v173;
            v323 = &aWd[1];
            v322[1] = v323;
            v322[2] = v202;
            v413 = InternalUtil.invokeMethodHandle();
            v413 = InternalUtil.spreadOf();
            v328 = NewGlobalRef(v413);
            v413 = sub_46EF4360ED20(a1, 24464, v328);
            // goto LABEL_137;
            // goto LABEL_172;
            v203 = NativeSupport.raw(a1);
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, "a");
        v416 = v114.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Boolean.class == 0) {
            // goto LABEL_105;
        }
        v112 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_132;
        }
        v419 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v41 = env;
        if (Class.class == 0) {
            // goto LABEL_133;
        }
        v134 = NativeSupport.raw(a1, 4, Class.class, 0);
        v41 = env;
        if (Object.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v134, 0, Object.class);
        v137 = env;
        NativeSupport.raw(a1, v134, 1, Object.class);
        if (Long.class == 0) {
            // label LABEL_105:
            v115 = NativeSupport.exceptionOccurred();
            // goto LABEL_134;
        }
        v112 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_132;
        }
        v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v134[2] = v143;
        v134[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        v147 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v41 = env;
        if (Object.class == 0) {
            // goto LABEL_133;
        }
        v149 = NativeSupport.raw(a1, 3, Object.class, 0, v134, v123);
        v149[0] = v114;
        v149[1] = "\u00e0";
        v149[2] = v147;
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_105;
        }
        v413 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_105;
        }
        v413 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v155 = NewGlobalRef(v413);
        v413 = sub_46EF4360ED20(a1, 24463, v155);
        // label LABEL_38:
        v41 = env;
        if (Object.class == 0) {
            // label LABEL_133:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        v42 = NativeSupport.raw(a1, 4, Object.class, 0, v27);
        v42[0] = v217;
        v42[1] = 0xE4251567443B6E7F;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v48 = Long.valueOf();
        v42[2] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v49 = Long.valueOf();
        v42[3] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v53 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Boolean.class == 0) {
            // goto LABEL_105;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_105;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v55 = (int)(v53.booleanValue());
        if (v37 != 0) {
            // goto LABEL_52;
        }
        if (((int)((int)(v53.booleanValue()))) != 0) {
            v254 = env;
            return null;
            // goto LABEL_153;
            // label LABEL_227:
            v174 = NativeSupport.raw(a1);
            // goto LABEL_174;
            // goto LABEL_153;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof il) == 0) {
            // goto LABEL_268;
        }
        if (((int)(NativeSupport.raw(24466, v413))) == 0) {
            v332 = Object.lookup();
            return null;
            v334 = new Class[3];
            v334[0] = MethodHandles.Lookup.class;
            v334[1] = String.class;
            v334[2] = MethodType.class;
            v341 = MethodType.methodType();
            return null;
            v415 = v332.findStatic();
            return null;
            v346 = new Class[4];
            v346[0] = Object.class;
            v346[1] = Object.class;
            v346[2] = Long.TYPE;
            v346[3] = Long.TYPE;
            v356 = MethodType.methodType();
            v358 = new Object[3];
            v358[0] = v332;
            v358[1] = "\u00e0";
            v358[2] = v356;
            v413 = InternalUtil.invokeMethodHandle();
            v413 = InternalUtil.spreadOf();
            v364 = NewGlobalRef(v413);
            v413 = sub_46EF4360ED20(a1, 24466, v364);
        }
        v262 = new Object[4];
        v262[0] = arg0[1];
        v262[1] = arg0[2];
        v267 = Long.valueOf();
        v262[2] = v267;
        v268 = Long.valueOf();
        v262[3] = v268;
        v272 = InternalUtil.invokeSpread();
        return null;
        v277 = Long.valueOf(v25 ^ 0x60C4DF55D4DE);
        // [invalid target] v25 ^ 0x60C4DF55D4DE[0] = /*value unresolved*/ null;
        if (v272 == 0) {
            // goto LABEL_264;
        }
        v272[0] = /*value unresolved*/ null;
        if (((int)(DX.O(v272))) != 0) {
            v286 = env;
            if (ov.D == 0) {
                v287 = NativeSupport.raw(a1);
                // label LABEL_341:
                v64 = env;
                if ((NativeSupport.raw(a1, v287, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(24469, v413))) == 0) {
                        v368 = Object.lookup();
                        return null;
                        v370 = new Class[3];
                        v370[0] = MethodHandles.Lookup.class;
                        v370[1] = String.class;
                        v370[2] = MethodType.class;
                        v377 = MethodType.methodType();
                        return null;
                        v368.findStatic();
                        return null;
                        v382 = new Class[3];
                        v382[0] = Object.class;
                        v382[1] = Long.TYPE;
                        v382[2] = Long.TYPE;
                        v391 = MethodType.methodType();
                        v393 = new Object[3];
                        v393[0] = v368;
                        v394 = &aWd[1];
                        v393[1] = v394;
                        v393[2] = v391;
                        v413 = InternalUtil.invokeMethodHandle();
                        v413 = InternalUtil.spreadOf();
                        v399 = NewGlobalRef(v413);
                        v413 = sub_46EF4360ED20(a1, 24469, v399);
                    }
                    v66 = new Object[3];
                    v66[0] = v287;
                    // goto LABEL_63;
                }
                // label LABEL_376:
                v218 = env;
                // goto LABEL_377;
                // label LABEL_375:
                NativeSupport.raw(a1);
                // goto LABEL_376;
            }
            return null;
            v287 = NativeSupport.exceptionOccurred();
            // goto LABEL_341;
        }
        // label LABEL_52:
        if (v15 == 0) {
            return null;
        }
        if (ov.class == 0) {
            // goto LABEL_57;
        }
        if (ov.class == 0) {
            // goto LABEL_57;
        }
        v60 = env;
        // label LABEL_57:
        v61 = NativeSupport.exceptionOccurred();
        // goto LABEL_58;
        v61 = NativeSupport.raw(a1);
        // label LABEL_58:
        v64 = env;
        if (Pl.class == 0) {
            // goto LABEL_375;
        }
        if ((NativeSupport.raw(a1, v61, Pl.class)) == 0) {
            // goto LABEL_376;
        }
        if (((int)(NativeSupport.raw(24470, v413))) == 0) {
            v289 = Object.lookup();
            return null;
            v291 = new Class[3];
            v291[0] = MethodHandles.Lookup.class;
            v291[1] = String.class;
            v291[2] = MethodType.class;
            v298 = MethodType.methodType();
            return null;
            v289.findStatic();
            return null;
            v303 = new Class[3];
            v303[0] = Object.class;
            v303[1] = Long.TYPE;
            v303[2] = Long.TYPE;
            v312 = MethodType.methodType();
            v314 = new Object[3];
            v314[0] = v289;
            v315 = &aWd[1];
            v314[1] = v315;
            v314[2] = v312;
            v413 = InternalUtil.invokeMethodHandle();
            v413 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v413);
            v413 = sub_46EF4360ED20(a1, 24470, v320);
        }
        v66 = new Object[3];
        v66[0] = v61;
        // label LABEL_63:
        v71 = Long.valueOf();
        v66[1] = v71;
        v72 = Long.valueOf();
        v66[2] = v72;
        v76 = InternalUtil.invokeSpread();
        if (v76 == 0) {
            // label LABEL_266:
            return null;
        }
        // goto LABEL_188;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e5fbd50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e5fbd60  ((JJ)I)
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
        if (ov.class == 0) {
            // goto LABEL_138;
        }
        if (ov.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ov.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ov.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ov.c[0] != 0) {
            // goto LABEL_7;
        }
        if (ov.class == 0) {
            // goto LABEL_138;
        }
        if (ov.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ov.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ov.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ov.b[0] != 0) && ((ov.b[0] instanceof String) != 0)) {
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
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ov.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ov.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ov.b[0].toCharArray();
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
                        if (ov.class == 0) {
                            break;
                        }
                        if (ov.c == 0) {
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
                        if (ov.c == 0) {
                            // goto LABEL_135;
                        }
                        ov.c[(int)v6] = v50;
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

    // native EA: 0x46ef3e5fcc20  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x212, GetStaticObjectField x7, NewGlobalRef x101, NewString x101, SetObjectArrayElement x104, ThrowNew x4
        return;
    }

    // native EA: 0x46ef3e607370  ((JJ)Ljava/lang/Class;)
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

        v53 = ov.a(arg0);
        v54 = v53;
        if (ov.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ov.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ov.b[0] == 0) || (v15 = ov.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ov.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ov.class == 0) {
            // goto LABEL_41;
        }
        if (ov.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ov.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ov.class, ov.c);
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
        if (ov.class == 0) {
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
        if (ov.class == 0) {
            // goto LABEL_41;
        }
        if (ov.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ov.class, ov.b);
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

    // native EA: 0x46ef3e607b50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e607fd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ov.class == 0) {
            // goto LABEL_4;
        }
        if (ov.a == 0) {
            // goto LABEL_4;
        }
        v30 = ov.a(arg0);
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
                if (ov.class == 0) {
                    // goto LABEL_4;
                }
                if (ov.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ov.b(v30);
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

    // native EA: 0x46ef3e6083b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ov.class == 0) {
            // goto LABEL_4;
        }
        if (ov.a == 0) {
            // goto LABEL_4;
        }
        v150 = ov.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ov.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ov.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ov.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ov.b[0] != 0) {
            v16 = ov.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ov.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ov.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ov.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ov.c[0] != 0) {
                        v150 = ov.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ov.c[0] != 0) {
                            v150 = ov.c[0].substring(v151);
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
                            if (ov.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ov.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ov.b(v150);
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
                            if (ov.c[0] != 0) {
                                v150 = ov.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ov.c[0] != 0) {
                                    v150 = ov.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ov.c[0] != 0) {
                                        v150 = ov.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ov.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ov.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ov.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ov.b == 0) {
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
                                                if (ov.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ov.b[(int)v151] = v124;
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
                                                        if (ov.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ov.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ov.b(v150);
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
                                            if (ov.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ov.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(24574, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 24574, v94);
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
                                                if (((int)(NativeSupport.raw(24575, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 24575, v148);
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
                                            if (ov.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ov.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ov.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ov.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ov.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ov.b(&0x9611D46278C1);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ov.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ov.class == 0) {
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
        v108 = ov.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ov.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ov.b[0].getKey();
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

    // native EA: 0x46ef3e60a3c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e60ab40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ov.class == 0) {
            // goto LABEL_4;
        }
        if (ov.a == 0) {
            // goto LABEL_4;
        }
        v37 = ov.a(arg0);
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
                if (ov.class == 0) {
                    // goto LABEL_4;
                }
                if (ov.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ov.b(v37);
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

    // native EA: 0x46ef3e60afa0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ov.class == 0) {
            // goto LABEL_4;
        }
        if (ov.a == 0) {
            // goto LABEL_4;
        }
        v315 = ov.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ov.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ov.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ov.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ov.b[0] == 0) || (v16 = ov.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ov.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ov.b[0] != 0) {
                v315 = ov.b[0].getKey();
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
        if (ov.class == 0) {
            // goto LABEL_4;
        }
        if (ov.b == 0) {
            // goto LABEL_4;
        }
        v315 = ov.b(v315);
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
                if (ov.class == 0) {
                    // goto LABEL_4;
                }
                if (ov.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ov.b(v315);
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
        if (ov.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ov.a == 0) {
                // goto LABEL_4;
            }
            v315 = ov.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(24576, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 24576, v105);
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
                v315 = ov.b(&0x9611D46278C1);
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
                            if (ov.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ov.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ov.b(v315);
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
                        if (ov.b == 0) {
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
                        if (ov.b == 0) {
                            // goto LABEL_289;
                        }
                        ov.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(24577, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 24577, v172);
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
                        if (((int)(NativeSupport.raw(24578, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 24578, v197);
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
                        if (ov.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ov.b[0].getName();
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
                        if (ov.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ov.b[0].getName();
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
                                if (((int)(NativeSupport.raw(24579, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 24579, v223);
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
                        if (ov.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ov.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ov.b(&0x9611D46278C1);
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
            if (ov.class == 0) {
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

    // native EA: 0x46ef3e60e4c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 222) {
            if ((((int)v138) != 67) && (((int)v138) != 88)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 245) || (((int)v138) == 223)) {
            // label LABEL_11:
            if (ov.class == 0) {
                // goto LABEL_22;
            }
            if (ov.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (ov.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, ov.class, ov.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (ov.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, ov.class, ov.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (ov.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, ov.class, ov.a, arg4);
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
                        case 67:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 245:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 88:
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
        if (ov.class == 0) {
            // goto LABEL_22;
        }
        if (ov.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, ov.class, ov.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (ov.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, ov.class, ov.b);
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
        if (ov.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, ov.class, ov.a, arg4);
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
                                if (v138 == 68) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 224) {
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
        if (((int)(NativeSupport.raw(24616, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 24616, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(24618, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 24618, v110);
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
        if (((int)(NativeSupport.raw(24620, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 24620, v113);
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

    // native EA: 0x46ef3e6102e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ov.a(arg0);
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

    // native EA: 0x46ef3e610960  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ov.class == 0) {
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
        if (ov.class == 0) {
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
        if (((int)(NativeSupport.raw(24580, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 24580, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(24581, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 24581, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(24582, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 24582, v79);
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
            super.<init>(v86, ov.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e611b10  (()V)
    // lift confidence: low
    private static void _9b60b1b9a35c0faeb2609cd32fff6cdc() {
            long v22;
            long v27;
            long v31;
            long v33;
            int v36;
            long v40;
            long v42;
            long v43;
            long v45;
            int v47;
            int v50;
            long v57;
            long v62;
            long v64;
            long v71;
            long v72;
            long v74;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            int v96;
            int v102;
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
            long v145;
            int v154;
            long v155;
            long v157;
            long v161;
            long v162;
            long v164;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            int v185;
            long v186;
            long v188;
            long v194;
            long v200;
            long v205;
            long v209;
            long v213;
            long v214;
            long v216;
            long v218;
            long v225;
            long v230;
            long v238;
            long v240;
            long v246;
            long v248;
            long v253;
            long v254;
            long v257;
            long v259;
            long v261;
            long v268;
            long v273;
            long v281;
            long v283;
            long v287;
            long v289;
            long v294;
            long v295;
            long v298;
            long v300;
            long v302;
            long v309;
            long v314;
            long v322;
            long v324;
            long v328;
            long v330;
            long v335;
            long v336;
            long v339;
            long v341;
            long v343;
            long v350;
            long v355;
            long v363;
            long v365;
            long v369;
            long v371;
            long v376;
            long v377;
            long v380;
            long v382;
            long v384;
            long v391;
            long v396;
            long v404;
            long v406;
            long v410;
            long v412;
            long v417;
            long v418;
            long v421;
            long v423;
            long v425;
            long v432;
            long v437;
            long v445;
            long v447;
            long v451;
            long v453;
            long v458;
            long v459;
            long v463;
            long v467;
            long v472;
            long v477;
            long v484;
            int v493;
            Object[] v511 = new Object[4];
            Object[] v512 = new Object[4];
            Object[] v513 = new Object[4];
            Object[] v514 = new Object[4];
            Object[] v516 = new Object[2];
            Object[] v518 = new Object[2];
            int v522;
            long v549;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v556;
            long v558;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v582;

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v579 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v579 == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_224:
            // goto LABEL_4;
        }
        v579 = v579.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ml == 0) {
            // goto LABEL_4;
        }
        v579 = odd.ml(v579);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ov.class == 0) {
            // goto LABEL_4;
        }
        if (ov.a == 0) {
            // goto LABEL_4;
        }
        ov.a = v579;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v556 = ov.a ^ 0x56053C242897;
        v579 = (int)(((ov.a ^ 0x56053C242897) >> 32) >>> 32);
        v579 = 101;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v579 = new Object[(int)v579];
        if (v579 == 0) {
            // goto LABEL_4;
        }
        if (ov.b == 0) {
            // goto LABEL_4;
        }
        ov.b = v579;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v579 = 101;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v579 = new String[(int)v579];
        if (v579 == 0) {
            // goto LABEL_4;
        }
        if (ov.c == 0) {
            // goto LABEL_4;
        }
        ov.c = v579;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ov.a == 0) {
            // goto LABEL_4;
        }
        ov.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(24585, v549))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v549 = v40.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v42 = NewGlobalRef(v549);
            v22 = sub_46EF4360ED20(a1, 24585, v42);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v579 = Cipher.getInstance(v22);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v580 = (int)(((int)(v579 >>> 32)) >>> 32);
        v580 = 2;
        if (((int)(NativeSupport.raw(24586, v550))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v550 = v43.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v45 = NewGlobalRef(v550);
            v27 = sub_46EF4360ED20(a1, 24586, v45);
        }
        v581.m256i_i64[0] = v27;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v581.m256i_i64[0] = SecretKeyFactory.getInstance(v581);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v581.m256i_i32[2] = 8;
        v31 = new byte[8];
        v581.m256i_i64[1] = v31;
        if (v31 == 0) {
            // goto LABEL_4;
        }
        v581.m256i_i64[2] = v31;
        v581.m256i_i32[6] = 0;
        v33 = HIBYTE(ov.a);
        v582 = (int)(((int)(v33 >>> 32)) >>> 32);
        v582 = (byte)v33;
        if ((v581.m256i_i32[6] >= v31.length) || (v581.m256i_i32[6] < 0)) {
            if (ArrayIndexOutOfBoundsException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_224;
        }
        NativeSupport.setByteArrayRegion(v31, v581.m256i_u32[6], 1, v582);
        do {
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v581.m256i_i32[6] = 1;
            v582 = (int)((byte)(((long)(v556 << 8)) >> 56));
            if (v581.m256i_i64[1] == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_224;
            }
            v50 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v50) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_224;
            }
            NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v582);
            if (0 < 0xFF) {
                v47 = 0 + 1;
            } else {
                v522 = *v581.m256i_i8;
                *v581.m256i_i8 = v522;
            }
            v581.m256i_i32[4] = ++v36;
            v581.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v581.m256i_i64[2] = new DESKeySpec();
        if (v581.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v581.m256i_u64[2]) = *(v581.m256i_u64[1]);
        v581.m256i_i64[1] = v581.m256i_i64[3];
        v581.m256i_i64[2] = v581.m256i_i64[3];
        v581.m256i_i64[3] = v581.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v581.m256i_i64[2] == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_224;
        }
        super.<init>(v581.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v581.m256i_i64[0] == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_224;
        }
        v581.m256i_i64[0] = v581.m256i_i64[0].generateSecret(v581.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v57 = new IvParameterSpec();
        v581.m256i_i64[1] = v57;
        if (v57 == 0) {
            // goto LABEL_4;
        }
        v581.m256i_i64[2] = v57;
        v581.m256i_i32[6] = 8;
        v581.m256i_i64[3] = new byte[8];
        if (v581.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v581.m256i_i64[2] == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_224;
        }
        super.<init>(v581.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v579 == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_224;
        }
        v579.init(v580);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v579 = 4;
        v62 = new long[4];
        if (v62 == 0) {
            // goto LABEL_4;
        }
        v579 = 0;
        if (((int)(NativeSupport.raw(24588, v551))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v186 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v551 = v186.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v188 = NewGlobalRef(v551);
            v64 = sub_46EF4360ED20(a1, 24588, v188);
        }
        v579 = sub_46EF4360F510(a1, v64);
        v580 = 0;
        v581.m256i_i32[0] = 8;
        // label LABEL_91:
        if (v64 == 0) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v579 = v64.substring(v580);
        if (((int)(NativeSupport.raw(24589, v552))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v72 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v552 = v72.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v74 = NewGlobalRef(v552);
            v71 = sub_46EF4360ED20(a1, 24589, v74);
        }
        if (v579 == 0) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v579 = v579.getBytes(v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v580 = 0;
        v581.m256i_i64[0] = v579;
        v581.m256i_i32[2] = 0;
        if (v579 == 0) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        if ((v581.m256i_i32[2] >= v579.length) || (v581.m256i_i32[2] < 0)) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v78 = GetPrimitiveArrayCritical(v579, 0);
        v581.m256i_i32[0] = *(v78 + v581.m256i_i32[2]);
        ReleasePrimitiveArrayCritical(v579, v78, 2);
        v581.m256i_i64[0] = ((long)v581.m256i_u32[0]) << 56;
        v581.m256i_i64[1] = v579;
        v581.m256i_i32[4] = 1;
        if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v80 = GetPrimitiveArrayCritical(v579, 0);
        v581.m256i_i32[2] = *(v80 + v581.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v579, v80, 2);
        v581.m256i_i64[2] = 2;
        v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 48;
        v581.m256i_i64[1] = v579;
        if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v82 = GetPrimitiveArrayCritical(v579, 0);
        v581.m256i_i32[2] = *(v82 + v581.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v579, v82, 2);
        v581.m256i_i64[2] = 3;
        v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 40;
        v581.m256i_i64[1] = v579;
        if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v84 = GetPrimitiveArrayCritical(v579, 0);
        v581.m256i_i32[2] = *(v84 + v581.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v579, v84, 2);
        v581.m256i_i64[2] = 4;
        v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 32;
        v581.m256i_i64[1] = v579;
        if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v86 = GetPrimitiveArrayCritical(v579, 0);
        v581.m256i_i32[2] = *(v86 + v581.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v579, v86, 2);
        v581.m256i_i64[2] = 5;
        v581.m256i_i64[0] = (int)(v581.m256i_i32[2] << 24);
        v581.m256i_i64[1] = v579;
        if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v88 = GetPrimitiveArrayCritical(v579, 0);
        v581.m256i_i32[2] = *(v88 + v581.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v579, v88, 2);
        v581.m256i_i64[2] = 6;
        v581.m256i_i64[0] = v581.m256i_u8[8] << 16;
        v581.m256i_i64[1] = v579;
        if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v90 = GetPrimitiveArrayCritical(v579, 0);
        v581.m256i_i32[2] = *(v90 + v581.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v579, v90, 2);
        v581.m256i_i64[2] = 7;
        v581.m256i_i64[0] = (int)(v581.m256i_i16[4] << 8);
        v581.m256i_i64[1] = v579;
        if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
            // goto LABEL_623;
            // goto LABEL_4;
        }
        v92 = GetPrimitiveArrayCritical(v579, 0);
        v581.m256i_i32[2] = *(v92 + v581.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v579, v92, 2);
        v581.m256i_i64[0] = v581.m256i_u8[8];
        v581.m256i_i64[1] = 0xFFFFFFFF;
        *(v581.m256i_u64[1]) = *v581.m256i_i8;
        v581.m256i_i64[0] = v581.m256i_i64[2];
        v581.m256i_i32[2] = 8;
        v94 = new byte[8];
        v581.m256i_i64[1] = v94;
        if (v94 == 0) {
            // goto LABEL_4;
        }
        v96 = 0 + 1;
        do {
            v576 = 8;
            v577 = v579;
            v581.m256i_i64[2] = v94;
            v581.m256i_i32[6] = 0;
            v582 = (int)(SHIBYTE(v581.m256i_u64[1]));
            if ((v581.m256i_i32[6] >= v94.length) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            NativeSupport.setByteArrayRegion(v94, v581.m256i_u32[6], 1, v582);
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v581.m256i_i32[6] = 1;
            v582 = (int)(SBYTE6(v581.m256i_u64[1]));
            v108 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v108) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v582);
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v581.m256i_i32[6] = 2;
            v582 = (int)(SBYTE5(v581.m256i_u64[1]));
            v110 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v110) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v582);
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v581.m256i_i32[6] = 3;
            v112 = (int)(v581.m256i_u64[1] >>> 32);
            v112 = SBYTE4(v581.m256i_u64[1]);
            v113 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v113) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v112);
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v581.m256i_i32[6] = 4;
            v115 = v581.m256i_u64[1] >> 24;
            v115 = SBYTE3(v581.m256i_u64[1]);
            v116 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v116) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v115);
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v581.m256i_i32[6] = 5;
            v118 = v581.m256i_u64[1] >> 16;
            v118 = SBYTE2(v581.m256i_u64[1]);
            v119 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v119) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v118);
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v581.m256i_i32[6] = 6;
            v121 = v581.m256i_u64[1] >> 8;
            v121 = SBYTE1(v581.m256i_u64[1]);
            v122 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v122) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v121);
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v581.m256i_i32[6] = 7;
            v582 = (int)(((int)(v581.m256i_u64[1] >>> 32)) >>> 32);
            v582 = (byte)v581.m256i_u64[1];
            v124 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v124) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v582);
            v581.m256i_i64[1] = v579;
            v581.m256i_i64[2] = v581.m256i_i64[1];
            if (Cipher.class == 0) {
                break;
            }
            if (self.doFinal == 0) {
                break;
            }
            if (v581.m256i_i64[1] == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v581.m256i_i64[1] = v581.m256i_i64[1].doFinal(v581.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                break;
            }
            v581.m256i_i32[4] = 0;
            if (v581.m256i_i64[1] == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v128 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[4] >= v128) || (v581.m256i_i32[4] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v129 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
            v581.m256i_i32[2] = *(v129 + v581.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v129, 2);
            v581.m256i_i64[1] = ((long)v581.m256i_u32[2]) << 56;
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v581.m256i_i32[6] = 1;
            v130 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v130) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v131 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
            v581.m256i_i32[4] = *(v131 + v581.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v131, 2);
            v581.m256i_i64[3] = 2;
            v581.m256i_i64[1] = ((long)v581.m256i_u8[16]) << 48;
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v132 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v132) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v133 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
            v581.m256i_i32[4] = *(v133 + v581.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v133, 2);
            v581.m256i_i64[3] = 3;
            v581.m256i_i64[1] = ((long)v581.m256i_u8[16]) << 40;
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v134 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v134) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v135 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
            v581.m256i_i32[4] = *(v135 + v581.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v135, 2);
            v581.m256i_i64[3] = 4;
            v581.m256i_i64[1] = ((long)v581.m256i_u8[16]) << 32;
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v136 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v136) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v137 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
            v581.m256i_i32[4] = *(v137 + v581.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v137, 2);
            v581.m256i_i64[3] = 5;
            v581.m256i_i64[1] = (int)(v581.m256i_i32[4] << 24);
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v138 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v138) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v139 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
            v581.m256i_i32[4] = *(v139 + v581.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v139, 2);
            v581.m256i_i64[3] = 6;
            v581.m256i_i64[1] = v581.m256i_u8[16] << 16;
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v140 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v140) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v141 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
            v581.m256i_i32[4] = *(v141 + v581.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v141, 2);
            v581.m256i_i64[3] = 7;
            v581.m256i_i64[1] = (int)(v581.m256i_i16[8] << 8);
            v581.m256i_i64[2] = v581.m256i_i64[1];
            v142 = v581.m256i_i64[1].length;
            if ((v581.m256i_i32[6] >= v142) || (v581.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v143 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
            v581.m256i_i32[4] = *(v143 + v581.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v143, 2);
            v581.m256i_i64[3] = 255;
            v581.m256i_i64[1] = v581.m256i_u8[16];
            *(v581.m256i_u64[1]) = *v581.m256i_i8;
            v581.m256i_i64[0] = v581.m256i_i64[2];
            if (0 >= 0xFF) {
            } else {
                v144 = 0 + 1;
            }
            v558 = v144;
            if (v581.m256i_i32[2] != 0) {
                if (v62 == 0) {
                    // goto LABEL_289;
                }
                if ((((int)v580) >= v62.length) || (((int)v580) < 0)) {
                    // label LABEL_289:
                    if (ArrayIndexOutOfBoundsException.class == 0) {
                        break;
                    }
                    // goto LABEL_623;
                }
                SetLongArrayRegion(v62, (int)v580, 1, v581.m256i_i64[0]);
                v579 = v576;
                v580 = v577;
                if (((int)v576) < ((int)v577)) {
                    if (((int)v558) == 255) {
                    } else {
                        v47 = v558 + 1;
                    }
                    v580 = v576;
                    v185 = v576 + 8;
                    v581.m256i_i32[0] = v576 + 8;
                    // goto LABEL_91;
                    break;
                }
                if (((int)(NativeSupport.raw(24592, v553))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v155 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v553 = v155.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v157 = NewGlobalRef(v553);
                    v145 = sub_46EF4360ED20(a1, 24592, v157);
                }
                v579 = sub_46EF4360F510(a1, v145);
                if (NativeSupport.hasException()) {
                    break;
                }
            } else {
                if (v579 == 0) {
                    if (NullPointerException.class == 0) {
                        break;
                    }
                    // goto LABEL_623;
                }
                if ((((int)v145) >= v579.length) || (((int)v145) < 0)) {
                    if (ArrayIndexOutOfBoundsException.class == 0) {
                        break;
                    }
                    // goto LABEL_623;
                }
                SetLongArrayRegion(v62, (int)v145, 1, v581.m256i_i64[0]);
                v579 = v576;
                v580 = v577;
                if (((int)v576) >= ((int)v577)) {
                    v581.m256i_i32[0] = 2;
                    if (v62 != 0) {
                        if ((v581.m256i_i32[0] >= v62.length) || (v581.m256i_i32[0] < 0)) {
                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                break;
                            }
                        } else {
                            v194 = GetPrimitiveArrayCritical(v62, 0);
                            v580 = *(v194 + (8 * v581.m256i_i32[0]));
                            ReleasePrimitiveArrayCritical(v62, v194, 2);
                            if (ov.class == 0) {
                                break;
                            }
                            if (ov.I == 0) {
                                break;
                            }
                            ov.I = (int)v580;
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v581.m256i_i32[0] = 3;
                            if (v62 != 0) {
                                if ((v581.m256i_i32[0] >= v62.length) || (v581.m256i_i32[0] < 0)) {
                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                        break;
                                    }
                                } else {
                                    v200 = GetPrimitiveArrayCritical(v62, 0);
                                    v580 = *(v200 + (8 * v581.m256i_i32[0]));
                                    ReleasePrimitiveArrayCritical(v62, v200, 2);
                                    if (ov.U == 0) {
                                        break;
                                    }
                                    ov.U = (int)v580;
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    v581.m256i_i32[0] = 0;
                                    if (v62 != 0) {
                                        if ((v581.m256i_i32[0] >= v62.length) || (v581.m256i_i32[0] < 0)) {
                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                break;
                                            }
                                        } else {
                                            v205 = GetPrimitiveArrayCritical(v62, 0);
                                            v580 = *(v205 + (8 * v581.m256i_i32[0]));
                                            ReleasePrimitiveArrayCritical(v62, v205, 2);
                                            if (ov.u == 0) {
                                                break;
                                            }
                                            ov.u = (int)v580;
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            v580 = 1;
                                            if ((((int)v580) >= v62.length) || (((int)v580) < 0)) {
                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                    break;
                                                }
                                            } else {
                                                v209 = GetPrimitiveArrayCritical(v62, 0);
                                                v579 = *(v209 + (8 * ((int)v580)));
                                                ReleasePrimitiveArrayCritical(v62, v209, 2);
                                                if (((int)v579) < 0) {
                                                    sub_46EF43746ED0(stack, (int)v579);
                                                    if (v511[3] >= 0x10) {
                                                    }
                                                    NativeSupport.raw(stack);
                                                    break;
                                                }
                                                if (iq.class == 0) {
                                                    break;
                                                }
                                                v213 = env;
                                                v214 = NativeSupport.raw(a1, (int)v579, iq.class, 0);
                                                if (v214 == 0) {
                                                    break;
                                                }
                                                v581.m256i_i32[0] = 0;
                                                v581.m256i_i64[1] = 0x4D8B75A9218034C2;
                                                v581.m256i_i64[2] = v556;
                                                if (((int)(NativeSupport.raw(24598, v578))) == 0) {
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    if (lookup == 0) {
                                                        break;
                                                    }
                                                    v216 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v218 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    v218[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        break;
                                                    }
                                                    v218[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v218[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        break;
                                                    }
                                                    v225 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        break;
                                                    }
                                                    v216.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v230 = new Class[2];
                                                    if (Long.class == 0) {
                                                        break;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        break;
                                                    }
                                                    v230[0] = Long.TYPE;
                                                    v230[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v238 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    v240 = new Object[3];
                                                    v240[0] = v216;
                                                    v240[1] = "C";
                                                    v240[2] = v238;
                                                    if (InternalUtil.class == 0) {
                                                        break;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v246 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(a1, 24598, v246);
                                                }
                                                if (Object.class == 0) {
                                                    break;
                                                }
                                                v248 = new Object[2];
                                                if (Long.class == 0) {
                                                    break;
                                                }
                                                if (Long.valueOf == 0) {
                                                    break;
                                                }
                                                v253 = Long.valueOf();
                                                v248[0] = v253;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v254 = Long.valueOf();
                                                v248[1] = v254;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    break;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    break;
                                                }
                                                v257 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i64[1] = v257;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v214[v581.m256i_u32[0]] = v581.m256i_i64[1];
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i32[0] = 1;
                                                v581.m256i_i64[1] = 0x4D9C681E9286DEC8;
                                                v581.m256i_i64[2] = v556;
                                                if (((int)(NativeSupport.raw(24599, v578))) == 0) {
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    if (lookup == 0) {
                                                        break;
                                                    }
                                                    v259 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v261 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    v261[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        break;
                                                    }
                                                    v261[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v261[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        break;
                                                    }
                                                    v268 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        break;
                                                    }
                                                    v576 = v259.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v273 = new Class[2];
                                                    if (Long.class == 0) {
                                                        break;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        break;
                                                    }
                                                    v273[0] = Long.TYPE;
                                                    v273[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v281 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    v283 = new Object[3];
                                                    v283[0] = v259;
                                                    v283[1] = "C";
                                                    v283[2] = v281;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v287 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(a1, 24599, v287);
                                                }
                                                if (Object.class == 0) {
                                                    break;
                                                }
                                                v289 = new Object[2];
                                                if (Long.class == 0) {
                                                    break;
                                                }
                                                if (Long.valueOf == 0) {
                                                    break;
                                                }
                                                v294 = Long.valueOf();
                                                v289[0] = v294;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v295 = Long.valueOf();
                                                v289[1] = v295;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    break;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    break;
                                                }
                                                v298 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i64[1] = v298;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v214[v581.m256i_u32[0]] = v581.m256i_i64[1];
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i32[0] = 2;
                                                v581.m256i_i64[1] = 0x4D80A4682A2A8BA0;
                                                v581.m256i_i64[2] = v556;
                                                if (((int)(NativeSupport.raw(24600, v578))) == 0) {
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    if (lookup == 0) {
                                                        break;
                                                    }
                                                    v300 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v302 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    v302[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        break;
                                                    }
                                                    v302[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v302[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        break;
                                                    }
                                                    v309 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        break;
                                                    }
                                                    v576 = v300.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v314 = new Class[2];
                                                    if (Long.class == 0) {
                                                        break;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        break;
                                                    }
                                                    v314[0] = Long.TYPE;
                                                    v314[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v322 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    v324 = new Object[3];
                                                    v324[0] = v300;
                                                    v324[1] = "C";
                                                    v324[2] = v322;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v328 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(a1, 24600, v328);
                                                }
                                                if (Object.class == 0) {
                                                    break;
                                                }
                                                v330 = new Object[2];
                                                if (Long.class == 0) {
                                                    break;
                                                }
                                                if (Long.valueOf == 0) {
                                                    break;
                                                }
                                                v335 = Long.valueOf();
                                                v330[0] = v335;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v336 = Long.valueOf();
                                                v330[1] = v336;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    break;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    break;
                                                }
                                                v339 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i64[1] = v339;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v214[v581.m256i_u32[0]] = v581.m256i_i64[1];
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i32[0] = 3;
                                                v581.m256i_i64[1] = 0x4D839E7AE06E750F;
                                                v581.m256i_i64[2] = v556;
                                                if (((int)(NativeSupport.raw(24601, v578))) == 0) {
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    if (lookup == 0) {
                                                        break;
                                                    }
                                                    v341 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v343 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    v343[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        break;
                                                    }
                                                    v343[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v343[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        break;
                                                    }
                                                    v350 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        break;
                                                    }
                                                    v576 = v341.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v355 = new Class[2];
                                                    if (Long.class == 0) {
                                                        break;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        break;
                                                    }
                                                    v355[0] = Long.TYPE;
                                                    v355[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v363 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    v365 = new Object[3];
                                                    v365[0] = v341;
                                                    v365[1] = "C";
                                                    v365[2] = v363;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v369 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(a1, 24601, v369);
                                                }
                                                if (Object.class == 0) {
                                                    break;
                                                }
                                                v371 = new Object[2];
                                                if (Long.class == 0) {
                                                    break;
                                                }
                                                if (Long.valueOf == 0) {
                                                    break;
                                                }
                                                v376 = Long.valueOf();
                                                v371[0] = v376;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v377 = Long.valueOf();
                                                v371[1] = v377;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    break;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    break;
                                                }
                                                v380 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i64[1] = v380;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v214[v581.m256i_u32[0]] = v581.m256i_i64[1];
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i32[0] = 4;
                                                v581.m256i_i64[1] = 0x4D9823B347F96020;
                                                v581.m256i_i64[2] = v556;
                                                if (((int)(NativeSupport.raw(24602, v578))) == 0) {
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    if (lookup == 0) {
                                                        break;
                                                    }
                                                    v382 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v384 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    v384[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        break;
                                                    }
                                                    v384[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v384[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        break;
                                                    }
                                                    v391 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        break;
                                                    }
                                                    v576 = v382.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v396 = new Class[2];
                                                    if (Long.class == 0) {
                                                        break;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        break;
                                                    }
                                                    v396[0] = Long.TYPE;
                                                    v396[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v404 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    v406 = new Object[3];
                                                    v406[0] = v382;
                                                    v406[1] = "C";
                                                    v406[2] = v404;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v410 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(a1, 24602, v410);
                                                }
                                                if (Object.class == 0) {
                                                    break;
                                                }
                                                v412 = new Object[2];
                                                if (Long.class == 0) {
                                                    break;
                                                }
                                                if (Long.valueOf == 0) {
                                                    break;
                                                }
                                                v417 = Long.valueOf();
                                                v412[0] = v417;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v418 = Long.valueOf();
                                                v412[1] = v418;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    break;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    break;
                                                }
                                                v421 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i64[1] = v421;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v214[v581.m256i_u32[0]] = v581.m256i_i64[1];
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i32[0] = 5;
                                                v581.m256i_i64[1] = 0x4D9E1BF2A9025EA9;
                                                v581.m256i_i64[2] = v556;
                                                if (((int)(NativeSupport.raw(24603, v578))) == 0) {
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    if (lookup == 0) {
                                                        break;
                                                    }
                                                    v423 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v425 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    v425[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        break;
                                                    }
                                                    v425[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v425[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        break;
                                                    }
                                                    v432 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        break;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        break;
                                                    }
                                                    v556 = v423.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    break;
                                                    if (Class.class == 0) {
                                                        break;
                                                    }
                                                    v437 = new Class[2];
                                                    if (Long.class == 0) {
                                                        break;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        break;
                                                    }
                                                    v437[0] = Long.TYPE;
                                                    v437[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        break;
                                                    }
                                                    v445 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    v447 = new Object[3];
                                                    v447[0] = v423;
                                                    v447[1] = "C";
                                                    v447[2] = v445;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        break;
                                                    }
                                                    v578 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v451 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(a1, 24603, v451);
                                                }
                                                if (Object.class == 0) {
                                                    break;
                                                }
                                                v453 = new Object[2];
                                                if (Long.class == 0) {
                                                    break;
                                                }
                                                if (Long.valueOf == 0) {
                                                    break;
                                                }
                                                v458 = Long.valueOf();
                                                v453[0] = v458;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v459 = Long.valueOf();
                                                v453[1] = v459;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    break;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    break;
                                                }
                                                v463 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v581.m256i_i64[1] = v463;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v214[v581.m256i_u32[0]] = v581.m256i_i64[1];
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                if (ov.class == 0) {
                                                    break;
                                                }
                                                if (ov.K == 0) {
                                                    break;
                                                }
                                                ov.K = v214;
                                                if (NativeSupport.hasException()) {
                                                    break;
                                                }
                                                v579 = 1;
                                                v467 = new boolean[1];
                                                if (v467 == 0) {
                                                    break;
                                                }
                                                v581.m256i_i32[0] = 0;
                                                v581.m256i_i32[2] = 0;
                                                if ((v581.m256i_i32[0] >= v467.length) || (v581.m256i_i32[0] < 0)) {
                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                        break;
                                                    }
                                                } else {
                                                    NativeSupport.setByteArrayRegion(v467, v581.m256i_u32[0], 1, v581.m256i_i8[8]);
                                                    if (ov.G == 0) {
                                                        break;
                                                    }
                                                    ov.G = v467;
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v579 = 1;
                                                    v472 = new boolean[1];
                                                    if (v472 == 0) {
                                                        break;
                                                    }
                                                    v581.m256i_i32[0] = 0;
                                                    v581.m256i_i32[2] = 1;
                                                    if ((v581.m256i_i32[0] >= v472.length) || (v581.m256i_i32[0] < 0)) {
                                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                                            break;
                                                        }
                                                    } else {
                                                        NativeSupport.setByteArrayRegion(v472, v581.m256i_u32[0], 1, v581.m256i_i8[8]);
                                                        if (ov.D == 0) {
                                                            break;
                                                        }
                                                        ov.D = v472;
                                                        if (NativeSupport.hasException()) {
                                                            break;
                                                        }
                                                        v579 = 2;
                                                        v477 = new boolean[2];
                                                        if (v477 == 0) {
                                                            break;
                                                        }
                                                        v581.m256i_i32[0] = 0;
                                                        v581.m256i_i32[2] = 0;
                                                        if ((v581.m256i_i32[0] >= v477.length) || (v581.m256i_i32[0] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                break;
                                                            }
                                                        } else {
                                                            NativeSupport.setByteArrayRegion(v477, v581.m256i_u32[0], 1, v581.m256i_i8[8]);
                                                            v581.m256i_i32[0] = 1;
                                                            v581.m256i_i32[2] = 1;
                                                            if ((v581.m256i_i32[0] >= v477.length) || (v581.m256i_i32[0] < 0)) {
                                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                    break;
                                                                }
                                                            } else {
                                                                NativeSupport.setByteArrayRegion(v477, v581.m256i_u32[0], 1, v581.m256i_i8[8]);
                                                                if (ov.C == 0) {
                                                                    break;
                                                                }
                                                                ov.C = v477;
                                                                if (NativeSupport.hasException()) {
                                                                    break;
                                                                }
                                                                v579 = 2;
                                                                v484 = new boolean[2];
                                                                if (v484 == 0) {
                                                                    break;
                                                                }
                                                                v581.m256i_i32[0] = 0;
                                                                v581.m256i_i32[2] = 1;
                                                                if ((v581.m256i_i32[0] >= v484.length) || (v581.m256i_i32[0] < 0)) {
                                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    NativeSupport.setByteArrayRegion(v484, v581.m256i_u32[0], 1, v581.m256i_i8[8]);
                                                                    v581.m256i_i32[0] = 1;
                                                                    v581.m256i_i32[2] = 0;
                                                                    if ((v581.m256i_i32[0] >= v484.length) || (v581.m256i_i32[0] < 0)) {
                                                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        NativeSupport.setByteArrayRegion(v484, v581.m256i_u32[0], 1, v581.m256i_i8[8]);
                                                                        if (ov.i == 0) {
                                                                            break;
                                                                        }
                                                                        ov.i = v484;
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (ov.K == 0) {
                                                                            break;
                                                                        }
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (ov.K != 0) {
                                                                            v493 = jni_558(a1);
                                                                            v580 = 2;
                                                                            v579 = 8 * v493;
                                                                            ov.z = (int)v579;
                                                                            break;
                                                                        }
                                                                        if (NullPointerException.class == 0) {
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (NullPointerException.class == 0) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                if (NullPointerException.class == 0) {
                                    break;
                                }
                            }
                        }
                    } else {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                    }
                    // label LABEL_623:
                    break;
                }
                if (((int)v558) == 255) {
                } else {
                    v154 = v558 + 1;
                }
            }
            v558 = v154;
            v580 = v576;
            v102 = v576 + 8;
            v581.m256i_i32[0] = v102;
            if (String.class == 0) {
                break;
            }
            if (self.substring == 0) {
                break;
            }
            if (v145 == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v579 = v145.substring(v580);
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)(NativeSupport.raw(24594, v554))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v162 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    break;
                }
                v554 = v162.intern();
                if (NativeSupport.hasException()) {
                    break;
                }
                v164 = NewGlobalRef(v554);
                v161 = sub_46EF4360ED20(a1, 24594, v164);
            }
            if (self.getBytes == 0) {
                break;
            }
            if (v579 == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v579 = v579.getBytes(v161);
            if (NativeSupport.hasException()) {
                break;
            }
            v580 = v96;
            v581.m256i_i64[0] = v579;
            v581.m256i_i32[2] = 0;
            if (v579 == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            if ((v581.m256i_i32[2] >= v579.length) || (v581.m256i_i32[2] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v167 = GetPrimitiveArrayCritical(v579, 0);
            v581.m256i_i32[0] = *(v167 + v581.m256i_i32[2]);
            ReleasePrimitiveArrayCritical(v579, v167, 2);
            v581.m256i_i64[0] = ((long)v581.m256i_u32[0]) << 56;
            v581.m256i_i64[1] = v579;
            v581.m256i_i32[4] = 1;
            if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v169 = GetPrimitiveArrayCritical(v579, 0);
            v581.m256i_i32[2] = *(v169 + v581.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v579, v169, 2);
            v581.m256i_i64[2] = 2;
            v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 48;
            v581.m256i_i64[1] = v579;
            if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v171 = GetPrimitiveArrayCritical(v579, 0);
            v581.m256i_i32[2] = *(v171 + v581.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v579, v171, 2);
            v581.m256i_i64[2] = 3;
            v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 40;
            v581.m256i_i64[1] = v579;
            if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v173 = GetPrimitiveArrayCritical(v579, 0);
            v581.m256i_i32[2] = *(v173 + v581.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v579, v173, 2);
            v581.m256i_i64[2] = 4;
            v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 32;
            v581.m256i_i64[1] = v579;
            if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v175 = GetPrimitiveArrayCritical(v579, 0);
            v581.m256i_i32[2] = *(v175 + v581.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v579, v175, 2);
            v581.m256i_i64[2] = 5;
            v581.m256i_i64[0] = (int)(v581.m256i_i32[2] << 24);
            v581.m256i_i64[1] = v579;
            if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v177 = GetPrimitiveArrayCritical(v579, 0);
            v581.m256i_i32[2] = *(v177 + v581.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v579, v177, 2);
            v581.m256i_i64[2] = 6;
            v581.m256i_i64[0] = v581.m256i_u8[8] << 16;
            v581.m256i_i64[1] = v579;
            if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v179 = GetPrimitiveArrayCritical(v579, 0);
            v581.m256i_i32[2] = *(v179 + v581.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v579, v179, 2);
            v581.m256i_i64[2] = 7;
            v581.m256i_i64[0] = (int)(v581.m256i_i16[4] << 8);
            v581.m256i_i64[1] = v579;
            if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_623;
            }
            v181 = GetPrimitiveArrayCritical(v579, 0);
            v581.m256i_i32[2] = *(v181 + v581.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v579, v181, 2);
            *v581.m256i_i8 = v581.m256i_u8[8] | ((int)v581.m256i_u64[0]);
            *(v581.m256i_u64[1]) = *v581.m256i_i8;
            v581.m256i_i64[0] = v581.m256i_i64[2];
            v581.m256i_i32[2] = 8;
            v581.m256i_i64[1] = new byte[8];
            v96 = v96 + 1;
        } while (v581.m256i_i64[1] != 0);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
