package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/mf
public class mf {

    private static c3 b; // La/c3;
    private static c3 U; // La/c3;
    public static int s; // I
    public static int L; // I
    public static int r; // I
    public static int M; // I
    public static int g; // I
    public static int m; // I
    public static int F; // I
    public static int K; // I
    public static int E; // I
    public static int k; // I
    public static int I; // I
    private static long a; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public mf() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bf9e100  ((La/aH;)V)
    // lift confidence: low
    public static void t(aH arg0) {
            long v9;
            long v14;
            long v25;
            long v27;
            long v30;
            long v31;
            long v39;
            long v46;
            long v49;
            long v54;
            long v64;
            long v67;
            long v74;
            long v76;
            long v82;
            long v87;
            long v89;

        v9 = mf.a ^ 0x494D630B34F;
        v14 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            tv.N(arg0);
            v25 = Long.valueOf(mf.a ^ 0x240454188223);
        // [invalid target] mf.a ^ 0x240454188223[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(29784, v87))) == 0) {
                v89 = Object.lookup();
                return;
                v46 = new Class[3];
                v49 = env;
                NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
                v46[1] = String.class;
                v46[2] = MethodType.class;
                v54 = MethodType.methodType();
                v89 = v89.findStatic();
                v64 = new Class[3];
                v67 = env;
                NativeSupport.raw(a1, v64, 0, Object.class);
                v64[1] = Long.TYPE;
                v64[2] = Long.TYPE;
                v74 = MethodType.methodType();
                v76 = new Object[3];
                v76[0] = v89;
                v76[1] = "\u00de";
                v76[2] = v74;
                v87 = InternalUtil.invokeMethodHandle();
                v87 = InternalUtil.spreadOf();
                v82 = NewGlobalRef(v87);
                v87 = sub_46EF4360ED20(a1, 29784, v82);
            }
            v27 = new Object[3];
            v27[0] = mf.a ^ 0x240454188223;
            v30 = Long.valueOf();
            v27[1] = v30;
            v31 = Long.valueOf();
            v27[2] = v31;
            InternalUtil.invokeSpread();
            v39 = Long.valueOf(mf.a ^ 0x1D9E2BF2374F);
        // [invalid target] mf.a ^ 0x1D9E2BF2374F[0] = /*value unresolved*/ null;
            mf.D(mf.a ^ 0x1D9E2BF2374F);
        }
    }

    // native EA: 0x46ef3bf9f240  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void D(Object[] arg0) {
            byte v7;
            long v14;
            int v15;
            long v17;
            long v19;
            long v24;
            long v26;
            long v27;
            long v31;
            long v39;
            long v42;
            long v48;
            long v64;
            long v74;
            long v75;
            long v80;
            long v82;
            long v84;
            long v92;
            long v98;
            long v104;
            long v108;
            long v111;
            long v117;
            long v120;
            long v128;
            long v129;
            long v130;
            long v131;
            int v132;
            long v135;
            long v136;

        v131 = 0;
        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 0) {
            // goto LABEL_40;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_40:
            return;
        }
        if (arg0[0] != 0) {
            v130 = arg0[0].longValue();
            v14 = v130 ^ 0x635D88389B3D;
            v130 = v130 ^ 0x635D88389B3D;
            v15 = ((int)v130) ^ 0x9B3D;
            v131 = ((int)v130) ^ 0x9B3D;
            v17 = new Thread();
            if (v17 == 0) {
                return;
            }
            v131 = (int)(v14 >>> 32);
            v132 = WORD1(v14);
            if (((int)(NativeSupport.raw(29780, v128))) == 0) {
                v48 = Object.lookup();
                new Class[0];
                v136 = MethodType.methodType();
                v64 = new Class[3];
                v64[0] = Integer.TYPE;
                v64[1] = Integer.TYPE;
                v64[2] = Integer.TYPE;
                v74 = MethodType.methodType();
                v75 = MethodHandleNatives.linkMethodHandleConstant();
                v80 = new Class[0];
                v82 = MethodType.methodType();
                return;
                v84 = new Class[6];
                v84[0] = MethodHandles.Lookup.class;
                v84[1] = String.class;
                v84[2] = MethodType.class;
                v84[3] = MethodType.class;
                v84[4] = MethodHandle.class;
                v84[5] = MethodType.class;
                v92 = MethodType.methodType();
                return;
                v135 = v48.findStatic();
                return;
                v98 = new Class[3];
                v104 = GetStaticObjectField(Integer.class);
                v98[0] = v104;
                v98[1] = Integer.TYPE;
                v98[2] = Integer.TYPE;
                v108 = MethodType.methodType();
                v111 = new Object[6];
                v111[0] = v48;
                v111[1] = "run";
                v111[2] = v108;
                v111[3] = v136;
                v111[4] = v75;
                v111[5] = v82;
                v128 = InternalUtil.invokeMethodHandle();
                v128 = InternalUtil.spreadOf();
                v117 = NewGlobalRef(v128);
                v128 = sub_46EF4360ED20(a1, 29780, v117);
            }
            v19 = new Object[3];
            v24 = Integer.valueOf();
            v19[0] = v24;
            v26 = Integer.valueOf();
            v19[1] = v26;
            v27 = Integer.valueOf();
            v19[2] = v27;
            v31 = InternalUtil.invokeSpread();
            if (v17 != 0) {
                super.<init>(v31);
                v129 = Runtime.getRuntime();
                if (v129 != 0) {
                    v129.addShutdownHook(v17);
                    return;
                } else {
                    v120 = env;
                    if (NullPointerException.class == 0) {
                        v39 = NativeSupport.raw(a1);
                        // label LABEL_34:
                        v42 = env;
                        if (IllegalStateException.class != 0) {
                            if ((NativeSupport.raw(a1, v39, IllegalStateException.class)) != 0) {
                                return;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        Throw(v39);
                        return;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v39 = NativeSupport.exceptionOccurred();
                // goto LABEL_34;
            }
        }
    }

    // native EA: 0x46ef3bfa0630  ((I)[B)
    // lift confidence: low
    public static byte[] t(int arg0) {
            long v21;
            long v24;
            long v25;
            long v29;
            long v32;
            long v34;
            long v41;
            long v46;
            long v49;
            long v56;
            long v58;
            long v64;
            long v68;
            long v69;
            long v70;

        v68.m256i_i64[0] = mf.a;
        v68.m256i_i64[2] = 0x7E7400000002;
        v68.m256i_i32[3] = (v68.m256i_i64[0] ^ 0x65CE16487EA0) >> 32;
        v68.m256i_i64[0] = 0x65CE16487EA0;
        v68.m256i_i32[2] = arg0;
        v68.m256i_i64[2] = new Object[v68.m256i_u32[4]];
        if (v68.m256i_i64[2] != 0) {
            *(v68.m256i_u64[2]) = *(v68.m256i_u64[1]);
            v68.m256i_i64[1] = v68.m256i_i64[3];
            v68.m256i_i64[2] = v68.m256i_i64[3];
            v68.m256i_i64[3] = v68.m256i_i64[2];
            v68.m256i_i64[3] = Integer.valueOf(v68.m256i_u64[3]);
            v69 = 1;
            v68.m256i_i64[3] = v69;
            if (v68.m256i_i64[2] != 0) {
                v68.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v68.m256i_u64[1]) = *v68.m256i_i8;
                v68.m256i_i64[0] = v68.m256i_i64[2];
                *(v68.m256i_u64[2]) = *(v68.m256i_u64[1]);
                v68.m256i_i64[1] = v68.m256i_i64[3];
                v68.m256i_i64[2] = Long.valueOf(v68.m256i_u64[2]);
                v68.m256i_i32[6] = 0;
                v68.m256i_i64[2] = v68.m256i_i64[3];
                v68.m256i_i64[3] = v68.m256i_i64[2];
                v68.m256i_i64[1][0] = /*value unresolved*/ null;
                v68.m256i_i64[1] = 0xD6F9BA992152497D;
                v68.m256i_i64[2] = v68.m256i_i64[0] ^ 0x1BBA69360C59;
                if (((int)(NativeSupport.raw(29781, v70))) == 0) {
                    v32 = Object.lookup();
                    return null;
                    v34 = new Class[3];
                    v34[0] = MethodHandles.Lookup.class;
                    v34[1] = String.class;
                    v34[2] = MethodType.class;
                    v41 = MethodType.methodType();
                    return null;
                    v32.findStatic();
                    return null;
                    v46 = new Class[3];
                    v49 = env;
                    NativeSupport.raw(a1, v46, 0, Object.class);
                    v46[1] = Long.TYPE;
                    v46[2] = Long.TYPE;
                    v56 = MethodType.methodType();
                    v58 = new Object[3];
                    v58[0] = v32;
                    v58[1] = "\u00de";
                    v58[2] = v56;
                    v70 = InternalUtil.invokeMethodHandle();
                    v70 = InternalUtil.spreadOf();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(a1, 29781, v64);
                }
                v21 = new Object[3];
                v21[0] = v68.m256i_i64[0];
                v24 = Long.valueOf();
                v21[1] = v24;
                v25 = Long.valueOf();
                v21[2] = v25;
                v29 = InternalUtil.invokeSpread();
                v68.m256i_i64[0] = v29;
        }
        }
    }

    public static boolean L() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3bfa11f0  ((I)J)
    // lift confidence: low
    public static long I(int arg0) {
            long v21;
            long v24;
            long v25;
            long v29;
            long v33;
            long v35;
            long v42;
            long v49;
            long v55;
            long v57;
            long v63;
            long v66;
            long v67;
            Object[] v68 = new Object[10];

        v66.m256i_i64[0] = mf.a;
        v66.m256i_i64[2] = 0x1B2200000002;
        v66.m256i_i32[3] = (v66.m256i_i64[0] ^ 0x51305AC354A2) >> 32;
        v66.m256i_i64[0] = 0x51305AC354A2;
        v66.m256i_i32[2] = arg0;
        v66.m256i_i64[2] = new Object[v66.m256i_u32[4]];
        if (v66.m256i_i64[2] != 0) {
            *(v66.m256i_u64[2]) = *(v66.m256i_u64[1]);
            v66.m256i_i64[1] = v66.m256i_i64[3];
            v66.m256i_i64[2] = v66.m256i_i64[3];
            v66.m256i_i64[3] = v66.m256i_i64[2];
            v66.m256i_i64[3] = Integer.valueOf(v66.m256i_u64[3]);
            v67 = 1;
            v66.m256i_i64[3] = v67;
            if (v66.m256i_i64[2] != 0) {
                v66.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v66.m256i_u64[1]) = *v66.m256i_i8;
                v66.m256i_i64[0] = v66.m256i_i64[2];
                *(v66.m256i_u64[2]) = *(v66.m256i_u64[1]);
                v66.m256i_i64[1] = v66.m256i_i64[3];
                v66.m256i_i64[2] = Long.valueOf(v66.m256i_u64[2]);
                v66.m256i_i32[6] = 0;
                v66.m256i_i64[2] = v66.m256i_i64[3];
                v66.m256i_i64[3] = v66.m256i_i64[2];
                v66.m256i_i64[1][0] = /*value unresolved*/ null;
                v66.m256i_i64[1] = 0x7207F6D3E8B443BE;
                v66.m256i_i64[2] = v66.m256i_i64[0] ^ 0x4A129818A8A9;
                if (((int)(NativeSupport.raw(29782, stack))) == 0) {
                    v33 = Object.lookup();
                    return 0L;
                    v35 = new Class[3];
                    v35[0] = MethodHandles.Lookup.class;
                    v35[1] = String.class;
                    v35[2] = MethodType.class;
                    v42 = MethodType.methodType();
                    return 0L;
                    v33.findStatic();
                    v49 = new Class[3];
                    v49[0] = Object.class;
                    v49[1] = Long.TYPE;
                    v49[2] = Long.TYPE;
                    v55 = MethodType.methodType();
                    v57 = new Object[3];
                    v57[0] = v33;
                    v57[1] = "\u00de";
                    v57[2] = v55;
                    v63 = NewGlobalRef(InternalUtil.spreadOf());
                }
                v21 = new Object[3];
                v21[0] = v66.m256i_i64[0];
                v24 = Long.valueOf();
                v21[1] = v24;
                v25 = Long.valueOf();
                v21[2] = v25;
                v29 = InternalUtil.invokeSpread();
                v66.m256i_i64[0] = v29.longValue();
        }
        }
    }

    // native EA: 0x46ef3bfa1e00  ((JILjava/lang/String;)Z)
    // lift confidence: low
    public static boolean s(long arg0, int arg1, String arg2) {
            long v12;
            long v14;
            long v20;
            long v21;
            long v25;
            long v34;
            long v35;
            long v41;
            long v42;
            long v44;
            long v46;
            long v48;
            long v52;
            long v55;
            long v58;
            long v66;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v94;
            long v97;
            long v99;
            long v104;
            long v105;
            long v109;
            long v110;
            long v113;
            long v115;
            long v122;
            long v127;
            long v136;
            long v138;
            long v144;
            long v147;
            long v149;
            long v152;
            long v155;
            long v157;
            long v164;
            long v170;
            long v174;
            long v176;
            long v182;
            long v188;
            Object[] v189 = new Object[6];
            long v190;
            long v193;

        v12 = mf.a ^ 0x385B79C51F6E;
        if (((int)(NativeSupport.raw(29783, v188))) == 0) {
            v55 = Object.lookup();
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v66 = MethodType.methodType();
            v55.findStatic();
            v74 = new Class[2];
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v55;
            v85[1] = "\u00de";
            v85[2] = v83;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 29783, v91);
        }
        v14 = new Object[2];
        v20 = Long.valueOf();
        v14[0] = v20;
        v21 = Long.valueOf();
        v14[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (Object.class == 0) {
            // goto LABEL_77;
        }
        // goto LABEL_77;
        v190 = 3;
        if (arg2 == 0) {
            // goto LABEL_75;
        }
        arg2[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (Integer.class == 0) {
            // goto LABEL_77;
        }
        if (Integer.class == 0) {
            // goto LABEL_77;
        }
        v34 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_155;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v35 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
        if (arg1 != 0) {
            arg1[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            if (Long.class == 0) {
                // goto LABEL_77;
            }
            if (Long.class == 0) {
                // goto LABEL_77;
            }
            v34 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_155;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            v41 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] mf.a ^ 0x23FA191AF1A[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            v42 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            if (((int)(NativeSupport.raw(29786, v188))) != 0) {
                // goto LABEL_35;
            }
            // label LABEL_77:
            v94 = NativeSupport.exceptionOccurred();
            // goto LABEL_78;
            v34 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v34 = env;
            // label LABEL_155:
            v94 = NativeSupport.raw(a1);
            // goto LABEL_78;
            NativeSupport.raw(a1, v149, 2, v152);
            if (methodType == 0) {
                // goto LABEL_77;
            }
            v155 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            // goto LABEL_77;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_77;
            }
            v157 = env;
            if (self.findStatic == 0) {
                v94 = NativeSupport.raw(a1);
                // label LABEL_78:
                v97 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v94, IllegalStateException.class)) != 0) {
                        if (((int)(NativeSupport.raw(29789, v188))) == 0) {
                            v113 = Object.lookup();
                            return false;
                            v115 = new Class[3];
                            v115[0] = MethodHandles.Lookup.class;
                            v115[1] = String.class;
                            v115[2] = MethodType.class;
                            v122 = MethodType.methodType();
                            return false;
                            v113.findStatic();
                            return false;
                            v127 = new Class[3];
                            v127[0] = Object.class;
                            v127[1] = Long.TYPE;
                            v127[2] = Long.TYPE;
                            v136 = MethodType.methodType();
                            v138 = new Object[3];
                            v138[0] = v113;
                            v138[1] = "\u00de";
                            v138[2] = v136;
                            v188 = InternalUtil.invokeMethodHandle();
                            v188 = InternalUtil.spreadOf();
                            v144 = NewGlobalRef(v188);
                            v188 = sub_46EF4360ED20(a1, 29789, v144);
                        }
                        v99 = new Object[3];
                        v99[0] = v94;
                        v104 = Long.valueOf();
                        v99[1] = v104;
                        v105 = Long.valueOf();
                        v99[2] = v105;
                        v109 = InternalUtil.invokeSpread();
                        if (v109 == 0) {
                            return false;
                        }
                        v110 = env;
                        // label LABEL_94:
                        NativeSupport.raw(a1);
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v110 = env;
                // goto LABEL_94;
            }
            NativeSupport.raw(a1, "a");
            v147.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            if (Integer.class == 0) {
                // goto LABEL_77;
            }
            v93 = env;
            v193 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v34 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v164 = NativeSupport.raw(a1, 3, Class.class, 0);
            v34 = env;
            if (Object.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v164, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_77;
            }
            v93 = env;
            v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[1] = v170;
            v164[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_77;
            }
            v174 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            v34 = env;
            v176 = NativeSupport.raw(a1, 3, Object.class, 0, v164, v155);
            v176[0] = v147;
            v176[1] = "\u00de";
            v176[2] = v174;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 29786, v182);
            // label LABEL_35:
            v34 = env;
            v44 = NativeSupport.raw(a1, 3, Object.class, 0);
            v44[0] = v109;
            v46 = Long.valueOf();
            v44[1] = v46;
            v48 = Long.valueOf();
            v44[2] = v48;
            v52 = InternalUtil.invokeSpread();
            return false;
            // goto LABEL_77;
            // goto LABEL_155;
            // goto LABEL_77;
            // goto LABEL_155;
        } else {
            // label LABEL_75:
            v93 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_77;
        }
        v94 = NativeSupport.raw(a1);
        // goto LABEL_78;
    }

    // native EA: 0x46ef3bfa3ed0  ((II[BII)J)
    // lift confidence: low
    public static long W(int arg0, int arg1, byte[] arg2, int arg3, int arg4) {
            long v14;
            int v31;
            long v37;
            long v42;
            long v43;
            long v47;
            long v51;
            long v53;
            long v60;
            long v69;
            long v75;
            long v77;
            long v83;
            long v86;
            long v87;
            Object[] v88 = new Object[9];

        v86.m512i_i64[0] = mf.a;
        v14 = v86.m512i_i64[0] ^ 0x113E2E31013B;
        v86.m512i_i32[1] = (v86.m512i_i64[0] ^ 0x113E2E31013B) >> 32;
        v86.m512i_i32[3] = (v86.m512i_i64[0] ^ 0x2917ED248B15) >> 32;
        v86.m512i_i32[0] = arg0;
        v86.m512i_i32[2] = arg1;
        v86.m512i_i64[2] = arg2;
        v86.m512i_i32[6] = arg3;
        v86.m512i_i64[4] = v86.m512i_i64[0] ^ 0x2917ED248B15;
        v86.m512i_i32[10] = arg4;
        v86.m512i_i32[12] = 6;
        v86.m512i_i64[6] = new Object[v86.m512i_u32[12]];
        if (v86.m512i_i64[6] != 0) {
            *(v86.m512i_u64[6]) = *(v86.m512i_u64[5]);
            v86.m512i_i64[5] = v86.m512i_i64[7];
            v86.m512i_i64[6] = v86.m512i_i64[7];
            v86.m512i_i64[7] = v86.m512i_i64[6];
            v86.m512i_i64[7] = Integer.valueOf(v86.m512i_u64[7]);
            v87 = 5;
            v86.m512i_i64[7] = v87;
            if (v86.m512i_i64[6] == 0) {
                // goto LABEL_41;
            }
            v86.m512i_i64[6][0] = /*value unresolved*/ null;
            *(v86.m512i_u64[5]) = *(v86.m512i_u64[4]);
            v86.m512i_i64[4] = v86.m512i_i64[6];
            *(v86.m512i_u64[6]) = *(v86.m512i_u64[5]);
            v86.m512i_i64[5] = v86.m512i_i64[7];
            v86.m512i_i64[6] = Long.valueOf(v86.m512i_u64[6]);
            v86.m512i_i32[14] = 4;
            v86.m512i_i64[6] = v86.m512i_i64[7];
            v86.m512i_i64[7] = v86.m512i_i64[6];
            v86.m512i_i64[5][0] = /*value unresolved*/ null;
            *(v86.m512i_u64[4]) = *(v86.m512i_u64[3]);
            v86.m512i_i64[3] = v86.m512i_i64[5];
            v86.m512i_i64[4] = v86.m512i_i64[5];
            v86.m512i_i64[5] = v86.m512i_i64[4];
            v86.m512i_i64[5] = Integer.valueOf(v86.m512i_u64[5]);
            v86.m512i_i32[12] = 3;
            v86.m512i_i64[5] = v86.m512i_i64[6];
            v86.m512i_i64[6] = v86.m512i_i64[5];
            if (v86.m512i_i64[4] == 0) {
                // goto LABEL_41;
            }
            v86.m512i_i64[4][0] = /*value unresolved*/ null;
            *(v86.m512i_u64[3]) = *(v86.m512i_u64[2]);
            v31 = *(v86.m512i_u64[3]);
            v86.m512i_i64[2] = v86.m512i_i64[4];
            v86.m512i_i64[3] = v86.m512i_i64[4];
            v86.m512i_i32[10] = 2;
            v86.m512i_i64[4] = v86.m512i_i64[5];
            v86.m512i_i64[5] = v31;
            if (v86.m512i_i64[2] == 0) {
                // goto LABEL_41;
            }
            *((v31) + 1)[0] = /*value unresolved*/ null;
            *(v86.m512i_u64[2]) = *(v86.m512i_u64[1]);
            v86.m512i_i64[1] = v86.m512i_i64[3];
            v86.m512i_i64[2] = v86.m512i_i64[3];
            v86.m512i_i64[3] = v86.m512i_i64[2];
            v86.m512i_i64[3] = Integer.valueOf(v86.m512i_u64[3]);
            v86.m512i_i32[8] = 1;
            v86.m512i_i64[3] = v86.m512i_i64[4];
            v86.m512i_i64[4] = v86.m512i_i64[3];
            if (v86.m512i_i64[2] == 0) {
                // goto LABEL_41;
            }
            v86.m512i_i64[2][0] = /*value unresolved*/ null;
            *(v86.m512i_u64[1]) = *v86.m512i_i8;
            v86.m512i_i64[0] = v86.m512i_i64[2];
            v86.m512i_i64[1] = v86.m512i_i64[2];
            v86.m512i_i64[2] = v86.m512i_i64[1];
            v86.m512i_i64[2] = Integer.valueOf(v86.m512i_u64[2]);
            v86.m512i_i32[6] = 0;
            v86.m512i_i64[2] = v86.m512i_i64[3];
            v86.m512i_i64[3] = v86.m512i_i64[2];
            if (v86.m512i_i64[1] != 0) {
                v86.m512i_i64[1][0] = /*value unresolved*/ null;
                v86.m512i_i64[1] = 0xDB94CE2F06A73030;
                v86.m512i_i64[2] = v14;
                if (((int)(NativeSupport.raw(29785, stack))) == 0) {
                    v51 = Object.lookup();
                    return 0L;
                    v53 = new Class[3];
                    v53[0] = MethodHandles.Lookup.class;
                    v53[1] = String.class;
                    v53[2] = MethodType.class;
                    v60 = MethodType.methodType();
                    return 0L;
                    v51.findStatic();
                    v69 = new Class[3];
                    v69[0] = Object.class;
                    v69[1] = Long.TYPE;
                    v69[2] = Long.TYPE;
                    v75 = MethodType.methodType();
                    v77 = new Object[3];
                    v77[0] = v51;
                    v77[1] = "\u00de";
                    v77[2] = v75;
                    v83 = NewGlobalRef(InternalUtil.spreadOf());
                }
                v37 = new Object[3];
                v37[0] = v86.m512i_i64[0];
                v42 = Long.valueOf();
                v37[1] = v42;
                v43 = Long.valueOf();
                v37[2] = v43;
                v47 = InternalUtil.invokeSpread();
                v86.m512i_i64[0] = v47.longValue();
            } else {
                // label LABEL_41:
            }
        }
    }

    // native EA: 0x46ef3bfa4e30  ((I)[I)
    // lift confidence: low
    public static int[] a(int arg0) {
            long v9;
            long v10;
            long v25;
            long v28;
            long v29;
            long v33;
            long v36;
            long v38;
            long v45;
            long v50;
            long v58;
            long v60;
            long v66;
            long v69;
            long v71;
            long v72;
            long v73;

        v9 = mf.a ^ 0x1596B27A6745;
        v71.m256i_i64[1] = 0x6D95379C4358;
        v10 = mf.a ^ 0x780385E6241D;
        v71.m256i_i64[0] = mf.a ^ 0x780385E6241D;
        v71.m256i_i64[0] = v10;
        v71.m256i_i32[2] = arg0;
        v71.m256i_i32[4] = 2;
        v71.m256i_i64[2] = new Object[v71.m256i_u32[4]];
        if (v71.m256i_i64[2] != 0) {
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[3] = Integer.valueOf(v71.m256i_u64[3]);
            v72 = 1;
            v71.m256i_i64[3] = v72;
            if (v71.m256i_i64[2] != 0) {
                v71.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v71.m256i_u64[1]) = *v71.m256i_i8;
                v71.m256i_i64[0] = v71.m256i_i64[2];
                *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
                v71.m256i_i64[1] = v71.m256i_i64[3];
                v71.m256i_i64[2] = Long.valueOf(v71.m256i_u64[2]);
                v71.m256i_i32[6] = 0;
                v71.m256i_i64[2] = v71.m256i_i64[3];
                v71.m256i_i64[3] = v71.m256i_i64[2];
                v71.m256i_i64[1][0] = /*value unresolved*/ null;
                v71.m256i_i64[1] = 0xBDEA3F32F120A9FA;
                v71.m256i_i64[2] = v9;
                if (((int)(NativeSupport.raw(29787, v69))) == 0) {
                    v36 = Object.lookup();
                    return null;
                    v38 = new Class[3];
                    v38[0] = MethodHandles.Lookup.class;
                    v38[1] = String.class;
                    v38[2] = MethodType.class;
                    v45 = MethodType.methodType();
                    return null;
                    v73 = v36.findStatic();
                    return null;
                    v50 = new Class[4];
                    v50[0] = Object.class;
                    v50[1] = Object.class;
                    v50[2] = Long.TYPE;
                    v50[3] = Long.TYPE;
                    v58 = MethodType.methodType();
                    v60 = new Object[3];
                    v60[0] = v36;
                    v60[1] = "y";
                    v60[2] = v58;
                    v69 = InternalUtil.invokeMethodHandle();
                    v69 = InternalUtil.spreadOf();
                    v66 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 29787, v66);
                }
                v25 = new Object[4];
                v25[0] = mf.b;
                v25[1] = v71.m256i_i64[0];
                v28 = Long.valueOf();
                v25[2] = v28;
                v29 = Long.valueOf();
                v25[3] = v29;
                v33 = InternalUtil.invokeSpread();
        }
        }
    }

    // native EA: 0x46ef3bfa5a90  ((I)[I)
    // lift confidence: low
    public static int[] h(int arg0) {
            long v9;
            long v10;
            long v25;
            long v28;
            long v29;
            long v33;
            long v36;
            long v38;
            long v45;
            long v50;
            long v58;
            long v60;
            long v66;
            long v69;
            long v71;
            long v72;
            long v73;

        v9 = mf.a ^ 0x701A50E9AFB9;
        v71.m256i_i64[1] = 0x819D50F8BA4;
        v10 = mf.a ^ 0x780385E6241D;
        v71.m256i_i64[0] = mf.a ^ 0x780385E6241D;
        v71.m256i_i64[0] = v10;
        v71.m256i_i32[2] = arg0;
        v71.m256i_i32[4] = 2;
        v71.m256i_i64[2] = new Object[v71.m256i_u32[4]];
        if (v71.m256i_i64[2] != 0) {
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[3] = Integer.valueOf(v71.m256i_u64[3]);
            v72 = 1;
            v71.m256i_i64[3] = v72;
            if (v71.m256i_i64[2] != 0) {
                v71.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v71.m256i_u64[1]) = *v71.m256i_i8;
                v71.m256i_i64[0] = v71.m256i_i64[2];
                *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
                v71.m256i_i64[1] = v71.m256i_i64[3];
                v71.m256i_i64[2] = Long.valueOf(v71.m256i_u64[2]);
                v71.m256i_i32[6] = 0;
                v71.m256i_i64[2] = v71.m256i_i64[3];
                v71.m256i_i64[3] = v71.m256i_i64[2];
                v71.m256i_i64[1][0] = /*value unresolved*/ null;
                v71.m256i_i64[1] = 0x75165ABE13B36106;
                v71.m256i_i64[2] = v9;
                if (((int)(NativeSupport.raw(29788, v69))) == 0) {
                    v36 = Object.lookup();
                    return null;
                    v38 = new Class[3];
                    v38[0] = MethodHandles.Lookup.class;
                    v38[1] = String.class;
                    v38[2] = MethodType.class;
                    v45 = MethodType.methodType();
                    return null;
                    v73 = v36.findStatic();
                    return null;
                    v50 = new Class[4];
                    v50[0] = Object.class;
                    v50[1] = Object.class;
                    v50[2] = Long.TYPE;
                    v50[3] = Long.TYPE;
                    v58 = MethodType.methodType();
                    v60 = new Object[3];
                    v60[0] = v36;
                    v60[1] = "y";
                    v60[2] = v58;
                    v69 = InternalUtil.invokeMethodHandle();
                    v69 = InternalUtil.spreadOf();
                    v66 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 29788, v66);
                }
                v25 = new Object[4];
                v25[0] = mf.U;
                v25[1] = v71.m256i_i64[0];
                v28 = Long.valueOf();
                v25[2] = v28;
                v29 = Long.valueOf();
                v25[3] = v29;
                v33 = InternalUtil.invokeSpread();
        }
        }
    }

    // native EA: 0x46ef3bfa66f0  (()V)
    // lift confidence: low
    public static void m() {
            long v6;
            long v7;
            long v15;
            long v17;
            long v20;
            long v21;
            long v33;
            long v35;
            long v38;
            long v39;
            long v45;
            long v48;
            long v53;
            long v62;
            long v65;
            long v72;
            long v74;
            long v80;
            long v82;
            long v84;
            long v91;
            long v99;
            long v107;
            long v109;
            long v115;
            long v120;
            long v123;
            long v125;

        v6 = mf.a ^ 0x231B7464E255;
        v7 = mf.a ^ 0x5184EF96AC4B;
        v15 = Long.valueOf(v7);
        v7[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(29790, v120))) == 0) {
            v125 = Object.lookup();
            return;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v123 = v125.findStatic();
            v62 = new Class[4];
            v62[0] = Object.class;
            v65 = env;
            NativeSupport.raw(a1, v62, 1, Object.class);
            v62[2] = Long.TYPE;
            v62[3] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v125;
            v74[1] = "y";
            v74[2] = v72;
            v120 = InternalUtil.invokeMethodHandle();
            v120 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(a1, 29790, v80);
        }
        v17 = new Object[4];
        v17[0] = mf.b;
        v17[1] = v7;
        v20 = Long.valueOf();
        v17[2] = v20;
        v21 = Long.valueOf();
        v17[3] = v21;
        InternalUtil.invokeSpread();
        v33 = Long.valueOf(v7);
        v7[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(29792, v120))) == 0) {
            v82 = Object.lookup();
            return;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            return;
            v82.findStatic();
            v99 = new Class[4];
            v99[0] = Object.class;
            v99[1] = Object.class;
            v99[2] = Long.TYPE;
            v99[3] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v82;
            v109[1] = "y";
            v109[2] = v107;
            v120 = InternalUtil.invokeMethodHandle();
            v120 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(a1, 29792, v115);
        }
        v35 = new Object[4];
        v35[0] = mf.U;
        v35[1] = v7;
        v38 = Long.valueOf();
        v35[2] = v38;
        v39 = Long.valueOf();
        v35[3] = v39;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3bfa7cd0  ((I)[I)
    // lift confidence: low
    public static int[] E(int arg0) {
            long v21;
            long v24;
            long v25;
            long v29;
            long v32;
            long v34;
            long v41;
            long v46;
            long v49;
            long v56;
            long v58;
            long v64;
            long v68;
            long v69;
            long v70;

        v68.m256i_i64[0] = mf.a;
        v68.m256i_i64[2] = 0x436900000002;
        v68.m256i_i32[3] = (v68.m256i_i64[0] ^ 0x3ADAA3B17331) >> 32;
        v68.m256i_i64[0] = 0x3ADAA3B17331;
        v68.m256i_i32[2] = arg0;
        v68.m256i_i64[2] = new Object[v68.m256i_u32[4]];
        if (v68.m256i_i64[2] != 0) {
            *(v68.m256i_u64[2]) = *(v68.m256i_u64[1]);
            v68.m256i_i64[1] = v68.m256i_i64[3];
            v68.m256i_i64[2] = v68.m256i_i64[3];
            v68.m256i_i64[3] = v68.m256i_i64[2];
            v68.m256i_i64[3] = Integer.valueOf(v68.m256i_u64[3]);
            v69 = 1;
            v68.m256i_i64[3] = v69;
            if (v68.m256i_i64[2] != 0) {
                v68.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v68.m256i_u64[1]) = *v68.m256i_i8;
                v68.m256i_i64[0] = v68.m256i_i64[2];
                *(v68.m256i_u64[2]) = *(v68.m256i_u64[1]);
                v68.m256i_i64[1] = v68.m256i_i64[3];
                v68.m256i_i64[2] = Long.valueOf(v68.m256i_u64[2]);
                v68.m256i_i32[6] = 0;
                v68.m256i_i64[2] = v68.m256i_i64[3];
                v68.m256i_i64[3] = v68.m256i_i64[2];
                v68.m256i_i64[1][0] = /*value unresolved*/ null;
                v68.m256i_i64[1] = 0x99A2E69BB0D41B6A;
                v68.m256i_i64[2] = v68.m256i_i64[0] ^ 0x79B3BCBC430D;
                if (((int)(NativeSupport.raw(29791, v70))) == 0) {
                    v32 = Object.lookup();
                    return null;
                    v34 = new Class[3];
                    v34[0] = MethodHandles.Lookup.class;
                    v34[1] = String.class;
                    v34[2] = MethodType.class;
                    v41 = MethodType.methodType();
                    return null;
                    v32.findStatic();
                    return null;
                    v46 = new Class[3];
                    v49 = env;
                    NativeSupport.raw(a1, v46, 0, Object.class);
                    v46[1] = Long.TYPE;
                    v46[2] = Long.TYPE;
                    v56 = MethodType.methodType();
                    v58 = new Object[3];
                    v58[0] = v32;
                    v58[1] = "\u00de";
                    v58[2] = v56;
                    v70 = InternalUtil.invokeMethodHandle();
                    v70 = InternalUtil.spreadOf();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(a1, 29791, v64);
                }
                v21 = new Object[3];
                v21[0] = v68.m256i_i64[0];
                v24 = Long.valueOf();
                v21[1] = v24;
                v25 = Long.valueOf();
                v21[2] = v25;
                v29 = InternalUtil.invokeSpread();
                v68.m256i_i64[0] = v29;
        }
        }
    }

    // native EA: 0x46ef3bfa8890  ((III)V)
    // lift confidence: low
    private static void lambda$closeMediaOnExit$0(int arg0, int arg1, int arg2) {
            long v9;
            long v10;
            long v15;
            long v18;
            long v20;
            long v23;
            long v24;
            long v29;
            long v31;
            long v38;
            long v45;
            long v47;
            long v51;
            long v54;
            long v56;
            long v62;
            long v65;
            long v66;
            long v67;

        v66.m256i_i32[4] = 48;
        v66.m256i_i64[1] = arg2;
        v66.m256i_i64[0] = (arg2 | (((long)arg0) << 32)) | ((int)(arg1 << 16));
        v66.m256i_i64[1] = mf.a;
        v9 = v66.m256i_i64[0] ^ v66.m256i_i64[1];
        v66.m256i_i64[2] = 0x6663FA7334C7;
        v10 = (v66.m256i_i64[0] ^ v66.m256i_i64[1]) ^ 0x6663FA7334C7;
        v66.m256i_i32[3] = (int)(v10 >>> 32);
        v66.m256i_i64[0] = v10;
        v66.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_10;
        }
        v66.m256i_i64[1] = new Object[v66.m256i_u32[2]];
        if (v66.m256i_i64[1] == 0) {
            // goto LABEL_10;
        }
        *(v66.m256i_u64[1]) = *v66.m256i_i8;
        v66.m256i_i64[0] = v66.m256i_i64[2];
        *(v66.m256i_u64[2]) = *(v66.m256i_u64[1]);
        v66.m256i_i64[1] = v66.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_10;
        }
        v15 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_50;
        }
        v66.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v66.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v66.m256i_i32[6] = 0;
        v66.m256i_i64[2] = v66.m256i_i64[3];
        v66.m256i_i64[3] = v66.m256i_i64[2];
        v66.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v66.m256i_i64[1] = 0x76DCB88B49C9A018;
        v66.m256i_i64[2] = v9;
        if (((int)(NativeSupport.raw(29793, v65))) != 0) {
            // goto LABEL_14;
        }
        if (Object.class == 0) {
            // goto LABEL_10;
        }
        if (lookup == 0) {
            // goto LABEL_10;
        }
        v29 = Object.lookup();
        // goto LABEL_10;
        v15 = env;
        if (Class.class == 0) {
            // goto LABEL_50;
        }
        v31 = NativeSupport.raw(a1, 3, Class.class, 0);
        v15 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, v31, 0, MethodHandles.Lookup.class);
        v15 = env;
        if (String.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, v31, 1, String.class);
        v15 = env;
        if (MethodType.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, v31, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_10;
        }
        v38 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        // goto LABEL_10;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_10;
        }
        if (self.findStatic == 0) {
            v18 = env;
            // goto LABEL_11;
        }
        v29.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        if (Void.class == 0) {
            // goto LABEL_10;
        }
        v45 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_54;
        }
        v67 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v15 = env;
        if (Class.class == 0) {
            // goto LABEL_50;
        }
        v47 = NativeSupport.raw(a1, 3, Class.class, 0);
        v15 = env;
        if (Object.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, v47, 0, Object.class);
        v45 = env;
        if (Long.TYPE == 0) {
            // label LABEL_54:
            // goto LABEL_11;
        }
        v51 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v47[1] = v51;
        v47[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_10;
        }
        v54 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v15 = env;
        if (Object.class == 0) {
            // label LABEL_50:
            // goto LABEL_11;
        }
        v56 = NativeSupport.raw(a1, 3, Object.class, 0, v47, v38);
        v56[0] = v29;
        v56[1] = "\u00de";
        v56[2] = v54;
        if (InternalUtil.class == 0) {
            // goto LABEL_10;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_10;
        }
        v65 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_10;
        }
        v65 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v62 = NewGlobalRef(v65);
        v65 = sub_46EF4360ED20(a1, 29793, v62);
        // label LABEL_14:
        v15 = env;
        if (Object.class == 0) {
            // goto LABEL_50;
        }
        v20 = NativeSupport.raw(a1, 3, Object.class, 0);
        v20[0] = v66.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_10;
        }
        v23 = Long.valueOf();
        v20[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_10;
        }
        v24 = Long.valueOf();
        v20[2] = v24;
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
            v18 = env;
            // goto LABEL_11;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_10:
            v18 = env;
            // label LABEL_11:
            NativeSupport.raw(a1);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bfa9380  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bfa9390  ((JJ)I)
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
        if (mf.class == 0) {
            // goto LABEL_138;
        }
        if (mf.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mf.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= mf.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (mf.d[0] != 0) {
            // goto LABEL_7;
        }
        if (mf.class == 0) {
            // goto LABEL_138;
        }
        if (mf.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mf.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= mf.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((mf.c[0] != 0) && ((mf.c[0] instanceof String) != 0)) {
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
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = mf.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (mf.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = mf.c[0].toCharArray();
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
                        if (mf.class == 0) {
                            break;
                        }
                        if (mf.d == 0) {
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
                        if (mf.d == 0) {
                            // goto LABEL_135;
                        }
                        mf.d[(int)v6] = v50;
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

    // native EA: 0x46ef3bfaa250  (()V)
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
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            Object[] v212 = new Object[36];
            Object[] v217 = new Object[4];
            Object[] v220 = new Object[4];
            Object[] v223 = new Object[4];
            Object[] v226 = new Object[4];
            Object[] v229 = new Object[4];
            Object[] v232 = new Object[4];
            Object[] v235 = new Object[4];
            Object[] v238 = new Object[4];
            Object[] v241 = new Object[4];
            Object[] v244 = new Object[4];
            Object[] v247 = new Object[3];
            Object[] v249 = new Object[3];
            Object[] v251 = new Object[4];
            Object[] v253 = new Object[4];
            Object[] v255 = new Object[7];
            Object[] v258 = new Object[8];
            Object[] v261 = new Object[8];
            Object[] v264 = new Object[8];
            Object[] v267 = new Object[4];
            Object[] v268 = new Object[8];
            Object[] v270 = new Object[8];
            Object[] v272 = new Object[8];
            Object[] v274 = new Object[8];
            Object[] v276 = new Object[8];
            Object[] v278 = new Object[8];
            Object[] v280 = new Object[8];
            Object[] v282 = new Object[8];
            Object[] v284 = new Object[11];

        if (((int)(NativeSupport.raw(29794, v209))) != 0) {
            if (mf.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x50071004E0076);
            v209 = v38.intern();
            v40 = NewGlobalRef(v209);
            v209 = sub_46EF4360ED20(env, 29794, v40);
            if (mf.c != 0) {
                // label LABEL_7:
                mf.c[0] = v209;
                if (((int)(NativeSupport.raw(29795, v208))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v208 = v42.intern();
                    v44 = NewGlobalRef(v208);
                    v208 = sub_46EF4360ED20(env, 29795, v44);
                }
                mf.c[1] = v208;
                mf.c[2] = Long.TYPE;
                if (((int)(NativeSupport.raw(29796, v207))) != 0) {
                    if (mf.d != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v207 = v45.intern();
                    v47 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(env, 29796, v47);
                    if (mf.d != 0) {
                        // label LABEL_20:
                        mf.d[2] = v207;
                        if (((int)(NativeSupport.raw(29797, v206))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v206 = v48.intern();
                            v50 = NewGlobalRef(v206);
                            v206 = sub_46EF4360ED20(env, 29797, v50);
                        }
                        mf.c[3] = v206;
                        mf.c[4] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(29798, v205))) != 0) {
                            if (mf.d != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v205 = v51.intern();
                            v53 = NewGlobalRef(v205);
                            v205 = sub_46EF4360ED20(env, 29798, v53);
                            if (mf.d != 0) {
                                // label LABEL_33:
                                mf.d[4] = v205;
                                if (((int)(NativeSupport.raw(29799, v204))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v54 = NativeSupport.newString(stack);
                                    v204 = v54.intern();
                                    v56 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 29799, v56);
                                }
                                mf.c[5] = v204;
                                if (((int)(NativeSupport.raw(29800, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x24006000160039);
                                    v203 = v57.intern();
                                    v59 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 29800, v59);
                                }
                                mf.c[6] = v203;
                                if (((int)(NativeSupport.raw(29801, v202))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(stack);
                                    v202 = v60.intern();
                                    v62 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 29801, v62);
                                }
                                mf.c[7] = v202;
                                mf.c[8] = Void.TYPE;
                                if (((int)(NativeSupport.raw(29802, v201))) != 0) {
                                    if (mf.d != 0) {
                                        // label LABEL_52:
                                        mf.d[8] = v201;
                                        if (((int)(NativeSupport.raw(29804, v200))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v66 = NativeSupport.newString(stack);
                                            v200 = v66.intern();
                                            v68 = NewGlobalRef(v200);
                                            v200 = sub_46EF4360ED20(env, 29804, v68);
                                        }
                                        mf.c[9] = v200;
                                        if (((int)(NativeSupport.raw(29806, v199))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x50007800730032);
                                            v199 = v69.intern();
                                            v71 = NewGlobalRef(v199);
                                            v199 = sub_46EF4360ED20(env, 29806, v71);
                                        }
                                        mf.c[10] = v199;
                                        if (((int)(NativeSupport.raw(29807, v198))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v72 = NativeSupport.newString(stack);
                                            v198 = v72.intern();
                                            v74 = NewGlobalRef(v198);
                                            v198 = sub_46EF4360ED20(env, 29807, v74);
                                        }
                                        mf.c[11] = v198;
                                        if (((int)(NativeSupport.raw(29808, v197))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x330007002F0072);
                                            v197 = v76.intern();
                                            v78 = NewGlobalRef(v197);
                                            v197 = sub_46EF4360ED20(env, 29808, v78);
                                        }
                                        mf.c[12] = v197;
                                        mf.c[13] = Integer.TYPE;
                                        if (((int)(NativeSupport.raw(29809, v196))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v87 = NativeSupport.newString(stack);
                                            v196 = v87.intern();
                                            v89 = NewGlobalRef(v196);
                                            v196 = sub_46EF4360ED20(env, 29809, v89);
                                        }
                                        if (mf.d != 0) {
                                            mf.d[13] = v196;
                                            if (((int)(NativeSupport.raw(29810, v195))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(stack);
                                                v195 = v91.intern();
                                                v93 = NewGlobalRef(v195);
                                                v195 = sub_46EF4360ED20(env, 29810, v93);
                                            }
                                            mf.c[14] = v195;
                                            if (((int)(NativeSupport.raw(29811, v194))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v95 = NativeSupport.newString(stack);
                                                v194 = v95.intern();
                                                v97 = NewGlobalRef(v194);
                                                v194 = sub_46EF4360ED20(env, 29811, v97);
                                            }
                                            mf.c[15] = v194;
                                            if (((int)(NativeSupport.raw(29813, v193))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(stack);
                                                v193 = v99.intern();
                                                v101 = NewGlobalRef(v193);
                                                v193 = sub_46EF4360ED20(env, 29813, v101);
                                            }
                                            mf.c[16] = v193;
                                            if (((int)(NativeSupport.raw(29814, v192))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v192 = v103.intern();
                                                v105 = NewGlobalRef(v192);
                                                v192 = sub_46EF4360ED20(env, 29814, v105);
                                            }
                                            mf.c[17] = v192;
                                            if (((int)(NativeSupport.raw(29816, v191))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v191 = v107.intern();
                                                v109 = NewGlobalRef(v191);
                                                v191 = sub_46EF4360ED20(env, 29816, v109);
                                            }
                                            mf.c[18] = v191;
                                            if (((int)(NativeSupport.raw(29817, v190))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&3014704);
                                                v190 = v111.intern();
                                                v113 = NewGlobalRef(v190);
                                                v190 = sub_46EF4360ED20(env, 29817, v113);
                                            }
                                            mf.c[19] = v190;
                                            if (((int)(NativeSupport.raw(29818, v189))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v189 = v115.intern();
                                                v117 = NewGlobalRef(v189);
                                                v189 = sub_46EF4360ED20(env, 29818, v117);
                                            }
                                            mf.c[20] = v189;
                                            if (((int)(NativeSupport.raw(29820, v188))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v119 = NativeSupport.newString(&2949132);
                                                v188 = v119.intern();
                                                v121 = NewGlobalRef(v188);
                                                v188 = sub_46EF4360ED20(env, 29820, v121);
                                            }
                                            mf.c[21] = v188;
                                            if (((int)(NativeSupport.raw(29821, v187))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v187 = v123.intern();
                                                v125 = NewGlobalRef(v187);
                                                v187 = sub_46EF4360ED20(env, 29821, v125);
                                            }
                                            mf.c[22] = v187;
                                            if (((int)(NativeSupport.raw(29822, v186))) != 0) {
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
                                                v127 = NativeSupport.newString(stack);
                                                v186 = v127.intern();
                                                v129 = NewGlobalRef(v186);
                                                v186 = sub_46EF4360ED20(env, 29822, v129);
                                            }
                                            mf.c[23] = v186;
                                            if (((int)(NativeSupport.raw(29824, v185))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v185 = v131.intern();
                                                v133 = NewGlobalRef(v185);
                                                v185 = sub_46EF4360ED20(env, 29824, v133);
                                            }
                                            mf.c[24] = v185;
                                            if (((int)(NativeSupport.raw(29825, v184))) != 0) {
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
                                                v135 = NativeSupport.newString(stack);
                                                v184 = v135.intern();
                                                v137 = NewGlobalRef(v184);
                                                v184 = sub_46EF4360ED20(env, 29825, v137);
                                            }
                                            mf.c[25] = v184;
                                            if (((int)(NativeSupport.raw(29826, v183))) != 0) {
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
                                                v139 = NativeSupport.newString(stack);
                                                v183 = v139.intern();
                                                v141 = NewGlobalRef(v183);
                                                v183 = sub_46EF4360ED20(env, 29826, v141);
                                            }
                                            mf.c[26] = v183;
                                            if (((int)(NativeSupport.raw(29827, v182))) != 0) {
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
                                                v143 = NativeSupport.newString(stack);
                                                v182 = v143.intern();
                                                v145 = NewGlobalRef(v182);
                                                v182 = sub_46EF4360ED20(env, 29827, v145);
                                            }
                                            mf.c[27] = v182;
                                            if (((int)(NativeSupport.raw(29829, v181))) != 0) {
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
                                                v147 = NativeSupport.newString(stack);
                                                v181 = v147.intern();
                                                v149 = NewGlobalRef(v181);
                                                v181 = sub_46EF4360ED20(env, 29829, v149);
                                            }
                                            mf.c[28] = v181;
                                            if (((int)(NativeSupport.raw(29832, v180))) != 0) {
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
                                                v151 = NativeSupport.newString(stack);
                                                v180 = v151.intern();
                                                v153 = NewGlobalRef(v180);
                                                v180 = sub_46EF4360ED20(env, 29832, v153);
                                            }
                                            mf.c[29] = v180;
                                            if (((int)(NativeSupport.raw(29836, v179))) != 0) {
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
                                                v179 = v155.intern();
                                                v157 = NewGlobalRef(v179);
                                                v179 = sub_46EF4360ED20(env, 29836, v157);
                                            }
                                            mf.c[30] = v179;
                                            if (((int)(NativeSupport.raw(29837, v178))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v178 = v159.intern();
                                                v161 = NewGlobalRef(v178);
                                                v178 = sub_46EF4360ED20(env, 29837, v161);
                                            }
                                            mf.c[31] = v178;
                                            if (((int)(NativeSupport.raw(29839, v177))) != 0) {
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
                                                v177 = v163.intern();
                                                v165 = NewGlobalRef(v177);
                                                v177 = sub_46EF4360ED20(env, 29839, v165);
                                            }
                                            mf.c[32] = v177;
                                            if (((int)(NativeSupport.raw(29840, v176))) != 0) {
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
                                                v176 = v167.intern();
                                                v169 = NewGlobalRef(v176);
                                                v176 = sub_46EF4360ED20(env, 29840, v169);
                                            }
                                            mf.c[33] = v176;
                                            if (((int)(NativeSupport.raw(29843, v175))) != 0) {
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
                                                v175 = v171.intern();
                                                v173 = NewGlobalRef(v175);
                                                v175 = sub_46EF4360ED20(env, 29843, v173);
                                            }
                                            mf.c[34] = v175;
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
                                    v63 = NativeSupport.newString(stack);
                                    v201 = v63.intern();
                                    v65 = NewGlobalRef(v201);
                                    v201 = sub_46EF4360ED20(env, 29802, v65);
                                    if (mf.d != 0) {
                                        // goto LABEL_52;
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

    // native EA: 0x46ef3bfae100  ((JJ)Ljava/lang/Class;)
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

        v53 = mf.a(arg0);
        v54 = v53;
        if (mf.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= mf.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((mf.c[0] == 0) || (v15 = mf.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((mf.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (mf.class == 0) {
            // goto LABEL_41;
        }
        if (mf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (mf.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, mf.class, mf.d);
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
        if (mf.class == 0) {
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
        if (mf.class == 0) {
            // goto LABEL_41;
        }
        if (mf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, mf.class, mf.c);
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

    // native EA: 0x46ef3bfae8e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bfaed60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (mf.class == 0) {
            // goto LABEL_4;
        }
        if (mf.a == 0) {
            // goto LABEL_4;
        }
        v30 = mf.a(arg0);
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
                if (mf.class == 0) {
                    // goto LABEL_4;
                }
                if (mf.b == 0) {
                    // goto LABEL_4;
                }
                v30 = mf.b(v30);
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

    // native EA: 0x46ef3bfaf140  ((JJ)Ljava/lang/reflect/Field;)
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

        if (mf.class == 0) {
            // goto LABEL_4;
        }
        if (mf.a == 0) {
            // goto LABEL_4;
        }
        v150 = mf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mf.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (mf.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= mf.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (mf.c[0] != 0) {
            v16 = mf.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (mf.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (mf.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < mf.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (mf.d[0] != 0) {
                        v150 = mf.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (mf.d[0] != 0) {
                            v150 = mf.d[0].substring(v151);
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
                            if (mf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mf.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = mf.b(v150);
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
                            if (mf.d[0] != 0) {
                                v150 = mf.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (mf.d[0] != 0) {
                                    v150 = mf.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (mf.d[0] != 0) {
                                        v150 = mf.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = mf.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (mf.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = mf.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (mf.c == 0) {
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
                                                if (mf.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                mf.c[(int)v151] = v124;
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
                                                        if (mf.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (mf.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = mf.b(v150);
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
                                            if (mf.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mf.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(29803, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 29803, v94);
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
                                                if (((int)(NativeSupport.raw(29805, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 29805, v148);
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
                                            if (mf.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mf.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = mf.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (mf.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (mf.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = mf.b(&0x5BBC38B8D58C6);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = mf.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (mf.class == 0) {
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
        v108 = mf.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (mf.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = mf.c[0].getKey();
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

    // native EA: 0x46ef3bfb1150  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bfb18d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (mf.class == 0) {
            // goto LABEL_4;
        }
        if (mf.a == 0) {
            // goto LABEL_4;
        }
        v37 = mf.a(arg0);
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
                if (mf.class == 0) {
                    // goto LABEL_4;
                }
                if (mf.b == 0) {
                    // goto LABEL_4;
                }
                v37 = mf.b(v37);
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

    // native EA: 0x46ef3bfb1d30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (mf.class == 0) {
            // goto LABEL_4;
        }
        if (mf.a == 0) {
            // goto LABEL_4;
        }
        v315 = mf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mf.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (mf.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= mf.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((mf.c[0] == 0) || (v16 = mf.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = mf.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (mf.c[0] != 0) {
                v315 = mf.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (mf.class == 0) {
            // goto LABEL_4;
        }
        if (mf.b == 0) {
            // goto LABEL_4;
        }
        v315 = mf.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (mf.class == 0) {
                    // goto LABEL_4;
                }
                if (mf.b == 0) {
                    // goto LABEL_4;
                }
                v315 = mf.b(v315);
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
        if (mf.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (mf.a == 0) {
                // goto LABEL_4;
            }
            v315 = mf.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(29812, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 29812, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = mf.b(&0x5BBC38B8D58C6);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (mf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mf.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = mf.b(v315);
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
                        if (mf.c == 0) {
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
                        if (mf.c == 0) {
                            // goto LABEL_289;
                        }
                        mf.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(29815, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 29815, v172);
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
                        if (((int)(NativeSupport.raw(29819, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 29819, v197);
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
                        if (mf.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mf.c[0].getName();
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
                        if (mf.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mf.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(29823, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 29823, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (mf.class == 0) {
                            // goto LABEL_4;
                        }
                        if (mf.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = mf.b(&0x5BBC38B8D58C6);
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
            if (mf.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3bfb5250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 67)) > 0xD) || (, !(_bittest(&12289, (int)(v139 - 67))))) {
            if (((int)v139) != 231) {
                if (mf.class == 0) {
                    // goto LABEL_19;
                }
                if (mf.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (mf.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, mf.class, mf.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (mf.c == 0) {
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
                v139 = NativeSupport.raw(a1, mf.class, mf.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (mf.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, mf.class, mf.a, arg4);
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
                                    if (v139 == 222) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 121) {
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
        if (mf.class == 0) {
            // goto LABEL_19;
        }
        if (mf.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, mf.class, mf.c, arg4);
        v20 = env;
        if (mf.c == 0) {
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
        v139 = NativeSupport.raw(a1, mf.class, mf.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (mf.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, mf.class, mf.a, arg4);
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
                            case 'C':
                                // [stmt char_literal] 'C'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'P':
                                // [stmt char_literal] 'P'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'O':
                                // [stmt char_literal] 'O'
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
        if (((int)(NativeSupport.raw(29828, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 29828, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(29830, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 29830, v111);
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
        if (((int)(NativeSupport.raw(29831, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 29831, v114);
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

    // native EA: 0x46ef3bfb7060  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = mf.a(arg0);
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

    // native EA: 0x46ef3bfb76e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (mf.class == 0) {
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
        if (mf.class == 0) {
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
        if (((int)(NativeSupport.raw(29833, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 29833, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(29834, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 29834, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(29835, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 29835, v79);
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
            super.<init>(v86, mf.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bfb8890  (()V)
    // lift confidence: low
    private static void _4db49427410fea456f84ad966451510a() {
            long v14;
            long v15;
            long v24;
            long v29;
            long v33;
            int v37;
            long v40;
            long v42;
            long v43;
            long v45;
            int v47;
            int v50;
            long v57;
            long v62;
            long v64;
            long v71;
            long v72;
            long v74;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            int v95;
            int v100;
            int v104;
            int v106;
            int v108;
            long v110;
            int v111;
            long v113;
            int v114;
            long v116;
            int v117;
            long v119;
            int v120;
            int v122;
            int v126;
            long v127;
            int v128;
            long v129;
            int v130;
            long v131;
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
            long v147;
            long v152;
            long v154;
            long v156;
            long v157;
            long v159;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            int v178;
            int v180;
            long v181;
            long v183;
            long v185;
            long v191;
            long v196;
            long v201;
            long v206;
            long v211;
            long v216;
            long v221;
            long v226;
            long v231;
            long v236;
            long v240;
            long v243;
            long v257;
            long v268;
            long v269;
            long v271;
            long v274;
            long v276;
            long v284;
            long v289;
            long v295;
            long v298;
            long v304;
            long v306;
            long v310;
            long v314;
            long v322;
            long v325;
            long v339;
            long v350;
            long v351;
            long v353;
            long v356;
            long v358;
            long v366;
            long v371;
            long v377;
            long v380;
            long v386;
            long v388;
            long v392;
            long v396;
            long v407;
            long v410;
            long v418;
            long v419;
            long v420;
            long v421;
            long v424;
            long v435;
            long v436;
            long v437;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;
            long v450;
            int v477;
            Object[] v478 = new Object[2];
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[4];
            Object[] v484 = new Object[4];
            Object[] v485 = new Object[27];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v418 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v418 == 0) {
            // goto LABEL_408;
        }
        v418 = v418.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Mu == 0) {
            // goto LABEL_4;
        }
        v418 = odd.Mu(v418);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mf.class == 0) {
            // goto LABEL_4;
        }
        if (mf.a == 0) {
            // goto LABEL_4;
        }
        mf.a = v418;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = mf.a ^ 0x4A7C2E7F4E0B;
        v418 = (int)(((mf.a ^ 0x4A7C2E7F4E0B) >> 32) >>> 32);
        v420.m256i_i64[0] = 0x51C0D9B04907;
        v15 = mf.a ^ 0x1BBCF7CF070C;
        v419 = mf.a ^ 0x1BBCF7CF070C;
        v418 = 35;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v418 = new Object[(int)v418];
        if (v418 == 0) {
            // goto LABEL_4;
        }
        if (mf.c == 0) {
            // goto LABEL_4;
        }
        mf.c = v418;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v418 = 35;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v418 = new String[(int)v418];
        if (v418 == 0) {
            // goto LABEL_4;
        }
        if (mf.d == 0) {
            // goto LABEL_4;
        }
        mf.d = v418;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mf.a == 0) {
            // goto LABEL_4;
        }
        mf.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(29841, v446))) != 0) {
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
            v446 = v40.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v42 = NewGlobalRef(v446);
            v24 = sub_46EF4360ED20(env, 29841, v42);
        }
        v418 = Cipher.getInstance(v24);
        v419 = (int)(((int)(v418 >>> 32)) >>> 32);
        v419 = 2;
        if (((int)(NativeSupport.raw(29844, v445))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v445 = v43.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v45 = NewGlobalRef(v445);
            v29 = sub_46EF4360ED20(env, 29844, v45);
        }
        v420.m256i_i64[0] = v29;
        v420.m256i_i64[0] = SecretKeyFactory.getInstance(v420);
        v420.m256i_i32[2] = 8;
        v33 = new byte[8];
        v420.m256i_i64[1] = v33;
        if (v33 != 0) {
            v420.m256i_i64[2] = v33;
            v420.m256i_i32[6] = 0;
            v421 = (int)(SHIBYTE(mf.a));
            if ((v420.m256i_i32[6] >= v33.length) || (v420.m256i_i32[6] < 0)) {
                // label LABEL_411:
                // label LABEL_409:
                // goto LABEL_4;
            }
            v450 = mf.a ^ 0x78C1D427CDF5;
            v439 = mf.a ^ 0x1F5C7D463AFA;
            NativeSupport.setByteArrayRegion(v33, v420.m256i_u32[6], 1, v421);
            do {
                v420.m256i_i64[2] = v420.m256i_i64[1];
                v420.m256i_i32[6] = 1;
                v421 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v420.m256i_i64[1] == 0) {
                    // goto LABEL_408;
                }
                v50 = v420.m256i_i64[1].length;
                if ((v420.m256i_i32[6] >= v50) || (v420.m256i_i32[6] < 0)) {
                    // goto LABEL_411;
                }
                NativeSupport.setByteArrayRegion(v420.m256i_i64[1], v420.m256i_u32[6], 1, v421);
                if (0 < 0xFF) {
                    v47 = 0 + 1;
                } else {
                    v477 = *v420.m256i_i8;
                    *v420.m256i_i8 = v477;
                }
                v420.m256i_i32[4] = ++v37;
                v420.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v420.m256i_i64[2] = new DESKeySpec();
            if (v420.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v420.m256i_u64[2]) = *(v420.m256i_u64[1]);
            v420.m256i_i64[1] = v420.m256i_i64[3];
            v420.m256i_i64[2] = v420.m256i_i64[3];
            v420.m256i_i64[3] = v420.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v420.m256i_i64[2] == 0) {
                // goto LABEL_408;
            }
            super.<init>(v420.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v420.m256i_i64[0] == 0) {
                // goto LABEL_408;
            }
            v420.m256i_i64[0] = v420.m256i_i64[0].generateSecret(v420.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v57 = new IvParameterSpec();
            v420.m256i_i64[1] = v57;
            if (v57 == 0) {
                // goto LABEL_4;
            }
            v420.m256i_i64[2] = v57;
            v420.m256i_i32[6] = 8;
            v420.m256i_i64[3] = new byte[8];
            if (v420.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v420.m256i_i64[2] == 0) {
                // goto LABEL_408;
            }
            super.<init>(v420.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v418 == 0) {
                // label LABEL_408:
                // goto LABEL_409;
            }
            v418.init(v419);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v418 = 11;
            v62 = new long[11];
            if (v62 == 0) {
                // goto LABEL_4;
            }
            v418 = 0;
            if (((int)(NativeSupport.raw(29845, v444))) != 0) {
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
                v181 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v444 = v181.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v183 = NewGlobalRef(v444);
                v64 = sub_46EF4360ED20(env, 29845, v183);
            }
            v418 = sub_46EF4360F510(env, v64);
            v419 = 0;
            v420.m256i_i32[0] = 8;
            // label LABEL_83:
            v424 = v418;
            v435 = 8;
            if (v64 == 0) {
                // goto LABEL_408;
            }
            v418 = v64.substring(v419);
            if (((int)(NativeSupport.raw(29847, v443))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v72 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v443 = v72.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v74 = NewGlobalRef(v443);
                v71 = sub_46EF4360ED20(env, 29847, v74);
            }
            if (v418 != 0) {
                v418 = v418.getBytes(v71);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v419 = 0;
                v420.m256i_i64[0] = v418;
                v420.m256i_i32[2] = 0;
                if (v418 != 0) {
                    if ((v420.m256i_i32[2] < v418.length) && (v420.m256i_i32[2] >= 0)) {
                        v78 = GetPrimitiveArrayCritical(v418, 0);
                        v420.m256i_i32[0] = *(v78 + v420.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v418, v78, 2);
                        v420.m256i_i64[0] = ((long)v420.m256i_u32[0]) << 56;
                        v420.m256i_i64[1] = v418;
                        v420.m256i_i32[4] = 1;
                        if ((v420.m256i_i32[4] < v418.length) && (v420.m256i_i32[4] >= 0)) {
                            v80 = GetPrimitiveArrayCritical(v418, 0);
                            v420.m256i_i32[2] = *(v80 + v420.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v418, v80, 2);
                            v420.m256i_i64[2] = 2;
                            v420.m256i_i64[0] = ((long)v420.m256i_u8[8]) << 48;
                            v420.m256i_i64[1] = v418;
                            if ((v420.m256i_i32[4] < v418.length) && (v420.m256i_i32[4] >= 0)) {
                                v82 = GetPrimitiveArrayCritical(v418, 0);
                                v420.m256i_i32[2] = *(v82 + v420.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v418, v82, 2);
                                v420.m256i_i64[2] = 3;
                                v420.m256i_i64[0] = ((long)v420.m256i_u8[8]) << 40;
                                v420.m256i_i64[1] = v418;
                                if ((v420.m256i_i32[4] < v418.length) && (v420.m256i_i32[4] >= 0)) {
                                    v84 = GetPrimitiveArrayCritical(v418, 0);
                                    v420.m256i_i32[2] = *(v84 + v420.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v418, v84, 2);
                                    v420.m256i_i64[2] = 4;
                                    v420.m256i_i64[0] = ((long)v420.m256i_u8[8]) << 32;
                                    v420.m256i_i64[1] = v418;
                                    if ((v420.m256i_i32[4] < v418.length) && (v420.m256i_i32[4] >= 0)) {
                                        v86 = GetPrimitiveArrayCritical(v418, 0);
                                        v420.m256i_i32[2] = *(v86 + v420.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v418, v86, 2);
                                        v420.m256i_i64[2] = 5;
                                        v420.m256i_i64[0] = (int)(v420.m256i_i32[2] << 24);
                                        v420.m256i_i64[1] = v418;
                                        if ((v420.m256i_i32[4] < v418.length) && (v420.m256i_i32[4] >= 0)) {
                                            v88 = GetPrimitiveArrayCritical(v418, 0);
                                            v420.m256i_i32[2] = *(v88 + v420.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v418, v88, 2);
                                            v420.m256i_i64[2] = 6;
                                            v420.m256i_i64[0] = v420.m256i_u8[8] << 16;
                                            v420.m256i_i64[1] = v418;
                                            if ((v420.m256i_i32[4] < v418.length) && (v420.m256i_i32[4] >= 0)) {
                                                v90 = GetPrimitiveArrayCritical(v418, 0);
                                                v420.m256i_i32[2] = *(v90 + v420.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v418, v90, 2);
                                                v420.m256i_i64[2] = 7;
                                                v420.m256i_i64[0] = (int)(v420.m256i_i16[4] << 8);
                                                v420.m256i_i64[1] = v418;
                                                if ((v420.m256i_i32[4] < v418.length) && (v420.m256i_i32[4] >= 0)) {
                                                    v92 = GetPrimitiveArrayCritical(v418, 0);
                                                    v420.m256i_i32[2] = *(v92 + v420.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v418, v92, 2);
                                                    v420.m256i_i64[0] = v420.m256i_u8[8];
                                                    v420.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v420.m256i_u64[1]) = *v420.m256i_i8;
                                                    v420.m256i_i64[0] = v420.m256i_i64[2];
                                                    v420.m256i_i32[2] = 8;
                                                    v94 = new byte[8];
                                                    v420.m256i_i64[1] = v94;
                                                    if (v94 != 0) {
                                                        v95 = 0 + 1;
                                                        while (1) {
                                                            v436 = v435;
                                                            v424 = v424;
                                                            v440 = v95;
                                                            v420.m256i_i64[2] = v94;
                                                            v420.m256i_i32[6] = 0;
                                                            v421 = (int)(SHIBYTE(v420.m256i_u64[1]));
                                                            v104 = jni_558(env);
                                                            if (v420.m256i_i32[6] >= v104) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v94, v420.m256i_u32[6], 1, v421);
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v420.m256i_i32[6] = 1;
                                                            v421 = (int)(SBYTE6(v420.m256i_u64[1]));
                                                            v106 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v106) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v420.m256i_i64[1], v420.m256i_u32[6], 1, v421);
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v420.m256i_i32[6] = 2;
                                                            v421 = (int)(SBYTE5(v420.m256i_u64[1]));
                                                            v108 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v108) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v420.m256i_i64[1], v420.m256i_u32[6], 1, v421);
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v420.m256i_i32[6] = 3;
                                                            v110 = (int)(v420.m256i_u64[1] >>> 32);
                                                            v110 = SBYTE4(v420.m256i_u64[1]);
                                                            v111 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v111) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v420.m256i_i64[1], v420.m256i_u32[6], 1, v110);
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v420.m256i_i32[6] = 4;
                                                            v113 = v420.m256i_u64[1] >> 24;
                                                            v113 = SBYTE3(v420.m256i_u64[1]);
                                                            v114 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v114) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v420.m256i_i64[1], v420.m256i_u32[6], 1, v113);
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v420.m256i_i32[6] = 5;
                                                            v116 = v420.m256i_u64[1] >> 16;
                                                            v116 = SBYTE2(v420.m256i_u64[1]);
                                                            v117 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v117) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v420.m256i_i64[1], v420.m256i_u32[6], 1, v116);
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v420.m256i_i32[6] = 6;
                                                            v119 = v420.m256i_u64[1] >> 8;
                                                            v119 = SBYTE1(v420.m256i_u64[1]);
                                                            v120 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v120) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v420.m256i_i64[1], v420.m256i_u32[6], 1, v119);
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v420.m256i_i32[6] = 7;
                                                            v421 = (int)(((int)(v420.m256i_u64[1] >>> 32)) >>> 32);
                                                            v421 = (byte)v420.m256i_u64[1];
                                                            v122 = v420.m256i_i64[1].length;
                                                            if ((v420.m256i_i32[6] >= v122) || (v420.m256i_i32[6] < 0)) {
                                                                // goto LABEL_411;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v420.m256i_i64[1], v420.m256i_u32[6], 1, v421);
                                                            v420.m256i_i64[1] = v418;
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v420.m256i_i64[1] == 0) {
                                                                // goto LABEL_408;
                                                            }
                                                            v420.m256i_i64[1] = v420.m256i_i64[1].doFinal(v420.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v420.m256i_i32[4] = 0;
                                                            if (v420.m256i_i64[1] == 0) {
                                                                // goto LABEL_408;
                                                            }
                                                            v126 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[4] >= v126) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[4] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v127 = GetPrimitiveArrayCritical(v420.m256i_i64[1], 0);
                                                            v420.m256i_i32[2] = *(v127 + v420.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v420.m256i_i64[1], v127, 2);
                                                            v420.m256i_i64[1] = ((long)v420.m256i_u32[2]) << 56;
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v420.m256i_i32[6] = 1;
                                                            v128 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v128) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v129 = GetPrimitiveArrayCritical(v420.m256i_i64[1], 0);
                                                            v420.m256i_i32[4] = *(v129 + v420.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v420.m256i_i64[1], v129, 2);
                                                            v420.m256i_i64[3] = 2;
                                                            v420.m256i_i64[1] = ((long)v420.m256i_u8[16]) << 48;
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v130 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v130) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v131 = GetPrimitiveArrayCritical(v420.m256i_i64[1], 0);
                                                            v420.m256i_i32[4] = *(v131 + v420.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v420.m256i_i64[1], v131, 2);
                                                            v420.m256i_i64[3] = 3;
                                                            v420.m256i_i64[1] = ((long)v420.m256i_u8[16]) << 40;
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v132 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v132) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v133 = GetPrimitiveArrayCritical(v420.m256i_i64[1], 0);
                                                            v420.m256i_i32[4] = *(v133 + v420.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v420.m256i_i64[1], v133, 2);
                                                            v420.m256i_i64[3] = 4;
                                                            v420.m256i_i64[1] = ((long)v420.m256i_u8[16]) << 32;
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v134 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v134) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v135 = GetPrimitiveArrayCritical(v420.m256i_i64[1], 0);
                                                            v420.m256i_i32[4] = *(v135 + v420.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v420.m256i_i64[1], v135, 2);
                                                            v420.m256i_i64[3] = 5;
                                                            v420.m256i_i64[1] = (int)(v420.m256i_i32[4] << 24);
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v136 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v136) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v137 = GetPrimitiveArrayCritical(v420.m256i_i64[1], 0);
                                                            v420.m256i_i32[4] = *(v137 + v420.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v420.m256i_i64[1], v137, 2);
                                                            v420.m256i_i64[3] = 6;
                                                            v420.m256i_i64[1] = v420.m256i_u8[16] << 16;
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v138 = v420.m256i_i64[1].length;
                                                            if (v420.m256i_i32[6] >= v138) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[6] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v139 = GetPrimitiveArrayCritical(v420.m256i_i64[1], 0);
                                                            v420.m256i_i32[4] = *(v139 + v420.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v420.m256i_i64[1], v139, 2);
                                                            v420.m256i_i64[3] = 7;
                                                            v420.m256i_i64[1] = (int)(v420.m256i_i16[8] << 8);
                                                            v420.m256i_i64[2] = v420.m256i_i64[1];
                                                            v140 = v420.m256i_i64[1].length;
                                                            if ((v420.m256i_i32[6] >= v140) || (v420.m256i_i32[6] < 0)) {
                                                                // goto LABEL_411;
                                                            }
                                                            v141 = GetPrimitiveArrayCritical(v420.m256i_i64[1], 0);
                                                            v420.m256i_i32[4] = *(v141 + v420.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v420.m256i_i64[1], v141, 2);
                                                            v420.m256i_i64[3] = 255;
                                                            v420.m256i_i64[1] = v420.m256i_u8[16];
                                                            *(v420.m256i_u64[1]) = *v420.m256i_i8;
                                                            v420.m256i_i64[0] = v420.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v142 = 0 + 1;
                                                            }
                                                            if (v420.m256i_i32[2] != 0) {
                                                                if (v62 == 0) {
                                                                    // goto LABEL_408;
                                                                }
                                                                if ((((int)v419) >= v62.length) || (((int)v419) < 0)) {
                                                                    // goto LABEL_411;
                                                                }
                                                                SetLongArrayRegion(v62, (int)v419, 1, v420.m256i_i64[0]);
                                                                v418 = v436;
                                                                v419 = v424;
                                                                if (((int)v436) < ((int)v424)) {
                                                                    if (v142 == 255) {
                                                                    } else {
                                                                        v178 = v142 + 1;
                                                                    }
                                                                    v419 = v436;
                                                                    v180 = v436 + 8;
                                                                    v420.m256i_i32[0] = v436 + 8;
                                                                    // goto LABEL_83;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(29848, v442))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v152 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v442 = v152.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v154 = NewGlobalRef(v442);
                                                                    v147 = sub_46EF4360ED20(env, 29848, v154);
                                                                }
                                                                v418 = sub_46EF4360F510(env, v147);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v418 == 0) {
                                                                    // goto LABEL_408;
                                                                }
                                                                if ((((int)v147) >= v418.length) || (((int)v147) < 0)) {
                                                                    // goto LABEL_411;
                                                                }
                                                                SetLongArrayRegion(v62, (int)v147, 1, v420.m256i_i64[0]);
                                                                v418 = v436;
                                                                v419 = v424;
                                                                if (((int)v436) >= ((int)v424)) {
                                                                    v420.m256i_i32[0] = 0;
                                                                    if (v62 == 0) {
                                                                        // goto LABEL_408;
                                                                    }
                                                                    if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                        v185 = GetPrimitiveArrayCritical(v62, 0);
                                                                        v419 = *(v185 + (8 * v420.m256i_i32[0]));
                                                                        ReleasePrimitiveArrayCritical(v62, v185, 2);
                                                                        if (mf.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (mf.k == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        mf.k = (int)v419;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v420.m256i_i32[0] = 4;
                                                                        if (v62 == 0) {
                                                                            // goto LABEL_408;
                                                                        }
                                                                        if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                            v191 = GetPrimitiveArrayCritical(v62, 0);
                                                                            v419 = *(v191 + (8 * v420.m256i_i32[0]));
                                                                            ReleasePrimitiveArrayCritical(v62, v191, 2);
                                                                            if (mf.K == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            mf.K = (int)v419;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v420.m256i_i32[0] = 2;
                                                                            if (v62 == 0) {
                                                                                // goto LABEL_408;
                                                                            }
                                                                            if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                                v196 = GetPrimitiveArrayCritical(v62, 0);
                                                                                v419 = *(v196 + (8 * v420.m256i_i32[0]));
                                                                                ReleasePrimitiveArrayCritical(v62, v196, 2);
                                                                                if (mf.I == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                mf.I = (int)v419;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v420.m256i_i32[0] = 5;
                                                                                if (v62 == 0) {
                                                                                    // goto LABEL_408;
                                                                                }
                                                                                if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                                    v201 = GetPrimitiveArrayCritical(v62, 0);
                                                                                    v419 = *(v201 + (8 * v420.m256i_i32[0]));
                                                                                    ReleasePrimitiveArrayCritical(v62, v201, 2);
                                                                                    if (mf.M == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    mf.M = (int)v419;
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v420.m256i_i32[0] = 6;
                                                                                    if (v62 == 0) {
                                                                                        // goto LABEL_408;
                                                                                    }
                                                                                    if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                                        v206 = GetPrimitiveArrayCritical(v62, 0);
                                                                                        v419 = *(v206 + (8 * v420.m256i_i32[0]));
                                                                                        ReleasePrimitiveArrayCritical(v62, v206, 2);
                                                                                        if (mf.L == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        mf.L = (int)v419;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v420.m256i_i32[0] = 7;
                                                                                        if (v62 == 0) {
                                                                                            // goto LABEL_408;
                                                                                        }
                                                                                        if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                                            v211 = GetPrimitiveArrayCritical(v62, 0);
                                                                                            v419 = *(v211 + (8 * v420.m256i_i32[0]));
                                                                                            ReleasePrimitiveArrayCritical(v62, v211, 2);
                                                                                            if (mf.s == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            mf.s = (int)v419;
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v420.m256i_i32[0] = 9;
                                                                                            if (v62 == 0) {
                                                                                                // goto LABEL_408;
                                                                                            }
                                                                                            if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                                                v216 = GetPrimitiveArrayCritical(v62, 0);
                                                                                                v419 = *(v216 + (8 * v420.m256i_i32[0]));
                                                                                                ReleasePrimitiveArrayCritical(v62, v216, 2);
                                                                                                if (mf.m == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                mf.m = (int)v419;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v420.m256i_i32[0] = 10;
                                                                                                if (v62 == 0) {
                                                                                                    // goto LABEL_408;
                                                                                                }
                                                                                                if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                                                    v221 = GetPrimitiveArrayCritical(v62, 0);
                                                                                                    v419 = *(v221 + (8 * v420.m256i_i32[0]));
                                                                                                    ReleasePrimitiveArrayCritical(v62, v221, 2);
                                                                                                    if (mf.F == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    mf.F = (int)v419;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v420.m256i_i32[0] = 3;
                                                                                                    if (v62 == 0) {
                                                                                                        // goto LABEL_408;
                                                                                                    }
                                                                                                    if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                                                        v226 = GetPrimitiveArrayCritical(v62, 0);
                                                                                                        v419 = *(v226 + (8 * v420.m256i_i32[0]));
                                                                                                        ReleasePrimitiveArrayCritical(v62, v226, 2);
                                                                                                        if (mf.g == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        mf.g = (int)v419;
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v420.m256i_i32[0] = 1;
                                                                                                        if (v62 == 0) {
                                                                                                            // goto LABEL_408;
                                                                                                        }
                                                                                                        if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                                                            v231 = GetPrimitiveArrayCritical(v62, 0);
                                                                                                            v419 = *(v231 + (8 * v420.m256i_i32[0]));
                                                                                                            ReleasePrimitiveArrayCritical(v62, v231, 2);
                                                                                                            if (mf.r == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            mf.r = (int)v419;
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v420.m256i_i32[0] = 8;
                                                                                                            if (v62 == 0) {
                                                                                                                // goto LABEL_408;
                                                                                                            }
                                                                                                            if ((v420.m256i_i32[0] < v62.length) && (v420.m256i_i32[0] >= 0)) {
                                                                                                                v236 = GetPrimitiveArrayCritical(v62, 0);
                                                                                                                v419 = *(v236 + (8 * v420.m256i_i32[0]));
                                                                                                                ReleasePrimitiveArrayCritical(v62, v236, 2);
                                                                                                                mf.E = (int)v419;
                                                                                                                v240 = new c3();
                                                                                                                if (v240 != 0) {
                                                                                                                    v420.m256i_i64[0] = v15;
                                                                                                                    if (((int)(NativeSupport.raw(29857, v437))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v435 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v243 = new Class[1];
                                                                                                                        if (Integer.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Integer.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v243[0] = Integer.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v436 = MethodType.methodType();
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
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v257 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v257[0] = Long.TYPE;
                                                                                                                        if (Integer.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Integer.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v257[1] = Integer.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v407 = (int)(((int)(v257 >>> 32)) >>> 32);
                                                                                                                        v268 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        v407 = 6;
                                                                                                                        v269 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v271 = new Class[1];
                                                                                                                        v271[0] = Integer.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v274 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v276 = new Class[6];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v276[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v276[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v276[2] = MethodType.class;
                                                                                                                        v276[3] = MethodType.class;
                                                                                                                        if (MethodHandle.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v276[4] = MethodHandle.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v276[5] = MethodType.class;
                                                                                                                        v284 = MethodType.methodType();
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
                                                                                                                        v435.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v289 = new Class[1];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v289[0] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v295 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v298 = new Object[6];
                                                                                                                        v298[0] = v435;
                                                                                                                        v298[1] = "apply";
                                                                                                                        v298[2] = v295;
                                                                                                                        v298[3] = v436;
                                                                                                                        v298[4] = v269;
                                                                                                                        v298[5] = v274;
                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v437 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v437 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v304 = NewGlobalRef(v437);
                                                                                                                        v437 = sub_46EF4360ED20(env, 29857, v304);
                                                                                                                    }
                                                                                                                    v306 = new Object[1];
                                                                                                                    v310 = Long.valueOf();
                                                                                                                    v306[0] = v310;
                                                                                                                    v314 = InternalUtil.invokeSpread();
                                                                                                                    v420.m256i_i64[0] = v314;
                                                                                                                    v420.m256i_i64[1] = v450;
                                                                                                                    *(v420.m256i_u64[1]) = *v420.m256i_i8;
                                                                                                                    v420.m256i_i64[0] = v420.m256i_i64[2];
                                                                                                                    if (v240 == 0) {
                                                                                                                        // goto LABEL_408;
                                                                                                                    }
                                                                                                                    super.<init>(v420);
                                                                                                                    mf.b = v240;
                                                                                                                    v322 = new c3();
                                                                                                                    if (v322 != 0) {
                                                                                                                        v420.m256i_i64[0] = v439;
                                                                                                                        if (((int)(NativeSupport.raw(29866, v437))) == 0) {
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (lookup == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v436 = Object.lookup();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v325 = new Class[1];
                                                                                                                            if (Integer.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v325[0] = Integer.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v424 = MethodType.methodType();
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
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v339 = new Class[2];
                                                                                                                            if (Long.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v339[0] = Long.TYPE;
                                                                                                                            if (Integer.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v339[1] = Integer.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v410 = (int)(((int)(v339 >>> 32)) >>> 32);
                                                                                                                            v350 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            v410 = 6;
                                                                                                                            v351 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v353 = new Class[1];
                                                                                                                            v353[0] = Integer.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v356 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v358 = new Class[6];
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v358[0] = MethodHandles.Lookup.class;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v358[1] = String.class;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v358[2] = MethodType.class;
                                                                                                                            v358[3] = MethodType.class;
                                                                                                                            if (MethodHandle.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v358[4] = MethodHandle.class;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v358[5] = MethodType.class;
                                                                                                                            v366 = MethodType.methodType();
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
                                                                                                                            v436.findStatic();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v371 = new Class[1];
                                                                                                                            if (Long.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v371[0] = Long.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v377 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v380 = new Object[6];
                                                                                                                            v380[0] = v436;
                                                                                                                            v380[1] = "apply";
                                                                                                                            v380[2] = v377;
                                                                                                                            v380[3] = v424;
                                                                                                                            v380[4] = v351;
                                                                                                                            v380[5] = v356;
                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v437 = InternalUtil.invokeMethodHandle();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v437 = InternalUtil.spreadOf();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v386 = NewGlobalRef(v437);
                                                                                                                            v437 = sub_46EF4360ED20(env, 29866, v386);
                                                                                                                        }
                                                                                                                        v388 = new Object[1];
                                                                                                                        v392 = Long.valueOf();
                                                                                                                        v388[0] = v392;
                                                                                                                        v396 = InternalUtil.invokeSpread();
                                                                                                                        v420.m256i_i64[0] = v396;
                                                                                                                        v420.m256i_i64[1] = v450;
                                                                                                                        *(v420.m256i_u64[1]) = *v420.m256i_i8;
                                                                                                                        v420.m256i_i64[0] = v420.m256i_i64[2];
                                                                                                                        if (v322 == 0) {
                                                                                                                            // goto LABEL_408;
                                                                                                                        }
                                                                                                                        super.<init>(v420);
                                                                                                                        mf.U = v322;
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
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_411;
                                                                }
                                                                if (v142 == 255) {
                                                                    // goto LABEL_174;
                                                                }
                                                                ++v142;
                                                            }
                                                            // label LABEL_174:
                                                            v436 = 0;
                                                            v424 = v424;
                                                            v419 = v436;
                                                            v100 = v436 + 8;
                                                            v420.m256i_i32[0] = v100;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v147 == 0) {
                                                                // goto LABEL_408;
                                                            }
                                                            v418 = v147.substring(v419);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(29849, v441))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v157 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v441 = v157.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v159 = NewGlobalRef(v441);
                                                                v156 = sub_46EF4360ED20(env, 29849, v159);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v418 == 0) {
                                                                // goto LABEL_408;
                                                            }
                                                            v418 = v418.getBytes(v156);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v419 = MethodHandleNatives.class;
                                                            v420.m256i_i64[0] = v418;
                                                            v420.m256i_i32[2] = 0;
                                                            if (v418 == 0) {
                                                                // goto LABEL_408;
                                                            }
                                                            if (v420.m256i_i32[2] >= v418.length) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[2] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v162 = GetPrimitiveArrayCritical(v418, 0);
                                                            v420.m256i_i32[0] = *(v162 + v420.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v418, v162, 2);
                                                            v420.m256i_i64[0] = ((long)v420.m256i_u32[0]) << 56;
                                                            v420.m256i_i64[1] = v418;
                                                            v420.m256i_i32[4] = 1;
                                                            if (v420.m256i_i32[4] >= v418.length) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[4] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v164 = GetPrimitiveArrayCritical(v418, 0);
                                                            v420.m256i_i32[2] = *(v164 + v420.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v418, v164, 2);
                                                            v420.m256i_i64[2] = 2;
                                                            v420.m256i_i64[0] = ((long)v420.m256i_u8[8]) << 48;
                                                            v420.m256i_i64[1] = v418;
                                                            if (v420.m256i_i32[4] >= v418.length) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[4] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v166 = GetPrimitiveArrayCritical(v418, 0);
                                                            v420.m256i_i32[2] = *(v166 + v420.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v418, v166, 2);
                                                            v420.m256i_i64[2] = 3;
                                                            v420.m256i_i64[0] = ((long)v420.m256i_u8[8]) << 40;
                                                            v420.m256i_i64[1] = v418;
                                                            if (v420.m256i_i32[4] >= v418.length) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[4] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v168 = GetPrimitiveArrayCritical(v418, 0);
                                                            v420.m256i_i32[2] = *(v168 + v420.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v418, v168, 2);
                                                            v420.m256i_i64[2] = 4;
                                                            v420.m256i_i64[0] = ((long)v420.m256i_u8[8]) << 32;
                                                            v420.m256i_i64[1] = v418;
                                                            if (v420.m256i_i32[4] >= v418.length) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[4] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v170 = GetPrimitiveArrayCritical(v418, 0);
                                                            v420.m256i_i32[2] = *(v170 + v420.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v418, v170, 2);
                                                            v420.m256i_i64[2] = 5;
                                                            v420.m256i_i64[0] = (int)(v420.m256i_i32[2] << 24);
                                                            v420.m256i_i64[1] = v418;
                                                            if (v420.m256i_i32[4] >= v418.length) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[4] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v172 = GetPrimitiveArrayCritical(v418, 0);
                                                            v420.m256i_i32[2] = *(v172 + v420.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v418, v172, 2);
                                                            v420.m256i_i64[2] = 6;
                                                            v420.m256i_i64[0] = v420.m256i_u8[8] << 16;
                                                            v420.m256i_i64[1] = v418;
                                                            if (v420.m256i_i32[4] >= v418.length) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v420.m256i_i32[4] < 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v174 = GetPrimitiveArrayCritical(v418, 0);
                                                            v420.m256i_i32[2] = *(v174 + v420.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v418, v174, 2);
                                                            v420.m256i_i64[2] = 7;
                                                            v420.m256i_i64[0] = (int)(v420.m256i_i16[4] << 8);
                                                            v420.m256i_i64[1] = v418;
                                                            if ((v420.m256i_i32[4] >= v418.length) || (v420.m256i_i32[4] < 0)) {
                                                                // goto LABEL_411;
                                                            }
                                                            v176 = GetPrimitiveArrayCritical(v418, 0);
                                                            v420.m256i_i32[2] = *(v176 + v420.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v418, v176, 2);
                                                            *v420.m256i_i8 = v420.m256i_u8[8] | ((int)v420.m256i_u64[0]);
                                                            *(v420.m256i_u64[1]) = *v420.m256i_i8;
                                                            v420.m256i_i64[0] = v420.m256i_i64[2];
                                                            v420.m256i_i32[2] = 8;
                                                            v420.m256i_i64[1] = new byte[8];
                                                            v95 = MethodHandleNatives.class + 1;
                                                            if (v420.m256i_i64[1] == 0) {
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
                    // goto LABEL_411;
                }
            }
            // goto LABEL_408;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
