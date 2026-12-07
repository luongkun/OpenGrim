package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/TU
public class TU {

    private float f; // F
    private float m; // F
    private static String[] G; // [Ljava/lang/String;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public TU(float arg0, float arg1) {
        // non-native constructor; body in original jar
    }

    public static TU L(float arg0, float arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static TU p(eX arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static TU V(mz arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static TU S(mz arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static TU S(SI arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static TU p(TU arg0, TU arg1, float arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef40a0ebb0  (()La/TU;)
    // lift confidence: low
    public static TU x() {
        // assembly fallback; JNI calls observed: ExceptionCheck x178, ExceptionClear x16, ExceptionOccurred x32, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x9, NewGlobalRef x17, NewObjectArray x68, NewStringUTF x34, SetObjectArrayElement x204, Throw x3, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    public float b() {
        // non-native method; body present in original jar bytecode
        return 0.0f;
    }

    public float i() {
        // non-native method; body present in original jar bytecode
        return 0.0f;
    }

    // native EA: 0x46ef40a188c0  ((La/TU;)La/TU;)
    // lift confidence: low
    public TU n(TU arg0) {
            long v7;
            long v30;

        v7 = new TU();
        if (v7 != 0) {
            self = self.f + arg0.f;
            v30 = (int)arg0.m;
            self = self.m + arg0.m;
            super.<init>(self);
        }
            return self = self.m + arg0.m;
    }

    // native EA: 0x46ef40a18c80  ((La/TU;)La/TU;)
    // lift confidence: low
    public TU e(TU arg0) {
            long v7;
            long v30;

        v7 = new TU();
        if (v7 != 0) {
            self = self.f - arg0.f;
            v30 = (int)arg0.m;
            self = self.m - arg0.m;
            super.<init>(self);
        }
            return self = self.m - arg0.m;
    }

    public float Y(TU arg0) {
        // non-native method; body present in original jar bytecode
        return 0.0f;
    }

    // native EA: 0x46ef40a19040  ((La/SI;)V)
    // lift confidence: medium
    public void O(SI arg0) {
            long v11;
            long v15;
            long v20;
            long v21;
            long v27;
            long v32;
            long v37;
            long v38;
            long v44;
            long v46;
            long v52;
            long v60;
            long v71;
            long v74;
            long v76;
            long v82;
            long v85;
            long v87;
            long v94;
            long v102;
            long v113;
            long v116;
            long v118;
            long v124;
            long v129;

        if (((int)(NativeSupport.raw(62890, v129))) == 0) {
            v44 = Object.lookup();
            return;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v52 = MethodType.methodType();
            return;
            v44.findStatic();
            v60 = new Class[4];
            v60[0] = Object.class;
            v60[1] = Float.TYPE;
            v71 = GetStaticObjectField(Long.class);
            v60[2] = v71;
            v60[3] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v44;
            v76[1] = "\u00da";
            v76[2] = v74;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 62890, v82);
        }
        v11 = new Object[4];
        v11[0] = arg0;
        v15 = Float.valueOf();
        v11[1] = v15;
        v20 = Long.valueOf();
        v11[2] = v20;
        v21 = Long.valueOf();
        v11[3] = v21;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(62891, v129))) == 0) {
            v85 = Object.lookup();
            return;
            v87 = new Class[3];
            v87[0] = MethodHandles.Lookup.class;
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v94 = MethodType.methodType();
            return;
            v85.findStatic();
            v102 = new Class[4];
            v102[0] = Object.class;
            v102[1] = Float.TYPE;
            v113 = GetStaticObjectField(Long.class);
            v102[2] = v113;
            v102[3] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v85;
            v118[1] = "\u00da";
            v118[2] = v116;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 62891, v124);
        }
        v27 = new Object[4];
        v27[0] = arg0;
        v32 = Float.valueOf();
        v27[1] = v32;
        v37 = Long.valueOf();
        v27[2] = v37;
        v38 = Long.valueOf();
        v27[3] = v38;
        InternalUtil.invokeSpread();
    }

    public mz s() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef40a1a640  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v25;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            long v42;
            long v45;
            long v53;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v82;
            long v84;
            long v86;
            long v93;
            long v95;
            long v100;
            long v101;
            long v106;
            long v108;
            long v111;
            long v112;
            long v121;
            long v123;
            long v125;
            long v127;
            long v129;
            long v134;
            long v135;
            long v139;
            long v141;
            long v143;
            long v150;
            long v155;
            long v164;
            long v166;
            long v172;
            long v173;
            long v178;
            long v181;
            long v186;
            long v187;
            long v191;
            long v195;
            long v197;
            long v204;
            long v209;
            long v218;
            long v220;
            long v226;
            long v230;
            long v231;
            long v235;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v250;
            long v253;
            long v256;
            long v260;
            long v262;
            long v267;
            long v268;
            long v273;
            long v275;
            long v278;
            long v279;
            long v282;
            long v284;
            long v291;
            long v296;
            long v305;
            long v307;
            long v313;
            long v316;
            long v318;
            long v324;
            long v328;
            long v334;
            long v338;
            long v342;
            long v346;
            long v347;
            long v348;
            long v351;

        v9 = TU.a ^ 0x3A5A78FB554F;
        if (((int)(NativeSupport.raw(62892, v346))) == 0) {
            v42 = Object.lookup();
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v351 = v42.findStatic();
            return false;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v42;
            v69[1] = "X";
            v69[2] = v67;
            v346 = InternalUtil.invokeMethodHandle();
            v346 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v346);
            v346 = sub_46EF4360ED20(a1, 62892, v75);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // goto LABEL_64;
        }
        v347 = sub_46EF4360F4C0(a1, self);
        if ((NativeSupport.hasException()) || (, v348 = sub_46EF4360F4C0(a1, arg0), NativeSupport.hasException())) {
            v25 = env;
            if ((NativeSupport.raw(a1, v23, Pl.class)) == 0) {
                if ((v23 instanceof Pl) != 0) {
                    // label LABEL_169:
                    // label LABEL_170:
                    if (((int)(NativeSupport.raw(62897, v346))) != 0) {
                        // label LABEL_171:
                        v181 = new Object[3];
                        v181[0] = v23;
                        v186 = Long.valueOf();
                        v181[1] = v186;
                        v187 = Long.valueOf();
                        v181[2] = v187;
                        v191 = InternalUtil.invokeSpread();
                        if (v191 == 0) {
                            // label LABEL_303:
                            return false;
                        }
                        // label LABEL_301:
                        v313 = env;
                        // goto LABEL_299;
                    }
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
                    v209[0] = Object.class;
                    v209[1] = Long.TYPE;
                    v209[2] = Long.TYPE;
                    v218 = MethodType.methodType();
                    v220 = new Object[3];
                    v220[0] = v195;
                    v220[1] = "X";
                    v220[2] = v218;
                    v346 = InternalUtil.invokeMethodHandle();
                    v346 = InternalUtil.spreadOf();
                    v226 = NewGlobalRef(v346);
                    // label LABEL_211:
                    v346 = sub_46EF4360ED20(a1, 62897, v226);
                    // goto LABEL_171;
                }
                // label LABEL_298:
                v313 = env;
                // label LABEL_299:
                NativeSupport.raw(a1, v23);
                return false;
            }
            if (((int)(NativeSupport.raw(62896, v346))) != 0) {
                // label LABEL_23:
                v28 = env;
                v29 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                v29[0] = v23;
                if (Long.class == 0) {
                    // goto LABEL_166;
                }
                if (Long.class == 0) {
                    // goto LABEL_166;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_166;
                }
                v35 = Long.valueOf();
                v29[1] = v35;
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                v36 = Long.valueOf();
                v29[2] = v36;
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_166;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_166;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_166;
                }
                v40 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (v40 != 0) {
                    Throw();
                    // label LABEL_166:
                    v173 = NativeSupport.exceptionOccurred();
                    // goto LABEL_167;
                }
                // goto LABEL_164;
                // label LABEL_160:
                v173 = NativeSupport.raw(a1);
                // goto LABEL_167;
            }
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            if (lookup == 0) {
                // goto LABEL_166;
            }
            v84 = Object.lookup();
            // goto LABEL_166;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_160;
            }
            v86 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_160;
            }
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_160;
            }
            NativeSupport.raw(a1, v86, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_160;
            }
            NativeSupport.raw(a1, v86, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_166;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            // goto LABEL_166;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            v95 = env;
            if (self.findStatic == 0) {
                v173 = NativeSupport.raw(a1);
                // goto LABEL_167;
            }
            v338 = NativeSupport.raw(a1, "a");
            v84.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            v100 = env;
            v101 = NativeSupport.raw(a1, 3, Class.class, 0, v338, v93, MethodHandles.Lookup.class, v346);
            v100 = env;
            NativeSupport.raw(a1, v101, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_97:
                v112 = NativeSupport.exceptionOccurred();
                // goto LABEL_320;
            }
            v106 = env;
            if (Long.TYPE == 0) {
                v112 = NativeSupport.raw(a1);
                // goto LABEL_320;
            }
            v108 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v101[1] = v108;
            v101[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_97;
            }
            v111 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v100 = env;
            v318 = NativeSupport.raw(a1, 3, Object.class, 0, v101);
            v318[0] = v84;
            v318[1] = "X";
            v318[2] = v111;
            v346 = InternalUtil.invokeMethodHandle();
            v346 = InternalUtil.spreadOf();
            v324 = NewGlobalRef(v346);
            v346 = sub_46EF4360ED20(a1, 62896, v324);
            // goto LABEL_23;
            // goto LABEL_97;
            v112 = NativeSupport.raw(a1);
            // label LABEL_320:
            if ((v112 instanceof Pl) != 0) {
                // goto LABEL_170;
            }
            // label LABEL_334:
            v313 = env;
            // goto LABEL_299;
            // goto LABEL_307;
            // label LABEL_231:
            NativeSupport.raw(a1);
            // label LABEL_232:
            // goto LABEL_298;
        }
        if (v112 != 0x31CE963A82498B1E) {
            return false;
        }
        if (TU.class == 0) {
            // goto LABEL_166;
        }
        if ((arg0 instanceof TU) == 0) {
            // label LABEL_164:
            v178 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_166;
            v173 = NativeSupport.raw(a1);
            // label LABEL_167:
            v127 = env;
            if ((NativeSupport.raw(a1, v173, Pl.class)) != 0) {
                // goto LABEL_169;
            }
            // goto LABEL_298;
            // label LABEL_297:
            NativeSupport.raw(a1);
            // goto LABEL_298;
        }
        if (arg0 == 0) {
            v230 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
        }
        if (TU.class == 0) {
            // goto LABEL_214;
        }
        if (self.f == 0) {
            // goto LABEL_214;
        }
        v347 = arg0.f;
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        // label LABEL_106:
        v348 = self.f;
        v121 = env;
        v347 = NativeSupport.raw(a1, Float.class, Float.compare, v347);
        if (((int)v347) != 0) {
            return false;
        }
        if (arg0 == 0) {
            v123 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
        }
        // label LABEL_64:
        if (TU.class == 0) {
            // goto LABEL_118;
        }
        if (self.m == 0) {
            // goto LABEL_118;
        }
        v347 = arg0.m;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        // label LABEL_68:
        v348 = self.m;
        v82 = env;
        v347 = NativeSupport.raw(a1, Float.class, Float.compare, v347);
        return false;
        // goto LABEL_118;
        v125 = NativeSupport.raw(a1);
        // label LABEL_119:
        v127 = env;
        if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(62900, v346))) == 0) {
                v141 = Object.lookup();
                return false;
                v143 = new Class[3];
                v143[0] = MethodHandles.Lookup.class;
                v143[1] = String.class;
                v143[2] = MethodType.class;
                v150 = MethodType.methodType();
                return false;
                v141.findStatic();
                return false;
                v155 = new Class[3];
                v155[0] = Object.class;
                v155[1] = Long.TYPE;
                v155[2] = Long.TYPE;
                v164 = MethodType.methodType();
                v166 = new Object[3];
                v166[0] = v141;
                v166[1] = "X";
                v166[2] = v164;
                v346 = InternalUtil.invokeMethodHandle();
                v346 = InternalUtil.spreadOf();
                v172 = NewGlobalRef(v346);
                v346 = sub_46EF4360ED20(a1, 62900, v172);
            }
            v129 = new Object[3];
            v129[0] = v125;
            v134 = Long.valueOf();
            v129[1] = v134;
            v135 = Long.valueOf();
            v129[2] = v135;
            v139 = InternalUtil.invokeSpread();
            if (v139 == 0) {
                // goto LABEL_303;
            }
            // goto LABEL_301;
        }
        // goto LABEL_298;
        // goto LABEL_297;
        // label LABEL_118:
        v125 = NativeSupport.exceptionOccurred();
        // goto LABEL_119;
        v123 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        // goto LABEL_68;
        // label LABEL_161:
        v125 = NativeSupport.raw(a1);
        // goto LABEL_119;
        // goto LABEL_214;
        v231 = NativeSupport.raw(a1);
        // label LABEL_215:
        v25 = env;
        if (Pl.class == 0) {
            // goto LABEL_231;
        }
        if ((NativeSupport.raw(a1, v231, Pl.class)) == 0) {
            if ((v231 instanceof Pl) == 0) {
                // goto LABEL_298;
            }
            // label LABEL_267:
            // goto LABEL_268;
        }
        if (((int)(NativeSupport.raw(62898, v346))) != 0) {
            // label LABEL_218:
            v235 = env;
            v236 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
            v236[0] = v231;
            v242 = Long.valueOf();
            v236[1] = v242;
            v243 = Long.valueOf();
            v236[2] = v243;
            v247 = InternalUtil.invokeSpread();
            if (v247 != 0) {
                Throw();
            } else {
                v316 = env;
                if (NullPointerException.class == 0) {
                    v250 = NativeSupport.raw(a1);
                    // goto LABEL_265;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_240;
            // goto LABEL_264;
        }
        // label LABEL_240:
        v250 = NativeSupport.exceptionOccurred();
        // label LABEL_265:
        v127 = env;
        if (Pl.class == 0) {
            // goto LABEL_297;
        }
        if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
            // goto LABEL_298;
        }
        // goto LABEL_267;
        v235 = env;
        if (Class.class == 0) {
            // goto LABEL_264;
        }
        v253 = NativeSupport.raw(a1, 3, Class.class, 0);
        v235 = env;
        // label LABEL_264:
        v250 = NativeSupport.raw(a1);
        // goto LABEL_265;
        NativeSupport.raw(a1, v253, 2, v256);
        if (methodType == 0) {
            // goto LABEL_240;
        }
        v260 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        // goto LABEL_240;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_240;
        }
        v262 = env;
        if (self.findStatic == 0) {
            v250 = NativeSupport.raw(a1);
            // goto LABEL_265;
        }
        v342 = NativeSupport.raw(a1, "a");
        v249.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (Pl.class == 0) {
            // label LABEL_307:
            v23 = NativeSupport.exceptionOccurred();
            // goto LABEL_232;
        }
        v267 = env;
        v268 = NativeSupport.raw(a1, 3, Class.class, 0, v342, v260, MethodHandles.Lookup.class, v346);
        v267 = env;
        NativeSupport.raw(a1, v268, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_263;
        }
        v273 = env;
        if (Long.TYPE == 0) {
            v279 = NativeSupport.raw(a1);
            // goto LABEL_332;
        }
        v275 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v268[1] = v275;
        v268[2] = Long.TYPE;
        // label LABEL_263:
        // label LABEL_332:
        if ((v279 instanceof Pl) == 0) {
            // goto LABEL_334;
        }
        // label LABEL_268:
        if (((int)(NativeSupport.raw(62899, v346))) != 0) {
            // goto LABEL_171;
        }
        v282 = Object.lookup();
        v284 = new Class[3];
        v284[0] = MethodHandles.Lookup.class;
        v284[1] = String.class;
        v284[2] = MethodType.class;
        v291 = MethodType.methodType();
        v282.findStatic();
        v296 = new Class[3];
        v296[0] = Object.class;
        v296[1] = Long.TYPE;
        v296[2] = Long.TYPE;
        v305 = MethodType.methodType();
        v307 = new Object[3];
        v307[0] = v282;
        v307[1] = "X";
        v307[2] = v305;
        v346 = InternalUtil.invokeMethodHandle();
        v346 = InternalUtil.spreadOf();
        v226 = NewGlobalRef(v346);
        // goto LABEL_211;
        v267 = env;
        v328 = NativeSupport.raw(a1, 3, Object.class, 0, v268);
        v328[0] = v249;
        v328[1] = "X";
        v328[2] = v278;
        v346 = InternalUtil.invokeMethodHandle();
        v346 = InternalUtil.spreadOf();
        v334 = NewGlobalRef(v346);
        v346 = sub_46EF4360ED20(a1, 62898, v334);
        // goto LABEL_218;
        // goto LABEL_263;
        v279 = NativeSupport.raw(a1);
        // goto LABEL_332;
        // label LABEL_214:
        v231 = NativeSupport.exceptionOccurred();
        // goto LABEL_215;
        v230 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        // goto LABEL_106;
        // label LABEL_244:
        v231 = NativeSupport.raw(a1);
        // goto LABEL_215;
    }

    public static void K(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] E() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40a1e250  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40a1e260  ((JJ)I)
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
        if (TU.class == 0) {
            // goto LABEL_138;
        }
        if (TU.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (TU.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= TU.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (TU.c[0] != 0) {
            // goto LABEL_7;
        }
        if (TU.class == 0) {
            // goto LABEL_138;
        }
        if (TU.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (TU.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= TU.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((TU.b[0] != 0) && ((TU.b[0] instanceof String) != 0)) {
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
                    v62 = ((-13) + ((v5 >> 35) & 0x7F)) + ((((-13) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = TU.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (TU.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = TU.b[0].toCharArray();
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
                        if (TU.class == 0) {
                            break;
                        }
                        if (TU.c == 0) {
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
                        if (TU.c == 0) {
                            // goto LABEL_135;
                        }
                        TU.c[(int)v6] = v50;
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

    // native EA: 0x46ef40a1f280  (()V)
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
            long v84;
            long v86;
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
            Object[] v368 = new Object[3];
            Object[] v371 = new Object[4];
            Object[] v374 = new Object[4];
            Object[] v377 = new Object[3];
            Object[] v379 = new Object[4];
            Object[] v381 = new Object[5];
            Object[] v384 = new Object[5];
            Object[] v387 = new Object[5];
            Object[] v390 = new Object[5];
            Object[] v393 = new Object[5];
            Object[] v396 = new Object[5];
            Object[] v399 = new Object[5];
            Object[] v402 = new Object[5];
            Object[] v405 = new Object[5];
            Object[] v407 = new Object[5];
            Object[] v419 = new Object[8];
            Object[] v422 = new Object[8];
            Object[] v425 = new Object[8];
            Object[] v438 = new Object[4];
            Object[] v439 = new Object[4];
            Object[] v440 = new Object[8];
            Object[] v442 = new Object[8];
            Object[] v444 = new Object[8];
            Object[] v446 = new Object[8];
            Object[] v448 = new Object[8];
            Object[] v450 = new Object[8];
            Object[] v452 = new Object[8];
            Object[] v454 = new Object[8];
            Object[] v456 = new Object[6];
            Object[] v457 = new Object[6];
            Object[] v458 = new Object[6];
            Object[] v459 = new Object[6];
            Object[] v460 = new Object[6];
            Object[] v461 = new Object[6];
            Object[] v462 = new Object[6];
            Object[] v463 = new Object[13];
            Object[] v465 = new Object[13];
            Object[] v467 = new Object[15];

        if (((int)(NativeSupport.raw(62901, v299))) != 0) {
            if (TU.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x4C005D0043002D);
            v299 = v38.intern();
            v40 = NewGlobalRef(v299);
            v299 = sub_46EF4360ED20(env, 62901, v40);
            if (TU.b != 0) {
                // label LABEL_7:
                TU.b[0] = v299;
                TU.b[1] = Float.TYPE;
                if (((int)(NativeSupport.raw(62903, v298))) != 0) {
                    if (TU.c != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v298 = v42.intern();
                    v44 = NewGlobalRef(v298);
                    v298 = sub_46EF4360ED20(env, 62903, v44);
                    if (TU.c != 0) {
                        // label LABEL_17:
                        TU.c[1] = v298;
                        if (((int)(NativeSupport.raw(62905, v297))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x49002C0034003A);
                            v297 = v45.intern();
                            v47 = NewGlobalRef(v297);
                            v297 = sub_46EF4360ED20(env, 62905, v47);
                        }
                        TU.b[2] = v297;
                        if (((int)(NativeSupport.raw(62906, v296))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x7C00630060007F);
                            v296 = v48.intern();
                            v50 = NewGlobalRef(v296);
                            v296 = sub_46EF4360ED20(env, 62906, v50);
                        }
                        TU.b[3] = v296;
                        if (((int)(NativeSupport.raw(62907, v295))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x7E003500170079);
                            v295 = v51.intern();
                            v53 = NewGlobalRef(v295);
                            v295 = sub_46EF4360ED20(env, 62907, v53);
                        }
                        TU.b[4] = v295;
                        TU.b[5] = Void.TYPE;
                        if (((int)(NativeSupport.raw(62908, v294))) != 0) {
                            if (TU.c != 0) {
                                // goto LABEL_36;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v294 = v54.intern();
                            v56 = NewGlobalRef(v294);
                            v294 = sub_46EF4360ED20(env, 62908, v56);
                            if (TU.c != 0) {
                                // label LABEL_36:
                                TU.c[5] = v294;
                                if (((int)(NativeSupport.raw(62909, v293))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x56006A0059000D);
                                    v293 = v57.intern();
                                    v59 = NewGlobalRef(v293);
                                    v293 = sub_46EF4360ED20(env, 62909, v59);
                                }
                                TU.b[6] = v293;
                                TU.b[7] = Double.TYPE;
                                if (((int)(NativeSupport.raw(62910, v292))) != 0) {
                                    if (TU.c != 0) {
                                        // label LABEL_49:
                                        TU.c[7] = v292;
                                        if (((int)(NativeSupport.raw(62911, v291))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v63 = NativeSupport.newString(&0x20020007D0049);
                                            v291 = v63.intern();
                                            v65 = NewGlobalRef(v291);
                                            v291 = sub_46EF4360ED20(env, 62911, v65);
                                        }
                                        TU.b[8] = v291;
                                        if (((int)(NativeSupport.raw(62912, v290))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x52003000250078);
                                            v290 = v66.intern();
                                            v68 = NewGlobalRef(v290);
                                            v290 = sub_46EF4360ED20(env, 62912, v68);
                                        }
                                        TU.b[9] = v290;
                                        if (((int)(NativeSupport.raw(62913, v289))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x7F0007006C0056);
                                            v289 = v69.intern();
                                            v71 = NewGlobalRef(v289);
                                            v289 = sub_46EF4360ED20(env, 62913, v71);
                                        }
                                        TU.b[10] = v289;
                                        if (((int)(NativeSupport.raw(62914, v288))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x5600260023000D);
                                            v288 = v72.intern();
                                            v74 = NewGlobalRef(v288);
                                            v288 = sub_46EF4360ED20(env, 62914, v74);
                                        }
                                        TU.b[11] = v288;
                                        if (((int)(NativeSupport.raw(62915, v287))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x29007900680044);
                                            v287 = v76.intern();
                                            v78 = NewGlobalRef(v287);
                                            v287 = sub_46EF4360ED20(env, 62915, v78);
                                        }
                                        TU.b[12] = v287;
                                        if (((int)(NativeSupport.raw(62916, v286))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0xB002D0012006B);
                                            v286 = v80.intern();
                                            v82 = NewGlobalRef(v286);
                                            v286 = sub_46EF4360ED20(env, 62916, v82);
                                        }
                                        TU.b[13] = v286;
                                        if (((int)(NativeSupport.raw(62917, v285))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x3E00210020001C);
                                            v285 = v84.intern();
                                            v86 = NewGlobalRef(v285);
                                            v285 = sub_46EF4360ED20(env, 62917, v86);
                                        }
                                        TU.b[14] = v285;
                                        TU.b[15] = Boolean.TYPE;
                                        if (((int)(NativeSupport.raw(62918, v284))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v95 = NativeSupport.newString(stack);
                                            v284 = v95.intern();
                                            v97 = NewGlobalRef(v284);
                                            v284 = sub_46EF4360ED20(env, 62918, v97);
                                        }
                                        if (TU.c != 0) {
                                            TU.c[15] = v284;
                                            if (((int)(NativeSupport.raw(62920, v283))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x21002A00410068);
                                                v283 = v99.intern();
                                                v101 = NewGlobalRef(v283);
                                                v283 = sub_46EF4360ED20(env, 62920, v101);
                                            }
                                            TU.b[16] = v283;
                                            if (((int)(NativeSupport.raw(62921, v282))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v282 = v103.intern();
                                                v105 = NewGlobalRef(v282);
                                                v282 = sub_46EF4360ED20(env, 62921, v105);
                                            }
                                            TU.b[17] = v282;
                                            if (((int)(NativeSupport.raw(62922, v281))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v281 = v107.intern();
                                                v109 = NewGlobalRef(v281);
                                                v281 = sub_46EF4360ED20(env, 62922, v109);
                                            }
                                            TU.b[18] = v281;
                                            if (((int)(NativeSupport.raw(62924, v280))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v280 = v111.intern();
                                                v113 = NewGlobalRef(v280);
                                                v280 = sub_46EF4360ED20(env, 62924, v113);
                                            }
                                            TU.b[19] = v280;
                                            if (((int)(NativeSupport.raw(62925, v279))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v279 = v115.intern();
                                                v117 = NewGlobalRef(v279);
                                                v279 = sub_46EF4360ED20(env, 62925, v117);
                                            }
                                            TU.b[20] = v279;
                                            if (((int)(NativeSupport.raw(62927, v278))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v278 = v119.intern();
                                                v121 = NewGlobalRef(v278);
                                                v278 = sub_46EF4360ED20(env, 62927, v121);
                                            }
                                            TU.b[21] = v278;
                                            if (((int)(NativeSupport.raw(62929, v277))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v277 = v123.intern();
                                                v125 = NewGlobalRef(v277);
                                                v277 = sub_46EF4360ED20(env, 62929, v125);
                                            }
                                            TU.b[22] = v277;
                                            if (((int)(NativeSupport.raw(62930, v276))) != 0) {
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
                                                v127 = NativeSupport.newString(stack);
                                                v276 = v127.intern();
                                                v129 = NewGlobalRef(v276);
                                                v276 = sub_46EF4360ED20(env, 62930, v129);
                                            }
                                            TU.b[23] = v276;
                                            if (((int)(NativeSupport.raw(62931, v275))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v275 = v131.intern();
                                                v133 = NewGlobalRef(v275);
                                                v275 = sub_46EF4360ED20(env, 62931, v133);
                                            }
                                            TU.b[24] = v275;
                                            if (((int)(NativeSupport.raw(62932, v274))) != 0) {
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
                                                v135 = NativeSupport.newString(&0x4B006E007A004E);
                                                v274 = v135.intern();
                                                v137 = NewGlobalRef(v274);
                                                v274 = sub_46EF4360ED20(env, 62932, v137);
                                            }
                                            TU.b[25] = v274;
                                            if (((int)(NativeSupport.raw(62933, v273))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v273 = v139.intern();
                                                v141 = NewGlobalRef(v273);
                                                v273 = sub_46EF4360ED20(env, 62933, v141);
                                            }
                                            TU.b[26] = v273;
                                            if (((int)(NativeSupport.raw(62935, v272))) != 0) {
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
                                                v143 = NativeSupport.newString(stack);
                                                v272 = v143.intern();
                                                v145 = NewGlobalRef(v272);
                                                v272 = sub_46EF4360ED20(env, 62935, v145);
                                            }
                                            TU.b[27] = v272;
                                            if (((int)(NativeSupport.raw(62938, v271))) != 0) {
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
                                                v147 = NativeSupport.newString(stack);
                                                v271 = v147.intern();
                                                v149 = NewGlobalRef(v271);
                                                v271 = sub_46EF4360ED20(env, 62938, v149);
                                            }
                                            TU.b[28] = v271;
                                            if (((int)(NativeSupport.raw(62940, v270))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v270 = v151.intern();
                                                v153 = NewGlobalRef(v270);
                                                v270 = sub_46EF4360ED20(env, 62940, v153);
                                            }
                                            TU.b[29] = v270;
                                            if (((int)(NativeSupport.raw(62942, v269))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v269 = v155.intern();
                                                v157 = NewGlobalRef(v269);
                                                v269 = sub_46EF4360ED20(env, 62942, v157);
                                            }
                                            TU.b[30] = v269;
                                            if (((int)(NativeSupport.raw(62943, v268))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v268 = v159.intern();
                                                v161 = NewGlobalRef(v268);
                                                v268 = sub_46EF4360ED20(env, 62943, v161);
                                            }
                                            TU.b[31] = v268;
                                            if (((int)(NativeSupport.raw(62944, v267))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v267 = v163.intern();
                                                v165 = NewGlobalRef(v267);
                                                v267 = sub_46EF4360ED20(env, 62944, v165);
                                            }
                                            TU.b[32] = v267;
                                            if (((int)(NativeSupport.raw(62946, v266))) != 0) {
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
                                                v266 = v167.intern();
                                                v169 = NewGlobalRef(v266);
                                                v266 = sub_46EF4360ED20(env, 62946, v169);
                                            }
                                            TU.b[33] = v266;
                                            if (((int)(NativeSupport.raw(62949, v265))) != 0) {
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
                                                v171 = NativeSupport.newString(stack);
                                                v265 = v171.intern();
                                                v173 = NewGlobalRef(v265);
                                                v265 = sub_46EF4360ED20(env, 62949, v173);
                                            }
                                            TU.b[34] = v265;
                                            if (((int)(NativeSupport.raw(62950, v264))) != 0) {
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
                                                v175 = NativeSupport.newString(stack);
                                                v264 = v175.intern();
                                                v177 = NewGlobalRef(v264);
                                                v264 = sub_46EF4360ED20(env, 62950, v177);
                                            }
                                            TU.b[35] = v264;
                                            if (((int)(NativeSupport.raw(62951, v263))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v263 = v179.intern();
                                                v181 = NewGlobalRef(v263);
                                                v263 = sub_46EF4360ED20(env, 62951, v181);
                                            }
                                            TU.b[36] = v263;
                                            if (((int)(NativeSupport.raw(62952, v262))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v262 = v183.intern();
                                                v185 = NewGlobalRef(v262);
                                                v262 = sub_46EF4360ED20(env, 62952, v185);
                                            }
                                            TU.b[37] = v262;
                                            if (((int)(NativeSupport.raw(62953, v261))) != 0) {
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
                                                v187 = NativeSupport.newString(stack);
                                                v261 = v187.intern();
                                                v189 = NewGlobalRef(v261);
                                                v261 = sub_46EF4360ED20(env, 62953, v189);
                                            }
                                            TU.b[38] = v261;
                                            if (((int)(NativeSupport.raw(62954, v260))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v191 = NativeSupport.newString(stack);
                                                v260 = v191.intern();
                                                v193 = NewGlobalRef(v260);
                                                v260 = sub_46EF4360ED20(env, 62954, v193);
                                            }
                                            TU.b[39] = v260;
                                            if (((int)(NativeSupport.raw(62955, v259))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v259 = v195.intern();
                                                v197 = NewGlobalRef(v259);
                                                v259 = sub_46EF4360ED20(env, 62955, v197);
                                            }
                                            TU.b[40] = v259;
                                            if (((int)(NativeSupport.raw(62956, v258))) != 0) {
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
                                                v199 = NativeSupport.newString(stack);
                                                v258 = v199.intern();
                                                v201 = NewGlobalRef(v258);
                                                v258 = sub_46EF4360ED20(env, 62956, v201);
                                            }
                                            TU.b[41] = v258;
                                            if (((int)(NativeSupport.raw(62957, v257))) != 0) {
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
                                                v203 = NativeSupport.newString(stack);
                                                v257 = v203.intern();
                                                v205 = NewGlobalRef(v257);
                                                v257 = sub_46EF4360ED20(env, 62957, v205);
                                            }
                                            TU.b[42] = v257;
                                            if (((int)(NativeSupport.raw(62958, v256))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v256 = v207.intern();
                                                v209 = NewGlobalRef(v256);
                                                v256 = sub_46EF4360ED20(env, 62958, v209);
                                            }
                                            TU.b[43] = v256;
                                            if (((int)(NativeSupport.raw(62959, v255))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v211 = NativeSupport.newString(stack);
                                                v255 = v211.intern();
                                                v213 = NewGlobalRef(v255);
                                                v255 = sub_46EF4360ED20(env, 62959, v213);
                                            }
                                            TU.b[44] = v255;
                                            if (((int)(NativeSupport.raw(62960, v254))) != 0) {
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
                                                v215 = NativeSupport.newString(stack);
                                                v254 = v215.intern();
                                                v217 = NewGlobalRef(v254);
                                                v254 = sub_46EF4360ED20(env, 62960, v217);
                                            }
                                            TU.b[45] = v254;
                                            if (((int)(NativeSupport.raw(62961, v253))) != 0) {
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
                                                v219 = NativeSupport.newString(stack);
                                                v253 = v219.intern();
                                                v221 = NewGlobalRef(v253);
                                                v253 = sub_46EF4360ED20(env, 62961, v221);
                                            }
                                            TU.b[46] = v253;
                                            if (((int)(NativeSupport.raw(62962, v252))) != 0) {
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
                                                v223 = NativeSupport.newString(stack);
                                                v252 = v223.intern();
                                                v225 = NewGlobalRef(v252);
                                                v252 = sub_46EF4360ED20(env, 62962, v225);
                                            }
                                            TU.b[47] = v252;
                                            if (((int)(NativeSupport.raw(62963, v251))) != 0) {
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
                                                v227 = NativeSupport.newString(stack);
                                                v251 = v227.intern();
                                                v229 = NewGlobalRef(v251);
                                                v251 = sub_46EF4360ED20(env, 62963, v229);
                                            }
                                            TU.b[48] = v251;
                                            if (((int)(NativeSupport.raw(62964, v250))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v231 = NativeSupport.newString(stack);
                                                v250 = v231.intern();
                                                v233 = NewGlobalRef(v250);
                                                v250 = sub_46EF4360ED20(env, 62964, v233);
                                            }
                                            TU.b[49] = v250;
                                            if (((int)(NativeSupport.raw(62965, v249))) != 0) {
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
                                                v235 = NativeSupport.newString(&0x5C004200030043);
                                                v249 = v235.intern();
                                                v237 = NewGlobalRef(v249);
                                                v249 = sub_46EF4360ED20(env, 62965, v237);
                                            }
                                            TU.b[50] = v249;
                                            if (((int)(NativeSupport.raw(62966, v248))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v248 = v239.intern();
                                                v241 = NewGlobalRef(v248);
                                                v248 = sub_46EF4360ED20(env, 62966, v241);
                                            }
                                            TU.b[51] = v248;
                                            if (((int)(NativeSupport.raw(62967, v247))) != 0) {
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
                                                v243 = NativeSupport.newString(stack);
                                                v247 = v243.intern();
                                                v245 = NewGlobalRef(v247);
                                                v247 = sub_46EF4360ED20(env, 62967, v245);
                                            }
                                            TU.b[52] = v247;
                                            return;
                                        }
                                        // label LABEL_156:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(stack);
                                    v292 = v60.intern();
                                    v62 = NewGlobalRef(v292);
                                    v292 = sub_46EF4360ED20(env, 62910, v62);
                                    if (TU.c != 0) {
                                        // goto LABEL_49;
                                    }
                                }
                                // goto LABEL_156;
                            }
                        }
                        // goto LABEL_156;
                    }
                }
                // goto LABEL_156;
            }
        }
        // goto LABEL_156;
    }

    private static Class b(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef40a24f00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    private static Field b(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef40a25380  ((JJ)Ljava/lang/reflect/Field;)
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

        if (TU.class == 0) {
            // goto LABEL_4;
        }
        if (TU.a == 0) {
            // goto LABEL_4;
        }
        v150 = TU.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (TU.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (TU.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= TU.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (TU.b[0] != 0) {
            v16 = TU.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (TU.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (TU.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < TU.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (TU.c[0] != 0) {
                        v150 = TU.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (TU.c[0] != 0) {
                            v150 = TU.c[0].substring(v151);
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
                            if (TU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (TU.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = TU.b(v150);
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
                            if (TU.c[0] != 0) {
                                v150 = TU.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (TU.c[0] != 0) {
                                    v150 = TU.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (TU.c[0] != 0) {
                                        v150 = TU.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = TU.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (TU.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = TU.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (TU.b == 0) {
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
                                                if (TU.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                TU.b[(int)v151] = v124;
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
                                                        if (TU.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (TU.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = TU.b(v150);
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
                                            if (TU.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = TU.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(62902, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 62902, v94);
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
                                                if (((int)(NativeSupport.raw(62904, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 62904, v148);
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
                                            if (TU.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = TU.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = TU.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (TU.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (TU.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = TU.b(&0x4DCAC1249EDCD);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = TU.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (TU.class == 0) {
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
        v108 = TU.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (TU.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = TU.b[0].getKey();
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

    // native EA: 0x46ef40a27390  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef40a27b10  ((JJ)Ljava/lang/reflect/Method;)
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

        if (TU.class == 0) {
            // goto LABEL_4;
        }
        if (TU.a == 0) {
            // goto LABEL_4;
        }
        v315 = TU.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (TU.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (TU.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= TU.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((TU.b[0] == 0) || (v16 = TU.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = TU.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (TU.b[0] != 0) {
                v315 = TU.b[0].getKey();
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
        if (TU.class == 0) {
            // goto LABEL_4;
        }
        if (TU.b == 0) {
            // goto LABEL_4;
        }
        v315 = TU.b(v315);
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
                if (TU.class == 0) {
                    // goto LABEL_4;
                }
                if (TU.b == 0) {
                    // goto LABEL_4;
                }
                v315 = TU.b(v315);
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
        if (TU.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (TU.a == 0) {
                // goto LABEL_4;
            }
            v315 = TU.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(62919, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 62919, v105);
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
                v315 = TU.b(&0x4DCAC1249EDCD);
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
                            if (TU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (TU.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = TU.b(v315);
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
                        if (TU.b == 0) {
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
                        if (TU.b == 0) {
                            // goto LABEL_289;
                        }
                        TU.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(62923, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 62923, v172);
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
                        if (((int)(NativeSupport.raw(62926, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 62926, v197);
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
                        if (TU.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = TU.b[0].getName();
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
                        if (TU.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = TU.b[0].getName();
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
                                if (((int)(NativeSupport.raw(62928, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 62928, v223);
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
                        if (TU.class == 0) {
                            // goto LABEL_4;
                        }
                        if (TU.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = TU.b(&0x4DCAC1249EDCD);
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
            if (TU.class == 0) {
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

    // native EA: 0x46ef40a2b030  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 84)) > 0x15) || (, !(_bittest(&2162689, (int)(v139 - 84))))) {
            if (((int)v139) != 193) {
                if (TU.class == 0) {
                    // goto LABEL_19;
                }
                if (TU.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (TU.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, TU.class, TU.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (TU.b == 0) {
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
                v139 = NativeSupport.raw(a1, TU.class, TU.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (TU.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, TU.class, TU.a, arg4);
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
                                    if (v139 == 88) {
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
        if (TU.class == 0) {
            // goto LABEL_19;
        }
        if (TU.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, TU.class, TU.c, arg4);
        v20 = env;
        if (TU.b == 0) {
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
        v139 = NativeSupport.raw(a1, TU.class, TU.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (TU.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, TU.class, TU.a, arg4);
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
                            case 84:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 105:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 193:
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
        if (((int)(NativeSupport.raw(62945, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 62945, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(62947, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 62947, v111);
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
        if (((int)(NativeSupport.raw(62948, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 62948, v114);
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

    // native EA: 0x46ef40a2ce70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = TU.a(arg0);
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

    // native EA: 0x46ef40a2d520  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (TU.class == 0) {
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
        if (TU.class == 0) {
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
        if (((int)(NativeSupport.raw(62934, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 62934, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(62936, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 62936, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(62937, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 62937, v79);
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
            super.<init>(v86, TU.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40a2e6d0  (()V)
    // lift confidence: medium
    private static void _9b77394865b8060b43de194adefc17a3() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v42;
            long v43;
            long v49;
            long v51;
            long v58;
            long v63;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v89;
            long v97;
            long v106;
            long v108;
            long v114;
            long v119;
            long v120;
            long v123;

        v120 = Object.lookup();
        if (v120 != 0) {
            v120 = v120.lookupClass();
            v120 = odd.uk(v120);
            TU.a = v120;
            v13 = TU.a ^ 0x5D4472F3B637;
            v120 = (int)(((TU.a ^ 0x5D4472F3B637) >> 32) >>> 32);
            v120 = 53;
            v120 = new Object[(int)v120];
            if (v120 != 0) {
                TU.b = v120;
                v120 = 53;
                v120 = new String[(int)v120];
                if (v120 != 0) {
                    TU.c = v120;
                    TU.a();
                    if (((int)(NativeSupport.raw(62939, v119))) == 0) {
                        v49 = Object.lookup();
                        return;
                        v51 = new Class[3];
                        v51[0] = MethodHandles.Lookup.class;
                        v51[1] = String.class;
                        v51[2] = MethodType.class;
                        v58 = MethodType.methodType();
                        v123 = v49.findStatic();
                        return;
                        v63 = new Class[2];
                        v63[0] = Long.TYPE;
                        v63[1] = Long.TYPE;
                        v71 = MethodType.methodType();
                        v73 = new Object[3];
                        v73[0] = v49;
                        v73[1] = "X";
                        v73[2] = v71;
                        v119 = InternalUtil.invokeMethodHandle();
                        v119 = InternalUtil.spreadOf();
                        v79 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(env, 62939, v79);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v120 = 4;
                    v120 = new String[(int)v120];
                    if (v120 != 0) {
                        if (((int)(NativeSupport.raw(62941, v119))) == 0) {
                            v81 = Object.lookup();
                            return;
                            v83 = new Class[3];
                            v83[0] = MethodHandles.Lookup.class;
                            v83[1] = String.class;
                            v83[2] = MethodType.class;
                            v89 = MethodType.methodType();
                            return;
                            v81.findStatic();
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v81;
                            v108[1] = "X";
                            v108[2] = v106;
                            v119 = InternalUtil.invokeMethodHandle();
                            v119 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v119);
                            v119 = sub_46EF4360ED20(env, 62941, v114);
                        }
                        v37 = new Object[3];
                        v37[0] = v120;
                        v42 = Long.valueOf();
                        v37[1] = v42;
                        v43 = Long.valueOf();
                        v37[2] = v43;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
