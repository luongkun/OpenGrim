package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/WJ
public class WJ {

    private static int G; // I
    private static double Q; // D
    private static double I; // D
    private static int u; // I
    private static int g; // I
    private static int c; // I
    private static int K; // I
    private CQ w; // La/CQ;
    private Gn X; // La/Gn;
    private CJq H; // La/CJq;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] d; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public WJ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42255ad0  ((La/M;La/CFv;)V)
    // lift confidence: high
    public void d(M arg0, CFv arg1) {
            long v14;

        if (self.w != 0) {
            v14 = self.w.e(arg0, arg1);
        }
    }

    // native EA: 0x46ef42255ca0  (()V)
    // lift confidence: medium
    public void M() {
        if (self.w == 0) {
            // label LABEL_20:
            return;
        }
        self.w.R();
        if (self.H != 0) {
            self.H.v();
            return;
        }
        // goto LABEL_20;
    }

    // native EA: 0x46ef42255ff0  ((JD)D)
    // lift confidence: medium
    public double h(long arg0, double arg1) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            boolean v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v41;
            long v44;
            long v52;
            long v60;
            long v66;
            long v69;
            long v71;
            long v72;
            long v77;
            long v84;
            long v86;
            long v93;
            long v101;
            long v110;
            long v112;
            long v118;
            long v122;
            long v123;
            long v124;

