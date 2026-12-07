package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/y5
public class y5 {

    private static String[] w; // [Ljava/lang/String;
    private static int R; // I
    public LM D; // La/LM;
     LM l; // La/LM;
    public LA g; // La/LA;
     HO N; // La/HO;
    public HO P; // La/HO;
    public SW X; // La/SW;
    public HO t; // La/HO;
    private Runnable n; // Ljava/lang/Runnable;
    private AG Q; // La/AG;
    private int J; // I
    private int o; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public y5(Uj arg0, Oz arg1, Runnable arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42d4c1a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void B(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x5, CallVoidMethodA x4, ExceptionCheck x214, ExceptionClear x9, ExceptionOccurred x24, GetArrayLength x2, GetIntField x1, GetObjectArrayElement x2, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x10, NewGlobalRef x17, NewObjectArray x72, NewStringUTF x34, PopLocalFrame x1, SetIntField x1, SetObj
        return;
    }

    // native EA: 0x46ef42d57f40  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void E(Object[] arg0) {
            byte v7;
            long v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            long v50;
            long v55;
            long v56;
            long v62;
            long v69;
            long v74;
            long v75;
            long v82;
            long v90;
            long v92;
            long v98;
            long v106;
            long v116;
            long v118;
            long v124;
            long v126;
            long v131;
            long v132;
            long v139;
            long v141;
            long v147;
            long v154;
            long v166;
            long v167;
            long v173;
            long v175;
            long v179;
            long v184;
            long v185;
            long v189;
            int v195;
            long v203;
            long v212;
            long v214;
            long v221;
            long v226;
            long v234;
            long v236;
            long v242;
            long v243;
            long v245;
            long v246;
            long v247;
            long v249;
            long v252;
            long v255;
            long v256;
            long v262;
            long v263;
            long v267;
            long v269;
            long v270;
            byte v271;
            long v273;
            long v275;
            long v282;
            long v284;
            long v290;
            long v292;
            long v298;
            long v302;
            long v304;
            long v310;
            long v312;
            long v315;
            long v319;
            long v321;
            long v327;
            long v328;
            long v333;
            long v335;
            long v338;
            long v339;
            long v341;
            long v343;
            long v348;
            long v349;
            long v353;
            long v356;
            long v358;
            long v365;
            long v370;
            long v379;
            long v381;
            long v387;
            long v389;
            long v391;
            long v398;
            long v406;
            long v409;
            long v418;
            long v420;
            long v426;
            long v428;
            long v432;
            long v438;
            long v443;
            long v445;
            long v451;
            long v459;
            long v469;
            long v471;
            long v477;
            long v484;
            long v493;
            long v494;
            Object[] v495 = new Object[5];
            long v497;

        if (arg0 == 0) {
            // goto LABEL_219;
        }
        if (arg0.length <= 0) {
            // goto LABEL_219;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_219:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_348;
        }
        v11 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_348;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_349;
        }
        if ((arg0[1] instanceof od) == 0) {
            // goto LABEL_222;
        }
        v18 = y5.a ^ v11;
        if (((int)(NativeSupport.raw(3148, v493))) == 0) {
            v212 = Object.lookup();
            return;
            v214 = new Class[3];
            v214[0] = MethodHandles.Lookup.class;
            v214[1] = String.class;
            v214[2] = MethodType.class;
            v221 = MethodType.methodType();
            v497 = v212.findStatic();
            return;
            v226 = new Class[2];
            v226[0] = Long.TYPE;
            v226[1] = Long.TYPE;
            v234 = MethodType.methodType();
            v236 = new Object[3];
            v236[0] = v212;
            v236[1] = "E";
            v236[2] = v234;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v242 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3148, v242);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v30 == 0) {
            // goto LABEL_206;
        }
        if (self == 0) {
            v245 = env;
            if (NullPointerException.class == 0) {
                v243 = NativeSupport.raw(a1);
                // goto LABEL_260;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
        }
        v243 = NativeSupport.exceptionOccurred();
        // label LABEL_260:
        v252 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_277:
            // goto LABEL_258;
        }
        if ((NativeSupport.raw(a1, v243, NumberFormatException.class)) == 0) {
            v271 = v243 instanceof NumberFormatException;
            // goto LABEL_334;
        }
        // label LABEL_262:
        if (((int)(NativeSupport.raw(3153, v493))) != 0) {
            // goto LABEL_263;
        }
        // label LABEL_281:
        v270 = NativeSupport.exceptionOccurred();
        // label LABEL_332:
        v341 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_258;
        }
        v271 = NativeSupport.raw(a1, v270, NumberFormatException.class);
        // label LABEL_334:
        if (v271 == 0) {
            // goto LABEL_258;
        }
        // label LABEL_335:
        // label LABEL_336:
        if (((int)(NativeSupport.raw(3154, v493))) == 0) {
            v356 = Object.lookup();
            return;
            v358 = new Class[3];
            v358[0] = MethodHandles.Lookup.class;
            v358[1] = String.class;
            v358[2] = MethodType.class;
            v365 = MethodType.methodType();
            return;
            v356.findStatic();
            return;
            v370 = new Class[3];
            v370[0] = Object.class;
            v370[1] = Long.TYPE;
            v370[2] = Long.TYPE;
            v379 = MethodType.methodType();
            v381 = new Object[3];
            v381[0] = v356;
            v381[1] = "E";
            v381[2] = v379;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v387 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3154, v387);
        }
        v343 = new Object[3];
        v343[0] = v270;
        v348 = Long.valueOf();
        v343[1] = v348;
        v349 = Long.valueOf();
        v343[2] = v349;
        v353 = InternalUtil.invokeSpread();
        if (v353 != 0) {
            Throw();
            return;
        }
        // goto LABEL_348;
        return;
        v255 = env;
        if (Class.class == 0) {
            // goto LABEL_331;
        }
        v312 = NativeSupport.raw(a1, 3, Class.class, 0);
        v255 = env;
        // label LABEL_331:
        v270 = NativeSupport.raw(a1);
        // goto LABEL_332;
        NativeSupport.raw(a1, v312, 2, v315);
        if (methodType == 0) {
            // goto LABEL_281;
        }
        v319 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_281;
        }
        // goto LABEL_281;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_281;
        }
        v321 = env;
        if (self.findStatic == 0) {
            v270 = NativeSupport.raw(a1);
            // goto LABEL_332;
        }
        v484 = NativeSupport.raw(a1, aBxes);
        v269.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_281;
        }
        v327 = env;
        v328 = NativeSupport.raw(a1, 3, Class.class, 0, v484, v319, MethodHandles.Lookup.class);
        v327 = env;
        NativeSupport.raw(a1, v328, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_330;
        }
        v333 = env;
        if (Long.TYPE == 0) {
            v339 = NativeSupport.raw(a1);
            // goto LABEL_434;
        }
        v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v328[1] = v335;
        v328[2] = Long.TYPE;
        // label LABEL_330:
        // label LABEL_434:
        if ((v339 instanceof NumberFormatException) == 0) {
            Throw(v339);
            return;
        }
        // goto LABEL_336;
        v327 = env;
        v432 = NativeSupport.raw(a1, 3, Object.class, 0, v328);
        v432[0] = v269;
        v432[1] = "E";
        v432[2] = v338;
        v493 = InternalUtil.invokeMethodHandle();
        v493 = InternalUtil.spreadOf();
        v438 = NewGlobalRef(v493);
        v493 = sub_46EF4360ED20(a1, 3153, v438);
        // label LABEL_263:
        v255 = env;
        v256 = NativeSupport.raw(a1, 3, Object.class, 0);
        v256[0] = v339;
        v262 = Long.valueOf();
        v256[1] = v262;
        v263 = Long.valueOf();
        v256[2] = v263;
        v267 = InternalUtil.invokeSpread();
        if (v267 != 0) {
            Throw();
        } else {
            v428 = env;
            if (NullPointerException.class == 0) {
                v270 = NativeSupport.raw(a1);
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_281;
        // goto LABEL_331;
        // goto LABEL_330;
        v339 = NativeSupport.raw(a1);
        // goto LABEL_434;
        v247 = NativeSupport.exceptionOccurred();
        // goto LABEL_277;
        v494 = NativeSupport.getField(v267, v32);
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        if (v18 >= 0) {
            if (((int)(NativeSupport.raw(3150, v493))) != 0) {
                // goto LABEL_34;
            }
            v273 = Object.lookup();
            v34 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v275 = NativeSupport.raw(a1, 3, Class.class, 0);
            v34 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v275, 0, MethodHandles.Lookup.class);
            v34 = env;
            if (String.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v275, 1, String.class);
            v34 = env;
            if (MethodType.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v275, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_252;
            }
            v282 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            // goto LABEL_252;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_252;
            }
            v284 = env;
            if (self.findStatic == 0) {
                v246 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            NativeSupport.raw(a1, aBxes);
            v273.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            if (Integer.class == 0) {
                // goto LABEL_252;
            }
            v290 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_422;
            }
            v497 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v34 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v292 = NativeSupport.raw(a1, 3, Class.class, 0);
            v34 = env;
            if (Object.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v292, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_252;
            }
            v290 = env;
            if (Long.TYPE == 0) {
                // label LABEL_422:
                v246 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v292[1] = v298;
            v292[2] = Long.TYPE;
            v302 = MethodType.methodType();
            v34 = env;
            if (Object.class == 0) {
                // goto LABEL_411;
            }
            v304 = NativeSupport.raw(a1, 3, Object.class, 0, v292, v282);
            v304[0] = v273;
            v304[1] = "l";
            v304[2] = v302;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3150, v310);
            // label LABEL_34:
            v34 = env;
            v35 = NativeSupport.raw(a1, 3, Object.class, 0);
            v35[0] = v494;
            v41 = Long.valueOf();
            v35[1] = v41;
            v42 = Long.valueOf();
            v35[2] = v42;
            v46 = InternalUtil.invokeSpread();
            v494 = v46.intValue();
            if (((int)v494) >= 2) {
                return;
            }
            if (self == 0) {
            }
            // goto LABEL_53;
            // goto LABEL_252;
            // label LABEL_411:
            v246 = NativeSupport.raw(a1);
            // goto LABEL_253;
            // label LABEL_252:
            v246 = NativeSupport.exceptionOccurred();
            // label LABEL_253:
            v249 = env;
            if ((NativeSupport.raw(a1, v246, NumberFormatException.class)) == 0) {
                if ((v246 instanceof NumberFormatException) == 0) {
                    // goto LABEL_258;
                }
                // goto LABEL_335;
            }
            // goto LABEL_262;
        }
        // label LABEL_53:
        if (((int)(NativeSupport.raw(3156, v493))) == 0) {
            v389 = Object.lookup();
            return;
            v391 = new Class[3];
            v391[0] = MethodHandles.Lookup.class;
            v391[1] = String.class;
            v391[2] = MethodType.class;
            v398 = MethodType.methodType();
            return;
            v389.findStatic();
            v406 = new Class[3];
            v409 = env;
            NativeSupport.raw(a1, v406, 0, Object.class);
            v406[1] = Long.TYPE;
            v406[2] = Long.TYPE;
            v418 = MethodType.methodType();
            v420 = new Object[3];
            v420[0] = v389;
            v420[1] = "l";
            v420[2] = v418;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v426 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3156, v426);
        }
        v50 = new Object[3];
        v50[0] = self.D;
        v55 = Long.valueOf();
        v50[1] = v55;
        v56 = Long.valueOf();
        v50[2] = v56;
        InternalUtil.invokeSpread();
        v62 = new mB();
        if (v62 != 0) {
            ++LODWORD(v495[3]);
            self.J = (int)self;
            if (v62 == 0) {
                // goto LABEL_348;
            }
            super.<init>(self, 0, arg0[1]);
            if (((int)(NativeSupport.raw(3158, v493))) == 0) {
                v443 = Object.lookup();
                return;
                v445 = new Class[3];
                v445[0] = MethodHandles.Lookup.class;
                v445[1] = String.class;
                v445[2] = MethodType.class;
                v451 = MethodType.methodType();
                return;
                v497 = v443.findStatic();
                v459 = new Class[4];
                v459[0] = Object.class;
                v459[1] = Object.class;
                v459[2] = Long.TYPE;
                v459[3] = Long.TYPE;
                v469 = MethodType.methodType();
                v471 = new Object[3];
                v471[0] = v443;
                v471[1] = "l";
                v471[2] = v469;
                v493 = InternalUtil.invokeMethodHandle();
                v493 = InternalUtil.spreadOf();
                v477 = NewGlobalRef(v493);
                v493 = sub_46EF4360ED20(a1, 3158, v477);
            }
            v69 = new Object[4];
            v69[0] = self.D;
            v69[1] = v62;
            v74 = Long.valueOf();
            v69[2] = v74;
            v75 = Long.valueOf();
            v69[3] = v75;
            InternalUtil.invokeSpread();
            v82 = new mB();
            if (v82 != 0) {
                ++LODWORD(v495[3]);
                self.J = (int)self;
                if (v82 == 0) {
                    // goto LABEL_348;
                }
                super.<init>(self, 1065353216, arg0[1]);
                if (((int)(NativeSupport.raw(3161, v493))) == 0) {
                    v90 = Object.lookup();
                    return;
                    v92 = new Class[3];
                    v92[0] = MethodHandles.Lookup.class;
                    v92[1] = String.class;
                    v92[2] = MethodType.class;
                    v98 = MethodType.methodType();
                    return;
                    v497 = v90.findStatic();
                    v106 = new Class[4];
                    v106[0] = Object.class;
                    v106[1] = Object.class;
                    v106[2] = Long.TYPE;
                    v106[3] = Long.TYPE;
                    v116 = MethodType.methodType();
                    v118 = new Object[3];
                    v118[0] = v90;
                    v118[1] = "l";
                    v118[2] = v116;
                    v493 = InternalUtil.invokeMethodHandle();
                    v493 = InternalUtil.spreadOf();
                    v124 = NewGlobalRef(v493);
                    v493 = sub_46EF4360ED20(a1, 3161, v124);
                }
                v126 = new Object[4];
                v126[0] = self.D;
                v126[1] = v82;
                v131 = Long.valueOf();
                v126[2] = v131;
                v132 = Long.valueOf();
                v126[3] = v132;
                InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(3162, v493))) == 0) {
                    v139 = Object.lookup();
                    return;
                    v141 = new Class[3];
                    v141[0] = MethodHandles.Lookup.class;
                    v141[1] = String.class;
                    v141[2] = MethodType.class;
                    v147 = MethodType.methodType();
                    return;
                    v497 = v139.findStatic();
                    v154 = new Class[4];
                    v154[0] = Object.class;
                    v154[1] = Integer.TYPE;
                    v154[2] = Long.TYPE;
                    v154[3] = Long.TYPE;
                    v166 = MethodType.methodType();
                    v167 = new Object[3];
                    v167[0] = v139;
                    v167[1] = "l";
                    v167[2] = v166;
                    v493 = InternalUtil.invokeMethodHandle();
                    v493 = InternalUtil.spreadOf();
                    v173 = NewGlobalRef(v493);
                    v493 = sub_46EF4360ED20(a1, 3162, v173);
                }
                v175 = new Object[4];
                v175[0] = self.D;
                v179 = Integer.valueOf();
                v175[1] = v179;
                v184 = Long.valueOf();
                v175[2] = v184;
                v185 = Long.valueOf();
                v175[3] = v185;
                v189 = InternalUtil.invokeSpread();
                if ((v189 instanceof mB) != 0) {
                    return;
                    v195 = v18 ^ 0x1C0A2AB541E9;
                    v195[0] = /*value unresolved*/ null;
                    if (v189 != 0) {
                        v189[0] = /*value unresolved*/ null;
                        self.I(v189);
                        // label LABEL_206:
                        v203 = Long.valueOf(v18 ^ 0x66C16DAC4E0D);
        // [invalid target] v18 ^ 0x66C16DAC4E0D[0] = /*value unresolved*/ null;
                        self.y(v18 ^ 0x66C16DAC4E0D);
                        return;
                        // goto LABEL_348;
                        return;
                    }
                    // label LABEL_348:
                    // label LABEL_349:
                    return;
                }
                // label LABEL_222:
                // goto LABEL_349;
            }
        }
    }

    // native EA: 0x46ef42d5da70  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void W(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v17;
            long v22;
            long v26;
            long v31;
            long v32;
            long v40;
            long v48;
            long v50;
            long v53;
            long v58;
            long v67;
            long v78;
            long v81;
            long v83;
            long v89;
            long v92;

        if (arg0 == 0) {
            // goto LABEL_41;
        }
        if (arg0.length <= 0) {
            // goto LABEL_41;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_41:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_43:
            return;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ y5.a;
        v17 = v16 ^ 0x45E238D6ED6C;
        if (((int)(NativeSupport.raw(3155, v92))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v48.findStatic();
            v67 = new Class[4];
            v67[0] = Object.class;
            v67[1] = Boolean.TYPE;
            v78 = GetStaticObjectField(Long.class);
            v67[2] = v78;
            v67[3] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v48;
            v83[1] = "l";
            v83[2] = v81;
            v92 = InternalUtil.invokeMethodHandle();
            v92 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v92);
            v92 = sub_46EF4360ED20(a1, 3155, v89);
        }
        v22 = new Object[4];
        v22[0] = self.N;
        v26 = Boolean.valueOf();
        v22[1] = v26;
        v31 = Long.valueOf();
        v22[2] = v31;
        v32 = Long.valueOf();
        v22[3] = v32;
        InternalUtil.invokeSpread();
        v40 = Long.valueOf(v17);
        v17[0] = /*value unresolved*/ null;
        self.z(v17);
        return;
        // goto LABEL_43;
    }

    // native EA: 0x46ef42d5e9d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Q(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v26;
            long v28;
            long v31;
            long v33;
            long v39;
            long v40;
            long v44;
            long v48;
            long v52;
            long v57;
            long v58;
            long v66;
            long v68;
            long v71;
            long v77;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v100;
            long v101;
            long v103;
            long v104;
            long v109;
            long v111;
            long v117;
            long v121;
            long v127;
            long v132;
            long v136;
            long v138;
            long v144;
            long v197;
            long v199;
            long v205;
            long v213;
            long v216;
            long v229;
            long v231;
            long v237;
            long v245;
            long v246;
            long v247;

        if (arg0 == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 0) {
            // goto LABEL_58;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_58:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_142;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(3160, v245))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v77 = MethodType.methodType();
            v246 = v66.findStatic();
            return;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "E";
            v91[2] = v89;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 3160, v97);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        InternalUtil.invokeSpread();
        if (self == 0) {
            v99 = env;
            if (NullPointerException.class == 0) {
                v101 = NativeSupport.raw(a1);
                v103 = env;
                if (NumberFormatException.class != 0) {
                    if ((NativeSupport.raw(a1, v101, NumberFormatException.class)) != 0) {
                        // goto LABEL_130;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v104 = env;
                // label LABEL_94:
                NativeSupport.raw(a1, v101);
                return;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        if (y5.class == 0) {
            // goto LABEL_88;
        }
        v26 = env;
        if (self.N == 0) {
            // goto LABEL_127;
        }
        v28 = NativeSupport.raw(a1, self, self.N);
        if (NativeSupport.hasException()) {
            // label LABEL_88:
            v100 = NativeSupport.exceptionOccurred();
            // goto LABEL_128;
        }
        if (self == 0) {
            v26 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (((int)(NativeSupport.raw(3164, v245))) != 0) {
            // goto LABEL_29;
        }
        if (Object.class == 0) {
            // goto LABEL_88;
        }
        if (lookup == 0) {
            // goto LABEL_88;
        }
        v109 = Object.lookup();
        // goto LABEL_88;
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v111 = NativeSupport.raw(a1, 3, Class.class, 0);
        v31 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
        v31 = env;
        if (String.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v111, 1, String.class);
        v31 = env;
        if (MethodType.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v111, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_88;
        }
        v117 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (y5.class == 0) {
            // goto LABEL_88;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v121 = env;
        NativeSupport.raw(a1, aBxes);
        v109.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Boolean.class == 0) {
            // goto LABEL_88;
        }
        v26 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_127:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        v247 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v127 = NativeSupport.raw(a1, 3, Class.class, 0);
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v127, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        v26 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_127;
        }
        v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v127[1] = v132;
        v127[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_88;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        v138 = NativeSupport.raw(a1, 3, Object.class, 0, v127, v117);
        v138[0] = v109;
        v138[1] = "l";
        v138[2] = v136;
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_88;
        }
        v245 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_88;
        }
        v245 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v144 = NewGlobalRef(v245);
        v245 = sub_46EF4360ED20(a1, 3164, v144);
        // label LABEL_29:
        v31 = env;
        if (Object.class == 0) {
            // label LABEL_175:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        v33 = NativeSupport.raw(a1, 3, Object.class, 0);
        v33[0] = self.N;
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_88;
        }
        v39 = Long.valueOf();
        v33[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v40 = Long.valueOf();
        v33[2] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_88;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Boolean.class == 0) {
            // goto LABEL_88;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_88;
        }
        v44.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (((int)(NativeSupport.raw(3169, v245))) == 0) {
            v197 = Object.lookup();
            return;
            v199 = new Class[3];
            v199[0] = MethodHandles.Lookup.class;
            v199[1] = String.class;
            v199[2] = MethodType.class;
            v205 = MethodType.methodType();
            return;
            v197.findStatic();
            v213 = new Class[4];
            v216 = env;
            NativeSupport.raw(a1, v213, 0, Object.class);
            v213[1] = Boolean.TYPE;
            v213[2] = Long.TYPE;
            v213[3] = Long.TYPE;
            v229 = MethodType.methodType();
            v231 = new Object[3];
            v231[0] = v197;
            v231[1] = "l";
            v231[2] = v229;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v237 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 3169, v237);
        }
        v48 = new Object[4];
        v48[0] = v28;
        v52 = Boolean.valueOf();
        v48[1] = v52;
        v57 = Long.valueOf();
        v48[2] = v57;
        v58 = Long.valueOf();
        v48[3] = v58;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42d612b0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void X(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(3167, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Boolean.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "l";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.N;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef42d61fb0  ((I)V)
    // lift confidence: low
    public void L(int arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v25;
            long v29;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            int v46;
            long v48;
            long v54;
            long v55;
            long v59;
            long v62;
            long v66;
            long v71;
            long v72;
            long v88;
            long v90;
            long v97;
            long v101;
            long v109;
            long v111;
            long v117;
            long v118;
            long v120;
            long v121;
            long v123;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v142;
            long v143;
            byte v144;
            long v146;
            long v149;
            long v153;
            long v155;
            long v161;
            long v162;
            long v167;
            long v169;
            long v172;
            long v173;
            long v175;
            long v177;
            long v182;
            long v183;
            long v187;
            long v190;
            long v192;
            long v199;
            long v204;
            long v213;
            long v215;
            long v221;
            long v223;
            long v224;
            long v228;
            long v230;
            long v237;
            long v239;
            long v242;
            long v247;
            long v250;
            long v252;
            long v258;
            long v260;
            long v262;
            long v268;
            long v276;
            long v289;
            long v291;
            long v297;
            long v299;
            long v301;
            long v307;
            long v315;
            long v317;
            long v320;
            long v323;
            long v328;
            long v331;
            long v336;
            long v340;
            long v342;
            long v348;
            long v351;
            long v354;
            long v355;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v365;
            long v366;

        v9 = y5.a ^ 0x5CA2DA8963FD;
        v361.m256i_i64[1] = 0x3D72E606BA75;
        v361.m256i_i64[0] = v9;
        if (((int)(NativeSupport.raw(3171, v359))) == 0) {
            v88 = Object.lookup();
            return;
            v90 = new Class[3];
            v90[0] = MethodHandles.Lookup.class;
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v97 = MethodType.methodType();
            v363 = v88.findStatic();
            return;
            v101 = new Class[2];
            v101[0] = Long.TYPE;
            v101[1] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v88;
            v111[1] = "E";
            v111[2] = v109;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 3171, v117);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v361.m256i_i64[0] = arg0;
        v361.m256i_i32[2] = 0;
        v361.m256i_i64[2] = y5.w;
        if (v361.m256i_i64[2] == 0) {
            // label LABEL_184:
            return;
        }
        v25 = jni_558(a1);
        v361.m256i_i32[6] = 1;
        v361.m256i_i32[4] = v25 - 1;
        v361.m256i_i32[0] = Math.clamp(v361);
        return;
        v365 = v361.m256i_i32[0];
        if (self == 0) {
            v120 = env;
            if (NullPointerException.class == 0) {
                v118 = NativeSupport.raw(a1);
                // label LABEL_125:
                v123 = env;
                if ((NativeSupport.raw(a1, v118, NumberFormatException.class)) == 0) {
                    v144 = v118 instanceof NumberFormatException;
                    // goto LABEL_170;
                }
                // goto LABEL_127;
                // label LABEL_141:
                NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_120:
                v121 = NativeSupport.exceptionOccurred();
                v123 = env;
                if ((NativeSupport.raw(a1, v121, NumberFormatException.class)) == 0) {
                    if ((v121 instanceof NumberFormatException) == 0) {
                        // goto LABEL_221;
                    }
                    // label LABEL_171:
                    // label LABEL_172:
                    v361.m256i_i64[0] = 0x17621A9545F8486D;
                    v361.m256i_i64[1] = v9;
                    if (((int)(NativeSupport.raw(3184, v359))) == 0) {
                        v190 = Object.lookup();
                        return;
                        v192 = new Class[3];
                        v192[0] = MethodHandles.Lookup.class;
                        v192[1] = String.class;
                        v192[2] = MethodType.class;
                        v199 = MethodType.methodType();
                        return;
                        v190.findStatic();
                        return;
                        v204 = new Class[3];
                        v204[0] = Object.class;
                        v204[1] = Long.TYPE;
                        v204[2] = Long.TYPE;
                        v213 = MethodType.methodType();
                        v215 = new Object[3];
                        v215[0] = v190;
                        v215[1] = "E";
                        v215[2] = v213;
                        v359 = InternalUtil.invokeMethodHandle();
                        v359 = InternalUtil.spreadOf();
                        v221 = NewGlobalRef(v359);
                        v359 = sub_46EF4360ED20(a1, 3184, v221);
                    }
                    v177 = new Object[3];
                    v177[0] = v121;
                    v182 = Long.valueOf();
                    v177[1] = v182;
                    v183 = Long.valueOf();
                    v177[2] = v183;
                    v187 = InternalUtil.invokeSpread();
                    if (v187 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_184;
                }
                // label LABEL_127:
                v361.m256i_i64[0] = 0x17621A9545F8486D;
                v361.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(3172, v359))) != 0) {
                    // goto LABEL_128;
                }
                // label LABEL_146:
                v143 = NativeSupport.exceptionOccurred();
                // label LABEL_168:
                v175 = env;
                if (NumberFormatException.class == 0) {
                    // label LABEL_220:
                    NativeSupport.raw(a1);
                    // goto LABEL_221;
                }
                v144 = NativeSupport.raw(a1, v143, NumberFormatException.class);
                // label LABEL_170:
                if (v144 != 0) {
                    // goto LABEL_171;
                }
                // label LABEL_221:
                Throw(v143);
                return;
                v128 = env;
                if (Class.class == 0) {
                    // goto LABEL_167;
                }
                v146 = NativeSupport.raw(a1, 3, Class.class, 0);
                v128 = env;
                // label LABEL_167:
                v143 = NativeSupport.raw(a1);
                // goto LABEL_168;
                NativeSupport.raw(a1, v146, 2, v149);
                if (methodType == 0) {
                    // goto LABEL_146;
                }
                v153 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                // goto LABEL_146;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_146;
                }
                v155 = env;
                if (self.findStatic == 0) {
                    v143 = NativeSupport.raw(a1);
                    // goto LABEL_168;
                }
                v351 = NativeSupport.raw(a1, aBxes);
                v142.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                v161 = env;
                v162 = NativeSupport.raw(a1, 3, Class.class, 0, v351, v153, MethodHandles.Lookup.class, v359);
                v161 = env;
                NativeSupport.raw(a1, v162, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_166;
                }
                v167 = env;
                if (Long.TYPE == 0) {
                    v173 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v162[1] = v169;
                v162[2] = Long.TYPE;
                // label LABEL_166:
                // label LABEL_297:
                if ((v173 instanceof NumberFormatException) == 0) {
                    Throw(v173);
                    return;
                }
                // goto LABEL_172;
                v161 = env;
                v301 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
                v301[0] = v142;
                v301[1] = "E";
                v301[2] = v172;
                v359 = InternalUtil.invokeMethodHandle();
                v359 = InternalUtil.spreadOf();
                v307 = NewGlobalRef(v359);
                v359 = sub_46EF4360ED20(a1, 3172, v307);
                // label LABEL_128:
                v128 = env;
                v129 = NativeSupport.raw(a1, 3, Object.class, 0);
                v129[0] = v173;
                v135 = Long.valueOf();
                v129[1] = v135;
                v136 = Long.valueOf();
                v129[2] = v136;
                v140 = InternalUtil.invokeSpread();
                if (v140 != 0) {
                    Throw();
                } else {
                    v299 = env;
                    if (NullPointerException.class == 0) {
                        v143 = NativeSupport.raw(a1);
                        // goto LABEL_168;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_146;
                // goto LABEL_167;
                // goto LABEL_166;
                v173 = NativeSupport.raw(a1);
                // goto LABEL_297;
                v121 = NativeSupport.exceptionOccurred();
                // label LABEL_142:
                // goto LABEL_221;
                // goto LABEL_141;
            }
        }
        v118 = NativeSupport.exceptionOccurred();
        // goto LABEL_125;
        v360 = NativeSupport.getField(v140, v29);
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (v360 != 0) {
            if (self == 0) {
                v223 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_216;
            }
            if (self.Q == 0) {
                // goto LABEL_216;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            v361.m256i_i64[0] = 0x176950D968009EF2;
            v361.m256i_i64[1] = v9;
            if (((int)(NativeSupport.raw(3177, v359))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_216;
                }
                if (lookup == 0) {
                    // goto LABEL_216;
                }
                v228 = Object.lookup();
                // goto LABEL_216;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_333;
                }
                v230 = NativeSupport.raw(a1, 3, Class.class, 0);
                v32 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, v230, 0, MethodHandles.Lookup.class);
                v32 = env;
                if (String.class == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, v230, 1, String.class);
                v32 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, v230, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_216;
                }
                v237 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                // goto LABEL_216;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_216;
                }
                v239 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_334;
                }
                v354 = NativeSupport.raw(a1, aBxes);
                v366 = v228.findStatic();
                // goto LABEL_216;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_333;
                }
                v242 = NativeSupport.raw(a1, 2, Class.class, 0, v354, v237, MethodHandles.Lookup.class, v359);
                if (Long.class == 0) {
                    // goto LABEL_216;
                }
                v223 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_332;
                }
                v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v242[0] = v247;
                v242[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_216;
                }
                v250 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_333;
                }
                v252 = NativeSupport.raw(a1, 3, Object.class, 0, v242);
                v252[0] = v228;
                v252[1] = "E";
                v252[2] = v250;
                if (InternalUtil.class == 0) {
                    // goto LABEL_216;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_216;
                }
                v359 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_216;
                }
                v359 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                v258 = NewGlobalRef(v359);
                v359 = sub_46EF4360ED20(a1, 3177, v258);
            }
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_333;
            }
            v33 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_216;
            }
            if (Long.class == 0) {
                // goto LABEL_216;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_216;
            }
            v39 = Long.valueOf();
            v33[0] = v39;
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            v40 = Long.valueOf();
            v33[1] = v40;
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_216;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_216;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_216;
            }
            v44 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            v361.m256i_i64[0] = v44;
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            v361.m256i_i32[2] = v365;
            if (v361.m256i_i64[0] != 0) {
                v46 = v361.m256i_i64[0].length;
                if ((v361.m256i_i32[2] < v46) && (v361.m256i_i32[2] >= 0)) {
                    v361.m256i_i64[0] = v361.m256i_i64[0][0];
                    v361.m256i_i64[1] = 0x17662D6C6CA1D03E;
                    v361.m256i_i64[2] = v9;
                    if (((int)(NativeSupport.raw(3180, v359))) != 0) {
                        // goto LABEL_48;
                    }
                    // label LABEL_216:
                    v224 = NativeSupport.exceptionOccurred();
                    // goto LABEL_217;
                    v32 = env;
                    if (Class.class == 0) {
                        // goto LABEL_333;
                    }
                    v317 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v32 = env;
                    // label LABEL_333:
                    v224 = NativeSupport.raw(a1);
                    // goto LABEL_217;
                    NativeSupport.raw(a1, v317, 2, v320);
                    if (methodType == 0) {
                        // goto LABEL_216;
                    }
                    v323 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_216;
                    }
                    // goto LABEL_216;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_216;
                    }
                    v239 = env;
                    v355 = NativeSupport.raw(a1, aBxes);
                    v366 = v315.findStatic();
                    // goto LABEL_216;
                    v32 = env;
                    if (Class.class == 0) {
                        // goto LABEL_333;
                    }
                    v328 = NativeSupport.raw(a1, 4, Class.class, 0, v355, v323, MethodHandles.Lookup.class);
                    v32 = env;
                    if (Object.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v328, 0, Object.class);
                    v331 = env;
                    NativeSupport.raw(a1, v328, 1, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_216;
                    }
                    v223 = env;
                    v336 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v328[2] = v336;
                    v328[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_216;
                    }
                    v340 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_216;
                    }
                    v32 = env;
                    v342 = NativeSupport.raw(a1, 3, Object.class, 0, v328);
                    v342[0] = v315;
                    v342[1] = "l";
                    v342[2] = v340;
                    v359 = InternalUtil.invokeMethodHandle();
                    v359 = InternalUtil.spreadOf();
                    v348 = NewGlobalRef(v359);
                    v359 = sub_46EF4360ED20(a1, 3180, v348);
                    // label LABEL_48:
                    v32 = env;
                    v48 = NativeSupport.raw(a1, 4, Object.class, 0, v33);
                    v48[0] = self.Q;
                    v48[1] = v361.m256i_i64[0];
                    v54 = Long.valueOf();
                    v48[2] = v54;
                    v55 = Long.valueOf();
                    v48[3] = v55;
                    v59 = InternalUtil.invokeSpread();
                    // goto LABEL_59;
                    // goto LABEL_216;
                    // goto LABEL_333;
                    // goto LABEL_216;
                    // goto LABEL_333;
                    // label LABEL_332:
                    v224 = NativeSupport.raw(a1);
                    // goto LABEL_217;
                    // label LABEL_334:
                    v224 = NativeSupport.raw(a1);
                    // label LABEL_217:
                    v175 = env;
                    if ((NativeSupport.raw(a1, v224, NumberFormatException.class)) == 0) {
                        // goto LABEL_221;
                    }
                    // goto LABEL_171;
                    // goto LABEL_220;
                }
        }
            v223 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_216;
            // goto LABEL_332;
        }
        // label LABEL_59:
        v361.m256i_i32[0] = 0;
        v361.m256i_i64[1] = 0x176858277E6B405C;
        v361.m256i_i64[2] = v9;
        if (((int)(NativeSupport.raw(3185, v359))) == 0) {
            v260 = Object.lookup();
            return;
            v262 = new Class[3];
            v262[0] = MethodHandles.Lookup.class;
            v262[1] = String.class;
            v262[2] = MethodType.class;
            v268 = MethodType.methodType();
            return;
            v260.findStatic();
            v276 = new Class[4];
            v276[0] = Object.class;
            v276[1] = Boolean.TYPE;
            v276[2] = Long.TYPE;
            v276[3] = Long.TYPE;
            v289 = MethodType.methodType();
            v291 = new Object[3];
            v291[0] = v260;
            v291[1] = "l";
            v291[2] = v289;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v297 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 3185, v297);
        }
        v62 = new Object[4];
        v62[0] = self.N;
        v66 = Boolean.valueOf();
        v62[1] = v66;
        v71 = Long.valueOf();
        v62[2] = v71;
        v72 = Long.valueOf();
        v62[3] = v72;
        InternalUtil.invokeSpread();
        v361.m256i_i64[0] = y5.a ^ 0x61D03C8FD988;
        v361.m256i_i32[2] = v365;
        v361.m256i_i32[4] = 2;
        v361.m256i_i64[2] = new Object[v361.m256i_u32[4]];
        if (v361.m256i_i64[2] == 0) {
            return;
        }
        *(v361.m256i_u64[2]) = *(v361.m256i_u64[1]);
        v361.m256i_i64[1] = v361.m256i_i64[3];
        v361.m256i_i64[2] = v361.m256i_i64[3];
        v361.m256i_i64[3] = v361.m256i_i64[2];
        v361.m256i_i64[3] = Integer.valueOf(v361.m256i_u64[3]);
        v362 = 1;
        v361.m256i_i64[3] = v362;
        if (v361.m256i_i64[2] != 0) {
            v361.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v361.m256i_u64[1]) = *v361.m256i_i8;
            v361.m256i_i64[0] = v361.m256i_i64[2];
            *(v361.m256i_u64[2]) = *(v361.m256i_u64[1]);
            v361.m256i_i64[1] = v361.m256i_i64[3];
            v361.m256i_i64[2] = Long.valueOf(v361.m256i_u64[2]);
            v361.m256i_i32[6] = 0;
            v361.m256i_i64[2] = v361.m256i_i64[3];
            v361.m256i_i64[3] = v361.m256i_i64[2];
            v361.m256i_i64[1][0] = /*value unresolved*/ null;
            self.u(v361);
            return;
        }
        // goto LABEL_184;
    }

    // native EA: 0x46ef42d660b0  (()V)
    // lift confidence: low
    public void q() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v27;
            long v29;
            long v31;
            long v38;
            long v46;
            long v55;
            long v57;
            long v63;
            long v65;
            long v70;
            long v71;
            long v75;
            long v80;
            long v82;
            long v89;
            long v96;
            long v108;
            long v109;
            long v115;
            long v117;
            long v121;
            long v126;
            long v127;
            long v131;
            long v137;
            long v138;
            long v139;
            long v140;
            int v144;
            long v146;
            long v148;
            long v151;
            long v157;
            long v160;
            long v166;
            long v169;
            long v171;
            long v177;
            long v179;
            long v180;
            long v183;
            long v185;
            long v190;
            long v191;
            long v195;
            long v200;
            long v206;
            long v209;
            long v211;
            long v218;
            long v223;
            long v232;
            long v234;
            long v240;
            long v253;
            long v254;
            Object[] v255 = new Object[6];
            long v256;
            long v257;
            long v259;
            long v262;
            long v267;
            long v268;
            long v269;

        if (y5.class == 0) {
            // goto LABEL_4;
        }
        if (y5.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = y5.a ^ 0x48D57CB6E1E;
        if (((int)(NativeSupport.raw(3174, v253))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v146 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v148 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v148[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v148[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v157 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v257 = v146.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v160 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v166 = GetStaticObjectField(Long.class);
            v160[0] = v166;
            v160[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v171 = new Object[3];
            v171[0] = v146;
            v171[1] = "E";
            v171[2] = v169;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v253 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v253 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v177 = NewGlobalRef(v253);
            v253 = sub_46EF4360ED20(a1, 3174, v177);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v268 = y5.a ^ 0x5F6ED70C54D3;
        v269 = y5.a ^ 0x6F96B0F8B955;
        while (1) {
            v259 = 0;
            v254 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_4;
            }
            if (self.D == 0) {
                // goto LABEL_4;
            }
            v27 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(3176, v253))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v29 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v31 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v31[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v31[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v31[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v38 = MethodType.methodType();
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
                v267 = v29.findStatic();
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
                v46 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v46[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v46[1] = Long.TYPE;
                v46[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v55 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v57 = new Object[3];
                v57[0] = v29;
                v57[1] = "l";
                v57[2] = v55;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v253 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v253 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v63 = NewGlobalRef(v253);
                v253 = sub_46EF4360ED20(a1, 3176, v63);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Object[3];
            v65[0] = NativeSupport.raw(a1, self);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v70 = Long.valueOf();
            v65[1] = v70;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v71 = Long.valueOf();
            v65[2] = v71;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v75 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v254) >= ((int)(v75.intValue()))) {
                // goto LABEL_183;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(3178, v253))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v80 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v82 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v82[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v82[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v82[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v89 = MethodType.methodType();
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
                v262 = v80.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v96 = new Class[4];
                v96[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_4;
                }
                v96[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v96[2] = Long.TYPE;
                v96[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v108 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v109 = new Object[3];
                v109[0] = v80;
                v109[1] = "l";
                v109[2] = v108;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v253 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v253 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v115 = NewGlobalRef(v253);
                v253 = sub_46EF4360ED20(a1, 3178, v115);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v117 = new Object[4];
            v117[0] = self.D;
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v121 = Integer.valueOf();
            v117[1] = v121;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v126 = Long.valueOf();
            v117[2] = v126;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v127 = Long.valueOf();
            v117[3] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v131 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (mB.class == 0) {
                // goto LABEL_4;
            }
            if ((v131 instanceof mB) == 0) {
                // goto LABEL_233;
            }
            if (mB.class == 0) {
                // goto LABEL_166;
            }
            if (self.Q == 0) {
                // goto LABEL_166;
            }
            if (v131 == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            v255 = v255 - v255;
            if (self.G == 0) {
                // goto LABEL_166;
            }
            if (v131 == 0) {
                break;
            }
            v131.G(1065353216);
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            memset(stack+1, 0, 24);
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            // goto LABEL_166;
            v137 = new Object[(int)3];
            v138 = new Object[(int)3];
            v256 = 2;
            break;
            v138[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            v139 = v131.Q();
            v140 = v131.Q();
            if ((v131.Q()) == 0) {
                break;
            }
            v140[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (1065353216 == 0) {
                break;
            }
            1065353216[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (self.c == 0) {
                // goto LABEL_166;
            }
            if (v131 == 0) {
                break;
            }
            v131.c(1065353216);
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (v20 == 0) {
                // goto LABEL_4;
            }
            if (v20 == 0) {
                // label LABEL_183:
                v200 = Long.valueOf(v269);
                v269[0] = /*value unresolved*/ null;
                if (self == 0) {
                    // goto LABEL_235;
                }
                self.T(v269);
                v206 = Long.valueOf(v268);
                v268[0] = /*value unresolved*/ null;
                if (self == 0) {
                    // goto LABEL_235;
                }
                self.y(v268);
                // goto LABEL_4;
            }
            if (0 >= 0xFF) {
            } else {
                v144 = 0 + 1;
            }
            v22 = v259 + 1;
        }
        v179 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_166:
            v180 = NativeSupport.exceptionOccurred();
        } else {
            v180 = NativeSupport.raw(a1);
        }
        v183 = env;
        if (NumberFormatException.class != 0) {
            if ((NativeSupport.raw(a1, v180, NumberFormatException.class)) != 0) {
                if (((int)(NativeSupport.raw(3183, v253))) != 0) {
                    // label LABEL_170:
                    v185 = new Object[3];
                    v185[0] = v180;
                    v190 = Long.valueOf();
                    v185[1] = v190;
                    v191 = Long.valueOf();
                    v185[2] = v191;
                    v195 = InternalUtil.invokeSpread();
                    if (v195 != 0) {
                        Throw();
                        // goto LABEL_4;
                    }
                    // label LABEL_235:
                    // label LABEL_233:
                } else {
                    v209 = Object.lookup();
                    v211 = new Class[3];
                    v211[0] = MethodHandles.Lookup.class;
                    v211[1] = String.class;
                    v211[2] = MethodType.class;
                    v218 = MethodType.methodType();
                    v209.findStatic();
                    v223 = new Class[3];
                    v223[0] = Object.class;
                    v223[1] = Long.TYPE;
                    v223[2] = Long.TYPE;
                    v232 = MethodType.methodType();
                    v234 = new Object[3];
                    v234[0] = v209;
                    v234[1] = "E";
                    v234[2] = v232;
                    v253 = InternalUtil.invokeMethodHandle();
                    v253 = InternalUtil.spreadOf();
                    v240 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(a1, 3183, v240);
                    // goto LABEL_170;
                }
                // goto LABEL_4;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v180);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42d690c0  (()V)
    // lift confidence: low
    public void i() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v45;
            long v50;
            long v51;
            long v56;
            long v58;
            long v65;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v200;
            long v202;
            long v208;
            long v216;
            long v219;
            long v228;
            long v230;
            long v236;
            long v241;
            long v243;
            long v249;
            long v254;
            long v257;
            long v269;
            long v271;
            long v275;
            long v296;
            long v297;

        if (((int)(NativeSupport.raw(3173, v296))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v297 = v56.findStatic();
            return;
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v56;
            v81[1] = "E";
            v81[2] = v79;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 3173, v87);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // goto LABEL_21;
        }
        if (self == 0) {
            v20 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
        }
        if (y5.class == 0) {
            // label LABEL_80:
            v89 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
        }
        v20 = env;
        v21 = NativeSupport.raw(a1, self, self.Q);
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (v21 == 0) {
            return;
        }
        // label LABEL_21:
        if (((int)(NativeSupport.raw(3181, v296))) == 0) {
            v200 = Object.lookup();
            return;
            v202 = new Class[3];
            v202[0] = MethodHandles.Lookup.class;
            v202[1] = String.class;
            v202[2] = MethodType.class;
            v208 = MethodType.methodType();
            return;
            v200.findStatic();
            v216 = new Class[3];
            v219 = env;
            NativeSupport.raw(a1, v216, 0, Object.class);
            v216[1] = Long.TYPE;
            v216[2] = Long.TYPE;
            v228 = MethodType.methodType();
            v230 = new Object[3];
            v230[0] = v200;
            v230[1] = "l";
            v230[2] = v228;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 3181, v236);
        }
        v27 = new Object[3];
        v27[0] = self.Q;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v37.floatValue();
        if (((int)(NativeSupport.raw(3182, v296))) == 0) {
            v241 = Object.lookup();
            return;
            v243 = new Class[3];
            v243[0] = MethodHandles.Lookup.class;
            v243[1] = String.class;
            v243[2] = MethodType.class;
            v249 = MethodType.methodType();
            return;
            v241.findStatic();
            return;
            v254 = new Class[4];
            v257 = env;
            NativeSupport.raw(a1, v254, 0, Object.class);
            v254[1] = Float.TYPE;
            v254[2] = Long.TYPE;
            v254[3] = Long.TYPE;
            v269 = MethodType.methodType();
            v271 = new Object[3];
            v271[0] = v241;
            v271[1] = "l";
            v271[2] = v269;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v275 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 3182, v275);
        }
        v41 = new Object[4];
        v41[0] = self.Q;
        v45 = Float.valueOf();
        v41[1] = v45;
        v50 = Long.valueOf();
        v41[2] = v50;
        v51 = Long.valueOf();
        v41[3] = v51;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42d6c1b0  (()V)
    // lift confidence: low
    public void I() {
        // assembly fallback; JNI calls observed: AllocObject x1, CallFloatMethodA x2, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x6, CallVoidMethodA x2, ExceptionCheck x228, ExceptionClear x16, ExceptionOccurred x30, GetIntField x1, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x52, IsInstanceOf x12, NewGlobalRef x19, NewObjectArray x79, NewStringUTF x38, PopLocalFrame x1, SetIntField x1, SetObjectArrayElement x230, T
        return;
    }

    // native EA: 0x46ef42d78e50  ((I)V)
    // lift confidence: low
    public void w(int arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v31;
            int v33;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            long v52;
            long v56;
            long v62;
            long v63;
            long v67;
            byte v69;
            long v75;
            long v76;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            long v101;
            long v105;
            long v107;
            long v109;
            long v111;
            long v118;
            long v123;
            long v129;
            long v132;
            long v134;
            long v140;
            long v142;
            long v143;
            long v145;
            long v148;
            long v154;
            long v155;
            long v159;
            byte v161;
            long v163;
            long v165;
            long v172;
            long v174;
            long v180;
            long v181;
            long v186;
            long v188;
            long v191;
            long v192;
            long v196;
            long v199;
            long v202;
            long v207;
            long v212;
            long v213;
            long v218;
            long v227;
            long v228;
            long v234;
            long v236;
            long v242;
            long v247;
            long v249;
            long v255;
            long v259;
            long v261;
            long v267;
            long v269;
            long v271;
            long v276;
            long v277;
            long v281;
            long v283;
            long v285;
            long v292;
            long v297;
            long v306;
            long v308;
            long v314;
            long v321;
            long v327;
            long v331;
            long v332;
            long v338;
            long v340;
            long v341;
            long v345;
            long v351;
            long v352;
            long v354;
            long v356;
            long v360;
            long v362;
            long v364;
            long v365;
            long v371;
            long v372;
            long v376;
            long v378;
            long v380;
            long v387;
            long v389;
            long v395;
            long v396;
            long v401;
            long v403;
            long v406;
            long v408;
            long v414;
            long v415;
            long v421;
            long v422;
            long v426;
            long v429;
            long v431;
            long v438;
            long v439;
            long v440;
            long v442;
            long v446;
            long v450;
            long v456;
            long v458;
            long v464;
            long v467;
            long v469;
            long v475;
            long v476;
            long v478;
            long v480;
            long v482;
            long v488;
            long v489;
            long v493;
            long v500;
            long v506;
            long v510;
            long v516;
            long v517;
            long v521;
            long v526;
            long v529;
            long v532;
            long v538;
            long v540;
            long v544;
            long v550;
            long v551;
            long v555;
            long v561;
            long v569;
            long v571;
            long v574;
            long v576;
            long v583;
            long v588;
            long v597;
            long v599;
            long v605;
            long v614;
            long v616;
            long v623;
            long v628;
            long v637;
            long v639;
            long v646;
            long v651;
            long v652;
            long v656;
            long v658;
            long v661;
            long v667;
            long v670;
            long v679;
            long v680;
            Object[] v681 = new Object[5];
            long v682;
            long v683;
            long v684;
            long v685;
            long v686;
            long v689;
            long v690;

        v9 = y5.a ^ 0x31CD41FEC1BD;
        if (((int)(NativeSupport.raw(3186, v679))) == 0) {
            v109 = Object.lookup();
            return;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v118 = MethodType.methodType();
            v685 = v109.findStatic();
            return;
            v123 = new Class[2];
            v129 = GetStaticObjectField(Long.class);
            v123[0] = v129;
            v123[1] = Long.TYPE;
            v132 = MethodType.methodType();
            v134 = new Object[3];
            v134[0] = v109;
            v134[1] = "E";
            v134[2] = v132;
            v679 = InternalUtil.invokeMethodHandle();
            v679 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 3186, v140);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        return;
        v682 = 1;
        v27 = Integer.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_642;
        }
        arg0[0] = /*value unresolved*/ null;
        v31 = Long.valueOf(y5.a ^ 0x14CBC76B4751);
        // [invalid target] y5.a ^ 0x14CBC76B4751[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_642;
        }
        v33 = self.m(y5.a ^ 0x14CBC76B4751);
        v685 = v33;
        if (v21 != 0) {
            if (((int)v685) < 0) {
                return;
            }
            // goto LABEL_33;
            v142 = env;
            if (NullPointerException.class == 0) {
                v143 = NativeSupport.raw(a1);
                v145 = env;
                if ((NativeSupport.raw(a1, v143, NumberFormatException.class)) == 0) {
                    if ((v143 instanceof NumberFormatException) == 0) {
                        // goto LABEL_646;
                    }
                    // goto LABEL_241;
                }
                // label LABEL_133:
                if (((int)(NativeSupport.raw(3199, v679))) != 0) {
                    // label LABEL_134:
                    v36 = env;
                    if (Object.class == 0) {
                        // goto LABEL_237;
                    }
                    v148 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v148[0] = v143;
                    if (Long.class == 0) {
                        // goto LABEL_182;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_182;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_182;
                    }
                    v154 = Long.valueOf();
                    v148[1] = v154;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_182;
                    }
                    v155 = Long.valueOf();
                    v148[2] = v155;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_182;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_182;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_182;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_182;
                    }
                    v159 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_182;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_182;
                    }
                    if (v159 != 0) {
                        Throw();
                        // goto LABEL_182;
                    }
                    v247 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_182;
                    // goto LABEL_287;
                }
                if (Object.class == 0) {
                    // goto LABEL_182;
                }
                if (lookup == 0) {
                    // goto LABEL_182;
                }
                v163 = Object.lookup();
                // goto LABEL_182;
                v36 = env;
                if (Class.class == 0) {
                    // goto LABEL_237;
                }
                v165 = NativeSupport.raw(a1, 3, Class.class, 0);
                v36 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_237;
                }
                NativeSupport.raw(a1, v165, 0, MethodHandles.Lookup.class);
                v36 = env;
                if (String.class == 0) {
                    // goto LABEL_237;
                }
                NativeSupport.raw(a1, v165, 1, String.class);
                v36 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_237;
                }
                NativeSupport.raw(a1, v165, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_182;
                }
                v172 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                // goto LABEL_182;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_182;
                }
                v174 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_284;
                }
                v661 = NativeSupport.raw(a1, aBxes);
                v163.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                v180 = env;
                v181 = NativeSupport.raw(a1, 3, Class.class, 0, v661, v172, MethodHandles.Lookup.class, v679);
                v180 = env;
                NativeSupport.raw(a1, v181, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_172;
                }
                v186 = env;
                if (Long.TYPE == 0) {
                    v192 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                v188 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v181[1] = v188;
                v181[2] = Long.TYPE;
                // label LABEL_172:
                // label LABEL_299:
                if ((v192 instanceof NumberFormatException) == 0) {
                    // goto LABEL_301;
                }
                // label LABEL_242:
                if (((int)(NativeSupport.raw(3209, v679))) == 0) {
                    v283 = Object.lookup();
                    return;
                    v285 = new Class[3];
                    v285[0] = MethodHandles.Lookup.class;
                    v285[1] = String.class;
                    v285[2] = MethodType.class;
                    v292 = MethodType.methodType();
                    return;
                    v283.findStatic();
                    return;
                    v297 = new Class[3];
                    v297[0] = Object.class;
                    v297[1] = Long.TYPE;
                    v297[2] = Long.TYPE;
                    v306 = MethodType.methodType();
                    v308 = new Object[3];
                    v308[0] = v283;
                    v308[1] = "E";
                    v308[2] = v306;
                    v679 = InternalUtil.invokeMethodHandle();
                    v679 = InternalUtil.spreadOf();
                    v314 = NewGlobalRef(v679);
                    v679 = sub_46EF4360ED20(a1, 3209, v314);
                }
                v271 = new Object[3];
                v271[0] = v192;
                v276 = Long.valueOf();
                v271[1] = v276;
                v277 = Long.valueOf();
                v271[2] = v277;
                v281 = InternalUtil.invokeSpread();
                if (v281 == 0) {
                    // goto LABEL_283;
                }
                // goto LABEL_253;
                v180 = env;
                v321 = NativeSupport.raw(a1, 3, Object.class, 0, v181);
                v321[0] = v163;
                v321[1] = "E";
                v321[2] = v191;
                v679 = InternalUtil.invokeMethodHandle();
                v679 = InternalUtil.spreadOf();
                v327 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 3199, v327);
                // goto LABEL_134;
                // goto LABEL_172;
                v192 = NativeSupport.raw(a1);
                // goto LABEL_299;
                v143 = NativeSupport.exceptionOccurred();
                // label LABEL_178:
                // goto LABEL_646;
                // label LABEL_177:
                NativeSupport.raw(a1);
                // goto LABEL_178;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_33:
            if (((int)(NativeSupport.raw(3205, v679))) != 0) {
                // goto LABEL_37;
            }
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            if (lookup == 0) {
                // goto LABEL_182;
            }
            v686 = Object.lookup();
            // goto LABEL_182;
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_237;
            }
            v236 = NativeSupport.raw(a1, 3, Class.class, 0);
            v36 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v236, 0, MethodHandles.Lookup.class);
            v36 = env;
            if (String.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v236, 1, String.class);
            v36 = env;
            if (MethodType.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v236, 2, MethodType.class);
            // label LABEL_182:
            v196 = NativeSupport.exceptionOccurred();
            // label LABEL_238:
            v269 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_591;
            }
            v161 = NativeSupport.raw(a1, v196, NumberFormatException.class);
            // goto LABEL_240;
            v174 = env;
            NativeSupport.raw(a1, aBxes);
            v684 = v686.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Integer.class == 0) {
                // goto LABEL_182;
            }
            v247 = env;
            v689 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_237;
            }
            v249 = NativeSupport.raw(a1, 3, Class.class, 0);
            v36 = env;
            if (Object.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v249, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            v247 = env;
            v255 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v249[1] = v255;
            v249[2] = Long.TYPE;
            v259 = MethodType.class.method();
            v36 = env;
            if (Object.class == 0) {
                // goto LABEL_237;
            }
            v261 = NativeSupport.raw(a1, 3, Object.class, 0, v249, v242);
            v261[0] = v686;
            v261[1] = "l";
            v261[2] = v259;
            v679 = InternalUtil.invokeMethodHandle();
            v679 = InternalUtil.spreadOf();
            v267 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 3205, v267);
            // label LABEL_37:
            v36 = env;
            v37 = NativeSupport.raw(a1, 3, Object.class, 0);
            v37[0] = v281.D;
            v43 = Long.valueOf();
            v37[1] = v43;
            v44 = Long.valueOf();
            v37[2] = v44;
            v48 = InternalUtil.invokeSpread();
            v680 = v48.intValue();
            // goto LABEL_51;
            // goto LABEL_182;
            // label LABEL_237:
            v196 = NativeSupport.raw(a1);
            // goto LABEL_238;
            // goto LABEL_182;
            // label LABEL_287:
            v196 = NativeSupport.raw(a1);
            // goto LABEL_238;
            // label LABEL_284:
            v196 = NativeSupport.raw(a1);
            // goto LABEL_238;
            v143 = NativeSupport.exceptionOccurred();
            v145 = env;
            if ((NativeSupport.raw(a1, v143, NumberFormatException.class)) == 0) {
                v161 = v143 instanceof NumberFormatException;
                // label LABEL_240:
                if (v161 == 0) {
                    // goto LABEL_646;
                }
                // label LABEL_241:
                // goto LABEL_242;
            }
            // goto LABEL_133;
            // goto LABEL_177;
        }
        // label LABEL_51:
        if (v680 >= 3) {
            if (((int)(NativeSupport.raw(3214, v679))) == 0) {
                v686 = Object.lookup();
                return;
                v199 = new Class[3];
                v202 = env;
                NativeSupport.raw(a1, v199, 0, MethodHandles.Lookup.class);
                v199[1] = String.class;
                v199[2] = MethodType.class;
                v207 = MethodType.methodType();
                return;
                v684 = v686.findStatic();
                v212 = new Class[4];
                v213 = env;
                NativeSupport.raw(a1, v212, 0, Object.class);
                v218 = env;
                NativeSupport.raw(a1, v212, 1, Integer.TYPE);
                v212[2] = Long.TYPE;
                v212[3] = Long.TYPE;
                v227 = MethodType.methodType();
                v228 = new Object[3];
                v228[0] = v686;
                v228[1] = "l";
                v228[2] = v227;
                v679 = InternalUtil.invokeMethodHandle();
                v679 = InternalUtil.spreadOf();
                v234 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 3214, v234);
            }
            v52 = new Object[4];
            v52[0] = self.D;
            v56 = Integer.valueOf();
            v52[1] = v56;
            v62 = Long.valueOf();
            v52[2] = v62;
            v63 = Long.valueOf();
            v52[3] = v63;
            v67 = InternalUtil.invokeSpread();
            v69 = v67 instanceof mB;
            if (v69 == 0) {
                // goto LABEL_643;
            }
            if (v67 == 0) {
                // label LABEL_642:
                // label LABEL_643:
                // label LABEL_283:
                return;
            }
            v680 = (int)(v67.h());
            v686 = v680;
            if (self == 0) {
                v331 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_340;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_339;
            }
            if (self.D == 0) {
                // goto LABEL_339;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (((int)(NativeSupport.raw(3222, v679))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_335;
                }
                if (lookup == 0) {
                    // goto LABEL_335;
                }
                v683 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                if (CallSite.class == 0) {
                    // goto LABEL_335;
                }
                v75 = env;
                if (Class.class == 0) {
                    // goto LABEL_102;
                }
                v76 = NativeSupport.raw(a1, 3, Class.class, 0);
                v75 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_102;
                }
                NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
                v75 = env;
                if (String.class == 0) {
                    // goto LABEL_102;
                }
                NativeSupport.raw(a1, v76, 1, String.class);
                v75 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_102;
                }
                NativeSupport.raw(a1, v76, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_335;
                }
                v82 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                if (y5.class == 0) {
                    // goto LABEL_335;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_335;
                }
                v84 = env;
                if (self.findStatic == 0) {
                    v107 = NativeSupport.raw(a1);
                    // goto LABEL_336;
                }
                v658 = NativeSupport.raw(a1, aBxes);
                v689 = v683.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                if (Object.class == 0) {
                    // goto LABEL_335;
                }
                v75 = env;
                if (Class.class == 0) {
                    // goto LABEL_102;
                }
                v89 = NativeSupport.raw(a1, 4, Class.class, 0, v658, v82, MethodHandles.Lookup.class);
                v90 = env;
                NativeSupport.raw(a1, v89, 0, Object.class);
                if (Integer.class == 0) {
                    // goto LABEL_335;
                }
                v94 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_307;
                }
                v95 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v96 = env;
                NativeSupport.raw(a1, v89, 1, v95);
                if (Long.class == 0) {
                    // goto LABEL_335;
                }
                v94 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_307:
                    v107 = NativeSupport.raw(a1);
                    // goto LABEL_336;
                }
                v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v89[2] = v101;
                v89[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_335;
                }
                v105 = MethodType.methodType();
                v75 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_102:
                    v107 = NativeSupport.raw(a1);
                    // goto LABEL_336;
                }
                v332 = NativeSupport.raw(a1, 3, Object.class, 0, v89);
                v332[0] = v683;
                v332[1] = "l";
                v332[2] = v105;
                if (InternalUtil.class == 0) {
                    // goto LABEL_335;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_335;
                }
                v679 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_335;
                }
                v679 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                v338 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 3222, v338);
            }
            v340 = env;
            if (Object.class == 0) {
                v360 = NativeSupport.raw(a1);
                // label LABEL_342:
                v362 = env;
                if ((NativeSupport.raw(a1, v360, NumberFormatException.class)) == 0) {
                    // goto LABEL_646;
                }
                // goto LABEL_344;
                // goto LABEL_645;
            }
            v341 = NativeSupport.raw(a1, 4, Object.class, 0);
            v341[0] = self.D;
            if (Integer.class == 0) {
                // goto LABEL_339;
            }
            if (Integer.class == 0) {
                // goto LABEL_339;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_339;
            }
            v345 = Integer.valueOf();
            v341[1] = v345;
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (Long.class == 0) {
                // goto LABEL_339;
            }
            if (Long.class == 0) {
                // goto LABEL_339;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_339;
            }
            v351 = Long.valueOf();
            v341[2] = v351;
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            v352 = Long.valueOf();
            v341[3] = v352;
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            // label LABEL_339:
            v360 = NativeSupport.exceptionOccurred();
            // goto LABEL_342;
            v356 = v354.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            // label LABEL_332:
            v680 = self.o;
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (v21 == 0) {
                // label LABEL_415:
                if (v680 == 0) {
                    // goto LABEL_546;
                }
                // goto LABEL_649;
                v431 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_599;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_649:
                if (y5.class == 0) {
                    // goto LABEL_598;
                }
                if (self.D == 0) {
                    // goto LABEL_598;
                }
                if (self == 0) {
                    v431 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_599;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_456;
                    }
                }
                if (((int)(NativeSupport.raw(3229, v679))) != 0) {
                    // goto LABEL_470;
                }
                if (Object.class == 0) {
                    // goto LABEL_598;
                }
                if (lookup == 0) {
                    // goto LABEL_598;
                }
                v685 = Object.lookup();
                // goto LABEL_598;
                v438 = env;
                // label LABEL_556:
                // goto LABEL_557;
                NativeSupport.raw(a1, v439, 0, v440);
                v442 = env;
                if (String.class == 0) {
                    // goto LABEL_465;
                }
                NativeSupport.raw(a1, v439, 1, String.class);
                v442 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_465;
                }
                NativeSupport.raw(a1, v439, 2, MethodType.class);
                v446 = MethodType.methodType();
                v450 = env;
                if (self.findStatic == 0) {
                    v475 = NativeSupport.raw(a1);
                    // goto LABEL_466;
                }
                NativeSupport.raw(a1, aBxes);
                v685 = v685.findStatic();
                v456 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_464;
                }
                v683 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v442 = env;
                if (Class.class == 0) {
                    // goto LABEL_465;
                }
                v458 = NativeSupport.raw(a1, 3, Class.class, 0);
                v442 = env;
                if (Object.class == 0) {
                    // goto LABEL_465;
                }
                NativeSupport.raw(a1, v458, 0, Object.class);
                v456 = env;
                v464 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v458[1] = v464;
                v458[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_456;
                }
                v467 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_456;
                }
                v442 = env;
                v469 = NativeSupport.raw(a1, 3, Object.class, 0, v458, v446);
                v469[0] = v685;
                v469[1] = "l";
                v469[2] = v467;
                if (InternalUtil.class == 0) {
                    // goto LABEL_456;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_456;
                }
                v679 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_456;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_456;
                }
                v679 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_456;
                }
                v480 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 3229, v480);
                // label LABEL_470:
                v438 = env;
                v482 = NativeSupport.raw(a1, 3, Object.class, 0);
                v482[0] = self.D;
                if (Long.class == 0) {
                    // goto LABEL_598;
                }
                if (Long.class == 0) {
                    // goto LABEL_598;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_598;
                }
                v488 = Long.valueOf();
                v482[1] = v488;
                if (NativeSupport.hasException()) {
                    // goto LABEL_598;
                }
                v489 = Long.valueOf();
                v482[2] = v489;
                if (NativeSupport.hasException()) {
                    // goto LABEL_598;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_598;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_598;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_598;
                }
                v493 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_598;
                }
                if (Integer.class == 0) {
                    // goto LABEL_598;
                }
                if (self.intValue == 0) {
                    // goto LABEL_598;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_598;
                }
                --LODWORD(v681[3]);
                if (Math.class == 0) {
                    // goto LABEL_598;
                }
                if (Math.class == 0) {
                    // goto LABEL_598;
                }
                v438 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_598;
                }
                if (((int)(NativeSupport.raw(3232, v679))) != 0) {
                    // label LABEL_516:
                    v438 = env;
                    v540 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v540[0] = self.D;
                    if (Integer.class == 0) {
                        // goto LABEL_598;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_598;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_598;
                    }
                    v544 = Integer.valueOf();
                    v540[1] = v544;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_598;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_598;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_598;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_598;
                    }
                    v550 = Long.valueOf();
                    v540[2] = v550;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_598;
                    }
                    v551 = Long.valueOf();
                    v540[3] = v551;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_598;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_598;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_598;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_598;
                    }
                    v555 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_598;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_598;
                    }
                    if (mB.class == 0) {
                        // goto LABEL_598;
                    }
                    if ((v555 instanceof mB) == 0) {
                        // goto LABEL_596;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_598;
                    }
                    // goto LABEL_598;
                    if (Long.class == 0) {
                        // goto LABEL_598;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_598;
                    }
                    v438 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_598;
                    }
                    v561 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] y5.a ^ 0x25A590155B37[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_598;
                    }
                    if (v555 != 0) {
                        v555[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_598;
                        }
                        if (y5.class == 0) {
                            // goto LABEL_598;
                        }
                        if (self.I == 0) {
                            // goto LABEL_598;
                        }
                        self.I(v555);
                        // label LABEL_546:
                        return;
                        v569 = Long.valueOf(y5.a ^ 0x5F6ED70C54D3);
        // [invalid target] y5.a ^ 0x5F6ED70C54D3[0] = /*value unresolved*/ null;
                        self.y(y5.a ^ 0x5F6ED70C54D3);
                        return;
                        // goto LABEL_642;
                        // goto LABEL_598;
                    }
                    // label LABEL_596:
                    v431 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_598;
                    // label LABEL_599:
                    v571 = NativeSupport.raw(a1);
                    // label LABEL_600:
                    v362 = env;
                    if ((NativeSupport.raw(a1, v571, NumberFormatException.class)) == 0) {
                        // goto LABEL_646;
                    }
                    // goto LABEL_602;
                    // label LABEL_645:
                    NativeSupport.raw(a1);
                    // goto LABEL_646;
                    // goto LABEL_556;
                }
                if (Object.class == 0) {
                    // goto LABEL_598;
                }
                if (lookup == 0) {
                    // goto LABEL_598;
                }
                v685 = Object.lookup();
                // goto LABEL_598;
                v438 = env;
                v500 = NativeSupport.raw(a1, 3, Class.class, 0);
                v438 = env;
                NativeSupport.raw(a1, v500, 0, MethodHandles.Lookup.class);
                v438 = env;
                NativeSupport.raw(a1, v500, 1, String.class);
                v438 = env;
                NativeSupport.raw(a1, v500, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_598;
                }
                v506 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_598;
                }
                if (y5.class == 0) {
                    // goto LABEL_598;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_598;
                }
                v510 = env;
                if (self.findStatic == 0) {
                    v571 = NativeSupport.raw(a1);
                    // goto LABEL_600;
                }
                v670 = NativeSupport.raw(a1, aBxes);
                v690 = v685.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_598;
                }
                if (Object.class == 0) {
                    // goto LABEL_598;
                }
                v438 = env;
                v516 = NativeSupport.raw(a1, 4, Class.class, 0, v670, v506, MethodHandles.Lookup.class);
                v517 = env;
                NativeSupport.raw(a1, v516, 0, Object.class);
                v431 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_599;
                }
                v521 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v516[1] = v521;
                v431 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_599;
                }
                v526 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v516[2] = v526;
                v516[3] = Long.TYPE;
                v529 = MethodType.methodType();
                v438 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_557:
                    v571 = NativeSupport.raw(a1);
                    // goto LABEL_600;
                }
                v532 = NativeSupport.raw(a1, 3, Object.class, 0, v516);
                v532[0] = v685;
                v532[1] = "l";
                v532[2] = v529;
                if (InternalUtil.class == 0) {
                    // goto LABEL_598;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_598;
                }
                v679 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_598;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_598;
                }
                v679 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_598;
                }
                v538 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 3232, v538);
                // goto LABEL_516;
                // label LABEL_598:
                v571 = NativeSupport.exceptionOccurred();
                // goto LABEL_600;
                // goto LABEL_556;
                // label LABEL_465:
                v475 = NativeSupport.raw(a1);
                // goto LABEL_466;
                // label LABEL_464:
                v475 = NativeSupport.raw(a1);
                // goto LABEL_466;
                // label LABEL_456:
                v475 = NativeSupport.exceptionOccurred();
                // label LABEL_466:
                v269 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_591;
                }
                if ((NativeSupport.raw(a1, v475, NumberFormatException.class)) == 0) {
                    // goto LABEL_646;
                }
                // label LABEL_602:
                if (((int)(NativeSupport.raw(3233, v679))) == 0) {
                    v614 = Object.lookup();
                    return;
                    v616 = new Class[3];
                    v616[0] = MethodHandles.Lookup.class;
                    v616[1] = String.class;
                    v616[2] = MethodType.class;
                    v623 = MethodType.methodType();
                    return;
                    v614.findStatic();
                    return;
                    v628 = new Class[3];
                    v628[0] = Object.class;
                    v628[1] = Long.TYPE;
                    v628[2] = Long.TYPE;
                    v637 = MethodType.methodType();
                    v639 = new Object[3];
                    v639[0] = v614;
                    v639[1] = "E";
                    v639[2] = v637;
                    v679 = InternalUtil.invokeMethodHandle();
                    v679 = InternalUtil.spreadOf();
                    v605 = NewGlobalRef(v679);
                    // goto LABEL_631;
                }
                // label LABEL_632:
                v646 = new Object[3];
                v646[0] = v475;
                v651 = Long.valueOf();
                v646[1] = v651;
                v652 = Long.valueOf();
                v646[2] = v652;
                v656 = InternalUtil.invokeSpread();
                if (v656 == 0) {
                    // goto LABEL_642;
                }
                // label LABEL_253:
                Throw();
                return;
            }
            if (((int)v656) != arg0) {
                // goto LABEL_415;
            }
            v421 = env;
            if (Long.valueOf == 0) {
                v476 = NativeSupport.raw(a1);
                // goto LABEL_559;
            }
            v422 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] y5.a ^ 0x3B779DEAF283[0] = /*value unresolved*/ null;
            if (self != 0) {
                self.z(y5.a ^ 0x3B779DEAF283);
                // goto LABEL_415;
            } else {
                v478 = env;
                if (NullPointerException.class == 0) {
                    v476 = NativeSupport.raw(a1);
                    // label LABEL_559:
                    v269 = env;
                    if ((NativeSupport.raw(a1, v476, NumberFormatException.class)) == 0) {
                        // goto LABEL_646;
                    }
                    // label LABEL_561:
                    // label LABEL_562:
                    if (((int)(NativeSupport.raw(3227, v679))) == 0) {
                        v574 = Object.lookup();
                        return;
                        v576 = new Class[3];
                        v576[0] = MethodHandles.Lookup.class;
                        v576[1] = String.class;
                        v576[2] = MethodType.class;
                        v583 = MethodType.methodType();
                        return;
                        v574.findStatic();
                        return;
                        v588 = new Class[3];
                        v588[0] = Object.class;
                        v588[1] = Long.TYPE;
                        v588[2] = Long.TYPE;
                        v597 = MethodType.methodType();
                        v599 = new Object[3];
                        v599[0] = v574;
                        v599[1] = "E";
                        v599[2] = v597;
                        v679 = InternalUtil.invokeMethodHandle();
                        v679 = InternalUtil.spreadOf();
                        v605 = NewGlobalRef(v679);
                        // label LABEL_631:
                        v679 = sub_46EF4360ED20(a1, 3227, v605);
                        // goto LABEL_632;
                    }
                    // goto LABEL_632;
                    // goto LABEL_591;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v476 = NativeSupport.exceptionOccurred();
            // goto LABEL_559;
            // goto LABEL_339;
            v331 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_332;
            // label LABEL_335:
            v107 = NativeSupport.exceptionOccurred();
            // label LABEL_336:
            v269 = env;
            if ((NativeSupport.raw(a1, v107, NumberFormatException.class)) == 0) {
                // goto LABEL_646;
            }
            // label LABEL_344:
            if (((int)(NativeSupport.raw(3225, v679))) != 0) {
                // goto LABEL_345;
            }
            if (Object.class == 0) {
                // goto LABEL_404;
            }
            if (lookup == 0) {
                // goto LABEL_404;
            }
            v378 = Object.lookup();
            // goto LABEL_404;
            v364 = env;
            if (Class.class == 0) {
                // goto LABEL_387;
            }
            v380 = NativeSupport.raw(a1, 3, Class.class, 0);
            v364 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v380, 0, MethodHandles.Lookup.class);
            v364 = env;
            if (String.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v380, 1, String.class);
            v364 = env;
            if (MethodType.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v380, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_404;
            }
            v387 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            // goto LABEL_404;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_404;
            }
            v389 = env;
            if (self.findStatic == 0) {
                v415 = NativeSupport.raw(a1);
                // goto LABEL_405;
            }
            v667 = NativeSupport.raw(a1, aBxes);
            v378.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            v395 = env;
            v396 = NativeSupport.raw(a1, 3, Class.class, 0, v667, v387, MethodHandles.Lookup.class);
            v395 = env;
            NativeSupport.raw(a1, v396, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_385;
            }
            v401 = env;
            if (Long.TYPE == 0) {
                v414 = NativeSupport.raw(a1);
                // label LABEL_411:
                if ((v414 instanceof NumberFormatException) != 0) {
                    // goto LABEL_562;
                }
                // label LABEL_301:
                Throw(v414);
                return;
            }
            v403 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v396[1] = v403;
            v396[2] = Long.TYPE;
            // label LABEL_385:
            // goto LABEL_411;
            v395 = env;
            v408 = NativeSupport.raw(a1, 3, Object.class, 0, v396);
            v408[0] = v378;
            v408[1] = "E";
            v408[2] = v406;
            v679 = InternalUtil.invokeMethodHandle();
            v679 = InternalUtil.spreadOf();
            v429 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 3225, v429);
            // label LABEL_345:
            v364 = env;
            v365 = NativeSupport.raw(a1, 3, Object.class, 0);
            v365[0] = v414;
            if (Long.class == 0) {
                // goto LABEL_404;
            }
            if (Long.class == 0) {
                // goto LABEL_404;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_404;
            }
            v371 = Long.valueOf();
            v365[1] = v371;
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            v372 = Long.valueOf();
            v365[2] = v372;
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_404;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_404;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_404;
            }
            v376 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (v376 != 0) {
                Throw();
                // label LABEL_404:
                v415 = NativeSupport.exceptionOccurred();
                // goto LABEL_405;
            }
            v426 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_404;
            v415 = NativeSupport.raw(a1);
            // label LABEL_405:
            v362 = env;
            if ((NativeSupport.raw(a1, v415, NumberFormatException.class)) == 0) {
                // goto LABEL_646;
            }
            // goto LABEL_561;
            // goto LABEL_645;
            // label LABEL_387:
            v415 = NativeSupport.raw(a1);
            // goto LABEL_405;
            // goto LABEL_385;
            v414 = NativeSupport.raw(a1);
            // goto LABEL_411;
            v143 = NativeSupport.exceptionOccurred();
            // label LABEL_646:
            Throw(v143);
            return;
            // label LABEL_591:
            NativeSupport.raw(a1);
            // goto LABEL_646;
            // label LABEL_340:
            v360 = NativeSupport.raw(a1);
            // goto LABEL_342;
        }
    }

    // native EA: 0x46ef42d80b10  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void f(Object[] arg0) {
            byte v11;
            long v15;
            byte v18;
            int v21;
            long v25;
            long v27;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v51;
            long v52;
            long v56;
            long v62;
            long v70;
            long v71;
            long v74;
            long v76;
            long v81;
            long v82;
            long v86;
            long v87;
            long v91;
            long v93;
            long v100;
            long v105;
            long v114;
            long v116;
            long v122;
            long v125;
            long v131;
            long v133;
            long v137;
            long v138;
            long v142;
            long v143;
            long v148;
            long v152;
            long v158;
            long v164;
            long v167;
            long v170;
            Object[] v171 = new Object[5];
            long v172;
            long v173;
            long v177;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] != 0) {
            v15 = arg0[1].longValue();
            if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
                // goto LABEL_98;
            }
            v18 = arg0[0] instanceof Integer;
            if (v18 == 0) {
                // goto LABEL_98;
            }
            if (arg0[0] != 0) {
                v21 = arg0[0].intValue();
                v25 = y5.a ^ v15;
                return;
                v27 = v21 | 0x5AB700000000;
                v31 = Integer.valueOf(v27);
                if ((v21 | 0x5AB700000000) != 0) {
                    v21 | 0x5AB700000000[0] = /*value unresolved*/ null;
                    v35 = Long.valueOf(v25 ^ 0x5AB701BE9FF5);
        // [invalid target] v25 ^ 0x5AB701BE9FF5[0] = /*value unresolved*/ null;
                    v170 = self.m(v25 ^ 0x5AB701BE9FF5);
                    if (((int)v170) < 0) {
                        return;
                    }
                    if (self == 0) {
                        v70 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_160;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                    }
                    if (y5.class == 0) {
                        // goto LABEL_82;
                    }
                    if (self.D == 0) {
                        // goto LABEL_82;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if (((int)(NativeSupport.raw(3187, v172))) != 0) {
                        // label LABEL_46:
                        v40 = env;
                        v41 = NativeSupport.raw(a1, 4, Object.class, 0);
                        v41[0] = self.D;
                        if (Integer.class == 0) {
                            // goto LABEL_82;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_82;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_82;
                        }
                        v45 = Integer.valueOf();
                        v41[1] = v45;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_82;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_82;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_82;
                        }
                        v51 = Long.valueOf();
                        v41[2] = v51;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        v52 = Long.valueOf();
                        v41[3] = v52;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_82;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_82;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_82;
                        }
                        v56 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        if (mB.class == 0) {
                            // goto LABEL_82;
                        }
                        if ((v56 instanceof mB) == 0) {
                            // goto LABEL_158;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_82;
                        }
                        // goto LABEL_82;
                        if (Long.class == 0) {
                            // goto LABEL_82;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_82;
                        }
                        v40 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        v62 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v25 ^ 0x6BD956C08393[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        if (v56 != 0) {
                            v56[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_82;
                            }
                            if (y5.class == 0) {
                                // goto LABEL_82;
                            }
                            if (self.I == 0) {
                                // goto LABEL_82;
                            }
                            self.I(v56);
                            return;
                            // goto LABEL_82;
                        }
                        // label LABEL_158:
                        v70 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_82;
                        // goto LABEL_160;
                        // label LABEL_154:
                        v71 = NativeSupport.raw(a1);
                        // goto LABEL_83;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_82;
                    }
                    if (lookup == 0) {
                        // goto LABEL_82;
                    }
                    v177 = Object.lookup();
                    // goto LABEL_82;
                    v40 = env;
                    if (Class.class == 0) {
                        // goto LABEL_154;
                    }
                    v125 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v40 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_154;
                    }
                    NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
                    v40 = env;
                    if (String.class == 0) {
                        // goto LABEL_154;
                    }
                    NativeSupport.raw(a1, v125, 1, String.class);
                    v40 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_154;
                    }
                    NativeSupport.raw(a1, v125, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_82;
                    }
                    v131 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    // goto LABEL_82;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_82;
                    }
                    v133 = env;
                    if (self.findStatic == 0) {
                        v71 = NativeSupport.raw(a1);
                        // goto LABEL_83;
                    }
                    v167 = NativeSupport.raw(a1, aBxes);
                    v173 = v177.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_82;
                    }
                    v40 = env;
                    if (Class.class == 0) {
                        // goto LABEL_154;
                    }
                    v137 = NativeSupport.raw(a1, 4, Class.class, 0, v167, v131);
                    v138 = env;
                    NativeSupport.raw(a1, v137, 0, Object.class);
                    if (Integer.class == 0) {
                        // label LABEL_82:
                        v71 = NativeSupport.exceptionOccurred();
                        // goto LABEL_83;
                    }
                    v70 = env;
                    v142 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v143 = env;
                    NativeSupport.raw(a1, v137, 1, v142);
                    if (Long.class == 0) {
                        // goto LABEL_82;
                    }
                    v70 = env;
                    v148 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v137[2] = v148;
                    v137[3] = Long.TYPE;
                    v152 = MethodType.methodType();
                    v40 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_154;
                    }
                    v158 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
                    v158[0] = v177;
                    v158[1] = "l";
                    v158[2] = v152;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_82;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_82;
                    }
                    v172 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_82;
                    }
                    v172 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    v164 = NewGlobalRef(v172);
                    v172 = sub_46EF4360ED20(a1, 3187, v164);
                    // goto LABEL_46;
                    // goto LABEL_82;
                    // label LABEL_160:
                    v71 = NativeSupport.raw(a1);
                    // label LABEL_83:
                    v74 = env;
                    if (NumberFormatException.class != 0) {
                        if ((NativeSupport.raw(a1, v71, NumberFormatException.class)) != 0) {
                            if (((int)(NativeSupport.raw(3190, v172))) == 0) {
                                v91 = Object.lookup();
                                return;
                                v93 = new Class[3];
                                v93[0] = MethodHandles.Lookup.class;
                                v93[1] = String.class;
                                v93[2] = MethodType.class;
                                v100 = MethodType.methodType();
                                return;
                                v91.findStatic();
                                return;
                                v105 = new Class[3];
                                v105[0] = Object.class;
                                v105[1] = Long.TYPE;
                                v105[2] = Long.TYPE;
                                v114 = MethodType.methodType();
                                v116 = new Object[3];
                                v116[0] = v91;
                                v116[1] = "E";
                                v116[2] = v114;
                                v172 = InternalUtil.invokeMethodHandle();
                                v172 = InternalUtil.spreadOf();
                                v122 = NewGlobalRef(v172);
                                v172 = sub_46EF4360ED20(a1, 3190, v122);
                            }
                            v76 = new Object[3];
                            v76[0] = v71;
                            v81 = Long.valueOf();
                            v76[1] = v81;
                            v82 = Long.valueOf();
                            v76[2] = v82;
                            v86 = InternalUtil.invokeSpread();
                            if (v86 != 0) {
                                v87 = env;
                                // label LABEL_103:
                                NativeSupport.raw(a1);
                                return;
                            }
                            // goto LABEL_97;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v87 = env;
                    // goto LABEL_103;
                }
            }
        }
        // label LABEL_97:
        // label LABEL_98:
    }

    // native EA: 0x46ef42d829a0  ((IF)V)
    // lift confidence: low
    public void d(int arg0, float arg1) {
            long v12;
            long v18;
            long v22;
            long v27;
            long v31;
            long v37;
            long v38;
            long v42;
            long v47;
            long v48;
            long v58;
            long v66;
            long v72;
            long v81;
            long v84;
            long v89;
            long v97;
            long v98;
            long v103;
            long v112;
            long v113;
            long v119;
            long v123;
            Object[] v124 = new Object[5];
            long v125;
            long v126;
            long v127;
            long v131;

        v12 = y5.a ^ 0x14CBC76B4751;
        return;
        v18 = Integer.valueOf();
        if (arg0 == 0) {
            // goto LABEL_87;
        }
        arg0[0] = /*value unresolved*/ null;
        v22 = Long.valueOf(v12);
        v12[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_87;
        }
        v123 = self.m(v12);
        if (((int)v123) >= 0) {
            if (((int)(NativeSupport.raw(3196, v126))) == 0) {
                v131 = Object.lookup();
                return;
                v81 = new Class[3];
                v84 = env;
                NativeSupport.raw(a1, v81, 0, MethodHandles.Lookup.class);
                v81[1] = String.class;
                v81[2] = MethodType.class;
                v89 = MethodType.methodType();
                v127 = v131.findStatic();
                v97 = new Class[4];
                v98 = env;
                NativeSupport.raw(a1, v97, 0, Object.class);
                v103 = env;
                NativeSupport.raw(a1, v97, 1, Integer.TYPE);
                v97[2] = Long.TYPE;
                v97[3] = Long.TYPE;
                v112 = MethodType.methodType();
                v113 = new Object[3];
                v113[0] = v131;
                v113[1] = "l";
                v113[2] = v112;
                v126 = InternalUtil.invokeMethodHandle();
                v126 = InternalUtil.spreadOf();
                v119 = NewGlobalRef(v126);
                v126 = sub_46EF4360ED20(a1, 3196, v119);
            }
            v27 = new Object[4];
            v27[0] = self.D;
            v31 = Integer.valueOf();
            v27[1] = v31;
            v37 = Long.valueOf();
            v27[2] = v37;
            v38 = Long.valueOf();
            v27[3] = v38;
            v42 = InternalUtil.invokeSpread();
            if ((v42 instanceof mB) == 0) {
                // label LABEL_88:
                return;
            }
            v123 = arg1;
            if (v42 != 0) {
                v42.G(v123);
                memset(stack, 0, 24);
                return;
                v47 = y5.a ^ 0x44111075E71B;
                v48 = y5.a ^ 0x44111075E71B;
                v125 = 2;
        // [invalid target] if ((y5.a ^ 0x44111075E71B) == 0) {
                    // goto LABEL_87;
                }
                v48[0] = /*value unresolved*/ null;
                if (0x938E2C62F76C7ECA == 0) {
                    // goto LABEL_87;
                }
                0x938E2C62F76C7ECA[0] = /*value unresolved*/ null;
                if (v123 == 0) {
                    // goto LABEL_87;
                }
                v123[0] = /*value unresolved*/ null;
                if (v42 != 0) {
                    v42.c(v123);
                    return;
                    v58 = Long.valueOf(y5.a ^ 0x25A590155B37);
        // [invalid target] y5.a ^ 0x25A590155B37[0] = /*value unresolved*/ null;
                    if (v42 != 0) {
                        v42[0] = /*value unresolved*/ null;
                        self.I(v42);
                        return;
                        v66 = Long.valueOf(y5.a ^ 0x6F96B0F8B955);
        // [invalid target] y5.a ^ 0x6F96B0F8B955[0] = /*value unresolved*/ null;
                        self.T(y5.a ^ 0x6F96B0F8B955);
                        v72 = Long.valueOf(y5.a ^ 0x5F6ED70C54D3);
        // [invalid target] y5.a ^ 0x5F6ED70C54D3[0] = /*value unresolved*/ null;
                        self.y(y5.a ^ 0x5F6ED70C54D3);
                        return;
                        // goto LABEL_87;
                        return;
                    }
                }
            }
            // label LABEL_87:
            // goto LABEL_88;
        }
    }

    // native EA: 0x46ef42d84200  ((ILjava/lang/CharSequence;)V)
    // lift confidence: low
    public void f(int arg0, CharSequence arg1) {
            long v11;
            long v17;
            long v21;
            long v26;
            long v30;
            long v36;
            long v37;
            long v41;
            long v46;
            long v47;
            long v50;
            long v51;
            long v54;
            long v58;
            long v61;
            long v66;
            long v71;
            long v72;
            long v77;
            long v86;
            long v87;
            long v93;
            long v97;
            long v99;
            long v100;
            long v102;
            long v103;
            long v104;
            long v106;
            long v112;
            long v117;
            long v120;
            long v121;
            long v123;
            byte v125;
            long v126;
            long v128;
            long v132;
            long v134;
            long v135;
            long v138;
            long v141;
            long v143;
            long v150;
            long v151;
            long v156;
            long v158;
            long v161;
            long v163;
            long v169;
            byte v170;
            long v171;
            long v172;
            long v173;
            long v178;
            long v180;
            long v186;
            long v187;
            long v191;
            long v194;
            long v200;
            long v206;
            long v211;
            long v213;
            long v215;
            long v216;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;

        v11 = y5.a ^ 0x14CBC76B4751;
        return;
        v17 = Integer.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_227;
        }
        arg0[0] = /*value unresolved*/ null;
        v21 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_227;
        }
        v213 = self.m(v11);
        if (((int)v213) >= 0) {
            v223 = y5.a ^ 0x33811EB636DD;
            if (((int)(NativeSupport.raw(3208, v216))) == 0) {
                v220 = Object.lookup();
                return;
                v58 = new Class[3];
                v61 = env;
                NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
                v58[1] = String.class;
                v58[2] = MethodType.class;
                v66 = MethodType.methodType();
                return;
                v219 = v220.findStatic();
                v71 = new Class[4];
                v72 = env;
                NativeSupport.raw(a1, v71, 0, Object.class);
                v77 = env;
                NativeSupport.raw(a1, v71, 1, Integer.TYPE);
                v71[2] = Long.TYPE;
                v71[3] = Long.TYPE;
                v86 = MethodType.methodType();
                v87 = new Object[3];
                v87[0] = v220;
                v87[1] = "l";
                v87[2] = v86;
                v216 = InternalUtil.invokeMethodHandle();
                v216 = InternalUtil.spreadOf();
                v93 = NewGlobalRef(v216);
                v216 = sub_46EF4360ED20(a1, 3208, v93);
            }
            v26 = new Object[4];
            v26[0] = self.D;
            v30 = Integer.valueOf();
            v26[1] = v30;
            v36 = Long.valueOf();
            v26[2] = v36;
            v37 = Long.valueOf();
            v26[3] = v37;
            v41 = InternalUtil.invokeSpread();
            if ((v41 instanceof mB) == 0) {
                // goto LABEL_228;
            }
            if (arg1 == 0) {
                // goto LABEL_227;
            }
            0x42485BF2F9AFAF0C = 0;
            return;
            v46 = y5.a ^ 0x33811EB636DD;
            v47 = y5.a ^ 0x33811EB636DD;
            v215 = 2;
        // [invalid target] if ((y5.a ^ 0x33811EB636DD) == 0) {
                // goto LABEL_227;
            }
            v47[0] = /*value unresolved*/ null;
            if (0x42485BF2F9AFAF0C == 0) {
                // goto LABEL_227;
            }
            0x42485BF2F9AFAF0C[0] = /*value unresolved*/ null;
            v50 = arg1.toString();
            v51 = arg1.toString();
            if ((arg1.toString()) == 0) {
                // goto LABEL_227;
            }
            v51[0] = /*value unresolved*/ null;
            if (v41 == 0) {
                // goto LABEL_227;
            }
            v41.c(arg1.toString());
            if (CharSequence.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v99 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_230;
                }
                if ((NativeSupport.raw(a1, v97, NumberFormatException.class)) == 0) {
                    // goto LABEL_231;
                }
                // goto LABEL_207;
            }
            if (arg1 == 0) {
                // goto LABEL_128;
            }
            v213 = arg1.toString();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            if (((int)(NativeSupport.raw(3212, v222))) != 0) {
            } else {
                __rdtsc();
                v100 = NativeSupport.newString(&37);
                if (String.class == 0) {
                    // goto LABEL_202;
                }
                if (self.intern == 0) {
                    // goto LABEL_202;
                }
                v222 = v100.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_202;
                }
                v102 = NewGlobalRef(v222);
                v54 = sub_46EF4360ED20(a1, 3212, v102);
            }
            if (((int)(NativeSupport.raw(3213, v221))) != 0) {
            } else {
                v104 = NativeSupport.newString(0);
                if (String.class == 0) {
                    // goto LABEL_202;
                }
                if (self.intern == 0) {
                    // goto LABEL_202;
                }
                v221 = v104.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_202;
                }
                v106 = NewGlobalRef(v221);
                v103 = sub_46EF4360ED20(a1, 3213, v106);
            }
            if (String.class == 0) {
                // goto LABEL_193;
            }
            if (self.replace == 0) {
                // goto LABEL_193;
            }
            if (v213 == 0) {
                // goto LABEL_128;
            }
            v213 = v213.replace(v54, v103);
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            if (self.trim == 0) {
                // goto LABEL_193;
            }
            if (v213 == 0) {
                // label LABEL_128:
                v120 = env;
                if (NullPointerException.class == 0) {
                    v121 = NativeSupport.raw(a1);
                    // goto LABEL_194;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_193;
            }
            v213 = v213.trim();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            v112 = env;
            if (Float.parseFloat == 0) {
                // goto LABEL_199;
            }
            v213 = float(a1, Float.class, Float.parseFloat, v213);
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            if (Float.class == 0) {
                v97 = NativeSupport.exceptionOccurred();
                v123 = env;
                if ((NativeSupport.raw(a1, v97, NumberFormatException.class)) == 0) {
                    v125 = v97 instanceof NumberFormatException;
                    // goto LABEL_196;
                }
                // label LABEL_141:
                if (((int)(NativeSupport.raw(3217, v216))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_202;
                    }
                    if (lookup == 0) {
                        // goto LABEL_202;
                    }
                    v132 = Object.lookup();
                    // goto LABEL_202;
                    v134 = env;
                    if (Class.class == 0) {
                        // goto LABEL_172;
                    }
                    v135 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v134 = env;
                    // label LABEL_172:
                    v171 = NativeSupport.raw(a1);
                    // goto LABEL_203;
                    NativeSupport.raw(a1, v135, 2, v138);
                    if (methodType == 0) {
                        // goto LABEL_202;
                    }
                    v141 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_202;
                    }
                    // goto LABEL_202;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_202;
                    }
                    v143 = env;
                    if (self.findStatic == 0) {
                        v171 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                    v211 = NativeSupport.raw(a1, aBxes);
                    v223 = v132.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_202;
                    }
                    if (NumberFormatException.class == 0) {
                        v172 = NativeSupport.exceptionOccurred();
                        v173 = env;
                        // goto LABEL_232;
                    }
                    v150 = env;
                    if (Class.class == 0) {
                        // goto LABEL_176;
                    }
                    v151 = NativeSupport.raw(a1, 3, Class.class, 0, v211, v141);
                    v150 = env;
                    if (Object.class == 0) {
                        // goto LABEL_176;
                    }
                    NativeSupport.raw(a1, v151, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_169;
                    }
                    v156 = env;
                    if (Long.TYPE == 0) {
                        v169 = NativeSupport.raw(a1);
                        // goto LABEL_177;
                    }
                    v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v151[1] = v158;
                    v151[2] = Long.TYPE;
                    // label LABEL_169:
                    v169 = NativeSupport.exceptionOccurred();
                    // label LABEL_177:
                    if ((v169 instanceof NumberFormatException) != 0) {
                        // goto LABEL_207;
                    }
                    v173 = env;
                    // label LABEL_232:
                    NativeSupport.raw(a1, v169);
                    return;
                    v150 = env;
                    if (Object.class == 0) {
                        // label LABEL_176:
                        v169 = NativeSupport.raw(a1);
                        // goto LABEL_177;
                    }
                    v163 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
                    v163[0] = v132;
                    v163[1] = "E";
                    v163[2] = v161;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_169;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_169;
                    }
                    v216 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_169;
                    }
                    v216 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    v178 = NewGlobalRef(v216);
                    v216 = sub_46EF4360ED20(a1, 3217, v178);
                }
                v112 = env;
                v180 = NativeSupport.raw(a1, 3, Object.class, 0);
                v180[0] = v169;
                v186 = Long.valueOf();
                v180[1] = v186;
                v187 = Long.valueOf();
                v180[2] = v187;
                v191 = InternalUtil.invokeSpread();
                if (v191 != 0) {
                    Throw();
                } else {
                    v194 = env;
                    if (NullPointerException.class == 0) {
                        v171 = NativeSupport.raw(a1);
                        // label LABEL_203:
                        v99 = env;
                        v170 = NativeSupport.raw(a1, v171, NumberFormatException.class);
                        // label LABEL_205:
                        if (v170 != 0) {
                            // goto LABEL_207;
                        }
                        // goto LABEL_231;
                        // goto LABEL_230;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_202:
                v171 = NativeSupport.exceptionOccurred();
                // goto LABEL_203;
                // goto LABEL_193;
                // label LABEL_199:
                v121 = NativeSupport.raw(a1);
                // label LABEL_194:
                v99 = env;
                v125 = NativeSupport.raw(a1, v121, NumberFormatException.class);
                // label LABEL_196:
                if (v125 != 0) {
                    // goto LABEL_207;
                }
                // goto LABEL_231;
                // label LABEL_230:
                NativeSupport.raw(a1);
                // goto LABEL_231;
                // label LABEL_170:
                NativeSupport.raw(a1);
                // label LABEL_231:
                v173 = env;
                // goto LABEL_232;
            }
            if (Float.class == 0) {
                // goto LABEL_137;
            }
            v117 = env;
            if (Float.isFinite == 0) {
                v126 = NativeSupport.raw(a1);
                // goto LABEL_139;
            }
            v213 = NativeSupport.raw(a1, Float.class, Float.isFinite, v171);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            if (((int)v213) != 0) {
                0x424275B681C71D4D = v213 / 100.0;
                if (v41 != 0) {
                    v41.G(0x424275B681C71D4D);
                    // goto LABEL_207;
                } else {
                    v128 = env;
                    if (NullPointerException.class == 0) {
                        v126 = NativeSupport.raw(a1);
                        // label LABEL_139:
                        v123 = env;
                        if ((NativeSupport.raw(a1, v126, NumberFormatException.class)) == 0) {
                            v170 = v126 instanceof NumberFormatException;
                            // goto LABEL_205;
                        }
                        // goto LABEL_141;
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_137:
                v126 = NativeSupport.exceptionOccurred();
                // goto LABEL_139;
            }
            // label LABEL_207:
            return;
            v200 = Long.valueOf(y5.a ^ 0x6F96B0F8B955);
        // [invalid target] y5.a ^ 0x6F96B0F8B955[0] = /*value unresolved*/ null;
            self.T(y5.a ^ 0x6F96B0F8B955);
            v206 = Long.valueOf(y5.a ^ 0x5F6ED70C54D3);
        // [invalid target] y5.a ^ 0x5F6ED70C54D3[0] = /*value unresolved*/ null;
            self.y(y5.a ^ 0x5F6ED70C54D3);
            return;
            // goto LABEL_227;
            return;
            // label LABEL_227:
            // label LABEL_228:
            return;
            // label LABEL_193:
            v121 = NativeSupport.exceptionOccurred();
            // goto LABEL_194;
        }
    }

    // native EA: 0x46ef42d86b00  ((ILjava/lang/CharSequence;)V)
    // lift confidence: low
    public void s(int arg0, CharSequence arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v29;
            long v33;
            long v37;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v59;
            long v60;
            long v67;
            long v73;
            long v80;
            long v89;
            long v91;
            long v97;
            long v99;
            long v104;
            long v105;
            long v109;
            long v112;
            long v114;
            long v115;
            long v121;
            long v122;
            long v124;
            long v126;
            long v128;
            long v131;
            long v137;
            long v140;
            long v146;
            long v149;
            long v151;
            long v157;
            long v161;
            long v164;
            long v169;
            long v174;
            long v175;
            long v180;
            long v188;
            long v189;
            long v194;
            long v199;
            long v206;
            long v208;
            long v214;
            long v217;
            long v219;
            long v225;
            long v227;
            long v233;
            long v234;
            long v238;
            long v241;
            long v243;
            long v246;
            long v249;
            long v255;
            long v260;
            long v265;
            long v268;
            long v270;
            long v276;
            long v278;
            long v282;
            long v288;
            long v289;
            long v293;
            long v299;
            long v301;
            long v307;
            long v315;
            long v330;
            long v332;
            long v338;
            long v340;
            long v344;
            long v349;
            long v351;
            long v352;
            long v360;
            long v363;
            long v366;
            long v368;
            long v375;
            long v380;
            long v389;
            long v391;
            long v397;
            long v399;
            long v404;
            long v405;
            long v409;
            long v417;
            long v425;
            Object[] v427 = new Object[6];
            long v428;
            long v429;
            long v430;
            long v431;
            long v433;
            long v435;

        v11 = y5.a ^ 0x1AD813A9CEEB;
        if (((int)(NativeSupport.raw(3221, v425))) == 0) {
            v126 = Object.lookup();
            return;
            v128 = new Class[3];
            v131 = env;
            NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
            v128[1] = String.class;
            v128[2] = MethodType.class;
            v137 = MethodType.methodType();
            v431 = v126.findStatic();
            return;
            v140 = new Class[2];
            v146 = GetStaticObjectField(Long.class);
            v140[0] = v146;
            v140[1] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v126;
            v151[1] = "E";
            v151[2] = v149;
            v425 = InternalUtil.invokeMethodHandle();
            v425 = InternalUtil.spreadOf();
            v157 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3221, v157);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        return;
        v29 = Integer.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_379;
        }
        arg0[0] = /*value unresolved*/ null;
        v33 = Long.valueOf(y5.a ^ 0x14CBC76B4751);
        // [invalid target] y5.a ^ 0x14CBC76B4751[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_379;
        }
        v431 = self.m(y5.a ^ 0x14CBC76B4751);
        if (((int)(self.m(y5.a ^ 0x14CBC76B4751))) < 0) {
            return;
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(3246, v425))) == 0) {
            v429 = Object.lookup();
            v161 = new Class[3];
            v164 = env;
            NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
            v161[1] = String.class;
            v161[2] = MethodType.class;
            v169 = MethodType.methodType();
            v433 = v429.findStatic();
            v174 = new Class[4];
            v175 = env;
            NativeSupport.raw(a1, v174, 0, Object.class);
            v180 = env;
            NativeSupport.raw(a1, v174, 1, Integer.TYPE);
            v174[2] = Long.TYPE;
            v174[3] = Long.TYPE;
            v188 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v429;
            v189[1] = "l";
            v189[2] = v188;
            v425 = InternalUtil.invokeMethodHandle();
            v425 = InternalUtil.spreadOf();
            v194 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3246, v194);
        }
        v37 = new Object[4];
        v37[0] = self.D;
        v40 = Integer.valueOf();
        v41 = env;
        NativeSupport.raw(a1, v37, 1, v40);
        v47 = Long.valueOf();
        v37[2] = v47;
        v48 = Long.valueOf();
        v37[3] = v48;
        v52 = InternalUtil.invokeSpread();
        if ((v52 instanceof mB) == 0) {
            // goto LABEL_380;
        }
        if (arg1 == 0) {
            // goto LABEL_379;
        }
        return;
        v428 = 2;
        if (0 == 0) {
            // goto LABEL_379;
        }
        0[0] = /*value unresolved*/ null;
        v59 = arg1.toString();
        v60 = arg1.toString();
        if ((arg1.toString()) == 0) {
            // goto LABEL_379;
        }
        v60[0] = /*value unresolved*/ null;
        if (0 == 0) {
            // goto LABEL_379;
        }
        0[0] = /*value unresolved*/ null;
        if (v52 == 0) {
            // goto LABEL_379;
        }
        v52.c(0);
        if (((int)(NativeSupport.raw(3249, v425))) == 0) {
            v430 = Object.lookup();
            return;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v73 = MethodType.methodType();
            v430 = v430.findStatic();
            v80 = new Class[3];
            v80[0] = Object.class;
            v80[1] = Long.TYPE;
            v80[2] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v430;
            v91[1] = "E";
            v91[2] = v89;
            v425 = InternalUtil.invokeMethodHandle();
            v425 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3249, v97);
        }
        v99 = new Object[3];
        v99[0] = arg1.toString();
        v104 = Long.valueOf();
        v99[1] = v104;
        v105 = Long.valueOf();
        v99[2] = v105;
        v109 = InternalUtil.invokeSpread();
        return;
        if (v109 != 0) {
            if (mB.class == 0) {
                // goto LABEL_332;
            }
            if (self.k == 0) {
                // goto LABEL_332;
            }
            if (v52 == 0) {
                // goto LABEL_330;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (((int)(NativeSupport.raw(3252, v425))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_332;
                }
                if (lookup == 0) {
                    // goto LABEL_332;
                }
                v112 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_125;
                }
                // goto LABEL_332;
                v114 = env;
                if (Class.class == 0) {
                    // goto LABEL_336;
                }
                v115 = NativeSupport.raw(a1, 3, Class.class, 0);
                v114 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_336;
                }
                NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
                v114 = env;
                if (String.class == 0) {
                    // goto LABEL_336;
                }
                NativeSupport.raw(a1, v115, 1, String.class);
                v114 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_336;
                }
                NativeSupport.raw(a1, v115, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_332;
                }
                v121 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // label LABEL_125:
                    v122 = NativeSupport.exceptionOccurred();
                    v124 = env;
                    if ((NativeSupport.raw(a1, v122, NumberFormatException.class)) == 0) {
                        // goto LABEL_383;
                    }
                    // goto LABEL_339;
                    // goto LABEL_382;
                }
                // goto LABEL_332;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_332;
                }
                v199 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_335;
                }
                NativeSupport.raw(a1, aBxes);
                v430 = v112.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                if (Double.class == 0) {
                    // goto LABEL_332;
                }
                v206 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, Double.class, Double.TYPE);
                v114 = env;
                if (Class.class == 0) {
                    // goto LABEL_336;
                }
                v208 = NativeSupport.raw(a1, 3, Class.class, 0);
                v114 = env;
                if (Object.class == 0) {
                    // goto LABEL_336;
                }
                NativeSupport.raw(a1, v208, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_332;
                }
                v206 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_333;
                }
                v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v208[1] = v214;
                v208[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_332;
                }
                v217 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                v114 = env;
                if (Object.class == 0) {
                    // goto LABEL_336;
                }
                v219 = NativeSupport.raw(a1, 3, Object.class, 0, v208, v121);
                v219[0] = v112;
                v219[1] = "l";
                v219[2] = v217;
                if (InternalUtil.class == 0) {
                    // goto LABEL_332;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_332;
                }
                v425 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_332;
                }
                v425 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                v225 = NewGlobalRef(v425);
                v425 = sub_46EF4360ED20(a1, 3252, v225);
            }
            v114 = env;
            if (Object.class == 0) {
                // goto LABEL_336;
            }
            v227 = NativeSupport.raw(a1, 3, Object.class, 0);
            v227[0] = v52.k();
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_332;
            }
            v233 = Long.valueOf();
            v227[1] = v233;
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v234 = Long.valueOf();
            v227[2] = v234;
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
            v238 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (Double.class == 0) {
                // goto LABEL_332;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_332;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v427 = v427 * 255.0;
            if (((int)(NativeSupport.raw(3254, v425))) != 0) {
                // goto LABEL_249;
            }
            if (Object.class == 0) {
                // goto LABEL_332;
            }
            if (lookup == 0) {
                // goto LABEL_332;
            }
            v241 = Object.lookup();
            // goto LABEL_332;
            v114 = env;
            if (Class.class == 0) {
                // goto LABEL_336;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v114 = env;
            // label LABEL_336:
            v363 = NativeSupport.raw(a1);
            // label LABEL_337:
            v124 = env;
            if ((NativeSupport.raw(a1, v363, NumberFormatException.class)) != 0) {
                // label LABEL_339:
                if (((int)(NativeSupport.raw(3256, v425))) == 0) {
                    v366 = Object.lookup();
                    return;
                    v368 = new Class[3];
                    v368[0] = MethodHandles.Lookup.class;
                    v368[1] = String.class;
                    v368[2] = MethodType.class;
                    v375 = MethodType.methodType();
                    return;
                    v366.findStatic();
                    return;
                    v380 = new Class[3];
                    v380[0] = Object.class;
                    v380[1] = Long.TYPE;
                    v380[2] = Long.TYPE;
                    v389 = MethodType.methodType();
                    v391 = new Object[3];
                    v391[0] = v366;
                    v391[1] = "E";
                    v391[2] = v389;
                    v425 = InternalUtil.invokeMethodHandle();
                    v425 = InternalUtil.spreadOf();
                    v397 = NewGlobalRef(v425);
                    v425 = sub_46EF4360ED20(a1, 3256, v397);
                }
                v399 = new Object[3];
                v399[0] = v363;
                v404 = Long.valueOf();
                v399[1] = v404;
                v405 = Long.valueOf();
                v399[2] = v405;
                v409 = InternalUtil.invokeSpread();
                if (v409 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_379;
            }
            // label LABEL_383:
            Throw(v363);
            return;
            // label LABEL_382:
            NativeSupport.raw(a1);
            // goto LABEL_383;
            NativeSupport.raw(a1, v243, 2, v246);
            if (methodType == 0) {
                // goto LABEL_332;
            }
            v249 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            // goto LABEL_332;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_332;
            }
            v199 = env;
            v417 = NativeSupport.raw(a1, aBxes);
            v430 = v241.findStatic();
            // goto LABEL_332;
            v114 = env;
            if (Class.class == 0) {
                // goto LABEL_336;
            }
            v255 = NativeSupport.raw(a1, 4, Class.class, 0, v417, v249, MethodHandles.Lookup.class);
            v114 = env;
            if (Object.class == 0) {
                // goto LABEL_336;
            }
            NativeSupport.raw(a1, v255, 0, Object.class);
            v206 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_333;
            }
            v260 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v255[1] = v260;
            v206 = env;
            v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v255[2] = v265;
            v255[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_332;
            }
            v268 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v114 = env;
            v270 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
            v270[0] = v241;
            v270[1] = "l";
            v270[2] = v268;
            if (InternalUtil.class == 0) {
                // goto LABEL_332;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_332;
            }
            v425 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_332;
            }
            v425 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v276 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3254, v276);
            // label LABEL_249:
            v114 = env;
            v278 = NativeSupport.raw(a1, 4, Object.class, 0);
            v278[0] = 0xBA745CEF8CD8E57B;
            if (Double.class == 0) {
                // goto LABEL_332;
            }
            if (Double.class == 0) {
                // goto LABEL_332;
            }
            if (Double.valueOf == 0) {
                // goto LABEL_332;
            }
            v282 = Double.valueOf();
            v278[1] = v282;
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_332;
            }
            v288 = Long.valueOf();
            v278[2] = v288;
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v289 = Long.valueOf();
            v278[3] = v289;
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
            v293 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (mB.class == 0) {
                // goto LABEL_332;
            }
            if (self.s == 0) {
                // goto LABEL_332;
            }
            if (v409 != 0) {
                v409.s(v293);
                // goto LABEL_268;
                // goto LABEL_332;
            }
            // label LABEL_330:
            v206 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_332;
            // goto LABEL_333;
            // goto LABEL_336;
            // goto LABEL_336;
            // label LABEL_333:
            v363 = NativeSupport.raw(a1);
            // goto LABEL_337;
            // label LABEL_332:
            v363 = NativeSupport.exceptionOccurred();
            // goto LABEL_337;
            // label LABEL_335:
            v363 = NativeSupport.raw(a1);
            // goto LABEL_337;
        }
        // label LABEL_268:
        if (((int)(NativeSupport.raw(3258, v425))) == 0) {
            v299 = Object.lookup();
            return;
            v301 = new Class[3];
            v301[0] = MethodHandles.Lookup.class;
            v301[1] = String.class;
            v301[2] = MethodType.class;
            v307 = MethodType.methodType();
            v435 = v299.findStatic();
            v315 = new Class[5];
            v315[0] = Object.class;
            v315[1] = Integer.TYPE;
            v315[2] = Long.TYPE;
            v315[3] = Long.TYPE;
            v315[4] = Long.TYPE;
            v330 = MethodType.methodType();
            v332 = new Object[3];
            v332[0] = v299;
            v332[1] = "l";
            v332[2] = v330;
            v425 = InternalUtil.invokeMethodHandle();
            v425 = InternalUtil.spreadOf();
            v338 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3258, v338);
        }
        v340 = new Object[5];
        v340[0] = self.D;
        v344 = Integer.valueOf();
        v340[1] = v344;
        v349 = Long.valueOf();
        v340[2] = v349;
        v351 = Long.valueOf();
        v340[3] = v351;
        v352 = Long.valueOf();
        v340[4] = v352;
        InternalUtil.invokeSpread();
        return;
        v360 = Long.valueOf(y5.a ^ 0x5F6ED70C54D3);
        // [invalid target] y5.a ^ 0x5F6ED70C54D3[0] = /*value unresolved*/ null;
        self.y(y5.a ^ 0x5F6ED70C54D3);
        return;
        // goto LABEL_379;
    }

    // native EA: 0x46ef42d8bc30  ((ILjava/lang/CharSequence;)V)
    // lift confidence: low
    public void m(int arg0, CharSequence arg1) {
            long v11;
            long v17;
            long v21;
            long v25;
            long v29;
            long v35;
            long v36;
            long v40;
            long v45;
            long v46;
            long v53;
            long v57;
            long v60;
            long v65;
            long v70;
            long v71;
            long v76;
            long v85;
            long v86;
            long v92;
            long v96;
            long v98;
            long v99;
            long v100;
            long v102;
            long v108;
            long v113;
            float v118;
            long v120;
            long v122;
            long v128;
            long v130;
            long v135;
            long v140;
            long v141;
            long v146;
            long v149;
            long v151;
            long v157;
            long v159;
            long v163;
            long v169;
            long v170;
            long v174;
            long v176;
            long v178;
            long v179;
            long v181;
            long v183;
            long v186;
            long v188;
            long v189;
            long v192;
            long v195;
            long v197;
            long v204;
            long v205;
            long v210;
            long v212;
            long v215;
            long v217;
            long v223;
            byte v226;
            long v227;
            long v228;
            long v231;
            long v233;
            long v239;
            long v240;
            long v244;
            long v246;
            long v248;
            long v253;
            long v255;
            long v261;
            long v268;
            long v283;
            long v285;
            long v291;
            long v293;
            long v297;
            long v302;
            long v304;
            long v305;
            long v313;
            long v319;
            long v320;
            long v322;
            Object[] v323 = new Object[5];
            long v324;
            long v325;
            long v326;
            long v328;
            long v329;
            long v331;
            long v332;
            long v333;

        v11 = y5.a ^ 0x14CBC76B4751;
        return;
        v17 = Integer.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_320;
        }
        arg0[0] = /*value unresolved*/ null;
        v21 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_320;
        }
        v322 = self.m(v11);
        v329 = v322;
        if (((int)v322) >= 0) {
            v331 = y5.a ^ 0x1861E6ECFF05;
            if (((int)(NativeSupport.raw(3228, v325))) == 0) {
                v328 = Object.lookup();
                return;
                v57 = new Class[3];
                v60 = env;
                NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
                v57[1] = String.class;
                v57[2] = MethodType.class;
                v65 = MethodType.methodType();
                return;
                v326 = v328.findStatic();
                v70 = new Class[4];
                v71 = env;
                NativeSupport.raw(a1, v70, 0, Object.class);
                v76 = env;
                NativeSupport.raw(a1, v70, 1, Integer.TYPE);
                v70[2] = Long.TYPE;
                v70[3] = Long.TYPE;
                v85 = MethodType.methodType();
                v86 = new Object[3];
                v86[0] = v328;
                v86[1] = "l";
                v86[2] = v85;
                v325 = InternalUtil.invokeMethodHandle();
                v325 = InternalUtil.spreadOf();
                v92 = NewGlobalRef(v325);
                v325 = sub_46EF4360ED20(a1, 3228, v92);
            }
            v25 = new Object[4];
            v25[0] = self.D;
            v29 = Integer.valueOf();
            v25[1] = v29;
            v35 = Long.valueOf();
            v25[2] = v35;
            v36 = Long.valueOf();
            v25[3] = v36;
            v40 = InternalUtil.invokeSpread();
            if ((v40 instanceof mB) == 0) {
                // goto LABEL_321;
            }
            v329 = 0;
            return;
            v45 = arg1.toString();
            v46 = arg1.toString();
            v324 = 2;
            if ((arg1.toString()) == 0) {
                // goto LABEL_320;
            }
            v46[0] = /*value unresolved*/ null;
            if (0x8B90701201F566D4 == 0) {
                // goto LABEL_320;
            }
            0x8B90701201F566D4[0] = /*value unresolved*/ null;
            if (v329 == 0) {
                // goto LABEL_320;
            }
            v329[0] = /*value unresolved*/ null;
            if (v40 != 0) {
                v40.c(v329);
                if (arg1 == 0) {
                    // goto LABEL_181;
                }
                v322 = arg1.toString();
                if (NativeSupport.hasException()) {
                    // goto LABEL_256;
                }
                if (((int)(NativeSupport.raw(3230, v333))) != 0) {
                } else {
                    __rdtsc();
                    v96 = NativeSupport.newString(&37);
                    if (String.class == 0) {
                        // goto LABEL_256;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_256;
                    }
                    v333 = v96.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_256;
                    }
                    v98 = NewGlobalRef(v333);
                    v53 = sub_46EF4360ED20(a1, 3230, v98);
                }
                if (((int)(NativeSupport.raw(3231, v332))) != 0) {
                } else {
                    v100 = NativeSupport.newString(0);
                    if (String.class == 0) {
                        // goto LABEL_256;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_256;
                    }
                    v332 = v100.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_256;
                    }
                    v102 = NewGlobalRef(v332);
                    v99 = sub_46EF4360ED20(a1, 3231, v102);
                }
                if (String.class == 0) {
                    // goto LABEL_248;
                }
                if (self.replace == 0) {
                    // goto LABEL_248;
                }
                if (v322 == 0) {
                    // goto LABEL_181;
                }
                v322 = v322.replace(v53, v99);
                if (NativeSupport.hasException()) {
                    // goto LABEL_256;
                }
                if (self.trim == 0) {
                    // goto LABEL_248;
                }
                if (v322 != 0) {
                    v322 = v322.trim();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_256;
                    }
                    v108 = env;
                    if (Float.parseFloat == 0) {
                        // goto LABEL_253;
                    }
                    v322 = float(a1, Float.class, Float.parseFloat, v322);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_256;
                    }
                    if (Float.class == 0) {
                        v181 = NativeSupport.exceptionOccurred();
                        v183 = env;
                        if ((NativeSupport.raw(a1, v181, NumberFormatException.class)) == 0) {
                            v226 = v181 instanceof NumberFormatException;
                            // goto LABEL_251;
                        }
                        // label LABEL_188:
                        if (((int)(NativeSupport.raw(3283, v325))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_256;
                            }
                            if (lookup == 0) {
                                // goto LABEL_256;
                            }
                            v186 = Object.lookup();
                            // goto LABEL_256;
                            v188 = env;
                            if (Class.class == 0) {
                                // goto LABEL_227;
                            }
                            v189 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v188 = env;
                            // label LABEL_227:
                            v227 = NativeSupport.raw(a1);
                            // goto LABEL_257;
                            NativeSupport.raw(a1, v189, 2, v192);
                            if (methodType == 0) {
                                // goto LABEL_256;
                            }
                            v195 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_256;
                            }
                            // goto LABEL_256;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_256;
                            }
                            v197 = env;
                            if (self.findStatic == 0) {
                                v227 = NativeSupport.raw(a1);
                                // goto LABEL_257;
                            }
                            v320 = NativeSupport.raw(a1, aBxes);
                            v328 = v186.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_256;
                            }
                            if (NumberFormatException.class == 0) {
                                v228 = NativeSupport.exceptionOccurred();
                                Throw(v228);
                                return;
                            }
                            v204 = env;
                            if (Class.class == 0) {
                                // goto LABEL_220;
                            }
                            v205 = NativeSupport.raw(a1, 3, Class.class, 0, v320, v195);
                            v204 = env;
                            if (Object.class == 0) {
                                // goto LABEL_220;
                            }
                            NativeSupport.raw(a1, v205, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_216;
                            }
                            v210 = env;
                            if (Long.TYPE == 0) {
                                v223 = NativeSupport.raw(a1);
                                // goto LABEL_231;
                            }
                            v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v205[1] = v212;
                            v205[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_216;
                            }
                            v215 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_216;
                            }
                            v204 = env;
                            if (Object.class == 0) {
                                // label LABEL_220:
                                v223 = NativeSupport.raw(a1);
                                // goto LABEL_231;
                            }
                            v217 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
                            v217[0] = v186;
                            v217[1] = "E";
                            v217[2] = v215;
                            // label LABEL_216:
                            v223 = NativeSupport.exceptionOccurred();
                            // label LABEL_231:
                            if ((v223 instanceof NumberFormatException) == 0) {
                                Throw(v223);
                                return;
                            }
                            // label LABEL_260:
                            if (((int)(NativeSupport.raw(3285, v325))) == 0) {
                                v253 = Object.lookup();
                                return;
                                v255 = new Class[3];
                                v255[0] = MethodHandles.Lookup.class;
                                v255[1] = String.class;
                                v255[2] = MethodType.class;
                                v261 = MethodType.methodType();
                                v329 = v253.findStatic();
                                v268 = new Class[5];
                                v268[0] = Object.class;
                                v268[1] = Integer.TYPE;
                                v268[2] = Long.TYPE;
                                v268[3] = Long.TYPE;
                                v268[4] = Long.TYPE;
                                v283 = MethodType.methodType();
                                v285 = new Object[3];
                                v285[0] = v253;
                                v285[1] = "l";
                                v285[2] = v283;
                                v325 = InternalUtil.invokeMethodHandle();
                                v325 = InternalUtil.spreadOf();
                                v291 = NewGlobalRef(v325);
                                v325 = sub_46EF4360ED20(a1, 3285, v291);
                            }
                            v293 = new Object[5];
                            v293[0] = self.D;
                            v297 = Integer.valueOf();
                            v293[1] = v297;
                            v302 = Long.valueOf();
                            v293[2] = v302;
                            v304 = Long.valueOf();
                            v293[3] = v304;
                            v305 = Long.valueOf();
                            v293[4] = v305;
                            InternalUtil.invokeSpread();
                            v313 = Long.valueOf(y5.a ^ 0x5F6ED70C54D3);
        // [invalid target] y5.a ^ 0x5F6ED70C54D3[0] = /*value unresolved*/ null;
                            self.y(y5.a ^ 0x5F6ED70C54D3);
                            return;
                            // goto LABEL_320;
                            return;
                            v231 = NewGlobalRef(v325);
                            v325 = sub_46EF4360ED20(a1, 3283, v231);
                        }
                        v108 = env;
                        v233 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v233[0] = self;
                        v239 = Long.valueOf();
                        v233[1] = v239;
                        v240 = Long.valueOf();
                        v233[2] = v240;
                        v244 = InternalUtil.invokeSpread();
                        if (v244 != 0) {
                            Throw();
                        } else {
                            v248 = env;
                            if (NullPointerException.class == 0) {
                                v227 = NativeSupport.raw(a1);
                                // label LABEL_257:
                                v246 = env;
                                if ((NativeSupport.raw(a1, v227, NumberFormatException.class)) != 0) {
                                    // goto LABEL_259;
                                }
                                // goto LABEL_324;
                                // label LABEL_323:
                                NativeSupport.raw(a1);
                                // goto LABEL_324;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // label LABEL_256:
                        v227 = NativeSupport.exceptionOccurred();
                        // goto LABEL_257;
                        // goto LABEL_248;
                        // label LABEL_253:
                        v179 = NativeSupport.raw(a1);
                        // goto LABEL_249;
                        // label LABEL_225:
                        NativeSupport.raw(a1);
                        // goto LABEL_324;
                    }
                    if (Float.class == 0) {
                        // goto LABEL_185;
                    }
                    v113 = env;
                    if (Float.isFinite == 0) {
                        // goto LABEL_180;
                    }
                    v322 = NativeSupport.raw(a1, Float.class, Float.isFinite, v244);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_185;
                    }
                    if (((int)v322) == 0) {
                        // goto LABEL_260;
                    }
                    if (mB.class == 0) {
                        // goto LABEL_185;
                    }
                    if (self.k == 0) {
                        // goto LABEL_185;
                    }
                    if (v40 == 0) {
                        // goto LABEL_183;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_185;
                    }
                    if (Math.class == 0) {
                        // goto LABEL_185;
                    }
                    if (Math.class == 0) {
                        // goto LABEL_185;
                    }
                    v113 = env;
                    if (Math.clamp == 0) {
                        // label LABEL_180:
                        v176 = NativeSupport.raw(a1);
                        // goto LABEL_186;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_185;
                    }
                    v118 = v323 * v323;
                    v323 = v118 / 100.0;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_185;
                    }
                    v323 = (double)((int)(NativeSupport.raw(a1)));
                    if (((int)(NativeSupport.raw(3279, v325))) != 0) {
                        // label LABEL_160:
                        v113 = env;
                        v159 = NativeSupport.raw(a1, 4, Object.class, 0);
                        v159[0] = v40.k();
                        if (Double.class == 0) {
                            // goto LABEL_185;
                        }
                        if (Double.class == 0) {
                            // goto LABEL_185;
                        }
                        if (Double.valueOf == 0) {
                            // goto LABEL_185;
                        }
                        v163 = Double.valueOf();
                        v159[1] = v163;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_185;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_185;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_185;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_185;
                        }
                        v169 = Long.valueOf();
                        v159[2] = v169;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_185;
                        }
                        v170 = Long.valueOf();
                        v159[3] = v170;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_185;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_185;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_185;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_185;
                        }
                        v174 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_185;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_185;
                        }
                        if (mB.class == 0) {
                            // goto LABEL_185;
                        }
                        if (self.s == 0) {
                            // goto LABEL_185;
                        }
                        if (v40 != 0) {
                            v40.s(v174);
                            // goto LABEL_260;
                            // goto LABEL_185;
                        }
                        // label LABEL_183:
                        v140 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_185;
                        // goto LABEL_219;
                        // goto LABEL_180;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_185;
                    }
                    if (lookup == 0) {
                        // goto LABEL_185;
                    }
                    v120 = Object.lookup();
                    // goto LABEL_185;
                    v113 = env;
                    if (Class.class == 0) {
                        // goto LABEL_180;
                    }
                    v122 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v113 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
                    v113 = env;
                    if (String.class == 0) {
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, v122, 1, String.class);
                    v113 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, v122, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_185;
                    }
                    v128 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_185;
                    }
                    // goto LABEL_185;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_185;
                    }
                    v130 = env;
                    if (self.findStatic == 0) {
                        v176 = NativeSupport.raw(a1);
                        // label LABEL_186:
                        v183 = env;
                        if ((NativeSupport.raw(a1, v176, NumberFormatException.class)) == 0) {
                            if ((v176 instanceof NumberFormatException) != 0) {
                                // label LABEL_259:
                                // goto LABEL_260;
                            }
                            // label LABEL_324:
                            Throw(v176);
                            return;
                        }
                        // goto LABEL_188;
                        // goto LABEL_225;
                    }
                    v319 = NativeSupport.raw(a1, aBxes);
                    v328 = v120.findStatic();
                    // goto LABEL_185;
                    v113 = env;
                    if (Class.class == 0) {
                        // goto LABEL_180;
                    }
                    v135 = NativeSupport.raw(a1, 4, Class.class, 0, v319, v128);
                    v113 = env;
                    if (Object.class == 0) {
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, v135, 0, Object.class);
                    v140 = env;
                    if (Double.TYPE == 0) {
                        // goto LABEL_219;
                    }
                    v141 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                    v135[1] = v141;
                    v140 = env;
                    v146 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v135[2] = v146;
                    v135[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_185;
                    }
                    v149 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_185;
                    }
                    v113 = env;
                    if (Object.class == 0) {
                        // goto LABEL_180;
                    }
                    v151 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
                    v151[0] = v120;
                    v151[1] = "l";
                    v151[2] = v149;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_185;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_185;
                    }
                    v325 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_185;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_185;
                    }
                    v325 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_185;
                    }
                    v157 = NewGlobalRef(v325);
                    v325 = sub_46EF4360ED20(a1, 3279, v157);
                    // goto LABEL_160;
                    // label LABEL_219:
                    v176 = NativeSupport.raw(a1);
                    // goto LABEL_186;
                    // label LABEL_185:
                    v176 = NativeSupport.exceptionOccurred();
                    // goto LABEL_186;
                } else {
                    // label LABEL_181:
                    v178 = env;
                    if (NullPointerException.class == 0) {
                        v179 = NativeSupport.raw(a1);
                        // label LABEL_249:
                        v246 = env;
                        if (NumberFormatException.class == 0) {
                            // goto LABEL_323;
                        }
                        v226 = NativeSupport.raw(a1, v179, NumberFormatException.class);
                        // label LABEL_251:
                        if (v226 != 0) {
                            // goto LABEL_260;
                        }
                        // goto LABEL_324;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_248:
                v179 = NativeSupport.exceptionOccurred();
                // goto LABEL_249;
            }
            // label LABEL_320:
            // label LABEL_321:
        }
    }

    // native EA: 0x46ef42d8fae0  ((I)V)
    // lift confidence: low
    public void D(int arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v32;
            long v37;
            long v38;
            long v39;
            long v45;
            long v46;
            long v50;
            long v54;
            long v56;
            long v59;
            long v65;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v92;
            long v105;
            long v107;
            long v114;
            long v122;
            long v135;
            long v137;
            long v143;
            long v145;
            long v149;
            long v154;
            long v155;
            long v164;
            long v165;
            long v166;
            long v168;
            long v170;
            long v175;
            long v176;
            long v180;
            long v183;
            long v187;
            long v193;
            long v194;
            long v198;
            long v200;
            long v202;
            long v209;
            long v214;
            long v223;
            long v225;
            long v231;
            long v235;
            long v241;
            long v243;
            long v248;
            long v253;
            long v257;
            long v259;
            long v264;
            long v267;
            long v270;
            long v275;
            long v283;
            long v284;
            long v289;
            long v298;
            long v299;
            long v305;
            long v308;
            long v310;
            long v313;
            long v314;
            long v320;
            long v321;
            long v325;
            byte v326;
            long v328;
            long v329;
            long v334;
            long v341;
            long v343;
            long v349;
            long v350;
            long v355;
            long v357;
            long v360;
            long v362;
            long v368;
            long v371;
            long v376;
            long v377;
            long v381;
            long v383;
            long v385;
            long v392;
            long v397;
            long v406;
            long v408;
            long v414;
            long v417;
            long v420;
            long v428;
            long v434;
            long v435;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;

        v10 = y5.a ^ 0x3E6A06486278;
        if (((int)(NativeSupport.raw(3234, v434))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v65 = MethodType.methodType();
            v439 = v54.findStatic();
            return;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "E";
            v79[2] = v77;
            v434 = InternalUtil.invokeMethodHandle();
            v434 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v434);
            v434 = sub_46EF4360ED20(a1, 3234, v85);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        return;
        v437 = 1;
        v28 = Integer.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_171;
        }
        arg0[0] = /*value unresolved*/ null;
        v32 = Long.valueOf(y5.a ^ 0x14CBC76B4751);
        // [invalid target] y5.a ^ 0x14CBC76B4751[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_171;
        }
        v439 = self.m(y5.a ^ 0x14CBC76B4751);
        if (v22 == 0) {
            if (((int)v439) != 0) {
                // goto LABEL_85;
            }
            // goto LABEL_191;
        }
        if (((int)v439) < 0) {
            return;
        }
        if (self == 0) {
            v164 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
        }
        if (y5.class == 0) {
            // goto LABEL_176;
        }
        if (self.t == 0) {
            // goto LABEL_176;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (((int)(NativeSupport.raw(3237, v434))) != 0) {
            // goto LABEL_37;
        }
        if (Object.class == 0) {
            // goto LABEL_176;
        }
        if (lookup == 0) {
            // goto LABEL_176;
        }
        v438 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (CallSite.class == 0) {
            // goto LABEL_176;
        }
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_271;
        }
        v235 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_271;
        }
        NativeSupport.raw(a1, v235, 0, MethodHandles.Lookup.class);
        v37 = env;
        if (String.class == 0) {
            // goto LABEL_271;
        }
        NativeSupport.raw(a1, v235, 1, String.class);
        v37 = env;
        if (MethodType.class == 0) {
            // goto LABEL_271;
        }
        NativeSupport.raw(a1, v235, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_176;
        }
        v241 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (y5.class == 0) {
            // goto LABEL_176;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_176;
        }
        v243 = env;
        if (self.findStatic == 0) {
            v165 = NativeSupport.raw(a1);
            // label LABEL_177:
            v168 = env;
            if ((NativeSupport.raw(a1, v165, NumberFormatException.class)) != 0) {
                if (((int)(NativeSupport.raw(3238, v434))) == 0) {
                    v200 = Object.lookup();
                    return;
                    v202 = new Class[3];
                    v202[0] = MethodHandles.Lookup.class;
                    v202[1] = String.class;
                    v202[2] = MethodType.class;
                    v209 = MethodType.methodType();
                    return;
                    v200.findStatic();
                    return;
                    v214 = new Class[3];
                    v214[0] = Object.class;
                    v214[1] = Long.TYPE;
                    v214[2] = Long.TYPE;
                    v223 = MethodType.methodType();
                    v225 = new Object[3];
                    v225[0] = v200;
                    v225[1] = "E";
                    v225[2] = v223;
                    v434 = InternalUtil.invokeMethodHandle();
                    v434 = InternalUtil.spreadOf();
                    v231 = NewGlobalRef(v434);
                    v434 = sub_46EF4360ED20(a1, 3238, v231);
                }
                v170 = new Object[3];
                v170[0] = v165;
                v175 = Long.valueOf();
                v170[1] = v175;
                v176 = Long.valueOf();
                v170[2] = v176;
                v180 = InternalUtil.invokeSpread();
                // label LABEL_189:
                if (v180 != 0) {
                    Throw();
                    return;
                }
                // label LABEL_173:
                return;
            }
            // goto LABEL_380;
            // goto LABEL_379;
        }
        NativeSupport.raw(a1, aBxes);
        v441 = v438.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (Boolean.class == 0) {
            // goto LABEL_176;
        }
        v164 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_270:
            v165 = NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        v442 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_271;
        }
        v248 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_271;
        }
        NativeSupport.raw(a1, v248, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_176:
            v165 = NativeSupport.exceptionOccurred();
            // goto LABEL_177;
        }
        v164 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_270;
        }
        v253 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v248[1] = v253;
        v248[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_176;
        }
        v257 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_271;
        }
        v259 = NativeSupport.raw(a1, 3, Object.class, 0, v248, v241);
        v259[0] = v438;
        v259[1] = "l";
        v259[2] = v257;
        if (InternalUtil.class == 0) {
            // goto LABEL_176;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_176;
        }
        v434 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_176;
        }
        v434 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        v264 = NewGlobalRef(v434);
        v434 = sub_46EF4360ED20(a1, 3237, v264);
        // label LABEL_37:
        v37 = env;
        if (Object.class == 0) {
            // label LABEL_271:
            v165 = NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        v38 = NativeSupport.raw(a1, 3, Object.class, 0);
        v39 = env;
        NativeSupport.raw(a1, v38, 0, v180);
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_176;
        }
        v45 = Long.valueOf();
        v38[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        v46 = Long.valueOf();
        v38[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_176;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_176;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_176;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (Boolean.class == 0) {
            // goto LABEL_176;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_176;
        }
        v435 = (int)(v50.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (((int)v435) != 0) {
            // goto LABEL_52;
            v308 = env;
            if (NullPointerException.class == 0) {
                v166 = NativeSupport.raw(a1);
                v310 = env;
                if ((NativeSupport.raw(a1, v166, NumberFormatException.class)) == 0) {
                    if ((v166 instanceof NumberFormatException) != 0) {
                        // label LABEL_367:
                        // label LABEL_368:
                        if (((int)(NativeSupport.raw(3241, v434))) == 0) {
                            v383 = Object.lookup();
                            return;
                            v385 = new Class[3];
                            v385[0] = MethodHandles.Lookup.class;
                            v385[1] = String.class;
                            v385[2] = MethodType.class;
                            v392 = MethodType.methodType();
                            return;
                            v383.findStatic();
                            return;
                            v397 = new Class[3];
                            v397[0] = Object.class;
                            v397[1] = Long.TYPE;
                            v397[2] = Long.TYPE;
                            v406 = MethodType.methodType();
                            v408 = new Object[3];
                            v408[0] = v383;
                            v408[1] = "E";
                            v408[2] = v406;
                            v434 = InternalUtil.invokeMethodHandle();
                            v434 = InternalUtil.spreadOf();
                            v414 = NewGlobalRef(v434);
                            v434 = sub_46EF4360ED20(a1, 3241, v414);
                        }
                        v371 = new Object[3];
                        v371[0] = v166;
                        v376 = Long.valueOf();
                        v371[1] = v376;
                        v377 = Long.valueOf();
                        v371[2] = v377;
                        v381 = InternalUtil.invokeSpread();
                        // goto LABEL_189;
                    }
                    // label LABEL_380:
                    Throw(v166);
                    return;
                }
                // label LABEL_310:
                if (((int)(NativeSupport.raw(3240, v434))) != 0) {
                    // goto LABEL_311;
                }
                if (Object.class == 0) {
                    // goto LABEL_328;
                }
                if (lookup == 0) {
                    // goto LABEL_328;
                }
                v328 = Object.lookup();
                // goto LABEL_328;
                v313 = env;
                if (Class.class == 0) {
                    // goto LABEL_363;
                }
                v334 = NativeSupport.raw(a1, 3, Class.class, 0);
                v313 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v334, 0, MethodHandles.Lookup.class);
                v313 = env;
                if (String.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v334, 1, String.class);
                v313 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v334, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_328;
                }
                v341 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                // goto LABEL_328;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_328;
                }
                v343 = env;
                if (self.findStatic == 0) {
                    v329 = NativeSupport.raw(a1);
                    // goto LABEL_364;
                }
                v428 = NativeSupport.raw(a1, aBxes);
                v328.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                v349 = env;
                v350 = NativeSupport.raw(a1, 3, Class.class, 0, v428, v341, MethodHandles.Lookup.class, v434);
                v349 = env;
                NativeSupport.raw(a1, v350, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_362;
                }
                v355 = env;
                if (Long.TYPE == 0) {
                    v368 = NativeSupport.raw(a1);
                    // goto LABEL_418;
                }
                v357 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v350[1] = v357;
                v350[2] = Long.TYPE;
                // label LABEL_362:
                // label LABEL_418:
                if ((v368 instanceof NumberFormatException) == 0) {
                    Throw(v368);
                    return;
                }
                // goto LABEL_368;
                v349 = env;
                v362 = NativeSupport.raw(a1, 3, Object.class, 0, v350);
                v362[0] = v328;
                v362[1] = "E";
                v362[2] = v360;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v420 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 3240, v420);
                // label LABEL_311:
                v313 = env;
                v314 = NativeSupport.raw(a1, 3, Object.class, 0);
                v314[0] = v368;
                if (Long.class == 0) {
                    // goto LABEL_328;
                }
                if (Long.class == 0) {
                    // goto LABEL_328;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_328;
                }
                v320 = Long.valueOf();
                v314[1] = v320;
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                v321 = Long.valueOf();
                v314[2] = v321;
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_328;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_328;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_328;
                }
                v325 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                if (v325 != 0) {
                    Throw();
                    // label LABEL_328:
                    v329 = NativeSupport.exceptionOccurred();
                    // goto LABEL_364;
                }
                v417 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_328;
                v329 = NativeSupport.raw(a1);
                // label LABEL_364:
                v168 = env;
                v326 = NativeSupport.raw(a1, v329, NumberFormatException.class);
                // label LABEL_366:
                if (v326 != 0) {
                    // goto LABEL_367;
                }
                // goto LABEL_380;
                // label LABEL_379:
                NativeSupport.raw(a1);
                // goto LABEL_380;
                // label LABEL_363:
                v329 = NativeSupport.raw(a1);
                // goto LABEL_364;
                // goto LABEL_362;
                v368 = NativeSupport.raw(a1);
                // goto LABEL_418;
                v166 = NativeSupport.exceptionOccurred();
                // label LABEL_334:
                // goto LABEL_380;
                // label LABEL_333:
                NativeSupport.raw(a1);
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_52:
            v435 = v325.o;
            if (((int)v435) == arg0) {
                return;
            }
            // goto LABEL_191;
            v166 = NativeSupport.exceptionOccurred();
            v310 = env;
            if ((NativeSupport.raw(a1, v166, NumberFormatException.class)) == 0) {
                v326 = v166 instanceof NumberFormatException;
                // goto LABEL_366;
            }
            // goto LABEL_310;
            // goto LABEL_333;
        }
        // label LABEL_191:
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(3242, v434))) == 0) {
            v439 = Object.lookup();
            return;
            v267 = new Class[3];
            v270 = env;
            NativeSupport.raw(a1, v267, 0, MethodHandles.Lookup.class);
            v267[1] = String.class;
            v267[2] = MethodType.class;
            v275 = MethodType.methodType();
            v440 = v439.findStatic();
            v283 = new Class[4];
            v284 = env;
            NativeSupport.raw(a1, v283, 0, Object.class);
            v289 = env;
            NativeSupport.raw(a1, v283, 1, Integer.TYPE);
            v283[2] = Long.TYPE;
            v283[3] = Long.TYPE;
            v298 = MethodType.methodType();
            v299 = new Object[3];
            v299[0] = v439;
            v299[1] = "l";
            v299[2] = v298;
            v434 = InternalUtil.invokeMethodHandle();
            v434 = InternalUtil.spreadOf();
            v305 = NewGlobalRef(v434);
            v434 = sub_46EF4360ED20(a1, 3242, v305);
        }
        v183 = new Object[4];
        v183[0] = self.D;
        v187 = Integer.valueOf();
        v183[1] = v187;
        v193 = Long.valueOf();
        v183[2] = v193;
        v194 = Long.valueOf();
        v183[3] = v194;
        v198 = InternalUtil.invokeSpread();
        // label LABEL_85:
        if ((v198 instanceof mB) == 0) {
            // label LABEL_172:
            // goto LABEL_173;
        }
        return;
        v92 = Long.valueOf(y5.a ^ 0x25A590155B37);
        // [invalid target] y5.a ^ 0x25A590155B37[0] = /*value unresolved*/ null;
        if (v198 == 0) {
            // goto LABEL_171;
        }
        v198[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_171;
        }
        self.I(v198);
        if (self == 0) {
        }
        if (self.X == 0) {
            // goto LABEL_171;
        }
        self.X.r();
        if (self == 0) {
        }
        self.o = (int)arg0;
        if (self == 0) {
        }
        if (v198 == 0) {
            // goto LABEL_171;
        }
        if (self.X == 0) {
            // label LABEL_171:
            // goto LABEL_172;
        }
        self.X.t(v198.k());
        if (((int)(NativeSupport.raw(3243, v434))) == 0) {
            v105 = Object.lookup();
            return;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v114 = MethodType.methodType();
            return;
            v105.findStatic();
            v122 = new Class[4];
            v122[0] = Object.class;
            v122[1] = Boolean.TYPE;
            v122[2] = Long.TYPE;
            v122[3] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v105;
            v137[1] = "l";
            v137[2] = v135;
            v434 = InternalUtil.invokeMethodHandle();
            v434 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v434);
            v434 = sub_46EF4360ED20(a1, 3243, v143);
        }
        v145 = new Object[4];
        v145[0] = self.t;
        v149 = Boolean.valueOf();
        v145[1] = v149;
        v154 = Long.valueOf();
        v145[2] = v154;
        v155 = Long.valueOf();
        v145[3] = v155;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42d94d80  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void z(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v33;
            long v37;
            long v41;
            long v45;
            int v47;
            long v58;
            long v60;
            long v63;
            long v68;
            long v77;
            long v80;
            long v92;
            long v94;
            long v100;
            long v102;
            long v104;
            long v110;
            long v119;
            long v127;
            long v129;
            long v133;
            long v141;

        if (arg0 == 0) {
            // goto LABEL_56;
        }
        if (arg0.length <= 0) {
            // goto LABEL_56;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_56:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_58:
            return;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(3244, v141))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v68 = MethodType.methodType();
            v58.findStatic();
            v77 = new Class[4];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, Object.class);
            v77[1] = Boolean.TYPE;
            v77[2] = Long.TYPE;
            v77[3] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v58;
            v94[1] = "l";
            v94[2] = v92;
            v141 = InternalUtil.invokeMethodHandle();
            v141 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(a1, 3244, v100);
        }
        v18 = new Object[4];
        v18[0] = self.t;
        v22 = Boolean.valueOf();
        v18[1] = v22;
        v27 = Long.valueOf();
        v18[2] = v27;
        v28 = Long.valueOf();
        v18[3] = v28;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(3245, v141))) == 0) {
            v102 = Object.lookup();
            return;
            v104 = new Class[3];
            v104[0] = MethodHandles.Lookup.class;
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v110 = MethodType.methodType();
            return;
            v102.findStatic();
            v119 = new Class[2];
            v119[0] = Integer.TYPE;
            v119[1] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v102;
            v129[1] = "l";
            v129[2] = v127;
            v141 = InternalUtil.invokeMethodHandle();
            v141 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(a1, 3245, v133);
        }
        v33 = new Object[2];
        v37 = Integer.valueOf();
        v33[0] = v37;
        v41 = Long.valueOf();
        v33[1] = v41;
        v45 = InternalUtil.invokeSpread();
        v47 = v45.intValue();
        self.o = v47;
        if (self.X != 0) {
            self.X.r();
            return;
        }
        // goto LABEL_58;
    }

    // native EA: 0x46ef42d965e0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void v(Object[] arg0) {
        return;
    }

    // native EA: 0x46ef42d965f0  ((JLa/od;)V)
    // lift confidence: low
    private void e(long arg0, od arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            int v32;
            long v36;
            long v41;
            long v43;
            long v46;
            long v47;
            long v53;
            long v54;
            long v58;
            long v76;
            long v82;
            long v90;
            long v105;
            long v107;
            long v113;
            long v115;
            long v119;
            long v124;
            long v126;
            long v127;
            long v135;
            long v138;
            long v140;
            long v143;
            long v149;
            long v152;
            long v158;
            long v161;
            long v163;
            long v169;
            long v171;
            long v172;
            long v173;
            long v175;
            long v178;
            long v179;
            long v185;
            long v186;
            long v190;
            byte v192;
            long v194;
            long v195;
            long v197;
            long v200;
            long v204;
            long v206;
            long v212;
            long v213;
            long v218;
            long v220;
            long v223;
            long v224;
            long v226;
            long v228;
            long v233;
            long v234;
            long v238;
            long v240;
            long v242;
            long v249;
            long v254;
            long v263;
            long v265;
            long v271;
            long v277;
            long v279;
            long v285;
            long v291;
            long v294;
            long v299;
            long v304;
            long v305;
            long v310;
            long v318;
            long v319;
            long v324;
            long v327;
            long v334;
            long v335;
            Object[] v336 = new Object[5];
            long v337;
            long v338;
            long v339;
            long v341;

        v11 = y5.a ^ arg0;
        if (((int)(NativeSupport.raw(3247, v334))) == 0) {
            v138 = Object.lookup();
            return;
            v140 = new Class[3];
            v143 = env;
            NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
            v140[1] = String.class;
            v140[2] = MethodType.class;
            v149 = MethodType.methodType();
            v339 = v138.findStatic();
            return;
            v152 = new Class[2];
            v158 = GetStaticObjectField(Long.class);
            v152[0] = v158;
            v152[1] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v138;
            v163[1] = "E";
            v163[2] = v161;
            v334 = InternalUtil.invokeMethodHandle();
            v334 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(a1, 3247, v169);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 != 0) {
            // goto LABEL_17;
            v171 = env;
            if (NullPointerException.class == 0) {
                v172 = NativeSupport.raw(a1);
                // label LABEL_167:
                v175 = env;
                if (NumberFormatException.class != 0) {
                    if ((NativeSupport.raw(a1, v172, NumberFormatException.class)) == 0) {
                        v192 = v172 instanceof NumberFormatException;
                        // label LABEL_216:
                        if (v192 != 0) {
                            // goto LABEL_218;
                        }
                        // label LABEL_259:
                        Throw(v172);
                        return;
                    }
                    if (((int)(NativeSupport.raw(3248, v334))) != 0) {
                        // label LABEL_170:
                        v178 = env;
                        v179 = NativeSupport.raw(a1, 3, Object.class, 0, v13);
                        v179[0] = v172;
                        v185 = Long.valueOf();
                        v179[1] = v185;
                        v186 = Long.valueOf();
                        v179[2] = v186;
                        v190 = InternalUtil.invokeSpread();
                        if (v190 != 0) {
                            Throw();
                        } else {
                            v277 = env;
                            if (NullPointerException.class == 0) {
                                v195 = NativeSupport.raw(a1);
                                // goto LABEL_214;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_192;
                        // goto LABEL_213;
                    }
                    // label LABEL_192:
                    v195 = NativeSupport.exceptionOccurred();
                    // label LABEL_214:
                    v226 = env;
                    if (NumberFormatException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_259;
                    }
                    v192 = NativeSupport.raw(a1, v195, NumberFormatException.class);
                    // goto LABEL_216;
                    v178 = env;
                    if (Class.class == 0) {
                        // goto LABEL_213;
                    }
                    v197 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v178 = env;
                    // label LABEL_213:
                    v195 = NativeSupport.raw(a1);
                    // goto LABEL_214;
                    NativeSupport.raw(a1, v197, 2, v200);
                    if (methodType == 0) {
                        // goto LABEL_192;
                    }
                    v204 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_192;
                    }
                    // goto LABEL_192;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_192;
                    }
                    v206 = env;
                    if (self.findStatic == 0) {
                        v195 = NativeSupport.raw(a1);
                        // goto LABEL_214;
                    }
                    v327 = NativeSupport.raw(a1, aBxes);
                    v194.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_192;
                    }
                    v212 = env;
                    v213 = NativeSupport.raw(a1, 3, Class.class, 0, v327, v204, MethodHandles.Lookup.class, v334);
                    v212 = env;
                    NativeSupport.raw(a1, v213, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_212;
                    }
                    v218 = env;
                    if (Long.TYPE == 0) {
                        v224 = NativeSupport.raw(a1);
                        // goto LABEL_279;
                    }
                    v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v213[1] = v220;
                    v213[2] = Long.TYPE;
                    // label LABEL_212:
                    // label LABEL_279:
                    if ((v224 instanceof NumberFormatException) == 0) {
                        Throw(v224);
                        return;
                    }
                    // label LABEL_218:
                    if (((int)(NativeSupport.raw(3251, v334))) == 0) {
                        v240 = Object.lookup();
                        return;
                        v242 = new Class[3];
                        v242[0] = MethodHandles.Lookup.class;
                        v242[1] = String.class;
                        v242[2] = MethodType.class;
                        v249 = MethodType.methodType();
                        return;
                        v240.findStatic();
                        return;
                        v254 = new Class[3];
                        v254[0] = Object.class;
                        v254[1] = Long.TYPE;
                        v254[2] = Long.TYPE;
                        v263 = MethodType.methodType();
                        v265 = new Object[3];
                        v265[0] = v240;
                        v265[1] = "E";
                        v265[2] = v263;
                        v334 = InternalUtil.invokeMethodHandle();
                        v334 = InternalUtil.spreadOf();
                        v271 = NewGlobalRef(v334);
                        v334 = sub_46EF4360ED20(a1, 3251, v271);
                    }
                    v228 = new Object[3];
                    v228[0] = v224;
                    v233 = Long.valueOf();
                    v228[1] = v233;
                    v234 = Long.valueOf();
                    v228[2] = v234;
                    v238 = InternalUtil.invokeSpread();
                    if (v238 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_262:
                    return;
                    return;
                    v212 = env;
                    v279 = NativeSupport.raw(a1, 3, Object.class, 0, v213);
                    v279[0] = v194;
                    v279[1] = "E";
                    v279[2] = v223;
                    v334 = InternalUtil.invokeMethodHandle();
                    v334 = InternalUtil.spreadOf();
                    v285 = NewGlobalRef(v334);
                    v334 = sub_46EF4360ED20(a1, 3248, v285);
                    // goto LABEL_170;
                    // goto LABEL_212;
                    v224 = NativeSupport.raw(a1);
                    // goto LABEL_279;
                    v173 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_17:
            v335 = v238.o;
            if (((int)v335) == 0) {
                return;
            }
            // goto LABEL_22;
            v172 = NativeSupport.exceptionOccurred();
            // goto LABEL_167;
        }
        // label LABEL_22:
        v32 = new Object[(int)2];
        // goto LABEL_260;
        v32[0] = /*value unresolved*/ null;
        v36 = Long.valueOf(self.o);
        self.o[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_260;
        }
        v335 = self.m(self.o);
        if (((int)v335) >= 0) {
            v41 = env;
            v335 = NativeSupport.raw(a1, self);
            if (((int)(NativeSupport.raw(3253, v334))) == 0) {
                v338 = Object.lookup();
                v291 = new Class[3];
                v294 = env;
                NativeSupport.raw(a1, v291, 0, MethodHandles.Lookup.class);
                v291[1] = String.class;
                v291[2] = MethodType.class;
                v299 = MethodType.methodType();
                v341 = v338.findStatic();
                v304 = new Class[4];
                v305 = env;
                NativeSupport.raw(a1, v304, 0, Object.class);
                v310 = env;
                NativeSupport.raw(a1, v304, 1, Integer.TYPE);
                v304[2] = Long.TYPE;
                v304[3] = Long.TYPE;
                v318 = MethodType.methodType();
                v319 = new Object[3];
                v319[0] = v338;
                v319[1] = "l";
                v319[2] = v318;
                v334 = InternalUtil.invokeMethodHandle();
                v334 = InternalUtil.spreadOf();
                v324 = NewGlobalRef(v334);
                v334 = sub_46EF4360ED20(a1, 3253, v324);
            }
            v43 = new Object[4];
            v43[0] = v335;
            v46 = Integer.valueOf();
            v47 = env;
            NativeSupport.raw(a1, v43, 1, v46);
            v53 = Long.valueOf();
            v43[2] = v53;
            v54 = Long.valueOf();
            v43[3] = v54;
            v58 = InternalUtil.invokeSpread();
            if ((v58 instanceof mB) == 0) {
                // label LABEL_261:
                // goto LABEL_262;
            }
            if (v58 != 0) {
                v58.s(arg1);
                memset(stack, 0, 24);
                return;
                v337 = 2;
                if (v11 != 0) {
                    v11[0] = /*value unresolved*/ null;
                    if (0xD55551252A5B3811 != 0) {
                        *((&0xD55551252A5B3811) + 1)[0] = /*value unresolved*/ null;
                        arg1[0] = /*value unresolved*/ null;
                        if (v58 != 0) {
                            v58.c(arg1);
                            if (self == 0) {
                            }
                            if (((int)(NativeSupport.raw(3255, v334))) == 0) {
                                v339 = Object.lookup();
                                return;
                                v76 = new Class[3];
                                v76[0] = MethodHandles.Lookup.class;
                                v76[1] = String.class;
                                v76[2] = MethodType.class;
                                v82 = MethodType.methodType();
                                v339 = v339.findStatic();
                                v90 = new Class[5];
                                v90[0] = Object.class;
                                v90[1] = Integer.TYPE;
                                v90[2] = Long.TYPE;
                                v90[3] = Long.TYPE;
                                v90[4] = Long.TYPE;
                                v105 = MethodType.methodType();
                                v107 = new Object[3];
                                v107[0] = v339;
                                v107[1] = "l";
                                v107[2] = v105;
                                v334 = InternalUtil.invokeMethodHandle();
                                v334 = InternalUtil.spreadOf();
                                v113 = NewGlobalRef(v334);
                                v334 = sub_46EF4360ED20(a1, 3255, v113);
                            }
                            v115 = new Object[5];
                            v115[0] = self.D;
                            v119 = Integer.valueOf();
                            v115[1] = v119;
                            v124 = Long.valueOf();
                            v115[2] = v124;
                            v126 = Long.valueOf();
                            v115[3] = v126;
                            v127 = Long.valueOf();
                            v115[4] = v127;
                            InternalUtil.invokeSpread();
                            return;
                            v135 = Long.valueOf(v11 ^ 0x66381A4EF513);
        // [invalid target] v11 ^ 0x66381A4EF513[0] = /*value unresolved*/ null;
                            self.y(v11 ^ 0x66381A4EF513);
                            return;
                        }
                    }
                }
            }
            // label LABEL_260:
            // goto LABEL_261;
        }
    }

    // native EA: 0x46ef42d9a370  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void u(Object[] arg0) {
            byte v11;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            int v41;
            long v43;
            long v48;
            long v49;
            int v53;
            int v56;
            int v57;
            long v61;
            long v63;
            long v70;
            long v78;
            long v87;
            long v89;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            int v111;
            int v119;
            long v121;
            long v124;
            long v126;
            long v127;
            long v130;
            long v134;
            long v136;
            long v142;
            long v143;
            long v147;
            long v152;
            long v155;
            long v158;
            long v164;
            long v166;
            long v170;
            long v176;
            long v177;
            long v181;
            long v183;
            long v184;
            long v186;
            int v193;
            long v200;
            long v202;
            long v208;
            long v216;
            long v231;
            long v233;
            long v239;
            long v241;
            long v245;
            long v250;
            long v252;
            long v253;
            int v257;
            long v259;
            long v261;
            long v264;
            long v270;
            long v273;
            long v279;
            long v282;
            long v284;
            long v290;
            long v293;
            long v295;
            long v301;
            long v309;
            long v317;
            long v320;
            long v322;
            long v328;
            long v329;
            long v331;
            long v333;
            long v335;
            long v336;
            long v342;
            long v343;
            long v347;
            long v349;
            long v350;
            long v352;
            long v359;
            long v361;
            long v367;
            long v368;
            long v373;
            long v375;
            long v378;
            long v380;
            long v386;
            long v389;
            long v394;
            long v395;
            long v399;
            long v402;
            long v404;
            long v411;
            long v416;
            long v425;
            long v427;
            long v433;
            long v435;
            long v438;
            long v440;
            long v443;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v459;
            long v461;
            long v462;
            long v463;
            long v472;

        v453.m256i_i64[0] = arg0;
        v453.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_361;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v453.m256i_i64[0] = arg0[1];
        if (Integer.class == 0) {
            // goto LABEL_364;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_236;
        }
        if (Integer.class == 0) {
            // goto LABEL_364;
        }
        if (self.intValue == 0) {
            // goto LABEL_364;
        }
        if (v453.m256i_i64[0] == 0) {
            // goto LABEL_361;
        }
        v453.m256i_i32[0] = v453.m256i_i64[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v453.m256i_i64[0] = arg0;
        v453.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_361;
        }
        if ((v453.m256i_i32[2] >= arg0.length) || (v453.m256i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v453.m256i_i64[0] = arg0[length];
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        v18 = v453.m256i_i64[0] instanceof Long;
        if (v18 == 0) {
            // label LABEL_236:
            // goto LABEL_362;
        }
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (self.longValue == 0) {
            // goto LABEL_364;
        }
        if (v453.m256i_i64[0] == 0) {
            // goto LABEL_361;
        }
        v453.m256i_i64[0] = v453.m256i_i64[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (y5.class == 0) {
            // goto LABEL_364;
        }
        if (y5.a == 0) {
            // goto LABEL_364;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v24 = y5.a ^ v453.m256i_i64[0];
        v453.m256i_i64[0] = v24;
        if (((int)(NativeSupport.raw(3257, v451))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            if (lookup == 0) {
                // goto LABEL_364;
            }
            v259 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (Class.class == 0) {
                // goto LABEL_364;
            }
            v261 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            v264 = env;
            NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_364;
            }
            v261[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v261[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_364;
            }
            v270 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            if (self.findStatic == 0) {
                // goto LABEL_364;
            }
            v455 = v259.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (Class.class == 0) {
                // goto LABEL_364;
            }
            v273 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_364;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_364;
            }
            v279 = GetStaticObjectField(Long.class);
            v273[0] = v279;
            v273[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v282 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v284 = new Object[3];
            v284[0] = v259;
            v284[1] = "E";
            v284[2] = v282;
            if (InternalUtil.class == 0) {
                // goto LABEL_364;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_364;
            }
            v451 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_364;
            }
            v451 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v290 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 3257, v290);
        }
        if (Object.class == 0) {
            // goto LABEL_364;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_364;
        }
        v31 = Long.valueOf();
        v26[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_364;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_364;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v453.m256i_i64[0] = self;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_364;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
        }
        if (y5.class == 0) {
            // goto LABEL_364;
        }
        if (self.g == 0) {
            // goto LABEL_364;
        }
        v453.m256i_i64[0] = v453.m256i_i64[0].g;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (y5.w == 0) {
            // goto LABEL_364;
        }
        v453.m256i_i64[1] = y5.w;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v453.m256i_i32[4] = v453.m256i_i32[0];
        if (v453.m256i_i64[1] == 0) {
            // goto LABEL_361;
        }
        v41 = v453.m256i_i64[1].length;
        if ((v453.m256i_i32[4] >= v41) || (v453.m256i_i32[4] < 0)) {
            // label LABEL_3:
            // goto LABEL_362;
        }
        v453.m256i_i64[1] = v453.m256i_i64[1][0];
        v453.m256i_i64[2] = 0xD980F014C652F500;
        v453.m256i_i64[3] = v24;
        if (((int)(NativeSupport.raw(3259, v451))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            if (lookup == 0) {
                // goto LABEL_364;
            }
            v293 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (Class.class == 0) {
                // goto LABEL_364;
            }
            v295 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            v295[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_364;
            }
            v295[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v295[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_364;
            }
            v301 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            if (self.findStatic == 0) {
                // goto LABEL_364;
            }
            v293.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (Void.class == 0) {
                // goto LABEL_364;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_364;
            }
            if (Class.class == 0) {
                // goto LABEL_364;
            }
            v309 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v309[0] = Object.class;
            v309[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_364;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_364;
            }
            v317 = GetStaticObjectField(Long.class);
            v309[2] = v317;
            v309[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v320 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v322 = new Object[3];
            v322[0] = v293;
            v322[1] = "l";
            v322[2] = v320;
            if (InternalUtil.class == 0) {
                // goto LABEL_364;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_364;
            }
            v451 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_364;
            }
            v451 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v328 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 3259, v328);
        }
        if (Object.class == 0) {
            // goto LABEL_364;
        }
        v43 = new Object[4];
        v43[0] = v453.m256i_i64[0];
        v43[1] = v453.m256i_i64[1];
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_364;
        }
        v48 = Long.valueOf();
        v43[2] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v49 = Long.valueOf();
        v43[3] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_364;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_364;
        }
        InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_364;
        }
        v53 = -(v24 != 1);
        if (v24 <= 0) {
        }
        // label LABEL_54:
        // label LABEL_55:
        v459 = 0;
        v461 = 0;
        v452 = 0;
        v453.m256i_i64[0] = self;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_364;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
        }
        if (y5.class == 0) {
            // goto LABEL_364;
        }
        if (self.l == 0) {
            // goto LABEL_364;
        }
        v453.m256i_i64[0] = v453.m256i_i64[0].l;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v453.m256i_i64[1] = 0xD98466CEA4A0688B;
        v453.m256i_i64[2] = v24;
        if (((int)(NativeSupport.raw(3260, v451))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            if (lookup == 0) {
                // goto LABEL_364;
            }
            v61 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (Class.class == 0) {
                // goto LABEL_364;
            }
            v63 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            v63[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_364;
            }
            v63[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v63[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_364;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            if (self.findStatic == 0) {
                // goto LABEL_364;
            }
            v61.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (Integer.class == 0) {
                // goto LABEL_364;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_364;
            }
            if (Class.class == 0) {
                // goto LABEL_364;
            }
            v78 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v78[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_364;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_364;
            }
            v78[1] = Long.TYPE;
            v78[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v89 = new Object[3];
            v89[0] = v61;
            v89[1] = "l";
            v89[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_364;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_364;
            }
            v451 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_364;
            }
            v451 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v95 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 3260, v95);
        }
        if (Object.class == 0) {
            // goto LABEL_364;
        }
        v97 = new Object[3];
        v97[0] = v453.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_364;
        }
        v102 = Long.valueOf();
        v97[1] = v102;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v103 = Long.valueOf();
        v97[2] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_364;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_364;
        }
        v107 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (Integer.class == 0) {
            // goto LABEL_364;
        }
        if (self.intValue == 0) {
            // goto LABEL_364;
        }
        v453.m256i_i32[0] = v107.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (((int)v452) < v453.m256i_i32[0]) {
            // goto LABEL_107;
        }
        while (1) {
            v453.m256i_i64[0] = v24;
            if (v24 > 0) {
                // goto LABEL_364;
            }
            v119 = v459 + 1;
            if (v119 >= 0x100) {
        }
            // label LABEL_107:
            v462 = v119;
            v455 = v461;
            if (self == 0) {
                v121 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_319;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_298;
            }
            if (self.l == 0) {
                // goto LABEL_298;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v453.m256i_i32[0] = v455;
            v453.m256i_i64[1] = 0xD98E1803C0B134CA;
            v453.m256i_i64[2] = v24;
            if (((int)(NativeSupport.raw(3262, v451))) != 0) {
                // goto LABEL_142;
            }
            if (Object.class == 0) {
                // goto LABEL_298;
            }
            if (lookup == 0) {
                // goto LABEL_298;
            }
            v124 = Object.lookup();
            // goto LABEL_298;
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_295;
            }
            v127 = NativeSupport.raw(a1, 3, Class.class, 0);
            v126 = env;
            // label LABEL_295:
            v329 = NativeSupport.raw(a1);
            // goto LABEL_299;
            NativeSupport.raw(a1, v127, 2, v130);
            if (methodType == 0) {
                // goto LABEL_298;
            }
            v134 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            // goto LABEL_298;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_298;
            }
            v136 = env;
            if (self.findStatic == 0) {
                v329 = NativeSupport.raw(a1);
                // goto LABEL_299;
            }
            v440 = NativeSupport.raw(a1, aBxes);
            v124.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (Object.class == 0) {
                // goto LABEL_298;
            }
            v142 = env;
            if (Class.class == 0) {
                break;
            }
            v143 = NativeSupport.raw(a1, 4, Class.class, 0, v440, v134, MethodHandles.Lookup.class, v451);
            v143[0] = Object.class;
            if (Integer.class == 0) {
                // goto LABEL_298;
            }
            v121 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_319;
            }
            v147 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v143[1] = v147;
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            v121 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_319;
            }
            v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v143[2] = v152;
            v143[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_298;
            }
            v155 = Object.methodType();
            v142 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_399;
            }
            v158 = NativeSupport.raw(a1, 3, Object.class, 0, v143);
            v158[0] = v124;
            v158[1] = "l";
            v158[2] = v155;
            if (InternalUtil.class == 0) {
                // goto LABEL_298;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_298;
            }
            v451 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_298;
            }
            v451 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v164 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 3262, v164);
            // label LABEL_142:
            v126 = env;
            if (Object.class == 0) {
                // goto LABEL_295;
            }
            v166 = NativeSupport.raw(a1, 4, Object.class, 0);
            v166[0] = self.l;
            if (Integer.class == 0) {
                // goto LABEL_298;
            }
            if (Integer.class == 0) {
                // goto LABEL_298;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_298;
            }
            v170 = Integer.valueOf();
            v166[1] = v170;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_298;
            }
            v176 = Long.valueOf();
            v166[2] = v176;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v177 = Long.valueOf();
            v166[3] = v177;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_298;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_298;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_298;
            }
            v181 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (v5.class == 0) {
                // goto LABEL_298;
            }
            if ((v181 instanceof v5) == 0) {
                v121 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_298:
                    v329 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_319:
                    v329 = NativeSupport.raw(a1);
                }
                // goto LABEL_299;
            }
            if (((int)(NativeSupport.raw(3263, v463))) != 0) {
            } else {
                v184 = NativeSupport.newString(0);
                if (String.class == 0) {
                    // goto LABEL_298;
                }
                if (self.intern == 0) {
                    // goto LABEL_298;
                }
                v463 = v184.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                v186 = NewGlobalRef(v463);
                v183 = sub_46EF4360ED20(a1, 3263, v186);
            }
            v453.m256i_i64[0] = v183;
            v453.m256i_i32[2] = v455;
            v453.m256i_i64[2] = v36;
            if (v36 != 0) {
                v453.m256i_i32[2] = v455 == v453.m256i_i32[0];
            }
            v453.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v453.m256i_i64[2] = new Object[v453.m256i_u32[4]];
            if (v453.m256i_i64[2] == 0) {
                // goto LABEL_364;
            }
            *(v453.m256i_u64[2]) = *(v453.m256i_u64[1]);
            v453.m256i_i64[1] = v453.m256i_i64[3];
            v453.m256i_i64[2] = v453.m256i_i64[3];
            v453.m256i_i64[3] = v453.m256i_i64[2];
            if (Boolean.class == 0) {
                // goto LABEL_364;
            }
            if (Boolean.valueOf == 0) {
                // goto LABEL_364;
            }
            v453.m256i_i64[3] = Boolean.valueOf(v453.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v454 = 1;
            v453.m256i_i64[3] = v454;
            if (v453.m256i_i64[2] == 0) {
                // goto LABEL_361;
            }
            v453.m256i_i64[2][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            *(v453.m256i_u64[1]) = *v453.m256i_i8;
            v193 = *(v453.m256i_u64[1]);
            v453.m256i_i64[0] = v453.m256i_i64[2];
            v453.m256i_i64[1] = v453.m256i_i64[2];
            v453.m256i_i32[6] = 0;
            v453.m256i_i64[2] = v453.m256i_i64[3];
            v453.m256i_i64[3] = v193;
            if (v453.m256i_i64[0] == 0) {
                // goto LABEL_361;
            }
            *((v193) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (v5.class == 0) {
                // goto LABEL_364;
            }
            if (self.B == 0) {
                // goto LABEL_364;
            }
            if (v181 == 0) {
                // goto LABEL_361;
            }
            v181.B(v453);
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v453.m256i_i64[0] = self;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_364;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_364;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_364;
            }
            if (self.l == 0) {
                // goto LABEL_364;
            }
            v453.m256i_i64[0] = v453.m256i_i64[0].l;
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v453.m256i_i32[2] = v455;
            if (y5.e == 0) {
                // goto LABEL_364;
            }
            v453.m256i_i64[2] = y5.e;
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v453.m256i_i64[3] = 0xD98E88F11E021C90;
            if (((int)(NativeSupport.raw(3270, v451))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_364;
                }
                if (lookup == 0) {
                    // goto LABEL_364;
                }
                v200 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_364;
                }
                // goto LABEL_364;
                if (Class.class == 0) {
                    // goto LABEL_364;
                }
                v202 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_364;
                }
                v202[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_364;
                }
                v202[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_364;
                }
                v202[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_364;
                }
                v208 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_364;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_364;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_364;
                }
                v472 = v200.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_364;
                }
                if (Void.class == 0) {
                    // goto LABEL_364;
                }
                if (Void.TYPE == 0) {
                    // goto LABEL_364;
                }
                if (Class.class == 0) {
                    // goto LABEL_364;
                }
                v216 = new Class[5];
                if (Object.class == 0) {
                    // goto LABEL_364;
                }
                v216[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_364;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_364;
                }
                v216[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_364;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_364;
                }
                v216[2] = Long.TYPE;
                v216[3] = Long.TYPE;
                v216[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_364;
                }
                v231 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_364;
                }
                if (Object.class == 0) {
                    // goto LABEL_364;
                }
                v233 = new Object[3];
                v233[0] = v200;
                v233[1] = "l";
                v233[2] = v231;
                if (InternalUtil.class == 0) {
                    // goto LABEL_364;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_364;
                }
                v451 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_364;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_364;
                }
                v451 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_364;
                }
                v239 = NewGlobalRef(v451);
                v451 = sub_46EF4360ED20(a1, 3270, v239);
            }
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v241 = new Object[5];
            v241[0] = v453.m256i_i64[0];
            if (Integer.class == 0) {
                // goto LABEL_364;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_364;
            }
            v245 = Integer.valueOf();
            v241[1] = v245;
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (Long.class == 0) {
                // goto LABEL_364;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_364;
            }
            v250 = Long.valueOf();
            v241[2] = v250;
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v252 = Long.valueOf();
            v241[3] = v252;
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v253 = Long.valueOf();
            v241[4] = v253;
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_364;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_364;
            }
            InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_364;
            }
            v257 = v455 + 1;
            if (v36 != 0) {
                v56 = v455 + 1;
                v57 = v462 + 1;
                if (((int)(v462 + 1)) >= 0x100) {
                    // goto LABEL_54;
                }
                // goto LABEL_55;
            }
            v111 = v455 + 1;
        }
        // label LABEL_399:
        v329 = NativeSupport.raw(a1);
        // label LABEL_299:
        v333 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_367;
        }
        if ((NativeSupport.raw(a1, v329, NumberFormatException.class)) == 0) {
            // goto LABEL_368;
        }
        v453.m256i_i64[0] = 0xD9843647B8D9868B;
        v453.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(3264, v451))) != 0) {
            // goto LABEL_302;
        }
        if (Object.class == 0) {
            // goto LABEL_318;
        }
        if (lookup == 0) {
            // goto LABEL_318;
        }
        v349 = Object.lookup();
        // goto LABEL_318;
        v335 = env;
        if (Class.class == 0) {
            // goto LABEL_345;
        }
        v352 = NativeSupport.raw(a1, 3, Class.class, 0);
        v335 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_345;
        }
        NativeSupport.raw(a1, v352, 0, MethodHandles.Lookup.class);
        v335 = env;
        if (String.class == 0) {
            // goto LABEL_345;
        }
        NativeSupport.raw(a1, v352, 1, String.class);
        v335 = env;
        if (MethodType.class == 0) {
            // goto LABEL_345;
        }
        NativeSupport.raw(a1, v352, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_318;
        }
        v359 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        // goto LABEL_318;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_318;
        }
        v361 = env;
        if (self.findStatic == 0) {
            v350 = NativeSupport.raw(a1);
            // goto LABEL_346;
        }
        v443 = NativeSupport.raw(a1, aBxes);
        v455 = v349.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (NumberFormatException.class == 0) {
            v331 = NativeSupport.exceptionOccurred();
            // goto LABEL_368;
        }
        v367 = env;
        if (Class.class == 0) {
            // goto LABEL_405;
        }
        v368 = NativeSupport.raw(a1, 3, Class.class, 0, v443, v359, MethodHandles.Lookup.class);
        v367 = env;
        if (Object.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v368, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_344;
        }
        v373 = env;
        if (Long.TYPE != 0) {
            v375 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v368[1] = v375;
            v368[2] = Long.TYPE;
            if ((MethodType.class == 0) || (, v378 = MethodType.methodType(), NativeSupport.hasException())) {
                // label LABEL_344:
            } else {
                v367 = env;
                v380 = NativeSupport.raw(a1, 3, Object.class, 0, v368);
                v380[0] = v349;
                v380[1] = "E";
                v380[2] = v378;
                if (InternalUtil.class == 0) {
                    // goto LABEL_344;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_344;
                }
                v451 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_344;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_344;
                }
                v451 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_344;
                }
                v438 = NewGlobalRef(v451);
                v451 = sub_46EF4360ED20(a1, 3264, v438);
                // label LABEL_302:
                v335 = env;
                v336 = NativeSupport.raw(a1, 3, Object.class, 0);
                v336[0] = v329;
                v342 = Long.valueOf();
                v336[1] = v342;
                v343 = Long.valueOf();
                v336[2] = v343;
                v347 = InternalUtil.invokeSpread();
                if (v347 != 0) {
                    Throw();
                    // goto LABEL_318;
                }
                v435 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_318;
                v350 = NativeSupport.raw(a1);
                // label LABEL_346:
                v333 = env;
                if ((NativeSupport.raw(a1, v350, NumberFormatException.class)) != 0) {
                    // goto LABEL_349;
                }
                // label LABEL_368:
                Throw(v350);
                // goto LABEL_364;
                // label LABEL_367:
                NativeSupport.raw(a1);
                // goto LABEL_368;
                // label LABEL_318:
                v350 = NativeSupport.exceptionOccurred();
                // goto LABEL_346;
                // label LABEL_345:
                v350 = NativeSupport.raw(a1);
                // goto LABEL_346;
                // label LABEL_405:
                v386 = NativeSupport.raw(a1);
            }
        } else {
            v386 = NativeSupport.raw(a1);
        }
        if ((v386 instanceof NumberFormatException) == 0) {
            Throw(v386);
            // goto LABEL_364;
        }
        // label LABEL_349:
        v453.m256i_i64[0] = 0xD9843647B8D9868B;
        v453.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(3267, v451))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            if (lookup == 0) {
                // goto LABEL_364;
            }
            v402 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (Class.class == 0) {
                // goto LABEL_364;
            }
            v404 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            v404[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_364;
            }
            v404[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v404[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_364;
            }
            v411 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            if (self.findStatic == 0) {
                // goto LABEL_364;
            }
            v402.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (Class.class == 0) {
                // goto LABEL_364;
            }
            v416 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v416[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_364;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_364;
            }
            v416[1] = Long.TYPE;
            v416[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v425 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v427 = new Object[3];
            v427[0] = v402;
            v427[1] = "E";
            v427[2] = v425;
            if (InternalUtil.class == 0) {
                // goto LABEL_364;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_364;
            }
            v451 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_364;
            }
            v451 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v433 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 3267, v433);
        }
        v389 = new Object[3];
        v389[0] = v386;
        v394 = Long.valueOf();
        v389[1] = v394;
        v395 = Long.valueOf();
        v389[2] = v395;
        v399 = InternalUtil.invokeSpread();
        if (v399 != 0) {
            Throw();
            // goto LABEL_364;
        }
        // label LABEL_361:
        // label LABEL_362:
        // label LABEL_364:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42d9f4c0  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float y(Object[] arg0) {
            byte v8;
            byte v16;
            long v25;
            long v29;
            long v35;
            long v36;
            long v40;
            byte v42;
            long v47;
            long v52;
            long v57;
            long v58;
            long v62;
            byte v64;
            long v70;
            long v73;
            long v78;
            long v83;
            long v84;
            long v89;
            long v97;
            long v98;
            long v103;
            long v106;
            long v108;
            long v111;
            long v116;
            long v122;
            long v127;
            long v136;
            long v137;
            long v143;
            long v150;
            long v152;
            long v153;
            long v154;

        if (arg0 == 0) {
            // goto LABEL_63;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_64;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_67;
        }
        if (arg0[0] == 0) {
            // goto LABEL_63;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v16 = arg0[1] instanceof Integer;
        if (v16 == 0) {
            // goto LABEL_67;
        }
        if (arg0[1] == 0) {
            // goto LABEL_63;
        }
        arg0[1].intValue();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(3261, v150))) == 0) {
            v152 = Object.lookup();
            v70 = new Class[3];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v78 = MethodType.methodType();
            v153 = v152.findStatic();
            v83 = new Class[4];
            v84 = env;
            NativeSupport.raw(a1, v83, 0, Object.class);
            v89 = env;
            NativeSupport.raw(a1, v83, 1, Integer.TYPE);
            v83[2] = Long.TYPE;
            v83[3] = Long.TYPE;
            v97 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v152;
            v98[1] = "l";
            v98[2] = v97;
            v150 = InternalUtil.invokeMethodHandle();
            v150 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(a1, 3261, v103);
        }
        v25 = new Object[4];
        v25[0] = self.D;
        v29 = Integer.valueOf();
        v25[1] = v29;
        v35 = Long.valueOf();
        v25[2] = v35;
        v36 = Long.valueOf();
        v25[3] = v36;
        v40 = InternalUtil.invokeSpread();
        v42 = v40 instanceof mB;
        if (v42 == 0) {
            // label LABEL_67:
            // label LABEL_64:
            return 0.0f;
        }
        if (v40 == 0) {
            // label LABEL_63:
            // goto LABEL_64;
        }
        v40.Q();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(3265, v150))) == 0) {
            v106 = Object.lookup();
            return 0.0f;
            v108 = new Class[3];
            v111 = env;
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v116 = MethodType.methodType();
            return 0.0f;
            v154 = v106.findStatic();
            v122 = new Class[4];
            v122[0] = Object.class;
            v127 = env;
            NativeSupport.raw(a1, v122, 1, Integer.TYPE);
            v122[2] = Long.TYPE;
            v122[3] = Long.TYPE;
            v136 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v106;
            v137[1] = "l";
            v137[2] = v136;
            v150 = InternalUtil.invokeMethodHandle();
            v150 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(a1, 3265, v143);
        }
        v47 = new Object[4];
        v47[0] = self.D;
        v52 = Integer.valueOf();
        v47[1] = v52;
        v57 = Long.valueOf();
        v47[2] = v57;
        v58 = Long.valueOf();
        v47[3] = v58;
        v62 = InternalUtil.invokeSpread();
        v64 = v62 instanceof mB;
        if (v64 == 0) {
            // goto LABEL_67;
        }
        if (v62 != 0) {
            v62.Q();
            return 0.0f;
        }
        // goto LABEL_63;
    }

    // native EA: 0x46ef42da0e00  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int m(Object[] arg0) {
            byte v11;
            int v14;
            byte v17;
            long v19;
            long v24;
            long v29;
            long v31;
            long v32;
            long v36;
            int v38;
            long v43;
            long v45;
            long v52;
            long v61;
            long v70;
            long v72;
            long v78;
            long v81;
            long v86;
            long v87;
            long v91;
            int v93;
            int v95;
            long v99;
            long v102;
            long v104;
            long v105;
            long v108;
            long v111;
            long v113;
            long v119;
            long v123;
            long v128;
            long v131;
            long v133;
            long v139;
            long v142;
            long v146;
            long v152;
            long v153;
            long v157;
            long v159;
            byte v161;
            int v164;
            int v165;
            long v170;
            long v176;
            long v180;
            long v186;
            long v189;
            long v191;
            long v197;
            long v198;
            long v203;
            long v205;
            long v207;
            long v208;
            long v214;
            long v215;
            long v219;
            long v221;
            long v222;
            long v224;
            long v227;
            long v234;
            long v236;
            long v241;
            long v242;
            long v247;
            long v249;
            long v253;
            long v255;
            long v258;
            long v259;
            long v265;
            long v266;
            long v270;
            long v272;
            long v273;
            long v275;
            long v277;
            long v284;
            long v286;
            long v291;
            long v292;
            long v297;
            long v299;
            long v303;
            long v304;
            long v307;
            long v313;
            long v314;
            long v318;
            long v321;
            long v323;
            long v330;
            long v335;
            long v338;
            long v346;
            long v348;
            long v354;
            long v356;
            long v357;
            long v359;
            long v365;
            long v368;
            long v374;
            long v377;
            long v380;
            long v382;
            long v389;
            long v390;
            long v391;
            long v394;
            long v395;
            long v396;

        if (arg0 == 0) {
            // goto LABEL_286;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_287;
        }
        if (Integer.class == 0) {
            // goto LABEL_289;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_147;
        }
        if (Integer.class == 0) {
            // goto LABEL_289;
        }
        if (self.intValue == 0) {
            // goto LABEL_289;
        }
        if (arg0[1] == 0) {
            // goto LABEL_286;
        }
        v14 = arg0[1].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_289;
        }
        v17 = arg0[0] instanceof Long;
        if (v17 == 0) {
            // label LABEL_147:
            // goto LABEL_287;
        }
        if (Long.class == 0) {
            // goto LABEL_289;
        }
        if (self.longValue == 0) {
            // goto LABEL_289;
        }
        if (arg0[0] == 0) {
            // label LABEL_286:
            // label LABEL_287:
            // goto LABEL_289;
        }
        v19 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        if (y5.class == 0) {
            // goto LABEL_289;
        }
        if (y5.a == 0) {
            // goto LABEL_289;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        if (((int)(NativeSupport.raw(3266, v389))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_289;
            }
            if (lookup == 0) {
                // goto LABEL_289;
            }
            v390 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            if (CallSite.class == 0) {
                // goto LABEL_289;
            }
            if (Class.class == 0) {
                // goto LABEL_289;
            }
            v170 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_289;
            }
            v170[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_289;
            }
            v170[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_289;
            }
            v170[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_289;
            }
            v176 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_289;
            }
            if (self.findStatic == 0) {
                // goto LABEL_289;
            }
            v390 = v390.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            // goto LABEL_289;
            if (Class.class == 0) {
                // goto LABEL_289;
            }
            v180 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_289;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_289;
            }
            v186 = GetStaticObjectField(Long.class);
            v180[0] = v186;
            v180[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_289;
            }
            v189 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            if (Object.class == 0) {
                // goto LABEL_289;
            }
            v191 = new Object[3];
            v191[0] = v390;
            v191[1] = "E";
            v191[2] = v189;
            if (InternalUtil.class == 0) {
                // goto LABEL_289;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_289;
            }
            v389 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_289;
            }
            v389 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            v197 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 3266, v197);
        }
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_289;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_289;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        v31 = v19 ^ y5.a;
        v32 = Long.valueOf();
        v24[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_289;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_289;
        }
        v36 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_289;
        }
        while (1) {
            v391 = 0;
            v390 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_289;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_289;
            }
            if (self.D == 0) {
                // goto LABEL_289;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            if (((int)(NativeSupport.raw(3268, v389))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_289;
                }
                if (lookup == 0) {
                    // goto LABEL_289;
                }
                v43 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                // goto LABEL_289;
                if (Class.class == 0) {
                    // goto LABEL_289;
                }
                v45 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_289;
                }
                v45[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_289;
                }
                v45[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_289;
                }
                v45[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_289;
                }
                v52 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                // goto LABEL_289;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_289;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_289;
                }
                v396 = v43.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                if (Integer.class == 0) {
                    // goto LABEL_289;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_289;
                }
                if (Class.class == 0) {
                    // goto LABEL_289;
                }
                v61 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_289;
                }
                v61[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_289;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_289;
                }
                v61[1] = Long.TYPE;
                v61[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_289;
                }
                v70 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                if (Object.class == 0) {
                    // goto LABEL_289;
                }
                v72 = new Object[3];
                v72[0] = v43;
                v72[1] = "l";
                v72[2] = v70;
                if (InternalUtil.class == 0) {
                    // goto LABEL_289;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_289;
                }
                v389 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_289;
                }
                v389 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                v78 = NewGlobalRef(v389);
                v389 = sub_46EF4360ED20(a1, 3268, v78);
            }
            if (Object.class == 0) {
                // goto LABEL_289;
            }
            v81 = new Object[3];
            v81[0] = self.D;
            if (Long.class == 0) {
                // goto LABEL_289;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_289;
            }
            v86 = Long.valueOf();
            v81[1] = v86;
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            v87 = Long.valueOf();
            v81[2] = v87;
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_289;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_289;
            }
            v91 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            if (Integer.class == 0) {
                // goto LABEL_289;
            }
            if (self.intValue == 0) {
                // goto LABEL_289;
            }
            v93 = v91.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            if (((int)v390) < v93) {
                // label LABEL_84:
                // goto LABEL_85;
            }
            if (v31 > 1) {
                // goto LABEL_224;
            }
            if (((int)v391) < 0xFF) {
                v95 = v391 + 1;
                // goto LABEL_84;
            }
            // label LABEL_85:
            v394 = 0;
            if (self == 0) {
                v99 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_202;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_181;
            }
            v99 = env;
            if (self.D == 0) {
                // goto LABEL_202;
            }
            v395 = NativeSupport.raw(a1, self, self.D);
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            if (((int)(NativeSupport.raw(3269, v389))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_181;
                }
                if (lookup == 0) {
                    // goto LABEL_181;
                }
                v102 = Object.lookup();
                // goto LABEL_181;
                v104 = env;
                if (Class.class == 0) {
                    // goto LABEL_227;
                }
                v105 = NativeSupport.raw(a1, 3, Class.class, 0);
                v104 = env;
                // label LABEL_227:
                v198 = NativeSupport.raw(a1);
                // goto LABEL_182;
                NativeSupport.raw(a1, v105, 2, v108);
                if (methodType == 0) {
                    // goto LABEL_181;
                }
                v111 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                // goto LABEL_181;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_181;
                }
                v113 = env;
                if (self.findStatic == 0) {
                    v198 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                }
                v377 = NativeSupport.raw(a1, aBxes);
                v396 = v102.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                if (Object.class == 0) {
                    // goto LABEL_181;
                }
                v104 = env;
                if (Class.class == 0) {
                    // goto LABEL_227;
                }
                v119 = NativeSupport.raw(a1, 4, Class.class, 0, v377, v111);
                v119[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_181;
                }
                v99 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_202;
                }
                v123 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v119[1] = v123;
                if (Long.class == 0) {
                    // goto LABEL_181;
                }
                v99 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_202;
                }
                v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v119[2] = v128;
                v119[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_181;
                }
                v131 = Object.methodType();
                v104 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_227;
                }
                v133 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
                v133[0] = v102;
                v133[1] = "l";
                v133[2] = v131;
                if (InternalUtil.class == 0) {
                    // goto LABEL_181;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_181;
                }
                v389 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_181;
                }
                v389 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                v139 = NewGlobalRef(v389);
                v389 = sub_46EF4360ED20(a1, 3269, v139);
            }
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_227;
            }
            v142 = NativeSupport.raw(a1, 4, Object.class, 0);
            v142[0] = v395;
            if (Integer.class == 0) {
                // goto LABEL_181;
            }
            if (Integer.class == 0) {
                // goto LABEL_181;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_181;
            }
            v146 = Integer.valueOf();
            v142[1] = v146;
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            if (Long.class == 0) {
                // goto LABEL_181;
            }
            if (Long.class == 0) {
                // goto LABEL_181;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_181;
            }
            v152 = Long.valueOf();
            v142[2] = v152;
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            v153 = Long.valueOf();
            v142[3] = v153;
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_181;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_181;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_181;
            }
            v157 = InternalUtil.invokeSpread();
            v159 = env;
            if (NativeSupport.hasException()) {
                v198 = NativeSupport.raw(a1);
                // goto LABEL_182;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_181;
            }
            v99 = env;
            if (mB.class == 0) {
                // goto LABEL_202;
            }
            v161 = NativeSupport.raw(a1, v157, mB.class);
            if (v161 == 0) {
                break;
            }
            if (mB.class == 0) {
                // goto LABEL_181;
            }
            if (self.B == 0) {
                // goto LABEL_181;
            }
            if (v157 == 0) {
                // goto LABEL_179;
            }
            v164 = v157.B();
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            if ((v36 == 0) || (v164 == v14)) {
                // label LABEL_224:
                if (0 != 0) {
                    // goto LABEL_290;
                }
                return 0;
            }
            v165 = v394 + 1;
            if (((int)(v394 + 1)) >= 0x100) {
        }
            v38 = v390 + 1;
        }
        // label LABEL_179:
        v99 = env;
        if (ClassCastException.class != 0) {
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_181:
            v198 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_202:
            v198 = NativeSupport.raw(a1);
        }
        // label LABEL_182:
        v205 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_292;
        }
        if ((NativeSupport.raw(a1, v198, NumberFormatException.class)) == 0) {
            // goto LABEL_293;
        }
        if (((int)(NativeSupport.raw(3271, v389))) != 0) {
            // goto LABEL_185;
        }
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        if (lookup == 0) {
            // goto LABEL_234;
        }
        v224 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        // goto LABEL_234;
        v207 = env;
        if (Class.class == 0) {
            // goto LABEL_223;
        }
        v227 = NativeSupport.raw(a1, 3, Class.class, 0);
        v207 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
        v207 = env;
        if (String.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v227, 1, String.class);
        v207 = env;
        if (MethodType.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v227, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_234;
        }
        v234 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        // goto LABEL_234;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_234;
        }
        v236 = env;
        if (self.findStatic == 0) {
            v222 = NativeSupport.raw(a1);
            // goto LABEL_235;
        }
        v380 = NativeSupport.raw(a1, aBxes);
        v224.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_199:
            v203 = NativeSupport.exceptionOccurred();
            v205 = env;
            if ((NativeSupport.raw(a1, v203, NumberFormatException.class)) != 0) {
                // goto LABEL_237;
            }
            // goto LABEL_293;
            // goto LABEL_292;
        }
        if (NumberFormatException.class == 0) {
            // goto LABEL_326;
        }
        v241 = env;
        if (Class.class == 0) {
            // goto LABEL_340;
        }
        v242 = NativeSupport.raw(a1, 3, Class.class, 0, v380, v234);
        v241 = env;
        if (Object.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v242, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_341;
        }
        v247 = env;
        if (Long.TYPE == 0) {
            v357 = NativeSupport.raw(a1);
            // goto LABEL_342;
        }
        v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v242[1] = v249;
        v242[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_341;
        }
        v253 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        v241 = env;
        if (Object.class != 0) {
            v359 = NativeSupport.raw(a1, 3, Object.class, 0, v242);
            v359[0] = v224;
            v359[1] = "E";
            v359[2] = v253;
            v389 = InternalUtil.invokeMethodHandle();
            // label LABEL_221:
            v203 = NativeSupport.exceptionOccurred();
            if ((v203 instanceof NumberFormatException) != 0) {
                // goto LABEL_237;
            }
            // goto LABEL_293;
            v365 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 3271, v365);
            // label LABEL_185:
            v207 = env;
            v208 = NativeSupport.raw(a1, 3, Object.class, 0);
            v208[0] = v203;
            v214 = Long.valueOf();
            v208[1] = v214;
            v215 = Long.valueOf();
            v208[2] = v215;
            v219 = InternalUtil.invokeSpread();
            v221 = env;
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.raw(a1);
                // goto LABEL_235;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v219 != 0) {
                    Throw(v219);
                    // goto LABEL_234;
                }
                v255 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_234;
                v222 = NativeSupport.raw(a1);
                // label LABEL_235:
                v205 = env;
                if ((NativeSupport.raw(a1, v222, NumberFormatException.class)) != 0) {
                    // goto LABEL_237;
                }
                // label LABEL_293:
                Throw(v222);
                // goto LABEL_289;
                // label LABEL_292:
                NativeSupport.raw(a1);
                // goto LABEL_293;
            }
            // label LABEL_234:
            v222 = NativeSupport.exceptionOccurred();
            // goto LABEL_235;
            // label LABEL_223:
            v222 = NativeSupport.raw(a1);
            // goto LABEL_235;
            // label LABEL_341:
            v357 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_340:
            v357 = NativeSupport.raw(a1);
        }
        // label LABEL_342:
        if ((v357 instanceof NumberFormatException) == 0) {
            // goto LABEL_293;
        }
        // label LABEL_237:
        if (((int)(NativeSupport.raw(3272, v389))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_252;
            }
            if (lookup == 0) {
                // goto LABEL_252;
            }
            v275 = Object.lookup();
            // goto LABEL_252;
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_272;
            }
            v277 = NativeSupport.raw(a1, 3, Class.class, 0);
            v258 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v277, 0, MethodHandles.Lookup.class);
            v258 = env;
            if (String.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v277, 1, String.class);
            v258 = env;
            if (MethodType.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v277, 2, MethodType.class);
            // label LABEL_252:
            v273 = NativeSupport.exceptionOccurred();
            // goto LABEL_273;
            v286 = env;
            if (self.findStatic == 0) {
                v273 = NativeSupport.raw(a1);
                // goto LABEL_273;
            }
            v382 = NativeSupport.raw(a1, aBxes);
            v275.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            v291 = env;
            v292 = NativeSupport.raw(a1, 3, Class.class, 0, v382, v284);
            v291 = env;
            NativeSupport.raw(a1, v292, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_271:
                v304 = NativeSupport.exceptionOccurred();
                // goto LABEL_353;
            }
            v297 = env;
            if (Long.TYPE == 0) {
                v304 = NativeSupport.raw(a1);
                // goto LABEL_353;
            }
            v299 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v292[1] = v299;
            v292[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_271;
            }
            v303 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            v291 = env;
            v368 = NativeSupport.raw(a1, 3, Object.class, 0, v292);
            v368[0] = v275;
            v368[1] = "E";
            v368[2] = v303;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v374 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 3272, v374);
            // goto LABEL_238;
            // goto LABEL_271;
            v304 = NativeSupport.raw(a1);
            // label LABEL_353:
            if ((v304 instanceof NumberFormatException) == 0) {
                // goto LABEL_293;
            }
            // goto LABEL_275;
            // label LABEL_326:
            v318 = NativeSupport.exceptionOccurred();
            // goto LABEL_327;
        }
        // label LABEL_238:
        v258 = env;
        if (Object.class == 0) {
            // label LABEL_272:
            v273 = NativeSupport.raw(a1);
            // goto LABEL_273;
        }
        v259 = NativeSupport.raw(a1, 3, Object.class, 0);
        v259[0] = v304;
        if (Long.class == 0) {
            // goto LABEL_252;
        }
        if (Long.class == 0) {
            // goto LABEL_252;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_252;
        }
        v265 = Long.valueOf();
        v259[1] = v265;
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        v266 = Long.valueOf();
        v259[2] = v266;
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_252;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_252;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_252;
        }
        v270 = InternalUtil.invokeSpread();
        v272 = env;
        if (NativeSupport.hasException()) {
            v273 = NativeSupport.raw(a1);
            // goto LABEL_273;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_252;
        }
        if (v270 != 0) {
            Throw(v270);
            // goto LABEL_252;
        }
        v356 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_252;
        v273 = NativeSupport.raw(a1);
        // label LABEL_273:
        v205 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_292;
        }
        if ((NativeSupport.raw(a1, v273, NumberFormatException.class)) == 0) {
            // goto LABEL_293;
        }
        // label LABEL_275:
        if (((int)(NativeSupport.raw(3276, v389))) != 0) {
            // label LABEL_276:
            v307 = new Object[3];
            v307[0] = v273;
            v313 = Long.valueOf();
            v307[1] = v313;
            v314 = Long.valueOf();
            v307[2] = v314;
            v318 = InternalUtil.invokeSpread();
            if (v318 == 0) {
                // goto LABEL_286;
            }
            // label LABEL_327:
            Throw(v318);
        } else {
            v321 = Object.lookup();
            v323 = new Class[3];
            v323[0] = MethodHandles.Lookup.class;
            v323[1] = String.class;
            v323[2] = MethodType.class;
            v330 = MethodType.methodType();
            v321.findStatic();
            v335 = new Class[3];
            v338 = env;
            NativeSupport.raw(a1, v335, 0, Object.class);
            v335[1] = Long.TYPE;
            v335[2] = Long.TYPE;
            v346 = MethodType.methodType();
            v348 = new Object[3];
            v348[0] = v321;
            v348[1] = "E";
            v348[2] = v346;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v354 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 3276, v354);
            // goto LABEL_276;
        }
        // label LABEL_289:
        if (0 != 0) {
            // label LABEL_290:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42da4eb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void I(Object[] arg0) {
            byte v11;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            int v37;
            long v43;
            long v45;
            long v52;
            long v60;
            long v69;
            long v71;
            long v77;
            long v79;
            long v84;
            long v85;
            long v89;
            long v94;
            long v96;
            long v103;
            long v110;
            long v122;
            long v123;
            long v129;
            long v131;
            long v135;
            long v140;
            long v141;
            long v145;
            long v155;
            long v157;
            long v164;
            long v173;
            long v188;
            long v190;
            long v196;
            long v198;
            long v202;
            long v207;
            long v209;
            long v210;
            int v214;
            long v219;
            long v221;
            long v224;
            long v230;
            long v233;
            long v239;
            long v242;
            long v244;
            long v250;
            long v252;
            long v253;
            long v256;
            long v258;
            long v263;
            long v264;
            long v268;
            long v271;
            long v273;
            long v280;
            long v285;
            long v294;
            long v296;
            long v302;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v318;
            long v323;

        v315 = 1;
        if (arg0 == 0) {
            // goto LABEL_237;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_238;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_192:
            // goto LABEL_238;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (self.longValue == 0) {
            // goto LABEL_240;
        }
        if (arg0[1] == 0) {
            // goto LABEL_237;
        }
        v314 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        v315 = 0;
        if (arg0 == 0) {
            // label LABEL_237:
            // label LABEL_238:
            // goto LABEL_240;
        }
        if ((((int)v315) >= arg0.length) || (((int)v315) < 0)) {
            // goto LABEL_3;
        }
        v314 = arg0[v315];
        if (mB.class == 0) {
            // goto LABEL_240;
        }
        if ((v314 instanceof mB) == 0) {
            // label LABEL_193:
            // goto LABEL_192;
        }
        if (y5.class == 0) {
            // goto LABEL_240;
        }
        if (y5.a == 0) {
            // goto LABEL_240;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        v22 = y5.a ^ v314;
        if (((int)(NativeSupport.raw(3273, v311))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            if (lookup == 0) {
                // goto LABEL_240;
            }
            v219 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v221 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            v224 = env;
            NativeSupport.raw(a1, v221, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_240;
            }
            v221[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v221[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_240;
            }
            v230 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            if (self.findStatic == 0) {
                // goto LABEL_240;
            }
            v312 = v219.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v233 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_240;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_240;
            }
            v239 = GetStaticObjectField(Long.class);
            v233[0] = v239;
            v233[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v242 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            v244 = new Object[3];
            v244[0] = v219;
            v244[1] = "E";
            v244[2] = v242;
            if (InternalUtil.class == 0) {
                // goto LABEL_240;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_240;
            }
            v311 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_240;
            }
            v311 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            v250 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 3273, v250);
        }
        if (Object.class == 0) {
            // goto LABEL_240;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_240;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_240;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        while (1) {
            v318 = 0;
            v313 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_240;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_240;
            }
            if (self.D == 0) {
                // goto LABEL_240;
            }
            v314 = GetObjectField(self);
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (((int)(NativeSupport.raw(3274, v311))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                if (lookup == 0) {
                    // goto LABEL_240;
                }
                v43 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                // goto LABEL_240;
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v45 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_240;
                }
                v45[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_240;
                }
                v45[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_240;
                }
                v45[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_240;
                }
                v52 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                // goto LABEL_240;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_240;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_240;
                }
                v323 = v43.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                if (Integer.class == 0) {
                    // goto LABEL_240;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_240;
                }
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v60 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                v60[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_240;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_240;
                }
                v60[1] = Long.TYPE;
                v60[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_240;
                }
                v69 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                v71 = new Object[3];
                v71[0] = v43;
                v71[1] = "l";
                v71[2] = v69;
                if (InternalUtil.class == 0) {
                    // goto LABEL_240;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_240;
                }
                v311 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_240;
                }
                v311 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                v77 = NewGlobalRef(v311);
                v311 = sub_46EF4360ED20(a1, 3274, v77);
            }
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            v79 = new Object[3];
            v79[0] = v314;
            if (Long.class == 0) {
                // goto LABEL_240;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_240;
            }
            v84 = Long.valueOf();
            v79[1] = v84;
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            v85 = Long.valueOf();
            v79[2] = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_240;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_240;
            }
            v89 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (Integer.class == 0) {
                // goto LABEL_240;
            }
            if (self.intValue == 0) {
                // goto LABEL_240;
            }
            v314 = v89.intValue();
            if ((NativeSupport.hasException()) || (((int)v313) >= ((int)v314))) {
                // goto LABEL_240;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_240;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            v314 = v318;
            if (((int)(NativeSupport.raw(3275, v311))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                if (lookup == 0) {
                    // goto LABEL_240;
                }
                v94 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                // goto LABEL_240;
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v96 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_240;
                }
                v96[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_240;
                }
                v96[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_240;
                }
                v96[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_240;
                }
                v103 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                // goto LABEL_240;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_240;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_240;
                }
                v94.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v110 = new Class[4];
                v110[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_240;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_240;
                }
                v110[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_240;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_240;
                }
                v110[2] = Long.TYPE;
                v110[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_240;
                }
                v122 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                v123 = new Object[3];
                v123[0] = v94;
                v123[1] = "l";
                v123[2] = v122;
                if (InternalUtil.class == 0) {
                    // goto LABEL_240;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_240;
                }
                v311 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_240;
                }
                v311 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                v129 = NewGlobalRef(v311);
                v311 = sub_46EF4360ED20(a1, 3275, v129);
            }
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            v131 = new Object[4];
            v131[0] = self.D;
            if (Integer.class == 0) {
                // goto LABEL_240;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_240;
            }
            v135 = Integer.valueOf();
            v131[1] = v135;
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (Long.class == 0) {
                // goto LABEL_240;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_240;
            }
            v140 = Long.valueOf();
            v131[2] = v140;
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            v141 = Long.valueOf();
            v131[3] = v141;
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_240;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_240;
            }
            v145 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (mB.class == 0) {
                // goto LABEL_240;
            }
            if ((v145 instanceof mB) == 0) {
                // goto LABEL_193;
            }
            if (mB.class == 0) {
                // goto LABEL_222;
            }
            if (self.h == 0) {
                // goto LABEL_222;
            }
            if (v145 == 0) {
                break;
            }
            v313 = (int)(v145.h());
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v314 = (jni_c0(a1, v145)) != 0;
            if (((int)v313) != ((int)v314)) {
                v314 = (jni_c0(a1, v145)) != 0;
                if (mB.class == 0) {
                    // goto LABEL_240;
                }
                if (self.t == 0) {
                    // goto LABEL_240;
                }
                if (v145 == 0) {
                    // goto LABEL_237;
                }
                v145.t(v314);
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_240;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_240;
                    }
                }
                if (y5.class == 0) {
                    // goto LABEL_240;
                }
                if (self.D == 0) {
                    // goto LABEL_240;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                v314 = v318;
                if (y5.e == 0) {
                    // goto LABEL_240;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                if (((int)(NativeSupport.raw(3286, v311))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_240;
                    }
                    if (lookup == 0) {
                        // goto LABEL_240;
                    }
                    v155 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_240;
                    }
                    // goto LABEL_240;
                    if (Class.class == 0) {
                        // goto LABEL_240;
                    }
                    v157 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_240;
                    }
                    v157[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_240;
                    }
                    v157[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_240;
                    }
                    v157[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_240;
                    }
                    v164 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_240;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_240;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_240;
                    }
                    v323 = v155.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_240;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_240;
                    }
                    if (Void.TYPE == 0) {
                        // goto LABEL_240;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_240;
                    }
                    v173 = new Class[5];
                    if (Object.class == 0) {
                        // goto LABEL_240;
                    }
                    v173[0] = Object.class;
                    if (Integer.class == 0) {
                        // goto LABEL_240;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_240;
                    }
                    v173[1] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_240;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_240;
                    }
                    v173[2] = Long.TYPE;
                    v173[3] = Long.TYPE;
                    v173[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_240;
                    }
                    v188 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_240;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_240;
                    }
                    v190 = new Object[3];
                    v190[0] = v155;
                    v190[1] = "l";
                    v190[2] = v188;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_240;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_240;
                    }
                    v311 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_240;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_240;
                    }
                    v311 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_240;
                    }
                    v196 = NewGlobalRef(v311);
                    v311 = sub_46EF4360ED20(a1, 3286, v196);
                }
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                v198 = new Object[5];
                v198[0] = self.D;
                if (Integer.class == 0) {
                    // goto LABEL_240;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_240;
                }
                v202 = Integer.valueOf();
                v198[1] = v202;
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                if (Long.class == 0) {
                    // goto LABEL_240;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_240;
                }
                v207 = Long.valueOf();
                v198[2] = v207;
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                v209 = Long.valueOf();
                v198[3] = v209;
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                v210 = Long.valueOf();
                v198[4] = v210;
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_240;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_240;
                }
                InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_240;
                }
            }
            if (v34 == 0) {
                // goto LABEL_240;
            }
            if (0 >= 0xFF) {
            } else {
                v214 = 0 + 1;
            }
            v37 = v318 + 1;
        }
        v252 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_222:
            v253 = NativeSupport.exceptionOccurred();
        } else {
            v253 = NativeSupport.raw(a1);
        }
        v256 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_244;
        }
        if ((NativeSupport.raw(a1, v253, NumberFormatException.class)) == 0) {
            // label LABEL_244:
            Throw(v253);
            // goto LABEL_240;
        }
        if (((int)(NativeSupport.raw(3277, v311))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            if (lookup == 0) {
                // goto LABEL_240;
            }
            v271 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v273 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            v273[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_240;
            }
            v273[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v273[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_240;
            }
            v280 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            if (self.findStatic == 0) {
                // goto LABEL_240;
            }
            v271.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v285 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            v285[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_240;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_240;
            }
            v285[1] = Long.TYPE;
            v285[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v294 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            v296 = new Object[3];
            v296[0] = v271;
            v296[1] = "E";
            v296[2] = v294;
            if (InternalUtil.class == 0) {
                // goto LABEL_240;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_240;
            }
            v311 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_240;
            }
            v311 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            v302 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 3277, v302);
        }
        v258 = new Object[3];
        v258[0] = v253;
        v263 = Long.valueOf();
        v258[1] = v263;
        v264 = Long.valueOf();
        v258[2] = v264;
        v268 = InternalUtil.invokeSpread();
        if (v268 == 0) {
            // goto LABEL_237;
        }
        Throw();
        // label LABEL_240:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42da8690  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void T(Object[] arg0) {
            long v8;
            byte v10;
            long v13;
            long v19;
            long v24;
            long v25;
            long v26;
            long v30;
            int v32;
            long v38;
            long v40;
            long v47;
            long v55;
            long v64;
            long v66;
            long v72;
            long v75;
            long v80;
            long v81;
            long v85;
            int v87;
            long v94;
            long v97;
            long v99;
            long v100;
            long v103;
            long v107;
            long v109;
            long v115;
            long v119;
            long v120;
            long v125;
            long v128;
            long v130;
            long v132;
            long v138;
            long v140;
            long v142;
            long v146;
            long v152;
            long v153;
            long v157;
            long v159;
            byte v161;
            float v164;
            long v167;
            long v169;
            long v176;
            long v183;
            long v187;
            long v192;
            long v195;
            long v197;
            long v203;
            long v206;
            long v210;
            long v216;
            long v217;
            long v221;
            long v223;
            byte v225;
            float v227;
            long v232;
            long v234;
            long v241;
            long v249;
            long v264;
            long v266;
            long v272;
            long v274;
            long v279;
            long v280;
            long v285;
            long v286;
            int v290;
            int v299;
            int v300;
            long v307;
            long v310;
            long v315;
            long v319;
            long v325;
            long v328;
            long v330;
            long v336;
            long v337;
            long v338;
            long v340;
            int v343;
            long v349;
            long v362;
            long v363;
            long v369;
            long v370;
            long v374;
            long v376;
            long v377;
            long v379;
            long v380;
            long v385;
            long v392;
            long v394;
            long v399;
            long v400;
            long v405;
            long v407;
            long v411;
            long v412;
            long v414;
            long v416;
            long v422;
            long v423;
            long v427;
            long v429;
            long v431;
            long v438;
            long v443;
            long v446;
            long v454;
            long v456;
            long v462;
            int v463;
            long v469;
            long v471;
            long v477;
            long v486;
            long v488;
            long v495;
            long v503;
            long v518;
            long v520;
            long v526;
            long v528;
            long v532;
            long v537;
            long v539;
            long v540;
            int v545;
            long v551;
            long v552;
            long v554;
            long v556;
            long v557;
            long v564;
            long v566;
            long v572;
            long v573;
            long v578;
            long v581;
            long v583;
            long v589;
            long v591;
            long v596;
            long v597;
            int v603;
            long v605;
            long v606;
            long v608;
            long v610;
            long v616;
            long v617;
            long v622;
            long v624;
            long v631;
            long v636;
            long v639;
            long v647;
            long v649;
            long v655;
            long v657;
            long v659;
            long v662;
            long v674;
            long v675;
            long v676;
            long v677;
            long v679;
            long v680;
            long v681;
            long v682;
            long v683;
            long v684;
            long v701;

        if (arg0 == 0) {
            // goto LABEL_472;
        }
        if (arg0.length <= 0) {
            // goto LABEL_473;
        }
        if (Long.class == 0) {
            // goto LABEL_475;
        }
        v10 = arg0[0] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_473;
        }
        if (Long.class == 0) {
            // goto LABEL_475;
        }
        if (self.longValue == 0) {
            // goto LABEL_475;
        }
        if (arg0[0] == 0) {
            // goto LABEL_472;
        }
        v13 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        if (y5.class == 0) {
            // goto LABEL_475;
        }
        if (y5.a == 0) {
            // goto LABEL_475;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        if (((int)(NativeSupport.raw(3280, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            if (lookup == 0) {
                // goto LABEL_475;
            }
            v675 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            // goto LABEL_475;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v307 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            v310 = env;
            NativeSupport.raw(a1, v307, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_475;
            }
            v307[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            v307[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_475;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            if (self.findStatic == 0) {
                // goto LABEL_475;
            }
            v675 = v675.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            // goto LABEL_475;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v319 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_475;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_475;
            }
            v325 = GetStaticObjectField(Long.class);
            v319[0] = v325;
            v319[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            v328 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            v330 = new Object[3];
            v330[0] = v675;
            v330[1] = "E";
            v330[2] = v328;
            if (InternalUtil.class == 0) {
                // goto LABEL_475;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_475;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_475;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v336 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 3280, v336);
        }
        if (Object.class == 0) {
            // goto LABEL_475;
        }
        v19 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_475;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_475;
        }
        v24 = Long.valueOf();
        v19[0] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        v25 = v13 ^ y5.a;
        v26 = Long.valueOf();
        v19[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_475;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_475;
        }
        v30 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_475;
        }
        // label LABEL_23:
        v677 = 0;
        v681 = 1;
        v683 = 2;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_475;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
        }
        if (y5.class == 0) {
            // goto LABEL_475;
        }
        if (self.D == 0) {
            // goto LABEL_475;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        if (((int)(NativeSupport.raw(3281, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            if (lookup == 0) {
                // goto LABEL_475;
            }
            v38 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            // goto LABEL_475;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v40 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            v40[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_475;
            }
            v40[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            v40[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_475;
            }
            v47 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            // goto LABEL_475;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            if (self.findStatic == 0) {
                // goto LABEL_475;
            }
            v682 = v38.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (Integer.class == 0) {
                // goto LABEL_475;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_475;
            }
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v55 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            v55[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_475;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_475;
            }
            v55[1] = Long.TYPE;
            v55[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "l";
            v66[2] = v64;
            if (InternalUtil.class == 0) {
                // goto LABEL_475;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_475;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_475;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v72 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 3281, v72);
        }
        if (Object.class == 0) {
            // goto LABEL_475;
        }
        v75 = new Object[3];
        v75[0] = self.D;
        if (Long.class == 0) {
            // goto LABEL_475;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_475;
        }
        v80 = Long.valueOf();
        v75[1] = v80;
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        v81 = Long.valueOf();
        v75[2] = v81;
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_475;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_475;
        }
        v85 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        if (Integer.class == 0) {
            // goto LABEL_475;
        }
        if (self.intValue == 0) {
            // goto LABEL_475;
        }
        v87 = v85.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        if (((int)v681) >= v87) {
            // label LABEL_289:
            if (v25 <= 0) {
            }
            while (1) {
                while (1) {
                    // label LABEL_479:
                    v679 = v677;
                    v676 = v681;
                    if (self == 0) {
                        v605 = env;
                        if (NullPointerException.class == 0) {
                            v338 = NativeSupport.raw(a1);
                            v414 = env;
                            if (NumberFormatException.class == 0) {
                                // goto LABEL_470;
                            }
                            if ((NativeSupport.raw(a1, v338, NumberFormatException.class)) == 0) {
                                // goto LABEL_286;
                            }
                            // label LABEL_537:
                            if (((int)(NativeSupport.raw(3300, v674))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_475;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_475;
                                }
                                v622 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_475;
                                }
                                // goto LABEL_475;
                                if (Class.class == 0) {
                                    // goto LABEL_475;
                                }
                                v624 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_475;
                                }
                                v624[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_475;
                                }
                                v624[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_475;
                                }
                                v624[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_475;
                                }
                                v631 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_475;
                                }
                                // goto LABEL_475;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_475;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_475;
                                }
                                v622.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_475;
                                }
                                // goto LABEL_475;
                                if (Class.class == 0) {
                                    // goto LABEL_475;
                                }
                                v636 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_475;
                                }
                                v639 = env;
                                NativeSupport.raw(a1, v636, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_475;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_475;
                                }
                                v636[1] = Long.TYPE;
                                v636[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_475;
                                }
                                v647 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_475;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_475;
                                }
                                v649 = new Object[3];
                                v649[0] = v622;
                                v649[1] = "E";
                                v649[2] = v647;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_475;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_475;
                                }
                                v674 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_475;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_475;
                                }
                                v674 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_475;
                                }
                                v655 = NewGlobalRef(v674);
                                v674 = sub_46EF4360ED20(a1, 3300, v655);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_475;
                            }
                            v610 = new Object[3];
                            v610[0] = v338;
                            if (Long.class == 0) {
                                // goto LABEL_475;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_475;
                            }
                            v616 = Long.valueOf();
                            v610[1] = v616;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_475;
                            }
                            v617 = Long.valueOf();
                            v610[2] = v617;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_475;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_475;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_475;
                            }
                            v427 = InternalUtil.invokeSpread();
                            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                                // goto LABEL_475;
                            }
                            if (v427 != 0) {
                                // goto LABEL_356;
                            }
                            // label LABEL_472:
                            // label LABEL_473:
                            // label LABEL_474:
                            // goto LABEL_475;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                    }
                    if (y5.class == 0) {
                        // goto LABEL_534;
                    }
                    v551 = env;
                    if (self.D == 0) {
                        // goto LABEL_579;
                    }
                    v552 = NativeSupport.raw(a1, self, self.D);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_534;
                    }
                    if (((int)(NativeSupport.raw(3297, v674))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_534;
                        }
                        if (lookup == 0) {
                            // goto LABEL_534;
                        }
                        v554 = Object.lookup();
                        // goto LABEL_534;
                        v556 = env;
                        if (Class.class == 0) {
                            // goto LABEL_578;
                        }
                        v557 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v556 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_578;
                        }
                        NativeSupport.raw(a1, v557, 0, MethodHandles.Lookup.class);
                        v556 = env;
                        if (String.class == 0) {
                            // goto LABEL_578;
                        }
                        NativeSupport.raw(a1, v557, 1, String.class);
                        v556 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_578;
                        }
                        NativeSupport.raw(a1, v557, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_534;
                        }
                        v564 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                        // goto LABEL_534;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_534;
                        }
                        v566 = env;
                        if (self.findStatic == 0) {
                            v606 = NativeSupport.raw(a1);
                            // goto LABEL_535;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v683 = v554.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_534;
                        }
                        v551 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_579;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v556 = env;
                        // label LABEL_578:
                        v606 = NativeSupport.raw(a1);
                        // goto LABEL_535;
                        NativeSupport.raw(a1, v572, 0, v573);
                        if (Long.class == 0) {
                            // goto LABEL_534;
                        }
                        v551 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_579:
                            v606 = NativeSupport.raw(a1);
                            // goto LABEL_535;
                        }
                        v578 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v572[1] = v578;
                        v572[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_534;
                        }
                        v581 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                        v556 = env;
                        if (Object.class == 0) {
                            // goto LABEL_578;
                        }
                        v583 = NativeSupport.raw(a1, 3, Object.class, 0, v572, v564);
                        v583[0] = v554;
                        v583[1] = "l";
                        v583[2] = v581;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_534;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_534;
                        }
                        v674 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_534;
                        }
                        v674 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                        v589 = NewGlobalRef(v674);
                        v674 = sub_46EF4360ED20(a1, 3297, v589);
                    }
                    v556 = env;
                    if (Object.class == 0) {
                        // goto LABEL_578;
                    }
                    v591 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v591[0] = v552;
                    if (Long.class == 0) {
                        // goto LABEL_534;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_534;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_534;
                    }
                    v596 = Long.valueOf();
                    v591[1] = v596;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_534;
                    }
                    v597 = Long.valueOf();
                    v591[2] = v597;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_534;
                    }
                    // label LABEL_534:
                    v606 = NativeSupport.exceptionOccurred();
                    // label LABEL_535:
                    v608 = env;
                    if (NumberFormatException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_286;
                    }
                    if ((NativeSupport.raw(a1, v606, NumberFormatException.class)) == 0) {
                        // goto LABEL_286;
                    }
                    // goto LABEL_537;
                    if (Long.TYPE < v603) {
                        break;
                    }
                    // label LABEL_527:
                    if (v25 > 0) {
                        // goto LABEL_475;
                    }
                    // label LABEL_528:
                    v343 = v679 + 1;
                    if (((int)(v679 + 1)) < 0x100) {
                        // goto LABEL_478;
                    }
                    // label LABEL_530:
                }
                // label LABEL_413:
                v677 = v679;
                v681 = Long.TYPE;
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_475;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                }
                if (y5.class == 0) {
                    // goto LABEL_475;
                }
                if (self.D == 0) {
                    // goto LABEL_475;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (y5.e == 0) {
                    // goto LABEL_475;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (((int)(NativeSupport.raw(3301, v674))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_475;
                    }
                    if (lookup == 0) {
                        // goto LABEL_475;
                    }
                    v486 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    // goto LABEL_475;
                    if (Class.class == 0) {
                        // goto LABEL_475;
                    }
                    v488 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_475;
                    }
                    v488[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_475;
                    }
                    v488[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_475;
                    }
                    v488[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_475;
                    }
                    v495 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_475;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_475;
                    }
                    v682 = v486.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_475;
                    }
                    if (Void.TYPE == 0) {
                        // goto LABEL_475;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_475;
                    }
                    v503 = new Class[5];
                    if (Object.class == 0) {
                        // goto LABEL_475;
                    }
                    v503[0] = Object.class;
                    if (Integer.class == 0) {
                        // goto LABEL_475;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_475;
                    }
                    v503[1] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_475;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_475;
                    }
                    v503[2] = Long.TYPE;
                    v503[3] = Long.TYPE;
                    v503[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_475;
                    }
                    v518 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_475;
                    }
                    v520 = new Object[3];
                    v520[0] = v486;
                    v520[1] = "l";
                    v520[2] = v518;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_475;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_475;
                    }
                    v674 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_475;
                    }
                    v674 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    v526 = NewGlobalRef(v674);
                    v674 = sub_46EF4360ED20(a1, 3301, v526);
                }
                if (Object.class == 0) {
                    // goto LABEL_475;
                }
                v528 = new Object[5];
                v528[0] = self.D;
                if (Integer.class == 0) {
                    // goto LABEL_475;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_475;
                }
                v532 = Integer.valueOf();
                v528[1] = v532;
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (Long.class == 0) {
                    // goto LABEL_475;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_475;
                }
                v537 = Long.valueOf();
                v528[2] = v537;
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                v539 = Long.valueOf();
                v528[3] = v539;
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                v540 = Long.valueOf();
                v528[4] = v540;
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_475;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_475;
                }
                InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                v8 = (int)v681;
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                // label LABEL_465:
                v545 = v8 + 1;
                if (v30 == 0) {
                    // goto LABEL_527;
                }
                v343 = v677 + 1;
                if (((int)(v677 + 1)) >= 0x100) {
                    // goto LABEL_530;
                }
                // label LABEL_478:
            }
        }
        if (self.D == 0) {
            // goto LABEL_479;
        }
        while (1) {
            v682 = v677;
            v679 = v30;
            v680 = v30 - 1;
            if (v25 <= 0) {
                if (self.D == 0) {
                    // goto LABEL_188;
                }
            } else {
                if (self.D == 0) {
                    // goto LABEL_413;
                }
            }
            if (self == 0) {
                v94 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_322;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_280;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_299;
            }
            v94 = env;
            if (self.D == 0) {
                // goto LABEL_322;
            }
            v677 = NativeSupport.raw(a1, self, self.D);
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (((int)(NativeSupport.raw(3287, v674))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_280;
                }
                if (lookup == 0) {
                    // goto LABEL_280;
                }
                v97 = Object.lookup();
                // goto LABEL_280;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_287;
                }
                v100 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                // label LABEL_287:
                v337 = NativeSupport.raw(a1);
                // goto LABEL_281;
                NativeSupport.raw(a1, v100, 2, v103);
                if (methodType == 0) {
                    // goto LABEL_280;
                }
                v107 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_280;
                }
                // goto LABEL_280;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_280;
                }
                v109 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_386;
                }
                v657 = NativeSupport.raw(a1, aBxes);
                v701 = v97.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_280;
                }
                if (Object.class == 0) {
                    // goto LABEL_280;
                }
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_287;
                }
                v115 = NativeSupport.raw(a1, 4, Class.class, 0, v657, v107);
                v115[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_280;
                }
                v119 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_294;
                }
                v120 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v115[1] = v120;
                if (Long.class == 0) {
                    // goto LABEL_280;
                }
                v119 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_294;
                }
                v125 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v115[2] = v125;
                v115[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_280;
                }
                v128 = Object.methodType();
                v130 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_387;
                }
                v132 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
                v132[0] = v97;
                v132[1] = "l";
                v132[2] = v128;
                if (InternalUtil.class == 0) {
                    // goto LABEL_280;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_280;
                }
                v674 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_280;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_280;
                }
                v674 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_280;
                }
                v138 = NewGlobalRef(v674);
                v674 = sub_46EF4360ED20(a1, 3287, v138);
            }
            v140 = env;
            if (Object.class == 0) {
                // goto LABEL_293;
            }
            v142 = NativeSupport.raw(a1, 4, Object.class, 0);
            v142[0] = v677;
            if (Integer.class == 0) {
                // goto LABEL_299;
            }
            if (Integer.class == 0) {
                // goto LABEL_299;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_299;
            }
            v146 = Integer.valueOf();
            v142[1] = v146;
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_299;
            }
            v152 = Long.valueOf();
            v142[2] = v152;
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            v153 = Long.valueOf();
            v142[3] = v153;
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_299;
            }
            v157 = InternalUtil.invokeSpread();
            v159 = env;
            if (NativeSupport.hasException()) {
                v337 = NativeSupport.raw(a1);
                // goto LABEL_281;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_280;
            }
            v94 = env;
            if (mB.class == 0) {
                // goto LABEL_322;
            }
            v161 = NativeSupport.raw(a1, v157, mB.class);
            if (v161 == 0) {
                // goto LABEL_295;
            }
            if (mB.class == 0) {
                // goto LABEL_299;
            }
            if (self.Q == 0) {
                // goto LABEL_299;
            }
            if (v157 == 0) {
                // goto LABEL_296;
            }
            v164 = v157.Q();
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (self == 0) {
                v94 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_322;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_280;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (((int)(NativeSupport.raw(3288, v674))) == 0) {
                break;
            }
            // label LABEL_166:
            v140 = env;
            if (Object.class == 0) {
                // label LABEL_293:
                v349 = NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            v206 = NativeSupport.raw(a1, 4, Object.class, 0);
            v206[0] = self.D;
            if (Integer.class == 0) {
                // goto LABEL_299;
            }
            if (Integer.class == 0) {
                // goto LABEL_299;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_299;
            }
            v210 = Integer.valueOf();
            v206[1] = v210;
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_299;
            }
            v216 = Long.valueOf();
            v206[2] = v216;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v217 = Long.valueOf();
            v206[3] = v217;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_299;
            }
            v221 = InternalUtil.invokeSpread();
            v223 = env;
            if (NativeSupport.hasException()) {
                v349 = NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_299;
            }
            v94 = env;
            if (mB.class == 0) {
                // goto LABEL_322;
            }
            v225 = NativeSupport.raw(a1, v221, mB.class);
            if (v225 == 0) {
                // label LABEL_295:
                // label LABEL_297:
                v94 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_299:
                    v349 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_322:
                    v349 = NativeSupport.raw(a1);
                }
                // label LABEL_300:
                v340 = env;
                if ((NativeSupport.raw(a1, v349, NumberFormatException.class)) == 0) {
                    v380 = env;
                    // goto LABEL_320;
                }
                // label LABEL_302:
                if (((int)(NativeSupport.raw(3290, v674))) != 0) {
                    // goto LABEL_303;
                }
                if (Object.class == 0) {
                    // goto LABEL_317;
                }
                if (lookup == 0) {
                    // goto LABEL_317;
                }
                v379 = Object.lookup();
                // goto LABEL_317;
                v362 = env;
                if (Class.class == 0) {
                    // goto LABEL_342;
                }
                v385 = NativeSupport.raw(a1, 3, Class.class, 0);
                v362 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_342;
                }
                NativeSupport.raw(a1, v385, 0, MethodHandles.Lookup.class);
                v362 = env;
                if (String.class == 0) {
                    // goto LABEL_342;
                }
                NativeSupport.raw(a1, v385, 1, String.class);
                v362 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_342;
                }
                NativeSupport.raw(a1, v385, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_317;
                }
                v392 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_317;
                }
                // goto LABEL_317;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_317;
                }
                v394 = env;
                if (self.findStatic == 0) {
                    v377 = NativeSupport.raw(a1);
                    // goto LABEL_343;
                }
                v662 = NativeSupport.raw(a1, aBxes);
                v379.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_317;
                }
                v399 = env;
                if (Class.class == 0) {
                    // goto LABEL_411;
                }
                v400 = NativeSupport.raw(a1, 3, Class.class, 0, v662, v392);
                v399 = env;
                if (Object.class == 0) {
                    // goto LABEL_411;
                }
                NativeSupport.raw(a1, v400, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_341;
                }
                v405 = env;
                if (Long.TYPE != 0) {
                    v407 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v400[1] = v407;
                    v400[2] = Long.TYPE;
                    // label LABEL_341:
                    // goto LABEL_412;
                    v399 = env;
                    v471 = NativeSupport.raw(a1, 3, Object.class, 0, v400);
                    v471[0] = v379;
                    v471[1] = "E";
                    v471[2] = v411;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_341;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_341;
                    }
                    v674 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_341;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_341;
                    }
                    v674 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_341;
                    }
                    v477 = NewGlobalRef(v674);
                    v674 = sub_46EF4360ED20(a1, 3290, v477);
                    // label LABEL_303:
                    v362 = env;
                    v363 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v363[0] = v349;
                    v369 = Long.valueOf();
                    v363[1] = v369;
                    v370 = Long.valueOf();
                    v363[2] = v370;
                    v374 = InternalUtil.invokeSpread();
                    v376 = env;
                    if (NativeSupport.hasException()) {
                        v377 = NativeSupport.raw(a1);
                        // goto LABEL_343;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v374 != 0) {
                            Throw(v374);
                            // goto LABEL_317;
                        }
                        v469 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_317;
                        v377 = NativeSupport.raw(a1);
                        // label LABEL_343:
                        v414 = env;
                        if (NumberFormatException.class != 0) {
                            if ((NativeSupport.raw(a1, v377, NumberFormatException.class)) != 0) {
                                // goto LABEL_345;
                            }
                        } else {
                            // label LABEL_470:
                            NativeSupport.raw(a1);
                        }
                        // label LABEL_286:
                        Throw(v377);
                        // goto LABEL_475;
                    }
                    // label LABEL_317:
                    v377 = NativeSupport.exceptionOccurred();
                    // goto LABEL_343;
                    // label LABEL_342:
                    v377 = NativeSupport.raw(a1);
                    // goto LABEL_343;
                    // label LABEL_411:
                    v412 = NativeSupport.raw(a1);
                } else {
                    v412 = NativeSupport.raw(a1);
                }
                // label LABEL_412:
                v380 = env;
                // label LABEL_320:
                if ((NativeSupport.raw(a1, v412, NumberFormatException.class)) != 0) {
                    // goto LABEL_345;
                }
                // goto LABEL_286;
                v427 = NativeSupport.exceptionOccurred();
                // label LABEL_356:
                Throw(v427);
                // goto LABEL_475;
                // label LABEL_285:
                NativeSupport.raw(a1);
                // goto LABEL_286;
            }
            if (mB.class == 0) {
                // goto LABEL_299;
            }
            if (self.Q == 0) {
                // goto LABEL_299;
            }
            if (v221 == 0) {
                // label LABEL_296:
                // goto LABEL_297;
            }
            v227 = v221.Q();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (v164 <= v227) {
                // label LABEL_246:
                if (v25 <= 0) {
                    v8 = 1;
                    // goto LABEL_465;
                }
                v299 = v681 + 1;
                if (v400 == 0) {
                    // goto LABEL_289;
                }
                v300 = v682 + 1;
                if (v300 >= 0x100) {
        }
                v32 = v30 + 1;
                // goto LABEL_23;
            }
            // label LABEL_188:
            if (NumberFormatException.class == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_475;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_475;
            }
            if (self.D == 0) {
                // goto LABEL_475;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (((int)(NativeSupport.raw(3295, v674))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_475;
                }
                if (lookup == 0) {
                    // goto LABEL_475;
                }
                v232 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                // goto LABEL_475;
                if (Class.class == 0) {
                    // goto LABEL_475;
                }
                v234 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_475;
                }
                v234[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_475;
                }
                v234[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_475;
                }
                v234[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_475;
                }
                v241 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                // goto LABEL_475;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_475;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_475;
                }
                v684 = v232.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (Void.class == 0) {
                    // goto LABEL_475;
                }
                if (Void.TYPE == 0) {
                    // goto LABEL_475;
                }
                if (Class.class == 0) {
                    // goto LABEL_475;
                }
                v249 = new Class[5];
                if (Object.class == 0) {
                    // goto LABEL_475;
                }
                v249[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_475;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_475;
                }
                v249[1] = Integer.TYPE;
                v249[2] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_475;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_475;
                }
                v249[3] = Long.TYPE;
                v249[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_475;
                }
                v264 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (Object.class == 0) {
                    // goto LABEL_475;
                }
                v266 = new Object[3];
                v266[0] = v232;
                v266[1] = "l";
                v266[2] = v264;
                if (InternalUtil.class == 0) {
                    // goto LABEL_475;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_475;
                }
                v674 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_475;
                }
                v674 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                v272 = NewGlobalRef(v674);
                v674 = sub_46EF4360ED20(a1, 3295, v272);
            }
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            v274 = new Object[5];
            v274[0] = NumberFormatException.class.D;
            if (Integer.class == 0) {
                // goto LABEL_475;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_475;
            }
            v279 = Integer.valueOf();
            v274[1] = v279;
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v280 = Integer.valueOf();
            v274[2] = v280;
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (Long.class == 0) {
                // goto LABEL_475;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_475;
            }
            v285 = Long.valueOf();
            v274[3] = v285;
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v286 = Long.valueOf();
            v274[4] = v286;
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_475;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_475;
            }
            InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_475;
            }
            if (v400 == 0) {
                v299 = v681 + 1;
                v463 = v681 + 1;
                if (v25 <= 0) {
                    // goto LABEL_528;
                }
                // goto LABEL_289;
            }
            if (((int)v682) >= 0xFF) {
            } else {
                v290 = v682 + 1;
            }
            if (((int)v680) <= 1) {
                // goto LABEL_246;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_280;
        }
        if (lookup == 0) {
            // goto LABEL_280;
        }
        v167 = Object.lookup();
        // goto LABEL_280;
        v99 = env;
        if (Class.class == 0) {
            // goto LABEL_287;
        }
        v169 = NativeSupport.raw(a1, 3, Class.class, 0);
        v99 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
        v99 = env;
        if (String.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v169, 1, String.class);
        v99 = env;
        if (MethodType.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v169, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_280;
        }
        v176 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_280;
        }
        // goto LABEL_280;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_280;
        }
        v109 = env;
        if (self.findStatic == 0) {
            // label LABEL_386:
            v337 = NativeSupport.raw(a1);
            // goto LABEL_281;
        }
        v659 = NativeSupport.raw(a1, aBxes);
        v684 = v167.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_280;
        }
        if (Object.class == 0) {
            // goto LABEL_280;
        }
        v99 = env;
        if (Class.class == 0) {
            // goto LABEL_287;
        }
        v183 = NativeSupport.raw(a1, 4, Class.class, 0, v659, v176);
        v183[0] = Object.class;
        if (Integer.class == 0) {
            // goto LABEL_280;
        }
        v119 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_294;
        }
        v187 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v183[1] = v187;
        if (Long.class == 0) {
            // label LABEL_280:
            v337 = NativeSupport.exceptionOccurred();
            // goto LABEL_281;
        }
        v119 = env;
        if (Long.TYPE == 0) {
            // label LABEL_294:
            v337 = NativeSupport.raw(a1);
            // goto LABEL_281;
        }
        v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v183[2] = v192;
        v183[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_280;
        }
        v195 = MethodType.methodType();
        v130 = env;
        v197 = NativeSupport.raw(a1, 3, Object.class, 0, v183);
        v197[0] = v167;
        v197[1] = "l";
        v197[2] = v195;
        if (InternalUtil.class == 0) {
            // goto LABEL_280;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_280;
        }
        v674 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_280;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_280;
        }
        v674 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_280;
        }
        v203 = NewGlobalRef(v674);
        v674 = sub_46EF4360ED20(a1, 3288, v203);
        // goto LABEL_166;
        // label LABEL_387:
        v337 = NativeSupport.raw(a1);
        // label LABEL_281:
        v340 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_285;
        }
        if ((NativeSupport.raw(a1, v337, NumberFormatException.class)) != 0) {
            // goto LABEL_302;
        }
        if ((v337 instanceof NumberFormatException) == 0) {
            // goto LABEL_286;
        }
        // label LABEL_345:
        if (((int)(NativeSupport.raw(3293, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            if (lookup == 0) {
                // goto LABEL_475;
            }
            v429 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            // goto LABEL_475;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v431 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            v431[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_475;
            }
            v431[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            v431[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_475;
            }
            v438 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            // goto LABEL_475;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            if (self.findStatic == 0) {
                // goto LABEL_475;
            }
            v429.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            // goto LABEL_475;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v443 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            v446 = env;
            NativeSupport.raw(a1, v443, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_475;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_475;
            }
            v443[1] = Long.TYPE;
            v443[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            v454 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            v456 = new Object[3];
            v456[0] = v429;
            v456[1] = "E";
            v456[2] = v454;
            if (InternalUtil.class == 0) {
                // goto LABEL_475;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_475;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_475;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v462 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 3293, v462);
        }
        v416 = new Object[3];
        v416[0] = v337;
        v422 = Long.valueOf();
        v416[1] = v422;
        v423 = Long.valueOf();
        v416[2] = v423;
        v427 = InternalUtil.invokeSpread();
        if (v427 == 0) {
            // goto LABEL_474;
            // goto LABEL_475;
        }
        // goto LABEL_356;
        // label LABEL_475:
        if (0 != 0) {
            PopLocalFrame(0, v8, NumberFormatException.class);
        }
    }

    // native EA: 0x46ef42daf5f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void y(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            long v47;
            long v48;
            long v52;
            long v58;
            long v59;
            long v64;
            long v65;
            long v70;
            long v72;
            long v79;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v106;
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
            long v133;
            long v137;
            long v139;
            long v144;
            long v145;
            long v150;
            long v152;
            long v155;
            long v156;
            long v159;
            long v164;
            long v165;
            long v169;
            long v172;
            long v174;
            long v181;
            long v186;
            long v195;
            long v197;
            long v203;
            long v207;
            long v209;
            long v210;
            long v216;
            long v218;
            long v224;
            long v226;
            long v232;
            long v236;
            long v238;
            long v244;
            long v246;
            long v248;
            long v254;
            long v258;
            long v260;
            long v262;
            long v263;
            long v269;
            long v271;
            long v277;
            long v279;
            long v284;
            long v289;
            long v293;
            long v295;
            long v301;
            int v302;
            long v304;
            long v305;
            long v307;
            long v311;
            long v313;
            long v319;
            long v327;
            long v336;
            long v338;
            long v344;
            long v346;
            long v351;
            long v352;
            long v356;
            int v362;
            int v363;
            long v369;
            long v371;
            long v378;
            long v386;
            long v395;
            long v397;
            long v403;
            long v405;
            long v410;
            long v411;
            long v415;
            long v420;
            long v422;
            long v429;
            long v436;
            long v448;
            long v449;
            long v455;
            long v457;
            long v461;
            long v466;
            long v467;
            long v471;
            long v476;
            int v481;
            long v486;
            long v488;
            long v495;
            long v500;
            long v509;
            long v511;
            long v520;
            long v522;
            long v529;
            long v534;
            long v544;
            long v546;
            long v552;
            long v554;
            long v559;
            long v560;
            long v564;
            long v570;
            long v583;
            long v584;
            long v585;
            long v586;
            long v588;
            long v589;
            long v590;
            long v593;
            long v605;

        v586 = 0;
        if (arg0 == 0) {
            // goto LABEL_155;
        }
        if (arg0.length <= 0) {
            // goto LABEL_156;
        }
        if (Long.class == 0) {
            // goto LABEL_158;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_156;
        }
        if (Long.class == 0) {
            // goto LABEL_158;
        }
        if (self.longValue == 0) {
            // goto LABEL_158;
        }
        if (arg0[0] == 0) {
            // goto LABEL_155;
        }
        v585 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        if (y5.class == 0) {
            // goto LABEL_158;
        }
        if (y5.a == 0) {
            // goto LABEL_158;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        v15 = y5.a ^ v585;
        if (((int)(NativeSupport.raw(3289, v583))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            if (lookup == 0) {
                // goto LABEL_158;
            }
            v70 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_158;
            if (Class.class == 0) {
                // goto LABEL_158;
            }
            v72 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            v72[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_158;
            }
            v72[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_158;
            }
            v72[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_158;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            if (self.findStatic == 0) {
                // goto LABEL_158;
            }
            v590 = v70.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_158;
            if (Class.class == 0) {
                // goto LABEL_158;
            }
            v84 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_158;
            }
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_158;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            v95 = new Object[3];
            v95[0] = v70;
            v95[1] = "E";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_158;
            }
            v583 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_158;
            }
            v583 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v101 = NewGlobalRef(v583);
            v583 = sub_46EF4360ED20(a1, 3289, v101);
        }
        if (Object.class == 0) {
            // goto LABEL_158;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_158;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_158;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_158;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_158;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        if (self == 0) {
            v104 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_99;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
        }
        if (y5.class == 0) {
            // goto LABEL_89;
        }
        if (self.P == 0) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        if (self == 0) {
            v104 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_99:
                v102 = NativeSupport.raw(a1);
                // goto LABEL_100;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
        }
        if (self.D == 0) {
            // label LABEL_89:
            v102 = NativeSupport.exceptionOccurred();
            // label LABEL_100:
            v111 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_499;
            }
            if ((NativeSupport.raw(a1, v102, NumberFormatException.class)) == 0) {
                // goto LABEL_247;
            }
            // label LABEL_102:
            if (((int)(NativeSupport.raw(3294, v583))) != 0) {
                // goto LABEL_103;
            }
            // label LABEL_119:
            v128 = NativeSupport.exceptionOccurred();
            // label LABEL_140:
            v111 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_499;
            }
            if ((NativeSupport.raw(a1, v128, NumberFormatException.class)) == 0) {
                // goto LABEL_247;
            }
            // label LABEL_143:
            if (((int)(NativeSupport.raw(3298, v583))) != 0) {
                // label LABEL_144:
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                v159 = new Object[3];
                v159[0] = v128;
                if (Long.class == 0) {
                    // goto LABEL_158;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_158;
                }
                v164 = Long.valueOf();
                v159[1] = v164;
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                v165 = Long.valueOf();
                v159[2] = v165;
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_158;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_158;
                }
                v169 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (v169 != 0) {
                    Throw();
                    // goto LABEL_158;
                }
                // label LABEL_155:
                // goto LABEL_156;
            }
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            if (lookup == 0) {
                // goto LABEL_158;
            }
            v172 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_158;
            if (Class.class == 0) {
                // goto LABEL_158;
            }
            v174 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            v174[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_158;
            }
            v174[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_158;
            }
            v174[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_158;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_158;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            if (self.findStatic == 0) {
                // goto LABEL_158;
            }
            v172.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_158;
            if (Class.class == 0) {
                // goto LABEL_158;
            }
            v186 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            v186[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_158;
            }
            v186[1] = Long.TYPE;
            v186[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_158;
            }
            v195 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            v197 = new Object[3];
            v197[0] = v172;
            v197[1] = "E";
            v197[2] = v195;
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_158;
            }
            v583 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_158;
            }
            v583 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v203 = NewGlobalRef(v583);
            // label LABEL_189:
            v583 = sub_46EF4360ED20(a1, 3298, v203);
            // goto LABEL_144;
            v113 = env;
            if (Class.class == 0) {
                // goto LABEL_139;
            }
            v130 = NativeSupport.raw(a1, 3, Class.class, 0);
            v113 = env;
            // label LABEL_139:
            v128 = NativeSupport.raw(a1);
            // goto LABEL_140;
            NativeSupport.raw(a1, v130, 2, v133);
            if (methodType == 0) {
                // goto LABEL_119;
            }
            v137 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            // goto LABEL_119;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_119;
            }
            v139 = env;
            if (self.findStatic == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_140;
            }
            v570 = NativeSupport.raw(a1, aBxes);
            v127.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (NumberFormatException.class == 0) {
                v106 = NativeSupport.exceptionOccurred();
                // label LABEL_247:
                Throw(v106);
                // goto LABEL_158;
            }
            v144 = env;
            v145 = NativeSupport.raw(a1, 3, Class.class, 0, v570, v137, MethodHandles.Lookup.class);
            v144 = env;
            NativeSupport.raw(a1, v145, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            v150 = env;
            if (Long.TYPE == 0) {
                v156 = NativeSupport.raw(a1);
                // goto LABEL_236;
            }
            v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v145[1] = v152;
            v145[2] = Long.TYPE;
            // label LABEL_138:
            // label LABEL_236:
            if ((v156 instanceof NumberFormatException) == 0) {
                Throw(v156);
                // goto LABEL_158;
            }
            // goto LABEL_143;
            v144 = env;
            v248 = NativeSupport.raw(a1, 3, Object.class, 0, v145);
            v248[0] = v127;
            v248[1] = "E";
            v248[2] = v155;
            v583 = InternalUtil.invokeMethodHandle();
            v583 = InternalUtil.spreadOf();
            v254 = NewGlobalRef(v583);
            v583 = sub_46EF4360ED20(a1, 3294, v254);
            // label LABEL_103:
            v113 = env;
            v114 = NativeSupport.raw(a1, 3, Object.class, 0);
            v114[0] = v156;
            v120 = Long.valueOf();
            v114[1] = v120;
            v121 = Long.valueOf();
            v114[2] = v121;
            v125 = InternalUtil.invokeSpread();
            if (v125 != 0) {
                Throw();
            } else {
                v246 = env;
                if (NullPointerException.class == 0) {
                    v128 = NativeSupport.raw(a1);
                    // goto LABEL_140;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_119;
            // goto LABEL_139;
            // goto LABEL_138;
            v156 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        v585 = 0x54DF08F9535A0BD0.D;
        if (NativeSupport.hasException()) {
            // label LABEL_92:
            v105 = NativeSupport.exceptionOccurred();
            // label LABEL_93:
            v108 = env;
            if (NumberFormatException.class == 0) {
                // label LABEL_246:
                NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            if ((NativeSupport.raw(a1, v105, NumberFormatException.class)) == 0) {
                // goto LABEL_247;
            }
            // goto LABEL_102;
        }
        if (((int)(NativeSupport.raw(3291, v583))) != 0) {
            // goto LABEL_30;
        }
        if (Object.class == 0) {
            // goto LABEL_92;
        }
        if (lookup == 0) {
            // goto LABEL_92;
        }
        v207 = Object.lookup();
        // goto LABEL_92;
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_220;
        }
        v210 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_220;
        }
        NativeSupport.raw(a1, v210, 0, MethodHandles.Lookup.class);
        v209 = env;
        if (String.class == 0) {
            // goto LABEL_220;
        }
        NativeSupport.raw(a1, v210, 1, String.class);
        v209 = env;
        if (MethodType.class == 0) {
            // goto LABEL_220;
        }
        NativeSupport.raw(a1, v210, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_92;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        // goto LABEL_92;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_92;
        }
        v218 = env;
        if (self.findStatic == 0) {
            v105 = NativeSupport.raw(a1);
            // goto LABEL_93;
        }
        NativeSupport.raw(a1, aBxes);
        v207.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        if (Integer.class == 0) {
            // goto LABEL_92;
        }
        v224 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_248;
        }
        v593 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_220;
        }
        v226 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        if (Object.class == 0) {
            // goto LABEL_220;
        }
        NativeSupport.raw(a1, v226, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_92;
        }
        v224 = env;
        if (Long.TYPE == 0) {
            // label LABEL_248:
            v105 = NativeSupport.raw(a1);
            // goto LABEL_93;
        }
        v232 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v226[1] = v232;
        v226[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_92;
        }
        v236 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        v209 = env;
        if (Object.class == 0) {
            // label LABEL_220:
            v105 = NativeSupport.raw(a1);
            // goto LABEL_93;
        }
        v238 = NativeSupport.raw(a1, 3, Object.class, 0, v226, v216);
        v238[0] = v207;
        v238[1] = "l";
        v238[2] = v236;
        if (InternalUtil.class == 0) {
            // goto LABEL_92;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_92;
        }
        v583 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_92;
        }
        v583 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        v244 = NewGlobalRef(v583);
        v583 = sub_46EF4360ED20(a1, 3291, v244);
        // label LABEL_30:
        v32 = env;
        if (Object.class == 0) {
            v102 = NativeSupport.raw(a1);
            // goto LABEL_100;
        }
        v33 = NativeSupport.raw(a1, 3, Object.class, 0);
        v33[0] = v585;
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v39 = Long.valueOf();
        v33[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        v40 = Long.valueOf();
        v33[2] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        if (Integer.class == 0) {
            // goto LABEL_89;
        }
        if (self.intValue == 0) {
            // goto LABEL_89;
        }
        v585 = v44.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        if (v27 != 0) {
            v585 = ((int)v585) >= 3;
        }
        if (((int)(NativeSupport.raw(3299, v583))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_242;
            }
            if (lookup == 0) {
                // goto LABEL_242;
            }
            v258 = Object.lookup();
            // goto LABEL_242;
            v262 = env;
            v263 = NativeSupport.raw(a1, 3, Class.class, 0);
            v262 = env;
            NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
            v262 = env;
            NativeSupport.raw(a1, v263, 1, String.class);
            v262 = env;
            NativeSupport.raw(a1, v263, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_242;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            // goto LABEL_242;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_242;
            }
            v271 = env;
            if (self.findStatic == 0) {
                v65 = NativeSupport.raw(a1);
                // goto LABEL_243;
            }
            NativeSupport.raw(a1, aBxes);
            v258.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            if (Void.class == 0) {
                // goto LABEL_242;
            }
            v277 = env;
            if (Void.TYPE == 0) {
                // label LABEL_501:
                v65 = NativeSupport.raw(a1);
                // label LABEL_243:
                v108 = env;
                if ((NativeSupport.raw(a1, v65, NumberFormatException.class)) == 0) {
                    // goto LABEL_247;
                }
                // goto LABEL_470;
                // goto LABEL_246;
            }
            v593 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v262 = env;
            v279 = NativeSupport.raw(a1, 4, Class.class, 0);
            v262 = env;
            NativeSupport.raw(a1, v279, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_242;
            }
            v277 = env;
            v284 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v279[1] = v284;
            if (Long.class == 0) {
                // goto LABEL_242;
            }
            v277 = env;
            v289 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v279[2] = v289;
            v279[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_242;
            }
            v293 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            v262 = env;
            v295 = NativeSupport.raw(a1, 3, Object.class, 0, v279, v269);
            v295[0] = v258;
            v295[1] = "l";
            v295[2] = v293;
            if (InternalUtil.class == 0) {
                // goto LABEL_242;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_242;
            }
            v583 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_242;
            }
            v583 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            v301 = NewGlobalRef(v583);
            v583 = sub_46EF4360ED20(a1, 3299, v301);
            // goto LABEL_46;
            // goto LABEL_278;
            // goto LABEL_501;
            // label LABEL_278:
            v65 = NativeSupport.raw(a1);
            // goto LABEL_243;
        }
        // label LABEL_46:
        v47 = env;
        if (Object.class == 0) {
            v260 = NativeSupport.raw(a1);
            // goto LABEL_468;
        }
        v48 = NativeSupport.raw(a1, 4, Object.class, 0);
        v48[0] = v125;
        if (Boolean.class == 0) {
            // goto LABEL_467;
        }
        if (Boolean.class == 0) {
            // goto LABEL_467;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_467;
        }
        v52 = Boolean.valueOf();
        v48[1] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_242;
        }
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_467;
        }
        v58 = Long.valueOf();
        v48[2] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_242;
        }
        v59 = Long.valueOf();
        v48[3] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_242;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_467;
        }
        InternalUtil.invokeSpread();
        v64 = env;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.raw(a1);
            // goto LABEL_243;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_242;
        }
        if (v27 == 0) {
            // goto LABEL_158;
        }
        if (v15 >= 0) {
            v302 = -(v15 != 0);
        }
        v585 = v302;
        if (v15 < 0) {
            // goto LABEL_551;
        }
        if (self == 0) {
            v304 = env;
            if (NullPointerException.class == 0) {
                v260 = NativeSupport.raw(a1);
                // label LABEL_468:
                v111 = env;
                if ((NativeSupport.raw(a1, v260, NumberFormatException.class)) == 0) {
                    // goto LABEL_247;
                }
                // label LABEL_470:
                if (((int)(NativeSupport.raw(3303, v583))) != 0) {
                    // goto LABEL_144;
                }
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                if (lookup == 0) {
                    // goto LABEL_158;
                }
                v486 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                // goto LABEL_158;
                if (Class.class == 0) {
                    // goto LABEL_158;
                }
                v488 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_158;
                }
                v488[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_158;
                }
                v488[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_158;
                }
                v488[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_158;
                }
                v495 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                // goto LABEL_158;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_158;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_158;
                }
                v486.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                // goto LABEL_158;
                if (Class.class == 0) {
                    // goto LABEL_158;
                }
                v500 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                v500[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_158;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_158;
                }
                v500[1] = Long.TYPE;
                v500[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_158;
                }
                v509 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                v511 = new Object[3];
                v511[0] = v486;
                v511[1] = "E";
                v511[2] = v509;
                if (InternalUtil.class == 0) {
                    // goto LABEL_158;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_158;
                }
                v583 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_158;
                }
                v583 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                v203 = NewGlobalRef(v583);
                // goto LABEL_189;
                // label LABEL_499:
                NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_242:
                v65 = NativeSupport.exceptionOccurred();
                // goto LABEL_243;
            }
        }
        // label LABEL_467:
        v260 = NativeSupport.exceptionOccurred();
        // goto LABEL_468;
        v584 = NativeSupport.getField(v260, v305);
        if (NativeSupport.hasException()) {
            // goto LABEL_242;
        }
        if (v584 == 0) {
            // label LABEL_550:
            // label LABEL_551:
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_158;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
            }
            if (y5.class == 0) {
                // goto LABEL_158;
            }
            if (self.n == 0) {
                // goto LABEL_158;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (Runnable.class == 0) {
                // goto LABEL_158;
            }
            if (self.run == 0) {
                // goto LABEL_158;
            }
            if (self.n != 0) {
                self.n.run();
                // goto LABEL_158;
            }
            // goto LABEL_561;
        }
        v307 = new ArrayList();
        if (v307 != 0) {
            if (((int)(NativeSupport.raw(3304, v583))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                if (lookup == 0) {
                    // goto LABEL_158;
                }
                v311 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                // goto LABEL_158;
                if (Class.class == 0) {
                    // goto LABEL_158;
                }
                v313 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_158;
                }
                v313[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_158;
                }
                v313[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_158;
                }
                v313[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_158;
                }
                v319 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                // goto LABEL_158;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_158;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_158;
                }
                v590 = v311.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (Integer.class == 0) {
                    // goto LABEL_158;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_158;
                }
                if (Class.class == 0) {
                    // goto LABEL_158;
                }
                v327 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                v327[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_158;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_158;
                }
                v327[1] = Long.TYPE;
                v327[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_158;
                }
                v336 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                v338 = new Object[3];
                v338[0] = v311;
                v338[1] = "l";
                v338[2] = v336;
                if (InternalUtil.class == 0) {
                    // goto LABEL_158;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_158;
                }
                v583 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_158;
                }
                v583 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                v344 = NewGlobalRef(v583);
                v583 = sub_46EF4360ED20(a1, 3304, v344);
            }
            v346 = new Object[3];
            v346[0] = self.D;
            v351 = Long.valueOf();
            v346[1] = v351;
            v352 = Long.valueOf();
            v346[2] = v352;
            v356 = InternalUtil.invokeSpread();
            v586 = v356.intValue();
            if (v307 != 0) {
                super.<init>(v586);
                v362 = -(v15 != 1);
                if (((long)v15) >= 2) {
                }
                while (1) {
                    v584 = 0;
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                    }
                    if (y5.class == 0) {
                        break;
                    }
                    if (self.D == 0) {
                        break;
                    }
                    v585 = GetObjectField(self);
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (((int)(NativeSupport.raw(3305, v583))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_158;
                        }
                        if (lookup == 0) {
                            // goto LABEL_158;
                        }
                        v369 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        // goto LABEL_158;
                        if (Class.class == 0) {
                            // goto LABEL_158;
                        }
                        v371 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_158;
                        }
                        v371[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_158;
                        }
                        v371[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_158;
                        }
                        v371[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_158;
                        }
                        v378 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        // goto LABEL_158;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_158;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_158;
                        }
                        v605 = v369.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_158;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_158;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_158;
                        }
                        v386 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_158;
                        }
                        v386[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_158;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_158;
                        }
                        v386[1] = Long.TYPE;
                        v386[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_158;
                        }
                        v395 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_158;
                        }
                        v397 = new Object[3];
                        v397[0] = v369;
                        v397[1] = "l";
                        v397[2] = v395;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_158;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_158;
                        }
                        v583 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_158;
                        }
                        v583 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        v403 = NewGlobalRef(v583);
                        v583 = sub_46EF4360ED20(a1, 3305, v403);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_158;
                    }
                    v405 = new Object[3];
                    v405[0] = v585;
                    if (Long.class == 0) {
                        // goto LABEL_158;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_158;
                    }
                    v410 = Long.valueOf();
                    v405[1] = v410;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_158;
                    }
                    v411 = Long.valueOf();
                    v405[2] = v411;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_158;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_158;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_158;
                    }
                    v415 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_158;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_158;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_158;
                    }
                    v585 = v415.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_158;
                    }
                    if (((int)v584) >= ((int)v585)) {
                        // goto LABEL_504;
                    }
                    v585 = __PAIR64__((int)(v15 >>> 32), 1);
                    if (((long)v15) >= 2) {
                        if (v27 == 0) {
                            // goto LABEL_506;
                        }
                        if (self == 0) {
                            if (NullPointerException.class == 0) {
                                // goto LABEL_158;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        v585 = 0;
                        if (((int)(NativeSupport.raw(3306, v583))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_158;
                            }
                            if (lookup == 0) {
                                // goto LABEL_158;
                            }
                            v420 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            // goto LABEL_158;
                            if (Class.class == 0) {
                                // goto LABEL_158;
                            }
                            v422 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_158;
                            }
                            v422[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_158;
                            }
                            v422[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_158;
                            }
                            v422[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_158;
                            }
                            v429 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            // goto LABEL_158;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_158;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_158;
                            }
                            v420.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_158;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_158;
                            }
                            v436 = new Class[4];
                            v436[0] = Object.class;
                            if (Integer.class == 0) {
                                // goto LABEL_158;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_158;
                            }
                            v436[1] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_158;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_158;
                            }
                            v436[2] = Long.TYPE;
                            v436[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_158;
                            }
                            v448 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            v449 = new Object[3];
                            v449[0] = v420;
                            v449[1] = "l";
                            v449[2] = v448;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_158;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_158;
                            }
                            v583 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_158;
                            }
                            v583 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            v455 = NewGlobalRef(v583);
                            v583 = sub_46EF4360ED20(a1, 3306, v455);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_158;
                        }
                        v457 = new Object[4];
                        v457[0] = self.D;
                        if (Integer.class == 0) {
                            // goto LABEL_158;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_158;
                        }
                        v461 = Integer.valueOf();
                        v457[1] = v461;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_158;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_158;
                        }
                        v466 = Long.valueOf();
                        v457[2] = v466;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        v467 = Long.valueOf();
                        v457[3] = v467;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_158;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_158;
                        }
                        v471 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                    }
                    if (mB.class == 0) {
                        // goto LABEL_158;
                    }
                    if ((v471 instanceof mB) == 0) {
                        // goto LABEL_156;
                    }
                    if (Q2.class == 0) {
                        // goto LABEL_158;
                    }
                    v476 = new Q2();
                    if (v476 == 0) {
                        // goto LABEL_158;
                    }
                    if (mB.class == 0) {
                        // goto LABEL_158;
                    }
                    if (self.Q == 0) {
                        // goto LABEL_158;
                    }
                    if (v471 == 0) {
                        // goto LABEL_561;
                    }
                    v588 = v471.Q();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_158;
                    }
                    if (self.k == 0) {
                        // goto LABEL_158;
                    }
                    if (v471 == 0) {
                        // goto LABEL_561;
                    }
                    v589 = v471.k();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_158;
                    }
                    if (self. >= init>) {
                        // goto LABEL_158;
                    }
                    if (v476 == 0) {
                        // goto LABEL_561;
                    }
                    super.<init>(v588);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_158;
                    }
                    if (List.class == 0) {
                        // goto LABEL_158;
                    }
                    if (self.add == 0) {
                        // goto LABEL_158;
                    }
                    if (v307 == 0) {
                        // goto LABEL_561;
                    }
                    v585 = v307.add(v476);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_158;
                    }
                    if (v27 == 0) {
                        // label LABEL_504:
                        v584 = (int)(((int)(v15 >>> 32)) >>> 32);
                        v584 = v15 != 0;
                        if (v15 == 0) {
                            // goto LABEL_158;
                        }
                        // label LABEL_506:
                        if (self == 0) {
                            if (NullPointerException.class == 0) {
                                // goto LABEL_158;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                        }
                        if (y5.class == 0) {
                            // goto LABEL_158;
                        }
                        if (self.Q == 0) {
                            // goto LABEL_158;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        if (((int)(NativeSupport.raw(3307, v583))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_158;
                            }
                            if (lookup == 0) {
                                // goto LABEL_158;
                            }
                            v520 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            // goto LABEL_158;
                            if (Class.class == 0) {
                                // goto LABEL_158;
                            }
                            v522 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_158;
                            }
                            v522[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_158;
                            }
                            v522[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_158;
                            }
                            v522[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_158;
                            }
                            v529 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            // goto LABEL_158;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_158;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_158;
                            }
                            v520.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            // goto LABEL_158;
                            if (Class.class == 0) {
                                // goto LABEL_158;
                            }
                            v534 = new Class[4];
                            if (Object.class == 0) {
                                // goto LABEL_158;
                            }
                            v534[0] = Object.class;
                            v534[1] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_158;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_158;
                            }
                            v534[2] = Long.TYPE;
                            v534[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_158;
                            }
                            v544 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_158;
                            }
                            v546 = new Object[3];
                            v546[0] = v520;
                            v546[1] = "l";
                            v546[2] = v544;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_158;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_158;
                            }
                            v583 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_158;
                            }
                            v583 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_158;
                            }
                            v552 = NewGlobalRef(v583);
                            v583 = sub_46EF4360ED20(a1, 3307, v552);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_158;
                        }
                        v554 = new Object[4];
                        v554[0] = self.Q;
                        v554[1] = v307;
                        if (Long.class == 0) {
                            // goto LABEL_158;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_158;
                        }
                        v559 = Long.valueOf();
                        v554[2] = v559;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        v560 = Long.valueOf();
                        v554[3] = v560;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_158;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_158;
                        }
                        v564 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_158;
                        }
                        // goto LABEL_550;
                    }
                    if (0 >= 0xFF) {
                    } else {
                        v481 = 0 + 1;
                    }
                    v363 = 0 + 1;
                }
                // goto LABEL_158;
            }
            // label LABEL_561:
            // label LABEL_156:
        }
        // label LABEL_158:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42db6230  ((Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;)
    // lift confidence: high
    private static NumberFormatException a(NumberFormatException arg0) {
        return arg0;
    }

    // native EA: 0x46ef42db6240  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef42db69d0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x20F8;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (y5.c == 0) {
            // goto LABEL_206;
        }
        v158 = y5.c.get(v9);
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
        if (y5.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= y5.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(y5.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(y5.b, v40, 2);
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
        if (y5.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = y5.d.get(v158);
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
            if (((int)(NativeSupport.raw(3292, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 3292, v119);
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
            if (((int)(NativeSupport.raw(3296, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 3296, v125);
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
                        if (((int)(NativeSupport.raw(3302, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x350079002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 3302, v155);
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
            if (y5.class == 0) {
                // goto LABEL_185;
            }
            if (y5.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (y5.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, y5.class, y5.d);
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
        if (y5.c == 0) {
            // goto LABEL_206;
        }
        v158 = y5.c.putIfAbsent(v9);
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

    // native EA: 0x46ef42db8cb0  ((IJIIJ)I)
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

    // native EA: 0x46ef42db8db0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = y5.a(v73);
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

    // native EA: 0x46ef42db99b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (y5.class == 0) {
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
        if (((int)(NativeSupport.raw(3308, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 3308, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(3309, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 3309, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(3311, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 3311, v86);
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

    // native EA: 0x46ef42dbac20  ((JJ)I)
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
        if (y5.class == 0) {
            // goto LABEL_138;
        }
        if (y5.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (y5.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= y5.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (y5.h[0] != 0) {
            // goto LABEL_7;
        }
        if (y5.class == 0) {
            // goto LABEL_138;
        }
        if (y5.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (y5.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= y5.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((y5.f[0] != 0) && ((y5.f[0] instanceof String) != 0)) {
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
                    v62 = ((-30) + ((v5 >> 35) & 0x7F)) + ((((-30) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = y5.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (y5.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = y5.f[0].toCharArray();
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
                        if (y5.class == 0) {
                            break;
                        }
                        if (y5.h == 0) {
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
                        if (y5.h == 0) {
                            // goto LABEL_135;
                        }
                        y5.h[(int)v6] = v50;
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

    // native EA: 0x46ef42dbbae0  (()V)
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
            long v83;
            long v85;
            long v87;
            long v89;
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
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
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
            Object[] v387 = new Object[3];
            Object[] v390 = new Object[4];
            Object[] v393 = new Object[3];
            Object[] v395 = new Object[3];
            Object[] v397 = new Object[3];
            Object[] v399 = new Object[4];
            Object[] v401 = new Object[4];
            Object[] v403 = new Object[5];
            Object[] v406 = new Object[7];
            Object[] v409 = new Object[6];
            Object[] v411 = new Object[6];
            Object[] v413 = new Object[6];
            Object[] v415 = new Object[5];
            Object[] v427 = new Object[8];
            Object[] v430 = new Object[8];
            Object[] v443 = new Object[8];
            Object[] v446 = new Object[8];
            Object[] v459 = new Object[8];
            Object[] v462 = new Object[8];
            Object[] v465 = new Object[8];
            Object[] v478 = new Object[8];
            Object[] v481 = new Object[4];
            Object[] v482 = new Object[4];
            Object[] v483 = new Object[4];
            Object[] v484 = new Object[7];
            Object[] v486 = new Object[8];
            Object[] v488 = new Object[8];
            Object[] v490 = new Object[6];
            Object[] v491 = new Object[6];
            Object[] v492 = new Object[6];
            Object[] v493 = new Object[6];
            Object[] v494 = new Object[6];
            Object[] v495 = new Object[6];
            Object[] v496 = new Object[6];
            Object[] v497 = new Object[11];
            Object[] v499 = new Object[11];
            Object[] v501 = new Object[11];
            Object[] v503 = new Object[11];

        if (((int)(NativeSupport.raw(3310, v318))) != 0) {
            if (y5.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x16002C0058000D);
            v318 = v38.intern();
            v40 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(env, 3310, v40);
            if (y5.f != 0) {
                // label LABEL_7:
                y5.f[0] = v318;
                y5.f[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(3312, v317))) != 0) {
                    if (y5.h != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v317 = v42.intern();
                    v44 = NewGlobalRef(v317);
                    v317 = sub_46EF4360ED20(env, 3312, v44);
                    if (y5.h != 0) {
                        // label LABEL_17:
                        y5.h[1] = v317;
                        y5.f[2] = Void.TYPE;
                        if (((int)(NativeSupport.raw(3313, v316))) != 0) {
                            if (y5.h != 0) {
                                // goto LABEL_27;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v316 = v45.intern();
                            v47 = NewGlobalRef(v316);
                            v316 = sub_46EF4360ED20(env, 3313, v47);
                            if (y5.h != 0) {
                                // label LABEL_27:
                                y5.h[2] = v316;
                                if (((int)(NativeSupport.raw(3314, v315))) != 0) {
                                } else {
                                    __rdtsc();
                                    v48 = NativeSupport.newString(&0x3F0058007B002C);
                                    v315 = v48.intern();
                                    v50 = NewGlobalRef(v315);
                                    v315 = sub_46EF4360ED20(env, 3314, v50);
                                }
                                y5.f[3] = v315;
                                y5.f[4] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(3315, v314))) != 0) {
                                    if (y5.h != 0) {
                                        // label LABEL_40:
                                        y5.h[4] = v314;
                                        if (((int)(NativeSupport.raw(3316, v313))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v54 = NativeSupport.newString(stack);
                                            v313 = v54.intern();
                                            v56 = NewGlobalRef(v313);
                                            v313 = sub_46EF4360ED20(env, 3316, v56);
                                        }
                                        y5.f[5] = v313;
                                        if (((int)(NativeSupport.raw(3317, v312))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v57 = NativeSupport.newString(&0x7A004E00650030);
                                            v312 = v57.intern();
                                            v59 = NewGlobalRef(v312);
                                            v312 = sub_46EF4360ED20(env, 3317, v59);
                                        }
                                        y5.f[6] = v312;
                                        if (((int)(NativeSupport.raw(3319, v311))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v60 = NativeSupport.newString(stack);
                                            v311 = v60.intern();
                                            v62 = NewGlobalRef(v311);
                                            v311 = sub_46EF4360ED20(env, 3319, v62);
                                        }
                                        y5.f[7] = v311;
                                        if (((int)(NativeSupport.raw(3321, v310))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v63 = NativeSupport.newString(&0x4007800460027);
                                            v310 = v63.intern();
                                            v65 = NewGlobalRef(v310);
                                            v310 = sub_46EF4360ED20(env, 3321, v65);
                                        }
                                        y5.f[8] = v310;
                                        if (((int)(NativeSupport.raw(3322, v309))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v66 = NativeSupport.newString(stack);
                                            v309 = v66.intern();
                                            v68 = NewGlobalRef(v309);
                                            v309 = sub_46EF4360ED20(env, 3322, v68);
                                        }
                                        y5.f[9] = v309;
                                        if (((int)(NativeSupport.raw(3324, v308))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x7F00560071000A);
                                            v308 = v69.intern();
                                            v71 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 3324, v71);
                                        }
                                        y5.f[10] = v308;
                                        if (((int)(NativeSupport.raw(3325, v307))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v72 = NativeSupport.newString(stack);
                                            v307 = v72.intern();
                                            v74 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 3325, v74);
                                        }
                                        y5.f[11] = v307;
                                        y5.f[12] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(3326, v306))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v83 = NativeSupport.newString(stack);
                                            v306 = v83.intern();
                                            v85 = NewGlobalRef(v306);
                                            v306 = sub_46EF4360ED20(env, 3326, v85);
                                        }
                                        if (y5.h != 0) {
                                            y5.h[12] = v306;
                                            if (((int)(NativeSupport.raw(3328, v305))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x4007D000C0065);
                                                v305 = v87.intern();
                                                v89 = NewGlobalRef(v305);
                                                v305 = sub_46EF4360ED20(env, 3328, v89);
                                            }
                                            y5.f[13] = v305;
                                            y5.f[14] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(3330, v304))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v98 = NativeSupport.newString(stack);
                                                v304 = v98.intern();
                                                v100 = NewGlobalRef(v304);
                                                v304 = sub_46EF4360ED20(env, 3330, v100);
                                            }
                                            if (y5.h != 0) {
                                                y5.h[14] = v304;
                                                if (((int)(NativeSupport.raw(3331, v303))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v102 = NativeSupport.newString(&0x4E0058000F0027);
                                                    v303 = v102.intern();
                                                    v104 = NewGlobalRef(v303);
                                                    v303 = sub_46EF4360ED20(env, 3331, v104);
                                                }
                                                y5.f[15] = v303;
                                                if (((int)(NativeSupport.raw(3332, v302))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v106 = NativeSupport.newString(&0x6A003A007D0019);
                                                    v302 = v106.intern();
                                                    v108 = NewGlobalRef(v302);
                                                    v302 = sub_46EF4360ED20(env, 3332, v108);
                                                }
                                                y5.f[16] = v302;
                                                if (((int)(NativeSupport.raw(3334, v301))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(stack);
                                                    v301 = v110.intern();
                                                    v112 = NewGlobalRef(v301);
                                                    v301 = sub_46EF4360ED20(env, 3334, v112);
                                                }
                                                y5.f[17] = v301;
                                                if (((int)(NativeSupport.raw(3338, v300))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v114 = NativeSupport.newString(&0x37001E004F0058);
                                                    v300 = v114.intern();
                                                    v116 = NewGlobalRef(v300);
                                                    v300 = sub_46EF4360ED20(env, 3338, v116);
                                                }
                                                y5.f[18] = v300;
                                                if (((int)(NativeSupport.raw(3339, v299))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v118 = NativeSupport.newString(&0x5F001E001B0012);
                                                    v299 = v118.intern();
                                                    v120 = NewGlobalRef(v299);
                                                    v299 = sub_46EF4360ED20(env, 3339, v120);
                                                }
                                                y5.f[19] = v299;
                                                if (((int)(NativeSupport.raw(3341, v298))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v122 = NativeSupport.newString(&0x1B002700510052);
                                                    v298 = v122.intern();
                                                    v124 = NewGlobalRef(v298);
                                                    v298 = sub_46EF4360ED20(env, 3341, v124);
                                                }
                                                y5.f[20] = v298;
                                                y5.f[21] = Float.TYPE;
                                                if (((int)(NativeSupport.raw(3344, v297))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v133 = NativeSupport.newString(stack);
                                                    v297 = v133.intern();
                                                    v135 = NewGlobalRef(v297);
                                                    v297 = sub_46EF4360ED20(env, 3344, v135);
                                                }
                                                if (y5.h != 0) {
                                                    y5.h[21] = v297;
                                                    if (((int)(NativeSupport.raw(3345, v296))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v137 = NativeSupport.newString(&0x72004900640001);
                                                        v296 = v137.intern();
                                                        v139 = NewGlobalRef(v296);
                                                        v296 = sub_46EF4360ED20(env, 3345, v139);
                                                    }
                                                    y5.f[22] = v296;
                                                    if (((int)(NativeSupport.raw(3347, v295))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v141 = NativeSupport.newString(stack);
                                                        v295 = v141.intern();
                                                        v143 = NewGlobalRef(v295);
                                                        v295 = sub_46EF4360ED20(env, 3347, v143);
                                                    }
                                                    y5.f[23] = v295;
                                                    if (((int)(NativeSupport.raw(3349, v294))) != 0) {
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
                                                        v145 = NativeSupport.newString(stack);
                                                        v294 = v145.intern();
                                                        v147 = NewGlobalRef(v294);
                                                        v294 = sub_46EF4360ED20(env, 3349, v147);
                                                    }
                                                    y5.f[24] = v294;
                                                    if (((int)(NativeSupport.raw(3353, v293))) != 0) {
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
                                                        v149 = NativeSupport.newString(stack);
                                                        v293 = v149.intern();
                                                        v151 = NewGlobalRef(v293);
                                                        v293 = sub_46EF4360ED20(env, 3353, v151);
                                                    }
                                                    y5.f[25] = v293;
                                                    if (((int)(NativeSupport.raw(3355, v292))) != 0) {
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
                                                        v153 = NativeSupport.newString(&0x14005C0060003D);
                                                        v292 = v153.intern();
                                                        v155 = NewGlobalRef(v292);
                                                        v292 = sub_46EF4360ED20(env, 3355, v155);
                                                    }
                                                    y5.f[26] = v292;
                                                    if (((int)(NativeSupport.raw(3357, v291))) != 0) {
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
                                                        v157 = NativeSupport.newString(stack);
                                                        v291 = v157.intern();
                                                        v159 = NewGlobalRef(v291);
                                                        v291 = sub_46EF4360ED20(env, 3357, v159);
                                                    }
                                                    y5.f[27] = v291;
                                                    if (((int)(NativeSupport.raw(3360, v290))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v161 = NativeSupport.newString(stack);
                                                        v290 = v161.intern();
                                                        v163 = NewGlobalRef(v290);
                                                        v290 = sub_46EF4360ED20(env, 3360, v163);
                                                    }
                                                    y5.f[28] = v290;
                                                    if (((int)(NativeSupport.raw(3362, v289))) != 0) {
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
                                                        v289 = v165.intern();
                                                        v167 = NewGlobalRef(v289);
                                                        v289 = sub_46EF4360ED20(env, 3362, v167);
                                                    }
                                                    y5.f[29] = v289;
                                                    if (((int)(NativeSupport.raw(3367, v288))) != 0) {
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
                                                        v169 = NativeSupport.newString(stack);
                                                        v288 = v169.intern();
                                                        v171 = NewGlobalRef(v288);
                                                        v288 = sub_46EF4360ED20(env, 3367, v171);
                                                    }
                                                    y5.f[30] = v288;
                                                    if (((int)(NativeSupport.raw(3372, v287))) != 0) {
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
                                                        v173 = NativeSupport.newString(stack);
                                                        v287 = v173.intern();
                                                        v175 = NewGlobalRef(v287);
                                                        v287 = sub_46EF4360ED20(env, 3372, v175);
                                                    }
                                                    y5.f[31] = v287;
                                                    if (((int)(NativeSupport.raw(3374, v286))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v177 = NativeSupport.newString(stack);
                                                        v286 = v177.intern();
                                                        v179 = NewGlobalRef(v286);
                                                        v286 = sub_46EF4360ED20(env, 3374, v179);
                                                    }
                                                    y5.f[32] = v286;
                                                    if (((int)(NativeSupport.raw(3378, v285))) != 0) {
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
                                                        v181 = NativeSupport.newString(&0x5500540059003C);
                                                        v285 = v181.intern();
                                                        v183 = NewGlobalRef(v285);
                                                        v285 = sub_46EF4360ED20(env, 3378, v183);
                                                    }
                                                    y5.f[33] = v285;
                                                    if (((int)(NativeSupport.raw(3383, v284))) != 0) {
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
                                                        v185 = NativeSupport.newString(stack);
                                                        v284 = v185.intern();
                                                        v187 = NewGlobalRef(v284);
                                                        v284 = sub_46EF4360ED20(env, 3383, v187);
                                                    }
                                                    y5.f[34] = v284;
                                                    if (((int)(NativeSupport.raw(3385, v283))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v189 = NativeSupport.newString(stack);
                                                        v283 = v189.intern();
                                                        v191 = NewGlobalRef(v283);
                                                        v283 = sub_46EF4360ED20(env, 3385, v191);
                                                    }
                                                    y5.f[35] = v283;
                                                    if (((int)(NativeSupport.raw(3387, v282))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v193 = NativeSupport.newString(stack);
                                                        v282 = v193.intern();
                                                        v195 = NewGlobalRef(v282);
                                                        v282 = sub_46EF4360ED20(env, 3387, v195);
                                                    }
                                                    y5.f[36] = v282;
                                                    if (((int)(NativeSupport.raw(3389, v281))) != 0) {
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
                                                        v197 = NativeSupport.newString(stack);
                                                        v281 = v197.intern();
                                                        v199 = NewGlobalRef(v281);
                                                        v281 = sub_46EF4360ED20(env, 3389, v199);
                                                    }
                                                    y5.f[37] = v281;
                                                    if (((int)(NativeSupport.raw(3390, v280))) != 0) {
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
                                                        v201 = NativeSupport.newString(stack);
                                                        v280 = v201.intern();
                                                        v203 = NewGlobalRef(v280);
                                                        v280 = sub_46EF4360ED20(env, 3390, v203);
                                                    }
                                                    y5.f[38] = v280;
                                                    if (((int)(NativeSupport.raw(3391, v279))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v205 = NativeSupport.newString(stack);
                                                        v279 = v205.intern();
                                                        v207 = NewGlobalRef(v279);
                                                        v279 = sub_46EF4360ED20(env, 3391, v207);
                                                    }
                                                    y5.f[39] = v279;
                                                    if (((int)(NativeSupport.raw(3392, v278))) != 0) {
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
                                                        v209 = NativeSupport.newString(stack);
                                                        v278 = v209.intern();
                                                        v211 = NewGlobalRef(v278);
                                                        v278 = sub_46EF4360ED20(env, 3392, v211);
                                                    }
                                                    y5.f[40] = v278;
                                                    if (((int)(NativeSupport.raw(3393, v277))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v213 = NativeSupport.newString(stack);
                                                        v277 = v213.intern();
                                                        v215 = NewGlobalRef(v277);
                                                        v277 = sub_46EF4360ED20(env, 3393, v215);
                                                    }
                                                    y5.f[41] = v277;
                                                    if (((int)(NativeSupport.raw(3395, v276))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v217 = NativeSupport.newString(stack);
                                                        v276 = v217.intern();
                                                        v219 = NewGlobalRef(v276);
                                                        v276 = sub_46EF4360ED20(env, 3395, v219);
                                                    }
                                                    y5.f[42] = v276;
                                                    if (((int)(NativeSupport.raw(3398, v275))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v221 = NativeSupport.newString(stack);
                                                        v275 = v221.intern();
                                                        v223 = NewGlobalRef(v275);
                                                        v275 = sub_46EF4360ED20(env, 3398, v223);
                                                    }
                                                    y5.f[43] = v275;
                                                    if (((int)(NativeSupport.raw(3399, v274))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v225 = NativeSupport.newString(stack);
                                                        v274 = v225.intern();
                                                        v227 = NewGlobalRef(v274);
                                                        v274 = sub_46EF4360ED20(env, 3399, v227);
                                                    }
                                                    y5.f[44] = v274;
                                                    if (((int)(NativeSupport.raw(3401, v273))) != 0) {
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
                                                        v273 = v229.intern();
                                                        v231 = NewGlobalRef(v273);
                                                        v273 = sub_46EF4360ED20(env, 3401, v231);
                                                    }
                                                    y5.f[45] = v273;
                                                    if (((int)(NativeSupport.raw(3402, v272))) != 0) {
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
                                                        v233 = NativeSupport.newString(stack);
                                                        v272 = v233.intern();
                                                        v235 = NewGlobalRef(v272);
                                                        v272 = sub_46EF4360ED20(env, 3402, v235);
                                                    }
                                                    y5.f[46] = v272;
                                                    if (((int)(NativeSupport.raw(3470, v271))) != 0) {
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
                                                        v237 = NativeSupport.newString(&0x1A005A0051006A);
                                                        v271 = v237.intern();
                                                        v239 = NewGlobalRef(v271);
                                                        v271 = sub_46EF4360ED20(env, 3470, v239);
                                                    }
                                                    y5.f[47] = v271;
                                                    if (((int)(NativeSupport.raw(3473, v270))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v241 = NativeSupport.newString(stack);
                                                        v270 = v241.intern();
                                                        v243 = NewGlobalRef(v270);
                                                        v270 = sub_46EF4360ED20(env, 3473, v243);
                                                    }
                                                    y5.f[48] = v270;
                                                    if (((int)(NativeSupport.raw(3476, v269))) != 0) {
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
                                                        v245 = NativeSupport.newString(stack);
                                                        v269 = v245.intern();
                                                        v247 = NewGlobalRef(v269);
                                                        v269 = sub_46EF4360ED20(env, 3476, v247);
                                                    }
                                                    y5.f[49] = v269;
                                                    if (((int)(NativeSupport.raw(3483, v268))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v249 = NativeSupport.newString(stack);
                                                        v268 = v249.intern();
                                                        v251 = NewGlobalRef(v268);
                                                        v268 = sub_46EF4360ED20(env, 3483, v251);
                                                    }
                                                    y5.f[50] = v268;
                                                    if (((int)(NativeSupport.raw(3484, v267))) != 0) {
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
                                                        v253 = NativeSupport.newString(stack);
                                                        v267 = v253.intern();
                                                        v255 = NewGlobalRef(v267);
                                                        v267 = sub_46EF4360ED20(env, 3484, v255);
                                                    }
                                                    y5.f[51] = v267;
                                                    if (((int)(NativeSupport.raw(3487, v266))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v257 = NativeSupport.newString(stack);
                                                        v266 = v257.intern();
                                                        v259 = NewGlobalRef(v266);
                                                        v266 = sub_46EF4360ED20(env, 3487, v259);
                                                    }
                                                    y5.f[52] = v266;
                                                    if (((int)(NativeSupport.raw(3488, v265))) != 0) {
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
                                                        v261 = NativeSupport.newString(&0x7F001F0073000E);
                                                        v265 = v261.intern();
                                                        v263 = NewGlobalRef(v265);
                                                        v265 = sub_46EF4360ED20(env, 3488, v263);
                                                    }
                                                    y5.f[53] = v265;
                                                    return;
                                                }
        }
        }
                                        // label LABEL_216:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v51 = NativeSupport.newString(stack);
                                    v314 = v51.intern();
                                    v53 = NewGlobalRef(v314);
                                    v314 = sub_46EF4360ED20(env, 3315, v53);
                                    if (y5.h != 0) {
                                        // goto LABEL_40;
                                    }
                                }
                                // goto LABEL_216;
                            }
                        }
                        // goto LABEL_216;
                    }
                }
                // goto LABEL_216;
            }
        }
        // goto LABEL_216;
    }

    // native EA: 0x46ef42dc1cd0  ((JJ)Ljava/lang/Class;)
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

        v53 = y5.a(arg0);
        v54 = v53;
        if (y5.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= y5.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((y5.f[0] == 0) || (v15 = y5.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((y5.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (y5.class == 0) {
            // goto LABEL_41;
        }
        if (y5.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (y5.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, y5.class, y5.h);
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
        if (y5.class == 0) {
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
        if (y5.class == 0) {
            // goto LABEL_41;
        }
        if (y5.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, y5.class, y5.f);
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

    // native EA: 0x46ef42dc24b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42dc2930  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (y5.class == 0) {
            // goto LABEL_4;
        }
        if (y5.a == 0) {
            // goto LABEL_4;
        }
        v30 = y5.a(arg0);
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
                if (y5.class == 0) {
                    // goto LABEL_4;
                }
                if (y5.b == 0) {
                    // goto LABEL_4;
                }
                v30 = y5.b(v30);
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

    // native EA: 0x46ef42dc3490  ((JJ)Ljava/lang/reflect/Field;)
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

        if (y5.class == 0) {
            // goto LABEL_4;
        }
        if (y5.a == 0) {
            // goto LABEL_4;
        }
        v150 = y5.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y5.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (y5.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= y5.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (y5.f[0] != 0) {
            v16 = y5.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (y5.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (y5.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < y5.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (y5.h[0] != 0) {
                        v150 = y5.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (y5.h[0] != 0) {
                            v150 = y5.h[0].substring(v151);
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
                            if (y5.class == 0) {
                                // goto LABEL_4;
                            }
                            if (y5.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = y5.b(v150);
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
                            if (y5.h[0] != 0) {
                                v150 = y5.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (y5.h[0] != 0) {
                                    v150 = y5.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (y5.h[0] != 0) {
                                        v150 = y5.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = y5.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (y5.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = y5.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (y5.f == 0) {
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
                                                if (y5.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                y5.f[(int)v151] = v124;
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
                                                        if (y5.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (y5.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = y5.b(v150);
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
                                            if (y5.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = y5.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(3318, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 3318, v94);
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
                                                if (((int)(NativeSupport.raw(3320, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 3320, v148);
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
                                            if (y5.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = y5.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = y5.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (y5.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (y5.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = y5.b(&0x1693F171B55FB);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = y5.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (y5.class == 0) {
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
        v108 = y5.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (y5.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = y5.f[0].getKey();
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

    // native EA: 0x46ef42dc2d10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42dc5470  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (y5.class == 0) {
            // goto LABEL_4;
        }
        if (y5.a == 0) {
            // goto LABEL_4;
        }
        v37 = y5.a(arg0);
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
                if (y5.class == 0) {
                    // goto LABEL_4;
                }
                if (y5.b == 0) {
                    // goto LABEL_4;
                }
                v37 = y5.b(v37);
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

    // native EA: 0x46ef42dc58d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (y5.class == 0) {
            // goto LABEL_4;
        }
        if (y5.a == 0) {
            // goto LABEL_4;
        }
        v315 = y5.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y5.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (y5.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= y5.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((y5.f[0] == 0) || (v16 = y5.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = y5.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (y5.f[0] != 0) {
                v315 = y5.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (y5.class == 0) {
            // goto LABEL_4;
        }
        if (y5.b == 0) {
            // goto LABEL_4;
        }
        v315 = y5.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (y5.class == 0) {
                    // goto LABEL_4;
                }
                if (y5.b == 0) {
                    // goto LABEL_4;
                }
                v315 = y5.b(v315);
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
        if (y5.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (y5.a == 0) {
                // goto LABEL_4;
            }
            v315 = y5.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(3323, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 3323, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = y5.b(&0x1693F171B55FB);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (y5.class == 0) {
                                // goto LABEL_4;
                            }
                            if (y5.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = y5.b(v315);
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
                        if (y5.f == 0) {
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
                        if (y5.f == 0) {
                            // goto LABEL_289;
                        }
                        y5.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(3327, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 3327, v172);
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
                        if (((int)(NativeSupport.raw(3329, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 3329, v197);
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
                        if (y5.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = y5.f[0].getName();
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
                        if (y5.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = y5.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(3333, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 3333, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (y5.class == 0) {
                            // goto LABEL_4;
                        }
                        if (y5.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = y5.b(&0x1693F171B55FB);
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
            if (y5.class == 0) {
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

    // native EA: 0x46ef42dc8df0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 197)) > 0x2C) || (, !(_bittest64(&0x100000020001, (int)(v139 + 59))))) {
            if (((int)v139) != 79) {
                if (y5.class == 0) {
                    // goto LABEL_19;
                }
                if (y5.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (y5.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, y5.class, y5.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (y5.f == 0) {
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
                v139 = NativeSupport.raw(a1, y5.class, y5.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (y5.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, y5.class, y5.a, arg4);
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
                                    if (v139 == 69) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 108) {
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
        if (y5.class == 0) {
            // goto LABEL_19;
        }
        if (y5.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, y5.class, y5.c, arg4);
        v20 = env;
        if (y5.f == 0) {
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
        v139 = NativeSupport.raw(a1, y5.class, y5.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (y5.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, y5.class, y5.a, arg4);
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
                            case 79:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 241:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 197:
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
        if (((int)(NativeSupport.raw(3340, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 3340, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(3342, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 3342, v111);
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
        if (((int)(NativeSupport.raw(3343, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 3343, v114);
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

    // native EA: 0x46ef42dcac00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = y5.a(arg0);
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

    // native EA: 0x46ef42dcb280  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (y5.class == 0) {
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
        if (y5.class == 0) {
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
        if (((int)(NativeSupport.raw(3335, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 3335, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(3336, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 3336, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(3337, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 3337, v79);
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
            super.<init>(v86, y5.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42dcc430  (()V)
    // lift confidence: low
    private static void _d0a651908ae6c8058765e0c954f16b23() {
            long v14;
            long v23;
            long v27;
            long v28;
            long v32;
            long v39;
            long v41;
            long v42;
            long v44;
            int v45;
            long v55;
            long v62;
            long v64;
            int v65;
            int v69;
            int v71;
            int v72;
            long v73;
            int v76;
            long v77;
            long v86;
            long v87;
            long v88;
            long v90;
            long v92;
            long v94;
            long v99;
            long v100;
            int v101;
            int v104;
            int v107;
            int v111;
            int v112;
            int v113;
            long v114;
            long v116;
            int v118;
            long v119;
            int v122;
            int v124;
            int v125;
            long v126;
            long v128;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v144;
            long v145;
            long v147;
            long v151;
            long v155;
            int v156;
            int v157;
            long v164;
            long v176;
            long v181;
            long v183;
            long v184;
            long v186;
            int v187;
            int v196;
            long v200;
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
            long v222;
            long v223;
            int v232;
            long v241;
            long v244;
            long v247;
            long v250;
            long v256;
            int v257;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            int v273;
            long v282;
            int v283;
            int v290;
            int v291;
            long v292;
            long v294;
            long v296;
            long v297;
            long v299;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v317;
            int v324;
            long v333;
            long v339;
            long v341;
            long v348;
            long v356;
            long v363;
            long v365;
            long v371;
            long v373;
            long v377;
            long v381;
            long v385;
            long v390;
            long v391;
            long v393;
            long v397;
            long v398;
            long v399;
            long v401;
            long v405;
            long v408;
            int v417;
            int v425;
            long v439;
            long v445;
            long v453;
            long v456;
            long v459;
            long v462;
            long v468;
            int v469;
            long v470;
            long v472;
            long v474;
            long v476;
            long v478;
            long v480;
            long v482;
            long v484;
            long v490;
            long v506;
            long v509;
            long v510;
            long v512;
            int v513;
            long v515;
            long v516;
            long v517;
            byte v523;
            byte v524;
            byte v525;
            long v540;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v547;
            long v548;
            long v549;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v590;
            long v591;
            long v615;
            int v616;
            long v640;
            int v641;
            long v643;
            int v644;
            Object[] v645 = new Object[2];
            Object[] v647 = new Object[2];
            Object[] v649 = new Object[2];
            Object[] v651 = new Object[4];
            Object[] v653 = new Object[4];
            Object[] v655 = new Object[4];
            Object[] v657 = new Object[4];
            Object[] v659 = new Object[4];
            Object[] v660 = new Object[6];
            Object[] v672 = new Object[21];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_507;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.gL == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y5.class == 0) {
            // goto LABEL_4;
        }
        if (y5.a == 0) {
            // goto LABEL_4;
        }
        y5.a = odd.gL(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = y5.a ^ 0x4AE0A35362D6;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (y5.f == 0) {
            // goto LABEL_4;
        }
        y5.f = new Object[(int)54];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (y5.h == 0) {
            // goto LABEL_4;
        }
        y5.h = new String[(int)54];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y5.a == 0) {
            // goto LABEL_4;
        }
        y5.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(3363, v559))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v559 = v39.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v41 = NewGlobalRef(v559);
            v23 = sub_46EF4360ED20(env, 3363, v41);
        }
        v27 = Cipher.getInstance(v23);
        if (((int)(NativeSupport.raw(3365, v558))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v558 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v558);
            v28 = sub_46EF4360ED20(env, 3365, v44);
        }
        v32 = new byte[8];
        if (v32 != 0) {
            v542 = HIBYTE(y5.a);
            v544 = SHIBYTE(y5.a);
            v506 = (int)(SHIBYTE(y5.a));
            if ((((int)0) >= v32.length) || (((int)0) < 0)) {
                // label LABEL_510:
                // label LABEL_508:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v32, (int)0, 1, v506);
            while (1) {
                v506 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v32 == 0) {
                    break;
                }
                if ((((int)1) >= v32.length) || (((int)1) < 0)) {
                    // goto LABEL_510;
                }
                NativeSupport.setByteArrayRegion(v32, (int)1, 1, v506);
                if (0 < 0xFF) {
                    v45 = 0 + 1;
                } else {
                    v643 = Cipher.getInstance(v23);
                    v644 = SecretKeyFactory.getInstance(v28);
                    SecretKeyFactory.getInstance(v28) = v644;
                }
                if (8 == 64) {
                    if (v32 == 0) {
                        break;
                    }
                    super.<init>(v32);
                    if ((SecretKeyFactory.getInstance(v28)) == 0) {
                        break;
                    }
                    v55 = new IvParameterSpec();
                    if (v55 != 0) {
                        if (v55 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v643 == 0) {
                            break;
                        }
                        v643.init(2, SecretKeyFactory.getInstance(v28).generateSecret(v32), v55);
                        v62 = new String[(int)4];
                        if (v62 != 0) {
                            if (((int)(NativeSupport.raw(3366, v557))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v126 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v557 = v126.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v128 = NewGlobalRef(v557);
                                v64 = sub_46EF4360ED20(env, 3366, v128);
                            }
                            v65 = sub_46EF4360F510(env, v64);
                            // label LABEL_83:
                            v509 = 0;
                            v76 = (-1) + 1;
                            v77 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v77 = (8 + (-1)) + 1;
                            if (v64 == 0) {
                                break;
                            }
                            while (1) {
                                v516 = 0;
                                v510 = v65;
                                v86 = v64.substring((-1) + 1, v77);
                                if (((int)(NativeSupport.raw(3369, v555))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v88 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v555 = v88.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v90 = NewGlobalRef(v555);
                                    v87 = sub_46EF4360ED20(env, 3369, v90);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v86 == 0) {
                                    // goto LABEL_507;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v92 = v86.getBytes(v87);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v27 == 0) {
                                    // goto LABEL_507;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v94 = v27.doFinal(v92);
                                if (y5.class == 0) {
                                    break;
                                }
                                if (y5.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((y5.a(v27.doFinal(v92))) == 0) {
                                    // goto LABEL_507;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v100 = y5.a(v27.doFinal(v92)).intern();
                                if (v509 >= 0xFF) {
                                    v99 = -1;
                                } else {
                                    v101 = v509 + 1;
                                }
                                v515 = v101;
                                if (((int)v99) != 0) {
                                    if (v62 == 0) {
                                        // goto LABEL_507;
                                    }
                                    v62[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(v76 + 8)) < ((int)v510)) {
                                        v122 = v76 + 8;
                                        if (v64 == 0) {
                                            // goto LABEL_507;
                                        }
                                        v124 = v516 + 1;
                                        v125 = v64.charAt(v76 + 8);
                                        v69 = v515 + 1;
                                        v71 = v64.charAt(v76 + 8);
                                        v72 = v516 + 1;
                                        if (((int)v515) == 255) {
                                        }
                                        // goto LABEL_83;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(3368, v556))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v114 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v556 = v114.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v116 = NewGlobalRef(v556);
                                        v73 = sub_46EF4360ED20(env, 3368, v116);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v112 = sub_46EF4360F510(env, v73);
                                } else {
                                    if (v62 == 0) {
                                        // goto LABEL_507;
                                    }
                                    v62[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v104 = v76 + 8;
                                    if (((int)(v76 + 8)) >= ((int)v510)) {
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v131 = new HashMap();
                                        if (v131 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v131 == 0) {
                                            // goto LABEL_507;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (y5.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (y5.d == 0) {
                                            // goto LABEL_4;
                                        }
                                        y5.d = v131;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(3370, v554))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v137 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v554 = v137.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v139 = NewGlobalRef(v554);
                                            v136 = sub_46EF4360ED20(env, 3370, v139);
                                        }
                                        if (Cipher.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Cipher.getInstance == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v143 = Cipher.getInstance(v136);
                                        if (((int)(NativeSupport.raw(3371, v553))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v145 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v553 = v145.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v147 = NewGlobalRef(v553);
                                            v144 = sub_46EF4360ED20(env, 3371, v147);
                                        }
                                        if (SecretKeyFactory.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (SecretKeyFactory.getInstance == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v151 = new byte[8];
                                        if (v151 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v506 = __PAIR64__((int)(v542 >>> 32), v544);
                                        if ((((int)0) >= v151.length) || (((int)0) < 0)) {
                                            // goto LABEL_510;
                                        }
                                        NativeSupport.setByteArrayRegion(v151, (int)0, 1, v506);
                                        while (1) {
                                            v512 = 1;
                                            v164 = ((long)(v14 << 8)) >> 56;
                                            v506 = (int)(((int)(v164 >>> 32)) >>> 32);
                                            v506 = (byte)v164;
                                            if (v151 == 0) {
                                                // goto LABEL_507;
                                            }
                                            if ((((int)1) >= v151.length) || (((int)1) < 0)) {
                                                // goto LABEL_510;
                                            }
                                            NativeSupport.setByteArrayRegion(v151, (int)1, 1, v506);
                                            if (v515 >= 0xFF) {
                                                v640 = Cipher.getInstance(v136);
                                                v641 = SecretKeyFactory.getInstance(v144);
                                                SecretKeyFactory.getInstance(v144) = v641;
                                            } else {
                                                ++v157;
                                            }
                                            v156 = v512 + 1;
                                            v155 = 8 + 8;
                                            v516 = 0;
                                            if (v155 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v151 == 0) {
                                                    // goto LABEL_507;
                                                }
                                                super.<init>(v151);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v144)) == 0) {
                                                    // goto LABEL_507;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v176 = new IvParameterSpec();
                                                if (v176 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v176 == 0) {
                                                    // goto LABEL_507;
                                                }
                                                super.<init>(new byte[8]);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.init == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v640 == 0) {
                                                    // goto LABEL_507;
                                                }
                                                v640.init(2, SecretKeyFactory.getInstance(v144).generateSecret(v151), v176);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v181 = new long[8];
                                                if (v181 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(3373, v552))) != 0) {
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
                                                    v184 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v552 = v184.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v186 = NewGlobalRef(v552);
                                                    v183 = sub_46EF4360ED20(env, 3373, v186);
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v187 = sub_46EF4360F510(env, v183);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_215:
                                                v509 = v187;
                                                v546 = v516;
                                                v512 = 8;
                                                if (self.substring == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v183 == 0) {
                                                    // goto LABEL_507;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(3376, v551))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v201 = NativeSupport.newString(stack);
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v551 = v201.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v203 = NewGlobalRef(v551);
                                                    v200 = sub_46EF4360ED20(env, 3376, v203);
                                                }
                                                if (self.getBytes == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((v183.substring(0, 8)) != 0) {
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v205 = v183.substring(0, 8).getBytes(v200);
                                                    if (v205 != 0) {
                                                        if ((((int)0) < v205.length) && (((int)0) >= 0)) {
                                                            v207 = GetPrimitiveArrayCritical(v205, 0);
                                                            ReleasePrimitiveArrayCritical(v205, v207, 2);
                                                            if ((((int)1) < v205.length) && (((int)1) >= 0)) {
                                                                v209 = GetPrimitiveArrayCritical(v205, 0);
                                                                ReleasePrimitiveArrayCritical(v205, v209, 2);
                                                                if ((((int)2) < v205.length) && (((int)2) >= 0)) {
                                                                    v211 = GetPrimitiveArrayCritical(v205, 0);
                                                                    ReleasePrimitiveArrayCritical(v205, v211, 2);
                                                                    if ((((int)3) < v205.length) && (((int)3) >= 0)) {
                                                                        v213 = GetPrimitiveArrayCritical(v205, 0);
                                                                        ReleasePrimitiveArrayCritical(v205, v213, 2);
                                                                        if ((((int)4) < v205.length) && (((int)4) >= 0)) {
                                                                            v215 = GetPrimitiveArrayCritical(v205, 0);
                                                                            ReleasePrimitiveArrayCritical(v205, v215, 2);
                                                                            if ((((int)5) < v205.length) && (((int)5) >= 0)) {
                                                                                v217 = GetPrimitiveArrayCritical(v205, 0);
                                                                                ReleasePrimitiveArrayCritical(v205, v217, 2);
                                                                                if ((((int)6) < v205.length) && (((int)6) >= 0)) {
                                                                                    v219 = GetPrimitiveArrayCritical(v205, 0);
                                                                                    ReleasePrimitiveArrayCritical(v205, v219, 2);
                                                                                    if ((((int)7) < v205.length) && (((int)7) >= 0)) {
                                                                                        v221 = GetPrimitiveArrayCritical(v205, 0);
                                                                                        ReleasePrimitiveArrayCritical(v205, v221, 2);
                                                                                        v222 = LOBYTE(*(v221 + ((int)7)));
                                                                                        v223 = new byte[8];
                                                                                        if (v223 == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v513 = 0 + 1;
                                                                                        while (1) {
                                                                                            v541 = v512;
                                                                                            v540 = v509;
                                                                                            v515 = v546;
                                                                                            v543 = v513;
                                                                                            v506 = (int)(SHIBYTE(v222));
                                                                                            if (((int)0) >= v223.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v223, (int)0, 1, v506);
                                                                                            v506 = (int)(SBYTE6(v222));
                                                                                            if (((int)1) >= v223.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v223, (int)1, 1, v506);
                                                                                            v506 = (int)(SBYTE5(v222));
                                                                                            if (((int)2) >= v223.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v223, (int)2, 1, v506);
                                                                                            v241 = (int)(v222 >>> 32);
                                                                                            v241 = SBYTE4(v222);
                                                                                            if (((int)3) >= v223.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v223, (int)3, 1, v241);
                                                                                            v244 = v222 >> 24;
                                                                                            v244 = SBYTE3(v222);
                                                                                            if (((int)4) >= v223.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v223, (int)4, 1, v244);
                                                                                            v247 = v222 >> 16;
                                                                                            v247 = SBYTE2(v222);
                                                                                            if (((int)5) >= v223.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v223, (int)5, 1, v247);
                                                                                            v250 = v222 >> 8;
                                                                                            v250 = SBYTE1(v222);
                                                                                            if (((int)6) >= v223.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v223, (int)6, 1, v250);
                                                                                            v506 = (int)(((int)(v222 >>> 32)) >>> 32);
                                                                                            v506 = (byte)v222;
                                                                                            if ((((int)7) >= v223.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v223, (int)7, 1, v506);
                                                                                            if (Cipher.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.doFinal == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v143 == 0) {
                                                                                                // goto LABEL_507;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v256 = v143.doFinal(v223);
                                                                                            if ((v143.doFinal(v223)) == 0) {
                                                                                                // goto LABEL_507;
                                                                                            }
                                                                                            v257 = v143.doFinal(v223).length;
                                                                                            if (((int)0) >= v257) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v258 = GetPrimitiveArrayCritical(v256, 0);
                                                                                            ReleasePrimitiveArrayCritical(v256, v258, 2);
                                                                                            if (((int)1) >= v256.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v260 = GetPrimitiveArrayCritical(v256, 0);
                                                                                            ReleasePrimitiveArrayCritical(v256, v260, 2);
                                                                                            if (((int)2) >= v256.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v262 = GetPrimitiveArrayCritical(v256, 0);
                                                                                            ReleasePrimitiveArrayCritical(v256, v262, 2);
                                                                                            if (((int)3) >= v256.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v264 = GetPrimitiveArrayCritical(v256, 0);
                                                                                            ReleasePrimitiveArrayCritical(v256, v264, 2);
                                                                                            if (((int)4) >= v256.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v266 = GetPrimitiveArrayCritical(v256, 0);
                                                                                            ReleasePrimitiveArrayCritical(v256, v266, 2);
                                                                                            if (((int)5) >= v256.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v268 = GetPrimitiveArrayCritical(v256, 0);
                                                                                            ReleasePrimitiveArrayCritical(v256, v268, 2);
                                                                                            if (((int)6) >= v256.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v270 = GetPrimitiveArrayCritical(v256, 0);
                                                                                            ReleasePrimitiveArrayCritical(v256, v270, 2);
                                                                                            if ((((int)7) >= v256.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            v272 = GetPrimitiveArrayCritical(v256, 0);
                                                                                            ReleasePrimitiveArrayCritical(v256, v272, 2);
                                                                                            if (((int)v515) >= 0xFF) {
                                                                                            } else {
                                                                                                v273 = v515 + 1;
                                                                                            }
                                                                                            if (((int)(LOBYTE(*(v221 + ((int)7))))) != 0) {
                                                                                                if (v181 == 0) {
                                                                                                    // goto LABEL_507;
                                                                                                }
                                                                                                if ((((int)0) >= v181.length) || (((int)0) < 0)) {
                                                                                                    // goto LABEL_510;
                                                                                                }
                                                                                                v591 = LOBYTE(*(v221 + ((int)7)));
                                                                                                SetLongArrayRegion(v181, (int)0, 1, v591);
                                                                                                if (((int)v541) < ((int)v540)) {
                                                                                                    if (v273 == 255) {
                                                                                                    } else {
                                                                                                        v324 = v273 + 1;
                                                                                                    }
                                                                                                    v196 = v541 + 8;
                                                                                                    // goto LABEL_215;
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(3379, v550))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v292 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v550 = v292.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v294 = NewGlobalRef(v550);
                                                                                                    v282 = sub_46EF4360ED20(env, 3379, v294);
                                                                                                }
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v290 = sub_46EF4360F510(env, v282);
                                                                                            } else {
                                                                                                if ((sub_46EF4360F510(env, v282)) == 0) {
                                                                                                    // goto LABEL_507;
                                                                                                }
                                                                                                v283 = sub_46EF4360F510(env, v282).length;
                                                                                                if ((((int)v282) >= v283) || (((int)v282) < 0)) {
                                                                                                    // goto LABEL_510;
                                                                                                }
                                                                                                v590 = v541 + 8;
                                                                                                SetLongArrayRegion(v181, (int)v282, 1, v590);
                                                                                                if (((int)v541) >= ((int)v540)) {
                                                                                                    if (y5.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (y5.b == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    y5.b = v181;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (ConcurrentHashMap.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v333 = new ConcurrentHashMap();
                                                                                                    if (v333 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self. >= init>) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v333 == 0) {
                                                                                                        // goto LABEL_507;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (y5.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (y5.c == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    y5.c = v333;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(3382, v545))) == 0) {
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (lookup == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v339 = Object.lookup();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v341 = new Class[3];
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v341[0] = MethodHandles.Lookup.class;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v341[1] = String.class;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v341[2] = MethodType.class;
                                                                                                        if (MethodType.methodType == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v348 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.findStatic == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v339.findStatic();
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
                                                                                                        v356 = new Class[2];
                                                                                                        v356[0] = Integer.TYPE;
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Long.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v356[1] = Long.TYPE;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v363 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v365 = new Object[3];
                                                                                                        v365[0] = v339;
                                                                                                        v365[1] = "l";
                                                                                                        v365[2] = v363;
                                                                                                        if (InternalUtil.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v545 = InternalUtil.invokeMethodHandle();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v545 = InternalUtil.spreadOf();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v371 = NewGlobalRef(v545);
                                                                                                        v545 = sub_46EF4360ED20(env, 3382, v371);
                                                                                                    }
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v373 = new Object[2];
                                                                                                    if (Integer.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Integer.valueOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v377 = Integer.valueOf();
                                                                                                    v373[0] = v377;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.valueOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v381 = Long.valueOf();
                                                                                                    v373[1] = v381;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v385 = InternalUtil.invokeSpread();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Integer.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intValue == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (y5.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (y5.R == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    y5.R = (int)(v385.intValue());
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(3386, v548))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v391 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v548 = v391.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v393 = NewGlobalRef(v548);
                                                                                                        v390 = sub_46EF4360ED20(env, 3386, v393);
                                                                                                    }
                                                                                                    if (Cipher.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Cipher.getInstance == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v397 = Cipher.getInstance(v390);
                                                                                                    if (((int)(NativeSupport.raw(3388, v547))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        v399 = NativeSupport.newString(&4522052);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v547 = v399.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v401 = NewGlobalRef(v547);
                                                                                                        v398 = sub_46EF4360ED20(env, 3388, v401);
                                                                                                    }
                                                                                                    if (SecretKeyFactory.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (SecretKeyFactory.getInstance == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v405 = new byte[8];
                                                                                                    if (v405 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v506 = __PAIR64__((int)(v542 >>> 32), v544);
                                                                                                    if ((((int)0) >= v405.length) || (((int)0) < 0)) {
                                                                                                        // goto LABEL_510;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v405, (int)0, 1, v506);
                                                                                                    while (1) {
                                                                                                        v540 = 1;
                                                                                                        v506 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                                                        if (v405 == 0) {
                                                                                                            // goto LABEL_507;
                                                                                                        }
                                                                                                        if ((((int)1) >= v405.length) || (((int)1) < 0)) {
                                                                                                            // goto LABEL_510;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v405, (int)1, 1, v506);
                                                                                                        if (v273 >= 0xFF) {
                                                                                                            v615 = Cipher.getInstance(v390);
                                                                                                            v616 = SecretKeyFactory.getInstance(v398);
                                                                                                            SecretKeyFactory.getInstance(v398) = v616;
                                                                                                        } else {
                                                                                                            v425 = v273 + 1;
                                                                                                        }
                                                                                                        v544 = v425;
                                                                                                        v417 = v540 + 1;
                                                                                                        v408 = 8 + 8;
                                                                                                        if (v408 == 64) {
                                                                                                            if (DESKeySpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v405 == 0) {
                                                                                                                // goto LABEL_507;
                                                                                                            }
                                                                                                            super.<init>(v405);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (SecretKeyFactory.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.generateSecret == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if ((SecretKeyFactory.getInstance(v398)) == 0) {
                                                                                                                // goto LABEL_507;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v439 = new IvParameterSpec();
                                                                                                            if (v439 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v439 == 0) {
                                                                                                                // goto LABEL_507;
                                                                                                            }
                                                                                                            super.<init>(new byte[8]);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.init == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v615 == 0) {
                                                                                                                // goto LABEL_507;
                                                                                                            }
                                                                                                            v615.init(2, SecretKeyFactory.getInstance(v398).generateSecret(v405), v439);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v445 = new byte[8];
                                                                                                            if (v445 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)0) >= v445.length) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            if (((int)0) < 0) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            v525 = (int)(SHIBYTE(0xD54A230945632D80));
                                                                                                            NativeSupport.setByteArrayRegion(v445, (int)0, 1, v525);
                                                                                                            if (((int)1) >= v445.length) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            if (((int)1) < 0) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            v524 = (int)(SBYTE6(0xD54A230945632D80));
                                                                                                            NativeSupport.setByteArrayRegion(v445, (int)1, 1, v524);
                                                                                                            if (((int)2) >= v445.length) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            if (((int)2) < 0) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            v523 = (int)(SBYTE5(0xD54A230945632D80));
                                                                                                            NativeSupport.setByteArrayRegion(v445, (int)2, 1, v523);
                                                                                                            v453 = (int)(0xD54A230945632D80 >>> 32);
                                                                                                            v453 = SBYTE4(0xD54A230945632D80);
                                                                                                            if (((int)3) >= v445.length) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            if (((int)3) < 0) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v445, (int)3, 1, v453);
                                                                                                            v456 = 0xD54A230945632D80 >> 24;
                                                                                                            v456 = SBYTE3(0xD54A230945632D80);
                                                                                                            if (((int)4) >= v445.length) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            if (((int)4) < 0) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v445, (int)4, 1, v456);
                                                                                                            v459 = 0xD54A230945632D80 >> 16;
                                                                                                            v459 = SBYTE2(0xD54A230945632D80);
                                                                                                            if (((int)5) >= v445.length) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            if (((int)5) < 0) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v445, (int)5, 1, v459);
                                                                                                            v462 = 0xD54A230945632D80 >> 8;
                                                                                                            v462 = SBYTE1(0xD54A230945632D80);
                                                                                                            if (((int)6) >= v445.length) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            if (((int)6) < 0) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v445, (int)6, 1, v462);
                                                                                                            if ((((int)7) >= v445.length) || (((int)7) < 0)) {
                                                                                                                // goto LABEL_510;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v445, (int)7, 1, &0xD54A230945632D80);
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v397 == 0) {
                                                                                                                // goto LABEL_507;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v468 = v397.doFinal(v445);
                                                                                                            if ((v397.doFinal(v445)) == 0) {
                                                                                                                // goto LABEL_507;
                                                                                                            }
                                                                                                            v469 = v397.doFinal(v445).length;
                                                                                                            if ((((int)0) < v469) && (((int)0) >= 0)) {
                                                                                                                v470 = GetPrimitiveArrayCritical(v468, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v468, v470, 2);
                                                                                                                if ((((int)1) < v468.length) && (((int)1) >= 0)) {
                                                                                                                    v472 = GetPrimitiveArrayCritical(v468, 0);
                                                                                                                    ReleasePrimitiveArrayCritical(v468, v472, 2);
                                                                                                                    if ((((int)2) < v468.length) && (((int)2) >= 0)) {
                                                                                                                        v474 = GetPrimitiveArrayCritical(v468, 0);
                                                                                                                        ReleasePrimitiveArrayCritical(v468, v474, 2);
                                                                                                                        if ((((int)3) < v468.length) && (((int)3) >= 0)) {
                                                                                                                            v476 = GetPrimitiveArrayCritical(v468, 0);
                                                                                                                            ReleasePrimitiveArrayCritical(v468, v476, 2);
                                                                                                                            if ((((int)4) < v468.length) && (((int)4) >= 0)) {
                                                                                                                                v478 = GetPrimitiveArrayCritical(v468, 0);
                                                                                                                                ReleasePrimitiveArrayCritical(v468, v478, 2);
                                                                                                                                if ((((int)5) < v468.length) && (((int)5) >= 0)) {
                                                                                                                                    v480 = GetPrimitiveArrayCritical(v468, 0);
                                                                                                                                    ReleasePrimitiveArrayCritical(v468, v480, 2);
                                                                                                                                    if ((((int)6) < v468.length) && (((int)6) >= 0)) {
                                                                                                                                        v482 = GetPrimitiveArrayCritical(v468, 0);
                                                                                                                                        ReleasePrimitiveArrayCritical(v468, v482, 2);
                                                                                                                                        if ((((int)7) < v468.length) && (((int)7) >= 0)) {
                                                                                                                                            v484 = GetPrimitiveArrayCritical(v468, 0);
                                                                                                                                            ReleasePrimitiveArrayCritical(v468, v484, 2);
                                                                                                                                            if (((int)(v544 - 255)) > 0xFFFFFEFF) {
        }
                                                                                                                                            if (y5.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (y5.e == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            y5.e = 0xD54A230945632D80;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (String.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v490 = new String[(int)4];
                                                                                                                                            if (v490 == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (v94 == 0) {
                                                                                                                                                // goto LABEL_507;
                                                                                                                                            }
                                                                                                                                            if ((((int)0) < v94.length) && (((int)0) >= 0)) {
                                                                                                                                                v490[(int)0] = v94[0];
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if ((((int)1) < v94.length) && (((int)1) >= 0)) {
                                                                                                                                                    v490[(int)1] = v94[1];
                                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                                        // goto LABEL_4;
                                                                                                                                                    }
                                                                                                                                                    if ((((int)2) < v94.length) && (((int)2) >= 0)) {
                                                                                                                                                        v490[(int)2] = v94[2];
                                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        if ((((int)3) < v94.length) && (((int)3) >= 0)) {
                                                                                                                                                            v490[(int)3] = v94[3];
                                                                                                                                                            y5.w = v490;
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
                                                                                                                }
                                                                                                            }
                                                                                                            // goto LABEL_510;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (v544 == 255) {
                                                                                                } else {
                                                                                                    v291 = v544 + 1;
                                                                                                }
                                                                                            }
                                                                                            v540 = v291;
                                                                                            v510 = v94;
                                                                                            v232 = v62 + 8;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.substring == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v143 == 0) {
                                                                                                // goto LABEL_507;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(3380, v549))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v297 = NativeSupport.newString(stack);
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v549 = v297.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v299 = NewGlobalRef(v549);
                                                                                                v296 = sub_46EF4360ED20(env, 3380, v299);
                                                                                            }
                                                                                            if (self.getBytes == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if ((v143.substring(v62, v62 + 8)) == 0) {
                                                                                                // goto LABEL_507;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v205 = v143.substring(v62, v62 + 8).getBytes(v296);
                                                                                            if (v205 == 0) {
                                                                                                // goto LABEL_507;
                                                                                            }
                                                                                            if (((int)0) >= v205.length) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            v302 = GetPrimitiveArrayCritical(v205, 0);
                                                                                            ReleasePrimitiveArrayCritical(v205, v302, 2);
                                                                                            if (((int)1) >= v205.length) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            v304 = GetPrimitiveArrayCritical(v205, 0);
                                                                                            ReleasePrimitiveArrayCritical(v205, v304, 2);
                                                                                            if (((int)2) >= v205.length) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            v306 = GetPrimitiveArrayCritical(v205, 0);
                                                                                            ReleasePrimitiveArrayCritical(v205, v306, 2);
                                                                                            if (((int)3) >= v205.length) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            v308 = GetPrimitiveArrayCritical(v205, 0);
                                                                                            ReleasePrimitiveArrayCritical(v205, v308, 2);
                                                                                            if (((int)4) >= v205.length) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            v310 = GetPrimitiveArrayCritical(v205, 0);
                                                                                            ReleasePrimitiveArrayCritical(v205, v310, 2);
                                                                                            if (((int)5) >= v205.length) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            v312 = GetPrimitiveArrayCritical(v205, 0);
                                                                                            ReleasePrimitiveArrayCritical(v205, v312, 2);
                                                                                            if (((int)6) >= v205.length) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            v314 = GetPrimitiveArrayCritical(v205, 0);
                                                                                            ReleasePrimitiveArrayCritical(v205, v314, 2);
                                                                                            if ((((int)7) >= v205.length) || (((int)7) < 0)) {
                                                                                                // goto LABEL_510;
                                                                                            }
                                                                                            v316 = GetPrimitiveArrayCritical(v205, 0);
                                                                                            ReleasePrimitiveArrayCritical(v205, v316, 2);
        // [invalid target] (int)((LOWORD(*(v314 + ((int)6)))) << 8) = (LOBYTE(*(v316 + ((int)7)))) | ((int)((int)((LOWORD(*(v314 + ((int)6)))) << 8)));
                                                                                            v317 = (int)((LOWORD(*(v314 + ((int)6)))) << 8);
                                                                                            v513 = v143 + 1;
                                                                                            v517 = new byte[8];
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
                                                        // goto LABEL_510;
                                                    }
                                                }
                                                // goto LABEL_507;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v183 == 0) {
                                        // goto LABEL_507;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v107 = v183.charAt(v104);
                                    if (((int)v143) == 255) {
                                    } else {
                                        v113 = v143 + 1;
                                        v111 = v183.charAt(v104);
                                    }
                                }
                                v509 = v113;
                                v118 = v256 + 1;
                                v119 = (int)(((int)((v256 + 1) >>> 32)) >>> 32);
                                v119 = (v111 + v256) + 1;
                                if (v183 == 0) {
                                    // goto LABEL_507;
                                }
                                v72 = v94 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_507:
            // goto LABEL_508;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
