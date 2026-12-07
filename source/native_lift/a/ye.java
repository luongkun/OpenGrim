package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ye
public class ye extends yn {

    private GLCapabilities R; // Lorg/lwjgl/opengl/GLCapabilities;
    private SY v; // La/SY;
    private ExecutorService o; // Ljava/util/concurrent/ExecutorService;
    private CompletableFuture P; // Ljava/util/concurrent/CompletableFuture;
    private long z; // J
    private long L; // J
    private GLCapabilities O; // Lorg/lwjgl/opengl/GLCapabilities;
    private static int u; // I
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] k; // [Ljava/lang/Object;
    private static String[] l; // [Ljava/lang/String;

    public ye() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42e03bc0  (()I)
    // lift confidence: low
    public int z() {
            long v6;
            long v7;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v23;
            long v25;
            long v32;
            long v34;
            long v38;
            long v42;
            long v44;
            long v47;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v67;
            long v71;
            long v72;
            long v76;
            long v78;
            long v85;
            long v90;
            long v93;
            long v101;
            long v103;
            long v109;
            long v113;
            long v116;
            long v120;
            long v121;

        if (((int)(NativeSupport.raw(2321, v120))) != 0) {
            // goto LABEL_5;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (lookup == 0) {
            // goto LABEL_19;
        }
        v23 = Object.lookup();
        // goto LABEL_19;
        v6 = env;
        if (Class.class == 0) {
            // goto LABEL_44;
        }
        v25 = NativeSupport.raw(a1, 3, Class.class, 0);
        v6 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v25, 0, MethodHandles.Lookup.class);
        v6 = env;
        if (String.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v25, 1, String.class);
        v6 = env;
        if (MethodType.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v25, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v32 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        // goto LABEL_19;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v34 = env;
        v116 = NativeSupport.raw(a1, "d");
        v121 = v23.findStatic();
        // goto LABEL_19;
        v6 = env;
        if (Class.class == 0) {
            // goto LABEL_44;
        }
        v38 = NativeSupport.raw(a1, 2, Class.class, 0, v116, v32);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v42 = env;
        if (Long.TYPE == 0) {
            // label LABEL_96:
            v21 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        v44 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v38[0] = v44;
        v38[1] = Long.TYPE;
        // label LABEL_19:
        v21 = NativeSupport.exceptionOccurred();
        // goto LABEL_45;
        v6 = env;
        if (Object.class == 0) {
            // label LABEL_44:
            v21 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        v49 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
        v49[0] = v23;
        v49[1] = "\u00e2";
        v49[2] = v47;
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_19;
        }
        v120 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_19;
        }
        v120 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v55 = NewGlobalRef(v120);
        v120 = sub_46EF4360ED20(a1, 2321, v55);
        // label LABEL_5:
        v6 = env;
        v7 = NativeSupport.raw(a1, 2, Object.class, 0);
        v13 = Long.valueOf();
        v7[0] = v13;
        v14 = Long.valueOf();
        v7[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = env;
        if (NativeSupport.hasException()) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            v42 = env;
            v113 = NativeSupport.raw(a1, PlatformEnum.class, PlatformEnum.WINDOWS);
            v42 = env;
            NativeSupport.raw(a1, v18, v113);
            return 0;
            // goto LABEL_96;
        }
        // goto LABEL_19;
        // goto LABEL_44;
        v21 = NativeSupport.raw(a1);
        // label LABEL_45:
        v58 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        if ((NativeSupport.raw(a1, v21, RuntimeException.class)) == 0) {
            // label LABEL_60:
            v72 = env;
            // goto LABEL_61;
        }
        if (((int)(NativeSupport.raw(2323, v120))) == 0) {
            v76 = Object.lookup();
            return 0;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v85 = MethodType.methodType();
            return 0;
            v76.findStatic();
            return 0;
            v90 = new Class[3];
            v93 = env;
            NativeSupport.raw(a1, v90, 0, Object.class);
            v90[1] = Long.TYPE;
            v90[2] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v76;
            v103[1] = "\u00e2";
            v103[2] = v101;
            v120 = InternalUtil.invokeMethodHandle();
            v120 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(a1, 2323, v109);
        }
        v60 = new Object[3];
        v60[0] = v21;
        v66 = Long.valueOf();
        v60[1] = v66;
        v67 = Long.valueOf();
        v60[2] = v67;
        v71 = InternalUtil.invokeSpread();
        if (v71 != 0) {
            v72 = env;
            // label LABEL_61:
            NativeSupport.raw(a1, v71);
            return 0;
        }
    }

    // native EA: 0x46ef42e04f60  (()Z)
    // lift confidence: medium
    public boolean i() {
        return true;
    }

    // native EA: 0x46ef42e04f70  ((J)J)
    // lift confidence: medium
    public long R(long arg0) {
            long v17;
            long v21;
            long v25;
            long v29;
            long v35;
            long v39;
            long v43;
            long v47;
            long v50;
            long v54;
            long v58;
            long v62;
            long v70;
            long v72;
            long v78;
            long v87;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v112;
            long v121;
            long v128;
            long v130;
            long v136;
            long v138;
            long v140;
            long v147;
            long v156;
            long v163;
            long v165;
            long v169;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;

        v177 = GLFW.glfwGetCurrentContext();
        self.L = v177;
        v177 = GL.getCapabilities();
        self.O = v177;
        v176 = 22637;
        v178 = ye.b ^ 0x71D847062AAF;
        v177 = ye.b ^ 0x6FCB9D4F1F43B40F;
        if (((int)(NativeSupport.raw(2322, v174))) == 0) {
            v70 = Object.lookup();
            return 0L;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v78 = MethodType.methodType();
            return 0L;
            v180 = v70.findStatic();
            v87 = new Class[2];
            v87[0] = Integer.TYPE;
            v87[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v70;
            v96[1] = "k";
            v96[2] = v94;
            v174 = InternalUtil.invokeMethodHandle();
            v174 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(env, 2322, v102);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v176 = v29.intValue();
        v177 = 1;
        GLFW.glfwWindowHint(v176);
        v176 = 1669;
        v178 = ye.b ^ 0x71D847062AAF;
        v177 = ye.b ^ 0x7FA2CEE9074C6AE2;
        if (((int)(NativeSupport.raw(2324, v174))) == 0) {
            v104 = Object.lookup();
            return 0L;
            v106 = new Class[3];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v112 = MethodType.methodType();
            return 0L;
            v180 = v104.findStatic();
            v121 = new Class[2];
            v121[0] = Integer.TYPE;
            v121[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v104;
            v130[1] = "k";
            v130[2] = v128;
            v174 = InternalUtil.invokeMethodHandle();
            v174 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(env, 2324, v136);
        }
        v35 = new Object[2];
        v39 = Integer.valueOf();
        v35[0] = v39;
        v43 = Long.valueOf();
        v35[1] = v43;
        v47 = InternalUtil.invokeSpread();
        v176 = v47.intValue();
        v177 = 3373;
        v179 = ye.b ^ 0x71D847062AAF;
        v178 = ye.b ^ 0x3641D3BEC96B614B;
        if (((int)(NativeSupport.raw(2325, v174))) == 0) {
            v138 = Object.lookup();
            return 0L;
            v140 = new Class[3];
            v140[0] = MethodHandles.Lookup.class;
            v140[1] = String.class;
            v140[2] = MethodType.class;
            v147 = MethodType.methodType();
            return 0L;
            v175 = v138.findStatic();
            v156 = new Class[2];
            v156[0] = Integer.TYPE;
            v156[1] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v138;
            v165[1] = "k";
            v165[2] = v163;
            v174 = InternalUtil.invokeMethodHandle();
            v174 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(env, 2325, v169);
        }
        v50 = new Object[2];
        v54 = Integer.valueOf();
        v50[0] = v54;
        v58 = Long.valueOf();
        v50[1] = v58;
        v62 = InternalUtil.invokeSpread();
        v177 = v62.intValue();
        GLFW.glfwWindowHint(v176);
    }

    // native EA: 0x46ef42e07090  ((IILjava/lang/CharSequence;J)J)
    // lift confidence: low
    public long Z(int arg0, int arg1, CharSequence arg2, long arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            int v38;
            long v42;
            long v46;
            long v52;
            long v53;
            long v57;
            long v60;
            long v63;
            long v71;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v98;
            int v102;
            long v112;
            long v113;
            long v116;
            long v118;
            long v123;
            long v124;
            long v128;
            long v129;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v163;
            long v168;
            long v170;
            long v177;
            long v179;
            long v186;
            long v191;
            long v194;
            long v196;
            long v202;
            long v204;
            long v206;
            long v209;
            long v213;
            long v221;
            long v225;
            long v230;
            long v233;
            long v235;
            long v241;
            long v243;
            long v247;
            long v253;
            long v254;
            long v259;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;

        v13 = ye.b ^ 0x533CB0B80175;
        v267.m256i_i64[0] = v13;
        if (((int)(NativeSupport.raw(2326, v269))) == 0) {
            v60 = Object.lookup();
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v71 = MethodType.methodType();
            v60.findStatic();
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v60;
            v89[1] = "\u00e2";
            v89[2] = v87;
            v269 = InternalUtil.invokeMethodHandle();
            v269 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v269);
            v269 = sub_46EF4360ED20(a1, 2326, v95);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v266 = v25.intValue();
        v267.m256i_i64[0] = 0;
        GLFW.glfwMakeContextCurrent(v267);
        v267.m256i_i32[0] = arg0;
        v267.m256i_i32[2] = arg1;
        *(v267.m256i_u64[2]) = __PAIR128__(arg3, arg2);
        if (self != 0) {
            v266 = super.Z(v267);
            v267.m256i_i64[0] = self;
            if (self == 0) {
                v112 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_246;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
            }
            if (ye.class == 0) {
                // goto LABEL_119;
            }
            if (self.L == 0) {
                // goto LABEL_119;
            }
            v267.m256i_i64[0] = v267.m256i_i64[0].L;
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v267.m256i_i64[1] = self;
            if (self == 0) {
                v112 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_246;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
            }
            if (self.O == 0) {
                // goto LABEL_119;
            }
            v267.m256i_i64[1] = v267.m256i_i64[1].O;
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v267.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_119;
            }
            v267.m256i_i64[2] = new Object[v267.m256i_u32[4]];
            if (v267.m256i_i64[2] == 0) {
                // goto LABEL_119;
            }
            *(v267.m256i_u64[2]) = *(v267.m256i_u64[1]);
            v38 = *(v267.m256i_u64[2]);
            v267.m256i_i64[1] = v267.m256i_i64[3];
            v267.m256i_i64[2] = v267.m256i_i64[3];
            v268 = 1;
            v267.m256i_i64[3] = v268;
            if (v267.m256i_i64[1] != 0) {
                *((v38) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                *(v267.m256i_u64[1]) = *v267.m256i_i8;
                v267.m256i_i64[0] = v267.m256i_i64[2];
                *(v267.m256i_u64[2]) = *(v267.m256i_u64[1]);
                v267.m256i_i64[1] = v267.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                v42 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_247;
                }
                v267.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v267.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v267.m256i_i32[6] = 0;
                v267.m256i_i64[2] = v267.m256i_i64[3];
                v267.m256i_i64[3] = v267.m256i_i64[2];
                v267.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (ye.class == 0) {
                    // goto LABEL_119;
                }
                if (self.a == 0) {
                    // goto LABEL_119;
                }
                self.a(v267);
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v267.m256i_i64[0] = 0xF9EEF01C634333E3;
                v267.m256i_i64[1] = v13;
                if (((int)(NativeSupport.raw(2329, v269))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_119;
                    }
                    if (lookup == 0) {
                        // goto LABEL_119;
                    }
                    v168 = Object.lookup();
                    // goto LABEL_119;
                    v42 = env;
                    if (Class.class == 0) {
                        // goto LABEL_247;
                    }
                    v170 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v42 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_247;
                    }
                    NativeSupport.raw(a1, v170, 0, MethodHandles.Lookup.class);
                    v42 = env;
                    if (String.class == 0) {
                        // goto LABEL_247;
                    }
                    NativeSupport.raw(a1, v170, 1, String.class);
                    v42 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_247;
                    }
                    NativeSupport.raw(a1, v170, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_119;
                    }
                    v177 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    // goto LABEL_119;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_119;
                    }
                    v179 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_248;
                    }
                    NativeSupport.raw(a1, "d");
                    v168.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_119;
                    }
                    v112 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_246;
                    }
                    v270 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v42 = env;
                    if (Class.class == 0) {
                        // goto LABEL_247;
                    }
                    v186 = NativeSupport.raw(a1, 2, Class.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_119;
                    }
                    v112 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_246;
                    }
                    v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v186[0] = v191;
                    v186[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_119;
                    }
                    v194 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    v42 = env;
                    if (Object.class == 0) {
                        // goto LABEL_247;
                    }
                    v196 = NativeSupport.raw(a1, 3, Object.class, 0, v186, v177);
                    v196[0] = v168;
                    v196[1] = "\u00e2";
                    v196[2] = v194;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_119;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_119;
                    }
                    v269 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_119;
                    }
                    v269 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    v202 = NewGlobalRef(v269);
                    v269 = sub_46EF4360ED20(a1, 2329, v202);
                }
                v42 = env;
                if (Object.class == 0) {
                    // goto LABEL_247;
                }
                v46 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_119;
                }
                v52 = Long.valueOf();
                v46[0] = v52;
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v53 = Long.valueOf();
                v46[1] = v53;
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_119;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_119;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_119;
                }
                v57 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_119;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_119;
                }
                v267.m256i_i32[0] = (int)(v57.booleanValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (v267.m256i_i32[0] != 0) {
                    return 0L;
                }
                v267.m256i_i32[0] = v266 + 1;
                v267.m256i_i64[1] = 0xF9EF5F136EC27233;
                v267.m256i_i64[2] = v13;
                if (((int)(NativeSupport.raw(2330, v269))) != 0) {
                    // goto LABEL_231;
                }
                if (Object.class == 0) {
                    // goto LABEL_119;
                }
                if (lookup == 0) {
                    // goto LABEL_119;
                }
                v204 = Object.lookup();
                // goto LABEL_119;
                v42 = env;
                if (Class.class == 0) {
                    // goto LABEL_247;
                }
                v206 = NativeSupport.raw(a1, 3, Class.class, 0);
                v42 = env;
                // label LABEL_247:
                v113 = NativeSupport.raw(a1);
                // goto LABEL_120;
                NativeSupport.raw(a1, v206, 2, v209);
                if (methodType == 0) {
                    // goto LABEL_119;
                }
                v213 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v179 = env;
                NativeSupport.raw(a1, "d");
                v204.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (Void.class == 0) {
                    // goto LABEL_119;
                }
                v112 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v42 = env;
                if (Class.class == 0) {
                    // goto LABEL_247;
                }
                v221 = NativeSupport.raw(a1, 3, Class.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_119;
                }
                v112 = env;
                v225 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v221[0] = v225;
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                v112 = env;
                v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v221[1] = v230;
                v221[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_119;
                }
                v233 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v42 = env;
                v235 = NativeSupport.raw(a1, 3, Object.class, 0, v221, v213);
                v235[0] = v204;
                v235[1] = "\u00e2";
                v235[2] = v233;
                if (InternalUtil.class == 0) {
                    // goto LABEL_119;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_119;
                }
                v269 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_119;
                }
                v269 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v241 = NewGlobalRef(v269);
                v269 = sub_46EF4360ED20(a1, 2330, v241);
                // label LABEL_231:
                v42 = env;
                v243 = NativeSupport.raw(a1, 3, Object.class, 0);
                v247 = Integer.valueOf();
                v243[0] = v247;
                v253 = Long.valueOf();
                v243[1] = v253;
                v254 = Long.valueOf();
                v243[2] = v254;
                InternalUtil.invokeSpread();
                v259 = env;
                if (NativeSupport.hasException()) {
                    v113 = NativeSupport.raw(a1);
                    // goto LABEL_120;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return 0L;
                }
                // label LABEL_119:
                v113 = NativeSupport.exceptionOccurred();
                // goto LABEL_120;
                // goto LABEL_247;
                // goto LABEL_247;
                // label LABEL_246:
                v113 = NativeSupport.raw(a1);
                // goto LABEL_120;
                // label LABEL_248:
                v113 = NativeSupport.raw(a1);
                // label LABEL_120:
                v116 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v113, RuntimeException.class)) != 0) {
                        v267.m256i_i64[0] = 0xF9EE16D4A8468A7B;
                        v267.m256i_i64[1] = v13;
                        if (((int)(NativeSupport.raw(2332, v269))) == 0) {
                            v132 = Object.lookup();
                            return 0L;
                            v134 = new Class[3];
                            v134[0] = MethodHandles.Lookup.class;
                            v134[1] = String.class;
                            v134[2] = MethodType.class;
                            v141 = MethodType.methodType();
                            return 0L;
                            v132.findStatic();
                            return 0L;
                            v146 = new Class[3];
                            v146[0] = Object.class;
                            v146[1] = Long.TYPE;
                            v146[2] = Long.TYPE;
                            v155 = MethodType.methodType();
                            v157 = new Object[3];
                            v157[0] = v132;
                            v157[1] = "\u00e2";
                            v157[2] = v155;
                            v269 = InternalUtil.invokeMethodHandle();
                            v269 = InternalUtil.spreadOf();
                            v163 = NewGlobalRef(v269);
                            v269 = sub_46EF4360ED20(a1, 2332, v163);
                        }
                        v118 = new Object[3];
                        v118[0] = v113;
                        v123 = Long.valueOf();
                        v118[1] = v123;
                        v124 = Long.valueOf();
                        v118[2] = v124;
                        v128 = InternalUtil.invokeSpread();
                        if (v128 != 0) {
                            // goto LABEL_133;
                        }
                        // goto LABEL_168;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v129 = env;
                // goto LABEL_136;
            }
            v112 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_119;
            // goto LABEL_246;
        } else {
            v97 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_90;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v97 = env;
        // label LABEL_90:
        v98 = NativeSupport.raw(a1);
        v267.m256i_i64[0] = self;
        v267.m256i_i64[0] = v267.m256i_i64[0].L;
        v267.m256i_i64[1] = self;
        v267.m256i_i64[1] = v267.m256i_i64[1].O;
        v267.m256i_i32[4] = 2;
        v267.m256i_i64[2] = new Object[v267.m256i_u32[4]];
        if (v267.m256i_i64[2] != 0) {
            *(v267.m256i_u64[2]) = *(v267.m256i_u64[1]);
            v102 = *(v267.m256i_u64[2]);
            v267.m256i_i64[1] = v267.m256i_i64[3];
            v267.m256i_i64[2] = v267.m256i_i64[3];
            v268 = 1;
            v267.m256i_i64[3] = v268;
            if (v267.m256i_i64[1] != 0) {
                *((v102) + 1)[0] = /*value unresolved*/ null;
                *(v267.m256i_u64[1]) = *v267.m256i_i8;
                v267.m256i_i64[0] = v267.m256i_i64[2];
                *(v267.m256i_u64[2]) = *(v267.m256i_u64[1]);
                v267.m256i_i64[1] = v267.m256i_i64[3];
                v267.m256i_i64[2] = Long.valueOf(v267.m256i_u64[2]);
                v267.m256i_i32[6] = 0;
                v267.m256i_i64[2] = v267.m256i_i64[3];
                v267.m256i_i64[3] = v267.m256i_i64[2];
                v267.m256i_i64[1][0] = /*value unresolved*/ null;
                self.a(v267);
                if (v98 != 0) {
                    // label LABEL_133:
                    v129 = env;
                    // label LABEL_136:
                    NativeSupport.raw(a1, v98);
                    return 0L;
                }
            }
            // label LABEL_168:
        }
    }

    // native EA: 0x46ef42e0a300  ((J)Z)
    // lift confidence: low
    public boolean w(long arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            boolean v24;
            long v27;
            long v29;
            long v36;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v66;
            long v67;
            long v73;
            long v74;
            long v78;
            long v88;
            long v91;
            long v93;
            long v94;
            long v99;
            long v100;
            long v104;
            long v107;
            long v108;
            long v111;
            long v114;
            long v119;
            long v120;
            long v124;
            long v125;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v142;
            long v144;
            long v151;
            long v153;
            long v154;
            long v156;
            long v158;
            long v165;
            long v169;
            long v172;
            long v178;
            long v181;
            long v183;
            long v189;
            long v191;
            long v198;
            long v200;
            long v206;
            long v207;
            long v212;
            long v214;
            long v217;
            long v218;
            long v220;
            long v225;
            long v234;
            long v236;
            long v242;
            long v244;
            long v248;
            long v254;
            long v258;
            long v259;
            long v262;
            long v263;
            long v267;
            long v271;
            long v275;
            long v281;
            long v282;
            long v285;
            long v287;
            long v294;
            long v296;
            long v300;
            long v305;
            long v307;
            long v310;
            long v312;
            long v318;
            long v320;
            long v322;
            long v329;
            long v331;
            long v339;
            long v344;
            long v346;
            long v348;
            long v354;
            long v366;
            long v369;
            long v371;
            long v378;
            long v384;
            long v392;
            long v394;
            long v400;
            long v402;
            long v406;
            long v410;
            long v414;
            long v421;
            long v423;
            long v429;
            long v437;
            long v443;
            long v446;
            long v448;
            long v454;
            long v456;
            long v461;
            long v462;
            long v467;
            long v476;
            long v479;
            long v481;
            long v487;
            long v494;
            long v502;
            long v504;
            long v510;
            long v512;
            long v516;
            long v520;
            long v524;
            long v543;
            long v546;
            long v548;
            long v555;
            long v561;
            long v569;
            long v571;
            long v577;
            long v579;
            long v583;
            long v587;
            long v591;
            long v595;
            long v596;
            long v599;
            long v608;
            long v609;
            long v611;
            long v612;

        v10 = ye.b ^ 0x551E6F3AE60A;
        if (((int)(NativeSupport.raw(2327, v609))) == 0) {
            v27 = Object.lookup();
            return false;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            v27.findStatic();
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v27;
            v55[1] = "\u00e2";
            v55[2] = v53;
            v609 = InternalUtil.invokeMethodHandle();
            v609 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v609);
            v609 = sub_46EF4360ED20(a1, 2327, v61);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = ((int)(v22.intValue())) == 0;
        if (!v24) {
            // label LABEL_18:
            // goto LABEL_21;
            return false;
        }
        if (yn.class == 0) {
            // goto LABEL_100;
        }
        if (yn.class == 0) {
            // goto LABEL_100;
        }
        if (self.w == 0) {
            // goto LABEL_100;
        }
        if (self == 0) {
            v107 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_100;
            // goto LABEL_233;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_100:
            v108 = NativeSupport.exceptionOccurred();
            // goto LABEL_101;
        }
        if (((int)(NativeSupport.raw(2328, v609))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_100;
            }
            if (lookup == 0) {
                // goto LABEL_100;
            }
            v156 = Object.lookup();
            // goto LABEL_100;
            v66 = env;
            if (Class.class == 0) {
                // goto LABEL_177;
            }
            v158 = NativeSupport.raw(a1, 3, Class.class, 0);
            v66 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_177;
            }
            NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
            v66 = env;
            if (String.class == 0) {
                // goto LABEL_177;
            }
            NativeSupport.raw(a1, v158, 1, String.class);
            v66 = env;
            if (MethodType.class == 0) {
                // goto LABEL_177;
            }
            NativeSupport.raw(a1, v158, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_100;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (ye.class == 0) {
                // goto LABEL_100;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_100;
            }
            v169 = env;
            if (self.findStatic == 0) {
                v108 = NativeSupport.raw(a1);
                // goto LABEL_101;
            }
            v595 = NativeSupport.raw(a1, "d");
            v612 = v156.findStatic();
            // goto LABEL_100;
            v66 = env;
            if (Class.class == 0) {
                // goto LABEL_177;
            }
            v172 = NativeSupport.raw(a1, 2, Class.class, 0, v595, v165);
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            v107 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_233;
            }
            v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v172[0] = v178;
            v172[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_100;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v66 = env;
            if (Object.class == 0) {
                // label LABEL_177:
                v108 = NativeSupport.raw(a1);
                // goto LABEL_101;
            }
            v183 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
            v183[0] = v156;
            v183[1] = "\u00e2";
            v183[2] = v181;
            if (InternalUtil.class == 0) {
                // goto LABEL_100;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_100;
            }
            v609 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_100;
            }
            v609 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v189 = NewGlobalRef(v609);
            v609 = sub_46EF4360ED20(a1, 2328, v189);
        }
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_177;
        }
        v67 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_100;
        }
        v73 = Long.valueOf();
        v67[0] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v74 = Long.valueOf();
        v67[1] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_100;
        }
        v78 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        // goto LABEL_67;
        v107 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_233:
            v108 = NativeSupport.raw(a1);
            // label LABEL_101:
            v111 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v108, RuntimeException.class)) != 0) {
                    // label LABEL_103:
                    // label LABEL_104:
                    if (((int)(NativeSupport.raw(2333, v609))) == 0) {
                        v142 = Object.lookup();
                        return false;
                        v144 = new Class[3];
                        v144[0] = MethodHandles.Lookup.class;
                        v144[1] = String.class;
                        v144[2] = MethodType.class;
                        v151 = MethodType.methodType();
                        return false;
                        v142.findStatic();
                        return false;
                        v225 = new Class[3];
                        v225[0] = Object.class;
                        v225[1] = Long.TYPE;
                        v225[2] = Long.TYPE;
                        v234 = MethodType.methodType();
                        v236 = new Object[3];
                        v236[0] = v142;
                        v236[1] = "\u00e2";
                        v236[2] = v234;
                        v609 = InternalUtil.invokeMethodHandle();
                        v609 = InternalUtil.spreadOf();
                        v242 = NewGlobalRef(v609);
                        v609 = sub_46EF4360ED20(a1, 2333, v242);
                    }
                    v114 = new Object[3];
                    v114[0] = v108;
                    v119 = Long.valueOf();
                    v114[1] = v119;
                    v120 = Long.valueOf();
                    v114[2] = v120;
                    v124 = InternalUtil.invokeSpread();
                    if (v124 == 0) {
                        // goto LABEL_619;
                    }
                    v125 = env;
                    // label LABEL_119:
                    NativeSupport.raw(a1);
                    return false;
                }
                if ((v108 instanceof RuntimeException) == 0) {
                    // label LABEL_118:
                    v125 = env;
                    // goto LABEL_119;
                }
                if (((int)(NativeSupport.raw(2331, v609))) != 0) {
                    // label LABEL_122:
                    v128 = env;
                    v129 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v129[0] = v108;
                    if (Long.class == 0) {
                        // goto LABEL_149;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_149;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_149;
                    }
                    v135 = Long.valueOf();
                    v129[1] = v135;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    v136 = Long.valueOf();
                    v129[2] = v136;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_149;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_149;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_149;
                    }
                    v140 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    if (v140 != 0) {
                        Throw();
                        // label LABEL_149:
                        v154 = NativeSupport.exceptionOccurred();
                        // goto LABEL_198;
                    }
                    v244 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_149;
                    v154 = NativeSupport.raw(a1);
                    // label LABEL_198:
                    v220 = env;
                    if (RuntimeException.class != 0) {
                        if ((NativeSupport.raw(a1, v154, RuntimeException.class)) != 0) {
                            // goto LABEL_103;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_118;
                    // label LABEL_197:
                    v154 = NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                if (Object.class == 0) {
                    // goto LABEL_149;
                }
                if (lookup == 0) {
                    // goto LABEL_149;
                }
                v153 = Object.lookup();
                // goto LABEL_149;
                v128 = env;
                if (Class.class == 0) {
                    // goto LABEL_197;
                }
                v191 = NativeSupport.raw(a1, 3, Class.class, 0);
                v128 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v191, 0, MethodHandles.Lookup.class);
                v128 = env;
                if (String.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v191, 1, String.class);
                v128 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v191, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_149;
                }
                v198 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_149;
                }
                // goto LABEL_149;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_149;
                }
                v200 = env;
                if (self.findStatic == 0) {
                    v154 = NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                v596 = NativeSupport.raw(a1, "d");
                v153.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_149;
                }
                v206 = env;
                v207 = NativeSupport.raw(a1, 3, Class.class, 0, v596, v198);
                v206 = env;
                NativeSupport.raw(a1, v207, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_196;
                }
                v212 = env;
                if (Long.TYPE == 0) {
                    v218 = NativeSupport.raw(a1);
                    // goto LABEL_242;
                }
                v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v207[1] = v214;
                v207[2] = Long.TYPE;
                // label LABEL_196:
                // label LABEL_242:
                if ((v218 instanceof RuntimeException) == 0) {
                    v125 = env;
                    // goto LABEL_119;
                }
                // goto LABEL_104;
                v206 = env;
                v248 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                v248[0] = v153;
                v248[1] = "\u00e2";
                v248[2] = v217;
                v609 = InternalUtil.invokeMethodHandle();
                v609 = InternalUtil.spreadOf();
                v254 = NewGlobalRef(v609);
                v609 = sub_46EF4360ED20(a1, 2331, v254);
                // goto LABEL_122;
                // goto LABEL_196;
                v218 = NativeSupport.raw(a1);
                // goto LABEL_242;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_118;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        // label LABEL_67:
        if (ye.class == 0) {
            // goto LABEL_100;
        }
        if (self.v == 0) {
            // goto LABEL_100;
        }
        v218.v = 0x1E9110F677C46D04;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (self == 0) {
            v107 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_233;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (self.v == 0) {
            return false;
        }
        GLFW.glfwMakeContextCurrent(arg0);
        if (GL.class == 0) {
            // goto LABEL_80;
        }
        if (GL.class == 0) {
            // goto LABEL_80;
        }
        if (GL.createCapabilities == 0) {
            // goto LABEL_80;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (self == 0) {
            v285 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
        }
        if (ye.class == 0) {
            // goto LABEL_80;
        }
        if (self.R == 0) {
            // goto LABEL_80;
        }
        self.R = GL.createCapabilities();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (((int)(NativeSupport.raw(2334, v609))) != 0) {
            // goto LABEL_255;
        }
        if (Object.class == 0) {
            // goto LABEL_80;
        }
        if (lookup == 0) {
            // goto LABEL_80;
        }
        v320 = Object.lookup();
        // goto LABEL_80;
        v262 = env;
        if (Class.class == 0) {
            // goto LABEL_338;
        }
        v322 = NativeSupport.raw(a1, 3, Class.class, 0);
        v262 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v322, 0, MethodHandles.Lookup.class);
        v262 = env;
        if (String.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v322, 1, String.class);
        v262 = env;
        if (MethodType.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v322, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_80;
        }
        v329 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        // goto LABEL_80;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_80;
        }
        v331 = env;
        if (self.findStatic == 0) {
            v88 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        NativeSupport.raw(a1, "a");
        v612 = v320.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Integer.class == 0) {
            // goto LABEL_80;
        }
        v285 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_337;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v262 = env;
        if (Class.class == 0) {
            // goto LABEL_338;
        }
        v339 = NativeSupport.raw(a1, 2, Class.class, 0);
        v339[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        v285 = env;
        if (Long.TYPE == 0) {
            // label LABEL_337:
            v88 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        v344 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v339[1] = v344;
        if (MethodType.class == 0) {
            // goto LABEL_80;
        }
        v346 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v262 = env;
        if (Object.class == 0) {
            // goto LABEL_338;
        }
        v348 = NativeSupport.raw(a1, 3, Object.class, 0, v339, v329);
        v348[0] = v320;
        v348[1] = "k";
        v348[2] = v346;
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_80;
        }
        v609 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_80;
        }
        v609 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v354 = NewGlobalRef(v609);
        v609 = sub_46EF4360ED20(a1, 2334, v354);
        // label LABEL_255:
        v262 = env;
        if (Object.class == 0) {
            // goto LABEL_338;
        }
        v263 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_80;
        }
        if (Integer.class == 0) {
            // goto LABEL_80;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_80;
        }
        v267 = Integer.valueOf();
        v263[0] = v267;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_80;
        }
        v271 = Long.valueOf();
        v263[1] = v271;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_80;
        }
        v275 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Integer.class == 0) {
            // goto LABEL_80;
        }
        if (self.intValue == 0) {
            // goto LABEL_80;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (GLFW.class == 0) {
            // goto LABEL_80;
        }
        if (GLFW.class == 0) {
            // goto LABEL_80;
        }
        v262 = env;
        if (GLFW.glfwGetWindowAttrib == 0) {
            // label LABEL_338:
            v88 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_80:
            v88 = NativeSupport.exceptionOccurred();
            // label LABEL_81:
            v91 = env;
            if (RuntimeException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_461;
            }
            if ((NativeSupport.raw(a1, v88, RuntimeException.class)) == 0) {
                // goto LABEL_461;
            }
            if (((int)(NativeSupport.raw(2337, v609))) != 0) {
                // goto LABEL_84;
            }
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            if (lookup == 0) {
                // goto LABEL_249;
            }
            v258 = Object.lookup();
            // goto LABEL_249;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_459;
            }
            v287 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_459;
            }
            NativeSupport.raw(a1, v287, 0, MethodHandles.Lookup.class);
            v93 = env;
            if (String.class == 0) {
                // goto LABEL_459;
            }
            NativeSupport.raw(a1, v287, 1, String.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_459;
            }
            NativeSupport.raw(a1, v287, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_249;
            }
            v294 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            // goto LABEL_249;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_249;
            }
            v296 = env;
            v599 = NativeSupport.raw(a1, "d");
            v612 = v258.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (RuntimeException.class == 0) {
                // goto LABEL_249;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_459;
            }
            v300 = NativeSupport.raw(a1, 3, Class.class, 0, v599, v294);
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_459;
            }
            NativeSupport.raw(a1, v300, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            v305 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_545;
            }
            v307 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v300[1] = v307;
            v300[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            v310 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v93 = env;
            if (Object.class == 0) {
                // label LABEL_459:
                v259 = NativeSupport.raw(a1);
                // goto LABEL_460;
            }
            v312 = NativeSupport.raw(a1, 3, Object.class, 0, v300);
            v312[0] = v258;
            v312[1] = "\u00e2";
            v312[2] = v310;
            if (InternalUtil.class == 0) {
                // goto LABEL_249;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_249;
            }
            v609 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_249;
            }
            v609 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v318 = NewGlobalRef(v609);
            v609 = sub_46EF4360ED20(a1, 2337, v318);
            // label LABEL_84:
            v93 = env;
            v94 = NativeSupport.raw(a1, 3, Object.class, 0);
            v94[0] = v88;
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_249;
            }
            v99 = Long.valueOf();
            v94[1] = v99;
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v100 = Long.valueOf();
            v94[2] = v100;
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_249;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_249;
            }
            v104 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (v104 != 0) {
                Throw();
                // goto LABEL_249;
            }
            v305 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_249;
            // label LABEL_545:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_460;
            // goto LABEL_459;
            // label LABEL_544:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_460;
        }
        v24 = ((int)v104) == 1;
        if (v24) {
            if (self == 0) {
                v281 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_280:
                    v282 = NativeSupport.raw(a1);
                    self = 0;
                    // label LABEL_535:
                    // label LABEL_462:
                    if (self == 0) {
                    }
                    return false;
                    v608 = 1;
                    if (self.O != 0) {
                        self.O[0] = /*value unresolved*/ null;
                        v476 = Long.valueOf(1.L);
                        1.L[0] = /*value unresolved*/ null;
                        self.a(1.L);
                        if (((int)(NativeSupport.raw(2341, v609))) == 0) {
                            v479 = Object.lookup();
                            return false;
                            v481 = new Class[3];
                            v481[0] = MethodHandles.Lookup.class;
                            v481[1] = String.class;
                            v481[2] = MethodType.class;
                            v487 = MethodType.methodType();
                            return false;
                            v611 = v479.findStatic();
                            v494 = new Class[2];
                            v494[0] = Integer.TYPE;
                            v494[1] = Long.TYPE;
                            v502 = MethodType.methodType();
                            v504 = new Object[3];
                            v504[0] = v479;
                            v504[1] = "y";
                            v504[2] = v502;
                            v609 = InternalUtil.invokeMethodHandle();
                            v609 = InternalUtil.spreadOf();
                            v510 = NewGlobalRef(v609);
                            v609 = sub_46EF4360ED20(a1, 2341, v510);
                        }
                        v512 = new Object[2];
                        v516 = Integer.valueOf();
                        v512[0] = v516;
                        v520 = Long.valueOf();
                        v512[1] = v520;
                        v524 = InternalUtil.invokeSpread();
                        if (self == 0) {
                        }
                        self.L = v524.longValue();
                        self = self;
                        if (self == 0) {
                        }
                        self.O = v524.longValue();
                        if (v282 != 0) {
                            v125 = env;
                            // goto LABEL_119;
                        }
                    }
                    // label LABEL_620:
                    return false;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    v281 = env;
                    // goto LABEL_280;
                }
            }
            if (ye.class == 0) {
                // goto LABEL_249;
            }
            if (self.v == 0) {
                // goto LABEL_249;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (((int)(NativeSupport.raw(2339, v609))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_249;
                }
                if (lookup == 0) {
                    // goto LABEL_249;
                }
                v421 = Object.lookup();
                // goto LABEL_249;
                v93 = env;
                if (Class.class == 0) {
                    // goto LABEL_459;
                }
                v423 = NativeSupport.raw(a1, 3, Class.class, 0);
                v93 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_459;
                }
                NativeSupport.raw(a1, v423, 0, MethodHandles.Lookup.class);
                v93 = env;
                if (String.class == 0) {
                    // goto LABEL_459;
                }
                NativeSupport.raw(a1, v423, 1, String.class);
                v93 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_459;
                }
                NativeSupport.raw(a1, v423, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_249;
                }
                v429 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                // goto LABEL_249;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_249;
                }
                v296 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_544;
                }
                NativeSupport.raw(a1, "d");
                v612 = v421.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (Void.class == 0) {
                    // goto LABEL_249;
                }
                v305 = env;
                if (Void.TYPE == 0) {
                    // goto LABEL_545;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v93 = env;
                if (Class.class == 0) {
                    // goto LABEL_459;
                }
                v437 = NativeSupport.raw(a1, 3, Class.class, 0);
                v93 = env;
                if (Object.class == 0) {
                    // goto LABEL_459;
                }
                NativeSupport.raw(a1, v437, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_249;
                }
                v305 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_545;
                }
                v443 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v437[1] = v443;
                v437[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_249;
                }
                v446 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                v93 = env;
                if (Object.class == 0) {
                    // goto LABEL_459;
                }
                v448 = NativeSupport.raw(a1, 3, Object.class, 0, v437, v429);
                v448[0] = v421;
                v448[1] = "W";
                v448[2] = v446;
                if (InternalUtil.class == 0) {
                    // goto LABEL_249;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_249;
                }
                v609 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_249;
                }
                v609 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                v454 = NewGlobalRef(v609);
                v609 = sub_46EF4360ED20(a1, 2339, v454);
            }
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_459;
            }
            v456 = NativeSupport.raw(a1, 3, Object.class, 0);
            v456[0] = v282.v;
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_249;
            }
            v461 = Long.valueOf();
            v456[1] = v461;
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v462 = Long.valueOf();
            v456[2] = v462;
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_249;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_249;
            }
            InternalUtil.invokeSpread();
            v467 = env;
            if (NativeSupport.hasException()) {
                v259 = NativeSupport.raw(a1);
                // goto LABEL_460;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // label LABEL_249:
                v259 = NativeSupport.exceptionOccurred();
                // label LABEL_460:
                // label LABEL_461:
                // goto LABEL_462;
                // goto LABEL_535;
            }
            if (self == 0) {
            }
            if (self == 0) {
            }
            return false;
            v608 = 1;
            if (self.O != 0) {
                self.O[0] = /*value unresolved*/ null;
                v543 = Long.valueOf(self.L);
                self.L[0] = /*value unresolved*/ null;
                self.a(self.L);
                if (((int)(NativeSupport.raw(2340, v609))) == 0) {
                    v546 = Object.lookup();
                    return false;
                    v548 = new Class[3];
                    v548[0] = MethodHandles.Lookup.class;
                    v548[1] = String.class;
                    v548[2] = MethodType.class;
                    v555 = MethodType.methodType();
                    return false;
                    v611 = v546.findStatic();
                    v561 = new Class[2];
                    v561[0] = Integer.TYPE;
                    v561[1] = Long.TYPE;
                    v569 = MethodType.methodType();
                    v571 = new Object[3];
                    v571[0] = v546;
                    v571[1] = "y";
                    v571[2] = v569;
                    v609 = InternalUtil.invokeMethodHandle();
                    v609 = InternalUtil.spreadOf();
                    v577 = NewGlobalRef(v609);
                    v609 = sub_46EF4360ED20(a1, 2340, v577);
                }
                v579 = new Object[2];
                v583 = Integer.valueOf();
                v579[0] = v583;
                v587 = Long.valueOf();
                v579[1] = v587;
                v591 = InternalUtil.invokeSpread();
                if (self == 0) {
                }
                self.L = v591.longValue();
                // goto LABEL_18;
            }
            // label LABEL_619:
            // goto LABEL_620;
        }
        if (self == 0) {
        }
        if (self == 0) {
        }
        return false;
        v608 = 1;
        if (self.O == 0) {
            // goto LABEL_619;
        }
        self.O[0] = /*value unresolved*/ null;
        v366 = Long.valueOf(self.L);
        self.L[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_619;
        }
        self.a(self.L);
        if (((int)(NativeSupport.raw(2338, v609))) == 0) {
            v369 = Object.lookup();
            return false;
            v371 = new Class[3];
            v371[0] = MethodHandles.Lookup.class;
            v371[1] = String.class;
            v371[2] = MethodType.class;
            v378 = MethodType.methodType();
            return false;
            v611 = v369.findStatic();
            v384 = new Class[2];
            v384[0] = Integer.TYPE;
            v384[1] = Long.TYPE;
            v392 = MethodType.methodType();
            v394 = new Object[3];
            v394[0] = v369;
            v394[1] = "y";
            v394[2] = v392;
            v609 = InternalUtil.invokeMethodHandle();
            v609 = InternalUtil.spreadOf();
            v400 = NewGlobalRef(v609);
            v609 = sub_46EF4360ED20(a1, 2338, v400);
        }
        v402 = new Object[2];
        v406 = Integer.valueOf();
        v402[0] = v406;
        v410 = Long.valueOf();
        v402[1] = v410;
        v414 = InternalUtil.invokeSpread();
        self.L = v414.longValue();
        self = self;
        // label LABEL_21:
        self.O = v414.longValue();
    }

    // native EA: 0x46ef42e11aa0  (()V)
    // lift confidence: low
    public void d() {
            long v8;
            long v13;
            long v20;
            long v21;
            long v23;
            long v25;
            long v29;
            long v33;
            long v36;
            long v38;
            long v41;
            long v49;
            long v51;
            long v52;
            long v54;
            long v57;
            long v60;
            long v68;
            long v71;
            long v75;
            long v81;
            long v84;
            long v86;
            long v87;
            long v89;
            long v90;
            long v92;
            long v94;
            long v98;
            long v110;
            long v114;
            long v116;
            long v118;
            long v125;
            long v130;
            long v135;
            long v141;
            long v143;
            long v149;
            long v153;
            long v155;
            long v159;
            long v165;
            long v167;
            long v169;
            long v171;
            long v175;
            long v178;
            long v179;
            long v181;
            long v182;
            long v183;
            long v184;
            long v186;

        v8 = ye.b ^ 0xD5E8684D3C2;
        v179 = ye.b ^ 0xD5E8684D3C2;
        if (((int)(NativeSupport.raw(2335, v182))) == 0) {
            v36 = Object.lookup();
            return;
            v38 = new Class[1];
            v41 = env;
            NativeSupport.raw(a1, v38, 0);
            v186 = MethodType.methodType();
            v49 = new Class[1];
            v49[0] = Runnable.class;
            v167 = (int)(((int)(v49 >>> 32)) >>> 32);
            v51 = MethodType.methodType();
            v167 = 6;
            v52 = MethodHandleNatives.linkMethodHandleConstant();
            v54 = new Class[1];
            v54[0] = Runnable.class;
            v183 = MethodType.methodType();
            return;
            v57 = new Class[6];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v57[3] = MethodType.class;
            v57[4] = MethodHandle.class;
            v57[5] = MethodType.class;
            v68 = MethodType.methodType();
            return;
            v181 = v36.findStatic();
            return;
            v169 = new Class[0];
            v71 = MethodType.methodType();
            v75 = new Object[6];
            v75[0] = v36;
            v75[1] = "newThread";
            v75[2] = v71;
            v75[3] = v186;
            v75[4] = v52;
            v75[5] = v183;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 2335, v81);
        }
        new Object[0];
        v13 = InternalUtil.invokeSpread();
        v178 = Executors.newSingleThreadExecutor(v13);
        if (self == 0) {
        }
        self.o = v178;
        if (((int)(NativeSupport.raw(2336, v182))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_83;
            }
            if (lookup == 0) {
                // goto LABEL_83;
            }
            v183 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (Void.class == 0) {
                // goto LABEL_83;
            }
            v98 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_83;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_83;
            }
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (ye.class == 0) {
                // goto LABEL_83;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_83;
            }
            v84 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_84;
            }
            v181 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v110 = NativeSupport.raw(a1, 1, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            v98 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_168;
            }
            v114 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v110[0] = v114;
            if (MethodType.class == 0) {
                // goto LABEL_83;
            }
            v116 = MethodType.methodType();
            v118 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v175 = NativeSupport.raw(a1, "lambda$start$1");
            v125 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (Void.class == 0) {
                // goto LABEL_83;
            }
            v98 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v130 = NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_83;
            }
            v186 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (CallSite.class == 0) {
                // goto LABEL_83;
            }
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v135 = NativeSupport.raw(a1, 6, Class.class, 0, v130, ye.class, v175, v116);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_165;
            }
            NativeSupport.raw(a1, v135, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_165;
            }
            NativeSupport.raw(a1, v135, 2, MethodType.class);
            v135[3] = MethodType.class;
            v33 = env;
            // label LABEL_165:
            v86 = NativeSupport.raw(a1);
            // goto LABEL_85;
            NativeSupport.raw(a1, v135, 5, v141);
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_83;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_83;
            }
            v118 = env;
            if (self.findStatic == 0) {
                // label LABEL_111:
                v86 = NativeSupport.raw(a1);
                // goto LABEL_85;
            }
            v171 = NativeSupport.raw(a1, "metafactory");
            v181 = v183.findStatic();
            // goto LABEL_83;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v149 = NativeSupport.raw(a1, 2, Class.class, 0, v171, v143);
            v149[0] = ye.class;
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            v98 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_168;
            }
            v153 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v149[1] = v153;
            if (MethodType.class == 0) {
                // goto LABEL_83;
            }
            v155 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            v159 = NativeSupport.raw(a1, 6, Object.class, 0, v149);
            v159[0] = v183;
            v159[1] = "run";
            v159[2] = v155;
            v159[3] = v184;
            v159[4] = v125;
            v159[5] = v186;
            if (InternalUtil.class == 0) {
                // goto LABEL_83;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_83;
            }
            v182 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_83;
            }
            v182 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v165 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 2336, v165);
        }
        v20 = env;
        if (Object.class == 0) {
            v90 = NativeSupport.raw(a1);
            // label LABEL_94:
            v94 = env;
            if ((NativeSupport.raw(a1, v90, RuntimeException.class)) != 0) {
                // goto LABEL_118;
            }
            // goto LABEL_116;
            // label LABEL_115:
            NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        v21 = NativeSupport.raw(a1, 2, Object.class, 0);
        v21[0] = self;
        // label LABEL_88:
        v90 = NativeSupport.exceptionOccurred();
        // goto LABEL_94;
        v25 = v23.method();
        v21[1] = v25;
        if (NativeSupport.hasException()) {
            // label LABEL_83:
            v84 = env;
            // label LABEL_84:
            v86 = NativeSupport.raw(a1);
            // label LABEL_85:
            v89 = env;
            if (RuntimeException.class == 0) {
                NativeSupport.raw(a1);
            } else {
                if ((NativeSupport.raw(a1, v86, RuntimeException.class)) != 0) {
                    // label LABEL_92:
                    // goto LABEL_118;
                }
            }
            v92 = env;
            if ((NativeSupport.raw(a1, v86, Error.class)) == 0) {
                // goto LABEL_130;
            }
            // goto LABEL_92;
            // label LABEL_129:
            NativeSupport.raw(a1);
            // goto LABEL_130;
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
        v29 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (CompletableFuture.class == 0) {
            // goto LABEL_88;
        }
        v33 = env;
        v178 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.runAsync, v29);
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (self.join == 0) {
            // goto LABEL_83;
        }
        if (v178 != 0) {
            v178 = v178.join();
            return;
            // goto LABEL_83;
        }
        v98 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_83;
        // label LABEL_168:
        v86 = NativeSupport.raw(a1);
        // goto LABEL_85;
        // goto LABEL_165;
        v87 = NativeSupport.exceptionOccurred();
        v94 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_115;
        }
        if ((NativeSupport.raw(a1, v87, RuntimeException.class)) != 0) {
            // goto LABEL_92;
        }
        // label LABEL_116:
        v92 = env;
        if (Error.class == 0) {
            // goto LABEL_129;
        }
        if ((NativeSupport.raw(a1, v87, Error.class)) == 0) {
            // goto LABEL_130;
        }
        // label LABEL_118:
        if (v178 == 0) {
            // label LABEL_127:
            return;
        }
        v178 = v178.shutdownNow();
        self.o = 0;
        if (v87 == 0) {
            // goto LABEL_127;
        }
        // label LABEL_130:
        Throw(v87);
    }

    public boolean A() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public void n() {
        // non-native method; body present in original jar bytecode
    }

    public boolean n(GpuSurface arg0, GpuTextureView arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef42e13ab0  (()V)
    // lift confidence: low
    public void C() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v31;
            long v34;
            long v35;
            long v39;
            long v43;
            long v47;
            long v49;
            long v51;
            long v52;
            long v57;
            long v58;
            long v62;
            long v71;
            long v73;
            long v80;
            long v88;
            long v94;
            long v97;
            long v99;
            long v105;
            long v112;
            long v113;
            long v115;
            long v116;
            long v118;
            long v120;
            long v125;
            long v126;
            long v130;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v163;
            long v167;
            long v168;
            long v174;
            long v176;
            long v180;
            long v182;
            long v186;
            long v187;
            long v191;
            long v193;
            long v195;
            long v201;
            long v203;
            long v211;
            long v213;
            long v214;
            long v220;
            long v222;
            long v228;
            long v231;
            long v237;
            long v239;
            long v245;
            long v247;
            long v248;
            long v253;
            long v254;
            long v258;
            long v264;
            int v276;
            long v285;
            long v287;
            long v288;
            long v295;
            long v297;
            long v303;
            long v305;
            long v310;
            long v313;
            long v315;
            long v316;
            long v322;
            long v324;
            long v325;
            long v329;
            long v333;
            long v336;
            long v344;
            long v349;
            long v353;
            long v355;
            long v361;
            long v364;
            long v372;
            long v378;
            long v383;
            long v387;
            long v392;
            long v398;
            long v400;
            long v405;
            long v406;
            long v409;
            long v411;
            long v413;
            long v415;
            long v421;
            long v422;
            long v426;
            int v430;
            long v441;
            long v443;
            long v444;
            long v447;
            long v451;
            long v453;
            long v459;
            long v460;
            long v465;
            long v467;
            long v470;
            long v472;
            long v478;
            long v480;
            long v482;
            long v489;
            long v497;
            long v509;
            long v511;
            long v517;
            long v519;
            long v523;
            long v528;
            long v529;
            byte v533;
            long v534;
            long v536;
            long v538;
            long v544;
            long v545;
            long v549;
            long v551;
            long v554;
            long v556;
            long v563;
            long v568;
            long v577;
            long v579;
            long v589;
            long v590;
            long v597;
            long v600;
            long v601;
            long v602;
            long v603;
            long v604;
            long v605;
            long v607;
            long v608;
            long v609;

        v8 = ye.b ^ 0x52772C00A910;
        v601.m256i_i64[1] = 0x5D82F350D3B5;
        v601.m256i_i64[0] = v8;
        if (((int)(NativeSupport.raw(2342, v603))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            v71.findStatic();
            v88 = new Class[2];
            v94 = GetStaticObjectField(Long.class);
            v88[0] = v94;
            v88[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v71;
            v99[1] = "\u00e2";
            v99[2] = v97;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 2342, v105);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v600 = v20.intValue();
        v601.m256i_i64[0] = self;
        if (self == 0) {
        }
        v601.m256i_i64[0] = v601.m256i_i64[0].o;
        v601.m256i_i64[0] = 0;
        if (self != 0) {
        }
        self.o = v601.m256i_i64[0];
        v600 = v600;
        v601.m256i_i64[0] = self;
        if (self == 0) {
        }
        v601.m256i_i64[0] = v601.m256i_i64[0].P;
        *v601.m256i_i8 = (long)self;
        if (self != 0) {
            v31 = (long)self;
        } else {
            v31 = *v601.m256i_i8;
        }
        v31.P = *((v31) + 1);
        v601.m256i_i64[0] = self;
        if (self == 0) {
        }
        v601.m256i_i64[0] = v601.m256i_i64[0].z;
        v601.m256i_i32[0] = 4831;
        v601.m256i_i64[2] = v8;
        v601.m256i_i64[1] = ye.b ^ 0x1761FCBBCE10C836;
        if (((int)(NativeSupport.raw(2343, v603))) != 0) {
            // goto LABEL_35;
        }
        if (Object.class == 0) {
            // goto LABEL_127;
        }
        if (lookup == 0) {
            // goto LABEL_127;
        }
        v608 = Object.lookup();
        // goto LABEL_127;
        v167 = env;
        if (Class.class == 0) {
            // goto LABEL_204;
        }
        v168 = NativeSupport.raw(a1, 3, Class.class, 0);
        v167 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
        v167 = env;
        if (String.class == 0) {
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, v168, 1, String.class);
        v167 = env;
        if (MethodType.class == 0) {
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, v168, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_127;
        }
        v174 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        // goto LABEL_127;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_127;
        }
        v176 = env;
        if (self.findStatic == 0) {
            v112 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, aBxes);
        v604 = v608.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (Long.class == 0) {
            // goto LABEL_127;
        }
        v180 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_206;
        }
        v609 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v167 = env;
        if (Class.class == 0) {
            // goto LABEL_204;
        }
        v182 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_127;
        }
        v180 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_206;
        }
        v186 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v187 = env;
        NativeSupport.raw(a1, v182, 0, v186);
        if (Long.class == 0) {
            // goto LABEL_127;
        }
        v180 = env;
        if (Long.TYPE == 0) {
            // label LABEL_206:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v182[1] = v191;
        if (MethodType.class == 0) {
            // goto LABEL_127;
        }
        v193 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        v167 = env;
        if (Object.class == 0) {
            // label LABEL_204:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        v195 = NativeSupport.raw(a1, 3, Object.class, 0, v182, v174);
        v195[0] = v608;
        v195[1] = "y";
        v195[2] = v193;
        if (InternalUtil.class == 0) {
            // goto LABEL_127;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_127;
        }
        v603 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_127;
        }
        v603 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        v201 = NewGlobalRef(v603);
        v603 = sub_46EF4360ED20(a1, 2343, v201);
        // label LABEL_35:
        v34 = env;
        if (Object.class == 0) {
            v116 = NativeSupport.raw(a1);
            // goto LABEL_133;
        }
        v35 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_131;
        }
        if (Integer.class == 0) {
            // goto LABEL_131;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_131;
        }
        v39 = Integer.valueOf();
        v35[0] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (Long.class == 0) {
            // goto LABEL_131;
        }
        if (Long.class == 0) {
            // goto LABEL_131;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_131;
        }
        v43 = Long.valueOf();
        v35[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_131;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_131;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_131;
        }
        v47 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (Long.class == 0) {
            // goto LABEL_131;
        }
        if (self.longValue == 0) {
            // goto LABEL_131;
        }
        v601.m256i_i64[0] = v47.longValue();
        if (NativeSupport.hasException()) {
            // label LABEL_127:
            v112 = NativeSupport.exceptionOccurred();
            // label LABEL_128:
            v115 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_593;
            }
            if ((NativeSupport.raw(a1, v112, RuntimeException.class)) == 0) {
                // goto LABEL_594;
            }
            // label LABEL_135:
            v601.m256i_i64[0] = 0x518B179F34FE221E;
            v601.m256i_i64[1] = v8;
            if (((int)(NativeSupport.raw(2344, v603))) != 0) {
                // goto LABEL_136;
            }
            v132 = Object.lookup();
            return;
            v134 = new Class[3];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v141 = MethodType.methodType();
            return;
            v132.findStatic();
            return;
            v146 = new Class[3];
            v146[0] = Object.class;
            v146[1] = Long.TYPE;
            v146[2] = Long.TYPE;
            v155 = MethodType.methodType();
            v157 = new Object[3];
            v157[0] = v132;
            v157[1] = "\u00e2";
            v157[2] = v155;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v163 = NewGlobalRef(v603);
            // goto LABEL_592;
        }
        if (v112 == 0) {
            v203 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // goto LABEL_52;
            v116 = NativeSupport.raw(a1);
            // label LABEL_133:
            v118 = env;
            if (RuntimeException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_594;
            }
            if ((NativeSupport.raw(a1, v116, RuntimeException.class)) == 0) {
                // label LABEL_594:
                Throw(v116);
                return;
            }
            // goto LABEL_135;
        }
        // label LABEL_52:
        // label LABEL_131:
        v116 = NativeSupport.exceptionOccurred();
        // goto LABEL_133;
        field(v49) = v601.m256i_i64[0];
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (v601.m256i_i64[0] == 0) {
            v600 = GLFW.glfwGetCurrentContext();
            v600 = GL.getCapabilities();
            v601.m256i_i64[0] = 0x51889395D5FED821;
            v601.m256i_i64[1] = v8;
            if (((int)(NativeSupport.raw(2346, v603))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_406;
                }
                if (lookup == 0) {
                    // goto LABEL_406;
                }
                v211 = Object.lookup();
                // goto LABEL_406;
                v213 = env;
                if (Class.class == 0) {
                    // goto LABEL_403;
                }
                v214 = NativeSupport.raw(a1, 3, Class.class, 0);
                v213 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_403;
                }
                NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
                v213 = env;
                if (String.class == 0) {
                    // goto LABEL_403;
                }
                NativeSupport.raw(a1, v214, 1, String.class);
                v213 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_403;
                }
                NativeSupport.raw(a1, v214, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_406;
                }
                v220 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                // goto LABEL_406;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_406;
                }
                v222 = env;
                if (self.findStatic == 0) {
                    v405 = NativeSupport.raw(a1);
                    // label LABEL_433:
                    // goto LABEL_434;
                }
                NativeSupport.raw(a1, "d");
                v605 = v211.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                if (Long.class == 0) {
                    // goto LABEL_406;
                }
                v228 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_432;
                }
                NativeSupport.raw(a1, Long.class, Long.TYPE);
                v213 = env;
                if (Class.class == 0) {
                    // goto LABEL_403;
                }
                v231 = NativeSupport.raw(a1, 3, Class.class, 0);
                v213 = env;
                if (Object.class == 0) {
                    // goto LABEL_403;
                }
                NativeSupport.raw(a1, v231, 0, Object.class);
                v231[1] = Long.TYPE;
                v231[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_406;
                }
                v237 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                v213 = env;
                if (Object.class == 0) {
                    // label LABEL_403:
                    v405 = NativeSupport.raw(a1);
                    // goto LABEL_433;
                }
                v239 = NativeSupport.raw(a1, 3, Object.class, 0, v231, v220);
                v239[0] = v211;
                v239[1] = "W";
                v239[2] = v237;
                if (InternalUtil.class == 0) {
                    // goto LABEL_406;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_406;
                }
                v603 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_406;
                }
                v603 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                v245 = NewGlobalRef(v603);
                v603 = sub_46EF4360ED20(a1, 2346, v245);
            }
            v247 = env;
            v248 = NativeSupport.raw(a1, 3, Object.class, 0);
            v248[0] = v405;
            if (Long.class == 0) {
                // goto LABEL_401;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_401;
            }
            v253 = Long.valueOf();
            v248[1] = v253;
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            v254 = Long.valueOf();
            v248[2] = v254;
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_401;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_401;
            }
            v258 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (Long.class == 0) {
                // goto LABEL_401;
            }
            if (self.longValue == 0) {
                // goto LABEL_401;
            }
            v600 = v258.longValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (GLFW.class == 0) {
                // goto LABEL_401;
            }
            v247 = env;
            NativeSupport.raw(a1, GLFW.class, GLFW.glfwMakeContextCurrent, v600);
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (self == 0) {
                v264 = env;
                if (NullPointerException.class == 0) {
                    v406 = NativeSupport.raw(a1);
                    // label LABEL_402:
                    // label LABEL_434:
                    v601.m256i_i64[0] = v600;
                    v601.m256i_i64[1] = v600;
                    v601.m256i_i32[4] = 2;
                    v601.m256i_i64[2] = new Object[v601.m256i_u32[4]];
                    if (v601.m256i_i64[2] == 0) {
                        return;
                    }
                    *(v601.m256i_u64[2]) = *(v601.m256i_u64[1]);
                    v430 = *(v601.m256i_u64[2]);
                    v601.m256i_i64[1] = v601.m256i_i64[3];
                    v601.m256i_i64[2] = v601.m256i_i64[3];
                    v602 = 1;
                    v601.m256i_i64[3] = v602;
                    if (v601.m256i_i64[1] != 0) {
                        *((v430) + 1)[0] = /*value unresolved*/ null;
                        *(v601.m256i_u64[1]) = *v601.m256i_i8;
                        v601.m256i_i64[0] = v601.m256i_i64[2];
                        *(v601.m256i_u64[2]) = *(v601.m256i_u64[1]);
                        v601.m256i_i64[1] = v601.m256i_i64[3];
                        v601.m256i_i64[2] = Long.valueOf(v601.m256i_u64[2]);
                        v601.m256i_i32[6] = 0;
                        v601.m256i_i64[2] = v601.m256i_i64[3];
                        v601.m256i_i64[3] = v601.m256i_i64[2];
                        v601.m256i_i64[1][0] = /*value unresolved*/ null;
                        self.a(v601);
                        v601.m256i_i64[0] = 0;
                        if (self == 0) {
                        }
                        self.R = v601.m256i_i64[0];
                        if (v406 != 0) {
                            Throw(v406);
                            return;
                        }
                    }
                    // goto LABEL_453;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
            }
            if (ye.class == 0) {
                // goto LABEL_401;
            }
            if (self.R == 0) {
                // goto LABEL_401;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (GL.class == 0) {
                // label LABEL_401:
                v406 = NativeSupport.exceptionOccurred();
                // goto LABEL_402;
            }
            v247 = env;
            NativeSupport.raw(a1, GL.class, GL.setCapabilities, v406.R);
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            v601.m256i_i64[0] = ye.b ^ 0xFF5DF507AA5;
            v601.m256i_i32[2] = 1;
            v601.m256i_i64[1] = new Object[v601.m256i_u32[2]];
            if (v601.m256i_i64[1] != 0) {
                *(v601.m256i_u64[1]) = *v601.m256i_i8;
                v601.m256i_i64[0] = v601.m256i_i64[2];
                *(v601.m256i_u64[2]) = *(v601.m256i_u64[1]);
                v601.m256i_i64[1] = v601.m256i_i64[3];
                v213 = env;
                v601.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v601.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                v601.m256i_i32[6] = 0;
                v601.m256i_i64[2] = v601.m256i_i64[3];
                v601.m256i_i64[3] = v601.m256i_i64[2];
                v601.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                if (ye.class == 0) {
                    // goto LABEL_406;
                }
                if (self.Y == 0) {
                    // goto LABEL_406;
                }
                self.Y(v601);
                v601.m256i_i64[0] = v600;
                v601.m256i_i64[1] = v600;
                v601.m256i_i32[4] = 2;
                v601.m256i_i64[2] = new Object[v601.m256i_u32[4]];
                if (v601.m256i_i64[2] == 0) {
                    return;
                }
                *(v601.m256i_u64[2]) = *(v601.m256i_u64[1]);
                v276 = *(v601.m256i_u64[2]);
                v601.m256i_i64[1] = v601.m256i_i64[3];
                v601.m256i_i64[2] = v601.m256i_i64[3];
                v602 = 1;
                v601.m256i_i64[3] = v602;
                if (v601.m256i_i64[1] == 0) {
                    // goto LABEL_453;
                }
                *((v276) + 1)[0] = /*value unresolved*/ null;
                *(v601.m256i_u64[1]) = *v601.m256i_i8;
                v601.m256i_i64[0] = v601.m256i_i64[2];
                *(v601.m256i_u64[2]) = *(v601.m256i_u64[1]);
                v601.m256i_i64[1] = v601.m256i_i64[3];
                v601.m256i_i64[2] = Long.valueOf(v601.m256i_u64[2]);
                v601.m256i_i32[6] = 0;
                v601.m256i_i64[2] = v601.m256i_i64[3];
                v601.m256i_i64[3] = v601.m256i_i64[2];
                v601.m256i_i64[1][0] = /*value unresolved*/ null;
                if (self == 0) {
                    // goto LABEL_453;
                }
                self.a(v601);
                v601.m256i_i64[0] = 0;
                if (self == 0) {
                }
                self.R = v601.m256i_i64[0];
                return;
                v601.m256i_i64[0] = v8;
                if (((int)(NativeSupport.raw(2348, v603))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_428;
                    }
                    if (lookup == 0) {
                        // goto LABEL_428;
                    }
                    v285 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    // goto LABEL_428;
                    v287 = env;
                    if (Class.class == 0) {
                        // goto LABEL_455;
                    }
                    v288 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v287 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_455;
                    }
                    NativeSupport.raw(a1, v288, 0, MethodHandles.Lookup.class);
                    v287 = env;
                    if (String.class == 0) {
                        // goto LABEL_455;
                    }
                    NativeSupport.raw(a1, v288, 1, String.class);
                    v287 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_455;
                    }
                    NativeSupport.raw(a1, v288, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_428;
                    }
                    v295 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    // goto LABEL_428;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_428;
                    }
                    v297 = env;
                    if (self.findStatic == 0) {
                        v409 = NativeSupport.raw(a1);
                        // goto LABEL_456;
                    }
                    NativeSupport.raw(a1, "d");
                    v285.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_428;
                    }
                    v303 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_408;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v287 = env;
                    if (Class.class == 0) {
                        // goto LABEL_455;
                    }
                    v305 = NativeSupport.raw(a1, 2, Class.class, 0);
                    if (Long.class == 0) {
                        // label LABEL_428:
                        v409 = NativeSupport.exceptionOccurred();
                        // goto LABEL_456;
                    }
                    v303 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_408:
                        v409 = NativeSupport.raw(a1);
                        // goto LABEL_456;
                    }
                    v310 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v305[0] = v310;
                    v305[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_324;
                    }
                    v313 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    v315 = env;
                    if (Object.class == 0) {
                        v322 = NativeSupport.raw(a1);
                        // label LABEL_410:
                        v411 = env;
                        if ((NativeSupport.raw(a1, v322, RuntimeException.class)) == 0) {
                            if ((v322 instanceof RuntimeException) == 0) {
                                // goto LABEL_594;
                            }
                            // goto LABEL_562;
                        }
                        // label LABEL_458:
                        v601.m256i_i64[0] = 0x518B179F34FE221E;
                        v601.m256i_i64[1] = v8;
                        if (((int)(NativeSupport.raw(2351, v603))) != 0) {
                            // goto LABEL_541;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_557;
                        }
                        if (lookup == 0) {
                            // goto LABEL_557;
                        }
                        v441 = Object.lookup();
                        // goto LABEL_557;
                        v443 = env;
                        if (Class.class == 0) {
                            // goto LABEL_554;
                        }
                        v444 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v443 = env;
                        // label LABEL_554:
                        v534 = NativeSupport.raw(a1);
                        // goto LABEL_559;
                        NativeSupport.raw(a1, v444, 2, v447);
                        if (methodType == 0) {
                            // goto LABEL_557;
                        }
                        v451 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_557;
                        }
                        // goto LABEL_557;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_557;
                        }
                        v453 = env;
                        if (self.findStatic == 0) {
                            v534 = NativeSupport.raw(a1);
                            // goto LABEL_559;
                        }
                        v590 = NativeSupport.raw(a1, "d");
                        v441.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_557;
                        }
                        v459 = env;
                        v460 = NativeSupport.raw(a1, 3, Class.class, 0, v590, v451);
                        v459 = env;
                        NativeSupport.raw(a1, v460, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_486;
                        }
                        v465 = env;
                        if (Long.TYPE == 0) {
                            v478 = NativeSupport.raw(a1);
                            // goto LABEL_537;
                        }
                        v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v460[1] = v467;
                        v460[2] = Long.TYPE;
                        // label LABEL_486:
                        // label LABEL_537:
                        if ((v478 instanceof RuntimeException) == 0) {
                            // goto LABEL_539;
                        }
                        // goto LABEL_563;
                        v459 = env;
                        v472 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
                        v472[0] = v441;
                        v472[1] = "\u00e2";
                        v472[2] = v470;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_486;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_486;
                        }
                        v603 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_486;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_486;
                        }
                        v603 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_486;
                        }
                        v536 = NewGlobalRef(v603);
                        v603 = sub_46EF4360ED20(a1, 2351, v536);
                        // label LABEL_541:
                        v443 = env;
                        v538 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v538[0] = v478;
                        v544 = Long.valueOf();
                        v538[1] = v544;
                        v545 = Long.valueOf();
                        v538[2] = v545;
                        v549 = InternalUtil.invokeSpread();
                        if (v549 != 0) {
                            Throw();
                        } else {
                            v551 = env;
                            if (NullPointerException.class == 0) {
                                v534 = NativeSupport.raw(a1);
                                // label LABEL_559:
                                v115 = env;
                                v533 = NativeSupport.raw(a1, v534, RuntimeException.class);
                                // label LABEL_561:
                                if (v533 != 0) {
                                    // label LABEL_562:
                                    // label LABEL_563:
                                    v601.m256i_i64[0] = 0x518B179F34FE221E;
                                    v601.m256i_i64[1] = v8;
                                    if (((int)(NativeSupport.raw(2352, v603))) == 0) {
                                        v554 = Object.lookup();
                                        return;
                                        v556 = new Class[3];
                                        v556[0] = MethodHandles.Lookup.class;
                                        v556[1] = String.class;
                                        v556[2] = MethodType.class;
                                        v563 = MethodType.methodType();
                                        return;
                                        v554.findStatic();
                                        return;
                                        v568 = new Class[3];
                                        v568[0] = Object.class;
                                        v568[1] = Long.TYPE;
                                        v568[2] = Long.TYPE;
                                        v577 = MethodType.methodType();
                                        v579 = new Object[3];
                                        v579[0] = v554;
                                        v579[1] = "\u00e2";
                                        v579[2] = v577;
                                        v603 = InternalUtil.invokeMethodHandle();
                                        v603 = InternalUtil.spreadOf();
                                        v163 = NewGlobalRef(v603);
                                        // label LABEL_592:
                                        v603 = sub_46EF4360ED20(a1, 2352, v163);
                                    }
                                    // label LABEL_136:
                                    v120 = new Object[3];
                                    v120[0] = v534;
                                    v125 = Long.valueOf();
                                    v120[1] = v125;
                                    v126 = Long.valueOf();
                                    v120[2] = v126;
                                    v130 = InternalUtil.invokeSpread();
                                    if (v130 != 0) {
                                        Throw();
                                        return;
                                    }
                                    // label LABEL_453:
                                    // label LABEL_394:
                                    return;
                                }
                                // goto LABEL_594;
                                // label LABEL_593:
                                NativeSupport.raw(a1);
                                // goto LABEL_594;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // label LABEL_557:
                        v534 = NativeSupport.exceptionOccurred();
                        // goto LABEL_559;
                        // goto LABEL_554;
                        v478 = NativeSupport.raw(a1);
                        // goto LABEL_537;
                        v113 = NativeSupport.exceptionOccurred();
                        // label LABEL_534:
                        // goto LABEL_594;
                        // goto LABEL_487;
                    }
                    v316 = NativeSupport.raw(a1, 3, Object.class, 0, v305, v295);
                    v316[0] = v285;
                    v316[1] = "\u00e2";
                    v316[2] = v313;
                    // label LABEL_324:
                    v322 = NativeSupport.exceptionOccurred();
                    // goto LABEL_410;
                    v413 = NewGlobalRef(v603);
                    v603 = sub_46EF4360ED20(a1, 2348, v413);
                }
                v287 = env;
                v415 = NativeSupport.raw(a1, 2, Object.class, 0);
                v421 = Long.valueOf();
                v415[0] = v421;
                v422 = Long.valueOf();
                v415[1] = v422;
                v426 = InternalUtil.invokeSpread();
                v600 = (int)(v426.booleanValue());
                v600 = v600 == 0;
                v601.m256i_i64[0] = 0x518AE62D974DC041;
                v601.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(2353, v603))) == 0) {
                    v480 = Object.lookup();
                    return;
                    v482 = new Class[3];
                    v482[0] = MethodHandles.Lookup.class;
                    v482[1] = String.class;
                    v482[2] = MethodType.class;
                    v489 = MethodType.methodType();
                    return;
                    v480.findStatic();
                    v497 = new Class[3];
                    v497[0] = Boolean.TYPE;
                    v497[1] = Long.TYPE;
                    v497[2] = Long.TYPE;
                    v509 = MethodType.methodType();
                    v511 = new Object[3];
                    v511[0] = v480;
                    v511[1] = "\u00e2";
                    v511[2] = v509;
                    v603 = InternalUtil.invokeMethodHandle();
                    v603 = InternalUtil.spreadOf();
                    v517 = NewGlobalRef(v603);
                    v603 = sub_46EF4360ED20(a1, 2353, v517);
                }
                v519 = new Object[3];
                v523 = Boolean.valueOf();
                v519[0] = v523;
                v528 = Long.valueOf();
                v519[1] = v528;
                v529 = Long.valueOf();
                v519[2] = v529;
                InternalUtil.invokeSpread();
                // label LABEL_530:
                return;
                // goto LABEL_428;
                // label LABEL_455:
                v409 = NativeSupport.raw(a1);
                // label LABEL_456:
                v411 = env;
                if ((NativeSupport.raw(a1, v409, RuntimeException.class)) == 0) {
                    v533 = v409 instanceof RuntimeException;
                    // goto LABEL_561;
                }
                // goto LABEL_458;
                // label LABEL_487:
                NativeSupport.raw(a1);
                // goto LABEL_534;
                // goto LABEL_406;
                v228 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_406;
                // label LABEL_432:
                v405 = NativeSupport.raw(a1);
                // goto LABEL_433;
                // goto LABEL_403;
                // label LABEL_406:
                v405 = NativeSupport.exceptionOccurred();
                // goto LABEL_433;
            }
            // goto LABEL_401;
            v406 = NativeSupport.raw(a1);
            // goto LABEL_402;
        }
        v601.m256i_i64[0] = ye.b ^ 0x4D45DB441940;
        v601.m256i_i64[1] = v601.m256i_i64[0];
        v601.m256i_i64[2] = v600;
        if (((int)(NativeSupport.raw(2345, v603))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_382;
            }
            if (lookup == 0) {
                // goto LABEL_328;
            }
            v607 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_328;
            }
            if (Void.class == 0) {
                // goto LABEL_328;
            }
            v333 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_328;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_328;
            }
            v608 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_328;
            }
            if (ye.class == 0) {
                // goto LABEL_328;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_328;
            }
            v324 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_329;
            }
            v604 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_430;
            }
            v344 = NativeSupport.raw(a1, 3, Class.class, 0);
            if (Long.class == 0) {
                // label LABEL_328:
                v324 = env;
                // label LABEL_329:
                v325 = NativeSupport.raw(a1);
                // label LABEL_330:
                // goto LABEL_384;
            }
            v333 = env;
            v349 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v344[0] = v349;
            v336 = env;
            if (CompletableFuture.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v344, 1, CompletableFuture.class);
            v344[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_328;
            }
            v353 = MethodType.methodType();
            v355 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v597 = NativeSupport.raw(a1, "lambda$destroy$0");
            v605 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_328;
            }
            if (Void.class == 0) {
                // goto LABEL_328;
            }
            v333 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_430;
            }
            v361 = NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_328;
            }
            v604 = MethodType.methodType();
            // goto LABEL_328;
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_430;
            }
            v364 = NativeSupport.raw(a1, 6, Class.class, 0, v361, ye.class, v597, v353);
            v336 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v364, 0, MethodHandles.Lookup.class);
            v336 = env;
            if (String.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v364, 1, String.class);
            v336 = env;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v364, 2, MethodType.class);
            v364[3] = MethodType.class;
            v336 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v364, 4, MethodHandle.class);
            v336 = env;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v364, 5, MethodType.class);
            v372 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_328;
            }
            // goto LABEL_328;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_328;
            }
            v355 = env;
            if (self.findStatic == 0) {
                // label LABEL_429:
                v325 = NativeSupport.raw(a1);
                // goto LABEL_330;
            }
            v589 = NativeSupport.raw(a1, "metafactory");
            v607 = v607.findStatic();
            // goto LABEL_328;
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_430;
            }
            v378 = NativeSupport.raw(a1, 4, Class.class, 0, v589, v372);
            v378[0] = ye.class;
            if (Long.class == 0) {
                // goto LABEL_328;
            }
            v333 = env;
            v383 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v378[1] = v383;
            v336 = env;
            if (CompletableFuture.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v378, 2, CompletableFuture.class);
            v378[3] = Long.TYPE;
            v387 = MethodType.methodType();
            v336 = env;
            v392 = NativeSupport.raw(a1, 6, Object.class, 0, v378);
            v392[0] = v607;
            v392[1] = "run";
            v392[2] = v387;
            v392[3] = v608;
            v392[4] = v605;
            v392[5] = v604;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v398 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 2345, v398);
            // goto LABEL_57;
            // goto LABEL_328;
            // label LABEL_430:
            v325 = NativeSupport.raw(a1);
            // goto LABEL_330;
            // goto LABEL_328;
            // label LABEL_379:
            v325 = NativeSupport.raw(a1);
            // goto LABEL_330;
        }
        // label LABEL_57:
        v51 = env;
        if (Object.class == 0) {
            // goto LABEL_331;
        }
        v52 = NativeSupport.raw(a1, 4, Object.class, 0);
        v52[0] = v325;
        if (Long.class == 0) {
            // goto LABEL_382;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_382;
        }
        v57 = Long.valueOf();
        v52[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_382;
        }
        v52[2] = v601.m256i_i64[1];
        v58 = Long.valueOf();
        v52[3] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_382;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_382;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_382;
        }
        v62 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_382;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_382;
        }
        v601.m256i_i64[0] = v601.m256i_i64[0];
        if (CompletableFuture.class == 0) {
            // goto LABEL_382;
        }
        v51 = env;
        if (CompletableFuture.runAsync == 0) {
            // label LABEL_331:
            v329 = NativeSupport.raw(a1);
            // label LABEL_383:
            // label LABEL_384:
            if (v601.m256i_i64[0] == 0) {
                // goto LABEL_393;
            }
            v600 = v601.m256i_i64[0].shutdownNow();
            v601.m256i_i64[0] = 0;
            if (self == 0) {
            }
            self.R = v601.m256i_i64[0];
            if (v329 == 0) {
                // goto LABEL_393;
            }
            // label LABEL_539:
            Throw(v329);
            return;
        }
        v600 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.runAsync, v329);
        if (NativeSupport.hasException()) {
            // goto LABEL_382;
        }
        if (self.join == 0) {
            // goto LABEL_382;
        }
        if (v600 == 0) {
            v400 = env;
            if (NullPointerException.class == 0) {
                v329 = NativeSupport.raw(a1);
                // goto LABEL_383;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_382;
        }
        v600 = v600.join();
        if (NativeSupport.hasException()) {
            // label LABEL_382:
            v329 = NativeSupport.exceptionOccurred();
            // goto LABEL_383;
        }
        if (v601.m256i_i64[0] == 0) {
            // label LABEL_393:
            // goto LABEL_394;
        }
        v600 = v601.m256i_i64[0].shutdownNow();
        v601.m256i_i64[0] = 0;
        self.R = v601.m256i_i64[0];
        // goto LABEL_530;
    }

    private boolean o(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef42e1abc0  (([Ljava/lang/Object;)J)
    // lift confidence: low
    private long q(Object[] arg0) {
            byte v10;
            byte v17;
            byte v27;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            int v47;
            long v49;
            long v50;
            long v54;
            long v58;
            long v62;
            long v67;
            long v70;
            long v72;
            long v74;
            long v77;
            long v82;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v109;
            long v117;
            byte v121;
            long v127;
            long v129;
            long v136;
            long v138;
            long v144;
            long v147;
            long v152;
            long v154;
            long v156;
            long v162;
            long v164;
            long v168;
            long v172;
            long v176;
            long v185;
            long v187;
            long v194;
            long v202;
            long v207;
            long v209;
            long v211;
            long v217;
            long v219;
            long v223;
            long v227;
            long v231;
            long v241;
            long v243;
            long v250;
            long v258;
            long v263;
            long v265;
            long v267;
            long v273;
            long v275;
            long v279;
            long v283;
            long v287;
            long v293;
            long v295;
            long v302;
            long v310;
            long v315;
            long v317;
            long v319;
            long v325;
            long v327;
            long v331;
            long v335;
            long v339;
            long v347;
            long v349;
            long v356;
            long v365;
            long v370;
            long v372;
            long v374;
            long v380;
            long v382;
            long v386;
            long v390;
            long v394;
            byte v403;
            long v406;
            long v408;
            long v415;
            long v423;
            long v428;
            long v433;
            long v436;
            long v438;
            long v444;
            long v446;
            long v450;
            long v455;
            long v456;
            long v461;
            long v462;
            int v471;
            long v475;
            long v476;
            long v479;
            long v481;
            long v486;
            long v487;
            long v491;
            long v492;
            long v499;
            long v501;
            long v508;
            long v513;
            long v522;
            long v524;
            long v530;
            long v534;
            long v540;
            long v542;
            long v548;
            long v550;
            long v554;
            long v558;
            long v560;
            long v562;
            long v568;
            long v570;
            long v572;
            long v579;
            long v588;
            long v593;
            long v595;
            long v597;
            long v601;
            long v603;
            long v607;
            long v611;
            long v615;
            long v624;
            long v626;
            long v627;
            long v634;
            long v636;
            long v642;
            long v645;
            long v651;
            long v653;
            long v659;
            long v661;
            long v666;
            long v667;
            long v671;
            long v676;
            int v679;
            long v683;
            long v684;
            long v688;
            long v689;
            long v693;
            long v695;
            long v702;
            long v707;
            long v716;
            long v718;
            long v727;
            long v729;
            long v736;
            long v741;
            long v750;
            long v752;
            long v774;
            long v775;
            long v776;
            long v777;
            long v778;
            long v779;
            long v781;
            long v783;
            long v784;

        v777 = 3;
        if (arg0 == 0) {
            // goto LABEL_470;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_471;
        }
        v10 = arg0[3] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_76;
        }
        if (arg0[3] == 0) {
            // goto LABEL_470;
        }
        v776 = arg0[3].intValue();
        v777 = 4;
        if (arg0 == 0) {
            // goto LABEL_470;
        }
        if ((((int)v777) >= arg0.length) || (((int)v777) < 0)) {
            // goto LABEL_3;
        }
        v776 = arg0[v777];
        v17 = v776 instanceof Long;
        if (v17 == 0) {
            // goto LABEL_76;
        }
        if (v776 == 0) {
            // goto LABEL_470;
        }
        v776 = v776.longValue();
        v777 = 6;
        if (arg0 == 0) {
            // goto LABEL_470;
        }
        if ((((int)v777) >= arg0.length) || (((int)v777) < 0)) {
            // goto LABEL_3;
        }
        v776 = arg0[v777];
        if ((v776 instanceof Long) == 0) {
            // goto LABEL_77;
        }
        if (v776 == 0) {
            // goto LABEL_470;
        }
        v776 = v776.longValue();
        v777 = 5;
        if (arg0 == 0) {
            // goto LABEL_470;
        }
        if ((((int)v777) >= arg0.length) || (((int)v777) < 0)) {
            // goto LABEL_3;
        }
        v776 = arg0[v777];
        v27 = v776 instanceof Integer;
        if (v27 == 0) {
            // label LABEL_76:
            // label LABEL_77:
            // goto LABEL_471;
        }
        if (v776 == 0) {
            // goto LABEL_470;
        }
        v776 = v776.intValue();
        v781 = v776;
        v32 = ye.b ^ v776;
        if (((int)(NativeSupport.raw(2347, v774))) == 0) {
            v72 = Object.lookup();
            return 0L;
            v74 = new Class[3];
            v77 = env;
            NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v82 = MethodType.methodType();
            v72.findStatic();
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "\u00e2";
            v100[2] = v98;
            v774 = InternalUtil.invokeMethodHandle();
            v774 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 2347, v106);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        v775 = v44.intValue();
        v783 = v775;
        if (v775 != 0) {
            // goto LABEL_113;
        }
        if (v776 <= 0) {
            v47 = -(v776 != 0);
        }
        if (v32 > 0) {
            if (v47 == 0) {
                // label LABEL_74:
                v775 = v776;
                v776 = v781;
                v775 = NativeSupport.raw(a1, v776);
                if (NativeSupport.hasException()) {
                    // goto LABEL_75;
                }
                v47 = ((int)(((((int)(v775 - 1)) >> 31) + v775) - 1)) >> 1;
                // goto LABEL_112;
            }
            v776 = 0;
            v777 = 13000;
            v778 = v32 ^ 0x37E1D5CB6267E558;
            if (((int)(NativeSupport.raw(2350, v774))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_109;
                }
                if (lookup == 0) {
                    // goto LABEL_109;
                }
                v108 = Object.lookup();
                // goto LABEL_109;
                v67 = env;
                if (Class.class == 0) {
                    // goto LABEL_530;
                }
                v534 = NativeSupport.raw(a1, 3, Class.class, 0);
                v67 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_530;
                }
                NativeSupport.raw(a1, v534, 0, MethodHandles.Lookup.class);
                v67 = env;
                if (String.class == 0) {
                    // goto LABEL_530;
                }
                NativeSupport.raw(a1, v534, 1, String.class);
                v67 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_530;
                }
                NativeSupport.raw(a1, v534, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_109;
                }
                v540 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                // goto LABEL_109;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_109;
                }
                v542 = env;
                if (self.findStatic == 0) {
                    v109 = NativeSupport.raw(a1);
                    // goto LABEL_110;
                }
                NativeSupport.raw(a1, aBxes);
                v108.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                if (Long.class == 0) {
                    // goto LABEL_109;
                }
                v548 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_631;
                }
                v784 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v67 = env;
                if (Class.class == 0) {
                    // goto LABEL_530;
                }
                v550 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_109;
                }
                v548 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_631;
                }
                v554 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v550[0] = v554;
                if (Long.class == 0) {
                    // goto LABEL_109;
                }
                v548 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_631:
                    v109 = NativeSupport.raw(a1);
                    // goto LABEL_110;
                }
                v558 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v550[1] = v558;
                if (MethodType.class == 0) {
                    // goto LABEL_109;
                }
                v560 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                v67 = env;
                if (Object.class == 0) {
                    // goto LABEL_530;
                }
                v562 = NativeSupport.raw(a1, 3, Object.class, 0, v550, v540);
                v562[0] = v108;
                v562[1] = "y";
                v562[2] = v560;
                if (InternalUtil.class == 0) {
                    // goto LABEL_109;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_109;
                }
                v774 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_109;
                }
                v774 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                v568 = NewGlobalRef(v774);
                v774 = sub_46EF4360ED20(a1, 2350, v568);
            }
            v49 = env;
            if (Object.class == 0) {
                v70 = NativeSupport.raw(a1);
                // goto LABEL_433;
            }
            v50 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // label LABEL_75:
                v70 = NativeSupport.exceptionOccurred();
                // label LABEL_433:
                // goto LABEL_434;
            }
            v54 = Integer.valueOf();
            v50[0] = v54;
            v58 = Long.valueOf();
            v50[1] = v58;
            v62 = InternalUtil.invokeSpread();
            v777 = v62.longValue();
            v67 = env;
            if (GL32C.glWaitSync == 0) {
                // goto LABEL_530;
            }
            NativeSupport.raw(a1, GL32C.class, GL32C.glWaitSync, v775);
            v67 = env;
            NativeSupport.raw(a1, GL32C.class, GL32C.glDeleteSync, v776);
            // goto LABEL_74;
            // goto LABEL_109;
            // label LABEL_530:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_110;
            // label LABEL_109:
            v109 = NativeSupport.exceptionOccurred();
            // label LABEL_110:
            // label LABEL_434:
            // goto LABEL_435;
        }
        // label LABEL_112:
        // label LABEL_113:
        v776 = 0;
        if (ye.class == 0) {
            // goto LABEL_430;
        }
        if (self.z == 0) {
            // goto LABEL_430;
        }
        if (self == 0) {
            // goto LABEL_427;
        }
        v777 = self.z();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Math.class == 0) {
            // goto LABEL_430;
        }
        v117 = env;
        if (Math.clamp == 0) {
            // goto LABEL_628;
        }
        v775 = NativeSupport.raw(a1, Math.class, Math.clamp, v47);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v775 = 23037;
        v777 = 1;
        if ((((int)v777) >= arg0.length) || (((int)v777) < 0)) {
            // goto LABEL_531;
        }
        v776 = arg0[v777];
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        v121 = v776 instanceof Integer;
        if (v121 == 0) {
            // goto LABEL_532;
        }
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (self.intValue == 0) {
            // goto LABEL_430;
        }
        if (v776 == 0) {
            // label LABEL_427:
            // goto LABEL_428;
        }
        v776 = v776.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v779 = 2;
        v778 = 2 * v775;
        v777 = v776 - (2 * v775);
        v776 = NativeSupport.raw(a1, (int)v776, (int)v777);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v784 = v776;
        v776 = v32 ^ 0x9D974F999D338E0;
        v778 = 2;
        if ((((int)v778) >= arg0.length) || (((int)v778) < 0)) {
            // label LABEL_531:
            // goto LABEL_428;
        }
        v777 = arg0[v778];
        if ((v777 instanceof Integer) == 0) {
            // goto LABEL_533;
        }
        if (v777 == 0) {
            // goto LABEL_427;
        }
        v777 = v777.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v779 = 2 * v775;
        v778 = v781 - (2 * v775);
        v777 = NativeSupport.raw(a1, (int)v777);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v778 = v777;
        v781 = v781 - (v775 + v777);
        v777 = v781;
        if (((int)(NativeSupport.raw(2354, v774))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_430;
            }
            if (lookup == 0) {
                // goto LABEL_430;
            }
            v127 = Object.lookup();
            // goto LABEL_430;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v129 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
            v117 = env;
            if (String.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v129, 1, String.class);
            v117 = env;
            if (MethodType.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v129, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_430;
            }
            v136 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            // goto LABEL_430;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            v138 = env;
            if (self.findStatic == 0) {
                // goto LABEL_629;
            }
            NativeSupport.raw(a1, "a");
            v127.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (Integer.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v147 = NativeSupport.raw(a1, 2, Class.class, 0);
            v147[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_627;
            }
            v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v147[1] = v152;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            v154 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_628;
            }
            v156 = NativeSupport.raw(a1, 3, Object.class, 0, v147, v136);
            v156[0] = v127;
            v156[1] = "k";
            v156[2] = v154;
            if (InternalUtil.class == 0) {
                // goto LABEL_430;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v162 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 2354, v162);
        }
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_628;
        }
        v164 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_430;
        }
        v168 = Integer.valueOf();
        v164[0] = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Long.class == 0) {
            // goto LABEL_430;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_430;
        }
        v172 = Long.valueOf();
        v164[1] = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_430;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_430;
        }
        v176 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (self.intValue == 0) {
            // goto LABEL_430;
        }
        v775 = v176.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v776 = 0;
        if (GL30C.class == 0) {
            // goto LABEL_430;
        }
        v117 = env;
        if (GL30C.glBindFramebuffer == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, GL30C.class, GL30C.glBindFramebuffer, v775);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v775 = 16559;
        v776 = v775;
        v777 = v781;
        v778 = v784;
        v779 = v777;
        if (GL11C.class == 0) {
            // goto LABEL_430;
        }
        v117 = env;
        if (GL11C.glViewport == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, GL11C.class, GL11C.glViewport, v776);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v776 = v32 ^ 0x210C8405961521B4;
        if (((int)(NativeSupport.raw(2358, v774))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_430;
            }
            if (lookup == 0) {
                // goto LABEL_430;
            }
            v185 = Object.lookup();
            // goto LABEL_430;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v187 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
            v117 = env;
            if (String.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v187, 1, String.class);
            v117 = env;
            if (MethodType.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v187, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_430;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            // goto LABEL_430;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            v138 = env;
            if (self.findStatic == 0) {
                // goto LABEL_629;
            }
            NativeSupport.raw(a1, "a");
            v185.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (Integer.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v202 = NativeSupport.raw(a1, 2, Class.class, 0);
            v202[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_627;
            }
            v207 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v202[1] = v207;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            v209 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_628;
            }
            v211 = NativeSupport.raw(a1, 3, Object.class, 0, v202, v194);
            v211[0] = v185;
            v211[1] = "k";
            v211[2] = v209;
            if (InternalUtil.class == 0) {
                // goto LABEL_430;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v217 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 2358, v217);
        }
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_628;
        }
        v219 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_430;
        }
        v223 = Integer.valueOf();
        v219[0] = v223;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Long.class == 0) {
            // goto LABEL_430;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_430;
        }
        v227 = Long.valueOf();
        v219[1] = v227;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_430;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_430;
        }
        v231 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (self.intValue == 0) {
            // goto LABEL_430;
        }
        v775 = v231.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (GL11C.class == 0) {
            // goto LABEL_430;
        }
        v117 = env;
        if (GL11C.glDisable == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, GL11C.class, GL11C.glDisable, v775);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v775 = 20535;
        v776 = 1;
        v777 = 1;
        v778 = 1;
        v779 = 1;
        v117 = env;
        if (GL11C.glColorMask == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, GL11C.class, GL11C.glColorMask, v776);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v777 = (int)(((int)(v32 >>> 32)) >>> 32);
        v776 = v32 ^ 0x28F3B57A2633123;
        v777 = 1;
        v117 = env;
        if (GL11C.glDepthMask == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, GL11C.class, GL11C.glDepthMask, v777);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (((int)(NativeSupport.raw(2360, v774))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_430;
            }
            if (lookup == 0) {
                // goto LABEL_430;
            }
            v241 = Object.lookup();
            // goto LABEL_430;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
            v117 = env;
            if (String.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v243, 1, String.class);
            v117 = env;
            if (MethodType.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v243, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_430;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            // goto LABEL_430;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            v138 = env;
            if (self.findStatic == 0) {
                // goto LABEL_629;
            }
            NativeSupport.raw(a1, "a");
            v241.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (Integer.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v258 = NativeSupport.raw(a1, 2, Class.class, 0);
            v258[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_627;
            }
            v263 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v258[1] = v263;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            v265 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_628;
            }
            v267 = NativeSupport.raw(a1, 3, Object.class, 0, v258, v250);
            v267[0] = v241;
            v267[1] = "k";
            v267[2] = v265;
            if (InternalUtil.class == 0) {
                // goto LABEL_430;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v273 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 2360, v273);
        }
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_628;
        }
        v275 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_430;
        }
        v279 = Integer.valueOf();
        v275[0] = v279;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Long.class == 0) {
            // goto LABEL_430;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_430;
        }
        v283 = Long.valueOf();
        v275[1] = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_430;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_430;
        }
        v287 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (self.intValue == 0) {
            // goto LABEL_430;
        }
        v775 = v287.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (GL11C.class == 0) {
            // goto LABEL_430;
        }
        v117 = env;
        if (GL11C.glDisable == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, GL11C.class, GL11C.glDisable, v775);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v775 = 8946;
        v776 = v32 ^ 0x2B66F62BC02FC3EA;
        if (((int)(NativeSupport.raw(2362, v774))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_430;
            }
            if (lookup == 0) {
                // goto LABEL_430;
            }
            v293 = Object.lookup();
            // goto LABEL_430;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v295 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v295, 0, MethodHandles.Lookup.class);
            v117 = env;
            if (String.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v295, 1, String.class);
            v117 = env;
            if (MethodType.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v295, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_430;
            }
            v302 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            // goto LABEL_430;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            v138 = env;
            if (self.findStatic == 0) {
                // goto LABEL_629;
            }
            NativeSupport.raw(a1, "a");
            v293.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (Integer.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v310 = NativeSupport.raw(a1, 2, Class.class, 0);
            v310[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_627;
            }
            v315 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v310[1] = v315;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            v317 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_628;
            }
            v319 = NativeSupport.raw(a1, 3, Object.class, 0, v310, v302);
            v319[0] = v293;
            v319[1] = "k";
            v319[2] = v317;
            if (InternalUtil.class == 0) {
                // goto LABEL_430;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v325 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 2362, v325);
        }
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_628;
        }
        v327 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_430;
        }
        v331 = Integer.valueOf();
        v327[0] = v331;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Long.class == 0) {
            // goto LABEL_430;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_430;
        }
        v335 = Long.valueOf();
        v327[1] = v335;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_430;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_430;
        }
        v339 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (self.intValue == 0) {
            // goto LABEL_430;
        }
        v775 = v339.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (GL11C.class == 0) {
            // goto LABEL_430;
        }
        v117 = env;
        if (GL11C.glDisable == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, GL11C.class, GL11C.glDisable, v775);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v775 = 8162;
        v776 = 0;
        v777 = 0;
        v778 = 0;
        v779 = 0;
        v117 = env;
        if (GL11C.glClearColor == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, GL11C.class, GL11C.glClearColor, v776);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v776 = v32 ^ 0x3D6CD1B56245FEFB;
        if (((int)(NativeSupport.raw(2363, v774))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_430;
            }
            if (lookup == 0) {
                // goto LABEL_430;
            }
            v347 = Object.lookup();
            // goto LABEL_430;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v349 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v349, 0, MethodHandles.Lookup.class);
            v117 = env;
            if (String.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v349, 1, String.class);
            v117 = env;
            if (MethodType.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v349, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_430;
            }
            v356 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            // goto LABEL_430;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            v138 = env;
            if (self.findStatic == 0) {
                // goto LABEL_629;
            }
            NativeSupport.raw(a1, "a");
            v347.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (Integer.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v365 = NativeSupport.raw(a1, 2, Class.class, 0);
            v365[0] = Integer.TYPE;
            v144 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_627;
            }
            v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v365[1] = v370;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            v372 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_628;
            }
            v374 = NativeSupport.raw(a1, 3, Object.class, 0, v365, v356);
            v374[0] = v347;
            v374[1] = "k";
            v374[2] = v372;
            if (InternalUtil.class == 0) {
                // goto LABEL_430;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v380 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 2363, v380);
            // goto LABEL_353;
            // label LABEL_430:
            v462 = NativeSupport.exceptionOccurred();
            // goto LABEL_431;
        }
        // label LABEL_353:
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_628;
        }
        v382 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_430;
        }
        v386 = Integer.valueOf();
        v382[0] = v386;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Long.class == 0) {
            // goto LABEL_430;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_430;
        }
        v390 = Long.valueOf();
        v382[1] = v390;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_430;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_430;
        }
        v394 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (self.intValue == 0) {
            // goto LABEL_430;
        }
        v775 = v394.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (GL11C.class == 0) {
            // goto LABEL_430;
        }
        v117 = env;
        if (GL11C.glClear == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, GL11C.class, GL11C.glClear, v775);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v775 = 10238;
        if (self == 0) {
            v144 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
        }
        if (ye.class == 0) {
            // goto LABEL_430;
        }
        if (self.v == 0) {
            // goto LABEL_430;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v778 = 0;
        if ((((int)v778) >= arg0.length) || (((int)v778) < 0)) {
            // goto LABEL_531;
        }
        v777 = arg0[v778];
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        v403 = v777 instanceof Integer;
        if (v403 == 0) {
            // label LABEL_532:
            // label LABEL_533:
            // label LABEL_428:
            v144 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_430;
            // goto LABEL_627;
        }
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (self.intValue == 0) {
            // goto LABEL_430;
        }
        if (v777 == 0) {
            // goto LABEL_427;
        }
        v777 = v777.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (((int)(NativeSupport.raw(2366, v774))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_430;
            }
            if (lookup == 0) {
                // goto LABEL_430;
            }
            v406 = Object.lookup();
            // goto LABEL_430;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v408 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v408, 0, MethodHandles.Lookup.class);
            v117 = env;
            if (String.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v408, 1, String.class);
            v117 = env;
            if (MethodType.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v408, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_430;
            }
            v415 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            // goto LABEL_430;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            v138 = env;
            if (self.findStatic == 0) {
                // goto LABEL_629;
            }
            NativeSupport.raw(a1, "d");
            v406.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (Void.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v423 = NativeSupport.raw(a1, 4, Class.class, 0);
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v423, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            v428 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v423[1] = v428;
            if (Long.class == 0) {
                // goto LABEL_430;
            }
            v144 = env;
            v433 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v423[2] = v433;
            v423[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            v436 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_628;
            }
            v438 = NativeSupport.raw(a1, 3, Object.class, 0, v423, v415);
            v438[0] = v406;
            v438[1] = "W";
            v438[2] = v436;
            if (InternalUtil.class == 0) {
                // goto LABEL_430;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_430;
            }
            v774 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v444 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 2366, v444);
            // goto LABEL_415;
            // label LABEL_627:
            v462 = NativeSupport.raw(a1);
            // goto LABEL_431;
        }
        // label LABEL_415:
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_628;
        }
        v446 = NativeSupport.raw(a1, 4, Object.class, 0);
        v446[0] = self.v;
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_430;
        }
        v450 = Integer.valueOf();
        v446[1] = v450;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Long.class == 0) {
            // goto LABEL_430;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_430;
        }
        v455 = Long.valueOf();
        v446[2] = v455;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v456 = Long.valueOf();
        v446[3] = v456;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_430;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_430;
        }
        InternalUtil.invokeSpread();
        v461 = env;
        if (NativeSupport.hasException()) {
            v462 = NativeSupport.raw(a1);
            // label LABEL_431:
            // goto LABEL_435;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_430;
        }
        v776 = v32 ^ 0x48EDEB8765D146E2;
        if (((int)(NativeSupport.raw(2367, v774))) != 0) {
            // goto LABEL_565;
        }
        if (Object.class == 0) {
            // goto LABEL_430;
        }
        if (lookup == 0) {
            // goto LABEL_430;
        }
        v570 = Object.lookup();
        // goto LABEL_430;
        v117 = env;
        if (Class.class == 0) {
            // goto LABEL_628;
        }
        v572 = NativeSupport.raw(a1, 3, Class.class, 0);
        v117 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, v572, 0, MethodHandles.Lookup.class);
        v117 = env;
        if (String.class == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, v572, 1, String.class);
        v117 = env;
        if (MethodType.class == 0) {
            // goto LABEL_628;
        }
        NativeSupport.raw(a1, v572, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_430;
        }
        v579 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        // goto LABEL_430;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_430;
        }
        v138 = env;
        if (self.findStatic == 0) {
            // label LABEL_629:
            v462 = NativeSupport.raw(a1);
            // goto LABEL_431;
        }
        NativeSupport.raw(a1, "a");
        v570.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        v144 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_627;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v117 = env;
        if (Class.class == 0) {
            // goto LABEL_628;
        }
        v588 = NativeSupport.raw(a1, 2, Class.class, 0);
        v588[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_430;
        }
        v144 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_627;
        }
        v593 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v588[1] = v593;
        if (MethodType.class == 0) {
            // goto LABEL_430;
        }
        v595 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_628;
        }
        v597 = NativeSupport.raw(a1, 3, Object.class, 0, v588, v579);
        v597[0] = v570;
        v597[1] = "k";
        v597[2] = v595;
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_430;
        }
        v774 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_430;
        }
        v774 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v601 = NewGlobalRef(v774);
        v774 = sub_46EF4360ED20(a1, 2367, v601);
        // label LABEL_565:
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_628;
        }
        v603 = NativeSupport.raw(a1, 2, Object.class, 0, v446);
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_430;
        }
        v607 = Integer.valueOf();
        v603[0] = v607;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Long.class == 0) {
            // goto LABEL_430;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_430;
        }
        v611 = Long.valueOf();
        v603[1] = v611;
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_430;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_430;
        }
        v615 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (Integer.class == 0) {
            // goto LABEL_430;
        }
        if (self.intValue == 0) {
            // goto LABEL_430;
        }
        v775 = v615.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        v776 = 0;
        if (GL32C.class == 0) {
            // goto LABEL_430;
        }
        v117 = env;
        if (GL32C.glFenceSync == 0) {
            // label LABEL_628:
            v462 = NativeSupport.raw(a1);
            // goto LABEL_431;
        }
        v775 = NativeSupport.raw(a1, GL32C.class, GL32C.glFenceSync, v775);
        if (NativeSupport.hasException()) {
            // goto LABEL_430;
        }
        if (GL11C.class == 0) {
            // goto LABEL_626;
        }
        if (GL11C.glFlush == 0) {
            // goto LABEL_626;
        }
        GL11C.glFlush();
        if (NativeSupport.hasException()) {
            // goto LABEL_626;
        }
        if (((int)(NativeSupport.raw(2369, v774))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_626;
            }
            if (lookup == 0) {
                // goto LABEL_626;
            }
            v624 = Object.lookup();
            // goto LABEL_626;
            v626 = env;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v627 = NativeSupport.raw(a1, 3, Class.class, 0);
            v626 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v627, 0, MethodHandles.Lookup.class);
            v626 = env;
            if (String.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v627, 1, String.class);
            v626 = env;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v627, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_626;
            }
            v634 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_626;
            }
            // goto LABEL_626;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_626;
            }
            v636 = env;
            if (self.findStatic == 0) {
                v676 = NativeSupport.raw(a1);
                // goto LABEL_634;
            }
            NativeSupport.raw(a1, "d");
            v624.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_626;
            }
            if (Long.class == 0) {
                // goto LABEL_626;
            }
            v642 = env;
            if (Long.TYPE == 0) {
                v676 = NativeSupport.raw(a1);
                // goto LABEL_634;
            }
            NativeSupport.raw(a1, Long.class, Long.TYPE);
            v626 = env;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v645 = NativeSupport.raw(a1, 3, Class.class, 0);
            v626 = env;
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            NativeSupport.raw(a1, v645, 0, Object.class);
            v645[1] = Long.TYPE;
            v645[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_626;
            }
            v651 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_626;
            }
            v626 = env;
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v653 = NativeSupport.raw(a1, 3, Object.class, 0, v645, v634);
            v653[0] = v624;
            v653[1] = "W";
            v653[2] = v651;
            if (InternalUtil.class == 0) {
                // goto LABEL_626;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_626;
            }
            v774 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_626;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_626;
            }
            v774 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_626;
            }
            v659 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 2369, v659);
        }
        v626 = env;
        if (Object.class == 0) {
            // goto LABEL_630;
        }
        v661 = NativeSupport.raw(a1, 3, Object.class, 0);
        v661[0] = self;
        if (Long.class == 0) {
            // goto LABEL_626;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_626;
        }
        v666 = Long.valueOf();
        v661[1] = v666;
        if (NativeSupport.hasException()) {
            // goto LABEL_626;
        }
        v667 = Long.valueOf();
        v661[2] = v667;
        if (NativeSupport.hasException()) {
            // goto LABEL_626;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_626;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_626;
        }
        v671 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_626;
        }
        if (Long.class == 0) {
            // goto LABEL_626;
        }
        if (self.longValue == 0) {
            // goto LABEL_626;
        }
        v775 = v671.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_626;
        }
        if (GLFW.class == 0) {
            // goto LABEL_626;
        }
        v626 = env;
        if (GLFW.glfwSwapBuffers == 0) {
            // label LABEL_630:
            v676 = NativeSupport.raw(a1);
            // goto LABEL_634;
        }
        NativeSupport.raw(a1, GLFW.class, GLFW.glfwSwapBuffers, v775);
        if (0 <= 0) {
            v679 = -(0 != 0);
        }
        v776 = __PAIR64__((int)(v32 >>> 32), v783);
        if (v32 < 0) {
            if (((int)v783) == 0) {
                if (v679 != 0) {
                    return 0L;
                }
                if (v775 <= 0) {
                    v679 = -(v775 != 0);
                }
            }
        } else {
            if (((int)v783) == 0) {
                if (v679 == 0) {
                    return 0L;
                }
                v683 = env;
                if (GL32C.glDeleteSync == 0) {
                    v684 = NativeSupport.raw(a1);
                    // goto LABEL_657;
                }
                NativeSupport.raw(a1, GL32C.class, GL32C.glDeleteSync, &0);
                return 0L;
                v684 = NativeSupport.exceptionOccurred();
                // label LABEL_657:
                v479 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_690;
                }
                if ((NativeSupport.raw(a1, v684, RuntimeException.class)) == 0) {
                    // goto LABEL_468;
                }
                if (((int)(NativeSupport.raw(2372, v774))) != 0) {
                    // goto LABEL_448;
                }
                v693 = Object.lookup();
                return 0L;
                v695 = new Class[3];
                v695[0] = MethodHandles.Lookup.class;
                v695[1] = String.class;
                v695[2] = MethodType.class;
                v702 = MethodType.methodType();
                return 0L;
                v693.findStatic();
                return 0L;
                v707 = new Class[3];
                v707[0] = Object.class;
                v707[1] = Long.TYPE;
                v707[2] = Long.TYPE;
                v716 = MethodType.methodType();
                v718 = new Object[3];
                v718[0] = v693;
                v718[1] = "\u00e2";
                v718[2] = v716;
                v774 = InternalUtil.invokeMethodHandle();
                v774 = InternalUtil.spreadOf();
                v530 = NewGlobalRef(v774);
                // label LABEL_721:
                v774 = sub_46EF4360ED20(a1, 2372, v530);
                // goto LABEL_448;
            }
        }
        if (v679 == 0) {
            return 0L;
        }
        v688 = env;
        if (GL32C.glDeleteSync == 0) {
            v689 = NativeSupport.raw(a1);
            // goto LABEL_689;
        }
        NativeSupport.raw(a1, GL32C.class, GL32C.glDeleteSync, v775);
        return 0L;
        v689 = NativeSupport.exceptionOccurred();
        // label LABEL_689:
        v479 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_690;
        }
        if ((NativeSupport.raw(a1, v689, RuntimeException.class)) == 0) {
            // goto LABEL_468;
        }
        if (((int)(NativeSupport.raw(2378, v774))) != 0) {
            // goto LABEL_448;
        }
        v727 = Object.lookup();
        v729 = new Class[3];
        v729[0] = MethodHandles.Lookup.class;
        v729[1] = String.class;
        v729[2] = MethodType.class;
        v736 = MethodType.methodType();
        v727.findStatic();
        v741 = new Class[3];
        v741[0] = Object.class;
        v741[1] = Long.TYPE;
        v741[2] = Long.TYPE;
        v750 = MethodType.methodType();
        v752 = new Object[3];
        v752[0] = v727;
        v752[1] = "\u00e2";
        v752[2] = v750;
        v774 = InternalUtil.invokeMethodHandle();
        v774 = InternalUtil.spreadOf();
        v530 = NewGlobalRef(v774);
        // goto LABEL_721;
        // label LABEL_626:
        v676 = NativeSupport.exceptionOccurred();
        // label LABEL_634:
        // label LABEL_435:
        if (0 <= 0) {
            v471 = -(0 != 0);
        }
        v776 = (int)v783;
        if (v32 < 0) {
            if (((int)v783) != 0) {
                // goto LABEL_463;
            }
            if (v471 != 0) {
                // goto LABEL_467;
            }
            // goto LABEL_461;
        }
        if (((int)v783) != 0) {
            // goto LABEL_463;
        }
        if (v471 == 0) {
            // label LABEL_461:
            if (v775 <= 0) {
                v471 = -(v775 != 0);
            }
            // label LABEL_463:
            if (v471 != 0) {
                GL32C.glDeleteSync(v775);
            }
            // label LABEL_467:
            if (v676 != 0) {
                // goto LABEL_468;
            }
            // label LABEL_470:
            // label LABEL_471:
            return 0L;
        }
        if (GL32C.class == 0) {
            // goto LABEL_444;
        }
        if (GL32C.class == 0) {
            // goto LABEL_444;
        }
        v475 = env;
        NativeSupport.raw(a1, GL32C.class, GL32C.glDeleteSync, &0);
        if (NativeSupport.hasException()) {
            // label LABEL_444:
            v476 = NativeSupport.exceptionOccurred();
            // goto LABEL_445;
        }
        // goto LABEL_461;
        v476 = NativeSupport.raw(a1);
        // label LABEL_445:
        v479 = env;
        if (RuntimeException.class == 0) {
            // label LABEL_690:
            NativeSupport.raw(a1);
            // goto LABEL_468;
        }
        if ((NativeSupport.raw(a1, v476, RuntimeException.class)) == 0) {
            // label LABEL_468:
            v492 = env;
            // goto LABEL_469;
        }
        if (((int)(NativeSupport.raw(2381, v774))) == 0) {
            v499 = Object.lookup();
            return 0L;
            v501 = new Class[3];
            v501[0] = MethodHandles.Lookup.class;
            v501[1] = String.class;
            v501[2] = MethodType.class;
            v508 = MethodType.methodType();
            return 0L;
            v499.findStatic();
            return 0L;
            v513 = new Class[3];
            v513[0] = Object.class;
            v513[1] = Long.TYPE;
            v513[2] = Long.TYPE;
            v522 = MethodType.methodType();
            v524 = new Object[3];
            v524[0] = v499;
            v524[1] = "\u00e2";
            v524[2] = v522;
            v774 = InternalUtil.invokeMethodHandle();
            v774 = InternalUtil.spreadOf();
            v530 = NewGlobalRef(v774);
            // goto LABEL_721;
        }
        // label LABEL_448:
        v481 = new Object[3];
        v481[0] = v476;
        v486 = Long.valueOf();
        v481[1] = v486;
        v487 = Long.valueOf();
        v481[2] = v487;
        v491 = InternalUtil.invokeSpread();
        if (v491 != 0) {
            v492 = env;
            // label LABEL_469:
            NativeSupport.raw(a1);
            return 0L;
        }
        // goto LABEL_470;
    }

    // native EA: 0x46ef42e238f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void H(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            byte v34;
            long v47;
            long v49;
            long v52;
            long v57;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v87;
            long v91;
            long v96;
            long v100;
            long v117;
            long v118;
            long v121;
            long v122;
            long v124;
            long v128;
            long v136;
            long v141;
            long v144;
            long v148;
            long v154;
            long v155;
            long v161;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;

        v166 = 0;
        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v7 = arg0[0] instanceof Long;
                if (v7 != 0) {
                    if (arg0[0] != 0) {
                        v165 = arg0[0].longValue();
                        v166 = 1;
                        if ((((int)v166) >= arg0.length) || (((int)v166) < 0)) {
                            // goto LABEL_95;
                        }
                        v165 = arg0[v166];
                        if ((v165 instanceof CompletableFuture) == 0) {
                            // goto LABEL_48;
                        }
                        v18 = ye.b ^ v165;
                        if (((int)(NativeSupport.raw(2355, v161))) == 0) {
                            v47 = Object.lookup();
                            return;
                            v49 = new Class[3];
                            v52 = env;
                            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
                            v49[1] = String.class;
                            v49[2] = MethodType.class;
                            v57 = MethodType.methodType();
                            v47.findStatic();
                            v64 = new Class[2];
                            v70 = GetStaticObjectField(Long.class);
                            v64[0] = v70;
                            v64[1] = Long.TYPE;
                            v73 = MethodType.methodType();
                            v75 = new Object[3];
                            v75[0] = v47;
                            v75[1] = "\u00e2";
                            v75[2] = v73;
                            v161 = InternalUtil.invokeMethodHandle();
                            v161 = InternalUtil.spreadOf();
                            v81 = NewGlobalRef(v161);
                            v161 = sub_46EF4360ED20(a1, 2355, v81);
                        }
                        v20 = new Object[2];
                        v25 = Long.valueOf();
                        v20[0] = v25;
                        v26 = Long.valueOf();
                        v20[1] = v26;
                        v30 = InternalUtil.invokeSpread();
                        v164 = v30.intValue();
                        v165 = v164;
                        if (v164 != 0) {
                            // label LABEL_30:
                            v34 = v165 instanceof Long;
                            if (v34 != 0) {
                                if (v165 != 0) {
                                    v164 = v165.longValue();
                                    v165 = v164;
                                    if ((v164 != 0) || (, v164 != 0)) {
                                        GL32C.glDeleteSync(v164);
                                    }
                                    return;
                                }
                                // goto LABEL_94;
                            }
                            // label LABEL_48:
                            // goto LABEL_95;
                        }
                        if (v165 == 0) {
                            return;
                        }
                        v165 = v18 ^ 0x7ADCEF064AF0;
                        if (((int)(NativeSupport.raw(2357, v161))) == 0) {
                            v96 = Object.lookup();
                            v100 = new Class[2];
                            v100[0] = Object.class;
                            v100[1] = Object.class;
                            v163 = MethodType.methodType();
                            v167 = new Class[3];
                            v117 = env;
                            v118 = NativeSupport.raw(a1, Long.class);
                            v167[0] = v118;
                            v167[1] = Long.class;
                            v167[2] = Throwable.class;
                            v155 = (int)(((int)(v167 >>> 32)) >>> 32);
                            v121 = MethodType.methodType();
                            v155 = 6;
                            v122 = MethodHandleNatives.linkMethodHandleConstant();
                            v124 = new Class[2];
                            v124[0] = Long.class;
                            v124[1] = Throwable.class;
                            v169 = MethodType.methodType();
                            return;
                            v128 = new Class[6];
                            v128[0] = MethodHandles.Lookup.class;
                            v128[1] = String.class;
                            v128[2] = MethodType.class;
                            v128[3] = MethodType.class;
                            v128[4] = MethodHandle.class;
                            v128[5] = MethodType.class;
                            v136 = MethodType.methodType();
                            return;
                            v168 = v96.findStatic();
                            return;
                            v141 = new Class[1];
                            v141[0] = Long.TYPE;
                            v144 = MethodType.methodType();
                            v148 = new Object[6];
                            v148[0] = v96;
                            v148[1] = "apply";
                            v148[2] = v144;
                            v148[3] = v163;
                            v148[4] = v122;
                            v148[5] = v169;
                            v161 = InternalUtil.invokeMethodHandle();
                            v161 = InternalUtil.spreadOf();
                            v154 = NewGlobalRef(v161);
                            v161 = sub_46EF4360ED20(a1, 2357, v154);
                        }
                        v83 = new Object[1];
                        v87 = Long.valueOf();
                        v83[0] = v87;
                        v91 = InternalUtil.invokeSpread();
                        if (v164 != 0) {
                            v164 = v164.handle(v91);
                            if (v164 != 0) {
                                v164 = v164.join();
                                // goto LABEL_30;
                            }
                        }
                    }
                    // label LABEL_94:
                    // label LABEL_95:
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef42e25450  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Y(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v33;
            long v35;
            long v38;
            long v43;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v77;
            long v80;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v99;
            byte v103;
            long v105;
            long v107;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v133;
            long v134;
            long v138;
            long v140;
            long v146;
            long v147;
            long v151;
            long v154;
            long v156;
            long v163;
            long v168;
            long v171;
            long v179;
            long v181;
            long v187;
            long v189;
            long v195;
            long v197;
            long v204;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // label LABEL_147:
                        return;
                    }
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(2364, v204))) == 0) {
                        v33 = Object.lookup();
                        return;
                        v35 = new Class[3];
                        v38 = env;
                        NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
                        v35[1] = String.class;
                        v35[2] = MethodType.class;
                        v43 = MethodType.methodType();
                        v33.findStatic();
                        v50 = new Class[2];
                        v56 = GetStaticObjectField(Long.class);
                        v50[0] = v56;
                        v50[1] = Long.TYPE;
                        v59 = MethodType.methodType();
                        v61 = new Object[3];
                        v61[0] = v33;
                        v61[1] = "\u00e2";
                        v61[2] = v59;
                        v204 = InternalUtil.invokeMethodHandle();
                        v204 = InternalUtil.spreadOf();
                        v67 = NewGlobalRef(v204);
                        v204 = sub_46EF4360ED20(a1, 2364, v67);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    v27 = v25.intValue();
                    if (v27 != 0) {
                        // goto LABEL_25;
                    }
                    // goto LABEL_62;
                    v69 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_81;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_62:
                    v69 = env;
                    v70 = NativeSupport.raw(a1, self, self.v);
                    if (v70 == 0) {
                        return;
                    }
                    // goto LABEL_194;
                    v72 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_131;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_194:
                    v72 = env;
                    if (self.v == 0) {
                        // goto LABEL_131;
                    }
                    v73 = NativeSupport.raw(a1, self, self.v);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    if (SY.class == 0) {
                        // goto LABEL_102;
                    }
                    if (self.X == 0) {
                        // goto LABEL_102;
                    }
                    if (v73 != 0) {
                        v73.X();
                        // label LABEL_25:
                        self.v = 0;
                        return;
                        // goto LABEL_102;
                    }
                    // label LABEL_129:
                    v72 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_102;
                    // label LABEL_131:
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_132;
                    // goto LABEL_102;
                    // goto LABEL_80;
                    // label LABEL_81:
                    v77 = NativeSupport.raw(a1);
                    // label LABEL_82:
                    v80 = env;
                    if (RuntimeException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_151;
                    }
                    if ((NativeSupport.raw(a1, v77, RuntimeException.class)) == 0) {
                        v99 = env;
                        // label LABEL_98:
                        v103 = NativeSupport.raw(a1, v77, RuntimeException.class);
                        // label LABEL_134:
                        if (v103 != 0) {
                            if (((int)(NativeSupport.raw(2368, v204))) == 0) {
                                v154 = Object.lookup();
                                return;
                                v156 = new Class[3];
                                v156[0] = MethodHandles.Lookup.class;
                                v156[1] = String.class;
                                v156[2] = MethodType.class;
                                v163 = MethodType.methodType();
                                return;
                                v154.findStatic();
                                return;
                                v168 = new Class[3];
                                v171 = env;
                                NativeSupport.raw(a1, v168, 0, Object.class);
                                v168[1] = Long.TYPE;
                                v168[2] = Long.TYPE;
                                v179 = MethodType.methodType();
                                v181 = new Object[3];
                                v181[0] = v154;
                                v181[1] = "\u00e2";
                                v181[2] = v179;
                                v204 = InternalUtil.invokeMethodHandle();
                                v204 = InternalUtil.spreadOf();
                                v187 = NewGlobalRef(v204);
                                v204 = sub_46EF4360ED20(a1, 2368, v187);
                            }
                            v140 = new Object[3];
                            v140[0] = v77;
                            v146 = Long.valueOf();
                            v140[1] = v146;
                            v147 = Long.valueOf();
                            v140[2] = v147;
                            v151 = InternalUtil.invokeSpread();
                            if (v151 != 0) {
                                // label LABEL_146:
                                Throw(v151);
                                return;
                            }
                            // goto LABEL_147;
                        }
                        // label LABEL_151:
                        Throw(v77);
                        return;
                    }
                    if (((int)(NativeSupport.raw(2365, v204))) != 0) {
                        // goto LABEL_85;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_102;
                    }
                    if (lookup == 0) {
                        // goto LABEL_102;
                    }
                    v105 = Object.lookup();
                    // goto LABEL_102;
                    v83 = env;
                    if (Class.class == 0) {
                        // goto LABEL_122;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v83 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                    v83 = env;
                    if (String.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 1, String.class);
                    v83 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_102;
                    }
                    v114 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    // goto LABEL_102;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_102;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        v98 = NativeSupport.raw(a1);
                        // goto LABEL_132;
                    }
                    v197 = NativeSupport.raw(a1, "d");
                    v105.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    if (RuntimeException.class == 0) {
                        v151 = NativeSupport.exceptionOccurred();
                        // goto LABEL_146;
                    }
                    v121 = env;
                    v122 = NativeSupport.raw(a1, 3, Class.class, 0, v197, v114);
                    v121 = env;
                    NativeSupport.raw(a1, v122, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_121;
                    }
                    v127 = env;
                    if (Long.TYPE == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_191;
                    }
                    v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v122[1] = v129;
                    v122[2] = Long.TYPE;
                    // label LABEL_121:
                    // label LABEL_191:
                    v99 = env;
                    // goto LABEL_98;
                    v121 = env;
                    v189 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                    v189[0] = v105;
                    v189[1] = "\u00e2";
                    v189[2] = v133;
                    v204 = InternalUtil.invokeMethodHandle();
                    v204 = InternalUtil.spreadOf();
                    v195 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(a1, 2365, v195);
                    // label LABEL_85:
                    v83 = env;
                    v84 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v84[0] = v134;
                    v90 = Long.valueOf();
                    v84[1] = v90;
                    v91 = Long.valueOf();
                    v84[2] = v91;
                    v95 = InternalUtil.invokeSpread();
                    v97 = env;
                    if (NativeSupport.hasException()) {
                        v98 = NativeSupport.raw(a1);
                        // label LABEL_132:
                        v138 = env;
                        if (RuntimeException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_151;
                        }
                        v103 = NativeSupport.raw(a1, v98, RuntimeException.class);
                        // goto LABEL_134;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v95 == 0) {
                            // goto LABEL_129;
                        }
                        Throw(v95);
                    }
                    // label LABEL_102:
                    v98 = NativeSupport.exceptionOccurred();
                    // goto LABEL_132;
                    // label LABEL_122:
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_132;
                    // goto LABEL_121;
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                    // label LABEL_80:
                    v77 = NativeSupport.exceptionOccurred();
                    // goto LABEL_82;
                }
            }
        }
    }

    // native EA: 0x46ef42e275f0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void a(Object[] arg0) {
            byte v7;
            byte v15;
            long v28;

        if (arg0 == 0) {
            // goto LABEL_22;
        }
        if (arg0.length <= 0) {
            // goto LABEL_22;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_22:
            return;
        }
        if (arg0[0] != 0) {
            v28 = arg0[0].longValue();
            GLFW.glfwMakeContextCurrent(v28);
            if ((1 >= arg0.length) || (1 < 0)) {
            } else {
                v15 = arg0[1] instanceof GLCapabilities;
                if (v15 != 0) {
                    GL.setCapabilities(arg0[1]);
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef42e279a0  ((JLjava/lang/Long;Ljava/lang/Throwable;)Ljava/lang/Long;)
    // lift confidence: low
    private static Long lambda$discardPresentation$0(long arg0, Long arg1, Throwable arg2) {
            long v17;
            long v18;
            long v21;
            long v23;
            long v29;
            long v30;
            long v34;
            long v35;
            long v39;
            long v41;
            long v48;
            long v54;
            long v62;
            long v64;
            long v70;
            long v74;
            long v75;
            long v76;
            long v78;

        // goto LABEL_7;
        if (Long.class == 0) {
            // goto LABEL_17;
        }
        if (self.longValue == 0) {
            // goto LABEL_17;
        }
        v76 = arg1.longValue();
        // label LABEL_7:
        v76 = Long.valueOf(v76);
        return null;
        // goto LABEL_17;
        v17 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_17:
        v18 = NativeSupport.exceptionOccurred();
        // goto LABEL_18;
        v18 = NativeSupport.raw(a1);
        // label LABEL_18:
        v21 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_33;
        }
        if ((NativeSupport.raw(a1, v18, RuntimeException.class)) == 0) {
            // label LABEL_33:
            v35 = env;
            // goto LABEL_34;
        }
        v78 = arg0 ^ ye.b;
        if (((int)(NativeSupport.raw(2371, v74))) == 0) {
            v39 = Object.lookup();
            return null;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v75 = v39.findStatic();
            return null;
            v54 = new Class[3];
            v54[0] = Object.class;
            v54[1] = Long.TYPE;
            v54[2] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v39;
            v64[1] = "\u00e2";
            v64[2] = v62;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(a1, 2371, v70);
        }
        v23 = new Object[3];
        v23[0] = v18;
        v29 = Long.valueOf();
        v23[1] = v29;
        v30 = Long.valueOf();
        v23[2] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 != 0) {
            v35 = env;
            // label LABEL_34:
            NativeSupport.raw(a1, v34);
            return null;
        }
    }

    private Long lambda$presentOverlay$0(short arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int[] arg6, long arg7) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef42e28540  ((JLjava/util/concurrent/CompletableFuture;J)V)
    // lift confidence: low
    private void lambda$destroy$0(long arg0, CompletableFuture arg1, long arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            boolean v26;
            long v31;
            long v41;
            long v43;
            long v50;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            int v78;
            long v82;
            long v88;
            long v89;
            long v91;
            long v94;
            long v95;
            long v97;
            long v100;
            long v105;
            long v106;
            long v110;
            long v112;
            long v113;
            long v114;
            long v123;
            long v124;
            long v130;
            long v131;
            long v135;
            long v137;
            long v138;
            long v140;
            long v147;
            long v149;
            long v153;
            long v158;
            long v160;
            long v163;
            long v165;
            long v171;
            long v172;
            long v175;
            long v182;
            long v184;
            long v190;
            long v191;
            long v196;
            long v198;
            long v201;
            long v202;
            long v204;
            long v207;
            long v209;
            long v211;
            long v217;
            byte v218;
            long v219;
            long v220;
            long v224;
            long v225;
            long v226;
            long v227;

        v12 = ye.b ^ arg0;
        v225.m256i_i64[1] = 0x722FBFBAE847;
        v225.m256i_i64[0] = v12;
        if (((int)(NativeSupport.raw(2374, v227))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v41.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v41;
            v70[1] = "\u00e2";
            v70[2] = v68;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 2374, v76);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v224 = v24.intValue();
        v26 = ((int)v224) == 0;
        if (!v26) {
            // label LABEL_18:
            v225.m256i_i64[0] = v12 ^ 0x675ABE79B7B;
            v225.m256i_i32[2] = 1;
            if (Object.class == 0) {
                // goto LABEL_107;
            }
            v225.m256i_i64[1] = new Object[v225.m256i_u32[2]];
            if (v225.m256i_i64[1] == 0) {
                // goto LABEL_107;
            }
            *(v225.m256i_u64[1]) = *v225.m256i_i8;
            v225.m256i_i64[0] = v225.m256i_i64[2];
            *(v225.m256i_u64[2]) = *(v225.m256i_u64[1]);
            v225.m256i_i64[1] = v225.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_107;
            }
            v31 = env;
            v225.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v225.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v225.m256i_i32[6] = 0;
            v225.m256i_i64[2] = v225.m256i_i64[3];
            v225.m256i_i64[3] = v225.m256i_i64[2];
            v225.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (ye.class == 0) {
                // goto LABEL_107;
            }
            if (self.Y == 0) {
                // goto LABEL_107;
            }
            self.Y(v225);
            GLFW.glfwMakeContextCurrent(&0);
            GL.setCapabilities(&0);
            return;
            // goto LABEL_107;
            // label LABEL_193:
            v158 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_107;
            // label LABEL_195:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_108;
            // label LABEL_164:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_108;
        }
        v225.m256i_i64[0] = v12 ^ 0x722FBFBAE847;
        v225.m256i_i64[1] = arg1;
        v225.m256i_i32[4] = 2;
        if (Object.class == 0) {
            v89 = NativeSupport.exceptionOccurred();
            v91 = env;
            if (RuntimeException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_110;
            }
            if ((NativeSupport.raw(a1, v89, RuntimeException.class)) != 0) {
                // goto LABEL_89;
            }
            if ((v89 instanceof RuntimeException) == 0) {
                // goto LABEL_110;
            }
            // goto LABEL_119;
        }
        v225.m256i_i64[2] = new Object[v225.m256i_u32[4]];
        if (v225.m256i_i64[2] != 0) {
            v78 = *(v225.m256i_u64[1]);
            v225.m256i_i64[1] = v225.m256i_i64[2];
            v225.m256i_i64[2] = *((v78) + 1);
            v226 = 1;
            v225.m256i_i64[3] = v226;
            if ((*((v78) + 1)) == 0) {
                // goto LABEL_84;
            }
            *((v78) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            *(v225.m256i_u64[1]) = *v225.m256i_i8;
            v225.m256i_i64[0] = v225.m256i_i64[2];
            *(v225.m256i_u64[2]) = *(v225.m256i_u64[1]);
            v225.m256i_i64[1] = v225.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            v82 = env;
            if (Long.valueOf == 0) {
                v95 = NativeSupport.raw(a1);
                // goto LABEL_87;
            }
            v225.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v225.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v225.m256i_i32[6] = 0;
            v225.m256i_i64[2] = v225.m256i_i64[3];
            v225.m256i_i64[3] = v225.m256i_i64[2];
            v225.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (ye.class == 0) {
                // goto LABEL_86;
            }
            if (self.H == 0) {
                // goto LABEL_86;
            }
            if (0 != 0) {
                0.H(v225);
                v225.m256i_i64[0] = 0;
                if (arg2 == 0) {
                    // label LABEL_79:
                    // goto LABEL_18;
                }
                if (GL32C.class == 0) {
                    // goto LABEL_137;
                }
                if (GL32C.class == 0) {
                    // goto LABEL_137;
                }
                v88 = env;
                NativeSupport.raw(a1, GL32C.class, GL32C.glDeleteSync, arg2);
                // goto LABEL_79;
                // goto LABEL_137;
                // label LABEL_188:
                v138 = NativeSupport.raw(a1);
                // goto LABEL_189;
            } else {
                // label LABEL_84:
                v94 = env;
                if (NullPointerException.class == 0) {
                    v95 = NativeSupport.raw(a1);
                    // goto LABEL_87;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_86:
        v95 = NativeSupport.exceptionOccurred();
        // label LABEL_87:
        v97 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        if ((NativeSupport.raw(a1, v95, RuntimeException.class)) != 0) {
            // label LABEL_89:
            // goto LABEL_90;
        }
        if ((v95 instanceof RuntimeException) == 0) {
            // goto LABEL_103;
        }
        // label LABEL_119:
        v225.m256i_i64[0] = 0x19454C686C496AD0;
        v225.m256i_i64[1] = v12;
        if (((int)(NativeSupport.raw(2376, v227))) != 0) {
            // label LABEL_120:
            v123 = env;
            if (Object.class == 0) {
                v172 = NativeSupport.raw(a1);
                // label LABEL_201:
                v209 = env;
                if (RuntimeException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_110;
                }
                if ((NativeSupport.raw(a1, v172, RuntimeException.class)) == 0) {
                    // goto LABEL_110;
                }
                // goto LABEL_89;
            }
            v124 = NativeSupport.raw(a1, 3, Object.class, 0);
            v124[0] = v95;
            v130 = Long.valueOf();
            v124[1] = v130;
            v131 = Long.valueOf();
            v124[2] = v131;
            v135 = InternalUtil.invokeSpread();
            if (v135 != 0) {
                Throw();
            } else {
                v207 = env;
                if (NullPointerException.class == 0) {
                    v172 = NativeSupport.raw(a1);
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_200:
            v172 = NativeSupport.exceptionOccurred();
            // goto LABEL_201;
        }
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        if (lookup == 0) {
            // goto LABEL_200;
        }
        v137 = Object.lookup();
        // goto LABEL_200;
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_188;
        }
        v175 = NativeSupport.raw(a1, 3, Class.class, 0);
        v88 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
        v88 = env;
        if (String.class == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, v175, 1, String.class);
        v88 = env;
        if (MethodType.class == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, v175, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_137;
        }
        v182 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        // goto LABEL_137;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_137;
        }
        v184 = env;
        if (self.findStatic == 0) {
            v138 = NativeSupport.raw(a1);
            // goto LABEL_189;
        }
        v220 = NativeSupport.raw(a1, "d");
        v137.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (RuntimeException.class == 0) {
            v114 = NativeSupport.exceptionOccurred();
            // goto LABEL_109;
        }
        v190 = env;
        v191 = NativeSupport.raw(a1, 3, Class.class, 0, v220, v182);
        v190 = env;
        NativeSupport.raw(a1, v191, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_187:
            v202 = NativeSupport.exceptionOccurred();
            // goto LABEL_216;
        }
        v196 = env;
        if (Long.TYPE == 0) {
            v202 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v191[1] = v198;
        v191[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_187;
        }
        v201 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v190 = env;
        v211 = NativeSupport.raw(a1, 3, Object.class, 0, v191);
        v211[0] = v137;
        v211[1] = "\u00e2";
        v211[2] = v201;
        v227 = InternalUtil.invokeMethodHandle();
        v227 = InternalUtil.spreadOf();
        v217 = NewGlobalRef(v227);
        v227 = sub_46EF4360ED20(a1, 2376, v217);
        // goto LABEL_120;
        // goto LABEL_187;
        v202 = NativeSupport.raw(a1);
        // label LABEL_216:
        v218 = v202 instanceof RuntimeException;
        if (v218 == 0) {
            // goto LABEL_110;
        }
        // label LABEL_90:
        v225.m256i_i64[0] = 0x19454C686C496AD0;
        v225.m256i_i64[1] = v12;
        if (((int)(NativeSupport.raw(2380, v227))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_107;
            }
            if (lookup == 0) {
                // goto LABEL_107;
            }
            v112 = Object.lookup();
            // goto LABEL_107;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_164;
            }
            v140 = NativeSupport.raw(a1, 3, Class.class, 0);
            v31 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_164;
            }
            NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
            v31 = env;
            if (String.class == 0) {
                // goto LABEL_164;
            }
            NativeSupport.raw(a1, v140, 1, String.class);
            v31 = env;
            if (MethodType.class == 0) {
                // goto LABEL_164;
            }
            NativeSupport.raw(a1, v140, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_107;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            // goto LABEL_107;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_107;
            }
            v149 = env;
            if (self.findStatic == 0) {
                v113 = NativeSupport.raw(a1);
                // goto LABEL_108;
            }
            v219 = NativeSupport.raw(a1, "d");
            v112.findStatic();
            // goto LABEL_107;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_164;
            }
            v153 = NativeSupport.raw(a1, 3, Class.class, 0, v219, v147);
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_164;
            }
            NativeSupport.raw(a1, v153, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_107:
                v113 = NativeSupport.exceptionOccurred();
                // label LABEL_108:
                // label LABEL_109:
                // goto LABEL_110;
            }
            v158 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_195;
            }
            v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v153[1] = v160;
            v153[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_107;
            }
            v163 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_164;
            }
            v165 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
            v165[0] = v112;
            v165[1] = "\u00e2";
            v165[2] = v163;
            if (InternalUtil.class == 0) {
                // goto LABEL_107;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_107;
            }
            v227 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_107;
            }
            v227 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v171 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 2380, v171);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_164;
        }
        v100 = NativeSupport.raw(a1, 3, Object.class, 0);
        v100[0] = v113;
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_107;
        }
        v105 = Long.valueOf();
        v100[1] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v106 = Long.valueOf();
        v100[2] = v106;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_107;
        }
        v110 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (v110 == 0) {
            // goto LABEL_193;
        }
        Throw();
        // goto LABEL_107;
        // label LABEL_137:
        v138 = NativeSupport.exceptionOccurred();
        // label LABEL_189:
        v204 = env;
        if ((NativeSupport.raw(a1, v138, RuntimeException.class)) == 0) {
            // goto LABEL_103;
        }
        // goto LABEL_89;
        NativeSupport.raw(a1);
        // label LABEL_103:
        // label LABEL_110:
        GLFW.glfwMakeContextCurrent(&0);
        GL.setCapabilities(&0);
        if (v138 != 0) {
            Throw(v138);
        }
    }

    // native EA: 0x46ef42e2ac90  ((J)V)
    // lift confidence: low
    private void lambda$start$1(long arg0) {
            long v9;
            long v11;
            long v12;
            long v18;
            long v19;
            long v23;
            long v28;
            long v37;
            long v38;
            long v39;
            long v41;
            long v42;
            long v44;
            long v46;
            long v48;
            long v55;
            long v57;
            long v63;
            long v66;
            long v72;
            long v74;
            long v80;
            Object[] v93 = new Object[5];
            Object[] v94 = new Object[10];

        v9 = ye.b ^ arg0;
        if (((int)(NativeSupport.raw(2385, stack))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_39;
            }
            if (lookup == 0) {
                // goto LABEL_39;
            }
            v37 = Object.lookup();
            // goto LABEL_39;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_76;
            }
            v48 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_76;
            }
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_76;
            }
            NativeSupport.raw(a1, v48, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_76;
            }
            NativeSupport.raw(a1, v48, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_39;
            }
            v55 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            // goto LABEL_39;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_39;
            }
            v57 = env;
            if (self.findStatic == 0) {
                v38 = NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            NativeSupport.raw(a1, "d");
            v37.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (Long.class == 0) {
                // goto LABEL_39;
            }
            v63 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_98;
            }
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_76;
            }
            v66 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_76;
            }
            NativeSupport.raw(a1, v66, 0, Object.class);
            v66[1] = Long.TYPE;
            v66[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_39;
            }
            v72 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_76;
            }
            v74 = NativeSupport.raw(a1, 3, Object.class, 0, v66, v55);
            v74[0] = v37;
            v74[1] = "W";
            v74[2] = v72;
            if (InternalUtil.class == 0) {
                // goto LABEL_39;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_39;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_39;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v80 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v11 = env;
        if (Object.class != 0) {
            v12 = NativeSupport.raw(a1, 3, Object.class, 0);
            v12[0] = self;
            v18 = Long.valueOf();
            v12[1] = v18;
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v19 = Long.valueOf();
            v12[2] = v19;
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v23 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (GLFW.class == 0) {
                // goto LABEL_39;
            }
            if (GLFW.class == 0) {
                // goto LABEL_39;
            }
            v28 = env;
            if (GLFW.glfwMakeContextCurrent == 0) {
                // goto LABEL_76;
            }
            NativeSupport.raw(a1, GLFW.class, GLFW.glfwMakeContextCurrent, stack);
            if (NativeSupport.hasException()) {
                // label LABEL_39:
                v38 = NativeSupport.exceptionOccurred();
                // label LABEL_40:
                v41 = env;
                if (RuntimeException.class == 0) {
                    NativeSupport.raw(a1);
                } else {
                    if ((NativeSupport.raw(a1, v38, RuntimeException.class)) != 0) {
                        // label LABEL_47:
                        // goto LABEL_84;
                    }
                }
                v44 = env;
                if ((NativeSupport.raw(a1, v38, Error.class)) == 0) {
                    // goto LABEL_94;
                }
                // goto LABEL_47;
                // label LABEL_93:
                NativeSupport.raw(a1);
                // goto LABEL_94;
            }
            // label LABEL_24:
            v28 = env;
            if (GL.setCapabilities == 0) {
                // goto LABEL_76;
            }
            NativeSupport.raw(a1, GL.class, GL.setCapabilities, stack);
            v28 = env;
            NativeSupport.raw(a1, GLFW.class, GLFW.glfwSwapInterval, stack);
            return;
            // goto LABEL_39;
            // label LABEL_76:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_40;
            // goto LABEL_39;
            v63 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            // goto LABEL_24;
            // label LABEL_98:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_40;
            v39 = NativeSupport.exceptionOccurred();
            v46 = env;
            if ((NativeSupport.raw(a1, v39, RuntimeException.class)) != 0) {
                // goto LABEL_47;
            }
            // label LABEL_82:
            v44 = env;
            if ((NativeSupport.raw(a1, v39, Error.class)) == 0) {
                // goto LABEL_94;
            }
            // goto LABEL_84;
            // goto LABEL_93;
            // label LABEL_81:
            NativeSupport.raw(a1);
            // goto LABEL_82;
            v42 = NativeSupport.exceptionOccurred();
        } else {
            v42 = NativeSupport.raw(a1);
        }
        v46 = env;
        if ((NativeSupport.raw(a1, v42, RuntimeException.class)) != 0) {
            // label LABEL_84:
            GLFW.glfwMakeContextCurrent(0);
            GL.setCapabilities(0);
            if (v42 == 0) {
                return;
            }
            // label LABEL_94:
            Throw(v42);
            return;
        }
        // goto LABEL_82;
        // goto LABEL_81;
    }

    // native EA: 0x46ef42e2bcf0  ((Ljava/lang/Runnable;)Ljava/lang/Thread;)
    // lift confidence: low
    private static Thread lambda$start$0(Runnable arg0) {
            long v7;
            long v14;

        v7 = new Thread();
        if (v7 != 0) {
            super.<init>(arg0);
            v14 = 1;
            if (v7 != 0) {
                v7.setDaemon(v14);
        }
        }
            return v14 = 1;
    }

    public static void V(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int p() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef42e2be80  (()I)
    // lift confidence: high
    public static int b() {
            return ye.p();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42e2bf50  ((Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;)
    // lift confidence: high
    private static RuntimeException a(RuntimeException arg0) {
        return arg0;
    }

    // native EA: 0x46ef42e2bf60  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x14FA;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (ye.d == 0) {
            // goto LABEL_206;
        }
        v158 = ye.d.get(v9);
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
        if (ye.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= ye.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(ye.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(ye.c, v40, 2);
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
        if (ye.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = ye.e.get(v158);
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
            if (((int)(NativeSupport.raw(2386, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 2386, v119);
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
            if (((int)(NativeSupport.raw(2387, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 2387, v125);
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
                        if (((int)(NativeSupport.raw(2388, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x650079002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 2388, v155);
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
            if (ye.class == 0) {
                // goto LABEL_185;
            }
            if (ye.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (ye.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, ye.class, ye.e);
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
        if (ye.d == 0) {
            // goto LABEL_206;
        }
        v158 = ye.d.putIfAbsent(v9);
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

    // native EA: 0x46ef42e2e240  ((IJIIJ)I)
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

    // native EA: 0x46ef42e2e340  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = ye.a(v73);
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

    // native EA: 0x46ef42e2ef40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ye.class == 0) {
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
        if (((int)(NativeSupport.raw(2389, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 2389, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(2390, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 2390, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(2391, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 2391, v86);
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

    // native EA: 0x46ef42e301b0  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2276;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (ye.g == 0) {
            // goto LABEL_214;
        }
        v166 = ye.g.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (ye.f == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= ye.f.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(ye.f, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(ye.f, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (ye.h == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = ye.h.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(2392, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 2392, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(2393, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 2393, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(2394, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x650079002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 2394, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (ye.class == 0) {
                // goto LABEL_193;
            }
            if (ye.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (ye.h == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, ye.class, ye.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (ye.g == 0) {
            // goto LABEL_214;
        }
        v166 = ye.g.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef42e32690  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef42e32760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = ye.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef42e33360  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (ye.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(2395, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 2395, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(2396, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 2396, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(2397, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 2397, v86);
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

    // native EA: 0x46ef42e345d0  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (ye.class == 0) {
            // goto LABEL_138;
        }
        if (ye.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ye.l == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ye.l.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ye.l[0] != 0) {
            // goto LABEL_7;
        }
        if (ye.class == 0) {
            // goto LABEL_138;
        }
        if (ye.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ye.k == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ye.k.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ye.k[0] != 0) && ((ye.k[0] instanceof String) != 0)) {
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
                    v62 = ((-32) + ((v5 >> 35) & 0x7F)) + ((((-32) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ye.k[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ye.k[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ye.k[0].toCharArray();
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
                        if (ye.class == 0) {
                            break;
                        }
                        if (ye.l == 0) {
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
                        if (ye.l == 0) {
                            // goto LABEL_135;
                        }
                        ye.l[(int)v6] = v50;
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

    // native EA: 0x46ef42e35490  (()V)
    // lift confidence: low
    private static void c() {
            long v42;
            long v44;
            long v46;
            long v48;
            long v49;
            long v51;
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
            long v71;
            long v73;
            long v75;
            long v77;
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
            long v144;
            long v145;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            Object[] v204 = new Object[4];
            Object[] v207 = new Object[3];
            Object[] v209 = new Object[3];
            Object[] v211 = new Object[4];
            Object[] v213 = new Object[4];
            Object[] v215 = new Object[4];
            Object[] v217 = new Object[5];
            Object[] v220 = new Object[5];
            Object[] v223 = new Object[5];
            Object[] v226 = new Object[5];
            Object[] v228 = new Object[8];
            Object[] v231 = new Object[4];
            Object[] v232 = new Object[6];
            Object[] v234 = new Object[8];
            Object[] v236 = new Object[8];
            Object[] v238 = new Object[8];
            Object[] v240 = new Object[8];
            Object[] v242 = new Object[6];
            Object[] v243 = new Object[6];
            Object[] v244 = new Object[6];
            Object[] v245 = new Object[11];

        if (((int)(NativeSupport.raw(2398, v169))) != 0) {
            if (ye.k == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x3A002E00610018);
            v169 = v42.intern();
            v44 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(env, 2398, v44);
            if (ye.k == 0) {
                // goto LABEL_63;
            }
        }
        ye.k[0] = v169;
        ye.k[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(2399, v168))) != 0) {
            if (ye.l == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v168 = v46.intern();
            v48 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(env, 2399, v48);
            if (ye.l == 0) {
                // goto LABEL_63;
            }
        }
        ye.l[1] = v168;
        ye.k[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(2400, v167))) != 0) {
            if (ye.l == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            v167 = v49.intern();
            v51 = NewGlobalRef(v167);
            v167 = sub_46EF4360ED20(env, 2400, v51);
            if (ye.l == 0) {
                // goto LABEL_63;
            }
        }
        ye.l[2] = v167;
        if (((int)(NativeSupport.raw(2401, v166))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v52 = NativeSupport.newString(stack);
            v166 = v52.intern();
            v54 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(env, 2401, v54);
        }
        ye.k[3] = v166;
        if (((int)(NativeSupport.raw(2402, v165))) != 0) {
        } else {
            __rdtsc();
            v55 = NativeSupport.newString(&0x4C006500420007);
            v165 = v55.intern();
            v57 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(env, 2402, v57);
        }
        ye.k[4] = v165;
        ye.k[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(2403, v164))) != 0) {
            if (ye.l == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v164 = v58.intern();
            v60 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(env, 2403, v60);
            if (ye.l == 0) {
                // goto LABEL_63;
            }
        }
        ye.l[5] = v164;
        if (((int)(NativeSupport.raw(2404, v163))) != 0) {
        } else {
            __rdtsc();
            v61 = NativeSupport.newString(&0x47001700550048);
            v163 = v61.intern();
            v63 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(env, 2404, v63);
        }
        ye.k[6] = v163;
        ye.k[7] = Long.TYPE;
        if (((int)(NativeSupport.raw(2405, v162))) != 0) {
            if (ye.l != 0) {
                // goto LABEL_56;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v64 = NativeSupport.newString(stack);
            v162 = v64.intern();
            v66 = NewGlobalRef(v162);
            v162 = sub_46EF4360ED20(env, 2405, v66);
            if (ye.l != 0) {
                // label LABEL_56:
                ye.l[7] = v162;
                if (((int)(NativeSupport.raw(2406, v161))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v67 = NativeSupport.newString(&0x22002800170029);
                    v161 = v67.intern();
                    v69 = NewGlobalRef(v161);
                    v161 = sub_46EF4360ED20(env, 2406, v69);
                }
                ye.k[8] = v161;
                if (((int)(NativeSupport.raw(2407, v160))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v160 = v71.intern();
                    v73 = NewGlobalRef(v160);
                    v160 = sub_46EF4360ED20(env, 2407, v73);
                }
                ye.k[9] = v160;
                if (((int)(NativeSupport.raw(2408, v159))) != 0) {
                } else {
                    __rdtsc();
                    v75 = NativeSupport.newString(&0x360069006D007A);
                    v159 = v75.intern();
                    v77 = NewGlobalRef(v159);
                    v159 = sub_46EF4360ED20(env, 2408, v77);
                }
                ye.k[10] = v159;
                if (((int)(NativeSupport.raw(2409, v158))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v79 = NativeSupport.newString(stack);
                    v158 = v79.intern();
                    v81 = NewGlobalRef(v158);
                    v158 = sub_46EF4360ED20(env, 2409, v81);
                }
                ye.k[11] = v158;
                if (((int)(NativeSupport.raw(2410, v157))) != 0) {
                } else {
                    __rdtsc();
                    v83 = NativeSupport.newString(&2752593);
                    v157 = v83.intern();
                    v85 = NewGlobalRef(v157);
                    v157 = sub_46EF4360ED20(env, 2410, v85);
                }
                ye.k[12] = v157;
                if (((int)(NativeSupport.raw(2411, v156))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v87 = NativeSupport.newString(stack);
                    v156 = v87.intern();
                    v89 = NewGlobalRef(v156);
                    v156 = sub_46EF4360ED20(env, 2411, v89);
                }
                ye.k[13] = v156;
                if (((int)(NativeSupport.raw(2412, v155))) != 0) {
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
                    v155 = v91.intern();
                    v93 = NewGlobalRef(v155);
                    v155 = sub_46EF4360ED20(env, 2412, v93);
                }
                ye.k[14] = v155;
                if (((int)(NativeSupport.raw(2413, v154))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v95 = NativeSupport.newString(stack);
                    v154 = v95.intern();
                    v97 = NewGlobalRef(v154);
                    v154 = sub_46EF4360ED20(env, 2413, v97);
                }
                ye.k[15] = v154;
                if (((int)(NativeSupport.raw(2414, v153))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v99 = NativeSupport.newString(stack);
                    v153 = v99.intern();
                    v101 = NewGlobalRef(v153);
                    v153 = sub_46EF4360ED20(env, 2414, v101);
                }
                ye.k[16] = v153;
                if (((int)(NativeSupport.raw(2415, v152))) != 0) {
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
                    v103 = NativeSupport.newString(stack);
                    v152 = v103.intern();
                    v105 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(env, 2415, v105);
                }
                ye.k[17] = v152;
                if (((int)(NativeSupport.raw(2417, v151))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v107 = NativeSupport.newString(stack);
                    v151 = v107.intern();
                    v109 = NewGlobalRef(v151);
                    v151 = sub_46EF4360ED20(env, 2417, v109);
                }
                ye.k[18] = v151;
                if (((int)(NativeSupport.raw(2419, v150))) != 0) {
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
                    v150 = v111.intern();
                    v113 = NewGlobalRef(v150);
                    v150 = sub_46EF4360ED20(env, 2419, v113);
                }
                ye.k[19] = v150;
                if (((int)(NativeSupport.raw(2420, v149))) != 0) {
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
                    v149 = v115.intern();
                    v117 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 2420, v117);
                }
                ye.k[20] = v149;
                if (((int)(NativeSupport.raw(2421, v148))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v119 = NativeSupport.newString(stack);
                    v148 = v119.intern();
                    v121 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 2421, v121);
                }
                ye.k[21] = v148;
                if (((int)(NativeSupport.raw(2422, v147))) != 0) {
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
                    v147 = v123.intern();
                    v125 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 2422, v125);
                }
                ye.k[22] = v147;
                if (((int)(NativeSupport.raw(2423, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v127 = NativeSupport.newString(stack);
                    v146 = v127.intern();
                    v129 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 2423, v129);
                }
                ye.k[23] = v146;
                if (((int)(NativeSupport.raw(2424, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v131 = NativeSupport.newString(stack);
                    v145 = v131.intern();
                    v133 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 2424, v133);
                }
                ye.k[24] = v145;
                if (((int)(NativeSupport.raw(2425, v144))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v135 = NativeSupport.newString(stack);
                    v144 = v135.intern();
                    v137 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 2425, v137);
                }
                ye.k[25] = v144;
                if (((int)(NativeSupport.raw(2426, v143))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v139 = NativeSupport.newString(stack);
                    v143 = v139.intern();
                    v141 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 2426, v141);
                }
                ye.k[26] = v143;
                return;
            }
        }
        // label LABEL_63:
    }

    // native EA: 0x46ef42e384c0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = ye.e(arg0);
        v54 = v53;
        if (ye.k == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ye.k.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ye.k[0] == 0) || (v15 = ye.k[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ye.k[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ye.class == 0) {
            // goto LABEL_41;
        }
        if (ye.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ye.l == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ye.class, ye.l);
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
        if (ye.class == 0) {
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
        if (ye.class == 0) {
            // goto LABEL_41;
        }
        if (ye.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ye.class, ye.k);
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

    // native EA: 0x46ef42e38ca0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef42e39120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ye.class == 0) {
            // goto LABEL_4;
        }
        if (ye.c == 0) {
            // goto LABEL_4;
        }
        v30 = ye.c(arg0);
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
                if (ye.class == 0) {
                    // goto LABEL_4;
                }
                if (ye.d == 0) {
                    // goto LABEL_4;
                }
                v30 = ye.d(v30);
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

    // native EA: 0x46ef42e39500  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (ye.class == 0) {
            // goto LABEL_4;
        }
        if (ye.e == 0) {
            // goto LABEL_4;
        }
        v150 = ye.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ye.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ye.k == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ye.k.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ye.k[0] != 0) {
            v16 = ye.k[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ye.l == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ye.l == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ye.l.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ye.l[0] != 0) {
                        v150 = ye.l[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ye.l[0] != 0) {
                            v150 = ye.l[0].substring(v151);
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
                            if (ye.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ye.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ye.f(v150);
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
                            if (ye.l[0] != 0) {
                                v150 = ye.l[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ye.l[0] != 0) {
                                    v150 = ye.l[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ye.l[0] != 0) {
                                        v150 = ye.l[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ye.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ye.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ye.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ye.k == 0) {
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
                                                if (ye.k == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ye.k[(int)v151] = v124;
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
                                                        if (ye.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ye.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ye.d(v150);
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
                                            if (ye.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ye.l[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(2416, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 2416, v94);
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
                                                if (((int)(NativeSupport.raw(2418, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 2418, v148);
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
                                            if (ye.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ye.l[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ye.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ye.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ye.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ye.f(&0x372D3712CB909);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ye.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ye.class == 0) {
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
        v108 = ye.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ye.k[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ye.k[0].getKey();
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

    // native EA: 0x46ef42e3b4e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef42e3bc60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ye.class == 0) {
            // goto LABEL_4;
        }
        if (ye.c == 0) {
            // goto LABEL_4;
        }
        v37 = ye.c(arg0);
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
                if (ye.class == 0) {
                    // goto LABEL_4;
                }
                if (ye.d == 0) {
                    // goto LABEL_4;
                }
                v37 = ye.d(v37);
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

    // native EA: 0x46ef42e3c0c0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (ye.class == 0) {
            // goto LABEL_4;
        }
        if (ye.e == 0) {
            // goto LABEL_4;
        }
        v315 = ye.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ye.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ye.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ye.k.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ye.k[0] == 0) || (v16 = ye.k[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ye.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ye.k[0] != 0) {
                v315 = ye.k[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.l.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
        if (ye.class == 0) {
            // goto LABEL_4;
        }
        if (ye.f == 0) {
            // goto LABEL_4;
        }
        v315 = ye.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
                if (ye.class == 0) {
                    // goto LABEL_4;
                }
                if (ye.f == 0) {
                    // goto LABEL_4;
                }
                v315 = ye.f(v315);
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
        if (ye.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ye.c == 0) {
                // goto LABEL_4;
            }
            v315 = ye.c(&AbstractMap.SimpleImmutableEntry.l[0]);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(2427, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 2427, v105);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = ye.f(&0x372D3712CB909);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.l[0].getInterfaces();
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
                            if (ye.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ye.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ye.d(v315);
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
                        if (ye.k == 0) {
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
                        if (ye.k == 0) {
                            // goto LABEL_289;
                        }
                        ye.k[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(2428, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 2428, v172);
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
                        if (((int)(NativeSupport.raw(2429, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 2429, v197);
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
                        if (ye.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ye.k[0].getName();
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
                        if (ye.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ye.k[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.l[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.l[0][0];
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
                                if (((int)(NativeSupport.raw(2430, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 2430, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.l[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.l[0].toString();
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
                        if (ye.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ye.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ye.f(&0x372D3712CB909);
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
            if (ye.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.k == 0) {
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
        if (Class.k == 0) {
            // goto LABEL_289;
        }
        Class.k[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42e3f5e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 197)) > 0x21) || (, !(_bittest64(&0x200000009, (int)(v139 + 59))))) {
            if (((int)v139) != 98) {
                if (ye.class == 0) {
                    // goto LABEL_19;
                }
                if (ye.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (ye.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, ye.class, ye.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (ye.k == 0) {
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
                v139 = NativeSupport.raw(a1, ye.class, ye.k);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (ye.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, ye.class, ye.e, arg4);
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
                                    if (v139 == 226) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 87) {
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
        if (ye.class == 0) {
            // goto LABEL_19;
        }
        if (ye.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, ye.class, ye.g, arg4);
        v20 = env;
        if (ye.k == 0) {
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
        v139 = NativeSupport.raw(a1, ye.class, ye.k);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (ye.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, ye.class, ye.e, arg4);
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
                            case 98:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 200:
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
        if (((int)(NativeSupport.raw(2431, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 2431, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(2432, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 2432, v111);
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
        if (((int)(NativeSupport.raw(2433, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 2433, v114);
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

    // native EA: 0x46ef42e413f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = ye.b(arg0);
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

    // native EA: 0x46ef42e41a70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (ye.class == 0) {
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
        if (ye.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(2434, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 2434, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(2435, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 2435, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(2436, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 2436, v79);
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
            super.<init>(v86, ye.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42e42c20  (()V)
    // lift confidence: low
    private static void _bf76bb14936e7cbfc007b04e1f6d68d7() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v60;
            long v64;
            long v66;
            long v69;
            long v74;
            long v82;
            long v87;
            long v96;
            long v98;
            long v104;
            long v105;
            long v107;
            long v108;
            long v110;
            int v112;
            int v115;
            long v122;
            long v127;
            long v129;
            long v130;
            long v132;
            int v137;
            long v141;
            long v142;
            long v144;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            int v165;
            int v177;
            int v179;
            int v181;
            long v183;
            int v184;
            long v186;
            int v187;
            long v189;
            int v190;
            long v192;
            int v193;
            int v195;
            int v199;
            long v200;
            int v201;
            long v202;
            int v203;
            long v204;
            int v205;
            long v206;
            int v207;
            long v208;
            int v209;
            long v210;
            int v211;
            long v212;
            int v213;
            long v214;
            int v215;
            long v223;
            int v229;
            long v230;
            long v232;
            int v235;
            long v237;
            long v238;
            long v240;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v265;
            long v272;
            long v277;
            long v278;
            long v280;
            long v285;
            long v286;
            long v288;
            long v292;
            long v295;
            int v296;
            int v297;
            int v307;
            long v320;
            long v325;
            long v327;
            long v328;
            long v330;
            int v338;
            int v339;
            long v343;
            long v344;
            long v346;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
            long v362;
            long v364;
            long v366;
            int v370;
            int v372;
            long v374;
            int v375;
            long v377;
            int v378;
            long v380;
            int v381;
            long v383;
            int v384;
            int v386;
            int v390;
            long v391;
            int v392;
            long v393;
            int v394;
            long v395;
            int v396;
            long v397;
            int v398;
            long v399;
            int v400;
            long v401;
            int v402;
            long v403;
            int v404;
            long v405;
            int v413;
            int v422;
            long v433;
            long v442;
            long v443;
            long v444;
            long v445;
            long v448;
            long v449;
            long v450;
            long v452;
            long v453;
            long v474;
            long v476;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            int v540;
            int v553;
            Object[] v554 = new Object[2];
            Object[] v556 = new Object[2];
            Object[] v558 = new Object[2];
            Object[] v560 = new Object[4];
            Object[] v562 = new Object[4];
            Object[] v564 = new Object[4];
            Object[] v565 = new Object[4];
            Object[] v566 = new Object[23];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v442 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v442 == 0) {
            // goto LABEL_431;
        }
        v442 = v442.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.pv == 0) {
            // goto LABEL_4;
        }
        v442 = odd.pv(v442);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ye.class == 0) {
            // goto LABEL_4;
        }
        if (ye.b == 0) {
            // goto LABEL_4;
        }
        ye.b = v442;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = ye.b ^ 0x4E5FC1FF342B;
        v442 = (int)(((ye.b ^ 0x4E5FC1FF342B) >> 32) >>> 32);
        v442 = 27;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v442 = new Object[(int)v442];
        if (v442 == 0) {
            // goto LABEL_4;
        }
        if (ye.k == 0) {
            // goto LABEL_4;
        }
        ye.k = v442;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v442 = 27;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v442 = new String[(int)v442];
        if (v442 == 0) {
            // goto LABEL_4;
        }
        if (ye.l == 0) {
            // goto LABEL_4;
        }
        ye.l = v442;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ye.c == 0) {
            // goto LABEL_4;
        }
        ye.c();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v442 = 0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v444.m256i_i64[0] = v25;
        v444.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v444.m256i_i64[0] == 0) {
            // goto LABEL_431;
        }
        super.<init>(v444.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ye.class == 0) {
            // goto LABEL_4;
        }
        if (ye.e == 0) {
            // goto LABEL_4;
        }
        ye.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v444.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(2437, v477))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v64.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v82 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v87 = env;
            NativeSupport.raw(a1, v82, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v82[1] = Long.TYPE;
            v82[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v98 = new Object[3];
            v98[0] = v64;
            v98[1] = "\u00e2";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v477 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v477 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 2437, v104);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2438, v488))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v105 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v488 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v488);
            v45 = sub_46EF4360ED20(a1, 2438, v107);
        }
        v442 = Cipher.getInstance(v45);
        v443 = (int)(((int)(v442 >>> 32)) >>> 32);
        v443 = 2;
        if (((int)(NativeSupport.raw(2439, v487))) != 0) {
        } else {
            __rdtsc();
            v108 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v487 = v108.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v110 = NewGlobalRef(v487);
            v50 = sub_46EF4360ED20(a1, 2439, v110);
        }
        v444.m256i_i64[0] = v50;
        v444.m256i_i64[0] = SecretKeyFactory.getInstance(v444);
        v444.m256i_i32[2] = 8;
        v54 = new byte[8];
        v444.m256i_i64[1] = v54;
        if (v54 != 0) {
            v444.m256i_i64[2] = v54;
            v444.m256i_i32[6] = 0;
            v56 = HIBYTE(ye.b);
            v445 = (int)(((int)(v56 >>> 32)) >>> 32);
            v474 = (byte)v56;
            v445 = (byte)v56;
            if ((v444.m256i_i32[6] >= v54.length) || (v444.m256i_i32[6] < 0)) {
                // label LABEL_419:
                // goto LABEL_432;
            }
            NativeSupport.setByteArrayRegion(v54, v444.m256i_u32[6], 1, v445);
            while (1) {
                v444.m256i_i64[2] = v444.m256i_i64[1];
                v444.m256i_i32[6] = 1;
                v445 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v444.m256i_i64[1] == 0) {
                    break;
                }
                v115 = v444.m256i_i64[1].length;
                if ((v444.m256i_i32[6] >= v115) || (v444.m256i_i32[6] < 0)) {
                    // goto LABEL_419;
                }
                NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v445);
                if (0 < 0xFF) {
                    v112 = 0 + 1;
                } else {
                    v553 = *v444.m256i_i8;
                    *v444.m256i_i8 = v553;
                }
                v444.m256i_i32[4] = ++v60;
                v444.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v444.m256i_i64[2] = new DESKeySpec();
                    if (v444.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v444.m256i_u64[2]) = *(v444.m256i_u64[1]);
                    v444.m256i_i64[1] = v444.m256i_i64[3];
                    v444.m256i_i64[2] = v444.m256i_i64[3];
                    v444.m256i_i64[3] = v444.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v444.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v444.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v444.m256i_i64[0] == 0) {
                        break;
                    }
                    v444.m256i_i64[0] = v444.m256i_i64[0].generateSecret(v444.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v122 = new IvParameterSpec();
                    v444.m256i_i64[1] = v122;
                    if (v122 == 0) {
                        // goto LABEL_4;
                    }
                    v444.m256i_i64[2] = v122;
                    v444.m256i_i32[6] = 8;
                    v444.m256i_i64[3] = new byte[8];
                    if (v444.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v444.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v444.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v442 == 0) {
                        break;
                    }
                    v442.init(v443);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v442 = 9;
                    v127 = new long[9];
                    if (v127 == 0) {
                        // goto LABEL_4;
                    }
                    v442 = 0;
                    if (((int)(NativeSupport.raw(2440, v486))) != 0) {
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
                        v130 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v486 = v130.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v132 = NewGlobalRef(v486);
                        v129 = sub_46EF4360ED20(a1, 2440, v132);
                    }
                    v442 = sub_46EF4360F510(a1, v129);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v443 = 0;
                    v444.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_137:
                    v448 = v442;
                    v450 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v129 == 0) {
                        break;
                    }
                    v442 = v129.substring(v443);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(2441, v485))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v142 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v485 = v142.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v144 = NewGlobalRef(v485);
                        v141 = sub_46EF4360ED20(a1, 2441, v144);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v442 != 0) {
                        v442 = v442.getBytes(v141);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v443 = 0;
                        v444.m256i_i64[0] = v442;
                        v444.m256i_i32[2] = 0;
                        if (v442 != 0) {
                            if ((v444.m256i_i32[2] < v442.length) && (v444.m256i_i32[2] >= 0)) {
                                v148 = GetPrimitiveArrayCritical(v442, 0);
                                v444.m256i_i32[0] = *(v148 + v444.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v442, v148, 2);
                                v444.m256i_i64[0] = ((long)v444.m256i_u32[0]) << 56;
                                v444.m256i_i64[1] = v442;
                                v444.m256i_i32[4] = 1;
                                if ((v444.m256i_i32[4] < v442.length) && (v444.m256i_i32[4] >= 0)) {
                                    v150 = GetPrimitiveArrayCritical(v442, 0);
                                    v444.m256i_i32[2] = *(v150 + v444.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v442, v150, 2);
                                    v444.m256i_i64[2] = 2;
                                    v444.m256i_i64[0] = ((long)v444.m256i_u8[8]) << 48;
                                    v444.m256i_i64[1] = v442;
                                    if ((v444.m256i_i32[4] < v442.length) && (v444.m256i_i32[4] >= 0)) {
                                        v152 = GetPrimitiveArrayCritical(v442, 0);
                                        v444.m256i_i32[2] = *(v152 + v444.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v442, v152, 2);
                                        v444.m256i_i64[2] = 3;
                                        v444.m256i_i64[0] = ((long)v444.m256i_u8[8]) << 40;
                                        v444.m256i_i64[1] = v442;
                                        if ((v444.m256i_i32[4] < v442.length) && (v444.m256i_i32[4] >= 0)) {
                                            v154 = GetPrimitiveArrayCritical(v442, 0);
                                            v444.m256i_i32[2] = *(v154 + v444.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v442, v154, 2);
                                            v444.m256i_i64[2] = 4;
                                            v444.m256i_i64[0] = ((long)v444.m256i_u8[8]) << 32;
                                            v444.m256i_i64[1] = v442;
                                            if ((v444.m256i_i32[4] < v442.length) && (v444.m256i_i32[4] >= 0)) {
                                                v156 = GetPrimitiveArrayCritical(v442, 0);
                                                v444.m256i_i32[2] = *(v156 + v444.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v442, v156, 2);
                                                v444.m256i_i64[2] = 5;
                                                v444.m256i_i64[0] = (int)(v444.m256i_i32[2] << 24);
                                                v444.m256i_i64[1] = v442;
                                                if ((v444.m256i_i32[4] < v442.length) && (v444.m256i_i32[4] >= 0)) {
                                                    v158 = GetPrimitiveArrayCritical(v442, 0);
                                                    v444.m256i_i32[2] = *(v158 + v444.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v442, v158, 2);
                                                    v444.m256i_i64[2] = 6;
                                                    v444.m256i_i64[0] = v444.m256i_u8[8] << 16;
                                                    v444.m256i_i64[1] = v442;
                                                    if ((v444.m256i_i32[4] < v442.length) && (v444.m256i_i32[4] >= 0)) {
                                                        v160 = GetPrimitiveArrayCritical(v442, 0);
                                                        v444.m256i_i32[2] = *(v160 + v444.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v442, v160, 2);
                                                        v444.m256i_i64[2] = 7;
                                                        v444.m256i_i64[0] = (int)(v444.m256i_i16[4] << 8);
                                                        v444.m256i_i64[1] = v442;
                                                        if ((v444.m256i_i32[4] < v442.length) && (v444.m256i_i32[4] >= 0)) {
                                                            v162 = GetPrimitiveArrayCritical(v442, 0);
                                                            v444.m256i_i32[2] = *(v162 + v444.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v442, v162, 2);
                                                            v444.m256i_i64[0] = v444.m256i_u8[8];
                                                            v444.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v444.m256i_u64[1]) = *v444.m256i_i8;
                                                            v444.m256i_i64[0] = v444.m256i_i64[2];
                                                            v444.m256i_i32[2] = 8;
                                                            v164 = new byte[8];
                                                            v444.m256i_i64[1] = v164;
                                                            if (v164 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v165 = 0 + 1;
                                                            while (1) {
                                                                v452 = v448;
                                                                v450 = 0;
                                                                v476 = v165;
                                                                v444.m256i_i64[2] = v164;
                                                                v444.m256i_i32[6] = 0;
                                                                v445 = (int)(SHIBYTE(v444.m256i_i64[1]));
                                                                v177 = jni_558(a1);
                                                                if (v444.m256i_i32[6] >= v177) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v164, v444.m256i_u32[6], 1, v445);
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v444.m256i_i32[6] = 1;
                                                                v445 = (int)(SBYTE6(v444.m256i_i64[1]));
                                                                v179 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v179) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v445);
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v444.m256i_i32[6] = 2;
                                                                v445 = (int)(SBYTE5(v444.m256i_i64[1]));
                                                                v181 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v181) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v445);
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v444.m256i_i32[6] = 3;
                                                                v183 = (int)(v444.m256i_i64[1] >>> 32);
                                                                v183 = SBYTE4(v444.m256i_i64[1]);
                                                                v184 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v184) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v183);
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v444.m256i_i32[6] = 4;
                                                                v186 = v444.m256i_i64[1] >> 24;
                                                                v186 = SBYTE3(v444.m256i_i64[1]);
                                                                v187 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v187) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v186);
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v444.m256i_i32[6] = 5;
                                                                v189 = v444.m256i_i64[1] >> 16;
                                                                v189 = SBYTE2(v444.m256i_i64[1]);
                                                                v190 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v190) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v189);
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v444.m256i_i32[6] = 6;
                                                                v192 = v444.m256i_i64[1] >> 8;
                                                                v192 = SBYTE1(v444.m256i_i64[1]);
                                                                v193 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v193) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v192);
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v444.m256i_i32[6] = 7;
                                                                v445 = (int)(((int)(v444.m256i_i64[1] >>> 32)) >>> 32);
                                                                v445 = (byte)v444.m256i_i64[1];
                                                                v195 = v444.m256i_i64[1].length;
                                                                if ((v444.m256i_i32[6] >= v195) || (v444.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v445);
                                                                v444.m256i_i64[1] = v442;
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v444.m256i_i64[1] == 0) {
                                                                    // goto LABEL_431;
                                                                }
                                                                v444.m256i_i64[1] = v444.m256i_i64[1].doFinal(v444.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v444.m256i_i32[4] = 0;
                                                                if (v444.m256i_i64[1] == 0) {
                                                                    // goto LABEL_431;
                                                                }
                                                                v199 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[4] >= v199) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v200 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                v444.m256i_i32[2] = *(v200 + v444.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v200, 2);
                                                                v444.m256i_i64[1] = ((long)v444.m256i_u32[2]) << 56;
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v444.m256i_i32[6] = 1;
                                                                v201 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v201) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v202 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                v444.m256i_i32[4] = *(v202 + v444.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v202, 2);
                                                                v444.m256i_i64[3] = 2;
                                                                v444.m256i_i64[1] = ((long)v444.m256i_u8[16]) << 48;
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v203 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v203) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v204 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                v444.m256i_i32[4] = *(v204 + v444.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v204, 2);
                                                                v444.m256i_i64[3] = 3;
                                                                v444.m256i_i64[1] = ((long)v444.m256i_u8[16]) << 40;
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v205 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v205) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v206 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                v444.m256i_i32[4] = *(v206 + v444.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v206, 2);
                                                                v444.m256i_i64[3] = 4;
                                                                v444.m256i_i64[1] = ((long)v444.m256i_u8[16]) << 32;
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v207 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v207) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v208 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                v444.m256i_i32[4] = *(v208 + v444.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v208, 2);
                                                                v444.m256i_i64[3] = 5;
                                                                v444.m256i_i64[1] = (int)(v444.m256i_i32[4] << 24);
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v209 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v209) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v210 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                v444.m256i_i32[4] = *(v210 + v444.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v210, 2);
                                                                v444.m256i_i64[3] = 6;
                                                                v444.m256i_i64[1] = v444.m256i_u8[16] << 16;
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v211 = v444.m256i_i64[1].length;
                                                                if (v444.m256i_i32[6] >= v211) {
                                                                    break;
                                                                }
                                                                if (v444.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v212 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                v444.m256i_i32[4] = *(v212 + v444.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v212, 2);
                                                                v444.m256i_i64[3] = 7;
                                                                v444.m256i_i64[1] = (int)(v444.m256i_i16[8] << 8);
                                                                v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                v213 = v444.m256i_i64[1].length;
                                                                if ((v444.m256i_i32[6] >= v213) || (v444.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v214 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                v444.m256i_i32[4] = *(v214 + v444.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v214, 2);
                                                                v444.m256i_i64[3] = 255;
                                                                v444.m256i_i64[1] = v444.m256i_u8[16];
                                                                *(v444.m256i_u64[1]) = *v444.m256i_i8;
                                                                v444.m256i_i64[0] = v444.m256i_i64[2];
                                                                if (((int)v450) >= 0xFF) {
                                                                } else {
                                                                    v215 = v450 + 1;
                                                                }
                                                                v449 = v215;
                                                                if (v444.m256i_i32[2] != 0) {
                                                                    if (v127 == 0) {
                                                                        // goto LABEL_431;
                                                                    }
                                                                    if ((((int)v443) >= v127.length) || ((v443 & 0x80000000) != 0)) {
                                                                        // goto LABEL_419;
                                                                    }
                                                                    SetLongArrayRegion(v127, (int)v443, 1, v444.m256i_i64[0]);
                                                                    v442 = v450;
                                                                    v443 = v452;
                                                                    if (v450 < ((int)v452)) {
                                                                        if (((int)v449) == 255) {
                                                                        } else {
                                                                            v112 = v449 + 1;
                                                                        }
                                                                        v443 = v450;
                                                                        v137 = v450 + 8;
                                                                        v444.m256i_i32[0] = v137;
                                                                        // goto LABEL_137;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(2442, v484))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v230 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v484 = v230.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v232 = NewGlobalRef(v484);
                                                                        v223 = sub_46EF4360ED20(a1, 2442, v232);
                                                                    }
                                                                    v442 = sub_46EF4360F510(a1, v223);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v442 == 0) {
                                                                        // goto LABEL_431;
                                                                    }
                                                                    if ((((int)v223) >= v442.length) || ((v223 & 0x80000000) != 0)) {
                                                                        // goto LABEL_419;
                                                                    }
                                                                    SetLongArrayRegion(v127, (int)v223, 1, v444.m256i_i64[0]);
                                                                    v442 = v450;
                                                                    v443 = v452;
                                                                    if (v450 >= ((int)v452)) {
                                                                        if (ye.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ye.c == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        ye.c = v127;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ConcurrentHashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v265 = new ConcurrentHashMap();
                                                                        if (v265 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v265 == 0) {
                                                                            // goto LABEL_431;
                                                                        }
                                                                        super.<init>();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ye.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ye.d == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        ye.d = v265;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (HashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v272 = new HashMap();
                                                                        if (v272 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v444.m256i_i32[0] = 13;
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v272 == 0) {
                                                                            // goto LABEL_431;
                                                                        }
                                                                        super.<init>(v444);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ye.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ye.h == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        ye.h = v272;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(2444, v482))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v278 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v482 = v278.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v280 = NewGlobalRef(v482);
                                                                            v277 = sub_46EF4360ED20(a1, 2444, v280);
                                                                        }
                                                                        if (Cipher.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Cipher.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v442 = Cipher.getInstance(v277);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v443 = (int)(((int)(v442 >>> 32)) >>> 32);
                                                                        v443 = 2;
                                                                        if (((int)(NativeSupport.raw(2445, v481))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            v286 = NativeSupport.newString(&4522052);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v481 = v286.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v288 = NewGlobalRef(v481);
                                                                            v285 = sub_46EF4360ED20(a1, 2445, v288);
                                                                        }
                                                                        v444.m256i_i64[0] = v285;
                                                                        if (SecretKeyFactory.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (SecretKeyFactory.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v444.m256i_i64[0] = SecretKeyFactory.getInstance(v444);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v444.m256i_i32[2] = 8;
                                                                        v292 = new byte[8];
                                                                        v444.m256i_i64[1] = v292;
                                                                        if (v292 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v444.m256i_i64[2] = v292;
                                                                        v444.m256i_i32[6] = 0;
                                                                        v445 = __PAIR64__((int)(v56 >>> 32), v474);
                                                                        if ((v444.m256i_i32[6] >= v292.length) || (v444.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_419;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v292, v444.m256i_u32[6], 1, v445);
                                                                        while (1) {
                                                                            v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                            v450 = 1;
                                                                            v444.m256i_i32[6] = 1;
                                                                            v445 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                            if (v444.m256i_i64[1] == 0) {
                                                                                // goto LABEL_431;
                                                                            }
                                                                            v307 = v444.m256i_i64[1].length;
                                                                            if ((v444.m256i_i32[6] >= v307) || (v444.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_419;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v445);
                                                                            if (v449 >= 0xFF) {
                                                                                v540 = *v444.m256i_i8;
                                                                                *v444.m256i_i8 = v540;
                                                                            } else {
                                                                                ++v297;
                                                                            }
                                                                            v296 = v450 + 1;
                                                                            v444.m256i_i32[4] = v450 + 1;
                                                                            v444.m256i_i32[6] = 8;
                                                                            v295 = 8 + 8;
                                                                            v449 = 0;
                                                                            if (v295 == 64) {
                                                                                v444.m256i_i64[2] = new DESKeySpec();
                                                                                if (v444.m256i_i64[2] != 0) {
                                                                                    *(v444.m256i_u64[2]) = *(v444.m256i_u64[1]);
                                                                                    v444.m256i_i64[1] = v444.m256i_i64[3];
                                                                                    v444.m256i_i64[2] = v444.m256i_i64[3];
                                                                                    v444.m256i_i64[3] = v444.m256i_i64[2];
                                                                                    if (v444.m256i_i64[2] == 0) {
                                                                                        // goto LABEL_431;
                                                                                    }
                                                                                    super.<init>(v444.m256i_u64[3]);
                                                                                    if (v444.m256i_i64[0] == 0) {
                                                                                        // goto LABEL_431;
                                                                                    }
                                                                                    v444.m256i_i64[0] = v444.m256i_i64[0].generateSecret(v444.m256i_u64[1]);
                                                                                    v320 = new IvParameterSpec();
                                                                                    v444.m256i_i64[1] = v320;
                                                                                    if (v320 != 0) {
                                                                                        v444.m256i_i64[2] = v320;
                                                                                        v444.m256i_i32[6] = 8;
                                                                                        v444.m256i_i64[3] = new byte[8];
                                                                                        if (v444.m256i_i64[3] != 0) {
                                                                                            if (v444.m256i_i64[2] == 0) {
                                                                                                // goto LABEL_431;
                                                                                            }
                                                                                            super.<init>(v444.m256i_u64[3]);
                                                                                            if (v442 == 0) {
                                                                                                // goto LABEL_431;
                                                                                            }
                                                                                            v442.init(v443);
                                                                                            v442 = 2;
                                                                                            v325 = new long[2];
                                                                                            if (v325 != 0) {
                                                                                                v442 = 0;
                                                                                                if (((int)(NativeSupport.raw(2446, v480))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v328 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v480 = v328.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v330 = NewGlobalRef(v480);
                                                                                                    v327 = sub_46EF4360ED20(a1, 2446, v330);
                                                                                                }
                                                                                                v442 = sub_46EF4360F510(a1, v327);
                                                                                                v478 = v442;
                                                                                                v443 = 0;
                                                                                                v444.m256i_i32[0] = 8;
                                                                                                while (1) {
                                                                                                    v453 = 0;
                                                                                                    v476 = v449;
                                                                                                    v474 = 8;
                                                                                                    if (self.substring == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v327 == 0) {
                                                                                                        // goto LABEL_431;
                                                                                                    }
                                                                                                    v442 = v327.substring(v443);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(2447, v479))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v344 = NativeSupport.newString(stack);
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v479 = v344.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v346 = NewGlobalRef(v479);
                                                                                                        v343 = sub_46EF4360ED20(a1, 2447, v346);
                                                                                                    }
                                                                                                    if (self.getBytes == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v442 == 0) {
                                                                                                        // goto LABEL_431;
                                                                                                    }
                                                                                                    v442 = v442.getBytes(v343);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v443 = v453;
                                                                                                    v444.m256i_i64[0] = v442;
                                                                                                    v444.m256i_i32[2] = 0;
                                                                                                    if (v442 == 0) {
                                                                                                        // goto LABEL_431;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[2] >= v442.length) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[2] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v350 = GetPrimitiveArrayCritical(v442, 0);
                                                                                                    v444.m256i_i32[0] = *(v350 + v444.m256i_i32[2]);
                                                                                                    ReleasePrimitiveArrayCritical(v442, v350, 2);
                                                                                                    v444.m256i_i64[0] = ((long)v444.m256i_u32[0]) << 56;
                                                                                                    v444.m256i_i64[1] = v442;
                                                                                                    v444.m256i_i32[4] = 1;
                                                                                                    if (v444.m256i_i32[4] >= v442.length) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v352 = GetPrimitiveArrayCritical(v442, 0);
                                                                                                    v444.m256i_i32[2] = *(v352 + v444.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v442, v352, 2);
                                                                                                    v444.m256i_i64[2] = 2;
                                                                                                    v444.m256i_i64[0] = ((long)v444.m256i_u8[8]) << 48;
                                                                                                    v444.m256i_i64[1] = v442;
                                                                                                    if (v444.m256i_i32[4] >= v442.length) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v354 = GetPrimitiveArrayCritical(v442, 0);
                                                                                                    v444.m256i_i32[2] = *(v354 + v444.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v442, v354, 2);
                                                                                                    v444.m256i_i64[2] = 3;
                                                                                                    v444.m256i_i64[0] = ((long)v444.m256i_u8[8]) << 40;
                                                                                                    v444.m256i_i64[1] = v442;
                                                                                                    if (v444.m256i_i32[4] >= v442.length) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v356 = GetPrimitiveArrayCritical(v442, 0);
                                                                                                    v444.m256i_i32[2] = *(v356 + v444.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v442, v356, 2);
                                                                                                    v444.m256i_i64[2] = 4;
                                                                                                    v444.m256i_i64[0] = ((long)v444.m256i_u8[8]) << 32;
                                                                                                    v444.m256i_i64[1] = v442;
                                                                                                    if (v444.m256i_i32[4] >= v442.length) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v358 = GetPrimitiveArrayCritical(v442, 0);
                                                                                                    v444.m256i_i32[2] = *(v358 + v444.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v442, v358, 2);
                                                                                                    v444.m256i_i64[2] = 5;
                                                                                                    v444.m256i_i64[0] = (int)(v444.m256i_i32[2] << 24);
                                                                                                    v444.m256i_i64[1] = v442;
                                                                                                    if (v444.m256i_i32[4] >= v442.length) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v360 = GetPrimitiveArrayCritical(v442, 0);
                                                                                                    v444.m256i_i32[2] = *(v360 + v444.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v442, v360, 2);
                                                                                                    v444.m256i_i64[2] = 6;
                                                                                                    v444.m256i_i64[0] = v444.m256i_u8[8] << 16;
                                                                                                    v444.m256i_i64[1] = v442;
                                                                                                    if (v444.m256i_i32[4] >= v442.length) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v362 = GetPrimitiveArrayCritical(v442, 0);
                                                                                                    v444.m256i_i32[2] = *(v362 + v444.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v442, v362, 2);
                                                                                                    v444.m256i_i64[2] = 7;
                                                                                                    v444.m256i_i64[0] = (int)(v444.m256i_i16[4] << 8);
                                                                                                    v444.m256i_i64[1] = v442;
                                                                                                    if ((v444.m256i_i32[4] >= v442.length) || (v444.m256i_i32[4] < 0)) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v364 = GetPrimitiveArrayCritical(v442, 0);
                                                                                                    v444.m256i_i32[2] = *(v364 + v444.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v442, v364, 2);
                                                                                                    v444.m256i_i64[0] = v444.m256i_u8[8];
                                                                                                    v444.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                    *(v444.m256i_u64[1]) = *v444.m256i_i8;
                                                                                                    v444.m256i_i64[0] = v444.m256i_i64[2];
                                                                                                    v444.m256i_i32[2] = 8;
                                                                                                    v366 = new byte[8];
                                                                                                    v444.m256i_i64[1] = v366;
                                                                                                    if (v366 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v444.m256i_i64[2] = v366;
                                                                                                    v444.m256i_i32[6] = 0;
                                                                                                    v445 = (int)(SHIBYTE(v444.m256i_u64[1]));
                                                                                                    if (v444.m256i_i32[6] >= v366.length) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v366, v444.m256i_u32[6], 1, v445);
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v444.m256i_i32[6] = 1;
                                                                                                    v445 = (int)(SBYTE6(v444.m256i_u64[1]));
                                                                                                    v370 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v370) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v445);
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v444.m256i_i32[6] = 2;
                                                                                                    v445 = (int)(SBYTE5(v444.m256i_u64[1]));
                                                                                                    v372 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v372) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v445);
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v444.m256i_i32[6] = 3;
                                                                                                    v374 = (int)(v444.m256i_u64[1] >>> 32);
                                                                                                    v374 = SBYTE4(v444.m256i_u64[1]);
                                                                                                    v375 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v375) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v374);
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v444.m256i_i32[6] = 4;
                                                                                                    v377 = v444.m256i_u64[1] >> 24;
                                                                                                    v377 = SBYTE3(v444.m256i_u64[1]);
                                                                                                    v378 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v378) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v377);
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v444.m256i_i32[6] = 5;
                                                                                                    v380 = v444.m256i_u64[1] >> 16;
                                                                                                    v380 = SBYTE2(v444.m256i_u64[1]);
                                                                                                    v381 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v381) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v380);
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v444.m256i_i32[6] = 6;
                                                                                                    v383 = v444.m256i_u64[1] >> 8;
                                                                                                    v383 = SBYTE1(v444.m256i_u64[1]);
                                                                                                    v384 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v384) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v383);
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v444.m256i_i32[6] = 7;
                                                                                                    v445 = (int)(((int)(v444.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                    v445 = (byte)v444.m256i_u64[1];
                                                                                                    v386 = v444.m256i_i64[1].length;
                                                                                                    if ((v444.m256i_i32[6] >= v386) || (v444.m256i_i32[6] < 0)) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v444.m256i_i64[1], v444.m256i_u32[6], 1, v445);
                                                                                                    v444.m256i_i64[1] = v442;
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    if (Cipher.class == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (self.doFinal == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v444.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_431;
                                                                                                    }
                                                                                                    v444.m256i_i64[1] = v444.m256i_i64[1].doFinal(v444.m256i_u64[2]);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v444.m256i_i32[4] = 0;
                                                                                                    if (v444.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_431;
                                                                                                    }
                                                                                                    v390 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[4] >= v390) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v391 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                                                    v444.m256i_i32[2] = *(v391 + v444.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v391, 2);
                                                                                                    v444.m256i_i64[1] = ((long)v444.m256i_u32[2]) << 56;
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v444.m256i_i32[6] = 1;
                                                                                                    v392 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v392) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v393 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                                                    v444.m256i_i32[4] = *(v393 + v444.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v393, 2);
                                                                                                    v444.m256i_i64[3] = 2;
                                                                                                    v444.m256i_i64[1] = ((long)v444.m256i_u8[16]) << 48;
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v394 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v394) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v395 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                                                    v444.m256i_i32[4] = *(v395 + v444.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v395, 2);
                                                                                                    v444.m256i_i64[3] = 3;
                                                                                                    v444.m256i_i64[1] = ((long)v444.m256i_u8[16]) << 40;
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v396 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v396) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v397 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                                                    v444.m256i_i32[4] = *(v397 + v444.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v397, 2);
                                                                                                    v444.m256i_i64[3] = 4;
                                                                                                    v444.m256i_i64[1] = ((long)v444.m256i_u8[16]) << 32;
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v398 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v398) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v399 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                                                    v444.m256i_i32[4] = *(v399 + v444.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v399, 2);
                                                                                                    v444.m256i_i64[3] = 5;
                                                                                                    v444.m256i_i64[1] = (int)(v444.m256i_i32[4] << 24);
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v400 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v400) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v401 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                                                    v444.m256i_i32[4] = *(v401 + v444.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v401, 2);
                                                                                                    v444.m256i_i64[3] = 6;
                                                                                                    v444.m256i_i64[1] = v444.m256i_u8[16] << 16;
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v402 = v444.m256i_i64[1].length;
                                                                                                    if (v444.m256i_i32[6] >= v402) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v444.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v403 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                                                    v444.m256i_i32[4] = *(v403 + v444.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v403, 2);
                                                                                                    v444.m256i_i64[3] = 7;
                                                                                                    v444.m256i_i64[1] = (int)(v444.m256i_i16[8] << 8);
                                                                                                    v444.m256i_i64[2] = v444.m256i_i64[1];
                                                                                                    v404 = v444.m256i_i64[1].length;
                                                                                                    if ((v444.m256i_i32[6] >= v404) || (v444.m256i_i32[6] < 0)) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v405 = GetPrimitiveArrayCritical(v444.m256i_i64[1], 0);
                                                                                                    v444.m256i_i32[4] = *(v405 + v444.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v444.m256i_i64[1], v405, 2);
                                                                                                    v444.m256i_i64[3] = 255;
                                                                                                    v444.m256i_i64[1] = v444.m256i_u8[16];
                                                                                                    *(v444.m256i_u64[1]) = *v444.m256i_i8;
                                                                                                    v444.m256i_i64[0] = v444.m256i_i64[2];
                                                                                                    if (((int)v476) < 0xFF) {
                                                                                                        v413 = v476 + 1;
        }
                                                                                                    if (v325 == 0) {
                                                                                                        // goto LABEL_431;
                                                                                                    }
                                                                                                    if ((((int)v443) >= v325.length) || ((v443 & 0x80000000) != 0)) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v325, (int)v443, 1, v444.m256i_i64[0]);
                                                                                                    v442 = v474;
                                                                                                    v443 = v478;
                                                                                                    if (((int)v474) >= ((int)v478)) {
                                                                                                        ye.f = v325;
                                                                                                        v433 = new ConcurrentHashMap();
                                                                                                        if (v433 != 0) {
                                                                                                            if (v433 == 0) {
                                                                                                                // goto LABEL_431;
                                                                                                            }
                                                                                                            super.<init>();
                                                                                                            ye.g = v433;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (0 == 255) {
                                                                                                    } else {
                                                                                                        v422 = 0 + 1;
                                                                                                    }
                                                                                                    v443 = v474;
                                                                                                    v338 = v474 + 8;
                                                                                                    v444.m256i_i32[0] = v474 + 8;
                                                                                                    v339 = v453 + 1;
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
                                                                    }
                                                                    if (((int)v442) == 255) {
                                                                    } else {
                                                                        v229 = v442 + 1;
                                                                    }
                                                                }
                                                                v450 = v229;
                                                                v443 = v450;
                                                                v235 = v450 + 8;
                                                                v444.m256i_i32[0] = v235;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v442 == 0) {
                                                                    // goto LABEL_431;
                                                                }
                                                                v442 = v442.substring(v443);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(2443, v483))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v238 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v483 = v238.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = NewGlobalRef(v483);
                                                                    v237 = sub_46EF4360ED20(a1, 2443, v240);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v442 == 0) {
                                                                    // goto LABEL_431;
                                                                }
                                                                v442 = v442.getBytes(v237);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v443 = v442;
                                                                v444.m256i_i64[0] = v442;
                                                                v444.m256i_i32[2] = 0;
                                                                if (v442 == 0) {
                                                                    // goto LABEL_431;
                                                                }
                                                                if (v444.m256i_i32[2] >= v442.length) {
                                                                    // goto LABEL_419;
                                                                }
                                                                if (v444.m256i_i32[2] < 0) {
                                                                    // goto LABEL_419;
                                                                }
                                                                v243 = GetPrimitiveArrayCritical(v442, 0);
                                                                v444.m256i_i32[0] = *(v243 + v444.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v442, v243, 2);
                                                                v444.m256i_i64[0] = ((long)v444.m256i_u32[0]) << 56;
                                                                v444.m256i_i64[1] = v442;
                                                                v444.m256i_i32[4] = 1;
                                                                if (v444.m256i_i32[4] >= v442.length) {
                                                                    // goto LABEL_419;
                                                                }
                                                                if (v444.m256i_i32[4] < 0) {
                                                                    // goto LABEL_419;
                                                                }
                                                                v245 = GetPrimitiveArrayCritical(v442, 0);
                                                                v444.m256i_i32[2] = *(v245 + v444.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v442, v245, 2);
                                                                v444.m256i_i64[2] = 2;
                                                                v444.m256i_i64[0] = ((long)v444.m256i_u8[8]) << 48;
                                                                v444.m256i_i64[1] = v442;
                                                                if (v444.m256i_i32[4] >= v442.length) {
                                                                    // goto LABEL_419;
                                                                }
                                                                if (v444.m256i_i32[4] < 0) {
                                                                    // goto LABEL_419;
                                                                }
                                                                v247 = GetPrimitiveArrayCritical(v442, 0);
                                                                v444.m256i_i32[2] = *(v247 + v444.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v442, v247, 2);
                                                                v444.m256i_i64[2] = 3;
                                                                v444.m256i_i64[0] = ((long)v444.m256i_u8[8]) << 40;
                                                                v444.m256i_i64[1] = v442;
                                                                if (v444.m256i_i32[4] >= v442.length) {
                                                                    // goto LABEL_419;
                                                                }
                                                                if (v444.m256i_i32[4] < 0) {
                                                                    // goto LABEL_419;
                                                                }
                                                                v249 = GetPrimitiveArrayCritical(v442, 0);
                                                                v444.m256i_i32[2] = *(v249 + v444.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v442, v249, 2);
                                                                v444.m256i_i64[2] = 4;
                                                                v444.m256i_i64[0] = ((long)v444.m256i_u8[8]) << 32;
                                                                v444.m256i_i64[1] = v442;
                                                                if (v444.m256i_i32[4] >= v442.length) {
                                                                    // goto LABEL_419;
                                                                }
                                                                if (v444.m256i_i32[4] < 0) {
                                                                    // goto LABEL_419;
                                                                }
                                                                v251 = GetPrimitiveArrayCritical(v442, 0);
                                                                v444.m256i_i32[2] = *(v251 + v444.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v442, v251, 2);
                                                                v444.m256i_i64[2] = 5;
                                                                v444.m256i_i64[0] = (int)(v444.m256i_i32[2] << 24);
                                                                v444.m256i_i64[1] = v442;
                                                                if (v444.m256i_i32[4] >= v442.length) {
                                                                    // goto LABEL_419;
                                                                }
                                                                if (v444.m256i_i32[4] < 0) {
                                                                    // goto LABEL_419;
                                                                }
                                                                v253 = GetPrimitiveArrayCritical(v442, 0);
                                                                v444.m256i_i32[2] = *(v253 + v444.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v442, v253, 2);
                                                                v444.m256i_i64[2] = 6;
                                                                v444.m256i_i64[0] = v444.m256i_u8[8] << 16;
                                                                v444.m256i_i64[1] = v442;
                                                                if (v444.m256i_i32[4] >= v442.length) {
                                                                    // goto LABEL_419;
                                                                }
                                                                if (v444.m256i_i32[4] < 0) {
                                                                    // goto LABEL_419;
                                                                }
                                                                v255 = GetPrimitiveArrayCritical(v442, 0);
                                                                v444.m256i_i32[2] = *(v255 + v444.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v442, v255, 2);
                                                                v444.m256i_i64[2] = 7;
                                                                v444.m256i_i64[0] = (int)(v444.m256i_i16[4] << 8);
                                                                v444.m256i_i64[1] = v442;
                                                                if ((v444.m256i_i32[4] >= v442.length) || (v444.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_419;
                                                                }
                                                                v257 = GetPrimitiveArrayCritical(v442, 0);
                                                                v444.m256i_i32[2] = *(v257 + v444.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v442, v257, 2);
                                                                *v444.m256i_i8 = v444.m256i_u8[8] | ((int)v444.m256i_u64[0]);
                                                                *(v444.m256i_u64[1]) = *v444.m256i_i8;
                                                                v444.m256i_i64[0] = v444.m256i_i64[2];
                                                                v444.m256i_i32[2] = 8;
                                                                v444.m256i_i64[1] = new byte[8];
                                                                v165 = v442 + 1;
                                                                if (v444.m256i_i64[1] == 0) {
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
                            // goto LABEL_419;
                        }
                    }
                    break;
                }
            }
            // label LABEL_431:
            // label LABEL_432:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
