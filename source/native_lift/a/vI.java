package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/vI
public class vI {

    public static int x; // I
    public static int u; // I
    public static int L; // I
    public static int s; // I
    public static int o; // I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public vI() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41d30ea0  ((Ljava/util/function/IntBinaryOperator;)V)
    // lift confidence: low
    public static void c(IntBinaryOperator arg0) {
            long v9;
            long v21;
            long v22;
            long v23;
            long v25;
            long v28;
            long v29;
            long v35;
            long v37;
            long v44;
            long v52;
            long v61;
            long v63;
            long v69;
            Object[] v73 = new Object[10];

        v9 = vI.a ^ 0x678E96778833;
        if (arg0 == 0) {
            // goto LABEL_29;
        }
        arg0[0] = /*value unresolved*/ null;
        return;
        v21 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v22 = am.U(arg0);
        v23 = am.U(arg0);
        if ((am.U(arg0)) != 0) {
            v23[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(9444, stack))) == 0) {
                v35 = Object.lookup();
                return;
                v37 = new Class[3];
                v37[0] = MethodHandles.Lookup.class;
                v37[1] = String.class;
                v37[2] = MethodType.class;
                v44 = MethodType.methodType();
                return;
                v35.findStatic();
                v52 = new Class[3];
                v52[0] = Object.class;
                v52[1] = Long.TYPE;
                v52[2] = Long.TYPE;
                v61 = MethodType.methodType();
                v63 = new Object[3];
                v63[0] = v35;
                v63[1] = "\u00c9";
                v63[2] = v61;
                v69 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v25 = new Object[3];
            v25[0] = am.U(arg0);
            v28 = Long.valueOf();
            v25[1] = v28;
            v29 = Long.valueOf();
            v25[2] = v29;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_29:
        }
    }

    // native EA: 0x46ef41d31d00  ((ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;I)I)
    // lift confidence: low
    public static int L(int arg0, MemorySegment arg1, MemorySegment arg2, int arg3) {
            long v13;
            long v18;
            long v24;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v46;
            long v48;
            long v55;
            long v63;
            long v72;
            long v74;
            long v80;
            Object[] v84 = new Object[9];

        v13 = vI.a ^ 0x234FF81552B;
        v18 = Long.valueOf(vI.a ^ 0x50F1C3514279);
        // [invalid target] vI.a ^ 0x50F1C3514279[0] = /*value unresolved*/ null;
        v24 = Integer.valueOf(arg3);
        if (arg3 == 0) {
            // goto LABEL_35;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_35;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_35;
        }
        arg1[0] = /*value unresolved*/ null;
        v30 = Integer.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(9448, stack))) == 0) {
                v46 = Object.lookup();
                return 0;
                v48 = new Class[3];
                v48[0] = MethodHandles.Lookup.class;
                v48[1] = String.class;
                v48[2] = MethodType.class;
                v55 = MethodType.methodType();
                return 0;
                v46.findStatic();
                v63 = new Class[3];
                v63[0] = Object.class;
                v63[1] = Long.TYPE;
                v63[2] = Long.TYPE;
                v72 = MethodType.methodType();
                v74 = new Object[3];
                v74[0] = v46;
                v74[1] = "\u00c9";
                v74[2] = v72;
                v80 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v32 = new Object[3];
            v32[0] = arg0;
            v37 = Long.valueOf();
            v32[1] = v37;
            v38 = Long.valueOf();
            v32[2] = v38;
            v42 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_35:
        }
    }

    // native EA: 0x46ef41d32bb0  ((Ljava/lang/foreign/MemorySegment;)I)
    // lift confidence: low
    public static int P(MemorySegment arg0) {
            int v10;
            long v17;
            long v20;
            long v21;
            long v25;
            long v29;
            long v31;
            long v38;
            long v46;
            long v53;
            long v55;
            long v61;
            long v64;
            long v65;
            long v66;

        v65.m256i_i64[0] = vI.a;
        v65.m256i_i64[2] = 0x6FD600000002;
        v65.m256i_i64[0] = 0x111AA4894C03;
        v65.m256i_i64[1] = arg0;
        v65.m256i_i64[2] = new Object[v65.m256i_u32[4]];
        if (v65.m256i_i64[2] != 0) {
            *(v65.m256i_u64[2]) = *(v65.m256i_u64[1]);
            v10 = *(v65.m256i_u64[2]);
            v65.m256i_i64[1] = v65.m256i_i64[3];
            v65.m256i_i64[2] = v65.m256i_i64[3];
            v66 = 1;
            v65.m256i_i64[3] = v66;
            if (v65.m256i_i64[1] != 0) {
                *((v10) + 1)[0] = /*value unresolved*/ null;
                *(v65.m256i_u64[1]) = *v65.m256i_i8;
                v65.m256i_i64[0] = v65.m256i_i64[2];
                *(v65.m256i_u64[2]) = *(v65.m256i_u64[1]);
                v65.m256i_i64[1] = v65.m256i_i64[3];
                v65.m256i_i64[2] = Long.valueOf(v65.m256i_u64[2]);
                v65.m256i_i32[6] = 0;
                v65.m256i_i64[2] = v65.m256i_i64[3];
                v65.m256i_i64[3] = v65.m256i_i64[2];
                v65.m256i_i64[1][0] = /*value unresolved*/ null;
                v65.m256i_i64[1] = 0xAD9969D09A126621;
                v65.m256i_i64[2] = v65.m256i_i64[0] ^ 0x7ECC65DCA956;
                if (((int)(NativeSupport.raw(9447, v64))) == 0) {
                    v29 = Object.lookup();
                    return 0;
                    v31 = new Class[3];
                    v31[0] = MethodHandles.Lookup.class;
                    v31[1] = String.class;
                    v31[2] = MethodType.class;
                    v38 = MethodType.methodType();
                    return 0;
                    v29.findStatic();
                    v46 = new Class[3];
                    v46[0] = Object.class;
                    v46[1] = Long.TYPE;
                    v46[2] = Long.TYPE;
                    v53 = MethodType.methodType();
                    v55 = new Object[3];
                    v55[0] = v29;
                    v55[1] = "\u00c9";
                    v55[2] = v53;
                    v64 = InternalUtil.invokeMethodHandle();
                    v64 = InternalUtil.spreadOf();
                    v61 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 9447, v61);
                }
                v17 = new Object[3];
                v17[0] = v65.m256i_i64[0];
                v20 = Long.valueOf();
                v17[1] = v20;
                v21 = Long.valueOf();
                v17[2] = v21;
                v25 = InternalUtil.invokeSpread();
                v65.m256i_i32[0] = v25.intValue();
        }
        }
    }

    // native EA: 0x46ef41d33780  ((Ljava/lang/foreign/MemorySegment;)I)
    // lift confidence: low
    public static int D(MemorySegment arg0) {
            long v9;
            long v15;
            long v19;
            long v22;
            long v23;
            long v27;
            long v31;
            long v33;
            long v40;
            long v48;
            long v57;
            long v59;
            long v65;
            long v68;

        v9 = vI.a ^ 0x434672C00DE2;
        v15 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(9451, v68))) == 0) {
                v31 = Object.lookup();
                return 0;
                v33 = new Class[3];
                v33[0] = MethodHandles.Lookup.class;
                v33[1] = String.class;
                v33[2] = MethodType.class;
                v40 = MethodType.methodType();
                return 0;
                v31.findStatic();
                v48 = new Class[3];
                v48[0] = Object.class;
                v48[1] = Long.TYPE;
                v48[2] = Long.TYPE;
                v57 = MethodType.methodType();
                v59 = new Object[3];
                v59[0] = v31;
                v59[1] = "\u00c9";
                v59[2] = v57;
                v68 = InternalUtil.invokeMethodHandle();
                v68 = InternalUtil.spreadOf();
                v65 = NewGlobalRef(v68);
                v68 = sub_46EF4360ED20(env, 9451, v65);
            }
            v19 = new Object[3];
            v19[0] = arg0;
            v22 = Long.valueOf();
            v19[1] = v22;
            v23 = Long.valueOf();
            v19[2] = v23;
            v27 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef41d34370  ((Ljava/lang/foreign/MemorySegment;)I)
    // lift confidence: low
    public static int n(MemorySegment arg0) {
            int v10;
            long v17;
            long v20;
            long v21;
            long v25;
            long v29;
            long v31;
            long v38;
            long v46;
            long v53;
            long v55;
            long v61;
            long v64;
            long v65;
            long v66;

        v65.m256i_i64[0] = vI.a;
        v65.m256i_i64[2] = 0xAB100000002;
        v65.m256i_i64[0] = 0x6114813306A;
        v65.m256i_i64[1] = arg0;
        v65.m256i_i64[2] = new Object[v65.m256i_u32[4]];
        if (v65.m256i_i64[2] != 0) {
            *(v65.m256i_u64[2]) = *(v65.m256i_u64[1]);
            v10 = *(v65.m256i_u64[2]);
            v65.m256i_i64[1] = v65.m256i_i64[3];
            v65.m256i_i64[2] = v65.m256i_i64[3];
            v66 = 1;
            v65.m256i_i64[3] = v66;
            if (v65.m256i_i64[1] != 0) {
                *((v10) + 1)[0] = /*value unresolved*/ null;
                *(v65.m256i_u64[1]) = *v65.m256i_i8;
                v65.m256i_i64[0] = v65.m256i_i64[2];
                *(v65.m256i_u64[2]) = *(v65.m256i_u64[1]);
                v65.m256i_i64[1] = v65.m256i_i64[3];
                v65.m256i_i64[2] = Long.valueOf(v65.m256i_u64[2]);
                v65.m256i_i32[6] = 0;
                v65.m256i_i64[2] = v65.m256i_i64[3];
                v65.m256i_i64[3] = v65.m256i_i64[2];
                v65.m256i_i64[1][0] = /*value unresolved*/ null;
                v65.m256i_i64[1] = 0x2074E1DFD510CC55;
                v65.m256i_i64[2] = v65.m256i_i64[0] ^ 0xCA0A63424BB;
                if (((int)(NativeSupport.raw(9450, v64))) == 0) {
                    v29 = Object.lookup();
                    return 0;
                    v31 = new Class[3];
                    v31[0] = MethodHandles.Lookup.class;
                    v31[1] = String.class;
                    v31[2] = MethodType.class;
                    v38 = MethodType.methodType();
                    return 0;
                    v29.findStatic();
                    v46 = new Class[3];
                    v46[0] = Object.class;
                    v46[1] = Long.TYPE;
                    v46[2] = Long.TYPE;
                    v53 = MethodType.methodType();
                    v55 = new Object[3];
                    v55[0] = v29;
                    v55[1] = "\u00c9";
                    v55[2] = v53;
                    v64 = InternalUtil.invokeMethodHandle();
                    v64 = InternalUtil.spreadOf();
                    v61 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 9450, v61);
                }
                v17 = new Object[3];
                v17[0] = v65.m256i_i64[0];
                v20 = Long.valueOf();
                v17[1] = v20;
                v21 = Long.valueOf();
                v17[2] = v21;
                v25 = InternalUtil.invokeSpread();
                v65.m256i_i32[0] = v25.intValue();
        }
        }
    }

    // native EA: 0x46ef41d34f40  ((ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;I)I)
    // lift confidence: low
    public static int t(int arg0, MemorySegment arg1, MemorySegment arg2, int arg3) {
            long v13;
            long v19;
            long v25;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v48;
            long v50;
            long v57;
            long v65;
            long v74;
            long v76;
            long v82;
            long v86;
            Object[] v87 = new Object[9];

        v13 = vI.a ^ 0x63A16AA15DB9;
        v86 = 4;
        v19 = Integer.valueOf(arg3);
        if (arg3 == 0) {
            // goto LABEL_37;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_37;
        }
        arg2[0] = /*value unresolved*/ null;
        v25 = Long.valueOf(vI.a ^ 0x14171BD611AE);
        // [invalid target] vI.a ^ 0x14171BD611AE[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_37;
        }
        arg1[0] = /*value unresolved*/ null;
        v32 = Integer.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(9454, stack))) == 0) {
                v48 = Object.lookup();
                return 0;
                v50 = new Class[3];
                v50[0] = MethodHandles.Lookup.class;
                v50[1] = String.class;
                v50[2] = MethodType.class;
                v57 = MethodType.methodType();
                return 0;
                v48.findStatic();
                v65 = new Class[3];
                v65[0] = Object.class;
                v65[1] = Long.TYPE;
                v65[2] = Long.TYPE;
                v74 = MethodType.methodType();
                v76 = new Object[3];
                v76[0] = v48;
                v76[1] = "\u00c9";
                v76[2] = v74;
                v82 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v34 = new Object[3];
            v34[0] = arg0;
            v39 = Long.valueOf();
            v34[1] = v39;
            v40 = Long.valueOf();
            v34[2] = v40;
            v44 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_37:
        }
    }

    // native EA: 0x46ef41d35e10  ((Ljava/lang/foreign/MemorySegment;)I)
    // lift confidence: low
    public static int h(MemorySegment arg0) {
            int v10;
            long v17;
            long v20;
            long v21;
            long v25;
            long v29;
            long v31;
            long v38;
            long v46;
            long v53;
            long v55;
            long v61;
            long v64;
            long v65;
            long v66;

        v65.m256i_i64[0] = vI.a;
        v65.m256i_i64[2] = 0x42A00000002;
        v65.m256i_i64[0] = 0x49D49D98BEA8;
        v65.m256i_i64[1] = arg0;
        v65.m256i_i64[2] = new Object[v65.m256i_u32[4]];
        if (v65.m256i_i64[2] != 0) {
            *(v65.m256i_u64[2]) = *(v65.m256i_u64[1]);
            v10 = *(v65.m256i_u64[2]);
            v65.m256i_i64[1] = v65.m256i_i64[3];
            v65.m256i_i64[2] = v65.m256i_i64[3];
            v66 = 1;
            v65.m256i_i64[3] = v66;
            if (v65.m256i_i64[1] != 0) {
                *((v10) + 1)[0] = /*value unresolved*/ null;
                *(v65.m256i_u64[1]) = *v65.m256i_i8;
                v65.m256i_i64[0] = v65.m256i_i64[2];
                *(v65.m256i_u64[2]) = *(v65.m256i_u64[1]);
                v65.m256i_i64[1] = v65.m256i_i64[3];
                v65.m256i_i64[2] = Long.valueOf(v65.m256i_u64[2]);
                v65.m256i_i32[6] = 0;
                v65.m256i_i64[2] = v65.m256i_i64[3];
                v65.m256i_i64[3] = v65.m256i_i64[2];
                v65.m256i_i64[1][0] = /*value unresolved*/ null;
                v65.m256i_i64[1] = 0xD0B1F3754043DCB2;
                v65.m256i_i64[2] = v65.m256i_i64[0] ^ 0x4DFEBC8CD47E;
                if (((int)(NativeSupport.raw(9453, v64))) == 0) {
                    v29 = Object.lookup();
                    return 0;
                    v31 = new Class[3];
                    v31[0] = MethodHandles.Lookup.class;
                    v31[1] = String.class;
                    v31[2] = MethodType.class;
                    v38 = MethodType.methodType();
                    return 0;
                    v29.findStatic();
                    v46 = new Class[3];
                    v46[0] = Object.class;
                    v46[1] = Long.TYPE;
                    v46[2] = Long.TYPE;
                    v53 = MethodType.methodType();
                    v55 = new Object[3];
                    v55[0] = v29;
                    v55[1] = "\u00c9";
                    v55[2] = v53;
                    v64 = InternalUtil.invokeMethodHandle();
                    v64 = InternalUtil.spreadOf();
                    v61 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 9453, v61);
                }
                v17 = new Object[3];
                v17[0] = v65.m256i_i64[0];
                v20 = Long.valueOf();
                v17[1] = v20;
                v21 = Long.valueOf();
                v17[2] = v21;
                v25 = InternalUtil.invokeSpread();
                v65.m256i_i32[0] = v25.intValue();
        }
        }
    }

    // native EA: 0x46ef41d369e0  ((ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;I)I)
    // lift confidence: low
    public static int y(int arg0, MemorySegment arg1, MemorySegment arg2, int arg3) {
            long v19;
            long v25;
            long v30;
            long v32;
            long v35;
            long v36;
            long v40;
            long v44;
            long v46;
            long v53;
            long v61;
            long v68;
            long v70;
            long v76;
            long v80;
            Object[] v81 = new Object[10];

        v80 = 4;
        v19 = Integer.valueOf(arg3);
        if (arg3 == 0) {
            // goto LABEL_34;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_34;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_34;
        }
        arg1[0] = /*value unresolved*/ null;
        v25 = Integer.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            v30 = Long.valueOf(0x2EA677708BAF);
            0x2EA677708BAF[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(9455, stack))) == 0) {
                v44 = Object.lookup();
                return 0;
                v46 = new Class[3];
                v46[0] = MethodHandles.Lookup.class;
                v46[1] = String.class;
                v46[2] = MethodType.class;
                v53 = MethodType.methodType();
                return 0;
                v44.findStatic();
                v61 = new Class[3];
                v61[0] = Object.class;
                v61[1] = Long.TYPE;
                v61[2] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v44;
                v70[1] = "\u00c9";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v32 = new Object[3];
            v32[0] = 0x2EA677708BAF;
            v35 = Long.valueOf();
            v32[1] = v35;
            v36 = Long.valueOf();
            v32[2] = v36;
            v40 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_34:
        }
    }

    // native EA: 0x46ef41d37800  ((ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;I)I)
    // lift confidence: low
    public static int n(int arg0, MemorySegment arg1, MemorySegment arg2, int arg3) {
            long v13;
            long v19;
            long v27;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v48;
            long v50;
            long v57;
            long v65;
            long v74;
            long v76;
            long v82;
            long v86;
            Object[] v87 = new Object[9];

        v13 = vI.a ^ 0x4852552A446D;
        v86 = 4;
        v19 = Integer.valueOf(arg3);
        if (arg3 == 0) {
            // goto LABEL_37;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_37;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_37;
        }
        arg1[0] = /*value unresolved*/ null;
        v27 = Long.valueOf(vI.a ^ 0x61DFE5301319);
        // [invalid target] vI.a ^ 0x61DFE5301319[0] = /*value unresolved*/ null;
        v32 = Integer.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(9456, stack))) == 0) {
                v48 = Object.lookup();
                return 0;
                v50 = new Class[3];
                v50[0] = MethodHandles.Lookup.class;
                v50[1] = String.class;
                v50[2] = MethodType.class;
                v57 = MethodType.methodType();
                return 0;
                v48.findStatic();
                v65 = new Class[3];
                v65[0] = Object.class;
                v65[1] = Long.TYPE;
                v65[2] = Long.TYPE;
                v74 = MethodType.methodType();
                v76 = new Object[3];
                v76[0] = v48;
                v76[1] = "\u00c9";
                v76[2] = v74;
                v82 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v34 = new Object[3];
            v34[0] = arg0;
            v39 = Long.valueOf();
            v34[1] = v39;
            v40 = Long.valueOf();
            v34[2] = v40;
            v44 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_37:
        }
    }

    // native EA: 0x46ef41d386d0  ((ILjava/lang/foreign/MemorySegment;)I)
    // lift confidence: low
    public static int f(int arg0, MemorySegment arg1) {
            long v11;
            long v16;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v39;
            long v41;
            long v48;
            long v56;
            long v65;
            long v67;
            long v73;
            Object[] v77 = new Object[9];

        v11 = vI.a ^ 0x3D51731E8A51;
        v16 = Long.valueOf(vI.a ^ 0x47D2F94F22C9);
        // [invalid target] vI.a ^ 0x47D2F94F22C9[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_30;
        }
        arg1[0] = /*value unresolved*/ null;
        v23 = Integer.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(9457, stack))) == 0) {
                v39 = Object.lookup();
                return 0;
                v41 = new Class[3];
                v41[0] = MethodHandles.Lookup.class;
                v41[1] = String.class;
                v41[2] = MethodType.class;
                v48 = MethodType.methodType();
                return 0;
                v39.findStatic();
                v56 = new Class[3];
                v56[0] = Object.class;
                v56[1] = Long.TYPE;
                v56[2] = Long.TYPE;
                v65 = MethodType.methodType();
                v67 = new Object[3];
                v67[0] = v39;
                v67[1] = "\u00c9";
                v67[2] = v65;
                v73 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v25 = new Object[3];
            v25[0] = arg0;
            v30 = Long.valueOf();
            v25[1] = v30;
            v31 = Long.valueOf();
            v25[2] = v31;
            v35 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_30:
        }
    }

    // native EA: 0x46ef41d39420  ((ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;ILjava/lang/foreign/MemorySegment;)I)
    // lift confidence: low
    public static int q(int arg0, MemorySegment arg1, MemorySegment arg2, int arg3, MemorySegment arg4) {
            int v15;
            int v22;
            int v23;
            long v32;
            long v35;
            long v36;
            long v40;
            long v44;
            long v46;
            long v53;
            long v61;
            long v68;
            long v70;
            long v76;
            long v79;
            long v80;
            Object[] v81 = new Object[10];

        v79.m512i_i64[0] = vI.a;
        v79.m512i_i32[3] = (v79.m512i_i64[0] ^ 0x11AE7D19718B) >> 32;
        v79.m512i_i64[0] = 0x11AE7D19718B;
        v79.m512i_i32[2] = arg0;
        v79.m512i_i64[2] = arg1;
        v79.m512i_i64[3] = arg2;
        v79.m512i_i32[8] = arg3;
        v79.m512i_i64[5] = arg4;
        v79.m512i_i32[12] = 6;
        v79.m512i_i64[6] = new Object[v79.m512i_u32[12]];
        if (v79.m512i_i64[6] != 0) {
            *(v79.m512i_u64[6]) = *(v79.m512i_u64[5]);
            v15 = *(v79.m512i_u64[6]);
            v79.m512i_i64[5] = v79.m512i_i64[7];
            v79.m512i_i64[6] = v79.m512i_i64[7];
            v80 = 5;
            v79.m512i_i64[7] = v80;
            if (v79.m512i_i64[5] == 0) {
                // goto LABEL_36;
            }
            *((v15) + 1)[0] = /*value unresolved*/ null;
            *(v79.m512i_u64[5]) = *(v79.m512i_u64[4]);
            v79.m512i_i64[4] = v79.m512i_i64[6];
            v79.m512i_i64[5] = v79.m512i_i64[6];
            v79.m512i_i64[6] = v79.m512i_i64[5];
            v79.m512i_i64[6] = Integer.valueOf(v79.m512i_u64[6]);
            v79.m512i_i32[14] = 4;
            v79.m512i_i64[6] = v79.m512i_i64[7];
            v79.m512i_i64[7] = v79.m512i_i64[6];
            if (v79.m512i_i64[5] == 0) {
                // goto LABEL_36;
            }
            v79.m512i_i64[5][0] = /*value unresolved*/ null;
            *(v79.m512i_u64[4]) = *(v79.m512i_u64[3]);
            v22 = *(v79.m512i_u64[4]);
            v79.m512i_i64[3] = v79.m512i_i64[5];
            v79.m512i_i64[4] = v79.m512i_i64[5];
            v79.m512i_i32[12] = 3;
            v79.m512i_i64[5] = v79.m512i_i64[6];
            v79.m512i_i64[6] = v22;
            if (v79.m512i_i64[3] == 0) {
                // goto LABEL_36;
            }
            *((v22) + 1)[0] = /*value unresolved*/ null;
            *(v79.m512i_u64[3]) = *(v79.m512i_u64[2]);
            v23 = *(v79.m512i_u64[3]);
            v79.m512i_i64[2] = v79.m512i_i64[4];
            v79.m512i_i64[3] = v79.m512i_i64[4];
            v79.m512i_i32[10] = 2;
            v79.m512i_i64[4] = v79.m512i_i64[5];
            v79.m512i_i64[5] = v23;
            if (v79.m512i_i64[2] == 0) {
                // goto LABEL_36;
            }
            *((v23) + 1)[0] = /*value unresolved*/ null;
            *(v79.m512i_u64[2]) = *(v79.m512i_u64[1]);
            v79.m512i_i64[1] = v79.m512i_i64[3];
            v79.m512i_i64[2] = v79.m512i_i64[3];
            v79.m512i_i64[3] = v79.m512i_i64[2];
            v79.m512i_i64[3] = Integer.valueOf(v79.m512i_u64[3]);
            v79.m512i_i32[8] = 1;
            v79.m512i_i64[3] = v79.m512i_i64[4];
            v79.m512i_i64[4] = v79.m512i_i64[3];
            if (v79.m512i_i64[2] != 0) {
                v79.m512i_i64[2][0] = /*value unresolved*/ null;
                *(v79.m512i_u64[1]) = *v79.m512i_i8;
                v79.m512i_i64[0] = v79.m512i_i64[2];
                *(v79.m512i_u64[2]) = *(v79.m512i_u64[1]);
                v79.m512i_i64[1] = v79.m512i_i64[3];
                v79.m512i_i64[2] = Long.valueOf(v79.m512i_u64[2]);
                v79.m512i_i32[6] = 0;
                v79.m512i_i64[2] = v79.m512i_i64[3];
                v79.m512i_i64[3] = v79.m512i_i64[2];
                v79.m512i_i64[1][0] = /*value unresolved*/ null;
                v79.m512i_i64[1] = 0x4EF168972646416E;
                v79.m512i_i64[2] = v79.m512i_i64[0] ^ 0xE7083A64A3E;
                if (((int)(NativeSupport.raw(9458, stack))) == 0) {
                    v44 = Object.lookup();
                    return 0;
                    v46 = new Class[3];
                    v46[0] = MethodHandles.Lookup.class;
                    v46[1] = String.class;
                    v46[2] = MethodType.class;
                    v53 = MethodType.methodType();
                    return 0;
                    v44.findStatic();
                    v61 = new Class[3];
                    v61[0] = Object.class;
                    v61[1] = Long.TYPE;
                    v61[2] = Long.TYPE;
                    v68 = MethodType.methodType();
                    v70 = new Object[3];
                    v70[0] = v44;
                    v70[1] = "\u00c9";
                    v70[2] = v68;
                    v76 = NewGlobalRef(InternalUtil.spreadOf());
                }
                v32 = new Object[3];
                v32[0] = v79.m512i_i64[0];
                v35 = Long.valueOf();
                v32[1] = v35;
                v36 = Long.valueOf();
                v32[2] = v36;
                v40 = InternalUtil.invokeSpread();
                v79.m512i_i32[0] = v40.intValue();
            } else {
                // label LABEL_36:
            }
        }
    }

    // native EA: 0x46ef41d3a2b0  ((ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;ILjava/lang/foreign/MemorySegment;)I)
    // lift confidence: low
    public static int L(int arg0, MemorySegment arg1, MemorySegment arg2, int arg3, MemorySegment arg4) {
            long v14;
            long v19;
            long v27;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v49;
            long v51;
            long v58;
            long v66;
            long v75;
            long v77;
            long v83;
            Object[] v87 = new Object[9];

        v14 = vI.a ^ 0x11CB834E742D;
        v19 = Long.valueOf(vI.a ^ 0x7A21D908A39C);
        // [invalid target] vI.a ^ 0x7A21D908A39C[0] = /*value unresolved*/ null;
        if (arg4 == 0) {
            // goto LABEL_37;
        }
        arg4[0] = /*value unresolved*/ null;
        v27 = Integer.valueOf(arg3);
        if (arg3 == 0) {
            // goto LABEL_37;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_37;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_37;
        }
        arg1[0] = /*value unresolved*/ null;
        v33 = Integer.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(9459, stack))) == 0) {
                v49 = Object.lookup();
                return 0;
                v51 = new Class[3];
                v51[0] = MethodHandles.Lookup.class;
                v51[1] = String.class;
                v51[2] = MethodType.class;
                v58 = MethodType.methodType();
                return 0;
                v49.findStatic();
                v66 = new Class[3];
                v66[0] = Object.class;
                v66[1] = Long.TYPE;
                v66[2] = Long.TYPE;
                v75 = MethodType.methodType();
                v77 = new Object[3];
                v77[0] = v49;
                v77[1] = "\u00c9";
                v77[2] = v75;
                v83 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v35 = new Object[3];
            v35[0] = arg0;
            v40 = Long.valueOf();
            v35[1] = v40;
            v41 = Long.valueOf();
            v35[2] = v41;
            v45 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_37:
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41d3b1a0  ((JJ)I)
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
        if (vI.class == 0) {
            // goto LABEL_138;
        }
        if (vI.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vI.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= vI.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (vI.c[0] != 0) {
            // goto LABEL_7;
        }
        if (vI.class == 0) {
            // goto LABEL_138;
        }
        if (vI.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vI.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= vI.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((vI.b[0] != 0) && ((vI.b[0] instanceof String) != 0)) {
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
                        v26 = vI.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (vI.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = vI.b[0].toCharArray();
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
                        if (vI.class == 0) {
                            break;
                        }
                        if (vI.c == 0) {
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
                        if (vI.c == 0) {
                            // goto LABEL_135;
                        }
                        vI.c[(int)v6] = v50;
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

    // native EA: 0x46ef41d3c060  (()V)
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
            Object[] v190 = new Object[4];
            Object[] v193 = new Object[4];
            Object[] v196 = new Object[4];
            Object[] v199 = new Object[4];
            Object[] v202 = new Object[4];
            Object[] v205 = new Object[4];
            Object[] v208 = new Object[4];
            Object[] v211 = new Object[4];
            Object[] v214 = new Object[4];
            Object[] v217 = new Object[4];
            Object[] v220 = new Object[4];
            Object[] v223 = new Object[4];
            Object[] v226 = new Object[3];
            Object[] v228 = new Object[4];
            Object[] v230 = new Object[4];
            Object[] v231 = new Object[8];
            Object[] v233 = new Object[8];
            Object[] v235 = new Object[8];
            Object[] v237 = new Object[8];
            Object[] v239 = new Object[8];
            Object[] v241 = new Object[8];
            Object[] v243 = new Object[8];
            Object[] v245 = new Object[8];
            Object[] v247 = new Object[8];
            Object[] v249 = new Object[8];
            Object[] v251 = new Object[8];
            Object[] v253 = new Object[8];

        if (((int)(NativeSupport.raw(9460, v160))) != 0) {
            if (vI.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x650028003C005D);
            v160 = v35.intern();
            v37 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(env, 9460, v37);
            if (vI.b == 0) {
                // goto LABEL_70;
            }
        }
        vI.b[0] = v160;
        if (((int)(NativeSupport.raw(9461, v159))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v159 = v39.intern();
            v41 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(env, 9461, v41);
        }
        vI.b[1] = v159;
        vI.b[2] = Integer.TYPE;
        if (((int)(NativeSupport.raw(9462, v158))) != 0) {
            if (vI.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v158 = v42.intern();
            v44 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(env, 9462, v44);
            if (vI.c == 0) {
                // goto LABEL_70;
            }
        }
        vI.c[2] = v158;
        if (((int)(NativeSupport.raw(9463, v157))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v157 = v45.intern();
            v47 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(env, 9463, v47);
        }
        vI.b[3] = v157;
        if (((int)(NativeSupport.raw(9464, v156))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v156 = v48.intern();
            v50 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(env, 9464, v50);
        }
        vI.b[4] = v156;
        if (((int)(NativeSupport.raw(9465, v155))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v155 = v51.intern();
            v53 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(env, 9465, v53);
        }
        vI.b[5] = v155;
        if (((int)(NativeSupport.raw(9466, v154))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v154 = v54.intern();
            v56 = NewGlobalRef(v154);
            v154 = sub_46EF4360ED20(env, 9466, v56);
        }
        vI.b[6] = v154;
        if (((int)(NativeSupport.raw(9467, v153))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v153 = v57.intern();
            v59 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(env, 9467, v59);
        }
        vI.b[7] = v153;
        if (((int)(NativeSupport.raw(9468, v152))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v152 = v60.intern();
            v62 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(env, 9468, v62);
        }
        vI.b[8] = v152;
        if (((int)(NativeSupport.raw(9469, v151))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v151 = v63.intern();
            v65 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(env, 9469, v65);
        }
        vI.b[9] = v151;
        if (((int)(NativeSupport.raw(9470, v150))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v66 = NativeSupport.newString(stack);
            v150 = v66.intern();
            v68 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(env, 9470, v68);
        }
        vI.b[10] = v150;
        vI.b[11] = Void.TYPE;
        if (((int)(NativeSupport.raw(9471, v149))) != 0) {
            if (vI.c != 0) {
                // goto LABEL_54;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v69 = NativeSupport.newString(stack);
            v149 = v69.intern();
            v71 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(env, 9471, v71);
            if (vI.c != 0) {
                // label LABEL_54:
                vI.c[11] = v149;
                if (((int)(NativeSupport.raw(9472, v148))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v148 = v72.intern();
                    v74 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 9472, v74);
                }
                vI.b[12] = v148;
                if (((int)(NativeSupport.raw(9473, v147))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v147 = v75.intern();
                    v77 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 9473, v77);
                }
                vI.b[13] = v147;
                if (((int)(NativeSupport.raw(9474, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v146 = v78.intern();
                    v80 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 9474, v80);
                }
                vI.b[14] = v146;
                if (((int)(NativeSupport.raw(9475, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v145 = v81.intern();
                    v83 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 9475, v83);
                }
                vI.b[15] = v145;
                if (((int)(NativeSupport.raw(9476, v144))) != 0) {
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
                    v85 = NativeSupport.newString(stack);
                    v144 = v85.intern();
                    v87 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 9476, v87);
                }
                vI.b[16] = v144;
                if (((int)(NativeSupport.raw(9477, v143))) != 0) {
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
                    v89 = NativeSupport.newString(stack);
                    v143 = v89.intern();
                    v91 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 9477, v91);
                }
                vI.b[17] = v143;
                if (((int)(NativeSupport.raw(9478, v142))) != 0) {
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
                    v93 = NativeSupport.newString(stack);
                    v142 = v93.intern();
                    v95 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 9478, v95);
                }
                vI.b[18] = v142;
                if (((int)(NativeSupport.raw(9479, v141))) != 0) {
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
                    v97 = NativeSupport.newString(stack);
                    v141 = v97.intern();
                    v99 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 9479, v99);
                }
                vI.b[19] = v141;
                if (((int)(NativeSupport.raw(9480, v140))) != 0) {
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
                    v101 = NativeSupport.newString(stack);
                    v140 = v101.intern();
                    v103 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 9480, v103);
                }
                vI.b[20] = v140;
                if (((int)(NativeSupport.raw(9481, v139))) != 0) {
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
                    v105 = NativeSupport.newString(stack);
                    v139 = v105.intern();
                    v107 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 9481, v107);
                }
                vI.b[21] = v139;
                if (((int)(NativeSupport.raw(9482, v138))) != 0) {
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
                    v109 = NativeSupport.newString(stack);
                    v138 = v109.intern();
                    v111 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 9482, v111);
                }
                vI.b[22] = v138;
                if (((int)(NativeSupport.raw(9483, v137))) != 0) {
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
                    v113 = NativeSupport.newString(stack);
                    v137 = v113.intern();
                    v115 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 9483, v115);
                }
                vI.b[23] = v137;
                if (((int)(NativeSupport.raw(9484, v136))) != 0) {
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
                    v117 = NativeSupport.newString(stack);
                    v136 = v117.intern();
                    v119 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 9484, v119);
                }
                vI.b[24] = v136;
                if (((int)(NativeSupport.raw(9486, v135))) != 0) {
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
                    v121 = NativeSupport.newString(stack);
                    v135 = v121.intern();
                    v123 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 9486, v123);
                }
                vI.b[25] = v135;
                if (((int)(NativeSupport.raw(9488, v134))) != 0) {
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
                    v125 = NativeSupport.newString(stack);
                    v134 = v125.intern();
                    v127 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 9488, v127);
                }
                vI.b[26] = v134;
                if (((int)(NativeSupport.raw(9489, v133))) != 0) {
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
                    v129 = NativeSupport.newString(stack);
                    v133 = v129.intern();
                    v131 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 9489, v131);
                }
                vI.b[27] = v133;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef41d3f2a0  ((JJ)Ljava/lang/Class;)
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

        v53 = vI.a(arg0);
        v54 = v53;
        if (vI.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= vI.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((vI.b[0] == 0) || (v15 = vI.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((vI.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (vI.class == 0) {
            // goto LABEL_41;
        }
        if (vI.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (vI.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, vI.class, vI.c);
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
        if (vI.class == 0) {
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
        if (vI.class == 0) {
            // goto LABEL_41;
        }
        if (vI.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, vI.class, vI.b);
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

    // native EA: 0x46ef41d3fa80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41d3ff00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (vI.class == 0) {
            // goto LABEL_4;
        }
        if (vI.a == 0) {
            // goto LABEL_4;
        }
        v30 = vI.a(arg0);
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
                if (vI.class == 0) {
                    // goto LABEL_4;
                }
                if (vI.b == 0) {
                    // goto LABEL_4;
                }
                v30 = vI.b(v30);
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

    // native EA: 0x46ef41d402e0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (vI.class == 0) {
            // goto LABEL_4;
        }
        if (vI.a == 0) {
            // goto LABEL_4;
        }
        v150 = vI.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vI.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (vI.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= vI.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (vI.b[0] != 0) {
            v16 = vI.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (vI.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (vI.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < vI.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (vI.c[0] != 0) {
                        v150 = vI.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (vI.c[0] != 0) {
                            v150 = vI.c[0].substring(v151);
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
                            if (vI.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vI.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = vI.b(v150);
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
                            if (vI.c[0] != 0) {
                                v150 = vI.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (vI.c[0] != 0) {
                                    v150 = vI.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (vI.c[0] != 0) {
                                        v150 = vI.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = vI.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (vI.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = vI.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (vI.b == 0) {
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
                                                if (vI.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                vI.b[(int)v151] = v124;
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
                                                        if (vI.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (vI.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = vI.b(v150);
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
                                            if (vI.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vI.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(9485, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 9485, v94);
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
                                                if (((int)(NativeSupport.raw(9487, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 9487, v148);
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
                                            if (vI.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vI.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = vI.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (vI.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (vI.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = vI.b(&0x3F120C91C9DDD);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = vI.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (vI.class == 0) {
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
        v108 = vI.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (vI.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = vI.b[0].getKey();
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

    // native EA: 0x46ef41d422f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41d42a70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (vI.class == 0) {
            // goto LABEL_4;
        }
        if (vI.a == 0) {
            // goto LABEL_4;
        }
        v37 = vI.a(arg0);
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
                if (vI.class == 0) {
                    // goto LABEL_4;
                }
                if (vI.b == 0) {
                    // goto LABEL_4;
                }
                v37 = vI.b(v37);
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

    // native EA: 0x46ef41d42ed0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (vI.class == 0) {
            // goto LABEL_4;
        }
        if (vI.a == 0) {
            // goto LABEL_4;
        }
        v315 = vI.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vI.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (vI.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= vI.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((vI.b[0] == 0) || (v16 = vI.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = vI.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (vI.b[0] != 0) {
                v315 = vI.b[0].getKey();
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
        if (vI.class == 0) {
            // goto LABEL_4;
        }
        if (vI.b == 0) {
            // goto LABEL_4;
        }
        v315 = vI.b(v315);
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
                if (vI.class == 0) {
                    // goto LABEL_4;
                }
                if (vI.b == 0) {
                    // goto LABEL_4;
                }
                v315 = vI.b(v315);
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
        if (vI.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (vI.a == 0) {
                // goto LABEL_4;
            }
            v315 = vI.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(9490, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 9490, v105);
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
                v315 = vI.b(&0x3F120C91C9DDD);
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
                            if (vI.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vI.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = vI.b(v315);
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
                        if (vI.b == 0) {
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
                        if (vI.b == 0) {
                            // goto LABEL_289;
                        }
                        vI.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(9491, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 9491, v172);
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
                        if (((int)(NativeSupport.raw(9492, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 9492, v197);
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
                        if (vI.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vI.b[0].getName();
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
                        if (vI.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vI.b[0].getName();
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
                                if (((int)(NativeSupport.raw(9495, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 9495, v223);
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
                        if (vI.class == 0) {
                            // goto LABEL_4;
                        }
                        if (vI.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = vI.b(&0x3F120C91C9DDD);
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
            if (vI.class == 0) {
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

    // native EA: 0x46ef41d463f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 200)) > 0x2E) || (, !(_bittest64(&0x400000000021, (int)(v139 + 56))))) {
            if (((int)v139) != 74) {
                if (vI.class == 0) {
                    // goto LABEL_19;
                }
                if (vI.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (vI.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, vI.class, vI.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (vI.b == 0) {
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
                v139 = NativeSupport.raw(a1, vI.class, vI.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (vI.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, vI.class, vI.a, arg4);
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
                                    if (v139 == 201) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 254) {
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
        if (vI.class == 0) {
            // goto LABEL_19;
        }
        if (vI.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, vI.class, vI.c, arg4);
        v20 = env;
        if (vI.b == 0) {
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
        v139 = NativeSupport.raw(a1, vI.class, vI.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (vI.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, vI.class, vI.a, arg4);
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
                            case 74:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 205:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 200:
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
        if (((int)(NativeSupport.raw(9500, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 9500, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(9503, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 9503, v111);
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
        if (((int)(NativeSupport.raw(9505, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 9505, v114);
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

    // native EA: 0x46ef41d48210  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = vI.a(arg0);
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

    // native EA: 0x46ef41d488c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (vI.class == 0) {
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
        if (vI.class == 0) {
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
        if (((int)(NativeSupport.raw(9493, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 9493, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(9494, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 9494, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(9496, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 9496, v79);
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
            super.<init>(v86, vI.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41d49a70  (()V)
    // lift confidence: low
    private static void _94af2801c5753ae86dc2dea104fce620() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v66;
            long v75;
            long v76;
            long v78;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            int v99;
            int v110;
            int v112;
            int v114;
            long v116;
            int v117;
            long v119;
            int v120;
            long v122;
            int v123;
            long v125;
            int v126;
            int v128;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v154;
            long v159;
            long v161;
            int v165;
            long v167;
            long v168;
            long v170;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            int v190;
            long v191;
            long v193;
            long v195;
            long v201;
            long v206;
            long v211;
            long v216;
            long v224;
            long v225;
            long v226;
            long v227;
            long v242;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            int v279;
            Object[] v280 = new Object[2];
            Object[] v282 = new Object[2];
            Object[] v284 = new Object[4];
            Object[] v286 = new Object[4];
            Object[] v287 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v224 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v224 == 0) {
            // goto LABEL_241;
        }
        v224 = v224.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ku == 0) {
            // goto LABEL_4;
        }
        v224 = odd.Ku(v224);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vI.class == 0) {
            // goto LABEL_4;
        }
        if (vI.a == 0) {
            // goto LABEL_4;
        }
        vI.a = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224 = 28;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v224 = new Object[(int)v224];
        if (v224 == 0) {
            // goto LABEL_4;
        }
        if (vI.b == 0) {
            // goto LABEL_4;
        }
        vI.b = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224 = 28;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v224 = new String[(int)v224];
        if (v224 == 0) {
            // goto LABEL_4;
        }
        if (vI.c == 0) {
            // goto LABEL_4;
        }
        vI.c = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vI.a == 0) {
            // goto LABEL_4;
        }
        vI.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vI.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = vI.a ^ 0x68FD45E063C6;
        if (((int)(NativeSupport.raw(9501, v249))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v249 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v249);
            v24 = sub_46EF4360ED20(env, 9501, v44);
        }
        v224 = Cipher.getInstance(v24);
        v225 = (int)(((int)(v224 >>> 32)) >>> 32);
        v225 = 2;
        if (((int)(NativeSupport.raw(9504, v248))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v248 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v248);
            v29 = sub_46EF4360ED20(env, 9504, v47);
        }
        v226.m256i_i64[0] = v29;
        v226.m256i_i64[0] = SecretKeyFactory.getInstance(v226);
        v226.m256i_i32[2] = 8;
        v33 = new byte[8];
        v226.m256i_i64[1] = v33;
        if (v33 != 0) {
            v226.m256i_i64[2] = v33;
            v226.m256i_i32[6] = 0;
            v35 = HIBYTE(vI.a);
            v227 = (int)(((int)(v35 >>> 32)) >>> 32);
            v227 = (byte)v35;
            if ((v226.m256i_i32[6] >= v33.length) || (v226.m256i_i32[6] < 0)) {
                // label LABEL_244:
                // label LABEL_242:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, v226.m256i_u32[6], 1, v227);
            do {
                v226.m256i_i64[2] = v226.m256i_i64[1];
                v226.m256i_i32[6] = 1;
                v227 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v226.m256i_i64[1] == 0) {
                    // goto LABEL_241;
                }
                v52 = v226.m256i_i64[1].length;
                if ((v226.m256i_i32[6] >= v52) || (v226.m256i_i32[6] < 0)) {
                    // goto LABEL_244;
                }
                NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                if (0 >= 0xFF) {
                    v279 = *v226.m256i_i8;
                    *v226.m256i_i8 = v279;
                } else {
                    v49 = 0 + 1;
                }
                v226.m256i_i32[4] = ++v39;
                v226.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v226.m256i_i64[2] = new DESKeySpec();
            if (v226.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v226.m256i_u64[2]) = *(v226.m256i_u64[1]);
            v226.m256i_i64[1] = v226.m256i_i64[3];
            v226.m256i_i64[2] = v226.m256i_i64[3];
            v226.m256i_i64[3] = v226.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v226.m256i_i64[2] == 0) {
                // goto LABEL_241;
            }
            super.<init>(v226.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v226.m256i_i64[0] == 0) {
                // goto LABEL_241;
            }
            v226.m256i_i64[0] = v226.m256i_i64[0].generateSecret(v226.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v226.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v226.m256i_i64[2] = v59;
            v226.m256i_i32[6] = 8;
            v226.m256i_i64[3] = new byte[8];
            if (v226.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v226.m256i_i64[2] == 0) {
                // goto LABEL_241;
            }
            super.<init>(v226.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v224 == 0) {
                // label LABEL_241:
                // goto LABEL_242;
            }
            v224.init(v225);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v224 = 5;
            v64 = new long[5];
            if (v64 == 0) {
                // goto LABEL_4;
            }
            v224 = 0;
            if (((int)(NativeSupport.raw(9506, v247))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v247 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v247);
                v66 = sub_46EF4360ED20(env, 9506, v193);
            }
            v224 = sub_46EF4360F510(env, v66);
            v225 = 0;
            v226.m256i_i32[0] = 8;
            // label LABEL_84:
            if (v66 == 0) {
                // goto LABEL_241;
            }
            v224 = v66.substring(v225);
            if (((int)(NativeSupport.raw(9507, v246))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v76 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v246 = v76.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v78 = NewGlobalRef(v246);
                v75 = sub_46EF4360ED20(env, 9507, v78);
            }
            if (v224 != 0) {
                v224 = v224.getBytes(v75);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v225 = 0;
                v226.m256i_i64[0] = v224;
                v226.m256i_i32[2] = 0;
                if (v224 != 0) {
                    if ((v226.m256i_i32[2] < v224.length) && (v226.m256i_i32[2] >= 0)) {
                        v82 = GetPrimitiveArrayCritical(v224, 0);
                        v226.m256i_i32[0] = *(v82 + v226.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v224, v82, 2);
                        v226.m256i_i64[0] = ((long)v226.m256i_u32[0]) << 56;
                        v226.m256i_i64[1] = v224;
                        v226.m256i_i32[4] = 1;
                        if ((v226.m256i_i32[4] < v224.length) && (v226.m256i_i32[4] >= 0)) {
                            v84 = GetPrimitiveArrayCritical(v224, 0);
                            v226.m256i_i32[2] = *(v84 + v226.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v224, v84, 2);
                            v226.m256i_i64[2] = 2;
                            v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 48;
                            v226.m256i_i64[1] = v224;
                            if ((v226.m256i_i32[4] < v224.length) && (v226.m256i_i32[4] >= 0)) {
                                v86 = GetPrimitiveArrayCritical(v224, 0);
                                v226.m256i_i32[2] = *(v86 + v226.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v224, v86, 2);
                                v226.m256i_i64[2] = 3;
                                v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 40;
                                v226.m256i_i64[1] = v224;
                                if ((v226.m256i_i32[4] < v224.length) && (v226.m256i_i32[4] >= 0)) {
                                    v88 = GetPrimitiveArrayCritical(v224, 0);
                                    v226.m256i_i32[2] = *(v88 + v226.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v224, v88, 2);
                                    v226.m256i_i64[2] = 4;
                                    v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 32;
                                    v226.m256i_i64[1] = v224;
                                    if ((v226.m256i_i32[4] < v224.length) && (v226.m256i_i32[4] >= 0)) {
                                        v90 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v90 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v90, 2);
                                        v226.m256i_i64[2] = 5;
                                        v226.m256i_i64[0] = (int)(v226.m256i_i32[2] << 24);
                                        v226.m256i_i64[1] = v224;
                                        if ((v226.m256i_i32[4] < v224.length) && (v226.m256i_i32[4] >= 0)) {
                                            v92 = GetPrimitiveArrayCritical(v224, 0);
                                            v226.m256i_i32[2] = *(v92 + v226.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v224, v92, 2);
                                            v226.m256i_i64[2] = 6;
                                            v226.m256i_i64[0] = v226.m256i_u8[8] << 16;
                                            v226.m256i_i64[1] = v224;
                                            if ((v226.m256i_i32[4] < v224.length) && (v226.m256i_i32[4] >= 0)) {
                                                v94 = GetPrimitiveArrayCritical(v224, 0);
                                                v226.m256i_i32[2] = *(v94 + v226.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v224, v94, 2);
                                                v226.m256i_i64[2] = 7;
                                                v226.m256i_i64[0] = (int)(v226.m256i_i16[4] << 8);
                                                v226.m256i_i64[1] = v224;
                                                if ((v226.m256i_i32[4] < v224.length) && (v226.m256i_i32[4] >= 0)) {
                                                    v96 = GetPrimitiveArrayCritical(v224, 0);
                                                    v226.m256i_i32[2] = *(v96 + v226.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v224, v96, 2);
                                                    v226.m256i_i64[0] = v226.m256i_u8[8];
                                                    v226.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v226.m256i_u64[1]) = *v226.m256i_i8;
                                                    v226.m256i_i64[0] = v226.m256i_i64[2];
                                                    v226.m256i_i32[2] = 8;
                                                    v98 = new byte[8];
                                                    v226.m256i_i64[1] = v98;
                                                    if (v98 != 0) {
                                                        v99 = 0 + 1;
                                                        while (1) {
                                                            v242 = v224;
                                                            v226.m256i_i64[2] = v98;
                                                            v226.m256i_i32[6] = 0;
                                                            v227 = (int)(SHIBYTE(v226.m256i_u64[1]));
                                                            v110 = jni_558(env);
                                                            if (v226.m256i_i32[6] >= v110) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v98, v226.m256i_u32[6], 1, v227, String.class);
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v226.m256i_i32[6] = 1;
                                                            v227 = (int)(SBYTE6(v226.m256i_u64[1]));
                                                            v112 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v112) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v226.m256i_i32[6] = 2;
                                                            v227 = (int)(SBYTE5(v226.m256i_u64[1]));
                                                            v114 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v114) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v226.m256i_i32[6] = 3;
                                                            v116 = (int)(v226.m256i_u64[1] >>> 32);
                                                            v116 = SBYTE4(v226.m256i_u64[1]);
                                                            v117 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v117) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v116);
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v226.m256i_i32[6] = 4;
                                                            v119 = v226.m256i_u64[1] >> 24;
                                                            v119 = SBYTE3(v226.m256i_u64[1]);
                                                            v120 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v120) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v119);
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v226.m256i_i32[6] = 5;
                                                            v122 = v226.m256i_u64[1] >> 16;
                                                            v122 = SBYTE2(v226.m256i_u64[1]);
                                                            v123 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v123) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v122);
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v226.m256i_i32[6] = 6;
                                                            v125 = v226.m256i_u64[1] >> 8;
                                                            v125 = SBYTE1(v226.m256i_u64[1]);
                                                            v126 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v126) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v125);
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v226.m256i_i32[6] = 7;
                                                            v227 = (int)(((int)(v226.m256i_u64[1] >>> 32)) >>> 32);
                                                            v227 = (byte)v226.m256i_u64[1];
                                                            v128 = v226.m256i_i64[1].length;
                                                            if ((v226.m256i_i32[6] >= v128) || (v226.m256i_i32[6] < 0)) {
                                                                // goto LABEL_244;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                                            v226.m256i_i64[1] = v224;
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v226.m256i_i64[1] == 0) {
                                                                // goto LABEL_241;
                                                            }
                                                            v226.m256i_i64[1] = v226.m256i_i64[1].doFinal(v226.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v226.m256i_i32[4] = 0;
                                                            if (v226.m256i_i64[1] == 0) {
                                                                // goto LABEL_241;
                                                            }
                                                            v132 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[4] >= v132) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[4] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v133 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                                            v226.m256i_i32[2] = *(v133 + v226.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v133, 2);
                                                            v226.m256i_i64[1] = ((long)v226.m256i_u32[2]) << 56;
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v226.m256i_i32[6] = 1;
                                                            v134 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v134) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v135 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                                            v226.m256i_i32[4] = *(v135 + v226.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v135, 2);
                                                            v226.m256i_i64[3] = 2;
                                                            v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 48;
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v136 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v136) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v137 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                                            v226.m256i_i32[4] = *(v137 + v226.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v137, 2);
                                                            v226.m256i_i64[3] = 3;
                                                            v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 40;
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v138 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v138) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v139 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                                            v226.m256i_i32[4] = *(v139 + v226.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v139, 2);
                                                            v226.m256i_i64[3] = 4;
                                                            v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 32;
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v140 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v140) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v141 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                                            v226.m256i_i32[4] = *(v141 + v226.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v141, 2);
                                                            v226.m256i_i64[3] = 5;
                                                            v226.m256i_i64[1] = (int)(v226.m256i_i32[4] << 24);
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v142 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v142) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                                            v226.m256i_i32[4] = *(v143 + v226.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v143, 2);
                                                            v226.m256i_i64[3] = 6;
                                                            v226.m256i_i64[1] = v226.m256i_u8[16] << 16;
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v144 = v226.m256i_i64[1].length;
                                                            if (v226.m256i_i32[6] >= v144) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[6] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                                            v226.m256i_i32[4] = *(v145 + v226.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v145, 2);
                                                            v226.m256i_i64[3] = 7;
                                                            v226.m256i_i64[1] = (int)(v226.m256i_i16[8] << 8);
                                                            v226.m256i_i64[2] = v226.m256i_i64[1];
                                                            v146 = v226.m256i_i64[1].length;
                                                            if ((v226.m256i_i32[6] >= v146) || (v226.m256i_i32[6] < 0)) {
                                                                // goto LABEL_244;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                                            v226.m256i_i32[4] = *(v147 + v226.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v147, 2);
                                                            v226.m256i_i64[3] = 255;
                                                            v226.m256i_i64[1] = v226.m256i_u8[16];
                                                            *(v226.m256i_u64[1]) = *v226.m256i_i8;
                                                            v226.m256i_i64[0] = v226.m256i_i64[2];
                                                            if (v49 >= 0xFF) {
                                                            } else {
                                                                v148 = v49 + 1;
                                                            }
                                                            if (v226.m256i_i32[2] != 0) {
                                                                if (v64 == 0) {
                                                                    // goto LABEL_241;
                                                                }
                                                                if ((((int)v225) >= v64.length) || (((int)v225) < 0)) {
                                                                    // goto LABEL_244;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v225, 1, v226.m256i_i64[0], Cipher.class);
                                                                v224 = 8;
                                                                v225 = v242;
                                                                if (8 < ((int)v242)) {
                                                                    if (v148 == 255) {
                                                                    } else {
                                                                        v49 = v148 + 1;
                                                                    }
                                                                    v225 = 8;
                                                                    v190 = 8 + 8;
                                                                    v226.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_84;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(9509, v245))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v159 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v245 = v159.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v161 = NewGlobalRef(v245);
                                                                    v154 = sub_46EF4360ED20(env, 9509, v161);
                                                                }
                                                                v224 = sub_46EF4360F510(env, v154);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v224 == 0) {
                                                                    // goto LABEL_241;
                                                                }
                                                                if ((((int)v154) >= v224.length) || (((int)v154) < 0)) {
                                                                    // goto LABEL_244;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v154, 1, v226.m256i_i64[0], String.class);
                                                                v224 = 8;
                                                                v225 = v242;
                                                                if (8 >= ((int)v242)) {
                                                                    v226.m256i_i32[0] = 2;
                                                                    if (v64 == 0) {
                                                                        // goto LABEL_241;
                                                                    }
                                                                    if ((v226.m256i_i32[0] < v64.length) && (v226.m256i_i32[0] >= 0)) {
                                                                        v195 = GetPrimitiveArrayCritical(v64, 0);
                                                                        v225 = *(v195 + (8 * v226.m256i_i32[0]));
                                                                        ReleasePrimitiveArrayCritical(v64, v195, 2);
                                                                        if (vI.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (vI.s == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        vI.s = (int)v225;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v226.m256i_i32[0] = 3;
                                                                        if (v64 == 0) {
                                                                            // goto LABEL_241;
                                                                        }
                                                                        if ((v226.m256i_i32[0] < v64.length) && (v226.m256i_i32[0] >= 0)) {
                                                                            v201 = GetPrimitiveArrayCritical(v64, 0);
                                                                            v225 = *(v201 + (8 * v226.m256i_i32[0]));
                                                                            ReleasePrimitiveArrayCritical(v64, v201, 2);
                                                                            if (vI.L == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            vI.L = (int)v225;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v226.m256i_i32[0] = 0;
                                                                            if (v64 == 0) {
                                                                                // goto LABEL_241;
                                                                            }
                                                                            if ((v226.m256i_i32[0] < v64.length) && (v226.m256i_i32[0] >= 0)) {
                                                                                v206 = GetPrimitiveArrayCritical(v64, 0);
                                                                                v225 = *(v206 + (8 * v226.m256i_i32[0]));
                                                                                ReleasePrimitiveArrayCritical(v64, v206, 2);
                                                                                if (vI.x == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                vI.x = (int)v225;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v226.m256i_i32[0] = 4;
                                                                                if (v64 == 0) {
                                                                                    // goto LABEL_241;
                                                                                }
                                                                                if ((v226.m256i_i32[0] < v64.length) && (v226.m256i_i32[0] >= 0)) {
                                                                                    v211 = GetPrimitiveArrayCritical(v64, 0);
                                                                                    v225 = *(v211 + (8 * v226.m256i_i32[0]));
                                                                                    ReleasePrimitiveArrayCritical(v64, v211, 2);
                                                                                    if (vI.o == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    vI.o = (int)v225;
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v226.m256i_i32[0] = 1;
                                                                                    if (v64 == 0) {
                                                                                        // goto LABEL_241;
                                                                                    }
                                                                                    if ((v226.m256i_i32[0] < v64.length) && (v226.m256i_i32[0] >= 0)) {
                                                                                        v216 = GetPrimitiveArrayCritical(v64, 0);
                                                                                        v225 = *(v216 + (8 * v226.m256i_i32[0]));
                                                                                        ReleasePrimitiveArrayCritical(v64, v216, 2);
                                                                                        vI.u = (int)v225;
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_244;
                                                                }
                                                                if (v148 == 255) {
                                                                    // goto LABEL_175;
                                                                }
                                                                ++v148;
                                                            }
                                                            // label LABEL_175:
                                                            v242 = 0;
                                                            v225 = 8;
                                                            v165 = 8 + 8;
                                                            v226.m256i_i32[0] = 8 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v66 == 0) {
                                                                // goto LABEL_241;
                                                            }
                                                            v224 = v66.substring(v225);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(9510, v244))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v168 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v244 = v168.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v170 = NewGlobalRef(v244);
                                                                v167 = sub_46EF4360ED20(env, 9510, v170);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v224 == 0) {
                                                                // goto LABEL_241;
                                                            }
                                                            v224 = v224.getBytes(v167);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v225 = v99;
                                                            v226.m256i_i64[0] = v224;
                                                            v226.m256i_i32[2] = 0;
                                                            if (v224 == 0) {
                                                                // goto LABEL_241;
                                                            }
                                                            if (v226.m256i_i32[2] >= v224.length) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[2] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v173 = GetPrimitiveArrayCritical(v224, 0);
                                                            v226.m256i_i32[0] = *(v173 + v226.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v224, v173, 2);
                                                            v226.m256i_i64[0] = ((long)v226.m256i_u32[0]) << 56;
                                                            v226.m256i_i64[1] = v224;
                                                            v226.m256i_i32[4] = 1;
                                                            if (v226.m256i_i32[4] >= v224.length) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[4] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v175 = GetPrimitiveArrayCritical(v224, 0);
                                                            v226.m256i_i32[2] = *(v175 + v226.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v224, v175, 2);
                                                            v226.m256i_i64[2] = 2;
                                                            v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 48;
                                                            v226.m256i_i64[1] = v224;
                                                            if (v226.m256i_i32[4] >= v224.length) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[4] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v177 = GetPrimitiveArrayCritical(v224, 0);
                                                            v226.m256i_i32[2] = *(v177 + v226.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v224, v177, 2);
                                                            v226.m256i_i64[2] = 3;
                                                            v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 40;
                                                            v226.m256i_i64[1] = v224;
                                                            if (v226.m256i_i32[4] >= v224.length) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[4] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v179 = GetPrimitiveArrayCritical(v224, 0);
                                                            v226.m256i_i32[2] = *(v179 + v226.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v224, v179, 2);
                                                            v226.m256i_i64[2] = 4;
                                                            v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 32;
                                                            v226.m256i_i64[1] = v224;
                                                            if (v226.m256i_i32[4] >= v224.length) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[4] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v224, 0);
                                                            v226.m256i_i32[2] = *(v181 + v226.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v224, v181, 2);
                                                            v226.m256i_i64[2] = 5;
                                                            v226.m256i_i64[0] = (int)(v226.m256i_i32[2] << 24);
                                                            v226.m256i_i64[1] = v224;
                                                            if (v226.m256i_i32[4] >= v224.length) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[4] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v224, 0);
                                                            v226.m256i_i32[2] = *(v183 + v226.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v224, v183, 2);
                                                            v226.m256i_i64[2] = 6;
                                                            v226.m256i_i64[0] = v226.m256i_u8[8] << 16;
                                                            v226.m256i_i64[1] = v224;
                                                            if (v226.m256i_i32[4] >= v224.length) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v226.m256i_i32[4] < 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v224, 0);
                                                            v226.m256i_i32[2] = *(v185 + v226.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v224, v185, 2);
                                                            v226.m256i_i64[2] = 7;
                                                            v226.m256i_i64[0] = (int)(v226.m256i_i16[4] << 8);
                                                            v226.m256i_i64[1] = v224;
                                                            if ((v226.m256i_i32[4] >= v224.length) || (v226.m256i_i32[4] < 0)) {
                                                                // goto LABEL_244;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v224, 0);
                                                            v226.m256i_i32[2] = *(v187 + v226.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v224, v187, 2);
                                                            *v226.m256i_i8 = v226.m256i_u8[8] | ((int)v226.m256i_u64[0]);
                                                            *(v226.m256i_u64[1]) = *v226.m256i_i8;
                                                            v226.m256i_i64[0] = v226.m256i_i64[2];
                                                            v226.m256i_i32[2] = 8;
                                                            v226.m256i_i64[1] = new byte[8];
                                                            v99 = v99 + 1;
                                                            if (v226.m256i_i64[1] == 0) {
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
                    // goto LABEL_244;
                }
            }
            // goto LABEL_241;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
