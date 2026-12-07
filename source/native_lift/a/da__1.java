package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/da
public class da {

    public static int J; // I
    public static int q; // I
    public static int M; // I
    public static int C; // I
    public static int e; // I
    private static int p; // I
    private static int d; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public da() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37e82e90  (()Z)
    // lift confidence: low
    public static boolean i() {
            long v6;
            long v8;
            long v12;
            long v16;
            long v20;
            long v33;
            long v36;
            long v37;
            long v41;
            long v44;
            long v46;
            long v53;
            long v62;
            long v69;
            long v71;
            long v72;
            long v77;
            long v80;
            long v82;
            long v89;
            long v97;
            long v104;
            long v106;
            long v112;
            long v116;
            long v117;
            long v118;

        v117.m256i_i64[0] = da.a;
        v6 = v117.m256i_i64[0] ^ 0x6ECDAB59AC8A;
        v117.m256i_i32[3] = (v117.m256i_i64[0] ^ 0xD8C530CCB4F) >> 32;
        v117.m256i_i64[0] = 0xD8C530CCB4F;
        v117.m256i_i32[2] = 23332;
        v117.m256i_i64[3] = v6;
        v117.m256i_i64[2] = v117.m256i_i64[0] ^ 0x14771496B15A2D32;
        if (((int)(NativeSupport.raw(55560, v116))) == 0) {
            v44 = Object.lookup();
            return false;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v53 = MethodType.methodType();
            v44.findStatic();
            v62 = new Class[2];
            v62[0] = Integer.TYPE;
            v62[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v44;
            v72 = &aBxes[3];
            v71[1] = v72;
            v71[2] = v69;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 55560, v77);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v117.m256i_i32[2] = v20.intValue();
        v117.m256i_i32[4] = 2;
        v117.m256i_i64[2] = new Object[v117.m256i_u32[4]];
        if (v117.m256i_i64[2] != 0) {
            *(v117.m256i_u64[2]) = *(v117.m256i_u64[1]);
            v117.m256i_i64[1] = v117.m256i_i64[3];
            v117.m256i_i64[2] = v117.m256i_i64[3];
            v117.m256i_i64[3] = v117.m256i_i64[2];
            v117.m256i_i64[3] = Integer.valueOf(v117.m256i_u64[3]);
            v118 = 1;
            v117.m256i_i64[3] = v118;
            if (v117.m256i_i64[2] != 0) {
                v117.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v117.m256i_u64[1]) = *v117.m256i_i8;
                v117.m256i_i64[0] = v117.m256i_i64[2];
                *(v117.m256i_u64[2]) = *(v117.m256i_u64[1]);
                v117.m256i_i64[1] = v117.m256i_i64[3];
                v117.m256i_i64[2] = Long.valueOf(v117.m256i_u64[2]);
                v117.m256i_i32[6] = 0;
                v117.m256i_i64[2] = v117.m256i_i64[3];
                v117.m256i_i64[3] = v117.m256i_i64[2];
                v117.m256i_i64[1][0] = /*value unresolved*/ null;
                v117.m256i_i64[1] = 0xD55BD888ECC3EB4B;
                v117.m256i_i64[2] = v6;
                if (((int)(NativeSupport.raw(55564, v116))) == 0) {
                    v80 = Object.lookup();
                    return false;
                    v82 = new Class[3];
                    v82[0] = MethodHandles.Lookup.class;
                    v82[1] = String.class;
                    v82[2] = MethodType.class;
                    v89 = MethodType.methodType();
                    return false;
                    v80.findStatic();
                    v97 = new Class[3];
                    v97[0] = Object.class;
                    v97[1] = Long.TYPE;
                    v97[2] = Long.TYPE;
                    v104 = MethodType.methodType();
                    v106 = new Object[3];
                    v106[0] = v80;
                    v106[1] = "Z";
                    v106[2] = v104;
                    v116 = InternalUtil.invokeMethodHandle();
                    v116 = InternalUtil.spreadOf();
                    v112 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 55564, v112);
                }
                v33 = new Object[3];
                v33[0] = v117.m256i_i64[0];
                v36 = Long.valueOf();
                v33[1] = v36;
                v37 = Long.valueOf();
                v33[2] = v37;
                v41 = InternalUtil.invokeSpread();
                v117.m256i_i32[0] = (int)(v41.booleanValue());
        }
        }
    }

    // native EA: 0x46ef37e817f0  (()[I)
    // lift confidence: low
    public static int[] d() {
            long v6;
            long v8;
            long v12;
            long v16;
            long v20;
            long v33;
            long v36;
            long v37;
            long v41;
            long v43;
            long v45;
            long v52;
            long v61;
            long v68;
            long v70;
            long v71;
            long v76;
            long v79;
            long v81;
            long v88;
            long v93;
            long v96;
            long v103;
            long v105;
            long v111;
            long v116;
            long v117;
            long v118;

        v117.m256i_i64[0] = da.a;
        v6 = v117.m256i_i64[0] ^ 0x325072F5AF5E;
        v117.m256i_i32[3] = (v117.m256i_i64[0] ^ 0x2FC1627E87D9) >> 32;
        v117.m256i_i64[0] = 0x2FC1627E87D9;
        v117.m256i_i32[2] = 14999;
        v117.m256i_i64[3] = v6;
        v117.m256i_i64[2] = v117.m256i_i64[0] ^ 0x7FC3149CF3B3CC80;
        if (((int)(NativeSupport.raw(55561, v116))) == 0) {
            v43 = Object.lookup();
            return null;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v43.findStatic();
            v61 = new Class[2];
            v61[0] = Integer.TYPE;
            v61[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v43;
            v71 = &aBxes[3];
            v70[1] = v71;
            v70[2] = v68;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(a1, 55561, v76);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v117.m256i_i32[2] = v20.intValue();
        v117.m256i_i32[4] = 2;
        v117.m256i_i64[2] = new Object[v117.m256i_u32[4]];
        if (v117.m256i_i64[2] != 0) {
            *(v117.m256i_u64[2]) = *(v117.m256i_u64[1]);
            v117.m256i_i64[1] = v117.m256i_i64[3];
            v117.m256i_i64[2] = v117.m256i_i64[3];
            v117.m256i_i64[3] = v117.m256i_i64[2];
            v117.m256i_i64[3] = Integer.valueOf(v117.m256i_u64[3]);
            v118 = 1;
            v117.m256i_i64[3] = v118;
            if (v117.m256i_i64[2] != 0) {
                v117.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v117.m256i_u64[1]) = *v117.m256i_i8;
                v117.m256i_i64[0] = v117.m256i_i64[2];
                *(v117.m256i_u64[2]) = *(v117.m256i_u64[1]);
                v117.m256i_i64[1] = v117.m256i_i64[3];
                v117.m256i_i64[2] = Long.valueOf(v117.m256i_u64[2]);
                v117.m256i_i32[6] = 0;
                v117.m256i_i64[2] = v117.m256i_i64[3];
                v117.m256i_i64[3] = v117.m256i_i64[2];
                v117.m256i_i64[1][0] = /*value unresolved*/ null;
                v117.m256i_i64[1] = 0xD68FD20991511985;
                v117.m256i_i64[2] = v6;
                if (((int)(NativeSupport.raw(55563, v116))) == 0) {
                    v79 = Object.lookup();
                    return null;
                    v81 = new Class[3];
                    v81[0] = MethodHandles.Lookup.class;
                    v81[1] = String.class;
                    v81[2] = MethodType.class;
                    v88 = MethodType.methodType();
                    return null;
                    v79.findStatic();
                    return null;
                    v93 = new Class[3];
                    v96 = env;
                    NativeSupport.raw(a1, v93, 0, Object.class);
                    v93[1] = Long.TYPE;
                    v93[2] = Long.TYPE;
                    v103 = MethodType.methodType();
                    v105 = new Object[3];
                    v105[0] = v79;
                    v105[1] = "Z";
                    v105[2] = v103;
                    v116 = InternalUtil.invokeMethodHandle();
                    v116 = InternalUtil.spreadOf();
                    v111 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(a1, 55563, v111);
                }
                v33 = new Object[3];
                v33[0] = v117.m256i_i64[0];
                v36 = Long.valueOf();
                v33[1] = v36;
                v37 = Long.valueOf();
                v33[2] = v37;
                v41 = InternalUtil.invokeSpread();
                v117.m256i_i64[0] = v41;
        }
        }
    }

    // native EA: 0x46ef37e843f0  (()Z)
    // lift confidence: low
    public static boolean t() {
            long v13;
            long v16;
            long v17;
            long v21;
            long v24;
            long v26;
            long v33;
            long v41;
            long v48;
            long v50;
            long v56;
            long v59;
            long v60;

        v60.m256i_i64[0] = da.a;
        v60.m256i_i64[2] = 0x314326E5D98D;
        v60.m256i_i32[3] = (v60.m256i_i64[0] ^ 0x786BA9ED1159) >> 32;
        v60.m256i_i64[0] = 0x786BA9ED1159;
        v60.m256i_i32[2] = 1;
        v60.m256i_i64[1] = new Object[v60.m256i_u32[2]];
        if (v60.m256i_i64[1] != 0) {
            *(v60.m256i_u64[1]) = *v60.m256i_i8;
            v60.m256i_i64[0] = v60.m256i_i64[2];
            *(v60.m256i_u64[2]) = *(v60.m256i_u64[1]);
            v60.m256i_i64[1] = v60.m256i_i64[3];
            v60.m256i_i64[2] = Long.valueOf(v60.m256i_u64[2]);
            v60.m256i_i32[6] = 0;
            v60.m256i_i64[2] = v60.m256i_i64[3];
            v60.m256i_i64[3] = v60.m256i_i64[2];
            v60.m256i_i64[1][0] = /*value unresolved*/ null;
            v60.m256i_i64[1] = 0xB107B13281FF2C0F;
            v60.m256i_i64[2] = v60.m256i_i64[0] ^ 0x49288F08C8D4;
            if (((int)(NativeSupport.raw(55562, v59))) == 0) {
                v24 = Object.lookup();
                return false;
                v26 = new Class[3];
                v26[0] = MethodHandles.Lookup.class;
                v26[1] = String.class;
                v26[2] = MethodType.class;
                v33 = MethodType.methodType();
                return false;
                v24.findStatic();
                v41 = new Class[3];
                v41[0] = Object.class;
                v41[1] = Long.TYPE;
                v41[2] = Long.TYPE;
                v48 = MethodType.methodType();
                v50 = new Object[3];
                v50[0] = v24;
                v50[1] = "Z";
                v50[2] = v48;
                v59 = InternalUtil.invokeMethodHandle();
                v59 = InternalUtil.spreadOf();
                v56 = NewGlobalRef(v59);
                v59 = sub_46EF4360ED20(env, 55562, v56);
            }
            v13 = new Object[3];
            v13[0] = v60.m256i_i64[0];
            v16 = Long.valueOf();
            v13[1] = v16;
            v17 = Long.valueOf();
            v13[2] = v17;
            v21 = InternalUtil.invokeSpread();
            v60.m256i_i32[0] = (int)(v21.booleanValue());
        }
    }

    // native EA: 0x46ef37e84ef0  ((ILjava/lang/String;)J)
    // lift confidence: low
    public static long y(int arg0, String arg1) {
            long v11;
            long v13;
            long v17;
            long v21;
            long v25;
            long v31;
            long v32;
            long v37;
            long v41;
            long v43;
            long v48;
            long v49;
            long v53;
            long v56;
            long v58;
            long v65;
            long v74;
            long v81;
            long v83;
            long v84;
            long v89;
            long v92;
            long v94;
            long v101;
            long v110;
            long v116;
            long v118;
            long v124;
            long v129;

        v11 = da.a ^ 0x53A182C6D401;
        if (((int)(NativeSupport.raw(55565, v129))) == 0) {
            v56 = Object.lookup();
            return 0L;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v56.findStatic();
            v74 = new Class[2];
            v74[0] = Integer.TYPE;
            v74[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v56;
            v84 = &aBxes[3];
            v83[1] = v84;
            v83[2] = v81;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 55565, v89);
        }
        v13 = new Object[2];
        v17 = Integer.valueOf();
        v13[0] = v17;
        v21 = Long.valueOf();
        v13[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v31 = Long.valueOf(da.a ^ 0x2FA13D46C36E);
        // [invalid target] da.a ^ 0x2FA13D46C36E[0] = /*value unresolved*/ null;
        v32 = v25.intValue();
        v37 = Integer.valueOf(v32);
        if ((v25.intValue()) == 0) {
            // goto LABEL_74;
        }
        v25.intValue()[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_74;
        }
        arg1[0] = /*value unresolved*/ null;
        v41 = Integer.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55566, v129))) == 0) {
                v92 = Object.lookup();
                return 0L;
                v94 = new Class[3];
                v94[0] = MethodHandles.Lookup.class;
                v94[1] = String.class;
                v94[2] = MethodType.class;
                v101 = MethodType.methodType();
                return 0L;
                v92.findStatic();
                v110 = new Class[3];
                v110[0] = Object.class;
                v110[1] = Long.TYPE;
                v110[2] = Long.TYPE;
                v116 = MethodType.methodType();
                v118 = new Object[3];
                v118[0] = v92;
                v118[1] = "Z";
                v118[2] = v116;
                v129 = InternalUtil.invokeMethodHandle();
                v129 = InternalUtil.spreadOf();
                v124 = NewGlobalRef(v129);
                v129 = sub_46EF4360ED20(env, 55566, v124);
            }
            v43 = new Object[3];
            v43[0] = arg0;
            v48 = Long.valueOf();
            v43[1] = v48;
            v49 = Long.valueOf();
            v43[2] = v49;
            v53 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_74:
        }
    }

    // native EA: 0x46ef37e865c0  ((ILjava/lang/String;)J)
    // lift confidence: low
    public static long W(int arg0, String arg1) {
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
            long v57;
            long v63;
            long v65;
            long v71;
            Object[] v75 = new Object[9];

        v11 = da.a ^ 0x337F7781D27C;
        v16 = Long.valueOf(da.a ^ 0x4940B3B927B7);
        // [invalid target] da.a ^ 0x4940B3B927B7[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_30;
        }
        arg1[0] = /*value unresolved*/ null;
        v23 = Integer.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55567, stack))) == 0) {
                v39 = Object.lookup();
                return 0L;
                v41 = new Class[3];
                v41[0] = MethodHandles.Lookup.class;
                v41[1] = String.class;
                v41[2] = MethodType.class;
                v48 = MethodType.methodType();
                return 0L;
                v39.findStatic();
                v57 = new Class[3];
                v57[0] = Object.class;
                v57[1] = Long.TYPE;
                v57[2] = Long.TYPE;
                v63 = MethodType.methodType();
                v65 = new Object[3];
                v65[0] = v39;
                v65[1] = "Z";
                v65[2] = v63;
                v71 = NewGlobalRef(InternalUtil.spreadOf());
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

    // native EA: 0x46ef37e872a0  ((JI)[I)
    // lift confidence: low
    public static int[] y(long arg0, int arg1) {
            long v11;
            long v16;
            long v21;
            long v26;
            long v28;
            long v31;
            long v32;
            long v36;
            long v39;
            long v41;
            long v48;
            long v53;
            long v56;
            long v63;
            long v65;
            long v71;
            long v76;

        v11 = da.a ^ 0x75412E419DB0;
        v16 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        v21 = Integer.valueOf(arg1);
        if (arg1 != 0) {
            arg1[0] = /*value unresolved*/ null;
            v26 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55568, v76))) == 0) {
                v39 = Object.lookup();
                return null;
                v41 = new Class[3];
                v41[0] = MethodHandles.Lookup.class;
                v41[1] = String.class;
                v41[2] = MethodType.class;
                v48 = MethodType.methodType();
                return null;
                v39.findStatic();
                return null;
                v53 = new Class[3];
                v56 = env;
                NativeSupport.raw(a1, v53, 0, Object.class);
                v53[1] = Long.TYPE;
                v53[2] = Long.TYPE;
                v63 = MethodType.methodType();
                v65 = new Object[3];
                v65[0] = v39;
                v65[1] = "Z";
                v65[2] = v63;
                v76 = InternalUtil.invokeMethodHandle();
                v76 = InternalUtil.spreadOf();
                v71 = NewGlobalRef(v76);
                v76 = sub_46EF4360ED20(a1, 55568, v71);
            }
            v28 = new Object[3];
            v28[0] = arg0;
            v31 = Long.valueOf();
            v28[1] = v31;
            v32 = Long.valueOf();
            v28[2] = v32;
            v36 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef37e87f80  ((Ljava/lang/String;[F[I)J)
    // lift confidence: low
    public static long d(String arg0, float[] arg1, int[] arg2) {
            long v12;
            long v13;
            long v15;
            long v19;
            long v23;
            long v27;
            long v33;
            long v38;
            long v42;
            long v46;
            long v51;
            long v52;
            long v56;
            long v59;
            long v62;
            long v70;
            long v79;
            long v86;
            long v88;
            long v89;
            long v94;
            long v97;
            long v99;
            long v106;
            long v115;
            long v121;
            long v123;
            long v129;
            long v133;
            long v136;

        v12 = da.a ^ 0x474E72BC3D0A;
        v13 = da.a ^ 0x6B161D4707B6;
        if (((int)(NativeSupport.raw(55569, v133))) == 0) {
            v59 = Object.lookup();
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v70 = MethodType.methodType();
            v136 = v59.findStatic();
            v79 = new Class[2];
            v79[0] = Integer.TYPE;
            v79[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v59;
            v89 = &aBxes[3];
            v88[1] = v89;
            v88[2] = v86;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 55569, v94);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v33 = Long.valueOf(v13);
        v13[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_75;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_75;
        }
        arg1[0] = /*value unresolved*/ null;
        v38 = v27.intValue();
        v42 = Integer.valueOf(v38);
        if ((v27.intValue()) == 0) {
            // goto LABEL_75;
        }
        v27.intValue()[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55570, v133))) == 0) {
                v97 = Object.lookup();
                return 0L;
                v99 = new Class[3];
                v99[0] = MethodHandles.Lookup.class;
                v99[1] = String.class;
                v99[2] = MethodType.class;
                v106 = MethodType.methodType();
                return 0L;
                v97.findStatic();
                v115 = new Class[3];
                v115[0] = Object.class;
                v115[1] = Long.TYPE;
                v115[2] = Long.TYPE;
                v121 = MethodType.methodType();
                v123 = new Object[3];
                v123[0] = v97;
                v123[1] = "Z";
                v123[2] = v121;
                v133 = InternalUtil.invokeMethodHandle();
                v133 = InternalUtil.spreadOf();
                v129 = NewGlobalRef(v133);
                v133 = sub_46EF4360ED20(env, 55570, v129);
            }
            v46 = new Object[3];
            v46[0] = arg0;
            v51 = Long.valueOf();
            v46[1] = v51;
            v52 = Long.valueOf();
            v46[2] = v52;
            v56 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_75:
        }
    }

    // native EA: 0x46ef37e8a300  ((JLjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;)J)
    // lift confidence: low
    public static long R(long arg0, MemorySegment arg1, MemorySegment arg2) {
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v31;
            long v34;
            long v39;
            long v41;
            long v42;
            long v43;
            long v45;
            long v48;
            long v49;
            long v53;
            long v57;
            long v59;
            long v66;
            long v75;
            long v82;
            long v84;
            long v85;
            long v90;
            long v92;
            long v94;
            long v101;
            long v108;
            long v114;
            long v116;
            long v122;
            long v126;
            long v128;

        if (arg1 == 0) {
            // goto LABEL_52;
        }
        if (arg2 == 0) {
            // goto LABEL_52;
        }
        v14 = da.a ^ 0x40722F6B8AEA;
        if (((int)(NativeSupport.raw(55576, v126))) == 0) {
            v57 = Object.lookup();
            return 0L;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            v57.findStatic();
            v75 = new Class[2];
            v75[0] = Integer.TYPE;
            v75[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v57;
            v85 = &aBxes[3];
            v84[1] = v85;
            v84[2] = v82;
            v126 = InternalUtil.invokeMethodHandle();
            v126 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 55576, v90);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        return 0L;
        v31 = v28.intValue();
        v128 = 4;
        v34 = Integer.valueOf(v31);
        if ((v28.intValue()) != 0) {
            v28.intValue()[0] = /*value unresolved*/ null;
            v39 = Long.valueOf(da.a ^ 0x6CA7BA863C9A);
        // [invalid target] da.a ^ 0x6CA7BA863C9A[0] = /*value unresolved*/ null;
            v41 = Long.valueOf(arg2.address());
            arg2.address()[0] = /*value unresolved*/ null;
            v42 = Long.valueOf(arg1.address());
            arg1.address()[0] = /*value unresolved*/ null;
            v43 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55579, v126))) == 0) {
                v92 = Object.lookup();
                return 0L;
                v94 = new Class[3];
                v94[0] = MethodHandles.Lookup.class;
                v94[1] = String.class;
                v94[2] = MethodType.class;
                v101 = MethodType.methodType();
                return 0L;
                v92.findStatic();
                v108 = new Class[3];
                v108[0] = Object.class;
                v108[1] = Long.TYPE;
                v108[2] = Long.TYPE;
                v114 = MethodType.methodType();
                v116 = new Object[3];
                v116[0] = v92;
                v116[1] = "Z";
                v116[2] = v114;
                v126 = InternalUtil.invokeMethodHandle();
                v126 = InternalUtil.spreadOf();
                v122 = NewGlobalRef(v126);
                v126 = sub_46EF4360ED20(env, 55579, v122);
            }
            v45 = new Object[3];
            v45[0] = arg0;
            v48 = Long.valueOf();
            v45[1] = v48;
            v49 = Long.valueOf();
            v45[2] = v49;
            v53 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_52:
        }
    }

    // native EA: 0x46ef37e89660  ((Ljava/lang/String;I)V)
    // lift confidence: low
    public static void M(String arg0, int arg1) {
            long v11;
            long v16;
            long v21;
            long v25;
            long v30;
            long v31;
            long v37;
            long v39;
            long v46;
            long v54;
            long v63;
            long v65;
            long v71;
            Object[] v75 = new Object[9];

        v11 = da.a ^ 0x7717C188DB52;
        v16 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        v21 = Integer.valueOf(arg1);
        if (arg1 == 0) {
            // goto LABEL_28;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55571, stack))) == 0) {
                v37 = Object.lookup();
                return;
                v39 = new Class[3];
                v39[0] = MethodHandles.Lookup.class;
                v39[1] = String.class;
                v39[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v37.findStatic();
                v54 = new Class[3];
                v54[0] = Object.class;
                v54[1] = Long.TYPE;
                v54[2] = Long.TYPE;
                v63 = MethodType.methodType();
                v65 = new Object[3];
                v65[0] = v37;
                v65[1] = "Z";
                v65[2] = v63;
                v71 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v25 = new Object[3];
            v25[0] = arg0;
            v30 = Long.valueOf();
            v25[1] = v30;
            v31 = Long.valueOf();
            v25[2] = v31;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_28:
        }
    }

    // native EA: 0x46ef37e8bac0  ((Ljava/lang/String;JJJIJ)V)
    // lift confidence: low
    public static void V(String arg0, long arg1, long arg2, long arg3, int arg4, long arg5) {
            long v19;
            long v24;
            long v29;
            long v31;
            long v32;
            long v36;
            long v38;
            long v41;
            long v42;
            long v48;
            long v50;
            long v57;
            long v65;
            long v72;
            long v74;
            long v80;
            long v83;

        v19 = Long.valueOf(arg5);
        arg5[0] = /*value unresolved*/ null;
        v24 = Integer.valueOf(arg4);
        if (arg4 == 0) {
            // goto LABEL_37;
        }
        arg4[0] = /*value unresolved*/ null;
        v29 = Long.valueOf(arg3);
        arg3[0] = /*value unresolved*/ null;
        v31 = Long.valueOf(arg2);
        arg2[0] = /*value unresolved*/ null;
        v32 = Long.valueOf(arg1);
        arg1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            v36 = Long.valueOf(0xEBE598E4BD8);
            0xEBE598E4BD8[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55572, v83))) == 0) {
                v48 = Object.lookup();
                return;
                v50 = new Class[3];
                v50[0] = MethodHandles.Lookup.class;
                v50[1] = String.class;
                v50[2] = MethodType.class;
                v57 = MethodType.methodType();
                return;
                v48.findStatic();
                v65 = new Class[3];
                v65[0] = Object.class;
                v65[1] = Long.TYPE;
                v65[2] = Long.TYPE;
                v72 = MethodType.methodType();
                v74 = new Object[3];
                v74[0] = v48;
                v74[1] = "Z";
                v74[2] = v72;
                v83 = InternalUtil.invokeMethodHandle();
                v83 = InternalUtil.spreadOf();
                v80 = NewGlobalRef(v83);
                v83 = sub_46EF4360ED20(env, 55572, v80);
            }
            v38 = new Object[3];
            v38[0] = 0xEBE598E4BD8;
            v41 = Long.valueOf();
            v38[1] = v41;
            v42 = Long.valueOf();
            v38[2] = v42;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_37:
        }
    }

    // native EA: 0x46ef37e8ca20  ((Ljava/lang/String;)[J)
    // lift confidence: low
    public static long[] T(String arg0) {
            long v9;
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            long v27;
            long v30;
            long v35;
            long v39;
            long v42;
            long v43;
            long v47;
            long v49;
            long v51;
            long v58;
            long v67;
            long v74;
            long v76;
            long v77;
            long v82;
            long v85;
            long v87;
            long v94;
            long v99;
            long v102;
            long v111;
            long v113;
            long v119;
            long v124;
            long v126;

        v9 = da.a ^ 0x7F0F41CEA016;
        v10 = da.a ^ 0x48A107D23DD7;
        if (((int)(NativeSupport.raw(55573, v124))) == 0) {
            v49 = Object.lookup();
            return null;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            v49.findStatic();
            v67 = new Class[2];
            v67[0] = Integer.TYPE;
            v67[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v49;
            v77 = &aBxes[3];
            v76[1] = v77;
            v76[2] = v74;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 55573, v82);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v27 = v24.intValue();
        v126 = 2;
        v30 = Integer.valueOf(v27);
        if ((v24.intValue()) == 0) {
            // goto LABEL_67;
        }
        v24.intValue()[0] = /*value unresolved*/ null;
        v35 = Long.valueOf(v10);
        v10[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55574, v124))) == 0) {
                v85 = Object.lookup();
                return null;
                v87 = new Class[3];
                v87[0] = MethodHandles.Lookup.class;
                v87[1] = String.class;
                v87[2] = MethodType.class;
                v94 = MethodType.methodType();
                return null;
                v85.findStatic();
                return null;
                v99 = new Class[3];
                v102 = env;
                NativeSupport.raw(a1, v99, 0, Object.class);
                v99[1] = Long.TYPE;
                v99[2] = Long.TYPE;
                v111 = MethodType.methodType();
                v113 = new Object[3];
                v113[0] = v85;
                v113[1] = "Z";
                v113[2] = v111;
                v124 = InternalUtil.invokeMethodHandle();
                v124 = InternalUtil.spreadOf();
                v119 = NewGlobalRef(v124);
                v124 = sub_46EF4360ED20(a1, 55574, v119);
            }
            v39 = new Object[3];
            v39[0] = arg0;
            v42 = Long.valueOf();
            v39[1] = v42;
            v43 = Long.valueOf();
            v39[2] = v43;
            v47 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_67:
        }
    }

    // native EA: 0x46ef37e8df60  ((JII)V)
    // lift confidence: low
    public static void i(long arg0, int arg1, int arg2) {
            long v12;
            long v19;
            long v21;
            long v26;
            long v28;
            long v30;
            long v33;
            long v34;
            long v40;
            long v42;
            long v49;
            long v57;
            long v64;
            long v66;
            long v72;
            long v76;
            Object[] v77 = new Object[10];

        v12 = da.a ^ 0x5787441D6685;
        v76 = 3;
        v19 = Integer.valueOf(arg2);
        if (arg2 == 0) {
            // goto LABEL_30;
        }
        arg2[0] = /*value unresolved*/ null;
        v21 = Integer.valueOf(arg1);
        if (arg1 != 0) {
            arg1[0] = /*value unresolved*/ null;
            v26 = Long.valueOf(v12);
            v12[0] = /*value unresolved*/ null;
            v28 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55575, stack))) == 0) {
                v40 = Object.lookup();
                return;
                v42 = new Class[3];
                v42[0] = MethodHandles.Lookup.class;
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v49 = MethodType.methodType();
                return;
                v40.findStatic();
                v57 = new Class[3];
                v57[0] = Object.class;
                v57[1] = Long.TYPE;
                v57[2] = Long.TYPE;
                v64 = MethodType.methodType();
                v66 = new Object[3];
                v66[0] = v40;
                v66[1] = "Z";
                v66[2] = v64;
                v72 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v30 = new Object[3];
            v30[0] = arg0;
            v33 = Long.valueOf();
            v30[1] = v33;
            v34 = Long.valueOf();
            v30[2] = v34;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_30:
        }
    }

    // native EA: 0x46ef37e8ec90  ((JIJJJIJ)V)
    // lift confidence: low
    public static void C(long arg0, int arg1, long arg2, long arg3, long arg4, int arg5, long arg6) {
            long v16;
            long v21;
            long v26;
            long v31;
            long v33;
            long v34;
            long v35;
            long v40;
            long v45;
            long v47;
            long v50;
            long v51;
            long v57;
            long v59;
            long v66;
            long v74;
            long v81;
            long v83;
            long v89;
            Object[] v93 = new Object[10];

        v16 = da.a ^ 0xD38E495A576;
        v21 = Long.valueOf(arg6);
        arg6[0] = /*value unresolved*/ null;
        v26 = Integer.valueOf(arg5);
        if (arg5 == 0) {
            // goto LABEL_44;
        }
        arg5[0] = /*value unresolved*/ null;
        v31 = Long.valueOf(v16);
        v16[0] = /*value unresolved*/ null;
        v33 = Long.valueOf(arg4);
        arg4[0] = /*value unresolved*/ null;
        v34 = Long.valueOf(arg3);
        arg3[0] = /*value unresolved*/ null;
        v35 = Long.valueOf(arg2);
        arg2[0] = /*value unresolved*/ null;
        v40 = Integer.valueOf(arg1);
        if (arg1 != 0) {
            arg1[0] = /*value unresolved*/ null;
            v45 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55577, stack))) == 0) {
                v57 = Object.lookup();
                return;
                v59 = new Class[3];
                v59[0] = MethodHandles.Lookup.class;
                v59[1] = String.class;
                v59[2] = MethodType.class;
                v66 = MethodType.methodType();
                return;
                v57.findStatic();
                v74 = new Class[3];
                v74[0] = Object.class;
                v74[1] = Long.TYPE;
                v74[2] = Long.TYPE;
                v81 = MethodType.methodType();
                v83 = new Object[3];
                v83[0] = v57;
                v83[1] = "Z";
                v83[2] = v81;
                v89 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v47 = new Object[3];
            v47[0] = arg0;
            v50 = Long.valueOf();
            v47[1] = v50;
            v51 = Long.valueOf();
            v47[2] = v51;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_44:
        }
    }

    // native EA: 0x46ef37e8fde0  ((J)Z)
    // lift confidence: low
    public static boolean l(long arg0) {
            long v9;
            long v15;
            long v17;
            long v19;
            long v22;
            long v23;
            long v27;
            long v30;
            long v32;
            long v39;
            long v47;
            long v54;
            long v56;
            long v62;
            long v65;

        v9 = da.a ^ 0x2339D826F385;
        v15 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v17 = Long.valueOf(arg0);
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(55578, v65))) == 0) {
            v30 = Object.lookup();
            return false;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            return false;
            v30.findStatic();
            v47 = new Class[3];
            v47[0] = Object.class;
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v30;
            v56[1] = "Z";
            v56[2] = v54;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 55578, v62);
        }
        v19 = new Object[3];
        v19[0] = arg0;
        v22 = Long.valueOf();
        v19[1] = v22;
        v23 = Long.valueOf();
        v19[2] = v23;
        v27 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37e90990  (()V)
    // lift confidence: low
    public static void e() {
            long v13;
            long v16;
            long v17;
            long v22;
            long v24;
            long v31;
            long v39;
            long v46;
            long v48;
            long v54;
            long v57;
            long v58;

        v58.m256i_i64[0] = da.a;
        v58.m256i_i64[2] = 0x4BB2788E0EFA;
        v58.m256i_i32[3] = (v58.m256i_i64[0] ^ 0x2D87A604AEF) >> 32;
        v58.m256i_i64[0] = 0x2D87A604AEF;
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
            v58.m256i_i64[1] = 0x3DC72A1E353B7399;
            v58.m256i_i64[2] = v58.m256i_i64[0] ^ 0x496A02EE4415;
            if (((int)(NativeSupport.raw(55580, v57))) == 0) {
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
                v48[1] = "Z";
                v48[2] = v46;
                v57 = InternalUtil.invokeMethodHandle();
                v57 = InternalUtil.spreadOf();
                v54 = NewGlobalRef(v57);
                v57 = sub_46EF4360ED20(env, 55580, v54);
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

    // native EA: 0x46ef37e91410  ((JF)Z)
    // lift confidence: low
    public static boolean q(long arg0, float arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            boolean v25;
            float v26;
            long v28;
            long v32;
            long v37;
            long v39;
            long v41;
            long v44;
            long v45;
            long v49;
            long v52;
            long v55;
            long v63;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v91;
            long v93;
            long v100;
            long v108;
            long v115;
            long v117;
            long v123;
            long v128;
            Object[] v129 = new Object[5];
            long v130;

        v11 = da.a ^ 0x108767582ACC;
        if (((int)(NativeSupport.raw(55581, v128))) == 0) {
            v52 = Object.lookup();
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v63 = MethodType.methodType();
            v52.findStatic();
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v52;
            v82[1] = "Z";
            v82[2] = v80;
            v128 = InternalUtil.invokeMethodHandle();
            v128 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 55581, v88);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = ((int)(v23.intValue())) == 0;
        v23.intValue() = arg1;
        if ((!v25) || (v26 = 0.0, arg1 >= 0.0)) {
            v26 = sub_46EF4360F650(env);
        }
        v129 = v26 * 65536.0;
        v28 = NativeSupport.raw(env);
        v130 = 2;
        v32 = Integer.valueOf(v28);
        if ((NativeSupport.raw(env)) != 0) {
            NativeSupport.raw(env)[0] = /*value unresolved*/ null;
            v37 = Long.valueOf(NativeSupport.raw(env));
            NativeSupport.raw(env)[0] = /*value unresolved*/ null;
            v39 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55586, v128))) == 0) {
                v91 = Object.lookup();
                return false;
                v93 = new Class[3];
                v93[0] = MethodHandles.Lookup.class;
                v93[1] = String.class;
                v93[2] = MethodType.class;
                v100 = MethodType.methodType();
                return false;
                v91.findStatic();
                v108 = new Class[3];
                v108[0] = Object.class;
                v108[1] = Long.TYPE;
                v108[2] = Long.TYPE;
                v115 = MethodType.methodType();
                v117 = new Object[3];
                v117[0] = v91;
                v117[1] = "Z";
                v117[2] = v115;
                v128 = InternalUtil.invokeMethodHandle();
                v128 = InternalUtil.spreadOf();
                v123 = NewGlobalRef(v128);
                v128 = sub_46EF4360ED20(env, 55586, v123);
            }
            v41 = new Object[3];
            v41[0] = arg0;
            v44 = Long.valueOf();
            v41[1] = v44;
            v45 = Long.valueOf();
            v41[2] = v45;
            v49 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef37e92a90  ((JI)V)
    // lift confidence: low
    public static void L(long arg0, int arg1) {
            long v11;
            long v17;
            long v22;
            long v24;
            long v26;
            long v29;
            long v30;
            long v36;
            long v38;
            long v45;
            long v53;
            long v60;
            long v62;
            long v68;
            long v71;
            long v73;

        v11 = da.a ^ 0x26359578D077;
        v73 = 2;
        v17 = Integer.valueOf(arg1);
        if (arg1 != 0) {
            arg1[0] = /*value unresolved*/ null;
            v22 = Long.valueOf(v11);
            v11[0] = /*value unresolved*/ null;
            v24 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55583, v71))) == 0) {
                v36 = Object.lookup();
                return;
                v38 = new Class[3];
                v38[0] = MethodHandles.Lookup.class;
                v38[1] = String.class;
                v38[2] = MethodType.class;
                v45 = MethodType.methodType();
                return;
                v36.findStatic();
                v53 = new Class[3];
                v53[0] = Object.class;
                v53[1] = Long.TYPE;
                v53[2] = Long.TYPE;
                v60 = MethodType.methodType();
                v62 = new Object[3];
                v62[0] = v36;
                v62[1] = "Z";
                v62[2] = v60;
                v71 = InternalUtil.invokeMethodHandle();
                v71 = InternalUtil.spreadOf();
                v68 = NewGlobalRef(v71);
                v71 = sub_46EF4360ED20(env, 55583, v68);
            }
            v26 = new Object[3];
            v26[0] = arg0;
            v29 = Long.valueOf();
            v26[1] = v29;
            v30 = Long.valueOf();
            v26[2] = v30;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef37e93700  ((JJJJIJ)V)
    // lift confidence: low
    public static void x(long arg0, long arg1, long arg2, long arg3, int arg4, long arg5) {
            long v15;
            long v21;
            long v22;
            long v27;
            long v32;
            long v34;
            long v35;
            long v36;
            long v38;
            long v41;
            long v42;
            long v48;
            long v50;
            long v57;
            long v65;
            long v72;
            long v74;
            long v80;
            long v83;

        v15 = da.a ^ 0x4F10ED3873F9;
        v21 = Long.valueOf(v15);
        v15[0] = /*value unresolved*/ null;
        v22 = Long.valueOf(arg5);
        arg5[0] = /*value unresolved*/ null;
        v27 = Integer.valueOf(arg4);
        if (arg4 != 0) {
            arg4[0] = /*value unresolved*/ null;
            v32 = Long.valueOf(arg3);
            arg3[0] = /*value unresolved*/ null;
            v34 = Long.valueOf(arg2);
            arg2[0] = /*value unresolved*/ null;
            v35 = Long.valueOf(arg1);
            arg1[0] = /*value unresolved*/ null;
            v36 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55584, v83))) == 0) {
                v48 = Object.lookup();
                return;
                v50 = new Class[3];
                v50[0] = MethodHandles.Lookup.class;
                v50[1] = String.class;
                v50[2] = MethodType.class;
                v57 = MethodType.methodType();
                return;
                v48.findStatic();
                v65 = new Class[3];
                v65[0] = Object.class;
                v65[1] = Long.TYPE;
                v65[2] = Long.TYPE;
                v72 = MethodType.methodType();
                v74 = new Object[3];
                v74[0] = v48;
                v74[1] = "Z";
                v74[2] = v72;
                v83 = InternalUtil.invokeMethodHandle();
                v83 = InternalUtil.spreadOf();
                v80 = NewGlobalRef(v83);
                v83 = sub_46EF4360ED20(env, 55584, v80);
            }
            v38 = new Object[3];
            v38[0] = arg0;
            v41 = Long.valueOf();
            v38[1] = v41;
            v42 = Long.valueOf();
            v38[2] = v42;
            InternalUtil.invokeSpread();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37e946a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37e946b0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xFC9;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (da.c == 0) {
            // goto LABEL_206;
        }
        v158 = da.c.get(v9);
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
        if (da.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= da.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(da.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(da.b, v40, 2);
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
        if (da.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = da.f.get(v158);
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
            if (((int)(NativeSupport.raw(55587, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 55587, v119);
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
            if (((int)(NativeSupport.raw(55591, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 55591, v125);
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
                        if (((int)(NativeSupport.raw(55594, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x610064002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 55594, v155);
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
            if (da.class == 0) {
                // goto LABEL_185;
            }
            if (da.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (da.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, da.class, da.f);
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
        if (da.c == 0) {
            // goto LABEL_206;
        }
        v158 = da.c.putIfAbsent(v9);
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

    // native EA: 0x46ef37e96990  ((IJIIJ)I)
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

    // native EA: 0x46ef37e96a90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = da.a(v73);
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

    // native EA: 0x46ef37e97690  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (da.class == 0) {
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
        if (((int)(NativeSupport.raw(55588, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 55588, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(55589, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 55589, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(55590, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 55590, v86);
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

    // native EA: 0x46ef37e98900  ((JJ)I)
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
        if (da.class == 0) {
            // goto LABEL_138;
        }
        if (da.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (da.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= da.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (da.h[0] != 0) {
            // goto LABEL_7;
        }
        if (da.class == 0) {
            // goto LABEL_138;
        }
        if (da.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (da.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= da.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((da.g[0] != 0) && ((da.g[0] instanceof String) != 0)) {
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
                    v62 = ((-58) + ((v5 >> 35) & 0x7F)) + ((((-58) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = da.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (da.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = da.g[0].toCharArray();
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
                        if (da.class == 0) {
                            break;
                        }
                        if (da.h == 0) {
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
                        if (da.h == 0) {
                            // goto LABEL_135;
                        }
                        da.h[(int)v6] = v50;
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

    // native EA: 0x46ef37e997c0  (()V)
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
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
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
            Object[] v287 = new Object[51];
            Object[] v292 = new Object[4];
            Object[] v295 = new Object[4];
            Object[] v298 = new Object[4];
            Object[] v301 = new Object[4];
            Object[] v304 = new Object[4];
            Object[] v307 = new Object[4];
            Object[] v310 = new Object[4];
            Object[] v313 = new Object[4];
            Object[] v316 = new Object[4];
            Object[] v319 = new Object[4];
            Object[] v322 = new Object[4];
            Object[] v325 = new Object[4];
            Object[] v328 = new Object[4];
            Object[] v331 = new Object[4];
            Object[] v334 = new Object[4];
            Object[] v337 = new Object[4];
            Object[] v340 = new Object[4];
            Object[] v343 = new Object[4];
            Object[] v346 = new Object[3];
            Object[] v348 = new Object[3];
            Object[] v350 = new Object[4];
            Object[] v352 = new Object[4];
            Object[] v354 = new Object[8];
            Object[] v357 = new Object[4];
            Object[] v358 = new Object[8];
            Object[] v360 = new Object[8];
            Object[] v362 = new Object[8];
            Object[] v364 = new Object[8];
            Object[] v366 = new Object[8];
            Object[] v368 = new Object[8];
            Object[] v370 = new Object[8];
            Object[] v372 = new Object[8];
            Object[] v374 = new Object[8];
            Object[] v376 = new Object[8];
            Object[] v378 = new Object[8];
            Object[] v380 = new Object[8];
            Object[] v382 = new Object[8];
            Object[] v384 = new Object[8];
            Object[] v386 = new Object[8];
            Object[] v388 = new Object[8];
            Object[] v390 = new Object[8];
            Object[] v392 = new Object[8];
            Object[] v394 = new Object[11];

        if (((int)(NativeSupport.raw(55592, v284))) != 0) {
            if (da.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x6700530021007F);
            v284 = v38.intern();
            v40 = NewGlobalRef(v284);
            v284 = sub_46EF4360ED20(env, 55592, v40);
            if (da.g != 0) {
                // label LABEL_7:
                da.g[0] = v284;
                if (((int)(NativeSupport.raw(55593, v283))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v283 = v42.intern();
                    v44 = NewGlobalRef(v283);
                    v283 = sub_46EF4360ED20(env, 55593, v44);
                }
                da.g[1] = v283;
                da.g[2] = Void.TYPE;
                if (((int)(NativeSupport.raw(55595, v282))) != 0) {
                    if (da.h != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v282 = v45.intern();
                    v47 = NewGlobalRef(v282);
                    v282 = sub_46EF4360ED20(env, 55595, v47);
                    if (da.h != 0) {
                        // label LABEL_20:
                        da.h[2] = v282;
                        if (((int)(NativeSupport.raw(55596, v281))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v281 = v48.intern();
                            v50 = NewGlobalRef(v281);
                            v281 = sub_46EF4360ED20(env, 55596, v50);
                        }
                        da.g[3] = v281;
                        if (((int)(NativeSupport.raw(55597, v280))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v280 = v51.intern();
                            v53 = NewGlobalRef(v280);
                            v280 = sub_46EF4360ED20(env, 55597, v53);
                        }
                        da.g[4] = v280;
                        if (((int)(NativeSupport.raw(55598, v279))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v279 = v54.intern();
                            v56 = NewGlobalRef(v279);
                            v279 = sub_46EF4360ED20(env, 55598, v56);
                        }
                        da.g[5] = v279;
                        if (((int)(NativeSupport.raw(55599, v278))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v278 = v57.intern();
                            v59 = NewGlobalRef(v278);
                            v278 = sub_46EF4360ED20(env, 55599, v59);
                        }
                        da.g[6] = v278;
                        da.g[7] = Long.TYPE;
                        if (((int)(NativeSupport.raw(55600, v277))) != 0) {
                            if (da.h != 0) {
                                // goto LABEL_42;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v277 = v60.intern();
                            v62 = NewGlobalRef(v277);
                            v277 = sub_46EF4360ED20(env, 55600, v62);
                            if (da.h != 0) {
                                // label LABEL_42:
                                da.h[7] = v277;
                                if (((int)(NativeSupport.raw(55601, v276))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x2600510007006D);
                                    v276 = v63.intern();
                                    v65 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 55601, v65);
                                }
                                da.g[8] = v276;
                                da.g[9] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(55602, v275))) != 0) {
                                    if (da.h != 0) {
                                        // label LABEL_55:
                                        da.h[9] = v275;
                                        if (((int)(NativeSupport.raw(55603, v274))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x51007700660049);
                                            v274 = v69.intern();
                                            v71 = NewGlobalRef(v274);
                                            v274 = sub_46EF4360ED20(env, 55603, v71);
                                        }
                                        da.g[10] = v274;
                                        if (((int)(NativeSupport.raw(55604, v273))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x5C001600420031);
                                            v273 = v72.intern();
                                            v74 = NewGlobalRef(v273);
                                            v273 = sub_46EF4360ED20(env, 55604, v74);
                                        }
                                        da.g[11] = v273;
                                        if (((int)(NativeSupport.raw(55605, v272))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v272 = v76.intern();
                                            v78 = NewGlobalRef(v272);
                                            v272 = sub_46EF4360ED20(env, 55605, v78);
                                        }
                                        da.g[12] = v272;
                                        da.g[13] = Boolean.TYPE;
                                        if (((int)(NativeSupport.raw(55607, v271))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v87 = NativeSupport.newString(stack);
                                            v271 = v87.intern();
                                            v89 = NewGlobalRef(v271);
                                            v271 = sub_46EF4360ED20(env, 55607, v89);
                                        }
                                        if (da.h != 0) {
                                            da.h[13] = v271;
                                            if (((int)(NativeSupport.raw(55609, v270))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(stack);
                                                v270 = v91.intern();
                                                v93 = NewGlobalRef(v270);
                                                v270 = sub_46EF4360ED20(env, 55609, v93);
                                            }
                                            da.g[14] = v270;
                                            if (((int)(NativeSupport.raw(55610, v269))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v95 = NativeSupport.newString(stack);
                                                v269 = v95.intern();
                                                v97 = NewGlobalRef(v269);
                                                v269 = sub_46EF4360ED20(env, 55610, v97);
                                            }
                                            da.g[15] = v269;
                                            if (((int)(NativeSupport.raw(55611, v268))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v99 = NativeSupport.newString(stack);
                                                v268 = v99.intern();
                                                v101 = NewGlobalRef(v268);
                                                v268 = sub_46EF4360ED20(env, 55611, v101);
                                            }
                                            da.g[16] = v268;
                                            if (((int)(NativeSupport.raw(55612, v267))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&3080200);
                                                v267 = v103.intern();
                                                v105 = NewGlobalRef(v267);
                                                v267 = sub_46EF4360ED20(env, 55612, v105);
                                            }
                                            da.g[17] = v267;
                                            if (((int)(NativeSupport.raw(55613, v266))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v266 = v107.intern();
                                                v109 = NewGlobalRef(v266);
                                                v266 = sub_46EF4360ED20(env, 55613, v109);
                                            }
                                            da.g[18] = v266;
                                            if (((int)(NativeSupport.raw(55614, v265))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v265 = v111.intern();
                                                v113 = NewGlobalRef(v265);
                                                v265 = sub_46EF4360ED20(env, 55614, v113);
                                            }
                                            da.g[19] = v265;
                                            if (((int)(NativeSupport.raw(55615, v264))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v264 = v115.intern();
                                                v117 = NewGlobalRef(v264);
                                                v264 = sub_46EF4360ED20(env, 55615, v117);
                                            }
                                            da.g[20] = v264;
                                            if (((int)(NativeSupport.raw(55616, v263))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v263 = v119.intern();
                                                v121 = NewGlobalRef(v263);
                                                v263 = sub_46EF4360ED20(env, 55616, v121);
                                            }
                                            da.g[21] = v263;
                                            if (((int)(NativeSupport.raw(55618, v262))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v123 = NativeSupport.newString(&2687055);
                                                v262 = v123.intern();
                                                v125 = NewGlobalRef(v262);
                                                v262 = sub_46EF4360ED20(env, 55618, v125);
                                            }
                                            da.g[22] = v262;
                                            if (((int)(NativeSupport.raw(55619, v261))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v261 = v127.intern();
                                                v129 = NewGlobalRef(v261);
                                                v261 = sub_46EF4360ED20(env, 55619, v129);
                                            }
                                            da.g[23] = v261;
                                            if (((int)(NativeSupport.raw(55620, v260))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v260 = v131.intern();
                                                v133 = NewGlobalRef(v260);
                                                v260 = sub_46EF4360ED20(env, 55620, v133);
                                            }
                                            da.g[24] = v260;
                                            if (((int)(NativeSupport.raw(55622, v259))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v259 = v135.intern();
                                                v137 = NewGlobalRef(v259);
                                                v259 = sub_46EF4360ED20(env, 55622, v137);
                                            }
                                            da.g[25] = v259;
                                            if (((int)(NativeSupport.raw(55623, v258))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v258 = v139.intern();
                                                v141 = NewGlobalRef(v258);
                                                v258 = sub_46EF4360ED20(env, 55623, v141);
                                            }
                                            da.g[26] = v258;
                                            if (((int)(NativeSupport.raw(55624, v257))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v143 = NativeSupport.newString(stack);
                                                v257 = v143.intern();
                                                v145 = NewGlobalRef(v257);
                                                v257 = sub_46EF4360ED20(env, 55624, v145);
                                            }
                                            da.g[27] = v257;
                                            if (((int)(NativeSupport.raw(55626, v256))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v256 = v147.intern();
                                                v149 = NewGlobalRef(v256);
                                                v256 = sub_46EF4360ED20(env, 55626, v149);
                                            }
                                            da.g[28] = v256;
                                            if (((int)(NativeSupport.raw(55627, v255))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v255 = v151.intern();
                                                v153 = NewGlobalRef(v255);
                                                v255 = sub_46EF4360ED20(env, 55627, v153);
                                            }
                                            da.g[29] = v255;
                                            if (((int)(NativeSupport.raw(55628, v254))) != 0) {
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
                                                v155 = NativeSupport.newString(stack);
                                                v254 = v155.intern();
                                                v157 = NewGlobalRef(v254);
                                                v254 = sub_46EF4360ED20(env, 55628, v157);
                                            }
                                            da.g[30] = v254;
                                            if (((int)(NativeSupport.raw(55630, v253))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v253 = v159.intern();
                                                v161 = NewGlobalRef(v253);
                                                v253 = sub_46EF4360ED20(env, 55630, v161);
                                            }
                                            da.g[31] = v253;
                                            if (((int)(NativeSupport.raw(55631, v252))) != 0) {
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
                                                v163 = NativeSupport.newString(stack);
                                                v252 = v163.intern();
                                                v165 = NewGlobalRef(v252);
                                                v252 = sub_46EF4360ED20(env, 55631, v165);
                                            }
                                            da.g[32] = v252;
                                            if (((int)(NativeSupport.raw(55632, v251))) != 0) {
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
                                                v251 = v167.intern();
                                                v169 = NewGlobalRef(v251);
                                                v251 = sub_46EF4360ED20(env, 55632, v169);
                                            }
                                            da.g[33] = v251;
                                            if (((int)(NativeSupport.raw(55634, v250))) != 0) {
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
                                                v250 = v171.intern();
                                                v173 = NewGlobalRef(v250);
                                                v250 = sub_46EF4360ED20(env, 55634, v173);
                                            }
                                            da.g[34] = v250;
                                            if (((int)(NativeSupport.raw(55637, v249))) != 0) {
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
                                                v175 = NativeSupport.newString(stack);
                                                v249 = v175.intern();
                                                v177 = NewGlobalRef(v249);
                                                v249 = sub_46EF4360ED20(env, 55637, v177);
                                            }
                                            da.g[35] = v249;
                                            if (((int)(NativeSupport.raw(55639, v248))) != 0) {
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
                                                v179 = NativeSupport.newString(stack);
                                                v248 = v179.intern();
                                                v181 = NewGlobalRef(v248);
                                                v248 = sub_46EF4360ED20(env, 55639, v181);
                                            }
                                            da.g[36] = v248;
                                            if (((int)(NativeSupport.raw(55642, v247))) != 0) {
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
                                                v183 = NativeSupport.newString(stack);
                                                v247 = v183.intern();
                                                v185 = NewGlobalRef(v247);
                                                v247 = sub_46EF4360ED20(env, 55642, v185);
                                            }
                                            da.g[37] = v247;
                                            if (((int)(NativeSupport.raw(55643, v246))) != 0) {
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
                                                v246 = v187.intern();
                                                v189 = NewGlobalRef(v246);
                                                v246 = sub_46EF4360ED20(env, 55643, v189);
                                            }
                                            da.g[38] = v246;
                                            if (((int)(NativeSupport.raw(55644, v245))) != 0) {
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
                                                v191 = NativeSupport.newString(stack);
                                                v245 = v191.intern();
                                                v193 = NewGlobalRef(v245);
                                                v245 = sub_46EF4360ED20(env, 55644, v193);
                                            }
                                            da.g[39] = v245;
                                            if (((int)(NativeSupport.raw(55645, v244))) != 0) {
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
                                                v195 = NativeSupport.newString(stack);
                                                v244 = v195.intern();
                                                v197 = NewGlobalRef(v244);
                                                v244 = sub_46EF4360ED20(env, 55645, v197);
                                            }
                                            da.g[40] = v244;
                                            if (((int)(NativeSupport.raw(55647, v243))) != 0) {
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
                                                v243 = v199.intern();
                                                v201 = NewGlobalRef(v243);
                                                v243 = sub_46EF4360ED20(env, 55647, v201);
                                            }
                                            da.g[41] = v243;
                                            if (((int)(NativeSupport.raw(55649, v242))) != 0) {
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
                                                v242 = v203.intern();
                                                v205 = NewGlobalRef(v242);
                                                v242 = sub_46EF4360ED20(env, 55649, v205);
                                            }
                                            da.g[42] = v242;
                                            if (((int)(NativeSupport.raw(55651, v241))) != 0) {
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
                                                v207 = NativeSupport.newString(stack);
                                                v241 = v207.intern();
                                                v209 = NewGlobalRef(v241);
                                                v241 = sub_46EF4360ED20(env, 55651, v209);
                                            }
                                            da.g[43] = v241;
                                            if (((int)(NativeSupport.raw(55652, v240))) != 0) {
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
                                                v211 = NativeSupport.newString(stack);
                                                v240 = v211.intern();
                                                v213 = NewGlobalRef(v240);
                                                v240 = sub_46EF4360ED20(env, 55652, v213);
                                            }
                                            da.g[44] = v240;
                                            if (((int)(NativeSupport.raw(55654, v239))) != 0) {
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
                                                v239 = v215.intern();
                                                v217 = NewGlobalRef(v239);
                                                v239 = sub_46EF4360ED20(env, 55654, v217);
                                            }
                                            da.g[45] = v239;
                                            if (((int)(NativeSupport.raw(55656, v238))) != 0) {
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
                                                v238 = v219.intern();
                                                v221 = NewGlobalRef(v238);
                                                v238 = sub_46EF4360ED20(env, 55656, v221);
                                            }
                                            da.g[46] = v238;
                                            if (((int)(NativeSupport.raw(55658, v237))) != 0) {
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
                                                v237 = v223.intern();
                                                v225 = NewGlobalRef(v237);
                                                v237 = sub_46EF4360ED20(env, 55658, v225);
                                            }
                                            da.g[47] = v237;
                                            if (((int)(NativeSupport.raw(55659, v236))) != 0) {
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
                                                v236 = v227.intern();
                                                v229 = NewGlobalRef(v236);
                                                v236 = sub_46EF4360ED20(env, 55659, v229);
                                            }
                                            da.g[48] = v236;
                                            if (((int)(NativeSupport.raw(55662, v235))) != 0) {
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
                                                v231 = NativeSupport.newString(stack);
                                                v235 = v231.intern();
                                                v233 = NewGlobalRef(v235);
                                                v235 = sub_46EF4360ED20(env, 55662, v233);
                                            }
                                            da.g[49] = v235;
                                            return;
                                        }
                                        // label LABEL_142:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v275 = v66.intern();
                                    v68 = NewGlobalRef(v275);
                                    v275 = sub_46EF4360ED20(env, 55602, v68);
                                    if (da.h != 0) {
                                        // goto LABEL_55;
                                    }
                                }
                                // goto LABEL_142;
                            }
                        }
                        // goto LABEL_142;
                    }
                }
                // goto LABEL_142;
            }
        }
        // goto LABEL_142;
    }

    // native EA: 0x46ef37e9f020  ((JJ)Ljava/lang/Class;)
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

        v53 = da.a(arg0);
        v54 = v53;
        if (da.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= da.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((da.g[0] == 0) || (v15 = da.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((da.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (da.class == 0) {
            // goto LABEL_41;
        }
        if (da.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (da.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, da.class, da.h);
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
        if (da.class == 0) {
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
        if (da.class == 0) {
            // goto LABEL_41;
        }
        if (da.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, da.class, da.g);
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

    // native EA: 0x46ef37e9f800  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37e9fc80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (da.class == 0) {
            // goto LABEL_4;
        }
        if (da.a == 0) {
            // goto LABEL_4;
        }
        v30 = da.a(arg0);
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
                if (da.class == 0) {
                    // goto LABEL_4;
                }
                if (da.b == 0) {
                    // goto LABEL_4;
                }
                v30 = da.b(v30);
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

    // native EA: 0x46ef37ea0060  ((JJ)Ljava/lang/reflect/Field;)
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

        if (da.class == 0) {
            // goto LABEL_4;
        }
        if (da.a == 0) {
            // goto LABEL_4;
        }
        v150 = da.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (da.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (da.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= da.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (da.g[0] != 0) {
            v16 = da.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (da.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (da.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < da.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (da.h[0] != 0) {
                        v150 = da.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (da.h[0] != 0) {
                            v150 = da.h[0].substring(v151);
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
                            if (da.class == 0) {
                                // goto LABEL_4;
                            }
                            if (da.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = da.b(v150);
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
                            if (da.h[0] != 0) {
                                v150 = da.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (da.h[0] != 0) {
                                    v150 = da.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (da.h[0] != 0) {
                                        v150 = da.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = da.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (da.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = da.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (da.g == 0) {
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
                                                if (da.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                da.g[(int)v151] = v124;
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
                                                        if (da.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (da.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = da.b(v150);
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
                                            if (da.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = da.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(55606, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 55606, v94);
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
                                                if (((int)(NativeSupport.raw(55608, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 55608, v148);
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
                                            if (da.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = da.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = da.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (da.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (da.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = da.b(&0x75B567A0B0B72);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = da.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (da.class == 0) {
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
        v108 = da.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (da.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = da.g[0].getKey();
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

    // native EA: 0x46ef37ea2040  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37ea27c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (da.class == 0) {
            // goto LABEL_4;
        }
        if (da.a == 0) {
            // goto LABEL_4;
        }
        v37 = da.a(arg0);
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
                if (da.class == 0) {
                    // goto LABEL_4;
                }
                if (da.b == 0) {
                    // goto LABEL_4;
                }
                v37 = da.b(v37);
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

    // native EA: 0x46ef37ea2c20  ((JJ)Ljava/lang/reflect/Method;)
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

        if (da.class == 0) {
            // goto LABEL_4;
        }
        if (da.a == 0) {
            // goto LABEL_4;
        }
        v315 = da.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (da.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (da.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= da.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((da.g[0] == 0) || (v16 = da.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = da.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (da.g[0] != 0) {
                v315 = da.g[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (da.class == 0) {
            // goto LABEL_4;
        }
        if (da.b == 0) {
            // goto LABEL_4;
        }
        v315 = da.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (da.class == 0) {
                    // goto LABEL_4;
                }
                if (da.b == 0) {
                    // goto LABEL_4;
                }
                v315 = da.b(v315);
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
        if (da.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (da.a == 0) {
                // goto LABEL_4;
            }
            v315 = da.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(55617, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 55617, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = da.b(&0x75B567A0B0B72);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (da.class == 0) {
                                // goto LABEL_4;
                            }
                            if (da.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = da.b(v315);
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
                        if (da.g == 0) {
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
                        if (da.g == 0) {
                            // goto LABEL_289;
                        }
                        da.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(55621, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 55621, v172);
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
                        if (((int)(NativeSupport.raw(55625, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 55625, v197);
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
                        if (da.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = da.g[0].getName();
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
                        if (da.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = da.g[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(55629, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 55629, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (da.class == 0) {
                            // goto LABEL_4;
                        }
                        if (da.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = da.b(&0x75B567A0B0B72);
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
            if (da.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef37ea6140  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 200)) > 0x33) || (, !(_bittest64(&0x8400020000001, (int)(v139 + 56))))) {
            if (da.class == 0) {
                // goto LABEL_18;
            }
            if (da.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (da.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, da.class, da.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (da.g == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, da.class, da.g);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (da.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, da.class, da.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 90) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 67) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (da.class == 0) {
            // goto LABEL_18;
        }
        if (da.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, da.class, da.c, arg4);
        v20 = env;
        if (da.g == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, da.class, da.g);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (da.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, da.class, da.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 200:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 229:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 246:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(55633, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 55633, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(55635, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 55635, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(55636, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 55636, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef37ea7f50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = da.a(arg0);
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

    // native EA: 0x46ef37ea85d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (da.class == 0) {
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
        if (da.class == 0) {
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
        if (((int)(NativeSupport.raw(55638, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 55638, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(55640, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 55640, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(55641, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 55641, v79);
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
            super.<init>(v86, da.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37ea9780  (()V)
    // lift confidence: low
    private static void _cbb0951f244e59c81a98affb4fe8ce02() {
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
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v82;
            long v83;
            long v85;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            int v106;
            int v113;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v164;
            long v169;
            long v171;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v199;
            long v208;
            long v214;
            long v216;
            long v223;
            long v232;
            long v239;
            long v241;
            long v242;
            long v247;
            long v249;
            long v253;
            long v257;
            long v261;
            long v267;
            long v269;
            long v276;
            long v285;
            long v292;
            long v294;
            long v295;
            long v300;
            long v302;
            long v306;
            long v310;
            long v314;
            long v320;
            long v322;
            long v329;
            long v338;
            long v345;
            long v347;
            long v348;
            long v353;
            long v355;
            long v359;
            long v363;
            long v367;
            long v373;
            long v375;
            long v382;
            long v391;
            long v398;
            long v400;
            long v401;
            long v406;
            long v408;
            long v412;
            long v416;
            long v420;
            long v426;
            long v428;
            long v435;
            long v444;
            long v451;
            long v453;
            long v454;
            long v459;
            long v461;
            long v465;
            long v469;
            long v473;
            long v479;
            long v481;
            long v488;
            long v497;
            long v504;
            long v506;
            long v507;
            long v512;
            long v514;
            long v518;
            long v522;
            long v526;
            long v532;
            long v534;
            long v541;
            long v550;
            long v557;
            long v559;
            long v560;
            long v565;
            long v567;
            long v571;
            long v575;
            long v579;
            long v593;
            long v594;
            long v595;
            long v596;
            long v597;
            long v613;
            long v616;
            long v617;
            long v618;
            long v619;
            long v620;
            long v621;
            int v650;
            Object[] v651 = new Object[2];
            Object[] v653 = new Object[2];
            Object[] v655 = new Object[4];
            Object[] v657 = new Object[4];
            Object[] v658 = new Object[23];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v594 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v594 == 0) {
            // goto LABEL_543;
        }
        v594 = v594.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.zu == 0) {
            // goto LABEL_4;
        }
        v594 = odd.zu(v594);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (da.class == 0) {
            // goto LABEL_4;
        }
        if (da.a == 0) {
            // goto LABEL_4;
        }
        da.a = v594;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v594 = 50;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v594 = new Object[(int)v594];
        if (v594 == 0) {
            // goto LABEL_4;
        }
        if (da.g == 0) {
            // goto LABEL_4;
        }
        da.g = v594;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v594 = 50;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v594 = new String[(int)v594];
        if (v594 == 0) {
            // goto LABEL_4;
        }
        if (da.h == 0) {
            // goto LABEL_4;
        }
        da.h = v594;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (da.a == 0) {
            // goto LABEL_4;
        }
        da.a();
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
        v596.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_543;
        }
        super.<init>(v596);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (da.class == 0) {
            // goto LABEL_4;
        }
        if (da.f == 0) {
            // goto LABEL_4;
        }
        da.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (da.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = da.a ^ 0x161EC9BECB66;
        if (((int)(NativeSupport.raw(55646, v621))) != 0) {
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
            v621 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v621);
            v30 = sub_46EF4360ED20(env, 55646, v49);
        }
        v594 = Cipher.getInstance(v30);
        v595 = (int)(((int)(v594 >>> 32)) >>> 32);
        v595 = 2;
        if (((int)(NativeSupport.raw(55648, v620))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v620 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v620);
            v35 = sub_46EF4360ED20(env, 55648, v52);
        }
        v596.m256i_i64[0] = v35;
        v596.m256i_i64[0] = SecretKeyFactory.getInstance(v596);
        v596.m256i_i32[2] = 8;
        v39 = new byte[8];
        v596.m256i_i64[1] = v39;
        if (v39 != 0) {
            v596.m256i_i64[2] = v39;
            v596.m256i_i32[6] = 0;
            v597 = (int)(SHIBYTE(da.a));
            if ((v596.m256i_i32[6] >= v39.length) || (v596.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_544;
            }
            NativeSupport.setByteArrayRegion(v39, v596.m256i_u32[6], 1, v597);
            do {
                v596.m256i_i64[2] = v596.m256i_i64[1];
                v596.m256i_i32[6] = 1;
                v597 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v596.m256i_i64[1] == 0) {
                    // goto LABEL_543;
                }
                v57 = v596.m256i_i64[1].length;
                if ((v596.m256i_i32[6] >= v57) || (v596.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v596.m256i_i64[1], v596.m256i_u32[6], 1, v597);
                if (0 >= 0xFF) {
                    v650 = *v596.m256i_i8;
                    *v596.m256i_i8 = v650;
                } else {
                    v54 = 0 + 1;
                }
                v596.m256i_i32[4] = ++v44;
                v596.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v596.m256i_i64[2] = new DESKeySpec();
            if (v596.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v596.m256i_u64[2]) = *(v596.m256i_u64[1]);
            v596.m256i_i64[1] = v596.m256i_i64[3];
            v596.m256i_i64[2] = v596.m256i_i64[3];
            v596.m256i_i64[3] = v596.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v596.m256i_i64[2] == 0) {
                // goto LABEL_543;
            }
            super.<init>(v596.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v596.m256i_i64[0] == 0) {
                // goto LABEL_543;
            }
            v596.m256i_i64[0] = v596.m256i_i64[0].generateSecret(v596.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v64 = new IvParameterSpec();
            v596.m256i_i64[1] = v64;
            if (v64 == 0) {
                // goto LABEL_4;
            }
            v596.m256i_i64[2] = v64;
            v596.m256i_i32[6] = 8;
            v596.m256i_i64[3] = new byte[8];
            if (v596.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v596.m256i_i64[2] == 0) {
                // goto LABEL_543;
            }
            super.<init>(v596.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v594 == 0) {
                // label LABEL_543:
                // label LABEL_544:
                // goto LABEL_4;
            }
            v594.init(v595);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v594 = 9;
            v69 = new long[9];
            if (v69 == 0) {
                // goto LABEL_4;
            }
            v594 = 0;
            if (((int)(NativeSupport.raw(55650, v619))) != 0) {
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
                v72 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v619 = v72.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v74 = NewGlobalRef(v619);
                v71 = sub_46EF4360ED20(env, 55650, v74);
            }
            v594 = sub_46EF4360F510(env, v71);
            v595 = 0;
            v596.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v71 == 0) {
                // goto LABEL_543;
            }
            v594 = v71.substring(v595);
            if (((int)(NativeSupport.raw(55653, v618))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v83 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v618 = v83.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v85 = NewGlobalRef(v618);
                v82 = sub_46EF4360ED20(env, 55653, v85);
            }
            if (v594 != 0) {
                v594 = v594.getBytes(v82);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v595 = 0;
                v596.m256i_i64[0] = v594;
                v596.m256i_i32[2] = 0;
                if (v594 != 0) {
                    if ((v596.m256i_i32[2] < v594.length) && (v596.m256i_i32[2] >= 0)) {
                        v89 = GetPrimitiveArrayCritical(v594, 0);
                        v596.m256i_i32[0] = *(v89 + v596.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v594, v89, 2);
                        v596.m256i_i64[0] = ((long)v596.m256i_u32[0]) << 56;
                        v596.m256i_i64[1] = v594;
                        v596.m256i_i32[4] = 1;
                        if ((v596.m256i_i32[4] < v594.length) && (v596.m256i_i32[4] >= 0)) {
                            v91 = GetPrimitiveArrayCritical(v594, 0);
                            v596.m256i_i32[2] = *(v91 + v596.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v594, v91, 2);
                            v596.m256i_i64[2] = 2;
                            v596.m256i_i64[0] = ((long)v596.m256i_u8[8]) << 48;
                            v596.m256i_i64[1] = v594;
                            if ((v596.m256i_i32[4] < v594.length) && (v596.m256i_i32[4] >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v594, 0);
                                v596.m256i_i32[2] = *(v93 + v596.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v594, v93, 2);
                                v596.m256i_i64[2] = 3;
                                v596.m256i_i64[0] = ((long)v596.m256i_u8[8]) << 40;
                                v596.m256i_i64[1] = v594;
                                if ((v596.m256i_i32[4] < v594.length) && (v596.m256i_i32[4] >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v594, 0);
                                    v596.m256i_i32[2] = *(v95 + v596.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v594, v95, 2);
                                    v596.m256i_i64[2] = 4;
                                    v596.m256i_i64[0] = ((long)v596.m256i_u8[8]) << 32;
                                    v596.m256i_i64[1] = v594;
                                    if ((v596.m256i_i32[4] < v594.length) && (v596.m256i_i32[4] >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v594, 0);
                                        v596.m256i_i32[2] = *(v97 + v596.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v594, v97, 2);
                                        v596.m256i_i64[2] = 5;
                                        v596.m256i_i64[0] = (int)(v596.m256i_i32[2] << 24);
                                        v596.m256i_i64[1] = v594;
                                        if ((v596.m256i_i32[4] < v594.length) && (v596.m256i_i32[4] >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v594, 0);
                                            v596.m256i_i32[2] = *(v99 + v596.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v594, v99, 2);
                                            v596.m256i_i64[2] = 6;
                                            v596.m256i_i64[0] = v596.m256i_u8[8] << 16;
                                            v596.m256i_i64[1] = v594;
                                            if ((v596.m256i_i32[4] < v594.length) && (v596.m256i_i32[4] >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v594, 0);
                                                v596.m256i_i32[2] = *(v101 + v596.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v594, v101, 2);
                                                v596.m256i_i64[2] = 7;
                                                v596.m256i_i64[0] = (int)(v596.m256i_i16[4] << 8);
                                                v596.m256i_i64[1] = v594;
                                                if ((v596.m256i_i32[4] < v594.length) && (v596.m256i_i32[4] >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v594, 0);
                                                    v596.m256i_i32[2] = *(v103 + v596.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v594, v103, 2);
                                                    v596.m256i_i64[0] = v596.m256i_u8[8];
                                                    v596.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v596.m256i_u64[1]) = *v596.m256i_i8;
                                                    v596.m256i_i64[0] = v596.m256i_i64[2];
                                                    v596.m256i_i32[2] = 8;
                                                    v105 = new byte[8];
                                                    v596.m256i_i64[1] = v105;
                                                    if (v105 != 0) {
                                                        v106 = 0 + 1;
                                                        while (1) {
                                                            v613 = v594;
                                                            v596.m256i_i64[2] = v105;
                                                            v596.m256i_i32[6] = 0;
                                                            v597 = (int)(SHIBYTE(v596.m256i_i64[1]));
                                                            v119 = jni_558(env);
                                                            if (v596.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v105, v596.m256i_u32[6], 1, v597);
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v596.m256i_i32[6] = 1;
                                                            v597 = (int)(SBYTE6(v596.m256i_i64[1]));
                                                            v121 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v121) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v596.m256i_i64[1], v596.m256i_u32[6], 1, v597);
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v596.m256i_i32[6] = 2;
                                                            v597 = (int)(SBYTE5(v596.m256i_i64[1]));
                                                            v123 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v123) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v596.m256i_i64[1], v596.m256i_u32[6], 1, v597);
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v596.m256i_i32[6] = 3;
                                                            v125 = (int)(v596.m256i_i64[1] >>> 32);
                                                            v125 = SBYTE4(v596.m256i_i64[1]);
                                                            v126 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v596.m256i_i64[1], v596.m256i_u32[6], 1, v125);
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v596.m256i_i32[6] = 4;
                                                            v128 = v596.m256i_i64[1] >> 24;
                                                            v128 = SBYTE3(v596.m256i_i64[1]);
                                                            v129 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v596.m256i_i64[1], v596.m256i_u32[6], 1, v128);
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v596.m256i_i32[6] = 5;
                                                            v131 = v596.m256i_i64[1] >> 16;
                                                            v131 = SBYTE2(v596.m256i_i64[1]);
                                                            v132 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v596.m256i_i64[1], v596.m256i_u32[6], 1, v131);
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v596.m256i_i32[6] = 6;
                                                            v134 = v596.m256i_i64[1] >> 8;
                                                            v134 = SBYTE1(v596.m256i_i64[1]);
                                                            v135 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v596.m256i_i64[1], v596.m256i_u32[6], 1, v134);
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v596.m256i_i32[6] = 7;
                                                            v597 = (int)(((int)(v596.m256i_i64[1] >>> 32)) >>> 32);
                                                            v597 = (byte)v596.m256i_i64[1];
                                                            v137 = v596.m256i_i64[1].length;
                                                            if ((v596.m256i_i32[6] >= v137) || (v596.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v596.m256i_i64[1], v596.m256i_u32[6], 1, v597);
                                                            v596.m256i_i64[1] = v594;
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v596.m256i_i64[1] == 0) {
                                                                // goto LABEL_543;
                                                            }
                                                            v596.m256i_i64[1] = v596.m256i_i64[1].doFinal(v596.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v596.m256i_i32[4] = 0;
                                                            if (v596.m256i_i64[1] == 0) {
                                                                // goto LABEL_543;
                                                            }
                                                            v141 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[4] >= v141) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v596.m256i_i64[1], 0);
                                                            v596.m256i_i32[2] = *(v142 + v596.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v596.m256i_i64[1], v142, 2);
                                                            v596.m256i_i64[1] = ((long)v596.m256i_u32[2]) << 56;
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v596.m256i_i32[6] = 1;
                                                            v143 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v143) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v596.m256i_i64[1], 0);
                                                            v596.m256i_i32[4] = *(v144 + v596.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v596.m256i_i64[1], v144, 2);
                                                            v596.m256i_i64[3] = 2;
                                                            v596.m256i_i64[1] = ((long)v596.m256i_u8[16]) << 48;
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v145 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v145) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v596.m256i_i64[1], 0);
                                                            v596.m256i_i32[4] = *(v146 + v596.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v596.m256i_i64[1], v146, 2);
                                                            v596.m256i_i64[3] = 3;
                                                            v596.m256i_i64[1] = ((long)v596.m256i_u8[16]) << 40;
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v147 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v147) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v596.m256i_i64[1], 0);
                                                            v596.m256i_i32[4] = *(v148 + v596.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v596.m256i_i64[1], v148, 2);
                                                            v596.m256i_i64[3] = 4;
                                                            v596.m256i_i64[1] = ((long)v596.m256i_u8[16]) << 32;
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v149 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v149) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v596.m256i_i64[1], 0);
                                                            v596.m256i_i32[4] = *(v150 + v596.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v596.m256i_i64[1], v150, 2);
                                                            v596.m256i_i64[3] = 5;
                                                            v596.m256i_i64[1] = (int)(v596.m256i_i32[4] << 24);
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v151 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v151) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v596.m256i_i64[1], 0);
                                                            v596.m256i_i32[4] = *(v152 + v596.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v596.m256i_i64[1], v152, 2);
                                                            v596.m256i_i64[3] = 6;
                                                            v596.m256i_i64[1] = v596.m256i_u8[16] << 16;
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v153 = v596.m256i_i64[1].length;
                                                            if (v596.m256i_i32[6] >= v153) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v596.m256i_i64[1], 0);
                                                            v596.m256i_i32[4] = *(v154 + v596.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v596.m256i_i64[1], v154, 2);
                                                            v596.m256i_i64[3] = 7;
                                                            v596.m256i_i64[1] = (int)(v596.m256i_i16[8] << 8);
                                                            v596.m256i_i64[2] = v596.m256i_i64[1];
                                                            v155 = v596.m256i_i64[1].length;
                                                            if ((v596.m256i_i32[6] >= v155) || (v596.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v596.m256i_i64[1], 0);
                                                            v596.m256i_i32[4] = *(v156 + v596.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v596.m256i_i64[1], v156, 2);
                                                            v596.m256i_i64[3] = 255;
                                                            v596.m256i_i64[1] = v596.m256i_u8[16];
                                                            *(v596.m256i_u64[1]) = *v596.m256i_i8;
                                                            v596.m256i_i64[0] = v596.m256i_i64[2];
                                                            if (v54 >= 0xFF) {
                                                            } else {
                                                                v157 = v54 + 1;
                                                            }
                                                            if (v596.m256i_i32[2] != 0) {
                                                                if (v69 == 0) {
                                                                    // goto LABEL_543;
                                                                }
                                                                if ((((int)v595) >= v69.length) || (((int)v595) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v69, (int)v595, 1, v596.m256i_i64[0]);
                                                                v594 = 8;
                                                                v595 = v613;
                                                                if (8 < ((int)v613)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v54 = v157 + 1;
                                                                    }
                                                                    v595 = 8;
                                                                    v199 = 8 + 8;
                                                                    v596.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(55655, v617))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v169 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v617 = v169.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v171 = NewGlobalRef(v617);
                                                                    v164 = sub_46EF4360ED20(env, 55655, v171);
                                                                }
                                                                v594 = sub_46EF4360F510(env, v164);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v594 == 0) {
                                                                    // goto LABEL_543;
                                                                }
                                                                if ((((int)v164) >= v594.length) || (((int)v164) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v69, (int)v164, 1, v596.m256i_i64[0]);
                                                                v594 = 8;
                                                                v595 = v613;
                                                                if (8 >= ((int)v613)) {
                                                                    da.b = v69;
                                                                    v208 = new ConcurrentHashMap();
                                                                    if (v208 != 0) {
                                                                        if (v208 == 0) {
                                                                            // goto LABEL_543;
                                                                        }
                                                                        super.<init>();
                                                                        da.c = v208;
                                                                        v594 = 23531;
                                                                        v596.m256i_i64[0] = 0x2B920D5762CF669D;
                                                                        v595 = da.a ^ 0x2B921B49AB71ADFB;
                                                                        if (((int)(NativeSupport.raw(55660, v593))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v214 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v216 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v216[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v216[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v216[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v223 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v214.findStatic();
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
                                                                            v232 = new Class[2];
                                                                            v232[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v232[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v239 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v241 = new Object[3];
                                                                            v241[0] = v214;
                                                                            v242 = &aBxes[3];
                                                                            v241[1] = v242;
                                                                            v241[2] = v239;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v247 = NewGlobalRef(v593);
                                                                            v593 = sub_46EF4360ED20(env, 55660, v247);
                                                                        }
                                                                        v249 = new Object[2];
                                                                        v253 = Integer.valueOf();
                                                                        v249[0] = v253;
                                                                        v257 = Long.valueOf();
                                                                        v249[1] = v257;
                                                                        v261 = InternalUtil.invokeSpread();
                                                                        v594 = v261.intValue();
                                                                        da.M = (int)v594;
                                                                        v594 = 1812;
                                                                        v596.m256i_i64[0] = 0x1E01AEEA66DBBA61;
                                                                        v595 = da.a ^ 0x1E01B8F4AF657107;
                                                                        if (((int)(NativeSupport.raw(55661, v593))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v267 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v269 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v269[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v269[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v269[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v276 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v267.findStatic();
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
                                                                            v285 = new Class[2];
                                                                            v285[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v285[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v292 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v294 = new Object[3];
                                                                            v294[0] = v267;
                                                                            v295 = &aBxes[3];
                                                                            v294[1] = v295;
                                                                            v294[2] = v292;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v300 = NewGlobalRef(v593);
                                                                            v593 = sub_46EF4360ED20(env, 55661, v300);
                                                                        }
                                                                        v302 = new Object[2];
                                                                        v306 = Integer.valueOf();
                                                                        v302[0] = v306;
                                                                        v310 = Long.valueOf();
                                                                        v302[1] = v310;
                                                                        v314 = InternalUtil.invokeSpread();
                                                                        v594 = v314.intValue();
                                                                        da.q = (int)v594;
                                                                        v594 = 7497;
                                                                        v596.m256i_i64[0] = 0x231AC1774439203A;
                                                                        v595 = da.a ^ 0x231AD7698D87EB5C;
                                                                        if (((int)(NativeSupport.raw(55664, v593))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v320 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v322 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v322[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v322[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v322[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v329 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v320.findStatic();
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
                                                                            v338 = new Class[2];
                                                                            v338[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v338[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v345 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v347 = new Object[3];
                                                                            v347[0] = v320;
                                                                            v348 = &aBxes[3];
                                                                            v347[1] = v348;
                                                                            v347[2] = v345;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v353 = NewGlobalRef(v593);
                                                                            v593 = sub_46EF4360ED20(env, 55664, v353);
                                                                        }
                                                                        v355 = new Object[2];
                                                                        v359 = Integer.valueOf();
                                                                        v355[0] = v359;
                                                                        v363 = Long.valueOf();
                                                                        v355[1] = v363;
                                                                        v367 = InternalUtil.invokeSpread();
                                                                        v594 = v367.intValue();
                                                                        da.d = (int)v594;
                                                                        v594 = 26531;
                                                                        v596.m256i_i64[0] = 0x643104460E725ADF;
                                                                        v595 = da.a ^ 0x64311258C7CC91B9;
                                                                        if (((int)(NativeSupport.raw(55667, v593))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v373 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v375 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v375[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v375[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v375[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v382 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v373.findStatic();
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
                                                                            v391 = new Class[2];
                                                                            v391[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v391[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v398 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v400 = new Object[3];
                                                                            v400[0] = v373;
                                                                            v401 = &aBxes[3];
                                                                            v400[1] = v401;
                                                                            v400[2] = v398;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v406 = NewGlobalRef(v593);
                                                                            v593 = sub_46EF4360ED20(env, 55667, v406);
                                                                        }
                                                                        v408 = new Object[2];
                                                                        v412 = Integer.valueOf();
                                                                        v408[0] = v412;
                                                                        v416 = Long.valueOf();
                                                                        v408[1] = v416;
                                                                        v420 = InternalUtil.invokeSpread();
                                                                        v594 = v420.intValue();
                                                                        da.J = (int)v594;
                                                                        v594 = 29147;
                                                                        v596.m256i_i64[0] = 0x2BA7FB2902AE4CAC;
                                                                        v595 = da.a ^ 0x2BA7ED37CB1087CA;
                                                                        if (((int)(NativeSupport.raw(55669, v593))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v426 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v428 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v428[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v428[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v428[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v435 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v426.findStatic();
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
                                                                            v444 = new Class[2];
                                                                            v444[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v444[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v451 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v453 = new Object[3];
                                                                            v453[0] = v426;
                                                                            v454 = &aBxes[3];
                                                                            v453[1] = v454;
                                                                            v453[2] = v451;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v459 = NewGlobalRef(v593);
                                                                            v593 = sub_46EF4360ED20(env, 55669, v459);
                                                                        }
                                                                        v461 = new Object[2];
                                                                        v465 = Integer.valueOf();
                                                                        v461[0] = v465;
                                                                        v469 = Long.valueOf();
                                                                        v461[1] = v469;
                                                                        v473 = InternalUtil.invokeSpread();
                                                                        v594 = v473.intValue();
                                                                        da.C = (int)v594;
                                                                        v594 = 27039;
                                                                        v596.m256i_i64[0] = 0x28360E90418E54ED;
                                                                        v595 = da.a ^ 0x2836188E88309F8B;
                                                                        if (((int)(NativeSupport.raw(55670, v593))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v479 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v481 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v481[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v481[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v481[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v488 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v479.findStatic();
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
                                                                            v497 = new Class[2];
                                                                            v497[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v497[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v504 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v506 = new Object[3];
                                                                            v506[0] = v479;
                                                                            v507 = &aBxes[3];
                                                                            v506[1] = v507;
                                                                            v506[2] = v504;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v512 = NewGlobalRef(v593);
                                                                            v593 = sub_46EF4360ED20(env, 55670, v512);
                                                                        }
                                                                        v514 = new Object[2];
                                                                        v518 = Integer.valueOf();
                                                                        v514[0] = v518;
                                                                        v522 = Long.valueOf();
                                                                        v514[1] = v522;
                                                                        v526 = InternalUtil.invokeSpread();
                                                                        v594 = v526.intValue();
                                                                        da.e = (int)v594;
                                                                        v594 = 17444;
                                                                        v596.m256i_i64[0] = 0xC8B8C293278F950;
                                                                        v595 = da.a ^ 0xC8B9A37FBC63236;
                                                                        if (((int)(NativeSupport.raw(55672, v593))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v532 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v534 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v534[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v534[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v534[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v541 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v532.findStatic();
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
                                                                            v550 = new Class[2];
                                                                            v550[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v550[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v557 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v559 = new Object[3];
                                                                            v559[0] = v532;
                                                                            v560 = &aBxes[3];
                                                                            v559[1] = v560;
                                                                            v559[2] = v557;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v593 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v565 = NewGlobalRef(v593);
                                                                            v593 = sub_46EF4360ED20(env, 55672, v565);
                                                                        }
                                                                        v567 = new Object[2];
                                                                        v571 = Integer.valueOf();
                                                                        v567[0] = v571;
                                                                        v575 = Long.valueOf();
                                                                        v567[1] = v575;
                                                                        v579 = InternalUtil.invokeSpread();
                                                                        v594 = v579.intValue();
                                                                        da.p = (int)v594;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v595 = 8;
                                                            v113 = 8 + 8;
                                                            v596.m256i_i32[0] = v113;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v164 == 0) {
                                                                // goto LABEL_543;
                                                            }
                                                            v594 = v164.substring(v595);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(55657, v616))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v616 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v616);
                                                                v175 = sub_46EF4360ED20(env, 55657, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v594 == 0) {
                                                                // goto LABEL_543;
                                                            }
                                                            v594 = v594.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v595 = v106;
                                                            v596.m256i_i64[0] = v594;
                                                            v596.m256i_i32[2] = 0;
                                                            if (v594 == 0) {
                                                                // goto LABEL_543;
                                                            }
                                                            if (v596.m256i_i32[2] >= v594.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v594, 0);
                                                            v596.m256i_i32[0] = *(v181 + v596.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v594, v181, 2);
                                                            v596.m256i_i64[0] = ((long)v596.m256i_u32[0]) << 56;
                                                            v596.m256i_i64[1] = v594;
                                                            v596.m256i_i32[4] = 1;
                                                            if (v596.m256i_i32[4] >= v594.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v594, 0);
                                                            v596.m256i_i32[2] = *(v183 + v596.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v594, v183, 2);
                                                            v596.m256i_i64[2] = 2;
                                                            v596.m256i_i64[0] = ((long)v596.m256i_u8[8]) << 48;
                                                            v596.m256i_i64[1] = v594;
                                                            if (v596.m256i_i32[4] >= v594.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v594, 0);
                                                            v596.m256i_i32[2] = *(v185 + v596.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v594, v185, 2);
                                                            v596.m256i_i64[2] = 3;
                                                            v596.m256i_i64[0] = ((long)v596.m256i_u8[8]) << 40;
                                                            v596.m256i_i64[1] = v594;
                                                            if (v596.m256i_i32[4] >= v594.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v594, 0);
                                                            v596.m256i_i32[2] = *(v187 + v596.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v594, v187, 2);
                                                            v596.m256i_i64[2] = 4;
                                                            v596.m256i_i64[0] = ((long)v596.m256i_u8[8]) << 32;
                                                            v596.m256i_i64[1] = v594;
                                                            if (v596.m256i_i32[4] >= v594.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v594, 0);
                                                            v596.m256i_i32[2] = *(v189 + v596.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v594, v189, 2);
                                                            v596.m256i_i64[2] = 5;
                                                            v596.m256i_i64[0] = (int)(v596.m256i_i32[2] << 24);
                                                            v596.m256i_i64[1] = v594;
                                                            if (v596.m256i_i32[4] >= v594.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v594, 0);
                                                            v596.m256i_i32[2] = *(v191 + v596.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v594, v191, 2);
                                                            v596.m256i_i64[2] = 6;
                                                            v596.m256i_i64[0] = v596.m256i_u8[8] << 16;
                                                            v596.m256i_i64[1] = v594;
                                                            if (v596.m256i_i32[4] >= v594.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v596.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v594, 0);
                                                            v596.m256i_i32[2] = *(v193 + v596.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v594, v193, 2);
                                                            v596.m256i_i64[2] = 7;
                                                            v596.m256i_i64[0] = (int)(v596.m256i_i16[4] << 8);
                                                            v596.m256i_i64[1] = v594;
                                                            if ((v596.m256i_i32[4] >= v594.length) || (v596.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v594, 0);
                                                            v596.m256i_i32[2] = *(v195 + v596.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v594, v195, 2);
                                                            *v596.m256i_i8 = v596.m256i_u8[8] | ((int)v596.m256i_u64[0]);
                                                            *(v596.m256i_u64[1]) = *v596.m256i_i8;
                                                            v596.m256i_i64[0] = v596.m256i_i64[2];
                                                            v596.m256i_i32[2] = 8;
                                                            v596.m256i_i64[1] = new byte[8];
                                                            v106 = v106 + 1;
                                                            if (v596.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_543;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
