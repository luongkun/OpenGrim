package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/yH
public class yH {

    private byte[] x; // [B
    private int W; // I
    private static int Q; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public yH() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42e6a480  ((I)V)
    // lift confidence: low
    public void C(int arg0) {
            long v9;
            long v38;
            long v39;

        v38.m256i_i64[1] = 0x30B700000001;
        v9 = yH.a ^ 0x3B85B5ED467C;
        v38.m256i_i64[0] = v9;
        v38.m256i_i32[4] = 2;
        v38.m256i_i64[2] = new Object[v38.m256i_u32[4]];
        if (v38.m256i_i64[2] != 0) {
            *(v38.m256i_u64[2]) = *(v38.m256i_u64[1]);
            v38.m256i_i64[1] = v38.m256i_i64[3];
            v38.m256i_i64[2] = v38.m256i_i64[3];
            v38.m256i_i64[3] = v38.m256i_i64[2];
            v38.m256i_i64[3] = Integer.valueOf(v38.m256i_u64[3]);
            v39 = 1;
            v38.m256i_i64[3] = v39;
            if (v38.m256i_i64[2] == 0) {
                // goto LABEL_32;
            }
            v38.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v38.m256i_u64[1]) = *v38.m256i_i8;
            v38.m256i_i64[0] = v38.m256i_i64[2];
            *(v38.m256i_u64[2]) = *(v38.m256i_u64[1]);
            v38.m256i_i64[1] = v38.m256i_i64[3];
            v38.m256i_i64[2] = Long.valueOf(v38.m256i_u64[2]);
            v38.m256i_i32[6] = 0;
            v38.m256i_i64[2] = v38.m256i_i64[3];
            v38.m256i_i64[3] = v38.m256i_i64[2];
            v38.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_32;
            }
            self.a(v38);
            v38.m256i_i64[0] = self;
            v38.m256i_i64[1] = self;
            v38.m256i_i32[2] = v38.m256i_i64[1].W;
            *(v38.m256i_u64[1]) = *v38.m256i_i8;
            v38.m256i_i64[0] = v38.m256i_i64[2];
            v38.m256i_i32[6] = 1;
            ++v38.m256i_i32[4];
            if (v38.m256i_i64[1] != 0) {
                // goto LABEL_27;
            }
            // label LABEL_27:
            v38.m256i_i64[1].W = v38.m256i_u32[4];
            v38.m256i_i32[2] = arg0;
            if (self.x != 0) {
                if ((v38.m256i_i32[0] < self.x.length) && (v38.m256i_i32[0] >= 0)) {
                    NativeSupport.setByteArrayRegion(self.x, v38.m256i_u32[0], 1, v38.m256i_i8[8]);
                    return;
                }
                // goto LABEL_33;
            }
            // label LABEL_32:
            // label LABEL_33:
        }
    }

    // native EA: 0x46ef42e6acb0  ((Z)V)
    // lift confidence: medium
    public void i(boolean arg0) {
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v27;
            long v30;
            long v36;
            long v52;
            long v54;
            long v60;
            long v64;
            long v66;
            long v68;
            long v71;

        v71 = yH.a ^ 0x2E0B8F01FA07;
        if (((int)(NativeSupport.raw(2873, v64))) == 0) {
            v68 = Object.lookup();
            return;
            v27 = new Class[3];
            v30 = env;
            NativeSupport.raw(a1, v27, 0, MethodHandles.Lookup.class);
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v36 = MethodType.methodType();
            v68.findStatic();
            v66 = new Class[2];
            v66[0] = Long.TYPE;
            v66[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v68;
            v54[1] = "\u00c5";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 2873, v60);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.intValue();
        v71 = arg0;
        if (v23 == 0) {
            v71 = arg0 != 0;
        }
        if (self != 0) {
            self.C(v71);
        }
    }

    // native EA: 0x46ef42e6b7d0  ((I)V)
    // lift confidence: low
    public void u(int arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v32;
            long v35;
            long v39;
            long v43;
            long v47;
            int v51;
            long v58;
            boolean v62;
            long v65;
            long v68;
            long v73;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v103;
            long v105;
            long v108;
            long v113;
            long v123;
            long v128;
            long v130;
            long v136;
            byte v141;
            long v142;
            long v145;
            Object[] v146 = new Object[5];
            long v147;
            long v148;

        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = yH.a ^ 0x7D5CB44C19C6;
        if (((int)(NativeSupport.raw(2874, v142))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v148 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v148.findStatic();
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
            v80 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v91 = new Object[3];
            v91[0] = v148;
            v91[1] = "\u00c5";
            v91[2] = v89;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v142 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v142 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(a1, 2874, v97);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v145 = v22.intValue();
        v147 = 1;
        v28 = Integer.valueOf(4);
        if (4 == 0) {
            // goto LABEL_101;
        }
        4[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v32 = Long.valueOf(yH.a ^ 0x3B85B5ED467C);
        // [invalid target] yH.a ^ 0x3B85B5ED467C[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (self.a == 0) {
            // goto LABEL_4;
        }
        if (self != 0) {
            self.a(yH.a ^ 0x3B85B5ED467C);
            v148 = v145;
            v145 = 32582;
            if (((int)(NativeSupport.raw(2876, v142))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v103 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v105 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v108 = env;
                NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v105[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v105[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v113 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (yH.class == 0) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v103.findStatic();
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
                v123 = new Class[2];
                v123[0] = Integer.TYPE;
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v123[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v128 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v130 = new Object[3];
                v130[0] = v103;
                v130[1] = aWd;
                v130[2] = v128;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v142 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v142 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v136 = NewGlobalRef(v142);
                v142 = sub_46EF4360ED20(a1, 2876, v136);
            }
            v35 = new Object[2];
            v39 = Integer.valueOf();
            v35[0] = v39;
            v43 = Long.valueOf();
            v35[1] = v43;
            v47 = InternalUtil.invokeSpread();
            v145 = v47.intValue();
            if (((int)v145) >= 0) {
                while (1) {
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                    }
                    if (yH.class == 0) {
                        break;
                    }
                    if (self.x == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                    }
                    if (self.W == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    ++LODWORD(v146[2]);
                    v58 = (int)self;
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v58 = (int)self;
                    }
                    self.W = v58;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (self.x == 0) {
                        // goto LABEL_101;
                    }
                    if ((((int)self) >= self.x.length) || (((int)self) < 0)) {
                        // goto LABEL_102;
                    }
                    v141 = (byte)(arg0 >> v145);
                    NativeSupport.setByteArrayRegion(self.x, (int)self, 1, v141);
                    v145 = v148;
                    if (((int)v148) == 0) {
                        if (0 >= 0xFF) {
                        } else {
                            ++v51;
                        }
                        v145 = v145 - 8;
                        v62 = __CFADD__(v145 - 8, 8);
                        if (!v62) {
                            continue;
                        }
                    }
                    break;
                }
            }
        } else {
            // label LABEL_101:
            // label LABEL_102:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42e6d1e0  ((J)V)
    // lift confidence: low
    public void V(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v28;
            long v32;
            long v36;
            long v39;
            long v42;
            long v46;
            long v49;
            long v53;
            long v57;
            long v61;
            int v65;
            long v72;
            boolean v76;
            long v78;
            long v80;
            long v87;
            long v95;
            long v101;
            long v104;
            long v106;
            long v112;
            long v114;
            long v116;
            long v122;
            long v131;
            long v139;
            long v141;
            long v145;
            long v151;
            long v153;
            long v156;
            long v161;
            long v171;
            long v176;
            long v178;
            long v184;
            long v190;
            byte v191;
            long v194;
            Object[] v195 = new Object[5];
            long v196;
            long v198;

        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = yH.a ^ 0x6E915D005FEF;
        if (((int)(NativeSupport.raw(2879, v190))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v78 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v80 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v80[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v80[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v80[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v78.findStatic();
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
            v95 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v101 = GetStaticObjectField(Long.class);
            v95[0] = v101;
            v95[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v106 = new Object[3];
            v106[0] = v78;
            v106[1] = "\u00c5";
            v106[2] = v104;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v190 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v190 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v112 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 2879, v112);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v194 = v21.intValue();
        if (((int)(NativeSupport.raw(2881, v190))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v114 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v116 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v116[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v116[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v116[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v122 = MethodType.methodType();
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
            v114.findStatic();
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
            v131 = new Class[2];
            v131[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v131[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v141 = new Object[3];
            v141[0] = v114;
            v141[1] = aWd;
            v141[2] = v139;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v190 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v190 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v145 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 2881, v145);
        }
        v24 = new Object[2];
        v28 = Integer.valueOf();
        v24[0] = v28;
        v32 = Long.valueOf();
        v24[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v39 = v36.intValue();
        v196 = 1;
        v42 = Integer.valueOf(v39);
        if ((v36.intValue()) == 0) {
            // goto LABEL_142;
        }
        v36.intValue()[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v46 = Long.valueOf(yH.a ^ 0x3B85B5ED467C);
        // [invalid target] yH.a ^ 0x3B85B5ED467C[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (self.a == 0) {
            // goto LABEL_4;
        }
        if (self != 0) {
            self.a(yH.a ^ 0x3B85B5ED467C);
            v198 = v194;
            v194 = 19152;
            if (((int)(NativeSupport.raw(2882, v190))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v151 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v153 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v156 = env;
                NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v153[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v153[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v161 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (yH.class == 0) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v151.findStatic();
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
                v171 = new Class[2];
                v171[0] = Integer.TYPE;
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v171[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v176 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v178 = new Object[3];
                v178[0] = v151;
                v178[1] = aWd;
                v178[2] = v176;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v190 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v190 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v184 = NewGlobalRef(v190);
                v190 = sub_46EF4360ED20(a1, 2882, v184);
            }
            v49 = new Object[2];
            v53 = Integer.valueOf();
            v49[0] = v53;
            v57 = Long.valueOf();
            v49[1] = v57;
            v61 = InternalUtil.invokeSpread();
            v194 = v61.intValue();
            if (((int)v194) >= 0) {
                while (1) {
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                    }
                    if (yH.class == 0) {
                        break;
                    }
                    if (self.x == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                    }
                    if (self.W == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    ++LODWORD(v195[2]);
                    v72 = (int)self;
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v72 = (int)self;
                    }
                    self.W = v72;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (self.x == 0) {
                        // goto LABEL_142;
                    }
                    if ((((int)self) >= self.x.length) || (((int)self) < 0)) {
                        // goto LABEL_143;
                    }
                    v191 = (byte)(arg0 >> v194);
                    NativeSupport.setByteArrayRegion(self.x, (int)self, 1, v191);
                    v194 = v198;
                    if (((int)v198) != 0) {
                        if (0 >= 0xFF) {
                        } else {
                            ++v65;
                        }
                        v194 = v194 - 8;
                        v76 = __CFADD__(v194 - 8, 8);
                        if (!v76) {
                            continue;
                        }
                    }
                    break;
                }
            }
        } else {
            // label LABEL_142:
            // label LABEL_143:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42e6f500  ((D)V)
    // lift confidence: high
    public void o(double arg0) {
        Object[] stack = new Object[256];
            Object[] v11 = new Object[6];

        v11[0] = arg0;
        if (self != 0) {
            self.V(Double.doubleToRawLongBits(stack[0]));
        }
    }

    // native EA: 0x46ef42e6f670  ((Ljava/lang/String;)V)
    // lift confidence: low
    public void V(String arg0) {
            long v9;
            long v42;
            long v43;
            long v44;

        v43.m256i_i64[1] = 0x336525EB1556;
        v9 = yH.a ^ 0x3B85B5ED467C;
        v43.m256i_i64[0] = yH.a ^ 0x3B85B5ED467C;
        v43.m256i_i64[0] = StandardCharsets.UTF_8;
        if (arg0 == 0) {
            // goto LABEL_45;
        }
        v42 = arg0.getBytes(v43);
        v43.m256i_i64[0] = v42;
        if (v42 == 0) {
            // goto LABEL_45;
        }
        v43.m256i_i32[0] = v42.length;
        if (self == 0) {
            // goto LABEL_45;
        }
        self.u(v43);
        v43.m256i_i64[0] = v42;
        v43.m256i_i32[0] = v42.length;
        v43.m256i_i64[1] = v9;
        *(v43.m256i_u64[1]) = *v43.m256i_i8;
        v43.m256i_i64[0] = v43.m256i_i64[2];
        v43.m256i_i32[4] = 2;
        v43.m256i_i64[2] = new Object[v43.m256i_u32[4]];
        if (v43.m256i_i64[2] == 0) {
            return;
        }
        *(v43.m256i_u64[2]) = *(v43.m256i_u64[1]);
        v43.m256i_i64[1] = v43.m256i_i64[3];
        v43.m256i_i64[2] = v43.m256i_i64[3];
        v43.m256i_i64[3] = v43.m256i_i64[2];
        v43.m256i_i64[3] = Integer.valueOf(v43.m256i_u64[3]);
        v44 = 1;
        v43.m256i_i64[3] = v44;
        if (v43.m256i_i64[2] == 0) {
            // goto LABEL_45;
        }
        v43.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v43.m256i_u64[1]) = *v43.m256i_i8;
        v43.m256i_i64[0] = v43.m256i_i64[2];
        *(v43.m256i_u64[2]) = *(v43.m256i_u64[1]);
        v43.m256i_i64[1] = v43.m256i_i64[3];
        v43.m256i_i64[2] = Long.valueOf(v43.m256i_u64[2]);
        v43.m256i_i32[6] = 0;
        v43.m256i_i64[2] = v43.m256i_i64[3];
        v43.m256i_i64[3] = v43.m256i_i64[2];
        v43.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self != 0) {
            self.a(v43);
            v43.m256i_i32[0] = 0;
            v43.m256i_i64[1] = self;
            v43.m256i_i64[1] = v43.m256i_i64[1].x;
            v43.m256i_i64[2] = self;
            v43.m256i_i32[4] = v43.m256i_i64[2].W;
            v43.m256i_i64[3] = v42;
            v43.m256i_i32[6] = v42.length;
            System.arraycopy(v42);
            v43.m256i_i64[0] = self;
            if (self == 0) {
            }
            v43.m256i_i32[0] = v43.m256i_i64[0].W;
            v43.m256i_i64[1] = v42;
            v43.m256i_i32[2] = v42.length;
            v43.m256i_i32[0] = v43.m256i_i32[2];
            // label LABEL_44:
            self.W = v43.m256i_u32[0];
            return;
            // goto LABEL_44;
        } else {
            // label LABEL_45:
        }
    }

    // native EA: 0x46ef42e70010  (([I)V)
    // lift confidence: low
    public void A(int[] arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v30;
            int v34;
            int v36;
            int v37;
            long v40;
            long v42;
            long v44;
            long v45;
            long v52;
            long v54;
            long v60;
            long v63;
            long v68;
            long v70;
            long v72;
            long v78;
            long v80;
            long v84;
            long v88;
            long v100;
            long v103;
            long v105;
            long v112;
            long v121;
            long v128;
            long v130;
            long v136;
            long v138;
            long v142;
            long v146;
            long v150;
            long v160;
            long v170;
            long v172;
            long v175;
            long v180;
            long v187;
            long v193;
            long v196;
            long v198;
            long v204;
            long v205;
            long v206;
            long v208;
            long v210;
            long v215;
            long v216;
            long v220;
            long v222;
            long v224;
            long v231;
            long v236;
            long v245;
            long v247;
            long v253;
            long v255;
            long v257;
            long v259;
            long v264;
            long v265;
            long v273;
            long v274;
            Object[] v275 = new Object[5];
            long v276;
            byte v277;
            byte v278;
            long v280;
            long v285;
            long v289;
            long v290;

        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = yH.a ^ 0x6233FD6BD57E;
        if (((int)(NativeSupport.raw(2885, v273))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v170 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v172 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v175 = env;
            NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v172[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v172[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v180 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v170.findStatic();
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
            v187 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v193 = GetStaticObjectField(Long.class);
            v187[0] = v193;
            v187[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v196 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v198 = new Object[3];
            v198[0] = v170;
            v198[1] = "\u00c5";
            v198[2] = v196;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v273 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v273 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v204 = NewGlobalRef(v273);
            v273 = sub_46EF4360ED20(a1, 2885, v204);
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
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v274 = v22.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_176;
        }
        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (self.u == 0) {
            // goto LABEL_4;
        }
        if (self == 0) {
            // goto LABEL_176;
        }
        self.u(arg0.length);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        v26 = 2 * arg0.length;
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v276 = 1;
        v30 = Integer.valueOf(v26);
        if ((2 * arg0.length) == 0) {
            // goto LABEL_176;
        }
        2 * arg0.length[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v34 = 2 * arg0.length;
        v34[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (self.a == 0) {
            // goto LABEL_4;
        }
        if (self == 0) {
            // label LABEL_176:
            // label LABEL_177:
            // goto LABEL_4;
        }
        self.a(2 * arg0.length);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v274 = 0;
        v290 = yH.a ^ 0x5AB002881241203F;
        v289 = yH.a ^ 0x6241CFC79A03B1D7;
        while (1) {
            v280 = 0;
            if (((int)v274) >= ((int)arg0.length)) {
                // goto LABEL_4;
            }
            if ((((int)v280) >= arg0.length) || (((int)v280) < 0)) {
                // goto LABEL_258;
            }
            v40 = GetPrimitiveArrayCritical(arg0, 0);
            v274 = *(v40 + (4 * ((int)v280)));
            ReleasePrimitiveArrayCritical(arg0, v40, 2);
            if ((v274 != 0) && (v274 < 0)) {
                break;
            }
            if (((int)(NativeSupport.raw(2890, v273))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_206;
                }
                if (lookup == 0) {
                    // goto LABEL_206;
                }
                v42 = Object.lookup();
                // goto LABEL_206;
                v44 = env;
                if (Class.class == 0) {
                    // goto LABEL_251;
                }
                v45 = NativeSupport.raw(a1, 3, Class.class, 0);
                v44 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_251;
                }
                NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
                v44 = env;
                if (String.class == 0) {
                    // goto LABEL_251;
                }
                NativeSupport.raw(a1, v45, 1, String.class);
                v44 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_251;
                }
                NativeSupport.raw(a1, v45, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_206;
                }
                v52 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                // goto LABEL_206;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_206;
                }
                v54 = env;
                if (self.findStatic == 0) {
                    v205 = NativeSupport.raw(a1);
                    // label LABEL_207:
                    v208 = env;
                    if (IllegalArgumentException.class != 0) {
                        if ((NativeSupport.raw(a1, v205, IllegalArgumentException.class)) != 0) {
                            // goto LABEL_209;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // label LABEL_222:
                    Throw(v205);
                    // goto LABEL_4;
                }
                NativeSupport.raw(a1, "a");
                v285 = v42.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                if (Integer.class == 0) {
                    // goto LABEL_206;
                }
                v60 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v44 = env;
                if (Class.class == 0) {
                    // label LABEL_251:
                    v205 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                }
                v63 = NativeSupport.raw(a1, 2, Class.class, 0);
                v63[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_206;
                }
                v60 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_259:
                    v205 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                }
                v68 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v63[1] = v68;
                if (MethodType.class == 0) {
                    // goto LABEL_206;
                }
                v70 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                v44 = env;
                if (Object.class == 0) {
                    // goto LABEL_251;
                }
                v72 = NativeSupport.raw(a1, 3, Object.class, 0, v63, v52);
                v72[0] = v42;
                v72[1] = aWd;
                v72[2] = v70;
                if (InternalUtil.class == 0) {
                    // goto LABEL_206;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_206;
                }
                v273 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_206;
                }
                v273 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                v78 = NewGlobalRef(v273);
                v273 = sub_46EF4360ED20(a1, 2890, v78);
            }
            v44 = env;
            if (Object.class == 0) {
                // goto LABEL_251;
            }
            v80 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_206;
            }
            if (Integer.class == 0) {
                // goto LABEL_206;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_206;
            }
            v84 = Integer.valueOf();
            v80[0] = v84;
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (Long.class == 0) {
                // goto LABEL_206;
            }
            if (Long.class == 0) {
                // goto LABEL_206;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_206;
            }
            v88 = Long.valueOf();
            v80[1] = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            // label LABEL_206:
            v205 = NativeSupport.exceptionOccurred();
            // goto LABEL_207;
            if (((int)v274) > ((int)6048)) {
                break;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (yH.class == 0) {
                // goto LABEL_4;
            }
            if (self.x == 0) {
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
            if (self.W == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            ++LODWORD(v275[2]);
            v100 = (int)self;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v100 = (int)self;
            }
            self.W = v100;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(2894, v273))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v103 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v105 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v105[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v105[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v105[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v112 = MethodType.methodType();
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
                v285 = v103.findStatic();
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
                v121 = new Class[2];
                v121[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v121[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v128 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v130 = new Object[3];
                v130[0] = v103;
                v130[1] = aWd;
                v130[2] = v128;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v273 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v273 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v136 = NewGlobalRef(v273);
                v273 = sub_46EF4360ED20(a1, 2894, v136);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v138 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v142 = Integer.valueOf();
            v138[0] = v142;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v146 = Long.valueOf();
            v138[1] = v146;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v150 = InternalUtil.invokeSpread();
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
            if (self.x == 0) {
                // goto LABEL_176;
            }
            if ((((int)self) >= self.x.length) || (((int)self) < 0)) {
                // goto LABEL_258;
            }
            v278 = (byte)(((int)v274) >> (SLOBYTE(v150.intValue())));
            NativeSupport.setByteArrayRegion(self.x, (int)self, 1, v278);
            v274 = v274;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (yH.class == 0) {
                // goto LABEL_4;
            }
            if (self.x == 0) {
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
            if (self.W == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            ++LODWORD(v275[3]);
            v160 = (int)self;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v160 = (int)self;
            }
            self.W = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (self.x == 0) {
                // goto LABEL_176;
            }
            if ((((int)self) >= self.x.length) || (((int)self) < 0)) {
                // label LABEL_258:
                // goto LABEL_177;
            }
            v277 = (byte)v274;
            NativeSupport.setByteArrayRegion(self.x, (int)self, 1, v277);
            if (((int)v274) == 0) {
                // goto LABEL_4;
            }
            if (0 >= 0xFF) {
            } else {
                v36 = 0 + 1;
            }
            v37 = v280 + 1;
            v274 = v280 + 1;
            if (arg0 == 0) {
                // goto LABEL_176;
            }
        }
        v255 = env;
        if (IllegalArgumentException.class == 0) {
            v206 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v257 = NativeSupport.raw(a1, IllegalArgumentException.class);
        if (v257 != 0) {
            if (v257 != 0) {
                super.<init>(0);
                Throw(v257);
            } else {
                v264 = env;
                if (NullPointerException.class == 0) {
                    v265 = NativeSupport.raw(a1);
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v265 = NativeSupport.exceptionOccurred();
            // label LABEL_266:
            v259 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_222;
            }
            // goto LABEL_268;
        }
        v206 = NativeSupport.exceptionOccurred();
        v259 = env;
        // label LABEL_268:
        if ((NativeSupport.raw(a1, v206, IllegalArgumentException.class)) == 0) {
            // goto LABEL_222;
        }
        // label LABEL_209:
        if (((int)(NativeSupport.raw(2893, v273))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v222 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v224 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v224[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v224[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v224[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v231 = MethodType.methodType();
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
            v222.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v236 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v236[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v236[1] = Long.TYPE;
            v236[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v245 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v247 = new Object[3];
            v247[0] = v222;
            v247[1] = "\u00c5";
            v247[2] = v245;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v273 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v273 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v253 = NewGlobalRef(v273);
            v273 = sub_46EF4360ED20(a1, 2893, v253);
        }
        v210 = new Object[3];
        v210[0] = v206;
        v215 = Long.valueOf();
        v210[1] = v215;
        v216 = Long.valueOf();
        v210[2] = v216;
        v220 = InternalUtil.invokeSpread();
        if (v220 == 0) {
            // goto LABEL_176;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42e73410  ((Ljava/lang/String;)V)
    // lift confidence: low
    public void M(String arg0) {
            long v8;
            long v10;
            long v12;
            long v13;
            long v15;
            long v19;
            long v22;
            long v23;

        v23 = (int)(((int)(arg0 >>> 32)) >>> 32);
        v23 = arg0 != 0;
        if (self == 0) {
            // goto LABEL_13;
        }
        self.i(v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_15;
        }
        if (self.V == 0) {
            // goto LABEL_15;
        }
        if (self != 0) {
            self.V(arg0);
            return;
        } else {
            // label LABEL_13:
            v12 = env;
            if (NullPointerException.class == 0) {
                v13 = NativeSupport.raw(a1);
                // label LABEL_16:
                v15 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v13, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_18;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v19 = env;
                // goto LABEL_25;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_15:
        v13 = NativeSupport.exceptionOccurred();
        // goto LABEL_16;
        v8 = NativeSupport.exceptionOccurred();
        v10 = env;
        if ((NativeSupport.raw(a1, v8, IllegalArgumentException.class)) == 0) {
            // goto LABEL_28;
        }
        // label LABEL_18:
        v22 = yH.a(v8);
        if (v22 != 0) {
            v19 = env;
            // label LABEL_25:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef42e73780  (([I)V)
    // lift confidence: low
    public void p(int[] arg0) {
            long v8;
            long v10;
            long v12;
            long v13;
            long v15;
            long v19;
            long v22;
            long v23;

        v23 = (int)(((int)(arg0 >>> 32)) >>> 32);
        v23 = arg0 != 0;
        if (self == 0) {
            // goto LABEL_13;
        }
        self.i(v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_15;
        }
        if (self.A == 0) {
            // goto LABEL_15;
        }
        if (self != 0) {
            self.A(arg0);
            return;
        } else {
            // label LABEL_13:
            v12 = env;
            if (NullPointerException.class == 0) {
                v13 = NativeSupport.raw(a1);
                // label LABEL_16:
                v15 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v13, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_18;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v19 = env;
                // goto LABEL_25;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_15:
        v13 = NativeSupport.exceptionOccurred();
        // goto LABEL_16;
        v8 = NativeSupport.exceptionOccurred();
        v10 = env;
        if ((NativeSupport.raw(a1, v8, IllegalArgumentException.class)) == 0) {
            // goto LABEL_28;
        }
        // label LABEL_18:
        v22 = yH.a(v8);
        if (v22 != 0) {
            v19 = env;
            // label LABEL_25:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef42e73af0  ((I)V)
    // lift confidence: low
    public void r(int arg0) {
            long v6;
            long v8;
            long v11;
            long v13;
            long v14;
            long v16;
            long v20;
            long v24;
            long v25;

        v24 = arg0;
        if (arg0 < 0) {
            v6 = env;
            v8 = NativeSupport.raw(a1, IllegalArgumentException.class);
            if (v8 == 0) {
                v11 = NativeSupport.exceptionOccurred();
                if ((v11 instanceof IllegalArgumentException) == 0) {
                    Throw(v11);
                    return;
                }
                // goto LABEL_22;
            }
            if (v8 != 0) {
                super.<init>(0);
                Throw(v11);
            } else {
                v13 = env;
                if (NullPointerException.class == 0) {
                    v14 = NativeSupport.raw(a1);
                    // label LABEL_19:
                    v16 = env;
                    if (IllegalArgumentException.class != 0) {
                        if ((NativeSupport.raw(a1, v14)) != 0) {
                            // label LABEL_22:
                            v24 = yH.a(v14);
                            if (v24 == 0) {
                                // label LABEL_27:
                                return;
                            }
                            v20 = env;
                            // label LABEL_31:
                            NativeSupport.raw(a1);
                            return;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v20 = env;
                    // goto LABEL_31;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v14 = NativeSupport.exceptionOccurred();
            // goto LABEL_19;
        }
        v25 = arg0;
        self.u(v25);
        return;
        // goto LABEL_27;
    }

    // native EA: 0x46ef42e73ea0  (()[B)
    // lift confidence: high
    public byte[] Q() {
            long v12;
            long v13;

        v13 = self.W;
            return v12 = Arrays.copyOf(self.x);
    }

    // native EA: 0x46ef42e740e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void a(Object[] arg0) {
            byte v8;
            byte v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            int v39;
            long v55;
            long v57;
            long v60;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v93;
            long v95;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            byte v111;
            long v114;
            long v115;
            long v118;
            long v121;
            long v125;
            long v127;
            long v132;
            long v133;
            long v138;
            long v140;
            long v143;
            long v144;
            long v146;
            long v148;
            long v153;
            long v154;
            long v158;
            long v161;
            long v163;
            long v170;
            long v175;
            long v184;
            long v186;
            long v192;
            long v197;
            long v200;
            long v206;
            long v209;
            long v214;
            long v215;
            long v216;
            long v217;
            long v219;

        v216 = 0;
        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // goto LABEL_164;
                    }
                    v215 = arg0[0].longValue();
                    v216 = 1;
                    if (arg0 == 0) {
                        // goto LABEL_164;
                    }
                    if ((((int)v216) >= arg0.length) || (((int)v216) < 0)) {
                        // goto LABEL_165;
                    }
                    v215 = arg0[v216];
                    v15 = v215 instanceof Integer;
                    if (v15 == 0) {
                        // goto LABEL_165;
                    }
                    if (v215 == 0) {
                        // label LABEL_164:
                        // label LABEL_165:
                        return;
                    }
                    v215 = v215.intValue();
                    v22 = yH.a ^ v215;
                    if (((int)(NativeSupport.raw(2892, v219))) == 0) {
                        v55 = Object.lookup();
                        return;
                        v57 = new Class[3];
                        v60 = env;
                        NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
                        v57[1] = String.class;
                        v57[2] = MethodType.class;
                        v65 = MethodType.methodType();
                        v55.findStatic();
                        v72 = new Class[2];
                        v78 = GetStaticObjectField(Long.class);
                        v72[0] = v78;
                        v72[1] = Long.TYPE;
                        v81 = MethodType.methodType();
                        v83 = new Object[3];
                        v83[0] = v55;
                        v83[1] = "\u00c5";
                        v83[2] = v81;
                        v219 = InternalUtil.invokeMethodHandle();
                        v219 = InternalUtil.spreadOf();
                        v89 = NewGlobalRef(v219);
                        v219 = sub_46EF4360ED20(a1, 2892, v89);
                    }
                    v24 = new Object[2];
                    v29 = Long.valueOf();
                    v24[0] = v29;
                    v30 = Long.valueOf();
                    v24[1] = v30;
                    v34 = InternalUtil.invokeSpread();
                    v214 = v34.intValue();
                    v215 = v214;
                    if (v214 == 0) {
                        // label LABEL_44:
                        if (self == 0) {
                        }
                        if (self == 0) {
                        }
                        if (self.x != 0) {
                            v216 = 2 * (jni_558(a1));
                            v217 = self.W;
                            v217 = v217 + v215;
                            v216 = NativeSupport.raw(a1, (int)v216, (int)v217);
                            v215 = Arrays.copyOf(self.x);
                            self.x = v215;
                            return;
                        }
                        // goto LABEL_164;
                    }
                    // goto LABEL_35;
                    v91 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_203;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_35:
                    if (yH.class == 0) {
                        // goto LABEL_98;
                    }
                    if (self.W == 0) {
                        // goto LABEL_98;
                    }
                    v214 = self.W;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_98;
                    }
                    v214 = v215 + v214;
                    // goto LABEL_39;
                    v91 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_203;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_39:
                    if (self.x == 0) {
                        // goto LABEL_98;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_98;
                    }
                    if (self.x != 0) {
                        v39 = jni_558(a1);
                        if (((int)v214) <= v39) {
                            return;
                        }
                        // goto LABEL_44;
                    }
                    v91 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_98;
                    // label LABEL_203:
                    v92 = NativeSupport.raw(a1);
                    // label LABEL_99:
                    v95 = env;
                    if (IllegalArgumentException.class != 0) {
                        if ((NativeSupport.raw(a1, v92, IllegalArgumentException.class)) == 0) {
                            v111 = v92 instanceof IllegalArgumentException;
                            // label LABEL_150:
                            if (v111 != 0) {
                                // label LABEL_152:
                                if (((int)(NativeSupport.raw(2897, v219))) == 0) {
                                    v161 = Object.lookup();
                                    return;
                                    v163 = new Class[3];
                                    v163[0] = MethodHandles.Lookup.class;
                                    v163[1] = String.class;
                                    v163[2] = MethodType.class;
                                    v170 = MethodType.methodType();
                                    return;
                                    v161.findStatic();
                                    return;
                                    v175 = new Class[3];
                                    v175[0] = Object.class;
                                    v175[1] = Long.TYPE;
                                    v175[2] = Long.TYPE;
                                    v184 = MethodType.methodType();
                                    v186 = new Object[3];
                                    v186[0] = v161;
                                    v186[1] = "\u00c5";
                                    v186[2] = v184;
                                    v219 = InternalUtil.invokeMethodHandle();
                                    v219 = InternalUtil.spreadOf();
                                    v192 = NewGlobalRef(v219);
                                    v219 = sub_46EF4360ED20(a1, 2897, v192);
                                }
                                v148 = new Object[3];
                                v148[0] = v92;
                                v153 = Long.valueOf();
                                v148[1] = v153;
                                v154 = Long.valueOf();
                                v148[2] = v154;
                                v158 = InternalUtil.invokeSpread();
                                if (v158 != 0) {
                                    Throw();
                                    return;
                                }
                                // goto LABEL_164;
                            }
                            // label LABEL_197:
                            Throw(v92);
                            return;
                        }
                        if (((int)(NativeSupport.raw(2896, v219))) != 0) {
                            // label LABEL_102:
                            v98 = env;
                            v99 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v99[0] = v92;
                            v105 = Long.valueOf();
                            v99[1] = v105;
                            v106 = Long.valueOf();
                            v99[2] = v106;
                            v110 = InternalUtil.invokeSpread();
                            if (v110 != 0) {
                                Throw();
                            } else {
                                v197 = env;
                                if (NullPointerException.class == 0) {
                                    v115 = NativeSupport.raw(a1);
                                    // goto LABEL_148;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_124;
                            // goto LABEL_147;
                        }
                        // label LABEL_124:
                        v115 = NativeSupport.exceptionOccurred();
                        // label LABEL_148:
                        v146 = env;
                        if (IllegalArgumentException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_197;
                        }
                        v111 = NativeSupport.raw(a1, v115, IllegalArgumentException.class);
                        // goto LABEL_150;
                        v98 = env;
                        if (Class.class == 0) {
                            // goto LABEL_147;
                        }
                        v118 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v98 = env;
                        // label LABEL_147:
                        v115 = NativeSupport.raw(a1);
                        // goto LABEL_148;
                        NativeSupport.raw(a1, v118, 2, v121);
                        if (methodType == 0) {
                            // goto LABEL_124;
                        }
                        v125 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_124;
                        }
                        // goto LABEL_124;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_124;
                        }
                        v127 = env;
                        if (self.findStatic == 0) {
                            v115 = NativeSupport.raw(a1);
                            // goto LABEL_148;
                        }
                        v209 = NativeSupport.raw(a1, aBxes);
                        v114.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_124;
                        }
                        v132 = env;
                        v133 = NativeSupport.raw(a1, 3, Class.class, 0, v209, v125);
                        v132 = env;
                        NativeSupport.raw(a1, v133, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_146;
                        }
                        v138 = env;
                        if (Long.TYPE == 0) {
                            v144 = NativeSupport.raw(a1);
                            // goto LABEL_224;
                        }
                        v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v133[1] = v140;
                        v133[2] = Long.TYPE;
                        // label LABEL_146:
                        // label LABEL_224:
                        if ((v144 instanceof IllegalArgumentException) == 0) {
                            Throw(v144);
                            return;
                        }
                        // goto LABEL_152;
                        v132 = env;
                        v200 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
                        v200[0] = v114;
                        v200[1] = "\u00c5";
                        v200[2] = v143;
                        v219 = InternalUtil.invokeMethodHandle();
                        v219 = InternalUtil.spreadOf();
                        v206 = NewGlobalRef(v219);
                        v219 = sub_46EF4360ED20(a1, 2896, v206);
                        // goto LABEL_102;
                        // goto LABEL_146;
                        v144 = NativeSupport.raw(a1);
                        // goto LABEL_224;
                        v93 = NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_197;
                    // label LABEL_98:
                    v92 = NativeSupport.exceptionOccurred();
                    // goto LABEL_99;
                }
            }
        }
    }

    public static void K(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int Z() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int H() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42e76760  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef42e76770  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x77A0;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (yH.c == 0) {
            // goto LABEL_206;
        }
        v158 = yH.c.get(v9);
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
        if (yH.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= yH.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(yH.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(yH.b, v40, 2);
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
        if (yH.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = yH.d.get(v158);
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
            if (((int)(NativeSupport.raw(2898, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 2898, v119);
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
            if (((int)(NativeSupport.raw(2900, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 2900, v125);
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
                        if (((int)(NativeSupport.raw(2907, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x480079002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 2907, v155);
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
            if (yH.class == 0) {
                // goto LABEL_185;
            }
            if (yH.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (yH.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, yH.class, yH.d);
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
        if (yH.c == 0) {
            // goto LABEL_206;
        }
        v158 = yH.c.putIfAbsent(v9);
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

    // native EA: 0x46ef42e78a50  ((IJIIJ)I)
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

    // native EA: 0x46ef42e78b50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = yH.a(v73);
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

    // native EA: 0x46ef42e79750  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yH.class == 0) {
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
        if (((int)(NativeSupport.raw(2899, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 2899, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(2901, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 2901, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(2902, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 2902, v86);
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

    // native EA: 0x46ef42e7a9c0  ((JJ)I)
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
        if (yH.class == 0) {
            // goto LABEL_138;
        }
        if (yH.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yH.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= yH.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (yH.f[0] != 0) {
            // goto LABEL_7;
        }
        if (yH.class == 0) {
            // goto LABEL_138;
        }
        if (yH.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yH.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= yH.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((yH.e[0] != 0) && ((yH.e[0] instanceof String) != 0)) {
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
                        v26 = yH.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (yH.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = yH.e[0].toCharArray();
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
                        if (yH.class == 0) {
                            break;
                        }
                        if (yH.f == 0) {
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
                        if (yH.f == 0) {
                            // goto LABEL_135;
                        }
                        yH.f[(int)v6] = v50;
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

    // native EA: 0x46ef42e7b880  (()V)
    // lift confidence: low
    private static void a() {
            long v28;
            long v30;
            long v32;
            long v34;
            long v35;
            long v37;
            long v38;
            long v40;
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
            long v57;
            long v58;
            long v59;
            long v60;
            long v61;
            long v62;
            long v63;
            long v64;
            long v65;
            Object[] v76 = new Object[3];
            Object[] v78 = new Object[4];
            Object[] v80 = new Object[5];
            Object[] v83 = new Object[5];
            Object[] v86 = new Object[4];
            Object[] v87 = new Object[8];
            Object[] v89 = new Object[8];
            Object[] v91 = new Object[8];

        if (((int)(NativeSupport.raw(2903, v65))) != 0) {
            if (yH.e == 0) {
                // goto LABEL_50;
            }
        } else {
            __rdtsc();
            v28 = NativeSupport.newString(&0x360043006E0002);
            v65 = v28.intern();
            v30 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 2903, v30);
            if (yH.e == 0) {
                // goto LABEL_50;
            }
        }
        yH.e[0] = v65;
        yH.e[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(2904, v64))) != 0) {
            if (yH.f == 0) {
                // goto LABEL_50;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v32 = NativeSupport.newString(stack);
            v64 = v32.intern();
            v34 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 2904, v34);
            if (yH.f == 0) {
                // goto LABEL_50;
            }
        }
        yH.f[1] = v64;
        yH.e[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(2905, v63))) != 0) {
            if (yH.f != 0) {
                // goto LABEL_27;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(stack);
            v63 = v35.intern();
            v37 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 2905, v37);
            if (yH.f != 0) {
                // label LABEL_27:
                yH.f[2] = v63;
                if (((int)(NativeSupport.raw(2906, v62))) != 0) {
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
                    v38 = NativeSupport.newString(stack);
                    v62 = v38.intern();
                    v40 = NewGlobalRef(v62);
                    v62 = sub_46EF4360ED20(env, 2906, v40);
                }
                yH.e[3] = v62;
                if (((int)(NativeSupport.raw(2908, v61))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v41 = NativeSupport.newString(stack);
                    v61 = v41.intern();
                    v43 = NewGlobalRef(v61);
                    v61 = sub_46EF4360ED20(env, 2908, v43);
                }
                yH.e[4] = v61;
                if (((int)(NativeSupport.raw(2909, v60))) != 0) {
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
                    v44 = NativeSupport.newString(stack);
                    v60 = v44.intern();
                    v46 = NewGlobalRef(v60);
                    v60 = sub_46EF4360ED20(env, 2909, v46);
                }
                yH.e[5] = v60;
                if (((int)(NativeSupport.raw(2910, v59))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v59 = v47.intern();
                    v49 = NewGlobalRef(v59);
                    v59 = sub_46EF4360ED20(env, 2910, v49);
                }
                yH.e[6] = v59;
                if (((int)(NativeSupport.raw(2911, v58))) != 0) {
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
                    v50 = NativeSupport.newString(stack);
                    v58 = v50.intern();
                    v52 = NewGlobalRef(v58);
                    v58 = sub_46EF4360ED20(env, 2911, v52);
                }
                yH.e[7] = v58;
                if (((int)(NativeSupport.raw(2912, v57))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v57 = v53.intern();
                    v55 = NewGlobalRef(v57);
                    v57 = sub_46EF4360ED20(env, 2912, v55);
                }
                yH.e[8] = v57;
                return;
            }
        }
        // label LABEL_50:
    }

    // native EA: 0x46ef42e7ca40  ((JJ)Ljava/lang/Class;)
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

        v53 = yH.a(arg0);
        v54 = v53;
        if (yH.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= yH.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((yH.e[0] == 0) || (v15 = yH.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((yH.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (yH.class == 0) {
            // goto LABEL_41;
        }
        if (yH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (yH.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, yH.class, yH.f);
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
        if (yH.class == 0) {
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
        if (yH.class == 0) {
            // goto LABEL_41;
        }
        if (yH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, yH.class, yH.e);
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

    // native EA: 0x46ef42e7d220  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42e7d6a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.a == 0) {
            // goto LABEL_4;
        }
        v30 = yH.a(arg0);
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
                if (yH.class == 0) {
                    // goto LABEL_4;
                }
                if (yH.b == 0) {
                    // goto LABEL_4;
                }
                v30 = yH.b(v30);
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

    // native EA: 0x46ef42e7da80  ((JJ)Ljava/lang/reflect/Field;)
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

        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.a == 0) {
            // goto LABEL_4;
        }
        v150 = yH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yH.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (yH.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= yH.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (yH.e[0] != 0) {
            v16 = yH.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (yH.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (yH.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < yH.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (yH.f[0] != 0) {
                        v150 = yH.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (yH.f[0] != 0) {
                            v150 = yH.f[0].substring(v151);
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
                            if (yH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yH.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = yH.b(v150);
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
                            if (yH.f[0] != 0) {
                                v150 = yH.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (yH.f[0] != 0) {
                                    v150 = yH.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (yH.f[0] != 0) {
                                        v150 = yH.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = yH.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (yH.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = yH.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (yH.e == 0) {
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
                                                if (yH.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                yH.e[(int)v151] = v124;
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
                                                        if (yH.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (yH.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = yH.b(v150);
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
                                            if (yH.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yH.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(2913, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 2913, v94);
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
                                                if (((int)(NativeSupport.raw(2914, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 2914, v148);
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
                                            if (yH.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yH.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = yH.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (yH.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (yH.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = yH.b(&0x13EC8D235C29C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = yH.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (yH.class == 0) {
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
        v108 = yH.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (yH.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = yH.e[0].getKey();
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

    // native EA: 0x46ef42e7fa60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42e801e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.a == 0) {
            // goto LABEL_4;
        }
        v37 = yH.a(arg0);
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
                if (yH.class == 0) {
                    // goto LABEL_4;
                }
                if (yH.b == 0) {
                    // goto LABEL_4;
                }
                v37 = yH.b(v37);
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

    // native EA: 0x46ef42e80640  ((JJ)Ljava/lang/reflect/Method;)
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

        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.a == 0) {
            // goto LABEL_4;
        }
        v315 = yH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yH.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (yH.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= yH.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((yH.e[0] == 0) || (v16 = yH.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = yH.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (yH.e[0] != 0) {
                v315 = yH.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.b == 0) {
            // goto LABEL_4;
        }
        v315 = yH.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (yH.class == 0) {
                    // goto LABEL_4;
                }
                if (yH.b == 0) {
                    // goto LABEL_4;
                }
                v315 = yH.b(v315);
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
        if (yH.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (yH.a == 0) {
                // goto LABEL_4;
            }
            v315 = yH.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(2915, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 2915, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = yH.b(&0x13EC8D235C29C);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (yH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yH.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = yH.b(v315);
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
                        if (yH.e == 0) {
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
                        if (yH.e == 0) {
                            // goto LABEL_289;
                        }
                        yH.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(2916, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 2916, v172);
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
                        if (((int)(NativeSupport.raw(2917, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 2917, v197);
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
                        if (yH.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yH.e[0].getName();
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
                        if (yH.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yH.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(2918, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 2918, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (yH.class == 0) {
                            // goto LABEL_4;
                        }
                        if (yH.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = yH.b(&0x13EC8D235C29C);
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
            if (yH.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42e83b60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 97)) > 7) || (, !(_bittest(&133, (int)(v139 - 97))))) {
            if (((int)v139) != 200) {
                if (yH.class == 0) {
                    // goto LABEL_19;
                }
                if (yH.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (yH.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, yH.class, yH.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (yH.e == 0) {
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
                v139 = NativeSupport.raw(a1, yH.class, yH.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (yH.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, yH.class, yH.a, arg4);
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
                                    if (v139 == 197) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 110) {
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
        if (yH.class == 0) {
            // goto LABEL_19;
        }
        if (yH.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, yH.class, yH.c, arg4);
        v20 = env;
        if (yH.e == 0) {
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
        v139 = NativeSupport.raw(a1, yH.class, yH.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (yH.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, yH.class, yH.a, arg4);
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
                            case 97:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 200:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 99:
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
        if (((int)(NativeSupport.raw(2923, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 2923, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(2924, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 2924, v111);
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
        if (((int)(NativeSupport.raw(3046, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 3046, v114);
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

    // native EA: 0x46ef42e85970  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = yH.a(arg0);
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

    // native EA: 0x46ef42e85ff0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yH.class == 0) {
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
        if (yH.class == 0) {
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
        if (((int)(NativeSupport.raw(2919, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 2919, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(2920, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 2920, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(2921, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 2921, v79);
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
            super.<init>(v86, yH.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42e871a0  (()V)
    // lift confidence: low
    private static void _b1819f40a10ab9f6aeeef7b6ef2d2d24() {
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
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v108;
            int v111;
            long v118;
            long v123;
            long v125;
            long v126;
            long v128;
            long v136;
            long v137;
            long v139;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            int v160;
            int v168;
            int v174;
            int v176;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            long v186;
            int v187;
            long v189;
            int v190;
            int v192;
            int v196;
            long v197;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v205;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v219;
            long v224;
            long v226;
            long v229;
            long v230;
            long v232;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            int v252;
            int v253;
            long v262;
            long v270;
            long v271;
            long v272;
            long v273;
            long v276;
            long v287;
            long v289;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[2];
            Object[] v331 = new Object[4];
            Object[] v333 = new Object[4];
            Object[] v334 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v270 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v270 == 0) {
            // goto LABEL_276;
        }
        v270 = v270.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Wu == 0) {
            // goto LABEL_4;
        }
        v270 = odd.Wu(v270);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.a == 0) {
            // goto LABEL_4;
        }
        yH.a = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = yH.a ^ 0x3F8671983426;
        v270 = (int)(((yH.a ^ 0x3F8671983426) >> 32) >>> 32);
        v270 = 9;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v270 = new Object[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (yH.e == 0) {
            // goto LABEL_4;
        }
        yH.e = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 9;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v270 = new String[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (yH.f == 0) {
            // goto LABEL_4;
        }
        yH.f = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yH.a == 0) {
            // goto LABEL_4;
        }
        yH.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 73;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v272.m256i_i64[0] = v25;
        v272.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v272.m256i_i64[0] == 0) {
            // goto LABEL_276;
        }
        super.<init>(v272.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yH.class == 0) {
            // goto LABEL_4;
        }
        if (yH.d == 0) {
            // goto LABEL_4;
        }
        yH.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v272.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(2926, v291))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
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
            v80 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "\u00c5";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v291 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v291 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 2926, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2928, v297))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v297 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v297);
            v45 = sub_46EF4360ED20(a1, 2928, v104);
        }
        v270 = Cipher.getInstance(v45);
        v271 = (int)(((int)(v270 >>> 32)) >>> 32);
        v271 = 2;
        if (((int)(NativeSupport.raw(2930, v296))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v296 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v296);
            v50 = sub_46EF4360ED20(a1, 2930, v107);
        }
        v272.m256i_i64[0] = v50;
        v272.m256i_i64[0] = SecretKeyFactory.getInstance(v272);
        v272.m256i_i32[2] = 8;
        v54 = new byte[8];
        v272.m256i_i64[1] = v54;
        if (v54 != 0) {
            v272.m256i_i64[2] = v54;
            v272.m256i_i32[6] = 0;
            v56 = HIBYTE(yH.a);
            v273 = (int)(((int)(v56 >>> 32)) >>> 32);
            v273 = (byte)v56;
            if ((v272.m256i_i32[6] >= v54.length) || (v272.m256i_i32[6] < 0)) {
                // label LABEL_264:
                // goto LABEL_277;
            }
            NativeSupport.setByteArrayRegion(v54, v272.m256i_u32[6], 1, v273);
            do {
                v272.m256i_i64[2] = v272.m256i_i64[1];
                v272.m256i_i32[6] = 1;
                v273 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v272.m256i_i64[1] == 0) {
                    // goto LABEL_276;
                }
                v111 = v272.m256i_i64[1].length;
                if ((v272.m256i_i32[6] >= v111) || (v272.m256i_i32[6] < 0)) {
                    // goto LABEL_264;
                }
                NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v326 = *v272.m256i_i8;
                    *v272.m256i_i8 = v326;
                }
                v272.m256i_i32[4] = ++v59;
                v272.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v272.m256i_i64[2] = new DESKeySpec();
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v272.m256i_u64[2]) = *(v272.m256i_u64[1]);
            v272.m256i_i64[1] = v272.m256i_i64[3];
            v272.m256i_i64[2] = v272.m256i_i64[3];
            v272.m256i_i64[3] = v272.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v272.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[0] == 0) {
                // goto LABEL_276;
            }
            v272.m256i_i64[0] = v272.m256i_i64[0].generateSecret(v272.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v118 = new IvParameterSpec();
            v272.m256i_i64[1] = v118;
            if (v118 == 0) {
                // goto LABEL_4;
            }
            v272.m256i_i64[2] = v118;
            v272.m256i_i32[6] = 8;
            v272.m256i_i64[3] = new byte[8];
            if (v272.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v272.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v270 == 0) {
                // label LABEL_276:
                // label LABEL_277:
                // goto LABEL_4;
            }
            v270.init(v271);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v270 = 5;
            v123 = new long[5];
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v270 = 0;
            if (((int)(NativeSupport.raw(2932, v295))) != 0) {
            } else {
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
                v295 = v126.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v128 = NewGlobalRef(v295);
                v125 = sub_46EF4360ED20(a1, 2932, v128);
            }
            v270 = sub_46EF4360F510(a1, v125);
            v271 = 0;
            v272.m256i_i32[0] = 8;
            // label LABEL_137:
            v276 = v270;
            v289 = 8;
            if (v125 == 0) {
                // goto LABEL_276;
            }
            v270 = v125.substring(v271);
            if (((int)(NativeSupport.raw(2934, v294))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v137 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v294 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v294);
                v136 = sub_46EF4360ED20(a1, 2934, v139);
            }
            if (v270 != 0) {
                v270 = v270.getBytes(v136);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v271 = 0;
                v272.m256i_i64[0] = v270;
                v272.m256i_i32[2] = 0;
                if (v270 != 0) {
                    if ((v272.m256i_i32[2] < v270.length) && (v272.m256i_i32[2] >= 0)) {
                        v143 = GetPrimitiveArrayCritical(v270, 0);
                        v272.m256i_i32[0] = *(v143 + v272.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v270, v143, 2);
                        v272.m256i_i64[0] = ((long)v272.m256i_u32[0]) << 56;
                        v272.m256i_i64[1] = v270;
                        v272.m256i_i32[4] = 1;
                        if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                            v145 = GetPrimitiveArrayCritical(v270, 0);
                            v272.m256i_i32[2] = *(v145 + v272.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v270, v145, 2);
                            v272.m256i_i64[2] = 2;
                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 48;
                            v272.m256i_i64[1] = v270;
                            if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                v147 = GetPrimitiveArrayCritical(v270, 0);
                                v272.m256i_i32[2] = *(v147 + v272.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v270, v147, 2);
                                v272.m256i_i64[2] = 3;
                                v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 40;
                                v272.m256i_i64[1] = v270;
                                if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                    v149 = GetPrimitiveArrayCritical(v270, 0);
                                    v272.m256i_i32[2] = *(v149 + v272.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v270, v149, 2);
                                    v272.m256i_i64[2] = 4;
                                    v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 32;
                                    v272.m256i_i64[1] = v270;
                                    if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                        v151 = GetPrimitiveArrayCritical(v270, 0);
                                        v272.m256i_i32[2] = *(v151 + v272.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v270, v151, 2);
                                        v272.m256i_i64[2] = 5;
                                        v272.m256i_i64[0] = (int)(v272.m256i_i32[2] << 24);
                                        v272.m256i_i64[1] = v270;
                                        if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                            v153 = GetPrimitiveArrayCritical(v270, 0);
                                            v272.m256i_i32[2] = *(v153 + v272.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v270, v153, 2);
                                            v272.m256i_i64[2] = 6;
                                            v272.m256i_i64[0] = v272.m256i_u8[8] << 16;
                                            v272.m256i_i64[1] = v270;
                                            if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                                v155 = GetPrimitiveArrayCritical(v270, 0);
                                                v272.m256i_i32[2] = *(v155 + v272.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v270, v155, 2);
                                                v272.m256i_i64[2] = 7;
                                                v272.m256i_i64[0] = (int)(v272.m256i_i16[4] << 8);
                                                v272.m256i_i64[1] = v270;
                                                if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                                    v157 = GetPrimitiveArrayCritical(v270, 0);
                                                    v272.m256i_i32[2] = *(v157 + v272.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v270, v157, 2);
                                                    v272.m256i_i64[0] = v272.m256i_u8[8];
                                                    v272.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                    v272.m256i_i64[0] = v272.m256i_i64[2];
                                                    v272.m256i_i32[2] = 8;
                                                    v159 = new byte[8];
                                                    v272.m256i_i64[1] = v159;
                                                    if (v159 != 0) {
                                                        v160 = 0 + 1;
                                                        while (1) {
                                                            v287 = v289;
                                                            v276 = v276;
                                                            v272.m256i_i64[2] = v159;
                                                            v272.m256i_i32[6] = 0;
                                                            v273 = (int)(SHIBYTE(v272.m256i_i64[1]));
                                                            v174 = jni_558(a1);
                                                            if (v272.m256i_i32[6] >= v174) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v159, v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 1;
                                                            v273 = (int)(SBYTE6(v272.m256i_i64[1]));
                                                            v176 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v176) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 2;
                                                            v273 = (int)(SBYTE5(v272.m256i_i64[1]));
                                                            v178 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v178) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 3;
                                                            v180 = (int)(v272.m256i_i64[1] >>> 32);
                                                            v180 = SBYTE4(v272.m256i_i64[1]);
                                                            v181 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v181) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v180);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 4;
                                                            v183 = v272.m256i_i64[1] >> 24;
                                                            v183 = SBYTE3(v272.m256i_i64[1]);
                                                            v184 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v184) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v183);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 5;
                                                            v186 = v272.m256i_i64[1] >> 16;
                                                            v186 = SBYTE2(v272.m256i_i64[1]);
                                                            v187 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v187) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v186);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 6;
                                                            v189 = v272.m256i_i64[1] >> 8;
                                                            v189 = SBYTE1(v272.m256i_i64[1]);
                                                            v190 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v190) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v189);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 7;
                                                            v273 = (int)(((int)(v272.m256i_i64[1] >>> 32)) >>> 32);
                                                            v273 = (byte)v272.m256i_i64[1];
                                                            v192 = v272.m256i_i64[1].length;
                                                            if ((v272.m256i_i32[6] >= v192) || (v272.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[1] = v270;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v272.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v272.m256i_i64[1] = v272.m256i_i64[1].doFinal(v272.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v272.m256i_i32[4] = 0;
                                                            if (v272.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v196 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[4] >= v196) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[2] = *(v197 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v197, 2);
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u32[2]) << 56;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 1;
                                                            v198 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v198) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v199 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v199, 2);
                                                            v272.m256i_i64[3] = 2;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 48;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v200 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v200) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v201 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v201, 2);
                                                            v272.m256i_i64[3] = 3;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 40;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v202 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v202) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v203 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v203, 2);
                                                            v272.m256i_i64[3] = 4;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 32;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v204 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v204) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v205 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v205, 2);
                                                            v272.m256i_i64[3] = 5;
                                                            v272.m256i_i64[1] = (int)(v272.m256i_i32[4] << 24);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v206 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v206) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v207 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v207, 2);
                                                            v272.m256i_i64[3] = 6;
                                                            v272.m256i_i64[1] = v272.m256i_u8[16] << 16;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v208 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v208) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v209 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v209, 2);
                                                            v272.m256i_i64[3] = 7;
                                                            v272.m256i_i64[1] = (int)(v272.m256i_i16[8] << 8);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v210 = v272.m256i_i64[1].length;
                                                            if ((v272.m256i_i32[6] >= v210) || (v272.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v211 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v211, 2);
                                                            v272.m256i_i64[3] = 255;
                                                            v272.m256i_i64[1] = v272.m256i_u8[16];
                                                            *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                            v272.m256i_i64[0] = v272.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v212 = 0 + 1;
                                                            }
                                                            if (v272.m256i_i32[2] != 0) {
                                                                if (v123 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v271) >= v123.length) || ((v271 & 0x80000000) != 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v123, (int)v271, 1, v272.m256i_i64[0]);
                                                                v270 = v287;
                                                                v271 = v276;
                                                                if (((int)v287) < ((int)v276)) {
                                                                    if (v212 == 255) {
                                                                    } else {
                                                                        v252 = v212 + 1;
                                                                    }
                                                                    v271 = v287;
                                                                    v253 = v287 + 8;
                                                                    v272.m256i_i32[0] = v287 + 8;
                                                                    // goto LABEL_137;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(2936, v293))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v224 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v293 = v224.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v226 = NewGlobalRef(v293);
                                                                    v219 = sub_46EF4360ED20(a1, 2936, v226);
                                                                }
                                                                v270 = sub_46EF4360F510(a1, v219);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v270 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v219) >= v270.length) || ((v219 & 0x80000000) != 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v123, (int)v219, 1, v272.m256i_i64[0]);
                                                                v270 = v287;
                                                                v271 = v276;
                                                                if (((int)v287) >= ((int)v276)) {
                                                                    yH.b = v123;
                                                                    v262 = new ConcurrentHashMap();
                                                                    if (v262 != 0) {
                                                                        if (v262 == 0) {
                                                                            // goto LABEL_276;
                                                                        }
                                                                        super.<init>();
                                                                        yH.c = v262;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v212 == 255) {
                                                                    // goto LABEL_228;
                                                                }
                                                                ++v212;
                                                            }
                                                            // label LABEL_228:
                                                            v287 = 0;
                                                            v276 = v276;
                                                            v271 = v287;
                                                            v168 = v287 + 8;
                                                            v272.m256i_i32[0] = v287 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v125 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v270 = v125.substring(v271);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(2938, v292))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v230 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = v230.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v232 = NewGlobalRef(v292);
                                                                v229 = sub_46EF4360ED20(a1, 2938, v232);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v270 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v270 = v270.getBytes(v229);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v271 = v160;
                                                            v272.m256i_i64[0] = v270;
                                                            v272.m256i_i32[2] = 0;
                                                            if (v270 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            if (v272.m256i_i32[2] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[2] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v235 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[0] = *(v235 + v272.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v270, v235, 2);
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u32[0]) << 56;
                                                            v272.m256i_i64[1] = v270;
                                                            v272.m256i_i32[4] = 1;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v237 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v237 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v237, 2);
                                                            v272.m256i_i64[2] = 2;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 48;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v239 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v239, 2);
                                                            v272.m256i_i64[2] = 3;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 40;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v241 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v241, 2);
                                                            v272.m256i_i64[2] = 4;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 32;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v243 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v243, 2);
                                                            v272.m256i_i64[2] = 5;
                                                            v272.m256i_i64[0] = (int)(v272.m256i_i32[2] << 24);
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v245 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v245 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v245, 2);
                                                            v272.m256i_i64[2] = 6;
                                                            v272.m256i_i64[0] = v272.m256i_u8[8] << 16;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v247 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v247, 2);
                                                            v272.m256i_i64[2] = 7;
                                                            v272.m256i_i64[0] = (int)(v272.m256i_i16[4] << 8);
                                                            v272.m256i_i64[1] = v270;
                                                            if ((v272.m256i_i32[4] >= v270.length) || (v272.m256i_i32[4] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v249 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v249, 2);
                                                            *v272.m256i_i8 = v272.m256i_u8[8] | ((int)v272.m256i_u64[0]);
                                                            *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                            v272.m256i_i64[0] = v272.m256i_i64[2];
                                                            v272.m256i_i32[2] = 8;
                                                            v272.m256i_i64[1] = new byte[8];
                                                            v160 = v160 + 1;
                                                            if (v272.m256i_i64[1] == 0) {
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
                    // goto LABEL_264;
                }
            }
            // goto LABEL_276;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
