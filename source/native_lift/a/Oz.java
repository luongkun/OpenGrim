package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Oz
public class Oz {

    public static int X; // I
    private static List J; // Ljava/util/List;
    private List G; // Ljava/util/List;
    private int b; // I
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Oz() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e687700  ((La/od;)V)
    // lift confidence: low
    public void V(od arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v24;
            long v26;
            long v28;
            long v31;
            long v37;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v61;
            long v62;
            long v64;
            long v67;
            long v71;
            long v72;
            long v78;
            long v79;
            long v83;
            long v85;
            long v86;
            byte v87;
            long v89;
            long v96;
            long v98;
            long v104;
            long v105;
            long v110;
            long v112;
            long v115;
            long v116;
            long v118;
            long v120;
            long v122;
            long v129;
            long v134;
            long v143;
            long v145;
            long v151;
            long v155;
            long v157;
            long v163;
            long v167;
            long v171;
            long v173;
            long v174;
            long v181;
            long v183;
            long v191;
            long v196;
            long v198;
            long v200;
            long v206;
            long v208;
            long v212;
            long v216;
            long v220;
            long v223;
            long v226;
            long v230;
            long v231;
            long v237;
            long v238;
            long v242;
            long v244;
            long v245;
            long v248;
            long v253;
            long v254;
            long v258;
            long v260;
            long v262;
            long v269;
            long v274;
            long v283;
            long v285;
            long v292;
            long v299;
            long v301;
            long v307;
            long v308;
            long v313;
            long v315;
            long v318;
            long v319;
            long v325;
            long v332;
            long v338;
            long v342;
            long v346;
            long v350;
            long v351;
            long v352;
            long v353;
            long v355;

        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = Oz.a ^ 0x4B13C966F1A1;
        if (((int)(NativeSupport.raw(70652, v350))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v26 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v28 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v31 = env;
            NativeSupport.raw(a1, v28, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v28[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v28[2] = MethodType.class;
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
            v355 = v26.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v40 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v49 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "q";
            v51[2] = v49;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v350 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v350 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v57 = NewGlobalRef(v350);
            v350 = sub_46EF4360ED20(a1, 70652, v57);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v22 != 0) {
            while (1) {
                if (self == 0) {
                    v167 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_298;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                }
                if (Oz.class == 0) {
                    // goto LABEL_232;
                }
                if (self.G == 0) {
                    // goto LABEL_232;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                if (List.class == 0) {
                    // goto LABEL_232;
                }
                if (self.size == 0) {
                    // goto LABEL_232;
                }
                if (self.G == 0) {
                    break;
                }
                v351 = self.G.size();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                v352 = 640;
                v353 = Oz.a ^ 0x78A1DE54C23FD39E;
                if (((int)(NativeSupport.raw(70656, v350))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_232;
                    }
                    if (lookup == 0) {
                        // goto LABEL_232;
                    }
                    v171 = Object.lookup();
                    // goto LABEL_232;
                    v173 = env;
                    if (Class.class == 0) {
                        // goto LABEL_229;
                    }
                    v174 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v173 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_229;
                    }
                    NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
                    v173 = env;
                    if (String.class == 0) {
                        // goto LABEL_229;
                    }
                    NativeSupport.raw(a1, v174, 1, String.class);
                    v173 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_229;
                    }
                    NativeSupport.raw(a1, v174, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_232;
                    }
                    v181 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    // goto LABEL_232;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_232;
                    }
                    v183 = env;
                    if (self.findStatic == 0) {
                        v226 = NativeSupport.raw(a1);
                        // goto LABEL_233;
                    }
                    NativeSupport.raw(a1, "a");
                    v171.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_232;
                    }
                    v167 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_298;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v173 = env;
                    if (Class.class == 0) {
                        // label LABEL_229:
                        v226 = NativeSupport.raw(a1);
                        // goto LABEL_233;
                    }
                    v191 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v191[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_232;
                    }
                    v167 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_298;
                    }
                    v196 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v191[1] = v196;
                    if (MethodType.class == 0) {
                        // goto LABEL_232;
                    }
                    v198 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    v173 = env;
                    if (Object.class == 0) {
                        // goto LABEL_229;
                    }
                    v200 = NativeSupport.raw(a1, 3, Object.class, 0, v191, v181);
                    v200[0] = v171;
                    v200[1] = "v";
                    v200[2] = v198;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_232;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_232;
                    }
                    v350 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_232;
                    }
                    v350 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    v206 = NewGlobalRef(v350);
                    v350 = sub_46EF4360ED20(a1, 70656, v206);
                }
                v173 = env;
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                v208 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_232;
                }
                if (Integer.class == 0) {
                    // goto LABEL_232;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_232;
                }
                v212 = Integer.valueOf();
                v208[0] = v212;
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                if (Long.class == 0) {
                    // goto LABEL_232;
                }
                if (Long.class == 0) {
                    // goto LABEL_232;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_232;
                }
                v216 = Long.valueOf();
                v208[1] = v216;
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_232;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_232;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_232;
                }
                v220 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                if (Integer.class == 0) {
                    // goto LABEL_232;
                }
                if (self.intValue == 0) {
                    // goto LABEL_232;
                }
                v352 = v220.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                if (((int)v351) < ((int)v352)) {
                    if (self.G == 0) {
                        // goto LABEL_340;
                    }
                    self.G.addFirst(arg0);
                    v352 = self.b;
                    v353 = 1;
                    v352 = v352 + 1;
                    v325 = (int)v352;
                    // label LABEL_332:
                    self.b = v325;
                    // goto LABEL_4;
                    v325 = (int)v352;
                    // goto LABEL_332;
                    // goto LABEL_4;
                }
                if (v22 != 0) {
                    // goto LABEL_4;
                }
                if (self == 0) {
                    v223 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_336;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_252;
                    }
                }
                if (Oz.class == 0) {
                    // goto LABEL_252;
                }
                if (self.G == 0) {
                    // goto LABEL_252;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                if (List.class == 0) {
                    // goto LABEL_252;
                }
                if (self.removeLast == 0) {
                    // goto LABEL_252;
                }
                if (self.G == 0) {
                    // goto LABEL_334;
                }
                v351 = self.G.removeLast();
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                v24 = 0 + 1;
                if ((0 + 1) < 0x100) {
                } else {
                    v351 = *((&0) + 1);
                    // label LABEL_157:
                }
            }
            v167 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_232:
                v226 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_298:
                v226 = NativeSupport.raw(a1);
            }
            // label LABEL_233:
            v118 = env;
            if (Pl.class == 0) {
                // goto LABEL_268;
            }
            if ((NativeSupport.raw(a1, v226, Pl.class)) == 0) {
                // goto LABEL_156;
            }
            if (((int)(NativeSupport.raw(70659, v350))) != 0) {
                // label LABEL_236:
                v230 = env;
                v231 = NativeSupport.raw(a1, 3, Object.class, 0);
                v231[0] = v226;
                v237 = Long.valueOf();
                v231[1] = v237;
                v238 = Long.valueOf();
                v231[2] = v238;
                v242 = InternalUtil.invokeSpread();
                if (v242 != 0) {
                    Throw();
                } else {
                    // label LABEL_334:
                    v223 = env;
                    if (NullPointerException.class == 0) {
                        // label LABEL_336:
                        v245 = NativeSupport.raw(a1);
                        // goto LABEL_253;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_252;
                // label LABEL_318:
                v245 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            if (Object.class == 0) {
                // goto LABEL_252;
            }
            if (lookup == 0) {
                // goto LABEL_252;
            }
            v244 = Object.lookup();
            // goto LABEL_252;
            v230 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v292 = NativeSupport.raw(a1, 3, Class.class, 0);
            v230 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v292, 0, MethodHandles.Lookup.class);
            v230 = env;
            if (String.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v292, 1, String.class);
            v230 = env;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v292, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_252;
            }
            v299 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            // goto LABEL_252;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_252;
            }
            v301 = env;
            if (self.findStatic == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            v346 = NativeSupport.raw(a1, aBxes);
            v244.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_252:
                v245 = NativeSupport.exceptionOccurred();
                // label LABEL_253:
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_268;
                }
                if ((NativeSupport.raw(a1, v245, Pl.class)) == 0) {
                    // goto LABEL_156;
                }
                // goto LABEL_256;
            }
            if (Pl.class == 0) {
                // goto LABEL_346;
            }
            v307 = env;
            v308 = NativeSupport.raw(a1, 3, Class.class, 0, v346, v299, MethodHandles.Lookup.class);
            v307 = env;
            NativeSupport.raw(a1, v308, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_317;
            }
            v313 = env;
            if (Long.TYPE == 0) {
                v319 = NativeSupport.raw(a1);
                // goto LABEL_359;
            }
            v315 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v308[1] = v315;
            v308[2] = Long.TYPE;
            // label LABEL_317:
            // label LABEL_359:
            if ((v319 instanceof Pl) == 0) {
                // goto LABEL_361;
            }
            // label LABEL_256:
            if (((int)(NativeSupport.raw(70661, v350))) != 0) {
                // goto LABEL_257;
            }
            v260 = Object.lookup();
            v262 = new Class[3];
            v262[0] = MethodHandles.Lookup.class;
            v262[1] = String.class;
            v262[2] = MethodType.class;
            v269 = MethodType.methodType();
            v260.findStatic();
            v274 = new Class[3];
            v274[0] = Object.class;
            v274[1] = Long.TYPE;
            v274[2] = Long.TYPE;
            v283 = MethodType.methodType();
            v285 = new Object[3];
            v285[0] = v260;
            v285[1] = "q";
            v285[2] = v283;
            v350 = InternalUtil.invokeMethodHandle();
            v350 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v350);
            // goto LABEL_297;
            // goto LABEL_4;
            v307 = env;
            v332 = NativeSupport.raw(a1, 3, Object.class, 0, v308);
            v332[0] = v244;
            v332[1] = "q";
            v332[2] = v318;
            v350 = InternalUtil.invokeMethodHandle();
            v350 = InternalUtil.spreadOf();
            v338 = NewGlobalRef(v350);
            v350 = sub_46EF4360ED20(a1, 70659, v338);
            // goto LABEL_236;
            // goto LABEL_317;
            v319 = NativeSupport.raw(a1);
            // goto LABEL_359;
        }
        if (self == 0) {
            v61 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
        }
        if (Oz.class == 0) {
            // goto LABEL_63;
        }
        if (self.G == 0) {
            // goto LABEL_63;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (List.class == 0) {
            // goto LABEL_63;
        }
        if (self.contains == 0) {
            // goto LABEL_63;
        }
        if (v319.G != 0) {
            v351 = v319.G.contains(arg0);
            if (((int)v351) == 0) {
                // goto LABEL_157;
            }
            // goto LABEL_4;
            // label LABEL_57:
            v62 = NativeSupport.exceptionOccurred();
            v64 = env;
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                if ((v62 instanceof Pl) == 0) {
                    // goto LABEL_156;
                }
                // goto LABEL_111;
            }
            // goto LABEL_67;
            // label LABEL_81:
            NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v61 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_63:
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_65;
        // label LABEL_64:
        v67 = NativeSupport.raw(a1);
        // label LABEL_65:
        v64 = env;
        if (Pl.class == 0) {
            // goto LABEL_81;
        }
        if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
            v87 = v67 instanceof Pl;
            // goto LABEL_110;
        }
        // label LABEL_67:
        if (((int)(NativeSupport.raw(70653, v350))) != 0) {
            // goto LABEL_68;
        }
        v85 = Object.lookup();
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_107;
        }
        v89 = NativeSupport.raw(a1, 3, Class.class, 0);
        v71 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
        v71 = env;
        if (String.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v89, 1, String.class);
        v71 = env;
        if (MethodType.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v89, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_86;
        }
        v96 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        // goto LABEL_86;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_86;
        }
        v98 = env;
        if (self.findStatic == 0) {
            v86 = NativeSupport.raw(a1);
            // goto LABEL_108;
        }
        v342 = NativeSupport.raw(a1, aBxes);
        v85.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        v104 = env;
        v105 = NativeSupport.raw(a1, 3, Class.class, 0, v342, v96, MethodHandles.Lookup.class, v350);
        v104 = env;
        NativeSupport.raw(a1, v105, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        v110 = env;
        if (Long.TYPE == 0) {
            v116 = NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v105[1] = v112;
        v105[2] = Long.TYPE;
        // label LABEL_106:
        // label LABEL_154:
        if ((v116 instanceof Pl) == 0) {
            // label LABEL_361:
            Throw(v116);
            // goto LABEL_4;
        }
        // goto LABEL_112;
        v104 = env;
        v157 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
        v157[0] = v85;
        v157[1] = "q";
        v157[2] = v115;
        v350 = InternalUtil.invokeMethodHandle();
        v350 = InternalUtil.spreadOf();
        v163 = NewGlobalRef(v350);
        v350 = sub_46EF4360ED20(a1, 70653, v163);
        // label LABEL_68:
        v71 = env;
        v72 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
        v72[0] = v116;
        v78 = Long.valueOf();
        v72[1] = v78;
        v79 = Long.valueOf();
        v72[2] = v79;
        v83 = InternalUtil.invokeSpread();
        if (v83 != 0) {
            Throw();
        } else {
            v155 = env;
            if (NullPointerException.class == 0) {
                v86 = NativeSupport.raw(a1);
                // goto LABEL_108;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_86;
        // label LABEL_107:
        v86 = NativeSupport.raw(a1);
        // goto LABEL_108;
        // goto LABEL_106;
        v116 = NativeSupport.raw(a1);
        // goto LABEL_154;
        // label LABEL_346:
        v62 = NativeSupport.exceptionOccurred();
        // label LABEL_82:
        // label LABEL_156:
        Throw(v62);
        // goto LABEL_4;
        // label LABEL_86:
        v86 = NativeSupport.exceptionOccurred();
        // label LABEL_108:
        v118 = env;
        if (Pl.class == 0) {
            // label LABEL_268:
            NativeSupport.raw(a1);
            // goto LABEL_156;
        }
        v87 = NativeSupport.raw(a1, v86, Pl.class);
        // label LABEL_110:
        if (v87 == 0) {
            // goto LABEL_156;
        }
        // label LABEL_111:
        // label LABEL_112:
        if (((int)(NativeSupport.raw(70655, v350))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v120 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v122 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v122[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v122[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v122[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v129 = MethodType.methodType();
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
            v120.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v134 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v134[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v134[1] = Long.TYPE;
            v134[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v145 = new Object[3];
            v145[0] = v120;
            v145[1] = "q";
            v145[2] = v143;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v350 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v350 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v151 = NewGlobalRef(v350);
            // label LABEL_297:
            v350 = sub_46EF4360ED20(a1, 70655, v151);
        }
        // label LABEL_257:
        v248 = new Object[3];
        v248[0] = v86;
        v253 = Long.valueOf();
        v248[1] = v253;
        v254 = Long.valueOf();
        v248[2] = v254;
        v258 = InternalUtil.invokeSpread();
        if (v258 != 0) {
            Throw();
        } else {
            // label LABEL_340:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3e68b860  ((La/od;)V)
    // lift confidence: low
    public void g(od arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v28;
            long v30;
            long v33;
            long v39;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v64;
            long v65;
            long v68;
            long v71;
            long v72;
            long v78;
            long v79;
            long v83;
            byte v84;
            long v86;
            long v87;
            long v90;
            long v93;
            long v97;
            long v99;
            long v104;
            long v105;
            long v110;
            long v112;
            long v115;
            long v116;
            long v118;
            long v120;
            long v125;
            long v126;
            long v130;
            long v131;
            long v134;
            long v136;
            long v143;
            long v148;
            long v157;
            long v159;
            long v165;
            long v169;
            long v171;
            long v177;
            long v182;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;

        v9 = Oz.a ^ 0x1B3D3B222B34;
        if (((int)(NativeSupport.raw(70662, v187))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v39 = MethodType.methodType();
            v186 = v28.findStatic();
            return;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v28;
            v53[1] = "q";
            v53[2] = v51;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 70662, v59);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_16;
        }
        if (self == 0) {
            v64 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_159;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_63;
            }
        }
        if (Oz.class == 0) {
            // goto LABEL_63;
        }
        if (self.G == 0) {
            // goto LABEL_63;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        if (List.class == 0) {
            // goto LABEL_63;
        }
        if (self.remove == 0) {
            // goto LABEL_63;
        }
        if (self.G == 0) {
            v64 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_63;
            // label LABEL_159:
            v65 = NativeSupport.raw(a1);
            // label LABEL_64:
            v68 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    v84 = v65 instanceof Pl;
                    // label LABEL_112:
                    if (v84 != 0) {
                        // label LABEL_114:
                        if (((int)(NativeSupport.raw(70665, v187))) == 0) {
                            v134 = Object.lookup();
                            return;
                            v136 = new Class[3];
                            v136[0] = MethodHandles.Lookup.class;
                            v136[1] = String.class;
                            v136[2] = MethodType.class;
                            v143 = MethodType.methodType();
                            return;
                            v134.findStatic();
                            return;
                            v148 = new Class[3];
                            v148[0] = Object.class;
                            v148[1] = Long.TYPE;
                            v148[2] = Long.TYPE;
                            v157 = MethodType.methodType();
                            v159 = new Object[3];
                            v159[0] = v134;
                            v159[1] = "q";
                            v159[2] = v157;
                            v187 = InternalUtil.invokeMethodHandle();
                            v187 = InternalUtil.spreadOf();
                            v165 = NewGlobalRef(v187);
                            v187 = sub_46EF4360ED20(a1, 70665, v165);
                        }
                        v120 = new Object[3];
                        v120[0] = v65;
                        v125 = Long.valueOf();
                        v120[1] = v125;
                        v126 = Long.valueOf();
                        v120[2] = v126;
                        v130 = InternalUtil.invokeSpread();
                        if (v130 == 0) {
                            return;
                        }
                        v131 = env;
                        // label LABEL_156:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_155:
                    v131 = env;
                    // goto LABEL_156;
                }
                if (((int)(NativeSupport.raw(70664, v187))) != 0) {
                    // label LABEL_67:
                    v71 = env;
                    v72 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                    v72[0] = v65;
                    v78 = Long.valueOf();
                    v72[1] = v78;
                    v79 = Long.valueOf();
                    v72[2] = v79;
                    v83 = InternalUtil.invokeSpread();
                    if (v83 != 0) {
                        Throw();
                    } else {
                        v169 = env;
                        if (NullPointerException.class == 0) {
                            v87 = NativeSupport.raw(a1);
                            // goto LABEL_110;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_86;
                    // goto LABEL_109;
                }
                // label LABEL_86:
                v87 = NativeSupport.exceptionOccurred();
                // label LABEL_110:
                v118 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v84 = NativeSupport.raw(a1, v87, Pl.class);
                // goto LABEL_112;
                v71 = env;
                if (Class.class == 0) {
                    // goto LABEL_109;
                }
                v90 = NativeSupport.raw(a1, 3, Class.class, 0);
                v71 = env;
                // label LABEL_109:
                v87 = NativeSupport.raw(a1);
                // goto LABEL_110;
                NativeSupport.raw(a1, v90, 2, v93);
                if (methodType == 0) {
                    // goto LABEL_86;
                }
                v97 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_86;
                }
                // goto LABEL_86;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_86;
                }
                v99 = env;
                if (self.findStatic == 0) {
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_110;
                }
                v182 = NativeSupport.raw(a1, aBxes);
                v86.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_86;
                }
                v104 = env;
                v105 = NativeSupport.raw(a1, 3, Class.class, 0, v182, v97);
                v104 = env;
                NativeSupport.raw(a1, v105, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_108;
                }
                v110 = env;
                if (Long.TYPE == 0) {
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_176;
                }
                v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v105[1] = v112;
                v105[2] = Long.TYPE;
                // label LABEL_108:
                // label LABEL_176:
                if ((v116 instanceof Pl) == 0) {
                    v131 = env;
                    // goto LABEL_156;
                }
                // goto LABEL_114;
                v104 = env;
                v171 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
                v171[0] = v86;
                v171[1] = "q";
                v171[2] = v115;
                v187 = InternalUtil.invokeMethodHandle();
                v187 = InternalUtil.spreadOf();
                v177 = NewGlobalRef(v187);
                v187 = sub_46EF4360ED20(a1, 70664, v177);
                // goto LABEL_67;
                // goto LABEL_108;
                v116 = NativeSupport.raw(a1);
                // goto LABEL_176;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_155;
        }
        v188 = v116.remove(&0xFCB7831D145436E1);
        if (NativeSupport.hasException()) {
            // label LABEL_63:
            v65 = NativeSupport.exceptionOccurred();
            // goto LABEL_64;
        }
        if (((int)v188) == 0) {
            return;
        }
        // label LABEL_16:
        v189 = self.b;
        v190 = 1;
        v189 = v189 + 1;
        v26 = (int)v189;
        if (self == 0) {
            v26 = (int)v189;
        }
        self.b = v26;
    }

    // native EA: 0x46ef3e68d830  ((Ljava/util/Collection;)V)
    // lift confidence: low
    public void Q(Collection arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            byte v32;
            long v37;
            long v39;
            long v46;
            long v50;
            long v62;
            long v64;
            long v70;
            long v72;
            long v76;
            long v81;
            long v82;
            long v86;
            int v90;
            long v94;
            long v98;
            long v100;
            long v101;
            long v108;
            long v110;
            long v117;
            long v122;
            long v124;
            long v126;
            long v132;
            long v134;
            long v135;
            long v139;
            long v143;
            long v147;
            long v150;
            long v156;
            long v158;
            long v161;
            long v167;
            long v170;
            long v176;
            long v179;
            long v181;
            long v187;
            long v192;
            long v194;
            long v195;
            long v201;
            long v202;
            long v206;
            long v210;
            long v211;
            long v217;
            long v218;
            long v223;
            long v224;
            long v225;
            long v226;
            long v228;
            long v235;
            long v237;
            long v239;
            long v244;
            long v245;
            long v249;
            long v250;
            long v254;
            long v255;
            long v259;
            long v260;
            long v266;
            long v267;
            long v271;
            long v273;
            long v274;
            byte v275;
            long v277;
            long v284;
            long v286;
            long v292;
            long v293;
            long v298;
            long v300;
            long v303;
            long v304;
            long v307;
            long v312;
            long v313;
            long v317;
            long v319;
            long v321;
            long v328;
            long v333;
            long v342;
            long v344;
            long v350;
            long v352;
            long v354;
            long v361;
            long v366;
            long v375;
            long v377;
            long v383;
            long v385;
            long v388;
            long v395;
            long v397;
            long v403;
            long v405;
            long v410;
            long v413;
            long v415;
            long v421;
            long v422;
            long v424;
            long v425;
            long v429;
            long v430;
            long v436;
            long v437;
            long v441;
            long v443;
            long v444;
            byte v447;
            long v449;
            long v452;
            long v456;
            long v458;
            long v464;
            long v465;
            long v470;
            long v472;
            long v475;
            long v476;
            long v479;
            long v484;
            long v485;
            long v489;
            long v491;
            long v493;
            long v500;
            long v505;
            long v514;
            long v516;
            long v522;
            long v524;
            long v526;
            long v528;
            long v530;
            long v537;
            long v545;
            long v551;
            long v554;
            long v556;
            long v562;
            long v564;
            long v570;
            long v574;
            long v580;
            long v586;
            long v590;
            long v596;
            long v597;
            long v598;
            long v599;
            long v601;
            long v609;

        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = Oz.a ^ 0x5BD784AAD75B;
        if (((int)(NativeSupport.raw(70663, v596))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v156 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v158 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v161 = env;
            NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v158[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v158[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v167 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v601 = v156.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v170 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v176 = GetStaticObjectField(Long.class);
            v170[0] = v176;
            v170[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v179 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v181 = new Object[3];
            v181[0] = v156;
            v181[1] = "q";
            v181[2] = v179;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v596 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v596 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v187 = NewGlobalRef(v596);
            v596 = sub_46EF4360ED20(a1, 70663, v187);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (self.G == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.clear == 0) {
            // goto LABEL_4;
        }
        if (self.G == 0) {
            // goto LABEL_266;
        }
        self.G.clear();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_266:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_267;
        }
        v598 = arg0.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v609 = Oz.a ^ 0x78A1DE54C23FD39E;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v598 == 0) {
                // goto LABEL_266;
            }
            v597 = (int)(v598.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v597) == 0) {
                // goto LABEL_203;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v598 == 0) {
                // goto LABEL_331;
            }
            v597 = v598.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            v32 = v597 instanceof Integer;
            if (v32 == 0) {
                // goto LABEL_332;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            if (v597 == 0) {
                // goto LABEL_331;
            }
            v597 = v597.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v598 = v597;
            if (((int)(NativeSupport.raw(70667, v596))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v37 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v39 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v39[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v39[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v39[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v46 = MethodType.methodType();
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
                v37.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v50 = new Class[3];
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_4;
                }
                v50[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v62 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v64 = new Object[3];
                v64[0] = v37;
                v64[1] = "q";
                v64[2] = v62;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v596 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v596 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v70 = NewGlobalRef(v596);
                v596 = sub_46EF4360ED20(a1, 70667, v70);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v72 = new Object[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v76 = Integer.valueOf();
            v72[0] = v76;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v81 = Long.valueOf();
            v72[1] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v82 = Long.valueOf();
            v72[2] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v86 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v22 != 0) {
                // goto LABEL_209;
            }
            if (v22 != 0) {
                if (self == 0) {
                    // goto LABEL_89;
                }
                // goto LABEL_91;
            }
            if (self == 0) {
                v94 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
            }
            if (Oz.class == 0) {
                // goto LABEL_273;
            }
            if (self.G == 0) {
                // goto LABEL_273;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (List.class == 0) {
                // goto LABEL_273;
            }
            if (self.size == 0) {
                // goto LABEL_273;
            }
            if (self.G == 0) {
                v254 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_273:
                    v255 = NativeSupport.exceptionOccurred();
                } else {
                    v255 = NativeSupport.raw(a1);
                }
                // label LABEL_274:
                v228 = env;
                if ((NativeSupport.raw(a1, v255, Pl.class)) == 0) {
                    v275 = v255 instanceof Pl;
                    // goto LABEL_317;
                }
                // label LABEL_276:
                if (((int)(NativeSupport.raw(70672, v596))) != 0) {
                    // goto LABEL_277;
                }
                if (Object.class == 0) {
                    // goto LABEL_293;
                }
                if (lookup == 0) {
                    // goto LABEL_293;
                }
                v273 = Object.lookup();
                // goto LABEL_293;
                v259 = env;
                if (Class.class == 0) {
                    // goto LABEL_314;
                }
                v277 = NativeSupport.raw(a1, 3, Class.class, 0);
                v259 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, v277, 0, MethodHandles.Lookup.class);
                v259 = env;
                if (String.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, v277, 1, String.class);
                v259 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, v277, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_293;
                }
                v284 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                // goto LABEL_293;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_293;
                }
                v286 = env;
                if (self.findStatic == 0) {
                    v274 = NativeSupport.raw(a1);
                    // goto LABEL_315;
                }
                v586 = NativeSupport.raw(a1, aBxes);
                v273.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                v292 = env;
                if (Class.class == 0) {
                    // goto LABEL_575;
                }
                v293 = NativeSupport.raw(a1, 3, Class.class, 0, v586, v284, MethodHandles.Lookup.class);
                v292 = env;
                if (Object.class == 0) {
                    // goto LABEL_575;
                }
                NativeSupport.raw(a1, v293, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_313;
                }
                v298 = env;
                if (Long.TYPE != 0) {
                    v300 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v293[1] = v300;
                    v293[2] = Long.TYPE;
                    // label LABEL_313:
                    // goto LABEL_576;
                    v292 = env;
                    v564 = NativeSupport.raw(a1, 3, Object.class, 0, v293);
                    v564[0] = v273;
                    v564[1] = "q";
                    v564[2] = v303;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_313;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_313;
                    }
                    v596 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_313;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_313;
                    }
                    v596 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_313;
                    }
                    v570 = NewGlobalRef(v596);
                    v596 = sub_46EF4360ED20(a1, 70672, v570);
                    // label LABEL_277:
                    v259 = env;
                    v260 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v260[0] = v255;
                    v266 = Long.valueOf();
                    v260[1] = v266;
                    v267 = Long.valueOf();
                    v260[2] = v267;
                    v271 = InternalUtil.invokeSpread();
                    if (v271 != 0) {
                        Throw();
                        // goto LABEL_293;
                    }
                    v524 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_293;
                    v274 = NativeSupport.raw(a1);
                    // label LABEL_315:
                    v237 = env;
                    v275 = NativeSupport.raw(a1, v274, Pl.class);
                    // label LABEL_317:
                    if (v275 != 0) {
                        // label LABEL_318:
                        // goto LABEL_319;
                    }
                    // label LABEL_498:
                    Throw(v274);
                    // goto LABEL_4;
                    // label LABEL_497:
                    NativeSupport.raw(a1);
                    // goto LABEL_498;
                    // label LABEL_293:
                    v274 = NativeSupport.exceptionOccurred();
                    // goto LABEL_315;
                    // label LABEL_314:
                    v274 = NativeSupport.raw(a1);
                    // goto LABEL_315;
                    // label LABEL_575:
                    v304 = NativeSupport.raw(a1);
                } else {
                    v304 = NativeSupport.raw(a1);
                }
                // label LABEL_576:
                if ((v304 instanceof Pl) != 0) {
                    // label LABEL_319:
                    if (((int)(NativeSupport.raw(70673, v596))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v319 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v321 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v321[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v321[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v321[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v328 = MethodType.methodType();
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
                        v319.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v333 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v333[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v333[1] = Long.TYPE;
                        v333[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v342 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v344 = new Object[3];
                        v344[0] = v319;
                        v344[1] = "q";
                        v344[2] = v342;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v596 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v596 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v350 = NewGlobalRef(v596);
                        v596 = sub_46EF4360ED20(a1, 70673, v350);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v307 = new Object[3];
                    v307[0] = v304;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v312 = Long.valueOf();
                    v307[1] = v312;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v313 = Long.valueOf();
                    v307[2] = v313;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v317 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v317 != 0) {
                        // goto LABEL_330;
                    }
                    // label LABEL_331:
                    // label LABEL_332:
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_267:
                    // goto LABEL_4;
                }
                // label LABEL_590:
                Throw(v304);
                // goto LABEL_4;
                // label LABEL_530:
                v226 = NativeSupport.exceptionOccurred();
                // label LABEL_458:
                // goto LABEL_498;
                // label LABEL_457:
                NativeSupport.raw(a1);
                // goto LABEL_458;
            }
            v597 = v317.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v598 = 640;
            if (((int)(NativeSupport.raw(70671, v596))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_238;
                }
                if (lookup == 0) {
                    // goto LABEL_238;
                }
                v98 = Object.lookup();
                // goto LABEL_238;
                v100 = env;
                if (Class.class == 0) {
                    // goto LABEL_247;
                }
                v101 = NativeSupport.raw(a1, 3, Class.class, 0);
                v100 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_247;
                }
                NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
                v100 = env;
                if (String.class == 0) {
                    // goto LABEL_247;
                }
                NativeSupport.raw(a1, v101, 1, String.class);
                v100 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_247;
                }
                NativeSupport.raw(a1, v101, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_238;
                }
                v108 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
                // goto LABEL_238;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_238;
                }
                v110 = env;
                if (self.findStatic == 0) {
                    v225 = NativeSupport.raw(a1);
                    // label LABEL_239:
                    v228 = env;
                    if ((NativeSupport.raw(a1, v225, Pl.class)) != 0) {
                        // goto LABEL_276;
                    }
                    if ((v225 instanceof Pl) != 0) {
                        // goto LABEL_318;
                    }
                    // goto LABEL_498;
                    // goto LABEL_457;
                }
                NativeSupport.raw(a1, "a");
                v98.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
                if (Integer.class == 0) {
                    // goto LABEL_238;
                }
                v94 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v100 = env;
                if (Class.class == 0) {
                    // label LABEL_247:
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_239;
                }
                v117 = NativeSupport.raw(a1, 2, Class.class, 0);
                v117[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_238;
                }
                v94 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_270:
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_239;
                }
                v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v117[1] = v122;
                if (MethodType.class == 0) {
                    // goto LABEL_238;
                }
                v124 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
                v100 = env;
                if (Object.class == 0) {
                    // goto LABEL_247;
                }
                v126 = NativeSupport.raw(a1, 3, Object.class, 0, v117, v108);
                v126[0] = v98;
                v126[1] = "v";
                v126[2] = v124;
                // label LABEL_238:
                v225 = NativeSupport.exceptionOccurred();
                // goto LABEL_239;
                v132 = NewGlobalRef(v596);
                v596 = sub_46EF4360ED20(a1, 70671, v132);
            }
            v134 = env;
            if (Object.class == 0) {
                v255 = NativeSupport.raw(a1);
                // goto LABEL_274;
            }
            v135 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_273;
            }
            if (Integer.class == 0) {
                // goto LABEL_273;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_273;
            }
            v139 = Integer.valueOf();
            v135[0] = v139;
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (Long.class == 0) {
                // goto LABEL_273;
            }
            if (Long.class == 0) {
                // goto LABEL_273;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_273;
            }
            v143 = Long.valueOf();
            v135[1] = v143;
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_273;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_273;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_273;
            }
            v147 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (Integer.class == 0) {
                // goto LABEL_273;
            }
            if (self.intValue == 0) {
                // goto LABEL_273;
            }
            v598 = v147.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (((int)v597) < ((int)v598)) {
                break;
            }
            // label LABEL_168:
            if (0 >= 0xFF) {
                // label LABEL_169:
                // goto LABEL_170;
            }
            // label LABEL_100:
            v90 = 0 + 1;
            // label LABEL_170:
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (self == 0) {
            v150 = env;
            if (NullPointerException.class == 0) {
                v422 = NativeSupport.raw(a1);
                // label LABEL_454:
                v228 = env;
                if (Pl.class == 0) {
                    // goto LABEL_457;
                }
                if ((NativeSupport.raw(a1, v422, Pl.class)) == 0) {
                    v447 = v422 instanceof Pl;
                    // label LABEL_482:
                    if (v447 == 0) {
                        // goto LABEL_498;
                    }
                    // goto LABEL_483;
                }
                // label LABEL_433:
                if (((int)(NativeSupport.raw(70674, v596))) != 0) {
                    // label LABEL_434:
                    v429 = env;
                    v430 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v430[0] = v422;
                    v436 = Long.valueOf();
                    v430[1] = v436;
                    v437 = Long.valueOf();
                    v430[2] = v437;
                    v441 = InternalUtil.invokeSpread();
                    if (v441 != 0) {
                        Throw();
                    } else {
                        v526 = env;
                        if (NullPointerException.class == 0) {
                            v444 = NativeSupport.raw(a1);
                            // goto LABEL_480;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_450;
                    // goto LABEL_479;
                }
                // label LABEL_450:
                v444 = NativeSupport.exceptionOccurred();
                // label LABEL_480:
                v237 = env;
                if (Pl.class == 0) {
                    // goto LABEL_497;
                }
                v447 = NativeSupport.raw(a1, v444, Pl.class);
                // goto LABEL_482;
                v429 = env;
                if (Class.class == 0) {
                    // goto LABEL_479;
                }
                v449 = NativeSupport.raw(a1, 3, Class.class, 0);
                v429 = env;
                // label LABEL_479:
                v444 = NativeSupport.raw(a1);
                // goto LABEL_480;
                NativeSupport.raw(a1, v449, 2, v452);
                if (methodType == 0) {
                    // goto LABEL_450;
                }
                v456 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                // goto LABEL_450;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_450;
                }
                v458 = env;
                if (self.findStatic == 0) {
                    v444 = NativeSupport.raw(a1);
                    // goto LABEL_480;
                }
                v590 = NativeSupport.raw(a1, aBxes);
                v443.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                if (Pl.class == 0) {
                    // goto LABEL_530;
                }
                v464 = env;
                v465 = NativeSupport.raw(a1, 3, Class.class, 0, v590, v456, MethodHandles.Lookup.class);
                v464 = env;
                NativeSupport.raw(a1, v465, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_478;
                }
                v470 = env;
                if (Long.TYPE == 0) {
                    v476 = NativeSupport.raw(a1);
                    // goto LABEL_588;
                }
                v472 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v465[1] = v472;
                v465[2] = Long.TYPE;
                // label LABEL_478:
                // label LABEL_588:
                if ((v476 instanceof Pl) == 0) {
                    // goto LABEL_590;
                }
                // goto LABEL_484;
                v464 = env;
                v574 = NativeSupport.raw(a1, 3, Object.class, 0, v465);
                v574[0] = v443;
                v574[1] = "q";
                v574[2] = v475;
                v596 = InternalUtil.invokeMethodHandle();
                v596 = InternalUtil.spreadOf();
                v580 = NewGlobalRef(v596);
                v596 = sub_46EF4360ED20(a1, 70674, v580);
                // goto LABEL_434;
                // goto LABEL_478;
                v476 = NativeSupport.raw(a1);
                // goto LABEL_588;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
        }
        if (Oz.class == 0) {
            v422 = NativeSupport.exceptionOccurred();
            // goto LABEL_454;
        }
        if (self.G == 0) {
            // goto LABEL_430;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (List.class == 0) {
            // goto LABEL_430;
        }
        if (self.contains == 0) {
            // goto LABEL_430;
        }
        if (v476.G == 0) {
            v424 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_430:
                v425 = NativeSupport.exceptionOccurred();
            } else {
                v425 = NativeSupport.raw(a1);
            }
            v228 = env;
            if (Pl.class == 0) {
                // goto LABEL_457;
            }
            if ((NativeSupport.raw(a1, v425, Pl.class)) != 0) {
                // goto LABEL_433;
            }
            if ((v425 instanceof Pl) == 0) {
                // goto LABEL_498;
            }
            // label LABEL_483:
            // label LABEL_484:
            if (((int)(NativeSupport.raw(70676, v596))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v491 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v493 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v493[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v493[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v493[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v500 = MethodType.methodType();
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
                v491.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v505 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v505[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v505[1] = Long.TYPE;
                v505[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v514 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v516 = new Object[3];
                v516[0] = v491;
                v516[1] = "q";
                v516[2] = v514;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v596 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v596 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v522 = NewGlobalRef(v596);
                v596 = sub_46EF4360ED20(a1, 70676, v522);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v479 = new Object[3];
            v479[0] = v425;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v484 = Long.valueOf();
            v479[1] = v484;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v485 = Long.valueOf();
            v479[2] = v485;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v489 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v489 != 0) {
                // label LABEL_330:
                Throw();
                // goto LABEL_4;
            }
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_267;
        }
        v597 = v489.contains(&0xD8C3F7ABDCCA8E);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (((int)v597) != 0) {
            // goto LABEL_168;
        }
        if (self == 0) {
            // label LABEL_89:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        // label LABEL_91:
        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (self.G == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.add == 0) {
            // goto LABEL_4;
        }
        if (self.G == 0) {
            // goto LABEL_267;
            // goto LABEL_4;
        }
        v597 = self.G.add(v86);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            if (0 >= 0xFF) {
                // goto LABEL_169;
            }
            // goto LABEL_100;
        }
        // label LABEL_203:
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (self.b == 0) {
            // goto LABEL_4;
        }
        v598 = self.b;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v599 = 1;
        v598 = v598 + 1;
        v192 = (int)v598;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v192 = (int)v598;
        }
        self.b = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_209:
        if (((int)(NativeSupport.raw(70679, v596))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_251;
            }
            if (lookup == 0) {
                // goto LABEL_251;
            }
            v235 = Object.lookup();
            // goto LABEL_251;
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_565;
            }
            v388 = NativeSupport.raw(a1, 3, Class.class, 0);
            v210 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_565;
            }
            NativeSupport.raw(a1, v388, 0, MethodHandles.Lookup.class);
            v210 = env;
            if (String.class == 0) {
                // goto LABEL_565;
            }
            NativeSupport.raw(a1, v388, 1, String.class);
            v210 = env;
            if (MethodType.class == 0) {
                // goto LABEL_565;
            }
            NativeSupport.raw(a1, v388, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_251;
            }
            v395 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            // goto LABEL_251;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_251;
            }
            v397 = env;
            NativeSupport.raw(a1, aBxes);
            v235.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            if (Boolean.class == 0) {
                // goto LABEL_251;
            }
            v403 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_567;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v210 = env;
            v405 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_251;
            }
            v403 = env;
            v410 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v405[0] = v410;
            v405[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_251;
            }
            v413 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            v210 = env;
            v415 = NativeSupport.raw(a1, 3, Object.class, 0, v405, v395);
            v415[0] = v235;
            v415[1] = "q";
            v415[2] = v413;
            v596 = InternalUtil.invokeMethodHandle();
            v596 = InternalUtil.spreadOf();
            v421 = NewGlobalRef(v596);
            v596 = sub_46EF4360ED20(a1, 70679, v421);
            // goto LABEL_210;
            // goto LABEL_251;
            // goto LABEL_565;
            // label LABEL_567:
            v224 = NativeSupport.raw(a1);
            // goto LABEL_252;
            // label LABEL_565:
            v224 = NativeSupport.raw(a1);
            // goto LABEL_252;
            // label LABEL_566:
            v224 = NativeSupport.raw(a1);
            // goto LABEL_252;
        }
        // label LABEL_210:
        v194 = env;
        if (Object.class == 0) {
            v226 = NativeSupport.raw(a1);
            v385 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v226, Pl.class)) != 0) {
                    // goto LABEL_254;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v250 = env;
            // label LABEL_426:
            NativeSupport.raw(a1);
            // goto LABEL_4;
        }
        v195 = NativeSupport.raw(a1, 2, Object.class, 0, v72);
        if (Long.class == 0) {
            // goto LABEL_251;
        }
        if (Long.class == 0) {
            // goto LABEL_251;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_251;
        }
        v201 = Long.valueOf();
        v195[0] = v201;
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        v202 = Long.valueOf();
        v195[1] = v202;
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_251;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_251;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_251;
        }
        v206 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        if (Boolean.class == 0) {
            // goto LABEL_251;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_251;
        }
        v597 = (int)(v206.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        if (((int)v597) == 0) {
            // goto LABEL_4;
        }
        v597 = 3;
        if (AY.class == 0) {
            // goto LABEL_251;
        }
        v597 = new AY[(int)v597];
        if (v597 == 0) {
            // goto LABEL_251;
        }
        if (((int)(NativeSupport.raw(70680, v596))) != 0) {
            // goto LABEL_227;
        }
        if (Object.class == 0) {
            // goto LABEL_251;
        }
        if (lookup == 0) {
            // goto LABEL_251;
        }
        v528 = Object.lookup();
        // goto LABEL_251;
        v210 = env;
        if (Class.class == 0) {
            // goto LABEL_565;
        }
        v530 = NativeSupport.raw(a1, 3, Class.class, 0);
        v210 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v530, 0, MethodHandles.Lookup.class);
        v210 = env;
        if (String.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v530, 1, String.class);
        v210 = env;
        if (MethodType.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v530, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_251;
        }
        v537 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        // goto LABEL_251;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_251;
        }
        v397 = env;
        if (self.findStatic == 0) {
            // goto LABEL_566;
        }
        NativeSupport.raw(a1, aBxes);
        v528.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        if (Void.class == 0) {
            // goto LABEL_251;
        }
        v403 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_567;
        }
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v210 = env;
        if (Class.class == 0) {
            // goto LABEL_565;
        }
        v545 = NativeSupport.raw(a1, 3, Class.class, 0);
        v210 = env;
        if (Object.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v545, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_251;
        }
        v403 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_567;
        }
        v551 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v545[1] = v551;
        v545[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_251;
        }
        v554 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        v210 = env;
        if (Object.class == 0) {
            // goto LABEL_565;
        }
        v556 = NativeSupport.raw(a1, 3, Object.class, 0, v545, v537);
        v556[0] = v528;
        v556[1] = "q";
        v556[2] = v554;
        if (InternalUtil.class == 0) {
            // goto LABEL_251;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_251;
        }
        v596 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_251;
        }
        v596 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        v562 = NewGlobalRef(v596);
        v596 = sub_46EF4360ED20(a1, 70680, v562);
        // label LABEL_227:
        v210 = env;
        if (Object.class == 0) {
            // goto LABEL_565;
        }
        v211 = NativeSupport.raw(a1, 3, Object.class, 0);
        v211[0] = v597;
        v217 = Long.valueOf();
        v211[1] = v217;
        v218 = Long.valueOf();
        v211[2] = v218;
        InternalUtil.invokeSpread();
        v223 = env;
        if (NativeSupport.hasException()) {
            v224 = NativeSupport.raw(a1);
            // goto LABEL_252;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            // goto LABEL_4;
        }
        // label LABEL_251:
        v224 = NativeSupport.exceptionOccurred();
        // label LABEL_252:
        v237 = env;
        if (Pl.class == 0) {
            // goto LABEL_497;
        }
        if ((NativeSupport.raw(a1, v224, Pl.class)) == 0) {
            // goto LABEL_498;
        }
        // label LABEL_254:
        if (((int)(NativeSupport.raw(70681, v596))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v352 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v354 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v354[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v354[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v354[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v361 = MethodType.methodType();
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
            v352.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v366 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v366[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v366[1] = Long.TYPE;
            v366[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v375 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v377 = new Object[3];
            v377[0] = v352;
            v377[1] = "q";
            v377[2] = v375;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v596 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v596 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v383 = NewGlobalRef(v596);
            v596 = sub_46EF4360ED20(a1, 70681, v383);
        }
        v239 = new Object[3];
        v239[0] = v224;
        v244 = Long.valueOf();
        v239[1] = v244;
        v245 = Long.valueOf();
        v239[2] = v245;
        v249 = InternalUtil.invokeSpread();
        if (v249 == 0) {
            // goto LABEL_266;
        }
        v250 = env;
        // goto LABEL_426;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3e694790  (()V)
    // lift confidence: medium
    public void Y() {
            long v16;
            long v23;
            long v24;

        if (self.G == 0) {
            // goto LABEL_27;
        }
        self.G.clear();
        if (self == 0) {
        }
        if (self.G != 0) {
            v23 = self.G.addAll(&Oz.J);
            v24 = self.b;
            v24 = v24 + 1;
            v16 = (int)v24;
            // label LABEL_23:
            self.b = v16;
            return;
            v16 = (int)v24;
            // goto LABEL_23;
        } else {
            // label LABEL_27:
        }
    }

    // native EA: 0x46ef3e694ca0  (()Ljava/util/List;)
    // lift confidence: high
    public List q() {
            long v9;

            return v9 = List.copyOf(self.G);
    }

    // native EA: 0x46ef3e694e30  (()I)
    // lift confidence: high
    public int s() {
            return self.b;
    }

    // native EA: 0x46ef3e694f30  (()Ljava/util/List;)
    // lift confidence: low
    public List D() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v23;
            long v40;
            long v42;
            long v43;
            long v50;
            long v52;
            long v58;
            long v60;
            long v61;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v85;
            long v86;
            long v90;
            int v95;
            long v104;
            long v106;
            long v113;
            long v118;
            long v124;
            long v127;
            long v129;
            long v135;
            long v138;
            long v145;
            long v147;
            long v152;
            long v153;
            long v157;
            long v160;
            long v162;
            long v169;
            long v174;
            long v183;
            long v185;
            long v191;
            long v197;
            long v198;
            long v199;
            long v204;
            long v208;

        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = Oz.a ^ 0x60C291E3FDA2;
        if (((int)(NativeSupport.raw(70666, v197))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v104 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v106 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v106[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v106[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v106[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v113 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v204 = v104.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v118 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v124 = GetStaticObjectField(Long.class);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v129 = new Object[3];
            v129[0] = v104;
            v129[1] = "q";
            v129[2] = v127;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v197 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v197 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v135 = NewGlobalRef(v197);
            v197 = sub_46EF4360ED20(a1, 70666, v135);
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
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v21 = new ArrayList();
        if (v21 == 0) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (self == 0) {
            // goto LABEL_158;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v21 == 0) {
            // goto LABEL_158;
        }
        super.<init>(self.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        v198 = NativeSupport.getField(self, v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v198 == 0) {
            // label LABEL_158:
            // label LABEL_159:
            // goto LABEL_4;
        }
        v198 = v198.iterator();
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
            if (v198 == 0) {
                // goto LABEL_158;
            }
            v198 = (int)(v198.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v198) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v198 == 0) {
                // goto LABEL_158;
            }
            v198 = v198.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (od.class == 0) {
                // goto LABEL_4;
            }
            if ((v198 instanceof od) == 0) {
                // goto LABEL_159;
            }
            if (v19 != 0) {
                // goto LABEL_137;
            }
            if (((int)(NativeSupport.raw(70668, v197))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_143;
                }
                if (lookup == 0) {
                    // goto LABEL_143;
                }
                v40 = Object.lookup();
                // goto LABEL_143;
                v42 = env;
                if (Class.class == 0) {
                    // goto LABEL_135;
                }
                v43 = NativeSupport.raw(a1, 3, Class.class, 0);
                v42 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
                v42 = env;
                if (String.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v43, 1, String.class);
                v42 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v43, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_143;
                }
                v50 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                // goto LABEL_143;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_143;
                }
                v52 = env;
                if (self.findStatic == 0) {
                    v138 = NativeSupport.raw(a1);
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, aBxes);
                v208 = v40.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (Integer.class == 0) {
                    // goto LABEL_143;
                }
                v58 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_191;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v42 = env;
                // label LABEL_135:
                v138 = NativeSupport.raw(a1);
                // goto LABEL_144;
                NativeSupport.raw(a1, v60, 0, v61);
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                v58 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_191;
                }
                v66 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v60[1] = v66;
                v60[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_143;
                }
                v69 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                v42 = env;
                if (Object.class == 0) {
                    // goto LABEL_135;
                }
                v71 = NativeSupport.raw(a1, 3, Object.class, 0, v60, v50);
                v71[0] = v40;
                v71[1] = "\u00d2";
                v71[2] = v69;
                if (InternalUtil.class == 0) {
                    // goto LABEL_143;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_143;
                }
                v197 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_143;
                }
                v197 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                v77 = NewGlobalRef(v197);
                v197 = sub_46EF4360ED20(a1, 70668, v77);
            }
            v42 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            v79 = NativeSupport.raw(a1, 3, Object.class, 0);
            v79[0] = v198;
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_143;
            }
            v85 = Long.valueOf();
            v79[1] = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v86 = Long.valueOf();
            v79[2] = v86;
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_143;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_143;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_143;
            }
            v90 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Integer.class == 0) {
                // goto LABEL_143;
            }
            if (self.intValue == 0) {
                // goto LABEL_143;
            }
            v199 = v90.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v42 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_135;
            }
            v199 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v199);
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (List.class == 0) {
                // goto LABEL_143;
            }
            if (self.add == 0) {
                // goto LABEL_143;
            }
            if (v21 == 0) {
                v58 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_143:
                    v138 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_191:
                    v138 = NativeSupport.raw(a1);
                }
                // label LABEL_144:
                v145 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v138, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(70670, v197))) != 0) {
                            // goto LABEL_147;
                        }
                        v160 = Object.lookup();
                        v162 = new Class[3];
                        v162[0] = MethodHandles.Lookup.class;
                        v162[1] = String.class;
                        v162[2] = MethodType.class;
                        v169 = MethodType.methodType();
                        v160.findStatic();
                        v174 = new Class[3];
                        v174[0] = Object.class;
                        v174[1] = Long.TYPE;
                        v174[2] = Long.TYPE;
                        v183 = MethodType.methodType();
                        v185 = new Object[3];
                        v185[0] = v160;
                        v185[1] = "q";
                        v185[2] = v183;
                        v197 = InternalUtil.invokeMethodHandle();
                        v197 = InternalUtil.spreadOf();
                        v191 = NewGlobalRef(v197);
                        v197 = sub_46EF4360ED20(a1, 70670, v191);
                        // label LABEL_147:
                        v147 = new Object[3];
                        v147[0] = v138;
                        v152 = Long.valueOf();
                        v147[1] = v152;
                        v153 = Long.valueOf();
                        v147[2] = v153;
                        v157 = InternalUtil.invokeSpread();
                        if (v157 == 0) {
                            // goto LABEL_158;
                        }
                        Throw();
                        // goto LABEL_4;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v138);
                // goto LABEL_4;
            }
            v198 = v157.add(&0x2A21F8E2BE95E077);
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (0 >= 0xFF) {
            } else {
                v95 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        // label LABEL_137:
        if (0 != 0) {
            PopLocalFrame(v21);
        }
            return PopLocalFrame(v21);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e697330  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e697340  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x69E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Oz.d == 0) {
            // goto LABEL_206;
        }
        v158 = Oz.d.get(v9);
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
        if (Oz.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Oz.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Oz.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Oz.c, v40, 2);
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
        if (Oz.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Oz.e.get(v158);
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
            if (((int)(NativeSupport.raw(70675, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 70675, v119);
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
            if (((int)(NativeSupport.raw(70677, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 70677, v125);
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
                        if (((int)(NativeSupport.raw(70678, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x7A004F002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 70678, v155);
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
            if (Oz.class == 0) {
                // goto LABEL_185;
            }
            if (Oz.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Oz.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Oz.class, Oz.e);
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
        if (Oz.d == 0) {
            // goto LABEL_206;
        }
        v158 = Oz.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3e699650  ((IJIIJ)I)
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

    // native EA: 0x46ef3e699750  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Oz.a(v73);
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

    // native EA: 0x46ef3e69a350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Oz.class == 0) {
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
        if (((int)(NativeSupport.raw(70682, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 70682, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(70683, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 70683, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(70684, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 70684, v86);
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

    // native EA: 0x46ef3e69b5c0  ((JJ)I)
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
        if (Oz.class == 0) {
            // goto LABEL_138;
        }
        if (Oz.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Oz.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Oz.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Oz.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Oz.class == 0) {
            // goto LABEL_138;
        }
        if (Oz.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Oz.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Oz.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Oz.f[0] != 0) && ((Oz.f[0] instanceof String) != 0)) {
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
                    v62 = ((-35) + ((v5 >> 35) & 0x7F)) + ((((-35) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Oz.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Oz.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Oz.f[0].toCharArray();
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
                        if (Oz.class == 0) {
                            break;
                        }
                        if (Oz.g == 0) {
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
                        if (Oz.g == 0) {
                            // goto LABEL_135;
                        }
                        Oz.g[(int)v6] = v50;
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

    // native EA: 0x46ef3e69c480  (()V)
    // lift confidence: low
    private static void a() {
            long v44;
            long v46;
            long v48;
            long v50;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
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
            Object[] v160 = new Object[3];
            Object[] v163 = new Object[3];
            Object[] v165 = new Object[4];
            Object[] v167 = new Object[4];
            Object[] v169 = new Object[5];
            Object[] v172 = new Object[8];
            Object[] v185 = new Object[4];
            Object[] v186 = new Object[8];
            Object[] v188 = new Object[6];
            Object[] v189 = new Object[6];
            Object[] v190 = new Object[14];

        if (((int)(NativeSupport.raw(70685, v129))) != 0) {
            if (Oz.f == 0) {
                // goto LABEL_76;
            }
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x4C006D003A0035);
            v129 = v48.intern();
            v50 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 70685, v50);
            if (Oz.f == 0) {
                // goto LABEL_76;
            }
        }
        Oz.f[0] = v129;
        if (((int)(NativeSupport.raw(70686, v128))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v52 = NativeSupport.newString(&0x140042006D0043);
            v128 = v52.intern();
            v54 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 70686, v54);
        }
        Oz.f[1] = v128;
        if (((int)(NativeSupport.raw(70687, v127))) != 0) {
        } else {
            __rdtsc();
            v55 = NativeSupport.newString(&0x41002200670035);
            v127 = v55.intern();
            v57 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 70687, v57);
        }
        Oz.f[2] = v127;
        if (((int)(NativeSupport.raw(70688, v126))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&0xB002A0056007F);
            v126 = v58.intern();
            v60 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 70688, v60);
        }
        Oz.f[3] = v126;
        if (((int)(NativeSupport.raw(70689, v125))) != 0) {
        } else {
            __rdtsc();
            v61 = NativeSupport.newString(&0x38007D00290065);
            v125 = v61.intern();
            v63 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(env, 70689, v63);
        }
        Oz.f[4] = v125;
        Oz.f[5] = Integer.TYPE;
        if (((int)(NativeSupport.raw(70690, v124))) != 0) {
            if (Oz.g == 0) {
                // goto LABEL_76;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v64 = NativeSupport.newString(stack);
            v124 = v64.intern();
            v66 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(env, 70690, v66);
            if (Oz.g == 0) {
                // goto LABEL_76;
            }
        }
        Oz.g[5] = v124;
        if (((int)(NativeSupport.raw(70691, v123))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v67 = NativeSupport.newString(&0x22005B002E006D);
            v123 = v67.intern();
            v69 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(env, 70691, v69);
        }
        Oz.f[6] = v123;
        Oz.f[7] = Void.TYPE;
        if (((int)(NativeSupport.raw(70692, v122))) != 0) {
            if (Oz.g == 0) {
                // goto LABEL_76;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v70 = NativeSupport.newString(stack);
            v122 = v70.intern();
            v72 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(env, 70692, v72);
            if (Oz.g == 0) {
                // goto LABEL_76;
            }
        }
        Oz.g[7] = v122;
        if (((int)(NativeSupport.raw(70693, v121))) != 0) {
        } else {
            __rdtsc();
            v73 = NativeSupport.newString(&0x5D007B00330034);
            v121 = v73.intern();
            v75 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(env, 70693, v75);
        }
        Oz.f[8] = v121;
        Oz.f[9] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(70694, v120))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v76 = NativeSupport.newString(stack);
            v120 = v76.intern();
            v78 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(env, 70694, v78);
            if (Oz.g == 0) {
                // goto LABEL_76;
            }
            // goto LABEL_55;
        }
        if (Oz.g != 0) {
            // label LABEL_55:
            Oz.g[9] = v120;
            Oz.f[10] = Float.TYPE;
            if (((int)(NativeSupport.raw(70695, v119))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v44 = NativeSupport.newString(stack);
                v119 = v44.intern();
                v46 = NewGlobalRef(v119);
                v119 = sub_46EF4360ED20(env, 70695, v46);
            }
            if (Oz.g != 0) {
                Oz.g[10] = v119;
                if (((int)(NativeSupport.raw(70696, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v79 = NativeSupport.newString(stack);
                    v118 = v79.intern();
                    v81 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 70696, v81);
                }
                Oz.f[11] = v118;
                if (((int)(NativeSupport.raw(70697, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v117 = v83.intern();
                    v85 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 70697, v85);
                }
                Oz.f[12] = v117;
                if (((int)(NativeSupport.raw(70698, v116))) != 0) {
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
                    v87 = NativeSupport.newString(&0x360064001B002A);
                    v116 = v87.intern();
                    v89 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 70698, v89);
                }
                Oz.f[13] = v116;
                if (((int)(NativeSupport.raw(70699, v115))) != 0) {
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
                    v91 = NativeSupport.newString(stack);
                    v115 = v91.intern();
                    v93 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 70699, v93);
                }
                Oz.f[14] = v115;
                if (((int)(NativeSupport.raw(70700, v114))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v95 = NativeSupport.newString(stack);
                    v114 = v95.intern();
                    v97 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 70700, v97);
                }
                Oz.f[15] = v114;
                if (((int)(NativeSupport.raw(70701, v113))) != 0) {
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
                    v99 = NativeSupport.newString(stack);
                    v113 = v99.intern();
                    v101 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 70701, v101);
                }
                Oz.f[16] = v113;
                if (((int)(NativeSupport.raw(70702, v112))) != 0) {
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
                    v103 = NativeSupport.newString(stack);
                    v112 = v103.intern();
                    v105 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 70702, v105);
                }
                Oz.f[17] = v112;
                if (((int)(NativeSupport.raw(70703, v111))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v107 = NativeSupport.newString(stack);
                    v111 = v107.intern();
                    v109 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 70703, v109);
                }
                Oz.f[18] = v111;
                return;
            }
        }
        // label LABEL_76:
    }

    // native EA: 0x46ef3e69e7b0  ((JJ)Ljava/lang/Class;)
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

        v53 = Oz.a(arg0);
        v54 = v53;
        if (Oz.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Oz.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Oz.f[0] == 0) || (v15 = Oz.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Oz.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Oz.class == 0) {
            // goto LABEL_41;
        }
        if (Oz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Oz.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Oz.class, Oz.g);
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
        if (Oz.class == 0) {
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
        if (Oz.class == 0) {
            // goto LABEL_41;
        }
        if (Oz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Oz.class, Oz.f);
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

    // native EA: 0x46ef3e69ef90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e69f410  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.a == 0) {
            // goto LABEL_4;
        }
        v30 = Oz.a(arg0);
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
                if (Oz.class == 0) {
                    // goto LABEL_4;
                }
                if (Oz.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Oz.b(v30);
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

    // native EA: 0x46ef3e69f7f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.a == 0) {
            // goto LABEL_4;
        }
        v150 = Oz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oz.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Oz.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Oz.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.f[0] != 0) {
            v16 = Oz.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Oz.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Oz.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Oz.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Oz.g[0] != 0) {
                        v150 = Oz.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Oz.g[0] != 0) {
                            v150 = Oz.g[0].substring(v151);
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
                            if (Oz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Oz.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Oz.b(v150);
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
                            if (Oz.g[0] != 0) {
                                v150 = Oz.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Oz.g[0] != 0) {
                                    v150 = Oz.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Oz.g[0] != 0) {
                                        v150 = Oz.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Oz.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Oz.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Oz.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Oz.f == 0) {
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
                                                if (Oz.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Oz.f[(int)v151] = v124;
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
                                                        if (Oz.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Oz.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Oz.b(v150);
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
                                            if (Oz.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Oz.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(70712, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 70712, v94);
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
                                                if (((int)(NativeSupport.raw(70715, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 70715, v148);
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
                                            if (Oz.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Oz.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Oz.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Oz.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Oz.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Oz.b(&0x2D97C3FD39324);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Oz.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Oz.class == 0) {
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
        v108 = Oz.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Oz.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Oz.f[0].getKey();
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

    // native EA: 0x46ef3e6a17d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e6a1f50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.a == 0) {
            // goto LABEL_4;
        }
        v37 = Oz.a(arg0);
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
                if (Oz.class == 0) {
                    // goto LABEL_4;
                }
                if (Oz.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Oz.b(v37);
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

    // native EA: 0x46ef3e6a23b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.a == 0) {
            // goto LABEL_4;
        }
        v315 = Oz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oz.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Oz.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Oz.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Oz.f[0] == 0) || (v16 = Oz.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Oz.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Oz.f[0] != 0) {
                v315 = Oz.f[0].getKey();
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
        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.b == 0) {
            // goto LABEL_4;
        }
        v315 = Oz.b(v315);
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
                if (Oz.class == 0) {
                    // goto LABEL_4;
                }
                if (Oz.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Oz.b(v315);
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
        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Oz.a == 0) {
                // goto LABEL_4;
            }
            v315 = Oz.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(70704, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 70704, v105);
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
                v315 = Oz.b(&0x2D97C3FD39324);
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
                            if (Oz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Oz.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Oz.b(v315);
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
                        if (Oz.f == 0) {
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
                        if (Oz.f == 0) {
                            // goto LABEL_289;
                        }
                        Oz.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(70705, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 70705, v172);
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
                        if (((int)(NativeSupport.raw(70706, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 70706, v197);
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
                        if (Oz.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Oz.f[0].getName();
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
                        if (Oz.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Oz.f[0].getName();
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
                                if (((int)(NativeSupport.raw(70707, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 70707, v223);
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
                        if (Oz.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Oz.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Oz.b(&0x2D97C3FD39324);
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
            if (Oz.class == 0) {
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

    // native EA: 0x46ef3e6a58d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 201)) > 0x21) || (, !(_bittest64(&0x200080001, (int)(v139 + 55))))) {
            if (((int)v139) != 97) {
                if (Oz.class == 0) {
                    // goto LABEL_19;
                }
                if (Oz.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Oz.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Oz.class, Oz.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Oz.f == 0) {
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
                v139 = NativeSupport.raw(a1, Oz.class, Oz.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Oz.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Oz.class, Oz.a, arg4);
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
                                    if (v139 == 113) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 210) {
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
        if (Oz.class == 0) {
            // goto LABEL_19;
        }
        if (Oz.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Oz.class, Oz.c, arg4);
        v20 = env;
        if (Oz.f == 0) {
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
        v139 = NativeSupport.raw(a1, Oz.class, Oz.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Oz.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Oz.class, Oz.a, arg4);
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
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 220:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 201:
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
        if (((int)(NativeSupport.raw(70708, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 70708, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(70709, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 70709, v111);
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
        if (((int)(NativeSupport.raw(70710, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 70710, v114);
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

    // native EA: 0x46ef3e6a76f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Oz.a(arg0);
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

    // native EA: 0x46ef3e6a7d70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Oz.class == 0) {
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
        if (Oz.class == 0) {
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
        if (((int)(NativeSupport.raw(70711, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 70711, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(70713, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 70713, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(70714, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 70714, v79);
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
            super.<init>(v86, Oz.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e6a8f20  (()V)
    // lift confidence: low
    private static void _29c9b4ea48e76009ea7686e8368f33e6() {
            long v24;
            long v29;
            long v34;
            long v38;
            int v43;
            long v46;
            long v48;
            long v49;
            long v51;
            int v53;
            int v56;
            long v63;
            long v68;
            long v70;
            long v71;
            long v73;
            int v75;
            long v78;
            long v79;
            long v81;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            int v105;
            int v107;
            long v109;
            int v110;
            long v112;
            int v113;
            long v115;
            int v116;
            long v118;
            int v119;
            int v121;
            int v125;
            long v126;
            int v127;
            long v128;
            int v129;
            long v130;
            int v131;
            long v132;
            int v133;
            long v134;
            int v135;
            long v136;
            int v137;
            long v138;
            int v139;
            long v140;
            int v146;
            int v149;
            int v150;
            long v159;
            long v165;
            long v167;
            long v174;
            long v183;
            long v190;
            long v192;
            long v198;
            long v200;
            long v204;
            long v208;
            long v212;
            long v218;
            long v220;
            long v227;
            long v232;
            long v248;
            long v250;
            long v256;
            long v258;
            long v263;
            long v265;
            long v266;
            long v271;
            long v272;
            long v276;
            long v278;
            long v280;
            long v287;
            long v292;
            long v308;
            long v310;
            long v314;
            long v316;
            long v321;
            long v323;
            long v324;
            long v329;
            long v330;
            long v334;
            long v336;
            long v338;
            long v345;
            long v350;
            long v366;
            long v368;
            long v372;
            long v374;
            long v379;
            long v381;
            long v382;
            long v387;
            long v388;
            long v392;
            long v394;
            long v396;
            long v403;
            long v408;
            long v424;
            long v426;
            long v430;
            long v432;
            long v437;
            long v439;
            long v440;
            long v445;
            long v446;
            long v450;
            long v452;
            long v454;
            long v461;
            long v466;
            long v482;
            long v484;
            long v488;
            long v490;
            long v495;
            long v497;
            long v498;
            long v503;
            long v504;
            long v508;
            long v510;
            long v512;
            long v519;
            long v524;
            long v540;
            long v542;
            long v546;
            long v548;
            long v553;
            long v555;
            long v556;
            long v561;
            long v562;
            long v566;
            long v568;
            long v570;
            long v577;
            long v582;
            long v598;
            long v600;
            long v604;
            long v606;
            long v611;
            long v613;
            long v614;
            long v619;
            long v620;
            long v624;
            long v626;
            long v628;
            long v635;
            long v640;
            long v656;
            long v658;
            long v662;
            long v664;
            long v669;
            long v671;
            long v672;
            long v677;
            long v678;
            long v682;
            long v684;
            long v686;
            long v693;
            long v698;
            long v714;
            long v716;
            long v720;
            long v722;
            long v727;
            long v729;
            long v730;
            long v735;
            long v736;
            long v740;
            long v767;
            long v768;
            long v769;
            long v770;
            long v771;
            long v772;
            long v773;
            long v774;
            long v775;
            long v778;
            long v789;
            long v793;
            long v794;
            long v795;
            long v796;
            long v797;
            int v819;
            Object[] v820 = new Object[2];
            Object[] v822 = new Object[4];
            Object[] v824 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v768 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v768 == 0) {
            // goto LABEL_623;
        }
        v768 = v768.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qE == 0) {
            // goto LABEL_4;
        }
        v768 = odd.qE(v768);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.a == 0) {
            // goto LABEL_4;
        }
        Oz.a = v768;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v789 = Oz.a ^ 0x662C6104EB07;
        v768 = (int)(((Oz.a ^ 0x662C6104EB07) >> 32) >>> 32);
        v768 = 19;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v768 = new Object[(int)v768];
        if (v768 == 0) {
            // goto LABEL_4;
        }
        if (Oz.f == 0) {
            // goto LABEL_4;
        }
        Oz.f = v768;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v768 = 19;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v768 = new String[(int)v768];
        if (v768 == 0) {
            // goto LABEL_4;
        }
        if (Oz.g == 0) {
            // goto LABEL_4;
        }
        Oz.g = v768;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oz.a == 0) {
            // goto LABEL_4;
        }
        Oz.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v24 = new HashMap();
        if (v24 == 0) {
            // goto LABEL_4;
        }
        v770.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v24 == 0) {
            // goto LABEL_623;
        }
        super.<init>(v770);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oz.class == 0) {
            // goto LABEL_4;
        }
        if (Oz.e == 0) {
            // goto LABEL_4;
        }
        Oz.e = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(70716, v796))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v796 = v46.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v48 = NewGlobalRef(v796);
            v29 = sub_46EF4360ED20(env, 70716, v48);
        }
        v768 = Cipher.getInstance(v29);
        v769 = (int)(((int)(v768 >>> 32)) >>> 32);
        v769 = 2;
        if (((int)(NativeSupport.raw(70717, v795))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v795 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v795);
            v34 = sub_46EF4360ED20(env, 70717, v51);
        }
        v770.m256i_i64[0] = v34;
        v770.m256i_i64[0] = SecretKeyFactory.getInstance(v770);
        v770.m256i_i32[2] = 8;
        v38 = new byte[8];
        v770.m256i_i64[1] = v38;
        if (v38 != 0) {
            v770.m256i_i64[2] = v38;
            v770.m256i_i32[6] = 0;
            v772 = 56;
            v771 = (int)(SHIBYTE(Oz.a));
            if ((v770.m256i_i32[6] >= v38.length) || (v770.m256i_i32[6] < 0)) {
                // label LABEL_173:
                // goto LABEL_624;
            }
            NativeSupport.setByteArrayRegion(v38, v770.m256i_u32[6], 1, v771);
            while (1) {
                v770.m256i_i64[2] = v770.m256i_i64[1];
                v770.m256i_i32[6] = 1;
                v773 = 8;
                v772 = 56;
                v771 = (int)((byte)(((long)(v789 << 8)) >> 56));
                if (v770.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v770.m256i_i64[1].length;
                if ((v770.m256i_i32[6] >= v56) || (v770.m256i_i32[6] < 0)) {
                    // goto LABEL_173;
                }
                NativeSupport.setByteArrayRegion(v770.m256i_i64[1], v770.m256i_u32[6], 1, v771);
                if (0 < 0xFF) {
                    v53 = 0 + 1;
                } else {
                    v819 = *v770.m256i_i8;
                    *v770.m256i_i8 = v819;
                }
                v770.m256i_i32[4] = ++v43;
                v770.m256i_i32[6] = 8;
                if (8 == 64) {
                    v770.m256i_i64[2] = new DESKeySpec();
                    if (v770.m256i_i64[2] != 0) {
                        *(v770.m256i_u64[2]) = *(v770.m256i_u64[1]);
                        v770.m256i_i64[1] = v770.m256i_i64[3];
                        v770.m256i_i64[2] = v770.m256i_i64[3];
                        v770.m256i_i64[3] = v770.m256i_i64[2];
                        if (v770.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v770.m256i_u64[3]);
                        if (v770.m256i_i64[0] == 0) {
                            break;
                        }
                        v770.m256i_i64[0] = v770.m256i_i64[0].generateSecret(v770.m256i_u64[1]);
                        v63 = new IvParameterSpec();
                        v770.m256i_i64[1] = v63;
                        if (v63 != 0) {
                            v770.m256i_i64[2] = v63;
                            v770.m256i_i32[6] = 8;
                            v770.m256i_i64[3] = new byte[8];
                            if (v770.m256i_i64[3] != 0) {
                                if (v770.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v770.m256i_u64[3]);
                                if (v768 == 0) {
                                    break;
                                }
                                v768.init(v769);
                                v768 = 2;
                                v68 = new long[2];
                                if (v68 != 0) {
                                    v768 = 0;
                                    if (((int)(NativeSupport.raw(70718, v794))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v71 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v794 = v71.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v73 = NewGlobalRef(v794);
                                        v70 = sub_46EF4360ED20(env, 70718, v73);
                                    }
                                    v768 = sub_46EF4360F510(env, v70);
                                    v769 = 0;
                                    v770.m256i_i32[0] = 8;
                                    while (1) {
                                        v797 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v70 == 0) {
                                            // goto LABEL_623;
                                        }
                                        v768 = v70.substring(v769);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(70720, v793))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v79 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v793 = v79.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v81 = NewGlobalRef(v793);
                                            v78 = sub_46EF4360ED20(env, 70720, v81);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v768 == 0) {
                                            // goto LABEL_623;
                                        }
                                        v768 = v768.getBytes(v78);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v769 = 0;
                                        v770.m256i_i64[0] = v768;
                                        v770.m256i_i32[2] = 0;
                                        if (v768 == 0) {
                                            // goto LABEL_623;
                                        }
                                        if (v770.m256i_i32[2] >= v768.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[2] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v85 = GetPrimitiveArrayCritical(v768, 0);
                                        v770.m256i_i32[0] = *(v85 + v770.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v768, v85, 2);
                                        v770.m256i_i64[0] = ((long)v770.m256i_u32[0]) << 56;
                                        v770.m256i_i64[1] = v768;
                                        v770.m256i_i32[4] = 1;
                                        if (v770.m256i_i32[4] >= v768.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v87 = GetPrimitiveArrayCritical(v768, 0);
                                        v770.m256i_i32[2] = *(v87 + v770.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v768, v87, 2);
                                        v770.m256i_i64[2] = 2;
                                        v770.m256i_i64[0] = ((long)v770.m256i_u8[8]) << 48;
                                        v770.m256i_i64[1] = v768;
                                        if (v770.m256i_i32[4] >= v768.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v89 = GetPrimitiveArrayCritical(v768, 0);
                                        v770.m256i_i32[2] = *(v89 + v770.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v768, v89, 2);
                                        v770.m256i_i64[2] = 3;
                                        v770.m256i_i64[0] = ((long)v770.m256i_u8[8]) << 40;
                                        v770.m256i_i64[1] = v768;
                                        if (v770.m256i_i32[4] >= v768.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v91 = GetPrimitiveArrayCritical(v768, 0);
                                        v770.m256i_i32[2] = *(v91 + v770.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v768, v91, 2);
                                        v770.m256i_i64[2] = 4;
                                        v770.m256i_i64[0] = ((long)v770.m256i_u8[8]) << 32;
                                        v770.m256i_i64[1] = v768;
                                        if (v770.m256i_i32[4] >= v768.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v93 = GetPrimitiveArrayCritical(v768, 0);
                                        v770.m256i_i32[2] = *(v93 + v770.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v768, v93, 2);
                                        v770.m256i_i64[2] = 5;
                                        v770.m256i_i64[0] = (int)(v770.m256i_i32[2] << 24);
                                        v770.m256i_i64[1] = v768;
                                        if (v770.m256i_i32[4] >= v768.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v95 = GetPrimitiveArrayCritical(v768, 0);
                                        v770.m256i_i32[2] = *(v95 + v770.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v768, v95, 2);
                                        v770.m256i_i64[2] = 6;
                                        v770.m256i_i64[0] = v770.m256i_u8[8] << 16;
                                        v770.m256i_i64[1] = v768;
                                        if (v770.m256i_i32[4] >= v768.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v97 = GetPrimitiveArrayCritical(v768, 0);
                                        v770.m256i_i32[2] = *(v97 + v770.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v768, v97, 2);
                                        v770.m256i_i64[2] = 7;
                                        v770.m256i_i64[0] = (int)(v770.m256i_i16[4] << 8);
                                        v770.m256i_i64[1] = v768;
                                        if ((v770.m256i_i32[4] >= v768.length) || (v770.m256i_i32[4] < 0)) {
                                            // goto LABEL_173;
                                        }
                                        v99 = GetPrimitiveArrayCritical(v768, 0);
                                        v770.m256i_i32[2] = *(v99 + v770.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v768, v99, 2);
                                        v770.m256i_i64[0] = v770.m256i_u8[8];
                                        v770.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v770.m256i_u64[1]) = *v770.m256i_i8;
                                        v770.m256i_i64[0] = v770.m256i_i64[2];
                                        v770.m256i_i32[2] = 8;
                                        v101 = new byte[8];
                                        v770.m256i_i64[1] = v101;
                                        if (v101 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v770.m256i_i64[2] = v101;
                                        v770.m256i_i32[6] = 0;
                                        v772 = 56;
                                        v771 = (int)(SHIBYTE(v770.m256i_u64[1]));
                                        if (v770.m256i_i32[6] >= v101.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v101, v770.m256i_u32[6], 1, v771);
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v770.m256i_i32[6] = 1;
                                        v772 = 48;
                                        v771 = (int)(SBYTE6(v770.m256i_u64[1]));
                                        v105 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v105) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v770.m256i_i64[1], v770.m256i_u32[6], 1, v771);
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v770.m256i_i32[6] = 2;
                                        v772 = 40;
                                        v771 = (int)(SBYTE5(v770.m256i_u64[1]));
                                        v107 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v107) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v770.m256i_i64[1], v770.m256i_u32[6], 1, v771);
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v770.m256i_i32[6] = 3;
                                        v772 = 32;
                                        v109 = (int)(v770.m256i_u64[1] >>> 32);
                                        v109 = SBYTE4(v770.m256i_u64[1]);
                                        v110 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v110) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v770.m256i_i64[1], v770.m256i_u32[6], 1, v109);
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v770.m256i_i32[6] = 4;
                                        v772 = 24;
                                        v112 = v770.m256i_u64[1] >> 24;
                                        v112 = SBYTE3(v770.m256i_u64[1]);
                                        v113 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v113) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v770.m256i_i64[1], v770.m256i_u32[6], 1, v112);
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v770.m256i_i32[6] = 5;
                                        v772 = 16;
                                        v115 = v770.m256i_u64[1] >> 16;
                                        v115 = SBYTE2(v770.m256i_u64[1]);
                                        v116 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v116) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v770.m256i_i64[1], v770.m256i_u32[6], 1, v115);
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v770.m256i_i32[6] = 6;
                                        v772 = 8;
                                        v118 = v770.m256i_u64[1] >> 8;
                                        v118 = SBYTE1(v770.m256i_u64[1]);
                                        v119 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v119) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v770.m256i_i64[1], v770.m256i_u32[6], 1, v118);
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v770.m256i_i32[6] = 7;
                                        v771 = (int)(((int)(v770.m256i_u64[1] >>> 32)) >>> 32);
                                        v771 = (byte)v770.m256i_u64[1];
                                        v121 = v770.m256i_i64[1].length;
                                        if ((v770.m256i_i32[6] >= v121) || (v770.m256i_i32[6] < 0)) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v770.m256i_i64[1], v770.m256i_u32[6], 1, v771);
                                        v770.m256i_i64[1] = v768;
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v770.m256i_i64[1] == 0) {
                                            // goto LABEL_623;
                                        }
                                        v770.m256i_i64[1] = v770.m256i_i64[1].doFinal(v770.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v770.m256i_i32[4] = 0;
                                        if (v770.m256i_i64[1] == 0) {
                                            // goto LABEL_623;
                                        }
                                        v125 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[4] >= v125) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v126 = GetPrimitiveArrayCritical(v770.m256i_i64[1], 0);
                                        v770.m256i_i32[2] = *(v126 + v770.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v770.m256i_i64[1], v126, 2);
                                        v770.m256i_i64[1] = ((long)v770.m256i_u32[2]) << 56;
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v770.m256i_i32[6] = 1;
                                        v127 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v127) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v128 = GetPrimitiveArrayCritical(v770.m256i_i64[1], 0);
                                        v770.m256i_i32[4] = *(v128 + v770.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v770.m256i_i64[1], v128, 2);
                                        v770.m256i_i64[3] = 2;
                                        v770.m256i_i64[1] = ((long)v770.m256i_u8[16]) << 48;
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v129 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v129) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v130 = GetPrimitiveArrayCritical(v770.m256i_i64[1], 0);
                                        v770.m256i_i32[4] = *(v130 + v770.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v770.m256i_i64[1], v130, 2);
                                        v770.m256i_i64[3] = 3;
                                        v770.m256i_i64[1] = ((long)v770.m256i_u8[16]) << 40;
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v131 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v131) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v132 = GetPrimitiveArrayCritical(v770.m256i_i64[1], 0);
                                        v770.m256i_i32[4] = *(v132 + v770.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v770.m256i_i64[1], v132, 2);
                                        v770.m256i_i64[3] = 4;
                                        v770.m256i_i64[1] = ((long)v770.m256i_u8[16]) << 32;
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v133 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v133) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v134 = GetPrimitiveArrayCritical(v770.m256i_i64[1], 0);
                                        v770.m256i_i32[4] = *(v134 + v770.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v770.m256i_i64[1], v134, 2);
                                        v770.m256i_i64[3] = 5;
                                        v770.m256i_i64[1] = (int)(v770.m256i_i32[4] << 24);
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v135 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v135) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v136 = GetPrimitiveArrayCritical(v770.m256i_i64[1], 0);
                                        v770.m256i_i32[4] = *(v136 + v770.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v770.m256i_i64[1], v136, 2);
                                        v770.m256i_i64[3] = 6;
                                        v770.m256i_i64[1] = v770.m256i_u8[16] << 16;
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v137 = v770.m256i_i64[1].length;
                                        if (v770.m256i_i32[6] >= v137) {
                                            // goto LABEL_173;
                                        }
                                        if (v770.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v138 = GetPrimitiveArrayCritical(v770.m256i_i64[1], 0);
                                        v770.m256i_i32[4] = *(v138 + v770.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v770.m256i_i64[1], v138, 2);
                                        v770.m256i_i64[3] = 7;
                                        v770.m256i_i64[1] = (int)(v770.m256i_i16[8] << 8);
                                        v770.m256i_i64[2] = v770.m256i_i64[1];
                                        v139 = v770.m256i_i64[1].length;
                                        if ((v770.m256i_i32[6] >= v139) || (v770.m256i_i32[6] < 0)) {
                                            // goto LABEL_173;
                                        }
                                        v140 = GetPrimitiveArrayCritical(v770.m256i_i64[1], 0);
                                        v770.m256i_i32[4] = *(v140 + v770.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v770.m256i_i64[1], v140, 2);
                                        v770.m256i_i64[3] = 255;
                                        v770.m256i_i64[1] = v770.m256i_u8[16];
                                        *(v770.m256i_u64[1]) = *v770.m256i_i8;
                                        v770.m256i_i64[0] = v770.m256i_i64[2];
                                        if (((int)(v797 + 1)) < 0x100) {
                                            v146 = v797 + 1;
        }
                                        if (v68 == 0) {
                                            // goto LABEL_623;
                                        }
                                        if ((((int)v769) >= v68.length) || (((int)v769) < 0)) {
                                            // goto LABEL_173;
                                        }
                                        SetLongArrayRegion(v68, (int)v769, 1, v770.m256i_i64[0]);
                                        v768 = 8;
                                        v769 = v768;
                                        if (8 >= v768) {
                                            Oz.c = v68;
                                            v159 = new ConcurrentHashMap();
                                            if (v159 != 0) {
                                                if (v159 == 0) {
                                                    // goto LABEL_623;
                                                }
                                                super.<init>();
                                                Oz.d = v159;
                                                v768 = 5791;
                                                v770.m256i_i64[0] = 0x48D62922ABE62C87;
                                                v769 = Oz.a ^ 0x48D64F0ECAE2C780;
                                                if (((int)(NativeSupport.raw(70723, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v165 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v174 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v165.findStatic();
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
                                                    v183 = new Class[2];
                                                    v183[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v183[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v190 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v192 = new Object[3];
                                                    v192[0] = v165;
                                                    v192[1] = "v";
                                                    v192[2] = v190;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v198 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70723, v198);
                                                }
                                                v200 = new Object[2];
                                                v204 = Integer.valueOf();
                                                v200[0] = v204;
                                                v208 = Long.valueOf();
                                                v200[1] = v208;
                                                v212 = InternalUtil.invokeSpread();
                                                v768 = v212.intValue();
                                                Oz.X = (int)v768;
                                                v768 = 0;
                                                v769 = 0;
                                                v770.m256i_i32[0] = 0;
                                                v770.m256i_i64[1] = 0x3C8312B75F549959;
                                                v770.m256i_i64[2] = v789;
                                                if (((int)(NativeSupport.raw(70729, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v218 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v220 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v220[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v220[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v220[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v227 = MethodType.methodType();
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
                                                    v218.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v232 = new Class[5];
                                                    if (Float.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Float.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v232[0] = Float.TYPE;
                                                    v232[1] = Float.TYPE;
                                                    v232[2] = Float.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v232[3] = Long.TYPE;
                                                    v232[4] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v248 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v250 = new Object[3];
                                                    v250[0] = v218;
                                                    v250[1] = "q";
                                                    v250[2] = v248;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v256 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70729, v256);
                                                }
                                                v258 = new Object[5];
                                                v263 = Float.valueOf();
                                                v258[0] = v263;
                                                v265 = Float.valueOf();
                                                v258[1] = v265;
                                                v266 = Float.valueOf();
                                                v258[2] = v266;
                                                v271 = Long.valueOf();
                                                v258[3] = v271;
                                                v272 = Long.valueOf();
                                                v258[4] = v272;
                                                v276 = InternalUtil.invokeSpread();
                                                v769 = 0;
                                                v770.m256i_i32[0] = 1116602368;
                                                v770.m256i_i32[2] = 1132396544;
                                                v770.m256i_i64[2] = 0x3C8312B75F549959;
                                                v770.m256i_i64[3] = v789;
                                                if (((int)(NativeSupport.raw(70730, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v278 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v280 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v280[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v280[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v280[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v287 = MethodType.methodType();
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
                                                    v778 = v278.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v292 = new Class[5];
                                                    if (Float.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Float.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v292[0] = Float.TYPE;
                                                    v292[1] = Float.TYPE;
                                                    v292[2] = Float.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v292[3] = Long.TYPE;
                                                    v292[4] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v308 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v310 = new Object[3];
                                                    v310[0] = v278;
                                                    v310[1] = "q";
                                                    v310[2] = v308;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v314 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70730, v314);
                                                }
                                                v316 = new Object[5];
                                                v321 = Float.valueOf();
                                                v316[0] = v321;
                                                v323 = Float.valueOf();
                                                v316[1] = v323;
                                                v324 = Float.valueOf();
                                                v316[2] = v324;
                                                v329 = Long.valueOf();
                                                v316[3] = v329;
                                                v330 = Long.valueOf();
                                                v316[4] = v330;
                                                v334 = InternalUtil.invokeSpread();
                                                v770.m256i_i32[0] = 0;
                                                v770.m256i_i32[2] = 1132396544;
                                                v770.m256i_i32[4] = 1116602368;
                                                v770.m256i_i64[3] = 0x3C8312B75F549959;
                                                if (((int)(NativeSupport.raw(70731, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v336 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v338 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v338[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v338[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v338[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v345 = MethodType.methodType();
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
                                                    v778 = v336.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v350 = new Class[5];
                                                    if (Float.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Float.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v350[0] = Float.TYPE;
                                                    v350[1] = Float.TYPE;
                                                    v350[2] = Float.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v350[3] = Long.TYPE;
                                                    v350[4] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v366 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v368 = new Object[3];
                                                    v368[0] = v336;
                                                    v368[1] = "q";
                                                    v368[2] = v366;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v372 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70731, v372);
                                                }
                                                v374 = new Object[5];
                                                v379 = Float.valueOf();
                                                v374[0] = v379;
                                                v381 = Float.valueOf();
                                                v374[1] = v381;
                                                v382 = Float.valueOf();
                                                v374[2] = v382;
                                                v387 = Long.valueOf();
                                                v374[3] = v387;
                                                v388 = Long.valueOf();
                                                v374[4] = v388;
                                                v392 = InternalUtil.invokeSpread();
                                                v770.m256i_i64[0] = v392;
                                                v770.m256i_i32[2] = 1132396544;
                                                v770.m256i_i32[4] = 1132396544;
                                                v770.m256i_i32[6] = 0;
                                                if (((int)(NativeSupport.raw(70732, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v394 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v396 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v396[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v396[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v396[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v403 = MethodType.methodType();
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
                                                    v778 = v394.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v408 = new Class[5];
                                                    if (Float.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Float.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v408[0] = Float.TYPE;
                                                    v408[1] = Float.TYPE;
                                                    v408[2] = Float.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v408[3] = Long.TYPE;
                                                    v408[4] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v424 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v426 = new Object[3];
                                                    v426[0] = v394;
                                                    v426[1] = "q";
                                                    v426[2] = v424;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v430 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70732, v430);
                                                }
                                                v432 = new Object[5];
                                                v437 = Float.valueOf();
                                                v432[0] = v437;
                                                v439 = Float.valueOf();
                                                v432[1] = v439;
                                                v440 = Float.valueOf();
                                                v432[2] = v440;
                                                v445 = Long.valueOf();
                                                v432[3] = v445;
                                                v446 = Long.valueOf();
                                                v432[4] = v446;
                                                v450 = InternalUtil.invokeSpread();
                                                v770.m256i_i64[1] = v450;
                                                v770.m256i_i32[4] = 1132396544;
                                                v770.m256i_i32[6] = 0;
                                                v771 = 0;
                                                if (((int)(NativeSupport.raw(70734, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v452 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v454 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v454[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v454[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v454[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v461 = MethodType.methodType();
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
                                                    v778 = v452.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v466 = new Class[5];
                                                    if (Float.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Float.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v466[0] = Float.TYPE;
                                                    v466[1] = Float.TYPE;
                                                    v466[2] = Float.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v466[3] = Long.TYPE;
                                                    v466[4] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v482 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v484 = new Object[3];
                                                    v484[0] = v452;
                                                    v484[1] = "q";
                                                    v484[2] = v482;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v488 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70734, v488);
                                                }
                                                v490 = new Object[5];
                                                v495 = Float.valueOf();
                                                v490[0] = v495;
                                                v497 = Float.valueOf();
                                                v490[1] = v497;
                                                v498 = Float.valueOf();
                                                v490[2] = v498;
                                                v503 = Long.valueOf();
                                                v490[3] = v503;
                                                v504 = Long.valueOf();
                                                v490[4] = v504;
                                                v508 = InternalUtil.invokeSpread();
                                                v770.m256i_i64[2] = v508;
                                                v770.m256i_i32[6] = 1124073472;
                                                v771 = 1129119744;
                                                v772 = 1132396544;
                                                if (((int)(NativeSupport.raw(70735, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v510 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v512 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v512[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v512[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v512[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v519 = MethodType.methodType();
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
                                                    v778 = v510.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v524 = new Class[5];
                                                    if (Float.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Float.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v524[0] = Float.TYPE;
                                                    v524[1] = Float.TYPE;
                                                    v524[2] = Float.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v524[3] = Long.TYPE;
                                                    v524[4] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v540 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v542 = new Object[3];
                                                    v542[0] = v510;
                                                    v542[1] = "q";
                                                    v542[2] = v540;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v546 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70735, v546);
                                                }
                                                v548 = new Object[5];
                                                v553 = Float.valueOf();
                                                v548[0] = v553;
                                                v555 = Float.valueOf();
                                                v548[1] = v555;
                                                v556 = Float.valueOf();
                                                v548[2] = v556;
                                                v561 = Long.valueOf();
                                                v548[3] = v561;
                                                v562 = Long.valueOf();
                                                v548[4] = v562;
                                                v566 = InternalUtil.invokeSpread();
                                                v770.m256i_i64[3] = v566;
                                                v771 = 1125580800;
                                                v772 = 1116602368;
                                                v773 = 1132396544;
                                                if (((int)(NativeSupport.raw(70737, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v568 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v570 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v570[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v570[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v570[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v577 = MethodType.methodType();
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
                                                    v778 = v568.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v582 = new Class[5];
                                                    if (Float.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Float.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v582[0] = Float.TYPE;
                                                    v582[1] = Float.TYPE;
                                                    v582[2] = Float.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v582[3] = Long.TYPE;
                                                    v582[4] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v598 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v600 = new Object[3];
                                                    v600[0] = v568;
                                                    v600[1] = "q";
                                                    v600[2] = v598;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v604 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70737, v604);
                                                }
                                                v606 = new Object[5];
                                                v611 = Float.valueOf();
                                                v606[0] = v611;
                                                v613 = Float.valueOf();
                                                v606[1] = v613;
                                                v614 = Float.valueOf();
                                                v606[2] = v614;
                                                v619 = Long.valueOf();
                                                v606[3] = v619;
                                                v620 = Long.valueOf();
                                                v606[4] = v620;
                                                v624 = InternalUtil.invokeSpread();
                                                v772 = 1118830592;
                                                v773 = 1118568448;
                                                v774 = 1129709568;
                                                if (((int)(NativeSupport.raw(70739, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v626 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v628 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v628[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v628[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v628[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v635 = MethodType.methodType();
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
                                                    v778 = v626.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v640 = new Class[5];
                                                    if (Float.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Float.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v640[0] = Float.TYPE;
                                                    v640[1] = Float.TYPE;
                                                    v640[2] = Float.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v640[3] = Long.TYPE;
                                                    v640[4] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v656 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v658 = new Object[3];
                                                    v658[0] = v626;
                                                    v658[1] = "q";
                                                    v658[2] = v656;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v662 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70739, v662);
                                                }
                                                v664 = new Object[5];
                                                v669 = Float.valueOf();
                                                v664[0] = v669;
                                                v671 = Float.valueOf();
                                                v664[1] = v671;
                                                v672 = Float.valueOf();
                                                v664[2] = v672;
                                                v677 = Long.valueOf();
                                                v664[3] = v677;
                                                v678 = Long.valueOf();
                                                v664[4] = v678;
                                                v682 = InternalUtil.invokeSpread();
                                                v773 = 1132396544;
                                                v774 = 1110704128;
                                                v775 = 1118437376;
                                                if (((int)(NativeSupport.raw(70741, v767))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v684 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v686 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v686[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v686[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v686[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v693 = MethodType.methodType();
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
                                                    v789 = v684.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v698 = new Class[5];
                                                    if (Float.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Float.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v698[0] = Float.TYPE;
                                                    v698[1] = Float.TYPE;
                                                    v698[2] = Float.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v698[3] = Long.TYPE;
                                                    v698[4] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v714 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v716 = new Object[3];
                                                    v716[0] = v684;
                                                    v716[1] = "q";
                                                    v716[2] = v714;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v767 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v720 = NewGlobalRef(v767);
                                                    v767 = sub_46EF4360ED20(env, 70741, v720);
                                                }
                                                v722 = new Object[5];
                                                v727 = Float.valueOf();
                                                v722[0] = v727;
                                                v729 = Float.valueOf();
                                                v722[1] = v729;
                                                v730 = Float.valueOf();
                                                v722[2] = v730;
                                                v735 = Long.valueOf();
                                                v722[3] = v735;
                                                v736 = Long.valueOf();
                                                v722[4] = v736;
                                                v740 = InternalUtil.invokeSpread();
                                                v768 = List.of(v276);
                                                Oz.J = v768;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v149 = 0 + 1;
                                        }
                                        v769 = 8;
                                        v150 = 8 + 8;
                                        v770.m256i_i32[0] = 8 + 8;
                                        v75 = 0 + 1;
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
            // label LABEL_623:
            // label LABEL_624:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
