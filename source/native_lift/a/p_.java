package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/p_
public class p_ {

    public static int T; // I
    public static int E; // I
    public static int Z; // I
    public static int q; // I
    public static int I; // I
    public static int C; // I
    public static int vC; // I
    public static int r; // I
    public static int vc; // I
    public static int v7; // I
    public static int X; // I
    public static int vV; // I
    public static int v3; // I
    public static int h; // I
    public static int vF; // I
    public static int vh; // I
    public static int b; // I
    public static int m; // I
    public static int vw; // I
    public static int S; // I
    public static int o; // I
    public static int l; // I
    public static int t; // I
    public static int f; // I
    public static int g; // I
    public static int z; // I
    public static int vD; // I
    public static int v; // I
    public static int V; // I
    public static int v1; // I
    public static int vr; // I
    public static int O; // I
    public static int M; // I
    public static int G; // I
    public static int n; // I
    public static int v9; // I
    public static int U; // I
    public static int j; // I
    public static int s; // I
    public static int vq; // I
    public static int Y; // I
    public static int vo; // I
    public static int x; // I
    public static int W; // I
    public static int vm; // I
    public static int J; // I
    public static int d; // I
    public static int vp; // I
    public static int e; // I
    public static int vn; // I
    public static int y; // I
    public static int A; // I
    public static int v5; // I
    public static int vS; // I
    public static int va; // I
    public static int vk; // I
    public static int vW; // I
    public static int w; // I
    public static int c; // I
    public static int v4; // I
    public static int Q; // I
    public static int a; // I
    public static int L; // I
    public static int R; // I
    public static int K; // I
    public static int vi; // I
    public static int k; // I
    public static int ve; // I
    public static int p; // I
    private static int D; // I
    private static int vG; // I
    private static int N; // I
    private static int B; // I
    private static int H; // I
    private static int F; // I
    private static p_ u; // La/p_;
    private AtomicLong P; // Ljava/util/concurrent/atomic/AtomicLong;
    private Map i; // Ljava/util/Map;
    private Map vy; // Ljava/util/Map;
    private static long ab; // J
    private static String[] bb; // [Ljava/lang/String;
    private static ConcurrentMap cb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map db; // Ljava/util/Map;
    private static Object[] eb; // [Ljava/lang/Object;
    private static String[] fb; // [Ljava/lang/String;

