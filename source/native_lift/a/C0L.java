package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0L
public class C0L implements Ak {

    private p_ E; // La/p_;
    private static boolean b; // Z
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public C0L(p_ arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36ba24b0  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture Q() {
            long v10;
            long v14;
            long v18;
            long v22;
            long v26;
            long v33;
            long v37;
            long v39;
            long v46;
            long v55;
            long v62;
            long v64;
            long v70;
            long v73;
            long v77;
            long v93;
            long v95;
            long v96;
            long v98;
            long v101;
            long v104;
            long v112;
            long v115;
            long v119;
            long v125;
            long v126;
            long v128;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v140;

        v136 = 7961;
        v138 = C0L.a ^ 0x1F6861CF7E0B;
        v137 = C0L.a ^ 0x6C37C3A7E0678500;
        if (((int)(NativeSupport.raw(94204, v132))) == 0) {
            v37 = Object.lookup();
            return null;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            return null;
            v37.findStatic();
            v55 = new Class[2];
            v55[0] = Integer.TYPE;
            v55[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v37;
            v64[1] = aBxes;
            v64[2] = v62;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 94204, v70);
        }
        v10 = new Object[2];
        v14 = Integer.valueOf();
        v10[0] = v14;
        v18 = Long.valueOf();
        v10[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v136 = v22.intValue();
        v26 = new yH();
        if (v26 != 0) {
            if (v26 == 0) {
                // goto LABEL_72;
            }
            super.<init>();
            if (self.E == 0) {
                // label LABEL_72:
                return null;
            }
            v135 = self.E.K(v136);
            if (((int)(NativeSupport.raw(94205, v132))) == 0) {
                v73 = Object.lookup();
                v77 = new Class[1];
                v77[0] = Object.class;
                v140 = MethodType.methodType();
                v134 = new Class[1];
                v93 = env;
                NativeSupport.raw(a1, v134, 0);
                v126 = (int)(((int)(v134 >>> 32)) >>> 32);
                v95 = MethodType.methodType();
                v126 = 6;
                v96 = MethodHandleNatives.linkMethodHandleConstant();
                v98 = new Class[1];
                v98[0] = O5.class;
                v134 = MethodType.methodType();
                return null;
                v101 = new Class[6];
                v104 = env;
                NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
                v101[1] = String.class;
                v101[2] = MethodType.class;
                v101[3] = MethodType.class;
                v101[4] = MethodHandle.class;
                v101[5] = MethodType.class;
                v112 = MethodType.methodType();
                return null;
                v133 = v73.findStatic();
                return null;
                v128 = new Class[0];
                v115 = MethodType.methodType();
                v119 = new Object[6];
                v119[0] = v73;
                v119[1] = "apply";
                v119[2] = v115;
                v119[3] = v140;
                v119[4] = v96;
                v119[5] = v134;
                v132 = InternalUtil.invokeMethodHandle();
                v132 = InternalUtil.spreadOf();
                v125 = NewGlobalRef(v132);
                v132 = sub_46EF4360ED20(a1, 94205, v125);
            }
            new Object[0];
            v33 = InternalUtil.invokeSpread();
            if (v135 != 0) {
                v135 = v135.thenApply(v33);
                return null;
            }
            // goto LABEL_72;
        }
    }

    // native EA: 0x46ef36ba3d60  ((La/OK;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture H(OK arg0) {
            long v12;
            long v16;
            long v20;
            long v24;
            long v34;
            long v38;
            long v40;
            long v47;
            long v56;
            long v63;
            long v65;
            long v71;
            long v74;
            long v78;
            long v92;
            long v94;
            long v95;
            long v97;
            long v100;
            long v103;
            long v111;
            long v114;
            long v118;
            long v124;
            long v125;
            long v127;
            long v132;
            long v133;
            long v134;
            long v136;
            long v137;
            long v139;

        v137 = 7046;
        if (((int)(NativeSupport.raw(94206, v132))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return null;
            v38.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = aBxes;
            v65[2] = v63;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 94206, v71);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v137 = v24.intValue();
        if (self.E == 0) {
            // label LABEL_70:
            return null;
        }
        v136 = self.E.K(v137);
        if (((int)(NativeSupport.raw(94207, v132))) == 0) {
            v74 = Object.lookup();
            v78 = new Class[1];
            v78[0] = Object.class;
            v139 = MethodType.methodType();
            v134 = new Class[1];
            v92 = env;
            NativeSupport.raw(a1, v134, 0);
            v125 = (int)(((int)(v134 >>> 32)) >>> 32);
            v94 = MethodType.methodType();
            return null;
            v125 = 6;
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v97 = new Class[1];
            v97[0] = O5.class;
            v134 = MethodType.methodType();
            return null;
            v100 = new Class[6];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v100[3] = MethodType.class;
            v100[4] = MethodHandle.class;
            v100[5] = MethodType.class;
            v111 = MethodType.methodType();
            return null;
            v133 = v74.findStatic();
            return null;
            v127 = new Class[0];
            v114 = MethodType.methodType();
            v118 = new Object[6];
            v118[0] = v74;
            v118[1] = "apply";
            v118[2] = v114;
            v118[3] = v139;
            v118[4] = v95;
            v118[5] = v134;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 94207, v124);
        }
        new Object[0];
        v34 = InternalUtil.invokeSpread();
        if (v136 != 0) {
            v136 = v136.thenApply(v34);
            return null;
        }
        // goto LABEL_70;
    }

    // native EA: 0x46ef36ba5540  ((Ljava/util/List;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture i(List arg0) {
            long v12;
            long v16;
            long v20;
            long v24;
            long v34;
            long v38;
            long v40;
            long v47;
            long v56;
            long v63;
            long v65;
            long v71;
            long v74;
            long v78;
            long v92;
            long v94;
            long v95;
            long v97;
            long v100;
            long v103;
            long v111;
            long v114;
            long v118;
            long v124;
            long v125;
            long v127;
            long v132;
            long v133;
            long v134;
            long v136;
            long v137;
            long v139;

        v137 = 4776;
        if (((int)(NativeSupport.raw(94208, v132))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return null;
            v38.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = aBxes;
            v65[2] = v63;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 94208, v71);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v137 = v24.intValue();
        if (self.E == 0) {
            // label LABEL_70:
            return null;
        }
        v136 = self.E.K(v137);
        if (((int)(NativeSupport.raw(94209, v132))) == 0) {
            v74 = Object.lookup();
            v78 = new Class[1];
            v78[0] = Object.class;
            v139 = MethodType.methodType();
            v134 = new Class[1];
            v92 = env;
            NativeSupport.raw(a1, v134, 0);
            v125 = (int)(((int)(v134 >>> 32)) >>> 32);
            v94 = MethodType.methodType();
            return null;
            v125 = 6;
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v97 = new Class[1];
            v97[0] = O5.class;
            v134 = MethodType.methodType();
            return null;
            v100 = new Class[6];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v100[3] = MethodType.class;
            v100[4] = MethodHandle.class;
            v100[5] = MethodType.class;
            v111 = MethodType.methodType();
            return null;
            v133 = v74.findStatic();
            return null;
            v127 = new Class[0];
            v114 = MethodType.methodType();
            v118 = new Object[6];
            v118[0] = v74;
            v118[1] = "apply";
            v118[2] = v114;
            v118[3] = v139;
            v118[4] = v95;
            v118[5] = v134;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 94209, v124);
        }
        new Object[0];
        v34 = InternalUtil.invokeSpread();
        if (v136 != 0) {
            v136 = v136.thenApply(v34);
            return null;
        }
        // goto LABEL_70;
    }

