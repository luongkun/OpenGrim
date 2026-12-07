package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CP1
public class CP1 {

    private static AY[] F; // [La/AY;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public CP1() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37a76690  ((Ljava/lang/Object;)I)
    // lift confidence: medium
    public static int Y(Object arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            byte v21;
            long v23;
            long v25;
            long v32;
            long v37;
            long v43;
            long v46;
            long v48;
            long v54;
            byte v57;
            long v80;
            long v85;
            long v86;
            long v104;
            long v106;
            long v113;
            long v120;
            long v126;
            long v129;
            long v130;
            long v136;
            long v220;
            long v221;

        if (((int)(NativeSupport.raw(87293, v220))) == 0) {
            v23 = Object.lookup();
            return 0;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v221 = v23.findStatic();
            return 0;
            v37 = new Class[2];
            v43 = GetStaticObjectField(Long.class);
            v37[0] = v43;
            v37[1] = Long.TYPE;
            v46 = MethodType.methodType();
            v48 = new Object[3];
            v48[0] = v23;
            v48[1] = "\u00f3";
            v48[2] = v46;
            v220 = InternalUtil.invokeMethodHandle();
            v220 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(a1, 87293, v54);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            if ((arg0 != 0) && ((arg0 instanceof xC) != 0)) {
                // goto LABEL_50;
            }
            if (((int)(NativeSupport.raw(87297, v220))) == 0) {
                v104 = Object.lookup();
                return 0;
                v106 = new Class[3];
                v106[0] = MethodHandles.Lookup.class;
                v106[1] = String.class;
                v106[2] = MethodType.class;
                v113 = MethodType.methodType();
                return 0;
                v221 = v104.findStatic();
                v120 = new Class[2];
                v126 = GetStaticObjectField(Long.class);
                v120[0] = v126;
                v120[1] = Long.TYPE;
                v129 = MethodType.methodType();
                v130 = new Object[3];
                v130[0] = v104;
                v130[1] = "\u00f3";
                v130[2] = v129;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v136 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 87297, v136);
            }
            v80 = new Object[2];
            v85 = Long.valueOf();
            v80[0] = v85;
            v86 = Long.valueOf();
            v80[1] = v86;
            a3 = InternalUtil.invokeSpread();
        }
        if (a3 == 0) {
            return 0;
        }
        v21 = a3 instanceof xC;
        if ((v19 != 0) || (v21 == 0)) {
            return 0;
        }
        // label LABEL_50:
        v57 = a3 instanceof xC;
        if (v57 == 0) {
            // label LABEL_119:
            // label LABEL_120:
            return 0;
        }
        a3.O();
    }

    // native EA: 0x46ef37a78be0  ((Ljava/lang/Object;I[B)J)
    // lift confidence: high
    public static long s(Object arg0, int arg1, byte[] arg2) {
            long v14;

        v14 = CP1.Y(arg0);
            return v14 = mf.W(v14);
    }

    // native EA: 0x46ef37a78d40  ((Ljava/lang/Object;I[I)J)
    // lift confidence: low
    public static long y(Object arg0, int arg1, int[] arg2) {
            long v12;
            long v26;
            int v28;
            long v29;
            long v30;

        v12 = CP1.a ^ 0x1D7E7DD495B9;
        v28 = (int)(v12 >>> 32);
        v29.m256i_i64[0] = v12;
        v29.m256i_i64[1] = arg2;
        v29.m256i_i64[2] = new Object[2];
        if (v29.m256i_i64[2] != 0) {
            *(v29.m256i_u64[2]) = *(v29.m256i_u64[1]);
            v29.m256i_i64[1] = v29.m256i_i64[3];
            v30 = 1;
            v29.m256i_i64[3] = v30;
            if (v29.m256i_i64[1] != 0) {
                v29.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v29.m256i_u64[1]) = *v29.m256i_i8;
                v29.m256i_i64[0] = v29.m256i_i64[2];
                *(v29.m256i_u64[2]) = *(v29.m256i_u64[1]);
                v29.m256i_i64[1] = v29.m256i_i64[3];
                v29.m256i_i64[2] = Long.valueOf(v29.m256i_u64[2]);
                v29.m256i_i32[6] = 0;
                v29.m256i_i64[2] = v29.m256i_i64[3];
                v29.m256i_i64[3] = v29.m256i_i64[2];
                v29.m256i_i64[1][0] = /*value unresolved*/ null;
                v29.m256i_i64[0] = CP1.Q(v29);
                v26 = CP1.s(arg0);
        }
        }
            return v26 = CP1.s(arg0);
    }

    // native EA: 0x46ef37a79260  ((Ljava/lang/Object;I[F)J)
    // lift confidence: low
    public static long o(Object arg0, int arg1, float[] arg2) {
            long v12;
            long v26;
            int v28;
            long v29;
            long v30;

        v12 = CP1.a ^ 0x5A621EA7D904;
        v28 = (int)(v12 >>> 32);
        v29.m256i_i64[0] = v12;
        v29.m256i_i64[1] = arg2;
        v29.m256i_i64[2] = new Object[2];
        if (v29.m256i_i64[2] != 0) {
            *(v29.m256i_u64[2]) = *(v29.m256i_u64[1]);
            v29.m256i_i64[1] = v29.m256i_i64[3];
            v30 = 1;
            v29.m256i_i64[3] = v30;
            if (v29.m256i_i64[1] != 0) {
                v29.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v29.m256i_u64[1]) = *v29.m256i_i8;
                v29.m256i_i64[0] = v29.m256i_i64[2];
                *(v29.m256i_u64[2]) = *(v29.m256i_u64[1]);
                v29.m256i_i64[1] = v29.m256i_i64[3];
                v29.m256i_i64[2] = Long.valueOf(v29.m256i_u64[2]);
                v29.m256i_i32[6] = 0;
                v29.m256i_i64[2] = v29.m256i_i64[3];
                v29.m256i_i64[3] = v29.m256i_i64[2];
                v29.m256i_i64[1][0] = /*value unresolved*/ null;
                v29.m256i_i64[0] = CP1.h(v29);
                v26 = CP1.s(arg0);
        }
        }
            return v26 = CP1.s(arg0);
    }

    // native EA: 0x46ef37a79620  ((Ljava/lang/Object;ILa/CEb;[I)J)
    // lift confidence: low
    public static long r(Object arg0, int arg1, CEb arg2, int[] arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v29;
            long v30;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v46;
            long v49;
            long v52;
            long v60;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v86;
            long v93;
            long v98;
            long v107;
            long v109;
            long v115;
            int v117;
            long v133;
            long v139;
            long v140;
            long v144;
            long v148;
            long v150;
            long v153;
            long v157;
            long v159;
            long v165;
            long v167;
            long v173;
            long v176;
            long v178;
            long v184;
            long v186;
            long v192;
            long v193;
            long v198;
            long v202;
            long v204;
            long v211;
            long v219;
            long v224;
            long v227;
            long v229;
            long v235;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;

        v13 = CP1.a ^ 0x2B3EB5BEE517;
        v244.m256i_i64[0] = 0x3640C86A70AE;
        if (((int)(NativeSupport.raw(87296, v241))) == 0) {
            v49 = Object.lookup();
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v247 = v49.findStatic();
            return 0L;
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v49;
            v76[1] = "\u00f3";
            v76[2] = v74;
            v241 = InternalUtil.invokeMethodHandle();
            v241 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 87296, v82);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        v29 = env;
        if (CP1.Y == 0) {
            // goto LABEL_206;
        }
        v242 = NativeSupport.raw(a1, CP1.class, CP1.Y, arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v243 = arg1;
        v244.m256i_i64[0] = CP1.a ^ 0x1D7E7DD495B9;
        v244.m256i_i64[1] = arg3;
        v244.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v244.m256i_i64[2] = new Object[v244.m256i_u32[4]];
        if (v244.m256i_i64[2] == 0) {
            // goto LABEL_19;
        }
        *(v244.m256i_u64[2]) = *(v244.m256i_u64[1]);
        v117 = *(v244.m256i_u64[2]);
        v244.m256i_i64[1] = v244.m256i_i64[3];
        v244.m256i_i64[2] = v244.m256i_i64[3];
        v245 = 1;
        v244.m256i_i64[3] = v245;
        if (v244.m256i_i64[1] == 0) {
            // goto LABEL_174;
        }
        *((v117) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        *(v244.m256i_u64[1]) = *v244.m256i_i8;
        v244.m256i_i64[0] = v244.m256i_i64[2];
        *(v244.m256i_u64[2]) = *(v244.m256i_u64[1]);
        v244.m256i_i64[1] = v244.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v29 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_206;
        }
        v244.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v244.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v244.m256i_i32[6] = 0;
        v244.m256i_i64[2] = v244.m256i_i64[3];
        v244.m256i_i64[3] = v244.m256i_i64[2];
        v244.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        v29 = env;
        if (CP1.Q == 0) {
            // goto LABEL_206;
        }
        v244.m256i_i64[0] = NativeSupport.raw(a1, CP1.class, CP1.Q, v244);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v244.m256i_i64[1] = arg0;
        if (G1.class == 0) {
            // goto LABEL_19;
        }
        if (G1.class == 0) {
            // goto LABEL_19;
        }
        v29 = env;
        if (G1.J == 0) {
            // goto LABEL_206;
        }
        v244.m256i_i32[2] = NativeSupport.raw(a1, G1.class, G1.J, v244.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v244.m256i_i64[2] = arg2;
        if (CEb.class == 0) {
            // goto LABEL_19;
        }
        if (self.ordinal == 0) {
            // goto LABEL_19;
        }
        if (v244.m256i_i64[2] != 0) {
            v244.m256i_i32[4] = v244.m256i_i64[2].ordinal();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (mf.class == 0) {
                // goto LABEL_19;
            }
            if (mf.class == 0) {
                // goto LABEL_19;
            }
            v29 = env;
            if (mf.W == 0) {
                // goto LABEL_206;
            }
            v242 = NativeSupport.raw(a1, mf.class, mf.W, v242);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v244.m256i_i64[0] = v13;
            if (((int)(NativeSupport.raw(87299, v241))) != 0) {
                // label LABEL_117:
                v29 = env;
                if (Object.class == 0) {
                    // goto LABEL_206;
                }
                v133 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_19;
                }
                if (Long.class == 0) {
                    // goto LABEL_19;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_19;
                }
                v139 = Long.valueOf();
                v133[0] = v139;
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                v140 = Long.valueOf();
                v133[1] = v140;
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_19;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_19;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_19;
                }
                v144 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_19;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_19;
                }
                v243 = (int)(v144.booleanValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                if (((int)v243) != 0) {
                    return 0L;
                }
                v243 = 5;
                if (AY.class == 0) {
                    // goto LABEL_19;
                }
                v243 = new AY[(int)v243];
                if (v243 == 0) {
                    // goto LABEL_19;
                }
                v244.m256i_i64[0] = 0xF69671ED0FA0D8E2;
                v244.m256i_i64[1] = v13;
                if (((int)(NativeSupport.raw(87301, v241))) != 0) {
                    // goto LABEL_163;
                }
                if (Object.class == 0) {
                    // goto LABEL_19;
                }
                if (lookup == 0) {
                    // goto LABEL_19;
                }
                v148 = Object.lookup();
                // goto LABEL_19;
                v29 = env;
                if (Class.class == 0) {
                    // goto LABEL_206;
                }
                v150 = NativeSupport.raw(a1, 3, Class.class, 0);
                v29 = env;
                // label LABEL_206:
                v30 = NativeSupport.raw(a1);
                // goto LABEL_20;
                NativeSupport.raw(a1, v150, 2, v153);
                if (methodType == 0) {
                    // goto LABEL_19;
                }
                v157 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                // goto LABEL_19;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_19;
                }
                v159 = env;
                NativeSupport.raw(a1, "a");
                v246 = v148.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                if (Void.class == 0) {
                    // goto LABEL_19;
                }
                v165 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v29 = env;
                if (Class.class == 0) {
                    // goto LABEL_206;
                }
                v167 = NativeSupport.raw(a1, 3, Class.class, 0);
                v29 = env;
                if (Object.class == 0) {
                    // goto LABEL_206;
                }
                NativeSupport.raw(a1, v167, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_19;
                }
                v165 = env;
                v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v167[1] = v173;
                v167[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_19;
                }
                v176 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                v29 = env;
                v178 = NativeSupport.raw(a1, 3, Object.class, 0, v167, v157);
                v178[0] = v148;
                v178[1] = "\u00f3";
                v178[2] = v176;
                if (InternalUtil.class == 0) {
                    // goto LABEL_19;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_19;
                }
                v241 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_19;
                }
                v241 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                v184 = NewGlobalRef(v241);
                v241 = sub_46EF4360ED20(a1, 87301, v184);
                // label LABEL_163:
                v29 = env;
                v186 = NativeSupport.raw(a1, 3, Object.class, 0);
                v186[0] = v243;
                v192 = Long.valueOf();
                v186[1] = v192;
                v193 = Long.valueOf();
                v186[2] = v193;
                InternalUtil.invokeSpread();
                v198 = env;
                if (NativeSupport.hasException()) {
                    v30 = NativeSupport.raw(a1);
                    // goto LABEL_20;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return 0L;
                }
                // label LABEL_19:
                v30 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
                // goto LABEL_206;
                // goto LABEL_206;
                // goto LABEL_207;
                // label LABEL_208:
                v30 = NativeSupport.raw(a1);
                // label LABEL_20:
                v33 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v30, Pl.class)) != 0) {
                        v244.m256i_i64[0] = v13;
                        if (((int)(NativeSupport.raw(87303, v241))) == 0) {
                            v84 = Object.lookup();
                            return 0L;
                            v86 = new Class[3];
                            v86[0] = MethodHandles.Lookup.class;
                            v86[1] = String.class;
                            v86[2] = MethodType.class;
                            v93 = MethodType.methodType();
                            return 0L;
                            v84.findStatic();
                            return 0L;
                            v98 = new Class[3];
                            v98[0] = Object.class;
                            v98[1] = Long.TYPE;
                            v98[2] = Long.TYPE;
                            v107 = MethodType.methodType();
                            v109 = new Object[3];
                            v109[0] = v84;
                            v109[1] = "\u00f3";
                            v109[2] = v107;
                            v241 = InternalUtil.invokeMethodHandle();
                            v241 = InternalUtil.spreadOf();
                            v115 = NewGlobalRef(v241);
                            v241 = sub_46EF4360ED20(a1, 87303, v115);
                        }
                        v35 = new Object[3];
                        v35[0] = v30;
                        v40 = Long.valueOf();
                        v35[1] = v40;
                        v41 = Long.valueOf();
                        v35[2] = v41;
                        v45 = InternalUtil.invokeSpread();
                        if (v45 == 0) {
                            return 0L;
                        }
                        v46 = env;
                        // label LABEL_62:
                        NativeSupport.raw(a1);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v46 = env;
                // goto LABEL_62;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v202 = Object.lookup();
            // goto LABEL_19;
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_206;
            }
            v204 = NativeSupport.raw(a1, 3, Class.class, 0);
            v29 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, v204, 0, MethodHandles.Lookup.class);
            v29 = env;
            if (String.class == 0) {
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, v204, 1, String.class);
            v29 = env;
            if (MethodType.class == 0) {
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, v204, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v211 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            // goto LABEL_19;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v159 = env;
            if (self.findStatic == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, "a");
            v202.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (Boolean.class == 0) {
                // goto LABEL_19;
            }
            v165 = env;
            v246 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_206;
            }
            v219 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v165 = env;
            v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v219[0] = v224;
            v219[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v227 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v29 = env;
            if (Object.class == 0) {
                // goto LABEL_206;
            }
            v229 = NativeSupport.raw(a1, 3, Object.class, 0, v219, v211);
            v229[0] = v202;
            v229[1] = "\u00f3";
            v229[2] = v227;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v241 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v241 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v235 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 87299, v235);
            // goto LABEL_117;
        } else {
            // label LABEL_174:
            v165 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_19;
        }
        // label LABEL_207:
        v30 = NativeSupport.raw(a1);
        // goto LABEL_20;
    }

    // native EA: 0x46ef37a7c150  ((Ljava/lang/Object;ILa/CEb;[F)J)
    // lift confidence: low
    public static long M(Object arg0, int arg1, CEb arg2, float[] arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v30;
            long v31;
            long v34;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            long v50;
            long v53;
            long v61;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v86;
            int v88;
            long v104;
            long v105;
            long v111;
            long v112;
            long v116;
            long v119;
            long v121;
            long v128;
            long v136;
            long v148;
            long v150;
            long v156;
            long v158;
            long v162;
            long v167;
            long v168;
            long v173;
            long v180;
            long v182;
            long v187;
            long v188;
            long v193;
            long v195;
            long v198;
            long v199;
            long v202;
            long v207;
            long v208;
            long v212;
            long v213;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v247;
            long v249;
            long v251;
            long v254;
            long v260;
            long v264;
            long v265;
            long v267;
            long v274;
            long v276;
            long v282;
            long v284;
            long v289;
            long v292;
            long v294;
            long v300;
            long v302;
            long v305;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;

        v13 = CP1.a ^ 0x6083F3F0AAB5;
        v314.m256i_i64[0] = 0x3AE1ED5773B1;
        if (((int)(NativeSupport.raw(87300, v311))) == 0) {
            v50 = Object.lookup();
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v61 = MethodType.methodType();
            v317 = v50.findStatic();
            return 0L;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v50;
            v77[1] = "\u00f3";
            v77[2] = v75;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 87300, v83);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        v30 = env;
        if (CP1.Y == 0) {
            // goto LABEL_150;
        }
        v312 = NativeSupport.raw(a1, CP1.class, CP1.Y, arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v313 = arg1;
        v314.m256i_i64[0] = CP1.a ^ 0x5A621EA7D904;
        v314.m256i_i64[1] = arg3;
        v314.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v314.m256i_i64[2] = new Object[v314.m256i_u32[4]];
        if (v314.m256i_i64[2] == 0) {
            // goto LABEL_19;
        }
        *(v314.m256i_u64[2]) = *(v314.m256i_u64[1]);
        v88 = *(v314.m256i_u64[2]);
        v314.m256i_i64[1] = v314.m256i_i64[3];
        v314.m256i_i64[2] = v314.m256i_i64[3];
        v315 = 1;
        v314.m256i_i64[3] = v315;
        if (v314.m256i_i64[1] == 0) {
            // goto LABEL_217;
        }
        *((v88) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        *(v314.m256i_u64[1]) = *v314.m256i_i8;
        v314.m256i_i64[0] = v314.m256i_i64[2];
        *(v314.m256i_u64[2]) = *(v314.m256i_u64[1]);
        v314.m256i_i64[1] = v314.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v30 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_150;
        }
        v314.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v314.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v314.m256i_i32[6] = 0;
        v314.m256i_i64[2] = v314.m256i_i64[3];
        v314.m256i_i64[3] = v314.m256i_i64[2];
        v314.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        v30 = env;
        if (CP1.h == 0) {
            // goto LABEL_150;
        }
        v314.m256i_i64[0] = NativeSupport.raw(a1, CP1.class, CP1.h, v314);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v314.m256i_i64[1] = arg0;
        if (G1.class == 0) {
            // goto LABEL_19;
        }
        if (G1.class == 0) {
            // goto LABEL_19;
        }
        v30 = env;
        if (G1.J == 0) {
            // goto LABEL_150;
        }
        v314.m256i_i32[2] = NativeSupport.raw(a1, G1.class, G1.J, v314.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v314.m256i_i64[2] = arg2;
        if (CEb.class == 0) {
            // goto LABEL_19;
        }
        if (self.ordinal == 0) {
            // goto LABEL_19;
        }
        if (v314.m256i_i64[2] == 0) {
            // label LABEL_217:
            v249 = env;
            if (NullPointerException.class == 0) {
                v31 = NativeSupport.raw(a1);
                // goto LABEL_20;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_19;
        }
        v314.m256i_i32[4] = v314.m256i_i64[2].ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (mf.class == 0) {
            // goto LABEL_19;
        }
        if (mf.class == 0) {
            // goto LABEL_19;
        }
        v30 = env;
        if (mf.W == 0) {
            // label LABEL_150:
            v31 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v312 = NativeSupport.raw(a1, mf.class, mf.W, v312);
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v31 = NativeSupport.exceptionOccurred();
            // label LABEL_20:
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_186;
            }
            if ((NativeSupport.raw(a1, v31, Pl.class)) == 0) {
                // goto LABEL_187;
            }
            // goto LABEL_22;
        }
        if (v25 == 0) {
            return 0L;
        }
        v314.m256i_i64[0] = v13;
        if (((int)(NativeSupport.raw(87304, v311))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_243;
            }
            if (lookup == 0) {
                // goto LABEL_243;
            }
            v264 = Object.lookup();
            // goto LABEL_243;
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_269;
            }
            v267 = NativeSupport.raw(a1, 3, Class.class, 0);
            v104 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v267, 0, MethodHandles.Lookup.class);
            v104 = env;
            if (String.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v267, 1, String.class);
            v104 = env;
            if (MethodType.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v267, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_243;
            }
            v274 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            // goto LABEL_243;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_243;
            }
            v276 = env;
            if (self.findStatic == 0) {
                v265 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, "a");
            v264.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            if (Boolean.class == 0) {
                // goto LABEL_243;
            }
            v282 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_276;
            }
            v316 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_269;
            }
            v284 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // label LABEL_243:
                v265 = NativeSupport.exceptionOccurred();
                // label LABEL_270:
                v302 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                if ((NativeSupport.raw(a1, v265, Pl.class)) == 0) {
                    if ((v265 instanceof Pl) == 0) {
                        // goto LABEL_187;
                    }
                    // goto LABEL_173;
                }
                // label LABEL_22:
                v314.m256i_i64[0] = v13;
                if (((int)(NativeSupport.raw(87305, v311))) != 0) {
                    // goto LABEL_23;
                }
                if (Object.class == 0) {
                    // goto LABEL_65;
                }
                if (lookup == 0) {
                    // goto LABEL_65;
                }
                v85 = Object.lookup();
                // goto LABEL_65;
                v36 = env;
                if (Class.class == 0) {
                    // goto LABEL_170;
                }
                v173 = NativeSupport.raw(a1, 3, Class.class, 0);
                v36 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v173, 0, MethodHandles.Lookup.class);
                v36 = env;
                if (String.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v173, 1, String.class);
                v36 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v173, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_65;
                }
                v180 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                // goto LABEL_65;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_65;
                }
                v182 = env;
                if (self.findStatic == 0) {
                    v86 = NativeSupport.raw(a1);
                    // goto LABEL_171;
                }
                v305 = NativeSupport.raw(a1, "a");
                v85.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                v187 = env;
                v188 = NativeSupport.raw(a1, 3, Class.class, 0, v305, v180, MethodHandles.Lookup.class);
                v187 = env;
                NativeSupport.raw(a1, v188, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_169;
                }
                v193 = env;
                if (Long.TYPE == 0) {
                    v199 = NativeSupport.raw(a1);
                    // goto LABEL_237;
                }
                v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v188[1] = v195;
                v188[2] = Long.TYPE;
                // label LABEL_169:
                // label LABEL_237:
                if ((v199 instanceof Pl) == 0) {
                    v213 = env;
                    // goto LABEL_188;
                }
                // goto LABEL_174;
                v187 = env;
                v254 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
                v254[0] = v85;
                v254[1] = "\u00f3";
                v254[2] = v198;
                v311 = InternalUtil.invokeMethodHandle();
                v311 = InternalUtil.spreadOf();
                v260 = NewGlobalRef(v311);
                v311 = sub_46EF4360ED20(a1, 87305, v260);
                // label LABEL_23:
                v36 = env;
                v37 = NativeSupport.raw(a1, 3, Object.class, 0);
                v37[0] = v199;
                if (Long.class == 0) {
                    // goto LABEL_65;
                }
                if (Long.class == 0) {
                    // goto LABEL_65;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_65;
                }
                v43 = Long.valueOf();
                v37[1] = v43;
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                v44 = Long.valueOf();
                v37[2] = v44;
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_65;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_65;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_65;
                }
                v48 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (v48 != 0) {
                    Throw();
                    // label LABEL_65:
                    v86 = NativeSupport.exceptionOccurred();
                    // goto LABEL_171;
                }
                v251 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_65;
                v86 = NativeSupport.raw(a1);
                // label LABEL_171:
                v34 = env;
                if ((NativeSupport.raw(a1, v86, Pl.class)) != 0) {
                    // label LABEL_173:
                    // label LABEL_174:
                    v314.m256i_i64[0] = v13;
                    if (((int)(NativeSupport.raw(87306, v311))) == 0) {
                        v216 = Object.lookup();
                        return 0L;
                        v218 = new Class[3];
                        v218[0] = MethodHandles.Lookup.class;
                        v218[1] = String.class;
                        v218[2] = MethodType.class;
                        v225 = MethodType.methodType();
                        return 0L;
                        v216.findStatic();
                        return 0L;
                        v230 = new Class[3];
                        v230[0] = Object.class;
                        v230[1] = Long.TYPE;
                        v230[2] = Long.TYPE;
                        v239 = MethodType.methodType();
                        v241 = new Object[3];
                        v241[0] = v216;
                        v241[1] = "\u00f3";
                        v241[2] = v239;
                        v311 = InternalUtil.invokeMethodHandle();
                        v311 = InternalUtil.spreadOf();
                        v247 = NewGlobalRef(v311);
                        v311 = sub_46EF4360ED20(a1, 87306, v247);
                    }
                    v202 = new Object[3];
                    v202[0] = v86;
                    v207 = Long.valueOf();
                    v202[1] = v207;
                    v208 = Long.valueOf();
                    v202[2] = v208;
                    v212 = InternalUtil.invokeSpread();
                    if (v212 == 0) {
                        return 0L;
                    }
                    v213 = env;
                    // label LABEL_188:
                    NativeSupport.raw(a1);
                    return 0L;
                }
                // label LABEL_187:
                v213 = env;
                // goto LABEL_188;
                // label LABEL_186:
                NativeSupport.raw(a1);
                // goto LABEL_187;
                // label LABEL_170:
                v86 = NativeSupport.raw(a1);
                // goto LABEL_171;
                // goto LABEL_169;
                v199 = NativeSupport.raw(a1);
                // goto LABEL_237;
                NativeSupport.exceptionOccurred();
                // label LABEL_226:
                // goto LABEL_187;
            }
            v282 = env;
            if (Long.TYPE == 0) {
                // label LABEL_276:
                v265 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            v289 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v284[0] = v289;
            v284[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_243;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            v104 = env;
            if (Object.class == 0) {
                // label LABEL_269:
                v265 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            v294 = NativeSupport.raw(a1, 3, Object.class, 0, v284, v274);
            v294[0] = v264;
            v294[1] = "\u00f3";
            v294[2] = v292;
            if (InternalUtil.class == 0) {
                // goto LABEL_243;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_243;
            }
            v311 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_243;
            }
            v311 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            v300 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 87304, v300);
        }
        v104 = env;
        if (Object.class == 0) {
            // goto LABEL_269;
        }
        v105 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_243;
        }
        if (Long.class == 0) {
            // goto LABEL_243;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_243;
        }
        v111 = Long.valueOf();
        v105[0] = v111;
        if (NativeSupport.hasException()) {
            // goto LABEL_243;
        }
        v112 = Long.valueOf();
        v105[1] = v112;
        if (NativeSupport.hasException()) {
            // goto LABEL_243;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_243;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_243;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_243;
        }
        v116 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_243;
        }
        if (Boolean.class == 0) {
            // goto LABEL_243;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_243;
        }
        v313 = (int)(v116.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_243;
        }
        v313 = v313 == 0;
        v314.m256i_i64[0] = 0xB9358BA8A3359F62;
        v314.m256i_i64[1] = v13;
        if (((int)(NativeSupport.raw(87307, v311))) == 0) {
            v119 = Object.lookup();
            return 0L;
            v121 = new Class[3];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v128 = MethodType.methodType();
            return 0L;
            v119.findStatic();
            v136 = new Class[3];
            v136[0] = Boolean.TYPE;
            v136[1] = Long.TYPE;
            v136[2] = Long.TYPE;
            v148 = MethodType.methodType();
            v150 = new Object[3];
            v150[0] = v119;
            v150[1] = "\u00f3";
            v150[2] = v148;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 87307, v156);
        }
        v158 = new Object[3];
        v162 = Boolean.valueOf();
        v158[0] = v162;
        v167 = Long.valueOf();
        v158[1] = v167;
        v168 = Long.valueOf();
        v158[2] = v168;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37a7f740  (([Ljava/lang/Object;)[B)
    // lift confidence: low
    private static byte[] Q(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            int v42;
            int v53;
            long v54;
            int v69;
            int v70;
            long v78;
            long v81;
            long v86;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v110;
            long v113;
            long v115;
            long v120;
            long v121;
            long v125;
            long v128;
            long v130;
            long v137;
            long v142;
            long v151;
            long v153;
            long v159;
            long v163;
            long v164;
            long v166;
            long v169;

        if (arg0 == 0) {
            // label LABEL_112:
            // label LABEL_113:
            // goto LABEL_115;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_113;
        }
        if (int[].class == 0) {
            // goto LABEL_115;
        }
        if ((arg0[1] instanceof int[]) == 0) {
            // label LABEL_66:
            // goto LABEL_113;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_66;
        }
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (self.longValue == 0) {
            // goto LABEL_115;
        }
        if (arg0[0] == 0) {
            // goto LABEL_112;
        }
        v164 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (CP1.class == 0) {
            // goto LABEL_115;
        }
        if (CP1.a == 0) {
            // goto LABEL_115;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        v20 = CP1.a ^ v164;
        if (((int)(NativeSupport.raw(87302, v166))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            if (lookup == 0) {
                // goto LABEL_115;
            }
            v169 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            // goto LABEL_115;
            if (Class.class == 0) {
                // goto LABEL_115;
            }
            v78 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_115;
            }
            v78[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            v78[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_115;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            if (self.findStatic == 0) {
                // goto LABEL_115;
            }
            v169 = v169.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            // goto LABEL_115;
            if (Class.class == 0) {
                // goto LABEL_115;
            }
            v90 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_115;
            }
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            v101 = new Object[3];
            v101[0] = v169;
            v101[1] = "\u00f3";
            v101[2] = v99;
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_115;
            }
            v166 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_115;
            }
            v166 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v107 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 87302, v107);
        }
        if (Object.class == 0) {
            // goto LABEL_115;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_115;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_115;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        v164 = 4;
        if (arg0[1] == 0) {
            // goto LABEL_112;
        }
        v164 = v164 * ((int)arg0[1].length);
        if (ByteBuffer.class == 0) {
            // goto LABEL_115;
        }
        if (ByteBuffer.allocate == 0) {
            // goto LABEL_115;
        }
        v164 = ByteBuffer.allocate(v164);
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (ByteOrder.class == 0) {
            // goto LABEL_115;
        }
        if (ByteOrder.LITTLE_ENDIAN == 0) {
            // goto LABEL_115;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (ByteBuffer.class == 0) {
            // goto LABEL_115;
        }
        if (self.order == 0) {
            // goto LABEL_115;
        }
        if (v164 == 0) {
            // goto LABEL_112;
        }
        v164 = v164.order(ByteOrder.LITTLE_ENDIAN);
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        v164 = arg0[1].length;
        if (((int)v164) <= 0) {
            // label LABEL_58:
            // label LABEL_59:
            if (ByteBuffer.class == 0) {
                // goto LABEL_115;
            }
            if (self.array == 0) {
                // goto LABEL_115;
            }
            if (v164 != 0) {
                v163 = v164.array();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                if (0 != 0) {
                    PopLocalFrame(v163);
                }
                return null;
            }
            // goto LABEL_112;
        }
        if (v20 <= 0) {
            v42 = -(v20 != 0);
        }
        // label LABEL_41:
        v164 = 0;
        if (arg0[1] == 0) {
            // goto LABEL_112;
        }
        v53 = arg0[1].length;
        if ((((int)v164) >= v53) || (((int)v164) < 0)) {
            // goto LABEL_3;
        }
        v54 = GetPrimitiveArrayCritical(arg0[1], 0);
        v163 = *(v54 + (4 * ((int)v164)));
        ReleasePrimitiveArrayCritical(arg0[1], v54, 2);
        if (v20 <= 0) {
            // goto LABEL_50;
        }
        while (1) {
            if (v32 != 0) {
                // goto LABEL_59;
            }
            v164 = v163;
            if (ByteBuffer.class == 0) {
                // goto LABEL_97;
            }
            if (self.putInt == 0) {
                // goto LABEL_97;
            }
            if (v164 == 0) {
                break;
            }
            v163 = v164.putInt(v164);
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            // label LABEL_50:
            v69 = 0 + 1;
            if (0 == 0) {
                v70 = 0 + 1;
                if (v70 >= 0x100) {
                    v163 = *((&0) + 1);
        }
                v163 = v69;
                v164 = v164;
                if (v69 >= v164) {
                    // goto LABEL_58;
                }
                // goto LABEL_41;
            }
            v163 = __PAIR64__((int)(v20 >>> 32), v42);
            if (v20 > 0) {
                // goto LABEL_59;
            }
            if (0 <= 0xFE) {
                // goto LABEL_59;
            }
        }
        v109 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_97:
            v110 = NativeSupport.exceptionOccurred();
        } else {
            v110 = NativeSupport.raw(a1);
        }
        v113 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
            // label LABEL_119:
            Throw(v110);
            // goto LABEL_115;
        }
        if (((int)(NativeSupport.raw(87309, v166))) != 0) {
            // goto LABEL_101;
        }
        v128 = Object.lookup();
        v130 = new Class[3];
        v130[0] = MethodHandles.Lookup.class;
        v130[1] = String.class;
        v130[2] = MethodType.class;
        v137 = MethodType.methodType();
        v128.findStatic();
        v142 = new Class[3];
        v142[0] = Object.class;
        v142[1] = Long.TYPE;
        v142[2] = Long.TYPE;
        v151 = MethodType.methodType();
        v153 = new Object[3];
        v153[0] = v128;
        v153[1] = "\u00f3";
        v153[2] = v151;
        v166 = InternalUtil.invokeMethodHandle();
        v166 = InternalUtil.spreadOf();
        v159 = NewGlobalRef(v166);
        v166 = sub_46EF4360ED20(a1, 87309, v159);
        // label LABEL_101:
        v115 = new Object[3];
        v115[0] = v110;
        v120 = Long.valueOf();
        v115[1] = v120;
        v121 = Long.valueOf();
        v115[2] = v121;
        v125 = InternalUtil.invokeSpread();
        if (v125 == 0) {
            // goto LABEL_112;
        }
        Throw();
        // label LABEL_115:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37a81280  (([Ljava/lang/Object;)[B)
    // lift confidence: low
    private static byte[] h(Object[] arg0) {
            byte v13;
            long v20;
            long v29;
            long v34;
            long v35;
            long v39;
            int v40;
            int v42;
            int v45;
            int v50;
            long v51;
            int v57;
            int v69;
            int v70;
            long v74;
            long v76;
            long v79;
            long v84;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v110;
            long v111;
            long v114;
            long v116;
            long v121;
            long v122;
            long v126;
            long v129;
            long v131;
            long v138;
            long v143;
            long v152;
            long v154;
            long v160;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;

        v167 = 1;
        if (arg0 == 0) {
            // label LABEL_115:
            // label LABEL_116:
            // goto LABEL_118;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_116;
        }
        if (float[].class == 0) {
            // goto LABEL_118;
        }
        if ((arg0[1] instanceof float[]) == 0) {
            // label LABEL_60:
            // goto LABEL_116;
        }
        v167 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_60;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (self.longValue == 0) {
            // goto LABEL_118;
        }
        if (arg0[0] == 0) {
            // goto LABEL_115;
        }
        v166 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (CP1.class == 0) {
            // goto LABEL_118;
        }
        if (CP1.a == 0) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v20 = CP1.a ^ v166;
        v165 = (int)(((int)(v20 >>> 32)) >>> 32);
        v165 = 4;
        if (arg0[1] == 0) {
            // goto LABEL_115;
        }
        v166 = arg0[1].length;
        v165 = v165 * v166;
        if (ByteBuffer.class == 0) {
            // goto LABEL_118;
        }
        if (ByteBuffer.allocate == 0) {
            // goto LABEL_118;
        }
        v165 = ByteBuffer.allocate(v165);
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (ByteOrder.class == 0) {
            // goto LABEL_118;
        }
        if (ByteOrder.LITTLE_ENDIAN == 0) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (ByteBuffer.class == 0) {
            // goto LABEL_118;
        }
        if (self.order == 0) {
            // goto LABEL_118;
        }
        if (v165 == 0) {
            // goto LABEL_115;
        }
        v165 = v165.order(&ByteOrder.LITTLE_ENDIAN);
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (((int)(NativeSupport.raw(87308, v168))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            if (lookup == 0) {
                // goto LABEL_118;
            }
            v74 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            // goto LABEL_118;
            if (Class.class == 0) {
                // goto LABEL_118;
            }
            v76 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_118;
            }
            v76[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_118;
            }
            v76[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_118;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (CP1.class == 0) {
                // goto LABEL_118;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            if (self.findStatic == 0) {
                // goto LABEL_118;
            }
            v169 = v74.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            // goto LABEL_118;
            if (Class.class == 0) {
                // goto LABEL_118;
            }
            v90 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_118;
            }
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_118;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            v101 = new Object[3];
            v101[0] = v74;
            v101[1] = "\u00f3";
            v101[2] = v99;
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_118;
            }
            v168 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_118;
            }
            v168 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v107 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(a1, 87308, v107);
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        v29 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_118;
        }
        v34 = Long.valueOf();
        v29[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v35 = Long.valueOf();
        v29[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_118;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v40 = arg0[1].length;
        v166 = v40;
        if (v40 <= 0) {
            // label LABEL_90:
            // label LABEL_91:
            if (ByteBuffer.class == 0) {
                // goto LABEL_118;
            }
            if (self.array == 0) {
                // goto LABEL_118;
            }
            if (v165 != 0) {
                v165 = v165.array();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                if (0 != 0) {
                    PopLocalFrame(v165);
                }
                return null;
            }
            // goto LABEL_115;
        }
        if (v20 < 2) {
            v42 = -(v20 != 1);
        }
        // label LABEL_41:
        v166 = 0;
        if (arg0[1] == 0) {
            // goto LABEL_115;
        }
        v50 = arg0[1].length;
        if ((((int)v166) >= v50) || (((int)v166) < 0)) {
            // goto LABEL_3;
        }
        v51 = GetPrimitiveArrayCritical(arg0[1], 0);
        v165 = *(v51 + (4 * ((int)v166)));
        ReleasePrimitiveArrayCritical(arg0[1], v51, 2, v29);
        if (v20 <= 0) {
            // goto LABEL_50;
        }
        while (1) {
            if (v39 != 0) {
                // goto LABEL_91;
            }
            v166 = v165;
            if (ByteBuffer.class == 0) {
                // goto LABEL_100;
            }
            if (self.putFloat == 0) {
                // goto LABEL_100;
            }
            if (v165 == 0) {
                break;
            }
            v165 = v165.putFloat(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            // label LABEL_50:
            v69 = 0 + 1;
            if (0 == 0) {
                v70 = 0 + 1;
                if ((0 + 1) >= 0x100) {
                    v165 = *((&0) + 1);
        }
                v165 = 0 + 1;
                v166 = v40;
                ++v45;
                if (v69 >= v40) {
                    // goto LABEL_90;
                }
                // goto LABEL_41;
            }
            v165 = __PAIR64__((int)(v20 >>> 32), v42);
            if (v20 > 0) {
                // goto LABEL_90;
            }
            if (0 <= 0xFE) {
                // goto LABEL_91;
            }
            v57 = 0 + 1;
        }
        v110 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_100:
            v111 = NativeSupport.exceptionOccurred();
        } else {
            v111 = NativeSupport.raw(a1);
        }
        v114 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_122;
        }
        if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
            // label LABEL_122:
            Throw(v111);
            // goto LABEL_118;
        }
        if (((int)(NativeSupport.raw(87310, v168))) != 0) {
            // goto LABEL_104;
        }
        v129 = Object.lookup();
        v131 = new Class[3];
        v131[0] = MethodHandles.Lookup.class;
        v131[1] = String.class;
        v131[2] = MethodType.class;
        v138 = MethodType.methodType();
        v129.findStatic();
        v143 = new Class[3];
        v143[0] = Object.class;
        v143[1] = Long.TYPE;
        v143[2] = Long.TYPE;
        v152 = MethodType.methodType();
        v154 = new Object[3];
        v154[0] = v129;
        v154[1] = "\u00f3";
        v154[2] = v152;
        v168 = InternalUtil.invokeMethodHandle();
        v168 = InternalUtil.spreadOf();
        v160 = NewGlobalRef(v168);
        v168 = sub_46EF4360ED20(a1, 87310, v160);
        // label LABEL_104:
        v116 = new Object[3];
        v116[0] = v111;
        v121 = Long.valueOf();
        v116[1] = v121;
        v122 = Long.valueOf();
        v116[2] = v122;
        v126 = InternalUtil.invokeSpread();
        if (v126 == 0) {
            // goto LABEL_115;
        }
        Throw();
        // label LABEL_118:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    public static void W(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] n() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37a82de0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37a82df0  ((JJ)I)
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
        if (CP1.class == 0) {
            // goto LABEL_138;
        }
        if (CP1.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CP1.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CP1.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CP1.c[0] != 0) {
            // goto LABEL_7;
        }
        if (CP1.class == 0) {
            // goto LABEL_138;
        }
        if (CP1.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CP1.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CP1.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CP1.b[0] != 0) && ((CP1.b[0] instanceof String) != 0)) {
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
                    v62 = ((-28) + ((v5 >> 35) & 0x7F)) + ((((-28) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CP1.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CP1.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CP1.b[0].toCharArray();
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
                        if (CP1.class == 0) {
                            break;
                        }
                        if (CP1.c == 0) {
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
                        if (CP1.c == 0) {
                            // goto LABEL_135;
                        }
                        CP1.c[(int)v6] = v50;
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

    // native EA: 0x46ef37a83cb0  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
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
            long v72;
            long v74;
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            Object[] v128 = new Object[3];
            Object[] v130 = new Object[4];
            Object[] v132 = new Object[5];
            Object[] v135 = new Object[8];
            Object[] v138 = new Object[4];
            Object[] v139 = new Object[8];
            Object[] v141 = new Object[8];
            Object[] v143 = new Object[6];
            Object[] v144 = new Object[6];
            Object[] v145 = new Object[11];

        if (((int)(NativeSupport.raw(87311, v100))) != 0) {
            if (CP1.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(&0x3400250008002D);
            v100 = v35.intern();
            v37 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 87311, v37);
            if (CP1.b == 0) {
                // goto LABEL_70;
            }
        }
        CP1.b[0] = v100;
        if (((int)(NativeSupport.raw(87312, v99))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x5100350070006E);
            v99 = v39.intern();
            v41 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 87312, v41);
        }
        CP1.b[1] = v99;
        if (((int)(NativeSupport.raw(87313, v98))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x3F001C00130035);
            v98 = v42.intern();
            v44 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 87313, v44);
        }
        CP1.b[2] = v98;
        CP1.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(87314, v97))) != 0) {
            if (CP1.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v97 = v45.intern();
            v47 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 87314, v47);
            if (CP1.c == 0) {
                // goto LABEL_70;
            }
        }
        CP1.c[3] = v97;
        if (((int)(NativeSupport.raw(87315, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(&0xF002900380014);
            v96 = v48.intern();
            v50 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(env, 87315, v50);
        }
        CP1.b[4] = v96;
        CP1.b[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(87316, v95))) != 0) {
            if (CP1.c != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v95 = v51.intern();
            v53 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 87316, v53);
            if (CP1.c != 0) {
                // label LABEL_36:
                CP1.c[5] = v95;
                if (((int)(NativeSupport.raw(87317, v94))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x600300067002F);
                    v94 = v54.intern();
                    v56 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 87317, v56);
                }
                CP1.b[6] = v94;
                if (((int)(NativeSupport.raw(87318, v93))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x6D005F00550042);
                    v93 = v57.intern();
                    v59 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 87318, v59);
                }
                CP1.b[7] = v93;
                if (((int)(NativeSupport.raw(87319, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v92 = v60.intern();
                    v62 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 87319, v62);
                }
                CP1.b[8] = v92;
                if (((int)(NativeSupport.raw(87320, v91))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v91 = v63.intern();
                    v65 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 87320, v65);
                }
                CP1.b[9] = v91;
                if (((int)(NativeSupport.raw(87321, v90))) != 0) {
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
                    v90 = v66.intern();
                    v68 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 87321, v68);
                }
                CP1.b[10] = v90;
                if (((int)(NativeSupport.raw(87322, v89))) != 0) {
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
                    v89 = v69.intern();
                    v71 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 87322, v71);
                }
                CP1.b[11] = v89;
                if (((int)(NativeSupport.raw(87324, v88))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v88 = v72.intern();
                    v74 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 87324, v74);
                }
                CP1.b[12] = v88;
                if (((int)(NativeSupport.raw(87326, v87))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v87 = v75.intern();
                    v77 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 87326, v77);
                }
                CP1.b[13] = v87;
                if (((int)(NativeSupport.raw(87327, v86))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v86 = v78.intern();
                    v80 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 87327, v80);
                }
                CP1.b[14] = v86;
                if (((int)(NativeSupport.raw(87328, v85))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v85 = v81.intern();
                    v83 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 87328, v83);
                }
                CP1.b[15] = v85;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef37a85860  ((JJ)Ljava/lang/Class;)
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

        v53 = CP1.a(arg0);
        v54 = v53;
        if (CP1.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CP1.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CP1.b[0] == 0) || (v15 = CP1.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CP1.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CP1.class == 0) {
            // goto LABEL_41;
        }
        if (CP1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CP1.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CP1.class, CP1.c);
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
        if (CP1.class == 0) {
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
        if (CP1.class == 0) {
            // goto LABEL_41;
        }
        if (CP1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CP1.class, CP1.b);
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

    // native EA: 0x46ef37a86040  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37a864c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CP1.class == 0) {
            // goto LABEL_4;
        }
        if (CP1.a == 0) {
            // goto LABEL_4;
        }
        v30 = CP1.a(arg0);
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
                if (CP1.class == 0) {
                    // goto LABEL_4;
                }
                if (CP1.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CP1.b(v30);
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

    // native EA: 0x46ef37a868a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CP1.class == 0) {
            // goto LABEL_4;
        }
        if (CP1.a == 0) {
            // goto LABEL_4;
        }
        v150 = CP1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP1.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CP1.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CP1.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CP1.b[0] != 0) {
            v16 = CP1.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CP1.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CP1.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CP1.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CP1.c[0] != 0) {
                        v150 = CP1.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CP1.c[0] != 0) {
                            v150 = CP1.c[0].substring(v151);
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
                            if (CP1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CP1.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CP1.b(v150);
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
                            if (CP1.c[0] != 0) {
                                v150 = CP1.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CP1.c[0] != 0) {
                                    v150 = CP1.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CP1.c[0] != 0) {
                                        v150 = CP1.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CP1.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CP1.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CP1.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CP1.b == 0) {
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
                                                if (CP1.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CP1.b[(int)v151] = v124;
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
                                                        if (CP1.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CP1.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CP1.b(v150);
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
                                            if (CP1.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CP1.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(87323, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 87323, v94);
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
                                                if (((int)(NativeSupport.raw(87325, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 87325, v148);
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
                                            if (CP1.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CP1.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CP1.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CP1.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CP1.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CP1.b(&0x225C9860866A2);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CP1.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CP1.class == 0) {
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
        v108 = CP1.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CP1.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CP1.b[0].getKey();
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

    // native EA: 0x46ef37a888b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37a89030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CP1.class == 0) {
            // goto LABEL_4;
        }
        if (CP1.a == 0) {
            // goto LABEL_4;
        }
        v37 = CP1.a(arg0);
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
                if (CP1.class == 0) {
                    // goto LABEL_4;
                }
                if (CP1.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CP1.b(v37);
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

    // native EA: 0x46ef37a89490  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CP1.class == 0) {
            // goto LABEL_4;
        }
        if (CP1.a == 0) {
            // goto LABEL_4;
        }
        v315 = CP1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP1.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CP1.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CP1.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CP1.b[0] == 0) || (v16 = CP1.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CP1.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CP1.b[0] != 0) {
                v315 = CP1.b[0].getKey();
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
        if (CP1.class == 0) {
            // goto LABEL_4;
        }
        if (CP1.b == 0) {
            // goto LABEL_4;
        }
        v315 = CP1.b(v315);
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
                if (CP1.class == 0) {
                    // goto LABEL_4;
                }
                if (CP1.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CP1.b(v315);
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
        if (CP1.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CP1.a == 0) {
                // goto LABEL_4;
            }
            v315 = CP1.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(87335, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 87335, v105);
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
                v315 = CP1.b(&0x225C9860866A2);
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
                            if (CP1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CP1.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CP1.b(v315);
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
                        if (CP1.b == 0) {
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
                        if (CP1.b == 0) {
                            // goto LABEL_289;
                        }
                        CP1.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(87338, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 87338, v172);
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
                        if (((int)(NativeSupport.raw(87339, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 87339, v197);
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
                        if (CP1.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CP1.b[0].getName();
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
                        if (CP1.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CP1.b[0].getName();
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
                                if (((int)(NativeSupport.raw(87340, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 87340, v223);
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
                        if (CP1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CP1.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CP1.b(&0x225C9860866A2);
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
            if (CP1.class == 0) {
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

    // native EA: 0x46ef37a8c9b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 211)) > 0x26) || (, !(_bittest64(&0x4000000101, (int)(v139 + 45))))) {
            if (((int)v139) != 121) {
                if (CP1.class == 0) {
                    // goto LABEL_19;
                }
                if (CP1.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CP1.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CP1.class, CP1.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CP1.b == 0) {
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
                v139 = NativeSupport.raw(a1, CP1.class, CP1.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CP1.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CP1.class, CP1.a, arg4);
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
                                    if (v139 == 243) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 181) {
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
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        if (CP1.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CP1.class, CP1.c, arg4);
        v20 = env;
        if (CP1.b == 0) {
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
        v139 = NativeSupport.raw(a1, CP1.class, CP1.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CP1.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CP1.class, CP1.a, arg4);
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
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 219:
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
        if (((int)(NativeSupport.raw(87334, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 87334, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(87336, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 87336, v111);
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
        if (((int)(NativeSupport.raw(87337, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 87337, v114);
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

    // native EA: 0x46ef37a8e7d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CP1.a(arg0);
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

    // native EA: 0x46ef37a8ee50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CP1.class == 0) {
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
        if (CP1.class == 0) {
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
        if (((int)(NativeSupport.raw(87329, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x500043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 87329, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(87330, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 87330, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(87331, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 87331, v79);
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
            super.<init>(v86, CP1.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37a90010  (()V)
    // lift confidence: medium
    private static void _b23835546d4c3304637a00aa99284688() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v41;
            long v42;
            long v48;
            long v50;
            long v57;
            long v62;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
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
            v120 = odd.ou(v120);
            CP1.a = v120;
            v13 = CP1.a ^ 0xD18FDFC4416;
            v120 = (int)(((CP1.a ^ 0xD18FDFC4416) >> 32) >>> 32);
            v120 = 16;
            v120 = new Object[(int)v120];
            if (v120 != 0) {
                CP1.b = v120;
                v120 = 16;
                v120 = new String[(int)v120];
                if (v120 != 0) {
                    CP1.c = v120;
                    CP1.a();
                    if (((int)(NativeSupport.raw(87332, v119))) == 0) {
                        v48 = Object.lookup();
                        return;
                        v50 = new Class[3];
                        v50[0] = MethodHandles.Lookup.class;
                        v50[1] = String.class;
                        v50[2] = MethodType.class;
                        v57 = MethodType.methodType();
                        v123 = v48.findStatic();
                        return;
                        v62 = new Class[2];
                        v62[0] = Long.TYPE;
                        v62[1] = Long.TYPE;
                        v70 = MethodType.methodType();
                        v72 = new Object[3];
                        v72[0] = v48;
                        v72[1] = "\u00f3";
                        v72[2] = v70;
                        v119 = InternalUtil.invokeMethodHandle();
                        v119 = InternalUtil.spreadOf();
                        v78 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(env, 87332, v78);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v120 = 5;
                    v120 = new AY[(int)v120];
                    if (v120 != 0) {
                        if (((int)(NativeSupport.raw(87333, v119))) == 0) {
                            v80 = Object.lookup();
                            return;
                            v82 = new Class[3];
                            v82[0] = MethodHandles.Lookup.class;
                            v82[1] = String.class;
                            v82[2] = MethodType.class;
                            v89 = MethodType.methodType();
                            return;
                            v80.findStatic();
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v80;
                            v108[1] = "\u00f3";
                            v108[2] = v106;
                            v119 = InternalUtil.invokeMethodHandle();
                            v119 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v119);
                            v119 = sub_46EF4360ED20(env, 87333, v114);
                        }
                        v36 = new Object[3];
                        v36[0] = v120;
                        v41 = Long.valueOf();
                        v36[1] = v41;
                        v42 = Long.valueOf();
                        v36[2] = v42;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