    public p_(short arg0, long arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f389ed0  (()La/p_;)
    // lift confidence: high
    public static p_ r() {
            return p_.u;
    }

    // native EA: 0x46ef3f389f70  ((ILa/yH;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture K(int arg0, yH arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v32;
            long v45;
            long v46;
            long v47;
            long v52;
            long v56;
            long v57;
            long v60;
            long v66;
            long v76;
            long v83;
            long v85;
            long v91;
            long v93;
            long v96;
            long v97;
            long v101;
            int v103;
            long v112;
            long v114;
            long v116;
            long v118;
            long v119;
            long v122;
            long v126;
            long v128;
            long v132;
            long v136;
            long v137;
            long v141;
            long v143;
            long v145;
            long v151;
            long v153;
            long v156;
            long v164;
            long v171;
            long v177;
            long v180;
            long v182;
            long v188;
            long v193;
            long v196;
            long v199;
            long v203;
            long v205;
            long v206;
            long v210;
            long v214;
            long v218;
            long v219;
            long v221;
            byte v222;
            long v227;
            long v228;
            long v230;
            long v232;
            long v239;
            long v244;
            long v253;
            long v255;
            long v261;
            long v263;
            long v268;
            long v269;
            long v273;
            long v274;
            long v277;
            long v283;
            long v284;
            Object[] v285 = new Object[7];
            long v286;

        v12 = p_.ab ^ 0x7859C6BD4DE5;
        if (((int)(NativeSupport.raw(22786, v283))) == 0) {
            v153 = Object.lookup();
            v156 = new Class[3];
            v156[0] = MethodHandles.Lookup.class;
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v164 = MethodType.methodType();
            v153.findStatic();
            v171 = new Class[2];
            v177 = GetStaticObjectField(Long.class);
            v171[0] = v177;
            v171[1] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v153;
            v182[1] = "k";
            v182[2] = v180;
            v283 = InternalUtil.invokeMethodHandle();
            v283 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v283);
            v283 = sub_46EF4360ED20(a1, 22786, v188);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v284 = v24.intValue();
        if (self.P == 0) {
            // goto LABEL_268;
        }
        v28 = self.P.getAndIncrement();
        v32 = new CompletableFuture();
        if (v32 == 0) {
            return null;
        }
        if (v32 == 0) {
            // goto LABEL_268;
        }
        super.<init>();
        v284 = v284;
        if (self.i == 0) {
            // goto LABEL_268;
        }
        if (arg1 == 0) {
            // goto LABEL_268;
        }
        return null;
        v45 = Long.valueOf(p_.ab ^ 0x465232E8E63A);
        // [invalid target] p_.ab ^ 0x465232E8E63A[0] = /*value unresolved*/ null;
        v46 = arg1.Q();
        v47 = arg1.Q();
        if ((arg1.Q()) == 0) {
            // goto LABEL_268;
        }
        v47[0] = /*value unresolved*/ null;
        v52 = Integer.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_268;
        }
        arg0[0] = /*value unresolved*/ null;
        v56 = env;
        v57 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v28[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(22787, v283))) == 0) {
            v286 = Object.lookup();
            return null;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v66 = MethodType.methodType();
            v286 = v286.findStatic();
            v76 = new Class[3];
            v76[0] = Object.class;
            v76[1] = Long.TYPE;
            v76[2] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v286;
            v85[1] = "k";
            v85[2] = v83;
            v283 = InternalUtil.invokeMethodHandle();
            v283 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v283);
            v283 = sub_46EF4360ED20(a1, 22787, v91);
        }
        v93 = new Object[3];
        v93[0] = v28;
        v96 = Long.valueOf();
        v93[1] = v96;
        v97 = Long.valueOf();
        v93[2] = v97;
        v101 = InternalUtil.invokeSpread();
        v103 = v101.intValue();
        if (((int)v284) != 0) {
            // goto LABEL_116;
        }
        if (((int)(v101.intValue())) != 0) {
            if (self.i == 0) {
                // goto LABEL_268;
            }
            v284 = self.i.remove(Long.valueOf(v28));
            // label LABEL_116:
            v284 = v103;
            if (v103 != 3) {
                v193 = new IllegalArgumentException();
                if (v193 == 0) {
                    return null;
                }
                if (v193 != 0) {
                    super.<init>(0);
                    // label LABEL_267:
                    v274 = env;
                    // label LABEL_272:
                    NativeSupport.raw(a1, v193);
                    return null;
                }
                // label LABEL_268:
                return null;
            }
            v112 = env;
            if (Pl.class == 0) {
                v196 = NativeSupport.raw(a1);
                // goto LABEL_219;
            }
            v114 = NativeSupport.raw(a1, Pl.class);
            if (v114 != 0) {
                if (((int)(NativeSupport.raw(22790, v283))) != 0) {
                    // label LABEL_194:
                    v205 = env;
                    if (Object.class == 0) {
                        v219 = NativeSupport.raw(a1);
                        // goto LABEL_210;
                    }
                    v206 = NativeSupport.raw(a1, 2, Object.class, 0);
                    v210 = Integer.valueOf();
                    v206[0] = v210;
                    v214 = Long.valueOf();
                    v206[1] = v214;
                    v218 = InternalUtil.invokeSpread();
                    if (v114 != 0) {
                        super.<init>(v218);
                        Throw(v114);
                    } else {
                        v227 = env;
                        if (NullPointerException.class == 0) {
                            v228 = NativeSupport.raw(a1);
                            // label LABEL_224:
                            v199 = env;
                            // goto LABEL_226;
                            // label LABEL_270:
                            NativeSupport.raw(a1);
                            // goto LABEL_271;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v228 = NativeSupport.exceptionOccurred();
                    // goto LABEL_224;
                    v196 = NativeSupport.exceptionOccurred();
                    // label LABEL_219:
                    v199 = env;
                    // goto LABEL_270;
                    v219 = NativeSupport.exceptionOccurred();
                    // label LABEL_210:
                    v221 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_271;
                    }
                    v222 = NativeSupport.raw(a1, v219, Pl.class);
                    // label LABEL_227:
                    if (v222 != 0) {
                        if (((int)(NativeSupport.raw(22791, v283))) == 0) {
                            v230 = Object.lookup();
                            return null;
                            v232 = new Class[3];
                            v232[0] = MethodHandles.Lookup.class;
                            v232[1] = String.class;
                            v232[2] = MethodType.class;
                            v239 = MethodType.methodType();
                            return null;
                            v230.findStatic();
                            return null;
                            v244 = new Class[3];
                            v244[0] = Object.class;
                            v244[1] = Long.TYPE;
                            v244[2] = Long.TYPE;
                            v253 = MethodType.methodType();
                            v255 = new Object[3];
                            v255[0] = v230;
                            v255[1] = "k";
                            v255[2] = v253;
                            v283 = InternalUtil.invokeMethodHandle();
                            v283 = InternalUtil.spreadOf();
                            v261 = NewGlobalRef(v283);
                            v283 = sub_46EF4360ED20(a1, 22791, v261);
                        }
                        v263 = new Object[3];
                        v263[0] = v219;
                        v268 = Long.valueOf();
                        v263[1] = v268;
                        v269 = Long.valueOf();
                        v263[2] = v269;
                        v273 = InternalUtil.invokeSpread();
                        if (v273 != 0) {
                            // goto LABEL_267;
                        }
                        // goto LABEL_268;
                    }
                    // label LABEL_271:
                    v274 = env;
                    // goto LABEL_272;
                }
                if (Object.class == 0) {
                    // goto LABEL_148;
                }
                if (lookup == 0) {
                    // goto LABEL_148;
                }
                v116 = Object.lookup();
                // goto LABEL_148;
                v118 = env;
                if (Class.class == 0) {
                    // goto LABEL_191;
                }
                v119 = NativeSupport.raw(a1, 3, Class.class, 0);
                v118 = env;
                // label LABEL_191:
                v151 = NativeSupport.raw(a1);
                // goto LABEL_192;
                NativeSupport.raw(a1, v119, 2, v122);
                v126 = Object.methodType();
                v128 = env;
                if (self.findStatic == 0) {
                    v151 = NativeSupport.raw(a1);
                    // goto LABEL_192;
                }
                v277 = NativeSupport.raw(a1, "a");
                v116.findStatic();
                v118 = env;
                if (Class.class == 0) {
                    // goto LABEL_191;
                }
                v132 = NativeSupport.raw(a1, 2, Class.class, 0, v277, v126, MethodHandles.Lookup.class, v283);
                v136 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_190;
                }
                v137 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v132[0] = v137;
                v136 = env;
                v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v132[1] = v141;
                if (MethodType.class == 0) {
                    // goto LABEL_148;
                }
                v143 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                v118 = env;
                v145 = NativeSupport.raw(a1, 3, Object.class, 0, v132);
                v145[0] = v116;
                v145[1] = "u";
                v145[2] = v143;
                if (InternalUtil.class == 0) {
                    // goto LABEL_148;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_148;
                }
                v283 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_148;
                }
                v283 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                v203 = NewGlobalRef(v283);
                v283 = sub_46EF4360ED20(a1, 22790, v203);
                // goto LABEL_194;
                // goto LABEL_191;
                // label LABEL_190:
                v151 = NativeSupport.raw(a1);
                // goto LABEL_192;
            }
            // label LABEL_148:
            v151 = NativeSupport.exceptionOccurred();
            // label LABEL_192:
            v199 = env;
            // label LABEL_226:
            v222 = NativeSupport.raw(a1, v151, Pl.class);
            // goto LABEL_227;
        }
    }

    // native EA: 0x46ef3f38d560  ((ILjava/util/function/Consumer;)V)
    // lift confidence: high
    public void L(int arg0, Consumer arg1) {
            long v16;

        if (self.vy != 0) {
            v16 = self.vy.put(Integer.valueOf(arg0), arg1);
        }
    }

    // native EA: 0x46ef3f38d7c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void y(Object[] arg0) {
            byte v11;
            long v15;
            byte v18;
            int v22;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            byte v49;
            long v57;
            long v58;
            long v63;
            long v64;
            long v69;
            long v84;
            long v87;
            long v92;
            long v99;
            long v105;
            long v108;
            long v110;
            long v116;
            long v119;
            long v121;
            long v123;
            long v132;
            long v133;
            long v134;
            long v138;
            long v143;
            long v145;
            long v146;
            long v148;
            long v151;
            long v153;
            long v160;
            long v165;
            long v171;
            long v174;
            long v176;
            long v177;
            long v183;
            long v186;
            long v189;
            long v191;
            long v198;
            long v200;
            long v203;
            long v208;
            long v210;
            long v213;
            long v215;
            long v222;
            long v227;
            long v228;
            long v232;
            long v237;
            long v241;
            long v242;
            long v245;
            Object[] v246 = new Object[7];
            long v247;
            long v248;
            int v249;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 4) {
            // goto LABEL_5;
        }
        v11 = arg0[4] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[4] == 0) {
            // goto LABEL_260;
        }
        v15 = arg0[4].longValue();
        if (arg0 == 0) {
            // goto LABEL_260;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_95;
        }
        v18 = arg0[3] instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_96;
        }
        if (arg0[3] == 0) {
            // goto LABEL_260;
        }
        v22 = arg0[3].intValue();
        if (arg0 == 0) {
            // goto LABEL_260;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // label LABEL_95:
            // goto LABEL_261;
        }
        if ((arg0[2] instanceof MemorySegment) == 0) {
            // goto LABEL_98;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_95;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // label LABEL_98:
            // goto LABEL_97;
        }
        if (arg0[1] == 0) {
            // goto LABEL_260;
        }
        v249 = arg0[1].intValue();
        v32 = p_.ab ^ v15;
        if (((int)(NativeSupport.raw(22792, v247))) == 0) {
            v248 = Object.lookup();
            return;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v248.findStatic();
            v99 = new Class[2];
            v105 = GetStaticObjectField(Long.class);
            v99[0] = v105;
            v99[1] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v248;
            v110[1] = "k";
            v110[2] = v108;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 22792, v116);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        v245 = v44.intValue();
        if ((((int)0) < arg0.length) && (((int)0) >= 0)) {
            v49 = arg0[0] instanceof Long;
            if (v49 != 0) {
                if (arg0[0] == 0) {
                    // goto LABEL_260;
                }
                if (self.i == 0) {
                    // goto LABEL_260;
                }
                if ((self.i.remove(Long.valueOf(arg0[0].longValue())) instanceof CompletableFuture) != 0) {
                    v245 = self.i.remove(Long.valueOf(arg0[0].longValue()));
                    v248 = self.i.remove(Long.valueOf(arg0[0].longValue()));
                    if ((self.i.remove(Long.valueOf(arg0[0].longValue()))) == 0) {
                        return;
                    }
                    v57 = env;
                    if (O5.class == 0) {
                        // goto LABEL_210;
                    }
                    v58 = NativeSupport.raw(a1, O5.class);
                    if (v58 == 0) {
                        // goto LABEL_209;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_209;
                    }
                    // goto LABEL_209;
                    if (Long.class == 0) {
                        // goto LABEL_209;
                    }
                    v63 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_253;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_209;
                    }
                    v64 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        // [invalid target] v32 ^ 0x48678C93056D[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_209;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_209;
                    }
                    v63 = env;
                    if (Integer.valueOf == 0) {
                        // goto LABEL_253;
                    }
                    if (NativeSupport.hasException()) {
                        // label LABEL_209:
                        v186 = NativeSupport.exceptionOccurred();
                        // label LABEL_255:
                        // goto LABEL_256;
                    }
                    v69 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
                    if (v22 != 0) {
                        v22[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_209;
                        }
                        if (arg0[2] != 0) {
                            arg0[2][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_209;
                            }
                            if (p_.class == 0) {
                                // goto LABEL_209;
                            }
                            v63 = env;
                            if (p_.E == 0) {
                                // goto LABEL_253;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_209;
                            }
                            if (O5.class == 0) {
                                // goto LABEL_209;
                            }
                            if (self. >= init>) {
                                // goto LABEL_209;
                            }
                            if (v58 != 0) {
                                super.<init>(NativeSupport.raw(a1, p_.class, p_.E, stack+1));
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_209;
                                }
                                if (v32 < 2) {
                                    if (v245 != 0) {
                                        return;
                                    }
                                    // label LABEL_134:
                                    if (v249 <= 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_178;
                                        }
                                        // goto LABEL_178;
                                        if (Long.class == 0) {
                                            // goto LABEL_178;
                                        }
                                        v132 = env;
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_175;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_178;
                                        }
                                        v133 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v32 ^ 0x53F1A9743B0A[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_178;
                                        }
                                        v134 = -v249;
                                        if (Integer.class == 0) {
                                            // goto LABEL_178;
                                        }
                                        v132 = env;
                                        if (Integer.valueOf == 0) {
                                            // goto LABEL_175;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_178;
                                        }
                                        v138 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
                                        if ((-v249) == 0) {
                                            // goto LABEL_176;
                                        }
                                        -v249[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_178;
                                        }
                                        if (p_.class == 0) {
                                            // goto LABEL_178;
                                        }
                                        v132 = env;
                                        if (p_.S == 0) {
                                            // label LABEL_175:
                                            v143 = NativeSupport.raw(a1);
                                            // goto LABEL_212;
                                        }
                                    } else {
                                        v121 = env;
                                        if (VJ.class == 0) {
                                            v143 = NativeSupport.raw(a1);
                                            // goto LABEL_212;
                                        }
                                        v123 = NativeSupport.raw(a1, VJ.class);
                                        if (v123 == 0) {
                                            // goto LABEL_178;
                                        }
                                        if (O5.class == 0) {
                                            // goto LABEL_178;
                                        }
                                        if (self.i == 0) {
                                            // goto LABEL_178;
                                        }
                                        if (v186 == 0) {
                                            // goto LABEL_176;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_178;
                                        }
                                        if (v186 == 0) {
                                            // goto LABEL_176;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_178;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_178;
                                        }
                                        if (v123 == 0) {
                                            // label LABEL_176:
                                            v148 = env;
                                            if (NullPointerException.class == 0) {
                                                v143 = NativeSupport.raw(a1);
                                                // label LABEL_212:
                                                if (((int)(NativeSupport.raw(22799, v247))) != 0) {
                                                    // goto LABEL_242;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_268;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_268;
                                                }
                                                v189 = Object.lookup();
                                                // goto LABEL_268;
                                                v176 = env;
                                                v191 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                v176 = env;
                                                NativeSupport.raw(a1, v191, 0, MethodHandles.Lookup.class);
                                                v176 = env;
                                                NativeSupport.raw(a1, v191, 1, String.class);
                                                v176 = env;
                                                NativeSupport.raw(a1, v191, 2, MethodType.class);
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_268;
                                                }
                                                v198 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_268;
                                                }
                                                // goto LABEL_268;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_268;
                                                }
                                                v200 = env;
                                                if (self.findStatic == 0) {
                                                    v237 = NativeSupport.raw(a1);
                                                    // label LABEL_270:
                                                    // label LABEL_256:
                                                    if (v248 != 0) {
                                                        v245 = v248.completeExceptionally(v237);
                                                        return;
                                                    }
                                                    // goto LABEL_260;
                                                }
                                                v242 = NativeSupport.raw(a1, aBxes);
                                                v189.findStatic();
                                                // goto LABEL_268;
                                                v176 = env;
                                                v203 = NativeSupport.raw(a1, 3, Class.class, 0, v242, v198);
                                                v176 = env;
                                                NativeSupport.raw(a1, v203, 0, Object.class);
                                                if (Long.class == 0) {
                                                    // label LABEL_268:
                                                    v237 = NativeSupport.exceptionOccurred();
                                                    // goto LABEL_270;
                                                }
                                                v208 = env;
                                                if (Long.TYPE == 0) {
                                                    // label LABEL_269:
                                                    v237 = NativeSupport.raw(a1);
                                                    // goto LABEL_270;
                                                }
                                                v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                v203[1] = v210;
                                                v203[2] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_268;
                                                }
                                                v213 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_268;
                                                }
                                                v176 = env;
                                                v215 = NativeSupport.raw(a1, 3, Object.class, 0, v203);
                                                v215[0] = v189;
                                                v215[1] = "k";
                                                v215[2] = v213;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_268;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_268;
                                                }
                                                v247 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_268;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_268;
                                                }
                                                v247 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_268;
                                                }
                                                v183 = NewGlobalRef(v247);
                                                // goto LABEL_241;
                                                // goto LABEL_265;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // label LABEL_178:
                                            v143 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_212;
                                        }
                                        super.<init>(v249, v186.i(), v186.i());
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_178;
                                    }
                                    if (CompletableFuture.class == 0) {
                                        // goto LABEL_178;
                                    }
                                    if (self.completeExceptionally == 0) {
                                        // goto LABEL_178;
                                    }
                                    if (v245 != 0) {
                                        v245 = v245.completeExceptionally(v237);
                                        return;
                                        // goto LABEL_178;
                                    }
                                    // goto LABEL_176;
                                }
                                if (v245 != 0) {
                                    return;
                                }
                                if (v249 != 0) {
                                    // goto LABEL_134;
                                }
                                if (v248 != 0) {
                                    v245 = v248.complete(v186);
                                    return;
                                } else {
                                    v145 = env;
                                    if (NullPointerException.class == 0) {
                                        v146 = NativeSupport.raw(a1);
                                        // goto LABEL_180;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                v146 = NativeSupport.exceptionOccurred();
                                // label LABEL_180:
                                if (((int)(NativeSupport.raw(22796, v247))) != 0) {
                                    // goto LABEL_242;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_209;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_209;
                                }
                                v151 = Object.lookup();
                                // goto LABEL_209;
                                v63 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_253;
                                }
                                v153 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v63 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_253;
                                }
                                NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
                                v63 = env;
                                if (String.class == 0) {
                                    // goto LABEL_253;
                                }
                                NativeSupport.raw(a1, v153, 1, String.class);
                                v63 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_253;
                                }
                                NativeSupport.raw(a1, v153, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_209;
                                }
                                v160 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_209;
                                }
                                // goto LABEL_209;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_209;
                                }
                                v57 = env;
                                v241 = NativeSupport.raw(a1, aBxes);
                                v151.findStatic();
                                v63 = env;
                                v165 = NativeSupport.raw(a1, 3, Class.class, 0, v241, v160);
                                v63 = env;
                                NativeSupport.raw(a1, v165, 0, Object.class);
                                v119 = env;
                                v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v165[1] = v171;
                                v165[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_268;
                                }
                                v174 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_268;
                                }
                                v176 = env;
                                v177 = NativeSupport.raw(a1, 3, Object.class, 0, v165);
                                v177[0] = v151;
                                v177[1] = "k";
                                v177[2] = v174;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_268;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_268;
                                }
                                v247 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_268;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_268;
                                }
                                v247 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_268;
                                }
                                v183 = NewGlobalRef(v247);
                                // label LABEL_241:
                                v247 = sub_46EF4360ED20(a1, 22796, v183);
                                // label LABEL_242:
                                v176 = env;
                                v222 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v222[0] = v146;
                                if (Long.class == 0) {
                                    // goto LABEL_268;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_268;
                                }
                                v227 = Long.valueOf();
                                v222[1] = v227;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_268;
                                }
                                v228 = Long.valueOf();
                                v222[2] = v228;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_268;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_268;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_268;
                                }
                                v232 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_268;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_268;
                                }
                                if (v232 != 0) {
                                    Throw();
                                    // goto LABEL_268;
                                }
                                v208 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_268;
                                // goto LABEL_269;
                                // label LABEL_265:
                                v237 = NativeSupport.raw(a1);
                                // goto LABEL_270;
                                // goto LABEL_254;
                                // goto LABEL_209;
                                // label LABEL_253:
                                v186 = NativeSupport.raw(a1);
                                // goto LABEL_255;
                                // goto LABEL_209;
                                // label LABEL_210:
                                v186 = NativeSupport.raw(a1);
                                // goto LABEL_255;
                            }
                        }
                    }
                    v119 = env;
                    if (NullPointerException.class == 0) {
                        // label LABEL_254:
                        v186 = NativeSupport.raw(a1);
                        // goto LABEL_255;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_209;
                }
                // goto LABEL_98;
            }
            // label LABEL_96:
            // label LABEL_97:
            // goto LABEL_261;
        }
        // goto LABEL_95;
    }

    // native EA: 0x46ef3f390610  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void P(Object[] arg0) {
            byte v11;
            byte v18;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            int v54;
            long v56;
            long v57;
            long v62;
            long v63;
            long v68;
            long v71;
            long v84;
            long v87;
            long v92;
            long v99;
            long v105;
            long v108;
            long v110;
            long v116;
            long v119;
            long v123;
            long v124;
            long v125;
            Object[] v126 = new Object[6];
            long v127;
            long v129;

        v125 = 2;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // goto LABEL_5;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[2] == 0) {
            // goto LABEL_94;
        }
        v124 = arg0[2].longValue();
        v125 = 3;
        if (arg0 == 0) {
            // goto LABEL_94;
        }
        if ((((int)v125) >= arg0.length) || (((int)v125) < 0)) {
            // goto LABEL_98;
        }
        v124 = arg0[v125];
        v18 = v124 instanceof Integer;
        if (v18 == 0) {
            // label LABEL_100:
            // label LABEL_95:
            return;
        }
        if (v124 == 0) {
            // goto LABEL_94;
        }
        v124 = v124.intValue();
        v125 = 1;
        if (arg0 == 0) {
            // goto LABEL_94;
        }
        if ((((int)v125) >= arg0.length) || (((int)v125) < 0)) {
            // goto LABEL_98;
        }
        v124 = arg0[v125];
        if ((v124 instanceof MemorySegment) == 0) {
            // goto LABEL_101;
        }
        v29 = p_.ab ^ v124;
        if (((int)(NativeSupport.raw(22800, v127))) == 0) {
            v129 = Object.lookup();
            return;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v129.findStatic();
            v99 = new Class[2];
            v105 = GetStaticObjectField(Long.class);
            v99[0] = v105;
            v99[1] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v129;
            v110[1] = "k";
            v110[2] = v108;
            v127 = InternalUtil.invokeMethodHandle();
            v127 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(a1, 22800, v116);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        v123 = v41.intValue();
        if ((((int)0) < arg0.length) && (((int)0) >= 0)) {
            if ((arg0[0] instanceof Integer) != 0) {
                if (arg0[0] != 0) {
                    v125 = arg0[0].intValue();
                    v125 = Integer.valueOf(v125);
                    if (self.vy != 0) {
                        v124 = self.vy.get(v125);
                        if ((v124 instanceof Consumer) != 0) {
                            if (((int)v123) == 0) {
                                if (v29 > 0) {
                                    v54 = -(v29 != 1);
                                }
                                v124 = v54;
                                if ((v29 <= 0) || (v124 != 0)) {
                                    v56 = env;
                                    if (O5.class != 0) {
                                        v57 = NativeSupport.raw(a1, O5.class);
                                        if (v57 == 0) {
                                            // goto LABEL_136;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_136;
                                        }
                                        // goto LABEL_136;
                                        if (Long.class == 0) {
                                            // goto LABEL_136;
                                        }
                                        v62 = env;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_136;
                                        }
                                        v63 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v29 ^ 0x3317BBC1B0A3[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_136;
                                        }
                                        if (Integer.class == 0) {
                                            // goto LABEL_136;
                                        }
                                        v62 = env;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_136;
                                        }
                                        v68 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
                                        if (v124 == 0) {
                                            // goto LABEL_134;
                                        }
                                        v124[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_136;
                                        }
                                        if (v124 == 0) {
                                            // goto LABEL_134;
                                        }
                                        v124[0] = /*value unresolved*/ null;
                                        // label LABEL_136:
                                        NativeSupport.exceptionOccurred();
                                        // goto LABEL_137;
                                        v62 = env;
                                        if (v57 == 0) {
                                            // goto LABEL_134;
                                        }
                                        super.<init>(NativeSupport.raw(a1, v71, E, stack));
                                        if (v124 != 0) {
                                            v124.accept(v57);
                                            return;
                                            // goto LABEL_136;
                                        }
                                        // label LABEL_134:
                                        v119 = env;
                                        if (NullPointerException.class == 0) {
                                            NativeSupport.raw(a1);
                                            // goto LABEL_137;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_136;
                                        // goto LABEL_136;
                                        NativeSupport.raw(a1);
                                    } else {
                                        NativeSupport.raw(a1);
                                    }
                                    // label LABEL_137:
                                    return;
                                }
                            }
                            return;
                        }
                        // goto LABEL_101;
                    }
                }
                // label LABEL_94:
                // goto LABEL_95;
            }
            // label LABEL_101:
            // goto LABEL_100;
        }
        // label LABEL_98:
        // goto LABEL_95;
    }

    // native EA: 0x46ef3f391cc0  (([Ljava/lang/Object;)[B)
    // lift confidence: low
    private static byte[] E(Object[] arg0) {
            byte v10;
            byte v15;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v42;
            long v45;
            long v50;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v80;
            long v86;
            long v89;
            long v91;
            long v96;
            long v97;
            long v101;
            long v102;
            long v106;
            long v108;
            long v115;
            long v120;
            long v123;
            long v131;
            long v133;
            long v139;
            Object[] v143 = new Object[4];
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;

        v149 = 2;
        if (arg0 == 0) {
            // goto LABEL_105;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_106;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_39;
        }
        if (arg0[2] == 0) {
            // goto LABEL_105;
        }
        v148 = arg0[2].longValue();
        v149 = 1;
        if (arg0 == 0) {
            // goto LABEL_105;
        }
        if (((int)v149) >= arg0.length) {
            // goto LABEL_3;
        }
        v148 = arg0[v149];
        v15 = v148 instanceof Integer;
        if (v15 == 0) {
            // label LABEL_39:
            // goto LABEL_106;
        }
        if (v148 == 0) {
            // label LABEL_105:
            // label LABEL_106:
            return null;
        }
        v148 = v148.intValue();
        v21 = p_.ab ^ v148;
        if (((int)(NativeSupport.raw(22803, v150))) == 0) {
            v146 = Object.lookup();
            return null;
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v146.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v146;
            v68[1] = "k";
            v68[2] = v66;
            v150 = InternalUtil.invokeMethodHandle();
            v150 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(a1, 22803, v74);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v147 = v33.intValue();
        v147 = v148;
        v148 = v147;
        if (v147 == 0) {
            if (v148 <= 0) {
                v147 = 0;
                // goto LABEL_85;
            }
            v148 = 0;
            if (arg0.length <= 0) {
            } else {
                v147 = arg0[length];
                if (MemorySegment.class == 0) {
                    // label LABEL_89:
                    v86 = NativeSupport.exceptionOccurred();
                    // goto LABEL_91;
                }
                if ((v147 instanceof MemorySegment) != 0) {
                    v148 = (int)v148;
                    if (MemorySegment.class == 0) {
                        // goto LABEL_89;
                    }
                    if (self.reinterpret == 0) {
                        // goto LABEL_89;
                    }
                    if (v147 != 0) {
                        v147 = v147.reinterpret(v148);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_89;
                        }
                        if (ValueLayout.class == 0) {
                            // goto LABEL_89;
                        }
                        if (ValueLayout.class == 0) {
                            // goto LABEL_89;
                        }
                        v80 = env;
                        if (ValueLayout.JAVA_BYTE == 0) {
                            // goto LABEL_90;
                        }
                        v148 = NativeSupport.raw(a1, ValueLayout.class, ValueLayout.JAVA_BYTE);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_89;
                        }
                        if (MemorySegment.class == 0) {
                            // goto LABEL_89;
                        }
                        if (self.toArray == 0) {
                            // goto LABEL_89;
                        }
                        if (v147 != 0) {
                            v147 = v147.toArray(v148);
                            return null;
                            // goto LABEL_89;
                        }
                    }
        }
            }
            v80 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_89;
            // label LABEL_90:
            v86 = NativeSupport.raw(a1);
            // label LABEL_91:
            v89 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v86, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(22805, v150))) == 0) {
                        v106 = Object.lookup();
                        return null;
                        v108 = new Class[3];
                        v108[0] = MethodHandles.Lookup.class;
                        v108[1] = String.class;
                        v108[2] = MethodType.class;
                        v115 = MethodType.methodType();
                        return null;
                        v106.findStatic();
                        return null;
                        v120 = new Class[3];
                        v123 = env;
                        NativeSupport.raw(a1, v120, 0, Object.class);
                        v120[1] = Long.TYPE;
                        v120[2] = Long.TYPE;
                        v131 = MethodType.methodType();
                        v133 = new Object[3];
                        v133[0] = v106;
                        v133[1] = "k";
                        v133[2] = v131;
                        v150 = InternalUtil.invokeMethodHandle();
                        v150 = InternalUtil.spreadOf();
                        v139 = NewGlobalRef(v150);
                        v150 = sub_46EF4360ED20(a1, 22805, v139);
                    }
                    v91 = new Object[3];
                    v91[0] = v86;
                    v96 = Long.valueOf();
                    v91[1] = v96;
                    v97 = Long.valueOf();
                    v91[2] = v97;
                    v101 = InternalUtil.invokeSpread();
                    if (v101 != 0) {
                        v102 = env;
                        // label LABEL_111:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_105;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v102 = env;
            // goto LABEL_111;
        }
        v36 = (int)v148;
        if (v148 >= 0) {
            // label LABEL_85:
            new byte[v36];
            return null;
        }
        sub_46EF43746ED0(stack, (int)v101);
        if (v143[3] >= 0x10) {
        }
        NativeSupport.raw(stack);
    }

    // native EA: 0x46ef3f3935b0  (([Ljava/lang/Object;)La/Pl;)
    // lift confidence: low
    private static Pl S(Object[] arg0) {
            byte v7;
            byte v14;
            long v20;
            long v23;
            long v24;
            long v26;
            long v27;
            long v31;
            long v32;
            long v36;
            long v38;
            long v42;
            long v46;
            long v50;
            long v51;
            long v53;
            long v57;
            long v61;
            long v65;
            long v69;
            long v71;
            long v75;
            long v79;
            long v83;
            long v85;
            long v89;
            long v93;
            long v98;
            long v100;
            long v102;
            long v106;
            long v108;
            long v115;
            long v120;
            long v130;
            long v132;
            long v138;
            long v140;
            long v141;
            long v145;
            long v147;
            long v154;
            long v159;
            long v169;
            long v171;
            long v177;
            long v179;
            long v181;
            long v188;
            long v193;
            long v203;
            long v205;
            long v211;
            long v213;
            long v215;
            long v222;
            long v227;
            long v237;
            long v239;
            long v245;
            long v247;
            long v249;
            long v254;
            long v255;
            long v259;
            long v262;
            long v264;
            long v271;
            long v276;
            long v285;
            long v287;
            long v293;
            long v295;
            long v296;
            long v302;
            long v304;
            long v308;
            long v312;
            long v313;
            long v317;
            long v319;
            long v321;
            long v327;
            long v331;
            long v335;
            int v339;
            long v341;
            long v342;
            long v348;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v356;

        v353 = 0;
        if (arg0.length > 0) {
            v7 = arg0[0] instanceof Integer;
            if (v7 == 0) {
                // label LABEL_32:
                // goto LABEL_242;
            }
            if (arg0[0] == 0) {
                // goto LABEL_241;
            }
            v352 = arg0[0].intValue();
            v353 = 1;
            if (arg0 == 0) {
                // goto LABEL_241;
            }
            if ((((int)v353) < arg0.length) && ((v353 & 0x80000000) == 0)) {
                v352 = arg0[v353];
                v14 = v352 instanceof Long;
                if (v14 == 0) {
                    // goto LABEL_32;
                }
                if (v352 == 0) {
                    // goto LABEL_241;
                }
                v352 = v352.longValue();
                v20 = p_.ab ^ v352;
                v351 = __PAIR64__((int)(v20 >>> 32), v352);
                switch (v352) {
                    case 1:
                        v23 = env;
                        if (Pl.class == 0) {
                            v98 = NativeSupport.raw(a1);
                            // label LABEL_98:
                            v100 = env;
                            // label LABEL_99:
                            NativeSupport.raw(a1);
                            // goto LABEL_100;
                        }
                        v24 = NativeSupport.raw(a1, Pl.class);
                        if (v24 == 0) {
                            // goto LABEL_133;
                        }
                        v353 = 31639;
                        v354 = v20 ^ 0x252CF4B6D8F071A6;
                        if (((int)(NativeSupport.raw(22806, v350))) != 0) {
                            // goto LABEL_25;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_133;
                        }
                        if (lookup == 0) {
                            // goto LABEL_133;
                        }
                        v140 = Object.lookup();
                        // goto LABEL_133;
                        v295 = env;
                        if (Class.class == 0) {
                            // goto LABEL_300;
                        }
                        v296 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v295 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_300;
                        }
                        NativeSupport.raw(a1, v296, 0, MethodHandles.Lookup.class);
                        v295 = env;
                        if (String.class == 0) {
                            // goto LABEL_300;
                        }
                        NativeSupport.raw(a1, v296, 1, String.class);
                        v295 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_300;
                        }
                        NativeSupport.raw(a1, v296, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_133;
                        }
                        v302 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_133;
                        }
                        // goto LABEL_133;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_133;
                        }
                        v304 = env;
                        if (self.findStatic == 0) {
                            v141 = NativeSupport.raw(a1);
                            // goto LABEL_134;
                        }
                        v348 = NativeSupport.raw(a1, "a");
                        v356 = v140.findStatic();
                        // goto LABEL_133;
                        v295 = env;
                        if (Class.class == 0) {
                            // goto LABEL_300;
                        }
                        v308 = NativeSupport.raw(a1, 2, Class.class, 0, v348, v302, MethodHandles.Lookup.class);
                        if (Integer.class == 0) {
                            // goto LABEL_133;
                        }
                        v312 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_320;
                        }
                        v313 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v308[0] = v313;
                        if (Long.class == 0) {
                            // goto LABEL_133;
                        }
                        v312 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_320:
                            v141 = NativeSupport.raw(a1);
                            // goto LABEL_134;
                        }
                        v317 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v308[1] = v317;
                        if (MethodType.class == 0) {
                            // goto LABEL_133;
                        }
                        v319 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_133;
                        }
                        v295 = env;
                        if (Object.class == 0) {
                            // label LABEL_300:
                            v141 = NativeSupport.raw(a1);
                            // goto LABEL_134;
                        }
                        v321 = NativeSupport.raw(a1, 3, Object.class, 0, v308);
                        v321[0] = v140;
                        v321[1] = "u";
                        v321[2] = v319;
                        // label LABEL_133:
                        v141 = NativeSupport.exceptionOccurred();
                        // label LABEL_134:
                        if ((v141 instanceof Pl) == 0) {
                            v102 = env;
                            // goto LABEL_224;
                        }
                        // goto LABEL_229;
                        v327 = NewGlobalRef(v350);
                        v350 = sub_46EF4360ED20(a1, 22806, v327);
                        // label LABEL_25:
                        v26 = env;
                        if (Object.class == 0) {
                            v32 = NativeSupport.raw(a1);
                            // label LABEL_226:
                            v247 = env;
                            if (Pl.class != 0) {
                                if ((NativeSupport.raw(a1, v32, Pl.class)) != 0) {
                                    // goto LABEL_228;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            // label LABEL_100:
                            v102 = env;
                            // goto LABEL_224;
                        }
                        v27 = NativeSupport.raw(a1, 2, Object.class, 0);
                        v31 = Integer.valueOf();
                        v27[0] = v31;
                        v331 = Long.valueOf();
                        v27[1] = v331;
                        v335 = InternalUtil.invokeSpread();
                        if (Pl.class == 0) {
                            v98 = NativeSupport.exceptionOccurred();
                            // goto LABEL_98;
                        }
                        if (self. >= init>) {
                            // goto LABEL_323;
                        }
                        if (v24 == 0) {
                            v341 = env;
                            if (NullPointerException.class == 0) {
                                v342 = NativeSupport.raw(a1);
                                // label LABEL_324:
                                v100 = env;
                                if ((NativeSupport.raw(a1, v342)) == 0) {
                                    // goto LABEL_100;
                                }
                                // label LABEL_228:
                                // label LABEL_229:
                                if (((int)(NativeSupport.raw(22807, v350))) == 0) {
                                    v262 = Object.lookup();
                                    return null;
                                    v264 = new Class[3];
                                    v264[0] = MethodHandles.Lookup.class;
                                    v264[1] = String.class;
                                    v264[2] = MethodType.class;
                                    v271 = MethodType.methodType();
                                    return null;
                                    v262.findStatic();
                                    return null;
                                    v276 = new Class[3];
                                    v276[0] = Object.class;
                                    v276[1] = Long.TYPE;
                                    v276[2] = Long.TYPE;
                                    v285 = MethodType.methodType();
                                    v287 = new Object[3];
                                    v287[0] = v262;
                                    v287[1] = "k";
                                    v287[2] = v285;
                                    v350 = InternalUtil.invokeMethodHandle();
                                    v350 = InternalUtil.spreadOf();
                                    v293 = NewGlobalRef(v350);
                                    v350 = sub_46EF4360ED20(a1, 22807, v293);
                                }
                                v249 = new Object[3];
                                v249[0] = v342;
                                v254 = Long.valueOf();
                                v249[1] = v254;
                                v255 = Long.valueOf();
                                v249[2] = v255;
                                v259 = InternalUtil.invokeSpread();
                                if (v259 == 0) {
                                    // goto LABEL_241;
                                }
                                v102 = env;
                                // label LABEL_224:
                                NativeSupport.raw(a1, v259);
                                return null;
                                // goto LABEL_99;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_323:
                            v342 = NativeSupport.exceptionOccurred();
                            // goto LABEL_324;
                        }
                        super.<init>(v20);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_323;
                        }
                        if (v20 <= 0xAB03ED9777A1E5FF) {
                            v339 = -(v20 != 0xAB03ED9777A1E5FF);
                        }
                        v352 = v339;
                        if (v20 <= 0xAB03ED9777A1E5FF) {
                            // goto LABEL_229;
                        }
                        return null;
                        v32 = NativeSupport.exceptionOccurred();
                        // goto LABEL_226;
                    case 2:
                        v51 = new Pl();
                        if (v51 == 0) {
                            return null;
                        }
                        v353 = 15074;
                        v354 = v20 ^ 0x3299BD9020FA30D6;
                        if (((int)(NativeSupport.raw(22808, v350))) != 0) {
                            // goto LABEL_50;
                        }
                        v145 = Object.lookup();
                        v147 = new Class[3];
                        v147[0] = MethodHandles.Lookup.class;
                        v147[1] = String.class;
                        v147[2] = MethodType.class;
                        v154 = MethodType.methodType();
                        v145.findStatic();
                        v159 = new Class[2];
                        v159[0] = Integer.TYPE;
                        v159[1] = Long.TYPE;
                        v169 = MethodType.methodType();
                        v171 = new Object[3];
                        v171[0] = v145;
                        v171[1] = "u";
                        v171[2] = v169;
                        v350 = InternalUtil.invokeMethodHandle();
                        v350 = InternalUtil.spreadOf();
                        v177 = NewGlobalRef(v350);
                        v350 = sub_46EF4360ED20(a1, 22808, v177);
                        // label LABEL_50:
                        v53 = new Object[2];
                        v57 = Integer.valueOf();
                        v53[0] = v57;
                        v61 = Long.valueOf();
                        v53[1] = v61;
                        v65 = InternalUtil.invokeSpread();
                        if (v51 == 0) {
                            // goto LABEL_241;
                        }
                        // goto LABEL_96;
                        return null;
                    case 3:
                        v36 = new Pl();
                        if (v36 == 0) {
                            return null;
                        }
                        v353 = 28231;
                        v354 = v20 ^ 0x1969E33FBF136470;
                        if (((int)(NativeSupport.raw(22809, v350))) != 0) {
                            // goto LABEL_36;
                        }
                        v106 = Object.lookup();
                        v108 = new Class[3];
                        v108[0] = MethodHandles.Lookup.class;
                        v108[1] = String.class;
                        v108[2] = MethodType.class;
                        v115 = MethodType.methodType();
                        v106.findStatic();
                        v120 = new Class[2];
                        v120[0] = Integer.TYPE;
                        v120[1] = Long.TYPE;
                        v130 = MethodType.methodType();
                        v132 = new Object[3];
                        v132[0] = v106;
                        v132[1] = "u";
                        v132[2] = v130;
                        v350 = InternalUtil.invokeMethodHandle();
                        v350 = InternalUtil.spreadOf();
                        v138 = NewGlobalRef(v350);
                        v350 = sub_46EF4360ED20(a1, 22809, v138);
                        // label LABEL_36:
                        v38 = new Object[2];
                        v42 = Integer.valueOf();
                        v38[0] = v42;
                        v46 = Long.valueOf();
                        v38[1] = v46;
                        v50 = InternalUtil.invokeSpread();
                        // goto LABEL_92;
                        return null;
                    case 5:
                        v69 = new Pl();
                        if (v69 == 0) {
                            return null;
                        }
                        v353 = 28683;
                        v354 = v20 ^ 0x4FDCA81FBF7DFA3D;
                        if (((int)(NativeSupport.raw(22810, v350))) != 0) {
                            // goto LABEL_68;
                        }
                        v179 = Object.lookup();
                        v181 = new Class[3];
                        v181[0] = MethodHandles.Lookup.class;
                        v181[1] = String.class;
                        v181[2] = MethodType.class;
                        v188 = MethodType.methodType();
                        v179.findStatic();
                        v193 = new Class[2];
                        v193[0] = Integer.TYPE;
                        v193[1] = Long.TYPE;
                        v203 = MethodType.methodType();
                        v205 = new Object[3];
                        v205[0] = v179;
                        v205[1] = "u";
                        v205[2] = v203;
                        v350 = InternalUtil.invokeMethodHandle();
                        v350 = InternalUtil.spreadOf();
                        v211 = NewGlobalRef(v350);
                        v350 = sub_46EF4360ED20(a1, 22810, v211);
                        // label LABEL_68:
                        v71 = new Object[2];
                        v75 = Integer.valueOf();
                        v71[0] = v75;
                        v79 = Long.valueOf();
                        v71[1] = v79;
                        v50 = InternalUtil.invokeSpread();
                        // goto LABEL_92;
                        return null;
                    default:
                        v83 = new Pl();
                        if (v83 == 0) {
                            return null;
                        }
                        v353 = 3237;
                        v354 = v20 ^ 0x15DF0E86B9AF8690;
                        if (((int)(NativeSupport.raw(22811, v350))) != 0) {
                            // goto LABEL_82;
                        }
                        v213 = Object.lookup();
                        v215 = new Class[3];
                        v215[0] = MethodHandles.Lookup.class;
                        v215[1] = String.class;
                        v215[2] = MethodType.class;
                        v222 = MethodType.methodType();
                        v213.findStatic();
                        v227 = new Class[2];
                        v227[0] = Integer.TYPE;
                        v227[1] = Long.TYPE;
                        v237 = MethodType.methodType();
                        v239 = new Object[3];
                        v239[0] = v213;
                        v239[1] = "u";
                        v239[2] = v237;
                        v350 = InternalUtil.invokeMethodHandle();
                        v350 = InternalUtil.spreadOf();
                        v245 = NewGlobalRef(v350);
                        v350 = sub_46EF4360ED20(a1, 22811, v245);
                        // label LABEL_82:
                        v85 = new Object[2];
                        v89 = Integer.valueOf();
                        v85[0] = v89;
                        v93 = Long.valueOf();
                        v85[1] = v93;
                        v50 = InternalUtil.invokeSpread();
                        // label LABEL_92:
                        if (v83 == 0) {
                            // goto LABEL_241;
                        }
                        // label LABEL_96:
                        super.<init>(v50);
                        return null;
                }
            }
        }
        // goto LABEL_242;
    }

    // native EA: 0x46ef3f397390  ((J[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private Object lambda$new$1(long arg0, Object[] arg1) {
            long v11;
            byte v14;
            long v22;
            int v25;
            long v29;
            long v32;
            long v36;
            long v45;

        v11 = p_.ab ^ arg0;
        if (arg1 == 0) {
            // goto LABEL_43;
        }
        if ((((int)0x73FE00000000) >= arg1.length) || (((int)0x73FE00000000) < 0)) {
            // goto LABEL_44;
        }
        v14 = arg1[0x73FE00000000] instanceof Integer;
        if (v14 == 0) {
            // label LABEL_49:
            // label LABEL_45:
            return null;
        }
        if (arg1[0x73FE00000000] == 0) {
            // label LABEL_43:
            // goto LABEL_45;
        }
        if ((((int)1) >= arg1.length) || (((int)1) < 0)) {
            // goto LABEL_44;
        }
        if ((arg1[1] instanceof MemorySegment) == 0) {
            // goto LABEL_50;
        }
        if ((((int)2) >= arg1.length) || (((int)2) < 0)) {
            // label LABEL_44:
            // goto LABEL_45;
        }
        if ((arg1[2] instanceof Integer) == 0) {
            // label LABEL_50:
            // goto LABEL_49;
        }
        if (arg1[2] == 0) {
            // goto LABEL_43;
        }
        return null;
        v22 = arg1[2].intValue();
        v45 = 3;
        v25 = new Object[(int)4];
        v45 = *((v25) + 1);
        // goto LABEL_43;
        v25[0] = /*value unresolved*/ null;
        v29 = Long.valueOf(arg1[2].intValue());
        arg1[2].intValue()[0] = /*value unresolved*/ null;
        if (arg1[1] == 0) {
            // goto LABEL_43;
        }
        arg1[1][0] = /*value unresolved*/ null;
        v32 = arg1[0x73FE00000000].intValue();
        v36 = Integer.valueOf(v32);
        if ((arg1[0x73FE00000000].intValue()) == 0) {
            // goto LABEL_43;
        }
        arg1[0x73FE00000000].intValue()[0] = /*value unresolved*/ null;
        self.P(arg1[0x73FE00000000].intValue());
        // goto LABEL_43;
    }

    // native EA: 0x46ef3f397b50  ((J[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private Object lambda$new$0(long arg0, Object[] arg1) {
            long v11;
            byte v14;
            byte v19;
            long v29;
            long v30;
            long v35;
            long v38;
            long v39;
            long v43;

        v11 = p_.ab ^ arg0;
        if (arg1 == 0) {
            // goto LABEL_54;
        }
        if ((((int)0x6CB00000000) >= arg1.length) || (((int)0x6CB00000000) < 0)) {
            // goto LABEL_55;
        }
        v14 = arg1[0x6CB00000000] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_59;
        }
        if (arg1[0x6CB00000000] == 0) {
            // goto LABEL_54;
        }
        if ((((int)1) >= arg1.length) || (((int)1) < 0)) {
            // goto LABEL_55;
        }
        v19 = arg1[1] instanceof Integer;
        if (v19 == 0) {
            // label LABEL_59:
            // label LABEL_60:
            // label LABEL_56:
            return null;
        }
        if (arg1[1] == 0) {
            // goto LABEL_54;
        }
        if ((((int)2) >= arg1.length) || (((int)2) < 0)) {
            // goto LABEL_55;
        }
        if ((arg1[2] instanceof MemorySegment) == 0) {
            // goto LABEL_61;
        }
        if ((((int)3) >= arg1.length) || (((int)3) < 0)) {
            // label LABEL_55:
            // goto LABEL_56;
        }
        if ((arg1[3] instanceof Integer) == 0) {
            // label LABEL_61:
            // goto LABEL_60;
        }
        if (arg1[3] == 0) {
            // goto LABEL_54;
        }
        return null;
        v29 = Long.valueOf(v11 ^ 0x6CBDC1DE10C);
        // [invalid target] v11 ^ 0x6CBDC1DE10C[0] = /*value unresolved*/ null;
        v30 = arg1[3].intValue();
        v35 = Integer.valueOf(v30);
        if ((arg1[3].intValue()) == 0) {
            // goto LABEL_54;
        }
        arg1[3].intValue()[0] = /*value unresolved*/ null;
        if (arg1[2] == 0) {
            // goto LABEL_54;
        }
        arg1[2][0] = /*value unresolved*/ null;
        v38 = arg1[1].intValue();
        v39 = Integer.valueOf(v38);
        if ((arg1[1].intValue()) == 0) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        arg1[1].intValue()[0] = /*value unresolved*/ null;
        v43 = Long.valueOf(arg1[0x6CB00000000].longValue());
        arg1[0x6CB00000000].longValue()[0] = /*value unresolved*/ null;
        self.y(arg1[0x6CB00000000].longValue());
        // goto LABEL_54;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f3984f0  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: high
    private static Throwable a(Throwable arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f398500  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef3f398c90  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6F51;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (p_.class == 0) {
            // goto LABEL_186;
        }
        if (p_.cb == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (p_.cb == 0) {
            // goto LABEL_183;
        }
        v129 = p_.cb.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (p_.class == 0) {
            // goto LABEL_23;
        }
        if (p_.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (p_.db == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, p_.class, p_.db);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(22812, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 22812, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(22813, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 22813, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, p_.class, p_.db);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (p_.bb == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= p_.bb.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(22815, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 22815, v112);
                                    }
                                    if (p_.bb[0] == 0) {
                                        break;
                                    }
                                    v129 = p_.bb[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = p_.a(v129);
                                    if (p_.cb == 0) {
                                        break;
                                    }
                                    v129 = p_.cb.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(22814, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x5F0070002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 22814, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f39a990  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3f39aa60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = p_.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef3f39b5a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (p_.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (p_.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(22816, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 22816, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(22817, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 22817, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(22818, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 22818, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, p_.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3f39c750  ((JJ)I)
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
        if (p_.class == 0) {
            // goto LABEL_138;
        }
        if (p_.fb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (p_.fb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= p_.fb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (p_.fb[0] != 0) {
            // goto LABEL_7;
        }
        if (p_.class == 0) {
            // goto LABEL_138;
        }
        if (p_.eb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (p_.eb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= p_.eb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((p_.eb[0] != 0) && ((p_.eb[0] instanceof String) != 0)) {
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
                    v62 = (0 + ((v5 >> 35) & 0x7F)) + (((0 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = p_.eb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (p_.eb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = p_.eb[0].toCharArray();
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
                        if (p_.class == 0) {
                            break;
                        }
                        if (p_.fb == 0) {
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
                        if (p_.fb == 0) {
                            // goto LABEL_135;
                        }
                        p_.fb[(int)v6] = v50;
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

    // native EA: 0x46ef3f39d610  (()V)
    // lift confidence: low
    private static void a() {
            long v32;
            long v34;
            long v36;
            long v38;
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
            long v83;
            long v84;
            long v85;
            Object[] v102 = new Object[4];
            Object[] v105 = new Object[4];
            Object[] v108 = new Object[4];
            Object[] v111 = new Object[3];
            Object[] v113 = new Object[4];
            Object[] v115 = new Object[8];
            Object[] v118 = new Object[4];
            Object[] v119 = new Object[8];
            Object[] v121 = new Object[8];
            Object[] v123 = new Object[11];

        if (((int)(NativeSupport.raw(22819, v85))) != 0) {
            if (p_.eb == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&0x3C002B007C0001);
            v85 = v32.intern();
            v34 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 22819, v34);
            if (p_.eb == 0) {
                // goto LABEL_62;
            }
        }
        p_.eb[0] = v85;
        if (((int)(NativeSupport.raw(22820, v84))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v36 = NativeSupport.newString(stack);
            v84 = v36.intern();
            v38 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 22820, v38);
        }
        p_.eb[1] = v84;
        p_.eb[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(22821, v83))) != 0) {
            if (p_.fb == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v83 = v39.intern();
            v41 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 22821, v41);
            if (p_.fb == 0) {
                // goto LABEL_62;
            }
        }
        p_.fb[2] = v83;
        if (((int)(NativeSupport.raw(22822, v82))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x17004B0060004F);
            v82 = v42.intern();
            v44 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 22822, v44);
        }
        p_.eb[3] = v82;
        if (((int)(NativeSupport.raw(22823, v81))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v81 = v45.intern();
            v47 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(env, 22823, v47);
        }
        p_.eb[4] = v81;
        if (((int)(NativeSupport.raw(22824, v80))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x71004800480056);
            v80 = v48.intern();
            v50 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 22824, v50);
        }
        p_.eb[5] = v80;
        p_.eb[6] = Integer.TYPE;
        if (((int)(NativeSupport.raw(22825, v79))) != 0) {
            if (p_.fb != 0) {
                // goto LABEL_39;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v79 = v51.intern();
            v53 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 22825, v53);
            if (p_.fb != 0) {
                // label LABEL_39:
                p_.fb[6] = v79;
                if (((int)(NativeSupport.raw(22826, v78))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v78 = v54.intern();
                    v56 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 22826, v56);
                }
                p_.eb[7] = v78;
                if (((int)(NativeSupport.raw(22827, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v77 = v57.intern();
                    v59 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 22827, v59);
                }
                p_.eb[8] = v77;
                if (((int)(NativeSupport.raw(22828, v76))) != 0) {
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
                    v60 = NativeSupport.newString(stack);
                    v76 = v60.intern();
                    v62 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 22828, v62);
                }
                p_.eb[9] = v76;
                if (((int)(NativeSupport.raw(22829, v75))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v75 = v63.intern();
                    v65 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 22829, v65);
                }
                p_.eb[10] = v75;
                if (((int)(NativeSupport.raw(22830, v74))) != 0) {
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
                    v66 = NativeSupport.newString(stack);
                    v74 = v66.intern();
                    v68 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 22830, v68);
                }
                p_.eb[11] = v74;
                if (((int)(NativeSupport.raw(22831, v73))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v73 = v69.intern();
                    v71 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 22831, v71);
                }
                p_.eb[12] = v73;
                return;
            }
        }
        // label LABEL_62:
    }

    // native EA: 0x46ef3f39ed90  ((JJ)Ljava/lang/Class;)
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

        v53 = p_.a(arg0);
        v54 = v53;
        if (p_.eb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= p_.eb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((p_.eb[0] == 0) || (v15 = p_.eb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((p_.eb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (p_.class == 0) {
            // goto LABEL_41;
        }
        if (p_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (p_.fb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, p_.class, p_.fb);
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
        if (p_.class == 0) {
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
        if (p_.class == 0) {
            // goto LABEL_41;
        }
        if (p_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, p_.class, p_.eb);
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

    // native EA: 0x46ef3f39f570  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f39f9f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (p_.class == 0) {
            // goto LABEL_4;
        }
        if (p_.a == 0) {
            // goto LABEL_4;
        }
        v30 = p_.a(arg0);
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
                if (p_.class == 0) {
                    // goto LABEL_4;
                }
                if (p_.b == 0) {
                    // goto LABEL_4;
                }
                v30 = p_.b(v30);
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

    // native EA: 0x46ef3f39fdd0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (p_.class == 0) {
            // goto LABEL_4;
        }
        if (p_.a == 0) {
            // goto LABEL_4;
        }
        v150 = p_.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p_.eb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (p_.eb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= p_.eb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (p_.eb[0] != 0) {
            v16 = p_.eb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (p_.fb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (p_.fb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < p_.fb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (p_.fb[0] != 0) {
                        v150 = p_.fb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (p_.fb[0] != 0) {
                            v150 = p_.fb[0].substring(v151);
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
                            if (p_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (p_.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = p_.b(v150);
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
                            if (p_.fb[0] != 0) {
                                v150 = p_.fb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (p_.fb[0] != 0) {
                                    v150 = p_.fb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (p_.fb[0] != 0) {
                                        v150 = p_.fb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = p_.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (p_.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = p_.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (p_.eb == 0) {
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
                                                if (p_.eb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                p_.eb[(int)v151] = v124;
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
                                                        if (p_.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (p_.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = p_.b(v150);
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
                                            if (p_.fb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = p_.fb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(22832, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 22832, v94);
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
                                                if (((int)(NativeSupport.raw(22833, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 22833, v148);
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
                                            if (p_.fb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = p_.fb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = p_.fb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (p_.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (p_.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = p_.b(&0x2351FC6766C8A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = p_.fb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (p_.class == 0) {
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
        v108 = p_.eb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (p_.eb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = p_.eb[0].getKey();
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

    // native EA: 0x46ef3f3a1db0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f3a2530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (p_.class == 0) {
            // goto LABEL_4;
        }
        if (p_.a == 0) {
            // goto LABEL_4;
        }
        v37 = p_.a(arg0);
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
                if (p_.class == 0) {
                    // goto LABEL_4;
                }
                if (p_.b == 0) {
                    // goto LABEL_4;
                }
                v37 = p_.b(v37);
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

    // native EA: 0x46ef3f3a2990  ((JJ)Ljava/lang/reflect/Method;)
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

        if (p_.class == 0) {
            // goto LABEL_4;
        }
        if (p_.a == 0) {
            // goto LABEL_4;
        }
        v315 = p_.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p_.eb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (p_.eb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= p_.eb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((p_.eb[0] == 0) || (v16 = p_.eb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = p_.eb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (p_.eb[0] != 0) {
                v315 = p_.eb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.fb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.fb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.fb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.fb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.fb[0].substring(v316);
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
        if (p_.class == 0) {
            // goto LABEL_4;
        }
        if (p_.b == 0) {
            // goto LABEL_4;
        }
        v315 = p_.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.fb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.fb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.fb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.fb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.fb[0].substring(v316);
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
                if (p_.class == 0) {
                    // goto LABEL_4;
                }
                if (p_.b == 0) {
                    // goto LABEL_4;
                }
                v315 = p_.b(v315);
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
        if (p_.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (p_.a == 0) {
                // goto LABEL_4;
            }
            v315 = p_.a(&AbstractMap.SimpleImmutableEntry.fb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.fb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(22834, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 22834, v105);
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
            if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.fb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = p_.b(&0x2351FC6766C8A);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.fb[0].getInterfaces();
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
                            if (p_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (p_.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = p_.b(v315);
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
                        if (p_.eb == 0) {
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
                        if (p_.eb == 0) {
                            // goto LABEL_289;
                        }
                        p_.eb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(22835, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 22835, v172);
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
                        if (((int)(NativeSupport.raw(22836, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 22836, v197);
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
                        if (p_.eb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = p_.eb[0].getName();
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
                        if (p_.eb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = p_.eb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.fb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.fb[0][0];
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
                                if (((int)(NativeSupport.raw(22837, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 22837, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.fb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.fb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.fb[0].toString();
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
                        if (p_.class == 0) {
                            // goto LABEL_4;
                        }
                        if (p_.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = p_.b(&0x2351FC6766C8A);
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
            if (p_.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.eb == 0) {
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
        if (Class.eb == 0) {
            // goto LABEL_289;
        }
        Class.eb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3f3a5eb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 207) {
            if ((((int)v138) != 114) && (((int)v138) != 121)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 233) || (((int)v138) == 208)) {
            // label LABEL_11:
            if (p_.class == 0) {
                // goto LABEL_22;
            }
            if (p_.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (p_.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, p_.class, p_.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (p_.eb == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, p_.class, p_.eb);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (p_.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, p_.class, p_.a, arg4);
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
                        case 121:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 233:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 208:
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
        if (p_.class == 0) {
            // goto LABEL_22;
        }
        if (p_.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, p_.class, p_.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (p_.eb == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, p_.class, p_.eb);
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
        if (p_.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, p_.class, p_.a, arg4);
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
                                if (v138 == 107) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 198) {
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
        if (((int)(NativeSupport.raw(22838, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 22838, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(22841, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 22841, v110);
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
        if (((int)(NativeSupport.raw(22842, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 22842, v113);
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

    // native EA: 0x46ef3f3a7cd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = p_.a(arg0);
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

    // native EA: 0x46ef3f3a8350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (p_.class == 0) {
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
        if (p_.class == 0) {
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
        if (((int)(NativeSupport.raw(22839, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 22839, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(22840, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 22840, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(22843, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 22843, v79);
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
            super.<init>(v86, p_.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f3a9500  (()V)
    // lift confidence: low
    private static void _6bf44678166f1dcdd6071d42dbf2b3f2() {
        // assembly fallback; JNI calls observed: AllocObject x7, CallCharMethodA x2, CallNonvirtualVoidMethodA x6, CallObjectMethodA x11, CallStaticLongMethodA x1, CallStaticObjectMethodA x5, CallVoidMethodA x2, ExceptionCheck x132, GetArrayLength x113, GetPrimitiveArrayCritical x99, GetStaticLongField x1, NewByteArray x6, NewGlobalRef x11, NewLongArray x1, NewObjectArray x3, NewString x11, PopLocalFrame x1, ReleasePrimitiveArrayCritical x99, Se
        return;
    }

}
