package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/jl
public class jl {

    private Consumer i; // Ljava/util/function/Consumer;
    private Consumer E; // Ljava/util/function/Consumer;
    private Consumer V; // Ljava/util/function/Consumer;
     LA Y; // La/LA;
     HO B; // La/HO;
     HO H; // La/HO;
    private CN8 u; // La/CN8;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public jl(Uj arg0, Consumer arg1, Consumer arg2, Consumer arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b69f080  ((La/E0;)V)
    // lift confidence: low
    public void Z(E0 arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v24;
            long v25;
            long v26;
            long v28;
            long v30;
            long v32;
            long v35;
            long v41;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v63;
            long v65;
            long v67;
            long v73;
            long v74;
            long v79;
            long v81;
            long v84;
            long v85;
            long v91;
            long v93;
            long v97;
            long v99;
            long v101;
            long v105;
            long v109;
            long v111;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v129;
            long v134;
            long v135;
            long v141;
            long v143;
            long v149;
            long v157;
            long v167;
            long v169;
            long v175;
            long v178;
            long v184;
            long v185;
            long v190;
            long v192;
            long v193;
            long v199;
            long v200;
            long v204;
            long v206;
            long v207;
            long v209;
            byte v211;
            long v212;
            long v215;
            long v221;
            long v222;
            long v226;
            long v227;
            long v232;
            long v234;
            long v241;
            long v246;
            long v249;
            long v257;
            long v259;
            long v265;
            long v267;
            long v268;
            long v275;
            long v277;
            long v282;
            long v283;
            long v288;
            long v290;
            long v294;
            long v295;
            long v297;
            long v299;
            long v305;
            long v307;
            long v312;
            long v314;
            long v318;
            long v324;
            long v325;
            long v329;
            long v332;
            long v335;
            long v340;
            long v346;
            long v349;
            long v362;
            long v364;
            long v370;
            long v372;
            long v373;
            long v377;
            long v383;
            long v384;
            long v389;
            long v391;
            long v393;
            long v400;
            long v405;
            long v414;
            long v416;
            long v422;
            long v425;
            long v426;
            long v432;
            long v434;
            long v438;
            long v440;
            long v445;
            long v450;
            long v454;
            long v456;
            long v462;
            long v463;
            long v465;
            byte v467;
            long v469;
            long v475;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;

        if (((int)(NativeSupport.raw(32871, v485))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v41 = MethodType.methodType();
            v486 = v30.findStatic();
            return;
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v30;
            v55[1] = "Y";
            v55[2] = v53;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 32871, v61);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        self.d();
        if (jl.class == 0) {
            // goto LABEL_72;
        }
        v23 = env;
        if (self.Y == 0) {
            // goto LABEL_166;
        }
        v24 = NativeSupport.raw(a1, self, self.Y);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (E0.class == 0) {
            // goto LABEL_72;
        }
        if (self.J == 0) {
            // goto LABEL_72;
        }
        if (arg0 == 0) {
            v23 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_72;
            // label LABEL_166:
            v81 = NativeSupport.raw(a1);
            // goto LABEL_167;
        }
        v63 = arg0.J();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (((int)(NativeSupport.raw(32874, v485))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_22;
            }
            if (lookup == 0) {
                // goto LABEL_22;
            }
            v486 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (CallSite.class == 0) {
                // goto LABEL_22;
            }
            v84 = env;
            v85 = NativeSupport.raw(a1, 3, Class.class, 0);
            v84 = env;
            NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
            v84 = env;
            NativeSupport.raw(a1, v85, 1, String.class);
            v84 = env;
            NativeSupport.raw(a1, v85, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_22;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (jl.class == 0) {
                // goto LABEL_22;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_22;
            }
            v93 = env;
            if (self.findStatic == 0) {
                v25 = NativeSupport.raw(a1);
                // goto LABEL_23;
            }
            NativeSupport.raw(a1, aBxes);
            v488 = v486.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (Void.class == 0) {
                // goto LABEL_22;
            }
            v97 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_275;
            }
            v489 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v84 = env;
            if (Class.class == 0) {
                // goto LABEL_103;
            }
            v99 = NativeSupport.raw(a1, 4, Class.class, 0);
            v84 = env;
            if (Object.class == 0) {
                // goto LABEL_103;
            }
            NativeSupport.raw(a1, v99, 0, Object.class);
            v101 = env;
            NativeSupport.raw(a1, v99, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_22;
            }
            v97 = env;
            if (Long.TYPE == 0) {
                // label LABEL_275:
                v25 = NativeSupport.raw(a1);
                // goto LABEL_23;
            }
            v105 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v99[2] = v105;
            v99[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_22;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v84 = env;
            v111 = NativeSupport.raw(a1, 3, Object.class, 0, v99, v91);
            v111[0] = v486;
            v111[1] = "\u00e6";
            v111[2] = v109;
            if (InternalUtil.class == 0) {
                // goto LABEL_22;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_22;
            }
            v485 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_22;
            }
            v485 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v116 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 32874, v116);
            // goto LABEL_57;
            // label LABEL_103:
            v25 = NativeSupport.raw(a1);
            // goto LABEL_23;
        }
        // label LABEL_57:
        v65 = env;
        if (Object.class == 0) {
            v81 = NativeSupport.raw(a1);
            // goto LABEL_167;
        }
        v67 = NativeSupport.raw(a1, 4, Object.class, 0);
        v67[0] = v24;
        v67[1] = v63;
        if (Long.class == 0) {
            // goto LABEL_72;
        }
        if (Long.class == 0) {
            // goto LABEL_72;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_72;
        }
        v73 = Long.valueOf();
        v67[2] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v74 = Long.valueOf();
        v67[3] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_72;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_72;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_72;
        }
        InternalUtil.invokeSpread();
        v79 = env;
        if (NativeSupport.hasException()) {
            v25 = NativeSupport.raw(a1);
            // goto LABEL_23;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_22:
            v25 = NativeSupport.exceptionOccurred();
            // label LABEL_23:
            v28 = env;
            if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
                // goto LABEL_69;
            }
            // goto LABEL_169;
            NativeSupport.raw(a1);
            // label LABEL_69:
            Throw(v25);
            return;
        }
        if (jl.class == 0) {
            // label LABEL_72:
            v81 = NativeSupport.exceptionOccurred();
            // label LABEL_167:
            v190 = env;
            if (Pl.class == 0) {
                // goto LABEL_298;
            }
            if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                // goto LABEL_299;
            }
            // goto LABEL_169;
        }
        v23 = env;
        if (self.B == 0) {
            // goto LABEL_166;
        }
        v118 = NativeSupport.raw(a1, self, self.B);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (v20 != 0) {
            // goto LABEL_109;
        }
        if (E0.class == 0) {
            // goto LABEL_422;
        }
        if (self.q == 0) {
            // goto LABEL_422;
        }
        arg0.q();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (((int)(NativeSupport.raw(32877, v485))) != 0) {
            // goto LABEL_333;
        }
        if (Object.class == 0) {
            // goto LABEL_279;
        }
        if (lookup == 0) {
            // goto LABEL_279;
        }
        v486 = Object.lookup();
        // goto LABEL_279;
        v425 = env;
        if (Class.class == 0) {
            // goto LABEL_409;
        }
        v426 = NativeSupport.raw(a1, 3, Class.class, 0);
        v425 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_409;
        }
        NativeSupport.raw(a1, v426, 0, MethodHandles.Lookup.class);
        v425 = env;
        if (String.class == 0) {
            // goto LABEL_409;
        }
        NativeSupport.raw(a1, v426, 1, String.class);
        v425 = env;
        if (MethodType.class == 0) {
            // goto LABEL_409;
        }
        NativeSupport.raw(a1, v426, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_279;
        }
        v432 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        // goto LABEL_279;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_279;
        }
        v434 = env;
        if (self.findStatic == 0) {
            v312 = NativeSupport.raw(a1);
            // goto LABEL_280;
        }
        NativeSupport.raw(a1, aBxes);
        v488 = v486.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (Void.class == 0) {
            // goto LABEL_279;
        }
        v438 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_427;
        }
        v490 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v425 = env;
        if (Class.class == 0) {
            // goto LABEL_409;
        }
        v440 = NativeSupport.raw(a1, 4, Class.class, 0);
        v425 = env;
        if (Object.class == 0) {
            // goto LABEL_409;
        }
        NativeSupport.raw(a1, v440, 0, Object.class);
        if (Boolean.class == 0) {
            // goto LABEL_279;
        }
        v438 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_427;
        }
        v445 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v440[1] = v445;
        if (Long.class == 0) {
            // goto LABEL_279;
        }
        v438 = env;
        if (Long.TYPE == 0) {
            // label LABEL_427:
            v312 = NativeSupport.raw(a1);
            // goto LABEL_280;
        }
        v450 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v440[2] = v450;
        v440[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_279;
        }
        v454 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        v425 = env;
        if (Object.class == 0) {
            // label LABEL_409:
            v312 = NativeSupport.raw(a1);
            // goto LABEL_280;
        }
        v456 = NativeSupport.raw(a1, 3, Object.class, 0, v440, v432);
        v456[0] = v486;
        v456[1] = "\u00e6";
        v456[2] = v454;
        if (InternalUtil.class == 0) {
            // goto LABEL_279;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_279;
        }
        v485 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_279;
        }
        v485 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        v462 = NewGlobalRef(v485);
        v485 = sub_46EF4360ED20(a1, 32877, v462);
        // label LABEL_333:
        v372 = env;
        if (Object.class == 0) {
            v463 = NativeSupport.raw(a1);
            // goto LABEL_423;
        }
        v373 = NativeSupport.raw(a1, 4, Object.class, 0);
        v373[0] = v118;
        if (Boolean.class == 0) {
            // goto LABEL_422;
        }
        if (Boolean.class == 0) {
            // goto LABEL_422;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_422;
        }
        v377 = Boolean.valueOf();
        v373[1] = v377;
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (Long.class == 0) {
            // goto LABEL_422;
        }
        if (Long.class == 0) {
            // goto LABEL_422;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_422;
        }
        v383 = Long.valueOf();
        v373[2] = v383;
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        v384 = Long.valueOf();
        v373[3] = v384;
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_422;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_422;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_422;
        }
        InternalUtil.invokeSpread();
        v389 = env;
        if (NativeSupport.hasException()) {
            v312 = NativeSupport.raw(a1);
            // goto LABEL_280;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_279:
            v312 = NativeSupport.exceptionOccurred();
            // label LABEL_280:
            v314 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_69;
            }
            if ((NativeSupport.raw(a1, v312, Pl.class)) == 0) {
                if ((v312 instanceof Pl) == 0) {
                    // goto LABEL_69;
                }
                // goto LABEL_193;
            }
            // label LABEL_169:
            if (((int)(NativeSupport.raw(32880, v485))) != 0) {
                // goto LABEL_170;
            }
            if (Object.class == 0) {
                // goto LABEL_184;
            }
            if (lookup == 0) {
                // goto LABEL_184;
            }
            v209 = Object.lookup();
            // goto LABEL_184;
            v267 = env;
            v268 = NativeSupport.raw(a1, 3, Class.class, 0);
            v267 = env;
            NativeSupport.raw(a1, v268, 0, MethodHandles.Lookup.class);
            v267 = env;
            NativeSupport.raw(a1, v268, 1, String.class);
            v267 = env;
            NativeSupport.raw(a1, v268, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_184;
            }
            v275 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            // goto LABEL_184;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_184;
            }
            v277 = env;
            if (self.findStatic == 0) {
                v207 = NativeSupport.raw(a1);
                // goto LABEL_185;
            }
            v475 = NativeSupport.raw(a1, aBxes);
            v209.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_184:
                v207 = NativeSupport.exceptionOccurred();
                // goto LABEL_185;
            }
            if (Pl.class == 0) {
                v226 = NativeSupport.exceptionOccurred();
                // label LABEL_204:
                v227 = env;
                // label LABEL_300:
                NativeSupport.raw(a1, v226);
                return;
            }
            v282 = env;
            v283 = NativeSupport.raw(a1, 3, Class.class, 0, v475, v275);
            v282 = env;
            NativeSupport.raw(a1, v283, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            v288 = env;
            if (Long.TYPE == 0) {
                v295 = NativeSupport.raw(a1);
                // goto LABEL_273;
            }
            v290 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v283[1] = v290;
            v283[2] = Long.TYPE;
            // label LABEL_253:
            // label LABEL_273:
            v307 = env;
            // label LABEL_274:
            v211 = NativeSupport.raw(a1, v295, Pl.class);
            // label LABEL_187:
            if (v211 == 0) {
                // goto LABEL_299;
            }
            // label LABEL_193:
            if (((int)(NativeSupport.raw(32882, v485))) == 0) {
                v232 = Object.lookup();
                return;
                v234 = new Class[3];
                v234[0] = MethodHandles.Lookup.class;
                v234[1] = String.class;
                v234[2] = MethodType.class;
                v241 = MethodType.methodType();
                return;
                v232.findStatic();
                return;
                v246 = new Class[3];
                v249 = env;
                NativeSupport.raw(a1, v246, 0, Object.class);
                v246[1] = Long.TYPE;
                v246[2] = Long.TYPE;
                v257 = MethodType.methodType();
                v259 = new Object[3];
                v259[0] = v232;
                v259[1] = "Y";
                v259[2] = v257;
                v485 = InternalUtil.invokeMethodHandle();
                v485 = InternalUtil.spreadOf();
                v265 = NewGlobalRef(v485);
                v485 = sub_46EF4360ED20(a1, 32882, v265);
            }
            v215 = new Object[3];
            v215[0] = v295;
            v221 = Long.valueOf();
            v215[1] = v221;
            v222 = Long.valueOf();
            v215[2] = v222;
            v226 = InternalUtil.invokeSpread();
            if (v226 != 0) {
                // goto LABEL_204;
            }
            // goto LABEL_205;
            v282 = env;
            v299 = NativeSupport.raw(a1, 3, Object.class, 0, v283);
            v299[0] = v209;
            v299[1] = "Y";
            v299[2] = v294;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v305 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 32880, v305);
            // label LABEL_170:
            v192 = env;
            if (Object.class != 0) {
                v193 = NativeSupport.raw(a1, 3, Object.class, 0);
                v193[0] = v295;
                v199 = Long.valueOf();
                v193[1] = v199;
                if (NativeSupport.hasException()) {
                    // goto LABEL_184;
                }
                v200 = Long.valueOf();
                v193[2] = v200;
                if (NativeSupport.hasException()) {
                    // goto LABEL_184;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_184;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_184;
                }
                v204 = InternalUtil.invokeSpread();
                v206 = env;
                if (NativeSupport.hasException()) {
                    v207 = NativeSupport.raw(a1);
                    // goto LABEL_185;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_184;
                }
                if (v204 != 0) {
                    Throw(v204);
                    // goto LABEL_184;
                }
                v297 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_184;
                v207 = NativeSupport.raw(a1);
                // label LABEL_185:
                v190 = env;
                v211 = NativeSupport.raw(a1, v207, Pl.class);
                // goto LABEL_187;
                // goto LABEL_298;
                v212 = NativeSupport.exceptionOccurred();
            } else {
                v212 = NativeSupport.raw(a1);
            }
            v190 = env;
            if ((NativeSupport.raw(a1, v212, Pl.class)) != 0) {
                // goto LABEL_193;
            }
            // label LABEL_299:
            v227 = env;
            // goto LABEL_300;
            // label LABEL_298:
            NativeSupport.raw(a1);
            // goto LABEL_299;
            // goto LABEL_253;
            v295 = NativeSupport.raw(a1);
            // goto LABEL_273;
            v207 = NativeSupport.raw(a1);
            // goto LABEL_185;
        }
        if (jl.class == 0) {
            // goto LABEL_422;
        }
        v465 = env;
        if (self.H == 0) {
            v463 = NativeSupport.raw(a1);
            // label LABEL_423:
            v469 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_299;
            }
            if ((NativeSupport.raw(a1, v463, Pl.class)) == 0) {
                v307 = env;
                // goto LABEL_274;
            }
            // goto LABEL_169;
        }
        v120 = NativeSupport.raw(a1, self, self.H);
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        // label LABEL_422:
        v463 = NativeSupport.exceptionOccurred();
        // goto LABEL_423;
        v467 = arg0.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (v467 == 0) {
            // goto LABEL_111;
        }
        // label LABEL_109:
        v122 = env;
        NativeSupport.raw(a1, arg0, EP.class);
        // label LABEL_111:
        if (((int)(NativeSupport.raw(32885, v485))) == 0) {
            v486 = Object.lookup();
            return;
            v332 = new Class[3];
            v335 = env;
            NativeSupport.raw(a1, v332, 0, MethodHandles.Lookup.class);
            v332[1] = String.class;
            v332[2] = MethodType.class;
            v340 = MethodType.methodType();
            return;
            v488 = v486.findStatic();
            v346 = new Class[4];
            v349 = env;
            NativeSupport.raw(a1, v346, 0, Object.class);
            v346[1] = Boolean.TYPE;
            v346[2] = Long.TYPE;
            v346[3] = Long.TYPE;
            v362 = MethodType.methodType();
            v364 = new Object[3];
            v364[0] = v486;
            v364[1] = "\u00e6";
            v364[2] = v362;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v370 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 32885, v370);
        }
        v124 = new Object[4];
        v124[0] = v120;
        v129 = Boolean.valueOf();
        v124[1] = v129;
        v134 = Long.valueOf();
        v124[2] = v134;
        v135 = Long.valueOf();
        v124[3] = v135;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(32888, v485))) == 0) {
            v141 = Object.lookup();
            return;
            v143 = new Class[3];
            v143[0] = MethodHandles.Lookup.class;
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v149 = MethodType.methodType();
            return;
            v487 = v141.findStatic();
            v157 = new Class[4];
            v157[0] = Object.class;
            v157[1] = Object.class;
            v157[2] = Long.TYPE;
            v157[3] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v141;
            v169[1] = "\u00e6";
            v169[2] = v167;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 32888, v175);
        }
        v178 = new Object[4];
        v178[0] = self.u;
        v178[1] = arg0;
        v184 = Long.valueOf();
        v178[2] = v184;
        v185 = Long.valueOf();
        v178[3] = v185;
        InternalUtil.invokeSpread();
        return;
        v26 = NativeSupport.raw(a1);
        v190 = env;
        if (Pl.class == 0) {
            // goto LABEL_298;
        }
        if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
            // goto LABEL_299;
        }
        if (((int)(NativeSupport.raw(32884, v485))) == 0) {
            v391 = Object.lookup();
            return;
            v393 = new Class[3];
            v393[0] = MethodHandles.Lookup.class;
            v393[1] = String.class;
            v393[2] = MethodType.class;
            v400 = MethodType.methodType();
            return;
            v486 = v391.findStatic();
            v405 = new Class[3];
            v405[0] = Object.class;
            v405[1] = Long.TYPE;
            v405[2] = Long.TYPE;
            v414 = MethodType.methodType();
            v416 = new Object[3];
            v416[0] = v391;
            v416[1] = "Y";
            v416[2] = v414;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v422 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 32884, v422);
        }
        v318 = new Object[3];
        v318[0] = v26;
        v324 = Long.valueOf();
        v318[1] = v324;
        v325 = Long.valueOf();
        v318[2] = v325;
        v329 = InternalUtil.invokeSpread();
        if (v329 != 0) {
            Throw(v329);
            return;
        }
        // label LABEL_206:
    }

    // native EA: 0x46ef3b6a4460  (()La/E0;)
    // lift confidence: medium
    public E0 Y() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v28;
            long v35;
            long v42;
            long v43;
            long v49;
            long v52;
            long v53;
            long v59;
            long v64;

        if (((int)(NativeSupport.raw(32873, v64))) == 0) {
            v26 = Object.lookup();
            return null;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v35 = MethodType.methodType();
            return null;
            v26.findStatic();
            v42 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v49 = GetStaticObjectField(Long.class);
            v42[1] = v49;
            v42[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v26;
            v53[1] = "\u00e6";
            v53[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 32873, v59);
        }
        v11 = new Object[3];
        v11[0] = self.u;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        if ((E0.class != 0) && ((v21 instanceof E0) == 0)) {
        }
    }

    // native EA: 0x46ef3b6a4e70  (()Z)
    // lift confidence: medium
    public boolean r() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v42;
            long v45;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(32875, v66))) == 0) {
            v25 = Object.lookup();
            return false;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return false;
            v25.findStatic();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v25;
            v56[1] = "\u00e6";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 32875, v62);
        }
        v11 = new Object[3];
        v11[0] = self.u;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.booleanValue();
    }

    // native EA: 0x46ef3b6a5910  (()V)
    // lift confidence: low
    public void d() {
            long v7;
            long v10;
            long v15;
            long v16;
            long v20;
            long v27;
            long v29;
            long v36;
            long v43;
            long v44;
            long v52;
            long v53;
            long v59;
            long v65;
            long v66;
            long v69;
            long v71;
            long v76;
            long v77;
            long v81;
            long v82;
            long v85;
            long v87;
            long v94;
            long v99;
            long v108;
            long v110;
            long v116;
            long v124;
            long v129;

        v7 = jl.a ^ 0x615D9F97685F;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(32876, v124))) == 0) {
            v27 = Object.lookup();
            return;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            return;
            v129 = v27.findStatic();
            v43 = new Class[3];
            v44 = env;
            NativeSupport.raw(a1, v43, 0, Object.class);
            v43[1] = Long.TYPE;
            v43[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v27;
            v53[1] = "\u00e6";
            v53[2] = v52;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 32876, v59);
        }
        v10 = new Object[3];
        v10[0] = self.u;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        v20 = InternalUtil.invokeSpread();
        if ((v20 instanceof E0) == 0) {
            // label LABEL_60:
            return;
        }
        if (v20 == 0) {
            return;
        }
        if (self == 0) {
            v65 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_112;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_64:
                v66 = NativeSupport.exceptionOccurred();
                // goto LABEL_65;
            }
        }
        if (jl.class == 0) {
            // goto LABEL_64;
        }
        if (self.V == 0) {
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (Consumer.class == 0) {
            // goto LABEL_64;
        }
        if (self.accept == 0) {
            // goto LABEL_64;
        }
        if (self.V != 0) {
            self.V.accept(v20);
            return;
            // goto LABEL_64;
        }
        v65 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_64;
        // label LABEL_112:
        v66 = NativeSupport.raw(a1);
        // label LABEL_65:
        v69 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_80;
        }
        if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
            // label LABEL_80:
            v82 = env;
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(32878, v124))) == 0) {
            v85 = Object.lookup();
            return;
            v87 = new Class[3];
            v87[0] = MethodHandles.Lookup.class;
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v94 = MethodType.methodType();
            return;
            v85.findStatic();
            return;
            v99 = new Class[3];
            v99[0] = Object.class;
            v99[1] = Long.TYPE;
            v99[2] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v85;
            v110[1] = "Y";
            v110[2] = v108;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 32878, v116);
        }
        v71 = new Object[3];
        v71[0] = v66;
        v76 = Long.valueOf();
        v71[1] = v76;
        v77 = Long.valueOf();
        v71[2] = v77;
        v81 = InternalUtil.invokeSpread();
        if (v81 != 0) {
            v82 = env;
            // label LABEL_81:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_60;
    }

    // native EA: 0x46ef3b6a6e20  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: medium
     LM K(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(32879, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00e6";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 32879, v66);
        }
        v18 = new Object[3];
        v18[0] = self.u;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b6a79b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void g(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v54;
            long v55;
            long v59;
            long v61;
            long v63;
            long v64;
            long v70;
            long v72;
            long v78;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v114;
            long v116;
            long v119;
            long v121;
            long v122;
            long v129;
            long v131;
            long v137;
            long v138;
            long v143;
            long v145;
            long v148;
            long v150;
            long v156;
            long v161;
            long v163;
            long v170;
            long v175;
            long v181;
            long v184;
            long v186;
            long v192;
            long v194;
            long v196;
            long v203;
            long v217;
            long v219;
            long v225;
            long v227;
            long v229;
            long v232;
            long v237;
            long v243;
            long v246;
            long v255;
            long v257;
            long v261;
            long v263;
            long v268;
            long v271;
            long v273;
            long v275;
            long v285;
            long v292;
            long v294;
            long v297;
            long v303;
            long v305;
            long v309;
            long v311;
            long v313;
            long v320;
            long v328;
            long v335;
            long v338;
            long v340;
            long v346;
            long v348;
            long v354;
            long v355;
            long v360;
            long v361;
            long v364;
            long v366;
            long v367;
            long v373;
            long v374;
            long v378;
            long v379;
            long v382;
            long v386;
            long v388;
            long v395;
            long v400;
            long v409;
            long v411;
            long v417;
            long v419;
            long v424;
            long v425;
            long v429;
            long v434;
            long v441;
            long v449;
            long v450;
            long v451;
            long v453;
            long v454;

        if (arg0 == 0) {
            // goto LABEL_134;
        }
        if (arg0.length <= 0) {
            // goto LABEL_134;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_134:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_387;
        }
        v451 = arg0[0].longValue();
        v15 = jl.a ^ v451;
        if (((int)(NativeSupport.raw(32881, v449))) == 0) {
            v161 = Object.lookup();
            return;
            v163 = new Class[3];
            v163[0] = MethodHandles.Lookup.class;
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v170 = MethodType.methodType();
            v453 = v161.findStatic();
            return;
            v175 = new Class[2];
            v181 = GetStaticObjectField(Long.class);
            v175[0] = v181;
            v175[1] = Long.TYPE;
            v184 = MethodType.methodType();
            v186 = new Object[3];
            v186[0] = v161;
            v186[1] = "Y";
            v186[2] = v184;
            v449 = InternalUtil.invokeMethodHandle();
            v449 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 32881, v192);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        return;
        v33 = Long.valueOf(v15 ^ 0x3AFFF6E031F2);
        // [invalid target] v15 ^ 0x3AFFF6E031F2[0] = /*value unresolved*/ null;
        v451 = self.I(v15 ^ 0x3AFFF6E031F2);
        if (v451 == 0) {
            // label LABEL_332:
            self.d();
            return;
            // goto LABEL_387;
        }
        if (((int)(NativeSupport.raw(32886, v449))) == 0) {
            v194 = Object.lookup();
            return;
            v196 = new Class[3];
            v196[0] = MethodHandles.Lookup.class;
            v196[1] = String.class;
            v196[2] = MethodType.class;
            v203 = MethodType.methodType();
            v453 = v194.findStatic();
            return;
            v454 = new Class[2];
            v454[0] = Long.TYPE;
            v454[1] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v194;
            v219[1] = "Y";
            v219[2] = v217;
            v449 = InternalUtil.invokeMethodHandle();
            v449 = InternalUtil.spreadOf();
            v225 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 32886, v225);
        }
        v37 = new Object[2];
        v42 = Long.valueOf();
        v37[0] = v42;
        v43 = Long.valueOf();
        v37[1] = v43;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(32887, v449))) == 0) {
            v227 = Object.lookup();
            return;
            v229 = new Class[3];
            v232 = env;
            NativeSupport.raw(a1, v229, 0, MethodHandles.Lookup.class);
            v229[1] = String.class;
            v229[2] = MethodType.class;
            v237 = MethodType.methodType();
            v454 = v227.findStatic();
            return;
            v243 = new Class[3];
            v246 = env;
            NativeSupport.raw(a1, v243, 0, Object.class);
            v243[1] = Long.TYPE;
            v243[2] = Long.TYPE;
            v255 = MethodType.methodType();
            v257 = new Object[3];
            v257[0] = v227;
            v257[1] = "\u00e6";
            v257[2] = v255;
            v449 = InternalUtil.invokeMethodHandle();
            v449 = InternalUtil.spreadOf();
            v261 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 32887, v261);
        }
        v49 = new Object[3];
        v49[0] = v47;
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        v59 = InternalUtil.invokeSpread();
        if ((v15 > 0) && (v27 != 0)) {
            return;
        }
        if (((int)(NativeSupport.raw(32889, v449))) != 0) {
            // label LABEL_86:
            v99 = env;
            if (Object.class == 0) {
                v114 = NativeSupport.raw(a1);
                v263 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_392;
                }
                if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
                    if ((v114 instanceof Pl) == 0) {
                        // goto LABEL_392;
                    }
                    // goto LABEL_340;
                }
                // goto LABEL_102;
            }
            v100 = NativeSupport.raw(a1, 3, Object.class, 0, v49);
            v100[0] = v59;
            if (Long.class == 0) {
                // goto LABEL_99;
            }
            if (Long.class == 0) {
                // goto LABEL_99;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_99;
            }
            v106 = Long.valueOf();
            v100[1] = v106;
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            v107 = Long.valueOf();
            v100[2] = v107;
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_99;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_99;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_99;
            }
            v111 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            if (Boolean.class == 0) {
                // goto LABEL_99;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_99;
            }
            v450 = (int)(v111.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            if (((int)v450) != 0) {
                if (jl.class == 0) {
                    // goto LABEL_343;
                }
                if (jl.class == 0) {
                    // goto LABEL_343;
                }
                v268 = env;
                if (jl.b == 0) {
                    // goto LABEL_390;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_343;
                }
                v451 = NativeSupport.raw(a1, jl.class, jl.b);
                if (((int)(NativeSupport.raw(32891, v449))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_343;
                    }
                    if (lookup == 0) {
                        // goto LABEL_343;
                    }
                    v271 = Object.lookup();
                    v131 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_309;
                    }
                    v273 = NativeSupport.raw(a1, "\u0001\u0001");
                    // goto LABEL_343;
                    v121 = env;
                    if (Class.class == 0) {
                        // goto LABEL_308;
                    }
                    v275 = NativeSupport.raw(a1, 5, Class.class, 0);
                    v121 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, v275, 0, MethodHandles.Lookup.class);
                    v121 = env;
                    if (String.class == 0) {
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, v275, 1, String.class);
                    v121 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, v275, 2, MethodType.class);
                    v121 = env;
                    if (String.class == 0) {
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, v275, 3, String.class);
                    v121 = env;
                    if (Object[].class == 0) {
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, v275, 4, Object[].class);
                    if (MethodType.class == 0) {
                        // goto LABEL_343;
                    }
                    if (MethodType.methodType == 0) {
                        // goto LABEL_343;
                    }
                    v285 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    // goto LABEL_343;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_343;
                    }
                    v131 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_309;
                    }
                    v441 = NativeSupport.raw(a1, "makeConcatWithConstants");
                    v271.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    if (String.class == 0) {
                        // goto LABEL_343;
                    }
                    v121 = env;
                    if (Class.class == 0) {
                        // goto LABEL_308;
                    }
                    v292 = NativeSupport.raw(a1, 2, Class.class, 0, v441, v285, MethodHandles.Lookup.class);
                    v292[0] = String.class;
                    v292[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_343;
                    }
                    v294 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    v121 = env;
                    if (Object.class == 0) {
                        // goto LABEL_308;
                    }
                    v297 = NativeSupport.raw(a1, 4, Object.class, 0, v292);
                    v297[0] = v271;
                    v297[1] = "makeConcatWithConstants";
                    v297[2] = v294;
                    v297[3] = v273;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_343;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_343;
                    }
                    v449 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_343;
                    }
                    v449 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    v303 = NewGlobalRef(v449);
                    v449 = sub_46EF4360ED20(a1, 32891, v303);
                }
                v121 = env;
                if (Object.class == 0) {
                    // goto LABEL_308;
                }
                v305 = NativeSupport.raw(a1, 2, Object.class, 0);
                v305[0] = v451;
                v305[1] = v451;
                if (InternalUtil.class == 0) {
                    // goto LABEL_343;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_343;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_343;
                }
                v309 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_343;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_343;
                }
                if (((int)(NativeSupport.raw(32892, v449))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_343;
                    }
                    if (lookup == 0) {
                        // goto LABEL_343;
                    }
                    v311 = Object.lookup();
                    // goto LABEL_343;
                    v121 = env;
                    if (Class.class == 0) {
                        // goto LABEL_308;
                    }
                    v313 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v121 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
                    v121 = env;
                    if (String.class == 0) {
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, v313, 1, String.class);
                    v121 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, v313, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_343;
                    }
                    v320 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    // goto LABEL_343;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_343;
                    }
                    v131 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_309;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v453 = v311.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_343;
                    }
                    v268 = env;
                    if (Void.TYPE == 0) {
                        // goto LABEL_390;
                    }
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v121 = env;
                    if (Class.class == 0) {
                        // goto LABEL_308;
                    }
                    v328 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v121 = env;
                    if (Object.class == 0) {
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, v328, 0, Object.class);
                    v328[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_343;
                    }
                    v268 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_390;
                    }
                    v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v328[2] = v335;
                    v328[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_343;
                    }
                    v338 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    v121 = env;
                    if (Object.class == 0) {
                        // label LABEL_308:
                        v361 = NativeSupport.raw(a1);
                        // goto LABEL_344;
                    }
                    v340 = NativeSupport.raw(a1, 3, Object.class, 0, v328, v320);
                    v340[0] = v311;
                    v340[1] = "\u00e6";
                    v340[2] = v338;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_343;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_343;
                    }
                    v449 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_343;
                    }
                    v449 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_343;
                    }
                    v346 = NewGlobalRef(v449);
                    v449 = sub_46EF4360ED20(a1, 32892, v346);
                }
                v121 = env;
                if (Object.class == 0) {
                    // goto LABEL_308;
                }
                v348 = NativeSupport.raw(a1, 4, Object.class, 0, v305);
                v348[0] = v59;
                v348[1] = v309;
                if (Long.class == 0) {
                    // goto LABEL_343;
                }
                if (Long.class == 0) {
                    // goto LABEL_343;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_343;
                }
                v354 = Long.valueOf();
                v348[2] = v354;
                if (NativeSupport.hasException()) {
                    // goto LABEL_343;
                }
                v355 = Long.valueOf();
                v348[3] = v355;
                if (NativeSupport.hasException()) {
                    // goto LABEL_343;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_343;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_343;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_343;
                }
                InternalUtil.invokeSpread();
                v360 = env;
                if (NativeSupport.hasException()) {
                    v361 = NativeSupport.raw(a1);
                    // goto LABEL_344;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_343;
                }
            }
            // goto LABEL_332;
        }
        v61 = Object.lookup();
        v63 = env;
        if (Class.class == 0) {
            // goto LABEL_218;
        }
        v64 = NativeSupport.raw(a1, 3, Class.class, 0);
        v63 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_218;
        }
        NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
        v63 = env;
        if (String.class == 0) {
            // goto LABEL_218;
        }
        NativeSupport.raw(a1, v64, 1, String.class);
        v63 = env;
        if (MethodType.class == 0) {
            // goto LABEL_218;
        }
        NativeSupport.raw(a1, v64, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_99;
        }
        v70 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        // goto LABEL_99;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_99;
        }
        v72 = env;
        if (self.findStatic == 0) {
            v113 = NativeSupport.raw(a1);
            // goto LABEL_100;
        }
        NativeSupport.raw(a1, aBxes);
        v454 = v61.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (Boolean.class == 0) {
            // goto LABEL_99;
        }
        v78 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v63 = env;
        if (Class.class == 0) {
            // goto LABEL_218;
        }
        v80 = NativeSupport.raw(a1, 3, Class.class, 0);
        v63 = env;
        if (Object.class == 0) {
            // goto LABEL_218;
        }
        NativeSupport.raw(a1, v80, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        v78 = env;
        v86 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v80[1] = v86;
        v80[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_99;
        }
        v89 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        v63 = env;
        v91 = NativeSupport.raw(a1, 3, Object.class, 0, v80, v70);
        v91[0] = v61;
        v91[1] = "\u00e6";
        v91[2] = v89;
        v449 = InternalUtil.invokeMethodHandle();
        v449 = InternalUtil.spreadOf();
        v97 = NewGlobalRef(v449);
        v449 = sub_46EF4360ED20(a1, 32889, v97);
        // goto LABEL_86;
        // goto LABEL_99;
        // label LABEL_218:
        v113 = NativeSupport.raw(a1);
        // goto LABEL_100;
        v113 = NativeSupport.raw(a1);
        // goto LABEL_100;
        // label LABEL_99:
        v113 = NativeSupport.exceptionOccurred();
        // label LABEL_100:
        v116 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_311;
        }
        if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
            if ((v113 instanceof Pl) != 0) {
                // label LABEL_346:
                // goto LABEL_347;
            }
            // label LABEL_392:
            Throw(v113);
            return;
        }
        // label LABEL_102:
        if (((int)(NativeSupport.raw(32890, v449))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_343;
            }
            if (lookup == 0) {
                // goto LABEL_343;
            }
            v119 = Object.lookup();
            // goto LABEL_343;
            v121 = env;
            v122 = NativeSupport.raw(a1, 3, Class.class, 0);
            v121 = env;
            NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
            v121 = env;
            NativeSupport.raw(a1, v122, 1, String.class);
            v121 = env;
            NativeSupport.raw(a1, v122, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_343;
            }
            v129 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_343;
            }
            // goto LABEL_343;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_343;
            }
            v131 = env;
            v434 = NativeSupport.raw(a1, aBxes);
            v119.findStatic();
            v137 = env;
            v138 = NativeSupport.raw(a1, 3, Class.class, 0, v434, v129, MethodHandles.Lookup.class);
            v137 = env;
            NativeSupport.raw(a1, v138, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_130;
            }
            v143 = env;
            if (Long.TYPE == 0) {
                v156 = NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v138[1] = v145;
            v138[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_130;
            }
            v148 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            v137 = env;
            v150 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
            v150[0] = v119;
            v150[1] = "Y";
            v150[2] = v148;
            // label LABEL_130:
            v156 = NativeSupport.exceptionOccurred();
            // label LABEL_313:
            if ((v156 instanceof Pl) == 0) {
                Throw(v156);
                return;
            }
            // goto LABEL_347;
            v364 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 32890, v364);
            // goto LABEL_316;
            v156 = NativeSupport.raw(a1);
            // goto LABEL_313;
            v114 = NativeSupport.exceptionOccurred();
            // label LABEL_311:
            // goto LABEL_392;
            // label LABEL_343:
            v361 = NativeSupport.exceptionOccurred();
            // goto LABEL_344;
            // label LABEL_309:
            v361 = NativeSupport.raw(a1);
            // goto LABEL_344;
            // goto LABEL_308;
        }
        // label LABEL_316:
        v366 = env;
        if (Object.class != 0) {
            v367 = NativeSupport.raw(a1, 3, Object.class, 0);
            v367[0] = v156;
            v373 = Long.valueOf();
            v367[1] = v373;
            if (NativeSupport.hasException()) {
                // goto LABEL_343;
            }
            v374 = Long.valueOf();
            v367[2] = v374;
            if (NativeSupport.hasException()) {
                // goto LABEL_343;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_343;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_343;
            }
            v378 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_343;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_343;
            }
            if (v378 != 0) {
                Throw();
                // goto LABEL_343;
            }
            v268 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_343;
            // label LABEL_390:
            v361 = NativeSupport.raw(a1);
            // label LABEL_344:
            v382 = env;
            if ((NativeSupport.raw(a1, v361, Pl.class)) != 0) {
                // goto LABEL_346;
            }
            // goto LABEL_392;
            // label LABEL_391:
            NativeSupport.raw(a1);
            // goto LABEL_392;
            v379 = NativeSupport.exceptionOccurred();
        } else {
            v379 = NativeSupport.raw(a1);
        }
        v382 = env;
        if (Pl.class == 0) {
            // goto LABEL_391;
        }
        if ((NativeSupport.raw(a1, v379, Pl.class)) == 0) {
            // goto LABEL_392;
        }
        // label LABEL_340:
        // label LABEL_347:
        if (((int)(NativeSupport.raw(32895, v449))) == 0) {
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
            v411[1] = "Y";
            v411[2] = v409;
            v449 = InternalUtil.invokeMethodHandle();
            v449 = InternalUtil.spreadOf();
            v417 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 32895, v417);
        }
        v419 = new Object[3];
        v419[0] = v379;
        v424 = Long.valueOf();
        v419[1] = v424;
        v425 = Long.valueOf();
        v419[2] = v425;
        v429 = InternalUtil.invokeSpread();
        if (v429 != 0) {
            Throw();
            return;
        }
        // goto LABEL_387;
    }

    // native EA: 0x46ef3b6ac980  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void G(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x637, ExceptionClear x2388, ExceptionOccurred x2381, GetArrayLength x33, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x186, IsInstanceOf x2371, NewGlobalRef x63, NewIntArray x1, NewObjectArray x253, NewStringUTF x126, SetIntArrayRegion x32, SetObjectArrayElement x637, Throw x2, Throw
        return;
    }

    // native EA: 0x46ef3b70b8d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void E(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x370, ExceptionClear x71, ExceptionOccurred x41, GetArrayLength x17, GetObjectArrayElement x1, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x99, IsInstanceOf x45, NewGlobalRef x36, NewIntArray x1, NewObjectArray x144, NewStringUTF x72, SetIntArrayRegion x16, SetObjectArrayElement x378, Throw x43, ThrowNew x27
        return;
    }

    // native EA: 0x46ef3b722630  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void A(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x349, ExceptionClear x83, ExceptionOccurred x45, GetArrayLength x18, GetObjectArrayElement x1, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x97, IsInstanceOf x51, NewGlobalRef x34, NewIntArray x1, NewObjectArray x136, NewStringUTF x68, SetIntArrayRegion x17, SetObjectArrayElement x348, Throw x47, ThrowNew x26
        return;
    }

    // native EA: 0x46ef3b737a10  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String I(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x756, ExceptionClear x2875, ExceptionOccurred x2866, GetArrayLength x39, GetObjectArrayElement x1, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x221, IsInstanceOf x2816, NewGlobalRef x75, NewIntArray x1, NewObjectArray x300, NewStringUTF x150, SetIntArrayRegion x38, SetObjectArrayElement x756, Throw x2, ThrowNew x41
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b7a9180  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b7a9190  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3b7a9920  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1503;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (jl.d == 0) {
            // goto LABEL_206;
        }
        v158 = jl.d.get(v9);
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
        if (jl.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= jl.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(jl.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(jl.c, v40, 2);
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
        if (jl.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = jl.e.get(v158);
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
            if (((int)(NativeSupport.raw(33002, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 33002, v119);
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
            if (((int)(NativeSupport.raw(33003, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 33003, v125);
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
                        if (((int)(NativeSupport.raw(33004, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6C006A002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 33004, v155);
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
            if (jl.class == 0) {
                // goto LABEL_185;
            }
            if (jl.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (jl.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, jl.class, jl.e);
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
        if (jl.d == 0) {
            // goto LABEL_206;
        }
        v158 = jl.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3b7abc00  ((IJIIJ)I)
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

    // native EA: 0x46ef3b7abd00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = jl.a(v73);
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

    // native EA: 0x46ef3b7ac900  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jl.class == 0) {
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
        if (((int)(NativeSupport.raw(33014, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 33014, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(33016, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 33016, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(33017, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 33017, v86);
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

    // native EA: 0x46ef3b7adb70  ((JJ)I)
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
        if (jl.class == 0) {
            // goto LABEL_138;
        }
        if (jl.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jl.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= jl.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (jl.g[0] != 0) {
            // goto LABEL_7;
        }
        if (jl.class == 0) {
            // goto LABEL_138;
        }
        if (jl.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jl.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= jl.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((jl.f[0] != 0) && ((jl.f[0] instanceof String) != 0)) {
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
                    v62 = ((-43) + ((v5 >> 35) & 0x7F)) + ((((-43) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = jl.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (jl.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = jl.f[0].toCharArray();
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
                        if (jl.class == 0) {
                            break;
                        }
                        if (jl.g == 0) {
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
                        if (jl.g == 0) {
                            // goto LABEL_135;
                        }
                        jl.g[(int)v6] = v50;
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

    // native EA: 0x46ef3b7aea30  (()V)
    // lift confidence: low
    private static void a() {
            long v36;
            long v38;
            long v40;
            long v42;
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
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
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
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            Object[] v336 = new Object[3];
            Object[] v338 = new Object[4];
            Object[] v340 = new Object[4];
            Object[] v342 = new Object[5];
            Object[] v345 = new Object[5];
            Object[] v348 = new Object[5];
            Object[] v350 = new Object[8];
            Object[] v363 = new Object[8];
            Object[] v366 = new Object[8];
            Object[] v369 = new Object[8];
            Object[] v372 = new Object[8];
            Object[] v375 = new Object[8];
            Object[] v378 = new Object[8];
            Object[] v381 = new Object[8];
            Object[] v384 = new Object[8];
            Object[] v387 = new Object[4];
            Object[] v388 = new Object[4];
            Object[] v389 = new Object[8];
            Object[] v391 = new Object[8];
            Object[] v393 = new Object[6];
            Object[] v394 = new Object[6];
            Object[] v395 = new Object[6];
            Object[] v396 = new Object[6];
            Object[] v397 = new Object[6];
            Object[] v398 = new Object[6];
            Object[] v399 = new Object[6];
            Object[] v400 = new Object[6];
            Object[] v401 = new Object[11];

        if (((int)(NativeSupport.raw(33026, v267))) != 0) {
            if (jl.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&0x15006400000069);
            v267 = v40.intern();
            v42 = NewGlobalRef(v267);
            v267 = sub_46EF4360ED20(env, 33026, v42);
            if (jl.f != 0) {
                // label LABEL_7:
                jl.f[0] = v267;
                if (((int)(NativeSupport.raw(33027, v266))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v44 = NativeSupport.newString(stack);
                    v266 = v44.intern();
                    v46 = NewGlobalRef(v266);
                    v266 = sub_46EF4360ED20(env, 33027, v46);
                }
                jl.f[1] = v266;
                if (((int)(NativeSupport.raw(33028, v265))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x400034003E0075);
                    v265 = v47.intern();
                    v49 = NewGlobalRef(v265);
                    v265 = sub_46EF4360ED20(env, 33028, v49);
                }
                jl.f[2] = v265;
                if (((int)(NativeSupport.raw(33030, v264))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&6029334);
                    v264 = v50.intern();
                    v52 = NewGlobalRef(v264);
                    v264 = sub_46EF4360ED20(env, 33030, v52);
                }
                jl.f[3] = v264;
                if (((int)(NativeSupport.raw(33032, v263))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&8323199);
                    v263 = v53.intern();
                    v55 = NewGlobalRef(v263);
                    v263 = sub_46EF4360ED20(env, 33032, v55);
                }
                jl.f[4] = v263;
                if (((int)(NativeSupport.raw(33033, v262))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x7D002E0038001A);
                    v262 = v56.intern();
                    v58 = NewGlobalRef(v262);
                    v262 = sub_46EF4360ED20(env, 33033, v58);
                }
                jl.f[5] = v262;
                if (((int)(NativeSupport.raw(33034, v261))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v261 = v59.intern();
                    v61 = NewGlobalRef(v261);
                    v261 = sub_46EF4360ED20(env, 33034, v61);
                }
                jl.f[6] = v261;
                if (((int)(NativeSupport.raw(33037, v260))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0xE00760002000B);
                    v260 = v62.intern();
                    v64 = NewGlobalRef(v260);
                    v260 = sub_46EF4360ED20(env, 33037, v64);
                }
                jl.f[7] = v260;
                if (((int)(NativeSupport.raw(33038, v259))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&5439589);
                    v259 = v65.intern();
                    v67 = NewGlobalRef(v259);
                    v259 = sub_46EF4360ED20(env, 33038, v67);
                }
                jl.f[8] = v259;
                if (((int)(NativeSupport.raw(33040, v258))) != 0) {
                } else {
                    __rdtsc();
                    v68 = NativeSupport.newString(&0x80019000F0078);
                    v258 = v68.intern();
                    v70 = NewGlobalRef(v258);
                    v258 = sub_46EF4360ED20(env, 33040, v70);
                }
                jl.f[9] = v258;
                if (((int)(NativeSupport.raw(33042, v257))) != 0) {
                } else {
                    __rdtsc();
                    v71 = NativeSupport.newString(&0x5005D00070073);
                    v257 = v71.intern();
                    v73 = NewGlobalRef(v257);
                    v257 = sub_46EF4360ED20(env, 33042, v73);
                }
                jl.f[10] = v257;
                if (((int)(NativeSupport.raw(33043, v256))) != 0) {
                } else {
                    __rdtsc();
                    v74 = NativeSupport.newString(&7602198);
                    v256 = v74.intern();
                    v76 = NewGlobalRef(v256);
                    v256 = sub_46EF4360ED20(env, 33043, v76);
                }
                jl.f[11] = v256;
                if (((int)(NativeSupport.raw(33044, v255))) != 0) {
                } else {
                    __rdtsc();
                    v77 = NativeSupport.newString(&0x6006A00060071);
                    v255 = v77.intern();
                    v79 = NewGlobalRef(v255);
                    v255 = sub_46EF4360ED20(env, 33044, v79);
                }
                jl.f[12] = v255;
                if (((int)(NativeSupport.raw(33045, v254))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v254 = v80.intern();
                    v82 = NewGlobalRef(v254);
                    v254 = sub_46EF4360ED20(env, 33045, v82);
                }
                jl.f[13] = v254;
                jl.f[14] = Void.TYPE;
                if (((int)(NativeSupport.raw(33048, v253))) != 0) {
                    if (jl.g != 0) {
                        // label LABEL_56:
                        jl.g[14] = v253;
                        if (((int)(NativeSupport.raw(33049, v252))) != 0) {
                        } else {
                            __rdtsc();
                            v86 = NativeSupport.newString(&0x36007F00770034);
                            v252 = v86.intern();
                            v88 = NewGlobalRef(v252);
                            v252 = sub_46EF4360ED20(env, 33049, v88);
                        }
                        jl.f[15] = v252;
                        jl.f[16] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(33051, v251))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v36 = NativeSupport.newString(stack);
                            v251 = v36.intern();
                            v38 = NewGlobalRef(v251);
                            v251 = sub_46EF4360ED20(env, 33051, v38);
                        }
                        if (jl.g != 0) {
                            jl.g[16] = v251;
                            if (((int)(NativeSupport.raw(33053, v250))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x47002D0061002E);
                                v250 = v89.intern();
                                v91 = NewGlobalRef(v250);
                                v250 = sub_46EF4360ED20(env, 33053, v91);
                            }
                            jl.f[17] = v250;
                            if (((int)(NativeSupport.raw(33054, v249))) != 0) {
                            } else {
                                __rdtsc();
                                v93 = NativeSupport.newString(&0x6C0007002A0014);
                                v249 = v93.intern();
                                v95 = NewGlobalRef(v249);
                                v249 = sub_46EF4360ED20(env, 33054, v95);
                            }
                            jl.f[18] = v249;
                            if (((int)(NativeSupport.raw(33055, v248))) != 0) {
                            } else {
                                __rdtsc();
                                v97 = NativeSupport.newString(&0x6B00770005007C);
                                v248 = v97.intern();
                                v99 = NewGlobalRef(v248);
                                v248 = sub_46EF4360ED20(env, 33055, v99);
                            }
                            jl.f[19] = v248;
                            if (((int)(NativeSupport.raw(33057, v247))) != 0) {
                            } else {
                                __rdtsc();
                                v101 = NativeSupport.newString(&0x24004D00690017);
                                v247 = v101.intern();
                                v103 = NewGlobalRef(v247);
                                v247 = sub_46EF4360ED20(env, 33057, v103);
                            }
                            jl.f[20] = v247;
                            if (((int)(NativeSupport.raw(33058, v246))) != 0) {
                            } else {
                                __rdtsc();
                                v105 = NativeSupport.newString(&6291499);
                                v246 = v105.intern();
                                v107 = NewGlobalRef(v246);
                                v246 = sub_46EF4360ED20(env, 33058, v107);
                            }
                            jl.f[21] = v246;
                            jl.f[22] = Integer.TYPE;
                            if (((int)(NativeSupport.raw(33060, v245))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v116 = NativeSupport.newString(stack);
                                v245 = v116.intern();
                                v118 = NewGlobalRef(v245);
                                v245 = sub_46EF4360ED20(env, 33060, v118);
                            }
                            if (jl.g != 0) {
                                jl.g[22] = v245;
                                if (((int)(NativeSupport.raw(33061, v244))) != 0) {
                                } else {
                                    __rdtsc();
                                    v120 = NativeSupport.newString(&0x730044006C0074);
                                    v244 = v120.intern();
                                    v122 = NewGlobalRef(v244);
                                    v244 = sub_46EF4360ED20(env, 33061, v122);
                                }
                                jl.f[23] = v244;
                                if (((int)(NativeSupport.raw(33063, v243))) != 0) {
                                } else {
                                    __rdtsc();
                                    v124 = NativeSupport.newString(&0x7F0042001B005A);
                                    v243 = v124.intern();
                                    v126 = NewGlobalRef(v243);
                                    v243 = sub_46EF4360ED20(env, 33063, v126);
                                }
                                jl.f[24] = v243;
                                if (((int)(NativeSupport.raw(33064, v242))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v128 = NativeSupport.newString(stack);
                                    v242 = v128.intern();
                                    v130 = NewGlobalRef(v242);
                                    v242 = sub_46EF4360ED20(env, 33064, v130);
                                }
                                jl.f[25] = v242;
                                if (((int)(NativeSupport.raw(33066, v241))) != 0) {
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
                                    v132 = NativeSupport.newString(stack);
                                    v241 = v132.intern();
                                    v134 = NewGlobalRef(v241);
                                    v241 = sub_46EF4360ED20(env, 33066, v134);
                                }
                                jl.f[26] = v241;
                                if (((int)(NativeSupport.raw(33068, v240))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v136 = NativeSupport.newString(stack);
                                    v240 = v136.intern();
                                    v138 = NewGlobalRef(v240);
                                    v240 = sub_46EF4360ED20(env, 33068, v138);
                                }
                                jl.f[27] = v240;
                                if (((int)(NativeSupport.raw(33071, v239))) != 0) {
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
                                    v140 = NativeSupport.newString(stack);
                                    v239 = v140.intern();
                                    v142 = NewGlobalRef(v239);
                                    v239 = sub_46EF4360ED20(env, 33071, v142);
                                }
                                jl.f[28] = v239;
                                if (((int)(NativeSupport.raw(33072, v238))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v144 = NativeSupport.newString(stack);
                                    v238 = v144.intern();
                                    v146 = NewGlobalRef(v238);
                                    v238 = sub_46EF4360ED20(env, 33072, v146);
                                }
                                jl.f[29] = v238;
                                if (((int)(NativeSupport.raw(33075, v237))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v148 = NativeSupport.newString(stack);
                                    v237 = v148.intern();
                                    v150 = NewGlobalRef(v237);
                                    v237 = sub_46EF4360ED20(env, 33075, v150);
                                }
                                jl.f[30] = v237;
                                if (((int)(NativeSupport.raw(33076, v236))) != 0) {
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
                                    v152 = NativeSupport.newString(stack);
                                    v236 = v152.intern();
                                    v154 = NewGlobalRef(v236);
                                    v236 = sub_46EF4360ED20(env, 33076, v154);
                                }
                                jl.f[31] = v236;
                                if (((int)(NativeSupport.raw(33079, v235))) != 0) {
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
                                    v156 = NativeSupport.newString(stack);
                                    v235 = v156.intern();
                                    v158 = NewGlobalRef(v235);
                                    v235 = sub_46EF4360ED20(env, 33079, v158);
                                }
                                jl.f[32] = v235;
                                if (((int)(NativeSupport.raw(33082, v234))) != 0) {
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
                                    v160 = NativeSupport.newString(stack);
                                    v234 = v160.intern();
                                    v162 = NewGlobalRef(v234);
                                    v234 = sub_46EF4360ED20(env, 33082, v162);
                                }
                                jl.f[33] = v234;
                                if (((int)(NativeSupport.raw(33083, v233))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v164 = NativeSupport.newString(stack);
                                    v233 = v164.intern();
                                    v166 = NewGlobalRef(v233);
                                    v233 = sub_46EF4360ED20(env, 33083, v166);
                                }
                                jl.f[34] = v233;
                                if (((int)(NativeSupport.raw(33086, v232))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v168 = NativeSupport.newString(stack);
                                    v232 = v168.intern();
                                    v170 = NewGlobalRef(v232);
                                    v232 = sub_46EF4360ED20(env, 33086, v170);
                                }
                                jl.f[35] = v232;
                                if (((int)(NativeSupport.raw(33087, v231))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v172 = NativeSupport.newString(stack);
                                    v231 = v172.intern();
                                    v174 = NewGlobalRef(v231);
                                    v231 = sub_46EF4360ED20(env, 33087, v174);
                                }
                                jl.f[36] = v231;
                                if (((int)(NativeSupport.raw(33089, v230))) != 0) {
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
                                    v176 = NativeSupport.newString(stack);
                                    v230 = v176.intern();
                                    v178 = NewGlobalRef(v230);
                                    v230 = sub_46EF4360ED20(env, 33089, v178);
                                }
                                jl.f[37] = v230;
                                if (((int)(NativeSupport.raw(33091, v229))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v180 = NativeSupport.newString(stack);
                                    v229 = v180.intern();
                                    v182 = NewGlobalRef(v229);
                                    v229 = sub_46EF4360ED20(env, 33091, v182);
                                }
                                jl.f[38] = v229;
                                if (((int)(NativeSupport.raw(33094, v228))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v184 = NativeSupport.newString(stack);
                                    v228 = v184.intern();
                                    v186 = NewGlobalRef(v228);
                                    v228 = sub_46EF4360ED20(env, 33094, v186);
                                }
                                jl.f[39] = v228;
                                if (((int)(NativeSupport.raw(33095, v227))) != 0) {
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
                                    v188 = NativeSupport.newString(stack);
                                    v227 = v188.intern();
                                    v190 = NewGlobalRef(v227);
                                    v227 = sub_46EF4360ED20(env, 33095, v190);
                                }
                                jl.f[40] = v227;
                                if (((int)(NativeSupport.raw(33099, v226))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v192 = NativeSupport.newString(stack);
                                    v226 = v192.intern();
                                    v194 = NewGlobalRef(v226);
                                    v226 = sub_46EF4360ED20(env, 33099, v194);
                                }
                                jl.f[41] = v226;
                                if (((int)(NativeSupport.raw(33101, v225))) != 0) {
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
                                    v196 = NativeSupport.newString(stack);
                                    v225 = v196.intern();
                                    v198 = NewGlobalRef(v225);
                                    v225 = sub_46EF4360ED20(env, 33101, v198);
                                }
                                jl.f[42] = v225;
                                if (((int)(NativeSupport.raw(33103, v224))) != 0) {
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
                                    v200 = NativeSupport.newString(stack);
                                    v224 = v200.intern();
                                    v202 = NewGlobalRef(v224);
                                    v224 = sub_46EF4360ED20(env, 33103, v202);
                                }
                                jl.f[43] = v224;
                                if (((int)(NativeSupport.raw(33105, v223))) != 0) {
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
                                    v204 = NativeSupport.newString(stack);
                                    v223 = v204.intern();
                                    v206 = NewGlobalRef(v223);
                                    v223 = sub_46EF4360ED20(env, 33105, v206);
                                }
                                jl.f[44] = v223;
                                if (((int)(NativeSupport.raw(33107, v222))) != 0) {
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
                                    v208 = NativeSupport.newString(&0x6D002900450073);
                                    v222 = v208.intern();
                                    v210 = NewGlobalRef(v222);
                                    v222 = sub_46EF4360ED20(env, 33107, v210);
                                }
                                jl.f[45] = v222;
                                if (((int)(NativeSupport.raw(33110, v221))) != 0) {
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
                                    v212 = NativeSupport.newString(stack);
                                    v221 = v212.intern();
                                    v214 = NewGlobalRef(v221);
                                    v221 = sub_46EF4360ED20(env, 33110, v214);
                                }
                                jl.f[46] = v221;
                                if (((int)(NativeSupport.raw(33111, v220))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v216 = NativeSupport.newString(stack);
                                    v220 = v216.intern();
                                    v218 = NewGlobalRef(v220);
                                    v220 = sub_46EF4360ED20(env, 33111, v218);
                                }
                                jl.f[47] = v220;
                                return;
                            }
        }
                        // label LABEL_196:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v253 = v83.intern();
                    v85 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(env, 33048, v85);
                    if (jl.g != 0) {
                        // goto LABEL_56;
                    }
                }
                // goto LABEL_196;
            }
        }
        // goto LABEL_196;
    }

    // native EA: 0x46ef3b7b3920  ((JJ)Ljava/lang/Class;)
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

        v53 = jl.a(arg0);
        v54 = v53;
        if (jl.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= jl.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((jl.f[0] == 0) || (v15 = jl.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((jl.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (jl.class == 0) {
            // goto LABEL_41;
        }
        if (jl.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (jl.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, jl.class, jl.g);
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
        if (jl.class == 0) {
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
        if (jl.class == 0) {
            // goto LABEL_41;
        }
        if (jl.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, jl.class, jl.f);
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

    // native EA: 0x46ef3b7b4100  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b7b4580  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (jl.class == 0) {
            // goto LABEL_4;
        }
        if (jl.a == 0) {
            // goto LABEL_4;
        }
        v30 = jl.a(arg0);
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
                if (jl.class == 0) {
                    // goto LABEL_4;
                }
                if (jl.b == 0) {
                    // goto LABEL_4;
                }
                v30 = jl.b(v30);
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

    // native EA: 0x46ef3b7c0710  ((JJ)Ljava/lang/reflect/Field;)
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

        if (jl.class == 0) {
            // goto LABEL_4;
        }
        if (jl.a == 0) {
            // goto LABEL_4;
        }
        v150 = jl.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jl.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (jl.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= jl.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (jl.f[0] != 0) {
            v16 = jl.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (jl.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (jl.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < jl.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (jl.g[0] != 0) {
                        v150 = jl.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (jl.g[0] != 0) {
                            v150 = jl.g[0].substring(v151);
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
                            if (jl.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jl.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = jl.b(v150);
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
                            if (jl.g[0] != 0) {
                                v150 = jl.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (jl.g[0] != 0) {
                                    v150 = jl.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (jl.g[0] != 0) {
                                        v150 = jl.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = jl.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (jl.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = jl.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (jl.f == 0) {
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
                                                if (jl.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                jl.f[(int)v151] = v124;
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
                                                        if (jl.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (jl.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = jl.b(v150);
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
                                            if (jl.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jl.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(33160, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 33160, v94);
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
                                                if (((int)(NativeSupport.raw(33183, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 33183, v148);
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
                                            if (jl.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jl.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = jl.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (jl.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (jl.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = jl.b(&0x18CE45682C0E9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = jl.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (jl.class == 0) {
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
        v108 = jl.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (jl.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = jl.f[0].getKey();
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

    // native EA: 0x46ef3b7b4960  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b7b50e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (jl.class == 0) {
            // goto LABEL_4;
        }
        if (jl.a == 0) {
            // goto LABEL_4;
        }
        v37 = jl.a(arg0);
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
                if (jl.class == 0) {
                    // goto LABEL_4;
                }
                if (jl.b == 0) {
                    // goto LABEL_4;
                }
                v37 = jl.b(v37);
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

    // native EA: 0x46ef3b7b5540  ((JJ)Ljava/lang/reflect/Method;)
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

        if (jl.class == 0) {
            // goto LABEL_4;
        }
        if (jl.a == 0) {
            // goto LABEL_4;
        }
        v315 = jl.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jl.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (jl.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= jl.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((jl.f[0] == 0) || (v16 = jl.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = jl.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (jl.f[0] != 0) {
                v315 = jl.f[0].getKey();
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
        if (jl.class == 0) {
            // goto LABEL_4;
        }
        if (jl.b == 0) {
            // goto LABEL_4;
        }
        v315 = jl.b(v315);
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
                if (jl.class == 0) {
                    // goto LABEL_4;
                }
                if (jl.b == 0) {
                    // goto LABEL_4;
                }
                v315 = jl.b(v315);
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
        if (jl.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (jl.a == 0) {
                // goto LABEL_4;
            }
            v315 = jl.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(33132, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 33132, v105);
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
                v315 = jl.b(&0x18CE45682C0E9);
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
                            if (jl.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jl.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = jl.b(v315);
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
                        if (jl.f == 0) {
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
                        if (jl.f == 0) {
                            // goto LABEL_289;
                        }
                        jl.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(33134, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 33134, v172);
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
                        if (((int)(NativeSupport.raw(33135, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 33135, v197);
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
                        if (jl.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jl.f[0].getName();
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
                        if (jl.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jl.f[0].getName();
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
                                if (((int)(NativeSupport.raw(33136, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 33136, v223);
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
                        if (jl.class == 0) {
                            // goto LABEL_4;
                        }
                        if (jl.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = jl.b(&0x18CE45682C0E9);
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
            if (jl.class == 0) {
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

    // native EA: 0x46ef3b7b8a60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 195)) > 0x36) || (, !(_bittest64(&0x40000400000001, (int)(v139 + 61))))) {
            if (((int)v139) != 72) {
                if (jl.class == 0) {
                    // goto LABEL_19;
                }
                if (jl.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (jl.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, jl.class, jl.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (jl.f == 0) {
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
                v139 = NativeSupport.raw(a1, jl.class, jl.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (jl.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, jl.class, jl.a, arg4);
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
                                        if (v139 == 230) {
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
        if (jl.class == 0) {
            // goto LABEL_19;
        }
        if (jl.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, jl.class, jl.c, arg4);
        v20 = env;
        if (jl.f == 0) {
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
        v139 = NativeSupport.raw(a1, jl.class, jl.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (jl.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, jl.class, jl.a, arg4);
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
                            case 72:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 195:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 249:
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
        if (((int)(NativeSupport.raw(33144, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 33144, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(33145, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 33145, v111);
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
        if (((int)(NativeSupport.raw(33146, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 33146, v114);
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

    // native EA: 0x46ef3b7ba870  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = jl.a(arg0);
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

    // native EA: 0x46ef3b7baef0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jl.class == 0) {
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
        if (jl.class == 0) {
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
        if (((int)(NativeSupport.raw(33150, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 33150, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(33151, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 33151, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(33153, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 33153, v79);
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
            super.<init>(v86, jl.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b7bc0a0  (()V)
    // lift confidence: low
    private static void _928e2334f3ccb3876c3d183744636da9() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v88;
            long v93;
            long v94;
            long v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v111;
            int v112;
            long v116;
            int v117;
            long v125;
            long v130;
            long v132;
            long v133;
            long v135;
            long v146;
            long v147;
            long v149;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            int v170;
            int v179;
            int v184;
            int v186;
            int v188;
            long v190;
            int v191;
            long v193;
            int v194;
            long v196;
            int v197;
            long v199;
            int v200;
            int v202;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v213;
            int v214;
            long v215;
            int v216;
            long v217;
            int v218;
            long v219;
            int v220;
            long v221;
            int v226;
            long v233;
            long v238;
            long v240;
            long v242;
            long v243;
            long v245;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            int v266;
            int v269;
            long v278;
            long v285;
            long v286;
            long v287;
            long v288;
            long v292;
            long v293;
            long v306;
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
            int v365;
            int v368;
            Object[] v369 = new Object[2];
            Object[] v371 = new Object[2];
            Object[] v373 = new Object[2];
            Object[] v375 = new Object[2];
            Object[] v376 = new Object[4];
            Object[] v378 = new Object[4];
            Object[] v379 = new Object[6];
            Object[] v380 = new Object[117];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v285 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v285 == 0) {
            // goto LABEL_317;
        }
        v285 = v285.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.UH == 0) {
            // goto LABEL_4;
        }
        v285 = odd.UH(v285);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jl.class == 0) {
            // goto LABEL_4;
        }
        if (jl.a == 0) {
            // goto LABEL_4;
        }
        jl.a = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 48;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v285 = new Object[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (jl.f == 0) {
            // goto LABEL_4;
        }
        jl.f = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 48;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v285 = new String[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (jl.g == 0) {
            // goto LABEL_4;
        }
        jl.g = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jl.a == 0) {
            // goto LABEL_4;
        }
        jl.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jl.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = jl.a ^ 0x389DF51821F5;
        if (((int)(NativeSupport.raw(33162, v318))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v318 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v318);
            v24 = sub_46EF4360ED20(env, 33162, v44);
        }
        v285 = Cipher.getInstance(v24);
        v286 = (int)(((int)(v285 >>> 32)) >>> 32);
        v286 = 2;
        if (((int)(NativeSupport.raw(33163, v317))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v317 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v317);
            v29 = sub_46EF4360ED20(env, 33163, v47);
        }
        v287.m256i_i64[0] = v29;
        v287.m256i_i64[0] = SecretKeyFactory.getInstance(v287);
        v287.m256i_i32[2] = 8;
        v33 = new byte[8];
        v287.m256i_i64[1] = v33;
        if (v33 != 0) {
            v287.m256i_i64[2] = v33;
            v287.m256i_i32[6] = 0;
            v35 = HIBYTE(jl.a);
            v288 = (int)(((int)(v35 >>> 32)) >>> 32);
            v306 = (byte)v35;
            v288 = (byte)v35;
            if ((v287.m256i_i32[6] >= v33.length) || (v287.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v287.m256i_u32[6], 1, v288);
            do {
                v287.m256i_i64[2] = v287.m256i_i64[1];
                v287.m256i_i32[6] = 1;
                v288 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v287.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v287.m256i_i64[1].length;
                if ((v287.m256i_i32[6] >= v52) || (v287.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                if (0 >= 0xFF) {
                    v368 = *v287.m256i_i8;
                    *v287.m256i_i8 = v368;
                } else {
                    v49 = 0 + 1;
                }
                v287.m256i_i32[4] = ++v39;
                v287.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = new DESKeySpec();
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v287.m256i_u64[2]) = *(v287.m256i_u64[1]);
            v287.m256i_i64[1] = v287.m256i_i64[3];
            v287.m256i_i64[2] = v287.m256i_i64[3];
            v287.m256i_i64[3] = v287.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v287.m256i_i64[0] = v287.m256i_i64[0].generateSecret(v287.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v287.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v59;
            v287.m256i_i32[6] = 8;
            v287.m256i_i64[3] = new byte[8];
            if (v287.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v285.init(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(33164, v316))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v316 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v316);
                v64 = sub_46EF4360ED20(env, 33164, v79);
            }
            v286 = -1;
            if (((int)(NativeSupport.raw(33165, v315))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v315 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v315);
                v65 = sub_46EF4360ED20(env, 33165, v82);
            }
            v287.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v286 = v64.getBytes(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v287.m256i_i64[0] = v286;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v286 = v285.doFinal(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (jl.class == 0) {
                // goto LABEL_4;
            }
            if (jl.a == 0) {
                // goto LABEL_4;
            }
            v286 = jl.a(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v286 == 0) {
                // goto LABEL_317;
            }
            v286 = v286.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (jl.class == 0) {
                // goto LABEL_4;
            }
            if (jl.b == 0) {
                // goto LABEL_4;
            }
            jl.b = v286;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v88 = new HashMap();
            if (v88 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (jl.class == 0) {
                // goto LABEL_4;
            }
            if (jl.e == 0) {
                // goto LABEL_4;
            }
            jl.e = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(33167, v314))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v94 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v314 = v94.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v96 = NewGlobalRef(v314);
                v93 = sub_46EF4360ED20(env, 33167, v96);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v285 = Cipher.getInstance(v93);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v286 = (int)(((int)(v285 >>> 32)) >>> 32);
            v286 = 2;
            if (((int)(NativeSupport.raw(33168, v313))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v313 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v313);
                v101 = sub_46EF4360ED20(env, 33168, v104);
            }
            v287.m256i_i64[0] = v101;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[0] = SecretKeyFactory.getInstance(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v287.m256i_i32[2] = 8;
            v108 = new byte[8];
            v287.m256i_i64[1] = v108;
            if (v108 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v108;
            v287.m256i_i32[6] = 0;
            v288 = __PAIR64__((int)(v35 >>> 32), v306);
            if ((v287.m256i_i32[6] >= v108.length) || (v287.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v108, v287.m256i_u32[6], 1, v288);
            do {
                v287.m256i_i64[2] = v287.m256i_i64[1];
                v287.m256i_i32[6] = 1;
                v116 = ((long)(v23 << 8)) >> 56;
                v288 = (int)(((int)(v116 >>> 32)) >>> 32);
                v288 = (byte)v116;
                if (v287.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v117 = v287.m256i_i64[1].length;
                if ((v287.m256i_i32[6] >= v117) || (v287.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                if (v76 >= 0xFF) {
                    v365 = *v287.m256i_i8;
                    *v287.m256i_i8 = v365;
                } else {
                    ++v76;
                }
                v287.m256i_i32[4] = ++v112;
                v287.m256i_i32[6] = 8;
                v111 = 8 + 8;
                v292 = 0;
            } while (v111 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = new DESKeySpec();
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v287.m256i_u64[2]) = *(v287.m256i_u64[1]);
            v287.m256i_i64[1] = v287.m256i_i64[3];
            v287.m256i_i64[2] = v287.m256i_i64[3];
            v287.m256i_i64[3] = v287.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v287.m256i_i64[0] = v287.m256i_i64[0].generateSecret(v287.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v125 = new IvParameterSpec();
            v287.m256i_i64[1] = v125;
            if (v125 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v125;
            v287.m256i_i32[6] = 8;
            v287.m256i_i64[3] = new byte[8];
            if (v287.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v285.init(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v285 = 56;
            v130 = new long[56];
            if (v130 == 0) {
                // goto LABEL_4;
            }
            v285 = 0;
            if (((int)(NativeSupport.raw(33169, v312))) != 0) {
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
                v133 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v312 = v133.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v135 = NewGlobalRef(v312);
                v132 = sub_46EF4360ED20(env, 33169, v135);
            }
            v285 = sub_46EF4360F510(env, v132);
            v286 = 0;
            v287.m256i_i32[0] = 8;
            // label LABEL_178:
            v293 = v285;
            v292 = 8;
            if (v132 == 0) {
                // goto LABEL_317;
            }
            v285 = v132.substring(v286);
            if (((int)(NativeSupport.raw(33177, v311))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v147 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v311 = v147.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v149 = NewGlobalRef(v311);
                v146 = sub_46EF4360ED20(env, 33177, v149);
            }
            if (v285 != 0) {
                v285 = v285.getBytes(v146);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v286 = 0;
                v287.m256i_i64[0] = v285;
                v287.m256i_i32[2] = 0;
                if (v285 != 0) {
                    if ((v287.m256i_i32[2] < v285.length) && (v287.m256i_i32[2] >= 0)) {
                        v153 = GetPrimitiveArrayCritical(v285, 0);
                        v287.m256i_i32[0] = *(v153 + v287.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v285, v153, 2);
                        v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                        v287.m256i_i64[1] = v285;
                        v287.m256i_i32[4] = 1;
                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                            v155 = GetPrimitiveArrayCritical(v285, 0);
                            v287.m256i_i32[2] = *(v155 + v287.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v285, v155, 2);
                            v287.m256i_i64[2] = 2;
                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                            v287.m256i_i64[1] = v285;
                            if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                v157 = GetPrimitiveArrayCritical(v285, 0);
                                v287.m256i_i32[2] = *(v157 + v287.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v285, v157, 2);
                                v287.m256i_i64[2] = 3;
                                v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                v287.m256i_i64[1] = v285;
                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                    v159 = GetPrimitiveArrayCritical(v285, 0);
                                    v287.m256i_i32[2] = *(v159 + v287.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v285, v159, 2);
                                    v287.m256i_i64[2] = 4;
                                    v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                    v287.m256i_i64[1] = v285;
                                    if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                        v161 = GetPrimitiveArrayCritical(v285, 0);
                                        v287.m256i_i32[2] = *(v161 + v287.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v285, v161, 2);
                                        v287.m256i_i64[2] = 5;
                                        v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                        v287.m256i_i64[1] = v285;
                                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                            v163 = GetPrimitiveArrayCritical(v285, 0);
                                            v287.m256i_i32[2] = *(v163 + v287.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v285, v163, 2);
                                            v287.m256i_i64[2] = 6;
                                            v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                            v287.m256i_i64[1] = v285;
                                            if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                v165 = GetPrimitiveArrayCritical(v285, 0);
                                                v287.m256i_i32[2] = *(v165 + v287.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v285, v165, 2);
                                                v287.m256i_i64[2] = 7;
                                                v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                v287.m256i_i64[1] = v285;
                                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                    v167 = GetPrimitiveArrayCritical(v285, 0);
                                                    v287.m256i_i32[2] = *(v167 + v287.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v285, v167, 2);
                                                    v287.m256i_i64[0] = v287.m256i_u8[8];
                                                    v287.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                    v287.m256i_i64[0] = v287.m256i_i64[2];
                                                    v287.m256i_i32[2] = 8;
                                                    v169 = new byte[8];
                                                    v287.m256i_i64[1] = v169;
                                                    if (v169 != 0) {
                                                        v170 = 0 + 1;
                                                        while (1) {
                                                            v306 = v292;
                                                            v293 = v293;
                                                            v287.m256i_i64[2] = v169;
                                                            v287.m256i_i32[6] = 0;
                                                            v288 = (int)(SHIBYTE(v287.m256i_i64[1]));
                                                            v184 = jni_558(env);
                                                            if (v287.m256i_i32[6] >= v184) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v169, v287.m256i_u32[6], 1, v288, String.class);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 1;
                                                            v288 = (int)(SBYTE6(v287.m256i_i64[1]));
                                                            v186 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v186) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 2;
                                                            v288 = (int)(SBYTE5(v287.m256i_i64[1]));
                                                            v188 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v188) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 3;
                                                            v190 = (int)(v287.m256i_i64[1] >>> 32);
                                                            v190 = SBYTE4(v287.m256i_i64[1]);
                                                            v191 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v190);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 4;
                                                            v193 = v287.m256i_i64[1] >> 24;
                                                            v193 = SBYTE3(v287.m256i_i64[1]);
                                                            v194 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v194) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v193);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 5;
                                                            v196 = v287.m256i_i64[1] >> 16;
                                                            v196 = SBYTE2(v287.m256i_i64[1]);
                                                            v197 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v197) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v196);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 6;
                                                            v199 = v287.m256i_i64[1] >> 8;
                                                            v199 = SBYTE1(v287.m256i_i64[1]);
                                                            v200 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v200) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v199);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 7;
                                                            v288 = (int)(((int)(v287.m256i_i64[1] >>> 32)) >>> 32);
                                                            v288 = (byte)v287.m256i_i64[1];
                                                            v202 = v287.m256i_i64[1].length;
                                                            if ((v287.m256i_i32[6] >= v202) || (v287.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[1] = v285;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v287.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v287.m256i_i64[1] = v287.m256i_i64[1].doFinal(v287.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v287.m256i_i32[4] = 0;
                                                            if (v287.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v206 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[4] >= v206) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[2] = *(v207 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v207, 2);
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u32[2]) << 56;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 1;
                                                            v208 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v208) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v209 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v209, 2);
                                                            v287.m256i_i64[3] = 2;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 48;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v210 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v210) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v211 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v211, 2);
                                                            v287.m256i_i64[3] = 3;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 40;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v212 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v212) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v213 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v213 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v213, 2);
                                                            v287.m256i_i64[3] = 4;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 32;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v214 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v214) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v215 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v215 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v215, 2);
                                                            v287.m256i_i64[3] = 5;
                                                            v287.m256i_i64[1] = (int)(v287.m256i_i32[4] << 24);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v216 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v216) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v217 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v217 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v217, 2);
                                                            v287.m256i_i64[3] = 6;
                                                            v287.m256i_i64[1] = v287.m256i_u8[16] << 16;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v218 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v218) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v219 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v219 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v219, 2);
                                                            v287.m256i_i64[3] = 7;
                                                            v287.m256i_i64[1] = (int)(v287.m256i_i16[8] << 8);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v220 = v287.m256i_i64[1].length;
                                                            if ((v287.m256i_i32[6] >= v220) || (v287.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v221 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v221 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v221, 2);
                                                            v287.m256i_i64[3] = 255;
                                                            v287.m256i_i64[1] = v287.m256i_u8[16];
                                                            *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                            v287.m256i_i64[0] = v287.m256i_i64[2];
                                                            if (v292 >= 0xFF) {
                                                            } else {
                                                                v226 = v292 + 1;
                                                            }
                                                            if (v287.m256i_i32[2] != 0) {
                                                                if (v130 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v286) >= v130.length) || (((int)v286) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v286, 1, v287.m256i_i64[0], Cipher.class);
                                                                v285 = v306;
                                                                v286 = v293;
                                                                if (((int)v306) < ((int)v293)) {
                                                                    if (v226 == 255) {
                                                                    } else {
                                                                        v266 = v226 + 1;
                                                                    }
                                                                    v286 = v306;
                                                                    v269 = v306 + 8;
                                                                    v287.m256i_i32[0] = v306 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(33179, v310))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v238 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v310 = v238.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = NewGlobalRef(v310);
                                                                    v233 = sub_46EF4360ED20(env, 33179, v240);
                                                                }
                                                                v285 = sub_46EF4360F510(env, v233);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v285 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v233) >= v285.length) || (((int)v233) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v233, 1, v287.m256i_i64[0], String.class);
                                                                v285 = v306;
                                                                v286 = v293;
                                                                if (((int)v306) >= ((int)v293)) {
                                                                    jl.c = v130;
                                                                    v278 = new ConcurrentHashMap();
                                                                    if (v278 != 0) {
                                                                        if (v278 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        jl.d = v278;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v226 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v226;
                                                            }
                                                            // label LABEL_269:
                                                            v292 = 0;
                                                            v293 = v293;
                                                            v286 = v306;
                                                            v179 = v306 + 8;
                                                            v287.m256i_i32[0] = v179;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v132 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285 = v132.substring(v286);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(33180, v309))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v243 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v309 = v243.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v245 = NewGlobalRef(v309);
                                                                v242 = sub_46EF4360ED20(env, 33180, v245);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v285 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285 = v285.getBytes(v242);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v286 = v170;
                                                            v287.m256i_i64[0] = v285;
                                                            v287.m256i_i32[2] = 0;
                                                            if (v285 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v287.m256i_i32[2] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v248 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[0] = *(v248 + v287.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v285, v248, 2);
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                                                            v287.m256i_i64[1] = v285;
                                                            v287.m256i_i32[4] = 1;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v250 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v250, 2);
                                                            v287.m256i_i64[2] = 2;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v252 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v252, 2);
                                                            v287.m256i_i64[2] = 3;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v254 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v254, 2);
                                                            v287.m256i_i64[2] = 4;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v256 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v256, 2);
                                                            v287.m256i_i64[2] = 5;
                                                            v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v258 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v258, 2);
                                                            v287.m256i_i64[2] = 6;
                                                            v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v260 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v260, 2);
                                                            v287.m256i_i64[2] = 7;
                                                            v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                            v287.m256i_i64[1] = v285;
                                                            if ((v287.m256i_i32[4] >= v285.length) || (v287.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v262 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v262, 2);
                                                            *v287.m256i_i8 = v287.m256i_u8[8] | ((int)v287.m256i_u64[0]);
                                                            *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                            v287.m256i_i64[0] = v287.m256i_i64[2];
                                                            v287.m256i_i32[2] = 8;
                                                            v287.m256i_i64[1] = new byte[8];
                                                            v170 = v170 + 1;
                                                            if (v287.m256i_i64[1] == 0) {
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
                    // goto LABEL_305;
                }
            }
            // label LABEL_317:
            // label LABEL_318:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
