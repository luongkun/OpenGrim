package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNE
public class CNE {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public CNE() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3782bc00  ((Ljava/lang/String;)Ljava/lang/String;)
    // lift confidence: low
    public static String r(String arg0) {
            int v10;
            long v14;
            long v18;
            long v21;
            long v22;
            long v26;
            long v28;
            long v29;
            long v31;
            long v33;
            long v40;
            long v45;
            long v49;
            long v53;
            long v55;
            long v56;
            long v61;
            long v65;
            long v66;
            long v67;

        v66.m256i_i64[0] = CNE.a;
        v66.m256i_i64[2] = 0x397600000002;
        v66.m256i_i64[0] = 0x79AC4AF83122;
        v66.m256i_i64[1] = arg0;
        if (Object.class == 0) {
            // goto LABEL_24;
        }
        v66.m256i_i64[2] = new Object[v66.m256i_u32[4]];
        if (v66.m256i_i64[2] == 0) {
            // goto LABEL_24;
        }
        *(v66.m256i_u64[2]) = *(v66.m256i_u64[1]);
        v10 = *(v66.m256i_u64[2]);
        v66.m256i_i64[1] = v66.m256i_i64[3];
        v66.m256i_i64[2] = v66.m256i_i64[3];
        v67 = 1;
        v66.m256i_i64[3] = v67;
        if (v66.m256i_i64[1] != 0) {
            *((v10) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            *(v66.m256i_u64[1]) = *v66.m256i_i8;
            v66.m256i_i64[0] = v66.m256i_i64[2];
            *(v66.m256i_u64[2]) = *(v66.m256i_u64[1]);
            v66.m256i_i64[1] = v66.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_24;
            }
            v14 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_55;
            }
            v66.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v66.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v66.m256i_i32[6] = 0;
            v66.m256i_i64[2] = v66.m256i_i64[3];
            v66.m256i_i64[3] = v66.m256i_i64[2];
            v66.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v66.m256i_i64[1] = 0xE76E96BAF8069697;
            v66.m256i_i64[2] = v66.m256i_i64[0] ^ 0x40DA45D9920A;
            if (((int)(NativeSupport.raw(88462, v65))) != 0) {
                // goto LABEL_13;
            }
            // label LABEL_24:
            v29 = env;
            // label LABEL_25:
            NativeSupport.raw(a1);
            return null;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_55;
            }
            v33 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_55;
            }
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v14 = env;
            if (String.class == 0) {
                // goto LABEL_55;
            }
            NativeSupport.raw(a1, v33, 1, String.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_55;
            }
            NativeSupport.raw(a1, v33, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_24;
            }
            v40 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            // goto LABEL_24;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_24;
            }
            if (self.findStatic == 0) {
                v29 = env;
                // goto LABEL_25;
            }
            v31.findStatic();
            // goto LABEL_24;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_55;
            }
            v45 = NativeSupport.raw(a1, 3, Class.class, 0, "a", v40, MethodHandles.Lookup.class);
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_55;
            }
            NativeSupport.raw(a1, v45, 0, Object.class);
            v28 = env;
            v49 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v45[1] = v49;
            v45[2] = Long.TYPE;
            v53 = MethodType.methodType();
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_55;
            }
            v55 = NativeSupport.raw(a1, 3, Object.class, 0, v45);
            v55[0] = v31;
            v56 = &aBxes[1];
            v55[1] = v56;
            v55[2] = v53;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 88462, v61);
            // label LABEL_13:
            v14 = env;
            v18 = NativeSupport.raw(a1, 3, Object.class, 0);
            v18[0] = v66.m256i_i64[0];
            v21 = Long.valueOf();
            v18[1] = v21;
            v22 = Long.valueOf();
            v18[2] = v22;
            v26 = InternalUtil.invokeSpread();
            v66.m256i_i64[0] = v26;
            return null;
            // goto LABEL_24;
            // label LABEL_55:
            // goto LABEL_25;
            // goto LABEL_24;
        } else {
            v28 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_24;
        }
        // goto LABEL_25;
    }

    // native EA: 0x46ef3782c8d0  ((Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z)
    // lift confidence: low
    public static boolean d(String arg0, List arg1, List arg2) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v29;
            long v39;
            long v43;
            long v46;
            long v47;
            long v51;
            long v54;
            long v56;
            long v63;
            long v70;
            long v72;
            long v78;
            long v81;
            long v83;
            long v84;
            long v89;
            Object[] v92 = new Object[6];
            long v93;
            Object[] v94 = new Object[10];

        v12 = CNE.a ^ 0x394BB81BBB70;
        v17 = env;
        if (kd.Q == 0) {
            // goto LABEL_72;
        }
        v17 = env;
        if (ns.x == 0) {
            // goto LABEL_72;
        }
        v22 = NativeSupport.raw(a1, ns.class, ns.x, stack);
        v17 = env;
        if (kd.Q == 0) {
            // goto LABEL_72;
        }
        v17 = env;
        if (ns.x == 0) {
            // goto LABEL_72;
        }
        v29 = NativeSupport.raw(a1, ns.class, ns.x, stack);
        v93 = 3;
        if (v29 == 0) {
            // goto LABEL_41;
        }
        v29[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_7;
        }
        if (v22 == 0) {
            // goto LABEL_41;
        }
        v22[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_7;
        }
        if (Long.class == 0) {
            // goto LABEL_7;
        }
        v17 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_72;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_7;
        }
        v39 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        v12[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_7;
        }
        if (arg0 == 0) {
            // label LABEL_41:
            v18 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_73;
            }
            // goto LABEL_7;
        }
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(88473, stack))) != 0) {
            // goto LABEL_30;
        }
        v54 = Object.lookup();
        v17 = env;
        if (Class.class == 0) {
            // goto LABEL_72;
        }
        v56 = NativeSupport.raw(a1, 3, Class.class, 0);
        v17 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_72;
        }
        NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
        v17 = env;
        if (String.class == 0) {
            // goto LABEL_72;
        }
        NativeSupport.raw(a1, v56, 1, String.class);
        v17 = env;
        if (MethodType.class == 0) {
            // goto LABEL_72;
        }
        NativeSupport.raw(a1, v56, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_7;
        }
        v63 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_7;
        }
        // goto LABEL_7;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_7;
        }
        if (self.findStatic == 0) {
            v18 = env;
            // goto LABEL_73;
        }
        v54.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_7;
        }
        if (Boolean.class == 0) {
            // goto LABEL_7;
        }
        v70 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_76;
        }
        v17 = env;
        if (Class.class == 0) {
            // goto LABEL_72;
        }
        v72 = NativeSupport.raw(a1, 3, Class.class, 0);
        v17 = env;
        if (Object.class == 0) {
            // goto LABEL_72;
        }
        NativeSupport.raw(a1, v72, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_7;
        }
        v70 = env;
        if (Long.TYPE == 0) {
            // label LABEL_76:
            // goto LABEL_73;
        }
        v78 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v72[1] = v78;
        v72[2] = Long.TYPE;
        v81 = MethodType.methodType();
        v17 = env;
        if (Object.class == 0) {
            // goto LABEL_72;
        }
        v83 = NativeSupport.raw(a1, 3, Object.class, 0, v72, v63);
        v83[0] = v54;
        v84 = &aBxes[1];
        v83[1] = v84;
        v83[2] = v81;
        v89 = NewGlobalRef(InternalUtil.spreadOf());
        // label LABEL_30:
        v17 = env;
        v43 = NativeSupport.raw(a1, 3, Object.class, 0);
        v43[0] = arg0;
        v46 = Long.valueOf();
        v43[1] = v46;
        v47 = Long.valueOf();
        v43[2] = v47;
        v51 = InternalUtil.invokeSpread();
        return false;
        // goto LABEL_7;
        // label LABEL_72:
        // goto LABEL_73;
        // label LABEL_7:
        v18 = env;
        // label LABEL_73:
        NativeSupport.raw(a1, NullPointerException.class);
    }

    // native EA: 0x46ef3782d870  ((Ljava/lang/String;J)J)
    // lift confidence: low
    public static long T(String arg0, long arg1) {
            long v11;
            long v16;
            long v18;
            long v19;
            long v20;
            long v24;
            long v27;
            long v28;
            long v32;
            long v35;
            long v37;
            long v39;
            long v46;
            long v55;
            long v61;
            long v63;
            long v64;
            long v69;
            long v72;
            Object[] v73 = new Object[6];
            long v74;

        v11 = CNE.a ^ 0x3A28E99872BB;
        if (Object.class == 0) {
            // goto LABEL_12;
        }
        // goto LABEL_12;
        if (Long.class == 0) {
            // goto LABEL_12;
        }
        v16 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_58;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_12;
        }
        v18 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        v11[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_12;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_12;
        }
        v19 = Long.valueOf(arg1);
        arg1[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_12;
        }
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_12;
            }
            if (((int)(NativeSupport.raw(88463, v72))) != 0) {
                // goto LABEL_18;
            }
            if (Object.class == 0) {
                // goto LABEL_12;
            }
            if (lookup == 0) {
                // goto LABEL_12;
            }
            v37 = Object.lookup();
            // goto LABEL_12;
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_58;
            }
            v39 = NativeSupport.raw(a1, 3, Class.class, 0);
            v16 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_58;
            }
            NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
            v16 = env;
            if (String.class == 0) {
                // goto LABEL_58;
            }
            NativeSupport.raw(a1, v39, 1, String.class);
            v16 = env;
            if (MethodType.class == 0) {
                // goto LABEL_58;
            }
            NativeSupport.raw(a1, v39, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_12;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_12;
            }
            // goto LABEL_12;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_12;
            }
            if (self.findStatic == 0) {
                v20 = env;
                // goto LABEL_13;
            }
            v37.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_12;
            }
            if (Long.class == 0) {
                // goto LABEL_12;
            }
            v35 = env;
            v74 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_58;
            }
            v55 = NativeSupport.raw(a1, 3, Class.class, 0);
            v16 = env;
            if (Object.class == 0) {
                // goto LABEL_58;
            }
            NativeSupport.raw(a1, v55, 0, Object.class);
            v55[1] = Long.TYPE;
            v55[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_12;
            }
            v61 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_12;
            }
            v16 = env;
            if (Object.class == 0) {
                // goto LABEL_58;
            }
            v63 = NativeSupport.raw(a1, 3, Object.class, 0, v55, v46);
            v63[0] = v37;
            v64 = &aBxes[1];
            v63[1] = v64;
            v63[2] = v61;
            if (InternalUtil.class == 0) {
                // goto LABEL_12;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_12;
            }
            v72 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_12;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_12;
            }
            v72 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_12;
            }
            v69 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(a1, 88463, v69);
            // label LABEL_18:
            v16 = env;
            v24 = NativeSupport.raw(a1, 3, Object.class, 0);
            v24[0] = arg0;
            v27 = Long.valueOf();
            v24[1] = v27;
            v28 = Long.valueOf();
            v24[2] = v28;
            v32 = InternalUtil.invokeSpread();
            return 0L;
            // label LABEL_12:
            v20 = env;
            // label LABEL_13:
            NativeSupport.raw(a1);
            return 0L;
            // label LABEL_58:
            // goto LABEL_13;
        } else {
            v35 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_12;
        }
        // goto LABEL_13;
    }

    // native EA: 0x46ef3782e4f0  (()V)
    // lift confidence: low
    public static void P() {
            long v10;
            long v13;
            long v15;
            long v18;
            long v19;
            long v24;
            long v26;
            long v33;
            long v40;
            long v42;
            long v46;
            long v49;
            long v51;
            long v52;
            long v57;
            long v60;
            long v61;
            long v62;

        v61.m256i_i64[0] = CNE.a;
        v61.m256i_i64[2] = 0x6A9D79ACD353;
        v61.m256i_i32[3] = (v61.m256i_i64[0] ^ 0x5C01AD918A5C) >> 32;
        v61.m256i_i64[0] = 0x5C01AD918A5C;
        v61.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_10;
        }
        v61.m256i_i64[1] = new Object[v61.m256i_u32[2]];
        if (v61.m256i_i64[1] == 0) {
            // goto LABEL_10;
        }
        *(v61.m256i_u64[1]) = *v61.m256i_i8;
        v61.m256i_i64[0] = v61.m256i_i64[2];
        *(v61.m256i_u64[2]) = *(v61.m256i_u64[1]);
        v61.m256i_i64[1] = v61.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_10;
        }
        v10 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_50;
        }
        v61.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v61.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v61.m256i_i32[6] = 0;
        v61.m256i_i64[2] = v61.m256i_i64[3];
        v61.m256i_i64[3] = v61.m256i_i64[2];
        v61.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v61.m256i_i64[1] = 0x2C6CE02F16140D47;
        v61.m256i_i64[2] = v61.m256i_i64[0] ^ 0x369CD43D590F;
        if (((int)(NativeSupport.raw(88464, v60))) != 0) {
            // goto LABEL_14;
        }
        if (Object.class == 0) {
            // goto LABEL_10;
        }
        if (lookup == 0) {
            // goto LABEL_10;
        }
        v24 = Object.lookup();
        // goto LABEL_10;
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_50;
        }
        v26 = NativeSupport.raw(a1, 3, Class.class, 0);
        v10 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, v26, 0, MethodHandles.Lookup.class);
        v10 = env;
        if (String.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, v26, 1, String.class);
        v10 = env;
        if (MethodType.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, v26, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_10;
        }
        v33 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        // goto LABEL_10;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_10;
        }
        if (self.findStatic == 0) {
            v13 = env;
            // goto LABEL_11;
        }
        v24.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        if (Void.class == 0) {
            // goto LABEL_10;
        }
        v40 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_54;
        }
        v62 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_50;
        }
        v42 = NativeSupport.raw(a1, 3, Class.class, 0);
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, v42, 0, Object.class);
        v40 = env;
        if (Long.TYPE == 0) {
            // label LABEL_54:
            // goto LABEL_11;
        }
        v46 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v42[1] = v46;
        v42[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_10;
        }
        v49 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v10 = env;
        if (Object.class == 0) {
            // label LABEL_50:
            // goto LABEL_11;
        }
        v51 = NativeSupport.raw(a1, 3, Object.class, 0, v42, v33);
        v51[0] = v24;
        v52 = &aBxes[1];
        v51[1] = v52;
        v51[2] = v49;
        if (InternalUtil.class == 0) {
            // goto LABEL_10;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_10;
        }
        v60 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_10;
        }
        v60 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v57 = NewGlobalRef(v60);
        v60 = sub_46EF4360ED20(a1, 88464, v57);
        // label LABEL_14:
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_50;
        }
        v15 = NativeSupport.raw(a1, 3, Object.class, 0);
        v15[0] = v61.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_10;
        }
        v18 = Long.valueOf();
        v15[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v19 = Long.valueOf();
        v15[2] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_10;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_10;
        }
        InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v13 = env;
            // goto LABEL_11;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_10:
            v13 = env;
            // label LABEL_11:
            NativeSupport.raw(a1);
        }
    }

    // native EA: 0x46ef3782efc0  ((Ljava/lang/String;IZLjava/lang/String;)Ljava/lang/String;)
    // lift confidence: low
    public static String o(String arg0, int arg1, boolean arg2, String arg3) {
            long v13;
            long v21;
            long v26;
            long v31;
            long v35;
            long v38;
            long v39;
            long v43;
            long v46;
            long v48;
            long v55;
            long v60;
            long v63;
            long v72;
            long v74;
            long v75;
            long v80;
            long v85;
            long v86;

        v13 = CNE.a ^ 0x16610258BE1D;
        v85 = 4;
        if (arg3 == 0) {
            // goto LABEL_34;
        }
        arg3[0] = /*value unresolved*/ null;
        v21 = Boolean.valueOf(arg2);
        if (arg2 == 0) {
            // goto LABEL_34;
        }
        arg2[0] = /*value unresolved*/ null;
        v26 = Integer.valueOf(arg1);
        if (arg1 == 0) {
            // goto LABEL_34;
        }
        arg1[0] = /*value unresolved*/ null;
        v31 = Long.valueOf(v13);
        v13[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(88465, v86))) == 0) {
                v46 = Object.lookup();
                return null;
                v48 = new Class[3];
                v48[0] = MethodHandles.Lookup.class;
                v48[1] = String.class;
                v48[2] = MethodType.class;
                v55 = MethodType.methodType();
                return null;
                v46.findStatic();
                return null;
                v60 = new Class[3];
                v63 = env;
                NativeSupport.raw(a1, v60, 0, Object.class);
                v60[1] = Long.TYPE;
                v60[2] = Long.TYPE;
                v72 = MethodType.methodType();
                v74 = new Object[3];
                v74[0] = v46;
                v75 = &aBxes[1];
                v74[1] = v75;
                v74[2] = v72;
                v86 = InternalUtil.invokeMethodHandle();
                v86 = InternalUtil.spreadOf();
                v80 = NewGlobalRef(v86);
                v86 = sub_46EF4360ED20(a1, 88465, v80);
            }
            v35 = new Object[3];
            v35[0] = arg0;
            v38 = Long.valueOf();
            v35[1] = v38;
            v39 = Long.valueOf();
            v35[2] = v39;
            v43 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_34:
        }
    }

    // native EA: 0x46ef3782fdb0  ((Ljava/lang/String;)V)
    // lift confidence: low
    public static void y(String arg0) {
            long v9;
            long v14;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v30;
            long v32;
            long v34;
            long v41;
            long v49;
            long v55;
            long v58;
            long v60;
            long v61;
            long v66;
            long v69;
            Object[] v70 = new Object[5];
            long v71;

        v9 = CNE.a ^ 0x4C977908C52F;
        if (Object.class == 0) {
            // goto LABEL_10;
        }
        // goto LABEL_10;
        if (Long.class == 0) {
            // goto LABEL_10;
        }
        v14 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_55;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v16 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        v9[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        if (arg0 == 0) {
            v30 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_10;
            // goto LABEL_56;
        }
        arg0[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        if (((int)(NativeSupport.raw(88466, v69))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_10;
            }
            if (lookup == 0) {
                // goto LABEL_10;
            }
            v32 = Object.lookup();
            // goto LABEL_10;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_55;
            }
            v34 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_55;
            }
            NativeSupport.raw(a1, v34, 0, MethodHandles.Lookup.class);
            v14 = env;
            if (String.class == 0) {
                // goto LABEL_55;
            }
            NativeSupport.raw(a1, v34, 1, String.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_55;
            }
            NativeSupport.raw(a1, v34, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_10;
            }
            v41 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_10;
            }
            // goto LABEL_10;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_10;
            }
            if (self.findStatic == 0) {
                v17 = env;
                // goto LABEL_11;
            }
            v32.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_10;
            }
            if (Void.class == 0) {
                // goto LABEL_10;
            }
            v30 = env;
            v71 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_55;
            }
            v49 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_55;
            }
            NativeSupport.raw(a1, v49, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_10;
            }
            v30 = env;
            v55 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v49[1] = v55;
            v49[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_10;
            }
            v58 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_10;
            }
            v14 = env;
            v60 = NativeSupport.raw(a1, 3, Object.class, 0, v49, v41);
            v60[0] = v32;
            v61 = &aBxes[1];
            v60[1] = v61;
            v60[2] = v58;
            if (InternalUtil.class == 0) {
                // goto LABEL_10;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_10;
            }
            v69 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_10;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_10;
            }
            v69 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_10;
            }
            v66 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 88466, v66);
            // goto LABEL_16;
            // label LABEL_55:
            // goto LABEL_11;
            // label LABEL_56:
            // goto LABEL_11;
        }
        // label LABEL_16:
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_55;
        }
        v21 = NativeSupport.raw(a1, 3, Object.class, 0);
        v21[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_10;
        }
        v24 = Long.valueOf();
        v21[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v25 = Long.valueOf();
        v21[2] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_10;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_10;
        }
        InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v17 = env;
            // goto LABEL_11;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_10:
            v17 = env;
            // label LABEL_11:
            NativeSupport.raw(a1);
        }
    }

    // native EA: 0x46ef37830940  ((Z)V)
    // lift confidence: low
    public static void A(boolean arg0) {
            long v9;
            long v14;
            long v19;
            long v21;
            long v26;
            long v27;
            long v33;
            long v35;
            long v42;
            long v50;
            long v59;
            long v61;
            long v62;
            long v67;
            long v70;

        v9 = CNE.a ^ 0x64EBE62314E2;
        v14 = Long.valueOf(CNE.a ^ 0x6877C248FF15);
        // [invalid target] CNE.a ^ 0x6877C248FF15[0] = /*value unresolved*/ null;
        v19 = Boolean.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(88467, v70))) == 0) {
                v33 = Object.lookup();
                return;
                v35 = new Class[3];
                v35[0] = MethodHandles.Lookup.class;
                v35[1] = String.class;
                v35[2] = MethodType.class;
                v42 = MethodType.methodType();
                return;
                v33.findStatic();
                v50 = new Class[3];
                v50[0] = Object.class;
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v59 = MethodType.methodType();
                v61 = new Object[3];
                v61[0] = v33;
                v62 = &aBxes[1];
                v61[1] = v62;
                v61[2] = v59;
                v70 = InternalUtil.invokeMethodHandle();
                v70 = InternalUtil.spreadOf();
                v67 = NewGlobalRef(v70);
                v70 = sub_46EF4360ED20(env, 88467, v67);
            }
            v21 = new Object[3];
            v21[0] = arg0;
            v26 = Long.valueOf();
            v21[1] = v26;
            v27 = Long.valueOf();
            v21[2] = v27;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef37831560  (()V)
    // lift confidence: low
    public static void M() {
            long v13;
            long v16;
            long v17;
            long v22;
            long v24;
            long v31;
            long v39;
            long v46;
            long v48;
            long v49;
            long v54;
            long v57;
            long v58;

        v58.m256i_i64[0] = CNE.a;
        v58.m256i_i64[2] = 0x4BB4E2D50156;
        v58.m256i_i32[3] = (v58.m256i_i64[0] ^ 0x3799C869CB74) >> 32;
        v58.m256i_i64[0] = 0x3799C869CB74;
        v58.m256i_i32[2] = 1;
        v58.m256i_i64[1] = new Object[v58.m256i_u32[2]];
        if (v58.m256i_i64[1] != 0) {
            *(v58.m256i_u64[1]) = *v58.m256i_i8;
            v58.m256i_i64[0] = v58.m256i_i64[2];
            *(v58.m256i_u64[2]) = *(v58.m256i_u64[1]);
            v58.m256i_i64[1] = v58.m256i_i64[3];
            v58.m256i_i64[2] = Long.valueOf(v58.m256i_u64[2]);
            v58.m256i_i32[6] = 0;
            v58.m256i_i64[2] = v58.m256i_i64[3];
            v58.m256i_i64[3] = v58.m256i_i64[2];
            v58.m256i_i64[1][0] = /*value unresolved*/ null;
            v58.m256i_i64[1] = 0xBF4117082A3BEEBD;
            v58.m256i_i64[2] = v58.m256i_i64[0] ^ 0x7C2D2ABCCA22;
            if (((int)(NativeSupport.raw(88468, v57))) == 0) {
                v22 = Object.lookup();
                return;
                v24 = new Class[3];
                v24[0] = MethodHandles.Lookup.class;
                v24[1] = String.class;
                v24[2] = MethodType.class;
                v31 = MethodType.methodType();
                return;
                v22.findStatic();
                v39 = new Class[3];
                v39[0] = Object.class;
                v39[1] = Long.TYPE;
                v39[2] = Long.TYPE;
                v46 = MethodType.methodType();
                v48 = new Object[3];
                v48[0] = v22;
                v49 = &aBxes[1];
                v48[1] = v49;
                v48[2] = v46;
                v57 = InternalUtil.invokeMethodHandle();
                v57 = InternalUtil.spreadOf();
                v54 = NewGlobalRef(v57);
                v57 = sub_46EF4360ED20(env, 88468, v54);
            }
            v13 = new Object[3];
            v13[0] = v58.m256i_i64[0];
            v16 = Long.valueOf();
            v13[1] = v16;
            v17 = Long.valueOf();
            v13[2] = v17;
            InternalUtil.invokeSpread();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37831fe0  ((JJ)I)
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
        if (CNE.class == 0) {
            // goto LABEL_138;
        }
        if (CNE.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNE.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CNE.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CNE.c[0] != 0) {
            // goto LABEL_7;
        }
        if (CNE.class == 0) {
            // goto LABEL_138;
        }
        if (CNE.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNE.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CNE.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CNE.b[0] != 0) && ((CNE.b[0] instanceof String) != 0)) {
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
                    v62 = ((-5) + ((v5 >> 35) & 0x7F)) + ((((-5) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CNE.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CNE.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CNE.b[0].toCharArray();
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
                        if (CNE.class == 0) {
                            break;
                        }
                        if (CNE.c == 0) {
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
                        if (CNE.c == 0) {
                            // goto LABEL_135;
                        }
                        CNE.c[(int)v6] = v50;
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

    // native EA: 0x46ef37832ea0  (()V)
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
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            Object[] v161 = new Object[4];
            Object[] v164 = new Object[4];
            Object[] v167 = new Object[4];
            Object[] v170 = new Object[4];
            Object[] v173 = new Object[4];
            Object[] v176 = new Object[4];
            Object[] v179 = new Object[4];
            Object[] v182 = new Object[4];
            Object[] v185 = new Object[3];
            Object[] v187 = new Object[3];
            Object[] v189 = new Object[4];
            Object[] v191 = new Object[4];
            Object[] v192 = new Object[4];
            Object[] v193 = new Object[8];
            Object[] v195 = new Object[8];
            Object[] v197 = new Object[8];
            Object[] v199 = new Object[8];
            Object[] v201 = new Object[8];
            Object[] v203 = new Object[8];
            Object[] v205 = new Object[8];
            Object[] v207 = new Object[8];

        if (((int)(NativeSupport.raw(88469, v137))) != 0) {
            if (CNE.b == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x2900550042003B);
            v137 = v38.intern();
            v40 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 88469, v40);
            if (CNE.b == 0) {
                // goto LABEL_65;
            }
        }
        CNE.b[0] = v137;
        if (((int)(NativeSupport.raw(88470, v136))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v136 = v42.intern();
            v44 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 88470, v44);
        }
        CNE.b[1] = v136;
        CNE.b[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(88471, v135))) != 0) {
            if (CNE.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v135 = v45.intern();
            v47 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 88471, v47);
            if (CNE.c == 0) {
                // goto LABEL_65;
            }
        }
        CNE.c[2] = v135;
        if (((int)(NativeSupport.raw(88472, v134))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v134 = v48.intern();
            v50 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 88472, v50);
        }
        CNE.b[3] = v134;
        if (((int)(NativeSupport.raw(88474, v133))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v133 = v51.intern();
            v53 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 88474, v53);
        }
        CNE.b[4] = v133;
        CNE.b[5] = Long.TYPE;
        if (((int)(NativeSupport.raw(88475, v132))) != 0) {
            if (CNE.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v132 = v54.intern();
            v56 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 88475, v56);
            if (CNE.c == 0) {
                // goto LABEL_65;
            }
        }
        CNE.c[5] = v132;
        if (((int)(NativeSupport.raw(88476, v131))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v131 = v57.intern();
            v59 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 88476, v59);
        }
        CNE.b[6] = v131;
        if (((int)(NativeSupport.raw(88477, v130))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v130 = v60.intern();
            v62 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 88477, v62);
        }
        CNE.b[7] = v130;
        if (((int)(NativeSupport.raw(88478, v129))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v129 = v63.intern();
            v65 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 88478, v65);
        }
        CNE.b[8] = v129;
        CNE.b[9] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(88479, v128))) != 0) {
            if (CNE.c != 0) {
                // goto LABEL_55;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v66 = NativeSupport.newString(stack);
            v128 = v66.intern();
            v68 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 88479, v68);
            if (CNE.c != 0) {
                // label LABEL_55:
                CNE.c[9] = v128;
                if (((int)(NativeSupport.raw(88480, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v127 = v69.intern();
                    v71 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 88480, v71);
                }
                CNE.b[10] = v127;
                if (((int)(NativeSupport.raw(88481, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v126 = v72.intern();
                    v74 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 88481, v74);
                }
                CNE.b[11] = v126;
                if (((int)(NativeSupport.raw(88482, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v125 = v76.intern();
                    v78 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 88482, v78);
                }
                CNE.b[12] = v125;
                if (((int)(NativeSupport.raw(88483, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v124 = v80.intern();
                    v82 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 88483, v82);
                }
                CNE.b[13] = v124;
                if (((int)(NativeSupport.raw(88484, v123))) != 0) {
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
                    v84 = NativeSupport.newString(stack);
                    v123 = v84.intern();
                    v86 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 88484, v86);
                }
                CNE.b[14] = v123;
                if (((int)(NativeSupport.raw(88486, v122))) != 0) {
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
                    v88 = NativeSupport.newString(stack);
                    v122 = v88.intern();
                    v90 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 88486, v90);
                }
                CNE.b[15] = v122;
                if (((int)(NativeSupport.raw(88488, v121))) != 0) {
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
                    v92 = NativeSupport.newString(stack);
                    v121 = v92.intern();
                    v94 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 88488, v94);
                }
                CNE.b[16] = v121;
                if (((int)(NativeSupport.raw(88489, v120))) != 0) {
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
                    v96 = NativeSupport.newString(stack);
                    v120 = v96.intern();
                    v98 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 88489, v98);
                }
                CNE.b[17] = v120;
                if (((int)(NativeSupport.raw(88490, v119))) != 0) {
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
                    v119 = v100.intern();
                    v102 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 88490, v102);
                }
                CNE.b[18] = v119;
                if (((int)(NativeSupport.raw(88492, v118))) != 0) {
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
                    v118 = v104.intern();
                    v106 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 88492, v106);
                }
                CNE.b[19] = v118;
                if (((int)(NativeSupport.raw(88494, v117))) != 0) {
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
                    v117 = v108.intern();
                    v110 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 88494, v110);
                }
                CNE.b[20] = v117;
                if (((int)(NativeSupport.raw(88496, v116))) != 0) {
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
                    v112 = NativeSupport.newString(stack);
                    v116 = v112.intern();
                    v114 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 88496, v114);
                }
                CNE.b[21] = v116;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef37835750  ((JJ)Ljava/lang/Class;)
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

        v53 = CNE.a(arg0);
        v54 = v53;
        if (CNE.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CNE.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CNE.b[0] == 0) || (v15 = CNE.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CNE.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CNE.class == 0) {
            // goto LABEL_41;
        }
        if (CNE.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CNE.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CNE.class, CNE.c);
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
        if (CNE.class == 0) {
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
        if (CNE.class == 0) {
            // goto LABEL_41;
        }
        if (CNE.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CNE.class, CNE.b);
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

    // native EA: 0x46ef37835f30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef378363b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CNE.class == 0) {
            // goto LABEL_4;
        }
        if (CNE.a == 0) {
            // goto LABEL_4;
        }
        v30 = CNE.a(arg0);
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
                if (CNE.class == 0) {
                    // goto LABEL_4;
                }
                if (CNE.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CNE.b(v30);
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

    // native EA: 0x46ef37836790  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CNE.class == 0) {
            // goto LABEL_4;
        }
        if (CNE.a == 0) {
            // goto LABEL_4;
        }
        v150 = CNE.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNE.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CNE.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CNE.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CNE.b[0] != 0) {
            v16 = CNE.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CNE.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CNE.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CNE.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CNE.c[0] != 0) {
                        v150 = CNE.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CNE.c[0] != 0) {
                            v150 = CNE.c[0].substring(v151);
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
                            if (CNE.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNE.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CNE.b(v150);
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
                            if (CNE.c[0] != 0) {
                                v150 = CNE.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CNE.c[0] != 0) {
                                    v150 = CNE.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CNE.c[0] != 0) {
                                        v150 = CNE.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CNE.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CNE.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CNE.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CNE.b == 0) {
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
                                                if (CNE.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CNE.b[(int)v151] = v124;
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
                                                        if (CNE.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CNE.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CNE.b(v150);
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
                                            if (CNE.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNE.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(88485, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 88485, v94);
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
                                                if (((int)(NativeSupport.raw(88487, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 88487, v148);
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
                                            if (CNE.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNE.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CNE.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CNE.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CNE.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CNE.b(&0x34F2DCE9E7FF3);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CNE.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CNE.class == 0) {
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
        v108 = CNE.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CNE.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CNE.b[0].getKey();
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

    // native EA: 0x46ef378387a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37838f20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CNE.class == 0) {
            // goto LABEL_4;
        }
        if (CNE.a == 0) {
            // goto LABEL_4;
        }
        v37 = CNE.a(arg0);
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
                if (CNE.class == 0) {
                    // goto LABEL_4;
                }
                if (CNE.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CNE.b(v37);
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

    // native EA: 0x46ef37839380  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CNE.class == 0) {
            // goto LABEL_4;
        }
        if (CNE.a == 0) {
            // goto LABEL_4;
        }
        v315 = CNE.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNE.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CNE.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CNE.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CNE.b[0] == 0) || (v16 = CNE.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CNE.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CNE.b[0] != 0) {
                v315 = CNE.b[0].getKey();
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
        if (CNE.class == 0) {
            // goto LABEL_4;
        }
        if (CNE.b == 0) {
            // goto LABEL_4;
        }
        v315 = CNE.b(v315);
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
                if (CNE.class == 0) {
                    // goto LABEL_4;
                }
                if (CNE.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CNE.b(v315);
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
        if (CNE.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CNE.a == 0) {
                // goto LABEL_4;
            }
            v315 = CNE.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(88491, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 88491, v105);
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
                v315 = CNE.b(&0x34F2DCE9E7FF3);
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
                            if (CNE.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNE.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CNE.b(v315);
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
                        if (CNE.b == 0) {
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
                        if (CNE.b == 0) {
                            // goto LABEL_289;
                        }
                        CNE.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(88493, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 88493, v172);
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
                        if (((int)(NativeSupport.raw(88495, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 88495, v197);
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
                        if (CNE.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNE.b[0].getName();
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
                        if (CNE.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNE.b[0].getName();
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
                                if (((int)(NativeSupport.raw(88497, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 88497, v223);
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
                        if (CNE.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CNE.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CNE.b(&0x34F2DCE9E7FF3);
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
            if (CNE.class == 0) {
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

    // native EA: 0x46ef3783c8a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 226)) > 0xE) || (, !(_bittest(&16897, (int)(v139 + 30))))) {
            if (((int)v139) != 112) {
                if (CNE.class == 0) {
                    // goto LABEL_19;
                }
                if (CNE.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CNE.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CNE.class, CNE.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CNE.b == 0) {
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
                v139 = NativeSupport.raw(a1, CNE.class, CNE.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CNE.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CNE.class, CNE.a, arg4);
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
                                        if (v139 == 232) {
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
        if (CNE.class == 0) {
            // goto LABEL_19;
        }
        if (CNE.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CNE.class, CNE.c, arg4);
        v20 = env;
        if (CNE.b == 0) {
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
        v139 = NativeSupport.raw(a1, CNE.class, CNE.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CNE.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CNE.class, CNE.a, arg4);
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
                            case 112:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 240:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 235:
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
        if (((int)(NativeSupport.raw(88501, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 88501, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(88502, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 88502, v111);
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
        if (((int)(NativeSupport.raw(88503, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 88503, v114);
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

    // native EA: 0x46ef3783e6e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CNE.a(arg0);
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

    // native EA: 0x46ef3783ed60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CNE.class == 0) {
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
        if (CNE.class == 0) {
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
        if (((int)(NativeSupport.raw(88498, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4E0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 88498, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(88499, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 88499, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(88500, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 88500, v79);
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
            super.<init>(v86, CNE.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3783ff20  (()V)
    // lift confidence: high
    private static void _f49e684e665ae5755d5f14e3bb6949bc() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            CNE.a = odd.Ou(v5.lookupClass());
            CNE.b = new Object[(int)22];
            CNE.c = new String[(int)22];
            CNE.a();
        }
    }

}