    // native EA: 0x46ef36ba6d20  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture A(String arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0x36E60000225D;
        v72.m256i_i64[2] = C0L.a ^ 0x36E689C00E72;
        v72.m256i_i64[1] = C0L.a ^ 0x5C9AC82E1A033846;
        if (((int)(NativeSupport.raw(94210, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = aBxes;
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 94210, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.n(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef36ba7af0  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture R(String arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0x440B0000336A;
        v72.m256i_i64[2] = C0L.a ^ 0x440B04394CF5;
        v72.m256i_i64[1] = C0L.a ^ 0x39493EE8A24FA970;
        if (((int)(NativeSupport.raw(94211, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = aBxes;
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 94211, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.n(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef36ba8760  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture O(String arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0x5DBC00005E11;
        v72.m256i_i64[2] = C0L.a ^ 0x5DBC2B8AC503;
        v72.m256i_i64[1] = C0L.a ^ 0x75D09BCE674DC40F;
        if (((int)(NativeSupport.raw(94212, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = aBxes;
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 94212, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.n(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef36ba93d0  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture X(String arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0x4DE300002749;
        v72.m256i_i64[2] = C0L.a ^ 0x4DE3511F4173;
        v72.m256i_i64[1] = C0L.a ^ 0x506E598F18ECBD5A;
        if (((int)(NativeSupport.raw(94213, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = aBxes;
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 94213, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.n(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef36baa040  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture F(String arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0x6D310000684D;
        v72.m256i_i64[2] = C0L.a ^ 0x6D3118C6E1C3;
        v72.m256i_i64[1] = C0L.a ^ 0x70FD2A7F3E1AF252;
        if (((int)(NativeSupport.raw(94214, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = aBxes;
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 94214, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.n(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef36baacb0  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture B(String arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0x106300005C0B;
        v72.m256i_i64[2] = C0L.a ^ 0x106300160598;
        v72.m256i_i64[1] = C0L.a ^ 0x219444A379B94616;
        if (((int)(NativeSupport.raw(94215, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = aBxes;
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 94215, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.n(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef36bab920  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture Q(String arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0x381800007130;
        v72.m256i_i64[2] = C0L.a ^ 0x38188880DA95;
        v72.m256i_i64[1] = C0L.a ^ 0x3202FA8F4B506B28;
        if (((int)(NativeSupport.raw(94216, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = aBxes;
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 94216, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.n(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef36bac590  ((Z)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture C(boolean arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            int v29;
            long v37;
            long v39;
            long v46;
            long v55;
            long v62;
            long v64;
            long v70;
            long v74;
            long v75;
            long v76;
            long v77;

        v76.m256i_i64[0] = 0x4600001BD5;
        v76.m256i_i64[2] = C0L.a ^ 0x46D032DC1D;
        v76.m256i_i64[1] = C0L.a ^ 0x2688B5D388E881C5;
        if (((int)(NativeSupport.raw(94217, v74))) == 0) {
            v37 = Object.lookup();
            return null;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v37.findStatic();
            v55 = new Class[2];
            v55[0] = Integer.TYPE;
            v55[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v37;
            v64[1] = aBxes;
            v64[2] = v62;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 94217, v70);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v76.m256i_i32[0] = v23.intValue();
        v76.m256i_i32[2] = arg0;
        v76.m256i_i64[1] = CO.U(v76.m256i_u64[1]);
        v76.m256i_i32[4] = 2;
        v76.m256i_i64[2] = new Object[v76.m256i_u32[4]];
        if (v76.m256i_i64[2] != 0) {
            *(v76.m256i_u64[2]) = *(v76.m256i_u64[1]);
            v29 = *(v76.m256i_u64[2]);
            v76.m256i_i64[1] = v76.m256i_i64[3];
            v76.m256i_i64[2] = v76.m256i_i64[3];
            v77 = 1;
            v76.m256i_i64[3] = v77;
            if (v76.m256i_i64[1] != 0) {
                *((v29) + 1)[0] = /*value unresolved*/ null;
                *(v76.m256i_u64[1]) = *v76.m256i_i8;
                v76.m256i_i64[0] = v76.m256i_i64[2];
                v76.m256i_i64[1] = v76.m256i_i64[2];
                v76.m256i_i64[2] = v76.m256i_i64[1];
                v76.m256i_i64[2] = Integer.valueOf(v76.m256i_u64[2]);
                v76.m256i_i32[6] = 0;
                v76.m256i_i64[2] = v76.m256i_i64[3];
                v76.m256i_i64[3] = v76.m256i_i64[2];
                if (v76.m256i_i64[1] != 0) {
                    v76.m256i_i64[1][0] = /*value unresolved*/ null;
                    v75 = self.z(v76);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef36bad2c0  ((Ljava/util/function/Consumer;)V)
    // lift confidence: low
    public void P(Consumer arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v32;
            long v36;
            long v37;
            long v43;
            long v44;
            long v46;
            long v48;
            long v51;
            long v55;
            long v60;
            long v61;
            long v66;
            long v68;
            long v75;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v103;
            long v109;
            long v121;
            long v125;
            long v127;
            long v128;
            long v130;
            long v132;
            long v134;
            long v142;
            long v149;
            long v151;
            long v154;
            long v160;
            long v162;
            long v163;
            long v164;
            long v166;
            long v167;
            long v169;
            long v171;
            long v172;
            long v178;
            long v179;
            long v183;
            long v185;
            long v186;
            long v188;
            long v189;
            long v196;
            long v198;
            long v204;
            long v206;
            long v211;
            long v214;
            long v216;
            long v222;
            long v224;
            long v231;
            long v233;
            long v238;
            long v239;
            long v244;
            long v246;
            long v249;
            long v250;
            long v253;
            long v258;
            long v259;
            long v263;
            long v266;
            long v268;
            long v275;
            long v280;
            long v289;
            long v291;
            long v297;
            long v299;
            long v301;
            long v303;
            long v310;
            long v318;
            long v330;
            long v332;
            long v338;
            long v340;
            long v346;
            long v349;
            long v353;
            long v363;
            long v364;
            long v365;
            long v366;
            long v368;

        v9 = C0L.a ^ 0x2515F6B451AA;
        if (((int)(NativeSupport.raw(94218, v363))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            v66.findStatic();
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v66;
            v94[1] = "l";
            v94[2] = v92;
            v363 = InternalUtil.invokeMethodHandle();
            v363 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v363);
            v363 = sub_46EF4360ED20(a1, 94218, v100);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v364 = (int)(v21.booleanValue());
        v365 = Objects.requireNonNull(arg0);
        v366 = 3;
        if (((int)(NativeSupport.raw(94219, v363))) == 0) {
            v103 = Object.lookup();
            v109 = new Class[1];
            v109[0] = Object.class;
            v368 = MethodType.methodType();
            v121 = new Class[2];
            v121[0] = Consumer.class;
            v125 = env;
            NativeSupport.raw(a1, v121, 1);
            v349 = (int)(((int)(v121 >>> 32)) >>> 32);
            v127 = MethodType.methodType();
            v349 = 6;
            v128 = MethodHandleNatives.linkMethodHandleConstant();
            v130 = new Class[1];
            v130[0] = O5.class;
            v132 = MethodType.methodType();
            return;
            v134 = new Class[6];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v134[3] = MethodType.class;
            v134[4] = MethodHandle.class;
            v134[5] = MethodType.class;
            v142 = MethodType.methodType();
            return;
            v103.findStatic();
            v149 = new Class[1];
            v149[0] = Consumer.class;
            v151 = MethodType.methodType();
            v154 = new Object[6];
            v154[0] = v103;
            v154[1] = "accept";
            v154[2] = v151;
            v154[3] = v368;
            v154[4] = v128;
            v154[5] = v132;
            v363 = InternalUtil.invokeMethodHandle();
            v363 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v363);
            v363 = sub_46EF4360ED20(a1, 94219, v160);
        }
        v28 = new Object[1];
        v28[0] = arg0;
        v32 = InternalUtil.invokeSpread();
        if (self.E == 0) {
            // goto LABEL_229;
        }
        self.E.L(v366);
        if (((int)(NativeSupport.raw(94220, v363))) != 0) {
            // goto LABEL_35;
        }
        if (Object.class == 0) {
            // goto LABEL_140;
        }
        if (lookup == 0) {
            // goto LABEL_140;
        }
        v162 = Object.lookup();
        // goto LABEL_140;
        v188 = env;
        v189 = NativeSupport.raw(a1, 3, Class.class, 0);
        v188 = env;
        NativeSupport.raw(a1, v189, 0, MethodHandles.Lookup.class);
        v188 = env;
        NativeSupport.raw(a1, v189, 1, String.class);
        v188 = env;
        NativeSupport.raw(a1, v189, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_140;
        }
        v196 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        // goto LABEL_140;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_140;
        }
        v198 = env;
        if (self.findStatic == 0) {
            v163 = NativeSupport.raw(a1);
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, aBxes);
        v162.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        if (Boolean.class == 0) {
            // goto LABEL_140;
        }
        v204 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_265;
        }
        v368 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v188 = env;
        if (Class.class == 0) {
            // goto LABEL_193;
        }
        v206 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_140;
        }
        v204 = env;
        if (Long.TYPE == 0) {
            // label LABEL_265:
            v163 = NativeSupport.raw(a1);
            // goto LABEL_141;
        }
        v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v206[0] = v211;
        v206[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_140;
        }
        v214 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        v188 = env;
        v216 = NativeSupport.raw(a1, 3, Object.class, 0, v206, v196);
        v216[0] = v162;
        v216[1] = "l";
        v216[2] = v214;
        if (InternalUtil.class == 0) {
            // goto LABEL_140;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_140;
        }
        v363 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_140;
        }
        v363 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        v222 = NewGlobalRef(v363);
        v363 = sub_46EF4360ED20(a1, 94220, v222);
        // label LABEL_35:
        v36 = env;
        if (Object.class == 0) {
            v167 = NativeSupport.raw(a1);
            // goto LABEL_148;
        }
        v37 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_144;
        }
        if (Long.class == 0) {
            // goto LABEL_144;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_144;
        }
        v43 = Long.valueOf();
        v37[0] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        v44 = Long.valueOf();
        v37[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        // label LABEL_144:
        v167 = NativeSupport.exceptionOccurred();
        // label LABEL_148:
        v169 = env;
        if (Pl.class == 0) {
            // goto LABEL_231;
        }
        if ((NativeSupport.raw(a1, v167, Pl.class)) == 0) {
            // goto LABEL_146;
        }
        // goto LABEL_150;
        v48 = v46.method();
        v364 = (int)(v48.booleanValue());
        if (((int)v364) != 0) {
            return;
        }
        v364 = v364 == 0;
        if (((int)(NativeSupport.raw(94223, v363))) == 0) {
            v301 = Object.lookup();
            return;
            v303 = new Class[3];
            v303[0] = MethodHandles.Lookup.class;
            v303[1] = String.class;
            v303[2] = MethodType.class;
            v310 = MethodType.methodType();
            return;
            v301.findStatic();
            v318 = new Class[3];
            v318[0] = Boolean.TYPE;
            v318[1] = Long.TYPE;
            v318[2] = Long.TYPE;
            v330 = MethodType.methodType();
            v332 = new Object[3];
            v332[0] = v301;
            v332[1] = "l";
            v332[2] = v330;
            v363 = InternalUtil.invokeMethodHandle();
            v363 = InternalUtil.spreadOf();
            v338 = NewGlobalRef(v363);
            v363 = sub_46EF4360ED20(a1, 94223, v338);
        }
        v51 = new Object[3];
        v55 = Boolean.valueOf();
        v51[0] = v55;
        v60 = Long.valueOf();
        v51[1] = v60;
        v61 = Long.valueOf();
        v51[2] = v61;
        InternalUtil.invokeSpread();
        return;
        // goto LABEL_140;
        // goto LABEL_144;
        // label LABEL_140:
        v163 = NativeSupport.exceptionOccurred();
        // label LABEL_141:
        v166 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_146;
        }
        if ((NativeSupport.raw(a1, v163, Pl.class)) == 0) {
            // goto LABEL_146;
        }
        // label LABEL_150:
        if (((int)(NativeSupport.raw(94221, v363))) != 0) {
            // goto LABEL_151;
        }
        if (Object.class == 0) {
            // goto LABEL_167;
        }
        if (lookup == 0) {
            // goto LABEL_167;
        }
        v185 = Object.lookup();
        // goto LABEL_167;
        v171 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v224 = NativeSupport.raw(a1, 3, Class.class, 0);
        v171 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v224, 0, MethodHandles.Lookup.class);
        v171 = env;
        if (String.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v224, 1, String.class);
        v171 = env;
        if (MethodType.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v224, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_167;
        }
        v231 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        // goto LABEL_167;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_167;
        }
        v233 = env;
        if (self.findStatic == 0) {
            v186 = NativeSupport.raw(a1);
            // goto LABEL_214;
        }
        v353 = NativeSupport.raw(a1, aBxes);
        v185.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v238 = env;
        v239 = NativeSupport.raw(a1, 3, Class.class, 0, v353, v231);
        v238 = env;
        NativeSupport.raw(a1, v239, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_212;
        }
        v244 = env;
        if (Long.TYPE == 0) {
            v250 = NativeSupport.raw(a1);
            // goto LABEL_307;
        }
        v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v239[1] = v246;
        v239[2] = Long.TYPE;
        // label LABEL_212:
        // label LABEL_307:
        if ((v250 instanceof Pl) == 0) {
            Throw(v250);
            return;
        }
        // label LABEL_217:
        if (((int)(NativeSupport.raw(94222, v363))) == 0) {
            v266 = Object.lookup();
            return;
            v268 = new Class[3];
            v268[0] = MethodHandles.Lookup.class;
            v268[1] = String.class;
            v268[2] = MethodType.class;
            v275 = MethodType.methodType();
            return;
            v266.findStatic();
            return;
            v280 = new Class[3];
            v280[0] = Object.class;
            v280[1] = Long.TYPE;
            v280[2] = Long.TYPE;
            v289 = MethodType.methodType();
            v291 = new Object[3];
            v291[0] = v266;
            v291[1] = "l";
            v291[2] = v289;
            v363 = InternalUtil.invokeMethodHandle();
            v363 = InternalUtil.spreadOf();
            v297 = NewGlobalRef(v363);
            v363 = sub_46EF4360ED20(a1, 94222, v297);
        }
        v253 = new Object[3];
        v253[0] = v250;
        v258 = Long.valueOf();
        v253[1] = v258;
        v259 = Long.valueOf();
        v253[2] = v259;
        v263 = InternalUtil.invokeSpread();
        if (v263 != 0) {
            Throw();
            return;
        }
        // label LABEL_229:
        return;
        v238 = env;
        v340 = NativeSupport.raw(a1, 3, Object.class, 0, v239);
        v340[0] = v185;
        v340[1] = "l";
        v340[2] = v249;
        v363 = InternalUtil.invokeMethodHandle();
        v363 = InternalUtil.spreadOf();
        v346 = NewGlobalRef(v363);
        v363 = sub_46EF4360ED20(a1, 94221, v346);
        // label LABEL_151:
        v171 = env;
        v172 = NativeSupport.raw(a1, 3, Object.class, 0);
        v172[0] = v263;
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_167;
        }
        v178 = Long.valueOf();
        v172[1] = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v179 = Long.valueOf();
        v172[2] = v179;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_167;
        }
        v183 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (v183 != 0) {
            Throw();
            // label LABEL_167:
            v186 = NativeSupport.exceptionOccurred();
            // goto LABEL_214;
        }
        v299 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_167;
        v186 = NativeSupport.raw(a1);
        // label LABEL_214:
        v169 = env;
        if ((NativeSupport.raw(a1, v186, Pl.class)) == 0) {
            // goto LABEL_146;
        }
        // goto LABEL_217;
        // label LABEL_231:
        NativeSupport.raw(a1);
        // goto LABEL_146;
        // label LABEL_213:
        v186 = NativeSupport.raw(a1);
        // goto LABEL_214;
        // goto LABEL_212;
        v250 = NativeSupport.raw(a1);
        // goto LABEL_307;
        v164 = NativeSupport.exceptionOccurred();
        // label LABEL_146:
        Throw(v164);
        return;
        // label LABEL_193:
        v163 = NativeSupport.raw(a1);
        // goto LABEL_141;
    }

    // native EA: 0x46ef36bb1110  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture n(Object[] arg0) {
            byte v8;
            byte v16;
            int v21;
            long v30;
            long v31;
            long v32;

        if (arg0 == 0) {
            // goto LABEL_29;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_30;
        }
        v31.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // goto LABEL_33;
        }
        if (arg0[0] == 0) {
            // label LABEL_29:
            // goto LABEL_30;
        }
        v31.m256i_i32[0] = arg0[0].intValue();
        v31.m256i_i32[4] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v31.m256i_i64[1] = arg0[1];
        v16 = arg0[1] instanceof String;
        if (v16 == 0) {
            // label LABEL_33:
            // label LABEL_30:
            return null;
        }
        v31.m256i_i64[1] = CO.t(v31.m256i_u64[1]);
        v31.m256i_i32[4] = 2;
        v31.m256i_i64[2] = new Object[v31.m256i_u32[4]];
        if (v31.m256i_i64[2] == 0) {
            return null;
        }
        *(v31.m256i_u64[2]) = *(v31.m256i_u64[1]);
        v21 = *(v31.m256i_u64[2]);
        v31.m256i_i64[1] = v31.m256i_i64[3];
        v31.m256i_i64[2] = v31.m256i_i64[3];
        v32 = 1;
        v31.m256i_i64[3] = v32;
        if (v31.m256i_i64[1] == 0) {
            // goto LABEL_29;
        }
        *((v21) + 1)[0] = /*value unresolved*/ null;
        *(v31.m256i_u64[1]) = *v31.m256i_i8;
        v31.m256i_i64[0] = v31.m256i_i64[2];
        v31.m256i_i64[1] = v31.m256i_i64[2];
        v31.m256i_i64[2] = v31.m256i_i64[1];
        v31.m256i_i64[2] = Integer.valueOf(v31.m256i_u64[2]);
        v31.m256i_i32[6] = 0;
        v31.m256i_i64[2] = v31.m256i_i64[3];
        v31.m256i_i64[3] = v31.m256i_i64[2];
        if (v31.m256i_i64[1] == 0) {
            // goto LABEL_29;
        }
        v31.m256i_i64[1][0] = /*value unresolved*/ null;
        v30 = self.z(v31);
        return null;
        // goto LABEL_29;
    }

    // native EA: 0x46ef36bb1630  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture z(Object[] arg0) {
            byte v8;
            byte v13;
            long v19;
            long v27;
            long v31;
            long v36;
            long v46;
            long v49;
            long v51;
            long v53;
            long v56;
            long v64;
            long v67;
            long v72;
            long v78;
            long v79;
            long v81;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v91;

        if (self == 0) {
        }
        v89 = 0;
        if (arg0 == 0) {
            // goto LABEL_35;
        }
        if ((((int)v89) >= arg0.length) || (((int)v89) < 0)) {
            // label LABEL_36:
            // goto LABEL_37;
        }
        v88 = arg0[v89];
        v8 = v88 instanceof Integer;
        if (v8 == 0) {
            // label LABEL_40:
            // label LABEL_37:
            return null;
        }
        if (v88 == 0) {
            // label LABEL_35:
            // goto LABEL_37;
        }
        v88 = v88.intValue();
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_36;
        }
        v13 = arg0[1] instanceof yH;
        if (v13 == 0) {
            // goto LABEL_40;
        }
        if (self.E == 0) {
            // goto LABEL_35;
        }
        v87 = self.E.K(v88);
        if (((int)(NativeSupport.raw(94224, v84))) == 0) {
            v27 = Object.lookup();
            v31 = new Class[1];
            v31[0] = Object.class;
            v36 = MethodType.methodType();
            v46 = new Class[1];
            v49 = env;
            NativeSupport.raw(a1, v46, 0);
            v79 = (int)(((int)(v46 >>> 32)) >>> 32);
            v51 = MethodType.methodType();
            return null;
            v79 = 6;
            v91 = MethodHandleNatives.linkMethodHandleConstant();
            v53 = new Class[1];
            v53[0] = O5.class;
            v86 = MethodType.methodType();
            return null;
            v56 = new Class[6];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v56[3] = MethodType.class;
            v56[4] = MethodHandle.class;
            v56[5] = MethodType.class;
            v64 = MethodType.methodType();
            return null;
            v85 = v27.findStatic();
            return null;
            v81 = new Class[0];
            v67 = MethodType.methodType();
            v72 = new Object[6];
            v72[0] = v27;
            v72[1] = "apply";
            v72[2] = v67;
            v72[3] = v36;
            v72[4] = v91;
            v72[5] = v86;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 94224, v78);
        }
        new Object[0];
        v19 = InternalUtil.invokeSpread();
        if (v87 != 0) {
            v87 = v87.thenApply(v19);
            return null;
        }
        // goto LABEL_35;
    }

    // native EA: 0x46ef36bb25f0  ((Ljava/util/function/Consumer;La/O5;)V)
    // lift confidence: high
    private static void lambda$onProfileChanged$0(Consumer arg0, O5 arg1) {
        if (arg0 != 0) {
            arg0.accept(CO.i(arg1));
        }
    }

    // native EA: 0x46ef36bb2760  ((La/O5;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$refresh$0(O5 arg0) {
        return null;
    }

    public static void W(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean S() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean j() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36bb2770  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36bb2780  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3257;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (C0L.d == 0) {
            // goto LABEL_206;
        }
        v158 = C0L.d.get(v9);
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
        if (C0L.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= C0L.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(C0L.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(C0L.c, v40, 2);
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
        if (C0L.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = C0L.e.get(v158);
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
            if (((int)(NativeSupport.raw(94225, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 94225, v119);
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
            if (((int)(NativeSupport.raw(94226, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 94226, v125);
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
                        if (((int)(NativeSupport.raw(94227, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x300043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 94227, v155);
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
            if (C0L.class == 0) {
                // goto LABEL_185;
            }
            if (C0L.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (C0L.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, C0L.class, C0L.e);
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
        if (C0L.d == 0) {
            // goto LABEL_206;
        }
        v158 = C0L.d.putIfAbsent(v9);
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

    // native EA: 0x46ef36bb4aa0  ((IJIIJ)I)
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

    // native EA: 0x46ef36bb4b70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = C0L.a(v73);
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

    // native EA: 0x46ef36bb5770  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C0L.class == 0) {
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
        if (((int)(NativeSupport.raw(94228, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x300043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 94228, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(94229, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 94229, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(94230, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 94230, v86);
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

    // native EA: 0x46ef36bb69e0  ((JJ)I)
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
        if (C0L.class == 0) {
            // goto LABEL_138;
        }
        if (C0L.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0L.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C0L.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C0L.g[0] != 0) {
            // goto LABEL_7;
        }
        if (C0L.class == 0) {
            // goto LABEL_138;
        }
        if (C0L.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0L.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C0L.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C0L.f[0] != 0) && ((C0L.f[0] instanceof String) != 0)) {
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
                    v62 = ((-46) + ((v5 >> 35) & 0x7F)) + ((((-46) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C0L.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C0L.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C0L.f[0].toCharArray();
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
                        if (C0L.class == 0) {
                            break;
                        }
                        if (C0L.g == 0) {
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
                        if (C0L.g == 0) {
                            // goto LABEL_135;
                        }
                        C0L.g[(int)v6] = v50;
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

    // native EA: 0x46ef36bb78a0  (()V)
    // lift confidence: low
    private static void a() {
            long v29;
            long v31;
            long v33;
            long v35;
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
            long v61;
            long v62;
            long v63;
            long v64;
            long v65;
            long v66;
            long v67;
            long v68;
            long v69;
            long v70;
            Object[] v85 = new Object[3];
            Object[] v87 = new Object[4];
            Object[] v89 = new Object[5];
            Object[] v92 = new Object[4];
            Object[] v93 = new Object[8];
            Object[] v95 = new Object[8];
            Object[] v97 = new Object[11];

        if (((int)(NativeSupport.raw(94231, v70))) != 0) {
            if (C0L.f == 0) {
                // goto LABEL_53;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v29 = NativeSupport.newString(&0x7E005F003B0068);
            v70 = v29.intern();
            v31 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 94231, v31);
            if (C0L.f == 0) {
                // goto LABEL_53;
            }
        }
        C0L.f[0] = v70;
        C0L.f[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(94232, v69))) != 0) {
            if (C0L.g == 0) {
                // goto LABEL_53;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v33 = NativeSupport.newString(stack);
            v69 = v33.intern();
            v35 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(env, 94232, v35);
            if (C0L.g == 0) {
                // goto LABEL_53;
            }
        }
        C0L.g[1] = v69;
        C0L.f[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(94233, v68))) != 0) {
            if (C0L.g != 0) {
                // goto LABEL_27;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v36 = NativeSupport.newString(stack);
            v68 = v36.intern();
            v38 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(env, 94233, v38);
            if (C0L.g != 0) {
                // label LABEL_27:
                C0L.g[2] = v68;
                if (((int)(NativeSupport.raw(94234, v67))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x5C002C00770041);
                    v67 = v39.intern();
                    v41 = NewGlobalRef(v67);
                    v67 = sub_46EF4360ED20(env, 94234, v41);
                }
                C0L.f[3] = v67;
                if (((int)(NativeSupport.raw(94235, v66))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x560062002B001D);
                    v66 = v42.intern();
                    v44 = NewGlobalRef(v66);
                    v66 = sub_46EF4360ED20(env, 94235, v44);
                }
                C0L.f[4] = v66;
                if (((int)(NativeSupport.raw(94236, v65))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v65 = v45.intern();
                    v47 = NewGlobalRef(v65);
                    v65 = sub_46EF4360ED20(env, 94236, v47);
                }
                C0L.f[5] = v65;
                if (((int)(NativeSupport.raw(94237, v64))) != 0) {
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
                    v48 = NativeSupport.newString(stack);
                    v64 = v48.intern();
                    v50 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 94237, v50);
                }
                C0L.f[6] = v64;
                if (((int)(NativeSupport.raw(94238, v63))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v63 = v51.intern();
                    v53 = NewGlobalRef(v63);
                    v63 = sub_46EF4360ED20(env, 94238, v53);
                }
                C0L.f[7] = v63;
                if (((int)(NativeSupport.raw(94239, v62))) != 0) {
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
                    v54 = NativeSupport.newString(stack);
                    v62 = v54.intern();
                    v56 = NewGlobalRef(v62);
                    v62 = sub_46EF4360ED20(env, 94239, v56);
                }
                C0L.f[8] = v62;
                if (((int)(NativeSupport.raw(94240, v61))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v61 = v57.intern();
                    v59 = NewGlobalRef(v61);
                    v61 = sub_46EF4360ED20(env, 94240, v59);
                }
                C0L.f[9] = v61;
                return;
            }
        }
        // label LABEL_53:
    }

    // native EA: 0x46ef36bb8b20  ((JJ)Ljava/lang/Class;)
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

        v53 = C0L.a(arg0);
        v54 = v53;
        if (C0L.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C0L.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C0L.f[0] == 0) || (v15 = C0L.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C0L.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C0L.class == 0) {
            // goto LABEL_41;
        }
        if (C0L.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C0L.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C0L.class, C0L.g);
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
        if (C0L.class == 0) {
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
        if (C0L.class == 0) {
            // goto LABEL_41;
        }
        if (C0L.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C0L.class, C0L.f);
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

    // native EA: 0x46ef36bb9300  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36bb9780  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C0L.class == 0) {
            // goto LABEL_4;
        }
        if (C0L.a == 0) {
            // goto LABEL_4;
        }
        v30 = C0L.a(arg0);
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
                if (C0L.class == 0) {
                    // goto LABEL_4;
                }
                if (C0L.b == 0) {
                    // goto LABEL_4;
                }
                v30 = C0L.b(v30);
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

    // native EA: 0x46ef36bb9b60  ((JJ)Ljava/lang/reflect/Field;)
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

        if (C0L.class == 0) {
            // goto LABEL_4;
        }
        if (C0L.a == 0) {
            // goto LABEL_4;
        }
        v150 = C0L.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0L.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C0L.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C0L.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C0L.f[0] != 0) {
            v16 = C0L.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C0L.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C0L.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C0L.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C0L.g[0] != 0) {
                        v150 = C0L.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C0L.g[0] != 0) {
                            v150 = C0L.g[0].substring(v151);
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
                            if (C0L.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0L.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C0L.b(v150);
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
                            if (C0L.g[0] != 0) {
                                v150 = C0L.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C0L.g[0] != 0) {
                                    v150 = C0L.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C0L.g[0] != 0) {
                                        v150 = C0L.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C0L.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C0L.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C0L.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C0L.f == 0) {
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
                                                if (C0L.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C0L.f[(int)v151] = v124;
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
                                                        if (C0L.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C0L.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C0L.b(v150);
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
                                            if (C0L.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0L.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(94241, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 94241, v94);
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
                                                if (((int)(NativeSupport.raw(94242, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 94242, v148);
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
                                            if (C0L.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0L.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C0L.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C0L.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C0L.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C0L.b(&0x16FA6BAFFCA09);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C0L.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C0L.class == 0) {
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
        v108 = C0L.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C0L.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C0L.f[0].getKey();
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

    // native EA: 0x46ef36bbbb40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36bbc2c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C0L.class == 0) {
            // goto LABEL_4;
        }
        if (C0L.a == 0) {
            // goto LABEL_4;
        }
        v37 = C0L.a(arg0);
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
                if (C0L.class == 0) {
                    // goto LABEL_4;
                }
                if (C0L.b == 0) {
                    // goto LABEL_4;
                }
                v37 = C0L.b(v37);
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

    // native EA: 0x46ef36bbc720  ((JJ)Ljava/lang/reflect/Method;)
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

        if (C0L.class == 0) {
            // goto LABEL_4;
        }
        if (C0L.a == 0) {
            // goto LABEL_4;
        }
        v315 = C0L.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0L.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (C0L.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= C0L.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((C0L.f[0] == 0) || (v16 = C0L.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = C0L.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (C0L.f[0] != 0) {
                v315 = C0L.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (C0L.class == 0) {
            // goto LABEL_4;
        }
        if (C0L.b == 0) {
            // goto LABEL_4;
        }
        v315 = C0L.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (C0L.class == 0) {
                    // goto LABEL_4;
                }
                if (C0L.b == 0) {
                    // goto LABEL_4;
                }
                v315 = C0L.b(v315);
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
        if (C0L.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (C0L.a == 0) {
                // goto LABEL_4;
            }
            v315 = C0L.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(94243, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 94243, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = C0L.b(&0x16FA6BAFFCA09);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (C0L.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0L.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = C0L.b(v315);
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
                        if (C0L.f == 0) {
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
                        if (C0L.f == 0) {
                            // goto LABEL_289;
                        }
                        C0L.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(94244, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 94244, v172);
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
                        if (((int)(NativeSupport.raw(94245, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 94245, v197);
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
                        if (C0L.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0L.f[0].getName();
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
                        if (C0L.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0L.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(94246, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 94246, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (C0L.class == 0) {
                            // goto LABEL_4;
                        }
                        if (C0L.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = C0L.b(&0x16FA6BAFFCA09);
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
            if (C0L.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef36bbfc40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((((int)(v138 - 249)) >= 2) && (((int)v138) != 181)) && (((int)v138) != 76)) {
            if (C0L.class == 0) {
                // goto LABEL_19;
            }
            if (C0L.class == 0) {
                // goto LABEL_19;
            }
            v15 = env;
            if (C0L.d == 0) {
                // goto LABEL_45;
            }
            v138 = NativeSupport.raw(a1, C0L.class, C0L.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v45 = env;
            if (C0L.f == 0) {
                // label LABEL_219:
                v46 = NativeSupport.raw(a1);
                // label LABEL_220:
                v27 = env;
                if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                    // goto LABEL_24;
                }
                // goto LABEL_224;
                // goto LABEL_223;
            }
            v138 = NativeSupport.raw(a1, C0L.class, C0L.f);
            if (NativeSupport.hasException()) {
                // label LABEL_48:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
            v66 = env;
            if (C0L.a == 0) {
                // goto LABEL_106;
            }
            v139 = NativeSupport.raw(a1, C0L.class, C0L.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (v138 == 0) {
                // goto LABEL_216;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_217;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_48;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                if (self.getValue == 0) {
                    // goto LABEL_48;
                }
                if (v138 == 0) {
                    // goto LABEL_216;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (Class.class == 0) {
                    // goto LABEL_48;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_48;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_48;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_48;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_48;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (v138 == 108) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_48;
                                    }
                                } else {
                                    if (v138 == 227) {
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
                                v138 = arg0.findSpecial(v138);
                                // goto LABEL_176;
                                // goto LABEL_48;
                                // goto LABEL_216;
                                // label LABEL_106:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_220;
                            }
                        }
                    }
                    // label LABEL_216:
                    // label LABEL_217:
                    v45 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_48;
                    // goto LABEL_219;
                }
        }
            // goto LABEL_217;
        }
        if (C0L.class == 0) {
            // goto LABEL_19;
        }
        if (C0L.class == 0) {
            // goto LABEL_19;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, C0L.class, C0L.c, arg4);
        v19 = env;
        if (C0L.f == 0) {
            // label LABEL_197:
            v20 = NativeSupport.raw(a1);
            // label LABEL_198:
            v27 = env;
            if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v105 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v20);
            return null;
            // goto LABEL_223;
        }
        v138 = NativeSupport.raw(a1, C0L.class, C0L.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v49 = env;
        if (C0L.a == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v139 = NativeSupport.raw(a1, C0L.class, C0L.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v138 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
            // goto LABEL_195;
        }
        v138 = v138[v139];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
        if (v53 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v138 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v138 = v138.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v138 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v138 != 0) {
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v138 != 0) {
                        v138 = v138.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v138) {
                            case 249:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 181:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 76:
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
                        v138 = arg0.findStaticSetter(v138);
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
                            v139 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v139 = v139 - 2;
                            v140 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v119 = new Class[(int)v140];
                            if (v119 == 0) {
                                // goto LABEL_203;
                            }
                            v142 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v123 = env;
                            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v119[(int)v142] = v143;
                            v142 = 1;
                            v119[(int)v142] = Long.TYPE;
                            v129 = env;
                            v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                            return null;
                            // goto LABEL_203;
                            v133 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v27 = env;
                            if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v133 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v123 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v24 = NativeSupport.raw(a1);
        // label LABEL_20:
        v27 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(94247, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 94247, v92);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(94248, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 94248, v110);
                }
                // goto LABEL_129;
            }
        }
        if (v93 == 0) {
            // goto LABEL_156;
        }
        v139 = v93.toString();
        // label LABEL_129:
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(94249, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 94249, v113);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_156;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef36bc1a50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = C0L.a(arg0);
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

    // native EA: 0x46ef36bc20d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (C0L.class == 0) {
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
        if (C0L.class == 0) {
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
        if (((int)(NativeSupport.raw(94250, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x300043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 94250, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(94251, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 94251, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(94252, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 94252, v79);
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
            super.<init>(v86, C0L.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36bc3290  (()V)
    // lift confidence: low
    private static void _80891522df4c2439668307964237c0a2() {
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
            Object[] v334 = new Object[27];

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
        if (odd.Cw == 0) {
            // goto LABEL_4;
        }
        v270 = odd.Cw(v270);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0L.class == 0) {
            // goto LABEL_4;
        }
        if (C0L.a == 0) {
            // goto LABEL_4;
        }
        C0L.a = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = C0L.a ^ 0x1A7959D6A5CE;
        v270 = (int)(((C0L.a ^ 0x1A7959D6A5CE) >> 32) >>> 32);
        v270 = 10;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v270 = new Object[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (C0L.f == 0) {
            // goto LABEL_4;
        }
        C0L.f = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 10;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v270 = new String[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (C0L.g == 0) {
            // goto LABEL_4;
        }
        C0L.g = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0L.a == 0) {
            // goto LABEL_4;
        }
        C0L.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 0;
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
        if (C0L.class == 0) {
            // goto LABEL_4;
        }
        if (C0L.e == 0) {
            // goto LABEL_4;
        }
        C0L.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v272.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(94253, v291))) == 0) {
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
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Boolean.TYPE;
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
            v95[1] = "l";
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
            v291 = sub_46EF4360ED20(a1, 94253, v101);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(94256, v297))) != 0) {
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
            v45 = sub_46EF4360ED20(a1, 94256, v104);
        }
        v270 = Cipher.getInstance(v45);
        v271 = (int)(((int)(v270 >>> 32)) >>> 32);
        v271 = 2;
        if (((int)(NativeSupport.raw(94258, v296))) != 0) {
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
            v50 = sub_46EF4360ED20(a1, 94258, v107);
        }
        v272.m256i_i64[0] = v50;
        v272.m256i_i64[0] = SecretKeyFactory.getInstance(v272);
        v272.m256i_i32[2] = 8;
        v54 = new byte[8];
        v272.m256i_i64[1] = v54;
        if (v54 != 0) {
            v272.m256i_i64[2] = v54;
            v272.m256i_i32[6] = 0;
            v56 = HIBYTE(C0L.a);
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
            v270 = 11;
            v123 = new long[11];
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v270 = 0;
            if (((int)(NativeSupport.raw(94259, v295))) != 0) {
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
                v125 = sub_46EF4360ED20(a1, 94259, v128);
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
            if (((int)(NativeSupport.raw(94263, v294))) != 0) {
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
                v136 = sub_46EF4360ED20(a1, 94263, v139);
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
                                                                if (((int)(NativeSupport.raw(94266, v293))) != 0) {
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
                                                                    v219 = sub_46EF4360ED20(a1, 94266, v226);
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
                                                                    C0L.c = v123;
                                                                    v262 = new ConcurrentHashMap();
                                                                    if (v262 != 0) {
                                                                        if (v262 == 0) {
                                                                            // goto LABEL_276;
                                                                        }
                                                                        super.<init>();
                                                                        C0L.d = v262;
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
                                                            if (((int)(NativeSupport.raw(94267, v292))) != 0) {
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
                                                                v229 = sub_46EF4360ED20(a1, 94267, v232);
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