        v9 = WJ.a ^ 0x7C99F4CBCA86;
        if (((int)(NativeSupport.raw(61033, v122))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v41.findStatic();
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v41;
            v72 = &aBxes[1];
            v71[1] = v72;
            v71[2] = v69;
            v122 = InternalUtil.invokeMethodHandle();
            v122 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(env, 61033, v77);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v123 = (int)(v21.booleanValue());
        if (self.w != 0) {
            v124 = self.w.X(arg0);
            if ((v124 instanceof CFv) != 0) {
                v26 = ((int)v123) == 0;
                if ((!v26) || (v124 != 0)) {
                    if (((int)(NativeSupport.raw(61040, v122))) == 0) {
                        v84 = Object.lookup();
                        return 0.0;
                        v86 = new Class[3];
                        v86[0] = MethodHandles.Lookup.class;
                        v86[1] = String.class;
                        v86[2] = MethodType.class;
                        v93 = MethodType.methodType();
                        return 0.0;
                        v84.findStatic();
                        v101 = new Class[3];
                        v101[0] = Object.class;
                        v101[1] = Long.TYPE;
                        v101[2] = Long.TYPE;
                        v110 = MethodType.methodType();
                        v112 = new Object[3];
                        v112[0] = v84;
                        v112[1] = "G";
                        v112[2] = v110;
                        v122 = InternalUtil.invokeMethodHandle();
                        v122 = InternalUtil.spreadOf();
                        v118 = NewGlobalRef(v122);
                        v122 = sub_46EF4360ED20(env, 61040, v118);
                    }
                    v28 = new Object[3];
                    v28[0] = v124;
                    v33 = Long.valueOf();
                    v28[1] = v33;
                    v34 = Long.valueOf();
                    v28[2] = v34;
                    v38 = InternalUtil.invokeSpread();
                    v123 = v38.intValue();
                }
                return 0.0;
            }
        }
    }

    // native EA: 0x46ef422575c0  (()I)
    // lift confidence: high
    public int Q() {
        if (self.w != 0) {
            self.w.w();
        }
            return self.w.w();
    }

    // native EA: 0x46ef42257780  (()La/wV;)
    // lift confidence: low
    public wV W() {
        // assembly fallback; JNI calls observed: ExceptionCheck x171, ExceptionClear x16, ExceptionOccurred x28, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x13, IsSameObject x2, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, PopLocalFrame x2, SetObjectArrayElement x178, Throw x9, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    public void F(Consumer arg0) {
        // non-native method; body present in original jar bytecode
    }

    public List K(M arg0, int arg1, Set arg2, Set arg3, Cv arg4, int arg5, double arg6) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef422618a0  ((La/CFv;Ljava/util/Set;Ljava/util/List;)La/vl;)
    // lift confidence: low
    private vl v(CFv arg0, Set arg1, List arg2) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x3, CallNonvirtualVoidMethodA x2, ExceptionCheck x173, ExceptionClear x29, ExceptionOccurred x58, GetArrayLength x2, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x26, IsSameObject x1, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, PopLocalFrame x2, SetObjectArrayElement x192, Throw x11, ThrowNew x11
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef4226c400  ((La/pr;)Z)
    // lift confidence: low
    private boolean S(pr arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v40;
            long v43;
            long v44;
            long v50;
            long v51;
            long v52;
            long v55;
            byte v57;
            long v59;
            long v61;
            long v68;
            long v76;
            long v82;
            long v85;
            long v87;
            long v88;
            long v93;
            long v95;
            long v96;
            long v98;
            long v104;
            long v106;
            long v110;
            long v115;
            long v119;
            long v121;
            long v127;
            long v129;
            long v131;
            long v132;
            long v138;
            long v139;
            long v143;
            long v145;
            long v146;
            long v149;
            long v152;
            long v156;
            long v158;
            long v163;
            long v164;
            long v169;
            long v171;
            long v174;
            long v175;
            long v176;
            long v178;
            long v181;
            long v186;
            long v187;
            long v191;
            long v192;
            long v195;
            long v197;
            long v204;
            long v209;
            long v218;
            long v220;
            long v221;
            long v226;
            long v229;
            long v230;
            long v234;
            long v235;
            long v240;
            long v244;
            long v246;
            long v253;
            long v255;
            long v259;
            long v265;
            long v269;
            long v271;
            long v277;
            long v281;
            long v283;
            long v284;
            long v290;
            long v291;
            long v295;
            long v299;
            long v301;
            long v308;
            long v310;
            long v316;
            long v318;
            long v324;
            long v327;
            long v329;
            long v335;
            long v337;
            long v339;
            long v342;
            long v348;
            long v349;
            long v352;
            long v353;
            long v354;

        v9 = WJ.a ^ 0x24B4DB9E4453;
        if (((int)(NativeSupport.raw(61015, v352))) == 0) {
            v59 = Object.lookup();
            return false;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v88 = &aBxes[1];
            v87[1] = v88;
            v87[2] = v85;
            v352 = InternalUtil.invokeMethodHandle();
            v352 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v352);
            v352 = sub_46EF4360ED20(a1, 61015, v93);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v348 = (int)(v21.booleanValue());
        v353 = v348;
        if (((int)(NativeSupport.raw(61016, v352))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            if (lookup == 0) {
                // goto LABEL_79;
            }
            v95 = Object.lookup();
            // goto LABEL_79;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_105;
            }
            v98 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
            v24 = env;
            if (String.class == 0) {
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, v98, 1, String.class);
            v24 = env;
            if (MethodType.class == 0) {
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, v98, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_79;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            // goto LABEL_79;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_79;
            }
            v106 = env;
            if (self.findStatic == 0) {
                v96 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v337 = NativeSupport.raw(a1, aBxes);
            v95.findStatic();
            // goto LABEL_79;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_105;
            }
            v110 = NativeSupport.raw(a1, 3, Class.class, 0, v337, v104);
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, v110, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v40 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_152;
            }
            v115 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v110[1] = v115;
            v110[2] = Long.TYPE;
            // label LABEL_79:
            // label LABEL_106:
            v129 = env;
            if (Pl.class == 0) {
                // goto LABEL_171;
            }
            if ((NativeSupport.raw(a1, v96, Pl.class)) == 0) {
                // goto LABEL_172;
            }
            // goto LABEL_108;
            v24 = env;
            if (Object.class == 0) {
                // label LABEL_105:
                v96 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v121 = NativeSupport.raw(a1, 3, Object.class, 0, v110);
            v121[0] = v95;
            v121[1] = "G";
            v121[2] = v119;
            if (InternalUtil.class == 0) {
                // goto LABEL_79;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_79;
            }
            v352 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_79;
            }
            v352 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v127 = NewGlobalRef(v352);
            v352 = sub_46EF4360ED20(a1, 61016, v127);
        }
        v24 = env;
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = arg0;
        v31 = Long.valueOf();
        v25[1] = v31;
        v32 = Long.valueOf();
        v25[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v40 = env;
        v349 = NativeSupport.raw(a1, Sm.class, Sm.a);
        if (v36 != v349) {
            return false;
        }
        if (self == 0) {
            v229 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_256;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
        }
        if (WJ.class == 0) {
            // goto LABEL_209;
        }
        if (self.H == 0) {
            // goto LABEL_209;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (((int)(NativeSupport.raw(61017, v352))) != 0) {
            // goto LABEL_39;
        }
        if (Object.class == 0) {
            // goto LABEL_209;
        }
        if (lookup == 0) {
            // goto LABEL_209;
        }
        v244 = Object.lookup();
        // goto LABEL_209;
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v246 = NativeSupport.raw(a1, 3, Class.class, 0);
        v43 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v246, 0, MethodHandles.Lookup.class);
        v43 = env;
        if (String.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v246, 1, String.class);
        v43 = env;
        if (MethodType.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v246, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_209;
        }
        v253 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        // goto LABEL_209;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_209;
        }
        v255 = env;
        if (self.findStatic == 0) {
            v230 = NativeSupport.raw(a1);
            // goto LABEL_210;
        }
        v342 = NativeSupport.raw(a1, aBxes);
        v244.findStatic();
        // goto LABEL_209;
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v259 = NativeSupport.raw(a1, 3, Class.class, 0, v342, v253);
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v259, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_209:
            v230 = NativeSupport.exceptionOccurred();
            // label LABEL_210:
            v55 = env;
            if (Pl.class == 0) {
                // goto LABEL_214;
            }
            if ((NativeSupport.raw(a1, v230, Pl.class)) == 0) {
                if ((v230 instanceof Pl) == 0) {
                    // goto LABEL_172;
                }
                // goto LABEL_158;
            }
            // label LABEL_108:
            if (((int)(NativeSupport.raw(61023, v352))) != 0) {
                // goto LABEL_109;
            }
            if (Object.class == 0) {
                // goto LABEL_155;
            }
            if (lookup == 0) {
                // goto LABEL_155;
            }
            v145 = Object.lookup();
            // goto LABEL_155;
            v131 = env;
            if (Class.class == 0) {
                // goto LABEL_149;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v131 = env;
            // label LABEL_149:
            v176 = NativeSupport.raw(a1);
            // goto LABEL_156;
            NativeSupport.raw(a1, v149, 2, v152);
            if (methodType == 0) {
                // goto LABEL_155;
            }
            v156 = Object.methodType();
            // goto LABEL_155;
            v158 = env;
            if (self.findStatic == 0) {
                v146 = NativeSupport.raw(a1);
                // label LABEL_126:
                v129 = env;
                v57 = NativeSupport.raw(a1, v146, Pl.class);
                // label LABEL_128:
                if (v57 == 0) {
                    // goto LABEL_172;
                }
                // goto LABEL_158;
                // goto LABEL_171;
            }
            v339 = NativeSupport.raw(a1, aBxes);
            v145.findStatic();
            v163 = env;
            v164 = NativeSupport.raw(a1, 3, Class.class, 0, v339, v156);
            v163 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_148;
            }
            v169 = env;
            if (Long.TYPE == 0) {
                v175 = NativeSupport.raw(a1);
                // goto LABEL_225;
            }
            v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[1] = v171;
            v164[2] = Long.TYPE;
            // label LABEL_148:
            // label LABEL_225:
            if ((v175 instanceof Pl) == 0) {
                v192 = env;
                // goto LABEL_173;
            }
            // goto LABEL_159;
            v163 = env;
            v234 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
            v234[0] = v145;
            v235 = &aBxes[1];
            v234[1] = v235;
            v234[2] = v174;
            v352 = InternalUtil.invokeMethodHandle();
            v352 = InternalUtil.spreadOf();
            v240 = NewGlobalRef(v352);
            v352 = sub_46EF4360ED20(a1, 61023, v240);
            // label LABEL_109:
            v131 = env;
            v132 = NativeSupport.raw(a1, 3, Object.class, 0);
            v132[0] = v175;
            v138 = Long.valueOf();
            v132[1] = v138;
            v139 = Long.valueOf();
            v132[2] = v139;
            v143 = InternalUtil.invokeSpread();
            if (v143 != 0) {
                Throw();
            } else {
                v178 = env;
                if (NullPointerException.class == 0) {
                    v176 = NativeSupport.raw(a1);
                    // label LABEL_156:
                    v129 = env;
                    if ((NativeSupport.raw(a1, v176, Pl.class)) != 0) {
                        // label LABEL_158:
                        // label LABEL_159:
                        if (((int)(NativeSupport.raw(61025, v352))) == 0) {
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
                            v221 = &aBxes[1];
                            v220[1] = v221;
                            v220[2] = v218;
                            v352 = InternalUtil.invokeMethodHandle();
                            v352 = InternalUtil.spreadOf();
                            v226 = NewGlobalRef(v352);
                            v352 = sub_46EF4360ED20(a1, 61025, v226);
                        }
                        v181 = new Object[3];
                        v181[0] = v176;
                        v186 = Long.valueOf();
                        v181[1] = v186;
                        v187 = Long.valueOf();
                        v181[2] = v187;
                        v191 = InternalUtil.invokeSpread();
                        if (v191 == 0) {
                            return false;
                        }
                        v192 = env;
                        // label LABEL_173:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_172:
                    v192 = env;
                    // goto LABEL_173;
                    // label LABEL_171:
                    NativeSupport.raw(a1);
                    // goto LABEL_172;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_155:
            v176 = NativeSupport.exceptionOccurred();
            // goto LABEL_156;
            // goto LABEL_149;
            // goto LABEL_148;
            v175 = NativeSupport.raw(a1);
            // goto LABEL_225;
            NativeSupport.exceptionOccurred();
            // label LABEL_215:
            // goto LABEL_172;
            v146 = NativeSupport.exceptionOccurred();
            // goto LABEL_126;
        }
        v229 = env;
        v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v259[1] = v265;
        v259[2] = Long.TYPE;
        v269 = MethodType.methodType();
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        v271 = NativeSupport.raw(a1, 3, Object.class, 0, v259);
        v271[0] = v244;
        v271[1] = "G";
        v271[2] = v269;
        v352 = InternalUtil.invokeMethodHandle();
        v352 = InternalUtil.spreadOf();
        v277 = NewGlobalRef(v352);
        v352 = sub_46EF4360ED20(a1, 61017, v277);
        // label LABEL_39:
        v43 = env;
        v44 = NativeSupport.raw(a1, 3, Object.class, 0);
        v44[0] = 0x90ECB09F3C7DEA17;
        if (Long.class == 0) {
            // goto LABEL_45;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_45;
        }
        v50 = Long.valueOf();
        v44[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        v51 = Long.valueOf();
        v44[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_45;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_45;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_45;
        }
        v281 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        if (((int)(NativeSupport.raw(61019, v352))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_45;
            }
            if (lookup == 0) {
                // goto LABEL_45;
            }
            v299 = Object.lookup();
            // goto LABEL_45;
            v283 = env;
            if (Class.class == 0) {
                // goto LABEL_312;
            }
            v301 = NativeSupport.raw(a1, 3, Class.class, 0);
            v283 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v301, 0, MethodHandles.Lookup.class);
            v283 = env;
            if (String.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v301, 1, String.class);
            v283 = env;
            if (MethodType.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v301, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_45;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_45;
            }
            // goto LABEL_45;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_45;
            }
            v310 = env;
            if (self.findStatic == 0) {
                v52 = NativeSupport.raw(a1);
                // goto LABEL_46;
            }
            NativeSupport.raw(a1, aBxes);
            v354 = v299.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_45;
            }
            if (Integer.class == 0) {
                // goto LABEL_45;
            }
            v316 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_316:
                v52 = NativeSupport.raw(a1);
                // label LABEL_46:
                v55 = env;
                if ((NativeSupport.raw(a1, v52, Pl.class)) == 0) {
                    v57 = v52 instanceof Pl;
                    // goto LABEL_128;
                }
                // goto LABEL_108;
                // label LABEL_214:
                NativeSupport.raw(a1);
                // goto LABEL_215;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v283 = env;
            if (Class.class == 0) {
                // goto LABEL_312;
            }
            v318 = NativeSupport.raw(a1, 3, Class.class, 0);
            v283 = env;
            if (Object.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v318, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_45:
                v52 = NativeSupport.exceptionOccurred();
                // goto LABEL_46;
            }
            v316 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_316;
            }
            v324 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v318[1] = v324;
            v318[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_45;
            }
            v327 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_45;
            }
            v283 = env;
            if (Object.class == 0) {
                // label LABEL_312:
                v52 = NativeSupport.raw(a1);
                // goto LABEL_46;
            }
            v329 = NativeSupport.raw(a1, 3, Object.class, 0, v318, v308);
            v329[0] = v299;
            v329[1] = "G";
            v329[2] = v327;
            if (InternalUtil.class == 0) {
                // goto LABEL_45;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_45;
            }
            v352 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_45;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_45;
            }
            v352 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_45;
            }
            v335 = NewGlobalRef(v352);
            v352 = sub_46EF4360ED20(a1, 61019, v335);
        }
        v283 = env;
        v284 = NativeSupport.raw(a1, 3, Object.class, 0, v44);
        v284[0] = v281;
        if (Long.class == 0) {
            // goto LABEL_45;
        }
        if (Long.class == 0) {
            // goto LABEL_45;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_45;
        }
        v290 = Long.valueOf();
        v284[1] = v290;
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        v291 = Long.valueOf();
        v284[2] = v291;
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_45;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_45;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_45;
        }
        v295 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        if (Integer.class == 0) {
            // goto LABEL_45;
        }
        if (self.intValue == 0) {
            // goto LABEL_45;
        }
        v349 = v295.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        if (CJq.class == 0) {
            // goto LABEL_45;
        }
        if (self.E == 0) {
            // goto LABEL_45;
        }
        if (v191 != 0) {
            v348 = v191.E(v349);
            return false;
            // goto LABEL_45;
        }
        v316 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_45;
        // goto LABEL_316;
        // goto LABEL_312;
        // goto LABEL_209;
        // label LABEL_257:
        v230 = NativeSupport.raw(a1);
        // goto LABEL_210;
        // goto LABEL_209;
        // label LABEL_256:
        v230 = NativeSupport.raw(a1);
        // goto LABEL_210;
        // goto LABEL_79;
        // label LABEL_152:
        v96 = NativeSupport.raw(a1);
        // goto LABEL_106;
        // goto LABEL_79;
        // goto LABEL_105;
    }

    private void K(int arg0, int arg1, int arg2, Set arg3, List arg4) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef422700b0  ((Ljava/util/List;)V)
    // lift confidence: low
    private static void J(List arg0) {
            long v10;
            long v14;
            long v19;
            long v20;
            long v24;
            long v36;
            long v38;
            long v39;
            long v46;
            long v48;
            long v54;
            long v57;
            long v63;
            long v65;
            long v71;
            long v73;
            long v79;
            long v80;
            long v84;
            long v87;
            long v89;
            long v96;
            long v105;
            long v106;
            long v111;
            long v116;
            long v118;
            long v124;
            long v126;
            long v132;
            long v133;
            long v134;
            long v138;
            int v140;
            long v149;
            long v151;
            long v158;
            long v166;
            long v172;
            long v175;
            long v177;
            long v178;
            long v183;
            long v184;
            long v185;
            long v187;
            long v189;
            long v194;
            long v195;
            long v199;
            long v201;
            long v203;
            long v210;
            long v215;
            long v224;
            long v226;
            long v227;
            long v232;
            int v237;
            int v244;
            int v250;
            long v254;
            long v256;
            long v257;
            long v264;
            long v266;
            long v272;
            long v274;
            long v280;
            long v283;
            long v285;
            long v291;
            long v293;
            long v294;
            long v300;
            long v301;
            long v305;
            long v308;
            long v310;
            long v317;
            long v325;
            long v331;
            long v334;
            long v336;
            long v342;
            long v344;
            long v345;
            long v351;
            long v352;
            long v356;
            long v359;
            long v361;
            long v368;
            long v376;
            long v381;
            long v387;
            long v390;
            long v392;
            long v393;
            long v398;
            long v400;
            long v401;
            long v407;
            long v408;
            long v414;
            long v415;
            long v419;
            long v422;
            long v424;
            long v425;
            long v428;
            long v432;
            long v434;
            long v440;
            long v442;
            long v448;
            long v453;
            long v455;
            long v461;
            long v463;
            long v469;
            long v470;
            long v471;
            int v477;
            int v478;
            int v484;
            long v486;
            long v487;
            long v490;
            long v491;
            long v497;
            long v501;
            long v505;
            long v509;
            long v511;
            long v514;
            long v516;
            long v522;
            long v524;
            long v525;
            long v531;
            long v532;
            long v536;
            long v540;
            long v545;
            long v547;
            long v553;
            long v558;
            long v565;
            long v568;
            long v570;
            long v576;
            long v578;
            long v584;
            long v585;
            long v589;
            int v592;
            long v597;
            long v601;
            long v626;
            long v631;
            long v632;
            long v636;
            long v638;
            long v640;
            long v647;
            long v652;
            long v661;
            long v663;
            long v664;
            long v669;
            long v670;
            long v672;
            long v675;
            long v677;
            long v682;
            long v683;
            long v687;
            long v689;
            long v691;
            long v698;
            long v703;
            long v712;
            long v714;
            long v715;
            long v720;
            long v724;
            long v725;
            long v733;
            long v734;
            long v735;
            long v736;
            long v740;
            double v742;
            long v744;
            long v747;
            long v748;
            long v749;
            long v750;
            long v752;
            long v753;

        if (WJ.class == 0) {
            // goto LABEL_4;
        }
        if (WJ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v747 = WJ.a ^ 0x6BED44DBA26;
        if (jB.class == 0) {
            // goto LABEL_4;
        }
        v10 = new jB();
        if (v10 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v10 == 0) {
            // goto LABEL_663;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(61029, v733))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v149 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v151 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v151[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v151[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v151[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v158 = MethodType.methodType();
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
            v149.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v166 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v172 = GetStaticObjectField(Long.class);
            v166[0] = v172;
            v166[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v175 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v177 = new Object[3];
            v177[0] = v149;
            v178 = &aBxes[1];
            v177[1] = v178;
            v177[2] = v175;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v733 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v733 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v183 = NewGlobalRef(v733);
            v733 = sub_46EF4360ED20(a1, 61029, v183);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v14 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v14[0] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v20 = Long.valueOf();
        v14[1] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v24 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v734 = (int)(v24.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_663;
        }
        v735 = arg0.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v749 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v735 == 0) {
                // goto LABEL_663;
            }
            v734 = (int)(v735.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v734) == 0) {
                v734 = 0;
                // label LABEL_203:
                if (List.class == 0) {
                    // goto LABEL_4;
                }
                while (2) {
                    v749 = 0;
                    if (self.size == 0) {
                        // goto LABEL_4;
                    }
                    v735 = arg0.size();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v734) >= ((int)v735)) {
                        // goto LABEL_4;
                    }
                    v735 = v749;
                    if (self.get == 0) {
                        // goto LABEL_4;
                    }
                    v734 = arg0.get(v735);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (CFj.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((v734 instanceof CFj) != 0) {
                        v735 = 1;
                        while (2) {
                            v744 = -1;
                            if (v734 != 0) {
                                v734 = v734;
                                // goto LABEL_4;
                            }
                            do {
                                v750 = -1;
                                v753 = v749;
                                if ((((int)v744) != 0) || (v735 = 0, ((int)v750) != 0)) {
                                    if (((int)(NativeSupport.raw(61052, v733))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_514;
                                        }
                                        v254 = Object.lookup();
                                        // goto LABEL_514;
                                        v256 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        v257 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v256 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
                                        v256 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v257, 1, String.class);
                                        v256 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v257, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_514;
                                        }
                                        v264 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        // goto LABEL_514;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v266 = env;
                                        if (self.findStatic == 0) {
                                            // goto LABEL_539;
                                        }
                                        NativeSupport.raw(a1, aBxes);
                                        v254.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        if (Integer.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v272 = env;
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_517;
                                        }
                                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                        v256 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        v274 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v256 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v274, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v272 = env;
                                        if (Long.TYPE == 0) {
                                            // label LABEL_517:
                                            v597 = NativeSupport.raw(a1);
                                            // goto LABEL_540;
                                        }
                                        v280 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v274[1] = v280;
                                        v274[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v283 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        v256 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        v285 = NativeSupport.raw(a1, 3, Object.class, 0, v274, v264);
                                        v285[0] = v254;
                                        v285[1] = "G";
                                        v285[2] = v283;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_514;
                                        }
                                        v733 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_514;
                                        }
                                        v733 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        v291 = NewGlobalRef(v733);
                                        v733 = sub_46EF4360ED20(a1, 61052, v291);
                                    }
                                    v293 = env;
                                    if (Object.class == 0) {
                                        v185 = NativeSupport.raw(a1);
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    v294 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v294[0] = v734;
                                    if (Long.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (Long.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (Long.valueOf == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    v300 = Long.valueOf();
                                    v294[1] = v300;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v301 = Long.valueOf();
                                    v294[2] = v301;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (InternalUtil.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    v305 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (Integer.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (self.intValue == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    v735 = v305.intValue();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v735 = v744 + v735;
                                    if (((int)(NativeSupport.raw(61054, v733))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_514;
                                        }
                                        v308 = Object.lookup();
                                        // goto LABEL_514;
                                        v256 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        v310 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v256 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v310, 0, MethodHandles.Lookup.class);
                                        v256 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v310, 1, String.class);
                                        v256 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v310, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_514;
                                        }
                                        v317 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        // goto LABEL_514;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v266 = env;
                                        if (self.findStatic == 0) {
                                            // goto LABEL_539;
                                        }
                                        NativeSupport.raw(a1, aBxes);
                                        v308.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        if (Integer.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v272 = env;
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_517;
                                        }
                                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                        v256 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        v325 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v256 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v325, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v272 = env;
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_517;
                                        }
                                        v331 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v325[1] = v331;
                                        v325[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v334 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        v256 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        v336 = NativeSupport.raw(a1, 3, Object.class, 0, v325, v317);
                                        v336[0] = v308;
                                        v336[1] = "G";
                                        v336[2] = v334;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_514;
                                        }
                                        v733 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_514;
                                        }
                                        v733 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        v342 = NewGlobalRef(v733);
                                        v733 = sub_46EF4360ED20(a1, 61054, v342);
                                    }
                                    v344 = env;
                                    if (Object.class == 0) {
                                        v185 = NativeSupport.raw(a1);
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    v345 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v345[0] = v734;
                                    if (Long.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (Long.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (Long.valueOf == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    v351 = Long.valueOf();
                                    v345[1] = v351;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v352 = Long.valueOf();
                                    v345[2] = v352;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (InternalUtil.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    v356 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (Integer.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (self.intValue == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    v736 = v356.intValue();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v736 = v750 + v736;
                                    if (((int)(NativeSupport.raw(61057, v733))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_514;
                                        }
                                        v359 = Object.lookup();
                                        // goto LABEL_514;
                                        v256 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        v361 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v256 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v361, 0, MethodHandles.Lookup.class);
                                        v256 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v361, 1, String.class);
                                        v256 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v361, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_514;
                                        }
                                        v368 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        // goto LABEL_514;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v266 = env;
                                        if (self.findStatic == 0) {
                                            // label LABEL_539:
                                            v597 = NativeSupport.raw(a1);
                                            // goto LABEL_540;
                                        }
                                        NativeSupport.raw(a1, aBxes);
                                        v359.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v272 = env;
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_517;
                                        }
                                        NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v256 = env;
                                        if (Class.class == 0) {
                                            // label LABEL_516:
                                            v597 = NativeSupport.raw(a1);
                                            // goto LABEL_540;
                                        }
                                        v376 = NativeSupport.raw(a1, 4, Class.class, 0);
                                        if (Integer.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v272 = env;
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_517;
                                        }
                                        v381 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                        v376[0] = v381;
                                        v376[1] = Integer.TYPE;
                                        if (Long.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v272 = env;
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_517;
                                        }
                                        v387 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v376[2] = v387;
                                        v376[3] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v390 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        v256 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        v392 = NativeSupport.raw(a1, 3, Object.class, 0, v376, v368);
                                        v392[0] = v359;
                                        v393 = &aBxes[1];
                                        v392[1] = v393;
                                        v392[2] = v390;
                                        // label LABEL_514:
                                        v597 = NativeSupport.exceptionOccurred();
                                        // label LABEL_540:
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v597, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // label LABEL_542:
                                        // label LABEL_592:
                                        if (((int)(NativeSupport.raw(61063, v733))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v638 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v640 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v640[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v640[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v640[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v647 = MethodType.methodType();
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
                                            v638.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v652 = new Class[3];
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v652[0] = Object.class;
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v652[1] = Long.TYPE;
                                            v652[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v661 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v663 = new Object[3];
                                            v663[0] = v638;
                                            v664 = &aBxes[1];
                                            v663[1] = v664;
                                            v663[2] = v661;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v733 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v733 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v669 = NewGlobalRef(v733);
                                            v733 = sub_46EF4360ED20(a1, 61063, v669);
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v626 = new Object[3];
                                        v626[0] = v597;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v631 = Long.valueOf();
                                        v626[1] = v631;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v632 = Long.valueOf();
                                        v626[2] = v632;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_4;
                                        }
                                        v636 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (v636 != 0) {
                                            // goto LABEL_662;
                                        }
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        // label LABEL_665:
                                        // goto LABEL_4;
                                        v398 = NewGlobalRef(v733);
                                        v733 = sub_46EF4360ED20(a1, 61057, v398);
                                    }
                                    v400 = env;
                                    if (Object.class == 0) {
                                        v185 = NativeSupport.raw(a1);
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // label LABEL_591:
                                        // goto LABEL_592;
                                    }
                                    v401 = NativeSupport.raw(a1, 4, Object.class, 0);
                                    if (Integer.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (Integer.class == 0) {
                                        v185 = NativeSupport.exceptionOccurred();
                                        v187 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                                            // goto LABEL_695;
                                        }
                                        // goto LABEL_591;
                                    }
                                    if (Integer.valueOf == 0) {
                                        // goto LABEL_514;
                                    }
                                    v407 = Integer.valueOf();
                                    v401[0] = v407;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v408 = Integer.valueOf();
                                    v401[1] = v408;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_514;
                                    }
                                    v414 = Long.valueOf();
                                    v401[2] = v414;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v415 = Long.valueOf();
                                    v401[3] = v415;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_514;
                                    }
                                    v419 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (self.longValue == 0) {
                                        // goto LABEL_514;
                                    }
                                    v735 = v419.longValue();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (((int)(NativeSupport.raw(61059, v733))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_514;
                                        }
                                        v422 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        // goto LABEL_520;
                                        v424 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_633;
                                        }
                                        v425 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v424 = env;
                                        // label LABEL_633:
                                        v601 = NativeSupport.raw(a1);
                                        // goto LABEL_521;
                                        NativeSupport.raw(a1, v425, 2, v428);
                                        if (methodType == 0) {
                                            // goto LABEL_520;
                                        }
                                        v432 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        // goto LABEL_520;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_520;
                                        }
                                        v434 = env;
                                        if (self.findStatic == 0) {
                                            v601 = NativeSupport.raw(a1);
                                            // goto LABEL_521;
                                        }
                                        NativeSupport.raw(a1, aBxes);
                                        v422.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        if (Boolean.class == 0) {
                                            // goto LABEL_520;
                                        }
                                        v440 = env;
                                        if (Boolean.TYPE == 0) {
                                            v601 = NativeSupport.raw(a1);
                                            // label LABEL_521:
                                            v187 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_641;
                                            }
                                            if ((NativeSupport.raw(a1, v601, Pl.class)) == 0) {
                                                // goto LABEL_695;
                                            }
                                            // goto LABEL_542;
                                        }
                                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                        v424 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_633;
                                        }
                                        v442 = NativeSupport.raw(a1, 4, Class.class, 0);
                                        v256 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        NativeSupport.raw(a1, v442, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v272 = env;
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_517;
                                        }
                                        v448 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v442[1] = v448;
                                        v442[2] = Long.TYPE;
                                        v442[3] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        v453 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        v256 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_516;
                                        }
                                        v455 = NativeSupport.raw(a1, 3, Object.class, 0, v442, v432);
                                        v455[0] = v422;
                                        v455[1] = "G";
                                        v455[2] = v453;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_514;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_514;
                                        }
                                        v733 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_514;
                                        }
                                        v733 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_514;
                                        }
                                        v461 = NewGlobalRef(v733);
                                        v733 = sub_46EF4360ED20(a1, 61059, v461);
                                    }
                                    v424 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_633;
                                    }
                                    v463 = NativeSupport.raw(a1, 4, Object.class, 0);
                                    v463[0] = v185;
                                    if (Long.class == 0) {
                                        // goto LABEL_520;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_520;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_520;
                                    }
                                    v469 = Long.valueOf();
                                    v463[1] = v469;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_520;
                                    }
                                    v470 = Long.valueOf();
                                    v463[2] = v470;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_520;
                                    }
                                    v471 = Long.valueOf();
                                    v463[3] = v471;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_520;
                                    }
                                    // label LABEL_520:
                                    v601 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_521;
                                    v477 = 0 - ((((int)v185) == 0) - 1);
        }
                                v734 = 0;
                                if (((int)v753) >= 0xFF) {
                                } else {
                                    v478 = v753 + 1;
                                }
                                v734 = v750 + 1;
                                v250 = v750 + 1;
                                v735 = 1;
                            } while (((int)v750) != 1);
                            v734 = 0;
                            if (v478 == 255) {
                            } else {
                                v484 = v478 + 1;
                            }
                            v734 = v744 + 1;
                            v735 = 1;
                            v244 = v744 + 1;
                            if (((int)v744) != 1) {
                                continue;
                            }
                            break;
                        }
                        if (0 <= 0) {
                            // label LABEL_503:
                            v734 = 0;
                            if (v484 < 0xFF) {
                                v592 = v484 + 1;
        }
                            v237 = 0 + 1;
                            v734 = 0 + 1;
                            continue;
                            // goto LABEL_4;
                        }
                        v735 = v749;
                        v486 = env;
                        if (C0x.class == 0) {
                            v672 = NativeSupport.raw(a1);
                            // goto LABEL_649;
                        }
                        v487 = NativeSupport.raw(a1, C0x.class);
                        if (v487 != 0) {
                            if (((int)(NativeSupport.raw(61065, v733))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_637;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_637;
                                }
                                v744 = Object.lookup();
                                // goto LABEL_637;
                                v490 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_643;
                                }
                                v491 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v490 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_643;
                                }
                                NativeSupport.raw(a1, v491, 0, MethodHandles.Lookup.class);
                                v490 = env;
                                if (String.class == 0) {
                                    // goto LABEL_643;
                                }
                                NativeSupport.raw(a1, v491, 1, String.class);
                                v490 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_643;
                                }
                                NativeSupport.raw(a1, v491, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_637;
                                }
                                v497 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_637;
                                }
                                if (WJ.class == 0) {
                                    // goto LABEL_637;
                                }
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_637;
                                }
                                v501 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_697;
                                }
                                v724 = NativeSupport.raw(a1, aBxes);
                                v750 = v744.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_637;
                                }
                                if (CFr.class == 0) {
                                    // goto LABEL_637;
                                }
                                v490 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_643;
                                }
                                v505 = NativeSupport.raw(a1, 2, Class.class, 0, v724, v497, MethodHandles.Lookup.class, v733);
                                if (Long.class == 0) {
                                    // goto LABEL_637;
                                }
                                v509 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_698;
                                }
                                v511 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v505[0] = v511;
                                v505[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_637;
                                }
                                v514 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_637;
                                }
                                v490 = env;
                                if (Object.class == 0) {
                                    // label LABEL_643:
                                    v670 = NativeSupport.raw(a1);
                                    // goto LABEL_638;
                                }
                                v516 = NativeSupport.raw(a1, 3, Object.class, 0, v505);
                                v516[0] = v744;
                                v516[1] = "P";
                                v516[2] = v514;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_637;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_637;
                                }
                                v733 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_637;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_637;
                                }
                                v733 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_637;
                                }
                                v522 = NewGlobalRef(v733);
                                v733 = sub_46EF4360ED20(a1, 61065, v522);
                            }
                            v524 = env;
                            if (Object.class == 0) {
                                // label LABEL_644:
                                v672 = NativeSupport.raw(a1);
                                // label LABEL_649:
                                v675 = env;
                                if (Pl.class == 0) {
                                    NativeSupport.raw(a1);
                                    // goto LABEL_695;
                                }
                                if ((NativeSupport.raw(a1, v672, Pl.class)) == 0) {
                                    // goto LABEL_695;
                                }
                                // label LABEL_651:
                                if (((int)(NativeSupport.raw(61224, v733))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v689 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v691 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v691[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v691[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v691[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v698 = MethodType.methodType();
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
                                    v689.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v703 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v703[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v703[1] = Long.TYPE;
                                    v703[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v712 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v714 = new Object[3];
                                    v714[0] = v689;
                                    v715 = &aBxes[1];
                                    v714[1] = v715;
                                    v714[2] = v712;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v733 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v733 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v720 = NewGlobalRef(v733);
                                    v733 = sub_46EF4360ED20(a1, 61224, v720);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v677 = new Object[3];
                                v677[0] = v672;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v682 = Long.valueOf();
                                v677[1] = v682;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v683 = Long.valueOf();
                                v677[2] = v683;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                v687 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (v687 == 0) {
                                    break;
                                }
                                // goto LABEL_662;
                            }
                            v525 = NativeSupport.raw(a1, 2, Object.class, 0);
                            if (Long.class == 0) {
                                // goto LABEL_648;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_648;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_648;
                            }
                            v531 = Long.valueOf();
                            v525[0] = v531;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_637;
                            }
                            v532 = Long.valueOf();
                            v525[1] = v532;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_637;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_648;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_648;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_648;
                            }
                            v536 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_637;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_637;
                            }
                            if (WJ.class == 0) {
                                // goto LABEL_648;
                            }
                            if (WJ.class == 0) {
                                // goto LABEL_648;
                            }
                            v540 = env;
                            if (WJ.b == 0) {
                                // goto LABEL_696;
                            }
                            v740 = NativeSupport.raw(a1, WJ.class, WJ.b);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_637;
                            }
                            v742 = 0 + 0;
                            if (C0x.class == 0) {
                                // goto LABEL_648;
                            }
                            if (C0x.class == 0) {
                                // goto LABEL_648;
                            }
                            if (self. >= init>) {
                                // goto LABEL_648;
                            }
                            if (v487 == 0) {
                                // goto LABEL_646;
                            }
                            super.<init>(v536);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_637;
                            }
                            if (((int)(NativeSupport.raw(61222, v733))) != 0) {
                                // goto LABEL_488;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_648;
                            }
                            if (lookup == 0) {
                                // goto LABEL_648;
                            }
                            v545 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_637;
                            }
                            v524 = env;
                            v547 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v524 = env;
                            NativeSupport.raw(a1, v547, 0, MethodHandles.Lookup.class);
                            v524 = env;
                            NativeSupport.raw(a1, v547, 1, String.class);
                            v490 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_643;
                            }
                            NativeSupport.raw(a1, v547, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_637;
                            }
                            v553 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_637;
                            }
                            // goto LABEL_637;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_637;
                            }
                            v501 = env;
                            v725 = NativeSupport.raw(a1, aBxes);
                            v748 = v545.findStatic();
                            // goto LABEL_637;
                            v490 = env;
                            v558 = NativeSupport.raw(a1, 4, Class.class, 0, v725, v553, MethodHandles.Lookup.class);
                            v490 = env;
                            NativeSupport.raw(a1, v558, 0, Object.class);
                            v558[1] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_637;
                            }
                            v509 = env;
                            v565 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v558[2] = v565;
                            v558[3] = Long.TYPE;
                            v568 = MethodType.methodType();
                            v490 = env;
                            v570 = NativeSupport.raw(a1, 3, Object.class, 0, v558);
                            v570[0] = v545;
                            v570[1] = "G";
                            v570[2] = v568;
                            v733 = InternalUtil.invokeMethodHandle();
                            v733 = InternalUtil.spreadOf();
                            v576 = NewGlobalRef(v733);
                            v733 = sub_46EF4360ED20(a1, 61222, v576);
                            // label LABEL_488:
                            v524 = env;
                            v578 = NativeSupport.raw(a1, 4, Object.class, 0);
                            v578[0] = v747;
                            v578[1] = v487;
                            if (Long.class == 0) {
                                // goto LABEL_648;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_648;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_648;
                            }
                            v584 = Long.valueOf();
                            v578[2] = v584;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_648;
                            }
                            v585 = Long.valueOf();
                            v578[3] = v585;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_648;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_648;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_648;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_648;
                            }
                            v589 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_648;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_648;
                            }
                            if (List.class == 0) {
                                // goto LABEL_648;
                            }
                            if (self.set == 0) {
                                // goto LABEL_648;
                            }
                            if (v687 != 0) {
                                v734 = v687.set(&0x6E99929533AE1462);
                                // goto LABEL_503;
                                // goto LABEL_648;
                            }
                            // label LABEL_646:
                            v540 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_648;
                            // label LABEL_696:
                            v672 = NativeSupport.raw(a1);
                            // goto LABEL_649;
                            // goto LABEL_644;
                            // goto LABEL_637;
                            // goto LABEL_643;
                            // label LABEL_637:
                            v670 = NativeSupport.exceptionOccurred();
                            // goto LABEL_638;
                            // label LABEL_698:
                            v670 = NativeSupport.raw(a1);
                            // label LABEL_638:
                            v187 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_641;
                            }
                            if ((NativeSupport.raw(a1, v670, Pl.class)) == 0) {
                                // goto LABEL_695;
                            }
                            // goto LABEL_651;
                            // goto LABEL_643;
                            // label LABEL_697:
                            v670 = NativeSupport.raw(a1);
                            // goto LABEL_638;
                            // goto LABEL_644;
                        }
                        // label LABEL_648:
                        v672 = NativeSupport.exceptionOccurred();
                        // goto LABEL_649;
                    }
                    // label LABEL_664:
                    if (ClassCastException.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_665;
                    break;
                }
                // label LABEL_663:
                // goto LABEL_664;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v10 == 0) {
                // goto LABEL_508;
            }
            v734 = v10.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CFj.class == 0) {
                // goto LABEL_4;
            }
            if ((v734 instanceof CFj) == 0) {
                // goto LABEL_510;
            }
            if (((int)(NativeSupport.raw(61031, v733))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                if (lookup == 0) {
                    // goto LABEL_158;
                }
                v36 = Object.lookup();
                // goto LABEL_158;
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_201;
                }
                v39 = NativeSupport.raw(a1, 3, Class.class, 0);
                v38 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
                v38 = env;
                if (String.class == 0) {
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, v39, 1, String.class);
                v38 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, v39, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_158;
                }
                v46 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                // goto LABEL_158;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_158;
                }
                v48 = env;
                if (self.findStatic == 0) {
                    break;
                }
                NativeSupport.raw(a1, aBxes);
                v752 = v36.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (Long.class == 0) {
                    // goto LABEL_158;
                }
                v54 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_512;
                }
                NativeSupport.raw(a1, Long.class, Long.TYPE);
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_201;
                }
                v57 = NativeSupport.raw(a1, 3, Class.class, 0);
                v38 = env;
                if (Object.class == 0) {
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, v57, 0, Object.class);
                v57[1] = Long.TYPE;
                v57[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_158;
                }
                v63 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                v38 = env;
                if (Object.class == 0) {
                    // goto LABEL_201;
                }
                v65 = NativeSupport.raw(a1, 3, Object.class, 0, v57, v46);
                v65[0] = v36;
                v65[1] = "G";
                v65[2] = v63;
                // label LABEL_158:
                v184 = NativeSupport.exceptionOccurred();
                // goto LABEL_159;
                v71 = NewGlobalRef(v733);
                v733 = sub_46EF4360ED20(a1, 61031, v71);
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_201;
            }
            v73 = NativeSupport.raw(a1, 3, Object.class, 0);
            v73[0] = v734;
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_158;
            }
            v79 = Long.valueOf();
            v73[1] = v79;
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v80 = Long.valueOf();
            v73[2] = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_158;
            }
            v84 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (self.longValue == 0) {
                // goto LABEL_158;
            }
            v735 = v84.longValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (((int)(NativeSupport.raw(61032, v733))) != 0) {
                // goto LABEL_110;
            }
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            if (lookup == 0) {
                // goto LABEL_158;
            }
            v87 = Object.lookup();
            // goto LABEL_158;
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_201;
            }
            v89 = NativeSupport.raw(a1, 3, Class.class, 0);
            v38 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            v38 = env;
            if (String.class == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, v89, 1, String.class);
            v38 = env;
            if (MethodType.class == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, v89, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_158;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_158;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            v48 = env;
            if (self.findStatic == 0) {
                break;
            }
            NativeSupport.raw(a1, aBxes);
            v752 = v87.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (Boolean.class == 0) {
                // goto LABEL_158;
            }
            v54 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v38 = env;
            // label LABEL_201:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_159;
            NativeSupport.raw(a1, v105, 0, v106);
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            v54 = env;
            if (Long.TYPE == 0) {
                // label LABEL_512:
                v184 = NativeSupport.raw(a1);
                // goto LABEL_159;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v105[1] = v111;
            v105[2] = Long.TYPE;
            v105[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_158;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_201;
            }
            v118 = NativeSupport.raw(a1, 3, Object.class, 0, v105, v96);
            v118[0] = v87;
            v118[1] = "G";
            v118[2] = v116;
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_158;
            }
            v733 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_158;
            }
            v733 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v124 = NewGlobalRef(v733);
            v733 = sub_46EF4360ED20(a1, 61032, v124);
            // label LABEL_110:
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_201;
            }
            v126 = NativeSupport.raw(a1, 4, Object.class, 0);
            v126[0] = MethodType.methodType;
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_158;
            }
            v132 = Long.valueOf();
            v126[1] = v132;
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v133 = Long.valueOf();
            v126[2] = v133;
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v134 = Long.valueOf();
            v126[3] = v134;
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_158;
            }
            v138 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (Boolean.class == 0) {
                // goto LABEL_158;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_158;
            }
            v734 = (int)(v138.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v735 = v734;
            if (v734 != 0) {
                // goto LABEL_203;
            }
            v734 = 0;
            if (((int)v545) >= 0xFF) {
            } else {
                v140 = v545 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v184 = NativeSupport.raw(a1);
        // label LABEL_159:
        v187 = env;
        if (Pl.class == 0) {
            // label LABEL_641:
            NativeSupport.raw(a1);
            // goto LABEL_695;
        }
        if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
            // label LABEL_695:
            Throw(v184);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(61037, v733))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v201 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v203 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v203[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v203[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v203[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v210 = MethodType.methodType();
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
            v201.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v215 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v215[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v215[1] = Long.TYPE;
            v215[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v226 = new Object[3];
            v226[0] = v201;
            v227 = &aBxes[1];
            v226[1] = v227;
            v226[2] = v224;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v733 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v733 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v232 = NewGlobalRef(v733);
            v733 = sub_46EF4360ED20(a1, 61037, v232);
        }
        v189 = new Object[3];
        v189[0] = v184;
        v194 = Long.valueOf();
        v189[1] = v194;
        v195 = Long.valueOf();
        v189[2] = v195;
        v199 = InternalUtil.invokeSpread();
        if (v199 != 0) {
            // label LABEL_662:
            Throw();
            // goto LABEL_4;
        }
        // label LABEL_508:
        // label LABEL_510:
        if (NullPointerException.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_665;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42278a80  ((La/Wp;Ljava/util/Set;)Z)
    // lift confidence: low
    private static boolean X(Wp arg0, Set arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            byte v23;
            long v25;
            byte v30;
            long v32;
            long v35;
            long v37;
            long v39;
            long v40;
            long v46;
            long v48;
            long v54;
            long v56;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v82;
            long v83;
            byte v89;
            int v90;
            long v95;
            long v97;
            long v100;
            long v105;
            long v112;
            long v118;
            long v121;
            long v123;
            long v124;
            long v129;
            long v130;
            long v131;
            long v133;
            long v135;
            long v136;
            long v142;
            long v143;
            long v147;
            long v149;
            long v150;
            long v152;
            long v155;
            long v161;
            long v162;
            long v166;
            long v172;
            long v174;
            long v181;
            long v186;
            long v189;
            long v197;
            long v199;
            long v200;
            long v205;
            long v208;
            long v209;
            long v216;
            long v218;
            long v223;
            long v224;
            long v229;
            long v231;
            long v235;
            long v236;
            long v238;
            long v240;
            long v241;
            long v246;
            long v251;
            long v256;
            long v258;
            long v266;

        if (WJ.class == 0) {
            // goto LABEL_4;
        }
        if (WJ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(61042, v256))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v95 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v97[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v97[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v95.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v112 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v118 = GetStaticObjectField(Long.class);
            v112[0] = v118;
            v112[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v121 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v123 = new Object[3];
            v123[0] = v95;
            v124 = &aBxes[1];
            v123[1] = v124;
            v123[2] = v121;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v256 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v256 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v129 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 61042, v129);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v23 = v21.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Set.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg1 == 0) {
            // label LABEL_144:
            // goto LABEL_145;
        }
        v25 = arg1.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v258 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v25 == 0) {
                // goto LABEL_144;
            }
            v30 = v25.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v30 == 0) {
                // goto LABEL_202;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v32 = v25.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (jw.class == 0) {
                // goto LABEL_4;
            }
            v35 = env;
            if ((NativeSupport.raw(a1, v32, jw.class)) == 0) {
                // label LABEL_145:
                // label LABEL_4:
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_5;
            }
            if (((int)(NativeSupport.raw(61045, v256))) != 0) {
                // goto LABEL_63;
            }
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v37 = Object.lookup();
            // goto LABEL_110;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_111;
            }
            v40 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_111;
            }
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_111;
            }
            NativeSupport.raw(a1, v40, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_111;
            }
            NativeSupport.raw(a1, v40, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v48 = env;
            if (self.findStatic == 0) {
                v130 = NativeSupport.raw(a1);
                // label LABEL_112:
                v133 = env;
                if (Pl.class == 0) {
                    // goto LABEL_178;
                }
                if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                    // goto LABEL_179;
                }
                if (((int)(NativeSupport.raw(61048, v256))) != 0) {
                    // label LABEL_115:
                    v135 = env;
                    if (Object.class == 0) {
                        v131 = NativeSupport.raw(a1);
                        v133 = env;
                        if ((NativeSupport.raw(a1, v131, Pl.class)) != 0) {
                            // goto LABEL_132;
                        }
                        // goto LABEL_179;
                        // label LABEL_178:
                        NativeSupport.raw(a1);
                        // goto LABEL_179;
                    }
                    v136 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v136[0] = v131;
                    if (Long.class == 0) {
                        // goto LABEL_129;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_129;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_129;
                    }
                    v142 = Long.valueOf();
                    v136[1] = v142;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_129;
                    }
                    v143 = Long.valueOf();
                    v136[2] = v143;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_129;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_129;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_129;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_129;
                    }
                    v147 = InternalUtil.invokeSpread();
                    v149 = env;
                    if (NativeSupport.hasException()) {
                        v150 = NativeSupport.raw(a1);
                        // goto LABEL_130;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_129;
                    }
                    if (v147 != 0) {
                        Throw(v147);
                        // goto LABEL_129;
                    }
                    v238 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_129;
                    v150 = NativeSupport.raw(a1);
                    // label LABEL_130:
                    v133 = env;
                    if ((NativeSupport.raw(a1, v150, Pl.class)) != 0) {
                        // label LABEL_132:
                        if (((int)(NativeSupport.raw(61050, v256))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v172 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v174 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v174[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v174[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v174[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v181 = MethodType.methodType();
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
                            v172.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v186 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v189 = env;
                            NativeSupport.raw(a1, v186, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v186[1] = Long.TYPE;
                            v186[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v197 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v199 = new Object[3];
                            v199[0] = v172;
                            v200 = &aBxes[1];
                            v199[1] = v200;
                            v199[2] = v197;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v256 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v256 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v205 = NewGlobalRef(v256);
                            v256 = sub_46EF4360ED20(a1, 61050, v205);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v155 = new Object[3];
                        v155[0] = v150;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v161 = Long.valueOf();
                        v155[1] = v161;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v162 = Long.valueOf();
                        v155[2] = v162;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v166 = InternalUtil.invokeSpread();
                        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                            // goto LABEL_4;
                        }
                        if (v166 == 0) {
                            // goto LABEL_144;
                        }
                        // label LABEL_143:
                        Throw(v166);
                        // goto LABEL_4;
                    }
                    // label LABEL_179:
                    Throw(v150);
                    // goto LABEL_4;
                    // goto LABEL_178;
                }
                if (Object.class == 0) {
                    // goto LABEL_129;
                }
                if (lookup == 0) {
                    // goto LABEL_129;
                }
                v152 = Object.lookup();
                // goto LABEL_129;
                v208 = env;
                v209 = NativeSupport.raw(a1, 3, Class.class, 0);
                v208 = env;
                NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
                v208 = env;
                NativeSupport.raw(a1, v209, 1, String.class);
                v208 = env;
                NativeSupport.raw(a1, v209, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_129;
                }
                v216 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                // goto LABEL_129;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_129;
                }
                v218 = env;
                if (self.findStatic == 0) {
                    v150 = NativeSupport.raw(a1);
                    // goto LABEL_130;
                }
                v251 = NativeSupport.raw(a1, aBxes);
                v152.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_129:
                    v150 = NativeSupport.exceptionOccurred();
                    // goto LABEL_130;
                }
                if (Pl.class == 0) {
                    v166 = NativeSupport.exceptionOccurred();
                    // goto LABEL_143;
                }
                v223 = env;
                v224 = NativeSupport.raw(a1, 3, Class.class, 0, v251, v216);
                v223 = env;
                NativeSupport.raw(a1, v224, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_201:
                    v236 = NativeSupport.exceptionOccurred();
                    // goto LABEL_225;
                }
                v229 = env;
                if (Long.TYPE == 0) {
                    v236 = NativeSupport.raw(a1);
                    // goto LABEL_225;
                }
                v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v224[1] = v231;
                v224[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_201;
                }
                v235 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_201;
                }
                v223 = env;
                v240 = NativeSupport.raw(a1, 3, Object.class, 0, v224);
                v240[0] = v152;
                v241 = &aBxes[1];
                v240[1] = v241;
                v240[2] = v235;
                v256 = InternalUtil.invokeMethodHandle();
                v256 = InternalUtil.spreadOf();
                v246 = NewGlobalRef(v256);
                v256 = sub_46EF4360ED20(a1, 61048, v246);
                // goto LABEL_115;
                // goto LABEL_201;
                v236 = NativeSupport.raw(a1);
                // label LABEL_225:
                if ((v236 instanceof Pl) != 0) {
                    // goto LABEL_132;
                }
                // goto LABEL_179;
                v150 = NativeSupport.raw(a1);
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, aBxes);
            v266 = v37.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Boolean.class == 0) {
                // goto LABEL_110;
            }
            v54 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v39 = env;
            // label LABEL_111:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_112;
            NativeSupport.raw(a1, v56, 0, v57);
            v56[1] = v57;
            if (Long.class == 0) {
                // goto LABEL_110;
            }
            v54 = env;
            if (Long.TYPE == 0) {
                // label LABEL_182:
                v130 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            v63 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v56[2] = v63;
            v56[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_111;
            }
            v68 = NativeSupport.raw(a1, 3, Object.class, 0, v56, v46);
            v68[0] = v37;
            v68[1] = "G";
            v68[2] = v66;
            if (InternalUtil.class == 0) {
                // goto LABEL_110;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_110;
            }
            v256 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_110;
            }
            v256 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v74 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 61045, v74);
            // label LABEL_63:
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_111;
            }
            v76 = NativeSupport.raw(a1, 4, Object.class, 0);
            v76[0] = Pl.class;
            v76[1] = v32;
            if (Long.class == 0) {
                // goto LABEL_110;
            }
            if (Long.class == 0) {
                // goto LABEL_110;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_110;
            }
            v82 = Long.valueOf();
            v76[2] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v83 = Long.valueOf();
            v76[3] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // label LABEL_110:
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
            if (v23 != 0) {
                // label LABEL_202:
                if (0 == 0) {
                    return false;
                }
                // label LABEL_5:
                PopLocalFrame(0);
                return false;
            }
            if (v89 != 0) {
                break;
            }
            if (((int)v224) >= 0xFF) {
            } else {
                v90 = v224 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (0 != 0) {
            // goto LABEL_5;
        }
    }

    private void lambda$candidates$1(M arg0, int arg1, Set arg2, int arg3, Set arg4, Cv arg5, double arg6, List arg7, long arg8, CFv arg9) {
        // non-native method; body present in original jar bytecode
    }

    private void lambda$candidates$0(Set arg0, long arg1, CFv arg2) {
        // non-native method; body present in original jar bytecode
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4227b4a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4227b4b0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef4227bda0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3420;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (WJ.e == 0) {
            // goto LABEL_206;
        }
        v158 = WJ.e.get(v9);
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
        if (WJ.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= WJ.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(WJ.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(WJ.d, v40, 2);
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
        if (WJ.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = WJ.f.get(v158);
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
            if (((int)(NativeSupport.raw(61060, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 61060, v119);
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
            if (((int)(NativeSupport.raw(61062, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 61062, v125);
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
                        if (((int)(NativeSupport.raw(61066, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4A0057002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 61066, v155);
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
            if (WJ.class == 0) {
                // goto LABEL_185;
            }
            if (WJ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (WJ.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, WJ.class, WJ.f);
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
        if (WJ.e == 0) {
            // goto LABEL_206;
        }
        v158 = WJ.e.putIfAbsent(v9);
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

    // native EA: 0x46ef4227e080  ((IJIIJ)I)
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

    // native EA: 0x46ef4227e150  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = WJ.a(v73);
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

    // native EA: 0x46ef4227ed50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WJ.class == 0) {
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
        if (((int)(NativeSupport.raw(61067, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 61067, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(61068, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 61068, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(61069, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 61069, v86);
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

    // native EA: 0x46ef4227ffc0  ((JJ)I)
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
        if (WJ.class == 0) {
            // goto LABEL_138;
        }
        if (WJ.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WJ.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= WJ.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (WJ.i[0] != 0) {
            // goto LABEL_7;
        }
        if (WJ.class == 0) {
            // goto LABEL_138;
        }
        if (WJ.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WJ.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= WJ.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((WJ.h[0] != 0) && ((WJ.h[0] instanceof String) != 0)) {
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
                    v62 = ((-51) + ((v5 >> 35) & 0x7F)) + ((((-51) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = WJ.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (WJ.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = WJ.h[0].toCharArray();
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
                        if (WJ.class == 0) {
                            break;
                        }
                        if (WJ.i == 0) {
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
                        if (WJ.i == 0) {
                            // goto LABEL_135;
                        }
                        WJ.i[(int)v6] = v50;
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

    // native EA: 0x46ef42280e80  (()V)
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
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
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
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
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
            Object[] v425 = new Object[3];
            Object[] v427 = new Object[3];
            Object[] v429 = new Object[3];
            Object[] v431 = new Object[4];
            Object[] v433 = new Object[4];
            Object[] v435 = new Object[5];
            Object[] v438 = new Object[5];
            Object[] v441 = new Object[5];
            Object[] v444 = new Object[6];
            Object[] v446 = new Object[6];
            Object[] v448 = new Object[6];
            Object[] v450 = new Object[6];
            Object[] v452 = new Object[6];
            Object[] v454 = new Object[6];
            Object[] v456 = new Object[6];
            Object[] v458 = new Object[6];
            Object[] v460 = new Object[6];
            Object[] v462 = new Object[6];
            Object[] v464 = new Object[6];
            Object[] v466 = new Object[5];
            Object[] v468 = new Object[5];
            Object[] v470 = new Object[8];
            Object[] v483 = new Object[8];
            Object[] v486 = new Object[8];
            Object[] v489 = new Object[8];
            Object[] v502 = new Object[4];
            Object[] v503 = new Object[4];
            Object[] v504 = new Object[8];
            Object[] v506 = new Object[8];
            Object[] v508 = new Object[8];
            Object[] v510 = new Object[8];
            Object[] v512 = new Object[6];
            Object[] v513 = new Object[6];
            Object[] v514 = new Object[6];
            Object[] v515 = new Object[6];
            Object[] v516 = new Object[6];
            Object[] v517 = new Object[6];
            Object[] v518 = new Object[11];
            Object[] v520 = new Object[18];
            Object[] v521 = new Object[21];

        if (((int)(NativeSupport.raw(61070, v341))) != 0) {
            if (WJ.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x7B003C00050039);
            v341 = v38.intern();
            v40 = NewGlobalRef(v341);
            v341 = sub_46EF4360ED20(env, 61070, v40);
            if (WJ.h != 0) {
                // label LABEL_7:
                WJ.h[0] = v341;
                WJ.h[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(61071, v340))) != 0) {
                    if (WJ.i != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v340 = v42.intern();
                    v44 = NewGlobalRef(v340);
                    v340 = sub_46EF4360ED20(env, 61071, v44);
                    if (WJ.i != 0) {
                        // label LABEL_17:
                        WJ.i[1] = v340;
                        if (((int)(NativeSupport.raw(61073, v339))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x710035002F002B);
                            v339 = v45.intern();
                            v47 = NewGlobalRef(v339);
                            v339 = sub_46EF4360ED20(env, 61073, v47);
                        }
                        WJ.h[2] = v339;
                        WJ.h[3] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(61075, v338))) != 0) {
                            if (WJ.i != 0) {
                                // goto LABEL_30;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v338 = v48.intern();
                            v50 = NewGlobalRef(v338);
                            v338 = sub_46EF4360ED20(env, 61075, v50);
                            if (WJ.i != 0) {
                                // label LABEL_30:
                                WJ.i[3] = v338;
                                if (((int)(NativeSupport.raw(61076, v337))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x5A005500080004);
                                    v337 = v51.intern();
                                    v53 = NewGlobalRef(v337);
                                    v337 = sub_46EF4360ED20(env, 61076, v53);
                                }
                                WJ.h[4] = v337;
                                if (((int)(NativeSupport.raw(61077, v336))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x77003500220047);
                                    v336 = v54.intern();
                                    v56 = NewGlobalRef(v336);
                                    v336 = sub_46EF4360ED20(env, 61077, v56);
                                }
                                WJ.h[5] = v336;
                                if (((int)(NativeSupport.raw(61079, v335))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x2000700046006A);
                                    v335 = v57.intern();
                                    v59 = NewGlobalRef(v335);
                                    v335 = sub_46EF4360ED20(env, 61079, v59);
                                }
                                WJ.h[6] = v335;
                                WJ.h[7] = Long.TYPE;
                                if (((int)(NativeSupport.raw(61081, v334))) != 0) {
                                    if (WJ.i != 0) {
                                        // label LABEL_49:
                                        WJ.i[7] = v334;
                                        if (((int)(NativeSupport.raw(61083, v333))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v63 = NativeSupport.newString(&0x19001F00210057);
                                            v333 = v63.intern();
                                            v65 = NewGlobalRef(v333);
                                            v333 = sub_46EF4360ED20(env, 61083, v65);
                                        }
                                        WJ.h[8] = v333;
                                        if (((int)(NativeSupport.raw(61085, v332))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x100070007D005D);
                                            v332 = v66.intern();
                                            v68 = NewGlobalRef(v332);
                                            v332 = sub_46EF4360ED20(env, 61085, v68);
                                        }
                                        WJ.h[9] = v332;
                                        if (((int)(NativeSupport.raw(61086, v331))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&4390919);
                                            v331 = v69.intern();
                                            v71 = NewGlobalRef(v331);
                                            v331 = sub_46EF4360ED20(env, 61086, v71);
                                        }
                                        WJ.h[10] = v331;
                                        if (((int)(NativeSupport.raw(61088, v330))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x35007B00730035);
                                            v330 = v72.intern();
                                            v74 = NewGlobalRef(v330);
                                            v330 = sub_46EF4360ED20(env, 61088, v74);
                                        }
                                        WJ.h[11] = v330;
                                        if (((int)(NativeSupport.raw(61089, v329))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x6800720056005C);
                                            v329 = v76.intern();
                                            v78 = NewGlobalRef(v329);
                                            v329 = sub_46EF4360ED20(env, 61089, v78);
                                        }
                                        WJ.h[12] = v329;
                                        WJ.h[13] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(61091, v328))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v87 = NativeSupport.newString(stack);
                                            v328 = v87.intern();
                                            v89 = NewGlobalRef(v328);
                                            v328 = sub_46EF4360ED20(env, 61091, v89);
                                        }
                                        if (WJ.i != 0) {
                                            WJ.i[13] = v328;
                                            if (((int)(NativeSupport.raw(61092, v327))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x5B001E003A007F);
                                                v327 = v91.intern();
                                                v93 = NewGlobalRef(v327);
                                                v327 = sub_46EF4360ED20(env, 61092, v93);
                                            }
                                            WJ.h[14] = v327;
                                            if (((int)(NativeSupport.raw(61093, v326))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x79004D0026005C);
                                                v326 = v95.intern();
                                                v97 = NewGlobalRef(v326);
                                                v326 = sub_46EF4360ED20(env, 61093, v97);
                                            }
                                            WJ.h[15] = v326;
                                            WJ.h[16] = Void.TYPE;
                                            if (((int)(NativeSupport.raw(61095, v325))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v106 = NativeSupport.newString(stack);
                                                v325 = v106.intern();
                                                v108 = NewGlobalRef(v325);
                                                v325 = sub_46EF4360ED20(env, 61095, v108);
                                            }
                                            if (WJ.i != 0) {
                                                WJ.i[16] = v325;
                                                if (((int)(NativeSupport.raw(61097, v324))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(&0x460034006E0006);
                                                    v324 = v110.intern();
                                                    v112 = NewGlobalRef(v324);
                                                    v324 = sub_46EF4360ED20(env, 61097, v112);
                                                }
                                                WJ.h[17] = v324;
                                                if (((int)(NativeSupport.raw(61099, v323))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v114 = NativeSupport.newString(&0x580051002A005E);
                                                    v323 = v114.intern();
                                                    v116 = NewGlobalRef(v323);
                                                    v323 = sub_46EF4360ED20(env, 61099, v116);
                                                }
                                                WJ.h[18] = v323;
                                                if (((int)(NativeSupport.raw(61100, v322))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v118 = NativeSupport.newString(&0xC002E00510066);
                                                    v322 = v118.intern();
                                                    v120 = NewGlobalRef(v322);
                                                    v322 = sub_46EF4360ED20(env, 61100, v120);
                                                }
                                                WJ.h[19] = v322;
                                                if (((int)(NativeSupport.raw(61102, v321))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v122 = NativeSupport.newString(&0x400017002F0068);
                                                    v321 = v122.intern();
                                                    v124 = NewGlobalRef(v321);
                                                    v321 = sub_46EF4360ED20(env, 61102, v124);
                                                }
                                                WJ.h[20] = v321;
                                                if (((int)(NativeSupport.raw(61103, v320))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(&0x11001D00790032);
                                                    v320 = v126.intern();
                                                    v128 = NewGlobalRef(v320);
                                                    v320 = sub_46EF4360ED20(env, 61103, v128);
                                                }
                                                WJ.h[21] = v320;
                                                if (((int)(NativeSupport.raw(61104, v319))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(stack);
                                                    v319 = v130.intern();
                                                    v132 = NewGlobalRef(v319);
                                                    v319 = sub_46EF4360ED20(env, 61104, v132);
                                                }
                                                WJ.h[22] = v319;
                                                if (((int)(NativeSupport.raw(61106, v318))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v134 = NativeSupport.newString(&0x150000004D005E);
                                                    v318 = v134.intern();
                                                    v136 = NewGlobalRef(v318);
                                                    v318 = sub_46EF4360ED20(env, 61106, v136);
                                                }
                                                WJ.h[23] = v318;
                                                if (((int)(NativeSupport.raw(61108, v317))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(stack);
                                                    v317 = v138.intern();
                                                    v140 = NewGlobalRef(v317);
                                                    v317 = sub_46EF4360ED20(env, 61108, v140);
                                                }
                                                WJ.h[24] = v317;
                                                if (((int)(NativeSupport.raw(61110, v316))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v142 = NativeSupport.newString(stack);
                                                    v316 = v142.intern();
                                                    v144 = NewGlobalRef(v316);
                                                    v316 = sub_46EF4360ED20(env, 61110, v144);
                                                }
                                                WJ.h[25] = v316;
                                                if (((int)(NativeSupport.raw(61112, v315))) != 0) {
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
                                                    v146 = NativeSupport.newString(&0x16004E0027004D);
                                                    v315 = v146.intern();
                                                    v148 = NewGlobalRef(v315);
                                                    v315 = sub_46EF4360ED20(env, 61112, v148);
                                                }
                                                WJ.h[26] = v315;
                                                if (((int)(NativeSupport.raw(61115, v314))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v150 = NativeSupport.newString(stack);
                                                    v314 = v150.intern();
                                                    v152 = NewGlobalRef(v314);
                                                    v314 = sub_46EF4360ED20(env, 61115, v152);
                                                }
                                                WJ.h[27] = v314;
                                                if (((int)(NativeSupport.raw(61118, v313))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v154 = NativeSupport.newString(stack);
                                                    v313 = v154.intern();
                                                    v156 = NewGlobalRef(v313);
                                                    v313 = sub_46EF4360ED20(env, 61118, v156);
                                                }
                                                WJ.h[28] = v313;
                                                if (((int)(NativeSupport.raw(61121, v312))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(stack);
                                                    v312 = v158.intern();
                                                    v160 = NewGlobalRef(v312);
                                                    v312 = sub_46EF4360ED20(env, 61121, v160);
                                                }
                                                WJ.h[29] = v312;
                                                if (((int)(NativeSupport.raw(61123, v311))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v162 = NativeSupport.newString(stack);
                                                    v311 = v162.intern();
                                                    v164 = NewGlobalRef(v311);
                                                    v311 = sub_46EF4360ED20(env, 61123, v164);
                                                }
                                                WJ.h[30] = v311;
                                                if (((int)(NativeSupport.raw(61126, v310))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v166 = NativeSupport.newString(stack);
                                                    v310 = v166.intern();
                                                    v168 = NewGlobalRef(v310);
                                                    v310 = sub_46EF4360ED20(env, 61126, v168);
                                                }
                                                WJ.h[31] = v310;
                                                if (((int)(NativeSupport.raw(61128, v309))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v170 = NativeSupport.newString(stack);
                                                    v309 = v170.intern();
                                                    v172 = NewGlobalRef(v309);
                                                    v309 = sub_46EF4360ED20(env, 61128, v172);
                                                }
                                                WJ.h[32] = v309;
                                                if (((int)(NativeSupport.raw(61131, v308))) != 0) {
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
                                                    v174 = NativeSupport.newString(stack);
                                                    v308 = v174.intern();
                                                    v176 = NewGlobalRef(v308);
                                                    v308 = sub_46EF4360ED20(env, 61131, v176);
                                                }
                                                WJ.h[33] = v308;
                                                if (((int)(NativeSupport.raw(61132, v307))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v178 = NativeSupport.newString(stack);
                                                    v307 = v178.intern();
                                                    v180 = NewGlobalRef(v307);
                                                    v307 = sub_46EF4360ED20(env, 61132, v180);
                                                }
                                                WJ.h[34] = v307;
                                                if (((int)(NativeSupport.raw(61133, v306))) != 0) {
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
                                                    v182 = NativeSupport.newString(stack);
                                                    v306 = v182.intern();
                                                    v184 = NewGlobalRef(v306);
                                                    v306 = sub_46EF4360ED20(env, 61133, v184);
                                                }
                                                WJ.h[35] = v306;
                                                if (((int)(NativeSupport.raw(61134, v305))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v186 = NativeSupport.newString(stack);
                                                    v305 = v186.intern();
                                                    v188 = NewGlobalRef(v305);
                                                    v305 = sub_46EF4360ED20(env, 61134, v188);
                                                }
                                                WJ.h[36] = v305;
                                                if (((int)(NativeSupport.raw(61135, v304))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v190 = NativeSupport.newString(stack);
                                                    v304 = v190.intern();
                                                    v192 = NewGlobalRef(v304);
                                                    v304 = sub_46EF4360ED20(env, 61135, v192);
                                                }
                                                WJ.h[37] = v304;
                                                if (((int)(NativeSupport.raw(61136, v303))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v194 = NativeSupport.newString(stack);
                                                    v303 = v194.intern();
                                                    v196 = NewGlobalRef(v303);
                                                    v303 = sub_46EF4360ED20(env, 61136, v196);
                                                }
                                                WJ.h[38] = v303;
                                                if (((int)(NativeSupport.raw(61138, v302))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v198 = NativeSupport.newString(stack);
                                                    v302 = v198.intern();
                                                    v200 = NewGlobalRef(v302);
                                                    v302 = sub_46EF4360ED20(env, 61138, v200);
                                                }
                                                WJ.h[39] = v302;
                                                if (((int)(NativeSupport.raw(61140, v301))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v202 = NativeSupport.newString(stack);
                                                    v301 = v202.intern();
                                                    v204 = NewGlobalRef(v301);
                                                    v301 = sub_46EF4360ED20(env, 61140, v204);
                                                }
                                                WJ.h[40] = v301;
                                                if (((int)(NativeSupport.raw(61141, v300))) != 0) {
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
                                                    v206 = NativeSupport.newString(stack);
                                                    v300 = v206.intern();
                                                    v208 = NewGlobalRef(v300);
                                                    v300 = sub_46EF4360ED20(env, 61141, v208);
                                                }
                                                WJ.h[41] = v300;
                                                if (((int)(NativeSupport.raw(61142, v299))) != 0) {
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
                                                    v210 = NativeSupport.newString(stack);
                                                    v299 = v210.intern();
                                                    v212 = NewGlobalRef(v299);
                                                    v299 = sub_46EF4360ED20(env, 61142, v212);
                                                }
                                                WJ.h[42] = v299;
                                                if (((int)(NativeSupport.raw(61143, v298))) != 0) {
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
                                                    v214 = NativeSupport.newString(stack);
                                                    v298 = v214.intern();
                                                    v216 = NewGlobalRef(v298);
                                                    v298 = sub_46EF4360ED20(env, 61143, v216);
                                                }
                                                WJ.h[43] = v298;
                                                if (((int)(NativeSupport.raw(61145, v297))) != 0) {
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
                                                    v218 = NativeSupport.newString(&0x16004B0078005A);
                                                    v297 = v218.intern();
                                                    v220 = NewGlobalRef(v297);
                                                    v297 = sub_46EF4360ED20(env, 61145, v220);
                                                }
                                                WJ.h[44] = v297;
                                                if (((int)(NativeSupport.raw(61147, v296))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(stack);
                                                    v296 = v222.intern();
                                                    v224 = NewGlobalRef(v296);
                                                    v296 = sub_46EF4360ED20(env, 61147, v224);
                                                }
                                                WJ.h[45] = v296;
                                                if (((int)(NativeSupport.raw(61148, v295))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v226 = NativeSupport.newString(stack);
                                                    v295 = v226.intern();
                                                    v228 = NewGlobalRef(v295);
                                                    v295 = sub_46EF4360ED20(env, 61148, v228);
                                                }
                                                WJ.h[46] = v295;
                                                if (((int)(NativeSupport.raw(61150, v294))) != 0) {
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
                                                    v230 = NativeSupport.newString(stack);
                                                    v294 = v230.intern();
                                                    v232 = NewGlobalRef(v294);
                                                    v294 = sub_46EF4360ED20(env, 61150, v232);
                                                }
                                                WJ.h[47] = v294;
                                                if (((int)(NativeSupport.raw(61151, v293))) != 0) {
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
                                                    v234 = NativeSupport.newString(stack);
                                                    v293 = v234.intern();
                                                    v236 = NewGlobalRef(v293);
                                                    v293 = sub_46EF4360ED20(env, 61151, v236);
                                                }
                                                WJ.h[48] = v293;
                                                if (((int)(NativeSupport.raw(61153, v292))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v238 = NativeSupport.newString(stack);
                                                    v292 = v238.intern();
                                                    v240 = NewGlobalRef(v292);
                                                    v292 = sub_46EF4360ED20(env, 61153, v240);
                                                }
                                                WJ.h[49] = v292;
                                                if (((int)(NativeSupport.raw(61154, v291))) != 0) {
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
                                                    v242 = NativeSupport.newString(stack);
                                                    v291 = v242.intern();
                                                    v244 = NewGlobalRef(v291);
                                                    v291 = sub_46EF4360ED20(env, 61154, v244);
                                                }
                                                WJ.h[50] = v291;
                                                if (((int)(NativeSupport.raw(61155, v290))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v246 = NativeSupport.newString(stack);
                                                    v290 = v246.intern();
                                                    v248 = NewGlobalRef(v290);
                                                    v290 = sub_46EF4360ED20(env, 61155, v248);
                                                }
                                                WJ.h[51] = v290;
                                                if (((int)(NativeSupport.raw(61156, v289))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v250 = NativeSupport.newString(stack);
                                                    v289 = v250.intern();
                                                    v252 = NewGlobalRef(v289);
                                                    v289 = sub_46EF4360ED20(env, 61156, v252);
                                                }
                                                WJ.h[52] = v289;
                                                if (((int)(NativeSupport.raw(61157, v288))) != 0) {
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
                                                    v254 = NativeSupport.newString(stack);
                                                    v288 = v254.intern();
                                                    v256 = NewGlobalRef(v288);
                                                    v288 = sub_46EF4360ED20(env, 61157, v256);
                                                }
                                                WJ.h[53] = v288;
                                                if (((int)(NativeSupport.raw(61158, v287))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v258 = NativeSupport.newString(stack);
                                                    v287 = v258.intern();
                                                    v260 = NewGlobalRef(v287);
                                                    v287 = sub_46EF4360ED20(env, 61158, v260);
                                                }
                                                WJ.h[54] = v287;
                                                if (((int)(NativeSupport.raw(61159, v286))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v262 = NativeSupport.newString(stack);
                                                    v286 = v262.intern();
                                                    v264 = NewGlobalRef(v286);
                                                    v286 = sub_46EF4360ED20(env, 61159, v264);
                                                }
                                                WJ.h[55] = v286;
                                                if (((int)(NativeSupport.raw(61160, v285))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v266 = NativeSupport.newString(stack);
                                                    v285 = v266.intern();
                                                    v268 = NewGlobalRef(v285);
                                                    v285 = sub_46EF4360ED20(env, 61160, v268);
                                                }
                                                WJ.h[56] = v285;
                                                if (((int)(NativeSupport.raw(61161, v284))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v270 = NativeSupport.newString(stack);
                                                    v284 = v270.intern();
                                                    v272 = NewGlobalRef(v284);
                                                    v284 = sub_46EF4360ED20(env, 61161, v272);
                                                }
                                                WJ.h[57] = v284;
                                                if (((int)(NativeSupport.raw(61162, v283))) != 0) {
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
                                                    v274 = NativeSupport.newString(stack);
                                                    v283 = v274.intern();
                                                    v276 = NewGlobalRef(v283);
                                                    v283 = sub_46EF4360ED20(env, 61162, v276);
                                                }
                                                WJ.h[58] = v283;
                                                if (((int)(NativeSupport.raw(61163, v282))) != 0) {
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
                                                    v278 = NativeSupport.newString(stack);
                                                    v282 = v278.intern();
                                                    v280 = NewGlobalRef(v282);
                                                    v282 = sub_46EF4360ED20(env, 61163, v280);
                                                }
                                                WJ.h[59] = v282;
                                                return;
                                            }
        }
                                        // label LABEL_172:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(stack);
                                    v334 = v60.intern();
                                    v62 = NewGlobalRef(v334);
                                    v334 = sub_46EF4360ED20(env, 61081, v62);
                                    if (WJ.i != 0) {
                                        // goto LABEL_49;
                                    }
                                }
                                // goto LABEL_172;
                            }
                        }
                        // goto LABEL_172;
                    }
                }
                // goto LABEL_172;
            }
        }
        // goto LABEL_172;
    }

    // native EA: 0x46ef42287690  ((JJ)Ljava/lang/Class;)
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

        v53 = WJ.a(arg0);
        v54 = v53;
        if (WJ.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= WJ.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((WJ.h[0] == 0) || (v15 = WJ.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((WJ.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (WJ.class == 0) {
            // goto LABEL_41;
        }
        if (WJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (WJ.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, WJ.class, WJ.i);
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
        if (WJ.class == 0) {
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
        if (WJ.class == 0) {
            // goto LABEL_41;
        }
        if (WJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, WJ.class, WJ.h);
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

    // native EA: 0x46ef42287e70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef422882f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (WJ.class == 0) {
            // goto LABEL_4;
        }
        if (WJ.a == 0) {
            // goto LABEL_4;
        }
        v30 = WJ.a(arg0);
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
                if (WJ.class == 0) {
                    // goto LABEL_4;
                }
                if (WJ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = WJ.b(v30);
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

    // native EA: 0x46ef422886d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (WJ.class == 0) {
            // goto LABEL_4;
        }
        if (WJ.a == 0) {
            // goto LABEL_4;
        }
        v150 = WJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WJ.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (WJ.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= WJ.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (WJ.h[0] != 0) {
            v16 = WJ.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (WJ.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (WJ.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < WJ.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (WJ.i[0] != 0) {
                        v150 = WJ.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (WJ.i[0] != 0) {
                            v150 = WJ.i[0].substring(v151);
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
                            if (WJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = WJ.b(v150);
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
                            if (WJ.i[0] != 0) {
                                v150 = WJ.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (WJ.i[0] != 0) {
                                    v150 = WJ.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (WJ.i[0] != 0) {
                                        v150 = WJ.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = WJ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (WJ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = WJ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (WJ.h == 0) {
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
                                                if (WJ.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                WJ.h[(int)v151] = v124;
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
                                                        if (WJ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (WJ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = WJ.b(v150);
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
                                            if (WJ.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WJ.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(61137, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 61137, v94);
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
                                                if (((int)(NativeSupport.raw(61139, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 61139, v148);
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
                                            if (WJ.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WJ.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = WJ.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (WJ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (WJ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = WJ.b(&0x61A05629F2CB4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = WJ.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (WJ.class == 0) {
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
        v108 = WJ.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (WJ.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = WJ.h[0].getKey();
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

    // native EA: 0x46ef4228a6b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4228ae30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (WJ.class == 0) {
            // goto LABEL_4;
        }
        if (WJ.a == 0) {
            // goto LABEL_4;
        }
        v37 = WJ.a(arg0);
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
                if (WJ.class == 0) {
                    // goto LABEL_4;
                }
                if (WJ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = WJ.b(v37);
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

    // native EA: 0x46ef4228b290  ((JJ)Ljava/lang/reflect/Method;)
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

        if (WJ.class == 0) {
            // goto LABEL_4;
        }
        if (WJ.a == 0) {
            // goto LABEL_4;
        }
        v315 = WJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WJ.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (WJ.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= WJ.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((WJ.h[0] == 0) || (v16 = WJ.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = WJ.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (WJ.h[0] != 0) {
                v315 = WJ.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (WJ.class == 0) {
            // goto LABEL_4;
        }
        if (WJ.b == 0) {
            // goto LABEL_4;
        }
        v315 = WJ.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (WJ.class == 0) {
                    // goto LABEL_4;
                }
                if (WJ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = WJ.b(v315);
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
        if (WJ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (WJ.a == 0) {
                // goto LABEL_4;
            }
            v315 = WJ.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(61144, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 61144, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = WJ.b(&0x61A05629F2CB4);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (WJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = WJ.b(v315);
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
                        if (WJ.h == 0) {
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
                        if (WJ.h == 0) {
                            // goto LABEL_289;
                        }
                        WJ.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(61146, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 61146, v172);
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
                        if (((int)(NativeSupport.raw(61149, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 61149, v197);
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
                        if (WJ.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WJ.h[0].getName();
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
                        if (WJ.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WJ.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(61152, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 61152, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (WJ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (WJ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = WJ.b(&0x61A05629F2CB4);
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
            if (WJ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef4228e7b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 80)) > 0x2A) || (, !(_bittest64(&0x40000020001, (int)(v139 - 80))))) {
            if (((int)v139) != 197) {
                if (WJ.class == 0) {
                    // goto LABEL_19;
                }
                if (WJ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (WJ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, WJ.class, WJ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (WJ.h == 0) {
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
                v139 = NativeSupport.raw(a1, WJ.class, WJ.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (WJ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, WJ.class, WJ.a, arg4);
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
                                    if (v139 == 120) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 71) {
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
        if (WJ.class == 0) {
            // goto LABEL_19;
        }
        if (WJ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, WJ.class, WJ.c, arg4);
        v20 = env;
        if (WJ.h == 0) {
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
        v139 = NativeSupport.raw(a1, WJ.class, WJ.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (WJ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, WJ.class, WJ.a, arg4);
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
                            case 80:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 97:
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
        if (((int)(NativeSupport.raw(61175, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 61175, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(61177, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 61177, v111);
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
        if (((int)(NativeSupport.raw(61178, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 61178, v114);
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

    // native EA: 0x46ef422905c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = WJ.a(arg0);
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

    // native EA: 0x46ef42290c40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WJ.class == 0) {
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
        if (WJ.class == 0) {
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
        if (((int)(NativeSupport.raw(61164, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 61164, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(61165, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 61165, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(61166, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 61166, v79);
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
            super.<init>(v86, WJ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42291df0  (()V)
    // lift confidence: low
    private static void _042d3384f618c7200a7e3d2e1ea19598() {
            long v22;
            long v23;
            long v28;
            long v32;
            int v37;
            long v40;
            long v42;
            long v43;
            long v45;
            int v47;
            int v50;
            long v57;
            long v62;
            long v63;
            int v74;
            long v75;
            long v77;
            long v78;
            long v80;
            long v88;
            long v93;
            long v94;
            long v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v112;
            int v113;
            int v114;
            long v120;
            int v123;
            long v131;
            long v136;
            long v138;
            long v139;
            long v141;
            long v152;
            long v153;
            long v155;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            int v176;
            int v184;
            int v189;
            int v191;
            int v193;
            long v195;
            int v196;
            long v198;
            int v199;
            long v201;
            int v202;
            long v204;
            int v205;
            int v207;
            int v211;
            long v212;
            int v213;
            long v214;
            int v215;
            long v216;
            int v217;
            long v218;
            int v219;
            long v220;
            int v221;
            long v222;
            int v223;
            long v224;
            int v225;
            long v226;
            int v231;
            long v238;
            long v243;
            long v245;
            long v247;
            long v248;
            long v250;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            int v271;
            int v275;
            long v284;
            long v290;
            long v292;
            long v299;
            long v308;
            long v315;
            long v317;
            long v323;
            long v325;
            long v329;
            long v333;
            long v337;
            long v343;
            long v345;
            long v352;
            long v361;
            long v368;
            long v370;
            long v376;
            long v378;
            long v382;
            long v386;
            long v390;
            long v396;
            long v398;
            long v405;
            long v414;
            long v421;
            long v423;
            long v429;
            long v431;
            long v435;
            long v439;
            long v443;
            long v449;
            long v451;
            long v458;
            long v467;
            long v474;
            long v476;
            long v482;
            long v484;
            long v488;
            long v492;
            long v496;
            long v513;
            long v514;
            long v515;
            long v516;
            long v519;
            long v533;
            long v534;
            long v535;
            long v539;
            long v540;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v547;
            long v548;
            int v595;
            int v598;
            Object[] v599 = new Object[2];
            Object[] v601 = new Object[2];
            Object[] v603 = new Object[2];
            Object[] v605 = new Object[4];
            Object[] v607 = new Object[4];
            Object[] v608 = new Object[6];
            Object[] v609 = new Object[6];
            Object[] v610 = new Object[25];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v513 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v513 == 0) {
            // goto LABEL_500;
        }
        v513 = v513.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Eg == 0) {
            // goto LABEL_4;
        }
        v513 = odd.Eg(v513);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WJ.class == 0) {
            // goto LABEL_4;
        }
        if (WJ.a == 0) {
            // goto LABEL_4;
        }
        WJ.a = v513;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v513 = 60;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v513 = new Object[(int)v513];
        if (v513 == 0) {
            // goto LABEL_4;
        }
        if (WJ.h == 0) {
            // goto LABEL_4;
        }
        WJ.h = v513;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v513 = 60;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v513 = new String[(int)v513];
        if (v513 == 0) {
            // goto LABEL_4;
        }
        if (WJ.i == 0) {
            // goto LABEL_4;
        }
        WJ.i = v513;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WJ.a == 0) {
            // goto LABEL_4;
        }
        WJ.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WJ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v22 = WJ.a ^ 0x27D35A637307;
        if (((int)(NativeSupport.raw(61167, v548))) != 0) {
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
            v548 = v40.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v42 = NewGlobalRef(v548);
            v23 = sub_46EF4360ED20(env, 61167, v42);
        }
        v513 = Cipher.getInstance(v23);
        v514 = (int)(((int)(v513 >>> 32)) >>> 32);
        v514 = 2;
        if (((int)(NativeSupport.raw(61168, v547))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v547 = v43.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v45 = NewGlobalRef(v547);
            v28 = sub_46EF4360ED20(env, 61168, v45);
        }
        v515.m256i_i64[0] = v28;
        v515.m256i_i64[0] = SecretKeyFactory.getInstance(v515);
        v515.m256i_i32[2] = 8;
        v32 = new byte[8];
        v515.m256i_i64[1] = v32;
        if (v32 != 0) {
            v515.m256i_i64[2] = v32;
            v515.m256i_i32[6] = 0;
            v533 = HIBYTE(WJ.a);
            v535 = SHIBYTE(WJ.a);
            v516 = (int)(SHIBYTE(WJ.a));
            if ((v515.m256i_i32[6] >= v32.length) || (v515.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v32, v515.m256i_u32[6], 1, v516);
            do {
                v515.m256i_i64[2] = v515.m256i_i64[1];
                v515.m256i_i32[6] = 1;
                v516 = (int)((byte)(((long)(v22 << 8)) >> 56));
                if (v515.m256i_i64[1] == 0) {
                    // goto LABEL_500;
                }
                v50 = v515.m256i_i64[1].length;
                if ((v515.m256i_i32[6] >= v50) || (v515.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v515.m256i_i64[1], v515.m256i_u32[6], 1, v516);
                if (0 >= 0xFF) {
                    v598 = *v515.m256i_i8;
                    *v515.m256i_i8 = v598;
                } else {
                    v47 = 0 + 1;
                }
                v515.m256i_i32[4] = ++v37;
                v515.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v515.m256i_i64[2] = new DESKeySpec();
            if (v515.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v515.m256i_u64[2]) = *(v515.m256i_u64[1]);
            v515.m256i_i64[1] = v515.m256i_i64[3];
            v515.m256i_i64[2] = v515.m256i_i64[3];
            v515.m256i_i64[3] = v515.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v515.m256i_i64[2] == 0) {
                // goto LABEL_500;
            }
            super.<init>(v515.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v515.m256i_i64[0] == 0) {
                // goto LABEL_500;
            }
            v515.m256i_i64[0] = v515.m256i_i64[0].generateSecret(v515.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v57 = new IvParameterSpec();
            v515.m256i_i64[1] = v57;
            if (v57 == 0) {
                // goto LABEL_4;
            }
            v515.m256i_i64[2] = v57;
            v515.m256i_i32[6] = 8;
            v515.m256i_i64[3] = new byte[8];
            if (v515.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v515.m256i_i64[2] == 0) {
                // goto LABEL_500;
            }
            super.<init>(v515.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v513 == 0) {
                // goto LABEL_500;
            }
            v513.init(v514);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(61169, v546))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v75 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v546 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v546);
                v62 = sub_46EF4360ED20(env, 61169, v77);
            }
            v514 = -1;
            if (((int)(NativeSupport.raw(61170, v545))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v78 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v545 = v78.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v80 = NewGlobalRef(v545);
                v63 = sub_46EF4360ED20(env, 61170, v80);
            }
            v515.m256i_i64[0] = v63;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v62 == 0) {
                // goto LABEL_500;
            }
            v514 = v62.getBytes(v515);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v515.m256i_i64[0] = v514;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v513 == 0) {
                // goto LABEL_500;
            }
            v514 = v513.doFinal(v515);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (WJ.class == 0) {
                // goto LABEL_4;
            }
            if (WJ.a == 0) {
                // goto LABEL_4;
            }
            v514 = WJ.a(v514);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v514 == 0) {
                // goto LABEL_500;
            }
            v514 = v514.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v47 == 255) {
            } else {
                v74 = v47 + 1;
            }
            if (WJ.class == 0) {
                // goto LABEL_4;
            }
            if (WJ.b == 0) {
                // goto LABEL_4;
            }
            WJ.b = v514;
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
            v515.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_500;
            }
            super.<init>(v515);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (WJ.class == 0) {
                // goto LABEL_4;
            }
            if (WJ.f == 0) {
                // goto LABEL_4;
            }
            WJ.f = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(61171, v544))) != 0) {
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
                v544 = v94.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v96 = NewGlobalRef(v544);
                v93 = sub_46EF4360ED20(env, 61171, v96);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v513 = Cipher.getInstance(v93);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v514 = (int)(((int)(v513 >>> 32)) >>> 32);
            v514 = 2;
            if (((int)(NativeSupport.raw(61172, v543))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v543 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v543);
                v101 = sub_46EF4360ED20(env, 61172, v104);
            }
            v515.m256i_i64[0] = v101;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v515.m256i_i64[0] = SecretKeyFactory.getInstance(v515);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v515.m256i_i32[2] = 8;
            v108 = new byte[8];
            v515.m256i_i64[1] = v108;
            if (v108 == 0) {
                // goto LABEL_4;
            }
            v515.m256i_i64[2] = v108;
            v515.m256i_i32[6] = 0;
            v516 = __PAIR64__((int)(v533 >>> 32), v535);
            if ((v515.m256i_i32[6] >= v108.length) || (v515.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_501;
            }
            NativeSupport.setByteArrayRegion(v108, v515.m256i_u32[6], 1, v516);
            do {
                v515.m256i_i64[2] = v515.m256i_i64[1];
                v515.m256i_i32[6] = 1;
                v120 = ((long)(v22 << 8)) >> 56;
                v516 = (int)(((int)(v120 >>> 32)) >>> 32);
                v516 = (byte)v120;
                if (v515.m256i_i64[1] == 0) {
                    // goto LABEL_500;
                }
                v123 = v515.m256i_i64[1].length;
                if ((v515.m256i_i32[6] >= v123) || (v515.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v515.m256i_i64[1], v515.m256i_u32[6], 1, v516);
                if (v74 >= 0xFF) {
                    v595 = *v515.m256i_i8;
                    *v515.m256i_i8 = v595;
                } else {
                    ++v114;
                }
                v515.m256i_i32[4] = ++v113;
                v515.m256i_i32[6] = 8;
                v112 = 8 + 8;
            } while (8 != 56);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v515.m256i_i64[2] = new DESKeySpec();
            if (v515.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v515.m256i_u64[2]) = *(v515.m256i_u64[1]);
            v515.m256i_i64[1] = v515.m256i_i64[3];
            v515.m256i_i64[2] = v515.m256i_i64[3];
            v515.m256i_i64[3] = v515.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v515.m256i_i64[2] == 0) {
                // goto LABEL_500;
            }
            super.<init>(v515.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v515.m256i_i64[0] == 0) {
                // goto LABEL_500;
            }
            v515.m256i_i64[0] = v515.m256i_i64[0].generateSecret(v515.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v131 = new IvParameterSpec();
            v515.m256i_i64[1] = v131;
            if (v131 == 0) {
                // goto LABEL_4;
            }
            v515.m256i_i64[2] = v131;
            v515.m256i_i32[6] = 8;
            v515.m256i_i64[3] = new byte[8];
            if (v515.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v515.m256i_i64[2] == 0) {
                // goto LABEL_500;
            }
            super.<init>(v515.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v513 == 0) {
                // goto LABEL_500;
            }
            v513.init(v514);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v513 = 10;
            v136 = new long[10];
            if (v136 == 0) {
                // goto LABEL_4;
            }
            v513 = 0;
            if (((int)(NativeSupport.raw(61173, v542))) != 0) {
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
                v139 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v542 = v139.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v141 = NewGlobalRef(v542);
                v138 = sub_46EF4360ED20(env, 61173, v141);
            }
            v513 = sub_46EF4360F510(env, v138);
            v514 = 0;
            v515.m256i_i32[0] = 8;
            // label LABEL_178:
            v533 = v513;
            v534 = 8;
            if (v138 == 0) {
                // goto LABEL_500;
            }
            v513 = v138.substring(v514);
            if (((int)(NativeSupport.raw(61174, v541))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v153 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v541 = v153.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v155 = NewGlobalRef(v541);
                v152 = sub_46EF4360ED20(env, 61174, v155);
            }
            if (v513 != 0) {
                v513 = v513.getBytes(v152);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v514 = 0;
                v515.m256i_i64[0] = v513;
                v515.m256i_i32[2] = 0;
                if (v513 != 0) {
                    if ((v515.m256i_i32[2] < v513.length) && (v515.m256i_i32[2] >= 0)) {
                        v159 = GetPrimitiveArrayCritical(v513, 0);
                        v515.m256i_i32[0] = *(v159 + v515.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v513, v159, 2);
                        v515.m256i_i64[0] = ((long)v515.m256i_u32[0]) << 56;
                        v515.m256i_i64[1] = v513;
                        v515.m256i_i32[4] = 1;
                        if ((v515.m256i_i32[4] < v513.length) && (v515.m256i_i32[4] >= 0)) {
                            v161 = GetPrimitiveArrayCritical(v513, 0);
                            v515.m256i_i32[2] = *(v161 + v515.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v513, v161, 2);
                            v515.m256i_i64[2] = 2;
                            v515.m256i_i64[0] = ((long)v515.m256i_u8[8]) << 48;
                            v515.m256i_i64[1] = v513;
                            if ((v515.m256i_i32[4] < v513.length) && (v515.m256i_i32[4] >= 0)) {
                                v163 = GetPrimitiveArrayCritical(v513, 0);
                                v515.m256i_i32[2] = *(v163 + v515.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v513, v163, 2);
                                v515.m256i_i64[2] = 3;
                                v515.m256i_i64[0] = ((long)v515.m256i_u8[8]) << 40;
                                v515.m256i_i64[1] = v513;
                                if ((v515.m256i_i32[4] < v513.length) && (v515.m256i_i32[4] >= 0)) {
                                    v165 = GetPrimitiveArrayCritical(v513, 0);
                                    v515.m256i_i32[2] = *(v165 + v515.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v513, v165, 2);
                                    v515.m256i_i64[2] = 4;
                                    v515.m256i_i64[0] = ((long)v515.m256i_u8[8]) << 32;
                                    v515.m256i_i64[1] = v513;
                                    if ((v515.m256i_i32[4] < v513.length) && (v515.m256i_i32[4] >= 0)) {
                                        v167 = GetPrimitiveArrayCritical(v513, 0);
                                        v515.m256i_i32[2] = *(v167 + v515.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v513, v167, 2);
                                        v515.m256i_i64[2] = 5;
                                        v515.m256i_i64[0] = (int)(v515.m256i_i32[2] << 24);
                                        v515.m256i_i64[1] = v513;
                                        if ((v515.m256i_i32[4] < v513.length) && (v515.m256i_i32[4] >= 0)) {
                                            v169 = GetPrimitiveArrayCritical(v513, 0);
                                            v515.m256i_i32[2] = *(v169 + v515.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v513, v169, 2);
                                            v515.m256i_i64[2] = 6;
                                            v515.m256i_i64[0] = v515.m256i_u8[8] << 16;
                                            v515.m256i_i64[1] = v513;
                                            if ((v515.m256i_i32[4] < v513.length) && (v515.m256i_i32[4] >= 0)) {
                                                v171 = GetPrimitiveArrayCritical(v513, 0);
                                                v515.m256i_i32[2] = *(v171 + v515.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v513, v171, 2);
                                                v515.m256i_i64[2] = 7;
                                                v515.m256i_i64[0] = (int)(v515.m256i_i16[4] << 8);
                                                v515.m256i_i64[1] = v513;
                                                if ((v515.m256i_i32[4] < v513.length) && (v515.m256i_i32[4] >= 0)) {
                                                    v173 = GetPrimitiveArrayCritical(v513, 0);
                                                    v515.m256i_i32[2] = *(v173 + v515.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v513, v173, 2);
                                                    v515.m256i_i64[0] = v515.m256i_u8[8];
                                                    v515.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v515.m256i_u64[1]) = *v515.m256i_i8;
                                                    v515.m256i_i64[0] = v515.m256i_i64[2];
                                                    v515.m256i_i32[2] = 8;
                                                    v175 = new byte[8];
                                                    v515.m256i_i64[1] = v175;
                                                    if (v175 != 0) {
                                                        v176 = 0 + 1;
                                                        while (1) {
                                                            v535 = v534;
                                                            v533 = v533;
                                                            v515.m256i_i64[2] = v175;
                                                            v515.m256i_i32[6] = 0;
                                                            v516 = (int)(SHIBYTE(v515.m256i_i64[1]));
                                                            v189 = jni_558(env);
                                                            if (v515.m256i_i32[6] >= v189) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v175, v515.m256i_u32[6], 1, v516);
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v515.m256i_i32[6] = 1;
                                                            v516 = (int)(SBYTE6(v515.m256i_i64[1]));
                                                            v191 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v515.m256i_i64[1], v515.m256i_u32[6], 1, v516);
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v515.m256i_i32[6] = 2;
                                                            v516 = (int)(SBYTE5(v515.m256i_i64[1]));
                                                            v193 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v193) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v515.m256i_i64[1], v515.m256i_u32[6], 1, v516);
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v515.m256i_i32[6] = 3;
                                                            v195 = (int)(v515.m256i_i64[1] >>> 32);
                                                            v195 = SBYTE4(v515.m256i_i64[1]);
                                                            v196 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v196) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v515.m256i_i64[1], v515.m256i_u32[6], 1, v195);
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v515.m256i_i32[6] = 4;
                                                            v198 = v515.m256i_i64[1] >> 24;
                                                            v198 = SBYTE3(v515.m256i_i64[1]);
                                                            v199 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v199) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v515.m256i_i64[1], v515.m256i_u32[6], 1, v198);
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v515.m256i_i32[6] = 5;
                                                            v201 = v515.m256i_i64[1] >> 16;
                                                            v201 = SBYTE2(v515.m256i_i64[1]);
                                                            v202 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v202) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v515.m256i_i64[1], v515.m256i_u32[6], 1, v201);
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v515.m256i_i32[6] = 6;
                                                            v204 = v515.m256i_i64[1] >> 8;
                                                            v204 = SBYTE1(v515.m256i_i64[1]);
                                                            v205 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v205) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v515.m256i_i64[1], v515.m256i_u32[6], 1, v204);
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v515.m256i_i32[6] = 7;
                                                            v516 = (int)(((int)(v515.m256i_i64[1] >>> 32)) >>> 32);
                                                            v516 = (byte)v515.m256i_i64[1];
                                                            v207 = v515.m256i_i64[1].length;
                                                            if ((v515.m256i_i32[6] >= v207) || (v515.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v515.m256i_i64[1], v515.m256i_u32[6], 1, v516);
                                                            v515.m256i_i64[1] = v513;
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v515.m256i_i64[1] == 0) {
                                                                // goto LABEL_500;
                                                            }
                                                            v515.m256i_i64[1] = v515.m256i_i64[1].doFinal(v515.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v515.m256i_i32[4] = 0;
                                                            if (v515.m256i_i64[1] == 0) {
                                                                // goto LABEL_500;
                                                            }
                                                            v211 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[4] >= v211) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v212 = GetPrimitiveArrayCritical(v515.m256i_i64[1], 0);
                                                            v515.m256i_i32[2] = *(v212 + v515.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v515.m256i_i64[1], v212, 2);
                                                            v515.m256i_i64[1] = ((long)v515.m256i_u32[2]) << 56;
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v515.m256i_i32[6] = 1;
                                                            v213 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v213) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v214 = GetPrimitiveArrayCritical(v515.m256i_i64[1], 0);
                                                            v515.m256i_i32[4] = *(v214 + v515.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v515.m256i_i64[1], v214, 2);
                                                            v515.m256i_i64[3] = 2;
                                                            v515.m256i_i64[1] = ((long)v515.m256i_u8[16]) << 48;
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v215 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v215) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v216 = GetPrimitiveArrayCritical(v515.m256i_i64[1], 0);
                                                            v515.m256i_i32[4] = *(v216 + v515.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v515.m256i_i64[1], v216, 2);
                                                            v515.m256i_i64[3] = 3;
                                                            v515.m256i_i64[1] = ((long)v515.m256i_u8[16]) << 40;
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v217 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v217) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v218 = GetPrimitiveArrayCritical(v515.m256i_i64[1], 0);
                                                            v515.m256i_i32[4] = *(v218 + v515.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v515.m256i_i64[1], v218, 2);
                                                            v515.m256i_i64[3] = 4;
                                                            v515.m256i_i64[1] = ((long)v515.m256i_u8[16]) << 32;
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v219 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v219) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v220 = GetPrimitiveArrayCritical(v515.m256i_i64[1], 0);
                                                            v515.m256i_i32[4] = *(v220 + v515.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v515.m256i_i64[1], v220, 2);
                                                            v515.m256i_i64[3] = 5;
                                                            v515.m256i_i64[1] = (int)(v515.m256i_i32[4] << 24);
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v221 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v221) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v222 = GetPrimitiveArrayCritical(v515.m256i_i64[1], 0);
                                                            v515.m256i_i32[4] = *(v222 + v515.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v515.m256i_i64[1], v222, 2);
                                                            v515.m256i_i64[3] = 6;
                                                            v515.m256i_i64[1] = v515.m256i_u8[16] << 16;
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v223 = v515.m256i_i64[1].length;
                                                            if (v515.m256i_i32[6] >= v223) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v224 = GetPrimitiveArrayCritical(v515.m256i_i64[1], 0);
                                                            v515.m256i_i32[4] = *(v224 + v515.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v515.m256i_i64[1], v224, 2);
                                                            v515.m256i_i64[3] = 7;
                                                            v515.m256i_i64[1] = (int)(v515.m256i_i16[8] << 8);
                                                            v515.m256i_i64[2] = v515.m256i_i64[1];
                                                            v225 = v515.m256i_i64[1].length;
                                                            if ((v515.m256i_i32[6] >= v225) || (v515.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v226 = GetPrimitiveArrayCritical(v515.m256i_i64[1], 0);
                                                            v515.m256i_i32[4] = *(v226 + v515.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v515.m256i_i64[1], v226, 2);
                                                            v515.m256i_i64[3] = 255;
                                                            v515.m256i_i64[1] = v515.m256i_u8[16];
                                                            *(v515.m256i_u64[1]) = *v515.m256i_i8;
                                                            v515.m256i_i64[0] = v515.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v231 = 0 + 1;
                                                            }
                                                            if (v515.m256i_i32[2] != 0) {
                                                                if (v136 == 0) {
                                                                    // goto LABEL_500;
                                                                }
                                                                if ((((int)v514) >= v136.length) || (((int)v514) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v136, (int)v514, 1, v515.m256i_i64[0]);
                                                                v513 = v535;
                                                                v514 = v533;
                                                                if (((int)v535) < ((int)v533)) {
                                                                    if (v231 == 255) {
                                                                    } else {
                                                                        v271 = v231 + 1;
                                                                    }
                                                                    v514 = v535;
                                                                    v275 = v535 + 8;
                                                                    v515.m256i_i32[0] = v535 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(61176, v540))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v243 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v540 = v243.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v245 = NewGlobalRef(v540);
                                                                    v238 = sub_46EF4360ED20(env, 61176, v245);
                                                                }
                                                                v513 = sub_46EF4360F510(env, v238);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v513 == 0) {
                                                                    // goto LABEL_500;
                                                                }
                                                                if ((((int)v238) >= v513.length) || (((int)v238) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v136, (int)v238, 1, v515.m256i_i64[0]);
                                                                v513 = v535;
                                                                v514 = v533;
                                                                if (((int)v535) >= ((int)v533)) {
                                                                    WJ.d = v136;
                                                                    v284 = new ConcurrentHashMap();
                                                                    if (v284 != 0) {
                                                                        if (v284 == 0) {
                                                                            // goto LABEL_500;
                                                                        }
                                                                        super.<init>();
                                                                        WJ.e = v284;
                                                                        v513 = 2849;
                                                                        v515.m256i_i64[0] = 0x1D8EE89565CC18B5;
                                                                        v514 = WJ.a ^ 0x1D8ECF463FAF6BB2;
                                                                        if (((int)(NativeSupport.raw(61180, v519))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v290 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v292 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v292[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v292[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v292[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v299 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v290.findStatic();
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
                                                                            v308 = new Class[2];
                                                                            v308[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v308[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v315 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v317 = new Object[3];
                                                                            v317[0] = v290;
                                                                            v317[1] = "y";
                                                                            v317[2] = v315;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v519 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v519 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323 = NewGlobalRef(v519);
                                                                            v519 = sub_46EF4360ED20(env, 61180, v323);
                                                                        }
                                                                        v325 = new Object[2];
                                                                        v329 = Integer.valueOf();
                                                                        v325[0] = v329;
                                                                        v333 = Long.valueOf();
                                                                        v325[1] = v333;
                                                                        v337 = InternalUtil.invokeSpread();
                                                                        v513 = v337.intValue();
                                                                        WJ.G = (int)v513;
                                                                        v513 = 812;
                                                                        v515.m256i_i64[0] = 0x3E60EA70520F90BE;
                                                                        v514 = WJ.a ^ 0x3E60CDA3086CE3B9;
                                                                        if (((int)(NativeSupport.raw(61182, v519))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v343 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v345 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v345[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v345[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v345[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v352 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v343.findStatic();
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
                                                                            v361 = new Class[2];
                                                                            v361[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v361[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v368 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v370 = new Object[3];
                                                                            v370[0] = v343;
                                                                            v370[1] = "y";
                                                                            v370[2] = v368;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v519 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v519 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v376 = NewGlobalRef(v519);
                                                                            v519 = sub_46EF4360ED20(env, 61182, v376);
                                                                        }
                                                                        v378 = new Object[2];
                                                                        v382 = Integer.valueOf();
                                                                        v378[0] = v382;
                                                                        v386 = Long.valueOf();
                                                                        v378[1] = v386;
                                                                        v390 = InternalUtil.invokeSpread();
                                                                        v513 = v390.intValue();
                                                                        WJ.c = (int)v513;
                                                                        v513 = 17641;
                                                                        v515.m256i_i64[0] = 0x60E35C83E5C2577F;
                                                                        v514 = WJ.a ^ 0x60E37B50BFA12478;
                                                                        if (((int)(NativeSupport.raw(61184, v519))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v396 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v398 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v398[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v398[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v398[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v405 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v396.findStatic();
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
                                                                            v414 = new Class[2];
                                                                            v414[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v414[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v421 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v423 = new Object[3];
                                                                            v423[0] = v396;
                                                                            v423[1] = "y";
                                                                            v423[2] = v421;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v519 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v519 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v429 = NewGlobalRef(v519);
                                                                            v519 = sub_46EF4360ED20(env, 61184, v429);
                                                                        }
                                                                        v431 = new Object[2];
                                                                        v435 = Integer.valueOf();
                                                                        v431[0] = v435;
                                                                        v439 = Long.valueOf();
                                                                        v431[1] = v439;
                                                                        v443 = InternalUtil.invokeSpread();
                                                                        v513 = v443.intValue();
                                                                        WJ.g = (int)v513;
                                                                        v513 = 5354;
                                                                        v515.m256i_i64[0] = 0x36624BD63D0C877B;
                                                                        v514 = WJ.a ^ 0x36626C05676FF47C;
                                                                        if (((int)(NativeSupport.raw(61185, v519))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v449 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v451 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v451[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v451[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v451[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v458 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v449.findStatic();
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
                                                                            v467 = new Class[2];
                                                                            v467[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v467[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v474 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v476 = new Object[3];
                                                                            v476[0] = v449;
                                                                            v476[1] = "y";
                                                                            v476[2] = v474;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v519 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v519 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v482 = NewGlobalRef(v519);
                                                                            v519 = sub_46EF4360ED20(env, 61185, v482);
                                                                        }
                                                                        v484 = new Object[2];
                                                                        v488 = Integer.valueOf();
                                                                        v484[0] = v488;
                                                                        v492 = Long.valueOf();
                                                                        v484[1] = v492;
                                                                        v496 = InternalUtil.invokeSpread();
                                                                        v513 = v496.intValue();
                                                                        WJ.u = (int)v513;
                                                                        v513 = 2;
                                                                        v514 = jw.values();
                                                                        if (v514 == 0) {
                                                                            // goto LABEL_500;
                                                                        }
                                                                        v514 = jni_558(env);
                                                                        v513 = v514 + v513;
                                                                        WJ.K = (int)v513;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v231 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v231;
                                                            }
                                                            // label LABEL_269:
                                                            v534 = 0;
                                                            v533 = v533;
                                                            v514 = v535;
                                                            v184 = v535 + 8;
                                                            v515.m256i_i32[0] = v184;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v138 == 0) {
                                                                // goto LABEL_500;
                                                            }
                                                            v513 = v138.substring(v514);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(61179, v539))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v248 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v539 = v248.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v250 = NewGlobalRef(v539);
                                                                v247 = sub_46EF4360ED20(env, 61179, v250);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v513 == 0) {
                                                                // goto LABEL_500;
                                                            }
                                                            v513 = v513.getBytes(v247);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v514 = v176;
                                                            v515.m256i_i64[0] = v513;
                                                            v515.m256i_i32[2] = 0;
                                                            if (v513 == 0) {
                                                                // goto LABEL_500;
                                                            }
                                                            if (v515.m256i_i32[2] >= v513.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v513, 0);
                                                            v515.m256i_i32[0] = *(v253 + v515.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v513, v253, 2);
                                                            v515.m256i_i64[0] = ((long)v515.m256i_u32[0]) << 56;
                                                            v515.m256i_i64[1] = v513;
                                                            v515.m256i_i32[4] = 1;
                                                            if (v515.m256i_i32[4] >= v513.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v513, 0);
                                                            v515.m256i_i32[2] = *(v255 + v515.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v513, v255, 2);
                                                            v515.m256i_i64[2] = 2;
                                                            v515.m256i_i64[0] = ((long)v515.m256i_u8[8]) << 48;
                                                            v515.m256i_i64[1] = v513;
                                                            if (v515.m256i_i32[4] >= v513.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v513, 0);
                                                            v515.m256i_i32[2] = *(v257 + v515.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v513, v257, 2);
                                                            v515.m256i_i64[2] = 3;
                                                            v515.m256i_i64[0] = ((long)v515.m256i_u8[8]) << 40;
                                                            v515.m256i_i64[1] = v513;
                                                            if (v515.m256i_i32[4] >= v513.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v513, 0);
                                                            v515.m256i_i32[2] = *(v259 + v515.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v513, v259, 2);
                                                            v515.m256i_i64[2] = 4;
                                                            v515.m256i_i64[0] = ((long)v515.m256i_u8[8]) << 32;
                                                            v515.m256i_i64[1] = v513;
                                                            if (v515.m256i_i32[4] >= v513.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v513, 0);
                                                            v515.m256i_i32[2] = *(v261 + v515.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v513, v261, 2);
                                                            v515.m256i_i64[2] = 5;
                                                            v515.m256i_i64[0] = (int)(v515.m256i_i32[2] << 24);
                                                            v515.m256i_i64[1] = v513;
                                                            if (v515.m256i_i32[4] >= v513.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v513, 0);
                                                            v515.m256i_i32[2] = *(v263 + v515.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v513, v263, 2);
                                                            v515.m256i_i64[2] = 6;
                                                            v515.m256i_i64[0] = v515.m256i_u8[8] << 16;
                                                            v515.m256i_i64[1] = v513;
                                                            if (v515.m256i_i32[4] >= v513.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v515.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v513, 0);
                                                            v515.m256i_i32[2] = *(v265 + v515.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v513, v265, 2);
                                                            v515.m256i_i64[2] = 7;
                                                            v515.m256i_i64[0] = (int)(v515.m256i_i16[4] << 8);
                                                            v515.m256i_i64[1] = v513;
                                                            if ((v515.m256i_i32[4] >= v513.length) || (v515.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v267 = GetPrimitiveArrayCritical(v513, 0);
                                                            v515.m256i_i32[2] = *(v267 + v515.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v513, v267, 2);
                                                            *v515.m256i_i8 = v515.m256i_u8[8] | ((int)v515.m256i_u64[0]);
                                                            *(v515.m256i_u64[1]) = *v515.m256i_i8;
                                                            v515.m256i_i64[0] = v515.m256i_i64[2];
                                                            v515.m256i_i32[2] = 8;
                                                            v515.m256i_i64[1] = new byte[8];
                                                            v176 = v176 + 1;
                                                            if (v515.m256i_i64[1] == 0) {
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
            // label LABEL_500:
            // label LABEL_501:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
