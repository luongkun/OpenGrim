package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uJ  (readable: InstantStop)
// module: Instant Stop
public class uJ extends xC {

    private rJ G; // La/rJ;
    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public uJ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef411f7540  ((La/YV;)V)
    // lift confidence: low
    public void t(YV arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray, CallStaticObjectMethodA, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, CallVoidMethodA, ExceptionCheck, ExceptionCheck, NewObjectArray
        return;
    }

    // native EA: 0x46ef4120bd30  ((La/YN;)V)
    // lift confidence: low
    public void F(YN arg0) {
            long v22;
            long v23;

        v22.m256i_i64[0] = uJ.a ^ 0x5EF785230AFB;
        v22.m256i_i64[1] = arg0;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_23:
                return;
            }
            v22.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v22.m256i_u64[1]) = *v22.m256i_i8;
            v22.m256i_i64[0] = v22.m256i_i64[2];
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v22.m256i_i64[2] = Long.valueOf(v22.m256i_u64[2]);
            v22.m256i_i32[6] = 0;
            v22.m256i_i64[2] = v22.m256i_i64[3];
            v22.m256i_i64[3] = v22.m256i_i64[2];
            v22.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self.G != 0) {
                self.G.L(v22);
                return;
            }
            // goto LABEL_23;
        }
    }

    // native EA: 0x46ef4120c110  ((La/Y5;)V)
    // lift confidence: low
    public void q(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v27;
            long v30;
            long v32;
            long v39;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v63;
            long v64;
            long v70;
            long v71;
            long v75;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            long v92;
            long v98;
            long v99;
            long v103;
            long v107;
            long v108;
            long v109;
            long v111;
            long v114;
            long v115;
            long v117;
            long v121;
            long v122;
            long v126;
            long v128;
            long v129;
            long v131;
            long v134;
            long v136;
            long v137;
            long v144;
            long v146;
            long v152;
            long v154;
            long v160;
            long v164;
            long v166;
            long v172;
            long v175;
            long v176;
            long v182;
            long v183;
            long v187;
            long v189;
            long v190;
            long v192;
            long v193;
            long v196;
            long v200;
            long v202;
            long v208;
            long v209;
            long v214;
            long v216;
            long v219;
            long v220;
            long v222;
            long v229;
            long v231;
            long v237;
            long v238;
            long v243;
            long v245;
            long v248;
            long v249;
            long v252;
            long v257;
            long v258;
            long v262;
            long v263;
            long v266;
            long v268;
            long v275;
            long v280;
            long v289;
            long v291;
            long v297;
            long v300;
            long v302;
            long v303;
            long v305;
            long v307;
            long v314;
            long v316;
            long v320;
            long v324;
            long v327;
            long v330;
            long v332;
            long v338;
            long v340;
            long v346;
            long v350;
            long v356;
            long v360;
            long v362;
            long v365;
            long v369;
            long v377;
            long v383;
            long v386;
            long v388;
            long v394;
            long v401;
            long v403;
            long v406;
            long v410;
            long v412;
            long v413;
            long v415;

        v8 = uJ.a ^ 0x1C003C91C05B;
        if (((int)(NativeSupport.raw(15462, v412))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            v413 = v30.findStatic();
            return;
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v30;
            v55[1] = "\u00d5";
            v55[2] = v53;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 15462, v61);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            // goto LABEL_17;
            // goto LABEL_99;
        }
        if (((int)(NativeSupport.raw(15463, v412))) != 0) {
            // goto LABEL_57;
        }
        // label LABEL_105:
        v108 = NativeSupport.exceptionOccurred();
        // label LABEL_106:
        v111 = env;
        if (Pl.class == 0) {
            // goto LABEL_367;
        }
        if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
            if ((v108 instanceof Pl) == 0) {
                // goto LABEL_369;
            }
            // goto LABEL_130;
        }
        // goto LABEL_108;
        v136 = env;
        v137 = NativeSupport.raw(a1, 3, Class.class, 0);
        v136 = env;
        NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
        v136 = env;
        NativeSupport.raw(a1, v137, 1, String.class);
        v136 = env;
        NativeSupport.raw(a1, v137, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_105;
        }
        v144 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        // goto LABEL_105;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_105;
        }
        v146 = env;
        if (self.findStatic == 0) {
            v108 = NativeSupport.raw(a1);
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, "a");
        v107.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Boolean.class == 0) {
            // goto LABEL_105;
        }
        v152 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_282;
        }
        v413 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v136 = env;
        if (Class.class == 0) {
            // goto LABEL_184;
        }
        v154 = NativeSupport.raw(a1, 3, Class.class, 0);
        v136 = env;
        if (Object.class == 0) {
            // goto LABEL_184;
        }
        NativeSupport.raw(a1, v154, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        v152 = env;
        if (Long.TYPE == 0) {
            // label LABEL_282:
            v108 = NativeSupport.raw(a1);
            // goto LABEL_106;
        }
        v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v154[1] = v160;
        v154[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        v164 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v136 = env;
        v166 = NativeSupport.raw(a1, 3, Object.class, 0, v154, v144);
        v166[0] = v107;
        v166[1] = "V";
        v166[2] = v164;
        v412 = InternalUtil.invokeMethodHandle();
        v412 = InternalUtil.spreadOf();
        v172 = NewGlobalRef(v412);
        v412 = sub_46EF4360ED20(a1, 15463, v172);
        // label LABEL_57:
        v63 = env;
        if (Object.class == 0) {
            v109 = NativeSupport.raw(a1);
            v111 = env;
            if (Pl.class == 0) {
                // goto LABEL_367;
            }
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                if ((v109 instanceof Pl) == 0) {
                    // goto LABEL_369;
                }
                // label LABEL_165:
                // goto LABEL_166;
            }
            // label LABEL_108:
            if (((int)(NativeSupport.raw(15467, v412))) != 0) {
                // label LABEL_109:
                v114 = env;
                if (Object.class == 0) {
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_163;
                }
                v115 = NativeSupport.raw(a1, 3, Object.class, 0);
                v115[0] = v109;
                // label LABEL_135:
                v134 = NativeSupport.exceptionOccurred();
                // label LABEL_163:
                v131 = env;
                if (Pl.class == 0) {
                    // goto LABEL_239;
                }
                if ((NativeSupport.raw(a1, v134, Pl.class)) == 0) {
                    // goto LABEL_369;
                }
                // goto LABEL_165;
                v121 = v117.method();
                v115[1] = v121;
                v122 = InternalUtil.class.method();
                v115[2] = v122;
                v126 = InternalUtil.invokeSpread();
                if (v126 != 0) {
                    Throw();
                } else {
                    v300 = env;
                    if (NullPointerException.class == 0) {
                        v129 = NativeSupport.raw(a1);
                        // goto LABEL_126;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_125;
                // goto LABEL_135;
                // label LABEL_125:
                v129 = NativeSupport.exceptionOccurred();
                // label LABEL_126:
                v131 = env;
                if (Pl.class == 0) {
                    // goto LABEL_239;
                }
                if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
                    // goto LABEL_369;
                }
                // goto LABEL_130;
            }
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            if (lookup == 0) {
                // goto LABEL_125;
            }
            v128 = Object.lookup();
            // goto LABEL_125;
            v192 = env;
            if (Class.class == 0) {
                // goto LABEL_268;
            }
            v193 = NativeSupport.raw(a1, 3, Class.class, 0);
            v192 = env;
            // label LABEL_268:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_126;
            NativeSupport.raw(a1, v193, 2, v196);
            if (methodType == 0) {
                // goto LABEL_125;
            }
            v200 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            v202 = env;
            if (self.findStatic == 0) {
                v129 = NativeSupport.raw(a1);
                // goto LABEL_126;
            }
            v401 = NativeSupport.raw(a1, "a");
            v128.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Pl.class == 0) {
                // label LABEL_283:
                NativeSupport.exceptionOccurred();
                // label LABEL_368:
                // goto LABEL_369;
            }
            v208 = env;
            v209 = NativeSupport.raw(a1, 3, Class.class, 0, v401, v200);
            v208 = env;
            NativeSupport.raw(a1, v209, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_203;
            }
            v214 = env;
            if (Long.TYPE == 0) {
                v220 = NativeSupport.raw(a1);
                // goto LABEL_320;
            }
            v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v209[1] = v216;
            v209[2] = Long.TYPE;
            // label LABEL_203:
            // label LABEL_320:
            if ((v220 instanceof Pl) == 0) {
                // goto LABEL_332;
            }
            // label LABEL_166:
            if (((int)(NativeSupport.raw(15478, v412))) != 0) {
                // goto LABEL_167;
            }
            if (Object.class == 0) {
                // goto LABEL_183;
            }
            if (lookup == 0) {
                // goto LABEL_183;
            }
            v189 = Object.lookup();
            // goto LABEL_183;
            v175 = env;
            if (Class.class == 0) {
                // goto LABEL_223;
            }
            v222 = NativeSupport.raw(a1, 3, Class.class, 0);
            v175 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
            v175 = env;
            if (String.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, v222, 1, String.class);
            v175 = env;
            if (MethodType.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, v222, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_183;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            // goto LABEL_183;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            v231 = env;
            if (self.findStatic == 0) {
                v190 = NativeSupport.raw(a1);
                // goto LABEL_224;
            }
            v403 = NativeSupport.raw(a1, "a");
            v189.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            v237 = env;
            v238 = NativeSupport.raw(a1, 3, Class.class, 0, v403, v229);
            v237 = env;
            NativeSupport.raw(a1, v238, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_222:
                v249 = NativeSupport.exceptionOccurred();
                // goto LABEL_330;
            }
            v243 = env;
            if (Long.TYPE == 0) {
                v249 = NativeSupport.raw(a1);
                // goto LABEL_330;
            }
            v245 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v238[1] = v245;
            v238[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_222;
            }
            v248 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v237 = env;
            v350 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
            v350[0] = v189;
            v350[1] = "\u00d5";
            v350[2] = v248;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v356 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 15478, v356);
            // label LABEL_167:
            v175 = env;
            v176 = NativeSupport.raw(a1, 3, Object.class, 0);
            v176[0] = v220;
            if (Long.class == 0) {
                // goto LABEL_183;
            }
            if (Long.class == 0) {
                // goto LABEL_183;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_183;
            }
            v182 = Long.valueOf();
            v176[1] = v182;
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            v183 = Long.valueOf();
            v176[2] = v183;
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_183;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_183;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_183;
            }
            v187 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (v187 != 0) {
                Throw();
                // label LABEL_183:
                v190 = NativeSupport.exceptionOccurred();
                // goto LABEL_224;
            }
            v305 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_183;
            v190 = NativeSupport.raw(a1);
            // label LABEL_224:
            v131 = env;
            if ((NativeSupport.raw(a1, v190, Pl.class)) != 0) {
                // label LABEL_226:
                // label LABEL_227:
                if (((int)(NativeSupport.raw(15482, v412))) == 0) {
                    v266 = Object.lookup();
                    return;
                    v268 = new Class[3];
                    v268[0] = MethodHandles.Lookup.class;
                    v268[1] = String.class;
                    v268[2] = MethodType.class;
                    v275 = MethodType.methodType();
                    return;
                    v266.findStatic();
                    return;
                    v280 = new Class[3];
                    v280[0] = Object.class;
                    v280[1] = Long.TYPE;
                    v280[2] = Long.TYPE;
                    v289 = MethodType.methodType();
                    v291 = new Object[3];
                    v291[0] = v266;
                    v291[1] = "\u00d5";
                    v291[2] = v289;
                    v412 = InternalUtil.invokeMethodHandle();
                    v412 = InternalUtil.spreadOf();
                    v297 = NewGlobalRef(v412);
                    v412 = sub_46EF4360ED20(a1, 15482, v297);
                }
                v252 = new Object[3];
                v252[0] = v190;
                v257 = Long.valueOf();
                v252[1] = v257;
                v258 = Long.valueOf();
                v252[2] = v258;
                v262 = InternalUtil.invokeSpread();
                if (v262 == 0) {
                    // label LABEL_269:
                    return;
                }
                v263 = env;
                // label LABEL_370:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_369:
            v263 = env;
            // goto LABEL_370;
            // label LABEL_239:
            NativeSupport.raw(a1);
            // goto LABEL_369;
            // label LABEL_223:
            v190 = NativeSupport.raw(a1);
            // goto LABEL_224;
            // goto LABEL_222;
            v249 = NativeSupport.raw(a1);
            // label LABEL_330:
            if ((v249 instanceof Pl) != 0) {
                // goto LABEL_227;
            }
            // label LABEL_332:
            v263 = env;
            // goto LABEL_370;
            // goto LABEL_283;
            v208 = env;
            v340 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
            v340[0] = v128;
            v340[1] = "\u00d5";
            v340[2] = v219;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v346 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 15467, v346);
            // goto LABEL_109;
            // goto LABEL_203;
            v220 = NativeSupport.raw(a1);
            // goto LABEL_320;
        }
        v64 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v64[0] = v249;
        v70 = Long.valueOf();
        v64[1] = v70;
        v71 = Long.valueOf();
        v64[2] = v71;
        v75 = InternalUtil.invokeSpread();
        v410 = (int)(v75.booleanValue());
        if (((int)v410) == 0) {
            // goto LABEL_98;
        }
        if (((int)(NativeSupport.raw(15470, v412))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_279;
            }
            if (lookup == 0) {
                // goto LABEL_279;
            }
            v302 = Object.lookup();
            // goto LABEL_279;
            v78 = env;
            if (Class.class == 0) {
                // goto LABEL_362;
            }
            v307 = NativeSupport.raw(a1, 3, Class.class, 0);
            v78 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, v307, 0, MethodHandles.Lookup.class);
            v78 = env;
            if (String.class == 0) {
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, v307, 1, String.class);
            v78 = env;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, v307, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_279;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            // goto LABEL_279;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_279;
            }
            v316 = env;
            if (self.findStatic == 0) {
                // goto LABEL_371;
            }
            v406 = NativeSupport.raw(a1, "a");
            v413 = v302.findStatic();
            // goto LABEL_279;
            v78 = env;
            if (Class.class == 0) {
                // goto LABEL_362;
            }
            v320 = NativeSupport.raw(a1, 2, Class.class, 0, v406, v314);
            if (Long.class == 0) {
                // goto LABEL_279;
            }
            v324 = env;
            if (Long.TYPE == 0) {
                // label LABEL_372:
                v303 = NativeSupport.raw(a1);
                // label LABEL_363:
                v111 = env;
                if ((NativeSupport.raw(a1, v303, Pl.class)) == 0) {
                    if ((v303 instanceof Pl) == 0) {
                        // goto LABEL_369;
                    }
                    // goto LABEL_226;
                }
                // label LABEL_130:
                // goto LABEL_166;
                // label LABEL_367:
                NativeSupport.raw(a1);
                // goto LABEL_368;
            }
            v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v320[0] = v327;
            v320[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_279;
            }
            v330 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            v78 = env;
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            v332 = NativeSupport.raw(a1, 3, Object.class, 0, v320);
            v332[0] = v302;
            v332[1] = "q";
            v332[2] = v330;
            if (InternalUtil.class == 0) {
                // goto LABEL_279;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_279;
            }
            v412 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_279;
            }
            v412 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            v338 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 15470, v338);
        }
        v78 = env;
        if (Object.class == 0) {
            // goto LABEL_362;
        }
        v79 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_279;
        }
        if (Long.class == 0) {
            // goto LABEL_279;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_279;
        }
        v85 = Long.valueOf();
        v79[0] = v85;
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        v86 = Long.valueOf();
        v79[1] = v86;
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_279;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_279;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_279;
        }
        v90 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (((int)(NativeSupport.raw(15474, v412))) != 0) {
            // goto LABEL_84;
        }
        // label LABEL_279:
        v303 = NativeSupport.exceptionOccurred();
        // goto LABEL_363;
        v78 = env;
        if (Class.class == 0) {
            // goto LABEL_362;
        }
        v362 = NativeSupport.raw(a1, 3, Class.class, 0);
        v78 = env;
        // label LABEL_362:
        v303 = NativeSupport.raw(a1);
        // goto LABEL_363;
        NativeSupport.raw(a1, v362, 2, v365);
        if (methodType == 0) {
            // goto LABEL_279;
        }
        v369 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        // goto LABEL_279;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_279;
        }
        v316 = env;
        NativeSupport.raw(a1, "a");
        v413 = v360.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (Boolean.class == 0) {
            // goto LABEL_279;
        }
        v324 = env;
        v415 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v78 = env;
        if (Class.class == 0) {
            // goto LABEL_362;
        }
        v377 = NativeSupport.raw(a1, 3, Class.class, 0);
        v78 = env;
        if (Object.class == 0) {
            // goto LABEL_362;
        }
        NativeSupport.raw(a1, v377, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_279;
        }
        v324 = env;
        v383 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v377[1] = v383;
        v377[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_279;
        }
        v386 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        v78 = env;
        v388 = NativeSupport.raw(a1, 3, Object.class, 0, v377, v369);
        v388[0] = v360;
        v388[1] = "V";
        v388[2] = v386;
        v412 = InternalUtil.invokeMethodHandle();
        v412 = InternalUtil.spreadOf();
        v394 = NewGlobalRef(v412);
        v412 = sub_46EF4360ED20(a1, 15474, v394);
        // label LABEL_84:
        v78 = env;
        v92 = NativeSupport.raw(a1, 3, Object.class, 0, v79);
        v92[0] = v90;
        v98 = Long.valueOf();
        v92[1] = v98;
        v99 = Long.valueOf();
        v92[2] = v99;
        v103 = InternalUtil.invokeSpread();
        v410 = (int)(v103.booleanValue());
        if (((int)v410) != 0) {
            return;
        }
        // label LABEL_98:
        // label LABEL_17:
        return;
        v27 = Long.valueOf(uJ.a ^ 0x67794567D832);
        // [invalid target] uJ.a ^ 0x67794567D832[0] = /*value unresolved*/ null;
        if (self.G != 0) {
            self.G.N(uJ.a ^ 0x67794567D832);
            return;
        }
        // goto LABEL_269;
        // label LABEL_99:
        // goto LABEL_17;
        // goto LABEL_279;
        // goto LABEL_362;
        // goto LABEL_279;
        // goto LABEL_362;
        // goto LABEL_372;
        // label LABEL_371:
        v303 = NativeSupport.raw(a1);
        // goto LABEL_363;
        // goto LABEL_105;
        // goto LABEL_105;
        // label LABEL_184:
        v108 = NativeSupport.raw(a1);
        // goto LABEL_106;
    }

    // native EA: 0x46ef412107c0  ((La/Ya;)V)
    // lift confidence: low
    public void C(Ya arg0) {
            long v13;

        v13 = Long.valueOf(uJ.a ^ 0x67794567D832);
        // [invalid target] uJ.a ^ 0x67794567D832[0] = /*value unresolved*/ null;
        if (self.G != 0) {
            self.G.N(uJ.a ^ 0x67794567D832);
        }
    }

    // native EA: 0x46ef41210b40  ((La/Yr;)V)
    // lift confidence: low
    public void p(Yr arg0) {
            long v13;

        v13 = Long.valueOf(uJ.a ^ 0x67794567D832);
        // [invalid target] uJ.a ^ 0x67794567D832[0] = /*value unresolved*/ null;
        if (self.G != 0) {
            self.G.N(uJ.a ^ 0x67794567D832);
        }
    }

    // native EA: 0x46ef41210ec0  (()V)
    // lift confidence: low
    public void W() {
            long v16;

        super.W();
        v16 = Long.valueOf(uJ.a ^ 0x67794567D832);
        // [invalid target] uJ.a ^ 0x67794567D832[0] = /*value unresolved*/ null;
        if (self.G != 0) {
            self.G.N(uJ.a ^ 0x67794567D832);
            return;
        }
        // goto LABEL_22;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef412112f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41211300  ((JJ)I)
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
        if (uJ.class == 0) {
            // goto LABEL_138;
        }
        if (uJ.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uJ.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uJ.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uJ.d[0] != 0) {
            // goto LABEL_7;
        }
        if (uJ.class == 0) {
            // goto LABEL_138;
        }
        if (uJ.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uJ.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uJ.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uJ.c[0] != 0) && ((uJ.c[0] instanceof String) != 0)) {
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
                    v62 = ((-9) + ((v5 >> 35) & 0x7F)) + ((((-9) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uJ.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uJ.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uJ.c[0].toCharArray();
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
                        if (uJ.class == 0) {
                            break;
                        }
                        if (uJ.d == 0) {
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
                        if (uJ.d == 0) {
                            // goto LABEL_135;
                        }
                        uJ.d[(int)v6] = v50;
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

    // native EA: 0x46ef412121c0  (()V)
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
            long v76;
            long v78;
            long v80;
            long v82;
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
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            Object[] v252 = new Object[3];
            Object[] v255 = new Object[3];
            Object[] v257 = new Object[4];
            Object[] v259 = new Object[5];
            Object[] v262 = new Object[5];
            Object[] v265 = new Object[5];
            Object[] v268 = new Object[5];
            Object[] v271 = new Object[5];
            Object[] v274 = new Object[5];
            Object[] v277 = new Object[5];
            Object[] v279 = new Object[8];
            Object[] v282 = new Object[8];
            Object[] v285 = new Object[8];
            Object[] v288 = new Object[8];
            Object[] v291 = new Object[8];
            Object[] v294 = new Object[4];
            Object[] v295 = new Object[4];
            Object[] v296 = new Object[8];
            Object[] v298 = new Object[6];
            Object[] v299 = new Object[6];
            Object[] v300 = new Object[6];
            Object[] v301 = new Object[11];

        if (((int)(NativeSupport.raw(15492, v204))) != 0) {
            if (uJ.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x6D006E00170064);
            v204 = v38.intern();
            v40 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(env, 15492, v40);
            if (uJ.c != 0) {
                // label LABEL_7:
                uJ.c[0] = v204;
                uJ.c[1] = Float.TYPE;
                if (((int)(NativeSupport.raw(15493, v203))) != 0) {
                    if (uJ.d != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v203 = v42.intern();
                    v44 = NewGlobalRef(v203);
                    v203 = sub_46EF4360ED20(env, 15493, v44);
                    if (uJ.d != 0) {
                        // label LABEL_17:
                        uJ.d[1] = v203;
                        if (((int)(NativeSupport.raw(15494, v202))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x69007D00720024);
                            v202 = v45.intern();
                            v47 = NewGlobalRef(v202);
                            v202 = sub_46EF4360ED20(env, 15494, v47);
                        }
                        uJ.c[2] = v202;
                        if (((int)(NativeSupport.raw(15496, v201))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x2003B0045002D);
                            v201 = v48.intern();
                            v50 = NewGlobalRef(v201);
                            v201 = sub_46EF4360ED20(env, 15496, v50);
                        }
                        uJ.c[3] = v201;
                        if (((int)(NativeSupport.raw(15497, v200))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x67002F00590012);
                            v200 = v51.intern();
                            v53 = NewGlobalRef(v200);
                            v200 = sub_46EF4360ED20(env, 15497, v53);
                        }
                        uJ.c[4] = v200;
                        uJ.c[5] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(15498, v199))) != 0) {
                            if (uJ.d != 0) {
                                // goto LABEL_36;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v199 = v54.intern();
                            v56 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(env, 15498, v56);
                            if (uJ.d != 0) {
                                // label LABEL_36:
                                uJ.d[5] = v199;
                                uJ.c[6] = Void.TYPE;
                                if (((int)(NativeSupport.raw(15500, v198))) != 0) {
                                    if (uJ.d != 0) {
                                        // label LABEL_46:
                                        uJ.d[6] = v198;
                                        if (((int)(NativeSupport.raw(15501, v197))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v60 = NativeSupport.newString(&0x65002C00540026);
                                            v197 = v60.intern();
                                            v62 = NewGlobalRef(v197);
                                            v197 = sub_46EF4360ED20(env, 15501, v62);
                                        }
                                        uJ.c[7] = v197;
                                        if (((int)(NativeSupport.raw(15502, v196))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v63 = NativeSupport.newString(&0x40018004B0001);
                                            v196 = v63.intern();
                                            v65 = NewGlobalRef(v196);
                                            v196 = sub_46EF4360ED20(env, 15502, v65);
                                        }
                                        uJ.c[8] = v196;
                                        if (((int)(NativeSupport.raw(15503, v195))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x2E0011001B0023);
                                            v195 = v66.intern();
                                            v68 = NewGlobalRef(v195);
                                            v195 = sub_46EF4360ED20(env, 15503, v68);
                                        }
                                        uJ.c[9] = v195;
                                        if (((int)(NativeSupport.raw(15504, v194))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x350041002F002C);
                                            v194 = v69.intern();
                                            v71 = NewGlobalRef(v194);
                                            v194 = sub_46EF4360ED20(env, 15504, v71);
                                        }
                                        uJ.c[10] = v194;
                                        if (((int)(NativeSupport.raw(15506, v193))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&7733307);
                                            v193 = v72.intern();
                                            v74 = NewGlobalRef(v193);
                                            v193 = sub_46EF4360ED20(env, 15506, v74);
                                        }
                                        uJ.c[11] = v193;
                                        if (((int)(NativeSupport.raw(15507, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x50003900020057);
                                            v192 = v76.intern();
                                            v78 = NewGlobalRef(v192);
                                            v192 = sub_46EF4360ED20(env, 15507, v78);
                                        }
                                        uJ.c[12] = v192;
                                        if (((int)(NativeSupport.raw(15508, v191))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x160026001E0026);
                                            v191 = v80.intern();
                                            v82 = NewGlobalRef(v191);
                                            v191 = sub_46EF4360ED20(env, 15508, v82);
                                        }
                                        uJ.c[13] = v191;
                                        uJ.c[14] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(15510, v190))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v91 = NativeSupport.newString(stack);
                                            v190 = v91.intern();
                                            v93 = NewGlobalRef(v190);
                                            v190 = sub_46EF4360ED20(env, 15510, v93);
                                        }
                                        if (uJ.d != 0) {
                                            uJ.d[14] = v190;
                                            if (((int)(NativeSupport.raw(15511, v189))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x3A000C00010029);
                                                v189 = v95.intern();
                                                v97 = NewGlobalRef(v189);
                                                v189 = sub_46EF4360ED20(env, 15511, v97);
                                            }
                                            uJ.c[15] = v189;
                                            if (((int)(NativeSupport.raw(15512, v188))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v99 = NativeSupport.newString(stack);
                                                v188 = v99.intern();
                                                v101 = NewGlobalRef(v188);
                                                v188 = sub_46EF4360ED20(env, 15512, v101);
                                            }
                                            uJ.c[16] = v188;
                                            if (((int)(NativeSupport.raw(15513, v187))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v187 = v103.intern();
                                                v105 = NewGlobalRef(v187);
                                                v187 = sub_46EF4360ED20(env, 15513, v105);
                                            }
                                            uJ.c[17] = v187;
                                            if (((int)(NativeSupport.raw(15514, v186))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v186 = v107.intern();
                                                v109 = NewGlobalRef(v186);
                                                v186 = sub_46EF4360ED20(env, 15514, v109);
                                            }
                                            uJ.c[18] = v186;
                                            if (((int)(NativeSupport.raw(15515, v185))) != 0) {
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
                                                v111 = NativeSupport.newString(stack);
                                                v185 = v111.intern();
                                                v113 = NewGlobalRef(v185);
                                                v185 = sub_46EF4360ED20(env, 15515, v113);
                                            }
                                            uJ.c[19] = v185;
                                            if (((int)(NativeSupport.raw(15516, v184))) != 0) {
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
                                                v115 = NativeSupport.newString(stack);
                                                v184 = v115.intern();
                                                v117 = NewGlobalRef(v184);
                                                v184 = sub_46EF4360ED20(env, 15516, v117);
                                            }
                                            uJ.c[20] = v184;
                                            if (((int)(NativeSupport.raw(15517, v183))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v183 = v119.intern();
                                                v121 = NewGlobalRef(v183);
                                                v183 = sub_46EF4360ED20(env, 15517, v121);
                                            }
                                            uJ.c[21] = v183;
                                            if (((int)(NativeSupport.raw(15518, v182))) != 0) {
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
                                                v123 = NativeSupport.newString(stack);
                                                v182 = v123.intern();
                                                v125 = NewGlobalRef(v182);
                                                v182 = sub_46EF4360ED20(env, 15518, v125);
                                            }
                                            uJ.c[22] = v182;
                                            if (((int)(NativeSupport.raw(15519, v181))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v181 = v127.intern();
                                                v129 = NewGlobalRef(v181);
                                                v181 = sub_46EF4360ED20(env, 15519, v129);
                                            }
                                            uJ.c[23] = v181;
                                            if (((int)(NativeSupport.raw(15521, v180))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v180 = v131.intern();
                                                v133 = NewGlobalRef(v180);
                                                v180 = sub_46EF4360ED20(env, 15521, v133);
                                            }
                                            uJ.c[24] = v180;
                                            if (((int)(NativeSupport.raw(15522, v179))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v179 = v135.intern();
                                                v137 = NewGlobalRef(v179);
                                                v179 = sub_46EF4360ED20(env, 15522, v137);
                                            }
                                            uJ.c[25] = v179;
                                            if (((int)(NativeSupport.raw(15524, v178))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v178 = v139.intern();
                                                v141 = NewGlobalRef(v178);
                                                v178 = sub_46EF4360ED20(env, 15524, v141);
                                            }
                                            uJ.c[26] = v178;
                                            if (((int)(NativeSupport.raw(15525, v177))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v143 = NativeSupport.newString(stack);
                                                v177 = v143.intern();
                                                v145 = NewGlobalRef(v177);
                                                v177 = sub_46EF4360ED20(env, 15525, v145);
                                            }
                                            uJ.c[27] = v177;
                                            if (((int)(NativeSupport.raw(15526, v176))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v176 = v147.intern();
                                                v149 = NewGlobalRef(v176);
                                                v176 = sub_46EF4360ED20(env, 15526, v149);
                                            }
                                            uJ.c[28] = v176;
                                            if (((int)(NativeSupport.raw(15527, v175))) != 0) {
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
                                                v151 = NativeSupport.newString(stack);
                                                v175 = v151.intern();
                                                v153 = NewGlobalRef(v175);
                                                v175 = sub_46EF4360ED20(env, 15527, v153);
                                            }
                                            uJ.c[29] = v175;
                                            if (((int)(NativeSupport.raw(15528, v174))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v174 = v155.intern();
                                                v157 = NewGlobalRef(v174);
                                                v174 = sub_46EF4360ED20(env, 15528, v157);
                                            }
                                            uJ.c[30] = v174;
                                            if (((int)(NativeSupport.raw(15529, v173))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v173 = v159.intern();
                                                v161 = NewGlobalRef(v173);
                                                v173 = sub_46EF4360ED20(env, 15529, v161);
                                            }
                                            uJ.c[31] = v173;
                                            if (((int)(NativeSupport.raw(15530, v172))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v172 = v163.intern();
                                                v165 = NewGlobalRef(v172);
                                                v172 = sub_46EF4360ED20(env, 15530, v165);
                                            }
                                            uJ.c[32] = v172;
                                            if (((int)(NativeSupport.raw(15531, v171))) != 0) {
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
                                                v167 = NativeSupport.newString(stack);
                                                v171 = v167.intern();
                                                v169 = NewGlobalRef(v171);
                                                v171 = sub_46EF4360ED20(env, 15531, v169);
                                            }
                                            uJ.c[33] = v171;
                                            return;
                                        }
                                        // label LABEL_149:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v198 = v57.intern();
                                    v59 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 15500, v59);
                                    if (uJ.d != 0) {
                                        // goto LABEL_46;
                                    }
                                }
                                // goto LABEL_149;
                            }
                        }
                        // goto LABEL_149;
                    }
                }
                // goto LABEL_149;
            }
        }
        // goto LABEL_149;
    }

    // native EA: 0x46ef41215c90  ((JJ)Ljava/lang/Class;)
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

        v53 = uJ.a(arg0);
        v54 = v53;
        if (uJ.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uJ.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uJ.c[0] == 0) || (v15 = uJ.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uJ.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uJ.class == 0) {
            // goto LABEL_41;
        }
        if (uJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uJ.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uJ.class, uJ.d);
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
        if (uJ.class == 0) {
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
        if (uJ.class == 0) {
            // goto LABEL_41;
        }
        if (uJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uJ.class, uJ.c);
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

    // native EA: 0x46ef41216470  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef412168f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uJ.class == 0) {
            // goto LABEL_4;
        }
        if (uJ.a == 0) {
            // goto LABEL_4;
        }
        v30 = uJ.a(arg0);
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
                if (uJ.class == 0) {
                    // goto LABEL_4;
                }
                if (uJ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uJ.b(v30);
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

    // native EA: 0x46ef41216cd0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uJ.class == 0) {
            // goto LABEL_4;
        }
        if (uJ.a == 0) {
            // goto LABEL_4;
        }
        v150 = uJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uJ.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uJ.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uJ.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uJ.c[0] != 0) {
            v16 = uJ.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uJ.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uJ.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uJ.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uJ.d[0] != 0) {
                        v150 = uJ.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uJ.d[0] != 0) {
                            v150 = uJ.d[0].substring(v151);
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
                            if (uJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uJ.b(v150);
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
                            if (uJ.d[0] != 0) {
                                v150 = uJ.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uJ.d[0] != 0) {
                                    v150 = uJ.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uJ.d[0] != 0) {
                                        v150 = uJ.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uJ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uJ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uJ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uJ.c == 0) {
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
                                                if (uJ.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uJ.c[(int)v151] = v124;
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
                                                        if (uJ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uJ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uJ.b(v150);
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
                                            if (uJ.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uJ.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(15520, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 15520, v94);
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
                                                if (((int)(NativeSupport.raw(15523, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 15523, v148);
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
                                            if (uJ.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uJ.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uJ.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uJ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uJ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uJ.b(&0x43025D2BD5C11);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uJ.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uJ.class == 0) {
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
        v108 = uJ.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uJ.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uJ.c[0].getKey();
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

    // native EA: 0x46ef41218cb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41219430  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uJ.class == 0) {
            // goto LABEL_4;
        }
        if (uJ.a == 0) {
            // goto LABEL_4;
        }
        v37 = uJ.a(arg0);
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
                if (uJ.class == 0) {
                    // goto LABEL_4;
                }
                if (uJ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uJ.b(v37);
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

    // native EA: 0x46ef41219890  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uJ.class == 0) {
            // goto LABEL_4;
        }
        if (uJ.a == 0) {
            // goto LABEL_4;
        }
        v315 = uJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uJ.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uJ.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uJ.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uJ.c[0] == 0) || (v16 = uJ.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uJ.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uJ.c[0] != 0) {
                v315 = uJ.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (uJ.class == 0) {
            // goto LABEL_4;
        }
        if (uJ.b == 0) {
            // goto LABEL_4;
        }
        v315 = uJ.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (uJ.class == 0) {
                    // goto LABEL_4;
                }
                if (uJ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uJ.b(v315);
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
        if (uJ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uJ.a == 0) {
                // goto LABEL_4;
            }
            v315 = uJ.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(15532, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 15532, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = uJ.b(&0x43025D2BD5C11);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (uJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uJ.b(v315);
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
                        if (uJ.c == 0) {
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
                        if (uJ.c == 0) {
                            // goto LABEL_289;
                        }
                        uJ.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(15533, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 15533, v172);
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
                        if (((int)(NativeSupport.raw(15534, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 15534, v197);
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
                        if (uJ.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uJ.c[0].getName();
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
                        if (uJ.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uJ.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(15535, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 15535, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (uJ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uJ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uJ.b(&0x43025D2BD5C11);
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
            if (uJ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef4121cdb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 211)) > 0x27) || (, !(_bittest64(&0xC000000001, (int)(v139 + 45))))) {
            if (((int)v139) != 113) {
                if (uJ.class == 0) {
                    // goto LABEL_19;
                }
                if (uJ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (uJ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, uJ.class, uJ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (uJ.c == 0) {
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
                v139 = NativeSupport.raw(a1, uJ.class, uJ.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (uJ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, uJ.class, uJ.a, arg4);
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
                                    if (v139 == 213) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 86) {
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
        if (uJ.class == 0) {
            // goto LABEL_19;
        }
        if (uJ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, uJ.class, uJ.c, arg4);
        v20 = env;
        if (uJ.c == 0) {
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
        v139 = NativeSupport.raw(a1, uJ.class, uJ.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (uJ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, uJ.class, uJ.a, arg4);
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
                            case 113:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 250:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 211:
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
        if (((int)(NativeSupport.raw(15538, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 15538, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(15540, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 15540, v111);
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
        if (((int)(NativeSupport.raw(15541, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 15541, v114);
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

    // native EA: 0x46ef4121ebf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uJ.a(arg0);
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

    // native EA: 0x46ef4121f2a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uJ.class == 0) {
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
        if (uJ.class == 0) {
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
        if (((int)(NativeSupport.raw(15536, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 15536, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(15537, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 15537, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(15539, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 15539, v79);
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
            super.<init>(v86, uJ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41220450  (()V)
    // lift confidence: low
    private static void _b65a4ee87155ba6dc5523cc22e102bd6() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v64;
            long v72;
            long v75;
            long v78;
            long v81;
            long v87;
            int v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v113;
            byte v121;
            byte v122;
            byte v123;
            long v127;
            long v128;
            long v134;
            int v135;
            Object[] v137 = new Object[4];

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
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.tA == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uJ.class == 0) {
            // goto LABEL_4;
        }
        if (uJ.a == 0) {
            // goto LABEL_4;
        }
        uJ.a = odd.tA(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (uJ.c == 0) {
            // goto LABEL_4;
        }
        uJ.c = new Object[(int)34];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (uJ.d == 0) {
            // goto LABEL_4;
        }
        uJ.d = new String[(int)34];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uJ.a == 0) {
            // goto LABEL_4;
        }
        uJ.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uJ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = uJ.a ^ 0x41CFFF0E0507;
        if (((int)(NativeSupport.raw(15542, v128))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v128 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v128);
            v24 = sub_46EF4360ED20(env, 15542, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(15544, v127))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v127 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v127);
            v29 = sub_46EF4360ED20(env, 15544, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(uJ.a);
            v113 = (int)(((int)(v35 >>> 32)) >>> 32);
            v113 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_124:
                // label LABEL_122:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v113);
            while (1) {
                v113 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_124;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v113);
                if (0 >= 0xFF) {
                    v134 = Cipher.getInstance(v24);
                    v135 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v135;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v58 == 0) {
                        break;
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
                    if (v134 == 0) {
                        break;
                    }
                    v134.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v64 = new byte[8];
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_124;
                    }
                    v123 = (int)(SHIBYTE(0xFE4850DF2F0B81EC));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0xFE4850DF2F0B81EC));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0xFE4850DF2F0B81EC));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0xFE4850DF2F0B81EC >>> 32);
                    v72 = SBYTE4(0xFE4850DF2F0B81EC);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0xFE4850DF2F0B81EC >> 24;
                    v75 = SBYTE3(0xFE4850DF2F0B81EC);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0xFE4850DF2F0B81EC >> 16;
                    v78 = SBYTE2(0xFE4850DF2F0B81EC);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0xFE4850DF2F0B81EC >> 8;
                    v81 = SBYTE1(0xFE4850DF2F0B81EC);
                    if (((int)6) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                    if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0xFE4850DF2F0B81EC);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v28 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v87 = v28.doFinal(v64);
                    if ((v28.doFinal(v64)) == 0) {
                        break;
                    }
                    v88 = v28.doFinal(v64).length;
                    if ((((int)0) < v88) && (((int)0) >= 0)) {
                        v89 = GetPrimitiveArrayCritical(v87, 0);
                        ReleasePrimitiveArrayCritical(v87, v89, 2);
                        if ((((int)1) < v87.length) && (((int)1) >= 0)) {
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if ((((int)2) < v87.length) && (((int)2) >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v87, 0);
                                ReleasePrimitiveArrayCritical(v87, v93, 2);
                                if ((((int)3) < v87.length) && (((int)3) >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v87, 0);
                                    ReleasePrimitiveArrayCritical(v87, v95, 2);
                                    if ((((int)4) < v87.length) && (((int)4) >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v87, 0);
                                        ReleasePrimitiveArrayCritical(v87, v97, 2);
                                        if ((((int)5) < v87.length) && (((int)5) >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v87, 0);
                                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                                            if ((((int)6) < v87.length) && (((int)6) >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v87, 0);
                                                ReleasePrimitiveArrayCritical(v87, v101, 2);
                                                if ((((int)7) < v87.length) && (((int)7) >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v87, 0);
                                                    ReleasePrimitiveArrayCritical(v87, v103, 2);
                                                    if ((v48 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    uJ.b = 0xFE4850DF2F0B81EC;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_124;
                }
            }
            // label LABEL_121:
            // goto LABEL_122;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
