package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/H9
public class H9 {

    private static AtomicBoolean e; // Ljava/util/concurrent/atomic/AtomicBoolean;
    private static Consumer y; // Ljava/util/function/Consumer;
    private static Set J; // Ljava/util/Set;
    private static int p; // I
    private static jy B; // La/jy;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public H9() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3997cae0  (([Ljava/lang/Object;)V)
    // lift confidence: high
    static void S(Object[] arg0) {
            byte v9;

        if (arg0 != 0) {
            if (arg0.length > 0) {
                v9 = Objects.requireNonNull(arg0[0], 0) instanceof jy;
                if (v9 != 0) {
                    H9.B = Objects.requireNonNull(arg0[0], 0);
        }
                return;
            }
        }
    }

    // native EA: 0x46ef3997cd20  (()V)
    // lift confidence: low
    public static void A() {
        Object[] stack = new Object[256];
            long v3;
            long v5;
            long v6;
            long v7;
            long v9;
            long v15;
            long v21;
            long v25;
            long v29;
            long v35;
            long v48;
            long v52;
            long v53;
            long v55;
            long v59;
            long v61;
            long v69;
            long v75;
            long v78;
            long v84;
            long v85;
            long v88;
            long v92;
            long v94;
            long v97;

        v7 = NativeSupport.exceptionOccurred();
        v9 = env;
        if (Nw.class != 0) {
            if ((NativeSupport.raw(a1, v7, Nw.class)) != 0) {
                // goto LABEL_30;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v7);
        return;
        v5 = env;
        if (e == 0) {
            // goto LABEL_27;
        }
        v92 = NativeSupport.raw(a1, v3, e);
        if (NativeSupport.hasException()) {
            // goto LABEL_5;
        }
        if (AtomicBoolean.class == 0) {
            // goto LABEL_5;
        }
        if (self.compareAndSet == 0) {
            // goto LABEL_5;
        }
        if (v92 == 0) {
            v5 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_5;
            // label LABEL_27:
            v6 = NativeSupport.raw(a1);
            // label LABEL_28:
            v21 = env;
            if (Nw.class != 0) {
                if ((NativeSupport.raw(a1, v6, Nw.class)) != 0) {
                    // label LABEL_30:
                    v92 = H9.a(v6);
                    if (v92 == 0) {
                        return;
                    }
                    v25 = env;
                    // label LABEL_37:
                    NativeSupport.raw(a1);
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v25 = env;
            // goto LABEL_37;
        }
        v92 = v92.compareAndSet(0, stack[1]);
        if (NativeSupport.hasException()) {
            // label LABEL_5:
            v6 = NativeSupport.exceptionOccurred();
            // goto LABEL_28;
        }
        if (((int)v92) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(81273, v94))) == 0) {
            v29 = Object.lookup();
            v35 = new Class[2];
            v35[0] = Thread.class;
            v35[1] = Throwable.class;
            v97 = MethodType.methodType();
            v48 = new Class[2];
            v48[0] = Thread.class;
            v48[1] = Throwable.class;
            v85 = (int)(((int)(v48 >>> 32)) >>> 32);
            v52 = MethodType.methodType();
            v85 = 6;
            v53 = MethodHandleNatives.linkMethodHandleConstant();
            v55 = new Class[2];
            v55[0] = Thread.class;
            v55[1] = Throwable.class;
            v59 = MethodType.methodType();
            return;
            v61 = new Class[6];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v61[3] = MethodType.class;
            v61[4] = MethodHandle.class;
            v61[5] = MethodType.class;
            v69 = MethodType.methodType();
            v29.findStatic();
            return;
            v88 = new Class[0];
            v75 = MethodType.methodType();
            v78 = new Object[6];
            v78[0] = v29;
            v78[1] = "uncaughtException";
            v78[2] = v75;
            v78[3] = v97;
            v78[4] = v53;
            v78[5] = v59;
            v94 = InternalUtil.invokeMethodHandle();
            v94 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v94);
            v94 = sub_46EF4360ED20(a1, 81273, v84);
        }
        new Object[0];
        v15 = InternalUtil.invokeSpread();
        Thread.setDefaultUncaughtExceptionHandler(v15);
    }

    // native EA: 0x46ef3997dda0  ((Ljava/util/function/Consumer;)V)
    // lift confidence: high
    public static void Z(Consumer arg0) {
            byte v8;

        v8 = Objects.requireNonNull(arg0, 0) instanceof Consumer;
        if (v8 != 0) {
            H9.y = Objects.requireNonNull(arg0, 0);
        }
    }

    // native EA: 0x46ef3997df50  ((JLjava/lang/Throwable;)V)
    // lift confidence: low
    public static void p(long arg0, Throwable arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v35;
            long v36;
            long v38;
            long v40;
            long v43;
            long v49;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v73;
            long v74;
            long v79;
            long v80;
            long v84;
            long v86;
            long v88;
            long v95;
            long v97;
            long v101;
            long v106;
            long v108;
            long v112;
            long v114;
            long v120;
            long v123;
            long v127;
            long v131;
            long v135;
            long v143;
            long v144;
            long v146;
            long v149;
            long v151;
            long v158;
            long v163;
            long v172;
            long v174;
            long v180;
            long v187;
            long v189;
            long v191;
            long v197;
            long v207;
            long v209;
            long v214;
            long v216;
            long v218;
            long v224;
            long v227;
            long v232;
            long v233;
            long v237;
            long v240;
            long v242;
            long v249;
            long v254;
            long v263;
            long v265;
            long v272;
            int v274;
            long v278;
            long v286;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;

        v10 = H9.a ^ 0x4A762CEBFAC1;
        v294.m256i_i64[0] = 0x50BCB971D7D5;
        if (((int)(NativeSupport.raw(81274, v291))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v49 = MethodType.methodType();
            v296 = v38.findStatic();
            return;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "\u00b5";
            v63[2] = v61;
            v291 = InternalUtil.invokeMethodHandle();
            v291 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 81274, v69);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if ((v22 == 0) || (H9.y != 0)) {
            if (H9.y == 0) {
                // label LABEL_209:
                return;
            }
            H9.y.accept(arg1);
        }
        v292 = H9.V(arg1);
        v35 = env;
        if (H9.J == 0) {
            v36 = NativeSupport.raw(a1);
            // goto LABEL_59;
        }
        v292 = NativeSupport.raw(a1, H9.class, H9.J);
        if (v22 != 0) {
            if (Set.class == 0) {
                // goto LABEL_128;
            }
            if (self.size == 0) {
                // goto LABEL_128;
            }
            if (v292 == 0) {
                // label LABEL_126:
                v106 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_128;
                // goto LABEL_240;
            }
            v292 = v292.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v293 = 28038;
            v294.m256i_i64[1] = v10;
            v294.m256i_i64[0] = H9.a ^ 0x22CF28054E174DBA;
            if (((int)(NativeSupport.raw(81276, v291))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_128;
                }
                if (lookup == 0) {
                    // goto LABEL_128;
                }
                v189 = Object.lookup();
                // goto LABEL_128;
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_196;
                }
                v191 = NativeSupport.raw(a1, 3, Class.class, 0);
                v73 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_196;
                }
                NativeSupport.raw(a1, v191, 0, MethodHandles.Lookup.class);
                v73 = env;
                if (String.class == 0) {
                    // goto LABEL_196;
                }
                NativeSupport.raw(a1, v191, 1, String.class);
                v73 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_196;
                }
                NativeSupport.raw(a1, v191, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_128;
                }
                v197 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                if (H9.class == 0) {
                    // goto LABEL_128;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_128;
                }
                v97 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, aBxes);
                v189.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                if (Integer.class == 0) {
                    // goto LABEL_128;
                }
                v106 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_240;
                }
                v297 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_196;
                }
                v207 = NativeSupport.raw(a1, 2, Class.class, 0);
                v209 = env;
                NativeSupport.raw(a1, v207, 0, Integer.TYPE);
                if (Long.class == 0) {
                    // goto LABEL_128;
                }
                v106 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_240;
                }
                v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v207[1] = v214;
                if (MethodType.class == 0) {
                    // goto LABEL_128;
                }
                v216 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                v73 = env;
                if (Object.class == 0) {
                    // goto LABEL_196;
                }
                v218 = NativeSupport.raw(a1, 3, Object.class, 0, v207, v197);
                v218[0] = v189;
                v218[1] = "u";
                v218[2] = v216;
                if (InternalUtil.class == 0) {
                    // goto LABEL_128;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_128;
                }
                v291 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_128;
                }
                v291 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                v224 = NewGlobalRef(v291);
                v291 = sub_46EF4360ED20(a1, 81276, v224);
            }
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_196;
            }
            v123 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_128;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_128;
            }
            v127 = Integer.valueOf();
            v123[0] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Long.class == 0) {
                // goto LABEL_128;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_128;
            }
            v131 = Long.valueOf();
            v123[1] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_128;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_128;
            }
            v135 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Integer.class == 0) {
                // goto LABEL_128;
            }
            if (self.intValue == 0) {
                // goto LABEL_128;
            }
            v293 = v135.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (((int)v292) >= ((int)v293)) {
                return;
            }
            if (H9.class == 0) {
                // goto LABEL_128;
            }
            v106 = env;
            if (H9.J == 0) {
                // goto LABEL_240;
            }
            v292 = NativeSupport.raw(a1, H9.class, H9.J);
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
        }
        v294.m256i_i64[0] = v292;
        v143 = env;
        if (d5.q == 0) {
            v144 = NativeSupport.raw(a1);
            // goto LABEL_130;
        }
        v293 = NativeSupport.raw(a1, d5.class, d5.q, arg0);
        if (v292 != 0) {
            v292 = v292.add(v293);
            if (((int)v292) == 0) {
                return;
            }
            if (H9.class == 0) {
                // goto LABEL_167;
            }
            v187 = env;
            v292 = NativeSupport.raw(a1, H9.class, H9.B);
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v294.m256i_i64[0] = H9.a ^ 0x1ACA959A2D14;
            v294.m256i_i64[1] = v292;
            v294.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_167;
            }
            v294.m256i_i64[2] = new Object[v294.m256i_u32[4]];
            if (v294.m256i_i64[2] == 0) {
                // goto LABEL_167;
            }
            *(v294.m256i_u64[2]) = *(v294.m256i_u64[1]);
            v274 = *(v294.m256i_u64[2]);
            v294.m256i_i64[1] = v294.m256i_i64[3];
            v294.m256i_i64[2] = v294.m256i_i64[3];
            v295 = 1;
            v294.m256i_i64[3] = v295;
            if (v294.m256i_i64[1] != 0) {
                *((v274) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_167;
                }
                *(v294.m256i_u64[1]) = *v294.m256i_i8;
                v294.m256i_i64[0] = v294.m256i_i64[2];
                *(v294.m256i_u64[2]) = *(v294.m256i_u64[1]);
                v294.m256i_i64[1] = v294.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_167;
                }
                v278 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_265;
                }
                v294.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v294.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_167;
                }
                v294.m256i_i32[6] = 0;
                v294.m256i_i64[2] = v294.m256i_i64[3];
                v294.m256i_i64[3] = v294.m256i_i64[2];
                v294.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_167;
                }
                if (H9.class == 0) {
                    // goto LABEL_167;
                }
                v278 = env;
                if (H9.w == 0) {
                    // label LABEL_265:
                    NativeSupport.raw(a1);
                    // goto LABEL_264;
                }
                v294.m256i_i64[0] = NativeSupport.raw(a1, H9.class, H9.w, v294);
                // label LABEL_167:
                NativeSupport.exceptionOccurred();
                // label LABEL_264:
                return;
                if (v292 != 0) {
                    v292.method(arg0);
                    return;
                    // goto LABEL_167;
                }
            }
            v187 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_167;
            NativeSupport.raw(a1);
            // goto LABEL_264;
        } else {
            v272 = env;
            if (NullPointerException.class == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v144 = NativeSupport.exceptionOccurred();
        // label LABEL_130:
        v294.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(81279, v291))) != 0) {
            // goto LABEL_198;
        }
        v149 = Object.lookup();
        return;
        v151 = new Class[3];
        v151[0] = MethodHandles.Lookup.class;
        v151[1] = String.class;
        v151[2] = MethodType.class;
        v158 = MethodType.methodType();
        return;
        v149.findStatic();
        return;
        v163 = new Class[3];
        v163[0] = Object.class;
        v163[1] = Long.TYPE;
        v163[2] = Long.TYPE;
        v172 = MethodType.methodType();
        v174 = new Object[3];
        v174[0] = v149;
        v174[1] = "\u00b5";
        v174[2] = v172;
        v291 = InternalUtil.invokeMethodHandle();
        v291 = InternalUtil.spreadOf();
        v180 = NewGlobalRef(v291);
        // goto LABEL_239;
        v36 = NativeSupport.exceptionOccurred();
        // label LABEL_59:
        v294.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(81277, v291))) != 0) {
            // goto LABEL_60;
        }
        if (Object.class == 0) {
            // goto LABEL_128;
        }
        if (lookup == 0) {
            // goto LABEL_128;
        }
        v86 = Object.lookup();
        // goto LABEL_128;
        v73 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v88 = NativeSupport.raw(a1, 3, Class.class, 0);
        v73 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
        v73 = env;
        if (String.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v88, 1, String.class);
        v73 = env;
        if (MethodType.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v88, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_128;
        }
        v95 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        // goto LABEL_128;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_128;
        }
        v97 = env;
        v286 = NativeSupport.raw(a1, "c");
        v86.findStatic();
        // goto LABEL_128;
        v73 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v101 = NativeSupport.raw(a1, 3, Class.class, 0, v286, v95, MethodHandles.Lookup.class, v291);
        v73 = env;
        if (Object.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v101, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_128;
        }
        v106 = env;
        if (Long.TYPE == 0) {
            // label LABEL_240:
            v146 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v108 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v101[1] = v108;
        v101[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_128;
        }
        v112 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        v73 = env;
        if (Object.class == 0) {
            // goto LABEL_196;
        }
        v114 = NativeSupport.raw(a1, 3, Object.class, 0, v101);
        v114[0] = v86;
        v114[1] = "\u00b5";
        v114[2] = v112;
        if (InternalUtil.class == 0) {
            // goto LABEL_128;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_128;
        }
        v291 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_128;
        }
        v291 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        v120 = NewGlobalRef(v291);
        v291 = sub_46EF4360ED20(a1, 81277, v120);
        // label LABEL_60:
        v73 = env;
        v74 = NativeSupport.raw(a1, 3, Object.class, 0);
        v74[0] = v36;
        if (Long.class == 0) {
            // goto LABEL_128;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_128;
        }
        v79 = Long.valueOf();
        v74[1] = v79;
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        v80 = Long.valueOf();
        v74[2] = v80;
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_128;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_128;
        }
        v84 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (v84 != 0) {
            Throw();
            // label LABEL_128:
            v146 = NativeSupport.exceptionOccurred();
            // label LABEL_197:
            v294.m256i_i64[0] = v10;
            if (((int)(NativeSupport.raw(81278, v291))) == 0) {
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
                v265[1] = "\u00b5";
                v265[2] = v263;
                v291 = InternalUtil.invokeMethodHandle();
                v291 = InternalUtil.spreadOf();
                v180 = NewGlobalRef(v291);
                // label LABEL_239:
                v291 = sub_46EF4360ED20(a1, 81278, v180);
            }
            // label LABEL_198:
            v227 = new Object[3];
            v227[0] = v146;
            v232 = Long.valueOf();
            v227[1] = v232;
            v233 = Long.valueOf();
            v227[2] = v233;
            v237 = InternalUtil.invokeSpread();
            if (v237 != 0) {
                Throw();
                return;
            }
            // goto LABEL_209;
        }
        // goto LABEL_126;
        // label LABEL_196:
        v146 = NativeSupport.raw(a1);
        // goto LABEL_197;
        // label LABEL_244:
        v146 = NativeSupport.raw(a1);
        // goto LABEL_197;
    }

    // native EA: 0x46ef39981560  ((Ljava/lang/Throwable;)V)
    // lift confidence: high
    public static void y(Throwable arg0) {
        H9.p(0, arg0);
    }

    // native EA: 0x46ef39981600  ((ILjava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: low
    public static Throwable x(int arg0, Throwable arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            int v34;
            long v38;
            long v44;
            long v49;
            long v51;
            long v52;
            long v57;
            long v58;
            long v60;
            long v63;
            long v69;
            long v71;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v94;
            long v97;
            long v102;
            long v103;
            long v107;
            long v109;
            long v111;
            long v118;
            long v123;
            long v132;
            long v134;
            long v140;
            long v142;
            long v146;
            long v150;
            long v152;
            long v159;
            long v161;
            long v168;
            long v173;
            long v174;
            long v181;
            long v183;
            long v189;
            long v195;
            long v197;
            long v198;
            long v199;
            long v200;

        v11 = H9.a ^ 0x69B5ECF50709;
        v197.m256i_i64[1] = 0x737F796F2A1D;
        v197.m256i_i64[0] = v11;
        if (((int)(NativeSupport.raw(81280, v195))) == 0) {
            v60 = Object.lookup();
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v69 = env;
            NativeSupport.raw(a1, v63, 2, MethodType.class);
            v71 = MethodType.methodType();
            v199 = v60.findStatic();
            return null;
            v74 = new Class[2];
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v60;
            v85[1] = "\u00b5";
            v85[2] = v83;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 81280, v91);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v197.m256i_i64[0] = arg1;
        v197.m256i_i64[0] = H9.V(v197);
        if (v23 == 0) {
            // goto LABEL_121;
        }
        if (H9.y == 0) {
            // label LABEL_26:
            v197.m256i_i64[0] = H9.a ^ 0x1ACA959A2D14;
            v197.m256i_i64[1] = v197.m256i_i64[0];
            v197.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_119;
            }
            v197.m256i_i64[2] = new Object[v197.m256i_u32[4]];
            if (v197.m256i_i64[2] == 0) {
                // goto LABEL_119;
            }
            *(v197.m256i_u64[2]) = *(v197.m256i_u64[1]);
            v34 = *(v197.m256i_u64[2]);
            v197.m256i_i64[1] = v197.m256i_i64[3];
            v197.m256i_i64[2] = v197.m256i_i64[3];
            v198 = 1;
            v197.m256i_i64[3] = v198;
            if (v197.m256i_i64[1] != 0) {
                *((v34) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                *(v197.m256i_u64[1]) = *v197.m256i_i8;
                v197.m256i_i64[0] = v197.m256i_i64[2];
                *(v197.m256i_u64[2]) = *(v197.m256i_u64[1]);
                v197.m256i_i64[1] = v197.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                v38 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_158;
                }
                v197.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v197.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v197.m256i_i32[6] = 0;
                v197.m256i_i64[2] = v197.m256i_i64[3];
                v197.m256i_i64[3] = v197.m256i_i64[2];
                v197.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (H9.class == 0) {
                    // goto LABEL_119;
                }
                v38 = env;
                if (H9.w == 0) {
                    // goto LABEL_158;
                }
                v197.m256i_i64[0] = NativeSupport.raw(a1, H9.class, H9.w, v197);
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v197.m256i_i64[1] = 0x65C742BE24148330;
                v197.m256i_i64[2] = v11;
                if (((int)(NativeSupport.raw(81283, v195))) != 0) {
                    // goto LABEL_38;
                }
                if (Object.class == 0) {
                    // goto LABEL_119;
                }
                if (lookup == 0) {
                    // goto LABEL_119;
                }
                v150 = Object.lookup();
                // goto LABEL_119;
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_158;
                }
                v152 = NativeSupport.raw(a1, 3, Class.class, 0);
                v38 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
                v38 = env;
                if (String.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v152, 1, String.class);
                v38 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v152, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_119;
                }
                v159 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v161 = env;
                if (self.findStatic == 0) {
                    v58 = NativeSupport.raw(a1);
                    // goto LABEL_120;
                }
                NativeSupport.raw(a1, "c");
                v150.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (Void.class == 0) {
                    // goto LABEL_119;
                }
                v142 = env;
                v200 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_158;
                }
                v168 = NativeSupport.raw(a1, 4, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                v142 = env;
                v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v174 = env;
                NativeSupport.raw(a1, v168, 0, v173);
                v38 = env;
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v168, 1, Object.class);
                v168[2] = Long.TYPE;
                v168[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_119;
                }
                v181 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v38 = env;
                if (Object.class == 0) {
                    // goto LABEL_158;
                }
                v183 = NativeSupport.raw(a1, 3, Object.class, 0, v168, v159);
                v183[0] = v150;
                v183[1] = "\u00b5";
                v183[2] = v181;
                if (InternalUtil.class == 0) {
                    // goto LABEL_119;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_119;
                }
                v195 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_119;
                }
                v195 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v189 = NewGlobalRef(v195);
                v195 = sub_46EF4360ED20(a1, 81283, v189);
                // label LABEL_38:
                v38 = env;
                v44 = NativeSupport.raw(a1, 4, Object.class, 0);
                v49 = Long.valueOf();
                v44[0] = v49;
                v44[1] = v197.m256i_i64[0];
                v51 = Long.valueOf();
                v44[2] = v51;
                v52 = Long.valueOf();
                v44[3] = v52;
                InternalUtil.invokeSpread();
                v57 = env;
                if (NativeSupport.hasException()) {
                    v58 = NativeSupport.raw(a1);
                    // label LABEL_120:
                    // goto LABEL_121;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    // label LABEL_121:
                    v146 = new Nw();
                    if (v146 == 0) {
                        return null;
                    }
                    v197.m256i_i64[0] = v146;
                    v197.m256i_i64[1] = v197.m256i_i64[0];
                    if (v197.m256i_i64[0] != 0) {
                        super.<init>(v197.m256i_u64[1]);
                        return null;
                    }
                    // goto LABEL_126;
                }
                // label LABEL_119:
                v58 = NativeSupport.exceptionOccurred();
                // goto LABEL_120;
                // label LABEL_158:
                v58 = NativeSupport.raw(a1);
                // goto LABEL_120;
            } else {
                v142 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_119;
            }
            v58 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v197.m256i_i64[0] = v197.m256i_i64[0];
        if (H9.y != 0) {
            H9.y.accept(v197);
            // goto LABEL_26;
        } else {
            v93 = env;
            if (NullPointerException.class == 0) {
                v94 = NativeSupport.raw(a1);
                // goto LABEL_77;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v94 = NativeSupport.exceptionOccurred();
        // label LABEL_77:
        v197.m256i_i64[0] = 0x65C727E11C346C22;
        v197.m256i_i64[1] = v11;
        if (((int)(NativeSupport.raw(81282, v195))) == 0) {
            v109 = Object.lookup();
            return null;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v118 = MethodType.methodType();
            return null;
            v109.findStatic();
            return null;
            v123 = new Class[3];
            v123[0] = Object.class;
            v123[1] = Long.TYPE;
            v123[2] = Long.TYPE;
            v132 = MethodType.methodType();
            v134 = new Object[3];
            v134[0] = v109;
            v134[1] = "\u00b5";
            v134[2] = v132;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 81282, v140);
        }
        v97 = new Object[3];
        v97[0] = v94;
        v102 = Long.valueOf();
        v97[1] = v102;
        v103 = Long.valueOf();
        v97[2] = v103;
        v107 = InternalUtil.invokeSpread();
        if (v107 != 0) {
            Throw();
            return null;
        }
        // label LABEL_126:
    }

    // native EA: 0x46ef39983700  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String w(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x25, CallStaticObjectMethodA x8, ExceptionCheck x302, ExceptionClear x136, ExceptionOccurred x163, GetArrayLength x6, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x59, IsInstanceOf x135, IsSameObject x1, NewGlobalRef x27, NewObjectArray x105, NewString x1, NewStringUTF x52, PopLocalFrame x2, SetObjectArrayElement x271, Throw x6, ThrowNew x
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef39998340  ((ILjava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: low
    public static Throwable z(int arg0, Throwable arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v28;
            long v31;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            long v48;
            long v51;
            long v59;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            byte v82;
            long v84;
            long v85;
            long v94;
            long v97;
            long v104;
            long v106;
            long v110;
            long v115;
            long v117;
            long v121;
            long v123;
            long v129;
            long v131;
            long v133;
            long v138;
            long v139;
            long v143;
            long v144;
            long v147;
            long v149;
            long v156;
            long v161;
            long v170;
            long v172;
            long v178;
            long v183;
            long v187;
            long v188;
            long v192;

        v10 = H9.a ^ 0x49D6E2961E14;
        if (((int)(NativeSupport.raw(81313, v187))) == 0) {
            v48 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v192 = v48.findStatic();
            return null;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v48;
            v75[1] = "\u00b5";
            v75[2] = v73;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 81313, v81);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 != 0) {
            if (H9.class == 0) {
                // goto LABEL_20;
            }
            if (H9.class == 0) {
                // goto LABEL_20;
            }
            v27 = env;
            if (H9.S == 0) {
                v28 = NativeSupport.raw(a1);
                // label LABEL_21:
                v31 = env;
                if (Nw.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_153;
                }
                if ((NativeSupport.raw(a1, v28, Nw.class)) == 0) {
                    v82 = v28 instanceof Nw;
                    // label LABEL_111:
                    if (v82 != 0) {
                        if (((int)(NativeSupport.raw(81315, v187))) == 0) {
                            v147 = Object.lookup();
                            return null;
                            v149 = new Class[3];
                            v149[0] = MethodHandles.Lookup.class;
                            v149[1] = String.class;
                            v149[2] = MethodType.class;
                            v156 = MethodType.methodType();
                            return null;
                            v147.findStatic();
                            return null;
                            v161 = new Class[3];
                            v161[0] = Object.class;
                            v161[1] = Long.TYPE;
                            v161[2] = Long.TYPE;
                            v170 = MethodType.methodType();
                            v172 = new Object[3];
                            v172[0] = v147;
                            v172[1] = "\u00b5";
                            v172[2] = v170;
                            v187 = InternalUtil.invokeMethodHandle();
                            v187 = InternalUtil.spreadOf();
                            v178 = NewGlobalRef(v187);
                            v187 = sub_46EF4360ED20(a1, 81315, v178);
                        }
                        v133 = new Object[3];
                        v133[0] = v28;
                        v138 = Long.valueOf();
                        v133[1] = v138;
                        v139 = Long.valueOf();
                        v133[2] = v139;
                        v143 = InternalUtil.invokeSpread();
                        if (v143 != 0) {
                            v144 = env;
                            // label LABEL_154:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_155:
                        return null;
                    }
                    // label LABEL_153:
                    v144 = env;
                    // goto LABEL_154;
                }
                if (((int)(NativeSupport.raw(81314, v187))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_68;
                    }
                    if (lookup == 0) {
                        // goto LABEL_68;
                    }
                    v84 = Object.lookup();
                    // goto LABEL_68;
                    v34 = env;
                    if (Class.class == 0) {
                        // goto LABEL_108;
                    }
                    v97 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v34 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_108;
                    }
                    NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
                    v34 = env;
                    if (String.class == 0) {
                        // goto LABEL_108;
                    }
                    NativeSupport.raw(a1, v97, 1, String.class);
                    v34 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_108;
                    }
                    NativeSupport.raw(a1, v97, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_68;
                    }
                    v104 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_68;
                    }
                    // goto LABEL_68;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_68;
                    }
                    v106 = env;
                    if (self.findStatic == 0) {
                        v85 = NativeSupport.raw(a1);
                        // goto LABEL_109;
                    }
                    v183 = NativeSupport.raw(a1, "c");
                    v84.findStatic();
                    // goto LABEL_68;
                    v34 = env;
                    if (Class.class == 0) {
                        // goto LABEL_108;
                    }
                    v110 = NativeSupport.raw(a1, 3, Class.class, 0, v183, v104, MethodHandles.Lookup.class, v187);
                    v34 = env;
                    if (Object.class == 0) {
                        // goto LABEL_108;
                    }
                    NativeSupport.raw(a1, v110, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_68;
                    }
                    v115 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_160;
                    }
                    v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v110[1] = v117;
                    v110[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_68;
                    }
                    v121 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_68;
                    }
                    v34 = env;
                    if (Object.class == 0) {
                        // label LABEL_108:
                        v85 = NativeSupport.raw(a1);
                        // goto LABEL_109;
                    }
                    v123 = NativeSupport.raw(a1, 3, Object.class, 0, v110);
                    v123[0] = v84;
                    v123[1] = "\u00b5";
                    v123[2] = v121;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_68;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_68;
                    }
                    v187 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_68;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_68;
                    }
                    v187 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_68;
                    }
                    v129 = NewGlobalRef(v187);
                    v187 = sub_46EF4360ED20(a1, 81314, v129);
                }
                v34 = env;
                v35 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
                v35[0] = v28;
                if (Long.class == 0) {
                    // goto LABEL_68;
                }
                if (Long.class == 0) {
                    // goto LABEL_68;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_68;
                }
                v41 = Long.valueOf();
                v35[1] = v41;
                if (NativeSupport.hasException()) {
                    // goto LABEL_68;
                }
                v42 = Long.valueOf();
                v35[2] = v42;
                if (NativeSupport.hasException()) {
                    // goto LABEL_68;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_68;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_68;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_68;
                }
                v46 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_68;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_68;
                }
                if (v46 != 0) {
                    Throw();
                    // label LABEL_68:
                    v85 = NativeSupport.exceptionOccurred();
                    // label LABEL_109:
                    v131 = env;
                    if (Nw.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_153;
                    }
                    v82 = NativeSupport.raw(a1, v85, Nw.class);
                    // goto LABEL_111;
                }
                v115 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_68;
                // label LABEL_160:
                v85 = NativeSupport.raw(a1);
                // goto LABEL_109;
                // goto LABEL_108;
            }
            v188 = NativeSupport.raw(a1, H9.class, H9.S, v46);
            if (NativeSupport.hasException()) {
                // label LABEL_20:
                v28 = NativeSupport.exceptionOccurred();
                // goto LABEL_21;
            }
            if (((int)v188) != 0) {
                return null;
            }
            v188 = H9.V(arg1);
        }
        H9.p(arg0);
        v94 = new Nw();
        if (v94 == 0) {
            return null;
        }
        if (v94 != 0) {
            super.<init>(v188);
            return null;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef3999a230  ((Ljava/lang/Throwable;)Z)
    // lift confidence: low
    public static boolean S(Throwable arg0) {
            long v9;
            long v14;
            long v15;
            long v16;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v32;
            long v35;
            long v37;
            long v44;
            long v49;
            long v58;
            long v60;
            long v66;
            long v73;
            Object[] v77 = new Object[5];
            Object[] v78 = new Object[9];

        v9 = H9.a ^ 0x1A188A7ADD96;
        if (Object.class == 0) {
            // goto LABEL_11;
        }
        // goto LABEL_11;
        if (Long.class == 0) {
            // goto LABEL_11;
        }
        if (Long.class == 0) {
            // goto LABEL_11;
        }
        v14 = env;
        if (Long.valueOf == 0) {
            // label LABEL_65:
            v16 = NativeSupport.raw(a1);
            // goto LABEL_12;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        v15 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        v9[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        arg0[0] = /*value unresolved*/ null;
        v14 = env;
        return false;
        // goto LABEL_11;
        // goto LABEL_65;
        // label LABEL_11:
        v16 = NativeSupport.exceptionOccurred();
        // goto LABEL_12;
        v73 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_11;
        v16 = NativeSupport.raw(a1);
        // label LABEL_12:
        v19 = env;
        if (Nw.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_27;
        }
        if ((NativeSupport.raw(a1, v16, Nw.class)) == 0) {
            // label LABEL_27:
            v32 = env;
            // goto LABEL_28;
        }
        if (((int)(NativeSupport.raw(81316, stack))) == 0) {
            v35 = Object.lookup();
            return false;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            return false;
            v35.findStatic();
            return false;
            v49 = new Class[3];
            v49[0] = Object.class;
            v49[1] = Long.TYPE;
            v49[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "\u00b5";
            v60[2] = v58;
            v66 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v21 = new Object[3];
        v21[0] = v16;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if (v31 != 0) {
            v32 = env;
            // label LABEL_28:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef3999af30  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: low
    public static Throwable p(Throwable arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v33;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            long v88;
            long v94;
            long v95;
            long v100;
            long v101;
            long v103;
            long v105;
            long v106;
            long v109;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            long v124;
            long v129;
            long v130;
            long v132;
            long v139;
            long v141;
            long v147;
            long v149;
            long v154;
            long v157;
            long v159;
            long v165;
            long v167;
            long v174;
            long v176;
            long v180;
            long v185;
            long v187;
            long v191;
            long v193;
            long v199;
            long v201;
            long v203;
            long v205;
            long v212;
            long v217;
            long v226;
            long v228;
            long v234;
            long v238;
            long v239;
            long v242;
            long v244;
            long v247;
            long v251;
            long v259;
            long v265;
            long v268;
            long v270;
            long v276;
            long v280;
            long v285;
            long v286;
            long v290;
            long v291;
            long v295;
            long v297;
            long v304;
            long v309;
            long v318;
            long v320;
            long v328;
            long v335;
            long v336;
            long v338;
            long v339;

        v9 = H9.a ^ 0x534B66664E5;
        if (((int)(NativeSupport.raw(81317, v335))) == 0) {
            v37 = Object.lookup();
            return null;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v339 = v37.findStatic();
            return null;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "\u00b5";
            v62[2] = v60;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 81317, v68);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        return null;
        v26 = Long.valueOf(H9.a ^ 0x1A188A7ADD96);
        // [invalid target] H9.a ^ 0x1A188A7ADD96[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_264;
        }
        arg0[0] = /*value unresolved*/ null;
        v33 = H9.N(arg0);
        v336 = H9.N(arg0);
        if (v21 == 0) {
            // label LABEL_67:
            if (((int)(NativeSupport.raw(81322, v335))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_98;
                }
                if (lookup == 0) {
                    // goto LABEL_98;
                }
                v103 = Object.lookup();
                // goto LABEL_98;
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_249;
                }
                v132 = NativeSupport.raw(a1, 3, Class.class, 0);
                v73 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_249;
                }
                NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
                v73 = env;
                if (String.class == 0) {
                    // goto LABEL_249;
                }
                NativeSupport.raw(a1, v132, 1, String.class);
                v73 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_249;
                }
                NativeSupport.raw(a1, v132, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_98;
                }
                v139 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                // goto LABEL_98;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_98;
                }
                v141 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_298;
                }
                NativeSupport.raw(a1, "c");
                v103.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_98;
                }
                v147 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_299;
                }
                v338 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_249;
                }
                v149 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_98;
                }
                v147 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_299:
                    v101 = NativeSupport.raw(a1);
                    // label LABEL_250:
                    v201 = env;
                    if ((NativeSupport.raw(a1, v101, Nw.class)) != 0) {
                        if (((int)(NativeSupport.raw(81324, v335))) == 0) {
                            v295 = Object.lookup();
                            return null;
                            v297 = new Class[3];
                            v297[0] = MethodHandles.Lookup.class;
                            v297[1] = String.class;
                            v297[2] = MethodType.class;
                            v304 = MethodType.methodType();
                            return null;
                            v295.findStatic();
                            return null;
                            v309 = new Class[3];
                            v309[0] = Object.class;
                            v309[1] = Long.TYPE;
                            v309[2] = Long.TYPE;
                            v318 = MethodType.methodType();
                            v320 = new Object[3];
                            v320[0] = v295;
                            v320[1] = "\u00b5";
                            v320[2] = v318;
                            v335 = InternalUtil.invokeMethodHandle();
                            v335 = InternalUtil.spreadOf();
                            v234 = NewGlobalRef(v335);
                            // goto LABEL_297;
                        }
                        // label LABEL_253:
                        v280 = new Object[3];
                        v280[0] = v101;
                        v285 = Long.valueOf();
                        v280[1] = v285;
                        v286 = Long.valueOf();
                        v280[2] = v286;
                        v290 = InternalUtil.invokeSpread();
                        if (v290 != 0) {
                            v291 = env;
                            // label LABEL_268:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_264:
                        return null;
                    }
                    // goto LABEL_267;
                    // goto LABEL_266;
                }
                v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v149[0] = v154;
                v149[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_98;
                }
                v157 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                v73 = env;
                if (Object.class == 0) {
                    // goto LABEL_249;
                }
                v159 = NativeSupport.raw(a1, 3, Object.class, 0, v149, v139);
                v159[0] = v103;
                v159[1] = "\u00b5";
                v159[2] = v157;
                if (InternalUtil.class == 0) {
                    // goto LABEL_98;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_98;
                }
                v335 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_98;
                }
                v335 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                v165 = NewGlobalRef(v335);
                v335 = sub_46EF4360ED20(a1, 81322, v165);
            }
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            v74 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_98;
            }
            v80 = Long.valueOf();
            v74[0] = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v81 = Long.valueOf();
            v74[1] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_98;
            }
            v85 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (Boolean.class == 0) {
                // goto LABEL_98;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_98;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (((int)((int)(v85.booleanValue()))) != 0) {
                return null;
            }
            // goto LABEL_98;
            if (((int)(NativeSupport.raw(81323, v335))) != 0) {
                // goto LABEL_84;
            }
            // label LABEL_98:
            v101 = NativeSupport.exceptionOccurred();
            // goto LABEL_250;
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_249;
            }
            v244 = NativeSupport.raw(a1, 3, Class.class, 0);
            v73 = env;
            // label LABEL_249:
            v101 = NativeSupport.raw(a1);
            // goto LABEL_250;
            NativeSupport.raw(a1, v244, 2, v247);
            if (methodType == 0) {
                // goto LABEL_98;
            }
            v251 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            // goto LABEL_98;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_98;
            }
            v141 = env;
            NativeSupport.raw(a1, "c");
            v242.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (Void.class == 0) {
                // goto LABEL_98;
            }
            v147 = env;
            v338 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_249;
            }
            v259 = NativeSupport.raw(a1, 3, Class.class, 0);
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, v259, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            v147 = env;
            v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v259[1] = v265;
            v259[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_98;
            }
            v268 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v73 = env;
            v270 = NativeSupport.raw(a1, 3, Object.class, 0, v259, v251);
            v270[0] = v242;
            v270[1] = "\u00b5";
            v270[2] = v268;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v276 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 81323, v276);
            // label LABEL_84:
            v73 = env;
            v88 = NativeSupport.raw(a1, 3, Object.class, 0);
            v88[0] = new int[1];
            v94 = Long.valueOf();
            v88[1] = v94;
            v95 = Long.valueOf();
            v88[2] = v95;
            InternalUtil.invokeSpread();
            v100 = env;
            if (NativeSupport.hasException()) {
                v101 = NativeSupport.raw(a1);
                // goto LABEL_250;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_98;
            // goto LABEL_249;
            // goto LABEL_98;
            // goto LABEL_249;
            // goto LABEL_299;
            // label LABEL_298:
            v101 = NativeSupport.raw(a1);
            // goto LABEL_250;
        }
        if (v33 == 0) {
            // label LABEL_64:
            v336 = H9.V(arg0);
            // goto LABEL_67;
        }
        if (v336 != 0) {
            v336 = v336.getCause();
            if (v336 != 0) {
                if (v33 != 0) {
                    v336 = v33.getCause();
                    return null;
                } else {
                    v238 = env;
                    if (NullPointerException.class == 0) {
                        v239 = NativeSupport.raw(a1);
                        // label LABEL_213:
                        v124 = env;
                        // label LABEL_121:
                        if ((NativeSupport.raw(a1, v239, Nw.class)) == 0) {
                            // goto LABEL_267;
                        }
                        // label LABEL_181:
                        if (((int)(NativeSupport.raw(81321, v335))) == 0) {
                            v203 = Object.lookup();
                            return null;
                            v205 = new Class[3];
                            v205[0] = MethodHandles.Lookup.class;
                            v205[1] = String.class;
                            v205[2] = MethodType.class;
                            v212 = MethodType.methodType();
                            return null;
                            v203.findStatic();
                            return null;
                            v217 = new Class[3];
                            v217[0] = Object.class;
                            v217[1] = Long.TYPE;
                            v217[2] = Long.TYPE;
                            v226 = MethodType.methodType();
                            v228 = new Object[3];
                            v228[0] = v203;
                            v228[1] = "\u00b5";
                            v228[2] = v226;
                            v335 = InternalUtil.invokeMethodHandle();
                            v335 = InternalUtil.spreadOf();
                            v234 = NewGlobalRef(v335);
                            // label LABEL_297:
                            v335 = sub_46EF4360ED20(a1, 81321, v234);
                            // goto LABEL_253;
                        }
                        // goto LABEL_253;
                        // goto LABEL_119;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v239 = NativeSupport.exceptionOccurred();
                // goto LABEL_213;
            }
            // goto LABEL_64;
        } else {
            v105 = env;
            if (NullPointerException.class == 0) {
                v106 = NativeSupport.raw(a1);
                // label LABEL_102:
                v109 = env;
                if (InternalUtil.class == 0) {
                    NativeSupport.raw(a1);
                    v124 = env;
                    // label LABEL_119:
                    NativeSupport.raw(a1);
                    // goto LABEL_267;
                }
                if ((NativeSupport.raw(a1, v106, InternalUtil.class)) == 0) {
                    v124 = env;
                    // goto LABEL_121;
                }
                if (((int)(NativeSupport.raw(81320, v335))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_126;
                    }
                    if (lookup == 0) {
                        // goto LABEL_126;
                    }
                    v129 = Object.lookup();
                    // goto LABEL_126;
                    v111 = env;
                    if (Class.class == 0) {
                        // goto LABEL_178;
                    }
                    v167 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v111 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_178;
                    }
                    NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
                    v111 = env;
                    if (String.class == 0) {
                        // goto LABEL_178;
                    }
                    NativeSupport.raw(a1, v167, 1, String.class);
                    v111 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_178;
                    }
                    NativeSupport.raw(a1, v167, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_126;
                    }
                    v174 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    // goto LABEL_126;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_126;
                    }
                    v176 = env;
                    if (self.findStatic == 0) {
                        v130 = NativeSupport.raw(a1);
                        // goto LABEL_179;
                    }
                    v328 = NativeSupport.raw(a1, "c");
                    v129.findStatic();
                    // goto LABEL_126;
                    v111 = env;
                    if (Class.class == 0) {
                        // goto LABEL_178;
                    }
                    v180 = NativeSupport.raw(a1, 3, Class.class, 0, v328, v174, MethodHandles.Lookup.class, v335);
                    v111 = env;
                    if (Object.class == 0) {
                        // goto LABEL_178;
                    }
                    NativeSupport.raw(a1, v180, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_126;
                    }
                    v185 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_219:
                        v130 = NativeSupport.raw(a1);
                        // label LABEL_179:
                        v201 = env;
                        if ((NativeSupport.raw(a1, v130, Nw.class)) != 0) {
                            // goto LABEL_181;
                        }
                        // label LABEL_267:
                        v291 = env;
                        // goto LABEL_268;
                        // label LABEL_266:
                        NativeSupport.raw(a1);
                        // goto LABEL_267;
                    }
                    v187 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v180[1] = v187;
                    v180[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_126;
                    }
                    v191 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    v111 = env;
                    if (Object.class == 0) {
                        // label LABEL_178:
                        v130 = NativeSupport.raw(a1);
                        // goto LABEL_179;
                    }
                    v193 = NativeSupport.raw(a1, 3, Object.class, 0, v180);
                    v193[0] = v129;
                    v193[1] = "\u00b5";
                    v193[2] = v191;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_126;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_126;
                    }
                    v335 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_126;
                    }
                    v335 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    v199 = NewGlobalRef(v335);
                    v335 = sub_46EF4360ED20(a1, 81320, v199);
                }
                v111 = env;
                v112 = NativeSupport.raw(a1, 3, Object.class, 0);
                v112[0] = v106;
                if (Long.class == 0) {
                    // goto LABEL_126;
                }
                if (Long.class == 0) {
                    // goto LABEL_126;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_126;
                }
                v118 = Long.valueOf();
                v112[1] = v118;
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                v119 = Long.valueOf();
                v112[2] = v119;
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_126;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_126;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_126;
                }
                v123 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (v123 != 0) {
                    Throw();
                    // label LABEL_126:
                    v130 = NativeSupport.exceptionOccurred();
                    // goto LABEL_179;
                }
                v185 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_126;
                // goto LABEL_219;
                // goto LABEL_178;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v106 = NativeSupport.exceptionOccurred();
        // goto LABEL_102;
    }

    // native EA: 0x46ef3999e9d0  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: low
    public static Throwable V(Throwable arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            int v23;
            long v27;
            long v29;
            long v31;
            long v33;
            long v40;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v65;
            long v66;
            long v72;
            long v73;
            long v77;
            long v80;
            long v84;
            long v89;
            long v90;
            long v95;
            long v97;
            long v100;
            long v101;
            long v107;
            long v108;
            long v112;
            long v114;
            long v115;
            long v117;
            long v118;
            long v120;
            long v122;
            long v129;
            long v131;
            long v137;
            long v139;
            long v145;
            long v148;
            long v150;
            long v156;
            long v158;
            long v160;
            long v163;
            long v165;
            long v172;
            long v177;
            long v180;
            long v188;
            long v190;
            long v196;
            long v198;
            long v205;
            long v207;
            long v211;
            long v216;
            long v217;
            long v221;
            long v223;
            long v229;
            long v232;
            long v233;
            long v239;
            long v240;
            long v244;
            long v246;
            long v247;
            long v249;
            long v256;
            long v257;
            long v261;
            long v264;
            long v266;
            long v273;
            long v278;
            long v281;
            long v289;
            long v291;
            long v297;
            long v299;
            long v306;
            long v308;
            long v312;
            long v317;
            long v318;
            long v322;
            long v324;
            long v330;
            long v332;
            long v334;
            long v340;
            long v348;
            long v353;
            long v362;
            long v364;
            long v370;
            long v378;
            long v382;
            long v388;
            long v389;

        if (H9.class == 0) {
            // goto LABEL_4;
        }
        if (H9.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(81325, v388))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v31 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v33 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v33[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v33[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v33[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v40 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v389 = v31.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v45 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v54 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Object[3];
            v56[0] = v31;
            v56[1] = "\u00b5";
            v56[2] = v54;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v388 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v388 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v62 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 81325, v62);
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
        if (CompletionException.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if ((arg0 != 0) && ((arg0 instanceof CompletionException) != 0)) {
                if (v19 == 0) {
                    // goto LABEL_68;
                }
            } else {
                if (v19 == 0) {
                    // goto LABEL_31;
                }
                if (ExecutionException.class == 0) {
                    v95 = NativeSupport.exceptionOccurred();
                    v97 = env;
                    if (Nw.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_245;
                    }
                    if ((NativeSupport.raw(a1, v95, Nw.class)) == 0) {
                        if ((v95 instanceof Nw) == 0) {
                            // goto LABEL_245;
                        }
                        // goto LABEL_214;
                    }
                    if (((int)(NativeSupport.raw(81327, v388))) != 0) {
                        // goto LABEL_103;
                    }
                    v120 = Object.lookup();
                    v100 = env;
                    if (Class.class == 0) {
                        // goto LABEL_211;
                    }
                    v198 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v100 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_211;
                    }
                    NativeSupport.raw(a1, v198, 0, MethodHandles.Lookup.class);
                    v100 = env;
                    if (String.class == 0) {
                        // goto LABEL_211;
                    }
                    NativeSupport.raw(a1, v198, 1, String.class);
                    v100 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_211;
                    }
                    NativeSupport.raw(a1, v198, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_125;
                    }
                    v205 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    // goto LABEL_125;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_125;
                    }
                    v207 = env;
                    if (self.findStatic == 0) {
                        v115 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                    }
                    v378 = NativeSupport.raw(a1, "c");
                    v120.findStatic();
                    // goto LABEL_125;
                    v100 = env;
                    if (Class.class == 0) {
                        // goto LABEL_211;
                    }
                    v211 = NativeSupport.raw(a1, 3, Class.class, 0, v378, v205, MethodHandles.Lookup.class, v388);
                    v100 = env;
                    if (Object.class == 0) {
                        // goto LABEL_211;
                    }
                    NativeSupport.raw(a1, v211, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_125;
                    }
                    v216 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_346;
                    }
                    v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v211[1] = v217;
                    v211[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_125;
                    }
                    v221 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    v100 = env;
                    if (Object.class == 0) {
                        // goto LABEL_211;
                    }
                    v223 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
                    v223[0] = v120;
                    v223[1] = "\u00b5";
                    v223[2] = v221;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_125;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_125;
                    }
                    v388 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_125;
                    }
                    v388 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    v229 = NewGlobalRef(v388);
                    v388 = sub_46EF4360ED20(a1, 81327, v229);
                    // label LABEL_103:
                    v100 = env;
                    if (Object.class == 0) {
                        // label LABEL_211:
                        v115 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                    }
                    v101 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                    v101[0] = v95;
                    v107 = Long.valueOf();
                    v101[1] = v107;
                    v108 = Long.valueOf();
                    v101[2] = v108;
                    v112 = InternalUtil.invokeSpread();
                    v114 = env;
                    if (NativeSupport.hasException()) {
                        v115 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v112 != 0) {
                            Throw(v112);
                            // goto LABEL_125;
                        }
                        v216 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_125;
                        // label LABEL_346:
                        v115 = NativeSupport.raw(a1);
                        // label LABEL_212:
                        v158 = env;
                        if (Nw.class == 0) {
                            // goto LABEL_244;
                        }
                        if ((NativeSupport.raw(a1, v115, Nw.class)) == 0) {
                            // goto LABEL_245;
                        }
                        // label LABEL_214:
                        if (((int)(NativeSupport.raw(81328, v388))) != 0) {
                            // label LABEL_215:
                            v232 = env;
                            v233 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v233[0] = v115;
                            v239 = Long.valueOf();
                            v233[1] = v239;
                            v240 = Long.valueOf();
                            v233[2] = v240;
                            v244 = InternalUtil.invokeSpread();
                            v246 = env;
                            if (NativeSupport.hasException()) {
                                v247 = NativeSupport.raw(a1);
                                // goto LABEL_230;
                            }
                            if ((NativeSupport.raw(a1)) == 0) {
                                if (v244 != 0) {
                                    Throw(v244);
                                    // goto LABEL_229;
                                }
                                v317 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_229;
                                // label LABEL_347:
                                v247 = NativeSupport.raw(a1);
                                // label LABEL_230:
                                v158 = env;
                                if ((NativeSupport.raw(a1, v247, Nw.class)) != 0) {
                                    if (((int)(NativeSupport.raw(81329, v388))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v264 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v266 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v266[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v266[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v266[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v273 = MethodType.methodType();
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
                                        v264.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v278 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v281 = env;
                                        NativeSupport.raw(a1, v278, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v278[1] = Long.TYPE;
                                        v278[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v289 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v291 = new Object[3];
                                        v291[0] = v264;
                                        v291[1] = "\u00b5";
                                        v291[2] = v289;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v388 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v388 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v297 = NewGlobalRef(v388);
                                        v388 = sub_46EF4360ED20(a1, 81329, v297);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v160 = new Object[3];
                                    v160[0] = v247;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_235;
                                }
                                // label LABEL_245:
                                Throw(v247);
                                // goto LABEL_4;
                                // label LABEL_244:
                                NativeSupport.raw(a1);
                                // goto LABEL_245;
                            }
                            // goto LABEL_229;
                        } else {
                            if (Object.class == 0) {
                                // goto LABEL_229;
                            }
                            if (lookup == 0) {
                                // goto LABEL_229;
                            }
                            v249 = Object.lookup();
                            // goto LABEL_229;
                            v232 = env;
                            v299 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v232 = env;
                            NativeSupport.raw(a1, v299, 0, MethodHandles.Lookup.class);
                            v232 = env;
                            NativeSupport.raw(a1, v299, 1, String.class);
                            v232 = env;
                            NativeSupport.raw(a1, v299, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_229;
                            }
                            v306 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_229;
                            }
                            // goto LABEL_229;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_229;
                            }
                            v308 = env;
                            if (self.findStatic == 0) {
                                v247 = NativeSupport.raw(a1);
                                // goto LABEL_230;
                            }
                            v382 = NativeSupport.raw(a1, "c");
                            v249.findStatic();
                            // label LABEL_229:
                            v247 = NativeSupport.exceptionOccurred();
                            // goto LABEL_230;
                            v232 = env;
                            v312 = NativeSupport.raw(a1, 3, Class.class, 0, v382, v306, MethodHandles.Lookup.class);
                            v232 = env;
                            NativeSupport.raw(a1, v312, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_229;
                            }
                            v317 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_347;
                            }
                            v318 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v312[1] = v318;
                            v312[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_229;
                            }
                            v322 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_229;
                            }
                            v232 = env;
                            v324 = NativeSupport.raw(a1, 3, Object.class, 0, v312);
                            v324[0] = v249;
                            v324[1] = "\u00b5";
                            v324[2] = v322;
                            v388 = InternalUtil.invokeMethodHandle();
                            v388 = InternalUtil.spreadOf();
                            v330 = NewGlobalRef(v388);
                            v388 = sub_46EF4360ED20(a1, 81328, v330);
                            // goto LABEL_215;
                            // goto LABEL_229;
                        }
                        v247 = NativeSupport.raw(a1);
                        // goto LABEL_230;
                    }
                    // label LABEL_125:
                    v115 = NativeSupport.exceptionOccurred();
                    // goto LABEL_212;
                }
                if ((arg0 instanceof ExecutionException) == 0) {
                    // goto LABEL_68;
                }
            }
            if (Throwable.class == 0) {
                // goto LABEL_229;
            }
            if (self.getCause == 0) {
                // goto LABEL_229;
            }
            v27 = arg0.getCause();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // label LABEL_31:
            if (v27 == 0) {
                // label LABEL_68:
                // goto LABEL_69;
            }
            if (Throwable.class == 0) {
                // goto LABEL_4;
            }
            if (self.getCause == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // goto LABEL_246;
            }
            v29 = arg0.getCause();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v19 == 0) {
                break;
            }
            if (0 >= 0xFF) {
            } else {
                ++v23;
            }
            if (CompletionException.class == 0) {
                // goto LABEL_4;
            }
        }
        if (((int)(NativeSupport.raw(81330, v388))) != 0) {
            // goto LABEL_72;
        }
        if (Object.class == 0) {
            // goto LABEL_117;
        }
        if (lookup == 0) {
            // goto LABEL_117;
        }
        v117 = Object.lookup();
        // goto LABEL_117;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_151;
        }
        v122 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
        v65 = env;
        if (String.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v122, 1, String.class);
        v65 = env;
        if (MethodType.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v122, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_117;
        }
        v129 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        // goto LABEL_117;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_117;
        }
        v131 = env;
        if (self.findStatic == 0) {
            v118 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, "c");
        v117.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (Boolean.class == 0) {
            // goto LABEL_117;
        }
        v137 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_340:
            v118 = NativeSupport.raw(a1);
            // label LABEL_152:
            v158 = env;
            if ((NativeSupport.raw(a1, v118, Nw.class)) != 0) {
                if (((int)(NativeSupport.raw(81331, v388))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v163 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v165 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v165[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v165[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v165[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v172 = MethodType.methodType();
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
                    v163.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v177 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v180 = env;
                    NativeSupport.raw(a1, v177, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v177[1] = Long.TYPE;
                    v177[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v188 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v190 = new Object[3];
                    v190[0] = v163;
                    v190[1] = "\u00b5";
                    v190[2] = v188;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v388 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v388 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v196 = NewGlobalRef(v388);
                    v388 = sub_46EF4360ED20(a1, 81331, v196);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v160 = new Object[3];
                v160[0] = v118;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                // label LABEL_235:
                v256 = Long.valueOf();
                v160[1] = v256;
                v257 = Long.valueOf();
                v160[2] = v257;
                v261 = InternalUtil.invokeSpread();
                if (v261 != 0) {
                    Throw(v261);
                    // goto LABEL_4;
                }
                // label LABEL_246:
                // goto LABEL_4;
            }
            // goto LABEL_245;
            // goto LABEL_244;
        }
        v389 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v65 = env;
        if (Class.class == 0) {
            // label LABEL_151:
            v118 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        v139 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_117:
            v118 = NativeSupport.exceptionOccurred();
            // goto LABEL_152;
        }
        v137 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_340;
        }
        v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v139[0] = v145;
        v139[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_117;
        }
        v148 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        v65 = env;
        if (Object.class == 0) {
            // goto LABEL_151;
        }
        v150 = NativeSupport.raw(a1, 3, Object.class, 0, v139, v129);
        v150[0] = v117;
        v150[1] = "\u00b5";
        v150[2] = v148;
        if (InternalUtil.class == 0) {
            // goto LABEL_117;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_117;
        }
        v388 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_117;
        }
        v388 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        v156 = NewGlobalRef(v388);
        v388 = sub_46EF4360ED20(a1, 81330, v156);
        // label LABEL_72:
        v65 = env;
        if (Object.class == 0) {
            // goto LABEL_151;
        }
        v66 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_117;
        }
        if (Long.class == 0) {
            // goto LABEL_117;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_117;
        }
        v72 = Long.valueOf();
        v66[0] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        v73 = Long.valueOf();
        v66[1] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_117;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_117;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_117;
        }
        v77 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (Boolean.class == 0) {
            // goto LABEL_117;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_117;
        }
        v77.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (((int)(NativeSupport.raw(81332, v388))) != 0) {
            // label LABEL_86:
            v80 = new Object[3];
            v84 = Boolean.valueOf();
            v80[0] = v84;
            v89 = Long.valueOf();
            v80[1] = v89;
            v90 = Long.valueOf();
            v80[2] = v90;
            InternalUtil.invokeSpread();
            // goto LABEL_69;
        } else {
            v332 = Object.lookup();
            v334 = new Class[3];
            v334[0] = MethodHandles.Lookup.class;
            v334[1] = String.class;
            v334[2] = MethodType.class;
            v340 = MethodType.methodType();
            v332.findStatic();
            v348 = new Class[3];
            v353 = env;
            NativeSupport.raw(a1, v348, 0, Boolean.TYPE);
            v348[1] = Long.TYPE;
            v348[2] = Long.TYPE;
            v362 = MethodType.methodType();
            v364 = new Object[3];
            v364[0] = v332;
            v364[1] = "\u00b5";
            v364[2] = v362;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v370 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 81332, v370);
            // goto LABEL_86;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
            return PopLocalFrame(0);
    }

    // native EA: 0x46ef399a2bb0  (([Ljava/lang/Object;)La/Nw;)
    // lift confidence: low
    private static Nw N(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            int v34;
            int v36;
            long v41;
            long v43;
            long v46;
            long v52;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v73;
            int v90;
            int v91;
            long v93;
            long v96;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;

        v103 = 1;
        if (arg0 == 0) {
            // goto LABEL_97;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_98;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_36:
            // goto LABEL_98;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (self.longValue == 0) {
            // goto LABEL_100;
        }
        if (arg0[1] == 0) {
            // goto LABEL_97;
        }
        v102 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v103 = 0;
        if (arg0 == 0) {
            // label LABEL_97:
            // label LABEL_98:
            // goto LABEL_100;
        }
        if ((((int)v103) >= arg0.length) || (((int)v103) < 0)) {
            // goto LABEL_3;
        }
        v102 = arg0[v103];
        if (Throwable.class == 0) {
            // goto LABEL_100;
        }
        if ((v102 instanceof Throwable) == 0) {
            // label LABEL_111:
            // goto LABEL_36;
        }
        if (H9.class == 0) {
            // goto LABEL_100;
        }
        if (H9.a == 0) {
            // goto LABEL_100;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v21 = H9.a ^ v102;
        if (((int)(NativeSupport.raw(81333, v105))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_100;
            }
            if (lookup == 0) {
                // goto LABEL_100;
            }
            v41 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            // goto LABEL_100;
            if (Class.class == 0) {
                // goto LABEL_100;
            }
            v43 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_100;
            }
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_100;
            }
            v43[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_100;
            }
            v43[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_100;
            }
            v52 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_100;
            }
            if (self.findStatic == 0) {
                // goto LABEL_100;
            }
            v104 = v41.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            // goto LABEL_100;
            if (Class.class == 0) {
                // goto LABEL_100;
            }
            v55 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_100;
            }
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_100;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (Object.class == 0) {
                // goto LABEL_100;
            }
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "\u00b5";
            v66[2] = v64;
            if (InternalUtil.class == 0) {
                // goto LABEL_100;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_100;
            }
            v105 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_100;
            }
            v105 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v72 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(a1, 81333, v72);
        }
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        v23 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_100;
        }
        v28 = Long.valueOf();
        v23[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_100;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v34 = -(v21 != 1);
        if (v21 <= 0) {
        }
        v36 = -(v21 != 0);
        if (v21 < 0) {
        }
        v104 = 1;
        if (v21 >= 2) {
        }
        v106 = 1;
        // label LABEL_63:
        // label LABEL_64:
        if (v102 != 0) {
            // label LABEL_67:
            // goto LABEL_68;
        }
        while (1) {
            v101 = __PAIR64__((int)(v21 >>> 32), v106);
            if (v21 > 0) {
                if (0 == 0) {
                    return null;
                }
                v93 = env;
                // goto LABEL_105;
            }
            v73 = 0 + 1;
            if (((int)v73) < 0x100) {
                // goto LABEL_67;
            }
            // label LABEL_68:
            if (v33 == 0) {
                v102 = (int)v104;
                if (((int)v104) >= 0) {
                    // goto LABEL_88;
                }
                // goto LABEL_87;
            }
            if (Nw.class == 0) {
                v96 = NativeSupport.exceptionOccurred();
                Throw(v96);
                // goto LABEL_100;
            }
            if ((0 != 0) && ((0 instanceof Nw) != 0)) {
                break;
            }
            if (H9.class == 0) {
                // goto LABEL_100;
            }
            if (H9.V == 0) {
                // goto LABEL_100;
            }
            v101 = H9.V(&0);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v102 = (int)v104;
            if (((int)v104) >= 0) {
                // label LABEL_89:
                v90 = 0 + 1;
                if (v90 >= 0x100) {
                    // goto LABEL_63;
                }
                // goto LABEL_64;
            }
            if (1 < 0) {
                if (v101 != 0) {
                    v91 = 0 + 1;
                    if (v91 < 0x100) {
                        // goto LABEL_64;
                    }
                    // goto LABEL_63;
                }
                if (Throwable.class == 0) {
                    // goto LABEL_100;
                }
                if (self.getCause == 0) {
                    // goto LABEL_100;
                }
                if (0 == 0) {
                    // goto LABEL_97;
                }
                v101 = 0.getCause();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
        }
            // label LABEL_87:
            // label LABEL_88:
            if (v33 != 0) {
                // goto LABEL_89;
            }
        }
        if ((v101 instanceof Nw) == 0) {
            // goto LABEL_111;
        }
        if (0 != 0) {
            v93 = env;
            // label LABEL_105:
            NativeSupport.raw(a1, v101, 0);
        }
    }

    // native EA: 0x46ef399a3c70  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List O(Object[] arg0) {
            byte v7;
            long v14;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v34;
            long v36;
            long v43;
            long v45;
            long v49;
            long v53;
            long v56;
            long v59;
            long v61;
            long v67;
            long v70;
            long v75;
            long v76;
            long v82;
            long v84;
            long v87;
            long v90;
            long v95;
            long v100;
            long v104;
            long v106;
            long v107;
            long v110;
            long v115;
            long v116;
            long v119;
            long v120;

        if (arg0 == 0) {
            // label LABEL_22:
            // goto LABEL_25;
        }
        if (arg0.length <= 0) {
        } else {
            v7 = arg0[0] instanceof Long;
            if (v7 != 0) {
                if (arg0[0] != 0) {
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(81336, v119))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_31;
                        }
                        if (lookup == 0) {
                            // goto LABEL_31;
                        }
                        v34 = Object.lookup();
                        // goto LABEL_31;
                        v14 = env;
                        if (Class.class == 0) {
                            // goto LABEL_95;
                        }
                        v36 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v14 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_95;
                        }
                        NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
                        v14 = env;
                        if (String.class == 0) {
                            // goto LABEL_95;
                        }
                        NativeSupport.raw(a1, v36, 1, String.class);
                        v14 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_95;
                        }
                        NativeSupport.raw(a1, v36, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_31;
                        }
                        v43 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_31;
                        }
                        // goto LABEL_31;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_31;
                        }
                        v45 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_99;
                        }
                        v115 = NativeSupport.raw(a1, "c");
                        v120 = v34.findStatic();
                        // goto LABEL_31;
                        v14 = env;
                        if (Class.class == 0) {
                            // goto LABEL_95;
                        }
                        v49 = NativeSupport.raw(a1, 2, Class.class, 0, v115, v43, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // goto LABEL_31;
                        }
                        v53 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_100:
                            // label LABEL_96:
                            NativeSupport.raw(a1);
                            Collections.emptyList();
                            return null;
                        }
                        v56 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v49[0] = v56;
                        v49[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_31;
                        }
                        v59 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_31;
                        }
                        v14 = env;
                        if (Object.class == 0) {
                            // goto LABEL_95;
                        }
                        v61 = NativeSupport.raw(a1, 3, Object.class, 0, v49);
                        v61[0] = v34;
                        v61[1] = "\u00b5";
                        v61[2] = v59;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_31;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_31;
                        }
                        v119 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_31;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_31;
                        }
                        v119 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_31;
                        }
                        v67 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(a1, 81336, v67);
                    }
                    v14 = env;
                    if (Object.class == 0) {
                        // goto LABEL_95;
                    }
                    v15 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_31;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_31;
                    }
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_31;
                    }
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_31;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_31;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_31;
                    }
                    v25 = InternalUtil.invokeSpread();
                    v27 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_21:
                        // goto LABEL_96;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_31;
                    }
                    if (((int)(NativeSupport.raw(81337, v119))) != 0) {
                        // label LABEL_58:
                        v14 = env;
                        v70 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
                        v70[0] = v25;
                        v75 = Long.valueOf();
                        v70[1] = v75;
                        v76 = Long.valueOf();
                        v70[2] = v76;
                        InternalUtil.invokeSpread();
                        v27 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_21;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            return null;
                        }
                        // goto LABEL_31;
                        // goto LABEL_95;
                    }
                    // label LABEL_31:
                    v28 = env;
                    // goto LABEL_96;
                    v14 = env;
                    if (Class.class == 0) {
                        // goto LABEL_95;
                    }
                    v84 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v14 = env;
                    // label LABEL_95:
                    // goto LABEL_96;
                    NativeSupport.raw(a1, v84, 2, v87);
                    if (methodType == 0) {
                        // goto LABEL_31;
                    }
                    v90 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_31;
                    }
                    // goto LABEL_31;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_31;
                    }
                    v45 = env;
                    v116 = NativeSupport.raw(a1, "c");
                    v82.findStatic();
                    // goto LABEL_31;
                    v14 = env;
                    if (Class.class == 0) {
                        // goto LABEL_95;
                    }
                    v95 = NativeSupport.raw(a1, 3, Class.class, 0, v116, v90, MethodHandles.Lookup.class, v119);
                    v14 = env;
                    if (Object.class == 0) {
                        // goto LABEL_95;
                    }
                    NativeSupport.raw(a1, v95, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_31;
                    }
                    v53 = env;
                    v100 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v95[1] = v100;
                    v95[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_31;
                    }
                    v104 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_31;
                    }
                    v14 = env;
                    v106 = NativeSupport.raw(a1, 3, Object.class, 0, v95);
                    v106[0] = v82;
                    v107 = &aBxes[1];
                    v106[1] = v107;
                    v106[2] = v104;
                    v119 = InternalUtil.invokeMethodHandle();
                    v119 = InternalUtil.spreadOf();
                    v110 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(a1, 81337, v110);
                    // goto LABEL_58;
                    // goto LABEL_31;
                    // goto LABEL_95;
                    // goto LABEL_100;
                    // label LABEL_99:
                    // goto LABEL_96;
                }
                // goto LABEL_22;
            }
        }
        // label LABEL_25:
    }

    // native EA: 0x46ef399a4fb0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String K(Object[] arg0) {
            byte v7;
            long v14;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v34;
            long v36;
            long v43;
            long v45;
            long v49;
            long v53;
            long v55;
            long v58;
            long v60;
            long v66;
            long v69;
            long v74;
            long v75;
            long v81;
            long v83;
            long v89;
            long v94;
            long v99;
            long v103;
            long v105;
            long v106;
            long v109;
            long v111;
            long v115;
            long v119;
            long v124;
            long v126;
            long v133;
            long v138;
            long v148;
            long v150;
            long v156;
            long v158;
            long v159;
            long v163;
            long v164;

        if (arg0 == 0) {
            // label LABEL_22:
            // goto LABEL_25;
        }
        if (arg0.length <= 0) {
            // goto LABEL_25;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_25:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_22;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(81338, v163))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_31;
            }
            if (lookup == 0) {
                // goto LABEL_31;
            }
            v34 = Object.lookup();
            // goto LABEL_31;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_95;
            }
            v36 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            v14 = env;
            if (String.class == 0) {
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, v36, 1, String.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, v36, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_31;
            }
            v43 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            // goto LABEL_31;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_31;
            }
            v45 = env;
            if (self.findStatic == 0) {
                // goto LABEL_137;
            }
            v158 = NativeSupport.raw(a1, "c");
            v164 = v34.findStatic();
            // goto LABEL_31;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_95;
            }
            v49 = NativeSupport.raw(a1, 2, Class.class, 0, v158, v43, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_31;
            }
            v53 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_138;
            }
            v55 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_31;
            }
            v58 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_95;
            }
            v60 = NativeSupport.raw(a1, 3, Object.class, 0, v49);
            v60[0] = v34;
            v60[1] = "\u00b5";
            v60[2] = v58;
            if (InternalUtil.class == 0) {
                // goto LABEL_31;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_31;
            }
            v163 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_31;
            }
            v163 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            v66 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(a1, 81338, v66);
        }
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        v15 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_31;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_31;
        }
        v20 = Long.valueOf();
        v15[0] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v21 = Long.valueOf();
        v15[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_31;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_31;
        }
        v25 = InternalUtil.invokeSpread();
        v27 = env;
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_31;
        }
        if (((int)(NativeSupport.raw(81339, v163))) != 0) {
            // goto LABEL_58;
        }
        if (Object.class == 0) {
            // goto LABEL_31;
        }
        if (lookup == 0) {
            // goto LABEL_31;
        }
        v81 = Object.lookup();
        // goto LABEL_31;
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_95;
        }
        v83 = NativeSupport.raw(a1, 3, Class.class, 0);
        v14 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
        v14 = env;
        if (String.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v83, 1, String.class);
        v14 = env;
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v83, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_31;
        }
        v89 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        // goto LABEL_31;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_31;
        }
        v45 = env;
        v159 = NativeSupport.raw(a1, "c");
        v81.findStatic();
        // goto LABEL_31;
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_95;
        }
        v94 = NativeSupport.raw(a1, 3, Class.class, 0, v159, v89, MethodHandles.Lookup.class, v163);
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v94, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_31;
        }
        v53 = env;
        v99 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v94[1] = v99;
        v94[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_31;
        }
        v103 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        v105 = NativeSupport.raw(a1, 3, Object.class, 0, v94);
        v105[0] = v81;
        v106 = &aBxes[1];
        v105[1] = v106;
        v105[2] = v103;
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_31;
        }
        v163 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_31;
        }
        v163 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v109 = NewGlobalRef(v163);
        v163 = sub_46EF4360ED20(a1, 81339, v109);
        // label LABEL_58:
        v14 = env;
        v69 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
        v69[0] = v25;
        v74 = Long.valueOf();
        v69[1] = v74;
        v75 = Long.valueOf();
        v69[2] = v75;
        InternalUtil.invokeSpread();
        v27 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return null;
        }
        // label LABEL_31:
        v28 = env;
        // goto LABEL_96;
        // label LABEL_95:
        // goto LABEL_96;
        // label LABEL_138:
        // goto LABEL_96;
        // label LABEL_137:
        // goto LABEL_96;
        // label LABEL_21:
        // label LABEL_96:
        NativeSupport.raw(a1);
        if (((int)(NativeSupport.raw(81340, v163))) == 0) {
            v124 = Object.lookup();
            return null;
            v126 = new Class[3];
            v126[0] = MethodHandles.Lookup.class;
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v133 = MethodType.methodType();
            return null;
            v124.findStatic();
            return null;
            v138 = new Class[2];
            v138[0] = Integer.TYPE;
            v138[1] = Long.TYPE;
            v148 = MethodType.methodType();
            v150 = new Object[3];
            v150[0] = v124;
            v150[1] = "d";
            v150[2] = v148;
            v163 = InternalUtil.invokeMethodHandle();
            v163 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(a1, 81340, v156);
        }
        v111 = new Object[2];
        v115 = Integer.valueOf();
        v111[0] = v115;
        v119 = Long.valueOf();
        v111[1] = v119;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef399a6b30  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String M(Object[] arg0) {
            byte v7;
            long v14;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v34;
            long v36;
            long v43;
            long v45;
            long v49;
            long v53;
            long v55;
            long v58;
            long v60;
            long v66;
            long v69;
            long v74;
            long v75;
            long v81;
            long v83;
            long v89;
            long v94;
            long v99;
            long v103;
            long v105;
            long v106;
            long v109;
            long v111;
            long v115;
            long v119;
            long v124;
            long v126;
            long v133;
            long v138;
            long v148;
            long v150;
            long v156;
            long v158;
            long v159;
            long v163;
            long v164;

        if (arg0 == 0) {
            // label LABEL_22:
            // goto LABEL_25;
        }
        if (arg0.length <= 0) {
            // goto LABEL_25;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_25:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_22;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(81341, v163))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_31;
            }
            if (lookup == 0) {
                // goto LABEL_31;
            }
            v34 = Object.lookup();
            // goto LABEL_31;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_95;
            }
            v36 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            v14 = env;
            if (String.class == 0) {
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, v36, 1, String.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, v36, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_31;
            }
            v43 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            // goto LABEL_31;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_31;
            }
            v45 = env;
            if (self.findStatic == 0) {
                // goto LABEL_137;
            }
            v158 = NativeSupport.raw(a1, "c");
            v164 = v34.findStatic();
            // goto LABEL_31;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_95;
            }
            v49 = NativeSupport.raw(a1, 2, Class.class, 0, v158, v43, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_31;
            }
            v53 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_138;
            }
            v55 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_31;
            }
            v58 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_95;
            }
            v60 = NativeSupport.raw(a1, 3, Object.class, 0, v49);
            v60[0] = v34;
            v60[1] = "\u00b5";
            v60[2] = v58;
            if (InternalUtil.class == 0) {
                // goto LABEL_31;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_31;
            }
            v163 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_31;
            }
            v163 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            v66 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(a1, 81341, v66);
        }
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        v15 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_31;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_31;
        }
        v20 = Long.valueOf();
        v15[0] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v21 = Long.valueOf();
        v15[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_31;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_31;
        }
        v25 = InternalUtil.invokeSpread();
        v27 = env;
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_31;
        }
        if (((int)(NativeSupport.raw(81342, v163))) != 0) {
            // goto LABEL_58;
        }
        if (Object.class == 0) {
            // goto LABEL_31;
        }
        if (lookup == 0) {
            // goto LABEL_31;
        }
        v81 = Object.lookup();
        // goto LABEL_31;
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_95;
        }
        v83 = NativeSupport.raw(a1, 3, Class.class, 0);
        v14 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
        v14 = env;
        if (String.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v83, 1, String.class);
        v14 = env;
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v83, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_31;
        }
        v89 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        // goto LABEL_31;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_31;
        }
        v45 = env;
        v159 = NativeSupport.raw(a1, "c");
        v81.findStatic();
        // goto LABEL_31;
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_95;
        }
        v94 = NativeSupport.raw(a1, 3, Class.class, 0, v159, v89, MethodHandles.Lookup.class, v163);
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v94, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_31;
        }
        v53 = env;
        v99 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v94[1] = v99;
        v94[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_31;
        }
        v103 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        v105 = NativeSupport.raw(a1, 3, Object.class, 0, v94);
        v105[0] = v81;
        v106 = &aBxes[1];
        v105[1] = v106;
        v105[2] = v103;
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_31;
        }
        v163 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_31;
        }
        v163 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v109 = NewGlobalRef(v163);
        v163 = sub_46EF4360ED20(a1, 81342, v109);
        // label LABEL_58:
        v14 = env;
        v69 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
        v69[0] = v25;
        v74 = Long.valueOf();
        v69[1] = v74;
        v75 = Long.valueOf();
        v69[2] = v75;
        InternalUtil.invokeSpread();
        v27 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return null;
        }
        // label LABEL_31:
        v28 = env;
        // goto LABEL_96;
        // label LABEL_95:
        // goto LABEL_96;
        // label LABEL_138:
        // goto LABEL_96;
        // label LABEL_137:
        // goto LABEL_96;
        // label LABEL_21:
        // label LABEL_96:
        NativeSupport.raw(a1);
        if (((int)(NativeSupport.raw(81343, v163))) == 0) {
            v124 = Object.lookup();
            return null;
            v126 = new Class[3];
            v126[0] = MethodHandles.Lookup.class;
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v133 = MethodType.methodType();
            return null;
            v124.findStatic();
            return null;
            v138 = new Class[2];
            v138[0] = Integer.TYPE;
            v138[1] = Long.TYPE;
            v148 = MethodType.methodType();
            v150 = new Object[3];
            v150[0] = v124;
            v150[1] = "d";
            v150[2] = v148;
            v163 = InternalUtil.invokeMethodHandle();
            v163 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(a1, 81343, v156);
        }
        v111 = new Object[2];
        v115 = Integer.valueOf();
        v111[0] = v115;
        v119 = Long.valueOf();
        v111[1] = v119;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef399a86b0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String s(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v30;
            long v34;
            long v38;
            long v42;
            long v48;
            long v52;
            long v56;
            long v60;
            long v62;
            long v66;
            long v70;
            long v74;
            long v80;
            long v83;
            long v93;
            long v100;
            long v102;
            long v105;
            long v111;
            long v113;
            long v117;
            long v124;
            long v126;
            long v133;
            long v138;
            long v148;
            long v150;
            long v156;
            long v158;
            long v160;
            long v166;
            long v171;
            long v176;
            long v182;
            long v184;
            long v188;
            long v190;
            long v192;
            long v198;
            long v203;
            long v208;
            long v214;
            long v216;
            long v222;
            long v224;
            long v226;
            long v233;
            long v238;
            long v248;
            long v250;
            long v254;
            long v266;
            long v267;
            long v268;
            long v269;
            long v272;
            long v273;

        v269 = 0;
        if (arg0 == 0) {
            // goto LABEL_104;
        }
        if (arg0.length <= 0) {
            // goto LABEL_107;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_107:
            return null;
        }
        if (arg0[0] == 0) {
            // label LABEL_104:
            // goto LABEL_107;
        }
        v268 = arg0[0].longValue();
        v14 = H9.a ^ v268;
        v267 = (int)(((int)(v14 >>> 32)) >>> 32);
        v267 = 17764;
        v268 = v14 ^ 0x20A0722AE055ADCB;
        if (((int)(NativeSupport.raw(81344, v266))) == 0) {
            v124 = Object.lookup();
            return null;
            v126 = new Class[3];
            v126[0] = MethodHandles.Lookup.class;
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v133 = MethodType.methodType();
            v124.findStatic();
            return null;
            v138 = new Class[2];
            v138[0] = Integer.TYPE;
            v138[1] = Long.TYPE;
            v148 = MethodType.methodType();
            v150 = new Object[3];
            v150[0] = v124;
            v150[1] = "d";
            v150[2] = v148;
            v266 = InternalUtil.invokeMethodHandle();
            v266 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 81344, v156);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v268 = 32765;
        v269 = v14 ^ 0x7555DC32FC90975C;
        if (((int)(NativeSupport.raw(81345, v266))) == 0) {
            v158 = Object.lookup();
            return null;
            v160 = new Class[3];
            v160[0] = MethodHandles.Lookup.class;
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v166 = MethodType.methodType();
            return null;
            v273 = v158.findStatic();
            return null;
            v171 = new Class[2];
            v176 = env;
            NativeSupport.raw(a1, v171, 0, Integer.TYPE);
            v171[1] = Long.TYPE;
            v182 = MethodType.methodType();
            v184 = new Object[3];
            v184[0] = v158;
            v184[1] = "d";
            v184[2] = v182;
            v266 = InternalUtil.invokeMethodHandle();
            v266 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 81345, v188);
        }
        v30 = new Object[2];
        v34 = Integer.valueOf();
        v30[0] = v34;
        v38 = Long.valueOf();
        v30[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v267 = System.getProperty(v28);
        v267 = 19316;
        v268 = v14 ^ 0x6273D797B1BBA3D7;
        if (((int)(NativeSupport.raw(81346, v266))) == 0) {
            v190 = Object.lookup();
            return null;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v198 = MethodType.methodType();
            return null;
            v273 = v190.findStatic();
            return null;
            v203 = new Class[2];
            v208 = env;
            NativeSupport.raw(a1, v203, 0, Integer.TYPE);
            v203[1] = Long.TYPE;
            v214 = MethodType.methodType();
            v216 = new Object[3];
            v216[0] = v190;
            v216[1] = "d";
            v216[2] = v214;
            v266 = InternalUtil.invokeMethodHandle();
            v266 = InternalUtil.spreadOf();
            v222 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 81346, v222);
        }
        v48 = new Object[2];
        v52 = Integer.valueOf();
        v48[0] = v52;
        v56 = Long.valueOf();
        v48[1] = v56;
        v60 = InternalUtil.invokeSpread();
        v268 = 32765;
        v269 = v14 ^ 0x7555DC32FC90975C;
        if (((int)(NativeSupport.raw(81347, v266))) == 0) {
            v224 = Object.lookup();
            return null;
            v226 = new Class[3];
            v226[0] = MethodHandles.Lookup.class;
            v226[1] = String.class;
            v226[2] = MethodType.class;
            v233 = MethodType.methodType();
            return null;
            v272 = v224.findStatic();
            return null;
            v238 = new Class[2];
            v238[0] = Integer.TYPE;
            v238[1] = Long.TYPE;
            v248 = MethodType.methodType();
            v250 = new Object[3];
            v250[0] = v224;
            v250[1] = "d";
            v250[2] = v248;
            v266 = InternalUtil.invokeMethodHandle();
            v266 = InternalUtil.spreadOf();
            v254 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 81347, v254);
        }
        v62 = new Object[2];
        v66 = Integer.valueOf();
        v62[0] = v66;
        v70 = Long.valueOf();
        v62[1] = v70;
        v74 = InternalUtil.invokeSpread();
        v267 = System.getProperty(v60);
        if (((int)(NativeSupport.raw(81348, v266))) == 0) {
            v80 = Object.lookup();
            return null;
            v83 = new Class[5];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v83[3] = String.class;
            v83[4] = Object[].class;
            v93 = MethodType.methodType();
            return null;
            v80.findStatic();
            v100 = new Class[2];
            v100[0] = String.class;
            v100[1] = String.class;
            v102 = MethodType.methodType();
            v105 = new Object[4];
            v105[0] = v80;
            v105[1] = "makeConcatWithConstants";
            v105[2] = v102;
            v105[3] = "\u0001 \u0001";
            v266 = InternalUtil.invokeMethodHandle();
            v266 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 81348, v111);
        }
        v113 = new Object[2];
        v113[0] = v267;
        v113[1] = v267;
        v117 = InternalUtil.invokeSpread();
        if (v117 != 0) {
            v267 = v117.toLowerCase();
            return null;
        }
        // goto LABEL_104;
    }

    // native EA: 0x46ef399ab5d0  ((Ljava/lang/Thread;Ljava/lang/Throwable;)V)
    // lift confidence: high
    private static void lambda$install$0(Thread arg0, Throwable arg1) {
        H9.p(1, arg1);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef399ab670  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: high
    private static Throwable a(Throwable arg0) {
        return arg0;
    }

    // native EA: 0x46ef399ab680  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef399abe10  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5B12;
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
        if (H9.class == 0) {
            // goto LABEL_186;
        }
        if (H9.c == 0) {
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
        if (H9.c == 0) {
            // goto LABEL_183;
        }
        v129 = H9.c.get(v9);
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
        if (H9.class == 0) {
            // goto LABEL_23;
        }
        if (H9.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (H9.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, H9.class, H9.d);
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
        if (((int)(NativeSupport.raw(81349, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 81349, v84);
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
        if (((int)(NativeSupport.raw(81350, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 81350, v108);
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
                    v129 = NativeSupport.raw(a1, H9.class, H9.d);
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
                                    if (H9.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= H9.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(81352, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 81352, v112);
                                    }
                                    if (H9.b[0] == 0) {
                                        break;
                                    }
                                    v129 = H9.b[0].getBytes(v106);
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
                                    v129 = H9.a(v129);
                                    if (H9.c == 0) {
                                        break;
                                    }
                                    v129 = H9.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(81351, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x390048002F0061);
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
                v30 = sub_46EF4360ED20(a1, 81351, v58);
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

    // native EA: 0x46ef399adb10  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef399adbe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = H9.a(v67);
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

    // native EA: 0x46ef399ae720  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (H9.class == 0) {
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
        if (H9.class == 0) {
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
        if (((int)(NativeSupport.raw(81353, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 81353, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(81354, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 81354, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(81355, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 81355, v82);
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
            super.<init>(v89, H9.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef399af8d0  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x42F4;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (H9.g == 0) {
            // goto LABEL_206;
        }
        v158 = H9.g.get(v9);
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
        if (H9.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= H9.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(H9.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(H9.f, v40, 2);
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
        if (H9.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = H9.h.get(v158);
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
            if (((int)(NativeSupport.raw(81356, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 81356, v119);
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
            if (((int)(NativeSupport.raw(81357, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 81357, v125);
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
                        if (((int)(NativeSupport.raw(81358, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x390048002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 81358, v155);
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
            if (H9.class == 0) {
                // goto LABEL_185;
            }
            if (H9.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (H9.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, H9.class, H9.h);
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
        if (H9.g == 0) {
            // goto LABEL_206;
        }
        v158 = H9.g.putIfAbsent(v9);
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

    // native EA: 0x46ef399b1bb0  ((IJIIJ)I)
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

    // native EA: 0x46ef399b1c80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = H9.b(v73);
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

    // native EA: 0x46ef399b2880  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (H9.class == 0) {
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
        if (((int)(NativeSupport.raw(81359, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 81359, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(81360, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 81360, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(81361, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 81361, v86);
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

    // native EA: 0x46ef399b3af0  ((JJ)I)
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
        if (H9.class == 0) {
            // goto LABEL_138;
        }
        if (H9.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (H9.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= H9.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (H9.j[0] != 0) {
            // goto LABEL_7;
        }
        if (H9.class == 0) {
            // goto LABEL_138;
        }
        if (H9.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (H9.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= H9.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((H9.i[0] != 0) && ((H9.i[0] instanceof String) != 0)) {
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
                    v62 = ((-47) + ((v5 >> 35) & 0x7F)) + ((((-47) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = H9.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (H9.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = H9.i[0].toCharArray();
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
                        if (H9.class == 0) {
                            break;
                        }
                        if (H9.j == 0) {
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
                        if (H9.j == 0) {
                            // goto LABEL_135;
                        }
                        H9.j[(int)v6] = v50;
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

    // native EA: 0x46ef399b49b0  (()V)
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
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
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
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;
            Object[] v149 = new Object[25];
            Object[] v155 = new Object[4];
            Object[] v158 = new Object[3];
            Object[] v160 = new Object[3];
            Object[] v162 = new Object[3];
            Object[] v164 = new Object[4];
            Object[] v166 = new Object[5];
            Object[] v169 = new Object[8];
            Object[] v172 = new Object[8];
            Object[] v175 = new Object[4];
            Object[] v176 = new Object[4];
            Object[] v177 = new Object[8];
            Object[] v179 = new Object[6];
            Object[] v180 = new Object[6];
            Object[] v181 = new Object[6];
            Object[] v182 = new Object[6];
            Object[] v183 = new Object[6];
            Object[] v184 = new Object[11];

        if (((int)(NativeSupport.raw(81362, v147))) != 0) {
            if (H9.i == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x780073002D0066);
            v147 = v38.intern();
            v40 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(env, 81362, v40);
            if (H9.i == 0) {
                // goto LABEL_65;
            }
        }
        H9.i[0] = v147;
        if (((int)(NativeSupport.raw(81363, v146))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v146 = v42.intern();
            v44 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(env, 81363, v44);
        }
        H9.i[1] = v146;
        if (((int)(NativeSupport.raw(81364, v145))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x4900100068004B);
            v145 = v45.intern();
            v47 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(env, 81364, v47);
        }
        H9.i[2] = v145;
        H9.i[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(81365, v144))) != 0) {
            if (H9.j == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v144 = v48.intern();
            v50 = NewGlobalRef(v144);
            v144 = sub_46EF4360ED20(env, 81365, v50);
            if (H9.j == 0) {
                // goto LABEL_65;
            }
        }
        H9.j[3] = v144;
        H9.i[4] = Void.TYPE;
        if (((int)(NativeSupport.raw(81366, v143))) != 0) {
            if (H9.j == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v143 = v51.intern();
            v53 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(env, 81366, v53);
            if (H9.j == 0) {
                // goto LABEL_65;
            }
        }
        H9.j[4] = v143;
        if (((int)(NativeSupport.raw(81367, v142))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x20056002B0054);
            v142 = v54.intern();
            v56 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(env, 81367, v56);
        }
        H9.i[5] = v142;
        if (((int)(NativeSupport.raw(81368, v141))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v141 = v57.intern();
            v59 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(env, 81368, v59);
        }
        H9.i[6] = v141;
        if (((int)(NativeSupport.raw(81369, v140))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x7B005B006B001B);
            v140 = v60.intern();
            v62 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 81369, v62);
        }
        H9.i[7] = v140;
        if (((int)(NativeSupport.raw(81370, v139))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v139 = v63.intern();
            v65 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 81370, v65);
        }
        H9.i[8] = v139;
        if (((int)(NativeSupport.raw(81371, v138))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x6A002A0037006E);
            v138 = v66.intern();
            v68 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 81371, v68);
        }
        H9.i[9] = v138;
        H9.i[10] = Long.TYPE;
        if (((int)(NativeSupport.raw(81372, v137))) != 0) {
            if (H9.j != 0) {
                // goto LABEL_58;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v69 = NativeSupport.newString(stack);
            v137 = v69.intern();
            v71 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 81372, v71);
            if (H9.j != 0) {
                // label LABEL_58:
                H9.j[10] = v137;
                if (((int)(NativeSupport.raw(81373, v136))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v136 = v72.intern();
                    v74 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 81373, v74);
                }
                H9.i[11] = v136;
                if (((int)(NativeSupport.raw(81374, v135))) != 0) {
                } else {
                    __rdtsc();
                    v76 = NativeSupport.newString(&2621451);
                    v135 = v76.intern();
                    v78 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 81374, v78);
                }
                H9.i[12] = v135;
                if (((int)(NativeSupport.raw(81375, v134))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v134 = v80.intern();
                    v82 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 81375, v82);
                }
                H9.i[13] = v134;
                if (((int)(NativeSupport.raw(81376, v133))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v84 = NativeSupport.newString(stack);
                    v133 = v84.intern();
                    v86 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 81376, v86);
                }
                H9.i[14] = v133;
                if (((int)(NativeSupport.raw(81377, v132))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v132 = v88.intern();
                    v90 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 81377, v90);
                }
                H9.i[15] = v132;
                if (((int)(NativeSupport.raw(81378, v131))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v131 = v92.intern();
                    v94 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 81378, v94);
                }
                H9.i[16] = v131;
                if (((int)(NativeSupport.raw(81379, v130))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v130 = v96.intern();
                    v98 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 81379, v98);
                }
                H9.i[17] = v130;
                if (((int)(NativeSupport.raw(81380, v129))) != 0) {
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
                    v100 = NativeSupport.newString(stack);
                    v129 = v100.intern();
                    v102 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 81380, v102);
                }
                H9.i[18] = v129;
                if (((int)(NativeSupport.raw(81381, v128))) != 0) {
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
                    v104 = NativeSupport.newString(stack);
                    v128 = v104.intern();
                    v106 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 81381, v106);
                }
                H9.i[19] = v128;
                if (((int)(NativeSupport.raw(81382, v127))) != 0) {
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
                    v108 = NativeSupport.newString(stack);
                    v127 = v108.intern();
                    v110 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 81382, v110);
                }
                H9.i[20] = v127;
                if (((int)(NativeSupport.raw(81383, v126))) != 0) {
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
                    v112 = NativeSupport.newString(stack);
                    v126 = v112.intern();
                    v114 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 81383, v114);
                }
                H9.i[21] = v126;
                if (((int)(NativeSupport.raw(81384, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v116 = NativeSupport.newString(stack);
                    v125 = v116.intern();
                    v118 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 81384, v118);
                }
                H9.i[22] = v125;
                if (((int)(NativeSupport.raw(81385, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v120 = NativeSupport.newString(stack);
                    v124 = v120.intern();
                    v122 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 81385, v122);
                }
                H9.i[23] = v124;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef399b7310  ((JJ)Ljava/lang/Class;)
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

        v53 = H9.a(arg0);
        v54 = v53;
        if (H9.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= H9.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((H9.i[0] == 0) || (v15 = H9.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((H9.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (H9.class == 0) {
            // goto LABEL_41;
        }
        if (H9.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (H9.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, H9.class, H9.j);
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
        if (H9.class == 0) {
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
        if (H9.class == 0) {
            // goto LABEL_41;
        }
        if (H9.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, H9.class, H9.i);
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

    // native EA: 0x46ef399b7af0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef399b7f70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (H9.class == 0) {
            // goto LABEL_4;
        }
        if (H9.a == 0) {
            // goto LABEL_4;
        }
        v30 = H9.a(arg0);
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
                if (H9.class == 0) {
                    // goto LABEL_4;
                }
                if (H9.b == 0) {
                    // goto LABEL_4;
                }
                v30 = H9.b(v30);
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

    // native EA: 0x46ef399b8350  ((JJ)Ljava/lang/reflect/Field;)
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

        if (H9.class == 0) {
            // goto LABEL_4;
        }
        if (H9.a == 0) {
            // goto LABEL_4;
        }
        v150 = H9.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H9.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (H9.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= H9.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (H9.i[0] != 0) {
            v16 = H9.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (H9.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (H9.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < H9.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (H9.j[0] != 0) {
                        v150 = H9.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (H9.j[0] != 0) {
                            v150 = H9.j[0].substring(v151);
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
                            if (H9.class == 0) {
                                // goto LABEL_4;
                            }
                            if (H9.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = H9.b(v150);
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
                            if (H9.j[0] != 0) {
                                v150 = H9.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (H9.j[0] != 0) {
                                    v150 = H9.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (H9.j[0] != 0) {
                                        v150 = H9.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = H9.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (H9.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = H9.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (H9.i == 0) {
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
                                                if (H9.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                H9.i[(int)v151] = v124;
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
                                                        if (H9.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (H9.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = H9.b(v150);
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
                                            if (H9.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = H9.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(81386, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 81386, v94);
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
                                                if (((int)(NativeSupport.raw(81387, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 81387, v148);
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
                                            if (H9.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = H9.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = H9.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (H9.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (H9.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = H9.b(&0x35A5DDE8537F0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = H9.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (H9.class == 0) {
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
        v108 = H9.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (H9.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = H9.i[0].getKey();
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

    // native EA: 0x46ef399ba330  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef399baab0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (H9.class == 0) {
            // goto LABEL_4;
        }
        if (H9.a == 0) {
            // goto LABEL_4;
        }
        v37 = H9.a(arg0);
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
                if (H9.class == 0) {
                    // goto LABEL_4;
                }
                if (H9.b == 0) {
                    // goto LABEL_4;
                }
                v37 = H9.b(v37);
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

    // native EA: 0x46ef399baf10  ((JJ)Ljava/lang/reflect/Method;)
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

        if (H9.class == 0) {
            // goto LABEL_4;
        }
        if (H9.a == 0) {
            // goto LABEL_4;
        }
        v315 = H9.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H9.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (H9.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= H9.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((H9.i[0] == 0) || (v16 = H9.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = H9.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (H9.i[0] != 0) {
                v315 = H9.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (H9.class == 0) {
            // goto LABEL_4;
        }
        if (H9.b == 0) {
            // goto LABEL_4;
        }
        v315 = H9.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (H9.class == 0) {
                    // goto LABEL_4;
                }
                if (H9.b == 0) {
                    // goto LABEL_4;
                }
                v315 = H9.b(v315);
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
        if (H9.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (H9.a == 0) {
                // goto LABEL_4;
            }
            v315 = H9.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(81388, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 81388, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = H9.b(&0x35A5DDE8537F0);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (H9.class == 0) {
                                // goto LABEL_4;
                            }
                            if (H9.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = H9.b(v315);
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
                        if (H9.i == 0) {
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
                        if (H9.i == 0) {
                            // goto LABEL_289;
                        }
                        H9.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(81389, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 81389, v172);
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
                        if (((int)(NativeSupport.raw(81390, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 81390, v197);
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
                        if (H9.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = H9.i[0].getName();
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
                        if (H9.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = H9.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(81391, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 81391, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (H9.class == 0) {
                            // goto LABEL_4;
                        }
                        if (H9.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = H9.b(&0x35A5DDE8537F0);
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
            if (H9.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef399be430  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 218) {
            if ((((int)v138) != 73) && (((int)v138) != 76)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 222) || (((int)v138) == 219)) {
            // label LABEL_11:
            if (H9.class == 0) {
                // goto LABEL_22;
            }
            if (H9.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (H9.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, H9.class, H9.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (H9.i == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, H9.class, H9.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (H9.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, H9.class, H9.a, arg4);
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
                        case 76:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 222:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 219:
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
        if (H9.class == 0) {
            // goto LABEL_22;
        }
        if (H9.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, H9.class, H9.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (H9.i == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, H9.class, H9.i);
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
        if (H9.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, H9.class, H9.a, arg4);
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
                                if (v138 == 181) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 120) {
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
        if (((int)(NativeSupport.raw(81392, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 81392, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(81393, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 81393, v110);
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
        if (((int)(NativeSupport.raw(81394, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 81394, v113);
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

    // native EA: 0x46ef399c0250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = H9.a(arg0);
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

    // native EA: 0x46ef399c08d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (H9.class == 0) {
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
        if (H9.class == 0) {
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
        if (((int)(NativeSupport.raw(81395, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 81395, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(81396, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 81396, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(81397, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 81397, v79);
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
            super.<init>(v86, H9.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef399c1a80  (()V)
    // lift confidence: low
    private static void _15779fa24b141fc6f85c7a220f122445() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v56;
            long v63;
            long v70;
            long v72;
            long v73;
            long v75;
            int v80;
            int v83;
            int v87;
            long v88;
            int v92;
            long v99;
            long v100;
            long v102;
            long v111;
            int v113;
            long v117;
            int v118;
            int v125;
            long v126;
            long v128;
            int v130;
            long v131;
            int v136;
            long v144;
            long v151;
            long v156;
            long v157;
            long v159;
            long v164;
            long v165;
            long v167;
            long v171;
            long v175;
            int v176;
            long v183;
            int v185;
            int v188;
            long v196;
            long v201;
            long v203;
            long v204;
            long v206;
            long v218;
            long v219;
            long v221;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            int v257;
            int v259;
            long v261;
            int v262;
            long v264;
            int v265;
            long v267;
            int v268;
            long v270;
            int v271;
            int v273;
            int v277;
            long v278;
            int v279;
            long v280;
            int v281;
            long v282;
            int v283;
            long v284;
            int v285;
            long v286;
            int v287;
            long v288;
            int v289;
            long v290;
            int v291;
            long v292;
            int v293;
            long v304;
            int v312;
            long v313;
            long v315;
            long v317;
            long v318;
            long v320;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            int v343;
            int v346;
            long v355;
            long v361;
            long v363;
            long v370;
            long v379;
            long v386;
            long v388;
            long v394;
            long v396;
            long v400;
            long v404;
            long v408;
            long v415;
            long v430;
            long v450;
            long v457;
            long v462;
            long v469;
            long v471;
            long v479;
            long v484;
            long v488;
            long v494;
            long v499;
            long v505;
            long v511;
            long v512;
            long v513;
            long v514;
            long v517;
            long v518;
            long v519;
            long v521;
            long v522;
            long v523;
            int v524;
            long v537;
            long v538;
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
            long v549;
            long v550;
            long v551;
            int v616;
            int v619;
            Object[] v620 = new Object[2];
            Object[] v622 = new Object[2];
            Object[] v624 = new Object[2];
            Object[] v626 = new Object[4];
            Object[] v628 = new Object[4];
            Object[] v629 = new Object[6];
            Object[] v630 = new Object[10];
            Object[] v632 = new Object[6];
            Object[] v633 = new Object[57];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v511 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v511 == 0) {
            // goto LABEL_494;
        }
        v511 = v511.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Lm == 0) {
            // goto LABEL_4;
        }
        v511 = odd.Lm(v511);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H9.class == 0) {
            // goto LABEL_4;
        }
        if (H9.a == 0) {
            // goto LABEL_4;
        }
        H9.a = v511;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v511 = 24;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v511 = new Object[(int)v511];
        if (v511 == 0) {
            // goto LABEL_4;
        }
        if (H9.i == 0) {
            // goto LABEL_4;
        }
        H9.i = v511;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v511 = 24;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v511 = new String[(int)v511];
        if (v511 == 0) {
            // goto LABEL_4;
        }
        if (H9.j == 0) {
            // goto LABEL_4;
        }
        H9.j = v511;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H9.a == 0) {
            // goto LABEL_4;
        }
        H9.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v22 = new HashMap();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        v513.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_494;
        }
        super.<init>(v513);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H9.class == 0) {
            // goto LABEL_4;
        }
        if (H9.d == 0) {
            // goto LABEL_4;
        }
        H9.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H9.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = H9.a ^ 0x7759FD609217;
        if (((int)(NativeSupport.raw(81398, v551))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v551 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v551);
            v30 = sub_46EF4360ED20(env, 81398, v49);
        }
        v511 = Cipher.getInstance(v30);
        v512 = (int)(((int)(v511 >>> 32)) >>> 32);
        v512 = 2;
        if (((int)(NativeSupport.raw(81399, v550))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v550 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v550);
            v35 = sub_46EF4360ED20(env, 81399, v52);
        }
        v513.m256i_i64[0] = v35;
        v513.m256i_i64[0] = SecretKeyFactory.getInstance(v513);
        v513.m256i_i32[2] = 8;
        v39 = new byte[8];
        v513.m256i_i64[1] = v39;
        if (v39 != 0) {
            v513.m256i_i64[2] = v39;
            v513.m256i_i32[6] = 0;
            v523 = HIBYTE(H9.a);
            v522 = SHIBYTE(H9.a);
            v514 = (int)(SHIBYTE(H9.a));
            if ((v513.m256i_i32[6] >= v39.length) || (v513.m256i_i32[6] < 0)) {
                // label LABEL_361:
                // goto LABEL_495;
            }
            NativeSupport.setByteArrayRegion(v39, v513.m256i_u32[6], 1, v514);
            while (1) {
                v513.m256i_i64[2] = v513.m256i_i64[1];
                v513.m256i_i32[6] = 1;
                v514 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v513.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v513.m256i_i64[1].length;
                if ((v513.m256i_i32[6] >= v56) || (v513.m256i_i32[6] < 0)) {
                    // goto LABEL_361;
                }
                NativeSupport.setByteArrayRegion(v513.m256i_i64[1], v513.m256i_u32[6], 1, v514);
                if (0 >= 0xFF) {
                    v619 = *v513.m256i_i8;
                    *v513.m256i_i8 = v619;
                } else {
                    v54 = 0 + 1;
                }
                v513.m256i_i32[4] = ++v44;
                v513.m256i_i32[6] = 8;
                if (8 == 64) {
                    v513.m256i_i64[2] = new DESKeySpec();
                    if (v513.m256i_i64[2] != 0) {
                        *(v513.m256i_u64[2]) = *(v513.m256i_u64[1]);
                        v513.m256i_i64[1] = v513.m256i_i64[3];
                        v513.m256i_i64[2] = v513.m256i_i64[3];
                        v513.m256i_i64[3] = v513.m256i_i64[2];
                        if (v513.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v513.m256i_u64[3]);
                        if (v513.m256i_i64[0] == 0) {
                            break;
                        }
                        v513.m256i_i64[0] = v513.m256i_i64[0].generateSecret(v513.m256i_u64[1]);
                        v63 = new IvParameterSpec();
                        v513.m256i_i64[1] = v63;
                        if (v63 != 0) {
                            v513.m256i_i64[2] = v63;
                            v513.m256i_i32[6] = 8;
                            v513.m256i_i64[3] = new byte[8];
                            if (v513.m256i_i64[3] != 0) {
                                if (v513.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v513.m256i_u64[3]);
                                if (v511 == 0) {
                                    break;
                                }
                                v511.init(v512);
                                v511 = 11;
                                v70 = new String[(int)v511];
                                if (v70 != 0) {
                                    v511 = 0;
                                    if (((int)(NativeSupport.raw(81400, v549))) != 0) {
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
                                        v73 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v549 = v73.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v75 = NewGlobalRef(v549);
                                        v72 = sub_46EF4360ED20(env, 81400, v75);
                                    }
                                    v511 = sub_46EF4360F510(env, v72);
                                    // label LABEL_95:
                                    v517 = v54;
                                    v87 = (-1) + 1;
                                    v512 = (-1) + 1;
                                    v88 = (int)(((int)(v512 >>> 32)) >>> 32);
                                    v513.m256i_i32[2] = 32;
                                    v88 = (32 + (-1)) + 1;
                                    v513.m256i_i64[0] = v88;
                                    if (v72 == 0) {
                                        break;
                                    }
                                    v511 = v72.substring(v512);
                                    while (1) {
                                        v518 = v517;
                                        v521 = v511;
                                        v540 = 32;
                                        v512 = -1;
                                        if (((int)(NativeSupport.raw(81402, v547))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v100 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v547 = v100.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v102 = NewGlobalRef(v547);
                                            v99 = sub_46EF4360ED20(env, 81402, v102);
                                        }
                                        v513.m256i_i64[0] = v99;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v511 == 0) {
                                            // goto LABEL_494;
                                        }
                                        v512 = v511.getBytes(v513);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v513.m256i_i64[0] = v512;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v511 == 0) {
                                            // goto LABEL_494;
                                        }
                                        v512 = v511.doFinal(v513);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (H9.class == 0) {
                                            break;
                                        }
                                        if (H9.a == 0) {
                                            break;
                                        }
                                        v512 = H9.a(v512);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v512 == 0) {
                                            // goto LABEL_494;
                                        }
                                        v512 = v512.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v518) >= 0xFF) {
                                            v111 = v512;
                                        } else {
                                            v113 = v518 + 1;
                                        }
                                        v513.m256i_i32[0] = 0;
                                        v513.m256i_i64[0] = v512;
                                        if (((int)v111) != 0) {
                                            if (v70 == 0) {
                                                // goto LABEL_494;
                                            }
                                            v70[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v511 = v87 + v540;
                                            v512 = __PAIR64__((int)(v511 >>> 32), v521);
                                            if ((v87 + ((int)v540)) < ((int)v521)) {
                                                v512 = v87 + v540;
                                                if (v72 == 0) {
                                                    // goto LABEL_494;
                                                }
                                                v511 = v72.charAt(v512);
                                                v136 = 0 + 1;
                                                v80 = v113 + 1;
                                                v83 = 0 + 1;
                                                if (v113 == 255) {
                                                }
                                                // goto LABEL_95;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(81401, v548))) != 0) {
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
                                                v126 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v548 = v126.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v128 = NewGlobalRef(v548);
                                                v117 = sub_46EF4360ED20(env, 81401, v128);
                                            }
                                            v511 = sub_46EF4360F510(env, v117);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v70 == 0) {
                                                // goto LABEL_494;
                                            }
                                            v70[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v511 = v87 + v540;
                                            v118 = v87 + v540;
                                            v512 = __PAIR64__((int)(v511 >>> 32), v521);
                                            if ((v87 + ((int)v540)) >= ((int)v521)) {
                                                if (H9.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (H9.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                H9.b = v70;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (ConcurrentHashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v144 = new ConcurrentHashMap();
                                                if (v144 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v144 == 0) {
                                                    // goto LABEL_494;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (H9.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (H9.c == 0) {
                                                    // goto LABEL_4;
                                                }
                                                H9.c = v144;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (HashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v151 = new HashMap();
                                                if (v151 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v513.m256i_i32[0] = 13;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v151 == 0) {
                                                    // goto LABEL_494;
                                                }
                                                super.<init>(v513);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (H9.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (H9.h == 0) {
                                                    // goto LABEL_4;
                                                }
                                                H9.h = v151;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(81403, v546))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v157 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v546 = v157.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v159 = NewGlobalRef(v546);
                                                    v156 = sub_46EF4360ED20(env, 81403, v159);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v511 = Cipher.getInstance(v156);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v512 = (int)(((int)(v511 >>> 32)) >>> 32);
                                                v512 = 2;
                                                if (((int)(NativeSupport.raw(81404, v545))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v165 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v545 = v165.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167 = NewGlobalRef(v545);
                                                    v164 = sub_46EF4360ED20(env, 81404, v167);
                                                }
                                                v513.m256i_i64[0] = v164;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v513.m256i_i64[0] = SecretKeyFactory.getInstance(v513);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v513.m256i_i32[2] = 8;
                                                v171 = new byte[8];
                                                v513.m256i_i64[1] = v171;
                                                if (v171 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v513.m256i_i64[2] = v171;
                                                v513.m256i_i32[6] = 0;
                                                v514 = __PAIR64__((int)(v523 >>> 32), v522);
                                                if ((v513.m256i_i32[6] >= v171.length) || (v513.m256i_i32[6] < 0)) {
                                                    // goto LABEL_361;
                                                }
                                                NativeSupport.setByteArrayRegion(v171, v513.m256i_u32[6], 1, v514);
                                                while (1) {
                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                    v518 = 1;
                                                    v513.m256i_i32[6] = 1;
                                                    v183 = ((long)(v29 << 8)) >> 56;
                                                    v514 = (int)(((int)(v183 >>> 32)) >>> 32);
                                                    v514 = (byte)v183;
                                                    if (v513.m256i_i64[1] == 0) {
                                                        // goto LABEL_494;
                                                    }
                                                    v185 = v513.m256i_i64[1].length;
                                                    if ((v513.m256i_i32[6] >= v185) || (v513.m256i_i32[6] < 0)) {
                                                        // goto LABEL_361;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v513.m256i_i64[1], v513.m256i_u32[6], 1, v514);
                                                    if (v113 >= 0xFF) {
                                                        v616 = *v513.m256i_i8;
                                                        *v513.m256i_i8 = v616;
                                                    } else {
                                                        v188 = v113 + 1;
                                                    }
                                                    v176 = v518 + 1;
                                                    v513.m256i_i32[4] = v518 + 1;
                                                    v513.m256i_i32[6] = 8;
                                                    v175 = 8 + 8;
                                                    v519 = v188;
                                                    if (v175 == 64) {
                                                        if (DESKeySpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v513.m256i_i64[2] = new DESKeySpec();
                                                        if (v513.m256i_i64[2] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        *(v513.m256i_u64[2]) = *(v513.m256i_u64[1]);
                                                        v513.m256i_i64[1] = v513.m256i_i64[3];
                                                        v513.m256i_i64[2] = v513.m256i_i64[3];
                                                        v513.m256i_i64[3] = v513.m256i_i64[2];
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v513.m256i_i64[2] == 0) {
                                                            // goto LABEL_494;
                                                        }
                                                        super.<init>(v513.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SecretKeyFactory.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.generateSecret == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v513.m256i_i64[0] == 0) {
                                                            // goto LABEL_494;
                                                        }
                                                        v513.m256i_i64[0] = v513.m256i_i64[0].generateSecret(v513.m256i_u64[1]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v196 = new IvParameterSpec();
                                                        v513.m256i_i64[1] = v196;
                                                        if (v196 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v513.m256i_i64[2] = v196;
                                                        v513.m256i_i32[6] = 8;
                                                        v513.m256i_i64[3] = new byte[8];
                                                        if (v513.m256i_i64[3] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v513.m256i_i64[2] == 0) {
                                                            // goto LABEL_494;
                                                        }
                                                        super.<init>(v513.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cipher.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.init == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v511 == 0) {
                                                            // goto LABEL_494;
                                                        }
                                                        v511.init(v512);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v511 = 5;
                                                        v201 = new long[5];
                                                        if (v201 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v511 = 0;
                                                        if (((int)(NativeSupport.raw(81405, v544))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v204 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v544 = v204.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v206 = NewGlobalRef(v544);
                                                            v203 = sub_46EF4360ED20(env, 81405, v206);
                                                        }
                                                        v511 = sub_46EF4360F510(env, v203);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v512 = 0;
                                                        v513.m256i_i32[0] = 8;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        // label LABEL_235:
                                                        v523 = v511;
                                                        v518 = 8;
                                                        if (self.substring == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v203 == 0) {
                                                            // goto LABEL_494;
                                                        }
                                                        v511 = v203.substring(v512);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(81406, v543))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v219 = NativeSupport.newString(stack);
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v543 = v219.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v221 = NewGlobalRef(v543);
                                                            v218 = sub_46EF4360ED20(env, 81406, v221);
                                                        }
                                                        if (self.getBytes == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v511 != 0) {
                                                            v511 = v511.getBytes(v218);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v512 = 0;
                                                            v513.m256i_i64[0] = v511;
                                                            v513.m256i_i32[2] = 0;
                                                            if (v511 != 0) {
                                                                if ((v513.m256i_i32[2] < v511.length) && (v513.m256i_i32[2] >= 0)) {
                                                                    v225 = GetPrimitiveArrayCritical(v511, 0);
                                                                    v513.m256i_i32[0] = *(v225 + v513.m256i_i32[2]);
                                                                    ReleasePrimitiveArrayCritical(v511, v225, 2);
                                                                    v513.m256i_i64[0] = ((long)v513.m256i_u32[0]) << 56;
                                                                    v513.m256i_i64[1] = v511;
                                                                    v513.m256i_i32[4] = 1;
                                                                    if ((v513.m256i_i32[4] < v511.length) && (v513.m256i_i32[4] >= 0)) {
                                                                        v227 = GetPrimitiveArrayCritical(v511, 0);
                                                                        v513.m256i_i32[2] = *(v227 + v513.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v511, v227, 2);
                                                                        v513.m256i_i64[2] = 2;
                                                                        v513.m256i_i64[0] = ((long)v513.m256i_u8[8]) << 48;
                                                                        v513.m256i_i64[1] = v511;
                                                                        if ((v513.m256i_i32[4] < v511.length) && (v513.m256i_i32[4] >= 0)) {
                                                                            v229 = GetPrimitiveArrayCritical(v511, 0);
                                                                            v513.m256i_i32[2] = *(v229 + v513.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v511, v229, 2);
                                                                            v513.m256i_i64[2] = 3;
                                                                            v513.m256i_i64[0] = ((long)v513.m256i_u8[8]) << 40;
                                                                            v513.m256i_i64[1] = v511;
                                                                            if ((v513.m256i_i32[4] < v511.length) && (v513.m256i_i32[4] >= 0)) {
                                                                                v231 = GetPrimitiveArrayCritical(v511, 0);
                                                                                v513.m256i_i32[2] = *(v231 + v513.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v511, v231, 2);
                                                                                v513.m256i_i64[2] = 4;
                                                                                v513.m256i_i64[0] = ((long)v513.m256i_u8[8]) << 32;
                                                                                v513.m256i_i64[1] = v511;
                                                                                if ((v513.m256i_i32[4] < v511.length) && (v513.m256i_i32[4] >= 0)) {
                                                                                    v233 = GetPrimitiveArrayCritical(v511, 0);
                                                                                    v513.m256i_i32[2] = *(v233 + v513.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v511, v233, 2);
                                                                                    v513.m256i_i64[2] = 5;
                                                                                    v513.m256i_i64[0] = (int)(v513.m256i_i32[2] << 24);
                                                                                    v513.m256i_i64[1] = v511;
                                                                                    if ((v513.m256i_i32[4] < v511.length) && (v513.m256i_i32[4] >= 0)) {
                                                                                        v235 = GetPrimitiveArrayCritical(v511, 0);
                                                                                        v513.m256i_i32[2] = *(v235 + v513.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v511, v235, 2);
                                                                                        v513.m256i_i64[2] = 6;
                                                                                        v513.m256i_i64[0] = v513.m256i_u8[8] << 16;
                                                                                        v513.m256i_i64[1] = v511;
                                                                                        if ((v513.m256i_i32[4] < v511.length) && (v513.m256i_i32[4] >= 0)) {
                                                                                            v237 = GetPrimitiveArrayCritical(v511, 0);
                                                                                            v513.m256i_i32[2] = *(v237 + v513.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v511, v237, 2);
                                                                                            v513.m256i_i64[2] = 7;
                                                                                            v513.m256i_i64[0] = (int)(v513.m256i_i16[4] << 8);
                                                                                            v513.m256i_i64[1] = v511;
                                                                                            if ((v513.m256i_i32[4] < v511.length) && (v513.m256i_i32[4] >= 0)) {
                                                                                                v239 = GetPrimitiveArrayCritical(v511, 0);
                                                                                                v513.m256i_i32[2] = *(v239 + v513.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v511, v239, 2);
                                                                                                v513.m256i_i64[0] = v513.m256i_u8[8];
                                                                                                v513.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                *(v513.m256i_u64[1]) = *v513.m256i_i8;
                                                                                                v513.m256i_i64[0] = v513.m256i_i64[2];
                                                                                                v513.m256i_i32[2] = 8;
                                                                                                v241 = new byte[8];
                                                                                                v513.m256i_i64[1] = v241;
                                                                                                if (v241 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v524 = 0 + 1;
                                                                                                while (1) {
                                                                                                    v522 = v518;
                                                                                                    v523 = v523;
                                                                                                    v513.m256i_i64[2] = v241;
                                                                                                    v513.m256i_i32[6] = 0;
                                                                                                    v514 = (int)(SHIBYTE(v513.m256i_i64[1]));
                                                                                                    if (v513.m256i_i32[6] >= v241.length) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v241, v513.m256i_u32[6], 1, v514);
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v513.m256i_i32[6] = 1;
                                                                                                    v514 = (int)(SBYTE6(v513.m256i_i64[1]));
                                                                                                    v257 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v257) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v513.m256i_i64[1], v513.m256i_u32[6], 1, v514);
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v513.m256i_i32[6] = 2;
                                                                                                    v514 = (int)(SBYTE5(v513.m256i_i64[1]));
                                                                                                    v259 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v259) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v513.m256i_i64[1], v513.m256i_u32[6], 1, v514);
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v513.m256i_i32[6] = 3;
                                                                                                    v261 = (int)(v513.m256i_i64[1] >>> 32);
                                                                                                    v261 = SBYTE4(v513.m256i_i64[1]);
                                                                                                    v262 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v262) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v513.m256i_i64[1], v513.m256i_u32[6], 1, v261);
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v513.m256i_i32[6] = 4;
                                                                                                    v264 = v513.m256i_i64[1] >> 24;
                                                                                                    v264 = SBYTE3(v513.m256i_i64[1]);
                                                                                                    v265 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v265) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v513.m256i_i64[1], v513.m256i_u32[6], 1, v264);
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v513.m256i_i32[6] = 5;
                                                                                                    v267 = v513.m256i_i64[1] >> 16;
                                                                                                    v267 = SBYTE2(v513.m256i_i64[1]);
                                                                                                    v268 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v268) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v513.m256i_i64[1], v513.m256i_u32[6], 1, v267);
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v513.m256i_i32[6] = 6;
                                                                                                    v270 = v513.m256i_i64[1] >> 8;
                                                                                                    v270 = SBYTE1(v513.m256i_i64[1]);
                                                                                                    v271 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v271) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v513.m256i_i64[1], v513.m256i_u32[6], 1, v270);
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v513.m256i_i32[6] = 7;
                                                                                                    v514 = (int)(((int)(v513.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                    v514 = (byte)v513.m256i_i64[1];
                                                                                                    v273 = v513.m256i_i64[1].length;
                                                                                                    if ((v513.m256i_i32[6] >= v273) || (v513.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v513.m256i_i64[1], v513.m256i_u32[6], 1, v514);
                                                                                                    v513.m256i_i64[1] = v511;
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    if (Cipher.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.doFinal == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v513.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_494;
                                                                                                    }
                                                                                                    v513.m256i_i64[1] = v513.m256i_i64[1].doFinal(v513.m256i_u64[2]);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v513.m256i_i32[4] = 0;
                                                                                                    if (v513.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_494;
                                                                                                    }
                                                                                                    v277 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[4] >= v277) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[4] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v278 = GetPrimitiveArrayCritical(v513.m256i_i64[1], 0);
                                                                                                    v513.m256i_i32[2] = *(v278 + v513.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v513.m256i_i64[1], v278, 2);
                                                                                                    v513.m256i_i64[1] = ((long)v513.m256i_u32[2]) << 56;
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v513.m256i_i32[6] = 1;
                                                                                                    v279 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v279) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v280 = GetPrimitiveArrayCritical(v513.m256i_i64[1], 0);
                                                                                                    v513.m256i_i32[4] = *(v280 + v513.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v513.m256i_i64[1], v280, 2);
                                                                                                    v513.m256i_i64[3] = 2;
                                                                                                    v513.m256i_i64[1] = ((long)v513.m256i_u8[16]) << 48;
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v281 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v281) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v282 = GetPrimitiveArrayCritical(v513.m256i_i64[1], 0);
                                                                                                    v513.m256i_i32[4] = *(v282 + v513.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v513.m256i_i64[1], v282, 2);
                                                                                                    v513.m256i_i64[3] = 3;
                                                                                                    v513.m256i_i64[1] = ((long)v513.m256i_u8[16]) << 40;
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v283 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v283) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v284 = GetPrimitiveArrayCritical(v513.m256i_i64[1], 0);
                                                                                                    v513.m256i_i32[4] = *(v284 + v513.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v513.m256i_i64[1], v284, 2);
                                                                                                    v513.m256i_i64[3] = 4;
                                                                                                    v513.m256i_i64[1] = ((long)v513.m256i_u8[16]) << 32;
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v285 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v285) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v286 = GetPrimitiveArrayCritical(v513.m256i_i64[1], 0);
                                                                                                    v513.m256i_i32[4] = *(v286 + v513.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v513.m256i_i64[1], v286, 2);
                                                                                                    v513.m256i_i64[3] = 5;
                                                                                                    v513.m256i_i64[1] = (int)(v513.m256i_i32[4] << 24);
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v287 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v287) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v288 = GetPrimitiveArrayCritical(v513.m256i_i64[1], 0);
                                                                                                    v513.m256i_i32[4] = *(v288 + v513.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v513.m256i_i64[1], v288, 2);
                                                                                                    v513.m256i_i64[3] = 6;
                                                                                                    v513.m256i_i64[1] = v513.m256i_u8[16] << 16;
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v289 = v513.m256i_i64[1].length;
                                                                                                    if (v513.m256i_i32[6] >= v289) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v290 = GetPrimitiveArrayCritical(v513.m256i_i64[1], 0);
                                                                                                    v513.m256i_i32[4] = *(v290 + v513.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v513.m256i_i64[1], v290, 2);
                                                                                                    v513.m256i_i64[3] = 7;
                                                                                                    v513.m256i_i64[1] = (int)(v513.m256i_i16[8] << 8);
                                                                                                    v513.m256i_i64[2] = v513.m256i_i64[1];
                                                                                                    v291 = v513.m256i_i64[1].length;
                                                                                                    if ((v513.m256i_i32[6] >= v291) || (v513.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v292 = GetPrimitiveArrayCritical(v513.m256i_i64[1], 0);
                                                                                                    v513.m256i_i32[4] = *(v292 + v513.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v513.m256i_i64[1], v292, 2);
                                                                                                    v513.m256i_i64[3] = 255;
                                                                                                    v513.m256i_i64[1] = v513.m256i_u8[16];
                                                                                                    *(v513.m256i_u64[1]) = *v513.m256i_i8;
                                                                                                    v513.m256i_i64[0] = v513.m256i_i64[2];
                                                                                                    if (v519 >= 0xFF) {
                                                                                                    } else {
                                                                                                        v293 = v519 + 1;
                                                                                                    }
                                                                                                    v537 = v293;
                                                                                                    if (v513.m256i_i32[2] != 0) {
                                                                                                        if (v201 == 0) {
                                                                                                            // goto LABEL_494;
                                                                                                        }
                                                                                                        if ((((int)v512) >= v201.length) || (((int)v512) < 0)) {
                                                                                                            // goto LABEL_361;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v201, (int)v512, 1, v513.m256i_i64[0]);
                                                                                                        v511 = v522;
                                                                                                        v512 = v523;
                                                                                                        if (((int)v522) < ((int)v523)) {
                                                                                                            if (((int)v537) == 255) {
                                                                                                            } else {
                                                                                                                v343 = v537 + 1;
                                                                                                            }
                                                                                                            v519 = v343;
                                                                                                            v512 = v522;
                                                                                                            v346 = v522 + 8;
                                                                                                            v513.m256i_i32[0] = v522 + 8;
                                                                                                            // goto LABEL_235;
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)(NativeSupport.raw(81407, v542))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v313 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v542 = v313.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v315 = NewGlobalRef(v542);
                                                                                                            v304 = sub_46EF4360ED20(env, 81407, v315);
                                                                                                        }
                                                                                                        v511 = sub_46EF4360F510(env, v304);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (v511 == 0) {
                                                                                                            // goto LABEL_494;
                                                                                                        }
                                                                                                        if ((((int)v304) >= v511.length) || (((int)v304) < 0)) {
                                                                                                            // goto LABEL_361;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v201, (int)v304, 1, v513.m256i_i64[0]);
                                                                                                        v511 = v522;
                                                                                                        v512 = v523;
                                                                                                        if (((int)v522) >= ((int)v523)) {
                                                                                                            H9.f = v201;
                                                                                                            v355 = new ConcurrentHashMap();
                                                                                                            if (v355 != 0) {
                                                                                                                if (v355 == 0) {
                                                                                                                    // goto LABEL_494;
                                                                                                                }
                                                                                                                super.<init>();
                                                                                                                H9.g = v355;
                                                                                                                v511 = 8365;
                                                                                                                v513.m256i_i64[0] = 0x282789F16B239281;
                                                                                                                v512 = H9.a ^ 0x2827FEA896430096;
                                                                                                                if (((int)(NativeSupport.raw(81409, v538))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v361 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v363 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v363[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v363[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v363[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v370 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.findStatic == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v361.findStatic();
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
                                                                                                                    v379 = new Class[2];
                                                                                                                    v379[0] = Integer.TYPE;
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v379[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v386 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v388 = new Object[3];
                                                                                                                    v388[0] = v361;
                                                                                                                    v388[1] = "u";
                                                                                                                    v388[2] = v386;
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v538 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v538 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v394 = NewGlobalRef(v538);
                                                                                                                    v538 = sub_46EF4360ED20(env, 81409, v394);
                                                                                                                }
                                                                                                                v396 = new Object[2];
                                                                                                                v400 = Integer.valueOf();
                                                                                                                v396[0] = v400;
                                                                                                                v404 = Long.valueOf();
                                                                                                                v396[1] = v404;
                                                                                                                v408 = InternalUtil.invokeSpread();
                                                                                                                v511 = v408.intValue();
                                                                                                                H9.p = (int)v511;
                                                                                                                v415 = new AtomicBoolean();
                                                                                                                if (v415 != 0) {
                                                                                                                    v513.m256i_i32[0] = 0;
                                                                                                                    if (v415 == 0) {
                                                                                                                        // goto LABEL_494;
                                                                                                                    }
                                                                                                                    super.<init>(v513);
                                                                                                                    H9.e = v415;
                                                                                                                    v511 = ConcurrentHashMap.newKeySet();
                                                                                                                    H9.J = v511;
                                                                                                                    if (((int)(NativeSupport.raw(81410, v538))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v523 = Object.lookup();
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
                                                                                                                        v430 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v430[0] = Long.TYPE;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v430[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v522 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (iI.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (MethodHandleNatives.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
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
                                                                                                                        v450 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v450[0] = Long.TYPE;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v450[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v457 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v539 = MethodHandleNatives.linkMethodHandleConstant();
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
                                                                                                                        v462 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v462[0] = Long.TYPE;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v462[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v469 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v471 = new Class[6];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v471[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v471[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v471[2] = MethodType.class;
                                                                                                                        v471[3] = MethodType.class;
                                                                                                                        if (MethodHandle.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v471[4] = MethodHandle.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v471[5] = MethodType.class;
                                                                                                                        v479 = MethodType.methodType();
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
                                                                                                                        v523.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v505 = new Class[0];
                                                                                                                        v484 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v488 = new Object[6];
                                                                                                                        v488[0] = v523;
                                                                                                                        v488[1] = "Z";
                                                                                                                        v488[2] = v484;
                                                                                                                        v488[3] = v522;
                                                                                                                        v488[4] = v539;
                                                                                                                        v488[5] = v469;
                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v538 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v538 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v494 = NewGlobalRef(v538);
                                                                                                                        v538 = sub_46EF4360ED20(env, 81410, v494);
                                                                                                                    }
                                                                                                                    new Object[0];
                                                                                                                    v499 = InternalUtil.invokeSpread();
                                                                                                                    H9.B = v499;
                                                                                                                }
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)v537) == 255) {
                                                                                                        } else {
                                                                                                            v312 = v537 + 1;
                                                                                                        }
                                                                                                    }
                                                                                                    v519 = v312;
                                                                                                    v523 = v523;
                                                                                                    v512 = v522;
                                                                                                    v521 = v522 + 8;
                                                                                                    v513.m256i_i32[0] = v522 + 8;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.substring == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v203 == 0) {
                                                                                                        // goto LABEL_494;
                                                                                                    }
                                                                                                    v511 = v203.substring(v512);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(81408, v541))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v318 = NativeSupport.newString(stack);
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v541 = v318.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v320 = NewGlobalRef(v541);
                                                                                                        v317 = sub_46EF4360ED20(env, 81408, v320);
                                                                                                    }
                                                                                                    if (self.getBytes == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v511 == 0) {
                                                                                                        // goto LABEL_494;
                                                                                                    }
                                                                                                    v511 = v511.getBytes(v317);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v512 = v524;
                                                                                                    v513.m256i_i64[0] = v511;
                                                                                                    v513.m256i_i32[2] = 0;
                                                                                                    if (v511 == 0) {
                                                                                                        // goto LABEL_494;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[2] >= v511.length) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[2] < 0) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    v323 = GetPrimitiveArrayCritical(v511, 0);
                                                                                                    v513.m256i_i32[0] = *(v323 + v513.m256i_i32[2]);
                                                                                                    ReleasePrimitiveArrayCritical(v511, v323, 2);
                                                                                                    v513.m256i_i64[0] = ((long)v513.m256i_u32[0]) << 56;
                                                                                                    v513.m256i_i64[1] = v511;
                                                                                                    v513.m256i_i32[4] = 1;
                                                                                                    if (v513.m256i_i32[4] >= v511.length) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    v325 = GetPrimitiveArrayCritical(v511, 0);
                                                                                                    v513.m256i_i32[2] = *(v325 + v513.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v511, v325, 2);
                                                                                                    v513.m256i_i64[2] = 2;
                                                                                                    v513.m256i_i64[0] = ((long)v513.m256i_u8[8]) << 48;
                                                                                                    v513.m256i_i64[1] = v511;
                                                                                                    if (v513.m256i_i32[4] >= v511.length) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    v327 = GetPrimitiveArrayCritical(v511, 0);
                                                                                                    v513.m256i_i32[2] = *(v327 + v513.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v511, v327, 2);
                                                                                                    v513.m256i_i64[2] = 3;
                                                                                                    v513.m256i_i64[0] = ((long)v513.m256i_u8[8]) << 40;
                                                                                                    v513.m256i_i64[1] = v511;
                                                                                                    if (v513.m256i_i32[4] >= v511.length) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    v329 = GetPrimitiveArrayCritical(v511, 0);
                                                                                                    v513.m256i_i32[2] = *(v329 + v513.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v511, v329, 2);
                                                                                                    v513.m256i_i64[2] = 4;
                                                                                                    v513.m256i_i64[0] = ((long)v513.m256i_u8[8]) << 32;
                                                                                                    v513.m256i_i64[1] = v511;
                                                                                                    if (v513.m256i_i32[4] >= v511.length) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    v331 = GetPrimitiveArrayCritical(v511, 0);
                                                                                                    v513.m256i_i32[2] = *(v331 + v513.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v511, v331, 2);
                                                                                                    v513.m256i_i64[2] = 5;
                                                                                                    v513.m256i_i64[0] = (int)(v513.m256i_i32[2] << 24);
                                                                                                    v513.m256i_i64[1] = v511;
                                                                                                    if (v513.m256i_i32[4] >= v511.length) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    v333 = GetPrimitiveArrayCritical(v511, 0);
                                                                                                    v513.m256i_i32[2] = *(v333 + v513.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v511, v333, 2);
                                                                                                    v513.m256i_i64[2] = 6;
                                                                                                    v513.m256i_i64[0] = v513.m256i_u8[8] << 16;
                                                                                                    v513.m256i_i64[1] = v511;
                                                                                                    if (v513.m256i_i32[4] >= v511.length) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    if (v513.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    v335 = GetPrimitiveArrayCritical(v511, 0);
                                                                                                    v513.m256i_i32[2] = *(v335 + v513.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v511, v335, 2);
                                                                                                    v513.m256i_i64[2] = 7;
                                                                                                    v513.m256i_i64[0] = (int)(v513.m256i_i16[4] << 8);
                                                                                                    v513.m256i_i64[1] = v511;
                                                                                                    if ((v513.m256i_i32[4] >= v511.length) || (v513.m256i_i32[4] < 0)) {
                                                                                                        // goto LABEL_361;
                                                                                                    }
                                                                                                    v337 = GetPrimitiveArrayCritical(v511, 0);
                                                                                                    v513.m256i_i32[2] = *(v337 + v513.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v511, v337, 2);
                                                                                                    *v513.m256i_i8 = v513.m256i_u8[8] | ((int)v513.m256i_u64[0]);
                                                                                                    *(v513.m256i_u64[1]) = *v513.m256i_i8;
                                                                                                    v513.m256i_i64[0] = v513.m256i_i64[2];
                                                                                                    v513.m256i_i32[2] = 8;
                                                                                                    v513.m256i_i64[1] = new byte[8];
                                                                                                    ++v524;
                                                                                                    if (v513.m256i_i64[1] == 0) {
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
                                                                // goto LABEL_361;
                                                            }
                                                        }
                                                        // goto LABEL_494;
                                                    }
                                                }
                                            }
                                            v512 = v118;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v511 == 0) {
                                                // goto LABEL_494;
                                            }
                                            v511 = v511.charAt(v512);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v188 == 255) {
                                            } else {
                                                v125 = v188 + 1;
                                            }
                                        }
                                        v130 = v201 + 1;
                                        v512 = v130;
                                        v131 = (int)(((int)(v512 >>> 32)) >>> 32);
                                        v513.m256i_i32[2] = v511;
                                        v131 = v511 + v130;
                                        v513.m256i_i64[0] = v131;
                                        if (v511 == 0) {
                                            // goto LABEL_494;
                                        }
                                        v511 = v511.substring(v512);
                                        v92 = v524 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_494:
            // label LABEL_495:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
