package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/LX
public class LX {

    private List w; // Ljava/util/List;
    private xk n; // La/xk;
    private static int I; // I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public LX(int arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3be5d600  ((Ljava/lang/Class;)La/xk;)
    // lift confidence: low
    public xk v(Class arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v30;
            long v34;
            long v40;
            long v44;
            long v50;
            long v52;
            long v53;
            long v60;
            long v62;
            long v68;
            long v70;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v94;
            long v95;
            long v99;
            long v102;
            long v104;
            long v105;
            long v112;
            long v120;
            long v124;
            long v129;
            long v132;
            long v134;
            long v140;
            long v142;
            long v146;
            long v152;
            long v153;
            long v158;
            long v159;
            long v161;
            long v163;
            long v170;
            long v178;
            long v184;
            long v187;
            long v189;
            long v195;
            long v197;
            long v198;
            long v200;
            long v203;
            long v210;
            long v212;
            long v217;
            long v218;
            long v222;
            long v223;
            long v226;
            long v228;
            long v235;
            long v240;
            long v249;
            long v251;
            long v257;
            long v259;
            long v264;
            long v275;
            long v276;
            long v278;
            long v281;
            long v285;
            long v293;
            long v299;
            long v301;
            long v305;
            long v311;
            long v314;
            long v318;
            long v328;
            long v330;
            long v332;
            long v335;
            long v338;
            long v346;
            long v351;
            long v353;
            long v357;
            long v363;
            long v364;
            long v367;
            long v368;
            long v370;
            long v372;
            long v380;
            long v381;
            long v384;
            long v385;
            long v387;
            long v388;
            long v389;
            long v390;
            long v393;
            long v394;

        v9 = LX.a ^ 0x6BE9B076BA34;
        if (((int)(NativeSupport.raw(78466, v387))) == 0) {
            v161 = Object.lookup();
            return null;
            v163 = new Class[3];
            v163[0] = MethodHandles.Lookup.class;
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v170 = MethodType.methodType();
            v161.findStatic();
            v178 = new Class[2];
            v184 = GetStaticObjectField(Long.class);
            v178[0] = v184;
            v178[1] = Long.TYPE;
            v187 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v161;
            v189[1] = "\u00fb";
            v189[2] = v187;
            v387 = InternalUtil.invokeMethodHandle();
            v387 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v387);
            v387 = sub_46EF4360ED20(a1, 78466, v195);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v384 = v21.intValue();
        v394 = v384;
        if (self == 0) {
            v197 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
        }
        if (LX.class == 0) {
            // goto LABEL_192;
        }
        if (self.w == 0) {
            // goto LABEL_192;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (List.class == 0) {
            // goto LABEL_192;
        }
        if (self.stream == 0) {
            // goto LABEL_192;
        }
        if (self.w == 0) {
            // goto LABEL_189;
        }
        v384 = self.w.stream();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (Objects.class == 0) {
            // goto LABEL_192;
        }
        if (Objects.class == 0) {
            // goto LABEL_192;
        }
        v28 = env;
        if (Objects.requireNonNull == 0) {
            // goto LABEL_237;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (((int)(NativeSupport.raw(78467, v387))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            if (lookup == 0) {
                // goto LABEL_182;
            }
            v259 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Boolean.class == 0) {
                // goto LABEL_182;
            }
            v68 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_322;
            }
            v264 = NativeSupport.raw(a1, 1, Class.class, 0);
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v264, 0, Object.class);
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_182;
            }
            v393 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Class.class == 0) {
                // goto LABEL_182;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_182;
            }
            v68 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v275 = env;
            v276 = NativeSupport.raw(a1, 1, Class.class, 0);
            v276[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            v367 = (int)(((int)(v276 >>> 32)) >>> 32);
            v278 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v62 = env;
            if (LX.class == 0) {
                // goto LABEL_323;
            }
            v380 = NativeSupport.raw(a1, "isInstance");
            v367 = 5;
            v388 = MethodHandleNatives.linkMethodHandleConstant();
            v68 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_282:
                v200 = NativeSupport.raw(a1);
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v281 = new Class[1];
            v52 = env;
            if (xk.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v281, 0, xk.class);
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            v389 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v198 = env;
            if (CallSite.class == 0) {
                // goto LABEL_183;
            }
            v285 = NativeSupport.raw(a1, 6, Class.class, 0, v281);
            v52 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
            v52 = env;
            if (String.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v285, 1, String.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v285, 2, MethodType.class);
            v285[3] = MethodType.class;
            v52 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v285, 4, MethodHandle.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v285, 5, MethodType.class);
            v293 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            // goto LABEL_182;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            v62 = env;
            if (self.findStatic == 0) {
                // label LABEL_323:
                v200 = NativeSupport.raw(a1);
                // label LABEL_184:
                v203 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v200, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_186;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v200);
                return null;
            }
            v368 = NativeSupport.raw(a1, "metafactory");
            v390 = v259.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v198 = env;
            if (Predicate.class == 0) {
                // goto LABEL_183;
            }
            v299 = NativeSupport.raw(a1, 1, Class.class, 0, v368, v293);
            v299[0] = Class.class;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            v301 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_322;
            }
            v305 = NativeSupport.raw(a1, 6, Object.class, 0, v299);
            v305[0] = v259;
            v305[1] = "test";
            v305[2] = v301;
            v305[3] = v393;
            v305[4] = v388;
            v305[5] = v389;
            if (InternalUtil.class == 0) {
                // goto LABEL_182;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_182;
            }
            v387 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_182;
            }
            v387 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v311 = NewGlobalRef(v387);
            v387 = sub_46EF4360ED20(a1, 78467, v311);
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_237;
        }
        v30 = NativeSupport.raw(a1, 1, Object.class, 0);
        v30[0] = arg0;
        if (InternalUtil.class == 0) {
            // goto LABEL_192;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_192;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_192;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (Stream.class == 0) {
            // goto LABEL_192;
        }
        if (self.filter == 0) {
            // goto LABEL_192;
        }
        if (v384 == 0) {
            // goto LABEL_189;
        }
        v384 = v384.filter(v34);
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (Objects.class == 0) {
            // goto LABEL_192;
        }
        if (Objects.class == 0) {
            // goto LABEL_192;
        }
        v28 = env;
        if (Objects.requireNonNull == 0) {
            // goto LABEL_237;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (((int)(NativeSupport.raw(78468, v387))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            if (lookup == 0) {
                // goto LABEL_182;
            }
            v314 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_322;
            }
            v318 = NativeSupport.raw(a1, 1, Class.class, 0);
            v318[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_182;
            }
            v389 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Class.class == 0) {
                // goto LABEL_182;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_182;
            }
            v198 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_183;
            }
            v328 = NativeSupport.raw(a1, 1, Class.class, 0);
            v328[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            v370 = (int)(((int)(v328 >>> 32)) >>> 32);
            v330 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v62 = env;
            if (LX.class == 0) {
                // goto LABEL_323;
            }
            v381 = NativeSupport.raw(a1, "cast");
            v370 = 5;
            v332 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v52 = env;
            if (xk.class == 0) {
                // goto LABEL_322;
            }
            v335 = NativeSupport.raw(a1, 1, Class.class, 0, v370, Class.class, v381, v330);
            v335[0] = xk.class;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            v393 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v198 = env;
            if (CallSite.class == 0) {
                // goto LABEL_183;
            }
            v338 = NativeSupport.raw(a1, 6, Class.class, 0, v335);
            v52 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v338, 0, MethodHandles.Lookup.class);
            v52 = env;
            if (String.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v338, 1, String.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v338, 2, MethodType.class);
            v338[3] = MethodType.class;
            v52 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v338, 4, MethodHandle.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, v338, 5, MethodType.class);
            v346 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            // goto LABEL_182;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            v62 = env;
            if (self.findStatic == 0) {
                // goto LABEL_323;
            }
            v372 = NativeSupport.raw(a1, "metafactory");
            v390 = v314.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v198 = env;
            if (Function.class == 0) {
                // goto LABEL_183;
            }
            v351 = NativeSupport.raw(a1, 1, Class.class, 0, v372, v346);
            v351[0] = Class.class;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            v353 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_322;
            }
            v357 = NativeSupport.raw(a1, 6, Object.class, 0, v351);
            v357[0] = v314;
            v357[1] = "apply";
            v357[2] = v353;
            v357[3] = v389;
            v357[4] = v332;
            v357[5] = v393;
            if (InternalUtil.class == 0) {
                // goto LABEL_182;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_182;
            }
            v387 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_182;
            }
            v387 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v363 = NewGlobalRef(v387);
            v387 = sub_46EF4360ED20(a1, 78468, v363);
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_237;
        }
        v40 = NativeSupport.raw(a1, 1, Object.class, 0);
        v40[0] = arg0;
        if (InternalUtil.class == 0) {
            // goto LABEL_192;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_192;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_192;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (Stream.class == 0) {
            // goto LABEL_192;
        }
        if (self.map == 0) {
            // goto LABEL_192;
        }
        if (v384 == 0) {
            // goto LABEL_189;
        }
        v384 = v384.map(v44);
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (self.findFirst == 0) {
            // goto LABEL_192;
        }
        if (v384 == 0) {
            // goto LABEL_189;
        }
        v384 = v384.findFirst();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (Optional.class == 0) {
            // goto LABEL_192;
        }
        if (self.orElseThrow == 0) {
            // goto LABEL_192;
        }
        if (v384 != 0) {
            v384 = v384.orElseThrow();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (xk.class == 0) {
                // goto LABEL_192;
            }
            if ((v384 instanceof xk) != 0) {
                if (((int)(NativeSupport.raw(78469, v387))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_182;
                    }
                    if (lookup == 0) {
                        // goto LABEL_182;
                    }
                    v50 = Object.lookup();
                    // goto LABEL_182;
                    v52 = env;
                    if (Class.class == 0) {
                        // goto LABEL_322;
                    }
                    v53 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v52 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_322;
                    }
                    NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
                    v52 = env;
                    if (String.class == 0) {
                        // goto LABEL_322;
                    }
                    NativeSupport.raw(a1, v53, 1, String.class);
                    v52 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_322;
                    }
                    NativeSupport.raw(a1, v53, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_182;
                    }
                    v60 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_182;
                    }
                    // goto LABEL_182;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_182;
                    }
                    v62 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_323;
                    }
                    NativeSupport.raw(a1, "a");
                    v50.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_182;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_182;
                    }
                    v68 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_281;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v52 = env;
                    if (Class.class == 0) {
                        // goto LABEL_322;
                    }
                    v70 = NativeSupport.raw(a1, 2, Class.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_182;
                    }
                    v68 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_281;
                    }
                    v75 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v70[0] = v75;
                    v70[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_182;
                    }
                    v78 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_182;
                    }
                    v52 = env;
                    if (Object.class == 0) {
                        // goto LABEL_322;
                    }
                    v80 = NativeSupport.raw(a1, 3, Object.class, 0, v70, v60);
                    v80[0] = v50;
                    v80[1] = "\u00fb";
                    v80[2] = v78;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_182;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_182;
                    }
                    v387 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_182;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_182;
                    }
                    v387 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_182;
                    }
                    v86 = NewGlobalRef(v387);
                    v387 = sub_46EF4360ED20(a1, 78469, v86);
                }
                v28 = env;
                v88 = NativeSupport.raw(a1, 2, Object.class, 0);
                v94 = Long.valueOf();
                v88[0] = v94;
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                v95 = Long.valueOf();
                v88[1] = v95;
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                v99 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                v385 = (int)(v99.booleanValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                if (((int)v385) == 0) {
                    return null;
                }
                v385 = v394 + 1;
                if (((int)(NativeSupport.raw(78470, v387))) != 0) {
                    // label LABEL_138:
                    v28 = env;
                    v142 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v146 = Integer.valueOf();
                    v142[0] = v146;
                    v152 = Long.valueOf();
                    v142[1] = v152;
                    v153 = Long.valueOf();
                    v142[2] = v153;
                    InternalUtil.invokeSpread();
                    v158 = env;
                    if (NativeSupport.hasException()) {
                        v159 = NativeSupport.raw(a1);
                        // goto LABEL_194;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return null;
                    }
                    // goto LABEL_192;
                    // goto LABEL_237;
                }
                if (lookup == 0) {
                    // goto LABEL_324;
                }
                v102 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                v104 = env;
                v105 = NativeSupport.raw(a1, 3, Class.class, 0);
                v104 = env;
                NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
                v52 = env;
                if (String.class == 0) {
                    // goto LABEL_322;
                }
                NativeSupport.raw(a1, v105, 1, String.class);
                v52 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_322;
                }
                NativeSupport.raw(a1, v105, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_182;
                }
                v112 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                // goto LABEL_182;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_182;
                }
                v62 = env;
                NativeSupport.raw(a1, "a");
                v102.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                if (Void.class == 0) {
                    // goto LABEL_182;
                }
                v68 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v52 = env;
                v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_182;
                }
                v68 = env;
                v124 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v120[0] = v124;
                if (Long.class == 0) {
                    // goto LABEL_182;
                }
                v68 = env;
                v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v120[1] = v129;
                v120[2] = Long.TYPE;
                v132 = MethodType.methodType();
                v52 = env;
                v134 = NativeSupport.raw(a1, 3, Object.class, 0, v120, v112);
                v134[0] = v102;
                v134[1] = "\u00fb";
                v134[2] = v132;
                v387 = InternalUtil.invokeMethodHandle();
                v387 = InternalUtil.spreadOf();
                v140 = NewGlobalRef(v387);
                v387 = sub_46EF4360ED20(a1, 78470, v140);
                // goto LABEL_138;
                // goto LABEL_182;
                // goto LABEL_322;
                // label LABEL_182:
                v198 = env;
                // label LABEL_183:
                v200 = NativeSupport.raw(a1);
                // goto LABEL_184;
                // goto LABEL_281;
                // label LABEL_322:
                v200 = NativeSupport.raw(a1);
                // goto LABEL_184;
                // label LABEL_281:
                // goto LABEL_282;
                // goto LABEL_323;
                v364 = NativeSupport.raw(a1);
                v210 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_329;
                }
                if ((NativeSupport.raw(a1, v364, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_330;
                }
                // label LABEL_186:
                // label LABEL_197:
                if (((int)(NativeSupport.raw(78471, v387))) == 0) {
                    v226 = Object.lookup();
                    return null;
                    v228 = new Class[3];
                    v228[0] = MethodHandles.Lookup.class;
                    v228[1] = String.class;
                    v228[2] = MethodType.class;
                    v235 = MethodType.methodType();
                    return null;
                    v226.findStatic();
                    return null;
                    v240 = new Class[3];
                    v240[0] = Object.class;
                    v240[1] = Long.TYPE;
                    v240[2] = Long.TYPE;
                    v249 = MethodType.methodType();
                    v251 = new Object[3];
                    v251[0] = v226;
                    v251[1] = "\u00fb";
                    v251[2] = v249;
                    v387 = InternalUtil.invokeMethodHandle();
                    v387 = InternalUtil.spreadOf();
                    v257 = NewGlobalRef(v387);
                    v387 = sub_46EF4360ED20(a1, 78471, v257);
                }
                v212 = new Object[3];
                v212[0] = v364;
                v217 = Long.valueOf();
                v212[1] = v217;
                v218 = Long.valueOf();
                v212[2] = v218;
                v222 = InternalUtil.invokeSpread();
                if (v222 == 0) {
                    return null;
                }
                v223 = env;
                // label LABEL_331:
                NativeSupport.raw(a1);
                return null;
                // label LABEL_192:
                v159 = NativeSupport.exceptionOccurred();
                // goto LABEL_194;
                // label LABEL_237:
                v159 = NativeSupport.raw(a1);
                // label LABEL_194:
                v210 = env;
                if ((NativeSupport.raw(a1, v159, IllegalArgumentException.class)) != 0) {
                    // goto LABEL_197;
                }
                // label LABEL_330:
                v223 = env;
                // goto LABEL_331;
                // label LABEL_329:
                NativeSupport.raw(a1);
                // goto LABEL_330;
            }
        } else {
            // label LABEL_189:
        }
        v197 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_192;
        // label LABEL_193:
        v159 = NativeSupport.raw(a1);
        // goto LABEL_194;
    }

    // native EA: 0x46ef3be61ab0  ((La/xk;)Z)
    // lift confidence: low
    public boolean m(xk arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v31;
            long v39;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            long v67;
            long v70;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            long v89;
            long v92;
            long v96;
            long v98;
            long v103;
            long v104;
            long v109;
            long v111;
            long v115;
            long v116;
            long v120;
            long v121;
            long v127;
            long v128;
            long v132;
            long v134;
            long v135;
            long v138;
            long v141;
            long v145;
            long v147;
            long v152;
            long v153;
            long v158;
            long v160;
            long v163;
            long v164;
            long v168;
            long v169;
            long v175;
            long v176;
            long v180;
            long v182;
            long v183;
            long v185;
            long v192;
            long v194;
            long v199;
            long v200;
            long v205;
            long v207;
            long v210;
            long v211;
            long v214;
            long v219;
            long v220;
            long v224;
            long v225;
            long v228;
            long v230;
            long v237;
            long v242;
            long v251;
            long v253;
            long v259;
            long v261;
            long v262;
            long v264;
            long v269;
            long v271;
            long v274;
            long v276;
            long v282;
            long v286;
            long v292;
            long v296;
            long v302;
            long v305;
            long v307;
            long v309;
            long v315;
            long v316;
            long v318;

        v9 = LX.a ^ 0x5B105B794E8F;
        if (((int)(NativeSupport.raw(78472, v318))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v39 = MethodType.methodType();
            v28.findStatic();
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v28;
            v58[1] = "\u00fb";
            v58[2] = v56;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 78472, v64);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v315 = v21.intValue();
        if (self == 0) {
            v66 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_62:
                v67 = NativeSupport.exceptionOccurred();
                // goto LABEL_63;
            }
        }
        if (LX.class == 0) {
            // goto LABEL_62;
        }
        if (self.w == 0) {
            // goto LABEL_62;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (List.class == 0) {
            // goto LABEL_62;
        }
        if (self.contains == 0) {
            // goto LABEL_62;
        }
        if (self.w != 0) {
            v315 = self.w.contains(arg0);
            if ((v315 == 0) || (((int)v315) == 0)) {
                return false;
            }
            v316 = v315;
            // goto LABEL_28;
            v261 = env;
            if (NullPointerException.class == 0) {
                v262 = NativeSupport.raw(a1);
                // goto LABEL_238;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_28:
            if (self.n != arg0) {
                self.n = arg0;
            }
            return false;
            v262 = NativeSupport.exceptionOccurred();
            // label LABEL_238:
            v264 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_243:
                // goto LABEL_204;
            }
            if ((NativeSupport.raw(a1, v262, IllegalArgumentException.class)) == 0) {
                if ((v262 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_204;
                }
                // goto LABEL_190;
            }
            // goto LABEL_149;
            // goto LABEL_62;
        }
        v66 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_62;
        // label LABEL_126:
        v67 = NativeSupport.raw(a1);
        // label LABEL_63:
        v70 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_203;
        }
        if ((NativeSupport.raw(a1, v67, IllegalArgumentException.class)) == 0) {
            // goto LABEL_204;
        }
        if (((int)(NativeSupport.raw(78473, v318))) != 0) {
            // label LABEL_66:
            v72 = env;
            v73 = NativeSupport.raw(a1, 3, Object.class, 0);
            v73[0] = v67;
            v79 = Long.valueOf();
            v73[1] = v79;
            v80 = Long.valueOf();
            v73[2] = v80;
            v84 = InternalUtil.invokeSpread();
            if (v84 != 0) {
                Throw();
            } else {
                v269 = env;
                if (NullPointerException.class == 0) {
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_103;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_82;
            // goto LABEL_102;
        }
        // label LABEL_82:
        v87 = NativeSupport.exceptionOccurred();
        // label LABEL_103:
        v70 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_203;
        }
        if ((NativeSupport.raw(a1, v87, IllegalArgumentException.class)) == 0) {
            // goto LABEL_204;
        }
        // goto LABEL_106;
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_102;
        }
        v89 = NativeSupport.raw(a1, 3, Class.class, 0);
        v72 = env;
        // label LABEL_102:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_103;
        NativeSupport.raw(a1, v89, 2, v92);
        if (methodType == 0) {
            // goto LABEL_82;
        }
        v96 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        // goto LABEL_82;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_82;
        }
        v98 = env;
        if (self.findStatic == 0) {
            v87 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v305 = NativeSupport.raw(a1, "a");
        v86.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_256;
        }
        v103 = env;
        if (Class.class == 0) {
            // goto LABEL_275;
        }
        v104 = NativeSupport.raw(a1, 3, Class.class, 0, v305, v96, MethodHandles.Lookup.class);
        v103 = env;
        if (Object.class == 0) {
            // goto LABEL_275;
        }
        NativeSupport.raw(a1, v104, 0, Object.class);
        v109 = env;
        if (Long.TYPE == 0) {
            v116 = NativeSupport.raw(a1);
            // goto LABEL_276;
        }
        v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v104[1] = v111;
        v104[2] = Long.TYPE;
        v115 = Object.methodType();
        v103 = env;
        v276 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
        v276[0] = v86;
        v276[1] = "\u00fb";
        v276[2] = v115;
        v318 = InternalUtil.invokeMethodHandle();
        v318 = InternalUtil.spreadOf();
        v282 = NewGlobalRef(v318);
        v318 = sub_46EF4360ED20(a1, 78473, v282);
        // goto LABEL_66;
        // goto LABEL_101;
        // label LABEL_275:
        v116 = NativeSupport.raw(a1);
        // goto LABEL_276;
        // label LABEL_101:
        v116 = NativeSupport.exceptionOccurred();
        // label LABEL_276:
        if ((v116 instanceof IllegalArgumentException) == 0) {
            // label LABEL_300:
            v225 = env;
            // goto LABEL_205;
        }
        // label LABEL_106:
        if (((int)(NativeSupport.raw(78474, v318))) != 0) {
            // goto LABEL_107;
        }
        // label LABEL_123:
        v135 = NativeSupport.exceptionOccurred();
        // label LABEL_147:
        v70 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_203;
        }
        if ((NativeSupport.raw(a1, v135, IllegalArgumentException.class)) == 0) {
            // goto LABEL_204;
        }
        // label LABEL_149:
        // goto LABEL_150;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_146;
        }
        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
        v120 = env;
        // label LABEL_146:
        v135 = NativeSupport.raw(a1);
        // goto LABEL_147;
        NativeSupport.raw(a1, v138, 2, v141);
        if (methodType == 0) {
            // goto LABEL_123;
        }
        v145 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        // goto LABEL_123;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_123;
        }
        v147 = env;
        if (self.findStatic == 0) {
            v135 = NativeSupport.raw(a1);
            // goto LABEL_147;
        }
        v307 = NativeSupport.raw(a1, "a");
        v134.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        if (IllegalArgumentException.class == 0) {
            // label LABEL_256:
            NativeSupport.exceptionOccurred();
            // goto LABEL_243;
        }
        v152 = env;
        v153 = NativeSupport.raw(a1, 3, Class.class, 0, v307, v145, MethodHandles.Lookup.class);
        v152 = env;
        NativeSupport.raw(a1, v153, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_145:
            v164 = NativeSupport.exceptionOccurred();
            // goto LABEL_288;
        }
        v158 = env;
        if (Long.TYPE == 0) {
            v164 = NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v153[1] = v160;
        v153[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_145;
        }
        v163 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v152 = env;
        v286 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
        v286[0] = v134;
        v286[1] = "\u00fb";
        v286[2] = v163;
        v318 = InternalUtil.invokeMethodHandle();
        v318 = InternalUtil.spreadOf();
        v292 = NewGlobalRef(v318);
        v318 = sub_46EF4360ED20(a1, 78474, v292);
        // label LABEL_107:
        v120 = env;
        v121 = NativeSupport.raw(a1, 3, Object.class, 0);
        v121[0] = v135;
        v127 = Long.valueOf();
        v121[1] = v127;
        v128 = Long.valueOf();
        v121[2] = v128;
        v132 = InternalUtil.invokeSpread();
        if (v132 != 0) {
            Throw();
        } else {
            v271 = env;
            if (NullPointerException.class == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_123;
        // goto LABEL_146;
        // goto LABEL_145;
        v164 = NativeSupport.raw(a1);
        // label LABEL_288:
        if ((v164 instanceof IllegalArgumentException) == 0) {
            // goto LABEL_300;
        }
        // label LABEL_150:
        if (((int)(NativeSupport.raw(78475, v318))) != 0) {
            // goto LABEL_151;
        }
        if (Object.class == 0) {
            // goto LABEL_167;
        }
        if (lookup == 0) {
            // goto LABEL_167;
        }
        v182 = Object.lookup();
        // goto LABEL_167;
        v168 = env;
        if (Class.class == 0) {
            // goto LABEL_187;
        }
        v185 = NativeSupport.raw(a1, 3, Class.class, 0);
        v168 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v185, 0, MethodHandles.Lookup.class);
        v168 = env;
        if (String.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v185, 1, String.class);
        v168 = env;
        if (MethodType.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v185, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_167;
        }
        v192 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        // goto LABEL_167;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_167;
        }
        v194 = env;
        if (self.findStatic == 0) {
            v183 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        v309 = NativeSupport.raw(a1, "a");
        v182.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_256;
        }
        v199 = env;
        v200 = NativeSupport.raw(a1, 3, Class.class, 0, v309, v192, MethodHandles.Lookup.class);
        v199 = env;
        NativeSupport.raw(a1, v200, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_186:
            v211 = NativeSupport.exceptionOccurred();
            // goto LABEL_298;
        }
        v205 = env;
        if (Long.TYPE == 0) {
            v211 = NativeSupport.raw(a1);
            // goto LABEL_298;
        }
        v207 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v200[1] = v207;
        v200[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_186;
        }
        v210 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v199 = env;
        v296 = NativeSupport.raw(a1, 3, Object.class, 0, v200);
        v296[0] = v182;
        v296[1] = "\u00fb";
        v296[2] = v210;
        v318 = InternalUtil.invokeMethodHandle();
        v318 = InternalUtil.spreadOf();
        v302 = NewGlobalRef(v318);
        v318 = sub_46EF4360ED20(a1, 78475, v302);
        // label LABEL_151:
        v168 = env;
        v169 = NativeSupport.raw(a1, 3, Object.class, 0);
        v169[0] = v164;
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_167;
        }
        v175 = Long.valueOf();
        v169[1] = v175;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v176 = Long.valueOf();
        v169[2] = v176;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_167;
        }
        v180 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (v180 != 0) {
            Throw();
            // label LABEL_167:
            v183 = NativeSupport.exceptionOccurred();
            // goto LABEL_188;
        }
        v274 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_167;
        v183 = NativeSupport.raw(a1);
        // label LABEL_188:
        v70 = env;
        if ((NativeSupport.raw(a1, v183, IllegalArgumentException.class)) != 0) {
            // label LABEL_190:
            // goto LABEL_191;
        }
        // label LABEL_204:
        v225 = env;
        // goto LABEL_205;
        // label LABEL_203:
        NativeSupport.raw(a1);
        // goto LABEL_204;
        // label LABEL_187:
        v183 = NativeSupport.raw(a1);
        // goto LABEL_188;
        // goto LABEL_186;
        v211 = NativeSupport.raw(a1);
        // label LABEL_298:
        if ((v211 instanceof IllegalArgumentException) == 0) {
            // goto LABEL_300;
        }
        // label LABEL_191:
        if (((int)(NativeSupport.raw(78476, v318))) == 0) {
            v228 = Object.lookup();
            return false;
            v230 = new Class[3];
            v230[0] = MethodHandles.Lookup.class;
            v230[1] = String.class;
            v230[2] = MethodType.class;
            v237 = MethodType.methodType();
            return false;
            v228.findStatic();
            return false;
            v242 = new Class[3];
            v242[0] = Object.class;
            v242[1] = Long.TYPE;
            v242[2] = Long.TYPE;
            v251 = MethodType.methodType();
            v253 = new Object[3];
            v253[0] = v228;
            v253[1] = "\u00fb";
            v253[2] = v251;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v259 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 78476, v259);
        }
        v214 = new Object[3];
        v214[0] = v211;
        v219 = Long.valueOf();
        v214[1] = v219;
        v220 = Long.valueOf();
        v214[2] = v220;
        v224 = InternalUtil.invokeSpread();
        if (v224 != 0) {
            v225 = env;
            // label LABEL_205:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef3be64fd0  (()Ljava/util/List;)
    // lift confidence: high
    public List I() {
            return self.w;
    }

    // native EA: 0x46ef3be650d0  (()La/xk;)
    // lift confidence: high
    public xk l() {
            return self.n;
    }

    public static void R(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int z() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int W() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3be651d0  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3be651e0  ((JJ)I)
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
        if (LX.class == 0) {
            // goto LABEL_138;
        }
        if (LX.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (LX.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= LX.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (LX.c[0] != 0) {
            // goto LABEL_7;
        }
        if (LX.class == 0) {
            // goto LABEL_138;
        }
        if (LX.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (LX.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= LX.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((LX.b[0] != 0) && ((LX.b[0] instanceof String) != 0)) {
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
                        v26 = LX.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (LX.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = LX.b[0].toCharArray();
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
                        if (LX.class == 0) {
                            break;
                        }
                        if (LX.c == 0) {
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
                        if (LX.c == 0) {
                            // goto LABEL_135;
                        }
                        LX.c[(int)v6] = v50;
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

    // native EA: 0x46ef3be66200  (()V)
    // lift confidence: low
    private static void a() {
            long v37;
            long v39;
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
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            Object[] v96 = new Object[3];
            Object[] v98 = new Object[4];
            Object[] v100 = new Object[4];
            Object[] v102 = new Object[5];
            Object[] v105 = new Object[4];
            Object[] v106 = new Object[8];
            Object[] v108 = new Object[8];
            Object[] v110 = new Object[8];
            Object[] v112 = new Object[11];

        if (((int)(NativeSupport.raw(78477, v82))) != 0) {
            if (LX.b == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            v37 = NativeSupport.newString(&0x5F003F001C0009);
            v82 = v37.intern();
            v39 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 78477, v39);
            if (LX.b == 0) {
                // goto LABEL_63;
            }
        }
        LX.b[0] = v82;
        LX.b[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(78478, v81))) != 0) {
            if (LX.c == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v81 = v41.intern();
            v43 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(env, 78478, v43);
            if (LX.c == 0) {
                // goto LABEL_63;
            }
        }
        LX.c[1] = v81;
        LX.b[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(78479, v80))) != 0) {
            if (LX.c == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v44 = NativeSupport.newString(stack);
            v80 = v44.intern();
            v46 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 78479, v46);
            if (LX.c == 0) {
                // goto LABEL_63;
            }
        }
        LX.c[2] = v80;
        if (((int)(NativeSupport.raw(78480, v79))) != 0) {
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
            v47 = NativeSupport.newString(stack);
            v79 = v47.intern();
            v49 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 78480, v49);
        }
        LX.b[3] = v79;
        if (((int)(NativeSupport.raw(78481, v78))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&0x3A00280011003B);
            v78 = v50.intern();
            v52 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 78481, v52);
        }
        LX.b[4] = v78;
        LX.b[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(78482, v77))) != 0) {
            if (LX.c != 0) {
                // goto LABEL_43;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v53 = NativeSupport.newString(stack);
            v77 = v53.intern();
            v55 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 78482, v55);
            if (LX.c != 0) {
                // label LABEL_43:
                LX.c[5] = v77;
                if (((int)(NativeSupport.raw(78483, v76))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v76 = v56.intern();
                    v58 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 78483, v58);
                }
                LX.b[6] = v76;
                if (((int)(NativeSupport.raw(78484, v75))) != 0) {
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
                    v75 = v59.intern();
                    v61 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 78484, v61);
                }
                LX.b[7] = v75;
                if (((int)(NativeSupport.raw(78485, v74))) != 0) {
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
                    v62 = NativeSupport.newString(stack);
                    v74 = v62.intern();
                    v64 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 78485, v64);
                }
                LX.b[8] = v74;
                if (((int)(NativeSupport.raw(78486, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v73 = v65.intern();
                    v67 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 78486, v67);
                }
                LX.b[9] = v73;
                if (((int)(NativeSupport.raw(78487, v72))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v72 = v68.intern();
                    v70 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 78487, v70);
                }
                LX.b[10] = v72;
                return;
            }
        }
        // label LABEL_63:
    }

    // native EA: 0x46ef3be677f0  ((JJ)Ljava/lang/Class;)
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

        v53 = LX.a(arg0);
        v54 = v53;
        if (LX.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= LX.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((LX.b[0] == 0) || (v15 = LX.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((LX.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (LX.class == 0) {
            // goto LABEL_41;
        }
        if (LX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (LX.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, LX.class, LX.c);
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
        if (LX.class == 0) {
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
        if (LX.class == 0) {
            // goto LABEL_41;
        }
        if (LX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, LX.class, LX.b);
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

    // native EA: 0x46ef3be67fd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3be68450  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (LX.class == 0) {
            // goto LABEL_4;
        }
        if (LX.a == 0) {
            // goto LABEL_4;
        }
        v30 = LX.a(arg0);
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
                if (LX.class == 0) {
                    // goto LABEL_4;
                }
                if (LX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = LX.b(v30);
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

    // native EA: 0x46ef3be68830  ((JJ)Ljava/lang/reflect/Field;)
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

        if (LX.class == 0) {
            // goto LABEL_4;
        }
        if (LX.a == 0) {
            // goto LABEL_4;
        }
        v150 = LX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (LX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (LX.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= LX.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (LX.b[0] != 0) {
            v16 = LX.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (LX.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (LX.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < LX.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (LX.c[0] != 0) {
                        v150 = LX.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (LX.c[0] != 0) {
                            v150 = LX.c[0].substring(v151);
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
                            if (LX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (LX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = LX.b(v150);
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
                            if (LX.c[0] != 0) {
                                v150 = LX.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (LX.c[0] != 0) {
                                    v150 = LX.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (LX.c[0] != 0) {
                                        v150 = LX.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = LX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (LX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = LX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (LX.b == 0) {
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
                                                if (LX.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                LX.b[(int)v151] = v124;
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
                                                        if (LX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (LX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = LX.b(v150);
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
                                            if (LX.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = LX.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(78488, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 78488, v94);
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
                                                if (((int)(NativeSupport.raw(78489, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 78489, v148);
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
                                            if (LX.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = LX.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = LX.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (LX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (LX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = LX.b(&0x187A444113E16);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = LX.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (LX.class == 0) {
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
        v108 = LX.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (LX.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = LX.b[0].getKey();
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

    // native EA: 0x46ef3be6a840  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3be6afc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (LX.class == 0) {
            // goto LABEL_4;
        }
        if (LX.a == 0) {
            // goto LABEL_4;
        }
        v37 = LX.a(arg0);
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
                if (LX.class == 0) {
                    // goto LABEL_4;
                }
                if (LX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = LX.b(v37);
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

    // native EA: 0x46ef3be6b420  ((JJ)Ljava/lang/reflect/Method;)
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

        if (LX.class == 0) {
            // goto LABEL_4;
        }
        if (LX.a == 0) {
            // goto LABEL_4;
        }
        v315 = LX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (LX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (LX.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= LX.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((LX.b[0] == 0) || (v16 = LX.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = LX.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (LX.b[0] != 0) {
                v315 = LX.b[0].getKey();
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
        if (LX.class == 0) {
            // goto LABEL_4;
        }
        if (LX.b == 0) {
            // goto LABEL_4;
        }
        v315 = LX.b(v315);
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
                if (LX.class == 0) {
                    // goto LABEL_4;
                }
                if (LX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = LX.b(v315);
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
        if (LX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (LX.a == 0) {
                // goto LABEL_4;
            }
            v315 = LX.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(78490, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 78490, v105);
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
                v315 = LX.b(&0x187A444113E16);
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
                            if (LX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (LX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = LX.b(v315);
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
                        if (LX.b == 0) {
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
                        if (LX.b == 0) {
                            // goto LABEL_289;
                        }
                        LX.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(78491, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 78491, v172);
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
                        if (((int)(NativeSupport.raw(78492, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 78492, v197);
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
                        if (LX.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = LX.b[0].getName();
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
                        if (LX.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = LX.b[0].getName();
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
                                if (((int)(NativeSupport.raw(78493, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 78493, v223);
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
                        if (LX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (LX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = LX.b(&0x187A444113E16);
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
            if (LX.class == 0) {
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

    // native EA: 0x46ef3be6e940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 205)) > 0x26) || (, !(_bittest64(&0x5000000021, (int)(v139 + 51))))) {
            if (LX.class == 0) {
                // goto LABEL_18;
            }
            if (LX.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (LX.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, LX.class, LX.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (LX.b == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, LX.class, LX.b);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (LX.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, LX.class, LX.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 251) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 108) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (LX.class == 0) {
            // goto LABEL_18;
        }
        if (LX.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, LX.class, LX.c, arg4);
        v20 = env;
        if (LX.b == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, LX.class, LX.b);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (LX.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, LX.class, LX.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 243:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 210:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 205:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(78494, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 78494, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(78495, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 78495, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(78496, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 78496, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef3be70760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = LX.a(arg0);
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

    // native EA: 0x46ef3be70e10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (LX.class == 0) {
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
        if (LX.class == 0) {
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
        if (((int)(NativeSupport.raw(78497, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 78497, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(78498, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 78498, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(78499, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 78499, v79);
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
            super.<init>(v86, LX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3be71fc0  (()V)
    // lift confidence: medium
    private static void _dd9bf3e8a5e20762d08b5a74ff6cc486() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v40;
            long v45;
            long v46;
            long v52;
            long v54;
            long v61;
            long v69;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v96;
            long v104;
            long v109;
            long v118;
            long v120;
            long v124;
            long v129;
            long v130;

        v130 = Object.lookup();
        if (v130 != 0) {
            v130 = v130.lookupClass();
            v130 = odd.Hd(v130);
            LX.a = v130;
            v13 = LX.a ^ 0x12CDF9BE703A;
            v130 = (int)(((LX.a ^ 0x12CDF9BE703A) >> 32) >>> 32);
            v130 = 11;
            v130 = new Object[(int)v130];
            if (v130 != 0) {
                LX.b = v130;
                v130 = 11;
                v130 = new String[(int)v130];
                if (v130 != 0) {
                    LX.c = v130;
                    LX.a();
                    if (((int)(NativeSupport.raw(78500, v129))) == 0) {
                        v52 = Object.lookup();
                        return;
                        v54 = new Class[3];
                        v54[0] = MethodHandles.Lookup.class;
                        v54[1] = String.class;
                        v54[2] = MethodType.class;
                        v61 = MethodType.methodType();
                        v52.findStatic();
                        v69 = new Class[2];
                        v69[0] = Long.TYPE;
                        v69[1] = Long.TYPE;
                        v77 = MethodType.methodType();
                        v79 = new Object[3];
                        v79[0] = v52;
                        v79[1] = "\u00fb";
                        v79[2] = v77;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v85 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 78500, v85);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v130 = v33.intValue();
                    v130 = 86;
                    if (((int)(NativeSupport.raw(78501, v129))) == 0) {
                        v87 = Object.lookup();
                        return;
                        v89 = new Class[3];
                        v89[0] = MethodHandles.Lookup.class;
                        v89[1] = String.class;
                        v89[2] = MethodType.class;
                        v96 = MethodType.methodType();
                        return;
                        v87.findStatic();
                        v104 = new Class[3];
                        v109 = env;
                        NativeSupport.raw(a1, v104, 0, Integer.TYPE);
                        v104[1] = Long.TYPE;
                        v104[2] = Long.TYPE;
                        v118 = MethodType.methodType();
                        v120 = new Object[3];
                        v120[0] = v87;
                        v120[1] = "\u00fb";
                        v120[2] = v118;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v124 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 78501, v124);
                    }
                    v36 = new Object[3];
                    v40 = Integer.valueOf();
                    v36[0] = v40;
                    v45 = Long.valueOf();
                    v36[1] = v45;
                    v46 = Long.valueOf();
                    v36[2] = v46;
                    InternalUtil.invokeSpread();
                }
            }
        }
    }

}
